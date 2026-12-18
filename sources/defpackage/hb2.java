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
public abstract class hb2 extends ib2 {
    public final View H0;
    public y61 I0;
    public final ImageReceiver J0;
    public final ld0 K0;
    public final job L0;

    public hb2(f6c f6cVar, Context context, boolean z) {
        super(f6cVar, context, z);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J0 = imageReceiver;
        this.K0 = new ld0((f6c) null);
        job jobVar = new job(null, false);
        this.L0 = jobVar;
        imageReceiver.p0(cm.u / 2);
        jobVar.a = false;
        View view = new View(context);
        this.H0 = view;
        view.setBackground(j6c.c0(j6c.p1(0.1f, -16777216), 7, cm.M(16.0f)));
        view.setVisibility(8);
        addView(view);
    }

    @Override
    public final void J(Canvas canvas) {
        super.J(canvas);
        y61 m0 = m0();
        if (m0 != null) {
            k0();
            canvas.save();
            canvas.translate((this.M / 2.0f) + this.C0, getPaddingTop() + this.D0);
            m0.o(canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean U() {
        y61 m0 = m0();
        if (m0 != null && m0.M != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int Y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb2.Y():int");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent, boolean z) {
        y61 m0 = m0();
        if (z && m0 != null) {
            if (m0.g((this.M / 2.0f) + this.C0, this.D0 + getPaddingTop(), motionEvent)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void b0() {
        float M;
        y61 m0 = m0();
        if (m0 != null) {
            ug7 ug7Var = m0.i;
            if (cm.R1()) {
                M = cm.R0() * 0.6f;
            } else {
                M = (cm.q.x * 0.62f) - cm.M(34.0f);
            }
            int z = y40.z(64.0f, (cm.q.y - a.getCurrentActionBarHeight()) - cm.m, (int) M);
            m0.n = z;
            int w = (int) (m0.w(ug7Var) * z);
            m0.n = w;
            m0.o = w - cm.M(106.0f);
            m0.T(ug7Var);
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

    public v61 getBounce() {
        return this.e;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public mg7 getCurrentPosition() {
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
        y61 m0 = m0();
        if (m0 != null && m0.S()) {
            return true;
        }
        return false;
    }

    @Override
    public final q8 j0(ug7 ug7Var, boolean z) {
        y61 y61Var = this.I0;
        if (y61Var == null) {
            y61 l0 = l0();
            this.I0 = l0;
            return l0;
        }
        return y61Var;
    }

    @Override
    public final void k0() {
        super.k0();
        y61 m0 = m0();
        if (m0 != null) {
            float f = this.C0;
            float f2 = this.D0;
            m0.k = f;
            m0.l = f2;
        }
    }

    public abstract y61 l0();

    public final y61 m0() {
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
        y61 m0 = m0();
        if (m0 != null) {
            k0();
            RectF rectF = m0.t;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = getPaddingTop() + this.D0;
            this.H0.layout((int) (rectF.left + f), (int) (rectF.top + paddingTop), (int) (rectF.right + f), (int) (rectF.bottom + paddingTop));
        }
    }

    @Override
    public final void v(ug7 ug7Var, boolean z, boolean z2) {
        int i;
        ImageReceiver imageReceiver = this.J0;
        imageReceiver.M(0);
        imageReceiver.e();
        super.v(ug7Var, z, z2);
        y61 m0 = m0();
        if (m0 != null) {
            i = 0;
        } else {
            i = 8;
        }
        this.H0.setVisibility(i);
        if (m0 != null) {
            if (m0.i != ug7Var) {
                m0.a0 = null;
            }
            m0.i = ug7Var;
            m0.j = m0.F(ug7Var);
            m0.f0 = false;
            x61 x61Var = m0.H;
            if (x61Var != null && z2) {
                cn.release(x61Var.i.a, x61Var.h);
                m0.H = null;
                m0.C = false;
            }
            m0.P(ug7Var, z2);
            return;
        }
        imageReceiver.y0 = true;
        imageReceiver.k1 = null;
        imageReceiver.f0(null);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        y61 y61Var = this.I0;
        if ((y61Var != null && y61Var.U(drawable)) || super.verifyDrawable(drawable)) {
            return true;
        }
        return false;
    }

    @Override
    public final void w(CharSequence charSequence) {
        y61 m0 = m0();
        if (m0 != null) {
            m0.l(charSequence);
        }
    }
}
