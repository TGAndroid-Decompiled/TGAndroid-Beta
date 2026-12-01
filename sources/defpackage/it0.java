package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class it0 extends sy7 {
    public final byte M;
    public final Object N;

    public it0(byte b, Context context, Object obj) {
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
                mt0 mt0Var = (mt0) obj;
                jt0 jt0Var = mt0Var.a0;
                if (jt0Var != null && !jt0Var.isFocusable()) {
                    mt0Var.a0.setFocusable(true);
                    mt0Var.a0.setFocusableInTouchMode(true);
                    int G1 = mt0Var.e.G1(1);
                    if (G1 >= 0 && G1 < mt0Var.e.g3.E.size()) {
                        mt0Var.e.G0();
                        mt0Var.e.C0(G1);
                    }
                    mt0Var.a0.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                wj1 wj1Var = (wj1) obj;
                vec vecVar = wj1Var.X0;
                jt0 jt0Var2 = wj1Var.O0;
                if (jt0Var2 != null && !jt0Var2.isFocusable()) {
                    jt0Var2.setFocusable(true);
                    jt0Var2.setFocusableInTouchMode(true);
                    int G12 = vecVar.G1(3);
                    if (G12 >= 0 && G12 < vecVar.g3.E.size()) {
                        vecVar.G0();
                        vecVar.C0(G12);
                    }
                    jt0Var2.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
