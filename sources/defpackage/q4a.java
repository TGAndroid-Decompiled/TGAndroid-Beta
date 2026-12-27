package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
public final class q4a extends CameraDevice.StateCallback {
    public final byte a;
    public final w4a b;

    public q4a(w4a w4aVar, byte b) {
        this.a = b;
        this.b = w4aVar;
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        w4a w4aVar = this.b;
        switch (b) {
            case 0:
                w4aVar.J(cameraDevice);
                return;
            default:
                w4aVar.J(cameraDevice);
                return;
        }
    }

    @Override
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean z;
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.w0.contains(cameraDevice));
                if (this.b.w0.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                w4a w4aVar = this.b;
                if (cameraDevice == w4aVar.s0) {
                    w4aVar.C(cameraDevice, "disconnected", null);
                    return;
                }
                if (w4aVar.V && !this.b.Z && !this.b.W) {
                    z = true;
                } else {
                    z = false;
                }
                w4a w4aVar2 = this.b;
                if (w4aVar2.y == cameraDevice) {
                    w4aVar2.k();
                    w4aVar2 = this.b;
                    w4aVar2.y = null;
                }
                w4aVar2.l(cameraDevice, 1);
                if (z) {
                    this.b.Q(new IllegalStateException("Camera device disconnected"));
                    return;
                }
                return;
            default:
                w4a w4aVar3 = this.b;
                z4a z4aVar = w4aVar3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = w4aVar3.w0;
                sb.append(arrayList.contains(cameraDevice));
                z4aVar.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else {
                    w4aVar3.C(cameraDevice, "disconnected", null);
                    return;
                }
        }
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        w4a w4aVar = this.b;
        switch (b) {
            case 0:
                z4a z4aVar = w4aVar.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(w4a.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = w4aVar.w0;
                sb.append(arrayList.contains(cameraDevice));
                z4aVar.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else if (cameraDevice == w4aVar.s0) {
                    w4aVar.C(cameraDevice, "error=" + w4a.e(i) + " (" + i + ")", null);
                    return;
                } else {
                    if (w4aVar.y == cameraDevice) {
                        w4aVar.k();
                        w4aVar.y = null;
                    }
                    w4aVar.l(cameraDevice, 1);
                    w4aVar.Q(new IllegalStateException("Camera device error: " + w4a.e(i) + " (" + i + ")"));
                    return;
                }
            default:
                z4a z4aVar2 = w4aVar.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(w4a.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = w4aVar.w0;
                sb2.append(arrayList2.contains(cameraDevice));
                z4aVar2.b(sb2.toString());
                if (arrayList2.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                w4aVar.C(cameraDevice, "error=" + w4a.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + w4a.e(i) + " (" + i + ")"));
                return;
        }
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        int i = 1;
        switch (this.a) {
            case 0:
                z4a z4aVar = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(w4a.y(this.b.H0));
                if (this.b.X) {
                    str = ", switchElapsedMs=" + w4a.y(this.b.J0);
                } else {
                    str = "";
                }
                sb.append(str);
                z4aVar.b(sb.toString());
                if (this.b.V) {
                    w4a w4aVar = this.b;
                    if (!w4aVar.W) {
                        w4aVar.y = cameraDevice;
                        boolean z = w4aVar.n0;
                        w4a w4aVar2 = this.b;
                        if (z) {
                            if (w4aVar2.z0 != null || w4aVar2.s0 == null) {
                                w4aVar2.j.b("active camera opened; waiting for dual peer before sessions");
                                return;
                            } else {
                                w4aVar2.s();
                                return;
                            }
                        }
                        w4aVar2.r();
                        return;
                    }
                }
                w4a w4aVar3 = this.b;
                if (w4aVar3.W) {
                    i = 2;
                }
                w4aVar3.l(cameraDevice, i);
                return;
            default:
                if (this.b.V && !this.b.Z && this.b.n0 && this.b.t0 != null && cameraDevice.getId().equals(this.b.t0.a)) {
                    w4a w4aVar4 = this.b;
                    w4aVar4.s0 = cameraDevice;
                    w4aVar4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.t0.b + ", elapsedMs=" + w4a.y(this.b.C0));
                    w4a w4aVar5 = this.b;
                    if (w4aVar5.y != null && w4aVar5.z == null && !w4aVar5.W) {
                        w4aVar5.j.b("both camera devices opened; configuring dual sessions");
                        this.b.s();
                        return;
                    }
                    return;
                }
                this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                this.b.l(cameraDevice, 1);
                return;
        }
    }
}
