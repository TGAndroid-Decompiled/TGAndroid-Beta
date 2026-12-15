package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class d0c extends ol8 {
    public final qu6 a;
    public final e0c b;

    public d0c(e0c e0cVar, qu6 qu6Var) {
        this.b = e0cVar;
        this.a = qu6Var;
    }

    @Override
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        p0c p0cVar = this.b.a;
        qu6 qu6Var = this.a;
        if (qu6Var.h != null) {
            File A = uf4.A(4);
            File file = new File(A, Utilities.b.nextInt() + ".jpg");
            Point e1 = bm.e1();
            Bitmap H = pt5.H(qu6Var.h, null, (float) e1.x, (float) e1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(qu6Var.h);
            p0cVar.D1 = new q6d(file2, file2, "");
            p0cVar.E1 = H;
            p0cVar.d2 = 0;
            p0cVar.z0.requestLayout();
            p0cVar.h1(false);
            p0cVar.y1 = null;
            p0cVar.o1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
