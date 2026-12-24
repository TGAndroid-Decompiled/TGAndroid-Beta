package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
public abstract class ic2 extends jc2 {
    public final View H0;
    public y71 I0;
    public final ImageReceiver J0;
    public final le0 K0;
    public final hqb L0;

    public ic2(h8c h8cVar, Context context, boolean z) {
        super(h8cVar, context, z);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J0 = imageReceiver;
        this.K0 = new le0((h8c) null);
        hqb hqbVar = new hqb(null, false);
        this.L0 = hqbVar;
        imageReceiver.p0(cn.u / 2);
        hqbVar.a = false;
        View view = new View(context);
        this.H0 = view;
        view.setBackground(l8c.d0(l8c.q1(0.1f, -16777216), 7, cn.M(16.0f)));
        view.setVisibility(8);
        addView(view);
    }

    @Override
    public final void I(Canvas canvas) {
        super.I(canvas);
        y71 l0 = l0();
        if (l0 != null) {
            j0();
            canvas.save();
            canvas.translate((this.M / 2.0f) + this.C0, getPaddingTop() + this.D0);
            l0.o(canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean R() {
        y71 l0 = l0();
        if (l0 != null && l0.M != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic2.W():int");
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        y71 l0 = l0();
        if (z && l0 != null) {
            if (l0.g((this.M / 2.0f) + this.C0, this.D0 + getPaddingTop(), motionEvent)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void a0() {
        float M;
        y71 l0 = l0();
        if (l0 != null) {
            fi7 fi7Var = l0.i;
            if (cn.S1()) {
                M = cn.S0() * 0.6f;
            } else {
                M = (cn.q.x * 0.62f) - cn.M(34.0f);
            }
            int z = y50.z(64.0f, (cn.q.y - a.getCurrentActionBarHeight()) - cn.m, (int) M);
            l0.n = z;
            int w = (int) (l0.w(fi7Var) * z);
            l0.n = w;
            l0.o = w - cn.M(106.0f);
            l0.T(fi7Var);
            l0.e.p0(l0.u());
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.H0) {
            float a = this.e.a(0.02f);
            canvas.save();
            canvas.scale(a, a, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final boolean g0() {
        y71 l0 = l0();
        if (l0 != null && l0.S()) {
            return true;
        }
        return false;
    }

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    public v71 getBounce() {
        return this.e;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public xh7 getCurrentPosition() {
        return null;
    }

    public Paint getDimPaint() {
        if (this.q0 > 0.0f) {
            return this.r0;
        }
        return null;
    }

    @Override
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public ImageReceiver getPhotoImage() {
        return this.J0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override
    public final q8 i0(fi7 fi7Var, boolean z) {
        y71 y71Var = this.I0;
        if (y71Var == null) {
            y71 k0 = k0();
            this.I0 = k0;
            return k0;
        }
        return y71Var;
    }

    @Override
    public final void j0() {
        super.j0();
        y71 l0 = l0();
        if (l0 != null) {
            float f = this.C0;
            float f2 = this.D0;
            l0.k = f;
            l0.l = f2;
        }
    }

    public abstract y71 k0();

    public final y71 l0() {
        if (this.B0 != null) {
            return this.I0;
        }
        return null;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J0.J();
        this.L0.g();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        y71 l0 = l0();
        if (l0 != null) {
            j0();
            RectF rectF = l0.t;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = getPaddingTop() + this.D0;
            this.H0.layout((int) (rectF.left + f), (int) (rectF.top + paddingTop), (int) (rectF.right + f), (int) (rectF.bottom + paddingTop));
        }
    }

    @Override
    public final void t(fi7 fi7Var, boolean z, boolean z2) {
        int i;
        ImageReceiver imageReceiver = this.J0;
        imageReceiver.M(0);
        imageReceiver.e();
        super.t(fi7Var, z, z2);
        y71 l0 = l0();
        if (l0 != null) {
            i = 0;
        } else {
            i = 8;
        }
        this.H0.setVisibility(i);
        if (l0 != null) {
            if (l0.i != fi7Var) {
                l0.a0 = null;
            }
            l0.i = fi7Var;
            l0.j = l0.F(fi7Var);
            l0.f0 = false;
            x71 x71Var = l0.H;
            if (x71Var != null && z2) {
                co.release(x71Var.i.a, x71Var.h);
                l0.H = null;
                l0.C = false;
            }
            l0.P(fi7Var, z2);
            return;
        }
        imageReceiver.y0 = true;
        imageReceiver.k1 = null;
        imageReceiver.f0(null);
    }

    @Override
    public final void u(CharSequence charSequence) {
        y71 l0 = l0();
        if (l0 != null) {
            l0.l(charSequence);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        y71 y71Var = this.I0;
        if ((y71Var != null && y71Var.U(drawable)) || super.verifyDrawable(drawable)) {
            return true;
        }
        return false;
    }
}
