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
public final class tp9 extends np9 {
    public final TL_iv.pageBlockDetails Z;
    public final qq9 a0;
    public final qq9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public t51 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public tp9(rq9 rq9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(rq9Var, rect, i);
        int i2;
        float f;
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        qq9 qq9Var = new qq9(rq9Var, spannableStringBuilder, z00.d(16.0f, this.c - ol.M(53.0f), 0));
        this.a0 = qq9Var;
        this.b0 = new qq9[]{qq9Var};
        if (rq9Var.D()) {
            i2 = xtb.vl;
        } else {
            i2 = xtb.ul;
        }
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(xtb.v0(i2, rq9Var.D));
        this.c0 = animatedArrowDrawable;
        if (pageblockdetails.open) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        animatedArrowDrawable.setAnimationProgress(f);
    }

    @Override
    public final void C(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = ((int) this.P) + rect2.top;
        int i3 = rect2.left;
        rq9 rq9Var = this.a;
        rect.set(i3 - rq9Var.S, i2, (rq9Var.C + rq9Var.T) - rect2.right, j0() + i2);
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
        return pf6.M0(i, null);
    }

    @Override
    public final CharSequence F(int i) {
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        StaticLayout staticLayout = this.a0.b;
        if (staticLayout != null) {
            charSequence = np9.i0(staticLayout.getText());
        } else {
            charSequence = null;
        }
        String M0 = pf6.M0(2131753972, null);
        if (this.Z.open) {
            i2 = 2131754878;
        } else {
            i2 = 2131754888;
        }
        String M02 = pf6.M0(i2, null);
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
        return ol.M(16.0f) + r + ol.M(53.0f) + i + rect.right;
    }

    @Override
    public final jsb[] M() {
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
        t51 t51Var = this.e0;
        if (t51Var != null) {
            f = t51Var.a(0.02f);
        } else {
            f = 1.0f;
        }
        rq9 rq9Var = this.a;
        float f2 = -rq9Var.S;
        int i3 = rq9Var.C + rq9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i4 != 0) {
            canvas.save();
            canvas.scale(f, f, (f2 + f3) / 2.0f, j0() / 2.0f);
        }
        if (rq9Var.D()) {
            i = xtb.vl;
        } else {
            i = xtb.ul;
        }
        int v0 = xtb.v0(i, rq9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(ol.O(22.6f) + f2, ol.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(ol.M(53.0f) + f2, ol.M(14.0f));
        qq9 qq9Var = this.a0;
        qq9Var.d(canvas, qq9Var.T);
        canvas.restore();
        if (i4 != 0) {
            canvas.restore();
        }
        if (!this.Z.open && !rq9Var.s) {
            if (rq9Var.D()) {
                i2 = xtb.xl;
            } else {
                i2 = xtb.wl;
            }
            int v02 = xtb.v0(i2, rq9Var.D);
            Paint paint = this.d0;
            paint.setColor(v02);
            canvas.drawRect(f2, j0() - 1.0f, f3, j0(), paint);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        rq9 rq9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            t51 t51Var = this.e0;
            if (t51Var == null && (view = rq9Var.Q) != null) {
                t51Var = new t51(view);
                this.e0 = t51Var;
            }
            if (t51Var != null) {
                t51Var.c(true);
            }
            return true;
        } else if (actionMasked == 1) {
            if (!this.f0) {
                return false;
            }
            this.f0 = false;
            t51 t51Var2 = this.e0;
            if (t51Var2 != null) {
                t51Var2.c(false);
            }
            View view2 = rq9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            k0();
            return true;
        } else {
            if (actionMasked == 3) {
                this.f0 = false;
                t51 t51Var3 = this.e0;
                if (t51Var3 != null) {
                    t51Var3.c(false);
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
        qq9 qq9Var = this.a0;
        qq9Var.c = (ol.M(53.0f) + i4) - qq9Var.f;
        qq9Var.d = ol.M(14.0f) + i2;
        qq9Var.e = i3;
    }

    public final int j0() {
        return ny6.e(12.66f, this.a0.b.getHeight() + ol.M(14.0f), ol.M(27.82f));
    }

    public final void k0() {
        float f;
        rq9 rq9Var = this.a;
        rq9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        if (!z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.c0.a(f);
        rq9Var.s = true;
        rq9Var.P();
        View view = rq9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        ld2 ld2Var = rq9Var.E;
        fd2 fd2Var = rq9Var.F;
        if (ld2Var != null && fd2Var != null) {
            fd2Var.r1(ld2Var, true, true);
        }
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        np9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, fp9 fp9Var) {
        qq9 qq9Var = this.a0;
        if (qq9Var.o(characterStyle, fp9Var)) {
            Rect rect = this.b;
            fp9Var.e = (ol.M(53.0f) + (rect.left - this.a.S)) - qq9Var.f;
            fp9Var.f = ol.M(14.0f) + i + rect.top;
            return true;
        }
        return false;
    }
}
