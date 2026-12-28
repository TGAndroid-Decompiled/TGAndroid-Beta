package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class n78 implements Runnable {
    public final byte a;
    public final a88 b;

    public n78(a88 a88Var, byte b) {
        this.a = b;
        this.b = a88Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a88 a88Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = a88Var.r;
                if (!a88Var.T && a88Var.isAttachedToWindow() && a88Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    nm.J3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(a88Var.e0, 0.0f);
                a88Var.W = ofFloat;
                ofFloat.addUpdateListener(new o78(a88Var, (byte) 0));
                ofFloat.addListener(new gx7(a88Var, (byte) 5));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(h63.h);
                ofFloat.start();
                return;
        }
    }
}
