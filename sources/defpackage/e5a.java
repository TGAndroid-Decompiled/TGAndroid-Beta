package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class e5a extends f04 {
    public final int g0;
    public final i6a h0;

    public e5a(i6a i6aVar, Context context, atb atbVar, boolean z, boolean z2, int i, ko9 ko9Var, int i2, int i3) {
        super(context, atbVar, z, z2, false, true, i, ko9Var, i2, false);
        this.h0 = i6aVar;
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
        w5a w5aVar;
        int i4;
        int i5;
        i6a i6aVar = this.h0;
        SparseIntArray sparseIntArray = i6aVar.y0;
        int i6 = 0;
        if (i6aVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            i6aVar.R = !i6aVar.R;
            i6aVar.e0.setVisibility(8);
            f04 f04Var = i6aVar.d0[i6aVar.R ? 1 : 0];
            i6aVar.e0 = f04Var;
            f04Var.setVisibility(0);
            c04 c04Var = i6aVar.e0.x;
            Context context = getContext();
            if (i6aVar.R) {
                i4 = 2131232135;
            } else {
                i4 = 2131232134;
            }
            c04Var.setDrawable(context.getDrawable(i4));
            c04 c04Var2 = i6aVar.e0.x;
            if (i6aVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751153;
            }
            c04Var2.setContentDescription(ue6.M0(i5, null));
            i6aVar.B(true, false, false);
            i6aVar.s0.g1(0, 0);
            return true;
        }
        c04 c04Var3 = this.E;
        if (c04Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (c04Var3 != null && this.b0 && i == 1) {
            i3 = i6aVar.n;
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
        i6aVar.u(i3, gl.M(i6 - 2));
        i6aVar.e0.j(i, true);
        i6aVar.i0.K1 = true;
        i6aVar.v(null, true, true);
        z4a z4aVar = i6aVar.g0;
        if (z4aVar != null && (w5aVar = z4aVar.n) != null) {
            w5aVar.O1(null);
        }
        return true;
    }

    @Override
    public final void i(c04 c04Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        c04Var.setScaleX(0.0f);
        c04Var.setScaleY(0.0f);
    }
}
