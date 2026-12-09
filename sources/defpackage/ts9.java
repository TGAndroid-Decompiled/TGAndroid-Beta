package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class ts9 extends xr9 {
    public final at9 Z;
    public final at9 a0;
    public final at9[] b0;
    public final boolean c0;

    public ts9(bt9 bt9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(bt9Var, rect, i);
        boolean z;
        at9 at9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        at9 at9Var2 = new at9(bt9Var, spannableStringBuilder, this.c, alignment);
        this.Z = at9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            at9Var = new at9(bt9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            at9Var = null;
        }
        this.a0 = at9Var;
        this.b0 = at9Var == null ? new at9[]{at9Var2} : new at9[]{at9Var2, at9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        at9 at9Var = this.a0;
        if (at9Var != null) {
            i = at9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        at9 at9Var = this.a0;
        if (at9Var == null) {
            at9Var = this.Z;
        }
        Rect rect = this.b;
        return at9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.Z.r();
        at9 at9Var = this.a0;
        if (at9Var != null) {
            i = at9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final zub[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
        at9 at9Var = this.a0;
        if (at9Var != null) {
            at9Var.k(this.Y);
        }
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
        at9 at9Var = this.a0;
        if (at9Var != null) {
            at9Var.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        at9 at9Var = this.Z;
        canvas.translate(k0(at9Var), 0.0f);
        at9Var.d(canvas, at9Var.T);
        canvas.restore();
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            canvas.save();
            canvas.translate(k0(at9Var2), j0() + at9Var.b.getHeight());
            at9Var2.d(canvas, at9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        at9 at9Var = this.Z;
        int height = at9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(at9Var);
        } else {
            at9Var = this.a0;
            if (at9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(at9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = at9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        at9 at9Var = this.Z;
        at9Var.c = (k0(at9Var) + i) - at9Var.f;
        at9Var.d = i2;
        at9Var.e = i3;
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            at9Var2.c = (k0(at9Var2) + i) - at9Var2.f;
            at9Var2.d = j0() + at9Var.b.getHeight() + i2;
            at9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return bm.M(2.0f);
        }
        return 0;
    }

    public final int k0(at9 at9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        bt9 bt9Var = this.a;
        if (z) {
            M = (((bt9Var.C + bt9Var.T) - bt9Var.S) - at9Var.r()) / 2;
            r = rect.left;
        } else if (!bt9Var.H()) {
            return 0;
        } else {
            M = (((bt9Var.C + bt9Var.T) - bm.M(14.0f)) - rect.right) - rect.left;
            r = at9Var.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        xr9.n(spannableStringBuilder, null, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, pr9 pr9Var) {
        at9 at9Var = this.Z;
        boolean o = at9Var.o(characterStyle, pr9Var);
        Rect rect = this.b;
        if (o) {
            pr9Var.e = (k0(at9Var) + rect.left) - at9Var.f;
            pr9Var.f = i + rect.top;
            return true;
        }
        at9 at9Var2 = this.a0;
        if (at9Var2 != null && at9Var2.o(characterStyle, pr9Var)) {
            pr9Var.e = (k0(at9Var2) + rect.left) - at9Var2.f;
            int i2 = i + rect.top;
            pr9Var.f = j0() + at9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.c0;
    }
}
