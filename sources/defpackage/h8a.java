package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class h8a extends k14 {
    public final int g0;
    public final m9a h0;

    public h8a(m9a m9aVar, Context context, iwb iwbVar, boolean z, boolean z2, int i, wx9 wx9Var, int i2, int i3) {
        super(context, iwbVar, z, z2, false, true, i, wx9Var, i2, false);
        this.h0 = m9aVar;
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
        a9a a9aVar;
        int i4;
        int i5;
        m9a m9aVar = this.h0;
        SparseIntArray sparseIntArray = m9aVar.y0;
        int i6 = 0;
        if (m9aVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            m9aVar.R = !m9aVar.R;
            m9aVar.e0.setVisibility(8);
            k14 k14Var = m9aVar.d0[m9aVar.R ? 1 : 0];
            m9aVar.e0 = k14Var;
            k14Var.setVisibility(0);
            h14 h14Var = m9aVar.e0.x;
            Context context = getContext();
            if (m9aVar.R) {
                i4 = 2131232137;
            } else {
                i4 = 2131232136;
            }
            h14Var.setDrawable(context.getDrawable(i4));
            h14 h14Var2 = m9aVar.e0.x;
            if (m9aVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751154;
            }
            h14Var2.setContentDescription(kh6.M0(i5, null));
            m9aVar.B(true, false, false);
            m9aVar.s0.g1(0, 0);
            return true;
        }
        h14 h14Var3 = this.E;
        if (h14Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (h14Var3 != null && this.b0 && i == 1) {
            i3 = m9aVar.n;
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
        m9aVar.u(i3, bm.M(i6 - 2));
        m9aVar.e0.j(i, true);
        m9aVar.i0.K1 = true;
        m9aVar.v(null, true, true);
        c8a c8aVar = m9aVar.g0;
        if (c8aVar != null && (a9aVar = c8aVar.n) != null) {
            a9aVar.P1(null);
        }
        return true;
    }

    @Override
    public final void i(h14 h14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        h14Var.setScaleX(0.0f);
        h14Var.setScaleY(0.0f);
    }
}
