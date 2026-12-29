package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class om8 extends zm8 {
    public final cu5 a;
    public final fn8 b;
    public final dc7 c;
    public final bw6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public om8(PhotoViewer photoViewer, fn8 fn8Var, dc7 dc7Var, bw6 bw6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = fn8Var;
        this.c = dc7Var;
        this.d = bw6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.E4.o();
    }

    @Override
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        e0(ydfVar, z, i2, false, z2);
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        fn8 fn8Var = this.b;
        if (fn8Var != null) {
            return fn8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final dc7 V() {
        return this.c;
    }

    @Override
    public final void c(ydf ydfVar) {
        bw6 bw6Var = this.d;
        if (!bw6Var.w && !bw6Var.v && !bw6Var.u && ydfVar == null && TextUtils.isEmpty(bw6Var.a)) {
            return;
        }
        e0(ydfVar, false, 0, true, false);
    }

    public final void e0(ydf ydfVar, boolean z, int i, boolean z2, boolean z3) {
        dc7 dc7Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.n4 != null) {
            pv1 pv1Var = null;
            dc7 dc7Var2 = this.c;
            if (z2) {
                dc7Var = dc7Var2;
            } else {
                dc7Var = null;
            }
            bw6 bw6Var = this.d;
            if (dc7Var != null && !TextUtils.isEmpty(bw6Var.a)) {
                dc7Var.y1 = bw6Var.a;
                dc7Var.z1 = bw6Var.n;
            }
            if (z2 || dc7Var2 == null) {
                yv1 yv1Var = photoViewer.n4;
                dc7Var2 = yv1Var.K5;
                pv1Var = yv1Var.I5;
            }
            pv1 pv1Var2 = pv1Var;
            dc7 dc7Var3 = dc7Var2;
            if (bw6Var.b) {
                yv1 yv1Var2 = photoViewer.n4;
                if (ydfVar != null) {
                    j5 accountInstance = yv1Var2.getAccountInstance();
                    String str = bw6Var.I;
                    long a = photoViewer.n4.a();
                    yv1 yv1Var3 = photoViewer.n4;
                    dc7 dc7Var4 = yv1Var3.q4;
                    ArrayList arrayList = bw6Var.n;
                    dc7 dc7Var5 = dc7Var;
                    int i2 = bw6Var.x;
                    boolean z4 = bw6Var.M;
                    oha.a0(i2, i, a, 0L, 0L, photoViewer.n4.t7(), accountInstance, pv1Var2, dc7Var3, dc7Var4, dc7Var5, photoViewer.n4.D5, yv1Var3.h7(), ydfVar, bw6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                dc7 dc7Var6 = dc7Var;
                j5 accountInstance2 = yv1Var2.getAccountInstance();
                String str2 = bw6Var.I;
                long a2 = photoViewer.n4.a();
                yv1 yv1Var4 = photoViewer.n4;
                dc7 dc7Var7 = yv1Var4.q4;
                ArrayList arrayList2 = bw6Var.n;
                int i3 = bw6Var.x;
                boolean z5 = bw6Var.M;
                oha.a0(i3, i, a2, 0L, 0L, photoViewer.n4.t7(), accountInstance2, pv1Var2, dc7Var3, dc7Var7, dc7Var6, photoViewer.n4.D5, yv1Var4.h7(), null, bw6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            dc7 dc7Var8 = dc7Var;
            if (bw6Var.h != null) {
                j5 accountInstance3 = photoViewer.n4.getAccountInstance();
                String str3 = bw6Var.h;
                String str4 = bw6Var.c;
                long a3 = photoViewer.n4.a();
                yv1 yv1Var5 = photoViewer.n4;
                oha.Y(accountInstance3, str3, str4, null, a3, dc7Var3, yv1Var5.q4, pv1Var2, bw6Var.n, bw6Var.r, null, bw6Var.x, dc7Var8, ydfVar, z, i, z3, bw6Var.a, yv1Var5.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
            } else if (bw6Var.I != null) {
                j5 accountInstance4 = photoViewer.n4.getAccountInstance();
                String str5 = bw6Var.I;
                String str6 = bw6Var.c;
                long a4 = photoViewer.n4.a();
                yv1 yv1Var6 = photoViewer.n4;
                oha.Y(accountInstance4, str5, str6, null, a4, dc7Var3, yv1Var6.q4, pv1Var2, bw6Var.n, bw6Var.r, null, bw6Var.x, dc7Var8, ydfVar, z, i, z3, bw6Var.a, yv1Var6.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final cu5 k(int i) {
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
