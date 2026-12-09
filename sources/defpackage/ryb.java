package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class ryb extends xk8 {
    public final hu6 a;
    public final syb b;

    public ryb(syb sybVar, hu6 hu6Var) {
        this.b = sybVar;
        this.a = hu6Var;
    }

    @Override
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        dzb dzbVar = this.b.a;
        hu6 hu6Var = this.a;
        if (hu6Var.h != null) {
            File A = hf4.A(4);
            File file = new File(A, Utilities.b.nextInt() + ".jpg");
            Point e1 = bm.e1();
            Bitmap H = vs5.H(hu6Var.h, null, (float) e1.x, (float) e1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(hu6Var.h);
            dzbVar.D1 = new h5d(file2, file2, "");
            dzbVar.E1 = H;
            dzbVar.d2 = 0;
            dzbVar.z0.requestLayout();
            dzbVar.g1(false);
            dzbVar.y1 = null;
            dzbVar.n1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
