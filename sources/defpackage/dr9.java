package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
public final class dr9 extends CameraDevice.StateCallback {
    public final byte a;
    public final jr9 b;

    public dr9(jr9 jr9Var, byte b) {
        this.a = b;
        this.b = jr9Var;
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                jr9Var.J(cameraDevice);
                return;
            default:
                jr9Var.J(cameraDevice);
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
                jr9 jr9Var = this.b;
                if (cameraDevice == jr9Var.s0) {
                    jr9Var.C(cameraDevice, "disconnected", null);
                    return;
                }
                if (jr9Var.V && !this.b.Z && !this.b.W) {
                    z = true;
                } else {
                    z = false;
                }
                jr9 jr9Var2 = this.b;
                if (jr9Var2.y == cameraDevice) {
                    jr9Var2.k();
                    jr9Var2 = this.b;
                    jr9Var2.y = null;
                }
                jr9Var2.l(cameraDevice, 1);
                if (z) {
                    this.b.Q(new IllegalStateException("Camera device disconnected"));
                    return;
                }
                return;
            default:
                jr9 jr9Var3 = this.b;
                mr9 mr9Var = jr9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = jr9Var3.w0;
                sb.append(arrayList.contains(cameraDevice));
                mr9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else {
                    jr9Var3.C(cameraDevice, "disconnected", null);
                    return;
                }
        }
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                mr9 mr9Var = jr9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(jr9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = jr9Var.w0;
                sb.append(arrayList.contains(cameraDevice));
                mr9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else if (cameraDevice == jr9Var.s0) {
                    jr9Var.C(cameraDevice, "error=" + jr9.e(i) + " (" + i + ")", null);
                    return;
                } else {
                    if (jr9Var.y == cameraDevice) {
                        jr9Var.k();
                        jr9Var.y = null;
                    }
                    jr9Var.l(cameraDevice, 1);
                    jr9Var.Q(new IllegalStateException("Camera device error: " + jr9.e(i) + " (" + i + ")"));
                    return;
                }
            default:
                mr9 mr9Var2 = jr9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(jr9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = jr9Var.w0;
                sb2.append(arrayList2.contains(cameraDevice));
                mr9Var2.b(sb2.toString());
                if (arrayList2.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                jr9Var.C(cameraDevice, "error=" + jr9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + jr9.e(i) + " (" + i + ")"));
                return;
        }
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        int i = 1;
        switch (this.a) {
            case 0:
                mr9 mr9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(jr9.y(this.b.H0));
                if (this.b.X) {
                    str = ", switchElapsedMs=" + jr9.y(this.b.J0);
                } else {
                    str = "";
                }
                sb.append(str);
                mr9Var.b(sb.toString());
                if (this.b.V) {
                    jr9 jr9Var = this.b;
                    if (!jr9Var.W) {
                        jr9Var.y = cameraDevice;
                        boolean z = jr9Var.n0;
                        jr9 jr9Var2 = this.b;
                        if (z) {
                            if (jr9Var2.z0 != null || jr9Var2.s0 == null) {
                                jr9Var2.j.b("active camera opened; waiting for dual peer before sessions");
                                return;
                            } else {
                                jr9Var2.s();
                                return;
                            }
                        }
                        jr9Var2.r();
                        return;
                    }
                }
                jr9 jr9Var3 = this.b;
                if (jr9Var3.W) {
                    i = 2;
                }
                jr9Var3.l(cameraDevice, i);
                return;
            default:
                if (this.b.V && !this.b.Z && this.b.n0 && this.b.t0 != null && cameraDevice.getId().equals(this.b.t0.a)) {
                    jr9 jr9Var4 = this.b;
                    jr9Var4.s0 = cameraDevice;
                    jr9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.t0.b + ", elapsedMs=" + jr9.y(this.b.C0));
                    jr9 jr9Var5 = this.b;
                    if (jr9Var5.y != null && jr9Var5.z == null && !jr9Var5.W) {
                        jr9Var5.j.b("both camera devices opened; configuring dual sessions");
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
