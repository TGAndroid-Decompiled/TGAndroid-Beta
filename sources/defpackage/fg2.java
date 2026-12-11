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
public final class fg2 implements v22 {
    public final mg2 a;

    public fg2(mg2 mg2Var) {
        this.a = mg2Var;
    }

    @Override
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        mg2 mg2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = mg2Var.N1.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                vt6 vt6Var = (vt6) selectedPhotos.values().iterator().next();
                String str = vt6Var.h;
                if (str == null) {
                    str = vt6Var.I;
                }
                if (str != null) {
                    File A = gf4.A(4);
                    File file = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point e1 = am.e1();
                    Bitmap H = us5.H(str, null, (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    cg2 cg2Var = new cg2(new x4d(file, file, ""), H, false, (byte) 2);
                    cg2Var.X1 = mg2Var.U1;
                    cg2Var.H1 = false;
                    cg2Var.G1 = false;
                    cg2Var.p1 = 0.2f;
                    cg2Var.i1(mg2Var.q1.a());
                    cg2Var.K1 = new eg2(this, (byte) 0);
                    mg2Var.L0(cg2Var);
                }
            }
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    @Override
    public final boolean E0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void m(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void o0(Object obj) {
        cg2 cg2Var = new cg2(obj, null, true, (byte) 3);
        mg2 mg2Var = this.a;
        cg2Var.X1 = mg2Var.U1;
        cg2Var.i1(mg2Var.q1.a());
        cg2Var.K1 = new eg2(this, (byte) 1);
        mg2Var.L0(cg2Var);
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void z0(TLRPC.User user) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
