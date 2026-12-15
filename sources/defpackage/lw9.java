package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class lw9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final mw9 f;

    public lw9(mw9 mw9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = mw9Var;
        this.a = stateCallback;
        this.b = z;
        mw9Var.y0++;
    }

    public final void a() {
        boolean z = this.b;
        mw9 mw9Var = this.f;
        if (z) {
            if (mw9Var.x0 == this) {
                mw9Var.x0 = null;
            }
        } else if (mw9Var.w0 == this) {
            mw9Var.w0 = null;
        }
    }

    public final boolean b() {
        lw9 lw9Var;
        if (!this.f.v0) {
            boolean z = this.b;
            mw9 mw9Var = this.f;
            if (z) {
                lw9Var = mw9Var.x0;
            } else {
                lw9Var = mw9Var.w0;
            }
            if (lw9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            mw9 mw9Var = this.f;
            int i = mw9Var.y0 - 1;
            mw9Var.y0 = i;
            HandlerThread handlerThread = mw9Var.z0;
            if (i <= 0 && handlerThread != null) {
                mw9Var.z0 = null;
                mw9Var.j.b("camera open results settled after release; quitting thread");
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
        qw9 qw9Var = this.f.j;
        qw9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + mw9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            qw9 qw9Var = this.f.j;
            qw9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.v0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.t0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
