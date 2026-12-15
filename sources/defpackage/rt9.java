package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class rt9 extends vs9 {
    public final yt9 Z;
    public final yt9 a0;
    public final yt9[] b0;
    public final boolean c0;

    public rt9(zt9 zt9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(zt9Var, rect, i);
        boolean z;
        yt9 yt9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        yt9 yt9Var2 = new yt9(zt9Var, spannableStringBuilder, this.c, alignment);
        this.Z = yt9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            yt9Var = new yt9(zt9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            yt9Var = null;
        }
        this.a0 = yt9Var;
        this.b0 = yt9Var == null ? new yt9[]{yt9Var2} : new yt9[]{yt9Var2, yt9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        yt9 yt9Var = this.a0;
        if (yt9Var != null) {
            i = yt9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        yt9 yt9Var = this.a0;
        if (yt9Var == null) {
            yt9Var = this.Z;
        }
        Rect rect = this.b;
        return yt9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.Z.r();
        yt9 yt9Var = this.a0;
        if (yt9Var != null) {
            i = yt9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final iwb[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
        yt9 yt9Var = this.a0;
        if (yt9Var != null) {
            yt9Var.k(this.Y);
        }
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
        yt9 yt9Var = this.a0;
        if (yt9Var != null) {
            yt9Var.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        yt9 yt9Var = this.Z;
        canvas.translate(k0(yt9Var), 0.0f);
        yt9Var.d(canvas, yt9Var.T);
        canvas.restore();
        yt9 yt9Var2 = this.a0;
        if (yt9Var2 != null) {
            canvas.save();
            canvas.translate(k0(yt9Var2), j0() + yt9Var.b.getHeight());
            yt9Var2.d(canvas, yt9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        yt9 yt9Var = this.Z;
        int height = yt9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(yt9Var);
        } else {
            yt9Var = this.a0;
            if (yt9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(yt9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = yt9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        yt9 yt9Var = this.Z;
        yt9Var.c = (k0(yt9Var) + i) - yt9Var.f;
        yt9Var.d = i2;
        yt9Var.e = i3;
        yt9 yt9Var2 = this.a0;
        if (yt9Var2 != null) {
            yt9Var2.c = (k0(yt9Var2) + i) - yt9Var2.f;
            yt9Var2.d = j0() + yt9Var.b.getHeight() + i2;
            yt9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return bm.M(2.0f);
        }
        return 0;
    }

    public final int k0(yt9 yt9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        zt9 zt9Var = this.a;
        if (z) {
            M = (((zt9Var.C + zt9Var.T) - zt9Var.S) - yt9Var.r()) / 2;
            r = rect.left;
        } else if (!zt9Var.H()) {
            return 0;
        } else {
            M = (((zt9Var.C + zt9Var.T) - bm.M(14.0f)) - rect.right) - rect.left;
            r = yt9Var.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        vs9.n(spannableStringBuilder, null, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, ns9 ns9Var) {
        yt9 yt9Var = this.Z;
        boolean o = yt9Var.o(characterStyle, ns9Var);
        Rect rect = this.b;
        if (o) {
            ns9Var.e = (k0(yt9Var) + rect.left) - yt9Var.f;
            ns9Var.f = i + rect.top;
            return true;
        }
        yt9 yt9Var2 = this.a0;
        if (yt9Var2 != null && yt9Var2.o(characterStyle, ns9Var)) {
            ns9Var.e = (k0(yt9Var2) + rect.left) - yt9Var2.f;
            int i2 = i + rect.top;
            ns9Var.f = j0() + yt9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.c0;
    }
}
