package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class k78 implements Runnable {
    public final byte a;
    public final w78 b;

    public k78(w78 w78Var, byte b) {
        this.a = b;
        this.b = w78Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w78 w78Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = w78Var.r;
                if (!w78Var.Q && w78Var.isAttachedToWindow() && w78Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(w78Var.b0, 0.0f);
                w78Var.T = ofFloat;
                ofFloat.addUpdateListener(new l78(w78Var, (byte) 0));
                ofFloat.addListener(new e48(w78Var, (byte) 2));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(f73.h);
                ofFloat.start();
                return;
        }
    }
}
