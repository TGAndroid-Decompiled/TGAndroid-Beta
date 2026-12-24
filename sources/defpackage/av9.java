package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class av9 extends wu9 {
    public final zv9 Z;
    public final zv9 a0;
    public final boolean b0;
    public final azb[] c0;

    public av9(aw9 aw9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(aw9Var, rect, i);
        zv9 zv9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            zv9Var = new zv9(aw9Var, spannableStringBuilder, this.c);
        } else {
            zv9Var = null;
        }
        this.Z = zv9Var;
        zv9 zv9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new zv9(aw9Var, spannableStringBuilder2, this.c);
        this.a0 = zv9Var2;
        this.b0 = aw9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (zv9Var != null) {
            arrayList.add(zv9Var);
        }
        if (zv9Var2 != null) {
            arrayList.add(zv9Var2);
        }
        this.c0 = (azb[]) arrayList.toArray(new azb[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        zv9 zv9Var = this.Z;
        if (zv9Var != null) {
            i = zv9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null) {
            i3 = zv9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        zv9 zv9Var = this.a0;
        if (zv9Var != null) {
            i = zv9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            zv9 zv9Var2 = this.Z;
            if (zv9Var2 != null) {
                return zv9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        zv9 zv9Var = this.Z;
        if (zv9Var != null) {
            i = Math.max(0, zv9Var.r());
        }
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null) {
            i = Math.max(i, zv9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final azb[] M() {
        return this.c0;
    }

    @Override
    public final void U() {
        zv9 zv9Var = this.Z;
        if (zv9Var != null) {
            zv9Var.k(this.Y);
        }
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null) {
            zv9Var2.k(this.Y);
        }
    }

    @Override
    public final void W() {
        zv9 zv9Var = this.Z;
        if (zv9Var != null) {
            zv9Var.h(this.Y);
        }
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null) {
            zv9Var2.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        zv9 zv9Var = this.Z;
        if (zv9Var != null) {
            zv9Var.d(canvas, zv9Var.T);
        }
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (zv9Var != null) {
                i = zv9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            zv9Var2.d(canvas, zv9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        zv9 zv9Var = this.Z;
        if (zv9Var != null) {
            i = zv9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (zv9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = zv9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = zv9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.V = i;
        this.W = i2;
        this.X = i3;
        zv9 zv9Var = this.Z;
        if (zv9Var != null) {
            zv9Var.c = i - zv9Var.f;
            zv9Var.d = i2;
            zv9Var.e = i3;
        }
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null) {
            zv9Var2.c = (j0() + i) - zv9Var2.f;
            if (zv9Var != null) {
                i4 = zv9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            zv9Var2.d = k0() + i4 + i2;
            zv9Var2.e = i3;
        }
    }

    public final int j0() {
        zv9 zv9Var = this.a0;
        if (zv9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - zv9Var.r());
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
        wu9.n(spannableStringBuilder, this.Z, null);
        zv9 zv9Var = this.a0;
        if (zv9Var != null && (staticLayout = zv9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
