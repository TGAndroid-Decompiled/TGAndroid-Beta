package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class lk8 implements tdf {
    public final byte a;
    public final dw6 b;

    public lk8(dw6 dw6Var, byte b) {
        this.a = b;
        this.b = dw6Var;
    }

    @Override
    public final void a(mk4 mk4Var) {
        byte b = this.a;
        dw6 dw6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                mk4Var.c(new nk4(dw6Var));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                mk4Var.c(new nk4(dw6Var));
                return;
        }
    }
}
