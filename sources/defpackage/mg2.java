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
public final class mg2 implements v22 {
    public final b32 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final ayb c;
    public final pv2 d;
    public final long e;
    public final mi1 f;
    public final ij1 h;

    public mg2(b32 b32Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, ayb aybVar, pv2 pv2Var, long j, mi1 mi1Var, ij1 ij1Var) {
        this.a = b32Var;
        this.b = tL_premium_boostsStatus;
        this.c = aybVar;
        this.d = pv2Var;
        this.e = j;
        this.f = mi1Var;
        this.h = ij1Var;
    }

    @Override
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                uu6 uu6Var = (uu6) selectedPhotos.values().iterator().next();
                String str = uu6Var.h;
                if (str == null) {
                    str = uu6Var.I;
                }
                if (str != null) {
                    File A = xf4.A(4);
                    File file = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point e1 = bm.e1();
                    Bitmap H = st5.H(str, null, (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    lg2 lg2Var = new lg2(new c7d(file, file, ""), H, false, (byte) 0);
                    lg2Var.X1 = this.b;
                    lg2Var.a.a = this.c;
                    lg2Var.r1 = this.d;
                    lg2Var.H1 = false;
                    lg2Var.G1 = false;
                    lg2Var.p1 = 0.2f;
                    lg2Var.i1(this.e);
                    lg2Var.K1 = new kg2(b32Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(lg2Var, obj);
                    b32Var.dismiss();
                }
            }
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    @Override
    public final void T0(Object obj) {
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
    public final boolean U1() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void i1(TLRPC.User user) {
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
