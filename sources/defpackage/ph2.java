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
public final class ph2 implements x32 {
    public final d42 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final f6c c;
    public final ha5 d;
    public final long e;
    public final gj1 f;
    public final ck1 h;

    public ph2(d42 d42Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, f6c f6cVar, ha5 ha5Var, long j, gj1 gj1Var, ck1 ck1Var) {
        this.a = d42Var;
        this.b = tL_premium_boostsStatus;
        this.c = f6cVar;
        this.d = ha5Var;
        this.e = j;
        this.f = gj1Var;
        this.h = ck1Var;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d42 d42Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = d42Var.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                p07 p07Var = (p07) selectedPhotos.values().iterator().next();
                String str = p07Var.h;
                if (str == null) {
                    str = p07Var.I;
                }
                if (str != null) {
                    File A = kj4.A(4);
                    File file = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point e1 = cm.e1();
                    Bitmap H = py5.H(str, null, (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    oh2 oh2Var = new oh2(new mhd(file, file, ""), H, false, (byte) 0);
                    oh2Var.a2 = this.b;
                    oh2Var.a.a = this.c;
                    oh2Var.u1 = this.d;
                    oh2Var.K1 = false;
                    oh2Var.J1 = false;
                    oh2Var.s1 = 0.2f;
                    oh2Var.p1(this.e);
                    oh2Var.N1 = new nh2(d42Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(oh2Var, obj);
                    d42Var.dismiss();
                }
            }
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override
    public final boolean J0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void w0(Object obj) {
        oh2 oh2Var = new oh2(obj, null, true, (byte) 1);
        oh2Var.a2 = this.b;
        oh2Var.a.a = this.c;
        oh2Var.u1 = this.d;
        oh2Var.p1(this.e);
        oh2Var.N1 = new nh2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(oh2Var, obj2);
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void C0(TLRPC.User user) {
    }

    @Override
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
