package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class hq9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final iq9 f;

    public hq9(iq9 iq9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = iq9Var;
        this.a = stateCallback;
        this.b = z;
        iq9Var.w0++;
    }

    public final void a() {
        boolean z = this.b;
        iq9 iq9Var = this.f;
        if (z) {
            if (iq9Var.v0 == this) {
                iq9Var.v0 = null;
            }
        } else if (iq9Var.u0 == this) {
            iq9Var.u0 = null;
        }
    }

    public final boolean b() {
        hq9 hq9Var;
        if (!this.f.t0) {
            boolean z = this.b;
            iq9 iq9Var = this.f;
            if (z) {
                hq9Var = iq9Var.v0;
            } else {
                hq9Var = iq9Var.u0;
            }
            if (hq9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            iq9 iq9Var = this.f;
            int i = iq9Var.w0 - 1;
            iq9Var.w0 = i;
            HandlerThread handlerThread = iq9Var.x0;
            if (i <= 0 && handlerThread != null) {
                iq9Var.x0 = null;
                iq9Var.j.b("camera open results settled after release; quitting thread");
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
        mq9 mq9Var = this.f.j;
        mq9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + iq9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            mq9 mq9Var = this.f.j;
            mq9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.t0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.r0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
