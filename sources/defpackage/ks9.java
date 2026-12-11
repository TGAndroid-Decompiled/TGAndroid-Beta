package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public class ks9 extends qr9 {
    public final ts9 Z;
    public final ts9[] a0;
    public final boolean b0;
    public int c0;
    public int d0;
    public int e0;

    public ks9(us9 us9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(us9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.b0 = false;
        ts9 ts9Var = new ts9(us9Var, spannableStringBuilder, this.c, alignment);
        this.Z = ts9Var;
        this.a0 = r3;
        ts9[] ts9VarArr = {ts9Var};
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
    public final vub[] M() {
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
        ts9 ts9Var = this.Z;
        if (j0 != 0) {
            ts9Var.c = (this.b.left + j0) - ts9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            ts9Var.d(canvas, ts9Var.T);
            canvas.restore();
        } else {
            ts9Var.d(canvas, ts9Var.T);
        }
        canvas.restore();
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        ts9 ts9Var = this.Z;
        if (j0 != 0) {
            ts9Var.c = (this.b.left + j0) - ts9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            ts9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            ts9Var.m(canvas, i, f);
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
            ts9 ts9Var = this.Z;
            ts9Var.c = (i + j0) - ts9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        ts9 ts9Var = this.Z;
        boolean z = this.b0;
        us9 us9Var = this.a;
        if (z) {
            M = (((us9Var.C + us9Var.T) - us9Var.S) - ts9Var.r()) / 2;
            r = rect.left;
        } else if (!us9Var.H()) {
            return 0;
        } else {
            M = (((us9Var.C + us9Var.T) - am.M(14.0f)) - rect.right) - rect.left;
            r = ts9Var.r();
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
        qr9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, ir9 ir9Var) {
        ts9 ts9Var = this.Z;
        if (ts9Var.o(characterStyle, ir9Var)) {
            Rect rect = this.b;
            ir9Var.e = (j0() + rect.left) - ts9Var.f;
            ir9Var.f = i + rect.top + this.c0;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.b0;
    }
}
