package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class nf8 implements Runnable {
    public final byte a;
    public final ag8 b;

    public nf8(ag8 ag8Var, byte b) {
        this.a = b;
        this.b = ag8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ag8 ag8Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = ag8Var.r;
                if (!ag8Var.T && ag8Var.isAttachedToWindow() && ag8Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    cn.I3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ag8Var.e0, 0.0f);
                ag8Var.W = ofFloat;
                ofFloat.addUpdateListener(new of8(ag8Var, (byte) 0));
                ofFloat.addListener(new o58(ag8Var, (byte) 4));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(m93.h);
                ofFloat.start();
                return;
        }
    }
}
