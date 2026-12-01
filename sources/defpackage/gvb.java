package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class gvb extends kh8 {
    public final sr6 a;
    public final hvb b;

    public gvb(hvb hvbVar, sr6 sr6Var) {
        this.b = hvbVar;
        this.a = sr6Var;
    }

    @Override
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        svb svbVar = this.b.a;
        sr6 sr6Var = this.a;
        if (sr6Var.h != null) {
            File A = vd4.A(4);
            File file = new File(A, Utilities.b.nextInt() + ".jpg");
            Point c1 = gl.c1();
            Bitmap G = iq5.G(sr6Var.h, null, (float) c1.x, (float) c1.y, true);
            try {
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(sr6Var.h);
            svbVar.D1 = new p1d(file2, file2, "");
            svbVar.E1 = G;
            svbVar.d2 = 0;
            svbVar.z0.requestLayout();
            svbVar.f1(false);
            svbVar.y1 = null;
            svbVar.m1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
