package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class gl8 extends ul8 {
    public final yt5 a;
    public final am8 b;
    public final db7 c;
    public final wu6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public gl8(PhotoViewer photoViewer, am8 am8Var, db7 db7Var, wu6 wu6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = am8Var;
        this.c = db7Var;
        this.d = wu6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        e0(bpcVar, z, i2, false, z2);
    }

    @Override
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        am8 am8Var = this.b;
        if (am8Var != null) {
            return am8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final db7 V() {
        return this.c;
    }

    @Override
    public final void c(bpc bpcVar) {
        wu6 wu6Var = this.d;
        if (!wu6Var.w && !wu6Var.v && !wu6Var.u && bpcVar == null && TextUtils.isEmpty(wu6Var.a)) {
            return;
        }
        e0(bpcVar, false, 0, true, false);
    }

    public final void e0(bpc bpcVar, boolean z, int i, boolean z2, boolean z3) {
        db7 db7Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            vv1 vv1Var = null;
            db7 db7Var2 = this.c;
            if (z2) {
                db7Var = db7Var2;
            } else {
                db7Var = null;
            }
            wu6 wu6Var = this.d;
            if (db7Var != null && !TextUtils.isEmpty(wu6Var.a)) {
                db7Var.y1 = wu6Var.a;
                db7Var.z1 = wu6Var.n;
            }
            if (z2 || db7Var2 == null) {
                gw1 gw1Var = photoViewer.k4;
                db7Var2 = gw1Var.F5;
                vv1Var = gw1Var.D5;
            }
            vv1 vv1Var2 = vv1Var;
            db7 db7Var3 = db7Var2;
            if (wu6Var.b) {
                gw1 gw1Var2 = photoViewer.k4;
                if (bpcVar != null) {
                    k5 accountInstance = gw1Var2.getAccountInstance();
                    String str = wu6Var.I;
                    long a = photoViewer.k4.a();
                    gw1 gw1Var3 = photoViewer.k4;
                    db7 db7Var4 = gw1Var3.m4;
                    ArrayList arrayList = wu6Var.n;
                    db7 db7Var5 = db7Var;
                    int i2 = wu6Var.x;
                    boolean z4 = wu6Var.M;
                    tga.a0(i2, i, a, 0L, 0L, photoViewer.k4.i7(), accountInstance, vv1Var2, db7Var3, db7Var4, db7Var5, photoViewer.k4.y5, gw1Var3.W6(), bpcVar, wu6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                db7 db7Var6 = db7Var;
                k5 accountInstance2 = gw1Var2.getAccountInstance();
                String str2 = wu6Var.I;
                long a2 = photoViewer.k4.a();
                gw1 gw1Var4 = photoViewer.k4;
                db7 db7Var7 = gw1Var4.m4;
                ArrayList arrayList2 = wu6Var.n;
                int i3 = wu6Var.x;
                boolean z5 = wu6Var.M;
                tga.a0(i3, i, a2, 0L, 0L, photoViewer.k4.i7(), accountInstance2, vv1Var2, db7Var3, db7Var7, db7Var6, photoViewer.k4.y5, gw1Var4.W6(), null, wu6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            db7 db7Var8 = db7Var;
            if (wu6Var.h != null) {
                k5 accountInstance3 = photoViewer.k4.getAccountInstance();
                String str3 = wu6Var.h;
                String str4 = wu6Var.c;
                long a3 = photoViewer.k4.a();
                gw1 gw1Var5 = photoViewer.k4;
                tga.Y(accountInstance3, str3, str4, null, a3, db7Var3, gw1Var5.m4, vv1Var2, wu6Var.n, wu6Var.r, null, wu6Var.x, db7Var8, bpcVar, z, i, z3, wu6Var.a, gw1Var5.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
            } else if (wu6Var.I != null) {
                k5 accountInstance4 = photoViewer.k4.getAccountInstance();
                String str5 = wu6Var.I;
                String str6 = wu6Var.c;
                long a4 = photoViewer.k4.a();
                gw1 gw1Var6 = photoViewer.k4;
                tga.Y(accountInstance4, str5, str6, null, a4, db7Var3, gw1Var6.m4, vv1Var2, wu6Var.n, wu6Var.r, null, wu6Var.x, db7Var8, bpcVar, z, i, z3, wu6Var.a, gw1Var6.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final yt5 k(int i) {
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
