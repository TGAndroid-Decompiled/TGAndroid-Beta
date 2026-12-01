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
public final class sp9 extends rp9 {
    public un3 f0;
    public h51 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public int m0;
    public final Drawable n0;
    public int o0;

    public sp9(bq9 bq9Var, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(bq9Var, rect, i, spannableStringBuilder);
        this.n0 = m00.e(a.b, 2131230874);
        boolean z = pageblockblockquote.collapsed;
        this.j0 = z;
        this.k0 = z;
    }

    @Override
    public final float A() {
        h51 h51Var = this.g0;
        if (h51Var != null) {
            return h51Var.a(0.01f);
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
        h51 h51Var = this.g0;
        if (h51Var != null) {
            f = h51Var.a(0.01f);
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
                this.f0 = new un3((byte) 8);
            }
            RectF rectF = gl.P;
            rectF.set(0.0f, i3 - gl.M(24.0f), i2, i3 + 1);
            this.f0.s(canvas, rectF, 3, this.l0);
            canvas.restore();
        }
        canvas.restore();
        bq9 bq9Var = this.a;
        int h = bq9Var.y.h();
        int i4 = this.o0;
        Drawable drawable = this.n0;
        if (h != i4) {
            int h2 = bq9Var.y.h();
            this.o0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        is3.e(this.n0, bq9Var.C - gl.M(24.0f), gl.M(8.0f) + ((i3 - gl.M(16.0f)) - gl.M(2.0f)), gl.M(16.0f), gl.M(16.0f), 17);
        canvas.save();
        canvas.rotate(gl.V1(this.l0, 180, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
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
        bq9 bq9Var = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.i0 = Z;
            if (!Z) {
                this.h0 = true;
                h51 h51Var = this.g0;
                if (h51Var == null && (view = bq9Var.Q) != null) {
                    h51Var = new h51(view);
                    this.g0 = h51Var;
                }
                if (h51Var != null) {
                    h51Var.c(true);
                    return true;
                }
            }
        } else if (actionMasked == 1) {
            if (!this.h0) {
                return false;
            }
            this.h0 = false;
            h51 h51Var2 = this.g0;
            if (h51Var2 != null) {
                h51Var2.c(false);
            }
            View view2 = bq9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            bq9Var.W();
            this.j0 = !this.j0;
            bq9Var.u = true;
            bq9Var.P();
            View view3 = bq9Var.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            yc2 yc2Var = bq9Var.E;
            sc2 sc2Var = bq9Var.F;
            if (yc2Var != null && sc2Var != null) {
                sc2Var.u1(yc2Var, true, true);
            }
        } else {
            if (actionMasked == 3) {
                this.h0 = false;
                h51 h51Var3 = this.g0;
                if (h51Var3 != null) {
                    h51Var3.c(false);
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
