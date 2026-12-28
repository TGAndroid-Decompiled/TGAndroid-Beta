package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class e68 implements Runnable {
    public final byte a;
    public final i68 b;
    public final ala c;

    public e68(i68 i68Var, ala alaVar, byte b) {
        this.a = b;
        this.b = i68Var;
        this.c = alaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        ala alaVar = this.c;
        i68 i68Var = this.b;
        switch (b) {
            case 0:
                i68Var.c = alaVar;
                RectF rectF = i68Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    i68Var.h = rectF;
                }
                i68Var.c.a(rectF);
                p77 p77Var = i68Var.a;
                if (p77Var != null) {
                    p77Var.e0();
                    return;
                }
                return;
            default:
                if (alaVar != null && i68Var.q == 0) {
                    i68Var.q = zhe.b(i68Var.g);
                }
                boolean z3 = i68Var.H;
                if (alaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (alaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i68Var.H = z2;
                    ValueAnimator valueAnimator = i68Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        i68Var.K = null;
                    }
                    float f2 = i68Var.I;
                    if (i68Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    i68Var.K = ofFloat;
                    ofFloat.addUpdateListener(new d68(i68Var, (byte) 0));
                    i68Var.K.addListener(new h68(i68Var, (byte) 0));
                    i68Var.K.setInterpolator(h63.h);
                    i68Var.K.start();
                    i68Var.d = alaVar;
                    p77 p77Var2 = i68Var.a;
                    if (p77Var2 != null) {
                        p77Var2.e0();
                    }
                    if (i68Var.H) {
                        oy0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (alaVar != i68Var.d) {
                    i68Var.d = alaVar;
                    p77 p77Var3 = i68Var.a;
                    if (p77Var3 != null) {
                        p77Var3.e0();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
