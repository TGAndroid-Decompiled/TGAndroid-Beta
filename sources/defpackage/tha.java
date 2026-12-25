package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class tha extends y54 {
    public final int j0;
    public final xia k0;

    public tha(xia xiaVar, Context context, z6c z6cVar, boolean z, boolean z2, int i, qy9 qy9Var, int i2, int i3) {
        super(context, z6cVar, z, z2, false, true, i, qy9Var, i2, false);
        this.k0 = xiaVar;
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
        mia miaVar;
        int i4;
        int i5;
        xia xiaVar = this.k0;
        SparseIntArray sparseIntArray = xiaVar.B0;
        int i6 = 0;
        if (xiaVar.B1) {
            return false;
        }
        int i7 = this.j0;
        if (i7 == 4 && i == 0) {
            xiaVar.U = !xiaVar.U;
            xiaVar.h0.setVisibility(8);
            y54 y54Var = xiaVar.g0[xiaVar.U ? 1 : 0];
            xiaVar.h0 = y54Var;
            y54Var.setVisibility(0);
            v54 v54Var = xiaVar.h0.x;
            Context context = getContext();
            if (xiaVar.U) {
                i4 = 2131232142;
            } else {
                i4 = 2131232141;
            }
            v54Var.setDrawable(context.getDrawable(i4));
            v54 v54Var2 = xiaVar.h0.x;
            if (xiaVar.U) {
                i5 = 2131754751;
            } else {
                i5 = 2131751119;
            }
            v54Var2.setContentDescription(uo6.M0(i5, null));
            xiaVar.A(true, false, false);
            xiaVar.v0.g1(0, 0);
            return true;
        }
        v54 v54Var3 = this.H;
        if (v54Var3 != null && this.e0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (v54Var3 != null && this.e0 && i == 1) {
            i3 = xiaVar.n;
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
        xiaVar.t(i3, cn.M(i6 - 2));
        xiaVar.h0.j(i, true);
        xiaVar.l0.N1 = true;
        xiaVar.u(null, true, true);
        oha ohaVar = xiaVar.j0;
        if (ohaVar != null && (miaVar = ohaVar.n) != null) {
            miaVar.R1(null);
        }
        return true;
    }

    @Override
    public final void i(v54 v54Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        v54Var.setScaleX(0.0f);
        v54Var.setScaleY(0.0f);
    }
}
