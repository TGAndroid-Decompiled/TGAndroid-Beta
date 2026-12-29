package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class f98 implements Runnable {
    public final byte a;
    public final r98 b;

    public f98(r98 r98Var, byte b) {
        this.a = b;
        this.b = r98Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r98 r98Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = r98Var.r;
                if (!r98Var.T && r98Var.isAttachedToWindow() && r98Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    nm.J3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r98Var.e0, 0.0f);
                r98Var.W = ofFloat;
                ofFloat.addUpdateListener(new g98(r98Var, (byte) 0));
                ofFloat.addListener(new my7(r98Var, (byte) 5));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(i63.h);
                ofFloat.start();
                return;
        }
    }
}
