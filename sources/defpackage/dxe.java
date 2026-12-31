package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class dxe extends ei8 {
    public final ds6 a;
    public final po8 b;

    public dxe(po8 po8Var, ds6 ds6Var) {
        this.b = po8Var;
        this.a = ds6Var;
    }

    @Override
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        kxe kxeVar = (kxe) this.b.b;
        ds6 ds6Var = this.a;
        if (ds6Var.h != null) {
            File B = le4.B(4);
            File file = new File(B, Utilities.b.nextInt() + ".jpg");
            Point f1 = pm.f1();
            Bitmap H = sq5.H(ds6Var.h, null, (float) f1.x, (float) f1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(ds6Var.h);
            kxeVar.G1 = new h5g(file2, file2, "");
            kxeVar.H1 = H;
            kxeVar.g2 = 0;
            kxeVar.C0.requestLayout();
            kxeVar.o1(false);
            kxeVar.B1 = null;
            kxeVar.w1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
