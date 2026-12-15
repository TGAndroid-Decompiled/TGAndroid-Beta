package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class h78 implements Runnable {
    public final byte a;
    public final t78 b;

    public h78(t78 t78Var, byte b) {
        this.a = b;
        this.b = t78Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t78 t78Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = t78Var.r;
                if (!t78Var.Q && t78Var.isAttachedToWindow() && t78Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(t78Var.b0, 0.0f);
                t78Var.T = ofFloat;
                ofFloat.addUpdateListener(new i78(t78Var, (byte) 0));
                ofFloat.addListener(new b48(t78Var, (byte) 2));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(f73.h);
                ofFloat.start();
                return;
        }
    }
}
