package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class ft9 extends bt9 {
    public final fu9 Z;
    public final fu9 a0;
    public final boolean b0;
    public final twb[] c0;

    public ft9(gu9 gu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(gu9Var, rect, i);
        fu9 fu9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            fu9Var = new fu9(gu9Var, spannableStringBuilder, this.c);
        } else {
            fu9Var = null;
        }
        this.Z = fu9Var;
        fu9 fu9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new fu9(gu9Var, spannableStringBuilder2, this.c);
        this.a0 = fu9Var2;
        this.b0 = gu9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (fu9Var != null) {
            arrayList.add(fu9Var);
        }
        if (fu9Var2 != null) {
            arrayList.add(fu9Var2);
        }
        this.c0 = (twb[]) arrayList.toArray(new twb[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        fu9 fu9Var = this.Z;
        if (fu9Var != null) {
            i = fu9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            i3 = fu9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        fu9 fu9Var = this.a0;
        if (fu9Var != null) {
            i = fu9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            fu9 fu9Var2 = this.Z;
            if (fu9Var2 != null) {
                return fu9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        fu9 fu9Var = this.Z;
        if (fu9Var != null) {
            i = Math.max(0, fu9Var.r());
        }
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            i = Math.max(i, fu9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final twb[] M() {
        return this.c0;
    }

    @Override
    public final void U() {
        fu9 fu9Var = this.Z;
        if (fu9Var != null) {
            fu9Var.k(this.Y);
        }
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            fu9Var2.k(this.Y);
        }
    }

    @Override
    public final void W() {
        fu9 fu9Var = this.Z;
        if (fu9Var != null) {
            fu9Var.h(this.Y);
        }
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            fu9Var2.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        fu9 fu9Var = this.Z;
        if (fu9Var != null) {
            fu9Var.d(canvas, fu9Var.T);
        }
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (fu9Var != null) {
                i = fu9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            fu9Var2.d(canvas, fu9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        fu9 fu9Var = this.Z;
        if (fu9Var != null) {
            i = fu9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (fu9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = fu9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = fu9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.V = i;
        this.W = i2;
        this.X = i3;
        fu9 fu9Var = this.Z;
        if (fu9Var != null) {
            fu9Var.c = i - fu9Var.f;
            fu9Var.d = i2;
            fu9Var.e = i3;
        }
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            fu9Var2.c = (j0() + i) - fu9Var2.f;
            if (fu9Var != null) {
                i4 = fu9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            fu9Var2.d = k0() + i4 + i2;
            fu9Var2.e = i3;
        }
    }

    public final int j0() {
        fu9 fu9Var = this.a0;
        if (fu9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - fu9Var.r());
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
        bt9.n(spannableStringBuilder, this.Z, null);
        fu9 fu9Var = this.a0;
        if (fu9Var != null && (staticLayout = fu9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
