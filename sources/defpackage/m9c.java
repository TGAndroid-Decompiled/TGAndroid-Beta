package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class m9c extends ws8 {
    public final l17 a;
    public final n9c b;

    public m9c(n9c n9cVar, l17 l17Var) {
        this.b = n9cVar;
        this.a = l17Var;
    }

    @Override
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        y9c y9cVar = this.b.a;
        l17 l17Var = this.a;
        if (l17Var.h != null) {
            File B = mk4.B(4);
            File file = new File(B, Utilities.b.nextInt() + ".jpg");
            Point f1 = cn.f1();
            Bitmap H = sz5.H(l17Var.h, null, (float) f1.x, (float) f1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(l17Var.h);
            y9cVar.G1 = new rid(file2, file2, "");
            y9cVar.H1 = H;
            y9cVar.g2 = 0;
            y9cVar.C0.requestLayout();
            y9cVar.o1(false);
            y9cVar.B1 = null;
            y9cVar.v1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
