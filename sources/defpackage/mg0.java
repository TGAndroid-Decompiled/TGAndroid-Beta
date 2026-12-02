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
public abstract class mg0 extends View implements ul1 {
    public static final boolean B1;
    public static final boolean C1;
    public static final ya4 D1;
    public x8c A0;
    public final int B0;
    public final int C0;
    public float D0;
    public float E;
    public float E0;
    public float F;
    public float F0;
    public int G;
    public float G0;
    public int H;
    public float H0;
    public boolean I;
    public final RectF I0;
    public boolean J;
    public VibrationEffect J0;
    public boolean K;
    public final jg0 K0;
    public final Paint L;
    public final jg0 L0;
    public final Paint M;
    public final hg0 M0;
    public final Paint N;
    public final hg0 N0;
    public final TextPaint O;
    public final jg0 O0;
    public final TextPaint P;
    public final h0 P0;
    public final TextPaint Q;
    public boolean Q0;
    public final Paint R;
    public kg0 R0;
    public final Paint S;
    public float S0;
    public final Paint T;
    public float T0;
    public final Paint U;
    public float U0;
    public final Paint V;
    public float V0;
    public final Rect W;
    public float W0;
    public final stb X0;
    public int Y0;
    public int Z0;
    public lg0 a;
    Path a0;
    public final Rect a1;
    public final ArrayList b;
    public AnimatorSet b0;
    public final ArrayList b1;
    public final ArrayList c;
    public ValueAnimator c0;
    public long c1;
    public final ArrayList d;
    public ValueAnimator d0;
    public int d1;
    public boolean e;
    public Animator e0;
    public int e1;
    public float f;
    public ValueAnimator f0;
    public int f1;
    public boolean g0;
    public int g1;
    public float h;
    public final vl1 h0;
    public long h1;
    public pl1 i0;
    public boolean i1;
    public nl1 j0;
    public boolean j1;
    public float k0;
    public rl1 k1;
    public float l0;
    public float m0;
    public int n;
    public int n0;
    public int o0;
    public int p0;
    public Bitmap q0;
    public int r;
    public Canvas r0;
    public int s;
    public boolean s0;
    public int t0;
    public n66 u0;
    public boolean v0;
    public float w;
    public float w0;
    public float x;
    public boolean x0;
    public float y;
    public boolean y0;
    public byte z0;
    public static final float l1 = ol.O(16.0f);
    public static final float m1 = ol.O(1.5f);
    public static final float n1 = ol.O(12.0f);
    public static final int o1 = ol.M(18.0f);
    public static final int p1 = ol.M(14.0f);
    public static final int q1 = ol.M(10.0f);
    public static final int r1 = ol.M(16.0f);
    public static final int s1 = ol.M(24.0f);
    public static final int t1 = ol.M(16.0f);
    public static final int u1 = ol.M(10.0f);
    public static final int v1 = ol.M(12.0f);
    public static final int w1 = ol.M(8.0f);
    public static final int x1 = ol.M(6.0f);
    public static final int y1 = ol.M(5.0f);
    public static final int z1 = ol.M(2.0f);
    public static final int A1 = ol.M(1.0f);

    static {
        boolean z;
        if (Build.VERSION.SDK_INT < 28) {
            z = true;
        } else {
            z = false;
        }
        B1 = z;
        C1 = true;
        D1 = new ya4((byte) 1);
    }

    public mg0(Context context, stb stbVar) {
        super(context);
        this.b = new ArrayList(10);
        this.c = new ArrayList(25);
        this.d = new ArrayList();
        this.e = true;
        this.w = 250.0f;
        this.x = 0.0f;
        this.y = 0.0f;
        this.E = 0.0f;
        this.F = 0.0f;
        this.I = true;
        this.J = false;
        this.K = true;
        this.L = new Paint();
        this.M = new Paint();
        this.N = new Paint();
        this.O = new TextPaint(1);
        this.P = new TextPaint(1);
        this.Q = new TextPaint(1);
        this.R = new Paint(1);
        this.S = new Paint();
        this.T = new Paint(1);
        this.U = new Paint(1);
        this.V = new Paint(1);
        this.W = new Rect();
        this.a0 = new Path();
        this.g0 = false;
        ?? obj = new Object();
        obj.h = new Rect();
        obj.i = new Rect();
        obj.j = new Rect();
        obj.k = 0.7f;
        obj.l = 1.0f;
        obj.m = 0.1f;
        obj.n = new tl1[]{null, null};
        obj.a = this;
        this.h0 = obj;
        this.s0 = false;
        this.t0 = -1;
        this.v0 = false;
        this.w0 = 0.0f;
        this.x0 = false;
        this.y0 = false;
        this.z0 = (byte) 0;
        this.C0 = ol.M(46.0f);
        this.I0 = new RectF();
        this.K0 = new jg0(this, (byte) 0);
        this.L0 = new jg0(this, (byte) 1);
        this.M0 = new ValueAnimator.AnimatorUpdateListener(this) {
            public final mg0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r2;
                mg0 mg0Var = this.b;
                switch (b) {
                    case 0:
                        mg0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        mg0Var.invalidate();
                        return;
                    default:
                        mg0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        mg0Var.invalidate();
                        return;
                }
            }
        };
        this.N0 = new ValueAnimator.AnimatorUpdateListener(this) {
            public final mg0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r2;
                mg0 mg0Var = this.b;
                switch (b) {
                    case 0:
                        mg0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        mg0Var.invalidate();
                        return;
                    default:
                        mg0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        mg0Var.invalidate();
                        return;
                }
            }
        };
        this.O0 = new jg0(this, (byte) 2);
        this.P0 = new h0(this, (byte) 21);
        this.Q0 = false;
        this.Y0 = 0;
        this.Z0 = 0;
        Rect rect = new Rect();
        this.a1 = rect;
        ArrayList arrayList = new ArrayList();
        this.b1 = arrayList;
        arrayList.add(rect);
        this.c1 = 0L;
        this.j1 = false;
        this.X0 = stbVar;
        t();
        this.B0 = ViewConfiguration.get(context).getScaledTouchSlop();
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
        ofFloat.setInterpolator(D1);
        ofFloat.addUpdateListener(animatorUpdateListener);
        return ofFloat;
    }

    public void A(boolean z, boolean z2, boolean z3) {
        long j;
        if (this.i0 == null) {
            return;
        }
        float f = this.G0;
        vl1 vl1Var = this.h0;
        this.H0 = f / (vl1Var.l - vl1Var.k);
        H();
        if (this.Q0) {
            j = s(this.G, this.H);
        } else {
            j = 0;
        }
        E(r(this.G, this.H), j, z, z2, z3);
        if (this.v0 && !z2) {
            c(false);
            x((this.H0 * vl1Var.k) - l1);
        }
        invalidate();
    }

    public final void B() {
        if (Build.VERSION.SDK_INT >= 26) {
            Vibrator vibrator = (Vibrator) getContext().getSystemService("vibrator");
            if (this.J0 == null) {
                this.J0 = VibrationEffect.createWaveform(new long[]{0, 2}, -1);
            }
            vibrator.cancel();
            vibrator.vibrate(this.J0);
        }
    }

    public void C(int i, int i2) {
        int i3 = this.t0;
        pl1 pl1Var = this.i0;
        if (pl1Var != null) {
            float f = this.H0;
            float f2 = (this.h0.k * f) - l1;
            float f3 = (i + f2) / f;
            if (f3 < 0.0f) {
                this.t0 = 0;
            } else if (f3 > 1.0f) {
                this.t0 = pl1Var.a.length - 1;
            } else {
                int b = pl1Var.b(f3, this.G, this.H);
                this.t0 = b;
                int i4 = b + 1;
                float[] fArr = this.i0.b;
                if (i4 < fArr.length) {
                    if (Math.abs(this.i0.b[this.t0 + 1] - f3) < Math.abs(fArr[b] - f3)) {
                        this.t0++;
                    }
                }
            }
            int i5 = this.t0;
            int i6 = this.H;
            if (i5 > i6) {
                this.t0 = i6;
                i5 = i6;
            }
            int i7 = this.G;
            if (i5 < i7) {
                this.t0 = i7;
                i5 = i7;
            }
            if (i3 != i5) {
                this.v0 = true;
                c(true);
                x(f2);
                kg0 kg0Var = this.R0;
                if (kg0Var != null) {
                    getSelectedDate();
                    z6b z6bVar = (z6b) ((xoa) kg0Var).b;
                    z6bVar.f();
                    z6bVar.b.u0.d(false, false);
                }
                B();
                invalidate();
            }
        }
    }

    public boolean D(pl1 pl1Var) {
        boolean z;
        pl1 pl1Var2 = this.i0;
        long j = 0;
        vl1 vl1Var = this.h0;
        ArrayList arrayList = this.d;
        if (pl1Var2 != pl1Var) {
            invalidate();
            arrayList.clear();
            if (pl1Var != null && pl1Var.d != null) {
                for (int i = 0; i < pl1Var.d.size(); i++) {
                    arrayList.add(h((ol1) pl1Var.d.get(i)));
                }
            }
            d();
            this.i0 = pl1Var;
            if (pl1Var != null) {
                if (pl1Var.a[0] == 0) {
                    vl1Var.k = 0.0f;
                    vl1Var.l = 1.0f;
                } else {
                    float minDistance = getMinDistance();
                    vl1Var.m = minDistance;
                    float f = vl1Var.l;
                    if (f - vl1Var.k < minDistance) {
                        float f2 = f - minDistance;
                        vl1Var.k = f2;
                        if (f2 < 0.0f) {
                            vl1Var.k = 0.0f;
                            vl1Var.l = 1.0f;
                        }
                    }
                }
            }
            z = true;
        } else {
            z = false;
        }
        w();
        if (pl1Var != null) {
            H();
            if (this.Q0) {
                j = s(this.G, this.H);
            }
            E(r(this.G, this.H), j, false, false, false);
            this.k0 = 0.0f;
            this.l0 = 2.1474836E9f;
            u();
            int i2 = pl1Var.j;
            if (i2 != 1 && i2 != 2) {
                this.u0.setSize(arrayList.size());
            } else {
                this.u0.setSize(arrayList.size() << 1);
            }
            this.I = true;
            I();
            return z;
        }
        vl1Var.k = 0.7f;
        vl1Var.l = 1.0f;
        this.l0 = 0.0f;
        this.k0 = 0.0f;
        this.b.clear();
        AnimatorSet animatorSet = this.b0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c0.cancel();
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
        if ((Math.abs(((float) (((long) Math.ceil(((float) j3) / 5.0f)) * 5)) - this.y) >= this.F && j != 0) || ((float) j) != this.E) {
            sl1 f2 = f(j, this.i0.i, j2);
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
                if (this.Q0 && ((float) j5) != this.E) {
                    z4 = true;
                }
                if (z4) {
                    AnimatorSet animatorSet = this.b0;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        this.b0.cancel();
                    }
                    this.U0 = this.w;
                    this.V0 = this.x;
                    this.S0 = 0.0f;
                    this.T0 = 0.0f;
                    this.W0 = f;
                }
            }
            float f6 = (float) j4;
            this.y = f6;
            float f7 = (float) j5;
            this.E = f7;
            v();
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.c1 < 320 && !z2) {
                return;
            }
            this.c1 = currentTimeMillis;
            ValueAnimator valueAnimator = this.c0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.c0.cancel();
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
                AnimatorSet animatorSet2 = this.b0;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    this.b0.cancel();
                }
                this.W0 = 0.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playTogether(e(this.w, f6, this.M0));
                if (this.Q0) {
                    animatorSet3.playTogether(e(this.x, f7, this.N0));
                }
                this.b0 = animatorSet3;
                animatorSet3.start();
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                sl1 sl1Var = (sl1) arrayList.get(i);
                if (sl1Var != f2) {
                    sl1Var.g = sl1Var.f;
                }
            }
            ValueAnimator e = e(0.0f, 255.0f, new sk(this, f2, (byte) 2));
            this.c0 = e;
            e.addListener(new v5(this, f2, (byte) 3));
            this.c0.start();
        }
    }

    public final void F() {
        float f = this.W0;
        if (f != 0.0f) {
            float f2 = this.w;
            float f3 = this.y;
            if (f2 != f3) {
                float f4 = this.S0 + f;
                this.S0 = f4;
                if (f4 > 1.0f) {
                    this.S0 = 1.0f;
                    this.w = f3;
                } else {
                    float f5 = this.U0;
                    this.w = (j63.g.getInterpolation(f4) * (f3 - f5)) + f5;
                }
                invalidate();
            }
            if (this.Q0) {
                float f6 = this.x;
                float f7 = this.E;
                if (f6 != f7) {
                    float f8 = this.T0 + this.W0;
                    this.T0 = f8;
                    if (f8 > 1.0f) {
                        this.T0 = 1.0f;
                        this.x = f7;
                    } else {
                        float f9 = this.V0;
                        this.x = (j63.g.getInterpolation(f8) * (f7 - f9)) + f9;
                    }
                    invalidate();
                }
            }
        }
    }

    public final void G() {
        int i;
        int i2;
        if (this.y0) {
            i = xtb.Qj;
        } else {
            i = xtb.Pj;
        }
        stb stbVar = this.X0;
        int v0 = xtb.v0(i, stbVar);
        TextPaint textPaint = this.O;
        textPaint.setColor(v0);
        if (this.y0) {
            i2 = xtb.Qj;
        } else {
            i2 = xtb.Pj;
        }
        this.P.setColor(xtb.v0(i2, stbVar));
        int v02 = xtb.v0(xtb.Pj, stbVar);
        TextPaint textPaint2 = this.Q;
        textPaint2.setColor(v02);
        int v03 = xtb.v0(xtb.Rj, stbVar);
        Paint paint = this.M;
        paint.setColor(v03);
        int v04 = xtb.v0(xtb.Sj, stbVar);
        Paint paint2 = this.N;
        paint2.setColor(v04);
        this.R.setColor(xtb.v0(xtb.Uj, stbVar));
        this.S.setColor(xtb.v0(xtb.Tj, stbVar));
        this.T.setColor(xtb.v0(xtb.d6, stbVar));
        this.U.setColor(xtb.v0(xtb.Vj, stbVar));
        this.u0.b();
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
            ((m86) obj).a();
        }
        if (this.v0) {
            int i4 = this.t0;
            pl1 pl1Var = this.i0;
            long[] jArr = pl1Var.a;
            if (i4 < jArr.length) {
                this.u0.c(i4, jArr[i4], arrayList, false, pl1Var.j, pl1Var.h);
            }
        }
        this.I = true;
    }

    public final void H() {
        pl1 pl1Var = this.i0;
        if (pl1Var == null) {
            return;
        }
        vl1 vl1Var = this.h0;
        int c = pl1Var.c(Math.max(vl1Var.k, 0.0f));
        this.G = c;
        int a = this.i0.a(Math.min(vl1Var.l, 1.0f), c);
        this.H = a;
        int i = this.G;
        if (a < i) {
            this.H = i;
            a = i;
        }
        rl1 rl1Var = this.k1;
        if (rl1Var != null) {
            long[] jArr = this.i0.a;
            rl1Var.b(jArr[i], jArr[a]);
        }
        I();
    }

    public final void I() {
        pl1 pl1Var = this.i0;
        if (pl1Var != null) {
            float f = this.G0;
            if (f != 0.0f) {
                int i = (int) ((f / (this.H0 * pl1Var.g)) / 6.0f);
                nl1 nl1Var = this.j0;
                if (nl1Var == null || i >= nl1Var.b || i <= nl1Var.c) {
                    int highestOneBit = Integer.highestOneBit(i) << 1;
                    nl1 nl1Var2 = this.j0;
                    if (nl1Var2 == null || nl1Var2.a != highestOneBit) {
                        ValueAnimator valueAnimator = this.d0;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllListeners();
                            this.d0.cancel();
                        }
                        double d = highestOneBit;
                        double d2 = 0.2d * d;
                        nl1 nl1Var3 = new nl1(highestOneBit, (int) (d + d2), (int) (d - d2));
                        nl1Var3.d = 255;
                        nl1 nl1Var4 = this.j0;
                        ArrayList arrayList = this.c;
                        if (nl1Var4 == null) {
                            this.j0 = nl1Var3;
                            nl1Var3.d = 255;
                            arrayList.add(nl1Var3);
                            return;
                        }
                        this.j0 = nl1Var3;
                        this.n0 = arrayList.size();
                        for (int i2 = 0; i2 < this.n0; i2++) {
                            nl1 nl1Var5 = (nl1) arrayList.get(i2);
                            nl1Var5.e = nl1Var5.d;
                        }
                        arrayList.add(nl1Var3);
                        if (arrayList.size() > 2) {
                            arrayList.remove(0);
                        }
                        ValueAnimator duration = e(0.0f, 1.0f, new sk(this, nl1Var3, (byte) 3)).setDuration(200L);
                        this.d0 = duration;
                        duration.addListener(new v5(this, nl1Var3, (byte) 4));
                        this.d0.start();
                    }
                }
            }
        }
    }

    public void J(pl1 pl1Var, long j) {
        int length = pl1Var.a.length;
        long j2 = j - (j % 86400000);
        long j3 = 86399999 + j2;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            long j4 = pl1Var.a[i3];
            if (j2 > j4) {
                i = i3;
            }
            if (j3 > j4) {
                i2 = i3;
            }
        }
        float[] fArr = pl1Var.b;
        float f = fArr[i];
        vl1 vl1Var = this.h0;
        vl1Var.k = f;
        vl1Var.l = fArr[i2];
    }

    public void K() {
        if (C1) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            long j = Long.MAX_VALUE;
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                m86 m86Var = (m86) obj;
                boolean z = m86Var.n;
                ol1 ol1Var = m86Var.a;
                if (z) {
                    long j3 = ol1Var.e;
                    if (j3 > j2) {
                        j2 = j3;
                    }
                }
                if (z) {
                    long j4 = ol1Var.f;
                    if (j4 < j) {
                        j = j4;
                    }
                }
            }
            if ((j != 2147483647L && ((float) j) != 0.0f) || (j2 > 0 && ((float) j2) != this.m0)) {
                this.m0 = (float) j2;
                Animator animator = this.e0;
                if (animator != null) {
                    animator.cancel();
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(e(this.k0, this.m0, this.K0), e(this.l0, 0.0f, this.L0));
                this.e0 = animatorSet;
                animatorSet.start();
            }
        }
    }

    @Override
    public void a(float f, float f2, boolean z) {
        pl1 pl1Var = this.i0;
        if (pl1Var == null) {
            return;
        }
        if (z) {
            int c = pl1Var.c(Math.max(f, 0.0f));
            int a = this.i0.a(Math.min(f2, 1.0f), c);
            E(r(c, a), s(c, a), true, true, false);
            c(false);
            return;
        }
        H();
        invalidate();
    }

    public final void c(boolean z) {
        float f;
        x((this.H0 * this.h0.k) - l1);
        if (this.j1 == z) {
            return;
        }
        this.j1 = z;
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
        }
        float f2 = this.w0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator duration = e(f2, f, this.O0).setDuration(200L);
        this.f0 = duration;
        duration.addListener(this.P0);
        this.f0.start();
    }

    public final void d() {
        this.t0 = -1;
        this.v0 = false;
        this.j1 = false;
        this.u0.setVisibility(8);
        this.w0 = 0.0f;
    }

    public sl1 f(long j, int i, long j2) {
        return new sl1(j, j2, this.Q0, this.i0.h, i, this.O, this.P);
    }

    public n66 g() {
        return new n66(getContext(), this.X0);
    }

    public long getEndDate() {
        return this.i0.a[this.H];
    }

    public float getMinDistance() {
        pl1 pl1Var = this.i0;
        if (pl1Var == null) {
            return 0.1f;
        }
        int length = pl1Var.a.length;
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
        int i = this.t0;
        if (i < 0) {
            return -1L;
        }
        return this.i0.a[i];
    }

    public long getStartDate() {
        return this.i0.a[this.G];
    }

    public m86 h(ol1 ol1Var) {
        return new jf0(ol1Var, this.X0);
    }

    public void i(Canvas canvas) {
        int measuredHeight;
        if (this.i0 != null) {
            byte b = this.z0;
            float f = 1.0f;
            if (b == 2) {
                f = 1.0f - this.A0.f;
            } else if (b == 1) {
                f = this.A0.f;
            } else if (b == 3) {
                f = this.A0.f;
            }
            Paint paint = this.M;
            paint.setAlpha((int) (this.n * f));
            TextPaint textPaint = this.O;
            textPaint.setAlpha((int) (this.f * 255.0f * f));
            this.P.setAlpha((int) (this.f * 255.0f * f));
            int textSize = (int) (o1 - textPaint.getTextSize());
            float measuredHeight2 = (getMeasuredHeight() - this.s) - 1;
            canvas.drawLine(this.E0, measuredHeight2, this.F0, measuredHeight2, paint);
            if (this.Q0) {
                return;
            }
            canvas.drawText("0", l1, measuredHeight - textSize, textPaint);
        }
    }

    public void j(Canvas canvas) {
        float f;
        char c;
        int i;
        int i2;
        if (this.i0 != null) {
            ArrayList arrayList = this.c;
            this.n0 = arrayList.size();
            byte b = this.z0;
            float f2 = 1.0f;
            int i3 = 1;
            if (b == 2) {
                f = 1.0f - this.A0.f;
            } else if (b == 1) {
                f = this.A0.f;
            } else if (b == 3) {
                f = this.A0.f;
            } else {
                f = 1.0f;
            }
            char c2 = 0;
            this.o0 = 0;
            while (true) {
                int i4 = this.o0;
                if (i4 < this.n0) {
                    int i5 = ((nl1) arrayList.get(i4)).d;
                    int i6 = ((nl1) arrayList.get(this.o0)).a;
                    if (i6 == 0) {
                        i6 = i3;
                    }
                    int i7 = this.G - this.p0;
                    while (i7 % i6 != 0) {
                        i7--;
                    }
                    int i8 = this.H - this.p0;
                    while (true) {
                        if (i8 % i6 == 0 && i8 >= this.i0.a.length - i3) {
                            break;
                        }
                        i8++;
                        i5 = i5;
                        i3 = i3;
                        c2 = c2;
                        f2 = 1.0f;
                    }
                    int i9 = this.p0;
                    int i10 = i7 + i9;
                    int i11 = i8 + i9;
                    float f3 = this.H0 * this.h0.k;
                    float f4 = l1;
                    float f5 = f3 - f4;
                    while (i10 < i11) {
                        if (i10 >= 0) {
                            long[] jArr = this.i0.a;
                            if (i10 < jArr.length - i3) {
                                long j = jArr[i10];
                                long j2 = jArr[c2];
                                long j3 = jArr[jArr.length - i3];
                                int i12 = i3;
                                i2 = i5;
                                float f6 = ((((float) (j - j2)) / ((float) (j3 - j2))) * this.H0) - f5;
                                float f7 = f6 - u1;
                                if (f7 > 0.0f) {
                                    float f8 = this.G0;
                                    if (f7 <= f8 + f4) {
                                        float f9 = q1;
                                        int i13 = (f7 > f9 ? 1 : (f7 == f9 ? 0 : -1));
                                        c = c2;
                                        TextPaint textPaint = this.Q;
                                        if (i13 < 0) {
                                            textPaint.setAlpha((int) (i2 * jg4.x(f9, f7, f9, f2) * this.h * f));
                                            i = i12;
                                        } else {
                                            int i14 = (f7 > f8 ? 1 : (f7 == f8 ? 0 : -1));
                                            i = i12;
                                            float f10 = this.h;
                                            if (i14 > 0) {
                                                textPaint.setAlpha((int) utb.C(i2, jg4.x(f7, f8, f4, f2), f10, f));
                                            } else {
                                                textPaint.setAlpha((int) (i2 * f10 * f));
                                            }
                                        }
                                        pl1 pl1Var = this.i0;
                                        String[] strArr = pl1Var.c;
                                        long[] jArr2 = pl1Var.a;
                                        canvas.drawText(strArr[(int) ((jArr2[i10] - jArr2[c]) / pl1Var.k)], f6, ol.M(3.0f) + (getMeasuredHeight() - this.s) + p1, textPaint);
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
                    this.o0++;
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
        if (this.i0 != null) {
            float f9 = this.G0;
            vl1 vl1Var = this.h0;
            float f10 = vl1Var.l;
            float f11 = vl1Var.k;
            float f12 = f9 / (f10 - f11);
            float f13 = l1;
            float f14 = (f11 * f12) - f13;
            canvas.save();
            byte b = this.z0;
            float f15 = 2.0f;
            float f16 = 0.0f;
            int i2 = 2;
            int i3 = 1;
            if (b == 2) {
                x8c x8cVar = this.A0;
                float f17 = x8cVar.f;
                if (f17 > 0.5f) {
                    f = 0.0f;
                } else {
                    f = 1.0f - (f17 * 2.0f);
                }
                canvas.scale((f17 * 2.0f) + 1.0f, 1.0f, x8cVar.d, x8cVar.e);
            } else if (b == 1) {
                float f18 = this.A0.f;
                if (f18 < 0.3f) {
                    f = 0.0f;
                } else {
                    f = f18;
                }
                canvas.save();
                x8c x8cVar2 = this.A0;
                float f19 = x8cVar2.f;
                canvas.scale(f19, f19, x8cVar2.d, x8cVar2.e);
            } else if (b == 3) {
                f = this.A0.f;
            } else {
                f = 1.0f;
            }
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i5 < arrayList.size()) {
                    m86 m86Var = (m86) arrayList.get(i5);
                    boolean z2 = m86Var.n;
                    float[] fArr = m86Var.k;
                    float f20 = f15;
                    Paint paint2 = m86Var.c;
                    if (!z2 && m86Var.o == f16) {
                        f3 = f12;
                        f4 = f14;
                        f5 = f13;
                        i = i4;
                    } else {
                        long[] jArr = m86Var.a.a;
                        m86Var.f.reset();
                        float[] fArr2 = ((tr3) this.i0).b;
                        if (fArr2.length < i2) {
                            f2 = 1.0f;
                        } else {
                            f2 = fArr2[i3] * f12;
                        }
                        int i6 = ((int) (f13 / f2)) + i3;
                        int max = Math.max(i4, this.G - i6);
                        int min = Math.min(((tr3) this.i0).b.length - i3, this.H + i6);
                        int i7 = i4;
                        boolean z3 = true;
                        while (true) {
                            z = B1;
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
                                tr3 tr3Var = (tr3) this.i0;
                                f7 = f14;
                                float f21 = (tr3Var.b[max] * f6) - f7;
                                float f22 = ((float) j) * tr3Var.l[i5];
                                float f23 = this.x;
                                float strokeWidth = paint3.getStrokeWidth() / f20;
                                f8 = f13;
                                float B = ny6.B((getMeasuredHeight() - this.s) - o1, strokeWidth, (f22 - f23) / (this.w - f23), (getMeasuredHeight() - this.s) - strokeWidth);
                                if (z) {
                                    int i8 = i7 + 1;
                                    if (i7 == 0) {
                                        fArr[i7] = f21;
                                        i7 += 2;
                                        fArr[i8] = B;
                                    } else {
                                        fArr[i7] = f21;
                                        fArr[i8] = B;
                                        int i9 = i7 + 3;
                                        fArr[i7 + 2] = f21;
                                        i7 += 4;
                                        fArr[i9] = B;
                                    }
                                } else {
                                    Path path = m86Var.f;
                                    if (z3) {
                                        path.moveTo(f21, B);
                                        z3 = false;
                                    } else {
                                        path.lineTo(f21, B);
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
                        if (this.H - this.G > 100) {
                            paint = paint4;
                            paint.setStrokeCap(Paint.Cap.SQUARE);
                        } else {
                            paint = paint4;
                            paint.setStrokeCap(Paint.Cap.ROUND);
                        }
                        paint.setAlpha((int) (m86Var.o * 255.0f * f));
                        if (!z) {
                            canvas.drawPath(m86Var.f, paint);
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

    public void l(android.graphics.Canvas r12, defpackage.sl1 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg0.l(android.graphics.Canvas, sl1):void");
    }

    public final void m(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg0.m(android.graphics.Canvas):void");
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
        int i4 = r1;
        int i5 = measuredHeight - i4;
        int measuredHeight2 = (getMeasuredHeight() - this.C0) - i4;
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        if (this.i0 != null) {
            int i6 = 0;
            while (i6 < size) {
                jf0 jf0Var = (jf0) arrayList3.get(i6);
                boolean z = jf0Var.n;
                Paint paint = jf0Var.c;
                float[] fArr = jf0Var.k;
                if (!z && jf0Var.o == 0.0f) {
                    i = i5;
                    arrayList = arrayList3;
                    i2 = i6;
                } else {
                    jf0Var.e.reset();
                    float[] fArr2 = this.i0.b;
                    int length = fArr2.length;
                    if (fArr2.length < 2) {
                        f = 1.0f;
                    } else {
                        f = fArr2[1] * this.D0;
                    }
                    long[] jArr = jf0Var.a.a;
                    float f4 = jf0Var.o;
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < length) {
                        int i9 = i6;
                        long j = jArr[i7];
                        if (j < 0) {
                            i3 = i5;
                            arrayList2 = arrayList3;
                        } else {
                            pl1 pl1Var = this.i0;
                            i3 = i5;
                            float f5 = this.D0 * pl1Var.b[i7];
                            if (C1) {
                                f3 = this.k0;
                                f2 = f5;
                                arrayList2 = arrayList3;
                            } else {
                                f2 = f5;
                                arrayList2 = arrayList3;
                                f3 = (float) pl1Var.e;
                            }
                            float x = dn9.x((float) j, f3, f4, 1.0f) * (i3 - measuredHeight2);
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
        pl1 pl1Var;
        int i = this.t0;
        if (i >= 0 && this.v0 && (pl1Var = this.i0) != null) {
            int i2 = (int) (this.r * this.w0);
            float f = this.G0;
            vl1 vl1Var = this.h0;
            float f2 = vl1Var.l;
            float f3 = vl1Var.k;
            float f4 = f / (f2 - f3);
            float f5 = (f3 * f4) - l1;
            float[] fArr = pl1Var.b;
            if (i < fArr.length) {
                float f6 = (fArr[i] * f4) - f5;
                Paint paint = this.N;
                paint.setAlpha(i2);
                canvas.drawLine(f6, 0.0f, f6, this.I0.bottom, paint);
                if (this.e) {
                    ArrayList arrayList = this.d;
                    this.n0 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        this.o0 = i3;
                        int i4 = this.o0;
                        if (i4 < this.n0) {
                            m86 m86Var = (m86) arrayList.get(i4);
                            boolean z = m86Var.n;
                            Paint paint2 = m86Var.d;
                            if (z || m86Var.o != 0.0f) {
                                float f7 = (float) m86Var.a.a[this.t0];
                                float f8 = this.x;
                                float measuredHeight = (getMeasuredHeight() - this.s) - (((f7 - f8) / (this.w - f8)) * ((getMeasuredHeight() - this.s) - o1));
                                paint2.setAlpha((int) (m86Var.o * 255.0f * this.w0));
                                Paint paint3 = this.T;
                                paint3.setAlpha((int) (m86Var.o * 255.0f * this.w0));
                                canvas.drawPoint(f6, measuredHeight, paint2);
                                canvas.drawPoint(f6, measuredHeight, paint3);
                            }
                            i3 = this.o0 + 1;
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
        if (this.x0) {
            super.onDraw(canvas);
            return;
        }
        F();
        int save = canvas.save();
        RectF rectF = this.I0;
        canvas.clipRect(0.0f, rectF.top, getMeasuredWidth(), rectF.bottom);
        i(canvas);
        ArrayList arrayList = this.b;
        this.n0 = arrayList.size();
        int i = 0;
        this.o0 = 0;
        while (true) {
            int i2 = this.o0;
            if (i2 >= this.n0) {
                break;
            }
            l(canvas, (sl1) arrayList.get(i2));
            this.o0++;
        }
        k(canvas);
        while (true) {
            this.o0 = i;
            int i3 = this.o0;
            if (i3 < this.n0) {
                p(canvas, (sl1) arrayList.get(i3));
                i = this.o0 + 1;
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
        if (!this.J) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i));
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), ol.q.y - ol.M(56.0f));
        }
        int measuredWidth = getMeasuredWidth();
        int i3 = this.Y0;
        int i4 = this.C0;
        if (measuredWidth != i3 || getMeasuredHeight() != this.Z0) {
            this.Y0 = getMeasuredWidth();
            this.Z0 = getMeasuredHeight();
            float f = l1;
            float f2 = 2.0f * f;
            this.q0 = Bitmap.createBitmap((int) (getMeasuredWidth() - f2), i4, Bitmap.Config.ARGB_4444);
            this.r0 = new Canvas(this.q0);
            this.a.b(i4, (int) (getMeasuredWidth() - f2));
            w();
            if (this.v0) {
                x((this.H0 * this.h0.k) - f);
            }
            A(false, true, false);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int measuredHeight = getMeasuredHeight();
            int i5 = r1;
            this.a1.set(0, measuredHeight - ((i4 + i5) + i5), getMeasuredWidth(), getMeasuredHeight());
            setSystemGestureExclusionRects(this.b1);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        long j;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        boolean z = false;
        if (this.i0 != null) {
            boolean z2 = this.K;
            vl1 vl1Var = this.h0;
            if (!z2) {
                vl1Var.c(motionEvent.getActionIndex(), motionEvent);
                getParent().requestDisallowInterceptTouchEvent(false);
                this.s0 = false;
                return false;
            }
            int x = (int) motionEvent.getX(motionEvent.getActionIndex());
            int y = (int) motionEvent.getY(motionEvent.getActionIndex());
            int actionMasked = motionEvent.getActionMasked();
            RectF rectF = this.I0;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked != 5) {
                                if (actionMasked == 6) {
                                    vl1Var.c(motionEvent.getActionIndex(), motionEvent);
                                    return true;
                                }
                            } else {
                                return vl1Var.a(x, y, motionEvent.getActionIndex());
                            }
                        }
                    } else {
                        int i = x - this.d1;
                        int i2 = y - this.e1;
                        if (vl1Var.n[0] == null && !vl1Var.c) {
                            boolean z3 = this.s0;
                            int i3 = this.B0;
                            if (z3) {
                                if ((this.i1 && System.currentTimeMillis() - this.h1 > 200) || Math.abs(i) > Math.abs(i2) || Math.abs(i2) < i3) {
                                    z = true;
                                }
                                this.d1 = x;
                                this.e1 = y;
                                getParent().requestDisallowInterceptTouchEvent(z);
                                C(x, y);
                                return true;
                            }
                            if (rectF.contains(this.f1, this.g1)) {
                                int i4 = this.f1 - x;
                                int i5 = this.g1 - y;
                                if (Math.sqrt((i5 * i5) + (i4 * i4)) > i3 || System.currentTimeMillis() - this.h1 > 200) {
                                    this.s0 = true;
                                    C(x, y);
                                    return true;
                                }
                            }
                            return true;
                        }
                        boolean b = vl1Var.b(x, motionEvent.getActionIndex());
                        if (motionEvent.getPointerCount() > 1) {
                            motionEvent.getY(1);
                            vl1Var.b((int) motionEvent.getX(1), 1);
                        }
                        getParent().requestDisallowInterceptTouchEvent(b);
                        return true;
                    }
                }
                if (!vl1Var.c(motionEvent.getActionIndex(), motionEvent)) {
                    if (rectF.contains(this.f1, this.g1) && !this.s0) {
                        c(false);
                    }
                    tl1[] tl1VarArr = vl1Var.n;
                    tl1 tl1Var = tl1VarArr[0];
                    if (tl1Var != null && (valueAnimator2 = tl1Var.e) != null) {
                        valueAnimator2.cancel();
                    }
                    tl1 tl1Var2 = tl1VarArr[1];
                    if (tl1Var2 != null && (valueAnimator = tl1Var2.e) != null) {
                        valueAnimator.cancel();
                    }
                    tl1VarArr[0] = null;
                    tl1VarArr[1] = null;
                    I();
                    getParent().requestDisallowInterceptTouchEvent(false);
                    this.s0 = false;
                    y();
                    invalidate();
                    if (this.Q0) {
                        j = s(this.G, this.H);
                    } else {
                        j = 0;
                    }
                    E(r(this.G, this.H), j, true, true, false);
                    return true;
                }
                return true;
            }
            this.h1 = System.currentTimeMillis();
            getParent().requestDisallowInterceptTouchEvent(true);
            if (!vl1Var.a(x, y, motionEvent.getActionIndex())) {
                this.d1 = x;
                this.f1 = x;
                this.e1 = y;
                this.g1 = y;
                if (rectF.contains(x, y)) {
                    if (this.t0 < 0 || !this.j1) {
                        this.s0 = true;
                        C(x, y);
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public void p(android.graphics.Canvas r14, defpackage.sl1 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg0.p(android.graphics.Canvas, sl1):void");
    }

    public long r(int i, int i2) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        long j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (((m86) arrayList.get(i3)).n) {
                long u = ((m86) arrayList.get(i3)).a.b.u(i, i2);
                if (u > j) {
                    j = u;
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
            if (((m86) arrayList.get(i3)).n) {
                long w = ((m86) arrayList.get(i3)).a.b.w(i, i2);
                if (w < j) {
                    j = w;
                }
            }
        }
        return j;
    }

    public void setDateSelectionListener(kg0 kg0Var) {
        this.R0 = kg0Var;
    }

    public void setHeader(rl1 rl1Var) {
        this.k1 = rl1Var;
    }

    public void setLandscape(boolean z) {
        this.J = z;
    }

    public void t() {
        this.M.setStrokeWidth(1.0f);
        this.N.setStrokeWidth(m1);
        TextPaint textPaint = this.O;
        float f = n1;
        textPaint.setTextSize(f);
        TextPaint textPaint2 = this.P;
        textPaint2.setTextSize(f);
        textPaint2.setTextAlign(Paint.Align.RIGHT);
        TextPaint textPaint3 = this.Q;
        textPaint3.setTextSize(f);
        textPaint3.setTextAlign(Paint.Align.CENTER);
        float O = ol.O(6.0f);
        Paint paint = this.T;
        paint.setStrokeWidth(O);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        setLayerType(2, null);
        setWillNotDraw(false);
        n66 g = g();
        this.u0 = g;
        g.setVisibility(8);
        Paint paint2 = this.V;
        paint2.setColor(-1);
        paint2.setStrokeWidth(ol.O(3.0f));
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
            m86 m86Var = (m86) obj;
            boolean z = m86Var.n;
            ol1 ol1Var = m86Var.a;
            if (z) {
                long j = ol1Var.e;
                if (((float) j) > this.k0) {
                    this.k0 = (float) j;
                }
            }
            if (z) {
                long j2 = ol1Var.f;
                if (((float) j2) < this.l0) {
                    this.l0 = (float) j2;
                }
            }
            float f = this.k0;
            float f2 = this.l0;
            if (f == f2) {
                this.k0 = f + 1.0f;
                this.l0 = f2 - 1.0f;
            }
        }
    }

    public final void v() {
        int measuredHeight = getMeasuredHeight() - this.s;
        float f = this.y;
        if (f != 0.0f && measuredHeight != 0) {
            this.F = (f / measuredHeight) * n1;
        }
    }

    public final void w() {
        float f;
        if (getMeasuredHeight() > 0 && getMeasuredWidth() > 0) {
            float f2 = l1;
            this.D0 = getMeasuredWidth() - (2.0f * f2);
            this.E0 = f2;
            float measuredWidth = getMeasuredWidth();
            if (this.J) {
                f = t1;
            } else {
                f = f2;
            }
            float f3 = measuredWidth - f;
            this.F0 = f3;
            float f4 = f3 - this.E0;
            this.G0 = f4;
            vl1 vl1Var = this.h0;
            this.H0 = f4 / (vl1Var.l - vl1Var.k);
            I();
            this.s = ol.M(100.0f);
            this.I0.set(this.E0 - f2, 0.0f, this.F0 + f2, getMeasuredHeight() - this.s);
            if (this.i0 != null) {
                this.p0 = (int) (ol.M(20.0f) / (this.D0 / this.i0.a.length));
            }
            v();
        }
    }

    public final void x(float f) {
        int i;
        float f2;
        pl1 pl1Var = this.i0;
        if (pl1Var != null && (i = this.t0) >= 0) {
            long[] jArr = pl1Var.a;
            if (i < jArr.length && this.v0) {
                this.u0.c(i, jArr[i], this.d, false, pl1Var.j, pl1Var.h);
                this.u0.setVisibility(0);
                this.u0.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
                float f3 = (this.i0.b[this.t0] * this.H0) - f;
                int i2 = (f3 > ((this.E0 + this.G0) / 2.0f) ? 1 : (f3 == ((this.E0 + this.G0) / 2.0f) ? 0 : -1));
                int i3 = y1;
                if (i2 > 0) {
                    f2 = f3 - (this.u0.getWidth() + i3);
                } else {
                    f2 = f3 + i3;
                }
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                } else if (this.u0.getMeasuredWidth() + f2 > getMeasuredWidth()) {
                    f2 = getMeasuredWidth() - this.u0.getMeasuredWidth();
                }
                this.u0.setTranslationX(f2);
            }
        }
    }

    public void z() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        ValueAnimator valueAnimator3;
        A(true, true, true);
        ArrayList arrayList = this.d;
        this.n0 = arrayList.size();
        this.o0 = 0;
        while (true) {
            int i = this.o0;
            if (i >= this.n0) {
                break;
            }
            final m86 m86Var = (m86) arrayList.get(i);
            if (m86Var.n && (valueAnimator3 = m86Var.i) != null) {
                valueAnimator3.cancel();
            }
            if (!m86Var.n && (valueAnimator2 = m86Var.h) != null) {
                valueAnimator2.cancel();
            }
            if (m86Var.n && m86Var.o != 1.0f) {
                ValueAnimator valueAnimator4 = m86Var.h;
                if (valueAnimator4 == null || !valueAnimator4.isRunning()) {
                    ValueAnimator e = e(m86Var.o, 1.0f, new ValueAnimator.AnimatorUpdateListener(this) {
                        public final mg0 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                            byte b = r3;
                            m86 m86Var2 = m86Var;
                            mg0 mg0Var = this.b;
                            switch (b) {
                                case 0:
                                    m86Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                    mg0Var.I = true;
                                    mg0Var.invalidate();
                                    return;
                                default:
                                    m86Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                    mg0Var.I = true;
                                    mg0Var.invalidate();
                                    return;
                            }
                        }
                    });
                    m86Var.h = e;
                    e.start();
                } else {
                    this.o0++;
                }
            }
            if (!m86Var.n && m86Var.o != 0.0f && ((valueAnimator = m86Var.i) == null || !valueAnimator.isRunning())) {
                ValueAnimator e2 = e(m86Var.o, 0.0f, new ValueAnimator.AnimatorUpdateListener(this) {
                    public final mg0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                        byte b = r3;
                        m86 m86Var2 = m86Var;
                        mg0 mg0Var = this.b;
                        switch (b) {
                            case 0:
                                m86Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                mg0Var.I = true;
                                mg0Var.invalidate();
                                return;
                            default:
                                m86Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                mg0Var.I = true;
                                mg0Var.invalidate();
                                return;
                        }
                    }
                });
                m86Var.i = e2;
                e2.start();
            }
            this.o0++;
        }
        K();
        if (this.v0) {
            n66 n66Var = this.u0;
            int i2 = this.t0;
            pl1 pl1Var = this.i0;
            n66Var.c(i2, pl1Var.a[i2], arrayList, true, pl1Var.j, pl1Var.h);
        }
    }

    public void q(x8c x8cVar) {
    }

    public void y() {
    }
}
