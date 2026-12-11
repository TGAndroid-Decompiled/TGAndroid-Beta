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
public final class dg2 implements v22 {
    public final b32 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final ewb c;
    public final a55 d;
    public final long e;
    public final ji1 f;
    public final fj1 h;

    public dg2(b32 b32Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, ewb ewbVar, a55 a55Var, long j, ji1 ji1Var, fj1 fj1Var) {
        this.a = b32Var;
        this.b = tL_premium_boostsStatus;
        this.c = ewbVar;
        this.d = a55Var;
        this.e = j;
        this.f = ji1Var;
        this.h = fj1Var;
    }

    @Override
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                vt6 vt6Var = (vt6) selectedPhotos.values().iterator().next();
                String str = vt6Var.h;
                if (str == null) {
                    str = vt6Var.I;
                }
                if (str != null) {
                    File A = gf4.A(4);
                    File file = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point e1 = am.e1();
                    Bitmap H = us5.H(str, null, (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    cg2 cg2Var = new cg2(new x4d(file, file, ""), H, false, (byte) 0);
                    cg2Var.X1 = this.b;
                    cg2Var.a.a = this.c;
                    cg2Var.r1 = this.d;
                    cg2Var.H1 = false;
                    cg2Var.G1 = false;
                    cg2Var.p1 = 0.2f;
                    cg2Var.i1(this.e);
                    cg2Var.K1 = new bg2(b32Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(cg2Var, obj);
                    b32Var.dismiss();
                }
            }
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    @Override
    public final boolean E0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void m(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void o0(Object obj) {
        cg2 cg2Var = new cg2(obj, null, true, (byte) 1);
        cg2Var.X1 = this.b;
        cg2Var.a.a = this.c;
        cg2Var.r1 = this.d;
        cg2Var.i1(this.e);
        cg2Var.K1 = new bg2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(cg2Var, obj2);
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void z0(TLRPC.User user) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
