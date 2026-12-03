package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class kf8 implements jkc {
    public final byte a;
    public final ms6 b;

    public kf8(ms6 ms6Var, byte b) {
        this.a = b;
        this.b = ms6Var;
    }

    @Override
    public final void a(li4 li4Var) {
        byte b = this.a;
        ms6 ms6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                li4Var.c(new nz3(ms6Var, (byte) 2));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                li4Var.c(new nz3(ms6Var, (byte) 2));
                return;
        }
    }
}
