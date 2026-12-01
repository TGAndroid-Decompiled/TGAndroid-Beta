package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;
public final class g10 implements ihc {
    public final byte a;
    public final s20 b;

    public g10(s20 s20Var, byte b) {
        this.a = b;
        this.b = s20Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                s20Var.N1 = !((Boolean) obj2).booleanValue();
                MediaController z = MediaController.z();
                v7 v7Var = s20Var.M1;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                z.o0(true, (floatValue * 2.8f) + 0.2f);
                return;
            default:
                Bitmap bitmap = (Bitmap) obj2;
                s20Var.X1.setBackground(new BitmapDrawable((Bitmap) obj));
                return;
        }
    }
}
