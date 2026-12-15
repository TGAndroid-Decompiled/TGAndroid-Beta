package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class dl8 extends rl8 {
    public final vt5 a;
    public final xl8 b;
    public final ab7 c;
    public final tu6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public dl8(PhotoViewer photoViewer, xl8 xl8Var, ab7 ab7Var, tu6 tu6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = xl8Var;
        this.c = ab7Var;
        this.d = tu6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        e0(xocVar, z, i2, false, z2);
    }

    @Override
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        xl8 xl8Var = this.b;
        if (xl8Var != null) {
            return xl8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final ab7 V() {
        return this.c;
    }

    @Override
    public final void c(xoc xocVar) {
        tu6 tu6Var = this.d;
        if (!tu6Var.w && !tu6Var.v && !tu6Var.u && xocVar == null && TextUtils.isEmpty(tu6Var.a)) {
            return;
        }
        e0(xocVar, false, 0, true, false);
    }

    public final void e0(xoc xocVar, boolean z, int i, boolean z2, boolean z3) {
        ab7 ab7Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            vv1 vv1Var = null;
            ab7 ab7Var2 = this.c;
            if (z2) {
                ab7Var = ab7Var2;
            } else {
                ab7Var = null;
            }
            tu6 tu6Var = this.d;
            if (ab7Var != null && !TextUtils.isEmpty(tu6Var.a)) {
                ab7Var.y1 = tu6Var.a;
                ab7Var.z1 = tu6Var.n;
            }
            if (z2 || ab7Var2 == null) {
                gw1 gw1Var = photoViewer.k4;
                ab7Var2 = gw1Var.F5;
                vv1Var = gw1Var.D5;
            }
            vv1 vv1Var2 = vv1Var;
            ab7 ab7Var3 = ab7Var2;
            if (tu6Var.b) {
                gw1 gw1Var2 = photoViewer.k4;
                if (xocVar != null) {
                    k5 accountInstance = gw1Var2.getAccountInstance();
                    String str = tu6Var.I;
                    long a = photoViewer.k4.a();
                    gw1 gw1Var3 = photoViewer.k4;
                    ab7 ab7Var4 = gw1Var3.m4;
                    ArrayList arrayList = tu6Var.n;
                    ab7 ab7Var5 = ab7Var;
                    int i2 = tu6Var.x;
                    boolean z4 = tu6Var.M;
                    qga.a0(i2, i, a, 0L, 0L, photoViewer.k4.i7(), accountInstance, vv1Var2, ab7Var3, ab7Var4, ab7Var5, photoViewer.k4.y5, gw1Var3.W6(), xocVar, tu6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                ab7 ab7Var6 = ab7Var;
                k5 accountInstance2 = gw1Var2.getAccountInstance();
                String str2 = tu6Var.I;
                long a2 = photoViewer.k4.a();
                gw1 gw1Var4 = photoViewer.k4;
                ab7 ab7Var7 = gw1Var4.m4;
                ArrayList arrayList2 = tu6Var.n;
                int i3 = tu6Var.x;
                boolean z5 = tu6Var.M;
                qga.a0(i3, i, a2, 0L, 0L, photoViewer.k4.i7(), accountInstance2, vv1Var2, ab7Var3, ab7Var7, ab7Var6, photoViewer.k4.y5, gw1Var4.W6(), null, tu6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            ab7 ab7Var8 = ab7Var;
            if (tu6Var.h != null) {
                k5 accountInstance3 = photoViewer.k4.getAccountInstance();
                String str3 = tu6Var.h;
                String str4 = tu6Var.c;
                long a3 = photoViewer.k4.a();
                gw1 gw1Var5 = photoViewer.k4;
                qga.Y(accountInstance3, str3, str4, null, a3, ab7Var3, gw1Var5.m4, vv1Var2, tu6Var.n, tu6Var.r, null, tu6Var.x, ab7Var8, xocVar, z, i, z3, tu6Var.a, gw1Var5.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
            } else if (tu6Var.I != null) {
                k5 accountInstance4 = photoViewer.k4.getAccountInstance();
                String str5 = tu6Var.I;
                String str6 = tu6Var.c;
                long a4 = photoViewer.k4.a();
                gw1 gw1Var6 = photoViewer.k4;
                qga.Y(accountInstance4, str5, str6, null, a4, ab7Var3, gw1Var6.m4, vv1Var2, tu6Var.n, tu6Var.r, null, tu6Var.x, ab7Var8, xocVar, z, i, z3, tu6Var.a, gw1Var6.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final vt5 k(int i) {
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
