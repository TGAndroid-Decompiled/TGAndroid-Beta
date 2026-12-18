package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class et1 extends ugc {
    public final zw1 e;

    public et1(zw1 zw1Var, Context context, int i, f6c f6cVar) {
        super(i, f6cVar, context);
        this.e = zw1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            zw1 zw1Var = this.e;
            aVar = ((e) zw1Var).actionBar;
            if (!aVar.B() && !zw1Var.f8()) {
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
