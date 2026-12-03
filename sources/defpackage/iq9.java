package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class iq9 extends mp9 {
    public final pq9 Z;
    public final pq9 a0;
    public final pq9[] b0;
    public final boolean c0;

    public iq9(qq9 qq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(qq9Var, rect, i);
        boolean z;
        pq9 pq9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        pq9 pq9Var2 = new pq9(qq9Var, spannableStringBuilder, this.c, alignment);
        this.Z = pq9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            pq9Var = new pq9(qq9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            pq9Var = null;
        }
        this.a0 = pq9Var;
        this.b0 = pq9Var == null ? new pq9[]{pq9Var2} : new pq9[]{pq9Var2, pq9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        pq9 pq9Var = this.a0;
        if (pq9Var != null) {
            i = pq9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        pq9 pq9Var = this.a0;
        if (pq9Var == null) {
            pq9Var = this.Z;
        }
        Rect rect = this.b;
        return pq9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.Z.r();
        pq9 pq9Var = this.a0;
        if (pq9Var != null) {
            i = pq9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final isb[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
        pq9 pq9Var = this.a0;
        if (pq9Var != null) {
            pq9Var.k(this.Y);
        }
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
        pq9 pq9Var = this.a0;
        if (pq9Var != null) {
            pq9Var.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        pq9 pq9Var = this.Z;
        canvas.translate(k0(pq9Var), 0.0f);
        pq9Var.d(canvas, pq9Var.T);
        canvas.restore();
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            canvas.save();
            canvas.translate(k0(pq9Var2), j0() + pq9Var.b.getHeight());
            pq9Var2.d(canvas, pq9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        pq9 pq9Var = this.Z;
        int height = pq9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(pq9Var);
        } else {
            pq9Var = this.a0;
            if (pq9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(pq9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = pq9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        pq9 pq9Var = this.Z;
        pq9Var.c = (k0(pq9Var) + i) - pq9Var.f;
        pq9Var.d = i2;
        pq9Var.e = i3;
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            pq9Var2.c = (k0(pq9Var2) + i) - pq9Var2.f;
            pq9Var2.d = j0() + pq9Var.b.getHeight() + i2;
            pq9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return ol.M(2.0f);
        }
        return 0;
    }

    public final int k0(pq9 pq9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        qq9 qq9Var = this.a;
        if (z) {
            M = (((qq9Var.C + qq9Var.T) - qq9Var.S) - pq9Var.r()) / 2;
            r = rect.left;
        } else if (!qq9Var.H()) {
            return 0;
        } else {
            M = (((qq9Var.C + qq9Var.T) - ol.M(14.0f)) - rect.right) - rect.left;
            r = pq9Var.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        mp9.n(spannableStringBuilder, null, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, ep9 ep9Var) {
        pq9 pq9Var = this.Z;
        boolean o = pq9Var.o(characterStyle, ep9Var);
        Rect rect = this.b;
        if (o) {
            ep9Var.e = (k0(pq9Var) + rect.left) - pq9Var.f;
            ep9Var.f = i + rect.top;
            return true;
        }
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null && pq9Var2.o(characterStyle, ep9Var)) {
            ep9Var.e = (k0(pq9Var2) + rect.left) - pq9Var2.f;
            int i2 = i + rect.top;
            ep9Var.f = j0() + pq9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.c0;
    }
}
