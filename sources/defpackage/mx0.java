package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class mx0 extends ow0 {
    public final byte U0;
    public final Object V0;

    public mx0(Object obj, Context context, stb stbVar, int i, byte b) {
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
                ux0 ux0Var = (ux0) this.V0;
                Paint paint = ux0Var.R;
                if (z) {
                    ux0Var.j();
                    ow owVar = ux0Var.Z0;
                    if (ux0Var.o()) {
                        r = ux0Var.x0.e;
                    } else {
                        r = mhc.r(zg7.s1(ux0Var.I).X1(Long.valueOf(ux0Var.J)));
                    }
                    owVar.a(r, str);
                    ow owVar2 = ux0Var.Z0;
                    if (ol.B(paint.getColor()) <= 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    owVar2.b(z2, false);
                    ux0Var.Z0.setBackgroundColor(paint.getColor());
                    ux0Var.Y0 = str;
                }
                ow owVar3 = ux0Var.Z0;
                ux0Var.X0 = z;
                ol.U3(owVar3, z, 1.0f, true, false);
                invalidate();
                return;
            default:
                return;
        }
    }

    @Override
    public final void H(kw0 kw0Var) {
        byte b = this.U0;
        Object obj = this.V0;
        switch (b) {
            case 0:
                ux0 ux0Var = (ux0) obj;
                ux0Var.x.setWebView(kw0Var);
                us0 us0Var = ux0Var.D0;
                if (us0Var != null) {
                    us0Var.k = kw0Var;
                }
                ux0Var.o0.setWebView(kw0Var);
                ux0Var.K();
                return;
            default:
                ((r32) obj).U.setWebView(kw0Var);
                return;
        }
    }

    @Override
    public final void I(kw0 kw0Var) {
        switch (this.U0) {
            case 0:
                ux0 ux0Var = (ux0) this.V0;
                us0 us0Var = ux0Var.D0;
                if (us0Var != null && us0Var.k == kw0Var) {
                    us0Var.k = null;
                    us0Var.b();
                }
                ux0Var.o0.setWebView(null);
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
                    r32 r32Var = (r32) this.V0;
                    if (!r32Var.c0) {
                        r32Var.c0 = true;
                        r32Var.J.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
