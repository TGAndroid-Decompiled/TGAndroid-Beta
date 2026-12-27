package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ut1 extends e2e {
    public final rx1 e;

    public ut1(rx1 rx1Var, Context context, int i, krd krdVar) {
        super(i, krdVar, context);
        this.e = rx1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            rx1 rx1Var = this.e;
            aVar = ((e) rx1Var).actionBar;
            if (!aVar.D() && !rx1Var.m8()) {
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
