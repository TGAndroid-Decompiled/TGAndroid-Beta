package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class ak8 extends nk8 {
    public final ys5 a;
    public final uk8 b;
    public final ca7 c;
    public final vt6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public ak8(PhotoViewer photoViewer, uk8 uk8Var, ca7 ca7Var, vt6 vt6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = uk8Var;
        this.c = ca7Var;
        this.d = vt6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        e0(wmcVar, z, i2, false, z2);
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        uk8 uk8Var = this.b;
        if (uk8Var != null) {
            return uk8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final ca7 V() {
        return this.c;
    }

    @Override
    public final void c(wmc wmcVar) {
        vt6 vt6Var = this.d;
        if (!vt6Var.w && !vt6Var.v && !vt6Var.u && wmcVar == null && TextUtils.isEmpty(vt6Var.a)) {
            return;
        }
        e0(wmcVar, false, 0, true, false);
    }

    public final void e0(wmc wmcVar, boolean z, int i, boolean z2, boolean z3) {
        ca7 ca7Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            wv1 wv1Var = null;
            ca7 ca7Var2 = this.c;
            if (z2) {
                ca7Var = ca7Var2;
            } else {
                ca7Var = null;
            }
            vt6 vt6Var = this.d;
            if (ca7Var != null && !TextUtils.isEmpty(vt6Var.a)) {
                ca7Var.y1 = vt6Var.a;
                ca7Var.z1 = vt6Var.n;
            }
            if (z2 || ca7Var2 == null) {
                hw1 hw1Var = photoViewer.k4;
                ca7Var2 = hw1Var.F5;
                wv1Var = hw1Var.D5;
            }
            wv1 wv1Var2 = wv1Var;
            ca7 ca7Var3 = ca7Var2;
            if (vt6Var.b) {
                hw1 hw1Var2 = photoViewer.k4;
                if (wmcVar != null) {
                    k5 accountInstance = hw1Var2.getAccountInstance();
                    String str = vt6Var.I;
                    long a = photoViewer.k4.a();
                    hw1 hw1Var3 = photoViewer.k4;
                    ca7 ca7Var4 = hw1Var3.m4;
                    ArrayList arrayList = vt6Var.n;
                    ca7 ca7Var5 = ca7Var;
                    int i2 = vt6Var.x;
                    boolean z4 = vt6Var.M;
                    ifa.a0(i2, i, a, 0L, 0L, photoViewer.k4.k7(), accountInstance, wv1Var2, ca7Var3, ca7Var4, ca7Var5, photoViewer.k4.y5, hw1Var3.Y6(), wmcVar, vt6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                ca7 ca7Var6 = ca7Var;
                k5 accountInstance2 = hw1Var2.getAccountInstance();
                String str2 = vt6Var.I;
                long a2 = photoViewer.k4.a();
                hw1 hw1Var4 = photoViewer.k4;
                ca7 ca7Var7 = hw1Var4.m4;
                ArrayList arrayList2 = vt6Var.n;
                int i3 = vt6Var.x;
                boolean z5 = vt6Var.M;
                ifa.a0(i3, i, a2, 0L, 0L, photoViewer.k4.k7(), accountInstance2, wv1Var2, ca7Var3, ca7Var7, ca7Var6, photoViewer.k4.y5, hw1Var4.Y6(), null, vt6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            ca7 ca7Var8 = ca7Var;
            if (vt6Var.h != null) {
                k5 accountInstance3 = photoViewer.k4.getAccountInstance();
                String str3 = vt6Var.h;
                String str4 = vt6Var.c;
                long a3 = photoViewer.k4.a();
                hw1 hw1Var5 = photoViewer.k4;
                ifa.Y(accountInstance3, str3, str4, null, a3, ca7Var3, hw1Var5.m4, wv1Var2, vt6Var.n, vt6Var.r, null, vt6Var.x, ca7Var8, wmcVar, z, i, z3, vt6Var.a, hw1Var5.Y6(), 0L, 0L, photoViewer.k4.k7(), photoViewer.k4.y5);
            } else if (vt6Var.I != null) {
                k5 accountInstance4 = photoViewer.k4.getAccountInstance();
                String str5 = vt6Var.I;
                String str6 = vt6Var.c;
                long a4 = photoViewer.k4.a();
                hw1 hw1Var6 = photoViewer.k4;
                ifa.Y(accountInstance4, str5, str6, null, a4, ca7Var3, hw1Var6.m4, wv1Var2, vt6Var.n, vt6Var.r, null, vt6Var.x, ca7Var8, wmcVar, z, i, z3, vt6Var.a, hw1Var6.Y6(), 0L, 0L, photoViewer.k4.k7(), photoViewer.k4.y5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final ys5 k(int i) {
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
