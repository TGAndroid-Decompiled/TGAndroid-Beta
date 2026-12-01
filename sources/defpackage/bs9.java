package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
public final class bs9 extends CameraDevice.StateCallback {
    public final byte a;
    public final is9 b;

    public bs9(is9 is9Var, byte b) {
        this.a = b;
        this.b = is9Var;
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        is9 is9Var = this.b;
        switch (b) {
            case 0:
                is9Var.F(cameraDevice);
                return;
            default:
                is9Var.F(cameraDevice);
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
                is9 is9Var = this.b;
                if (cameraDevice == is9Var.o0) {
                    is9Var.B(cameraDevice, "disconnected", null);
                    return;
                }
                if (is9Var.U && !this.b.Y && !this.b.V) {
                    z = true;
                } else {
                    z = false;
                }
                is9 is9Var2 = this.b;
                if (is9Var2.y == cameraDevice) {
                    is9Var2.k();
                    is9Var2 = this.b;
                    is9Var2.y = null;
                }
                is9Var2.l(cameraDevice, 1);
                if (z) {
                    this.b.L(new IllegalStateException("Camera device disconnected"));
                    return;
                }
                return;
            default:
                is9 is9Var3 = this.b;
                ms9 ms9Var = is9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = is9Var3.s0;
                sb.append(arrayList.contains(cameraDevice));
                ms9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else {
                    is9Var3.B(cameraDevice, "disconnected", null);
                    return;
                }
        }
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        is9 is9Var = this.b;
        switch (b) {
            case 0:
                ms9 ms9Var = is9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(is9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = is9Var.s0;
                sb.append(arrayList.contains(cameraDevice));
                ms9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else if (cameraDevice == is9Var.o0) {
                    is9Var.B(cameraDevice, "error=" + is9.e(i) + " (" + i + ")", null);
                    return;
                } else {
                    if (is9Var.y == cameraDevice) {
                        is9Var.k();
                        is9Var.y = null;
                    }
                    is9Var.l(cameraDevice, 1);
                    is9Var.L(new IllegalStateException("Camera device error: " + is9.e(i) + " (" + i + ")"));
                    return;
                }
            default:
                ms9 ms9Var2 = is9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(is9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = is9Var.s0;
                sb2.append(arrayList2.contains(cameraDevice));
                ms9Var2.b(sb2.toString());
                if (arrayList2.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                is9Var.B(cameraDevice, "error=" + is9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + is9.e(i) + " (" + i + ")"));
                return;
        }
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        int i = 1;
        switch (this.a) {
            case 0:
                ms9 ms9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(is9.x(this.b.D0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + is9.x(this.b.F0);
                } else {
                    str = "";
                }
                sb.append(str);
                ms9Var.b(sb.toString());
                if (this.b.U) {
                    is9 is9Var = this.b;
                    if (!is9Var.V) {
                        is9Var.y = cameraDevice;
                        if (is9Var.k0) {
                            if (is9Var.v0 != null || is9Var.o0 == null) {
                                is9Var.j.b("active camera opened; waiting for dual peer before sessions");
                                return;
                            } else {
                                is9Var.r();
                                return;
                            }
                        }
                        is9Var.q();
                        return;
                    }
                }
                is9 is9Var2 = this.b;
                if (is9Var2.V) {
                    i = 2;
                }
                is9Var2.l(cameraDevice, i);
                return;
            default:
                if (this.b.U && !this.b.Y) {
                    is9 is9Var3 = this.b;
                    if (is9Var3.k0 && is9Var3.p0 != null && cameraDevice.getId().equals(this.b.p0.a)) {
                        is9 is9Var4 = this.b;
                        is9Var4.o0 = cameraDevice;
                        is9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.p0.b + ", elapsedMs=" + is9.x(this.b.y0));
                        is9 is9Var5 = this.b;
                        if (is9Var5.y != null && is9Var5.z == null && !is9Var5.V) {
                            is9Var5.j.b("both camera devices opened; configuring dual sessions");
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
