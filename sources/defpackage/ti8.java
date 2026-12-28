package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class ti8 implements y9f {
    public final byte a;
    public final wu6 b;

    public ti8(wu6 wu6Var, byte b) {
        this.a = b;
        this.b = wu6Var;
    }

    @Override
    public final void a(lk4 lk4Var) {
        byte b = this.a;
        wu6 wu6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                lk4Var.c(new mk4(wu6Var));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                lk4Var.c(new mk4(wu6Var));
                return;
        }
    }
}
