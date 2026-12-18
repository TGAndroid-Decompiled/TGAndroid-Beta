package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class t8c extends js8 {
    public final p07 a;
    public final u8c b;

    public t8c(u8c u8cVar, p07 p07Var) {
        this.b = u8cVar;
        this.a = p07Var;
    }

    @Override
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        f9c f9cVar = this.b.a;
        p07 p07Var = this.a;
        if (p07Var.h != null) {
            File A = kj4.A(4);
            File file = new File(A, Utilities.b.nextInt() + ".jpg");
            Point e1 = cm.e1();
            Bitmap H = py5.H(p07Var.h, null, (float) e1.x, (float) e1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(p07Var.h);
            f9cVar.G1 = new mhd(file2, file2, "");
            f9cVar.H1 = H;
            f9cVar.g2 = 0;
            f9cVar.C0.requestLayout();
            f9cVar.o1(false);
            f9cVar.B1 = null;
            f9cVar.v1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
