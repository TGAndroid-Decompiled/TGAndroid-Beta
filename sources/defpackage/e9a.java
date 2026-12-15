package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class e9a extends v14 {
    public final int g0;
    public final jaa h0;

    public e9a(jaa jaaVar, Context context, rxb rxbVar, boolean z, boolean z2, int i, ty9 ty9Var, int i2, int i3) {
        super(context, rxbVar, z, z2, false, true, i, ty9Var, i2, false);
        this.h0 = jaaVar;
        this.g0 = i3;
    }

    @Override
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int i3;
        w9a w9aVar;
        int i4;
        int i5;
        jaa jaaVar = this.h0;
        SparseIntArray sparseIntArray = jaaVar.y0;
        int i6 = 0;
        if (jaaVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            jaaVar.R = !jaaVar.R;
            jaaVar.e0.setVisibility(8);
            v14 v14Var = jaaVar.d0[jaaVar.R ? 1 : 0];
            jaaVar.e0 = v14Var;
            v14Var.setVisibility(0);
            s14 s14Var = jaaVar.e0.x;
            Context context = getContext();
            if (jaaVar.R) {
                i4 = 2131232137;
            } else {
                i4 = 2131232136;
            }
            s14Var.setDrawable(context.getDrawable(i4));
            s14 s14Var2 = jaaVar.e0.x;
            if (jaaVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751155;
            }
            s14Var2.setContentDescription(fi6.M0(i5, null));
            jaaVar.B(true, false, false);
            jaaVar.s0.g1(0, 0);
            return true;
        }
        s14 s14Var3 = this.E;
        if (s14Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (s14Var3 != null && this.b0 && i == 1) {
            i3 = jaaVar.n;
        } else {
            if ((i7 != 4 || i != 0) && i > 0) {
                int i9 = i - i8;
                if (sparseIntArray.indexOfKey(i9) >= 0) {
                    i3 = sparseIntArray.get(i9);
                }
            }
            i3 = 0;
        }
        if (i7 == 6) {
            i6 = 7;
        }
        jaaVar.u(i3, bm.M(i6 - 2));
        jaaVar.e0.j(i, true);
        jaaVar.i0.K1 = true;
        jaaVar.v(null, true, true);
        z8a z8aVar = jaaVar.g0;
        if (z8aVar != null && (w9aVar = z8aVar.n) != null) {
            w9aVar.P1(null);
        }
        return true;
    }

    @Override
    public final void i(s14 s14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        s14Var.setScaleX(0.0f);
        s14Var.setScaleY(0.0f);
    }
}
