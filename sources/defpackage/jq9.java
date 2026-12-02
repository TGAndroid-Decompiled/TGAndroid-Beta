package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class jq9 extends np9 {
    public final qq9 Z;
    public final qq9 a0;
    public final qq9[] b0;
    public final boolean c0;

    public jq9(rq9 rq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(rq9Var, rect, i);
        boolean z;
        qq9 qq9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        qq9 qq9Var2 = new qq9(rq9Var, spannableStringBuilder, this.c, alignment);
        this.Z = qq9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            qq9Var = new qq9(rq9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            qq9Var = null;
        }
        this.a0 = qq9Var;
        this.b0 = qq9Var == null ? new qq9[]{qq9Var2} : new qq9[]{qq9Var2, qq9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        qq9 qq9Var = this.a0;
        if (qq9Var != null) {
            i = qq9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        qq9 qq9Var = this.a0;
        if (qq9Var == null) {
            qq9Var = this.Z;
        }
        Rect rect = this.b;
        return qq9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.Z.r();
        qq9 qq9Var = this.a0;
        if (qq9Var != null) {
            i = qq9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final jsb[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
        qq9 qq9Var = this.a0;
        if (qq9Var != null) {
            qq9Var.k(this.Y);
        }
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
        qq9 qq9Var = this.a0;
        if (qq9Var != null) {
            qq9Var.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        qq9 qq9Var = this.Z;
        canvas.translate(k0(qq9Var), 0.0f);
        qq9Var.d(canvas, qq9Var.T);
        canvas.restore();
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null) {
            canvas.save();
            canvas.translate(k0(qq9Var2), j0() + qq9Var.b.getHeight());
            qq9Var2.d(canvas, qq9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        qq9 qq9Var = this.Z;
        int height = qq9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(qq9Var);
        } else {
            qq9Var = this.a0;
            if (qq9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(qq9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = qq9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        qq9 qq9Var = this.Z;
        qq9Var.c = (k0(qq9Var) + i) - qq9Var.f;
        qq9Var.d = i2;
        qq9Var.e = i3;
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null) {
            qq9Var2.c = (k0(qq9Var2) + i) - qq9Var2.f;
            qq9Var2.d = j0() + qq9Var.b.getHeight() + i2;
            qq9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return ol.M(2.0f);
        }
        return 0;
    }

    public final int k0(qq9 qq9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        rq9 rq9Var = this.a;
        if (z) {
            M = (((rq9Var.C + rq9Var.T) - rq9Var.S) - qq9Var.r()) / 2;
            r = rect.left;
        } else if (!rq9Var.H()) {
            return 0;
        } else {
            M = (((rq9Var.C + rq9Var.T) - ol.M(14.0f)) - rect.right) - rect.left;
            r = qq9Var.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        np9.n(spannableStringBuilder, null, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, fp9 fp9Var) {
        qq9 qq9Var = this.Z;
        boolean o = qq9Var.o(characterStyle, fp9Var);
        Rect rect = this.b;
        if (o) {
            fp9Var.e = (k0(qq9Var) + rect.left) - qq9Var.f;
            fp9Var.f = i + rect.top;
            return true;
        }
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null && qq9Var2.o(characterStyle, fp9Var)) {
            fp9Var.e = (k0(qq9Var2) + rect.left) - qq9Var2.f;
            int i2 = i + rect.top;
            fp9Var.f = j0() + qq9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.c0;
    }
}
