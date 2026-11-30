package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fr1 extends r0c {
    public final cv1 e;

    public fr1(cv1 cv1Var, Context context, int i, kqb kqbVar) {
        super(i, kqbVar, context);
        this.e = cv1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            cv1 cv1Var = this.e;
            aVar = ((e) cv1Var).actionBar;
            if (!aVar.z() && !cv1Var.b8()) {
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
