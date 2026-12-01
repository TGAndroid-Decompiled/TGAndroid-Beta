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
public class rl1 extends tf0 implements qr3, kr7, pn5 {
    public static final HashMap y2;
    public float A0;
    public TextPaint A1;
    public float B0;
    public StaticLayout B1;
    public float C0;
    public float C1;
    public boolean D0;
    public StaticLayout D1;
    public mua E;
    public boolean E0;
    public float E1;
    public boolean F;
    public final p99 F0;
    public final TextPaint F1;
    public boolean G;
    public float G0;
    public final TextPaint G1;
    public boolean H;
    public float H0;
    public final TextPaint H1;
    public final int I;
    public zza I0;
    public TLRPC.Document I1;
    public final ImageReceiver J;
    public iuc J0;
    public TLRPC.VideoSize J1;
    public Drawable K;
    public boolean K0;
    public final RadialProgress2 K1;
    private Path L;
    public float L0;
    public int L1;
    public final bc0 M;
    public float M0;
    public boolean M1;
    public StaticLayout N;
    public float N0;
    public RectF N1;
    public int O;
    public final RectF O0;
    public final fe1 O1;
    public int P;
    public yjb P0;
    public boolean P1;
    public StaticLayout Q;
    public z77 Q0;
    public ColorMatrixColorFilter Q1;
    public int R;
    public int R0;
    public CornerPathEffect R1;
    public int S;
    public CharSequence S0;
    private Path S1;
    public int T;
    public d05 T0;
    public upb T1;
    public int U;
    public int U0;
    public final View U1;
    public int V;
    public int V0;
    private Path V1;
    public int W;
    public Paint W0;
    public final d0b W1;
    public TextPaint X0;
    public int X1;
    public final ArrayList Y0;
    public final ArrayList Y1;
    public final ArrayList Z0;
    public dd Z1;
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
    public final sbb e0;
    public boolean e1;
    public int e2;
    public int f;
    public boolean f0;
    public boolean f1;
    public boolean f2;
    public boolean g0;
    public ol1 g1;
    public j05 g2;
    public int h;
    public boolean h0;
    public final atb h1;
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
    public upb m1;
    private final Path m2;
    public final h51 n;
    public boolean n0;
    public StaticLayout n1;
    public final float[] n2;
    public i3c o0;
    public boolean o1;
    public final float[] o2;
    public final RectF p0;
    public boolean p1;
    private final Path p2;
    public final ArrayList q0;
    public int q1;
    public final int[] q2;
    public ae6 r;
    public final Stack r0;
    public final lm r1;
    public int r2;
    public final boolean s;
    public cm s0;
    public un3 s1;
    public SpannableStringBuilder s2;
    public TextPaint t0;
    public pl1 t1;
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
    public upb x1;
    public final ql1 x2;
    public URLSpan y;
    public iq5 y0;
    public StaticLayout y1;
    public float z0;
    public boolean z1;

    static {
        HashMap hashMap = new HashMap();
        y2 = hashMap;
        m00.r(1, hashMap, "1⃣", 3, "2⃣");
        m00.r(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public rl1(atb atbVar, Context context, boolean z) {
        super(context);
        this.n = new h51(this);
        int i = dgc.t0;
        this.I = i;
        sbb sbbVar = new sbb(null, false);
        this.e0 = sbbVar;
        this.n0 = true;
        this.p0 = new RectF();
        this.q0 = new ArrayList();
        this.r0 = new Stack();
        this.F0 = new p99(this);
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
        this.r1 = new lm(this, 0L, 320L, q53.h);
        this.z1 = true;
        TextPaint textPaint = new TextPaint(1);
        this.F1 = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.G1 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.H1 = textPaint3;
        this.K1 = new RadialProgress2(this, null);
        this.O1 = new fe1(this, (byte) 4);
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
        this.x2 = new ql1(this);
        sbbVar.a = false;
        this.s = z;
        this.h1 = atbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J = imageReceiver;
        imageReceiver.q0(gl.u / 2);
        this.M = new bc0((atb) null);
        this.x = sr3.q(i).k();
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        View view = new View(context);
        this.U1 = view;
        view.setBackground(etb.f0(etb.p1(0.1f, -16777216), 7, gl.M(16.0f)));
        view.setVisibility(8);
        addView(view);
        d0b d0bVar = new d0b(10);
        this.W1 = d0bVar;
        d0bVar.N = 100;
        d0bVar.I = false;
        d0bVar.L = true;
        d0bVar.G = false;
        d0bVar.J = true;
        d0bVar.H = true;
        d0bVar.r = (byte) 1;
        d0bVar.w = 0.98f;
        d0bVar.v = 0.98f;
        d0bVar.u = 0.98f;
        d0bVar.g = false;
        d0bVar.o = 0.0f;
        d0bVar.x = (short) 750;
        d0bVar.y = (short) 750;
        d0bVar.c();
    }

    public static SpannableStringBuilder F(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gl.G2(str, false, gl.M(6.0f), -gl.M(1.3f), 0.8f, 2131231201));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new rg3(gl.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            jl1.j();
            spannableStringBuilder.setSpan(jl1.g(gl.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static float Z(StaticLayout staticLayout) {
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
        return gl.M(11.0f) + this.T + this.P;
    }

    private void setStarsPaused(boolean z) {
        d0b d0bVar = this.W1;
        boolean z2 = d0bVar.g;
        ArrayList arrayList = d0bVar.n;
        if (z == z2) {
            return;
        }
        d0bVar.g = z;
        if (z) {
            d0bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            c0b c0bVar = (c0b) arrayList.get(i);
            c0bVar.a = (System.currentTimeMillis() - d0bVar.Q) + c0bVar.a;
        }
        invalidate();
    }

    public final void A() {
        String str;
        String M0;
        String G;
        SpannableStringBuilder spannableStringBuilder;
        String a0;
        int M = this.j1 - gl.M(16.0f);
        TextPaint textPaint = this.F1;
        textPaint.setTextSize(gl.M(14.0f));
        TextPaint textPaint2 = this.G1;
        textPaint2.setTextSize(gl.M(13.0f));
        TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.Q0.k.action;
        int i = tL_messageActionGiftCode.months;
        TLRPC.Chat M02 = fg7.s1(this.I).M0(Long.valueOf(-bh3.n(tL_messageActionGiftCode.boost_peer)));
        if (M02 == null) {
            str = null;
        } else {
            str = M02.title;
        }
        boolean z = tL_messageActionGiftCode.via_giveaway;
        if (tL_messageActionGiftCode.unclaimed) {
            M0 = ue6.M0(2131753161, "BoostingUnclaimedPrize");
        } else {
            M0 = ue6.M0(2131753527, "BoostingCongratulations");
        }
        if (i == 12) {
            G = ue6.G(1, "BoldYears", new Object[0]);
        } else {
            G = ue6.G(i, "BoldMonths", new Object[0]);
        }
        if (z) {
            if (tL_messageActionGiftCode.unclaimed) {
                spannableStringBuilder = new SpannableStringBuilder(gl.T2(ue6.a0(null, null, 2131753151, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                rw6.t(null, null, 2131753160, new Object[]{G}, spannableStringBuilder);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(gl.T2(ue6.a0(null, null, 2131753292, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                rw6.t(null, null, 2131753293, new Object[]{G}, spannableStringBuilder);
            }
        } else {
            if (str == null) {
                a0 = ue6.M0(2131753295, null);
            } else {
                a0 = ue6.a0("BoostingReceivedGiftFrom", null, 2131753296, str);
            }
            spannableStringBuilder = new SpannableStringBuilder(gl.T2(a0));
            spannableStringBuilder.append((CharSequence) "\n\n");
            rw6.t(null, null, 2131753297, new Object[]{G}, spannableStringBuilder);
        }
        String M03 = ue6.M0(2131753294, "BoostingReceivedGiftOpenBtn");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        valueOf.setSpan(new edc(gl.o()), 0, valueOf.length(), 33);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        this.k1 = new StaticLayout(valueOf, textPaint, M, alignment, 1.1f, 0.0f, false);
        this.n1 = null;
        this.m1 = null;
        pl1 pl1Var = this.t1;
        if (pl1Var != null) {
            gm.release(pl1Var.i, pl1Var.h);
        }
        pl1 pl1Var2 = new pl1(this);
        this.t1 = pl1Var2;
        pl1Var2.a(M, textPaint2, spannableStringBuilder);
        SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
        valueOf2.setSpan(new edc(gl.o()), 0, valueOf2.length(), 33);
        this.p1 = false;
        this.q1 = 0;
        this.x1 = null;
        StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) P("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
        this.y1 = staticLayout;
        this.z1 = true;
        this.E1 = Z(staticLayout);
    }

    public final void C(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        ?? r4;
        int i3;
        int a;
        CharSequence charSequence4 = charSequence2;
        int M = i2 - gl.M(16.0f);
        z77 z77Var = this.Q0;
        if (z77Var != null && z77Var.D == 30) {
            M -= gl.M(16.0f);
        }
        int i4 = M;
        if (charSequence != null) {
            z77 z77Var2 = this.Q0;
            TextPaint textPaint = this.F1;
            if (z77Var2 != null && z77Var2.D == 30) {
                textPaint.setTextSize(gl.M(14.0f));
            } else {
                textPaint.setTextSize(gl.M(16.0f));
            }
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new edc(gl.o()), 0, valueOf.length(), 33);
            r4 = 0;
            this.k1 = new StaticLayout(valueOf, textPaint, i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            r4 = 0;
            this.k1 = null;
        }
        this.n1 = null;
        if (spannableStringBuilder != null) {
            upb upbVar = new upb(spannableStringBuilder, 10.0f, null);
            this.m1 = upbVar;
            upbVar.a.linkColor = -1;
        } else {
            this.m1 = null;
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        TextPaint textPaint2 = this.G1;
        if (tL_messageActionStarGiftOnchainOffer != null) {
            textPaint2.setTextSize(P("paintChatActionText").getTextSize());
        } else {
            z77 z77Var3 = this.Q0;
            if (z77Var3 != null) {
                if (z77Var3.D == 35) {
                    textPaint2.setTextSize(gl.M(14.3f));
                } else if (X() || (i3 = this.Q0.D) == 30 || i3 == 18 || i3 == 31 || i3 == 37 || i3 == 33) {
                    textPaint2.setTextSize(gl.M(13.0f));
                }
            }
            textPaint2.setTextSize(gl.M(15.0f));
        }
        int M2 = i4 - gl.M(12.0f);
        z77 z77Var4 = this.Q0;
        if (z77Var4 != null && z77Var4.D == 22 && z77.B0(z77Var4.k) >= 0 && (a = kj5.a(charSequence4, textPaint2)) < M2 && a > M2 / 5.0f) {
            M2 = a;
        }
        pl1 pl1Var = this.t1;
        if (charSequence4 == null) {
            if (pl1Var != null) {
                gm.release(pl1Var.i, pl1Var.h);
                this.t1 = null;
            }
            this.p1 = r4;
        } else {
            if (pl1Var == null) {
                this.t1 = new pl1(this);
            }
            try {
                charSequence4 = yw3.m(charSequence4, textPaint2.getFontMetricsInt(), r4, null, r4);
            } catch (Exception unused) {
            }
            this.t1.a(M2, textPaint2, charSequence4);
            if (z && this.t1.d.getLineCount() > 3) {
                this.p1 = !this.o1;
                this.q1 = this.t1.d.getLineBottom(2);
                this.x1 = new upb(ue6.M0(2131750216, null), textPaint2.getTextSize() / gl.p, gl.o());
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
                pl1 pl1Var2 = this.t1;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(r4, lineEnd);
                }
                pl1Var2.a(M2, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new edc(gl.o()), r4, valueOf2.length(), 33);
            boolean z3 = true;
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) P("paintChatActionText"), i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.y1 = staticLayout;
            if (!z2 || this.p1) {
                z3 = r4;
            }
            this.z1 = z3;
            this.E1 = Z(staticLayout);
        } else {
            this.y1 = null;
            this.z1 = r4;
            this.E1 = 0.0f;
        }
        if (str != null) {
            if (this.R1 == null) {
                this.R1 = new CornerPathEffect(gl.M(5.0f));
            }
            if (this.S1 == null) {
                Path path = new Path();
                this.S1 = path;
                j05.d(path, 1.35f, r4);
            }
            upb upbVar2 = new upb(str, i, gl.o());
            this.T1 = upbVar2;
            upbVar2.p = gl.M(62.0f);
            return;
        }
        this.S1 = null;
        this.T1 = null;
    }

    public final void E(int r21, java.lang.CharSequence r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl1.E(int, java.lang.CharSequence):void");
    }

    public final void G(Canvas canvas, boolean z) {
        rl1 rl1Var;
        Paint paint;
        Paint paint2;
        atb atbVar;
        float f;
        float f2;
        float f3;
        float f4;
        atb atbVar2;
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
        pl1 pl1Var;
        int i4;
        float M;
        iuc iucVar;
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
        rl1 rl1Var2 = this;
        if (rl1Var2.s) {
            if (!rl1Var2.R() || z) {
                if (!rl1Var2.R() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        Paint P = rl1Var2.P("paintChatActionBackground");
        Paint P2 = rl1Var2.P("paintChatActionBackgroundDarken");
        rl1Var2.t0 = (TextPaint) rl1Var2.P("paintChatActionText");
        int i19 = rl1Var2.U0;
        atb atbVar3 = rl1Var2.h1;
        if (i19 >= 0) {
            int v0 = etb.v0(i19, atbVar3);
            if (rl1Var2.W0 == null) {
                Paint paint6 = new Paint(1);
                rl1Var2.W0 = paint6;
                paint6.setColor(v0);
                TextPaint textPaint = new TextPaint(1);
                rl1Var2.X0 = textPaint;
                textPaint.setTypeface(gl.o());
                rl1Var2.X0.setTextSize(gl.M(Math.max(16, wja.S0) - 2));
                rl1Var2.X0.setColor(etb.v0(rl1Var2.V0, atbVar3));
            }
            P = rl1Var2.W0;
            rl1Var2.t0 = rl1Var2.X0;
        }
        if (rl1Var2.e1) {
            rl1Var2.e1 = false;
            rl1Var2.b1 = rl1Var2.getWidth();
            rl1Var2.c1 = 0;
            Path path = rl1Var2.a1;
            StaticLayout staticLayout2 = rl1Var2.N;
            int measuredWidth = rl1Var2.getMeasuredWidth() / 2;
            int M3 = gl.M(4.0f);
            f2 = 6.0f;
            ArrayList arrayList3 = rl1Var2.Y0;
            arrayList3.clear();
            if (staticLayout2 == null) {
                lineCount = 0;
            } else {
                lineCount = staticLayout2.getLineCount();
            }
            f3 = 8.0f;
            int M4 = gl.M(11.0f);
            f = 4.0f;
            int M5 = gl.M(8.0f);
            int i20 = 0;
            f4 = 2.0f;
            int i21 = 0;
            while (i20 < lineCount) {
                atb atbVar4 = atbVar3;
                int ceil = (int) Math.ceil(staticLayout2.getLineWidth(i20));
                if (i20 != 0 && (i18 = i21 - ceil) > 0) {
                    i16 = ceil;
                    if (i18 <= (M4 * 1.5f) + M5) {
                        i17 = i21;
                        i20 = nf4.g(i17, i20, 1, arrayList3);
                        i21 = i17;
                        atbVar3 = atbVar4;
                    }
                } else {
                    i16 = ceil;
                }
                i17 = i16;
                i20 = nf4.g(i17, i20, 1, arrayList3);
                i21 = i17;
                atbVar3 = atbVar4;
            }
            atbVar = atbVar3;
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
            int M6 = gl.M(3.0f);
            int M7 = gl.M(6.0f);
            int i24 = M4 - M6;
            ArrayList arrayList4 = rl1Var2.Z0;
            arrayList4.clear();
            path.reset();
            float f10 = measuredWidth;
            path.moveTo(f10, M3);
            int i25 = i21;
            int i26 = 0;
            int i27 = 0;
            while (true) {
                rectF2 = rl1Var2.d1;
                if (i27 >= lineCount) {
                    break;
                }
                int intValue2 = ((Integer) arrayList3.get(i27)).intValue();
                int lineBottom = staticLayout2.getLineBottom(i27);
                int i28 = lineCount;
                int i29 = i28 - 1;
                if (i27 < i29) {
                    paint5 = P2;
                    i11 = ((Integer) arrayList3.get(i27 + 1)).intValue();
                } else {
                    paint5 = P2;
                    i11 = 0;
                }
                int i30 = lineBottom - i26;
                if (i27 == 0 || intValue2 > i25) {
                    i30 = gl.M(3.0f) + i30;
                }
                if (i27 == i29 || intValue2 > i11) {
                    i30 = gl.M(3.0f) + i30;
                }
                Paint paint7 = P;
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
                    M3 -= gl.M(3.0f);
                    i30 -= gl.M(3.0f);
                }
                if (i27 != 0 && intValue2 < i25) {
                    M3 -= gl.M(3.0f);
                    i30 -= gl.M(3.0f);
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
                rl1Var2 = this;
                i25 = intValue2;
                i26 = lineBottom;
                lineCount = i28;
                P2 = paint5;
                P = paint7;
                staticLayout2 = staticLayout;
                arrayList3 = arrayList2;
            }
            paint = P;
            paint2 = P2;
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
            if (W() && !X()) {
                float f17 = measuredWidth2;
                rl1Var = this;
                rectF2.left = (f17 - (rl1Var.O / 2.0f)) - gl.M(17.0f);
                rectF2.top = M3;
                rectF2.right = (rl1Var.O / 2.0f) + f17 + gl.M(17.0f);
                rectF2.bottom = gl.M(28.0f) + M3 + rl1Var.P + rl1Var.R;
                rl1Var.a1.reset();
                rl1Var.a1.addRoundRect(rectF2, gl.M(15.0f), gl.M(15.0f), Path.Direction.CW);
                rl1Var.a1.close();
            } else {
                rl1Var = this;
            }
        } else {
            rl1Var = rl1Var2;
            paint = P;
            paint2 = P2;
            atbVar = atbVar3;
            f = 4.0f;
            f2 = 6.0f;
            f3 = 8.0f;
            f4 = 2.0f;
        }
        if (!rl1Var.x0) {
            rl1Var.w0 = ((ViewGroup) rl1Var.getParent()).getMeasuredHeight();
        }
        if (atbVar != null) {
            atbVar2 = atbVar;
            atbVar2.c(rl1Var.v0, rl1Var.u0 + gl.M(f), rl1Var.getMeasuredWidth(), rl1Var.w0);
        } else {
            atbVar2 = atbVar;
            etb.q(rl1Var.v0, rl1Var.u0 + gl.M(f), rl1Var.getMeasuredWidth(), rl1Var.w0);
        }
        boolean z2 = rl1Var instanceof rr1;
        if (z2 && !etb.g1(atbVar2)) {
            f5 = 0.75f;
        } else {
            f5 = 1.0f;
        }
        if (z && (rl1Var.getAlpha() != 1.0f || z2)) {
            i = paint.getAlpha();
            i2 = paint2.getAlpha();
            paint4 = paint;
            paint4.setAlpha((int) (rl1Var.getAlpha() * i * f5));
            paint3 = paint2;
            paint3.setAlpha((int) (rl1Var.getAlpha() * i2 * f5));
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
        z77 z77Var = rl1Var.Q0;
        Paint paint8 = rl1Var.i2;
        if (z77Var != null && z77Var.j2) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawPath(rl1Var.a1, paint4);
            if (rl1Var.R() && paint3.getAlpha() > 0) {
                canvas2.drawPath(rl1Var.a1, paint3);
            }
            if (rl1Var.h2 > 0.0f) {
                int alpha = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (rl1Var.getAlpha() * alpha));
                }
                canvas2.drawPath(rl1Var.a1, paint8);
                paint8.setAlpha(alpha);
            }
        }
        if (rl1Var.T()) {
            int width = rl1Var.getWidth();
            rl1Var.J0.getClass();
            float M8 = (width - gl.M(206.0f)) / f4;
            float walletActionTop = rl1Var.getWalletActionTop();
            rl1Var.J0.getClass();
            float M9 = gl.M(206.0f) + M8;
            if (rl1Var.J0.q0 == null) {
                M2 = gl.M(140.0f);
                f6 = 140.0f;
                f7 = 20.0f;
            } else {
                f6 = 140.0f;
                f7 = 20.0f;
                M2 = gl.M(150.0f) + ((int) Math.ceil(iucVar.q0.h()));
            }
            RectF rectF3 = rl1Var.O0;
            rectF3.set(M8, walletActionTop, M9, M2 + walletActionTop);
            canvas2.save();
            rl1Var.J0.c(canvas2, M8, walletActionTop);
            canvas2.drawRoundRect(rectF3, gl.M(f7), gl.M(f7), paint4);
            if (rl1Var.R() && paint3.getAlpha() > 0) {
                canvas2.drawRoundRect(rectF3, gl.M(f7), gl.M(f7), paint3);
            }
            f8 = 0.0f;
            if (rl1Var.h2 > 0.0f) {
                int alpha2 = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (rl1Var.getAlpha() * alpha2));
                }
                canvas2.drawRoundRect(rectF3, gl.M(f7), gl.M(f7), paint8);
                paint8.setAlpha(alpha2);
            }
            canvas2.restore();
        } else {
            f6 = 140.0f;
            f7 = 20.0f;
            f8 = 0.0f;
        }
        z77 z77Var2 = rl1Var.Q0;
        if (rl1Var.S()) {
            float M10 = rl1Var.I0.T.f + gl.M(f3);
            float width2 = (rl1Var.getWidth() - M10) / f4;
            if (rl1Var.I0.p) {
                M = f8;
            } else {
                M = gl.M(12.0f) + rl1Var.T + rl1Var.P;
            }
            RectF rectF4 = gl.P;
            rectF4.set(width2, M, M10 + width2, rl1Var.I0.P + M + gl.M(f3));
            RectF rectF5 = rl1Var.N1;
            if (rectF5 == null) {
                rectF5 = new RectF();
                rl1Var.N1 = rectF5;
            }
            rectF5.set(rectF4);
            canvas2.drawRoundRect(rl1Var.N1, gl.M(16.0f), gl.M(16.0f), paint4);
            if (rl1Var.R()) {
                canvas2.drawRoundRect(rl1Var.N1, gl.M(16.0f), gl.M(16.0f), paint3);
            }
        } else if (rl1Var.P0 != null) {
            float M11 = gl.M(174.0f);
            yjb yjbVar = rl1Var.P0;
            yjbVar.getClass();
            int M12 = gl.M(f6) + ((int) yjbVar.f.h());
            if (yjbVar.i) {
                i4 = gl.M(40.0f);
            } else {
                i4 = 0;
            }
            float f18 = M12 + i4;
            float width3 = (rl1Var.getWidth() - M11) / f4;
            RectF rectF6 = rl1Var.N1;
            if (rectF6 == null) {
                rectF6 = new RectF();
                rl1Var.N1 = rectF6;
            }
            rectF6.set(width3, gl.M(f), M11 + width3, gl.M(f) + f18);
            canvas2.drawRoundRect(rl1Var.N1, gl.M(16.0f), gl.M(16.0f), paint4);
            if (rl1Var.R()) {
                canvas2.drawRoundRect(rl1Var.N1, gl.M(16.0f), gl.M(16.0f), paint3);
            }
        } else if (rl1Var.V(z77Var2)) {
            float width4 = (rl1Var.getWidth() - rl1Var.j1) / f4;
            float f19 = rl1Var.T + rl1Var.P;
            if (rl1Var.X()) {
                float M13 = f19 + gl.M(f);
                rectF = gl.P;
                rectF.set(width4, M13, rl1Var.j1 + width4, rl1Var.f + M13);
            } else {
                float M14 = f19 + gl.M(12.0f);
                rectF = gl.P;
                float f20 = rl1Var.j1;
                rectF.set(width4, M14, width4 + f20, f20 + M14 + rl1Var.L1);
            }
            if (z77Var2 != null && z77Var2.D == 18 && !rl1Var.p1 && (pl1Var = rl1Var.t1) != null && rl1Var.q1 > 0) {
                rectF.bottom = rw6.B(1.0f, rl1Var.r1.c, pl1Var.d.getHeight() - rl1Var.q1, rectF.bottom);
            }
            RectF rectF7 = rl1Var.N1;
            if (rectF7 == null) {
                rectF7 = new RectF();
                rl1Var.N1 = rectF7;
            }
            rectF7.set(rectF);
            if (z77Var2 != null && (((i3 = z77Var2.D) == 33 || i3 == 35) && rl1Var.Z1 != null)) {
                float[] fArr = rl1Var.n2;
                Arrays.fill(fArr, gl.M(16.0f));
                float M15 = gl.M(f2);
                fArr[7] = M15;
                fArr[6] = M15;
                fArr[5] = M15;
                fArr[4] = M15;
                rl1Var.m2.rewind();
                rl1Var.m2.addRoundRect(rl1Var.N1, fArr, Path.Direction.CW);
                canvas2.drawPath(rl1Var.m2, paint4);
                if (rl1Var.R()) {
                    canvas2.drawPath(rl1Var.m2, paint3);
                }
            } else {
                canvas2.drawRoundRect(rl1Var.N1, gl.M(f7), gl.M(f7), paint4);
                if (rl1Var.R()) {
                    canvas2.drawRoundRect(rl1Var.N1, gl.M(f7), gl.M(f7), paint3);
                }
            }
        }
        if (i >= 0) {
            paint4.setAlpha(i);
            paint3.setAlpha(i2);
        }
    }

    public final void H(Canvas canvas) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.g2 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            ImageReceiver imageReceiver = this.J;
            float M = (imageReceiver.M0 - gl.M(10.0f)) - gl.M(1.7f);
            int M2 = (int) (((((imageReceiver.L0 + imageReceiver.N0) + gl.M(10.0f)) + gl.M(1.9805f)) + gl.M(48.0f)) - gl.M(40.800003f));
            int i = (int) M;
            this.g2.setBounds(M2 - gl.M(39.0f), i, M2, gl.M(42.6f) + i);
            this.g2.draw(canvas);
        }
    }

    public final void I(Canvas canvas) {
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
        cm cmVar = this.s0;
        if (staticLayout != null) {
            colorFilter = M(staticLayout.getPaint().getColor());
        } else {
            colorFilter = null;
        }
        gm.drawAnimatedEmojis(canvas2, staticLayout, cmVar, 0.0f, this.q0, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
        canvas2.restore();
        float f5 = 4.0f;
        if (S()) {
            canvas2.save();
            zza zzaVar = this.I0;
            float width = (getWidth() - zzaVar.T.f) / 2.0f;
            if (zzaVar.p) {
                M = gl.M(4.0f);
            } else {
                M = gl.M(16.0f) + this.T + this.P;
            }
            canvas2.translate(width, M);
            this.I0.c(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
        i3c i3cVar = this.o0;
        atb atbVar = this.h1;
        if (i3cVar != null) {
            float alpha = getAlpha();
            if (atbVar != null) {
                atbVar.c(this.v0, this.u0 + 0.0f, getMeasuredWidth(), this.w0);
            } else {
                etb.q(this.v0, this.u0 + 0.0f, getMeasuredWidth(), this.w0);
            }
            this.o0.c(canvas, getWidth(), this.k0, 0.0f, 1.0f, alpha, this.n0);
            canvas2 = canvas;
        }
        ArrayList arrayList = this.Y1;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (atbVar != null) {
                atbVar.c(this.v0, this.u0 + gl.M(4.0f), getMeasuredWidth(), this.w0);
            } else {
                etb.q(this.v0, this.u0 + gl.M(4.0f), getMeasuredWidth(), this.w0);
            }
            float width2 = (getWidth() - this.j1) / 2.0f;
            float M2 = gl.M(4.0f) + gl.M(4.0f) + this.T + this.P + this.f;
            float M3 = (this.j1 - gl.M(4.0f)) / 2.0f;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                hp0 hp0Var = (hp0) arrayList.get(i4);
                float b = hp0Var.b();
                float M4 = ((gl.M(f5) + M3) * i4) + width2;
                float f6 = M4 + M3;
                RectF rectF = this.d1;
                rectF.set(M4, M2, f6, hp0Var.f + M2);
                canvas2.save();
                if (b != 1.0f) {
                    f = f5;
                    canvas2.scale(b, b, rectF.centerX(), rectF.centerY());
                } else {
                    f = f5;
                }
                float[] fArr = this.o2;
                Arrays.fill(fArr, gl.M(Math.min(6.75f, wja.U0)));
                if ((hp0Var.g & 9) == 9) {
                    float M5 = gl.M(wja.U0);
                    fArr[7] = M5;
                    fArr[6] = M5;
                }
                if ((hp0Var.g & 10) == 10) {
                    float M6 = gl.M(wja.U0);
                    fArr[5] = M6;
                    fArr[4] = M6;
                }
                this.p2.rewind();
                this.p2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas2.drawPath(this.p2, P("paintChatActionBackground"));
                if (R()) {
                    canvas2.drawPath(this.p2, etb.h2);
                }
                canvas2.save();
                canvas2.clipPath(this.p2);
                rf0 rf0Var = hp0Var.s;
                if (rf0Var != null) {
                    int i5 = (int) M2;
                    rf0Var.setBounds((int) M4, i5, (int) f6, hp0Var.f + i5);
                    hp0Var.s.setAlpha(255);
                    hp0Var.s.draw(canvas2);
                }
                canvas2.restore();
                canvas2.save();
                if (hp0Var.t != null) {
                    i = gl.M(26.0f);
                } else {
                    i = 0;
                }
                float j = hp0Var.h.j();
                if (hp0Var.t != null) {
                    i2 = gl.M(f);
                } else {
                    i2 = 0;
                }
                float f7 = i;
                float z = pp1.z(M3 - (j + i2), f7, f4, M4);
                Drawable drawable = hp0Var.t;
                if (drawable != null) {
                    int i6 = (int) z;
                    f2 = f4;
                    drawable.setBounds(i6, (int) (((hp0Var.f - gl.M(24.0f)) / f4) + M2), gl.M(24.0f) + i6, gl.M(24.0f) + ((int) (((hp0Var.f - gl.M(24.0f)) / f2) + M2)));
                    Drawable drawable2 = hp0Var.t;
                    if (hp0Var.m) {
                        i3 = 128;
                    } else {
                        i3 = 255;
                    }
                    drawable2.setAlpha(i3);
                    hp0Var.t.draw(canvas2);
                    z += f7;
                } else {
                    f2 = f4;
                }
                hp0Var.h.p = Math.max(1, (((int) M3) - gl.M(15.0f)) - i);
                upb upbVar = hp0Var.h;
                float M7 = (gl.M(40.0f) / f2) + M2;
                if (hp0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                upbVar.f(canvas2, z, M7, f3);
                canvas2.restore();
                canvas2.restore();
                i4++;
                f5 = f;
                f4 = f2;
            }
        }
    }

    public final void J(Canvas canvas, boolean z) {
        if (this.s) {
            if (!R() || z) {
                if (!R() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        K(canvas, z, null);
    }

    public final void K(Canvas canvas, boolean z, Integer num) {
        float f;
        Canvas canvas2;
        float f2 = 1.0f;
        if (z) {
            f = getAlpha();
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            atb atbVar = this.h1;
            if (atbVar != null) {
                atbVar.c(this.v0, this.u0 + gl.M(4.0f), getMeasuredWidth(), this.w0);
            } else {
                etb.q(this.v0, this.u0 + gl.M(4.0f), getMeasuredWidth(), this.w0);
            }
            z77 z77Var = this.Q0;
            if (z77Var != null && z77Var.N5()) {
                p99 p99Var = this.F0;
                p99Var.getClass();
                p99Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                ql1 ql1Var = this.x2;
                if (ql1Var.b) {
                    f2 = ql1Var.c;
                }
                p99Var.d(canvas2, f2, num);
                if (i < 0) {
                    canvas2.restore();
                }
            }
        }
    }

    public final ColorFilter M(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.w2 && (porterDuffColorFilter = this.v2) != null) {
            return porterDuffColorFilter;
        }
        this.w2 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.v2 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public final int N(z77 z77Var) {
        int i;
        int i2 = this.i1;
        int i3 = z77Var.D;
        if (i3 == 37) {
            i2 = gl.M(52.0f);
        } else if (i3 == 21 || X()) {
            i2 = gl.M(78.0f);
        }
        if (!W() && (i = z77Var.D) != 34 && i != 35) {
            return i2;
        }
        return 0;
    }

    @Override
    public final void O(String str) {
        TLRPC.PhotoSize photoSize;
        z77 z77Var = this.Q0;
        if (z77Var != null && z77Var.D == 11) {
            int size = z77Var.p0.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    photoSize = (TLRPC.PhotoSize) z77Var.p0.get(i);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                    i++;
                } else {
                    photoSize = null;
                    break;
                }
            }
            this.J.Z(this.y0, "g", iq5.f(photoSize, z77Var.n0), "50_50_b", this.M, 0L, null, z77Var, 1);
            sr3.q(this.I).v(this);
        }
    }

    public Paint P(String str) {
        Paint paint;
        atb atbVar = this.h1;
        if (atbVar != null) {
            paint = atbVar.e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return etb.T0(str);
    }

    public final float Q(z77 z77Var) {
        fg7 s1;
        String str;
        if (z77Var != null) {
            try {
                if (z77Var.D == 22 && (str = (s1 = fg7.s1(this.I)).J2) != null && TextUtils.equals(z77Var.k.action.wallpaper.uploadingImage, str)) {
                    return s1.K2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                zd4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean R() {
        if (this.W0 == null) {
            atb atbVar = this.h1;
            if (atbVar != null) {
                if (atbVar.h()) {
                    return true;
                }
                return false;
            } else if (etb.b1()) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final boolean S() {
        zza zzaVar = this.I0;
        if (zzaVar != null && zzaVar.Q != null) {
            return true;
        }
        return false;
    }

    public final boolean T() {
        TLRPC.Message message;
        z77 z77Var = this.Q0;
        if (z77Var != null && (message = z77Var.k) != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return true;
        }
        return false;
    }

    public final void U() {
        ol1 ol1Var = this.g1;
        if (ol1Var != null && ol1Var.g()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean V(z77 z77Var) {
        if (z77Var != null) {
            int i = z77Var.D;
            if (i == 30 || i == 18 || i == 25 || X()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean W() {
        TLRPC.Message message;
        z77 z77Var = this.Q0;
        if (z77Var != null && (message = z77Var.k) != null && (message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) {
            return true;
        }
        return false;
    }

    public final boolean X() {
        z77 z77Var;
        int i;
        if (!S() && this.P0 == null && (i = (z77Var = this.Q0).D) != 31 && i != 37 && i != 33 && i != 35 && i != 34 && i != 21 && i != 22 && !z77Var.y4()) {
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

    public final boolean Y() {
        z77 z77Var = this.Q0;
        if (z77Var != null) {
            TLRPC.Message message = z77Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
                return rgc.D(fg7.s1(this.I).X1(Long.valueOf(this.Q0.k.from_id.user_id)));
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final boolean a0() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.d2) {
            long j = tL_messageActionStarGiftOnchainOffer.offer_id;
            Long l = (Long) dx7.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !dx7.b.contains(Long.valueOf(j))) {
                int i = this.I;
                if (dx7.k(i, j) || dx7.m(i, j)) {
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
        ol1 ol1Var = this.g1;
        if (ol1Var != null) {
            ol1Var.y(this, reactionCount, z, f, f2);
        }
    }

    public final CharSequence c0(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = dx7.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = ue6.M0(2131749512, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = ue6.M0(2131749511, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = ue6.M0(2131749516, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.I).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? ue6.M0(2131749514, null) : max == 0 ? ue6.M0(2131749513, null) : gl.T2(ue6.a0(null, null, 2131749550, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
        if (this.g1 != null && (characterStyle instanceof URLSpan)) {
            String url = ((URLSpan) characterStyle).getURL();
            if (url.startsWith("task")) {
                this.g1.n(this, this.Q0.N1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.y;
                if (uRLSpan instanceof ldc) {
                    TLObject tLObject = ((ldc) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        qq4.n(this.g1.w(), -this.g1.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.y;
                if (uRLSpan2 instanceof ldc) {
                    TLObject tLObject2 = ((ldc) uRLSpan2).c;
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
                y01.u(getContext(), url);
            } else {
                this.g1.I(Long.parseLong(url));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z77 z77Var;
        if (i == or7.m1) {
            setSpoilersSuppressed(false);
        } else if (i != or7.l4 && i != or7.K3) {
            if (i == or7.l1) {
                setSpoilersSuppressed(true);
            } else if (i != or7.X2 && i != or7.G3 && i != or7.Y2) {
                if (i == or7.y0) {
                    if (Objects.equals(objArr[0], dgc.h(this.I).c0) && (z77Var = this.Q0) != null) {
                        i0(z77Var, true);
                    }
                } else if (i == or7.c4 && T()) {
                    this.s2 = null;
                    this.W = 0;
                    requestLayout();
                    invalidate();
                }
            } else {
                z77 z77Var2 = this.Q0;
                if (z77Var2 != null) {
                    i0(z77Var2, true);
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

    public final void e0() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
        z77 z77Var = this.Q0;
        TLRPC.MessageAction messageAction = z77Var.k.action;
        tL_premiumGiftOption.amount = messageAction.amount;
        tL_premiumGiftOption.months = messageAction.months;
        tL_premiumGiftOption.currency = messageAction.currency;
        String str = null;
        if (z77Var != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !Y()) {
            str = ((TLRPC.TL_messageActionGiftCode) this.Q0.k.action).slug;
        }
        if (this.g1 != null) {
            gl.d3(new fv0(this, tL_premiumGiftOption, str));
        }
    }

    public final void f0() {
        TLRPC.Message message;
        z77 z77Var = this.Q0;
        if (z77Var != null && (message = z77Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            boolean z = messageAction instanceof TLRPC.TL_messageActionGiftStars;
            sbb sbbVar = this.e0;
            if (z) {
                Context context = getContext();
                TLRPC.Message message2 = this.Q0.k;
                int i = message2.date;
                TLRPC.Peer peer = message2.from_id;
                TLRPC.Peer peer2 = message2.peer_id;
                TLRPC.TL_messageActionGiftStars tL_messageActionGiftStars = (TLRPC.TL_messageActionGiftStars) message2.action;
                atb atbVar = sbbVar.J;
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
                m4b.l1(context, false, 0L, this.I, starsTransaction, atbVar);
            } else if (messageAction instanceof TLRPC.TL_messageActionPrizeStars) {
                Context context2 = getContext();
                TLRPC.Message message3 = this.Q0.k;
                int i2 = message3.date;
                TLRPC.Peer peer3 = message3.from_id;
                TLRPC.Peer peer4 = message3.peer_id;
                TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) message3.action;
                atb atbVar2 = sbbVar.J;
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
                m4b.l1(context2, false, 0L, this.I, starsTransaction2, atbVar2);
            } else if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
                Context context3 = getContext();
                TLRPC.Message message4 = this.Q0.k;
                int i3 = message4.date;
                TLRPC.Peer peer5 = message4.from_id;
                TLRPC.Peer peer6 = message4.peer_id;
                TLRPC.TL_messageActionGiftTon tL_messageActionGiftTon = (TLRPC.TL_messageActionGiftTon) message4.action;
                atb atbVar3 = sbbVar.J;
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
                m4b.l1(context3, false, 0L, this.I, starsTransaction3, atbVar3);
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                if (!((TLRPC.TL_messageActionStarGift) messageAction).forceIn) {
                    xza xzaVar = new xza(getContext(), this.I, z77.B0(this.Q0.k), this.h1, null);
                    xzaVar.g2(this.Q0, null);
                    xzaVar.show();
                }
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                if (((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift.burned) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        et2.u(null, 2131743525, p31.b0(S), 2131624021, 36);
                        return;
                    }
                    return;
                }
                xza xzaVar2 = new xza(getContext(), this.I, z77.B0(this.Q0.k), this.h1, null);
                xzaVar2.g2(this.Q0, null);
                xzaVar2.show();
            } else if (messageAction instanceof TLRPC.TL_messageActionSetChatTheme) {
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        xza xzaVar3 = new xza(getContext(), this.I, 0L, this.h1, null);
                        xzaVar3.h2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                        xzaVar3.show();
                    }
                }
            }
        }
    }

    public final boolean g0(float f, float f2, un1 un1Var) {
        if (T() && !this.Q0.O3() && !this.Q0.k.premiumEffectWasPlayed) {
            float y = getY() + getPaddingTop() + getWalletActionTop();
            if (y >= f && y + gl.M(140.0f) <= f2) {
                iuc iucVar = this.J0;
                t69 t69Var = iucVar.l;
                if (iucVar.i0 && iucVar.j0 == null) {
                    iucVar.i0 = false;
                    iucVar.k0 = un1Var;
                    iucVar.K.e(true, 0.0f);
                    iucVar.M = false;
                    iucVar.N = 0L;
                    iucVar.b();
                    iucVar.g();
                    iucVar.t = 18.0f;
                    iucVar.u.f();
                    t69Var.O(true, 0.0f);
                    t69Var.start();
                    iucVar.H = true;
                    float f3 = iucVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    iucVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    iucVar.j0.setInterpolator(q53.h);
                    iucVar.j0.addUpdateListener(new en1(iucVar, f3, (byte) 8));
                    iucVar.j0.addListener(new reb(iucVar, (byte) 26));
                    iucVar.j0.start();
                    iucVar.a.invalidate();
                    this.Q0.k.premiumEffectWasPlayed = true;
                    vi7.a0(this.I).Z1(z77.B0(this.Q0.k), this.Q0.k);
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
        if (S()) {
            int width = ((int) (getWidth() - (this.I0.T.f + gl.M(8.0f)))) / 2;
            if (this.I0.p) {
                return width;
            }
            return Math.min(this.b1, width);
        } else if (V(this.Q0)) {
            return zo8.g(getWidth(), this.j1, 2, this.k0 / 2);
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
        if (S()) {
            int M = ((int) ((this.I0.T.f + gl.M(8.0f)) + getWidth())) / 2;
            if (this.I0.p) {
                return M;
            }
            return Math.max(this.c1, M);
        } else if (V(this.Q0)) {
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

    public r77 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.R0;
    }

    public ol1 getDelegate() {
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
    public z77 getMessageObject() {
        return this.Q0;
    }

    @Override
    public int getObserverTag() {
        return this.x;
    }

    public ImageReceiver getPhotoImage() {
        return this.J;
    }

    public p99 getReactionsLayout() {
        return this.F0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public ql1 getTransitionParams() {
        return this.x2;
    }

    public float getWalletSlidingOffset() {
        return this.N0;
    }

    public final void h0(int i, boolean z, boolean z2) {
        String u;
        int i2 = this.R0;
        if (i2 != i && i2 / 3600 != i / 3600) {
            if (z) {
                if (i == 2147483646) {
                    u = ue6.M0(2131748238, "MessageScheduledUntilOnline");
                } else {
                    u = ue6.a0("MessageScheduledOn", null, 2131748274, ue6.u(i, false));
                }
            } else {
                u = ue6.u(i, false);
            }
            this.R0 = i;
            CharSequence charSequence = this.S0;
            if (charSequence == null || !TextUtils.equals(u, charSequence)) {
                this.S0 = u;
                this.s2 = null;
                l0(z2);
            }
        }
    }

    public final void i0(defpackage.z77 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl1.i0(z77, boolean):void");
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

    public final void j0(float f, int i) {
        this.x0 = true;
        this.w0 = i;
        this.u0 = f;
        this.v0 = 0.0f;
    }

    public final void k0() {
        if (this.c2 != null && this.d2 && this.Q0 != null) {
            boolean a0 = a0();
            boolean z = this.f2;
            if (a0 != z) {
                this.f2 = !z;
                final z77 z77Var = this.Q0;
                post(new Runnable(this) {
                    public final rl1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        z77 z77Var2 = z77Var;
                        rl1 rl1Var = this.b;
                        switch (b) {
                            case 0:
                                if (rl1Var.Q0 == z77Var2) {
                                    rl1Var.i0(z77Var2, true);
                                    rl1Var.requestLayout();
                                    return;
                                }
                                return;
                            default:
                                if (rl1Var.Q0 == z77Var2) {
                                    rl1Var.i0(z77Var2, true);
                                    rl1Var.requestLayout();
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
            HashMap hashMap = dx7.a;
            int i = tL_messageActionStarGiftOnchainOffer.expires_at;
            int i2 = this.I;
            int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
            int i3 = this.e2;
            if (max <= 0) {
                if (i3 != 0) {
                    this.e2 = 0;
                    this.d2 = dx7.i(i2, this.c2);
                    final z77 z77Var2 = this.Q0;
                    post(new Runnable(this) {
                        public final rl1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            z77 z77Var22 = z77Var2;
                            rl1 rl1Var = this.b;
                            switch (b) {
                                case 0:
                                    if (rl1Var.Q0 == z77Var22) {
                                        rl1Var.i0(z77Var22, true);
                                        rl1Var.requestLayout();
                                        return;
                                    }
                                    return;
                                default:
                                    if (rl1Var.Q0 == z77Var22) {
                                        rl1Var.i0(z77Var22, true);
                                        rl1Var.requestLayout();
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
                this.t1.a(this.t1.c, this.G1, c0(dx7.d(this.c2), this.c2));
            }
            postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
        }
    }

    public final void l0(boolean z) {
        if (getMeasuredWidth() != 0) {
            E(getMeasuredWidth(), this.S0);
            invalidate();
        }
        if (!this.D0) {
            if (z) {
                gl.d3(new kl1(this, (byte) 5));
                return;
            } else {
                requestLayout();
                return;
            }
        }
        w();
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        ol1 ol1Var;
        super.onAttachedToWindow();
        this.j2 = true;
        this.J.I();
        setStarsPaused(false);
        if (this.s && (ol1Var = this.g1) != null && !ol1Var.g()) {
            z = true;
        } else {
            z = false;
        }
        this.s0 = gm.update(0, this, z, this.s0, this.N);
        pl1 pl1Var = this.t1;
        if (pl1Var != null) {
            pl1Var.h = gm.update(0, (View) pl1Var.i, false, pl1Var.h, pl1Var.d);
        }
        int i = this.I;
        or7.f(i).b(this, or7.X2);
        or7.f(i).b(this, or7.Y2);
        or7.f(i).b(this, or7.G3);
        or7.f(i).b(this, or7.y0);
        or7.f(i).b(this, or7.c4);
        or7.e().b(this, or7.l4);
        or7.e().b(this, or7.K3);
        z77 z77Var = this.Q0;
        if (z77Var != null && z77Var.D == 21) {
            i0(z77Var, true);
        }
        zza zzaVar = this.I0;
        if (zzaVar != null) {
            zzaVar.a();
        }
        p99 p99Var = this.F0;
        ArrayList arrayList = p99Var.s;
        p99Var.D = true;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((m99) arrayList.get(i2)).a();
        }
        i3c i3cVar = this.o0;
        if (i3cVar != null) {
            i3cVar.a();
        }
        yjb yjbVar = this.P0;
        if (yjbVar != null) {
            yjbVar.d.M(yjbVar.b);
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
        gm.release(this, this.s0);
        pl1 pl1Var = this.t1;
        if (pl1Var != null) {
            gm.release(pl1Var.i, pl1Var.h);
        }
        or7.f(i).n(this, or7.X2);
        or7.f(i).n(this, or7.Y2);
        or7.f(i).n(this, or7.G3);
        or7.f(i).n(this, or7.y0);
        or7.f(i).n(this, or7.c4);
        or7.e().n(this, or7.l4);
        or7.e().n(this, or7.K3);
        this.e0.g();
        this.x2.a = false;
        zza zzaVar = this.I0;
        if (zzaVar != null) {
            zzaVar.S = false;
            zzaVar.d.K();
            zzaVar.e.b();
            wy4 wy4Var = zzaVar.y;
            wy4Var.d.K();
            gm.release((View) null, wy4Var.q);
            wy4Var.q = null;
        }
        this.F0.p();
        i3c i3cVar = this.o0;
        if (i3cVar != null) {
            i3cVar.b();
        }
        yjb yjbVar = this.P0;
        if (yjbVar != null) {
            yjbVar.d.M(null);
        }
    }

    @Override
    public void onDraw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        CharacterStyle[] characterStyleArr;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        z77 z77Var = this.Q0;
        if (TextUtils.isEmpty(this.S0) && z77Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.s2;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.S0)) {
                charSequence = this.S0;
            } else {
                charSequence = z77Var.v;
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
        huc hucVar;
        RectF rectF = this.p0;
        this.U1.layout((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        iuc iucVar = this.J0;
        if (iucVar == null) {
            hucVar = null;
        } else {
            hucVar = iucVar.m;
        }
        if (hucVar != null) {
            hucVar.layout(0, 0, gl.M(42.0f), gl.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl1.onMeasure(int, int):void");
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean q() {
        ol1 ol1Var = this.g1;
        if (ol1Var != null) {
            return ol1Var.j0(this, this.z0, this.A0);
        }
        return false;
    }

    public void setCustomText(CharSequence charSequence) {
        this.S0 = charSequence;
        if (charSequence != null) {
            l0(false);
        }
    }

    public void setDelegate(ol1 ol1Var) {
        this.g1 = ol1Var;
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

    public void setMessageObject(z77 z77Var) {
        i0(z77Var, false);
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
            U();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        this.K0 = z;
        iuc iucVar = this.J0;
        if (iucVar != null) {
            iucVar.n(z);
        }
        ArrayList arrayList = this.q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mua) obj).invalidateSelf();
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

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl1.w():void");
    }

    public final boolean x(MotionEvent motionEvent) {
        int i;
        int i2;
        tq0 tq0Var;
        e eVar;
        z77 z77Var;
        TLRPC.Message message;
        int i3;
        e eVar2;
        z77 z77Var2;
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
        SpannableStringBuilder T2;
        boolean z2;
        int i6;
        e eVar3;
        ArrayList arrayList = this.Y1;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            float width = (getWidth() - this.j1) / 2.0f;
            float f2 = 4.0f;
            float M = gl.M(4.0f) + gl.M(4.0f) + this.T + this.P + this.f;
            float M2 = (this.j1 - gl.M(4.0f)) / 2.0f;
            int action = motionEvent.getAction();
            atb atbVar = this.h1;
            if (action == 0) {
                this.r2 = -1;
                int i7 = 0;
                while (i7 < arrayList.size()) {
                    hp0 hp0Var = (hp0) arrayList.get(i7);
                    float M3 = ((gl.M(f2) + M2) * i7) + width;
                    RectF rectF = gl.P;
                    rectF.set(M3, M, M3 + M2, hp0Var.f + M);
                    float f3 = x;
                    float f4 = y;
                    if (rectF.contains(f3, f4)) {
                        this.r2 = i7;
                        U();
                        if (hp0Var.s == null) {
                            rf0 Y = etb.Y(etb.v0(etb.ed, atbVar), 6, 6);
                            hp0Var.s = Y;
                            Y.setCallback(this);
                        }
                        hp0Var.s.setHotspot(f3, f4);
                        hp0Var.s.setState(this.q2);
                        hp0Var.c(!hp0Var.m);
                        return true;
                    }
                    i7++;
                    f2 = 4.0f;
                }
                return false;
            } else if (motionEvent.getAction() == 1) {
                if (this.r2 != -1) {
                    playSoundEffect(0);
                    hp0 hp0Var2 = (hp0) arrayList.get(this.r2);
                    rf0 rf0Var = hp0Var2.s;
                    if (rf0Var != null) {
                        rf0Var.setState(StateSet.NOTHING);
                    }
                    hp0Var2.c(false);
                    if (this.g1 != null && !hp0Var2.m && (tq0Var = hp0Var2.j) != null) {
                        if (getMessageObject() != null) {
                            byte b = tq0Var.a;
                            if (b == 5) {
                                ol1 ol1Var = this.g1;
                                if (ol1Var != null) {
                                    eVar3 = ol1Var.w();
                                } else {
                                    eVar3 = null;
                                }
                                if (eVar3 != null && this.Q0 != null) {
                                    ij.s0(eVar3, ue6.M0(2131749644, null), gl.T2(ue6.a0(null, null, 2131749645, bh3.s(z77.B0(this.Q0.k)))), ue6.M0(2131749646, null), true, new xj1(this, eVar3, (byte) 2));
                                }
                            } else if (b == 6) {
                                z77 z77Var3 = this.Q0;
                                if (z77Var3 != null && (message3 = z77Var3.k) != null) {
                                    TLRPC.MessageAction messageAction = message3.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                        TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                                        e Q = LaunchActivity.Q();
                                        Context context2 = getContext();
                                        long B0 = z77.B0(this.Q0.k);
                                        int e1 = this.Q0.e1();
                                        int[] iArr = cz4.C1;
                                        nj n = nj.n(tL_messageActionStarGiftPurchaseOffer.price);
                                        oj ojVar = n.a;
                                        int i8 = this.I;
                                        oj ojVar2 = oj.a;
                                        if (ojVar == ojVar2) {
                                            f = fg7.s1(i8).l4.m.f();
                                        } else {
                                            f = fg7.s1(i8).l4.n.f();
                                        }
                                        nj j2 = nj.j((n.b * f) / 1000, ojVar);
                                        TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(starGift.title);
                                        sb.append(" #");
                                        String m = rw6.m(starGift.num, ',', sb);
                                        if (B0 >= 0) {
                                            j = 0;
                                            M0 = fg7.s1(i8).X1(Long.valueOf(B0));
                                        } else {
                                            j = 0;
                                            M0 = fg7.s1(i8).M0(Long.valueOf(-B0));
                                        }
                                        String d = n.d();
                                        String d2 = j2.d();
                                        if (ojVar == oj.b) {
                                            str = m;
                                            context = context2;
                                            z = true;
                                        } else {
                                            str = m;
                                            context = context2;
                                            z = false;
                                        }
                                        LinearLayout i9 = nm9.i(context, 1);
                                        i9.addView(new yya(context, starGift, M0), vxe.t(-1, -2, 48, 0, -4, 0, 0));
                                        TextView textView = new TextView(context);
                                        cub.X(textView, etb.j5, atbVar);
                                        textView.setTextSize(1, 16.0f);
                                        if (ojVar == ojVar2) {
                                            a0 = ue6.a0(null, null, 2131749622, d, bh3.s(B0), str, d2);
                                        } else {
                                            a0 = ue6.a0(null, null, 2131749621, d, bh3.s(B0), str, d2);
                                        }
                                        textView.setText(gl.T2(a0));
                                        i9.addView(textView, vxe.t(-1, -2, 48, 24, 4, 24, 4));
                                        FrameLayout frameLayout = new FrameLayout(context);
                                        frameLayout.setClipChildren(false);
                                        frameLayout.setClipToPadding(false);
                                        lob lobVar = new lob(context, atbVar);
                                        frameLayout.addView(lobVar, vxe.e(-1, -1, 119));
                                        xza.U0(lobVar, j2b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                                        xza.U0(lobVar, j2b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                        xza.U0(lobVar, j2b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                                        i9.addView(frameLayout, vxe.t(-1, -2, 48, 23, 16, 23, 4));
                                        nj k = nj.k(starGift.value_usd_amount / Math.pow(10.0d, ni0.h().g("USD")), ojVar);
                                        if (k.c() > 0.0d && starGift.value_usd_amount > j) {
                                            if (k.b >= j2.b) {
                                                int round = (int) Math.round((1.0d - (j2.c() / k.c())) * 100.0d);
                                                T2 = gl.T2(ue6.a0(null, null, 2131749671, pp1.n(round, "%"), starGift.title));
                                                if (round > 10) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                i5 = 1;
                                            } else {
                                                i5 = 1;
                                                T2 = gl.T2(ue6.a0(null, null, 2131749674, pp1.n((int) Math.round(((j2.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                                z2 = false;
                                            }
                                            TextView textView2 = new TextView(context);
                                            textView2.setTextSize(i5, 13.0f);
                                            textView2.setGravity(17);
                                            textView2.setText(T2);
                                            if (z2) {
                                                i6 = etb.p7;
                                            } else {
                                                i6 = etb.y6;
                                            }
                                            cub.X(textView2, i6, atbVar);
                                            i9.addView(textView2, vxe.t(-1, -2, 49, 40, 12, 40, 9));
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
                                        alertDialog$Builder.n(i9);
                                        alertDialog$Builder.j(m4b.V0(ue6.a0(null, null, 2131749639, d2), z), new et3(e1, i8, Q));
                                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                        alertDialog$Builder.a.show();
                                    }
                                }
                            } else {
                                int i10 = 2131745092;
                                if (b == 7) {
                                    ol1 ol1Var2 = this.g1;
                                    if (ol1Var2 != null) {
                                        eVar2 = ol1Var2.w();
                                    } else {
                                        eVar2 = null;
                                    }
                                    if (eVar2 != null && (z77Var2 = this.Q0) != null && (message2 = z77Var2.k) != null) {
                                        TLRPC.MessageAction messageAction2 = message2.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i10 = 2131745103;
                                            }
                                            String M02 = ue6.M0(i10, null);
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i4 = 2131745104;
                                            } else {
                                                i4 = 2131745093;
                                            }
                                            ij.s0(eVar2, M02, ue6.M0(i4, null), ue6.M0(2131745109, null), false, new Runnable(this) {
                                                public final rl1 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r3;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                                    rl1 rl1Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            fg7.s1(rl1Var.I).r5(z77.B0(rl1Var.Q0.k), rl1Var.Q0.e1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                            return;
                                                        default:
                                                            fg7.s1(rl1Var.I).r5(z77.B0(rl1Var.Q0.k), rl1Var.Q0.e1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                            return;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                } else if (b == 8) {
                                    ol1 ol1Var3 = this.g1;
                                    if (ol1Var3 != null) {
                                        eVar = ol1Var3.w();
                                    } else {
                                        eVar = null;
                                    }
                                    if (eVar != null && (z77Var = this.Q0) != null && (message = z77Var.k) != null) {
                                        TLRPC.MessageAction messageAction3 = message.action;
                                        if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i10 = 2131745103;
                                            }
                                            String M03 = ue6.M0(i10, null);
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i3 = 2131745102;
                                            } else {
                                                i3 = 2131745091;
                                            }
                                            ij.s0(eVar, M03, ue6.M0(i3, null), ue6.M0(2131745109, null), false, new Runnable(this) {
                                                public final rl1 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r3;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                                    rl1 rl1Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            fg7.s1(rl1Var.I).r5(z77.B0(rl1Var.Q0.k), rl1Var.Q0.e1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                            return;
                                                        default:
                                                            fg7.s1(rl1Var.I).r5(z77.B0(rl1Var.Q0.k), rl1Var.Q0.e1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
                    U();
                    return false;
                }
                return false;
            } else if (motionEvent.getAction() == 3 && (i = this.r2) != -1) {
                hp0 hp0Var3 = (hp0) arrayList.get(i);
                rf0 rf0Var2 = hp0Var3.s;
                if (rf0Var2 != null) {
                    rf0Var2.setState(StateSet.NOTHING);
                }
                hp0Var3.c(false);
                this.r2 = -1;
                U();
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
        p99 p99Var = this.F0;
        if (!p99Var.H) {
            return false;
        }
        float y = getY() + p99Var.c;
        if (y <= f || (y + p99Var.m) - gl.M(16.0f) >= i) {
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

    public rl1(Context context) {
        this(null, context, false);
    }
}
