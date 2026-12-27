package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class if8 implements Runnable {
    public final byte a;
    public final vf8 b;

    public if8(vf8 vf8Var, byte b) {
        this.a = b;
        this.b = vf8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vf8 vf8Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = vf8Var.r;
                if (!vf8Var.T && vf8Var.isAttachedToWindow() && vf8Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    an.J3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(vf8Var.e0, 0.0f);
                vf8Var.W = ofFloat;
                ofFloat.addUpdateListener(new jf8(vf8Var, (byte) 0));
                ofFloat.addListener(new j58(vf8Var, (byte) 4));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(d93.h);
                ofFloat.start();
                return;
        }
    }
}
