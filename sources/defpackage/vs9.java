package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public class vs9 extends bs9 {
    public final et9 c0;
    public final et9[] d0;
    public final boolean e0;
    public int f0;
    public int g0;
    public int h0;

    public vs9(ft9 ft9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(ft9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.h0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.e0 = false;
        et9 et9Var = new et9(ft9Var, spannableStringBuilder, this.c, alignment);
        this.c0 = et9Var;
        this.d0 = r3;
        et9[] et9VarArr = {et9Var};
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
    public final mhe[] M() {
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
        et9 et9Var = this.c0;
        if (j0 != 0) {
            et9Var.c = (this.b.left + j0) - et9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            et9Var.d(canvas, et9Var.W);
            canvas.restore();
        } else {
            et9Var.d(canvas, et9Var.W);
        }
        canvas.restore();
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        et9 et9Var = this.c0;
        if (j0 != 0) {
            et9Var.c = (this.b.left + j0) - et9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            et9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            et9Var.m(canvas, i, f);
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
            et9 et9Var = this.c0;
            et9Var.c = (i + j0) - et9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        et9 et9Var = this.c0;
        boolean z = this.e0;
        ft9 ft9Var = this.a;
        if (z) {
            M = (((ft9Var.C + ft9Var.T) - ft9Var.S) - et9Var.r()) / 2;
            r = rect.left;
        } else if (!ft9Var.H()) {
            return 0;
        } else {
            M = (((ft9Var.C + ft9Var.T) - nm.M(14.0f)) - rect.right) - rect.left;
            r = et9Var.r();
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
        bs9.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, tr9 tr9Var) {
        et9 et9Var = this.c0;
        if (et9Var.o(characterStyle, tr9Var)) {
            Rect rect = this.b;
            tr9Var.e = (j0() + rect.left) - et9Var.f;
            tr9Var.f = i + rect.top + this.f0;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.e0;
    }
}
