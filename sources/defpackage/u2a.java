package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class u2a extends gz3 {
    public final int g0;
    public final y3a h0;

    public u2a(y3a y3aVar, Context context, kqb kqbVar, boolean z, boolean z2, int i, ep9 ep9Var, int i2, int i3) {
        super(context, kqbVar, z, z2, false, true, i, ep9Var, i2, false);
        this.h0 = y3aVar;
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
        m3a m3aVar;
        int i4;
        int i5;
        y3a y3aVar = this.h0;
        SparseIntArray sparseIntArray = y3aVar.y0;
        int i6 = 0;
        if (y3aVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            y3aVar.R = !y3aVar.R;
            y3aVar.e0.setVisibility(8);
            gz3 gz3Var = y3aVar.d0[y3aVar.R ? 1 : 0];
            y3aVar.e0 = gz3Var;
            gz3Var.setVisibility(0);
            dz3 dz3Var = y3aVar.e0.x;
            Context context = getContext();
            if (y3aVar.R) {
                i4 = 2131232135;
            } else {
                i4 = 2131232134;
            }
            dz3Var.setDrawable(context.getDrawable(i4));
            dz3 dz3Var2 = y3aVar.e0.x;
            if (y3aVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751153;
            }
            dz3Var2.setContentDescription(sc6.M0(i5, null));
            y3aVar.B(true, false, false);
            y3aVar.s0.g1(0, 0);
            return true;
        }
        dz3 dz3Var3 = this.E;
        if (dz3Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (dz3Var3 != null && this.b0 && i == 1) {
            i3 = y3aVar.n;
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
        y3aVar.u(i3, gl.M(i6 - 2));
        y3aVar.e0.j(i, true);
        y3aVar.i0.K1 = true;
        y3aVar.v(null, true, true);
        p2a p2aVar = y3aVar.g0;
        if (p2aVar != null && (m3aVar = p2aVar.n) != null) {
            m3aVar.L1(null);
        }
        return true;
    }

    @Override
    public final void i(dz3 dz3Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        dz3Var.setScaleX(0.0f);
        dz3Var.setScaleY(0.0f);
    }
}
