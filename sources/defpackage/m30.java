package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;
public final class m30 implements jhe {
    public final byte a;
    public final y40 b;

    public m30(y40 y40Var, byte b) {
        this.a = b;
        this.b = y40Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                y40Var.Q1 = !((Boolean) obj2).booleanValue();
                MediaController x = MediaController.x();
                x7 x7Var = y40Var.P1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                x.k0(true, (floatValue * 2.8f) + 0.2f);
                return;
            default:
                Bitmap bitmap = (Bitmap) obj2;
                y40Var.a2.setBackground(new BitmapDrawable((Bitmap) obj));
                return;
        }
    }
}
