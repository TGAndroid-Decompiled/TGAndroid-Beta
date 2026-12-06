package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class pu9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final qu9 f;

    public pu9(qu9 qu9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = qu9Var;
        this.a = stateCallback;
        this.b = z;
        qu9Var.y0++;
    }

    public final void a() {
        boolean z = this.b;
        qu9 qu9Var = this.f;
        if (z) {
            if (qu9Var.x0 == this) {
                qu9Var.x0 = null;
            }
        } else if (qu9Var.w0 == this) {
            qu9Var.w0 = null;
        }
    }

    public final boolean b() {
        pu9 pu9Var;
        if (!this.f.v0) {
            boolean z = this.b;
            qu9 qu9Var = this.f;
            if (z) {
                pu9Var = qu9Var.x0;
            } else {
                pu9Var = qu9Var.w0;
            }
            if (pu9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            qu9 qu9Var = this.f;
            int i = qu9Var.y0 - 1;
            qu9Var.y0 = i;
            HandlerThread handlerThread = qu9Var.z0;
            if (i <= 0 && handlerThread != null) {
                qu9Var.z0 = null;
                qu9Var.j.b("camera open results settled after release; quitting thread");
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
        uu9 uu9Var = this.f.j;
        uu9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + qu9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            uu9 uu9Var = this.f.j;
            uu9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.v0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.t0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
