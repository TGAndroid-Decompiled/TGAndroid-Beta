package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class ji1 implements ysb {
    public final ki1 a;

    public ji1(ki1 ki1Var) {
        this.a = ki1Var;
    }

    @Override
    public final boolean b() {
        return this.a.K;
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        ctb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return ctb.v3;
    }

    @Override
    public final Paint e(String str) {
        if (str.equals("paintDivider")) {
            return this.a.z0;
        }
        return ctb.T0(str);
    }

    @Override
    public final boolean f() {
        return vja.D0;
    }

    @Override
    public final int g(int i) {
        return i(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        ki1 ki1Var = this.a;
        Drawable drawable = ki1Var.y0;
        Drawable drawable2 = ki1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return ki1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return ki1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return ki1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return ki1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(i(ctb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(ctb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            ysb ysbVar = ki1Var.r0;
            if (ysbVar != null) {
                return ysbVar.getDrawable(str);
            }
            return ctb.P0(str);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int i(int i) {
        ki1 ki1Var = this.a;
        SparseIntArray sparseIntArray = ki1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        ysb ysbVar = ki1Var.r0;
        if (ysbVar != null) {
            return ysbVar.i(i);
        }
        return ctb.w0(null, i, false);
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final void j(int i, int i2) {
    }
}
