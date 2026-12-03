package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class oh8 extends ai8 {
    public final fr5 a;
    public final gi8 b;
    public final s87 c;
    public final ks6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public oh8(PhotoViewer photoViewer, gi8 gi8Var, s87 s87Var, ks6 ks6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = gi8Var;
        this.c = s87Var;
        this.d = ks6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        e0(okcVar, z, i2, false, z2);
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gi8 gi8Var = this.b;
        if (gi8Var != null) {
            return gi8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final s87 V() {
        return this.c;
    }

    @Override
    public final void c(okc okcVar) {
        ks6 ks6Var = this.d;
        if (!ks6Var.w && !ks6Var.v && !ks6Var.u && okcVar == null && TextUtils.isEmpty(ks6Var.a)) {
            return;
        }
        e0(okcVar, false, 0, true, false);
    }

    public final void e0(okc okcVar, boolean z, int i, boolean z2, boolean z3) {
        s87 s87Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            qv1 qv1Var = null;
            s87 s87Var2 = this.c;
            if (z2) {
                s87Var = s87Var2;
            } else {
                s87Var = null;
            }
            ks6 ks6Var = this.d;
            if (s87Var != null && !TextUtils.isEmpty(ks6Var.a)) {
                s87Var.y1 = ks6Var.a;
                s87Var.z1 = ks6Var.n;
            }
            if (z2 || s87Var2 == null) {
                bw1 bw1Var = photoViewer.k4;
                s87Var2 = bw1Var.F5;
                qv1Var = bw1Var.D5;
            }
            qv1 qv1Var2 = qv1Var;
            s87 s87Var3 = s87Var2;
            if (ks6Var.b) {
                bw1 bw1Var2 = photoViewer.k4;
                if (okcVar != null) {
                    k5 accountInstance = bw1Var2.getAccountInstance();
                    String str = ks6Var.I;
                    long a = photoViewer.k4.a();
                    bw1 bw1Var3 = photoViewer.k4;
                    s87 s87Var4 = bw1Var3.m4;
                    ArrayList arrayList = ks6Var.n;
                    s87 s87Var5 = s87Var;
                    int i2 = ks6Var.x;
                    boolean z4 = ks6Var.M;
                    cda.a0(i2, i, a, 0L, 0L, photoViewer.k4.j7(), accountInstance, qv1Var2, s87Var3, s87Var4, s87Var5, photoViewer.k4.y5, bw1Var3.X6(), okcVar, ks6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                s87 s87Var6 = s87Var;
                k5 accountInstance2 = bw1Var2.getAccountInstance();
                String str2 = ks6Var.I;
                long a2 = photoViewer.k4.a();
                bw1 bw1Var4 = photoViewer.k4;
                s87 s87Var7 = bw1Var4.m4;
                ArrayList arrayList2 = ks6Var.n;
                int i3 = ks6Var.x;
                boolean z5 = ks6Var.M;
                cda.a0(i3, i, a2, 0L, 0L, photoViewer.k4.j7(), accountInstance2, qv1Var2, s87Var3, s87Var7, s87Var6, photoViewer.k4.y5, bw1Var4.X6(), null, ks6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            s87 s87Var8 = s87Var;
            if (ks6Var.h != null) {
                k5 accountInstance3 = photoViewer.k4.getAccountInstance();
                String str3 = ks6Var.h;
                String str4 = ks6Var.c;
                long a3 = photoViewer.k4.a();
                bw1 bw1Var5 = photoViewer.k4;
                cda.Y(accountInstance3, str3, str4, null, a3, s87Var3, bw1Var5.m4, qv1Var2, ks6Var.n, ks6Var.r, null, ks6Var.x, s87Var8, okcVar, z, i, z3, ks6Var.a, bw1Var5.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
            } else if (ks6Var.I != null) {
                k5 accountInstance4 = photoViewer.k4.getAccountInstance();
                String str5 = ks6Var.I;
                String str6 = ks6Var.c;
                long a4 = photoViewer.k4.a();
                bw1 bw1Var6 = photoViewer.k4;
                cda.Y(accountInstance4, str5, str6, null, a4, s87Var3, bw1Var6.m4, qv1Var2, ks6Var.n, ks6Var.r, null, ks6Var.x, s87Var8, okcVar, z, i, z3, ks6Var.a, bw1Var6.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final fr5 k(int i) {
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
