package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.telegram.messenger.Utilities;
public abstract class o74 extends FrameLayout {
    public static final List u0 = Arrays.asList(-90, 0, 90, 180);
    public boolean H;
    public boolean I;
    public boolean J;
    public m74 K;
    public PointF L;
    public n74 M;
    public final j74 N;
    public final UUID O;
    public boolean P;
    public int Q;
    public int R;
    public l23 S;
    public float T;
    public ValueAnimator U;
    public ValueAnimator V;
    public int W;
    public final m61 a;
    public int a0;
    public float b;
    public final j74 b0;
    public float c;
    public final j74 c0;
    public float d;
    public int d0;
    public float e;
    public int e0;
    public float f;
    public ValueAnimator f0;
    public ValueAnimator g0;
    public float h;
    public boolean h0;
    public boolean i0;
    public final float[] j0;
    public final float[] k0;
    public final float[] l0;
    public float m0;
    public boolean n;
    public float n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public boolean r;
    public FrameLayout r0;
    public boolean s;
    public float s0;
    public ValueAnimator t0;
    public boolean w;
    public boolean x;
    public boolean y;

    public o74(Context context, PointF pointF) {
        super(context);
        this.a = new m61(this);
        this.n = false;
        this.r = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.N = new Runnable(this) {
            public final o74 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                o74 o74Var = this.b;
                switch (b) {
                    case 0:
                        o74Var.J = true;
                        if (o74Var.K != null) {
                            try {
                                o74Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            o74Var.K.A(o74Var);
                            return;
                        }
                        return;
                    case 1:
                        o74Var.n();
                        return;
                    default:
                        o74Var.o();
                        return;
                }
            }
        };
        this.P = true;
        this.Q = 0;
        this.R = -1;
        this.W = 0;
        this.a0 = 0;
        this.b0 = new Runnable(this) {
            public final o74 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                o74 o74Var = this.b;
                switch (b) {
                    case 0:
                        o74Var.J = true;
                        if (o74Var.K != null) {
                            try {
                                o74Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            o74Var.K.A(o74Var);
                            return;
                        }
                        return;
                    case 1:
                        o74Var.n();
                        return;
                    default:
                        o74Var.o();
                        return;
                }
            }
        };
        this.c0 = new Runnable(this) {
            public final o74 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                o74 o74Var = this.b;
                switch (b) {
                    case 0:
                        o74Var.J = true;
                        if (o74Var.K != null) {
                            try {
                                o74Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            o74Var.K.A(o74Var);
                            return;
                        }
                        return;
                    case 1:
                        o74Var.n();
                        return;
                    default:
                        o74Var.o();
                        return;
                }
            }
        };
        this.j0 = new float[2];
        this.k0 = new float[2];
        this.l0 = new float[2];
        this.m0 = 1.0f;
        this.q0 = false;
        this.s0 = 1.0f;
        this.O = UUID.randomUUID();
        this.L = pointF;
    }

    public n74 a() {
        yd9 yd9Var = new yd9(this, getContext(), (byte) 0);
        yd9Var.r = new RectF();
        return yd9Var;
    }

    public final float b() {
        return (float) ((Math.abs(Math.sin((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredWidth()) + (Math.abs(Math.cos((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredHeight()));
    }

    public final boolean c(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        float f7;
        boolean z2;
        float f8;
        boolean z3;
        boolean z4;
        m74 m74Var;
        m74 m74Var2;
        m74 m74Var3;
        m74 m74Var4;
        if (getParent() != null) {
            float scaleX = ((View) getParent()).getScaleX();
            if (z) {
                f5 = (f + f3) / 2.0f;
                f6 = (f2 + f4) / 2.0f;
            } else {
                f5 = f;
                f6 = f2;
            }
            float f9 = (f5 - this.f) / scaleX;
            float f10 = (f6 - this.h) / scaleX;
            float hypot = (float) Math.hypot(f9, f10);
            if (this.n) {
                f7 = 6.0f;
            } else {
                f7 = 16.0f;
            }
            if (hypot > f7 || z) {
                nm.r(this.N);
                e(f9, f10);
                if (z) {
                    float a = lvh.a(f, f2, f3, f4);
                    float a2 = lvh.a(this.b, this.c, this.d, this.e);
                    if (a2 > 0.0f) {
                        j(a / a2);
                    }
                    f(this.n0 + ((float) Math.toDegrees(Math.atan2(f2 - f4, f - f3) - Math.atan2(this.c - this.e, this.b - this.d))));
                }
                this.b = f;
                this.c = f2;
                this.f = f5;
                this.h = f6;
                if (z) {
                    this.d = f3;
                    this.e = f4;
                }
                this.n = true;
                if ((getParent() instanceof h74) && (this.W != 0 || this.a0 != 0)) {
                    ((h74) getParent()).invalidate();
                }
                if (!this.x && (m74Var4 = this.K) != null) {
                    this.x = true;
                    m74Var4.C();
                }
                if (!this.y && z && (m74Var3 = this.K) != null) {
                    this.y = true;
                    m74Var3.g();
                }
                if (this.y && !z && (m74Var2 = this.K) != null) {
                    this.y = false;
                    m74Var2.f();
                }
                if (!this.q0 && !this.H && (m74Var = this.K) != null) {
                    m74Var.i(this);
                    this.H = true;
                }
                m74 m74Var5 = this.K;
                if (m74Var5 != null) {
                    if (mob.x(getHeight(), 2.0f, scaleX, this.L.y) < nm.M(66.0f)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    m74Var5.B(z3);
                    m74 m74Var6 = this.K;
                    if (h50.B(getHeight(), 2.0f, scaleX, this.L.y) > ((View) getParent()).getHeight() - nm.M(114.0f)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    m74Var6.d(z4);
                }
                m74 m74Var7 = this.K;
                if ((m74Var7 == null || m74Var7.o()) && !z && lvh.a(f5, f6, ((View) getParent()).getWidth() / 2.0f, ((View) getParent()).getHeight() - nm.M(76.0f)) < nm.M(32.0f)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.I != z2) {
                    ValueAnimator valueAnimator = this.t0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.t0 = null;
                    }
                    float f11 = this.s0;
                    if (z2) {
                        f8 = 0.5f;
                    } else {
                        f8 = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f11, f8);
                    this.t0 = ofFloat;
                    ofFloat.addUpdateListener(new k74(this, (byte) 1));
                    this.t0.setInterpolator(i63.h);
                    this.t0.setDuration(280L);
                    this.t0.start();
                    this.I = z2;
                    m74 m74Var8 = this.K;
                    if (m74Var8 != null) {
                        m74Var8.j(z2);
                    }
                }
                this.a.c(false);
                return true;
            }
        }
        return false;
    }

    public final void d(boolean z) {
        m74 m74Var;
        m74 m74Var2;
        if (this.x) {
            this.K.e(this.I);
            this.x = false;
        }
        this.y = false;
        if (!z && !this.J && !this.n && !this.w && !this.H && (m74Var2 = this.K) != null) {
            m74Var2.i(this);
        }
        if (this.n && (m74Var = this.K) != null) {
            m74Var.B(false);
            this.K.d(false);
        }
        nm.r(this.N);
        this.J = false;
        this.n = false;
        this.w = false;
        this.r = true;
        this.s = false;
        this.H = false;
        this.R = this.Q;
        l23 l23Var = this.S;
        if (l23Var != null) {
            nm.r(l23Var);
            this.S = null;
        }
        this.d0 = this.W;
        nm.r(this.b0);
        this.e0 = this.a0;
        nm.r(this.c0);
        if (getParent() instanceof h74) {
            ((h74) getParent()).invalidate();
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        float a = this.a.a(getBounceScale());
        canvas.save();
        canvas.scale(a, a, getWidth() / 2.0f, getHeight() / 2.0f);
        if (getParent() instanceof View) {
            View view = (View) getParent();
            if (this instanceof uz9) {
                float f = this.s0;
                canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
            } else {
                float width = (view.getWidth() / 2.0f) - getX();
                float height = (view.getHeight() - nm.M(76.0f)) - getY();
                float f2 = this.s0;
                canvas.scale(f2, f2, width, height);
            }
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(float r10, float r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o74.e(float, float):void");
    }

    public final void f(float f) {
        if (this.W != 0) {
            this.d0 = 0;
            n();
        }
        if (this.a0 != 0) {
            this.e0 = 0;
            o();
        }
        this.n0 = f;
        if (!this.P) {
            if (!this.h0) {
                Iterator it = u0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    int intValue = ((Integer) it.next()).intValue();
                    if (Math.abs(intValue - f) < 4.0f) {
                        if (this.R != intValue) {
                            this.R = intValue;
                            l23 l23Var = this.S;
                            if (l23Var != null) {
                                nm.r(l23Var);
                            }
                            l23 l23Var2 = new l23(this, intValue, (byte) 7);
                            this.S = l23Var2;
                            nm.i3(l23Var2, 250L);
                        }
                    }
                }
            }
        } else if (Math.abs(this.Q - f) < 12.0f && !this.h0) {
            if (this.U != null) {
                f = this.T;
            } else {
                f = this.Q;
            }
        } else {
            this.R = -1;
            l23 l23Var3 = this.S;
            if (l23Var3 != null) {
                nm.r(l23Var3);
                this.S = null;
            }
            ValueAnimator valueAnimator = this.U;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.V;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            this.V = duration;
            duration.setInterpolator(i63.f);
            this.V.addUpdateListener(new k74(this, (byte) 0));
            this.V.addListener(new l74(this, (byte) 3));
            this.V.start();
            this.P = false;
        }
        ValueAnimator valueAnimator3 = this.V;
        if (valueAnimator3 != null) {
            f = nm.d2(0.0f, f, valueAnimator3.getAnimatedFraction());
        }
        g(f);
    }

    public final void g(float f) {
        setRotation(f);
        if (this.W != 0 || this.a0 != 0) {
            k();
        }
        m();
    }

    public float getBounceScale() {
        return 0.04f;
    }

    public float getMaxScale() {
        return 100.0f;
    }

    public float getMinScale() {
        return 0.0f;
    }

    public PointF getPosition() {
        return this.L;
    }

    public float getPositionX() {
        float f;
        float f2 = this.L.x;
        if (getParent() != null) {
            View view = (View) getParent();
            int i = this.W;
            if (i == 1) {
                f = (getScaleX() * ((p() / 2.0f) - getStickyPaddingLeft())) + nm.M(8.0f);
            } else if (i == 2) {
                f = view.getMeasuredWidth() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredWidth() - nm.M(8.0f)) - (getScaleX() * (getStickyPaddingRight() + (p() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                return nm.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
            if (f != 0.0f) {
                return f;
            }
        }
        return f2;
    }

    public float getPositionY() {
        float f;
        float f2 = this.L.y;
        if (getParent() != null) {
            View view = (View) getParent();
            int i = this.a0;
            if (i == 1) {
                f = (getScaleY() * ((b() / 2.0f) - getStickyPaddingTop())) + nm.M(64.0f);
            } else if (i == 2) {
                f = view.getMeasuredHeight() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredHeight() - nm.M(64.0f)) - (getScaleY() * (getStickyPaddingBottom() + (b() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                return nm.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
            if (f != 0.0f) {
                return f;
            }
        }
        return f2;
    }

    public float getScale() {
        return getScaleX();
    }

    public ag9 getSelectionBounds() {
        return new ag9(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public float getStickyPaddingBottom() {
        return 0.0f;
    }

    public float getStickyPaddingLeft() {
        return 0.0f;
    }

    public float getStickyPaddingRight() {
        return 0.0f;
    }

    public float getStickyPaddingTop() {
        return 0.0f;
    }

    public final int getStickyX() {
        return this.W;
    }

    public final int getStickyY() {
        return this.a0;
    }

    public UUID getUUID() {
        return this.O;
    }

    public final void h(float... fArr) {
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(fArr).setDuration(150L);
        this.f0 = duration;
        duration.setInterpolator(i63.f);
        this.f0.addUpdateListener(new k74(this, (byte) 3));
        this.f0.addListener(new l74(this, (byte) 0));
        this.f0.start();
    }

    public final void i(float... fArr) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(fArr).setDuration(150L);
        this.g0 = duration;
        duration.setInterpolator(i63.f);
        this.g0.addUpdateListener(new k74(this, (byte) 4));
        this.g0.addListener(new l74(this, (byte) 1));
        this.g0.start();
    }

    @Override
    public final boolean isSelected() {
        return this.q0;
    }

    public final void j(float f) {
        boolean z;
        float f2 = this.m0;
        float f3 = f * f2;
        this.m0 = f3;
        float i = Utilities.i(Math.max(f3, 0.1f), getMaxScale(), getMinScale());
        if (!(this instanceof zd9)) {
            boolean z2 = false;
            if (i < getMaxScale() && i > getMinScale()) {
                z = false;
            } else {
                z = true;
            }
            if (f2 >= getMaxScale() || f2 <= getMinScale()) {
                z2 = true;
            }
            if (z != z2) {
                try {
                    performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
        setScaleX(i);
        setScaleY(i);
    }

    public void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
    }

    public final void l(FrameLayout frameLayout, boolean z) {
        if (this.q0 != z) {
            this.q0 = z;
            ValueAnimator valueAnimator = this.p0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.p0 = null;
            }
            float f = 0.0f;
            if (this.M == null) {
                if (z || frameLayout != null) {
                    n74 a = a();
                    this.M = a;
                    a.f = !this.h0;
                    a.invalidate();
                    frameLayout.addView(this.M);
                    this.o0 = 0.0f;
                } else {
                    return;
                }
            }
            this.M.b();
            float f2 = this.o0;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.p0 = ofFloat;
            ofFloat.addUpdateListener(new k74(this, (byte) 2));
            this.p0.addListener(new l74(this, (byte) 4));
            this.p0.setDuration(280L);
            this.p0.setInterpolator(i63.h);
            this.p0.start();
        }
    }

    public final void m() {
        n74 n74Var = this.M;
        if (n74Var != null) {
            n74Var.b();
        }
    }

    public final void n() {
        nm.r(this.b0);
        int i = this.W;
        int i2 = this.d0;
        if (i == i2) {
            return;
        }
        this.W = i2;
        if (getParent() instanceof h74) {
            ((h74) getParent()).invalidate();
        }
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.d0 == 0) {
            h(1.0f, 0.0f);
            return;
        }
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        h(0.0f, 1.0f);
    }

    public final void o() {
        nm.r(this.c0);
        int i = this.a0;
        int i2 = this.e0;
        if (i == i2) {
            return;
        }
        this.a0 = i2;
        if (getParent() instanceof h74) {
            ((h74) getParent()).invalidate();
        }
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.e0 == 0) {
            i(1.0f, 0.0f);
            return;
        }
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        i(0.0f, 1.0f);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.K.p();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o74.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final float p() {
        return (float) ((Math.abs(Math.sin((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredHeight()) + (Math.abs(Math.cos((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredWidth()));
    }

    public void setDelegate(m74 m74Var) {
        this.K = m74Var;
    }

    public void setPosition(PointF pointF) {
        this.L = pointF;
        k();
    }

    public void setScale(float f) {
        this.m0 = f;
        setScaleX(f);
        setScaleY(f);
    }

    public void setSelectionVisibility(boolean z) {
        int i;
        n74 n74Var = this.M;
        if (n74Var == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        n74Var.setVisibility(i);
    }

    public void setStickyX(int i) {
        this.d0 = i;
        this.W = i;
    }

    public void setStickyY(int i) {
        this.e0 = i;
        this.a0 = i;
    }

    public void setIsVideo(boolean z) {
    }
}
