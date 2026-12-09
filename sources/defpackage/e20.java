package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;
public final class e20 implements zkc {
    public final byte a;
    public final q30 b;

    public e20(q30 q30Var, byte b) {
        this.a = b;
        this.b = q30Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        q30 q30Var = this.b;
        switch (b) {
            case 0:
                q30Var.N1 = !((Boolean) obj2).booleanValue();
                MediaController z = MediaController.z();
                x7 x7Var = q30Var.M1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                z.o0(true, (floatValue * 2.8f) + 0.2f);
                return;
            default:
                Bitmap bitmap = (Bitmap) obj2;
                q30Var.X1.setBackground(new BitmapDrawable((Bitmap) obj));
                return;
        }
    }
}
