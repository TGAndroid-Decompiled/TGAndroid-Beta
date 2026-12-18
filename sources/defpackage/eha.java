package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
public final class eha extends t44 {
    public final int j0;
    public final iia k0;

    public eha(iia iiaVar, Context context, f6c f6cVar, boolean z, boolean z2, int i, ay9 ay9Var, int i2, int i3) {
        super(context, f6cVar, z, z2, false, true, i, ay9Var, i2, false);
        this.k0 = iiaVar;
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
        xha xhaVar;
        int i4;
        int i5;
        iia iiaVar = this.k0;
        SparseIntArray sparseIntArray = iiaVar.B0;
        int i6 = 0;
        if (iiaVar.B1) {
            return false;
        }
        int i7 = this.j0;
        if (i7 == 4 && i == 0) {
            iiaVar.U = !iiaVar.U;
            iiaVar.h0.setVisibility(8);
            t44 t44Var = iiaVar.g0[iiaVar.U ? 1 : 0];
            iiaVar.h0 = t44Var;
            t44Var.setVisibility(0);
            q44 q44Var = iiaVar.h0.x;
            Context context = getContext();
            if (iiaVar.U) {
                i4 = 2131232141;
            } else {
                i4 = 2131232140;
            }
            q44Var.setDrawable(context.getDrawable(i4));
            q44 q44Var2 = iiaVar.h0.x;
            if (iiaVar.U) {
                i5 = 2131754751;
            } else {
                i5 = 2131751155;
            }
            q44Var2.setContentDescription(on6.M0(i5, null));
            iiaVar.A(true, false, false);
            iiaVar.v0.g1(0, 0);
            return true;
        }
        q44 q44Var3 = this.H;
        if (q44Var3 != null && this.e0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i8 = i2 + 1;
        if (q44Var3 != null && this.e0 && i == 1) {
            i3 = iiaVar.n;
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
        iiaVar.t(i3, cm.M(i6 - 2));
        iiaVar.h0.j(i, true);
        iiaVar.l0.N1 = true;
        iiaVar.u(null, true, true);
        zga zgaVar = iiaVar.j0;
        if (zgaVar != null && (xhaVar = zgaVar.n) != null) {
            xhaVar.P1(null);
        }
        return true;
    }

    @Override
    public final void i(q44 q44Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            return;
        }
        q44Var.setScaleX(0.0f);
        q44Var.setScaleY(0.0f);
    }
}
