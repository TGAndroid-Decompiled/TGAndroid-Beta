package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
public final class g01 extends a {
    public final l4b L1;
    public final k01 M1;

    public g01(k01 k01Var, Context context, l4b l4bVar) {
        super(context, null);
        this.M1 = k01Var;
        this.L1 = l4bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k01 k01Var = this.M1;
        if (k01Var.E1 && k01Var.F1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.L1.invalidate();
        }
    }

    @Override
    public final void setTag(Object obj) {
        super.setTag(obj);
        this.M1.Q0();
    }
}
