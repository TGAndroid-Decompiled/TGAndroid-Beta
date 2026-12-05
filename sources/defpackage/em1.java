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
public class em1 extends hg0 implements ms3, nt7, so5 {
    public static final HashMap y2;
    public float A0;
    public TextPaint A1;
    public float B0;
    public StaticLayout B1;
    public float C0;
    public float C1;
    public boolean D0;
    public StaticLayout D1;
    public swa E;
    public boolean E0;
    public float E1;
    public boolean F;
    public final ob9 F0;
    public final TextPaint F1;
    public boolean G;
    public float G0;
    public final TextPaint G1;
    public boolean H;
    public float H0;
    public final TextPaint H1;
    public final int I;
    public f2b I0;
    public TLRPC.Document I1;
    public final ImageReceiver J;
    public twc J0;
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
    public emb P0;
    public boolean P1;
    public StaticLayout Q;
    public e97 Q0;
    public ColorMatrixColorFilter Q1;
    public int R;
    public int R0;
    public CornerPathEffect R1;
    public int S;
    public CharSequence S0;
    private Path S1;
    public int T;
    public h15 T0;
    public asb T1;
    public int U;
    public int U0;
    public final View U1;
    public int V;
    public int V0;
    private Path V1;
    public int W;
    public Paint W0;
    public final j2b W1;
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
    public final aeb e0;
    public boolean e1;
    public int e2;
    public int f;
    public boolean f0;
    public boolean f1;
    public boolean f2;
    public boolean g0;
    public bm1 g1;
    public n15 g2;
    public int h;
    public boolean h0;
    public final hvb h1;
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
    public asb m1;
    private final Path m2;
    public final u51 n;
    public boolean n0;
    public StaticLayout n1;
    public final float[] n2;
    public p5c o0;
    public boolean o1;
    public final float[] o2;
    public final RectF p0;
    public boolean p1;
    private final Path p2;
    public final ArrayList q0;
    public int q1;
    public final int[] q2;
    public gf6 r;
    public final Stack r0;
    public final um r1;
    public int r2;
    public final boolean s;
    public lm s0;
    public oo3 s1;
    public SpannableStringBuilder s2;
    public TextPaint t0;
    public cm1 t1;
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
    public asb x1;
    public final dm1 x2;
    public URLSpan y;
    public lr5 y0;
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

    public em1(hvb hvbVar, Context context, boolean z) {
        super(context);
        this.n = new u51(this);
        int i = nic.t0;
        this.I = i;
        aeb aebVar = new aeb(null, false);
        this.e0 = aebVar;
        this.n0 = true;
        this.p0 = new RectF();
        this.q0 = new ArrayList();
        this.r0 = new Stack();
        this.F0 = new ob9(this);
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
        this.r1 = new um(this, 0L, 320L, j63.h);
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
        this.x2 = new dm1(this);
        aebVar.a = false;
        this.s = z;
        this.h1 = hvbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J = imageReceiver;
        imageReceiver.q0(pl.u / 2);
        this.M = new pc0((hvb) null);
        this.x = os3.q(i).k();
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        View view = new View(context);
        this.U1 = view;
        view.setBackground(lvb.f0(lvb.p1(0.1f, -16777216), 7, pl.M(16.0f)));
        view.setVisibility(8);
        addView(view);
        j2b j2bVar = new j2b(10);
        this.W1 = j2bVar;
        j2bVar.N = 100;
        j2bVar.I = false;
        j2bVar.L = true;
        j2bVar.G = false;
        j2bVar.J = true;
        j2bVar.H = true;
        j2bVar.r = (byte) 1;
        j2bVar.w = 0.98f;
        j2bVar.v = 0.98f;
        j2bVar.u = 0.98f;
        j2bVar.g = false;
        j2bVar.o = 0.0f;
        j2bVar.x = (short) 750;
        j2bVar.y = (short) 750;
        j2bVar.c();
    }

    public static SpannableStringBuilder E(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pl.H2(str, false, pl.M(6.0f), -pl.M(1.3f), 0.8f, 2131231201));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new kh3(pl.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            wl1.j();
            spannableStringBuilder.setSpan(wl1.g(pl.M(12.0f)), 0, spannableStringBuilder.length(), 33);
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
        return pl.M(11.0f) + this.T + this.P;
    }

    private void setStarsPaused(boolean z) {
        j2b j2bVar = this.W1;
        boolean z2 = j2bVar.g;
        ArrayList arrayList = j2bVar.n;
        if (z == z2) {
            return;
        }
        j2bVar.g = z;
        if (z) {
            j2bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            i2b i2bVar = (i2b) arrayList.get(i);
            i2bVar.a = (System.currentTimeMillis() - j2bVar.Q) + i2bVar.a;
        }
        invalidate();
    }

    public final void B(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        ?? r4;
        int i3;
        int a;
        CharSequence charSequence4 = charSequence2;
        int M = i2 - pl.M(16.0f);
        e97 e97Var = this.Q0;
        if (e97Var != null && e97Var.D == 30) {
            M -= pl.M(16.0f);
        }
        int i4 = M;
        if (charSequence != null) {
            e97 e97Var2 = this.Q0;
            TextPaint textPaint = this.F1;
            if (e97Var2 != null && e97Var2.D == 30) {
                textPaint.setTextSize(pl.M(14.0f));
            } else {
                textPaint.setTextSize(pl.M(16.0f));
            }
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new ofc(pl.o()), 0, valueOf.length(), 33);
            r4 = 0;
            this.k1 = new StaticLayout(valueOf, textPaint, i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            r4 = 0;
            this.k1 = null;
        }
        this.n1 = null;
        if (spannableStringBuilder != null) {
            asb asbVar = new asb(spannableStringBuilder, 10.0f, null);
            this.m1 = asbVar;
            asbVar.a.linkColor = -1;
        } else {
            this.m1 = null;
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        TextPaint textPaint2 = this.G1;
        if (tL_messageActionStarGiftOnchainOffer != null) {
            textPaint2.setTextSize(P("paintChatActionText").getTextSize());
        } else {
            e97 e97Var3 = this.Q0;
            if (e97Var3 != null) {
                if (e97Var3.D == 35) {
                    textPaint2.setTextSize(pl.M(14.3f));
                } else if (X() || (i3 = this.Q0.D) == 30 || i3 == 18 || i3 == 31 || i3 == 37 || i3 == 33) {
                    textPaint2.setTextSize(pl.M(13.0f));
                }
            }
            textPaint2.setTextSize(pl.M(15.0f));
        }
        int M2 = i4 - pl.M(12.0f);
        e97 e97Var4 = this.Q0;
        if (e97Var4 != null && e97Var4.D == 22 && e97.B0(e97Var4.k) >= 0 && (a = ok5.a(charSequence4, textPaint2)) < M2 && a > M2 / 5.0f) {
            M2 = a;
        }
        cm1 cm1Var = this.t1;
        if (charSequence4 == null) {
            if (cm1Var != null) {
                pm.release(cm1Var.i, cm1Var.h);
                this.t1 = null;
            }
            this.p1 = r4;
        } else {
            if (cm1Var == null) {
                this.t1 = new cm1(this);
            }
            try {
                charSequence4 = ux3.m(charSequence4, textPaint2.getFontMetricsInt(), r4, null, r4);
            } catch (Exception unused) {
            }
            this.t1.a(M2, textPaint2, charSequence4);
            if (z && this.t1.d.getLineCount() > 3) {
                this.p1 = !this.o1;
                this.q1 = this.t1.d.getLineBottom(2);
                this.x1 = new asb(ag6.M0(2131750216, null), textPaint2.getTextSize() / pl.p, pl.o());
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
                cm1 cm1Var2 = this.t1;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(r4, lineEnd);
                }
                cm1Var2.a(M2, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new ofc(pl.o()), r4, valueOf2.length(), 33);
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
                this.R1 = new CornerPathEffect(pl.M(5.0f));
            }
            if (this.S1 == null) {
                Path path = new Path();
                this.S1 = path;
                n15.d(path, 1.35f, r4);
            }
            asb asbVar2 = new asb(str, i, pl.o());
            this.T1 = asbVar2;
            asbVar2.p = pl.M(62.0f);
            return;
        }
        this.S1 = null;
        this.T1 = null;
    }

    public final void D(int r21, java.lang.CharSequence r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em1.D(int, java.lang.CharSequence):void");
    }

    public final void F(Canvas canvas, boolean z) {
        em1 em1Var;
        Paint paint;
        Paint paint2;
        hvb hvbVar;
        float f;
        float f2;
        float f3;
        float f4;
        hvb hvbVar2;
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
        cm1 cm1Var;
        int i4;
        float M;
        twc twcVar;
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
        em1 em1Var2 = this;
        if (em1Var2.s) {
            if (!em1Var2.R() || z) {
                if (!em1Var2.R() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        Paint P = em1Var2.P("paintChatActionBackground");
        Paint P2 = em1Var2.P("paintChatActionBackgroundDarken");
        em1Var2.t0 = (TextPaint) em1Var2.P("paintChatActionText");
        int i19 = em1Var2.U0;
        hvb hvbVar3 = em1Var2.h1;
        if (i19 >= 0) {
            int v0 = lvb.v0(i19, hvbVar3);
            if (em1Var2.W0 == null) {
                Paint paint6 = new Paint(1);
                em1Var2.W0 = paint6;
                paint6.setColor(v0);
                TextPaint textPaint = new TextPaint(1);
                em1Var2.X0 = textPaint;
                textPaint.setTypeface(pl.o());
                em1Var2.X0.setTextSize(pl.M(Math.max(16, tla.R0) - 2));
                em1Var2.X0.setColor(lvb.v0(em1Var2.V0, hvbVar3));
            }
            P = em1Var2.W0;
            em1Var2.t0 = em1Var2.X0;
        }
        if (em1Var2.e1) {
            em1Var2.e1 = false;
            em1Var2.b1 = em1Var2.getWidth();
            em1Var2.c1 = 0;
            Path path = em1Var2.a1;
            StaticLayout staticLayout2 = em1Var2.N;
            int measuredWidth = em1Var2.getMeasuredWidth() / 2;
            int M3 = pl.M(4.0f);
            f2 = 6.0f;
            ArrayList arrayList3 = em1Var2.Y0;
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
                hvb hvbVar4 = hvbVar3;
                int ceil = (int) Math.ceil(staticLayout2.getLineWidth(i20));
                if (i20 != 0 && (i18 = i21 - ceil) > 0) {
                    i16 = ceil;
                    if (i18 <= (M4 * 1.5f) + M5) {
                        i17 = i21;
                        i20 = tg4.g(i17, i20, 1, arrayList3);
                        i21 = i17;
                        hvbVar3 = hvbVar4;
                    }
                } else {
                    i16 = ceil;
                }
                i17 = i16;
                i20 = tg4.g(i17, i20, 1, arrayList3);
                i21 = i17;
                hvbVar3 = hvbVar4;
            }
            hvbVar = hvbVar3;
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
            ArrayList arrayList4 = em1Var2.Z0;
            arrayList4.clear();
            path.reset();
            float f10 = measuredWidth;
            path.moveTo(f10, M3);
            int i25 = i21;
            int i26 = 0;
            int i27 = 0;
            while (true) {
                rectF2 = em1Var2.d1;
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
                    i30 = pl.M(3.0f) + i30;
                }
                if (i27 == i29 || intValue2 > i11) {
                    i30 = pl.M(3.0f) + i30;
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
                        x();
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
                    x();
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
                        x();
                        path.arcTo(rectF2, 180.0f, -90.0f);
                    }
                } else {
                    rectF2.set((f9 - M6) - M4, M3 - (M4 << 1), f9 + i24, M3);
                    x();
                    path.arcTo(rectF2, 0.0f, 90.0f);
                }
                i27++;
                em1Var2 = this;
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
                        x();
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
                    x();
                    path.arcTo(rectF2, 90.0f, 90.0f);
                }
                M3 -= ((Integer) arrayList4.get(i32)).intValue();
                if (i32 != 0 && intValue3 <= i5) {
                    if (intValue3 < i5) {
                        float f16 = f14 - i24;
                        rectF2.set(f16 - (i7 << 1), M3, f16, i9 + M3);
                        x();
                        path.arcTo(rectF2, 0.0f, -90.0f);
                    }
                } else {
                    rectF2.set(f14 - i24, M3, f14 + M6 + M4, (M4 << 1) + M3);
                    x();
                    path.arcTo(rectF2, 180.0f, 90.0f);
                }
                i32--;
                i31 = i8;
            }
            path.close();
            int measuredWidth2 = getMeasuredWidth() / 2;
            if (W() && !X()) {
                float f17 = measuredWidth2;
                em1Var = this;
                rectF2.left = (f17 - (em1Var.O / 2.0f)) - pl.M(17.0f);
                rectF2.top = M3;
                rectF2.right = (em1Var.O / 2.0f) + f17 + pl.M(17.0f);
                rectF2.bottom = pl.M(28.0f) + M3 + em1Var.P + em1Var.R;
                em1Var.a1.reset();
                em1Var.a1.addRoundRect(rectF2, pl.M(15.0f), pl.M(15.0f), Path.Direction.CW);
                em1Var.a1.close();
            } else {
                em1Var = this;
            }
        } else {
            em1Var = em1Var2;
            paint = P;
            paint2 = P2;
            hvbVar = hvbVar3;
            f = 4.0f;
            f2 = 6.0f;
            f3 = 8.0f;
            f4 = 2.0f;
        }
        if (!em1Var.x0) {
            em1Var.w0 = ((ViewGroup) em1Var.getParent()).getMeasuredHeight();
        }
        if (hvbVar != null) {
            hvbVar2 = hvbVar;
            hvbVar2.c(em1Var.v0, em1Var.u0 + pl.M(f), em1Var.getMeasuredWidth(), em1Var.w0);
        } else {
            hvbVar2 = hvbVar;
            lvb.q(em1Var.v0, em1Var.u0 + pl.M(f), em1Var.getMeasuredWidth(), em1Var.w0);
        }
        boolean z2 = em1Var instanceof es1;
        if (z2 && !lvb.g1(hvbVar2)) {
            f5 = 0.75f;
        } else {
            f5 = 1.0f;
        }
        if (z && (em1Var.getAlpha() != 1.0f || z2)) {
            i = paint.getAlpha();
            i2 = paint2.getAlpha();
            paint4 = paint;
            paint4.setAlpha((int) (em1Var.getAlpha() * i * f5));
            paint3 = paint2;
            paint3.setAlpha((int) (em1Var.getAlpha() * i2 * f5));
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
        e97 e97Var = em1Var.Q0;
        Paint paint8 = em1Var.i2;
        if (e97Var != null && e97Var.j2) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawPath(em1Var.a1, paint4);
            if (em1Var.R() && paint3.getAlpha() > 0) {
                canvas2.drawPath(em1Var.a1, paint3);
            }
            if (em1Var.h2 > 0.0f) {
                int alpha = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (em1Var.getAlpha() * alpha));
                }
                canvas2.drawPath(em1Var.a1, paint8);
                paint8.setAlpha(alpha);
            }
        }
        if (em1Var.T()) {
            int width = em1Var.getWidth();
            em1Var.J0.getClass();
            float M8 = (width - pl.M(206.0f)) / f4;
            float walletActionTop = em1Var.getWalletActionTop();
            em1Var.J0.getClass();
            float M9 = pl.M(206.0f) + M8;
            if (em1Var.J0.q0 == null) {
                M2 = pl.M(140.0f);
                f6 = 140.0f;
                f7 = 20.0f;
            } else {
                f6 = 140.0f;
                f7 = 20.0f;
                M2 = pl.M(150.0f) + ((int) Math.ceil(twcVar.q0.h()));
            }
            RectF rectF3 = em1Var.O0;
            rectF3.set(M8, walletActionTop, M9, M2 + walletActionTop);
            canvas2.save();
            em1Var.J0.c(canvas2, M8, walletActionTop);
            canvas2.drawRoundRect(rectF3, pl.M(f7), pl.M(f7), paint4);
            if (em1Var.R() && paint3.getAlpha() > 0) {
                canvas2.drawRoundRect(rectF3, pl.M(f7), pl.M(f7), paint3);
            }
            f8 = 0.0f;
            if (em1Var.h2 > 0.0f) {
                int alpha2 = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (em1Var.getAlpha() * alpha2));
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
        e97 e97Var2 = em1Var.Q0;
        if (em1Var.S()) {
            float M10 = em1Var.I0.T.f + pl.M(f3);
            float width2 = (em1Var.getWidth() - M10) / f4;
            if (em1Var.I0.p) {
                M = f8;
            } else {
                M = pl.M(12.0f) + em1Var.T + em1Var.P;
            }
            RectF rectF4 = pl.P;
            rectF4.set(width2, M, M10 + width2, em1Var.I0.P + M + pl.M(f3));
            RectF rectF5 = em1Var.N1;
            if (rectF5 == null) {
                rectF5 = new RectF();
                em1Var.N1 = rectF5;
            }
            rectF5.set(rectF4);
            canvas2.drawRoundRect(em1Var.N1, pl.M(16.0f), pl.M(16.0f), paint4);
            if (em1Var.R()) {
                canvas2.drawRoundRect(em1Var.N1, pl.M(16.0f), pl.M(16.0f), paint3);
            }
        } else if (em1Var.P0 != null) {
            float M11 = pl.M(174.0f);
            emb embVar = em1Var.P0;
            embVar.getClass();
            int M12 = pl.M(f6) + ((int) embVar.f.h());
            if (embVar.i) {
                i4 = pl.M(40.0f);
            } else {
                i4 = 0;
            }
            float f18 = M12 + i4;
            float width3 = (em1Var.getWidth() - M11) / f4;
            RectF rectF6 = em1Var.N1;
            if (rectF6 == null) {
                rectF6 = new RectF();
                em1Var.N1 = rectF6;
            }
            rectF6.set(width3, pl.M(f), M11 + width3, pl.M(f) + f18);
            canvas2.drawRoundRect(em1Var.N1, pl.M(16.0f), pl.M(16.0f), paint4);
            if (em1Var.R()) {
                canvas2.drawRoundRect(em1Var.N1, pl.M(16.0f), pl.M(16.0f), paint3);
            }
        } else if (em1Var.V(e97Var2)) {
            float width4 = (em1Var.getWidth() - em1Var.j1) / f4;
            float f19 = em1Var.T + em1Var.P;
            if (em1Var.X()) {
                float M13 = f19 + pl.M(f);
                rectF = pl.P;
                rectF.set(width4, M13, em1Var.j1 + width4, em1Var.f + M13);
            } else {
                float M14 = f19 + pl.M(12.0f);
                rectF = pl.P;
                float f20 = em1Var.j1;
                rectF.set(width4, M14, width4 + f20, f20 + M14 + em1Var.L1);
            }
            if (e97Var2 != null && e97Var2.D == 18 && !em1Var.p1 && (cm1Var = em1Var.t1) != null && em1Var.q1 > 0) {
                rectF.bottom = wx6.B(1.0f, em1Var.r1.c, cm1Var.d.getHeight() - em1Var.q1, rectF.bottom);
            }
            RectF rectF7 = em1Var.N1;
            if (rectF7 == null) {
                rectF7 = new RectF();
                em1Var.N1 = rectF7;
            }
            rectF7.set(rectF);
            if (e97Var2 != null && (((i3 = e97Var2.D) == 33 || i3 == 35) && em1Var.Z1 != null)) {
                float[] fArr = em1Var.n2;
                Arrays.fill(fArr, pl.M(16.0f));
                float M15 = pl.M(f2);
                fArr[7] = M15;
                fArr[6] = M15;
                fArr[5] = M15;
                fArr[4] = M15;
                em1Var.m2.rewind();
                em1Var.m2.addRoundRect(em1Var.N1, fArr, Path.Direction.CW);
                canvas2.drawPath(em1Var.m2, paint4);
                if (em1Var.R()) {
                    canvas2.drawPath(em1Var.m2, paint3);
                }
            } else {
                canvas2.drawRoundRect(em1Var.N1, pl.M(f7), pl.M(f7), paint4);
                if (em1Var.R()) {
                    canvas2.drawRoundRect(em1Var.N1, pl.M(f7), pl.M(f7), paint3);
                }
            }
        }
        if (i >= 0) {
            paint4.setAlpha(i);
            paint3.setAlpha(i2);
        }
    }

    public final void G(Canvas canvas) {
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

    public final void H(Canvas canvas) {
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
            colorFilter = M(staticLayout.getPaint().getColor());
        } else {
            colorFilter = null;
        }
        pm.drawAnimatedEmojis(canvas2, staticLayout, lmVar, 0.0f, this.q0, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
        canvas2.restore();
        float f5 = 4.0f;
        if (S()) {
            canvas2.save();
            f2b f2bVar = this.I0;
            float width = (getWidth() - f2bVar.T.f) / 2.0f;
            if (f2bVar.p) {
                M = pl.M(4.0f);
            } else {
                M = pl.M(16.0f) + this.T + this.P;
            }
            canvas2.translate(width, M);
            this.I0.c(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
        p5c p5cVar = this.o0;
        hvb hvbVar = this.h1;
        if (p5cVar != null) {
            float alpha = getAlpha();
            if (hvbVar != null) {
                hvbVar.c(this.v0, this.u0 + 0.0f, getMeasuredWidth(), this.w0);
            } else {
                lvb.q(this.v0, this.u0 + 0.0f, getMeasuredWidth(), this.w0);
            }
            this.o0.c(canvas, getWidth(), this.k0, 0.0f, 1.0f, alpha, this.n0);
            canvas2 = canvas;
        }
        ArrayList arrayList = this.Y1;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (hvbVar != null) {
                hvbVar.c(this.v0, this.u0 + pl.M(4.0f), getMeasuredWidth(), this.w0);
            } else {
                lvb.q(this.v0, this.u0 + pl.M(4.0f), getMeasuredWidth(), this.w0);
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
                Arrays.fill(fArr, pl.M(Math.min(6.75f, tla.T0)));
                if ((up0Var.g & 9) == 9) {
                    float M5 = pl.M(tla.T0);
                    fArr[7] = M5;
                    fArr[6] = M5;
                }
                if ((up0Var.g & 10) == 10) {
                    float M6 = pl.M(tla.T0);
                    fArr[5] = M6;
                    fArr[4] = M6;
                }
                this.p2.rewind();
                this.p2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas2.drawPath(this.p2, P("paintChatActionBackground"));
                if (R()) {
                    canvas2.drawPath(this.p2, lvb.h2);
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
                float y = cq1.y(M3 - (j + i2), f7, f4, M4);
                Drawable drawable = up0Var.t;
                if (drawable != null) {
                    int i6 = (int) y;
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
                    y += f7;
                } else {
                    f2 = f4;
                }
                up0Var.h.p = Math.max(1, (((int) M3) - pl.M(15.0f)) - i);
                asb asbVar = up0Var.h;
                float M7 = (pl.M(40.0f) / f2) + M2;
                if (up0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                asbVar.f(canvas2, y, M7, f3);
                canvas2.restore();
                canvas2.restore();
                i4++;
                f5 = f;
                f4 = f2;
            }
        }
    }

    public final void I(Canvas canvas, boolean z) {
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
            hvb hvbVar = this.h1;
            if (hvbVar != null) {
                hvbVar.c(this.v0, this.u0 + pl.M(4.0f), getMeasuredWidth(), this.w0);
            } else {
                lvb.q(this.v0, this.u0 + pl.M(4.0f), getMeasuredWidth(), this.w0);
            }
            e97 e97Var = this.Q0;
            if (e97Var != null && e97Var.P5()) {
                ob9 ob9Var = this.F0;
                ob9Var.getClass();
                ob9Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                dm1 dm1Var = this.x2;
                if (dm1Var.b) {
                    f2 = dm1Var.c;
                }
                ob9Var.d(canvas2, f2, num);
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

    public final int N(e97 e97Var) {
        int i;
        int i2 = this.i1;
        int i3 = e97Var.D;
        if (i3 == 37) {
            i2 = pl.M(52.0f);
        } else if (i3 == 21 || X()) {
            i2 = pl.M(78.0f);
        }
        if (!W() && (i = e97Var.D) != 34 && i != 35) {
            return i2;
        }
        return 0;
    }

    @Override
    public final void O(String str) {
        TLRPC.PhotoSize photoSize;
        e97 e97Var = this.Q0;
        if (e97Var != null && e97Var.D == 11) {
            int size = e97Var.p0.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    photoSize = (TLRPC.PhotoSize) e97Var.p0.get(i);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                    i++;
                } else {
                    photoSize = null;
                    break;
                }
            }
            this.J.Z(this.y0, "g", lr5.f(photoSize, e97Var.n0), "50_50_b", this.M, 0L, null, e97Var, 1);
            os3.q(this.I).v(this);
        }
    }

    public Paint P(String str) {
        Paint paint;
        hvb hvbVar = this.h1;
        if (hvbVar != null) {
            paint = hvbVar.e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return lvb.T0(str);
    }

    public final float Q(e97 e97Var) {
        kh7 s1;
        String str;
        if (e97Var != null) {
            try {
                if (e97Var.D == 22 && (str = (s1 = kh7.s1(this.I)).L2) != null && TextUtils.equals(e97Var.k.action.wallpaper.uploadingImage, str)) {
                    return s1.M2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                ef4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean R() {
        if (this.W0 == null) {
            hvb hvbVar = this.h1;
            if (hvbVar != null) {
                if (hvbVar.h()) {
                    return true;
                }
                return false;
            } else if (lvb.b1()) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final boolean S() {
        f2b f2bVar = this.I0;
        if (f2bVar != null && f2bVar.Q != null) {
            return true;
        }
        return false;
    }

    public final boolean T() {
        TLRPC.Message message;
        e97 e97Var = this.Q0;
        if (e97Var != null && (message = e97Var.k) != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return true;
        }
        return false;
    }

    public final void U() {
        bm1 bm1Var = this.g1;
        if (bm1Var != null && bm1Var.g()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean V(e97 e97Var) {
        if (e97Var != null) {
            int i = e97Var.D;
            if (i == 30 || i == 18 || i == 25 || X()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean W() {
        TLRPC.Message message;
        e97 e97Var = this.Q0;
        if (e97Var != null && (message = e97Var.k) != null && (message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) {
            return true;
        }
        return false;
    }

    public final boolean X() {
        e97 e97Var;
        int i;
        if (!S() && this.P0 == null && (i = (e97Var = this.Q0).D) != 31 && i != 37 && i != 33 && i != 35 && i != 34 && i != 21 && i != 22 && !e97Var.z4()) {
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
        e97 e97Var = this.Q0;
        if (e97Var != null) {
            TLRPC.Message message = e97Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
                return bjc.D(kh7.s1(this.I).X1(Long.valueOf(this.Q0.k.from_id.user_id)));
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
            Long l = (Long) cz7.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !cz7.b.contains(Long.valueOf(j))) {
                int i = this.I;
                if (cz7.k(i, j) || cz7.m(i, j)) {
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
        bm1 bm1Var = this.g1;
        if (bm1Var != null) {
            bm1Var.y(this, reactionCount, z, f, f2);
        }
    }

    public final CharSequence c0(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = cz7.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = ag6.M0(2131749512, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = ag6.M0(2131749511, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = ag6.M0(2131749516, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.I).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? ag6.M0(2131749514, null) : max == 0 ? ag6.M0(2131749513, null) : pl.U2(ag6.a0(null, null, 2131749550, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
                this.g1.m(this, this.Q0.O1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.y;
                if (uRLSpan instanceof vfc) {
                    TLObject tLObject = ((vfc) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        tr4.n(this.g1.w(), -this.g1.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.y;
                if (uRLSpan2 instanceof vfc) {
                    TLObject tLObject2 = ((vfc) uRLSpan2).c;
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

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e97 e97Var;
        if (i == rt7.o1) {
            setSpoilersSuppressed(false);
        } else if (i != rt7.n4 && i != rt7.M3) {
            if (i == rt7.n1) {
                setSpoilersSuppressed(true);
            } else if (i != rt7.Z2 && i != rt7.I3 && i != rt7.a3) {
                if (i == rt7.A0) {
                    if (Objects.equals(objArr[0], nic.h(this.I).c0) && (e97Var = this.Q0) != null) {
                        i0(e97Var, true);
                    }
                } else if (i == rt7.e4 && T()) {
                    this.s2 = null;
                    this.W = 0;
                    requestLayout();
                    invalidate();
                }
            } else {
                e97 e97Var2 = this.Q0;
                if (e97Var2 != null) {
                    i0(e97Var2, true);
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
        e97 e97Var = this.Q0;
        TLRPC.MessageAction messageAction = e97Var.k.action;
        tL_premiumGiftOption.amount = messageAction.amount;
        tL_premiumGiftOption.months = messageAction.months;
        tL_premiumGiftOption.currency = messageAction.currency;
        String str = null;
        if (e97Var != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !Y()) {
            str = ((TLRPC.TL_messageActionGiftCode) this.Q0.k.action).slug;
        }
        if (this.g1 != null) {
            pl.e3(new sv0(this, tL_premiumGiftOption, str));
        }
    }

    public final void f0() {
        TLRPC.Message message;
        e97 e97Var = this.Q0;
        if (e97Var != null && (message = e97Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            boolean z = messageAction instanceof TLRPC.TL_messageActionGiftStars;
            aeb aebVar = this.e0;
            if (z) {
                Context context = getContext();
                TLRPC.Message message2 = this.Q0.k;
                int i = message2.date;
                TLRPC.Peer peer = message2.from_id;
                TLRPC.Peer peer2 = message2.peer_id;
                TLRPC.TL_messageActionGiftStars tL_messageActionGiftStars = (TLRPC.TL_messageActionGiftStars) message2.action;
                hvb hvbVar = aebVar.J;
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
                t6b.l1(context, false, 0L, this.I, starsTransaction, hvbVar);
            } else if (messageAction instanceof TLRPC.TL_messageActionPrizeStars) {
                Context context2 = getContext();
                TLRPC.Message message3 = this.Q0.k;
                int i2 = message3.date;
                TLRPC.Peer peer3 = message3.from_id;
                TLRPC.Peer peer4 = message3.peer_id;
                TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) message3.action;
                hvb hvbVar2 = aebVar.J;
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
                t6b.l1(context2, false, 0L, this.I, starsTransaction2, hvbVar2);
            } else if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
                Context context3 = getContext();
                TLRPC.Message message4 = this.Q0.k;
                int i3 = message4.date;
                TLRPC.Peer peer5 = message4.from_id;
                TLRPC.Peer peer6 = message4.peer_id;
                TLRPC.TL_messageActionGiftTon tL_messageActionGiftTon = (TLRPC.TL_messageActionGiftTon) message4.action;
                hvb hvbVar3 = aebVar.J;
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
                t6b.l1(context3, false, 0L, this.I, starsTransaction3, hvbVar3);
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                if (!((TLRPC.TL_messageActionStarGift) messageAction).forceIn) {
                    d2b d2bVar = new d2b(getContext(), this.I, e97.B0(this.Q0.k), this.h1, null);
                    d2bVar.g2(this.Q0, null);
                    d2bVar.show();
                }
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                if (((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift.burned) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        zt2.u(null, 2131743476, c41.b0(S), 2131624021, 36);
                        return;
                    }
                    return;
                }
                d2b d2bVar2 = new d2b(getContext(), this.I, e97.B0(this.Q0.k), this.h1, null);
                d2bVar2.g2(this.Q0, null);
                d2bVar2.show();
            } else if (messageAction instanceof TLRPC.TL_messageActionSetChatTheme) {
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        d2b d2bVar3 = new d2b(getContext(), this.I, 0L, this.h1, null);
                        d2bVar3.h2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                        d2bVar3.show();
                    }
                }
            }
        }
    }

    public final boolean g0(float f, float f2, ho1 ho1Var) {
        if (T() && !this.Q0.P3() && !this.Q0.k.premiumEffectWasPlayed) {
            float y = getY() + getPaddingTop() + getWalletActionTop();
            if (y >= f && y + pl.M(140.0f) <= f2) {
                twc twcVar = this.J0;
                u89 u89Var = twcVar.l;
                if (twcVar.i0 && twcVar.j0 == null) {
                    twcVar.i0 = false;
                    twcVar.k0 = ho1Var;
                    twcVar.K.e(true, 0.0f);
                    twcVar.M = false;
                    twcVar.N = 0L;
                    twcVar.b();
                    twcVar.g();
                    twcVar.t = 18.0f;
                    twcVar.u.f();
                    u89Var.P(true, 0.0f);
                    u89Var.start();
                    twcVar.H = true;
                    float f3 = twcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    twcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    twcVar.j0.setInterpolator(j63.h);
                    twcVar.j0.addUpdateListener(new rn1(twcVar, f3, (byte) 8));
                    twcVar.j0.addListener(new qwc(twcVar, (byte) 0));
                    twcVar.j0.start();
                    twcVar.a.invalidate();
                    this.Q0.k.premiumEffectWasPlayed = true;
                    ak7.a0(this.I).a2(e97.B0(this.Q0.k), this.Q0.k);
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
            int width = ((int) (getWidth() - (this.I0.T.f + pl.M(8.0f)))) / 2;
            if (this.I0.p) {
                return width;
            }
            return Math.min(this.b1, width);
        } else if (V(this.Q0)) {
            return xq8.g(getWidth(), this.j1, 2, this.k0 / 2);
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
            int M = ((int) ((this.I0.T.f + pl.M(8.0f)) + getWidth())) / 2;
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

    public w87 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.R0;
    }

    public bm1 getDelegate() {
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
    public e97 getMessageObject() {
        return this.Q0;
    }

    @Override
    public int getObserverTag() {
        return this.x;
    }

    public ImageReceiver getPhotoImage() {
        return this.J;
    }

    public ob9 getReactionsLayout() {
        return this.F0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public dm1 getTransitionParams() {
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
                    u = ag6.M0(2131748235, "MessageScheduledUntilOnline");
                } else {
                    u = ag6.a0("MessageScheduledOn", null, 2131748271, ag6.u(i, false));
                }
            } else {
                u = ag6.u(i, false);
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

    public final void i0(defpackage.e97 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em1.i0(e97, boolean):void");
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
                final e97 e97Var = this.Q0;
                post(new Runnable(this) {
                    public final em1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        e97 e97Var2 = e97Var;
                        em1 em1Var = this.b;
                        switch (b) {
                            case 0:
                                if (em1Var.Q0 == e97Var2) {
                                    em1Var.i0(e97Var2, true);
                                    em1Var.requestLayout();
                                    return;
                                }
                                return;
                            default:
                                if (em1Var.Q0 == e97Var2) {
                                    em1Var.i0(e97Var2, true);
                                    em1Var.requestLayout();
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
            HashMap hashMap = cz7.a;
            int i = tL_messageActionStarGiftOnchainOffer.expires_at;
            int i2 = this.I;
            int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
            int i3 = this.e2;
            if (max <= 0) {
                if (i3 != 0) {
                    this.e2 = 0;
                    this.d2 = cz7.i(i2, this.c2);
                    final e97 e97Var2 = this.Q0;
                    post(new Runnable(this) {
                        public final em1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            e97 e97Var22 = e97Var2;
                            em1 em1Var = this.b;
                            switch (b) {
                                case 0:
                                    if (em1Var.Q0 == e97Var22) {
                                        em1Var.i0(e97Var22, true);
                                        em1Var.requestLayout();
                                        return;
                                    }
                                    return;
                                default:
                                    if (em1Var.Q0 == e97Var22) {
                                        em1Var.i0(e97Var22, true);
                                        em1Var.requestLayout();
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
                this.t1.a(this.t1.c, this.G1, c0(cz7.d(this.c2), this.c2));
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
            D(getMeasuredWidth(), this.S0);
            invalidate();
        }
        if (!this.D0) {
            if (z) {
                pl.e3(new xl1(this, (byte) 5));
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
        bm1 bm1Var;
        super.onAttachedToWindow();
        this.j2 = true;
        this.J.I();
        setStarsPaused(false);
        if (this.s && (bm1Var = this.g1) != null && !bm1Var.g()) {
            z = true;
        } else {
            z = false;
        }
        this.s0 = pm.update(0, this, z, this.s0, this.N);
        cm1 cm1Var = this.t1;
        if (cm1Var != null) {
            cm1Var.h = pm.update(0, (View) cm1Var.i, false, cm1Var.h, cm1Var.d);
        }
        int i = this.I;
        rt7.f(i).b(this, rt7.Z2);
        rt7.f(i).b(this, rt7.a3);
        rt7.f(i).b(this, rt7.I3);
        rt7.f(i).b(this, rt7.A0);
        rt7.f(i).b(this, rt7.e4);
        rt7.e().b(this, rt7.n4);
        rt7.e().b(this, rt7.M3);
        e97 e97Var = this.Q0;
        if (e97Var != null && e97Var.D == 21) {
            i0(e97Var, true);
        }
        f2b f2bVar = this.I0;
        if (f2bVar != null) {
            f2bVar.a();
        }
        ob9 ob9Var = this.F0;
        ArrayList arrayList = ob9Var.s;
        ob9Var.D = true;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((lb9) arrayList.get(i2)).a();
        }
        p5c p5cVar = this.o0;
        if (p5cVar != null) {
            p5cVar.a();
        }
        emb embVar = this.P0;
        if (embVar != null) {
            embVar.d.N(embVar.b);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j2 = false;
        int i = this.I;
        os3.q(i).v(this);
        this.J.K();
        setStarsPaused(true);
        this.D0 = false;
        pm.release(this, this.s0);
        cm1 cm1Var = this.t1;
        if (cm1Var != null) {
            pm.release(cm1Var.i, cm1Var.h);
        }
        rt7.f(i).n(this, rt7.Z2);
        rt7.f(i).n(this, rt7.a3);
        rt7.f(i).n(this, rt7.I3);
        rt7.f(i).n(this, rt7.A0);
        rt7.f(i).n(this, rt7.e4);
        rt7.e().n(this, rt7.n4);
        rt7.e().n(this, rt7.M3);
        this.e0.g();
        this.x2.a = false;
        f2b f2bVar = this.I0;
        if (f2bVar != null) {
            f2bVar.S = false;
            f2bVar.d.K();
            f2bVar.e.b();
            a05 a05Var = f2bVar.y;
            a05Var.d.K();
            pm.release((View) null, a05Var.q);
            a05Var.q = null;
        }
        this.F0.p();
        p5c p5cVar = this.o0;
        if (p5cVar != null) {
            p5cVar.b();
        }
        emb embVar = this.P0;
        if (embVar != null) {
            embVar.d.N(null);
        }
    }

    @Override
    public void onDraw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        CharacterStyle[] characterStyleArr;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        e97 e97Var = this.Q0;
        if (TextUtils.isEmpty(this.S0) && e97Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.s2;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.S0)) {
                charSequence = this.S0;
            } else {
                charSequence = e97Var.v;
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
        swc swcVar;
        RectF rectF = this.p0;
        this.U1.layout((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        twc twcVar = this.J0;
        if (twcVar == null) {
            swcVar = null;
        } else {
            swcVar = twcVar.m;
        }
        if (swcVar != null) {
            swcVar.layout(0, 0, pl.M(42.0f), pl.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em1.onMeasure(int, int):void");
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean q() {
        bm1 bm1Var = this.g1;
        if (bm1Var != null) {
            return bm1Var.i0(this, this.z0, this.A0);
        }
        return false;
    }

    public void setCustomText(CharSequence charSequence) {
        this.S0 = charSequence;
        if (charSequence != null) {
            l0(false);
        }
    }

    public void setDelegate(bm1 bm1Var) {
        this.g1 = bm1Var;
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

    public void setMessageObject(e97 e97Var) {
        i0(e97Var, false);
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
        twc twcVar = this.J0;
        if (twcVar != null) {
            twcVar.n(z);
        }
        ArrayList arrayList = this.q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((swa) obj).invalidateSelf();
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.N0) + f);
        this.N0 = f;
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em1.v():void");
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.K && drawable != this.r && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final boolean w(MotionEvent motionEvent) {
        int i;
        int i2;
        gr0 gr0Var;
        e eVar;
        e97 e97Var;
        TLRPC.Message message;
        int i3;
        e eVar2;
        e97 e97Var2;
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
            hvb hvbVar = this.h1;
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
                        U();
                        if (up0Var.s == null) {
                            fg0 Y = lvb.Y(lvb.v0(lvb.ed, hvbVar), 6, 6);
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
                                bm1 bm1Var = this.g1;
                                if (bm1Var != null) {
                                    eVar3 = bm1Var.w();
                                } else {
                                    eVar3 = null;
                                }
                                if (eVar3 != null && this.Q0 != null) {
                                    rj.s0(eVar3, ag6.M0(2131749644, null), pl.U2(ag6.a0(null, null, 2131749645, uh3.s(e97.B0(this.Q0.k)))), ag6.M0(2131749646, null), true, new kk1(this, eVar3, (byte) 2));
                                }
                            } else if (b == 6) {
                                e97 e97Var3 = this.Q0;
                                if (e97Var3 != null && (message3 = e97Var3.k) != null) {
                                    TLRPC.MessageAction messageAction = message3.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                        TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                                        e Q = LaunchActivity.Q();
                                        Context context2 = getContext();
                                        long B0 = e97.B0(this.Q0.k);
                                        int f1 = this.Q0.f1();
                                        int[] iArr = g05.C1;
                                        wj n = wj.n(tL_messageActionStarGiftPurchaseOffer.price);
                                        xj xjVar = n.a;
                                        int i8 = this.I;
                                        xj xjVar2 = xj.a;
                                        if (xjVar == xjVar2) {
                                            f = kh7.s1(i8).n4.m.f();
                                        } else {
                                            f = kh7.s1(i8).n4.n.f();
                                        }
                                        wj j2 = wj.j((n.b * f) / 1000, xjVar);
                                        TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(starGift.title);
                                        sb.append(" #");
                                        String m = wx6.m(starGift.num, ',', sb);
                                        if (B0 >= 0) {
                                            j = 0;
                                            M0 = kh7.s1(i8).X1(Long.valueOf(B0));
                                        } else {
                                            j = 0;
                                            M0 = kh7.s1(i8).M0(Long.valueOf(-B0));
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
                                        LinearLayout i9 = io9.i(context, 1);
                                        i9.addView(new e1b(context, starGift, M0), j0f.t(-1, -2, 48, 0, -4, 0, 0));
                                        TextView textView = new TextView(context);
                                        jwb.X(textView, lvb.j5, hvbVar);
                                        textView.setTextSize(1, 16.0f);
                                        if (xjVar == xjVar2) {
                                            a0 = ag6.a0(null, null, 2131749622, d, uh3.s(B0), str, d2);
                                        } else {
                                            a0 = ag6.a0(null, null, 2131749621, d, uh3.s(B0), str, d2);
                                        }
                                        textView.setText(pl.U2(a0));
                                        i9.addView(textView, j0f.t(-1, -2, 48, 24, 4, 24, 4));
                                        FrameLayout frameLayout = new FrameLayout(context);
                                        frameLayout.setClipChildren(false);
                                        frameLayout.setClipToPadding(false);
                                        rqb rqbVar = new rqb(context, hvbVar);
                                        frameLayout.addView(rqbVar, j0f.e(-1, -1, 119));
                                        d2b.U0(rqbVar, o4b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                                        d2b.U0(rqbVar, o4b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                        d2b.U0(rqbVar, o4b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                                        i9.addView(frameLayout, j0f.t(-1, -2, 48, 23, 16, 23, 4));
                                        wj k = wj.k(starGift.value_usd_amount / Math.pow(10.0d, bj0.h().g("USD")), xjVar);
                                        if (k.c() > 0.0d && starGift.value_usd_amount > j) {
                                            if (k.b >= j2.b) {
                                                int round = (int) Math.round((1.0d - (j2.c() / k.c())) * 100.0d);
                                                U2 = pl.U2(ag6.a0(null, null, 2131749671, cq1.o(round, "%"), starGift.title));
                                                if (round > 10) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                i5 = 1;
                                            } else {
                                                i5 = 1;
                                                U2 = pl.U2(ag6.a0(null, null, 2131749674, cq1.o((int) Math.round(((j2.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                                z2 = false;
                                            }
                                            TextView textView2 = new TextView(context);
                                            textView2.setTextSize(i5, 13.0f);
                                            textView2.setGravity(17);
                                            textView2.setText(U2);
                                            if (z2) {
                                                i6 = lvb.p7;
                                            } else {
                                                i6 = lvb.y6;
                                            }
                                            jwb.X(textView2, i6, hvbVar);
                                            i9.addView(textView2, j0f.t(-1, -2, 49, 40, 12, 40, 9));
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
                                        alertDialog$Builder.n(i9);
                                        alertDialog$Builder.j(t6b.V0(ag6.a0(null, null, 2131749639, d2), z), new au3(f1, i8, Q));
                                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                        alertDialog$Builder.a.show();
                                    }
                                }
                            } else {
                                int i10 = 2131745046;
                                if (b == 7) {
                                    bm1 bm1Var2 = this.g1;
                                    if (bm1Var2 != null) {
                                        eVar2 = bm1Var2.w();
                                    } else {
                                        eVar2 = null;
                                    }
                                    if (eVar2 != null && (e97Var2 = this.Q0) != null && (message2 = e97Var2.k) != null) {
                                        TLRPC.MessageAction messageAction2 = message2.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i10 = 2131745057;
                                            }
                                            String M02 = ag6.M0(i10, null);
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i4 = 2131745058;
                                            } else {
                                                i4 = 2131745047;
                                            }
                                            rj.s0(eVar2, M02, ag6.M0(i4, null), ag6.M0(2131745063, null), false, new Runnable(this) {
                                                public final em1 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r3;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                                    em1 em1Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            kh7.s1(em1Var.I).s5(e97.B0(em1Var.Q0.k), em1Var.Q0.f1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                            return;
                                                        default:
                                                            kh7.s1(em1Var.I).s5(e97.B0(em1Var.Q0.k), em1Var.Q0.f1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                            return;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                } else if (b == 8) {
                                    bm1 bm1Var3 = this.g1;
                                    if (bm1Var3 != null) {
                                        eVar = bm1Var3.w();
                                    } else {
                                        eVar = null;
                                    }
                                    if (eVar != null && (e97Var = this.Q0) != null && (message = e97Var.k) != null) {
                                        TLRPC.MessageAction messageAction3 = message.action;
                                        if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i10 = 2131745057;
                                            }
                                            String M03 = ag6.M0(i10, null);
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i3 = 2131745056;
                                            } else {
                                                i3 = 2131745045;
                                            }
                                            rj.s0(eVar, M03, ag6.M0(i3, null), ag6.M0(2131745063, null), false, new Runnable(this) {
                                                public final em1 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r3;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                                    em1 em1Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            kh7.s1(em1Var.I).s5(e97.B0(em1Var.Q0.k), em1Var.Q0.f1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                            return;
                                                        default:
                                                            kh7.s1(em1Var.I).s5(e97.B0(em1Var.Q0.k), em1Var.Q0.f1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
                up0 up0Var3 = (up0) arrayList.get(i);
                fg0 fg0Var2 = up0Var3.s;
                if (fg0Var2 != null) {
                    fg0Var2.setState(StateSet.NOTHING);
                }
                up0Var3.c(false);
                this.r2 = -1;
                U();
                return false;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void x() {
        RectF rectF = this.d1;
        this.b1 = (int) Math.min(this.b1, rectF.left);
        this.c1 = (int) Math.max(this.c1, rectF.right);
    }

    public final boolean y(float f, int i) {
        ob9 ob9Var = this.F0;
        if (!ob9Var.H) {
            return false;
        }
        float y = getY() + ob9Var.c;
        if (y <= f || (y + ob9Var.m) - pl.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void z() {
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
        TLRPC.Chat M02 = kh7.s1(this.I).M0(Long.valueOf(-uh3.n(tL_messageActionGiftCode.boost_peer)));
        if (M02 == null) {
            str = null;
        } else {
            str = M02.title;
        }
        boolean z = tL_messageActionGiftCode.via_giveaway;
        if (tL_messageActionGiftCode.unclaimed) {
            M0 = ag6.M0(2131753161, "BoostingUnclaimedPrize");
        } else {
            M0 = ag6.M0(2131753527, "BoostingCongratulations");
        }
        if (i == 12) {
            G = ag6.G(1, "BoldYears", new Object[0]);
        } else {
            G = ag6.G(i, "BoldMonths", new Object[0]);
        }
        if (z) {
            if (tL_messageActionGiftCode.unclaimed) {
                spannableStringBuilder = new SpannableStringBuilder(pl.U2(ag6.a0(null, null, 2131753151, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                wx6.t(null, null, 2131753160, new Object[]{G}, spannableStringBuilder);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(pl.U2(ag6.a0(null, null, 2131753292, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                wx6.t(null, null, 2131753293, new Object[]{G}, spannableStringBuilder);
            }
        } else {
            if (str == null) {
                a0 = ag6.M0(2131753295, null);
            } else {
                a0 = ag6.a0("BoostingReceivedGiftFrom", null, 2131753296, str);
            }
            spannableStringBuilder = new SpannableStringBuilder(pl.U2(a0));
            spannableStringBuilder.append((CharSequence) "\n\n");
            wx6.t(null, null, 2131753297, new Object[]{G}, spannableStringBuilder);
        }
        String M03 = ag6.M0(2131753294, "BoostingReceivedGiftOpenBtn");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        valueOf.setSpan(new ofc(pl.o()), 0, valueOf.length(), 33);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        this.k1 = new StaticLayout(valueOf, textPaint, M, alignment, 1.1f, 0.0f, false);
        this.n1 = null;
        this.m1 = null;
        cm1 cm1Var = this.t1;
        if (cm1Var != null) {
            pm.release(cm1Var.i, cm1Var.h);
        }
        cm1 cm1Var2 = new cm1(this);
        this.t1 = cm1Var2;
        cm1Var2.a(M, textPaint2, spannableStringBuilder);
        SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
        valueOf2.setSpan(new ofc(pl.o()), 0, valueOf2.length(), 33);
        this.p1 = false;
        this.q1 = 0;
        this.x1 = null;
        StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) P("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
        this.y1 = staticLayout;
        this.z1 = true;
        this.E1 = Z(staticLayout);
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    @Override
    public final void i(long j, long j2) {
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

    public em1(Context context) {
        this(null, context, false);
    }
}
