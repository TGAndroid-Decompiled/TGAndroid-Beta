package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class js9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final ks9 f;

    public js9(ks9 ks9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = ks9Var;
        this.a = stateCallback;
        this.b = z;
        ks9Var.w0++;
    }

    public final void a() {
        boolean z = this.b;
        ks9 ks9Var = this.f;
        if (z) {
            if (ks9Var.v0 == this) {
                ks9Var.v0 = null;
            }
        } else if (ks9Var.u0 == this) {
            ks9Var.u0 = null;
        }
    }

    public final boolean b() {
        js9 js9Var;
        if (!this.f.t0) {
            boolean z = this.b;
            ks9 ks9Var = this.f;
            if (z) {
                js9Var = ks9Var.v0;
            } else {
                js9Var = ks9Var.u0;
            }
            if (js9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            ks9 ks9Var = this.f;
            int i = ks9Var.w0 - 1;
            ks9Var.w0 = i;
            HandlerThread handlerThread = ks9Var.x0;
            if (i <= 0 && handlerThread != null) {
                ks9Var.x0 = null;
                ks9Var.j.b("camera open results settled after release; quitting thread");
                handlerThread.quitSafely();
            }
        }
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        if (this.e && !this.f.t0) {
            this.a.onClosed(cameraDevice);
        }
    }

    @Override
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean b = b();
        c();
        if (!this.f.t0 && (this.d || b)) {
            a();
            this.e = true;
            this.a.onDisconnected(cameraDevice);
            return;
        }
        cameraDevice.close();
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        boolean b = b();
        c();
        if (!this.f.t0 && (this.d || b)) {
            a();
            this.e = true;
            this.a.onError(cameraDevice, i);
            return;
        }
        os9 os9Var = this.f.j;
        os9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + ks9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            os9 os9Var = this.f.j;
            os9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.t0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.r0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
