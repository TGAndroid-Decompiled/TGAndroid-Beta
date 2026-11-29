package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class rn9 extends vm9 {
    public final yn9 X;
    public final yn9 Y;
    public final yn9[] Z;
    public final boolean a0;

    public rn9(zn9 zn9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(zn9Var, rect, i);
        boolean z;
        yn9 yn9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.a0 = z;
        yn9 yn9Var2 = new yn9(zn9Var, spannableStringBuilder, this.c, alignment);
        this.X = yn9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            yn9Var = new yn9(zn9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            yn9Var = null;
        }
        this.Y = yn9Var;
        this.Z = yn9Var == null ? new yn9[]{yn9Var2} : new yn9[]{yn9Var2, yn9Var};
    }

    @Override
    public final int H() {
        int i;
        Rect rect = this.b;
        int h0 = h0() + this.X.b.getHeight() + rect.top;
        yn9 yn9Var = this.Y;
        if (yn9Var != null) {
            i = yn9Var.b.getHeight();
        } else {
            i = 0;
        }
        return h0 + i + rect.bottom;
    }

    @Override
    public final int I() {
        yn9 yn9Var = this.Y;
        if (yn9Var == null) {
            yn9Var = this.X;
        }
        Rect rect = this.b;
        return yn9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.X.r();
        yn9 yn9Var = this.Y;
        if (yn9Var != null) {
            i = yn9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final mpb[] K() {
        return this.Z;
    }

    @Override
    public final void S() {
        this.X.i(this.W);
        yn9 yn9Var = this.Y;
        if (yn9Var != null) {
            yn9Var.i(this.W);
        }
    }

    @Override
    public final void U() {
        this.X.f(this.W);
        yn9 yn9Var = this.Y;
        if (yn9Var != null) {
            yn9Var.f(this.W);
        }
    }

    @Override
    public final void V(Canvas canvas) {
        canvas.save();
        yn9 yn9Var = this.X;
        canvas.translate(i0(yn9Var), 0.0f);
        yn9Var.d(canvas, yn9Var.T);
        canvas.restore();
        yn9 yn9Var2 = this.Y;
        if (yn9Var2 != null) {
            canvas.save();
            canvas.translate(i0(yn9Var2), h0() + yn9Var.b.getHeight());
            yn9Var2.d(canvas, yn9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent) {
        int i;
        yn9 yn9Var = this.X;
        int height = yn9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = i0(yn9Var);
        } else {
            yn9Var = this.Y;
            if (yn9Var == null || y < h0() + height) {
                return false;
            }
            int i0 = i0(yn9Var);
            i2 = h0() + height;
            i = i0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = yn9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final void Y(int i, int i2, int i3) {
        yn9 yn9Var = this.X;
        yn9Var.c = (i0(yn9Var) + i) - yn9Var.f;
        yn9Var.d = i2;
        yn9Var.e = i3;
        yn9 yn9Var2 = this.Y;
        if (yn9Var2 != null) {
            yn9Var2.c = (i0(yn9Var2) + i) - yn9Var2.f;
            yn9Var2.d = h0() + yn9Var.b.getHeight() + i2;
            yn9Var2.e = i3;
        }
    }

    @Override
    public final Layout a() {
        return this.X.b;
    }

    public final int h0() {
        if (this.Y != null) {
            return hm.L(2.0f);
        }
        return 0;
    }

    public final int i0(yn9 yn9Var) {
        int L;
        int r;
        Rect rect = this.b;
        boolean z = this.a0;
        zn9 zn9Var = this.a;
        if (z) {
            L = (((zn9Var.C + zn9Var.T) - zn9Var.S) - yn9Var.r()) / 2;
            r = rect.left;
        } else if (!zn9Var.H()) {
            return 0;
        } else {
            L = (((zn9Var.C + zn9Var.T) - hm.L(14.0f)) - rect.right) - rect.left;
            r = yn9Var.r();
        }
        return L - r;
    }

    @Override
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        vm9.k(spannableStringBuilder, null, this.Z);
    }

    @Override
    public final boolean t(CharacterStyle characterStyle, int i, nm9 nm9Var) {
        yn9 yn9Var = this.X;
        boolean o = yn9Var.o(characterStyle, nm9Var);
        Rect rect = this.b;
        if (o) {
            nm9Var.e = (i0(yn9Var) + rect.left) - yn9Var.f;
            nm9Var.f = i + rect.top;
            return true;
        }
        yn9 yn9Var2 = this.Y;
        if (yn9Var2 != null && yn9Var2.o(characterStyle, nm9Var)) {
            nm9Var.e = (i0(yn9Var2) + rect.left) - yn9Var2.f;
            int i2 = i + rect.top;
            nm9Var.f = h0() + yn9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean u() {
        return this.a0;
    }
}
