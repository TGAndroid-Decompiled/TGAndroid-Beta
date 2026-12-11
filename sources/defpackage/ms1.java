package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ms1 extends j6c {
    public final hw1 e;

    public ms1(hw1 hw1Var, Context context, int i, ewb ewbVar) {
        super(i, ewbVar, context);
        this.e = hw1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            hw1 hw1Var = this.e;
            aVar = ((e) hw1Var).actionBar;
            if (!aVar.C() && !hw1Var.c8()) {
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
