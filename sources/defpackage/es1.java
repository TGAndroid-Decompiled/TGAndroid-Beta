package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class es1 extends a4c {
    public final cw1 e;

    public es1(cw1 cw1Var, Context context, int i, stb stbVar) {
        super(i, stbVar, context);
        this.e = cw1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            cw1 cw1Var = this.e;
            aVar = ((e) cw1Var).actionBar;
            if (!aVar.B() && !cw1Var.b8()) {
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
