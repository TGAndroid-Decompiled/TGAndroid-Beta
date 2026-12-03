package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;
public final class u10 implements jic {
    public final byte a;
    public final g30 b;

    public u10(g30 g30Var, byte b) {
        this.a = b;
        this.b = g30Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                g30Var.N1 = !((Boolean) obj2).booleanValue();
                MediaController z = MediaController.z();
                v7 v7Var = g30Var.M1;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                z.o0(true, (floatValue * 2.8f) + 0.2f);
                return;
            default:
                Bitmap bitmap = (Bitmap) obj2;
                g30Var.X1.setBackground(new BitmapDrawable((Bitmap) obj));
                return;
        }
    }
}
