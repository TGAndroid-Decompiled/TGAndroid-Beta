package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class m4a extends x04 {
    public final int j0;
    public final q5a k0;

    public m4a(q5a q5aVar, Context context, wue wueVar, boolean z, boolean z2, int i, s2a s2aVar, int i2, int i3) {
        super(context, wueVar, z, z2, false, true, i, s2aVar, i2, false);
        this.k0 = q5aVar;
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
        f5a f5aVar;
        int i4;
        int i5;
        q5a q5aVar = this.k0;
        SparseIntArray sparseIntArray = q5aVar.B0;
        int i6 = 0;
        if (q5aVar.B1) {
            return false;
        }
        int i7 = this.j0;
        if (i7 == 4 && i == 0) {
            q5aVar.U = !q5aVar.U;
            q5aVar.h0.setVisibility(8);
            x04 x04Var = q5aVar.g0[q5aVar.U ? 1 : 0];
            q5aVar.h0 = x04Var;
            x04Var.setVisibility(0);
            u04 u04Var = q5aVar.h0.x;
            Context context = getContext();
            if (q5aVar.U) {
                i4 = 2131232142;
            } else {
                i4 = 2131232141;
            }
            u04Var.setDrawable(context.getDrawable(i4));
            u04 u04Var2 = q5aVar.h0.x;
            if (q5aVar.U) {
                i5 = 2131754751;
            } else {
                i5 = 2131751119;
            }
            u04Var2.setContentDescription(rf6.M0(i5, null));
            q5aVar.A(true, false, false);
            q5aVar.v0.g1(0, 0);
            return true;
        }
        u04 u04Var3 = this.H;
        if (u04Var3 != null && this.e0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (u04Var3 != null && this.e0 && i == 1) {
            i3 = q5aVar.n;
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
        q5aVar.t(i3, pm.M(i6 - 2));
        q5aVar.h0.j(i, true);
        q5aVar.l0.N1 = true;
        q5aVar.u(null, true, true);
        h4a h4aVar = q5aVar.j0;
        if (h4aVar != null && (f5aVar = h4aVar.n) != null) {
            f5aVar.R1(null);
        }
        return true;
    }

    @Override
    public final void i(u04 u04Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        u04Var.setScaleX(0.0f);
        u04Var.setScaleY(0.0f);
    }
}
