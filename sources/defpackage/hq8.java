package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class hq8 implements wyc {
    public final byte a;
    public final n17 b;

    public hq8(n17 n17Var, byte b) {
        this.a = b;
        this.b = n17Var;
    }

    @Override
    public final void a(io4 io4Var) {
        byte b = this.a;
        n17 n17Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                io4Var.c(new jo4(n17Var, (byte) 0));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                io4Var.c(new jo4(n17Var, (byte) 0));
                return;
        }
    }
}
