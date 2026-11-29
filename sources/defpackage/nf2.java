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
public final class nf2 implements m22 {
    public final uf2 a;

    public nf2(uf2 uf2Var) {
        this.a = uf2Var;
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        uf2 uf2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = uf2Var.R1.d2.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                lq6 lq6Var = (lq6) selectedPhotos.values().iterator().next();
                String str = lq6Var.h;
                if (str == null) {
                    str = lq6Var.I;
                }
                if (str != null) {
                    File z5 = ad4.z(4);
                    File file = new File(z5, Utilities.b.nextInt() + ".jpg");
                    Point b1 = hm.b1();
                    Bitmap G = dp5.G(str, null, (float) b1.x, (float) b1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    kf2 kf2Var = new kf2(new fzc(file, file, ""), G, false, (byte) 2);
                    kf2Var.X1 = uf2Var.Y1;
                    kf2Var.H1 = false;
                    kf2Var.G1 = false;
                    kf2Var.p1 = 0.2f;
                    kf2Var.h1(uf2Var.u1.a());
                    kf2Var.K1 = new mf2(this, (byte) 0);
                    uf2Var.R0(kf2Var);
                }
            }
        } catch (Throwable th) {
            fd4.g(th, true);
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
    public final void c1(vr0 vr0Var) {
        vr0Var.run();
    }

    @Override
    public final void v0(Object obj) {
        kf2 kf2Var = new kf2(obj, null, true, (byte) 3);
        uf2 uf2Var = this.a;
        kf2Var.X1 = uf2Var.Y1;
        kf2Var.h1(uf2Var.u1.a());
        kf2Var.K1 = new mf2(this, (byte) 1);
        uf2Var.R0(kf2Var);
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
