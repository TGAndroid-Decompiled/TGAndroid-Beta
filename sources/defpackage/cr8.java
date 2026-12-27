package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class cr8 implements nje {
    public final byte a;
    public final v17 b;

    public cr8(v17 v17Var, byte b) {
        this.a = b;
        this.b = v17Var;
    }

    @Override
    public final void a(do4 do4Var) {
        byte b = this.a;
        v17 v17Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                do4Var.c(new hk3(v17Var, (byte) 6));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                do4Var.c(new hk3(v17Var, (byte) 6));
                return;
        }
    }
}
