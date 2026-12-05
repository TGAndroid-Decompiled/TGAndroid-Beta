package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class c7a extends b14 {
    public final int g0;
    public final g8a h0;

    public c7a(g8a g8aVar, Context context, hvb hvbVar, boolean z, boolean z2, int i, r3a r3aVar, int i2, int i3) {
        super(context, hvbVar, z, z2, false, true, i, r3aVar, i2, false);
        this.h0 = g8aVar;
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
        u7a u7aVar;
        int i4;
        int i5;
        g8a g8aVar = this.h0;
        SparseIntArray sparseIntArray = g8aVar.y0;
        int i6 = 0;
        if (g8aVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            g8aVar.R = !g8aVar.R;
            g8aVar.e0.setVisibility(8);
            b14 b14Var = g8aVar.d0[g8aVar.R ? 1 : 0];
            g8aVar.e0 = b14Var;
            b14Var.setVisibility(0);
            y04 y04Var = g8aVar.e0.x;
            Context context = getContext();
            if (g8aVar.R) {
                i4 = 2131232135;
            } else {
                i4 = 2131232134;
            }
            y04Var.setDrawable(context.getDrawable(i4));
            y04 y04Var2 = g8aVar.e0.x;
            if (g8aVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751153;
            }
            y04Var2.setContentDescription(ag6.M0(i5, null));
            g8aVar.B(true, false, false);
            g8aVar.s0.g1(0, 0);
            return true;
        }
        y04 y04Var3 = this.E;
        if (y04Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (y04Var3 != null && this.b0 && i == 1) {
            i3 = g8aVar.n;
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
        g8aVar.u(i3, pl.M(i6 - 2));
        g8aVar.e0.j(i, true);
        g8aVar.i0.K1 = true;
        g8aVar.v(null, true, true);
        x6a x6aVar = g8aVar.g0;
        if (x6aVar != null && (u7aVar = x6aVar.n) != null) {
            u7aVar.O1(null);
        }
        return true;
    }

    @Override
    public final void i(y04 y04Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        y04Var.setScaleX(0.0f);
        y04Var.setScaleY(0.0f);
    }
}
