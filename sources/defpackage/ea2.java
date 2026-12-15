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
public abstract class ea2 extends fa2 {
    public final View E0;
    public h61 F0;
    public final ImageReceiver G0;
    public final ad0 H0;
    public final ogb I0;

    public ea2(yxb yxbVar, Context context, boolean z) {
        super(yxbVar, context, z);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.G0 = imageReceiver;
        this.H0 = new ad0((yxb) null);
        ogb ogbVar = new ogb(null, false);
        this.I0 = ogbVar;
        imageReceiver.q0(bm.u / 2);
        ogbVar.a = false;
        View view = new View(context);
        this.E0 = view;
        view.setBackground(cyb.c0(cyb.p1(0.1f, -16777216), 7, bm.M(16.0f)));
        view.setVisibility(8);
        addView(view);
    }

    @Override
    public final void L(Canvas canvas) {
        super.L(canvas);
        h61 m0 = m0();
        if (m0 != null) {
            k0();
            canvas.save();
            canvas.translate((this.J / 2.0f) + this.z0, getPaddingTop() + this.A0);
            m0.o(canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean V() {
        h61 m0 = m0();
        if (m0 != null && m0.M != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea2.Z():int");
    }

    @Override
    public final boolean a0(MotionEvent motionEvent, boolean z) {
        h61 m0 = m0();
        if (z && m0 != null) {
            if (m0.g((this.J / 2.0f) + this.z0, this.A0 + getPaddingTop(), motionEvent)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void c0() {
        float M;
        h61 m0 = m0();
        if (m0 != null) {
            ab7 ab7Var = m0.i;
            if (bm.R1()) {
                M = bm.R0() * 0.6f;
            } else {
                M = (bm.q.x * 0.62f) - bm.M(34.0f);
            }
            int z = o40.z(64.0f, (bm.q.y - a.getCurrentActionBarHeight()) - bm.m, (int) M);
            m0.n = z;
            int w = (int) (m0.w(ab7Var) * z);
            m0.n = w;
            m0.o = w - bm.M(106.0f);
            m0.T(ab7Var);
            m0.e.q0(m0.u());
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.E0) {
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

    public e61 getBounce() {
        return this.e;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public sa7 getCurrentPosition() {
        return null;
    }

    public Paint getDimPaint() {
        if (this.n0 > 0.0f) {
            return this.o0;
        }
        return null;
    }

    @Override
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public ImageReceiver getPhotoImage() {
        return this.G0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override
    public final boolean h0() {
        h61 m0 = m0();
        if (m0 != null && m0.S()) {
            return true;
        }
        return false;
    }

    @Override
    public final q8 j0(ab7 ab7Var, boolean z) {
        h61 h61Var = this.F0;
        if (h61Var == null) {
            h61 l0 = l0();
            this.F0 = l0;
            return l0;
        }
        return h61Var;
    }

    @Override
    public final void k0() {
        super.k0();
        h61 m0 = m0();
        if (m0 != null) {
            float f = this.z0;
            float f2 = this.A0;
            m0.k = f;
            m0.l = f2;
        }
    }

    public abstract h61 l0();

    public final h61 m0() {
        if (this.y0 != null) {
            return this.F0;
        }
        return null;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G0.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G0.K();
        this.I0.g();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        h61 m0 = m0();
        if (m0 != null) {
            k0();
            RectF rectF = m0.t;
            float f = (this.J / 2.0f) + this.z0;
            float paddingTop = getPaddingTop() + this.A0;
            this.E0.layout((int) (rectF.left + f), (int) (rectF.top + paddingTop), (int) (rectF.right + f), (int) (rectF.bottom + paddingTop));
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        h61 h61Var = this.F0;
        if ((h61Var != null && h61Var.U(drawable)) || super.verifyDrawable(drawable)) {
            return true;
        }
        return false;
    }

    @Override
    public final void w(ab7 ab7Var, boolean z, boolean z2) {
        int i;
        ImageReceiver imageReceiver = this.G0;
        imageReceiver.N(0);
        imageReceiver.e();
        super.w(ab7Var, z, z2);
        h61 m0 = m0();
        if (m0 != null) {
            i = 0;
        } else {
            i = 8;
        }
        this.E0.setVisibility(i);
        if (m0 != null) {
            if (m0.i != ab7Var) {
                m0.a0 = null;
            }
            m0.i = ab7Var;
            m0.j = m0.F(ab7Var);
            m0.f0 = false;
            g61 g61Var = m0.H;
            if (g61Var != null && z2) {
                bn.release(g61Var.i.a, g61Var.h);
                m0.H = null;
                m0.C = false;
            }
            m0.P(ab7Var, z2);
            return;
        }
        imageReceiver.v0 = true;
        imageReceiver.h1 = null;
        imageReceiver.g0(null);
    }

    @Override
    public final void y(CharSequence charSequence) {
        h61 m0 = m0();
        if (m0 != null) {
            m0.l(charSequence);
        }
    }
}
