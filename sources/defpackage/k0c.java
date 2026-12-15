package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class k0c extends rl8 {
    public final tu6 a;
    public final l0c b;

    public k0c(l0c l0cVar, tu6 tu6Var) {
        this.b = l0cVar;
        this.a = tu6Var;
    }

    @Override
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        w0c w0cVar = this.b.a;
        tu6 tu6Var = this.a;
        if (tu6Var.h != null) {
            File A = wf4.A(4);
            File file = new File(A, Utilities.b.nextInt() + ".jpg");
            Point e1 = bm.e1();
            Bitmap H = rt5.H(tu6Var.h, null, (float) e1.x, (float) e1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(tu6Var.h);
            w0cVar.D1 = new a7d(file2, file2, "");
            w0cVar.E1 = H;
            w0cVar.d2 = 0;
            w0cVar.z0.requestLayout();
            w0cVar.h1(false);
            w0cVar.y1 = null;
            w0cVar.o1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
