package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class c18 implements Runnable {
    public final byte a;
    public final o18 b;

    public c18(o18 o18Var, byte b) {
        this.a = b;
        this.b = o18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o18 o18Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = o18Var.r;
                if (!o18Var.Q && o18Var.isAttachedToWindow() && o18Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    hm.E3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(o18Var.b0, 0.0f);
                o18Var.T = ofFloat;
                ofFloat.addUpdateListener(new d18(o18Var, (byte) 0));
                ofFloat.addListener(new zb5(o18Var, (byte) 25));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(r53.h);
                ofFloat.start();
                return;
        }
    }
}
