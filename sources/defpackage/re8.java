package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class re8 implements kjc {
    public final byte a;
    public final tr6 b;

    public re8(tr6 tr6Var, byte b) {
        this.a = b;
        this.b = tr6Var;
    }

    @Override
    public final void a(qh4 qh4Var) {
        byte b = this.a;
        tr6 tr6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                qh4Var.c(new sq3(tr6Var));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                qh4Var.c(new sq3(tr6Var));
                return;
        }
    }
}
