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
public abstract class p54 extends FrameLayout {
    public static final List u0 = Arrays.asList(-90, 0, 90, 180);
    public boolean H;
    public boolean I;
    public boolean J;
    public n54 K;
    public PointF L;
    public o54 M;
    public final k54 N;
    public final UUID O;
    public boolean P;
    public int Q;
    public int R;
    public w03 S;
    public float T;
    public ValueAnimator U;
    public ValueAnimator V;
    public int W;
    public final a61 a;
    public int a0;
    public float b;
    public final k54 b0;
    public float c;
    public final k54 c0;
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

    public p54(Context context, PointF pointF) {
        super(context);
        this.a = new a61(this);
        this.n = false;
        this.r = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.N = new Runnable(this) {
            public final p54 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                p54 p54Var = this.b;
                switch (b) {
                    case 0:
                        p54Var.J = true;
                        if (p54Var.K != null) {
                            try {
                                p54Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            p54Var.K.A(p54Var);
                            return;
                        }
                        return;
                    case 1:
                        p54Var.n();
                        return;
                    default:
                        p54Var.o();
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
            public final p54 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                p54 p54Var = this.b;
                switch (b) {
                    case 0:
                        p54Var.J = true;
                        if (p54Var.K != null) {
                            try {
                                p54Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            p54Var.K.A(p54Var);
                            return;
                        }
                        return;
                    case 1:
                        p54Var.n();
                        return;
                    default:
                        p54Var.o();
                        return;
                }
            }
        };
        this.c0 = new Runnable(this) {
            public final p54 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                p54 p54Var = this.b;
                switch (b) {
                    case 0:
                        p54Var.J = true;
                        if (p54Var.K != null) {
                            try {
                                p54Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            p54Var.K.A(p54Var);
                            return;
                        }
                        return;
                    case 1:
                        p54Var.n();
                        return;
                    default:
                        p54Var.o();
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

    public o54 a() {
        n89 n89Var = new n89(this, getContext(), (byte) 0);
        n89Var.r = new RectF();
        return n89Var;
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
        n54 n54Var;
        n54 n54Var2;
        n54 n54Var3;
        n54 n54Var4;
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
                pm.r(this.N);
                e(f9, f10);
                if (z) {
                    float a = n3i.a(f, f2, f3, f4);
                    float a2 = n3i.a(this.b, this.c, this.d, this.e);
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
                if ((getParent() instanceof i54) && (this.W != 0 || this.a0 != 0)) {
                    ((i54) getParent()).invalidate();
                }
                if (!this.x && (n54Var4 = this.K) != null) {
                    this.x = true;
                    n54Var4.C();
                }
                if (!this.y && z && (n54Var3 = this.K) != null) {
                    this.y = true;
                    n54Var3.g();
                }
                if (this.y && !z && (n54Var2 = this.K) != null) {
                    this.y = false;
                    n54Var2.f();
                }
                if (!this.q0 && !this.H && (n54Var = this.K) != null) {
                    n54Var.i(this);
                    this.H = true;
                }
                n54 n54Var5 = this.K;
                if (n54Var5 != null) {
                    if (loa.x(getHeight(), 2.0f, scaleX, this.L.y) < pm.M(66.0f)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    n54Var5.B(z3);
                    n54 n54Var6 = this.K;
                    if (c50.B(getHeight(), 2.0f, scaleX, this.L.y) > ((View) getParent()).getHeight() - pm.M(114.0f)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    n54Var6.d(z4);
                }
                n54 n54Var7 = this.K;
                if ((n54Var7 == null || n54Var7.o()) && !z && n3i.a(f5, f6, ((View) getParent()).getWidth() / 2.0f, ((View) getParent()).getHeight() - pm.M(76.0f)) < pm.M(32.0f)) {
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
                    ofFloat.addUpdateListener(new l54(this, (byte) 1));
                    this.t0.setInterpolator(t43.h);
                    this.t0.setDuration(280L);
                    this.t0.start();
                    this.I = z2;
                    n54 n54Var8 = this.K;
                    if (n54Var8 != null) {
                        n54Var8.j(z2);
                    }
                }
                this.a.c(false);
                return true;
            }
        }
        return false;
    }

    public final void d(boolean z) {
        n54 n54Var;
        n54 n54Var2;
        if (this.x) {
            this.K.e(this.I);
            this.x = false;
        }
        this.y = false;
        if (!z && !this.J && !this.n && !this.w && !this.H && (n54Var2 = this.K) != null) {
            n54Var2.i(this);
        }
        if (this.n && (n54Var = this.K) != null) {
            n54Var.B(false);
            this.K.d(false);
        }
        pm.r(this.N);
        this.J = false;
        this.n = false;
        this.w = false;
        this.r = true;
        this.s = false;
        this.H = false;
        this.R = this.Q;
        w03 w03Var = this.S;
        if (w03Var != null) {
            pm.r(w03Var);
            this.S = null;
        }
        this.d0 = this.W;
        pm.r(this.b0);
        this.e0 = this.a0;
        pm.r(this.c0);
        if (getParent() instanceof i54) {
            ((i54) getParent()).invalidate();
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        float a = this.a.a(getBounceScale());
        canvas.save();
        canvas.scale(a, a, getWidth() / 2.0f, getHeight() / 2.0f);
        if (getParent() instanceof View) {
            View view = (View) getParent();
            if (this instanceof wt9) {
                float f = this.s0;
                canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
            } else {
                float width = (view.getWidth() / 2.0f) - getX();
                float height = (view.getHeight() - pm.M(76.0f)) - getY();
                float f2 = this.s0;
                canvas.scale(f2, f2, width, height);
            }
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(float r10, float r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p54.e(float, float):void");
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
                            w03 w03Var = this.S;
                            if (w03Var != null) {
                                pm.r(w03Var);
                            }
                            w03 w03Var2 = new w03(this, intValue, (byte) 7);
                            this.S = w03Var2;
                            pm.i3(w03Var2, 250L);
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
            w03 w03Var3 = this.S;
            if (w03Var3 != null) {
                pm.r(w03Var3);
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
            duration.setInterpolator(t43.f);
            this.V.addUpdateListener(new l54(this, (byte) 0));
            this.V.addListener(new m54(this, (byte) 3));
            this.V.start();
            this.P = false;
        }
        ValueAnimator valueAnimator3 = this.V;
        if (valueAnimator3 != null) {
            f = pm.d2(0.0f, f, valueAnimator3.getAnimatedFraction());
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
                f = (getScaleX() * ((p() / 2.0f) - getStickyPaddingLeft())) + pm.M(8.0f);
            } else if (i == 2) {
                f = view.getMeasuredWidth() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredWidth() - pm.M(8.0f)) - (getScaleX() * (getStickyPaddingRight() + (p() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                return pm.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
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
                f = (getScaleY() * ((b() / 2.0f) - getStickyPaddingTop())) + pm.M(64.0f);
            } else if (i == 2) {
                f = view.getMeasuredHeight() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredHeight() - pm.M(64.0f)) - (getScaleY() * (getStickyPaddingBottom() + (b() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                return pm.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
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

    public pa9 getSelectionBounds() {
        return new pa9(0.0f, 0.0f, 0.0f, 0.0f);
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
        duration.setInterpolator(t43.f);
        this.f0.addUpdateListener(new l54(this, (byte) 3));
        this.f0.addListener(new m54(this, (byte) 0));
        this.f0.start();
    }

    public final void i(float... fArr) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(fArr).setDuration(150L);
        this.g0 = duration;
        duration.setInterpolator(t43.f);
        this.g0.addUpdateListener(new l54(this, (byte) 4));
        this.g0.addListener(new m54(this, (byte) 1));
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
        if (!(this instanceof o89)) {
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
                    o54 a = a();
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
            ofFloat.addUpdateListener(new l54(this, (byte) 2));
            this.p0.addListener(new m54(this, (byte) 4));
            this.p0.setDuration(280L);
            this.p0.setInterpolator(t43.h);
            this.p0.start();
        }
    }

    public final void m() {
        o54 o54Var = this.M;
        if (o54Var != null) {
            o54Var.b();
        }
    }

    public final void n() {
        pm.r(this.b0);
        int i = this.W;
        int i2 = this.d0;
        if (i == i2) {
            return;
        }
        this.W = i2;
        if (getParent() instanceof i54) {
            ((i54) getParent()).invalidate();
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
        pm.r(this.c0);
        int i = this.a0;
        int i2 = this.e0;
        if (i == i2) {
            return;
        }
        this.a0 = i2;
        if (getParent() instanceof i54) {
            ((i54) getParent()).invalidate();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p54.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final float p() {
        return (float) ((Math.abs(Math.sin((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredHeight()) + (Math.abs(Math.cos((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredWidth()));
    }

    public void setDelegate(n54 n54Var) {
        this.K = n54Var;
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
        o54 o54Var = this.M;
        if (o54Var == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        o54Var.setVisibility(i);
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
