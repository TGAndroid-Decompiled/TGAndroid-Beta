package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
public final class iz0 extends a {
    public final psa I1;
    public final mz0 J1;

    public iz0(mz0 mz0Var, Context context, psa psaVar) {
        super(context, null);
        this.J1 = mz0Var;
        this.I1 = psaVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        mz0 mz0Var = this.J1;
        if (mz0Var.B1 && mz0Var.C1) {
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
