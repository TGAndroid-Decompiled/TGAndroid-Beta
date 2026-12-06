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
public final class ag2 implements v22 {
    public final b32 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final nvb c;
    public final bu9 d;
    public final long e;
    public final hi1 f;
    public final dj1 h;

    public ag2(b32 b32Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, nvb nvbVar, bu9 bu9Var, long j, hi1 hi1Var, dj1 dj1Var) {
        this.a = b32Var;
        this.b = tL_premium_boostsStatus;
        this.c = nvbVar;
        this.d = bu9Var;
        this.e = j;
        this.f = hi1Var;
        this.h = dj1Var;
    }

    @Override
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                ct6 ct6Var = (ct6) selectedPhotos.values().iterator().next();
                String str = ct6Var.h;
                if (str == null) {
                    str = ct6Var.I;
                }
                if (str != null) {
                    File A = df4.A(4);
                    File file = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point d1 = ul.d1();
                    Bitmap H = rr5.H(str, null, (float) d1.x, (float) d1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    zf2 zf2Var = new zf2(new l4d(file, file, ""), H, false, (byte) 0);
                    zf2Var.X1 = this.b;
                    zf2Var.a.a = this.c;
                    zf2Var.r1 = this.d;
                    zf2Var.H1 = false;
                    zf2Var.G1 = false;
                    zf2Var.p1 = 0.2f;
                    zf2Var.h1(this.e);
                    zf2Var.K1 = new yf2(b32Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(zf2Var, obj);
                    b32Var.dismiss();
                }
            }
        } catch (Throwable th) {
            if4.g(th, true);
        }
    }

    @Override
    public final boolean I0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void h0(Object obj) {
        zf2 zf2Var = new zf2(obj, null, true, (byte) 1);
        zf2Var.X1 = this.b;
        zf2Var.a.a = this.c;
        zf2Var.r1 = this.d;
        zf2Var.h1(this.e);
        zf2Var.K1 = new yf2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(zf2Var, obj2);
    }

    @Override
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void e0() {
    }

    @Override
    public final void y0(TLRPC.User user) {
    }

    @Override
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
