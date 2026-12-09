package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class os1 extends p6c {
    public final kw1 e;

    public os1(kw1 kw1Var, Context context, int i, iwb iwbVar) {
        super(i, iwbVar, context);
        this.e = kw1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            kw1 kw1Var = this.e;
            aVar = ((e) kw1Var).actionBar;
            if (!aVar.C() && !kw1Var.b8()) {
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
