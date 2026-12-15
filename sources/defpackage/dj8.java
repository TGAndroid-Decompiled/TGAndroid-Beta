package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class dj8 implements woc {
    public final byte a;
    public final yu6 b;

    public dj8(yu6 yu6Var, byte b) {
        this.a = b;
        this.b = yu6Var;
    }

    @Override
    public final void a(sj4 sj4Var) {
        byte b = this.a;
        yu6 yu6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                sj4Var.c(new pv2(yu6Var));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                sj4Var.c(new pv2(yu6Var));
                return;
        }
    }
}
