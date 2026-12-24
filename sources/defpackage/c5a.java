package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class c5a extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final d5a f;

    public c5a(d5a d5aVar, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = d5aVar;
        this.a = stateCallback;
        this.b = z;
        d5aVar.z0++;
    }

    public final void a() {
        boolean z = this.b;
        d5a d5aVar = this.f;
        if (z) {
            if (d5aVar.y0 == this) {
                d5aVar.y0 = null;
            }
        } else if (d5aVar.x0 == this) {
            d5aVar.x0 = null;
        }
    }

    public final boolean b() {
        c5a c5aVar;
        if (!this.f.w0) {
            boolean z = this.b;
            d5a d5aVar = this.f;
            if (z) {
                c5aVar = d5aVar.y0;
            } else {
                c5aVar = d5aVar.x0;
            }
            if (c5aVar == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            d5a d5aVar = this.f;
            int i = d5aVar.z0 - 1;
            d5aVar.z0 = i;
            HandlerThread handlerThread = d5aVar.A0;
            if (i <= 0 && handlerThread != null) {
                d5aVar.A0 = null;
                d5aVar.j.b("camera open results settled after release; quitting thread");
                handlerThread.quitSafely();
            }
        }
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        if (this.e && !this.f.w0) {
            this.a.onClosed(cameraDevice);
        }
    }

    @Override
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean b = b();
        c();
        if (!this.f.w0 && (this.d || b)) {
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
        if (!this.f.w0 && (this.d || b)) {
            a();
            this.e = true;
            this.a.onError(cameraDevice, i);
            return;
        }
        g5a g5aVar = this.f.j;
        g5aVar.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + d5a.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            g5a g5aVar = this.f.j;
            g5aVar.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.w0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.u0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
