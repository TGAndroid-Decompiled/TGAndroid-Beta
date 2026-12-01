package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class bp9 extends xo9 {
    public final aq9 Z;
    public final aq9 a0;
    public final boolean b0;
    public final qrb[] c0;

    public bp9(bq9 bq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(bq9Var, rect, i);
        aq9 aq9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            aq9Var = new aq9(bq9Var, spannableStringBuilder, this.c);
        } else {
            aq9Var = null;
        }
        this.Z = aq9Var;
        aq9 aq9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new aq9(bq9Var, spannableStringBuilder2, this.c);
        this.a0 = aq9Var2;
        this.b0 = bq9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (aq9Var != null) {
            arrayList.add(aq9Var);
        }
        if (aq9Var2 != null) {
            arrayList.add(aq9Var2);
        }
        this.c0 = (qrb[]) arrayList.toArray(new qrb[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        aq9 aq9Var = this.Z;
        if (aq9Var != null) {
            i = aq9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null) {
            i3 = aq9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        aq9 aq9Var = this.a0;
        if (aq9Var != null) {
            i = aq9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            aq9 aq9Var2 = this.Z;
            if (aq9Var2 != null) {
                return aq9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        aq9 aq9Var = this.Z;
        if (aq9Var != null) {
            i = Math.max(0, aq9Var.r());
        }
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null) {
            i = Math.max(i, aq9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final qrb[] M() {
        return this.c0;
    }

    @Override
    public final void U() {
        aq9 aq9Var = this.Z;
        if (aq9Var != null) {
            aq9Var.k(this.Y);
        }
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null) {
            aq9Var2.k(this.Y);
        }
    }

    @Override
    public final void W() {
        aq9 aq9Var = this.Z;
        if (aq9Var != null) {
            aq9Var.h(this.Y);
        }
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null) {
            aq9Var2.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        aq9 aq9Var = this.Z;
        if (aq9Var != null) {
            aq9Var.d(canvas, aq9Var.T);
        }
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (aq9Var != null) {
                i = aq9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            aq9Var2.d(canvas, aq9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        aq9 aq9Var = this.Z;
        if (aq9Var != null) {
            i = aq9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (aq9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = aq9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = aq9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.V = i;
        this.W = i2;
        this.X = i3;
        aq9 aq9Var = this.Z;
        if (aq9Var != null) {
            aq9Var.c = i - aq9Var.f;
            aq9Var.d = i2;
            aq9Var.e = i3;
        }
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null) {
            aq9Var2.c = (j0() + i) - aq9Var2.f;
            if (aq9Var != null) {
                i4 = aq9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            aq9Var2.d = k0() + i4 + i2;
            aq9Var2.e = i3;
        }
    }

    public final int j0() {
        aq9 aq9Var = this.a0;
        if (aq9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - aq9Var.r());
    }

    public final int k0() {
        if (this.Z != null && this.a0 != null) {
            return gl.M(4.0f);
        }
        return 0;
    }

    @Override
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        xo9.n(spannableStringBuilder, this.Z, null);
        aq9 aq9Var = this.a0;
        if (aq9Var != null && (staticLayout = aq9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
