package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public class qv9 extends wu9 {
    public final zv9 Z;
    public final zv9[] a0;
    public final boolean b0;
    public int c0;
    public int d0;
    public int e0;

    public qv9(aw9 aw9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(aw9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.b0 = false;
        zv9 zv9Var = new zv9(aw9Var, spannableStringBuilder, this.c, alignment);
        this.Z = zv9Var;
        this.a0 = r3;
        zv9[] zv9VarArr = {zv9Var};
    }

    @Override
    public final int I() {
        return this.c0;
    }

    @Override
    public int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + this.c0 + this.d0 + rect.bottom;
    }

    @Override
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override
    public final azb[] M() {
        return this.a0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        zv9 zv9Var = this.Z;
        if (j0 != 0) {
            zv9Var.c = (this.b.left + j0) - zv9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            zv9Var.d(canvas, zv9Var.T);
            canvas.restore();
        } else {
            zv9Var.d(canvas, zv9Var.T);
        }
        canvas.restore();
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        zv9 zv9Var = this.Z;
        if (j0 != 0) {
            zv9Var.c = (this.b.left + j0) - zv9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            zv9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            zv9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.c0);
        boolean t = this.Z.t(motionEvent);
        motionEvent.offsetLocation(j0, this.c0);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.c0, i3);
        int j0 = j0();
        if (j0 != 0) {
            zv9 zv9Var = this.Z;
            zv9Var.c = (i + j0) - zv9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        zv9 zv9Var = this.Z;
        boolean z = this.b0;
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

    public final void k0(int i, int i2) {
        this.c0 = i;
        this.d0 = i2;
        h0();
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        wu9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, ou9 ou9Var) {
        zv9 zv9Var = this.Z;
        if (zv9Var.o(characterStyle, ou9Var)) {
            Rect rect = this.b;
            ou9Var.e = (j0() + rect.left) - zv9Var.f;
            ou9Var.f = i + rect.top + this.c0;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.b0;
    }
}
