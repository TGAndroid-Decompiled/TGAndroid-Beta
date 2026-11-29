package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class gtb extends if8 {
    public final lq6 a;
    public final htb b;

    public gtb(htb htbVar, lq6 lq6Var) {
        this.b = htbVar;
        this.a = lq6Var;
    }

    @Override
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        stb stbVar = this.b.a;
        lq6 lq6Var = this.a;
        if (lq6Var.h != null) {
            File z3 = ad4.z(4);
            File file = new File(z3, Utilities.b.nextInt() + ".jpg");
            Point b1 = hm.b1();
            Bitmap G = dp5.G(lq6Var.h, null, (float) b1.x, (float) b1.y, true);
            try {
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(lq6Var.h);
            stbVar.D1 = new fzc(file2, file2, "");
            stbVar.E1 = G;
            stbVar.d2 = 0;
            stbVar.z0.requestLayout();
            stbVar.g1(false);
            stbVar.y1 = null;
            stbVar.n1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
