package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r08 implements Runnable {
    public final byte a;
    public final e18 b;

    public r08(e18 e18Var, byte b) {
        this.a = b;
        this.b = e18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e18 e18Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = e18Var.r;
                if (!e18Var.Q && e18Var.isAttachedToWindow() && e18Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    gl.F3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(e18Var.b0, 0.0f);
                e18Var.T = ofFloat;
                ofFloat.addUpdateListener(new s08(e18Var, (byte) 0));
                ofFloat.addListener(new yd5(e18Var, (byte) 23));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(t43.h);
                ofFloat.start();
                return;
        }
    }
}
