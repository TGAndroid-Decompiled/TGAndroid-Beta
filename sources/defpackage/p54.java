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
    public static final List r0 = Arrays.asList(-90, 0, 90, 180);
    public boolean E;
    public boolean F;
    public boolean G;
    public n54 H;
    public PointF I;
    public o54 J;
    public final k54 K;
    public final UUID L;
    public boolean M;
    public int N;
    public int O;
    public lm3 P;
    public float Q;
    public ValueAnimator R;
    public ValueAnimator S;
    public int T;
    public int U;
    public final k54 V;
    public final k54 W;
    public final h51 a;
    public int a0;
    public float b;
    public int b0;
    public float c;
    public ValueAnimator c0;
    public float d;
    public ValueAnimator d0;
    public float e;
    public boolean e0;
    public float f;
    public boolean f0;
    public final float[] g0;
    public float h;
    public final float[] h0;
    public final float[] i0;
    public float j0;
    public float k0;
    public float l0;
    public ValueAnimator m0;
    public boolean n;
    public boolean n0;
    public FrameLayout o0;
    public float p0;
    public ValueAnimator q0;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public p54(Context context, PointF pointF) {
        super(context);
        this.a = new h51(this);
        this.n = false;
        this.r = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.K = new Runnable(this) {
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
                        p54Var.G = true;
                        if (p54Var.H != null) {
                            try {
                                p54Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            p54Var.H.A(p54Var);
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
        this.M = true;
        this.N = 0;
        this.O = -1;
        this.T = 0;
        this.U = 0;
        this.V = new Runnable(this) {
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
                        p54Var.G = true;
                        if (p54Var.H != null) {
                            try {
                                p54Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            p54Var.H.A(p54Var);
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
        this.W = new Runnable(this) {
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
                        p54Var.G = true;
                        if (p54Var.H != null) {
                            try {
                                p54Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            p54Var.H.A(p54Var);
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
        this.g0 = new float[2];
        this.h0 = new float[2];
        this.i0 = new float[2];
        this.j0 = 1.0f;
        this.n0 = false;
        this.p0 = 1.0f;
        this.L = UUID.randomUUID();
        this.I = pointF;
    }

    public o54 a() {
        i89 i89Var = new i89(this, getContext(), (byte) 0);
        i89Var.r = new RectF();
        return i89Var;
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
                gl.r(this.K);
                e(f9, f10);
                if (z) {
                    float a = zye.a(f, f2, f3, f4);
                    float a2 = zye.a(this.b, this.c, this.d, this.e);
                    if (a2 > 0.0f) {
                        j(a / a2);
                    }
                    f(this.k0 + ((float) Math.toDegrees(Math.atan2(f2 - f4, f - f3) - Math.atan2(this.c - this.e, this.b - this.d))));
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
                if ((getParent() instanceof i54) && (this.T != 0 || this.U != 0)) {
                    ((i54) getParent()).invalidate();
                }
                if (!this.x && (n54Var4 = this.H) != null) {
                    this.x = true;
                    n54Var4.C();
                }
                if (!this.y && z && (n54Var3 = this.H) != null) {
                    this.y = true;
                    n54Var3.g();
                }
                if (this.y && !z && (n54Var2 = this.H) != null) {
                    this.y = false;
                    n54Var2.f();
                }
                if (!this.n0 && !this.E && (n54Var = this.H) != null) {
                    n54Var.i(this);
                    this.E = true;
                }
                n54 n54Var5 = this.H;
                if (n54Var5 != null) {
                    if (mm9.x(getHeight(), 2.0f, scaleX, this.I.y) < gl.M(66.0f)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    n54Var5.B(z3);
                    n54 n54Var6 = this.H;
                    if (m00.B(getHeight(), 2.0f, scaleX, this.I.y) > ((View) getParent()).getHeight() - gl.M(114.0f)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    n54Var6.d(z4);
                }
                n54 n54Var7 = this.H;
                if ((n54Var7 == null || n54Var7.o()) && !z && zye.a(f5, f6, ((View) getParent()).getWidth() / 2.0f, ((View) getParent()).getHeight() - gl.M(76.0f)) < gl.M(32.0f)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.F != z2) {
                    ValueAnimator valueAnimator = this.q0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.q0 = null;
                    }
                    float f11 = this.p0;
                    if (z2) {
                        f8 = 0.5f;
                    } else {
                        f8 = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f11, f8);
                    this.q0 = ofFloat;
                    ofFloat.addUpdateListener(new l54(this, (byte) 1));
                    this.q0.setInterpolator(q53.h);
                    this.q0.setDuration(280L);
                    this.q0.start();
                    this.F = z2;
                    n54 n54Var8 = this.H;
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
            this.H.e(this.F);
            this.x = false;
        }
        this.y = false;
        if (!z && !this.G && !this.n && !this.w && !this.E && (n54Var2 = this.H) != null) {
            n54Var2.i(this);
        }
        if (this.n && (n54Var = this.H) != null) {
            n54Var.B(false);
            this.H.d(false);
        }
        gl.r(this.K);
        this.G = false;
        this.n = false;
        this.w = false;
        this.r = true;
        this.s = false;
        this.E = false;
        this.O = this.N;
        lm3 lm3Var = this.P;
        if (lm3Var != null) {
            gl.r(lm3Var);
            this.P = null;
        }
        this.a0 = this.T;
        gl.r(this.V);
        this.b0 = this.U;
        gl.r(this.W);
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
            if (this instanceof iu9) {
                float f = this.p0;
                canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
            } else {
                float width = (view.getWidth() / 2.0f) - getX();
                float height = (view.getHeight() - gl.M(76.0f)) - getY();
                float f2 = this.p0;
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
        if (this.T != 0) {
            this.a0 = 0;
            n();
        }
        if (this.U != 0) {
            this.b0 = 0;
            o();
        }
        this.k0 = f;
        if (!this.M) {
            if (!this.e0) {
                Iterator it = r0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    int intValue = ((Integer) it.next()).intValue();
                    if (Math.abs(intValue - f) < 4.0f) {
                        if (this.O != intValue) {
                            this.O = intValue;
                            lm3 lm3Var = this.P;
                            if (lm3Var != null) {
                                gl.r(lm3Var);
                            }
                            lm3 lm3Var2 = new lm3(this, intValue, (byte) 5);
                            this.P = lm3Var2;
                            gl.e3(lm3Var2, 250L);
                        }
                    }
                }
            }
        } else if (Math.abs(this.N - f) < 12.0f && !this.e0) {
            if (this.R != null) {
                f = this.Q;
            } else {
                f = this.N;
            }
        } else {
            this.O = -1;
            lm3 lm3Var3 = this.P;
            if (lm3Var3 != null) {
                gl.r(lm3Var3);
                this.P = null;
            }
            ValueAnimator valueAnimator = this.R;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.S;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            this.S = duration;
            duration.setInterpolator(q53.f);
            this.S.addUpdateListener(new l54(this, (byte) 0));
            this.S.addListener(new m54(this, (byte) 3));
            this.S.start();
            this.M = false;
        }
        ValueAnimator valueAnimator3 = this.S;
        if (valueAnimator3 != null) {
            f = gl.a2(0.0f, f, valueAnimator3.getAnimatedFraction());
        }
        g(f);
    }

    public final void g(float f) {
        setRotation(f);
        if (this.T != 0 || this.U != 0) {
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
        return this.I;
    }

    public float getPositionX() {
        float f;
        float f2 = this.I.x;
        if (getParent() != null) {
            View view = (View) getParent();
            int i = this.T;
            if (i == 1) {
                f = (getScaleX() * ((p() / 2.0f) - getStickyPaddingLeft())) + gl.M(8.0f);
            } else if (i == 2) {
                f = view.getMeasuredWidth() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredWidth() - gl.M(8.0f)) - (getScaleX() * (getStickyPaddingRight() + (p() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.c0;
            if (valueAnimator != null) {
                return gl.S1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
            if (f != 0.0f) {
                return f;
            }
        }
        return f2;
    }

    public float getPositionY() {
        float f;
        float f2 = this.I.y;
        if (getParent() != null) {
            View view = (View) getParent();
            int i = this.U;
            if (i == 1) {
                f = (getScaleY() * ((b() / 2.0f) - getStickyPaddingTop())) + gl.M(64.0f);
            } else if (i == 2) {
                f = view.getMeasuredHeight() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredHeight() - gl.M(64.0f)) - (getScaleY() * (getStickyPaddingBottom() + (b() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.d0;
            if (valueAnimator != null) {
                return gl.S1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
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

    public qa9 getSelectionBounds() {
        return new qa9(0.0f, 0.0f, 0.0f, 0.0f);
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
        return this.T;
    }

    public final int getStickyY() {
        return this.U;
    }

    public UUID getUUID() {
        return this.L;
    }

    public final void h(float... fArr) {
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(fArr).setDuration(150L);
        this.c0 = duration;
        duration.setInterpolator(q53.f);
        this.c0.addUpdateListener(new l54(this, (byte) 3));
        this.c0.addListener(new m54(this, (byte) 0));
        this.c0.start();
    }

    public final void i(float... fArr) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(fArr).setDuration(150L);
        this.d0 = duration;
        duration.setInterpolator(q53.f);
        this.d0.addUpdateListener(new l54(this, (byte) 4));
        this.d0.addListener(new m54(this, (byte) 1));
        this.d0.start();
    }

    @Override
    public final boolean isSelected() {
        return this.n0;
    }

    public final void j(float f) {
        boolean z;
        float f2 = this.j0;
        float f3 = f * f2;
        this.j0 = f3;
        float i = Utilities.i(Math.max(f3, 0.1f), getMaxScale(), getMinScale());
        if (!(this instanceof j89)) {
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
        if (this.n0 != z) {
            this.n0 = z;
            ValueAnimator valueAnimator = this.m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.m0 = null;
            }
            float f = 0.0f;
            if (this.J == null) {
                if (z || frameLayout != null) {
                    o54 a = a();
                    this.J = a;
                    a.f = !this.e0;
                    a.invalidate();
                    frameLayout.addView(this.J);
                    this.l0 = 0.0f;
                } else {
                    return;
                }
            }
            this.J.b();
            float f2 = this.l0;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.m0 = ofFloat;
            ofFloat.addUpdateListener(new l54(this, (byte) 2));
            this.m0.addListener(new m54(this, (byte) 4));
            this.m0.setDuration(280L);
            this.m0.setInterpolator(q53.h);
            this.m0.start();
        }
    }

    public final void m() {
        o54 o54Var = this.J;
        if (o54Var != null) {
            o54Var.b();
        }
    }

    public final void n() {
        gl.r(this.V);
        int i = this.T;
        int i2 = this.a0;
        if (i == i2) {
            return;
        }
        this.T = i2;
        if (getParent() instanceof i54) {
            ((i54) getParent()).invalidate();
        }
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.a0 == 0) {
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
        gl.r(this.W);
        int i = this.U;
        int i2 = this.b0;
        if (i == i2) {
            return;
        }
        this.U = i2;
        if (getParent() instanceof i54) {
            ((i54) getParent()).invalidate();
        }
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.b0 == 0) {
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
        return this.H.p();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p54.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final float p() {
        return (float) ((Math.abs(Math.sin((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredHeight()) + (Math.abs(Math.cos((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredWidth()));
    }

    public void setDelegate(n54 n54Var) {
        this.H = n54Var;
    }

    public void setPosition(PointF pointF) {
        this.I = pointF;
        k();
    }

    public void setScale(float f) {
        this.j0 = f;
        setScaleX(f);
        setScaleY(f);
    }

    public void setSelectionVisibility(boolean z) {
        int i;
        o54 o54Var = this.J;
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
        this.a0 = i;
        this.T = i;
    }

    public void setStickyY(int i) {
        this.b0 = i;
        this.U = i;
    }

    public void setIsVideo(boolean z) {
    }
}
