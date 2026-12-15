package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class aj8 implements soc {
    public final byte a;
    public final vu6 b;

    public aj8(vu6 vu6Var, byte b) {
        this.a = b;
        this.b = vu6Var;
    }

    @Override
    public final void a(rj4 rj4Var) {
        byte b = this.a;
        vu6 vu6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                rj4Var.c(new pv2(vu6Var));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                rj4Var.c(new pv2(vu6Var));
                return;
        }
    }
}
