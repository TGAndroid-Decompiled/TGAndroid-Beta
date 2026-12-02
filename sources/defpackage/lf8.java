package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class lf8 implements kkc {
    public final byte a;
    public final ns6 b;

    public lf8(ns6 ns6Var, byte b) {
        this.a = b;
        this.b = ns6Var;
    }

    @Override
    public final void a(mi4 mi4Var) {
        byte b = this.a;
        ns6 ns6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                mi4Var.c(new nz3(ns6Var, (byte) 2));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                mi4Var.c(new nz3(ns6Var, (byte) 2));
                return;
        }
    }
}
