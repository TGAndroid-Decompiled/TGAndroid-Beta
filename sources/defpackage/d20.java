package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;
public final class d20 implements qkc {
    public final byte a;
    public final p30 b;

    public d20(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                p30Var.N1 = !((Boolean) obj2).booleanValue();
                MediaController y = MediaController.y();
                x7 x7Var = p30Var.M1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                y.l0(true, (floatValue * 2.8f) + 0.2f);
                return;
            default:
                Bitmap bitmap = (Bitmap) obj2;
                p30Var.X1.setBackground(new BitmapDrawable((Bitmap) obj));
                return;
        }
    }
}
