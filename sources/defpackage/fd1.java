package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class fd1 implements Runnable {
    public final byte a;
    public final id1 b;

    public fd1(id1 id1Var, byte b) {
        this.a = b;
        this.b = id1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        id1 id1Var = this.b;
        switch (b) {
            case 0:
                if (id1Var.r1) {
                    id1Var.r1 = false;
                    id1Var.invalidate();
                    return;
                }
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.i9;
                id1Var.setVisibility(8);
                return;
        }
    }
}
