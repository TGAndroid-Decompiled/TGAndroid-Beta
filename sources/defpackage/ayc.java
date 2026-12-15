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
public final class ayc extends View {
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
    public rm0 C2;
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
    public rm0 H;
    public float H0;
    public String H1;
    public float H2;
    public final Matrix H3;
    public rm0 I;
    public float I0;
    public float I1;
    public float[] I2;
    public float I3;
    public float J;
    public float J0;
    public float J1;
    public int J2;
    public final wxc J3;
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
    public final f73 S2;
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
    public final k5b V2;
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
    public final cia a;
    public float a0;
    public final PathMeasure a1;
    public final TextPaint a2;
    public long a3;
    public final cyb b;
    public float b0;
    public long b1;
    public final Matrix b2;
    public float b3;
    public final dq3 c;
    public float c0;
    public int c1;
    public final TextPaint c2;
    public float c3;
    public final TextPaint d;
    public float d0;
    public float d1;
    public rm0 d2;
    public float d3;
    public final TextPaint e;
    public int e0;
    public long e1;
    public rm0 e2;
    public float e3;
    public final TextPaint f;
    public long f0;
    public final ArrayList f1;
    public rm0 f2;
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
    public static final f73 X3 = new f73(0.3d, 0.0d, 0.2d, 1.0d);
    public static final f73 Y3 = qq3.J;

    public ayc(Context context, cyb cybVar, cia ciaVar) {
        super(context);
        this.c = new dq3();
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
        this.C1 = ki6.M0(2131744892, null);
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
        this.S2 = f73.h;
        this.T2 = new float[2];
        this.U2 = new Path();
        this.V2 = new k5b(2200);
        this.a3 = 900L;
        this.n3 = new float[0];
        this.o3 = new float[0];
        this.y3 = new Paint();
        this.z3 = new Paint();
        this.A3 = new Paint();
        this.E3 = new Matrix();
        this.H3 = new Matrix();
        this.J3 = new wxc(this, (byte) 1);
        this.M3 = new int[2];
        this.b = cybVar;
        this.a = ciaVar;
        sc scVar = new sc(context);
        this.G = scVar;
        scVar.setCallback(this);
        ss9.o(textPaint, bm.M(15.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(0.66f));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        L();
    }

    public static void I(zxc zxcVar, float f, float[] fArr) {
        float g = zu2.g(f, zxcVar.j, 0.12f, 1.0f, 0.0f);
        float f2 = zxcVar.l;
        float f3 = zxcVar.d;
        float f4 = f2 - f3;
        if (zxcVar.m) {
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
        return jo4.z(1.0f, (float) Math.exp((-f3) / f4), f2 - f, f);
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
                yxc yxcVar = (yxc) obj;
                int i2 = yxcVar.b;
                if (i2 > yxcVar.a && i2 <= spannableString.length()) {
                    spannableString.setSpan(new gr3(yxcVar, (byte) 1), yxcVar.a, yxcVar.b, 33);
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
                    spannableString.setSpan(new xxc((byte) 0), max, min, 33);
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
        return this.n.measureText(ki6.M0(2131745274, null)) + bm.M(8.0f) + M + bm.M(16.0f);
    }

    public final void E(java.util.ArrayList r41, boolean[] r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ayc.E(java.util.ArrayList, boolean[], boolean):void");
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
                i2 = dq3.e(-10777345);
            } else {
                i2 = this.N | (-16777216);
            }
            if (this.L) {
                f2 = dq3.e(-6128385);
            } else {
                f2 = hp2.f(0.3f, this.N | (-16777216), -1);
            }
            if (this.L) {
                f3 = 0.6f;
            } else {
                f3 = 0.95f;
            }
            int f4 = hp2.f(f3, this.M, i2);
            int f5 = hp2.f(f3, this.M, f2);
            this.F3 = new LinearGradient(0.0f, 0.0f, bm.M(150.0f), 0.0f, new int[]{this.M, f4, hp2.f(0.5f, f4, f5), f5, this.M}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.MIRROR);
        }
        float f6 = ((float) (j - this.w2)) / 1000.0f;
        if (this.G3 == null) {
            if (this.L) {
                i = dq3.e(-10777345);
            } else {
                i = this.N | (-16777216);
            }
            if (this.L) {
                f = dq3.e(-6128385);
            } else {
                f = hp2.f(0.3f, i, -1);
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
        matrix.postTranslate(ss9.u(Math.max(bm.M(140.0f), this.c1), bm.M(140.0f), (3.0f - (f7 * 2.0f)) * f8, -bm.M(140.0f)), 0.0f);
        this.G3.setLocalMatrix(matrix);
        this.d.setShader(this.G3);
    }

    public final void G() {
        if (this.H == null) {
            cia ciaVar = this.a;
            this.H = ciaVar.j(this);
            this.I = ciaVar.j(this);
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
            oyVar.i(ki6.M0(2131744873, null), false);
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
        k5b k5bVar;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        zxc zxcVar;
        float f9;
        char c;
        zxc zxcVar2;
        int i;
        float f10;
        Canvas canvas2 = canvas;
        float f11 = ((float) (j - this.G2)) / 1000.0f;
        float f12 = 0.4f;
        float f13 = 1.0f;
        float f14 = 0.0f;
        float interpolation = this.S2.getInterpolation(zu2.g(f11, 0.08f, 0.4f, 1.0f, 0.0f));
        int i2 = this.M;
        TextPaint textPaint = this.d;
        textPaint.setColor(i2);
        ArrayList arrayList = this.P2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            zxc zxcVar3 = (zxc) arrayList.get(i3);
            if (zxcVar3.c) {
                float max = Math.max(f14, Math.min(f13, ((f11 - zxcVar3.j) - 0.26f) / 0.12f));
                if (max <= f14) {
                    i3 = i4;
                } else {
                    float f15 = zxcVar3.h;
                    float f16 = zxcVar3.k;
                    float M = (bm.M(10.0f) + f16) * max;
                    float f17 = M + f15;
                    f4 = f12;
                    if (zxcVar3.m) {
                        f15 += f16;
                    } else {
                        M = bm.M(4.0f);
                    }
                    float f18 = f15 - M;
                    float max2 = Math.max(f14, Math.min(f13, (((f11 - zxcVar3.j) - 0.26f) - 0.12f) / 0.45f));
                    f5 = f13;
                    textPaint.setColor(hp2.f(n4c.z(max2, 2.0f, 3.0f, max2 * max2), this.N, zxcVar3.q ? P3 : this.M));
                    textPaint.setAlpha((int) (255.0f * f3 * f5));
                    canvas2.save();
                    canvas2.clipRect(f + f18, (f2 + zxcVar3.i) - bm.M(40.0f), zxcVar3.m ? f + zxcVar3.h + zxcVar3.k + bm.M(4.0f) : f + f17, f2 + zxcVar3.i + bm.M(20.0f));
                    canvas2.drawText(zxcVar3.a, f + zxcVar3.h, f2 + zxcVar3.i, textPaint);
                    canvas2.restore();
                    textPaint.setColor(this.M);
                    zxcVar3.n = f + zxcVar3.h;
                    zxcVar3.o = f2 + zxcVar3.i;
                    i3 = i4;
                    f12 = f4;
                    f13 = f5;
                    f14 = 0.0f;
                }
            } else {
                f4 = f12;
                f5 = f13;
                if (zxcVar3.b) {
                    boolean r = r(zxcVar3);
                    float[] fArr = this.T2;
                    if (r) {
                        int indexOf = arrayList.indexOf(zxcVar3);
                        int i5 = indexOf;
                        while (!q((zxc) arrayList.get(i5))) {
                            i5++;
                        }
                        float f19 = this.M2;
                        float f20 = R3;
                        float f21 = zxcVar3.f + f19 + f20;
                        f9 = 0.5f;
                        float f22 = (f19 + zxcVar3.g) - f20;
                        float f23 = this.L2;
                        c = 1;
                        float f24 = Q3;
                        RectF rectF = this.R2;
                        rectF.set((zxcVar3.d + f23) - f24, f21, f23 + ((zxc) arrayList.get(i5)).l + f24, f22);
                        this.U2.rewind();
                        Path path = this.U2;
                        float f25 = S3;
                        zxc zxcVar4 = zxcVar3;
                        path.addRoundRect(rectF, f25, f25, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.U2);
                        int i6 = this.O;
                        float f26 = f21;
                        Paint paint = this.Q2;
                        paint.setColor(i6);
                        paint.setAlpha((int) (Color.alpha(this.O) * f3));
                        int i7 = indexOf;
                        while (i7 <= i5) {
                            zxc zxcVar5 = (zxc) arrayList.get(i7);
                            I(zxcVar5, f11, fArr);
                            float f27 = fArr[1];
                            float f28 = fArr[0];
                            if (f27 - f28 < 0.5f) {
                                zxcVar2 = zxcVar4;
                                i = i5;
                                f10 = f26;
                            } else {
                                if (f28 <= zxcVar5.d + 0.5f && i7 == indexOf) {
                                    f28 -= f24;
                                }
                                if (f27 >= zxcVar5.l - 0.5f && i7 == i5) {
                                    f27 += f24;
                                }
                                float f29 = this.L2;
                                float f30 = f29 + f28;
                                float f31 = f29 + f27;
                                zxcVar2 = zxcVar4;
                                i = i5;
                                f10 = f26;
                                canvas2 = canvas;
                                canvas2.drawRect(f30, f10, f31, f22, paint);
                            }
                            i7++;
                            f26 = f10;
                            i5 = i;
                            zxcVar4 = zxcVar2;
                        }
                        zxcVar = zxcVar4;
                        canvas2.restore();
                    } else {
                        zxcVar = zxcVar3;
                        f9 = 0.5f;
                        c = 1;
                    }
                    I(zxcVar, f11, fArr);
                    if (Math.min(fArr[c], (zxcVar.d + zxcVar.k) + bm.M(4.0f)) - Math.max(fArr[0], zxcVar.d - bm.M(4.0f)) >= f9) {
                        canvas2.save();
                        float f32 = this.L2;
                        float f33 = fArr[0];
                        float f34 = zxcVar.d;
                        if (f33 <= f34 + f9) {
                            f33 = f34 - bm.M(4.0f);
                        }
                        float f35 = f32 + f33;
                        float M2 = (this.M2 + zxcVar.f) - bm.M(4.0f);
                        float f36 = this.L2;
                        float f37 = fArr[c];
                        if (f37 >= zxcVar.l - f9) {
                            f37 = zxcVar.d + zxcVar.k + bm.M(4.0f);
                        }
                        canvas2.clipRect(f35, M2, f36 + f37, this.M2 + zxcVar.g + bm.M(4.0f));
                        textPaint.setColor(P3);
                        textPaint.setAlpha((int) (f3 * 255.0f));
                        canvas2.drawText(zxcVar.a, this.L2 + zxcVar.d, this.M2 + zxcVar.e, textPaint);
                        textPaint.setColor(this.M);
                        canvas2.restore();
                        f6 = f11;
                        f7 = f5;
                        f8 = 0.0f;
                    } else {
                        i3 = i4;
                        f12 = f4;
                        f13 = f5;
                        f14 = 0.0f;
                    }
                } else {
                    float f38 = this.L2 + zxcVar3.d;
                    float f39 = this.M2 + zxcVar3.e;
                    float f40 = f + zxcVar3.h;
                    float f41 = f2 + zxcVar3.i;
                    textPaint.setColor((this.E2 || !zxcVar3.q) ? this.M : P3);
                    float f42 = 255.0f * f3 * f5;
                    float f43 = f41 - f39;
                    if (Math.abs(f43) > textPaint.getTextSize() * 1.9f) {
                        f8 = 0.0f;
                        float max3 = Math.max(0.0f, f5 - (2.2f * interpolation));
                        f6 = f11;
                        f7 = f5;
                        float g = zu2.g(interpolation, 0.25f, 0.55f, f7, 0.0f);
                        if (max3 > 0.0f) {
                            textPaint.setAlpha((int) (f42 * max3));
                            canvas2.drawText(zxcVar3.a, f38, f39, textPaint);
                        }
                        if (g > 0.0f) {
                            textPaint.setAlpha((int) (f42 * g));
                            canvas2.drawText(zxcVar3.a, f40, f41, textPaint);
                        }
                        textPaint.setColor(this.M);
                        zxcVar3.n = f40;
                        zxcVar3.o = f41;
                    } else {
                        f6 = f11;
                        f7 = f5;
                        f8 = 0.0f;
                        float z = jo4.z(f40, f38, interpolation, f38);
                        float f44 = (f43 * interpolation) + f39;
                        textPaint.setAlpha((int) f42);
                        canvas2.drawText(zxcVar3.a, z, f44, textPaint);
                        textPaint.setColor(this.M);
                        zxcVar3.n = z;
                        zxcVar3.o = f44;
                    }
                }
                f13 = f7;
                f14 = f8;
                i3 = i4;
                f11 = f6;
                f12 = f4;
            }
        }
        float f45 = f11;
        float f46 = f12;
        textPaint.setAlpha(255);
        float f47 = bm.p;
        while (true) {
            int i8 = this.K2;
            int i9 = this.J2;
            k5bVar = this.V2;
            if (i8 >= i9) {
                break;
            }
            float[] fArr2 = this.I2;
            int i10 = i8 * 3;
            if (fArr2[i10 + 2] > f45) {
                break;
            }
            this.K2 = i8 + 1;
            float f48 = f + fArr2[i10];
            float f49 = f2 + fArr2[i10 + 1];
            RectF rectF2 = this.i0;
            if (f49 >= rectF2.top && f49 <= rectF2.bottom) {
                double d = k5bVar.d() * 3.141592653589793d * 2.0d;
                float d2 = ((k5bVar.d() * 18.0f) + 8.0f) * f47;
                this.V2.i((((float) Math.cos(d)) * d2) + f48, o40.y((float) Math.sin(d), d2, 0.7f, f49), f48, f49, ((k5bVar.d() * f46) + 0.8f) * 0.26f);
            }
        }
        if (f45 >= this.H2) {
            this.D2 = false;
            arrayList.clear();
            k5bVar.R = bm.M(10.0f);
        }
    }

    public final boolean J(zxc zxcVar, boolean z) {
        float M;
        float M2;
        if (z) {
            M = zxcVar.f;
            M2 = zxcVar.g;
        } else {
            M = zxcVar.i - bm.M(14.0f);
            M2 = zxcVar.i + bm.M(4.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ayc.L():void");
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
            cyb cybVar = this.b;
            if (z) {
                i = gyb.Ge;
                u0 = dq3.d(gyb.u0(i, cybVar));
            } else {
                i = gyb.Ge;
                u0 = gyb.u0(i, cybVar);
            }
            int i2 = u0 | (-16777216);
            if (this.L) {
                f2 = dq3.e(-7359233);
            } else {
                f2 = hp2.f(0.55f, iArr2[0], iArr2[4]);
            }
            if (this.L) {
                f3 = dq3.e(-7411982);
            } else {
                f3 = hp2.f(0.55f, iArr2[1], iArr2[4]);
            }
            if (this.L) {
                f4 = dq3.e(-4940545);
            } else {
                f4 = hp2.f(0.55f, iArr2[2], iArr2[4]);
            }
            if (this.L) {
                int e = dq3.e(-7359233);
                int e2 = dq3.e(-5650177);
                iArr = new int[]{hp2.f(0.58f, i2, e), hp2.f(0.45f, i2, e2), hp2.f(0.58f, i2, e), hp2.f(0.45f, i2, e2)};
            } else {
                int u02 = gyb.u0(i, cybVar);
                int alpha = Color.alpha(u02);
                int[] iArr3 = new int[4];
                iArr3[0] = f2;
                iArr3[1] = f3;
                iArr3[2] = f4;
                iArr3[3] = f2;
                for (int i3 = 0; i3 < 4; i3++) {
                    iArr3[i3] = hp2.o(hp2.f(0.12f, u02 | (-16777216), iArr3[i3]), alpha);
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
        int u0 = gyb.u0(gyb.Je, this.b);
        if (u0 != this.p1) {
            this.p1 = u0;
            L();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        cia ciaVar = this.a;
        if (ciaVar != null) {
            f = ciaVar.F();
        } else {
            f = 0.0f;
        }
        float max = Math.max(0.0f, Math.min(1.0f, f));
        this.r1 = max;
        if (ciaVar != null) {
            jyc jycVar = (jyc) ciaVar.e;
            if (jycVar.b0 != null && Math.abs(max - jycVar.e0) >= 0.002f) {
                jycVar.e0 = max;
                if (max <= 0.002f) {
                    jycVar.b0.setLayerType(0, null);
                } else {
                    int round = Math.round((1.0f - max) * 255.0f);
                    Paint paint = new Paint();
                    paint.setColorFilter(new LightingColorFilter(Color.rgb(round, round, round), 0));
                    jycVar.b0.setLayerType(2, paint);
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
        canvas.drawText(str, M2, zu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, centerY), textPaint);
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
        int p1 = gyb.p1(0.14f * f, textPaint.getColor());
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
            LinearGradient linearGradient2 = new LinearGradient(-1.0f, 0.0f, 1.0f, 0.0f, new int[]{dq3.e(-7447553), dq3.e(-13649665), dq3.e(-13665281)}, (float[]) null, Shader.TileMode.MIRROR);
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

    public final void g(Canvas canvas, rm0 rm0Var, RectF rectF, float f) {
        int i;
        float height = rectF.height() / 2.0f;
        if (rm0Var != null) {
            rm0Var.s(height);
            rm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            rm0Var.setAlpha((int) (f * 255.0f));
            rm0Var.draw(canvas);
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
            this.T1 = getContext().getResources().getDrawable(2131232204).mutate();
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
        float A = zu2.A(fontMetrics.ascent, fontMetrics.descent, f2, centerY);
        if (z && this.L) {
            if (this.Y1 == null) {
                int color2 = textPaint2.getColor() | (-16777216);
                int f4 = hp2.f(0.4f, color2, dq3.e(-7359233));
                z2 = z;
                this.Y1 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{f4, hp2.f(0.28f, color2, dq3.e(-5650177)), f4}, (float[]) null, Shader.TileMode.MIRROR);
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
            textPaint2.setAlpha((int) n4c.f(this.O1, 0.5f, 0.5f, f3));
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
                f10 = textPaint.measureText(ki6.M0(2131745274, null)) + bm.M(8.0f) + bm.M(22.0f) + bm.M(12.0f) + bm.M(8.0f) + bm.M(16.0f);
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
        float z2 = n4c.z(f14, 2.0f, 3.0f, f14 * f14);
        int color = textPaint.getColor();
        float M5 = rectF.left + bm.M(2.0f);
        float f15 = M4 - M3;
        RectF rectF2 = this.R1;
        rectF2.set(M5, f15, i + M5, M4);
        rm0 rm0Var = this.e2;
        cia ciaVar = this.a;
        if (rm0Var == null) {
            this.e2 = ciaVar.j(this);
        }
        canvas.save();
        float f16 = 1.0f - z2;
        canvas.translate(0.0f, bm.M(f4) * f16);
        float f17 = (z2 * 0.1f) + 0.9f;
        float z3 = n4c.z(this.K1, 0.06f, 1.0f, f17);
        canvas.scale(z3, z3, rectF2.centerX(), rectF2.centerY());
        g(canvas, this.e2, rectF2, f);
        Drawable drawable = this.U1;
        if (drawable == null) {
            drawable = getContext().getResources().getDrawable(2131232370).mutate();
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
            float w = ds1.w(this.W, 0.5f, 1.0f, 0.0f);
            if (w > 0.0f) {
                canvas.save();
                canvas.clipPath(this.u1);
                h(canvas, rectF3, n4c.z(w, 2.0f, 3.0f, f * w * w));
                canvas.restore();
            }
        } else {
            f6 = 0.01f;
            if (!this.P1 && max >= 0.01f) {
                float f19 = max * f;
                if (this.d2 == null) {
                    this.d2 = ciaVar.j(this);
                }
                canvas.save();
                canvas.translate(0.0f, bm.M(f4) * f16);
                float z4 = n4c.z(this.J1, 0.04f, 1.0f, f17);
                canvas.scale(z4, z4, rectF3.left + bm.M(18.0f), rectF3.bottom);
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
            String M0 = ki6.M0(2131745274, null);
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
                float z5 = n4c.z(f21, 2.0f, 3.0f, f21 * f21);
                M8 = jo4.z(this.h2, M8, z5, M8);
                M4 = jo4.z(this.i2, M4, z5, M4);
            } else {
                this.h2 = Float.NaN;
            }
            rectF4.set(M8, M4 - M3, D() + M8, M4);
            if (this.f2 == null) {
                this.f2 = ciaVar.j(this);
            }
            float f22 = this.M1;
            float z6 = n4c.z(f22, 2.0f, 3.0f, f22 * f22);
            float f23 = f22 * f;
            canvas.save();
            float z7 = n4c.z(this.L1, 0.04f, 1.0f, (z6 * 0.4f) + 0.6f);
            canvas.scale(z7, z7, rectF4.left, rectF4.centerY());
            g(canvas, this.f2, rectF4, f23);
            Drawable drawable2 = this.V1;
            if (drawable2 == null) {
                drawable2 = getContext().getResources().getDrawable(2131232835).mutate();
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
            canvas.drawText(M0, rectF4.left + bm.M(12.0f) + bm.M(f5) + bm.M(8.0f), zu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, rectF4.centerY()), textPaint);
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
            i = 2131744884;
        } else {
            i = 2131744885;
        }
        String M0 = ki6.M0(i, null);
        float m = m();
        RectF rectF = this.i0;
        float M3 = rectF.left + bm.M(2.0f);
        float M4 = rectF.top - bm.M(8.0f);
        cia ciaVar = this.a;
        boolean J = ciaVar.J();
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
        if (ciaVar.J() && !this.P1 && !this.o1) {
            f3 = 0.04f;
            if (Math.abs(rectF2.left - (((rectF.left + bm.M(f2)) + i5) + bm.M(8.0f))) < 1.0f && Math.abs(M4 - (rectF.top - bm.M(8.0f))) < 1.0f) {
                this.s1 = true;
                float z = n4c.z(f4, f2, 3.0f, f4 * f4);
                float f5 = rectF2.left;
                float f6 = rectF2.top;
                float s = ((m - s()) * z) + s() + f5;
                float f7 = rectF2.bottom;
                RectF rectF3 = this.t1;
                rectF3.set(f5, f6, s, f7);
                float f8 = 1.0f - (this.c0 * 0.04f);
                canvas.save();
                canvas.scale(f8, f8, rectF2.left + bm.M(18.0f), rectF2.bottom);
                rm0 rm0Var = this.I;
                if (rm0Var == null) {
                    rm0Var = ciaVar.j(this);
                    this.I = rm0Var;
                }
                g(canvas, rm0Var, rectF3, f);
                float max = Math.max(0.0f, Math.min(1.0f, (f4 - 0.35f) / 0.55f));
                if (max > 0.0f) {
                    canvas.save();
                    this.u1.rewind();
                    this.u1.addRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.u1);
                    e(canvas, M0, n4c.z(max, 2.0f, 3.0f, f * max * max));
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
        boolean z2 = this.S;
        RectF rectF4 = this.l0;
        if (!z2) {
            float width = rectF2.width();
            float z3 = n4c.z(f4, 2.0f, 3.0f, f4 * f4);
            float f11 = f * z3;
            float f12 = (z3 * 0.1f) + 0.9f;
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
        cia ciaVar = this.a;
        if (drawable == null) {
            this.B2 = getContext().getResources().getDrawable(2131231006).mutate();
            rm0 j = ciaVar.j(this);
            this.C2 = j;
            if (j != null) {
                j.s(bm.M(18.0f));
            }
        }
        float M = bm.M(36.0f);
        RectF rectF2 = this.j0;
        rectF.set(rectF2.right + bm.M(6.0f), rectF2.top, rectF2.right + bm.M(6.0f) + M, rectF2.top + M);
        float g = zu2.g(this.W, 0.62f, 0.38f, 1.0f, 0.0f);
        float f4 = this.y2;
        float f5 = f * f4 * g;
        if (f5 >= 0.01f) {
            float y = (1.0f - (this.z2 * 0.06f)) * o40.y(f4, 0.3f, g, 0.7f);
            canvas.save();
            canvas.scale(y, y, rectF.centerX(), rectF.centerY());
            rm0 rm0Var = this.C2;
            if (rm0Var != null) {
                rm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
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
            ((jyc) ciaVar.e).b.getClass();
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
        float f5 = n4c.f(f4, 0.3f, 0.7f, bm.O(8.5f));
        RectF rectF = this.t2;
        rectF.set(f - f5, f2 - f5, f + f5, f2 + f5);
        long j2 = j - this.k2;
        float f6 = (((float) (j2 % 1400)) / 1400.0f) * 2.0f;
        float min = Math.min(1.0f, f6);
        float z = n4c.z(min, 2.0f, 3.0f, min * min);
        float max = Math.max(0.0f, f6 - 1.0f);
        float f7 = ((float) ((j2 / 1400) % 18)) * 220.0f;
        float z2 = (n4c.z(max, 2.0f, 3.0f, max * max) * 220.0f) + f7;
        canvas.drawArc(rectF, ((((((float) (j2 % 6000)) / 6000.0f) * 360.0f) * 5.0f) + z2) % 360.0f, (((z * 220.0f) + f7) + 30.0f) - z2, false, paint);
    }

    public final float m() {
        int i;
        boolean z = this.u2;
        float M = bm.M(6.0f) + bm.M(24.0f) + bm.M(12.0f);
        if (z) {
            i = 2131744884;
        } else {
            i = 2131744885;
        }
        return this.n.measureText(ki6.M0(i, null)) + M + bm.M(12.0f) + bm.M(1.0f) + bm.M(8.0f) + bm.M(14.0f) + bm.M(10.0f);
    }

    public final boolean n() {
        long uptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList = this.f1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (uptimeMillis - ((yxc) obj).c < 1520) {
                return true;
            }
        }
        return false;
    }

    public final void o(zxc zxcVar, ArrayList arrayList, int i) {
        if (arrayList != null && i < arrayList.size()) {
            float[] fArr = (float[]) arrayList.get(i);
            if (!Float.isNaN(fArr[0])) {
                float f = fArr[1] - this.j3;
                float f2 = zxcVar.e;
                float f3 = f - f2;
                zxcVar.d = fArr[0] - this.i3;
                zxcVar.e = f2 + f3;
                zxcVar.f += f3;
                zxcVar.g += f3;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ayc.onDraw(android.graphics.Canvas):void");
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
        wxc wxcVar = this.J3;
        int i2 = 3;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        removeCallbacks(wxcVar);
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
                        removeCallbacks(wxcVar);
                        this.e0 = -1;
                        invalidate();
                        return true;
                    }
                }
            } else {
                removeCallbacks(wxcVar);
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
                    cia ciaVar = this.a;
                    if (i5 == 0) {
                        ciaVar.getClass();
                        oj7.e1().edit().putBoolean("voice_field_save_text", !oj7.e1().getBoolean("voice_field_save_text", true)).apply();
                        ayc aycVar = ((jyc) ciaVar.e).O;
                        if (aycVar != null) {
                            aycVar.invalidate();
                            return true;
                        }
                    } else if (i5 == 1) {
                        jyc jycVar = (jyc) ciaVar.e;
                        c cVar = jycVar.b;
                        gw1 gw1Var = cVar.a.E3;
                        if (gw1Var != null && gw1Var.z()) {
                            return true;
                        }
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i6 = ChatActivityEnterView.U7;
                        ArrayList N = chatActivityEnterView.C0().N();
                        if (N.isEmpty()) {
                            obj = vo3.c;
                        } else {
                            obj = N.get(0);
                        }
                        jycVar.n(obj);
                        return true;
                    } else if (i5 == 4) {
                        jyc jycVar2 = (jyc) ciaVar.e;
                        if (jycVar2.O != null && !jycVar2.n.trim().isEmpty()) {
                            c cVar2 = jycVar2.b;
                            ayc aycVar2 = jycVar2.O;
                            kp9 kp9Var = new kp9(ciaVar, (byte) 28);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            pwa pwaVar = chatActivityEnterView2.b2;
                            RectF rectF = new RectF();
                            rectF.set(aycVar2.j0);
                            if (!rectF.isEmpty() && pwaVar != null) {
                                FrameLayout frameLayout = new FrameLayout(chatActivityEnterView2.getContext());
                                pwaVar.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                                lz1 lz1Var = new lz1(chatActivityEnterView2.getContext(), aycVar2, (byte) 1);
                                frameLayout.addView(lz1Var, new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height(), 51));
                                frameLayout.post(new cg7(cVar2, aycVar2, frameLayout, lz1Var, rectF, kp9Var, (byte) 8));
                                return true;
                            }
                        }
                    } else if (i5 == 5) {
                        jyc jycVar3 = (jyc) ciaVar.e;
                        if (jycVar3.l0 != null && !jycVar3.n0) {
                            cg4.b("VoiceLive: field: back to the text before the style");
                            if (jycVar3.m0) {
                                jycVar3.j0 = jycVar3.l0;
                                jycVar3.k0 = jycVar3.b().size();
                            } else {
                                jycVar3.j0 = null;
                            }
                            jycVar3.l0 = null;
                            ayc aycVar3 = jycVar3.O;
                            if (aycVar3 != null) {
                                aycVar3.setRevertShown(false);
                                jycVar3.O.setRebuildNext(true);
                            }
                            jycVar3.r();
                            ayc aycVar4 = jycVar3.O;
                            if (aycVar4 != null) {
                                aycVar4.setRebuildNext(false);
                                return true;
                            }
                        }
                    } else if (i5 == 6) {
                        jyc jycVar4 = (jyc) ciaVar.e;
                        if (jycVar4.O != null && ((b = jycVar4.c) == 2 || b == 4)) {
                            String[] S = DictationAsr.S();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(ki6.M0(2131744896, null));
                            boolean C = DictationAsr.C();
                            if (C) {
                                i = 0;
                            } else {
                                i = -1;
                            }
                            int i7 = i;
                            for (int i8 = 0; i8 < S.length; i8++) {
                                arrayList.add(zp3.t(S[i8]));
                                if (!C && i7 < 0 && DictationAsr.G(S[i8])) {
                                    i7 = i8 + 1;
                                }
                            }
                            dyc dycVar = new dyc(jycVar4, S, (byte) 0);
                            c cVar3 = jycVar4.b;
                            ayc aycVar5 = jycVar4.O;
                            ArrayList z = jyc.z(S, C, dycVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            pwa pwaVar2 = chatActivityEnterView3.b2;
                            RectF rectF2 = new RectF();
                            rectF2.set(aycVar5.Q1);
                            if (!rectF2.isEmpty() && pwaVar2 != null) {
                                FrameLayout frameLayout2 = new FrameLayout(chatActivityEnterView3.getContext());
                                pwaVar2.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
                                lz1 lz1Var2 = new lz1(chatActivityEnterView3.getContext(), aycVar5, (byte) 0);
                                frameLayout2.addView(lz1Var2, new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height(), 51));
                                frameLayout2.post(new gz1(cVar3, aycVar5, frameLayout2, lz1Var2, rectF2, arrayList, z, i7, dycVar));
                                return true;
                            }
                        }
                    } else if (i5 == 7) {
                        jyc jycVar5 = (jyc) ciaVar.e;
                        c cVar4 = jycVar5.b;
                        byte b2 = jycVar5.c;
                        if (b2 == 4) {
                            jycVar5.v();
                            gw1 gw1Var2 = cVar4.a.E3;
                            if (gw1Var2 != null) {
                                gw1Var2.presentFragment(new oya());
                                return true;
                            }
                        } else if (b2 == 2) {
                            cVar4.e();
                            bm.g3(new byc(jycVar5, (byte) 3), 300L);
                            return true;
                        }
                    } else if (i5 == 8) {
                        jyc jycVar6 = (jyc) ciaVar.e;
                        String trim = jycVar6.n.trim();
                        if (!trim.isEmpty()) {
                            cg4.b("VoiceLive: field: send " + trim.length() + " chars as text");
                            jycVar6.j("field send", true);
                            ChatActivityEnterView chatActivityEnterView4 = jycVar6.b.a;
                            int i9 = ChatActivityEnterView.U7;
                            chatActivityEnterView4.K2(trim, new vw1(chatActivityEnterView4, (byte) 21));
                            return true;
                        }
                    } else {
                        jyc jycVar7 = (jyc) ciaVar.e;
                        c cVar5 = jycVar7.b;
                        if (jycVar7.O != null && jycVar7.c != 0) {
                            ChatActivityEnterView chatActivityEnterView5 = cVar5.a;
                            ChatActivityEnterView chatActivityEnterView6 = cVar5.a;
                            pwa pwaVar3 = chatActivityEnterView5.b2;
                            if (pwaVar3 != null) {
                                n7 n7Var = jycVar7.b0;
                                if (n7Var != null) {
                                    n7Var.requestFocus();
                                    bm.H3(jycVar7.b0);
                                    return true;
                                }
                                cyb cybVar = chatActivityEnterView5.K4;
                                n7 n7Var2 = new n7((byte) 10, jycVar7.a, jycVar7);
                                n7Var2.setBackground(null);
                                n7Var2.setPadding(0, 0, 0, 0);
                                n7Var2.setIncludeFontPadding(false);
                                az1 az1Var = chatActivityEnterView6.F0;
                                if (az1Var != null) {
                                    M = az1Var.getTextSize();
                                } else {
                                    M = bm.M(18.0f);
                                }
                                n7Var2.setTextSize(0, M);
                                n7Var2.setTextColor(gyb.u0(gyb.Fe, cybVar));
                                int i10 = gyb.He;
                                int i11 = ChatActivityEnterView.U7;
                                n7Var2.setCursorColor(chatActivityEnterView6.I0(i10) | (-16777216));
                                izb.C(n7Var2, gyb.fg, cybVar);
                                izb.l(n7Var2, 36, gyb.gg, cybVar);
                                n7Var2.setCursorSize(bm.M(20.0f));
                                n7Var2.setCursorWidth(2.0f);
                                n7Var2.setGravity(51);
                                n7Var2.setVerticalFadingEdgeEnabled(true);
                                n7Var2.setFadingEdgeLength(bm.M(18.0f));
                                n7Var2.setInputType(147457);
                                n7Var2.setImeOptions(268435456);
                                n7Var2.setText(jycVar7.n);
                                n7Var2.setSelection(n7Var2.length());
                                int size = jycVar7.b().size();
                                jycVar7.g0 = size;
                                jycVar7.c0 = size;
                                jycVar7.d0 = n7Var2.length();
                                jycVar7.f0 = "";
                                n7Var2.addTextChangedListener(new sm6(jycVar7, (byte) 26));
                                if (jycVar7.O.getParent() == pwaVar3) {
                                    childCount = pwaVar3.indexOfChild(jycVar7.O) + 1;
                                } else {
                                    childCount = pwaVar3.getChildCount();
                                }
                                pwaVar3.addView(n7Var2, childCount, new FrameLayout.LayoutParams(1, 1, 51));
                                jycVar7.b0 = n7Var2;
                                n7Var2.requestFocus();
                                bm.g3(new kwc(jycVar7, n7Var2, (byte) 3), 50L);
                                StringBuilder sb = new StringBuilder("VoiceLive: field: editing in place (");
                                sb.append(jycVar7.n.length());
                                sb.append(" chars, recording ");
                                if (jycVar7.c == 2) {
                                    str = "on";
                                } else {
                                    str = "paused";
                                }
                                sb.append(str);
                                sb.append(")");
                                cg4.b(sb.toString());
                                jycVar7.O.invalidate();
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
                postDelayed(wxcVar, ViewConfiguration.getLongPressTimeout());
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

    public final boolean q(zxc zxcVar) {
        zxc zxcVar2;
        ArrayList arrayList = this.P2;
        int indexOf = arrayList.indexOf(zxcVar) + 1;
        if (indexOf < arrayList.size()) {
            zxcVar2 = (zxc) arrayList.get(indexOf);
        } else {
            zxcVar2 = null;
        }
        if (zxcVar2 == null || !zxcVar2.b || Math.abs(zxcVar2.f - zxcVar.f) >= 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean r(zxc zxcVar) {
        zxc zxcVar2;
        ArrayList arrayList = this.P2;
        int indexOf = arrayList.indexOf(zxcVar);
        if (indexOf > 0) {
            zxcVar2 = (zxc) arrayList.get(indexOf - 1);
        } else {
            zxcVar2 = null;
        }
        if (zxcVar2 == null || !zxcVar2.b || Math.abs(zxcVar2.f - zxcVar.f) >= 1.0f) {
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
            str = ki6.M0(2131744873, null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ayc.u(boolean, float):void");
    }

    public final void v(android.text.StaticLayout r14, android.text.StaticLayout r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ayc.v(android.text.StaticLayout, android.text.StaticLayout):void");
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
        k5b k5bVar;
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
            k5bVar = this.V2;
            if (i2 >= i3) {
                break;
            }
            float[] fArr = this.n3;
            int i4 = i2 * 3;
            if (fArr[i4 + 2] > x) {
                break;
            }
            k5bVar.h(this.e3 + fArr[i4], this.f3 + fArr[i4 + 1], ((k5bVar.d() * 34.0f) + 10.0f) * f10, (-((k5bVar.d() * 20.0f) + 6.0f)) * f10, Math.min(max2, (k5bVar.d() * 0.3f) + 0.26f), 0.0f);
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
                k5bVar.i((((k5bVar.d() * 16.0f) + 6.0f) * f10) + f13, ((k5bVar.d() - 0.5f) * 14.0f * f10) + f14, f13, f14, Math.min(max2, (k5bVar.d() * 0.08f) + 0.099999994f));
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
        return jo4.z(this.d3, f2, interpolation, f2);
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
                    k5b k5bVar = this.V2;
                    if (k5bVar.d() <= f) {
                        int i8 = i5 + 1;
                        if (i8 * 3 <= fArr.length) {
                            float f8 = max;
                            float d = ((k5bVar.d() - 0.5f) * f8) + i7;
                            float d2 = ((k5bVar.d() - 0.5f) * f8) + i6;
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
        Arrays.sort(numArr, new yo3(fArr, (byte) 4));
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
