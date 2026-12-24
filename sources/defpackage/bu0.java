package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class bu0 extends n48 {
    public final byte M;
    public final Object N;

    public bu0(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                fu0 fu0Var = (fu0) obj;
                cu0 cu0Var = fu0Var.a0;
                if (cu0Var != null && !cu0Var.isFocusable()) {
                    fu0Var.a0.setFocusable(true);
                    fu0Var.a0.setFocusableInTouchMode(true);
                    int I1 = fu0Var.e.I1(1);
                    if (I1 >= 0 && I1 < fu0Var.e.g3.E.size()) {
                        fu0Var.e.I0();
                        fu0Var.e.E0(I1);
                    }
                    fu0Var.a0.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                sk1 sk1Var = (sk1) obj;
                pmc pmcVar = sk1Var.X0;
                cu0 cu0Var2 = sk1Var.O0;
                if (cu0Var2 != null && !cu0Var2.isFocusable()) {
                    cu0Var2.setFocusable(true);
                    cu0Var2.setFocusableInTouchMode(true);
                    int I12 = pmcVar.I1(3);
                    if (I12 >= 0 && I12 < pmcVar.g3.E.size()) {
                        pmcVar.I0();
                        pmcVar.E0(I12);
                    }
                    cu0Var2.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
