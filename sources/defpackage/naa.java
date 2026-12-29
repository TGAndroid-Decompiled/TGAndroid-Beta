package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class naa extends r24 {
    public final int j0;
    public final qba k0;

    public naa(qba qbaVar, Context context, ule uleVar, boolean z, boolean z2, int i, t8a t8aVar, int i2, int i3) {
        super(context, uleVar, z, z2, false, true, i, t8aVar, i2, false);
        this.k0 = qbaVar;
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
        fba fbaVar;
        int i4;
        int i5;
        qba qbaVar = this.k0;
        SparseIntArray sparseIntArray = qbaVar.B0;
        int i6 = 0;
        if (qbaVar.B1) {
            return false;
        }
        int i7 = this.j0;
        if (i7 == 4 && i == 0) {
            qbaVar.U = !qbaVar.U;
            qbaVar.h0.setVisibility(8);
            r24 r24Var = qbaVar.g0[qbaVar.U ? 1 : 0];
            qbaVar.h0 = r24Var;
            r24Var.setVisibility(0);
            o24 o24Var = qbaVar.h0.x;
            Context context = getContext();
            if (qbaVar.U) {
                i4 = 2131232142;
            } else {
                i4 = 2131232141;
            }
            o24Var.setDrawable(context.getDrawable(i4));
            o24 o24Var2 = qbaVar.h0.x;
            if (qbaVar.U) {
                i5 = 2131754751;
            } else {
                i5 = 2131751119;
            }
            o24Var2.setContentDescription(fj6.M0(i5, null));
            qbaVar.A(true, false, false);
            qbaVar.v0.g1(0, 0);
            return true;
        }
        o24 o24Var3 = this.H;
        if (o24Var3 != null && this.e0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (o24Var3 != null && this.e0 && i == 1) {
            i3 = qbaVar.n;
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
        qbaVar.t(i3, nm.M(i6 - 2));
        qbaVar.h0.j(i, true);
        qbaVar.l0.N1 = true;
        qbaVar.u(null, true, true);
        iaa iaaVar = qbaVar.j0;
        if (iaaVar != null && (fbaVar = iaaVar.n) != null) {
            fbaVar.R1(null);
        }
        return true;
    }

    @Override
    public final void i(o24 o24Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        o24Var.setScaleX(0.0f);
        o24Var.setScaleY(0.0f);
    }
}
