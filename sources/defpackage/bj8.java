package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class bj8 implements uoc {
    public final byte a;
    public final wu6 b;

    public bj8(wu6 wu6Var, byte b) {
        this.a = b;
        this.b = wu6Var;
    }

    @Override
    public final void a(sj4 sj4Var) {
        byte b = this.a;
        wu6 wu6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                sj4Var.c(new pv2(wu6Var));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                sj4Var.c(new pv2(wu6Var));
                return;
        }
    }
}
