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
public class cm3 extends di0 implements zpb, e8c {
    public boolean A0;
    public boolean A1;
    public int A2;
    public float A3;
    public int A4;
    public boolean B0;
    public vj9 B1;
    public int B2;
    public boolean B3;
    public float B4;
    public boolean C0;
    public boolean C1;
    public StaticLayout C2;
    public boolean C3;
    public boolean C4;
    public boolean D0;
    public boolean D1;
    public boolean D2;
    public boolean D3;
    public ValueAnimator D4;
    public boolean E0;
    public float E1;
    public float E2;
    public boolean E3;
    public long E4;
    public float F0;
    public float F1;
    public boolean F2;
    public int F3;
    public int F4;
    public un0 G0;
    public float G1;
    public boolean G2;
    public int G3;
    public final gq3 G4;
    public boolean H;
    public boolean H0;
    public boolean H1;
    public Paint H2;
    public int H3;
    public StaticLayout H4;
    public boolean I;
    public final int I0;
    public final v71 I1;
    public Paint I2;
    public float I3;
    public int I4;
    public lxa J;
    public xl3 J0;
    public final Paint J1;
    public boolean J2;
    public boolean J3;
    public int J4;
    public byte K;
    public long K0;
    public final RectF K1;
    public int K2;
    public boolean K3;
    public int K4;
    public byte L;
    public String L0;
    public z4c L1;
    public int L2;
    public int L3;
    public final zl3 L4;
    public byte M;
    public int M0;
    public boolean M1;
    public int M2;
    public LayerDrawable M3;
    public final h8c M4;
    public byte N;
    public long N0;
    public lq3 N1;
    public int N2;
    public int N3;
    public int N4;
    public final byte O;
    public String O0;
    public boolean O1;
    public int O2;
    public boolean O3;
    public byte O4;
    public final byte P;
    public int P0;
    public int P1;
    public int P2;
    public int P3;
    public int P4;
    public TLRPC.TL_forumTopic Q;
    public boolean Q0;
    public int Q1;
    public StaticLayout Q2;
    public int Q3;
    public bm3 Q4;
    public boolean R;
    public boolean R0;
    public String R1;
    public int R2;
    public int R3;
    public GradientDrawable R4;
    public boolean S;
    public boolean S0;
    public int S1;
    public boolean S2;
    public int S3;
    public int S4;
    public boolean T;
    public boolean T0;
    public vj9 T1;
    public boolean T2;
    public int T3;
    public int T4;
    public boolean U;
    public int U0;
    public int U1;
    public boolean U2;
    public boolean U3;
    public Paint U4;
    public Paint V;
    public int V0;
    public boolean V1;
    public boolean V2;
    public final fp0 V3;
    public c29 V4;
    public Paint W;
    public boolean W0;
    public Paint W1;
    public int W2;
    public ValueAnimator W3;
    public Drawable W4;
    public int X0;
    public final boolean[] X1;
    public int X2;
    public ValueAnimator X3;
    public int X4;
    public int Y0;
    public final ImageReceiver[] Y1;
    public int Y2;
    public float Y3;
    public Drawable Y4;
    public int Z0;
    public final boolean[] Z1;
    public int Z2;
    public float Z3;
    public Drawable Z4;
    public float a0;
    public boolean a1;
    public final boolean[] a2;
    public int a3;
    public StaticLayout a4;
    public ColorFilter[] a5;
    public boolean b0;
    public int b1;
    public final ImageReceiver b2;
    public int b3;
    public StaticLayout b4;
    public int[] b5;
    public boolean c0;
    public boolean c1;
    public zo8 c2;
    public int c3;
    public StaticLayout c4;
    public Runnable c5;
    public TextPaint d0;
    public boolean d1;
    public final le0 d2;
    public int d3;
    public StaticLayout d4;
    public boolean e;
    public Paint e0;
    public boolean e1;
    public boolean e2;
    public int e3;
    public boolean e4;
    public final boolean f;
    public de1 f0;
    public float f1;
    public float f2;
    public int f3;
    public boolean f4;
    public yl3 g0;
    public boolean g1;
    public final wl3 g2;
    public int g3;
    public boolean g4;
    public float h;
    public boolean h0;
    public boolean h1;
    public xf9 h2;
    public StaticLayout h3;
    public int h4;
    public boolean i0;
    public fi7 i1;
    public TLRPC.User i2;
    public StaticLayout i3;
    public int i4;
    public boolean j0;
    public ArrayList j1;
    public TLRPC.Chat j2;
    public int j3;
    public int j4;
    public Drawable[] k0;
    public boolean k1;
    public TLRPC.EncryptedChat k2;
    public StaticLayout k3;
    public int k4;
    public float l0;
    public CharSequence l1;
    public CharSequence l2;
    public final Stack l3;
    public StaticLayout l4;
    public boolean m0;
    public int m1;
    public int m2;
    public final ArrayList m3;
    public boolean m4;
    public boolean n;
    public boolean n0;
    public int n1;
    public boolean n2;
    public final Stack n3;
    public boolean n4;
    public int o0;
    public int o1;
    public TLRPC.DraftMessage o2;
    public final ArrayList o3;
    public boolean o4;
    public float p0;
    public boolean p1;
    public final io p2;
    public yn p3;
    public final wb p4;
    public rdc q0;
    public boolean q1;
    public boolean q2;
    public yn q3;
    public final pn q4;
    public vj9 r;
    public Paint r0;
    public float r1;
    public final io r2;
    public yn r3;
    public final pn r4;
    public int s;
    public Paint s0;
    public float s1;
    public long s2;
    public yn s3;
    public byte s4;
    public boolean t0;
    public float t1;
    public cb t2;
    public int t3;
    public boolean t4;
    public boolean u0;
    public float u1;
    public final boolean u2;
    public int u3;
    public final RectF u4;
    public boolean v0;
    public int v1;
    public boolean v2;
    public StaticLayout v3;
    public oq3 v4;
    public boolean w;
    public omd w0;
    public float w1;
    public boolean w2;
    public boolean w3;
    private Path w4;
    public boolean x;
    public final ul3 x0;
    public int x1;
    public boolean x2;
    public int x3;
    public RectF x4;
    public boolean y;
    private Path y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public y8b z0;
    public float z1;
    public boolean z2;
    public boolean z3;
    public int z4;

    public cm3(gq3 gq3Var, Context context, boolean z, int i, h8c h8cVar) {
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
        ul3 ul3Var = new ul3(this);
        this.x0 = ul3Var;
        this.C0 = true;
        this.F0 = 0.0f;
        this.g1 = false;
        this.h1 = false;
        this.I1 = new v71(this);
        this.J1 = new Paint(1);
        this.K1 = new RectF();
        this.O1 = false;
        this.X1 = new boolean[3];
        this.Y1 = new ImageReceiver[3];
        this.Z1 = new boolean[3];
        this.a2 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b2 = imageReceiver;
        this.d2 = new le0((h8c) null);
        this.g2 = new wl3((byte) 0);
        m93 m93Var = m93.h;
        this.p2 = new io(this, 0L, 350L, m93Var);
        this.r2 = new io(this, 0L, 350L, m93Var);
        this.l3 = new Stack();
        this.m3 = new ArrayList();
        this.n3 = new Stack();
        this.o3 = new ArrayList();
        this.O3 = true;
        this.V3 = new fp0(320L, this, m93Var);
        this.Y3 = 1.0f;
        this.Z3 = 1.0f;
        this.u4 = new RectF();
        this.A4 = -1;
        this.K4 = -1;
        this.L4 = new zl3(this);
        ul3Var.I = true;
        this.M4 = h8cVar;
        this.G4 = gq3Var;
        l8c.Q(context);
        this.y = false;
        this.H = false;
        imageReceiver.p0(cn.M(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i2 < imageReceiverArr.length) {
                imageReceiverArr[i2] = new ImageReceiver(this);
                ImageReceiver imageReceiver2 = this.Y1[i2];
                imageReceiver2.y = true;
                imageReceiver2.p0(cn.M(2.0f));
                this.Y1[i2].C1 = true;
                i2++;
            } else {
                this.u2 = z;
                this.I0 = i;
                wb wbVar = new wb((byte) 11, context, this);
                this.p4 = wbVar;
                addView(wbVar);
                this.q4 = new pn(cn.M(22.0f), wbVar);
                this.r4 = new pn(cn.M(17.0f), this);
                this.b2.C1 = true;
                return;
            }
        }
    }

    public static SpannableStringBuilder L(int i, CharSequence charSequence, CharSequence charSequence2) {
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

    private fi7 getCaptionMessage() {
        if (this.j1 == null) {
            fi7 fi7Var = this.i1;
            if (fi7Var == null || (fi7Var.z == null && !fi7.I2(fi7Var.k))) {
                return null;
            }
            return this.i1;
        }
        int i = 0;
        fi7 fi7Var2 = null;
        for (int i2 = 0; i2 < this.j1.size(); i2++) {
            fi7 fi7Var3 = (fi7) this.j1.get(i2);
            if (fi7Var3 != null && (fi7Var3.z != null || fi7.I2(fi7Var3.k))) {
                if (!TextUtils.isEmpty(fi7Var3.z) || fi7.I2(fi7Var3.k)) {
                    i++;
                }
                fi7Var2 = fi7Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return fi7Var2;
    }

    private int getCollapsedHeight() {
        byte b;
        byte b2;
        boolean z = this.u2;
        if (!z && !yxa.l1) {
            b = this.M;
        } else {
            b = this.N;
        }
        int M = cn.M(b) + 1;
        if (this.T) {
            M += cn.M(20.0f);
        }
        if (P() && ((!z && !yxa.l1) || U())) {
            if (U()) {
                b2 = this.P;
            } else {
                b2 = this.O;
            }
            return cn.M(b2) + M;
        }
        return M;
    }

    private Paint getPaintReorderGradient() {
        int u0 = l8c.u0(l8c.X5, this.M4);
        if (this.T4 != u0 || this.U4 == null) {
            this.T4 = u0;
            if (this.U4 == null) {
                this.U4 = new Paint(1);
            }
            this.U4.setShader(new LinearGradient(0.0f, 0.0f, cn.M(24.0f), 0.0f, new int[]{0, u0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.U4;
    }

    private TextPaint getTimeTextPaint() {
        if (this.J3) {
            if (Q()) {
                return l8c.G0;
            }
            return l8c.H0;
        }
        return l8c.F0;
    }

    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.Q;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public static SpannableString k0() {
        SpannableString spannableString = new SpannableString("* ");
        pr2 pr2Var = new pr2(2131232157, 0);
        pr2Var.c(cn.M(20.0f));
        pr2Var.I = cn.M(13.0f);
        pr2Var.r = -cn.M(3.5f);
        spannableString.setSpan(pr2Var, 0, 1, 33);
        return spannableString;
    }

    public final void B() {
        boolean z;
        float f;
        cb cbVar;
        if (this.o0 > 0 && !this.y2 && !V() && (((cbVar = this.t2) == null || !cbVar.a.q) && !this.x0.w)) {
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
        this.p0 = f;
    }

    public final int C() {
        float f;
        if (U() && !this.m0 && !this.e) {
            if (!this.u2 && !yxa.l1) {
                f = 91.0f;
            } else {
                f = 86.0f;
            }
            int M = cn.M(f);
            if (this.v2) {
                M++;
            }
            if (P()) {
                return cn.M(this.P) + M;
            }
            return M;
        }
        return getCollapsedHeight();
    }

    public final void D(int i, int i2) {
        this.B4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.D4 = ofFloat;
        ofFloat.setDuration(220L);
        this.D4.setInterpolator(m93.f);
        this.z4 = i;
        this.y4 = i2;
        this.D4.addUpdateListener(new sl3(this, (byte) 2));
        this.D4.addListener(new vl3(this, (byte) 2));
        this.C4 = true;
        this.D4.start();
    }

    public final boolean E(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.E(android.graphics.Canvas):boolean");
    }

    public final void F(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i != 0 || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                di0.o(this.Y2, this.Z2, l8c.U0);
                int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.scale(f2, f2, l8c.U0.getBounds().centerX(), l8c.T0.getBounds().centerY());
                    l8c.U0.setAlpha((int) (f * 255.0f));
                }
                l8c.U0.draw(canvas);
                if (i2 != 0) {
                    canvas.restore();
                    l8c.U0.setAlpha(255);
                }
                invalidate();
            } else if (z3) {
                if (z2) {
                    di0.o(this.a3, this.Z2, l8c.T0);
                    if (z4) {
                        canvas.save();
                        canvas.scale(f2, f2, l8c.T0.getBounds().centerX(), l8c.T0.getBounds().centerY());
                        l8c.T0.setAlpha((int) (255.0f * f));
                    } else if (i != 0) {
                        canvas.save();
                        canvas.scale(f2, f2, l8c.T0.getBounds().centerX(), l8c.T0.getBounds().centerY());
                        int i3 = (int) (255.0f * f);
                        l8c.T0.setAlpha(i3);
                        l8c.S0.setAlpha(i3);
                    }
                    l8c.T0.draw(canvas);
                    if (z4) {
                        canvas.restore();
                        canvas.save();
                        canvas.translate((1.0f - f) * cn.M(4.0f), 0.0f);
                    }
                    di0.o(this.W2, this.Z2, l8c.S0);
                    l8c.S0.draw(canvas);
                    if (z4) {
                        canvas.restore();
                        l8c.T0.setAlpha(255);
                        return;
                    } else if (i != 0) {
                        canvas.restore();
                        l8c.T0.setAlpha(255);
                        l8c.S0.setAlpha(255);
                        return;
                    } else {
                        return;
                    }
                }
                di0.o(this.X2, this.Z2, l8c.Q0);
                int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i4 != 0) {
                    canvas.save();
                    canvas.scale(f2, f2, l8c.Q0.getBounds().centerX(), l8c.T0.getBounds().centerY());
                    l8c.Q0.setAlpha((int) (f * 255.0f));
                }
                l8c.Q0.draw(canvas);
                if (i4 != 0) {
                    canvas.restore();
                    l8c.Q0.setAlpha(255);
                }
            }
        }
    }

    public final void H(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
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
        if (!U() && !T()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if ((this.J3 && this.O3) || this.Y3 != 1.0f) {
            if (this.V0 == 0 && !this.W0) {
                f2 = 1.0f - this.Y3;
            } else {
                f2 = this.Y3;
            }
            int i8 = 255;
            if (z2) {
                if (this.W == null) {
                    Paint paint2 = new Paint();
                    this.W = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.W.setStrokeWidth(cn.M(2.0f));
                    this.W.setStrokeJoin(Paint.Join.ROUND);
                    this.W.setStrokeCap(Paint.Cap.ROUND);
                }
                f3 = 1.0f;
                this.W.setColor(or2.f(Color.alpha(v0) / 255.0f, l8c.v0(null, l8c.X5, false), or2.p(l8c.v0(null, l8c.m9, false), 255)));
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
                    i6 = l8c.Nk;
                } else {
                    i6 = l8c.Mk;
                }
                int u0 = l8c.u0(i6, this.M4);
                paint.setColor(u0);
                l8c.J0.setColor(u0);
                if (z) {
                    i7 = 30;
                } else {
                    i7 = 40;
                }
                i8 = i7;
                z4 = true;
            } else {
                if (!z && this.M0 == 0) {
                    paint = l8c.t0;
                } else {
                    paint = l8c.v0;
                }
                z4 = false;
            }
            StaticLayout staticLayout = this.b4;
            RectF rectF3 = this.u4;
            if (staticLayout != null && this.V0 != 0) {
                paint.setAlpha((int) ((f3 - this.A3) * i8));
                l8c.J0.setAlpha((int) ((f3 - this.A3) * 255.0f));
                float f5 = f2 * 2.0f;
                if (f5 > f3) {
                    f4 = f3;
                } else {
                    f4 = f5;
                }
                float f6 = f3 - f4;
                float f7 = (i3 * f6) + (i2 * f4);
                float f8 = i;
                rectF3.set(f7, f8, (this.S3 * f6) + (this.R3 * f4) + f7 + cn.M(12.666f), cn.M(20.666f) + i);
                if (f2 <= 0.5f) {
                    interpolation = m93.g.getInterpolation(f5);
                } else {
                    interpolation = m93.i.getInterpolation(f3 - ((f2 - 0.5f) * 2.0f));
                }
                float f9 = (interpolation * 0.1f) + f3;
                canvas.save();
                float f10 = f9 * f;
                canvas.scale(f10, f10, rectF3.centerX(), rectF3.centerY());
                if (z3) {
                    if (this.w4 == null || (rectF2 = this.x4) == null || !rectF2.equals(rectF3)) {
                        RectF rectF4 = this.x4;
                        if (rectF4 == null) {
                            this.x4 = new RectF(rectF3);
                        } else {
                            rectF4.set(rectF3);
                        }
                        Path path = this.w4;
                        if (path == null) {
                            path = new Path();
                            this.w4 = path;
                        }
                        xie.a(path, this.x4, cn.M(10.33f));
                    }
                    canvas.drawPath(this.w4, paint);
                    if (z2) {
                        canvas.drawPath(this.w4, this.W);
                    }
                } else {
                    canvas.drawRoundRect(rectF3, cn.M(11.5f), cn.M(11.5f), paint);
                    if (z2) {
                        canvas.drawRoundRect(rectF3, cn.M(11.5f), cn.M(11.5f), this.W);
                    }
                }
                if (this.c4 != null) {
                    canvas.save();
                    canvas.translate(cn.O(6.333f) + f7, cn.O(3.0f) + f8);
                    this.c4.draw(canvas);
                    canvas.restore();
                }
                int alpha = l8c.J0.getAlpha();
                float f11 = alpha;
                l8c.J0.setAlpha((int) (f11 * f4));
                if (this.d4 != null) {
                    canvas.save();
                    float O = cn.O(6.333f) + f7;
                    if (this.U3) {
                        i5 = cn.M(17.0f);
                    } else {
                        i5 = -cn.M(17.0f);
                    }
                    canvas.translate(O, cn.O(3.0f) + (i5 * f6) + f8);
                    this.d4.draw(canvas);
                    canvas.restore();
                } else if (this.a4 != null) {
                    canvas.save();
                    float O2 = cn.O(6.333f) + f7;
                    if (this.U3) {
                        i4 = cn.M(17.0f);
                    } else {
                        i4 = -cn.M(17.0f);
                    }
                    canvas.translate(O2, cn.O(3.0f) + (i4 * f6) + f8);
                    this.a4.draw(canvas);
                    canvas.restore();
                }
                if (this.b4 != null) {
                    l8c.J0.setAlpha((int) (f11 * f6));
                    canvas.save();
                    float O3 = cn.O(6.333f) + f7;
                    if (this.U3) {
                        M = -cn.M(17.0f);
                    } else {
                        M = cn.M(17.0f);
                    }
                    canvas.translate(O3, cn.O(3.0f) + (M * f4) + f8);
                    this.b4.draw(canvas);
                    canvas.restore();
                }
                l8c.J0.setAlpha(alpha);
                canvas.restore();
            } else {
                if (this.V0 != 0) {
                    staticLayout = this.a4;
                }
                paint.setAlpha((int) ((f3 - this.A3) * i8));
                l8c.J0.setAlpha((int) ((f3 - this.A3) * 255.0f));
                float f12 = i;
                rectF3.set(i2, f12, cn.M(12.666f) + this.R3 + i2, cn.M(20.666f) + i);
                int save = canvas.save();
                if (f != f3) {
                    canvas.scale(f, f, rectF3.centerX(), rectF3.centerY());
                }
                if (f2 != f3) {
                    canvas.scale(f2, f2, rectF3.centerX(), rectF3.centerY());
                }
                if (z3) {
                    if (this.w4 == null || (rectF = this.x4) == null || !rectF.equals(rectF3)) {
                        RectF rectF5 = this.x4;
                        if (rectF5 == null) {
                            this.x4 = new RectF(rectF3);
                        } else {
                            rectF5.set(rectF3);
                        }
                        Path path2 = this.w4;
                        if (path2 == null) {
                            path2 = new Path();
                            this.w4 = path2;
                        }
                        xie.a(path2, this.x4, cn.M(10.33f));
                    }
                    canvas.drawPath(this.w4, paint);
                    if (z2) {
                        canvas.drawPath(this.w4, this.W);
                    }
                } else {
                    canvas.drawRoundRect(rectF3, cn.M(11.5f), cn.M(11.5f), paint);
                    if (z2) {
                        canvas.drawRoundRect(rectF3, cn.M(11.5f), cn.M(11.5f), this.W);
                    }
                }
                if (staticLayout != null) {
                    canvas.save();
                    canvas.translate(cn.M(6.333f) + i2, cn.O(3.0f) + f12);
                    staticLayout.draw(canvas);
                    canvas.restore();
                }
                canvas.restoreToCount(save);
            }
            if (z4) {
                l8c.J0.setColor(l8c.v0(null, l8c.Q8, false));
            }
        }
    }

    public boolean I() {
        return false;
    }

    public final java.lang.CharSequence J() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.J():java.lang.CharSequence");
    }

    public final java.lang.CharSequence K() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.K():java.lang.CharSequence");
    }

    public final CharSequence M() {
        bm3 bm3Var = this.Q4;
        if (bm3Var == null) {
            bm3Var = new bm3(this);
            this.Q4 = bm3Var;
        }
        bm3Var.a(this.I0, this.i1, this.j2);
        this.Q4.getClass();
        bm3 bm3Var2 = this.Q4;
        this.P4 = bm3Var2.c;
        this.i0 = bm3Var2.d;
        return bm3Var2.g;
    }

    public final ColorFilter N(int i, int i2) {
        ColorFilter[] colorFilterArr = this.a5;
        if (colorFilterArr == null) {
            this.b5 = new int[4];
            colorFilterArr = new ColorFilter[4];
            this.a5 = colorFilterArr;
        }
        if (i2 != this.b5[i] || colorFilterArr[i] == null) {
            this.b5[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.a5[i];
    }

    public final SpannableStringBuilder O(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence charSequence2;
        CharSequence N2;
        TLRPC.Message message;
        CharSequence charSequence3;
        int size;
        String G;
        int size2;
        String M0;
        boolean z2;
        String str2;
        CharSequence charSequence4;
        SpannableStringBuilder valueOf;
        fi7 captionMessage = getCaptionMessage();
        fi7 fi7Var = this.i1;
        Paint.FontMetricsInt fontMetricsInt = null;
        if (fi7Var != null) {
            charSequence2 = fi7Var.v;
        } else {
            charSequence2 = null;
        }
        this.h0 = true;
        if (!TextUtils.isEmpty(str)) {
            return L(i, str, charSequence);
        }
        fi7 fi7Var2 = this.i1;
        TLRPC.Message message2 = fi7Var2.k;
        int i2 = 0;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence5 = fi7Var2.w;
            if (charSequence5 == null || ((message2.action instanceof TLRPC.TL_messageActionTopicCreate) && this.S)) {
                charSequence5 = fi7Var2.v;
            }
            if (fi7.P4(fi7Var2)) {
                valueOf = L(i, charSequence5, charSequence);
                if (this.i1.j2[0] instanceof mx4) {
                    int i3 = this.I0;
                    TLRPC.TL_forumTopic g = pq7.v1(i3).m4.g(-fi7.E0(this.i1.k), fi7.i2(i3, this.i1.k, true, false));
                    if (g != null) {
                        ((mx4) this.i1.j2[0]).b(g.icon_color);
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
        } else if (captionMessage != null && (captionMessage.z != null || fi7.I2(captionMessage.k))) {
            CharSequence charSequence6 = captionMessage.z;
            if (charSequence6 != null) {
                str2 = charSequence6.toString();
            } else {
                str2 = captionMessage.k.message;
            }
            if (fi7.d5(captionMessage.k)) {
                charSequence4 = k0();
            } else if (!this.b0) {
                charSequence4 = "";
            } else if (fi7.X4(captionMessage.k)) {
                charSequence4 = "📹 ";
            } else if (fi7.d5(captionMessage.k)) {
                charSequence4 = "🎤 ";
            } else if (captionMessage.U3()) {
                charSequence4 = "🎧 ";
            } else if (fi7.d4(captionMessage.k)) {
                charSequence4 = "🖼 ";
            } else {
                charSequence4 = "📎 ";
            }
            if (captionMessage.A2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.d2;
                int measuredWidth = getMeasuredWidth() - cn.M(this.L + 47);
                if (this.c0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.d0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.d0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.c2) {
                    charSequence7 = cn.R(charSequence7, (String) captionMessage.b2.get(0), measuredWidth, this.d0);
                }
                return new SpannableStringBuilder(charSequence4).append(charSequence7);
            }
            int length = str2.length();
            CharSequence charSequence8 = str2;
            if (length > 150) {
                charSequence8 = str2.subSequence(0, 150);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.i6();
            x57.i(captionMessage.k.entities, charSequence8, spannableString, 264);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.d0;
                if (textPaint != null) {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                x57.a(arrayList, spannableString, fontMetricsInt);
            }
            CharSequence append = new SpannableStringBuilder(charSequence4).append(cn.N2(spannableString));
            if (z) {
                append = u(append);
            }
            return L(i, append, charSequence);
        } else {
            fi7 fi7Var3 = this.i1;
            TLRPC.Message message4 = fi7Var3.k;
            TL_iv.RichMessage richMessage = message4.rich_message;
            h8c h8cVar = this.M4;
            if (richMessage != null) {
                if (richMessage.blocks.size() == 1) {
                    z2 = fi7.Y2(this.i1.k.rich_message.blocks.get(0));
                } else {
                    z2 = false;
                }
                SpannableStringBuilder L = L(i, this.i1.v, charSequence);
                if (z2 && !U()) {
                    try {
                        fx4 fx4Var = new fx4(l8c.j9, h8cVar);
                        if (this.c0) {
                            i2 = charSequence.length() + 2;
                        }
                        L.setSpan(fx4Var, i2, L.length(), 33);
                        return L;
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                return L;
            } else if (message4.media != null && !fi7Var3.R3()) {
                this.d0 = l8c.E0[this.H0 ? 1 : 0];
                int i4 = l8c.i9;
                fi7 fi7Var4 = this.i1;
                TLRPC.MessageMedia messageMedia = fi7Var4.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                    TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
                    if (tL_textWithEntities != null && tL_textWithEntities.entities != null) {
                        SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                        x57.i(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString2, -1);
                        x57.a(tL_messageMediaPoll.poll.question.entities, spannableString2, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                        charSequence3 = jm3.a(2131231059, spannableString2, true);
                    } else {
                        charSequence3 = jm3.a(2131231059, tL_textWithEntities.text, true);
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
                    if (tL_textWithEntities3 != null && tL_textWithEntities3.entities != null) {
                        SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                        TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                        x57.i(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString3, -1);
                        x57.a(tL_messageMediaToDo.todo.title.entities, spannableString3, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                        charSequence3 = jm3.a(2131231053, spannableString3, true);
                    } else {
                        charSequence3 = jm3.a(2131231053, tL_textWithEntities3.text, true);
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
                    charSequence3 = jm3.a(2131231054, messageMedia.game.title, true);
                } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
                    charSequence3 = messageMedia.title;
                } else if (fi7Var4.D == 14) {
                    charSequence3 = y50.j("🎧 \u2068", fi7Var4.A1(true), " - ", this.i1.C1(true), "\u2069");
                } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                    int size3 = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
                    if (this.V1) {
                        if (size3 > 1) {
                            M0 = xo6.G(size3, "Media", new Object[0]);
                        } else {
                            M0 = xo6.M0(2131753886, null);
                        }
                    } else if (size3 > 1) {
                        M0 = xo6.G(size3, "Photos", new Object[0]);
                    } else {
                        M0 = xo6.M0(2131753901, null);
                    }
                    charSequence3 = djb.b1(xo6.a0(null, null, 2131753902, M0));
                    i4 = l8c.j9;
                } else if (this.U1 > 1) {
                    boolean z3 = this.V1;
                    ArrayList arrayList2 = this.j1;
                    if (z3) {
                        if (arrayList2 == null) {
                            size2 = 0;
                        } else {
                            size2 = arrayList2.size();
                        }
                        G = xo6.G(size2, "Media", new Object[0]);
                    } else {
                        if (arrayList2 == null) {
                            size = 0;
                        } else {
                            size = arrayList2.size();
                        }
                        G = xo6.G(size, "Photos", new Object[0]);
                    }
                    charSequence3 = G;
                    i4 = l8c.j9;
                } else {
                    charSequence3 = charSequence2.toString();
                    i4 = l8c.j9;
                }
                if (charSequence3 instanceof String) {
                    charSequence3 = ((String) charSequence3).replace('\n', ' ');
                }
                if (fi7.d5(this.i1.k) && TextUtils.isEmpty(this.i1.k.message)) {
                    charSequence3 = new SpannableStringBuilder(k0()).append(charSequence3);
                }
                if (z) {
                    charSequence3 = u(charSequence3);
                }
                SpannableStringBuilder L2 = L(i, charSequence3, charSequence);
                if (!U()) {
                    try {
                        fx4 fx4Var2 = new fx4(i4, h8cVar);
                        if (this.c0) {
                            i2 = charSequence.length() + 2;
                        }
                        L2.setSpan(fx4Var2, i2, L2.length(), 33);
                        return L2;
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                    }
                }
                return L2;
            } else {
                fi7 fi7Var5 = this.i1;
                String str3 = fi7Var5.k.message;
                if (str3 != null) {
                    if (fi7Var5.A2()) {
                        CharSequence charSequence9 = this.i1.d2;
                        N2 = str3;
                        if (charSequence9 != null) {
                            N2 = charSequence9;
                        }
                        int measuredWidth2 = getMeasuredWidth() - cn.M(this.L + 33);
                        if (this.c0) {
                            if (!TextUtils.isEmpty(charSequence)) {
                                measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(charSequence.toString()));
                            }
                            measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(": "));
                        }
                        if (measuredWidth2 > 0) {
                            N2 = cn.R(N2, (String) this.i1.b2.get(0), measuredWidth2, this.d0);
                        }
                    } else {
                        int length2 = str3.length();
                        CharSequence charSequence10 = str3;
                        if (length2 > 150) {
                            charSequence10 = str3.subSequence(0, 150);
                        }
                        N2 = cn.N2(charSequence10);
                    }
                    ?? spannableString4 = new SpannableString(N2);
                    fi7 fi7Var6 = this.i1;
                    if (fi7Var6 != null) {
                        fi7Var6.i6();
                    }
                    fi7 fi7Var7 = this.i1;
                    Pattern pattern = x57.X1;
                    x57.i(fi7Var7.k.entities, fi7Var7.v, spannableString4, 264);
                    fi7 fi7Var8 = this.i1;
                    if (fi7Var8 != null && (message = fi7Var8.k) != null) {
                        ArrayList<TLRPC.MessageEntity> arrayList3 = message.entities;
                        TextPaint textPaint2 = this.d0;
                        if (textPaint2 != null) {
                            fontMetricsInt = textPaint2.getFontMetricsInt();
                        }
                        x57.a(arrayList3, spannableString4, fontMetricsInt);
                    }
                    if (z) {
                        spannableString4 = u(spannableString4);
                    }
                    return L(i, spannableString4, charSequence);
                }
                return new SpannableStringBuilder();
            }
        }
    }

    public final boolean P() {
        omd omdVar = this.w0;
        if (omdVar != null && !((ArrayList) omdVar.d).isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean Q() {
        if (hh2.Y(this.j2)) {
            return !this.h1;
        }
        if (this.S) {
            return this.d1;
        }
        TLRPC.Chat chat = this.j2;
        if (chat != null && chat.forum && this.Q == null) {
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

    public final boolean T() {
        if (this.M0 != 0) {
            return true;
        }
        return false;
    }

    public boolean U() {
        TLRPC.Chat chat;
        if (!R() && !this.S0 && (chat = this.j2) != null) {
            if (!chat.forum) {
                if (hh2.p0(chat)) {
                    if (!hh2.A(this.I0, this.j2, 24)) {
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

    public final boolean V() {
        TLRPC.User user;
        if (!U() && !this.x0.w && (user = this.i2) != null && !user.self) {
            TLRPC.UserStatus userStatus = user.status;
            int i = this.I0;
            if (userStatus == null || userStatus.expires > 0 || !pq7.v1(i).f0.containsKey(Long.valueOf(this.i2.id))) {
                TLRPC.UserStatus userStatus2 = this.i2.status;
                if (userStatus2 != null && userStatus2.expires > ConnectionsManager.getInstance(i).getCurrentTime()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean W(float f) {
        if (!xo6.a0) {
            if (f >= 0.0f && f < cn.M(60.0f)) {
                return true;
            }
            return false;
        } else if (f >= getMeasuredWidth() - cn.M(60.0f) && f < getMeasuredWidth()) {
            return true;
        } else {
            return false;
        }
    }

    public final void X(boolean z, boolean z2) {
        if ((!getIsPinned() && z) || this.B3 == z) {
            if (!getIsPinned()) {
                this.B3 = false;
                return;
            }
            return;
        }
        this.B3 = z;
        float f = 1.0f;
        if (z2) {
            if (z) {
                f = 0.0f;
            }
            this.A3 = f;
        } else {
            if (!z) {
                f = 0.0f;
            }
            this.A3 = f;
        }
        invalidate();
    }

    public final void Y() {
        float f;
        boolean z = yxa.m1;
        this.p1 = z;
        float f2 = 1.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.G1 = f;
        this.d2.o = f;
        this.w1 = 0.0f;
        this.A1 = false;
        if (!getIsPinned() || !this.B3) {
            f2 = 0.0f;
        }
        this.A3 = f2;
        this.z3 = true;
        this.r1 = 0.0f;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        pn pnVar = this.q4;
        if (pnVar != null && this.z3) {
            pnVar.a();
        }
        pn pnVar2 = this.r4;
        if (pnVar2 != null && this.z3) {
            pnVar2.a();
        }
    }

    public final void a0(boolean z, boolean z2) {
        if (this.t2 == null) {
            if (!z) {
                return;
            }
            cb cbVar = new cb(this, getContext(), this.M4, (byte) 1);
            this.t2 = cbVar;
            cbVar.b(-1, l8c.X5, l8c.e7);
            this.t2.setDrawUnchecked(false);
            this.t2.setDrawBackgroundAsArc(3);
            addView(this.t2);
        }
        this.t2.a(z, z2);
        B();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.S8));
        hashSet.add(Integer.valueOf(l8c.c9));
        hashSet.add(Integer.valueOf(l8c.a9));
        hashSet.add(Integer.valueOf(l8c.i9));
        hashSet.add(Integer.valueOf(l8c.R8));
        hashSet.add(Integer.valueOf(l8c.d9));
        hashSet.add(Integer.valueOf(l8c.j9));
        hashSet.add(Integer.valueOf(l8c.e9));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.X5));
        hashSet.add(Integer.valueOf(l8c.e7));
        hashSet.add(Integer.valueOf(l8c.X8));
        hashSet.add(Integer.valueOf(l8c.W8));
        hashSet.add(Integer.valueOf(l8c.S5));
        hashSet.add(Integer.valueOf(l8c.m9));
        hashSet.add(Integer.valueOf(l8c.T8));
        hashSet.add(Integer.valueOf(l8c.h9));
        hashSet.add(Integer.valueOf(l8c.g9));
        hashSet.add(Integer.valueOf(l8c.f9));
        hashSet.add(Integer.valueOf(l8c.b9));
        hashSet.add(Integer.valueOf(l8c.t9));
        hashSet.add(Integer.valueOf(l8c.xi));
        hashSet.add(Integer.valueOf(l8c.Bi));
        hashSet.add(Integer.valueOf(l8c.P8));
        hashSet.add(Integer.valueOf(l8c.O8));
        hashSet.add(Integer.valueOf(l8c.uk));
        hashSet.add(Integer.valueOf(l8c.vk));
        hashSet.add(Integer.valueOf(l8c.N8));
        hashSet.add(Integer.valueOf(l8c.Nk));
        hashSet.add(Integer.valueOf(l8c.Mk));
        hashSet.add(Integer.valueOf(l8c.Q8));
    }

    public final void b0(long j, fi7 fi7Var, int i, boolean z, boolean z2) {
        int i2;
        boolean z3;
        if (this.K0 != j) {
            this.A4 = -1;
        }
        this.K0 = j;
        this.E4 = System.currentTimeMillis();
        this.i1 = fi7Var;
        this.x2 = z;
        this.Q0 = false;
        this.U0 = i;
        if (fi7Var != null) {
            int i3 = fi7Var.k.edit_date;
        }
        this.V0 = 0;
        this.W0 = false;
        if (fi7Var != null) {
            i2 = fi7Var.i1();
        } else {
            i2 = 0;
        }
        this.o1 = i2;
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = 0;
        if (fi7Var != null && fi7Var.R4()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.a1 = z3;
        fi7 fi7Var2 = this.i1;
        if (fi7Var2 != null) {
            this.b1 = fi7Var2.k.send_state;
        }
        g0(0, z2);
    }

    public final void c0(TLRPC.Dialog dialog, int i, int i2) {
        boolean z;
        if (this.K0 != dialog.id) {
            ValueAnimator valueAnimator = this.D4;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.D4.cancel();
            }
            this.C4 = false;
            this.A4 = -1;
        }
        this.K0 = dialog.id;
        this.E4 = System.currentTimeMillis();
        boolean z2 = true;
        this.Q0 = true;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            this.N0 = dialog.community_id;
        } else {
            this.N0 = 0L;
        }
        if (dialog instanceof TLRPC.TL_dialogFolder) {
            this.M0 = ((TLRPC.TL_dialogFolder) dialog).folder.id;
            xf9 xf9Var = this.h2;
            if (xf9Var != null) {
                xf9Var.H = this;
                xf9Var.h();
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
        Runnable runnable = this.c5;
        if (runnable == null) {
            z2 = false;
        }
        if (z != z2) {
            if (!z) {
                if (runnable != null) {
                    runnable.run();
                    this.c5 = null;
                }
            } else {
                this.c5 = j38.f(this.I0).h(this, j38.o3, new hj2(this, (byte) 29));
            }
        }
        if (this.w0 == null) {
            this.w0 = new omd(this);
        }
        this.n1 = i2;
        this.o1 = 0;
        if (g0(0, false)) {
            requestLayout();
        }
        z();
        y();
        x();
        B();
    }

    public final void d0(TLRPC.TL_forumTopic tL_forumTopic, long j, fi7 fi7Var, boolean z, boolean z2) {
        boolean z3;
        xf9 xf9Var;
        this.Q = tL_forumTopic;
        if (tL_forumTopic != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.S = z3;
        if (this.K0 != j) {
            this.A4 = -1;
        }
        Drawable drawable = fi7Var.j2[0];
        if (drawable instanceof mx4) {
            ((mx4) drawable).b(tL_forumTopic.icon_color);
        }
        this.K0 = j;
        this.E4 = System.currentTimeMillis();
        this.i1 = fi7Var;
        this.Q0 = false;
        this.j0 = z;
        this.U0 = fi7Var.k.date;
        this.W0 = false;
        this.o1 = fi7Var.i1();
        this.a1 = fi7Var.R4();
        fi7 fi7Var2 = this.i1;
        if (fi7Var2 != null) {
            this.b1 = fi7Var2.k.send_state;
        }
        if (!z2) {
            this.A4 = -1;
        }
        if (tL_forumTopic != null) {
            this.j1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.Q;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (xf9Var = this.h2) != null) {
            xf9Var.H = this;
            xf9Var.h();
        }
        g0(0, z2);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.S && !this.I && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.x0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(int i, fi7 fi7Var) {
        boolean z;
        boolean z2;
        int i2;
        String str;
        float f;
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = fi7Var.p0;
        TLObject tLObject = fi7Var.n0;
        if (fi7Var.J4()) {
            TL_stories.StoryItem storyItem = fi7Var.k.media.storyItem;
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
        TLRPC.PhotoSize T = ok4.T(arrayList);
        TLRPC.PhotoSize photoSize = null;
        if (T == null) {
            T = ok4.y(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize y = ok4.y(arrayList, cn.b1(false), false, null, true);
        if (T != y) {
            photoSize = y;
        }
        if (photoSize == null || !ix3.q(this.I0).d(fi7Var)) {
            photoSize = T;
        }
        if (T != null) {
            if (!this.V1 && !fi7.X4(fi7Var.k) && !fi7Var.s4()) {
                z = false;
            } else {
                z = true;
            }
            this.V1 = z;
            int i3 = this.U1;
            if (i3 < 3) {
                this.U1 = i3 + 1;
                if ((fi7.X4(fi7Var.k) || fi7Var.s4()) && !fi7Var.C2()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.Z1[i] = z2;
                this.a2[i] = fi7Var.C2();
                if (fi7Var.D == 1 && photoSize != null) {
                    i2 = photoSize.size;
                } else {
                    i2 = 0;
                }
                if (fi7Var.C2()) {
                    str = "5_5_b";
                } else {
                    str = "20_20";
                }
                ImageReceiver[] imageReceiverArr = this.Y1;
                imageReceiverArr[i].Y(xz5.f(photoSize, tLObject), str, xz5.f(T, tLObject), str, null, i2, null, fi7Var, 0);
                ImageReceiver imageReceiver = imageReceiverArr[i];
                if (fi7Var.s4()) {
                    f = 18.0f;
                } else {
                    f = 2.0f;
                }
                imageReceiver.p0(cn.M(f));
                this.b0 = false;
            }
        }
    }

    public final void f0() {
        xf9 xf9Var = this.h2;
        if (xf9Var != null) {
            if (this.S) {
                xf9Var.K = cn.M(24.0f);
                this.h2.L = cn.M(24.0f);
                this.h2.M = 0.0f;
            } else {
                ul3 ul3Var = this.x0;
                RectF rectF = ul3Var.F;
                RectF rectF2 = ul3Var.F;
                xf9Var.K = rectF.centerY();
                this.h2.L = rectF2.centerX();
                this.h2.M = rectF2.width() / 2.0f;
                if (!pq7.v1(this.I0).R1().h.isEmpty()) {
                    this.h2.M -= cn.O(3.5f);
                }
                xf9 xf9Var2 = this.h2;
                this.b2.p();
                xf9Var2.getClass();
            }
            xf9 xf9Var3 = this.h2;
            if (!xf9Var3.E && xf9Var3.I != null) {
                AnimatorSet animatorSet = xf9Var3.B;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    xf9Var3.B.cancel();
                }
                xf9Var3.E = true;
                xf9Var3.F = true;
                xf9Var3.D = 0.0f;
                xf9Var3.I.getTranslationY();
                Typeface typeface = cn.a;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new vf9(xf9Var3, (byte) 3));
                ofFloat.setInterpolator(m93.h);
                ofFloat.setDuration(250L);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new vf9(xf9Var3, (byte) 4));
                m93 m93Var = m93.j;
                ofFloat2.setInterpolator(m93Var);
                ofFloat2.setDuration(150L);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat3.addUpdateListener(new vf9(xf9Var3, (byte) 5));
                ofFloat3.setInterpolator(m93Var);
                ofFloat3.setDuration(135L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                xf9Var3.B = animatorSet2;
                animatorSet2.addListener(new j59(xf9Var3, (byte) 5));
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playSequentially(ofFloat2, ofFloat3);
                animatorSet3.setStartDelay(180L);
                xf9Var3.B.playTogether(ofFloat, animatorSet3);
                xf9Var3.B.start();
            }
        }
    }

    public final boolean g0(int r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.g0(int, boolean):boolean");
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
        if (!this.D3 && !this.E3) {
            return false;
        }
        return true;
    }

    public fi7 getMessage() {
        return this.i1;
    }

    public int getMessageId() {
        return this.o1;
    }

    public java.lang.String getMessageNameString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.getMessageNameString():java.lang.String");
    }

    public long getStarsPrice() {
        return this.s2;
    }

    @Override
    public float getTranslationX() {
        return this.z1;
    }

    public final void h0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.h0():void");
    }

    public final void i0(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.c5 != null && this.i2 != null) {
            requirementToContact = pq7.v1(this.I0).S2(this.i2.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.q2 == z3 && this.s2 == km3.j(requirementToContact)) {
            return;
        }
        this.q2 = z3;
        this.s2 = km3.j(requirementToContact);
        if (!z) {
            this.p2.g(this.q2, true);
            if (this.s2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.r2.g(z2, true);
        }
        invalidate();
    }

    @Override
    public final void invalidate() {
        if (lwb.A1) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable != this.B1 && drawable != l8c.s1) {
            super.invalidateDrawable(drawable);
        } else {
            invalidate(drawable.getBounds());
        }
    }

    public final void j0() {
        StaticLayout staticLayout;
        int i;
        if (this.U1 > 0) {
            if (U()) {
                staticLayout = this.k3;
            } else {
                staticLayout = this.h3;
            }
            if (U()) {
                i = this.f3;
            } else {
                i = this.e3;
            }
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        am3[] am3VarArr = (am3[]) ((Spanned) text).getSpans(0, text.length(), am3.class);
                        boolean[] zArr = this.X1;
                        if (am3VarArr != null && am3VarArr.length > 0) {
                            int spanStart = ((Spanned) text).getSpanStart(am3VarArr[0]);
                            if (spanStart < 0) {
                                spanStart = 0;
                            }
                            int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                            if (ceil != 0 && !this.A0 && !this.B0) {
                                ceil += cn.M(3.0f);
                            }
                            for (int i2 = 0; i2 < this.U1; i2++) {
                                this.Y1[i2].O0 = i + ceil + cn.M((this.O4 + 2) * i2);
                                zArr[i2] = true;
                            }
                            return;
                        }
                        for (int i3 = 0; i3 < 3; i3++) {
                            zArr[i3] = false;
                        }
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b2.H();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].H();
            i++;
        }
        Y();
        this.p3 = co.update(0, this, this.p3, this.h3);
        this.q3 = co.update(0, this, this.q3, this.v3);
        this.r3 = co.update(0, this, this.r3, this.k3);
        this.s3 = co.update(0, this, this.s3, this.C2);
        pn pnVar = this.q4;
        if (pnVar != null) {
            pnVar.a();
        }
        pn pnVar2 = this.r4;
        if (pnVar2 != null) {
            pnVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        float f;
        super.onDetachedFromWindow();
        this.A1 = false;
        this.D1 = false;
        this.E1 = 0.0f;
        this.z3 = false;
        if (getIsPinned() && this.B3) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.A3 = f;
        this.b2.J();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].J();
            i++;
        }
        vj9 vj9Var = this.B1;
        if (vj9Var != null) {
            vj9Var.stop();
            this.B1.P(true, 0.0f);
            this.B1.setCallback(null);
            this.B1 = null;
            this.C1 = false;
        }
        oq3 oq3Var = this.v4;
        if (oq3Var != null) {
            oq3Var.d.remove(Long.valueOf(this.K0));
        }
        pn pnVar = this.q4;
        if (pnVar != null) {
            pnVar.b();
        }
        pn pnVar2 = this.r4;
        if (pnVar2 != null) {
            pnVar2.b();
        }
        co.release(this, this.p3);
        co.release(this, this.q3);
        co.release(this, this.r3);
        co.release(this, this.s3);
        this.x0.g();
        this.f0 = null;
    }

    @Override
    public void onDraw(android.graphics.Canvas r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        xf9 xf9Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (T() && (xf9Var = this.h2) != null && yxa.m1 && xf9Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!T() && this.G4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296262, xo6.M0(2131754936, null)));
            }
        }
        cb cbVar = this.t2;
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
            wb wbVar = this.p4;
            if (wbVar != null) {
                wbVar.layout(0, 0, cn.M(22.0f), cn.M(22.0f));
            }
            if (this.t2 != null) {
                byte b2 = this.L;
                boolean z2 = this.u2;
                if (!z2 && !yxa.l1) {
                    b = 27;
                } else {
                    b = 29;
                }
                int M2 = cn.M(b2 - b);
                if (this.n0) {
                    i6 = cn.M(8.0f);
                    M = (getMeasuredHeight() - this.t2.getMeasuredHeight()) >> 1;
                } else {
                    if (xo6.a0) {
                        M2 = (i3 - i) - M2;
                    }
                    float f = this.a0;
                    if (!z2 && !yxa.l1) {
                        i5 = 0;
                    } else {
                        i5 = 6;
                    }
                    int i7 = M2;
                    M = cn.M(f + i5);
                    i6 = i7;
                }
                cb cbVar = this.t2;
                cbVar.layout(i6, M, cbVar.getMeasuredWidth() + i6, this.t2.getMeasuredHeight() + M);
            }
            int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
            if (measuredWidth == this.N4 && !this.D0) {
                return;
            }
            this.D0 = false;
            this.N4 = measuredWidth;
            try {
                v();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b;
        byte b2;
        wb wbVar = this.p4;
        if (wbVar != null) {
            wbVar.measure(View.MeasureSpec.makeMeasureSpec(cn.M(22.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(22.0f), 1073741824));
        }
        cb cbVar = this.t2;
        if (cbVar != null) {
            cbVar.measure(View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), 1073741824));
        }
        if (this.S) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.u2;
            if (!z && !yxa.l1) {
                b = this.M;
            } else {
                b = this.N;
            }
            if (P() && ((!z && !yxa.l1) || U())) {
                if (U()) {
                    b2 = this.P;
                } else {
                    b2 = this.O;
                }
            } else {
                b2 = 0;
            }
            setMeasuredDimension(size, cn.M(b + b2) + (this.v2 ? 1 : 0));
            this.T = false;
            if (this.S && !P()) {
                v();
                if (this.U) {
                    this.T = true;
                    v();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), C());
        this.x1 = 0;
        this.y1 = getMeasuredHeight();
    }

    @Override
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        int length;
        fi7 captionMessage;
        TLRPC.User a2;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.O0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.M0 == 1) {
            sb.append(xo6.M0(2131754089, null));
            sb.append(". ");
        } else {
            if (this.k2 != null) {
                sb.append(xo6.M0(2131754772, null));
                sb.append(". ");
            }
            if (this.S && this.Q != null) {
                sb.append(xo6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.Q.title);
                sb.append(". ");
            } else {
                TLRPC.User user = this.i2;
                if (user != null) {
                    if (uwc.B(user)) {
                        sb.append(xo6.M0(2131745825, null));
                    } else if (uwc.u(this.i2)) {
                        sb.append(xo6.M0(2131754205, null));
                    } else {
                        if (this.i2.bot) {
                            sb.append(xo6.M0(2131753111, null));
                            sb.append(". ");
                        }
                        TLRPC.User user2 = this.i2;
                        if (user2.self) {
                            sb.append(xo6.M0(2131745460, null));
                        } else {
                            sb.append(j03.m(0, user2.first_name, user2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    TLRPC.Chat chat = this.j2;
                    if (chat != null) {
                        if (chat.broadcast) {
                            sb.append(xo6.M0(2131754900, null));
                        } else {
                            sb.append(xo6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.j2.title);
                        sb.append(". ");
                    }
                }
            }
        }
        if (this.m4) {
            sb.append(xo6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.c1) {
            sb.append(xo6.M0(2131754824, null));
            sb.append(". ");
        }
        if (V()) {
            sb.append(xo6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.V0;
        if (i > 0) {
            sb.append(xo6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.X0;
        if (i2 > 0) {
            sb.append(xo6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.Y0 > 0) {
            sb.append(xo6.M0(2131754836, null));
            sb.append(". ");
        }
        fi7 fi7Var = this.i1;
        if (fi7Var != null && this.M0 == 0) {
            int i3 = this.U0;
            if (i3 == 0) {
                i3 = fi7Var.k.date;
            }
            String s = xo6.s(i3, true);
            if (this.i1.Z3()) {
                sb.append(xo6.a0("AccDescrSentDate", null, 2131754760, s));
            } else {
                sb.append(xo6.a0("AccDescrReceivedDate", null, 2131754784, s));
            }
            sb.append(". ");
            if (this.j2 != null && !this.i1.Z3() && this.i1.B3() && this.i1.k.action == null && (a2 = pq7.v1(this.I0).a2(Long.valueOf(this.i1.k.from_id.user_id))) != null) {
                sb.append(j03.m(0, a2.first_name, a2.last_name));
                sb.append(". ");
            }
            if (this.k2 == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.i1.v);
                if (!this.i1.R3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
                    if (sb2.length() > 0) {
                        sb2.append(". ");
                    }
                    sb2.append(captionMessage.z);
                }
                StaticLayout staticLayout = this.h3;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        gq3 gq3Var;
        if (i == 2131296262 && (gq3Var = this.G4) != null) {
            gq3Var.k5(this);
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

    public void setArchivedPullAnimation(xf9 xf9Var) {
        this.h2 = xf9Var;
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

    public void setDialog(xl3 xl3Var) {
        this.J0 = xl3Var;
        this.o1 = 0;
        g0(0, true);
        z();
        y();
        x();
        B();
    }

    public void setDialogCellDelegate(yl3 yl3Var) {
        this.g0 = yl3Var;
    }

    public void setDialogSelected(boolean z) {
        if (this.t4 != z) {
            invalidate();
        }
        this.t4 = z;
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
            this.L1 = new z4c(xo6.M0(2131752966, null), 14.0f, cn.o());
        }
        this.H1 = z;
        this.I1.c(false);
    }

    public void setPinForced(boolean z) {
        this.E3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            v();
        }
        invalidate();
    }

    public void setPreloader(oq3 oq3Var) {
        this.v4 = oq3Var;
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
        vj9 vj9Var = this.B1;
        boolean z = true;
        if (vj9Var != null && f == 0.0f) {
            vj9Var.P(true, 0.0f);
            this.C1 = false;
            this.p1 = yxa.m1;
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
            if (z2 != z && this.p1 == yxa.m1) {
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
            valueOf.setSpan(new am3(cn.M(((this.O4 + 2) * this.U1) + 3)), 0, 1, 33);
            return valueOf;
        }
        return charSequence;
    }

    @Override
    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.K0 != 0 || this.J0 != null) {
                    g0(0, true);
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.v():void");
    }

    public final void x() {
        TLRPC.Message message;
        fi7 fi7Var = this.i1;
        if (fi7Var != null && (message = fi7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && this.a1) {
                oj2 e = oj2.e(this.I0);
                long j = this.K0;
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
                e.q(j, s9c.c(chatTheme), chatTheme, false);
            }
        }
    }

    public final void y() {
        boolean z;
        float f;
        TLRPC.Chat chat = this.j2;
        if (chat != null && chat.call_active && chat.call_not_empty) {
            z = true;
        } else {
            z = false;
        }
        this.y2 = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.t1 = f;
    }

    public final void z() {
        float f;
        TLRPC.User a2;
        if (this.i2 != null && (a2 = pq7.v1(this.I0).a2(Long.valueOf(this.i2.id))) != null) {
            this.i2 = a2;
        }
        if (V()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.s1 = f;
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lwb.A1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public cm3(Context context, boolean z) {
        this(null, context, z, hwc.w0, null);
    }
}
