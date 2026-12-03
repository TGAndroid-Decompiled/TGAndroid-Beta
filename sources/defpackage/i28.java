package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class i28 implements Runnable {
    public final byte a;
    public final m28 b;
    public final hia c;

    public i28(m28 m28Var, hia hiaVar, byte b) {
        this.a = b;
        this.b = m28Var;
        this.c = hiaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        hia hiaVar = this.c;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                m28Var.c = hiaVar;
                RectF rectF = m28Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    m28Var.h = rectF;
                }
                m28Var.c.a(rectF);
                yt8 yt8Var = m28Var.a;
                if (yt8Var != null) {
                    yt8Var.Z();
                    return;
                }
                return;
            default:
                if (hiaVar != null && m28Var.q == 0) {
                    m28Var.q = wsb.b(m28Var.g);
                }
                boolean z3 = m28Var.H;
                if (hiaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (hiaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    m28Var.H = z2;
                    ValueAnimator valueAnimator = m28Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        m28Var.K = null;
                    }
                    float f2 = m28Var.I;
                    if (m28Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    m28Var.K = ofFloat;
                    ofFloat.addUpdateListener(new h28(m28Var, (byte) 0));
                    m28Var.K.addListener(new l28(m28Var, (byte) 0));
                    m28Var.K.setInterpolator(k63.h);
                    m28Var.K.start();
                    m28Var.d = hiaVar;
                    yt8 yt8Var2 = m28Var.a;
                    if (yt8Var2 != null) {
                        yt8Var2.Z();
                    }
                    if (m28Var.H) {
                        wx0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (hiaVar != m28Var.d) {
                    m28Var.d = hiaVar;
                    yt8 yt8Var3 = m28Var.a;
                    if (yt8Var3 != null) {
                        yt8Var3.Z();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
