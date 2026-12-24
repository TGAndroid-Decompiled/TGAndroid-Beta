package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class tx0 extends vw0 {
    public final byte U0;
    public final Object V0;

    public tx0(Object obj, Context context, k0c k0cVar, int i, byte b) {
        super(i, k0cVar, context, true);
        this.U0 = b;
        this.V0 = obj;
    }

    @Override
    public final void B(boolean z, String str) {
        String r;
        boolean z2;
        switch (this.U0) {
            case 0:
                by0 by0Var = (by0) this.V0;
                Paint paint = by0Var.R;
                if (z) {
                    by0Var.j();
                    zw zwVar = by0Var.Z0;
                    if (by0Var.o()) {
                        r = by0Var.x0.e;
                    } else {
                        r = moc.r(pk7.u1(by0Var.I).Z1(Long.valueOf(by0Var.J)));
                    }
                    zwVar.a(r, str);
                    zw zwVar2 = by0Var.Z0;
                    if (bm.B(paint.getColor()) <= 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zwVar2.b(z2, false);
                    by0Var.Z0.setBackgroundColor(paint.getColor());
                    by0Var.Y0 = str;
                }
                zw zwVar3 = by0Var.Z0;
                by0Var.X0 = z;
                bm.X3(zwVar3, z, 1.0f, true, false);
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
                by0 by0Var = (by0) obj;
                by0Var.x.setWebView(qw0Var);
                bt0 bt0Var = by0Var.D0;
                if (bt0Var != null) {
                    bt0Var.k = qw0Var;
                }
                by0Var.o0.setWebView(qw0Var);
                by0Var.K();
                return;
            default:
                ((p32) obj).U.setWebView(qw0Var);
                return;
        }
    }

    @Override
    public final void I(qw0 qw0Var) {
        switch (this.U0) {
            case 0:
                by0 by0Var = (by0) this.V0;
                bt0 bt0Var = by0Var.D0;
                if (bt0Var != null && bt0Var.k == qw0Var) {
                    bt0Var.k = null;
                    bt0Var.b();
                }
                by0Var.o0.setWebView(null);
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
                    p32 p32Var = (p32) this.V0;
                    if (!p32Var.c0) {
                        p32Var.c0 = true;
                        p32Var.J.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
