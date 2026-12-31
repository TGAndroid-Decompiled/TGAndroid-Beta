package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;
public final class s20 implements rjf {
    public final byte a;
    public final e40 b;

    public s20(e40 e40Var, byte b) {
        this.a = b;
        this.b = e40Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                e40Var.Q1 = !((Boolean) obj2).booleanValue();
                MediaController x = MediaController.x();
                x7 x7Var = e40Var.P1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                x.k0(true, (floatValue * 2.8f) + 0.2f);
                return;
            default:
                Bitmap bitmap = (Bitmap) obj2;
                e40Var.a2.setBackground(new BitmapDrawable((Bitmap) obj));
                return;
        }
    }
}
