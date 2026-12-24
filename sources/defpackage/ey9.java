package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
public final class ey9 extends CameraDevice.StateCallback {
    public final byte a;
    public final ky9 b;

    public ey9(ky9 ky9Var, byte b) {
        this.a = b;
        this.b = ky9Var;
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                ky9Var.G(cameraDevice);
                return;
            default:
                ky9Var.G(cameraDevice);
                return;
        }
    }

    @Override
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean z;
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.u0.contains(cameraDevice));
                if (this.b.u0.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                ky9 ky9Var = this.b;
                if (cameraDevice == ky9Var.q0) {
                    ky9Var.C(cameraDevice, "disconnected", null);
                    return;
                }
                if (ky9Var.U && !this.b.Y && !this.b.V) {
                    z = true;
                } else {
                    z = false;
                }
                ky9 ky9Var2 = this.b;
                if (ky9Var2.y == cameraDevice) {
                    ky9Var2.l();
                    ky9Var2 = this.b;
                    ky9Var2.y = null;
                }
                ky9Var2.m(cameraDevice, 1);
                if (z) {
                    this.b.M(new IllegalStateException("Camera device disconnected"));
                    return;
                }
                return;
            default:
                ky9 ky9Var3 = this.b;
                oy9 oy9Var = ky9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = ky9Var3.u0;
                sb.append(arrayList.contains(cameraDevice));
                oy9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else {
                    ky9Var3.C(cameraDevice, "disconnected", null);
                    return;
                }
        }
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                oy9 oy9Var = ky9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(ky9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = ky9Var.u0;
                sb.append(arrayList.contains(cameraDevice));
                oy9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else if (cameraDevice == ky9Var.q0) {
                    ky9Var.C(cameraDevice, "error=" + ky9.e(i) + " (" + i + ")", null);
                    return;
                } else {
                    if (ky9Var.y == cameraDevice) {
                        ky9Var.l();
                        ky9Var.y = null;
                    }
                    ky9Var.m(cameraDevice, 1);
                    ky9Var.M(new IllegalStateException("Camera device error: " + ky9.e(i) + " (" + i + ")"));
                    return;
                }
            default:
                oy9 oy9Var2 = ky9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(ky9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = ky9Var.u0;
                sb2.append(arrayList2.contains(cameraDevice));
                oy9Var2.b(sb2.toString());
                if (arrayList2.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                ky9Var.C(cameraDevice, "error=" + ky9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + ky9.e(i) + " (" + i + ")"));
                return;
        }
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        int i = 1;
        switch (this.a) {
            case 0:
                oy9 oy9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(ky9.y(this.b.F0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + ky9.y(this.b.H0);
                } else {
                    str = "";
                }
                sb.append(str);
                oy9Var.b(sb.toString());
                if (this.b.U) {
                    ky9 ky9Var = this.b;
                    if (!ky9Var.V) {
                        ky9Var.y = cameraDevice;
                        if (ky9Var.m0) {
                            if (ky9Var.x0 != null || ky9Var.q0 == null) {
                                ky9Var.j.b("active camera opened; waiting for dual peer before sessions");
                                return;
                            } else {
                                ky9Var.s();
                                return;
                            }
                        }
                        ky9Var.r();
                        return;
                    }
                }
                ky9 ky9Var2 = this.b;
                if (ky9Var2.V) {
                    i = 2;
                }
                ky9Var2.m(cameraDevice, i);
                return;
            default:
                if (this.b.U && !this.b.Y) {
                    ky9 ky9Var3 = this.b;
                    if (ky9Var3.m0 && ky9Var3.r0 != null && cameraDevice.getId().equals(this.b.r0.a)) {
                        ky9 ky9Var4 = this.b;
                        ky9Var4.q0 = cameraDevice;
                        ky9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.r0.b + ", elapsedMs=" + ky9.y(this.b.A0));
                        ky9 ky9Var5 = this.b;
                        if (ky9Var5.y != null && ky9Var5.z == null && !ky9Var5.V) {
                            ky9Var5.j.b("both camera devices opened; configuring dual sessions");
                            this.b.s();
                            return;
                        }
                        return;
                    }
                }
                this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                this.b.m(cameraDevice, 1);
                return;
        }
    }
}
