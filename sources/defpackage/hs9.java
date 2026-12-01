package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class hs9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final is9 f;

    public hs9(is9 is9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = is9Var;
        this.a = stateCallback;
        this.b = z;
        is9Var.w0++;
    }

    public final void a() {
        boolean z = this.b;
        is9 is9Var = this.f;
        if (z) {
            if (is9Var.v0 == this) {
                is9Var.v0 = null;
            }
        } else if (is9Var.u0 == this) {
            is9Var.u0 = null;
        }
    }

    public final boolean b() {
        hs9 hs9Var;
        if (!this.f.t0) {
            boolean z = this.b;
            is9 is9Var = this.f;
            if (z) {
                hs9Var = is9Var.v0;
            } else {
                hs9Var = is9Var.u0;
            }
            if (hs9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            is9 is9Var = this.f;
            int i = is9Var.w0 - 1;
            is9Var.w0 = i;
            HandlerThread handlerThread = is9Var.x0;
            if (i <= 0 && handlerThread != null) {
                is9Var.x0 = null;
                is9Var.j.b("camera open results settled after release; quitting thread");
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
        ms9 ms9Var = this.f.j;
        ms9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + is9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            ms9 ms9Var = this.f.j;
            ms9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.t0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.r0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
