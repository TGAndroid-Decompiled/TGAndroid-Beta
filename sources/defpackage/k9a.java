package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class k9a extends y14 {
    public final int g0;
    public final paa h0;

    public k9a(paa paaVar, Context context, cyb cybVar, boolean z, boolean z2, int i, wy9 wy9Var, int i2, int i3) {
        super(context, cybVar, z, z2, false, true, i, wy9Var, i2, false);
        this.h0 = paaVar;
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
        caa caaVar;
        int i4;
        int i5;
        paa paaVar = this.h0;
        SparseIntArray sparseIntArray = paaVar.y0;
        int i6 = 0;
        if (paaVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            paaVar.R = !paaVar.R;
            paaVar.e0.setVisibility(8);
            y14 y14Var = paaVar.d0[paaVar.R ? 1 : 0];
            paaVar.e0 = y14Var;
            y14Var.setVisibility(0);
            v14 v14Var = paaVar.e0.x;
            Context context = getContext();
            if (paaVar.R) {
                i4 = 2131232137;
            } else {
                i4 = 2131232136;
            }
            v14Var.setDrawable(context.getDrawable(i4));
            v14 v14Var2 = paaVar.e0.x;
            if (paaVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751155;
            }
            v14Var2.setContentDescription(ki6.M0(i5, null));
            paaVar.B(true, false, false);
            paaVar.s0.g1(0, 0);
            return true;
        }
        v14 v14Var3 = this.E;
        if (v14Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (v14Var3 != null && this.b0 && i == 1) {
            i3 = paaVar.n;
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
        paaVar.u(i3, bm.M(i6 - 2));
        paaVar.e0.j(i, true);
        paaVar.i0.K1 = true;
        paaVar.v(null, true, true);
        f9a f9aVar = paaVar.g0;
        if (f9aVar != null && (caaVar = f9aVar.n) != null) {
            caaVar.P1(null);
        }
        return true;
    }

    @Override
    public final void i(v14 v14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        v14Var.setScaleX(0.0f);
        v14Var.setScaleY(0.0f);
    }
}
