package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class hx9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final ix9 f;

    public hx9(ix9 ix9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = ix9Var;
        this.a = stateCallback;
        this.b = z;
        ix9Var.A0++;
    }

    public final void a() {
        boolean z = this.b;
        ix9 ix9Var = this.f;
        if (z) {
            if (ix9Var.z0 == this) {
                ix9Var.z0 = null;
            }
        } else if (ix9Var.y0 == this) {
            ix9Var.y0 = null;
        }
    }

    public final boolean b() {
        hx9 hx9Var;
        if (!this.f.x0) {
            boolean z = this.b;
            ix9 ix9Var = this.f;
            if (z) {
                hx9Var = ix9Var.z0;
            } else {
                hx9Var = ix9Var.y0;
            }
            if (hx9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            ix9 ix9Var = this.f;
            int i = ix9Var.A0 - 1;
            ix9Var.A0 = i;
            HandlerThread handlerThread = ix9Var.B0;
            if (i <= 0 && handlerThread != null) {
                ix9Var.B0 = null;
                ix9Var.j.b("camera open results settled after release; quitting thread");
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
        lx9 lx9Var = this.f.j;
        lx9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + ix9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            lx9 lx9Var = this.f.j;
            lx9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.x0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.v0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
