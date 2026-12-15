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
public final class et9 extends ys9 {
    public final TL_iv.pageBlockDetails Z;
    public final bu9 a0;
    public final bu9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public e61 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public et9(cu9 cu9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(cu9Var, rect, i);
        int i2;
        float f;
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        bu9 bu9Var = new bu9(cu9Var, spannableStringBuilder, o40.d(16.0f, this.c - bm.M(53.0f), 0));
        this.a0 = bu9Var;
        this.b0 = new bu9[]{bu9Var};
        if (cu9Var.D()) {
            i2 = cyb.nl;
        } else {
            i2 = cyb.ml;
        }
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(cyb.u0(i2, cu9Var.D));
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
        cu9 cu9Var = this.a;
        rect.set(i3 - cu9Var.S, i2, (cu9Var.C + cu9Var.T) - rect2.right, j0() + i2);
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
        return hi6.M0(i, null);
    }

    @Override
    public final CharSequence F(int i) {
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        StaticLayout staticLayout = this.a0.b;
        if (staticLayout != null) {
            charSequence = ys9.i0(staticLayout.getText());
        } else {
            charSequence = null;
        }
        String M0 = hi6.M0(2131753972, null);
        if (this.Z.open) {
            i2 = 2131754878;
        } else {
            i2 = 2131754888;
        }
        String M02 = hi6.M0(i2, null);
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
        return bm.M(16.0f) + r + bm.M(53.0f) + i + rect.right;
    }

    @Override
    public final pwb[] M() {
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
        e61 e61Var = this.e0;
        if (e61Var != null) {
            f = e61Var.a(0.02f);
        } else {
            f = 1.0f;
        }
        cu9 cu9Var = this.a;
        float f2 = -cu9Var.S;
        int i3 = cu9Var.C + cu9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i4 != 0) {
            canvas.save();
            canvas.scale(f, f, (f2 + f3) / 2.0f, j0() / 2.0f);
        }
        if (cu9Var.D()) {
            i = cyb.nl;
        } else {
            i = cyb.ml;
        }
        int u0 = cyb.u0(i, cu9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(bm.O(22.6f) + f2, bm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(bm.M(53.0f) + f2, bm.M(14.0f));
        bu9 bu9Var = this.a0;
        bu9Var.d(canvas, bu9Var.T);
        canvas.restore();
        if (i4 != 0) {
            canvas.restore();
        }
        if (!this.Z.open && !cu9Var.s) {
            if (cu9Var.D()) {
                i2 = cyb.pl;
            } else {
                i2 = cyb.ol;
            }
            int u02 = cyb.u0(i2, cu9Var.D);
            Paint paint = this.d0;
            paint.setColor(u02);
            canvas.drawRect(f2, j0() - 1.0f, f3, j0(), paint);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        cu9 cu9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            e61 e61Var = this.e0;
            if (e61Var == null && (view = cu9Var.Q) != null) {
                e61Var = new e61(view);
                this.e0 = e61Var;
            }
            if (e61Var != null) {
                e61Var.c(true);
            }
            return true;
        } else if (actionMasked == 1) {
            if (!this.f0) {
                return false;
            }
            this.f0 = false;
            e61 e61Var2 = this.e0;
            if (e61Var2 != null) {
                e61Var2.c(false);
            }
            View view2 = cu9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            k0();
            return true;
        } else {
            if (actionMasked == 3) {
                this.f0 = false;
                e61 e61Var3 = this.e0;
                if (e61Var3 != null) {
                    e61Var3.c(false);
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
        bu9 bu9Var = this.a0;
        bu9Var.c = (bm.M(53.0f) + i4) - bu9Var.f;
        bu9Var.d = bm.M(14.0f) + i2;
        bu9Var.e = i3;
    }

    public final int j0() {
        return d37.e(12.66f, this.a0.b.getHeight() + bm.M(14.0f), bm.M(27.82f));
    }

    public final void k0() {
        float f;
        cu9 cu9Var = this.a;
        cu9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        if (!z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.c0.a(f);
        cu9Var.s = true;
        cu9Var.P();
        View view = cu9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        yd2 yd2Var = cu9Var.E;
        sd2 sd2Var = cu9Var.F;
        if (yd2Var != null && sd2Var != null) {
            sd2Var.H1(yd2Var, true, true);
        }
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        ys9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, qs9 qs9Var) {
        bu9 bu9Var = this.a0;
        if (bu9Var.o(characterStyle, qs9Var)) {
            Rect rect = this.b;
            qs9Var.e = (bm.M(53.0f) + (rect.left - this.a.S)) - bu9Var.f;
            qs9Var.f = bm.M(14.0f) + i + rect.top;
            return true;
        }
        return false;
    }
}
