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
public class sh3 extends mg0 implements aeb, kvb {
    public boolean A0;
    public boolean A1;
    public boolean A2;
    public boolean A3;
    public ValueAnimator A4;
    public boolean B0;
    public float B1;
    public float B2;
    public boolean B3;
    public long B4;
    public float C0;
    public float C1;
    public boolean C2;
    public int C3;
    public int C4;
    public xl0 D0;
    public float D1;
    public boolean D2;
    public int D3;
    public final xl3 D4;
    public boolean E;
    public boolean E0;
    public boolean E1;
    public Paint E2;
    public int E3;
    public StaticLayout E4;
    public boolean F;
    public final int F0;
    public final z51 F1;
    public Paint F2;
    public float F3;
    public int F4;
    public sla G;
    public nh3 G0;
    public final Paint G1;
    public boolean G2;
    public boolean G3;
    public int G4;
    public byte H;
    public long H0;
    public final RectF H1;
    public int H2;
    public boolean H3;
    public int H4;
    public byte I;
    public String I0;
    public hsb I1;
    public int I2;
    public int I3;
    public final ph3 I4;
    public byte J;
    public int J0;
    public boolean J1;
    public int J2;
    public LayerDrawable J3;
    public final nvb J4;
    public byte K;
    public long K0;
    public cm3 K1;
    public int K2;
    public int K3;
    public int K4;
    public final byte L;
    public String L0;
    public boolean L1;
    public int L2;
    public boolean L3;
    public byte L4;
    public final byte M;
    public int M0;
    public int M1;
    public int M2;
    public int M3;
    public int M4;
    public TLRPC.TL_forumTopic N;
    public boolean N0;
    public int N1;
    public StaticLayout N2;
    public int N3;
    public rh3 N4;
    public boolean O;
    public boolean O0;
    public String O1;
    public int O2;
    public int O3;
    public GradientDrawable O4;
    public boolean P;
    public boolean P0;
    public int P1;
    public boolean P2;
    public int P3;
    public int P4;
    public boolean Q;
    public boolean Q0;
    public d99 Q1;
    public boolean Q2;
    public int Q3;
    public int Q4;
    public boolean R;
    public int R0;
    public int R1;
    public boolean R2;
    public boolean R3;
    public Paint R4;
    public Paint S;
    public int S0;
    public boolean S1;
    public boolean S2;
    public final in0 S3;
    public wr8 S4;
    public Paint T;
    public boolean T0;
    public Paint T1;
    public int T2;
    public ValueAnimator T3;
    public Drawable T4;
    public float U;
    public int U0;
    public final boolean[] U1;
    public int U2;
    public ValueAnimator U3;
    public int U4;
    public boolean V;
    public int V0;
    public final ImageReceiver[] V1;
    public int V2;
    public float V3;
    public Drawable V4;
    public boolean W;
    public int W0;
    public final boolean[] W1;
    public int W2;
    public float W3;
    public Drawable W4;
    public boolean X0;
    public final boolean[] X1;
    public int X2;
    public StaticLayout X3;
    public ColorFilter[] X4;
    public int Y0;
    public final ImageReceiver Y1;
    public int Y2;
    public StaticLayout Y3;
    public int[] Y4;
    public boolean Z0;
    public te8 Z1;
    public int Z2;
    public StaticLayout Z3;
    public Runnable Z4;
    public TextPaint a0;
    public boolean a1;
    public final uc0 a2;
    public int a3;
    public StaticLayout a4;
    public Paint b0;
    public boolean b1;
    public boolean b2;
    public int b3;
    public boolean b4;
    public fc1 c0;
    public float c1;
    public float c2;
    public int c3;
    public boolean c4;
    public oh3 d0;
    public boolean d1;
    public final mh3 d2;
    public int d3;
    public boolean d4;
    public boolean e;
    public boolean e0;
    public boolean e1;
    public i59 e2;
    public StaticLayout e3;
    public int e4;
    public final boolean f;
    public boolean f0;
    public k97 f1;
    public TLRPC.User f2;
    public StaticLayout f3;
    public int f4;
    public boolean g0;
    public ArrayList g1;
    public TLRPC.Chat g2;
    public int g3;
    public int g4;
    public float h;
    public Drawable[] h0;
    public boolean h1;
    public TLRPC.EncryptedChat h2;
    public StaticLayout h3;
    public int h4;
    public float i0;
    public CharSequence i1;
    public CharSequence i2;
    public final Stack i3;
    public StaticLayout i4;
    public boolean j0;
    public int j1;
    public int j2;
    public final ArrayList j3;
    public boolean j4;
    public boolean k0;
    public int k1;
    public boolean k2;
    public final Stack k3;
    public boolean k4;
    public int l0;
    public int l1;
    public TLRPC.DraftMessage l2;
    public final ArrayList l3;
    public boolean l4;
    public float m0;
    public boolean m1;
    public final zm m2;
    public qm m3;
    public final vb m4;
    public boolean n;
    public l0c n0;
    public boolean n1;
    public boolean n2;
    public qm n3;
    public final hm n4;
    public Paint o0;
    public float o1;
    public final zm o2;
    public qm o3;
    public final hm o4;
    public Paint p0;
    public float p1;
    public long p2;
    public qm p3;
    public byte p4;
    public boolean q0;
    public float q1;
    public bb q2;
    public int q3;
    public boolean q4;
    public d99 r;
    public boolean r0;
    public float r1;
    public final boolean r2;
    public int r3;
    public final RectF r4;
    public int s;
    public boolean s0;
    public int s1;
    public boolean s2;
    public StaticLayout s3;
    public fm3 s4;
    public z6d t0;
    public float t1;
    public boolean t2;
    public boolean t3;
    private Path t4;
    public final kh3 u0;
    public int u1;
    public boolean u2;
    public int u3;
    public RectF u4;
    private Path v0;
    public int v1;
    public boolean v2;
    public int v3;
    public int v4;
    public boolean w;
    public axa w0;
    public float w1;
    public boolean w2;
    public boolean w3;
    public int w4;
    public boolean x;
    public boolean x0;
    public boolean x1;
    public int x2;
    public float x3;
    public int x4;
    public boolean y;
    public boolean y0;
    public d99 y1;
    public int y2;
    public boolean y3;
    public float y4;
    public boolean z0;
    public boolean z1;
    public StaticLayout z2;
    public boolean z3;
    public boolean z4;

    public sh3(xl3 xl3Var, Context context, boolean z, int i, nvb nvbVar) {
        super(context);
        this.f = true;
        this.x = true;
        int i2 = 0;
        this.y = false;
        this.H = (byte) 11;
        this.I = (byte) 72;
        this.J = (byte) 70;
        this.K = (byte) 76;
        this.L = (byte) 3;
        this.M = (byte) 11;
        this.U = 42.0f;
        kh3 kh3Var = new kh3(this);
        this.u0 = kh3Var;
        this.z0 = true;
        this.C0 = 0.0f;
        this.d1 = false;
        this.e1 = false;
        this.F1 = new z51(this);
        this.G1 = new Paint(1);
        this.H1 = new RectF();
        this.L1 = false;
        this.U1 = new boolean[3];
        this.V1 = new ImageReceiver[3];
        this.W1 = new boolean[3];
        this.X1 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Y1 = imageReceiver;
        this.a2 = new uc0((nvb) null);
        this.d2 = new mh3((byte) 0);
        n63 n63Var = n63.h;
        this.m2 = new zm(this, 0L, 350L, n63Var);
        this.o2 = new zm(this, 0L, 350L, n63Var);
        this.i3 = new Stack();
        this.j3 = new ArrayList();
        this.k3 = new Stack();
        this.l3 = new ArrayList();
        this.L3 = true;
        this.S3 = new in0(320L, this, n63Var);
        this.V3 = 1.0f;
        this.W3 = 1.0f;
        this.r4 = new RectF();
        this.x4 = -1;
        this.H4 = -1;
        this.I4 = new ph3(this);
        kh3Var.I = true;
        this.J4 = nvbVar;
        this.D4 = xl3Var;
        svb.S(context);
        this.y = false;
        this.E = false;
        imageReceiver.q0(ul.M(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.V1;
            if (i2 < imageReceiverArr.length) {
                imageReceiverArr[i2] = new ImageReceiver(this);
                ImageReceiver imageReceiver2 = this.V1[i2];
                imageReceiver2.y = true;
                imageReceiver2.q0(ul.M(2.0f));
                this.V1[i2].A1 = true;
                i2++;
            } else {
                this.r2 = z;
                this.F0 = i;
                vb vbVar = new vb((byte) 11, context, this);
                this.m4 = vbVar;
                addView(vbVar);
                this.n4 = new hm(ul.M(22.0f), vbVar);
                this.o4 = new hm(ul.M(17.0f), this);
                this.Y1.A1 = true;
                return;
            }
        }
    }

    public static SpannableStringBuilder Q(int i, CharSequence charSequence, CharSequence charSequence2) {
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

    private k97 getCaptionMessage() {
        CharSequence charSequence;
        if (this.g1 == null) {
            k97 k97Var = this.f1;
            if (k97Var == null || k97Var.z == null) {
                return null;
            }
            return k97Var;
        }
        int i = 0;
        k97 k97Var2 = null;
        for (int i2 = 0; i2 < this.g1.size(); i2++) {
            k97 k97Var3 = (k97) this.g1.get(i2);
            if (k97Var3 != null && (charSequence = k97Var3.z) != null) {
                if (!TextUtils.isEmpty(charSequence)) {
                    i++;
                }
                k97Var2 = k97Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return k97Var2;
    }

    private int getCollapsedHeight() {
        byte b;
        byte b2;
        boolean z = this.r2;
        if (!z && !fma.k1) {
            b = this.J;
        } else {
            b = this.K;
        }
        int M = ul.M(b) + 1;
        if (this.Q) {
            M += ul.M(20.0f);
        }
        if (U() && ((!z && !fma.k1) || Y())) {
            if (Y()) {
                b2 = this.M;
            } else {
                b2 = this.L;
            }
            return ul.M(b2) + M;
        }
        return M;
    }

    private Paint getPaintReorderGradient() {
        int w0 = svb.w0(svb.d6, this.J4);
        if (this.Q4 != w0 || this.R4 == null) {
            this.Q4 = w0;
            if (this.R4 == null) {
                this.R4 = new Paint(1);
            }
            this.R4.setShader(new LinearGradient(0.0f, 0.0f, ul.M(24.0f), 0.0f, new int[]{0, w0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.R4;
    }

    private TextPaint getTimeTextPaint() {
        if (this.G3) {
            if (V()) {
                return svb.I0;
            }
            return svb.J0;
        }
        return svb.H0;
    }

    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.N;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public final void A() {
        TLRPC.Message message;
        k97 k97Var = this.f1;
        if (k97Var != null && (message = k97Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && this.X0) {
                vg2 e = vg2.e(this.F0);
                long j = this.H0;
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
                e.q(j, vwb.c(chatTheme), chatTheme, false);
            }
        }
    }

    public final void B() {
        boolean z;
        float f;
        TLRPC.Chat chat = this.g2;
        if (chat != null && chat.call_active && chat.call_not_empty) {
            z = true;
        } else {
            z = false;
        }
        this.v2 = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.q1 = f;
    }

    public final void E() {
        float f;
        TLRPC.User X1;
        if (this.f2 != null && (X1 = qh7.s1(this.F0).X1(Long.valueOf(this.f2.id))) != null) {
            this.f2 = X1;
        }
        if (Z()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.p1 = f;
    }

    public final void F() {
        boolean z;
        float f;
        bb bbVar;
        if (this.l0 > 0 && !this.v2 && !Z() && (((bbVar = this.q2) == null || !bbVar.a.q) && !this.u0.w)) {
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
        this.m0 = f;
    }

    public final int G() {
        float f;
        if (Y() && !this.j0 && !this.e) {
            if (!this.r2 && !fma.k1) {
                f = 91.0f;
            } else {
                f = 86.0f;
            }
            int M = ul.M(f);
            if (this.s2) {
                M++;
            }
            if (U()) {
                return ul.M(this.M) + M;
            }
            return M;
        }
        return getCollapsedHeight();
    }

    public final void H(int i, int i2) {
        this.y4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.A4 = ofFloat;
        ofFloat.setDuration(220L);
        this.A4.setInterpolator(n63.f);
        this.w4 = i;
        this.v4 = i2;
        this.A4.addUpdateListener(new ih3(this, (byte) 2));
        this.A4.addListener(new lh3(this, (byte) 2));
        this.z4 = true;
        this.A4.start();
    }

    public final boolean I(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh3.I(android.graphics.Canvas):boolean");
    }

    public final void K(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i != 0 || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                mg0.s(this.V2, this.W2, svb.W0);
                int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.scale(f2, f2, svb.W0.getBounds().centerX(), svb.V0.getBounds().centerY());
                    svb.W0.setAlpha((int) (f * 255.0f));
                }
                svb.W0.draw(canvas);
                if (i2 != 0) {
                    canvas.restore();
                    svb.W0.setAlpha(255);
                }
                invalidate();
            } else if (z3) {
                if (z2) {
                    mg0.s(this.X2, this.W2, svb.V0);
                    if (z4) {
                        canvas.save();
                        canvas.scale(f2, f2, svb.V0.getBounds().centerX(), svb.V0.getBounds().centerY());
                        svb.V0.setAlpha((int) (255.0f * f));
                    } else if (i != 0) {
                        canvas.save();
                        canvas.scale(f2, f2, svb.V0.getBounds().centerX(), svb.V0.getBounds().centerY());
                        int i3 = (int) (255.0f * f);
                        svb.V0.setAlpha(i3);
                        svb.U0.setAlpha(i3);
                    }
                    svb.V0.draw(canvas);
                    if (z4) {
                        canvas.restore();
                        canvas.save();
                        canvas.translate((1.0f - f) * ul.M(4.0f), 0.0f);
                    }
                    mg0.s(this.T2, this.W2, svb.U0);
                    svb.U0.draw(canvas);
                    if (z4) {
                        canvas.restore();
                        svb.V0.setAlpha(255);
                        return;
                    } else if (i != 0) {
                        canvas.restore();
                        svb.V0.setAlpha(255);
                        svb.U0.setAlpha(255);
                        return;
                    } else {
                        return;
                    }
                }
                mg0.s(this.U2, this.W2, svb.S0);
                int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i4 != 0) {
                    canvas.save();
                    canvas.scale(f2, f2, svb.S0.getBounds().centerX(), svb.V0.getBounds().centerY());
                    svb.S0.setAlpha((int) (f * 255.0f));
                }
                svb.S0.draw(canvas);
                if (i4 != 0) {
                    canvas.restore();
                    svb.S0.setAlpha(255);
                }
            }
        }
    }

    public final void L(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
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
        int x0;
        if (!Y() && !X()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if ((this.G3 && this.L3) || this.V3 != 1.0f) {
            if (this.S0 == 0 && !this.T0) {
                f2 = 1.0f - this.V3;
            } else {
                f2 = this.V3;
            }
            int i8 = 255;
            if (z2) {
                if (this.T == null) {
                    Paint paint2 = new Paint();
                    this.T = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.T.setStrokeWidth(ul.M(2.0f));
                    this.T.setStrokeJoin(Paint.Join.ROUND);
                    this.T.setStrokeCap(Paint.Cap.ROUND);
                }
                f3 = 1.0f;
                this.T.setColor(qo2.f(Color.alpha(x0) / 255.0f, svb.x0(null, svb.d6, false), qo2.o(svb.x0(null, svb.s9, false), 255)));
            } else {
                f3 = 1.0f;
            }
            if (this.P && this.N.read_inbox_max_id == 0) {
                paint = this.S;
                if (paint == null) {
                    paint = new Paint();
                    this.S = paint;
                }
                if (z) {
                    i6 = svb.Tk;
                } else {
                    i6 = svb.Sk;
                }
                int w0 = svb.w0(i6, this.J4);
                paint.setColor(w0);
                svb.L0.setColor(w0);
                if (z) {
                    i7 = 30;
                } else {
                    i7 = 40;
                }
                i8 = i7;
                z4 = true;
            } else {
                if (!z && this.J0 == 0) {
                    paint = svb.v0;
                } else {
                    paint = svb.x0;
                }
                z4 = false;
            }
            StaticLayout staticLayout = this.Y3;
            RectF rectF3 = this.r4;
            if (staticLayout != null && this.S0 != 0) {
                paint.setAlpha((int) ((f3 - this.x3) * i8));
                svb.L0.setAlpha((int) ((f3 - this.x3) * 255.0f));
                float f5 = f2 * 2.0f;
                if (f5 > f3) {
                    f4 = f3;
                } else {
                    f4 = f5;
                }
                float f6 = f3 - f4;
                float f7 = (i3 * f6) + (i2 * f4);
                float f8 = i;
                rectF3.set(f7, f8, (this.P3 * f6) + (this.O3 * f4) + f7 + ul.M(12.666f), ul.M(20.666f) + i);
                if (f2 <= 0.5f) {
                    interpolation = n63.g.getInterpolation(f5);
                } else {
                    interpolation = n63.i.getInterpolation(f3 - ((f2 - 0.5f) * 2.0f));
                }
                float f9 = (interpolation * 0.1f) + f3;
                canvas.save();
                float f10 = f9 * f;
                canvas.scale(f10, f10, rectF3.centerX(), rectF3.centerY());
                if (z3) {
                    if (this.t4 == null || (rectF2 = this.u4) == null || !rectF2.equals(rectF3)) {
                        RectF rectF4 = this.u4;
                        if (rectF4 == null) {
                            this.u4 = new RectF(rectF3);
                        } else {
                            rectF4.set(rectF3);
                        }
                        Path path = this.t4;
                        if (path == null) {
                            path = new Path();
                            this.t4 = path;
                        }
                        y2e.a(path, this.u4, ul.M(10.33f));
                    }
                    canvas.drawPath(this.t4, paint);
                    if (z2) {
                        canvas.drawPath(this.t4, this.T);
                    }
                } else {
                    canvas.drawRoundRect(rectF3, ul.M(11.5f), ul.M(11.5f), paint);
                    if (z2) {
                        canvas.drawRoundRect(rectF3, ul.M(11.5f), ul.M(11.5f), this.T);
                    }
                }
                if (this.Z3 != null) {
                    canvas.save();
                    canvas.translate(ul.O(6.333f) + f7, ul.O(3.0f) + f8);
                    this.Z3.draw(canvas);
                    canvas.restore();
                }
                int alpha = svb.L0.getAlpha();
                float f11 = alpha;
                svb.L0.setAlpha((int) (f11 * f4));
                if (this.a4 != null) {
                    canvas.save();
                    float O = ul.O(6.333f) + f7;
                    if (this.R3) {
                        i5 = ul.M(17.0f);
                    } else {
                        i5 = -ul.M(17.0f);
                    }
                    canvas.translate(O, ul.O(3.0f) + (i5 * f6) + f8);
                    this.a4.draw(canvas);
                    canvas.restore();
                } else if (this.X3 != null) {
                    canvas.save();
                    float O2 = ul.O(6.333f) + f7;
                    if (this.R3) {
                        i4 = ul.M(17.0f);
                    } else {
                        i4 = -ul.M(17.0f);
                    }
                    canvas.translate(O2, ul.O(3.0f) + (i4 * f6) + f8);
                    this.X3.draw(canvas);
                    canvas.restore();
                }
                if (this.Y3 != null) {
                    svb.L0.setAlpha((int) (f11 * f6));
                    canvas.save();
                    float O3 = ul.O(6.333f) + f7;
                    if (this.R3) {
                        M = -ul.M(17.0f);
                    } else {
                        M = ul.M(17.0f);
                    }
                    canvas.translate(O3, ul.O(3.0f) + (M * f4) + f8);
                    this.Y3.draw(canvas);
                    canvas.restore();
                }
                svb.L0.setAlpha(alpha);
                canvas.restore();
            } else {
                if (this.S0 != 0) {
                    staticLayout = this.X3;
                }
                paint.setAlpha((int) ((f3 - this.x3) * i8));
                svb.L0.setAlpha((int) ((f3 - this.x3) * 255.0f));
                float f12 = i;
                rectF3.set(i2, f12, ul.M(12.666f) + this.O3 + i2, ul.M(20.666f) + i);
                int save = canvas.save();
                if (f != f3) {
                    canvas.scale(f, f, rectF3.centerX(), rectF3.centerY());
                }
                if (f2 != f3) {
                    canvas.scale(f2, f2, rectF3.centerX(), rectF3.centerY());
                }
                if (z3) {
                    if (this.t4 == null || (rectF = this.u4) == null || !rectF.equals(rectF3)) {
                        RectF rectF5 = this.u4;
                        if (rectF5 == null) {
                            this.u4 = new RectF(rectF3);
                        } else {
                            rectF5.set(rectF3);
                        }
                        Path path2 = this.t4;
                        if (path2 == null) {
                            path2 = new Path();
                            this.t4 = path2;
                        }
                        y2e.a(path2, this.u4, ul.M(10.33f));
                    }
                    canvas.drawPath(this.t4, paint);
                    if (z2) {
                        canvas.drawPath(this.t4, this.T);
                    }
                } else {
                    canvas.drawRoundRect(rectF3, ul.M(11.5f), ul.M(11.5f), paint);
                    if (z2) {
                        canvas.drawRoundRect(rectF3, ul.M(11.5f), ul.M(11.5f), this.T);
                    }
                }
                if (staticLayout != null) {
                    canvas.save();
                    canvas.translate(ul.M(6.333f) + i2, ul.O(3.0f) + f12);
                    staticLayout.draw(canvas);
                    canvas.restore();
                }
                canvas.restoreToCount(save);
            }
            if (z4) {
                svb.L0.setColor(svb.x0(null, svb.W8, false));
            }
        }
    }

    public boolean M() {
        return false;
    }

    public final java.lang.CharSequence N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh3.N():java.lang.CharSequence");
    }

    public final java.lang.CharSequence P() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh3.P():java.lang.CharSequence");
    }

    public final CharSequence R() {
        rh3 rh3Var = this.N4;
        if (rh3Var == null) {
            rh3Var = new rh3(this);
            this.N4 = rh3Var;
        }
        rh3Var.a(this.F0, this.f1, this.g2);
        this.N4.getClass();
        rh3 rh3Var2 = this.N4;
        this.M4 = rh3Var2.c;
        this.f0 = rh3Var2.d;
        return rh3Var2.g;
    }

    public final ColorFilter S(int i, int i2) {
        ColorFilter[] colorFilterArr = this.X4;
        if (colorFilterArr == null) {
            this.Y4 = new int[4];
            colorFilterArr = new ColorFilter[4];
            this.X4 = colorFilterArr;
        }
        if (i2 != this.Y4[i] || colorFilterArr[i] == null) {
            this.Y4[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.X4[i];
    }

    public final SpannableStringBuilder T(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence charSequence2;
        CharSequence L2;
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
        k97 captionMessage = getCaptionMessage();
        k97 k97Var = this.f1;
        Paint.FontMetricsInt fontMetricsInt = null;
        if (k97Var != null) {
            charSequence2 = k97Var.v;
        } else {
            charSequence2 = null;
        }
        this.e0 = true;
        if (!TextUtils.isEmpty(str)) {
            return Q(i, str, charSequence);
        }
        k97 k97Var2 = this.f1;
        TLRPC.Message message2 = k97Var2.k;
        int i2 = 0;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence5 = k97Var2.w;
            if (charSequence5 == null || ((message2.action instanceof TLRPC.TL_messageActionTopicCreate) && this.P)) {
                charSequence5 = k97Var2.v;
            }
            if (k97.E4(k97Var2)) {
                valueOf = Q(i, charSequence5, charSequence);
                if (this.f1.i2[0] instanceof sr4) {
                    int i3 = this.F0;
                    TLRPC.TL_forumTopic f = qh7.s1(i3).j4.f(-k97.B0(this.f1.k), k97.c2(i3, this.f1.k, true, false));
                    if (f != null) {
                        ((sr4) this.f1.i2[0]).b(f.icon_color);
                    }
                }
            } else {
                this.e0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence5);
            }
            if (z) {
                x(valueOf);
            }
            return valueOf;
        } else if (captionMessage != null && (charSequence4 = captionMessage.z) != null) {
            String charSequence6 = charSequence4.toString();
            if (!this.V) {
                str2 = "";
            } else if (k97.L4(captionMessage.k)) {
                str2 = "📹 ";
            } else if (k97.R4(captionMessage.k)) {
                str2 = "🎤 ";
            } else if (captionMessage.J3()) {
                str2 = "🎧 ";
            } else if (k97.S3(captionMessage.k)) {
                str2 = "🖼 ";
            } else {
                str2 = "📎 ";
            }
            if (captionMessage.s2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.c2;
                int measuredWidth = getMeasuredWidth() - ul.M(this.I + 47);
                if (this.W) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.a0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.a0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.b2) {
                    charSequence7 = ul.R(charSequence7, (String) captionMessage.a2.get(0), measuredWidth, this.a0);
                }
                return new SpannableStringBuilder(str2).append(charSequence7);
            }
            int length = charSequence6.length();
            CharSequence charSequence8 = charSequence6;
            if (length > 150) {
                charSequence8 = charSequence6.subSequence(0, 150);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.V5();
            yw6.h(captionMessage.k.entities, charSequence8, spannableString, 264);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.a0;
                if (textPaint != null) {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                yw6.a(fontMetricsInt, spannableString, arrayList);
            }
            CharSequence append = new SpannableStringBuilder(str2).append(ul.L2(spannableString));
            if (z) {
                append = x(append);
            }
            return Q(i, append, charSequence);
        } else {
            TL_iv.RichMessage richMessage = message2.rich_message;
            nvb nvbVar = this.J4;
            if (richMessage != null) {
                if (richMessage.blocks.size() == 1) {
                    z2 = k97.P2(this.f1.k.rich_message.blocks.get(0));
                } else {
                    z2 = false;
                }
                SpannableStringBuilder Q = Q(i, this.f1.v, charSequence);
                if (z2 && !Y()) {
                    try {
                        lr4 lr4Var = new lr4(svb.p9, nvbVar);
                        if (this.W) {
                            i2 = charSequence.length() + 2;
                        }
                        Q.setSpan(lr4Var, i2, Q.length(), 33);
                        return Q;
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                return Q;
            } else if (message2.media != null && !k97Var2.G3()) {
                this.a0 = svb.G0[this.E0 ? 1 : 0];
                int i4 = svb.o9;
                k97 k97Var3 = this.f1;
                TLRPC.MessageMedia messageMedia = k97Var3.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                    TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
                    if (tL_textWithEntities != null && tL_textWithEntities.entities != null) {
                        SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                        yw6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString2, -1);
                        yw6.a(svb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), spannableString2, tL_messageMediaPoll.poll.question.entities);
                        charSequence3 = zh3.a(2131231058, spannableString2, true);
                    } else {
                        charSequence3 = zh3.a(2131231058, tL_textWithEntities.text, true);
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
                    if (tL_textWithEntities3 != null && tL_textWithEntities3.entities != null) {
                        SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                        TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                        yw6.h(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString3, -1);
                        yw6.a(svb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), spannableString3, tL_messageMediaToDo.todo.title.entities);
                        charSequence3 = zh3.a(2131231052, spannableString3, true);
                    } else {
                        charSequence3 = zh3.a(2131231052, tL_textWithEntities3.text, true);
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
                    charSequence3 = zh3.a(2131231053, messageMedia.game.title, true);
                } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
                    charSequence3 = messageMedia.title;
                } else if (k97Var3.D == 14) {
                    charSequence3 = f10.j("🎧 \u2068", k97Var3.x1(true), " - ", this.f1.z1(true), "\u2069");
                } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                    int size3 = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
                    if (this.S1) {
                        if (size3 > 1) {
                            M0 = fg6.G(size3, "Media", new Object[0]);
                        } else {
                            M0 = fg6.M0(2131753918, null);
                        }
                    } else if (size3 > 1) {
                        M0 = fg6.G(size3, "Photos", new Object[0]);
                    } else {
                        M0 = fg6.M0(2131753933, null);
                    }
                    charSequence3 = c7b.T0(fg6.a0(null, null, 2131753934, M0));
                    i4 = svb.p9;
                } else if (this.R1 > 1) {
                    boolean z3 = this.S1;
                    ArrayList arrayList2 = this.g1;
                    if (z3) {
                        if (arrayList2 == null) {
                            size2 = 0;
                        } else {
                            size2 = arrayList2.size();
                        }
                        G = fg6.G(size2, "Media", new Object[0]);
                    } else {
                        if (arrayList2 == null) {
                            size = 0;
                        } else {
                            size = arrayList2.size();
                        }
                        G = fg6.G(size, "Photos", new Object[0]);
                    }
                    charSequence3 = G;
                    i4 = svb.p9;
                } else {
                    charSequence3 = charSequence2.toString();
                    i4 = svb.p9;
                }
                if (charSequence3 instanceof String) {
                    charSequence3 = ((String) charSequence3).replace('\n', ' ');
                }
                if (z) {
                    charSequence3 = x(charSequence3);
                }
                SpannableStringBuilder Q2 = Q(i, charSequence3, charSequence);
                if (!Y()) {
                    try {
                        lr4 lr4Var2 = new lr4(i4, nvbVar);
                        if (this.W) {
                            i2 = charSequence.length() + 2;
                        }
                        Q2.setSpan(lr4Var2, i2, Q2.length(), 33);
                        return Q2;
                    } catch (Exception e2) {
                        if4.g(e2, true);
                    }
                }
                return Q2;
            } else {
                k97 k97Var4 = this.f1;
                String str3 = k97Var4.k.message;
                if (str3 != null) {
                    if (k97Var4.s2()) {
                        CharSequence charSequence9 = this.f1.c2;
                        L2 = str3;
                        if (charSequence9 != null) {
                            L2 = charSequence9;
                        }
                        int measuredWidth2 = getMeasuredWidth() - ul.M(this.I + 33);
                        if (this.W) {
                            if (!TextUtils.isEmpty(charSequence)) {
                                measuredWidth2 = (int) (measuredWidth2 - this.a0.measureText(charSequence.toString()));
                            }
                            measuredWidth2 = (int) (measuredWidth2 - this.a0.measureText(": "));
                        }
                        if (measuredWidth2 > 0) {
                            L2 = ul.R(L2, (String) this.f1.a2.get(0), measuredWidth2, this.a0);
                        }
                    } else {
                        int length2 = str3.length();
                        CharSequence charSequence10 = str3;
                        if (length2 > 150) {
                            charSequence10 = str3.subSequence(0, 150);
                        }
                        L2 = ul.L2(charSequence10);
                    }
                    ?? spannableString4 = new SpannableString(L2);
                    k97 k97Var5 = this.f1;
                    if (k97Var5 != null) {
                        k97Var5.V5();
                    }
                    k97 k97Var6 = this.f1;
                    Pattern pattern = yw6.U1;
                    yw6.h(k97Var6.k.entities, k97Var6.v, spannableString4, 264);
                    k97 k97Var7 = this.f1;
                    if (k97Var7 != null && (message = k97Var7.k) != null) {
                        ArrayList<TLRPC.MessageEntity> arrayList3 = message.entities;
                        TextPaint textPaint2 = this.a0;
                        if (textPaint2 != null) {
                            fontMetricsInt = textPaint2.getFontMetricsInt();
                        }
                        yw6.a(fontMetricsInt, spannableString4, arrayList3);
                    }
                    if (z) {
                        spannableString4 = x(spannableString4);
                    }
                    return Q(i, spannableString4, charSequence);
                }
                return new SpannableStringBuilder();
            }
        }
    }

    public final boolean U() {
        z6d z6dVar = this.t0;
        if (z6dVar != null && !((ArrayList) z6dVar.d).isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean V() {
        if (se2.Y(this.g2)) {
            return !this.e1;
        }
        if (this.P) {
            return this.a1;
        }
        TLRPC.Chat chat = this.g2;
        if (chat != null && chat.forum && this.N == null) {
            if (!this.d1) {
                return true;
            }
            return false;
        }
        return this.Z0;
    }

    public final boolean W() {
        if (this.J0 > 0) {
            return true;
        }
        return false;
    }

    public final boolean X() {
        if (this.J0 != 0) {
            return true;
        }
        return false;
    }

    public boolean Y() {
        TLRPC.Chat chat;
        if (!W() && !this.P0 && (chat = this.g2) != null) {
            if (!chat.forum) {
                if (se2.p0(chat)) {
                    if (!se2.A(this.F0, this.g2, 24)) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            if (!this.P) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z() {
        TLRPC.User user;
        if (!Y() && !this.u0.w && (user = this.f2) != null && !user.self) {
            TLRPC.UserStatus userStatus = user.status;
            int i = this.F0;
            if (userStatus == null || userStatus.expires > 0 || !qh7.s1(i).c0.containsKey(Long.valueOf(this.f2.id))) {
                TLRPC.UserStatus userStatus2 = this.f2.status;
                if (userStatus2 != null && userStatus2.expires > ConnectionsManager.getInstance(i).getCurrentTime()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean a0(float f) {
        if (!fg6.a0) {
            if (f >= 0.0f && f < ul.M(60.0f)) {
                return true;
            }
            return false;
        } else if (f >= getMeasuredWidth() - ul.M(60.0f) && f < getMeasuredWidth()) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Y8));
        hashSet.add(Integer.valueOf(svb.i9));
        hashSet.add(Integer.valueOf(svb.g9));
        hashSet.add(Integer.valueOf(svb.o9));
        hashSet.add(Integer.valueOf(svb.X8));
        hashSet.add(Integer.valueOf(svb.j9));
        hashSet.add(Integer.valueOf(svb.p9));
        hashSet.add(Integer.valueOf(svb.k9));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.d6));
        hashSet.add(Integer.valueOf(svb.k7));
        hashSet.add(Integer.valueOf(svb.d9));
        hashSet.add(Integer.valueOf(svb.c9));
        hashSet.add(Integer.valueOf(svb.Y5));
        hashSet.add(Integer.valueOf(svb.s9));
        hashSet.add(Integer.valueOf(svb.Z8));
        hashSet.add(Integer.valueOf(svb.n9));
        hashSet.add(Integer.valueOf(svb.m9));
        hashSet.add(Integer.valueOf(svb.l9));
        hashSet.add(Integer.valueOf(svb.h9));
        hashSet.add(Integer.valueOf(svb.z9));
        hashSet.add(Integer.valueOf(svb.Di));
        hashSet.add(Integer.valueOf(svb.Hi));
        hashSet.add(Integer.valueOf(svb.V8));
        hashSet.add(Integer.valueOf(svb.U8));
        hashSet.add(Integer.valueOf(svb.Ak));
        hashSet.add(Integer.valueOf(svb.Bk));
        hashSet.add(Integer.valueOf(svb.T8));
        hashSet.add(Integer.valueOf(svb.Tk));
        hashSet.add(Integer.valueOf(svb.Sk));
        hashSet.add(Integer.valueOf(svb.W8));
    }

    public final void b0(boolean z, boolean z2) {
        if ((!getIsPinned() && z) || this.y3 == z) {
            if (!getIsPinned()) {
                this.y3 = false;
                return;
            }
            return;
        }
        this.y3 = z;
        float f = 1.0f;
        if (z2) {
            if (z) {
                f = 0.0f;
            }
            this.x3 = f;
        } else {
            if (!z) {
                f = 0.0f;
            }
            this.x3 = f;
        }
        invalidate();
    }

    public final void c0() {
        float f;
        boolean z = fma.l1;
        this.m1 = z;
        float f2 = 1.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.D1 = f;
        this.a2.o = f;
        this.t1 = 0.0f;
        this.x1 = false;
        if (!getIsPinned() || !this.y3) {
            f2 = 0.0f;
        }
        this.x3 = f2;
        this.w3 = true;
        this.o1 = 0.0f;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        hm hmVar = this.n4;
        if (hmVar != null && this.w3) {
            hmVar.a();
        }
        hm hmVar2 = this.o4;
        if (hmVar2 != null && this.w3) {
            hmVar2.a();
        }
    }

    public final void d0(boolean z, boolean z2) {
        if (this.q2 == null) {
            if (!z) {
                return;
            }
            bb bbVar = new bb(this, getContext(), this.J4, (byte) 1);
            this.q2 = bbVar;
            bbVar.b(-1, svb.d6, svb.k7);
            this.q2.setDrawUnchecked(false);
            this.q2.setDrawBackgroundAsArc(3);
            addView(this.q2);
        }
        this.q2.a(z, z2);
        F();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.P && !this.F && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.u0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(long j, k97 k97Var, int i, boolean z, boolean z2) {
        int i2;
        boolean z3;
        if (this.H0 != j) {
            this.x4 = -1;
        }
        this.H0 = j;
        this.B4 = System.currentTimeMillis();
        this.f1 = k97Var;
        this.u2 = z;
        this.N0 = false;
        this.R0 = i;
        if (k97Var != null) {
            int i3 = k97Var.k.edit_date;
        }
        this.S0 = 0;
        this.T0 = false;
        if (k97Var != null) {
            i2 = k97Var.f1();
        } else {
            i2 = 0;
        }
        this.l1 = i2;
        this.U0 = 0;
        this.V0 = 0;
        this.W0 = 0;
        if (k97Var != null && k97Var.F4()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.X0 = z3;
        k97 k97Var2 = this.f1;
        if (k97Var2 != null) {
            this.Y0 = k97Var2.k.send_state;
        }
        j0(0, z2);
    }

    public final void f0(TLRPC.Dialog dialog, int i, int i2) {
        boolean z;
        if (this.H0 != dialog.id) {
            ValueAnimator valueAnimator = this.A4;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.A4.cancel();
            }
            this.z4 = false;
            this.x4 = -1;
        }
        this.H0 = dialog.id;
        this.B4 = System.currentTimeMillis();
        boolean z2 = true;
        this.N0 = true;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            this.K0 = dialog.community_id;
        } else {
            this.K0 = 0L;
        }
        if (dialog instanceof TLRPC.TL_dialogFolder) {
            this.J0 = ((TLRPC.TL_dialogFolder) dialog).folder.id;
            i59 i59Var = this.e2;
            if (i59Var != null) {
                i59Var.H = this;
                i59Var.h();
            }
        } else {
            this.J0 = 0;
        }
        this.j1 = i;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        Runnable runnable = this.Z4;
        if (runnable == null) {
            z2 = false;
        }
        if (z != z2) {
            if (!z) {
                if (runnable != null) {
                    runnable.run();
                    this.Z4 = null;
                }
            } else {
                this.Z4 = yt7.f(this.F0).h(this, yt7.l3, new og2(this, (byte) 29));
            }
        }
        if (this.t0 == null) {
            this.t0 = new z6d(this);
        }
        this.k1 = i2;
        this.l1 = 0;
        if (j0(0, false)) {
            requestLayout();
        }
        E();
        B();
        A();
        F();
    }

    public final void g0(TLRPC.TL_forumTopic tL_forumTopic, long j, k97 k97Var, boolean z, boolean z2) {
        boolean z3;
        i59 i59Var;
        this.N = tL_forumTopic;
        if (tL_forumTopic != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.P = z3;
        if (this.H0 != j) {
            this.x4 = -1;
        }
        Drawable drawable = k97Var.i2[0];
        if (drawable instanceof sr4) {
            ((sr4) drawable).b(tL_forumTopic.icon_color);
        }
        this.H0 = j;
        this.B4 = System.currentTimeMillis();
        this.f1 = k97Var;
        this.N0 = false;
        this.g0 = z;
        this.R0 = k97Var.k.date;
        this.T0 = false;
        this.l1 = k97Var.f1();
        this.X0 = k97Var.F4();
        k97 k97Var2 = this.f1;
        if (k97Var2 != null) {
            this.Y0 = k97Var2.k.send_state;
        }
        if (!z2) {
            this.x4 = -1;
        }
        if (tL_forumTopic != null) {
            this.g1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.N;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (i59Var = this.e2) != null) {
            i59Var.H = this;
            i59Var.h();
        }
        j0(0, z2);
    }

    public float getClipProgress() {
        return this.t1;
    }

    public int getCurrentDialogFolderId() {
        return this.J0;
    }

    public long getDialogId() {
        return this.H0;
    }

    public boolean getHasUnread() {
        if (this.S0 == 0 && !this.T0) {
            return false;
        }
        return true;
    }

    public boolean getIsMuted() {
        return this.Z0;
    }

    public boolean getIsPinned() {
        if (!this.A3 && !this.B3) {
            return false;
        }
        return true;
    }

    public k97 getMessage() {
        return this.f1;
    }

    public int getMessageId() {
        return this.l1;
    }

    public java.lang.String getMessageNameString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh3.getMessageNameString():java.lang.String");
    }

    public long getStarsPrice() {
        return this.p2;
    }

    @Override
    public float getTranslationX() {
        return this.w1;
    }

    public final void h0(int i, k97 k97Var) {
        boolean z;
        boolean z2;
        int i2;
        String str;
        float f;
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = k97Var.p0;
        TLObject tLObject = k97Var.n0;
        if (k97Var.y4()) {
            TL_stories.StoryItem storyItem = k97Var.k.media.storyItem;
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
        TLRPC.PhotoSize S = df4.S(arrayList);
        TLRPC.PhotoSize photoSize = null;
        if (S == null) {
            S = df4.x(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize x = df4.x(arrayList, ul.Z0(false), false, null, true);
        if (S != x) {
            photoSize = x;
        }
        if (photoSize == null || !ss3.q(this.F0).d(k97Var)) {
            photoSize = S;
        }
        if (S != null) {
            if (!this.S1 && !k97.L4(k97Var.k) && !k97Var.h4()) {
                z = false;
            } else {
                z = true;
            }
            this.S1 = z;
            int i3 = this.R1;
            if (i3 < 3) {
                this.R1 = i3 + 1;
                if ((k97.L4(k97Var.k) || k97Var.h4()) && !k97Var.u2()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.W1[i] = z2;
                this.X1[i] = k97Var.u2();
                if (k97Var.D == 1 && photoSize != null) {
                    i2 = photoSize.size;
                } else {
                    i2 = 0;
                }
                if (k97Var.u2()) {
                    str = "5_5_b";
                } else {
                    str = "20_20";
                }
                ImageReceiver[] imageReceiverArr = this.V1;
                imageReceiverArr[i].Z(sr5.f(photoSize, tLObject), str, sr5.f(S, tLObject), str, null, i2, null, k97Var, 0);
                ImageReceiver imageReceiver = imageReceiverArr[i];
                if (k97Var.h4()) {
                    f = 18.0f;
                } else {
                    f = 2.0f;
                }
                imageReceiver.q0(ul.M(f));
                this.V = false;
            }
        }
    }

    public final void i0() {
        i59 i59Var = this.e2;
        if (i59Var != null) {
            if (this.P) {
                i59Var.K = ul.M(24.0f);
                this.e2.L = ul.M(24.0f);
                this.e2.M = 0.0f;
            } else {
                kh3 kh3Var = this.u0;
                RectF rectF = kh3Var.F;
                RectF rectF2 = kh3Var.F;
                i59Var.K = rectF.centerY();
                this.e2.L = rectF2.centerX();
                this.e2.M = rectF2.width() / 2.0f;
                if (!qh7.s1(this.F0).O1().h.isEmpty()) {
                    this.e2.M -= ul.O(3.5f);
                }
                i59 i59Var2 = this.e2;
                this.Y1.q();
                i59Var2.getClass();
            }
            i59 i59Var3 = this.e2;
            if (!i59Var3.E && i59Var3.I != null) {
                AnimatorSet animatorSet = i59Var3.B;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    i59Var3.B.cancel();
                }
                i59Var3.E = true;
                i59Var3.F = true;
                i59Var3.D = 0.0f;
                i59Var3.I.getTranslationY();
                Typeface typeface = ul.a;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f59(i59Var3, (byte) 3));
                ofFloat.setInterpolator(n63.h);
                ofFloat.setDuration(250L);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new f59(i59Var3, (byte) 4));
                n63 n63Var = n63.j;
                ofFloat2.setInterpolator(n63Var);
                ofFloat2.setDuration(150L);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat3.addUpdateListener(new f59(i59Var3, (byte) 5));
                ofFloat3.setInterpolator(n63Var);
                ofFloat3.setDuration(135L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                i59Var3.B = animatorSet2;
                animatorSet2.addListener(new g59(i59Var3, (byte) 0));
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playSequentially(ofFloat2, ofFloat3);
                animatorSet3.setStartDelay(180L);
                i59Var3.B.playTogether(ofFloat, animatorSet3);
                i59Var3.B.start();
            }
        }
    }

    @Override
    public final void invalidate() {
        if (dkb.x1) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable != this.y1 && drawable != svb.u1) {
            super.invalidateDrawable(drawable);
        } else {
            invalidate(drawable.getBounds());
        }
    }

    public final boolean j0(int r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh3.j0(int, boolean):boolean");
    }

    public final void k0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh3.k0():void");
    }

    public final void l0(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.Z4 != null && this.f2 != null) {
            requirementToContact = qh7.s1(this.F0).P2(this.f2.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.n2 == z3 && this.p2 == ai3.j(requirementToContact)) {
            return;
        }
        this.n2 = z3;
        this.p2 = ai3.j(requirementToContact);
        if (!z) {
            this.m2.f(this.n2, true);
            if (this.p2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o2.f(z2, true);
        }
        invalidate();
    }

    public final void m0() {
        StaticLayout staticLayout;
        int i;
        if (this.R1 > 0) {
            if (Y()) {
                staticLayout = this.h3;
            } else {
                staticLayout = this.e3;
            }
            if (Y()) {
                i = this.c3;
            } else {
                i = this.b3;
            }
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        qh3[] qh3VarArr = (qh3[]) ((Spanned) text).getSpans(0, text.length(), qh3.class);
                        boolean[] zArr = this.U1;
                        if (qh3VarArr != null && qh3VarArr.length > 0) {
                            int spanStart = ((Spanned) text).getSpanStart(qh3VarArr[0]);
                            if (spanStart < 0) {
                                spanStart = 0;
                            }
                            int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                            if (ceil != 0 && !this.x0 && !this.y0) {
                                ceil += ul.M(3.0f);
                            }
                            for (int i2 = 0; i2 < this.R1; i2++) {
                                this.V1[i2].L0 = i + ceil + ul.M((this.L4 + 2) * i2);
                                zArr[i2] = true;
                            }
                            return;
                        }
                        for (int i3 = 0; i3 < 3; i3++) {
                            zArr[i3] = false;
                        }
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Y1.I();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.V1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].I();
            i++;
        }
        c0();
        this.m3 = um.update(0, this, this.m3, this.e3);
        this.n3 = um.update(0, this, this.n3, this.s3);
        this.o3 = um.update(0, this, this.o3, this.h3);
        this.p3 = um.update(0, this, this.p3, this.z2);
        hm hmVar = this.n4;
        if (hmVar != null) {
            hmVar.a();
        }
        hm hmVar2 = this.o4;
        if (hmVar2 != null) {
            hmVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        float f;
        super.onDetachedFromWindow();
        this.x1 = false;
        this.A1 = false;
        this.B1 = 0.0f;
        this.w3 = false;
        if (getIsPinned() && this.y3) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.x3 = f;
        this.Y1.K();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.V1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].K();
            i++;
        }
        d99 d99Var = this.y1;
        if (d99Var != null) {
            d99Var.stop();
            this.y1.P(true, 0.0f);
            this.y1.setCallback(null);
            this.y1 = null;
            this.z1 = false;
        }
        fm3 fm3Var = this.s4;
        if (fm3Var != null) {
            fm3Var.d.remove(Long.valueOf(this.H0));
        }
        hm hmVar = this.n4;
        if (hmVar != null) {
            hmVar.b();
        }
        hm hmVar2 = this.o4;
        if (hmVar2 != null) {
            hmVar2.b();
        }
        um.release(this, this.m3);
        um.release(this, this.n3);
        um.release(this, this.o3);
        um.release(this, this.p3);
        this.u0.g();
        this.c0 = null;
    }

    @Override
    public void onDraw(android.graphics.Canvas r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        i59 i59Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (X() && (i59Var = this.e2) != null && fma.l1 && i59Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!X() && this.D4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296262, fg6.M0(2131754936, null)));
            }
        }
        bb bbVar = this.q2;
        if (bbVar != null && bbVar.a.q) {
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.i0 == 0.0f && !this.P && !this.F && this.u0.a(this, motionEvent)) {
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
        if (this.H0 != 0 || this.G0 != null) {
            vb vbVar = this.m4;
            if (vbVar != null) {
                vbVar.layout(0, 0, ul.M(22.0f), ul.M(22.0f));
            }
            if (this.q2 != null) {
                byte b2 = this.I;
                boolean z2 = this.r2;
                if (!z2 && !fma.k1) {
                    b = 27;
                } else {
                    b = 29;
                }
                int M2 = ul.M(b2 - b);
                if (this.k0) {
                    i6 = ul.M(8.0f);
                    M = (getMeasuredHeight() - this.q2.getMeasuredHeight()) >> 1;
                } else {
                    if (fg6.a0) {
                        M2 = (i3 - i) - M2;
                    }
                    float f = this.U;
                    if (!z2 && !fma.k1) {
                        i5 = 0;
                    } else {
                        i5 = 6;
                    }
                    int i7 = M2;
                    M = ul.M(f + i5);
                    i6 = i7;
                }
                bb bbVar = this.q2;
                bbVar.layout(i6, M, bbVar.getMeasuredWidth() + i6, this.q2.getMeasuredHeight() + M);
            }
            int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
            if (measuredWidth == this.K4 && !this.A0) {
                return;
            }
            this.A0 = false;
            this.K4 = measuredWidth;
            try {
                z();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b;
        byte b2;
        vb vbVar = this.m4;
        if (vbVar != null) {
            vbVar.measure(View.MeasureSpec.makeMeasureSpec(ul.M(22.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(22.0f), 1073741824));
        }
        bb bbVar = this.q2;
        if (bbVar != null) {
            bbVar.measure(View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), 1073741824));
        }
        if (this.P) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.r2;
            if (!z && !fma.k1) {
                b = this.J;
            } else {
                b = this.K;
            }
            if (U() && ((!z && !fma.k1) || Y())) {
                if (Y()) {
                    b2 = this.M;
                } else {
                    b2 = this.L;
                }
            } else {
                b2 = 0;
            }
            setMeasuredDimension(size, ul.M(b + b2) + (this.s2 ? 1 : 0));
            this.Q = false;
            if (this.P && !U()) {
                z();
                if (this.R) {
                    this.Q = true;
                    z();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), G());
        this.u1 = 0;
        this.v1 = getMeasuredHeight();
    }

    @Override
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        int length;
        k97 captionMessage;
        TLRPC.User X1;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.L0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.J0 == 1) {
            sb.append(fg6.M0(2131754121, null));
            sb.append(". ");
        } else {
            if (this.h2 != null) {
                sb.append(fg6.M0(2131754772, null));
                sb.append(". ");
            }
            if (this.P && this.N != null) {
                sb.append(fg6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.N.title);
                sb.append(". ");
            } else {
                TLRPC.User user = this.f2;
                if (user != null) {
                    if (ijc.B(user)) {
                        sb.append(fg6.M0(2131745939, null));
                    } else if (ijc.u(this.f2)) {
                        sb.append(fg6.M0(2131754237, null));
                    } else {
                        if (this.f2.bot) {
                            sb.append(fg6.M0(2131753142, null));
                            sb.append(". ");
                        }
                        TLRPC.User user2 = this.f2;
                        if (user2.self) {
                            sb.append(fg6.M0(2131745574, null));
                        } else {
                            sb.append(nx2.m(0, user2.first_name, user2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    TLRPC.Chat chat = this.g2;
                    if (chat != null) {
                        if (chat.broadcast) {
                            sb.append(fg6.M0(2131754900, null));
                        } else {
                            sb.append(fg6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.g2.title);
                        sb.append(". ");
                    }
                }
            }
        }
        if (this.j4) {
            sb.append(fg6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.Z0) {
            sb.append(fg6.M0(2131754824, null));
            sb.append(". ");
        }
        if (Z()) {
            sb.append(fg6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.S0;
        if (i > 0) {
            sb.append(fg6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.U0;
        if (i2 > 0) {
            sb.append(fg6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.V0 > 0) {
            sb.append(fg6.M0(2131754836, null));
            sb.append(". ");
        }
        k97 k97Var = this.f1;
        if (k97Var != null && this.J0 == 0) {
            int i3 = this.R0;
            if (i3 == 0) {
                i3 = k97Var.k.date;
            }
            String s = fg6.s(i3, true);
            if (this.f1.O3()) {
                sb.append(fg6.a0("AccDescrSentDate", null, 2131754760, s));
            } else {
                sb.append(fg6.a0("AccDescrReceivedDate", null, 2131754784, s));
            }
            sb.append(". ");
            if (this.g2 != null && !this.f1.O3() && this.f1.q3() && this.f1.k.action == null && (X1 = qh7.s1(this.F0).X1(Long.valueOf(this.f1.k.from_id.user_id))) != null) {
                sb.append(nx2.m(0, X1.first_name, X1.last_name));
                sb.append(". ");
            }
            if (this.h2 == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f1.v);
                if (!this.f1.G3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
                    if (sb2.length() > 0) {
                        sb2.append(". ");
                    }
                    sb2.append(captionMessage.z);
                }
                StaticLayout staticLayout = this.e3;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        xl3 xl3Var;
        if (i == 2131296262 && (xl3Var = this.D4) != null) {
            xl3Var.c5(this);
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

    public void setArchivedPullAnimation(i59 i59Var) {
        this.e2 = i59Var;
    }

    public void setBottomClip(int i) {
        this.v1 = i;
    }

    public void setClipProgress(float f) {
        this.t1 = f;
        invalidate();
    }

    public void setCurrentDialogId(long j) {
        this.H0 = j;
    }

    public void setCustomMessage(String str) {
        if (!TextUtils.equals(this.I0, str)) {
            this.I0 = str;
            z();
            requestLayout();
        }
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.I0 = str;
    }

    public void setDialog(nh3 nh3Var) {
        this.G0 = nh3Var;
        this.l1 = 0;
        j0(0, true);
        E();
        B();
        A();
        F();
    }

    public void setDialogCellDelegate(oh3 oh3Var) {
        this.d0 = oh3Var;
    }

    public void setDialogSelected(boolean z) {
        if (this.q4 != z) {
            invalidate();
        }
        this.q4 = z;
    }

    public void setIsTransitionSupport(boolean z) {
        this.j0 = z;
    }

    public void setMoving(boolean z) {
        this.n = z;
    }

    public void setOpenBotButton(boolean z) {
        if (this.E1 == z) {
            return;
        }
        if (this.I1 == null) {
            this.I1 = new hsb(fg6.M0(2131752997, null), 14.0f, ul.o());
        }
        this.E1 = z;
        this.F1.c(false);
    }

    public void setPinForced(boolean z) {
        this.B3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            z();
        }
        invalidate();
    }

    public void setPreloader(fm3 fm3Var) {
        this.s4 = fm3Var;
    }

    public void setRightFragmentOpenedProgress(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            invalidate();
        }
    }

    public void setSliding(boolean z) {
        this.x1 = z;
    }

    public void setTitleOverride(String str) {
        this.L0 = str;
    }

    public void setTopClip(int i) {
        this.u1 = i;
    }

    @Override
    public void setTranslationX(float f) {
        if (f == this.w1) {
            return;
        }
        this.w1 = f;
        d99 d99Var = this.y1;
        boolean z = true;
        if (d99Var != null && f == 0.0f) {
            d99Var.P(true, 0.0f);
            this.z1 = false;
            this.m1 = fma.l1;
            this.B1 = 0.0f;
            this.x1 = false;
        }
        float f2 = this.w1;
        if (f2 != 0.0f) {
            this.x1 = true;
        } else {
            this.C1 = 0.0f;
            this.B1 = 0.0f;
            this.A1 = false;
        }
        if (this.x1 && !this.w) {
            boolean z2 = this.A1;
            if (Math.abs(f2) < getMeasuredWidth() * 0.45f) {
                z = false;
            }
            this.A1 = z;
            if (z2 != z && this.m1 == fma.l1) {
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
        }
        invalidate();
    }

    public void setVisible(boolean z) {
        if (this.z0 != z) {
            this.z0 = z;
            if (z) {
                invalidate();
            }
        }
    }

    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.H0 != 0 || this.G0 != null) {
                    j0(0, true);
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final CharSequence x(CharSequence charSequence) {
        if (this.R1 > 0) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.insert(0, (CharSequence) " ");
            valueOf.setSpan(new qh3(ul.M(((this.L4 + 2) * this.R1) + 3)), 0, 1, 33);
            return valueOf;
        }
        return charSequence;
    }

    public void z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh3.z():void");
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (dkb.x1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public sh3(Context context, boolean z) {
        this(null, context, z, uic.t0, null);
    }
}
