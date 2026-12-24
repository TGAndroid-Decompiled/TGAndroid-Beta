package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
public final class g11 extends a {
    public final i6b L1;
    public final k11 M1;

    public g11(k11 k11Var, Context context, i6b i6bVar) {
        super(context, null);
        this.M1 = k11Var;
        this.L1 = i6bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k11 k11Var = this.M1;
        if (k11Var.E1 && k11Var.F1) {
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
        this.M1.R0();
    }
}
