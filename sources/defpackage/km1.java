package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AlignmentSpan;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Stack;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
public class km1 extends mg0 implements qs3, ut7, yo5 {
    public static final HashMap x2;
    public float A0;
    public StaticLayout A1;
    public float B0;
    public float B1;
    public boolean C0;
    public StaticLayout C1;
    public boolean D0;
    public float D1;
    public boolean E;
    public final xb9 E0;
    public final TextPaint E1;
    public boolean F;
    public float F0;
    public final TextPaint F1;
    public boolean G;
    public float G0;
    public final TextPaint G1;
    public final int H;
    public o2b H0;
    public TLRPC.Document H1;
    public final ImageReceiver I;
    public axc I0;
    public TLRPC.VideoSize I1;
    public Drawable J;
    public boolean J0;
    public final RadialProgress2 J1;
    private Path K;
    public float K0;
    public int K1;
    public final uc0 L;
    public float L0;
    public boolean L1;
    public StaticLayout M;
    public float M0;
    public RectF M1;
    public int N;
    public final RectF N0;
    public final gf1 N1;
    public int O;
    public mmb O0;
    public boolean O1;
    public StaticLayout P;
    public k97 P0;
    public ColorMatrixColorFilter P1;
    public int Q;
    public int Q0;
    public CornerPathEffect Q1;
    public int R;
    public CharSequence R0;
    private Path R1;
    public int S;
    public n15 S0;
    public hsb S1;
    public int T;
    public int T0;
    public final View T1;
    public int U;
    public int U0;
    private Path U1;
    public int V;
    public Paint V0;
    public final s2b V1;
    public boolean W;
    public TextPaint W0;
    public int W1;
    public final ArrayList X0;
    public final ArrayList X1;
    public final ArrayList Y0;
    public rd Y1;
    private Path Z0;
    public boolean Z1;
    public boolean a0;
    public int a1;
    public int a2;
    public RadialProgressView b0;
    public int b1;
    public TLRPC.TL_messageActionStarGiftOnchainOffer b2;
    public float c0;
    public final RectF c1;
    public boolean c2;
    public final jeb d0;
    public boolean d1;
    public int d2;
    public int e;
    public boolean e0;
    public boolean e1;
    public boolean e2;
    public int f;
    public boolean f0;
    public hm1 f1;
    public t15 f2;
    public boolean g0;
    public final nvb g1;
    public float g2;
    public final z51 h;
    public boolean h0;
    public int h1;
    public final Paint h2;
    public boolean i0;
    public int i1;
    public boolean i2;
    public int j0;
    public StaticLayout j1;
    public View.OnClickListener j2;
    public boolean k0;
    public Paint k1;
    public int k2;
    public int l0;
    public hsb l1;
    private final Path l2;
    public boolean m0;
    public StaticLayout m1;
    public final float[] m2;
    public lf6 n;
    public w5c n0;
    public boolean n1;
    public final float[] n2;
    public final RectF o0;
    public boolean o1;
    private final Path o2;
    public final ArrayList p0;
    public int p1;
    public final int[] p2;
    public final Stack q0;
    public final zm q1;
    public int q2;
    public final boolean r;
    public qm r0;
    public uo3 r1;
    public SpannableStringBuilder r2;
    public View s;
    public TextPaint s0;
    public im1 s1;
    public boolean s2;
    public float t0;
    public int t1;
    public Runnable t2;
    public float u0;
    public int u1;
    public PorterDuffColorFilter u2;
    public int v0;
    public int v1;
    public int v2;
    public final int w;
    public boolean w0;
    public hsb w1;
    public final jm1 w2;
    public URLSpan x;
    public sr5 x0;
    public StaticLayout x1;
    public axa y;
    public float y0;
    public boolean y1;
    public float z0;
    public TextPaint z1;

    static {
        HashMap hashMap = new HashMap();
        x2 = hashMap;
        f10.r(1, hashMap, "1⃣", 3, "2⃣");
        f10.r(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public km1(nvb nvbVar, Context context, boolean z) {
        super(context);
        this.h = new z51(this);
        int i = uic.t0;
        this.H = i;
        jeb jebVar = new jeb(null, false);
        this.d0 = jebVar;
        this.m0 = true;
        this.o0 = new RectF();
        this.p0 = new ArrayList();
        this.q0 = new Stack();
        this.E0 = new xb9(this);
        this.N0 = new RectF();
        this.T0 = -1;
        this.U0 = -1;
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new Path();
        this.c1 = new RectF();
        this.d1 = true;
        this.e1 = false;
        this.n1 = false;
        this.o1 = false;
        this.q1 = new zm(this, 0L, 320L, n63.h);
        this.y1 = true;
        TextPaint textPaint = new TextPaint(1);
        this.E1 = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.F1 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.G1 = textPaint3;
        this.J1 = new RadialProgress2(this, null);
        this.N1 = new gf1(this, (byte) 3);
        this.U1 = new Path();
        this.X1 = new ArrayList();
        this.a2 = -1;
        this.d2 = -1;
        this.h2 = new Paint(1);
        this.l2 = new Path();
        this.m2 = new float[8];
        this.n2 = new float[8];
        this.o2 = new Path();
        this.p2 = new int[]{16842910, 16842919};
        this.w2 = new jm1(this);
        jebVar.a = false;
        this.r = z;
        this.g1 = nvbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.q0(ul.u / 2);
        this.L = new uc0((nvb) null);
        this.w = ss3.q(i).k();
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        View view = new View(context);
        this.T1 = view;
        view.setBackground(svb.f0(svb.r1(0.1f, -16777216), 7, ul.M(16.0f)));
        view.setVisibility(8);
        addView(view);
        s2b s2bVar = new s2b(10);
        this.V1 = s2bVar;
        s2bVar.N = 100;
        s2bVar.I = false;
        s2bVar.L = true;
        s2bVar.G = false;
        s2bVar.J = true;
        s2bVar.H = true;
        s2bVar.r = (byte) 1;
        s2bVar.w = 0.98f;
        s2bVar.v = 0.98f;
        s2bVar.u = 0.98f;
        s2bVar.g = false;
        s2bVar.o = 0.0f;
        s2bVar.x = (short) 750;
        s2bVar.y = (short) 750;
        s2bVar.c();
    }

    public static SpannableStringBuilder G(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ul.H2(str, false, ul.M(6.0f), -ul.M(1.3f), 0.8f, 2131231201));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new qh3(ul.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            cm1.j();
            spannableStringBuilder.setSpan(cm1.g(ul.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static float a0(StaticLayout staticLayout) {
        float f = 0.0f;
        for (int i = 0; i < staticLayout.getLineCount(); i++) {
            float ceil = (int) Math.ceil(staticLayout.getLineWidth(i));
            if (ceil > f) {
                f = ceil;
            }
        }
        return f;
    }

    private float getWalletActionTop() {
        return ul.M(11.0f) + this.S + this.O;
    }

    private void setStarsPaused(boolean z) {
        s2b s2bVar = this.V1;
        boolean z2 = s2bVar.g;
        ArrayList arrayList = s2bVar.n;
        if (z == z2) {
            return;
        }
        s2bVar.g = z;
        if (z) {
            s2bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            r2b r2bVar = (r2b) arrayList.get(i);
            r2bVar.a = (System.currentTimeMillis() - s2bVar.Q) + r2bVar.a;
        }
        invalidate();
    }

    public final boolean A(float f, int i) {
        xb9 xb9Var = this.E0;
        if (!xb9Var.H) {
            return false;
        }
        float y = getY() + xb9Var.c;
        if (y <= f || (y + xb9Var.m) - ul.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void B() {
        String str;
        String M0;
        String G;
        SpannableStringBuilder spannableStringBuilder;
        String a0;
        int M = this.i1 - ul.M(16.0f);
        TextPaint textPaint = this.E1;
        textPaint.setTextSize(ul.M(14.0f));
        TextPaint textPaint2 = this.F1;
        textPaint2.setTextSize(ul.M(13.0f));
        TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.P0.k.action;
        int i = tL_messageActionGiftCode.months;
        TLRPC.Chat M02 = qh7.s1(this.H).M0(Long.valueOf(-ai3.n(tL_messageActionGiftCode.boost_peer)));
        if (M02 == null) {
            str = null;
        } else {
            str = M02.title;
        }
        boolean z = tL_messageActionGiftCode.via_giveaway;
        if (tL_messageActionGiftCode.unclaimed) {
            M0 = fg6.M0(2131753162, "BoostingUnclaimedPrize");
        } else {
            M0 = fg6.M0(2131753528, "BoostingCongratulations");
        }
        if (i == 12) {
            G = fg6.G(1, "BoldYears", new Object[0]);
        } else {
            G = fg6.G(i, "BoldMonths", new Object[0]);
        }
        if (z) {
            if (tL_messageActionGiftCode.unclaimed) {
                spannableStringBuilder = new SpannableStringBuilder(ul.U2(fg6.a0(null, null, 2131753152, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                ez6.s(null, null, 2131753161, new Object[]{G}, spannableStringBuilder);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(ul.U2(fg6.a0(null, null, 2131753293, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                ez6.s(null, null, 2131753294, new Object[]{G}, spannableStringBuilder);
            }
        } else {
            if (str == null) {
                a0 = fg6.M0(2131753296, null);
            } else {
                a0 = fg6.a0("BoostingReceivedGiftFrom", null, 2131753297, str);
            }
            spannableStringBuilder = new SpannableStringBuilder(ul.U2(a0));
            spannableStringBuilder.append((CharSequence) "\n\n");
            ez6.s(null, null, 2131753298, new Object[]{G}, spannableStringBuilder);
        }
        String M03 = fg6.M0(2131753295, "BoostingReceivedGiftOpenBtn");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        valueOf.setSpan(new vfc(ul.o()), 0, valueOf.length(), 33);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        this.j1 = new StaticLayout(valueOf, textPaint, M, alignment, 1.1f, 0.0f, false);
        this.m1 = null;
        this.l1 = null;
        im1 im1Var = this.s1;
        if (im1Var != null) {
            um.release(im1Var.i, im1Var.h);
        }
        im1 im1Var2 = new im1(this);
        this.s1 = im1Var2;
        im1Var2.a(M, textPaint2, spannableStringBuilder);
        SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
        valueOf2.setSpan(new vfc(ul.o()), 0, valueOf2.length(), 33);
        this.o1 = false;
        this.p1 = 0;
        this.w1 = null;
        StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) Q("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
        this.x1 = staticLayout;
        this.y1 = true;
        this.D1 = a0(staticLayout);
    }

    public final void E(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        ?? r4;
        int i3;
        int a;
        CharSequence charSequence4 = charSequence2;
        int M = i2 - ul.M(16.0f);
        k97 k97Var = this.P0;
        if (k97Var != null && k97Var.D == 30) {
            M -= ul.M(16.0f);
        }
        int i4 = M;
        if (charSequence != null) {
            k97 k97Var2 = this.P0;
            TextPaint textPaint = this.E1;
            if (k97Var2 != null && k97Var2.D == 30) {
                textPaint.setTextSize(ul.M(14.0f));
            } else {
                textPaint.setTextSize(ul.M(16.0f));
            }
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new vfc(ul.o()), 0, valueOf.length(), 33);
            r4 = 0;
            this.j1 = new StaticLayout(valueOf, textPaint, i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            r4 = 0;
            this.j1 = null;
        }
        this.m1 = null;
        if (spannableStringBuilder != null) {
            hsb hsbVar = new hsb(spannableStringBuilder, 10.0f, null);
            this.l1 = hsbVar;
            hsbVar.a.linkColor = -1;
        } else {
            this.l1 = null;
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        TextPaint textPaint2 = this.F1;
        if (tL_messageActionStarGiftOnchainOffer != null) {
            textPaint2.setTextSize(Q("paintChatActionText").getTextSize());
        } else {
            k97 k97Var3 = this.P0;
            if (k97Var3 != null) {
                if (k97Var3.D == 35) {
                    textPaint2.setTextSize(ul.M(14.3f));
                } else if (Y() || (i3 = this.P0.D) == 30 || i3 == 18 || i3 == 31 || i3 == 37 || i3 == 33) {
                    textPaint2.setTextSize(ul.M(13.0f));
                }
            }
            textPaint2.setTextSize(ul.M(15.0f));
        }
        int M2 = i4 - ul.M(12.0f);
        k97 k97Var4 = this.P0;
        if (k97Var4 != null && k97Var4.D == 22 && k97.B0(k97Var4.k) >= 0 && (a = uk5.a(charSequence4, textPaint2)) < M2 && a > M2 / 5.0f) {
            M2 = a;
        }
        im1 im1Var = this.s1;
        if (charSequence4 == null) {
            if (im1Var != null) {
                um.release(im1Var.i, im1Var.h);
                this.s1 = null;
            }
            this.o1 = r4;
        } else {
            if (im1Var == null) {
                this.s1 = new im1(this);
            }
            try {
                charSequence4 = yx3.m(charSequence4, textPaint2.getFontMetricsInt(), r4, null, r4);
            } catch (Exception unused) {
            }
            this.s1.a(M2, textPaint2, charSequence4);
            if (z && this.s1.d.getLineCount() > 3) {
                this.o1 = !this.n1;
                this.p1 = this.s1.d.getLineBottom(2);
                this.w1 = new hsb(fg6.M0(2131750217, null), textPaint2.getTextSize() / ul.p, ul.o());
                int lineBottom = this.s1.d.getLineBottom(2);
                this.u1 = lineBottom;
                this.v1 = lineBottom - this.s1.d.getLineTop(2);
                this.t1 = (int) this.s1.d.getLineRight(2);
            } else {
                this.o1 = r4;
                this.q1.f(true, true);
                this.p1 = r4;
            }
            if (this.o1) {
                int lineEnd = this.s1.d.getLineEnd(2) - 1;
                im1 im1Var2 = this.s1;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(r4, lineEnd);
                }
                im1Var2.a(M2, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new vfc(ul.o()), r4, valueOf2.length(), 33);
            boolean z3 = true;
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) Q("paintChatActionText"), i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.x1 = staticLayout;
            if (!z2 || this.o1) {
                z3 = r4;
            }
            this.y1 = z3;
            this.D1 = a0(staticLayout);
        } else {
            this.x1 = null;
            this.y1 = r4;
            this.D1 = 0.0f;
        }
        if (str != null) {
            if (this.Q1 == null) {
                this.Q1 = new CornerPathEffect(ul.M(5.0f));
            }
            if (this.R1 == null) {
                Path path = new Path();
                this.R1 = path;
                t15.d(path, 1.35f, r4);
            }
            hsb hsbVar2 = new hsb(str, i, ul.o());
            this.S1 = hsbVar2;
            hsbVar2.p = ul.M(62.0f);
            return;
        }
        this.R1 = null;
        this.S1 = null;
    }

    public final void F(int r21, java.lang.CharSequence r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km1.F(int, java.lang.CharSequence):void");
    }

    public final void H(Canvas canvas, boolean z) {
        km1 km1Var;
        Paint paint;
        Paint paint2;
        nvb nvbVar;
        float f;
        float f2;
        float f3;
        float f4;
        nvb nvbVar2;
        float f5;
        Paint paint3;
        Paint paint4;
        int i;
        int i2;
        Canvas canvas2;
        float f6;
        float f7;
        float f8;
        RectF rectF;
        int i3;
        im1 im1Var;
        int i4;
        float M;
        axc axcVar;
        int M2;
        int lineCount;
        RectF rectF2;
        ArrayList arrayList;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Paint paint5;
        int i11;
        int i12;
        float f9;
        ArrayList arrayList2;
        StaticLayout staticLayout;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        km1 km1Var2 = this;
        if (km1Var2.r) {
            if (!km1Var2.S() || z) {
                if (!km1Var2.S() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        Paint Q = km1Var2.Q("paintChatActionBackground");
        Paint Q2 = km1Var2.Q("paintChatActionBackgroundDarken");
        km1Var2.s0 = (TextPaint) km1Var2.Q("paintChatActionText");
        int i19 = km1Var2.T0;
        nvb nvbVar3 = km1Var2.g1;
        if (i19 >= 0) {
            int w0 = svb.w0(i19, nvbVar3);
            if (km1Var2.V0 == null) {
                Paint paint6 = new Paint(1);
                km1Var2.V0 = paint6;
                paint6.setColor(w0);
                TextPaint textPaint = new TextPaint(1);
                km1Var2.W0 = textPaint;
                textPaint.setTypeface(ul.o());
                km1Var2.W0.setTextSize(ul.M(Math.max(16, fma.R0) - 2));
                km1Var2.W0.setColor(svb.w0(km1Var2.U0, nvbVar3));
            }
            Q = km1Var2.V0;
            km1Var2.s0 = km1Var2.W0;
        }
        if (km1Var2.d1) {
            km1Var2.d1 = false;
            km1Var2.a1 = km1Var2.getWidth();
            km1Var2.b1 = 0;
            Path path = km1Var2.Z0;
            StaticLayout staticLayout2 = km1Var2.M;
            int measuredWidth = km1Var2.getMeasuredWidth() / 2;
            int M3 = ul.M(4.0f);
            f2 = 6.0f;
            ArrayList arrayList3 = km1Var2.X0;
            arrayList3.clear();
            if (staticLayout2 == null) {
                lineCount = 0;
            } else {
                lineCount = staticLayout2.getLineCount();
            }
            f3 = 8.0f;
            int M4 = ul.M(11.0f);
            f = 4.0f;
            int M5 = ul.M(8.0f);
            int i20 = 0;
            f4 = 2.0f;
            int i21 = 0;
            while (i20 < lineCount) {
                nvb nvbVar4 = nvbVar3;
                int ceil = (int) Math.ceil(staticLayout2.getLineWidth(i20));
                if (i20 != 0 && (i18 = i21 - ceil) > 0) {
                    i16 = ceil;
                    if (i18 <= (M4 * 1.5f) + M5) {
                        i17 = i21;
                        i20 = xg4.g(i17, i20, 1, arrayList3);
                        i21 = i17;
                        nvbVar3 = nvbVar4;
                    }
                } else {
                    i16 = ceil;
                }
                i17 = i16;
                i20 = xg4.g(i17, i20, 1, arrayList3);
                i21 = i17;
                nvbVar3 = nvbVar4;
            }
            nvbVar = nvbVar3;
            for (int i22 = lineCount - 2; i22 >= 0; i22--) {
                int intValue = ((Integer) arrayList3.get(i22)).intValue();
                int i23 = i21 - intValue;
                if (i23 > 0) {
                    i15 = intValue;
                    if (i23 <= (M4 * 1.5f) + M5) {
                        arrayList3.set(i22, Integer.valueOf(i21));
                    }
                } else {
                    i15 = intValue;
                }
                i21 = i15;
                arrayList3.set(i22, Integer.valueOf(i21));
            }
            int M6 = ul.M(3.0f);
            int M7 = ul.M(6.0f);
            int i24 = M4 - M6;
            ArrayList arrayList4 = km1Var2.Y0;
            arrayList4.clear();
            path.reset();
            float f10 = measuredWidth;
            path.moveTo(f10, M3);
            int i25 = i21;
            int i26 = 0;
            int i27 = 0;
            while (true) {
                rectF2 = km1Var2.c1;
                if (i27 >= lineCount) {
                    break;
                }
                int intValue2 = ((Integer) arrayList3.get(i27)).intValue();
                int lineBottom = staticLayout2.getLineBottom(i27);
                int i28 = lineCount;
                int i29 = i28 - 1;
                if (i27 < i29) {
                    paint5 = Q2;
                    i11 = ((Integer) arrayList3.get(i27 + 1)).intValue();
                } else {
                    paint5 = Q2;
                    i11 = 0;
                }
                int i30 = lineBottom - i26;
                if (i27 == 0 || intValue2 > i25) {
                    i30 = ul.M(3.0f) + i30;
                }
                if (i27 == i29 || intValue2 > i11) {
                    i30 = ul.M(3.0f) + i30;
                }
                Paint paint7 = Q;
                float f11 = (intValue2 / 2.0f) + f10;
                if (i27 != i29 && intValue2 < i11 && i27 != 0 && intValue2 < i25) {
                    i12 = M7;
                } else {
                    i12 = M5;
                }
                if (i27 != 0 && intValue2 <= i25) {
                    f9 = f11;
                    if (intValue2 < i25) {
                        float f12 = f9 + i24;
                        staticLayout = staticLayout2;
                        arrayList2 = arrayList3;
                        rectF2.set(f12, M3, (i12 << 1) + f12, i14 + M3);
                        z();
                        path.arcTo(rectF2, -90.0f, -90.0f);
                    } else {
                        arrayList2 = arrayList3;
                        staticLayout = staticLayout2;
                    }
                } else {
                    f9 = f11;
                    arrayList2 = arrayList3;
                    staticLayout = staticLayout2;
                    rectF2.set((f9 - M6) - M4, M3, f9 + i24, (M4 << 1) + M3);
                    z();
                    path.arcTo(rectF2, -90.0f, 90.0f);
                }
                M3 += i30;
                if (i27 != i29 && intValue2 < i11) {
                    M3 -= ul.M(3.0f);
                    i30 -= ul.M(3.0f);
                }
                if (i27 != 0 && intValue2 < i25) {
                    M3 -= ul.M(3.0f);
                    i30 -= ul.M(3.0f);
                }
                arrayList4.add(Integer.valueOf(i30));
                if (i27 != i29 && intValue2 <= i11) {
                    if (intValue2 < i11) {
                        float f13 = f9 + i24;
                        rectF2.set(f13, M3 - i13, (i12 << 1) + f13, M3);
                        z();
                        path.arcTo(rectF2, 180.0f, -90.0f);
                    }
                } else {
                    rectF2.set((f9 - M6) - M4, M3 - (M4 << 1), f9 + i24, M3);
                    z();
                    path.arcTo(rectF2, 0.0f, 90.0f);
                }
                i27++;
                km1Var2 = this;
                i25 = intValue2;
                i26 = lineBottom;
                lineCount = i28;
                Q2 = paint5;
                Q = paint7;
                staticLayout2 = staticLayout;
                arrayList3 = arrayList2;
            }
            paint = Q;
            paint2 = Q2;
            ArrayList arrayList5 = arrayList3;
            StaticLayout staticLayout3 = staticLayout2;
            int i31 = lineCount - 1;
            int i32 = i31;
            while (i32 >= 0) {
                if (i32 != 0) {
                    arrayList = arrayList5;
                    i5 = ((Integer) arrayList.get(i32 - 1)).intValue();
                } else {
                    arrayList = arrayList5;
                    i5 = 0;
                }
                int intValue3 = ((Integer) arrayList.get(i32)).intValue();
                if (i32 != i31) {
                    i6 = ((Integer) arrayList.get(i32 + 1)).intValue();
                } else {
                    i6 = 0;
                }
                StaticLayout staticLayout4 = staticLayout3;
                staticLayout4.getLineBottom(i32);
                float f14 = measuredWidth - (intValue3 / 2);
                if (i32 != i31 && intValue3 < i6 && i32 != 0 && intValue3 < i5) {
                    i7 = M7;
                } else {
                    i7 = M5;
                }
                if (i32 != i31 && intValue3 <= i6) {
                    if (intValue3 < i6) {
                        float f15 = f14 - i24;
                        arrayList5 = arrayList;
                        i8 = i31;
                        staticLayout3 = staticLayout4;
                        rectF2.set(f15 - (i7 << 1), M3 - i10, f15, M3);
                        z();
                        path.arcTo(rectF2, 90.0f, -90.0f);
                    } else {
                        arrayList5 = arrayList;
                        i8 = i31;
                        staticLayout3 = staticLayout4;
                    }
                } else {
                    arrayList5 = arrayList;
                    i8 = i31;
                    staticLayout3 = staticLayout4;
                    rectF2.set(f14 - i24, M3 - (M4 << 1), M6 + f14 + M4, M3);
                    z();
                    path.arcTo(rectF2, 90.0f, 90.0f);
                }
                M3 -= ((Integer) arrayList4.get(i32)).intValue();
                if (i32 != 0 && intValue3 <= i5) {
                    if (intValue3 < i5) {
                        float f16 = f14 - i24;
                        rectF2.set(f16 - (i7 << 1), M3, f16, i9 + M3);
                        z();
                        path.arcTo(rectF2, 0.0f, -90.0f);
                    }
                } else {
                    rectF2.set(f14 - i24, M3, f14 + M6 + M4, (M4 << 1) + M3);
                    z();
                    path.arcTo(rectF2, 180.0f, 90.0f);
                }
                i32--;
                i31 = i8;
            }
            path.close();
            int measuredWidth2 = getMeasuredWidth() / 2;
            if (X() && !Y()) {
                float f17 = measuredWidth2;
                km1Var = this;
                rectF2.left = (f17 - (km1Var.N / 2.0f)) - ul.M(17.0f);
                rectF2.top = M3;
                rectF2.right = (km1Var.N / 2.0f) + f17 + ul.M(17.0f);
                rectF2.bottom = ul.M(28.0f) + M3 + km1Var.O + km1Var.Q;
                km1Var.Z0.reset();
                km1Var.Z0.addRoundRect(rectF2, ul.M(15.0f), ul.M(15.0f), Path.Direction.CW);
                km1Var.Z0.close();
            } else {
                km1Var = this;
            }
        } else {
            km1Var = km1Var2;
            paint = Q;
            paint2 = Q2;
            nvbVar = nvbVar3;
            f = 4.0f;
            f2 = 6.0f;
            f3 = 8.0f;
            f4 = 2.0f;
        }
        if (!km1Var.w0) {
            km1Var.v0 = ((ViewGroup) km1Var.getParent()).getMeasuredHeight();
        }
        if (nvbVar != null) {
            nvbVar2 = nvbVar;
            nvbVar2.c(km1Var.u0, km1Var.t0 + ul.M(f), km1Var.getMeasuredWidth(), km1Var.v0);
        } else {
            nvbVar2 = nvbVar;
            svb.q(km1Var.u0, km1Var.t0 + ul.M(f), km1Var.getMeasuredWidth(), km1Var.v0);
        }
        boolean z2 = km1Var instanceof ks1;
        if (z2 && !svb.i1(nvbVar2)) {
            f5 = 0.75f;
        } else {
            f5 = 1.0f;
        }
        if (z && (km1Var.getAlpha() != 1.0f || z2)) {
            i = paint.getAlpha();
            i2 = paint2.getAlpha();
            paint4 = paint;
            paint4.setAlpha((int) (km1Var.getAlpha() * i * f5));
            paint3 = paint2;
            paint3.setAlpha((int) (km1Var.getAlpha() * i2 * f5));
        } else {
            paint3 = paint2;
            paint4 = paint;
            if (z2) {
                i = paint4.getAlpha();
                i2 = paint3.getAlpha();
                paint4.setAlpha((int) (i * f5));
                paint3.setAlpha((int) (i2 * f5));
            } else {
                i = -1;
                i2 = -1;
            }
        }
        k97 k97Var = km1Var.P0;
        Paint paint8 = km1Var.h2;
        if (k97Var != null && k97Var.j2) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawPath(km1Var.Z0, paint4);
            if (km1Var.S() && paint3.getAlpha() > 0) {
                canvas2.drawPath(km1Var.Z0, paint3);
            }
            if (km1Var.g2 > 0.0f) {
                int alpha = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (km1Var.getAlpha() * alpha));
                }
                canvas2.drawPath(km1Var.Z0, paint8);
                paint8.setAlpha(alpha);
            }
        }
        if (km1Var.U()) {
            int width = km1Var.getWidth();
            km1Var.I0.getClass();
            float M8 = (width - ul.M(206.0f)) / f4;
            float walletActionTop = km1Var.getWalletActionTop();
            km1Var.I0.getClass();
            float M9 = ul.M(206.0f) + M8;
            if (km1Var.I0.q0 == null) {
                M2 = ul.M(140.0f);
                f6 = 140.0f;
                f7 = 20.0f;
            } else {
                f6 = 140.0f;
                f7 = 20.0f;
                M2 = ul.M(150.0f) + ((int) Math.ceil(axcVar.q0.h()));
            }
            RectF rectF3 = km1Var.N0;
            rectF3.set(M8, walletActionTop, M9, M2 + walletActionTop);
            canvas2.save();
            km1Var.I0.c(canvas2, M8, walletActionTop);
            canvas2.drawRoundRect(rectF3, ul.M(f7), ul.M(f7), paint4);
            if (km1Var.S() && paint3.getAlpha() > 0) {
                canvas2.drawRoundRect(rectF3, ul.M(f7), ul.M(f7), paint3);
            }
            f8 = 0.0f;
            if (km1Var.g2 > 0.0f) {
                int alpha2 = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (km1Var.getAlpha() * alpha2));
                }
                canvas2.drawRoundRect(rectF3, ul.M(f7), ul.M(f7), paint8);
                paint8.setAlpha(alpha2);
            }
            canvas2.restore();
        } else {
            f6 = 140.0f;
            f7 = 20.0f;
            f8 = 0.0f;
        }
        k97 k97Var2 = km1Var.P0;
        if (km1Var.T()) {
            float M10 = km1Var.H0.T.f + ul.M(f3);
            float width2 = (km1Var.getWidth() - M10) / f4;
            if (km1Var.H0.p) {
                M = f8;
            } else {
                M = ul.M(12.0f) + km1Var.S + km1Var.O;
            }
            RectF rectF4 = ul.P;
            rectF4.set(width2, M, M10 + width2, km1Var.H0.P + M + ul.M(f3));
            RectF rectF5 = km1Var.M1;
            if (rectF5 == null) {
                rectF5 = new RectF();
                km1Var.M1 = rectF5;
            }
            rectF5.set(rectF4);
            canvas2.drawRoundRect(km1Var.M1, ul.M(16.0f), ul.M(16.0f), paint4);
            if (km1Var.S()) {
                canvas2.drawRoundRect(km1Var.M1, ul.M(16.0f), ul.M(16.0f), paint3);
            }
        } else if (km1Var.O0 != null) {
            float M11 = ul.M(174.0f);
            mmb mmbVar = km1Var.O0;
            mmbVar.getClass();
            int M12 = ul.M(f6) + ((int) mmbVar.f.h());
            if (mmbVar.i) {
                i4 = ul.M(40.0f);
            } else {
                i4 = 0;
            }
            float f18 = M12 + i4;
            float width3 = (km1Var.getWidth() - M11) / f4;
            RectF rectF6 = km1Var.M1;
            if (rectF6 == null) {
                rectF6 = new RectF();
                km1Var.M1 = rectF6;
            }
            rectF6.set(width3, ul.M(f), M11 + width3, ul.M(f) + f18);
            canvas2.drawRoundRect(km1Var.M1, ul.M(16.0f), ul.M(16.0f), paint4);
            if (km1Var.S()) {
                canvas2.drawRoundRect(km1Var.M1, ul.M(16.0f), ul.M(16.0f), paint3);
            }
        } else if (km1Var.W(k97Var2)) {
            float width4 = (km1Var.getWidth() - km1Var.i1) / f4;
            float f19 = km1Var.S + km1Var.O;
            if (km1Var.Y()) {
                float M13 = f19 + ul.M(f);
                rectF = ul.P;
                rectF.set(width4, M13, km1Var.i1 + width4, km1Var.e + M13);
            } else {
                float M14 = f19 + ul.M(12.0f);
                rectF = ul.P;
                float f20 = km1Var.i1;
                rectF.set(width4, M14, width4 + f20, f20 + M14 + km1Var.K1);
            }
            if (k97Var2 != null && k97Var2.D == 18 && !km1Var.o1 && (im1Var = km1Var.s1) != null && km1Var.p1 > 0) {
                rectF.bottom = ez6.B(1.0f, km1Var.q1.c, im1Var.d.getHeight() - km1Var.p1, rectF.bottom);
            }
            RectF rectF7 = km1Var.M1;
            if (rectF7 == null) {
                rectF7 = new RectF();
                km1Var.M1 = rectF7;
            }
            rectF7.set(rectF);
            if (k97Var2 != null && (((i3 = k97Var2.D) == 33 || i3 == 35) && km1Var.Y1 != null)) {
                float[] fArr = km1Var.m2;
                Arrays.fill(fArr, ul.M(16.0f));
                float M15 = ul.M(f2);
                fArr[7] = M15;
                fArr[6] = M15;
                fArr[5] = M15;
                fArr[4] = M15;
                km1Var.l2.rewind();
                km1Var.l2.addRoundRect(km1Var.M1, fArr, Path.Direction.CW);
                canvas2.drawPath(km1Var.l2, paint4);
                if (km1Var.S()) {
                    canvas2.drawPath(km1Var.l2, paint3);
                }
            } else {
                canvas2.drawRoundRect(km1Var.M1, ul.M(f7), ul.M(f7), paint4);
                if (km1Var.S()) {
                    canvas2.drawRoundRect(km1Var.M1, ul.M(f7), ul.M(f7), paint3);
                }
            }
        }
        if (i >= 0) {
            paint4.setAlpha(i);
            paint3.setAlpha(i2);
        }
    }

    public final void I(Canvas canvas) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.f2 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            ImageReceiver imageReceiver = this.I;
            float M = (imageReceiver.M0 - ul.M(10.0f)) - ul.M(1.7f);
            int M2 = (int) (((((imageReceiver.L0 + imageReceiver.N0) + ul.M(10.0f)) + ul.M(1.9805f)) + ul.M(48.0f)) - ul.M(40.800003f));
            int i = (int) M;
            this.f2.setBounds(M2 - ul.M(39.0f), i, M2, ul.M(42.6f) + i);
            this.f2.draw(canvas);
        }
    }

    public final void K(Canvas canvas) {
        ColorFilter colorFilter;
        float f;
        int i;
        int i2;
        float f2;
        float f3;
        int i3;
        float M;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f4 = 2.0f;
        canvas2.translate(this.j0 / 2.0f, getPaddingTop());
        canvas2.save();
        canvas2.translate(this.T, this.S);
        StaticLayout staticLayout = this.M;
        qm qmVar = this.r0;
        if (staticLayout != null) {
            colorFilter = N(staticLayout.getPaint().getColor());
        } else {
            colorFilter = null;
        }
        um.drawAnimatedEmojis(canvas2, staticLayout, qmVar, 0.0f, this.p0, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
        canvas2.restore();
        float f5 = 4.0f;
        if (T()) {
            canvas2.save();
            o2b o2bVar = this.H0;
            float width = (getWidth() - o2bVar.T.f) / 2.0f;
            if (o2bVar.p) {
                M = ul.M(4.0f);
            } else {
                M = ul.M(16.0f) + this.S + this.O;
            }
            canvas2.translate(width, M);
            this.H0.c(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
        w5c w5cVar = this.n0;
        nvb nvbVar = this.g1;
        if (w5cVar != null) {
            float alpha = getAlpha();
            if (nvbVar != null) {
                nvbVar.c(this.u0, this.t0 + 0.0f, getMeasuredWidth(), this.v0);
            } else {
                svb.q(this.u0, this.t0 + 0.0f, getMeasuredWidth(), this.v0);
            }
            this.n0.c(canvas, getWidth(), this.j0, 0.0f, 1.0f, alpha, this.m0);
            canvas2 = canvas;
        }
        ArrayList arrayList = this.X1;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (nvbVar != null) {
                nvbVar.c(this.u0, this.t0 + ul.M(4.0f), getMeasuredWidth(), this.v0);
            } else {
                svb.q(this.u0, this.t0 + ul.M(4.0f), getMeasuredWidth(), this.v0);
            }
            float width2 = (getWidth() - this.i1) / 2.0f;
            float M2 = ul.M(4.0f) + ul.M(4.0f) + this.S + this.O + this.e;
            float M3 = (this.i1 - ul.M(4.0f)) / 2.0f;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                zp0 zp0Var = (zp0) arrayList.get(i4);
                float b = zp0Var.b();
                float M4 = ((ul.M(f5) + M3) * i4) + width2;
                float f6 = M4 + M3;
                RectF rectF = this.c1;
                rectF.set(M4, M2, f6, zp0Var.f + M2);
                canvas2.save();
                if (b != 1.0f) {
                    f = f5;
                    canvas2.scale(b, b, rectF.centerX(), rectF.centerY());
                } else {
                    f = f5;
                }
                float[] fArr = this.n2;
                Arrays.fill(fArr, ul.M(Math.min(6.75f, fma.T0)));
                if ((zp0Var.g & 9) == 9) {
                    float M5 = ul.M(fma.T0);
                    fArr[7] = M5;
                    fArr[6] = M5;
                }
                if ((zp0Var.g & 10) == 10) {
                    float M6 = ul.M(fma.T0);
                    fArr[5] = M6;
                    fArr[4] = M6;
                }
                this.o2.rewind();
                this.o2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas2.drawPath(this.o2, Q("paintChatActionBackground"));
                if (S()) {
                    canvas2.drawPath(this.o2, svb.h2);
                }
                canvas2.save();
                canvas2.clipPath(this.o2);
                kg0 kg0Var = zp0Var.s;
                if (kg0Var != null) {
                    int i5 = (int) M2;
                    kg0Var.setBounds((int) M4, i5, (int) f6, zp0Var.f + i5);
                    zp0Var.s.setAlpha(255);
                    zp0Var.s.draw(canvas2);
                }
                canvas2.restore();
                canvas2.save();
                if (zp0Var.t != null) {
                    i = ul.M(26.0f);
                } else {
                    i = 0;
                }
                float j = zp0Var.h.j();
                if (zp0Var.t != null) {
                    i2 = ul.M(f);
                } else {
                    i2 = 0;
                }
                float f7 = i;
                float y = iq1.y(M3 - (j + i2), f7, f4, M4);
                Drawable drawable = zp0Var.t;
                if (drawable != null) {
                    int i6 = (int) y;
                    f2 = f4;
                    drawable.setBounds(i6, (int) (((zp0Var.f - ul.M(24.0f)) / f4) + M2), ul.M(24.0f) + i6, ul.M(24.0f) + ((int) (((zp0Var.f - ul.M(24.0f)) / f2) + M2)));
                    Drawable drawable2 = zp0Var.t;
                    if (zp0Var.m) {
                        i3 = 128;
                    } else {
                        i3 = 255;
                    }
                    drawable2.setAlpha(i3);
                    zp0Var.t.draw(canvas2);
                    y += f7;
                } else {
                    f2 = f4;
                }
                zp0Var.h.p = Math.max(1, (((int) M3) - ul.M(15.0f)) - i);
                hsb hsbVar = zp0Var.h;
                float M7 = (ul.M(40.0f) / f2) + M2;
                if (zp0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                hsbVar.f(canvas2, y, M7, f3);
                canvas2.restore();
                canvas2.restore();
                i4++;
                f5 = f;
                f4 = f2;
            }
        }
    }

    public final void L(Canvas canvas, boolean z) {
        if (this.r) {
            if (!S() || z) {
                if (!S() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        M(canvas, z, null);
    }

    public final void M(Canvas canvas, boolean z, Integer num) {
        float f;
        Canvas canvas2;
        float f2 = 1.0f;
        if (z) {
            f = getAlpha();
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            nvb nvbVar = this.g1;
            if (nvbVar != null) {
                nvbVar.c(this.u0, this.t0 + ul.M(4.0f), getMeasuredWidth(), this.v0);
            } else {
                svb.q(this.u0, this.t0 + ul.M(4.0f), getMeasuredWidth(), this.v0);
            }
            k97 k97Var = this.P0;
            if (k97Var != null && k97Var.P5()) {
                xb9 xb9Var = this.E0;
                xb9Var.getClass();
                xb9Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                jm1 jm1Var = this.w2;
                if (jm1Var.b) {
                    f2 = jm1Var.c;
                }
                xb9Var.d(canvas2, f2, num);
                if (i < 0) {
                    canvas2.restore();
                }
            }
        }
    }

    public final ColorFilter N(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.v2 && (porterDuffColorFilter = this.u2) != null) {
            return porterDuffColorFilter;
        }
        this.v2 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.u2 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    @Override
    public final void O(String str) {
        TLRPC.PhotoSize photoSize;
        k97 k97Var = this.P0;
        if (k97Var != null && k97Var.D == 11) {
            int size = k97Var.p0.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    photoSize = (TLRPC.PhotoSize) k97Var.p0.get(i);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                    i++;
                } else {
                    photoSize = null;
                    break;
                }
            }
            this.I.Z(this.x0, "g", sr5.f(photoSize, k97Var.n0), "50_50_b", this.L, 0L, null, k97Var, 1);
            ss3.q(this.H).v(this);
        }
    }

    public final int P(k97 k97Var) {
        int i;
        int i2 = this.h1;
        int i3 = k97Var.D;
        if (i3 == 37) {
            i2 = ul.M(52.0f);
        } else if (i3 == 21 || Y()) {
            i2 = ul.M(78.0f);
        }
        if (!X() && (i = k97Var.D) != 34 && i != 35) {
            return i2;
        }
        return 0;
    }

    public Paint Q(String str) {
        Paint paint;
        nvb nvbVar = this.g1;
        if (nvbVar != null) {
            paint = nvbVar.e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return svb.U0(str);
    }

    public final float R(k97 k97Var) {
        qh7 s1;
        String str;
        if (k97Var != null) {
            try {
                if (k97Var.D == 22 && (str = (s1 = qh7.s1(this.H)).L2) != null && TextUtils.equals(k97Var.k.action.wallpaper.uploadingImage, str)) {
                    return s1.M2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                if4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean S() {
        if (this.V0 == null) {
            nvb nvbVar = this.g1;
            if (nvbVar != null) {
                if (nvbVar.h()) {
                    return true;
                }
                return false;
            } else if (svb.d1()) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final boolean T() {
        o2b o2bVar = this.H0;
        if (o2bVar != null && o2bVar.Q != null) {
            return true;
        }
        return false;
    }

    public final boolean U() {
        TLRPC.Message message;
        k97 k97Var = this.P0;
        if (k97Var != null && (message = k97Var.k) != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return true;
        }
        return false;
    }

    public final void V() {
        hm1 hm1Var = this.f1;
        if (hm1Var != null && hm1Var.f()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean W(k97 k97Var) {
        if (k97Var != null) {
            int i = k97Var.D;
            if (i == 30 || i == 18 || i == 25 || Y()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean X() {
        TLRPC.Message message;
        k97 k97Var = this.P0;
        if (k97Var != null && (message = k97Var.k) != null && (message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        k97 k97Var;
        int i;
        if (!T() && this.O0 == null && (i = (k97Var = this.P0).D) != 31 && i != 37 && i != 33 && i != 35 && i != 34 && i != 21 && i != 22 && !k97Var.z4()) {
            TLRPC.Message message = this.P0.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                    if (!((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).balance_too_low && !((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).rejected) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean Z() {
        k97 k97Var = this.P0;
        if (k97Var != null) {
            TLRPC.Message message = k97Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
                return ijc.D(qh7.s1(this.H).X1(Long.valueOf(this.P0.k.from_id.user_id)));
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final boolean b0() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.c2) {
            long j = tL_messageActionStarGiftOnchainOffer.offer_id;
            Long l = (Long) jz7.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !jz7.b.contains(Long.valueOf(j))) {
                int i = this.H;
                if (jz7.k(i, j) || jz7.m(i, j)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        hm1 hm1Var = this.f1;
        if (hm1Var != null) {
            hm1Var.x(this, reactionCount, z, f, f2);
        }
    }

    public final CharSequence c0(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = jz7.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = fg6.M0(2131749513, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = fg6.M0(2131749512, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = fg6.M0(2131749517, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.H).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? fg6.M0(2131749515, null) : max == 0 ? fg6.M0(2131749514, null) : ul.U2(fg6.a0(null, null, 2131749551, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
            }
        }
        if (charSequence == null) {
            return spannableStringBuilder;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        spannableStringBuilder2.append((CharSequence) "\n\n");
        spannableStringBuilder2.append(charSequence);
        return spannableStringBuilder2;
    }

    public final void d0(CharacterStyle characterStyle) {
        if (this.f1 != null && (characterStyle instanceof URLSpan)) {
            String url = ((URLSpan) characterStyle).getURL();
            if (url.startsWith("task")) {
                this.f1.l(this, this.P0.O1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.x;
                if (uRLSpan instanceof cgc) {
                    TLObject tLObject = ((cgc) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        vr4.n(this.f1.v(), -this.f1.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.x;
                if (uRLSpan2 instanceof cgc) {
                    TLObject tLObject2 = ((cgc) uRLSpan2).c;
                    if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                        this.f1.w((TLRPC.TL_chatInviteExported) tLObject2);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("game")) {
                this.f1.y(this, this.P0.O1());
            } else if (url.startsWith("http")) {
                q11.u(getContext(), url);
            } else {
                this.f1.D(Long.parseLong(url));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k97 k97Var;
        if (i == yt7.o1) {
            setSpoilersSuppressed(false);
        } else if (i != yt7.n4 && i != yt7.M3) {
            if (i == yt7.n1) {
                setSpoilersSuppressed(true);
            } else if (i != yt7.Z2 && i != yt7.I3 && i != yt7.a3) {
                if (i == yt7.A0) {
                    if (Objects.equals(objArr[0], uic.h(this.H).c0) && (k97Var = this.P0) != null) {
                        i0(k97Var, true);
                    }
                } else if (i == yt7.e4 && U()) {
                    this.r2 = null;
                    this.V = 0;
                    requestLayout();
                    invalidate();
                }
            } else {
                k97 k97Var2 = this.P0;
                if (k97Var2 != null) {
                    i0(k97Var2, true);
                }
            }
        } else {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.T1) {
            float a = this.h.a(0.02f);
            canvas.save();
            canvas.scale(a, a, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
        k97 k97Var = this.P0;
        TLRPC.MessageAction messageAction = k97Var.k.action;
        tL_premiumGiftOption.amount = messageAction.amount;
        tL_premiumGiftOption.months = messageAction.months;
        tL_premiumGiftOption.currency = messageAction.currency;
        String str = null;
        if (k97Var != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !Z()) {
            str = ((TLRPC.TL_messageActionGiftCode) this.P0.k.action).slug;
        }
        if (this.f1 != null) {
            ul.e3(new xv0(this, tL_premiumGiftOption, str));
        }
    }

    public final void f0() {
        TLRPC.Message message;
        k97 k97Var = this.P0;
        if (k97Var != null && (message = k97Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            boolean z = messageAction instanceof TLRPC.TL_messageActionGiftStars;
            jeb jebVar = this.d0;
            if (z) {
                Context context = getContext();
                TLRPC.Message message2 = this.P0.k;
                int i = message2.date;
                TLRPC.Peer peer = message2.from_id;
                TLRPC.Peer peer2 = message2.peer_id;
                TLRPC.TL_messageActionGiftStars tL_messageActionGiftStars = (TLRPC.TL_messageActionGiftStars) message2.action;
                nvb nvbVar = jebVar.J;
                TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
                starsTransaction.title = null;
                starsTransaction.description = null;
                starsTransaction.photo = null;
                TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
                starsTransaction.peer = tL_starsTransactionPeer;
                tL_starsTransactionPeer.peer = peer;
                starsTransaction.date = i;
                starsTransaction.amount = TL_stars.StarsAmount.ofStars(tL_messageActionGiftStars.stars);
                starsTransaction.id = tL_messageActionGiftStars.transaction_id;
                starsTransaction.gift = true;
                starsTransaction.sent_by = peer;
                starsTransaction.received_by = peer2;
                c7b.l1(context, false, 0L, this.H, starsTransaction, nvbVar);
            } else if (messageAction instanceof TLRPC.TL_messageActionPrizeStars) {
                Context context2 = getContext();
                TLRPC.Message message3 = this.P0.k;
                int i2 = message3.date;
                TLRPC.Peer peer3 = message3.from_id;
                TLRPC.Peer peer4 = message3.peer_id;
                TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) message3.action;
                nvb nvbVar2 = jebVar.J;
                TL_stars.StarsTransaction starsTransaction2 = new TL_stars.StarsTransaction();
                starsTransaction2.title = null;
                starsTransaction2.description = null;
                starsTransaction2.photo = null;
                TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer2 = new TL_stars.TL_starsTransactionPeer();
                starsTransaction2.peer = tL_starsTransactionPeer2;
                tL_starsTransactionPeer2.peer = tL_messageActionPrizeStars.boost_peer;
                starsTransaction2.date = i2;
                starsTransaction2.amount = TL_stars.StarsAmount.ofStars(tL_messageActionPrizeStars.stars);
                starsTransaction2.id = tL_messageActionPrizeStars.transaction_id;
                starsTransaction2.gift = true;
                starsTransaction2.flags |= 8192;
                starsTransaction2.giveaway_post_id = tL_messageActionPrizeStars.giveaway_msg_id;
                starsTransaction2.sent_by = peer3;
                starsTransaction2.received_by = peer4;
                c7b.l1(context2, false, 0L, this.H, starsTransaction2, nvbVar2);
            } else if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
                Context context3 = getContext();
                TLRPC.Message message4 = this.P0.k;
                int i3 = message4.date;
                TLRPC.Peer peer5 = message4.from_id;
                TLRPC.Peer peer6 = message4.peer_id;
                TLRPC.TL_messageActionGiftTon tL_messageActionGiftTon = (TLRPC.TL_messageActionGiftTon) message4.action;
                nvb nvbVar3 = jebVar.J;
                TL_stars.StarsTransaction starsTransaction3 = new TL_stars.StarsTransaction();
                starsTransaction3.title = null;
                starsTransaction3.description = null;
                starsTransaction3.photo = null;
                TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer3 = new TL_stars.TL_starsTransactionPeer();
                starsTransaction3.peer = tL_starsTransactionPeer3;
                tL_starsTransactionPeer3.peer = peer5;
                starsTransaction3.date = i3;
                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                starsTransaction3.amount = tL_starsTonAmount;
                tL_starsTonAmount.amount = tL_messageActionGiftTon.cryptoAmount;
                starsTransaction3.id = tL_messageActionGiftTon.transaction_id;
                starsTransaction3.gift = true;
                starsTransaction3.sent_by = peer5;
                starsTransaction3.received_by = peer6;
                c7b.l1(context3, false, 0L, this.H, starsTransaction3, nvbVar3);
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                if (!((TLRPC.TL_messageActionStarGift) messageAction).forceIn) {
                    m2b m2bVar = new m2b(getContext(), this.H, k97.B0(this.P0.k), this.g1, null);
                    m2bVar.g2(this.P0, null);
                    m2bVar.show();
                }
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                if (((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift.burned) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        gu2.u(null, 2131743477, h41.b0(S), 2131624021, 36);
                        return;
                    }
                    return;
                }
                m2b m2bVar2 = new m2b(getContext(), this.H, k97.B0(this.P0.k), this.g1, null);
                m2bVar2.g2(this.P0, null);
                m2bVar2.show();
            } else if (messageAction instanceof TLRPC.TL_messageActionSetChatTheme) {
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        m2b m2bVar3 = new m2b(getContext(), this.H, 0L, this.g1, null);
                        m2bVar3.h2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                        m2bVar3.show();
                    }
                }
            }
        }
    }

    public final boolean g0(float f, float f2, no1 no1Var) {
        if (U() && !this.P0.P3() && !this.P0.k.premiumEffectWasPlayed) {
            float y = getY() + getPaddingTop() + getWalletActionTop();
            if (y >= f && y + ul.M(140.0f) <= f2) {
                axc axcVar = this.I0;
                d99 d99Var = axcVar.l;
                if (axcVar.i0 && axcVar.j0 == null) {
                    axcVar.i0 = false;
                    axcVar.k0 = no1Var;
                    axcVar.K.e(true, 0.0f);
                    axcVar.M = false;
                    axcVar.N = 0L;
                    axcVar.b();
                    axcVar.g();
                    axcVar.t = 18.0f;
                    axcVar.u.f();
                    d99Var.P(true, 0.0f);
                    d99Var.start();
                    axcVar.H = true;
                    float f3 = axcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    axcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    axcVar.j0.setInterpolator(n63.h);
                    axcVar.j0.addUpdateListener(new xn1(axcVar, f3, (byte) 8));
                    axcVar.j0.addListener(new xwc(axcVar, (byte) 0));
                    axcVar.j0.start();
                    axcVar.a.invalidate();
                    this.P0.k.premiumEffectWasPlayed = true;
                    gk7.a0(this.H).a2(k97.B0(this.P0.k), this.P0.k);
                    return true;
                }
            }
        }
        return false;
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public int getBoundsLeft() {
        if (T()) {
            int width = ((int) (getWidth() - (this.H0.T.f + ul.M(8.0f)))) / 2;
            if (this.H0.p) {
                return width;
            }
            return Math.min(this.a1, width);
        } else if (W(this.P0)) {
            return er8.g(getWidth(), this.i1, 2, this.j0 / 2);
        } else {
            int i = this.a1;
            ImageReceiver imageReceiver = this.I;
            if (imageReceiver != null && imageReceiver.R0) {
                i = Math.min((int) imageReceiver.L0, i);
            }
            return (this.j0 / 2) + i;
        }
    }

    @Override
    public int getBoundsRight() {
        if (T()) {
            int M = ((int) ((this.H0.T.f + ul.M(8.0f)) + getWidth())) / 2;
            if (this.H0.p) {
                return M;
            }
            return Math.max(this.b1, M);
        } else if (W(this.P0)) {
            return ((getWidth() + this.i1) / 2) + (this.j0 / 2);
        } else {
            int i = this.b1;
            ImageReceiver imageReceiver = this.I;
            if (imageReceiver != null && imageReceiver.R0) {
                i = Math.max((int) imageReceiver.w(), i);
            }
            return (this.j0 / 2) + i;
        }
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    public c97 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.Q0;
    }

    public hm1 getDelegate() {
        return this.f1;
    }

    @Override
    public float getDeltaBottom() {
        return 0.0f;
    }

    public float getDeltaLeft() {
        return 0.0f;
    }

    public float getDeltaRight() {
        return 0.0f;
    }

    public float getDeltaTop() {
        return 0.0f;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public k97 getMessageObject() {
        return this.P0;
    }

    @Override
    public int getObserverTag() {
        return this.w;
    }

    public ImageReceiver getPhotoImage() {
        return this.I;
    }

    public xb9 getReactionsLayout() {
        return this.E0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public jm1 getTransitionParams() {
        return this.w2;
    }

    public float getWalletSlidingOffset() {
        return this.M0;
    }

    public final void h0(int i, boolean z, boolean z2) {
        String u;
        int i2 = this.Q0;
        if (i2 != i && i2 / 3600 != i / 3600) {
            if (z) {
                if (i == 2147483646) {
                    u = fg6.M0(2131748236, "MessageScheduledUntilOnline");
                } else {
                    u = fg6.a0("MessageScheduledOn", null, 2131748272, fg6.u(i, false));
                }
            } else {
                u = fg6.u(i, false);
            }
            this.Q0 = i;
            CharSequence charSequence = this.R0;
            if (charSequence == null || !TextUtils.equals(u, charSequence)) {
                this.R0 = u;
                this.r2 = null;
                l0(z2);
            }
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void i0(defpackage.k97 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km1.i0(k97, boolean):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        Runnable runnable = this.t2;
        if (runnable != null) {
            runnable.run();
        }
        if (this.s2 && getParent() != null) {
            View view2 = (View) getParent();
            if (view2.getParent() != null) {
                view2.invalidate();
                ((View) view2.getParent()).invalidate();
            }
        }
    }

    public final void j0(float f, int i) {
        this.w0 = true;
        this.v0 = i;
        this.t0 = f;
        this.u0 = 0.0f;
    }

    @Override
    public final boolean k() {
        return false;
    }

    public final void k0() {
        if (this.b2 != null && this.c2 && this.P0 != null) {
            boolean b0 = b0();
            boolean z = this.e2;
            if (b0 != z) {
                this.e2 = !z;
                final k97 k97Var = this.P0;
                post(new Runnable(this) {
                    public final km1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        k97 k97Var2 = k97Var;
                        km1 km1Var = this.b;
                        switch (b) {
                            case 0:
                                if (km1Var.P0 == k97Var2) {
                                    km1Var.i0(k97Var2, true);
                                    km1Var.requestLayout();
                                    return;
                                }
                                return;
                            default:
                                if (km1Var.P0 == k97Var2) {
                                    km1Var.i0(k97Var2, true);
                                    km1Var.requestLayout();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.c2 && this.P0 != null && this.s1 != null) {
            HashMap hashMap = jz7.a;
            int i = tL_messageActionStarGiftOnchainOffer.expires_at;
            int i2 = this.H;
            int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
            int i3 = this.d2;
            if (max <= 0) {
                if (i3 != 0) {
                    this.d2 = 0;
                    this.c2 = jz7.i(i2, this.b2);
                    final k97 k97Var2 = this.P0;
                    post(new Runnable(this) {
                        public final km1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            k97 k97Var22 = k97Var2;
                            km1 km1Var = this.b;
                            switch (b) {
                                case 0:
                                    if (km1Var.P0 == k97Var22) {
                                        km1Var.i0(k97Var22, true);
                                        km1Var.requestLayout();
                                        return;
                                    }
                                    return;
                                default:
                                    if (km1Var.P0 == k97Var22) {
                                        km1Var.i0(k97Var22, true);
                                        km1Var.requestLayout();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            if (max != i3) {
                this.d2 = max;
                this.s1.a(this.s1.c, this.F1, c0(jz7.d(this.b2), this.b2));
            }
            postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void l0(boolean z) {
        if (getMeasuredWidth() != 0) {
            F(getMeasuredWidth(), this.R0);
            invalidate();
        }
        if (!this.C0) {
            if (z) {
                ul.e3(new dm1(this, (byte) 5));
                return;
            } else {
                requestLayout();
                return;
            }
        }
        w();
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        hm1 hm1Var;
        super.onAttachedToWindow();
        this.i2 = true;
        this.I.I();
        setStarsPaused(false);
        if (this.r && (hm1Var = this.f1) != null && !hm1Var.f()) {
            z = true;
        } else {
            z = false;
        }
        this.r0 = um.update(0, this, z, this.r0, this.M);
        im1 im1Var = this.s1;
        if (im1Var != null) {
            im1Var.h = um.update(0, (View) im1Var.i, false, im1Var.h, im1Var.d);
        }
        int i = this.H;
        yt7.f(i).b(this, yt7.Z2);
        yt7.f(i).b(this, yt7.a3);
        yt7.f(i).b(this, yt7.I3);
        yt7.f(i).b(this, yt7.A0);
        yt7.f(i).b(this, yt7.e4);
        yt7.e().b(this, yt7.n4);
        yt7.e().b(this, yt7.M3);
        k97 k97Var = this.P0;
        if (k97Var != null && k97Var.D == 21) {
            i0(k97Var, true);
        }
        o2b o2bVar = this.H0;
        if (o2bVar != null) {
            o2bVar.a();
        }
        xb9 xb9Var = this.E0;
        ArrayList arrayList = xb9Var.s;
        xb9Var.D = true;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ub9) arrayList.get(i2)).a();
        }
        w5c w5cVar = this.n0;
        if (w5cVar != null) {
            w5cVar.a();
        }
        mmb mmbVar = this.O0;
        if (mmbVar != null) {
            mmbVar.d.N(mmbVar.b);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i2 = false;
        int i = this.H;
        ss3.q(i).v(this);
        this.I.K();
        setStarsPaused(true);
        this.C0 = false;
        um.release(this, this.r0);
        im1 im1Var = this.s1;
        if (im1Var != null) {
            um.release(im1Var.i, im1Var.h);
        }
        yt7.f(i).n(this, yt7.Z2);
        yt7.f(i).n(this, yt7.a3);
        yt7.f(i).n(this, yt7.I3);
        yt7.f(i).n(this, yt7.A0);
        yt7.f(i).n(this, yt7.e4);
        yt7.e().n(this, yt7.n4);
        yt7.e().n(this, yt7.M3);
        this.d0.g();
        this.w2.a = false;
        o2b o2bVar = this.H0;
        if (o2bVar != null) {
            o2bVar.S = false;
            o2bVar.d.K();
            o2bVar.e.b();
            g05 g05Var = o2bVar.y;
            g05Var.d.K();
            um.release((View) null, g05Var.q);
            g05Var.q = null;
        }
        this.E0.p();
        w5c w5cVar = this.n0;
        if (w5cVar != null) {
            w5cVar.b();
        }
        mmb mmbVar = this.O0;
        if (mmbVar != null) {
            mmbVar.d.N(null);
        }
    }

    @Override
    public void onDraw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        CharacterStyle[] characterStyleArr;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        k97 k97Var = this.P0;
        if (TextUtils.isEmpty(this.R0) && k97Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.r2;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.R0)) {
                charSequence = this.R0;
            } else {
                charSequence = k97Var.v;
            }
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
            for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(characterStyle);
                int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle);
                spannableStringBuilder.removeSpan(characterStyle);
                spannableStringBuilder.setSpan(new r1(this, characterStyle, (byte) 3), spanStart, spanEnd, 33);
            }
            this.r2 = spannableStringBuilder;
        }
        if (Build.VERSION.SDK_INT < 24) {
            accessibilityNodeInfo.setContentDescription(spannableStringBuilder.toString());
        } else {
            accessibilityNodeInfo.setText(spannableStringBuilder);
        }
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zwc zwcVar;
        RectF rectF = this.o0;
        this.T1.layout((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        axc axcVar = this.I0;
        if (axcVar == null) {
            zwcVar = null;
        } else {
            zwcVar = axcVar.m;
        }
        if (zwcVar != null) {
            zwcVar.layout(0, 0, ul.M(42.0f), ul.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km1.onMeasure(int, int):void");
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean p() {
        hm1 hm1Var = this.f1;
        if (hm1Var != null) {
            return hm1Var.h0(this, this.y0, this.z0);
        }
        return false;
    }

    public void setCustomText(CharSequence charSequence) {
        this.R0 = charSequence;
        if (charSequence != null) {
            l0(false);
        }
    }

    public void setDelegate(hm1 hm1Var) {
        this.f1 = hm1Var;
    }

    public void setInvalidateColors(boolean z) {
        if (this.e1 == z) {
            return;
        }
        this.e1 = z;
        invalidate();
    }

    public void setInvalidateListener(Runnable runnable) {
        this.t2 = runnable;
    }

    public void setInvalidateWithParent(View view) {
        this.s = view;
    }

    public void setInvalidatesParent(boolean z) {
        this.s2 = z;
    }

    public void setMessageObject(k97 k97Var) {
        i0(k97Var, false);
    }

    public void setOnActionClickListener(View.OnClickListener onClickListener) {
        this.j2 = onClickListener;
    }

    public void setOverrideTextMaxWidth(int i) {
        this.k2 = i;
    }

    public void setScrimReaction(Integer num) {
        this.E0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.m0 != z) {
            this.m0 = z;
            V();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        this.J0 = z;
        axc axcVar = this.I0;
        if (axcVar != null) {
            axcVar.n(z);
        }
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((axa) obj).invalidateSelf();
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.M0) + f);
        this.M0 = f;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.J && drawable != this.n && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km1.w():void");
    }

    public final boolean x(MotionEvent motionEvent) {
        int i;
        int i2;
        lr0 lr0Var;
        e eVar;
        k97 k97Var;
        TLRPC.Message message;
        int i3;
        e eVar2;
        k97 k97Var2;
        TLRPC.Message message2;
        int i4;
        TLRPC.Message message3;
        int f;
        long j;
        TLObject M0;
        String str;
        Context context;
        boolean z;
        String a0;
        int i5;
        SpannableStringBuilder U2;
        boolean z2;
        int i6;
        e eVar3;
        ArrayList arrayList = this.X1;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            float width = (getWidth() - this.i1) / 2.0f;
            float f2 = 4.0f;
            float M = ul.M(4.0f) + ul.M(4.0f) + this.S + this.O + this.e;
            float M2 = (this.i1 - ul.M(4.0f)) / 2.0f;
            int action = motionEvent.getAction();
            nvb nvbVar = this.g1;
            if (action == 0) {
                this.q2 = -1;
                int i7 = 0;
                while (i7 < arrayList.size()) {
                    zp0 zp0Var = (zp0) arrayList.get(i7);
                    float M3 = ((ul.M(f2) + M2) * i7) + width;
                    RectF rectF = ul.P;
                    rectF.set(M3, M, M3 + M2, zp0Var.f + M);
                    float f3 = x;
                    float f4 = y;
                    if (rectF.contains(f3, f4)) {
                        this.q2 = i7;
                        V();
                        if (zp0Var.s == null) {
                            kg0 Y = svb.Y(svb.w0(svb.ed, nvbVar), 6, 6);
                            zp0Var.s = Y;
                            Y.setCallback(this);
                        }
                        zp0Var.s.setHotspot(f3, f4);
                        zp0Var.s.setState(this.p2);
                        zp0Var.c(!zp0Var.m);
                        return true;
                    }
                    i7++;
                    f2 = 4.0f;
                }
                return false;
            } else if (motionEvent.getAction() == 1) {
                if (this.q2 != -1) {
                    playSoundEffect(0);
                    zp0 zp0Var2 = (zp0) arrayList.get(this.q2);
                    kg0 kg0Var = zp0Var2.s;
                    if (kg0Var != null) {
                        kg0Var.setState(StateSet.NOTHING);
                    }
                    zp0Var2.c(false);
                    if (this.f1 != null && !zp0Var2.m && (lr0Var = zp0Var2.j) != null) {
                        if (getMessageObject() != null) {
                            byte b = lr0Var.a;
                            if (b == 5) {
                                hm1 hm1Var = this.f1;
                                if (hm1Var != null) {
                                    eVar3 = hm1Var.v();
                                } else {
                                    eVar3 = null;
                                }
                                if (eVar3 != null && this.P0 != null) {
                                    xj.s0(eVar3, fg6.M0(2131749645, null), ul.U2(fg6.a0(null, null, 2131749646, ai3.s(k97.B0(this.P0.k)))), fg6.M0(2131749647, null), true, new qk1(this, eVar3, (byte) 2));
                                }
                            } else if (b == 6) {
                                k97 k97Var3 = this.P0;
                                if (k97Var3 != null && (message3 = k97Var3.k) != null) {
                                    TLRPC.MessageAction messageAction = message3.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                        TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                                        e Q = LaunchActivity.Q();
                                        Context context2 = getContext();
                                        long B0 = k97.B0(this.P0.k);
                                        int f1 = this.P0.f1();
                                        int[] iArr = m05.C1;
                                        ck n = ck.n(tL_messageActionStarGiftPurchaseOffer.price);
                                        dk dkVar = n.a;
                                        int i8 = this.H;
                                        dk dkVar2 = dk.a;
                                        if (dkVar == dkVar2) {
                                            f = qh7.s1(i8).n4.m.f();
                                        } else {
                                            f = qh7.s1(i8).n4.n.f();
                                        }
                                        ck j2 = ck.j((n.b * f) / 1000, dkVar);
                                        TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(starGift.title);
                                        sb.append(" #");
                                        String m = ez6.m(starGift.num, ',', sb);
                                        if (B0 >= 0) {
                                            j = 0;
                                            M0 = qh7.s1(i8).X1(Long.valueOf(B0));
                                        } else {
                                            j = 0;
                                            M0 = qh7.s1(i8).M0(Long.valueOf(-B0));
                                        }
                                        String d = n.d();
                                        String d2 = j2.d();
                                        if (dkVar == dk.b) {
                                            str = m;
                                            context = context2;
                                            z = true;
                                        } else {
                                            str = m;
                                            context = context2;
                                            z = false;
                                        }
                                        LinearLayout j3 = to9.j(context, 1);
                                        j3.addView(new n1b(context, starGift, M0), n0f.t(-1, -2, 48, 0, -4, 0, 0));
                                        TextView textView = new TextView(context);
                                        qwb.X(textView, svb.j5, nvbVar);
                                        textView.setTextSize(1, 16.0f);
                                        if (dkVar == dkVar2) {
                                            a0 = fg6.a0(null, null, 2131749623, d, ai3.s(B0), str, d2);
                                        } else {
                                            a0 = fg6.a0(null, null, 2131749622, d, ai3.s(B0), str, d2);
                                        }
                                        textView.setText(ul.U2(a0));
                                        j3.addView(textView, n0f.t(-1, -2, 48, 24, 4, 24, 4));
                                        FrameLayout frameLayout = new FrameLayout(context);
                                        frameLayout.setClipChildren(false);
                                        frameLayout.setClipToPadding(false);
                                        zqb zqbVar = new zqb(context, nvbVar);
                                        frameLayout.addView(zqbVar, n0f.e(-1, -1, 119));
                                        m2b.U0(zqbVar, x4b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                                        m2b.U0(zqbVar, x4b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                        m2b.U0(zqbVar, x4b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                                        j3.addView(frameLayout, n0f.t(-1, -2, 48, 23, 16, 23, 4));
                                        ck k = ck.k(starGift.value_usd_amount / Math.pow(10.0d, gj0.h().g("USD")), dkVar);
                                        if (k.c() > 0.0d && starGift.value_usd_amount > j) {
                                            if (k.b >= j2.b) {
                                                int round = (int) Math.round((1.0d - (j2.c() / k.c())) * 100.0d);
                                                U2 = ul.U2(fg6.a0(null, null, 2131749672, iq1.p(round, "%"), starGift.title));
                                                if (round > 10) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                i5 = 1;
                                            } else {
                                                i5 = 1;
                                                U2 = ul.U2(fg6.a0(null, null, 2131749675, iq1.p((int) Math.round(((j2.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                                z2 = false;
                                            }
                                            TextView textView2 = new TextView(context);
                                            textView2.setTextSize(i5, 13.0f);
                                            textView2.setGravity(17);
                                            textView2.setText(U2);
                                            if (z2) {
                                                i6 = svb.p7;
                                            } else {
                                                i6 = svb.y6;
                                            }
                                            qwb.X(textView2, i6, nvbVar);
                                            j3.addView(textView2, n0f.t(-1, -2, 49, 40, 12, 40, 9));
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
                                        alertDialog$Builder.n(j3);
                                        alertDialog$Builder.j(c7b.V0(fg6.a0(null, null, 2131749640, d2), z), new eu3(f1, i8, Q));
                                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                        alertDialog$Builder.a.show();
                                    }
                                }
                            } else {
                                int i9 = 2131745047;
                                if (b == 7) {
                                    hm1 hm1Var2 = this.f1;
                                    if (hm1Var2 != null) {
                                        eVar2 = hm1Var2.v();
                                    } else {
                                        eVar2 = null;
                                    }
                                    if (eVar2 != null && (k97Var2 = this.P0) != null && (message2 = k97Var2.k) != null) {
                                        TLRPC.MessageAction messageAction2 = message2.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i9 = 2131745058;
                                            }
                                            String M02 = fg6.M0(i9, null);
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i4 = 2131745059;
                                            } else {
                                                i4 = 2131745048;
                                            }
                                            xj.s0(eVar2, M02, fg6.M0(i4, null), fg6.M0(2131745064, null), false, new Runnable(this) {
                                                public final km1 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r3;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                                    km1 km1Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            qh7.s1(km1Var.H).s5(k97.B0(km1Var.P0.k), km1Var.P0.f1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                            return;
                                                        default:
                                                            qh7.s1(km1Var.H).s5(k97.B0(km1Var.P0.k), km1Var.P0.f1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                            return;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                } else if (b == 8) {
                                    hm1 hm1Var3 = this.f1;
                                    if (hm1Var3 != null) {
                                        eVar = hm1Var3.v();
                                    } else {
                                        eVar = null;
                                    }
                                    if (eVar != null && (k97Var = this.P0) != null && (message = k97Var.k) != null) {
                                        TLRPC.MessageAction messageAction3 = message.action;
                                        if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i9 = 2131745058;
                                            }
                                            String M03 = fg6.M0(i9, null);
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i3 = 2131745057;
                                            } else {
                                                i3 = 2131745046;
                                            }
                                            xj.s0(eVar, M03, fg6.M0(i3, null), fg6.M0(2131745064, null), false, new Runnable(this) {
                                                public final km1 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r3;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                                    km1 km1Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            qh7.s1(km1Var.H).s5(k97.B0(km1Var.P0.k), km1Var.P0.f1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                            return;
                                                        default:
                                                            qh7.s1(km1Var.H).s5(k97.B0(km1Var.P0.k), km1Var.P0.f1(), tL_messageActionNoForwardsRequest22.new_value, null);
                                                            return;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                }
                            }
                        }
                        i2 = -1;
                    } else {
                        i2 = -1;
                    }
                    this.q2 = i2;
                    V();
                    return false;
                }
                return false;
            } else if (motionEvent.getAction() == 3 && (i = this.q2) != -1) {
                zp0 zp0Var3 = (zp0) arrayList.get(i);
                kg0 kg0Var2 = zp0Var3.s;
                if (kg0Var2 != null) {
                    kg0Var2.setState(StateSet.NOTHING);
                }
                zp0Var3.c(false);
                this.q2 = -1;
                V();
                return false;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void z() {
        RectF rectF = this.c1;
        this.a1 = (int) Math.min(this.a1, rectF.left);
        this.b1 = (int) Math.max(this.b1, rectF.right);
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    @Override
    public final void h(long j, long j2) {
    }

    @Override
    public final void m(long j, long j2) {
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        if (!this.s2 || getParent() == null) {
            return;
        }
        View view2 = (View) getParent();
        if (view2.getParent() != null) {
            view2.invalidate();
            ((View) view2.getParent()).invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        if (!this.s2 || getParent() == null) {
            return;
        }
        View view2 = (View) getParent();
        if (view2.getParent() != null) {
            view2.invalidate();
            ((View) view2.getParent()).invalidate();
        }
    }

    public km1(Context context) {
        this(null, context, false);
    }
}
