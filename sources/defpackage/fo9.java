package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class fo9 extends bo9 {
    public final ep9 c0;
    public final ep9 d0;
    public final boolean e0;
    public final kte[] f0;

    public fo9(fp9 fp9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(fp9Var, rect, i);
        ep9 ep9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            ep9Var = new ep9(fp9Var, spannableStringBuilder, this.c);
        } else {
            ep9Var = null;
        }
        this.c0 = ep9Var;
        ep9 ep9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new ep9(fp9Var, spannableStringBuilder2, this.c);
        this.d0 = ep9Var2;
        this.e0 = fp9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (ep9Var != null) {
            arrayList.add(ep9Var);
        }
        if (ep9Var2 != null) {
            arrayList.add(ep9Var2);
        }
        this.f0 = (kte[]) arrayList.toArray(new kte[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        ep9 ep9Var = this.c0;
        if (ep9Var != null) {
            i = ep9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        ep9 ep9Var2 = this.d0;
        if (ep9Var2 != null) {
            i3 = ep9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        ep9 ep9Var = this.d0;
        if (ep9Var != null) {
            i = ep9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            ep9 ep9Var2 = this.c0;
            if (ep9Var2 != null) {
                return ep9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        ep9 ep9Var = this.c0;
        if (ep9Var != null) {
            i = Math.max(0, ep9Var.r());
        }
        ep9 ep9Var2 = this.d0;
        if (ep9Var2 != null) {
            i = Math.max(i, ep9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final kte[] M() {
        return this.f0;
    }

    @Override
    public final void U() {
        ep9 ep9Var = this.c0;
        if (ep9Var != null) {
            ep9Var.k(this.b0);
        }
        ep9 ep9Var2 = this.d0;
        if (ep9Var2 != null) {
            ep9Var2.k(this.b0);
        }
    }

    @Override
    public final void W() {
        ep9 ep9Var = this.c0;
        if (ep9Var != null) {
            ep9Var.h(this.b0);
        }
        ep9 ep9Var2 = this.d0;
        if (ep9Var2 != null) {
            ep9Var2.h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        ep9 ep9Var = this.c0;
        if (ep9Var != null) {
            ep9Var.d(canvas, ep9Var.W);
        }
        ep9 ep9Var2 = this.d0;
        if (ep9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (ep9Var != null) {
                i = ep9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            ep9Var2.d(canvas, ep9Var2.W);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        ep9 ep9Var = this.c0;
        if (ep9Var != null) {
            i = ep9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (ep9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = ep9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        ep9 ep9Var2 = this.d0;
        if (ep9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = ep9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        ep9 ep9Var = this.c0;
        if (ep9Var != null) {
            ep9Var.c = i - ep9Var.f;
            ep9Var.d = i2;
            ep9Var.e = i3;
        }
        ep9 ep9Var2 = this.d0;
        if (ep9Var2 != null) {
            ep9Var2.c = (j0() + i) - ep9Var2.f;
            if (ep9Var != null) {
                i4 = ep9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            ep9Var2.d = k0() + i4 + i2;
            ep9Var2.e = i3;
        }
    }

    public final int j0() {
        ep9 ep9Var = this.d0;
        if (ep9Var == null || !this.e0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - ep9Var.r());
    }

    public final int k0() {
        if (this.c0 != null && this.d0 != null) {
            return pm.M(4.0f);
        }
        return 0;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        bo9.n(spannableStringBuilder, this.c0, null);
        ep9 ep9Var = this.d0;
        if (ep9Var != null && (staticLayout = ep9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
