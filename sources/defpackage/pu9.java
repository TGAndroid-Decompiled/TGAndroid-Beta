package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class pu9 extends tt9 {
    public final wu9 c0;
    public final wu9 d0;
    public final wu9[] e0;
    public final boolean f0;

    public pu9(xu9 xu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(xu9Var, rect, i);
        boolean z;
        wu9 wu9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        wu9 wu9Var2 = new wu9(xu9Var, spannableStringBuilder, this.c, alignment);
        this.c0 = wu9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            wu9Var = new wu9(xu9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            wu9Var = null;
        }
        this.d0 = wu9Var;
        this.e0 = wu9Var == null ? new wu9[]{wu9Var2} : new wu9[]{wu9Var2, wu9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        wu9 wu9Var = this.d0;
        if (wu9Var != null) {
            i = wu9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        wu9 wu9Var = this.d0;
        if (wu9Var == null) {
            wu9Var = this.c0;
        }
        Rect rect = this.b;
        return wu9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.c0.r();
        wu9 wu9Var = this.d0;
        if (wu9Var != null) {
            i = wu9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final ike[] M() {
        return this.e0;
    }

    @Override
    public final void U() {
        this.c0.k(this.b0);
        wu9 wu9Var = this.d0;
        if (wu9Var != null) {
            wu9Var.k(this.b0);
        }
    }

    @Override
    public final void W() {
        this.c0.h(this.b0);
        wu9 wu9Var = this.d0;
        if (wu9Var != null) {
            wu9Var.h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        wu9 wu9Var = this.c0;
        canvas.translate(k0(wu9Var), 0.0f);
        wu9Var.d(canvas, wu9Var.W);
        canvas.restore();
        wu9 wu9Var2 = this.d0;
        if (wu9Var2 != null) {
            canvas.save();
            canvas.translate(k0(wu9Var2), j0() + wu9Var.b.getHeight());
            wu9Var2.d(canvas, wu9Var2.W);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        wu9 wu9Var = this.c0;
        int height = wu9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(wu9Var);
        } else {
            wu9Var = this.d0;
            if (wu9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(wu9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = wu9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.c0.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        wu9 wu9Var = this.c0;
        wu9Var.c = (k0(wu9Var) + i) - wu9Var.f;
        wu9Var.d = i2;
        wu9Var.e = i3;
        wu9 wu9Var2 = this.d0;
        if (wu9Var2 != null) {
            wu9Var2.c = (k0(wu9Var2) + i) - wu9Var2.f;
            wu9Var2.d = j0() + wu9Var.b.getHeight() + i2;
            wu9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return nm.M(2.0f);
        }
        return 0;
    }

    public final int k0(wu9 wu9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
        xu9 xu9Var = this.a;
        if (z) {
            M = (((xu9Var.C + xu9Var.T) - xu9Var.S) - wu9Var.r()) / 2;
            r = rect.left;
        } else if (!xu9Var.H()) {
            return 0;
        } else {
            M = (((xu9Var.C + xu9Var.T) - nm.M(14.0f)) - rect.right) - rect.left;
            r = wu9Var.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        tt9.m(spannableStringBuilder, null, this.e0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, lt9 lt9Var) {
        wu9 wu9Var = this.c0;
        boolean o = wu9Var.o(characterStyle, lt9Var);
        Rect rect = this.b;
        if (o) {
            lt9Var.e = (k0(wu9Var) + rect.left) - wu9Var.f;
            lt9Var.f = i + rect.top;
            return true;
        }
        wu9 wu9Var2 = this.d0;
        if (wu9Var2 != null && wu9Var2.o(characterStyle, lt9Var)) {
            lt9Var.e = (k0(wu9Var2) + rect.left) - wu9Var2.f;
            int i2 = i + rect.top;
            lt9Var.f = j0() + wu9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.f0;
    }
}
