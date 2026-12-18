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
public abstract class ca4 extends FrameLayout {
    public static final List u0 = Arrays.asList(-90, 0, 90, 180);
    public boolean H;
    public boolean I;
    public boolean J;
    public aa4 K;
    public PointF L;
    public ba4 M;
    public final x94 N;
    public final UUID O;
    public boolean P;
    public int Q;
    public int R;
    public k43 S;
    public float T;
    public ValueAnimator U;
    public ValueAnimator V;
    public int W;
    public final v61 a;
    public int a0;
    public float b;
    public final x94 b0;
    public float c;
    public final x94 c0;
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

    public ca4(Context context, PointF pointF) {
        super(context);
        this.a = new v61(this);
        this.n = false;
        this.r = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.N = new Runnable(this) {
            public final ca4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ca4 ca4Var = this.b;
                switch (b) {
                    case 0:
                        ca4Var.J = true;
                        if (ca4Var.K != null) {
                            try {
                                ca4Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            ca4Var.K.A(ca4Var);
                            return;
                        }
                        return;
                    case 1:
                        ca4Var.n();
                        return;
                    default:
                        ca4Var.o();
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
            public final ca4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ca4 ca4Var = this.b;
                switch (b) {
                    case 0:
                        ca4Var.J = true;
                        if (ca4Var.K != null) {
                            try {
                                ca4Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            ca4Var.K.A(ca4Var);
                            return;
                        }
                        return;
                    case 1:
                        ca4Var.n();
                        return;
                    default:
                        ca4Var.o();
                        return;
                }
            }
        };
        this.c0 = new Runnable(this) {
            public final ca4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ca4 ca4Var = this.b;
                switch (b) {
                    case 0:
                        ca4Var.J = true;
                        if (ca4Var.K != null) {
                            try {
                                ca4Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            ca4Var.K.A(ca4Var);
                            return;
                        }
                        return;
                    case 1:
                        ca4Var.n();
                        return;
                    default:
                        ca4Var.o();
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

    public ba4 a() {
        sj9 sj9Var = new sj9(this, getContext(), (byte) 0);
        sj9Var.r = new RectF();
        return sj9Var;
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
        aa4 aa4Var;
        aa4 aa4Var2;
        aa4 aa4Var3;
        aa4 aa4Var4;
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
                cm.r(this.N);
                e(f9, f10);
                if (z) {
                    float a = cff.a(f, f2, f3, f4);
                    float a2 = cff.a(this.b, this.c, this.d, this.e);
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
                if ((getParent() instanceof v94) && (this.W != 0 || this.a0 != 0)) {
                    ((v94) getParent()).invalidate();
                }
                if (!this.x && (aa4Var4 = this.K) != null) {
                    this.x = true;
                    aa4Var4.C();
                }
                if (!this.y && z && (aa4Var3 = this.K) != null) {
                    this.y = true;
                    aa4Var3.g();
                }
                if (this.y && !z && (aa4Var2 = this.K) != null) {
                    this.y = false;
                    aa4Var2.f();
                }
                if (!this.q0 && !this.H && (aa4Var = this.K) != null) {
                    aa4Var.i(this);
                    this.H = true;
                }
                aa4 aa4Var5 = this.K;
                if (aa4Var5 != null) {
                    if (cyb.x(getHeight(), 2.0f, scaleX, this.L.y) < cm.M(66.0f)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    aa4Var5.B(z3);
                    aa4 aa4Var6 = this.K;
                    if (y40.B(getHeight(), 2.0f, scaleX, this.L.y) > ((View) getParent()).getHeight() - cm.M(114.0f)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    aa4Var6.d(z4);
                }
                aa4 aa4Var7 = this.K;
                if ((aa4Var7 == null || aa4Var7.o()) && !z && cff.a(f5, f6, ((View) getParent()).getWidth() / 2.0f, ((View) getParent()).getHeight() - cm.M(76.0f)) < cm.M(32.0f)) {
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
                    ofFloat.addUpdateListener(new y94(this, (byte) 1));
                    this.t0.setInterpolator(i83.h);
                    this.t0.setDuration(280L);
                    this.t0.start();
                    this.I = z2;
                    aa4 aa4Var8 = this.K;
                    if (aa4Var8 != null) {
                        aa4Var8.j(z2);
                    }
                }
                this.a.c(false);
                return true;
            }
        }
        return false;
    }

    public final void d(boolean z) {
        aa4 aa4Var;
        aa4 aa4Var2;
        if (this.x) {
            this.K.e(this.I);
            this.x = false;
        }
        this.y = false;
        if (!z && !this.J && !this.n && !this.w && !this.H && (aa4Var2 = this.K) != null) {
            aa4Var2.i(this);
        }
        if (this.n && (aa4Var = this.K) != null) {
            aa4Var.B(false);
            this.K.d(false);
        }
        cm.r(this.N);
        this.J = false;
        this.n = false;
        this.w = false;
        this.r = true;
        this.s = false;
        this.H = false;
        this.R = this.Q;
        k43 k43Var = this.S;
        if (k43Var != null) {
            cm.r(k43Var);
            this.S = null;
        }
        this.d0 = this.W;
        cm.r(this.b0);
        this.e0 = this.a0;
        cm.r(this.c0);
        if (getParent() instanceof v94) {
            ((v94) getParent()).invalidate();
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        float a = this.a.a(getBounceScale());
        canvas.save();
        canvas.scale(a, a, getWidth() / 2.0f, getHeight() / 2.0f);
        if (getParent() instanceof View) {
            View view = (View) getParent();
            if (this instanceof d6a) {
                float f = this.s0;
                canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
            } else {
                float width = (view.getWidth() / 2.0f) - getX();
                float height = (view.getHeight() - cm.M(76.0f)) - getY();
                float f2 = this.s0;
                canvas.scale(f2, f2, width, height);
            }
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(float r10, float r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca4.e(float, float):void");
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
                            k43 k43Var = this.S;
                            if (k43Var != null) {
                                cm.r(k43Var);
                            }
                            k43 k43Var2 = new k43(this, intValue, (byte) 7);
                            this.S = k43Var2;
                            cm.g3(k43Var2, 250L);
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
            k43 k43Var3 = this.S;
            if (k43Var3 != null) {
                cm.r(k43Var3);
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
            duration.setInterpolator(i83.f);
            this.V.addUpdateListener(new y94(this, (byte) 0));
            this.V.addListener(new z94(this, (byte) 3));
            this.V.start();
            this.P = false;
        }
        ValueAnimator valueAnimator3 = this.V;
        if (valueAnimator3 != null) {
            f = cm.c2(0.0f, f, valueAnimator3.getAnimatedFraction());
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
                f = (getScaleX() * ((p() / 2.0f) - getStickyPaddingLeft())) + cm.M(8.0f);
            } else if (i == 2) {
                f = view.getMeasuredWidth() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredWidth() - cm.M(8.0f)) - (getScaleX() * (getStickyPaddingRight() + (p() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                return cm.U1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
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
                f = (getScaleY() * ((b() / 2.0f) - getStickyPaddingTop())) + cm.M(64.0f);
            } else if (i == 2) {
                f = view.getMeasuredHeight() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredHeight() - cm.M(64.0f)) - (getScaleY() * (getStickyPaddingBottom() + (b() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                return cm.U1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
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

    public yl9 getSelectionBounds() {
        return new yl9(0.0f, 0.0f, 0.0f, 0.0f);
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
        duration.setInterpolator(i83.f);
        this.f0.addUpdateListener(new y94(this, (byte) 3));
        this.f0.addListener(new z94(this, (byte) 0));
        this.f0.start();
    }

    public final void i(float... fArr) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(fArr).setDuration(150L);
        this.g0 = duration;
        duration.setInterpolator(i83.f);
        this.g0.addUpdateListener(new y94(this, (byte) 4));
        this.g0.addListener(new z94(this, (byte) 1));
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
        if (!(this instanceof tj9)) {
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
                    ba4 a = a();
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
            ofFloat.addUpdateListener(new y94(this, (byte) 2));
            this.p0.addListener(new z94(this, (byte) 4));
            this.p0.setDuration(280L);
            this.p0.setInterpolator(i83.h);
            this.p0.start();
        }
    }

    public final void m() {
        ba4 ba4Var = this.M;
        if (ba4Var != null) {
            ba4Var.b();
        }
    }

    public final void n() {
        cm.r(this.b0);
        int i = this.W;
        int i2 = this.d0;
        if (i == i2) {
            return;
        }
        this.W = i2;
        if (getParent() instanceof v94) {
            ((v94) getParent()).invalidate();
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
        cm.r(this.c0);
        int i = this.a0;
        int i2 = this.e0;
        if (i == i2) {
            return;
        }
        this.a0 = i2;
        if (getParent() instanceof v94) {
            ((v94) getParent()).invalidate();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca4.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final float p() {
        return (float) ((Math.abs(Math.sin((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredHeight()) + (Math.abs(Math.cos((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredWidth()));
    }

    public void setDelegate(aa4 aa4Var) {
        this.K = aa4Var;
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
        ba4 ba4Var = this.M;
        if (ba4Var == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        ba4Var.setVisibility(i);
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
