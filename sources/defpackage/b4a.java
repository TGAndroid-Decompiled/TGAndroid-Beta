package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class b4a extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final c4a f;

    public b4a(c4a c4aVar, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = c4aVar;
        this.a = stateCallback;
        this.b = z;
        c4aVar.A0++;
    }

    public final void a() {
        boolean z = this.b;
        c4a c4aVar = this.f;
        if (z) {
            if (c4aVar.z0 == this) {
                c4aVar.z0 = null;
            }
        } else if (c4aVar.y0 == this) {
            c4aVar.y0 = null;
        }
    }

    public final boolean b() {
        b4a b4aVar;
        if (!this.f.x0) {
            boolean z = this.b;
            c4a c4aVar = this.f;
            if (z) {
                b4aVar = c4aVar.z0;
            } else {
                b4aVar = c4aVar.y0;
            }
            if (b4aVar == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            c4a c4aVar = this.f;
            int i = c4aVar.A0 - 1;
            c4aVar.A0 = i;
            HandlerThread handlerThread = c4aVar.B0;
            if (i <= 0 && handlerThread != null) {
                c4aVar.B0 = null;
                c4aVar.j.b("camera open results settled after release; quitting thread");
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
        f4a f4aVar = this.f.j;
        f4aVar.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + c4a.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            f4a f4aVar = this.f.j;
            f4aVar.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.x0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.v0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
