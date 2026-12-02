package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class s38 implements Runnable {
    public final byte a;
    public final e48 b;

    public s38(e48 e48Var, byte b) {
        this.a = b;
        this.b = e48Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e48 e48Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = e48Var.r;
                if (!e48Var.Q && e48Var.isAttachedToWindow() && e48Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    ol.F3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(e48Var.b0, 0.0f);
                e48Var.T = ofFloat;
                ofFloat.addUpdateListener(new t38(e48Var, (byte) 0));
                ofFloat.addListener(new ae5(e48Var, (byte) 25));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(j63.h);
                ofFloat.start();
                return;
        }
    }
}
