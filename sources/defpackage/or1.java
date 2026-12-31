package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class or1 extends c5f {
    public final wu1 e;

    public or1(wu1 wu1Var, Context context, int i, wue wueVar) {
        super(i, wueVar, context);
        this.e = wu1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            wu1 wu1Var = this.e;
            aVar = ((e) wu1Var).actionBar;
            if (!aVar.D() && !wu1Var.m8()) {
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
