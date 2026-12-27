package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class fz0 extends hy0 {
    public final byte X0;
    public final Object Y0;

    public fz0(Object obj, Context context, krd krdVar, int i, byte b) {
        super(i, krdVar, context, true);
        this.X0 = b;
        this.Y0 = obj;
    }

    @Override
    public final void B(boolean z, String str) {
        String r;
        boolean z2;
        switch (this.X0) {
            case 0:
                nz0 nz0Var = (nz0) this.Y0;
                Paint paint = nz0Var.U;
                if (z) {
                    nz0Var.j();
                    zx zxVar = nz0Var.c1;
                    if (nz0Var.o()) {
                        r = nz0Var.A0.e;
                    } else {
                        r = zfe.r(kq7.w1(nz0Var.L).b2(Long.valueOf(nz0Var.M)));
                    }
                    zxVar.a(r, str);
                    zx zxVar2 = nz0Var.c1;
                    if (an.B(paint.getColor()) <= 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zxVar2.b(z2, false);
                    nz0Var.c1.setBackgroundColor(paint.getColor());
                    nz0Var.b1 = str;
                }
                zx zxVar3 = nz0Var.c1;
                nz0Var.a1 = z;
                an.Y3(zxVar3, z, 1.0f, true, false);
                invalidate();
                return;
            default:
                return;
        }
    }

    @Override
    public final void H(cy0 cy0Var) {
        byte b = this.X0;
        Object obj = this.Y0;
        switch (b) {
            case 0:
                nz0 nz0Var = (nz0) obj;
                nz0Var.x.setWebView(cy0Var);
                ou0 ou0Var = nz0Var.G0;
                if (ou0Var != null) {
                    ou0Var.k = cy0Var;
                }
                nz0Var.r0.setWebView(cy0Var);
                nz0Var.K();
                return;
            default:
                ((n52) obj).a0.setWebView(cy0Var);
                return;
        }
    }

    @Override
    public final void I(cy0 cy0Var) {
        switch (this.X0) {
            case 0:
                nz0 nz0Var = (nz0) this.Y0;
                ou0 ou0Var = nz0Var.G0;
                if (ou0Var != null && ou0Var.k == cy0Var) {
                    ou0Var.k = null;
                    ou0Var.b();
                }
                nz0Var.r0.setWebView(null);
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
                    n52 n52Var = (n52) this.Y0;
                    if (!n52Var.f0) {
                        n52Var.f0 = true;
                        n52Var.M.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
