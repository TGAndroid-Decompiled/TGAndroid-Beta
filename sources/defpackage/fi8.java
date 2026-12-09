package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class fi8 implements bnc {
    public final byte a;
    public final ju6 b;

    public fi8(ju6 ju6Var, byte b) {
        this.a = b;
        this.b = ju6Var;
    }

    @Override
    public final void a(dj4 dj4Var) {
        byte b = this.a;
        ju6 ju6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                dj4Var.c(new wr3(ju6Var, (byte) 3));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                dj4Var.c(new wr3(ju6Var, (byte) 3));
                return;
        }
    }
}
