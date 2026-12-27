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
public abstract class ac2 extends bc2 {
    public final View H0;
    public s71 I0;
    public final ImageReceiver J0;
    public final je0 K0;
    public final aqb L0;

    public ac2(krd krdVar, Context context, boolean z) {
        super(krdVar, context, z);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J0 = imageReceiver;
        this.K0 = new je0((krd) null);
        aqb aqbVar = new aqb(null, false);
        this.L0 = aqbVar;
        imageReceiver.p0(an.u / 2);
        aqbVar.a = false;
        View view = new View(context);
        this.H0 = view;
        view.setBackground(ord.d0(ord.q1(0.1f, -16777216), 7, an.M(16.0f)));
        view.setVisibility(8);
        addView(view);
    }

    @Override
    public final void G(Canvas canvas) {
        super.G(canvas);
        s71 m0 = m0();
        if (m0 != null) {
            k0();
            canvas.save();
            canvas.translate((this.M / 2.0f) + this.C0, getPaddingTop() + this.D0);
            m0.o(canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean R() {
        s71 m0 = m0();
        if (m0 != null && m0.M != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ac2.W():int");
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        s71 m0 = m0();
        if (z && m0 != null) {
            if (m0.g((this.M / 2.0f) + this.C0, this.D0 + getPaddingTop(), motionEvent)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void a0() {
        float M;
        s71 m0 = m0();
        if (m0 != null) {
            vh7 vh7Var = m0.i;
            if (an.S1()) {
                M = an.S0() * 0.6f;
            } else {
                M = (an.q.x * 0.62f) - an.M(34.0f);
            }
            int z = w50.z(64.0f, (an.q.y - a.getCurrentActionBarHeight()) - an.m, (int) M);
            m0.n = z;
            int w = (int) (m0.w(vh7Var) * z);
            m0.n = w;
            m0.o = w - an.M(106.0f);
            m0.T(vh7Var);
            m0.e.p0(m0.u());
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
    public ImageReceiver getAvatarImage() {
        return null;
    }

    public p71 getBounce() {
        return this.e;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public nh7 getCurrentPosition() {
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
    public final boolean h0() {
        s71 m0 = m0();
        if (m0 != null && m0.S()) {
            return true;
        }
        return false;
    }

    @Override
    public final q8 j0(vh7 vh7Var, boolean z) {
        s71 s71Var = this.I0;
        if (s71Var == null) {
            s71 l0 = l0();
            this.I0 = l0;
            return l0;
        }
        return s71Var;
    }

    @Override
    public final void k0() {
        super.k0();
        s71 m0 = m0();
        if (m0 != null) {
            float f = this.C0;
            float f2 = this.D0;
            m0.k = f;
            m0.l = f2;
        }
    }

    public abstract s71 l0();

    public final s71 m0() {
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
        s71 m0 = m0();
        if (m0 != null) {
            k0();
            RectF rectF = m0.t;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = getPaddingTop() + this.D0;
            this.H0.layout((int) (rectF.left + f), (int) (rectF.top + paddingTop), (int) (rectF.right + f), (int) (rectF.bottom + paddingTop));
        }
    }

    @Override
    public final void r(vh7 vh7Var, boolean z, boolean z2) {
        int i;
        ImageReceiver imageReceiver = this.J0;
        imageReceiver.M(0);
        imageReceiver.e();
        super.r(vh7Var, z, z2);
        s71 m0 = m0();
        if (m0 != null) {
            i = 0;
        } else {
            i = 8;
        }
        this.H0.setVisibility(i);
        if (m0 != null) {
            if (m0.i != vh7Var) {
                m0.a0 = null;
            }
            m0.i = vh7Var;
            m0.j = m0.F(vh7Var);
            m0.f0 = false;
            r71 r71Var = m0.H;
            if (r71Var != null && z2) {
                ao.release(r71Var.i.a, r71Var.h);
                m0.H = null;
                m0.C = false;
            }
            m0.P(vh7Var, z2);
            return;
        }
        imageReceiver.y0 = true;
        imageReceiver.k1 = null;
        imageReceiver.f0(null);
    }

    @Override
    public final void s(CharSequence charSequence) {
        s71 m0 = m0();
        if (m0 != null) {
            m0.l(charSequence);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        s71 s71Var = this.I0;
        if ((s71Var != null && s71Var.U(drawable)) || super.verifyDrawable(drawable)) {
            return true;
        }
        return false;
    }
}
