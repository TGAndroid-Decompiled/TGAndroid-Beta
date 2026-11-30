package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class jc8 implements ahc {
    public final byte a;
    public final tp6 b;

    public jc8(tp6 tp6Var, byte b) {
        this.a = b;
        this.b = tp6Var;
    }

    @Override
    public final void a(og4 og4Var) {
        byte b = this.a;
        tp6 tp6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.d9;
                og4Var.c(new wj6(tp6Var, (byte) 29));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.d9;
                og4Var.c(new wj6(tp6Var, (byte) 29));
                return;
        }
    }
}
