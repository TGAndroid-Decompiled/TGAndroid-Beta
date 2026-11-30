package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fr1 extends z1c {
    public final cv1 e;

    public fr1(cv1 cv1Var, Context context, int i, trb trbVar) {
        super(i, trbVar, context);
        this.e = cv1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            cv1 cv1Var = this.e;
            aVar = ((e) cv1Var).actionBar;
            if (!aVar.y() && !cv1Var.a8()) {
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
