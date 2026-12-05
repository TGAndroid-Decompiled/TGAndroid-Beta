package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class tg8 implements zlc {
    public final byte a;
    public final ys6 b;

    public tg8(ys6 ys6Var, byte b) {
        this.a = b;
        this.b = ys6Var;
    }

    @Override
    public final void a(vi4 vi4Var) {
        byte b = this.a;
        ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                vi4Var.c(new or3(ys6Var));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                vi4Var.c(new or3(ys6Var));
                return;
        }
    }
}
