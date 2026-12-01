package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class op9 extends so9 {
    public final vp9 Z;
    public final vp9 a0;
    public final vp9[] b0;
    public final boolean c0;

    public op9(wp9 wp9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(wp9Var, rect, i);
        boolean z;
        vp9 vp9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        vp9 vp9Var2 = new vp9(wp9Var, spannableStringBuilder, this.c, alignment);
        this.Z = vp9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            vp9Var = new vp9(wp9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            vp9Var = null;
        }
        this.a0 = vp9Var;
        this.b0 = vp9Var == null ? new vp9[]{vp9Var2} : new vp9[]{vp9Var2, vp9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        vp9 vp9Var = this.a0;
        if (vp9Var != null) {
            i = vp9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        vp9 vp9Var = this.a0;
        if (vp9Var == null) {
            vp9Var = this.Z;
        }
        Rect rect = this.b;
        return vp9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.Z.r();
        vp9 vp9Var = this.a0;
        if (vp9Var != null) {
            i = vp9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final lrb[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
        vp9 vp9Var = this.a0;
        if (vp9Var != null) {
            vp9Var.k(this.Y);
        }
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
        vp9 vp9Var = this.a0;
        if (vp9Var != null) {
            vp9Var.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        vp9 vp9Var = this.Z;
        canvas.translate(k0(vp9Var), 0.0f);
        vp9Var.d(canvas, vp9Var.T);
        canvas.restore();
        vp9 vp9Var2 = this.a0;
        if (vp9Var2 != null) {
            canvas.save();
            canvas.translate(k0(vp9Var2), j0() + vp9Var.b.getHeight());
            vp9Var2.d(canvas, vp9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        vp9 vp9Var = this.Z;
        int height = vp9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(vp9Var);
        } else {
            vp9Var = this.a0;
            if (vp9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(vp9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = vp9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        vp9 vp9Var = this.Z;
        vp9Var.c = (k0(vp9Var) + i) - vp9Var.f;
        vp9Var.d = i2;
        vp9Var.e = i3;
        vp9 vp9Var2 = this.a0;
        if (vp9Var2 != null) {
            vp9Var2.c = (k0(vp9Var2) + i) - vp9Var2.f;
            vp9Var2.d = j0() + vp9Var.b.getHeight() + i2;
            vp9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return gl.M(2.0f);
        }
        return 0;
    }

    public final int k0(vp9 vp9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        wp9 wp9Var = this.a;
        if (z) {
            M = (((wp9Var.C + wp9Var.T) - wp9Var.S) - vp9Var.r()) / 2;
            r = rect.left;
        } else if (!wp9Var.H()) {
            return 0;
        } else {
            M = (((wp9Var.C + wp9Var.T) - gl.M(14.0f)) - rect.right) - rect.left;
            r = vp9Var.r();
        }
        return M - r;
    }

    @Override
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        so9.n(spannableStringBuilder, null, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, ko9 ko9Var) {
        vp9 vp9Var = this.Z;
        boolean o = vp9Var.o(characterStyle, ko9Var);
        Rect rect = this.b;
        if (o) {
            ko9Var.e = (k0(vp9Var) + rect.left) - vp9Var.f;
            ko9Var.f = i + rect.top;
            return true;
        }
        vp9 vp9Var2 = this.a0;
        if (vp9Var2 != null && vp9Var2.o(characterStyle, ko9Var)) {
            ko9Var.e = (k0(vp9Var2) + rect.left) - vp9Var2.f;
            int i2 = i + rect.top;
            ko9Var.f = j0() + vp9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.c0;
    }
}
