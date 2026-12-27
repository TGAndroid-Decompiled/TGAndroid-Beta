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
public final class o1a extends i1a {
    public final TL_iv.pageBlockDetails c0;
    public final l2a d0;
    public final l2a[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public p71 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public o1a(m2a m2aVar, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(m2aVar, rect, i);
        int i2;
        float f;
        this.g0 = new Paint(1);
        this.c0 = pageblockdetails;
        l2a l2aVar = new l2a(m2aVar, spannableStringBuilder, w50.d(16.0f, this.c - an.M(53.0f), 0));
        this.d0 = l2aVar;
        this.e0 = new l2a[]{l2aVar};
        if (m2aVar.D()) {
            i2 = ord.nl;
        } else {
            i2 = ord.ml;
        }
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(ord.u0(i2, m2aVar.D));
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
        m2a m2aVar = this.a;
        rect.set(i3 - m2aVar.S, i2, (m2aVar.C + m2aVar.T) - rect2.right, j0() + i2);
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
        return qo6.M0(i, null);
    }

    @Override
    public final CharSequence E(int i) {
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        StaticLayout staticLayout = this.d0.b;
        if (staticLayout != null) {
            charSequence = i1a.i0(staticLayout.getText());
        } else {
            charSequence = null;
        }
        String M0 = qo6.M0(2131753940, null);
        if (this.c0.open) {
            i2 = 2131754878;
        } else {
            i2 = 2131754888;
        }
        String M02 = qo6.M0(i2, null);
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
        return an.M(16.0f) + r + an.M(53.0f) + i + rect.right;
    }

    @Override
    public final aqd[] M() {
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
        p71 p71Var = this.h0;
        if (p71Var != null) {
            f = p71Var.a(0.02f);
        } else {
            f = 1.0f;
        }
        m2a m2aVar = this.a;
        float f2 = -m2aVar.S;
        int i3 = m2aVar.C + m2aVar.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i4 != 0) {
            canvas.save();
            canvas.scale(f, f, (f2 + f3) / 2.0f, j0() / 2.0f);
        }
        if (m2aVar.D()) {
            i = ord.nl;
        } else {
            i = ord.ml;
        }
        int u0 = ord.u0(i, m2aVar.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(an.O(22.6f) + f2, an.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(an.M(53.0f) + f2, an.M(14.0f));
        l2a l2aVar = this.d0;
        l2aVar.d(canvas, l2aVar.W);
        canvas.restore();
        if (i4 != 0) {
            canvas.restore();
        }
        if (!this.c0.open && !m2aVar.s) {
            if (m2aVar.D()) {
                i2 = ord.pl;
            } else {
                i2 = ord.ol;
            }
            int u02 = ord.u0(i2, m2aVar.D);
            Paint paint = this.g0;
            paint.setColor(u02);
            canvas.drawRect(f2, j0() - 1.0f, f3, j0(), paint);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        m2a m2aVar = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            p71 p71Var = this.h0;
            if (p71Var == null && (view = m2aVar.Q) != null) {
                p71Var = new p71(view);
                this.h0 = p71Var;
            }
            if (p71Var != null) {
                p71Var.c(true);
            }
            return true;
        } else if (actionMasked == 1) {
            if (!this.i0) {
                return false;
            }
            this.i0 = false;
            p71 p71Var2 = this.h0;
            if (p71Var2 != null) {
                p71Var2.c(false);
            }
            View view2 = m2aVar.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            k0();
            return true;
        } else {
            if (actionMasked == 3) {
                this.i0 = false;
                p71 p71Var3 = this.h0;
                if (p71Var3 != null) {
                    p71Var3.c(false);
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
        l2a l2aVar = this.d0;
        l2aVar.c = (an.M(53.0f) + i4) - l2aVar.f;
        l2aVar.d = an.M(14.0f) + i2;
        l2aVar.e = i3;
    }

    public final int j0() {
        return qz6.d(12.66f, this.d0.b.getHeight() + an.M(14.0f), an.M(27.82f));
    }

    public final void k0() {
        float f;
        m2a m2aVar = this.a;
        m2aVar.W();
        TL_iv.pageBlockDetails pageblockdetails = this.c0;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        if (!z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.f0.a(f);
        m2aVar.s = true;
        m2aVar.P();
        View view = m2aVar.Q;
        if (view != null) {
            view.invalidate();
        }
        wf2 wf2Var = m2aVar.E;
        pf2 pf2Var = m2aVar.F;
        if (wf2Var != null && pf2Var != null) {
            pf2Var.s1(wf2Var, true, true);
        }
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        i1a.m(spannableStringBuilder, this.d0, this.e0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, a1a a1aVar) {
        l2a l2aVar = this.d0;
        if (l2aVar.o(characterStyle, a1aVar)) {
            Rect rect = this.b;
            a1aVar.e = (an.M(53.0f) + (rect.left - this.a.S)) - l2aVar.f;
            a1aVar.f = an.M(14.0f) + i + rect.top;
            return true;
        }
        return false;
    }
}
