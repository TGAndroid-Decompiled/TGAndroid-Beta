package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class cj1 implements nvb {
    public final dj1 a;

    public cj1(dj1 dj1Var) {
        this.a = dj1Var;
    }

    @Override
    public final boolean b() {
        return this.a.K;
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        svb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return svb.v3;
    }

    @Override
    public final Paint e(String str) {
        if (str.equals("paintDivider")) {
            return this.a.z0;
        }
        return svb.U0(str);
    }

    @Override
    public final boolean f() {
        return fma.C0;
    }

    @Override
    public final int g(int i) {
        return j(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        dj1 dj1Var = this.a;
        Drawable drawable = dj1Var.y0;
        Drawable drawable2 = dj1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return dj1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return dj1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return dj1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return dj1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(j(svb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(j(svb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            nvb nvbVar = dj1Var.r0;
            if (nvbVar != null) {
                return nvbVar.getDrawable(str);
            }
            return svb.Q0(str);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int j(int i) {
        dj1 dj1Var = this.a;
        SparseIntArray sparseIntArray = dj1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        nvb nvbVar = dj1Var.r0;
        if (nvbVar != null) {
            return nvbVar.j(i);
        }
        return svb.x0(null, i, false);
    }

    @Override
    public final int l(int i) {
        return j(i);
    }

    @Override
    public final nvb i() {
        return this;
    }

    @Override
    public final void k(int i, int i2) {
    }
}
