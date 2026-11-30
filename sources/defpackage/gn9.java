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
public final class gn9 extends fn9 {
    public zm3 d0;
    public w41 e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public float j0;
    public int k0;
    public final Drawable l0;
    public int m0;

    public gn9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(pn9Var, rect, i, spannableStringBuilder);
        this.l0 = b00.e(a.b, 2131230874);
        boolean z = pageblockblockquote.collapsed;
        this.h0 = z;
        this.i0 = z;
    }

    @Override
    public final int H() {
        if (this.h0) {
            Rect rect = this.b;
            return (int) Math.min((this.X.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.a0 + rect.bottom, super.H());
        }
        return super.H();
    }

    @Override
    public final void V(Canvas canvas) {
        float f;
        boolean z;
        w41 w41Var = this.e0;
        if (w41Var != null) {
            f = w41Var.a(0.01f);
        } else {
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            canvas.save();
            canvas.scale(f, f, i2 / 2.0f, H() / 2.0f);
        }
        if (this.j0 > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        int i3 = (this.k0 - this.b.bottom) - this.b0;
        canvas.save();
        canvas.clipRect(0, 0, i2, i3);
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, i2, i3, null);
        }
        super.V(canvas);
        if (z) {
            if (this.d0 == null) {
                this.d0 = new zm3((byte) 7);
            }
            RectF rectF = gl.P;
            rectF.set(0.0f, i3 - gl.M(24.0f), i2, i3 + 1);
            this.d0.r(canvas, rectF, 3, this.j0);
            canvas.restore();
        }
        canvas.restore();
        pn9 pn9Var = this.a;
        int h = pn9Var.y.h();
        int i4 = this.m0;
        Drawable drawable = this.l0;
        if (h != i4) {
            int h2 = pn9Var.y.h();
            this.m0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        lr3.e(this.l0, pn9Var.C - gl.M(24.0f), gl.M(8.0f) + ((i3 - gl.M(16.0f)) - gl.M(2.0f)), gl.M(16.0f), gl.M(16.0f), 17);
        canvas.save();
        canvas.rotate(gl.V1(this.j0, 180, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (i != 0) {
            canvas.restore();
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.g0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.g0 = false;
            }
            return super.X(motionEvent);
        }
        pn9 pn9Var = this.a;
        if (actionMasked == 0) {
            boolean X = super.X(motionEvent);
            this.g0 = X;
            if (!X) {
                this.f0 = true;
                w41 w41Var = this.e0;
                if (w41Var == null && (view = pn9Var.Q) != null) {
                    w41Var = new w41(view);
                    this.e0 = w41Var;
                }
                if (w41Var != null) {
                    w41Var.c(true);
                    return true;
                }
            }
        } else if (actionMasked == 1) {
            if (!this.f0) {
                return false;
            }
            this.f0 = false;
            w41 w41Var2 = this.e0;
            if (w41Var2 != null) {
                w41Var2.c(false);
            }
            View view2 = pn9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            pn9Var.W();
            this.h0 = !this.h0;
            pn9Var.u = true;
            pn9Var.P();
            View view3 = pn9Var.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            ec2 ec2Var = pn9Var.E;
            yb2 yb2Var = pn9Var.F;
            if (ec2Var != null && yb2Var != null) {
                yb2Var.r1(ec2Var, true, true);
            }
        } else {
            if (actionMasked == 3) {
                this.f0 = false;
                w41 w41Var3 = this.e0;
                if (w41Var3 != null) {
                    w41Var3.c(false);
                }
            }
            return this.f0;
        }
        return true;
    }

    @Override
    public final void c0() {
        super.c0();
        this.i0 = this.h0;
    }

    @Override
    public final float y() {
        w41 w41Var = this.e0;
        if (w41Var != null) {
            return w41Var.a(0.01f);
        }
        return 1.0f;
    }
}
