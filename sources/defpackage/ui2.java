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
public final class ui2 implements u42 {
    public final cj2 a;

    public ui2(cj2 cj2Var) {
        this.a = cj2Var;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        cj2 cj2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = cj2Var.Q1.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                a27 a27Var = (a27) selectedPhotos.values().iterator().next();
                String str = a27Var.h;
                if (str == null) {
                    str = a27Var.I;
                }
                if (str != null) {
                    File B = ok4.B(4);
                    File file = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = cn.f1();
                    Bitmap H = wz5.H(str, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    ri2 ri2Var = new ri2(new akd(file, file, ""), H, false, (byte) 2);
                    ri2Var.a2 = cj2Var.X1;
                    ri2Var.K1 = false;
                    ri2Var.J1 = false;
                    ri2Var.s1 = 0.2f;
                    ri2Var.p1(cj2Var.t1.a());
                    ri2Var.N1 = new ti2(this, (byte) 0);
                    cj2Var.M0(ri2Var);
                }
            }
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean N0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void y0(Object obj) {
        ri2 ri2Var = new ri2(obj, null, true, (byte) 3);
        cj2 cj2Var = this.a;
        ri2Var.a2 = cj2Var.X1;
        ri2Var.p1(cj2Var.t1.a());
        ri2Var.N1 = new ti2(this, (byte) 1);
        cj2Var.M0(ri2Var);
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void B0(TLRPC.User user) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
