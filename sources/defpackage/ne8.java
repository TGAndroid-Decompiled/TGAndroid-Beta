package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ne8 implements Runnable {
    public final byte a;
    public final af8 b;

    public ne8(af8 af8Var, byte b) {
        this.a = b;
        this.b = af8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        af8 af8Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = af8Var.r;
                if (!af8Var.T && af8Var.isAttachedToWindow() && af8Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    cn.I3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(af8Var.e0, 0.0f);
                af8Var.W = ofFloat;
                ofFloat.addUpdateListener(new oe8(af8Var, (byte) 0));
                ofFloat.addListener(new a58(af8Var, (byte) 4));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(k93.h);
                ofFloat.start();
                return;
        }
    }
}
