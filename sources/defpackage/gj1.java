package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class gj1 implements iwb {
    public final hj1 a;

    public gj1(hj1 hj1Var) {
        this.a = hj1Var;
    }

    @Override
    public final boolean b() {
        return this.a.K;
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        nwb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return nwb.v3;
    }

    @Override
    public final Paint e(String str) {
        if (str.equals("paintDivider")) {
            return this.a.z0;
        }
        return nwb.U0(str);
    }

    @Override
    public final boolean f() {
        return bna.C0;
    }

    @Override
    public final int g(int i) {
        return j(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        hj1 hj1Var = this.a;
        Drawable drawable = hj1Var.y0;
        Drawable drawable2 = hj1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return hj1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return hj1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return hj1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return hj1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(j(nwb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(j(nwb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            iwb iwbVar = hj1Var.r0;
            if (iwbVar != null) {
                return iwbVar.getDrawable(str);
            }
            return nwb.Q0(str);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int j(int i) {
        hj1 hj1Var = this.a;
        SparseIntArray sparseIntArray = hj1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        iwb iwbVar = hj1Var.r0;
        if (iwbVar != null) {
            return iwbVar.j(i);
        }
        return nwb.x0(null, i, false);
    }

    @Override
    public final int l(int i) {
        return j(i);
    }

    @Override
    public final iwb i() {
        return this;
    }

    @Override
    public final void k(int i, int i2) {
    }
}
