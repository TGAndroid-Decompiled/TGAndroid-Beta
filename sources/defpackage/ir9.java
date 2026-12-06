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
public final class ir9 extends cr9 {
    public final TL_iv.pageBlockDetails Z;
    public final fs9 a0;
    public final fs9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public z51 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public ir9(gs9 gs9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(gs9Var, rect, i);
        int i2;
        float f;
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        fs9 fs9Var = new fs9(gs9Var, spannableStringBuilder, f10.d(16.0f, this.c - ul.M(53.0f), 0));
        this.a0 = fs9Var;
        this.b0 = new fs9[]{fs9Var};
        if (gs9Var.D()) {
            i2 = svb.tl;
        } else {
            i2 = svb.sl;
        }
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(svb.w0(i2, gs9Var.D));
        this.c0 = animatedArrowDrawable;
        if (pageblockdetails.open) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        animatedArrowDrawable.setAnimationProgress(f);
    }

    @Override
    public final void B(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = ((int) this.P) + rect2.top;
        int i3 = rect2.left;
        gs9 gs9Var = this.a;
        rect.set(i3 - gs9Var.S, i2, (gs9Var.C + gs9Var.T) - rect2.right, j0() + i2);
    }

    @Override
    public final int D() {
        return 1;
    }

    @Override
    public final CharSequence E() {
        int i;
        if (this.Z.open) {
            i = 2131754878;
        } else {
            i = 2131754888;
        }
        return fg6.M0(i, null);
    }

    @Override
    public final CharSequence F(int i) {
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        StaticLayout staticLayout = this.a0.b;
        if (staticLayout != null) {
            charSequence = cr9.i0(staticLayout.getText());
        } else {
            charSequence = null;
        }
        String M0 = fg6.M0(2131753972, null);
        if (this.Z.open) {
            i2 = 2131754878;
        } else {
            i2 = 2131754888;
        }
        String M02 = fg6.M0(i2, null);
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
        int r = this.a0.r();
        return ul.M(16.0f) + r + ul.M(53.0f) + i + rect.right;
    }

    @Override
    public final dub[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override
    public final void X(Canvas canvas) {
        float f;
        int i;
        int i2;
        z51 z51Var = this.e0;
        if (z51Var != null) {
            f = z51Var.a(0.02f);
        } else {
            f = 1.0f;
        }
        gs9 gs9Var = this.a;
        float f2 = -gs9Var.S;
        int i3 = gs9Var.C + gs9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i4 != 0) {
            canvas.save();
            canvas.scale(f, f, (f2 + f3) / 2.0f, j0() / 2.0f);
        }
        if (gs9Var.D()) {
            i = svb.tl;
        } else {
            i = svb.sl;
        }
        int w0 = svb.w0(i, gs9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(w0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(ul.O(22.6f) + f2, ul.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(ul.M(53.0f) + f2, ul.M(14.0f));
        fs9 fs9Var = this.a0;
        fs9Var.d(canvas, fs9Var.T);
        canvas.restore();
        if (i4 != 0) {
            canvas.restore();
        }
        if (!this.Z.open && !gs9Var.s) {
            if (gs9Var.D()) {
                i2 = svb.vl;
            } else {
                i2 = svb.ul;
            }
            int w02 = svb.w0(i2, gs9Var.D);
            Paint paint = this.d0;
            paint.setColor(w02);
            canvas.drawRect(f2, j0() - 1.0f, f3, j0(), paint);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        gs9 gs9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            z51 z51Var = this.e0;
            if (z51Var == null && (view = gs9Var.Q) != null) {
                z51Var = new z51(view);
                this.e0 = z51Var;
            }
            if (z51Var != null) {
                z51Var.c(true);
            }
            return true;
        } else if (actionMasked == 1) {
            if (!this.f0) {
                return false;
            }
            this.f0 = false;
            z51 z51Var2 = this.e0;
            if (z51Var2 != null) {
                z51Var2.c(false);
            }
            View view2 = gs9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            k0();
            return true;
        } else {
            if (actionMasked == 3) {
                this.f0 = false;
                z51 z51Var3 = this.e0;
                if (z51Var3 != null) {
                    z51Var3.c(false);
                }
            }
            return this.f0;
        }
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int i4 = i - this.a.S;
        fs9 fs9Var = this.a0;
        fs9Var.c = (ul.M(53.0f) + i4) - fs9Var.f;
        fs9Var.d = ul.M(14.0f) + i2;
        fs9Var.e = i3;
    }

    public final int j0() {
        return ez6.e(12.66f, this.a0.b.getHeight() + ul.M(14.0f), ul.M(27.82f));
    }

    public final void k0() {
        float f;
        gs9 gs9Var = this.a;
        gs9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        if (!z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.c0.a(f);
        gs9Var.s = true;
        gs9Var.P();
        View view = gs9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        qd2 qd2Var = gs9Var.E;
        kd2 kd2Var = gs9Var.F;
        if (qd2Var != null && kd2Var != null) {
            kd2Var.u1(qd2Var, true, true);
        }
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        cr9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, uq9 uq9Var) {
        fs9 fs9Var = this.a0;
        if (fs9Var.o(characterStyle, uq9Var)) {
            Rect rect = this.b;
            uq9Var.e = (ul.M(53.0f) + (rect.left - this.a.S)) - fs9Var.f;
            uq9Var.f = ul.M(14.0f) + i + rect.top;
            return true;
        }
        return false;
    }
}
