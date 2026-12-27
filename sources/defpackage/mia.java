package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class mia extends u54 {
    public final int j0;
    public final pja k0;

    public mia(pja pjaVar, Context context, krd krdVar, boolean z, boolean z2, int i, wy9 wy9Var, int i2, int i3) {
        super(context, krdVar, z, z2, false, true, i, wy9Var, i2, false);
        this.k0 = pjaVar;
        this.j0 = i3;
    }

    @Override
    public final ColorFilter getEmojiColorFilter() {
        return this.k0.o1;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int i3;
        eja ejaVar;
        int i4;
        int i5;
        pja pjaVar = this.k0;
        SparseIntArray sparseIntArray = pjaVar.B0;
        int i6 = 0;
        if (pjaVar.B1) {
            return false;
        }
        int i7 = this.j0;
        if (i7 == 4 && i == 0) {
            pjaVar.U = !pjaVar.U;
            pjaVar.h0.setVisibility(8);
            u54 u54Var = pjaVar.g0[pjaVar.U ? 1 : 0];
            pjaVar.h0 = u54Var;
            u54Var.setVisibility(0);
            r54 r54Var = pjaVar.h0.x;
            Context context = getContext();
            if (pjaVar.U) {
                i4 = 2131232142;
            } else {
                i4 = 2131232141;
            }
            r54Var.setDrawable(context.getDrawable(i4));
            r54 r54Var2 = pjaVar.h0.x;
            if (pjaVar.U) {
                i5 = 2131754751;
            } else {
                i5 = 2131751119;
            }
            r54Var2.setContentDescription(qo6.M0(i5, null));
            pjaVar.A(true, false, false);
            pjaVar.v0.g1(0, 0);
            return true;
        }
        r54 r54Var3 = this.H;
        if (r54Var3 != null && this.e0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (r54Var3 != null && this.e0 && i == 1) {
            i3 = pjaVar.n;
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
        pjaVar.t(i3, an.M(i6 - 2));
        pjaVar.h0.j(i, true);
        pjaVar.l0.N1 = true;
        pjaVar.u(null, true, true);
        hia hiaVar = pjaVar.j0;
        if (hiaVar != null && (ejaVar = hiaVar.n) != null) {
            ejaVar.R1(null);
        }
        return true;
    }

    @Override
    public final void i(r54 r54Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        r54Var.setScaleX(0.0f);
        r54Var.setScaleY(0.0f);
    }
}
