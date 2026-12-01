package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class tp9 extends xo9 {
    public final aq9 Z;
    public final aq9 a0;
    public final aq9[] b0;
    public final boolean c0;

    public tp9(bq9 bq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(bq9Var, rect, i);
        boolean z;
        aq9 aq9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        aq9 aq9Var2 = new aq9(bq9Var, spannableStringBuilder, this.c, alignment);
        this.Z = aq9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            aq9Var = new aq9(bq9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            aq9Var = null;
        }
        this.a0 = aq9Var;
        this.b0 = aq9Var == null ? new aq9[]{aq9Var2} : new aq9[]{aq9Var2, aq9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        aq9 aq9Var = this.a0;
        if (aq9Var != null) {
            i = aq9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        aq9 aq9Var = this.a0;
        if (aq9Var == null) {
            aq9Var = this.Z;
        }
        Rect rect = this.b;
        return aq9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.Z.r();
        aq9 aq9Var = this.a0;
        if (aq9Var != null) {
            i = aq9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final qrb[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
        aq9 aq9Var = this.a0;
        if (aq9Var != null) {
            aq9Var.k(this.Y);
        }
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
        aq9 aq9Var = this.a0;
        if (aq9Var != null) {
            aq9Var.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        aq9 aq9Var = this.Z;
        canvas.translate(k0(aq9Var), 0.0f);
        aq9Var.d(canvas, aq9Var.T);
        canvas.restore();
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null) {
            canvas.save();
            canvas.translate(k0(aq9Var2), j0() + aq9Var.b.getHeight());
            aq9Var2.d(canvas, aq9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        aq9 aq9Var = this.Z;
        int height = aq9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(aq9Var);
        } else {
            aq9Var = this.a0;
            if (aq9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(aq9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = aq9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        aq9 aq9Var = this.Z;
        aq9Var.c = (k0(aq9Var) + i) - aq9Var.f;
        aq9Var.d = i2;
        aq9Var.e = i3;
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null) {
            aq9Var2.c = (k0(aq9Var2) + i) - aq9Var2.f;
            aq9Var2.d = j0() + aq9Var.b.getHeight() + i2;
            aq9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return gl.M(2.0f);
        }
        return 0;
    }

    public final int k0(aq9 aq9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        bq9 bq9Var = this.a;
        if (z) {
            M = (((bq9Var.C + bq9Var.T) - bq9Var.S) - aq9Var.r()) / 2;
            r = rect.left;
        } else if (!bq9Var.H()) {
            return 0;
        } else {
            M = (((bq9Var.C + bq9Var.T) - gl.M(14.0f)) - rect.right) - rect.left;
            r = aq9Var.r();
        }
        return M - r;
    }

    @Override
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        xo9.n(spannableStringBuilder, null, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, po9 po9Var) {
        aq9 aq9Var = this.Z;
        boolean o = aq9Var.o(characterStyle, po9Var);
        Rect rect = this.b;
        if (o) {
            po9Var.e = (k0(aq9Var) + rect.left) - aq9Var.f;
            po9Var.f = i + rect.top;
            return true;
        }
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null && aq9Var2.o(characterStyle, po9Var)) {
            po9Var.e = (k0(aq9Var2) + rect.left) - aq9Var2.f;
            int i2 = i + rect.top;
            po9Var.f = j0() + aq9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.c0;
    }
}
