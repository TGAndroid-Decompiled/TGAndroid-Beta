package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
public final class hz0 extends a {
    public final psa I1;
    public final lz0 J1;

    public hz0(lz0 lz0Var, Context context, psa psaVar) {
        super(context, null);
        this.J1 = lz0Var;
        this.I1 = psaVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        lz0 lz0Var = this.J1;
        if (lz0Var.B1 && lz0Var.C1) {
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
