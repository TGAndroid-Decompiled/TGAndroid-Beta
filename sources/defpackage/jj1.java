package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class jj1 implements ule {
    public final kj1 a;

    public jj1(kj1 kj1Var) {
        this.a = kj1Var;
    }

    @Override
    public final boolean a() {
        return this.a.N;
    }

    @Override
    public final ColorFilter b() {
        return yle.p3;
    }

    @Override
    public final Paint c(String str) {
        if (str.equals("paintDivider")) {
            return this.a.C0;
        }
        return yle.W0(str);
    }

    @Override
    public final via d() {
        return yle.X;
    }

    @Override
    public final boolean e() {
        return apa.B0;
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
        kj1 kj1Var = this.a;
        Drawable drawable = kj1Var.B0;
        Drawable drawable2 = kj1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return kj1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return kj1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return kj1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return kj1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(yle.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(yle.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            ule uleVar = kj1Var.u0;
            if (uleVar != null) {
                return uleVar.getDrawable(str);
            }
            return yle.R0(str);
        }
    }

    @Override
    public final int h(int i) {
        kj1 kj1Var = this.a;
        SparseIntArray sparseIntArray = kj1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        ule uleVar = kj1Var.u0;
        if (uleVar != null) {
            return uleVar.h(i);
        }
        return yle.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
