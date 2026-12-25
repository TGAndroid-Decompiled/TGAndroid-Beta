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
public final class qi2 implements s42 {
    public final y42 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final z6c c;
    public final ob5 d;
    public final long e;
    public final ck1 f;
    public final yk1 h;

    public qi2(y42 y42Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, z6c z6cVar, ob5 ob5Var, long j, ck1 ck1Var, yk1 yk1Var) {
        this.a = y42Var;
        this.b = tL_premium_boostsStatus;
        this.c = z6cVar;
        this.d = ob5Var;
        this.e = j;
        this.f = ck1Var;
        this.h = yk1Var;
    }

    @Override
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        y42 y42Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = y42Var.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                l17 l17Var = (l17) selectedPhotos.values().iterator().next();
                String str = l17Var.h;
                if (str == null) {
                    str = l17Var.I;
                }
                if (str != null) {
                    File B = mk4.B(4);
                    File file = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = cn.f1();
                    Bitmap H = sz5.H(str, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    pi2 pi2Var = new pi2(new rid(file, file, ""), H, false, (byte) 0);
                    pi2Var.a2 = this.b;
                    pi2Var.a.a = this.c;
                    pi2Var.u1 = this.d;
                    pi2Var.K1 = false;
                    pi2Var.J1 = false;
                    pi2Var.s1 = 0.2f;
                    pi2Var.p1(this.e);
                    pi2Var.N1 = new oi2(y42Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(pi2Var, obj);
                    y42Var.dismiss();
                }
            }
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean M0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void x0(Object obj) {
        pi2 pi2Var = new pi2(obj, null, true, (byte) 1);
        pi2Var.a2 = this.b;
        pi2Var.a.a = this.c;
        pi2Var.u1 = this.d;
        pi2Var.p1(this.e);
        pi2Var.N1 = new oi2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(pi2Var, obj2);
    }

    @Override
    public final void g0() {
    }

    @Override
    public final void j0() {
    }

    @Override
    public final void A0(TLRPC.User user) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
