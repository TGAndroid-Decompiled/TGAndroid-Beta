package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class o0c extends ul8 {
    public final wu6 a;
    public final p0c b;

    public o0c(p0c p0cVar, wu6 wu6Var) {
        this.b = p0cVar;
        this.a = wu6Var;
    }

    @Override
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        a1c a1cVar = this.b.a;
        wu6 wu6Var = this.a;
        if (wu6Var.h != null) {
            File A = xf4.A(4);
            File file = new File(A, Utilities.b.nextInt() + ".jpg");
            Point e1 = bm.e1();
            Bitmap H = ut5.H(wu6Var.h, null, (float) e1.x, (float) e1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(wu6Var.h);
            a1cVar.D1 = new e7d(file2, file2, "");
            a1cVar.E1 = H;
            a1cVar.d2 = 0;
            a1cVar.z0.requestLayout();
            a1cVar.h1(false);
            a1cVar.y1 = null;
            a1cVar.o1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
