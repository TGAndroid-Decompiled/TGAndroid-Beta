package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
public abstract class ji0 extends View implements zn1 {
    public static final boolean E1;
    public static final boolean F1;
    public static final mg4 G1;
    public boolean A0;
    public boolean B0;
    public byte C0;
    public doc D0;
    public final int E0;
    public final int F0;
    public float G0;
    public float H;
    public float H0;
    public float I;
    public float I0;
    public int J;
    public float J0;
    public int K;
    public float K0;
    public boolean L;
    public final RectF L0;
    public boolean M;
    public VibrationEffect M0;
    public boolean N;
    public final gi0 N0;
    public final Paint O;
    public final gi0 O0;
    public final Paint P;
    public final ei0 P0;
    public final Paint Q;
    public final ei0 Q0;
    public final TextPaint R;
    public final gi0 R0;
    public final TextPaint S;
    public final g0 S0;
    public final TextPaint T;
    public boolean T0;
    public final Paint U;
    public hi0 U0;
    public final Paint V;
    public float V0;
    public final Paint W;
    public float W0;
    public float X0;
    public float Y0;
    public float Z0;
    public ii0 a;
    public final Paint a0;
    public final h8c a1;
    public final ArrayList b;
    public final Paint b0;
    public int b1;
    public final ArrayList c;
    public final Rect c0;
    public int c1;
    public final ArrayList d;
    Path d0;
    public final Rect d1;
    public boolean e;
    public AnimatorSet e0;
    public final ArrayList e1;
    public float f;
    public ValueAnimator f0;
    public long f1;
    public ValueAnimator g0;
    public int g1;
    public float h;
    public Animator h0;
    public int h1;
    public ValueAnimator i0;
    public int i1;
    public boolean j0;
    public int j1;
    public final ao1 k0;
    public long k1;
    public un1 l0;
    public boolean l1;
    public sn1 m0;
    public boolean m1;
    public int n;
    public float n0;
    public wn1 n1;
    public float o0;
    public float p0;
    public int q0;
    public int r;
    public int r0;
    public int s;
    public int s0;
    public Bitmap t0;
    public Canvas u0;
    public boolean v0;
    public float w;
    public int w0;
    public float x;
    public vf6 x0;
    public float y;
    public boolean y0;
    public float z0;
    public static final float o1 = cn.O(16.0f);
    public static final float p1 = cn.O(1.5f);
    public static final float q1 = cn.O(12.0f);
    public static final int r1 = cn.M(18.0f);
    public static final int s1 = cn.M(14.0f);
    public static final int t1 = cn.M(10.0f);
    public static final int u1 = cn.M(16.0f);
    public static final int v1 = cn.M(24.0f);
    public static final int w1 = cn.M(16.0f);
    public static final int x1 = cn.M(10.0f);
    public static final int y1 = cn.M(12.0f);
    public static final int z1 = cn.M(8.0f);
    public static final int A1 = cn.M(6.0f);
    public static final int B1 = cn.M(5.0f);
    public static final int C1 = cn.M(2.0f);
    public static final int D1 = cn.M(1.0f);

    static {
        boolean z;
        if (Build.VERSION.SDK_INT < 28) {
            z = true;
        } else {
            z = false;
        }
        E1 = z;
        F1 = true;
        G1 = new mg4((byte) 1);
    }

    public ji0(Context context, h8c h8cVar) {
        super(context);
        this.b = new ArrayList(10);
        this.c = new ArrayList(25);
        this.d = new ArrayList();
        this.e = true;
        this.w = 250.0f;
        this.x = 0.0f;
        this.y = 0.0f;
        this.H = 0.0f;
        this.I = 0.0f;
        this.L = true;
        this.M = false;
        this.N = true;
        this.O = new Paint();
        this.P = new Paint();
        this.Q = new Paint();
        this.R = new TextPaint(1);
        this.S = new TextPaint(1);
        this.T = new TextPaint(1);
        this.U = new Paint(1);
        this.V = new Paint();
        this.W = new Paint(1);
        this.a0 = new Paint(1);
        this.b0 = new Paint(1);
        this.c0 = new Rect();
        this.d0 = new Path();
        this.j0 = false;
        ?? obj = new Object();
        obj.h = new Rect();
        obj.i = new Rect();
        obj.j = new Rect();
        obj.k = 0.7f;
        obj.l = 1.0f;
        obj.m = 0.1f;
        obj.n = new yn1[]{null, null};
        obj.a = this;
        this.k0 = obj;
        this.v0 = false;
        this.w0 = -1;
        this.y0 = false;
        this.z0 = 0.0f;
        this.A0 = false;
        this.B0 = false;
        this.C0 = (byte) 0;
        this.F0 = cn.M(46.0f);
        this.L0 = new RectF();
        this.N0 = new gi0(this, (byte) 0);
        this.O0 = new gi0(this, (byte) 1);
        this.P0 = new ValueAnimator.AnimatorUpdateListener(this) {
            public final ji0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r2;
                ji0 ji0Var = this.b;
                switch (b) {
                    case 0:
                        ji0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ji0Var.invalidate();
                        return;
                    default:
                        ji0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ji0Var.invalidate();
                        return;
                }
            }
        };
        this.Q0 = new ValueAnimator.AnimatorUpdateListener(this) {
            public final ji0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r2;
                ji0 ji0Var = this.b;
                switch (b) {
                    case 0:
                        ji0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ji0Var.invalidate();
                        return;
                    default:
                        ji0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ji0Var.invalidate();
                        return;
                }
            }
        };
        this.R0 = new gi0(this, (byte) 2);
        this.S0 = new g0(this, (byte) 23);
        this.T0 = false;
        this.b1 = 0;
        this.c1 = 0;
        Rect rect = new Rect();
        this.d1 = rect;
        ArrayList arrayList = new ArrayList();
        this.e1 = arrayList;
        arrayList.add(rect);
        this.f1 = 0L;
        this.m1 = false;
        this.a1 = h8cVar;
        t();
        this.E0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public static void b(Path path, float f, float f2, float f3, float f4, float f5, float f6, boolean z, boolean z2, boolean z3, boolean z4) {
        path.reset();
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        float f7 = f3 - f;
        float f8 = f4 - f2;
        float f9 = f7 / 2.0f;
        if (f5 > f9) {
            f5 = f9;
        }
        float f10 = f8 / 2.0f;
        if (f6 > f10) {
            f6 = f10;
        }
        float f11 = f7 - (f5 * 2.0f);
        float f12 = f8 - (2.0f * f6);
        path.moveTo(f3, f2 + f6);
        float f13 = -f6;
        if (z2) {
            path.rQuadTo(0.0f, f13, -f5, f13);
        } else {
            path.rLineTo(0.0f, f13);
            path.rLineTo(-f5, 0.0f);
        }
        path.rLineTo(-f11, 0.0f);
        float f14 = -f5;
        if (z) {
            path.rQuadTo(f14, 0.0f, f14, f6);
        } else {
            path.rLineTo(f14, 0.0f);
            path.rLineTo(0.0f, f6);
        }
        path.rLineTo(0.0f, f12);
        if (z4) {
            path.rQuadTo(0.0f, f6, f5, f6);
        } else {
            path.rLineTo(0.0f, f6);
            path.rLineTo(f5, 0.0f);
        }
        path.rLineTo(f11, 0.0f);
        if (z3) {
            path.rQuadTo(f5, 0.0f, f5, -f6);
        } else {
            path.rLineTo(f5, 0.0f);
            path.rLineTo(0.0f, -f6);
        }
        path.rLineTo(0.0f, -f12);
        path.close();
    }

    public static ValueAnimator e(float f, float f2, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(G1);
        ofFloat.addUpdateListener(animatorUpdateListener);
        return ofFloat;
    }

    public void A(boolean z, boolean z2, boolean z3) {
        long j;
        if (this.l0 == null) {
            return;
        }
        float f = this.J0;
        ao1 ao1Var = this.k0;
        this.K0 = f / (ao1Var.l - ao1Var.k);
        H();
        if (this.T0) {
            j = s(this.J, this.K);
        } else {
            j = 0;
        }
        E(r(this.J, this.K), j, z, z2, z3);
        if (this.y0 && !z2) {
            c(false);
            x((this.K0 * ao1Var.k) - o1);
        }
        invalidate();
    }

    public final void B() {
        if (Build.VERSION.SDK_INT >= 26) {
            Vibrator vibrator = (Vibrator) getContext().getSystemService("vibrator");
            if (this.M0 == null) {
                this.M0 = VibrationEffect.createWaveform(new long[]{0, 2}, -1);
            }
            vibrator.cancel();
            vibrator.vibrate(this.M0);
        }
    }

    public void C(int i, int i2) {
        int i3 = this.w0;
        un1 un1Var = this.l0;
        if (un1Var != null) {
            float f = this.K0;
            float f2 = (this.k0.k * f) - o1;
            float f3 = (i + f2) / f;
            if (f3 < 0.0f) {
                this.w0 = 0;
            } else if (f3 > 1.0f) {
                this.w0 = un1Var.a.length - 1;
            } else {
                int b = un1Var.b(f3, this.J, this.K);
                this.w0 = b;
                int i4 = b + 1;
                float[] fArr = this.l0.b;
                if (i4 < fArr.length) {
                    if (Math.abs(this.l0.b[this.w0 + 1] - f3) < Math.abs(fArr[b] - f3)) {
                        this.w0++;
                    }
                }
            }
            int i5 = this.w0;
            int i6 = this.K;
            if (i5 > i6) {
                this.w0 = i6;
                i5 = i6;
            }
            int i7 = this.J;
            if (i5 < i7) {
                this.w0 = i7;
                i5 = i7;
            }
            if (i3 != i5) {
                this.y0 = true;
                c(true);
                x(f2);
                hi0 hi0Var = this.U0;
                if (hi0Var != null) {
                    getSelectedDate();
                    wkb wkbVar = (wkb) ((wka) hi0Var).b;
                    wkbVar.f();
                    wkbVar.b.x0.d(false, false);
                }
                B();
                invalidate();
            }
        }
    }

    public boolean D(un1 un1Var) {
        boolean z;
        un1 un1Var2 = this.l0;
        long j = 0;
        ao1 ao1Var = this.k0;
        ArrayList arrayList = this.d;
        if (un1Var2 != un1Var) {
            invalidate();
            arrayList.clear();
            if (un1Var != null && un1Var.d != null) {
                for (int i = 0; i < un1Var.d.size(); i++) {
                    arrayList.add(h((tn1) un1Var.d.get(i)));
                }
            }
            d();
            this.l0 = un1Var;
            if (un1Var != null) {
                if (un1Var.a[0] == 0) {
                    ao1Var.k = 0.0f;
                    ao1Var.l = 1.0f;
                } else {
                    float minDistance = getMinDistance();
                    ao1Var.m = minDistance;
                    float f = ao1Var.l;
                    if (f - ao1Var.k < minDistance) {
                        float f2 = f - minDistance;
                        ao1Var.k = f2;
                        if (f2 < 0.0f) {
                            ao1Var.k = 0.0f;
                            ao1Var.l = 1.0f;
                        }
                    }
                }
            }
            z = true;
        } else {
            z = false;
        }
        w();
        if (un1Var != null) {
            H();
            if (this.T0) {
                j = s(this.J, this.K);
            }
            E(r(this.J, this.K), j, false, false, false);
            this.n0 = 0.0f;
            this.o0 = 2.1474836E9f;
            u();
            int i2 = un1Var.j;
            if (i2 != 1 && i2 != 2) {
                this.x0.setSize(arrayList.size());
            } else {
                this.x0.setSize(arrayList.size() << 1);
            }
            this.L = true;
            I();
            return z;
        }
        ao1Var.k = 0.7f;
        ao1Var.l = 1.0f;
        this.o0 = 0.0f;
        this.n0 = 0.0f;
        this.b.clear();
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
        }
        return z;
    }

    public final void E(long j, long j2, boolean z, boolean z2, boolean z3) {
        long j3;
        float f;
        boolean z4;
        if (j > 100 && ((float) (j / 5)) % 10.0f != 0.0f) {
            j3 = ((j / 10) + 1) * 10;
        } else {
            j3 = j;
        }
        if ((Math.abs(((float) (((long) Math.ceil(((float) j3) / 5.0f)) * 5)) - this.y) >= this.I && j != 0) || ((float) j) != this.H) {
            xn1 f2 = f(j, this.l0.i, j2);
            long[] jArr = f2.a;
            long j4 = jArr[jArr.length - 1];
            long j5 = jArr[0];
            if (!z3) {
                float f3 = this.w - this.x;
                float f4 = (float) (j4 - j5);
                float f5 = f3 / f4;
                if (f5 > 1.0f) {
                    f5 = f4 / f3;
                }
                double d = f5;
                if (d > 0.7d) {
                    f = 0.1f;
                } else if (d < 0.1d) {
                    f = 0.03f;
                } else {
                    f = 0.045f;
                }
                if (((float) j4) != this.y) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (this.T0 && ((float) j5) != this.H) {
                    z4 = true;
                }
                if (z4) {
                    AnimatorSet animatorSet = this.e0;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        this.e0.cancel();
                    }
                    this.X0 = this.w;
                    this.Y0 = this.x;
                    this.V0 = 0.0f;
                    this.W0 = 0.0f;
                    this.Z0 = f;
                }
            }
            float f6 = (float) j4;
            this.y = f6;
            float f7 = (float) j5;
            this.H = f7;
            v();
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f1 < 320 && !z2) {
                return;
            }
            this.f1 = currentTimeMillis;
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.f0.cancel();
            }
            ArrayList arrayList = this.b;
            if (!z) {
                this.w = f6;
                this.x = f7;
                arrayList.clear();
                arrayList.add(f2);
                f2.f = 255;
                return;
            }
            arrayList.add(f2);
            if (z3) {
                AnimatorSet animatorSet2 = this.e0;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    this.e0.cancel();
                }
                this.Z0 = 0.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playTogether(e(this.w, f6, this.P0));
                if (this.T0) {
                    animatorSet3.playTogether(e(this.x, f7, this.Q0));
                }
                this.e0 = animatorSet3;
                animatorSet3.start();
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                xn1 xn1Var = (xn1) arrayList.get(i);
                if (xn1Var != f2) {
                    xn1Var.g = xn1Var.f;
                }
            }
            ValueAnimator e = e(0.0f, 255.0f, new gm(this, f2, (byte) 2));
            this.f0 = e;
            e.addListener(new v5(this, f2, (byte) 4));
            this.f0.start();
        }
    }

    public final void F() {
        float f = this.Z0;
        if (f != 0.0f) {
            float f2 = this.w;
            float f3 = this.y;
            if (f2 != f3) {
                float f4 = this.V0 + f;
                this.V0 = f4;
                if (f4 > 1.0f) {
                    this.V0 = 1.0f;
                    this.w = f3;
                } else {
                    float f5 = this.X0;
                    this.w = (m93.g.getInterpolation(f4) * (f3 - f5)) + f5;
                }
                invalidate();
            }
            if (this.T0) {
                float f6 = this.x;
                float f7 = this.H;
                if (f6 != f7) {
                    float f8 = this.W0 + this.Z0;
                    this.W0 = f8;
                    if (f8 > 1.0f) {
                        this.W0 = 1.0f;
                        this.x = f7;
                    } else {
                        float f9 = this.Y0;
                        this.x = (m93.g.getInterpolation(f8) * (f7 - f9)) + f9;
                    }
                    invalidate();
                }
            }
        }
    }

    public final void G() {
        int i;
        int i2;
        if (this.B0) {
            i = l8c.Ij;
        } else {
            i = l8c.Hj;
        }
        h8c h8cVar = this.a1;
        int u0 = l8c.u0(i, h8cVar);
        TextPaint textPaint = this.R;
        textPaint.setColor(u0);
        if (this.B0) {
            i2 = l8c.Ij;
        } else {
            i2 = l8c.Hj;
        }
        this.S.setColor(l8c.u0(i2, h8cVar));
        int u02 = l8c.u0(l8c.Hj, h8cVar);
        TextPaint textPaint2 = this.T;
        textPaint2.setColor(u02);
        int u03 = l8c.u0(l8c.Jj, h8cVar);
        Paint paint = this.P;
        paint.setColor(u03);
        int u04 = l8c.u0(l8c.Kj, h8cVar);
        Paint paint2 = this.Q;
        paint2.setColor(u04);
        this.U.setColor(l8c.u0(l8c.Mj, h8cVar));
        this.V.setColor(l8c.u0(l8c.Lj, h8cVar));
        this.W.setColor(l8c.u0(l8c.X5, h8cVar));
        this.a0.setColor(l8c.u0(l8c.Nj, h8cVar));
        this.x0.b();
        this.n = paint.getAlpha();
        this.r = paint2.getAlpha();
        this.f = textPaint.getAlpha() / 255.0f;
        this.h = textPaint2.getAlpha() / 255.0f;
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((uh6) obj).a();
        }
        if (this.y0) {
            int i4 = this.w0;
            un1 un1Var = this.l0;
            long[] jArr = un1Var.a;
            if (i4 < jArr.length) {
                this.x0.c(i4, jArr[i4], arrayList, false, un1Var.j, un1Var.h);
            }
        }
        this.L = true;
    }

    public final void H() {
        un1 un1Var = this.l0;
        if (un1Var == null) {
            return;
        }
        ao1 ao1Var = this.k0;
        int c = un1Var.c(Math.max(ao1Var.k, 0.0f));
        this.J = c;
        int a = this.l0.a(Math.min(ao1Var.l, 1.0f), c);
        this.K = a;
        int i = this.J;
        if (a < i) {
            this.K = i;
            a = i;
        }
        wn1 wn1Var = this.n1;
        if (wn1Var != null) {
            long[] jArr = this.l0.a;
            wn1Var.b(jArr[i], jArr[a]);
        }
        I();
    }

    public final void I() {
        un1 un1Var = this.l0;
        if (un1Var != null) {
            float f = this.J0;
            if (f != 0.0f) {
                int i = (int) ((f / (this.K0 * un1Var.g)) / 6.0f);
                sn1 sn1Var = this.m0;
                if (sn1Var == null || i >= sn1Var.b || i <= sn1Var.c) {
                    int highestOneBit = Integer.highestOneBit(i) << 1;
                    sn1 sn1Var2 = this.m0;
                    if (sn1Var2 == null || sn1Var2.a != highestOneBit) {
                        ValueAnimator valueAnimator = this.g0;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllListeners();
                            this.g0.cancel();
                        }
                        double d = highestOneBit;
                        double d2 = 0.2d * d;
                        sn1 sn1Var3 = new sn1(highestOneBit, (int) (d + d2), (int) (d - d2));
                        sn1Var3.d = 255;
                        sn1 sn1Var4 = this.m0;
                        ArrayList arrayList = this.c;
                        if (sn1Var4 == null) {
                            this.m0 = sn1Var3;
                            sn1Var3.d = 255;
                            arrayList.add(sn1Var3);
                            return;
                        }
                        this.m0 = sn1Var3;
                        this.q0 = arrayList.size();
                        for (int i2 = 0; i2 < this.q0; i2++) {
                            sn1 sn1Var5 = (sn1) arrayList.get(i2);
                            sn1Var5.e = sn1Var5.d;
                        }
                        arrayList.add(sn1Var3);
                        if (arrayList.size() > 2) {
                            arrayList.remove(0);
                        }
                        ValueAnimator duration = e(0.0f, 1.0f, new gm(this, sn1Var3, (byte) 3)).setDuration(200L);
                        this.g0 = duration;
                        duration.addListener(new v5(this, sn1Var3, (byte) 5));
                        this.g0.start();
                    }
                }
            }
        }
    }

    public void J(un1 un1Var, long j) {
        int length = un1Var.a.length;
        long j2 = j - (j % 86400000);
        long j3 = 86399999 + j2;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            long j4 = un1Var.a[i3];
            if (j2 > j4) {
                i = i3;
            }
            if (j3 > j4) {
                i2 = i3;
            }
        }
        float[] fArr = un1Var.b;
        float f = fArr[i];
        ao1 ao1Var = this.k0;
        ao1Var.k = f;
        ao1Var.l = fArr[i2];
    }

    public void K() {
        if (F1) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            long j = Long.MAX_VALUE;
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uh6 uh6Var = (uh6) obj;
                boolean z = uh6Var.n;
                tn1 tn1Var = uh6Var.a;
                if (z) {
                    long j3 = tn1Var.e;
                    if (j3 > j2) {
                        j2 = j3;
                    }
                }
                if (z) {
                    long j4 = tn1Var.f;
                    if (j4 < j) {
                        j = j4;
                    }
                }
            }
            if ((j != 2147483647L && ((float) j) != 0.0f) || (j2 > 0 && ((float) j2) != this.p0)) {
                this.p0 = (float) j2;
                Animator animator = this.h0;
                if (animator != null) {
                    animator.cancel();
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(e(this.n0, this.p0, this.N0), e(this.o0, 0.0f, this.O0));
                this.h0 = animatorSet;
                animatorSet.start();
            }
        }
    }

    @Override
    public void a(float f, float f2, boolean z) {
        un1 un1Var = this.l0;
        if (un1Var == null) {
            return;
        }
        if (z) {
            int c = un1Var.c(Math.max(f, 0.0f));
            int a = this.l0.a(Math.min(f2, 1.0f), c);
            E(r(c, a), s(c, a), true, true, false);
            c(false);
            return;
        }
        H();
        invalidate();
    }

    public final void c(boolean z) {
        float f;
        x((this.K0 * this.k0.k) - o1);
        if (this.m1 == z) {
            return;
        }
        this.m1 = z;
        ValueAnimator valueAnimator = this.i0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.i0.cancel();
        }
        float f2 = this.z0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator duration = e(f2, f, this.R0).setDuration(200L);
        this.i0 = duration;
        duration.addListener(this.S0);
        this.i0.start();
    }

    public final void d() {
        this.w0 = -1;
        this.y0 = false;
        this.m1 = false;
        this.x0.setVisibility(8);
        this.z0 = 0.0f;
    }

    public xn1 f(long j, int i, long j2) {
        return new xn1(j, j2, this.T0, this.l0.h, i, this.R, this.S);
    }

    public vf6 g() {
        return new vf6(getContext(), this.a1);
    }

    public long getEndDate() {
        return this.l0.a[this.K];
    }

    public float getMinDistance() {
        un1 un1Var = this.l0;
        if (un1Var == null) {
            return 0.1f;
        }
        int length = un1Var.a.length;
        if (length < 5) {
            return 1.0f;
        }
        float f = 5.0f / length;
        if (f < 0.1f) {
            return 0.1f;
        }
        return f;
    }

    public long getSelectedDate() {
        int i = this.w0;
        if (i < 0) {
            return -1L;
        }
        return this.l0.a[i];
    }

    public long getStartDate() {
        return this.l0.a[this.J];
    }

    public uh6 h(tn1 tn1Var) {
        return new hh0(tn1Var, this.a1);
    }

    public void i(Canvas canvas) {
        int measuredHeight;
        if (this.l0 != null) {
            byte b = this.C0;
            float f = 1.0f;
            if (b == 2) {
                f = 1.0f - this.D0.f;
            } else if (b == 1) {
                f = this.D0.f;
            } else if (b == 3) {
                f = this.D0.f;
            }
            Paint paint = this.P;
            paint.setAlpha((int) (this.n * f));
            TextPaint textPaint = this.R;
            textPaint.setAlpha((int) (this.f * 255.0f * f));
            this.S.setAlpha((int) (this.f * 255.0f * f));
            int textSize = (int) (r1 - textPaint.getTextSize());
            float measuredHeight2 = (getMeasuredHeight() - this.s) - 1;
            canvas.drawLine(this.H0, measuredHeight2, this.I0, measuredHeight2, paint);
            if (this.T0) {
                return;
            }
            canvas.drawText("0", o1, measuredHeight - textSize, textPaint);
        }
    }

    public void j(Canvas canvas) {
        float f;
        char c;
        int i;
        int i2;
        if (this.l0 != null) {
            ArrayList arrayList = this.c;
            this.q0 = arrayList.size();
            byte b = this.C0;
            float f2 = 1.0f;
            int i3 = 1;
            if (b == 2) {
                f = 1.0f - this.D0.f;
            } else if (b == 1) {
                f = this.D0.f;
            } else if (b == 3) {
                f = this.D0.f;
            } else {
                f = 1.0f;
            }
            char c2 = 0;
            this.r0 = 0;
            while (true) {
                int i4 = this.r0;
                if (i4 < this.q0) {
                    int i5 = ((sn1) arrayList.get(i4)).d;
                    int i6 = ((sn1) arrayList.get(this.r0)).a;
                    if (i6 == 0) {
                        i6 = i3;
                    }
                    int i7 = this.J - this.s0;
                    while (i7 % i6 != 0) {
                        i7--;
                    }
                    int i8 = this.K - this.s0;
                    while (true) {
                        if (i8 % i6 == 0 && i8 >= this.l0.a.length - i3) {
                            break;
                        }
                        i8++;
                        i5 = i5;
                        i3 = i3;
                        c2 = c2;
                        f2 = 1.0f;
                    }
                    int i9 = this.s0;
                    int i10 = i7 + i9;
                    int i11 = i8 + i9;
                    float f3 = this.K0 * this.k0.k;
                    float f4 = o1;
                    float f5 = f3 - f4;
                    while (i10 < i11) {
                        if (i10 >= 0) {
                            long[] jArr = this.l0.a;
                            if (i10 < jArr.length - i3) {
                                long j = jArr[i10];
                                long j2 = jArr[c2];
                                long j3 = jArr[jArr.length - i3];
                                int i12 = i3;
                                i2 = i5;
                                float f6 = ((((float) (j - j2)) / ((float) (j3 - j2))) * this.K0) - f5;
                                float f7 = f6 - x1;
                                if (f7 > 0.0f) {
                                    float f8 = this.J0;
                                    if (f7 <= f8 + f4) {
                                        float f9 = t1;
                                        int i13 = (f7 > f9 ? 1 : (f7 == f9 ? 0 : -1));
                                        c = c2;
                                        TextPaint textPaint = this.T;
                                        if (i13 < 0) {
                                            textPaint.setAlpha((int) (i2 * rl4.y(f9, f7, f9, f2) * this.h * f));
                                            i = i12;
                                        } else {
                                            int i14 = (f7 > f8 ? 1 : (f7 == f8 ? 0 : -1));
                                            i = i12;
                                            float f10 = this.h;
                                            if (i14 > 0) {
                                                textPaint.setAlpha((int) xyb.C(i2, rl4.y(f7, f8, f4, f2), f10, f));
                                            } else {
                                                textPaint.setAlpha((int) (i2 * f10 * f));
                                            }
                                        }
                                        un1 un1Var = this.l0;
                                        String[] strArr = un1Var.c;
                                        long[] jArr2 = un1Var.a;
                                        canvas.drawText(strArr[(int) ((jArr2[i10] - jArr2[c]) / un1Var.k)], f6, cn.M(3.0f) + (getMeasuredHeight() - this.s) + s1, textPaint);
                                        i10 += i6;
                                        i5 = i2;
                                        i3 = i;
                                        c2 = c;
                                        f2 = 1.0f;
                                    }
                                }
                                c = c2;
                                i = i12;
                                i10 += i6;
                                i5 = i2;
                                i3 = i;
                                c2 = c;
                                f2 = 1.0f;
                            }
                        }
                        c = c2;
                        i = i3;
                        i2 = i5;
                        i10 += i6;
                        i5 = i2;
                        i3 = i;
                        c2 = c;
                        f2 = 1.0f;
                    }
                    this.r0++;
                    c2 = c2;
                    f2 = 1.0f;
                } else {
                    return;
                }
            }
        }
    }

    public void k(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        float f3;
        float f4;
        float f5;
        Paint paint;
        int i;
        float f6;
        float f7;
        float f8;
        if (this.l0 != null) {
            float f9 = this.J0;
            ao1 ao1Var = this.k0;
            float f10 = ao1Var.l;
            float f11 = ao1Var.k;
            float f12 = f9 / (f10 - f11);
            float f13 = o1;
            float f14 = (f11 * f12) - f13;
            canvas.save();
            byte b = this.C0;
            float f15 = 2.0f;
            float f16 = 0.0f;
            int i2 = 2;
            int i3 = 1;
            if (b == 2) {
                doc docVar = this.D0;
                float f17 = docVar.f;
                if (f17 > 0.5f) {
                    f = 0.0f;
                } else {
                    f = 1.0f - (f17 * 2.0f);
                }
                canvas.scale((f17 * 2.0f) + 1.0f, 1.0f, docVar.d, docVar.e);
            } else if (b == 1) {
                float f18 = this.D0.f;
                if (f18 < 0.3f) {
                    f = 0.0f;
                } else {
                    f = f18;
                }
                canvas.save();
                doc docVar2 = this.D0;
                float f19 = docVar2.f;
                canvas.scale(f19, f19, docVar2.d, docVar2.e);
            } else if (b == 3) {
                f = this.D0.f;
            } else {
                f = 1.0f;
            }
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i5 < arrayList.size()) {
                    uh6 uh6Var = (uh6) arrayList.get(i5);
                    boolean z2 = uh6Var.n;
                    float[] fArr = uh6Var.k;
                    float f20 = f15;
                    Paint paint2 = uh6Var.c;
                    if (!z2 && uh6Var.o == f16) {
                        f3 = f12;
                        f4 = f14;
                        f5 = f13;
                        i = i4;
                    } else {
                        long[] jArr = uh6Var.a.a;
                        uh6Var.f.reset();
                        float[] fArr2 = ((pw3) this.l0).b;
                        if (fArr2.length < i2) {
                            f2 = 1.0f;
                        } else {
                            f2 = fArr2[i3] * f12;
                        }
                        int i6 = ((int) (f13 / f2)) + i3;
                        int max = Math.max(i4, this.J - i6);
                        int min = Math.min(((pw3) this.l0).b.length - i3, this.K + i6);
                        int i7 = i4;
                        boolean z3 = true;
                        while (true) {
                            z = E1;
                            if (max > min) {
                                break;
                            }
                            Paint paint3 = paint2;
                            long j = jArr[max];
                            if (j < 0) {
                                f6 = f12;
                                f7 = f14;
                                f8 = f13;
                            } else {
                                f6 = f12;
                                pw3 pw3Var = (pw3) this.l0;
                                f7 = f14;
                                float f21 = (pw3Var.b[max] * f6) - f7;
                                float f22 = ((float) j) * pw3Var.l[i5];
                                float f23 = this.x;
                                float strokeWidth = paint3.getStrokeWidth() / f20;
                                f8 = f13;
                                float d = dg9.d((getMeasuredHeight() - this.s) - r1, strokeWidth, (f22 - f23) / (this.w - f23), (getMeasuredHeight() - this.s) - strokeWidth);
                                if (z) {
                                    int i8 = i7 + 1;
                                    if (i7 == 0) {
                                        fArr[i7] = f21;
                                        i7 += 2;
                                        fArr[i8] = d;
                                    } else {
                                        fArr[i7] = f21;
                                        fArr[i8] = d;
                                        int i9 = i7 + 3;
                                        fArr[i7 + 2] = f21;
                                        i7 += 4;
                                        fArr[i9] = d;
                                    }
                                } else {
                                    Path path = uh6Var.f;
                                    if (z3) {
                                        path.moveTo(f21, d);
                                        z3 = false;
                                    } else {
                                        path.lineTo(f21, d);
                                    }
                                }
                            }
                            max++;
                            paint2 = paint3;
                            f12 = f6;
                            f14 = f7;
                            f13 = f8;
                        }
                        f3 = f12;
                        f4 = f14;
                        f5 = f13;
                        Paint paint4 = paint2;
                        if (this.K - this.J > 100) {
                            paint = paint4;
                            paint.setStrokeCap(Paint.Cap.SQUARE);
                        } else {
                            paint = paint4;
                            paint.setStrokeCap(Paint.Cap.ROUND);
                        }
                        paint.setAlpha((int) (uh6Var.o * 255.0f * f));
                        if (!z) {
                            canvas.drawPath(uh6Var.f, paint);
                            i = 0;
                        } else {
                            i = 0;
                            canvas.drawLines(fArr, 0, i7, paint);
                        }
                    }
                    i5++;
                    i4 = i;
                    f15 = f20;
                    f12 = f3;
                    f14 = f4;
                    f13 = f5;
                    f16 = 0.0f;
                    i2 = 2;
                    i3 = 1;
                } else {
                    canvas.restore();
                    return;
                }
            }
        }
    }

    public void l(android.graphics.Canvas r12, defpackage.xn1 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji0.l(android.graphics.Canvas, xn1):void");
    }

    public final void m(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji0.m(android.graphics.Canvas):void");
    }

    public void n(Canvas canvas) {
        float f;
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        float f2;
        ArrayList arrayList2;
        float f3;
        int measuredHeight = getMeasuredHeight();
        int i4 = u1;
        int i5 = measuredHeight - i4;
        int measuredHeight2 = (getMeasuredHeight() - this.F0) - i4;
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        if (this.l0 != null) {
            int i6 = 0;
            while (i6 < size) {
                hh0 hh0Var = (hh0) arrayList3.get(i6);
                boolean z = hh0Var.n;
                Paint paint = hh0Var.c;
                float[] fArr = hh0Var.k;
                if (!z && hh0Var.o == 0.0f) {
                    i = i5;
                    arrayList = arrayList3;
                    i2 = i6;
                } else {
                    hh0Var.e.reset();
                    float[] fArr2 = this.l0.b;
                    int length = fArr2.length;
                    if (fArr2.length < 2) {
                        f = 1.0f;
                    } else {
                        f = fArr2[1] * this.G0;
                    }
                    long[] jArr = hh0Var.a.a;
                    float f4 = hh0Var.o;
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < length) {
                        int i9 = i6;
                        long j = jArr[i7];
                        if (j < 0) {
                            i3 = i5;
                            arrayList2 = arrayList3;
                        } else {
                            un1 un1Var = this.l0;
                            i3 = i5;
                            float f5 = this.G0 * un1Var.b[i7];
                            if (F1) {
                                f3 = this.n0;
                                f2 = f5;
                                arrayList2 = arrayList3;
                            } else {
                                f2 = f5;
                                arrayList2 = arrayList3;
                                f3 = (float) un1Var.e;
                            }
                            float x = xyb.x((float) j, f3, f4, 1.0f) * (i3 - measuredHeight2);
                            fArr[i8] = f2;
                            fArr[i8 + 1] = x;
                            int i10 = i8 + 3;
                            fArr[i8 + 2] = f2;
                            i8 += 4;
                            fArr[i10] = getMeasuredHeight() - this.s;
                        }
                        i7++;
                        i6 = i9;
                        i5 = i3;
                        arrayList3 = arrayList2;
                    }
                    i = i5;
                    arrayList = arrayList3;
                    i2 = i6;
                    paint.setStrokeWidth(f + 2.0f);
                    canvas.drawLines(fArr, 0, i8, paint);
                }
                i6 = i2 + 1;
                i5 = i;
                arrayList3 = arrayList;
            }
        }
    }

    public void o(Canvas canvas) {
        un1 un1Var;
        int i = this.w0;
        if (i >= 0 && this.y0 && (un1Var = this.l0) != null) {
            int i2 = (int) (this.r * this.z0);
            float f = this.J0;
            ao1 ao1Var = this.k0;
            float f2 = ao1Var.l;
            float f3 = ao1Var.k;
            float f4 = f / (f2 - f3);
            float f5 = (f3 * f4) - o1;
            float[] fArr = un1Var.b;
            if (i < fArr.length) {
                float f6 = (fArr[i] * f4) - f5;
                Paint paint = this.Q;
                paint.setAlpha(i2);
                canvas.drawLine(f6, 0.0f, f6, this.L0.bottom, paint);
                if (this.e) {
                    ArrayList arrayList = this.d;
                    this.q0 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        this.r0 = i3;
                        int i4 = this.r0;
                        if (i4 < this.q0) {
                            uh6 uh6Var = (uh6) arrayList.get(i4);
                            boolean z = uh6Var.n;
                            Paint paint2 = uh6Var.d;
                            if (z || uh6Var.o != 0.0f) {
                                float f7 = (float) uh6Var.a.a[this.w0];
                                float f8 = this.x;
                                float measuredHeight = (getMeasuredHeight() - this.s) - (((f7 - f8) / (this.w - f8)) * ((getMeasuredHeight() - this.s) - r1));
                                paint2.setAlpha((int) (uh6Var.o * 255.0f * this.z0));
                                Paint paint3 = this.W;
                                paint3.setAlpha((int) (uh6Var.o * 255.0f * this.z0));
                                canvas.drawPoint(f6, measuredHeight, paint2);
                                canvas.drawPoint(f6, measuredHeight, paint3);
                            }
                            i3 = this.r0 + 1;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        if (this.A0) {
            super.onDraw(canvas);
            return;
        }
        F();
        int save = canvas.save();
        RectF rectF = this.L0;
        canvas.clipRect(0.0f, rectF.top, getMeasuredWidth(), rectF.bottom);
        i(canvas);
        ArrayList arrayList = this.b;
        this.q0 = arrayList.size();
        int i = 0;
        this.r0 = 0;
        while (true) {
            int i2 = this.r0;
            if (i2 >= this.q0) {
                break;
            }
            l(canvas, (xn1) arrayList.get(i2));
            this.r0++;
        }
        k(canvas);
        while (true) {
            this.r0 = i;
            int i3 = this.r0;
            if (i3 < this.q0) {
                p(canvas, (xn1) arrayList.get(i3));
                i = this.r0 + 1;
            } else {
                canvas.restoreToCount(save);
                j(canvas);
                m(canvas);
                o(canvas);
                super.onDraw(canvas);
                return;
            }
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.M) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i));
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), cn.q.y - cn.M(56.0f));
        }
        int measuredWidth = getMeasuredWidth();
        int i3 = this.b1;
        int i4 = this.F0;
        if (measuredWidth != i3 || getMeasuredHeight() != this.c1) {
            this.b1 = getMeasuredWidth();
            this.c1 = getMeasuredHeight();
            float f = o1;
            float f2 = 2.0f * f;
            this.t0 = Bitmap.createBitmap((int) (getMeasuredWidth() - f2), i4, Bitmap.Config.ARGB_4444);
            this.u0 = new Canvas(this.t0);
            this.a.c(i4, (int) (getMeasuredWidth() - f2));
            w();
            if (this.y0) {
                x((this.K0 * this.k0.k) - f);
            }
            A(false, true, false);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int measuredHeight = getMeasuredHeight();
            int i5 = u1;
            this.d1.set(0, measuredHeight - ((i4 + i5) + i5), getMeasuredWidth(), getMeasuredHeight());
            setSystemGestureExclusionRects(this.e1);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        long j;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        boolean z = false;
        if (this.l0 != null) {
            boolean z2 = this.N;
            ao1 ao1Var = this.k0;
            if (!z2) {
                ao1Var.c(motionEvent.getActionIndex(), motionEvent);
                getParent().requestDisallowInterceptTouchEvent(false);
                this.v0 = false;
                return false;
            }
            int x = (int) motionEvent.getX(motionEvent.getActionIndex());
            int y = (int) motionEvent.getY(motionEvent.getActionIndex());
            int actionMasked = motionEvent.getActionMasked();
            RectF rectF = this.L0;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked != 5) {
                                if (actionMasked == 6) {
                                    ao1Var.c(motionEvent.getActionIndex(), motionEvent);
                                    return true;
                                }
                            } else {
                                return ao1Var.a(x, y, motionEvent.getActionIndex());
                            }
                        }
                    } else {
                        int i = x - this.g1;
                        int i2 = y - this.h1;
                        if (ao1Var.n[0] == null && !ao1Var.c) {
                            boolean z3 = this.v0;
                            int i3 = this.E0;
                            if (z3) {
                                if ((this.l1 && System.currentTimeMillis() - this.k1 > 200) || Math.abs(i) > Math.abs(i2) || Math.abs(i2) < i3) {
                                    z = true;
                                }
                                this.g1 = x;
                                this.h1 = y;
                                getParent().requestDisallowInterceptTouchEvent(z);
                                C(x, y);
                                return true;
                            }
                            if (rectF.contains(this.i1, this.j1)) {
                                int i4 = this.i1 - x;
                                int i5 = this.j1 - y;
                                if (Math.sqrt((i5 * i5) + (i4 * i4)) > i3 || System.currentTimeMillis() - this.k1 > 200) {
                                    this.v0 = true;
                                    C(x, y);
                                    return true;
                                }
                            }
                            return true;
                        }
                        boolean b = ao1Var.b(x, motionEvent.getActionIndex());
                        if (motionEvent.getPointerCount() > 1) {
                            motionEvent.getY(1);
                            ao1Var.b((int) motionEvent.getX(1), 1);
                        }
                        getParent().requestDisallowInterceptTouchEvent(b);
                        return true;
                    }
                }
                if (!ao1Var.c(motionEvent.getActionIndex(), motionEvent)) {
                    if (rectF.contains(this.i1, this.j1) && !this.v0) {
                        c(false);
                    }
                    yn1[] yn1VarArr = ao1Var.n;
                    yn1 yn1Var = yn1VarArr[0];
                    if (yn1Var != null && (valueAnimator2 = yn1Var.e) != null) {
                        valueAnimator2.cancel();
                    }
                    yn1 yn1Var2 = yn1VarArr[1];
                    if (yn1Var2 != null && (valueAnimator = yn1Var2.e) != null) {
                        valueAnimator.cancel();
                    }
                    yn1VarArr[0] = null;
                    yn1VarArr[1] = null;
                    I();
                    getParent().requestDisallowInterceptTouchEvent(false);
                    this.v0 = false;
                    y();
                    invalidate();
                    if (this.T0) {
                        j = s(this.J, this.K);
                    } else {
                        j = 0;
                    }
                    E(r(this.J, this.K), j, true, true, false);
                    return true;
                }
                return true;
            }
            this.k1 = System.currentTimeMillis();
            getParent().requestDisallowInterceptTouchEvent(true);
            if (!ao1Var.a(x, y, motionEvent.getActionIndex())) {
                this.g1 = x;
                this.i1 = x;
                this.h1 = y;
                this.j1 = y;
                if (rectF.contains(x, y)) {
                    if (this.w0 < 0 || !this.m1) {
                        this.v0 = true;
                        C(x, y);
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public void p(android.graphics.Canvas r14, defpackage.xn1 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji0.p(android.graphics.Canvas, xn1):void");
    }

    public long r(int i, int i2) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        long j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (((uh6) arrayList.get(i3)).n) {
                long t = ((uh6) arrayList.get(i3)).a.b.t(i, i2);
                if (t > j) {
                    j = t;
                }
            }
        }
        return j;
    }

    public long s(int i, int i2) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            if (((uh6) arrayList.get(i3)).n) {
                long v = ((uh6) arrayList.get(i3)).a.b.v(i, i2);
                if (v < j) {
                    j = v;
                }
            }
        }
        return j;
    }

    public void setDateSelectionListener(hi0 hi0Var) {
        this.U0 = hi0Var;
    }

    public void setHeader(wn1 wn1Var) {
        this.n1 = wn1Var;
    }

    public void setLandscape(boolean z) {
        this.M = z;
    }

    public void t() {
        this.P.setStrokeWidth(1.0f);
        this.Q.setStrokeWidth(p1);
        TextPaint textPaint = this.R;
        float f = q1;
        textPaint.setTextSize(f);
        TextPaint textPaint2 = this.S;
        textPaint2.setTextSize(f);
        textPaint2.setTextAlign(Paint.Align.RIGHT);
        TextPaint textPaint3 = this.T;
        textPaint3.setTextSize(f);
        textPaint3.setTextAlign(Paint.Align.CENTER);
        float O = cn.O(6.0f);
        Paint paint = this.W;
        paint.setStrokeWidth(O);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        setLayerType(2, null);
        setWillNotDraw(false);
        vf6 g = g();
        this.x0 = g;
        g.setVisibility(8);
        Paint paint2 = this.b0;
        paint2.setColor(-1);
        paint2.setStrokeWidth(cn.O(3.0f));
        paint2.setStrokeCap(cap);
        G();
    }

    public void u() {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uh6 uh6Var = (uh6) obj;
            boolean z = uh6Var.n;
            tn1 tn1Var = uh6Var.a;
            if (z) {
                long j = tn1Var.e;
                if (((float) j) > this.n0) {
                    this.n0 = (float) j;
                }
            }
            if (z) {
                long j2 = tn1Var.f;
                if (((float) j2) < this.o0) {
                    this.o0 = (float) j2;
                }
            }
            float f = this.n0;
            float f2 = this.o0;
            if (f == f2) {
                this.n0 = f + 1.0f;
                this.o0 = f2 - 1.0f;
            }
        }
    }

    public final void v() {
        int measuredHeight = getMeasuredHeight() - this.s;
        float f = this.y;
        if (f != 0.0f && measuredHeight != 0) {
            this.I = (f / measuredHeight) * q1;
        }
    }

    public final void w() {
        float f;
        if (getMeasuredHeight() > 0 && getMeasuredWidth() > 0) {
            float f2 = o1;
            this.G0 = getMeasuredWidth() - (2.0f * f2);
            this.H0 = f2;
            float measuredWidth = getMeasuredWidth();
            if (this.M) {
                f = w1;
            } else {
                f = f2;
            }
            float f3 = measuredWidth - f;
            this.I0 = f3;
            float f4 = f3 - this.H0;
            this.J0 = f4;
            ao1 ao1Var = this.k0;
            this.K0 = f4 / (ao1Var.l - ao1Var.k);
            I();
            this.s = cn.M(100.0f);
            this.L0.set(this.H0 - f2, 0.0f, this.I0 + f2, getMeasuredHeight() - this.s);
            if (this.l0 != null) {
                this.s0 = (int) (cn.M(20.0f) / (this.G0 / this.l0.a.length));
            }
            v();
        }
    }

    public final void x(float f) {
        int i;
        float f2;
        un1 un1Var = this.l0;
        if (un1Var != null && (i = this.w0) >= 0) {
            long[] jArr = un1Var.a;
            if (i < jArr.length && this.y0) {
                this.x0.c(i, jArr[i], this.d, false, un1Var.j, un1Var.h);
                this.x0.setVisibility(0);
                this.x0.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
                float f3 = (this.l0.b[this.w0] * this.K0) - f;
                int i2 = (f3 > ((this.H0 + this.J0) / 2.0f) ? 1 : (f3 == ((this.H0 + this.J0) / 2.0f) ? 0 : -1));
                int i3 = B1;
                if (i2 > 0) {
                    f2 = f3 - (this.x0.getWidth() + i3);
                } else {
                    f2 = f3 + i3;
                }
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                } else if (this.x0.getMeasuredWidth() + f2 > getMeasuredWidth()) {
                    f2 = getMeasuredWidth() - this.x0.getMeasuredWidth();
                }
                this.x0.setTranslationX(f2);
            }
        }
    }

    public void z() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        ValueAnimator valueAnimator3;
        A(true, true, true);
        ArrayList arrayList = this.d;
        this.q0 = arrayList.size();
        this.r0 = 0;
        while (true) {
            int i = this.r0;
            if (i >= this.q0) {
                break;
            }
            final uh6 uh6Var = (uh6) arrayList.get(i);
            if (uh6Var.n && (valueAnimator3 = uh6Var.i) != null) {
                valueAnimator3.cancel();
            }
            if (!uh6Var.n && (valueAnimator2 = uh6Var.h) != null) {
                valueAnimator2.cancel();
            }
            if (uh6Var.n && uh6Var.o != 1.0f) {
                ValueAnimator valueAnimator4 = uh6Var.h;
                if (valueAnimator4 == null || !valueAnimator4.isRunning()) {
                    ValueAnimator e = e(uh6Var.o, 1.0f, new ValueAnimator.AnimatorUpdateListener(this) {
                        public final ji0 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                            byte b = r3;
                            uh6 uh6Var2 = uh6Var;
                            ji0 ji0Var = this.b;
                            switch (b) {
                                case 0:
                                    uh6Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                    ji0Var.L = true;
                                    ji0Var.invalidate();
                                    return;
                                default:
                                    uh6Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                    ji0Var.L = true;
                                    ji0Var.invalidate();
                                    return;
                            }
                        }
                    });
                    uh6Var.h = e;
                    e.start();
                } else {
                    this.r0++;
                }
            }
            if (!uh6Var.n && uh6Var.o != 0.0f && ((valueAnimator = uh6Var.i) == null || !valueAnimator.isRunning())) {
                ValueAnimator e2 = e(uh6Var.o, 0.0f, new ValueAnimator.AnimatorUpdateListener(this) {
                    public final ji0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                        byte b = r3;
                        uh6 uh6Var2 = uh6Var;
                        ji0 ji0Var = this.b;
                        switch (b) {
                            case 0:
                                uh6Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                ji0Var.L = true;
                                ji0Var.invalidate();
                                return;
                            default:
                                uh6Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                ji0Var.L = true;
                                ji0Var.invalidate();
                                return;
                        }
                    }
                });
                uh6Var.i = e2;
                e2.start();
            }
            this.r0++;
        }
        K();
        if (this.y0) {
            vf6 vf6Var = this.x0;
            int i2 = this.w0;
            un1 un1Var = this.l0;
            vf6Var.c(i2, un1Var.a[i2], arrayList, true, un1Var.j, un1Var.h);
        }
    }

    public void y() {
    }

    public void q(doc docVar) {
    }
}
