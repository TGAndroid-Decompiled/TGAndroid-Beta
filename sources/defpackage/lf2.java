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
public final class lf2 implements m22 {
    public final o22 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final wqb c;
    public final p15 d;
    public final long e;
    public final ai1 f;
    public final wi1 h;

    public lf2(o22 o22Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, wqb wqbVar, p15 p15Var, long j, ai1 ai1Var, wi1 wi1Var) {
        this.a = o22Var;
        this.b = tL_premium_boostsStatus;
        this.c = wqbVar;
        this.d = p15Var;
        this.e = j;
        this.f = ai1Var;
        this.h = wi1Var;
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o22 o22Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = o22Var.d2.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                lq6 lq6Var = (lq6) selectedPhotos.values().iterator().next();
                String str = lq6Var.h;
                if (str == null) {
                    str = lq6Var.I;
                }
                if (str != null) {
                    File z5 = ad4.z(4);
                    File file = new File(z5, Utilities.b.nextInt() + ".jpg");
                    Point b1 = hm.b1();
                    Bitmap G = dp5.G(str, null, (float) b1.x, (float) b1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    kf2 kf2Var = new kf2(new fzc(file, file, ""), G, false, (byte) 0);
                    kf2Var.X1 = this.b;
                    kf2Var.a.a = this.c;
                    kf2Var.r1 = this.d;
                    kf2Var.H1 = false;
                    kf2Var.G1 = false;
                    kf2Var.p1 = 0.2f;
                    kf2Var.h1(this.e);
                    kf2Var.K1 = new jf2(o22Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(kf2Var, obj);
                    o22Var.dismiss();
                }
            }
        } catch (Throwable th) {
            fd4.g(th, true);
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean O0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void c1(vr0 vr0Var) {
        vr0Var.run();
    }

    @Override
    public final void v0(Object obj) {
        kf2 kf2Var = new kf2(obj, null, true, (byte) 1);
        kf2Var.X1 = this.b;
        kf2Var.a.a = this.c;
        kf2Var.r1 = this.d;
        kf2Var.h1(this.e);
        kf2Var.K1 = new jf2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(kf2Var, obj2);
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
