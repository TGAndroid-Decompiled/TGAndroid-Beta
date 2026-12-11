package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class bv9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final cv9 f;

    public bv9(cv9 cv9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = cv9Var;
        this.a = stateCallback;
        this.b = z;
        cv9Var.y0++;
    }

    public final void a() {
        boolean z = this.b;
        cv9 cv9Var = this.f;
        if (z) {
            if (cv9Var.x0 == this) {
                cv9Var.x0 = null;
            }
        } else if (cv9Var.w0 == this) {
            cv9Var.w0 = null;
        }
    }

    public final boolean b() {
        bv9 bv9Var;
        if (!this.f.v0) {
            boolean z = this.b;
            cv9 cv9Var = this.f;
            if (z) {
                bv9Var = cv9Var.x0;
            } else {
                bv9Var = cv9Var.w0;
            }
            if (bv9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            cv9 cv9Var = this.f;
            int i = cv9Var.y0 - 1;
            cv9Var.y0 = i;
            HandlerThread handlerThread = cv9Var.z0;
            if (i <= 0 && handlerThread != null) {
                cv9Var.z0 = null;
                cv9Var.j.b("camera open results settled after release; quitting thread");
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
        gv9 gv9Var = this.f.j;
        gv9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + cv9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            gv9 gv9Var = this.f.j;
            gv9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.v0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.t0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
