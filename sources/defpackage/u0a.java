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
public final class u0a extends o0a {
    public final TL_iv.pageBlockDetails c0;
    public final r1a d0;
    public final r1a[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public t71 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public u0a(s1a s1aVar, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(s1aVar, rect, i);
        int i2;
        float f;
        this.g0 = new Paint(1);
        this.c0 = pageblockdetails;
        r1a r1aVar = new r1a(s1aVar, spannableStringBuilder, y50.d(16.0f, this.c - cn.M(53.0f), 0));
        this.d0 = r1aVar;
        this.e0 = new r1a[]{r1aVar};
        if (s1aVar.D()) {
            i2 = d7c.nl;
        } else {
            i2 = d7c.ml;
        }
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(d7c.u0(i2, s1aVar.D));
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
        s1a s1aVar = this.a;
        rect.set(i3 - s1aVar.S, i2, (s1aVar.C + s1aVar.T) - rect2.right, j0() + i2);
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
        return uo6.M0(i, null);
    }

    @Override
    public final CharSequence E(int i) {
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        StaticLayout staticLayout = this.d0.b;
        if (staticLayout != null) {
            charSequence = o0a.i0(staticLayout.getText());
        } else {
            charSequence = null;
        }
        String M0 = uo6.M0(2131753940, null);
        if (this.c0.open) {
            i2 = 2131754878;
        } else {
            i2 = 2131754888;
        }
        String M02 = uo6.M0(i2, null);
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
        return cn.M(16.0f) + r + cn.M(53.0f) + i + rect.right;
    }

    @Override
    public final p5c[] M() {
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
        t71 t71Var = this.h0;
        if (t71Var != null) {
            f = t71Var.a(0.02f);
        } else {
            f = 1.0f;
        }
        s1a s1aVar = this.a;
        float f2 = -s1aVar.S;
        int i3 = s1aVar.C + s1aVar.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i4 != 0) {
            canvas.save();
            canvas.scale(f, f, (f2 + f3) / 2.0f, j0() / 2.0f);
        }
        if (s1aVar.D()) {
            i = d7c.nl;
        } else {
            i = d7c.ml;
        }
        int u0 = d7c.u0(i, s1aVar.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(cn.O(22.6f) + f2, cn.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(cn.M(53.0f) + f2, cn.M(14.0f));
        r1a r1aVar = this.d0;
        r1aVar.d(canvas, r1aVar.W);
        canvas.restore();
        if (i4 != 0) {
            canvas.restore();
        }
        if (!this.c0.open && !s1aVar.s) {
            if (s1aVar.D()) {
                i2 = d7c.pl;
            } else {
                i2 = d7c.ol;
            }
            int u02 = d7c.u0(i2, s1aVar.D);
            Paint paint = this.g0;
            paint.setColor(u02);
            canvas.drawRect(f2, j0() - 1.0f, f3, j0(), paint);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        s1a s1aVar = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            t71 t71Var = this.h0;
            if (t71Var == null && (view = s1aVar.Q) != null) {
                t71Var = new t71(view);
                this.h0 = t71Var;
            }
            if (t71Var != null) {
                t71Var.c(true);
            }
            return true;
        } else if (actionMasked == 1) {
            if (!this.i0) {
                return false;
            }
            this.i0 = false;
            t71 t71Var2 = this.h0;
            if (t71Var2 != null) {
                t71Var2.c(false);
            }
            View view2 = s1aVar.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            k0();
            return true;
        } else {
            if (actionMasked == 3) {
                this.i0 = false;
                t71 t71Var3 = this.h0;
                if (t71Var3 != null) {
                    t71Var3.c(false);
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
        r1a r1aVar = this.d0;
        r1aVar.c = (cn.M(53.0f) + i4) - r1aVar.f;
        r1aVar.d = cn.M(14.0f) + i2;
        r1aVar.e = i3;
    }

    public final int j0() {
        return jz6.d(12.66f, this.d0.b.getHeight() + cn.M(14.0f), cn.M(27.82f));
    }

    public final void k0() {
        float f;
        s1a s1aVar = this.a;
        s1aVar.W();
        TL_iv.pageBlockDetails pageblockdetails = this.c0;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        if (!z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.f0.a(f);
        s1aVar.s = true;
        s1aVar.P();
        View view = s1aVar.Q;
        if (view != null) {
            view.invalidate();
        }
        dg2 dg2Var = s1aVar.E;
        wf2 wf2Var = s1aVar.F;
        if (dg2Var != null && wf2Var != null) {
            wf2Var.o1(dg2Var, true, true);
        }
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        o0a.m(spannableStringBuilder, this.d0, this.e0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, g0a g0aVar) {
        r1a r1aVar = this.d0;
        if (r1aVar.o(characterStyle, g0aVar)) {
            Rect rect = this.b;
            g0aVar.e = (cn.M(53.0f) + (rect.left - this.a.S)) - r1aVar.f;
            g0aVar.f = cn.M(14.0f) + i + rect.top;
            return true;
        }
        return false;
    }
}
