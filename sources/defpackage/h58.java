package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class h58 implements Runnable {
    public final byte a;
    public final v58 b;

    public h58(v58 v58Var, byte b) {
        this.a = b;
        this.b = v58Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v58 v58Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = v58Var.r;
                if (!v58Var.Q && v58Var.isAttachedToWindow() && v58Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    ul.G3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(v58Var.b0, 0.0f);
                v58Var.T = ofFloat;
                ofFloat.addUpdateListener(new i58(v58Var, (byte) 0));
                ofFloat.addListener(new xw4(v58Var, (byte) 29));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(n63.h);
                ofFloat.start();
                return;
        }
    }
}
