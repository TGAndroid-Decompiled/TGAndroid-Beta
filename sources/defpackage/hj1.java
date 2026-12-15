package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class hj1 implements cyb {
    public final ij1 a;

    public hj1(ij1 ij1Var) {
        this.a = ij1Var;
    }

    @Override
    public final boolean a() {
        return this.a.K;
    }

    @Override
    public final ColorFilter b() {
        return gyb.p3;
    }

    @Override
    public final Paint c(String str) {
        if (str.equals("paintDivider")) {
            return this.a.z0;
        }
        return gyb.U0(str);
    }

    @Override
    public final yha d() {
        return gyb.X;
    }

    @Override
    public final boolean e() {
        return joa.C0;
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        ij1 ij1Var = this.a;
        Drawable drawable = ij1Var.y0;
        Drawable drawable2 = ij1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return ij1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return ij1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return ij1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return ij1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(i(gyb.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(gyb.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            cyb cybVar = ij1Var.r0;
            if (cybVar != null) {
                return cybVar.getDrawable(str);
            }
            return gyb.P0(str);
        }
    }

    @Override
    public final int i(int i) {
        ij1 ij1Var = this.a;
        SparseIntArray sparseIntArray = ij1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        cyb cybVar = ij1Var.r0;
        if (cybVar != null) {
            return cybVar.i(i);
        }
        return gyb.v0(null, i, false);
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final cyb h() {
        return this;
    }

    @Override
    public final void j(int i, int i2) {
    }
}
