package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class fs9 extends bs9 {
    public final et9 c0;
    public final et9 d0;
    public final boolean e0;
    public final mhe[] f0;

    public fs9(ft9 ft9Var, Rect rect, int i, CharSequence charSequence, CharSequence charSequence2) {
        super(ft9Var, rect, i);
        et9 et9Var;
        if (!TextUtils.isEmpty(charSequence)) {
            et9Var = new et9(ft9Var, charSequence, this.c);
        } else {
            et9Var = null;
        }
        this.c0 = et9Var;
        et9 et9Var2 = TextUtils.isEmpty(charSequence2) ? null : new et9(ft9Var, charSequence2, this.c);
        this.d0 = et9Var2;
        this.e0 = ft9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (et9Var != null) {
            arrayList.add(et9Var);
        }
        if (et9Var2 != null) {
            arrayList.add(et9Var2);
        }
        this.f0 = (mhe[]) arrayList.toArray(new mhe[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        et9 et9Var = this.c0;
        if (et9Var != null) {
            i = et9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        et9 et9Var2 = this.d0;
        if (et9Var2 != null) {
            i3 = et9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        et9 et9Var = this.d0;
        if (et9Var != null) {
            i = et9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            et9 et9Var2 = this.c0;
            if (et9Var2 != null) {
                return et9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        et9 et9Var = this.c0;
        if (et9Var != null) {
            i = Math.max(0, et9Var.r());
        }
        et9 et9Var2 = this.d0;
        if (et9Var2 != null) {
            i = Math.max(i, et9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final mhe[] M() {
        return this.f0;
    }

    @Override
    public final void U() {
        et9 et9Var = this.c0;
        if (et9Var != null) {
            et9Var.k(this.b0);
        }
        et9 et9Var2 = this.d0;
        if (et9Var2 != null) {
            et9Var2.k(this.b0);
        }
    }

    @Override
    public final void W() {
        et9 et9Var = this.c0;
        if (et9Var != null) {
            et9Var.h(this.b0);
        }
        et9 et9Var2 = this.d0;
        if (et9Var2 != null) {
            et9Var2.h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        et9 et9Var = this.c0;
        if (et9Var != null) {
            et9Var.d(canvas, et9Var.W);
        }
        et9 et9Var2 = this.d0;
        if (et9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (et9Var != null) {
                i = et9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            et9Var2.d(canvas, et9Var2.W);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        et9 et9Var = this.c0;
        if (et9Var != null) {
            i = et9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (et9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = et9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        et9 et9Var2 = this.d0;
        if (et9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = et9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        et9 et9Var = this.c0;
        if (et9Var != null) {
            et9Var.c = i - et9Var.f;
            et9Var.d = i2;
            et9Var.e = i3;
        }
        et9 et9Var2 = this.d0;
        if (et9Var2 != null) {
            et9Var2.c = (j0() + i) - et9Var2.f;
            if (et9Var != null) {
                i4 = et9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            et9Var2.d = k0() + i4 + i2;
            et9Var2.e = i3;
        }
    }

    public final int j0() {
        et9 et9Var = this.d0;
        if (et9Var == null || !this.e0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - et9Var.r());
    }

    public final int k0() {
        if (this.c0 != null && this.d0 != null) {
            return nm.M(4.0f);
        }
        return 0;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        bs9.m(spannableStringBuilder, this.c0, null);
        et9 et9Var = this.d0;
        if (et9Var != null && (staticLayout = et9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
