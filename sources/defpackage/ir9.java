package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class ir9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final jr9 f;

    public ir9(jr9 jr9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = jr9Var;
        this.a = stateCallback;
        this.b = z;
        jr9Var.A0++;
    }

    public final void a() {
        boolean z = this.b;
        jr9 jr9Var = this.f;
        if (z) {
            if (jr9Var.z0 == this) {
                jr9Var.z0 = null;
            }
        } else if (jr9Var.y0 == this) {
            jr9Var.y0 = null;
        }
    }

    public final boolean b() {
        ir9 ir9Var;
        if (!this.f.x0) {
            boolean z = this.b;
            jr9 jr9Var = this.f;
            if (z) {
                ir9Var = jr9Var.z0;
            } else {
                ir9Var = jr9Var.y0;
            }
            if (ir9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            jr9 jr9Var = this.f;
            int i = jr9Var.A0 - 1;
            jr9Var.A0 = i;
            HandlerThread handlerThread = jr9Var.B0;
            if (i <= 0 && handlerThread != null) {
                jr9Var.B0 = null;
                jr9Var.j.b("camera open results settled after release; quitting thread");
                handlerThread.quitSafely();
            }
        }
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        if (this.e && !this.f.x0) {
            this.a.onClosed(cameraDevice);
        }
    }

    @Override
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean b = b();
        c();
        if (!this.f.x0 && (this.d || b)) {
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
        if (!this.f.x0 && (this.d || b)) {
            a();
            this.e = true;
            this.a.onError(cameraDevice, i);
            return;
        }
        mr9 mr9Var = this.f.j;
        mr9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + jr9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            mr9 mr9Var = this.f.j;
            mr9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.x0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.v0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
