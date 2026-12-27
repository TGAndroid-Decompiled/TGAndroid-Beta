package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class v4a extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final w4a f;

    public v4a(w4a w4aVar, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = w4aVar;
        this.a = stateCallback;
        this.b = z;
        w4aVar.A0++;
    }

    public final void a() {
        boolean z = this.b;
        w4a w4aVar = this.f;
        if (z) {
            if (w4aVar.z0 == this) {
                w4aVar.z0 = null;
            }
        } else if (w4aVar.y0 == this) {
            w4aVar.y0 = null;
        }
    }

    public final boolean b() {
        v4a v4aVar;
        if (!this.f.x0) {
            boolean z = this.b;
            w4a w4aVar = this.f;
            if (z) {
                v4aVar = w4aVar.z0;
            } else {
                v4aVar = w4aVar.y0;
            }
            if (v4aVar == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            w4a w4aVar = this.f;
            int i = w4aVar.A0 - 1;
            w4aVar.A0 = i;
            HandlerThread handlerThread = w4aVar.B0;
            if (i <= 0 && handlerThread != null) {
                w4aVar.B0 = null;
                w4aVar.j.b("camera open results settled after release; quitting thread");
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
        z4a z4aVar = this.f.j;
        z4aVar.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + w4a.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            z4a z4aVar = this.f.j;
            z4aVar.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.x0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.v0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
