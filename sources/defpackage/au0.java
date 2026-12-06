package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class au0 extends x08 {
    public final byte M;
    public final Object N;

    public au0(byte b, Context context, Object obj) {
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
                eu0 eu0Var = (eu0) obj;
                bu0 bu0Var = eu0Var.a0;
                if (bu0Var != null && !bu0Var.isFocusable()) {
                    eu0Var.a0.setFocusable(true);
                    eu0Var.a0.setFocusableInTouchMode(true);
                    int H1 = eu0Var.e.H1(1);
                    if (H1 >= 0 && H1 < eu0Var.e.h3.E.size()) {
                        eu0Var.e.G0();
                        eu0Var.e.C0(H1);
                    }
                    eu0Var.a0.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                pk1 pk1Var = (pk1) obj;
                mhc mhcVar = pk1Var.X0;
                bu0 bu0Var2 = pk1Var.O0;
                if (bu0Var2 != null && !bu0Var2.isFocusable()) {
                    bu0Var2.setFocusable(true);
                    bu0Var2.setFocusableInTouchMode(true);
                    int H12 = mhcVar.H1(3);
                    if (H12 >= 0 && H12 < mhcVar.h3.E.size()) {
                        mhcVar.G0();
                        mhcVar.C0(H12);
                    }
                    bu0Var2.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
