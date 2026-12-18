package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class vd1 implements Runnable {
    public final byte a;
    public final yd1 b;

    public vd1(yd1 yd1Var, byte b) {
        this.a = b;
        this.b = yd1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yd1 yd1Var = this.b;
        switch (b) {
            case 0:
                if (yd1Var.r1) {
                    yd1Var.r1 = false;
                    yd1Var.invalidate();
                    return;
                }
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.i9;
                yd1Var.setVisibility(8);
                return;
        }
    }
}
