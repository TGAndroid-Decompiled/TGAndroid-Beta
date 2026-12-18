package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class ly0 extends nx0 {
    public final byte X0;
    public final Object Y0;

    public ly0(Object obj, Context context, f6c f6cVar, int i, byte b) {
        super(i, f6cVar, context, true);
        this.X0 = b;
        this.Y0 = obj;
    }

    @Override
    public final void B(boolean z, String str) {
        String r;
        boolean z2;
        switch (this.X0) {
            case 0:
                ty0 ty0Var = (ty0) this.Y0;
                Paint paint = ty0Var.U;
                if (z) {
                    ty0Var.j();
                    bx bxVar = ty0Var.c1;
                    if (ty0Var.o()) {
                        r = ty0Var.A0.e;
                    } else {
                        r = muc.r(ep7.s1(ty0Var.L).X1(Long.valueOf(ty0Var.M)));
                    }
                    bxVar.a(r, str);
                    bx bxVar2 = ty0Var.c1;
                    if (cm.B(paint.getColor()) <= 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bxVar2.b(z2, false);
                    ty0Var.c1.setBackgroundColor(paint.getColor());
                    ty0Var.b1 = str;
                }
                bx bxVar3 = ty0Var.c1;
                ty0Var.a1 = z;
                cm.W3(bxVar3, z, 1.0f, true, false);
                invalidate();
                return;
            default:
                return;
        }
    }

    @Override
    public final void H(ix0 ix0Var) {
        byte b = this.X0;
        Object obj = this.Y0;
        switch (b) {
            case 0:
                ty0 ty0Var = (ty0) obj;
                ty0Var.x.setWebView(ix0Var);
                tt0 tt0Var = ty0Var.G0;
                if (tt0Var != null) {
                    tt0Var.k = ix0Var;
                }
                ty0Var.r0.setWebView(ix0Var);
                ty0Var.K();
                return;
            default:
                ((x42) obj).a0.setWebView(ix0Var);
                return;
        }
    }

    @Override
    public final void I(ix0 ix0Var) {
        switch (this.X0) {
            case 0:
                ty0 ty0Var = (ty0) this.Y0;
                tt0 tt0Var = ty0Var.G0;
                if (tt0Var != null && tt0Var.k == ix0Var) {
                    tt0Var.k = null;
                    tt0Var.b();
                }
                ty0Var.r0.setWebView(null);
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
                    x42 x42Var = (x42) this.Y0;
                    if (!x42Var.f0) {
                        x42Var.f0 = true;
                        x42Var.M.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
