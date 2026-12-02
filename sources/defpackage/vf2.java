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
public final class vf2 implements q22 {
    public final w22 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final stb c;
    public final uu2 d;
    public final long e;
    public final bi1 f;
    public final xi1 h;

    public vf2(w22 w22Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, stb stbVar, uu2 uu2Var, long j, bi1 bi1Var, xi1 xi1Var) {
        this.a = w22Var;
        this.b = tL_premium_boostsStatus;
        this.c = stbVar;
        this.d = uu2Var;
        this.e = j;
        this.f = bi1Var;
        this.h = xi1Var;
    }

    @Override
    public final void e0(Object obj) {
        uf2 uf2Var = new uf2(obj, null, true, (byte) 1);
        uf2Var.X1 = this.b;
        uf2Var.a.a = this.c;
        uf2Var.r1 = this.d;
        uf2Var.h1(this.e);
        uf2Var.K1 = new tf2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(uf2Var, obj2);
    }

    @Override
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = w22Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                ls6 ls6Var = (ls6) selectedPhotos.values().iterator().next();
                String str = ls6Var.h;
                if (str == null) {
                    str = ls6Var.I;
                }
                if (str != null) {
                    File A = qe4.A(4);
                    File file = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point c1 = ol.c1();
                    Bitmap H = cr5.H(str, null, (float) c1.x, (float) c1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    uf2 uf2Var = new uf2(new p2d(file, file, ""), H, false, (byte) 0);
                    uf2Var.X1 = this.b;
                    uf2Var.a.a = this.c;
                    uf2Var.r1 = this.d;
                    uf2Var.H1 = false;
                    uf2Var.G1 = false;
                    uf2Var.p1 = 0.2f;
                    uf2Var.h1(this.e);
                    uf2Var.K1 = new tf2(w22Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(uf2Var, obj);
                    w22Var.dismiss();
                }
            }
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean z0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
