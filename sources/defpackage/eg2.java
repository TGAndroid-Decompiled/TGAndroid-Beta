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
public final class eg2 implements z22 {
    public final f32 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final iwb c;
    public final xu9 d;
    public final long e;
    public final li1 f;
    public final hj1 h;

    public eg2(f32 f32Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, iwb iwbVar, xu9 xu9Var, long j, li1 li1Var, hj1 hj1Var) {
        this.a = f32Var;
        this.b = tL_premium_boostsStatus;
        this.c = iwbVar;
        this.d = xu9Var;
        this.e = j;
        this.f = li1Var;
        this.h = hj1Var;
    }

    @Override
    public final void K(Object obj) {
        dg2 dg2Var = new dg2(obj, null, true, (byte) 1);
        dg2Var.X1 = this.b;
        dg2Var.a.a = this.c;
        dg2Var.r1 = this.d;
        dg2Var.h1(this.e);
        dg2Var.K1 = new cg2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(dg2Var, obj2);
    }

    @Override
    public final void l(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f32 f32Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = f32Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                hu6 hu6Var = (hu6) selectedPhotos.values().iterator().next();
                String str = hu6Var.h;
                if (str == null) {
                    str = hu6Var.I;
                }
                if (str != null) {
                    File A = hf4.A(4);
                    File file = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point e1 = bm.e1();
                    Bitmap H = vs5.H(str, null, (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    dg2 dg2Var = new dg2(new h5d(file, file, ""), H, false, (byte) 0);
                    dg2Var.X1 = this.b;
                    dg2Var.a.a = this.c;
                    dg2Var.r1 = this.d;
                    dg2Var.H1 = false;
                    dg2Var.G1 = false;
                    dg2Var.p1 = 0.2f;
                    dg2Var.h1(this.e);
                    dg2Var.K1 = new cg2(f32Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(dg2Var, obj);
                    f32Var.dismiss();
                }
            }
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    @Override
    public final boolean z0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void H() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
