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
public final class pe2 implements q12 {
    public final s12 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final trb c;
    public final o15 d;
    public final long e;
    public final ch1 f;
    public final yh1 h;

    public pe2(s12 s12Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, trb trbVar, o15 o15Var, long j, ch1 ch1Var, yh1 yh1Var) {
        this.a = s12Var;
        this.b = tL_premium_boostsStatus;
        this.c = trbVar;
        this.d = o15Var;
        this.e = j;
        this.f = ch1Var;
        this.h = yh1Var;
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = s12Var.d2.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                uq6 uq6Var = (uq6) selectedPhotos.values().iterator().next();
                String str = uq6Var.h;
                if (str == null) {
                    str = uq6Var.I;
                }
                if (str != null) {
                    File A = zc4.A(4);
                    File file = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point c1 = hl.c1();
                    Bitmap G = lp5.G(str, null, (float) c1.x, (float) c1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    oe2 oe2Var = new oe2(new m0d(file, file, ""), G, false, (byte) 0);
                    oe2Var.X1 = this.b;
                    oe2Var.a.a = this.c;
                    oe2Var.r1 = this.d;
                    oe2Var.H1 = false;
                    oe2Var.G1 = false;
                    oe2Var.p1 = 0.2f;
                    oe2Var.g1(this.e);
                    oe2Var.K1 = new ne2(s12Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(oe2Var, obj);
                    s12Var.dismiss();
                }
            }
        } catch (Throwable th) {
            ed4.g(th, true);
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
    public final void b1(vq0 vq0Var) {
        vq0Var.run();
    }

    @Override
    public final void v0(Object obj) {
        oe2 oe2Var = new oe2(obj, null, true, (byte) 1);
        oe2Var.X1 = this.b;
        oe2Var.a.a = this.c;
        oe2Var.r1 = this.d;
        oe2Var.g1(this.e);
        oe2Var.K1 = new ne2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(oe2Var, obj2);
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
