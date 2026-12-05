package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class a58 implements Runnable {
    public final byte a;
    public final n58 b;

    public a58(n58 n58Var, byte b) {
        this.a = b;
        this.b = n58Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n58 n58Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = n58Var.r;
                if (!n58Var.Q && n58Var.isAttachedToWindow() && n58Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    pl.G3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(n58Var.b0, 0.0f);
                n58Var.T = ofFloat;
                ofFloat.addUpdateListener(new b58(n58Var, (byte) 0));
                ofFloat.addListener(new sw4(n58Var, (byte) 29));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(j63.h);
                ofFloat.start();
                return;
        }
    }
}
