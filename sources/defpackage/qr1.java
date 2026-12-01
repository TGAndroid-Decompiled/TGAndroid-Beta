package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qr1 extends c3c {
    public final ov1 e;

    public qr1(ov1 ov1Var, Context context, int i, vsb vsbVar) {
        super(i, vsbVar, context);
        this.e = ov1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            ov1 ov1Var = this.e;
            aVar = ((e) ov1Var).actionBar;
            if (!aVar.C() && !ov1Var.a8()) {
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
