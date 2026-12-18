package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class n3a extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final o3a f;

    public n3a(o3a o3aVar, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = o3aVar;
        this.a = stateCallback;
        this.b = z;
        o3aVar.z0++;
    }

    public final void a() {
        boolean z = this.b;
        o3a o3aVar = this.f;
        if (z) {
            if (o3aVar.y0 == this) {
                o3aVar.y0 = null;
            }
        } else if (o3aVar.x0 == this) {
            o3aVar.x0 = null;
        }
    }

    public final boolean b() {
        n3a n3aVar;
        if (!this.f.w0) {
            boolean z = this.b;
            o3a o3aVar = this.f;
            if (z) {
                n3aVar = o3aVar.y0;
            } else {
                n3aVar = o3aVar.x0;
            }
            if (n3aVar == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            o3a o3aVar = this.f;
            int i = o3aVar.z0 - 1;
            o3aVar.z0 = i;
            HandlerThread handlerThread = o3aVar.A0;
            if (i <= 0 && handlerThread != null) {
                o3aVar.A0 = null;
                o3aVar.j.b("camera open results settled after release; quitting thread");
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
        r3a r3aVar = this.f.j;
        r3aVar.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + o3a.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            r3a r3aVar = this.f.j;
            r3aVar.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.w0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.u0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
