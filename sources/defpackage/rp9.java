package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class rp9 extends np9 {
    public final qq9 Z;
    public final qq9 a0;
    public final boolean b0;
    public final jsb[] c0;

    public rp9(rq9 rq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(rq9Var, rect, i);
        qq9 qq9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            qq9Var = new qq9(rq9Var, spannableStringBuilder, this.c);
        } else {
            qq9Var = null;
        }
        this.Z = qq9Var;
        qq9 qq9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new qq9(rq9Var, spannableStringBuilder2, this.c);
        this.a0 = qq9Var2;
        this.b0 = rq9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (qq9Var != null) {
            arrayList.add(qq9Var);
        }
        if (qq9Var2 != null) {
            arrayList.add(qq9Var2);
        }
        this.c0 = (jsb[]) arrayList.toArray(new jsb[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        qq9 qq9Var = this.Z;
        if (qq9Var != null) {
            i = qq9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null) {
            i3 = qq9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        qq9 qq9Var = this.a0;
        if (qq9Var != null) {
            i = qq9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            qq9 qq9Var2 = this.Z;
            if (qq9Var2 != null) {
                return qq9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        qq9 qq9Var = this.Z;
        if (qq9Var != null) {
            i = Math.max(0, qq9Var.r());
        }
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null) {
            i = Math.max(i, qq9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final jsb[] M() {
        return this.c0;
    }

    @Override
    public final void U() {
        qq9 qq9Var = this.Z;
        if (qq9Var != null) {
            qq9Var.k(this.Y);
        }
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null) {
            qq9Var2.k(this.Y);
        }
    }

    @Override
    public final void W() {
        qq9 qq9Var = this.Z;
        if (qq9Var != null) {
            qq9Var.h(this.Y);
        }
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null) {
            qq9Var2.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        qq9 qq9Var = this.Z;
        if (qq9Var != null) {
            qq9Var.d(canvas, qq9Var.T);
        }
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (qq9Var != null) {
                i = qq9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            qq9Var2.d(canvas, qq9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        qq9 qq9Var = this.Z;
        if (qq9Var != null) {
            i = qq9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (qq9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = qq9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = qq9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.V = i;
        this.W = i2;
        this.X = i3;
        qq9 qq9Var = this.Z;
        if (qq9Var != null) {
            qq9Var.c = i - qq9Var.f;
            qq9Var.d = i2;
            qq9Var.e = i3;
        }
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null) {
            qq9Var2.c = (j0() + i) - qq9Var2.f;
            if (qq9Var != null) {
                i4 = qq9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            qq9Var2.d = k0() + i4 + i2;
            qq9Var2.e = i3;
        }
    }

    public final int j0() {
        qq9 qq9Var = this.a0;
        if (qq9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - qq9Var.r());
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
        np9.n(spannableStringBuilder, this.Z, null);
        qq9 qq9Var = this.a0;
        if (qq9Var != null && (staticLayout = qq9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
