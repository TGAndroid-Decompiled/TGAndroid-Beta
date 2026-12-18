package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class bk1 implements f6c {
    public final ck1 a;

    public bk1(ck1 ck1Var) {
        this.a = ck1Var;
    }

    @Override
    public final boolean a() {
        return this.a.N;
    }

    @Override
    public final ColorFilter b() {
        return j6c.p3;
    }

    @Override
    public final Paint c(String str) {
        if (str.equals("paintDivider")) {
            return this.a.C0;
        }
        return j6c.U0(str);
    }

    @Override
    public final vpa d() {
        return j6c.X;
    }

    @Override
    public final boolean e() {
        return hwa.C0;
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
        ck1 ck1Var = this.a;
        Drawable drawable = ck1Var.B0;
        Drawable drawable2 = ck1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return ck1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return ck1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return ck1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return ck1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(i(j6c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(j6c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            f6c f6cVar = ck1Var.u0;
            if (f6cVar != null) {
                return f6cVar.getDrawable(str);
            }
            return j6c.P0(str);
        }
    }

    @Override
    public final int i(int i) {
        ck1 ck1Var = this.a;
        SparseIntArray sparseIntArray = ck1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        f6c f6cVar = ck1Var.u0;
        if (f6cVar != null) {
            return f6cVar.i(i);
        }
        return j6c.v0(null, i, false);
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final f6c h() {
        return this;
    }

    @Override
    public final void j(int i, int i2) {
    }
}
