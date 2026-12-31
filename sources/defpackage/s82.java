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
public abstract class s82 extends t82 {
    public final View H0;
    public d61 I0;
    public final ImageReceiver J0;
    public final nd0 K0;
    public final f9b L0;

    public s82(wue wueVar, Context context, boolean z) {
        super(wueVar, context, z);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J0 = imageReceiver;
        this.K0 = new nd0((wue) null);
        f9b f9bVar = new f9b(null, false);
        this.L0 = f9bVar;
        imageReceiver.o0(pm.u / 2);
        f9bVar.a = false;
        View view = new View(context);
        this.H0 = view;
        view.setBackground(ave.d0(ave.q1(0.1f, -16777216), 7, pm.M(16.0f)));
        view.setVisibility(8);
        addView(view);
    }

    @Override
    public final void F(Canvas canvas) {
        super.F(canvas);
        d61 l0 = l0();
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
        d61 l0 = l0();
        if (l0 != null && l0.M != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int X() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s82.X():int");
    }

    @Override
    public final boolean Y(MotionEvent motionEvent, boolean z) {
        d61 l0 = l0();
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
        d61 l0 = l0();
        if (l0 != null) {
            z77 z77Var = l0.i;
            if (pm.S1()) {
                M = pm.S0() * 0.6f;
            } else {
                M = (pm.q.x * 0.62f) - pm.M(34.0f);
            }
            int z = c50.z(64.0f, (pm.q.y - a.getCurrentActionBarHeight()) - pm.m, (int) M);
            l0.n = z;
            int w = (int) (l0.w(z77Var) * z);
            l0.n = w;
            l0.o = w - pm.M(106.0f);
            l0.T(z77Var);
            l0.e.o0(l0.u());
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
        d61 l0 = l0();
        if (l0 != null && l0.S()) {
            return true;
        }
        return false;
    }

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    public a61 getBounce() {
        return this.e;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public r77 getCurrentPosition() {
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
    public final q8 i0(z77 z77Var, boolean z) {
        d61 d61Var = this.I0;
        if (d61Var == null) {
            d61 k0 = k0();
            this.I0 = k0;
            return k0;
        }
        return d61Var;
    }

    @Override
    public final void j0() {
        super.j0();
        d61 l0 = l0();
        if (l0 != null) {
            float f = this.C0;
            float f2 = this.D0;
            l0.k = f;
            l0.l = f2;
        }
    }

    public abstract d61 k0();

    public final d61 l0() {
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
        d61 l0 = l0();
        if (l0 != null) {
            j0();
            RectF rectF = l0.t;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = getPaddingTop() + this.D0;
            this.H0.layout((int) (rectF.left + f), (int) (rectF.top + paddingTop), (int) (rectF.right + f), (int) (rectF.bottom + paddingTop));
        }
    }

    @Override
    public final void t(z77 z77Var, boolean z, boolean z2) {
        int i;
        ImageReceiver imageReceiver = this.J0;
        imageReceiver.M(0);
        imageReceiver.e();
        super.t(z77Var, z, z2);
        d61 l0 = l0();
        if (l0 != null) {
            i = 0;
        } else {
            i = 8;
        }
        this.H0.setVisibility(i);
        if (l0 != null) {
            if (l0.i != z77Var) {
                l0.a0 = null;
            }
            l0.i = z77Var;
            l0.j = l0.F(z77Var);
            l0.f0 = false;
            c61 c61Var = l0.H;
            if (c61Var != null && z2) {
                pn.release(c61Var.i.a, c61Var.h);
                l0.H = null;
                l0.C = false;
            }
            l0.P(z77Var, z2);
            return;
        }
        imageReceiver.y0 = true;
        imageReceiver.k1 = null;
        imageReceiver.e0(null);
    }

    @Override
    public final void u(CharSequence charSequence) {
        d61 l0 = l0();
        if (l0 != null) {
            l0.l(charSequence);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        d61 d61Var = this.I0;
        if ((d61Var != null && d61Var.U(drawable)) || super.verifyDrawable(drawable)) {
            return true;
        }
        return false;
    }
}
