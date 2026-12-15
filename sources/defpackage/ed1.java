package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class ed1 implements Runnable {
    public final byte a;
    public final hd1 b;

    public ed1(hd1 hd1Var, byte b) {
        this.a = b;
        this.b = hd1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hd1 hd1Var = this.b;
        switch (b) {
            case 0:
                if (hd1Var.o1) {
                    hd1Var.o1 = false;
                    hd1Var.invalidate();
                    return;
                }
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.f9;
                hd1Var.setVisibility(8);
                return;
        }
    }
}
