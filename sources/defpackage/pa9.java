package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.widget.OverScroller;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
public final class pa9 extends View {
    public static int[] L9;
    public static int[] M9;
    public static int[] N9;
    public static String R9;
    public static z89 S9;
    public static volatile byte[] V9;
    public static int W9;
    public static int X9;
    public static int Y9;
    public boolean A0;
    public long A1;
    public String A2;
    public final double[] A3;
    public float A4;
    public final float[] A5;
    public float A6;
    public float A7;
    public LinearGradient[] A8;
    public int A9;
    public boolean B0;
    public boolean B1;
    public String B2;
    public final double[] B3;
    public final long[] B4;
    public final float[] B5;
    public boolean B6;
    public float B7;
    public int[] B8;
    public final Paint B9;
    public boolean C0;
    public final HashMap C1;
    public String C2;
    public final double[] C3;
    public final float[] C4;
    public final float[] C5;
    public Object C6;
    public long C7;
    public final jw9 C8;
    private final Path C9;
    public long D0;
    public final Paint D1;
    public final TextPaint D2;
    public int D3;
    public final float[] D4;
    public final float[] D5;
    public float D6;
    public final RectF D7;
    public int D8;
    public final float[] D9;
    public boolean E0;
    public final Paint E1;
    public StaticLayout E2;
    public int E3;
    public final float[] E4;
    public final float[] E5;
    public int E6;
    public long E7;
    public int E8;
    public final float[] E9;
    public float F0;
    public final Paint F1;
    public StaticLayout F2;
    public float F3;
    public final float[] F4;
    public final float[] F5;
    public int F6;
    public float F7;
    public float F8;
    public final long[] F9;
    public float G0;
    public final TextPaint G1;
    public String G2;
    public float G3;
    public final long[] G4;
    public final float[] G5;
    public final SparseIntArray G6;
    public float G7;
    public float G8;
    public final long[] G9;
    public final long H;
    public float H0;
    public final TextPaint H1;
    public int H2;
    public float H3;
    public final boolean[] H4;
    public final float[] H5;
    public int H6;
    public float H7;
    public final RectF[] H8;
    public final float[] H9;
    public final Matrix I;
    public long I0;
    private final Path I1;
    public float I2;
    public boolean I3;
    public final Paint I4;
    public final float[] I5;
    public boolean I6;
    public final RectF I7;
    public long I8;
    public final float[] I9;
    public ma9 J;
    public boolean J0;
    private final Path J1;
    public String J2;
    public Bitmap J3;
    public final float J4;
    public final boolean[] J5;
    public boolean J6;
    public final LinearGradient J7;
    public long J8;
    public final Rect[] J9;
    public ma9 K;
    public float K0;
    public final RectF K1;
    public int K2;
    public int[] K3;
    public final Paint K4;
    public int K5;
    public int K6;
    public final Paint K7;
    public float K8;
    public long L;
    public final TextPaint L0;
    public Object L1;
    public boolean L2;
    public final Paint L3;
    public final Paint L4;
    public final LinearGradient L5;
    public final SweepGradient[] L6;
    public final Matrix L7;
    public float L8;
    public final ArrayList M;
    public String M0;
    public Object M1;
    public float M2;
    public final RectF M3;
    public final RectF M4;
    public final Paint M5;
    public float M6;
    public final RectF[] M7;
    public float M8;
    public final HashMap N;
    public String N0;
    public int N1;
    public float N2;
    public boolean N3;
    public final float[] N4;
    private final Path N5;
    public float N6;
    public float N7;
    public float N8;
    public float O;
    public boolean O0;
    public final Drawable O1;
    public float O2;
    public float O3;
    public final float[] O4;
    public final TextPaint O5;
    public float O6;
    public float O7;
    public float O8;
    public float P;
    public final uo P0;
    public final Drawable P1;
    public long P2;
    public float P3;
    public final float[] P4;
    public Drawable P5;
    public float P6;
    public boolean P7;
    public float P8;
    public float Q;
    public final float[] Q0;
    public final Drawable Q1;
    public long Q2;
    public float Q3;
    public final float[] Q4;
    public StaticLayout Q5;
    public float Q6;
    public int Q7;
    public float Q8;
    public float R;
    public final float[] R0;
    public final Drawable R1;
    public boolean R2;
    public float R3;
    public final float[] R4;
    public int R5;
    public float R6;
    public final RectF R7;
    private final Path R8;
    public float S;
    public final float[] S0;
    public final Drawable S1;
    public long S2;
    public float S3;
    public final long[] S4;
    public final RectF S5;
    public float S6;
    public final HashMap S7;
    public final RectF S8;
    public float T;
    public final float[] T0;
    public final Drawable T1;
    public float T2;
    public float T3;
    public int T4;
    public final RectF T5;
    public float T6;
    public final HashMap T7;
    public final RectF T8;
    public float U;
    public final float[] U0;
    public final Drawable U1;
    public float U2;
    public float U3;
    public float U4;
    private final Path U5;
    public boolean U6;
    public int U7;
    public final RectF U8;
    public boolean V;
    public final float[] V0;
    public final Drawable V1;
    public float V2;
    public final la9 V3;
    public float V4;
    public final float[] V5;
    public long V6;
    public int V7;
    public long V8;
    public boolean W;
    public final float[] W0;
    public final Drawable W1;
    public long W2;
    public float W3;
    public final Paint W4;
    public float W5;
    public SensorManager W6;
    public float W7;
    public boolean W8;
    public final float[] X0;
    public final Drawable X1;
    public long X2;
    public float X3;
    public final Paint X4;
    public final Matrix X5;
    public final ka9 X6;
    public float X7;
    public Bitmap X8;
    public final float[] Y0;
    public final qa9 Y1;
    public String Y2;
    public float Y3;
    public final RectF Y4;
    public final Matrix Y5;
    public float Y6;
    public int Y7;
    public Bitmap Y8;
    public final float[] Z0;
    public final Paint Z1;
    public float Z2;
    public float Z3;
    public float Z4;
    public final LinearGradient Z5;
    public float Z6;
    public int Z7;
    public final Paint Z8;
    public boolean a;
    public boolean a0;
    public final float[] a1;
    public final String a2;
    public long a3;
    private final Path a4;
    public float a5;
    public final LongSparseArray a6;
    public float a7;
    public long a8;
    public final Paint a9;
    public final int b;
    public boolean b0;
    public final float[] b1;
    public final ff0 b2;
    public Bitmap b3;
    public Bitmap b4;
    public boolean b5;
    private final Path b6;
    public float b7;
    public long b8;
    public final RectF b9;
    public final h39 c;
    public long c0;
    public final float[] c1;
    public final ic9 c2;
    public final Paint c3;
    public Bitmap c4;
    public boolean c5;
    public boolean c6;
    public long c7;
    public long c8;
    public int c9;
    public String d;
    public long d0;
    public final float[] d1;
    public final Paint d2;
    public boolean d3;
    public float d4;
    public float d5;
    public final RectF d6;
    public long d7;
    public final float d8;
    public String d9;
    public String e;
    public float e0;
    public final byte[] e1;
    public boolean e2;
    public int e3;
    public float e4;
    public boolean e5;
    public final RectF e6;
    public boolean e7;
    public int e8;
    public boolean e9;
    public String f;
    public float f0;
    public final boolean[] f1;
    public int f2;
    public boolean f3;
    public float f4;
    public Bitmap f5;
    public final RectF f6;
    public final Matrix f7;
    public long f8;
    public int f9;
    public float g0;
    public int g1;
    public int g2;
    public long g3;
    public final Paint g4;
    public int[] g5;
    public final LinearGradient g6;
    private final Path g7;
    public long g8;
    public long g9;
    public boolean h;
    public float h0;
    public boolean h1;
    public final HashMap h2;
    public float h3;
    public final int[] h4;
    public int h5;
    public final LinearGradient h6;
    public final RectF h7;
    public float h8;
    public ic9 h9;
    public float i0;
    public final Random i1;
    public Runnable i2;
    public Bitmap i3;
    public final int[] i4;
    public final Paint i5;
    public final Matrix i6;
    private final Path i7;
    public final RectF i8;
    public ic9 i9;
    public float j0;
    public float j1;
    public boolean j2;
    public Bitmap j3;
    public final float[] j4;
    public final Rect j5;
    public final Paint j6;
    private final Path j7;
    public final TextPaint j8;
    public ic9 j9;
    public float k0;
    public float k1;
    public boolean k2;
    public BitmapShader k3;
    public final float[] k4;
    public final RectF k5;
    public float k6;
    public int k7;
    public final TextPaint k8;
    public Object k9;
    public float l0;
    public int l1;
    public Bitmap l2;
    public final Paint l3;
    public final float[] l4;
    public final int[] l5;
    public long l6;
    public final RectF l7;
    public final TextPaint l8;
    public float l9;
    public float m0;
    public float m1;
    public final int[] m2;
    public final Paint m3;
    public final float[] m4;
    public final float[] m5;
    public long m6;
    public final Matrix m7;
    public TextPaint m8;
    public String m9;
    public na9 n;
    public float n0;
    public float n1;
    public y6b n2;
    public final Matrix n3;
    public int n4;
    public final float[] n5;
    public boolean n6;
    public final SparseArray n7;
    public final TextPaint n8;
    public long n9;
    public VelocityTracker o0;
    public float o1;
    public final lx2 o2;
    public final RectF o3;
    public float[] o4;
    public final float[] o5;
    public boolean o6;
    public final Drawable[] o7;
    public StaticLayout o8;
    public float o9;
    public float p0;
    public float p1;
    public final ia9 p2;
    public float p3;
    public float[] p4;
    public final float[] p5;
    public int p6;
    public final RectF p7;
    public int p8;
    public boolean p9;
    public float q0;
    public String q1;
    public boolean q2;
    public boolean q3;
    public float[] q4;
    public final float[] q5;
    public int q6;
    public final RectF q7;
    public boolean q8;
    public float q9;
    public na9 r;
    public float r0;
    public int r1;
    public long r2;
    public boolean r3;
    public int r4;
    public final boolean[] r5;
    public int r6;
    public final RectF r7;
    public final String r8;
    public float r9;
    public float s;
    public float s0;
    public String s1;
    public long s2;
    public byte s3;
    public int s4;
    public int s5;
    public float s6;
    public final RectF s7;
    public final String s8;
    public float s9;
    public float t0;
    public String t1;
    public long t2;
    public final float[] t3;
    public PorterDuffColorFilter t4;
    public float t5;
    public float t6;
    public final RectF t7;
    public cn t8;
    public final OverScroller t9;
    public int u0;
    public final RectF u1;
    public float u2;
    public final float[] u3;
    public int u4;
    public float u5;
    public float u6;
    public boolean u7;
    public ic9 u8;
    public final ViewConfiguration u9;
    public long v0;
    public boolean v1;
    public long v2;
    public final int[] v3;
    public float v4;
    public StaticLayout v5;
    public float v6;
    public boolean v7;
    public long v8;
    public VelocityTracker v9;
    public long w;
    public final a99 w0;
    public float w1;
    public final RectF w2;
    public final int[] w3;
    public float w4;
    public boolean w5;
    public final float[] w6;
    public float w7;
    public boolean w8;
    public boolean w9;
    public float x;
    public z89 x0;
    public float x1;
    public boolean x2;
    public final float[] x3;
    public float x4;
    public final float[] x5;
    public final Paint x6;
    public float x7;
    public yac x8;
    public boolean x9;
    public float y;
    public z89 y0;
    public long y1;
    public float y2;
    public final float[] y3;
    public float y4;
    public final float[] y5;
    public float y6;
    public long y7;
    public TLRPC.Document y8;
    public final ia9 y9;
    public boolean z0;
    public final ArrayList z1;
    public String z2;
    public float z3;
    public float z4;
    public final float[] z5;
    public boolean z6;
    public boolean z7;
    public long z8;
    public final RippleDrawable[] z9;
    public static final String[] K9 = {"❤️", "🔥", "🎉", "😎", "🚀", "💎", "💙", "✨", "⭐", "🍀", "🐸", "🦄", "🌈", "🍕", "👻", "🍒", "🌸", "⚡", "🏆", "🎁", "👀", "😍", "🥳", "🤩", "🐱", "🐶", "🦋", "🌙", "☀️", "🍓", "🍩", "🎈", "🎮", "🎧", "💜", "🌊"};
    public static int O9 = w41.c("Black");
    public static int P9 = w41.c("Neon Blue");
    public static final int Q9 = nm.M(70.0f);
    public static final float T9 = 0.309017f;
    public static final float U9 = 0.95105654f;
    public static final i63 Z9 = new i63(0.16d, 1.0d, 0.3d, 1.0d);

    public pa9(Context context, int i, String str, String str2, boolean z, h39 h39Var) {
        super(context);
        z89 c;
        this.a = true;
        this.s = 1.0f;
        this.H = AnimationUtils.currentAnimationTimeMillis();
        this.I = new Matrix();
        this.J = new ma9();
        this.M = new ArrayList();
        this.N = new HashMap();
        Paint paint = new Paint(3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        paint.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.Q = -1.0f;
        this.w0 = new a99();
        this.A0 = true;
        this.B0 = true;
        this.H0 = 0.0f;
        this.K0 = 1.0f;
        this.L0 = new TextPaint(1);
        this.M0 = "";
        this.N0 = "";
        this.Q0 = new float[320];
        this.R0 = new float[320];
        this.S0 = new float[320];
        this.T0 = new float[320];
        this.U0 = new float[320];
        this.V0 = new float[320];
        this.W0 = new float[320];
        this.X0 = new float[320];
        this.Y0 = new float[320];
        this.Z0 = new float[320];
        this.a1 = new float[320];
        this.b1 = new float[320];
        this.c1 = new float[320];
        this.d1 = new float[320];
        this.e1 = new byte[320];
        this.f1 = new boolean[320];
        this.i1 = new Random();
        this.l1 = 0;
        this.u1 = new RectF();
        this.z1 = new ArrayList();
        this.C1 = new HashMap();
        this.D1 = new Paint(1);
        this.E1 = new Paint(1);
        this.F1 = new Paint(1);
        this.G1 = new TextPaint(1);
        this.H1 = new TextPaint(1);
        this.I1 = new Path();
        this.J1 = new Path();
        this.K1 = new RectF();
        this.N1 = -1;
        this.Z1 = new Paint(1);
        this.a2 = fj6.M0(2131746001, null);
        this.d2 = new Paint(1);
        this.f2 = 1;
        this.h2 = new HashMap();
        this.m2 = new int[3];
        this.o2 = new lx2(this, (byte) 4);
        this.p2 = new Runnable(this) {
            public final pa9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                TLRPC.Document document;
                int lastIndexOf;
                int M;
                byte b = r2;
                pa9 pa9Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = pa9Var.z1;
                        for (int i2 = 0; i2 < Math.min(arrayList.size(), 9); i2++) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i2);
                            ArrayList<xrc> arrayList2 = tL_starGiftUnique.attributes;
                            int size = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size) {
                                xrc xrcVar = arrayList2.get(i3);
                                i3++;
                                xrc xrcVar2 = xrcVar;
                                if ((xrcVar2 instanceof lsc) && (document = ((lsc) xrcVar2).document) != null) {
                                    pa9Var.g0(tL_starGiftUnique.id, document);
                                }
                            }
                            pa9Var.l1(tL_starGiftUnique);
                        }
                        return;
                    default:
                        ArrayList arrayList3 = pa9Var.M;
                        if (pa9Var.j1 >= 0.5f && pa9Var.l1 == 1 && !pa9Var.x9) {
                            float f = pa9Var.q9;
                            float f2 = pa9Var.r9;
                            float width = (pa9Var.getWidth() - nm.M(28.0f)) / 6.0f;
                            RectF rectF = pa9Var.D7;
                            float M2 = (pa9Var.n1 + f2) - (rectF.top + nm.M(16.0f));
                            int i4 = -1;
                            if (M2 >= 0.0f && f >= nm.M(14.0f) && f2 >= rectF.top + nm.M(8.0f) && (M = (((int) (M2 / width)) * 6) + ((int) ((f - nm.M(14.0f)) / width))) >= 0 && M < 36) {
                                i4 = M;
                            }
                            if (i4 >= 0) {
                                String[] strArr = pa9.K9;
                                if (arrayList3.contains(strArr[i4]) && (lastIndexOf = arrayList3.lastIndexOf(strArr[i4])) >= 0) {
                                    arrayList3.remove(lastIndexOf);
                                    pa9Var.c();
                                    pa9Var.i0();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.u2 = 1.0f;
        this.w2 = new RectF();
        TextPaint textPaint = new TextPaint(1);
        this.D2 = textPaint;
        textPaint.setTypeface(nm.o());
        this.K2 = -1;
        this.O2 = -1.0f;
        this.V2 = -1.0f;
        this.X2 = -1L;
        this.Y2 = "";
        this.Z2 = -1.0f;
        this.c3 = new Paint(3);
        this.h3 = 1.0f;
        this.l3 = new Paint(2);
        this.m3 = new Paint(3);
        this.n3 = new Matrix();
        this.o3 = new RectF();
        this.t3 = new float[14];
        this.u3 = new float[14];
        this.v3 = new int[7];
        this.w3 = new int[7];
        this.x3 = new float[15];
        this.y3 = new float[15];
        this.z3 = -1.0f;
        this.A3 = new double[3];
        this.B3 = new double[3];
        this.C3 = new double[3];
        this.D3 = nm.m;
        this.E3 = nm.n;
        this.L3 = new Paint(2);
        this.M3 = new RectF();
        this.Q3 = 5.0f;
        this.R3 = -0.7071f;
        this.S3 = 0.7071f;
        this.V3 = new la9();
        this.X3 = 1.0f;
        this.Y3 = -1.0f;
        this.a4 = new Path();
        this.d4 = -1.0f;
        this.e4 = -1.0f;
        this.f4 = -1.0f;
        Paint paint2 = new Paint(2);
        this.g4 = paint2;
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode2));
        this.h4 = new int[1024];
        this.i4 = new int[1024];
        this.j4 = new float[1024];
        this.k4 = new float[1024];
        this.l4 = new float[1024];
        this.m4 = new float[1024];
        this.s4 = -1;
        this.u4 = -1;
        this.B4 = new long[2048];
        this.C4 = new float[2048];
        this.D4 = new float[2048];
        this.E4 = new float[2048];
        this.F4 = new float[2048];
        this.G4 = new long[2048];
        this.H4 = new boolean[2048];
        Paint paint3 = new Paint(2);
        this.I4 = paint3;
        paint3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.J4 = (float) Math.random();
        this.K4 = new Paint(2);
        this.L4 = new Paint(2);
        this.M4 = new RectF();
        this.N4 = new float[96];
        this.O4 = new float[96];
        this.P4 = new float[96];
        this.Q4 = new float[96];
        this.R4 = new float[96];
        this.S4 = new long[96];
        this.W4 = new Paint(2);
        Paint paint4 = new Paint(2);
        this.X4 = paint4;
        paint4.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.Y4 = new RectF();
        this.Z4 = 1.0f;
        this.a5 = 1.0f;
        this.c5 = true;
        this.d5 = 1.0f;
        this.i5 = new Paint(2);
        this.j5 = new Rect();
        this.k5 = new RectF();
        this.l5 = new int[4];
        this.m5 = new float[4];
        this.n5 = new float[4];
        this.o5 = new float[240];
        this.p5 = new float[240];
        this.q5 = new float[240];
        this.r5 = new boolean[240];
        this.x5 = new float[240];
        this.y5 = new float[240];
        this.z5 = new float[240];
        this.A5 = new float[240];
        this.B5 = new float[240];
        this.C5 = new float[240];
        this.D5 = new float[240];
        this.E5 = new float[240];
        this.F5 = new float[240];
        this.G5 = new float[240];
        this.H5 = new float[240];
        this.I5 = new float[240];
        this.J5 = new boolean[240];
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -16777216, 0, tileMode);
        this.L5 = linearGradient;
        Paint paint5 = new Paint(1);
        this.M5 = paint5;
        paint5.setShader(linearGradient);
        paint5.setXfermode(new PorterDuffXfermode(mode2));
        this.N5 = new Path();
        this.O5 = new TextPaint(65);
        this.S5 = new RectF();
        this.T5 = new RectF();
        this.U5 = new Path();
        this.V5 = new float[7];
        this.X5 = new Matrix();
        this.Y5 = new Matrix();
        this.Z5 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, -1, 16777215}, new float[]{0.0f, 0.88f, 1.0f}, tileMode);
        this.a6 = new LongSparseArray();
        this.b6 = new Path();
        this.d6 = new RectF();
        this.e6 = new RectF();
        this.f6 = new RectF();
        this.g6 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, 16777215, -1, tileMode);
        this.h6 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -1, 16777215, tileMode);
        this.i6 = new Matrix();
        this.j6 = new Paint();
        this.u6 = 0.85f;
        this.w6 = new float[320];
        Paint paint6 = new Paint();
        this.x6 = paint6;
        PorterDuff.Mode mode3 = PorterDuff.Mode.DST_IN;
        paint6.setXfermode(new PorterDuffXfermode(mode3));
        this.y6 = 1.0f;
        this.z6 = true;
        this.D6 = -1.0f;
        this.E6 = -1;
        this.G6 = new SparseIntArray();
        this.H6 = -1;
        this.K6 = -1;
        this.L6 = new SweepGradient[4];
        this.X6 = new ka9(this);
        this.f7 = new Matrix();
        this.g7 = new Path();
        this.h7 = new RectF();
        this.i7 = new Path();
        this.j7 = new Path();
        this.k7 = -1;
        this.l7 = new RectF();
        this.m7 = new Matrix();
        this.n7 = new SparseArray();
        this.p7 = new RectF();
        this.q7 = new RectF();
        this.r7 = new RectF();
        this.s7 = new RectF();
        this.t7 = new RectF();
        this.w7 = 1.0f;
        this.x7 = 1.0f;
        this.A7 = 1.0f;
        this.B7 = 1.0f;
        this.D7 = new RectF();
        this.I7 = new RectF();
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{0, 805306368, -1627389952, -285212672, -16777216}, new float[]{0.0f, 0.25f, 0.5f, 0.75f, 1.0f}, tileMode);
        this.J7 = linearGradient2;
        Paint paint7 = new Paint();
        this.K7 = paint7;
        paint7.setXfermode(new PorterDuffXfermode(mode3));
        paint7.setShader(linearGradient2);
        this.L7 = new Matrix();
        this.M7 = new RectF[]{new RectF(), new RectF(), new RectF(), new RectF(), new RectF(), new RectF()};
        this.N7 = -1.0f;
        this.O7 = -1.0f;
        this.R7 = new RectF();
        this.S7 = new HashMap();
        this.T7 = new HashMap();
        this.U7 = -1;
        this.V7 = O9;
        this.Y7 = -1;
        this.Z7 = -1;
        this.d8 = nm.M(20.17f);
        this.e8 = -1;
        this.g8 = -1L;
        this.h8 = 1.0f;
        this.i8 = new RectF();
        this.j8 = new TextPaint(1);
        this.k8 = new TextPaint(1);
        this.l8 = new TextPaint(1);
        TextPaint textPaint2 = new TextPaint(129);
        this.n8 = textPaint2;
        textPaint2.setXfermode(new PorterDuffXfermode(mode2));
        this.r8 = fj6.M0(2131746023, null);
        this.s8 = fj6.M0(2131746033, null);
        int[] iArr = w41.b;
        this.A8 = new LinearGradient[iArr.length];
        this.B8 = new int[iArr.length];
        this.C8 = new jw9();
        this.D8 = -100;
        this.E8 = -100;
        this.H8 = new RectF[]{new RectF(), new RectF(), new RectF()};
        this.R8 = new Path();
        this.S8 = new RectF();
        this.T8 = new RectF();
        this.U8 = new RectF();
        this.Z8 = new Paint(3);
        this.a9 = new Paint(1);
        this.b9 = new RectF();
        this.l9 = -1.0f;
        this.t9 = new OverScroller(getContext());
        this.u9 = ViewConfiguration.get(getContext());
        this.y9 = new Runnable(this) {
            public final pa9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                TLRPC.Document document;
                int lastIndexOf;
                int M;
                byte b = r2;
                pa9 pa9Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = pa9Var.z1;
                        for (int i2 = 0; i2 < Math.min(arrayList.size(), 9); i2++) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i2);
                            ArrayList<xrc> arrayList2 = tL_starGiftUnique.attributes;
                            int size = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size) {
                                xrc xrcVar = arrayList2.get(i3);
                                i3++;
                                xrc xrcVar2 = xrcVar;
                                if ((xrcVar2 instanceof lsc) && (document = ((lsc) xrcVar2).document) != null) {
                                    pa9Var.g0(tL_starGiftUnique.id, document);
                                }
                            }
                            pa9Var.l1(tL_starGiftUnique);
                        }
                        return;
                    default:
                        ArrayList arrayList3 = pa9Var.M;
                        if (pa9Var.j1 >= 0.5f && pa9Var.l1 == 1 && !pa9Var.x9) {
                            float f = pa9Var.q9;
                            float f2 = pa9Var.r9;
                            float width = (pa9Var.getWidth() - nm.M(28.0f)) / 6.0f;
                            RectF rectF = pa9Var.D7;
                            float M2 = (pa9Var.n1 + f2) - (rectF.top + nm.M(16.0f));
                            int i4 = -1;
                            if (M2 >= 0.0f && f >= nm.M(14.0f) && f2 >= rectF.top + nm.M(8.0f) && (M = (((int) (M2 / width)) * 6) + ((int) ((f - nm.M(14.0f)) / width))) >= 0 && M < 36) {
                                i4 = M;
                            }
                            if (i4 >= 0) {
                                String[] strArr = pa9.K9;
                                if (arrayList3.contains(strArr[i4]) && (lastIndexOf = arrayList3.lastIndexOf(strArr[i4])) >= 0) {
                                    arrayList3.remove(lastIndexOf);
                                    pa9Var.c();
                                    pa9Var.i0();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.z9 = new RippleDrawable[12];
        ColorStateList.valueOf(738197503);
        ColorStateList.valueOf(335544320);
        this.A9 = -1;
        this.B9 = new Paint(1);
        this.C9 = new Path();
        this.D9 = new float[12];
        this.E9 = new float[12];
        this.F9 = new long[12];
        this.G9 = new long[12];
        this.H9 = new float[12];
        this.I9 = new float[12];
        this.J9 = new Rect[12];
        for (int i2 = 0; i2 < 12; i2++) {
            this.J9[i2] = new Rect();
        }
        this.b = i;
        this.d = str;
        this.f = str2;
        this.h = z;
        this.c = h39Var;
        this.Q1 = w(2131232378);
        this.R1 = w(2131232129);
        this.S1 = w(2131232334);
        this.Z1.setTypeface(nm.o());
        Drawable w = w(2131232112);
        this.T1 = w;
        Drawable w2 = w(2131231522);
        this.U1 = w2;
        Drawable w3 = w(2131231840);
        this.V1 = w3;
        this.b2 = new ff0(true);
        this.W1 = w(2131232357);
        this.X1 = w(2131232342);
        this.Y1 = new qa9();
        this.O1 = w(2131232118);
        this.P1 = w(2131231870);
        this.o7 = new Drawable[]{w, w2, w3};
        ic9 ic9Var = new ic9(2131624156, nm.M(60.0f), nm.M(60.0f), false, null);
        this.c2 = ic9Var;
        ic9Var.N(this);
        ic9Var.G(1);
        ic9Var.setCallback(this);
        ic9Var.start();
        Paint paint8 = this.d2;
        Paint.Style style = Paint.Style.STROKE;
        paint8.setStyle(style);
        this.d2.setStrokeCap(Paint.Cap.ROUND);
        this.d2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.G1.setTextSize(nm.M(11.0f));
        this.H1.setTypeface(nm.o());
        this.E1.setStyle(style);
        uo uoVar = new uo(false, true, true);
        this.P0 = uoVar;
        uoVar.w(nm.M(11.0f));
        uoVar.n(0.35f, 280L, i63.h);
        uoVar.setCallback(this);
        uoVar.b = 3;
        na9 t = t(O9);
        this.n = t;
        this.k7 = W0(t.c);
        if (str != null) {
            String str3 = this.d;
            if (str3.equals(R9) && (c = S9) != null) {
                this.x0 = c;
            } else {
                c = a99.c(str3, nm.M(240.0f), y74.M, 0.75f, null);
                this.x0 = c;
                S9 = c;
                R9 = str3;
            }
            this.w0.a(c);
        }
        t1(false);
    }

    public static void C0(double d, double d2, double d3, double[] dArr) {
        double d4 = (0.2158037573d * d3) + (0.3963377774d * d2) + d;
        double d5 = (d - (0.1055613458d * d2)) - (0.0638541728d * d3);
        double d6 = (d - (d2 * 0.0894841775d)) - (d3 * 1.291485548d);
        double d7 = d4 * d4 * d4;
        double d8 = d5 * d5 * d5;
        double d9 = d6 * d6 * d6;
        dArr[0] = (0.2309699292d * d9) + ((4.0767416621d * d7) - (3.3077115913d * d8));
        dArr[1] = ((2.6097574011d * d8) + ((-1.2684380046d) * d7)) - (0.3413193965d * d9);
        dArr[2] = (d9 * 1.707614701d) + ((d7 * (-0.0041960863d)) - (d8 * 0.7034186147d));
    }

    public static int D0(float f, float f2, float f3, int i) {
        float f4;
        float h1 = h1(Color.red(i));
        float h12 = h1(Color.green(i));
        float h13 = h1(Color.blue(i));
        float cbrt = (float) Math.cbrt((0.051445995f * h13) + (0.53633255f * h12) + (0.41222146f * h1));
        float cbrt2 = (float) Math.cbrt((0.10739696f * h13) + (0.6806995f * h12) + (0.2119035f * h1));
        float f5 = h13 * 0.6299787f;
        float cbrt3 = (float) Math.cbrt(f5 + (h12 * 0.28171885f) + (h1 * 0.08830246f));
        float f6 = (0.4505937f * cbrt3) + ((1.9779985f * cbrt) - (2.4285922f * cbrt2));
        float f7 = ((cbrt2 * 0.78277177f) + (cbrt * 0.025904037f)) - (cbrt3 * 0.80867577f);
        float hypot = (float) Math.hypot(f6, f7);
        if (hypot > 1.0E-5f) {
            f4 = Math.min(f3, f2 * hypot) / hypot;
        } else {
            f4 = 0.0f;
        }
        float f8 = f6 * f4;
        float f9 = f7 * f4;
        float f10 = (0.21580376f * f9) + (0.39633778f * f8) + f;
        float f11 = (f - (0.105561346f * f8)) - (0.06385417f * f9);
        float f12 = (f - (f8 * 0.08948418f)) - (f9 * 1.2914855f);
        float f13 = f10 * f10 * f10;
        float f14 = f11 * f11 * f11;
        float f15 = f12 * f12 * f12;
        return Color.rgb(w0((0.23096994f * f15) + ((4.0767417f * f13) - (3.3077116f * f14))), w0(((2.6097574f * f14) + ((-1.268438f) * f13)) - (0.34131938f * f15)), w0((f15 * 1.7076147f) + ((f13 * (-0.0041960864f)) - (f14 * 0.7034186f))));
    }

    public static float S(float f, float f2) {
        float f3 = f - 1.0f;
        return h50.y(f2, f3, f3, ((f2 + 1.0f) * f3 * f3 * f3) + 1.0f);
    }

    public static int W0(int i) {
        double[] dArr = new double[3];
        double[] dArr2 = new double[3];
        n1(i, dArr);
        double hypot = Math.hypot(dArr[1], dArr[2]);
        if (hypot < 0.03d) {
            return -1;
        }
        b0(0.96d, Math.min(0.06d, hypot * 0.7d), Math.atan2(dArr[2], dArr[1]), dArr2);
        return Color.rgb((int) Math.round(r(d0(r(dArr2[0]))) * 255.0d), (int) Math.round(r(d0(r(dArr2[1]))) * 255.0d), (int) Math.round(r(d0(r(dArr2[2]))) * 255.0d));
    }

    public static int Z0(int i) {
        double[] dArr = new double[3];
        so2.k(i, dArr);
        return so2.p(so2.b(Math.min(96.0d, dArr[0] + 24.0d), dArr[1] * 0.75d, dArr[2] * 0.75d), 26);
    }

    public static int a(float f, int i) {
        return so2.p(i, (int) (Utilities.l(f) * Color.alpha(i)));
    }

    public static void b0(double d, double d2, double d3, double[] dArr) {
        double cos = Math.cos(d3);
        double sin = Math.sin(d3);
        C0(d, d2 * cos, d2 * sin, dArr);
        if (p0(dArr)) {
            return;
        }
        double d4 = 0.0d;
        double d5 = d2;
        for (int i = 0; i < 14; i++) {
            double d6 = (d4 + d5) / 2.0d;
            C0(d, d6 * cos, d6 * sin, dArr);
            if (p0(dArr)) {
                d4 = d6;
            } else {
                d5 = d6;
            }
        }
        C0(d, d4 * cos, d4 * sin, dArr);
    }

    public static float c0(double d) {
        return (float) (d - Math.floor(d));
    }

    public static double d0(double d) {
        if (d <= 0.0031308d) {
            return d * 12.92d;
        }
        return (Math.pow(d, 0.4166666666666667d) * 1.055d) - 0.055d;
    }

    public static float e1(boolean z, boolean z2, float f) {
        if (z) {
            if (f > 0.0f) {
                return oq1.v(f, 0.18f, 1.0f, 0.0f);
            }
        } else {
            if (!z2) {
                f -= 0.135f;
            }
            if (f <= 0.0f) {
                return 0.0f;
            }
            if (f < 0.315f) {
                return h(f / 0.315f);
            }
        }
        return 1.0f;
    }

    public static float f1(float f, float f2, float f3) {
        float l = Utilities.l((f3 - f) / (f2 - f));
        return mob.B(l, 2.0f, 3.0f, l * l);
    }

    public static int g(float f, int i) {
        return (((int) (Math.max(0.0f, Math.min(1.0f, f)) * 255.0f)) << 24) | (i & 16777215);
    }

    public static double g1(double d, double d2, double d3) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        double d4 = 6.283185307179586d / d3;
        double d5 = 1.0d - (d2 * d2);
        double sqrt = Math.sqrt(d5) * d4;
        double d6 = sqrt * d;
        return 1.0d - (((Math.sin(d6) * (d2 / Math.sqrt(d5))) + Math.cos(d6)) * Math.exp(((-d2) * d4) * d));
    }

    public static float h(float f) {
        float f2 = f - 1.0f;
        return h50.y(f2, 1.70158f, f2, (2.70158f * f2 * f2 * f2) + 1.0f);
    }

    public static float h1(int i) {
        float f = i / 255.0f;
        if (f <= 0.04045f) {
            return f / 12.92f;
        }
        return (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static boolean i() {
        if (vz.q() && tuh.e(256)) {
            return true;
        }
        return false;
    }

    public static float j(long j, float f, float f2) {
        if (j == 0) {
            return 1.0f;
        }
        float currentAnimationTimeMillis = ((float) (AnimationUtils.currentAnimationTimeMillis() - j)) / 320.0f;
        if (currentAnimationTimeMillis <= 0.0f || currentAnimationTimeMillis >= 1.0f) {
            return 1.0f;
        }
        if (currentAnimationTimeMillis < 0.25f) {
            return (f * ((float) Math.sin((currentAnimationTimeMillis * 1.5707963267948966d) / 0.25d))) + 1.0f;
        }
        if (currentAnimationTimeMillis < 0.6f) {
            float f3 = (currentAnimationTimeMillis - 0.25f) / 0.35f;
            return nm.V1(f + 1.0f, 1.0f - f2, mob.B(f3, 2.0f, 3.0f, f3 * f3));
        }
        float f4 = (currentAnimationTimeMillis - 0.6f) / 0.4f;
        return nm.V1(1.0f - f2, 1.0f, mob.B(f4, 2.0f, 3.0f, f4 * f4));
    }

    public static void k() {
        if (L9 == null) {
            int length = w41.b.length;
            L9 = new int[length];
            M9 = new int[length];
            N9 = new int[length];
            for (int i = 0; i < length; i++) {
                L9[i] = x(w41.b[i], false);
                M9[i] = x(w41.c[i], true);
                N9[i] = v(L9[i], M9[i]);
            }
        }
    }

    public static float k0(int i, int i2, int i3) {
        int i4 = i3 * 1442695041;
        int i5 = i4 + (i2 * 668265263) + (i * 374761393);
        int i6 = (i5 ^ (i5 >>> 13)) * 1274126177;
        return ((i6 ^ (i6 >>> 16)) & 65535) / 65535.0f;
    }

    public static int k1(int i, int i2) {
        int i3 = i | (-16777216);
        int i4 = i2 | (-16777216);
        if (so2.g(i3, i4) < 1.15d) {
            double[] dArr = new double[3];
            so2.k(i3, dArr);
            for (int i5 = 0; i5 < 40 && so2.g(i3, i4) < 1.15d; i5++) {
                double max = Math.max(0.0d, dArr[0] - 2.0d);
                dArr[0] = max;
                i3 = so2.b(max, dArr[1], dArr[2]);
            }
        }
        return so2.p(i3, 95);
    }

    public static boolean m0(float f, float f2, RectF rectF) {
        float M = nm.M(8.0f);
        if (!rectF.isEmpty() && f >= rectF.left - M && f <= rectF.right + M && f2 >= rectF.top - M && f2 <= rectF.bottom + M) {
            return true;
        }
        return false;
    }

    public static void n1(int i, double[] dArr) {
        double v0 = v0(Color.red(i) / 255.0d);
        double v02 = v0(Color.green(i) / 255.0d);
        double v03 = v0(Color.blue(i) / 255.0d);
        double cbrt = Math.cbrt((0.0514459929d * v03) + (0.5363325363d * v02) + (0.4122214708d * v0));
        double cbrt2 = Math.cbrt((0.1073969566d * v03) + (0.6806995451d * v02) + (0.2119034982d * v0));
        double d = v03 * 0.6299787005d;
        double cbrt3 = Math.cbrt(d + (v02 * 0.2817188376d) + (v0 * 0.0883024619d));
        dArr[0] = ((0.793617785d * cbrt2) + (0.2104542553d * cbrt)) - (0.0040720468d * cbrt3);
        dArr[1] = (0.4505937099d * cbrt3) + ((1.9779984951d * cbrt) - (2.428592205d * cbrt2));
        dArr[2] = ((cbrt2 * 0.7827717662d) + (cbrt * 0.0259040371d)) - (cbrt3 * 0.808675766d);
    }

    public static boolean p0(double[] dArr) {
        double d = dArr[0];
        if (d >= -1.0E-4d && d <= 1.0001d) {
            double d2 = dArr[1];
            if (d2 >= -1.0E-4d && d2 <= 1.0001d) {
                double d3 = dArr[2];
                if (d3 >= -1.0E-4d && d3 <= 1.0001d) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Bitmap q0(Bitmap bitmap, Bitmap bitmap2, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i3 = 16777215 & i;
        int i4 = i >>> 24;
        for (int i5 = 0; i5 < i2; i5++) {
            iArr[i5] = ((((iArr[i5] >>> 24) * i4) / 255) << 24) | i3;
        }
        if (bitmap2 == null || !bitmap2.isMutable() || bitmap2.getWidth() != width || bitmap2.getHeight() != height) {
            bitmap2 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap3 = bitmap2;
        bitmap3.setPixels(iArr, 0, width, 0, 0, width, height);
        bitmap3.setHasMipMap(bitmap.hasMipMap());
        return bitmap3;
    }

    public static double r(double d) {
        if (d < 0.0d) {
            return 0.0d;
        }
        if (d > 1.0d) {
            return 1.0d;
        }
        return d;
    }

    public static Bitmap r0(ma9 ma9Var, Bitmap bitmap, boolean z) {
        if (z) {
            Bitmap bitmap2 = ma9Var.m;
            if (bitmap2 != null && ma9Var.n == bitmap && ma9Var.p == ma9Var.j) {
                return bitmap2;
            }
            Bitmap q0 = q0(bitmap, bitmap2, ma9Var.j);
            ma9Var.m = q0;
            ma9Var.n = bitmap;
            ma9Var.p = ma9Var.j;
            return q0;
        }
        Bitmap bitmap3 = ma9Var.k;
        if (bitmap3 != null && ma9Var.l == bitmap && ma9Var.o == ma9Var.j) {
            return bitmap3;
        }
        Bitmap q02 = q0(bitmap, bitmap3, ma9Var.j);
        ma9Var.k = q02;
        ma9Var.l = bitmap;
        ma9Var.o = ma9Var.j;
        return q02;
    }

    public static void s(int[] iArr, byte[] bArr, int i) {
        int i2 = 16777215 & i;
        int i3 = i >>> 24;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            iArr[i4] = ((((bArr[i4] & 255) * i3) / 255) << 24) | i2;
        }
    }

    public static float s1(float f, float f2, float f3) {
        float O = (f - f3) / nm.O(1.7f);
        float O2 = f2 / nm.O(3.2f);
        float v1 = v1(O * 2.6f, O2 * 1.7f, 91) * 0.32f;
        return nm.O(3.6f) * ((v1 + (v1(O, O2, 17) * 0.68f)) - 0.5f);
    }

    private void setPattern(ma9 ma9Var) {
        boolean z;
        if (this.k2) {
            ma9 ma9Var2 = this.K;
            if (ma9Var2 != null && ma9Var2 != this.J) {
                P0(ma9Var2);
            }
            ma9 ma9Var3 = this.J;
            if (ma9Var3 != ma9Var) {
                P0(ma9Var3);
            }
            this.K = null;
            this.J = ma9Var;
            if (ma9Var.a == 2) {
                Z(ma9Var);
                if (ma9Var.e == null) {
                    ma9Var.f = this.l2;
                }
            }
            this.L = AnimationUtils.currentAnimationTimeMillis() - 10000;
            invalidate();
            return;
        }
        if (this.s < 1.0f && this.r != null) {
            z = true;
        } else {
            z = false;
        }
        ma9Var.h = z;
        if (ma9Var.a == 2) {
            Z(ma9Var);
            if (ma9Var.e == null) {
                ma9Var.f = this.l2;
            }
        }
        ma9 ma9Var4 = this.K;
        if (ma9Var4 != null && ma9Var4 != this.J) {
            P0(ma9Var4);
        }
        this.K = this.J;
        this.J = ma9Var;
        this.L = AnimationUtils.currentAnimationTimeMillis();
        invalidate();
    }

    private void setSceneFromCard(na9 na9Var) {
        Y0(na9Var, getWidth() / 2.0f, (l() / 2.0f) + m());
        if (this.k2) {
            return;
        }
        this.u2 = j(this.s2, 0.03f, 0.005f);
        this.s2 = AnimationUtils.currentAnimationTimeMillis();
    }

    public static na9 t(int i) {
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.f = i;
        if (i == P9) {
            obj.b = -12602881;
            obj.c = -15308082;
            obj.d = w41.d[i];
        } else {
            obj.b = x(w41.b[i], false);
            obj.c = x(w41.c[i], true);
            obj.d = w41.d[i];
        }
        if (i == P9) {
            obj.e = -16747023;
        } else {
            k();
            obj.e = N9[i];
        }
        obj.h = Z0(obj.b);
        obj.g = a99.k(0.5f, obj.b, obj.c);
        return obj;
    }

    public static int u(na9 na9Var) {
        int i;
        double d;
        int i2;
        if (na9Var != null) {
            i = so2.f(0.5f, na9Var.b, na9Var.c);
            d = so2.h(na9Var.b);
        } else {
            i = -16777216;
            d = 0.3d;
        }
        float[] fArr = wig.b;
        float max = (fArr[10] / 100.0f) * ((float) Math.max(0.0d, Math.min(1.0d, (0.85d - d) / 0.45d)));
        float f = (fArr[11] / 100.0f) + 1.0f;
        float f2 = ((0.5f - (f * 0.5f)) + max) * 255.0f;
        int l = so2.l(g((fArr[3] + fArr[9]) / 100.0f, 16777215), Color.rgb(Math.max(0, Math.min(255, Math.round((Color.red(i) * f) + f2))), Math.max(0, Math.min(255, Math.round((Color.green(i) * f) + f2))), Math.max(0, Math.min(255, Math.round((f * Color.blue(i)) + f2)))));
        if (na9Var != null) {
            i2 = na9Var.h;
        } else {
            i2 = 1073741824;
        }
        return so2.l(i2, l);
    }

    public static double u0(int i, int i2) {
        long j = (i * (-7046029254386353131L)) ^ (i2 * (-4417276706812531889L));
        long j2 = (j ^ (j >>> 31)) * (-4658895280553007687L);
        long j3 = (j2 ^ (j2 >>> 27)) * (-7723592293110705685L);
        return ((j3 ^ (j3 >>> 31)) >>> 11) / 9.007199254740992E15d;
    }

    public static float u1(float f) {
        int floor = (int) Math.floor(f);
        float f2 = f - floor;
        float B = mob.B(f2, 2.0f, 3.0f, f2 * f2);
        float c0 = c0(Math.sin(floor * 127.1d) * 43758.5453d);
        return ((c0(Math.sin((floor + 1) * 127.1d) * 43758.5453d) - c0) * B) + c0;
    }

    public static int v(int i, int i2) {
        double d;
        double d2;
        double atan2;
        double min;
        double[] dArr = new double[3];
        double[] dArr2 = new double[3];
        double[] dArr3 = new double[3];
        n1(i2, dArr);
        n1(i, dArr2);
        double d3 = dArr[0];
        if (d3 < 0.45d) {
            d = d3 - 0.03d;
        } else {
            d = 2.0d;
        }
        double hypot = Math.hypot(dArr[1], dArr[2]);
        if (hypot < 0.03d) {
            double d4 = (dArr[1] * 0.6d) + (dArr2[1] * 0.4d);
            double d5 = (dArr[2] * 0.6d) + (dArr2[2] * 0.4d);
            atan2 = Math.atan2(d5, d4);
            d2 = 2.0d;
            min = Math.min(0.012d, Math.hypot(d4, d5));
        } else {
            d2 = 2.0d;
            atan2 = Math.atan2(dArr[2], dArr[1]);
            min = Math.min((hypot * 1.25d) + 0.02d, 0.2d);
        }
        double d6 = 0.9d;
        double d7 = 0.2d;
        int i3 = 0;
        while (i3 < 12) {
            double d8 = (d7 + d6) / d2;
            double d9 = atan2;
            double d10 = min;
            b0(d8, d10, d9, dArr3);
            if (1.05d / (((r(dArr3[2]) * 0.0722d) + ((r(dArr3[1]) * 0.7152d) + (r(dArr3[0]) * 0.2126d))) + 0.05d) > 4.4d) {
                d7 = d8;
            } else {
                d6 = d8;
            }
            i3++;
            min = d10;
            atan2 = d9;
        }
        double d11 = atan2;
        double d12 = min;
        double d13 = (d7 + d6) / d2;
        if (d13 > d) {
            d13 = Math.max(0.05d, d);
        }
        b0(d13, d12, d11, dArr3);
        return Color.rgb((int) Math.round(r(d0(r(dArr3[0]))) * 255.0d), (int) Math.round(r(d0(r(dArr3[1]))) * 255.0d), (int) Math.round(r(d0(r(dArr3[2]))) * 255.0d));
    }

    public static double v0(double d) {
        if (d <= 0.04045d) {
            return d / 12.92d;
        }
        return Math.pow((d + 0.055d) / 1.055d, 2.4d);
    }

    public static float v1(float f, float f2, int i) {
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        float f3 = f - floor;
        float f4 = f2 - floor2;
        float B = mob.B(f3, 2.0f, 3.0f, f3 * f3);
        float B2 = mob.B(f4, 2.0f, 3.0f, f4 * f4);
        float k0 = k0(floor, floor2, i);
        int i2 = floor + 1;
        float k02 = k0(i2, floor2, i);
        int i3 = floor2 + 1;
        float k03 = k0(floor, i3, i);
        float k04 = k0(i2, i3, i);
        float z = sh4.z(k02, k0, B, k0);
        return (((((k04 - k03) * B) + k03) - z) * B2) + z;
    }

    public static int w0(float f) {
        float pow;
        float max = Math.max(0.0f, Math.min(1.0f, f));
        if (max <= 0.0031308f) {
            pow = max * 12.92f;
        } else {
            pow = (((float) Math.pow(max, 0.4166666567325592d)) * 1.055f) - 0.055f;
        }
        return Math.round(Math.max(0.0f, Math.min(1.0f, pow)) * 255.0f);
    }

    public static int x(int i, boolean z) {
        double[] dArr = new double[3];
        so2.k(i, dArr);
        if (!z) {
            return i;
        }
        double max = Math.max(0.0d, dArr[0] - 3.0d);
        dArr[0] = max;
        double d = dArr[1] * 1.03d;
        dArr[1] = d;
        double d2 = dArr[2] * 1.03d;
        dArr[2] = d2;
        return so2.b(max, d, d2);
    }

    public static PorterDuffColorFilter x0(ma9 ma9Var) {
        float[] fArr = wig.b;
        int i = ((int) (fArr[14] * 10.0f)) ^ ma9Var.s;
        PorterDuffColorFilter porterDuffColorFilter = ma9Var.u;
        if (porterDuffColorFilter != null && ma9Var.t == i) {
            return porterDuffColorFilter;
        }
        ma9Var.t = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(so2.f(fArr[14] / 100.0f, ma9Var.s, -1), PorterDuff.Mode.SRC_IN);
        ma9Var.u = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public static float x1(float f) {
        return 1.0f - ((float) Math.pow(1.0f - f, 2.4000000953674316d));
    }

    public final void A(android.graphics.Canvas r49, int r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa9.A(android.graphics.Canvas, int):void");
    }

    public final PorterDuffColorFilter A0(ma9 ma9Var) {
        float[] fArr = wig.b;
        int i = ((int) (fArr[30] * 10.0f)) ^ (ma9Var.s * 31);
        PorterDuffColorFilter porterDuffColorFilter = this.t4;
        if (porterDuffColorFilter != null && this.u4 == i) {
            return porterDuffColorFilter;
        }
        this.u4 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(so2.f(fArr[30] / 100.0f, ma9Var.s, -1), PorterDuff.Mode.SRC_IN);
        this.t4 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public final void B(android.graphics.Canvas r80, int r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa9.B(android.graphics.Canvas, int):void");
    }

    public final void B0() {
        h39 h39Var;
        fa9 fa9Var;
        if (!this.j2 && (h39Var = this.c) != null && (fa9Var = ((ba9) h39Var.b).e) != null) {
            fa9Var.j();
        }
    }

    public final void C(Canvas canvas, Path path, RectF rectF, float f, float f2) {
        int i;
        int i2;
        RectF rectF2;
        float f3;
        float f4;
        float[][] fArr;
        float f5;
        float f6;
        int i3;
        float f7;
        float f8;
        Path path2;
        float f9;
        float f10;
        float f11;
        int i4;
        float f12;
        int i5;
        pa9 pa9Var = this;
        Path path3 = path;
        int i6 = 1;
        if (path3 == null) {
            if (pa9Var.I6) {
                i5 = 1;
            } else if (pa9Var.J6) {
                i5 = 2;
            } else {
                i5 = 0;
            }
            if (p99.a(f, f2, i5, canvas, rectF)) {
                return;
            }
        }
        int i7 = pa9Var.K6;
        SweepGradient[] sweepGradientArr = pa9Var.L6;
        int i8 = 4;
        float[][] fArr2 = wig.a;
        if (i7 != 1) {
            pa9Var.K6 = 1;
            int i9 = 0;
            while (i9 < i8) {
                float[] fArr3 = fArr2[i9];
                int i10 = i8;
                int[] iArr = new int[73];
                int i11 = i6;
                float[] fArr4 = new float[73];
                int i12 = 0;
                for (int i13 = 73; i12 < i13; i13 = 73) {
                    int i14 = i9;
                    double radians = Math.toRadians(i12 * 5);
                    float pow = (float) Math.pow(Math.abs(Math.cos(radians)), fArr3[6]);
                    if (((float) Math.sin(radians)) < 0.0f) {
                        f12 = fArr3[11];
                    } else {
                        f12 = fArr3[12];
                    }
                    float f13 = f12 / 100.0f;
                    iArr[i12] = g(Math.min(1.0f, (((fArr3[5] / 100.0f) - f13) * pow) + f13), 0);
                    fArr4[i12] = i12 / 72.0f;
                    i12++;
                    i9 = i14;
                }
                int i15 = i9;
                sweepGradientArr[i15] = new SweepGradient(0.0f, 0.0f, iArr, fArr4);
                i9 = i15 + 1;
                i8 = i10;
                i6 = i11;
            }
        }
        int i16 = i6;
        int i17 = i8;
        if (pa9Var.I6) {
            i = i16;
        } else if (pa9Var.J6) {
            i = 2;
        } else {
            i = 0;
        }
        float[] fArr5 = fArr2[i];
        float f14 = pa9Var.M6;
        float[] fArr6 = wig.b;
        float f15 = f14 * fArr6[0];
        float f16 = (pa9Var.N6 * fArr6[i16]) / 100.0f;
        float O = nm.O(fArr5[8]);
        if (O != 0.0f) {
            rectF2 = pa9Var.l7;
            rectF2.set(rectF);
            rectF2.inset(O, O);
            if (path3 != null) {
                float width = rectF2.width() / Math.max(1.0f, rectF.width());
                float height = rectF2.height() / Math.max(1.0f, rectF.height());
                float centerX = rectF.centerX();
                float centerY = rectF.centerY();
                i2 = i;
                Matrix matrix = pa9Var.f7;
                matrix.setScale(width, height, centerX, centerY);
                path3.transform(matrix, pa9Var.g7);
                path3 = pa9Var.g7;
            } else {
                i2 = i;
            }
            f3 = Math.max(0.0f, f - O);
        } else {
            i2 = i;
            rectF2 = rectF;
            f3 = f;
        }
        Matrix matrix2 = pa9Var.m7;
        matrix2.setRotate(f15);
        matrix2.postScale(rectF2.width() / Math.max(1.0f, rectF2.height()), 1.0f);
        matrix2.postTranslate(rectF2.centerX(), rectF2.centerY());
        float O2 = nm.O(fArr5[i17]);
        if (O2 > 0.05f) {
            SweepGradient sweepGradient = sweepGradientArr[i2];
            sweepGradient.setLocalMatrix(matrix2);
            Paint paint = pa9Var.E1;
            paint.setShader(sweepGradient);
            paint.setColor(-1);
            paint.setAlpha((int) (f2 * 255.0f));
            if (path3 == null) {
                paint.setStrokeWidth(O2);
                RectF rectF3 = pa9Var.e6;
                rectF3.set(rectF2);
                float f17 = (-O2) / 2.0f;
                rectF3.inset(f17, f17);
                float f18 = (O2 / 2.0f) + f3;
                canvas.drawRoundRect(rectF3, f18, f18, paint);
            } else {
                canvas.save();
                vz.f(canvas, path3);
                paint.setStrokeWidth(O2 * 2.0f);
                canvas.drawPath(path3, paint);
                canvas.restore();
            }
            paint.setShader(null);
            paint.setAlpha(255);
        }
        double radians2 = Math.toRadians(f15);
        float f19 = (float) (-Math.sin(radians2));
        float cos = (float) Math.cos(radians2);
        float O3 = nm.O(fArr5[0]);
        float O4 = nm.O(fArr5[2]);
        if (pa9Var.J6) {
            f4 = 0.0f;
        } else {
            f4 = pa9Var.k6 * ((fArr6[21] * 1.25f) / 100.0f);
        }
        int i18 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
        if (i18 > 0 && pa9Var.I3) {
            fArr = fArr2;
            f5 = pa9Var.c1(rectF2.centerX(), rectF2.top, pa9Var.getWidth(), pa9Var.getHeight());
        } else {
            fArr = fArr2;
            f5 = 0.0f;
        }
        if (i18 > 0 && pa9Var.I3) {
            f6 = pa9Var.c1(rectF2.centerX(), rectF2.bottom, pa9Var.getWidth(), pa9Var.getHeight());
        } else {
            f6 = 0.0f;
        }
        float min = Math.min(1.0f, ((f5 * f4) + 1.0f) * (f16 + 1.0f) * (fArr5[i16] / 100.0f));
        float min2 = Math.min(1.0f, ((f4 * f6) + 1.0f) * (1.0f - f16) * (fArr5[3] / 100.0f));
        if (Build.VERSION.SDK_INT >= 29) {
            i3 = i16;
        } else {
            i3 = 0;
        }
        int i19 = 2;
        int i20 = 0;
        while (i20 < i19) {
            if (i20 == 0) {
                f8 = min;
                f7 = O3;
            } else {
                f7 = -O4;
                f8 = min2;
            }
            if (f8 > 0.004f && Math.abs(f7) >= 0.1f) {
                canvas.save();
                if (path3 == null) {
                    f10 = min;
                    float min3 = Math.min(f3, Math.min(rectF2.width(), rectF2.height()) / 2.0f);
                    pa9Var.i7.rewind();
                    Path path4 = pa9Var.i7;
                    f9 = f3;
                    Path.Direction direction = Path.Direction.CW;
                    path4.addRoundRect(rectF2, min3, min3, direction);
                    RectF rectF4 = pa9Var.h7;
                    rectF4.set(rectF2);
                    f11 = min2;
                    rectF4.offset(f19 * f7, f7 * cos);
                    pa9Var.j7.rewind();
                    pa9Var.j7.addRoundRect(rectF4, min3, min3, direction);
                } else {
                    f9 = f3;
                    f10 = min;
                    f11 = min2;
                    pa9Var.i7.set(path3);
                    pa9Var.j7.set(path3);
                    pa9Var.j7.offset(f19 * f7, f7 * cos);
                }
                vz.f(canvas, pa9Var.j7);
                Path path5 = pa9Var.i7;
                Paint paint2 = pa9Var.D1;
                if (i3 == 0) {
                    float f20 = fArr[i2][10];
                    int i21 = pa9Var.k7;
                    path2 = path3;
                    paint2.setColor(Color.rgb(Math.max(0, Math.min(255, Math.round(((Color.red(i21) - 255) * f20) + 255.0f))), Math.max(0, Math.min(255, Math.round(((Color.green(i21) - 255) * f20) + 255.0f))), Math.max(0, Math.min(255, Math.round(((Color.blue(i21) - 255) * f20) + 255.0f)))));
                    paint2.setAlpha((int) (f8 * 255.0f * f2));
                    i4 = i16;
                } else {
                    path2 = path3;
                    int round = Math.round(Math.max(0.0f, Math.min(1.0f, f8)) * 255.0f);
                    paint2.setColor((round << 16) | (-16777216) | (round << 8) | round);
                    paint2.setAlpha((int) (f2 * 255.0f));
                    i4 = i16;
                    vz.w(i4, paint2);
                }
                canvas.drawPath(path5, paint2);
                if (i3 != 0) {
                    vz.w(0, paint2);
                }
                canvas.restore();
            } else {
                path2 = path3;
                f9 = f3;
                f10 = min;
                f11 = min2;
                i4 = i16;
            }
            i20++;
            i16 = i4;
            min = f10;
            f3 = f9;
            min2 = f11;
            path3 = path2;
            i19 = 2;
            pa9Var = this;
        }
    }

    public final void D(android.graphics.Canvas r18, defpackage.ma9 r19, int r20, float r21, float r22, float r23, float r24, float r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa9.D(android.graphics.Canvas, ma9, int, float, float, float, float, float):void");
    }

    public final void E(Canvas canvas, int i, int i2, ma9 ma9Var, ma9 ma9Var2, float f, boolean z, boolean z2) {
        float f2;
        float f3;
        boolean z3;
        float f4;
        int i3;
        float f5;
        boolean z4;
        float f6;
        float f7;
        int i4;
        int i5;
        pa9 pa9Var = this;
        ma9 ma9Var3 = ma9Var;
        ma9 ma9Var4 = ma9Var2;
        pa9Var.X(ma9Var3);
        pa9Var.X(ma9Var4);
        float M = nm.M(86.0f);
        float M2 = nm.M(70.0f);
        float M3 = nm.M(90.0f) * 1.3f;
        float f8 = pa9Var.O + pa9Var.R;
        float f9 = pa9Var.P + pa9Var.S;
        float f10 = -M3;
        boolean z5 = true;
        int ceil = ((int) Math.ceil(((i2 + M3) - f9) / M2)) + 1;
        int floor = ((int) Math.floor((f10 - f9) / M2)) - 1;
        while (floor <= ceil) {
            int i6 = floor & 1;
            if (i6 == 0) {
                f2 = 0.0f;
            } else {
                f2 = M / 2.0f;
            }
            boolean z6 = z5;
            int floor2 = ((int) Math.floor(((f10 - f8) - f2) / M)) - 1;
            int i7 = i;
            float f11 = M3;
            int ceil2 = ((int) Math.ceil((((i7 + M3) - f8) - f2) / M)) + 1;
            while (floor2 <= ceil2) {
                float f12 = M2;
                int i8 = ceil2;
                double u0 = u0(floor, floor2);
                if (c0(53.1d * u0) < 0.2f) {
                    f3 = f8;
                    i5 = floor2;
                    i3 = ceil;
                    i4 = floor;
                    f6 = f2;
                    f5 = M;
                    z4 = z6;
                    f7 = f10;
                } else {
                    pa9Var.G0(u0, 3.0f, 10.0f);
                    float f13 = f10;
                    float f14 = (float) (2.0d * u0 * 3.141592653589793d);
                    f3 = f8;
                    float i9 = pa9Var.U4 + eu2.i(floor2, M, f2, f8);
                    float sin = (((float) Math.sin((pa9Var.W3 * 0.45f) + f14)) * nm.M(3.0f)) + (floor * f12) + f9 + pa9Var.V4;
                    if (i6 == 0) {
                        z3 = z6;
                    } else {
                        z3 = false;
                    }
                    float M4 = nm.M(38.0f);
                    if (z3) {
                        f4 = 1.3f;
                    } else {
                        f4 = 0.9f;
                    }
                    float f15 = M4 * f4;
                    i3 = ceil;
                    float f16 = (float) u0;
                    float A = mob.A(f16, 0.16f, 0.92f, f15);
                    f5 = M;
                    z4 = z6;
                    f6 = f2;
                    f7 = f13;
                    int i10 = floor2;
                    i4 = floor;
                    i5 = i10;
                    if (J0(i9, sin, A, i7, i2, 0, floor, i10, (Math.max(0.0f, (A / nm.M(24.0f)) - 1.0f) * 0.8f) + 1.0f)) {
                        if (z3) {
                            A *= 0.9f;
                        }
                        float f17 = A;
                        float sin2 = (((float) Math.sin((this.W3 * 0.3f) + f14)) * 4.0f) + ((f16 - 0.5f) * 26.0f);
                        float c0 = c0(59.3d * u0) * 0.3f;
                        int i11 = (i5 - ((i4 - i6) / 2)) - i4;
                        int length = ma9Var4.b.length;
                        int i12 = ((i11 % length) + length) % length;
                        float c02 = c0(71.9d * u0);
                        if (ma9Var3 == null) {
                            D(canvas, ma9Var4, i12, f17, sin2, f14 * 2.0f, e1(z, z2, f - c0), c02);
                        } else {
                            ma9 ma9Var5 = ma9Var4;
                            Drawable[] drawableArr = ma9Var3.b;
                            int length2 = drawableArr.length;
                            int i13 = ((i11 % length2) + length2) % length2;
                            if (drawableArr[i13] == ma9Var5.b[i12]) {
                                D(canvas, ma9Var5, i12, f17, sin2, f14 * 2.0f, 1.0f, c02);
                            } else {
                                float f18 = f14 * 2.0f;
                                float f19 = f - c0;
                                D(canvas, ma9Var3, i13, f17, sin2, f18, e1(z4, false, f19), c02);
                                D(canvas, ma9Var2, i12, f17, sin2, f18, e1(false, false, f19), c02);
                            }
                        }
                    }
                }
                floor2 = i5 + 1;
                pa9Var = this;
                i7 = i;
                ma9Var3 = ma9Var;
                ma9Var4 = ma9Var2;
                floor = i4;
                f10 = f7;
                ceil2 = i8;
                f2 = f6;
                f8 = f3;
                ceil = i3;
                M = f5;
                z6 = z4;
                M2 = f12;
            }
            floor++;
            pa9Var = this;
            ma9Var3 = ma9Var;
            ma9Var4 = ma9Var2;
            z5 = z6;
            M2 = M2;
            M3 = f11;
        }
    }

    public final void E0(ma9 ma9Var, Bitmap bitmap) {
        ma9Var.e = bitmap;
        if (bitmap != null) {
            if (wig.b[35] > 0.5f) {
                Y(bitmap);
            }
            x0(ma9Var);
        }
        ma9Var.g = AnimationUtils.currentAnimationTimeMillis();
        this.l2 = bitmap;
        invalidate();
    }

    public final void F(android.graphics.Canvas r96, int r97, int r98, defpackage.ma9 r99, boolean r100, boolean r101, float r102) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa9.F(android.graphics.Canvas, int, int, ma9, boolean, boolean, float):void");
    }

    public final void F0(int i) {
        if (!this.a) {
            return;
        }
        if (i == 2) {
            if (!t9f.h(this.b).p()) {
                d1(0, fj6.M0(2131746005, null), fj6.M0(2131746004, null));
                i0();
                return;
            } else if (this.l1 != i || this.j1 < 0.5f) {
                AnimationUtils.currentAnimationTimeMillis();
            }
        }
        this.l1 = i;
        this.m1 = i;
        this.n1 = 0.0f;
        this.t9.forceFinished(true);
        if (this.j1 > 0.5f) {
            this.l6 = AnimationUtils.currentAnimationTimeMillis();
        }
        if (this.k1 < 0.5f) {
            this.S2 = AnimationUtils.currentAnimationTimeMillis();
        }
        this.k1 = 1.0f;
        l0();
        if (this.l1 == 2) {
            y0();
        }
        i0();
    }

    public final void G(Canvas canvas, RectF rectF, int i) {
        float centerY = rectF.centerY();
        float M = nm.M(12.0f);
        uo uoVar = this.P0;
        float c = uoVar.c() + nm.M(2.0f) + M;
        float M2 = rectF.left + nm.M(8.0f);
        O(M2, centerY, M, i, canvas, true);
        uoVar.u(i);
        uoVar.setBounds((int) (M2 + M + nm.M(2.0f)), (int) (centerY - nm.M(8.0f)), (int) (M2 + c + nm.M(40.0f)), (int) (centerY + nm.M(8.0f)));
        uoVar.draw(canvas);
    }

    public final void G0(double d, float f, float f2) {
        double d2;
        float c0 = ((c0(31.7d * d) * (f2 - f)) + f) * nm.M(1.0f);
        float c02 = (c0(37.1d * d) * 11.0f) + 9.0f;
        if (c0(43.3d * d) < 0.5f) {
            d2 = -1.0d;
        } else {
            d2 = 1.0d;
        }
        double d3 = (d * 6.283d) + ((((d2 * 2.0d) * 3.141592653589793d) * this.W3) / c02);
        this.U4 = ((float) Math.cos(d3)) * c0;
        this.V4 = c0 * ((float) Math.sin(d3));
    }

    public final void H(Canvas canvas, RectF rectF, float f) {
        int i;
        na9 na9Var = this.n;
        if (na9Var != null) {
            i = so2.f(0.5f, na9Var.b, na9Var.c);
        } else {
            i = -12947803;
        }
        Paint paint = this.D1;
        paint.setColor(i | (-16777216));
        paint.setAlpha((int) (Utilities.l(f) * 224.4f));
        canvas.drawRect(rectF, paint);
    }

    public final float H0() {
        return (a1() - b1()) + nm.M(8.0f);
    }

    public final void I(android.graphics.Canvas r30, int r31, org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r32, float r33, float r34, float r35, float r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa9.I(android.graphics.Canvas, int, org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, float, float, float, float):void");
    }

    public final void I0(float f, float f2, int i) {
        Path path;
        int i2;
        int i3;
        TLRPC.Document document;
        TLRPC.Document document2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.z1.get(i);
        ?? obj = new Object();
        obj.a = (byte) 2;
        obj.f = i;
        final ma9 ma9Var = new ma9();
        ma9Var.a = (byte) 2;
        ma9Var.q = i;
        long j = tL_starGiftUnique.id;
        ma9Var.r = (int) (j ^ (j >>> 32));
        ArrayList<xrc> arrayList = tL_starGiftUnique.attributes;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            xrc xrcVar = arrayList.get(i5);
            i5++;
            xrc xrcVar2 = xrcVar;
            if ((xrcVar2 instanceof psc) && (document2 = ((psc) xrcVar2).document) != null) {
                ma9Var.A = document2;
                ma9Var.c = cn.l(this.b, 9, document2);
            } else if ((xrcVar2 instanceof lsc) && (document = ((lsc) xrcVar2).document) != null) {
                ma9Var.z = document;
                ma9Var.d = cn.l(this.b, 24, document);
            }
        }
        e0(this.m2, i);
        obj.b = x(this.m2[0], false);
        int x = x(this.m2[1], true);
        obj.c = x;
        obj.d = this.m2[2];
        obj.e = v(obj.b, x);
        obj.h = Z0(obj.b);
        obj.g = a99.k(0.5f, obj.b, obj.c);
        ma9Var.j = k1(obj.d, obj.b);
        so2.k(k1(obj.d, obj.b) | (-16777216), r9);
        double min = Math.min(97.0d, r9[0] + 20.0d);
        double[] dArr = {min};
        Color.colorToHSV(so2.b(min, dArr[1], dArr[2]), r3);
        float[] fArr = {0.0f, Math.min(1.0f, fArr[1] * 1.15f)};
        ma9Var.s = Color.HSVToColor(fArr) | (-16777216);
        ma9Var.v.setColorFilter(new PorterDuffColorFilter(ma9Var.s, PorterDuff.Mode.SRC_IN));
        ma9Var.t = -1;
        ma9Var.B = tL_starGiftUnique;
        cn cnVar = ma9Var.c;
        if (cnVar != null) {
            cnVar.b(this);
        }
        cn cnVar2 = ma9Var.d;
        if (cnVar2 != null) {
            cnVar2.b(this);
        }
        TLRPC.Document document3 = ma9Var.z;
        if (document3 != null) {
            int i6 = 0;
            while (true) {
                if (i6 < document3.thumbs.size()) {
                    if (document3.thumbs.get(i6) instanceof TLRPC.TL_photoPathSize) {
                        path = ((TLRPC.TL_photoPathSize) document3.thumbs.get(i6)).svgPath;
                        break;
                    }
                    i6++;
                } else {
                    path = null;
                    break;
                }
            }
            if (path != null) {
                while (true) {
                    if (i4 < document3.attributes.size()) {
                        u0c u0cVar = document3.attributes.get(i4);
                        if (((u0cVar instanceof z0c) || (u0cVar instanceof b1c)) && (i2 = u0cVar.w) > 0 && (i3 = u0cVar.h) > 0) {
                            break;
                        }
                        i4++;
                    } else {
                        i2 = 512;
                        i3 = 512;
                        break;
                    }
                }
                final Path path2 = new Path(path);
                float f3 = Q9;
                final float f4 = f3 / i2;
                final float f5 = f3 / i3;
                final int i7 = ma9Var.j;
                Utilities.e.b(new Runnable() {
                    @Override
                    public final void run() {
                        Bitmap bitmap;
                        float f6 = f4;
                        float f7 = f5;
                        int i8 = i7;
                        Path path3 = path2;
                        try {
                            int i9 = pa9.Q9;
                            bitmap = Bitmap.createBitmap(i9, i9, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmap);
                            canvas.scale(f6, f7);
                            Paint paint = new Paint(1);
                            paint.setColor(i8);
                            canvas.drawPath(path3, paint);
                            bitmap.prepareToDraw();
                        } catch (Throwable th) {
                            ug4.g(th, true);
                            bitmap = null;
                        }
                        nm.h3(new e49(pa9.this, ma9Var, bitmap, (byte) 4));
                    }
                });
            }
        }
        this.M.clear();
        Y0(obj, f, f2);
        if (!this.k2) {
            this.u2 = j(this.s2, 0.03f, 0.005f);
            this.s2 = AnimationUtils.currentAnimationTimeMillis();
        }
        setPattern(ma9Var);
    }

    public final void J(Canvas canvas, RectF rectF, float f, float f2) {
        RectF rectF2;
        float f3;
        RectF rectF3;
        boolean z;
        float f4;
        char c;
        char c2;
        int i;
        double d;
        float f5;
        float f6;
        if (f2 <= 0.0f) {
            return;
        }
        if (this.J6) {
            float min = Math.min(0.0f, nm.O(wig.a[2][8]));
            rectF3 = this.f6;
            rectF2 = rectF;
            rectF3.set(rectF2);
            rectF3.inset(min, min);
            f3 = f - min;
        } else {
            rectF2 = rectF;
            f3 = f;
            rectF3 = rectF2;
        }
        if (!j0(canvas) && this.i3 != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.i3 != null && this.k3 != null) {
            float f7 = this.p3;
            Matrix matrix = this.n3;
            matrix.setScale(f7, f7);
            float f8 = (-f7) / 2.0f;
            matrix.postTranslate(f8, f8);
            this.k3.setLocalMatrix(matrix);
            Paint paint = this.m3;
            paint.setAlpha((int) (Utilities.l(f2) * 255.0f));
            canvas.drawRoundRect(rectF3, f3, f3, paint);
            paint.setAlpha(255);
        }
        this.I1.rewind();
        this.I1.addRoundRect(rectF3, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.I1);
        float[] fArr = wig.b;
        if (z) {
            f4 = 0.0f;
            c = '\t';
            c2 = 3;
        } else if (vz.q() && j0(canvas)) {
            int i2 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            f4 = 0.0f;
            if (i2 < 0) {
                canvas.saveLayerAlpha(rectF3, (int) (f2 * 255.0f));
            }
            if (this.B6 && this.A6 > 0.004f) {
                canvas.save();
                canvas.scale(8.0f, 8.0f);
                if (this.C6 == null) {
                    this.C6 = aw1.d("qrSheetLift");
                }
                float round = Math.round(this.A6 * 50.0f) / 50.0f;
                c = '\t';
                na9 na9Var = this.n;
                if (na9Var != null) {
                    i = na9Var.b;
                } else {
                    i = 0;
                }
                if (round == this.D6 && this.E6 == 1 && this.F6 == i) {
                    c2 = 3;
                } else {
                    this.D6 = round;
                    this.E6 = 1;
                    this.F6 = i;
                    Object obj = this.C6;
                    if (na9Var != null) {
                        d = so2.h(na9Var.b);
                    } else {
                        d = 0.3d;
                    }
                    c2 = 3;
                    float B = h50.B(fArr[11], 100.0f, round, 1.0f);
                    float max = ((0.5f - (B * 0.5f)) + ((fArr[10] / 100.0f) * round * ((float) Math.max(0.0d, Math.min(1.0d, (0.85d - d) / 0.45d))))) * 255.0f;
                    vz.y(obj, Math.max(0.5f, nm.O(nm.V1(fArr[2], fArr[12], round)) / 8.0f), new float[]{B, 0.0f, 0.0f, 0.0f, max, 0.0f, B, 0.0f, 0.0f, max, 0.0f, 0.0f, B, 0.0f, max, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                }
                Canvas c3 = vz.c((getWidth() + 7) / 8, (getHeight() + 7) / 8, this.C6);
                c3.scale(0.125f, 0.125f);
                vz.j(c3, this.L1);
                vz.m(this.C6);
                vz.j(canvas, this.C6);
                canvas.restore();
            } else {
                c = '\t';
                c2 = 3;
                Object obj2 = this.M1;
                canvas.save();
                canvas.scale(9.0f, 9.0f);
                vz.j(canvas, obj2);
                canvas.restore();
            }
            if (i2 < 0) {
                canvas.restore();
            }
        } else {
            f4 = 0.0f;
            c = '\t';
            c2 = 3;
            H(canvas, rectF3, f2);
        }
        int i3 = this.c9;
        if (i3 == 0) {
            float f9 = fArr[c2];
            if (this.B6) {
                f6 = fArr[c] * this.A6;
            } else {
                f6 = f4;
            }
            i3 = g((f9 + f6) / 100.0f, 16777215);
        }
        Paint paint2 = this.D1;
        paint2.setColor(i3);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * f2));
        canvas.drawRect(rectF3, paint2);
        p99.b(canvas, rectF3, f2);
        boolean z2 = this.B6;
        if (!z2 && !this.J6) {
            f5 = (fArr[21] / 100.0f) * this.k6;
        } else {
            f5 = f4;
        }
        if ((f5 > f4 || fArr[39] > f4) && this.I3 && !z2 && !this.J6) {
            int width = getWidth();
            int height = getHeight();
            float c1 = c1(rectF3.left, rectF3.centerY(), width, height);
            float c12 = c1(rectF3.centerX(), rectF3.centerY(), width, height);
            float c13 = c1(rectF3.right, rectF3.centerY(), width, height);
            if (c1 + c12 + c13 > 0.01f) {
                float f10 = ((fArr[39] * 1.25f) / 100.0f) * this.k6 * 0.1f;
                float f11 = c12 * f10 * f2;
                float centerX = rectF3.centerX();
                L(rectF3.left, centerX, c1 * f10 * f2, f11, canvas, rectF3);
                L(centerX, rectF3.right, f11, f10 * c13 * f2, canvas, rectF3);
            }
        }
        canvas.restore();
        C(canvas, null, rectF2, f, f2);
    }

    public final boolean J0(float r39, float r40, float r41, int r42, int r43, int r44, int r45, int r46, float r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa9.J0(float, float, float, int, int, int, int, int, float):boolean");
    }

    public final void K(Canvas canvas) {
        float f;
        float M;
        int i;
        int i2;
        float f2;
        float f3;
        float f4;
        float f1;
        int i3;
        Bitmap bitmap;
        float f5;
        float M2;
        Canvas canvas2 = canvas;
        if (this.o1 <= 0.001f) {
            return;
        }
        float M3 = nm.M(222.0f);
        float M4 = nm.M(46.0f);
        float M5 = nm.M(54.0f);
        if (this.C0) {
            f = M4 + M4;
        } else {
            f = M4 + M5 + M4;
        }
        int i4 = (this.j1 > 0.5f ? 1 : (this.j1 == 0.5f ? 0 : -1));
        RectF rectF = this.S5;
        if (i4 > 0) {
            M = (rectF.bottom + nm.M(6.0f)) - f;
        } else {
            M = rectF.top - nm.M(6.0f);
        }
        float f6 = M;
        float width = (getWidth() - M3) / 2.0f;
        RectF rectF2 = this.T8;
        rectF2.set(width, f6, M3 + width, f + f6);
        float f7 = this.N8;
        float f8 = this.O8;
        float l = Utilities.l(this.o1);
        float V1 = nm.V1(rectF.left, rectF2.left, f7);
        float V12 = nm.V1(rectF.top, rectF2.top, f8);
        float V13 = nm.V1(rectF.right, rectF2.right, f7);
        float V14 = nm.V1(rectF.bottom, rectF2.bottom, f8);
        RectF rectF3 = this.S8;
        rectF3.set(V1, V12, V13, V14);
        float min = Math.min(rectF3.height() / 2.0f, Math.min(rectF3.width() / 2.0f, nm.V1(rectF.height() / 2.0f, nm.M(22.0f), Utilities.l(f8))));
        float z = zt6.z(this.P8, 9.0f, 1.0f, -0.25f) * nm.M(5.0f);
        float f9 = rectF3.left;
        float f10 = rectF3.top;
        float f11 = rectF3.right;
        float f12 = 1.0f;
        float f13 = rectF3.bottom;
        float centerX = rectF3.centerX();
        this.R8.rewind();
        float f14 = f9 + min;
        this.R8.moveTo(f14, f10);
        float f15 = f11 - min;
        this.R8.lineTo(f15, f10);
        float f16 = f10 + min;
        this.R8.quadTo(f11, f10, f11, f16);
        float f17 = f13 - min;
        this.R8.lineTo(f11, f17);
        this.R8.quadTo(f11, f13, f15, f13);
        float f18 = f13 + z;
        this.R8.cubicTo(nm.V1(f15, centerX, 0.55f), f18, nm.V1(f14, centerX, 0.55f), f18, f14, f13);
        this.R8.quadTo(f9, f13, f9, f17);
        this.R8.lineTo(f9, f16);
        this.R8.quadTo(f9, f10, f14, f10);
        this.R8.close();
        RectF rectF4 = this.K1;
        rectF4.set(f9, f10, f11, Math.max(0.0f, z) + f13);
        Path path = this.R8;
        canvas2.save();
        canvas2.clipPath(path);
        float f19 = 255.0f;
        if (vz.q() && j0(canvas)) {
            Object obj = this.M1;
            canvas2.save();
            canvas2.scale(9.0f, 9.0f);
            vz.j(canvas2, obj);
            canvas2.restore();
        } else if (this.i3 != null) {
            Paint paint = this.l3;
            paint.setAlpha((int) (Utilities.l(1.0f) * 255.0f));
            Bitmap bitmap2 = this.i3;
            if (bitmap2 != null) {
                y(canvas2, bitmap2);
            }
            paint.setAlpha(255);
        } else {
            H(canvas2, rectF4, 1.0f);
        }
        Paint paint2 = this.D1;
        paint2.setColor(352321535);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * 1.0f));
        canvas2.drawRect(rectF4, paint2);
        p99.b(canvas2, rectF4, 1.0f);
        canvas2.restore();
        C(canvas2, path, rectF4, 0.0f, 1.0f);
        canvas2.save();
        canvas2.clipPath(this.R8);
        float f20 = l / 0.3f;
        float l2 = 1.0f - Utilities.l(f20);
        float f21 = 0.004f;
        float f22 = 0.15f;
        boolean z2 = false;
        int i5 = 1;
        if (l2 > 0.004f) {
            canvas2.saveLayerAlpha(rectF4, (int) (l2 * 255.0f));
            float l3 = 1.0f - (Utilities.l(f20) * 0.15f);
            canvas2.scale(l3, l3, rectF.centerX(), rectF.centerY());
            this.c6 = true;
            int width2 = getWidth();
            System.currentTimeMillis();
            B(canvas2, width2);
            this.c6 = false;
            canvas2.restore();
        }
        float centerX2 = rectF3.centerX() - rectF2.centerX();
        float f23 = rectF3.top - rectF2.top;
        float f24 = 0.6f;
        if (Math.abs(this.P8) < 0.6f) {
            centerX2 = Math.round(centerX2);
            f23 = Math.round(f23);
        }
        canvas2.save();
        canvas2.translate(centerX2, f23);
        TextPaint textPaint = this.G1;
        textPaint.setSubpixelText(true);
        textPaint.setLinearText(false);
        boolean z3 = this.B0;
        String M0 = fj6.M0(2131746016, null);
        if (z3) {
            i = 2131746020;
        } else {
            i = 2131746018;
        }
        String[] strArr = {M0, fj6.M0(i, null), fj6.M0(2131746015, null)};
        if (this.B0) {
            i2 = 2131746019;
        } else {
            i2 = 2131746017;
        }
        String[] strArr2 = {null, fj6.M0(i2, null), null};
        int i6 = 0;
        float f25 = f6;
        while (i6 < 3) {
            RectF[] rectFArr = this.H8;
            if (i6 == i5 && this.C0) {
                rectFArr[i6].setEmpty();
                i3 = i6;
                f3 = f19;
                f4 = f21;
            } else {
                if (strArr2[i6] != null) {
                    f2 = M5;
                } else {
                    f2 = M4;
                }
                f3 = f19;
                f4 = f21;
                float f26 = f25 + f2;
                rectFArr[i6].set(rectF2.left, f25, rectF2.right, f26);
                if (this.p1 > 0.5f) {
                    f1 = f1(f22, f24, l);
                } else {
                    f1 = f1(f24, f12, l);
                }
                if (f1 <= f4) {
                    i3 = i6;
                } else {
                    M(canvas2, i6, rectFArr[i6], z2);
                    canvas2.save();
                    float f27 = (f2 / 2.0f) + f25;
                    if (i6 == 2) {
                        i3 = i6;
                        o0(canvas2, this.P1, rectF2.left + nm.M(26.0f), f27, nm.M(20.0f), f1);
                        canvas2 = canvas;
                    } else {
                        i3 = i6;
                        if (i3 == 0) {
                            canvas2 = canvas;
                            o0(canvas2, this.W1, rectF2.left + nm.M(26.0f), f27, nm.M(20.0f), f1);
                        } else {
                            canvas2 = canvas;
                            boolean z4 = this.B0;
                            if (z4) {
                                bitmap = this.X8;
                            } else {
                                bitmap = this.Y8;
                            }
                            if (bitmap != null) {
                                f5 = 26.0f;
                            } else {
                                int round = Math.round(nm.M(22.4f));
                                Bitmap createBitmap = Bitmap.createBitmap(round, round, Bitmap.Config.ALPHA_8);
                                f5 = 26.0f;
                                Canvas canvas3 = new Canvas(createBitmap);
                                float f28 = round / 24.0f;
                                canvas3.scale(f28, f28);
                                Paint paint3 = new Paint(1);
                                Paint.Style style = Paint.Style.STROKE;
                                paint3.setStyle(style);
                                paint3.setStrokeWidth(1.66f);
                                Paint.Cap cap = Paint.Cap.ROUND;
                                paint3.setStrokeCap(cap);
                                paint3.setStrokeJoin(Paint.Join.ROUND);
                                paint3.setColor(-16777216);
                                canvas3.drawCircle(11.0f, 11.0f, 8.0f, paint3);
                                canvas3.drawLine(11.0f, 11.0f, 11.0f, 6.6f, paint3);
                                canvas3.drawLine(11.0f, 11.0f, 7.8f, 11.0f, paint3);
                                if (z4) {
                                    Paint paint4 = new Paint(1);
                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                    canvas3.drawCircle(18.2f, 18.2f, 5.7f, paint4);
                                    Paint paint5 = new Paint(1);
                                    paint5.setColor(-16777216);
                                    canvas3.drawCircle(18.2f, 18.2f, 4.4f, paint5);
                                    paint4.setStyle(style);
                                    paint4.setStrokeWidth(1.4f);
                                    paint4.setStrokeCap(cap);
                                    canvas3.drawLine(16.6f, 16.6f, 19.8f, 19.8f, paint4);
                                    canvas3.drawLine(19.8f, 16.6f, 16.6f, 19.8f, paint4);
                                    this.X8 = createBitmap;
                                } else {
                                    this.Y8 = createBitmap;
                                }
                                bitmap = createBitmap;
                            }
                            float M6 = rectF2.left + nm.M(f5);
                            Paint paint6 = this.Z8;
                            paint6.setColor(-1);
                            paint6.setAlpha((int) (f3 * f1));
                            canvas2.drawBitmap(bitmap, M6 - (bitmap.getWidth() / 2.0f), f27 - (bitmap.getHeight() / 2.0f), paint6);
                        }
                    }
                    textPaint.setTextSize(nm.M(15.0f));
                    textPaint.setColor(-1);
                    textPaint.setAlpha((int) (f1 * f3));
                    String str = strArr[i3];
                    float M7 = rectF2.left + nm.M(52.0f);
                    if (strArr2[i3] != null) {
                        M2 = f27 - nm.M(2.0f);
                    } else {
                        M2 = nm.M(5.0f) + f27;
                    }
                    canvas2.drawText(str, M7, M2, textPaint);
                    if (strArr2[i3] != null) {
                        textPaint.setTextSize(nm.M(12.0f));
                        textPaint.setColor(-1493172225);
                        textPaint.setAlpha((int) (166.0f * f1));
                        canvas2.drawText(strArr2[i3], rectF2.left + nm.M(52.0f), f27 + nm.M(14.0f), textPaint);
                    }
                    canvas2.restore();
                }
                f25 = f26;
            }
            i6 = i3 + 1;
            f19 = f3;
            f21 = f4;
            f22 = 0.15f;
            z2 = false;
            i5 = 1;
            f24 = 0.6f;
            f12 = 1.0f;
        }
        canvas2.restore();
        canvas2.restore();
    }

    public final void K0() {
        if (this.f5 == null && !this.e5) {
            this.e5 = true;
            Utilities.e.b(new ga9(this, so2.p(so2.f(0.4f, N0(), -16777216), 16), (byte) 0));
        }
    }

    public final void L(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        LinearGradient linearGradient;
        float min = Math.min(f3, f4);
        float max = Math.max(f3, f4);
        int i = (min > 0.002f ? 1 : (min == 0.002f ? 0 : -1));
        Paint paint = this.j6;
        if (i > 0) {
            paint.setShader(null);
            paint.setColor(g(min, 16777215));
            canvas.drawRect(f, rectF.top, f2, rectF.bottom, paint);
        }
        float f5 = max - min;
        if (f5 > 0.002f) {
            if (f4 >= f3) {
                linearGradient = this.g6;
            } else {
                linearGradient = this.h6;
            }
            Matrix matrix = this.i6;
            matrix.setScale(f2 - f, 1.0f);
            matrix.postTranslate(f, 0.0f);
            linearGradient.setLocalMatrix(matrix);
            paint.setShader(linearGradient);
            paint.setColor(-1);
            paint.setAlpha((int) (f5 * 255.0f));
            canvas.drawRect(f, rectF.top, f2, rectF.bottom, paint);
            paint.setShader(null);
        }
    }

    public final float L0(float f) {
        if (this.I3 && this.A4 > 0.001f) {
            float f2 = this.z4;
            float[] fArr = wig.b;
            float max = f2 / Math.max(0.3f, fArr[50]);
            if (max <= 4.0f && max >= -4.0f) {
                return Math.min(nm.O(fArr[42]), (nm.M(3.5f) / 2.0f) / 0.607f) * f * max * ((float) Math.exp((-0.5f) * max * max)) * this.A4;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void M(Canvas canvas, int i, RectF rectF, boolean z) {
        boolean z2;
        float X0;
        int i2;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.A9 == i) {
            z2 = true;
        } else {
            z2 = false;
        }
        long[] jArr = this.G9;
        if (!z2) {
            long j = jArr[i];
            if (j == 0) {
                return;
            }
            X0 = this.H9[i] * ((float) Math.exp(((float) (-(currentAnimationTimeMillis - j))) / 180.0f));
        } else {
            X0 = X0(i, currentAnimationTimeMillis);
        }
        if (!z2 && X0 < 0.004f) {
            jArr[i] = 0;
            return;
        }
        float B = mob.B(X0, 2.0f, 3.0f, X0 * X0);
        float min = Math.min(1.0f, ((float) (currentAnimationTimeMillis - this.F9[i])) / 320.0f);
        float f = 1.0f - min;
        float f2 = oq1.f(f, f, f, 1.0f);
        if (!z2 || X0 < 0.996f || min < 1.0f) {
            invalidate();
        }
        float max = Math.max(rectF.left, Math.min(rectF.right, this.D9[i]));
        float max2 = Math.max(rectF.top, Math.min(rectF.bottom, this.E9[i]));
        float max3 = (float) Math.max(Math.hypot(max - rectF.left, max2 - rectF.top), Math.max(Math.hypot(max - rectF.right, max2 - rectF.top), Math.max(Math.hypot(max - rectF.left, max2 - rectF.bottom), Math.hypot(max - rectF.right, max2 - rectF.bottom))));
        if (z) {
            i2 = 335544320;
        } else {
            i2 = 738197503;
        }
        int i3 = (16777215 & i2) | (((int) ((i2 >>> 24) * B)) << 24);
        Paint paint = this.B9;
        paint.setColor(i3);
        this.C9.rewind();
        if (i != 3 && i != 4 && i != 11) {
            if (i < 6 && i != 5) {
                this.C9.addRect(rectF, Path.Direction.CW);
            } else {
                float min2 = Math.min(nm.M(20.0f), rectF.height() / 2.0f);
                this.C9.addRoundRect(rectF, min2, min2, Path.Direction.CW);
            }
        } else {
            this.C9.addOval(rectF, Path.Direction.CW);
        }
        canvas.save();
        canvas.clipPath(this.C9);
        canvas.drawCircle(max, max2, Math.max(nm.M(6.0f), max3 * f2), paint);
        canvas.restore();
    }

    public final void M0(int i, na9 na9Var, int i2, int i3) {
        int i4 = i * 7;
        byte b = na9Var.a;
        float[] fArr = this.t3;
        if (b == 0 && na9Var.f == P9) {
            fArr[i4] = 0.0f;
            fArr[i4 + 1] = 0.0f;
            fArr[i4 + 2] = 0.0f;
            float f = T9;
            fArr[i4 + 3] = f;
            float f2 = U9;
            fArr[i4 + 4] = f2;
            fArr[i4 + 5] = 1.0f / ((i3 * f2) + (i2 * f));
            fArr[i4 + 6] = 0.5f;
        } else {
            fArr[i4] = 1.0f;
            fArr[i4 + 1] = i2 / 2.0f;
            fArr[i4 + 2] = (l() / 2.0f) + m();
            fArr[i4 + 3] = 0.0f;
            fArr[i4 + 4] = 0.0f;
            fArr[i4 + 5] = 1.0f / (((float) Math.hypot(i2, i3)) * 0.62f);
            fArr[i4 + 6] = 0.55f;
        }
        int i5 = i * 3;
        int i6 = na9Var.b;
        int[] iArr = this.v3;
        iArr[i5] = i6;
        iArr[i5 + 1] = na9Var.g;
        iArr[i5 + 2] = na9Var.c;
    }

    public final void N(android.graphics.Canvas r67, int r68, int r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa9.N(android.graphics.Canvas, int, int):void");
    }

    public final int N0() {
        na9 na9Var = this.n;
        if (na9Var == null) {
            return -16777216;
        }
        if (this.s < 1.0f && this.r != null) {
            float l = (l() / 2.0f) + m();
            float l2 = Utilities.l(((((((float) Math.hypot(Math.max(this.x, getWidth() - this.x), Math.max(this.y, getHeight() - this.y))) + nm.M(60.0f)) * x1(this.s)) - ((float) Math.hypot((getWidth() / 2.0f) - this.x, l - this.y))) + nm.M(80.0f)) / nm.M(160.0f));
            int i = this.r.e;
            int i2 = this.n.e;
            float B = mob.B(l2, 2.0f, 3.0f, l2 * l2);
            double[] dArr = this.A3;
            so2.k(i, dArr);
            double[] dArr2 = this.B3;
            so2.k(i2, dArr2);
            double d = B;
            double[] dArr3 = this.C3;
            if (dArr3.length == 3) {
                double d2 = 1.0d - d;
                double d3 = (dArr2[0] * d) + (dArr[0] * d2);
                dArr3[0] = d3;
                double d4 = (dArr2[1] * d) + (dArr[1] * d2);
                dArr3[1] = d4;
                double d5 = (dArr2[2] * d) + (dArr[2] * d2);
                dArr3[2] = d5;
                return so2.b(d3, d4, d5);
            }
            ej6.j("outResult must have a length of 3.");
            return 0;
        }
        return na9Var.e;
    }

    public final void O(float f, float f2, float f3, int i, Canvas canvas, boolean z) {
        PorterDuffColorFilter m1 = m1(i);
        qa9 qa9Var = this.Y1;
        qa9Var.setColorFilter(m1);
        qa9Var.setAlpha(255);
        float f4 = f3 / 2.0f;
        float f5 = f2 - f4;
        float f6 = f + f3;
        float f7 = f2 + f4;
        qa9Var.setBounds((int) f, (int) f5, (int) f6, (int) f7);
        if (!z) {
            qa9Var.draw(canvas);
            return;
        }
        float f8 = f3 * 0.095f;
        float f9 = (0.28f * f3) + f;
        float f10 = f2 - (0.21f * f3);
        float f11 = (0.74f * f3) + f;
        float f12 = (0.25f * f3) + f2;
        float M = f - nm.M(2.0f);
        float M2 = f5 - nm.M(2.0f);
        float M3 = f6 + nm.M(2.0f);
        float M4 = f7 + nm.M(2.0f);
        RectF rectF = this.e6;
        rectF.set(M, M2, M3, M4);
        canvas.saveLayer(rectF, null);
        qa9Var.draw(canvas);
        Paint paint = this.d2;
        paint.setStrokeWidth((0.065f * f3 * 2.0f) + f8);
        canvas.drawLine(f9, f10, f11, f12, paint);
        canvas.restore();
        Paint paint2 = this.E1;
        paint2.setColor(i);
        paint2.setStrokeWidth(f8);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawLine(f9, f10, f11, f12, paint2);
        paint2.setStrokeCap(Paint.Cap.BUTT);
    }

    public final void O0() {
        this.c2.y(false);
        Bitmap bitmap = this.b3;
        if (bitmap != null) {
            bitmap.recycle();
            this.b3 = null;
        }
        ic9 ic9Var = this.j9;
        if (ic9Var != null) {
            ic9Var.y(false);
            this.j9 = null;
        }
        ic9 ic9Var2 = this.u8;
        if (ic9Var2 != null) {
            ic9Var2.y(false);
            this.u8 = null;
        }
        cn cnVar = this.t8;
        if (cnVar != null) {
            cnVar.o(this);
            this.t8 = null;
            this.v8 = 0L;
        }
        P0(this.J);
        P0(this.K);
        removeCallbacks(this.y9);
        y6b y6bVar = this.n2;
        if (y6bVar != null) {
            y6bVar.f();
        }
        VelocityTracker velocityTracker = this.o0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.o0 = null;
        }
        VelocityTracker velocityTracker2 = this.v9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.v9 = null;
        }
        HashMap hashMap = this.S7;
        for (cn cnVar2 : hashMap.values()) {
            cnVar2.o(this);
        }
        for (Drawable drawable : this.N.values()) {
            if (drawable instanceof cn) {
                ((cn) drawable).o(this);
            }
        }
        hashMap.clear();
        HashMap hashMap2 = this.T7;
        for (oa9 oa9Var : hashMap2.values()) {
            an anVar = oa9Var.a;
            if (anVar != null) {
                anVar.b();
            }
        }
        hashMap2.clear();
    }

    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.t1 != null && f4 > 0.004f) {
            TextPaint textPaint = this.D2;
            textPaint.setTextSize(nm.M(15.0f));
            textPaint.setColor(-1);
            textPaint.setAlpha((int) (f4 * 255.0f));
            canvas.drawText(this.t1, ((f + f3) - nm.M(16.0f)) - textPaint.measureText(this.t1), f2 + nm.M(5.0f), textPaint);
            textPaint.setAlpha(255);
        }
    }

    public final void P0(ma9 ma9Var) {
        if (ma9Var != null) {
            cn cnVar = ma9Var.c;
            if (cnVar != null) {
                cnVar.o(this);
            }
            cn cnVar2 = ma9Var.d;
            if (cnVar2 != null && !this.S7.containsValue(cnVar2)) {
                ma9Var.d.o(this);
            }
            ma9Var.G = true;
            o99 o99Var = ma9Var.F;
            if (o99Var != null) {
                o99Var.e = true;
                ex7.f(o99Var.a).n(o99Var, ex7.a2);
                ma9Var.F = null;
            }
        }
    }

    public final void Q(float f, float f2, float f3, Canvas canvas, boolean z) {
        Canvas canvas2;
        Canvas canvas3;
        Drawable drawable;
        float f4;
        float f5;
        if (this.f9 != 0) {
            if (z) {
                float M = f2 - nm.M(10.0f);
                Paint.Style style = Paint.Style.STROKE;
                Paint paint = this.a9;
                paint.setStyle(style);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeWidth(nm.M(2.0f));
                paint.setColor(-1);
                paint.setAlpha(255);
                float M2 = ((f + nm.M(26.0f)) - nm.M(10.0f)) + nm.M(10.0f);
                float M3 = M + nm.M(11.0f);
                float M4 = nm.M(7.25f);
                float f6 = 1.0f;
                if (f3 >= 0.0f) {
                    float l = 1.0f - Utilities.l(f3 / 0.42f);
                    float f7 = oq1.f(l, l, l, 1.0f);
                    if (f3 < 0.6f) {
                        float f8 = 1.0f - (f3 / 0.6f);
                        f5 = (1.0f - ((f8 * f8) * f8)) * 364.0f;
                    } else {
                        float l2 = Utilities.l((f3 - 0.6f) / 0.12f);
                        f5 = 364.0f - ((3.0f - (l2 * 2.0f)) * ((4.0f * l2) * l2));
                    }
                    f4 = f5;
                    f6 = f7;
                } else {
                    f4 = 0.0f;
                }
                float f9 = M3 - M4;
                RectF rectF = this.b9;
                rectF.set(M2 - M4, f9, M2 + M4, M4 + M3);
                canvas.drawArc(rectF, -82.0f, f6 * 344.0f, false, paint);
                canvas.drawLine(M2, f9, M2, M + nm.M(2.2f), paint);
                double radians = Math.toRadians(f4 - 90.0f);
                canvas3 = canvas;
                canvas3.drawLine(M2, M3, oq1.e(3.8f, (float) Math.cos(radians), M2), oq1.e(3.8f, (float) Math.sin(radians), M3), paint);
                paint.setStyle(Paint.Style.FILL);
                canvas3.drawCircle(M2, M3, nm.O(1.2f), paint);
            } else {
                canvas3 = canvas;
                if (n()) {
                    ic9 o1 = o1();
                    int M5 = nm.M(28.0f);
                    float f10 = M5 / 2.0f;
                    int i = (int) (f2 - f10);
                    o1.setBounds((int) ((f + nm.M(26.0f)) - f10), i, ((int) ((f + nm.M(26.0f)) - f10)) + M5, M5 + i);
                    o1.draw(canvas3);
                } else {
                    int i2 = this.f9;
                    if (i2 == 2131232129) {
                        ic9 p1 = p1();
                        int M6 = nm.M(28.0f);
                        float f11 = M6 / 2.0f;
                        int i3 = (int) (f2 - f11);
                        p1.setBounds((int) ((f + nm.M(26.0f)) - f11), i3, ((int) ((f + nm.M(26.0f)) - f11)) + M6, M6 + i3);
                        p1.draw(canvas3);
                    } else {
                        if (i2 == 2131232357) {
                            drawable = this.W1;
                        } else if (i2 == 2131232118) {
                            drawable = this.O1;
                        } else {
                            drawable = this.X1;
                        }
                        o0(canvas3, drawable, f + nm.M(26.0f), f2, nm.M(20.0f), 1.0f);
                        canvas2 = canvas3;
                    }
                }
            }
            canvas2 = canvas3;
        } else {
            canvas2 = canvas;
            ic9 q1 = q1();
            int M7 = nm.M(27.0f);
            float f12 = M7 / 2.0f;
            int i4 = (int) (f2 - f12);
            q1.setBounds((int) ((f + nm.M(26.0f)) - f12), i4, ((int) ((f + nm.M(26.0f)) - f12)) + M7, M7 + i4);
            q1.draw(canvas2);
        }
        TextPaint textPaint = this.G1;
        textPaint.setColor(-1);
        float f13 = this.w1;
        if (f13 <= 0.0f) {
            f13 = nm.M(15.0f);
        }
        textPaint.setTextSize(f13);
        String str = this.d9;
        float M8 = f + nm.M(48.0f);
        float M10 = f2 + nm.M(5.0f);
        if (this.F2 != null && str.equals(this.G2)) {
            StaticLayout staticLayout = this.F2;
            canvas2.save();
            y69.m(staticLayout.getLineBaseline(staticLayout.getLineCount() - 1) + staticLayout.getLineBaseline(0), 2.0f, M10, M8, canvas2);
            staticLayout.draw(canvas2);
            canvas2.restore();
            return;
        }
        int indexOf = str.indexOf(10);
        if (indexOf >= 0) {
            canvas.drawText(str, 0, indexOf, M8, M10 - nm.M(9.0f), (Paint) textPaint);
            canvas.drawText(str, indexOf + 1, str.length(), M8, M10 + nm.M(9.0f), (Paint) textPaint);
            return;
        }
        Canvas canvas4 = canvas2;
        if (!s0(str)) {
            canvas4.drawText(str, M8, M10, textPaint);
            return;
        }
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = this.D2;
        textPaint2.setTextSize(textSize);
        textPaint2.setColor(textPaint.getColor());
        canvas4.drawText(this.A2, M8, M10, textPaint);
        float measureText = textPaint.measureText(this.A2) + M8;
        canvas4.drawText(this.B2, measureText, M10, textPaint2);
        canvas4.drawText(this.C2, textPaint2.measureText(this.B2) + measureText, M10, textPaint);
    }

    public final void Q0() {
        int i = this.A9;
        if (i >= 0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.H9[i] = X0(i, currentAnimationTimeMillis);
            this.G9[i] = currentAnimationTimeMillis;
            invalidate();
        }
        this.A9 = -1;
    }

    public final void R(android.graphics.Canvas r39, int r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa9.R(android.graphics.Canvas, int, long):void");
    }

    public final void R0() {
        float f = this.i0;
        if (f == 0.0f && this.j0 == 0.0f) {
            return;
        }
        this.m0 = f;
        this.n0 = this.j0;
        this.d0 = AnimationUtils.currentAnimationTimeMillis();
        this.b0 = true;
    }

    public final void S0() {
        int i = this.e8;
        if (i >= 0 && this.g8 < this.f8) {
            this.h8 = j1(i);
            this.g8 = AnimationUtils.currentAnimationTimeMillis();
            invalidate();
        }
    }

    public final float T(float f) {
        float f2;
        if (this.Z4 >= 1.0f) {
            return 1.0f;
        }
        if (this.c5) {
            f2 = 0.85f;
        } else {
            f2 = 0.92f;
        }
        return nm.V1(f2, 1.0f, f);
    }

    public final android.graphics.Bitmap T0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa9.T0():android.graphics.Bitmap");
    }

    public final Drawable U(String str) {
        HashMap hashMap = this.N;
        Drawable drawable = (Drawable) hashMap.get(str);
        if (drawable == null) {
            drawable = oz3.g(str);
            if (drawable == null) {
                drawable = oz3.g(str.replace("️", ""));
            }
            if (drawable != null) {
                hashMap.put(str, drawable);
            }
        }
        return drawable;
    }

    public final void U0(String str) {
        boolean z;
        if (this.z0) {
            int M = nm.M(12.0f) + nm.M(8.0f);
            this.y2 = this.P0.c() + nm.M(2.0f) + M + nm.M(11.0f);
            this.z0 = false;
            this.E0 = false;
            if (this.F0 * this.K0 > 0.001f) {
                z = true;
            } else {
                z = false;
            }
            this.x2 = z;
            this.v2 = AnimationUtils.currentAnimationTimeMillis();
            this.G0 = this.F0;
            this.H0 = 0.0f;
            this.I0 = System.currentTimeMillis();
            z89 z89Var = this.x0;
            if (z89Var != null) {
                i1(z89Var);
            }
            t1(true);
            if (str != null) {
                d1(0, str, null);
            }
            i0();
            this.e = null;
            this.y0 = null;
            h39 h39Var = this.c;
            if (h39Var != null) {
                h39Var.G0(0);
            }
        }
    }

    public final Bitmap V(cn cnVar) {
        Bitmap m;
        tm tmVar = cnVar.k;
        if (tmVar != null) {
            ic9 x = tmVar.x();
            if (x != null) {
                if (!this.d3) {
                    x.R(0L);
                }
                if (x.q()) {
                    if (x.U != null) {
                        return x.U;
                    }
                    if (x.V == null) {
                        return null;
                    }
                    return x.V;
                }
            } else {
                rn l = tmVar.l();
                if (l != null) {
                    if (!this.d3) {
                        l.D(System.currentTimeMillis());
                    }
                    if (l.s()) {
                        return l.m();
                    }
                } else if (tmVar.B() && tmVar.D() && (m = tmVar.m()) != null && !m.isRecycled()) {
                    return m;
                }
            }
        }
        return null;
    }

    public final float V0() {
        if (this.k1 < 0.5f) {
            return 1.0f;
        }
        return Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - this.S2)) / 420.0f);
    }

    public final defpackage.ma9 W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa9.W():ma9");
    }

    public final void X(ma9 ma9Var) {
        TLRPC.Document document;
        if (ma9Var != null && !ma9Var.G && ma9Var.a == 2 && ma9Var.F == null && (document = ma9Var.A) != null) {
            ma9Var.F = new o99(this.b, document, ma9Var.B, nm.M(48.0f), new ca5(this, ma9Var, (byte) 28));
        }
    }

    public final float X0(int i, long j) {
        return 1.0f - ((1.0f - this.I9[i]) * ((float) Math.exp(((float) (-(j - this.F9[i]))) / 90.0f)));
    }

    public final boolean Y(Bitmap bitmap) {
        float[] fArr = wig.b;
        float f = fArr[36];
        float f2 = fArr[38];
        float f3 = fArr[24];
        if (this.b4 != null && this.c4 == bitmap && f == this.d4 && f2 == this.e4 && f3 == this.f4) {
            return true;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return false;
        }
        this.c4 = bitmap;
        this.d4 = f;
        this.e4 = f2;
        this.f4 = f3;
        Bitmap bitmap2 = this.b4;
        if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || this.b4.getHeight() != bitmap.getHeight()) {
            this.b4 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        }
        this.b4.eraseColor(0);
        Canvas canvas = new Canvas(this.b4);
        double radians = Math.toRadians(f3);
        float f4 = (float) (-Math.cos(radians));
        float f5 = (float) (-Math.sin(radians));
        float O = nm.O(f);
        float O2 = nm.O(f2);
        float f6 = f4 * O2;
        float f7 = O2 * f5;
        canvas.drawBitmap(bitmap, f6, f7, (Paint) null);
        canvas.drawBitmap(bitmap, f6 - (f4 * O), f7 - (f5 * O), this.g4);
        return true;
    }

    public final void Y0(na9 na9Var, float f, float f2) {
        if (na9Var != null) {
            this.k7 = W0(na9Var.c);
        }
        if (this.k2) {
            if (this.r != null) {
                this.r = null;
            }
            this.n = na9Var;
            this.s = 1.0f;
            invalidate();
            return;
        }
        this.r = this.n;
        this.n = na9Var;
        this.s = 0.0f;
        this.w = System.currentTimeMillis();
        this.x = f;
        this.y = f2;
        this.u0++;
        i0();
        invalidate();
    }

    public final void Z(ma9 ma9Var) {
        cn cnVar;
        tm tmVar;
        if (ma9Var != null && ma9Var.e == null && (cnVar = ma9Var.c) != null) {
            o99 o99Var = ma9Var.F;
            if ((o99Var == null || o99Var.h) && (tmVar = cnVar.k) != null && tmVar.B() && tmVar.D()) {
                int M = nm.M(48.0f);
                Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                ma9Var.c.setBounds(0, 0, M, M);
                ma9Var.c.setColorFilter(null);
                ma9Var.c.setAlpha(255);
                tmVar.l1 = 1.0f;
                ma9Var.c.draw(canvas);
                E0(ma9Var, createBitmap);
            }
        }
    }

    public final String a0() {
        String M0 = fj6.M0(2131746010, null);
        if (!M0.equals(this.z2)) {
            this.z2 = M0;
            Matcher matcher = Pattern.compile("\\d+").matcher(M0);
            if (matcher.find()) {
                this.A2 = M0.substring(0, matcher.start());
                this.B2 = matcher.group();
                this.C2 = M0.substring(matcher.end());
            } else {
                this.A2 = M0;
                this.C2 = "";
                this.B2 = "";
            }
        }
        return this.z2;
    }

    public final float a1() {
        return (getHeight() - this.E3) - nm.M(10.0f);
    }

    public final float b(double d) {
        float f = this.J4;
        double sin = Math.sin((f * 78.233d) + (((f * 17.31d) + d) * 12.9898d)) * 43758.5453d;
        return ((float) (sin - Math.floor(sin))) * 300.0f;
    }

    public final float b1() {
        float M;
        float max = Math.max(nm.M(160.0f), a1() - ((((l() + (nm.M(51.0f) + this.D3)) + nm.M(24.0f)) + nm.M(11.0f)) + nm.M(13.0f)));
        if (this.l1 == 2 && this.B1) {
            ArrayList arrayList = this.z1;
            if (arrayList.size() <= 3) {
                float width = ((getWidth() - (nm.M(10.0f) << 1)) - nm.M(8.0f)) / 3.0f;
                if (arrayList.isEmpty()) {
                    M = nm.M(286.0f);
                } else {
                    M = nm.M(8.0f) + width;
                }
                max = Math.min(max, M);
            }
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f = this.Z2;
        if (f >= 0.0f && this.j1 >= 0.01f) {
            if (f != max) {
                long min = Math.min(64L, Math.max(0L, currentAnimationTimeMillis - this.a3));
                float f2 = this.Z2;
                float z = sh4.z(1.0f, (float) Math.exp(((float) (-min)) / 140.0f), max - f2, f2);
                this.Z2 = z;
                if (Math.abs(max - z) < 0.5f) {
                    this.Z2 = max;
                } else {
                    invalidate();
                }
            }
        } else {
            this.Z2 = max;
        }
        this.a3 = currentAnimationTimeMillis;
        return this.Z2;
    }

    public final void c() {
        na9 na9Var;
        Runnable runnable = this.i2;
        if (runnable != null) {
            runnable.run();
        }
        if (!this.j2 && !this.M.isEmpty() && (na9Var = this.n) != null && (na9Var.a != 0 || this.J.a == 2)) {
            this.c8 = AnimationUtils.currentAnimationTimeMillis();
            this.Z7 = -1;
            this.X7 = 0.0f;
            setSceneFromCard(t(this.V7));
        }
        setPattern(W());
        if (!this.k2) {
            this.v0 = AnimationUtils.currentAnimationTimeMillis();
        }
        B0();
    }

    public final float c1(float f, float f2, int i, int i2) {
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        float f7;
        float f8;
        float asin;
        if (!this.I3) {
            return 0.0f;
        }
        float f9 = i;
        float f10 = f - (f9 / 2.0f);
        float f11 = this.R3;
        float f12 = i2;
        float f13 = f2 - (f12 / 2.0f);
        float f14 = (this.S3 * f13) + (f10 * f11);
        float f15 = 1.0f;
        float max = Math.max(1.0f, ((Math.abs(this.S3) * f12) + (Math.abs(f11) * f9)) / 2.0f);
        float[] fArr = wig.b;
        float f16 = fArr[19] / 100.0f;
        if (f16 > 0.0f) {
            float f17 = this.S3;
            float max2 = ((f13 * this.R3) + (f10 * (-f17))) / Math.max(1.0f, ((Math.abs(this.R3) * f12) + (Math.abs(f17) * f9)) / 2.0f);
            f14 -= ((f16 * f9) * max2) * max2;
        }
        float f18 = (f14 - this.G3) / this.H3;
        float f19 = fArr[20] / 100.0f;
        if (f19 > 0.0f) {
            f18 += (((((float) Math.asin(zt6.z(f14, max, 1.0f, -1.0f))) - Math.max(-2.1991148f, Math.min(2.1991148f, (this.G3 / max) * 1.5707964f))) / ((this.H3 / max) * 1.5707964f)) - f18) * f19;
            f3 = y69.d(1.0f, (float) Math.cos(Math.max(-1.5707964f, Math.min(1.5707964f, asin))), (f19 * fArr[31]) / 100.0f, 1.0f);
        } else {
            f3 = 1.0f;
        }
        this.x4 = f18;
        float f20 = this.O3;
        this.y4 = f20 * f3;
        float f21 = fArr[34] / 100.0f;
        int i4 = (f18 > 4.0f ? 1 : (f18 == 4.0f ? 0 : -1));
        if ((i4 > 0 || f18 < -4.0f) && f21 <= 0.0f) {
            this.v4 = 0.0f;
            return 0.0f;
        }
        float f22 = fArr[32];
        float f23 = f18 / fArr[29];
        ma9 ma9Var = this.J;
        if (ma9Var != null && ma9Var.a == 1) {
            f15 = 0.7f;
        }
        float f24 = f3 * f15;
        if (f23 <= 4.0f && f23 >= -4.0f) {
            float abs = Math.abs(f23);
            f4 = 0.0f;
            f5 = f24;
            f6 = 4.0f;
            i3 = i4;
            f7 = f20 * f24 * ((float) Math.exp(Math.pow(abs, f22) * (-0.5d)));
        } else {
            f4 = 0.0f;
            f5 = f24;
            f6 = 4.0f;
            i3 = i4;
            f7 = 0.0f;
        }
        this.v4 = f7;
        float f25 = fArr[28] / 100.0f;
        if (i3 <= 0 && f18 >= -4.0f) {
            f8 = (float) Math.exp(Math.pow(Math.abs(f18), f22) * (-0.5d));
        } else {
            f8 = f4;
        }
        float f26 = f25 * f8;
        if (f21 > f4) {
            float f27 = f18 - fArr[33];
            if (f27 < f6 && f27 > -4.0f) {
                f26 += f21 * ((float) Math.exp(Math.pow(Math.abs(f27), f22) * (-0.5d)));
            }
        }
        return this.O3 * f5 * f26;
    }

    public final void d(int i) {
        boolean z = true;
        this.j2 = true;
        if (this.J.a == 0) {
            z = false;
        }
        this.M.clear();
        this.X7 = 0.0f;
        this.V7 = i;
        na9 na9Var = this.n;
        if (na9Var == null || na9Var.a != 0 || na9Var.f != i) {
            setSceneFromCard(t(i));
        }
        if (z) {
            setPattern(new ma9());
        }
        Runnable runnable = this.i2;
        if (runnable != null) {
            runnable.run();
        }
        this.j2 = false;
    }

    public final void d1(int i, String str, String str2) {
        int i2;
        long currentTimeMillis = 0 - System.currentTimeMillis();
        if (currentTimeMillis > 0) {
            postDelayed(new ya6(this, i, str, str2, (byte) 22), currentTimeMillis);
            return;
        }
        this.r1 = i;
        this.q1 = str;
        this.s1 = str2;
        long currentTimeMillis2 = System.currentTimeMillis();
        if (str2 != null) {
            i2 = 4000;
        } else {
            i2 = 2800;
        }
        this.y1 = currentTimeMillis2 + i2;
        invalidate();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        String str;
        int i2 = -1;
        if (z && w41.h != null) {
            int i3 = 0;
            while (true) {
                int[] iArr = w41.h;
                if (i3 >= iArr.length) {
                    break;
                } else if (iArr[i3] == i) {
                    i2 = i3;
                    break;
                } else {
                    i3++;
                }
            }
        }
        if (i2 < 0) {
            i2 = O9;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            this.j2 = true;
            this.V7 = i2;
            na9 na9Var = this.n;
            if (na9Var == null || na9Var.a != 0 || na9Var.f != i2) {
                setSceneFromCard(t(i2));
            }
            this.X7 = 0.0f;
            ArrayList arrayList2 = this.M;
            arrayList2.clear();
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                if (arrayList2.size() >= 6) {
                    break;
                } else if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                    long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
                    String n = zt6.n(j, "c:");
                    HashMap hashMap = this.N;
                    if (!hashMap.containsKey(n)) {
                        cn m = cn.m(this.b, j, null, 2);
                        m.b(this);
                        hashMap.put(n, m);
                    }
                    if (!arrayList2.contains(n)) {
                        arrayList2.add(n);
                    }
                } else if (reaction instanceof TLRPC.TL_reactionEmoji) {
                    TLRPC.TL_reactionEmoji tL_reactionEmoji = (TLRPC.TL_reactionEmoji) reaction;
                    if (!TextUtils.isEmpty(tL_reactionEmoji.emoticon)) {
                        String str2 = tL_reactionEmoji.emoticon;
                        if (str2 != null && !str2.startsWith("c:")) {
                            str = str2.replace("️", "");
                        } else {
                            str = str2;
                        }
                        this.h2.put(str, str2);
                        if (!arrayList2.contains(str)) {
                            arrayList2.add(str);
                        }
                    }
                }
            }
            c();
            this.j2 = false;
            return;
        }
        d(i2);
    }

    public final void e0(int[] iArr, int i) {
        iArr[0] = -7829368;
        iArr[1] = -11184811;
        iArr[2] = -13421773;
        ArrayList<xrc> arrayList = ((TL_stars.TL_starGiftUnique) this.z1.get(i)).attributes;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            xrc xrcVar = arrayList.get(i2);
            i2++;
            xrc xrcVar2 = xrcVar;
            if (xrcVar2 instanceof jsc) {
                jsc jscVar = (jsc) xrcVar2;
                iArr[0] = jscVar.center_color | (-16777216);
                iArr[1] = jscVar.edge_color | (-16777216);
                iArr[2] = jscVar.pattern_color | (-16777216);
            }
        }
    }

    public final float f(float f, float f2, float f3) {
        float z = sh4.z(f2, f, 1.0f - ((float) Math.pow(1.0f - f3, this.h3)), f);
        if (Math.abs(f2 - z) < 0.002f) {
            return f2;
        }
        return z;
    }

    public final int f0() {
        int size = this.z1.size();
        if (!this.B1 || size <= 0 || size >= 3) {
            return 3;
        }
        return size;
    }

    public final cn g0(long j, TLRPC.Document document) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.S7;
        cn cnVar = (cn) hashMap.get(valueOf);
        if (cnVar == null) {
            cn l = cn.l(this.b, 24, document);
            l.b(this);
            hashMap.put(Long.valueOf(j), l);
            return l;
        }
        return cnVar;
    }

    public String getCurrentLink() {
        String str;
        if (this.z0 && (str = this.e) != null && this.y0 != null) {
            return str;
        }
        if (this.x0 != null) {
            return this.d;
        }
        return null;
    }

    public ArrayList<TLRPC.Reaction> getPickedEmoji() {
        ArrayList<TLRPC.Reaction> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.M;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String str = (String) obj;
            if (str.startsWith("c:")) {
                try {
                    TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
                    tL_reactionCustomEmoji.document_id = Long.parseLong(str.substring(2));
                    arrayList.add(tL_reactionCustomEmoji);
                } catch (NumberFormatException unused) {
                }
            } else {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                String str2 = (String) this.h2.get(str);
                if (str2 != null) {
                    str = str2;
                }
                tL_reactionEmoji.emoticon = str;
                arrayList.add(tL_reactionEmoji);
            }
        }
        return arrayList;
    }

    public int getThemeBackdropIndex() {
        na9 na9Var = this.n;
        if (na9Var != null && na9Var.a == 0) {
            return na9Var.f;
        }
        return -1;
    }

    public TL_stars.TL_starGiftUnique getThemeGift() {
        int i;
        ma9 ma9Var = this.J;
        if (ma9Var.a == 2 && (i = ma9Var.q) >= 0) {
            ArrayList arrayList = this.z1;
            if (i < arrayList.size()) {
                return (TL_stars.TL_starGiftUnique) arrayList.get(this.J.q);
            }
            return null;
        }
        return null;
    }

    public long getThemeGiftSavedId() {
        Long l;
        TL_stars.TL_starGiftUnique themeGift = getThemeGift();
        if (themeGift != null) {
            l = (Long) this.C1.get(Long.valueOf(themeGift.id));
        } else {
            l = null;
        }
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final boolean h0() {
        if (this.B1 && this.z1.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i0() {
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void i1(z89 z89Var) {
        a99 a99Var = this.w0;
        if (a99Var.q == 2 && a99Var.o < 1.0f) {
            a99Var.m = z89Var;
            invalidate();
            return;
        }
        postDelayed(new n99(this, z89Var, (byte) 8), 40L);
    }

    public final boolean j0(Canvas canvas) {
        if (i()) {
            if ((this.b5 || this.e2) && canvas.isHardwareAccelerated() && vz.p(this.M1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final float j1(int i) {
        if (i != this.e8) {
            return 1.0f;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        long j = this.g8;
        long j2 = this.f8;
        if (j < j2) {
            float l = 1.0f - Utilities.l(((float) (currentAnimationTimeMillis - j2)) / 110.0f);
            return 1.0f - ((1.0f - (l * l)) * 0.08f);
        }
        double g1 = g1(((float) (currentAnimationTimeMillis - j)) / 1000.0f, 0.6d, 0.28d);
        if (currentAnimationTimeMillis - this.g8 > 900) {
            this.e8 = -1;
            return 1.0f;
        }
        float f = this.h8;
        return ((1.0f - f) * ((float) g1)) + f;
    }

    public final float l() {
        return nm.V1(1.07f, 1.0f, this.M2) * getWidth() * 0.745f;
    }

    public final void l0() {
        if (this.d9 == null) {
            this.y1 = 0L;
            return;
        }
        this.y1 = 0L;
        if (this.W8) {
            this.W8 = false;
            this.V8 = AnimationUtils.currentAnimationTimeMillis();
        }
        this.e9 = true;
        invalidate();
    }

    public final oa9 l1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        Long valueOf = Long.valueOf(tL_starGiftUnique.id);
        HashMap hashMap = this.T7;
        oa9 oa9Var = (oa9) hashMap.get(valueOf);
        oa9 oa9Var2 = oa9Var;
        if (oa9Var == null) {
            ?? obj = new Object();
            ArrayList<xrc> arrayList = tL_starGiftUnique.attributes;
            int size = arrayList.size();
            TLRPC.Document document = null;
            int i = 0;
            while (i < size) {
                xrc xrcVar = arrayList.get(i);
                i++;
                xrc xrcVar2 = xrcVar;
                if (xrcVar2 instanceof psc) {
                    document = ((psc) xrcVar2).document;
                }
            }
            if (document != null) {
                an anVar = new an(nm.M(28.0f), this);
                obj.a = anVar;
                anVar.i(document, false);
                obj.a.a();
                obj.b = document.id;
            }
            hashMap.put(Long.valueOf(tL_starGiftUnique.id), obj);
            oa9Var2 = obj;
        }
        return oa9Var2;
    }

    public final float m() {
        float max = ((1.0f - Math.max(this.T2, this.M2)) * nm.M(16.0f)) + (((getHeight() * 0.468f) - (l() / 2.0f)) - nm.M(15.0f));
        float a1 = (((a1() - b1()) - nm.M(13.0f)) - (nm.M(35.0f) * Math.max(this.T2, this.M2))) - l();
        return nm.V1(max, Math.max(nm.M(51.0f) + this.D3, Math.min(max, a1)), this.j1);
    }

    public final PorterDuffColorFilter m1(int i) {
        SparseArray sparseArray = this.n7;
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) sparseArray.get(i);
        if (porterDuffColorFilter == null) {
            if (sparseArray.size() > 96) {
                sparseArray.clear();
            }
            PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            sparseArray.put(i, porterDuffColorFilter2);
            return porterDuffColorFilter2;
        }
        return porterDuffColorFilter;
    }

    public final boolean n() {
        String str;
        if (this.f9 == 2131232357 && (str = this.d9) != null && !s0(str)) {
            return true;
        }
        return false;
    }

    public final boolean n0(float f, float f2) {
        if (this.t1 != null && this.W8) {
            RectF rectF = this.U8;
            if (!rectF.isEmpty()) {
                float f3 = rectF.right;
                TextPaint textPaint = this.D2;
                textPaint.setTextSize(nm.M(15.0f));
                RectF rectF2 = this.u1;
                rectF2.set((f3 - textPaint.measureText(this.t1)) - nm.M(28.0f), rectF.top - nm.M(6.0f), rectF.right + nm.M(6.0f), rectF.bottom + nm.M(6.0f));
                return rectF2.contains(f, f2);
            }
            return false;
        }
        return false;
    }

    public final float o() {
        return l() + m() + nm.M(24.0f);
    }

    public final void o0(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        drawable.setColorFilter(m1(-1));
        drawable.setAlpha((int) (f4 * 255.0f));
        float f5 = f3 / 2.0f;
        drawable.setBounds((int) (f - f5), (int) (f2 - f5), (int) (f + f5), (int) (f2 + f5));
        drawable.draw(canvas);
    }

    public final ic9 o1() {
        if (this.i9 == null) {
            ic9 ic9Var = new ic9(2131623990, nm.M(28.0f), nm.M(28.0f));
            this.i9 = ic9Var;
            ic9Var.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.2126f, 0.7152f, 0.0722f, 1.0f, -255.0f}));
            this.i9.G(0);
            this.i9.N(this);
            this.i9.F(true);
        }
        return this.i9;
    }

    @Override
    public final void onAttachedToWindow() {
        Sensor sensor;
        super.onAttachedToWindow();
        K0();
        int i = this.H6;
        SparseIntArray sparseIntArray = this.G6;
        if (i != 1) {
            sparseIntArray.clear();
            this.H6 = 1;
        }
        int i2 = 0;
        while (true) {
            int[] iArr = w41.b;
            if (i2 >= iArr.length) {
                break;
            }
            ?? obj = new Object();
            int i3 = iArr[i2] | (-16777216);
            obj.b = i3;
            obj.c = w41.c[i2] | (-16777216);
            obj.h = Z0(i3);
            if (sparseIntArray.indexOfKey(obj.b) < 0) {
                sparseIntArray.put(obj.b, u(obj));
            }
            i2++;
        }
        ex7.f(this.b).b(this.o2, ex7.M3);
        y0();
        SensorManager sensorManager = (SensorManager) getContext().getSystemService("sensor");
        this.W6 = sensorManager;
        if (sensorManager != null) {
            sensor = sensorManager.getDefaultSensor(9);
        } else {
            sensor = null;
        }
        if (sensor != null) {
            this.W6.registerListener(this.X6, sensor, 1);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.b).n(this.o2, ex7.M3);
        removeCallbacks(this.p2);
        SensorManager sensorManager = this.W6;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.X6);
        }
        this.U6 = false;
        this.A9 = -1;
        Arrays.fill(this.G9, 0L);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa9.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int top;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = nm.m;
        View view = this;
        int i6 = 0;
        while (true) {
            top = view.getTop() + i6;
            if (!(view.getParent() instanceof View)) {
                break;
            }
            view = (View) view.getParent();
            i6 = top - view.getScrollY();
        }
        this.D3 = Math.max(Math.max(0, i5 - top), (nm.M(20.0f) + nm.M(9.0f)) - (a.getCurrentActionBarHeight() / 2));
        int height = getRootView().getHeight();
        View view2 = this;
        int i7 = 0;
        while (true) {
            int top2 = view2.getTop() + i7;
            if (!(view2.getParent() instanceof View)) {
                this.E3 = h50.d(20.0f, nm.M(22.0f), Math.max(0, nm.n - (height - (getHeight() + top2))));
                return;
            }
            view2 = (View) view2.getParent();
            i7 = top2 - view2.getScrollY();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i > 0 && i2 > 0) {
            float M = nm.M(12.0f);
            int ceil = ((int) Math.ceil(i / M)) + 1;
            int ceil2 = ((int) Math.ceil(i2 / M)) + 1;
            Bitmap bitmap = this.J3;
            if (bitmap == null || bitmap.getWidth() != ceil || this.J3.getHeight() != ceil2) {
                this.J3 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                this.K3 = new int[ceil * ceil2];
            }
        }
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(float f, float f2, float f3) {
        int i;
        float M;
        float nextFloat;
        float f4;
        float e;
        int i2 = this.g1;
        if (i2 >= 320) {
            return;
        }
        this.g1 = i2 + 1;
        Random random = this.i1;
        float nextFloat2 = random.nextFloat();
        if (nextFloat2 < 0.65f) {
            i = 0;
        } else if (nextFloat2 < 0.9f) {
            i = 1;
        } else {
            i = 2;
        }
        byte[] bArr = this.e1;
        bArr[i2] = (byte) i;
        this.f1[i2] = false;
        this.Q0[i2] = ((random.nextFloat() - 0.5f) * nm.M(4.0f)) + f;
        this.R0[i2] = f2;
        byte b = bArr[i2];
        if (b == 0) {
            M = nm.M(1.4f);
            nextFloat = random.nextFloat();
            f4 = 1.6f;
        } else if (b == 1) {
            e = oq1.e(0.7f, random.nextFloat(), nm.O(0.7f));
            this.W0[i2] = e;
            this.S0[i2] = (random.nextFloat() * nm.M(80.0f)) + (-nm.M(30.0f));
            this.T0[i2] = (-nm.M(50.0f)) - (random.nextFloat() * nm.M(100.0f));
            this.U0[i2] = Math.max(0.05f, Math.min((random.nextFloat() * 0.2f) + 0.3f, f3));
            this.V0[i2] = 0.0f;
            this.X0[i2] = random.nextFloat() * 90.0f;
            this.Y0[i2] = (random.nextFloat() - 0.5f) * 1080.0f;
        } else {
            M = nm.M(3.0f);
            nextFloat = random.nextFloat();
            f4 = 1.5f;
        }
        e = (nextFloat * nm.M(f4)) + M;
        this.W0[i2] = e;
        this.S0[i2] = (random.nextFloat() * nm.M(80.0f)) + (-nm.M(30.0f));
        this.T0[i2] = (-nm.M(50.0f)) - (random.nextFloat() * nm.M(100.0f));
        this.U0[i2] = Math.max(0.05f, Math.min((random.nextFloat() * 0.2f) + 0.3f, f3));
        this.V0[i2] = 0.0f;
        this.X0[i2] = random.nextFloat() * 90.0f;
        this.Y0[i2] = (random.nextFloat() - 0.5f) * 1080.0f;
    }

    public final ic9 p1() {
        if (this.j9 == null) {
            ic9 ic9Var = new ic9(2131624072, nm.M(28.0f), nm.M(28.0f));
            this.j9 = ic9Var;
            ic9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            this.j9.G(0);
            this.j9.N(this);
            this.j9.F(true);
        }
        return this.j9;
    }

    public final void q(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z, boolean z2) {
        float f9;
        int i = this.g1;
        if (i >= 320) {
            return;
        }
        this.g1 = i + 1;
        this.e1[i] = z ? (byte) 1 : (byte) 0;
        this.f1[i] = true;
        this.Q0[i] = f;
        this.R0[i] = f2;
        this.S0[i] = f3;
        this.T0[i] = f4;
        this.Z0[i] = f;
        this.a1[i] = f2;
        this.b1[i] = f5;
        Random random = this.i1;
        if (z2) {
            f9 = nu8.f(random, 3.0f, 4.0f);
        } else {
            f9 = 0.0f;
        }
        this.c1[i] = f9;
        this.d1[i] = random.nextFloat() * 6.2832f;
        this.W0[i] = f6;
        this.U0[i] = f7;
        this.V0[i] = 0.0f;
        this.X0[i] = f8;
        this.Y0[i] = 0.0f;
    }

    public final ic9 q1() {
        if (this.h9 == null) {
            ic9 ic9Var = new ic9(2131624228, nm.M(27.0f), nm.M(27.0f));
            this.h9 = ic9Var;
            ic9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            this.h9.G(0);
            this.h9.N(this);
            this.h9.F(true);
        }
        return this.h9;
    }

    public final float r1(String str) {
        int indexOf = str.indexOf(10);
        TextPaint textPaint = this.G1;
        if (indexOf >= 0) {
            return Math.max(textPaint.measureText(str, 0, indexOf), textPaint.measureText(str, indexOf + 1, str.length()));
        }
        if (!s0(str)) {
            return textPaint.measureText(str);
        }
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = this.D2;
        textPaint2.setTextSize(textSize);
        float measureText = textPaint.measureText(this.A2);
        return textPaint.measureText(this.C2) + textPaint2.measureText(this.B2) + measureText;
    }

    public final boolean s0(String str) {
        if (str != null && str.equals(this.z2)) {
            return true;
        }
        return false;
    }

    public void setFeeStars(long j) {
        boolean z;
        String str;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        this.O0 = z;
        String str2 = "";
        if (i <= 0) {
            str = "";
        } else {
            str = fj6.a0(null, null, 2131746012, fj6.E(j, ','));
        }
        int indexOf = str.indexOf(9733);
        if (indexOf >= 0) {
            str2 = str.substring(0, indexOf);
        }
        this.M0 = str2;
        if (indexOf >= 0) {
            str = str.substring(indexOf + 1);
        }
        this.N0 = str;
        if (!this.O0 && this.z0) {
            U0(null);
        }
        invalidate();
    }

    public void setFreeLink(String str) {
        if (TextUtils.equals(this.e, str)) {
            return;
        }
        this.e = str;
        if (str == null) {
            this.y0 = null;
            return;
        }
        Utilities.e.b(new kq3(str, new ha9(this, str, (byte) 1)));
    }

    public void setGiftsOwner(long j) {
        if (this.A1 == j) {
            return;
        }
        this.A1 = j;
        y6b y6bVar = this.n2;
        if (y6bVar != null) {
            y6bVar.f();
        }
        y6b y6bVar2 = new y6b(this.b, j, false);
        this.n2 = y6bVar2;
        y6bVar2.g = 776;
        y6bVar2.e = true;
        y6bVar2.k(true);
        y0();
    }

    public void setImmediateOnOpen(boolean z) {
        this.e2 = z;
    }

    public void setInstantTheme(boolean z) {
        this.k2 = z;
    }

    public void setLinkExpires(long j) {
        long j2 = this.Q2;
        if (j2 == j) {
            return;
        }
        if (j2 != 0 && j != 0) {
            i0();
        }
        this.Q2 = j;
        this.X2 = -1L;
        invalidate();
    }

    public void setOnPicksChanged(Runnable runnable) {
        this.i2 = runnable;
    }

    public void setReveal(float f) {
        float f2;
        boolean z;
        float round;
        int i;
        float sin;
        this.Z4 = f;
        float f3 = 1.0f;
        if (this.c5) {
            double d = f * 0.86d;
            if (f >= 1.0f) {
                sin = 1.0f;
            } else {
                double d2 = 4.417382225408931d * d;
                sin = (float) (1.0d - (((Math.sin(d2) * 2.0647416048350564d) + Math.cos(d2)) * Math.exp((-9.120752865260691d) * d)));
            }
            float l = Utilities.l((f - 0.85f) / 0.15f);
            f2 = sh4.z(1.0f, sin, mob.B(l, 2.0f, 3.0f, l * l), sin);
        } else {
            float f4 = 1.0f - f;
            f2 = 1.0f - (f4 * f4);
        }
        this.d5 = f2;
        int i2 = 0;
        if (f < 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.b5 = true;
            round = 0.0f;
        } else {
            round = Math.round((1.0f - f2) * nm.M(64.0f));
        }
        setTranslationY(round);
        if (z) {
            if (this.c5) {
                f3 = Utilities.l(f2 / 0.35f);
            } else {
                f3 = Utilities.l(f2);
            }
        }
        setAlpha(f3);
        if (getParent() instanceof View) {
            View view = (View) getParent();
            if (z) {
                i = a(f2, 1073741824);
            } else {
                i = 0;
            }
            view.setBackgroundColor(i);
        }
        float f5 = -1.0f;
        if (!z) {
            this.z3 = -1.0f;
        }
        if (z && this.c5) {
            f5 = Utilities.l(f2);
        }
        this.w0.D = f5;
        if (z) {
            i2 = 2;
        }
        if (getLayerType() != i2) {
            setLayerType(i2, null);
        }
        invalidate();
    }

    public void setRevealOpening(boolean z) {
        this.c5 = z;
    }

    public void setScanHidden(boolean z) {
        if (this.u7 != z) {
            this.u7 = z;
            invalidate();
        }
    }

    public void setTemporaryLink(boolean z) {
        float f;
        if (this.L2 == z) {
            return;
        }
        this.L2 = z;
        if (!this.R2) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.O2 = f;
            this.M2 = f;
        }
        invalidate();
    }

    public void setThemeEditable(boolean z) {
        if (this.a != z) {
            this.a = z;
            invalidate();
        }
    }

    public void setTimerOnly(boolean z) {
        this.C0 = z;
    }

    public final int t0() {
        int i;
        int i2 = this.H6;
        SparseIntArray sparseIntArray = this.G6;
        if (i2 != 1) {
            sparseIntArray.clear();
            this.H6 = 1;
        }
        na9 na9Var = this.n;
        if (na9Var != null) {
            i = na9Var.b;
        } else {
            i = 0;
        }
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        int u = u(this.n);
        sparseIntArray.put(i, u);
        return u;
    }

    public final void t1(boolean z) {
        long max;
        String str;
        if (this.z0) {
            if (!this.A0) {
                str = fj6.M0(2131746021, null) + " · " + fj6.M0(2131746014, null);
                this.K2 = -1;
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                if (this.E0) {
                    max = 60000;
                } else {
                    max = Math.max(0L, this.D0 - currentTimeMillis);
                }
                int ceil = (int) Math.ceil(max / 1000.0d);
                if (ceil != this.K2 || this.J2 == null) {
                    this.K2 = ceil;
                    str = fj6.M0(2131746021, null) + " · " + fj6.a0(null, null, 2131746022, String.format(Locale.US, "%d:%02d", Integer.valueOf(ceil / 60), Integer.valueOf(ceil % 60)));
                } else {
                    return;
                }
            }
            if (!str.equals(this.J2)) {
                this.J2 = str;
                this.P0.t(str, z, true);
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        ic9 ic9Var;
        if ((drawable instanceof RippleDrawable) || drawable == this.P0 || drawable == this.c2 || (((ic9Var = this.u8) != null && drawable == ic9Var) || super.verifyDrawable(drawable))) {
            return true;
        }
        return false;
    }

    public final Drawable w(int i) {
        return getContext().getResources().getDrawable(i).mutate();
    }

    public final float w1(float f, float f2, int i, int i2) {
        float f3 = this.x;
        double max = Math.max(f3, i - f3);
        float f4 = this.y;
        return (((1.0f - ((float) Math.pow(1.0f - Utilities.l(((float) Math.hypot(f - this.x, f2 - this.y)) / (((float) Math.hypot(max, Math.max(f4, i2 - f4))) + nm.M(60.0f))), 0.4166666567325592d))) * 600.0f) / 1000.0f) - 0.03f;
    }

    public final void y(Canvas canvas, Bitmap bitmap) {
        float f = this.p3;
        float f2 = (-f) / 2.0f;
        float width = (bitmap.getWidth() - 0.5f) * f;
        float height = (bitmap.getHeight() - 0.5f) * f;
        RectF rectF = this.o3;
        rectF.set(f2, f2, width, height);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, this.l3);
    }

    public final void y0() {
        long j;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        int i;
        y6b y6bVar = this.n2;
        if (y6bVar == null) {
            return;
        }
        ma9 ma9Var = this.J;
        byte b = ma9Var.a;
        ArrayList arrayList = this.z1;
        if (b == 2 && (i = ma9Var.q) >= 0 && i < arrayList.size()) {
            j = ((TL_stars.TL_starGiftUnique) arrayList.get(this.J.q)).id;
        } else {
            j = 0;
        }
        if (j != 0) {
            tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(this.J.q);
        } else {
            tL_starGiftUnique = null;
        }
        arrayList.clear();
        HashMap hashMap = this.C1;
        hashMap.clear();
        ArrayList arrayList2 = y6bVar.l;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            voc vocVar = (voc) obj;
            TL_stars.StarGift starGift = vocVar.gift;
            if ((starGift instanceof TL_stars.TL_starGiftUnique) && !vocVar.refunded) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) starGift;
                if (!tL_starGiftUnique2.burned) {
                    arrayList.add(tL_starGiftUnique2);
                    hashMap.put(Long.valueOf(vocVar.gift.id), Long.valueOf(vocVar.saved_id));
                }
            }
        }
        if (tL_starGiftUnique != null) {
            int i4 = 0;
            while (true) {
                if (i4 < arrayList.size()) {
                    if (((TL_stars.TL_starGiftUnique) arrayList.get(i4)).id == j) {
                        break;
                    }
                    i4++;
                } else {
                    i4 = -1;
                    break;
                }
            }
            if (i4 < 0) {
                arrayList.add(0, tL_starGiftUnique);
            } else {
                i2 = i4;
            }
            this.J.q = i2;
            this.U7 = i2;
        }
        boolean z = y6bVar.j;
        this.B1 = z;
        if (!z && !y6bVar.i) {
            y6bVar.a();
        }
        if (!arrayList.isEmpty() && !this.q2) {
            this.q2 = true;
            ia9 ia9Var = this.p2;
            removeCallbacks(ia9Var);
            postDelayed(ia9Var, 900L);
        }
        invalidate();
    }

    public final void z(android.graphics.Canvas r45, int r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa9.z(android.graphics.Canvas, int, int):void");
    }

    public final float z0() {
        float f;
        int f0;
        int M;
        int M2;
        float f2;
        float width = (getWidth() - (nm.M(10.0f) << 1)) - nm.M(8.0f);
        int i = this.l1;
        if (i == 0) {
            f = width / 6.0f;
            f0 = (w41.b.length + 5) / 6;
            M = nm.M(4.0f) - nm.M(32.0f);
            M2 = nm.M(4.0f);
        } else {
            if (i == 1) {
                f = width / 6.0f;
                f2 = 0.0f;
            } else if (h0()) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = width / 3.0f;
                f0 = ((f0() + this.z1.size()) - 1) / f0();
                M = nm.M(4.0f) - nm.M(32.0f);
                M2 = nm.M(4.0f);
            }
            f0 = 0;
            return Math.max(0.0f, (((f0 * f) + f2) + nm.M(32.0f)) - b1());
        }
        f2 = M2 + M;
        return Math.max(0.0f, (((f0 * f) + f2) + nm.M(32.0f)) - b1());
    }
}
