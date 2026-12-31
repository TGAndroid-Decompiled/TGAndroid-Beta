package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class m38 implements Runnable {
    public final byte a;
    public final q38 b;
    public final kga c;

    public m38(q38 q38Var, kga kgaVar, byte b) {
        this.a = b;
        this.b = q38Var;
        this.c = kgaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        kga kgaVar = this.c;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.c = kgaVar;
                RectF rectF = q38Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    q38Var.h = rectF;
                }
                q38Var.c.a(rectF);
                g88 g88Var = q38Var.a;
                if (g88Var != null) {
                    g88Var.x0();
                    return;
                }
                return;
            default:
                if (kgaVar != null && q38Var.q == 0) {
                    q38Var.q = zte.b(q38Var.g);
                }
                boolean z3 = q38Var.H;
                if (kgaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (kgaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    q38Var.H = z2;
                    ValueAnimator valueAnimator = q38Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        q38Var.K = null;
                    }
                    float f2 = q38Var.I;
                    if (q38Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    q38Var.K = ofFloat;
                    ofFloat.addUpdateListener(new l38(q38Var, (byte) 0));
                    q38Var.K.addListener(new p38(q38Var, (byte) 0));
                    q38Var.K.setInterpolator(t43.h);
                    q38Var.K.start();
                    q38Var.d = kgaVar;
                    g88 g88Var2 = q38Var.a;
                    if (g88Var2 != null) {
                        g88Var2.x0();
                    }
                    if (q38Var.H) {
                        dy0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (kgaVar != q38Var.d) {
                    q38Var.d = kgaVar;
                    g88 g88Var3 = q38Var.a;
                    if (g88Var3 != null) {
                        g88Var3.x0();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
