package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ms1 extends l8c {
    public final gw1 e;

    public ms1(gw1 gw1Var, Context context, int i, ayb aybVar) {
        super(i, aybVar, context);
        this.e = gw1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            gw1 gw1Var = this.e;
            aVar = ((e) gw1Var).actionBar;
            if (!aVar.C() && !gw1Var.Y7()) {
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
