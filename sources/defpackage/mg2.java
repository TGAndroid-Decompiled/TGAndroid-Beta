package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.text.Editable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class mg2 implements o22 {
    public final u22 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final k0c c;
    public final d65 d;
    public final long e;
    public final ji1 f;
    public final fj1 h;

    public mg2(u22 u22Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, k0c k0cVar, d65 d65Var, long j, ji1 ji1Var, fj1 fj1Var) {
        this.a = u22Var;
        this.b = tL_premium_boostsStatus;
        this.c = k0cVar;
        this.d = d65Var;
        this.e = j;
        this.f = ji1Var;
        this.h = fj1Var;
    }

    @Override
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        u22 u22Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = u22Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                xv6 xv6Var = (xv6) selectedPhotos.values().iterator().next();
                String str = xv6Var.h;
                if (str == null) {
                    str = xv6Var.I;
                }
                if (str != null) {
                    File B = uf4.B(4);
                    File file = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = bm.f1();
                    Bitmap H = fu5.H(str, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    lg2 lg2Var = new lg2(new lad(file, file, ""), H, false, (byte) 0);
                    lg2Var.X1 = this.b;
                    lg2Var.a.a = this.c;
                    lg2Var.r1 = this.d;
                    lg2Var.H1 = false;
                    lg2Var.G1 = false;
                    lg2Var.p1 = 0.2f;
                    lg2Var.i1(this.e);
                    lg2Var.K1 = new kg2(u22Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(lg2Var, obj);
                    u22Var.dismiss();
                }
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void j0(Object obj) {
        lg2 lg2Var = new lg2(obj, null, true, (byte) 1);
        lg2Var.X1 = this.b;
        lg2Var.a.a = this.c;
        lg2Var.r1 = this.d;
        lg2Var.i1(this.e);
        lg2Var.K1 = new kg2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(lg2Var, obj2);
    }

    @Override
    public final void s(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void u0(TLRPC.User user) {
    }

    @Override
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
