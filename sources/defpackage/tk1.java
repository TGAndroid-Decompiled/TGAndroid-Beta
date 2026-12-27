package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class tk1 implements krd {
    public final uk1 a;

    public tk1(uk1 uk1Var) {
        this.a = uk1Var;
    }

    @Override
    public final boolean a() {
        return this.a.N;
    }

    @Override
    public final ColorFilter b() {
        return ord.p3;
    }

    @Override
    public final Paint c(String str) {
        if (str.equals("paintDivider")) {
            return this.a.C0;
        }
        return ord.W0(str);
    }

    @Override
    public final era d() {
        return ord.X;
    }

    @Override
    public final boolean e() {
        return pxa.B0;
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
        uk1 uk1Var = this.a;
        Drawable drawable = uk1Var.B0;
        Drawable drawable2 = uk1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return uk1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return uk1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return uk1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return uk1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(ord.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(ord.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            krd krdVar = uk1Var.u0;
            if (krdVar != null) {
                return krdVar.getDrawable(str);
            }
            return ord.R0(str);
        }
    }

    @Override
    public final int h(int i) {
        uk1 uk1Var = this.a;
        SparseIntArray sparseIntArray = uk1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        krd krdVar = uk1Var.u0;
        if (krdVar != null) {
            return krdVar.h(i);
        }
        return ord.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
