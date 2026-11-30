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
public final class qe2 implements q12 {
    public final xe2 a;

    public qe2(xe2 xe2Var) {
        this.a = xe2Var;
    }

    @Override
    public final boolean E0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void O0(vq0 vq0Var) {
        vq0Var.run();
    }

    @Override
    public final void e0(Object obj) {
        ne2 ne2Var = new ne2(obj, null, true, (byte) 3);
        xe2 xe2Var = this.a;
        ne2Var.X1 = xe2Var.Y1;
        ne2Var.g1(xe2Var.u1.a());
        ne2Var.K1 = new pe2(this, (byte) 1);
        xe2Var.R0(ne2Var);
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        xe2 xe2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = xe2Var.R1.d2.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                rp6 rp6Var = (rp6) selectedPhotos.values().iterator().next();
                String str = rp6Var.h;
                if (str == null) {
                    str = rp6Var.I;
                }
                if (str != null) {
                    File A = tc4.A(4);
                    File file = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point c1 = gl.c1();
                    Bitmap G = ho5.G(str, null, (float) c1.x, (float) c1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    ne2 ne2Var = new ne2(new vyc(file, file, ""), G, false, (byte) 2);
                    ne2Var.X1 = xe2Var.Y1;
                    ne2Var.H1 = false;
                    ne2Var.G1 = false;
                    ne2Var.p1 = 0.2f;
                    ne2Var.g1(xe2Var.u1.a());
                    ne2Var.K1 = new pe2(this, (byte) 0);
                    xe2Var.R0(ne2Var);
                }
            }
        } catch (Throwable th) {
            yc4.g(th, true);
        }
    }

    @Override
    public final void R() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
