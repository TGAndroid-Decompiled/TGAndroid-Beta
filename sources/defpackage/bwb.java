package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class bwb extends bi8 {
    public final ls6 a;
    public final cwb b;

    public bwb(cwb cwbVar, ls6 ls6Var) {
        this.b = cwbVar;
        this.a = ls6Var;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        nwb nwbVar = this.b.a;
        ls6 ls6Var = this.a;
        if (ls6Var.h != null) {
            File A = qe4.A(4);
            File file = new File(A, Utilities.b.nextInt() + ".jpg");
            Point c1 = ol.c1();
            Bitmap H = cr5.H(ls6Var.h, null, (float) c1.x, (float) c1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(ls6Var.h);
            nwbVar.D1 = new p2d(file2, file2, "");
            nwbVar.E1 = H;
            nwbVar.d2 = 0;
            nwbVar.z0.requestLayout();
            nwbVar.g1(false);
            nwbVar.y1 = null;
            nwbVar.n1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
