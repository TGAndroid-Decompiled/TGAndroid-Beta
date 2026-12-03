package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class rc1 implements Runnable {
    public final byte a;
    public final uc1 b;

    public rc1(uc1 uc1Var, byte b) {
        this.a = b;
        this.b = uc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uc1 uc1Var = this.b;
        switch (b) {
            case 0:
                if (uc1Var.o1) {
                    uc1Var.o1 = false;
                    uc1Var.invalidate();
                    return;
                }
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                uc1Var.setVisibility(8);
                return;
        }
    }
}
