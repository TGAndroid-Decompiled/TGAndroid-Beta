package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class ec1 implements Runnable {
    public final byte a;
    public final hc1 b;

    public ec1(hc1 hc1Var, byte b) {
        this.a = b;
        this.b = hc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hc1 hc1Var = this.b;
        switch (b) {
            case 0:
                if (hc1Var.o1) {
                    hc1Var.o1 = false;
                    hc1Var.invalidate();
                    return;
                }
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                hc1Var.setVisibility(8);
                return;
        }
    }
}
