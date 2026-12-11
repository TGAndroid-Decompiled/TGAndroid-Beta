package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class ms9 extends qr9 {
    public final ts9 Z;
    public final ts9 a0;
    public final ts9[] b0;
    public final boolean c0;

    public ms9(us9 us9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(us9Var, rect, i);
        boolean z;
        ts9 ts9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        ts9 ts9Var2 = new ts9(us9Var, spannableStringBuilder, this.c, alignment);
        this.Z = ts9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            ts9Var = new ts9(us9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            ts9Var = null;
        }
        this.a0 = ts9Var;
        this.b0 = ts9Var == null ? new ts9[]{ts9Var2} : new ts9[]{ts9Var2, ts9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        ts9 ts9Var = this.a0;
        if (ts9Var != null) {
            i = ts9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        ts9 ts9Var = this.a0;
        if (ts9Var == null) {
            ts9Var = this.Z;
        }
        Rect rect = this.b;
        return ts9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.Z.r();
        ts9 ts9Var = this.a0;
        if (ts9Var != null) {
            i = ts9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final vub[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
        ts9 ts9Var = this.a0;
        if (ts9Var != null) {
            ts9Var.k(this.Y);
        }
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
        ts9 ts9Var = this.a0;
        if (ts9Var != null) {
            ts9Var.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        ts9 ts9Var = this.Z;
        canvas.translate(k0(ts9Var), 0.0f);
        ts9Var.d(canvas, ts9Var.T);
        canvas.restore();
        ts9 ts9Var2 = this.a0;
        if (ts9Var2 != null) {
            canvas.save();
            canvas.translate(k0(ts9Var2), j0() + ts9Var.b.getHeight());
            ts9Var2.d(canvas, ts9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        ts9 ts9Var = this.Z;
        int height = ts9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(ts9Var);
        } else {
            ts9Var = this.a0;
            if (ts9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(ts9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = ts9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        ts9 ts9Var = this.Z;
        ts9Var.c = (k0(ts9Var) + i) - ts9Var.f;
        ts9Var.d = i2;
        ts9Var.e = i3;
        ts9 ts9Var2 = this.a0;
        if (ts9Var2 != null) {
            ts9Var2.c = (k0(ts9Var2) + i) - ts9Var2.f;
            ts9Var2.d = j0() + ts9Var.b.getHeight() + i2;
            ts9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return am.M(2.0f);
        }
        return 0;
    }

    public final int k0(ts9 ts9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        us9 us9Var = this.a;
        if (z) {
            M = (((us9Var.C + us9Var.T) - us9Var.S) - ts9Var.r()) / 2;
            r = rect.left;
        } else if (!us9Var.H()) {
            return 0;
        } else {
            M = (((us9Var.C + us9Var.T) - am.M(14.0f)) - rect.right) - rect.left;
            r = ts9Var.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        qr9.n(spannableStringBuilder, null, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, ir9 ir9Var) {
        ts9 ts9Var = this.Z;
        boolean o = ts9Var.o(characterStyle, ir9Var);
        Rect rect = this.b;
        if (o) {
            ir9Var.e = (k0(ts9Var) + rect.left) - ts9Var.f;
            ir9Var.f = i + rect.top;
            return true;
        }
        ts9 ts9Var2 = this.a0;
        if (ts9Var2 != null && ts9Var2.o(characterStyle, ir9Var)) {
            ir9Var.e = (k0(ts9Var2) + rect.left) - ts9Var2.f;
            int i2 = i + rect.top;
            ir9Var.f = j0() + ts9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.c0;
    }
}
