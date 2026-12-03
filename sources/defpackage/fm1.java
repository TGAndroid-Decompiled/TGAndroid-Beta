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
public class fm1 extends hg0 implements ls3, as7, lo5 {
    public static final HashMap y2;
    public float A0;
    public TextPaint A1;
    public float B0;
    public StaticLayout B1;
    public float C0;
    public float C1;
    public boolean D0;
    public StaticLayout D1;
    public fva E;
    public boolean E0;
    public float E1;
    public boolean F;
    public final ha9 F0;
    public final TextPaint F1;
    public boolean G;
    public float G0;
    public final TextPaint G1;
    public boolean H;
    public float H0;
    public final TextPaint H1;
    public final int I;
    public s0b I0;
    public TLRPC.Document I1;
    public final ImageReceiver J;
    public dvc J0;
    public TLRPC.VideoSize J1;
    public Drawable K;
    public boolean K0;
    public final RadialProgress2 K1;
    private Path L;
    public float L0;
    public int L1;
    public final pc0 M;
    public float M0;
    public boolean M1;
    public StaticLayout N;
    public float N0;
    public RectF N1;
    public int O;
    public final RectF O0;
    public final se1 O1;
    public int P;
    public rkb P0;
    public boolean P1;
    public StaticLayout Q;
    public u87 Q0;
    public ColorMatrixColorFilter Q1;
    public int R;
    public int R0;
    public CornerPathEffect R1;
    public int S;
    public CharSequence S0;
    private Path S1;
    public int T;
    public z05 T0;
    public nqb T1;
    public int U;
    public int U0;
    public final View U1;
    public int V;
    public int V0;
    private Path V1;
    public int W;
    public Paint W0;
    public final w0b W1;
    public TextPaint X0;
    public int X1;
    public final ArrayList Y0;
    public final ArrayList Y1;
    public final ArrayList Z0;
    public md Z1;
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
    public final lcb e0;
    public boolean e1;
    public int e2;
    public int f;
    public boolean f0;
    public boolean f1;
    public boolean f2;
    public boolean g0;
    public cm1 g1;
    public f15 g2;
    public int h;
    public boolean h0;
    public final stb h1;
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
    public nqb m1;
    private final Path m2;
    public final u51 n;
    public boolean n0;
    public StaticLayout n1;
    public final float[] n2;
    public b4c o0;
    public boolean o1;
    public final float[] o2;
    public final RectF p0;
    public boolean p1;
    private final Path p2;
    public final ArrayList q0;
    public int q1;
    public final int[] q2;
    public we6 r;
    public final Stack r0;
    public final um r1;
    public int r2;
    public final boolean s;
    public lm s0;
    public oo3 s1;
    public SpannableStringBuilder s2;
    public TextPaint t0;
    public dm1 t1;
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
    public nqb x1;
    public final em1 x2;
    public URLSpan y;
    public er5 y0;
    public StaticLayout y1;
    public float z0;
    public boolean z1;

    static {
        HashMap hashMap = new HashMap();
        y2 = hashMap;
        a10.r(1, hashMap, "1⃣", 3, "2⃣");
        a10.r(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public fm1(stb stbVar, Context context, boolean z) {
        super(context);
        this.n = new u51(this);
        int i = ygc.t0;
        this.I = i;
        lcb lcbVar = new lcb(null, false);
        this.e0 = lcbVar;
        this.n0 = true;
        this.p0 = new RectF();
        this.q0 = new ArrayList();
        this.r0 = new Stack();
        this.F0 = new ha9(this);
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
        this.r1 = new um(this, 0L, 320L, k63.h);
        this.z1 = true;
        TextPaint textPaint = new TextPaint(1);
        this.F1 = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.G1 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.H1 = textPaint3;
        this.K1 = new RadialProgress2(this, null);
        this.O1 = new se1(this, (byte) 4);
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
        this.x2 = new em1(this);
        lcbVar.a = false;
        this.s = z;
        this.h1 = stbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J = imageReceiver;
        imageReceiver.q0(pl.u / 2);
        this.M = new pc0((stb) null);
        this.x = ns3.q(i).k();
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        View view = new View(context);
        this.U1 = view;
        view.setBackground(wtb.f0(wtb.p1(0.1f, -16777216), 7, pl.M(16.0f)));
        view.setVisibility(8);
        addView(view);
        w0b w0bVar = new w0b(10);
        this.W1 = w0bVar;
        w0bVar.N = 100;
        w0bVar.I = false;
        w0bVar.L = true;
        w0bVar.G = false;
        w0bVar.J = true;
        w0bVar.H = true;
        w0bVar.r = (byte) 1;
        w0bVar.w = 0.98f;
        w0bVar.v = 0.98f;
        w0bVar.u = 0.98f;
        w0bVar.g = false;
        w0bVar.o = 0.0f;
        w0bVar.x = (short) 750;
        w0bVar.y = (short) 750;
        w0bVar.c();
    }

    public static SpannableStringBuilder I(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pl.H2(str, false, pl.M(6.0f), -pl.M(1.3f), 0.8f, 2131231201));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new lh3(pl.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            xl1.j();
            spannableStringBuilder.setSpan(xl1.g(pl.M(12.0f)), 0, spannableStringBuilder.length(), 33);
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
        return pl.M(11.0f) + this.T + this.P;
    }

    private void setStarsPaused(boolean z) {
        w0b w0bVar = this.W1;
        boolean z2 = w0bVar.g;
        ArrayList arrayList = w0bVar.n;
        if (z == z2) {
            return;
        }
        w0bVar.g = z;
        if (z) {
            w0bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            v0b v0bVar = (v0b) arrayList.get(i);
            v0bVar.a = (System.currentTimeMillis() - w0bVar.Q) + v0bVar.a;
        }
        invalidate();
    }

    public final void A() {
        String str;
        String M0;
        String G;
        SpannableStringBuilder spannableStringBuilder;
        String a0;
        int M = this.j1 - pl.M(16.0f);
        TextPaint textPaint = this.F1;
        textPaint.setTextSize(pl.M(14.0f));
        TextPaint textPaint2 = this.G1;
        textPaint2.setTextSize(pl.M(13.0f));
        TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.Q0.k.action;
        int i = tL_messageActionGiftCode.months;
        TLRPC.Chat M02 = ah7.s1(this.I).M0(Long.valueOf(-vh3.n(tL_messageActionGiftCode.boost_peer)));
        if (M02 == null) {
            str = null;
        } else {
            str = M02.title;
        }
        boolean z = tL_messageActionGiftCode.via_giveaway;
        if (tL_messageActionGiftCode.unclaimed) {
            M0 = qf6.M0(2131753161, "BoostingUnclaimedPrize");
        } else {
            M0 = qf6.M0(2131753527, "BoostingCongratulations");
        }
        if (i == 12) {
            G = qf6.G(1, "BoldYears", new Object[0]);
        } else {
            G = qf6.G(i, "BoldMonths", new Object[0]);
        }
        if (z) {
            if (tL_messageActionGiftCode.unclaimed) {
                spannableStringBuilder = new SpannableStringBuilder(pl.U2(qf6.a0(null, null, 2131753151, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                x07.s(null, null, 2131753160, new Object[]{G}, spannableStringBuilder);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(pl.U2(qf6.a0(null, null, 2131753292, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                x07.s(null, null, 2131753293, new Object[]{G}, spannableStringBuilder);
            }
        } else {
            if (str == null) {
                a0 = qf6.M0(2131753295, null);
            } else {
                a0 = qf6.a0("BoostingReceivedGiftFrom", null, 2131753296, str);
            }
            spannableStringBuilder = new SpannableStringBuilder(pl.U2(a0));
            spannableStringBuilder.append((CharSequence) "\n\n");
            x07.s(null, null, 2131753297, new Object[]{G}, spannableStringBuilder);
        }
        String M03 = qf6.M0(2131753294, "BoostingReceivedGiftOpenBtn");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        valueOf.setSpan(new zdc(pl.o()), 0, valueOf.length(), 33);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        this.k1 = new StaticLayout(valueOf, textPaint, M, alignment, 1.1f, 0.0f, false);
        this.n1 = null;
        this.m1 = null;
        dm1 dm1Var = this.t1;
        if (dm1Var != null) {
            pm.release(dm1Var.i, dm1Var.h);
        }
        dm1 dm1Var2 = new dm1(this);
        this.t1 = dm1Var2;
        dm1Var2.a(M, textPaint2, spannableStringBuilder);
        SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
        valueOf2.setSpan(new zdc(pl.o()), 0, valueOf2.length(), 33);
        this.p1 = false;
        this.q1 = 0;
        this.x1 = null;
        StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) R("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
        this.y1 = staticLayout;
        this.z1 = true;
        this.E1 = b0(staticLayout);
    }

    public final void C(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        ?? r4;
        int i3;
        int a;
        CharSequence charSequence4 = charSequence2;
        int M = i2 - pl.M(16.0f);
        u87 u87Var = this.Q0;
        if (u87Var != null && u87Var.D == 30) {
            M -= pl.M(16.0f);
        }
        int i4 = M;
        if (charSequence != null) {
            u87 u87Var2 = this.Q0;
            TextPaint textPaint = this.F1;
            if (u87Var2 != null && u87Var2.D == 30) {
                textPaint.setTextSize(pl.M(14.0f));
            } else {
                textPaint.setTextSize(pl.M(16.0f));
            }
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new zdc(pl.o()), 0, valueOf.length(), 33);
            r4 = 0;
            this.k1 = new StaticLayout(valueOf, textPaint, i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            r4 = 0;
            this.k1 = null;
        }
        this.n1 = null;
        if (spannableStringBuilder != null) {
            nqb nqbVar = new nqb(spannableStringBuilder, 10.0f, null);
            this.m1 = nqbVar;
            nqbVar.a.linkColor = -1;
        } else {
            this.m1 = null;
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        TextPaint textPaint2 = this.G1;
        if (tL_messageActionStarGiftOnchainOffer != null) {
            textPaint2.setTextSize(R("paintChatActionText").getTextSize());
        } else {
            u87 u87Var3 = this.Q0;
            if (u87Var3 != null) {
                if (u87Var3.D == 35) {
                    textPaint2.setTextSize(pl.M(14.3f));
                } else if (Z() || (i3 = this.Q0.D) == 30 || i3 == 18 || i3 == 31 || i3 == 37 || i3 == 33) {
                    textPaint2.setTextSize(pl.M(13.0f));
                }
            }
            textPaint2.setTextSize(pl.M(15.0f));
        }
        int M2 = i4 - pl.M(12.0f);
        u87 u87Var4 = this.Q0;
        if (u87Var4 != null && u87Var4.D == 22 && u87.B0(u87Var4.k) >= 0 && (a = gk5.a(charSequence4, textPaint2)) < M2 && a > M2 / 5.0f) {
            M2 = a;
        }
        dm1 dm1Var = this.t1;
        if (charSequence4 == null) {
            if (dm1Var != null) {
                pm.release(dm1Var.i, dm1Var.h);
                this.t1 = null;
            }
            this.p1 = r4;
        } else {
            if (dm1Var == null) {
                this.t1 = new dm1(this);
            }
            try {
                charSequence4 = tx3.m(charSequence4, textPaint2.getFontMetricsInt(), r4, null, r4);
            } catch (Exception unused) {
            }
            this.t1.a(M2, textPaint2, charSequence4);
            if (z && this.t1.d.getLineCount() > 3) {
                this.p1 = !this.o1;
                this.q1 = this.t1.d.getLineBottom(2);
                this.x1 = new nqb(qf6.M0(2131750216, null), textPaint2.getTextSize() / pl.p, pl.o());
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
                dm1 dm1Var2 = this.t1;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(r4, lineEnd);
                }
                dm1Var2.a(M2, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new zdc(pl.o()), r4, valueOf2.length(), 33);
            boolean z3 = true;
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) R("paintChatActionText"), i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
                this.R1 = new CornerPathEffect(pl.M(5.0f));
            }
            if (this.S1 == null) {
                Path path = new Path();
                this.S1 = path;
                f15.d(path, 1.35f, r4);
            }
            nqb nqbVar2 = new nqb(str, i, pl.o());
            this.T1 = nqbVar2;
            nqbVar2.p = pl.M(62.0f);
            return;
        }
        this.S1 = null;
        this.T1 = null;
    }

    public final void F(int r21, java.lang.CharSequence r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm1.F(int, java.lang.CharSequence):void");
    }

    public final void J(Canvas canvas, boolean z) {
        fm1 fm1Var;
        Paint paint;
        Paint paint2;
        stb stbVar;
        float f;
        float f2;
        float f3;
        float f4;
        stb stbVar2;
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
        dm1 dm1Var;
        int i4;
        float M;
        dvc dvcVar;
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
        fm1 fm1Var2 = this;
        if (fm1Var2.s) {
            if (!fm1Var2.T() || z) {
                if (!fm1Var2.T() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        Paint R = fm1Var2.R("paintChatActionBackground");
        Paint R2 = fm1Var2.R("paintChatActionBackgroundDarken");
        fm1Var2.t0 = (TextPaint) fm1Var2.R("paintChatActionText");
        int i19 = fm1Var2.U0;
        stb stbVar3 = fm1Var2.h1;
        if (i19 >= 0) {
            int v0 = wtb.v0(i19, stbVar3);
            if (fm1Var2.W0 == null) {
                Paint paint6 = new Paint(1);
                fm1Var2.W0 = paint6;
                paint6.setColor(v0);
                TextPaint textPaint = new TextPaint(1);
                fm1Var2.X0 = textPaint;
                textPaint.setTypeface(pl.o());
                fm1Var2.X0.setTextSize(pl.M(Math.max(16, mka.R0) - 2));
                fm1Var2.X0.setColor(wtb.v0(fm1Var2.V0, stbVar3));
            }
            R = fm1Var2.W0;
            fm1Var2.t0 = fm1Var2.X0;
        }
        if (fm1Var2.e1) {
            fm1Var2.e1 = false;
            fm1Var2.b1 = fm1Var2.getWidth();
            fm1Var2.c1 = 0;
            Path path = fm1Var2.a1;
            StaticLayout staticLayout2 = fm1Var2.N;
            int measuredWidth = fm1Var2.getMeasuredWidth() / 2;
            int M3 = pl.M(4.0f);
            f2 = 6.0f;
            ArrayList arrayList3 = fm1Var2.Y0;
            arrayList3.clear();
            if (staticLayout2 == null) {
                lineCount = 0;
            } else {
                lineCount = staticLayout2.getLineCount();
            }
            f3 = 8.0f;
            int M4 = pl.M(11.0f);
            f = 4.0f;
            int M5 = pl.M(8.0f);
            int i20 = 0;
            f4 = 2.0f;
            int i21 = 0;
            while (i20 < lineCount) {
                stb stbVar4 = stbVar3;
                int ceil = (int) Math.ceil(staticLayout2.getLineWidth(i20));
                if (i20 != 0 && (i18 = i21 - ceil) > 0) {
                    i16 = ceil;
                    if (i18 <= (M4 * 1.5f) + M5) {
                        i17 = i21;
                        i20 = en4.g(i17, i20, 1, arrayList3);
                        i21 = i17;
                        stbVar3 = stbVar4;
                    }
                } else {
                    i16 = ceil;
                }
                i17 = i16;
                i20 = en4.g(i17, i20, 1, arrayList3);
                i21 = i17;
                stbVar3 = stbVar4;
            }
            stbVar = stbVar3;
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
            int M6 = pl.M(3.0f);
            int M7 = pl.M(6.0f);
            int i24 = M4 - M6;
            ArrayList arrayList4 = fm1Var2.Z0;
            arrayList4.clear();
            path.reset();
            float f10 = measuredWidth;
            path.moveTo(f10, M3);
            int i25 = i21;
            int i26 = 0;
            int i27 = 0;
            while (true) {
                rectF2 = fm1Var2.d1;
                if (i27 >= lineCount) {
                    break;
                }
                int intValue2 = ((Integer) arrayList3.get(i27)).intValue();
                int lineBottom = staticLayout2.getLineBottom(i27);
                int i28 = lineCount;
                int i29 = i28 - 1;
                if (i27 < i29) {
                    paint5 = R2;
                    i11 = ((Integer) arrayList3.get(i27 + 1)).intValue();
                } else {
                    paint5 = R2;
                    i11 = 0;
                }
                int i30 = lineBottom - i26;
                if (i27 == 0 || intValue2 > i25) {
                    i30 = pl.M(3.0f) + i30;
                }
                if (i27 == i29 || intValue2 > i11) {
                    i30 = pl.M(3.0f) + i30;
                }
                Paint paint7 = R;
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
                        y();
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
                    y();
                    path.arcTo(rectF2, -90.0f, 90.0f);
                }
                M3 += i30;
                if (i27 != i29 && intValue2 < i11) {
                    M3 -= pl.M(3.0f);
                    i30 -= pl.M(3.0f);
                }
                if (i27 != 0 && intValue2 < i25) {
                    M3 -= pl.M(3.0f);
                    i30 -= pl.M(3.0f);
                }
                arrayList4.add(Integer.valueOf(i30));
                if (i27 != i29 && intValue2 <= i11) {
                    if (intValue2 < i11) {
                        float f13 = f9 + i24;
                        rectF2.set(f13, M3 - i13, (i12 << 1) + f13, M3);
                        y();
                        path.arcTo(rectF2, 180.0f, -90.0f);
                    }
                } else {
                    rectF2.set((f9 - M6) - M4, M3 - (M4 << 1), f9 + i24, M3);
                    y();
                    path.arcTo(rectF2, 0.0f, 90.0f);
                }
                i27++;
                fm1Var2 = this;
                i25 = intValue2;
                i26 = lineBottom;
                lineCount = i28;
                R2 = paint5;
                R = paint7;
                staticLayout2 = staticLayout;
                arrayList3 = arrayList2;
            }
            paint = R;
            paint2 = R2;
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
                        y();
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
                    y();
                    path.arcTo(rectF2, 90.0f, 90.0f);
                }
                M3 -= ((Integer) arrayList4.get(i32)).intValue();
                if (i32 != 0 && intValue3 <= i5) {
                    if (intValue3 < i5) {
                        float f16 = f14 - i24;
                        rectF2.set(f16 - (i7 << 1), M3, f16, i9 + M3);
                        y();
                        path.arcTo(rectF2, 0.0f, -90.0f);
                    }
                } else {
                    rectF2.set(f14 - i24, M3, f14 + M6 + M4, (M4 << 1) + M3);
                    y();
                    path.arcTo(rectF2, 180.0f, 90.0f);
                }
                i32--;
                i31 = i8;
            }
            path.close();
            int measuredWidth2 = getMeasuredWidth() / 2;
            if (Y() && !Z()) {
                float f17 = measuredWidth2;
                fm1Var = this;
                rectF2.left = (f17 - (fm1Var.O / 2.0f)) - pl.M(17.0f);
                rectF2.top = M3;
                rectF2.right = (fm1Var.O / 2.0f) + f17 + pl.M(17.0f);
                rectF2.bottom = pl.M(28.0f) + M3 + fm1Var.P + fm1Var.R;
                fm1Var.a1.reset();
                fm1Var.a1.addRoundRect(rectF2, pl.M(15.0f), pl.M(15.0f), Path.Direction.CW);
                fm1Var.a1.close();
            } else {
                fm1Var = this;
            }
        } else {
            fm1Var = fm1Var2;
            paint = R;
            paint2 = R2;
            stbVar = stbVar3;
            f = 4.0f;
            f2 = 6.0f;
            f3 = 8.0f;
            f4 = 2.0f;
        }
        if (!fm1Var.x0) {
            fm1Var.w0 = ((ViewGroup) fm1Var.getParent()).getMeasuredHeight();
        }
        if (stbVar != null) {
            stbVar2 = stbVar;
            stbVar2.c(fm1Var.v0, fm1Var.u0 + pl.M(f), fm1Var.getMeasuredWidth(), fm1Var.w0);
        } else {
            stbVar2 = stbVar;
            wtb.q(fm1Var.v0, fm1Var.u0 + pl.M(f), fm1Var.getMeasuredWidth(), fm1Var.w0);
        }
        boolean z2 = fm1Var instanceof fs1;
        if (z2 && !wtb.g1(stbVar2)) {
            f5 = 0.75f;
        } else {
            f5 = 1.0f;
        }
        if (z && (fm1Var.getAlpha() != 1.0f || z2)) {
            i = paint.getAlpha();
            i2 = paint2.getAlpha();
            paint4 = paint;
            paint4.setAlpha((int) (fm1Var.getAlpha() * i * f5));
            paint3 = paint2;
            paint3.setAlpha((int) (fm1Var.getAlpha() * i2 * f5));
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
        u87 u87Var = fm1Var.Q0;
        Paint paint8 = fm1Var.i2;
        if (u87Var != null && u87Var.j2) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawPath(fm1Var.a1, paint4);
            if (fm1Var.T() && paint3.getAlpha() > 0) {
                canvas2.drawPath(fm1Var.a1, paint3);
            }
            if (fm1Var.h2 > 0.0f) {
                int alpha = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (fm1Var.getAlpha() * alpha));
                }
                canvas2.drawPath(fm1Var.a1, paint8);
                paint8.setAlpha(alpha);
            }
        }
        if (fm1Var.V()) {
            int width = fm1Var.getWidth();
            fm1Var.J0.getClass();
            float M8 = (width - pl.M(206.0f)) / f4;
            float walletActionTop = fm1Var.getWalletActionTop();
            fm1Var.J0.getClass();
            float M9 = pl.M(206.0f) + M8;
            if (fm1Var.J0.q0 == null) {
                M2 = pl.M(140.0f);
                f6 = 140.0f;
                f7 = 20.0f;
            } else {
                f6 = 140.0f;
                f7 = 20.0f;
                M2 = pl.M(150.0f) + ((int) Math.ceil(dvcVar.q0.h()));
            }
            RectF rectF3 = fm1Var.O0;
            rectF3.set(M8, walletActionTop, M9, M2 + walletActionTop);
            canvas2.save();
            fm1Var.J0.c(canvas2, M8, walletActionTop);
            canvas2.drawRoundRect(rectF3, pl.M(f7), pl.M(f7), paint4);
            if (fm1Var.T() && paint3.getAlpha() > 0) {
                canvas2.drawRoundRect(rectF3, pl.M(f7), pl.M(f7), paint3);
            }
            f8 = 0.0f;
            if (fm1Var.h2 > 0.0f) {
                int alpha2 = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (fm1Var.getAlpha() * alpha2));
                }
                canvas2.drawRoundRect(rectF3, pl.M(f7), pl.M(f7), paint8);
                paint8.setAlpha(alpha2);
            }
            canvas2.restore();
        } else {
            f6 = 140.0f;
            f7 = 20.0f;
            f8 = 0.0f;
        }
        u87 u87Var2 = fm1Var.Q0;
        if (fm1Var.U()) {
            float M10 = fm1Var.I0.T.f + pl.M(f3);
            float width2 = (fm1Var.getWidth() - M10) / f4;
            if (fm1Var.I0.p) {
                M = f8;
            } else {
                M = pl.M(12.0f) + fm1Var.T + fm1Var.P;
            }
            RectF rectF4 = pl.P;
            rectF4.set(width2, M, M10 + width2, fm1Var.I0.P + M + pl.M(f3));
            RectF rectF5 = fm1Var.N1;
            if (rectF5 == null) {
                rectF5 = new RectF();
                fm1Var.N1 = rectF5;
            }
            rectF5.set(rectF4);
            canvas2.drawRoundRect(fm1Var.N1, pl.M(16.0f), pl.M(16.0f), paint4);
            if (fm1Var.T()) {
                canvas2.drawRoundRect(fm1Var.N1, pl.M(16.0f), pl.M(16.0f), paint3);
            }
        } else if (fm1Var.P0 != null) {
            float M11 = pl.M(174.0f);
            rkb rkbVar = fm1Var.P0;
            rkbVar.getClass();
            int M12 = pl.M(f6) + ((int) rkbVar.f.h());
            if (rkbVar.i) {
                i4 = pl.M(40.0f);
            } else {
                i4 = 0;
            }
            float f18 = M12 + i4;
            float width3 = (fm1Var.getWidth() - M11) / f4;
            RectF rectF6 = fm1Var.N1;
            if (rectF6 == null) {
                rectF6 = new RectF();
                fm1Var.N1 = rectF6;
            }
            rectF6.set(width3, pl.M(f), M11 + width3, pl.M(f) + f18);
            canvas2.drawRoundRect(fm1Var.N1, pl.M(16.0f), pl.M(16.0f), paint4);
            if (fm1Var.T()) {
                canvas2.drawRoundRect(fm1Var.N1, pl.M(16.0f), pl.M(16.0f), paint3);
            }
        } else if (fm1Var.X(u87Var2)) {
            float width4 = (fm1Var.getWidth() - fm1Var.j1) / f4;
            float f19 = fm1Var.T + fm1Var.P;
            if (fm1Var.Z()) {
                float M13 = f19 + pl.M(f);
                rectF = pl.P;
                rectF.set(width4, M13, fm1Var.j1 + width4, fm1Var.f + M13);
            } else {
                float M14 = f19 + pl.M(12.0f);
                rectF = pl.P;
                float f20 = fm1Var.j1;
                rectF.set(width4, M14, width4 + f20, f20 + M14 + fm1Var.L1);
            }
            if (u87Var2 != null && u87Var2.D == 18 && !fm1Var.p1 && (dm1Var = fm1Var.t1) != null && fm1Var.q1 > 0) {
                rectF.bottom = x07.z(1.0f, fm1Var.r1.c, dm1Var.d.getHeight() - fm1Var.q1, rectF.bottom);
            }
            RectF rectF7 = fm1Var.N1;
            if (rectF7 == null) {
                rectF7 = new RectF();
                fm1Var.N1 = rectF7;
            }
            rectF7.set(rectF);
            if (u87Var2 != null && (((i3 = u87Var2.D) == 33 || i3 == 35) && fm1Var.Z1 != null)) {
                float[] fArr = fm1Var.n2;
                Arrays.fill(fArr, pl.M(16.0f));
                float M15 = pl.M(f2);
                fArr[7] = M15;
                fArr[6] = M15;
                fArr[5] = M15;
                fArr[4] = M15;
                fm1Var.m2.rewind();
                fm1Var.m2.addRoundRect(fm1Var.N1, fArr, Path.Direction.CW);
                canvas2.drawPath(fm1Var.m2, paint4);
                if (fm1Var.T()) {
                    canvas2.drawPath(fm1Var.m2, paint3);
                }
            } else {
                canvas2.drawRoundRect(fm1Var.N1, pl.M(f7), pl.M(f7), paint4);
                if (fm1Var.T()) {
                    canvas2.drawRoundRect(fm1Var.N1, pl.M(f7), pl.M(f7), paint3);
                }
            }
        }
        if (i >= 0) {
            paint4.setAlpha(i);
            paint3.setAlpha(i2);
        }
    }

    public final void K(Canvas canvas) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.g2 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            ImageReceiver imageReceiver = this.J;
            float M = (imageReceiver.M0 - pl.M(10.0f)) - pl.M(1.7f);
            int M2 = (int) (((((imageReceiver.L0 + imageReceiver.N0) + pl.M(10.0f)) + pl.M(1.9805f)) + pl.M(48.0f)) - pl.M(40.800003f));
            int i = (int) M;
            this.g2.setBounds(M2 - pl.M(39.0f), i, M2, pl.M(42.6f) + i);
            this.g2.draw(canvas);
        }
    }

    public final void L(Canvas canvas) {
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
        canvas2.translate(this.k0 / 2.0f, getPaddingTop());
        canvas2.save();
        canvas2.translate(this.U, this.T);
        StaticLayout staticLayout = this.N;
        lm lmVar = this.s0;
        if (staticLayout != null) {
            colorFilter = P(staticLayout.getPaint().getColor());
        } else {
            colorFilter = null;
        }
        pm.drawAnimatedEmojis(canvas2, staticLayout, lmVar, 0.0f, this.q0, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
        canvas2.restore();
        float f5 = 4.0f;
        if (U()) {
            canvas2.save();
            s0b s0bVar = this.I0;
            float width = (getWidth() - s0bVar.T.f) / 2.0f;
            if (s0bVar.p) {
                M = pl.M(4.0f);
            } else {
                M = pl.M(16.0f) + this.T + this.P;
            }
            canvas2.translate(width, M);
            this.I0.c(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
        b4c b4cVar = this.o0;
        stb stbVar = this.h1;
        if (b4cVar != null) {
            float alpha = getAlpha();
            if (stbVar != null) {
                stbVar.c(this.v0, this.u0 + 0.0f, getMeasuredWidth(), this.w0);
            } else {
                wtb.q(this.v0, this.u0 + 0.0f, getMeasuredWidth(), this.w0);
            }
            this.o0.c(canvas, getWidth(), this.k0, 0.0f, 1.0f, alpha, this.n0);
            canvas2 = canvas;
        }
        ArrayList arrayList = this.Y1;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (stbVar != null) {
                stbVar.c(this.v0, this.u0 + pl.M(4.0f), getMeasuredWidth(), this.w0);
            } else {
                wtb.q(this.v0, this.u0 + pl.M(4.0f), getMeasuredWidth(), this.w0);
            }
            float width2 = (getWidth() - this.j1) / 2.0f;
            float M2 = pl.M(4.0f) + pl.M(4.0f) + this.T + this.P + this.f;
            float M3 = (this.j1 - pl.M(4.0f)) / 2.0f;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                up0 up0Var = (up0) arrayList.get(i4);
                float b = up0Var.b();
                float M4 = ((pl.M(f5) + M3) * i4) + width2;
                float f6 = M4 + M3;
                RectF rectF = this.d1;
                rectF.set(M4, M2, f6, up0Var.f + M2);
                canvas2.save();
                if (b != 1.0f) {
                    f = f5;
                    canvas2.scale(b, b, rectF.centerX(), rectF.centerY());
                } else {
                    f = f5;
                }
                float[] fArr = this.o2;
                Arrays.fill(fArr, pl.M(Math.min(6.75f, mka.T0)));
                if ((up0Var.g & 9) == 9) {
                    float M5 = pl.M(mka.T0);
                    fArr[7] = M5;
                    fArr[6] = M5;
                }
                if ((up0Var.g & 10) == 10) {
                    float M6 = pl.M(mka.T0);
                    fArr[5] = M6;
                    fArr[4] = M6;
                }
                this.p2.rewind();
                this.p2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas2.drawPath(this.p2, R("paintChatActionBackground"));
                if (T()) {
                    canvas2.drawPath(this.p2, wtb.h2);
                }
                canvas2.save();
                canvas2.clipPath(this.p2);
                fg0 fg0Var = up0Var.s;
                if (fg0Var != null) {
                    int i5 = (int) M2;
                    fg0Var.setBounds((int) M4, i5, (int) f6, up0Var.f + i5);
                    up0Var.s.setAlpha(255);
                    up0Var.s.draw(canvas2);
                }
                canvas2.restore();
                canvas2.save();
                if (up0Var.t != null) {
                    i = pl.M(26.0f);
                } else {
                    i = 0;
                }
                float j = up0Var.h.j();
                if (up0Var.t != null) {
                    i2 = pl.M(f);
                } else {
                    i2 = 0;
                }
                float f7 = i;
                float z = dq1.z(M3 - (j + i2), f7, f4, M4);
                Drawable drawable = up0Var.t;
                if (drawable != null) {
                    int i6 = (int) z;
                    f2 = f4;
                    drawable.setBounds(i6, (int) (((up0Var.f - pl.M(24.0f)) / f4) + M2), pl.M(24.0f) + i6, pl.M(24.0f) + ((int) (((up0Var.f - pl.M(24.0f)) / f2) + M2)));
                    Drawable drawable2 = up0Var.t;
                    if (up0Var.m) {
                        i3 = 128;
                    } else {
                        i3 = 255;
                    }
                    drawable2.setAlpha(i3);
                    up0Var.t.draw(canvas2);
                    z += f7;
                } else {
                    f2 = f4;
                }
                up0Var.h.p = Math.max(1, (((int) M3) - pl.M(15.0f)) - i);
                nqb nqbVar = up0Var.h;
                float M7 = (pl.M(40.0f) / f2) + M2;
                if (up0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                nqbVar.f(canvas2, z, M7, f3);
                canvas2.restore();
                canvas2.restore();
                i4++;
                f5 = f;
                f4 = f2;
            }
        }
    }

    public final void M(Canvas canvas, boolean z) {
        if (this.s) {
            if (!T() || z) {
                if (!T() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        N(canvas, z, null);
    }

    public final void N(Canvas canvas, boolean z, Integer num) {
        float f;
        Canvas canvas2;
        float f2 = 1.0f;
        if (z) {
            f = getAlpha();
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            stb stbVar = this.h1;
            if (stbVar != null) {
                stbVar.c(this.v0, this.u0 + pl.M(4.0f), getMeasuredWidth(), this.w0);
            } else {
                wtb.q(this.v0, this.u0 + pl.M(4.0f), getMeasuredWidth(), this.w0);
            }
            u87 u87Var = this.Q0;
            if (u87Var != null && u87Var.P5()) {
                ha9 ha9Var = this.F0;
                ha9Var.getClass();
                ha9Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                em1 em1Var = this.x2;
                if (em1Var.b) {
                    f2 = em1Var.c;
                }
                ha9Var.d(canvas2, f2, num);
                if (i < 0) {
                    canvas2.restore();
                }
            }
        }
    }

    @Override
    public final void O(String str) {
        TLRPC.PhotoSize photoSize;
        u87 u87Var = this.Q0;
        if (u87Var != null && u87Var.D == 11) {
            int size = u87Var.p0.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    photoSize = (TLRPC.PhotoSize) u87Var.p0.get(i);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                    i++;
                } else {
                    photoSize = null;
                    break;
                }
            }
            this.J.Z(this.y0, "g", er5.f(photoSize, u87Var.n0), "50_50_b", this.M, 0L, null, u87Var, 1);
            ns3.q(this.I).v(this);
        }
    }

    public final ColorFilter P(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.w2 && (porterDuffColorFilter = this.v2) != null) {
            return porterDuffColorFilter;
        }
        this.w2 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.v2 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public final int Q(u87 u87Var) {
        int i;
        int i2 = this.i1;
        int i3 = u87Var.D;
        if (i3 == 37) {
            i2 = pl.M(52.0f);
        } else if (i3 == 21 || Z()) {
            i2 = pl.M(78.0f);
        }
        if (!Y() && (i = u87Var.D) != 34 && i != 35) {
            return i2;
        }
        return 0;
    }

    public Paint R(String str) {
        Paint paint;
        stb stbVar = this.h1;
        if (stbVar != null) {
            paint = stbVar.e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return wtb.T0(str);
    }

    public final float S(u87 u87Var) {
        ah7 s1;
        String str;
        if (u87Var != null) {
            try {
                if (u87Var.D == 22 && (str = (s1 = ah7.s1(this.I)).L2) != null && TextUtils.equals(u87Var.k.action.wallpaper.uploadingImage, str)) {
                    return s1.M2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                ve4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean T() {
        if (this.W0 == null) {
            stb stbVar = this.h1;
            if (stbVar != null) {
                if (stbVar.h()) {
                    return true;
                }
                return false;
            } else if (wtb.b1()) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final boolean U() {
        s0b s0bVar = this.I0;
        if (s0bVar != null && s0bVar.Q != null) {
            return true;
        }
        return false;
    }

    public final boolean V() {
        TLRPC.Message message;
        u87 u87Var = this.Q0;
        if (u87Var != null && (message = u87Var.k) != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return true;
        }
        return false;
    }

    public final void W() {
        cm1 cm1Var = this.g1;
        if (cm1Var != null && cm1Var.g()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean X(u87 u87Var) {
        if (u87Var != null) {
            int i = u87Var.D;
            if (i == 30 || i == 18 || i == 25 || Z()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Y() {
        TLRPC.Message message;
        u87 u87Var = this.Q0;
        if (u87Var != null && (message = u87Var.k) != null && (message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) {
            return true;
        }
        return false;
    }

    public final boolean Z() {
        u87 u87Var;
        int i;
        if (!U() && this.P0 == null && (i = (u87Var = this.Q0).D) != 31 && i != 37 && i != 33 && i != 35 && i != 34 && i != 21 && i != 22 && !u87Var.z4()) {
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
        u87 u87Var = this.Q0;
        if (u87Var != null) {
            TLRPC.Message message = u87Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
                return mhc.D(ah7.s1(this.I).X1(Long.valueOf(this.Q0.k.from_id.user_id)));
            }
            return false;
        }
        return false;
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        cm1 cm1Var = this.g1;
        if (cm1Var != null) {
            cm1Var.y(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.d2) {
            long j = tL_messageActionStarGiftOnchainOffer.offer_id;
            Long l = (Long) tx7.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !tx7.b.contains(Long.valueOf(j))) {
                int i = this.I;
                if (tx7.k(i, j) || tx7.m(i, j)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final CharSequence d0(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = tx7.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = qf6.M0(2131749512, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = qf6.M0(2131749511, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = qf6.M0(2131749516, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.I).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? qf6.M0(2131749514, null) : max == 0 ? qf6.M0(2131749513, null) : pl.U2(qf6.a0(null, null, 2131749550, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
        u87 u87Var;
        if (i == es7.m1) {
            setSpoilersSuppressed(false);
        } else if (i != es7.l4 && i != es7.K3) {
            if (i == es7.l1) {
                setSpoilersSuppressed(true);
            } else if (i != es7.X2 && i != es7.G3 && i != es7.Y2) {
                if (i == es7.y0) {
                    if (Objects.equals(objArr[0], ygc.h(this.I).c0) && (u87Var = this.Q0) != null) {
                        j0(u87Var, true);
                    }
                } else if (i == es7.c4 && V()) {
                    this.s2 = null;
                    this.W = 0;
                    requestLayout();
                    invalidate();
                }
            } else {
                u87 u87Var2 = this.Q0;
                if (u87Var2 != null) {
                    j0(u87Var2, true);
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
                this.g1.m(this, this.Q0.O1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.y;
                if (uRLSpan instanceof gec) {
                    TLObject tLObject = ((gec) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        lr4.n(this.g1.w(), -this.g1.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.y;
                if (uRLSpan2 instanceof gec) {
                    TLObject tLObject2 = ((gec) uRLSpan2).c;
                    if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                        this.g1.x((TLRPC.TL_chatInviteExported) tLObject2);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("game")) {
                this.g1.C(this, this.Q0.O1());
            } else if (url.startsWith("http")) {
                l11.u(getContext(), url);
            } else {
                this.g1.I(Long.parseLong(url));
            }
        }
    }

    public final void f0() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
        u87 u87Var = this.Q0;
        TLRPC.MessageAction messageAction = u87Var.k.action;
        tL_premiumGiftOption.amount = messageAction.amount;
        tL_premiumGiftOption.months = messageAction.months;
        tL_premiumGiftOption.currency = messageAction.currency;
        String str = null;
        if (u87Var != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !a0()) {
            str = ((TLRPC.TL_messageActionGiftCode) this.Q0.k.action).slug;
        }
        if (this.g1 != null) {
            pl.e3(new sv0(this, tL_premiumGiftOption, str));
        }
    }

    public final void g0() {
        TLRPC.Message message;
        u87 u87Var = this.Q0;
        if (u87Var != null && (message = u87Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            boolean z = messageAction instanceof TLRPC.TL_messageActionGiftStars;
            lcb lcbVar = this.e0;
            if (z) {
                Context context = getContext();
                TLRPC.Message message2 = this.Q0.k;
                int i = message2.date;
                TLRPC.Peer peer = message2.from_id;
                TLRPC.Peer peer2 = message2.peer_id;
                TLRPC.TL_messageActionGiftStars tL_messageActionGiftStars = (TLRPC.TL_messageActionGiftStars) message2.action;
                stb stbVar = lcbVar.J;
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
                f5b.l1(context, false, 0L, this.I, starsTransaction, stbVar);
            } else if (messageAction instanceof TLRPC.TL_messageActionPrizeStars) {
                Context context2 = getContext();
                TLRPC.Message message3 = this.Q0.k;
                int i2 = message3.date;
                TLRPC.Peer peer3 = message3.from_id;
                TLRPC.Peer peer4 = message3.peer_id;
                TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) message3.action;
                stb stbVar2 = lcbVar.J;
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
                f5b.l1(context2, false, 0L, this.I, starsTransaction2, stbVar2);
            } else if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
                Context context3 = getContext();
                TLRPC.Message message4 = this.Q0.k;
                int i3 = message4.date;
                TLRPC.Peer peer5 = message4.from_id;
                TLRPC.Peer peer6 = message4.peer_id;
                TLRPC.TL_messageActionGiftTon tL_messageActionGiftTon = (TLRPC.TL_messageActionGiftTon) message4.action;
                stb stbVar3 = lcbVar.J;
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
                f5b.l1(context3, false, 0L, this.I, starsTransaction3, stbVar3);
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                if (!((TLRPC.TL_messageActionStarGift) messageAction).forceIn) {
                    q0b q0bVar = new q0b(getContext(), this.I, u87.B0(this.Q0.k), this.h1, null);
                    q0bVar.g2(this.Q0, null);
                    q0bVar.show();
                }
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                if (((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift.burned) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        zt2.v(null, 2131743519, c41.b0(S), 2131624021, 36);
                        return;
                    }
                    return;
                }
                q0b q0bVar2 = new q0b(getContext(), this.I, u87.B0(this.Q0.k), this.h1, null);
                q0bVar2.g2(this.Q0, null);
                q0bVar2.show();
            } else if (messageAction instanceof TLRPC.TL_messageActionSetChatTheme) {
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        q0b q0bVar3 = new q0b(getContext(), this.I, 0L, this.h1, null);
                        q0bVar3.h2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                        q0bVar3.show();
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
        if (U()) {
            int width = ((int) (getWidth() - (this.I0.T.f + pl.M(8.0f)))) / 2;
            if (this.I0.p) {
                return width;
            }
            return Math.min(this.b1, width);
        } else if (X(this.Q0)) {
            return op8.g(getWidth(), this.j1, 2, this.k0 / 2);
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
        if (U()) {
            int M = ((int) ((this.I0.T.f + pl.M(8.0f)) + getWidth())) / 2;
            if (this.I0.p) {
                return M;
            }
            return Math.max(this.c1, M);
        } else if (X(this.Q0)) {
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

    public m87 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.R0;
    }

    public cm1 getDelegate() {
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
    public u87 getMessageObject() {
        return this.Q0;
    }

    @Override
    public int getObserverTag() {
        return this.x;
    }

    public ImageReceiver getPhotoImage() {
        return this.J;
    }

    public ha9 getReactionsLayout() {
        return this.F0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public em1 getTransitionParams() {
        return this.x2;
    }

    public float getWalletSlidingOffset() {
        return this.N0;
    }

    public final boolean h0(float f, float f2, no1 no1Var) {
        if (V() && !this.Q0.P3() && !this.Q0.k.premiumEffectWasPlayed) {
            float y = getY() + getPaddingTop() + getWalletActionTop();
            if (y >= f && y + pl.M(140.0f) <= f2) {
                dvc dvcVar = this.J0;
                l79 l79Var = dvcVar.l;
                if (dvcVar.i0 && dvcVar.j0 == null) {
                    dvcVar.i0 = false;
                    dvcVar.k0 = no1Var;
                    dvcVar.K.e(true, 0.0f);
                    dvcVar.M = false;
                    dvcVar.N = 0L;
                    dvcVar.b();
                    dvcVar.g();
                    dvcVar.t = 18.0f;
                    dvcVar.u.f();
                    l79Var.P(true, 0.0f);
                    l79Var.start();
                    dvcVar.H = true;
                    float f3 = dvcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dvcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    dvcVar.j0.setInterpolator(k63.h);
                    dvcVar.j0.addUpdateListener(new sn1(dvcVar, f3, (byte) 8));
                    dvcVar.j0.addListener(new kfb(dvcVar, (byte) 26));
                    dvcVar.j0.start();
                    dvcVar.a.invalidate();
                    this.Q0.k.premiumEffectWasPlayed = true;
                    pj7.a0(this.I).a2(u87.B0(this.Q0.k), this.Q0.k);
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
                    u = qf6.M0(2131748235, "MessageScheduledUntilOnline");
                } else {
                    u = qf6.a0("MessageScheduledOn", null, 2131748271, qf6.u(i, false));
                }
            } else {
                u = qf6.u(i, false);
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

    public final void j0(defpackage.u87 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm1.j0(u87, boolean):void");
    }

    public final void k0(float f, int i) {
        this.x0 = true;
        this.w0 = i;
        this.u0 = f;
        this.v0 = 0.0f;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void l0() {
        if (this.c2 != null && this.d2 && this.Q0 != null) {
            boolean c0 = c0();
            boolean z = this.f2;
            if (c0 != z) {
                this.f2 = !z;
                final u87 u87Var = this.Q0;
                post(new Runnable(this) {
                    public final fm1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        u87 u87Var2 = u87Var;
                        fm1 fm1Var = this.b;
                        switch (b) {
                            case 0:
                                if (fm1Var.Q0 == u87Var2) {
                                    fm1Var.j0(u87Var2, true);
                                    fm1Var.requestLayout();
                                    return;
                                }
                                return;
                            default:
                                if (fm1Var.Q0 == u87Var2) {
                                    fm1Var.j0(u87Var2, true);
                                    fm1Var.requestLayout();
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
            HashMap hashMap = tx7.a;
            int i = tL_messageActionStarGiftOnchainOffer.expires_at;
            int i2 = this.I;
            int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
            int i3 = this.e2;
            if (max <= 0) {
                if (i3 != 0) {
                    this.e2 = 0;
                    this.d2 = tx7.i(i2, this.c2);
                    final u87 u87Var2 = this.Q0;
                    post(new Runnable(this) {
                        public final fm1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            u87 u87Var22 = u87Var2;
                            fm1 fm1Var = this.b;
                            switch (b) {
                                case 0:
                                    if (fm1Var.Q0 == u87Var22) {
                                        fm1Var.j0(u87Var22, true);
                                        fm1Var.requestLayout();
                                        return;
                                    }
                                    return;
                                default:
                                    if (fm1Var.Q0 == u87Var22) {
                                        fm1Var.j0(u87Var22, true);
                                        fm1Var.requestLayout();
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
                this.t1.a(this.t1.c, this.G1, d0(tx7.d(this.c2), this.c2));
            }
            postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
        }
    }

    public final void m0(boolean z) {
        if (getMeasuredWidth() != 0) {
            F(getMeasuredWidth(), this.S0);
            invalidate();
        }
        if (!this.D0) {
            if (z) {
                pl.e3(new yl1(this, (byte) 5));
                return;
            } else {
                requestLayout();
                return;
            }
        }
        v();
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        cm1 cm1Var;
        super.onAttachedToWindow();
        this.j2 = true;
        this.J.I();
        setStarsPaused(false);
        if (this.s && (cm1Var = this.g1) != null && !cm1Var.g()) {
            z = true;
        } else {
            z = false;
        }
        this.s0 = pm.update(0, this, z, this.s0, this.N);
        dm1 dm1Var = this.t1;
        if (dm1Var != null) {
            dm1Var.h = pm.update(0, (View) dm1Var.i, false, dm1Var.h, dm1Var.d);
        }
        int i = this.I;
        es7.f(i).b(this, es7.X2);
        es7.f(i).b(this, es7.Y2);
        es7.f(i).b(this, es7.G3);
        es7.f(i).b(this, es7.y0);
        es7.f(i).b(this, es7.c4);
        es7.e().b(this, es7.l4);
        es7.e().b(this, es7.K3);
        u87 u87Var = this.Q0;
        if (u87Var != null && u87Var.D == 21) {
            j0(u87Var, true);
        }
        s0b s0bVar = this.I0;
        if (s0bVar != null) {
            s0bVar.a();
        }
        ha9 ha9Var = this.F0;
        ArrayList arrayList = ha9Var.s;
        ha9Var.D = true;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ea9) arrayList.get(i2)).a();
        }
        b4c b4cVar = this.o0;
        if (b4cVar != null) {
            b4cVar.a();
        }
        rkb rkbVar = this.P0;
        if (rkbVar != null) {
            rkbVar.d.N(rkbVar.b);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j2 = false;
        int i = this.I;
        ns3.q(i).v(this);
        this.J.K();
        setStarsPaused(true);
        this.D0 = false;
        pm.release(this, this.s0);
        dm1 dm1Var = this.t1;
        if (dm1Var != null) {
            pm.release(dm1Var.i, dm1Var.h);
        }
        es7.f(i).n(this, es7.X2);
        es7.f(i).n(this, es7.Y2);
        es7.f(i).n(this, es7.G3);
        es7.f(i).n(this, es7.y0);
        es7.f(i).n(this, es7.c4);
        es7.e().n(this, es7.l4);
        es7.e().n(this, es7.K3);
        this.e0.g();
        this.x2.a = false;
        s0b s0bVar = this.I0;
        if (s0bVar != null) {
            s0bVar.S = false;
            s0bVar.d.K();
            s0bVar.e.b();
            sz4 sz4Var = s0bVar.y;
            sz4Var.d.K();
            pm.release((View) null, sz4Var.q);
            sz4Var.q = null;
        }
        this.F0.p();
        b4c b4cVar = this.o0;
        if (b4cVar != null) {
            b4cVar.b();
        }
        rkb rkbVar = this.P0;
        if (rkbVar != null) {
            rkbVar.d.N(null);
        }
    }

    @Override
    public void onDraw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        CharacterStyle[] characterStyleArr;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        u87 u87Var = this.Q0;
        if (TextUtils.isEmpty(this.S0) && u87Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.s2;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.S0)) {
                charSequence = this.S0;
            } else {
                charSequence = u87Var.v;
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
        cvc cvcVar;
        RectF rectF = this.p0;
        this.U1.layout((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        dvc dvcVar = this.J0;
        if (dvcVar == null) {
            cvcVar = null;
        } else {
            cvcVar = dvcVar.m;
        }
        if (cvcVar != null) {
            cvcVar.layout(0, 0, pl.M(42.0f), pl.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm1.onMeasure(int, int):void");
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean q() {
        cm1 cm1Var = this.g1;
        if (cm1Var != null) {
            return cm1Var.i0(this, this.z0, this.A0);
        }
        return false;
    }

    public void setCustomText(CharSequence charSequence) {
        this.S0 = charSequence;
        if (charSequence != null) {
            m0(false);
        }
    }

    public void setDelegate(cm1 cm1Var) {
        this.g1 = cm1Var;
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

    public void setMessageObject(u87 u87Var) {
        j0(u87Var, false);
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
            W();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        this.K0 = z;
        dvc dvcVar = this.J0;
        if (dvcVar != null) {
            dvcVar.n(z);
        }
        ArrayList arrayList = this.q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fva) obj).invalidateSelf();
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.N0) + f);
        this.N0 = f;
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm1.v():void");
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.K && drawable != this.r && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final boolean x(MotionEvent motionEvent) {
        int i;
        int i2;
        gr0 gr0Var;
        e eVar;
        u87 u87Var;
        TLRPC.Message message;
        int i3;
        e eVar2;
        u87 u87Var2;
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
        ArrayList arrayList = this.Y1;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            float width = (getWidth() - this.j1) / 2.0f;
            float f2 = 4.0f;
            float M = pl.M(4.0f) + pl.M(4.0f) + this.T + this.P + this.f;
            float M2 = (this.j1 - pl.M(4.0f)) / 2.0f;
            int action = motionEvent.getAction();
            stb stbVar = this.h1;
            if (action == 0) {
                this.r2 = -1;
                int i7 = 0;
                while (i7 < arrayList.size()) {
                    up0 up0Var = (up0) arrayList.get(i7);
                    float M3 = ((pl.M(f2) + M2) * i7) + width;
                    RectF rectF = pl.P;
                    rectF.set(M3, M, M3 + M2, up0Var.f + M);
                    float f3 = x;
                    float f4 = y;
                    if (rectF.contains(f3, f4)) {
                        this.r2 = i7;
                        W();
                        if (up0Var.s == null) {
                            fg0 Y = wtb.Y(wtb.v0(wtb.ed, stbVar), 6, 6);
                            up0Var.s = Y;
                            Y.setCallback(this);
                        }
                        up0Var.s.setHotspot(f3, f4);
                        up0Var.s.setState(this.q2);
                        up0Var.c(!up0Var.m);
                        return true;
                    }
                    i7++;
                    f2 = 4.0f;
                }
                return false;
            } else if (motionEvent.getAction() == 1) {
                if (this.r2 != -1) {
                    playSoundEffect(0);
                    up0 up0Var2 = (up0) arrayList.get(this.r2);
                    fg0 fg0Var = up0Var2.s;
                    if (fg0Var != null) {
                        fg0Var.setState(StateSet.NOTHING);
                    }
                    up0Var2.c(false);
                    if (this.g1 != null && !up0Var2.m && (gr0Var = up0Var2.j) != null) {
                        if (getMessageObject() != null) {
                            byte b = gr0Var.a;
                            if (b == 5) {
                                cm1 cm1Var = this.g1;
                                if (cm1Var != null) {
                                    eVar3 = cm1Var.w();
                                } else {
                                    eVar3 = null;
                                }
                                if (eVar3 != null && this.Q0 != null) {
                                    rj.s0(eVar3, qf6.M0(2131749644, null), pl.U2(qf6.a0(null, null, 2131749645, vh3.s(u87.B0(this.Q0.k)))), qf6.M0(2131749646, null), true, new lk1(this, eVar3, (byte) 2));
                                }
                            } else if (b == 6) {
                                u87 u87Var3 = this.Q0;
                                if (u87Var3 != null && (message3 = u87Var3.k) != null) {
                                    TLRPC.MessageAction messageAction = message3.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                        TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                                        e Q = LaunchActivity.Q();
                                        Context context2 = getContext();
                                        long B0 = u87.B0(this.Q0.k);
                                        int f1 = this.Q0.f1();
                                        int[] iArr = yz4.C1;
                                        wj n = wj.n(tL_messageActionStarGiftPurchaseOffer.price);
                                        xj xjVar = n.a;
                                        int i8 = this.I;
                                        xj xjVar2 = xj.a;
                                        if (xjVar == xjVar2) {
                                            f = ah7.s1(i8).n4.m.f();
                                        } else {
                                            f = ah7.s1(i8).n4.n.f();
                                        }
                                        wj j2 = wj.j((n.b * f) / 1000, xjVar);
                                        TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(starGift.title);
                                        sb.append(" #");
                                        String m = x07.m(starGift.num, ',', sb);
                                        if (B0 >= 0) {
                                            j = 0;
                                            M0 = ah7.s1(i8).X1(Long.valueOf(B0));
                                        } else {
                                            j = 0;
                                            M0 = ah7.s1(i8).M0(Long.valueOf(-B0));
                                        }
                                        String d = n.d();
                                        String d2 = j2.d();
                                        if (xjVar == xj.b) {
                                            str = m;
                                            context = context2;
                                            z = true;
                                        } else {
                                            str = m;
                                            context = context2;
                                            z = false;
                                        }
                                        LinearLayout i9 = ep9.i(context, 1);
                                        i9.addView(new rza(context, starGift, M0), sye.t(-1, -2, 48, 0, -4, 0, 0));
                                        TextView textView = new TextView(context);
                                        uub.X(textView, wtb.j5, stbVar);
                                        textView.setTextSize(1, 16.0f);
                                        if (xjVar == xjVar2) {
                                            a0 = qf6.a0(null, null, 2131749622, d, vh3.s(B0), str, d2);
                                        } else {
                                            a0 = qf6.a0(null, null, 2131749621, d, vh3.s(B0), str, d2);
                                        }
                                        textView.setText(pl.U2(a0));
                                        i9.addView(textView, sye.t(-1, -2, 48, 24, 4, 24, 4));
                                        FrameLayout frameLayout = new FrameLayout(context);
                                        frameLayout.setClipChildren(false);
                                        frameLayout.setClipToPadding(false);
                                        epb epbVar = new epb(context, stbVar);
                                        frameLayout.addView(epbVar, sye.e(-1, -1, 119));
                                        q0b.U0(epbVar, c3b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                                        q0b.U0(epbVar, c3b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                        q0b.U0(epbVar, c3b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                                        i9.addView(frameLayout, sye.t(-1, -2, 48, 23, 16, 23, 4));
                                        wj k = wj.k(starGift.value_usd_amount / Math.pow(10.0d, bj0.h().g("USD")), xjVar);
                                        if (k.c() > 0.0d && starGift.value_usd_amount > j) {
                                            if (k.b >= j2.b) {
                                                int round = (int) Math.round((1.0d - (j2.c() / k.c())) * 100.0d);
                                                U2 = pl.U2(qf6.a0(null, null, 2131749671, dq1.o(round, "%"), starGift.title));
                                                if (round > 10) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                i5 = 1;
                                            } else {
                                                i5 = 1;
                                                U2 = pl.U2(qf6.a0(null, null, 2131749674, dq1.o((int) Math.round(((j2.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                                z2 = false;
                                            }
                                            TextView textView2 = new TextView(context);
                                            textView2.setTextSize(i5, 13.0f);
                                            textView2.setGravity(17);
                                            textView2.setText(U2);
                                            if (z2) {
                                                i6 = wtb.p7;
                                            } else {
                                                i6 = wtb.y6;
                                            }
                                            uub.X(textView2, i6, stbVar);
                                            i9.addView(textView2, sye.t(-1, -2, 49, 40, 12, 40, 9));
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                                        alertDialog$Builder.n(i9);
                                        alertDialog$Builder.j(f5b.V0(qf6.a0(null, null, 2131749639, d2), z), new zt3(f1, i8, Q));
                                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                        alertDialog$Builder.a.show();
                                    }
                                }
                            } else {
                                int i10 = 2131745087;
                                if (b == 7) {
                                    cm1 cm1Var2 = this.g1;
                                    if (cm1Var2 != null) {
                                        eVar2 = cm1Var2.w();
                                    } else {
                                        eVar2 = null;
                                    }
                                    if (eVar2 != null && (u87Var2 = this.Q0) != null && (message2 = u87Var2.k) != null) {
                                        TLRPC.MessageAction messageAction2 = message2.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i10 = 2131745098;
                                            }
                                            String M02 = qf6.M0(i10, null);
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i4 = 2131745099;
                                            } else {
                                                i4 = 2131745088;
                                            }
                                            rj.s0(eVar2, M02, qf6.M0(i4, null), qf6.M0(2131745104, null), false, new Runnable(this) {
                                                public final fm1 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r3;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                                    fm1 fm1Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            ah7.s1(fm1Var.I).s5(u87.B0(fm1Var.Q0.k), fm1Var.Q0.f1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                            return;
                                                        default:
                                                            ah7.s1(fm1Var.I).s5(u87.B0(fm1Var.Q0.k), fm1Var.Q0.f1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                            return;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                } else if (b == 8) {
                                    cm1 cm1Var3 = this.g1;
                                    if (cm1Var3 != null) {
                                        eVar = cm1Var3.w();
                                    } else {
                                        eVar = null;
                                    }
                                    if (eVar != null && (u87Var = this.Q0) != null && (message = u87Var.k) != null) {
                                        TLRPC.MessageAction messageAction3 = message.action;
                                        if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i10 = 2131745098;
                                            }
                                            String M03 = qf6.M0(i10, null);
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i3 = 2131745097;
                                            } else {
                                                i3 = 2131745086;
                                            }
                                            rj.s0(eVar, M03, qf6.M0(i3, null), qf6.M0(2131745104, null), false, new Runnable(this) {
                                                public final fm1 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r3;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                                    fm1 fm1Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            ah7.s1(fm1Var.I).s5(u87.B0(fm1Var.Q0.k), fm1Var.Q0.f1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                            return;
                                                        default:
                                                            ah7.s1(fm1Var.I).s5(u87.B0(fm1Var.Q0.k), fm1Var.Q0.f1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
                    this.r2 = i2;
                    W();
                    return false;
                }
                return false;
            } else if (motionEvent.getAction() == 3 && (i = this.r2) != -1) {
                up0 up0Var3 = (up0) arrayList.get(i);
                fg0 fg0Var2 = up0Var3.s;
                if (fg0Var2 != null) {
                    fg0Var2.setState(StateSet.NOTHING);
                }
                up0Var3.c(false);
                this.r2 = -1;
                W();
                return false;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void y() {
        RectF rectF = this.d1;
        this.b1 = (int) Math.min(this.b1, rectF.left);
        this.c1 = (int) Math.max(this.c1, rectF.right);
    }

    public final boolean z(float f, int i) {
        ha9 ha9Var = this.F0;
        if (!ha9Var.H) {
            return false;
        }
        float y = getY() + ha9Var.c;
        if (y <= f || (y + ha9Var.m) - pl.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    @Override
    public final void B(boolean z) {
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

    public fm1(Context context) {
        this(null, context, false);
    }
}
