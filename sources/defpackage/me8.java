package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class me8 extends ye8 {
    public final lo5 a;
    public final ef8 b;
    public final y57 c;
    public final rp6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public me8(PhotoViewer photoViewer, ef8 ef8Var, y57 y57Var, rp6 rp6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = ef8Var;
        this.c = y57Var;
        this.d = rp6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        e0(fhcVar, z, i2, false, z2);
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ef8 ef8Var = this.b;
        if (ef8Var != null) {
            return ef8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final y57 V() {
        return this.c;
    }

    @Override
    public final void c(fhc fhcVar) {
        rp6 rp6Var = this.d;
        if (!rp6Var.w && !rp6Var.v && !rp6Var.u && fhcVar == null && TextUtils.isEmpty(rp6Var.a)) {
            return;
        }
        e0(fhcVar, false, 0, true, false);
    }

    public final void e0(fhc fhcVar, boolean z, int i, boolean z2, boolean z3) {
        y57 y57Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            ru1 ru1Var = null;
            y57 y57Var2 = this.c;
            if (z2) {
                y57Var = y57Var2;
            } else {
                y57Var = null;
            }
            rp6 rp6Var = this.d;
            if (y57Var != null && !TextUtils.isEmpty(rp6Var.a)) {
                y57Var.y1 = rp6Var.a;
                y57Var.z1 = rp6Var.n;
            }
            if (z2 || y57Var2 == null) {
                cv1 cv1Var = photoViewer.k4;
                y57Var2 = cv1Var.F5;
                ru1Var = cv1Var.D5;
            }
            ru1 ru1Var2 = ru1Var;
            y57 y57Var3 = y57Var2;
            if (rp6Var.b) {
                cv1 cv1Var2 = photoViewer.k4;
                if (fhcVar != null) {
                    k5 accountInstance = cv1Var2.getAccountInstance();
                    String str = rp6Var.I;
                    long a = photoViewer.k4.a();
                    cv1 cv1Var3 = photoViewer.k4;
                    y57 y57Var4 = cv1Var3.m4;
                    ArrayList arrayList = rp6Var.n;
                    y57 y57Var5 = y57Var;
                    int i2 = rp6Var.x;
                    boolean z4 = rp6Var.M;
                    eaa.a0(i2, i, a, 0L, 0L, photoViewer.k4.j7(), accountInstance, ru1Var2, y57Var3, y57Var4, y57Var5, photoViewer.k4.y5, cv1Var3.W6(), fhcVar, rp6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                y57 y57Var6 = y57Var;
                k5 accountInstance2 = cv1Var2.getAccountInstance();
                String str2 = rp6Var.I;
                long a2 = photoViewer.k4.a();
                cv1 cv1Var4 = photoViewer.k4;
                y57 y57Var7 = cv1Var4.m4;
                ArrayList arrayList2 = rp6Var.n;
                int i3 = rp6Var.x;
                boolean z5 = rp6Var.M;
                eaa.a0(i3, i, a2, 0L, 0L, photoViewer.k4.j7(), accountInstance2, ru1Var2, y57Var3, y57Var7, y57Var6, photoViewer.k4.y5, cv1Var4.W6(), null, rp6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            y57 y57Var8 = y57Var;
            if (rp6Var.h != null) {
                k5 accountInstance3 = photoViewer.k4.getAccountInstance();
                String str3 = rp6Var.h;
                String str4 = rp6Var.c;
                long a3 = photoViewer.k4.a();
                cv1 cv1Var5 = photoViewer.k4;
                eaa.Y(accountInstance3, str3, str4, null, a3, y57Var3, cv1Var5.m4, ru1Var2, rp6Var.n, rp6Var.r, null, rp6Var.x, y57Var8, fhcVar, z, i, z3, rp6Var.a, cv1Var5.W6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
            } else if (rp6Var.I != null) {
                k5 accountInstance4 = photoViewer.k4.getAccountInstance();
                String str5 = rp6Var.I;
                String str6 = rp6Var.c;
                long a4 = photoViewer.k4.a();
                cv1 cv1Var6 = photoViewer.k4;
                eaa.Y(accountInstance4, str5, str6, null, a4, y57Var3, cv1Var6.m4, ru1Var2, rp6Var.n, rp6Var.r, null, rp6Var.x, y57Var8, fhcVar, z, i, z3, rp6Var.a, cv1Var6.W6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final lo5 k(int i) {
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
