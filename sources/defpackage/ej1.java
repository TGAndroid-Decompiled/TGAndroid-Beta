package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class ej1 implements ewb {
    public final fj1 a;

    public ej1(fj1 fj1Var) {
        this.a = fj1Var;
    }

    @Override
    public final boolean b() {
        return this.a.K;
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        jwb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return jwb.v3;
    }

    @Override
    public final Paint e(String str) {
        if (str.equals("paintDivider")) {
            return this.a.z0;
        }
        return jwb.U0(str);
    }

    @Override
    public final boolean f() {
        return uma.C0;
    }

    @Override
    public final int g(int i) {
        return j(i);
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
            drawable2.setColorFilter(j(jwb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(j(jwb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            ewb ewbVar = fj1Var.r0;
            if (ewbVar != null) {
                return ewbVar.getDrawable(str);
            }
            return jwb.Q0(str);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int j(int i) {
        fj1 fj1Var = this.a;
        SparseIntArray sparseIntArray = fj1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        ewb ewbVar = fj1Var.r0;
        if (ewbVar != null) {
            return ewbVar.j(i);
        }
        return jwb.x0(null, i, false);
    }

    @Override
    public final int l(int i) {
        return j(i);
    }

    @Override
    public final ewb i() {
        return this;
    }

    @Override
    public final void k(int i, int i2) {
    }
}
