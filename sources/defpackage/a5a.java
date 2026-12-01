package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class a5a extends f04 {
    public final int g0;
    public final e6a h0;

    public a5a(e6a e6aVar, Context context, vsb vsbVar, boolean z, boolean z2, int i, fq9 fq9Var, int i2, int i3) {
        super(context, vsbVar, z, z2, false, true, i, fq9Var, i2, false);
        this.h0 = e6aVar;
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
        s5a s5aVar;
        int i4;
        int i5;
        e6a e6aVar = this.h0;
        SparseIntArray sparseIntArray = e6aVar.y0;
        int i6 = 0;
        if (e6aVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            e6aVar.R = !e6aVar.R;
            e6aVar.e0.setVisibility(8);
            f04 f04Var = e6aVar.d0[e6aVar.R ? 1 : 0];
            e6aVar.e0 = f04Var;
            f04Var.setVisibility(0);
            c04 c04Var = e6aVar.e0.x;
            Context context = getContext();
            if (e6aVar.R) {
                i4 = 2131232135;
            } else {
                i4 = 2131232134;
            }
            c04Var.setDrawable(context.getDrawable(i4));
            c04 c04Var2 = e6aVar.e0.x;
            if (e6aVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751153;
            }
            c04Var2.setContentDescription(ue6.M0(i5, null));
            e6aVar.B(true, false, false);
            e6aVar.s0.g1(0, 0);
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
            i3 = e6aVar.n;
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
        e6aVar.u(i3, gl.M(i6 - 2));
        e6aVar.e0.j(i, true);
        e6aVar.i0.K1 = true;
        e6aVar.v(null, true, true);
        v4a v4aVar = e6aVar.g0;
        if (v4aVar != null && (s5aVar = v4aVar.n) != null) {
            s5aVar.O1(null);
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
