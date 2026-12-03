package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class lf8 implements kkc {
    public final byte a;
    public final os6 b;

    public lf8(os6 os6Var, byte b) {
        this.a = b;
        this.b = os6Var;
    }

    @Override
    public final void a(mi4 mi4Var) {
        byte b = this.a;
        os6 os6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                mi4Var.c(new oz3(os6Var, (byte) 2));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                mi4Var.c(new oz3(os6Var, (byte) 2));
                return;
        }
    }
}
