package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class jz0 extends ly0 {
    public final byte X0;
    public final Object Y0;

    public jz0(Object obj, Context context, z6c z6cVar, int i, byte b) {
        super(i, z6cVar, context, true);
        this.X0 = b;
        this.Y0 = obj;
    }

    @Override
    public final void B(boolean z, String str) {
        String r;
        boolean z2;
        switch (this.X0) {
            case 0:
                rz0 rz0Var = (rz0) this.Y0;
                Paint paint = rz0Var.U;
                if (z) {
                    rz0Var.j();
                    cy cyVar = rz0Var.c1;
                    if (rz0Var.o()) {
                        r = rz0Var.A0.e;
                    } else {
                        r = lvc.r(cq7.w1(rz0Var.L).b2(Long.valueOf(rz0Var.M)));
                    }
                    cyVar.a(r, str);
                    cy cyVar2 = rz0Var.c1;
                    if (cn.B(paint.getColor()) <= 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    cyVar2.b(z2, false);
                    rz0Var.c1.setBackgroundColor(paint.getColor());
                    rz0Var.b1 = str;
                }
                cy cyVar3 = rz0Var.c1;
                rz0Var.a1 = z;
                cn.X3(cyVar3, z, 1.0f, true, false);
                invalidate();
                return;
            default:
                return;
        }
    }

    @Override
    public final void H(gy0 gy0Var) {
        byte b = this.X0;
        Object obj = this.Y0;
        switch (b) {
            case 0:
                rz0 rz0Var = (rz0) obj;
                rz0Var.x.setWebView(gy0Var);
                su0 su0Var = rz0Var.G0;
                if (su0Var != null) {
                    su0Var.k = gy0Var;
                }
                rz0Var.r0.setWebView(gy0Var);
                rz0Var.K();
                return;
            default:
                ((s52) obj).a0.setWebView(gy0Var);
                return;
        }
    }

    @Override
    public final void I(gy0 gy0Var) {
        switch (this.X0) {
            case 0:
                rz0 rz0Var = (rz0) this.Y0;
                su0 su0Var = rz0Var.G0;
                if (su0Var != null && su0Var.k == gy0Var) {
                    su0Var.k = null;
                    su0Var.b();
                }
                rz0Var.r0.setWebView(null);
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
                    s52 s52Var = (s52) this.Y0;
                    if (!s52Var.f0) {
                        s52Var.f0 = true;
                        s52Var.M.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
