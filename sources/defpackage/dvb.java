package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class dvb extends hh8 {
    public final rr6 a;
    public final evb b;

    public dvb(evb evbVar, rr6 rr6Var) {
        this.b = evbVar;
        this.a = rr6Var;
    }

    @Override
    public final void L(int i, pjc pjcVar, boolean z, int i2, int i3, boolean z2) {
        pvb pvbVar = this.b.a;
        rr6 rr6Var = this.a;
        if (rr6Var.h != null) {
            File A = ud4.A(4);
            File file = new File(A, Utilities.b.nextInt() + ".jpg");
            Point c1 = gl.c1();
            Bitmap G = hq5.G(rr6Var.h, null, (float) c1.x, (float) c1.y, true);
            try {
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(rr6Var.h);
            pvbVar.D1 = new m1d(file2, file2, "");
            pvbVar.E1 = G;
            pvbVar.d2 = 0;
            pvbVar.z0.requestLayout();
            pvbVar.f1(false);
            pvbVar.y1 = null;
            pvbVar.m1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
