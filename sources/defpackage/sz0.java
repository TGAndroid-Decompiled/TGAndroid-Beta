package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
public final class sz0 extends a {
    public final jwa I1;
    public final wz0 J1;

    public sz0(wz0 wz0Var, Context context, jwa jwaVar) {
        super(context, null);
        this.J1 = wz0Var;
        this.I1 = jwaVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wz0 wz0Var = this.J1;
        if (wz0Var.B1 && wz0Var.C1) {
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
        this.J1.Q0();
    }
}
