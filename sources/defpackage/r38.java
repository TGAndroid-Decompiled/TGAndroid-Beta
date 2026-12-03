package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r38 implements Runnable {
    public final byte a;
    public final d48 b;

    public r38(d48 d48Var, byte b) {
        this.a = b;
        this.b = d48Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d48 d48Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = d48Var.r;
                if (!d48Var.Q && d48Var.isAttachedToWindow() && d48Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    ol.F3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(d48Var.b0, 0.0f);
                d48Var.T = ofFloat;
                ofFloat.addUpdateListener(new s38(d48Var, (byte) 0));
                ofFloat.addListener(new zd5(d48Var, (byte) 25));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(j63.h);
                ofFloat.start();
                return;
        }
    }
}
