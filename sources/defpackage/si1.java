package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class si1 implements wue {
    public final ti1 a;

    public si1(ti1 ti1Var) {
        this.a = ti1Var;
    }

    @Override
    public final boolean a() {
        return this.a.N;
    }

    @Override
    public final ColorFilter b() {
        return ave.p3;
    }

    @Override
    public final Paint c(String str) {
        if (str.equals("paintDivider")) {
            return this.a.C0;
        }
        return ave.W0(str);
    }

    @Override
    public final oca d() {
        return ave.X;
    }

    @Override
    public final boolean e() {
        return oia.B0;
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
        ti1 ti1Var = this.a;
        Drawable drawable = ti1Var.B0;
        Drawable drawable2 = ti1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return ti1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return ti1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return ti1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return ti1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(ave.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(ave.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            wue wueVar = ti1Var.u0;
            if (wueVar != null) {
                return wueVar.getDrawable(str);
            }
            return ave.R0(str);
        }
    }

    @Override
    public final int h(int i) {
        ti1 ti1Var = this.a;
        SparseIntArray sparseIntArray = ti1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        wue wueVar = ti1Var.u0;
        if (wueVar != null) {
            return wueVar.h(i);
        }
        return ave.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
