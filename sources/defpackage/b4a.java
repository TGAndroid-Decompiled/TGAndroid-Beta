package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class b4a extends jz3 {
    public final int g0;
    public final f5a h0;

    public b4a(f5a f5aVar, Context context, trb trbVar, boolean z, boolean z2, int i, fp9 fp9Var, int i2, int i3) {
        super(context, trbVar, z, z2, false, true, i, fp9Var, i2, false);
        this.h0 = f5aVar;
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
        t4a t4aVar;
        int i4;
        int i5;
        f5a f5aVar = this.h0;
        SparseIntArray sparseIntArray = f5aVar.y0;
        int i6 = 0;
        if (f5aVar.y1) {
            return false;
        }
        int i7 = this.g0;
        if (i7 == 4 && i == 0) {
            f5aVar.R = !f5aVar.R;
            f5aVar.e0.setVisibility(8);
            jz3 jz3Var = f5aVar.d0[f5aVar.R ? 1 : 0];
            f5aVar.e0 = jz3Var;
            jz3Var.setVisibility(0);
            gz3 gz3Var = f5aVar.e0.x;
            Context context = getContext();
            if (f5aVar.R) {
                i4 = 2131232135;
            } else {
                i4 = 2131232134;
            }
            gz3Var.setDrawable(context.getDrawable(i4));
            gz3 gz3Var2 = f5aVar.e0.x;
            if (f5aVar.R) {
                i5 = 2131754751;
            } else {
                i5 = 2131751153;
            }
            gz3Var2.setContentDescription(xd6.M0(i5, null));
            f5aVar.B(true, false, false);
            f5aVar.s0.g1(0, 0);
            return true;
        }
        gz3 gz3Var3 = this.E;
        if (gz3Var3 != null && this.b0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (gz3Var3 != null && this.b0 && i == 1) {
            i3 = f5aVar.n;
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
        f5aVar.u(i3, hl.M(i6 - 2));
        f5aVar.e0.j(i, true);
        f5aVar.i0.K1 = true;
        f5aVar.v(null, true, true);
        w3a w3aVar = f5aVar.g0;
        if (w3aVar != null && (t4aVar = w3aVar.n) != null) {
            t4aVar.L1(null);
        }
        return true;
    }

    @Override
    public final void i(gz3 gz3Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        gz3Var.setScaleX(0.0f);
        gz3Var.setScaleY(0.0f);
    }
}
