package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class c38 implements Runnable {
    public final byte a;
    public final o38 b;

    public c38(o38 o38Var, byte b) {
        this.a = b;
        this.b = o38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o38 o38Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = o38Var.r;
                if (!o38Var.Q && o38Var.isAttachedToWindow() && o38Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    gl.F3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(o38Var.b0, 0.0f);
                o38Var.T = ofFloat;
                ofFloat.addUpdateListener(new d38(o38Var, (byte) 0));
                ofFloat.addListener(new fd5(o38Var, (byte) 25));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(q53.h);
                ofFloat.start();
                return;
        }
    }
}
