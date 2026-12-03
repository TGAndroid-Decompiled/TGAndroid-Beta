package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class u5a extends b14 {
    public final int g0;
    public final y6a h0;

    public u5a(y6a y6aVar, Context context, stb stbVar, boolean z, boolean z2, int i, zo9 zo9Var, int i2, int i3) {
        super(context, stbVar, z, z2, false, true, i, zo9Var, i2, false);
        this.h0 = y6aVar;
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
        m6a m6aVar;
        int i4;
        int i5;
        y6a y6aVar = this.h0;
        SparseIntArray sparseIntArray = y6aVar.y0;
        int i6 = 0;
        if (y6aVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            y6aVar.R = !y6aVar.R;
            y6aVar.e0.setVisibility(8);
            b14 b14Var = y6aVar.d0[y6aVar.R ? 1 : 0];
            y6aVar.e0 = b14Var;
            b14Var.setVisibility(0);
            y04 y04Var = y6aVar.e0.x;
            Context context = getContext();
            if (y6aVar.R) {
                i4 = 2131232135;
            } else {
                i4 = 2131232134;
            }
            y04Var.setDrawable(context.getDrawable(i4));
            y04 y04Var2 = y6aVar.e0.x;
            if (y6aVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751153;
            }
            y04Var2.setContentDescription(qf6.M0(i5, null));
            y6aVar.B(true, false, false);
            y6aVar.s0.g1(0, 0);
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
            i3 = y6aVar.n;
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
        y6aVar.u(i3, pl.M(i6 - 2));
        y6aVar.e0.j(i, true);
        y6aVar.i0.K1 = true;
        y6aVar.v(null, true, true);
        p5a p5aVar = y6aVar.g0;
        if (p5aVar != null && (m6aVar = p5aVar.n) != null) {
            m6aVar.P1(null);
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
