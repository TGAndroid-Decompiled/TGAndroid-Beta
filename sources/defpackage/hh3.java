package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Stack;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class hh3 extends bh0 implements y8b, tue {
    public boolean A0;
    public boolean A1;
    public boolean A2;
    public boolean A3;
    public int A4;
    public boolean B0;
    public a79 B1;
    public int B2;
    public float B3;
    public int B4;
    public boolean C0;
    public boolean C1;
    public int C2;
    public boolean C3;
    public float C4;
    public boolean D0;
    public boolean D1;
    public StaticLayout D2;
    public boolean D3;
    public boolean D4;
    public boolean E0;
    public float E1;
    public boolean E2;
    public boolean E3;
    public ValueAnimator E4;
    public float F0;
    public float F1;
    public float F2;
    public boolean F3;
    public long F4;
    public om0 G0;
    public float G1;
    public boolean G2;
    public int G3;
    public int G4;
    public boolean H;
    public boolean H0;
    public boolean H1;
    public boolean H2;
    public int H3;
    public final jl3 H4;
    public boolean I;
    public final int I0;
    public final a61 I1;
    public Paint I2;
    public int I3;
    public StaticLayout I4;
    public dia J;
    public ch3 J0;
    public final Paint J1;
    public Paint J2;
    public float J3;
    public int J4;
    public byte K;
    public long K0;
    public final RectF K1;
    public boolean K2;
    public boolean K3;
    public int K4;
    public byte L;
    public String L0;
    public ore L1;
    public int L2;
    public boolean L3;
    public int L4;
    public byte M;
    public int M0;
    public boolean M1;
    public int M2;
    public int M3;
    public final eh3 M4;
    public byte N;
    public long N0;
    public ol3 N1;
    public int N2;
    public LayerDrawable N3;
    public final wue N4;
    public final byte O;
    public String O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public final byte P;
    public int P0;
    public int P1;
    public int P2;
    public boolean P3;
    public byte P4;
    public fyb Q;
    public boolean Q0;
    public int Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public boolean R;
    public boolean R0;
    public String R1;
    public StaticLayout R2;
    public int R3;
    public gh3 R4;
    public boolean S;
    public boolean S0;
    public int S1;
    public int S2;
    public int S3;
    public GradientDrawable S4;
    public boolean T;
    public boolean T0;
    public a79 T1;
    public boolean T2;
    public int T3;
    public int T4;
    public boolean U;
    public int U0;
    public int U1;
    public boolean U2;
    public int U3;
    public int U4;
    public Paint V;
    public int V0;
    public boolean V1;
    public boolean V2;
    public boolean V3;
    public Paint V4;
    public Paint W;
    public boolean W0;
    public Paint W1;
    public boolean W2;
    public final zn0 W3;
    public jq8 W4;
    public int X0;
    public final boolean[] X1;
    public int X2;
    public ValueAnimator X3;
    public Drawable X4;
    public int Y0;
    public final ImageReceiver[] Y1;
    public int Y2;
    public ValueAnimator Y3;
    public int Y4;
    public int Z0;
    public final ts9[] Z1;
    public int Z2;
    public float Z3;
    public Drawable Z4;
    public float a0;
    public boolean a1;
    public final boolean[] a2;
    public int a3;
    public float a4;
    public Drawable a5;
    public boolean b0;
    public int b1;
    public final boolean[] b2;
    public int b3;
    public StaticLayout b4;
    public ColorFilter[] b5;
    public boolean c0;
    public boolean c1;
    public final ImageReceiver c2;
    public int c3;
    public StaticLayout c4;
    public int[] c5;
    public TextPaint d0;
    public boolean d1;
    public jd8 d2;
    public int d3;
    public StaticLayout d4;
    public Runnable d5;
    public boolean e;
    public Paint e0;
    public boolean e1;
    public final nd0 e2;
    public int e3;
    public StaticLayout e4;
    public final boolean f;
    public bc1 f0;
    public float f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public dh3 g0;
    public boolean g1;
    public float g2;
    public int g3;
    public boolean g4;
    public float h;
    public boolean h0;
    public boolean h1;
    public final bh3 h2;
    public int h3;
    public boolean h4;
    public boolean i0;
    public z77 i1;
    public e39 i2;
    public StaticLayout i3;
    public int i4;
    public boolean j0;
    public ArrayList j1;
    public s8d j2;
    public StaticLayout j3;
    public int j4;
    public Drawable[] k0;
    public boolean k1;
    public iqb k2;
    public int k3;
    public int k4;
    public float l0;
    public CharSequence l1;
    public TLRPC.EncryptedChat l2;
    public StaticLayout l3;
    public int l4;
    public boolean m0;
    public int m1;
    public CharSequence m2;
    public final Stack m3;
    public StaticLayout m4;
    public boolean n;
    public boolean n0;
    public int n1;
    public int n2;
    public final ArrayList n3;
    public boolean n4;
    public int o0;
    public int o1;
    public boolean o2;
    public final Stack o3;
    public boolean o4;
    public float p0;
    public boolean p1;
    public svb p2;
    public final ArrayList p3;
    public boolean p4;
    public vze q0;
    public boolean q1;
    public final un q2;
    public ln q3;
    public final wb q4;
    public a79 r;
    public Paint r0;
    public float r1;
    public boolean r2;
    public ln r3;
    public final cn r4;
    public int s;
    public Paint s0;
    public float s1;
    public final un s2;
    public ln s3;
    public final cn s4;
    public boolean t0;
    public float t1;
    public long t2;
    public ln t3;
    public byte t4;
    public boolean u0;
    public float u1;
    public cb u2;
    public int u3;
    public boolean u4;
    public boolean v0;
    public int v1;
    public final boolean v2;
    public int v3;
    public final RectF v4;
    public boolean w;
    public sca w0;
    public float w1;
    public boolean w2;
    public StaticLayout w3;
    public rl3 w4;
    public boolean x;
    public final k82 x0;
    public int x1;
    public boolean x2;
    public boolean x3;
    private Path x4;
    public boolean y;
    private Path y0;
    public int y1;
    public boolean y2;
    public int y3;
    public RectF y4;
    public ssa z0;
    public float z1;
    public boolean z2;
    public int z3;
    public int z4;

    public hh3(jl3 jl3Var, Context context, boolean z, int i, wue wueVar) {
        super(context);
        this.f = true;
        this.x = true;
        int i2 = 0;
        this.y = false;
        this.K = (byte) 11;
        this.L = (byte) 72;
        this.M = (byte) 70;
        this.N = (byte) 76;
        this.O = (byte) 3;
        this.P = (byte) 11;
        this.a0 = 42.0f;
        k82 k82Var = new k82(this, (byte) 1);
        this.x0 = k82Var;
        this.C0 = true;
        this.F0 = 0.0f;
        this.g1 = false;
        this.h1 = false;
        this.I1 = new a61(this);
        this.J1 = new Paint(1);
        this.K1 = new RectF();
        this.O1 = false;
        this.X1 = new boolean[3];
        this.Y1 = new ImageReceiver[3];
        this.Z1 = new ts9[3];
        this.a2 = new boolean[3];
        this.b2 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c2 = imageReceiver;
        this.e2 = new nd0((wue) null);
        this.h2 = new bh3((byte) 0);
        t43 t43Var = t43.h;
        this.q2 = new un(this, 0L, 350L, t43Var);
        this.s2 = new un(this, 0L, 350L, t43Var);
        this.m3 = new Stack();
        this.n3 = new ArrayList();
        this.o3 = new Stack();
        this.p3 = new ArrayList();
        this.P3 = true;
        this.W3 = new zn0(320L, this, t43Var);
        this.Z3 = 1.0f;
        this.a4 = 1.0f;
        this.v4 = new RectF();
        this.B4 = -1;
        this.L4 = -1;
        this.M4 = new eh3(this);
        k82Var.I = true;
        this.N4 = wueVar;
        this.H4 = jl3Var;
        ave.Q(context);
        this.y = false;
        this.H = false;
        imageReceiver.o0(pm.M(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i2 < imageReceiverArr.length) {
                imageReceiverArr[i2] = new ImageReceiver(this);
                ImageReceiver imageReceiver2 = this.Y1[i2];
                imageReceiver2.y = true;
                imageReceiver2.o0(pm.M(2.0f));
                this.Y1[i2].C1 = true;
                i2++;
            } else {
                this.v2 = z;
                this.I0 = i;
                wb wbVar = new wb((byte) 12, context, this);
                this.q4 = wbVar;
                addView(wbVar);
                this.r4 = new cn(pm.M(22.0f), wbVar);
                this.s4 = new cn(pm.M(17.0f), this);
                this.c2.C1 = true;
                return;
            }
        }
    }

    public static SpannableStringBuilder K(int i, CharSequence charSequence, CharSequence charSequence2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return spannableStringBuilder;
                    }
                    spannableStringBuilder.append(charSequence);
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append(charSequence2).append((CharSequence) ": ").append(charSequence);
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) "\u2068").append(charSequence).append((CharSequence) "\u2069");
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(charSequence2).append((CharSequence) ": \u2068").append(charSequence).append((CharSequence) "\u2069");
        return spannableStringBuilder;
    }

    private z77 getCaptionMessage() {
        if (this.j1 == null) {
            z77 z77Var = this.i1;
            if (z77Var == null || (z77Var.z == null && !z77.K2(z77Var.k))) {
                return null;
            }
            return this.i1;
        }
        int i = 0;
        z77 z77Var2 = null;
        for (int i2 = 0; i2 < this.j1.size(); i2++) {
            z77 z77Var3 = (z77) this.j1.get(i2);
            if (z77Var3 != null && (z77Var3.z != null || z77.K2(z77Var3.k))) {
                if (!TextUtils.isEmpty(z77Var3.z) || z77.K2(z77Var3.k)) {
                    i++;
                }
                z77Var2 = z77Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return z77Var2;
    }

    private int getCollapsedHeight() {
        byte b;
        byte b2;
        boolean z = this.v2;
        if (!z && !oia.l1) {
            b = this.M;
        } else {
            b = this.N;
        }
        int M = pm.M(b) + 1;
        if (this.T) {
            M += pm.M(20.0f);
        }
        if (O() && ((!z && !oia.l1) || V())) {
            if (V()) {
                b2 = this.P;
            } else {
                b2 = this.O;
            }
            return pm.M(b2) + M;
        }
        return M;
    }

    private Paint getPaintReorderGradient() {
        int u0 = ave.u0(ave.X5, this.N4);
        if (this.U4 != u0 || this.V4 == null) {
            this.U4 = u0;
            if (this.V4 == null) {
                this.V4 = new Paint(1);
            }
            this.V4.setShader(new LinearGradient(0.0f, 0.0f, pm.M(24.0f), 0.0f, new int[]{0, u0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.V4;
    }

    private TextPaint getTimeTextPaint() {
        if (this.K3) {
            if (P()) {
                return ave.G0;
            }
            return ave.H0;
        }
        return ave.F0;
    }

    public int getTopicId() {
        fyb fybVar = this.Q;
        if (fybVar == null) {
            return 0;
        }
        return fybVar.id;
    }

    public static SpannableString l0() {
        SpannableString spannableString = new SpannableString("* ");
        fn2 fn2Var = new fn2(2131232157, 0);
        fn2Var.c(pm.M(20.0f));
        fn2Var.I = pm.M(13.0f);
        fn2Var.r = -pm.M(3.5f);
        spannableString.setSpan(fn2Var, 0, 1, 33);
        return spannableString;
    }

    public final int A() {
        float f;
        if (V() && !this.m0 && !this.e) {
            if (!this.v2 && !oia.l1) {
                f = 91.0f;
            } else {
                f = 86.0f;
            }
            int M = pm.M(f);
            if (this.w2) {
                M++;
            }
            if (O()) {
                return pm.M(this.P) + M;
            }
            return M;
        }
        return getCollapsedHeight();
    }

    public final void B(int i, int i2) {
        this.C4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.E4 = ofFloat;
        ofFloat.setDuration(220L);
        this.E4.setInterpolator(t43.f);
        this.A4 = i;
        this.z4 = i2;
        this.E4.addUpdateListener(new yg3(this, (byte) 2));
        this.E4.addListener(new ah3(this, (byte) 2));
        this.D4 = true;
        this.E4.start();
    }

    public final boolean C(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh3.C(android.graphics.Canvas):boolean");
    }

    public final void D(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i != 0 || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                bh0.q(this.Z2, this.a3, ave.U0);
                int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.scale(f2, f2, ave.U0.getBounds().centerX(), ave.T0.getBounds().centerY());
                    ave.U0.setAlpha((int) (f * 255.0f));
                }
                ave.U0.draw(canvas);
                if (i2 != 0) {
                    canvas.restore();
                    ave.U0.setAlpha(255);
                }
                invalidate();
            } else if (z3) {
                if (z2) {
                    bh0.q(this.b3, this.a3, ave.T0);
                    if (z4) {
                        canvas.save();
                        canvas.scale(f2, f2, ave.T0.getBounds().centerX(), ave.T0.getBounds().centerY());
                        ave.T0.setAlpha((int) (255.0f * f));
                    } else if (i != 0) {
                        canvas.save();
                        canvas.scale(f2, f2, ave.T0.getBounds().centerX(), ave.T0.getBounds().centerY());
                        int i3 = (int) (255.0f * f);
                        ave.T0.setAlpha(i3);
                        ave.S0.setAlpha(i3);
                    }
                    ave.T0.draw(canvas);
                    if (z4) {
                        canvas.restore();
                        canvas.save();
                        canvas.translate((1.0f - f) * pm.M(4.0f), 0.0f);
                    }
                    bh0.q(this.X2, this.a3, ave.S0);
                    ave.S0.draw(canvas);
                    if (z4) {
                        canvas.restore();
                        ave.T0.setAlpha(255);
                        return;
                    } else if (i != 0) {
                        canvas.restore();
                        ave.T0.setAlpha(255);
                        ave.S0.setAlpha(255);
                        return;
                    } else {
                        return;
                    }
                }
                bh0.q(this.Y2, this.a3, ave.Q0);
                int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i4 != 0) {
                    canvas.save();
                    canvas.scale(f2, f2, ave.Q0.getBounds().centerX(), ave.T0.getBounds().centerY());
                    ave.Q0.setAlpha((int) (f * 255.0f));
                }
                ave.Q0.draw(canvas);
                if (i4 != 0) {
                    canvas.restore();
                    ave.Q0.setAlpha(255);
                }
            }
        }
    }

    public final void E(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
        boolean z3;
        float f2;
        float f3;
        Paint paint;
        boolean z4;
        RectF rectF;
        float f4;
        float interpolation;
        int i4;
        int M;
        int i5;
        RectF rectF2;
        int i6;
        int i7;
        int v0;
        if (!V() && !U()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if ((this.K3 && this.P3) || this.Z3 != 1.0f) {
            if (this.V0 == 0 && !this.W0) {
                f2 = 1.0f - this.Z3;
            } else {
                f2 = this.Z3;
            }
            int i8 = 255;
            if (z2) {
                if (this.W == null) {
                    Paint paint2 = new Paint();
                    this.W = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.W.setStrokeWidth(pm.M(2.0f));
                    this.W.setStrokeJoin(Paint.Join.ROUND);
                    this.W.setStrokeCap(Paint.Cap.ROUND);
                }
                f3 = 1.0f;
                this.W.setColor(en2.f(Color.alpha(v0) / 255.0f, ave.v0(null, ave.X5, false), en2.p(ave.v0(null, ave.m9, false), 255)));
            } else {
                f3 = 1.0f;
            }
            if (this.S && this.Q.read_inbox_max_id == 0) {
                paint = this.V;
                if (paint == null) {
                    paint = new Paint();
                    this.V = paint;
                }
                if (z) {
                    i6 = ave.Nk;
                } else {
                    i6 = ave.Mk;
                }
                int u0 = ave.u0(i6, this.N4);
                paint.setColor(u0);
                ave.J0.setColor(u0);
                if (z) {
                    i7 = 30;
                } else {
                    i7 = 40;
                }
                i8 = i7;
                z4 = true;
            } else {
                if (!z && this.M0 == 0) {
                    paint = ave.t0;
                } else {
                    paint = ave.v0;
                }
                z4 = false;
            }
            StaticLayout staticLayout = this.c4;
            RectF rectF3 = this.v4;
            if (staticLayout != null && this.V0 != 0) {
                paint.setAlpha((int) ((f3 - this.B3) * i8));
                ave.J0.setAlpha((int) ((f3 - this.B3) * 255.0f));
                float f5 = f2 * 2.0f;
                if (f5 > f3) {
                    f4 = f3;
                } else {
                    f4 = f5;
                }
                float f6 = f3 - f4;
                float f7 = (i3 * f6) + (i2 * f4);
                float f8 = i;
                rectF3.set(f7, f8, (this.T3 * f6) + (this.S3 * f4) + f7 + pm.M(12.666f), pm.M(20.666f) + i);
                if (f2 <= 0.5f) {
                    interpolation = t43.g.getInterpolation(f5);
                } else {
                    interpolation = t43.i.getInterpolation(f3 - ((f2 - 0.5f) * 2.0f));
                }
                float f9 = (interpolation * 0.1f) + f3;
                canvas.save();
                float f10 = f9 * f;
                canvas.scale(f10, f10, rectF3.centerX(), rectF3.centerY());
                if (z3) {
                    if (this.x4 == null || (rectF2 = this.y4) == null || !rectF2.equals(rectF3)) {
                        RectF rectF4 = this.y4;
                        if (rectF4 == null) {
                            this.y4 = new RectF(rectF3);
                        } else {
                            rectF4.set(rectF3);
                        }
                        Path path = this.x4;
                        if (path == null) {
                            path = new Path();
                            this.x4 = path;
                        }
                        q4h.a(path, this.y4, pm.M(10.33f));
                    }
                    canvas.drawPath(this.x4, paint);
                    if (z2) {
                        canvas.drawPath(this.x4, this.W);
                    }
                } else {
                    canvas.drawRoundRect(rectF3, pm.M(11.5f), pm.M(11.5f), paint);
                    if (z2) {
                        canvas.drawRoundRect(rectF3, pm.M(11.5f), pm.M(11.5f), this.W);
                    }
                }
                if (this.d4 != null) {
                    canvas.save();
                    canvas.translate(pm.O(6.333f) + f7, pm.O(3.0f) + f8);
                    this.d4.draw(canvas);
                    canvas.restore();
                }
                int alpha = ave.J0.getAlpha();
                float f11 = alpha;
                ave.J0.setAlpha((int) (f11 * f4));
                if (this.e4 != null) {
                    canvas.save();
                    float O = pm.O(6.333f) + f7;
                    if (this.V3) {
                        i5 = pm.M(17.0f);
                    } else {
                        i5 = -pm.M(17.0f);
                    }
                    canvas.translate(O, pm.O(3.0f) + (i5 * f6) + f8);
                    this.e4.draw(canvas);
                    canvas.restore();
                } else if (this.b4 != null) {
                    canvas.save();
                    float O2 = pm.O(6.333f) + f7;
                    if (this.V3) {
                        i4 = pm.M(17.0f);
                    } else {
                        i4 = -pm.M(17.0f);
                    }
                    canvas.translate(O2, pm.O(3.0f) + (i4 * f6) + f8);
                    this.b4.draw(canvas);
                    canvas.restore();
                }
                if (this.c4 != null) {
                    ave.J0.setAlpha((int) (f11 * f6));
                    canvas.save();
                    float O3 = pm.O(6.333f) + f7;
                    if (this.V3) {
                        M = -pm.M(17.0f);
                    } else {
                        M = pm.M(17.0f);
                    }
                    canvas.translate(O3, pm.O(3.0f) + (M * f4) + f8);
                    this.c4.draw(canvas);
                    canvas.restore();
                }
                ave.J0.setAlpha(alpha);
                canvas.restore();
            } else {
                if (this.V0 != 0) {
                    staticLayout = this.b4;
                }
                paint.setAlpha((int) ((f3 - this.B3) * i8));
                ave.J0.setAlpha((int) ((f3 - this.B3) * 255.0f));
                float f12 = i;
                rectF3.set(i2, f12, pm.M(12.666f) + this.S3 + i2, pm.M(20.666f) + i);
                int save = canvas.save();
                if (f != f3) {
                    canvas.scale(f, f, rectF3.centerX(), rectF3.centerY());
                }
                if (f2 != f3) {
                    canvas.scale(f2, f2, rectF3.centerX(), rectF3.centerY());
                }
                if (z3) {
                    if (this.x4 == null || (rectF = this.y4) == null || !rectF.equals(rectF3)) {
                        RectF rectF5 = this.y4;
                        if (rectF5 == null) {
                            this.y4 = new RectF(rectF3);
                        } else {
                            rectF5.set(rectF3);
                        }
                        Path path2 = this.x4;
                        if (path2 == null) {
                            path2 = new Path();
                            this.x4 = path2;
                        }
                        q4h.a(path2, this.y4, pm.M(10.33f));
                    }
                    canvas.drawPath(this.x4, paint);
                    if (z2) {
                        canvas.drawPath(this.x4, this.W);
                    }
                } else {
                    canvas.drawRoundRect(rectF3, pm.M(11.5f), pm.M(11.5f), paint);
                    if (z2) {
                        canvas.drawRoundRect(rectF3, pm.M(11.5f), pm.M(11.5f), this.W);
                    }
                }
                if (staticLayout != null) {
                    canvas.save();
                    canvas.translate(pm.M(6.333f) + i2, pm.O(3.0f) + f12);
                    staticLayout.draw(canvas);
                    canvas.restore();
                }
                canvas.restoreToCount(save);
            }
            if (z4) {
                ave.J0.setColor(ave.v0(null, ave.Q8, false));
            }
        }
    }

    public boolean F() {
        return false;
    }

    public final java.lang.CharSequence H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh3.H():java.lang.CharSequence");
    }

    public final java.lang.CharSequence J() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh3.J():java.lang.CharSequence");
    }

    public final CharSequence L() {
        gh3 gh3Var = this.R4;
        if (gh3Var == null) {
            gh3Var = new gh3(this);
            this.R4 = gh3Var;
        }
        gh3Var.a(this.I0, this.i1, this.k2);
        this.R4.getClass();
        gh3 gh3Var2 = this.R4;
        this.Q4 = gh3Var2.c;
        this.i0 = gh3Var2.d;
        return gh3Var2.g;
    }

    public final ColorFilter M(int i, int i2) {
        ColorFilter[] colorFilterArr = this.b5;
        if (colorFilterArr == null) {
            this.c5 = new int[4];
            colorFilterArr = new ColorFilter[4];
            this.b5 = colorFilterArr;
        }
        if (i2 != this.c5[i] || colorFilterArr[i] == null) {
            this.c5[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.b5[i];
    }

    public final SpannableStringBuilder N(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence charSequence2;
        CharSequence O2;
        fac facVar;
        CharSequence charSequence3;
        int size;
        String G;
        int size2;
        String M0;
        boolean z2;
        String str2;
        CharSequence charSequence4;
        SpannableStringBuilder valueOf;
        z77 captionMessage = getCaptionMessage();
        z77 z77Var = this.i1;
        Paint.FontMetricsInt fontMetricsInt = null;
        if (z77Var != null) {
            charSequence2 = z77Var.v;
        } else {
            charSequence2 = null;
        }
        this.h0 = true;
        if (!TextUtils.isEmpty(str)) {
            return K(i, str, charSequence);
        }
        z77 z77Var2 = this.i1;
        fac facVar2 = z77Var2.k;
        int i2 = 0;
        if (facVar2 instanceof whc) {
            CharSequence charSequence5 = z77Var2.w;
            if (charSequence5 == null || ((facVar2.action instanceof zdc) && this.S)) {
                charSequence5 = z77Var2.v;
            }
            if (z77.R4(z77Var2)) {
                valueOf = K(i, charSequence5, charSequence);
                if (this.i1.j2[0] instanceof uq4) {
                    int i3 = this.I0;
                    fyb g = gg7.w1(i3).m4.g(-z77.E0(this.i1.k), z77.j2(i3, this.i1.k, true, false));
                    if (g != null) {
                        ((uq4) this.i1.j2[0]).b(g.icon_color);
                    }
                }
            } else {
                this.h0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence5);
            }
            if (z) {
                u(valueOf);
            }
            return valueOf;
        } else if (captionMessage != null && (captionMessage.z != null || z77.K2(captionMessage.k))) {
            CharSequence charSequence6 = captionMessage.z;
            if (charSequence6 != null) {
                str2 = charSequence6.toString();
            } else {
                str2 = captionMessage.k.message;
            }
            if (z77.f5(captionMessage.k)) {
                charSequence4 = l0();
            } else if (!this.b0) {
                charSequence4 = "";
            } else if (z77.Z4(captionMessage.k)) {
                charSequence4 = "📹 ";
            } else if (z77.f5(captionMessage.k)) {
                charSequence4 = "🎤 ";
            } else if (captionMessage.W3()) {
                charSequence4 = "🎧 ";
            } else if (z77.f4(captionMessage.k)) {
                charSequence4 = "🖼 ";
            } else {
                charSequence4 = "📎 ";
            }
            if (captionMessage.C2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.d2;
                int measuredWidth = getMeasuredWidth() - pm.M(this.L + 47);
                if (this.c0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.d0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.d0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.c2) {
                    charSequence7 = pm.R(charSequence7, (String) captionMessage.b2.get(0), measuredWidth, this.d0);
                }
                return new SpannableStringBuilder(charSequence4).append(charSequence7);
            }
            int length = str2.length();
            CharSequence charSequence8 = str2;
            if (length > 150) {
                charSequence8 = str2.subSequence(0, 150);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.k6();
            cw6.j(captionMessage.k.entities, charSequence8, spannableString, 264);
            fac facVar3 = captionMessage.k;
            if (facVar3 != null) {
                ArrayList<fec> arrayList = facVar3.entities;
                TextPaint textPaint = this.d0;
                if (textPaint != null) {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                cw6.a(arrayList, spannableString, fontMetricsInt);
            }
            CharSequence append = new SpannableStringBuilder(charSequence4).append(pm.O2(spannableString));
            if (z) {
                append = u(append);
            }
            return K(i, append, charSequence);
        } else {
            z77 z77Var3 = this.i1;
            fac facVar4 = z77Var3.k;
            trc trcVar = facVar4.rich_message;
            wue wueVar = this.N4;
            if (trcVar != null) {
                if (trcVar.blocks.size() == 1) {
                    z2 = z77.a3(this.i1.k.rich_message.blocks.get(0));
                } else {
                    z2 = false;
                }
                SpannableStringBuilder K = K(i, this.i1.v, charSequence);
                if (z2 && !V()) {
                    try {
                        nq4 nq4Var = new nq4(ave.j9, wueVar);
                        if (this.c0) {
                            i2 = charSequence.length() + 2;
                        }
                        K.setSpan(nq4Var, i2, K.length(), 33);
                        return K;
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                return K;
            } else if (facVar4.media != null && !z77Var3.T3()) {
                this.d0 = ave.E0[this.H0 ? 1 : 0];
                int i4 = ave.i9;
                z77 z77Var4 = this.i1;
                mfc mfcVar = z77Var4.k.media;
                if (mfcVar instanceof hgc) {
                    hgc hgcVar = (hgc) mfcVar;
                    TLRPC.TL_textWithEntities tL_textWithEntities = hgcVar.poll.question;
                    if (tL_textWithEntities != null && tL_textWithEntities.entities != null) {
                        SpannableString spannableString2 = new SpannableString(hgcVar.poll.question.text.replace('\n', ' '));
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = hgcVar.poll.question;
                        cw6.j(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString2, -1);
                        cw6.a(hgcVar.poll.question.entities, spannableString2, ave.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                        charSequence3 = ph3.a(2131231059, spannableString2, true);
                    } else {
                        charSequence3 = ph3.a(2131231059, tL_textWithEntities.text, true);
                    }
                } else if (mfcVar instanceof kgc) {
                    kgc kgcVar = (kgc) mfcVar;
                    TLRPC.TL_textWithEntities tL_textWithEntities3 = kgcVar.todo.title;
                    if (tL_textWithEntities3 != null && tL_textWithEntities3.entities != null) {
                        SpannableString spannableString3 = new SpannableString(kgcVar.todo.title.text.replace('\n', ' '));
                        TLRPC.TL_textWithEntities tL_textWithEntities4 = kgcVar.todo.title;
                        cw6.j(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString3, -1);
                        cw6.a(kgcVar.todo.title.entities, spannableString3, ave.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                        charSequence3 = ph3.a(2131231053, spannableString3, true);
                    } else {
                        charSequence3 = ph3.a(2131231053, tL_textWithEntities3.text, true);
                    }
                } else if (mfcVar instanceof wfc) {
                    charSequence3 = ph3.a(2131231054, mfcVar.game.title, true);
                } else if (mfcVar instanceof TLRPC.TL_messageMediaInvoice) {
                    charSequence3 = mfcVar.title;
                } else if (z77Var4.D == 14) {
                    charSequence3 = c50.j("🎧 \u2068", z77Var4.B1(true), " - ", this.i1.D1(true), "\u2069");
                } else if (mfcVar instanceof egc) {
                    int size3 = ((egc) mfcVar).extended_media.size();
                    if (this.V1) {
                        if (size3 > 1) {
                            M0 = rf6.G(size3, "Media", new Object[0]);
                        } else {
                            M0 = rf6.M0(2131753886, null);
                        }
                    } else if (size3 > 1) {
                        M0 = rf6.G(size3, "Photos", new Object[0]);
                    } else {
                        M0 = rf6.M0(2131753901, null);
                    }
                    charSequence3 = n2b.c1(rf6.a0(null, null, 2131753902, M0));
                    i4 = ave.j9;
                } else if (this.U1 > 1) {
                    boolean z3 = this.V1;
                    ArrayList arrayList2 = this.j1;
                    if (z3) {
                        if (arrayList2 == null) {
                            size2 = 0;
                        } else {
                            size2 = arrayList2.size();
                        }
                        G = rf6.G(size2, "Media", new Object[0]);
                    } else {
                        if (arrayList2 == null) {
                            size = 0;
                        } else {
                            size = arrayList2.size();
                        }
                        G = rf6.G(size, "Photos", new Object[0]);
                    }
                    charSequence3 = G;
                    i4 = ave.j9;
                } else {
                    charSequence3 = charSequence2.toString();
                    i4 = ave.j9;
                }
                if (charSequence3 instanceof String) {
                    charSequence3 = ((String) charSequence3).replace('\n', ' ');
                }
                if (z77.f5(this.i1.k) && TextUtils.isEmpty(this.i1.k.message)) {
                    charSequence3 = new SpannableStringBuilder(l0()).append(charSequence3);
                }
                if (z) {
                    charSequence3 = u(charSequence3);
                }
                SpannableStringBuilder K2 = K(i, charSequence3, charSequence);
                if (!V()) {
                    try {
                        nq4 nq4Var2 = new nq4(i4, wueVar);
                        if (this.c0) {
                            i2 = charSequence.length() + 2;
                        }
                        K2.setSpan(nq4Var2, i2, K2.length(), 33);
                        return K2;
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                }
                return K2;
            } else {
                z77 z77Var5 = this.i1;
                String str3 = z77Var5.k.message;
                if (str3 != null) {
                    if (z77Var5.C2()) {
                        CharSequence charSequence9 = this.i1.d2;
                        O2 = str3;
                        if (charSequence9 != null) {
                            O2 = charSequence9;
                        }
                        int measuredWidth2 = getMeasuredWidth() - pm.M(this.L + 33);
                        if (this.c0) {
                            if (!TextUtils.isEmpty(charSequence)) {
                                measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(charSequence.toString()));
                            }
                            measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(": "));
                        }
                        if (measuredWidth2 > 0) {
                            O2 = pm.R(O2, (String) this.i1.b2.get(0), measuredWidth2, this.d0);
                        }
                    } else {
                        int length2 = str3.length();
                        CharSequence charSequence10 = str3;
                        if (length2 > 150) {
                            charSequence10 = str3.subSequence(0, 150);
                        }
                        O2 = pm.O2(charSequence10);
                    }
                    ?? spannableString4 = new SpannableString(O2);
                    z77 z77Var6 = this.i1;
                    if (z77Var6 != null) {
                        z77Var6.k6();
                    }
                    z77 z77Var7 = this.i1;
                    Pattern pattern = cw6.X1;
                    cw6.j(z77Var7.k.entities, z77Var7.v, spannableString4, 264);
                    z77 z77Var8 = this.i1;
                    if (z77Var8 != null && (facVar = z77Var8.k) != null) {
                        ArrayList<fec> arrayList3 = facVar.entities;
                        TextPaint textPaint2 = this.d0;
                        if (textPaint2 != null) {
                            fontMetricsInt = textPaint2.getFontMetricsInt();
                        }
                        cw6.a(arrayList3, spannableString4, fontMetricsInt);
                    }
                    if (z) {
                        spannableString4 = u(spannableString4);
                    }
                    return K(i, spannableString4, charSequence);
                }
                return new SpannableStringBuilder();
            }
        }
    }

    public final boolean O() {
        sca scaVar = this.w0;
        if (scaVar != null && !((ArrayList) scaVar.d).isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean P() {
        if (gd2.Y(this.k2)) {
            return !this.h1;
        }
        if (this.S) {
            return this.d1;
        }
        iqb iqbVar = this.k2;
        if (iqbVar != null && iqbVar.forum && this.Q == null) {
            if (!this.g1) {
                return true;
            }
            return false;
        }
        return this.c1;
    }

    public final boolean R() {
        if (this.M0 > 0) {
            return true;
        }
        return false;
    }

    public final boolean U() {
        if (this.M0 != 0) {
            return true;
        }
        return false;
    }

    public boolean V() {
        iqb iqbVar;
        if (!R() && !this.S0 && (iqbVar = this.k2) != null) {
            if (!iqbVar.forum) {
                if (gd2.p0(iqbVar)) {
                    if (!gd2.A(this.I0, this.k2, 24)) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            if (!this.S) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean W() {
        s8d s8dVar;
        if (!V() && !this.x0.w && (s8dVar = this.j2) != null && !s8dVar.self) {
            t9d t9dVar = s8dVar.status;
            int i = this.I0;
            if (t9dVar == null || t9dVar.expires > 0 || !gg7.w1(i).f0.containsKey(Long.valueOf(this.j2.id))) {
                t9d t9dVar2 = this.j2.status;
                if (t9dVar2 != null && t9dVar2.expires > ConnectionsManager.getInstance(i).getCurrentTime()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean X(float f) {
        if (!rf6.a0) {
            if (f >= 0.0f && f < pm.M(60.0f)) {
                return true;
            }
            return false;
        } else if (f >= getMeasuredWidth() - pm.M(60.0f) && f < getMeasuredWidth()) {
            return true;
        } else {
            return false;
        }
    }

    public final void Y(boolean z, boolean z2) {
        if ((!getIsPinned() && z) || this.C3 == z) {
            if (!getIsPinned()) {
                this.C3 = false;
                return;
            }
            return;
        }
        this.C3 = z;
        float f = 1.0f;
        if (z2) {
            if (z) {
                f = 0.0f;
            }
            this.B3 = f;
        } else {
            if (!z) {
                f = 0.0f;
            }
            this.B3 = f;
        }
        invalidate();
    }

    public final void Z() {
        float f;
        boolean z = oia.m1;
        this.p1 = z;
        float f2 = 1.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.G1 = f;
        this.e2.o = f;
        this.w1 = 0.0f;
        this.A1 = false;
        if (!getIsPinned() || !this.C3) {
            f2 = 0.0f;
        }
        this.B3 = f2;
        this.A3 = true;
        this.r1 = 0.0f;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        cn cnVar = this.r4;
        if (cnVar != null && this.A3) {
            cnVar.a();
        }
        cn cnVar2 = this.s4;
        if (cnVar2 != null && this.A3) {
            cnVar2.a();
        }
    }

    public final void a0(boolean z, boolean z2) {
        if (this.u2 == null) {
            if (!z) {
                return;
            }
            cb cbVar = new cb(this, getContext(), this.N4, (byte) 1);
            this.u2 = cbVar;
            cbVar.b(-1, ave.X5, ave.e7);
            this.u2.setDrawUnchecked(false);
            this.u2.setDrawBackgroundAsArc(3);
            addView(this.u2);
        }
        this.u2.a(z, z2);
        z();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.S8));
        hashSet.add(Integer.valueOf(ave.c9));
        hashSet.add(Integer.valueOf(ave.a9));
        hashSet.add(Integer.valueOf(ave.i9));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.d9));
        hashSet.add(Integer.valueOf(ave.j9));
        hashSet.add(Integer.valueOf(ave.e9));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.e7));
        hashSet.add(Integer.valueOf(ave.X8));
        hashSet.add(Integer.valueOf(ave.W8));
        hashSet.add(Integer.valueOf(ave.S5));
        hashSet.add(Integer.valueOf(ave.m9));
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.h9));
        hashSet.add(Integer.valueOf(ave.g9));
        hashSet.add(Integer.valueOf(ave.f9));
        hashSet.add(Integer.valueOf(ave.b9));
        hashSet.add(Integer.valueOf(ave.t9));
        hashSet.add(Integer.valueOf(ave.xi));
        hashSet.add(Integer.valueOf(ave.Bi));
        hashSet.add(Integer.valueOf(ave.P8));
        hashSet.add(Integer.valueOf(ave.O8));
        hashSet.add(Integer.valueOf(ave.uk));
        hashSet.add(Integer.valueOf(ave.vk));
        hashSet.add(Integer.valueOf(ave.N8));
        hashSet.add(Integer.valueOf(ave.Nk));
        hashSet.add(Integer.valueOf(ave.Mk));
        hashSet.add(Integer.valueOf(ave.Q8));
    }

    public final void b0(long j, z77 z77Var, int i, boolean z, boolean z2) {
        int i2;
        boolean z3;
        if (this.K0 != j) {
            this.B4 = -1;
        }
        this.K0 = j;
        this.F4 = System.currentTimeMillis();
        this.i1 = z77Var;
        this.y2 = z;
        this.Q0 = false;
        this.U0 = i;
        if (z77Var != null) {
            int i3 = z77Var.k.edit_date;
        }
        this.V0 = 0;
        this.W0 = false;
        if (z77Var != null) {
            i2 = z77Var.j1();
        } else {
            i2 = 0;
        }
        this.o1 = i2;
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = 0;
        if (z77Var != null && z77Var.T4()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.a1 = z3;
        z77 z77Var2 = this.i1;
        if (z77Var2 != null) {
            this.b1 = z77Var2.k.send_state;
        }
        h0(0, z2);
    }

    public final void c0(qub qubVar, int i, int i2) {
        boolean z;
        if (this.K0 != qubVar.id) {
            ValueAnimator valueAnimator = this.E4;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.E4.cancel();
            }
            this.D4 = false;
            this.B4 = -1;
        }
        this.K0 = qubVar.id;
        this.F4 = System.currentTimeMillis();
        boolean z2 = true;
        this.Q0 = true;
        if (qubVar instanceof fvb) {
            this.N0 = qubVar.community_id;
        } else {
            this.N0 = 0L;
        }
        if (qubVar instanceof gvb) {
            this.M0 = ((gvb) qubVar).folder.id;
            e39 e39Var = this.i2;
            if (e39Var != null) {
                e39Var.H = this;
                e39Var.h();
            }
        } else {
            this.M0 = 0;
        }
        this.m1 = i;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        Runnable runnable = this.d5;
        if (runnable == null) {
            z2 = false;
        }
        if (z != z2) {
            if (!z) {
                if (runnable != null) {
                    runnable.run();
                    this.d5 = null;
                }
            } else {
                this.d5 = ws7.f(this.I0).h(this, ws7.o3, new af2(this, (byte) 29));
            }
        }
        if (this.w0 == null) {
            this.w0 = new sca(this);
        }
        this.n1 = i2;
        this.o1 = 0;
        if (h0(0, false)) {
            requestLayout();
        }
        y();
        x();
        w();
        z();
    }

    public final void d0(fyb fybVar, long j, z77 z77Var, boolean z, boolean z2) {
        boolean z3;
        e39 e39Var;
        this.Q = fybVar;
        if (fybVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.S = z3;
        if (this.K0 != j) {
            this.B4 = -1;
        }
        Drawable drawable = z77Var.j2[0];
        if (drawable instanceof uq4) {
            ((uq4) drawable).b(fybVar.icon_color);
        }
        this.K0 = j;
        this.F4 = System.currentTimeMillis();
        this.i1 = z77Var;
        this.Q0 = false;
        this.j0 = z;
        this.U0 = z77Var.k.date;
        this.W0 = false;
        this.o1 = z77Var.j1();
        this.a1 = z77Var.T4();
        z77 z77Var2 = this.i1;
        if (z77Var2 != null) {
            this.b1 = z77Var2.k.send_state;
        }
        if (!z2) {
            this.B4 = -1;
        }
        if (fybVar != null) {
            this.j1 = fybVar.groupedMessages;
        }
        fyb fybVar2 = this.Q;
        if (fybVar2 != null && fybVar2.id == 1 && (e39Var = this.i2) != null) {
            e39Var.H = this;
            e39Var.h();
        }
        h0(0, z2);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.S && !this.I && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.x0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(int i, z77 z77Var) {
        boolean z;
        boolean z2;
        int i2;
        String str;
        float f;
        mfc mfcVar;
        ArrayList<TLRPC.PhotoSize> arrayList = z77Var.p0;
        TLObject tLObject = z77Var.n0;
        if (z77Var.L4()) {
            e0d e0dVar = z77Var.k.media.storyItem;
            if (e0dVar != null && (mfcVar = e0dVar.media) != null) {
                TLRPC.Document document = mfcVar.document;
                if (document != null) {
                    arrayList = document.thumbs;
                    tLObject = document;
                } else {
                    TLRPC.Photo photo = mfcVar.photo;
                    if (photo != null) {
                        arrayList = photo.sizes;
                        tLObject = photo;
                    }
                }
            } else {
                return;
            }
        }
        TLRPC.PhotoSize T = le4.T(arrayList);
        TLRPC.PhotoSize photoSize = null;
        if (T == null) {
            T = le4.y(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize y = le4.y(arrayList, pm.b1(false), false, null, true);
        if (T != y) {
            photoSize = y;
        }
        if (photoSize == null || !ls3.q(this.I0).d(z77Var)) {
            photoSize = T;
        }
        if (T != null) {
            if (!this.V1 && !z77.Z4(z77Var.k) && !z77Var.u4()) {
                z = false;
            } else {
                z = true;
            }
            this.V1 = z;
            int i3 = this.U1;
            if (i3 < 3) {
                this.U1 = i3 + 1;
                if ((z77.Z4(z77Var.k) || z77Var.u4()) && !z77Var.E2()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.a2[i] = z2;
                this.b2[i] = z77Var.E2();
                if (z77Var.D == 1 && photoSize != null) {
                    i2 = photoSize.size;
                } else {
                    i2 = 0;
                }
                if (z77Var.E2()) {
                    str = "5_5_b";
                } else {
                    str = "20_20";
                }
                ImageReceiver[] imageReceiverArr = this.Y1;
                imageReceiverArr[i].X(tq5.f(photoSize, tLObject), str, tq5.f(T, tLObject), str, null, i2, null, z77Var, 0);
                ImageReceiver imageReceiver = imageReceiverArr[i];
                if (z77Var.u4()) {
                    f = 18.0f;
                } else {
                    f = 2.0f;
                }
                imageReceiver.o0(pm.M(f));
                f0(i, z77Var.W1(30));
                this.b0 = false;
            }
        }
    }

    public final void f0(int i, st9 st9Var) {
        ImageReceiver imageReceiver = this.Y1[i];
        if (st9Var == null) {
            imageReceiver.H1 = null;
            return;
        }
        ts9[] ts9VarArr = this.Z1;
        if (ts9VarArr[i] == null) {
            ts9VarArr[i] = new ts9();
        }
        ts9 ts9Var = ts9VarArr[i];
        ts9Var.f(st9Var, 0L);
        imageReceiver.H1 = new y72(ts9Var, imageReceiver, (byte) 24);
    }

    public final void g0() {
        e39 e39Var = this.i2;
        if (e39Var != null) {
            if (this.S) {
                e39Var.K = pm.M(24.0f);
                this.i2.L = pm.M(24.0f);
                this.i2.M = 0.0f;
            } else {
                k82 k82Var = this.x0;
                RectF rectF = k82Var.F;
                RectF rectF2 = k82Var.F;
                e39Var.K = rectF.centerY();
                this.i2.L = rectF2.centerX();
                this.i2.M = rectF2.width() / 2.0f;
                if (!gg7.w1(this.I0).S1().h.isEmpty()) {
                    this.i2.M -= pm.O(3.5f);
                }
                e39 e39Var2 = this.i2;
                this.c2.p();
                e39Var2.getClass();
            }
            e39 e39Var3 = this.i2;
            if (!e39Var3.E && e39Var3.I != null) {
                AnimatorSet animatorSet = e39Var3.B;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    e39Var3.B.cancel();
                }
                e39Var3.E = true;
                e39Var3.F = true;
                e39Var3.D = 0.0f;
                e39Var3.I.getTranslationY();
                Typeface typeface = pm.a;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new c39(e39Var3, (byte) 3));
                ofFloat.setInterpolator(t43.h);
                ofFloat.setDuration(250L);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new c39(e39Var3, (byte) 4));
                t43 t43Var = t43.j;
                ofFloat2.setInterpolator(t43Var);
                ofFloat2.setDuration(150L);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat3.addUpdateListener(new c39(e39Var3, (byte) 5));
                ofFloat3.setInterpolator(t43Var);
                ofFloat3.setDuration(135L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                e39Var3.B = animatorSet2;
                animatorSet2.addListener(new bt8(e39Var3, (byte) 6));
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playSequentially(ofFloat2, ofFloat3);
                animatorSet3.setStartDelay(180L);
                e39Var3.B.playTogether(ofFloat, animatorSet3);
                e39Var3.B.start();
            }
        }
    }

    public float getClipProgress() {
        return this.w1;
    }

    public int getCurrentDialogFolderId() {
        return this.M0;
    }

    public long getDialogId() {
        return this.K0;
    }

    public boolean getHasUnread() {
        if (this.V0 == 0 && !this.W0) {
            return false;
        }
        return true;
    }

    public boolean getIsMuted() {
        return this.c1;
    }

    public boolean getIsPinned() {
        if (!this.E3 && !this.F3) {
            return false;
        }
        return true;
    }

    public z77 getMessage() {
        return this.i1;
    }

    public int getMessageId() {
        return this.o1;
    }

    public java.lang.String getMessageNameString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh3.getMessageNameString():java.lang.String");
    }

    public long getStarsPrice() {
        return this.t2;
    }

    @Override
    public float getTranslationX() {
        return this.z1;
    }

    public final boolean h0(int r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh3.h0(int, boolean):boolean");
    }

    public final void i0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh3.i0():void");
    }

    @Override
    public final void invalidate() {
        if (efb.A1) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable != this.B1 && drawable != ave.s1) {
            super.invalidateDrawable(drawable);
        } else {
            invalidate(drawable.getBounds());
        }
    }

    public final void j0(boolean z) {
        nrc nrcVar;
        boolean z2;
        if (this.d5 != null && this.j2 != null) {
            nrcVar = gg7.w1(this.I0).R2(this.j2.id);
        } else {
            nrcVar = null;
        }
        boolean z3 = nrcVar instanceof qrc;
        if (this.r2 == z3 && this.t2 == nth.j(nrcVar)) {
            return;
        }
        this.r2 = z3;
        this.t2 = nth.j(nrcVar);
        if (!z) {
            this.q2.g(this.r2, true);
            if (this.t2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.s2.g(z2, true);
        }
        invalidate();
    }

    public final void k0() {
        StaticLayout staticLayout;
        int i;
        if (this.U1 > 0) {
            if (V()) {
                staticLayout = this.l3;
            } else {
                staticLayout = this.i3;
            }
            if (V()) {
                i = this.g3;
            } else {
                i = this.f3;
            }
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        fh3[] fh3VarArr = (fh3[]) ((Spanned) text).getSpans(0, text.length(), fh3.class);
                        boolean[] zArr = this.X1;
                        if (fh3VarArr != null && fh3VarArr.length > 0) {
                            int spanStart = ((Spanned) text).getSpanStart(fh3VarArr[0]);
                            if (spanStart < 0) {
                                spanStart = 0;
                            }
                            int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                            if (ceil != 0 && !this.A0 && !this.B0) {
                                ceil += pm.M(3.0f);
                            }
                            for (int i2 = 0; i2 < this.U1; i2++) {
                                this.Y1[i2].O0 = i + ceil + pm.M((this.P4 + 2) * i2);
                                zArr[i2] = true;
                            }
                            return;
                        }
                        for (int i3 = 0; i3 < 3; i3++) {
                            zArr[i3] = false;
                        }
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c2.H();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].H();
            i++;
        }
        Z();
        this.q3 = pn.update(0, this, this.q3, this.i3);
        this.r3 = pn.update(0, this, this.r3, this.w3);
        this.s3 = pn.update(0, this, this.s3, this.l3);
        this.t3 = pn.update(0, this, this.t3, this.D2);
        cn cnVar = this.r4;
        if (cnVar != null) {
            cnVar.a();
        }
        cn cnVar2 = this.s4;
        if (cnVar2 != null) {
            cnVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        float f;
        super.onDetachedFromWindow();
        this.A1 = false;
        this.D1 = false;
        this.E1 = 0.0f;
        this.A3 = false;
        if (getIsPinned() && this.C3) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.B3 = f;
        this.c2.J();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].J();
            i++;
        }
        a79 a79Var = this.B1;
        if (a79Var != null) {
            a79Var.stop();
            this.B1.P(true, 0.0f);
            this.B1.setCallback(null);
            this.B1 = null;
            this.C1 = false;
        }
        rl3 rl3Var = this.w4;
        if (rl3Var != null) {
            rl3Var.d.remove(Long.valueOf(this.K0));
        }
        cn cnVar = this.r4;
        if (cnVar != null) {
            cnVar.b();
        }
        cn cnVar2 = this.s4;
        if (cnVar2 != null) {
            cnVar2.b();
        }
        pn.release(this, this.q3);
        pn.release(this, this.r3);
        pn.release(this, this.s3);
        pn.release(this, this.t3);
        this.x0.g();
        this.f0 = null;
    }

    @Override
    public void onDraw(android.graphics.Canvas r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        e39 e39Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (U() && (e39Var = this.i2) != null && oia.m1 && e39Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!U() && this.H4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296262, rf6.M0(2131754936, null)));
            }
        }
        cb cbVar = this.u2;
        if (cbVar != null && cbVar.a.q) {
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.l0 == 0.0f && !this.S && !this.I && this.x0.a(this, motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b;
        int i5;
        int M;
        int i6;
        if (this.K0 != 0 || this.J0 != null) {
            wb wbVar = this.q4;
            if (wbVar != null) {
                wbVar.layout(0, 0, pm.M(22.0f), pm.M(22.0f));
            }
            if (this.u2 != null) {
                byte b2 = this.L;
                boolean z2 = this.v2;
                if (!z2 && !oia.l1) {
                    b = 27;
                } else {
                    b = 29;
                }
                int M2 = pm.M(b2 - b);
                if (this.n0) {
                    i6 = pm.M(8.0f);
                    M = (getMeasuredHeight() - this.u2.getMeasuredHeight()) >> 1;
                } else {
                    if (rf6.a0) {
                        M2 = (i3 - i) - M2;
                    }
                    float f = this.a0;
                    if (!z2 && !oia.l1) {
                        i5 = 0;
                    } else {
                        i5 = 6;
                    }
                    int i7 = M2;
                    M = pm.M(f + i5);
                    i6 = i7;
                }
                cb cbVar = this.u2;
                cbVar.layout(i6, M, cbVar.getMeasuredWidth() + i6, this.u2.getMeasuredHeight() + M);
            }
            int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
            if (measuredWidth == this.O4 && !this.D0) {
                return;
            }
            this.D0 = false;
            this.O4 = measuredWidth;
            try {
                v();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b;
        byte b2;
        wb wbVar = this.q4;
        if (wbVar != null) {
            wbVar.measure(View.MeasureSpec.makeMeasureSpec(pm.M(22.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(22.0f), 1073741824));
        }
        cb cbVar = this.u2;
        if (cbVar != null) {
            cbVar.measure(View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), 1073741824));
        }
        if (this.S) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.v2;
            if (!z && !oia.l1) {
                b = this.M;
            } else {
                b = this.N;
            }
            if (O() && ((!z && !oia.l1) || V())) {
                if (V()) {
                    b2 = this.P;
                } else {
                    b2 = this.O;
                }
            } else {
                b2 = 0;
            }
            setMeasuredDimension(size, pm.M(b + b2) + (this.w2 ? 1 : 0));
            this.T = false;
            if (this.S && !O()) {
                v();
                if (this.U) {
                    this.T = true;
                    v();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), A());
        this.x1 = 0;
        this.y1 = getMeasuredHeight();
    }

    @Override
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        int length;
        z77 captionMessage;
        s8d b2;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.O0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.M0 == 1) {
            sb.append(rf6.M0(2131754089, null));
            sb.append(". ");
        } else {
            if (this.l2 != null) {
                sb.append(rf6.M0(2131754772, null));
                sb.append(". ");
            }
            if (this.S && this.Q != null) {
                sb.append(rf6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.Q.title);
                sb.append(". ");
            } else {
                s8d s8dVar = this.j2;
                if (s8dVar != null) {
                    if (iif.B(s8dVar)) {
                        sb.append(rf6.M0(2131745795, null));
                    } else if (iif.u(this.j2)) {
                        sb.append(rf6.M0(2131754205, null));
                    } else {
                        if (this.j2.bot) {
                            sb.append(rf6.M0(2131753111, null));
                            sb.append(". ");
                        }
                        s8d s8dVar2 = this.j2;
                        if (s8dVar2.self) {
                            sb.append(rf6.M0(2131745430, null));
                        } else {
                            sb.append(uv2.m(0, s8dVar2.first_name, s8dVar2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    iqb iqbVar = this.k2;
                    if (iqbVar != null) {
                        if (iqbVar.broadcast) {
                            sb.append(rf6.M0(2131754900, null));
                        } else {
                            sb.append(rf6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.k2.title);
                        sb.append(". ");
                    }
                }
            }
        }
        if (this.n4) {
            sb.append(rf6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.c1) {
            sb.append(rf6.M0(2131754824, null));
            sb.append(". ");
        }
        if (W()) {
            sb.append(rf6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.V0;
        if (i > 0) {
            sb.append(rf6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.X0;
        if (i2 > 0) {
            sb.append(rf6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.Y0 > 0) {
            sb.append(rf6.M0(2131754836, null));
            sb.append(". ");
        }
        z77 z77Var = this.i1;
        if (z77Var != null && this.M0 == 0) {
            int i3 = this.U0;
            if (i3 == 0) {
                i3 = z77Var.k.date;
            }
            String s = rf6.s(i3, true);
            if (this.i1.b4()) {
                sb.append(rf6.a0("AccDescrSentDate", null, 2131754760, s));
            } else {
                sb.append(rf6.a0("AccDescrReceivedDate", null, 2131754784, s));
            }
            sb.append(". ");
            if (this.k2 != null && !this.i1.b4() && this.i1.D3() && this.i1.k.action == null && (b2 = gg7.w1(this.I0).b2(Long.valueOf(this.i1.k.from_id.user_id))) != null) {
                sb.append(uv2.m(0, b2.first_name, b2.last_name));
                sb.append(". ");
            }
            if (this.l2 == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.i1.v);
                if (!this.i1.T3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
                    if (sb2.length() > 0) {
                        sb2.append(". ");
                    }
                    sb2.append(captionMessage.z);
                }
                StaticLayout staticLayout = this.i3;
                if (staticLayout == null) {
                    length = -1;
                } else {
                    length = staticLayout.getText().length();
                }
                if (length > 0) {
                    int length2 = sb2.length();
                    int indexOf = sb2.indexOf("\n", length);
                    if (indexOf < length2 && indexOf >= 0) {
                        length2 = indexOf;
                    }
                    int indexOf2 = sb2.indexOf("\t", length);
                    if (indexOf2 < length2 && indexOf2 >= 0) {
                        length2 = indexOf2;
                    }
                    int indexOf3 = sb2.indexOf(" ", length);
                    if (indexOf3 < length2 && indexOf3 >= 0) {
                        length2 = indexOf3;
                    }
                    sb.append(sb2.substring(0, length2));
                } else {
                    sb.append((CharSequence) sb2);
                }
            }
            accessibilityEvent.setContentDescription(sb);
            setContentDescription(sb);
            return;
        }
        accessibilityEvent.setContentDescription(sb);
        setContentDescription(sb);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        jl3 jl3Var;
        if (i == 2131296262 && (jl3Var = this.H4) != null) {
            jl3Var.l5(this);
            return true;
        }
        return super.performAccessibilityAction(i, bundle);
    }

    @Override
    public final void requestLayout() {
        if (getParent() != null && getParent().isLayoutRequested()) {
            getParent().requestLayout();
        }
        super.requestLayout();
    }

    public void setArchivedPullAnimation(e39 e39Var) {
        this.i2 = e39Var;
    }

    public void setBottomClip(int i) {
        this.y1 = i;
    }

    public void setClipProgress(float f) {
        this.w1 = f;
        invalidate();
    }

    public void setCurrentDialogId(long j) {
        this.K0 = j;
    }

    public void setCustomMessage(String str) {
        if (!TextUtils.equals(this.L0, str)) {
            this.L0 = str;
            v();
            requestLayout();
        }
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.L0 = str;
    }

    public void setDialog(ch3 ch3Var) {
        this.J0 = ch3Var;
        this.o1 = 0;
        h0(0, true);
        y();
        x();
        w();
        z();
    }

    public void setDialogCellDelegate(dh3 dh3Var) {
        this.g0 = dh3Var;
    }

    public void setDialogSelected(boolean z) {
        if (this.u4 != z) {
            invalidate();
        }
        this.u4 = z;
    }

    public void setIsTransitionSupport(boolean z) {
        this.m0 = z;
    }

    public void setMoving(boolean z) {
        this.n = z;
    }

    public void setOpenBotButton(boolean z) {
        if (this.H1 == z) {
            return;
        }
        if (this.L1 == null) {
            this.L1 = new ore(rf6.M0(2131752966, null), 14.0f, pm.o());
        }
        this.H1 = z;
        this.I1.c(false);
    }

    public void setPinForced(boolean z) {
        this.F3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            v();
        }
        invalidate();
    }

    public void setPreloader(rl3 rl3Var) {
        this.w4 = rl3Var;
    }

    public void setRightFragmentOpenedProgress(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            invalidate();
        }
    }

    public void setSliding(boolean z) {
        this.A1 = z;
    }

    public void setTitleOverride(String str) {
        this.O0 = str;
    }

    public void setTopClip(int i) {
        this.x1 = i;
    }

    @Override
    public void setTranslationX(float f) {
        if (f == this.z1) {
            return;
        }
        this.z1 = f;
        a79 a79Var = this.B1;
        boolean z = true;
        if (a79Var != null && f == 0.0f) {
            a79Var.P(true, 0.0f);
            this.C1 = false;
            this.p1 = oia.m1;
            this.E1 = 0.0f;
            this.A1 = false;
        }
        float f2 = this.z1;
        if (f2 != 0.0f) {
            this.A1 = true;
        } else {
            this.F1 = 0.0f;
            this.E1 = 0.0f;
            this.D1 = false;
        }
        if (this.A1 && !this.w) {
            boolean z2 = this.D1;
            if (Math.abs(f2) < getMeasuredWidth() * 0.45f) {
                z = false;
            }
            this.D1 = z;
            if (z2 != z && this.p1 == oia.m1) {
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
        }
        invalidate();
    }

    public void setVisible(boolean z) {
        if (this.C0 != z) {
            this.C0 = z;
            if (z) {
                invalidate();
            }
        }
    }

    public final CharSequence u(CharSequence charSequence) {
        if (this.U1 > 0) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.insert(0, (CharSequence) " ");
            valueOf.setSpan(new fh3(pm.M(((this.P4 + 2) * this.U1) + 3)), 0, 1, 33);
            return valueOf;
        }
        return charSequence;
    }

    @Override
    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.K0 != 0 || this.J0 != null) {
                    h0(0, true);
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh3.v():void");
    }

    public final void w() {
        fac facVar;
        z77 z77Var = this.i1;
        if (z77Var != null && (facVar = z77Var.k) != null) {
            gac gacVar = facVar.action;
            if ((gacVar instanceof adc) && this.a1) {
                gf2 e = gf2.e(this.I0);
                long j = this.K0;
                dtb dtbVar = ((adc) gacVar).theme;
                e.q(j, gwe.c(dtbVar), dtbVar, false);
            }
        }
    }

    public final void x() {
        boolean z;
        float f;
        iqb iqbVar = this.k2;
        if (iqbVar != null && iqbVar.call_active && iqbVar.call_not_empty) {
            z = true;
        } else {
            z = false;
        }
        this.z2 = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.t1 = f;
    }

    public final void y() {
        float f;
        s8d b2;
        if (this.j2 != null && (b2 = gg7.w1(this.I0).b2(Long.valueOf(this.j2.id))) != null) {
            this.j2 = b2;
        }
        if (W()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.s1 = f;
    }

    public final void z() {
        boolean z;
        float f;
        cb cbVar;
        if (this.o0 > 0 && !this.z2 && !W() && (((cbVar = this.u2) == null || !cbVar.a.q) && !this.x0.w)) {
            z = true;
        } else {
            z = false;
        }
        this.A2 = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.p0 = f;
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (efb.A1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public hh3(Context context, boolean z) {
        this(null, context, z, zhf.w0, null);
    }
}
