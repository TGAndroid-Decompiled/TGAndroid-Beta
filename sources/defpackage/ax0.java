package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class ax0 extends cw0 {
    public final byte U0;
    public final Object V0;

    public ax0(Object obj, Context context, atb atbVar, int i, byte b) {
        super(i, atbVar, context, true);
        this.U0 = b;
        this.V0 = obj;
    }

    @Override
    public final void B(boolean z, String str) {
        String r;
        boolean z2;
        switch (this.U0) {
            case 0:
                ix0 ix0Var = (ix0) this.V0;
                Paint paint = ix0Var.R;
                if (z) {
                    ix0Var.j();
                    bw bwVar = ix0Var.Z0;
                    if (ix0Var.o()) {
                        r = ix0Var.x0.e;
                    } else {
                        r = rgc.r(fg7.s1(ix0Var.I).X1(Long.valueOf(ix0Var.J)));
                    }
                    bwVar.a(r, str);
                    bw bwVar2 = ix0Var.Z0;
                    if (gl.B(paint.getColor()) <= 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bwVar2.b(z2, false);
                    ix0Var.Z0.setBackgroundColor(paint.getColor());
                    ix0Var.Y0 = str;
                }
                bw bwVar3 = ix0Var.Z0;
                ix0Var.X0 = z;
                gl.U3(bwVar3, z, 1.0f, true, false);
                invalidate();
                return;
            default:
                return;
        }
    }

    @Override
    public final void H(yv0 yv0Var) {
        byte b = this.U0;
        Object obj = this.V0;
        switch (b) {
            case 0:
                ix0 ix0Var = (ix0) obj;
                ix0Var.x.setWebView(yv0Var);
                is0 is0Var = ix0Var.D0;
                if (is0Var != null) {
                    is0Var.k = yv0Var;
                }
                ix0Var.o0.setWebView(yv0Var);
                ix0Var.K();
                return;
            default:
                ((e32) obj).U.setWebView(yv0Var);
                return;
        }
    }

    @Override
    public final void I(yv0 yv0Var) {
        switch (this.U0) {
            case 0:
                ix0 ix0Var = (ix0) this.V0;
                is0 is0Var = ix0Var.D0;
                if (is0Var != null && is0Var.k == yv0Var) {
                    is0Var.k = null;
                    is0Var.b();
                }
                ix0Var.o0.setWebView(null);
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
                    e32 e32Var = (e32) this.V0;
                    if (!e32Var.c0) {
                        e32Var.c0 = true;
                        e32Var.J.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
