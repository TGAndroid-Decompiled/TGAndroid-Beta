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
public final class if2 implements d22 {
    public final j22 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final vsb c;
    public final l25 d;
    public final long e;
    public final oh1 f;
    public final ki1 h;

    public if2(j22 j22Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, vsb vsbVar, l25 l25Var, long j, oh1 oh1Var, ki1 ki1Var) {
        this.a = j22Var;
        this.b = tL_premium_boostsStatus;
        this.c = vsbVar;
        this.d = l25Var;
        this.e = j;
        this.f = oh1Var;
        this.h = ki1Var;
    }

    @Override
    public final boolean B0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void f0(Object obj) {
        hf2 hf2Var = new hf2(obj, null, true, (byte) 1);
        hf2Var.X1 = this.b;
        hf2Var.a.a = this.c;
        hf2Var.r1 = this.d;
        hf2Var.g1(this.e);
        hf2Var.K1 = new gf2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(hf2Var, obj2);
    }

    @Override
    public final void p(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j22 j22Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = j22Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                rr6 rr6Var = (rr6) selectedPhotos.values().iterator().next();
                String str = rr6Var.h;
                if (str == null) {
                    str = rr6Var.I;
                }
                if (str != null) {
                    File A = ud4.A(4);
                    File file = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point c1 = gl.c1();
                    Bitmap G = hq5.G(str, null, (float) c1.x, (float) c1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    hf2 hf2Var = new hf2(new m1d(file, file, ""), G, false, (byte) 0);
                    hf2Var.X1 = this.b;
                    hf2Var.a.a = this.c;
                    hf2Var.r1 = this.d;
                    hf2Var.H1 = false;
                    hf2Var.G1 = false;
                    hf2Var.p1 = 0.2f;
                    hf2Var.g1(this.e);
                    hf2Var.K1 = new gf2(j22Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(hf2Var, obj);
                    j22Var.dismiss();
                }
            }
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    @Override
    public final void L() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void q0(TLRPC.User user) {
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
