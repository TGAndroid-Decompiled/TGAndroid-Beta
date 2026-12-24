package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class ej1 implements k0c {
    public final fj1 a;

    public ej1(fj1 fj1Var) {
        this.a = fj1Var;
    }

    @Override
    public final boolean a() {
        return this.a.K;
    }

    @Override
    public final ColorFilter b() {
        return p0c.p3;
    }

    @Override
    public final Paint c(String str) {
        if (str.equals("paintDivider")) {
            return this.a.z0;
        }
        return p0c.V0(str);
    }

    @Override
    public final uja d() {
        return p0c.X;
    }

    @Override
    public final boolean e() {
        return hqa.B0;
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
        fj1 fj1Var = this.a;
        Drawable drawable = fj1Var.y0;
        Drawable drawable2 = fj1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return fj1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return fj1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return fj1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return fj1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(p0c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(p0c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            k0c k0cVar = fj1Var.r0;
            if (k0cVar != null) {
                return k0cVar.getDrawable(str);
            }
            return p0c.Q0(str);
        }
    }

    @Override
    public final int h(int i) {
        fj1 fj1Var = this.a;
        SparseIntArray sparseIntArray = fj1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        k0c k0cVar = fj1Var.r0;
        if (k0cVar != null) {
            return k0cVar.h(i);
        }
        return p0c.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
