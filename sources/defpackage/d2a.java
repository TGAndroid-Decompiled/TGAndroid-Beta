package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_iv;
public final class d2a extends c2a {
    public t63 i0;
    public p71 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public float o0;
    public int p0;
    public final Drawable q0;
    public int r0;

    public d2a(m2a m2aVar, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(m2aVar, rect, i, spannableStringBuilder);
        this.q0 = w50.e(a.b, 2131230875);
        boolean z = pageblockblockquote.collapsed;
        this.m0 = z;
        this.n0 = z;
    }

    @Override
    public final float A() {
        p71 p71Var = this.j0;
        if (p71Var != null) {
            return p71Var.a(0.01f);
        }
        return 1.0f;
    }

    @Override
    public final int J() {
        if (this.m0) {
            Rect rect = this.b;
            return (int) Math.min((this.c0.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.f0 + rect.bottom, super.J());
        }
        return super.J();
    }

    @Override
    public final void X(Canvas canvas) {
        float f;
        boolean z;
        p71 p71Var = this.j0;
        if (p71Var != null) {
            f = p71Var.a(0.01f);
        } else {
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            canvas.save();
            canvas.scale(f, f, i2 / 2.0f, J() / 2.0f);
        }
        if (this.o0 > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        int i3 = (this.p0 - this.b.bottom) - this.g0;
        canvas.save();
        canvas.clipRect(0, 0, i2, i3);
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, i2, i3, null);
        }
        super.X(canvas);
        if (z) {
            if (this.i0 == null) {
                this.i0 = new t63((byte) 13);
            }
            RectF rectF = an.P;
            rectF.set(0.0f, i3 - an.M(24.0f), i2, i3 + 1);
            this.i0.l(canvas, rectF, 3, this.o0);
            canvas.restore();
        }
        canvas.restore();
        m2a m2aVar = this.a;
        int h = m2aVar.y.h();
        int i4 = this.r0;
        Drawable drawable = this.q0;
        if (h != i4) {
            int h2 = m2aVar.y.h();
            this.r0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        sx3.e(this.q0, m2aVar.C - an.M(24.0f), an.M(8.0f) + ((i3 - an.M(16.0f)) - an.M(2.0f)), an.M(16.0f), an.M(16.0f), 17);
        canvas.save();
        canvas.rotate(an.Y1(this.o0, 180, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (i != 0) {
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.l0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.l0 = false;
            }
            return super.Z(motionEvent);
        }
        m2a m2aVar = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.l0 = Z;
            if (!Z) {
                this.k0 = true;
                p71 p71Var = this.j0;
                if (p71Var == null && (view = m2aVar.Q) != null) {
                    p71Var = new p71(view);
                    this.j0 = p71Var;
                }
                if (p71Var != null) {
                    p71Var.c(true);
                    return true;
                }
            }
        } else if (actionMasked == 1) {
            if (!this.k0) {
                return false;
            }
            this.k0 = false;
            p71 p71Var2 = this.j0;
            if (p71Var2 != null) {
                p71Var2.c(false);
            }
            View view2 = m2aVar.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            m2aVar.W();
            this.m0 = !this.m0;
            m2aVar.u = true;
            m2aVar.P();
            View view3 = m2aVar.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            wf2 wf2Var = m2aVar.E;
            pf2 pf2Var = m2aVar.F;
            if (wf2Var != null && pf2Var != null) {
                pf2Var.s1(wf2Var, true, true);
            }
        } else {
            if (actionMasked == 3) {
                this.k0 = false;
                p71 p71Var3 = this.j0;
                if (p71Var3 != null) {
                    p71Var3.c(false);
                }
            }
            return this.k0;
        }
        return true;
    }

    @Override
    public final void e0() {
        super.e0();
        this.n0 = this.m0;
    }
}
