package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;
public final class o30 implements dyc {
    public final byte a;
    public final a50 b;

    public o30(a50 a50Var, byte b) {
        this.a = b;
        this.b = a50Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                a50Var.Q1 = !((Boolean) obj2).booleanValue();
                MediaController x = MediaController.x();
                x7 x7Var = a50Var.P1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                x.k0(true, (floatValue * 2.8f) + 0.2f);
                return;
            default:
                Bitmap bitmap = (Bitmap) obj2;
                a50Var.a2.setBackground(new BitmapDrawable((Bitmap) obj));
                return;
        }
    }
}
