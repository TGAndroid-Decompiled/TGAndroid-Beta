package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class qd8 implements iic {
    public final byte a;
    public final wq6 b;

    public qd8(wq6 wq6Var, byte b) {
        this.a = b;
        this.b = wq6Var;
    }

    @Override
    public final void a(ug4 ug4Var) {
        byte b = this.a;
        wq6 wq6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                ug4Var.c(new al6(wq6Var, (byte) 29));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                ug4Var.c(new al6(wq6Var, (byte) 29));
                return;
        }
    }
}
