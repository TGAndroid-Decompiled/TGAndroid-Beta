package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LightingColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class h1d extends View {
    public static int P3;
    public static long T3;
    public static int U3;
    public static int V3;
    public static float W3;
    public long A0;
    public float A1;
    public final RectF A2;
    public final Paint A3;
    public float B0;
    public float B1;
    public Drawable B2;
    public LinearGradient B3;
    public long C0;
    public final String C1;
    public qm0 C2;
    public LinearGradient C3;
    public float D0;
    public String D1;
    public boolean D2;
    public LinearGradient D3;
    public final Matrix E;
    public float E0;
    public String E1;
    public boolean E2;
    public final Matrix E3;
    public LinearGradient F;
    public long F0;
    public oy F1;
    public boolean F2;
    public LinearGradient F3;
    public final sc G;
    public float G0;
    public String G1;
    public long G2;
    public LinearGradient G3;
    public qm0 H;
    public float H0;
    public String H1;
    public float H2;
    public final Matrix H3;
    public qm0 I;
    public float I0;
    public float I1;
    public float[] I2;
    public float I3;
    public float J;
    public float J0;
    public float J1;
    public int J2;
    public final d1d J3;
    public float K;
    public boolean K0;
    public float K1;
    public int K2;
    public boolean K3;
    public boolean L;
    public final int L0;
    public float L1;
    public float L2;
    public boolean L3;
    public int M;
    public LinearGradient M0;
    public float M1;
    public float M2;
    public final int[] M3;
    public int N;
    public final Matrix N0;
    public float N1;
    public float N2;
    public int O;
    public String O0;
    public float O1;
    public float O2;
    public int P;
    public StaticLayout P0;
    public boolean P1;
    public final ArrayList P2;
    public boolean Q;
    public StaticLayout Q0;
    public final RectF Q1;
    public final Paint Q2;
    public boolean R;
    public StaticLayout R0;
    public final RectF R1;
    public final RectF R2;
    public boolean S;
    public StaticLayout S0;
    public final RectF S1;
    public final a73 S2;
    public float T;
    public float T0;
    public Drawable T1;
    public final float[] T2;
    public float U;
    public float U0;
    public Drawable U1;
    private final Path U2;
    public float V;
    public int V0;
    public Drawable V1;
    public final e7b V2;
    public float W;
    public final Paint W0;
    public final int W1;
    public boolean W2;
    public final Paint X0;
    public LinearGradient X1;
    public boolean X2;
    private final Path Y0;
    public LinearGradient Y1;
    public boolean Y2;
    private final Path Z0;
    public final Matrix Z1;
    public long Z2;
    public final yja a;
    public float a0;
    public final PathMeasure a1;
    public final TextPaint a2;
    public long a3;
    public final k0c b;
    public float b0;
    public long b1;
    public final Matrix b2;
    public float b3;
    public final gq3 c;
    public float c0;
    public int c1;
    public final TextPaint c2;
    public float c3;
    public final TextPaint d;
    public float d0;
    public float d1;
    public qm0 d2;
    public float d3;
    public final TextPaint e;
    public int e0;
    public long e1;
    public qm0 e2;
    public float e3;
    public final TextPaint f;
    public long f0;
    public final ArrayList f1;
    public qm0 f2;
    public float f3;
    public long g0;
    public boolean g1;
    public String[] g2;
    public float g3;
    public int h;
    public final RectF h0;
    public int[] h1;
    public float h2;
    public float h3;
    public final RectF i0;
    public final ArrayList i1;
    public float i2;
    public float i3;
    public final RectF j0;
    public final Paint j1;
    public float j2;
    public float j3;
    public final RectF k0;
    public float k1;
    public long k2;
    public float k3;
    public final RectF l0;
    public boolean l1;
    public LinearGradient l2;
    public float l3;
    public boolean m0;
    public float m1;
    public RadialGradient m2;
    public Bitmap m3;
    public final TextPaint n;
    public float n0;
    public float n1;
    public LinearGradient n2;
    public float[] n3;
    public float o0;
    public boolean o1;
    public final Paint o2;
    public float[] o3;
    public float p0;
    public int p1;
    public final Paint p2;
    public int p3;
    public float q0;
    public boolean q1;
    public final Paint q2;
    public int q3;
    public final Paint r;
    public float r0;
    public float r1;
    public final Paint r2;
    public int r3;
    public final Paint s;
    public float s0;
    public boolean s1;
    public final Matrix s2;
    public int s3;
    public float t0;
    public final RectF t1;
    public final RectF t2;
    public float t3;
    public float u0;
    private final Path u1;
    public boolean u2;
    public float u3;
    public float v0;
    private final Path v1;
    public boolean v2;
    public float v3;
    public final Paint w;
    public float w0;
    public final Paint w1;
    public long w2;
    public float w3;
    public final Paint x;
    public float x0;
    public final Paint x1;
    public float x2;
    public boolean x3;
    public final Paint y;
    public float y0;
    public float y1;
    public float y2;
    public final Paint y3;
    public float z0;
    public boolean z1;
    public float z2;
    public final Paint z3;
    public static final float N3 = bm.M(19.0f);
    public static final float O3 = bm.M(3.0f);
    public static final float Q3 = bm.M(3.0f);
    public static final float R3 = bm.O(0.5f);
    public static final float S3 = bm.M(6.0f);
    public static final a73 X3 = new a73(0.3d, 0.0d, 0.2d, 1.0d);
    public static final a73 Y3 = tq3.J;

    public h1d(Context context, k0c k0cVar, yja yjaVar) {
        super(context);
        this.c = new gq3();
        this.d = new TextPaint(1);
        this.e = new TextPaint(1);
        this.f = new TextPaint(1);
        this.h = 255;
        TextPaint textPaint = new TextPaint(1);
        this.n = textPaint;
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        this.w = new Paint(1);
        this.x = new Paint(1);
        Paint paint2 = new Paint(1);
        this.y = paint2;
        this.E = new Matrix();
        this.J = -1.0f;
        this.K = -1.0f;
        this.P = 255;
        this.e0 = -1;
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = new RectF();
        this.l0 = new RectF();
        this.s0 = -1.0f;
        this.B0 = -1.0f;
        this.E0 = -1.0f;
        this.G0 = Float.NaN;
        this.L0 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.N0 = new Matrix();
        this.O0 = "";
        this.W0 = new Paint(1);
        this.X0 = new Paint(1);
        this.Y0 = new Path();
        this.Z0 = new Path();
        this.a1 = new PathMeasure();
        this.d1 = -1.0f;
        this.f1 = new ArrayList();
        this.h1 = new int[0];
        this.i1 = new ArrayList();
        this.j1 = new Paint(1);
        this.l1 = true;
        this.m1 = 1.0f;
        this.n1 = 1.0f;
        this.t1 = new RectF();
        this.u1 = new Path();
        this.v1 = new Path();
        this.w1 = new Paint(1);
        this.x1 = new Paint(1);
        this.A1 = Float.NaN;
        this.C1 = wi6.M0(2131744813, null);
        this.Q1 = new RectF();
        this.R1 = new RectF();
        this.S1 = new RectF();
        this.W1 = bm.M(36.0f);
        this.Z1 = new Matrix();
        this.a2 = new TextPaint(1);
        this.b2 = new Matrix();
        this.c2 = new TextPaint(1);
        this.h2 = Float.NaN;
        this.o2 = new Paint(1);
        this.p2 = new Paint(1);
        this.q2 = new Paint(1);
        this.r2 = new Paint(1);
        this.s2 = new Matrix();
        this.t2 = new RectF();
        this.A2 = new RectF();
        this.I2 = new float[0];
        this.P2 = new ArrayList();
        this.Q2 = new Paint(1);
        this.R2 = new RectF();
        this.S2 = a73.h;
        this.T2 = new float[2];
        this.U2 = new Path();
        this.V2 = new e7b(2200);
        this.a3 = 900L;
        this.n3 = new float[0];
        this.o3 = new float[0];
        this.y3 = new Paint();
        this.z3 = new Paint();
        this.A3 = new Paint();
        this.E3 = new Matrix();
        this.H3 = new Matrix();
        this.J3 = new d1d(this, (byte) 1);
        this.M3 = new int[2];
        this.b = k0cVar;
        this.a = yjaVar;
        sc scVar = new sc(context);
        this.G = scVar;
        scVar.setCallback(this);
        nu9.p(textPaint, bm.M(15.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(0.66f));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        L();
    }

    public static void I(g1d g1dVar, float f, float[] fArr) {
        float g = xu2.g(f, g1dVar.j, 0.12f, 1.0f, 0.0f);
        float f2 = g1dVar.l;
        float f3 = g1dVar.d;
        float f4 = f2 - f3;
        if (g1dVar.m) {
            fArr[0] = f3;
            fArr[1] = f2 - (f4 * g);
            return;
        }
        fArr[0] = (f4 * g) + f3;
        fArr[1] = f2;
    }

    public static ArrayList K(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str.length()) {
            while (i < str.length() && Character.isWhitespace(str.charAt(i))) {
                i++;
            }
            if (i >= str.length()) {
                break;
            }
            int i2 = i;
            while (i2 < str.length() && !Character.isWhitespace(str.charAt(i2))) {
                i2++;
            }
            arrayList.add(new int[]{i, i2});
            i = i2;
        }
        return arrayList;
    }

    public static float a(float f, float f2, float f3, float f4) {
        return ho4.z(1.0f, (float) Math.exp((-f3) / f4), f2 - f, f);
    }

    public static int d(String str, String str2) {
        int min = Math.min(str.length(), str2.length());
        int i = 0;
        while (i < min && str.charAt(i) == str2.charAt(i)) {
            i++;
        }
        while (i > 0 && !Character.isWhitespace(str2.charAt(i - 1))) {
            i--;
        }
        return i;
    }

    public static int t(int[] iArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 < iArr.length) {
                i2 += Math.max(0, iArr[i3] - iArr[i]);
                i += 2;
            } else {
                return i2;
            }
        }
    }

    public final float A(long j) {
        return Y3.getInterpolation(Math.max(0.0f, Math.min(1.0f, ((float) (j - this.Z2)) / ((float) this.a3))));
    }

    public final float B(float f) {
        float f2 = 0.0f;
        if (this.d3 <= this.c3) {
            return 0.0f;
        }
        float f3 = ((float) this.a3) / 1000.0f;
        for (int i = 0; i < 24; i++) {
            float f4 = (f2 + f3) / 2.0f;
            if (x(f4) < f) {
                f2 = f4;
            } else {
                f3 = f4;
            }
        }
        return Math.min(f3, ((float) this.a3) / 1000.0f);
    }

    public final void C() {
        float lineLeft;
        float lineRight;
        if (this.c1 > 0) {
            if (this.O0.isEmpty()) {
                this.P0 = null;
                return;
            }
            SpannableString spannableString = new SpannableString(this.O0);
            ArrayList arrayList = this.f1;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f1d f1dVar = (f1d) obj;
                int i2 = f1dVar.b;
                if (i2 > f1dVar.a && i2 <= spannableString.length()) {
                    spannableString.setSpan(new jr3(f1dVar, (byte) 1), f1dVar.a, f1dVar.b, 33);
                }
            }
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                int[] iArr = this.h1;
                if (i4 >= iArr.length) {
                    break;
                }
                int max = Math.max(0, iArr[i3]);
                int min = Math.min(spannableString.length(), this.h1[i4]);
                if (min > max) {
                    spannableString.setSpan(new e1d((byte) 0), max, min, 33);
                }
                i3 += 2;
            }
            this.P0 = b(spannableString, this.d);
            ArrayList arrayList2 = this.i1;
            arrayList2.clear();
            int i5 = 0;
            while (true) {
                int i6 = i5 + 1;
                int[] iArr2 = this.h1;
                if (i6 < iArr2.length) {
                    int max2 = Math.max(0, iArr2[i5]);
                    int min2 = Math.min(spannableString.length(), this.h1[i6]);
                    if (min2 > max2) {
                        int lineForOffset = this.P0.getLineForOffset(max2);
                        int lineForOffset2 = this.P0.getLineForOffset(min2);
                        for (int i7 = lineForOffset; i7 <= lineForOffset2; i7++) {
                            StaticLayout staticLayout = this.P0;
                            if (i7 == lineForOffset) {
                                lineLeft = staticLayout.getPrimaryHorizontal(max2);
                            } else {
                                lineLeft = staticLayout.getLineLeft(i7);
                            }
                            StaticLayout staticLayout2 = this.P0;
                            if (i7 == lineForOffset2) {
                                lineRight = staticLayout2.getPrimaryHorizontal(min2);
                            } else {
                                lineRight = staticLayout2.getLineRight(i7);
                            }
                            if ((i7 != lineForOffset2 || min2 <= 0 || min2 != this.P0.getLineStart(i7)) && lineRight - lineLeft >= 1.0f) {
                                float f = Q3;
                                float f2 = R3;
                                arrayList2.add(new RectF(lineLeft - f, this.P0.getLineTop(i7) + f2, lineRight + f, this.P0.getLineBottom(i7) - f2));
                            }
                        }
                    }
                    i5 += 2;
                } else {
                    return;
                }
            }
        }
    }

    public final float D() {
        int M = bm.M(22.0f) + bm.M(12.0f);
        return this.n.measureText(wi6.M0(2131745224, null)) + bm.M(8.0f) + M + bm.M(16.0f);
    }

    public final void E(java.util.ArrayList r41, boolean[] r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1d.E(java.util.ArrayList, boolean[], boolean):void");
    }

    public final void F(long j) {
        int i;
        int f;
        int i2;
        int f2;
        float f3;
        if (!this.u2) {
            return;
        }
        if (this.F3 == null) {
            if (this.L) {
                i2 = gq3.e(-10777345);
            } else {
                i2 = this.N | (-16777216);
            }
            if (this.L) {
                f2 = gq3.e(-6128385);
            } else {
                f2 = fp2.f(0.3f, this.N | (-16777216), -1);
            }
            if (this.L) {
                f3 = 0.6f;
            } else {
                f3 = 0.95f;
            }
            int f4 = fp2.f(f3, this.M, i2);
            int f5 = fp2.f(f3, this.M, f2);
            this.F3 = new LinearGradient(0.0f, 0.0f, bm.M(150.0f), 0.0f, new int[]{this.M, f4, fp2.f(0.5f, f4, f5), f5, this.M}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.MIRROR);
        }
        float f6 = ((float) (j - this.w2)) / 1000.0f;
        if (this.G3 == null) {
            if (this.L) {
                i = gq3.e(-10777345);
            } else {
                i = this.N | (-16777216);
            }
            if (this.L) {
                f = gq3.e(-6128385);
            } else {
                f = fp2.f(0.3f, i, -1);
            }
            float M = bm.M(140.0f);
            int i3 = this.M;
            this.G3 = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{i3, i, f, i, i3}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
        }
        float f7 = (f6 % 1.4f) / 1.4f;
        float f8 = f7 * f7;
        Matrix matrix = this.H3;
        matrix.reset();
        matrix.setRotate(12.0f);
        matrix.postTranslate(nu9.v(Math.max(bm.M(140.0f), this.c1), bm.M(140.0f), (3.0f - (f7 * 2.0f)) * f8, -bm.M(140.0f)), 0.0f);
        this.G3.setLocalMatrix(matrix);
        this.d.setShader(this.G3);
    }

    public final void G() {
        if (this.H == null) {
            yja yjaVar = this.a;
            this.H = yjaVar.m(this);
            this.I = yjaVar.m(this);
        }
        if (!this.Q) {
            this.Q = true;
            this.g0 = SystemClock.uptimeMillis();
            this.m0 = false;
            this.c.f();
            this.X2 = false;
            Bitmap bitmap = this.m3;
            if (bitmap != null) {
                bitmap.recycle();
                this.m3 = null;
            }
            this.D2 = false;
            this.V2.a();
            this.v2 = false;
            this.y2 = 0.0f;
            this.H1 = null;
            this.G1 = null;
            this.D1 = null;
            this.E1 = null;
            oy oyVar = this.F1;
            if (oyVar == null) {
                oyVar = new oy(this, this.e.getTextSize());
                this.F1 = oyVar;
            }
            oyVar.i(wi6.M0(2131744794, null), false);
            this.R0 = null;
            this.I1 = 0.0f;
            this.u2 = false;
            this.x2 = 0.0f;
            this.j2 = 0.0f;
            this.W2 = false;
            this.K3 = false;
            this.L3 = false;
        }
        setVisibility(0);
        invalidate();
    }

    public final void H(float f, float f2, float f3, long j, Canvas canvas) {
        e7b e7bVar;
        float f4;
        int i;
        float f5;
        float f6;
        int i2;
        float f7;
        float f8;
        float f9;
        g1d g1dVar;
        float f10;
        char c;
        g1d g1dVar2;
        int i3;
        float f11;
        Canvas canvas2 = canvas;
        float f12 = ((float) (j - this.G2)) / 1000.0f;
        float f13 = 0.4f;
        float f14 = 1.0f;
        float f15 = 0.0f;
        float interpolation = this.S2.getInterpolation(xu2.g(f12, 0.08f, 0.4f, 1.0f, 0.0f));
        int i4 = this.M;
        TextPaint textPaint = this.d;
        textPaint.setColor(i4);
        ArrayList arrayList = this.P2;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            int i6 = i5 + 1;
            g1d g1dVar3 = (g1d) arrayList.get(i5);
            if (g1dVar3.c) {
                float max = Math.max(f15, Math.min(f14, ((f12 - g1dVar3.j) - 0.26f) / 0.12f));
                if (max <= f15) {
                    i5 = i6;
                } else {
                    float f16 = g1dVar3.h;
                    float f17 = g1dVar3.k;
                    float M = (bm.M(10.0f) + f17) * max;
                    float f18 = M + f16;
                    f4 = f13;
                    if (g1dVar3.m) {
                        f16 += f17;
                    } else {
                        M = bm.M(4.0f);
                    }
                    float f19 = f16 - M;
                    float max2 = Math.max(f15, Math.min(f14, (((f12 - g1dVar3.j) - 0.26f) - 0.12f) / 0.45f));
                    int i7 = this.N;
                    if (g1dVar3.q) {
                        i = P3;
                    } else {
                        i = this.M;
                    }
                    f5 = f14;
                    textPaint.setColor(fp2.f(m0c.B(max2, 2.0f, 3.0f, max2 * max2), i7, i));
                    textPaint.setAlpha((int) (255.0f * f3 * f5));
                    canvas2.save();
                    float f20 = f + f19;
                    float M2 = (f2 + g1dVar3.i) - bm.M(40.0f);
                    if (g1dVar3.m) {
                        f6 = f + g1dVar3.h + g1dVar3.k + bm.M(4.0f);
                    } else {
                        f6 = f + f18;
                    }
                    canvas2.clipRect(f20, M2, f6, f2 + g1dVar3.i + bm.M(20.0f));
                    canvas2.drawText(g1dVar3.a, f + g1dVar3.h, f2 + g1dVar3.i, textPaint);
                    canvas2.restore();
                    textPaint.setColor(this.M);
                    g1dVar3.n = f + g1dVar3.h;
                    g1dVar3.o = f2 + g1dVar3.i;
                    i5 = i6;
                    f13 = f4;
                    f14 = f5;
                    f15 = 0.0f;
                }
            } else {
                f4 = f13;
                f5 = f14;
                if (g1dVar3.b) {
                    boolean r = r(g1dVar3);
                    float[] fArr = this.T2;
                    if (r) {
                        int indexOf = arrayList.indexOf(g1dVar3);
                        int i8 = indexOf;
                        while (!q((g1d) arrayList.get(i8))) {
                            i8++;
                        }
                        float f21 = this.M2;
                        float f22 = R3;
                        float f23 = g1dVar3.f + f21 + f22;
                        f10 = 0.5f;
                        float f24 = (f21 + g1dVar3.g) - f22;
                        float f25 = this.L2;
                        c = 1;
                        float f26 = Q3;
                        RectF rectF = this.R2;
                        rectF.set((g1dVar3.d + f25) - f26, f23, f25 + ((g1d) arrayList.get(i8)).l + f26, f24);
                        this.U2.rewind();
                        Path path = this.U2;
                        float f27 = S3;
                        g1d g1dVar4 = g1dVar3;
                        path.addRoundRect(rectF, f27, f27, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.U2);
                        int i9 = this.O;
                        float f28 = f23;
                        Paint paint = this.Q2;
                        paint.setColor(i9);
                        paint.setAlpha((int) (Color.alpha(this.O) * f3));
                        int i10 = indexOf;
                        while (i10 <= i8) {
                            g1d g1dVar5 = (g1d) arrayList.get(i10);
                            I(g1dVar5, f12, fArr);
                            float f29 = fArr[1];
                            float f30 = fArr[0];
                            if (f29 - f30 < 0.5f) {
                                g1dVar2 = g1dVar4;
                                i3 = i8;
                                f11 = f28;
                            } else {
                                if (f30 <= g1dVar5.d + 0.5f && i10 == indexOf) {
                                    f30 -= f26;
                                }
                                if (f29 >= g1dVar5.l - 0.5f && i10 == i8) {
                                    f29 += f26;
                                }
                                float f31 = this.L2;
                                float f32 = f31 + f30;
                                float f33 = f31 + f29;
                                g1dVar2 = g1dVar4;
                                i3 = i8;
                                f11 = f28;
                                canvas2 = canvas;
                                canvas2.drawRect(f32, f11, f33, f24, paint);
                            }
                            i10++;
                            f28 = f11;
                            i8 = i3;
                            g1dVar4 = g1dVar2;
                        }
                        g1dVar = g1dVar4;
                        canvas2.restore();
                    } else {
                        g1dVar = g1dVar3;
                        f10 = 0.5f;
                        c = 1;
                    }
                    I(g1dVar, f12, fArr);
                    if (Math.min(fArr[c], (g1dVar.d + g1dVar.k) + bm.M(4.0f)) - Math.max(fArr[0], g1dVar.d - bm.M(4.0f)) < f10) {
                        i5 = i6;
                        f13 = f4;
                        f14 = f5;
                        f15 = 0.0f;
                    } else {
                        canvas2.save();
                        float f34 = this.L2;
                        float f35 = fArr[0];
                        float f36 = g1dVar.d;
                        if (f35 <= f36 + f10) {
                            f35 = f36 - bm.M(4.0f);
                        }
                        float f37 = f34 + f35;
                        float M3 = (this.M2 + g1dVar.f) - bm.M(4.0f);
                        float f38 = this.L2;
                        float f39 = fArr[c];
                        if (f39 >= g1dVar.l - f10) {
                            f39 = g1dVar.d + g1dVar.k + bm.M(4.0f);
                        }
                        canvas2.clipRect(f37, M3, f38 + f39, this.M2 + g1dVar.g + bm.M(4.0f));
                        textPaint.setColor(P3);
                        textPaint.setAlpha((int) (f3 * 255.0f));
                        canvas2.drawText(g1dVar.a, this.L2 + g1dVar.d, this.M2 + g1dVar.e, textPaint);
                        textPaint.setColor(this.M);
                        canvas2.restore();
                        f7 = f12;
                        f8 = f5;
                        f9 = 0.0f;
                    }
                } else {
                    float f40 = this.L2 + g1dVar3.d;
                    float f41 = this.M2 + g1dVar3.e;
                    float f42 = f + g1dVar3.h;
                    float f43 = f2 + g1dVar3.i;
                    if (!this.E2 && g1dVar3.q) {
                        i2 = P3;
                    } else {
                        i2 = this.M;
                    }
                    textPaint.setColor(i2);
                    float f44 = 255.0f * f3 * f5;
                    float f45 = f43 - f41;
                    if (Math.abs(f45) > textPaint.getTextSize() * 1.9f) {
                        f9 = 0.0f;
                        float max3 = Math.max(0.0f, f5 - (2.2f * interpolation));
                        f7 = f12;
                        f8 = f5;
                        float g = xu2.g(interpolation, 0.25f, 0.55f, f8, 0.0f);
                        if (max3 > 0.0f) {
                            textPaint.setAlpha((int) (f44 * max3));
                            canvas2.drawText(g1dVar3.a, f40, f41, textPaint);
                        }
                        if (g > 0.0f) {
                            textPaint.setAlpha((int) (f44 * g));
                            canvas2.drawText(g1dVar3.a, f42, f43, textPaint);
                        }
                        textPaint.setColor(this.M);
                        g1dVar3.n = f42;
                        g1dVar3.o = f43;
                    } else {
                        f7 = f12;
                        f8 = f5;
                        f9 = 0.0f;
                        float z = ho4.z(f42, f40, interpolation, f40);
                        float f46 = (f45 * interpolation) + f41;
                        textPaint.setAlpha((int) f44);
                        canvas2.drawText(g1dVar3.a, z, f46, textPaint);
                        textPaint.setColor(this.M);
                        g1dVar3.n = z;
                        g1dVar3.o = f46;
                    }
                }
                f14 = f8;
                f15 = f9;
                i5 = i6;
                f12 = f7;
                f13 = f4;
            }
        }
        float f47 = f12;
        float f48 = f13;
        textPaint.setAlpha(255);
        float f49 = bm.p;
        while (true) {
            int i11 = this.K2;
            int i12 = this.J2;
            e7bVar = this.V2;
            if (i11 >= i12) {
                break;
            }
            float[] fArr2 = this.I2;
            int i13 = i11 * 3;
            if (fArr2[i13 + 2] > f47) {
                break;
            }
            this.K2 = i11 + 1;
            float f50 = f + fArr2[i13];
            float f51 = f2 + fArr2[i13 + 1];
            RectF rectF2 = this.i0;
            if (f51 >= rectF2.top && f51 <= rectF2.bottom) {
                double d = e7bVar.d() * 3.141592653589793d * 2.0d;
                float d2 = ((e7bVar.d() * 18.0f) + 8.0f) * f49;
                this.V2.i((((float) Math.cos(d)) * d2) + f50, o40.y((float) Math.sin(d), d2, 0.7f, f51), f50, f51, ((e7bVar.d() * f48) + 0.8f) * 0.26f);
            }
        }
        if (f47 >= this.H2) {
            this.D2 = false;
            arrayList.clear();
            e7bVar.R = bm.M(10.0f);
        }
    }

    public final boolean J(g1d g1dVar, boolean z) {
        float M;
        float M2;
        if (z) {
            M = g1dVar.f;
            M2 = g1dVar.g;
        } else {
            M = g1dVar.i - bm.M(14.0f);
            M2 = g1dVar.i + bm.M(4.0f);
        }
        if (M2 >= this.k3 - bm.M(2.0f)) {
            if (M <= Math.max(1.0f, this.l3) + this.k3 + bm.M(2.0f)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1d.L():void");
    }

    public final void M() {
        float f;
        int i;
        int u0;
        int f2;
        int f3;
        int f4;
        int[] iArr;
        if (this.M0 == null) {
            int[] iArr2 = this.c.B;
            boolean z = this.L;
            k0c k0cVar = this.b;
            if (z) {
                i = p0c.Ge;
                u0 = gq3.d(p0c.u0(i, k0cVar));
            } else {
                i = p0c.Ge;
                u0 = p0c.u0(i, k0cVar);
            }
            int i2 = u0 | (-16777216);
            if (this.L) {
                f2 = gq3.e(-7359233);
            } else {
                f2 = fp2.f(0.55f, iArr2[0], iArr2[4]);
            }
            if (this.L) {
                f3 = gq3.e(-7411982);
            } else {
                f3 = fp2.f(0.55f, iArr2[1], iArr2[4]);
            }
            if (this.L) {
                f4 = gq3.e(-4940545);
            } else {
                f4 = fp2.f(0.55f, iArr2[2], iArr2[4]);
            }
            if (this.L) {
                int e = gq3.e(-7359233);
                int e2 = gq3.e(-5650177);
                iArr = new int[]{fp2.f(0.58f, i2, e), fp2.f(0.45f, i2, e2), fp2.f(0.58f, i2, e), fp2.f(0.45f, i2, e2)};
            } else {
                int u02 = p0c.u0(i, k0cVar);
                int alpha = Color.alpha(u02);
                int[] iArr3 = new int[4];
                iArr3[0] = f2;
                iArr3[1] = f3;
                iArr3[2] = f4;
                iArr3[3] = f2;
                for (int i3 = 0; i3 < 4; i3++) {
                    iArr3[i3] = fp2.p(fp2.f(0.12f, u02 | (-16777216), iArr3[i3]), alpha);
                }
                iArr = iArr3;
            }
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr, (float[]) null, Shader.TileMode.MIRROR);
            this.M0 = linearGradient;
            TextPaint textPaint = this.e;
            textPaint.setShader(linearGradient);
            textPaint.setColor(-1);
            this.P = 148;
        }
        if (this.L) {
            f = 260.0f;
        } else {
            f = 160.0f;
        }
        float M = bm.M(f);
        Matrix matrix = this.N0;
        matrix.setScale(M, 1.0f);
        matrix.postTranslate((((float) (SystemClock.uptimeMillis() % 6000)) / 6000.0f) * 2.0f * M, 0.0f);
        this.M0.setLocalMatrix(matrix);
    }

    public final StaticLayout b(CharSequence charSequence, TextPaint textPaint) {
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, Math.max(1, this.c1)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(false).build();
    }

    public final void c() {
        int u0 = p0c.u0(p0c.Je, this.b);
        if (u0 != this.p1) {
            this.p1 = u0;
            L();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        yja yjaVar = this.a;
        if (yjaVar != null) {
            f = yjaVar.F();
        } else {
            f = 0.0f;
        }
        float max = Math.max(0.0f, Math.min(1.0f, f));
        this.r1 = max;
        if (yjaVar != null) {
            q1d q1dVar = (q1d) yjaVar.e;
            if (q1dVar.b0 != null && Math.abs(max - q1dVar.e0) >= 0.002f) {
                q1dVar.e0 = max;
                if (max <= 0.002f) {
                    q1dVar.b0.setLayerType(0, null);
                } else {
                    int round = Math.round((1.0f - max) * 255.0f);
                    Paint paint = new Paint();
                    paint.setColorFilter(new LightingColorFilter(Color.rgb(round, round, round), 0));
                    q1dVar.b0.setLayerType(2, paint);
                }
            }
        }
        if (max <= 0.002f) {
            super.draw(canvas);
            return;
        }
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.draw(canvas);
        canvas.drawColor(Color.argb(Math.round(max * 255.0f), 0, 0, 0), PorterDuff.Mode.SRC_ATOP);
        canvas.restoreToCount(saveLayer);
    }

    public final void e(Canvas canvas, String str, float f) {
        RectF rectF = this.j0;
        float centerY = rectF.centerY();
        float M = rectF.left + bm.M(12.0f);
        int i = (int) M;
        sc scVar = this.G;
        scVar.setBounds(i, (int) (centerY - bm.M(12.0f)), bm.M(24.0f) + i, (int) (bm.M(12.0f) + centerY));
        int i2 = (int) (255.0f * f);
        scVar.setAlpha(i2);
        scVar.draw(canvas);
        float M2 = M + bm.M(6.0f) + bm.M(24.0f);
        TextPaint textPaint = this.n;
        int alpha = textPaint.getAlpha();
        textPaint.setAlpha(i2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(str, M2, xu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, centerY), textPaint);
        textPaint.setAlpha(alpha);
        boolean isEmpty = this.v1.isEmpty();
        Paint paint = this.w1;
        if (isEmpty) {
            this.v1.moveTo(-bm.O(3.8f), bm.O(1.9f));
            this.v1.lineTo(0.0f, -bm.O(1.9f));
            this.v1.lineTo(bm.O(3.8f), bm.O(1.9f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.O(1.75f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        float M3 = (((rectF.right - bm.M(10.0f)) - bm.M(14.0f)) - bm.M(8.0f)) - bm.M(1.0f);
        this.y1 = M3;
        int p1 = p0c.p1(0.14f * f, textPaint.getColor());
        Paint paint2 = this.x1;
        paint2.setColor(p1);
        canvas.drawRect(M3, rectF.centerY() - bm.M(10.0f), M3 + bm.M(1.0f), rectF.centerY() + bm.M(10.0f), paint2);
        paint.setColor(textPaint.getColor());
        paint.setAlpha(i2);
        canvas.save();
        canvas.translate((rectF.right - bm.M(10.0f)) - bm.M(7.0f), rectF.centerY());
        canvas.drawPath(this.v1, paint);
        canvas.restore();
    }

    public final void f(Canvas canvas, float f, float f2, float f3, float f4, long j) {
        if (!this.L) {
            return;
        }
        LinearGradient linearGradient = this.l2;
        Paint paint = this.p2;
        Paint paint2 = this.o2;
        Paint paint3 = this.q2;
        if (linearGradient == null) {
            LinearGradient linearGradient2 = new LinearGradient(-1.0f, 0.0f, 1.0f, 0.0f, new int[]{gq3.e(-7447553), gq3.e(-13649665), gq3.e(-13665281)}, (float[]) null, Shader.TileMode.MIRROR);
            this.l2 = linearGradient2;
            paint2.setShader(linearGradient2);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{788529151, 536870911, 234881023, 16777215}, new float[]{0.0f, 0.35f, 0.7f, 1.0f}, tileMode);
            this.m2 = radialGradient;
            paint.setShader(radialGradient);
            LinearGradient linearGradient3 = new LinearGradient(0.0f, -1.0f, 0.0f, 1.0f, new int[]{1090519039, 184549375, 352321535}, new float[]{0.0f, 0.6f, 1.0f}, tileMode);
            this.n2 = linearGradient3;
            paint3.setShader(linearGradient3);
            paint3.setStyle(Paint.Style.STROKE);
        }
        float f5 = ((float) (j % 5000)) / 5000.0f;
        Matrix matrix = this.s2;
        matrix.setTranslate(4.0f * f5, 0.0f);
        float f6 = 2.6f * f3;
        matrix.postScale(f6, f6);
        matrix.postRotate(35.0f);
        matrix.postTranslate(f, f2);
        this.l2.setLocalMatrix(matrix);
        int i = (int) (255.0f * f4);
        paint2.setAlpha(i);
        canvas.drawCircle(f, f2, f3, paint2);
        float sin = 0.06f * f3 * ((float) Math.sin(f5 * 3.141592653589793d * 2.0d));
        float f7 = 0.62f * f3;
        matrix.setScale(1.35f * f3, f7);
        matrix.postTranslate(f + sin, f2 - f7);
        this.m2.setLocalMatrix(matrix);
        paint.setAlpha(i);
        canvas.drawCircle(f, f2, f3, paint);
        matrix.setScale(f3, f3);
        matrix.postTranslate(f, f2);
        this.n2.setLocalMatrix(matrix);
        paint3.setStrokeWidth(Math.max(1.0f, bm.O(0.8f)));
        paint3.setAlpha(i);
        canvas.drawCircle(f, f2, f3 - bm.O(0.4f), paint3);
    }

    public final void g(Canvas canvas, qm0 qm0Var, RectF rectF, float f) {
        int i;
        float height = rectF.height() / 2.0f;
        if (qm0Var != null) {
            qm0Var.s(height);
            qm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            qm0Var.setAlpha((int) (f * 255.0f));
            qm0Var.draw(canvas);
            return;
        }
        if (this.L) {
            i = 217;
        } else {
            i = 235;
        }
        Paint paint = this.r;
        paint.setAlpha((int) (i * f));
        canvas.drawRoundRect(rectF, height, height, paint);
    }

    public float getFieldBottomInWindow() {
        if (getVisibility() == 0 && getAlpha() >= 0.05f) {
            RectF rectF = this.i0;
            if (!rectF.isEmpty() && getParent() != null) {
                int[] iArr = new int[2];
                getLocationInWindow(iArr);
                return iArr[1] + rectF.bottom;
            }
            return Float.NaN;
        }
        return Float.NaN;
    }

    public float getMaxTextHeight() {
        return this.s0;
    }

    public String getShownText() {
        return this.O0;
    }

    public final void h(Canvas canvas, RectF rectF, float f) {
        boolean z;
        TextPaint textPaint;
        float f2;
        boolean z2;
        if (this.T1 == null) {
            this.T1 = getContext().getResources().getDrawable(2131232208).mutate();
        }
        TextPaint textPaint2 = this.n;
        int color = textPaint2.getColor();
        float centerY = rectF.centerY();
        this.T1.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        float f3 = 255.0f * f;
        int i = (int) f3;
        this.T1.setAlpha(i);
        int M = (int) (rectF.left + bm.M(12.0f));
        int M2 = (int) (centerY - bm.M(9.0f));
        this.T1.setBounds(M, M2, bm.M(18.0f) + M, bm.M(18.0f) + M2);
        this.T1.draw(canvas);
        float M3 = (rectF.right - bm.M(13.0f)) - bm.M(4.0f);
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, M3 - bm.M(8.0f), rectF.bottom);
        int alpha = textPaint2.getAlpha();
        float M4 = rectF.left + bm.M(12.0f) + bm.M(18.0f) + bm.M(6.0f);
        if (this.D1 == null && this.O1 < 0.99f) {
            z = true;
        } else {
            z = false;
        }
        String str = this.C1;
        TextPaint textPaint3 = this.c2;
        if (z) {
            f2 = 2.0f;
            if (this.X1 == null) {
                this.X1 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, -1, 16777215}, (float[]) null, Shader.TileMode.CLAMP);
                textPaint3.setTypeface(textPaint2.getTypeface());
            }
            textPaint3.setTextSize(textPaint2.getTextSize());
            float measureText = textPaint2.measureText(str);
            float M5 = bm.M(36.0f);
            textPaint = textPaint3;
            Matrix matrix = this.b2;
            matrix.setScale(M5, 1.0f);
            matrix.postTranslate(((Math.min(1.0f, ((float) (SystemClock.uptimeMillis() % 2200)) / 1100.0f) * ((M5 * 2.0f) + measureText)) + (M4 - M5)) - (M5 / 2.0f), 0.0f);
            this.X1.setLocalMatrix(matrix);
            postInvalidateOnAnimation();
        } else {
            textPaint = textPaint3;
            f2 = 2.0f;
        }
        Paint.FontMetrics fontMetrics = textPaint2.getFontMetrics();
        float A = xu2.A(fontMetrics.ascent, fontMetrics.descent, f2, centerY);
        if (z && this.L) {
            if (this.Y1 == null) {
                int color2 = textPaint2.getColor() | (-16777216);
                int f4 = fp2.f(0.4f, color2, gq3.e(-7359233));
                z2 = z;
                this.Y1 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{f4, fp2.f(0.28f, color2, gq3.e(-5650177)), f4}, (float[]) null, Shader.TileMode.MIRROR);
            } else {
                z2 = z;
            }
            float M6 = bm.M(200.0f);
            Matrix matrix2 = this.Z1;
            matrix2.setScale(M6, 1.0f);
            matrix2.postTranslate(((((float) (SystemClock.uptimeMillis() % 6000)) / 6000.0f) * 2.0f * M6) + M4, 0.0f);
            this.Y1.setLocalMatrix(matrix2);
            Typeface typeface = textPaint2.getTypeface();
            TextPaint textPaint4 = this.a2;
            textPaint4.setTypeface(typeface);
            textPaint4.setTextSize(textPaint2.getTextSize());
            textPaint4.setShader(this.Y1);
            textPaint4.setAlpha((int) ((1.0f - this.O1) * 0.62f * f3));
            canvas.drawText(str, M4, A, textPaint4);
            float f5 = this.O1;
            if (f5 > 0.01f && this.D1 != null) {
                textPaint2.setAlpha((int) (f5 * f3));
                canvas.drawText(this.H1, M4, A, textPaint2);
            }
        } else {
            z2 = z;
            textPaint2.setAlpha((int) m0c.z(this.O1, 0.5f, 0.5f, f3));
            String str2 = this.H1;
            if (str2 == null) {
                str2 = str;
            }
            canvas.drawText(str2, M4, A, textPaint2);
        }
        if (z2 && SystemClock.uptimeMillis() % 2200 < 1100) {
            TextPaint textPaint5 = textPaint;
            textPaint5.setShader(this.X1);
            textPaint5.setAlpha((int) ((1.0f - this.O1) * f3 * 0.55f));
            canvas.drawText(str, M4, A, textPaint5);
        }
        textPaint2.setAlpha(alpha);
        canvas.restore();
        boolean isEmpty = this.v1.isEmpty();
        Paint paint = this.w1;
        if (isEmpty) {
            this.v1.moveTo(-bm.O(3.8f), bm.O(1.9f));
            this.v1.lineTo(0.0f, -bm.O(1.9f));
            this.v1.lineTo(bm.O(3.8f), bm.O(1.9f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.O(1.75f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        paint.setColor(color);
        paint.setAlpha(i);
        canvas.save();
        canvas.translate(M3, centerY);
        canvas.drawPath(this.v1, paint);
        canvas.restore();
    }

    public final void i(float f, float f2, Canvas canvas, boolean z) {
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11 = this.O1;
        if (this.D1 != null) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        this.O1 = a(f11, f3, f2, 0.09f);
        this.H1 = this.D1;
        String str = this.G1;
        int i = this.W1;
        RectF rectF = this.i0;
        TextPaint textPaint = this.n;
        if (str != null) {
            f4 = 6.0f;
            f5 = 22.0f;
            float M = rectF.right - (((rectF.left + bm.M(2.0f)) + i) + bm.M(8.0f));
            if (!this.S && z) {
                f10 = textPaint.measureText(wi6.M0(2131745224, null)) + bm.M(8.0f) + bm.M(22.0f) + bm.M(12.0f) + bm.M(8.0f) + bm.M(16.0f);
            } else {
                f10 = 0.0f;
            }
            float f12 = M - f10;
            int M2 = bm.M(18.0f) + bm.M(12.0f);
            if (textPaint.measureText(this.D1) + bm.M(6.0f) + M2 + bm.M(8.0f) + bm.M(8.0f) + bm.M(13.0f) > f12) {
                this.H1 = this.G1;
            }
        } else {
            f4 = 6.0f;
            f5 = 22.0f;
        }
        String str2 = this.H1;
        if (str2 == null) {
            str2 = this.C1;
        }
        float measureText = textPaint.measureText(str2);
        float f13 = this.N1;
        if (f13 > 0.0f) {
            measureText = a(f13, measureText, f2, 0.11f);
        }
        this.N1 = measureText;
        float M3 = bm.M(36.0f);
        float M4 = rectF.top - bm.M(8.0f);
        float f14 = this.I1;
        float B = m0c.B(f14, 2.0f, 3.0f, f14 * f14);
        int color = textPaint.getColor();
        float M5 = rectF.left + bm.M(2.0f);
        float f15 = M4 - M3;
        RectF rectF2 = this.R1;
        rectF2.set(M5, f15, i + M5, M4);
        qm0 qm0Var = this.e2;
        yja yjaVar = this.a;
        if (qm0Var == null) {
            this.e2 = yjaVar.m(this);
        }
        canvas.save();
        float f16 = 1.0f - B;
        canvas.translate(0.0f, bm.M(f4) * f16);
        float f17 = (B * 0.1f) + 0.9f;
        float B2 = m0c.B(this.K1, 0.06f, 1.0f, f17);
        canvas.scale(B2, B2, rectF2.centerX(), rectF2.centerY());
        g(canvas, this.e2, rectF2, f);
        Drawable drawable = this.U1;
        if (drawable == null) {
            drawable = getContext().getResources().getDrawable(2131232374).mutate();
            this.U1 = drawable;
        }
        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        this.U1.setAlpha((int) (f * 255.0f));
        int M6 = bm.M(18.5f);
        float f18 = M6 / 2.0f;
        float centerX = ((int) rectF2.centerX()) - f18;
        float centerY = ((int) rectF2.centerY()) - f18;
        this.U1.setBounds(Math.round(centerX), Math.round(centerY), Math.round(centerX) + M6, Math.round(centerY) + M6);
        float O = bm.O(0.05f);
        for (int i2 = 0; i2 < 4; i2++) {
            canvas.save();
            if (i2 == 0) {
                f8 = -O;
            } else if (i2 == 1) {
                f8 = O;
            } else {
                f8 = 0.0f;
            }
            if (i2 == 2) {
                f9 = -O;
            } else if (i2 == 3) {
                f9 = O;
            } else {
                f9 = 0.0f;
            }
            canvas.translate(f8, f9);
            this.U1.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        float M7 = rectF2.right + bm.M(8.0f);
        float s = s() + M7;
        RectF rectF3 = this.Q1;
        rectF3.set(M7, f15, s, M4);
        if (this.P1) {
            s = rectF2.right;
        } else if (this.s1) {
            s = Math.max(s, this.t1.right);
        }
        float max = Math.max(0.0f, 1.0f - (this.W * 2.0f));
        if (max < 0.01f && !this.P1) {
            rectF3.setEmpty();
        }
        if (this.s1 && !this.P1) {
            f6 = 0.01f;
            float w = xr1.w(this.W, 0.5f, 1.0f, 0.0f);
            if (w > 0.0f) {
                canvas.save();
                canvas.clipPath(this.u1);
                h(canvas, rectF3, m0c.B(w, 2.0f, 3.0f, f * w * w));
                canvas.restore();
            }
        } else {
            f6 = 0.01f;
            if (!this.P1 && max >= 0.01f) {
                float f19 = max * f;
                if (this.d2 == null) {
                    this.d2 = yjaVar.m(this);
                }
                canvas.save();
                canvas.translate(0.0f, bm.M(f4) * f16);
                float B3 = m0c.B(this.J1, 0.04f, 1.0f, f17);
                canvas.scale(B3, B3, rectF3.left + bm.M(18.0f), rectF3.bottom);
                if (!this.o1) {
                    g(canvas, this.d2, rectF3, f19);
                    h(canvas, rectF3, f19);
                }
                canvas.restore();
            }
        }
        float f20 = this.M1;
        if (z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        float a = a(f20, f7, f2, 0.06f);
        this.M1 = a;
        int i3 = (a > f6 ? 1 : (a == f6 ? 0 : -1));
        RectF rectF4 = this.S1;
        if (i3 > 0 && !this.L3) {
            String M0 = wi6.M0(2131745224, null);
            float M8 = s + bm.M(8.0f);
            if (this.W > 0.0f) {
                RectF rectF5 = this.j0;
                if (!rectF5.isEmpty()) {
                    this.h2 = ((bm.M(36.0f) + bm.M(f4)) * this.y2) + rectF5.right + bm.M(8.0f);
                    this.i2 = rectF5.bottom;
                } else if (!this.z1 || Float.isNaN(this.h2)) {
                    this.h2 = rectF2.right + bm.M(8.0f);
                    this.i2 = M4;
                }
                float f21 = this.W;
                float B4 = m0c.B(f21, 2.0f, 3.0f, f21 * f21);
                M8 = ho4.z(this.h2, M8, B4, M8);
                M4 = ho4.z(this.i2, M4, B4, M4);
            } else {
                this.h2 = Float.NaN;
            }
            rectF4.set(M8, M4 - M3, D() + M8, M4);
            if (this.f2 == null) {
                this.f2 = yjaVar.m(this);
            }
            float f22 = this.M1;
            float B5 = m0c.B(f22, 2.0f, 3.0f, f22 * f22);
            float f23 = f22 * f;
            canvas.save();
            float B6 = m0c.B(this.L1, 0.04f, 1.0f, (B5 * 0.4f) + 0.6f);
            canvas.scale(B6, B6, rectF4.left, rectF4.centerY());
            g(canvas, this.f2, rectF4, f23);
            Drawable drawable2 = this.V1;
            if (drawable2 == null) {
                drawable2 = getContext().getResources().getDrawable(2131232839).mutate();
                this.V1 = drawable2;
            }
            drawable2.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            int i4 = (int) (f23 * 255.0f);
            this.V1.setAlpha(i4);
            int M9 = (int) (rectF4.left + bm.M(12.0f));
            int centerY2 = (int) (rectF4.centerY() - bm.M(11.0f));
            this.V1.setBounds(M9, centerY2, bm.M(f5) + M9, bm.M(f5) + centerY2);
            this.V1.draw(canvas);
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha(i4);
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            canvas.drawText(M0, rectF4.left + bm.M(12.0f) + bm.M(f5) + bm.M(8.0f), xu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, rectF4.centerY()), textPaint);
            textPaint.setAlpha(alpha);
            canvas.restore();
        } else if (!this.L3) {
            rectF4.setEmpty();
        }
    }

    public final void j(Canvas canvas, float f) {
        int i;
        float f2;
        float f3;
        int i2;
        int i3;
        int i4;
        float M;
        float f4 = this.W;
        float M2 = bm.M(36.0f);
        if (this.u2) {
            i = 2131744805;
        } else {
            i = 2131744806;
        }
        String M0 = wi6.M0(i, null);
        float m = m();
        RectF rectF = this.i0;
        float M3 = rectF.left + bm.M(2.0f);
        float M4 = rectF.top - bm.M(8.0f);
        yja yjaVar = this.a;
        boolean J = yjaVar.J();
        int i5 = this.W1;
        if (J) {
            float M5 = i5 + M3 + bm.M(8.0f);
            float m2 = m();
            f2 = 2.0f;
            if (this.v2 && !this.u2) {
                i4 = bm.M(36.0f) + bm.M(6.0f);
            } else {
                i4 = 0;
            }
            if (D() + m2 + i4 + bm.M(8.0f) + M5 <= rectF.right - bm.M(56.0f)) {
                M3 = M5;
                M = 0.0f;
            } else {
                M = bm.M(8.0f) + M2;
            }
            if (Float.isNaN(this.A1)) {
                this.A1 = M3;
                this.B1 = M;
            } else if (this.S) {
                this.A1 = a(this.A1, M3, 0.016f, 0.07f);
                this.B1 = a(this.B1, M, 0.016f, 0.07f);
                if (Math.abs(this.A1 - M3) > 0.5f || Math.abs(this.B1 - M) > 0.5f) {
                    postInvalidateOnAnimation();
                }
            }
            if (this.W < 0.01f) {
                this.A1 = Float.NaN;
            }
            if (!Float.isNaN(this.A1)) {
                M3 = this.A1;
            }
            if (!Float.isNaN(this.A1)) {
                M = this.B1;
            }
            M4 -= M;
        } else {
            f2 = 2.0f;
        }
        RectF rectF2 = this.j0;
        rectF2.set(M3, M4 - M2, M3 + m, M4);
        if (yjaVar.J() && !this.P1 && !this.o1) {
            f3 = 0.04f;
            if (Math.abs(rectF2.left - (((rectF.left + bm.M(f2)) + i5) + bm.M(8.0f))) < 1.0f && Math.abs(M4 - (rectF.top - bm.M(8.0f))) < 1.0f) {
                this.s1 = true;
                float B = m0c.B(f4, f2, 3.0f, f4 * f4);
                float f5 = rectF2.left;
                float f6 = rectF2.top;
                float s = ((m - s()) * B) + s() + f5;
                float f7 = rectF2.bottom;
                RectF rectF3 = this.t1;
                rectF3.set(f5, f6, s, f7);
                float f8 = 1.0f - (this.c0 * 0.04f);
                canvas.save();
                canvas.scale(f8, f8, rectF2.left + bm.M(18.0f), rectF2.bottom);
                qm0 qm0Var = this.I;
                if (qm0Var == null) {
                    qm0Var = yjaVar.m(this);
                    this.I = qm0Var;
                }
                g(canvas, qm0Var, rectF3, f);
                float max = Math.max(0.0f, Math.min(1.0f, (f4 - 0.35f) / 0.55f));
                if (max > 0.0f) {
                    canvas.save();
                    this.u1.rewind();
                    this.u1.addRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.u1);
                    e(canvas, M0, m0c.B(max, 2.0f, 3.0f, f * max * max));
                    canvas.restore();
                }
                canvas.restore();
                return;
            }
        } else {
            f3 = 0.04f;
        }
        float f9 = 1.0f - f4;
        float min = 1.0f - Math.min(1.0f, f4 / 0.55f);
        float sin = ((((float) Math.sin(Math.min(1.0f, f4 / 0.8f) * 3.141592653589793d)) * 0.07f * f9) + ((1.0f - (min * min)) * 0.38f) + 0.62f) * M2;
        float f10 = M2 * 0.62f;
        float max2 = Math.max(sin, ((rectF2.width() - f10) * (1.0f - ((float) Math.pow(f9, 3.0d)))) + f10);
        float min2 = Math.min(1.0f, f4 * 3.0f) * f;
        float max3 = Math.max(0.0f, Math.min(1.0f, (f4 - 0.62f) / 0.38f)) * f;
        boolean z = this.S;
        RectF rectF4 = this.l0;
        if (!z) {
            float width = rectF2.width();
            float B2 = m0c.B(f4, 2.0f, 3.0f, f4 * f4);
            float f11 = f * B2;
            float f12 = (B2 * 0.1f) + 0.9f;
            float centerX = rectF2.centerX();
            float centerY = rectF2.centerY();
            float f13 = (width * f12) / 2.0f;
            float f14 = (M2 * f12) / 2.0f;
            rectF4.set(centerX - f13, centerY - f14, centerX + f13, centerY + f14);
            min2 = f11;
            max3 = min2;
        } else {
            float f15 = rectF2.left;
            float f16 = rectF2.bottom;
            rectF4.set(f15, f16 - sin, max2 + f15, f16);
        }
        float f17 = 1.0f - (this.c0 * f3);
        canvas.save();
        canvas.scale(f17, f17, rectF2.left + bm.M(18.0f), rectF2.bottom);
        float height = rectF4.height() / 2.0f;
        if (this.I != null) {
            if (Math.abs(this.K - height) > 0.5f) {
                this.K = height;
                this.I.s(height);
            }
            this.I.setBounds((int) rectF4.left, (int) rectF4.top, (int) rectF4.right, (int) rectF4.bottom);
            this.I.setAlpha((int) (min2 * 255.0f));
            this.I.draw(canvas);
        } else {
            if (this.L) {
                i2 = 217;
            } else {
                i2 = 235;
            }
            Paint paint = this.r;
            paint.setAlpha((int) (i2 * min2));
            canvas.drawRoundRect(rectF4, height, height, paint);
            if (this.L) {
                i3 = 38;
            } else {
                i3 = 20;
            }
            Paint paint2 = this.s;
            paint2.setAlpha((int) (i3 * min2));
            canvas.drawRoundRect(rectF4, height, height, paint2);
        }
        if (max3 > 0.0f) {
            e(canvas, M0, max3);
        }
        canvas.restore();
    }

    public final void k(Canvas canvas, float f) {
        float f2;
        int i;
        int color;
        float f3 = this.y2;
        if (this.v2 && !this.u2) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float a = a(f3, f2, 0.016f, 0.06f);
        this.y2 = a;
        int i2 = (a > 0.01f ? 1 : (a == 0.01f ? 0 : -1));
        RectF rectF = this.A2;
        if (i2 < 0) {
            rectF.setEmpty();
            return;
        }
        Drawable drawable = this.B2;
        yja yjaVar = this.a;
        if (drawable == null) {
            this.B2 = getContext().getResources().getDrawable(2131231006).mutate();
            qm0 m = yjaVar.m(this);
            this.C2 = m;
            if (m != null) {
                m.s(bm.M(18.0f));
            }
        }
        float M = bm.M(36.0f);
        RectF rectF2 = this.j0;
        rectF.set(rectF2.right + bm.M(6.0f), rectF2.top, rectF2.right + bm.M(6.0f) + M, rectF2.top + M);
        float g = xu2.g(this.W, 0.62f, 0.38f, 1.0f, 0.0f);
        float f4 = this.y2;
        float f5 = f * f4 * g;
        if (f5 >= 0.01f) {
            float y = (1.0f - (this.z2 * 0.06f)) * o40.y(f4, 0.3f, g, 0.7f);
            canvas.save();
            canvas.scale(y, y, rectF.centerX(), rectF.centerY());
            qm0 qm0Var = this.C2;
            if (qm0Var != null) {
                qm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.C2.setAlpha((int) (255.0f * f5));
                this.C2.draw(canvas);
            } else {
                if (this.L) {
                    i = 217;
                } else {
                    i = 235;
                }
                Paint paint = this.r;
                paint.setAlpha((int) (i * f5));
                float f6 = M / 2.0f;
                canvas.drawRoundRect(rectF, f6, f6, paint);
            }
            ((q1d) yjaVar.e).b.getClass();
            this.B2.setColorFilter(new PorterDuffColorFilter((-16777216) | this.n.getColor(), PorterDuff.Mode.SRC_IN));
            float M2 = bm.M(24.0f) / 2.0f;
            this.B2.setBounds((int) (rectF.centerX() - M2), (int) (rectF.centerY() - M2), (int) (rectF.centerX() + M2), (int) (rectF.centerY() + M2));
            this.B2.setAlpha((int) (Color.alpha(color) * f5));
            this.B2.draw(canvas);
            canvas.restore();
            float f7 = this.y2;
            if (f7 > 0.01f && f7 < 0.99f) {
                postInvalidateOnAnimation();
            }
        }
    }

    public final void l(Canvas canvas, float f, float f2, float f3, float f4, long j) {
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.r2;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(bm.O(2.0f));
        paint.setColor(-1);
        paint.setAlpha((int) (f3 * 255.0f));
        float z = m0c.z(f4, 0.3f, 0.7f, bm.O(8.5f));
        RectF rectF = this.t2;
        rectF.set(f - z, f2 - z, f + z, f2 + z);
        long j2 = j - this.k2;
        float f5 = (((float) (j2 % 1400)) / 1400.0f) * 2.0f;
        float min = Math.min(1.0f, f5);
        float B = m0c.B(min, 2.0f, 3.0f, min * min);
        float max = Math.max(0.0f, f5 - 1.0f);
        float f6 = ((float) ((j2 / 1400) % 18)) * 220.0f;
        float B2 = (m0c.B(max, 2.0f, 3.0f, max * max) * 220.0f) + f6;
        canvas.drawArc(rectF, ((((((float) (j2 % 6000)) / 6000.0f) * 360.0f) * 5.0f) + B2) % 360.0f, (((B * 220.0f) + f6) + 30.0f) - B2, false, paint);
    }

    public final float m() {
        int i;
        boolean z = this.u2;
        float M = bm.M(6.0f) + bm.M(24.0f) + bm.M(12.0f);
        if (z) {
            i = 2131744805;
        } else {
            i = 2131744806;
        }
        return this.n.measureText(wi6.M0(i, null)) + M + bm.M(12.0f) + bm.M(1.0f) + bm.M(8.0f) + bm.M(14.0f) + bm.M(10.0f);
    }

    public final boolean n() {
        long uptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList = this.f1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (uptimeMillis - ((f1d) obj).c < 1520) {
                return true;
            }
        }
        return false;
    }

    public final void o(g1d g1dVar, ArrayList arrayList, int i) {
        if (arrayList != null && i < arrayList.size()) {
            float[] fArr = (float[]) arrayList.get(i);
            if (!Float.isNaN(fArr[0])) {
                float f = fArr[1] - this.j3;
                float f2 = g1dVar.e;
                float f3 = f - f2;
                g1dVar.d = fArr[0] - this.i3;
                g1dVar.e = f2 + f3;
                g1dVar.f += f3;
                g1dVar.g += f3;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        L();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r74) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1d.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float M;
        int childCount;
        String str;
        byte b;
        int i;
        Object obj;
        int actionMasked = motionEvent.getActionMasked();
        d1d d1dVar = this.J3;
        int i2 = 3;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        removeCallbacks(d1dVar);
                        this.e0 = -1;
                        this.K0 = false;
                        invalidate();
                        return true;
                    }
                } else {
                    int i3 = this.e0;
                    if ((i3 == 2 || i3 == 3 || this.K0) && this.J0 > 0.0f) {
                        float y = motionEvent.getY() - this.H0;
                        if (!this.K0 && Math.abs(y) > this.L0) {
                            this.K0 = true;
                            this.H0 = motionEvent.getY();
                            this.I0 = this.r0;
                            this.e0 = -1;
                        }
                        if (this.K0) {
                            this.G0 = Math.max(0.0f, Math.min(this.J0, this.I0 - (motionEvent.getY() - this.H0)));
                            invalidate();
                            return true;
                        }
                    }
                    int i4 = this.e0;
                    if (i4 >= 0 && i4 != 3 && p(motionEvent.getX(), motionEvent.getY()) != this.e0) {
                        removeCallbacks(d1dVar);
                        this.e0 = -1;
                        invalidate();
                        return true;
                    }
                }
            } else {
                removeCallbacks(d1dVar);
                int i5 = this.e0;
                if (i5 == 3) {
                    i5 = 2;
                }
                this.e0 = -1;
                if (this.K0) {
                    this.K0 = false;
                    invalidate();
                    return true;
                }
                invalidate();
                if (i5 >= 0 && p(motionEvent.getX(), motionEvent.getY()) == i5) {
                    performHapticFeedback(3);
                    yja yjaVar = this.a;
                    if (i5 == 0) {
                        yjaVar.getClass();
                        pk7.e1().edit().putBoolean("voice_field_save_text", !pk7.e1().getBoolean("voice_field_save_text", true)).apply();
                        h1d h1dVar = ((q1d) yjaVar.e).O;
                        if (h1dVar != null) {
                            h1dVar.invalidate();
                            return true;
                        }
                    } else if (i5 == 1) {
                        q1d q1dVar = (q1d) yjaVar.e;
                        c cVar = q1dVar.b;
                        zv1 zv1Var = cVar.a.E3;
                        if (zv1Var != null && zv1Var.z()) {
                            return true;
                        }
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i6 = ChatActivityEnterView.V7;
                        ArrayList N = chatActivityEnterView.D0().N();
                        if (N.isEmpty()) {
                            obj = wo3.c;
                        } else {
                            obj = N.get(0);
                        }
                        q1dVar.n(obj);
                        return true;
                    } else if (i5 == 4) {
                        q1d q1dVar2 = (q1d) yjaVar.e;
                        if (q1dVar2.O != null && !q1dVar2.n.trim().isEmpty()) {
                            c cVar2 = q1dVar2.b;
                            h1d h1dVar2 = q1dVar2.O;
                            wxc wxcVar = new wxc(yjaVar, (byte) 2);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            oya oyaVar = chatActivityEnterView2.b2;
                            RectF rectF = new RectF();
                            rectF.set(h1dVar2.j0);
                            if (!rectF.isEmpty() && oyaVar != null) {
                                FrameLayout frameLayout = new FrameLayout(chatActivityEnterView2.getContext());
                                oyaVar.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                                ez1 ez1Var = new ez1(chatActivityEnterView2.getContext(), h1dVar2, (byte) 1);
                                frameLayout.addView(ez1Var, new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height(), 51));
                                frameLayout.post(new gg7(cVar2, h1dVar2, frameLayout, ez1Var, rectF, wxcVar, (byte) 8));
                                return true;
                            }
                        }
                    } else if (i5 == 5) {
                        q1d q1dVar3 = (q1d) yjaVar.e;
                        if (q1dVar3.l0 != null && !q1dVar3.n0) {
                            zf4.b("VoiceLive: field: back to the text before the style");
                            if (q1dVar3.m0) {
                                q1dVar3.j0 = q1dVar3.l0;
                                q1dVar3.k0 = q1dVar3.b().size();
                            } else {
                                q1dVar3.j0 = null;
                            }
                            q1dVar3.l0 = null;
                            h1d h1dVar3 = q1dVar3.O;
                            if (h1dVar3 != null) {
                                h1dVar3.setRevertShown(false);
                                q1dVar3.O.setRebuildNext(true);
                            }
                            q1dVar3.r();
                            h1d h1dVar4 = q1dVar3.O;
                            if (h1dVar4 != null) {
                                h1dVar4.setRebuildNext(false);
                                return true;
                            }
                        }
                    } else if (i5 == 6) {
                        q1d q1dVar4 = (q1d) yjaVar.e;
                        if (q1dVar4.O != null && ((b = q1dVar4.c) == 2 || b == 4)) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(wi6.M0(2131744817, null));
                            boolean M2 = DictationAsr.M();
                            if (M2) {
                                i = 0;
                            } else {
                                i = -1;
                            }
                            int i7 = i;
                            for (int i8 = 0; i8 < c0.length; i8++) {
                                arrayList.add(cq3.t(c0[i8]));
                                if (!M2 && i7 < 0 && DictationAsr.Q(c0[i8])) {
                                    i7 = i8 + 1;
                                }
                            }
                            k1d k1dVar = new k1d(q1dVar4, c0, (byte) 0);
                            c cVar3 = q1dVar4.b;
                            h1d h1dVar5 = q1dVar4.O;
                            ArrayList z = q1d.z(c0, M2, k1dVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            oya oyaVar2 = chatActivityEnterView3.b2;
                            RectF rectF2 = new RectF();
                            rectF2.set(h1dVar5.Q1);
                            if (!rectF2.isEmpty() && oyaVar2 != null) {
                                FrameLayout frameLayout2 = new FrameLayout(chatActivityEnterView3.getContext());
                                oyaVar2.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
                                ez1 ez1Var2 = new ez1(chatActivityEnterView3.getContext(), h1dVar5, (byte) 0);
                                frameLayout2.addView(ez1Var2, new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height(), 51));
                                frameLayout2.post(new zy1(cVar3, h1dVar5, frameLayout2, ez1Var2, rectF2, arrayList, z, i7, k1dVar));
                                return true;
                            }
                        }
                    } else if (i5 == 7) {
                        q1d q1dVar5 = (q1d) yjaVar.e;
                        c cVar4 = q1dVar5.b;
                        byte b2 = q1dVar5.c;
                        if (b2 == 4) {
                            q1dVar5.v();
                            zv1 zv1Var2 = cVar4.a.E3;
                            if (zv1Var2 != null) {
                                zv1Var2.presentFragment(new m0b());
                                return true;
                            }
                        } else if (b2 == 2) {
                            cVar4.e();
                            bm.h3(new i1d(q1dVar5, (byte) 3), 300L);
                            return true;
                        }
                    } else if (i5 == 8) {
                        q1d q1dVar6 = (q1d) yjaVar.e;
                        String trim = q1dVar6.n.trim();
                        if (!trim.isEmpty()) {
                            zf4.b("VoiceLive: field: send " + trim.length() + " chars as text");
                            q1dVar6.l("field send", true);
                            ChatActivityEnterView chatActivityEnterView4 = q1dVar6.b.a;
                            int i9 = ChatActivityEnterView.V7;
                            chatActivityEnterView4.L2(trim, new ow1(chatActivityEnterView4, (byte) 21));
                            return true;
                        }
                    } else {
                        q1d q1dVar7 = (q1d) yjaVar.e;
                        c cVar5 = q1dVar7.b;
                        if (q1dVar7.O != null && q1dVar7.c != 0) {
                            ChatActivityEnterView chatActivityEnterView5 = cVar5.a;
                            ChatActivityEnterView chatActivityEnterView6 = cVar5.a;
                            oya oyaVar3 = chatActivityEnterView5.b2;
                            if (oyaVar3 != null) {
                                n7 n7Var = q1dVar7.b0;
                                if (n7Var != null) {
                                    n7Var.requestFocus();
                                    bm.I3(q1dVar7.b0);
                                    return true;
                                }
                                k0c k0cVar = chatActivityEnterView5.K4;
                                n7 n7Var2 = new n7((byte) 10, q1dVar7.a, q1dVar7);
                                n7Var2.setBackground(null);
                                n7Var2.setPadding(0, 0, 0, 0);
                                n7Var2.setIncludeFontPadding(false);
                                ty1 ty1Var = chatActivityEnterView6.F0;
                                if (ty1Var != null) {
                                    M = ty1Var.getTextSize();
                                } else {
                                    M = bm.M(18.0f);
                                }
                                n7Var2.setTextSize(0, M);
                                n7Var2.setTextColor(p0c.u0(p0c.Fe, k0cVar));
                                int i10 = p0c.He;
                                int i11 = ChatActivityEnterView.V7;
                                n7Var2.setCursorColor(chatActivityEnterView6.J0(i10) | (-16777216));
                                r1c.C(n7Var2, p0c.fg, k0cVar);
                                r1c.l(n7Var2, 36, p0c.gg, k0cVar);
                                n7Var2.setCursorSize(bm.M(20.0f));
                                n7Var2.setCursorWidth(2.0f);
                                n7Var2.setGravity(51);
                                n7Var2.setVerticalFadingEdgeEnabled(true);
                                n7Var2.setFadingEdgeLength(bm.M(18.0f));
                                n7Var2.setInputType(147457);
                                n7Var2.setImeOptions(268435456);
                                n7Var2.setText(q1dVar7.n);
                                n7Var2.setSelection(n7Var2.length());
                                int size = q1dVar7.b().size();
                                q1dVar7.g0 = size;
                                q1dVar7.c0 = size;
                                q1dVar7.d0 = n7Var2.length();
                                q1dVar7.f0 = "";
                                n7Var2.addTextChangedListener(new fn6(q1dVar7, (byte) 26));
                                if (q1dVar7.O.getParent() == oyaVar3) {
                                    childCount = oyaVar3.indexOfChild(q1dVar7.O) + 1;
                                } else {
                                    childCount = oyaVar3.getChildCount();
                                }
                                oyaVar3.addView(n7Var2, childCount, new FrameLayout.LayoutParams(1, 1, 51));
                                q1dVar7.b0 = n7Var2;
                                n7Var2.requestFocus();
                                bm.h3(new dtc(q1dVar7, n7Var2, (byte) 19), 50L);
                                StringBuilder sb = new StringBuilder("VoiceLive: field: editing in place (");
                                sb.append(q1dVar7.n.length());
                                sb.append(" chars, recording ");
                                if (q1dVar7.c == 2) {
                                    str = "on";
                                } else {
                                    str = "paused";
                                }
                                sb.append(str);
                                sb.append(")");
                                zf4.b(sb.toString());
                                q1dVar7.O.invalidate();
                            }
                        }
                    }
                }
            }
            return true;
        }
        this.K0 = false;
        int p = p(motionEvent.getX(), motionEvent.getY());
        this.e0 = p;
        if (p >= 0) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            this.H0 = motionEvent.getY();
            this.I0 = this.r0;
            int i12 = this.e0;
            if (i12 == 2 && !this.S) {
                this.e0 = 3;
            } else {
                i2 = i12;
            }
            if (i2 == 8 && this.S) {
                postDelayed(d1dVar, ViewConfiguration.getLongPressTimeout());
            }
            invalidate();
            return true;
        }
        return false;
    }

    public final int p(float f, float f2) {
        if (this.Q && this.V >= 0.6f && this.I3 <= 0.3f) {
            float M = bm.M(6.0f);
            if (this.I1 > 0.7f) {
                RectF rectF = this.R1;
                if (!rectF.isEmpty() && f >= rectF.left - M && f < rectF.right + bm.M(4.0f) && f2 >= rectF.top - M && f2 <= rectF.bottom + M) {
                    return 7;
                }
                if (!this.S) {
                    RectF rectF2 = this.Q1;
                    if (!rectF2.isEmpty() && !this.P1 && f >= rectF2.left - bm.M(4.0f) && f < rectF2.right + bm.M(4.0f) && f2 >= rectF2.top - M && f2 <= rectF2.bottom + M) {
                        return 6;
                    }
                }
                if (this.M1 > 0.7f && !this.u2 && !this.L3) {
                    RectF rectF3 = this.S1;
                    if (!rectF3.isEmpty() && f >= rectF3.left - bm.M(4.0f) && f <= rectF3.right + M && f2 >= rectF3.top - M && f2 <= rectF3.bottom + M) {
                        return 8;
                    }
                }
            }
            if (this.W > 0.7f && this.T0 > 0.7f && !this.u2) {
                RectF rectF4 = this.k0;
                if (!rectF4.isEmpty() && f >= rectF4.left - M && f <= rectF4.right + M && f2 >= rectF4.top - M && f2 <= rectF4.bottom + M) {
                    return 0;
                }
            }
            RectF rectF5 = this.A2;
            if (!rectF5.isEmpty() && this.y2 > 0.7f && f >= rectF5.left - M && f <= rectF5.right + M && f2 >= rectF5.top - M && f2 <= rectF5.bottom + M) {
                return 5;
            }
            boolean z = this.u2;
            RectF rectF6 = this.j0;
            if (!z || rectF6.isEmpty() || !rectF6.contains(f, f2)) {
                if (this.W > 0.7f && !rectF6.isEmpty() && f >= rectF6.left - M && f <= rectF6.right + M && f2 >= rectF6.top - M && f2 <= rectF6.bottom + M) {
                    if (f >= this.y1) {
                        return 4;
                    }
                    return 1;
                } else if (this.i0.contains(f, f2)) {
                    return 2;
                } else {
                    return -1;
                }
            }
            return -1;
        }
        return -1;
    }

    public final boolean q(g1d g1dVar) {
        g1d g1dVar2;
        ArrayList arrayList = this.P2;
        int indexOf = arrayList.indexOf(g1dVar) + 1;
        if (indexOf < arrayList.size()) {
            g1dVar2 = (g1d) arrayList.get(indexOf);
        } else {
            g1dVar2 = null;
        }
        if (g1dVar2 == null || !g1dVar2.b || Math.abs(g1dVar2.f - g1dVar.f) >= 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean r(g1d g1dVar) {
        g1d g1dVar2;
        ArrayList arrayList = this.P2;
        int indexOf = arrayList.indexOf(g1dVar);
        if (indexOf > 0) {
            g1dVar2 = (g1d) arrayList.get(indexOf - 1);
        } else {
            g1dVar2 = null;
        }
        if (g1dVar2 == null || !g1dVar2.b || Math.abs(g1dVar2.f - g1dVar.f) >= 1.0f) {
            return true;
        }
        return false;
    }

    public final float s() {
        float f = this.N1;
        if (f <= 0.0f) {
            String str = this.H1;
            if (str == null) {
                str = this.C1;
            }
            f = this.n.measureText(str);
        }
        return bm.M(6.0f) + bm.M(18.0f) + bm.M(12.0f) + f + bm.M(8.0f) + bm.M(8.0f) + bm.M(13.0f);
    }

    public void setBusy(boolean z) {
        if (this.u2 == z) {
            return;
        }
        this.u2 = z;
        if (z) {
            this.w2 = SystemClock.uptimeMillis();
        }
        invalidate();
    }

    public void setDetected(String[] strArr) {
        this.g2 = strArr;
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        String charSequence2;
        int i;
        String str = null;
        if (charSequence == null) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence.toString();
        }
        this.D1 = charSequence2;
        if (charSequence2 != null && charSequence2.endsWith(")")) {
            i = this.D1.lastIndexOf(" (");
        } else {
            i = -1;
        }
        if (i > 0) {
            str = this.D1.substring(0, i);
        }
        this.G1 = str;
        this.H1 = this.D1;
        invalidate();
    }

    public void setLanguageMenuUp(boolean z) {
        if (this.o1 == z) {
            return;
        }
        this.o1 = z;
        invalidate();
    }

    public void setLanguagePillAlpha(float f) {
        if (this.m1 == f) {
            return;
        }
        this.m1 = f;
        invalidate();
    }

    public void setLanguagePillHidden(boolean z) {
        this.P1 = z;
        invalidate();
    }

    public void setLevel(float f) {
        this.T = Math.max(0.0f, Math.min(1.0f, f));
    }

    public void setListening(boolean z) {
        this.R = z;
        invalidate();
    }

    public void setPaused(boolean z) {
        if (this.S != z) {
            this.C0 = SystemClock.uptimeMillis();
        }
        this.S = z;
        invalidate();
    }

    public void setPillAlpha(float f) {
        if (this.n1 == f) {
            return;
        }
        this.n1 = f;
        invalidate();
    }

    public void setPillHidden(boolean z) {
        this.z1 = z;
        invalidate();
    }

    public void setPlaceholder(String str) {
        if (Objects.equals(str, this.E1)) {
            return;
        }
        this.E1 = str;
        if (str == null) {
            str = wi6.M0(2131744794, null);
        }
        oy oyVar = this.F1;
        if (oyVar == null) {
            oy oyVar2 = new oy(this, this.e.getTextSize());
            this.F1 = oyVar2;
            oyVar2.i(str, false);
        } else {
            oyVar.i(str, true);
        }
        invalidate();
    }

    public void setRebuildNext(boolean z) {
        this.W2 = z;
    }

    public void setRevertShown(boolean z) {
        this.v2 = z;
        invalidate();
    }

    public final void u(boolean r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1d.u(boolean, float):void");
    }

    public final void v(android.text.StaticLayout r14, android.text.StaticLayout r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1d.v(android.text.StaticLayout, android.text.StaticLayout):void");
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.G && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w(Canvas canvas, long j, float f, float f2, float f3, float f4, float f5) {
        float f6;
        e7b e7bVar;
        float f7 = ((float) (j - this.Z2)) / 1000.0f;
        float x = x(f7);
        float x2 = x(f7 - 0.06f);
        float M = bm.M(22.0f);
        float f8 = -bm.M(8.0f);
        float M2 = bm.M(8.0f) + this.P0.getWidth();
        float f9 = -bm.M(40.0f);
        float M3 = bm.M(40.0f) + this.P0.getHeight();
        canvas.save();
        canvas.translate(f, f2);
        int saveLayer = canvas.saveLayer(f8, f9, M2, M3, null);
        int i = (int) (255.0f * f3);
        this.d.setAlpha(i);
        this.P0.draw(canvas);
        y(this.D3, x2 - bm.M(48.0f), x2);
        LinearGradient linearGradient = this.D3;
        Paint paint = this.A3;
        paint.setShader(linearGradient);
        canvas.drawRect(f8, f9, M2, M3, paint);
        y(this.C3, x2 - M, x2);
        LinearGradient linearGradient2 = this.C3;
        Paint paint2 = this.z3;
        paint2.setShader(linearGradient2);
        canvas.drawRect(f8, f9, M2, M3, paint2);
        canvas.restoreToCount(saveLayer);
        canvas.restore();
        if (this.m3 != null && x - M < this.d3) {
            canvas.save();
            canvas.translate(this.e3, this.f3);
            float max = Math.max(M2, this.m3.getWidth());
            f6 = 2.0f;
            int saveLayer2 = canvas.saveLayer(f8, this.g3 - bm.M(2.0f), max, this.g3 + this.h3 + bm.M(2.0f), null);
            Paint paint3 = this.y3;
            paint3.setAlpha(i);
            canvas.drawBitmap(this.m3, -this.t3, -this.u3, paint3);
            y(this.B3, x, M + x);
            paint2.setShader(this.B3);
            canvas.drawRect(f8, f9, max, Math.max(M3, bm.M(40.0f) + this.m3.getHeight()), paint2);
            canvas.restoreToCount(saveLayer2);
            canvas.restore();
        } else {
            f6 = 2.0f;
        }
        float f10 = bm.p;
        long j2 = this.a3;
        float max2 = Math.max(0.05f, ((float) Math.min(j2, j2 - (j - this.Z2))) / 1000.0f);
        while (true) {
            int i2 = this.r3;
            int i3 = this.p3;
            e7bVar = this.V2;
            if (i2 >= i3) {
                break;
            }
            float[] fArr = this.n3;
            int i4 = i2 * 3;
            if (fArr[i4 + 2] > x) {
                break;
            }
            e7bVar.h(this.e3 + fArr[i4], this.f3 + fArr[i4 + 1], ((e7bVar.d() * 34.0f) + 10.0f) * f10, (-((e7bVar.d() * 20.0f) + 6.0f)) * f10, Math.min(max2, (e7bVar.d() * 0.3f) + 0.26f), 0.0f);
            this.r3++;
        }
        float f11 = f4 - f2;
        while (true) {
            int i5 = this.s3;
            if (i5 >= this.q3) {
                break;
            }
            float[] fArr2 = this.o3;
            int i6 = i5 * 3;
            if (fArr2[i6 + 2] > x) {
                break;
            }
            this.s3 = i5 + 1;
            float f12 = fArr2[i6 + 1];
            if (f12 >= f11 - bm.M(f6) && f12 <= f11 + f5 + bm.M(f6)) {
                float f13 = f + this.o3[i6];
                float f14 = f2 + f12;
                e7bVar.i((((e7bVar.d() * 16.0f) + 6.0f) * f10) + f13, ((e7bVar.d() - 0.5f) * 14.0f * f10) + f14, f13, f14, Math.min(max2, (e7bVar.d() * 0.08f) + 0.099999994f));
            }
        }
        if (f7 * 1000.0f >= ((float) this.a3)) {
            this.X2 = false;
            Bitmap bitmap = this.m3;
            if (bitmap != null) {
                bitmap.recycle();
                this.m3 = null;
            }
        }
    }

    public final float x(float f) {
        float interpolation = Y3.getInterpolation(Math.max(0.0f, Math.min(1.0f, (f * 1000.0f) / (((float) this.a3) - 60.0f))));
        float f2 = this.c3;
        return ho4.z(this.d3, f2, interpolation, f2);
    }

    public final void y(LinearGradient linearGradient, float f, float f2) {
        float f3 = f / 1.3453624f;
        Matrix matrix = this.E3;
        matrix.reset();
        matrix.setScale(Math.max(0.01f, (f2 / 1.3453624f) - f3), 1.0f);
        matrix.postRotate(41.987213f);
        matrix.postTranslate(0.7432941f * f3, f3 * 0.6689647f);
        linearGradient.setLocalMatrix(matrix);
    }

    public final int z(int i, Bitmap bitmap, boolean z) {
        float f;
        float[] fArr;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int max = Math.max(1, Math.round(bm.p * 0.8f));
        int i2 = 0;
        for (int i3 = 0; i3 < height; i3 += max) {
            if (z) {
                float f2 = i3;
                float f3 = this.g3;
                float f4 = max;
                if (f2 >= f3 - f4) {
                    if (f2 > f3 + this.h3 + f4) {
                    }
                }
            }
            for (int i4 = 0; i4 < width; i4 += max) {
                if ((iArr[(i3 * width) + i4] >>> 24) > 90) {
                    i2++;
                }
            }
        }
        if (i2 > i) {
            f = i / i2;
        } else {
            f = 1.0f;
        }
        int min = Math.min(i2, i + 32) * 3;
        if (z) {
            fArr = this.n3;
        } else {
            fArr = this.o3;
        }
        if (fArr.length < min) {
            fArr = new float[min];
        }
        int i5 = 0;
        for (int i6 = 0; i6 < height; i6 += max) {
            if (z) {
                float f5 = i6;
                float f6 = this.g3;
                float f7 = max;
                if (f5 >= f6 - f7) {
                    if (f5 > f6 + this.h3 + f7) {
                    }
                }
            }
            for (int i7 = 0; i7 < width; i7 += max) {
                if ((iArr[(i6 * width) + i7] >>> 24) > 90) {
                    e7b e7bVar = this.V2;
                    if (e7bVar.d() <= f) {
                        int i8 = i5 + 1;
                        if (i8 * 3 <= fArr.length) {
                            float f8 = max;
                            float d = ((e7bVar.d() - 0.5f) * f8) + i7;
                            float d2 = ((e7bVar.d() - 0.5f) * f8) + i6;
                            int i9 = i5 * 3;
                            fArr[i9] = d;
                            fArr[i9 + 1] = d2;
                            fArr[i9 + 2] = (d2 * 0.9f) + d;
                            i5 = i8;
                        }
                    }
                }
            }
        }
        Integer[] numArr = new Integer[i5];
        for (int i10 = 0; i10 < i5; i10++) {
            numArr[i10] = Integer.valueOf(i10);
        }
        Arrays.sort(numArr, new ap3(fArr, (byte) 4));
        float[] copyOf = Arrays.copyOf(fArr, i5 * 3);
        for (int i11 = 0; i11 < i5; i11++) {
            int i12 = i11 * 3;
            int intValue = numArr[i11].intValue() * 3;
            fArr[i12] = copyOf[intValue];
            fArr[i12 + 1] = copyOf[intValue + 1];
            fArr[i12 + 2] = copyOf[intValue + 2];
        }
        if (z) {
            this.n3 = fArr;
            return i5;
        }
        this.o3 = fArr;
        return i5;
    }
}
