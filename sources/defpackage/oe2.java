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
public final class oe2 implements q12 {
    public final s12 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final kqb c;
    public final t05 d;
    public final long e;
    public final ch1 f;
    public final yh1 h;

    public oe2(s12 s12Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, kqb kqbVar, t05 t05Var, long j, ch1 ch1Var, yh1 yh1Var) {
        this.a = s12Var;
        this.b = tL_premium_boostsStatus;
        this.c = kqbVar;
        this.d = t05Var;
        this.e = j;
        this.f = ch1Var;
        this.h = yh1Var;
    }

    @Override
    public final boolean E0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void O0(vq0 vq0Var) {
        vq0Var.run();
    }

    @Override
    public final void e0(Object obj) {
        ne2 ne2Var = new ne2(obj, null, true, (byte) 1);
        ne2Var.X1 = this.b;
        ne2Var.a.a = this.c;
        ne2Var.r1 = this.d;
        ne2Var.g1(this.e);
        ne2Var.K1 = new me2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(ne2Var, obj2);
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = s12Var.d2.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                rp6 rp6Var = (rp6) selectedPhotos.values().iterator().next();
                String str = rp6Var.h;
                if (str == null) {
                    str = rp6Var.I;
                }
                if (str != null) {
                    File A = tc4.A(4);
                    File file = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point c1 = gl.c1();
                    Bitmap G = ho5.G(str, null, (float) c1.x, (float) c1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    ne2 ne2Var = new ne2(new vyc(file, file, ""), G, false, (byte) 0);
                    ne2Var.X1 = this.b;
                    ne2Var.a.a = this.c;
                    ne2Var.r1 = this.d;
                    ne2Var.H1 = false;
                    ne2Var.G1 = false;
                    ne2Var.p1 = 0.2f;
                    ne2Var.g1(this.e);
                    ne2Var.K1 = new me2(s12Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(ne2Var, obj);
                    s12Var.dismiss();
                }
            }
        } catch (Throwable th) {
            yc4.g(th, true);
        }
    }

    @Override
    public final void R() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
