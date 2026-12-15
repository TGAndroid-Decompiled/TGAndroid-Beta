package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class mw9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final nw9 f;

    public mw9(nw9 nw9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = nw9Var;
        this.a = stateCallback;
        this.b = z;
        nw9Var.y0++;
    }

    public final void a() {
        boolean z = this.b;
        nw9 nw9Var = this.f;
        if (z) {
            if (nw9Var.x0 == this) {
                nw9Var.x0 = null;
            }
        } else if (nw9Var.w0 == this) {
            nw9Var.w0 = null;
        }
    }

    public final boolean b() {
        mw9 mw9Var;
        if (!this.f.v0) {
            boolean z = this.b;
            nw9 nw9Var = this.f;
            if (z) {
                mw9Var = nw9Var.x0;
            } else {
                mw9Var = nw9Var.w0;
            }
            if (mw9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            nw9 nw9Var = this.f;
            int i = nw9Var.y0 - 1;
            nw9Var.y0 = i;
            HandlerThread handlerThread = nw9Var.z0;
            if (i <= 0 && handlerThread != null) {
                nw9Var.z0 = null;
                nw9Var.j.b("camera open results settled after release; quitting thread");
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
        rw9 rw9Var = this.f.j;
        rw9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + nw9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            rw9 rw9Var = this.f.j;
            rw9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.v0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.t0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
