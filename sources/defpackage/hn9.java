package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class hn9 extends lm9 {
    public final on9 X;
    public final on9 Y;
    public final on9[] Z;
    public final boolean a0;

    public hn9(pn9 pn9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(pn9Var, rect, i);
        boolean z;
        on9 on9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.a0 = z;
        on9 on9Var2 = new on9(pn9Var, spannableStringBuilder, this.c, alignment);
        this.X = on9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            on9Var = new on9(pn9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            on9Var = null;
        }
        this.Y = on9Var;
        this.Z = on9Var == null ? new on9[]{on9Var2} : new on9[]{on9Var2, on9Var};
    }

    @Override
    public final int H() {
        int i;
        Rect rect = this.b;
        int h0 = h0() + this.X.b.getHeight() + rect.top;
        on9 on9Var = this.Y;
        if (on9Var != null) {
            i = on9Var.b.getHeight();
        } else {
            i = 0;
        }
        return h0 + i + rect.bottom;
    }

    @Override
    public final int I() {
        on9 on9Var = this.Y;
        if (on9Var == null) {
            on9Var = this.X;
        }
        Rect rect = this.b;
        return on9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.X.r();
        on9 on9Var = this.Y;
        if (on9Var != null) {
            i = on9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final apb[] K() {
        return this.Z;
    }

    @Override
    public final void S() {
        this.X.i(this.W);
        on9 on9Var = this.Y;
        if (on9Var != null) {
            on9Var.i(this.W);
        }
    }

    @Override
    public final void U() {
        this.X.f(this.W);
        on9 on9Var = this.Y;
        if (on9Var != null) {
            on9Var.f(this.W);
        }
    }

    @Override
    public final void V(Canvas canvas) {
        canvas.save();
        on9 on9Var = this.X;
        canvas.translate(i0(on9Var), 0.0f);
        on9Var.d(canvas, on9Var.T);
        canvas.restore();
        on9 on9Var2 = this.Y;
        if (on9Var2 != null) {
            canvas.save();
            canvas.translate(i0(on9Var2), h0() + on9Var.b.getHeight());
            on9Var2.d(canvas, on9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent) {
        int i;
        on9 on9Var = this.X;
        int height = on9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = i0(on9Var);
        } else {
            on9Var = this.Y;
            if (on9Var == null || y < h0() + height) {
                return false;
            }
            int i0 = i0(on9Var);
            i2 = h0() + height;
            i = i0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = on9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final void Y(int i, int i2, int i3) {
        on9 on9Var = this.X;
        on9Var.c = (i0(on9Var) + i) - on9Var.f;
        on9Var.d = i2;
        on9Var.e = i3;
        on9 on9Var2 = this.Y;
        if (on9Var2 != null) {
            on9Var2.c = (i0(on9Var2) + i) - on9Var2.f;
            on9Var2.d = h0() + on9Var.b.getHeight() + i2;
            on9Var2.e = i3;
        }
    }

    @Override
    public final Layout a() {
        return this.X.b;
    }

    public final int h0() {
        if (this.Y != null) {
            return gl.M(2.0f);
        }
        return 0;
    }

    public final int i0(on9 on9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.a0;
        pn9 pn9Var = this.a;
        if (z) {
            M = (((pn9Var.C + pn9Var.T) - pn9Var.S) - on9Var.r()) / 2;
            r = rect.left;
        } else if (!pn9Var.H()) {
            return 0;
        } else {
            M = (((pn9Var.C + pn9Var.T) - gl.M(14.0f)) - rect.right) - rect.left;
            r = on9Var.r();
        }
        return M - r;
    }

    @Override
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        lm9.k(spannableStringBuilder, null, this.Z);
    }

    @Override
    public final boolean t(CharacterStyle characterStyle, int i, dm9 dm9Var) {
        on9 on9Var = this.X;
        boolean o = on9Var.o(characterStyle, dm9Var);
        Rect rect = this.b;
        if (o) {
            dm9Var.e = (i0(on9Var) + rect.left) - on9Var.f;
            dm9Var.f = i + rect.top;
            return true;
        }
        on9 on9Var2 = this.Y;
        if (on9Var2 != null && on9Var2.o(characterStyle, dm9Var)) {
            dm9Var.e = (i0(on9Var2) + rect.left) - on9Var2.f;
            int i2 = i + rect.top;
            dm9Var.f = h0() + on9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean u() {
        return this.a0;
    }
}
