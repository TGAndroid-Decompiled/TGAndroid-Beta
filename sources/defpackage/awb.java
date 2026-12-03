package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class awb extends bi8 {
    public final ms6 a;
    public final bwb b;

    public awb(bwb bwbVar, ms6 ms6Var) {
        this.b = bwbVar;
        this.a = ms6Var;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        mwb mwbVar = this.b.a;
        ms6 ms6Var = this.a;
        if (ms6Var.h != null) {
            File A = qe4.A(4);
            File file = new File(A, Utilities.b.nextInt() + ".jpg");
            Point d1 = pl.d1();
            Bitmap H = dr5.H(ms6Var.h, null, (float) d1.x, (float) d1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(ms6Var.h);
            mwbVar.D1 = new p2d(file2, file2, "");
            mwbVar.E1 = H;
            mwbVar.d2 = 0;
            mwbVar.z0.requestLayout();
            mwbVar.g1(false);
            mwbVar.y1 = null;
            mwbVar.n1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
