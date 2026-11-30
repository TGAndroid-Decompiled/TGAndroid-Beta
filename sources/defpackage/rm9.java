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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class rm9 extends lm9 {
    public final TL_iv.pageBlockDetails X;
    public final on9 Y;
    public final on9[] Z;
    public final AnimatedArrowDrawable a0;
    public final Paint b0;
    public w41 c0;
    public boolean d0;
    public float e0;
    public float f0;

    public rm9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(pn9Var, rect, i);
        int i2;
        float f;
        this.b0 = new Paint(1);
        this.X = pageblockdetails;
        on9 on9Var = new on9(pn9Var, spannableStringBuilder, b00.d(16.0f, this.c - gl.M(53.0f), 0));
        this.Y = on9Var;
        this.Z = new on9[]{on9Var};
        if (pn9Var.D()) {
            i2 = pqb.vl;
        } else {
            i2 = pqb.ul;
        }
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(pqb.v0(i2, pn9Var.D));
        this.a0 = animatedArrowDrawable;
        if (pageblockdetails.open) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        animatedArrowDrawable.setAnimationProgress(f);
    }

    @Override
    public final int A() {
        return 1;
    }

    @Override
    public final CharSequence C() {
        int i;
        if (this.X.open) {
            i = 2131754878;
        } else {
            i = 2131754888;
        }
        return sc6.M0(i, null);
    }

    @Override
    public final CharSequence D(int i) {
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        StaticLayout staticLayout = this.Y.b;
        if (staticLayout != null) {
            charSequence = lm9.g0(staticLayout.getText());
        } else {
            charSequence = null;
        }
        String M0 = sc6.M0(2131753972, null);
        if (this.X.open) {
            i2 = 2131754878;
        } else {
            i2 = 2131754888;
        }
        String M02 = sc6.M0(i2, null);
        if (TextUtils.isEmpty(charSequence)) {
            concat = "";
        } else {
            concat = TextUtils.concat(", ", charSequence);
        }
        return TextUtils.concat(M0, ", ", M02, concat);
    }

    @Override
    public final int H() {
        Rect rect = this.b;
        return h0() + rect.top + rect.bottom;
    }

    @Override
    public final int I() {
        return J();
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.Y.r();
        return gl.M(16.0f) + r + gl.M(53.0f) + i + rect.right;
    }

    @Override
    public final apb[] K() {
        return this.Z;
    }

    @Override
    public final void S() {
        this.Y.i(this.W);
    }

    @Override
    public final boolean T(int i, View view) {
        i0();
        return true;
    }

    @Override
    public final void U() {
        this.Y.f(this.W);
    }

    @Override
    public final void V(Canvas canvas) {
        float f;
        int i;
        int i2;
        w41 w41Var = this.c0;
        if (w41Var != null) {
            f = w41Var.a(0.02f);
        } else {
            f = 1.0f;
        }
        pn9 pn9Var = this.a;
        float f2 = -pn9Var.S;
        int i3 = pn9Var.C + pn9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i4 != 0) {
            canvas.save();
            canvas.scale(f, f, (f2 + f3) / 2.0f, h0() / 2.0f);
        }
        if (pn9Var.D()) {
            i = pqb.vl;
        } else {
            i = pqb.ul;
        }
        int v0 = pqb.v0(i, pn9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.a0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(gl.O(22.6f) + f2, gl.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(gl.M(53.0f) + f2, gl.M(14.0f));
        on9 on9Var = this.Y;
        on9Var.d(canvas, on9Var.T);
        canvas.restore();
        if (i4 != 0) {
            canvas.restore();
        }
        if (!this.X.open && !pn9Var.s) {
            if (pn9Var.D()) {
                i2 = pqb.xl;
            } else {
                i2 = pqb.wl;
            }
            int v02 = pqb.v0(i2, pn9Var.D);
            Paint paint = this.b0;
            paint.setColor(v02);
            canvas.drawRect(f2, h0() - 1.0f, f3, h0(), paint);
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        pn9 pn9Var = this.a;
        if (actionMasked == 0) {
            this.d0 = true;
            w41 w41Var = this.c0;
            if (w41Var == null && (view = pn9Var.Q) != null) {
                w41Var = new w41(view);
                this.c0 = w41Var;
            }
            if (w41Var != null) {
                w41Var.c(true);
            }
            return true;
        } else if (actionMasked == 1) {
            if (!this.d0) {
                return false;
            }
            this.d0 = false;
            w41 w41Var2 = this.c0;
            if (w41Var2 != null) {
                w41Var2.c(false);
            }
            View view2 = pn9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            i0();
            return true;
        } else {
            if (actionMasked == 3) {
                this.d0 = false;
                w41 w41Var3 = this.c0;
                if (w41Var3 != null) {
                    w41Var3.c(false);
                }
            }
            return this.d0;
        }
    }

    @Override
    public final void Y(int i, int i2, int i3) {
        this.T = i;
        this.U = i2;
        this.V = i3;
        int i4 = i - this.a.S;
        on9 on9Var = this.Y;
        on9Var.c = (gl.M(53.0f) + i4) - on9Var.f;
        on9Var.d = gl.M(14.0f) + i2;
        on9Var.e = i3;
    }

    public final int h0() {
        return uv6.e(12.66f, this.Y.b.getHeight() + gl.M(14.0f), gl.M(27.82f));
    }

    public final void i0() {
        float f;
        pn9 pn9Var = this.a;
        pn9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.X;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        if (!z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.a0.a(f);
        pn9Var.s = true;
        pn9Var.P();
        View view = pn9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        ec2 ec2Var = pn9Var.E;
        yb2 yb2Var = pn9Var.F;
        if (ec2Var != null && yb2Var != null) {
            yb2Var.r1(ec2Var, true, true);
        }
    }

    @Override
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        lm9.k(spannableStringBuilder, this.Y, this.Z);
    }

    @Override
    public final boolean t(CharacterStyle characterStyle, int i, dm9 dm9Var) {
        on9 on9Var = this.Y;
        if (on9Var.o(characterStyle, dm9Var)) {
            Rect rect = this.b;
            dm9Var.e = (gl.M(53.0f) + (rect.left - this.a.S)) - on9Var.f;
            dm9Var.f = gl.M(14.0f) + i + rect.top;
            return true;
        }
        return false;
    }

    @Override
    public final void z(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = ((int) this.N) + rect2.top;
        int i3 = rect2.left;
        pn9 pn9Var = this.a;
        rect.set(i3 - pn9Var.S, i2, (pn9Var.C + pn9Var.T) - rect2.right, h0() + i2);
    }
}
