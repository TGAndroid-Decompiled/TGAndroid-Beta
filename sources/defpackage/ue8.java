package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class ue8 implements njc {
    public final byte a;
    public final ur6 b;

    public ue8(ur6 ur6Var, byte b) {
        this.a = b;
        this.b = ur6Var;
    }

    @Override
    public final void a(rh4 rh4Var) {
        byte b = this.a;
        ur6 ur6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                rh4Var.c(new tq3(ur6Var));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                rh4Var.c(new tq3(ur6Var));
                return;
        }
    }
}
