package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
public final class nz0 extends a {
    public final kua I1;
    public final rz0 J1;

    public nz0(rz0 rz0Var, Context context, kua kuaVar) {
        super(context, null);
        this.J1 = rz0Var;
        this.I1 = kuaVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        rz0 rz0Var = this.J1;
        if (rz0Var.B1 && rz0Var.C1) {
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
