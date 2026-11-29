package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class sc1 implements Runnable {
    public final byte a;
    public final vc1 b;

    public sc1(vc1 vc1Var, byte b) {
        this.a = b;
        this.b = vc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vc1 vc1Var = this.b;
        switch (b) {
            case 0:
                if (vc1Var.o1) {
                    vc1Var.o1 = false;
                    vc1Var.invalidate();
                    return;
                }
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                vc1Var.setVisibility(8);
                return;
        }
    }
}
