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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
public class mh3 extends gg0 implements bcb, otb {
    public boolean A0;
    public boolean A1;
    public StaticLayout A2;
    public boolean A3;
    public boolean A4;
    public boolean B0;
    public boolean B1;
    public boolean B2;
    public boolean B3;
    public ValueAnimator B4;
    public boolean C0;
    public float C1;
    public float C2;
    public boolean C3;
    public long C4;
    public float D0;
    public float D1;
    public boolean D2;
    public int D3;
    public int D4;
    public boolean E;
    public ql0 E0;
    public float E1;
    public boolean E2;
    public int E3;
    public final rl3 E4;
    public boolean F;
    public boolean F0;
    public boolean F1;
    public Paint F2;
    public int F3;
    public StaticLayout F4;
    public boolean G;
    public final int G0;
    public final t51 G1;
    public Paint G2;
    public float G3;
    public int G4;
    public aka H;
    public hh3 H0;
    public final Paint H1;
    public boolean H2;
    public boolean H3;
    public int H4;
    public byte I;
    public long I0;
    public final RectF I1;
    public int I2;
    public boolean I3;
    public int I4;
    public byte J;
    public String J0;
    public mqb J1;
    public int J2;
    public int J3;
    public final jh3 J4;
    public byte K;
    public int K0;
    public boolean K1;
    public int K2;
    public LayerDrawable K3;
    public final rtb K4;
    public byte L;
    public long L0;
    public wl3 L1;
    public int L2;
    public int L3;
    public int L4;
    public final byte M;
    public String M0;
    public boolean M1;
    public int M2;
    public boolean M3;
    public byte M4;
    public final byte N;
    public int N0;
    public int N1;
    public int N2;
    public int N3;
    public int N4;
    public TLRPC.TL_forumTopic O;
    public boolean O0;
    public int O1;
    public StaticLayout O2;
    public int O3;
    public lh3 O4;
    public boolean P;
    public boolean P0;
    public String P1;
    public int P2;
    public int P3;
    public GradientDrawable P4;
    public boolean Q;
    public boolean Q0;
    public int Q1;
    public boolean Q2;
    public int Q3;
    public int Q4;
    public boolean R;
    public boolean R0;
    public k79 R1;
    public boolean R2;
    public int R3;
    public int R4;
    public boolean S;
    public int S0;
    public int S1;
    public boolean S2;
    public boolean S3;
    public Paint S4;
    public Paint T;
    public int T0;
    public boolean T1;
    public boolean T2;
    public final cn0 T3;
    public fq8 T4;
    public Paint U;
    public boolean U0;
    public Paint U1;
    public int U2;
    public ValueAnimator U3;
    public Drawable U4;
    public float V;
    public int V0;
    public final boolean[] V1;
    public int V2;
    public ValueAnimator V3;
    public int V4;
    public boolean W;
    public int W0;
    public final ImageReceiver[] W1;
    public int W2;
    public float W3;
    public Drawable W4;
    public int X0;
    public final boolean[] X1;
    public int X2;
    public float X3;
    public Drawable X4;
    public boolean Y0;
    public final boolean[] Y1;
    public int Y2;
    public StaticLayout Y3;
    public ColorFilter[] Y4;
    public int Z0;
    public final ImageReceiver Z1;
    public int Z2;
    public StaticLayout Z3;
    public int[] Z4;
    public boolean a0;
    public boolean a1;
    public dd8 a2;
    public int a3;
    public StaticLayout a4;
    public Runnable a5;
    public TextPaint b0;
    public boolean b1;
    public final oc0 b2;
    public int b3;
    public StaticLayout b4;
    public Paint c0;
    public boolean c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public zb1 d0;
    public float d1;
    public float d2;
    public int d3;
    public boolean d4;
    public ih3 e0;
    public boolean e1;
    public final gh3 e2;
    public int e3;
    public boolean e4;
    public boolean f;
    public boolean f0;
    public boolean f1;
    public p39 f2;
    public StaticLayout f3;
    public int f4;
    public boolean g0;
    public s87 g1;
    public TLRPC.User g2;
    public StaticLayout g3;
    public int g4;
    public final boolean h;
    public boolean h0;
    public ArrayList h1;
    public TLRPC.Chat h2;
    public int h3;
    public int h4;
    public Drawable[] i0;
    public boolean i1;
    public TLRPC.EncryptedChat i2;
    public StaticLayout i3;
    public int i4;
    public float j0;
    public CharSequence j1;
    public CharSequence j2;
    public final Stack j3;
    public StaticLayout j4;
    public boolean k0;
    public int k1;
    public int k2;
    public final ArrayList k3;
    public boolean k4;
    public boolean l0;
    public int l1;
    public boolean l2;
    public final Stack l3;
    public boolean l4;
    public int m0;
    public int m1;
    public TLRPC.DraftMessage m2;
    public final ArrayList m3;
    public boolean m4;
    public float n;
    public float n0;
    public boolean n1;
    public final tm n2;
    public km n3;
    public final tb n4;
    public oyb o0;
    public boolean o1;
    public boolean o2;
    public km o3;
    public final bm o4;
    public Paint p0;
    public float p1;
    public final tm p2;
    public km p3;
    public final bm p4;
    public Paint q0;
    public float q1;
    public long q2;
    public km q3;
    public byte q4;
    public boolean r;
    public boolean r0;
    public float r1;
    public za r2;
    public int r3;
    public boolean r4;
    public k79 s;
    public boolean s0;
    public float s1;
    public final boolean s2;
    public int s3;
    public final RectF s4;
    public boolean t0;
    public int t1;
    public boolean t2;
    public StaticLayout t3;
    public zl3 t4;
    public c5d u0;
    public float u1;
    public boolean u2;
    public boolean u3;
    private Path u4;
    public final eh3 v0;
    public int v1;
    public boolean v2;
    public int v3;
    public RectF v4;
    public int w;
    private Path w0;
    public int w1;
    public boolean w2;
    public int w3;
    public int w4;
    public boolean x;
    public eva x0;
    public float x1;
    public boolean x2;
    public boolean x3;
    public int x4;
    public boolean y;
    public boolean y0;
    public boolean y1;
    public int y2;
    public float y3;
    public int y4;
    public boolean z0;
    public k79 z1;
    public int z2;
    public boolean z3;
    public float z4;

    public mh3(rl3 rl3Var, Context context, boolean z, int i, rtb rtbVar) {
        super(context);
        this.h = true;
        this.y = true;
        int i2 = 0;
        this.E = false;
        this.I = (byte) 11;
        this.J = (byte) 72;
        this.K = (byte) 70;
        this.L = (byte) 76;
        this.M = (byte) 3;
        this.N = (byte) 11;
        this.V = 42.0f;
        eh3 eh3Var = new eh3(this);
        this.v0 = eh3Var;
        this.A0 = true;
        this.D0 = 0.0f;
        this.e1 = false;
        this.f1 = false;
        this.G1 = new t51(this);
        this.H1 = new Paint(1);
        this.I1 = new RectF();
        this.M1 = false;
        this.V1 = new boolean[3];
        this.W1 = new ImageReceiver[3];
        this.X1 = new boolean[3];
        this.Y1 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Z1 = imageReceiver;
        this.b2 = new oc0((rtb) null);
        this.e2 = new gh3((byte) 0);
        j63 j63Var = j63.h;
        this.n2 = new tm(this, 0L, 350L, j63Var);
        this.p2 = new tm(this, 0L, 350L, j63Var);
        this.j3 = new Stack();
        this.k3 = new ArrayList();
        this.l3 = new Stack();
        this.m3 = new ArrayList();
        this.M3 = true;
        this.T3 = new cn0(320L, this, j63Var);
        this.W3 = 1.0f;
        this.X3 = 1.0f;
        this.s4 = new RectF();
        this.y4 = -1;
        this.I4 = -1;
        this.J4 = new jh3(this);
        eh3Var.I = true;
        this.K4 = rtbVar;
        this.E4 = rl3Var;
        wtb.S(context);
        this.E = false;
        this.F = false;
        imageReceiver.q0(ol.M(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.W1;
            if (i2 < imageReceiverArr.length) {
                imageReceiverArr[i2] = new ImageReceiver(this);
                ImageReceiver imageReceiver2 = this.W1[i2];
                imageReceiver2.y = true;
                imageReceiver2.q0(ol.M(2.0f));
                this.W1[i2].A1 = true;
                i2++;
            } else {
                this.s2 = z;
                this.G0 = i;
                tb tbVar = new tb((byte) 11, context, this);
                this.n4 = tbVar;
                addView(tbVar);
                this.o4 = new bm(ol.M(22.0f), tbVar);
                this.p4 = new bm(ol.M(17.0f), this);
                this.Z1.A1 = true;
                return;
            }
        }
    }

    public static SpannableStringBuilder R(int i, CharSequence charSequence, CharSequence charSequence2) {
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

    private s87 getCaptionMessage() {
        CharSequence charSequence;
        if (this.h1 == null) {
            s87 s87Var = this.g1;
            if (s87Var == null || s87Var.z == null) {
                return null;
            }
            return s87Var;
        }
        int i = 0;
        s87 s87Var2 = null;
        for (int i2 = 0; i2 < this.h1.size(); i2++) {
            s87 s87Var3 = (s87) this.h1.get(i2);
            if (s87Var3 != null && (charSequence = s87Var3.z) != null) {
                if (!TextUtils.isEmpty(charSequence)) {
                    i++;
                }
                s87Var2 = s87Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return s87Var2;
    }

    private int getCollapsedHeight() {
        byte b;
        byte b2;
        boolean z = this.s2;
        if (!z && !lka.k1) {
            b = this.K;
        } else {
            b = this.L;
        }
        int M = ol.M(b) + 1;
        if (this.R) {
            M += ol.M(20.0f);
        }
        if (V() && ((!z && !lka.k1) || Z())) {
            if (Z()) {
                b2 = this.N;
            } else {
                b2 = this.M;
            }
            return ol.M(b2) + M;
        }
        return M;
    }

    private Paint getPaintReorderGradient() {
        int v0 = wtb.v0(wtb.d6, this.K4);
        if (this.R4 != v0 || this.S4 == null) {
            this.R4 = v0;
            if (this.S4 == null) {
                this.S4 = new Paint(1);
            }
            this.S4.setShader(new LinearGradient(0.0f, 0.0f, ol.M(24.0f), 0.0f, new int[]{0, v0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.S4;
    }

    private TextPaint getTimeTextPaint() {
        if (this.H3) {
            if (W()) {
                return wtb.I0;
            }
            return wtb.J0;
        }
        return wtb.H0;
    }

    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.O;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public final void A() {
        boolean z;
        float f;
        TLRPC.Chat chat = this.h2;
        if (chat != null && chat.call_active && chat.call_not_empty) {
            z = true;
        } else {
            z = false;
        }
        this.w2 = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.r1 = f;
    }

    public final void C() {
        float f;
        TLRPC.User X1;
        if (this.g2 != null && (X1 = yg7.s1(this.G0).X1(Long.valueOf(this.g2.id))) != null) {
            this.g2 = X1;
        }
        if (a0()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.q1 = f;
    }

    public final void F() {
        boolean z;
        float f;
        za zaVar;
        if (this.m0 > 0 && !this.w2 && !a0() && (((zaVar = this.r2) == null || !zaVar.a.q) && !this.v0.w)) {
            z = true;
        } else {
            z = false;
        }
        this.x2 = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n0 = f;
    }

    public final int I() {
        float f;
        if (Z() && !this.k0 && !this.f) {
            if (!this.s2 && !lka.k1) {
                f = 91.0f;
            } else {
                f = 86.0f;
            }
            int M = ol.M(f);
            if (this.t2) {
                M++;
            }
            if (V()) {
                return ol.M(this.N) + M;
            }
            return M;
        }
        return getCollapsedHeight();
    }

    public final void J(int i, int i2) {
        this.z4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B4 = ofFloat;
        ofFloat.setDuration(220L);
        this.B4.setInterpolator(j63.f);
        this.x4 = i;
        this.w4 = i2;
        this.B4.addUpdateListener(new ch3(this, (byte) 2));
        this.B4.addListener(new fh3(this, (byte) 2));
        this.A4 = true;
        this.B4.start();
    }

    public final boolean K(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh3.K(android.graphics.Canvas):boolean");
    }

    public final void L(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i != 0 || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                gg0.s(this.W2, this.X2, wtb.W0);
                int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.scale(f2, f2, wtb.W0.getBounds().centerX(), wtb.V0.getBounds().centerY());
                    wtb.W0.setAlpha((int) (f * 255.0f));
                }
                wtb.W0.draw(canvas);
                if (i2 != 0) {
                    canvas.restore();
                    wtb.W0.setAlpha(255);
                }
                invalidate();
            } else if (z3) {
                if (z2) {
                    gg0.s(this.Y2, this.X2, wtb.V0);
                    if (z4) {
                        canvas.save();
                        canvas.scale(f2, f2, wtb.V0.getBounds().centerX(), wtb.V0.getBounds().centerY());
                        wtb.V0.setAlpha((int) (255.0f * f));
                    } else if (i != 0) {
                        canvas.save();
                        canvas.scale(f2, f2, wtb.V0.getBounds().centerX(), wtb.V0.getBounds().centerY());
                        int i3 = (int) (255.0f * f);
                        wtb.V0.setAlpha(i3);
                        wtb.U0.setAlpha(i3);
                    }
                    wtb.V0.draw(canvas);
                    if (z4) {
                        canvas.restore();
                        canvas.save();
                        canvas.translate((1.0f - f) * ol.M(4.0f), 0.0f);
                    }
                    gg0.s(this.U2, this.X2, wtb.U0);
                    wtb.U0.draw(canvas);
                    if (z4) {
                        canvas.restore();
                        wtb.V0.setAlpha(255);
                        return;
                    } else if (i != 0) {
                        canvas.restore();
                        wtb.V0.setAlpha(255);
                        wtb.U0.setAlpha(255);
                        return;
                    } else {
                        return;
                    }
                }
                gg0.s(this.V2, this.X2, wtb.S0);
                int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i4 != 0) {
                    canvas.save();
                    canvas.scale(f2, f2, wtb.S0.getBounds().centerX(), wtb.V0.getBounds().centerY());
                    wtb.S0.setAlpha((int) (f * 255.0f));
                }
                wtb.S0.draw(canvas);
                if (i4 != 0) {
                    canvas.restore();
                    wtb.S0.setAlpha(255);
                }
            }
        }
    }

    public final void M(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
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
        int w0;
        if (!Z() && !Y()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if ((this.H3 && this.M3) || this.W3 != 1.0f) {
            if (this.T0 == 0 && !this.U0) {
                f2 = 1.0f - this.W3;
            } else {
                f2 = this.W3;
            }
            int i8 = 255;
            if (z2) {
                if (this.U == null) {
                    Paint paint2 = new Paint();
                    this.U = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.U.setStrokeWidth(ol.M(2.0f));
                    this.U.setStrokeJoin(Paint.Join.ROUND);
                    this.U.setStrokeCap(Paint.Cap.ROUND);
                }
                f3 = 1.0f;
                this.U.setColor(lo2.f(Color.alpha(w0) / 255.0f, wtb.w0(null, wtb.d6, false), lo2.o(wtb.w0(null, wtb.s9, false), 255)));
            } else {
                f3 = 1.0f;
            }
            if (this.Q && this.O.read_inbox_max_id == 0) {
                paint = this.T;
                if (paint == null) {
                    paint = new Paint();
                    this.T = paint;
                }
                if (z) {
                    i6 = wtb.Vk;
                } else {
                    i6 = wtb.Uk;
                }
                int v0 = wtb.v0(i6, this.K4);
                paint.setColor(v0);
                wtb.L0.setColor(v0);
                if (z) {
                    i7 = 30;
                } else {
                    i7 = 40;
                }
                i8 = i7;
                z4 = true;
            } else {
                if (!z && this.K0 == 0) {
                    paint = wtb.v0;
                } else {
                    paint = wtb.x0;
                }
                z4 = false;
            }
            StaticLayout staticLayout = this.Z3;
            RectF rectF3 = this.s4;
            if (staticLayout != null && this.T0 != 0) {
                paint.setAlpha((int) ((f3 - this.y3) * i8));
                wtb.L0.setAlpha((int) ((f3 - this.y3) * 255.0f));
                float f5 = f2 * 2.0f;
                if (f5 > f3) {
                    f4 = f3;
                } else {
                    f4 = f5;
                }
                float f6 = f3 - f4;
                float f7 = (i3 * f6) + (i2 * f4);
                float f8 = i;
                rectF3.set(f7, f8, (this.Q3 * f6) + (this.P3 * f4) + f7 + ol.M(12.666f), ol.M(20.666f) + i);
                if (f2 <= 0.5f) {
                    interpolation = j63.g.getInterpolation(f5);
                } else {
                    interpolation = j63.i.getInterpolation(f3 - ((f2 - 0.5f) * 2.0f));
                }
                float f9 = (interpolation * 0.1f) + f3;
                canvas.save();
                float f10 = f9 * f;
                canvas.scale(f10, f10, rectF3.centerX(), rectF3.centerY());
                if (z3) {
                    if (this.u4 == null || (rectF2 = this.v4) == null || !rectF2.equals(rectF3)) {
                        RectF rectF4 = this.v4;
                        if (rectF4 == null) {
                            this.v4 = new RectF(rectF3);
                        } else {
                            rectF4.set(rectF3);
                        }
                        Path path = this.u4;
                        if (path == null) {
                            path = new Path();
                            this.u4 = path;
                        }
                        d1e.a(path, this.v4, ol.M(10.33f));
                    }
                    canvas.drawPath(this.u4, paint);
                    if (z2) {
                        canvas.drawPath(this.u4, this.U);
                    }
                } else {
                    canvas.drawRoundRect(rectF3, ol.M(11.5f), ol.M(11.5f), paint);
                    if (z2) {
                        canvas.drawRoundRect(rectF3, ol.M(11.5f), ol.M(11.5f), this.U);
                    }
                }
                if (this.a4 != null) {
                    canvas.save();
                    canvas.translate(ol.O(6.333f) + f7, ol.O(3.0f) + f8);
                    this.a4.draw(canvas);
                    canvas.restore();
                }
                int alpha = wtb.L0.getAlpha();
                float f11 = alpha;
                wtb.L0.setAlpha((int) (f11 * f4));
                if (this.b4 != null) {
                    canvas.save();
                    float O = ol.O(6.333f) + f7;
                    if (this.S3) {
                        i5 = ol.M(17.0f);
                    } else {
                        i5 = -ol.M(17.0f);
                    }
                    canvas.translate(O, ol.O(3.0f) + (i5 * f6) + f8);
                    this.b4.draw(canvas);
                    canvas.restore();
                } else if (this.Y3 != null) {
                    canvas.save();
                    float O2 = ol.O(6.333f) + f7;
                    if (this.S3) {
                        i4 = ol.M(17.0f);
                    } else {
                        i4 = -ol.M(17.0f);
                    }
                    canvas.translate(O2, ol.O(3.0f) + (i4 * f6) + f8);
                    this.Y3.draw(canvas);
                    canvas.restore();
                }
                if (this.Z3 != null) {
                    wtb.L0.setAlpha((int) (f11 * f6));
                    canvas.save();
                    float O3 = ol.O(6.333f) + f7;
                    if (this.S3) {
                        M = -ol.M(17.0f);
                    } else {
                        M = ol.M(17.0f);
                    }
                    canvas.translate(O3, ol.O(3.0f) + (M * f4) + f8);
                    this.Z3.draw(canvas);
                    canvas.restore();
                }
                wtb.L0.setAlpha(alpha);
                canvas.restore();
            } else {
                if (this.T0 != 0) {
                    staticLayout = this.Y3;
                }
                paint.setAlpha((int) ((f3 - this.y3) * i8));
                wtb.L0.setAlpha((int) ((f3 - this.y3) * 255.0f));
                float f12 = i;
                rectF3.set(i2, f12, ol.M(12.666f) + this.P3 + i2, ol.M(20.666f) + i);
                int save = canvas.save();
                if (f != f3) {
                    canvas.scale(f, f, rectF3.centerX(), rectF3.centerY());
                }
                if (f2 != f3) {
                    canvas.scale(f2, f2, rectF3.centerX(), rectF3.centerY());
                }
                if (z3) {
                    if (this.u4 == null || (rectF = this.v4) == null || !rectF.equals(rectF3)) {
                        RectF rectF5 = this.v4;
                        if (rectF5 == null) {
                            this.v4 = new RectF(rectF3);
                        } else {
                            rectF5.set(rectF3);
                        }
                        Path path2 = this.u4;
                        if (path2 == null) {
                            path2 = new Path();
                            this.u4 = path2;
                        }
                        d1e.a(path2, this.v4, ol.M(10.33f));
                    }
                    canvas.drawPath(this.u4, paint);
                    if (z2) {
                        canvas.drawPath(this.u4, this.U);
                    }
                } else {
                    canvas.drawRoundRect(rectF3, ol.M(11.5f), ol.M(11.5f), paint);
                    if (z2) {
                        canvas.drawRoundRect(rectF3, ol.M(11.5f), ol.M(11.5f), this.U);
                    }
                }
                if (staticLayout != null) {
                    canvas.save();
                    canvas.translate(ol.M(6.333f) + i2, ol.O(3.0f) + f12);
                    staticLayout.draw(canvas);
                    canvas.restore();
                }
                canvas.restoreToCount(save);
            }
            if (z4) {
                wtb.L0.setColor(wtb.w0(null, wtb.W8, false));
            }
        }
    }

    public boolean N() {
        return false;
    }

    public final java.lang.CharSequence P() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh3.P():java.lang.CharSequence");
    }

    public final java.lang.CharSequence Q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh3.Q():java.lang.CharSequence");
    }

    public final CharSequence S() {
        lh3 lh3Var = this.O4;
        if (lh3Var == null) {
            lh3Var = new lh3(this);
            this.O4 = lh3Var;
        }
        lh3Var.a(this.G0, this.g1, this.h2);
        this.O4.getClass();
        lh3 lh3Var2 = this.O4;
        this.N4 = lh3Var2.c;
        this.g0 = lh3Var2.d;
        return lh3Var2.g;
    }

    public final ColorFilter T(int i, int i2) {
        ColorFilter[] colorFilterArr = this.Y4;
        if (colorFilterArr == null) {
            this.Z4 = new int[4];
            colorFilterArr = new ColorFilter[4];
            this.Y4 = colorFilterArr;
        }
        if (i2 != this.Z4[i] || colorFilterArr[i] == null) {
            this.Z4[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.Y4[i];
    }

    public final SpannableStringBuilder U(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence charSequence2;
        CharSequence K2;
        TLRPC.Message message;
        CharSequence charSequence3;
        int size;
        String G;
        int size2;
        String M0;
        boolean z2;
        CharSequence charSequence4;
        String str2;
        SpannableStringBuilder valueOf;
        s87 captionMessage = getCaptionMessage();
        s87 s87Var = this.g1;
        Paint.FontMetricsInt fontMetricsInt = null;
        if (s87Var != null) {
            charSequence2 = s87Var.v;
        } else {
            charSequence2 = null;
        }
        this.f0 = true;
        if (!TextUtils.isEmpty(str)) {
            return R(i, str, charSequence);
        }
        s87 s87Var2 = this.g1;
        TLRPC.Message message2 = s87Var2.k;
        int i2 = 0;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence5 = s87Var2.w;
            if (charSequence5 == null || ((message2.action instanceof TLRPC.TL_messageActionTopicCreate) && this.Q)) {
                charSequence5 = s87Var2.v;
            }
            if (s87.D4(s87Var2)) {
                valueOf = R(i, charSequence5, charSequence);
                if (this.g1.i2[0] instanceof gr4) {
                    int i3 = this.G0;
                    TLRPC.TL_forumTopic f = yg7.s1(i3).h4.f(-s87.B0(this.g1.k), s87.b2(i3, this.g1.k, true, false));
                    if (f != null) {
                        ((gr4) this.g1.i2[0]).b(f.icon_color);
                    }
                }
            } else {
                this.f0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence5);
            }
            if (z) {
                x(valueOf);
            }
            return valueOf;
        } else if (captionMessage != null && (charSequence4 = captionMessage.z) != null) {
            String charSequence6 = charSequence4.toString();
            if (!this.W) {
                str2 = "";
            } else if (s87.K4(captionMessage.k)) {
                str2 = "📹 ";
            } else if (s87.Q4(captionMessage.k)) {
                str2 = "🎤 ";
            } else if (captionMessage.I3()) {
                str2 = "🎧 ";
            } else if (s87.R3(captionMessage.k)) {
                str2 = "🖼 ";
            } else {
                str2 = "📎 ";
            }
            if (captionMessage.r2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.c2;
                int measuredWidth = getMeasuredWidth() - ol.M(this.J + 47);
                if (this.a0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.b0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.b0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.b2) {
                    charSequence7 = ol.R(charSequence7, (String) captionMessage.a2.get(0), measuredWidth, this.b0);
                }
                return new SpannableStringBuilder(str2).append(charSequence7);
            }
            int length = charSequence6.length();
            CharSequence charSequence8 = charSequence6;
            if (length > 150) {
                charSequence8 = charSequence6.subSequence(0, 150);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.U5();
            gw6.h(captionMessage.k.entities, charSequence8, spannableString, 264);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.b0;
                if (textPaint != null) {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                gw6.a(fontMetricsInt, spannableString, arrayList);
            }
            CharSequence append = new SpannableStringBuilder(str2).append(ol.K2(spannableString));
            if (z) {
                append = x(append);
            }
            return R(i, append, charSequence);
        } else {
            TL_iv.RichMessage richMessage = message2.rich_message;
            rtb rtbVar = this.K4;
            if (richMessage != null) {
                if (richMessage.blocks.size() == 1) {
                    z2 = s87.O2(this.g1.k.rich_message.blocks.get(0));
                } else {
                    z2 = false;
                }
                SpannableStringBuilder R = R(i, this.g1.v, charSequence);
                if (z2 && !Z()) {
                    try {
                        zq4 zq4Var = new zq4(wtb.p9, rtbVar);
                        if (this.a0) {
                            i2 = charSequence.length() + 2;
                        }
                        R.setSpan(zq4Var, i2, R.length(), 33);
                        return R;
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                }
                return R;
            } else if (message2.media != null && !s87Var2.F3()) {
                this.b0 = wtb.G0[this.F0 ? 1 : 0];
                int i4 = wtb.o9;
                s87 s87Var3 = this.g1;
                TLRPC.MessageMedia messageMedia = s87Var3.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                    TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
                    if (tL_textWithEntities != null && tL_textWithEntities.entities != null) {
                        SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                        gw6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString2, -1);
                        gw6.a(wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString2, tL_messageMediaPoll.poll.question.entities);
                        charSequence3 = th3.a(2131231058, spannableString2, true);
                    } else {
                        charSequence3 = th3.a(2131231058, tL_textWithEntities.text, true);
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
                    if (tL_textWithEntities3 != null && tL_textWithEntities3.entities != null) {
                        SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                        TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                        gw6.h(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString3, -1);
                        gw6.a(wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString3, tL_messageMediaToDo.todo.title.entities);
                        charSequence3 = th3.a(2131231052, spannableString3, true);
                    } else {
                        charSequence3 = th3.a(2131231052, tL_textWithEntities3.text, true);
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
                    charSequence3 = th3.a(2131231053, messageMedia.game.title, true);
                } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
                    charSequence3 = messageMedia.title;
                } else if (s87Var3.D == 14) {
                    charSequence3 = z00.j("🎧 \u2068", s87Var3.w1(true), " - ", this.g1.y1(true), "\u2069");
                } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                    int size3 = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
                    if (this.T1) {
                        if (size3 > 1) {
                            M0 = of6.G(size3, "Media", new Object[0]);
                        } else {
                            M0 = of6.M0(2131753918, null);
                        }
                    } else if (size3 > 1) {
                        M0 = of6.G(size3, "Photos", new Object[0]);
                    } else {
                        M0 = of6.M0(2131753933, null);
                    }
                    charSequence3 = e5b.T0(of6.a0(null, null, 2131753934, M0));
                    i4 = wtb.p9;
                } else if (this.S1 > 1) {
                    boolean z3 = this.T1;
                    ArrayList arrayList2 = this.h1;
                    if (z3) {
                        if (arrayList2 == null) {
                            size2 = 0;
                        } else {
                            size2 = arrayList2.size();
                        }
                        G = of6.G(size2, "Media", new Object[0]);
                    } else {
                        if (arrayList2 == null) {
                            size = 0;
                        } else {
                            size = arrayList2.size();
                        }
                        G = of6.G(size, "Photos", new Object[0]);
                    }
                    charSequence3 = G;
                    i4 = wtb.p9;
                } else {
                    charSequence3 = charSequence2.toString();
                    i4 = wtb.p9;
                }
                if (charSequence3 instanceof String) {
                    charSequence3 = ((String) charSequence3).replace('\n', ' ');
                }
                if (z) {
                    charSequence3 = x(charSequence3);
                }
                SpannableStringBuilder R2 = R(i, charSequence3, charSequence);
                if (!Z()) {
                    try {
                        zq4 zq4Var2 = new zq4(i4, rtbVar);
                        if (this.a0) {
                            i2 = charSequence.length() + 2;
                        }
                        R2.setSpan(zq4Var2, i2, R2.length(), 33);
                        return R2;
                    } catch (Exception e2) {
                        ue4.g(e2, true);
                    }
                }
                return R2;
            } else {
                s87 s87Var4 = this.g1;
                String str3 = s87Var4.k.message;
                if (str3 != null) {
                    if (s87Var4.r2()) {
                        CharSequence charSequence9 = this.g1.c2;
                        K2 = str3;
                        if (charSequence9 != null) {
                            K2 = charSequence9;
                        }
                        int measuredWidth2 = getMeasuredWidth() - ol.M(this.J + 33);
                        if (this.a0) {
                            if (!TextUtils.isEmpty(charSequence)) {
                                measuredWidth2 = (int) (measuredWidth2 - this.b0.measureText(charSequence.toString()));
                            }
                            measuredWidth2 = (int) (measuredWidth2 - this.b0.measureText(": "));
                        }
                        if (measuredWidth2 > 0) {
                            K2 = ol.R(K2, (String) this.g1.a2.get(0), measuredWidth2, this.b0);
                        }
                    } else {
                        int length2 = str3.length();
                        CharSequence charSequence10 = str3;
                        if (length2 > 150) {
                            charSequence10 = str3.subSequence(0, 150);
                        }
                        K2 = ol.K2(charSequence10);
                    }
                    ?? spannableString4 = new SpannableString(K2);
                    s87 s87Var5 = this.g1;
                    if (s87Var5 != null) {
                        s87Var5.U5();
                    }
                    s87 s87Var6 = this.g1;
                    Pattern pattern = gw6.U1;
                    gw6.h(s87Var6.k.entities, s87Var6.v, spannableString4, 264);
                    s87 s87Var7 = this.g1;
                    if (s87Var7 != null && (message = s87Var7.k) != null) {
                        ArrayList<TLRPC.MessageEntity> arrayList3 = message.entities;
                        TextPaint textPaint2 = this.b0;
                        if (textPaint2 != null) {
                            fontMetricsInt = textPaint2.getFontMetricsInt();
                        }
                        gw6.a(fontMetricsInt, spannableString4, arrayList3);
                    }
                    if (z) {
                        spannableString4 = x(spannableString4);
                    }
                    return R(i, spannableString4, charSequence);
                }
                return new SpannableStringBuilder();
            }
        }
    }

    public final boolean V() {
        c5d c5dVar = this.u0;
        if (c5dVar != null && !((ArrayList) c5dVar.d).isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean W() {
        if (ne2.Y(this.h2)) {
            return !this.f1;
        }
        if (this.Q) {
            return this.b1;
        }
        TLRPC.Chat chat = this.h2;
        if (chat != null && chat.forum && this.O == null) {
            if (!this.e1) {
                return true;
            }
            return false;
        }
        return this.a1;
    }

    public final boolean X() {
        if (this.K0 > 0) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        if (this.K0 != 0) {
            return true;
        }
        return false;
    }

    public boolean Z() {
        TLRPC.Chat chat;
        if (!X() && !this.Q0 && (chat = this.h2) != null) {
            if (!chat.forum) {
                if (ne2.p0(chat)) {
                    if (!ne2.A(this.G0, this.h2, 24)) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            if (!this.Q) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean a0() {
        TLRPC.User user;
        if (!Z() && !this.v0.w && (user = this.g2) != null && !user.self) {
            TLRPC.UserStatus userStatus = user.status;
            int i = this.G0;
            if (userStatus == null || userStatus.expires > 0 || !yg7.s1(i).a0.containsKey(Long.valueOf(this.g2.id))) {
                TLRPC.UserStatus userStatus2 = this.g2.status;
                if (userStatus2 != null && userStatus2.expires > ConnectionsManager.getInstance(i).getCurrentTime()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Y8));
        hashSet.add(Integer.valueOf(wtb.i9));
        hashSet.add(Integer.valueOf(wtb.g9));
        hashSet.add(Integer.valueOf(wtb.o9));
        hashSet.add(Integer.valueOf(wtb.X8));
        hashSet.add(Integer.valueOf(wtb.j9));
        hashSet.add(Integer.valueOf(wtb.p9));
        hashSet.add(Integer.valueOf(wtb.k9));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.k7));
        hashSet.add(Integer.valueOf(wtb.d9));
        hashSet.add(Integer.valueOf(wtb.c9));
        hashSet.add(Integer.valueOf(wtb.Y5));
        hashSet.add(Integer.valueOf(wtb.s9));
        hashSet.add(Integer.valueOf(wtb.Z8));
        hashSet.add(Integer.valueOf(wtb.n9));
        hashSet.add(Integer.valueOf(wtb.m9));
        hashSet.add(Integer.valueOf(wtb.l9));
        hashSet.add(Integer.valueOf(wtb.h9));
        hashSet.add(Integer.valueOf(wtb.z9));
        hashSet.add(Integer.valueOf(wtb.Fi));
        hashSet.add(Integer.valueOf(wtb.Ji));
        hashSet.add(Integer.valueOf(wtb.V8));
        hashSet.add(Integer.valueOf(wtb.U8));
        hashSet.add(Integer.valueOf(wtb.Ck));
        hashSet.add(Integer.valueOf(wtb.Dk));
        hashSet.add(Integer.valueOf(wtb.T8));
        hashSet.add(Integer.valueOf(wtb.Vk));
        hashSet.add(Integer.valueOf(wtb.Uk));
        hashSet.add(Integer.valueOf(wtb.W8));
    }

    public final boolean b0(float f) {
        if (!of6.a0) {
            if (f >= 0.0f && f < ol.M(60.0f)) {
                return true;
            }
            return false;
        } else if (f >= getMeasuredWidth() - ol.M(60.0f) && f < getMeasuredWidth()) {
            return true;
        } else {
            return false;
        }
    }

    public final void c0(boolean z, boolean z2) {
        if ((!getIsPinned() && z) || this.z3 == z) {
            if (!getIsPinned()) {
                this.z3 = false;
                return;
            }
            return;
        }
        this.z3 = z;
        float f = 1.0f;
        if (z2) {
            if (z) {
                f = 0.0f;
            }
            this.y3 = f;
        } else {
            if (!z) {
                f = 0.0f;
            }
            this.y3 = f;
        }
        invalidate();
    }

    public final void d0() {
        float f;
        boolean z = lka.l1;
        this.n1 = z;
        float f2 = 1.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.E1 = f;
        this.b2.o = f;
        this.u1 = 0.0f;
        this.y1 = false;
        if (!getIsPinned() || !this.z3) {
            f2 = 0.0f;
        }
        this.y3 = f2;
        this.x3 = true;
        this.p1 = 0.0f;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        bm bmVar = this.o4;
        if (bmVar != null && this.x3) {
            bmVar.a();
        }
        bm bmVar2 = this.p4;
        if (bmVar2 != null && this.x3) {
            bmVar2.a();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.Q && !this.G && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.v0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(boolean z, boolean z2) {
        if (this.r2 == null) {
            if (!z) {
                return;
            }
            za zaVar = new za(this, getContext(), this.K4, (byte) 1);
            this.r2 = zaVar;
            zaVar.b(-1, wtb.d6, wtb.k7);
            this.r2.setDrawUnchecked(false);
            this.r2.setDrawBackgroundAsArc(3);
            addView(this.r2);
        }
        this.r2.a(z, z2);
        F();
    }

    public final void f0(long j, s87 s87Var, int i, boolean z, boolean z2) {
        int i2;
        boolean z3;
        if (this.I0 != j) {
            this.y4 = -1;
        }
        this.I0 = j;
        this.C4 = System.currentTimeMillis();
        this.g1 = s87Var;
        this.v2 = z;
        this.O0 = false;
        this.S0 = i;
        if (s87Var != null) {
            int i3 = s87Var.k.edit_date;
        }
        this.T0 = 0;
        this.U0 = false;
        if (s87Var != null) {
            i2 = s87Var.e1();
        } else {
            i2 = 0;
        }
        this.m1 = i2;
        this.V0 = 0;
        this.W0 = 0;
        this.X0 = 0;
        if (s87Var != null && s87Var.E4()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.Y0 = z3;
        s87 s87Var2 = this.g1;
        if (s87Var2 != null) {
            this.Z0 = s87Var2.k.send_state;
        }
        k0(0, z2);
    }

    public final void g0(TLRPC.Dialog dialog, int i, int i2) {
        boolean z;
        boolean z2;
        if (this.I0 != dialog.id) {
            ValueAnimator valueAnimator = this.B4;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.B4.cancel();
            }
            this.A4 = false;
            this.y4 = -1;
        }
        this.I0 = dialog.id;
        this.C4 = System.currentTimeMillis();
        this.O0 = true;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            this.L0 = dialog.community_id;
        } else {
            this.L0 = 0L;
        }
        if (dialog instanceof TLRPC.TL_dialogFolder) {
            this.K0 = ((TLRPC.TL_dialogFolder) dialog).folder.id;
            p39 p39Var = this.f2;
            if (p39Var != null) {
                p39Var.H = this;
                p39Var.h();
            }
        } else {
            this.K0 = 0;
        }
        this.k1 = i;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        Runnable runnable = this.a5;
        if (runnable != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2) {
            if (!z) {
                if (runnable != null) {
                    runnable.run();
                    this.a5 = null;
                }
            } else {
                this.a5 = ds7.f(this.G0).h(this, ds7.j3, new l9d(this, (byte) 1));
            }
        }
        if (this.u0 == null) {
            this.u0 = new c5d(this);
        }
        this.l1 = i2;
        this.m1 = 0;
        if (k0(0, false)) {
            requestLayout();
        }
        C();
        A();
        z();
        F();
    }

    public float getClipProgress() {
        return this.u1;
    }

    public int getCurrentDialogFolderId() {
        return this.K0;
    }

    public long getDialogId() {
        return this.I0;
    }

    public boolean getHasUnread() {
        if (this.T0 == 0 && !this.U0) {
            return false;
        }
        return true;
    }

    public boolean getIsMuted() {
        return this.a1;
    }

    public boolean getIsPinned() {
        if (!this.B3 && !this.C3) {
            return false;
        }
        return true;
    }

    public s87 getMessage() {
        return this.g1;
    }

    public int getMessageId() {
        return this.m1;
    }

    public java.lang.String getMessageNameString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh3.getMessageNameString():java.lang.String");
    }

    public long getStarsPrice() {
        return this.q2;
    }

    @Override
    public float getTranslationX() {
        return this.x1;
    }

    public final void h0(TLRPC.TL_forumTopic tL_forumTopic, long j, s87 s87Var, boolean z, boolean z2) {
        boolean z3;
        p39 p39Var;
        this.O = tL_forumTopic;
        if (tL_forumTopic != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.Q = z3;
        if (this.I0 != j) {
            this.y4 = -1;
        }
        Drawable drawable = s87Var.i2[0];
        if (drawable instanceof gr4) {
            ((gr4) drawable).b(tL_forumTopic.icon_color);
        }
        this.I0 = j;
        this.C4 = System.currentTimeMillis();
        this.g1 = s87Var;
        this.O0 = false;
        this.h0 = z;
        this.S0 = s87Var.k.date;
        this.U0 = false;
        this.m1 = s87Var.e1();
        this.Y0 = s87Var.E4();
        s87 s87Var2 = this.g1;
        if (s87Var2 != null) {
            this.Z0 = s87Var2.k.send_state;
        }
        if (!z2) {
            this.y4 = -1;
        }
        if (tL_forumTopic != null) {
            this.h1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.O;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (p39Var = this.f2) != null) {
            p39Var.H = this;
            p39Var.h();
        }
        k0(0, z2);
    }

    public final void i0(int i, s87 s87Var) {
        boolean z;
        boolean z2;
        int i2;
        String str;
        float f;
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = s87Var.p0;
        TLObject tLObject = s87Var.n0;
        if (s87Var.x4()) {
            TL_stories.StoryItem storyItem = s87Var.k.media.storyItem;
            if (storyItem != null && (messageMedia = storyItem.media) != null) {
                TLRPC.Document document = messageMedia.document;
                if (document != null) {
                    arrayList = document.thumbs;
                    tLObject = document;
                } else {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        arrayList = photo.sizes;
                        tLObject = photo;
                    }
                }
            } else {
                return;
            }
        }
        TLRPC.PhotoSize S = pe4.S(arrayList);
        TLRPC.PhotoSize photoSize = null;
        if (S == null) {
            S = pe4.x(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize x = pe4.x(arrayList, ol.Z0(false), false, null, true);
        if (S != x) {
            photoSize = x;
        }
        if (photoSize == null || !ms3.q(this.G0).d(s87Var)) {
            photoSize = S;
        }
        if (S != null) {
            if (!this.T1 && !s87.K4(s87Var.k) && !s87Var.g4()) {
                z = false;
            } else {
                z = true;
            }
            this.T1 = z;
            int i3 = this.S1;
            if (i3 < 3) {
                this.S1 = i3 + 1;
                if ((s87.K4(s87Var.k) || s87Var.g4()) && !s87Var.t2()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.X1[i] = z2;
                this.Y1[i] = s87Var.t2();
                if (s87Var.D == 1 && photoSize != null) {
                    i2 = photoSize.size;
                } else {
                    i2 = 0;
                }
                if (s87Var.t2()) {
                    str = "5_5_b";
                } else {
                    str = "20_20";
                }
                ImageReceiver[] imageReceiverArr = this.W1;
                imageReceiverArr[i].Z(cr5.f(photoSize, tLObject), str, cr5.f(S, tLObject), str, null, i2, null, s87Var, 0);
                ImageReceiver imageReceiver = imageReceiverArr[i];
                if (s87Var.g4()) {
                    f = 18.0f;
                } else {
                    f = 2.0f;
                }
                imageReceiver.q0(ol.M(f));
                this.W = false;
            }
        }
    }

    @Override
    public final void invalidate() {
        if (gib.x1) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable != this.z1 && drawable != wtb.u1) {
            super.invalidateDrawable(drawable);
        } else {
            invalidate(drawable.getBounds());
        }
    }

    public final void j0() {
        p39 p39Var = this.f2;
        if (p39Var != null) {
            if (this.Q) {
                p39Var.K = ol.M(24.0f);
                this.f2.L = ol.M(24.0f);
                this.f2.M = 0.0f;
            } else {
                eh3 eh3Var = this.v0;
                RectF rectF = eh3Var.F;
                RectF rectF2 = eh3Var.F;
                p39Var.K = rectF.centerY();
                this.f2.L = rectF2.centerX();
                this.f2.M = rectF2.width() / 2.0f;
                if (!yg7.s1(this.G0).O1().h.isEmpty()) {
                    this.f2.M -= ol.O(3.5f);
                }
                p39 p39Var2 = this.f2;
                this.Z1.q();
                p39Var2.getClass();
            }
            p39 p39Var3 = this.f2;
            if (!p39Var3.E && p39Var3.I != null) {
                AnimatorSet animatorSet = p39Var3.B;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    p39Var3.B.cancel();
                }
                p39Var3.E = true;
                p39Var3.F = true;
                p39Var3.D = 0.0f;
                p39Var3.I.getTranslationY();
                Typeface typeface = ol.a;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new n39(p39Var3, (byte) 3));
                ofFloat.setInterpolator(j63.h);
                ofFloat.setDuration(250L);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new n39(p39Var3, (byte) 4));
                j63 j63Var = j63.j;
                ofFloat2.setInterpolator(j63Var);
                ofFloat2.setDuration(150L);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat3.addUpdateListener(new n39(p39Var3, (byte) 5));
                ofFloat3.setInterpolator(j63Var);
                ofFloat3.setDuration(135L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                p39Var3.B = animatorSet2;
                animatorSet2.addListener(new jb8(p39Var3, (byte) 26));
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playSequentially(ofFloat2, ofFloat3);
                animatorSet3.setStartDelay(180L);
                p39Var3.B.playTogether(ofFloat, animatorSet3);
                p39Var3.B.start();
            }
        }
    }

    public final boolean k0(int r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh3.k0(int, boolean):boolean");
    }

    public final void l0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh3.l0():void");
    }

    public final void m0(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.a5 != null && this.g2 != null) {
            requirementToContact = yg7.s1(this.G0).O2(this.g2.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.o2 == z3 && this.q2 == uh3.j(requirementToContact)) {
            return;
        }
        this.o2 = z3;
        this.q2 = uh3.j(requirementToContact);
        if (!z) {
            this.n2.f(this.o2, true);
            if (this.q2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.p2.f(z2, true);
        }
        invalidate();
    }

    public final void n0() {
        StaticLayout staticLayout;
        int i;
        if (this.S1 > 0) {
            if (Z()) {
                staticLayout = this.i3;
            } else {
                staticLayout = this.f3;
            }
            if (Z()) {
                i = this.d3;
            } else {
                i = this.c3;
            }
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        kh3[] kh3VarArr = (kh3[]) ((Spanned) text).getSpans(0, text.length(), kh3.class);
                        boolean[] zArr = this.V1;
                        if (kh3VarArr != null && kh3VarArr.length > 0) {
                            int spanStart = ((Spanned) text).getSpanStart(kh3VarArr[0]);
                            if (spanStart < 0) {
                                spanStart = 0;
                            }
                            int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                            if (ceil != 0 && !this.y0 && !this.z0) {
                                ceil += ol.M(3.0f);
                            }
                            for (int i2 = 0; i2 < this.S1; i2++) {
                                this.W1[i2].L0 = i + ceil + ol.M((this.M4 + 2) * i2);
                                zArr[i2] = true;
                            }
                            return;
                        }
                        for (int i3 = 0; i3 < 3; i3++) {
                            zArr[i3] = false;
                        }
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            }
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Z1.I();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.W1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].I();
            i++;
        }
        d0();
        this.n3 = om.update(0, this, this.n3, this.f3);
        this.o3 = om.update(0, this, this.o3, this.t3);
        this.p3 = om.update(0, this, this.p3, this.i3);
        this.q3 = om.update(0, this, this.q3, this.A2);
        bm bmVar = this.o4;
        if (bmVar != null) {
            bmVar.a();
        }
        bm bmVar2 = this.p4;
        if (bmVar2 != null) {
            bmVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        float f;
        super.onDetachedFromWindow();
        this.y1 = false;
        this.B1 = false;
        this.C1 = 0.0f;
        this.x3 = false;
        if (getIsPinned() && this.z3) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.y3 = f;
        this.Z1.K();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.W1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].K();
            i++;
        }
        k79 k79Var = this.z1;
        if (k79Var != null) {
            k79Var.stop();
            this.z1.P(true, 0.0f);
            this.z1.setCallback(null);
            this.z1 = null;
            this.A1 = false;
        }
        zl3 zl3Var = this.t4;
        if (zl3Var != null) {
            zl3Var.d.remove(Long.valueOf(this.I0));
        }
        bm bmVar = this.o4;
        if (bmVar != null) {
            bmVar.b();
        }
        bm bmVar2 = this.p4;
        if (bmVar2 != null) {
            bmVar2.b();
        }
        om.release(this, this.n3);
        om.release(this, this.o3);
        om.release(this, this.p3);
        om.release(this, this.q3);
        this.v0.g();
        this.d0 = null;
    }

    @Override
    public void onDraw(android.graphics.Canvas r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        p39 p39Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (Y() && (p39Var = this.f2) != null && lka.l1 && p39Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!Y() && this.E4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296262, of6.M0(2131754936, null)));
            }
        }
        za zaVar = this.r2;
        if (zaVar != null && zaVar.a.q) {
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.j0 == 0.0f && !this.Q && !this.G && this.v0.a(this, motionEvent)) {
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
        if (this.I0 != 0 || this.H0 != null) {
            tb tbVar = this.n4;
            if (tbVar != null) {
                tbVar.layout(0, 0, ol.M(22.0f), ol.M(22.0f));
            }
            if (this.r2 != null) {
                byte b2 = this.J;
                boolean z2 = this.s2;
                if (!z2 && !lka.k1) {
                    b = 27;
                } else {
                    b = 29;
                }
                int M2 = ol.M(b2 - b);
                if (this.l0) {
                    i6 = ol.M(8.0f);
                    M = (getMeasuredHeight() - this.r2.getMeasuredHeight()) >> 1;
                } else {
                    if (of6.a0) {
                        M2 = (i3 - i) - M2;
                    }
                    float f = this.V;
                    if (!z2 && !lka.k1) {
                        i5 = 0;
                    } else {
                        i5 = 6;
                    }
                    int i7 = M2;
                    M = ol.M(f + i5);
                    i6 = i7;
                }
                za zaVar = this.r2;
                zaVar.layout(i6, M, zaVar.getMeasuredWidth() + i6, this.r2.getMeasuredHeight() + M);
            }
            int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
            if (measuredWidth == this.L4 && !this.B0) {
                return;
            }
            this.B0 = false;
            this.L4 = measuredWidth;
            try {
                y();
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b;
        byte b2;
        tb tbVar = this.n4;
        if (tbVar != null) {
            tbVar.measure(View.MeasureSpec.makeMeasureSpec(ol.M(22.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(22.0f), 1073741824));
        }
        za zaVar = this.r2;
        if (zaVar != null) {
            zaVar.measure(View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), 1073741824));
        }
        if (this.Q) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.s2;
            if (!z && !lka.k1) {
                b = this.K;
            } else {
                b = this.L;
            }
            if (V() && ((!z && !lka.k1) || Z())) {
                if (Z()) {
                    b2 = this.N;
                } else {
                    b2 = this.M;
                }
            } else {
                b2 = 0;
            }
            setMeasuredDimension(size, ol.M(b + b2) + (this.t2 ? 1 : 0));
            this.R = false;
            if (this.Q && !V()) {
                y();
                if (this.S) {
                    this.R = true;
                    y();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), I());
        this.v1 = 0;
        this.w1 = getMeasuredHeight();
    }

    @Override
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        int length;
        s87 captionMessage;
        TLRPC.User X1;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.M0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.K0 == 1) {
            sb.append(of6.M0(2131754121, null));
            sb.append(". ");
        } else {
            if (this.i2 != null) {
                sb.append(of6.M0(2131754772, null));
                sb.append(". ");
            }
            if (this.Q && this.O != null) {
                sb.append(of6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.O.title);
                sb.append(". ");
            } else {
                TLRPC.User user = this.g2;
                if (user != null) {
                    if (lhc.B(user)) {
                        sb.append(of6.M0(2131745980, null));
                    } else if (lhc.u(this.g2)) {
                        sb.append(of6.M0(2131754237, null));
                    } else {
                        if (this.g2.bot) {
                            sb.append(of6.M0(2131753141, null));
                            sb.append(". ");
                        }
                        TLRPC.User user2 = this.g2;
                        if (user2.self) {
                            sb.append(of6.M0(2131745616, null));
                        } else {
                            sb.append(ix2.m(0, user2.first_name, user2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    TLRPC.Chat chat = this.h2;
                    if (chat != null) {
                        if (chat.broadcast) {
                            sb.append(of6.M0(2131754900, null));
                        } else {
                            sb.append(of6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.h2.title);
                        sb.append(". ");
                    }
                }
            }
        }
        if (this.k4) {
            sb.append(of6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.a1) {
            sb.append(of6.M0(2131754824, null));
            sb.append(". ");
        }
        if (a0()) {
            sb.append(of6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.T0;
        if (i > 0) {
            sb.append(of6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.V0;
        if (i2 > 0) {
            sb.append(of6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.W0 > 0) {
            sb.append(of6.M0(2131754836, null));
            sb.append(". ");
        }
        s87 s87Var = this.g1;
        if (s87Var != null && this.K0 == 0) {
            int i3 = this.S0;
            if (i3 == 0) {
                i3 = s87Var.k.date;
            }
            String s = of6.s(i3, true);
            if (this.g1.N3()) {
                sb.append(of6.a0("AccDescrSentDate", null, 2131754760, s));
            } else {
                sb.append(of6.a0("AccDescrReceivedDate", null, 2131754784, s));
            }
            sb.append(". ");
            if (this.h2 != null && !this.g1.N3() && this.g1.p3() && this.g1.k.action == null && (X1 = yg7.s1(this.G0).X1(Long.valueOf(this.g1.k.from_id.user_id))) != null) {
                sb.append(ix2.m(0, X1.first_name, X1.last_name));
                sb.append(". ");
            }
            if (this.i2 == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.g1.v);
                if (!this.g1.F3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
                    if (sb2.length() > 0) {
                        sb2.append(". ");
                    }
                    sb2.append(captionMessage.z);
                }
                StaticLayout staticLayout = this.f3;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        rl3 rl3Var;
        if (i == 2131296262 && (rl3Var = this.E4) != null) {
            rl3Var.c5(this);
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

    public void setArchivedPullAnimation(p39 p39Var) {
        this.f2 = p39Var;
    }

    public void setBottomClip(int i) {
        this.w1 = i;
    }

    public void setClipProgress(float f) {
        this.u1 = f;
        invalidate();
    }

    public void setCurrentDialogId(long j) {
        this.I0 = j;
    }

    public void setCustomMessage(String str) {
        if (!TextUtils.equals(this.J0, str)) {
            this.J0 = str;
            y();
            requestLayout();
        }
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.J0 = str;
    }

    public void setDialog(hh3 hh3Var) {
        this.H0 = hh3Var;
        this.m1 = 0;
        k0(0, true);
        C();
        A();
        z();
        F();
    }

    public void setDialogCellDelegate(ih3 ih3Var) {
        this.e0 = ih3Var;
    }

    public void setDialogSelected(boolean z) {
        if (this.r4 != z) {
            invalidate();
        }
        this.r4 = z;
    }

    public void setIsTransitionSupport(boolean z) {
        this.k0 = z;
    }

    public void setMoving(boolean z) {
        this.r = z;
    }

    public void setOpenBotButton(boolean z) {
        if (this.F1 == z) {
            return;
        }
        if (this.J1 == null) {
            this.J1 = new mqb(of6.M0(2131752996, null), 14.0f, ol.o());
        }
        this.F1 = z;
        this.G1.c(false);
    }

    public void setPinForced(boolean z) {
        this.C3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            y();
        }
        invalidate();
    }

    public void setPreloader(zl3 zl3Var) {
        this.t4 = zl3Var;
    }

    public void setRightFragmentOpenedProgress(float f) {
        if (this.j0 != f) {
            this.j0 = f;
            invalidate();
        }
    }

    public void setSliding(boolean z) {
        this.y1 = z;
    }

    public void setTitleOverride(String str) {
        this.M0 = str;
    }

    public void setTopClip(int i) {
        this.v1 = i;
    }

    @Override
    public void setTranslationX(float f) {
        if (f == this.x1) {
            return;
        }
        this.x1 = f;
        k79 k79Var = this.z1;
        boolean z = true;
        if (k79Var != null && f == 0.0f) {
            k79Var.P(true, 0.0f);
            this.A1 = false;
            this.n1 = lka.l1;
            this.C1 = 0.0f;
            this.y1 = false;
        }
        float f2 = this.x1;
        if (f2 != 0.0f) {
            this.y1 = true;
        } else {
            this.D1 = 0.0f;
            this.C1 = 0.0f;
            this.B1 = false;
        }
        if (this.y1 && !this.x) {
            boolean z2 = this.B1;
            if (Math.abs(f2) < getMeasuredWidth() * 0.45f) {
                z = false;
            }
            this.B1 = z;
            if (z2 != z && this.n1 == lka.l1) {
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
        }
        invalidate();
    }

    public void setVisible(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            if (z) {
                invalidate();
            }
        }
    }

    @Override
    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.I0 != 0 || this.H0 != null) {
                    k0(0, true);
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final CharSequence x(CharSequence charSequence) {
        if (this.S1 > 0) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.insert(0, (CharSequence) " ");
            valueOf.setSpan(new kh3(ol.M(((this.M4 + 2) * this.S1) + 3)), 0, 1, 33);
            return valueOf;
        }
        return charSequence;
    }

    public void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh3.y():void");
    }

    public final void z() {
        TLRPC.Message message;
        s87 s87Var = this.g1;
        if (s87Var != null && (message = s87Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && this.Y0) {
                qg2 e = qg2.e(this.G0);
                long j = this.I0;
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
                e.q(j, zub.c(chatTheme), chatTheme, false);
            }
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (gib.x1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public mh3(Context context, boolean z) {
        this(null, context, z, xgc.t0, null);
    }
}
