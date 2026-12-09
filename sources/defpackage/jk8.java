package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class jk8 extends xk8 {
    public final zs5 a;
    public final dl8 b;
    public final pa7 c;
    public final hu6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public jk8(PhotoViewer photoViewer, dl8 dl8Var, pa7 pa7Var, hu6 hu6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = dl8Var;
        this.c = pa7Var;
        this.d = hu6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        e0(gncVar, z, i2, false, z2);
    }

    @Override
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        dl8 dl8Var = this.b;
        if (dl8Var != null) {
            return dl8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final pa7 V() {
        return this.c;
    }

    @Override
    public final void c(gnc gncVar) {
        hu6 hu6Var = this.d;
        if (!hu6Var.w && !hu6Var.v && !hu6Var.u && gncVar == null && TextUtils.isEmpty(hu6Var.a)) {
            return;
        }
        e0(gncVar, false, 0, true, false);
    }

    public final void e0(gnc gncVar, boolean z, int i, boolean z2, boolean z3) {
        pa7 pa7Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            zv1 zv1Var = null;
            pa7 pa7Var2 = this.c;
            if (z2) {
                pa7Var = pa7Var2;
            } else {
                pa7Var = null;
            }
            hu6 hu6Var = this.d;
            if (pa7Var != null && !TextUtils.isEmpty(hu6Var.a)) {
                pa7Var.y1 = hu6Var.a;
                pa7Var.z1 = hu6Var.n;
            }
            if (z2 || pa7Var2 == null) {
                kw1 kw1Var = photoViewer.k4;
                pa7Var2 = kw1Var.F5;
                zv1Var = kw1Var.D5;
            }
            zv1 zv1Var2 = zv1Var;
            pa7 pa7Var3 = pa7Var2;
            if (hu6Var.b) {
                kw1 kw1Var2 = photoViewer.k4;
                if (gncVar != null) {
                    k5 accountInstance = kw1Var2.getAccountInstance();
                    String str = hu6Var.I;
                    long a = photoViewer.k4.a();
                    kw1 kw1Var3 = photoViewer.k4;
                    pa7 pa7Var4 = kw1Var3.m4;
                    ArrayList arrayList = hu6Var.n;
                    pa7 pa7Var5 = pa7Var;
                    int i2 = hu6Var.x;
                    boolean z4 = hu6Var.M;
                    qfa.a0(i2, i, a, 0L, 0L, photoViewer.k4.j7(), accountInstance, zv1Var2, pa7Var3, pa7Var4, pa7Var5, photoViewer.k4.y5, kw1Var3.X6(), gncVar, hu6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                pa7 pa7Var6 = pa7Var;
                k5 accountInstance2 = kw1Var2.getAccountInstance();
                String str2 = hu6Var.I;
                long a2 = photoViewer.k4.a();
                kw1 kw1Var4 = photoViewer.k4;
                pa7 pa7Var7 = kw1Var4.m4;
                ArrayList arrayList2 = hu6Var.n;
                int i3 = hu6Var.x;
                boolean z5 = hu6Var.M;
                qfa.a0(i3, i, a2, 0L, 0L, photoViewer.k4.j7(), accountInstance2, zv1Var2, pa7Var3, pa7Var7, pa7Var6, photoViewer.k4.y5, kw1Var4.X6(), null, hu6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            pa7 pa7Var8 = pa7Var;
            if (hu6Var.h != null) {
                k5 accountInstance3 = photoViewer.k4.getAccountInstance();
                String str3 = hu6Var.h;
                String str4 = hu6Var.c;
                long a3 = photoViewer.k4.a();
                kw1 kw1Var5 = photoViewer.k4;
                qfa.Y(accountInstance3, str3, str4, null, a3, pa7Var3, kw1Var5.m4, zv1Var2, hu6Var.n, hu6Var.r, null, hu6Var.x, pa7Var8, gncVar, z, i, z3, hu6Var.a, kw1Var5.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
            } else if (hu6Var.I != null) {
                k5 accountInstance4 = photoViewer.k4.getAccountInstance();
                String str5 = hu6Var.I;
                String str6 = hu6Var.c;
                long a4 = photoViewer.k4.a();
                kw1 kw1Var6 = photoViewer.k4;
                qfa.Y(accountInstance4, str5, str6, null, a4, pa7Var3, kw1Var6.m4, zv1Var2, hu6Var.n, hu6Var.r, null, hu6Var.x, pa7Var8, gncVar, z, i, z3, hu6Var.a, kw1Var6.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final zs5 k(int i) {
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
