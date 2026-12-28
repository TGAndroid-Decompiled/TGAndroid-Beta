package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hs1 extends dte {
    public final yv1 e;

    public hs1(yv1 yv1Var, Context context, int i, wie wieVar) {
        super(i, wieVar, context);
        this.e = yv1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            yv1 yv1Var = this.e;
            aVar = ((e) yv1Var).actionBar;
            if (!aVar.D() && !yv1Var.m8()) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
