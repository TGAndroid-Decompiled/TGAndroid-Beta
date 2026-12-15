package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class iw9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final jw9 f;

    public iw9(jw9 jw9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = jw9Var;
        this.a = stateCallback;
        this.b = z;
        jw9Var.y0++;
    }

    public final void a() {
        boolean z = this.b;
        jw9 jw9Var = this.f;
        if (z) {
            if (jw9Var.x0 == this) {
                jw9Var.x0 = null;
            }
        } else if (jw9Var.w0 == this) {
            jw9Var.w0 = null;
        }
    }

    public final boolean b() {
        iw9 iw9Var;
        if (!this.f.v0) {
            boolean z = this.b;
            jw9 jw9Var = this.f;
            if (z) {
                iw9Var = jw9Var.x0;
            } else {
                iw9Var = jw9Var.w0;
            }
            if (iw9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            jw9 jw9Var = this.f;
            int i = jw9Var.y0 - 1;
            jw9Var.y0 = i;
            HandlerThread handlerThread = jw9Var.z0;
            if (i <= 0 && handlerThread != null) {
                jw9Var.z0 = null;
                jw9Var.j.b("camera open results settled after release; quitting thread");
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
        nw9 nw9Var = this.f.j;
        nw9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + jw9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            nw9 nw9Var = this.f.j;
            nw9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.v0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.t0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
