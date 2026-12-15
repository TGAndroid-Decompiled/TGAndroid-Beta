package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class i78 implements Runnable {
    public final byte a;
    public final u78 b;

    public i78(u78 u78Var, byte b) {
        this.a = b;
        this.b = u78Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u78 u78Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = u78Var.r;
                if (!u78Var.Q && u78Var.isAttachedToWindow() && u78Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(u78Var.b0, 0.0f);
                u78Var.T = ofFloat;
                ofFloat.addUpdateListener(new j78(u78Var, (byte) 0));
                ofFloat.addListener(new c48(u78Var, (byte) 2));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(f73.h);
                ofFloat.start();
                return;
        }
    }
}
