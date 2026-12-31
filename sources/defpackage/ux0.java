package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class ux0 extends ww0 {
    public final byte X0;
    public final Object Y0;

    public ux0(Object obj, Context context, wue wueVar, int i, byte b) {
        super(i, wueVar, context, true);
        this.X0 = b;
        this.Y0 = obj;
    }

    @Override
    public final void B(boolean z, String str) {
        String r;
        boolean z2;
        switch (this.X0) {
            case 0:
                cy0 cy0Var = (cy0) this.Y0;
                Paint paint = cy0Var.U;
                if (z) {
                    cy0Var.j();
                    hx hxVar = cy0Var.c1;
                    if (cy0Var.o()) {
                        r = cy0Var.A0.e;
                    } else {
                        r = iif.r(gg7.w1(cy0Var.L).b2(Long.valueOf(cy0Var.M)));
                    }
                    hxVar.a(r, str);
                    hx hxVar2 = cy0Var.c1;
                    if (pm.B(paint.getColor()) <= 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hxVar2.b(z2, false);
                    cy0Var.c1.setBackgroundColor(paint.getColor());
                    cy0Var.b1 = str;
                }
                hx hxVar3 = cy0Var.c1;
                cy0Var.a1 = z;
                pm.Y3(hxVar3, z, 1.0f, true, false);
                invalidate();
                return;
            default:
                return;
        }
    }

    @Override
    public final void H(sw0 sw0Var) {
        byte b = this.X0;
        Object obj = this.Y0;
        switch (b) {
            case 0:
                cy0 cy0Var = (cy0) obj;
                cy0Var.x.setWebView(sw0Var);
                ft0 ft0Var = cy0Var.G0;
                if (ft0Var != null) {
                    ft0Var.k = sw0Var;
                }
                cy0Var.r0.setWebView(sw0Var);
                cy0Var.K();
                return;
            default:
                ((m22) obj).a0.setWebView(sw0Var);
                return;
        }
    }

    @Override
    public final void I(sw0 sw0Var) {
        switch (this.X0) {
            case 0:
                cy0 cy0Var = (cy0) this.Y0;
                ft0 ft0Var = cy0Var.G0;
                if (ft0Var != null && ft0Var.k == sw0Var) {
                    ft0Var.k = null;
                    ft0Var.b();
                }
                cy0Var.r0.setWebView(null);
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
                    m22 m22Var = (m22) this.Y0;
                    if (!m22Var.f0) {
                        m22Var.f0 = true;
                        m22Var.M.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
