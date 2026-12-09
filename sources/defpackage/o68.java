package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class o68 implements Runnable {
    public final byte a;
    public final b78 b;

    public o68(b78 b78Var, byte b) {
        this.a = b;
        this.b = b78Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b78 b78Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = b78Var.r;
                if (!b78Var.Q && b78Var.isAttachedToWindow() && b78Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(b78Var.b0, 0.0f);
                b78Var.T = ofFloat;
                ofFloat.addUpdateListener(new q68(b78Var, (byte) 0));
                ofFloat.addListener(new v48(b78Var, (byte) 1));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(t63.h);
                ofFloat.start();
                return;
        }
    }
}
