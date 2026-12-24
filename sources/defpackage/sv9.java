package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class sv9 extends wu9 {
    public final zv9 Z;
    public final zv9 a0;
    public final zv9[] b0;
    public final boolean c0;

    public sv9(aw9 aw9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(aw9Var, rect, i);
        boolean z;
        zv9 zv9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        zv9 zv9Var2 = new zv9(aw9Var, spannableStringBuilder, this.c, alignment);
        this.Z = zv9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            zv9Var = new zv9(aw9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            zv9Var = null;
        }
        this.a0 = zv9Var;
        this.b0 = zv9Var == null ? new zv9[]{zv9Var2} : new zv9[]{zv9Var2, zv9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        zv9 zv9Var = this.a0;
        if (zv9Var != null) {
            i = zv9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        zv9 zv9Var = this.a0;
        if (zv9Var == null) {
            zv9Var = this.Z;
        }
        Rect rect = this.b;
        return zv9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.Z.r();
        zv9 zv9Var = this.a0;
        if (zv9Var != null) {
            i = zv9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final azb[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
        zv9 zv9Var = this.a0;
        if (zv9Var != null) {
            zv9Var.k(this.Y);
        }
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
        zv9 zv9Var = this.a0;
        if (zv9Var != null) {
            zv9Var.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        zv9 zv9Var = this.Z;
        canvas.translate(k0(zv9Var), 0.0f);
        zv9Var.d(canvas, zv9Var.T);
        canvas.restore();
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null) {
            canvas.save();
            canvas.translate(k0(zv9Var2), j0() + zv9Var.b.getHeight());
            zv9Var2.d(canvas, zv9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        zv9 zv9Var = this.Z;
        int height = zv9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(zv9Var);
        } else {
            zv9Var = this.a0;
            if (zv9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(zv9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = zv9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        zv9 zv9Var = this.Z;
        zv9Var.c = (k0(zv9Var) + i) - zv9Var.f;
        zv9Var.d = i2;
        zv9Var.e = i3;
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null) {
            zv9Var2.c = (k0(zv9Var2) + i) - zv9Var2.f;
            zv9Var2.d = j0() + zv9Var.b.getHeight() + i2;
            zv9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return bm.M(2.0f);
        }
        return 0;
    }

    public final int k0(zv9 zv9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        aw9 aw9Var = this.a;
        if (z) {
            M = (((aw9Var.C + aw9Var.T) - aw9Var.S) - zv9Var.r()) / 2;
            r = rect.left;
        } else if (!aw9Var.H()) {
            return 0;
        } else {
            M = (((aw9Var.C + aw9Var.T) - bm.M(14.0f)) - rect.right) - rect.left;
            r = zv9Var.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        wu9.n(spannableStringBuilder, null, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, ou9 ou9Var) {
        zv9 zv9Var = this.Z;
        boolean o = zv9Var.o(characterStyle, ou9Var);
        Rect rect = this.b;
        if (o) {
            ou9Var.e = (k0(zv9Var) + rect.left) - zv9Var.f;
            ou9Var.f = i + rect.top;
            return true;
        }
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null && zv9Var2.o(characterStyle, ou9Var)) {
            ou9Var.e = (k0(zv9Var2) + rect.left) - zv9Var2.f;
            int i2 = i + rect.top;
            ou9Var.f = j0() + zv9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.c0;
    }
}
