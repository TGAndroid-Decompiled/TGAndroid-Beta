package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class sk8 implements asc {
    public final byte a;
    public final zv6 b;

    public sk8(zv6 zv6Var, byte b) {
        this.a = b;
        this.b = zv6Var;
    }

    @Override
    public final void a(oj4 oj4Var) {
        byte b = this.a;
        zv6 zv6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                oj4Var.c(new cq6(zv6Var, (byte) 28));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                oj4Var.c(new cq6(zv6Var, (byte) 28));
                return;
        }
    }
}
