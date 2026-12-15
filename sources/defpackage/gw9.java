package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
public final class gw9 extends CameraDevice.StateCallback {
    public final byte a;
    public final mw9 b;

    public gw9(mw9 mw9Var, byte b) {
        this.a = b;
        this.b = mw9Var;
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        mw9 mw9Var = this.b;
        switch (b) {
            case 0:
                mw9Var.G(cameraDevice);
                return;
            default:
                mw9Var.G(cameraDevice);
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
                mw9 mw9Var = this.b;
                if (cameraDevice == mw9Var.q0) {
                    mw9Var.C(cameraDevice, "disconnected", null);
                    return;
                }
                if (mw9Var.U && !this.b.Y && !this.b.V) {
                    z = true;
                } else {
                    z = false;
                }
                mw9 mw9Var2 = this.b;
                if (mw9Var2.y == cameraDevice) {
                    mw9Var2.l();
                    mw9Var2 = this.b;
                    mw9Var2.y = null;
                }
                mw9Var2.m(cameraDevice, 1);
                if (z) {
                    this.b.M(new IllegalStateException("Camera device disconnected"));
                    return;
                }
                return;
            default:
                mw9 mw9Var3 = this.b;
                qw9 qw9Var = mw9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = mw9Var3.u0;
                sb.append(arrayList.contains(cameraDevice));
                qw9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else {
                    mw9Var3.C(cameraDevice, "disconnected", null);
                    return;
                }
        }
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        mw9 mw9Var = this.b;
        switch (b) {
            case 0:
                qw9 qw9Var = mw9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(mw9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = mw9Var.u0;
                sb.append(arrayList.contains(cameraDevice));
                qw9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else if (cameraDevice == mw9Var.q0) {
                    mw9Var.C(cameraDevice, "error=" + mw9.e(i) + " (" + i + ")", null);
                    return;
                } else {
                    if (mw9Var.y == cameraDevice) {
                        mw9Var.l();
                        mw9Var.y = null;
                    }
                    mw9Var.m(cameraDevice, 1);
                    mw9Var.M(new IllegalStateException("Camera device error: " + mw9.e(i) + " (" + i + ")"));
                    return;
                }
            default:
                qw9 qw9Var2 = mw9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(mw9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = mw9Var.u0;
                sb2.append(arrayList2.contains(cameraDevice));
                qw9Var2.b(sb2.toString());
                if (arrayList2.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                mw9Var.C(cameraDevice, "error=" + mw9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + mw9.e(i) + " (" + i + ")"));
                return;
        }
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        int i = 1;
        switch (this.a) {
            case 0:
                qw9 qw9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(mw9.y(this.b.F0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + mw9.y(this.b.H0);
                } else {
                    str = "";
                }
                sb.append(str);
                qw9Var.b(sb.toString());
                if (this.b.U) {
                    mw9 mw9Var = this.b;
                    if (!mw9Var.V) {
                        mw9Var.y = cameraDevice;
                        if (mw9Var.m0) {
                            if (mw9Var.x0 != null || mw9Var.q0 == null) {
                                mw9Var.j.b("active camera opened; waiting for dual peer before sessions");
                                return;
                            } else {
                                mw9Var.s();
                                return;
                            }
                        }
                        mw9Var.r();
                        return;
                    }
                }
                mw9 mw9Var2 = this.b;
                if (mw9Var2.V) {
                    i = 2;
                }
                mw9Var2.m(cameraDevice, i);
                return;
            default:
                if (this.b.U && !this.b.Y) {
                    mw9 mw9Var3 = this.b;
                    if (mw9Var3.m0 && mw9Var3.r0 != null && cameraDevice.getId().equals(this.b.r0.a)) {
                        mw9 mw9Var4 = this.b;
                        mw9Var4.q0 = cameraDevice;
                        mw9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.r0.b + ", elapsedMs=" + mw9.y(this.b.A0));
                        mw9 mw9Var5 = this.b;
                        if (mw9Var5.y != null && mw9Var5.z == null && !mw9Var5.V) {
                            mw9Var5.j.b("both camera devices opened; configuring dual sessions");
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
