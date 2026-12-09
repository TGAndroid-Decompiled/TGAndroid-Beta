package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class bd1 implements Runnable {
    public final byte a;
    public final ed1 b;

    public bd1(ed1 ed1Var, byte b) {
        this.a = b;
        this.b = ed1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ed1 ed1Var = this.b;
        switch (b) {
            case 0:
                if (ed1Var.o1) {
                    ed1Var.o1 = false;
                    ed1Var.invalidate();
                    return;
                }
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.f9;
                ed1Var.setVisibility(8);
                return;
        }
    }
}
