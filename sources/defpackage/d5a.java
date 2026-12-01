package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class d5a extends g04 {
    public final int g0;
    public final h6a h0;

    public d5a(h6a h6aVar, Context context, ysb ysbVar, boolean z, boolean z2, int i, iq9 iq9Var, int i2, int i3) {
        super(context, ysbVar, z, z2, false, true, i, iq9Var, i2, false);
        this.h0 = h6aVar;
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
        v5a v5aVar;
        int i4;
        int i5;
        h6a h6aVar = this.h0;
        SparseIntArray sparseIntArray = h6aVar.y0;
        int i6 = 0;
        if (h6aVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            h6aVar.R = !h6aVar.R;
            h6aVar.e0.setVisibility(8);
            g04 g04Var = h6aVar.d0[h6aVar.R ? 1 : 0];
            h6aVar.e0 = g04Var;
            g04Var.setVisibility(0);
            d04 d04Var = h6aVar.e0.x;
            Context context = getContext();
            if (h6aVar.R) {
                i4 = 2131232135;
            } else {
                i4 = 2131232134;
            }
            d04Var.setDrawable(context.getDrawable(i4));
            d04 d04Var2 = h6aVar.e0.x;
            if (h6aVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751153;
            }
            d04Var2.setContentDescription(ve6.M0(i5, null));
            h6aVar.B(true, false, false);
            h6aVar.s0.g1(0, 0);
            return true;
        }
        d04 d04Var3 = this.E;
        if (d04Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (d04Var3 != null && this.b0 && i == 1) {
            i3 = h6aVar.n;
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
        h6aVar.u(i3, gl.M(i6 - 2));
        h6aVar.e0.j(i, true);
        h6aVar.i0.K1 = true;
        h6aVar.v(null, true, true);
        y4a y4aVar = h6aVar.g0;
        if (y4aVar != null && (v5aVar = y4aVar.n) != null) {
            v5aVar.O1(null);
        }
        return true;
    }

    @Override
    public final void i(d04 d04Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        d04Var.setScaleX(0.0f);
        d04Var.setScaleY(0.0f);
    }
}
