package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class ut9 extends ys9 {
    public final bu9 Z;
    public final bu9 a0;
    public final bu9[] b0;
    public final boolean c0;

    public ut9(cu9 cu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(cu9Var, rect, i);
        boolean z;
        bu9 bu9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        bu9 bu9Var2 = new bu9(cu9Var, spannableStringBuilder, this.c, alignment);
        this.Z = bu9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            bu9Var = new bu9(cu9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            bu9Var = null;
        }
        this.a0 = bu9Var;
        this.b0 = bu9Var == null ? new bu9[]{bu9Var2} : new bu9[]{bu9Var2, bu9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        bu9 bu9Var = this.a0;
        if (bu9Var != null) {
            i = bu9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        bu9 bu9Var = this.a0;
        if (bu9Var == null) {
            bu9Var = this.Z;
        }
        Rect rect = this.b;
        return bu9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.Z.r();
        bu9 bu9Var = this.a0;
        if (bu9Var != null) {
            i = bu9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final pwb[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
        bu9 bu9Var = this.a0;
        if (bu9Var != null) {
            bu9Var.k(this.Y);
        }
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
        bu9 bu9Var = this.a0;
        if (bu9Var != null) {
            bu9Var.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        bu9 bu9Var = this.Z;
        canvas.translate(k0(bu9Var), 0.0f);
        bu9Var.d(canvas, bu9Var.T);
        canvas.restore();
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null) {
            canvas.save();
            canvas.translate(k0(bu9Var2), j0() + bu9Var.b.getHeight());
            bu9Var2.d(canvas, bu9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        bu9 bu9Var = this.Z;
        int height = bu9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(bu9Var);
        } else {
            bu9Var = this.a0;
            if (bu9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(bu9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = bu9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        bu9 bu9Var = this.Z;
        bu9Var.c = (k0(bu9Var) + i) - bu9Var.f;
        bu9Var.d = i2;
        bu9Var.e = i3;
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null) {
            bu9Var2.c = (k0(bu9Var2) + i) - bu9Var2.f;
            bu9Var2.d = j0() + bu9Var.b.getHeight() + i2;
            bu9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return bm.M(2.0f);
        }
        return 0;
    }

    public final int k0(bu9 bu9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        cu9 cu9Var = this.a;
        if (z) {
            M = (((cu9Var.C + cu9Var.T) - cu9Var.S) - bu9Var.r()) / 2;
            r = rect.left;
        } else if (!cu9Var.H()) {
            return 0;
        } else {
            M = (((cu9Var.C + cu9Var.T) - bm.M(14.0f)) - rect.right) - rect.left;
            r = bu9Var.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        ys9.n(spannableStringBuilder, null, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, qs9 qs9Var) {
        bu9 bu9Var = this.Z;
        boolean o = bu9Var.o(characterStyle, qs9Var);
        Rect rect = this.b;
        if (o) {
            qs9Var.e = (k0(bu9Var) + rect.left) - bu9Var.f;
            qs9Var.f = i + rect.top;
            return true;
        }
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null && bu9Var2.o(characterStyle, qs9Var)) {
            qs9Var.e = (k0(bu9Var2) + rect.left) - bu9Var2.f;
            int i2 = i + rect.top;
            qs9Var.f = j0() + bu9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.c0;
    }
}
