package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class kz0 extends my0 {
    public final byte X0;
    public final Object Y0;

    public kz0(Object obj, Context context, h8c h8cVar, int i, byte b) {
        super(i, h8cVar, context, true);
        this.X0 = b;
        this.Y0 = obj;
    }

    @Override
    public final void B(boolean z, String str) {
        String r;
        boolean z2;
        switch (this.X0) {
            case 0:
                sz0 sz0Var = (sz0) this.Y0;
                Paint paint = sz0Var.U;
                if (z) {
                    sz0Var.j();
                    cy cyVar = sz0Var.c1;
                    if (sz0Var.o()) {
                        r = sz0Var.A0.e;
                    } else {
                        r = uwc.r(pq7.v1(sz0Var.L).a2(Long.valueOf(sz0Var.M)));
                    }
                    cyVar.a(r, str);
                    cy cyVar2 = sz0Var.c1;
                    if (cn.B(paint.getColor()) <= 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    cyVar2.b(z2, false);
                    sz0Var.c1.setBackgroundColor(paint.getColor());
                    sz0Var.b1 = str;
                }
                cy cyVar3 = sz0Var.c1;
                sz0Var.a1 = z;
                cn.X3(cyVar3, z, 1.0f, true, false);
                invalidate();
                return;
            default:
                return;
        }
    }

    @Override
    public final void H(hy0 hy0Var) {
        byte b = this.X0;
        Object obj = this.Y0;
        switch (b) {
            case 0:
                sz0 sz0Var = (sz0) obj;
                sz0Var.x.setWebView(hy0Var);
                tu0 tu0Var = sz0Var.G0;
                if (tu0Var != null) {
                    tu0Var.k = hy0Var;
                }
                sz0Var.r0.setWebView(hy0Var);
                sz0Var.K();
                return;
            default:
                ((u52) obj).a0.setWebView(hy0Var);
                return;
        }
    }

    @Override
    public final void I(hy0 hy0Var) {
        switch (this.X0) {
            case 0:
                sz0 sz0Var = (sz0) this.Y0;
                tu0 tu0Var = sz0Var.G0;
                if (tu0Var != null && tu0Var.k == hy0Var) {
                    tu0Var.k = null;
                    tu0Var.b();
                }
                sz0Var.r0.setWebView(null);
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
                    u52 u52Var = (u52) this.Y0;
                    if (!u52Var.f0) {
                        u52Var.f0 = true;
                        u52Var.M.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
