package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class qf8 implements wlf {
    public final byte a;
    public final fs6 b;

    public qf8(fs6 fs6Var, byte b) {
        this.a = b;
        this.b = fs6Var;
    }

    @Override
    public final void a(ci4 ci4Var) {
        byte b = this.a;
        fs6 fs6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                ci4Var.c(new bn3(fs6Var, (byte) 3));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                ci4Var.c(new bn3(fs6Var, (byte) 3));
                return;
        }
    }
}
