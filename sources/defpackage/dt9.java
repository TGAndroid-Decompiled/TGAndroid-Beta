package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class dt9 extends zs9 {
    public final cu9 Z;
    public final cu9 a0;
    public final boolean b0;
    public final rwb[] c0;

    public dt9(du9 du9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(du9Var, rect, i);
        cu9 cu9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            cu9Var = new cu9(du9Var, spannableStringBuilder, this.c);
        } else {
            cu9Var = null;
        }
        this.Z = cu9Var;
        cu9 cu9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new cu9(du9Var, spannableStringBuilder2, this.c);
        this.a0 = cu9Var2;
        this.b0 = du9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (cu9Var != null) {
            arrayList.add(cu9Var);
        }
        if (cu9Var2 != null) {
            arrayList.add(cu9Var2);
        }
        this.c0 = (rwb[]) arrayList.toArray(new rwb[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        cu9 cu9Var = this.Z;
        if (cu9Var != null) {
            i = cu9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            i3 = cu9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        cu9 cu9Var = this.a0;
        if (cu9Var != null) {
            i = cu9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            cu9 cu9Var2 = this.Z;
            if (cu9Var2 != null) {
                return cu9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        cu9 cu9Var = this.Z;
        if (cu9Var != null) {
            i = Math.max(0, cu9Var.r());
        }
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            i = Math.max(i, cu9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final rwb[] M() {
        return this.c0;
    }

    @Override
    public final void U() {
        cu9 cu9Var = this.Z;
        if (cu9Var != null) {
            cu9Var.k(this.Y);
        }
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            cu9Var2.k(this.Y);
        }
    }

    @Override
    public final void W() {
        cu9 cu9Var = this.Z;
        if (cu9Var != null) {
            cu9Var.h(this.Y);
        }
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            cu9Var2.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        cu9 cu9Var = this.Z;
        if (cu9Var != null) {
            cu9Var.d(canvas, cu9Var.T);
        }
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (cu9Var != null) {
                i = cu9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            cu9Var2.d(canvas, cu9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        cu9 cu9Var = this.Z;
        if (cu9Var != null) {
            i = cu9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (cu9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = cu9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = cu9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.V = i;
        this.W = i2;
        this.X = i3;
        cu9 cu9Var = this.Z;
        if (cu9Var != null) {
            cu9Var.c = i - cu9Var.f;
            cu9Var.d = i2;
            cu9Var.e = i3;
        }
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            cu9Var2.c = (j0() + i) - cu9Var2.f;
            if (cu9Var != null) {
                i4 = cu9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            cu9Var2.d = k0() + i4 + i2;
            cu9Var2.e = i3;
        }
    }

    public final int j0() {
        cu9 cu9Var = this.a0;
        if (cu9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - cu9Var.r());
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
        zs9.n(spannableStringBuilder, this.Z, null);
        cu9 cu9Var = this.a0;
        if (cu9Var != null && (staticLayout = cu9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
