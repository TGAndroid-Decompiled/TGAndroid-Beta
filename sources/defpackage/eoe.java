package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class eoe extends zm8 {
    public final bw6 a;
    public final sv8 b;

    public eoe(sv8 sv8Var, bw6 bw6Var) {
        this.b = sv8Var;
        this.a = bw6Var;
    }

    @Override
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        ooe ooeVar = (ooe) this.b.b;
        bw6 bw6Var = this.a;
        if (bw6Var.h != null) {
            File B = pg4.B(4);
            File file = new File(B, Utilities.b.nextInt() + ".jpg");
            Point f1 = nm.f1();
            Bitmap H = zt5.H(bw6Var.h, null, (float) f1.x, (float) f1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(bw6Var.h);
            ooeVar.G1 = new nxf(file2, file2, "");
            ooeVar.H1 = H;
            ooeVar.g2 = 0;
            ooeVar.C0.requestLayout();
            ooeVar.o1(false);
            ooeVar.B1 = null;
            ooeVar.w1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
