package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class b98 implements Runnable {
    public final byte a;
    public final n98 b;

    public b98(n98 n98Var, byte b) {
        this.a = b;
        this.b = n98Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n98 n98Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = n98Var.r;
                if (!n98Var.Q && n98Var.isAttachedToWindow() && n98Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.I3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(n98Var.b0, 0.0f);
                n98Var.T = ofFloat;
                ofFloat.addUpdateListener(new c98(n98Var, (byte) 0));
                ofFloat.addListener(new t58(n98Var, (byte) 2));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(a73.h);
                ofFloat.start();
                return;
        }
    }
}
