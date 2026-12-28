package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class ij1 implements wie {
    public final jj1 a;

    public ij1(jj1 jj1Var) {
        this.a = jj1Var;
    }

    @Override
    public final boolean a() {
        return this.a.N;
    }

    @Override
    public final ColorFilter b() {
        return aje.p3;
    }

    @Override
    public final Paint c(String str) {
        if (str.equals("paintDivider")) {
            return this.a.C0;
        }
        return aje.W0(str);
    }

    @Override
    public final bha d() {
        return aje.X;
    }

    @Override
    public final boolean e() {
        return fna.B0;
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
        jj1 jj1Var = this.a;
        Drawable drawable = jj1Var.B0;
        Drawable drawable2 = jj1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return jj1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return jj1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return jj1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return jj1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(aje.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(aje.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            wie wieVar = jj1Var.u0;
            if (wieVar != null) {
                return wieVar.getDrawable(str);
            }
            return aje.R0(str);
        }
    }

    @Override
    public final int h(int i) {
        jj1 jj1Var = this.a;
        SparseIntArray sparseIntArray = jj1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        wie wieVar = jj1Var.u0;
        if (wieVar != null) {
            return wieVar.h(i);
        }
        return aje.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
