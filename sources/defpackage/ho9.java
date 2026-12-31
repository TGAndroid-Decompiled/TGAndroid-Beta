package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class ho9 extends bo9 {
    public final mkc c0;
    public final ep9 d0;
    public final ep9[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public a61 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public ho9(fp9 fp9Var, Rect rect, int i, mkc mkcVar, SpannableStringBuilder spannableStringBuilder) {
        super(fp9Var, rect, i);
        int i2;
        float f;
        this.g0 = new Paint(1);
        this.c0 = mkcVar;
        ep9 ep9Var = new ep9(fp9Var, spannableStringBuilder, c50.d(16.0f, this.c - pm.M(53.0f), 0));
        this.d0 = ep9Var;
        this.e0 = new ep9[]{ep9Var};
        if (fp9Var.D()) {
            i2 = ave.nl;
        } else {
            i2 = ave.ml;
        }
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(ave.u0(i2, fp9Var.D));
        this.f0 = animatedArrowDrawable;
        if (mkcVar.open) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        animatedArrowDrawable.setAnimationProgress(f);
    }

    @Override
    public final void B(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = ((int) this.S) + rect2.top;
        int i3 = rect2.left;
        fp9 fp9Var = this.a;
        rect.set(i3 - fp9Var.S, i2, (fp9Var.C + fp9Var.T) - rect2.right, j0() + i2);
    }

    @Override
    public final int C() {
        return 1;
    }

    @Override
    public final CharSequence D() {
        int i;
        if (this.c0.open) {
            i = 2131754878;
        } else {
            i = 2131754888;
        }
        return rf6.M0(i, null);
    }

    @Override
    public final CharSequence E(int i) {
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        StaticLayout staticLayout = this.d0.b;
        if (staticLayout != null) {
            charSequence = bo9.i0(staticLayout.getText());
        } else {
            charSequence = null;
        }
        String M0 = rf6.M0(2131753940, null);
        if (this.c0.open) {
            i2 = 2131754878;
        } else {
            i2 = 2131754888;
        }
        String M02 = rf6.M0(i2, null);
        if (TextUtils.isEmpty(charSequence)) {
            concat = "";
        } else {
            concat = TextUtils.concat(", ", charSequence);
        }
        return TextUtils.concat(M0, ", ", M02, concat);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.d0.r();
        return pm.M(16.0f) + r + pm.M(53.0f) + i + rect.right;
    }

    @Override
    public final kte[] M() {
        return this.e0;
    }

    @Override
    public final void U() {
        this.d0.k(this.b0);
    }

    @Override
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override
    public final void W() {
        this.d0.h(this.b0);
    }

    @Override
    public final void X(Canvas canvas) {
        float f;
        int i;
        int i2;
        a61 a61Var = this.h0;
        if (a61Var != null) {
            f = a61Var.a(0.02f);
        } else {
            f = 1.0f;
        }
        fp9 fp9Var = this.a;
        float f2 = -fp9Var.S;
        int i3 = fp9Var.C + fp9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i4 != 0) {
            canvas.save();
            canvas.scale(f, f, (f2 + f3) / 2.0f, j0() / 2.0f);
        }
        if (fp9Var.D()) {
            i = ave.nl;
        } else {
            i = ave.ml;
        }
        int u0 = ave.u0(i, fp9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(pm.O(22.6f) + f2, pm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(pm.M(53.0f) + f2, pm.M(14.0f));
        ep9 ep9Var = this.d0;
        ep9Var.d(canvas, ep9Var.W);
        canvas.restore();
        if (i4 != 0) {
            canvas.restore();
        }
        if (!this.c0.open && !fp9Var.s) {
            if (fp9Var.D()) {
                i2 = ave.pl;
            } else {
                i2 = ave.ol;
            }
            int u02 = ave.u0(i2, fp9Var.D);
            Paint paint = this.g0;
            paint.setColor(u02);
            canvas.drawRect(f2, j0() - 1.0f, f3, j0(), paint);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        fp9 fp9Var = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            a61 a61Var = this.h0;
            if (a61Var == null && (view = fp9Var.Q) != null) {
                a61Var = new a61(view);
                this.h0 = a61Var;
            }
            if (a61Var != null) {
                a61Var.c(true);
            }
            return true;
        } else if (actionMasked == 1) {
            if (!this.i0) {
                return false;
            }
            this.i0 = false;
            a61 a61Var2 = this.h0;
            if (a61Var2 != null) {
                a61Var2.c(false);
            }
            View view2 = fp9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            k0();
            return true;
        } else {
            if (actionMasked == 3) {
                this.i0 = false;
                a61 a61Var3 = this.h0;
                if (a61Var3 != null) {
                    a61Var3.c(false);
                }
            }
            return this.i0;
        }
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        int i4 = i - this.a.S;
        ep9 ep9Var = this.d0;
        ep9Var.c = (pm.M(53.0f) + i4) - ep9Var.f;
        ep9Var.d = pm.M(14.0f) + i2;
        ep9Var.e = i3;
    }

    public final int j0() {
        return zo6.f(12.66f, this.d0.b.getHeight() + pm.M(14.0f), pm.M(27.82f));
    }

    public final void k0() {
        float f;
        fp9 fp9Var = this.a;
        fp9Var.W();
        mkc mkcVar = this.c0;
        boolean z = mkcVar.open;
        mkcVar.open = !z;
        if (!z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.f0.a(f);
        fp9Var.s = true;
        fp9Var.P();
        View view = fp9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        hc2 hc2Var = fp9Var.E;
        ac2 ac2Var = fp9Var.F;
        if (hc2Var != null && ac2Var != null) {
            ac2Var.r1(hc2Var, true, true);
        }
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bo9.n(spannableStringBuilder, this.d0, this.e0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, un9 un9Var) {
        ep9 ep9Var = this.d0;
        if (ep9Var.o(characterStyle, un9Var)) {
            Rect rect = this.b;
            un9Var.e = (pm.M(53.0f) + (rect.left - this.a.S)) - ep9Var.f;
            un9Var.f = pm.M(14.0f) + i + rect.top;
            return true;
        }
        return false;
    }
}
