package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class kt8 extends wt8 {
    public final zz5 a;
    public final cu8 b;
    public final fi7 c;
    public final a27 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public kt8(PhotoViewer photoViewer, cu8 cu8Var, fi7 fi7Var, a27 a27Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = cu8Var;
        this.c = fi7Var;
        this.d = a27Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.E4.o();
    }

    @Override
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        e0(n0dVar, z, i2, false, z2);
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        cu8 cu8Var = this.b;
        if (cu8Var != null) {
            return cu8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final fi7 V() {
        return this.c;
    }

    @Override
    public final void c(n0d n0dVar) {
        a27 a27Var = this.d;
        if (!a27Var.w && !a27Var.v && !a27Var.u && n0dVar == null && TextUtils.isEmpty(a27Var.a)) {
            return;
        }
        e0(n0dVar, false, 0, true, false);
    }

    public final void e0(n0d n0dVar, boolean z, int i, boolean z2, boolean z3) {
        fi7 fi7Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.n4 != null) {
            nx1 nx1Var = null;
            fi7 fi7Var2 = this.c;
            if (z2) {
                fi7Var = fi7Var2;
            } else {
                fi7Var = null;
            }
            a27 a27Var = this.d;
            if (fi7Var != null && !TextUtils.isEmpty(a27Var.a)) {
                fi7Var.y1 = a27Var.a;
                fi7Var.z1 = a27Var.n;
            }
            if (z2 || fi7Var2 == null) {
                yx1 yx1Var = photoViewer.n4;
                fi7Var2 = yx1Var.J5;
                nx1Var = yx1Var.H5;
            }
            nx1 nx1Var2 = nx1Var;
            fi7 fi7Var3 = fi7Var2;
            if (a27Var.b) {
                yx1 yx1Var2 = photoViewer.n4;
                if (n0dVar != null) {
                    k5 accountInstance = yx1Var2.getAccountInstance();
                    String str = a27Var.I;
                    long a = photoViewer.n4.a();
                    yx1 yx1Var3 = photoViewer.n4;
                    fi7 fi7Var4 = yx1Var3.q4;
                    ArrayList arrayList = a27Var.n;
                    fi7 fi7Var5 = fi7Var;
                    int i2 = a27Var.x;
                    boolean z4 = a27Var.M;
                    eqa.a0(i2, i, a, 0L, 0L, photoViewer.n4.q7(), accountInstance, nx1Var2, fi7Var3, fi7Var4, fi7Var5, photoViewer.n4.C5, yx1Var3.e7(), n0dVar, a27Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                fi7 fi7Var6 = fi7Var;
                k5 accountInstance2 = yx1Var2.getAccountInstance();
                String str2 = a27Var.I;
                long a2 = photoViewer.n4.a();
                yx1 yx1Var4 = photoViewer.n4;
                fi7 fi7Var7 = yx1Var4.q4;
                ArrayList arrayList2 = a27Var.n;
                int i3 = a27Var.x;
                boolean z5 = a27Var.M;
                eqa.a0(i3, i, a2, 0L, 0L, photoViewer.n4.q7(), accountInstance2, nx1Var2, fi7Var3, fi7Var7, fi7Var6, photoViewer.n4.C5, yx1Var4.e7(), null, a27Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            fi7 fi7Var8 = fi7Var;
            if (a27Var.h != null) {
                k5 accountInstance3 = photoViewer.n4.getAccountInstance();
                String str3 = a27Var.h;
                String str4 = a27Var.c;
                long a3 = photoViewer.n4.a();
                yx1 yx1Var5 = photoViewer.n4;
                eqa.Y(accountInstance3, str3, str4, null, a3, fi7Var3, yx1Var5.q4, nx1Var2, a27Var.n, a27Var.r, null, a27Var.x, fi7Var8, n0dVar, z, i, z3, a27Var.a, yx1Var5.e7(), 0L, 0L, photoViewer.n4.q7(), photoViewer.n4.C5);
            } else if (a27Var.I != null) {
                k5 accountInstance4 = photoViewer.n4.getAccountInstance();
                String str5 = a27Var.I;
                String str6 = a27Var.c;
                long a4 = photoViewer.n4.a();
                yx1 yx1Var6 = photoViewer.n4;
                eqa.Y(accountInstance4, str5, str6, null, a4, fi7Var3, yx1Var6.q4, nx1Var2, a27Var.n, a27Var.r, null, a27Var.x, fi7Var8, n0dVar, z, i, z3, a27Var.a, yx1Var6.e7(), 0L, 0L, photoViewer.n4.q7(), photoViewer.n4.C5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final zz5 k(int i) {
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
