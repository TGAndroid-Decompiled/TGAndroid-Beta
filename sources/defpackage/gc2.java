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
public abstract class gc2 extends hc2 {
    public final View H0;
    public w71 I0;
    public final ImageReceiver J0;
    public final le0 K0;
    public final ipb L0;

    public gc2(z6c z6cVar, Context context, boolean z) {
        super(z6cVar, context, z);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J0 = imageReceiver;
        this.K0 = new le0((z6c) null);
        ipb ipbVar = new ipb(null, false);
        this.L0 = ipbVar;
        imageReceiver.p0(cn.u / 2);
        ipbVar.a = false;
        View view = new View(context);
        this.H0 = view;
        view.setBackground(d7c.d0(d7c.q1(0.1f, -16777216), 7, cn.M(16.0f)));
        view.setVisibility(8);
        addView(view);
    }

    @Override
    public final void I(Canvas canvas) {
        super.I(canvas);
        w71 l0 = l0();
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
        w71 l0 = l0();
        if (l0 != null && l0.M != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc2.W():int");
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        w71 l0 = l0();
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
        w71 l0 = l0();
        if (l0 != null) {
            qh7 qh7Var = l0.i;
            if (cn.S1()) {
                M = cn.S0() * 0.6f;
            } else {
                M = (cn.q.x * 0.62f) - cn.M(34.0f);
            }
            int z = y50.z(64.0f, (cn.q.y - a.getCurrentActionBarHeight()) - cn.m, (int) M);
            l0.n = z;
            int w = (int) (l0.w(qh7Var) * z);
            l0.n = w;
            l0.o = w - cn.M(106.0f);
            l0.T(qh7Var);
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
        w71 l0 = l0();
        if (l0 != null && l0.S()) {
            return true;
        }
        return false;
    }

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    public t71 getBounce() {
        return this.e;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public ih7 getCurrentPosition() {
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
    public final q8 i0(qh7 qh7Var, boolean z) {
        w71 w71Var = this.I0;
        if (w71Var == null) {
            w71 k0 = k0();
            this.I0 = k0;
            return k0;
        }
        return w71Var;
    }

    @Override
    public final void j0() {
        super.j0();
        w71 l0 = l0();
        if (l0 != null) {
            float f = this.C0;
            float f2 = this.D0;
            l0.k = f;
            l0.l = f2;
        }
    }

    public abstract w71 k0();

    public final w71 l0() {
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
        w71 l0 = l0();
        if (l0 != null) {
            j0();
            RectF rectF = l0.t;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = getPaddingTop() + this.D0;
            this.H0.layout((int) (rectF.left + f), (int) (rectF.top + paddingTop), (int) (rectF.right + f), (int) (rectF.bottom + paddingTop));
        }
    }

    @Override
    public final void t(qh7 qh7Var, boolean z, boolean z2) {
        int i;
        ImageReceiver imageReceiver = this.J0;
        imageReceiver.M(0);
        imageReceiver.e();
        super.t(qh7Var, z, z2);
        w71 l0 = l0();
        if (l0 != null) {
            i = 0;
        } else {
            i = 8;
        }
        this.H0.setVisibility(i);
        if (l0 != null) {
            if (l0.i != qh7Var) {
                l0.a0 = null;
            }
            l0.i = qh7Var;
            l0.j = l0.F(qh7Var);
            l0.f0 = false;
            v71 v71Var = l0.H;
            if (v71Var != null && z2) {
                co.release(v71Var.i.a, v71Var.h);
                l0.H = null;
                l0.C = false;
            }
            l0.P(qh7Var, z2);
            return;
        }
        imageReceiver.y0 = true;
        imageReceiver.k1 = null;
        imageReceiver.f0(null);
    }

    @Override
    public final void u(CharSequence charSequence) {
        w71 l0 = l0();
        if (l0 != null) {
            l0.l(charSequence);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        w71 w71Var = this.I0;
        if ((w71Var != null && w71Var.U(drawable)) || super.verifyDrawable(drawable)) {
            return true;
        }
        return false;
    }
}
