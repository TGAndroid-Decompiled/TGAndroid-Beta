package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class ct9 extends ys9 {
    public final bu9 Z;
    public final bu9 a0;
    public final boolean b0;
    public final pwb[] c0;

    public ct9(cu9 cu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(cu9Var, rect, i);
        bu9 bu9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            bu9Var = new bu9(cu9Var, spannableStringBuilder, this.c);
        } else {
            bu9Var = null;
        }
        this.Z = bu9Var;
        bu9 bu9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new bu9(cu9Var, spannableStringBuilder2, this.c);
        this.a0 = bu9Var2;
        this.b0 = cu9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (bu9Var != null) {
            arrayList.add(bu9Var);
        }
        if (bu9Var2 != null) {
            arrayList.add(bu9Var2);
        }
        this.c0 = (pwb[]) arrayList.toArray(new pwb[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        bu9 bu9Var = this.Z;
        if (bu9Var != null) {
            i = bu9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null) {
            i3 = bu9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        bu9 bu9Var = this.a0;
        if (bu9Var != null) {
            i = bu9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            bu9 bu9Var2 = this.Z;
            if (bu9Var2 != null) {
                return bu9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        bu9 bu9Var = this.Z;
        if (bu9Var != null) {
            i = Math.max(0, bu9Var.r());
        }
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null) {
            i = Math.max(i, bu9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final pwb[] M() {
        return this.c0;
    }

    @Override
    public final void U() {
        bu9 bu9Var = this.Z;
        if (bu9Var != null) {
            bu9Var.k(this.Y);
        }
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null) {
            bu9Var2.k(this.Y);
        }
    }

    @Override
    public final void W() {
        bu9 bu9Var = this.Z;
        if (bu9Var != null) {
            bu9Var.h(this.Y);
        }
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null) {
            bu9Var2.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        bu9 bu9Var = this.Z;
        if (bu9Var != null) {
            bu9Var.d(canvas, bu9Var.T);
        }
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (bu9Var != null) {
                i = bu9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            bu9Var2.d(canvas, bu9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        bu9 bu9Var = this.Z;
        if (bu9Var != null) {
            i = bu9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (bu9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = bu9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = bu9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.V = i;
        this.W = i2;
        this.X = i3;
        bu9 bu9Var = this.Z;
        if (bu9Var != null) {
            bu9Var.c = i - bu9Var.f;
            bu9Var.d = i2;
            bu9Var.e = i3;
        }
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null) {
            bu9Var2.c = (j0() + i) - bu9Var2.f;
            if (bu9Var != null) {
                i4 = bu9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            bu9Var2.d = k0() + i4 + i2;
            bu9Var2.e = i3;
        }
    }

    public final int j0() {
        bu9 bu9Var = this.a0;
        if (bu9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - bu9Var.r());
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
        ys9.n(spannableStringBuilder, this.Z, null);
        bu9 bu9Var = this.a0;
        if (bu9Var != null && (staticLayout = bu9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
