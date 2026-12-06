package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class sx0 extends uw0 {
    public final byte U0;
    public final Object V0;

    public sx0(Object obj, Context context, nvb nvbVar, int i, byte b) {
        super(i, nvbVar, context, true);
        this.U0 = b;
        this.V0 = obj;
    }

    @Override
    public final void B(boolean z, String str) {
        String r;
        boolean z2;
        switch (this.U0) {
            case 0:
                ay0 ay0Var = (ay0) this.V0;
                Paint paint = ay0Var.R;
                if (z) {
                    ay0Var.j();
                    uw uwVar = ay0Var.Z0;
                    if (ay0Var.o()) {
                        r = ay0Var.x0.e;
                    } else {
                        r = ijc.r(qh7.s1(ay0Var.I).X1(Long.valueOf(ay0Var.J)));
                    }
                    uwVar.a(r, str);
                    uw uwVar2 = ay0Var.Z0;
                    if (ul.B(paint.getColor()) <= 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    uwVar2.b(z2, false);
                    ay0Var.Z0.setBackgroundColor(paint.getColor());
                    ay0Var.Y0 = str;
                }
                uw uwVar3 = ay0Var.Z0;
                ay0Var.X0 = z;
                ul.V3(uwVar3, z, 1.0f, true, false);
                invalidate();
                return;
            default:
                return;
        }
    }

    @Override
    public final void H(qw0 qw0Var) {
        byte b = this.U0;
        Object obj = this.V0;
        switch (b) {
            case 0:
                ay0 ay0Var = (ay0) obj;
                ay0Var.x.setWebView(qw0Var);
                at0 at0Var = ay0Var.D0;
                if (at0Var != null) {
                    at0Var.k = qw0Var;
                }
                ay0Var.o0.setWebView(qw0Var);
                ay0Var.K();
                return;
            default:
                ((w32) obj).U.setWebView(qw0Var);
                return;
        }
    }

    @Override
    public final void I(qw0 qw0Var) {
        switch (this.U0) {
            case 0:
                ay0 ay0Var = (ay0) this.V0;
                at0 at0Var = ay0Var.D0;
                if (at0Var != null && at0Var.k == qw0Var) {
                    at0Var.k = null;
                    at0Var.b();
                }
                ay0Var.o0.setWebView(null);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.U0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    w32 w32Var = (w32) this.V0;
                    if (!w32Var.c0) {
                        w32Var.c0 = true;
                        w32Var.J.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
