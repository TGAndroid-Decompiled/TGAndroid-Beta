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
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
public class dm1 extends jg0 implements qr3, kp7, jm5 {
    public static final HashMap y2;
    public float A0;
    public TextPaint A1;
    public float B0;
    public StaticLayout B1;
    public float C0;
    public float C1;
    public boolean D0;
    public StaticLayout D1;
    public isa E;
    public boolean E0;
    public float E1;
    public boolean F;
    public final m79 F0;
    public final TextPaint F1;
    public boolean G;
    public float G0;
    public final TextPaint G1;
    public boolean H;
    public float H0;
    public final TextPaint H1;
    public final int I;
    public uxa I0;
    public TLRPC.Document I1;
    public final ImageReceiver J;
    public dsc J0;
    public TLRPC.VideoSize J1;
    public Drawable K;
    public boolean K0;
    public final RadialProgress2 K1;
    private Path L;
    public float L0;
    public int L1;
    public final rc0 M;
    public float M0;
    public boolean M1;
    public StaticLayout N;
    public float N0;
    public RectF N1;
    public int O;
    public final RectF O0;
    public final yc1 O1;
    public int P;
    public vhb P0;
    public boolean P1;
    public StaticLayout Q;
    public s67 Q0;
    public ColorMatrixColorFilter Q1;
    public int R;
    public int R0;
    public CornerPathEffect R1;
    public int S;
    public CharSequence S0;
    private Path S1;
    public int T;
    public iz4 T0;
    public qnb T1;
    public int U;
    public int U0;
    public final View U1;
    public int V;
    public int V0;
    private Path V1;
    public int W;
    public Paint W0;
    public final yxa W1;
    public TextPaint X0;
    public int X1;
    public final ArrayList Y0;
    public final ArrayList Y1;
    public final ArrayList Z0;
    public ee Z1;
    public boolean a0;
    private Path a1;
    public boolean a2;
    public boolean b0;
    public int b1;
    public int b2;
    public RadialProgressView c0;
    public int c1;
    public TLRPC.TL_messageActionStarGiftOnchainOffer c2;
    public float d0;
    public final RectF d1;
    public boolean d2;
    public final n9b e0;
    public boolean e1;
    public int e2;
    public int f;
    public boolean f0;
    public boolean f1;
    public boolean f2;
    public boolean g0;
    public am1 g1;
    public oz4 g2;
    public int h;
    public boolean h0;
    public final wqb h1;
    public float h2;
    public boolean i0;
    public int i1;
    public final Paint i2;
    public boolean j0;
    public int j1;
    public boolean j2;
    public int k0;
    public StaticLayout k1;
    public View.OnClickListener k2;
    public boolean l0;
    public Paint l1;
    public int l2;
    public int m0;
    public qnb m1;
    private final Path m2;
    public final v51 n;
    public boolean n0;
    public StaticLayout n1;
    public final float[] n2;
    public d1c o0;
    public boolean o1;
    public final float[] o2;
    public final RectF p0;
    public boolean p1;
    private final Path p2;
    public final ArrayList q0;
    public int q1;
    public final int[] q2;
    public uc6 r;
    public final Stack r0;
    public final mn r1;
    public int r2;
    public final boolean s;
    public dn s0;
    public wn3 s1;
    public SpannableStringBuilder s2;
    public TextPaint t0;
    public bm1 t1;
    public boolean t2;
    public float u0;
    public int u1;
    public Runnable u2;
    public float v0;
    public int v1;
    public PorterDuffColorFilter v2;
    public View w;
    public int w0;
    public int w1;
    public int w2;
    public final int x;
    public boolean x0;
    public qnb x1;
    public final cm1 x2;
    public URLSpan y;
    public ep5 y0;
    public StaticLayout y1;
    public float z0;
    public boolean z1;

    static {
        HashMap hashMap = new HashMap();
        y2 = hashMap;
        b10.r(1, hashMap, "1⃣", 3, "2⃣");
        b10.r(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public dm1(wqb wqbVar, Context context, boolean z) {
        super(context);
        this.n = new v51(this);
        int i = aec.t0;
        this.I = i;
        n9b n9bVar = new n9b(null, false);
        this.e0 = n9bVar;
        this.n0 = true;
        this.p0 = new RectF();
        this.q0 = new ArrayList();
        this.r0 = new Stack();
        this.F0 = new m79(this);
        this.O0 = new RectF();
        this.U0 = -1;
        this.V0 = -1;
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new Path();
        this.d1 = new RectF();
        this.e1 = true;
        this.f1 = false;
        this.o1 = false;
        this.p1 = false;
        this.r1 = new mn(this, 0L, 320L, r53.h);
        this.z1 = true;
        TextPaint textPaint = new TextPaint(1);
        this.F1 = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.G1 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.H1 = textPaint3;
        this.K1 = new RadialProgress2(this, null);
        this.O1 = new yc1(this, (byte) 6);
        this.V1 = new Path();
        this.Y1 = new ArrayList();
        this.b2 = -1;
        this.e2 = -1;
        this.i2 = new Paint(1);
        this.m2 = new Path();
        this.n2 = new float[8];
        this.o2 = new float[8];
        this.p2 = new Path();
        this.q2 = new int[]{16842910, 16842919};
        this.x2 = new cm1(this);
        n9bVar.a = false;
        this.s = z;
        this.h1 = wqbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J = imageReceiver;
        imageReceiver.q0(hm.u / 2);
        this.M = new rc0((wqb) null);
        this.x = sr3.q(i).k();
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        View view = new View(context);
        this.U1 = view;
        view.setBackground(brb.f0(brb.p1(0.1f, -16777216), 7, hm.L(16.0f)));
        view.setVisibility(8);
        addView(view);
        yxa yxaVar = new yxa(10);
        this.W1 = yxaVar;
        yxaVar.N = 100;
        yxaVar.I = false;
        yxaVar.L = true;
        yxaVar.G = false;
        yxaVar.J = true;
        yxaVar.H = true;
        yxaVar.r = (byte) 1;
        yxaVar.w = 0.98f;
        yxaVar.v = 0.98f;
        yxaVar.u = 0.98f;
        yxaVar.g = false;
        yxaVar.o = 0.0f;
        yxaVar.x = (short) 750;
        yxaVar.y = (short) 750;
        yxaVar.c();
    }

    public static SpannableStringBuilder H(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hm.F2(str, false, hm.L(6.0f), -hm.L(1.3f), 0.8f, 2131231199));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new vg3(hm.L(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            vl1.j();
            spannableStringBuilder.setSpan(vl1.g(hm.L(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static float b0(StaticLayout staticLayout) {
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
        return hm.L(11.0f) + this.T + this.P;
    }

    private void setStarsPaused(boolean z) {
        yxa yxaVar = this.W1;
        boolean z2 = yxaVar.g;
        ArrayList arrayList = yxaVar.n;
        if (z == z2) {
            return;
        }
        yxaVar.g = z;
        if (z) {
            yxaVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            xxa xxaVar = (xxa) arrayList.get(i);
            xxaVar.a = (System.currentTimeMillis() - yxaVar.Q) + xxaVar.a;
        }
        invalidate();
    }

    public final boolean C(float f, int i) {
        m79 m79Var = this.F0;
        if (!m79Var.H) {
            return false;
        }
        float y = getY() + m79Var.c;
        if (y <= f || (y + m79Var.m) - hm.L(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void D() {
        String str;
        String M0;
        String G;
        SpannableStringBuilder spannableStringBuilder;
        String a0;
        int L = this.j1 - hm.L(16.0f);
        TextPaint textPaint = this.F1;
        textPaint.setTextSize(hm.L(14.0f));
        TextPaint textPaint2 = this.G1;
        textPaint2.setTextSize(hm.L(13.0f));
        TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.Q0.k.action;
        int i = tL_messageActionGiftCode.months;
        TLRPC.Chat N0 = ye7.t1(this.I).N0(Long.valueOf(-fh3.n(tL_messageActionGiftCode.boost_peer)));
        if (N0 == null) {
            str = null;
        } else {
            str = N0.title;
        }
        boolean z = tL_messageActionGiftCode.via_giveaway;
        if (tL_messageActionGiftCode.unclaimed) {
            M0 = nd6.M0(2131753137, "BoostingUnclaimedPrize");
        } else {
            M0 = nd6.M0(2131753503, "BoostingCongratulations");
        }
        if (i == 12) {
            G = nd6.G(1, "BoldYears", new Object[0]);
        } else {
            G = nd6.G(i, "BoldMonths", new Object[0]);
        }
        if (z) {
            if (tL_messageActionGiftCode.unclaimed) {
                spannableStringBuilder = new SpannableStringBuilder(hm.S2(nd6.a0(null, null, 2131753127, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                ow6.s(null, null, 2131753136, new Object[]{G}, spannableStringBuilder);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(hm.S2(nd6.a0(null, null, 2131753268, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                ow6.s(null, null, 2131753269, new Object[]{G}, spannableStringBuilder);
            }
        } else {
            if (str == null) {
                a0 = nd6.M0(2131753271, null);
            } else {
                a0 = nd6.a0("BoostingReceivedGiftFrom", null, 2131753272, str);
            }
            spannableStringBuilder = new SpannableStringBuilder(hm.S2(a0));
            spannableStringBuilder.append((CharSequence) "\n\n");
            ow6.s(null, null, 2131753273, new Object[]{G}, spannableStringBuilder);
        }
        String M02 = nd6.M0(2131753270, "BoostingReceivedGiftOpenBtn");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        valueOf.setSpan(new bbc(hm.o()), 0, valueOf.length(), 33);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        this.k1 = new StaticLayout(valueOf, textPaint, L, alignment, 1.1f, 0.0f, false);
        this.n1 = null;
        this.m1 = null;
        bm1 bm1Var = this.t1;
        if (bm1Var != null) {
            hn.release(bm1Var.i, bm1Var.h);
        }
        bm1 bm1Var2 = new bm1(this);
        this.t1 = bm1Var2;
        bm1Var2.a(L, textPaint2, spannableStringBuilder);
        SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M02);
        valueOf2.setSpan(new bbc(hm.o()), 0, valueOf2.length(), 33);
        this.p1 = false;
        this.q1 = 0;
        this.x1 = null;
        StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) Q("paintChatActionText"), L, alignment, 1.0f, 0.0f, false);
        this.y1 = staticLayout;
        this.z1 = true;
        this.E1 = b0(staticLayout);
    }

    public final void E(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        ?? r4;
        int i3;
        int a;
        CharSequence charSequence4 = charSequence2;
        int L = i2 - hm.L(16.0f);
        s67 s67Var = this.Q0;
        if (s67Var != null && s67Var.D == 30) {
            L -= hm.L(16.0f);
        }
        int i4 = L;
        if (charSequence != null) {
            s67 s67Var2 = this.Q0;
            TextPaint textPaint = this.F1;
            if (s67Var2 != null && s67Var2.D == 30) {
                textPaint.setTextSize(hm.L(14.0f));
            } else {
                textPaint.setTextSize(hm.L(16.0f));
            }
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new bbc(hm.o()), 0, valueOf.length(), 33);
            r4 = 0;
            this.k1 = new StaticLayout(valueOf, textPaint, i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            r4 = 0;
            this.k1 = null;
        }
        this.n1 = null;
        if (spannableStringBuilder != null) {
            qnb qnbVar = new qnb(spannableStringBuilder, 10.0f, null);
            this.m1 = qnbVar;
            qnbVar.a.linkColor = -1;
        } else {
            this.m1 = null;
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        TextPaint textPaint2 = this.G1;
        if (tL_messageActionStarGiftOnchainOffer != null) {
            textPaint2.setTextSize(Q("paintChatActionText").getTextSize());
        } else {
            s67 s67Var3 = this.Q0;
            if (s67Var3 != null) {
                if (s67Var3.D == 35) {
                    textPaint2.setTextSize(hm.L(14.3f));
                } else if (Z() || (i3 = this.Q0.D) == 30 || i3 == 18 || i3 == 31 || i3 == 37 || i3 == 33) {
                    textPaint2.setTextSize(hm.L(13.0f));
                }
            }
            textPaint2.setTextSize(hm.L(15.0f));
        }
        int L2 = i4 - hm.L(12.0f);
        s67 s67Var4 = this.Q0;
        if (s67Var4 != null && s67Var4.D == 22 && s67.B0(s67Var4.k) >= 0 && (a = ei5.a(charSequence4, textPaint2)) < L2 && a > L2 / 5.0f) {
            L2 = a;
        }
        bm1 bm1Var = this.t1;
        if (charSequence4 == null) {
            if (bm1Var != null) {
                hn.release(bm1Var.i, bm1Var.h);
                this.t1 = null;
            }
            this.p1 = r4;
        } else {
            if (bm1Var == null) {
                this.t1 = new bm1(this);
            }
            try {
                charSequence4 = uw3.m(charSequence4, textPaint2.getFontMetricsInt(), r4, null, r4);
            } catch (Exception unused) {
            }
            this.t1.a(L2, textPaint2, charSequence4);
            if (z && this.t1.d.getLineCount() > 3) {
                this.p1 = !this.o1;
                this.q1 = this.t1.d.getLineBottom(2);
                this.x1 = new qnb(nd6.M0(2131750192, null), textPaint2.getTextSize() / hm.p, hm.o());
                int lineBottom = this.t1.d.getLineBottom(2);
                this.v1 = lineBottom;
                this.w1 = lineBottom - this.t1.d.getLineTop(2);
                this.u1 = (int) this.t1.d.getLineRight(2);
            } else {
                this.p1 = r4;
                this.r1.f(true, true);
                this.q1 = r4;
            }
            if (this.p1) {
                int lineEnd = this.t1.d.getLineEnd(2) - 1;
                bm1 bm1Var2 = this.t1;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(r4, lineEnd);
                }
                bm1Var2.a(L2, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new bbc(hm.o()), r4, valueOf2.length(), 33);
            boolean z3 = true;
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) Q("paintChatActionText"), i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.y1 = staticLayout;
            if (!z2 || this.p1) {
                z3 = r4;
            }
            this.z1 = z3;
            this.E1 = b0(staticLayout);
        } else {
            this.y1 = null;
            this.z1 = r4;
            this.E1 = 0.0f;
        }
        if (str != null) {
            if (this.R1 == null) {
                this.R1 = new CornerPathEffect(hm.L(5.0f));
            }
            if (this.S1 == null) {
                Path path = new Path();
                this.S1 = path;
                oz4.d(path, 1.35f, r4);
            }
            qnb qnbVar2 = new qnb(str, i, hm.o());
            this.T1 = qnbVar2;
            qnbVar2.p = hm.L(62.0f);
            return;
        }
        this.S1 = null;
        this.T1 = null;
    }

    public final void F(int r21, java.lang.CharSequence r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm1.F(int, java.lang.CharSequence):void");
    }

    public final void I(Canvas canvas, boolean z) {
        dm1 dm1Var;
        Paint paint;
        Paint paint2;
        wqb wqbVar;
        float f;
        float f2;
        float f3;
        float f4;
        wqb wqbVar2;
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
        bm1 bm1Var;
        int i4;
        float L;
        dsc dscVar;
        int L2;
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
        dm1 dm1Var2 = this;
        if (dm1Var2.s) {
            if (!dm1Var2.S() || z) {
                if (!dm1Var2.S() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        Paint Q = dm1Var2.Q("paintChatActionBackground");
        Paint Q2 = dm1Var2.Q("paintChatActionBackgroundDarken");
        dm1Var2.t0 = (TextPaint) dm1Var2.Q("paintChatActionText");
        int i19 = dm1Var2.U0;
        wqb wqbVar3 = dm1Var2.h1;
        if (i19 >= 0) {
            int v0 = brb.v0(i19, wqbVar3);
            if (dm1Var2.W0 == null) {
                Paint paint6 = new Paint(1);
                dm1Var2.W0 = paint6;
                paint6.setColor(v0);
                TextPaint textPaint = new TextPaint(1);
                dm1Var2.X0 = textPaint;
                textPaint.setTypeface(hm.o());
                dm1Var2.X0.setTextSize(hm.L(Math.max(16, rha.S0) - 2));
                dm1Var2.X0.setColor(brb.v0(dm1Var2.V0, wqbVar3));
            }
            Q = dm1Var2.W0;
            dm1Var2.t0 = dm1Var2.X0;
        }
        if (dm1Var2.e1) {
            dm1Var2.e1 = false;
            dm1Var2.b1 = dm1Var2.getWidth();
            dm1Var2.c1 = 0;
            Path path = dm1Var2.a1;
            StaticLayout staticLayout2 = dm1Var2.N;
            int measuredWidth = dm1Var2.getMeasuredWidth() / 2;
            int L3 = hm.L(4.0f);
            f2 = 6.0f;
            ArrayList arrayList3 = dm1Var2.Y0;
            arrayList3.clear();
            if (staticLayout2 == null) {
                lineCount = 0;
            } else {
                lineCount = staticLayout2.getLineCount();
            }
            f3 = 8.0f;
            int L4 = hm.L(11.0f);
            f = 4.0f;
            int L5 = hm.L(8.0f);
            int i20 = 0;
            f4 = 2.0f;
            int i21 = 0;
            while (i20 < lineCount) {
                wqb wqbVar4 = wqbVar3;
                int ceil = (int) Math.ceil(staticLayout2.getLineWidth(i20));
                if (i20 != 0 && (i18 = i21 - ceil) > 0) {
                    i16 = ceil;
                    if (i18 <= (L4 * 1.5f) + L5) {
                        i17 = i21;
                        i20 = te4.g(i17, i20, 1, arrayList3);
                        i21 = i17;
                        wqbVar3 = wqbVar4;
                    }
                } else {
                    i16 = ceil;
                }
                i17 = i16;
                i20 = te4.g(i17, i20, 1, arrayList3);
                i21 = i17;
                wqbVar3 = wqbVar4;
            }
            wqbVar = wqbVar3;
            for (int i22 = lineCount - 2; i22 >= 0; i22--) {
                int intValue = ((Integer) arrayList3.get(i22)).intValue();
                int i23 = i21 - intValue;
                if (i23 > 0) {
                    i15 = intValue;
                    if (i23 <= (L4 * 1.5f) + L5) {
                        arrayList3.set(i22, Integer.valueOf(i21));
                    }
                } else {
                    i15 = intValue;
                }
                i21 = i15;
                arrayList3.set(i22, Integer.valueOf(i21));
            }
            int L6 = hm.L(3.0f);
            int L7 = hm.L(6.0f);
            int i24 = L4 - L6;
            ArrayList arrayList4 = dm1Var2.Z0;
            arrayList4.clear();
            path.reset();
            float f10 = measuredWidth;
            path.moveTo(f10, L3);
            int i25 = i21;
            int i26 = 0;
            int i27 = 0;
            while (true) {
                rectF2 = dm1Var2.d1;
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
                    i30 = hm.L(3.0f) + i30;
                }
                if (i27 == i29 || intValue2 > i11) {
                    i30 = hm.L(3.0f) + i30;
                }
                Paint paint7 = Q;
                float f11 = (intValue2 / 2.0f) + f10;
                if (i27 != i29 && intValue2 < i11 && i27 != 0 && intValue2 < i25) {
                    i12 = L7;
                } else {
                    i12 = L5;
                }
                if (i27 != 0 && intValue2 <= i25) {
                    f9 = f11;
                    if (intValue2 < i25) {
                        float f12 = f9 + i24;
                        staticLayout = staticLayout2;
                        arrayList2 = arrayList3;
                        rectF2.set(f12, L3, (i12 << 1) + f12, i14 + L3);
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
                    rectF2.set((f9 - L6) - L4, L3, f9 + i24, (L4 << 1) + L3);
                    z();
                    path.arcTo(rectF2, -90.0f, 90.0f);
                }
                L3 += i30;
                if (i27 != i29 && intValue2 < i11) {
                    L3 -= hm.L(3.0f);
                    i30 -= hm.L(3.0f);
                }
                if (i27 != 0 && intValue2 < i25) {
                    L3 -= hm.L(3.0f);
                    i30 -= hm.L(3.0f);
                }
                arrayList4.add(Integer.valueOf(i30));
                if (i27 != i29 && intValue2 <= i11) {
                    if (intValue2 < i11) {
                        float f13 = f9 + i24;
                        rectF2.set(f13, L3 - i13, (i12 << 1) + f13, L3);
                        z();
                        path.arcTo(rectF2, 180.0f, -90.0f);
                    }
                } else {
                    rectF2.set((f9 - L6) - L4, L3 - (L4 << 1), f9 + i24, L3);
                    z();
                    path.arcTo(rectF2, 0.0f, 90.0f);
                }
                i27++;
                dm1Var2 = this;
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
                    i7 = L7;
                } else {
                    i7 = L5;
                }
                if (i32 != i31 && intValue3 <= i6) {
                    if (intValue3 < i6) {
                        float f15 = f14 - i24;
                        arrayList5 = arrayList;
                        i8 = i31;
                        staticLayout3 = staticLayout4;
                        rectF2.set(f15 - (i7 << 1), L3 - i10, f15, L3);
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
                    rectF2.set(f14 - i24, L3 - (L4 << 1), L6 + f14 + L4, L3);
                    z();
                    path.arcTo(rectF2, 90.0f, 90.0f);
                }
                L3 -= ((Integer) arrayList4.get(i32)).intValue();
                if (i32 != 0 && intValue3 <= i5) {
                    if (intValue3 < i5) {
                        float f16 = f14 - i24;
                        rectF2.set(f16 - (i7 << 1), L3, f16, i9 + L3);
                        z();
                        path.arcTo(rectF2, 0.0f, -90.0f);
                    }
                } else {
                    rectF2.set(f14 - i24, L3, f14 + L6 + L4, (L4 << 1) + L3);
                    z();
                    path.arcTo(rectF2, 180.0f, 90.0f);
                }
                i32--;
                i31 = i8;
            }
            path.close();
            int measuredWidth2 = getMeasuredWidth() / 2;
            if (Y() && !Z()) {
                float f17 = measuredWidth2;
                dm1Var = this;
                rectF2.left = (f17 - (dm1Var.O / 2.0f)) - hm.L(17.0f);
                rectF2.top = L3;
                rectF2.right = (dm1Var.O / 2.0f) + f17 + hm.L(17.0f);
                rectF2.bottom = hm.L(28.0f) + L3 + dm1Var.P + dm1Var.R;
                dm1Var.a1.reset();
                dm1Var.a1.addRoundRect(rectF2, hm.L(15.0f), hm.L(15.0f), Path.Direction.CW);
                dm1Var.a1.close();
            } else {
                dm1Var = this;
            }
        } else {
            dm1Var = dm1Var2;
            paint = Q;
            paint2 = Q2;
            wqbVar = wqbVar3;
            f = 4.0f;
            f2 = 6.0f;
            f3 = 8.0f;
            f4 = 2.0f;
        }
        if (!dm1Var.x0) {
            dm1Var.w0 = ((ViewGroup) dm1Var.getParent()).getMeasuredHeight();
        }
        if (wqbVar != null) {
            wqbVar2 = wqbVar;
            wqbVar2.b(dm1Var.v0, dm1Var.u0 + hm.L(f), dm1Var.getMeasuredWidth(), dm1Var.w0);
        } else {
            wqbVar2 = wqbVar;
            brb.q(dm1Var.v0, dm1Var.u0 + hm.L(f), dm1Var.getMeasuredWidth(), dm1Var.w0);
        }
        boolean z2 = dm1Var instanceof es1;
        if (z2 && !brb.g1(wqbVar2)) {
            f5 = 0.75f;
        } else {
            f5 = 1.0f;
        }
        if (z && (dm1Var.getAlpha() != 1.0f || z2)) {
            i = paint.getAlpha();
            i2 = paint2.getAlpha();
            paint4 = paint;
            paint4.setAlpha((int) (dm1Var.getAlpha() * i * f5));
            paint3 = paint2;
            paint3.setAlpha((int) (dm1Var.getAlpha() * i2 * f5));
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
        s67 s67Var = dm1Var.Q0;
        Paint paint8 = dm1Var.i2;
        if (s67Var != null && s67Var.j2) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawPath(dm1Var.a1, paint4);
            if (dm1Var.S() && paint3.getAlpha() > 0) {
                canvas2.drawPath(dm1Var.a1, paint3);
            }
            if (dm1Var.h2 > 0.0f) {
                int alpha = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (dm1Var.getAlpha() * alpha));
                }
                canvas2.drawPath(dm1Var.a1, paint8);
                paint8.setAlpha(alpha);
            }
        }
        if (dm1Var.U()) {
            int width = dm1Var.getWidth();
            dm1Var.J0.getClass();
            float L8 = (width - hm.L(206.0f)) / f4;
            float walletActionTop = dm1Var.getWalletActionTop();
            dm1Var.J0.getClass();
            float L9 = hm.L(206.0f) + L8;
            if (dm1Var.J0.q0 == null) {
                L2 = hm.L(140.0f);
                f6 = 140.0f;
                f7 = 20.0f;
            } else {
                f6 = 140.0f;
                f7 = 20.0f;
                L2 = hm.L(150.0f) + ((int) Math.ceil(dscVar.q0.h()));
            }
            RectF rectF3 = dm1Var.O0;
            rectF3.set(L8, walletActionTop, L9, L2 + walletActionTop);
            canvas2.save();
            dm1Var.J0.c(canvas2, L8, walletActionTop);
            canvas2.drawRoundRect(rectF3, hm.L(f7), hm.L(f7), paint4);
            if (dm1Var.S() && paint3.getAlpha() > 0) {
                canvas2.drawRoundRect(rectF3, hm.L(f7), hm.L(f7), paint3);
            }
            f8 = 0.0f;
            if (dm1Var.h2 > 0.0f) {
                int alpha2 = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (dm1Var.getAlpha() * alpha2));
                }
                canvas2.drawRoundRect(rectF3, hm.L(f7), hm.L(f7), paint8);
                paint8.setAlpha(alpha2);
            }
            canvas2.restore();
        } else {
            f6 = 140.0f;
            f7 = 20.0f;
            f8 = 0.0f;
        }
        s67 s67Var2 = dm1Var.Q0;
        if (dm1Var.T()) {
            float L10 = dm1Var.I0.T.f + hm.L(f3);
            float width2 = (dm1Var.getWidth() - L10) / f4;
            if (dm1Var.I0.p) {
                L = f8;
            } else {
                L = hm.L(12.0f) + dm1Var.T + dm1Var.P;
            }
            RectF rectF4 = hm.P;
            rectF4.set(width2, L, L10 + width2, dm1Var.I0.P + L + hm.L(f3));
            RectF rectF5 = dm1Var.N1;
            if (rectF5 == null) {
                rectF5 = new RectF();
                dm1Var.N1 = rectF5;
            }
            rectF5.set(rectF4);
            canvas2.drawRoundRect(dm1Var.N1, hm.L(16.0f), hm.L(16.0f), paint4);
            if (dm1Var.S()) {
                canvas2.drawRoundRect(dm1Var.N1, hm.L(16.0f), hm.L(16.0f), paint3);
            }
        } else if (dm1Var.P0 != null) {
            float L11 = hm.L(174.0f);
            vhb vhbVar = dm1Var.P0;
            vhbVar.getClass();
            int L12 = hm.L(f6) + ((int) vhbVar.f.h());
            if (vhbVar.i) {
                i4 = hm.L(40.0f);
            } else {
                i4 = 0;
            }
            float f18 = L12 + i4;
            float width3 = (dm1Var.getWidth() - L11) / f4;
            RectF rectF6 = dm1Var.N1;
            if (rectF6 == null) {
                rectF6 = new RectF();
                dm1Var.N1 = rectF6;
            }
            rectF6.set(width3, hm.L(f), L11 + width3, hm.L(f) + f18);
            canvas2.drawRoundRect(dm1Var.N1, hm.L(16.0f), hm.L(16.0f), paint4);
            if (dm1Var.S()) {
                canvas2.drawRoundRect(dm1Var.N1, hm.L(16.0f), hm.L(16.0f), paint3);
            }
        } else if (dm1Var.W(s67Var2)) {
            float width4 = (dm1Var.getWidth() - dm1Var.j1) / f4;
            float f19 = dm1Var.T + dm1Var.P;
            if (dm1Var.Z()) {
                float L13 = f19 + hm.L(f);
                rectF = hm.P;
                rectF.set(width4, L13, dm1Var.j1 + width4, dm1Var.f + L13);
            } else {
                float L14 = f19 + hm.L(12.0f);
                rectF = hm.P;
                float f20 = dm1Var.j1;
                rectF.set(width4, L14, width4 + f20, f20 + L14 + dm1Var.L1);
            }
            if (s67Var2 != null && s67Var2.D == 18 && !dm1Var.p1 && (bm1Var = dm1Var.t1) != null && dm1Var.q1 > 0) {
                rectF.bottom = ow6.B(1.0f, dm1Var.r1.c, bm1Var.d.getHeight() - dm1Var.q1, rectF.bottom);
            }
            RectF rectF7 = dm1Var.N1;
            if (rectF7 == null) {
                rectF7 = new RectF();
                dm1Var.N1 = rectF7;
            }
            rectF7.set(rectF);
            if (s67Var2 != null && (((i3 = s67Var2.D) == 33 || i3 == 35) && dm1Var.Z1 != null)) {
                float[] fArr = dm1Var.n2;
                Arrays.fill(fArr, hm.L(16.0f));
                float L15 = hm.L(f2);
                fArr[7] = L15;
                fArr[6] = L15;
                fArr[5] = L15;
                fArr[4] = L15;
                dm1Var.m2.rewind();
                dm1Var.m2.addRoundRect(dm1Var.N1, fArr, Path.Direction.CW);
                canvas2.drawPath(dm1Var.m2, paint4);
                if (dm1Var.S()) {
                    canvas2.drawPath(dm1Var.m2, paint3);
                }
            } else {
                canvas2.drawRoundRect(dm1Var.N1, hm.L(f7), hm.L(f7), paint4);
                if (dm1Var.S()) {
                    canvas2.drawRoundRect(dm1Var.N1, hm.L(f7), hm.L(f7), paint3);
                }
            }
        }
        if (i >= 0) {
            paint4.setAlpha(i);
            paint3.setAlpha(i2);
        }
    }

    public final void J(Canvas canvas) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.g2 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            ImageReceiver imageReceiver = this.J;
            float L = (imageReceiver.M0 - hm.L(10.0f)) - hm.L(1.7f);
            int L2 = (int) (((((imageReceiver.L0 + imageReceiver.N0) + hm.L(10.0f)) + hm.L(1.9805f)) + hm.L(48.0f)) - hm.L(40.800003f));
            int i = (int) L;
            this.g2.setBounds(L2 - hm.L(39.0f), i, L2, hm.L(42.6f) + i);
            this.g2.draw(canvas);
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
        float L;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f4 = 2.0f;
        canvas2.translate(this.k0 / 2.0f, getPaddingTop());
        canvas2.save();
        canvas2.translate(this.U, this.T);
        StaticLayout staticLayout = this.N;
        dn dnVar = this.s0;
        if (staticLayout != null) {
            colorFilter = O(staticLayout.getPaint().getColor());
        } else {
            colorFilter = null;
        }
        hn.drawAnimatedEmojis(canvas2, staticLayout, dnVar, 0.0f, this.q0, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
        canvas2.restore();
        float f5 = 4.0f;
        if (T()) {
            canvas2.save();
            uxa uxaVar = this.I0;
            float width = (getWidth() - uxaVar.T.f) / 2.0f;
            if (uxaVar.p) {
                L = hm.L(4.0f);
            } else {
                L = hm.L(16.0f) + this.T + this.P;
            }
            canvas2.translate(width, L);
            this.I0.c(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
        d1c d1cVar = this.o0;
        wqb wqbVar = this.h1;
        if (d1cVar != null) {
            float alpha = getAlpha();
            if (wqbVar != null) {
                wqbVar.b(this.v0, this.u0 + 0.0f, getMeasuredWidth(), this.w0);
            } else {
                brb.q(this.v0, this.u0 + 0.0f, getMeasuredWidth(), this.w0);
            }
            this.o0.c(canvas, getWidth(), this.k0, 0.0f, 1.0f, alpha, this.n0);
            canvas2 = canvas;
        }
        ArrayList arrayList = this.Y1;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (wqbVar != null) {
                wqbVar.b(this.v0, this.u0 + hm.L(4.0f), getMeasuredWidth(), this.w0);
            } else {
                brb.q(this.v0, this.u0 + hm.L(4.0f), getMeasuredWidth(), this.w0);
            }
            float width2 = (getWidth() - this.j1) / 2.0f;
            float L2 = hm.L(4.0f) + hm.L(4.0f) + this.T + this.P + this.f;
            float L3 = (this.j1 - hm.L(4.0f)) / 2.0f;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                wp0 wp0Var = (wp0) arrayList.get(i4);
                float b = wp0Var.b();
                float L4 = ((hm.L(f5) + L3) * i4) + width2;
                float f6 = L4 + L3;
                RectF rectF = this.d1;
                rectF.set(L4, L2, f6, wp0Var.f + L2);
                canvas2.save();
                if (b != 1.0f) {
                    f = f5;
                    canvas2.scale(b, b, rectF.centerX(), rectF.centerY());
                } else {
                    f = f5;
                }
                float[] fArr = this.o2;
                Arrays.fill(fArr, hm.L(Math.min(6.75f, rha.U0)));
                if ((wp0Var.g & 9) == 9) {
                    float L5 = hm.L(rha.U0);
                    fArr[7] = L5;
                    fArr[6] = L5;
                }
                if ((wp0Var.g & 10) == 10) {
                    float L6 = hm.L(rha.U0);
                    fArr[5] = L6;
                    fArr[4] = L6;
                }
                this.p2.rewind();
                this.p2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas2.drawPath(this.p2, Q("paintChatActionBackground"));
                if (S()) {
                    canvas2.drawPath(this.p2, brb.h2);
                }
                canvas2.save();
                canvas2.clipPath(this.p2);
                hg0 hg0Var = wp0Var.s;
                if (hg0Var != null) {
                    int i5 = (int) L2;
                    hg0Var.setBounds((int) L4, i5, (int) f6, wp0Var.f + i5);
                    wp0Var.s.setAlpha(255);
                    wp0Var.s.draw(canvas2);
                }
                canvas2.restore();
                canvas2.save();
                if (wp0Var.t != null) {
                    i = hm.L(26.0f);
                } else {
                    i = 0;
                }
                float j = wp0Var.h.j();
                if (wp0Var.t != null) {
                    i2 = hm.L(f);
                } else {
                    i2 = 0;
                }
                float f7 = i;
                float z = bq1.z(L3 - (j + i2), f7, f4, L4);
                Drawable drawable = wp0Var.t;
                if (drawable != null) {
                    int i6 = (int) z;
                    f2 = f4;
                    drawable.setBounds(i6, (int) (((wp0Var.f - hm.L(24.0f)) / f4) + L2), hm.L(24.0f) + i6, hm.L(24.0f) + ((int) (((wp0Var.f - hm.L(24.0f)) / f2) + L2)));
                    Drawable drawable2 = wp0Var.t;
                    if (wp0Var.m) {
                        i3 = 128;
                    } else {
                        i3 = 255;
                    }
                    drawable2.setAlpha(i3);
                    wp0Var.t.draw(canvas2);
                    z += f7;
                } else {
                    f2 = f4;
                }
                wp0Var.h.p = Math.max(1, (((int) L3) - hm.L(15.0f)) - i);
                qnb qnbVar = wp0Var.h;
                float L7 = (hm.L(40.0f) / f2) + L2;
                if (wp0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                qnbVar.f(canvas2, z, L7, f3);
                canvas2.restore();
                canvas2.restore();
                i4++;
                f5 = f;
                f4 = f2;
            }
        }
    }

    public final void L(Canvas canvas, boolean z) {
        if (this.s) {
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
            wqb wqbVar = this.h1;
            if (wqbVar != null) {
                wqbVar.b(this.v0, this.u0 + hm.L(4.0f), getMeasuredWidth(), this.w0);
            } else {
                brb.q(this.v0, this.u0 + hm.L(4.0f), getMeasuredWidth(), this.w0);
            }
            s67 s67Var = this.Q0;
            if (s67Var != null && s67Var.N5()) {
                m79 m79Var = this.F0;
                m79Var.getClass();
                m79Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                cm1 cm1Var = this.x2;
                if (cm1Var.b) {
                    f2 = cm1Var.c;
                }
                m79Var.d(canvas2, f2, num);
                if (i < 0) {
                    canvas2.restore();
                }
            }
        }
    }

    @Override
    public final void N(String str) {
        TLRPC.PhotoSize photoSize;
        s67 s67Var = this.Q0;
        if (s67Var != null && s67Var.D == 11) {
            int size = s67Var.p0.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    photoSize = (TLRPC.PhotoSize) s67Var.p0.get(i);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                    i++;
                } else {
                    photoSize = null;
                    break;
                }
            }
            this.J.Z(this.y0, "g", ep5.f(photoSize, s67Var.n0), "50_50_b", this.M, 0L, null, s67Var, 1);
            sr3.q(this.I).v(this);
        }
    }

    public final ColorFilter O(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.w2 && (porterDuffColorFilter = this.v2) != null) {
            return porterDuffColorFilter;
        }
        this.w2 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.v2 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public final int P(s67 s67Var) {
        int i;
        int i2 = this.i1;
        int i3 = s67Var.D;
        if (i3 == 37) {
            i2 = hm.L(52.0f);
        } else if (i3 == 21 || Z()) {
            i2 = hm.L(78.0f);
        }
        if (!Y() && (i = s67Var.D) != 34 && i != 35) {
            return i2;
        }
        return 0;
    }

    public Paint Q(String str) {
        Paint paint;
        wqb wqbVar = this.h1;
        if (wqbVar != null) {
            paint = wqbVar.d(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return brb.T0(str);
    }

    public final float R(s67 s67Var) {
        ye7 t1;
        String str;
        if (s67Var != null) {
            try {
                if (s67Var.D == 22 && (str = (t1 = ye7.t1(this.I)).J2) != null && TextUtils.equals(s67Var.k.action.wallpaper.uploadingImage, str)) {
                    return t1.K2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                fd4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean S() {
        if (this.W0 == null) {
            wqb wqbVar = this.h1;
            if (wqbVar != null) {
                if (wqbVar.g()) {
                    return true;
                }
                return false;
            } else if (brb.b1()) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final boolean T() {
        uxa uxaVar = this.I0;
        if (uxaVar != null && uxaVar.Q != null) {
            return true;
        }
        return false;
    }

    public final boolean U() {
        TLRPC.Message message;
        s67 s67Var = this.Q0;
        if (s67Var != null && (message = s67Var.k) != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return true;
        }
        return false;
    }

    public final void V() {
        am1 am1Var = this.g1;
        if (am1Var != null && am1Var.h()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean W(s67 s67Var) {
        if (s67Var != null) {
            int i = s67Var.D;
            if (i == 30 || i == 18 || i == 25 || Z()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Y() {
        TLRPC.Message message;
        s67 s67Var = this.Q0;
        if (s67Var != null && (message = s67Var.k) != null && (message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) {
            return true;
        }
        return false;
    }

    public final boolean Z() {
        s67 s67Var;
        int i;
        if (!T() && this.P0 == null && (i = (s67Var = this.Q0).D) != 31 && i != 37 && i != 33 && i != 35 && i != 34 && i != 21 && i != 22 && !s67Var.y4()) {
            TLRPC.Message message = this.Q0.k;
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

    @Override
    public final boolean a() {
        return false;
    }

    public final boolean a0() {
        s67 s67Var = this.Q0;
        if (s67Var != null) {
            TLRPC.Message message = s67Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
                return nec.D(ye7.t1(this.I).Y1(Long.valueOf(this.Q0.k.from_id.user_id)));
            }
            return false;
        }
        return false;
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        am1 am1Var = this.g1;
        if (am1Var != null) {
            am1Var.y(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.d2) {
            long j = tL_messageActionStarGiftOnchainOffer.offer_id;
            Long l = (Long) av7.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !av7.b.contains(Long.valueOf(j))) {
                int i = this.I;
                if (av7.k(i, j) || av7.m(i, j)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final CharSequence d0(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = av7.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = nd6.M0(2131749488, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = nd6.M0(2131749487, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = nd6.M0(2131749492, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.I).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? nd6.M0(2131749490, null) : max == 0 ? nd6.M0(2131749489, null) : hm.S2(nd6.a0(null, null, 2131749526, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s67 s67Var;
        if (i == op7.m1) {
            setSpoilersSuppressed(false);
        } else if (i != op7.l4 && i != op7.K3) {
            if (i == op7.l1) {
                setSpoilersSuppressed(true);
            } else if (i != op7.X2 && i != op7.G3 && i != op7.Y2) {
                if (i == op7.y0) {
                    if (Objects.equals(objArr[0], aec.h(this.I).c0) && (s67Var = this.Q0) != null) {
                        j0(s67Var, true);
                    }
                } else if (i == op7.d4 && U()) {
                    this.s2 = null;
                    this.W = 0;
                    requestLayout();
                    invalidate();
                }
            } else {
                s67 s67Var2 = this.Q0;
                if (s67Var2 != null) {
                    j0(s67Var2, true);
                }
            }
        } else {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.U1) {
            float a = this.n.a(0.02f);
            canvas.save();
            canvas.scale(a, a, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0(CharacterStyle characterStyle) {
        if (this.g1 != null && (characterStyle instanceof URLSpan)) {
            String url = ((URLSpan) characterStyle).getURL();
            if (url.startsWith("task")) {
                this.g1.n(this, this.Q0.N1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.y;
                if (uRLSpan instanceof ibc) {
                    TLObject tLObject = ((ibc) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        up4.n(this.g1.w(), -this.g1.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.y;
                if (uRLSpan2 instanceof ibc) {
                    TLObject tLObject2 = ((ibc) uRLSpan2).c;
                    if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                        this.g1.x((TLRPC.TL_chatInviteExported) tLObject2);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("game")) {
                this.g1.C(this, this.Q0.N1());
            } else if (url.startsWith("http")) {
                m11.u(getContext(), url);
            } else {
                this.g1.I(Long.parseLong(url));
            }
        }
    }

    public final void f0() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
        s67 s67Var = this.Q0;
        TLRPC.MessageAction messageAction = s67Var.k.action;
        tL_premiumGiftOption.amount = messageAction.amount;
        tL_premiumGiftOption.months = messageAction.months;
        tL_premiumGiftOption.currency = messageAction.currency;
        String str = null;
        if (s67Var != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !a0()) {
            str = ((TLRPC.TL_messageActionGiftCode) this.Q0.k.action).slug;
        }
        if (this.g1 != null) {
            hm.c3(new tv0(this, tL_premiumGiftOption, str));
        }
    }

    public final void g0() {
        TLRPC.Message message;
        s67 s67Var = this.Q0;
        if (s67Var != null && (message = s67Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            boolean z = messageAction instanceof TLRPC.TL_messageActionGiftStars;
            n9b n9bVar = this.e0;
            if (z) {
                Context context = getContext();
                TLRPC.Message message2 = this.Q0.k;
                int i = message2.date;
                TLRPC.Peer peer = message2.from_id;
                TLRPC.Peer peer2 = message2.peer_id;
                TLRPC.TL_messageActionGiftStars tL_messageActionGiftStars = (TLRPC.TL_messageActionGiftStars) message2.action;
                wqb wqbVar = n9bVar.J;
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
                h2b.l1(context, false, 0L, this.I, starsTransaction, wqbVar);
            } else if (messageAction instanceof TLRPC.TL_messageActionPrizeStars) {
                Context context2 = getContext();
                TLRPC.Message message3 = this.Q0.k;
                int i2 = message3.date;
                TLRPC.Peer peer3 = message3.from_id;
                TLRPC.Peer peer4 = message3.peer_id;
                TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) message3.action;
                wqb wqbVar2 = n9bVar.J;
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
                h2b.l1(context2, false, 0L, this.I, starsTransaction2, wqbVar2);
            } else if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
                Context context3 = getContext();
                TLRPC.Message message4 = this.Q0.k;
                int i3 = message4.date;
                TLRPC.Peer peer5 = message4.from_id;
                TLRPC.Peer peer6 = message4.peer_id;
                TLRPC.TL_messageActionGiftTon tL_messageActionGiftTon = (TLRPC.TL_messageActionGiftTon) message4.action;
                wqb wqbVar3 = n9bVar.J;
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
                h2b.l1(context3, false, 0L, this.I, starsTransaction3, wqbVar3);
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                if (!((TLRPC.TL_messageActionStarGift) messageAction).forceIn) {
                    sxa sxaVar = new sxa(getContext(), this.I, s67.B0(this.Q0.k), this.h1, null);
                    sxaVar.m2(this.Q0, null);
                    sxaVar.show();
                }
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                if (((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift.burned) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        ht2.v(null, 2131743503, d41.b0(S), 2131624021, 36);
                        return;
                    }
                    return;
                }
                sxa sxaVar2 = new sxa(getContext(), this.I, s67.B0(this.Q0.k), this.h1, null);
                sxaVar2.m2(this.Q0, null);
                sxaVar2.show();
            } else if (messageAction instanceof TLRPC.TL_messageActionSetChatTheme) {
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        sxa sxaVar3 = new sxa(getContext(), this.I, 0L, this.h1, null);
                        sxaVar3.n2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                        sxaVar3.show();
                    }
                }
            }
        }
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public int getBoundsLeft() {
        if (T()) {
            int width = ((int) (getWidth() - (this.I0.T.f + hm.L(8.0f)))) / 2;
            if (this.I0.p) {
                return width;
            }
            return Math.min(this.b1, width);
        } else if (W(this.Q0)) {
            return um8.g(getWidth(), this.j1, 2, this.k0 / 2);
        } else {
            int i = this.b1;
            ImageReceiver imageReceiver = this.J;
            if (imageReceiver != null && imageReceiver.R0) {
                i = Math.min((int) imageReceiver.L0, i);
            }
            return (this.k0 / 2) + i;
        }
    }

    @Override
    public int getBoundsRight() {
        if (T()) {
            int L = ((int) ((this.I0.T.f + hm.L(8.0f)) + getWidth())) / 2;
            if (this.I0.p) {
                return L;
            }
            return Math.max(this.c1, L);
        } else if (W(this.Q0)) {
            return ((getWidth() + this.j1) / 2) + (this.k0 / 2);
        } else {
            int i = this.c1;
            ImageReceiver imageReceiver = this.J;
            if (imageReceiver != null && imageReceiver.R0) {
                i = Math.max((int) imageReceiver.w(), i);
            }
            return (this.k0 / 2) + i;
        }
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    public k67 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.R0;
    }

    public am1 getDelegate() {
        return this.g1;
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
    public s67 getMessageObject() {
        return this.Q0;
    }

    @Override
    public int getObserverTag() {
        return this.x;
    }

    public ImageReceiver getPhotoImage() {
        return this.J;
    }

    public m79 getReactionsLayout() {
        return this.F0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public cm1 getTransitionParams() {
        return this.x2;
    }

    public float getWalletSlidingOffset() {
        return this.N0;
    }

    public final boolean h0(float f, float f2, go1 go1Var) {
        if (U() && !this.Q0.O3() && !this.Q0.k.premiumEffectWasPlayed) {
            float y = getY() + getPaddingTop() + getWalletActionTop();
            if (y >= f && y + hm.L(140.0f) <= f2) {
                dsc dscVar = this.J0;
                q49 q49Var = dscVar.l;
                if (dscVar.i0 && dscVar.j0 == null) {
                    dscVar.i0 = false;
                    dscVar.k0 = go1Var;
                    dscVar.K.e(true, 0.0f);
                    dscVar.M = false;
                    dscVar.N = 0L;
                    dscVar.b();
                    dscVar.g();
                    dscVar.t = 18.0f;
                    dscVar.u.f();
                    q49Var.O(true, 0.0f);
                    q49Var.start();
                    dscVar.H = true;
                    float f3 = dscVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dscVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    dscVar.j0.setInterpolator(r53.h);
                    dscVar.j0.addUpdateListener(new qn1(dscVar, f3, (byte) 8));
                    dscVar.j0.addListener(new ocb(dscVar, (byte) 26));
                    dscVar.j0.start();
                    dscVar.a.invalidate();
                    this.Q0.k.premiumEffectWasPlayed = true;
                    nh7.a0(this.I).Z1(s67.B0(this.Q0.k), this.Q0.k);
                    return true;
                }
            }
        }
        return false;
    }

    public final void i0(int i, boolean z, boolean z2) {
        String u;
        int i2 = this.R0;
        if (i2 != i && i2 / 3600 != i / 3600) {
            if (z) {
                if (i == 2147483646) {
                    u = nd6.M0(2131748214, "MessageScheduledUntilOnline");
                } else {
                    u = nd6.a0("MessageScheduledOn", null, 2131748250, nd6.u(i, false));
                }
            } else {
                u = nd6.u(i, false);
            }
            this.R0 = i;
            CharSequence charSequence = this.S0;
            if (charSequence == null || !TextUtils.equals(u, charSequence)) {
                this.S0 = u;
                this.s2 = null;
                m0(z2);
            }
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        View view = this.w;
        if (view != null) {
            view.invalidate();
        }
        Runnable runnable = this.u2;
        if (runnable != null) {
            runnable.run();
        }
        if (this.t2 && getParent() != null) {
            View view2 = (View) getParent();
            if (view2.getParent() != null) {
                view2.invalidate();
                ((View) view2.getParent()).invalidate();
            }
        }
    }

    @Override
    public final boolean j() {
        return false;
    }

    public final void j0(defpackage.s67 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm1.j0(s67, boolean):void");
    }

    public final void k0(float f, int i) {
        this.x0 = true;
        this.w0 = i;
        this.u0 = f;
        this.v0 = 0.0f;
    }

    public final void l0() {
        if (this.c2 != null && this.d2 && this.Q0 != null) {
            boolean c0 = c0();
            boolean z = this.f2;
            if (c0 != z) {
                this.f2 = !z;
                final s67 s67Var = this.Q0;
                post(new Runnable(this) {
                    public final dm1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        s67 s67Var2 = s67Var;
                        dm1 dm1Var = this.b;
                        switch (b) {
                            case 0:
                                if (dm1Var.Q0 == s67Var2) {
                                    dm1Var.j0(s67Var2, true);
                                    dm1Var.requestLayout();
                                    return;
                                }
                                return;
                            default:
                                if (dm1Var.Q0 == s67Var2) {
                                    dm1Var.j0(s67Var2, true);
                                    dm1Var.requestLayout();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.d2 && this.Q0 != null && this.t1 != null) {
            HashMap hashMap = av7.a;
            int i = tL_messageActionStarGiftOnchainOffer.expires_at;
            int i2 = this.I;
            int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
            int i3 = this.e2;
            if (max <= 0) {
                if (i3 != 0) {
                    this.e2 = 0;
                    this.d2 = av7.i(i2, this.c2);
                    final s67 s67Var2 = this.Q0;
                    post(new Runnable(this) {
                        public final dm1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            s67 s67Var22 = s67Var2;
                            dm1 dm1Var = this.b;
                            switch (b) {
                                case 0:
                                    if (dm1Var.Q0 == s67Var22) {
                                        dm1Var.j0(s67Var22, true);
                                        dm1Var.requestLayout();
                                        return;
                                    }
                                    return;
                                default:
                                    if (dm1Var.Q0 == s67Var22) {
                                        dm1Var.j0(s67Var22, true);
                                        dm1Var.requestLayout();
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
                this.e2 = max;
                this.t1.a(this.t1.c, this.G1, d0(av7.d(this.c2), this.c2));
            }
            postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
        }
    }

    @Override
    public final boolean m() {
        return false;
    }

    public final void m0(boolean z) {
        if (getMeasuredWidth() != 0) {
            F(getMeasuredWidth(), this.S0);
            invalidate();
        }
        if (!this.D0) {
            if (z) {
                hm.c3(new wl1(this, (byte) 5));
                return;
            } else {
                requestLayout();
                return;
            }
        }
        x();
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        am1 am1Var;
        super.onAttachedToWindow();
        this.j2 = true;
        this.J.I();
        setStarsPaused(false);
        if (this.s && (am1Var = this.g1) != null && !am1Var.h()) {
            z = true;
        } else {
            z = false;
        }
        this.s0 = hn.update(0, this, z, this.s0, this.N);
        bm1 bm1Var = this.t1;
        if (bm1Var != null) {
            bm1Var.h = hn.update(0, (View) bm1Var.i, false, bm1Var.h, bm1Var.d);
        }
        int i = this.I;
        op7.f(i).b(this, op7.X2);
        op7.f(i).b(this, op7.Y2);
        op7.f(i).b(this, op7.G3);
        op7.f(i).b(this, op7.y0);
        op7.f(i).b(this, op7.d4);
        op7.e().b(this, op7.l4);
        op7.e().b(this, op7.K3);
        s67 s67Var = this.Q0;
        if (s67Var != null && s67Var.D == 21) {
            j0(s67Var, true);
        }
        uxa uxaVar = this.I0;
        if (uxaVar != null) {
            uxaVar.a();
        }
        m79 m79Var = this.F0;
        ArrayList arrayList = m79Var.s;
        m79Var.D = true;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((j79) arrayList.get(i2)).a();
        }
        d1c d1cVar = this.o0;
        if (d1cVar != null) {
            d1cVar.a();
        }
        vhb vhbVar = this.P0;
        if (vhbVar != null) {
            vhbVar.d.M(vhbVar.b);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j2 = false;
        int i = this.I;
        sr3.q(i).v(this);
        this.J.K();
        setStarsPaused(true);
        this.D0 = false;
        hn.release(this, this.s0);
        bm1 bm1Var = this.t1;
        if (bm1Var != null) {
            hn.release(bm1Var.i, bm1Var.h);
        }
        op7.f(i).n(this, op7.X2);
        op7.f(i).n(this, op7.Y2);
        op7.f(i).n(this, op7.G3);
        op7.f(i).n(this, op7.y0);
        op7.f(i).n(this, op7.d4);
        op7.e().n(this, op7.l4);
        op7.e().n(this, op7.K3);
        this.e0.g();
        this.x2.a = false;
        uxa uxaVar = this.I0;
        if (uxaVar != null) {
            uxaVar.S = false;
            uxaVar.d.K();
            uxaVar.e.b();
            by4 by4Var = uxaVar.y;
            by4Var.d.K();
            hn.release((View) null, by4Var.q);
            by4Var.q = null;
        }
        this.F0.p();
        d1c d1cVar = this.o0;
        if (d1cVar != null) {
            d1cVar.b();
        }
        vhb vhbVar = this.P0;
        if (vhbVar != null) {
            vhbVar.d.M(null);
        }
    }

    @Override
    public void onDraw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        CharacterStyle[] characterStyleArr;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        s67 s67Var = this.Q0;
        if (TextUtils.isEmpty(this.S0) && s67Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.s2;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.S0)) {
                charSequence = this.S0;
            } else {
                charSequence = s67Var.v;
            }
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
            for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(characterStyle);
                int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle);
                spannableStringBuilder.removeSpan(characterStyle);
                spannableStringBuilder.setSpan(new r1(this, characterStyle, (byte) 3), spanStart, spanEnd, 33);
            }
            this.s2 = spannableStringBuilder;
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
        csc cscVar;
        RectF rectF = this.p0;
        this.U1.layout((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        dsc dscVar = this.J0;
        if (dscVar == null) {
            cscVar = null;
        } else {
            cscVar = dscVar.m;
        }
        if (cscVar != null) {
            cscVar.layout(0, 0, hm.L(42.0f), hm.L(42.0f));
        }
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm1.onMeasure(int, int):void");
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean q() {
        am1 am1Var = this.g1;
        if (am1Var != null) {
            return am1Var.i0(this, this.z0, this.A0);
        }
        return false;
    }

    public void setCustomText(CharSequence charSequence) {
        this.S0 = charSequence;
        if (charSequence != null) {
            m0(false);
        }
    }

    public void setDelegate(am1 am1Var) {
        this.g1 = am1Var;
    }

    public void setInvalidateColors(boolean z) {
        if (this.f1 == z) {
            return;
        }
        this.f1 = z;
        invalidate();
    }

    public void setInvalidateListener(Runnable runnable) {
        this.u2 = runnable;
    }

    public void setInvalidateWithParent(View view) {
        this.w = view;
    }

    public void setInvalidatesParent(boolean z) {
        this.t2 = z;
    }

    public void setMessageObject(s67 s67Var) {
        j0(s67Var, false);
    }

    public void setOnActionClickListener(View.OnClickListener onClickListener) {
        this.k2 = onClickListener;
    }

    public void setOverrideTextMaxWidth(int i) {
        this.l2 = i;
    }

    public void setScrimReaction(Integer num) {
        this.F0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.n0 != z) {
            this.n0 = z;
            V();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        this.K0 = z;
        dsc dscVar = this.J0;
        if (dscVar != null) {
            dscVar.n(z);
        }
        ArrayList arrayList = this.q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((isa) obj).invalidateSelf();
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.N0) + f);
        this.N0 = f;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.K && drawable != this.r && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void x() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm1.x():void");
    }

    public final boolean y(android.view.MotionEvent r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm1.y(android.view.MotionEvent):boolean");
    }

    public final void z() {
        RectF rectF = this.d1;
        this.b1 = (int) Math.min(this.b1, rectF.left);
        this.c1 = (int) Math.max(this.c1, rectF.right);
    }

    @Override
    public final void A(boolean z) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    @Override
    public final void h(long j, long j2) {
    }

    @Override
    public final void l(long j, long j2) {
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        View view = this.w;
        if (view != null) {
            view.invalidate();
        }
        if (!this.t2 || getParent() == null) {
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
        View view = this.w;
        if (view != null) {
            view.invalidate();
        }
        if (!this.t2 || getParent() == null) {
            return;
        }
        View view2 = (View) getParent();
        if (view2.getParent() != null) {
            view2.invalidate();
            ((View) view2.getParent()).invalidate();
        }
    }

    public dm1(Context context) {
        this(null, context, false);
    }
}
