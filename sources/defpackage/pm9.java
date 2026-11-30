package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class pm9 extends lm9 {
    public final on9 X;
    public final on9 Y;
    public final boolean Z;
    public final apb[] a0;

    public pm9(pn9 pn9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(pn9Var, rect, i);
        on9 on9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            on9Var = new on9(pn9Var, spannableStringBuilder, this.c);
        } else {
            on9Var = null;
        }
        this.X = on9Var;
        on9 on9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new on9(pn9Var, spannableStringBuilder2, this.c);
        this.Y = on9Var2;
        this.Z = pn9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (on9Var != null) {
            arrayList.add(on9Var);
        }
        if (on9Var2 != null) {
            arrayList.add(on9Var2);
        }
        this.a0 = (apb[]) arrayList.toArray(new apb[0]);
    }

    @Override
    public final int H() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        on9 on9Var = this.X;
        if (on9Var != null) {
            i = on9Var.b.getHeight();
        } else {
            i = 0;
        }
        int i0 = i0() + i + i2;
        on9 on9Var2 = this.Y;
        if (on9Var2 != null) {
            i3 = on9Var2.b.getHeight();
        }
        return i0 + i3 + rect.bottom;
    }

    @Override
    public final int I() {
        int i;
        int i2;
        Rect rect = this.b;
        on9 on9Var = this.Y;
        if (on9Var != null) {
            i = on9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            on9 on9Var2 = this.X;
            if (on9Var2 != null) {
                return on9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int J() {
        int i = 0;
        on9 on9Var = this.X;
        if (on9Var != null) {
            i = Math.max(0, on9Var.r());
        }
        on9 on9Var2 = this.Y;
        if (on9Var2 != null) {
            i = Math.max(i, on9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final apb[] K() {
        return this.a0;
    }

    @Override
    public final void S() {
        on9 on9Var = this.X;
        if (on9Var != null) {
            on9Var.i(this.W);
        }
        on9 on9Var2 = this.Y;
        if (on9Var2 != null) {
            on9Var2.i(this.W);
        }
    }

    @Override
    public final void U() {
        on9 on9Var = this.X;
        if (on9Var != null) {
            on9Var.f(this.W);
        }
        on9 on9Var2 = this.Y;
        if (on9Var2 != null) {
            on9Var2.f(this.W);
        }
    }

    @Override
    public final void V(Canvas canvas) {
        int i;
        on9 on9Var = this.X;
        if (on9Var != null) {
            on9Var.d(canvas, on9Var.T);
        }
        on9 on9Var2 = this.Y;
        if (on9Var2 != null) {
            canvas.save();
            float h0 = h0();
            if (on9Var != null) {
                i = on9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(h0, i0() + i);
            on9Var2.d(canvas, on9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        on9 on9Var = this.X;
        if (on9Var != null) {
            i = on9Var.b.getHeight();
        } else {
            i = 0;
        }
        int i0 = i0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (on9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = on9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        on9 on9Var2 = this.Y;
        if (on9Var2 == null || f < i + i0) {
            return false;
        }
        int h0 = h0();
        motionEvent.offsetLocation(-h0, -i2);
        boolean t2 = on9Var2.t(motionEvent);
        motionEvent.offsetLocation(h0, i3 + i + i0);
        return t2;
    }

    @Override
    public final void Y(int i, int i2, int i3) {
        int i4;
        this.T = i;
        this.U = i2;
        this.V = i3;
        on9 on9Var = this.X;
        if (on9Var != null) {
            on9Var.c = i - on9Var.f;
            on9Var.d = i2;
            on9Var.e = i3;
        }
        on9 on9Var2 = this.Y;
        if (on9Var2 != null) {
            on9Var2.c = (h0() + i) - on9Var2.f;
            if (on9Var != null) {
                i4 = on9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            on9Var2.d = i0() + i4 + i2;
            on9Var2.e = i3;
        }
    }

    public final int h0() {
        on9 on9Var = this.Y;
        if (on9Var == null || !this.Z) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - on9Var.r());
    }

    public final int i0() {
        if (this.X != null && this.Y != null) {
            return gl.M(4.0f);
        }
        return 0;
    }

    @Override
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        lm9.k(spannableStringBuilder, this.X, null);
        on9 on9Var = this.Y;
        if (on9Var != null && (staticLayout = on9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(staticLayout.getText());
        }
    }

    @Override
    public final boolean u() {
        return false;
    }
}
