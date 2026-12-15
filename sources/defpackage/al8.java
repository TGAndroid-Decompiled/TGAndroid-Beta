package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class al8 extends ol8 {
    public final tt5 a;
    public final ul8 b;
    public final xa7 c;
    public final qu6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public al8(PhotoViewer photoViewer, ul8 ul8Var, xa7 xa7Var, qu6 qu6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = ul8Var;
        this.c = xa7Var;
        this.d = qu6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        e0(qocVar, z, i2, false, z2);
    }

    @Override
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ul8 ul8Var = this.b;
        if (ul8Var != null) {
            return ul8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final xa7 V() {
        return this.c;
    }

    @Override
    public final void c(qoc qocVar) {
        qu6 qu6Var = this.d;
        if (!qu6Var.w && !qu6Var.v && !qu6Var.u && qocVar == null && TextUtils.isEmpty(qu6Var.a)) {
            return;
        }
        e0(qocVar, false, 0, true, false);
    }

    public final void e0(qoc qocVar, boolean z, int i, boolean z2, boolean z3) {
        xa7 xa7Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            vv1 vv1Var = null;
            xa7 xa7Var2 = this.c;
            if (z2) {
                xa7Var = xa7Var2;
            } else {
                xa7Var = null;
            }
            qu6 qu6Var = this.d;
            if (xa7Var != null && !TextUtils.isEmpty(qu6Var.a)) {
                xa7Var.y1 = qu6Var.a;
                xa7Var.z1 = qu6Var.n;
            }
            if (z2 || xa7Var2 == null) {
                gw1 gw1Var = photoViewer.k4;
                xa7Var2 = gw1Var.F5;
                vv1Var = gw1Var.D5;
            }
            vv1 vv1Var2 = vv1Var;
            xa7 xa7Var3 = xa7Var2;
            if (qu6Var.b) {
                gw1 gw1Var2 = photoViewer.k4;
                if (qocVar != null) {
                    k5 accountInstance = gw1Var2.getAccountInstance();
                    String str = qu6Var.I;
                    long a = photoViewer.k4.a();
                    gw1 gw1Var3 = photoViewer.k4;
                    xa7 xa7Var4 = gw1Var3.m4;
                    ArrayList arrayList = qu6Var.n;
                    xa7 xa7Var5 = xa7Var;
                    int i2 = qu6Var.x;
                    boolean z4 = qu6Var.M;
                    nga.a0(i2, i, a, 0L, 0L, photoViewer.k4.i7(), accountInstance, vv1Var2, xa7Var3, xa7Var4, xa7Var5, photoViewer.k4.y5, gw1Var3.W6(), qocVar, qu6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                xa7 xa7Var6 = xa7Var;
                k5 accountInstance2 = gw1Var2.getAccountInstance();
                String str2 = qu6Var.I;
                long a2 = photoViewer.k4.a();
                gw1 gw1Var4 = photoViewer.k4;
                xa7 xa7Var7 = gw1Var4.m4;
                ArrayList arrayList2 = qu6Var.n;
                int i3 = qu6Var.x;
                boolean z5 = qu6Var.M;
                nga.a0(i3, i, a2, 0L, 0L, photoViewer.k4.i7(), accountInstance2, vv1Var2, xa7Var3, xa7Var7, xa7Var6, photoViewer.k4.y5, gw1Var4.W6(), null, qu6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            xa7 xa7Var8 = xa7Var;
            if (qu6Var.h != null) {
                k5 accountInstance3 = photoViewer.k4.getAccountInstance();
                String str3 = qu6Var.h;
                String str4 = qu6Var.c;
                long a3 = photoViewer.k4.a();
                gw1 gw1Var5 = photoViewer.k4;
                nga.Y(accountInstance3, str3, str4, null, a3, xa7Var3, gw1Var5.m4, vv1Var2, qu6Var.n, qu6Var.r, null, qu6Var.x, xa7Var8, qocVar, z, i, z3, qu6Var.a, gw1Var5.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
            } else if (qu6Var.I != null) {
                k5 accountInstance4 = photoViewer.k4.getAccountInstance();
                String str5 = qu6Var.I;
                String str6 = qu6Var.c;
                long a4 = photoViewer.k4.a();
                gw1 gw1Var6 = photoViewer.k4;
                nga.Y(accountInstance4, str5, str6, null, a4, xa7Var3, gw1Var6.m4, vv1Var2, qu6Var.n, qu6Var.r, null, qu6Var.x, xa7Var8, qocVar, z, i, z3, qu6Var.a, gw1Var6.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final tt5 k(int i) {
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
