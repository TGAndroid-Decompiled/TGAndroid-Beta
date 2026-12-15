package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class vt9 extends zs9 {
    public final cu9 Z;
    public final cu9 a0;
    public final cu9[] b0;
    public final boolean c0;

    public vt9(du9 du9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(du9Var, rect, i);
        boolean z;
        cu9 cu9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        cu9 cu9Var2 = new cu9(du9Var, spannableStringBuilder, this.c, alignment);
        this.Z = cu9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            cu9Var = new cu9(du9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            cu9Var = null;
        }
        this.a0 = cu9Var;
        this.b0 = cu9Var == null ? new cu9[]{cu9Var2} : new cu9[]{cu9Var2, cu9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        cu9 cu9Var = this.a0;
        if (cu9Var != null) {
            i = cu9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        cu9 cu9Var = this.a0;
        if (cu9Var == null) {
            cu9Var = this.Z;
        }
        Rect rect = this.b;
        return cu9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.Z.r();
        cu9 cu9Var = this.a0;
        if (cu9Var != null) {
            i = cu9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final rwb[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
        cu9 cu9Var = this.a0;
        if (cu9Var != null) {
            cu9Var.k(this.Y);
        }
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
        cu9 cu9Var = this.a0;
        if (cu9Var != null) {
            cu9Var.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        cu9 cu9Var = this.Z;
        canvas.translate(k0(cu9Var), 0.0f);
        cu9Var.d(canvas, cu9Var.T);
        canvas.restore();
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            canvas.save();
            canvas.translate(k0(cu9Var2), j0() + cu9Var.b.getHeight());
            cu9Var2.d(canvas, cu9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        cu9 cu9Var = this.Z;
        int height = cu9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(cu9Var);
        } else {
            cu9Var = this.a0;
            if (cu9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(cu9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = cu9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        cu9 cu9Var = this.Z;
        cu9Var.c = (k0(cu9Var) + i) - cu9Var.f;
        cu9Var.d = i2;
        cu9Var.e = i3;
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            cu9Var2.c = (k0(cu9Var2) + i) - cu9Var2.f;
            cu9Var2.d = j0() + cu9Var.b.getHeight() + i2;
            cu9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return bm.M(2.0f);
        }
        return 0;
    }

    public final int k0(cu9 cu9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        du9 du9Var = this.a;
        if (z) {
            M = (((du9Var.C + du9Var.T) - du9Var.S) - cu9Var.r()) / 2;
            r = rect.left;
        } else if (!du9Var.H()) {
            return 0;
        } else {
            M = (((du9Var.C + du9Var.T) - bm.M(14.0f)) - rect.right) - rect.left;
            r = cu9Var.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        zs9.n(spannableStringBuilder, null, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, rs9 rs9Var) {
        cu9 cu9Var = this.Z;
        boolean o = cu9Var.o(characterStyle, rs9Var);
        Rect rect = this.b;
        if (o) {
            rs9Var.e = (k0(cu9Var) + rect.left) - cu9Var.f;
            rs9Var.f = i + rect.top;
            return true;
        }
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null && cu9Var2.o(characterStyle, rs9Var)) {
            rs9Var.e = (k0(cu9Var2) + rect.left) - cu9Var2.f;
            int i2 = i + rect.top;
            rs9Var.f = j0() + cu9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.c0;
    }
}
