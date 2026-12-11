package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d68 implements Runnable {
    public final byte a;
    public final q68 b;

    public d68(q68 q68Var, byte b) {
        this.a = b;
        this.b = q68Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q68 q68Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = q68Var.r;
                if (!q68Var.Q && q68Var.isAttachedToWindow() && q68Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    am.H3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(q68Var.b0, 0.0f);
                q68Var.T = ofFloat;
                ofFloat.addUpdateListener(new f68(q68Var, (byte) 0));
                ofFloat.addListener(new j48(q68Var, (byte) 1));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(r63.h);
                ofFloat.start();
                return;
        }
    }
}
