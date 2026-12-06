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
public final class cg2 implements v22 {
    public final jg2 a;

    public cg2(jg2 jg2Var) {
        this.a = jg2Var;
    }

    @Override
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        jg2 jg2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = jg2Var.N1.p1.getSelectedPhotos();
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
                    zf2 zf2Var = new zf2(new l4d(file, file, ""), H, false, (byte) 2);
                    zf2Var.X1 = jg2Var.U1;
                    zf2Var.H1 = false;
                    zf2Var.G1 = false;
                    zf2Var.p1 = 0.2f;
                    zf2Var.h1(jg2Var.q1.a());
                    zf2Var.K1 = new bg2(this, (byte) 0);
                    jg2Var.L0(zf2Var);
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
        zf2 zf2Var = new zf2(obj, null, true, (byte) 3);
        jg2 jg2Var = this.a;
        zf2Var.X1 = jg2Var.U1;
        zf2Var.h1(jg2Var.q1.a());
        zf2Var.K1 = new bg2(this, (byte) 1);
        jg2Var.L0(zf2Var);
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
