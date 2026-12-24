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
public final class hb9 extends View {
    public static int[] D9;
    public static int[] E9;
    public static int[] F9;
    public static String J9;
    public static s99 K9;
    public static volatile byte[] N9;
    public static int O9;
    public static int P9;
    public static int Q9;
    public long A0;
    public final Paint A1;
    public final TextPaint A2;
    public boolean A3;
    public final Paint A4;
    public final float[] A5;
    public boolean A6;
    public final RectF A7;
    public long A8;
    public final float[] A9;
    public boolean B0;
    public final Paint B1;
    public String B2;
    public Bitmap B3;
    public final float B4;
    public final boolean[] B5;
    public boolean B6;
    public final LinearGradient B7;
    public long B8;
    public final Rect[] B9;
    public float C0;
    public final Paint C1;
    public int C2;
    public int[] C3;
    public final Paint C4;
    public int C5;
    public int C6;
    public final Paint C7;
    public float C8;
    public float D0;
    public final TextPaint D1;
    public boolean D2;
    public final Paint D3;
    public final Paint D4;
    public final LinearGradient D5;
    public final SweepGradient[] D6;
    public final Matrix D7;
    public float D8;
    public final long E;
    public float E0;
    public final TextPaint E1;
    public float E2;
    public final RectF E3;
    public final RectF E4;
    public final Paint E5;
    public float E6;
    public final RectF[] E7;
    public float E8;
    public final Matrix F;
    public long F0;
    private final Path F1;
    public float F2;
    public boolean F3;
    public final float[] F4;
    private final Path F5;
    public float F6;
    public float F7;
    public float F8;
    public eb9 G;
    public boolean G0;
    private final Path G1;
    public float G2;
    public float G3;
    public final float[] G4;
    public final TextPaint G5;
    public float G6;
    public float G7;
    public float G8;
    public eb9 H;
    public float H0;
    public final RectF H1;
    public long H2;
    public float H3;
    public final float[] H4;
    public Drawable H5;
    public float H6;
    public boolean H7;
    public float H8;
    public long I;
    public final TextPaint I0;
    public Object I1;
    public long I2;
    public float I3;
    public final float[] I4;
    public StaticLayout I5;
    public float I6;
    public int I7;
    public float I8;
    public final ArrayList J;
    public String J0;
    public Object J1;
    public boolean J2;
    public float J3;
    public final float[] J4;
    public int J5;
    public float J6;
    public final RectF J7;
    private final Path J8;
    public final HashMap K;
    public String K0;
    public int K1;
    public long K2;
    public float K3;
    public final long[] K4;
    public final RectF K5;
    public float K6;
    public final HashMap K7;
    public final RectF K8;
    public float L;
    public boolean L0;
    public final Drawable L1;
    public float L2;
    public float L3;
    public int L4;
    public final RectF L5;
    public float L6;
    public final HashMap L7;
    public final RectF L8;
    public float M;
    public final io M0;
    public final Drawable M1;
    public float M2;
    public float M3;
    public float M4;
    private final Path M5;
    public boolean M6;
    public int M7;
    public final RectF M8;
    public float N;
    public final float[] N0;
    public final Drawable N1;
    public float N2;
    public final db9 N3;
    public float N4;
    public final float[] N5;
    public long N6;
    public int N7;
    public long N8;
    public float O;
    public final float[] O0;
    public final Drawable O1;
    public long O2;
    public float O3;
    public final Paint O4;
    public float O5;
    public SensorManager O6;
    public float O7;
    public boolean O8;
    public float P;
    public final float[] P0;
    public final Drawable P1;
    public long P2;
    public float P3;
    public final Paint P4;
    public final Matrix P5;
    public final cb9 P6;
    public float P7;
    public Bitmap P8;
    public float Q;
    public final float[] Q0;
    public final Drawable Q1;
    public String Q2;
    public float Q3;
    public final RectF Q4;
    public final Matrix Q5;
    public float Q6;
    public int Q7;
    public Bitmap Q8;
    public float R;
    public final float[] R0;
    public final Drawable R1;
    public float R2;
    public float R3;
    public float R4;
    public final LinearGradient R5;
    public float R6;
    public int R7;
    public final Paint R8;
    public boolean S;
    public final float[] S0;
    public final Drawable S1;
    public long S2;
    private final Path S3;
    public float S4;
    public final LongSparseArray S5;
    public float S6;
    public long S7;
    public final Paint S8;
    public boolean T;
    public final float[] T0;
    public final Drawable T1;
    public Bitmap T2;
    public Bitmap T3;
    public boolean T4;
    private final Path T5;
    public float T6;
    public long T7;
    public final RectF T8;
    public boolean U;
    public final float[] U0;
    public final Drawable U1;
    public final Paint U2;
    public Bitmap U3;
    public boolean U4;
    public boolean U5;
    public long U6;
    public long U7;
    public int U8;
    public boolean V;
    public final float[] V0;
    public final ib9 V1;
    public boolean V2;
    public float V3;
    public float V4;
    public final RectF V5;
    public long V6;
    public final float V7;
    public String V8;
    public long W;
    public final float[] W0;
    public final Paint W1;
    public int W2;
    public float W3;
    public boolean W4;
    public final RectF W5;
    public boolean W6;
    public int W7;
    public boolean W8;
    public final float[] X0;
    public final String X1;
    public boolean X2;
    public float X3;
    public Bitmap X4;
    public final RectF X5;
    public final Matrix X6;
    public long X7;
    public int X8;
    public final float[] Y0;
    public final pe0 Y1;
    public long Y2;
    public final Paint Y3;
    public int[] Y4;
    public final LinearGradient Y5;
    private final Path Y6;
    public long Y7;
    public long Y8;
    public final float[] Z0;
    public final cd9 Z1;
    public float Z2;
    public final int[] Z3;
    public int Z4;
    public final LinearGradient Z5;
    public final RectF Z6;
    public float Z7;
    public cd9 Z8;
    public boolean a;
    public long a0;
    public final float[] a1;
    public final Paint a2;
    public Bitmap a3;
    public final int[] a4;
    public final Paint a5;
    public final Matrix a6;
    private final Path a7;
    public final RectF a8;
    public cd9 a9;
    public final int b;
    public float b0;
    public final byte[] b1;
    public boolean b2;
    public Bitmap b3;
    public final float[] b4;
    public final Rect b5;
    public final Paint b6;
    private final Path b7;
    public final TextPaint b8;
    public cd9 b9;
    public final en4 c;
    public float c0;
    public final boolean[] c1;
    public int c2;
    public BitmapShader c3;
    public final float[] c4;
    public final RectF c5;
    public float c6;
    public int c7;
    public final TextPaint c8;
    public Object c9;
    public String d;
    public float d0;
    public int d1;
    public int d2;
    public final Paint d3;
    public final float[] d4;
    public final int[] d5;
    public long d6;
    public final RectF d7;
    public final TextPaint d8;
    public float d9;
    public String e;
    public float e0;
    public boolean e1;
    public final HashMap e2;
    public final Paint e3;
    public final float[] e4;
    public final float[] e5;
    public long e6;
    public final Matrix e7;
    public TextPaint e8;
    public String e9;
    public String f;
    public float f0;
    public final Random f1;
    public Runnable f2;
    public final Matrix f3;
    public int f4;
    public final float[] f5;
    public boolean f6;
    public final SparseArray f7;
    public final TextPaint f8;
    public long f9;
    public float g0;
    public float g1;
    public boolean g2;
    public final RectF g3;
    public float[] g4;
    public final float[] g5;
    public boolean g6;
    public final Drawable[] g7;
    public StaticLayout g8;
    public float g9;
    public boolean h;
    public float h0;
    public float h1;
    public boolean h2;
    public float h3;
    public float[] h4;
    public final float[] h5;
    public int h6;
    public final RectF h7;
    public int h8;
    public boolean h9;
    public float i0;
    public int i1;
    public Bitmap i2;
    public boolean i3;
    public float[] i4;
    public final float[] i5;
    public int i6;
    public final RectF i7;
    public boolean i8;
    public float i9;
    public float j0;
    public float j1;
    public final int[] j2;
    public boolean j3;
    public int j4;
    public final boolean[] j5;
    public int j6;
    public final RectF j7;
    public final String j8;
    public float j9;
    public float k0;
    public float k1;
    public r8b k2;
    public byte k3;
    public int k4;
    public int k5;
    public float k6;
    public final RectF k7;
    public final String k8;
    public float k9;
    public VelocityTracker l0;
    public float l1;
    public final ay2 l2;
    public final float[] l3;
    public PorterDuffColorFilter l4;
    public float l5;
    public float l6;
    public final RectF l7;
    public qm l8;
    public final OverScroller l9;
    public float m0;
    public float m1;
    public final ab9 m2;
    public final float[] m3;
    public int m4;
    public float m5;
    public float m6;
    public boolean m7;
    public cd9 m8;
    public final ViewConfiguration m9;
    public fb9 n;
    public float n0;
    public String n1;
    public boolean n2;
    public final int[] n3;
    public float n4;
    public StaticLayout n5;
    public float n6;
    public boolean n7;
    public long n8;
    public VelocityTracker n9;
    public float o0;
    public int o1;
    public long o2;
    public final int[] o3;
    public float o4;
    public boolean o5;
    public final float[] o6;
    public float o7;
    public boolean o8;
    public boolean o9;
    public float p0;
    public String p1;
    public long p2;
    public final float[] p3;
    public float p4;
    public final float[] p5;
    public final Paint p6;
    public float p7;
    public TLRPC.TL_inputStickerSetShortName p8;
    public boolean p9;
    public float q0;
    public String q1;
    public long q2;
    public final float[] q3;
    public float q4;
    public final float[] q5;
    public float q6;
    public long q7;
    public TLRPC.Document q8;
    public final ab9 q9;
    public fb9 r;
    public int r0;
    public final RectF r1;
    public float r2;
    public float r3;
    public float r4;
    public final float[] r5;
    public boolean r6;
    public boolean r7;
    public long r8;
    public final RippleDrawable[] r9;
    public float s;
    public long s0;
    public boolean s1;
    public long s2;
    public final double[] s3;
    public float s4;
    public final float[] s5;
    public float s6;
    public float s7;
    public LinearGradient[] s8;
    public int s9;
    public final t99 t0;
    public float t1;
    public final RectF t2;
    public final double[] t3;
    public final long[] t4;
    public final float[] t5;
    public boolean t6;
    public float t7;
    public int[] t8;
    public final Paint t9;
    public s99 u0;
    public float u1;
    public boolean u2;
    public final double[] u3;
    public final float[] u4;
    public final float[] u5;
    public Object u6;
    public long u7;
    public final mx9 u8;
    private final Path u9;
    public s99 v0;
    public long v1;
    public float v2;
    public int v3;
    public final float[] v4;
    public final float[] v5;
    public float v6;
    public final RectF v7;
    public int v8;
    public final float[] v9;
    public long w;
    public boolean w0;
    public final ArrayList w1;
    public String w2;
    public int w3;
    public final float[] w4;
    public final float[] w5;
    public int w6;
    public long w7;
    public int w8;
    public final float[] w9;
    public float x;
    public boolean x0;
    public long x1;
    public String x2;
    public float x3;
    public final float[] x4;
    public final float[] x5;
    public int x6;
    public float x7;
    public float x8;
    public final long[] x9;
    public float y;
    public boolean y0;
    public boolean y1;
    public String y2;
    public float y3;
    public final long[] y4;
    public final float[] y5;
    public final SparseIntArray y6;
    public float y7;
    public float y8;
    public final long[] y9;
    public boolean z0;
    public final HashMap z1;
    public String z2;
    public float z3;
    public final boolean[] z4;
    public final float[] z5;
    public int z6;
    public float z7;
    public final RectF[] z8;
    public final float[] z9;
    public static final String[] C9 = {"❤️", "🔥", "🎉", "😎", "🚀", "💎", "💙", "✨", "⭐", "🍀", "🐸", "🦄", "🌈", "🍕", "👻", "🍒", "🌸", "⚡", "🏆", "🎁", "👀", "😍", "🥳", "🤩", "🐱", "🐶", "🦋", "🌙", "☀️", "🍓", "🍩", "🎈", "🎮", "🎧", "💜", "🌊"};
    public static int G9 = we0.b("Black");
    public static int H9 = we0.b("Neon Blue");
    public static final int I9 = bm.M(70.0f);
    public static final float L9 = 0.309017f;
    public static final float M9 = 0.95105654f;
    public static final a73 R9 = new a73(0.16d, 1.0d, 0.3d, 1.0d);

    public hb9(Context context, int i, String str, String str2, boolean z, en4 en4Var) {
        super(context);
        s99 c;
        this.a = true;
        this.s = 1.0f;
        this.E = AnimationUtils.currentAnimationTimeMillis();
        this.F = new Matrix();
        this.G = new eb9();
        this.J = new ArrayList();
        this.K = new HashMap();
        Paint paint = new Paint(3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        paint.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N = -1.0f;
        this.t0 = new t99();
        this.x0 = true;
        this.y0 = true;
        this.E0 = 0.0f;
        this.H0 = 1.0f;
        this.I0 = new TextPaint(1);
        this.J0 = "";
        this.K0 = "";
        this.N0 = new float[320];
        this.O0 = new float[320];
        this.P0 = new float[320];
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
        this.b1 = new byte[320];
        this.c1 = new boolean[320];
        this.f1 = new Random();
        this.i1 = 0;
        this.r1 = new RectF();
        this.w1 = new ArrayList();
        this.z1 = new HashMap();
        this.A1 = new Paint(1);
        this.B1 = new Paint(1);
        this.C1 = new Paint(1);
        this.D1 = new TextPaint(1);
        this.E1 = new TextPaint(1);
        this.F1 = new Path();
        this.G1 = new Path();
        this.H1 = new RectF();
        this.K1 = -1;
        this.W1 = new Paint(1);
        this.X1 = wi6.M0(2131746062, null);
        this.a2 = new Paint(1);
        this.c2 = 1;
        this.e2 = new HashMap();
        this.j2 = new int[3];
        this.l2 = new ay2(this, (byte) 3);
        this.m2 = new Runnable(this) {
            public final hb9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                TLRPC.Document document;
                int lastIndexOf;
                int M;
                byte b = r2;
                hb9 hb9Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = hb9Var.w1;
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
                                    hb9Var.g0(tL_starGiftUnique.id, document);
                                }
                            }
                            hb9Var.l1(tL_starGiftUnique);
                        }
                        return;
                    default:
                        ArrayList arrayList3 = hb9Var.J;
                        if (hb9Var.g1 >= 0.5f && hb9Var.i1 == 1 && !hb9Var.p9) {
                            float f = hb9Var.i9;
                            float f2 = hb9Var.j9;
                            float width = (hb9Var.getWidth() - bm.M(28.0f)) / 6.0f;
                            RectF rectF = hb9Var.v7;
                            float M2 = (hb9Var.k1 + f2) - (rectF.top + bm.M(16.0f));
                            int i4 = -1;
                            if (M2 >= 0.0f && f >= bm.M(14.0f) && f2 >= rectF.top + bm.M(8.0f) && (M = (((int) (M2 / width)) * 6) + ((int) ((f - bm.M(14.0f)) / width))) >= 0 && M < 36) {
                                i4 = M;
                            }
                            if (i4 >= 0) {
                                String[] strArr = hb9.C9;
                                if (arrayList3.contains(strArr[i4]) && (lastIndexOf = arrayList3.lastIndexOf(strArr[i4])) >= 0) {
                                    arrayList3.remove(lastIndexOf);
                                    hb9Var.c();
                                    hb9Var.i0();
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
        this.r2 = 1.0f;
        this.t2 = new RectF();
        TextPaint textPaint = new TextPaint(1);
        this.A2 = textPaint;
        textPaint.setTypeface(bm.o());
        this.C2 = -1;
        this.G2 = -1.0f;
        this.N2 = -1.0f;
        this.P2 = -1L;
        this.Q2 = "";
        this.R2 = -1.0f;
        this.U2 = new Paint(3);
        this.Z2 = 1.0f;
        this.d3 = new Paint(2);
        this.e3 = new Paint(3);
        this.f3 = new Matrix();
        this.g3 = new RectF();
        this.l3 = new float[14];
        this.m3 = new float[14];
        this.n3 = new int[7];
        this.o3 = new int[7];
        this.p3 = new float[15];
        this.q3 = new float[15];
        this.r3 = -1.0f;
        this.s3 = new double[3];
        this.t3 = new double[3];
        this.u3 = new double[3];
        this.v3 = bm.m;
        this.w3 = bm.n;
        this.D3 = new Paint(2);
        this.E3 = new RectF();
        this.I3 = 5.0f;
        this.J3 = -0.7071f;
        this.K3 = 0.7071f;
        this.N3 = new db9();
        this.P3 = 1.0f;
        this.Q3 = -1.0f;
        this.S3 = new Path();
        this.V3 = -1.0f;
        this.W3 = -1.0f;
        this.X3 = -1.0f;
        Paint paint2 = new Paint(2);
        this.Y3 = paint2;
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode2));
        this.Z3 = new int[1024];
        this.a4 = new int[1024];
        this.b4 = new float[1024];
        this.c4 = new float[1024];
        this.d4 = new float[1024];
        this.e4 = new float[1024];
        this.k4 = -1;
        this.m4 = -1;
        this.t4 = new long[2048];
        this.u4 = new float[2048];
        this.v4 = new float[2048];
        this.w4 = new float[2048];
        this.x4 = new float[2048];
        this.y4 = new long[2048];
        this.z4 = new boolean[2048];
        Paint paint3 = new Paint(2);
        this.A4 = paint3;
        paint3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.B4 = (float) Math.random();
        this.C4 = new Paint(2);
        this.D4 = new Paint(2);
        this.E4 = new RectF();
        this.F4 = new float[96];
        this.G4 = new float[96];
        this.H4 = new float[96];
        this.I4 = new float[96];
        this.J4 = new float[96];
        this.K4 = new long[96];
        this.O4 = new Paint(2);
        Paint paint4 = new Paint(2);
        this.P4 = paint4;
        paint4.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.Q4 = new RectF();
        this.R4 = 1.0f;
        this.S4 = 1.0f;
        this.U4 = true;
        this.V4 = 1.0f;
        this.a5 = new Paint(2);
        this.b5 = new Rect();
        this.c5 = new RectF();
        this.d5 = new int[4];
        this.e5 = new float[4];
        this.f5 = new float[4];
        this.g5 = new float[240];
        this.h5 = new float[240];
        this.i5 = new float[240];
        this.j5 = new boolean[240];
        this.p5 = new float[240];
        this.q5 = new float[240];
        this.r5 = new float[240];
        this.s5 = new float[240];
        this.t5 = new float[240];
        this.u5 = new float[240];
        this.v5 = new float[240];
        this.w5 = new float[240];
        this.x5 = new float[240];
        this.y5 = new float[240];
        this.z5 = new float[240];
        this.A5 = new float[240];
        this.B5 = new boolean[240];
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -16777216, 0, tileMode);
        this.D5 = linearGradient;
        Paint paint5 = new Paint(1);
        this.E5 = paint5;
        paint5.setShader(linearGradient);
        paint5.setXfermode(new PorterDuffXfermode(mode2));
        this.F5 = new Path();
        this.G5 = new TextPaint(65);
        this.K5 = new RectF();
        this.L5 = new RectF();
        this.M5 = new Path();
        this.N5 = new float[7];
        this.P5 = new Matrix();
        this.Q5 = new Matrix();
        this.R5 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, -1, 16777215}, new float[]{0.0f, 0.88f, 1.0f}, tileMode);
        this.S5 = new LongSparseArray();
        this.T5 = new Path();
        this.V5 = new RectF();
        this.W5 = new RectF();
        this.X5 = new RectF();
        this.Y5 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, 16777215, -1, tileMode);
        this.Z5 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -1, 16777215, tileMode);
        this.a6 = new Matrix();
        this.b6 = new Paint();
        this.m6 = 0.85f;
        this.o6 = new float[320];
        Paint paint6 = new Paint();
        this.p6 = paint6;
        PorterDuff.Mode mode3 = PorterDuff.Mode.DST_IN;
        paint6.setXfermode(new PorterDuffXfermode(mode3));
        this.q6 = 1.0f;
        this.r6 = true;
        this.v6 = -1.0f;
        this.w6 = -1;
        this.y6 = new SparseIntArray();
        this.z6 = -1;
        this.C6 = -1;
        this.D6 = new SweepGradient[4];
        this.P6 = new cb9(this);
        this.X6 = new Matrix();
        this.Y6 = new Path();
        this.Z6 = new RectF();
        this.a7 = new Path();
        this.b7 = new Path();
        this.c7 = -1;
        this.d7 = new RectF();
        this.e7 = new Matrix();
        this.f7 = new SparseArray();
        this.h7 = new RectF();
        this.i7 = new RectF();
        this.j7 = new RectF();
        this.k7 = new RectF();
        this.l7 = new RectF();
        this.o7 = 1.0f;
        this.p7 = 1.0f;
        this.s7 = 1.0f;
        this.t7 = 1.0f;
        this.v7 = new RectF();
        this.A7 = new RectF();
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{0, 805306368, -1627389952, -285212672, -16777216}, new float[]{0.0f, 0.25f, 0.5f, 0.75f, 1.0f}, tileMode);
        this.B7 = linearGradient2;
        Paint paint7 = new Paint();
        this.C7 = paint7;
        paint7.setXfermode(new PorterDuffXfermode(mode3));
        paint7.setShader(linearGradient2);
        this.D7 = new Matrix();
        this.E7 = new RectF[]{new RectF(), new RectF(), new RectF(), new RectF(), new RectF(), new RectF()};
        this.F7 = -1.0f;
        this.G7 = -1.0f;
        this.J7 = new RectF();
        this.K7 = new HashMap();
        this.L7 = new HashMap();
        this.M7 = -1;
        this.N7 = G9;
        this.Q7 = -1;
        this.R7 = -1;
        this.V7 = bm.M(20.17f);
        this.W7 = -1;
        this.Y7 = -1L;
        this.Z7 = 1.0f;
        this.a8 = new RectF();
        this.b8 = new TextPaint(1);
        this.c8 = new TextPaint(1);
        this.d8 = new TextPaint(1);
        TextPaint textPaint2 = new TextPaint(129);
        this.f8 = textPaint2;
        textPaint2.setXfermode(new PorterDuffXfermode(mode2));
        this.j8 = wi6.M0(2131746084, null);
        this.k8 = wi6.M0(2131746094, null);
        int[] iArr = we0.b;
        this.s8 = new LinearGradient[iArr.length];
        this.t8 = new int[iArr.length];
        this.u8 = new mx9();
        this.v8 = -100;
        this.w8 = -100;
        this.z8 = new RectF[]{new RectF(), new RectF(), new RectF()};
        this.J8 = new Path();
        this.K8 = new RectF();
        this.L8 = new RectF();
        this.M8 = new RectF();
        this.R8 = new Paint(3);
        this.S8 = new Paint(1);
        this.T8 = new RectF();
        this.d9 = -1.0f;
        this.l9 = new OverScroller(getContext());
        this.m9 = ViewConfiguration.get(getContext());
        this.q9 = new Runnable(this) {
            public final hb9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                TLRPC.Document document;
                int lastIndexOf;
                int M;
                byte b = r2;
                hb9 hb9Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = hb9Var.w1;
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
                                    hb9Var.g0(tL_starGiftUnique.id, document);
                                }
                            }
                            hb9Var.l1(tL_starGiftUnique);
                        }
                        return;
                    default:
                        ArrayList arrayList3 = hb9Var.J;
                        if (hb9Var.g1 >= 0.5f && hb9Var.i1 == 1 && !hb9Var.p9) {
                            float f = hb9Var.i9;
                            float f2 = hb9Var.j9;
                            float width = (hb9Var.getWidth() - bm.M(28.0f)) / 6.0f;
                            RectF rectF = hb9Var.v7;
                            float M2 = (hb9Var.k1 + f2) - (rectF.top + bm.M(16.0f));
                            int i4 = -1;
                            if (M2 >= 0.0f && f >= bm.M(14.0f) && f2 >= rectF.top + bm.M(8.0f) && (M = (((int) (M2 / width)) * 6) + ((int) ((f - bm.M(14.0f)) / width))) >= 0 && M < 36) {
                                i4 = M;
                            }
                            if (i4 >= 0) {
                                String[] strArr = hb9.C9;
                                if (arrayList3.contains(strArr[i4]) && (lastIndexOf = arrayList3.lastIndexOf(strArr[i4])) >= 0) {
                                    arrayList3.remove(lastIndexOf);
                                    hb9Var.c();
                                    hb9Var.i0();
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
        this.r9 = new RippleDrawable[12];
        ColorStateList.valueOf(738197503);
        ColorStateList.valueOf(335544320);
        this.s9 = -1;
        this.t9 = new Paint(1);
        this.u9 = new Path();
        this.v9 = new float[12];
        this.w9 = new float[12];
        this.x9 = new long[12];
        this.y9 = new long[12];
        this.z9 = new float[12];
        this.A9 = new float[12];
        this.B9 = new Rect[12];
        for (int i2 = 0; i2 < 12; i2++) {
            this.B9[i2] = new Rect();
        }
        this.b = i;
        this.d = str;
        this.f = str2;
        this.h = z;
        this.c = en4Var;
        this.N1 = w(2131232377);
        this.O1 = w(2131232128);
        this.P1 = w(2131232333);
        this.W1.setTypeface(bm.o());
        Drawable w = w(2131232111);
        this.Q1 = w;
        Drawable w2 = w(2131231521);
        this.R1 = w2;
        Drawable w3 = w(2131231839);
        this.S1 = w3;
        this.Y1 = new pe0(true);
        this.T1 = w(2131232356);
        this.U1 = w(2131232341);
        this.V1 = new ib9();
        this.L1 = w(2131232117);
        this.M1 = w(2131231869);
        this.g7 = new Drawable[]{w, w2, w3};
        cd9 cd9Var = new cd9(2131624140, bm.M(60.0f), bm.M(60.0f), false, null);
        this.Z1 = cd9Var;
        cd9Var.N(this);
        cd9Var.G(1);
        cd9Var.setCallback(this);
        cd9Var.start();
        Paint paint8 = this.a2;
        Paint.Style style = Paint.Style.STROKE;
        paint8.setStyle(style);
        this.a2.setStrokeCap(Paint.Cap.ROUND);
        this.a2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.D1.setTextSize(bm.M(11.0f));
        this.E1.setTypeface(bm.o());
        this.B1.setStyle(style);
        io ioVar = new io(false, true, true);
        this.M0 = ioVar;
        ioVar.w(bm.M(11.0f));
        ioVar.n(0.35f, 280L, a73.h);
        ioVar.setCallback(this);
        ioVar.b = 3;
        fb9 t = t(G9);
        this.n = t;
        this.c7 = W0(t.c);
        if (str != null) {
            String str3 = this.d;
            if (str3.equals(J9) && (c = K9) != null) {
                this.u0 = c;
            } else {
                c = t99.c(str3, bm.M(240.0f), o74.M, 0.75f, null);
                this.u0 = c;
                K9 = c;
                J9 = str3;
            }
            this.t0.a(c);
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
        return o40.y(f2, f3, f3, ((f2 + 1.0f) * f3 * f3 * f3) + 1.0f);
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
        fp2.k(i, dArr);
        return fp2.p(fp2.b(Math.min(96.0d, dArr[0] + 24.0d), dArr[1] * 0.75d, dArr[2] * 0.75d), 26);
    }

    public static int a(float f, int i) {
        return fp2.p(i, (int) (Utilities.l(f) * Color.alpha(i)));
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
                return xr1.w(f, 0.18f, 1.0f, 0.0f);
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
        return m0c.B(l, 2.0f, 3.0f, l * l);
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
        return o40.y(f2, 1.70158f, f2, (2.70158f * f2 * f2 * f2) + 1.0f);
    }

    public static float h1(int i) {
        float f = i / 255.0f;
        if (f <= 0.04045f) {
            return f / 12.92f;
        }
        return (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static boolean i() {
        if (fz.q() && nf6.e(256)) {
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
            return bm.V1(f + 1.0f, 1.0f - f2, m0c.B(f3, 2.0f, 3.0f, f3 * f3));
        }
        float f4 = (currentAnimationTimeMillis - 0.6f) / 0.4f;
        return bm.V1(1.0f - f2, 1.0f, m0c.B(f4, 2.0f, 3.0f, f4 * f4));
    }

    public static void k() {
        if (D9 == null) {
            int length = we0.b.length;
            D9 = new int[length];
            E9 = new int[length];
            F9 = new int[length];
            for (int i = 0; i < length; i++) {
                D9[i] = x(we0.b[i], false);
                E9[i] = x(we0.c[i], true);
                F9[i] = v(D9[i], E9[i]);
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
        if (fp2.g(i3, i4) < 1.15d) {
            double[] dArr = new double[3];
            fp2.k(i3, dArr);
            for (int i5 = 0; i5 < 40 && fp2.g(i3, i4) < 1.15d; i5++) {
                double max = Math.max(0.0d, dArr[0] - 2.0d);
                dArr[0] = max;
                i3 = fp2.b(max, dArr[1], dArr[2]);
            }
        }
        return fp2.p(i3, 95);
    }

    public static boolean m0(float f, float f2, RectF rectF) {
        float M = bm.M(8.0f);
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

    public static Bitmap r0(eb9 eb9Var, Bitmap bitmap, boolean z) {
        if (z) {
            Bitmap bitmap2 = eb9Var.m;
            if (bitmap2 != null && eb9Var.n == bitmap && eb9Var.p == eb9Var.j) {
                return bitmap2;
            }
            Bitmap q0 = q0(bitmap, bitmap2, eb9Var.j);
            eb9Var.m = q0;
            eb9Var.n = bitmap;
            eb9Var.p = eb9Var.j;
            return q0;
        }
        Bitmap bitmap3 = eb9Var.k;
        if (bitmap3 != null && eb9Var.l == bitmap && eb9Var.o == eb9Var.j) {
            return bitmap3;
        }
        Bitmap q02 = q0(bitmap, bitmap3, eb9Var.j);
        eb9Var.k = q02;
        eb9Var.l = bitmap;
        eb9Var.o = eb9Var.j;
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
        float O = (f - f3) / bm.O(1.7f);
        float O2 = f2 / bm.O(3.2f);
        float v1 = v1(O * 2.6f, O2 * 1.7f, 91) * 0.32f;
        return bm.O(3.6f) * ((v1 + (v1(O, O2, 17) * 0.68f)) - 0.5f);
    }

    private void setPattern(eb9 eb9Var) {
        boolean z;
        if (this.h2) {
            eb9 eb9Var2 = this.H;
            if (eb9Var2 != null && eb9Var2 != this.G) {
                P0(eb9Var2);
            }
            eb9 eb9Var3 = this.G;
            if (eb9Var3 != eb9Var) {
                P0(eb9Var3);
            }
            this.H = null;
            this.G = eb9Var;
            if (eb9Var.a == 2) {
                Z(eb9Var);
                if (eb9Var.e == null) {
                    eb9Var.f = this.i2;
                }
            }
            this.I = AnimationUtils.currentAnimationTimeMillis() - 10000;
            invalidate();
            return;
        }
        if (this.s < 1.0f && this.r != null) {
            z = true;
        } else {
            z = false;
        }
        eb9Var.h = z;
        if (eb9Var.a == 2) {
            Z(eb9Var);
            if (eb9Var.e == null) {
                eb9Var.f = this.i2;
            }
        }
        eb9 eb9Var4 = this.H;
        if (eb9Var4 != null && eb9Var4 != this.G) {
            P0(eb9Var4);
        }
        this.H = this.G;
        this.G = eb9Var;
        this.I = AnimationUtils.currentAnimationTimeMillis();
        invalidate();
    }

    private void setSceneFromCard(fb9 fb9Var) {
        Y0(fb9Var, getWidth() / 2.0f, (l() / 2.0f) + m());
        if (this.h2) {
            return;
        }
        this.r2 = j(this.p2, 0.03f, 0.005f);
        this.p2 = AnimationUtils.currentAnimationTimeMillis();
    }

    public static fb9 t(int i) {
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.f = i;
        if (i == H9) {
            obj.b = -12602881;
            obj.c = -15308082;
            obj.d = we0.d[i];
        } else {
            obj.b = x(we0.b[i], false);
            obj.c = x(we0.c[i], true);
            obj.d = we0.d[i];
        }
        if (i == H9) {
            obj.e = -16747023;
        } else {
            k();
            obj.e = F9[i];
        }
        obj.h = Z0(obj.b);
        obj.g = t99.k(0.5f, obj.b, obj.c);
        return obj;
    }

    public static int u(fb9 fb9Var) {
        int i;
        double d;
        int i2;
        if (fb9Var != null) {
            i = fp2.f(0.5f, fb9Var.b, fb9Var.c);
            d = fp2.h(fb9Var.b);
        } else {
            i = -16777216;
            d = 0.3d;
        }
        float[] fArr = svd.b;
        float max = (fArr[10] / 100.0f) * ((float) Math.max(0.0d, Math.min(1.0d, (0.85d - d) / 0.45d)));
        float f = (fArr[11] / 100.0f) + 1.0f;
        float f2 = ((0.5f - (f * 0.5f)) + max) * 255.0f;
        int l = fp2.l(g((fArr[3] + fArr[9]) / 100.0f, 16777215), Color.rgb(Math.max(0, Math.min(255, Math.round((Color.red(i) * f) + f2))), Math.max(0, Math.min(255, Math.round((Color.green(i) * f) + f2))), Math.max(0, Math.min(255, Math.round((f * Color.blue(i)) + f2)))));
        if (fb9Var != null) {
            i2 = fb9Var.h;
        } else {
            i2 = 1073741824;
        }
        return fp2.l(i2, l);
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
        float B = m0c.B(f2, 2.0f, 3.0f, f2 * f2);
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
        float B = m0c.B(f3, 2.0f, 3.0f, f3 * f3);
        float B2 = m0c.B(f4, 2.0f, 3.0f, f4 * f4);
        float k0 = k0(floor, floor2, i);
        int i2 = floor + 1;
        float k02 = k0(i2, floor2, i);
        int i3 = floor2 + 1;
        float k03 = k0(floor, i3, i);
        float k04 = k0(i2, i3, i);
        float z = ho4.z(k02, k0, B, k0);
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
        fp2.k(i, dArr);
        if (!z) {
            return i;
        }
        double max = Math.max(0.0d, dArr[0] - 3.0d);
        dArr[0] = max;
        double d = dArr[1] * 1.03d;
        dArr[1] = d;
        double d2 = dArr[2] * 1.03d;
        dArr[2] = d2;
        return fp2.b(max, d, d2);
    }

    public static PorterDuffColorFilter x0(eb9 eb9Var) {
        float[] fArr = svd.b;
        int i = ((int) (fArr[14] * 10.0f)) ^ eb9Var.s;
        PorterDuffColorFilter porterDuffColorFilter = eb9Var.u;
        if (porterDuffColorFilter != null && eb9Var.t == i) {
            return porterDuffColorFilter;
        }
        eb9Var.t = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(fp2.f(fArr[14] / 100.0f, eb9Var.s, -1), PorterDuff.Mode.SRC_IN);
        eb9Var.u = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public static float x1(float f) {
        return 1.0f - ((float) Math.pow(1.0f - f, 2.4000000953674316d));
    }

    public final void A(android.graphics.Canvas r49, int r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.A(android.graphics.Canvas, int):void");
    }

    public final PorterDuffColorFilter A0(eb9 eb9Var) {
        float[] fArr = svd.b;
        int i = ((int) (fArr[30] * 10.0f)) ^ (eb9Var.s * 31);
        PorterDuffColorFilter porterDuffColorFilter = this.l4;
        if (porterDuffColorFilter != null && this.m4 == i) {
            return porterDuffColorFilter;
        }
        this.m4 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(fp2.f(fArr[30] / 100.0f, eb9Var.s, -1), PorterDuff.Mode.SRC_IN);
        this.l4 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public final void B(android.graphics.Canvas r80, int r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.B(android.graphics.Canvas, int):void");
    }

    public final void B0() {
        en4 en4Var;
        wa9 wa9Var;
        if (!this.g2 && (en4Var = this.c) != null && (wa9Var = ((sa9) en4Var.b).e) != null) {
            wa9Var.j();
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
        hb9 hb9Var = this;
        Path path3 = path;
        int i6 = 1;
        if (path3 == null) {
            if (hb9Var.A6) {
                i5 = 1;
            } else if (hb9Var.B6) {
                i5 = 2;
            } else {
                i5 = 0;
            }
            if (ga9.a(f, f2, i5, canvas, rectF)) {
                return;
            }
        }
        int i7 = hb9Var.C6;
        SweepGradient[] sweepGradientArr = hb9Var.D6;
        int i8 = 4;
        float[][] fArr2 = svd.a;
        if (i7 != 1) {
            hb9Var.C6 = 1;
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
        if (hb9Var.A6) {
            i = i16;
        } else if (hb9Var.B6) {
            i = 2;
        } else {
            i = 0;
        }
        float[] fArr5 = fArr2[i];
        float f14 = hb9Var.E6;
        float[] fArr6 = svd.b;
        float f15 = f14 * fArr6[0];
        float f16 = (hb9Var.F6 * fArr6[i16]) / 100.0f;
        float O = bm.O(fArr5[8]);
        if (O != 0.0f) {
            rectF2 = hb9Var.d7;
            rectF2.set(rectF);
            rectF2.inset(O, O);
            if (path3 != null) {
                float width = rectF2.width() / Math.max(1.0f, rectF.width());
                float height = rectF2.height() / Math.max(1.0f, rectF.height());
                float centerX = rectF.centerX();
                float centerY = rectF.centerY();
                i2 = i;
                Matrix matrix = hb9Var.X6;
                matrix.setScale(width, height, centerX, centerY);
                path3.transform(matrix, hb9Var.Y6);
                path3 = hb9Var.Y6;
            } else {
                i2 = i;
            }
            f3 = Math.max(0.0f, f - O);
        } else {
            i2 = i;
            rectF2 = rectF;
            f3 = f;
        }
        Matrix matrix2 = hb9Var.e7;
        matrix2.setRotate(f15);
        matrix2.postScale(rectF2.width() / Math.max(1.0f, rectF2.height()), 1.0f);
        matrix2.postTranslate(rectF2.centerX(), rectF2.centerY());
        float O2 = bm.O(fArr5[i17]);
        if (O2 > 0.05f) {
            SweepGradient sweepGradient = sweepGradientArr[i2];
            sweepGradient.setLocalMatrix(matrix2);
            Paint paint = hb9Var.B1;
            paint.setShader(sweepGradient);
            paint.setColor(-1);
            paint.setAlpha((int) (f2 * 255.0f));
            if (path3 == null) {
                paint.setStrokeWidth(O2);
                RectF rectF3 = hb9Var.W5;
                rectF3.set(rectF2);
                float f17 = (-O2) / 2.0f;
                rectF3.inset(f17, f17);
                float f18 = (O2 / 2.0f) + f3;
                canvas.drawRoundRect(rectF3, f18, f18, paint);
            } else {
                canvas.save();
                fz.f(canvas, path3);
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
        float O3 = bm.O(fArr5[0]);
        float O4 = bm.O(fArr5[2]);
        if (hb9Var.B6) {
            f4 = 0.0f;
        } else {
            f4 = hb9Var.c6 * ((fArr6[21] * 1.25f) / 100.0f);
        }
        int i18 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
        if (i18 > 0 && hb9Var.A3) {
            fArr = fArr2;
            f5 = hb9Var.c1(rectF2.centerX(), rectF2.top, hb9Var.getWidth(), hb9Var.getHeight());
        } else {
            fArr = fArr2;
            f5 = 0.0f;
        }
        if (i18 > 0 && hb9Var.A3) {
            f6 = hb9Var.c1(rectF2.centerX(), rectF2.bottom, hb9Var.getWidth(), hb9Var.getHeight());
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
                    hb9Var.a7.rewind();
                    Path path4 = hb9Var.a7;
                    f9 = f3;
                    Path.Direction direction = Path.Direction.CW;
                    path4.addRoundRect(rectF2, min3, min3, direction);
                    RectF rectF4 = hb9Var.Z6;
                    rectF4.set(rectF2);
                    f11 = min2;
                    rectF4.offset(f19 * f7, f7 * cos);
                    hb9Var.b7.rewind();
                    hb9Var.b7.addRoundRect(rectF4, min3, min3, direction);
                } else {
                    f9 = f3;
                    f10 = min;
                    f11 = min2;
                    hb9Var.a7.set(path3);
                    hb9Var.b7.set(path3);
                    hb9Var.b7.offset(f19 * f7, f7 * cos);
                }
                fz.f(canvas, hb9Var.b7);
                Path path5 = hb9Var.a7;
                Paint paint2 = hb9Var.A1;
                if (i3 == 0) {
                    float f20 = fArr[i2][10];
                    int i21 = hb9Var.c7;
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
                    fz.w(i4, paint2);
                }
                canvas.drawPath(path5, paint2);
                if (i3 != 0) {
                    fz.w(0, paint2);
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
            hb9Var = this;
        }
    }

    public final void D(android.graphics.Canvas r18, defpackage.eb9 r19, int r20, float r21, float r22, float r23, float r24, float r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.D(android.graphics.Canvas, eb9, int, float, float, float, float, float):void");
    }

    public final void E(Canvas canvas, int i, int i2, eb9 eb9Var, eb9 eb9Var2, float f, boolean z, boolean z2) {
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
        hb9 hb9Var = this;
        eb9 eb9Var3 = eb9Var;
        eb9 eb9Var4 = eb9Var2;
        hb9Var.X(eb9Var3);
        hb9Var.X(eb9Var4);
        float M = bm.M(86.0f);
        float M2 = bm.M(70.0f);
        float M3 = bm.M(90.0f) * 1.3f;
        float f8 = hb9Var.L + hb9Var.O;
        float f9 = hb9Var.M + hb9Var.P;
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
                    hb9Var.G0(u0, 3.0f, 10.0f);
                    float f13 = f10;
                    float f14 = (float) (2.0d * u0 * 3.141592653589793d);
                    f3 = f8;
                    float f15 = hb9Var.M4 + xu2.f(floor2, M, f2, f8);
                    float sin = (((float) Math.sin((hb9Var.O3 * 0.45f) + f14)) * bm.M(3.0f)) + (floor * f12) + f9 + hb9Var.N4;
                    if (i6 == 0) {
                        z3 = z6;
                    } else {
                        z3 = false;
                    }
                    float M4 = bm.M(38.0f);
                    if (z3) {
                        f4 = 1.3f;
                    } else {
                        f4 = 0.9f;
                    }
                    float f16 = M4 * f4;
                    i3 = ceil;
                    float f17 = (float) u0;
                    float z7 = m0c.z(f17, 0.16f, 0.92f, f16);
                    f5 = M;
                    z4 = z6;
                    f6 = f2;
                    f7 = f13;
                    int i9 = floor2;
                    i4 = floor;
                    i5 = i9;
                    if (J0(f15, sin, z7, i7, i2, 0, floor, i9, (Math.max(0.0f, (z7 / bm.M(24.0f)) - 1.0f) * 0.8f) + 1.0f)) {
                        if (z3) {
                            z7 *= 0.9f;
                        }
                        float f18 = z7;
                        float sin2 = (((float) Math.sin((this.O3 * 0.3f) + f14)) * 4.0f) + ((f17 - 0.5f) * 26.0f);
                        float c0 = c0(59.3d * u0) * 0.3f;
                        int i10 = (i5 - ((i4 - i6) / 2)) - i4;
                        int length = eb9Var4.b.length;
                        int i11 = ((i10 % length) + length) % length;
                        float c02 = c0(71.9d * u0);
                        if (eb9Var3 == null) {
                            D(canvas, eb9Var4, i11, f18, sin2, f14 * 2.0f, e1(z, z2, f - c0), c02);
                        } else {
                            eb9 eb9Var5 = eb9Var4;
                            Drawable[] drawableArr = eb9Var3.b;
                            int length2 = drawableArr.length;
                            int i12 = ((i10 % length2) + length2) % length2;
                            if (drawableArr[i12] == eb9Var5.b[i11]) {
                                D(canvas, eb9Var5, i11, f18, sin2, f14 * 2.0f, 1.0f, c02);
                            } else {
                                float f19 = f14 * 2.0f;
                                float f20 = f - c0;
                                D(canvas, eb9Var3, i12, f18, sin2, f19, e1(z4, false, f20), c02);
                                D(canvas, eb9Var2, i11, f18, sin2, f19, e1(false, false, f20), c02);
                            }
                        }
                    }
                }
                floor2 = i5 + 1;
                hb9Var = this;
                i7 = i;
                eb9Var3 = eb9Var;
                eb9Var4 = eb9Var2;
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
            hb9Var = this;
            eb9Var3 = eb9Var;
            eb9Var4 = eb9Var2;
            z5 = z6;
            M2 = M2;
            M3 = f11;
        }
    }

    public final void E0(eb9 eb9Var, Bitmap bitmap) {
        eb9Var.e = bitmap;
        if (bitmap != null) {
            if (svd.b[35] > 0.5f) {
                Y(bitmap);
            }
            x0(eb9Var);
        }
        eb9Var.g = AnimationUtils.currentAnimationTimeMillis();
        this.i2 = bitmap;
        invalidate();
    }

    public final void F(android.graphics.Canvas r96, int r97, int r98, defpackage.eb9 r99, boolean r100, boolean r101, float r102) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.F(android.graphics.Canvas, int, int, eb9, boolean, boolean, float):void");
    }

    public final void F0(int i) {
        if (!this.a) {
            return;
        }
        if (i == 2) {
            if (!znc.h(this.b).p()) {
                d1(0, wi6.M0(2131746066, null), wi6.M0(2131746065, null));
                i0();
                return;
            } else if (this.i1 != i || this.g1 < 0.5f) {
                AnimationUtils.currentAnimationTimeMillis();
            }
        }
        this.i1 = i;
        this.j1 = i;
        this.k1 = 0.0f;
        this.l9.forceFinished(true);
        if (this.g1 > 0.5f) {
            this.d6 = AnimationUtils.currentAnimationTimeMillis();
        }
        if (this.h1 < 0.5f) {
            this.K2 = AnimationUtils.currentAnimationTimeMillis();
        }
        this.h1 = 1.0f;
        l0();
        if (this.i1 == 2) {
            y0();
        }
        i0();
    }

    public final void G(Canvas canvas, RectF rectF, int i) {
        float centerY = rectF.centerY();
        float M = bm.M(12.0f);
        io ioVar = this.M0;
        float c = ioVar.c() + bm.M(2.0f) + M;
        float M2 = rectF.left + bm.M(8.0f);
        O(M2, centerY, M, i, canvas, true);
        ioVar.u(i);
        ioVar.setBounds((int) (M2 + M + bm.M(2.0f)), (int) (centerY - bm.M(8.0f)), (int) (M2 + c + bm.M(40.0f)), (int) (centerY + bm.M(8.0f)));
        ioVar.draw(canvas);
    }

    public final void G0(double d, float f, float f2) {
        double d2;
        float c0 = ((c0(31.7d * d) * (f2 - f)) + f) * bm.M(1.0f);
        float c02 = (c0(37.1d * d) * 11.0f) + 9.0f;
        if (c0(43.3d * d) < 0.5f) {
            d2 = -1.0d;
        } else {
            d2 = 1.0d;
        }
        double d3 = (d * 6.283d) + ((((d2 * 2.0d) * 3.141592653589793d) * this.O3) / c02);
        this.M4 = ((float) Math.cos(d3)) * c0;
        this.N4 = c0 * ((float) Math.sin(d3));
    }

    public final void H(Canvas canvas, RectF rectF, float f) {
        int i;
        fb9 fb9Var = this.n;
        if (fb9Var != null) {
            i = fp2.f(0.5f, fb9Var.b, fb9Var.c);
        } else {
            i = -12947803;
        }
        Paint paint = this.A1;
        paint.setColor(i | (-16777216));
        paint.setAlpha((int) (Utilities.l(f) * 224.4f));
        canvas.drawRect(rectF, paint);
    }

    public final float H0() {
        return (a1() - b1()) + bm.M(8.0f);
    }

    public final void I(android.graphics.Canvas r30, int r31, org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r32, float r33, float r34, float r35, float r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.I(android.graphics.Canvas, int, org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, float, float, float, float):void");
    }

    public final void I0(float f, float f2, int i) {
        Path path;
        int i2;
        int i3;
        TLRPC.Document document;
        TLRPC.Document document2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.w1.get(i);
        ?? obj = new Object();
        obj.a = (byte) 2;
        obj.f = i;
        final eb9 eb9Var = new eb9();
        eb9Var.a = (byte) 2;
        eb9Var.q = i;
        long j = tL_starGiftUnique.id;
        eb9Var.r = (int) (j ^ (j >>> 32));
        ArrayList<TL_stars.StarGiftAttribute> arrayList = tL_starGiftUnique.attributes;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i5);
            i5++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) && (document2 = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document) != null) {
                eb9Var.A = document2;
                eb9Var.c = qm.l(this.b, 9, document2);
            } else if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributeModel) && (document = ((TL_stars.starGiftAttributeModel) starGiftAttribute2).document) != null) {
                eb9Var.z = document;
                eb9Var.d = qm.l(this.b, 24, document);
            }
        }
        e0(this.j2, i);
        obj.b = x(this.j2[0], false);
        int x = x(this.j2[1], true);
        obj.c = x;
        obj.d = this.j2[2];
        obj.e = v(obj.b, x);
        obj.h = Z0(obj.b);
        obj.g = t99.k(0.5f, obj.b, obj.c);
        eb9Var.j = k1(obj.d, obj.b);
        fp2.k(k1(obj.d, obj.b) | (-16777216), r9);
        double min = Math.min(97.0d, r9[0] + 20.0d);
        double[] dArr = {min};
        Color.colorToHSV(fp2.b(min, dArr[1], dArr[2]), r3);
        float[] fArr = {0.0f, Math.min(1.0f, fArr[1] * 1.15f)};
        eb9Var.s = Color.HSVToColor(fArr) | (-16777216);
        eb9Var.v.setColorFilter(new PorterDuffColorFilter(eb9Var.s, PorterDuff.Mode.SRC_IN));
        eb9Var.t = -1;
        eb9Var.B = tL_starGiftUnique;
        qm qmVar = eb9Var.c;
        if (qmVar != null) {
            qmVar.b(this);
        }
        qm qmVar2 = eb9Var.d;
        if (qmVar2 != null) {
            qmVar2.b(this);
        }
        TLRPC.Document document3 = eb9Var.z;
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
                float f3 = I9;
                final float f4 = f3 / i2;
                final float f5 = f3 / i3;
                final int i7 = eb9Var.j;
                Utilities.e.b(new Runnable() {
                    @Override
                    public final void run() {
                        Bitmap bitmap;
                        float f6 = f4;
                        float f7 = f5;
                        int i8 = i7;
                        Path path3 = path2;
                        try {
                            int i9 = hb9.I9;
                            bitmap = Bitmap.createBitmap(i9, i9, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmap);
                            canvas.scale(f6, f7);
                            Paint paint = new Paint(1);
                            paint.setColor(i8);
                            canvas.drawPath(path3, paint);
                            bitmap.prepareToDraw();
                        } catch (Throwable th) {
                            zf4.g(th, true);
                            bitmap = null;
                        }
                        bm.g3(new za9(hb9.this, eb9Var, bitmap, (byte) 0));
                    }
                });
            }
        }
        this.J.clear();
        Y0(obj, f, f2);
        if (!this.h2) {
            this.r2 = j(this.p2, 0.03f, 0.005f);
            this.p2 = AnimationUtils.currentAnimationTimeMillis();
        }
        setPattern(eb9Var);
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
        if (this.B6) {
            float min = Math.min(0.0f, bm.O(svd.a[2][8]));
            rectF3 = this.X5;
            rectF2 = rectF;
            rectF3.set(rectF2);
            rectF3.inset(min, min);
            f3 = f - min;
        } else {
            rectF2 = rectF;
            f3 = f;
            rectF3 = rectF2;
        }
        if (!j0(canvas) && this.a3 != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.a3 != null && this.c3 != null) {
            float f7 = this.h3;
            Matrix matrix = this.f3;
            matrix.setScale(f7, f7);
            float f8 = (-f7) / 2.0f;
            matrix.postTranslate(f8, f8);
            this.c3.setLocalMatrix(matrix);
            Paint paint = this.e3;
            paint.setAlpha((int) (Utilities.l(f2) * 255.0f));
            canvas.drawRoundRect(rectF3, f3, f3, paint);
            paint.setAlpha(255);
        }
        this.F1.rewind();
        this.F1.addRoundRect(rectF3, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.F1);
        float[] fArr = svd.b;
        if (z) {
            f4 = 0.0f;
            c = '\t';
            c2 = 3;
        } else if (fz.q() && j0(canvas)) {
            int i2 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            f4 = 0.0f;
            if (i2 < 0) {
                canvas.saveLayerAlpha(rectF3, (int) (f2 * 255.0f));
            }
            if (this.t6 && this.s6 > 0.004f) {
                canvas.save();
                canvas.scale(8.0f, 8.0f);
                if (this.u6 == null) {
                    this.u6 = bw1.d("qrSheetLift");
                }
                float round = Math.round(this.s6 * 50.0f) / 50.0f;
                c = '\t';
                fb9 fb9Var = this.n;
                if (fb9Var != null) {
                    i = fb9Var.b;
                } else {
                    i = 0;
                }
                if (round == this.v6 && this.w6 == 1 && this.x6 == i) {
                    c2 = 3;
                } else {
                    this.v6 = round;
                    this.w6 = 1;
                    this.x6 = i;
                    Object obj = this.u6;
                    if (fb9Var != null) {
                        d = fp2.h(fb9Var.b);
                    } else {
                        d = 0.3d;
                    }
                    c2 = 3;
                    float B = o40.B(fArr[11], 100.0f, round, 1.0f);
                    float max = ((0.5f - (B * 0.5f)) + ((fArr[10] / 100.0f) * round * ((float) Math.max(0.0d, Math.min(1.0d, (0.85d - d) / 0.45d))))) * 255.0f;
                    fz.y(obj, Math.max(0.5f, bm.O(bm.V1(fArr[2], fArr[12], round)) / 8.0f), new float[]{B, 0.0f, 0.0f, 0.0f, max, 0.0f, B, 0.0f, 0.0f, max, 0.0f, 0.0f, B, 0.0f, max, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                }
                Canvas c3 = fz.c((getWidth() + 7) / 8, (getHeight() + 7) / 8, this.u6);
                c3.scale(0.125f, 0.125f);
                fz.j(c3, this.I1);
                fz.m(this.u6);
                fz.j(canvas, this.u6);
                canvas.restore();
            } else {
                c = '\t';
                c2 = 3;
                Object obj2 = this.J1;
                canvas.save();
                canvas.scale(9.0f, 9.0f);
                fz.j(canvas, obj2);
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
        int i3 = this.U8;
        if (i3 == 0) {
            float f9 = fArr[c2];
            if (this.t6) {
                f6 = fArr[c] * this.s6;
            } else {
                f6 = f4;
            }
            i3 = g((f9 + f6) / 100.0f, 16777215);
        }
        Paint paint2 = this.A1;
        paint2.setColor(i3);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * f2));
        canvas.drawRect(rectF3, paint2);
        ga9.b(canvas, rectF3, f2);
        boolean z2 = this.t6;
        if (!z2 && !this.B6) {
            f5 = (fArr[21] / 100.0f) * this.c6;
        } else {
            f5 = f4;
        }
        if ((f5 > f4 || fArr[39] > f4) && this.A3 && !z2 && !this.B6) {
            int width = getWidth();
            int height = getHeight();
            float c1 = c1(rectF3.left, rectF3.centerY(), width, height);
            float c12 = c1(rectF3.centerX(), rectF3.centerY(), width, height);
            float c13 = c1(rectF3.right, rectF3.centerY(), width, height);
            if (c1 + c12 + c13 > 0.01f) {
                float f10 = ((fArr[39] * 1.25f) / 100.0f) * this.c6 * 0.1f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.J0(float, float, float, int, int, int, int, int, float):boolean");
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
        if (this.l1 <= 0.001f) {
            return;
        }
        float M3 = bm.M(222.0f);
        float M4 = bm.M(46.0f);
        float M5 = bm.M(54.0f);
        if (this.z0) {
            f = M4 + M4;
        } else {
            f = M4 + M5 + M4;
        }
        int i4 = (this.g1 > 0.5f ? 1 : (this.g1 == 0.5f ? 0 : -1));
        RectF rectF = this.K5;
        if (i4 > 0) {
            M = (rectF.bottom + bm.M(6.0f)) - f;
        } else {
            M = rectF.top - bm.M(6.0f);
        }
        float f6 = M;
        float width = (getWidth() - M3) / 2.0f;
        RectF rectF2 = this.L8;
        rectF2.set(width, f6, M3 + width, f + f6);
        float f7 = this.F8;
        float f8 = this.G8;
        float l = Utilities.l(this.l1);
        float V1 = bm.V1(rectF.left, rectF2.left, f7);
        float V12 = bm.V1(rectF.top, rectF2.top, f8);
        float V13 = bm.V1(rectF.right, rectF2.right, f7);
        float V14 = bm.V1(rectF.bottom, rectF2.bottom, f8);
        RectF rectF3 = this.K8;
        rectF3.set(V1, V12, V13, V14);
        float min = Math.min(rectF3.height() / 2.0f, Math.min(rectF3.width() / 2.0f, bm.V1(rectF.height() / 2.0f, bm.M(22.0f), Utilities.l(f8))));
        float d = j47.d(this.H8, 9.0f, 1.0f, -0.25f) * bm.M(5.0f);
        float f9 = rectF3.left;
        float f10 = rectF3.top;
        float f11 = rectF3.right;
        float f12 = 1.0f;
        float f13 = rectF3.bottom;
        float centerX = rectF3.centerX();
        this.J8.rewind();
        float f14 = f9 + min;
        this.J8.moveTo(f14, f10);
        float f15 = f11 - min;
        this.J8.lineTo(f15, f10);
        float f16 = f10 + min;
        this.J8.quadTo(f11, f10, f11, f16);
        float f17 = f13 - min;
        this.J8.lineTo(f11, f17);
        this.J8.quadTo(f11, f13, f15, f13);
        float f18 = f13 + d;
        this.J8.cubicTo(bm.V1(f15, centerX, 0.55f), f18, bm.V1(f14, centerX, 0.55f), f18, f14, f13);
        this.J8.quadTo(f9, f13, f9, f17);
        this.J8.lineTo(f9, f16);
        this.J8.quadTo(f9, f10, f14, f10);
        this.J8.close();
        RectF rectF4 = this.H1;
        rectF4.set(f9, f10, f11, Math.max(0.0f, d) + f13);
        Path path = this.J8;
        canvas2.save();
        canvas2.clipPath(path);
        float f19 = 255.0f;
        if (fz.q() && j0(canvas)) {
            Object obj = this.J1;
            canvas2.save();
            canvas2.scale(9.0f, 9.0f);
            fz.j(canvas2, obj);
            canvas2.restore();
        } else if (this.a3 != null) {
            Paint paint = this.d3;
            paint.setAlpha((int) (Utilities.l(1.0f) * 255.0f));
            Bitmap bitmap2 = this.a3;
            if (bitmap2 != null) {
                y(canvas2, bitmap2);
            }
            paint.setAlpha(255);
        } else {
            H(canvas2, rectF4, 1.0f);
        }
        Paint paint2 = this.A1;
        paint2.setColor(352321535);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * 1.0f));
        canvas2.drawRect(rectF4, paint2);
        ga9.b(canvas2, rectF4, 1.0f);
        canvas2.restore();
        C(canvas2, path, rectF4, 0.0f, 1.0f);
        canvas2.save();
        canvas2.clipPath(this.J8);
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
            this.U5 = true;
            int width2 = getWidth();
            System.currentTimeMillis();
            B(canvas2, width2);
            this.U5 = false;
            canvas2.restore();
        }
        float centerX2 = rectF3.centerX() - rectF2.centerX();
        float f23 = rectF3.top - rectF2.top;
        float f24 = 0.6f;
        if (Math.abs(this.H8) < 0.6f) {
            centerX2 = Math.round(centerX2);
            f23 = Math.round(f23);
        }
        canvas2.save();
        canvas2.translate(centerX2, f23);
        TextPaint textPaint = this.D1;
        textPaint.setSubpixelText(true);
        textPaint.setLinearText(false);
        boolean z2 = this.y0;
        String M0 = wi6.M0(2131746077, null);
        if (z2) {
            i = 2131746081;
        } else {
            i = 2131746079;
        }
        String[] strArr = {M0, wi6.M0(i, null), wi6.M0(2131746076, null)};
        if (this.y0) {
            i2 = 2131746080;
        } else {
            i2 = 2131746078;
        }
        String[] strArr2 = {null, wi6.M0(i2, null), null};
        int i6 = 0;
        float f25 = f6;
        while (i6 < 3) {
            RectF[] rectFArr = this.z8;
            if (i6 == i5 && this.z0) {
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
                if (this.m1 > 0.5f) {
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
                        o0(canvas2, this.M1, rectF2.left + bm.M(26.0f), f27, bm.M(20.0f), f1);
                        canvas2 = canvas;
                    } else {
                        i3 = i6;
                        if (i3 == 0) {
                            canvas2 = canvas;
                            o0(canvas2, this.T1, rectF2.left + bm.M(26.0f), f27, bm.M(20.0f), f1);
                        } else {
                            canvas2 = canvas;
                            boolean z3 = this.y0;
                            if (z3) {
                                bitmap = this.P8;
                            } else {
                                bitmap = this.Q8;
                            }
                            if (bitmap != null) {
                                f5 = 26.0f;
                            } else {
                                int round = Math.round(bm.M(22.4f));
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
                                    this.P8 = createBitmap;
                                } else {
                                    this.Q8 = createBitmap;
                                }
                                bitmap = createBitmap;
                            }
                            float M6 = rectF2.left + bm.M(f5);
                            Paint paint6 = this.R8;
                            paint6.setColor(-1);
                            paint6.setAlpha((int) (f3 * f1));
                            canvas2.drawBitmap(bitmap, M6 - (bitmap.getWidth() / 2.0f), f27 - (bitmap.getHeight() / 2.0f), paint6);
                        }
                    }
                    textPaint.setTextSize(bm.M(15.0f));
                    textPaint.setColor(-1);
                    textPaint.setAlpha((int) (f1 * f3));
                    String str = strArr[i3];
                    float M7 = rectF2.left + bm.M(52.0f);
                    if (strArr2[i3] != null) {
                        M2 = f27 - bm.M(2.0f);
                    } else {
                        M2 = bm.M(5.0f) + f27;
                    }
                    canvas2.drawText(str, M7, M2, textPaint);
                    if (strArr2[i3] != null) {
                        textPaint.setTextSize(bm.M(12.0f));
                        textPaint.setColor(-1493172225);
                        textPaint.setAlpha((int) (166.0f * f1));
                        canvas2.drawText(strArr2[i3], rectF2.left + bm.M(52.0f), f27 + bm.M(14.0f), textPaint);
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
        if (this.X4 == null && !this.W4) {
            this.W4 = true;
            Utilities.e.b(new xa9(this, fp2.p(fp2.f(0.4f, N0(), -16777216), 16), (byte) 0));
        }
    }

    public final void L(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        LinearGradient linearGradient;
        float min = Math.min(f3, f4);
        float max = Math.max(f3, f4);
        int i = (min > 0.002f ? 1 : (min == 0.002f ? 0 : -1));
        Paint paint = this.b6;
        if (i > 0) {
            paint.setShader(null);
            paint.setColor(g(min, 16777215));
            canvas.drawRect(f, rectF.top, f2, rectF.bottom, paint);
        }
        float f5 = max - min;
        if (f5 > 0.002f) {
            if (f4 >= f3) {
                linearGradient = this.Y5;
            } else {
                linearGradient = this.Z5;
            }
            Matrix matrix = this.a6;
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
        if (this.A3 && this.s4 > 0.001f) {
            float f2 = this.r4;
            float[] fArr = svd.b;
            float max = f2 / Math.max(0.3f, fArr[50]);
            if (max <= 4.0f && max >= -4.0f) {
                return Math.min(bm.O(fArr[42]), (bm.M(3.5f) / 2.0f) / 0.607f) * f * max * ((float) Math.exp((-0.5f) * max * max)) * this.s4;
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
        if (this.s9 == i) {
            z2 = true;
        } else {
            z2 = false;
        }
        long[] jArr = this.y9;
        if (!z2) {
            long j = jArr[i];
            if (j == 0) {
                return;
            }
            X0 = this.z9[i] * ((float) Math.exp(((float) (-(currentAnimationTimeMillis - j))) / 180.0f));
        } else {
            X0 = X0(i, currentAnimationTimeMillis);
        }
        if (!z2 && X0 < 0.004f) {
            jArr[i] = 0;
            return;
        }
        float B = m0c.B(X0, 2.0f, 3.0f, X0 * X0);
        float min = Math.min(1.0f, ((float) (currentAnimationTimeMillis - this.x9[i])) / 320.0f);
        float f = 1.0f - min;
        float i3 = xr1.i(f, f, f, 1.0f);
        if (!z2 || X0 < 0.996f || min < 1.0f) {
            invalidate();
        }
        float max = Math.max(rectF.left, Math.min(rectF.right, this.v9[i]));
        float max2 = Math.max(rectF.top, Math.min(rectF.bottom, this.w9[i]));
        float max3 = (float) Math.max(Math.hypot(max - rectF.left, max2 - rectF.top), Math.max(Math.hypot(max - rectF.right, max2 - rectF.top), Math.max(Math.hypot(max - rectF.left, max2 - rectF.bottom), Math.hypot(max - rectF.right, max2 - rectF.bottom))));
        if (z) {
            i2 = 335544320;
        } else {
            i2 = 738197503;
        }
        int i4 = (16777215 & i2) | (((int) ((i2 >>> 24) * B)) << 24);
        Paint paint = this.t9;
        paint.setColor(i4);
        this.u9.rewind();
        if (i != 3 && i != 4 && i != 11) {
            if (i < 6 && i != 5) {
                this.u9.addRect(rectF, Path.Direction.CW);
            } else {
                float min2 = Math.min(bm.M(20.0f), rectF.height() / 2.0f);
                this.u9.addRoundRect(rectF, min2, min2, Path.Direction.CW);
            }
        } else {
            this.u9.addOval(rectF, Path.Direction.CW);
        }
        canvas.save();
        canvas.clipPath(this.u9);
        canvas.drawCircle(max, max2, Math.max(bm.M(6.0f), max3 * i3), paint);
        canvas.restore();
    }

    public final void M0(int i, fb9 fb9Var, int i2, int i3) {
        int i4 = i * 7;
        byte b = fb9Var.a;
        float[] fArr = this.l3;
        if (b == 0 && fb9Var.f == H9) {
            fArr[i4] = 0.0f;
            fArr[i4 + 1] = 0.0f;
            fArr[i4 + 2] = 0.0f;
            float f = L9;
            fArr[i4 + 3] = f;
            float f2 = M9;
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
        int i6 = fb9Var.b;
        int[] iArr = this.n3;
        iArr[i5] = i6;
        iArr[i5 + 1] = fb9Var.g;
        iArr[i5 + 2] = fb9Var.c;
    }

    public final void N(android.graphics.Canvas r67, int r68, int r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.N(android.graphics.Canvas, int, int):void");
    }

    public final int N0() {
        fb9 fb9Var = this.n;
        if (fb9Var == null) {
            return -16777216;
        }
        if (this.s < 1.0f && this.r != null) {
            float l = (l() / 2.0f) + m();
            float l2 = Utilities.l(((((((float) Math.hypot(Math.max(this.x, getWidth() - this.x), Math.max(this.y, getHeight() - this.y))) + bm.M(60.0f)) * x1(this.s)) - ((float) Math.hypot((getWidth() / 2.0f) - this.x, l - this.y))) + bm.M(80.0f)) / bm.M(160.0f));
            int i = this.r.e;
            int i2 = this.n.e;
            float B = m0c.B(l2, 2.0f, 3.0f, l2 * l2);
            double[] dArr = this.s3;
            fp2.k(i, dArr);
            double[] dArr2 = this.t3;
            fp2.k(i2, dArr2);
            double d = B;
            double[] dArr3 = this.u3;
            if (dArr3.length == 3) {
                double d2 = 1.0d - d;
                double d3 = (dArr2[0] * d) + (dArr[0] * d2);
                dArr3[0] = d3;
                double d4 = (dArr2[1] * d) + (dArr[1] * d2);
                dArr3[1] = d4;
                double d5 = (dArr2[2] * d) + (dArr[2] * d2);
                dArr3[2] = d5;
                return fp2.b(d3, d4, d5);
            }
            vi6.i("outResult must have a length of 3.");
            return 0;
        }
        return fb9Var.e;
    }

    public final void O(float f, float f2, float f3, int i, Canvas canvas, boolean z) {
        PorterDuffColorFilter m1 = m1(i);
        ib9 ib9Var = this.V1;
        ib9Var.setColorFilter(m1);
        ib9Var.setAlpha(255);
        float f4 = f3 / 2.0f;
        float f5 = f2 - f4;
        float f6 = f + f3;
        float f7 = f2 + f4;
        ib9Var.setBounds((int) f, (int) f5, (int) f6, (int) f7);
        if (!z) {
            ib9Var.draw(canvas);
            return;
        }
        float f8 = f3 * 0.095f;
        float f9 = (0.28f * f3) + f;
        float f10 = f2 - (0.21f * f3);
        float f11 = (0.74f * f3) + f;
        float f12 = (0.25f * f3) + f2;
        float M = f - bm.M(2.0f);
        float M2 = f5 - bm.M(2.0f);
        float M3 = f6 + bm.M(2.0f);
        float M4 = f7 + bm.M(2.0f);
        RectF rectF = this.W5;
        rectF.set(M, M2, M3, M4);
        canvas.saveLayer(rectF, null);
        ib9Var.draw(canvas);
        Paint paint = this.a2;
        paint.setStrokeWidth((0.065f * f3 * 2.0f) + f8);
        canvas.drawLine(f9, f10, f11, f12, paint);
        canvas.restore();
        Paint paint2 = this.B1;
        paint2.setColor(i);
        paint2.setStrokeWidth(f8);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawLine(f9, f10, f11, f12, paint2);
        paint2.setStrokeCap(Paint.Cap.BUTT);
    }

    public final void O0() {
        this.Z1.y(false);
        Bitmap bitmap = this.T2;
        if (bitmap != null) {
            bitmap.recycle();
            this.T2 = null;
        }
        cd9 cd9Var = this.b9;
        if (cd9Var != null) {
            cd9Var.y(false);
            this.b9 = null;
        }
        cd9 cd9Var2 = this.m8;
        if (cd9Var2 != null) {
            cd9Var2.y(false);
            this.m8 = null;
        }
        qm qmVar = this.l8;
        if (qmVar != null) {
            qmVar.o(this);
            this.l8 = null;
            this.n8 = 0L;
        }
        P0(this.G);
        P0(this.H);
        removeCallbacks(this.q9);
        r8b r8bVar = this.k2;
        if (r8bVar != null) {
            r8bVar.f();
        }
        VelocityTracker velocityTracker = this.l0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l0 = null;
        }
        VelocityTracker velocityTracker2 = this.n9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.n9 = null;
        }
        HashMap hashMap = this.K7;
        for (qm qmVar2 : hashMap.values()) {
            qmVar2.o(this);
        }
        for (Drawable drawable : this.K.values()) {
            if (drawable instanceof qm) {
                ((qm) drawable).o(this);
            }
        }
        hashMap.clear();
        HashMap hashMap2 = this.L7;
        for (gb9 gb9Var : hashMap2.values()) {
            om omVar = gb9Var.a;
            if (omVar != null) {
                omVar.b();
            }
        }
        hashMap2.clear();
    }

    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.q1 != null && f4 > 0.004f) {
            TextPaint textPaint = this.A2;
            textPaint.setTextSize(bm.M(15.0f));
            textPaint.setColor(-1);
            textPaint.setAlpha((int) (f4 * 255.0f));
            canvas.drawText(this.q1, ((f + f3) - bm.M(16.0f)) - textPaint.measureText(this.q1), f2 + bm.M(5.0f), textPaint);
            textPaint.setAlpha(255);
        }
    }

    public final void P0(eb9 eb9Var) {
        if (eb9Var != null) {
            qm qmVar = eb9Var.c;
            if (qmVar != null) {
                qmVar.o(this);
            }
            qm qmVar2 = eb9Var.d;
            if (qmVar2 != null && !this.K7.containsValue(qmVar2)) {
                eb9Var.d.o(this);
            }
            eb9Var.G = true;
            fa9 fa9Var = eb9Var.F;
            if (fa9Var != null) {
                fa9Var.e = true;
                xw7.f(fa9Var.a).n(fa9Var, xw7.a2);
                eb9Var.F = null;
            }
        }
    }

    public final void Q(float f, float f2, float f3, Canvas canvas, boolean z) {
        Canvas canvas2;
        Canvas canvas3;
        Drawable drawable;
        float f4;
        float f5;
        if (this.X8 != 0) {
            if (z) {
                float M = f2 - bm.M(10.0f);
                Paint.Style style = Paint.Style.STROKE;
                Paint paint = this.S8;
                paint.setStyle(style);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeWidth(bm.M(2.0f));
                paint.setColor(-1);
                paint.setAlpha(255);
                float M2 = ((bm.M(26.0f) + f) - bm.M(10.0f)) + bm.M(10.0f);
                float M3 = M + bm.M(11.0f);
                float M4 = bm.M(7.25f);
                float f6 = 1.0f;
                if (f3 >= 0.0f) {
                    float l = 1.0f - Utilities.l(f3 / 0.42f);
                    float i = xr1.i(l, l, l, 1.0f);
                    if (f3 < 0.6f) {
                        float f7 = 1.0f - (f3 / 0.6f);
                        f5 = (1.0f - ((f7 * f7) * f7)) * 364.0f;
                    } else {
                        float l2 = Utilities.l((f3 - 0.6f) / 0.12f);
                        f5 = 364.0f - ((3.0f - (l2 * 2.0f)) * ((4.0f * l2) * l2));
                    }
                    f4 = f5;
                    f6 = i;
                } else {
                    f4 = 0.0f;
                }
                float f8 = M3 - M4;
                RectF rectF = this.T8;
                rectF.set(M2 - M4, f8, M2 + M4, M4 + M3);
                canvas.drawArc(rectF, -82.0f, f6 * 344.0f, false, paint);
                canvas.drawLine(M2, f8, M2, M + bm.M(2.2f), paint);
                double radians = Math.toRadians(f4 - 90.0f);
                canvas3 = canvas;
                canvas3.drawLine(M2, M3, xr1.h(3.8f, (float) Math.cos(radians), M2), xr1.h(3.8f, (float) Math.sin(radians), M3), paint);
                paint.setStyle(Paint.Style.FILL);
                canvas3.drawCircle(M2, M3, bm.O(1.2f), paint);
            } else {
                canvas3 = canvas;
                if (n()) {
                    cd9 o1 = o1();
                    int M5 = bm.M(28.0f);
                    float f9 = M5 / 2.0f;
                    int i2 = (int) (f2 - f9);
                    o1.setBounds((int) ((bm.M(26.0f) + f) - f9), i2, ((int) ((bm.M(26.0f) + f) - f9)) + M5, M5 + i2);
                    o1.draw(canvas3);
                } else {
                    int i3 = this.X8;
                    if (i3 == 2131232128) {
                        cd9 p1 = p1();
                        int M6 = bm.M(28.0f);
                        float f10 = M6 / 2.0f;
                        int i4 = (int) (f2 - f10);
                        p1.setBounds((int) ((bm.M(26.0f) + f) - f10), i4, ((int) ((bm.M(26.0f) + f) - f10)) + M6, M6 + i4);
                        p1.draw(canvas3);
                    } else {
                        if (i3 == 2131232356) {
                            drawable = this.T1;
                        } else if (i3 == 2131232117) {
                            drawable = this.L1;
                        } else {
                            drawable = this.U1;
                        }
                        o0(canvas3, drawable, f + bm.M(26.0f), f2, bm.M(20.0f), 1.0f);
                        canvas2 = canvas3;
                    }
                }
            }
            canvas2 = canvas3;
        } else {
            canvas2 = canvas;
            cd9 q1 = q1();
            int M7 = bm.M(27.0f);
            float f11 = M7 / 2.0f;
            int i5 = (int) (f2 - f11);
            q1.setBounds((int) ((bm.M(26.0f) + f) - f11), i5, ((int) ((bm.M(26.0f) + f) - f11)) + M7, M7 + i5);
            q1.draw(canvas2);
        }
        TextPaint textPaint = this.D1;
        textPaint.setColor(-1);
        float f12 = this.t1;
        if (f12 <= 0.0f) {
            f12 = bm.M(15.0f);
        }
        textPaint.setTextSize(f12);
        String str = this.V8;
        float M8 = f + bm.M(48.0f);
        float M10 = bm.M(5.0f) + f2;
        int indexOf = str.indexOf(10);
        if (indexOf >= 0) {
            canvas.drawText(str, 0, indexOf, M8, M10 - bm.M(9.0f), (Paint) textPaint);
            canvas.drawText(str, indexOf + 1, str.length(), M8, M10 + bm.M(9.0f), (Paint) textPaint);
            return;
        }
        Canvas canvas4 = canvas2;
        if (!s0(str)) {
            canvas4.drawText(str, M8, M10, textPaint);
            return;
        }
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = this.A2;
        textPaint2.setTextSize(textSize);
        textPaint2.setColor(textPaint.getColor());
        canvas4.drawText(this.x2, M8, M10, textPaint);
        float measureText = textPaint.measureText(this.x2) + M8;
        canvas4.drawText(this.y2, measureText, M10, textPaint2);
        canvas4.drawText(this.z2, textPaint2.measureText(this.y2) + measureText, M10, textPaint);
    }

    public final void Q0() {
        int i = this.s9;
        if (i >= 0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.z9[i] = X0(i, currentAnimationTimeMillis);
            this.y9[i] = currentAnimationTimeMillis;
            invalidate();
        }
        this.s9 = -1;
    }

    public final void R(android.graphics.Canvas r30, int r31, long r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.R(android.graphics.Canvas, int, long):void");
    }

    public final void R0() {
        float f = this.f0;
        if (f == 0.0f && this.g0 == 0.0f) {
            return;
        }
        this.j0 = f;
        this.k0 = this.g0;
        this.a0 = AnimationUtils.currentAnimationTimeMillis();
        this.V = true;
    }

    public final void S0() {
        int i = this.W7;
        if (i >= 0 && this.Y7 < this.X7) {
            this.Z7 = j1(i);
            this.Y7 = AnimationUtils.currentAnimationTimeMillis();
            invalidate();
        }
    }

    public final float T(float f) {
        float f2;
        if (this.R4 >= 1.0f) {
            return 1.0f;
        }
        if (this.U4) {
            f2 = 0.85f;
        } else {
            f2 = 0.92f;
        }
        return bm.V1(f2, 1.0f, f);
    }

    public final android.graphics.Bitmap T0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.T0():android.graphics.Bitmap");
    }

    public final Drawable U(String str) {
        HashMap hashMap = this.K;
        Drawable drawable = (Drawable) hashMap.get(str);
        if (drawable == null) {
            drawable = sy3.g(str);
            if (drawable == null) {
                drawable = sy3.g(str.replace("️", ""));
            }
            if (drawable != null) {
                hashMap.put(str, drawable);
            }
        }
        return drawable;
    }

    public final void U0(String str) {
        boolean z;
        if (this.w0) {
            int M = bm.M(12.0f) + bm.M(8.0f);
            this.v2 = this.M0.c() + bm.M(2.0f) + M + bm.M(11.0f);
            this.w0 = false;
            this.B0 = false;
            if (this.C0 * this.H0 > 0.001f) {
                z = true;
            } else {
                z = false;
            }
            this.u2 = z;
            this.s2 = AnimationUtils.currentAnimationTimeMillis();
            this.D0 = this.C0;
            this.E0 = 0.0f;
            this.F0 = System.currentTimeMillis();
            s99 s99Var = this.u0;
            if (s99Var != null) {
                i1(s99Var);
            }
            t1(true);
            if (str != null) {
                d1(0, str, null);
            }
            i0();
            this.e = null;
            this.v0 = null;
            en4 en4Var = this.c;
            if (en4Var != null) {
                en4Var.V(0);
            }
        }
    }

    public final Bitmap V(qm qmVar) {
        Bitmap m;
        hm hmVar = qmVar.k;
        if (hmVar != null) {
            cd9 x = hmVar.x();
            if (x != null) {
                if (!this.V2) {
                    x.R(0L);
                }
                if (x.q()) {
                    if (x.R != null) {
                        return x.R;
                    }
                    if (x.S == null) {
                        return null;
                    }
                    return x.S;
                }
            } else {
                fn l = hmVar.l();
                if (l != null) {
                    if (!this.V2) {
                        l.D(System.currentTimeMillis());
                    }
                    if (l.s()) {
                        return l.m();
                    }
                } else if (hmVar.B() && hmVar.D() && (m = hmVar.m()) != null && !m.isRecycled()) {
                    return m;
                }
            }
        }
        return null;
    }

    public final float V0() {
        if (this.h1 < 0.5f) {
            return 1.0f;
        }
        return Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - this.K2)) / 420.0f);
    }

    public final defpackage.eb9 W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.W():eb9");
    }

    public final void X(eb9 eb9Var) {
        TLRPC.Document document;
        if (eb9Var != null && !eb9Var.G && eb9Var.a == 2 && eb9Var.F == null && (document = eb9Var.A) != null) {
            eb9Var.F = new fa9(this.b, document, eb9Var.B, bm.M(48.0f), new w85(this, eb9Var, (byte) 29));
        }
    }

    public final float X0(int i, long j) {
        return 1.0f - ((1.0f - this.A9[i]) * ((float) Math.exp(((float) (-(j - this.x9[i]))) / 90.0f)));
    }

    public final boolean Y(Bitmap bitmap) {
        float[] fArr = svd.b;
        float f = fArr[36];
        float f2 = fArr[38];
        float f3 = fArr[24];
        if (this.T3 != null && this.U3 == bitmap && f == this.V3 && f2 == this.W3 && f3 == this.X3) {
            return true;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return false;
        }
        this.U3 = bitmap;
        this.V3 = f;
        this.W3 = f2;
        this.X3 = f3;
        Bitmap bitmap2 = this.T3;
        if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || this.T3.getHeight() != bitmap.getHeight()) {
            this.T3 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        }
        this.T3.eraseColor(0);
        Canvas canvas = new Canvas(this.T3);
        double radians = Math.toRadians(f3);
        float f4 = (float) (-Math.cos(radians));
        float f5 = (float) (-Math.sin(radians));
        float O = bm.O(f);
        float O2 = bm.O(f2);
        float f6 = f4 * O2;
        float f7 = O2 * f5;
        canvas.drawBitmap(bitmap, f6, f7, (Paint) null);
        canvas.drawBitmap(bitmap, f6 - (f4 * O), f7 - (f5 * O), this.Y3);
        return true;
    }

    public final void Y0(fb9 fb9Var, float f, float f2) {
        if (fb9Var != null) {
            this.c7 = W0(fb9Var.c);
        }
        if (this.h2) {
            if (this.r != null) {
                this.r = null;
            }
            this.n = fb9Var;
            this.s = 1.0f;
            invalidate();
            return;
        }
        this.r = this.n;
        this.n = fb9Var;
        this.s = 0.0f;
        this.w = System.currentTimeMillis();
        this.x = f;
        this.y = f2;
        this.r0++;
        i0();
        invalidate();
    }

    public final void Z(eb9 eb9Var) {
        qm qmVar;
        hm hmVar;
        if (eb9Var != null && eb9Var.e == null && (qmVar = eb9Var.c) != null) {
            fa9 fa9Var = eb9Var.F;
            if ((fa9Var == null || fa9Var.h) && (hmVar = qmVar.k) != null && hmVar.B() && hmVar.D()) {
                int M = bm.M(48.0f);
                Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                eb9Var.c.setBounds(0, 0, M, M);
                eb9Var.c.setColorFilter(null);
                eb9Var.c.setAlpha(255);
                hmVar.i1 = 1.0f;
                eb9Var.c.draw(canvas);
                E0(eb9Var, createBitmap);
            }
        }
    }

    public final String a0() {
        String M0 = wi6.M0(2131746071, null);
        if (!M0.equals(this.w2)) {
            this.w2 = M0;
            Matcher matcher = Pattern.compile("\\d+").matcher(M0);
            if (matcher.find()) {
                this.x2 = M0.substring(0, matcher.start());
                this.y2 = matcher.group();
                this.z2 = M0.substring(matcher.end());
            } else {
                this.x2 = M0;
                this.z2 = "";
                this.y2 = "";
            }
        }
        return this.w2;
    }

    public final float a1() {
        return (getHeight() - this.w3) - bm.M(10.0f);
    }

    public final float b(double d) {
        float f = this.B4;
        double sin = Math.sin((f * 78.233d) + (((f * 17.31d) + d) * 12.9898d)) * 43758.5453d;
        return ((float) (sin - Math.floor(sin))) * 300.0f;
    }

    public final float b1() {
        float M;
        float max = Math.max(bm.M(160.0f), a1() - ((((l() + (bm.M(51.0f) + this.v3)) + bm.M(24.0f)) + bm.M(11.0f)) + bm.M(13.0f)));
        if (this.i1 == 2 && this.y1) {
            ArrayList arrayList = this.w1;
            if (arrayList.size() <= 3) {
                float width = ((getWidth() - (bm.M(10.0f) << 1)) - bm.M(8.0f)) / 3.0f;
                if (arrayList.isEmpty()) {
                    M = bm.M(286.0f);
                } else {
                    M = bm.M(8.0f) + width;
                }
                max = Math.min(max, M);
            }
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f = this.R2;
        if (f >= 0.0f && this.g1 >= 0.01f) {
            if (f != max) {
                long min = Math.min(64L, Math.max(0L, currentAnimationTimeMillis - this.S2));
                float f2 = this.R2;
                float z = ho4.z(1.0f, (float) Math.exp(((float) (-min)) / 140.0f), max - f2, f2);
                this.R2 = z;
                if (Math.abs(max - z) < 0.5f) {
                    this.R2 = max;
                } else {
                    invalidate();
                }
            }
        } else {
            this.R2 = max;
        }
        this.S2 = currentAnimationTimeMillis;
        return this.R2;
    }

    public final void c() {
        fb9 fb9Var;
        Runnable runnable = this.f2;
        if (runnable != null) {
            runnable.run();
        }
        if (!this.g2 && !this.J.isEmpty() && (fb9Var = this.n) != null && (fb9Var.a != 0 || this.G.a == 2)) {
            this.U7 = AnimationUtils.currentAnimationTimeMillis();
            this.R7 = -1;
            this.P7 = 0.0f;
            setSceneFromCard(t(this.N7));
        }
        setPattern(W());
        if (!this.h2) {
            this.s0 = AnimationUtils.currentAnimationTimeMillis();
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
        if (!this.A3) {
            return 0.0f;
        }
        float f9 = i;
        float f10 = f - (f9 / 2.0f);
        float f11 = this.J3;
        float f12 = i2;
        float f13 = f2 - (f12 / 2.0f);
        float f14 = (this.K3 * f13) + (f10 * f11);
        float f15 = 1.0f;
        float max = Math.max(1.0f, ((Math.abs(this.K3) * f12) + (Math.abs(f11) * f9)) / 2.0f);
        float[] fArr = svd.b;
        float f16 = fArr[19] / 100.0f;
        if (f16 > 0.0f) {
            float f17 = this.K3;
            float max2 = ((f13 * this.J3) + (f10 * (-f17))) / Math.max(1.0f, ((Math.abs(this.J3) * f12) + (Math.abs(f17) * f9)) / 2.0f);
            f14 -= ((f16 * f9) * max2) * max2;
        }
        float f18 = (f14 - this.y3) / this.z3;
        float f19 = fArr[20] / 100.0f;
        if (f19 > 0.0f) {
            f18 += (((((float) Math.asin(j47.d(f14, max, 1.0f, -1.0f))) - Math.max(-2.1991148f, Math.min(2.1991148f, (this.y3 / max) * 1.5707964f))) / ((this.z3 / max) * 1.5707964f)) - f18) * f19;
            f3 = j47.z(1.0f, (float) Math.cos(Math.max(-1.5707964f, Math.min(1.5707964f, asin))), (f19 * fArr[31]) / 100.0f, 1.0f);
        } else {
            f3 = 1.0f;
        }
        this.p4 = f18;
        float f20 = this.G3;
        this.q4 = f20 * f3;
        float f21 = fArr[34] / 100.0f;
        int i4 = (f18 > 4.0f ? 1 : (f18 == 4.0f ? 0 : -1));
        if ((i4 > 0 || f18 < -4.0f) && f21 <= 0.0f) {
            this.n4 = 0.0f;
            return 0.0f;
        }
        float f22 = fArr[32];
        float f23 = f18 / fArr[29];
        eb9 eb9Var = this.G;
        if (eb9Var != null && eb9Var.a == 1) {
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
        this.n4 = f7;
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
        return this.G3 * f5 * f26;
    }

    public final void d(int i) {
        boolean z = true;
        this.g2 = true;
        if (this.G.a == 0) {
            z = false;
        }
        this.J.clear();
        this.P7 = 0.0f;
        this.N7 = i;
        fb9 fb9Var = this.n;
        if (fb9Var == null || fb9Var.a != 0 || fb9Var.f != i) {
            setSceneFromCard(t(i));
        }
        if (z) {
            setPattern(new eb9());
        }
        Runnable runnable = this.f2;
        if (runnable != null) {
            runnable.run();
        }
        this.g2 = false;
    }

    public final void d1(int i, String str, String str2) {
        int i2;
        long currentTimeMillis = 0 - System.currentTimeMillis();
        if (currentTimeMillis > 0) {
            postDelayed(new cb6(this, i, str, str2, (byte) 22), currentTimeMillis);
            return;
        }
        this.o1 = i;
        this.n1 = str;
        this.p1 = str2;
        long currentTimeMillis2 = System.currentTimeMillis();
        if (str2 != null) {
            i2 = 4000;
        } else {
            i2 = 2800;
        }
        this.v1 = currentTimeMillis2 + i2;
        invalidate();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        String str;
        int i2 = -1;
        if (z && we0.h != null) {
            int i3 = 0;
            while (true) {
                int[] iArr = we0.h;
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
            i2 = G9;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            this.g2 = true;
            this.N7 = i2;
            fb9 fb9Var = this.n;
            if (fb9Var == null || fb9Var.a != 0 || fb9Var.f != i2) {
                setSceneFromCard(t(i2));
            }
            this.P7 = 0.0f;
            ArrayList arrayList2 = this.J;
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
                    String n = j47.n(j, "c:");
                    HashMap hashMap = this.K;
                    if (!hashMap.containsKey(n)) {
                        qm m = qm.m(this.b, j, null, 2);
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
                        this.e2.put(str, str2);
                        if (!arrayList2.contains(str)) {
                            arrayList2.add(str);
                        }
                    }
                }
            }
            c();
            this.g2 = false;
            return;
        }
        d(i2);
    }

    public final void e0(int[] iArr, int i) {
        iArr[0] = -7829368;
        iArr[1] = -11184811;
        iArr[2] = -13421773;
        ArrayList<TL_stars.StarGiftAttribute> arrayList = ((TL_stars.TL_starGiftUnique) this.w1.get(i)).attributes;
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
        float z = ho4.z(f2, f, 1.0f - ((float) Math.pow(1.0f - f3, this.Z2)), f);
        if (Math.abs(f2 - z) < 0.002f) {
            return f2;
        }
        return z;
    }

    public final int f0() {
        int size = this.w1.size();
        if (!this.y1 || size <= 0 || size >= 3) {
            return 3;
        }
        return size;
    }

    public final qm g0(long j, TLRPC.Document document) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.K7;
        qm qmVar = (qm) hashMap.get(valueOf);
        if (qmVar == null) {
            qm l = qm.l(this.b, 24, document);
            l.b(this);
            hashMap.put(Long.valueOf(j), l);
            return l;
        }
        return qmVar;
    }

    public String getCurrentLink() {
        String str;
        if (this.w0 && (str = this.e) != null && this.v0 != null) {
            return str;
        }
        if (this.u0 != null) {
            return this.d;
        }
        return null;
    }

    public ArrayList<TLRPC.Reaction> getPickedEmoji() {
        ArrayList<TLRPC.Reaction> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.J;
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
                String str2 = (String) this.e2.get(str);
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
        fb9 fb9Var = this.n;
        if (fb9Var != null && fb9Var.a == 0) {
            return fb9Var.f;
        }
        return -1;
    }

    public TL_stars.TL_starGiftUnique getThemeGift() {
        int i;
        eb9 eb9Var = this.G;
        if (eb9Var.a == 2 && (i = eb9Var.q) >= 0) {
            ArrayList arrayList = this.w1;
            if (i < arrayList.size()) {
                return (TL_stars.TL_starGiftUnique) arrayList.get(this.G.q);
            }
            return null;
        }
        return null;
    }

    public long getThemeGiftSavedId() {
        Long l;
        TL_stars.TL_starGiftUnique themeGift = getThemeGift();
        if (themeGift != null) {
            l = (Long) this.z1.get(Long.valueOf(themeGift.id));
        } else {
            l = null;
        }
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final boolean h0() {
        if (this.y1 && this.w1.isEmpty()) {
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

    public final void i1(s99 s99Var) {
        t99 t99Var = this.t0;
        if (t99Var.q == 2 && t99Var.o < 1.0f) {
            t99Var.m = s99Var;
            invalidate();
            return;
        }
        postDelayed(new d09(this, s99Var, (byte) 24), 40L);
    }

    public final boolean j0(Canvas canvas) {
        if (i()) {
            if ((this.T4 || this.b2) && canvas.isHardwareAccelerated() && fz.p(this.J1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final float j1(int i) {
        if (i != this.W7) {
            return 1.0f;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        long j = this.Y7;
        long j2 = this.X7;
        if (j < j2) {
            float l = 1.0f - Utilities.l(((float) (currentAnimationTimeMillis - j2)) / 110.0f);
            return 1.0f - ((1.0f - (l * l)) * 0.08f);
        }
        double g1 = g1(((float) (currentAnimationTimeMillis - j)) / 1000.0f, 0.6d, 0.28d);
        if (currentAnimationTimeMillis - this.Y7 > 900) {
            this.W7 = -1;
            return 1.0f;
        }
        float f = this.Z7;
        return ((1.0f - f) * ((float) g1)) + f;
    }

    public final float l() {
        return bm.V1(1.07f, 1.0f, this.E2) * getWidth() * 0.745f;
    }

    public final void l0() {
        if (this.V8 == null) {
            this.v1 = 0L;
            return;
        }
        this.v1 = 0L;
        if (this.O8) {
            this.O8 = false;
            this.N8 = AnimationUtils.currentAnimationTimeMillis();
        }
        this.W8 = true;
        invalidate();
    }

    public final gb9 l1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        Long valueOf = Long.valueOf(tL_starGiftUnique.id);
        HashMap hashMap = this.L7;
        gb9 gb9Var = (gb9) hashMap.get(valueOf);
        gb9 gb9Var2 = gb9Var;
        if (gb9Var == null) {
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
                om omVar = new om(bm.M(28.0f), this);
                obj.a = omVar;
                omVar.i(document, false);
                obj.a.a();
                obj.b = document.id;
            }
            hashMap.put(Long.valueOf(tL_starGiftUnique.id), obj);
            gb9Var2 = obj;
        }
        return gb9Var2;
    }

    public final float m() {
        float max = ((1.0f - Math.max(this.L2, this.E2)) * bm.M(16.0f)) + (((getHeight() * 0.468f) - (l() / 2.0f)) - bm.M(15.0f));
        float a1 = (((a1() - b1()) - bm.M(13.0f)) - (bm.M(35.0f) * Math.max(this.L2, this.E2))) - l();
        return bm.V1(max, Math.max(bm.M(51.0f) + this.v3, Math.min(max, a1)), this.g1);
    }

    public final PorterDuffColorFilter m1(int i) {
        SparseArray sparseArray = this.f7;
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
        if (this.X8 == 2131232356 && (str = this.V8) != null && !s0(str)) {
            return true;
        }
        return false;
    }

    public final boolean n0(float f, float f2) {
        if (this.q1 != null && this.O8) {
            RectF rectF = this.M8;
            if (!rectF.isEmpty()) {
                float f3 = rectF.right;
                TextPaint textPaint = this.A2;
                textPaint.setTextSize(bm.M(15.0f));
                RectF rectF2 = this.r1;
                rectF2.set((f3 - textPaint.measureText(this.q1)) - bm.M(28.0f), rectF.top - bm.M(6.0f), rectF.right + bm.M(6.0f), rectF.bottom + bm.M(6.0f));
                return rectF2.contains(f, f2);
            }
            return false;
        }
        return false;
    }

    public final float o() {
        return l() + m() + bm.M(24.0f);
    }

    public final void o0(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        drawable.setColorFilter(m1(-1));
        drawable.setAlpha((int) (f4 * 255.0f));
        float f5 = f3 / 2.0f;
        drawable.setBounds((int) (f - f5), (int) (f2 - f5), (int) (f + f5), (int) (f2 + f5));
        drawable.draw(canvas);
    }

    public final cd9 o1() {
        if (this.a9 == null) {
            cd9 cd9Var = new cd9(2131623990, bm.M(28.0f), bm.M(28.0f));
            this.a9 = cd9Var;
            cd9Var.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.2126f, 0.7152f, 0.0722f, 1.0f, -255.0f}));
            this.a9.G(0);
            this.a9.N(this);
            this.a9.F(true);
        }
        return this.a9;
    }

    @Override
    public final void onAttachedToWindow() {
        Sensor sensor;
        super.onAttachedToWindow();
        K0();
        int i = this.z6;
        SparseIntArray sparseIntArray = this.y6;
        if (i != 1) {
            sparseIntArray.clear();
            this.z6 = 1;
        }
        int i2 = 0;
        while (true) {
            int[] iArr = we0.b;
            if (i2 >= iArr.length) {
                break;
            }
            ?? obj = new Object();
            int i3 = iArr[i2] | (-16777216);
            obj.b = i3;
            obj.c = we0.c[i2] | (-16777216);
            obj.h = Z0(i3);
            if (sparseIntArray.indexOfKey(obj.b) < 0) {
                sparseIntArray.put(obj.b, u(obj));
            }
            i2++;
        }
        xw7.f(this.b).b(this.l2, xw7.M3);
        y0();
        SensorManager sensorManager = (SensorManager) getContext().getSystemService("sensor");
        this.O6 = sensorManager;
        if (sensorManager != null) {
            sensor = sensorManager.getDefaultSensor(9);
        } else {
            sensor = null;
        }
        if (sensor != null) {
            this.O6.registerListener(this.P6, sensor, 1);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.b).n(this.l2, xw7.M3);
        removeCallbacks(this.m2);
        SensorManager sensorManager = this.O6;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.P6);
        }
        this.M6 = false;
        this.s9 = -1;
        Arrays.fill(this.y9, 0L);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int top;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = bm.m;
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
        this.v3 = Math.max(Math.max(0, i5 - top), (bm.M(20.0f) + bm.M(9.0f)) - (a.getCurrentActionBarHeight() / 2));
        int height = getRootView().getHeight();
        View view2 = this;
        int i7 = 0;
        while (true) {
            int top2 = view2.getTop() + i7;
            if (!(view2.getParent() instanceof View)) {
                this.w3 = o40.d(20.0f, bm.M(22.0f), Math.max(0, bm.n - (height - (getHeight() + top2))));
                return;
            }
            view2 = (View) view2.getParent();
            i7 = top2 - view2.getScrollY();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i > 0 && i2 > 0) {
            float M = bm.M(12.0f);
            int ceil = ((int) Math.ceil(i / M)) + 1;
            int ceil2 = ((int) Math.ceil(i2 / M)) + 1;
            Bitmap bitmap = this.B3;
            if (bitmap == null || bitmap.getWidth() != ceil || this.B3.getHeight() != ceil2) {
                this.B3 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                this.C3 = new int[ceil * ceil2];
            }
        }
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(float f, float f2, float f3) {
        int i;
        float M;
        float nextFloat;
        float f4;
        float h;
        int i2 = this.d1;
        if (i2 >= 320) {
            return;
        }
        this.d1 = i2 + 1;
        Random random = this.f1;
        float nextFloat2 = random.nextFloat();
        if (nextFloat2 < 0.65f) {
            i = 0;
        } else if (nextFloat2 < 0.9f) {
            i = 1;
        } else {
            i = 2;
        }
        byte[] bArr = this.b1;
        bArr[i2] = (byte) i;
        this.c1[i2] = false;
        this.N0[i2] = ((random.nextFloat() - 0.5f) * bm.M(4.0f)) + f;
        this.O0[i2] = f2;
        byte b = bArr[i2];
        if (b == 0) {
            M = bm.M(1.4f);
            nextFloat = random.nextFloat();
            f4 = 1.6f;
        } else if (b == 1) {
            h = xr1.h(0.7f, random.nextFloat(), bm.O(0.7f));
            this.T0[i2] = h;
            this.P0[i2] = (random.nextFloat() * bm.M(80.0f)) + (-bm.M(30.0f));
            this.Q0[i2] = (-bm.M(50.0f)) - (random.nextFloat() * bm.M(100.0f));
            this.R0[i2] = Math.max(0.05f, Math.min((random.nextFloat() * 0.2f) + 0.3f, f3));
            this.S0[i2] = 0.0f;
            this.U0[i2] = random.nextFloat() * 90.0f;
            this.V0[i2] = (random.nextFloat() - 0.5f) * 1080.0f;
        } else {
            M = bm.M(3.0f);
            nextFloat = random.nextFloat();
            f4 = 1.5f;
        }
        h = (nextFloat * bm.M(f4)) + M;
        this.T0[i2] = h;
        this.P0[i2] = (random.nextFloat() * bm.M(80.0f)) + (-bm.M(30.0f));
        this.Q0[i2] = (-bm.M(50.0f)) - (random.nextFloat() * bm.M(100.0f));
        this.R0[i2] = Math.max(0.05f, Math.min((random.nextFloat() * 0.2f) + 0.3f, f3));
        this.S0[i2] = 0.0f;
        this.U0[i2] = random.nextFloat() * 90.0f;
        this.V0[i2] = (random.nextFloat() - 0.5f) * 1080.0f;
    }

    public final cd9 p1() {
        if (this.b9 == null) {
            cd9 cd9Var = new cd9(2131624058, bm.M(28.0f), bm.M(28.0f));
            this.b9 = cd9Var;
            cd9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            this.b9.G(0);
            this.b9.N(this);
            this.b9.F(true);
        }
        return this.b9;
    }

    public final void q(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z, boolean z2) {
        float f9;
        int i = this.d1;
        if (i >= 320) {
            return;
        }
        this.d1 = i + 1;
        this.b1[i] = z ? (byte) 1 : (byte) 0;
        this.c1[i] = true;
        this.N0[i] = f;
        this.O0[i] = f2;
        this.P0[i] = f3;
        this.Q0[i] = f4;
        this.W0[i] = f;
        this.X0[i] = f2;
        this.Y0[i] = f5;
        Random random = this.f1;
        if (z2) {
            f9 = vu8.f(random, 3.0f, 4.0f);
        } else {
            f9 = 0.0f;
        }
        this.Z0[i] = f9;
        this.a1[i] = random.nextFloat() * 6.2832f;
        this.T0[i] = f6;
        this.R0[i] = f7;
        this.S0[i] = 0.0f;
        this.U0[i] = f8;
        this.V0[i] = 0.0f;
    }

    public final cd9 q1() {
        if (this.Z8 == null) {
            cd9 cd9Var = new cd9(2131624215, bm.M(27.0f), bm.M(27.0f));
            this.Z8 = cd9Var;
            cd9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            this.Z8.G(0);
            this.Z8.N(this);
            this.Z8.F(true);
        }
        return this.Z8;
    }

    public final float r1(String str) {
        int indexOf = str.indexOf(10);
        TextPaint textPaint = this.D1;
        if (indexOf >= 0) {
            return Math.max(textPaint.measureText(str, 0, indexOf), textPaint.measureText(str, indexOf + 1, str.length()));
        }
        if (!s0(str)) {
            return textPaint.measureText(str);
        }
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = this.A2;
        textPaint2.setTextSize(textSize);
        float measureText = textPaint.measureText(this.x2);
        return textPaint.measureText(this.z2) + textPaint2.measureText(this.y2) + measureText;
    }

    public final boolean s0(String str) {
        if (str != null && str.equals(this.w2)) {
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
        this.L0 = z;
        String str2 = "";
        if (i <= 0) {
            str = "";
        } else {
            str = wi6.a0(null, null, 2131746073, wi6.E(j, ','));
        }
        int indexOf = str.indexOf(9733);
        if (indexOf >= 0) {
            str2 = str.substring(0, indexOf);
        }
        this.J0 = str2;
        if (indexOf >= 0) {
            str = str.substring(indexOf + 1);
        }
        this.K0 = str;
        if (!this.L0 && this.w0) {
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
            this.v0 = null;
            return;
        }
        Utilities.e.b(new zp3(str, new ya9(this, str, (byte) 1)));
    }

    public void setGiftsOwner(long j) {
        if (this.x1 == j) {
            return;
        }
        this.x1 = j;
        r8b r8bVar = this.k2;
        if (r8bVar != null) {
            r8bVar.f();
        }
        r8b r8bVar2 = new r8b(this.b, j, false);
        this.k2 = r8bVar2;
        r8bVar2.g = 776;
        r8bVar2.e = true;
        r8bVar2.k(true);
        y0();
    }

    public void setImmediateOnOpen(boolean z) {
        this.b2 = z;
    }

    public void setInstantTheme(boolean z) {
        this.h2 = z;
    }

    public void setLinkExpires(long j) {
        long j2 = this.I2;
        if (j2 == j) {
            return;
        }
        if (j2 != 0 && j != 0) {
            i0();
        }
        this.I2 = j;
        this.P2 = -1L;
        invalidate();
    }

    public void setOnPicksChanged(Runnable runnable) {
        this.f2 = runnable;
    }

    public void setReveal(float f) {
        float f2;
        boolean z;
        float round;
        int i;
        float sin;
        this.R4 = f;
        float f3 = 1.0f;
        if (this.U4) {
            double d = f * 0.86d;
            if (f >= 1.0f) {
                sin = 1.0f;
            } else {
                double d2 = 4.417382225408931d * d;
                sin = (float) (1.0d - (((Math.sin(d2) * 2.0647416048350564d) + Math.cos(d2)) * Math.exp((-9.120752865260691d) * d)));
            }
            float l = Utilities.l((f - 0.85f) / 0.15f);
            f2 = ho4.z(1.0f, sin, m0c.B(l, 2.0f, 3.0f, l * l), sin);
        } else {
            float f4 = 1.0f - f;
            f2 = 1.0f - (f4 * f4);
        }
        this.V4 = f2;
        int i2 = 0;
        if (f < 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.T4 = true;
            round = 0.0f;
        } else {
            round = Math.round((1.0f - f2) * bm.M(64.0f));
        }
        setTranslationY(round);
        if (z) {
            if (this.U4) {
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
            this.r3 = -1.0f;
        }
        if (z && this.U4) {
            f5 = Utilities.l(f2);
        }
        this.t0.D = f5;
        if (z) {
            i2 = 2;
        }
        if (getLayerType() != i2) {
            setLayerType(i2, null);
        }
        invalidate();
    }

    public void setRevealOpening(boolean z) {
        this.U4 = z;
    }

    public void setScanHidden(boolean z) {
        if (this.m7 != z) {
            this.m7 = z;
            invalidate();
        }
    }

    public void setTemporaryLink(boolean z) {
        float f;
        if (this.D2 == z) {
            return;
        }
        this.D2 = z;
        if (!this.J2) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.G2 = f;
            this.E2 = f;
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
        this.z0 = z;
    }

    public final int t0() {
        int i;
        int i2 = this.z6;
        SparseIntArray sparseIntArray = this.y6;
        if (i2 != 1) {
            sparseIntArray.clear();
            this.z6 = 1;
        }
        fb9 fb9Var = this.n;
        if (fb9Var != null) {
            i = fb9Var.b;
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
        if (this.w0) {
            if (!this.x0) {
                str = wi6.M0(2131746082, null) + " · " + wi6.M0(2131746075, null);
                this.C2 = -1;
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                if (this.B0) {
                    max = 60000;
                } else {
                    max = Math.max(0L, this.A0 - currentTimeMillis);
                }
                int ceil = (int) Math.ceil(max / 1000.0d);
                if (ceil != this.C2 || this.B2 == null) {
                    this.C2 = ceil;
                    str = wi6.M0(2131746082, null) + " · " + wi6.a0(null, null, 2131746083, String.format(Locale.US, "%d:%02d", Integer.valueOf(ceil / 60), Integer.valueOf(ceil % 60)));
                } else {
                    return;
                }
            }
            if (!str.equals(this.B2)) {
                this.B2 = str;
                this.M0.t(str, z, true);
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        cd9 cd9Var;
        if ((drawable instanceof RippleDrawable) || drawable == this.M0 || drawable == this.Z1 || (((cd9Var = this.m8) != null && drawable == cd9Var) || super.verifyDrawable(drawable))) {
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
        return (((1.0f - ((float) Math.pow(1.0f - Utilities.l(((float) Math.hypot(f - this.x, f2 - this.y)) / (((float) Math.hypot(max, Math.max(f4, i2 - f4))) + bm.M(60.0f))), 0.4166666567325592d))) * 600.0f) / 1000.0f) - 0.03f;
    }

    public final void y(Canvas canvas, Bitmap bitmap) {
        float f = this.h3;
        float f2 = (-f) / 2.0f;
        float width = (bitmap.getWidth() - 0.5f) * f;
        float height = (bitmap.getHeight() - 0.5f) * f;
        RectF rectF = this.g3;
        rectF.set(f2, f2, width, height);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, this.d3);
    }

    public final void y0() {
        long j;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        int i;
        r8b r8bVar = this.k2;
        if (r8bVar == null) {
            return;
        }
        eb9 eb9Var = this.G;
        byte b = eb9Var.a;
        ArrayList arrayList = this.w1;
        if (b == 2 && (i = eb9Var.q) >= 0 && i < arrayList.size()) {
            j = ((TL_stars.TL_starGiftUnique) arrayList.get(this.G.q)).id;
        } else {
            j = 0;
        }
        if (j != 0) {
            tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(this.G.q);
        } else {
            tL_starGiftUnique = null;
        }
        arrayList.clear();
        HashMap hashMap = this.z1;
        hashMap.clear();
        ArrayList arrayList2 = r8bVar.l;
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
            this.G.q = i2;
            this.M7 = i2;
        }
        boolean z = r8bVar.j;
        this.y1 = z;
        if (!z && !r8bVar.i) {
            r8bVar.a();
        }
        if (!arrayList.isEmpty() && !this.n2) {
            this.n2 = true;
            ab9 ab9Var = this.m2;
            removeCallbacks(ab9Var);
            postDelayed(ab9Var, 900L);
        }
        invalidate();
    }

    public final void z(android.graphics.Canvas r45, int r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.z(android.graphics.Canvas, int, int):void");
    }

    public final float z0() {
        float f;
        int f0;
        int M;
        int M2;
        float f2;
        float width = (getWidth() - (bm.M(10.0f) << 1)) - bm.M(8.0f);
        int i = this.i1;
        if (i == 0) {
            f = width / 6.0f;
            f0 = (we0.b.length + 5) / 6;
            M = bm.M(4.0f) - bm.M(32.0f);
            M2 = bm.M(4.0f);
        } else {
            if (i == 1) {
                f = width / 6.0f;
                f2 = 0.0f;
            } else if (h0()) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = width / 3.0f;
                f0 = ((f0() + this.w1.size()) - 1) / f0();
                M = bm.M(4.0f) - bm.M(32.0f);
                M2 = bm.M(4.0f);
            }
            f0 = 0;
            return Math.max(0.0f, (((f0 * f) + f2) + bm.M(32.0f)) - b1());
        }
        f2 = M2 + M;
        return Math.max(0.0f, (((f0 * f) + f2) + bm.M(32.0f)) - b1());
    }
}
