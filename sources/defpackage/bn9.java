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
public final class bn9 extends vm9 {
    public final TL_iv.pageBlockDetails X;
    public final yn9 Y;
    public final yn9[] Z;
    public final AnimatedArrowDrawable a0;
    public final Paint b0;
    public v51 c0;
    public boolean d0;
    public float e0;
    public float f0;

    public bn9(zn9 zn9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(zn9Var, rect, i);
        int i2;
        float f;
        this.b0 = new Paint(1);
        this.X = pageblockdetails;
        yn9 yn9Var = new yn9(zn9Var, spannableStringBuilder, b10.d(16.0f, this.c - hm.L(53.0f), 0));
        this.Y = yn9Var;
        this.Z = new yn9[]{yn9Var};
        if (zn9Var.D()) {
            i2 = brb.vl;
        } else {
            i2 = brb.ul;
        }
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(brb.v0(i2, zn9Var.D));
        this.a0 = animatedArrowDrawable;
        if (pageblockdetails.open) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        animatedArrowDrawable.setAnimationProgress(f);
    }

    @Override
    public final int B() {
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
        return nd6.M0(i, null);
    }

    @Override
    public final CharSequence D(int i) {
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        StaticLayout staticLayout = this.Y.b;
        if (staticLayout != null) {
            charSequence = vm9.g0(staticLayout.getText());
        } else {
            charSequence = null;
        }
        String M0 = nd6.M0(2131753948, null);
        if (this.X.open) {
            i2 = 2131754878;
        } else {
            i2 = 2131754888;
        }
        String M02 = nd6.M0(i2, null);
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
        return hm.L(16.0f) + r + hm.L(53.0f) + i + rect.right;
    }

    @Override
    public final mpb[] K() {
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
        v51 v51Var = this.c0;
        if (v51Var != null) {
            f = v51Var.a(0.02f);
        } else {
            f = 1.0f;
        }
        zn9 zn9Var = this.a;
        float f2 = -zn9Var.S;
        int i3 = zn9Var.C + zn9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i4 != 0) {
            canvas.save();
            canvas.scale(f, f, (f2 + f3) / 2.0f, h0() / 2.0f);
        }
        if (zn9Var.D()) {
            i = brb.vl;
        } else {
            i = brb.ul;
        }
        int v0 = brb.v0(i, zn9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.a0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(hm.N(22.6f) + f2, hm.N(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(hm.L(53.0f) + f2, hm.L(14.0f));
        yn9 yn9Var = this.Y;
        yn9Var.d(canvas, yn9Var.T);
        canvas.restore();
        if (i4 != 0) {
            canvas.restore();
        }
        if (!this.X.open && !zn9Var.s) {
            if (zn9Var.D()) {
                i2 = brb.xl;
            } else {
                i2 = brb.wl;
            }
            int v02 = brb.v0(i2, zn9Var.D);
            Paint paint = this.b0;
            paint.setColor(v02);
            canvas.drawRect(f2, h0() - 1.0f, f3, h0(), paint);
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        zn9 zn9Var = this.a;
        if (actionMasked == 0) {
            this.d0 = true;
            v51 v51Var = this.c0;
            if (v51Var == null && (view = zn9Var.Q) != null) {
                v51Var = new v51(view);
                this.c0 = v51Var;
            }
            if (v51Var != null) {
                v51Var.c(true);
            }
            return true;
        } else if (actionMasked == 1) {
            if (!this.d0) {
                return false;
            }
            this.d0 = false;
            v51 v51Var2 = this.c0;
            if (v51Var2 != null) {
                v51Var2.c(false);
            }
            View view2 = zn9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            i0();
            return true;
        } else {
            if (actionMasked == 3) {
                this.d0 = false;
                v51 v51Var3 = this.c0;
                if (v51Var3 != null) {
                    v51Var3.c(false);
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
        yn9 yn9Var = this.Y;
        yn9Var.c = (hm.L(53.0f) + i4) - yn9Var.f;
        yn9Var.d = hm.L(14.0f) + i2;
        yn9Var.e = i3;
    }

    public final int h0() {
        return ow6.e(12.66f, this.Y.b.getHeight() + hm.L(14.0f), hm.L(27.82f));
    }

    public final void i0() {
        float f;
        zn9 zn9Var = this.a;
        zn9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.X;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        if (!z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.a0.a(f);
        zn9Var.s = true;
        zn9Var.P();
        View view = zn9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        bd2 bd2Var = zn9Var.E;
        vc2 vc2Var = zn9Var.F;
        if (bd2Var != null && vc2Var != null) {
            vc2Var.r1(bd2Var, true, true);
        }
    }

    @Override
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        vm9.k(spannableStringBuilder, this.Y, this.Z);
    }

    @Override
    public final boolean t(CharacterStyle characterStyle, int i, nm9 nm9Var) {
        yn9 yn9Var = this.Y;
        if (yn9Var.o(characterStyle, nm9Var)) {
            Rect rect = this.b;
            nm9Var.e = (hm.L(53.0f) + (rect.left - this.a.S)) - yn9Var.f;
            nm9Var.f = hm.L(14.0f) + i + rect.top;
            return true;
        }
        return false;
    }

    @Override
    public final void z(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = ((int) this.N) + rect2.top;
        int i3 = rect2.left;
        zn9 zn9Var = this.a;
        rect.set(i3 - zn9Var.S, i2, (zn9Var.C + zn9Var.T) - rect2.right, h0() + i2);
    }
}
