package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;
public final class t10 implements iic {
    public final byte a;
    public final f30 b;

    public t10(f30 f30Var, byte b) {
        this.a = b;
        this.b = f30Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                f30Var.N1 = !((Boolean) obj2).booleanValue();
                MediaController y = MediaController.y();
                v7 v7Var = f30Var.M1;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                y.n0(true, (floatValue * 2.8f) + 0.2f);
                return;
            default:
                Bitmap bitmap = (Bitmap) obj2;
                f30Var.X1.setBackground(new BitmapDrawable((Bitmap) obj));
                return;
        }
    }
}
