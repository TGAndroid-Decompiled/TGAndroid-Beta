package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class el8 extends sl8 {
    public final wt5 a;
    public final yl8 b;
    public final bb7 c;
    public final uu6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public el8(PhotoViewer photoViewer, yl8 yl8Var, bb7 bb7Var, uu6 uu6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = yl8Var;
        this.c = bb7Var;
        this.d = uu6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        e0(zocVar, z, i2, false, z2);
    }

    @Override
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yl8 yl8Var = this.b;
        if (yl8Var != null) {
            return yl8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final bb7 V() {
        return this.c;
    }

    @Override
    public final void c(zoc zocVar) {
        uu6 uu6Var = this.d;
        if (!uu6Var.w && !uu6Var.v && !uu6Var.u && zocVar == null && TextUtils.isEmpty(uu6Var.a)) {
            return;
        }
        e0(zocVar, false, 0, true, false);
    }

    public final void e0(zoc zocVar, boolean z, int i, boolean z2, boolean z3) {
        bb7 bb7Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            vv1 vv1Var = null;
            bb7 bb7Var2 = this.c;
            if (z2) {
                bb7Var = bb7Var2;
            } else {
                bb7Var = null;
            }
            uu6 uu6Var = this.d;
            if (bb7Var != null && !TextUtils.isEmpty(uu6Var.a)) {
                bb7Var.y1 = uu6Var.a;
                bb7Var.z1 = uu6Var.n;
            }
            if (z2 || bb7Var2 == null) {
                gw1 gw1Var = photoViewer.k4;
                bb7Var2 = gw1Var.F5;
                vv1Var = gw1Var.D5;
            }
            vv1 vv1Var2 = vv1Var;
            bb7 bb7Var3 = bb7Var2;
            if (uu6Var.b) {
                gw1 gw1Var2 = photoViewer.k4;
                if (zocVar != null) {
                    k5 accountInstance = gw1Var2.getAccountInstance();
                    String str = uu6Var.I;
                    long a = photoViewer.k4.a();
                    gw1 gw1Var3 = photoViewer.k4;
                    bb7 bb7Var4 = gw1Var3.m4;
                    ArrayList arrayList = uu6Var.n;
                    bb7 bb7Var5 = bb7Var;
                    int i2 = uu6Var.x;
                    boolean z4 = uu6Var.M;
                    rga.a0(i2, i, a, 0L, 0L, photoViewer.k4.i7(), accountInstance, vv1Var2, bb7Var3, bb7Var4, bb7Var5, photoViewer.k4.y5, gw1Var3.W6(), zocVar, uu6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                bb7 bb7Var6 = bb7Var;
                k5 accountInstance2 = gw1Var2.getAccountInstance();
                String str2 = uu6Var.I;
                long a2 = photoViewer.k4.a();
                gw1 gw1Var4 = photoViewer.k4;
                bb7 bb7Var7 = gw1Var4.m4;
                ArrayList arrayList2 = uu6Var.n;
                int i3 = uu6Var.x;
                boolean z5 = uu6Var.M;
                rga.a0(i3, i, a2, 0L, 0L, photoViewer.k4.i7(), accountInstance2, vv1Var2, bb7Var3, bb7Var7, bb7Var6, photoViewer.k4.y5, gw1Var4.W6(), null, uu6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            bb7 bb7Var8 = bb7Var;
            if (uu6Var.h != null) {
                k5 accountInstance3 = photoViewer.k4.getAccountInstance();
                String str3 = uu6Var.h;
                String str4 = uu6Var.c;
                long a3 = photoViewer.k4.a();
                gw1 gw1Var5 = photoViewer.k4;
                rga.Y(accountInstance3, str3, str4, null, a3, bb7Var3, gw1Var5.m4, vv1Var2, uu6Var.n, uu6Var.r, null, uu6Var.x, bb7Var8, zocVar, z, i, z3, uu6Var.a, gw1Var5.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
            } else if (uu6Var.I != null) {
                k5 accountInstance4 = photoViewer.k4.getAccountInstance();
                String str5 = uu6Var.I;
                String str6 = uu6Var.c;
                long a4 = photoViewer.k4.a();
                gw1 gw1Var6 = photoViewer.k4;
                rga.Y(accountInstance4, str5, str6, null, a4, bb7Var3, gw1Var6.m4, vv1Var2, uu6Var.n, uu6Var.r, null, uu6Var.x, bb7Var8, zocVar, z, i, z3, uu6Var.a, gw1Var6.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final wt5 k(int i) {
        return this.a;
    }

    @Override
    public final boolean o() {
        if (this.b != null && this.e) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean q() {
        if (this.b != null && this.f) {
            return true;
        }
        return false;
    }
}
