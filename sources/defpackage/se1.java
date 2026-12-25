package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class se1 implements Runnable {
    public final byte a;
    public final ve1 b;

    public se1(ve1 ve1Var, byte b) {
        this.a = b;
        this.b = ve1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ve1 ve1Var = this.b;
        switch (b) {
            case 0:
                if (ve1Var.r1) {
                    ve1Var.r1 = false;
                    ve1Var.invalidate();
                    return;
                }
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.i9;
                ve1Var.setVisibility(8);
                return;
        }
    }
}
