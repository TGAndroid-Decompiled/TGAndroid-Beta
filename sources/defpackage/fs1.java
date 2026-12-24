package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fs1 extends cbc {
    public final zv1 e;

    public fs1(zv1 zv1Var, Context context, int i, k0c k0cVar) {
        super(i, k0cVar, context);
        this.e = zv1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            zv1 zv1Var = this.e;
            aVar = ((e) zv1Var).actionBar;
            if (!aVar.C() && !zv1Var.a8()) {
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
