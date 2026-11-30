package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class tb1 implements Runnable {
    public final byte a;
    public final wb1 b;

    public tb1(wb1 wb1Var, byte b) {
        this.a = b;
        this.b = wb1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wb1 wb1Var = this.b;
        switch (b) {
            case 0:
                if (wb1Var.o1) {
                    wb1Var.o1 = false;
                    wb1Var.invalidate();
                    return;
                }
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.d9;
                wb1Var.setVisibility(8);
                return;
        }
    }
}
