package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class i9a extends y14 {
    public final int g0;
    public final naa h0;

    public i9a(naa naaVar, Context context, ayb aybVar, boolean z, boolean z2, int i, uy9 uy9Var, int i2, int i3) {
        super(context, aybVar, z, z2, false, true, i, uy9Var, i2, false);
        this.h0 = naaVar;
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
        aaa aaaVar;
        int i4;
        int i5;
        naa naaVar = this.h0;
        SparseIntArray sparseIntArray = naaVar.y0;
        int i6 = 0;
        if (naaVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            naaVar.R = !naaVar.R;
            naaVar.e0.setVisibility(8);
            y14 y14Var = naaVar.d0[naaVar.R ? 1 : 0];
            naaVar.e0 = y14Var;
            y14Var.setVisibility(0);
            v14 v14Var = naaVar.e0.x;
            Context context = getContext();
            if (naaVar.R) {
                i4 = 2131232137;
            } else {
                i4 = 2131232136;
            }
            v14Var.setDrawable(context.getDrawable(i4));
            v14 v14Var2 = naaVar.e0.x;
            if (naaVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751155;
            }
            v14Var2.setContentDescription(ii6.M0(i5, null));
            naaVar.B(true, false, false);
            naaVar.s0.g1(0, 0);
            return true;
        }
        v14 v14Var3 = this.E;
        if (v14Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (v14Var3 != null && this.b0 && i == 1) {
            i3 = naaVar.n;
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
        naaVar.u(i3, bm.M(i6 - 2));
        naaVar.e0.j(i, true);
        naaVar.i0.K1 = true;
        naaVar.v(null, true, true);
        d9a d9aVar = naaVar.g0;
        if (d9aVar != null && (aaaVar = d9aVar.n) != null) {
            aaaVar.P1(null);
        }
        return true;
    }

    @Override
    public final void i(v14 v14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        v14Var.setScaleX(0.0f);
        v14Var.setScaleY(0.0f);
    }
}
