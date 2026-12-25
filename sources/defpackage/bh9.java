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
public final class bh9 extends View {
    public static int[] G9;
    public static int[] H9;
    public static int[] I9;
    public static String M9;
    public static kf9 N9;
    public static volatile byte[] Q9;
    public static int R9;
    public static int S9;
    public static int T9;
    public boolean A0;
    public long A1;
    public String A2;
    public float A3;
    public final float[] A4;
    public final float[] A5;
    public int A6;
    public float A7;
    public float A8;
    public final long[] A9;
    public boolean B0;
    public boolean B1;
    public String B2;
    public float B3;
    public final long[] B4;
    public final float[] B5;
    public final SparseIntArray B6;
    public float B7;
    public float B8;
    public final long[] B9;
    public boolean C0;
    public final HashMap C1;
    public String C2;
    public float C3;
    public final boolean[] C4;
    public final float[] C5;
    public int C6;
    public float C7;
    public final RectF[] C8;
    public final float[] C9;
    public long D0;
    public final Paint D1;
    public final TextPaint D2;
    public boolean D3;
    public final Paint D4;
    public final float[] D5;
    public boolean D6;
    public final RectF D7;
    public long D8;
    public final float[] D9;
    public boolean E0;
    public final Paint E1;
    public String E2;
    public Bitmap E3;
    public final float E4;
    public final boolean[] E5;
    public boolean E6;
    public final LinearGradient E7;
    public long E8;
    public final Rect[] E9;
    public float F0;
    public final Paint F1;
    public int F2;
    public int[] F3;
    public final Paint F4;
    public int F5;
    public int F6;
    public final Paint F7;
    public float F8;
    public float G0;
    public final TextPaint G1;
    public boolean G2;
    public final Paint G3;
    public final Paint G4;
    public final LinearGradient G5;
    public final SweepGradient[] G6;
    public final Matrix G7;
    public float G8;
    public final long H;
    public float H0;
    public final TextPaint H1;
    public float H2;
    public final RectF H3;
    public final RectF H4;
    public final Paint H5;
    public float H6;
    public final RectF[] H7;
    public float H8;
    public final Matrix I;
    public long I0;
    private final Path I1;
    public float I2;
    public boolean I3;
    public final float[] I4;
    private final Path I5;
    public float I6;
    public float I7;
    public float I8;
    public yg9 J;
    public boolean J0;
    private final Path J1;
    public float J2;
    public float J3;
    public final float[] J4;
    public final TextPaint J5;
    public float J6;
    public float J7;
    public float J8;
    public yg9 K;
    public float K0;
    public final RectF K1;
    public long K2;
    public float K3;
    public final float[] K4;
    public Drawable K5;
    public float K6;
    public boolean K7;
    public float K8;
    public long L;
    public final TextPaint L0;
    public Object L1;
    public long L2;
    public float L3;
    public final float[] L4;
    public StaticLayout L5;
    public float L6;
    public int L7;
    public float L8;
    public final ArrayList M;
    public String M0;
    public Object M1;
    public boolean M2;
    public float M3;
    public final float[] M4;
    public int M5;
    public float M6;
    public final RectF M7;
    private final Path M8;
    public final HashMap N;
    public String N0;
    public int N1;
    public long N2;
    public float N3;
    public final long[] N4;
    public final RectF N5;
    public float N6;
    public final HashMap N7;
    public final RectF N8;
    public float O;
    public boolean O0;
    public final Drawable O1;
    public float O2;
    public float O3;
    public int O4;
    public final RectF O5;
    public float O6;
    public final HashMap O7;
    public final RectF O8;
    public float P;
    public final jp P0;
    public final Drawable P1;
    public float P2;
    public float P3;
    public float P4;
    private final Path P5;
    public boolean P6;
    public int P7;
    public final RectF P8;
    public float Q;
    public final float[] Q0;
    public final Drawable Q1;
    public float Q2;
    public final xg9 Q3;
    public float Q4;
    public final float[] Q5;
    public long Q6;
    public int Q7;
    public long Q8;
    public float R;
    public final float[] R0;
    public final Drawable R1;
    public long R2;
    public float R3;
    public final Paint R4;
    public float R5;
    public SensorManager R6;
    public float R7;
    public boolean R8;
    public float S;
    public final float[] S0;
    public final Drawable S1;
    public long S2;
    public float S3;
    public final Paint S4;
    public final Matrix S5;
    public final wg9 S6;
    public float S7;
    public Bitmap S8;
    public float T;
    public final float[] T0;
    public final Drawable T1;
    public String T2;
    public float T3;
    public final RectF T4;
    public final Matrix T5;
    public float T6;
    public int T7;
    public Bitmap T8;
    public float U;
    public final float[] U0;
    public final Drawable U1;
    public float U2;
    public float U3;
    public float U4;
    public final LinearGradient U5;
    public float U6;
    public int U7;
    public final Paint U8;
    public boolean V;
    public final float[] V0;
    public final Drawable V1;
    public long V2;
    private final Path V3;
    public float V4;
    public final LongSparseArray V5;
    public float V6;
    public long V7;
    public final Paint V8;
    public boolean W;
    public final float[] W0;
    public final Drawable W1;
    public Bitmap W2;
    public Bitmap W3;
    public boolean W4;
    private final Path W5;
    public float W6;
    public long W7;
    public final RectF W8;
    public final float[] X0;
    public final Drawable X1;
    public final Paint X2;
    public Bitmap X3;
    public boolean X4;
    public boolean X5;
    public long X6;
    public long X7;
    public int X8;
    public final float[] Y0;
    public final ch9 Y1;
    public boolean Y2;
    public float Y3;
    public float Y4;
    public final RectF Y5;
    public long Y6;
    public final float Y7;
    public String Y8;
    public final float[] Z0;
    public final Paint Z1;
    public int Z2;
    public float Z3;
    public boolean Z4;
    public final RectF Z5;
    public boolean Z6;
    public int Z7;
    public boolean Z8;
    public boolean a;
    public boolean a0;
    public final float[] a1;
    public final String a2;
    public boolean a3;
    public float a4;
    public Bitmap a5;
    public final RectF a6;
    public final Matrix a7;
    public long a8;
    public int a9;
    public final int b;
    public boolean b0;
    public final float[] b1;
    public final ag0 b2;
    public long b3;
    public final Paint b4;
    public int[] b5;
    public final LinearGradient b6;
    private final Path b7;
    public long b8;
    public long b9;
    public final r29 c;
    public long c0;
    public final float[] c1;
    public final vi9 c2;
    public float c3;
    public final int[] c4;
    public int c5;
    public final LinearGradient c6;
    public final RectF c7;
    public float c8;
    public vi9 c9;
    public String d;
    public long d0;
    public final float[] d1;
    public final Paint d2;
    public Bitmap d3;
    public final int[] d4;
    public final Paint d5;
    public final Matrix d6;
    private final Path d7;
    public final RectF d8;
    public vi9 d9;
    public String e;
    public float e0;
    public final byte[] e1;
    public boolean e2;
    public Bitmap e3;
    public final float[] e4;
    public final Rect e5;
    public final Paint e6;
    private final Path e7;
    public final TextPaint e8;
    public vi9 e9;
    public String f;
    public float f0;
    public final boolean[] f1;
    public int f2;
    public BitmapShader f3;
    public final float[] f4;
    public final RectF f5;
    public float f6;
    public int f7;
    public final TextPaint f8;
    public Object f9;
    public float g0;
    public int g1;
    public int g2;
    public final Paint g3;
    public final float[] g4;
    public final int[] g5;
    public long g6;
    public final RectF g7;
    public final TextPaint g8;
    public float g9;
    public boolean h;
    public float h0;
    public boolean h1;
    public final HashMap h2;
    public final Paint h3;
    public final float[] h4;
    public final float[] h5;
    public long h6;
    public final Matrix h7;
    public TextPaint h8;
    public String h9;
    public float i0;
    public final Random i1;
    public Runnable i2;
    public final Matrix i3;
    public int i4;
    public final float[] i5;
    public boolean i6;
    public final SparseArray i7;
    public final TextPaint i8;
    public long i9;
    public float j0;
    public float j1;
    public boolean j2;
    public final RectF j3;
    public float[] j4;
    public final float[] j5;
    public boolean j6;
    public final Drawable[] j7;
    public StaticLayout j8;
    public float j9;
    public float k0;
    public float k1;
    public boolean k2;
    public float k3;
    public float[] k4;
    public final float[] k5;
    public int k6;
    public final RectF k7;
    public int k8;
    public boolean k9;
    public float l0;
    public int l1;
    public Bitmap l2;
    public boolean l3;
    public float[] l4;
    public final float[] l5;
    public int l6;
    public final RectF l7;
    public boolean l8;
    public float l9;
    public float m0;
    public float m1;
    public final int[] m2;
    public boolean m3;
    public int m4;
    public final boolean[] m5;
    public int m6;
    public final RectF m7;
    public final String m8;
    public float m9;
    public zg9 n;
    public float n0;
    public float n1;
    public qfb n2;
    public byte n3;
    public int n4;
    public int n5;
    public float n6;
    public final RectF n7;
    public final String n8;
    public float n9;
    public VelocityTracker o0;
    public float o1;
    public final j03 o2;
    public final float[] o3;
    public PorterDuffColorFilter o4;
    public float o5;
    public float o6;
    public final RectF o7;
    public rn o8;
    public final OverScroller o9;
    public float p0;
    public float p1;
    public final ug9 p2;
    public final float[] p3;
    public int p4;
    public float p5;
    public float p6;
    public boolean p7;
    public vi9 p8;
    public final ViewConfiguration p9;
    public float q0;
    public String q1;
    public boolean q2;
    public final int[] q3;
    public float q4;
    public StaticLayout q5;
    public float q6;
    public boolean q7;
    public long q8;
    public VelocityTracker q9;
    public zg9 r;
    public float r0;
    public int r1;
    public long r2;
    public final int[] r3;
    public float r4;
    public boolean r5;
    public final float[] r6;
    public float r7;
    public boolean r8;
    public boolean r9;
    public float s;
    public float s0;
    public String s1;
    public long s2;
    public final float[] s3;
    public float s4;
    public final float[] s5;
    public final Paint s6;
    public float s7;
    public TLRPC.TL_inputStickerSetShortName s8;
    public boolean s9;
    public float t0;
    public String t1;
    public long t2;
    public final float[] t3;
    public float t4;
    public final float[] t5;
    public float t6;
    public long t7;
    public TLRPC.Document t8;
    public final ug9 t9;
    public int u0;
    public final RectF u1;
    public float u2;
    public float u3;
    public float u4;
    public final float[] u5;
    public boolean u6;
    public boolean u7;
    public long u8;
    public final RippleDrawable[] u9;
    public long v0;
    public boolean v1;
    public long v2;
    public final double[] v3;
    public float v4;
    public final float[] v5;
    public float v6;
    public float v7;
    public LinearGradient[] v8;
    public int v9;
    public long w;
    public final lf9 w0;
    public float w1;
    public final RectF w2;
    public final double[] w3;
    public final long[] w4;
    public final float[] w5;
    public boolean w6;
    public float w7;
    public int[] w8;
    public final Paint w9;
    public float x;
    public kf9 x0;
    public float x1;
    public boolean x2;
    public final double[] x3;
    public final float[] x4;
    public final float[] x5;
    public Object x6;
    public long x7;
    public final d3a x8;
    private final Path x9;
    public float y;
    public kf9 y0;
    public long y1;
    public float y2;
    public int y3;
    public final float[] y4;
    public final float[] y5;
    public float y6;
    public final RectF y7;
    public int y8;
    public final float[] y9;
    public boolean z0;
    public final ArrayList z1;
    public String z2;
    public int z3;
    public final float[] z4;
    public final float[] z5;
    public int z6;
    public long z7;
    public int z8;
    public final float[] z9;
    public static final String[] F9 = {"❤️", "🔥", "🎉", "😎", "🚀", "💎", "💙", "✨", "⭐", "🍀", "🐸", "🦄", "🌈", "🍕", "👻", "🍒", "🌸", "⚡", "🏆", "🎁", "👀", "😍", "🥳", "🤩", "🐱", "🐶", "🦋", "🌙", "☀️", "🍓", "🍩", "🎈", "🎮", "🎧", "💜", "🌊"};
    public static int J9 = hg0.b("Black");
    public static int K9 = hg0.b("Neon Blue");
    public static final int L9 = cn.M(70.0f);
    public static final float O9 = 0.309017f;
    public static final float P9 = 0.95105654f;
    public static final k93 U9 = new k93(0.16d, 1.0d, 0.3d, 1.0d);

    public bh9(Context context, int i, String str, String str2, boolean z, r29 r29Var) {
        super(context);
        kf9 c;
        this.a = true;
        this.s = 1.0f;
        this.H = AnimationUtils.currentAnimationTimeMillis();
        this.I = new Matrix();
        this.J = new yg9();
        this.M = new ArrayList();
        this.N = new HashMap();
        Paint paint = new Paint(3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        paint.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.Q = -1.0f;
        this.w0 = new lf9();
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
        this.a2 = uo6.M0(2131746034, null);
        this.d2 = new Paint(1);
        this.f2 = 1;
        this.h2 = new HashMap();
        this.m2 = new int[3];
        this.o2 = new j03(this, (byte) 3);
        this.p2 = new Runnable(this) {
            public final bh9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                TLRPC.Document document;
                int lastIndexOf;
                int M;
                byte b = r2;
                bh9 bh9Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = bh9Var.z1;
                        for (int i2 = 0; i2 < Math.min(arrayList.size(), 9); i2++) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i2);
                            ArrayList<TL_stars.StarGiftAttribute> arrayList2 = tL_starGiftUnique.attributes;
                            int size = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size) {
                                TL_stars.StarGiftAttribute starGiftAttribute = arrayList2.get(i3);
                                i3++;
                                TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                                if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributeModel) && (document = ((TL_stars.starGiftAttributeModel) starGiftAttribute2).document) != null) {
                                    bh9Var.g0(tL_starGiftUnique.id, document);
                                }
                            }
                            bh9Var.l1(tL_starGiftUnique);
                        }
                        return;
                    default:
                        ArrayList arrayList3 = bh9Var.M;
                        if (bh9Var.j1 >= 0.5f && bh9Var.l1 == 1 && !bh9Var.s9) {
                            float f = bh9Var.l9;
                            float f2 = bh9Var.m9;
                            float width = (bh9Var.getWidth() - cn.M(28.0f)) / 6.0f;
                            RectF rectF = bh9Var.y7;
                            float M2 = (bh9Var.n1 + f2) - (rectF.top + cn.M(16.0f));
                            int i4 = -1;
                            if (M2 >= 0.0f && f >= cn.M(14.0f) && f2 >= rectF.top + cn.M(8.0f) && (M = (((int) (M2 / width)) * 6) + ((int) ((f - cn.M(14.0f)) / width))) >= 0 && M < 36) {
                                i4 = M;
                            }
                            if (i4 >= 0) {
                                String[] strArr = bh9.F9;
                                if (arrayList3.contains(strArr[i4]) && (lastIndexOf = arrayList3.lastIndexOf(strArr[i4])) >= 0) {
                                    arrayList3.remove(lastIndexOf);
                                    bh9Var.c();
                                    bh9Var.i0();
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
        textPaint.setTypeface(cn.o());
        this.F2 = -1;
        this.J2 = -1.0f;
        this.Q2 = -1.0f;
        this.S2 = -1L;
        this.T2 = "";
        this.U2 = -1.0f;
        this.X2 = new Paint(3);
        this.c3 = 1.0f;
        this.g3 = new Paint(2);
        this.h3 = new Paint(3);
        this.i3 = new Matrix();
        this.j3 = new RectF();
        this.o3 = new float[14];
        this.p3 = new float[14];
        this.q3 = new int[7];
        this.r3 = new int[7];
        this.s3 = new float[15];
        this.t3 = new float[15];
        this.u3 = -1.0f;
        this.v3 = new double[3];
        this.w3 = new double[3];
        this.x3 = new double[3];
        this.y3 = cn.m;
        this.z3 = cn.n;
        this.G3 = new Paint(2);
        this.H3 = new RectF();
        this.L3 = 5.0f;
        this.M3 = -0.7071f;
        this.N3 = 0.7071f;
        this.Q3 = new xg9();
        this.S3 = 1.0f;
        this.T3 = -1.0f;
        this.V3 = new Path();
        this.Y3 = -1.0f;
        this.Z3 = -1.0f;
        this.a4 = -1.0f;
        Paint paint2 = new Paint(2);
        this.b4 = paint2;
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode2));
        this.c4 = new int[1024];
        this.d4 = new int[1024];
        this.e4 = new float[1024];
        this.f4 = new float[1024];
        this.g4 = new float[1024];
        this.h4 = new float[1024];
        this.n4 = -1;
        this.p4 = -1;
        this.w4 = new long[2048];
        this.x4 = new float[2048];
        this.y4 = new float[2048];
        this.z4 = new float[2048];
        this.A4 = new float[2048];
        this.B4 = new long[2048];
        this.C4 = new boolean[2048];
        Paint paint3 = new Paint(2);
        this.D4 = paint3;
        paint3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.E4 = (float) Math.random();
        this.F4 = new Paint(2);
        this.G4 = new Paint(2);
        this.H4 = new RectF();
        this.I4 = new float[96];
        this.J4 = new float[96];
        this.K4 = new float[96];
        this.L4 = new float[96];
        this.M4 = new float[96];
        this.N4 = new long[96];
        this.R4 = new Paint(2);
        Paint paint4 = new Paint(2);
        this.S4 = paint4;
        paint4.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T4 = new RectF();
        this.U4 = 1.0f;
        this.V4 = 1.0f;
        this.X4 = true;
        this.Y4 = 1.0f;
        this.d5 = new Paint(2);
        this.e5 = new Rect();
        this.f5 = new RectF();
        this.g5 = new int[4];
        this.h5 = new float[4];
        this.i5 = new float[4];
        this.j5 = new float[240];
        this.k5 = new float[240];
        this.l5 = new float[240];
        this.m5 = new boolean[240];
        this.s5 = new float[240];
        this.t5 = new float[240];
        this.u5 = new float[240];
        this.v5 = new float[240];
        this.w5 = new float[240];
        this.x5 = new float[240];
        this.y5 = new float[240];
        this.z5 = new float[240];
        this.A5 = new float[240];
        this.B5 = new float[240];
        this.C5 = new float[240];
        this.D5 = new float[240];
        this.E5 = new boolean[240];
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -16777216, 0, tileMode);
        this.G5 = linearGradient;
        Paint paint5 = new Paint(1);
        this.H5 = paint5;
        paint5.setShader(linearGradient);
        paint5.setXfermode(new PorterDuffXfermode(mode2));
        this.I5 = new Path();
        this.J5 = new TextPaint(65);
        this.N5 = new RectF();
        this.O5 = new RectF();
        this.P5 = new Path();
        this.Q5 = new float[7];
        this.S5 = new Matrix();
        this.T5 = new Matrix();
        this.U5 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, -1, 16777215}, new float[]{0.0f, 0.88f, 1.0f}, tileMode);
        this.V5 = new LongSparseArray();
        this.W5 = new Path();
        this.Y5 = new RectF();
        this.Z5 = new RectF();
        this.a6 = new RectF();
        this.b6 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, 16777215, -1, tileMode);
        this.c6 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -1, 16777215, tileMode);
        this.d6 = new Matrix();
        this.e6 = new Paint();
        this.p6 = 0.85f;
        this.r6 = new float[320];
        Paint paint6 = new Paint();
        this.s6 = paint6;
        PorterDuff.Mode mode3 = PorterDuff.Mode.DST_IN;
        paint6.setXfermode(new PorterDuffXfermode(mode3));
        this.t6 = 1.0f;
        this.u6 = true;
        this.y6 = -1.0f;
        this.z6 = -1;
        this.B6 = new SparseIntArray();
        this.C6 = -1;
        this.F6 = -1;
        this.G6 = new SweepGradient[4];
        this.S6 = new wg9(this);
        this.a7 = new Matrix();
        this.b7 = new Path();
        this.c7 = new RectF();
        this.d7 = new Path();
        this.e7 = new Path();
        this.f7 = -1;
        this.g7 = new RectF();
        this.h7 = new Matrix();
        this.i7 = new SparseArray();
        this.k7 = new RectF();
        this.l7 = new RectF();
        this.m7 = new RectF();
        this.n7 = new RectF();
        this.o7 = new RectF();
        this.r7 = 1.0f;
        this.s7 = 1.0f;
        this.v7 = 1.0f;
        this.w7 = 1.0f;
        this.y7 = new RectF();
        this.D7 = new RectF();
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{0, 805306368, -1627389952, -285212672, -16777216}, new float[]{0.0f, 0.25f, 0.5f, 0.75f, 1.0f}, tileMode);
        this.E7 = linearGradient2;
        Paint paint7 = new Paint();
        this.F7 = paint7;
        paint7.setXfermode(new PorterDuffXfermode(mode3));
        paint7.setShader(linearGradient2);
        this.G7 = new Matrix();
        this.H7 = new RectF[]{new RectF(), new RectF(), new RectF(), new RectF(), new RectF(), new RectF()};
        this.I7 = -1.0f;
        this.J7 = -1.0f;
        this.M7 = new RectF();
        this.N7 = new HashMap();
        this.O7 = new HashMap();
        this.P7 = -1;
        this.Q7 = J9;
        this.T7 = -1;
        this.U7 = -1;
        this.Y7 = cn.M(20.17f);
        this.Z7 = -1;
        this.b8 = -1L;
        this.c8 = 1.0f;
        this.d8 = new RectF();
        this.e8 = new TextPaint(1);
        this.f8 = new TextPaint(1);
        this.g8 = new TextPaint(1);
        TextPaint textPaint2 = new TextPaint(129);
        this.i8 = textPaint2;
        textPaint2.setXfermode(new PorterDuffXfermode(mode2));
        this.m8 = uo6.M0(2131746056, null);
        this.n8 = uo6.M0(2131746066, null);
        int[] iArr = hg0.b;
        this.v8 = new LinearGradient[iArr.length];
        this.w8 = new int[iArr.length];
        this.x8 = new d3a();
        this.y8 = -100;
        this.z8 = -100;
        this.C8 = new RectF[]{new RectF(), new RectF(), new RectF()};
        this.M8 = new Path();
        this.N8 = new RectF();
        this.O8 = new RectF();
        this.P8 = new RectF();
        this.U8 = new Paint(3);
        this.V8 = new Paint(1);
        this.W8 = new RectF();
        this.g9 = -1.0f;
        this.o9 = new OverScroller(getContext());
        this.p9 = ViewConfiguration.get(getContext());
        this.t9 = new Runnable(this) {
            public final bh9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                TLRPC.Document document;
                int lastIndexOf;
                int M;
                byte b = r2;
                bh9 bh9Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = bh9Var.z1;
                        for (int i2 = 0; i2 < Math.min(arrayList.size(), 9); i2++) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i2);
                            ArrayList<TL_stars.StarGiftAttribute> arrayList2 = tL_starGiftUnique.attributes;
                            int size = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size) {
                                TL_stars.StarGiftAttribute starGiftAttribute = arrayList2.get(i3);
                                i3++;
                                TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                                if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributeModel) && (document = ((TL_stars.starGiftAttributeModel) starGiftAttribute2).document) != null) {
                                    bh9Var.g0(tL_starGiftUnique.id, document);
                                }
                            }
                            bh9Var.l1(tL_starGiftUnique);
                        }
                        return;
                    default:
                        ArrayList arrayList3 = bh9Var.M;
                        if (bh9Var.j1 >= 0.5f && bh9Var.l1 == 1 && !bh9Var.s9) {
                            float f = bh9Var.l9;
                            float f2 = bh9Var.m9;
                            float width = (bh9Var.getWidth() - cn.M(28.0f)) / 6.0f;
                            RectF rectF = bh9Var.y7;
                            float M2 = (bh9Var.n1 + f2) - (rectF.top + cn.M(16.0f));
                            int i4 = -1;
                            if (M2 >= 0.0f && f >= cn.M(14.0f) && f2 >= rectF.top + cn.M(8.0f) && (M = (((int) (M2 / width)) * 6) + ((int) ((f - cn.M(14.0f)) / width))) >= 0 && M < 36) {
                                i4 = M;
                            }
                            if (i4 >= 0) {
                                String[] strArr = bh9.F9;
                                if (arrayList3.contains(strArr[i4]) && (lastIndexOf = arrayList3.lastIndexOf(strArr[i4])) >= 0) {
                                    arrayList3.remove(lastIndexOf);
                                    bh9Var.c();
                                    bh9Var.i0();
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
        this.u9 = new RippleDrawable[12];
        ColorStateList.valueOf(738197503);
        ColorStateList.valueOf(335544320);
        this.v9 = -1;
        this.w9 = new Paint(1);
        this.x9 = new Path();
        this.y9 = new float[12];
        this.z9 = new float[12];
        this.A9 = new long[12];
        this.B9 = new long[12];
        this.C9 = new float[12];
        this.D9 = new float[12];
        this.E9 = new Rect[12];
        for (int i2 = 0; i2 < 12; i2++) {
            this.E9[i2] = new Rect();
        }
        this.b = i;
        this.d = str;
        this.f = str2;
        this.h = z;
        this.c = r29Var;
        this.Q1 = w(2131232378);
        this.R1 = w(2131232129);
        this.S1 = w(2131232334);
        this.Z1.setTypeface(cn.o());
        Drawable w = w(2131232112);
        this.T1 = w;
        Drawable w2 = w(2131231522);
        this.U1 = w2;
        Drawable w3 = w(2131231840);
        this.V1 = w3;
        this.b2 = new ag0(true);
        this.W1 = w(2131232357);
        this.X1 = w(2131232342);
        this.Y1 = new ch9();
        this.O1 = w(2131232118);
        this.P1 = w(2131231870);
        this.j7 = new Drawable[]{w, w2, w3};
        vi9 vi9Var = new vi9(2131624156, cn.M(60.0f), cn.M(60.0f), false, null);
        this.c2 = vi9Var;
        vi9Var.N(this);
        vi9Var.G(1);
        vi9Var.setCallback(this);
        vi9Var.start();
        Paint paint8 = this.d2;
        Paint.Style style = Paint.Style.STROKE;
        paint8.setStyle(style);
        this.d2.setStrokeCap(Paint.Cap.ROUND);
        this.d2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.G1.setTextSize(cn.M(11.0f));
        this.H1.setTypeface(cn.o());
        this.E1.setStyle(style);
        jp jpVar = new jp(false, true, true);
        this.P0 = jpVar;
        jpVar.w(cn.M(11.0f));
        jpVar.n(0.35f, 280L, k93.h);
        jpVar.setCallback(this);
        jpVar.b = 3;
        zg9 t = t(J9);
        this.n = t;
        this.f7 = W0(t.c);
        if (str != null) {
            String str3 = this.d;
            if (str3.equals(M9) && (c = N9) != null) {
                this.x0 = c;
            } else {
                c = lf9.c(str3, cn.M(240.0f), rb4.M, 0.75f, null);
                this.x0 = c;
                N9 = c;
                M9 = str3;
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
        return y50.y(f2, f3, f3, ((f2 + 1.0f) * f3 * f3 * f3) + 1.0f);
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
        mr2.k(i, dArr);
        return mr2.p(mr2.b(Math.min(96.0d, dArr[0] + 24.0d), dArr[1] * 0.75d, dArr[2] * 0.75d), 26);
    }

    public static int a(float f, int i) {
        return mr2.p(i, (int) (Utilities.l(f) * Color.alpha(i)));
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
                return bs1.v(f, 0.18f, 1.0f, 0.0f);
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
        return bxb.B(l, 2.0f, 3.0f, l * l);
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
        return y50.y(f2, 1.70158f, f2, (2.70158f * f2 * f2 * f2) + 1.0f);
    }

    public static float h1(int i) {
        float f = i / 255.0f;
        if (f <= 0.04045f) {
            return f / 12.92f;
        }
        return (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static boolean i() {
        if (m00.q() && ml6.e(256)) {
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
            return cn.V1(f + 1.0f, 1.0f - f2, bxb.B(f3, 2.0f, 3.0f, f3 * f3));
        }
        float f4 = (currentAnimationTimeMillis - 0.6f) / 0.4f;
        return cn.V1(1.0f - f2, 1.0f, bxb.B(f4, 2.0f, 3.0f, f4 * f4));
    }

    public static void k() {
        if (G9 == null) {
            int length = hg0.b.length;
            G9 = new int[length];
            H9 = new int[length];
            I9 = new int[length];
            for (int i = 0; i < length; i++) {
                G9[i] = x(hg0.b[i], false);
                H9[i] = x(hg0.c[i], true);
                I9[i] = v(G9[i], H9[i]);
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
        if (mr2.g(i3, i4) < 1.15d) {
            double[] dArr = new double[3];
            mr2.k(i3, dArr);
            for (int i5 = 0; i5 < 40 && mr2.g(i3, i4) < 1.15d; i5++) {
                double max = Math.max(0.0d, dArr[0] - 2.0d);
                dArr[0] = max;
                i3 = mr2.b(max, dArr[1], dArr[2]);
            }
        }
        return mr2.p(i3, 95);
    }

    public static boolean m0(float f, float f2, RectF rectF) {
        float M = cn.M(8.0f);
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

    public static Bitmap r0(yg9 yg9Var, Bitmap bitmap, boolean z) {
        if (z) {
            Bitmap bitmap2 = yg9Var.m;
            if (bitmap2 != null && yg9Var.n == bitmap && yg9Var.p == yg9Var.j) {
                return bitmap2;
            }
            Bitmap q0 = q0(bitmap, bitmap2, yg9Var.j);
            yg9Var.m = q0;
            yg9Var.n = bitmap;
            yg9Var.p = yg9Var.j;
            return q0;
        }
        Bitmap bitmap3 = yg9Var.k;
        if (bitmap3 != null && yg9Var.l == bitmap && yg9Var.o == yg9Var.j) {
            return bitmap3;
        }
        Bitmap q02 = q0(bitmap, bitmap3, yg9Var.j);
        yg9Var.k = q02;
        yg9Var.l = bitmap;
        yg9Var.o = yg9Var.j;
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
        float O = (f - f3) / cn.O(1.7f);
        float O2 = f2 / cn.O(3.2f);
        float v1 = v1(O * 2.6f, O2 * 1.7f, 91) * 0.32f;
        return cn.O(3.6f) * ((v1 + (v1(O, O2, 17) * 0.68f)) - 0.5f);
    }

    private void setPattern(yg9 yg9Var) {
        boolean z;
        if (this.k2) {
            yg9 yg9Var2 = this.K;
            if (yg9Var2 != null && yg9Var2 != this.J) {
                P0(yg9Var2);
            }
            yg9 yg9Var3 = this.J;
            if (yg9Var3 != yg9Var) {
                P0(yg9Var3);
            }
            this.K = null;
            this.J = yg9Var;
            if (yg9Var.a == 2) {
                Z(yg9Var);
                if (yg9Var.e == null) {
                    yg9Var.f = this.l2;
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
        yg9Var.h = z;
        if (yg9Var.a == 2) {
            Z(yg9Var);
            if (yg9Var.e == null) {
                yg9Var.f = this.l2;
            }
        }
        yg9 yg9Var4 = this.K;
        if (yg9Var4 != null && yg9Var4 != this.J) {
            P0(yg9Var4);
        }
        this.K = this.J;
        this.J = yg9Var;
        this.L = AnimationUtils.currentAnimationTimeMillis();
        invalidate();
    }

    private void setSceneFromCard(zg9 zg9Var) {
        Y0(zg9Var, getWidth() / 2.0f, (l() / 2.0f) + m());
        if (this.k2) {
            return;
        }
        this.u2 = j(this.s2, 0.03f, 0.005f);
        this.s2 = AnimationUtils.currentAnimationTimeMillis();
    }

    public static zg9 t(int i) {
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.f = i;
        if (i == K9) {
            obj.b = -12602881;
            obj.c = -15308082;
            obj.d = hg0.d[i];
        } else {
            obj.b = x(hg0.b[i], false);
            obj.c = x(hg0.c[i], true);
            obj.d = hg0.d[i];
        }
        if (i == K9) {
            obj.e = -16747023;
        } else {
            k();
            obj.e = I9[i];
        }
        obj.h = Z0(obj.b);
        obj.g = lf9.k(0.5f, obj.b, obj.c);
        return obj;
    }

    public static int u(zg9 zg9Var) {
        int i;
        double d;
        int i2;
        if (zg9Var != null) {
            i = mr2.f(0.5f, zg9Var.b, zg9Var.c);
            d = mr2.h(zg9Var.b);
        } else {
            i = -16777216;
            d = 0.3d;
        }
        float[] fArr = g4e.b;
        float max = (fArr[10] / 100.0f) * ((float) Math.max(0.0d, Math.min(1.0d, (0.85d - d) / 0.45d)));
        float f = (fArr[11] / 100.0f) + 1.0f;
        float f2 = ((0.5f - (f * 0.5f)) + max) * 255.0f;
        int l = mr2.l(g((fArr[3] + fArr[9]) / 100.0f, 16777215), Color.rgb(Math.max(0, Math.min(255, Math.round((Color.red(i) * f) + f2))), Math.max(0, Math.min(255, Math.round((Color.green(i) * f) + f2))), Math.max(0, Math.min(255, Math.round((f * Color.blue(i)) + f2)))));
        if (zg9Var != null) {
            i2 = zg9Var.h;
        } else {
            i2 = 1073741824;
        }
        return mr2.l(i2, l);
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
        float B = bxb.B(f2, 2.0f, 3.0f, f2 * f2);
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
        float B = bxb.B(f3, 2.0f, 3.0f, f3 * f3);
        float B2 = bxb.B(f4, 2.0f, 3.0f, f4 * f4);
        float k0 = k0(floor, floor2, i);
        int i2 = floor + 1;
        float k02 = k0(i2, floor2, i);
        int i3 = floor2 + 1;
        float k03 = k0(floor, i3, i);
        float k04 = k0(i2, i3, i);
        float z = pl4.z(k02, k0, B, k0);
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
        mr2.k(i, dArr);
        if (!z) {
            return i;
        }
        double max = Math.max(0.0d, dArr[0] - 3.0d);
        dArr[0] = max;
        double d = dArr[1] * 1.03d;
        dArr[1] = d;
        double d2 = dArr[2] * 1.03d;
        dArr[2] = d2;
        return mr2.b(max, d, d2);
    }

    public static PorterDuffColorFilter x0(yg9 yg9Var) {
        float[] fArr = g4e.b;
        int i = ((int) (fArr[14] * 10.0f)) ^ yg9Var.s;
        PorterDuffColorFilter porterDuffColorFilter = yg9Var.u;
        if (porterDuffColorFilter != null && yg9Var.t == i) {
            return porterDuffColorFilter;
        }
        yg9Var.t = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(mr2.f(fArr[14] / 100.0f, yg9Var.s, -1), PorterDuff.Mode.SRC_IN);
        yg9Var.u = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public static float x1(float f) {
        return 1.0f - ((float) Math.pow(1.0f - f, 2.4000000953674316d));
    }

    public final void A(android.graphics.Canvas r49, int r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.A(android.graphics.Canvas, int):void");
    }

    public final PorterDuffColorFilter A0(yg9 yg9Var) {
        float[] fArr = g4e.b;
        int i = ((int) (fArr[30] * 10.0f)) ^ (yg9Var.s * 31);
        PorterDuffColorFilter porterDuffColorFilter = this.o4;
        if (porterDuffColorFilter != null && this.p4 == i) {
            return porterDuffColorFilter;
        }
        this.p4 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(mr2.f(fArr[30] / 100.0f, yg9Var.s, -1), PorterDuff.Mode.SRC_IN);
        this.o4 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public final void B(android.graphics.Canvas r80, int r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.B(android.graphics.Canvas, int):void");
    }

    public final void B0() {
        r29 r29Var;
        rg9 rg9Var;
        if (!this.j2 && (r29Var = this.c) != null && (rg9Var = ((ng9) r29Var.b).e) != null) {
            rg9Var.j();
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
        bh9 bh9Var = this;
        Path path3 = path;
        int i6 = 1;
        if (path3 == null) {
            if (bh9Var.D6) {
                i5 = 1;
            } else if (bh9Var.E6) {
                i5 = 2;
            } else {
                i5 = 0;
            }
            if (zf9.a(f, f2, i5, canvas, rectF)) {
                return;
            }
        }
        int i7 = bh9Var.F6;
        SweepGradient[] sweepGradientArr = bh9Var.G6;
        int i8 = 4;
        float[][] fArr2 = g4e.a;
        if (i7 != 1) {
            bh9Var.F6 = 1;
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
        if (bh9Var.D6) {
            i = i16;
        } else if (bh9Var.E6) {
            i = 2;
        } else {
            i = 0;
        }
        float[] fArr5 = fArr2[i];
        float f14 = bh9Var.H6;
        float[] fArr6 = g4e.b;
        float f15 = f14 * fArr6[0];
        float f16 = (bh9Var.I6 * fArr6[i16]) / 100.0f;
        float O = cn.O(fArr5[8]);
        if (O != 0.0f) {
            rectF2 = bh9Var.g7;
            rectF2.set(rectF);
            rectF2.inset(O, O);
            if (path3 != null) {
                float width = rectF2.width() / Math.max(1.0f, rectF.width());
                float height = rectF2.height() / Math.max(1.0f, rectF.height());
                float centerX = rectF.centerX();
                float centerY = rectF.centerY();
                i2 = i;
                Matrix matrix = bh9Var.a7;
                matrix.setScale(width, height, centerX, centerY);
                path3.transform(matrix, bh9Var.b7);
                path3 = bh9Var.b7;
            } else {
                i2 = i;
            }
            f3 = Math.max(0.0f, f - O);
        } else {
            i2 = i;
            rectF2 = rectF;
            f3 = f;
        }
        Matrix matrix2 = bh9Var.h7;
        matrix2.setRotate(f15);
        matrix2.postScale(rectF2.width() / Math.max(1.0f, rectF2.height()), 1.0f);
        matrix2.postTranslate(rectF2.centerX(), rectF2.centerY());
        float O2 = cn.O(fArr5[i17]);
        if (O2 > 0.05f) {
            SweepGradient sweepGradient = sweepGradientArr[i2];
            sweepGradient.setLocalMatrix(matrix2);
            Paint paint = bh9Var.E1;
            paint.setShader(sweepGradient);
            paint.setColor(-1);
            paint.setAlpha((int) (f2 * 255.0f));
            if (path3 == null) {
                paint.setStrokeWidth(O2);
                RectF rectF3 = bh9Var.Z5;
                rectF3.set(rectF2);
                float f17 = (-O2) / 2.0f;
                rectF3.inset(f17, f17);
                float f18 = (O2 / 2.0f) + f3;
                canvas.drawRoundRect(rectF3, f18, f18, paint);
            } else {
                canvas.save();
                m00.f(canvas, path3);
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
        float O3 = cn.O(fArr5[0]);
        float O4 = cn.O(fArr5[2]);
        if (bh9Var.E6) {
            f4 = 0.0f;
        } else {
            f4 = bh9Var.f6 * ((fArr6[21] * 1.25f) / 100.0f);
        }
        int i18 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
        if (i18 > 0 && bh9Var.D3) {
            fArr = fArr2;
            f5 = bh9Var.c1(rectF2.centerX(), rectF2.top, bh9Var.getWidth(), bh9Var.getHeight());
        } else {
            fArr = fArr2;
            f5 = 0.0f;
        }
        if (i18 > 0 && bh9Var.D3) {
            f6 = bh9Var.c1(rectF2.centerX(), rectF2.bottom, bh9Var.getWidth(), bh9Var.getHeight());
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
                    bh9Var.d7.rewind();
                    Path path4 = bh9Var.d7;
                    f9 = f3;
                    Path.Direction direction = Path.Direction.CW;
                    path4.addRoundRect(rectF2, min3, min3, direction);
                    RectF rectF4 = bh9Var.c7;
                    rectF4.set(rectF2);
                    f11 = min2;
                    rectF4.offset(f19 * f7, f7 * cos);
                    bh9Var.e7.rewind();
                    bh9Var.e7.addRoundRect(rectF4, min3, min3, direction);
                } else {
                    f9 = f3;
                    f10 = min;
                    f11 = min2;
                    bh9Var.d7.set(path3);
                    bh9Var.e7.set(path3);
                    bh9Var.e7.offset(f19 * f7, f7 * cos);
                }
                m00.f(canvas, bh9Var.e7);
                Path path5 = bh9Var.d7;
                Paint paint2 = bh9Var.D1;
                if (i3 == 0) {
                    float f20 = fArr[i2][10];
                    int i21 = bh9Var.f7;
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
                    m00.w(i4, paint2);
                }
                canvas.drawPath(path5, paint2);
                if (i3 != 0) {
                    m00.w(0, paint2);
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
            bh9Var = this;
        }
    }

    public final void D(android.graphics.Canvas r18, defpackage.yg9 r19, int r20, float r21, float r22, float r23, float r24, float r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.D(android.graphics.Canvas, yg9, int, float, float, float, float, float):void");
    }

    public final void E(Canvas canvas, int i, int i2, yg9 yg9Var, yg9 yg9Var2, float f, boolean z, boolean z2) {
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
        bh9 bh9Var = this;
        yg9 yg9Var3 = yg9Var;
        yg9 yg9Var4 = yg9Var2;
        bh9Var.X(yg9Var3);
        bh9Var.X(yg9Var4);
        float M = cn.M(86.0f);
        float M2 = cn.M(70.0f);
        float M3 = cn.M(90.0f) * 1.3f;
        float f8 = bh9Var.O + bh9Var.R;
        float f9 = bh9Var.P + bh9Var.S;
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
                    bh9Var.G0(u0, 3.0f, 10.0f);
                    float f13 = f10;
                    float f14 = (float) (2.0d * u0 * 3.141592653589793d);
                    f3 = f8;
                    float i9 = bh9Var.P4 + yw2.i(floor2, M, f2, f8);
                    float sin = (((float) Math.sin((bh9Var.R3 * 0.45f) + f14)) * cn.M(3.0f)) + (floor * f12) + f9 + bh9Var.Q4;
                    if (i6 == 0) {
                        z3 = z6;
                    } else {
                        z3 = false;
                    }
                    float M4 = cn.M(38.0f);
                    if (z3) {
                        f4 = 1.3f;
                    } else {
                        f4 = 0.9f;
                    }
                    float f15 = M4 * f4;
                    i3 = ceil;
                    float f16 = (float) u0;
                    float A = bxb.A(f16, 0.16f, 0.92f, f15);
                    f5 = M;
                    z4 = z6;
                    f6 = f2;
                    f7 = f13;
                    int i10 = floor2;
                    i4 = floor;
                    i5 = i10;
                    if (J0(i9, sin, A, i7, i2, 0, floor, i10, (Math.max(0.0f, (A / cn.M(24.0f)) - 1.0f) * 0.8f) + 1.0f)) {
                        if (z3) {
                            A *= 0.9f;
                        }
                        float f17 = A;
                        float sin2 = (((float) Math.sin((this.R3 * 0.3f) + f14)) * 4.0f) + ((f16 - 0.5f) * 26.0f);
                        float c0 = c0(59.3d * u0) * 0.3f;
                        int i11 = (i5 - ((i4 - i6) / 2)) - i4;
                        int length = yg9Var4.b.length;
                        int i12 = ((i11 % length) + length) % length;
                        float c02 = c0(71.9d * u0);
                        if (yg9Var3 == null) {
                            D(canvas, yg9Var4, i12, f17, sin2, f14 * 2.0f, e1(z, z2, f - c0), c02);
                        } else {
                            yg9 yg9Var5 = yg9Var4;
                            Drawable[] drawableArr = yg9Var3.b;
                            int length2 = drawableArr.length;
                            int i13 = ((i11 % length2) + length2) % length2;
                            if (drawableArr[i13] == yg9Var5.b[i12]) {
                                D(canvas, yg9Var5, i12, f17, sin2, f14 * 2.0f, 1.0f, c02);
                            } else {
                                float f18 = f14 * 2.0f;
                                float f19 = f - c0;
                                D(canvas, yg9Var3, i13, f17, sin2, f18, e1(z4, false, f19), c02);
                                D(canvas, yg9Var2, i12, f17, sin2, f18, e1(false, false, f19), c02);
                            }
                        }
                    }
                }
                floor2 = i5 + 1;
                bh9Var = this;
                i7 = i;
                yg9Var3 = yg9Var;
                yg9Var4 = yg9Var2;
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
            bh9Var = this;
            yg9Var3 = yg9Var;
            yg9Var4 = yg9Var2;
            z5 = z6;
            M2 = M2;
            M3 = f11;
        }
    }

    public final void E0(yg9 yg9Var, Bitmap bitmap) {
        yg9Var.e = bitmap;
        if (bitmap != null) {
            if (g4e.b[35] > 0.5f) {
                Y(bitmap);
            }
            x0(yg9Var);
        }
        yg9Var.g = AnimationUtils.currentAnimationTimeMillis();
        this.l2 = bitmap;
        invalidate();
    }

    public final void F(android.graphics.Canvas r96, int r97, int r98, defpackage.yg9 r99, boolean r100, boolean r101, float r102) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.F(android.graphics.Canvas, int, int, yg9, boolean, boolean, float):void");
    }

    public final void F0(int i) {
        if (!this.a) {
            return;
        }
        if (i == 2) {
            if (!yuc.h(this.b).p()) {
                d1(0, uo6.M0(2131746038, null), uo6.M0(2131746037, null));
                i0();
                return;
            } else if (this.l1 != i || this.j1 < 0.5f) {
                AnimationUtils.currentAnimationTimeMillis();
            }
        }
        this.l1 = i;
        this.m1 = i;
        this.n1 = 0.0f;
        this.o9.forceFinished(true);
        if (this.j1 > 0.5f) {
            this.g6 = AnimationUtils.currentAnimationTimeMillis();
        }
        if (this.k1 < 0.5f) {
            this.N2 = AnimationUtils.currentAnimationTimeMillis();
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
        float M = cn.M(12.0f);
        jp jpVar = this.P0;
        float c = jpVar.c() + cn.M(2.0f) + M;
        float M2 = rectF.left + cn.M(8.0f);
        O(M2, centerY, M, i, canvas, true);
        jpVar.u(i);
        jpVar.setBounds((int) (M2 + M + cn.M(2.0f)), (int) (centerY - cn.M(8.0f)), (int) (M2 + c + cn.M(40.0f)), (int) (centerY + cn.M(8.0f)));
        jpVar.draw(canvas);
    }

    public final void G0(double d, float f, float f2) {
        double d2;
        float c0 = ((c0(31.7d * d) * (f2 - f)) + f) * cn.M(1.0f);
        float c02 = (c0(37.1d * d) * 11.0f) + 9.0f;
        if (c0(43.3d * d) < 0.5f) {
            d2 = -1.0d;
        } else {
            d2 = 1.0d;
        }
        double d3 = (d * 6.283d) + ((((d2 * 2.0d) * 3.141592653589793d) * this.R3) / c02);
        this.P4 = ((float) Math.cos(d3)) * c0;
        this.Q4 = c0 * ((float) Math.sin(d3));
    }

    public final void H(Canvas canvas, RectF rectF, float f) {
        int i;
        zg9 zg9Var = this.n;
        if (zg9Var != null) {
            i = mr2.f(0.5f, zg9Var.b, zg9Var.c);
        } else {
            i = -12947803;
        }
        Paint paint = this.D1;
        paint.setColor(i | (-16777216));
        paint.setAlpha((int) (Utilities.l(f) * 224.4f));
        canvas.drawRect(rectF, paint);
    }

    public final float H0() {
        return (a1() - b1()) + cn.M(8.0f);
    }

    public final void I(android.graphics.Canvas r30, int r31, org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r32, float r33, float r34, float r35, float r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.I(android.graphics.Canvas, int, org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, float, float, float, float):void");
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
        final yg9 yg9Var = new yg9();
        yg9Var.a = (byte) 2;
        yg9Var.q = i;
        long j = tL_starGiftUnique.id;
        yg9Var.r = (int) (j ^ (j >>> 32));
        ArrayList<TL_stars.StarGiftAttribute> arrayList = tL_starGiftUnique.attributes;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i5);
            i5++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) && (document2 = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document) != null) {
                yg9Var.A = document2;
                yg9Var.c = rn.l(this.b, 9, document2);
            } else if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributeModel) && (document = ((TL_stars.starGiftAttributeModel) starGiftAttribute2).document) != null) {
                yg9Var.z = document;
                yg9Var.d = rn.l(this.b, 24, document);
            }
        }
        e0(this.m2, i);
        obj.b = x(this.m2[0], false);
        int x = x(this.m2[1], true);
        obj.c = x;
        obj.d = this.m2[2];
        obj.e = v(obj.b, x);
        obj.h = Z0(obj.b);
        obj.g = lf9.k(0.5f, obj.b, obj.c);
        yg9Var.j = k1(obj.d, obj.b);
        mr2.k(k1(obj.d, obj.b) | (-16777216), r9);
        double min = Math.min(97.0d, r9[0] + 20.0d);
        double[] dArr = {min};
        Color.colorToHSV(mr2.b(min, dArr[1], dArr[2]), r3);
        float[] fArr = {0.0f, Math.min(1.0f, fArr[1] * 1.15f)};
        yg9Var.s = Color.HSVToColor(fArr) | (-16777216);
        yg9Var.v.setColorFilter(new PorterDuffColorFilter(yg9Var.s, PorterDuff.Mode.SRC_IN));
        yg9Var.t = -1;
        yg9Var.B = tL_starGiftUnique;
        rn rnVar = yg9Var.c;
        if (rnVar != null) {
            rnVar.b(this);
        }
        rn rnVar2 = yg9Var.d;
        if (rnVar2 != null) {
            rnVar2.b(this);
        }
        TLRPC.Document document3 = yg9Var.z;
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
                        TLRPC.DocumentAttribute documentAttribute = document3.attributes.get(i4);
                        if (((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) && (i2 = documentAttribute.w) > 0 && (i3 = documentAttribute.h) > 0) {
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
                float f3 = L9;
                final float f4 = f3 / i2;
                final float f5 = f3 / i3;
                final int i7 = yg9Var.j;
                Utilities.e.b(new Runnable() {
                    @Override
                    public final void run() {
                        Bitmap bitmap;
                        float f6 = f4;
                        float f7 = f5;
                        int i8 = i7;
                        Path path3 = path2;
                        try {
                            int i9 = bh9.L9;
                            bitmap = Bitmap.createBitmap(i9, i9, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmap);
                            canvas.scale(f6, f7);
                            Paint paint = new Paint(1);
                            paint.setColor(i8);
                            canvas.drawPath(path3, paint);
                            bitmap.prepareToDraw();
                        } catch (Throwable th) {
                            rk4.g(th, true);
                            bitmap = null;
                        }
                        cn.g3(new ig9(bh9.this, yg9Var, bitmap, (byte) 1));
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
        setPattern(yg9Var);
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
        if (this.E6) {
            float min = Math.min(0.0f, cn.O(g4e.a[2][8]));
            rectF3 = this.a6;
            rectF2 = rectF;
            rectF3.set(rectF2);
            rectF3.inset(min, min);
            f3 = f - min;
        } else {
            rectF2 = rectF;
            f3 = f;
            rectF3 = rectF2;
        }
        if (!j0(canvas) && this.d3 != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.d3 != null && this.f3 != null) {
            float f7 = this.k3;
            Matrix matrix = this.i3;
            matrix.setScale(f7, f7);
            float f8 = (-f7) / 2.0f;
            matrix.postTranslate(f8, f8);
            this.f3.setLocalMatrix(matrix);
            Paint paint = this.h3;
            paint.setAlpha((int) (Utilities.l(f2) * 255.0f));
            canvas.drawRoundRect(rectF3, f3, f3, paint);
            paint.setAlpha(255);
        }
        this.I1.rewind();
        this.I1.addRoundRect(rectF3, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.I1);
        float[] fArr = g4e.b;
        if (z) {
            f4 = 0.0f;
            c = '\t';
            c2 = 3;
        } else if (m00.q() && j0(canvas)) {
            int i2 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            f4 = 0.0f;
            if (i2 < 0) {
                canvas.saveLayerAlpha(rectF3, (int) (f2 * 255.0f));
            }
            if (this.w6 && this.v6 > 0.004f) {
                canvas.save();
                canvas.scale(8.0f, 8.0f);
                if (this.x6 == null) {
                    this.x6 = yx1.d("qrSheetLift");
                }
                float round = Math.round(this.v6 * 50.0f) / 50.0f;
                c = '\t';
                zg9 zg9Var = this.n;
                if (zg9Var != null) {
                    i = zg9Var.b;
                } else {
                    i = 0;
                }
                if (round == this.y6 && this.z6 == 1 && this.A6 == i) {
                    c2 = 3;
                } else {
                    this.y6 = round;
                    this.z6 = 1;
                    this.A6 = i;
                    Object obj = this.x6;
                    if (zg9Var != null) {
                        d = mr2.h(zg9Var.b);
                    } else {
                        d = 0.3d;
                    }
                    c2 = 3;
                    float B = y50.B(fArr[11], 100.0f, round, 1.0f);
                    float max = ((0.5f - (B * 0.5f)) + ((fArr[10] / 100.0f) * round * ((float) Math.max(0.0d, Math.min(1.0d, (0.85d - d) / 0.45d))))) * 255.0f;
                    m00.y(obj, Math.max(0.5f, cn.O(cn.V1(fArr[2], fArr[12], round)) / 8.0f), new float[]{B, 0.0f, 0.0f, 0.0f, max, 0.0f, B, 0.0f, 0.0f, max, 0.0f, 0.0f, B, 0.0f, max, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                }
                Canvas c3 = m00.c((getWidth() + 7) / 8, (getHeight() + 7) / 8, this.x6);
                c3.scale(0.125f, 0.125f);
                m00.j(c3, this.L1);
                m00.m(this.x6);
                m00.j(canvas, this.x6);
                canvas.restore();
            } else {
                c = '\t';
                c2 = 3;
                Object obj2 = this.M1;
                canvas.save();
                canvas.scale(9.0f, 9.0f);
                m00.j(canvas, obj2);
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
        int i3 = this.X8;
        if (i3 == 0) {
            float f9 = fArr[c2];
            if (this.w6) {
                f6 = fArr[c] * this.v6;
            } else {
                f6 = f4;
            }
            i3 = g((f9 + f6) / 100.0f, 16777215);
        }
        Paint paint2 = this.D1;
        paint2.setColor(i3);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * f2));
        canvas.drawRect(rectF3, paint2);
        zf9.b(canvas, rectF3, f2);
        boolean z2 = this.w6;
        if (!z2 && !this.E6) {
            f5 = (fArr[21] / 100.0f) * this.f6;
        } else {
            f5 = f4;
        }
        if ((f5 > f4 || fArr[39] > f4) && this.D3 && !z2 && !this.E6) {
            int width = getWidth();
            int height = getHeight();
            float c1 = c1(rectF3.left, rectF3.centerY(), width, height);
            float c12 = c1(rectF3.centerX(), rectF3.centerY(), width, height);
            float c13 = c1(rectF3.right, rectF3.centerY(), width, height);
            if (c1 + c12 + c13 > 0.01f) {
                float f10 = ((fArr[39] * 1.25f) / 100.0f) * this.f6 * 0.1f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.J0(float, float, float, int, int, int, int, int, float):boolean");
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
        float M3 = cn.M(222.0f);
        float M4 = cn.M(46.0f);
        float M5 = cn.M(54.0f);
        if (this.C0) {
            f = M4 + M4;
        } else {
            f = M4 + M5 + M4;
        }
        int i4 = (this.j1 > 0.5f ? 1 : (this.j1 == 0.5f ? 0 : -1));
        RectF rectF = this.N5;
        if (i4 > 0) {
            M = (rectF.bottom + cn.M(6.0f)) - f;
        } else {
            M = rectF.top - cn.M(6.0f);
        }
        float f6 = M;
        float width = (getWidth() - M3) / 2.0f;
        RectF rectF2 = this.O8;
        rectF2.set(width, f6, M3 + width, f + f6);
        float f7 = this.I8;
        float f8 = this.J8;
        float l = Utilities.l(this.o1);
        float V1 = cn.V1(rectF.left, rectF2.left, f7);
        float V12 = cn.V1(rectF.top, rectF2.top, f8);
        float V13 = cn.V1(rectF.right, rectF2.right, f7);
        float V14 = cn.V1(rectF.bottom, rectF2.bottom, f8);
        RectF rectF3 = this.N8;
        rectF3.set(V1, V12, V13, V14);
        float min = Math.min(rectF3.height() / 2.0f, Math.min(rectF3.width() / 2.0f, cn.V1(rectF.height() / 2.0f, cn.M(22.0f), Utilities.l(f8))));
        float y = jz6.y(this.K8, 9.0f, 1.0f, -0.25f) * cn.M(5.0f);
        float f9 = rectF3.left;
        float f10 = rectF3.top;
        float f11 = rectF3.right;
        float f12 = 1.0f;
        float f13 = rectF3.bottom;
        float centerX = rectF3.centerX();
        this.M8.rewind();
        float f14 = f9 + min;
        this.M8.moveTo(f14, f10);
        float f15 = f11 - min;
        this.M8.lineTo(f15, f10);
        float f16 = f10 + min;
        this.M8.quadTo(f11, f10, f11, f16);
        float f17 = f13 - min;
        this.M8.lineTo(f11, f17);
        this.M8.quadTo(f11, f13, f15, f13);
        float f18 = f13 + y;
        this.M8.cubicTo(cn.V1(f15, centerX, 0.55f), f18, cn.V1(f14, centerX, 0.55f), f18, f14, f13);
        this.M8.quadTo(f9, f13, f9, f17);
        this.M8.lineTo(f9, f16);
        this.M8.quadTo(f9, f10, f14, f10);
        this.M8.close();
        RectF rectF4 = this.K1;
        rectF4.set(f9, f10, f11, Math.max(0.0f, y) + f13);
        Path path = this.M8;
        canvas2.save();
        canvas2.clipPath(path);
        float f19 = 255.0f;
        if (m00.q() && j0(canvas)) {
            Object obj = this.M1;
            canvas2.save();
            canvas2.scale(9.0f, 9.0f);
            m00.j(canvas2, obj);
            canvas2.restore();
        } else if (this.d3 != null) {
            Paint paint = this.g3;
            paint.setAlpha((int) (Utilities.l(1.0f) * 255.0f));
            Bitmap bitmap2 = this.d3;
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
        zf9.b(canvas2, rectF4, 1.0f);
        canvas2.restore();
        C(canvas2, path, rectF4, 0.0f, 1.0f);
        canvas2.save();
        canvas2.clipPath(this.M8);
        float f20 = l / 0.3f;
        float l2 = 1.0f - Utilities.l(f20);
        float f21 = 0.004f;
        float f22 = 0.15f;
        boolean z = false;
        int i5 = 1;
        if (l2 > 0.004f) {
            canvas2.saveLayerAlpha(rectF4, (int) (l2 * 255.0f));
            float l3 = 1.0f - (Utilities.l(f20) * 0.15f);
            canvas2.scale(l3, l3, rectF.centerX(), rectF.centerY());
            this.X5 = true;
            int width2 = getWidth();
            System.currentTimeMillis();
            B(canvas2, width2);
            this.X5 = false;
            canvas2.restore();
        }
        float centerX2 = rectF3.centerX() - rectF2.centerX();
        float f23 = rectF3.top - rectF2.top;
        float f24 = 0.6f;
        if (Math.abs(this.K8) < 0.6f) {
            centerX2 = Math.round(centerX2);
            f23 = Math.round(f23);
        }
        canvas2.save();
        canvas2.translate(centerX2, f23);
        TextPaint textPaint = this.G1;
        textPaint.setSubpixelText(true);
        textPaint.setLinearText(false);
        boolean z2 = this.B0;
        String M0 = uo6.M0(2131746049, null);
        if (z2) {
            i = 2131746053;
        } else {
            i = 2131746051;
        }
        String[] strArr = {M0, uo6.M0(i, null), uo6.M0(2131746048, null)};
        if (this.B0) {
            i2 = 2131746052;
        } else {
            i2 = 2131746050;
        }
        String[] strArr2 = {null, uo6.M0(i2, null), null};
        int i6 = 0;
        float f25 = f6;
        while (i6 < 3) {
            RectF[] rectFArr = this.C8;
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
                    M(canvas2, i6, rectFArr[i6], z);
                    canvas2.save();
                    float f27 = (f2 / 2.0f) + f25;
                    if (i6 == 2) {
                        i3 = i6;
                        o0(canvas2, this.P1, rectF2.left + cn.M(26.0f), f27, cn.M(20.0f), f1);
                        canvas2 = canvas;
                    } else {
                        i3 = i6;
                        if (i3 == 0) {
                            canvas2 = canvas;
                            o0(canvas2, this.W1, rectF2.left + cn.M(26.0f), f27, cn.M(20.0f), f1);
                        } else {
                            canvas2 = canvas;
                            boolean z3 = this.B0;
                            if (z3) {
                                bitmap = this.S8;
                            } else {
                                bitmap = this.T8;
                            }
                            if (bitmap != null) {
                                f5 = 26.0f;
                            } else {
                                int round = Math.round(cn.M(22.4f));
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
                                if (z3) {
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
                                    this.S8 = createBitmap;
                                } else {
                                    this.T8 = createBitmap;
                                }
                                bitmap = createBitmap;
                            }
                            float M6 = rectF2.left + cn.M(f5);
                            Paint paint6 = this.U8;
                            paint6.setColor(-1);
                            paint6.setAlpha((int) (f3 * f1));
                            canvas2.drawBitmap(bitmap, M6 - (bitmap.getWidth() / 2.0f), f27 - (bitmap.getHeight() / 2.0f), paint6);
                        }
                    }
                    textPaint.setTextSize(cn.M(15.0f));
                    textPaint.setColor(-1);
                    textPaint.setAlpha((int) (f1 * f3));
                    String str = strArr[i3];
                    float M7 = rectF2.left + cn.M(52.0f);
                    if (strArr2[i3] != null) {
                        M2 = f27 - cn.M(2.0f);
                    } else {
                        M2 = cn.M(5.0f) + f27;
                    }
                    canvas2.drawText(str, M7, M2, textPaint);
                    if (strArr2[i3] != null) {
                        textPaint.setTextSize(cn.M(12.0f));
                        textPaint.setColor(-1493172225);
                        textPaint.setAlpha((int) (166.0f * f1));
                        canvas2.drawText(strArr2[i3], rectF2.left + cn.M(52.0f), f27 + cn.M(14.0f), textPaint);
                    }
                    canvas2.restore();
                }
                f25 = f26;
            }
            i6 = i3 + 1;
            f19 = f3;
            f21 = f4;
            f22 = 0.15f;
            z = false;
            i5 = 1;
            f24 = 0.6f;
            f12 = 1.0f;
        }
        canvas2.restore();
        canvas2.restore();
    }

    public final void K0() {
        if (this.a5 == null && !this.Z4) {
            this.Z4 = true;
            Utilities.e.b(new sg9(this, mr2.p(mr2.f(0.4f, N0(), -16777216), 16), (byte) 0));
        }
    }

    public final void L(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        LinearGradient linearGradient;
        float min = Math.min(f3, f4);
        float max = Math.max(f3, f4);
        int i = (min > 0.002f ? 1 : (min == 0.002f ? 0 : -1));
        Paint paint = this.e6;
        if (i > 0) {
            paint.setShader(null);
            paint.setColor(g(min, 16777215));
            canvas.drawRect(f, rectF.top, f2, rectF.bottom, paint);
        }
        float f5 = max - min;
        if (f5 > 0.002f) {
            if (f4 >= f3) {
                linearGradient = this.b6;
            } else {
                linearGradient = this.c6;
            }
            Matrix matrix = this.d6;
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
        if (this.D3 && this.v4 > 0.001f) {
            float f2 = this.u4;
            float[] fArr = g4e.b;
            float max = f2 / Math.max(0.3f, fArr[50]);
            if (max <= 4.0f && max >= -4.0f) {
                return Math.min(cn.O(fArr[42]), (cn.M(3.5f) / 2.0f) / 0.607f) * f * max * ((float) Math.exp((-0.5f) * max * max)) * this.v4;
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
        if (this.v9 == i) {
            z2 = true;
        } else {
            z2 = false;
        }
        long[] jArr = this.B9;
        if (!z2) {
            long j = jArr[i];
            if (j == 0) {
                return;
            }
            X0 = this.C9[i] * ((float) Math.exp(((float) (-(currentAnimationTimeMillis - j))) / 180.0f));
        } else {
            X0 = X0(i, currentAnimationTimeMillis);
        }
        if (!z2 && X0 < 0.004f) {
            jArr[i] = 0;
            return;
        }
        float B = bxb.B(X0, 2.0f, 3.0f, X0 * X0);
        float min = Math.min(1.0f, ((float) (currentAnimationTimeMillis - this.A9[i])) / 320.0f);
        float f = 1.0f - min;
        float f2 = bs1.f(f, f, f, 1.0f);
        if (!z2 || X0 < 0.996f || min < 1.0f) {
            invalidate();
        }
        float max = Math.max(rectF.left, Math.min(rectF.right, this.y9[i]));
        float max2 = Math.max(rectF.top, Math.min(rectF.bottom, this.z9[i]));
        float max3 = (float) Math.max(Math.hypot(max - rectF.left, max2 - rectF.top), Math.max(Math.hypot(max - rectF.right, max2 - rectF.top), Math.max(Math.hypot(max - rectF.left, max2 - rectF.bottom), Math.hypot(max - rectF.right, max2 - rectF.bottom))));
        if (z) {
            i2 = 335544320;
        } else {
            i2 = 738197503;
        }
        int i3 = (16777215 & i2) | (((int) ((i2 >>> 24) * B)) << 24);
        Paint paint = this.w9;
        paint.setColor(i3);
        this.x9.rewind();
        if (i != 3 && i != 4 && i != 11) {
            if (i < 6 && i != 5) {
                this.x9.addRect(rectF, Path.Direction.CW);
            } else {
                float min2 = Math.min(cn.M(20.0f), rectF.height() / 2.0f);
                this.x9.addRoundRect(rectF, min2, min2, Path.Direction.CW);
            }
        } else {
            this.x9.addOval(rectF, Path.Direction.CW);
        }
        canvas.save();
        canvas.clipPath(this.x9);
        canvas.drawCircle(max, max2, Math.max(cn.M(6.0f), max3 * f2), paint);
        canvas.restore();
    }

    public final void M0(int i, zg9 zg9Var, int i2, int i3) {
        int i4 = i * 7;
        byte b = zg9Var.a;
        float[] fArr = this.o3;
        if (b == 0 && zg9Var.f == K9) {
            fArr[i4] = 0.0f;
            fArr[i4 + 1] = 0.0f;
            fArr[i4 + 2] = 0.0f;
            float f = O9;
            fArr[i4 + 3] = f;
            float f2 = P9;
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
        int i6 = zg9Var.b;
        int[] iArr = this.q3;
        iArr[i5] = i6;
        iArr[i5 + 1] = zg9Var.g;
        iArr[i5 + 2] = zg9Var.c;
    }

    public final void N(android.graphics.Canvas r67, int r68, int r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.N(android.graphics.Canvas, int, int):void");
    }

    public final int N0() {
        zg9 zg9Var = this.n;
        if (zg9Var == null) {
            return -16777216;
        }
        if (this.s < 1.0f && this.r != null) {
            float l = (l() / 2.0f) + m();
            float l2 = Utilities.l(((((((float) Math.hypot(Math.max(this.x, getWidth() - this.x), Math.max(this.y, getHeight() - this.y))) + cn.M(60.0f)) * x1(this.s)) - ((float) Math.hypot((getWidth() / 2.0f) - this.x, l - this.y))) + cn.M(80.0f)) / cn.M(160.0f));
            int i = this.r.e;
            int i2 = this.n.e;
            float B = bxb.B(l2, 2.0f, 3.0f, l2 * l2);
            double[] dArr = this.v3;
            mr2.k(i, dArr);
            double[] dArr2 = this.w3;
            mr2.k(i2, dArr2);
            double d = B;
            double[] dArr3 = this.x3;
            if (dArr3.length == 3) {
                double d2 = 1.0d - d;
                double d3 = (dArr2[0] * d) + (dArr[0] * d2);
                dArr3[0] = d3;
                double d4 = (dArr2[1] * d) + (dArr[1] * d2);
                dArr3[1] = d4;
                double d5 = (dArr2[2] * d) + (dArr[2] * d2);
                dArr3[2] = d5;
                return mr2.b(d3, d4, d5);
            }
            to6.k("outResult must have a length of 3.");
            return 0;
        }
        return zg9Var.e;
    }

    public final void O(float f, float f2, float f3, int i, Canvas canvas, boolean z) {
        PorterDuffColorFilter m1 = m1(i);
        ch9 ch9Var = this.Y1;
        ch9Var.setColorFilter(m1);
        ch9Var.setAlpha(255);
        float f4 = f3 / 2.0f;
        float f5 = f2 - f4;
        float f6 = f + f3;
        float f7 = f2 + f4;
        ch9Var.setBounds((int) f, (int) f5, (int) f6, (int) f7);
        if (!z) {
            ch9Var.draw(canvas);
            return;
        }
        float f8 = f3 * 0.095f;
        float f9 = (0.28f * f3) + f;
        float f10 = f2 - (0.21f * f3);
        float f11 = (0.74f * f3) + f;
        float f12 = (0.25f * f3) + f2;
        float M = f - cn.M(2.0f);
        float M2 = f5 - cn.M(2.0f);
        float M3 = f6 + cn.M(2.0f);
        float M4 = f7 + cn.M(2.0f);
        RectF rectF = this.Z5;
        rectF.set(M, M2, M3, M4);
        canvas.saveLayer(rectF, null);
        ch9Var.draw(canvas);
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
        Bitmap bitmap = this.W2;
        if (bitmap != null) {
            bitmap.recycle();
            this.W2 = null;
        }
        vi9 vi9Var = this.e9;
        if (vi9Var != null) {
            vi9Var.y(false);
            this.e9 = null;
        }
        vi9 vi9Var2 = this.p8;
        if (vi9Var2 != null) {
            vi9Var2.y(false);
            this.p8 = null;
        }
        rn rnVar = this.o8;
        if (rnVar != null) {
            rnVar.o(this);
            this.o8 = null;
            this.q8 = 0L;
        }
        P0(this.J);
        P0(this.K);
        removeCallbacks(this.t9);
        qfb qfbVar = this.n2;
        if (qfbVar != null) {
            qfbVar.f();
        }
        VelocityTracker velocityTracker = this.o0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.o0 = null;
        }
        VelocityTracker velocityTracker2 = this.q9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.q9 = null;
        }
        HashMap hashMap = this.N7;
        for (rn rnVar2 : hashMap.values()) {
            rnVar2.o(this);
        }
        for (Drawable drawable : this.N.values()) {
            if (drawable instanceof rn) {
                ((rn) drawable).o(this);
            }
        }
        hashMap.clear();
        HashMap hashMap2 = this.O7;
        for (ah9 ah9Var : hashMap2.values()) {
            pn pnVar = ah9Var.a;
            if (pnVar != null) {
                pnVar.b();
            }
        }
        hashMap2.clear();
    }

    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.t1 != null && f4 > 0.004f) {
            TextPaint textPaint = this.D2;
            textPaint.setTextSize(cn.M(15.0f));
            textPaint.setColor(-1);
            textPaint.setAlpha((int) (f4 * 255.0f));
            canvas.drawText(this.t1, ((f + f3) - cn.M(16.0f)) - textPaint.measureText(this.t1), f2 + cn.M(5.0f), textPaint);
            textPaint.setAlpha(255);
        }
    }

    public final void P0(yg9 yg9Var) {
        if (yg9Var != null) {
            rn rnVar = yg9Var.c;
            if (rnVar != null) {
                rnVar.o(this);
            }
            rn rnVar2 = yg9Var.d;
            if (rnVar2 != null && !this.N7.containsValue(rnVar2)) {
                yg9Var.d.o(this);
            }
            yg9Var.G = true;
            yf9 yf9Var = yg9Var.F;
            if (yf9Var != null) {
                yf9Var.e = true;
                v28.f(yf9Var.a).n(yf9Var, v28.a2);
                yg9Var.F = null;
            }
        }
    }

    public final void Q(float f, float f2, float f3, Canvas canvas, boolean z) {
        Canvas canvas2;
        Canvas canvas3;
        Drawable drawable;
        float f4;
        float f5;
        if (this.a9 != 0) {
            if (z) {
                float M = f2 - cn.M(10.0f);
                Paint.Style style = Paint.Style.STROKE;
                Paint paint = this.V8;
                paint.setStyle(style);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeWidth(cn.M(2.0f));
                paint.setColor(-1);
                paint.setAlpha(255);
                float M2 = ((cn.M(26.0f) + f) - cn.M(10.0f)) + cn.M(10.0f);
                float M3 = M + cn.M(11.0f);
                float M4 = cn.M(7.25f);
                float f6 = 1.0f;
                if (f3 >= 0.0f) {
                    float l = 1.0f - Utilities.l(f3 / 0.42f);
                    float f7 = bs1.f(l, l, l, 1.0f);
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
                RectF rectF = this.W8;
                rectF.set(M2 - M4, f9, M2 + M4, M4 + M3);
                canvas.drawArc(rectF, -82.0f, f6 * 344.0f, false, paint);
                canvas.drawLine(M2, f9, M2, M + cn.M(2.2f), paint);
                double radians = Math.toRadians(f4 - 90.0f);
                canvas3 = canvas;
                canvas3.drawLine(M2, M3, bs1.e(3.8f, (float) Math.cos(radians), M2), bs1.e(3.8f, (float) Math.sin(radians), M3), paint);
                paint.setStyle(Paint.Style.FILL);
                canvas3.drawCircle(M2, M3, cn.O(1.2f), paint);
            } else {
                canvas3 = canvas;
                if (n()) {
                    vi9 o1 = o1();
                    int M5 = cn.M(28.0f);
                    float f10 = M5 / 2.0f;
                    int i = (int) (f2 - f10);
                    o1.setBounds((int) ((cn.M(26.0f) + f) - f10), i, ((int) ((cn.M(26.0f) + f) - f10)) + M5, M5 + i);
                    o1.draw(canvas3);
                } else {
                    int i2 = this.a9;
                    if (i2 == 2131232129) {
                        vi9 p1 = p1();
                        int M6 = cn.M(28.0f);
                        float f11 = M6 / 2.0f;
                        int i3 = (int) (f2 - f11);
                        p1.setBounds((int) ((cn.M(26.0f) + f) - f11), i3, ((int) ((cn.M(26.0f) + f) - f11)) + M6, M6 + i3);
                        p1.draw(canvas3);
                    } else {
                        if (i2 == 2131232357) {
                            drawable = this.W1;
                        } else if (i2 == 2131232118) {
                            drawable = this.O1;
                        } else {
                            drawable = this.X1;
                        }
                        o0(canvas3, drawable, f + cn.M(26.0f), f2, cn.M(20.0f), 1.0f);
                        canvas2 = canvas3;
                    }
                }
            }
            canvas2 = canvas3;
        } else {
            canvas2 = canvas;
            vi9 q1 = q1();
            int M7 = cn.M(27.0f);
            float f12 = M7 / 2.0f;
            int i4 = (int) (f2 - f12);
            q1.setBounds((int) ((cn.M(26.0f) + f) - f12), i4, ((int) ((cn.M(26.0f) + f) - f12)) + M7, M7 + i4);
            q1.draw(canvas2);
        }
        TextPaint textPaint = this.G1;
        textPaint.setColor(-1);
        float f13 = this.w1;
        if (f13 <= 0.0f) {
            f13 = cn.M(15.0f);
        }
        textPaint.setTextSize(f13);
        String str = this.Y8;
        float M8 = f + cn.M(48.0f);
        float M10 = cn.M(5.0f) + f2;
        int indexOf = str.indexOf(10);
        if (indexOf >= 0) {
            canvas.drawText(str, 0, indexOf, M8, M10 - cn.M(9.0f), (Paint) textPaint);
            canvas.drawText(str, indexOf + 1, str.length(), M8, M10 + cn.M(9.0f), (Paint) textPaint);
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
        int i = this.v9;
        if (i >= 0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.C9[i] = X0(i, currentAnimationTimeMillis);
            this.B9[i] = currentAnimationTimeMillis;
            invalidate();
        }
        this.v9 = -1;
    }

    public final void R(android.graphics.Canvas r30, int r31, long r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.R(android.graphics.Canvas, int, long):void");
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
        int i = this.Z7;
        if (i >= 0 && this.b8 < this.a8) {
            this.c8 = j1(i);
            this.b8 = AnimationUtils.currentAnimationTimeMillis();
            invalidate();
        }
    }

    public final float T(float f) {
        float f2;
        if (this.U4 >= 1.0f) {
            return 1.0f;
        }
        if (this.X4) {
            f2 = 0.85f;
        } else {
            f2 = 0.92f;
        }
        return cn.V1(f2, 1.0f, f);
    }

    public final android.graphics.Bitmap T0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.T0():android.graphics.Bitmap");
    }

    public final Drawable U(String str) {
        HashMap hashMap = this.N;
        Drawable drawable = (Drawable) hashMap.get(str);
        if (drawable == null) {
            drawable = s24.g(str);
            if (drawable == null) {
                drawable = s24.g(str.replace("️", ""));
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
            int M = cn.M(12.0f) + cn.M(8.0f);
            this.y2 = this.P0.c() + cn.M(2.0f) + M + cn.M(11.0f);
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
            kf9 kf9Var = this.x0;
            if (kf9Var != null) {
                i1(kf9Var);
            }
            t1(true);
            if (str != null) {
                d1(0, str, null);
            }
            i0();
            this.e = null;
            this.y0 = null;
            r29 r29Var = this.c;
            if (r29Var != null) {
                r29Var.F(0);
            }
        }
    }

    public final Bitmap V(rn rnVar) {
        Bitmap m;
        in inVar = rnVar.k;
        if (inVar != null) {
            vi9 x = inVar.x();
            if (x != null) {
                if (!this.Y2) {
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
                ho l = inVar.l();
                if (l != null) {
                    if (!this.Y2) {
                        l.D(System.currentTimeMillis());
                    }
                    if (l.s()) {
                        return l.m();
                    }
                } else if (inVar.B() && inVar.D() && (m = inVar.m()) != null && !m.isRecycled()) {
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
        return Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - this.N2)) / 420.0f);
    }

    public final defpackage.yg9 W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.W():yg9");
    }

    public final void X(yg9 yg9Var) {
        TLRPC.Document document;
        if (yg9Var != null && !yg9Var.G && yg9Var.a == 2 && yg9Var.F == null && (document = yg9Var.A) != null) {
            yg9Var.F = new yf9(this.b, document, yg9Var.B, cn.M(48.0f), new fe5(this, yg9Var, (byte) 29));
        }
    }

    public final float X0(int i, long j) {
        return 1.0f - ((1.0f - this.D9[i]) * ((float) Math.exp(((float) (-(j - this.A9[i]))) / 90.0f)));
    }

    public final boolean Y(Bitmap bitmap) {
        float[] fArr = g4e.b;
        float f = fArr[36];
        float f2 = fArr[38];
        float f3 = fArr[24];
        if (this.W3 != null && this.X3 == bitmap && f == this.Y3 && f2 == this.Z3 && f3 == this.a4) {
            return true;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return false;
        }
        this.X3 = bitmap;
        this.Y3 = f;
        this.Z3 = f2;
        this.a4 = f3;
        Bitmap bitmap2 = this.W3;
        if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || this.W3.getHeight() != bitmap.getHeight()) {
            this.W3 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        }
        this.W3.eraseColor(0);
        Canvas canvas = new Canvas(this.W3);
        double radians = Math.toRadians(f3);
        float f4 = (float) (-Math.cos(radians));
        float f5 = (float) (-Math.sin(radians));
        float O = cn.O(f);
        float O2 = cn.O(f2);
        float f6 = f4 * O2;
        float f7 = O2 * f5;
        canvas.drawBitmap(bitmap, f6, f7, (Paint) null);
        canvas.drawBitmap(bitmap, f6 - (f4 * O), f7 - (f5 * O), this.b4);
        return true;
    }

    public final void Y0(zg9 zg9Var, float f, float f2) {
        if (zg9Var != null) {
            this.f7 = W0(zg9Var.c);
        }
        if (this.k2) {
            if (this.r != null) {
                this.r = null;
            }
            this.n = zg9Var;
            this.s = 1.0f;
            invalidate();
            return;
        }
        this.r = this.n;
        this.n = zg9Var;
        this.s = 0.0f;
        this.w = System.currentTimeMillis();
        this.x = f;
        this.y = f2;
        this.u0++;
        i0();
        invalidate();
    }

    public final void Z(yg9 yg9Var) {
        rn rnVar;
        in inVar;
        if (yg9Var != null && yg9Var.e == null && (rnVar = yg9Var.c) != null) {
            yf9 yf9Var = yg9Var.F;
            if ((yf9Var == null || yf9Var.h) && (inVar = rnVar.k) != null && inVar.B() && inVar.D()) {
                int M = cn.M(48.0f);
                Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                yg9Var.c.setBounds(0, 0, M, M);
                yg9Var.c.setColorFilter(null);
                yg9Var.c.setAlpha(255);
                inVar.l1 = 1.0f;
                yg9Var.c.draw(canvas);
                E0(yg9Var, createBitmap);
            }
        }
    }

    public final String a0() {
        String M0 = uo6.M0(2131746043, null);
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
        return (getHeight() - this.z3) - cn.M(10.0f);
    }

    public final float b(double d) {
        float f = this.E4;
        double sin = Math.sin((f * 78.233d) + (((f * 17.31d) + d) * 12.9898d)) * 43758.5453d;
        return ((float) (sin - Math.floor(sin))) * 300.0f;
    }

    public final float b1() {
        float M;
        float max = Math.max(cn.M(160.0f), a1() - ((((l() + (cn.M(51.0f) + this.y3)) + cn.M(24.0f)) + cn.M(11.0f)) + cn.M(13.0f)));
        if (this.l1 == 2 && this.B1) {
            ArrayList arrayList = this.z1;
            if (arrayList.size() <= 3) {
                float width = ((getWidth() - (cn.M(10.0f) << 1)) - cn.M(8.0f)) / 3.0f;
                if (arrayList.isEmpty()) {
                    M = cn.M(286.0f);
                } else {
                    M = cn.M(8.0f) + width;
                }
                max = Math.min(max, M);
            }
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f = this.U2;
        if (f >= 0.0f && this.j1 >= 0.01f) {
            if (f != max) {
                long min = Math.min(64L, Math.max(0L, currentAnimationTimeMillis - this.V2));
                float f2 = this.U2;
                float z = pl4.z(1.0f, (float) Math.exp(((float) (-min)) / 140.0f), max - f2, f2);
                this.U2 = z;
                if (Math.abs(max - z) < 0.5f) {
                    this.U2 = max;
                } else {
                    invalidate();
                }
            }
        } else {
            this.U2 = max;
        }
        this.V2 = currentAnimationTimeMillis;
        return this.U2;
    }

    public final void c() {
        zg9 zg9Var;
        Runnable runnable = this.i2;
        if (runnable != null) {
            runnable.run();
        }
        if (!this.j2 && !this.M.isEmpty() && (zg9Var = this.n) != null && (zg9Var.a != 0 || this.J.a == 2)) {
            this.X7 = AnimationUtils.currentAnimationTimeMillis();
            this.U7 = -1;
            this.S7 = 0.0f;
            setSceneFromCard(t(this.Q7));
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
        if (!this.D3) {
            return 0.0f;
        }
        float f9 = i;
        float f10 = f - (f9 / 2.0f);
        float f11 = this.M3;
        float f12 = i2;
        float f13 = f2 - (f12 / 2.0f);
        float f14 = (this.N3 * f13) + (f10 * f11);
        float f15 = 1.0f;
        float max = Math.max(1.0f, ((Math.abs(this.N3) * f12) + (Math.abs(f11) * f9)) / 2.0f);
        float[] fArr = g4e.b;
        float f16 = fArr[19] / 100.0f;
        if (f16 > 0.0f) {
            float f17 = this.N3;
            float max2 = ((f13 * this.M3) + (f10 * (-f17))) / Math.max(1.0f, ((Math.abs(this.M3) * f12) + (Math.abs(f17) * f9)) / 2.0f);
            f14 -= ((f16 * f9) * max2) * max2;
        }
        float f18 = (f14 - this.B3) / this.C3;
        float f19 = fArr[20] / 100.0f;
        if (f19 > 0.0f) {
            f18 += (((((float) Math.asin(jz6.y(f14, max, 1.0f, -1.0f))) - Math.max(-2.1991148f, Math.min(2.1991148f, (this.B3 / max) * 1.5707964f))) / ((this.C3 / max) * 1.5707964f)) - f18) * f19;
            f3 = hd9.d(1.0f, (float) Math.cos(Math.max(-1.5707964f, Math.min(1.5707964f, asin))), (f19 * fArr[31]) / 100.0f, 1.0f);
        } else {
            f3 = 1.0f;
        }
        this.s4 = f18;
        float f20 = this.J3;
        this.t4 = f20 * f3;
        float f21 = fArr[34] / 100.0f;
        int i4 = (f18 > 4.0f ? 1 : (f18 == 4.0f ? 0 : -1));
        if ((i4 > 0 || f18 < -4.0f) && f21 <= 0.0f) {
            this.q4 = 0.0f;
            return 0.0f;
        }
        float f22 = fArr[32];
        float f23 = f18 / fArr[29];
        yg9 yg9Var = this.J;
        if (yg9Var != null && yg9Var.a == 1) {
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
        this.q4 = f7;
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
        return this.J3 * f5 * f26;
    }

    public final void d(int i) {
        boolean z = true;
        this.j2 = true;
        if (this.J.a == 0) {
            z = false;
        }
        this.M.clear();
        this.S7 = 0.0f;
        this.Q7 = i;
        zg9 zg9Var = this.n;
        if (zg9Var == null || zg9Var.a != 0 || zg9Var.f != i) {
            setSceneFromCard(t(i));
        }
        if (z) {
            setPattern(new yg9());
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
            postDelayed(new bh6(this, i, str, str2, (byte) 22), currentTimeMillis);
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
        if (z && hg0.h != null) {
            int i3 = 0;
            while (true) {
                int[] iArr = hg0.h;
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
            i2 = J9;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            this.j2 = true;
            this.Q7 = i2;
            zg9 zg9Var = this.n;
            if (zg9Var == null || zg9Var.a != 0 || zg9Var.f != i2) {
                setSceneFromCard(t(i2));
            }
            this.S7 = 0.0f;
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
                    String m = jz6.m(j, "c:");
                    HashMap hashMap = this.N;
                    if (!hashMap.containsKey(m)) {
                        rn m2 = rn.m(this.b, j, null, 2);
                        m2.b(this);
                        hashMap.put(m, m2);
                    }
                    if (!arrayList2.contains(m)) {
                        arrayList2.add(m);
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
        ArrayList<TL_stars.StarGiftAttribute> arrayList = ((TL_stars.TL_starGiftUnique) this.z1.get(i)).attributes;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i2);
            i2++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributeBackdrop) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) starGiftAttribute2;
                iArr[0] = stargiftattributebackdrop.center_color | (-16777216);
                iArr[1] = stargiftattributebackdrop.edge_color | (-16777216);
                iArr[2] = stargiftattributebackdrop.pattern_color | (-16777216);
            }
        }
    }

    public final float f(float f, float f2, float f3) {
        float z = pl4.z(f2, f, 1.0f - ((float) Math.pow(1.0f - f3, this.c3)), f);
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

    public final rn g0(long j, TLRPC.Document document) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.N7;
        rn rnVar = (rn) hashMap.get(valueOf);
        if (rnVar == null) {
            rn l = rn.l(this.b, 24, document);
            l.b(this);
            hashMap.put(Long.valueOf(j), l);
            return l;
        }
        return rnVar;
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
        zg9 zg9Var = this.n;
        if (zg9Var != null && zg9Var.a == 0) {
            return zg9Var.f;
        }
        return -1;
    }

    public TL_stars.TL_starGiftUnique getThemeGift() {
        int i;
        yg9 yg9Var = this.J;
        if (yg9Var.a == 2 && (i = yg9Var.q) >= 0) {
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

    public final void i1(kf9 kf9Var) {
        lf9 lf9Var = this.w0;
        if (lf9Var.q == 2 && lf9Var.o < 1.0f) {
            lf9Var.m = kf9Var;
            invalidate();
            return;
        }
        postDelayed(new jg9(this, kf9Var, (byte) 3), 40L);
    }

    public final boolean j0(Canvas canvas) {
        if (i()) {
            if ((this.W4 || this.e2) && canvas.isHardwareAccelerated() && m00.p(this.M1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final float j1(int i) {
        if (i != this.Z7) {
            return 1.0f;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        long j = this.b8;
        long j2 = this.a8;
        if (j < j2) {
            float l = 1.0f - Utilities.l(((float) (currentAnimationTimeMillis - j2)) / 110.0f);
            return 1.0f - ((1.0f - (l * l)) * 0.08f);
        }
        double g1 = g1(((float) (currentAnimationTimeMillis - j)) / 1000.0f, 0.6d, 0.28d);
        if (currentAnimationTimeMillis - this.b8 > 900) {
            this.Z7 = -1;
            return 1.0f;
        }
        float f = this.c8;
        return ((1.0f - f) * ((float) g1)) + f;
    }

    public final float l() {
        return cn.V1(1.07f, 1.0f, this.H2) * getWidth() * 0.745f;
    }

    public final void l0() {
        if (this.Y8 == null) {
            this.y1 = 0L;
            return;
        }
        this.y1 = 0L;
        if (this.R8) {
            this.R8 = false;
            this.Q8 = AnimationUtils.currentAnimationTimeMillis();
        }
        this.Z8 = true;
        invalidate();
    }

    public final ah9 l1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        Long valueOf = Long.valueOf(tL_starGiftUnique.id);
        HashMap hashMap = this.O7;
        ah9 ah9Var = (ah9) hashMap.get(valueOf);
        ah9 ah9Var2 = ah9Var;
        if (ah9Var == null) {
            ?? obj = new Object();
            ArrayList<TL_stars.StarGiftAttribute> arrayList = tL_starGiftUnique.attributes;
            int size = arrayList.size();
            TLRPC.Document document = null;
            int i = 0;
            while (i < size) {
                TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i);
                i++;
                TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                    document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                }
            }
            if (document != null) {
                pn pnVar = new pn(cn.M(28.0f), this);
                obj.a = pnVar;
                pnVar.i(document, false);
                obj.a.a();
                obj.b = document.id;
            }
            hashMap.put(Long.valueOf(tL_starGiftUnique.id), obj);
            ah9Var2 = obj;
        }
        return ah9Var2;
    }

    public final float m() {
        float max = ((1.0f - Math.max(this.O2, this.H2)) * cn.M(16.0f)) + (((getHeight() * 0.468f) - (l() / 2.0f)) - cn.M(15.0f));
        float a1 = (((a1() - b1()) - cn.M(13.0f)) - (cn.M(35.0f) * Math.max(this.O2, this.H2))) - l();
        return cn.V1(max, Math.max(cn.M(51.0f) + this.y3, Math.min(max, a1)), this.j1);
    }

    public final PorterDuffColorFilter m1(int i) {
        SparseArray sparseArray = this.i7;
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
        if (this.a9 == 2131232357 && (str = this.Y8) != null && !s0(str)) {
            return true;
        }
        return false;
    }

    public final boolean n0(float f, float f2) {
        if (this.t1 != null && this.R8) {
            RectF rectF = this.P8;
            if (!rectF.isEmpty()) {
                float f3 = rectF.right;
                TextPaint textPaint = this.D2;
                textPaint.setTextSize(cn.M(15.0f));
                RectF rectF2 = this.u1;
                rectF2.set((f3 - textPaint.measureText(this.t1)) - cn.M(28.0f), rectF.top - cn.M(6.0f), rectF.right + cn.M(6.0f), rectF.bottom + cn.M(6.0f));
                return rectF2.contains(f, f2);
            }
            return false;
        }
        return false;
    }

    public final float o() {
        return l() + m() + cn.M(24.0f);
    }

    public final void o0(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        drawable.setColorFilter(m1(-1));
        drawable.setAlpha((int) (f4 * 255.0f));
        float f5 = f3 / 2.0f;
        drawable.setBounds((int) (f - f5), (int) (f2 - f5), (int) (f + f5), (int) (f2 + f5));
        drawable.draw(canvas);
    }

    public final vi9 o1() {
        if (this.d9 == null) {
            vi9 vi9Var = new vi9(2131623990, cn.M(28.0f), cn.M(28.0f));
            this.d9 = vi9Var;
            vi9Var.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.2126f, 0.7152f, 0.0722f, 1.0f, -255.0f}));
            this.d9.G(0);
            this.d9.N(this);
            this.d9.F(true);
        }
        return this.d9;
    }

    @Override
    public final void onAttachedToWindow() {
        Sensor sensor;
        super.onAttachedToWindow();
        K0();
        int i = this.C6;
        SparseIntArray sparseIntArray = this.B6;
        if (i != 1) {
            sparseIntArray.clear();
            this.C6 = 1;
        }
        int i2 = 0;
        while (true) {
            int[] iArr = hg0.b;
            if (i2 >= iArr.length) {
                break;
            }
            ?? obj = new Object();
            int i3 = iArr[i2] | (-16777216);
            obj.b = i3;
            obj.c = hg0.c[i2] | (-16777216);
            obj.h = Z0(i3);
            if (sparseIntArray.indexOfKey(obj.b) < 0) {
                sparseIntArray.put(obj.b, u(obj));
            }
            i2++;
        }
        v28.f(this.b).b(this.o2, v28.M3);
        y0();
        SensorManager sensorManager = (SensorManager) getContext().getSystemService("sensor");
        this.R6 = sensorManager;
        if (sensorManager != null) {
            sensor = sensorManager.getDefaultSensor(9);
        } else {
            sensor = null;
        }
        if (sensor != null) {
            this.R6.registerListener(this.S6, sensor, 1);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.b).n(this.o2, v28.M3);
        removeCallbacks(this.p2);
        SensorManager sensorManager = this.R6;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.S6);
        }
        this.P6 = false;
        this.v9 = -1;
        Arrays.fill(this.B9, 0L);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int top;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = cn.m;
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
        this.y3 = Math.max(Math.max(0, i5 - top), (cn.M(20.0f) + cn.M(9.0f)) - (a.getCurrentActionBarHeight() / 2));
        int height = getRootView().getHeight();
        View view2 = this;
        int i7 = 0;
        while (true) {
            int top2 = view2.getTop() + i7;
            if (!(view2.getParent() instanceof View)) {
                this.z3 = y50.d(20.0f, cn.M(22.0f), Math.max(0, cn.n - (height - (getHeight() + top2))));
                return;
            }
            view2 = (View) view2.getParent();
            i7 = top2 - view2.getScrollY();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i > 0 && i2 > 0) {
            float M = cn.M(12.0f);
            int ceil = ((int) Math.ceil(i / M)) + 1;
            int ceil2 = ((int) Math.ceil(i2 / M)) + 1;
            Bitmap bitmap = this.E3;
            if (bitmap == null || bitmap.getWidth() != ceil || this.E3.getHeight() != ceil2) {
                this.E3 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                this.F3 = new int[ceil * ceil2];
            }
        }
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.onTouchEvent(android.view.MotionEvent):boolean");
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
        this.Q0[i2] = ((random.nextFloat() - 0.5f) * cn.M(4.0f)) + f;
        this.R0[i2] = f2;
        byte b = bArr[i2];
        if (b == 0) {
            M = cn.M(1.4f);
            nextFloat = random.nextFloat();
            f4 = 1.6f;
        } else if (b == 1) {
            e = bs1.e(0.7f, random.nextFloat(), cn.O(0.7f));
            this.W0[i2] = e;
            this.S0[i2] = (random.nextFloat() * cn.M(80.0f)) + (-cn.M(30.0f));
            this.T0[i2] = (-cn.M(50.0f)) - (random.nextFloat() * cn.M(100.0f));
            this.U0[i2] = Math.max(0.05f, Math.min((random.nextFloat() * 0.2f) + 0.3f, f3));
            this.V0[i2] = 0.0f;
            this.X0[i2] = random.nextFloat() * 90.0f;
            this.Y0[i2] = (random.nextFloat() - 0.5f) * 1080.0f;
        } else {
            M = cn.M(3.0f);
            nextFloat = random.nextFloat();
            f4 = 1.5f;
        }
        e = (nextFloat * cn.M(f4)) + M;
        this.W0[i2] = e;
        this.S0[i2] = (random.nextFloat() * cn.M(80.0f)) + (-cn.M(30.0f));
        this.T0[i2] = (-cn.M(50.0f)) - (random.nextFloat() * cn.M(100.0f));
        this.U0[i2] = Math.max(0.05f, Math.min((random.nextFloat() * 0.2f) + 0.3f, f3));
        this.V0[i2] = 0.0f;
        this.X0[i2] = random.nextFloat() * 90.0f;
        this.Y0[i2] = (random.nextFloat() - 0.5f) * 1080.0f;
    }

    public final vi9 p1() {
        if (this.e9 == null) {
            vi9 vi9Var = new vi9(2131624072, cn.M(28.0f), cn.M(28.0f));
            this.e9 = vi9Var;
            vi9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            this.e9.G(0);
            this.e9.N(this);
            this.e9.F(true);
        }
        return this.e9;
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
            f9 = k09.f(random, 3.0f, 4.0f);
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

    public final vi9 q1() {
        if (this.c9 == null) {
            vi9 vi9Var = new vi9(2131624228, cn.M(27.0f), cn.M(27.0f));
            this.c9 = vi9Var;
            vi9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            this.c9.G(0);
            this.c9.N(this);
            this.c9.F(true);
        }
        return this.c9;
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
            str = uo6.a0(null, null, 2131746045, uo6.E(j, ','));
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
        Utilities.e.b(new pt3(str, new tg9(this, str, (byte) 1)));
    }

    public void setGiftsOwner(long j) {
        if (this.A1 == j) {
            return;
        }
        this.A1 = j;
        qfb qfbVar = this.n2;
        if (qfbVar != null) {
            qfbVar.f();
        }
        qfb qfbVar2 = new qfb(this.b, j, false);
        this.n2 = qfbVar2;
        qfbVar2.g = 776;
        qfbVar2.e = true;
        qfbVar2.k(true);
        y0();
    }

    public void setImmediateOnOpen(boolean z) {
        this.e2 = z;
    }

    public void setInstantTheme(boolean z) {
        this.k2 = z;
    }

    public void setLinkExpires(long j) {
        long j2 = this.L2;
        if (j2 == j) {
            return;
        }
        if (j2 != 0 && j != 0) {
            i0();
        }
        this.L2 = j;
        this.S2 = -1L;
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
        this.U4 = f;
        float f3 = 1.0f;
        if (this.X4) {
            double d = f * 0.86d;
            if (f >= 1.0f) {
                sin = 1.0f;
            } else {
                double d2 = 4.417382225408931d * d;
                sin = (float) (1.0d - (((Math.sin(d2) * 2.0647416048350564d) + Math.cos(d2)) * Math.exp((-9.120752865260691d) * d)));
            }
            float l = Utilities.l((f - 0.85f) / 0.15f);
            f2 = pl4.z(1.0f, sin, bxb.B(l, 2.0f, 3.0f, l * l), sin);
        } else {
            float f4 = 1.0f - f;
            f2 = 1.0f - (f4 * f4);
        }
        this.Y4 = f2;
        int i2 = 0;
        if (f < 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.W4 = true;
            round = 0.0f;
        } else {
            round = Math.round((1.0f - f2) * cn.M(64.0f));
        }
        setTranslationY(round);
        if (z) {
            if (this.X4) {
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
            this.u3 = -1.0f;
        }
        if (z && this.X4) {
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
        this.X4 = z;
    }

    public void setScanHidden(boolean z) {
        if (this.p7 != z) {
            this.p7 = z;
            invalidate();
        }
    }

    public void setTemporaryLink(boolean z) {
        float f;
        if (this.G2 == z) {
            return;
        }
        this.G2 = z;
        if (!this.M2) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.J2 = f;
            this.H2 = f;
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
        int i2 = this.C6;
        SparseIntArray sparseIntArray = this.B6;
        if (i2 != 1) {
            sparseIntArray.clear();
            this.C6 = 1;
        }
        zg9 zg9Var = this.n;
        if (zg9Var != null) {
            i = zg9Var.b;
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
                str = uo6.M0(2131746054, null) + " · " + uo6.M0(2131746047, null);
                this.F2 = -1;
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                if (this.E0) {
                    max = 60000;
                } else {
                    max = Math.max(0L, this.D0 - currentTimeMillis);
                }
                int ceil = (int) Math.ceil(max / 1000.0d);
                if (ceil != this.F2 || this.E2 == null) {
                    this.F2 = ceil;
                    str = uo6.M0(2131746054, null) + " · " + uo6.a0(null, null, 2131746055, String.format(Locale.US, "%d:%02d", Integer.valueOf(ceil / 60), Integer.valueOf(ceil % 60)));
                } else {
                    return;
                }
            }
            if (!str.equals(this.E2)) {
                this.E2 = str;
                this.P0.t(str, z, true);
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        vi9 vi9Var;
        if ((drawable instanceof RippleDrawable) || drawable == this.P0 || drawable == this.c2 || (((vi9Var = this.p8) != null && drawable == vi9Var) || super.verifyDrawable(drawable))) {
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
        return (((1.0f - ((float) Math.pow(1.0f - Utilities.l(((float) Math.hypot(f - this.x, f2 - this.y)) / (((float) Math.hypot(max, Math.max(f4, i2 - f4))) + cn.M(60.0f))), 0.4166666567325592d))) * 600.0f) / 1000.0f) - 0.03f;
    }

    public final void y(Canvas canvas, Bitmap bitmap) {
        float f = this.k3;
        float f2 = (-f) / 2.0f;
        float width = (bitmap.getWidth() - 0.5f) * f;
        float height = (bitmap.getHeight() - 0.5f) * f;
        RectF rectF = this.j3;
        rectF.set(f2, f2, width, height);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, this.g3);
    }

    public final void y0() {
        long j;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        int i;
        qfb qfbVar = this.n2;
        if (qfbVar == null) {
            return;
        }
        yg9 yg9Var = this.J;
        byte b = yg9Var.a;
        ArrayList arrayList = this.z1;
        if (b == 2 && (i = yg9Var.q) >= 0 && i < arrayList.size()) {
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
        ArrayList arrayList2 = qfbVar.l;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
            TL_stars.StarGift starGift = savedStarGift.gift;
            if ((starGift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift.refunded) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) starGift;
                if (!tL_starGiftUnique2.burned) {
                    arrayList.add(tL_starGiftUnique2);
                    hashMap.put(Long.valueOf(savedStarGift.gift.id), Long.valueOf(savedStarGift.saved_id));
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
            this.P7 = i2;
        }
        boolean z = qfbVar.j;
        this.B1 = z;
        if (!z && !qfbVar.i) {
            qfbVar.a();
        }
        if (!arrayList.isEmpty() && !this.q2) {
            this.q2 = true;
            ug9 ug9Var = this.p2;
            removeCallbacks(ug9Var);
            postDelayed(ug9Var, 900L);
        }
        invalidate();
    }

    public final void z(android.graphics.Canvas r45, int r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.z(android.graphics.Canvas, int, int):void");
    }

    public final float z0() {
        float f;
        int f0;
        int M;
        int M2;
        float f2;
        float width = (getWidth() - (cn.M(10.0f) << 1)) - cn.M(8.0f);
        int i = this.l1;
        if (i == 0) {
            f = width / 6.0f;
            f0 = (hg0.b.length + 5) / 6;
            M = cn.M(4.0f) - cn.M(32.0f);
            M2 = cn.M(4.0f);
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
                M = cn.M(4.0f) - cn.M(32.0f);
                M2 = cn.M(4.0f);
            }
            f0 = 0;
            return Math.max(0.0f, (((f0 * f) + f2) + cn.M(32.0f)) - b1());
        }
        f2 = M2 + M;
        return Math.max(0.0f, (((f0 * f) + f2) + cn.M(32.0f)) - b1());
    }
}
