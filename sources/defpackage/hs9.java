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
public final class hs9 extends bs9 {
    public final TL_iv.pageBlockDetails c0;
    public final et9 d0;
    public final et9[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public l61 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public hs9(ft9 ft9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(ft9Var, rect, i);
        int i2;
        float f;
        this.g0 = new Paint(1);
        this.c0 = pageblockdetails;
        et9 et9Var = new et9(ft9Var, spannableStringBuilder, h50.d(16.0f, this.c - nm.M(53.0f), 0));
        this.d0 = et9Var;
        this.e0 = new et9[]{et9Var};
        if (ft9Var.D()) {
            i2 = aje.nl;
        } else {
            i2 = aje.ml;
        }
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(aje.u0(i2, ft9Var.D));
        this.f0 = animatedArrowDrawable;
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
        int i2 = ((int) this.S) + rect2.top;
        int i3 = rect2.left;
        ft9 ft9Var = this.a;
        rect.set(i3 - ft9Var.S, i2, (ft9Var.C + ft9Var.T) - rect2.right, j0() + i2);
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
        return ki6.M0(i, null);
    }

    @Override
    public final CharSequence E(int i) {
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        StaticLayout staticLayout = this.d0.b;
        if (staticLayout != null) {
            charSequence = bs9.i0(staticLayout.getText());
        } else {
            charSequence = null;
        }
        String M0 = ki6.M0(2131753940, null);
        if (this.c0.open) {
            i2 = 2131754878;
        } else {
            i2 = 2131754888;
        }
        String M02 = ki6.M0(i2, null);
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
        return nm.M(16.0f) + r + nm.M(53.0f) + i + rect.right;
    }

    @Override
    public final mhe[] M() {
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
        l61 l61Var = this.h0;
        if (l61Var != null) {
            f = l61Var.a(0.02f);
        } else {
            f = 1.0f;
        }
        ft9 ft9Var = this.a;
        float f2 = -ft9Var.S;
        int i3 = ft9Var.C + ft9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i4 != 0) {
            canvas.save();
            canvas.scale(f, f, (f2 + f3) / 2.0f, j0() / 2.0f);
        }
        if (ft9Var.D()) {
            i = aje.nl;
        } else {
            i = aje.ml;
        }
        int u0 = aje.u0(i, ft9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(nm.O(22.6f) + f2, nm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(nm.M(53.0f) + f2, nm.M(14.0f));
        et9 et9Var = this.d0;
        et9Var.d(canvas, et9Var.W);
        canvas.restore();
        if (i4 != 0) {
            canvas.restore();
        }
        if (!this.c0.open && !ft9Var.s) {
            if (ft9Var.D()) {
                i2 = aje.pl;
            } else {
                i2 = aje.ol;
            }
            int u02 = aje.u0(i2, ft9Var.D);
            Paint paint = this.g0;
            paint.setColor(u02);
            canvas.drawRect(f2, j0() - 1.0f, f3, j0(), paint);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        ft9 ft9Var = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            l61 l61Var = this.h0;
            if (l61Var == null && (view = ft9Var.Q) != null) {
                l61Var = new l61(view);
                this.h0 = l61Var;
            }
            if (l61Var != null) {
                l61Var.c(true);
            }
            return true;
        } else if (actionMasked == 1) {
            if (!this.i0) {
                return false;
            }
            this.i0 = false;
            l61 l61Var2 = this.h0;
            if (l61Var2 != null) {
                l61Var2.c(false);
            }
            View view2 = ft9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            k0();
            return true;
        } else {
            if (actionMasked == 3) {
                this.i0 = false;
                l61 l61Var3 = this.h0;
                if (l61Var3 != null) {
                    l61Var3.c(false);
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
        et9 et9Var = this.d0;
        et9Var.c = (nm.M(53.0f) + i4) - et9Var.f;
        et9Var.d = nm.M(14.0f) + i2;
        et9Var.e = i3;
    }

    public final int j0() {
        return ss6.e(12.66f, this.d0.b.getHeight() + nm.M(14.0f), nm.M(27.82f));
    }

    public final void k0() {
        float f;
        ft9 ft9Var = this.a;
        ft9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.c0;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        if (!z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.f0.a(f);
        ft9Var.s = true;
        ft9Var.P();
        View view = ft9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        od2 od2Var = ft9Var.E;
        hd2 hd2Var = ft9Var.F;
        if (od2Var != null && hd2Var != null) {
            hd2Var.y1(od2Var, true, true);
        }
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bs9.m(spannableStringBuilder, this.d0, this.e0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, tr9 tr9Var) {
        et9 et9Var = this.d0;
        if (et9Var.o(characterStyle, tr9Var)) {
            Rect rect = this.b;
            tr9Var.e = (nm.M(53.0f) + (rect.left - this.a.S)) - et9Var.f;
            tr9Var.f = nm.M(14.0f) + i + rect.top;
            return true;
        }
        return false;
    }
}
