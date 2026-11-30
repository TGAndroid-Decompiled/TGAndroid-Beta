package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
public final class ky0 extends a {
    public final rqa H1;
    public final oy0 I1;

    public ky0(oy0 oy0Var, Context context, rqa rqaVar) {
        super(context, null);
        this.I1 = oy0Var;
        this.H1 = rqaVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        oy0 oy0Var = this.I1;
        if (oy0Var.F1 && oy0Var.G1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.H1.invalidate();
        }
    }

    @Override
    public final void setTag(Object obj) {
        super.setTag(obj);
        this.I1.W0();
    }
}
