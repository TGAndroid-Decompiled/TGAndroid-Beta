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
public final class j8d extends View {
    public static int S3;
    public static long W3;
    public static int X3;
    public static int Y3;
    public static float Z3;
    public float A0;
    public final Paint A1;
    public float A2;
    public boolean A3;
    public float B0;
    public float B1;
    public float B2;
    public final Paint B3;
    public float C0;
    public boolean C1;
    public float C2;
    public final Paint C3;
    public long D0;
    public float D1;
    public final RectF D2;
    public final Paint D3;
    public float E0;
    public float E1;
    public Drawable E2;
    public LinearGradient E3;
    public long F0;
    public final String F1;
    public hn0 F2;
    public LinearGradient F3;
    public float G0;
    public String G1;
    public boolean G2;
    public LinearGradient G3;
    public final Matrix H;
    public float H0;
    public String H1;
    public boolean H2;
    public final Matrix H3;
    public LinearGradient I;
    public long I0;
    public ty I1;
    public boolean I2;
    public LinearGradient I3;
    public final sc J;
    public float J0;
    public String J1;
    public long J2;
    public LinearGradient J3;
    public hn0 K;
    public float K0;
    public String K1;
    public float K2;
    public final Matrix K3;
    public hn0 L;
    public float L0;
    public float L1;
    public float[] L2;
    public float L3;
    public float M;
    public float M0;
    public float M1;
    public int M2;
    public final f8d M3;
    public float N;
    public boolean N0;
    public float N1;
    public int N2;
    public boolean N3;
    public boolean O;
    public final int O0;
    public float O1;
    public float O2;
    public boolean O3;
    public int P;
    public LinearGradient P0;
    public float P1;
    public float P2;
    public final int[] P3;
    public int Q;
    public final Matrix Q0;
    public float Q1;
    public float Q2;
    public int R;
    public String R0;
    public float R1;
    public float R2;
    public int S;
    public StaticLayout S0;
    public boolean S1;
    public final ArrayList S2;
    public boolean T;
    public StaticLayout T0;
    public final RectF T1;
    public final Paint T2;
    public boolean U;
    public StaticLayout U0;
    public final RectF U1;
    public final RectF U2;
    public boolean V;
    public StaticLayout V0;
    public final RectF V1;
    public final i83 V2;
    public float W;
    public float W0;
    public Drawable W1;
    public final float[] W2;
    public float X0;
    public Drawable X1;
    private final Path X2;
    public int Y0;
    public Drawable Y1;
    public final edb Y2;
    public final Paint Z0;
    public final int Z1;
    public boolean Z2;
    public final zpa a;
    public float a0;
    public final Paint a1;
    public LinearGradient a2;
    public boolean a3;
    public final f6c b;
    public float b0;
    private final Path b1;
    public LinearGradient b2;
    public boolean b3;
    public final rs3 c;
    public float c0;
    private final Path c1;
    public final Matrix c2;
    public long c3;
    public final TextPaint d;
    public float d0;
    public final PathMeasure d1;
    public final TextPaint d2;
    public long d3;
    public final TextPaint e;
    public float e0;
    public long e1;
    public final Matrix e2;
    public float e3;
    public final TextPaint f;
    public float f0;
    public int f1;
    public final TextPaint f2;
    public float f3;
    public float g0;
    public float g1;
    public hn0 g2;
    public float g3;
    public int h;
    public int h0;
    public long h1;
    public hn0 h2;
    public float h3;
    public long i0;
    public final ArrayList i1;
    public hn0 i2;
    public float i3;
    public long j0;
    public boolean j1;
    public String[] j2;
    public float j3;
    public final RectF k0;
    public int[] k1;
    public float k2;
    public float k3;
    public final RectF l0;
    public final ArrayList l1;
    public float l2;
    public float l3;
    public final RectF m0;
    public final Paint m1;
    public float m2;
    public float m3;
    public final TextPaint n;
    public final RectF n0;
    public float n1;
    public long n2;
    public float n3;
    public final RectF o0;
    public boolean o1;
    public LinearGradient o2;
    public float o3;
    public boolean p0;
    public float p1;
    public RadialGradient p2;
    public Bitmap p3;
    public float q0;
    public float q1;
    public LinearGradient q2;
    public float[] q3;
    public final Paint r;
    public float r0;
    public boolean r1;
    public final Paint r2;
    public float[] r3;
    public final Paint s;
    public float s0;
    public int s1;
    public final Paint s2;
    public int s3;
    public float t0;
    public boolean t1;
    public final Paint t2;
    public int t3;
    public float u0;
    public float u1;
    public final Paint u2;
    public int u3;
    public float v0;
    public boolean v1;
    public final Matrix v2;
    public int v3;
    public final Paint w;
    public float w0;
    public final RectF w1;
    public final RectF w2;
    public float w3;
    public final Paint x;
    public float x0;
    private final Path x1;
    public boolean x2;
    public float x3;
    public final Paint y;
    public float y0;
    private final Path y1;
    public boolean y2;
    public float y3;
    public float z0;
    public final Paint z1;
    public long z2;
    public float z3;
    public static final float Q3 = cm.M(19.0f);
    public static final float R3 = cm.M(3.0f);
    public static final float T3 = cm.M(3.0f);
    public static final float U3 = cm.O(0.5f);
    public static final float V3 = cm.M(6.0f);
    public static final i83 a4 = new i83(0.3d, 0.0d, 0.2d, 1.0d);
    public static final i83 b4 = et3.J;

    public j8d(Context context, f6c f6cVar, zpa zpaVar) {
        super(context);
        this.c = new rs3();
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
        this.H = new Matrix();
        this.M = -1.0f;
        this.N = -1.0f;
        this.S = 255;
        this.h0 = -1;
        this.k0 = new RectF();
        this.l0 = new RectF();
        this.m0 = new RectF();
        this.n0 = new RectF();
        this.o0 = new RectF();
        this.v0 = -1.0f;
        this.E0 = -1.0f;
        this.H0 = -1.0f;
        this.J0 = Float.NaN;
        this.O0 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.Q0 = new Matrix();
        this.R0 = "";
        this.Z0 = new Paint(1);
        this.a1 = new Paint(1);
        this.b1 = new Path();
        this.c1 = new Path();
        this.d1 = new PathMeasure();
        this.g1 = -1.0f;
        this.i1 = new ArrayList();
        this.k1 = new int[0];
        this.l1 = new ArrayList();
        this.m1 = new Paint(1);
        this.o1 = true;
        this.p1 = 1.0f;
        this.q1 = 1.0f;
        this.w1 = new RectF();
        this.x1 = new Path();
        this.y1 = new Path();
        this.z1 = new Paint(1);
        this.A1 = new Paint(1);
        this.D1 = Float.NaN;
        this.F1 = on6.M0(2131744856, null);
        this.T1 = new RectF();
        this.U1 = new RectF();
        this.V1 = new RectF();
        this.Z1 = cm.M(36.0f);
        this.c2 = new Matrix();
        this.d2 = new TextPaint(1);
        this.e2 = new Matrix();
        this.f2 = new TextPaint(1);
        this.k2 = Float.NaN;
        this.r2 = new Paint(1);
        this.s2 = new Paint(1);
        this.t2 = new Paint(1);
        this.u2 = new Paint(1);
        this.v2 = new Matrix();
        this.w2 = new RectF();
        this.D2 = new RectF();
        this.L2 = new float[0];
        this.S2 = new ArrayList();
        this.T2 = new Paint(1);
        this.U2 = new RectF();
        this.V2 = i83.h;
        this.W2 = new float[2];
        this.X2 = new Path();
        this.Y2 = new edb(2200);
        this.d3 = 900L;
        this.q3 = new float[0];
        this.r3 = new float[0];
        this.B3 = new Paint();
        this.C3 = new Paint();
        this.D3 = new Paint();
        this.H3 = new Matrix();
        this.K3 = new Matrix();
        this.M3 = new f8d(this, (byte) 1);
        this.P3 = new int[2];
        this.b = f6cVar;
        this.a = zpaVar;
        sc scVar = new sc(context);
        this.J = scVar;
        scVar.setCallback(this);
        le9.p(textPaint, cm.M(15.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.O(0.66f));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        L();
    }

    public static void I(i8d i8dVar, float f, float[] fArr) {
        float j = xv2.j(f, i8dVar.j, 0.12f, 1.0f, 0.0f);
        float f2 = i8dVar.l;
        float f3 = i8dVar.d;
        float f4 = f2 - f3;
        if (i8dVar.m) {
            fArr[0] = f3;
            fArr[1] = f2 - (f4 * j);
            return;
        }
        fArr[0] = (f4 * j) + f3;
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
        return nk4.z(1.0f, (float) Math.exp((-f3) / f4), f2 - f, f);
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
        return b4.getInterpolation(Math.max(0.0f, Math.min(1.0f, ((float) (j - this.c3)) / ((float) this.d3))));
    }

    public final float B(float f) {
        float f2 = 0.0f;
        if (this.g3 <= this.f3) {
            return 0.0f;
        }
        float f3 = ((float) this.d3) / 1000.0f;
        for (int i = 0; i < 24; i++) {
            float f4 = (f2 + f3) / 2.0f;
            if (x(f4) < f) {
                f2 = f4;
            } else {
                f3 = f4;
            }
        }
        return Math.min(f3, ((float) this.d3) / 1000.0f);
    }

    public final void C() {
        float lineLeft;
        float lineRight;
        if (this.f1 > 0) {
            if (this.R0.isEmpty()) {
                this.S0 = null;
                return;
            }
            SpannableString spannableString = new SpannableString(this.R0);
            ArrayList arrayList = this.i1;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                h8d h8dVar = (h8d) obj;
                int i2 = h8dVar.b;
                if (i2 > h8dVar.a && i2 <= spannableString.length()) {
                    spannableString.setSpan(new ut3(h8dVar, (byte) 1), h8dVar.a, h8dVar.b, 33);
                }
            }
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                int[] iArr = this.k1;
                if (i4 >= iArr.length) {
                    break;
                }
                int max = Math.max(0, iArr[i3]);
                int min = Math.min(spannableString.length(), this.k1[i4]);
                if (min > max) {
                    spannableString.setSpan(new g8d((byte) 0), max, min, 33);
                }
                i3 += 2;
            }
            this.S0 = b(spannableString, this.d);
            ArrayList arrayList2 = this.l1;
            arrayList2.clear();
            int i5 = 0;
            while (true) {
                int i6 = i5 + 1;
                int[] iArr2 = this.k1;
                if (i6 < iArr2.length) {
                    int max2 = Math.max(0, iArr2[i5]);
                    int min2 = Math.min(spannableString.length(), this.k1[i6]);
                    if (min2 > max2) {
                        int lineForOffset = this.S0.getLineForOffset(max2);
                        int lineForOffset2 = this.S0.getLineForOffset(min2);
                        for (int i7 = lineForOffset; i7 <= lineForOffset2; i7++) {
                            StaticLayout staticLayout = this.S0;
                            if (i7 == lineForOffset) {
                                lineLeft = staticLayout.getPrimaryHorizontal(max2);
                            } else {
                                lineLeft = staticLayout.getLineLeft(i7);
                            }
                            StaticLayout staticLayout2 = this.S0;
                            if (i7 == lineForOffset2) {
                                lineRight = staticLayout2.getPrimaryHorizontal(min2);
                            } else {
                                lineRight = staticLayout2.getLineRight(i7);
                            }
                            if ((i7 != lineForOffset2 || min2 <= 0 || min2 != this.S0.getLineStart(i7)) && lineRight - lineLeft >= 1.0f) {
                                float f = T3;
                                float f2 = U3;
                                arrayList2.add(new RectF(lineLeft - f, this.S0.getLineTop(i7) + f2, lineRight + f, this.S0.getLineBottom(i7) - f2));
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
        int M = cm.M(22.0f) + cm.M(12.0f);
        return this.n.measureText(on6.M0(2131745238, null)) + cm.M(8.0f) + M + cm.M(16.0f);
    }

    public final void E(java.util.ArrayList r41, boolean[] r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j8d.E(java.util.ArrayList, boolean[], boolean):void");
    }

    public final void F(long j) {
        int i;
        int f;
        int i2;
        int f2;
        float f3;
        if (!this.x2) {
            return;
        }
        if (this.I3 == null) {
            if (this.O) {
                i2 = rs3.e(-10777345);
            } else {
                i2 = this.Q | (-16777216);
            }
            if (this.O) {
                f2 = rs3.e(-6128385);
            } else {
                f2 = lq2.f(0.3f, this.Q | (-16777216), -1);
            }
            if (this.O) {
                f3 = 0.6f;
            } else {
                f3 = 0.95f;
            }
            int f4 = lq2.f(f3, this.P, i2);
            int f5 = lq2.f(f3, this.P, f2);
            this.I3 = new LinearGradient(0.0f, 0.0f, cm.M(150.0f), 0.0f, new int[]{this.P, f4, lq2.f(0.5f, f4, f5), f5, this.P}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.MIRROR);
        }
        float f6 = ((float) (j - this.z2)) / 1000.0f;
        if (this.J3 == null) {
            if (this.O) {
                i = rs3.e(-10777345);
            } else {
                i = this.Q | (-16777216);
            }
            if (this.O) {
                f = rs3.e(-6128385);
            } else {
                f = lq2.f(0.3f, i, -1);
            }
            float M = cm.M(140.0f);
            int i3 = this.P;
            this.J3 = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{i3, i, f, i, i3}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
        }
        float f7 = (f6 % 1.4f) / 1.4f;
        float f8 = f7 * f7;
        Matrix matrix = this.K3;
        matrix.reset();
        matrix.setRotate(12.0f);
        matrix.postTranslate(cyb.e(Math.max(cm.M(140.0f), this.f1), cm.M(140.0f), (3.0f - (f7 * 2.0f)) * f8, -cm.M(140.0f)), 0.0f);
        this.J3.setLocalMatrix(matrix);
        this.d.setShader(this.J3);
    }

    public final void G() {
        if (this.K == null) {
            zpa zpaVar = this.a;
            this.K = zpaVar.m(this);
            this.L = zpaVar.m(this);
        }
        if (!this.T) {
            this.T = true;
            this.j0 = SystemClock.uptimeMillis();
            this.p0 = false;
            this.c.f();
            this.a3 = false;
            Bitmap bitmap = this.p3;
            if (bitmap != null) {
                bitmap.recycle();
                this.p3 = null;
            }
            this.G2 = false;
            this.Y2.a();
            this.y2 = false;
            this.B2 = 0.0f;
            this.K1 = null;
            this.J1 = null;
            this.G1 = null;
            this.H1 = null;
            ty tyVar = this.I1;
            if (tyVar == null) {
                tyVar = new ty(this, this.e.getTextSize());
                this.I1 = tyVar;
            }
            tyVar.i(on6.M0(2131744837, null), false);
            this.U0 = null;
            this.L1 = 0.0f;
            this.x2 = false;
            this.A2 = 0.0f;
            this.m2 = 0.0f;
            this.Z2 = false;
            this.N3 = false;
            this.O3 = false;
        }
        setVisibility(0);
        invalidate();
    }

    public final void H(float f, float f2, float f3, long j, Canvas canvas) {
        edb edbVar;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        i8d i8dVar;
        float f9;
        char c;
        i8d i8dVar2;
        int i;
        float f10;
        Canvas canvas2 = canvas;
        float f11 = ((float) (j - this.J2)) / 1000.0f;
        float f12 = 0.4f;
        float f13 = 1.0f;
        float f14 = 0.0f;
        float interpolation = this.V2.getInterpolation(xv2.j(f11, 0.08f, 0.4f, 1.0f, 0.0f));
        int i2 = this.P;
        TextPaint textPaint = this.d;
        textPaint.setColor(i2);
        ArrayList arrayList = this.S2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            i8d i8dVar3 = (i8d) arrayList.get(i3);
            if (i8dVar3.c) {
                float max = Math.max(f14, Math.min(f13, ((f11 - i8dVar3.j) - 0.26f) / 0.12f));
                if (max <= f14) {
                    i3 = i4;
                } else {
                    float f15 = i8dVar3.h;
                    float f16 = i8dVar3.k;
                    float M = (cm.M(10.0f) + f16) * max;
                    float f17 = M + f15;
                    f4 = f12;
                    if (i8dVar3.m) {
                        f15 += f16;
                    } else {
                        M = cm.M(4.0f);
                    }
                    float f18 = f15 - M;
                    float max2 = Math.max(f14, Math.min(f13, (((f11 - i8dVar3.j) - 0.26f) - 0.12f) / 0.45f));
                    f5 = f13;
                    textPaint.setColor(lq2.f(cyb.B(max2, 2.0f, 3.0f, max2 * max2), this.Q, i8dVar3.q ? S3 : this.P));
                    textPaint.setAlpha((int) (255.0f * f3 * f5));
                    canvas2.save();
                    canvas2.clipRect(f + f18, (f2 + i8dVar3.i) - cm.M(40.0f), i8dVar3.m ? f + i8dVar3.h + i8dVar3.k + cm.M(4.0f) : f + f17, f2 + i8dVar3.i + cm.M(20.0f));
                    canvas2.drawText(i8dVar3.a, f + i8dVar3.h, f2 + i8dVar3.i, textPaint);
                    canvas2.restore();
                    textPaint.setColor(this.P);
                    i8dVar3.n = f + i8dVar3.h;
                    i8dVar3.o = f2 + i8dVar3.i;
                    i3 = i4;
                    f12 = f4;
                    f13 = f5;
                    f14 = 0.0f;
                }
            } else {
                f4 = f12;
                f5 = f13;
                if (i8dVar3.b) {
                    boolean r = r(i8dVar3);
                    float[] fArr = this.W2;
                    if (r) {
                        int indexOf = arrayList.indexOf(i8dVar3);
                        int i5 = indexOf;
                        while (!q((i8d) arrayList.get(i5))) {
                            i5++;
                        }
                        float f19 = this.P2;
                        float f20 = U3;
                        float f21 = i8dVar3.f + f19 + f20;
                        f9 = 0.5f;
                        float f22 = (f19 + i8dVar3.g) - f20;
                        float f23 = this.O2;
                        c = 1;
                        float f24 = T3;
                        RectF rectF = this.U2;
                        rectF.set((i8dVar3.d + f23) - f24, f21, f23 + ((i8d) arrayList.get(i5)).l + f24, f22);
                        this.X2.rewind();
                        Path path = this.X2;
                        float f25 = V3;
                        i8d i8dVar4 = i8dVar3;
                        path.addRoundRect(rectF, f25, f25, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.X2);
                        int i6 = this.R;
                        float f26 = f21;
                        Paint paint = this.T2;
                        paint.setColor(i6);
                        paint.setAlpha((int) (Color.alpha(this.R) * f3));
                        int i7 = indexOf;
                        while (i7 <= i5) {
                            i8d i8dVar5 = (i8d) arrayList.get(i7);
                            I(i8dVar5, f11, fArr);
                            float f27 = fArr[1];
                            float f28 = fArr[0];
                            if (f27 - f28 < 0.5f) {
                                i8dVar2 = i8dVar4;
                                i = i5;
                                f10 = f26;
                            } else {
                                if (f28 <= i8dVar5.d + 0.5f && i7 == indexOf) {
                                    f28 -= f24;
                                }
                                if (f27 >= i8dVar5.l - 0.5f && i7 == i5) {
                                    f27 += f24;
                                }
                                float f29 = this.O2;
                                float f30 = f29 + f28;
                                float f31 = f29 + f27;
                                i8dVar2 = i8dVar4;
                                i = i5;
                                f10 = f26;
                                canvas2 = canvas;
                                canvas2.drawRect(f30, f10, f31, f22, paint);
                            }
                            i7++;
                            f26 = f10;
                            i5 = i;
                            i8dVar4 = i8dVar2;
                        }
                        i8dVar = i8dVar4;
                        canvas2.restore();
                    } else {
                        i8dVar = i8dVar3;
                        f9 = 0.5f;
                        c = 1;
                    }
                    I(i8dVar, f11, fArr);
                    if (Math.min(fArr[c], (i8dVar.d + i8dVar.k) + cm.M(4.0f)) - Math.max(fArr[0], i8dVar.d - cm.M(4.0f)) >= f9) {
                        canvas2.save();
                        float f32 = this.O2;
                        float f33 = fArr[0];
                        float f34 = i8dVar.d;
                        if (f33 <= f34 + f9) {
                            f33 = f34 - cm.M(4.0f);
                        }
                        float f35 = f32 + f33;
                        float M2 = (this.P2 + i8dVar.f) - cm.M(4.0f);
                        float f36 = this.O2;
                        float f37 = fArr[c];
                        if (f37 >= i8dVar.l - f9) {
                            f37 = i8dVar.d + i8dVar.k + cm.M(4.0f);
                        }
                        canvas2.clipRect(f35, M2, f36 + f37, this.P2 + i8dVar.g + cm.M(4.0f));
                        textPaint.setColor(S3);
                        textPaint.setAlpha((int) (f3 * 255.0f));
                        canvas2.drawText(i8dVar.a, this.O2 + i8dVar.d, this.P2 + i8dVar.e, textPaint);
                        textPaint.setColor(this.P);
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
                    float f38 = this.O2 + i8dVar3.d;
                    float f39 = this.P2 + i8dVar3.e;
                    float f40 = f + i8dVar3.h;
                    float f41 = f2 + i8dVar3.i;
                    textPaint.setColor((this.H2 || !i8dVar3.q) ? this.P : S3);
                    float f42 = 255.0f * f3 * f5;
                    float f43 = f41 - f39;
                    if (Math.abs(f43) > textPaint.getTextSize() * 1.9f) {
                        f8 = 0.0f;
                        float max3 = Math.max(0.0f, f5 - (2.2f * interpolation));
                        f6 = f11;
                        f7 = f5;
                        float j2 = xv2.j(interpolation, 0.25f, 0.55f, f7, 0.0f);
                        if (max3 > 0.0f) {
                            textPaint.setAlpha((int) (f42 * max3));
                            canvas2.drawText(i8dVar3.a, f38, f39, textPaint);
                        }
                        if (j2 > 0.0f) {
                            textPaint.setAlpha((int) (f42 * j2));
                            canvas2.drawText(i8dVar3.a, f40, f41, textPaint);
                        }
                        textPaint.setColor(this.P);
                        i8dVar3.n = f40;
                        i8dVar3.o = f41;
                    } else {
                        f6 = f11;
                        f7 = f5;
                        f8 = 0.0f;
                        float z = nk4.z(f40, f38, interpolation, f38);
                        float f44 = (f43 * interpolation) + f39;
                        textPaint.setAlpha((int) f42);
                        canvas2.drawText(i8dVar3.a, z, f44, textPaint);
                        textPaint.setColor(this.P);
                        i8dVar3.n = z;
                        i8dVar3.o = f44;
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
        float f47 = cm.p;
        while (true) {
            int i8 = this.N2;
            int i9 = this.M2;
            edbVar = this.Y2;
            if (i8 >= i9) {
                break;
            }
            float[] fArr2 = this.L2;
            int i10 = i8 * 3;
            if (fArr2[i10 + 2] > f45) {
                break;
            }
            this.N2 = i8 + 1;
            float f48 = f + fArr2[i10];
            float f49 = f2 + fArr2[i10 + 1];
            RectF rectF2 = this.l0;
            if (f49 >= rectF2.top && f49 <= rectF2.bottom) {
                double d = edbVar.d() * 3.141592653589793d * 2.0d;
                float d2 = ((edbVar.d() * 18.0f) + 8.0f) * f47;
                this.Y2.i((((float) Math.cos(d)) * d2) + f48, y40.y((float) Math.sin(d), d2, 0.7f, f49), f48, f49, ((edbVar.d() * f46) + 0.8f) * 0.26f);
            }
        }
        if (f45 >= this.K2) {
            this.G2 = false;
            arrayList.clear();
            edbVar.R = cm.M(10.0f);
        }
    }

    public final boolean J(i8d i8dVar, boolean z) {
        float M;
        float M2;
        if (z) {
            M = i8dVar.f;
            M2 = i8dVar.g;
        } else {
            M = i8dVar.i - cm.M(14.0f);
            M2 = i8dVar.i + cm.M(4.0f);
        }
        if (M2 >= this.n3 - cm.M(2.0f)) {
            if (M <= Math.max(1.0f, this.o3) + this.n3 + cm.M(2.0f)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j8d.L():void");
    }

    public final void M() {
        float f;
        int i;
        int u0;
        int f2;
        int f3;
        int f4;
        int[] iArr;
        if (this.P0 == null) {
            int[] iArr2 = this.c.B;
            boolean z = this.O;
            f6c f6cVar = this.b;
            if (z) {
                i = j6c.Ge;
                u0 = rs3.d(j6c.u0(i, f6cVar));
            } else {
                i = j6c.Ge;
                u0 = j6c.u0(i, f6cVar);
            }
            int i2 = u0 | (-16777216);
            if (this.O) {
                f2 = rs3.e(-7359233);
            } else {
                f2 = lq2.f(0.55f, iArr2[0], iArr2[4]);
            }
            if (this.O) {
                f3 = rs3.e(-7411982);
            } else {
                f3 = lq2.f(0.55f, iArr2[1], iArr2[4]);
            }
            if (this.O) {
                f4 = rs3.e(-4940545);
            } else {
                f4 = lq2.f(0.55f, iArr2[2], iArr2[4]);
            }
            if (this.O) {
                int e = rs3.e(-7359233);
                int e2 = rs3.e(-5650177);
                iArr = new int[]{lq2.f(0.58f, i2, e), lq2.f(0.45f, i2, e2), lq2.f(0.58f, i2, e), lq2.f(0.45f, i2, e2)};
            } else {
                int u02 = j6c.u0(i, f6cVar);
                int alpha = Color.alpha(u02);
                int[] iArr3 = new int[4];
                iArr3[0] = f2;
                iArr3[1] = f3;
                iArr3[2] = f4;
                iArr3[3] = f2;
                for (int i3 = 0; i3 < 4; i3++) {
                    iArr3[i3] = lq2.o(lq2.f(0.12f, u02 | (-16777216), iArr3[i3]), alpha);
                }
                iArr = iArr3;
            }
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr, (float[]) null, Shader.TileMode.MIRROR);
            this.P0 = linearGradient;
            TextPaint textPaint = this.e;
            textPaint.setShader(linearGradient);
            textPaint.setColor(-1);
            this.S = 148;
        }
        if (this.O) {
            f = 260.0f;
        } else {
            f = 160.0f;
        }
        float M = cm.M(f);
        Matrix matrix = this.Q0;
        matrix.setScale(M, 1.0f);
        matrix.postTranslate((((float) (SystemClock.uptimeMillis() % 6000)) / 6000.0f) * 2.0f * M, 0.0f);
        this.P0.setLocalMatrix(matrix);
    }

    public final StaticLayout b(CharSequence charSequence, TextPaint textPaint) {
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, Math.max(1, this.f1)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(false).build();
    }

    public final void c() {
        int u0 = j6c.u0(j6c.Je, this.b);
        if (u0 != this.s1) {
            this.s1 = u0;
            L();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        zpa zpaVar = this.a;
        if (zpaVar != null) {
            f = zpaVar.C();
        } else {
            f = 0.0f;
        }
        float max = Math.max(0.0f, Math.min(1.0f, f));
        this.u1 = max;
        if (zpaVar != null) {
            s8d s8dVar = (s8d) zpaVar.e;
            if (s8dVar.e0 != null && Math.abs(max - s8dVar.h0) >= 0.002f) {
                s8dVar.h0 = max;
                if (max <= 0.002f) {
                    s8dVar.e0.setLayerType(0, null);
                } else {
                    int round = Math.round((1.0f - max) * 255.0f);
                    Paint paint = new Paint();
                    paint.setColorFilter(new LightingColorFilter(Color.rgb(round, round, round), 0));
                    s8dVar.e0.setLayerType(2, paint);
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
        RectF rectF = this.m0;
        float centerY = rectF.centerY();
        float M = rectF.left + cm.M(12.0f);
        int i = (int) M;
        sc scVar = this.J;
        scVar.setBounds(i, (int) (centerY - cm.M(12.0f)), cm.M(24.0f) + i, (int) (cm.M(12.0f) + centerY));
        int i2 = (int) (255.0f * f);
        scVar.setAlpha(i2);
        scVar.draw(canvas);
        float M2 = M + cm.M(6.0f) + cm.M(24.0f);
        TextPaint textPaint = this.n;
        int alpha = textPaint.getAlpha();
        textPaint.setAlpha(i2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(str, M2, xv2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, centerY), textPaint);
        textPaint.setAlpha(alpha);
        boolean isEmpty = this.y1.isEmpty();
        Paint paint = this.z1;
        if (isEmpty) {
            this.y1.moveTo(-cm.O(3.8f), cm.O(1.9f));
            this.y1.lineTo(0.0f, -cm.O(1.9f));
            this.y1.lineTo(cm.O(3.8f), cm.O(1.9f));
            fr1.r(paint, Paint.Style.STROKE, 1.75f);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        float M3 = (((rectF.right - cm.M(10.0f)) - cm.M(14.0f)) - cm.M(8.0f)) - cm.M(1.0f);
        this.B1 = M3;
        int p1 = j6c.p1(0.14f * f, textPaint.getColor());
        Paint paint2 = this.A1;
        paint2.setColor(p1);
        canvas.drawRect(M3, rectF.centerY() - cm.M(10.0f), M3 + cm.M(1.0f), rectF.centerY() + cm.M(10.0f), paint2);
        paint.setColor(textPaint.getColor());
        paint.setAlpha(i2);
        canvas.save();
        canvas.translate((rectF.right - cm.M(10.0f)) - cm.M(7.0f), rectF.centerY());
        canvas.drawPath(this.y1, paint);
        canvas.restore();
    }

    public final void f(Canvas canvas, float f, float f2, float f3, float f4, long j) {
        if (!this.O) {
            return;
        }
        LinearGradient linearGradient = this.o2;
        Paint paint = this.s2;
        Paint paint2 = this.r2;
        Paint paint3 = this.t2;
        if (linearGradient == null) {
            LinearGradient linearGradient2 = new LinearGradient(-1.0f, 0.0f, 1.0f, 0.0f, new int[]{rs3.e(-7447553), rs3.e(-13649665), rs3.e(-13665281)}, (float[]) null, Shader.TileMode.MIRROR);
            this.o2 = linearGradient2;
            paint2.setShader(linearGradient2);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{788529151, 536870911, 234881023, 16777215}, new float[]{0.0f, 0.35f, 0.7f, 1.0f}, tileMode);
            this.p2 = radialGradient;
            paint.setShader(radialGradient);
            LinearGradient linearGradient3 = new LinearGradient(0.0f, -1.0f, 0.0f, 1.0f, new int[]{1090519039, 184549375, 352321535}, new float[]{0.0f, 0.6f, 1.0f}, tileMode);
            this.q2 = linearGradient3;
            paint3.setShader(linearGradient3);
            paint3.setStyle(Paint.Style.STROKE);
        }
        float f5 = ((float) (j % 5000)) / 5000.0f;
        Matrix matrix = this.v2;
        matrix.setTranslate(4.0f * f5, 0.0f);
        float f6 = 2.6f * f3;
        matrix.postScale(f6, f6);
        matrix.postRotate(35.0f);
        matrix.postTranslate(f, f2);
        this.o2.setLocalMatrix(matrix);
        int i = (int) (255.0f * f4);
        paint2.setAlpha(i);
        canvas.drawCircle(f, f2, f3, paint2);
        float sin = 0.06f * f3 * ((float) Math.sin(f5 * 3.141592653589793d * 2.0d));
        float f7 = 0.62f * f3;
        matrix.setScale(1.35f * f3, f7);
        matrix.postTranslate(f + sin, f2 - f7);
        this.p2.setLocalMatrix(matrix);
        paint.setAlpha(i);
        canvas.drawCircle(f, f2, f3, paint);
        matrix.setScale(f3, f3);
        matrix.postTranslate(f, f2);
        this.q2.setLocalMatrix(matrix);
        paint3.setStrokeWidth(Math.max(1.0f, cm.O(0.8f)));
        paint3.setAlpha(i);
        canvas.drawCircle(f, f2, f3 - cm.O(0.4f), paint3);
    }

    public final void g(Canvas canvas, hn0 hn0Var, RectF rectF, float f) {
        int i;
        float height = rectF.height() / 2.0f;
        if (hn0Var != null) {
            hn0Var.s(height);
            hn0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            hn0Var.setAlpha((int) (f * 255.0f));
            hn0Var.draw(canvas);
            return;
        }
        if (this.O) {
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
            RectF rectF = this.l0;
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
        return this.v0;
    }

    public String getShownText() {
        return this.R0;
    }

    public final void h(Canvas canvas, RectF rectF, float f) {
        boolean z;
        TextPaint textPaint;
        float f2;
        boolean z2;
        if (this.W1 == null) {
            this.W1 = getContext().getResources().getDrawable(2131232208).mutate();
        }
        TextPaint textPaint2 = this.n;
        int color = textPaint2.getColor();
        float centerY = rectF.centerY();
        this.W1.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        float f3 = 255.0f * f;
        int i = (int) f3;
        this.W1.setAlpha(i);
        int M = (int) (rectF.left + cm.M(12.0f));
        int M2 = (int) (centerY - cm.M(9.0f));
        this.W1.setBounds(M, M2, cm.M(18.0f) + M, cm.M(18.0f) + M2);
        this.W1.draw(canvas);
        float M3 = (rectF.right - cm.M(13.0f)) - cm.M(4.0f);
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, M3 - cm.M(8.0f), rectF.bottom);
        int alpha = textPaint2.getAlpha();
        float M4 = rectF.left + cm.M(12.0f) + cm.M(18.0f) + cm.M(6.0f);
        if (this.G1 == null && this.R1 < 0.99f) {
            z = true;
        } else {
            z = false;
        }
        String str = this.F1;
        TextPaint textPaint3 = this.f2;
        if (z) {
            f2 = 2.0f;
            if (this.a2 == null) {
                this.a2 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, -1, 16777215}, (float[]) null, Shader.TileMode.CLAMP);
                textPaint3.setTypeface(textPaint2.getTypeface());
            }
            textPaint3.setTextSize(textPaint2.getTextSize());
            float measureText = textPaint2.measureText(str);
            float M5 = cm.M(36.0f);
            textPaint = textPaint3;
            Matrix matrix = this.e2;
            matrix.setScale(M5, 1.0f);
            matrix.postTranslate(((Math.min(1.0f, ((float) (SystemClock.uptimeMillis() % 2200)) / 1100.0f) * ((M5 * 2.0f) + measureText)) + (M4 - M5)) - (M5 / 2.0f), 0.0f);
            this.a2.setLocalMatrix(matrix);
            postInvalidateOnAnimation();
        } else {
            textPaint = textPaint3;
            f2 = 2.0f;
        }
        Paint.FontMetrics fontMetrics = textPaint2.getFontMetrics();
        float B = xv2.B(fontMetrics.ascent, fontMetrics.descent, f2, centerY);
        if (z && this.O) {
            if (this.b2 == null) {
                int color2 = textPaint2.getColor() | (-16777216);
                int f4 = lq2.f(0.4f, color2, rs3.e(-7359233));
                z2 = z;
                this.b2 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{f4, lq2.f(0.28f, color2, rs3.e(-5650177)), f4}, (float[]) null, Shader.TileMode.MIRROR);
            } else {
                z2 = z;
            }
            float M6 = cm.M(200.0f);
            Matrix matrix2 = this.c2;
            matrix2.setScale(M6, 1.0f);
            matrix2.postTranslate(((((float) (SystemClock.uptimeMillis() % 6000)) / 6000.0f) * 2.0f * M6) + M4, 0.0f);
            this.b2.setLocalMatrix(matrix2);
            Typeface typeface = textPaint2.getTypeface();
            TextPaint textPaint4 = this.d2;
            textPaint4.setTypeface(typeface);
            textPaint4.setTextSize(textPaint2.getTextSize());
            textPaint4.setShader(this.b2);
            textPaint4.setAlpha((int) ((1.0f - this.R1) * 0.62f * f3));
            canvas.drawText(str, M4, B, textPaint4);
            float f5 = this.R1;
            if (f5 > 0.01f && this.G1 != null) {
                textPaint2.setAlpha((int) (f5 * f3));
                canvas.drawText(this.K1, M4, B, textPaint2);
            }
        } else {
            z2 = z;
            textPaint2.setAlpha((int) cyb.A(this.R1, 0.5f, 0.5f, f3));
            String str2 = this.K1;
            if (str2 == null) {
                str2 = str;
            }
            canvas.drawText(str2, M4, B, textPaint2);
        }
        if (z2 && SystemClock.uptimeMillis() % 2200 < 1100) {
            TextPaint textPaint5 = textPaint;
            textPaint5.setShader(this.a2);
            textPaint5.setAlpha((int) ((1.0f - this.R1) * f3 * 0.55f));
            canvas.drawText(str, M4, B, textPaint5);
        }
        textPaint2.setAlpha(alpha);
        canvas.restore();
        boolean isEmpty = this.y1.isEmpty();
        Paint paint = this.z1;
        if (isEmpty) {
            this.y1.moveTo(-cm.O(3.8f), cm.O(1.9f));
            this.y1.lineTo(0.0f, -cm.O(1.9f));
            this.y1.lineTo(cm.O(3.8f), cm.O(1.9f));
            fr1.r(paint, Paint.Style.STROKE, 1.75f);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        paint.setColor(color);
        paint.setAlpha(i);
        canvas.save();
        canvas.translate(M3, centerY);
        canvas.drawPath(this.y1, paint);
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
        float f11 = this.R1;
        if (this.G1 != null) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        this.R1 = a(f11, f3, f2, 0.09f);
        this.K1 = this.G1;
        String str = this.J1;
        int i = this.Z1;
        RectF rectF = this.l0;
        TextPaint textPaint = this.n;
        if (str != null) {
            f4 = 6.0f;
            f5 = 22.0f;
            float M = rectF.right - (((rectF.left + cm.M(2.0f)) + i) + cm.M(8.0f));
            if (!this.V && z) {
                f10 = textPaint.measureText(on6.M0(2131745238, null)) + cm.M(8.0f) + cm.M(22.0f) + cm.M(12.0f) + cm.M(8.0f) + cm.M(16.0f);
            } else {
                f10 = 0.0f;
            }
            float f12 = M - f10;
            int M2 = cm.M(18.0f) + cm.M(12.0f);
            if (textPaint.measureText(this.G1) + cm.M(6.0f) + M2 + cm.M(8.0f) + cm.M(8.0f) + cm.M(13.0f) > f12) {
                this.K1 = this.J1;
            }
        } else {
            f4 = 6.0f;
            f5 = 22.0f;
        }
        String str2 = this.K1;
        if (str2 == null) {
            str2 = this.F1;
        }
        float measureText = textPaint.measureText(str2);
        float f13 = this.Q1;
        if (f13 > 0.0f) {
            measureText = a(f13, measureText, f2, 0.11f);
        }
        this.Q1 = measureText;
        float M3 = cm.M(36.0f);
        float M4 = rectF.top - cm.M(8.0f);
        float f14 = this.L1;
        float B = cyb.B(f14, 2.0f, 3.0f, f14 * f14);
        int color = textPaint.getColor();
        float M5 = rectF.left + cm.M(2.0f);
        float f15 = M4 - M3;
        RectF rectF2 = this.U1;
        rectF2.set(M5, f15, i + M5, M4);
        hn0 hn0Var = this.h2;
        zpa zpaVar = this.a;
        if (hn0Var == null) {
            this.h2 = zpaVar.m(this);
        }
        canvas.save();
        float f16 = 1.0f - B;
        canvas.translate(0.0f, cm.M(f4) * f16);
        float f17 = (B * 0.1f) + 0.9f;
        float B2 = cyb.B(this.N1, 0.06f, 1.0f, f17);
        canvas.scale(B2, B2, rectF2.centerX(), rectF2.centerY());
        g(canvas, this.h2, rectF2, f);
        Drawable drawable = this.X1;
        if (drawable == null) {
            drawable = getContext().getResources().getDrawable(2131232374).mutate();
            this.X1 = drawable;
        }
        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        this.X1.setAlpha((int) (f * 255.0f));
        int M6 = cm.M(18.5f);
        float f18 = M6 / 2.0f;
        float centerX = ((int) rectF2.centerX()) - f18;
        float centerY = ((int) rectF2.centerY()) - f18;
        this.X1.setBounds(Math.round(centerX), Math.round(centerY), Math.round(centerX) + M6, Math.round(centerY) + M6);
        float O = cm.O(0.05f);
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
            this.X1.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        float M7 = rectF2.right + cm.M(8.0f);
        float s = s() + M7;
        RectF rectF3 = this.T1;
        rectF3.set(M7, f15, s, M4);
        if (this.S1) {
            s = rectF2.right;
        } else if (this.v1) {
            s = Math.max(s, this.w1.right);
        }
        float max = Math.max(0.0f, 1.0f - (this.c0 * 2.0f));
        if (max < 0.01f && !this.S1) {
            rectF3.setEmpty();
        }
        if (this.v1 && !this.S1) {
            f6 = 0.01f;
            float v = fr1.v(this.c0, 0.5f, 1.0f, 0.0f);
            if (v > 0.0f) {
                canvas.save();
                canvas.clipPath(this.x1);
                h(canvas, rectF3, cyb.B(v, 2.0f, 3.0f, f * v * v));
                canvas.restore();
            }
        } else {
            f6 = 0.01f;
            if (!this.S1 && max >= 0.01f) {
                float f19 = max * f;
                if (this.g2 == null) {
                    this.g2 = zpaVar.m(this);
                }
                canvas.save();
                canvas.translate(0.0f, cm.M(f4) * f16);
                float B3 = cyb.B(this.M1, 0.04f, 1.0f, f17);
                canvas.scale(B3, B3, rectF3.left + cm.M(18.0f), rectF3.bottom);
                if (!this.r1) {
                    g(canvas, this.g2, rectF3, f19);
                    h(canvas, rectF3, f19);
                }
                canvas.restore();
            }
        }
        float f20 = this.P1;
        if (z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        float a = a(f20, f7, f2, 0.06f);
        this.P1 = a;
        int i3 = (a > f6 ? 1 : (a == f6 ? 0 : -1));
        RectF rectF4 = this.V1;
        if (i3 > 0 && !this.O3) {
            String M0 = on6.M0(2131745238, null);
            float M8 = s + cm.M(8.0f);
            if (this.c0 > 0.0f) {
                RectF rectF5 = this.m0;
                if (!rectF5.isEmpty()) {
                    this.k2 = ((cm.M(36.0f) + cm.M(f4)) * this.B2) + rectF5.right + cm.M(8.0f);
                    this.l2 = rectF5.bottom;
                } else if (!this.C1 || Float.isNaN(this.k2)) {
                    this.k2 = rectF2.right + cm.M(8.0f);
                    this.l2 = M4;
                }
                float f21 = this.c0;
                float B4 = cyb.B(f21, 2.0f, 3.0f, f21 * f21);
                M8 = nk4.z(this.k2, M8, B4, M8);
                M4 = nk4.z(this.l2, M4, B4, M4);
            } else {
                this.k2 = Float.NaN;
            }
            rectF4.set(M8, M4 - M3, D() + M8, M4);
            if (this.i2 == null) {
                this.i2 = zpaVar.m(this);
            }
            float f22 = this.P1;
            float B5 = cyb.B(f22, 2.0f, 3.0f, f22 * f22);
            float f23 = f22 * f;
            canvas.save();
            float B6 = cyb.B(this.O1, 0.04f, 1.0f, (B5 * 0.4f) + 0.6f);
            canvas.scale(B6, B6, rectF4.left, rectF4.centerY());
            g(canvas, this.i2, rectF4, f23);
            Drawable drawable2 = this.Y1;
            if (drawable2 == null) {
                drawable2 = getContext().getResources().getDrawable(2131232839).mutate();
                this.Y1 = drawable2;
            }
            drawable2.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            int i4 = (int) (f23 * 255.0f);
            this.Y1.setAlpha(i4);
            int M9 = (int) (rectF4.left + cm.M(12.0f));
            int centerY2 = (int) (rectF4.centerY() - cm.M(11.0f));
            this.Y1.setBounds(M9, centerY2, cm.M(f5) + M9, cm.M(f5) + centerY2);
            this.Y1.draw(canvas);
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha(i4);
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            canvas.drawText(M0, rectF4.left + cm.M(12.0f) + cm.M(f5) + cm.M(8.0f), xv2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rectF4.centerY()), textPaint);
            textPaint.setAlpha(alpha);
            canvas.restore();
        } else if (!this.O3) {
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
        float f4 = this.c0;
        float M2 = cm.M(36.0f);
        if (this.x2) {
            i = 2131744848;
        } else {
            i = 2131744849;
        }
        String M0 = on6.M0(i, null);
        float m = m();
        RectF rectF = this.l0;
        float M3 = rectF.left + cm.M(2.0f);
        float M4 = rectF.top - cm.M(8.0f);
        zpa zpaVar = this.a;
        boolean G = zpaVar.G();
        int i5 = this.Z1;
        if (G) {
            float M5 = i5 + M3 + cm.M(8.0f);
            float m2 = m();
            f2 = 2.0f;
            if (this.y2 && !this.x2) {
                i4 = cm.M(36.0f) + cm.M(6.0f);
            } else {
                i4 = 0;
            }
            if (D() + m2 + i4 + cm.M(8.0f) + M5 <= rectF.right - cm.M(56.0f)) {
                M3 = M5;
                M = 0.0f;
            } else {
                M = cm.M(8.0f) + M2;
            }
            if (Float.isNaN(this.D1)) {
                this.D1 = M3;
                this.E1 = M;
            } else if (this.V) {
                this.D1 = a(this.D1, M3, 0.016f, 0.07f);
                this.E1 = a(this.E1, M, 0.016f, 0.07f);
                if (Math.abs(this.D1 - M3) > 0.5f || Math.abs(this.E1 - M) > 0.5f) {
                    postInvalidateOnAnimation();
                }
            }
            if (this.c0 < 0.01f) {
                this.D1 = Float.NaN;
            }
            if (!Float.isNaN(this.D1)) {
                M3 = this.D1;
            }
            if (!Float.isNaN(this.D1)) {
                M = this.E1;
            }
            M4 -= M;
        } else {
            f2 = 2.0f;
        }
        RectF rectF2 = this.m0;
        rectF2.set(M3, M4 - M2, M3 + m, M4);
        if (zpaVar.G() && !this.S1 && !this.r1) {
            f3 = 0.04f;
            if (Math.abs(rectF2.left - (((rectF.left + cm.M(f2)) + i5) + cm.M(8.0f))) < 1.0f && Math.abs(M4 - (rectF.top - cm.M(8.0f))) < 1.0f) {
                this.v1 = true;
                float B = cyb.B(f4, f2, 3.0f, f4 * f4);
                float f5 = rectF2.left;
                float f6 = rectF2.top;
                float s = ((m - s()) * B) + s() + f5;
                float f7 = rectF2.bottom;
                RectF rectF3 = this.w1;
                rectF3.set(f5, f6, s, f7);
                float f8 = 1.0f - (this.f0 * 0.04f);
                canvas.save();
                canvas.scale(f8, f8, rectF2.left + cm.M(18.0f), rectF2.bottom);
                hn0 hn0Var = this.L;
                if (hn0Var == null) {
                    hn0Var = zpaVar.m(this);
                    this.L = hn0Var;
                }
                g(canvas, hn0Var, rectF3, f);
                float max = Math.max(0.0f, Math.min(1.0f, (f4 - 0.35f) / 0.55f));
                if (max > 0.0f) {
                    canvas.save();
                    this.x1.rewind();
                    this.x1.addRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.x1);
                    e(canvas, M0, cyb.B(max, 2.0f, 3.0f, f * max * max));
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
        boolean z = this.V;
        RectF rectF4 = this.o0;
        if (!z) {
            float width = rectF2.width();
            float B2 = cyb.B(f4, 2.0f, 3.0f, f4 * f4);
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
        float f17 = 1.0f - (this.f0 * f3);
        canvas.save();
        canvas.scale(f17, f17, rectF2.left + cm.M(18.0f), rectF2.bottom);
        float height = rectF4.height() / 2.0f;
        if (this.L != null) {
            if (Math.abs(this.N - height) > 0.5f) {
                this.N = height;
                this.L.s(height);
            }
            this.L.setBounds((int) rectF4.left, (int) rectF4.top, (int) rectF4.right, (int) rectF4.bottom);
            this.L.setAlpha((int) (min2 * 255.0f));
            this.L.draw(canvas);
        } else {
            if (this.O) {
                i2 = 217;
            } else {
                i2 = 235;
            }
            Paint paint = this.r;
            paint.setAlpha((int) (i2 * min2));
            canvas.drawRoundRect(rectF4, height, height, paint);
            if (this.O) {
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
        float f3 = this.B2;
        if (this.y2 && !this.x2) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float a = a(f3, f2, 0.016f, 0.06f);
        this.B2 = a;
        int i2 = (a > 0.01f ? 1 : (a == 0.01f ? 0 : -1));
        RectF rectF = this.D2;
        if (i2 < 0) {
            rectF.setEmpty();
            return;
        }
        Drawable drawable = this.E2;
        zpa zpaVar = this.a;
        if (drawable == null) {
            this.E2 = getContext().getResources().getDrawable(2131231006).mutate();
            hn0 m = zpaVar.m(this);
            this.F2 = m;
            if (m != null) {
                m.s(cm.M(18.0f));
            }
        }
        float M = cm.M(36.0f);
        RectF rectF2 = this.m0;
        rectF.set(rectF2.right + cm.M(6.0f), rectF2.top, rectF2.right + cm.M(6.0f) + M, rectF2.top + M);
        float j = xv2.j(this.c0, 0.62f, 0.38f, 1.0f, 0.0f);
        float f4 = this.B2;
        float f5 = f * f4 * j;
        if (f5 >= 0.01f) {
            float y = (1.0f - (this.C2 * 0.06f)) * y40.y(f4, 0.3f, j, 0.7f);
            canvas.save();
            canvas.scale(y, y, rectF.centerX(), rectF.centerY());
            hn0 hn0Var = this.F2;
            if (hn0Var != null) {
                hn0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.F2.setAlpha((int) (255.0f * f5));
                this.F2.draw(canvas);
            } else {
                if (this.O) {
                    i = 217;
                } else {
                    i = 235;
                }
                Paint paint = this.r;
                paint.setAlpha((int) (i * f5));
                float f6 = M / 2.0f;
                canvas.drawRoundRect(rectF, f6, f6, paint);
            }
            ((s8d) zpaVar.e).b.getClass();
            this.E2.setColorFilter(new PorterDuffColorFilter((-16777216) | this.n.getColor(), PorterDuff.Mode.SRC_IN));
            float M2 = cm.M(24.0f) / 2.0f;
            this.E2.setBounds((int) (rectF.centerX() - M2), (int) (rectF.centerY() - M2), (int) (rectF.centerX() + M2), (int) (rectF.centerY() + M2));
            this.E2.setAlpha((int) (Color.alpha(color) * f5));
            this.E2.draw(canvas);
            canvas.restore();
            float f7 = this.B2;
            if (f7 > 0.01f && f7 < 0.99f) {
                postInvalidateOnAnimation();
            }
        }
    }

    public final void l(Canvas canvas, float f, float f2, float f3, float f4, long j) {
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.u2;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(cm.O(2.0f));
        paint.setColor(-1);
        paint.setAlpha((int) (f3 * 255.0f));
        float A = cyb.A(f4, 0.3f, 0.7f, cm.O(8.5f));
        RectF rectF = this.w2;
        rectF.set(f - A, f2 - A, f + A, f2 + A);
        long j2 = j - this.n2;
        float f5 = (((float) (j2 % 1400)) / 1400.0f) * 2.0f;
        float min = Math.min(1.0f, f5);
        float B = cyb.B(min, 2.0f, 3.0f, min * min);
        float max = Math.max(0.0f, f5 - 1.0f);
        float f6 = ((float) ((j2 / 1400) % 18)) * 220.0f;
        float B2 = (cyb.B(max, 2.0f, 3.0f, max * max) * 220.0f) + f6;
        canvas.drawArc(rectF, ((((((float) (j2 % 6000)) / 6000.0f) * 360.0f) * 5.0f) + B2) % 360.0f, (((B * 220.0f) + f6) + 30.0f) - B2, false, paint);
    }

    public final float m() {
        int i;
        boolean z = this.x2;
        float M = cm.M(6.0f) + cm.M(24.0f) + cm.M(12.0f);
        if (z) {
            i = 2131744848;
        } else {
            i = 2131744849;
        }
        return this.n.measureText(on6.M0(i, null)) + M + cm.M(12.0f) + cm.M(1.0f) + cm.M(8.0f) + cm.M(14.0f) + cm.M(10.0f);
    }

    public final boolean n() {
        long uptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList = this.i1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (uptimeMillis - ((h8d) obj).c < 1520) {
                return true;
            }
        }
        return false;
    }

    public final void o(i8d i8dVar, ArrayList arrayList, int i) {
        if (arrayList != null && i < arrayList.size()) {
            float[] fArr = (float[]) arrayList.get(i);
            if (!Float.isNaN(fArr[0])) {
                float f = fArr[1] - this.m3;
                float f2 = i8dVar.e;
                float f3 = f - f2;
                i8dVar.d = fArr[0] - this.l3;
                i8dVar.e = f2 + f3;
                i8dVar.f += f3;
                i8dVar.g += f3;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j8d.onDraw(android.graphics.Canvas):void");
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
        f8d f8dVar = this.M3;
        int i2 = 3;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        removeCallbacks(f8dVar);
                        this.h0 = -1;
                        this.N0 = false;
                        invalidate();
                        return true;
                    }
                } else {
                    int i3 = this.h0;
                    if ((i3 == 2 || i3 == 3 || this.N0) && this.M0 > 0.0f) {
                        float y = motionEvent.getY() - this.K0;
                        if (!this.N0 && Math.abs(y) > this.O0) {
                            this.N0 = true;
                            this.K0 = motionEvent.getY();
                            this.L0 = this.u0;
                            this.h0 = -1;
                        }
                        if (this.N0) {
                            this.J0 = Math.max(0.0f, Math.min(this.M0, this.L0 - (motionEvent.getY() - this.K0)));
                            invalidate();
                            return true;
                        }
                    }
                    int i4 = this.h0;
                    if (i4 >= 0 && i4 != 3 && p(motionEvent.getX(), motionEvent.getY()) != this.h0) {
                        removeCallbacks(f8dVar);
                        this.h0 = -1;
                        invalidate();
                        return true;
                    }
                }
            } else {
                removeCallbacks(f8dVar);
                int i5 = this.h0;
                if (i5 == 3) {
                    i5 = 2;
                }
                this.h0 = -1;
                if (this.N0) {
                    this.N0 = false;
                    invalidate();
                    return true;
                }
                invalidate();
                if (i5 >= 0 && p(motionEvent.getX(), motionEvent.getY()) == i5) {
                    performHapticFeedback(3);
                    zpa zpaVar = this.a;
                    if (i5 == 0) {
                        zpaVar.getClass();
                        ep7.e1().edit().putBoolean("voice_field_save_text", !ep7.e1().getBoolean("voice_field_save_text", true)).apply();
                        j8d j8dVar = ((s8d) zpaVar.e).R;
                        if (j8dVar != null) {
                            j8dVar.invalidate();
                            return true;
                        }
                    } else if (i5 == 1) {
                        s8d s8dVar = (s8d) zpaVar.e;
                        c cVar = s8dVar.b;
                        zw1 zw1Var = cVar.a.H3;
                        if (zw1Var != null && zw1Var.B()) {
                            return true;
                        }
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        float f = ChatActivityEnterView.j9;
                        ArrayList N = chatActivityEnterView.E0().N();
                        if (N.isEmpty()) {
                            obj = kr3.c;
                        } else {
                            obj = N.get(0);
                        }
                        s8dVar.l(obj);
                        return true;
                    } else if (i5 == 4) {
                        s8d s8dVar2 = (s8d) zpaVar.e;
                        if (s8dVar2.R != null && !s8dVar2.n.trim().isEmpty()) {
                            c cVar2 = s8dVar2.b;
                            j8d j8dVar2 = s8dVar2.R;
                            nx9 nx9Var = new nx9(zpaVar, (byte) 29);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            l4b l4bVar = chatActivityEnterView2.e2;
                            RectF rectF = new RectF();
                            rectF.set(j8dVar2.m0);
                            if (!rectF.isEmpty() && l4bVar != null) {
                                FrameLayout frameLayout = new FrameLayout(chatActivityEnterView2.getContext());
                                l4bVar.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                                j02 j02Var = new j02(chatActivityEnterView2.getContext(), j8dVar2, (byte) 1);
                                frameLayout.addView(j02Var, new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height(), 51));
                                frameLayout.post(new rl7(cVar2, j8dVar2, frameLayout, j02Var, rectF, nx9Var, (byte) 8));
                                return true;
                            }
                        }
                    } else if (i5 == 5) {
                        s8d s8dVar3 = (s8d) zpaVar.e;
                        if (s8dVar3.o0 != null && !s8dVar3.q0) {
                            pj4.b("VoiceLive: field: back to the text before the style");
                            if (s8dVar3.p0) {
                                s8dVar3.m0 = s8dVar3.o0;
                                s8dVar3.n0 = s8dVar3.a().size();
                            } else {
                                s8dVar3.m0 = null;
                            }
                            s8dVar3.o0 = null;
                            j8d j8dVar3 = s8dVar3.R;
                            if (j8dVar3 != null) {
                                j8dVar3.setRevertShown(false);
                                s8dVar3.R.setRebuildNext(true);
                            }
                            s8dVar3.r();
                            j8d j8dVar4 = s8dVar3.R;
                            if (j8dVar4 != null) {
                                j8dVar4.setRebuildNext(false);
                                return true;
                            }
                        }
                    } else if (i5 == 6) {
                        s8d s8dVar4 = (s8d) zpaVar.e;
                        if (s8dVar4.R != null && ((b = s8dVar4.c) == 2 || b == 4)) {
                            String[] S = DictationAsr.S();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(on6.M0(2131744860, null));
                            boolean C = DictationAsr.C();
                            if (C) {
                                i = 0;
                            } else {
                                i = -1;
                            }
                            int i6 = i;
                            for (int i7 = 0; i7 < S.length; i7++) {
                                arrayList.add(ns3.t(S[i7]));
                                if (!C && i6 < 0 && DictationAsr.G(S[i7])) {
                                    i6 = i7 + 1;
                                }
                            }
                            m8d m8dVar = new m8d(s8dVar4, S, (byte) 0);
                            c cVar3 = s8dVar4.b;
                            j8d j8dVar5 = s8dVar4.R;
                            ArrayList z = s8d.z(S, C, m8dVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            l4b l4bVar2 = chatActivityEnterView3.e2;
                            RectF rectF2 = new RectF();
                            rectF2.set(j8dVar5.T1);
                            if (!rectF2.isEmpty() && l4bVar2 != null) {
                                FrameLayout frameLayout2 = new FrameLayout(chatActivityEnterView3.getContext());
                                l4bVar2.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
                                j02 j02Var2 = new j02(chatActivityEnterView3.getContext(), j8dVar5, (byte) 0);
                                frameLayout2.addView(j02Var2, new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height(), 51));
                                frameLayout2.post(new i02(cVar3, j8dVar5, frameLayout2, j02Var2, rectF2, arrayList, z, i6, m8dVar));
                                return true;
                            }
                        }
                    } else if (i5 == 7) {
                        s8d s8dVar5 = (s8d) zpaVar.e;
                        c cVar4 = s8dVar5.b;
                        byte b2 = s8dVar5.c;
                        if (b2 == 4) {
                            s8dVar5.v();
                            zw1 zw1Var2 = cVar4.a.H3;
                            if (zw1Var2 != null) {
                                zw1Var2.presentFragment(new k6b());
                                return true;
                            }
                        } else if (b2 == 2) {
                            cVar4.e();
                            cm.g3(new k8d(s8dVar5, (byte) 3), 300L);
                            return true;
                        }
                    } else if (i5 == 8) {
                        s8d s8dVar6 = (s8d) zpaVar.e;
                        String trim = s8dVar6.n.trim();
                        if (!trim.isEmpty()) {
                            pj4.b("VoiceLive: field: send " + trim.length() + " chars as text");
                            s8dVar6.j("field send", true);
                            ChatActivityEnterView chatActivityEnterView4 = s8dVar6.b.a;
                            float f2 = ChatActivityEnterView.j9;
                            chatActivityEnterView4.j3(trim, new ox1(chatActivityEnterView4, (byte) 22));
                            return true;
                        }
                    } else {
                        s8d s8dVar7 = (s8d) zpaVar.e;
                        c cVar5 = s8dVar7.b;
                        if (s8dVar7.R != null && s8dVar7.c != 0) {
                            ChatActivityEnterView chatActivityEnterView5 = cVar5.a;
                            ChatActivityEnterView chatActivityEnterView6 = cVar5.a;
                            l4b l4bVar3 = chatActivityEnterView5.e2;
                            if (l4bVar3 != null) {
                                n7 n7Var = s8dVar7.e0;
                                if (n7Var != null) {
                                    n7Var.requestFocus();
                                    cm.H3(s8dVar7.e0);
                                    return true;
                                }
                                f6c f6cVar = chatActivityEnterView5.N4;
                                n7 n7Var2 = new n7((byte) 10, s8dVar7.a, s8dVar7);
                                n7Var2.setBackground(null);
                                n7Var2.setPadding(0, 0, 0, 0);
                                n7Var2.setIncludeFontPadding(false);
                                yz1 yz1Var = chatActivityEnterView6.I0;
                                if (yz1Var != null) {
                                    M = yz1Var.getTextSize();
                                } else {
                                    M = cm.M(18.0f);
                                }
                                n7Var2.setTextSize(0, M);
                                n7Var2.setTextColor(j6c.u0(j6c.Fe, f6cVar));
                                int i8 = j6c.He;
                                float f3 = ChatActivityEnterView.j9;
                                n7Var2.setCursorColor(chatActivityEnterView6.L0(i8) | (-16777216));
                                m7c.C(n7Var2, j6c.fg, f6cVar);
                                m7c.l(n7Var2, 36, j6c.gg, f6cVar);
                                n7Var2.setCursorSize(cm.M(20.0f));
                                n7Var2.setCursorWidth(2.0f);
                                n7Var2.setGravity(51);
                                n7Var2.setVerticalFadingEdgeEnabled(true);
                                n7Var2.setFadingEdgeLength(cm.M(18.0f));
                                n7Var2.setInputType(147457);
                                n7Var2.setImeOptions(268435456);
                                n7Var2.setText(s8dVar7.n);
                                n7Var2.setSelection(n7Var2.length());
                                int size = s8dVar7.a().size();
                                s8dVar7.j0 = size;
                                s8dVar7.f0 = size;
                                s8dVar7.g0 = n7Var2.length();
                                s8dVar7.i0 = "";
                                n7Var2.addTextChangedListener(new xr6(s8dVar7, (byte) 26));
                                if (s8dVar7.R.getParent() == l4bVar3) {
                                    childCount = l4bVar3.indexOfChild(s8dVar7.R) + 1;
                                } else {
                                    childCount = l4bVar3.getChildCount();
                                }
                                l4bVar3.addView(n7Var2, childCount, new FrameLayout.LayoutParams(1, 1, 51));
                                s8dVar7.e0 = n7Var2;
                                n7Var2.requestFocus();
                                cm.g3(new gyc(s8dVar7, n7Var2, (byte) 24), 50L);
                                StringBuilder sb = new StringBuilder("VoiceLive: field: editing in place (");
                                sb.append(s8dVar7.n.length());
                                sb.append(" chars, recording ");
                                if (s8dVar7.c == 2) {
                                    str = "on";
                                } else {
                                    str = "paused";
                                }
                                sb.append(str);
                                sb.append(")");
                                pj4.b(sb.toString());
                                s8dVar7.R.invalidate();
                            }
                        }
                    }
                }
            }
            return true;
        }
        this.N0 = false;
        int p = p(motionEvent.getX(), motionEvent.getY());
        this.h0 = p;
        if (p >= 0) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            this.K0 = motionEvent.getY();
            this.L0 = this.u0;
            int i9 = this.h0;
            if (i9 == 2 && !this.V) {
                this.h0 = 3;
            } else {
                i2 = i9;
            }
            if (i2 == 8 && this.V) {
                postDelayed(f8dVar, ViewConfiguration.getLongPressTimeout());
            }
            invalidate();
            return true;
        }
        return false;
    }

    public final int p(float f, float f2) {
        if (this.T && this.b0 >= 0.6f && this.L3 <= 0.3f) {
            float M = cm.M(6.0f);
            if (this.L1 > 0.7f) {
                RectF rectF = this.U1;
                if (!rectF.isEmpty() && f >= rectF.left - M && f < rectF.right + cm.M(4.0f) && f2 >= rectF.top - M && f2 <= rectF.bottom + M) {
                    return 7;
                }
                if (!this.V) {
                    RectF rectF2 = this.T1;
                    if (!rectF2.isEmpty() && !this.S1 && f >= rectF2.left - cm.M(4.0f) && f < rectF2.right + cm.M(4.0f) && f2 >= rectF2.top - M && f2 <= rectF2.bottom + M) {
                        return 6;
                    }
                }
                if (this.P1 > 0.7f && !this.x2 && !this.O3) {
                    RectF rectF3 = this.V1;
                    if (!rectF3.isEmpty() && f >= rectF3.left - cm.M(4.0f) && f <= rectF3.right + M && f2 >= rectF3.top - M && f2 <= rectF3.bottom + M) {
                        return 8;
                    }
                }
            }
            if (this.c0 > 0.7f && this.W0 > 0.7f && !this.x2) {
                RectF rectF4 = this.n0;
                if (!rectF4.isEmpty() && f >= rectF4.left - M && f <= rectF4.right + M && f2 >= rectF4.top - M && f2 <= rectF4.bottom + M) {
                    return 0;
                }
            }
            RectF rectF5 = this.D2;
            if (!rectF5.isEmpty() && this.B2 > 0.7f && f >= rectF5.left - M && f <= rectF5.right + M && f2 >= rectF5.top - M && f2 <= rectF5.bottom + M) {
                return 5;
            }
            boolean z = this.x2;
            RectF rectF6 = this.m0;
            if (!z || rectF6.isEmpty() || !rectF6.contains(f, f2)) {
                if (this.c0 > 0.7f && !rectF6.isEmpty() && f >= rectF6.left - M && f <= rectF6.right + M && f2 >= rectF6.top - M && f2 <= rectF6.bottom + M) {
                    if (f >= this.B1) {
                        return 4;
                    }
                    return 1;
                } else if (this.l0.contains(f, f2)) {
                    return 2;
                } else {
                    return -1;
                }
            }
            return -1;
        }
        return -1;
    }

    public final boolean q(i8d i8dVar) {
        i8d i8dVar2;
        ArrayList arrayList = this.S2;
        int indexOf = arrayList.indexOf(i8dVar) + 1;
        if (indexOf < arrayList.size()) {
            i8dVar2 = (i8d) arrayList.get(indexOf);
        } else {
            i8dVar2 = null;
        }
        if (i8dVar2 == null || !i8dVar2.b || Math.abs(i8dVar2.f - i8dVar.f) >= 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean r(i8d i8dVar) {
        i8d i8dVar2;
        ArrayList arrayList = this.S2;
        int indexOf = arrayList.indexOf(i8dVar);
        if (indexOf > 0) {
            i8dVar2 = (i8d) arrayList.get(indexOf - 1);
        } else {
            i8dVar2 = null;
        }
        if (i8dVar2 == null || !i8dVar2.b || Math.abs(i8dVar2.f - i8dVar.f) >= 1.0f) {
            return true;
        }
        return false;
    }

    public final float s() {
        float f = this.Q1;
        if (f <= 0.0f) {
            String str = this.K1;
            if (str == null) {
                str = this.F1;
            }
            f = this.n.measureText(str);
        }
        return cm.M(6.0f) + cm.M(18.0f) + cm.M(12.0f) + f + cm.M(8.0f) + cm.M(8.0f) + cm.M(13.0f);
    }

    public void setBusy(boolean z) {
        if (this.x2 == z) {
            return;
        }
        this.x2 = z;
        if (z) {
            this.z2 = SystemClock.uptimeMillis();
        }
        invalidate();
    }

    public void setDetected(String[] strArr) {
        this.j2 = strArr;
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
        this.G1 = charSequence2;
        if (charSequence2 != null && charSequence2.endsWith(")")) {
            i = this.G1.lastIndexOf(" (");
        } else {
            i = -1;
        }
        if (i > 0) {
            str = this.G1.substring(0, i);
        }
        this.J1 = str;
        this.K1 = this.G1;
        invalidate();
    }

    public void setLanguageMenuUp(boolean z) {
        if (this.r1 == z) {
            return;
        }
        this.r1 = z;
        invalidate();
    }

    public void setLanguagePillAlpha(float f) {
        if (this.p1 == f) {
            return;
        }
        this.p1 = f;
        invalidate();
    }

    public void setLanguagePillHidden(boolean z) {
        this.S1 = z;
        invalidate();
    }

    public void setLevel(float f) {
        this.W = Math.max(0.0f, Math.min(1.0f, f));
    }

    public void setListening(boolean z) {
        this.U = z;
        invalidate();
    }

    public void setPaused(boolean z) {
        if (this.V != z) {
            this.F0 = SystemClock.uptimeMillis();
        }
        this.V = z;
        invalidate();
    }

    public void setPillAlpha(float f) {
        if (this.q1 == f) {
            return;
        }
        this.q1 = f;
        invalidate();
    }

    public void setPillHidden(boolean z) {
        this.C1 = z;
        invalidate();
    }

    public void setPlaceholder(String str) {
        if (Objects.equals(str, this.H1)) {
            return;
        }
        this.H1 = str;
        if (str == null) {
            str = on6.M0(2131744837, null);
        }
        ty tyVar = this.I1;
        if (tyVar == null) {
            ty tyVar2 = new ty(this, this.e.getTextSize());
            this.I1 = tyVar2;
            tyVar2.i(str, false);
        } else {
            tyVar.i(str, true);
        }
        invalidate();
    }

    public void setRebuildNext(boolean z) {
        this.Z2 = z;
    }

    public void setRevertShown(boolean z) {
        this.y2 = z;
        invalidate();
    }

    public final void u(boolean r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j8d.u(boolean, float):void");
    }

    public final void v(android.text.StaticLayout r14, android.text.StaticLayout r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j8d.v(android.text.StaticLayout, android.text.StaticLayout):void");
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.J && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w(Canvas canvas, long j, float f, float f2, float f3, float f4, float f5) {
        float f6;
        edb edbVar;
        float f7 = ((float) (j - this.c3)) / 1000.0f;
        float x = x(f7);
        float x2 = x(f7 - 0.06f);
        float M = cm.M(22.0f);
        float f8 = -cm.M(8.0f);
        float M2 = cm.M(8.0f) + this.S0.getWidth();
        float f9 = -cm.M(40.0f);
        float M3 = cm.M(40.0f) + this.S0.getHeight();
        canvas.save();
        canvas.translate(f, f2);
        int saveLayer = canvas.saveLayer(f8, f9, M2, M3, null);
        int i = (int) (255.0f * f3);
        this.d.setAlpha(i);
        this.S0.draw(canvas);
        y(this.G3, x2 - cm.M(48.0f), x2);
        LinearGradient linearGradient = this.G3;
        Paint paint = this.D3;
        paint.setShader(linearGradient);
        canvas.drawRect(f8, f9, M2, M3, paint);
        y(this.F3, x2 - M, x2);
        LinearGradient linearGradient2 = this.F3;
        Paint paint2 = this.C3;
        paint2.setShader(linearGradient2);
        canvas.drawRect(f8, f9, M2, M3, paint2);
        canvas.restoreToCount(saveLayer);
        canvas.restore();
        if (this.p3 != null && x - M < this.g3) {
            canvas.save();
            canvas.translate(this.h3, this.i3);
            float max = Math.max(M2, this.p3.getWidth());
            f6 = 2.0f;
            int saveLayer2 = canvas.saveLayer(f8, this.j3 - cm.M(2.0f), max, this.j3 + this.k3 + cm.M(2.0f), null);
            Paint paint3 = this.B3;
            paint3.setAlpha(i);
            canvas.drawBitmap(this.p3, -this.w3, -this.x3, paint3);
            y(this.E3, x, M + x);
            paint2.setShader(this.E3);
            canvas.drawRect(f8, f9, max, Math.max(M3, cm.M(40.0f) + this.p3.getHeight()), paint2);
            canvas.restoreToCount(saveLayer2);
            canvas.restore();
        } else {
            f6 = 2.0f;
        }
        float f10 = cm.p;
        long j2 = this.d3;
        float max2 = Math.max(0.05f, ((float) Math.min(j2, j2 - (j - this.c3))) / 1000.0f);
        while (true) {
            int i2 = this.u3;
            int i3 = this.s3;
            edbVar = this.Y2;
            if (i2 >= i3) {
                break;
            }
            float[] fArr = this.q3;
            int i4 = i2 * 3;
            if (fArr[i4 + 2] > x) {
                break;
            }
            edbVar.h(this.h3 + fArr[i4], this.i3 + fArr[i4 + 1], ((edbVar.d() * 34.0f) + 10.0f) * f10, (-((edbVar.d() * 20.0f) + 6.0f)) * f10, Math.min(max2, (edbVar.d() * 0.3f) + 0.26f), 0.0f);
            this.u3++;
        }
        float f11 = f4 - f2;
        while (true) {
            int i5 = this.v3;
            if (i5 >= this.t3) {
                break;
            }
            float[] fArr2 = this.r3;
            int i6 = i5 * 3;
            if (fArr2[i6 + 2] > x) {
                break;
            }
            this.v3 = i5 + 1;
            float f12 = fArr2[i6 + 1];
            if (f12 >= f11 - cm.M(f6) && f12 <= f11 + f5 + cm.M(f6)) {
                float f13 = f + this.r3[i6];
                float f14 = f2 + f12;
                edbVar.i((((edbVar.d() * 16.0f) + 6.0f) * f10) + f13, ((edbVar.d() - 0.5f) * 14.0f * f10) + f14, f13, f14, Math.min(max2, (edbVar.d() * 0.08f) + 0.099999994f));
            }
        }
        if (f7 * 1000.0f >= ((float) this.d3)) {
            this.a3 = false;
            Bitmap bitmap = this.p3;
            if (bitmap != null) {
                bitmap.recycle();
                this.p3 = null;
            }
        }
    }

    public final float x(float f) {
        float interpolation = b4.getInterpolation(Math.max(0.0f, Math.min(1.0f, (f * 1000.0f) / (((float) this.d3) - 60.0f))));
        float f2 = this.f3;
        return nk4.z(this.g3, f2, interpolation, f2);
    }

    public final void y(LinearGradient linearGradient, float f, float f2) {
        float f3 = f / 1.3453624f;
        Matrix matrix = this.H3;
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
        int max = Math.max(1, Math.round(cm.p * 0.8f));
        int i2 = 0;
        for (int i3 = 0; i3 < height; i3 += max) {
            if (z) {
                float f2 = i3;
                float f3 = this.j3;
                float f4 = max;
                if (f2 >= f3 - f4) {
                    if (f2 > f3 + this.k3 + f4) {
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
            fArr = this.q3;
        } else {
            fArr = this.r3;
        }
        if (fArr.length < min) {
            fArr = new float[min];
        }
        int i5 = 0;
        for (int i6 = 0; i6 < height; i6 += max) {
            if (z) {
                float f5 = i6;
                float f6 = this.j3;
                float f7 = max;
                if (f5 >= f6 - f7) {
                    if (f5 > f6 + this.k3 + f7) {
                    }
                }
            }
            for (int i7 = 0; i7 < width; i7 += max) {
                if ((iArr[(i6 * width) + i7] >>> 24) > 90) {
                    edb edbVar = this.Y2;
                    if (edbVar.d() <= f) {
                        int i8 = i5 + 1;
                        if (i8 * 3 <= fArr.length) {
                            float f8 = max;
                            float d = ((edbVar.d() - 0.5f) * f8) + i7;
                            float d2 = ((edbVar.d() - 0.5f) * f8) + i6;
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
        Arrays.sort(numArr, new nr3(fArr, (byte) 4));
        float[] copyOf = Arrays.copyOf(fArr, i5 * 3);
        for (int i11 = 0; i11 < i5; i11++) {
            int i12 = i11 * 3;
            int intValue = numArr[i11].intValue() * 3;
            fArr[i12] = copyOf[intValue];
            fArr[i12 + 1] = copyOf[intValue + 1];
            fArr[i12 + 2] = copyOf[intValue + 2];
        }
        if (z) {
            this.q3 = fArr;
            return i5;
        }
        this.r3 = fArr;
        return i5;
    }
}
