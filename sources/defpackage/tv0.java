package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class tv0 extends ab8 {
    public final byte P;
    public final Object Q;

    public tv0(byte b, Context context, Object obj) {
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
                wv0 wv0Var = (wv0) obj;
                ad adVar = wv0Var.d0;
                if (adVar != null && !adVar.isFocusable()) {
                    wv0Var.d0.setFocusable(true);
                    wv0Var.d0.setFocusableInTouchMode(true);
                    int I1 = wv0Var.e.I1(1);
                    if (I1 >= 0 && I1 < wv0Var.e.j3.H.size()) {
                        wv0Var.e.I0();
                        wv0Var.e.E0(I1);
                    }
                    wv0Var.d0.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                pm1 pm1Var = (pm1) obj;
                yuc yucVar = pm1Var.a1;
                ad adVar2 = pm1Var.R0;
                if (adVar2 != null && !adVar2.isFocusable()) {
                    adVar2.setFocusable(true);
                    adVar2.setFocusableInTouchMode(true);
                    int I12 = yucVar.I1(3);
                    if (I12 >= 0 && I12 < yucVar.j3.H.size()) {
                        yucVar.I0();
                        yucVar.E0(I12);
                    }
                    adVar2.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
