package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class hr8 implements i0d {
    public final byte a;
    public final c27 b;

    public hr8(c27 c27Var, byte b) {
        this.a = b;
        this.b = c27Var;
    }

    @Override
    public final void a(ko4 ko4Var) {
        byte b = this.a;
        c27 c27Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                ko4Var.c(new lo4(c27Var, (byte) 0));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                ko4Var.c(new lo4(c27Var, (byte) 0));
                return;
        }
    }
}
