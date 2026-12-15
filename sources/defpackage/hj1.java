package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class hj1 implements ayb {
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
        return eyb.p3;
    }

    @Override
    public final Paint c(String str) {
        if (str.equals("paintDivider")) {
            return this.a.z0;
        }
        return eyb.U0(str);
    }

    @Override
    public final wha d() {
        return eyb.X;
    }

    @Override
    public final boolean e() {
        return hoa.C0;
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
            drawable2.setColorFilter(i(eyb.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(eyb.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            ayb aybVar = ij1Var.r0;
            if (aybVar != null) {
                return aybVar.getDrawable(str);
            }
            return eyb.P0(str);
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
        ayb aybVar = ij1Var.r0;
        if (aybVar != null) {
            return aybVar.i(i);
        }
        return eyb.v0(null, i, false);
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final ayb h() {
        return this;
    }

    @Override
    public final void j(int i, int i2) {
    }
}
