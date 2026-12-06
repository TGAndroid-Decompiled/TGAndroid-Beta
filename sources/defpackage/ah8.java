package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class ah8 implements gmc {
    public final byte a;
    public final et6 b;

    public ah8(et6 et6Var, byte b) {
        this.a = b;
        this.b = et6Var;
    }

    @Override
    public final void a(zi4 zi4Var) {
        byte b = this.a;
        et6 et6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                zi4Var.c(new ad3(et6Var, (byte) 5));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                zi4Var.c(new ad3(et6Var, (byte) 5));
                return;
        }
    }
}
