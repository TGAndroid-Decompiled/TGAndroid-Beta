package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class vt0 extends q08 {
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
                    int G1 = zt0Var.e.G1(1);
                    if (G1 >= 0 && G1 < zt0Var.e.g3.E.size()) {
                        zt0Var.e.G0();
                        zt0Var.e.C0(G1);
                    }
                    zt0Var.a0.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                jk1 jk1Var = (jk1) obj;
                fhc fhcVar = jk1Var.X0;
                wt0 wt0Var2 = jk1Var.O0;
                if (wt0Var2 != null && !wt0Var2.isFocusable()) {
                    wt0Var2.setFocusable(true);
                    wt0Var2.setFocusableInTouchMode(true);
                    int G12 = fhcVar.G1(3);
                    if (G12 >= 0 && G12 < fhcVar.g3.E.size()) {
                        fhcVar.G0();
                        fhcVar.C0(G12);
                    }
                    wt0Var2.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
