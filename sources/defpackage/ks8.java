package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class ks8 extends ws8 {
    public final vz5 a;
    public final ct8 b;
    public final qh7 c;
    public final l17 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public ks8(PhotoViewer photoViewer, ct8 ct8Var, qh7 qh7Var, l17 l17Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = ct8Var;
        this.c = qh7Var;
        this.d = l17Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.E4.o();
    }

    @Override
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        e0(bzcVar, z, i2, false, z2);
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ct8 ct8Var = this.b;
        if (ct8Var != null) {
            return ct8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final qh7 V() {
        return this.c;
    }

    @Override
    public final void c(bzc bzcVar) {
        l17 l17Var = this.d;
        if (!l17Var.w && !l17Var.v && !l17Var.u && bzcVar == null && TextUtils.isEmpty(l17Var.a)) {
            return;
        }
        e0(bzcVar, false, 0, true, false);
    }

    public final void e0(bzc bzcVar, boolean z, int i, boolean z2, boolean z3) {
        qh7 qh7Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.n4 != null) {
            lx1 lx1Var = null;
            qh7 qh7Var2 = this.c;
            if (z2) {
                qh7Var = qh7Var2;
            } else {
                qh7Var = null;
            }
            l17 l17Var = this.d;
            if (qh7Var != null && !TextUtils.isEmpty(l17Var.a)) {
                qh7Var.y1 = l17Var.a;
                qh7Var.z1 = l17Var.n;
            }
            if (z2 || qh7Var2 == null) {
                wx1 wx1Var = photoViewer.n4;
                qh7Var2 = wx1Var.J5;
                lx1Var = wx1Var.H5;
            }
            lx1 lx1Var2 = lx1Var;
            qh7 qh7Var3 = qh7Var2;
            if (l17Var.b) {
                wx1 wx1Var2 = photoViewer.n4;
                if (bzcVar != null) {
                    k5 accountInstance = wx1Var2.getAccountInstance();
                    String str = l17Var.I;
                    long a = photoViewer.n4.a();
                    wx1 wx1Var3 = photoViewer.n4;
                    qh7 qh7Var4 = wx1Var3.q4;
                    ArrayList arrayList = l17Var.n;
                    qh7 qh7Var5 = qh7Var;
                    int i2 = l17Var.x;
                    boolean z4 = l17Var.M;
                    epa.a0(i2, i, a, 0L, 0L, photoViewer.n4.q7(), accountInstance, lx1Var2, qh7Var3, qh7Var4, qh7Var5, photoViewer.n4.C5, wx1Var3.e7(), bzcVar, l17Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                qh7 qh7Var6 = qh7Var;
                k5 accountInstance2 = wx1Var2.getAccountInstance();
                String str2 = l17Var.I;
                long a2 = photoViewer.n4.a();
                wx1 wx1Var4 = photoViewer.n4;
                qh7 qh7Var7 = wx1Var4.q4;
                ArrayList arrayList2 = l17Var.n;
                int i3 = l17Var.x;
                boolean z5 = l17Var.M;
                epa.a0(i3, i, a2, 0L, 0L, photoViewer.n4.q7(), accountInstance2, lx1Var2, qh7Var3, qh7Var7, qh7Var6, photoViewer.n4.C5, wx1Var4.e7(), null, l17Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            qh7 qh7Var8 = qh7Var;
            if (l17Var.h != null) {
                k5 accountInstance3 = photoViewer.n4.getAccountInstance();
                String str3 = l17Var.h;
                String str4 = l17Var.c;
                long a3 = photoViewer.n4.a();
                wx1 wx1Var5 = photoViewer.n4;
                epa.Y(accountInstance3, str3, str4, null, a3, qh7Var3, wx1Var5.q4, lx1Var2, l17Var.n, l17Var.r, null, l17Var.x, qh7Var8, bzcVar, z, i, z3, l17Var.a, wx1Var5.e7(), 0L, 0L, photoViewer.n4.q7(), photoViewer.n4.C5);
            } else if (l17Var.I != null) {
                k5 accountInstance4 = photoViewer.n4.getAccountInstance();
                String str5 = l17Var.I;
                String str6 = l17Var.c;
                long a4 = photoViewer.n4.a();
                wx1 wx1Var6 = photoViewer.n4;
                epa.Y(accountInstance4, str5, str6, null, a4, qh7Var3, wx1Var6.q4, lx1Var2, l17Var.n, l17Var.r, null, l17Var.x, qh7Var8, bzcVar, z, i, z3, l17Var.a, wx1Var6.e7(), 0L, 0L, photoViewer.n4.q7(), photoViewer.n4.C5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final vz5 k(int i) {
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
