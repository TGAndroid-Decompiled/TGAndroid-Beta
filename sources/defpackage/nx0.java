package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class nx0 extends pw0 {
    public final byte U0;
    public final Object V0;

    public nx0(Object obj, Context context, stb stbVar, int i, byte b) {
        super(i, stbVar, context, true);
        this.U0 = b;
        this.V0 = obj;
    }

    @Override
    public final void B(boolean z, String str) {
        String r;
        boolean z2;
        switch (this.U0) {
            case 0:
                vx0 vx0Var = (vx0) this.V0;
                Paint paint = vx0Var.R;
                if (z) {
                    vx0Var.j();
                    pw pwVar = vx0Var.Z0;
                    if (vx0Var.o()) {
                        r = vx0Var.x0.e;
                    } else {
                        r = mhc.r(ah7.s1(vx0Var.I).X1(Long.valueOf(vx0Var.J)));
                    }
                    pwVar.a(r, str);
                    pw pwVar2 = vx0Var.Z0;
                    if (pl.B(paint.getColor()) <= 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    pwVar2.b(z2, false);
                    vx0Var.Z0.setBackgroundColor(paint.getColor());
                    vx0Var.Y0 = str;
                }
                pw pwVar3 = vx0Var.Z0;
                vx0Var.X0 = z;
                pl.V3(pwVar3, z, 1.0f, true, false);
                invalidate();
                return;
            default:
                return;
        }
    }

    @Override
    public final void H(lw0 lw0Var) {
        byte b = this.U0;
        Object obj = this.V0;
        switch (b) {
            case 0:
                vx0 vx0Var = (vx0) obj;
                vx0Var.x.setWebView(lw0Var);
                vs0 vs0Var = vx0Var.D0;
                if (vs0Var != null) {
                    vs0Var.k = lw0Var;
                }
                vx0Var.o0.setWebView(lw0Var);
                vx0Var.K();
                return;
            default:
                ((s32) obj).U.setWebView(lw0Var);
                return;
        }
    }

    @Override
    public final void I(lw0 lw0Var) {
        switch (this.U0) {
            case 0:
                vx0 vx0Var = (vx0) this.V0;
                vs0 vs0Var = vx0Var.D0;
                if (vs0Var != null && vs0Var.k == lw0Var) {
                    vs0Var.k = null;
                    vs0Var.b();
                }
                vx0Var.o0.setWebView(null);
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
                    s32 s32Var = (s32) this.V0;
                    if (!s32Var.c0) {
                        s32Var.c0 = true;
                        s32Var.J.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
