package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class ow9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final pw9 f;

    public ow9(pw9 pw9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = pw9Var;
        this.a = stateCallback;
        this.b = z;
        pw9Var.y0++;
    }

    public final void a() {
        boolean z = this.b;
        pw9 pw9Var = this.f;
        if (z) {
            if (pw9Var.x0 == this) {
                pw9Var.x0 = null;
            }
        } else if (pw9Var.w0 == this) {
            pw9Var.w0 = null;
        }
    }

    public final boolean b() {
        ow9 ow9Var;
        if (!this.f.v0) {
            boolean z = this.b;
            pw9 pw9Var = this.f;
            if (z) {
                ow9Var = pw9Var.x0;
            } else {
                ow9Var = pw9Var.w0;
            }
            if (ow9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            pw9 pw9Var = this.f;
            int i = pw9Var.y0 - 1;
            pw9Var.y0 = i;
            HandlerThread handlerThread = pw9Var.z0;
            if (i <= 0 && handlerThread != null) {
                pw9Var.z0 = null;
                pw9Var.j.b("camera open results settled after release; quitting thread");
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
        tw9 tw9Var = this.f.j;
        tw9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + pw9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            tw9 tw9Var = this.f.j;
            tw9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.v0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.t0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
