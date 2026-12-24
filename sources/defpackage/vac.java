package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class vac extends wt8 {
    public final a27 a;
    public final wac b;

    public vac(wac wacVar, a27 a27Var) {
        this.b = wacVar;
        this.a = a27Var;
    }

    @Override
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        hbc hbcVar = this.b.a;
        a27 a27Var = this.a;
        if (a27Var.h != null) {
            File B = ok4.B(4);
            File file = new File(B, Utilities.b.nextInt() + ".jpg");
            Point f1 = cn.f1();
            Bitmap H = wz5.H(a27Var.h, null, (float) f1.x, (float) f1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(a27Var.h);
            hbcVar.G1 = new akd(file2, file2, "");
            hbcVar.H1 = H;
            hbcVar.g2 = 0;
            hbcVar.C0.requestLayout();
            hbcVar.o1(false);
            hbcVar.B1 = null;
            hbcVar.v1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
