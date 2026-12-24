package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
public final class oz0 extends a {
    public final oya I1;
    public final sz0 J1;

    public oz0(sz0 sz0Var, Context context, oya oyaVar) {
        super(context, null);
        this.J1 = sz0Var;
        this.I1 = oyaVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sz0 sz0Var = this.J1;
        if (sz0Var.B1 && sz0Var.C1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.I1.invalidate();
        }
    }

    @Override
    public final void setTag(Object obj) {
        super.setTag(obj);
        this.J1.R0();
    }
}
