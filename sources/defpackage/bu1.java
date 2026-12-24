package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class bu1 extends ajc {
    public final yx1 e;

    public bu1(yx1 yx1Var, Context context, int i, h8c h8cVar) {
        super(i, h8cVar, context);
        this.e = yx1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            yx1 yx1Var = this.e;
            aVar = ((e) yx1Var).actionBar;
            if (!aVar.D() && !yx1Var.i8()) {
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
