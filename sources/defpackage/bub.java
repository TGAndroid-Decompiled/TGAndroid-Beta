package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class bub extends gg8 {
    public final uq6 a;
    public final cub b;

    public bub(cub cubVar, uq6 uq6Var) {
        this.b = cubVar;
        this.a = uq6Var;
    }

    @Override
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        nub nubVar = this.b.a;
        uq6 uq6Var = this.a;
        if (uq6Var.h != null) {
            File A = zc4.A(4);
            File file = new File(A, Utilities.b.nextInt() + ".jpg");
            Point c1 = hl.c1();
            Bitmap G = lp5.G(uq6Var.h, null, (float) c1.x, (float) c1.y, true);
            try {
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(uq6Var.h);
            nubVar.D1 = new m0d(file2, file2, "");
            nubVar.E1 = G;
            nubVar.d2 = 0;
            nubVar.z0.requestLayout();
            nubVar.f1(false);
            nubVar.y1 = null;
            nubVar.m1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
