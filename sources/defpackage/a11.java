package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
public final class a11 extends a {
    public final b6b L1;
    public final e11 M1;

    public a11(e11 e11Var, Context context, b6b b6bVar) {
        super(context, null);
        this.M1 = e11Var;
        this.L1 = b6bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e11 e11Var = this.M1;
        if (e11Var.E1 && e11Var.F1) {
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
