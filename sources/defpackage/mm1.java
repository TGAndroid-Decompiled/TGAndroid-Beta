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
public class mm1 extends rg0 implements ss3, nu7, bq5 {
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
    public final tc9 E0;
    public final TextPaint E1;
    public boolean F;
    public float F0;
    public final TextPaint F1;
    public boolean G;
    public float G0;
    public final TextPaint G1;
    public final int H;
    public f3b H0;
    public TLRPC.Document H1;
    public final ImageReceiver I;
    public kxc I0;
    public TLRPC.VideoSize I1;
    public Drawable J;
    public boolean J0;
    public final RadialProgress2 J1;
    private Path K;
    public float K0;
    public int K1;
    public final zc0 L;
    public float L0;
    public boolean L1;
    public StaticLayout M;
    public float M0;
    public RectF M1;
    public int N;
    public final RectF N0;
    public final bf1 N1;
    public int O;
    public enb O0;
    public boolean O1;
    public StaticLayout P;
    public ca7 P0;
    public ColorMatrixColorFilter P1;
    public int Q;
    public int Q0;
    public CornerPathEffect Q1;
    public int R;
    public CharSequence R0;
    private Path R1;
    public int S;
    public r25 S0;
    public ysb S1;
    public int T;
    public int T0;
    public final View T1;
    public int U;
    public int U0;
    private Path U1;
    public int V;
    public Paint V0;
    public final j3b V1;
    public boolean W;
    public TextPaint W0;
    public int W1;
    public final ArrayList X0;
    public final ArrayList X1;
    public final ArrayList Y0;
    public pd Y1;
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
    public final zeb d0;
    public boolean d1;
    public int d2;
    public int e;
    public boolean e0;
    public boolean e1;
    public boolean e2;
    public int f;
    public boolean f0;
    public jm1 f1;
    public x25 f2;
    public boolean g0;
    public final ewb g1;
    public float g2;
    public final e61 h;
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
    public ysb l1;
    private final Path l2;
    public boolean m0;
    public StaticLayout m1;
    public final float[] m2;
    public pg6 n;
    public k6c n0;
    public boolean n1;
    public final float[] n2;
    public final RectF o0;
    public boolean o1;
    private final Path o2;
    public final ArrayList p0;
    public int p1;
    public final int[] p2;
    public final Stack q0;
    public final fn q1;
    public int q2;
    public final boolean r;
    public wm r0;
    public wo3 r1;
    public SpannableStringBuilder r2;
    public View s;
    public TextPaint s0;
    public km1 s1;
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
    public ysb w1;
    public final lm1 w2;
    public URLSpan x;
    public vs5 x0;
    public StaticLayout x1;
    public qxa y;
    public float y0;
    public boolean y1;
    public float z0;
    public TextPaint z1;

    static {
        HashMap hashMap = new HashMap();
        x2 = hashMap;
        j10.r(1, hashMap, "1⃣", 3, "2⃣");
        j10.r(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public mm1(ewb ewbVar, Context context, boolean z) {
        super(context);
        this.h = new e61(this);
        int i = djc.t0;
        this.H = i;
        zeb zebVar = new zeb(null, false);
        this.d0 = zebVar;
        this.m0 = true;
        this.o0 = new RectF();
        this.p0 = new ArrayList();
        this.q0 = new Stack();
        this.E0 = new tc9(this);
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
        this.q1 = new fn(this, 0L, 320L, r63.h);
        this.y1 = true;
        TextPaint textPaint = new TextPaint(1);
        this.E1 = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.F1 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.G1 = textPaint3;
        this.J1 = new RadialProgress2(this, null);
        this.N1 = new bf1(this, (byte) 4);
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
        this.w2 = new lm1(this);
        zebVar.a = false;
        this.r = z;
        this.g1 = ewbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.q0(am.u / 2);
        this.L = new zc0((ewb) null);
        this.w = us3.q(i).k();
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        View view = new View(context);
        this.T1 = view;
        view.setBackground(jwb.f0(jwb.r1(0.1f, -16777216), 7, am.M(16.0f)));
        view.setVisibility(8);
        addView(view);
        j3b j3bVar = new j3b(10);
        this.V1 = j3bVar;
        j3bVar.N = 100;
        j3bVar.I = false;
        j3bVar.L = true;
        j3bVar.G = false;
        j3bVar.J = true;
        j3bVar.H = true;
        j3bVar.r = (byte) 1;
        j3bVar.w = 0.98f;
        j3bVar.v = 0.98f;
        j3bVar.u = 0.98f;
        j3bVar.g = false;
        j3bVar.o = 0.0f;
        j3bVar.x = (short) 750;
        j3bVar.y = (short) 750;
        j3bVar.c();
    }

    public static SpannableStringBuilder D(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(am.I2(str, false, am.M(6.0f), -am.M(1.3f), 0.8f, 2131231201));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new vh3(am.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            em1.j();
            spannableStringBuilder.setSpan(em1.g(am.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static float Y(StaticLayout staticLayout) {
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
        return am.M(11.0f) + this.S + this.O;
    }

    private void setStarsPaused(boolean z) {
        j3b j3bVar = this.V1;
        boolean z2 = j3bVar.g;
        ArrayList arrayList = j3bVar.n;
        if (z == z2) {
            return;
        }
        j3bVar.g = z;
        if (z) {
            j3bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            i3b i3bVar = (i3b) arrayList.get(i);
            i3bVar.a = (System.currentTimeMillis() - j3bVar.Q) + i3bVar.a;
        }
        invalidate();
    }

    public final void A(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        ?? r4;
        int i3;
        int a;
        CharSequence charSequence4 = charSequence2;
        int M = i2 - am.M(16.0f);
        ca7 ca7Var = this.P0;
        if (ca7Var != null && ca7Var.D == 30) {
            M -= am.M(16.0f);
        }
        int i4 = M;
        if (charSequence != null) {
            ca7 ca7Var2 = this.P0;
            TextPaint textPaint = this.E1;
            if (ca7Var2 != null && ca7Var2.D == 30) {
                textPaint.setTextSize(am.M(14.0f));
            } else {
                textPaint.setTextSize(am.M(16.0f));
            }
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new dgc(am.o()), 0, valueOf.length(), 33);
            r4 = 0;
            this.j1 = new StaticLayout(valueOf, textPaint, i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            r4 = 0;
            this.j1 = null;
        }
        this.m1 = null;
        if (spannableStringBuilder != null) {
            ysb ysbVar = new ysb(spannableStringBuilder, 10.0f, null);
            this.l1 = ysbVar;
            ysbVar.a.linkColor = -1;
        } else {
            this.l1 = null;
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        TextPaint textPaint2 = this.F1;
        if (tL_messageActionStarGiftOnchainOffer != null) {
            textPaint2.setTextSize(N("paintChatActionText").getTextSize());
        } else {
            ca7 ca7Var3 = this.P0;
            if (ca7Var3 != null) {
                if (ca7Var3.D == 35) {
                    textPaint2.setTextSize(am.M(14.3f));
                } else if (W() || (i3 = this.P0.D) == 30 || i3 == 18 || i3 == 31 || i3 == 37 || i3 == 33) {
                    textPaint2.setTextSize(am.M(13.0f));
                }
            }
            textPaint2.setTextSize(am.M(15.0f));
        }
        int M2 = i4 - am.M(12.0f);
        ca7 ca7Var4 = this.P0;
        if (ca7Var4 != null && ca7Var4.D == 22 && ca7.B0(ca7Var4.k) >= 0 && (a = xl5.a(charSequence4, textPaint2)) < M2 && a > M2 / 5.0f) {
            M2 = a;
        }
        km1 km1Var = this.s1;
        if (charSequence4 == null) {
            if (km1Var != null) {
                an.release(km1Var.i, km1Var.h);
                this.s1 = null;
            }
            this.o1 = r4;
        } else {
            if (km1Var == null) {
                this.s1 = new km1(this);
            }
            try {
                charSequence4 = ay3.m(charSequence4, textPaint2.getFontMetricsInt(), r4, null, r4);
            } catch (Exception unused) {
            }
            this.s1.a(M2, textPaint2, charSequence4);
            if (z && this.s1.d.getLineCount() > 3) {
                this.o1 = !this.n1;
                this.p1 = this.s1.d.getLineBottom(2);
                this.w1 = new ysb(jh6.M0(2131750218, null), textPaint2.getTextSize() / am.p, am.o());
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
                km1 km1Var2 = this.s1;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(r4, lineEnd);
                }
                km1Var2.a(M2, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new dgc(am.o()), r4, valueOf2.length(), 33);
            boolean z3 = true;
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) N("paintChatActionText"), i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.x1 = staticLayout;
            if (!z2 || this.o1) {
                z3 = r4;
            }
            this.y1 = z3;
            this.D1 = Y(staticLayout);
        } else {
            this.x1 = null;
            this.y1 = r4;
            this.D1 = 0.0f;
        }
        if (str != null) {
            if (this.Q1 == null) {
                this.Q1 = new CornerPathEffect(am.M(5.0f));
            }
            if (this.R1 == null) {
                Path path = new Path();
                this.R1 = path;
                x25.d(path, 1.35f, r4);
            }
            ysb ysbVar2 = new ysb(str, i, am.o());
            this.S1 = ysbVar2;
            ysbVar2.p = am.M(62.0f);
            return;
        }
        this.R1 = null;
        this.S1 = null;
    }

    public final void B(int r21, java.lang.CharSequence r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm1.B(int, java.lang.CharSequence):void");
    }

    public final void E(Canvas canvas, boolean z) {
        mm1 mm1Var;
        Paint paint;
        Paint paint2;
        ewb ewbVar;
        float f;
        float f2;
        float f3;
        float f4;
        ewb ewbVar2;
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
        km1 km1Var;
        int i4;
        float M;
        kxc kxcVar;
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
        mm1 mm1Var2 = this;
        if (mm1Var2.r) {
            if (!mm1Var2.Q() || z) {
                if (!mm1Var2.Q() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        Paint N = mm1Var2.N("paintChatActionBackground");
        Paint N2 = mm1Var2.N("paintChatActionBackgroundDarken");
        mm1Var2.s0 = (TextPaint) mm1Var2.N("paintChatActionText");
        int i19 = mm1Var2.T0;
        ewb ewbVar3 = mm1Var2.g1;
        if (i19 >= 0) {
            int w0 = jwb.w0(i19, ewbVar3);
            if (mm1Var2.V0 == null) {
                Paint paint6 = new Paint(1);
                mm1Var2.V0 = paint6;
                paint6.setColor(w0);
                TextPaint textPaint = new TextPaint(1);
                mm1Var2.W0 = textPaint;
                textPaint.setTypeface(am.o());
                mm1Var2.W0.setTextSize(am.M(Math.max(16, uma.R0) - 2));
                mm1Var2.W0.setColor(jwb.w0(mm1Var2.U0, ewbVar3));
            }
            N = mm1Var2.V0;
            mm1Var2.s0 = mm1Var2.W0;
        }
        if (mm1Var2.d1) {
            mm1Var2.d1 = false;
            mm1Var2.a1 = mm1Var2.getWidth();
            mm1Var2.b1 = 0;
            Path path = mm1Var2.Z0;
            StaticLayout staticLayout2 = mm1Var2.M;
            int measuredWidth = mm1Var2.getMeasuredWidth() / 2;
            int M3 = am.M(4.0f);
            f2 = 6.0f;
            ArrayList arrayList3 = mm1Var2.X0;
            arrayList3.clear();
            if (staticLayout2 == null) {
                lineCount = 0;
            } else {
                lineCount = staticLayout2.getLineCount();
            }
            f3 = 8.0f;
            int M4 = am.M(11.0f);
            f = 4.0f;
            int M5 = am.M(8.0f);
            int i20 = 0;
            f4 = 2.0f;
            int i21 = 0;
            while (i20 < lineCount) {
                ewb ewbVar4 = ewbVar3;
                int ceil = (int) Math.ceil(staticLayout2.getLineWidth(i20));
                if (i20 != 0 && (i18 = i21 - ceil) > 0) {
                    i16 = ceil;
                    if (i18 <= (M4 * 1.5f) + M5) {
                        i17 = i21;
                        i20 = ah4.g(i17, i20, 1, arrayList3);
                        i21 = i17;
                        ewbVar3 = ewbVar4;
                    }
                } else {
                    i16 = ceil;
                }
                i17 = i16;
                i20 = ah4.g(i17, i20, 1, arrayList3);
                i21 = i17;
                ewbVar3 = ewbVar4;
            }
            ewbVar = ewbVar3;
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
            int M6 = am.M(3.0f);
            int M7 = am.M(6.0f);
            int i24 = M4 - M6;
            ArrayList arrayList4 = mm1Var2.Y0;
            arrayList4.clear();
            path.reset();
            float f10 = measuredWidth;
            path.moveTo(f10, M3);
            int i25 = i21;
            int i26 = 0;
            int i27 = 0;
            while (true) {
                rectF2 = mm1Var2.c1;
                if (i27 >= lineCount) {
                    break;
                }
                int intValue2 = ((Integer) arrayList3.get(i27)).intValue();
                int lineBottom = staticLayout2.getLineBottom(i27);
                int i28 = lineCount;
                int i29 = i28 - 1;
                if (i27 < i29) {
                    paint5 = N2;
                    i11 = ((Integer) arrayList3.get(i27 + 1)).intValue();
                } else {
                    paint5 = N2;
                    i11 = 0;
                }
                int i30 = lineBottom - i26;
                if (i27 == 0 || intValue2 > i25) {
                    i30 = am.M(3.0f) + i30;
                }
                if (i27 == i29 || intValue2 > i11) {
                    i30 = am.M(3.0f) + i30;
                }
                Paint paint7 = N;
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
                    M3 -= am.M(3.0f);
                    i30 -= am.M(3.0f);
                }
                if (i27 != 0 && intValue2 < i25) {
                    M3 -= am.M(3.0f);
                    i30 -= am.M(3.0f);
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
                mm1Var2 = this;
                i25 = intValue2;
                i26 = lineBottom;
                lineCount = i28;
                N2 = paint5;
                N = paint7;
                staticLayout2 = staticLayout;
                arrayList3 = arrayList2;
            }
            paint = N;
            paint2 = N2;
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
            if (V() && !W()) {
                float f17 = measuredWidth2;
                mm1Var = this;
                rectF2.left = (f17 - (mm1Var.N / 2.0f)) - am.M(17.0f);
                rectF2.top = M3;
                rectF2.right = (mm1Var.N / 2.0f) + f17 + am.M(17.0f);
                rectF2.bottom = am.M(28.0f) + M3 + mm1Var.O + mm1Var.Q;
                mm1Var.Z0.reset();
                mm1Var.Z0.addRoundRect(rectF2, am.M(15.0f), am.M(15.0f), Path.Direction.CW);
                mm1Var.Z0.close();
            } else {
                mm1Var = this;
            }
        } else {
            mm1Var = mm1Var2;
            paint = N;
            paint2 = N2;
            ewbVar = ewbVar3;
            f = 4.0f;
            f2 = 6.0f;
            f3 = 8.0f;
            f4 = 2.0f;
        }
        if (!mm1Var.w0) {
            mm1Var.v0 = ((ViewGroup) mm1Var.getParent()).getMeasuredHeight();
        }
        if (ewbVar != null) {
            ewbVar2 = ewbVar;
            ewbVar2.c(mm1Var.u0, mm1Var.t0 + am.M(f), mm1Var.getMeasuredWidth(), mm1Var.v0);
        } else {
            ewbVar2 = ewbVar;
            jwb.q(mm1Var.u0, mm1Var.t0 + am.M(f), mm1Var.getMeasuredWidth(), mm1Var.v0);
        }
        boolean z2 = mm1Var instanceof ns1;
        if (z2 && !jwb.i1(ewbVar2)) {
            f5 = 0.75f;
        } else {
            f5 = 1.0f;
        }
        if (z && (mm1Var.getAlpha() != 1.0f || z2)) {
            i = paint.getAlpha();
            i2 = paint2.getAlpha();
            paint4 = paint;
            paint4.setAlpha((int) (mm1Var.getAlpha() * i * f5));
            paint3 = paint2;
            paint3.setAlpha((int) (mm1Var.getAlpha() * i2 * f5));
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
        ca7 ca7Var = mm1Var.P0;
        Paint paint8 = mm1Var.h2;
        if (ca7Var != null && ca7Var.j2) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawPath(mm1Var.Z0, paint4);
            if (mm1Var.Q() && paint3.getAlpha() > 0) {
                canvas2.drawPath(mm1Var.Z0, paint3);
            }
            if (mm1Var.g2 > 0.0f) {
                int alpha = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (mm1Var.getAlpha() * alpha));
                }
                canvas2.drawPath(mm1Var.Z0, paint8);
                paint8.setAlpha(alpha);
            }
        }
        if (mm1Var.S()) {
            int width = mm1Var.getWidth();
            mm1Var.I0.getClass();
            float M8 = (width - am.M(206.0f)) / f4;
            float walletActionTop = mm1Var.getWalletActionTop();
            mm1Var.I0.getClass();
            float M9 = am.M(206.0f) + M8;
            if (mm1Var.I0.q0 == null) {
                M2 = am.M(140.0f);
                f6 = 140.0f;
                f7 = 20.0f;
            } else {
                f6 = 140.0f;
                f7 = 20.0f;
                M2 = am.M(150.0f) + ((int) Math.ceil(kxcVar.q0.h()));
            }
            RectF rectF3 = mm1Var.N0;
            rectF3.set(M8, walletActionTop, M9, M2 + walletActionTop);
            canvas2.save();
            mm1Var.I0.c(canvas2, M8, walletActionTop);
            canvas2.drawRoundRect(rectF3, am.M(f7), am.M(f7), paint4);
            if (mm1Var.Q() && paint3.getAlpha() > 0) {
                canvas2.drawRoundRect(rectF3, am.M(f7), am.M(f7), paint3);
            }
            f8 = 0.0f;
            if (mm1Var.g2 > 0.0f) {
                int alpha2 = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (mm1Var.getAlpha() * alpha2));
                }
                canvas2.drawRoundRect(rectF3, am.M(f7), am.M(f7), paint8);
                paint8.setAlpha(alpha2);
            }
            canvas2.restore();
        } else {
            f6 = 140.0f;
            f7 = 20.0f;
            f8 = 0.0f;
        }
        ca7 ca7Var2 = mm1Var.P0;
        if (mm1Var.R()) {
            float M10 = mm1Var.H0.T.f + am.M(f3);
            float width2 = (mm1Var.getWidth() - M10) / f4;
            if (mm1Var.H0.p) {
                M = f8;
            } else {
                M = am.M(12.0f) + mm1Var.S + mm1Var.O;
            }
            RectF rectF4 = am.P;
            rectF4.set(width2, M, M10 + width2, mm1Var.H0.P + M + am.M(f3));
            RectF rectF5 = mm1Var.M1;
            if (rectF5 == null) {
                rectF5 = new RectF();
                mm1Var.M1 = rectF5;
            }
            rectF5.set(rectF4);
            canvas2.drawRoundRect(mm1Var.M1, am.M(16.0f), am.M(16.0f), paint4);
            if (mm1Var.Q()) {
                canvas2.drawRoundRect(mm1Var.M1, am.M(16.0f), am.M(16.0f), paint3);
            }
        } else if (mm1Var.O0 != null) {
            float M11 = am.M(174.0f);
            enb enbVar = mm1Var.O0;
            enbVar.getClass();
            int M12 = am.M(f6) + ((int) enbVar.f.h());
            if (enbVar.i) {
                i4 = am.M(40.0f);
            } else {
                i4 = 0;
            }
            float f18 = M12 + i4;
            float width3 = (mm1Var.getWidth() - M11) / f4;
            RectF rectF6 = mm1Var.M1;
            if (rectF6 == null) {
                rectF6 = new RectF();
                mm1Var.M1 = rectF6;
            }
            rectF6.set(width3, am.M(f), M11 + width3, am.M(f) + f18);
            canvas2.drawRoundRect(mm1Var.M1, am.M(16.0f), am.M(16.0f), paint4);
            if (mm1Var.Q()) {
                canvas2.drawRoundRect(mm1Var.M1, am.M(16.0f), am.M(16.0f), paint3);
            }
        } else if (mm1Var.U(ca7Var2)) {
            float width4 = (mm1Var.getWidth() - mm1Var.i1) / f4;
            float f19 = mm1Var.S + mm1Var.O;
            if (mm1Var.W()) {
                float M13 = f19 + am.M(f);
                rectF = am.P;
                rectF.set(width4, M13, mm1Var.i1 + width4, mm1Var.e + M13);
            } else {
                float M14 = f19 + am.M(12.0f);
                rectF = am.P;
                float f20 = mm1Var.i1;
                rectF.set(width4, M14, width4 + f20, f20 + M14 + mm1Var.K1);
            }
            if (ca7Var2 != null && ca7Var2.D == 18 && !mm1Var.o1 && (km1Var = mm1Var.s1) != null && mm1Var.p1 > 0) {
                rectF.bottom = xz6.B(1.0f, mm1Var.q1.c, km1Var.d.getHeight() - mm1Var.p1, rectF.bottom);
            }
            RectF rectF7 = mm1Var.M1;
            if (rectF7 == null) {
                rectF7 = new RectF();
                mm1Var.M1 = rectF7;
            }
            rectF7.set(rectF);
            if (ca7Var2 != null && (((i3 = ca7Var2.D) == 33 || i3 == 35) && mm1Var.Y1 != null)) {
                float[] fArr = mm1Var.m2;
                Arrays.fill(fArr, am.M(16.0f));
                float M15 = am.M(f2);
                fArr[7] = M15;
                fArr[6] = M15;
                fArr[5] = M15;
                fArr[4] = M15;
                mm1Var.l2.rewind();
                mm1Var.l2.addRoundRect(mm1Var.M1, fArr, Path.Direction.CW);
                canvas2.drawPath(mm1Var.l2, paint4);
                if (mm1Var.Q()) {
                    canvas2.drawPath(mm1Var.l2, paint3);
                }
            } else {
                canvas2.drawRoundRect(mm1Var.M1, am.M(f7), am.M(f7), paint4);
                if (mm1Var.Q()) {
                    canvas2.drawRoundRect(mm1Var.M1, am.M(f7), am.M(f7), paint3);
                }
            }
        }
        if (i >= 0) {
            paint4.setAlpha(i);
            paint3.setAlpha(i2);
        }
    }

    public final void F(Canvas canvas) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.f2 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            ImageReceiver imageReceiver = this.I;
            float M = (imageReceiver.M0 - am.M(10.0f)) - am.M(1.7f);
            int M2 = (int) (((((imageReceiver.L0 + imageReceiver.N0) + am.M(10.0f)) + am.M(1.9805f)) + am.M(48.0f)) - am.M(40.800003f));
            int i = (int) M;
            this.f2.setBounds(M2 - am.M(39.0f), i, M2, am.M(42.6f) + i);
            this.f2.draw(canvas);
        }
    }

    public final void G(Canvas canvas) {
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
        wm wmVar = this.r0;
        if (staticLayout != null) {
            colorFilter = L(staticLayout.getPaint().getColor());
        } else {
            colorFilter = null;
        }
        an.drawAnimatedEmojis(canvas2, staticLayout, wmVar, 0.0f, this.p0, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
        canvas2.restore();
        float f5 = 4.0f;
        if (R()) {
            canvas2.save();
            f3b f3bVar = this.H0;
            float width = (getWidth() - f3bVar.T.f) / 2.0f;
            if (f3bVar.p) {
                M = am.M(4.0f);
            } else {
                M = am.M(16.0f) + this.S + this.O;
            }
            canvas2.translate(width, M);
            this.H0.c(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
        k6c k6cVar = this.n0;
        ewb ewbVar = this.g1;
        if (k6cVar != null) {
            float alpha = getAlpha();
            if (ewbVar != null) {
                ewbVar.c(this.u0, this.t0 + 0.0f, getMeasuredWidth(), this.v0);
            } else {
                jwb.q(this.u0, this.t0 + 0.0f, getMeasuredWidth(), this.v0);
            }
            this.n0.c(canvas, getWidth(), this.j0, 0.0f, 1.0f, alpha, this.m0);
            canvas2 = canvas;
        }
        ArrayList arrayList = this.X1;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (ewbVar != null) {
                ewbVar.c(this.u0, this.t0 + am.M(4.0f), getMeasuredWidth(), this.v0);
            } else {
                jwb.q(this.u0, this.t0 + am.M(4.0f), getMeasuredWidth(), this.v0);
            }
            float width2 = (getWidth() - this.i1) / 2.0f;
            float M2 = am.M(4.0f) + am.M(4.0f) + this.S + this.O + this.e;
            float M3 = (this.i1 - am.M(4.0f)) / 2.0f;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                fq0 fq0Var = (fq0) arrayList.get(i4);
                float b = fq0Var.b();
                float M4 = ((am.M(f5) + M3) * i4) + width2;
                float f6 = M4 + M3;
                RectF rectF = this.c1;
                rectF.set(M4, M2, f6, fq0Var.f + M2);
                canvas2.save();
                if (b != 1.0f) {
                    f = f5;
                    canvas2.scale(b, b, rectF.centerX(), rectF.centerY());
                } else {
                    f = f5;
                }
                float[] fArr = this.n2;
                Arrays.fill(fArr, am.M(Math.min(6.75f, uma.T0)));
                if ((fq0Var.g & 9) == 9) {
                    float M5 = am.M(uma.T0);
                    fArr[7] = M5;
                    fArr[6] = M5;
                }
                if ((fq0Var.g & 10) == 10) {
                    float M6 = am.M(uma.T0);
                    fArr[5] = M6;
                    fArr[4] = M6;
                }
                this.o2.rewind();
                this.o2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas2.drawPath(this.o2, N("paintChatActionBackground"));
                if (Q()) {
                    canvas2.drawPath(this.o2, jwb.h2);
                }
                canvas2.save();
                canvas2.clipPath(this.o2);
                pg0 pg0Var = fq0Var.s;
                if (pg0Var != null) {
                    int i5 = (int) M2;
                    pg0Var.setBounds((int) M4, i5, (int) f6, fq0Var.f + i5);
                    fq0Var.s.setAlpha(255);
                    fq0Var.s.draw(canvas2);
                }
                canvas2.restore();
                canvas2.save();
                if (fq0Var.t != null) {
                    i = am.M(26.0f);
                } else {
                    i = 0;
                }
                float j = fq0Var.h.j();
                if (fq0Var.t != null) {
                    i2 = am.M(f);
                } else {
                    i2 = 0;
                }
                float f7 = i;
                float y = kq1.y(M3 - (j + i2), f7, f4, M4);
                Drawable drawable = fq0Var.t;
                if (drawable != null) {
                    int i6 = (int) y;
                    f2 = f4;
                    drawable.setBounds(i6, (int) (((fq0Var.f - am.M(24.0f)) / f4) + M2), am.M(24.0f) + i6, am.M(24.0f) + ((int) (((fq0Var.f - am.M(24.0f)) / f2) + M2)));
                    Drawable drawable2 = fq0Var.t;
                    if (fq0Var.m) {
                        i3 = 128;
                    } else {
                        i3 = 255;
                    }
                    drawable2.setAlpha(i3);
                    fq0Var.t.draw(canvas2);
                    y += f7;
                } else {
                    f2 = f4;
                }
                fq0Var.h.p = Math.max(1, (((int) M3) - am.M(15.0f)) - i);
                ysb ysbVar = fq0Var.h;
                float M7 = (am.M(40.0f) / f2) + M2;
                if (fq0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                ysbVar.f(canvas2, y, M7, f3);
                canvas2.restore();
                canvas2.restore();
                i4++;
                f5 = f;
                f4 = f2;
            }
        }
    }

    public final void H(Canvas canvas, boolean z) {
        if (this.r) {
            if (!Q() || z) {
                if (!Q() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        J(canvas, z, null);
    }

    public final void J(Canvas canvas, boolean z, Integer num) {
        float f;
        Canvas canvas2;
        float f2 = 1.0f;
        if (z) {
            f = getAlpha();
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            ewb ewbVar = this.g1;
            if (ewbVar != null) {
                ewbVar.c(this.u0, this.t0 + am.M(4.0f), getMeasuredWidth(), this.v0);
            } else {
                jwb.q(this.u0, this.t0 + am.M(4.0f), getMeasuredWidth(), this.v0);
            }
            ca7 ca7Var = this.P0;
            if (ca7Var != null && ca7Var.Q5()) {
                tc9 tc9Var = this.E0;
                tc9Var.getClass();
                tc9Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                lm1 lm1Var = this.w2;
                if (lm1Var.b) {
                    f2 = lm1Var.c;
                }
                tc9Var.d(canvas2, f2, num);
                if (i < 0) {
                    canvas2.restore();
                }
            }
        }
    }

    public final ColorFilter L(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.v2 && (porterDuffColorFilter = this.u2) != null) {
            return porterDuffColorFilter;
        }
        this.v2 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.u2 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public final int M(ca7 ca7Var) {
        int i;
        int i2 = this.h1;
        int i3 = ca7Var.D;
        if (i3 == 37) {
            i2 = am.M(52.0f);
        } else if (i3 == 21 || W()) {
            i2 = am.M(78.0f);
        }
        if (!V() && (i = ca7Var.D) != 34 && i != 35) {
            return i2;
        }
        return 0;
    }

    public Paint N(String str) {
        Paint paint;
        ewb ewbVar = this.g1;
        if (ewbVar != null) {
            paint = ewbVar.e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return jwb.U0(str);
    }

    @Override
    public final void O(String str) {
        TLRPC.PhotoSize photoSize;
        ca7 ca7Var = this.P0;
        if (ca7Var != null && ca7Var.D == 11) {
            int size = ca7Var.p0.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    photoSize = (TLRPC.PhotoSize) ca7Var.p0.get(i);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                    i++;
                } else {
                    photoSize = null;
                    break;
                }
            }
            this.I.Z(this.x0, "g", vs5.f(photoSize, ca7Var.n0), "50_50_b", this.L, 0L, null, ca7Var, 1);
            us3.q(this.H).v(this);
        }
    }

    public final float P(ca7 ca7Var) {
        li7 s1;
        String str;
        if (ca7Var != null) {
            try {
                if (ca7Var.D == 22 && (str = (s1 = li7.s1(this.H)).L2) != null && TextUtils.equals(ca7Var.k.action.wallpaper.uploadingImage, str)) {
                    return s1.M2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                lf4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean Q() {
        if (this.V0 == null) {
            ewb ewbVar = this.g1;
            if (ewbVar != null) {
                if (ewbVar.h()) {
                    return true;
                }
                return false;
            } else if (jwb.d1()) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final boolean R() {
        f3b f3bVar = this.H0;
        if (f3bVar != null && f3bVar.Q != null) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        TLRPC.Message message;
        ca7 ca7Var = this.P0;
        if (ca7Var != null && (message = ca7Var.k) != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return true;
        }
        return false;
    }

    public final void T() {
        jm1 jm1Var = this.f1;
        if (jm1Var != null && jm1Var.f()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean U(ca7 ca7Var) {
        if (ca7Var != null) {
            int i = ca7Var.D;
            if (i == 30 || i == 18 || i == 25 || W()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean V() {
        TLRPC.Message message;
        ca7 ca7Var = this.P0;
        if (ca7Var != null && (message = ca7Var.k) != null && (message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) {
            return true;
        }
        return false;
    }

    public final boolean W() {
        ca7 ca7Var;
        int i;
        if (!R() && this.O0 == null && (i = (ca7Var = this.P0).D) != 31 && i != 37 && i != 33 && i != 35 && i != 34 && i != 21 && i != 22 && !ca7Var.z4()) {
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

    public final boolean X() {
        ca7 ca7Var = this.P0;
        if (ca7Var != null) {
            TLRPC.Message message = ca7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
                return rjc.D(li7.s1(this.H).X1(Long.valueOf(this.P0.k.from_id.user_id)));
            }
            return false;
        }
        return false;
    }

    public final boolean Z() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.c2) {
            long j = tL_messageActionStarGiftOnchainOffer.offer_id;
            Long l = (Long) b08.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !b08.b.contains(Long.valueOf(j))) {
                int i = this.H;
                if (b08.k(i, j) || b08.m(i, j)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final CharSequence b0(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = b08.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = jh6.M0(2131749496, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = jh6.M0(2131749495, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = jh6.M0(2131749500, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.H).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? jh6.M0(2131749498, null) : max == 0 ? jh6.M0(2131749497, null) : am.V2(jh6.a0(null, null, 2131749534, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        jm1 jm1Var = this.f1;
        if (jm1Var != null) {
            jm1Var.x(this, reactionCount, z, f, f2);
        }
    }

    public final void c0(CharacterStyle characterStyle) {
        if (this.f1 != null && (characterStyle instanceof URLSpan)) {
            String url = ((URLSpan) characterStyle).getURL();
            if (url.startsWith("task")) {
                this.f1.l(this, this.P0.O1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.x;
                if (uRLSpan instanceof kgc) {
                    TLObject tLObject = ((kgc) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        zr4.n(this.f1.v(), -this.f1.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.x;
                if (uRLSpan2 instanceof kgc) {
                    TLObject tLObject2 = ((kgc) uRLSpan2).c;
                    if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                        this.f1.w((TLRPC.TL_chatInviteExported) tLObject2);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("game")) {
                this.f1.A(this, this.P0.O1());
            } else if (url.startsWith("http")) {
                v11.u(getContext(), url);
            } else {
                this.f1.H(Long.parseLong(url));
            }
        }
    }

    public final void d0() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
        ca7 ca7Var = this.P0;
        TLRPC.MessageAction messageAction = ca7Var.k.action;
        tL_premiumGiftOption.amount = messageAction.amount;
        tL_premiumGiftOption.months = messageAction.months;
        tL_premiumGiftOption.currency = messageAction.currency;
        String str = null;
        if (ca7Var != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !X()) {
            str = ((TLRPC.TL_messageActionGiftCode) this.P0.k.action).slug;
        }
        if (this.f1 != null) {
            am.f3(new xw0(this, tL_premiumGiftOption, str));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ca7 ca7Var;
        if (i == ru7.o1) {
            setSpoilersSuppressed(false);
        } else if (i != ru7.n4 && i != ru7.M3) {
            if (i == ru7.n1) {
                setSpoilersSuppressed(true);
            } else if (i != ru7.Z2 && i != ru7.I3 && i != ru7.a3) {
                if (i == ru7.A0) {
                    if (Objects.equals(objArr[0], djc.h(this.H).c0) && (ca7Var = this.P0) != null) {
                        h0(ca7Var, true);
                    }
                } else if (i == ru7.e4 && S()) {
                    this.r2 = null;
                    this.V = 0;
                    requestLayout();
                    invalidate();
                }
            } else {
                ca7 ca7Var2 = this.P0;
                if (ca7Var2 != null) {
                    h0(ca7Var2, true);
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
        TLRPC.Message message;
        ca7 ca7Var = this.P0;
        if (ca7Var != null && (message = ca7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            boolean z = messageAction instanceof TLRPC.TL_messageActionGiftStars;
            zeb zebVar = this.d0;
            if (z) {
                Context context = getContext();
                TLRPC.Message message2 = this.P0.k;
                int i = message2.date;
                TLRPC.Peer peer = message2.from_id;
                TLRPC.Peer peer2 = message2.peer_id;
                TLRPC.TL_messageActionGiftStars tL_messageActionGiftStars = (TLRPC.TL_messageActionGiftStars) message2.action;
                ewb ewbVar = zebVar.J;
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
                t7b.m1(context, false, 0L, this.H, starsTransaction, ewbVar);
            } else if (messageAction instanceof TLRPC.TL_messageActionPrizeStars) {
                Context context2 = getContext();
                TLRPC.Message message3 = this.P0.k;
                int i2 = message3.date;
                TLRPC.Peer peer3 = message3.from_id;
                TLRPC.Peer peer4 = message3.peer_id;
                TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) message3.action;
                ewb ewbVar2 = zebVar.J;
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
                t7b.m1(context2, false, 0L, this.H, starsTransaction2, ewbVar2);
            } else if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
                Context context3 = getContext();
                TLRPC.Message message4 = this.P0.k;
                int i3 = message4.date;
                TLRPC.Peer peer5 = message4.from_id;
                TLRPC.Peer peer6 = message4.peer_id;
                TLRPC.TL_messageActionGiftTon tL_messageActionGiftTon = (TLRPC.TL_messageActionGiftTon) message4.action;
                ewb ewbVar3 = zebVar.J;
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
                t7b.m1(context3, false, 0L, this.H, starsTransaction3, ewbVar3);
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                if (!((TLRPC.TL_messageActionStarGift) messageAction).forceIn) {
                    d3b d3bVar = new d3b(getContext(), this.H, ca7.B0(this.P0.k), this.g1, null);
                    d3bVar.i2(this.P0, null);
                    d3bVar.show();
                }
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                if (((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift.burned) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        ku2.u(null, 2131743454, m41.b0(S), 2131624021, 36);
                        return;
                    }
                    return;
                }
                d3b d3bVar2 = new d3b(getContext(), this.H, ca7.B0(this.P0.k), this.g1, null);
                d3bVar2.i2(this.P0, null);
                d3bVar2.show();
            } else if (messageAction instanceof TLRPC.TL_messageActionSetChatTheme) {
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        d3b d3bVar3 = new d3b(getContext(), this.H, 0L, this.g1, null);
                        d3bVar3.j2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                        d3bVar3.show();
                    }
                }
            }
        }
    }

    public final boolean f0(float f, float f2, po1 po1Var) {
        if (S() && !this.P0.P3() && !this.P0.k.premiumEffectWasPlayed) {
            float y = getY() + getPaddingTop() + getWalletActionTop();
            if (y >= f && y + am.M(140.0f) <= f2) {
                kxc kxcVar = this.I0;
                z99 z99Var = kxcVar.l;
                if (kxcVar.i0 && kxcVar.j0 == null) {
                    kxcVar.i0 = false;
                    kxcVar.k0 = po1Var;
                    kxcVar.K.e(true, 0.0f);
                    kxcVar.M = false;
                    kxcVar.N = 0L;
                    kxcVar.b();
                    kxcVar.g();
                    kxcVar.t = 18.0f;
                    kxcVar.u.f();
                    z99Var.P(true, 0.0f);
                    z99Var.start();
                    kxcVar.H = true;
                    float f3 = kxcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    kxcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    kxcVar.j0.setInterpolator(r63.h);
                    kxcVar.j0.addUpdateListener(new zn1(kxcVar, f3, (byte) 8));
                    kxcVar.j0.addListener(new ivc(kxcVar, (byte) 1));
                    kxcVar.j0.start();
                    kxcVar.a.invalidate();
                    this.P0.k.premiumEffectWasPlayed = true;
                    zk7.a0(this.H).a2(ca7.B0(this.P0.k), this.P0.k);
                    return true;
                }
            }
        }
        return false;
    }

    public final void g0(int i, boolean z, boolean z2) {
        String u;
        int i2 = this.Q0;
        if (i2 != i && i2 / 3600 != i / 3600) {
            if (z) {
                if (i == 2147483646) {
                    u = jh6.M0(2131748219, "MessageScheduledUntilOnline");
                } else {
                    u = jh6.a0("MessageScheduledOn", null, 2131748255, jh6.u(i, false));
                }
            } else {
                u = jh6.u(i, false);
            }
            this.Q0 = i;
            CharSequence charSequence = this.R0;
            if (charSequence == null || !TextUtils.equals(u, charSequence)) {
                this.R0 = u;
                this.r2 = null;
                k0(z2);
            }
        }
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public int getBoundsLeft() {
        if (R()) {
            int width = ((int) (getWidth() - (this.H0.T.f + am.M(8.0f)))) / 2;
            if (this.H0.p) {
                return width;
            }
            return Math.min(this.a1, width);
        } else if (U(this.P0)) {
            return zr8.g(getWidth(), this.i1, 2, this.j0 / 2);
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
        if (R()) {
            int M = ((int) ((this.H0.T.f + am.M(8.0f)) + getWidth())) / 2;
            if (this.H0.p) {
                return M;
            }
            return Math.max(this.b1, M);
        } else if (U(this.P0)) {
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

    public u97 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.Q0;
    }

    public jm1 getDelegate() {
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
    public ca7 getMessageObject() {
        return this.P0;
    }

    @Override
    public int getObserverTag() {
        return this.w;
    }

    public ImageReceiver getPhotoImage() {
        return this.I;
    }

    public tc9 getReactionsLayout() {
        return this.E0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public lm1 getTransitionParams() {
        return this.w2;
    }

    public float getWalletSlidingOffset() {
        return this.M0;
    }

    public final void h0(defpackage.ca7 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm1.h0(ca7, boolean):void");
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void i0(float f, int i) {
        this.w0 = true;
        this.v0 = i;
        this.t0 = f;
        this.u0 = 0.0f;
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

    public final void j0() {
        if (this.b2 != null && this.c2 && this.P0 != null) {
            boolean Z = Z();
            boolean z = this.e2;
            if (Z != z) {
                this.e2 = !z;
                final ca7 ca7Var = this.P0;
                post(new Runnable(this) {
                    public final mm1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        ca7 ca7Var2 = ca7Var;
                        mm1 mm1Var = this.b;
                        switch (b) {
                            case 0:
                                if (mm1Var.P0 == ca7Var2) {
                                    mm1Var.h0(ca7Var2, true);
                                    mm1Var.requestLayout();
                                    return;
                                }
                                return;
                            default:
                                if (mm1Var.P0 == ca7Var2) {
                                    mm1Var.h0(ca7Var2, true);
                                    mm1Var.requestLayout();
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
            HashMap hashMap = b08.a;
            int i = tL_messageActionStarGiftOnchainOffer.expires_at;
            int i2 = this.H;
            int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
            int i3 = this.d2;
            if (max <= 0) {
                if (i3 != 0) {
                    this.d2 = 0;
                    this.c2 = b08.i(i2, this.b2);
                    final ca7 ca7Var2 = this.P0;
                    post(new Runnable(this) {
                        public final mm1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            ca7 ca7Var22 = ca7Var2;
                            mm1 mm1Var = this.b;
                            switch (b) {
                                case 0:
                                    if (mm1Var.P0 == ca7Var22) {
                                        mm1Var.h0(ca7Var22, true);
                                        mm1Var.requestLayout();
                                        return;
                                    }
                                    return;
                                default:
                                    if (mm1Var.P0 == ca7Var22) {
                                        mm1Var.h0(ca7Var22, true);
                                        mm1Var.requestLayout();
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
                this.s1.a(this.s1.c, this.F1, b0(b08.d(this.b2), this.b2));
            }
            postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    public final void k0(boolean z) {
        if (getMeasuredWidth() != 0) {
            B(getMeasuredWidth(), this.R0);
            invalidate();
        }
        if (!this.C0) {
            if (z) {
                am.f3(new fm1(this, (byte) 5));
                return;
            } else {
                requestLayout();
                return;
            }
        }
        v();
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        jm1 jm1Var;
        super.onAttachedToWindow();
        this.i2 = true;
        this.I.I();
        setStarsPaused(false);
        if (this.r && (jm1Var = this.f1) != null && !jm1Var.f()) {
            z = true;
        } else {
            z = false;
        }
        this.r0 = an.update(0, this, z, this.r0, this.M);
        km1 km1Var = this.s1;
        if (km1Var != null) {
            km1Var.h = an.update(0, (View) km1Var.i, false, km1Var.h, km1Var.d);
        }
        int i = this.H;
        ru7.f(i).b(this, ru7.Z2);
        ru7.f(i).b(this, ru7.a3);
        ru7.f(i).b(this, ru7.I3);
        ru7.f(i).b(this, ru7.A0);
        ru7.f(i).b(this, ru7.e4);
        ru7.e().b(this, ru7.n4);
        ru7.e().b(this, ru7.M3);
        ca7 ca7Var = this.P0;
        if (ca7Var != null && ca7Var.D == 21) {
            h0(ca7Var, true);
        }
        f3b f3bVar = this.H0;
        if (f3bVar != null) {
            f3bVar.a();
        }
        tc9 tc9Var = this.E0;
        ArrayList arrayList = tc9Var.s;
        tc9Var.D = true;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((qc9) arrayList.get(i2)).a();
        }
        k6c k6cVar = this.n0;
        if (k6cVar != null) {
            k6cVar.a();
        }
        enb enbVar = this.O0;
        if (enbVar != null) {
            enbVar.d.N(enbVar.b);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i2 = false;
        int i = this.H;
        us3.q(i).v(this);
        this.I.K();
        setStarsPaused(true);
        this.C0 = false;
        an.release(this, this.r0);
        km1 km1Var = this.s1;
        if (km1Var != null) {
            an.release(km1Var.i, km1Var.h);
        }
        ru7.f(i).n(this, ru7.Z2);
        ru7.f(i).n(this, ru7.a3);
        ru7.f(i).n(this, ru7.I3);
        ru7.f(i).n(this, ru7.A0);
        ru7.f(i).n(this, ru7.e4);
        ru7.e().n(this, ru7.n4);
        ru7.e().n(this, ru7.M3);
        this.d0.g();
        this.w2.a = false;
        f3b f3bVar = this.H0;
        if (f3bVar != null) {
            f3bVar.S = false;
            f3bVar.d.K();
            f3bVar.e.b();
            k15 k15Var = f3bVar.y;
            k15Var.d.K();
            an.release((View) null, k15Var.q);
            k15Var.q = null;
        }
        this.E0.p();
        k6c k6cVar = this.n0;
        if (k6cVar != null) {
            k6cVar.b();
        }
        enb enbVar = this.O0;
        if (enbVar != null) {
            enbVar.d.N(null);
        }
    }

    @Override
    public void onDraw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        CharacterStyle[] characterStyleArr;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ca7 ca7Var = this.P0;
        if (TextUtils.isEmpty(this.R0) && ca7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.r2;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.R0)) {
                charSequence = this.R0;
            } else {
                charSequence = ca7Var.v;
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
        jxc jxcVar;
        RectF rectF = this.o0;
        this.T1.layout((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        kxc kxcVar = this.I0;
        if (kxcVar == null) {
            jxcVar = null;
        } else {
            jxcVar = kxcVar.m;
        }
        if (jxcVar != null) {
            jxcVar.layout(0, 0, am.M(42.0f), am.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm1.onMeasure(int, int):void");
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean p() {
        jm1 jm1Var = this.f1;
        if (jm1Var != null) {
            return jm1Var.e0(this, this.y0, this.z0);
        }
        return false;
    }

    public void setCustomText(CharSequence charSequence) {
        this.R0 = charSequence;
        if (charSequence != null) {
            k0(false);
        }
    }

    public void setDelegate(jm1 jm1Var) {
        this.f1 = jm1Var;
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

    public void setMessageObject(ca7 ca7Var) {
        h0(ca7Var, false);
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
            T();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        this.J0 = z;
        kxc kxcVar = this.I0;
        if (kxcVar != null) {
            kxcVar.n(z);
        }
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qxa) obj).invalidateSelf();
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.M0) + f);
        this.M0 = f;
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm1.v():void");
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.J && drawable != this.n && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final boolean w(android.view.MotionEvent r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm1.w(android.view.MotionEvent):boolean");
    }

    public final void x() {
        RectF rectF = this.c1;
        this.a1 = (int) Math.min(this.a1, rectF.left);
        this.b1 = (int) Math.max(this.b1, rectF.right);
    }

    public final boolean y(float f, int i) {
        tc9 tc9Var = this.E0;
        if (!tc9Var.H) {
            return false;
        }
        float y = getY() + tc9Var.c;
        if (y <= f || (y + tc9Var.m) - am.M(16.0f) >= i) {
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
        int M = this.i1 - am.M(16.0f);
        TextPaint textPaint = this.E1;
        textPaint.setTextSize(am.M(14.0f));
        TextPaint textPaint2 = this.F1;
        textPaint2.setTextSize(am.M(13.0f));
        TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.P0.k.action;
        int i = tL_messageActionGiftCode.months;
        TLRPC.Chat M02 = li7.s1(this.H).M0(Long.valueOf(-fi3.n(tL_messageActionGiftCode.boost_peer)));
        if (M02 == null) {
            str = null;
        } else {
            str = M02.title;
        }
        boolean z = tL_messageActionGiftCode.via_giveaway;
        if (tL_messageActionGiftCode.unclaimed) {
            M0 = jh6.M0(2131753163, "BoostingUnclaimedPrize");
        } else {
            M0 = jh6.M0(2131753529, "BoostingCongratulations");
        }
        if (i == 12) {
            G = jh6.G(1, "BoldYears", new Object[0]);
        } else {
            G = jh6.G(i, "BoldMonths", new Object[0]);
        }
        if (z) {
            if (tL_messageActionGiftCode.unclaimed) {
                spannableStringBuilder = new SpannableStringBuilder(am.V2(jh6.a0(null, null, 2131753153, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                xz6.s(null, null, 2131753162, new Object[]{G}, spannableStringBuilder);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(am.V2(jh6.a0(null, null, 2131753294, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                xz6.s(null, null, 2131753295, new Object[]{G}, spannableStringBuilder);
            }
        } else {
            if (str == null) {
                a0 = jh6.M0(2131753297, null);
            } else {
                a0 = jh6.a0("BoostingReceivedGiftFrom", null, 2131753298, str);
            }
            spannableStringBuilder = new SpannableStringBuilder(am.V2(a0));
            spannableStringBuilder.append((CharSequence) "\n\n");
            xz6.s(null, null, 2131753299, new Object[]{G}, spannableStringBuilder);
        }
        String M03 = jh6.M0(2131753296, "BoostingReceivedGiftOpenBtn");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        valueOf.setSpan(new dgc(am.o()), 0, valueOf.length(), 33);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        this.j1 = new StaticLayout(valueOf, textPaint, M, alignment, 1.1f, 0.0f, false);
        this.m1 = null;
        this.l1 = null;
        km1 km1Var = this.s1;
        if (km1Var != null) {
            an.release(km1Var.i, km1Var.h);
        }
        km1 km1Var2 = new km1(this);
        this.s1 = km1Var2;
        km1Var2.a(M, textPaint2, spannableStringBuilder);
        SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
        valueOf2.setSpan(new dgc(am.o()), 0, valueOf2.length(), 33);
        this.o1 = false;
        this.p1 = 0;
        this.w1 = null;
        StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) N("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
        this.x1 = staticLayout;
        this.y1 = true;
        this.D1 = Y(staticLayout);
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

    public mm1(Context context) {
        this(null, context, false);
    }
}
