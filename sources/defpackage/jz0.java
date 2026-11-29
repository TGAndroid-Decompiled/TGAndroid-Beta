package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
public final class jz0 extends a {
    public final rpa H1;
    public final nz0 I1;

    public jz0(nz0 nz0Var, Context context, rpa rpaVar) {
        super(context, null);
        this.I1 = nz0Var;
        this.H1 = rpaVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        nz0 nz0Var = this.I1;
        if (nz0Var.F1 && nz0Var.G1) {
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
