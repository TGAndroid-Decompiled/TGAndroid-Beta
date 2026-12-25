package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class sv0 extends da8 {
    public final byte P;
    public final Object Q;

    public sv0(byte b, Context context, Object obj) {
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
                vv0 vv0Var = (vv0) obj;
                ad adVar = vv0Var.d0;
                if (adVar != null && !adVar.isFocusable()) {
                    vv0Var.d0.setFocusable(true);
                    vv0Var.d0.setFocusableInTouchMode(true);
                    int J1 = vv0Var.e.J1(1);
                    if (J1 >= 0 && J1 < vv0Var.e.j3.H.size()) {
                        vv0Var.e.I0();
                        vv0Var.e.E0(J1);
                    }
                    vv0Var.d0.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                nm1 nm1Var = (nm1) obj;
                ptc ptcVar = nm1Var.a1;
                ad adVar2 = nm1Var.R0;
                if (adVar2 != null && !adVar2.isFocusable()) {
                    adVar2.setFocusable(true);
                    adVar2.setFocusableInTouchMode(true);
                    int J12 = ptcVar.J1(3);
                    if (J12 >= 0 && J12 < ptcVar.j3.H.size()) {
                        ptcVar.I0();
                        ptcVar.E0(J12);
                    }
                    adVar2.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
