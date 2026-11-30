package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class fr9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final gr9 f;

    public fr9(gr9 gr9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = gr9Var;
        this.a = stateCallback;
        this.b = z;
        gr9Var.w0++;
    }

    public final void a() {
        boolean z = this.b;
        gr9 gr9Var = this.f;
        if (z) {
            if (gr9Var.v0 == this) {
                gr9Var.v0 = null;
            }
        } else if (gr9Var.u0 == this) {
            gr9Var.u0 = null;
        }
    }

    public final boolean b() {
        fr9 fr9Var;
        if (!this.f.t0) {
            boolean z = this.b;
            gr9 gr9Var = this.f;
            if (z) {
                fr9Var = gr9Var.v0;
            } else {
                fr9Var = gr9Var.u0;
            }
            if (fr9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            gr9 gr9Var = this.f;
            int i = gr9Var.w0 - 1;
            gr9Var.w0 = i;
            HandlerThread handlerThread = gr9Var.x0;
            if (i <= 0 && handlerThread != null) {
                gr9Var.x0 = null;
                gr9Var.j.b("camera open results settled after release; quitting thread");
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
        kr9 kr9Var = this.f.j;
        kr9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + gr9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            kr9 kr9Var = this.f.j;
            kr9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.t0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.r0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
