package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class vt0 extends iz7 {
    public final byte M;
    public final Object N;

    public vt0(byte b, Context context, Object obj) {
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
                zt0 zt0Var = (zt0) obj;
                wt0 wt0Var = zt0Var.a0;
                if (wt0Var != null && !wt0Var.isFocusable()) {
                    zt0Var.a0.setFocusable(true);
                    zt0Var.a0.setFocusableInTouchMode(true);
                    int H1 = zt0Var.e.H1(1);
                    if (H1 >= 0 && H1 < zt0Var.e.g3.E.size()) {
                        zt0Var.e.G0();
                        zt0Var.e.C0(H1);
                    }
                    zt0Var.a0.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                kk1 kk1Var = (kk1) obj;
                qfc qfcVar = kk1Var.X0;
                wt0 wt0Var2 = kk1Var.O0;
                if (wt0Var2 != null && !wt0Var2.isFocusable()) {
                    wt0Var2.setFocusable(true);
                    wt0Var2.setFocusableInTouchMode(true);
                    int H12 = qfcVar.H1(3);
                    if (H12 >= 0 && H12 < qfcVar.g3.E.size()) {
                        qfcVar.G0();
                        qfcVar.C0(H12);
                    }
                    wt0Var2.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
