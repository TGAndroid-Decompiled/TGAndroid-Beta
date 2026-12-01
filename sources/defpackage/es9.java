package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class es9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final fs9 f;

    public es9(fs9 fs9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = fs9Var;
        this.a = stateCallback;
        this.b = z;
        fs9Var.w0++;
    }

    public final void a() {
        boolean z = this.b;
        fs9 fs9Var = this.f;
        if (z) {
            if (fs9Var.v0 == this) {
                fs9Var.v0 = null;
            }
        } else if (fs9Var.u0 == this) {
            fs9Var.u0 = null;
        }
    }

    public final boolean b() {
        es9 es9Var;
        if (!this.f.t0) {
            boolean z = this.b;
            fs9 fs9Var = this.f;
            if (z) {
                es9Var = fs9Var.v0;
            } else {
                es9Var = fs9Var.u0;
            }
            if (es9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            fs9 fs9Var = this.f;
            int i = fs9Var.w0 - 1;
            fs9Var.w0 = i;
            HandlerThread handlerThread = fs9Var.x0;
            if (i <= 0 && handlerThread != null) {
                fs9Var.x0 = null;
                fs9Var.j.b("camera open results settled after release; quitting thread");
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
        js9 js9Var = this.f.j;
        js9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + fs9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            js9 js9Var = this.f.j;
            js9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.t0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.r0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
