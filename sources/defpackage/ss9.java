package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
public final class ss9 extends CameraDevice.StateCallback {
    public final byte a;
    public final zs9 b;

    public ss9(zs9 zs9Var, byte b) {
        this.a = b;
        this.b = zs9Var;
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        zs9 zs9Var = this.b;
        switch (b) {
            case 0:
                zs9Var.F(cameraDevice);
                return;
            default:
                zs9Var.F(cameraDevice);
                return;
        }
    }

    @Override
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean z;
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.s0.contains(cameraDevice));
                if (this.b.s0.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                zs9 zs9Var = this.b;
                if (cameraDevice == zs9Var.o0) {
                    zs9Var.B(cameraDevice, "disconnected", null);
                    return;
                }
                if (zs9Var.U && !this.b.Y && !this.b.V) {
                    z = true;
                } else {
                    z = false;
                }
                zs9 zs9Var2 = this.b;
                if (zs9Var2.y == cameraDevice) {
                    zs9Var2.k();
                    zs9Var2 = this.b;
                    zs9Var2.y = null;
                }
                zs9Var2.l(cameraDevice, 1);
                if (z) {
                    this.b.L(new IllegalStateException("Camera device disconnected"));
                    return;
                }
                return;
            default:
                zs9 zs9Var3 = this.b;
                dt9 dt9Var = zs9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = zs9Var3.s0;
                sb.append(arrayList.contains(cameraDevice));
                dt9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else {
                    zs9Var3.B(cameraDevice, "disconnected", null);
                    return;
                }
        }
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        zs9 zs9Var = this.b;
        switch (b) {
            case 0:
                dt9 dt9Var = zs9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(zs9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = zs9Var.s0;
                sb.append(arrayList.contains(cameraDevice));
                dt9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else if (cameraDevice == zs9Var.o0) {
                    zs9Var.B(cameraDevice, "error=" + zs9.e(i) + " (" + i + ")", null);
                    return;
                } else {
                    if (zs9Var.y == cameraDevice) {
                        zs9Var.k();
                        zs9Var.y = null;
                    }
                    zs9Var.l(cameraDevice, 1);
                    zs9Var.L(new IllegalStateException("Camera device error: " + zs9.e(i) + " (" + i + ")"));
                    return;
                }
            default:
                dt9 dt9Var2 = zs9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(zs9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = zs9Var.s0;
                sb2.append(arrayList2.contains(cameraDevice));
                dt9Var2.b(sb2.toString());
                if (arrayList2.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                zs9Var.B(cameraDevice, "error=" + zs9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + zs9.e(i) + " (" + i + ")"));
                return;
        }
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        int i = 1;
        switch (this.a) {
            case 0:
                dt9 dt9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(zs9.x(this.b.D0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + zs9.x(this.b.F0);
                } else {
                    str = "";
                }
                sb.append(str);
                dt9Var.b(sb.toString());
                if (this.b.U) {
                    zs9 zs9Var = this.b;
                    if (!zs9Var.V) {
                        zs9Var.y = cameraDevice;
                        if (zs9Var.k0) {
                            if (zs9Var.v0 != null || zs9Var.o0 == null) {
                                zs9Var.j.b("active camera opened; waiting for dual peer before sessions");
                                return;
                            } else {
                                zs9Var.r();
                                return;
                            }
                        }
                        zs9Var.q();
                        return;
                    }
                }
                zs9 zs9Var2 = this.b;
                if (zs9Var2.V) {
                    i = 2;
                }
                zs9Var2.l(cameraDevice, i);
                return;
            default:
                if (this.b.U && !this.b.Y) {
                    zs9 zs9Var3 = this.b;
                    if (zs9Var3.k0 && zs9Var3.p0 != null && cameraDevice.getId().equals(this.b.p0.a)) {
                        zs9 zs9Var4 = this.b;
                        zs9Var4.o0 = cameraDevice;
                        zs9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.p0.b + ", elapsedMs=" + zs9.x(this.b.y0));
                        zs9 zs9Var5 = this.b;
                        if (zs9Var5.y != null && zs9Var5.z == null && !zs9Var5.V) {
                            zs9Var5.j.b("both camera devices opened; configuring dual sessions");
                            this.b.r();
                            return;
                        }
                        return;
                    }
                }
                this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                this.b.l(cameraDevice, 1);
                return;
        }
    }
}
