package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class fu0 extends t28 {
    public final byte M;
    public final Object N;

    public fu0(byte b, Context context, Object obj) {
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
                ju0 ju0Var = (ju0) obj;
                gu0 gu0Var = ju0Var.a0;
                if (gu0Var != null && !gu0Var.isFocusable()) {
                    ju0Var.a0.setFocusable(true);
                    ju0Var.a0.setFocusableInTouchMode(true);
                    int H1 = ju0Var.e.H1(1);
                    if (H1 >= 0 && H1 < ju0Var.e.h3.E.size()) {
                        ju0Var.e.H0();
                        ju0Var.e.D0(H1);
                    }
                    ju0Var.a0.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                vk1 vk1Var = (vk1) obj;
                pjc pjcVar = vk1Var.X0;
                gu0 gu0Var2 = vk1Var.O0;
                if (gu0Var2 != null && !gu0Var2.isFocusable()) {
                    gu0Var2.setFocusable(true);
                    gu0Var2.setFocusableInTouchMode(true);
                    int H12 = pjcVar.H1(3);
                    if (H12 >= 0 && H12 < pjcVar.h3.E.size()) {
                        pjcVar.H0();
                        pjcVar.D0(H12);
                    }
                    gu0Var2.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
