package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class vi1 implements wqb {
    public final wi1 a;

    public vi1(wi1 wi1Var) {
        this.a = wi1Var;
    }

    @Override
    public final boolean a() {
        return this.a.K;
    }

    @Override
    public final void b(float f, float f2, int i, int i2) {
        brb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter c() {
        return brb.v3;
    }

    @Override
    public final Paint d(String str) {
        if (str.equals("paintDivider")) {
            return this.a.z0;
        }
        return brb.T0(str);
    }

    @Override
    public final boolean e() {
        return rha.D0;
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        wi1 wi1Var = this.a;
        Drawable drawable = wi1Var.y0;
        Drawable drawable2 = wi1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return wi1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return wi1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return wi1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return wi1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(brb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(brb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            wqb wqbVar = wi1Var.r0;
            if (wqbVar != null) {
                return wqbVar.getDrawable(str);
            }
            return brb.P0(str);
        }
    }

    @Override
    public final int h(int i) {
        wi1 wi1Var = this.a;
        SparseIntArray sparseIntArray = wi1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        wqb wqbVar = wi1Var.r0;
        if (wqbVar != null) {
            return wqbVar.h(i);
        }
        return brb.w0(null, i, false);
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
