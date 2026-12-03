package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class h28 implements Runnable {
    public final byte a;
    public final l28 b;
    public final gia c;

    public h28(l28 l28Var, gia giaVar, byte b) {
        this.a = b;
        this.b = l28Var;
        this.c = giaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        gia giaVar = this.c;
        l28 l28Var = this.b;
        switch (b) {
            case 0:
                l28Var.c = giaVar;
                RectF rectF = l28Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    l28Var.h = rectF;
                }
                l28Var.c.a(rectF);
                xt8 xt8Var = l28Var.a;
                if (xt8Var != null) {
                    xt8Var.Z();
                    return;
                }
                return;
            default:
                if (giaVar != null && l28Var.q == 0) {
                    l28Var.q = vsb.b(l28Var.g);
                }
                boolean z3 = l28Var.H;
                if (giaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (giaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    l28Var.H = z2;
                    ValueAnimator valueAnimator = l28Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        l28Var.K = null;
                    }
                    float f2 = l28Var.I;
                    if (l28Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    l28Var.K = ofFloat;
                    ofFloat.addUpdateListener(new g28(l28Var, (byte) 0));
                    l28Var.K.addListener(new k28(l28Var, (byte) 0));
                    l28Var.K.setInterpolator(j63.h);
                    l28Var.K.start();
                    l28Var.d = giaVar;
                    xt8 xt8Var2 = l28Var.a;
                    if (xt8Var2 != null) {
                        xt8Var2.Z();
                    }
                    if (l28Var.H) {
                        vx0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (giaVar != l28Var.d) {
                    l28Var.d = giaVar;
                    xt8 xt8Var3 = l28Var.a;
                    if (xt8Var3 != null) {
                        xt8Var3.Z();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
