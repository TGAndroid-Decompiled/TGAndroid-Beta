package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class n7a extends f14 {
    public final int g0;
    public final r8a h0;

    public n7a(r8a r8aVar, Context context, nvb nvbVar, boolean z, boolean z2, int i, b4a b4aVar, int i2, int i3) {
        super(context, nvbVar, z, z2, false, true, i, b4aVar, i2, false);
        this.h0 = r8aVar;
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
        f8a f8aVar;
        int i4;
        int i5;
        r8a r8aVar = this.h0;
        SparseIntArray sparseIntArray = r8aVar.y0;
        int i6 = 0;
        if (r8aVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            r8aVar.R = !r8aVar.R;
            r8aVar.e0.setVisibility(8);
            f14 f14Var = r8aVar.d0[r8aVar.R ? 1 : 0];
            r8aVar.e0 = f14Var;
            f14Var.setVisibility(0);
            c14 c14Var = r8aVar.e0.x;
            Context context = getContext();
            if (r8aVar.R) {
                i4 = 2131232135;
            } else {
                i4 = 2131232134;
            }
            c14Var.setDrawable(context.getDrawable(i4));
            c14 c14Var2 = r8aVar.e0.x;
            if (r8aVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751154;
            }
            c14Var2.setContentDescription(fg6.M0(i5, null));
            r8aVar.B(true, false, false);
            r8aVar.s0.g1(0, 0);
            return true;
        }
        c14 c14Var3 = this.E;
        if (c14Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (c14Var3 != null && this.b0 && i == 1) {
            i3 = r8aVar.n;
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
        r8aVar.u(i3, ul.M(i6 - 2));
        r8aVar.e0.j(i, true);
        r8aVar.i0.K1 = true;
        r8aVar.v(null, true, true);
        i7a i7aVar = r8aVar.g0;
        if (i7aVar != null && (f8aVar = i7aVar.n) != null) {
            f8aVar.P1(null);
        }
        return true;
    }

    @Override
    public final void i(c14 c14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        c14Var.setScaleX(0.0f);
        c14Var.setScaleY(0.0f);
    }
}
