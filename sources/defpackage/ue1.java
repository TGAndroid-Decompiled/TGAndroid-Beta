package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class ue1 implements Runnable {
    public final byte a;
    public final xe1 b;

    public ue1(xe1 xe1Var, byte b) {
        this.a = b;
        this.b = xe1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xe1 xe1Var = this.b;
        switch (b) {
            case 0:
                if (xe1Var.r1) {
                    xe1Var.r1 = false;
                    xe1Var.invalidate();
                    return;
                }
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.i9;
                xe1Var.setVisibility(8);
                return;
        }
    }
}
