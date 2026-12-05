package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class eu9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final fu9 f;

    public eu9(fu9 fu9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = fu9Var;
        this.a = stateCallback;
        this.b = z;
        fu9Var.y0++;
    }

    public final void a() {
        boolean z = this.b;
        fu9 fu9Var = this.f;
        if (z) {
            if (fu9Var.x0 == this) {
                fu9Var.x0 = null;
            }
        } else if (fu9Var.w0 == this) {
            fu9Var.w0 = null;
        }
    }

    public final boolean b() {
        eu9 eu9Var;
        if (!this.f.v0) {
            boolean z = this.b;
            fu9 fu9Var = this.f;
            if (z) {
                eu9Var = fu9Var.x0;
            } else {
                eu9Var = fu9Var.w0;
            }
            if (eu9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            fu9 fu9Var = this.f;
            int i = fu9Var.y0 - 1;
            fu9Var.y0 = i;
            HandlerThread handlerThread = fu9Var.z0;
            if (i <= 0 && handlerThread != null) {
                fu9Var.z0 = null;
                fu9Var.j.b("camera open results settled after release; quitting thread");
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
        ju9 ju9Var = this.f.j;
        ju9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + fu9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            ju9 ju9Var = this.f.j;
            ju9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.v0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.t0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
