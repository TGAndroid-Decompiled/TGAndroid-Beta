package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class t5a extends a14 {
    public final int g0;
    public final x6a h0;

    public t5a(x6a x6aVar, Context context, rtb rtbVar, boolean z, boolean z2, int i, zo9 zo9Var, int i2, int i3) {
        super(context, rtbVar, z, z2, false, true, i, zo9Var, i2, false);
        this.h0 = x6aVar;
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
        l6a l6aVar;
        int i4;
        int i5;
        x6a x6aVar = this.h0;
        SparseIntArray sparseIntArray = x6aVar.y0;
        int i6 = 0;
        if (x6aVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            x6aVar.R = !x6aVar.R;
            x6aVar.e0.setVisibility(8);
            a14 a14Var = x6aVar.d0[x6aVar.R ? 1 : 0];
            x6aVar.e0 = a14Var;
            a14Var.setVisibility(0);
            x04 x04Var = x6aVar.e0.x;
            Context context = getContext();
            if (x6aVar.R) {
                i4 = 2131232135;
            } else {
                i4 = 2131232134;
            }
            x04Var.setDrawable(context.getDrawable(i4));
            x04 x04Var2 = x6aVar.e0.x;
            if (x6aVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751153;
            }
            x04Var2.setContentDescription(of6.M0(i5, null));
            x6aVar.B(true, false, false);
            x6aVar.s0.g1(0, 0);
            return true;
        }
        x04 x04Var3 = this.E;
        if (x04Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (x04Var3 != null && this.b0 && i == 1) {
            i3 = x6aVar.n;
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
        x6aVar.u(i3, ol.M(i6 - 2));
        x6aVar.e0.j(i, true);
        x6aVar.i0.K1 = true;
        x6aVar.v(null, true, true);
        o5a o5aVar = x6aVar.g0;
        if (o5aVar != null && (l6aVar = o5aVar.n) != null) {
            l6aVar.P1(null);
        }
        return true;
    }

    @Override
    public final void i(x04 x04Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        x04Var.setScaleX(0.0f);
        x04Var.setScaleY(0.0f);
    }
}
