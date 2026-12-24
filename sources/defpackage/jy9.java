package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class jy9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final ky9 f;

    public jy9(ky9 ky9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = ky9Var;
        this.a = stateCallback;
        this.b = z;
        ky9Var.y0++;
    }

    public final void a() {
        boolean z = this.b;
        ky9 ky9Var = this.f;
        if (z) {
            if (ky9Var.x0 == this) {
                ky9Var.x0 = null;
            }
        } else if (ky9Var.w0 == this) {
            ky9Var.w0 = null;
        }
    }

    public final boolean b() {
        jy9 jy9Var;
        if (!this.f.v0) {
            boolean z = this.b;
            ky9 ky9Var = this.f;
            if (z) {
                jy9Var = ky9Var.x0;
            } else {
                jy9Var = ky9Var.w0;
            }
            if (jy9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            ky9 ky9Var = this.f;
            int i = ky9Var.y0 - 1;
            ky9Var.y0 = i;
            HandlerThread handlerThread = ky9Var.z0;
            if (i <= 0 && handlerThread != null) {
                ky9Var.z0 = null;
                ky9Var.j.b("camera open results settled after release; quitting thread");
                handlerThread.quitSafely();
            }
        }
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        if (this.e && !this.f.v0) {
            this.a.onClosed(cameraDevice);
        }
    }

    @Override
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean b = b();
        c();
        if (!this.f.v0 && (this.d || b)) {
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
        if (!this.f.v0 && (this.d || b)) {
            a();
            this.e = true;
            this.a.onError(cameraDevice, i);
            return;
        }
        oy9 oy9Var = this.f.j;
        oy9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + ky9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            oy9 oy9Var = this.f.j;
            oy9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.v0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.t0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
