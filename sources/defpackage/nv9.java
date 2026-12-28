package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class nv9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final ov9 f;

    public nv9(ov9 ov9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = ov9Var;
        this.a = stateCallback;
        this.b = z;
        ov9Var.A0++;
    }

    public final void a() {
        boolean z = this.b;
        ov9 ov9Var = this.f;
        if (z) {
            if (ov9Var.z0 == this) {
                ov9Var.z0 = null;
            }
        } else if (ov9Var.y0 == this) {
            ov9Var.y0 = null;
        }
    }

    public final boolean b() {
        nv9 nv9Var;
        if (!this.f.x0) {
            boolean z = this.b;
            ov9 ov9Var = this.f;
            if (z) {
                nv9Var = ov9Var.z0;
            } else {
                nv9Var = ov9Var.y0;
            }
            if (nv9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            ov9 ov9Var = this.f;
            int i = ov9Var.A0 - 1;
            ov9Var.A0 = i;
            HandlerThread handlerThread = ov9Var.B0;
            if (i <= 0 && handlerThread != null) {
                ov9Var.B0 = null;
                ov9Var.j.b("camera open results settled after release; quitting thread");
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
        rv9 rv9Var = this.f.j;
        rv9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + ov9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            rv9 rv9Var = this.f.j;
            rv9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.x0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.v0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
