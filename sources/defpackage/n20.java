package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;
public final class n20 implements rvc {
    public final byte a;
    public final z30 b;

    public n20(z30 z30Var, byte b) {
        this.a = b;
        this.b = z30Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                z30Var.Q1 = !((Boolean) obj2).booleanValue();
                MediaController x = MediaController.x();
                x7 x7Var = z30Var.P1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                x.k0(true, (floatValue * 2.8f) + 0.2f);
                return;
            default:
                Bitmap bitmap = (Bitmap) obj2;
                z30Var.a2.setBackground(new BitmapDrawable((Bitmap) obj));
                return;
        }
    }
}
