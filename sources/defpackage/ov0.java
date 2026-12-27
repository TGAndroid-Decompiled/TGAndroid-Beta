package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ov0 extends wa8 {
    public final byte P;
    public final Object Q;

    public ov0(byte b, Context context, Object obj) {
        super(context, null);
        this.P = b;
        this.Q = obj;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.P;
        Object obj = this.Q;
        switch (b) {
            case 0:
                rv0 rv0Var = (rv0) obj;
                ad adVar = rv0Var.d0;
                if (adVar != null && !adVar.isFocusable()) {
                    rv0Var.d0.setFocusable(true);
                    rv0Var.d0.setFocusableInTouchMode(true);
                    int J1 = rv0Var.e.J1(1);
                    if (J1 >= 0 && J1 < rv0Var.e.j3.H.size()) {
                        rv0Var.e.I0();
                        rv0Var.e.E0(J1);
                    }
                    rv0Var.d0.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                jm1 jm1Var = (jm1) obj;
                cee ceeVar = jm1Var.a1;
                ad adVar2 = jm1Var.R0;
                if (adVar2 != null && !adVar2.isFocusable()) {
                    adVar2.setFocusable(true);
                    adVar2.setFocusableInTouchMode(true);
                    int J12 = ceeVar.J1(3);
                    if (J12 >= 0 && J12 < ceeVar.j3.H.size()) {
                        ceeVar.I0();
                        ceeVar.E0(J12);
                    }
                    adVar2.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
