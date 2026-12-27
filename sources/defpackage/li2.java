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
public final class li2 implements n42 {
    public final ti2 a;

    public li2(ti2 ti2Var) {
        this.a = ti2Var;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        ti2 ti2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = ti2Var.Q1.s1.getSelectedPhotos();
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
                    ii2 ii2Var = new ii2(new h3f(file, file, ""), H, false, (byte) 2);
                    ii2Var.a2 = ti2Var.X1;
                    ii2Var.K1 = false;
                    ii2Var.J1 = false;
                    ii2Var.s1 = 0.2f;
                    ii2Var.p1(ti2Var.t1.a());
                    ii2Var.N1 = new ki2(this, (byte) 0);
                    ti2Var.M0(ii2Var);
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
        ii2 ii2Var = new ii2(obj, null, true, (byte) 3);
        ti2 ti2Var = this.a;
        ii2Var.a2 = ti2Var.X1;
        ii2Var.p1(ti2Var.t1.a());
        ii2Var.N1 = new ki2(this, (byte) 1);
        ti2Var.M0(ii2Var);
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
