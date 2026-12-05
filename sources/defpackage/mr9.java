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
public final class mr9 extends lr9 {
    public oo3 f0;
    public u51 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public int m0;
    public final Drawable n0;
    public int o0;

    public mr9(vr9 vr9Var, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(vr9Var, rect, i, spannableStringBuilder);
        this.n0 = a10.e(a.b, 2131230874);
        boolean z = pageblockblockquote.collapsed;
        this.j0 = z;
        this.k0 = z;
    }

    @Override
    public final float A() {
        u51 u51Var = this.g0;
        if (u51Var != null) {
            return u51Var.a(0.01f);
        }
        return 1.0f;
    }

    @Override
    public final int J() {
        if (this.j0) {
            Rect rect = this.b;
            return (int) Math.min((this.Z.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.c0 + rect.bottom, super.J());
        }
        return super.J();
    }

    @Override
    public final void X(Canvas canvas) {
        float f;
        boolean z;
        u51 u51Var = this.g0;
        if (u51Var != null) {
            f = u51Var.a(0.01f);
        } else {
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            canvas.save();
            canvas.scale(f, f, i2 / 2.0f, J() / 2.0f);
        }
        if (this.l0 > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        int i3 = (this.m0 - this.b.bottom) - this.d0;
        canvas.save();
        canvas.clipRect(0, 0, i2, i3);
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, i2, i3, null);
        }
        super.X(canvas);
        if (z) {
            if (this.f0 == null) {
                this.f0 = new oo3((byte) 8);
            }
            RectF rectF = pl.P;
            rectF.set(0.0f, i3 - pl.M(24.0f), i2, i3 + 1);
            this.f0.r(canvas, rectF, 3, this.l0);
            canvas.restore();
        }
        canvas.restore();
        vr9 vr9Var = this.a;
        int h = vr9Var.y.h();
        int i4 = this.o0;
        Drawable drawable = this.n0;
        if (h != i4) {
            int h2 = vr9Var.y.h();
            this.o0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        et3.e(this.n0, vr9Var.C - pl.M(24.0f), pl.M(8.0f) + ((i3 - pl.M(16.0f)) - pl.M(2.0f)), pl.M(16.0f), pl.M(16.0f), 17);
        canvas.save();
        canvas.rotate(pl.W1(this.l0, 180, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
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
        if (this.i0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.i0 = false;
            }
            return super.Z(motionEvent);
        }
        vr9 vr9Var = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.i0 = Z;
            if (!Z) {
                this.h0 = true;
                u51 u51Var = this.g0;
                if (u51Var == null && (view = vr9Var.Q) != null) {
                    u51Var = new u51(view);
                    this.g0 = u51Var;
                }
                if (u51Var != null) {
                    u51Var.c(true);
                    return true;
                }
            }
        } else if (actionMasked == 1) {
            if (!this.h0) {
                return false;
            }
            this.h0 = false;
            u51 u51Var2 = this.g0;
            if (u51Var2 != null) {
                u51Var2.c(false);
            }
            View view2 = vr9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            vr9Var.W();
            this.j0 = !this.j0;
            vr9Var.u = true;
            vr9Var.P();
            View view3 = vr9Var.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            ld2 ld2Var = vr9Var.E;
            fd2 fd2Var = vr9Var.F;
            if (ld2Var != null && fd2Var != null) {
                fd2Var.s1(ld2Var, true, true);
            }
        } else {
            if (actionMasked == 3) {
                this.h0 = false;
                u51 u51Var3 = this.g0;
                if (u51Var3 != null) {
                    u51Var3.c(false);
                }
            }
            return this.h0;
        }
        return true;
    }

    @Override
    public final void e0() {
        super.e0();
        this.k0 = this.j0;
    }
}
