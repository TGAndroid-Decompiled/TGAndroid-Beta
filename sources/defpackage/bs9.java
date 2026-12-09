package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class bs9 extends xr9 {
    public final at9 Z;
    public final at9 a0;
    public final boolean b0;
    public final zub[] c0;

    public bs9(bt9 bt9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(bt9Var, rect, i);
        at9 at9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            at9Var = new at9(bt9Var, spannableStringBuilder, this.c);
        } else {
            at9Var = null;
        }
        this.Z = at9Var;
        at9 at9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new at9(bt9Var, spannableStringBuilder2, this.c);
        this.a0 = at9Var2;
        this.b0 = bt9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (at9Var != null) {
            arrayList.add(at9Var);
        }
        if (at9Var2 != null) {
            arrayList.add(at9Var2);
        }
        this.c0 = (zub[]) arrayList.toArray(new zub[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        at9 at9Var = this.Z;
        if (at9Var != null) {
            i = at9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            i3 = at9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        at9 at9Var = this.a0;
        if (at9Var != null) {
            i = at9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            at9 at9Var2 = this.Z;
            if (at9Var2 != null) {
                return at9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        at9 at9Var = this.Z;
        if (at9Var != null) {
            i = Math.max(0, at9Var.r());
        }
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            i = Math.max(i, at9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final zub[] M() {
        return this.c0;
    }

    @Override
    public final void U() {
        at9 at9Var = this.Z;
        if (at9Var != null) {
            at9Var.k(this.Y);
        }
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            at9Var2.k(this.Y);
        }
    }

    @Override
    public final void W() {
        at9 at9Var = this.Z;
        if (at9Var != null) {
            at9Var.h(this.Y);
        }
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            at9Var2.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        at9 at9Var = this.Z;
        if (at9Var != null) {
            at9Var.d(canvas, at9Var.T);
        }
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (at9Var != null) {
                i = at9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            at9Var2.d(canvas, at9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        at9 at9Var = this.Z;
        if (at9Var != null) {
            i = at9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (at9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = at9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        at9 at9Var2 = this.a0;
        if (at9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = at9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.V = i;
        this.W = i2;
        this.X = i3;
        at9 at9Var = this.Z;
        if (at9Var != null) {
            at9Var.c = i - at9Var.f;
            at9Var.d = i2;
            at9Var.e = i3;
        }
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            at9Var2.c = (j0() + i) - at9Var2.f;
            if (at9Var != null) {
                i4 = at9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            at9Var2.d = k0() + i4 + i2;
            at9Var2.e = i3;
        }
    }

    public final int j0() {
        at9 at9Var = this.a0;
        if (at9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - at9Var.r());
    }

    public final int k0() {
        if (this.Z != null && this.a0 != null) {
            return bm.M(4.0f);
        }
        return 0;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        xr9.n(spannableStringBuilder, this.Z, null);
        at9 at9Var = this.a0;
        if (at9Var != null && (staticLayout = at9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(staticLayout.getText());
        }
    }

    @Override
    public final boolean w() {
        return false;
    }
}
