package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class h9a extends x14 {
    public final int g0;
    public final maa h0;

    public h9a(maa maaVar, Context context, yxb yxbVar, boolean z, boolean z2, int i, ty9 ty9Var, int i2, int i3) {
        super(context, yxbVar, z, z2, false, true, i, ty9Var, i2, false);
        this.h0 = maaVar;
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
        z9a z9aVar;
        int i4;
        int i5;
        maa maaVar = this.h0;
        SparseIntArray sparseIntArray = maaVar.y0;
        int i6 = 0;
        if (maaVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            maaVar.R = !maaVar.R;
            maaVar.e0.setVisibility(8);
            x14 x14Var = maaVar.d0[maaVar.R ? 1 : 0];
            maaVar.e0 = x14Var;
            x14Var.setVisibility(0);
            u14 u14Var = maaVar.e0.x;
            Context context = getContext();
            if (maaVar.R) {
                i4 = 2131232137;
            } else {
                i4 = 2131232136;
            }
            u14Var.setDrawable(context.getDrawable(i4));
            u14 u14Var2 = maaVar.e0.x;
            if (maaVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751155;
            }
            u14Var2.setContentDescription(hi6.M0(i5, null));
            maaVar.B(true, false, false);
            maaVar.s0.g1(0, 0);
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
            i3 = maaVar.n;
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
        maaVar.u(i3, bm.M(i6 - 2));
        maaVar.e0.j(i, true);
        maaVar.i0.K1 = true;
        maaVar.v(null, true, true);
        c9a c9aVar = maaVar.g0;
        if (c9aVar != null && (z9aVar = c9aVar.n) != null) {
            z9aVar.P1(null);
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
