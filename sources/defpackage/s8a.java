package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class s8a extends q24 {
    public final int j0;
    public final v9a k0;

    public s8a(v9a v9aVar, Context context, wie wieVar, boolean z, boolean z2, int i, or9 or9Var, int i2, int i3) {
        super(context, wieVar, z, z2, false, true, i, or9Var, i2, false);
        this.k0 = v9aVar;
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
        k9a k9aVar;
        int i4;
        int i5;
        v9a v9aVar = this.k0;
        SparseIntArray sparseIntArray = v9aVar.B0;
        int i6 = 0;
        if (v9aVar.B1) {
            return false;
        }
        int i7 = this.j0;
        if (i7 == 4 && i == 0) {
            v9aVar.U = !v9aVar.U;
            v9aVar.h0.setVisibility(8);
            q24 q24Var = v9aVar.g0[v9aVar.U ? 1 : 0];
            v9aVar.h0 = q24Var;
            q24Var.setVisibility(0);
            n24 n24Var = v9aVar.h0.x;
            Context context = getContext();
            if (v9aVar.U) {
                i4 = 2131232142;
            } else {
                i4 = 2131232141;
            }
            n24Var.setDrawable(context.getDrawable(i4));
            n24 n24Var2 = v9aVar.h0.x;
            if (v9aVar.U) {
                i5 = 2131754751;
            } else {
                i5 = 2131751119;
            }
            n24Var2.setContentDescription(ki6.M0(i5, null));
            v9aVar.A(true, false, false);
            v9aVar.v0.g1(0, 0);
            return true;
        }
        n24 n24Var3 = this.H;
        if (n24Var3 != null && this.e0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (n24Var3 != null && this.e0 && i == 1) {
            i3 = v9aVar.n;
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
        v9aVar.t(i3, nm.M(i6 - 2));
        v9aVar.h0.j(i, true);
        v9aVar.l0.N1 = true;
        v9aVar.u(null, true, true);
        n8a n8aVar = v9aVar.j0;
        if (n8aVar != null && (k9aVar = n8aVar.n) != null) {
            k9aVar.R1(null);
        }
        return true;
    }

    @Override
    public final void i(n24 n24Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        n24Var.setScaleX(0.0f);
        n24Var.setScaleY(0.0f);
    }
}
