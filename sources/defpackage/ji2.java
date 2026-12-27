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
public final class ji2 implements n42 {
    public final t42 a;
    public final opc b;
    public final krd c;
    public final kb5 d;
    public final long e;
    public final yj1 f;
    public final uk1 h;

    public ji2(t42 t42Var, opc opcVar, krd krdVar, kb5 kb5Var, long j, yj1 yj1Var, uk1 uk1Var) {
        this.a = t42Var;
        this.b = opcVar;
        this.c = krdVar;
        this.d = kb5Var;
        this.e = j;
        this.f = yj1Var;
        this.h = uk1Var;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        t42 t42Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = t42Var.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                t17 t17Var = (t17) selectedPhotos.values().iterator().next();
                String str = t17Var.h;
                if (str == null) {
                    str = t17Var.I;
                }
                if (str != null) {
                    File B = hk4.B(4);
                    File file = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = an.f1();
                    Bitmap H = nz5.H(str, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    ii2 ii2Var = new ii2(new h3f(file, file, ""), H, false, (byte) 0);
                    ii2Var.a2 = this.b;
                    ii2Var.a.a = this.c;
                    ii2Var.u1 = this.d;
                    ii2Var.K1 = false;
                    ii2Var.J1 = false;
                    ii2Var.s1 = 0.2f;
                    ii2Var.p1(this.e);
                    ii2Var.N1 = new hi2(t42Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(ii2Var, obj);
                    t42Var.dismiss();
                }
            }
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    @Override
    public final boolean K0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void s(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void z0(Object obj) {
        ii2 ii2Var = new ii2(obj, null, true, (byte) 1);
        ii2Var.a2 = this.b;
        ii2Var.a.a = this.c;
        ii2Var.u1 = this.d;
        ii2Var.p1(this.e);
        ii2Var.N1 = new hi2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(ii2Var, obj2);
    }

    @Override
    public final void N() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
