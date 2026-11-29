package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class c3a extends c04 {
    public final int g0;
    public final g4a h0;

    public c3a(g4a g4aVar, Context context, wqb wqbVar, boolean z, boolean z2, int i, op9 op9Var, int i2, int i3) {
        super(context, wqbVar, z, z2, false, true, i, op9Var, i2, false);
        this.h0 = g4aVar;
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
        u3a u3aVar;
        int i4;
        int i5;
        g4a g4aVar = this.h0;
        SparseIntArray sparseIntArray = g4aVar.y0;
        int i6 = 0;
        if (g4aVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            g4aVar.R = !g4aVar.R;
            g4aVar.e0.setVisibility(8);
            c04 c04Var = g4aVar.d0[g4aVar.R ? 1 : 0];
            g4aVar.e0 = c04Var;
            c04Var.setVisibility(0);
            zz3 zz3Var = g4aVar.e0.x;
            Context context = getContext();
            if (g4aVar.R) {
                i4 = 2131232133;
            } else {
                i4 = 2131232132;
            }
            zz3Var.setDrawable(context.getDrawable(i4));
            zz3 zz3Var2 = g4aVar.e0.x;
            if (g4aVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751129;
            }
            zz3Var2.setContentDescription(nd6.M0(i5, null));
            g4aVar.B(true, false, false);
            g4aVar.s0.g1(0, 0);
            return true;
        }
        zz3 zz3Var3 = this.E;
        if (zz3Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (zz3Var3 != null && this.b0 && i == 1) {
            i3 = g4aVar.n;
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
        g4aVar.u(i3, hm.L(i6 - 2));
        g4aVar.e0.j(i, true);
        g4aVar.i0.K1 = true;
        g4aVar.v(null, true, true);
        x2a x2aVar = g4aVar.g0;
        if (x2aVar != null && (u3aVar = x2aVar.n) != null) {
            u3aVar.K1(null);
        }
        return true;
    }

    @Override
    public final void i(zz3 zz3Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        zz3Var.setScaleX(0.0f);
        zz3Var.setScaleY(0.0f);
    }
}
