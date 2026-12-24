package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class fba extends x14 {
    public final int g0;
    public final jca h0;

    public fba(jca jcaVar, Context context, k0c k0cVar, boolean z, boolean z2, int i, ay9 ay9Var, int i2, int i3) {
        super(context, k0cVar, z, z2, false, true, i, ay9Var, i2, false);
        this.h0 = jcaVar;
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
        xba xbaVar;
        int i4;
        int i5;
        jca jcaVar = this.h0;
        SparseIntArray sparseIntArray = jcaVar.y0;
        int i6 = 0;
        if (jcaVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            jcaVar.R = !jcaVar.R;
            jcaVar.e0.setVisibility(8);
            x14 x14Var = jcaVar.d0[jcaVar.R ? 1 : 0];
            jcaVar.e0 = x14Var;
            x14Var.setVisibility(0);
            u14 u14Var = jcaVar.e0.x;
            Context context = getContext();
            if (jcaVar.R) {
                i4 = 2131232141;
            } else {
                i4 = 2131232140;
            }
            u14Var.setDrawable(context.getDrawable(i4));
            u14 u14Var2 = jcaVar.e0.x;
            if (jcaVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751152;
            }
            u14Var2.setContentDescription(wi6.M0(i5, null));
            jcaVar.A(true, false, false);
            jcaVar.s0.g1(0, 0);
            return true;
        }
        u14 u14Var3 = this.E;
        if (u14Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (u14Var3 != null && this.b0 && i == 1) {
            i3 = jcaVar.n;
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
        jcaVar.t(i3, bm.M(i6 - 2));
        jcaVar.e0.j(i, true);
        jcaVar.i0.K1 = true;
        jcaVar.u(null, true, true);
        aba abaVar = jcaVar.g0;
        if (abaVar != null && (xbaVar = abaVar.n) != null) {
            xbaVar.Q1(null);
        }
        return true;
    }

    @Override
    public final void i(u14 u14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        u14Var.setScaleX(0.0f);
        u14Var.setScaleY(0.0f);
    }
}
