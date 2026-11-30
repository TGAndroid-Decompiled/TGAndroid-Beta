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
public final class re2 implements q12 {
    public final ye2 a;

    public re2(ye2 ye2Var) {
        this.a = ye2Var;
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        ye2 ye2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = ye2Var.R1.d2.getSelectedPhotos();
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
                    oe2 oe2Var = new oe2(new m0d(file, file, ""), G, false, (byte) 2);
                    oe2Var.X1 = ye2Var.Y1;
                    oe2Var.H1 = false;
                    oe2Var.G1 = false;
                    oe2Var.p1 = 0.2f;
                    oe2Var.g1(ye2Var.u1.a());
                    oe2Var.K1 = new qe2(this, (byte) 0);
                    ye2Var.R0(oe2Var);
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
        oe2 oe2Var = new oe2(obj, null, true, (byte) 3);
        ye2 ye2Var = this.a;
        oe2Var.X1 = ye2Var.Y1;
        oe2Var.g1(ye2Var.u1.a());
        oe2Var.K1 = new qe2(this, (byte) 1);
        ye2Var.R0(oe2Var);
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
