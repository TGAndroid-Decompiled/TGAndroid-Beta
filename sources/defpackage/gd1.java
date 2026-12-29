package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class gd1 implements Runnable {
    public final byte a;
    public final jd1 b;

    public gd1(jd1 jd1Var, byte b) {
        this.a = b;
        this.b = jd1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jd1 jd1Var = this.b;
        switch (b) {
            case 0:
                if (jd1Var.r1) {
                    jd1Var.r1 = false;
                    jd1Var.invalidate();
                    return;
                }
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.m9;
                jd1Var.setVisibility(8);
                return;
        }
    }
}
