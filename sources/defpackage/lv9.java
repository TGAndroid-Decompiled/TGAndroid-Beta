package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class lv9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final mv9 f;

    public lv9(mv9 mv9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = mv9Var;
        this.a = stateCallback;
        this.b = z;
        mv9Var.y0++;
    }

    public final void a() {
        boolean z = this.b;
        mv9 mv9Var = this.f;
        if (z) {
            if (mv9Var.x0 == this) {
                mv9Var.x0 = null;
            }
        } else if (mv9Var.w0 == this) {
            mv9Var.w0 = null;
        }
    }

    public final boolean b() {
        lv9 lv9Var;
        if (!this.f.v0) {
            boolean z = this.b;
            mv9 mv9Var = this.f;
            if (z) {
                lv9Var = mv9Var.x0;
            } else {
                lv9Var = mv9Var.w0;
            }
            if (lv9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            mv9 mv9Var = this.f;
            int i = mv9Var.y0 - 1;
            mv9Var.y0 = i;
            HandlerThread handlerThread = mv9Var.z0;
            if (i <= 0 && handlerThread != null) {
                mv9Var.z0 = null;
                mv9Var.j.b("camera open results settled after release; quitting thread");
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
        qv9 qv9Var = this.f.j;
        qv9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + mv9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            qv9 qv9Var = this.f.j;
            qv9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.v0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.t0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
