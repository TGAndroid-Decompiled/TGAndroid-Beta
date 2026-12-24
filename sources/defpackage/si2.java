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
public final class si2 implements u42 {
    public final a52 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final h8c c;
    public final qb5 d;
    public final long e;
    public final ek1 f;
    public final al1 h;

    public si2(a52 a52Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, h8c h8cVar, qb5 qb5Var, long j, ek1 ek1Var, al1 al1Var) {
        this.a = a52Var;
        this.b = tL_premium_boostsStatus;
        this.c = h8cVar;
        this.d = qb5Var;
        this.e = j;
        this.f = ek1Var;
        this.h = al1Var;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        a52 a52Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = a52Var.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                a27 a27Var = (a27) selectedPhotos.values().iterator().next();
                String str = a27Var.h;
                if (str == null) {
                    str = a27Var.I;
                }
                if (str != null) {
                    File B = ok4.B(4);
                    File file = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = cn.f1();
                    Bitmap H = wz5.H(str, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    ri2 ri2Var = new ri2(new akd(file, file, ""), H, false, (byte) 0);
                    ri2Var.a2 = this.b;
                    ri2Var.a.a = this.c;
                    ri2Var.u1 = this.d;
                    ri2Var.K1 = false;
                    ri2Var.J1 = false;
                    ri2Var.s1 = 0.2f;
                    ri2Var.p1(this.e);
                    ri2Var.N1 = new qi2(a52Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(ri2Var, obj);
                    a52Var.dismiss();
                }
            }
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean N0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void y0(Object obj) {
        ri2 ri2Var = new ri2(obj, null, true, (byte) 1);
        ri2Var.a2 = this.b;
        ri2Var.a.a = this.c;
        ri2Var.u1 = this.d;
        ri2Var.p1(this.e);
        ri2Var.N1 = new qi2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(ri2Var, obj2);
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void B0(TLRPC.User user) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
