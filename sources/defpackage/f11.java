package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
public final class f11 extends a {
    public final j5b L1;
    public final j11 M1;

    public f11(j11 j11Var, Context context, j5b j5bVar) {
        super(context, null);
        this.M1 = j11Var;
        this.L1 = j5bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        j11 j11Var = this.M1;
        if (j11Var.E1 && j11Var.F1) {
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
