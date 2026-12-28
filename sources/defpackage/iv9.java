package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
public final class iv9 extends CameraDevice.StateCallback {
    public final byte a;
    public final ov9 b;

    public iv9(ov9 ov9Var, byte b) {
        this.a = b;
        this.b = ov9Var;
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        ov9 ov9Var = this.b;
        switch (b) {
            case 0:
                ov9Var.J(cameraDevice);
                return;
            default:
                ov9Var.J(cameraDevice);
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
                ov9 ov9Var = this.b;
                if (cameraDevice == ov9Var.s0) {
                    ov9Var.C(cameraDevice, "disconnected", null);
                    return;
                }
                if (ov9Var.V && !this.b.Z && !this.b.W) {
                    z = true;
                } else {
                    z = false;
                }
                ov9 ov9Var2 = this.b;
                if (ov9Var2.y == cameraDevice) {
                    ov9Var2.k();
                    ov9Var2 = this.b;
                    ov9Var2.y = null;
                }
                ov9Var2.l(cameraDevice, 1);
                if (z) {
                    this.b.Q(new IllegalStateException("Camera device disconnected"));
                    return;
                }
                return;
            default:
                ov9 ov9Var3 = this.b;
                rv9 rv9Var = ov9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = ov9Var3.w0;
                sb.append(arrayList.contains(cameraDevice));
                rv9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else {
                    ov9Var3.C(cameraDevice, "disconnected", null);
                    return;
                }
        }
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        ov9 ov9Var = this.b;
        switch (b) {
            case 0:
                rv9 rv9Var = ov9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(ov9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = ov9Var.w0;
                sb.append(arrayList.contains(cameraDevice));
                rv9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else if (cameraDevice == ov9Var.s0) {
                    ov9Var.C(cameraDevice, "error=" + ov9.e(i) + " (" + i + ")", null);
                    return;
                } else {
                    if (ov9Var.y == cameraDevice) {
                        ov9Var.k();
                        ov9Var.y = null;
                    }
                    ov9Var.l(cameraDevice, 1);
                    ov9Var.Q(new IllegalStateException("Camera device error: " + ov9.e(i) + " (" + i + ")"));
                    return;
                }
            default:
                rv9 rv9Var2 = ov9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(ov9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = ov9Var.w0;
                sb2.append(arrayList2.contains(cameraDevice));
                rv9Var2.b(sb2.toString());
                if (arrayList2.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                ov9Var.C(cameraDevice, "error=" + ov9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + ov9.e(i) + " (" + i + ")"));
                return;
        }
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        int i = 1;
        switch (this.a) {
            case 0:
                rv9 rv9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(ov9.y(this.b.H0));
                if (this.b.X) {
                    str = ", switchElapsedMs=" + ov9.y(this.b.J0);
                } else {
                    str = "";
                }
                sb.append(str);
                rv9Var.b(sb.toString());
                if (this.b.V) {
                    ov9 ov9Var = this.b;
                    if (!ov9Var.W) {
                        ov9Var.y = cameraDevice;
                        boolean z = ov9Var.n0;
                        ov9 ov9Var2 = this.b;
                        if (z) {
                            if (ov9Var2.z0 != null || ov9Var2.s0 == null) {
                                ov9Var2.j.b("active camera opened; waiting for dual peer before sessions");
                                return;
                            } else {
                                ov9Var2.s();
                                return;
                            }
                        }
                        ov9Var2.r();
                        return;
                    }
                }
                ov9 ov9Var3 = this.b;
                if (ov9Var3.W) {
                    i = 2;
                }
                ov9Var3.l(cameraDevice, i);
                return;
            default:
                if (this.b.V && !this.b.Z && this.b.n0 && this.b.t0 != null && cameraDevice.getId().equals(this.b.t0.a)) {
                    ov9 ov9Var4 = this.b;
                    ov9Var4.s0 = cameraDevice;
                    ov9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.t0.b + ", elapsedMs=" + ov9.y(this.b.C0));
                    ov9 ov9Var5 = this.b;
                    if (ov9Var5.y != null && ov9Var5.z == null && !ov9Var5.W) {
                        ov9Var5.j.b("both camera devices opened; configuring dual sessions");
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
