package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public class s0a extends yz9 {
    public final c1a c0;
    public final c1a[] d0;
    public final boolean e0;
    public int f0;
    public int g0;
    public int h0;

    public s0a(d1a d1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(d1aVar, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.h0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.e0 = false;
        c1a c1aVar = new c1a(d1aVar, spannableStringBuilder, this.c, alignment);
        this.c0 = c1aVar;
        this.d0 = r3;
        c1a[] c1aVarArr = {c1aVar};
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
    public final u4c[] M() {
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
        c1a c1aVar = this.c0;
        if (j0 != 0) {
            c1aVar.c = (this.b.left + j0) - c1aVar.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            c1aVar.d(canvas, c1aVar.W);
            canvas.restore();
        } else {
            c1aVar.d(canvas, c1aVar.W);
        }
        canvas.restore();
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        c1a c1aVar = this.c0;
        if (j0 != 0) {
            c1aVar.c = (this.b.left + j0) - c1aVar.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            c1aVar.m(canvas, i, f);
            canvas.restore();
        } else {
            c1aVar.m(canvas, i, f);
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
            c1a c1aVar = this.c0;
            c1aVar.c = (i + j0) - c1aVar.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        c1a c1aVar = this.c0;
        boolean z = this.e0;
        d1a d1aVar = this.a;
        if (z) {
            M = (((d1aVar.C + d1aVar.T) - d1aVar.S) - c1aVar.r()) / 2;
            r = rect.left;
        } else if (!d1aVar.H()) {
            return 0;
        } else {
            M = (((d1aVar.C + d1aVar.T) - cm.M(14.0f)) - rect.right) - rect.left;
            r = c1aVar.r();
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
        yz9.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, qz9 qz9Var) {
        c1a c1aVar = this.c0;
        if (c1aVar.o(characterStyle, qz9Var)) {
            Rect rect = this.b;
            qz9Var.e = (j0() + rect.left) - c1aVar.f;
            qz9Var.f = i + rect.top + this.f0;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.e0;
    }
}
