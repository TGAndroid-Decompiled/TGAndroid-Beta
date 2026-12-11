package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class a8a extends i14 {
    public final int g0;
    public final e9a h0;

    public a8a(e9a e9aVar, Context context, ewb ewbVar, boolean z, boolean z2, int i, nx9 nx9Var, int i2, int i3) {
        super(context, ewbVar, z, z2, false, true, i, nx9Var, i2, false);
        this.h0 = e9aVar;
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
        s8a s8aVar;
        int i4;
        int i5;
        e9a e9aVar = this.h0;
        SparseIntArray sparseIntArray = e9aVar.y0;
        int i6 = 0;
        if (e9aVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            e9aVar.R = !e9aVar.R;
            e9aVar.e0.setVisibility(8);
            i14 i14Var = e9aVar.d0[e9aVar.R ? 1 : 0];
            e9aVar.e0 = i14Var;
            i14Var.setVisibility(0);
            f14 f14Var = e9aVar.e0.x;
            Context context = getContext();
            if (e9aVar.R) {
                i4 = 2131232137;
            } else {
                i4 = 2131232136;
            }
            f14Var.setDrawable(context.getDrawable(i4));
            f14 f14Var2 = e9aVar.e0.x;
            if (e9aVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751155;
            }
            f14Var2.setContentDescription(jh6.M0(i5, null));
            e9aVar.B(true, false, false);
            e9aVar.s0.g1(0, 0);
            return true;
        }
        f14 f14Var3 = this.E;
        if (f14Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (f14Var3 != null && this.b0 && i == 1) {
            i3 = e9aVar.n;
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
        e9aVar.u(i3, am.M(i6 - 2));
        e9aVar.e0.j(i, true);
        e9aVar.i0.K1 = true;
        e9aVar.v(null, true, true);
        v7a v7aVar = e9aVar.g0;
        if (v7aVar != null && (s8aVar = v7aVar.n) != null) {
            s8aVar.P1(null);
        }
        return true;
    }

    @Override
    public final void i(f14 f14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        f14Var.setScaleX(0.0f);
        f14Var.setScaleY(0.0f);
    }
}
