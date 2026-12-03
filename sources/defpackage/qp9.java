package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class qp9 extends mp9 {
    public final pq9 Z;
    public final pq9 a0;
    public final boolean b0;
    public final isb[] c0;

    public qp9(qq9 qq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(qq9Var, rect, i);
        pq9 pq9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            pq9Var = new pq9(qq9Var, spannableStringBuilder, this.c);
        } else {
            pq9Var = null;
        }
        this.Z = pq9Var;
        pq9 pq9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new pq9(qq9Var, spannableStringBuilder2, this.c);
        this.a0 = pq9Var2;
        this.b0 = qq9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (pq9Var != null) {
            arrayList.add(pq9Var);
        }
        if (pq9Var2 != null) {
            arrayList.add(pq9Var2);
        }
        this.c0 = (isb[]) arrayList.toArray(new isb[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        pq9 pq9Var = this.Z;
        if (pq9Var != null) {
            i = pq9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            i3 = pq9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        pq9 pq9Var = this.a0;
        if (pq9Var != null) {
            i = pq9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            pq9 pq9Var2 = this.Z;
            if (pq9Var2 != null) {
                return pq9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        pq9 pq9Var = this.Z;
        if (pq9Var != null) {
            i = Math.max(0, pq9Var.r());
        }
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            i = Math.max(i, pq9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final isb[] M() {
        return this.c0;
    }

    @Override
    public final void U() {
        pq9 pq9Var = this.Z;
        if (pq9Var != null) {
            pq9Var.k(this.Y);
        }
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            pq9Var2.k(this.Y);
        }
    }

    @Override
    public final void W() {
        pq9 pq9Var = this.Z;
        if (pq9Var != null) {
            pq9Var.h(this.Y);
        }
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            pq9Var2.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        pq9 pq9Var = this.Z;
        if (pq9Var != null) {
            pq9Var.d(canvas, pq9Var.T);
        }
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (pq9Var != null) {
                i = pq9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            pq9Var2.d(canvas, pq9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        pq9 pq9Var = this.Z;
        if (pq9Var != null) {
            i = pq9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (pq9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = pq9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = pq9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.V = i;
        this.W = i2;
        this.X = i3;
        pq9 pq9Var = this.Z;
        if (pq9Var != null) {
            pq9Var.c = i - pq9Var.f;
            pq9Var.d = i2;
            pq9Var.e = i3;
        }
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            pq9Var2.c = (j0() + i) - pq9Var2.f;
            if (pq9Var != null) {
                i4 = pq9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            pq9Var2.d = k0() + i4 + i2;
            pq9Var2.e = i3;
        }
    }

    public final int j0() {
        pq9 pq9Var = this.a0;
        if (pq9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - pq9Var.r());
    }

    public final int k0() {
        if (this.Z != null && this.a0 != null) {
            return ol.M(4.0f);
        }
        return 0;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        mp9.n(spannableStringBuilder, this.Z, null);
        pq9 pq9Var = this.a0;
        if (pq9Var != null && (staticLayout = pq9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
