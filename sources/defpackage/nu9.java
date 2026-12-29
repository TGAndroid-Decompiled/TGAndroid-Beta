package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public class nu9 extends tt9 {
    public final wu9 c0;
    public final wu9[] d0;
    public final boolean e0;
    public int f0;
    public int g0;
    public int h0;

    public nu9(xu9 xu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(xu9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.h0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.e0 = false;
        wu9 wu9Var = new wu9(xu9Var, spannableStringBuilder, this.c, alignment);
        this.c0 = wu9Var;
        this.d0 = r3;
        wu9[] wu9VarArr = {wu9Var};
    }

    @Override
    public final int I() {
        return this.f0;
    }

    @Override
    public int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + this.f0 + this.g0 + rect.bottom;
    }

    @Override
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override
    public final ike[] M() {
        return this.d0;
    }

    @Override
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        wu9 wu9Var = this.c0;
        if (j0 != 0) {
            wu9Var.c = (this.b.left + j0) - wu9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            wu9Var.d(canvas, wu9Var.W);
            canvas.restore();
        } else {
            wu9Var.d(canvas, wu9Var.W);
        }
        canvas.restore();
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        wu9 wu9Var = this.c0;
        if (j0 != 0) {
            wu9Var.c = (this.b.left + j0) - wu9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            wu9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            wu9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.f0);
        boolean t = this.c0.t(motionEvent);
        motionEvent.offsetLocation(j0, this.f0);
        return t;
    }

    @Override
    public final Layout a() {
        return this.c0.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.f0, i3);
        int j0 = j0();
        if (j0 != 0) {
            wu9 wu9Var = this.c0;
            wu9Var.c = (i + j0) - wu9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        wu9 wu9Var = this.c0;
        boolean z = this.e0;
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

    public final void k0(int i, int i2) {
        this.f0 = i;
        this.g0 = i2;
        h0();
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        tt9.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, lt9 lt9Var) {
        wu9 wu9Var = this.c0;
        if (wu9Var.o(characterStyle, lt9Var)) {
            Rect rect = this.b;
            lt9Var.e = (j0() + rect.left) - wu9Var.f;
            lt9Var.f = i + rect.top + this.f0;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.e0;
    }
}
