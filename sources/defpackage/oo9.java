package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class oo9 extends sn9 {
    public final vo9 Z;
    public final vo9 a0;
    public final vo9[] b0;
    public final boolean c0;

    public oo9(wo9 wo9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(wo9Var, rect, i);
        boolean z;
        vo9 vo9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        vo9 vo9Var2 = new vo9(wo9Var, spannableStringBuilder, this.c, alignment);
        this.Z = vo9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            vo9Var = new vo9(wo9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            vo9Var = null;
        }
        this.a0 = vo9Var;
        this.b0 = vo9Var == null ? new vo9[]{vo9Var2} : new vo9[]{vo9Var2, vo9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        vo9 vo9Var = this.a0;
        if (vo9Var != null) {
            i = vo9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        vo9 vo9Var = this.a0;
        if (vo9Var == null) {
            vo9Var = this.Z;
        }
        Rect rect = this.b;
        return vo9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.Z.r();
        vo9 vo9Var = this.a0;
        if (vo9Var != null) {
            i = vo9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final iqb[] N() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
        vo9 vo9Var = this.a0;
        if (vo9Var != null) {
            vo9Var.k(this.Y);
        }
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
        vo9 vo9Var = this.a0;
        if (vo9Var != null) {
            vo9Var.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        vo9 vo9Var = this.Z;
        canvas.translate(k0(vo9Var), 0.0f);
        vo9Var.d(canvas, vo9Var.T);
        canvas.restore();
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            canvas.save();
            canvas.translate(k0(vo9Var2), j0() + vo9Var.b.getHeight());
            vo9Var2.d(canvas, vo9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        vo9 vo9Var = this.Z;
        int height = vo9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(vo9Var);
        } else {
            vo9Var = this.a0;
            if (vo9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(vo9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = vo9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        vo9 vo9Var = this.Z;
        vo9Var.c = (k0(vo9Var) + i) - vo9Var.f;
        vo9Var.d = i2;
        vo9Var.e = i3;
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            vo9Var2.c = (k0(vo9Var2) + i) - vo9Var2.f;
            vo9Var2.d = j0() + vo9Var.b.getHeight() + i2;
            vo9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return hl.M(2.0f);
        }
        return 0;
    }

    public final int k0(vo9 vo9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        wo9 wo9Var = this.a;
        if (z) {
            M = (((wo9Var.C + wo9Var.T) - wo9Var.S) - vo9Var.r()) / 2;
            r = rect.left;
        } else if (!wo9Var.H()) {
            return 0;
        } else {
            M = (((wo9Var.C + wo9Var.T) - hl.M(14.0f)) - rect.right) - rect.left;
            r = vo9Var.r();
        }
        return M - r;
    }

    @Override
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        sn9.n(spannableStringBuilder, null, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, kn9 kn9Var) {
        vo9 vo9Var = this.Z;
        boolean o = vo9Var.o(characterStyle, kn9Var);
        Rect rect = this.b;
        if (o) {
            kn9Var.e = (k0(vo9Var) + rect.left) - vo9Var.f;
            kn9Var.f = i + rect.top;
            return true;
        }
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null && vo9Var2.o(characterStyle, kn9Var)) {
            kn9Var.e = (k0(vo9Var2) + rect.left) - vo9Var2.f;
            int i2 = i + rect.top;
            kn9Var.f = j0() + vo9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.c0;
    }
}
