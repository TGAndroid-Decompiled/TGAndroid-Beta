package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class oe1 implements Runnable {
    public final byte a;
    public final re1 b;

    public oe1(re1 re1Var, byte b) {
        this.a = b;
        this.b = re1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        re1 re1Var = this.b;
        switch (b) {
            case 0:
                if (re1Var.r1) {
                    re1Var.r1 = false;
                    re1Var.invalidate();
                    return;
                }
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.i9;
                re1Var.setVisibility(8);
                return;
        }
    }
}
