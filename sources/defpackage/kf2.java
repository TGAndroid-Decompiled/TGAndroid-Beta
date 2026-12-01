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
public final class kf2 implements d22 {
    public final rf2 a;

    public kf2(rf2 rf2Var) {
        this.a = rf2Var;
    }

    @Override
    public final boolean B0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void f0(Object obj) {
        hf2 hf2Var = new hf2(obj, null, true, (byte) 3);
        rf2 rf2Var = this.a;
        hf2Var.X1 = rf2Var.U1;
        hf2Var.h1(rf2Var.q1.a());
        hf2Var.K1 = new jf2(this, (byte) 1);
        rf2Var.L0(hf2Var);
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
        rf2 rf2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = rf2Var.N1.p1.getSelectedPhotos();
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
                    hf2 hf2Var = new hf2(new q1d(file, file, ""), G, false, (byte) 2);
                    hf2Var.X1 = rf2Var.U1;
                    hf2Var.H1 = false;
                    hf2Var.G1 = false;
                    hf2Var.p1 = 0.2f;
                    hf2Var.h1(rf2Var.q1.a());
                    hf2Var.K1 = new jf2(this, (byte) 0);
                    rf2Var.L0(hf2Var);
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
