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
public final class og2 implements o22 {
    public final vg2 a;

    public og2(vg2 vg2Var) {
        this.a = vg2Var;
    }

    @Override
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        vg2 vg2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = vg2Var.N1.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                xv6 xv6Var = (xv6) selectedPhotos.values().iterator().next();
                String str = xv6Var.h;
                if (str == null) {
                    str = xv6Var.I;
                }
                if (str != null) {
                    File B = uf4.B(4);
                    File file = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = bm.f1();
                    Bitmap H = fu5.H(str, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    lg2 lg2Var = new lg2(new lad(file, file, ""), H, false, (byte) 2);
                    lg2Var.X1 = vg2Var.U1;
                    lg2Var.H1 = false;
                    lg2Var.G1 = false;
                    lg2Var.p1 = 0.2f;
                    lg2Var.i1(vg2Var.q1.a());
                    lg2Var.K1 = new ng2(this, (byte) 0);
                    vg2Var.M0(lg2Var);
                }
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void j0(Object obj) {
        lg2 lg2Var = new lg2(obj, null, true, (byte) 3);
        vg2 vg2Var = this.a;
        lg2Var.X1 = vg2Var.U1;
        lg2Var.i1(vg2Var.q1.a());
        lg2Var.K1 = new ng2(this, (byte) 1);
        vg2Var.M0(lg2Var);
    }

    @Override
    public final void s(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void u0(TLRPC.User user) {
    }

    @Override
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
