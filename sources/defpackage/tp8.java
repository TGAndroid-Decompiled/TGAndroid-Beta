package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class tp8 implements wxc {
    public final byte a;
    public final r07 b;

    public tp8(r07 r07Var, byte b) {
        this.a = b;
        this.b = r07Var;
    }

    @Override
    public final void a(gn4 gn4Var) {
        byte b = this.a;
        r07 r07Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                gn4Var.c(new hn4(r07Var, (byte) 0));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                gn4Var.c(new hn4(r07Var, (byte) 0));
                return;
        }
    }
}
