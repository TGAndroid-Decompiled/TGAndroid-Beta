package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class fy0 extends hx0 {
    public final byte X0;
    public final Object Y0;

    public fy0(Object obj, Context context, ule uleVar, int i, byte b) {
        super(i, uleVar, context, true);
        this.X0 = b;
        this.Y0 = obj;
    }

    @Override
    public final void B(boolean z, String str) {
        String r;
        boolean z2;
        switch (this.X0) {
            case 0:
                ny0 ny0Var = (ny0) this.Y0;
                Paint paint = ny0Var.U;
                if (z) {
                    ny0Var.i();
                    lx lxVar = ny0Var.c1;
                    if (ny0Var.o()) {
                        r = ny0Var.A0.e;
                    } else {
                        r = faf.r(mk7.w1(ny0Var.L).b2(Long.valueOf(ny0Var.M)));
                    }
                    lxVar.a(r, str);
                    lx lxVar2 = ny0Var.c1;
                    if (nm.B(paint.getColor()) <= 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    lxVar2.b(z2, false);
                    ny0Var.c1.setBackgroundColor(paint.getColor());
                    ny0Var.b1 = str;
                }
                lx lxVar3 = ny0Var.c1;
                ny0Var.a1 = z;
                nm.Y3(lxVar3, z, 1.0f, true, false);
                invalidate();
                return;
            default:
                return;
        }
    }

    @Override
    public final void H(dx0 dx0Var) {
        byte b = this.X0;
        Object obj = this.Y0;
        switch (b) {
            case 0:
                ny0 ny0Var = (ny0) obj;
                ny0Var.x.setWebView(dx0Var);
                qt0 qt0Var = ny0Var.G0;
                if (qt0Var != null) {
                    qt0Var.k = dx0Var;
                }
                ny0Var.r0.setWebView(dx0Var);
                ny0Var.K();
                return;
            default:
                ((q32) obj).a0.setWebView(dx0Var);
                return;
        }
    }

    @Override
    public final void I(dx0 dx0Var) {
        switch (this.X0) {
            case 0:
                ny0 ny0Var = (ny0) this.Y0;
                qt0 qt0Var = ny0Var.G0;
                if (qt0Var != null && qt0Var.k == dx0Var) {
                    qt0Var.k = null;
                    qt0Var.b();
                }
                ny0Var.r0.setWebView(null);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.X0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    q32 q32Var = (q32) this.Y0;
                    if (!q32Var.f0) {
                        q32Var.f0 = true;
                        q32Var.M.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
