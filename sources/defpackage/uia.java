package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class uia extends a64 {
    public final int j0;
    public final xja k0;

    public uia(xja xjaVar, Context context, h8c h8cVar, boolean z, boolean z2, int i, aha ahaVar, int i2, int i3) {
        super(context, h8cVar, z, z2, false, true, i, ahaVar, i2, false);
        this.k0 = xjaVar;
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
        mja mjaVar;
        int i4;
        int i5;
        xja xjaVar = this.k0;
        SparseIntArray sparseIntArray = xjaVar.B0;
        int i6 = 0;
        if (xjaVar.B1) {
            return false;
        }
        int i7 = this.j0;
        if (i7 == 4 && i == 0) {
            xjaVar.U = !xjaVar.U;
            xjaVar.h0.setVisibility(8);
            a64 a64Var = xjaVar.g0[xjaVar.U ? 1 : 0];
            xjaVar.h0 = a64Var;
            a64Var.setVisibility(0);
            x54 x54Var = xjaVar.h0.x;
            Context context = getContext();
            if (xjaVar.U) {
                i4 = 2131232142;
            } else {
                i4 = 2131232141;
            }
            x54Var.setDrawable(context.getDrawable(i4));
            x54 x54Var2 = xjaVar.h0.x;
            if (xjaVar.U) {
                i5 = 2131754751;
            } else {
                i5 = 2131751119;
            }
            x54Var2.setContentDescription(xo6.M0(i5, null));
            xjaVar.A(true, false, false);
            xjaVar.v0.g1(0, 0);
            return true;
        }
        x54 x54Var3 = this.H;
        if (x54Var3 != null && this.e0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (x54Var3 != null && this.e0 && i == 1) {
            i3 = xjaVar.n;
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
        xjaVar.t(i3, cn.M(i6 - 2));
        xjaVar.h0.j(i, true);
        xjaVar.l0.N1 = true;
        xjaVar.u(null, true, true);
        pia piaVar = xjaVar.j0;
        if (piaVar != null && (mjaVar = piaVar.n) != null) {
            mjaVar.Q1(null);
        }
        return true;
    }

    @Override
    public final void i(x54 x54Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        x54Var.setScaleX(0.0f);
        x54Var.setScaleY(0.0f);
    }
}
