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
public class pm1 extends rg0 implements us3, zu7, cq5 {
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
    public final cd9 E0;
    public final TextPaint E1;
    public boolean F;
    public float F0;
    public final TextPaint F1;
    public boolean G;
    public float G0;
    public final TextPaint G1;
    public final int H;
    public j3b H0;
    public TLRPC.Document H1;
    public final ImageReceiver I;
    public txc I0;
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
    public final cf1 N1;
    public int O;
    public inb O0;
    public boolean O1;
    public StaticLayout P;
    public pa7 P0;
    public ColorMatrixColorFilter P1;
    public int Q;
    public int Q0;
    public CornerPathEffect Q1;
    public int R;
    public CharSequence R0;
    private Path R1;
    public int S;
    public r25 S0;
    public dtb S1;
    public int T;
    public int T0;
    public final View T1;
    public int U;
    public int U0;
    private Path U1;
    public int V;
    public Paint V0;
    public final n3b V1;
    public boolean W;
    public TextPaint W0;
    public int W1;
    public final ArrayList X0;
    public final ArrayList X1;
    public final ArrayList Y0;
    public qd Y1;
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
    public final efb d0;
    public boolean d1;
    public int d2;
    public int e;
    public boolean e0;
    public boolean e1;
    public boolean e2;
    public int f;
    public boolean f0;
    public mm1 f1;
    public x25 f2;
    public boolean g0;
    public final iwb g1;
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
    public dtb l1;
    private final Path l2;
    public boolean m0;
    public StaticLayout m1;
    public final float[] m2;
    public qg6 n;
    public q6c n0;
    public boolean n1;
    public final float[] n2;
    public final RectF o0;
    public boolean o1;
    private final Path o2;
    public final ArrayList p0;
    public int p1;
    public final int[] p2;
    public final Stack q0;
    public final gn q1;
    public int q2;
    public final boolean r;
    public xm r0;
    public xo3 r1;
    public SpannableStringBuilder r2;
    public View s;
    public TextPaint s0;
    public nm1 s1;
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
    public dtb w1;
    public final om1 w2;
    public URLSpan x;
    public ws5 x0;
    public StaticLayout x1;
    public wxa y;
    public float y0;
    public boolean y1;
    public float z0;
    public TextPaint z1;

    static {
        HashMap hashMap = new HashMap();
        x2 = hashMap;
        k10.r(1, hashMap, "1⃣", 3, "2⃣");
        k10.r(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public pm1(iwb iwbVar, Context context, boolean z) {
        super(context);
        this.h = new e61(this);
        int i = njc.t0;
        this.H = i;
        efb efbVar = new efb(null, false);
        this.d0 = efbVar;
        this.m0 = true;
        this.o0 = new RectF();
        this.p0 = new ArrayList();
        this.q0 = new Stack();
        this.E0 = new cd9(this);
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
        this.q1 = new gn(this, 0L, 320L, t63.h);
        this.y1 = true;
        TextPaint textPaint = new TextPaint(1);
        this.E1 = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.F1 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.G1 = textPaint3;
        this.J1 = new RadialProgress2(this, null);
        this.N1 = new cf1(this, (byte) 4);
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
        this.w2 = new om1(this);
        efbVar.a = false;
        this.r = z;
        this.g1 = iwbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.q0(bm.u / 2);
        this.L = new zc0((iwb) null);
        this.w = ws3.q(i).k();
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        View view = new View(context);
        this.T1 = view;
        view.setBackground(nwb.f0(nwb.r1(0.1f, -16777216), 7, bm.M(16.0f)));
        view.setVisibility(8);
        addView(view);
        n3b n3bVar = new n3b(10);
        this.V1 = n3bVar;
        n3bVar.N = 100;
        n3bVar.I = false;
        n3bVar.L = true;
        n3bVar.G = false;
        n3bVar.J = true;
        n3bVar.H = true;
        n3bVar.r = (byte) 1;
        n3bVar.w = 0.98f;
        n3bVar.v = 0.98f;
        n3bVar.u = 0.98f;
        n3bVar.g = false;
        n3bVar.o = 0.0f;
        n3bVar.x = (short) 750;
        n3bVar.y = (short) 750;
        n3bVar.c();
    }

    public static SpannableStringBuilder E(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.I2(str, false, bm.M(6.0f), -bm.M(1.3f), 0.8f, 2131231201));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new wh3(bm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            hm1.j();
            spannableStringBuilder.setSpan(hm1.g(bm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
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
        return bm.M(11.0f) + this.S + this.O;
    }

    private void setStarsPaused(boolean z) {
        n3b n3bVar = this.V1;
        boolean z2 = n3bVar.g;
        ArrayList arrayList = n3bVar.n;
        if (z == z2) {
            return;
        }
        n3bVar.g = z;
        if (z) {
            n3bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m3b m3bVar = (m3b) arrayList.get(i);
            m3bVar.a = (System.currentTimeMillis() - n3bVar.Q) + m3bVar.a;
        }
        invalidate();
    }

    public final void A(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        ?? r4;
        int i3;
        int a;
        CharSequence charSequence4 = charSequence2;
        int M = i2 - bm.M(16.0f);
        pa7 pa7Var = this.P0;
        if (pa7Var != null && pa7Var.D == 30) {
            M -= bm.M(16.0f);
        }
        int i4 = M;
        if (charSequence != null) {
            pa7 pa7Var2 = this.P0;
            TextPaint textPaint = this.E1;
            if (pa7Var2 != null && pa7Var2.D == 30) {
                textPaint.setTextSize(bm.M(14.0f));
            } else {
                textPaint.setTextSize(bm.M(16.0f));
            }
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new pgc(bm.o()), 0, valueOf.length(), 33);
            r4 = 0;
            this.j1 = new StaticLayout(valueOf, textPaint, i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            r4 = 0;
            this.j1 = null;
        }
        this.m1 = null;
        if (spannableStringBuilder != null) {
            dtb dtbVar = new dtb(spannableStringBuilder, 10.0f, null);
            this.l1 = dtbVar;
            dtbVar.a.linkColor = -1;
        } else {
            this.l1 = null;
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        TextPaint textPaint2 = this.F1;
        if (tL_messageActionStarGiftOnchainOffer != null) {
            textPaint2.setTextSize(N("paintChatActionText").getTextSize());
        } else {
            pa7 pa7Var3 = this.P0;
            if (pa7Var3 != null) {
                if (pa7Var3.D == 35) {
                    textPaint2.setTextSize(bm.M(14.3f));
                } else if (W() || (i3 = this.P0.D) == 30 || i3 == 18 || i3 == 31 || i3 == 37 || i3 == 33) {
                    textPaint2.setTextSize(bm.M(13.0f));
                }
            }
            textPaint2.setTextSize(bm.M(15.0f));
        }
        int M2 = i4 - bm.M(12.0f);
        pa7 pa7Var4 = this.P0;
        if (pa7Var4 != null && pa7Var4.D == 22 && pa7.B0(pa7Var4.k) >= 0 && (a = yl5.a(charSequence4, textPaint2)) < M2 && a > M2 / 5.0f) {
            M2 = a;
        }
        nm1 nm1Var = this.s1;
        if (charSequence4 == null) {
            if (nm1Var != null) {
                bn.release(nm1Var.i, nm1Var.h);
                this.s1 = null;
            }
            this.o1 = r4;
        } else {
            if (nm1Var == null) {
                this.s1 = new nm1(this);
            }
            try {
                charSequence4 = dy3.m(charSequence4, textPaint2.getFontMetricsInt(), r4, null, r4);
            } catch (Exception unused) {
            }
            this.s1.a(M2, textPaint2, charSequence4);
            if (z && this.s1.d.getLineCount() > 3) {
                this.o1 = !this.n1;
                this.p1 = this.s1.d.getLineBottom(2);
                this.w1 = new dtb(kh6.M0(2131750217, null), textPaint2.getTextSize() / bm.p, bm.o());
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
                nm1 nm1Var2 = this.s1;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(r4, lineEnd);
                }
                nm1Var2.a(M2, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new pgc(bm.o()), r4, valueOf2.length(), 33);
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
                this.Q1 = new CornerPathEffect(bm.M(5.0f));
            }
            if (this.R1 == null) {
                Path path = new Path();
                this.R1 = path;
                x25.d(path, 1.35f, r4);
            }
            dtb dtbVar2 = new dtb(str, i, bm.o());
            this.S1 = dtbVar2;
            dtbVar2.p = bm.M(62.0f);
            return;
        }
        this.R1 = null;
        this.S1 = null;
    }

    public final void B(int r21, java.lang.CharSequence r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm1.B(int, java.lang.CharSequence):void");
    }

    public final void F(Canvas canvas, boolean z) {
        pm1 pm1Var;
        Paint paint;
        Paint paint2;
        iwb iwbVar;
        float f;
        float f2;
        float f3;
        float f4;
        iwb iwbVar2;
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
        nm1 nm1Var;
        int i4;
        float M;
        txc txcVar;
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
        pm1 pm1Var2 = this;
        if (pm1Var2.r) {
            if (!pm1Var2.Q() || z) {
                if (!pm1Var2.Q() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        Paint N = pm1Var2.N("paintChatActionBackground");
        Paint N2 = pm1Var2.N("paintChatActionBackgroundDarken");
        pm1Var2.s0 = (TextPaint) pm1Var2.N("paintChatActionText");
        int i19 = pm1Var2.T0;
        iwb iwbVar3 = pm1Var2.g1;
        if (i19 >= 0) {
            int w0 = nwb.w0(i19, iwbVar3);
            if (pm1Var2.V0 == null) {
                Paint paint6 = new Paint(1);
                pm1Var2.V0 = paint6;
                paint6.setColor(w0);
                TextPaint textPaint = new TextPaint(1);
                pm1Var2.W0 = textPaint;
                textPaint.setTypeface(bm.o());
                pm1Var2.W0.setTextSize(bm.M(Math.max(16, bna.R0) - 2));
                pm1Var2.W0.setColor(nwb.w0(pm1Var2.U0, iwbVar3));
            }
            N = pm1Var2.V0;
            pm1Var2.s0 = pm1Var2.W0;
        }
        if (pm1Var2.d1) {
            pm1Var2.d1 = false;
            pm1Var2.a1 = pm1Var2.getWidth();
            pm1Var2.b1 = 0;
            Path path = pm1Var2.Z0;
            StaticLayout staticLayout2 = pm1Var2.M;
            int measuredWidth = pm1Var2.getMeasuredWidth() / 2;
            int M3 = bm.M(4.0f);
            f2 = 6.0f;
            ArrayList arrayList3 = pm1Var2.X0;
            arrayList3.clear();
            if (staticLayout2 == null) {
                lineCount = 0;
            } else {
                lineCount = staticLayout2.getLineCount();
            }
            f3 = 8.0f;
            int M4 = bm.M(11.0f);
            f = 4.0f;
            int M5 = bm.M(8.0f);
            int i20 = 0;
            f4 = 2.0f;
            int i21 = 0;
            while (i20 < lineCount) {
                iwb iwbVar4 = iwbVar3;
                int ceil = (int) Math.ceil(staticLayout2.getLineWidth(i20));
                if (i20 != 0 && (i18 = i21 - ceil) > 0) {
                    i16 = ceil;
                    if (i18 <= (M4 * 1.5f) + M5) {
                        i17 = i21;
                        i20 = bh4.g(i17, i20, 1, arrayList3);
                        i21 = i17;
                        iwbVar3 = iwbVar4;
                    }
                } else {
                    i16 = ceil;
                }
                i17 = i16;
                i20 = bh4.g(i17, i20, 1, arrayList3);
                i21 = i17;
                iwbVar3 = iwbVar4;
            }
            iwbVar = iwbVar3;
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
            int M6 = bm.M(3.0f);
            int M7 = bm.M(6.0f);
            int i24 = M4 - M6;
            ArrayList arrayList4 = pm1Var2.Y0;
            arrayList4.clear();
            path.reset();
            float f10 = measuredWidth;
            path.moveTo(f10, M3);
            int i25 = i21;
            int i26 = 0;
            int i27 = 0;
            while (true) {
                rectF2 = pm1Var2.c1;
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
                    i30 = bm.M(3.0f) + i30;
                }
                if (i27 == i29 || intValue2 > i11) {
                    i30 = bm.M(3.0f) + i30;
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
                    M3 -= bm.M(3.0f);
                    i30 -= bm.M(3.0f);
                }
                if (i27 != 0 && intValue2 < i25) {
                    M3 -= bm.M(3.0f);
                    i30 -= bm.M(3.0f);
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
                pm1Var2 = this;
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
                pm1Var = this;
                rectF2.left = (f17 - (pm1Var.N / 2.0f)) - bm.M(17.0f);
                rectF2.top = M3;
                rectF2.right = (pm1Var.N / 2.0f) + f17 + bm.M(17.0f);
                rectF2.bottom = bm.M(28.0f) + M3 + pm1Var.O + pm1Var.Q;
                pm1Var.Z0.reset();
                pm1Var.Z0.addRoundRect(rectF2, bm.M(15.0f), bm.M(15.0f), Path.Direction.CW);
                pm1Var.Z0.close();
            } else {
                pm1Var = this;
            }
        } else {
            pm1Var = pm1Var2;
            paint = N;
            paint2 = N2;
            iwbVar = iwbVar3;
            f = 4.0f;
            f2 = 6.0f;
            f3 = 8.0f;
            f4 = 2.0f;
        }
        if (!pm1Var.w0) {
            pm1Var.v0 = ((ViewGroup) pm1Var.getParent()).getMeasuredHeight();
        }
        if (iwbVar != null) {
            iwbVar2 = iwbVar;
            iwbVar2.c(pm1Var.u0, pm1Var.t0 + bm.M(f), pm1Var.getMeasuredWidth(), pm1Var.v0);
        } else {
            iwbVar2 = iwbVar;
            nwb.q(pm1Var.u0, pm1Var.t0 + bm.M(f), pm1Var.getMeasuredWidth(), pm1Var.v0);
        }
        boolean z2 = pm1Var instanceof ps1;
        if (z2 && !nwb.i1(iwbVar2)) {
            f5 = 0.75f;
        } else {
            f5 = 1.0f;
        }
        if (z && (pm1Var.getAlpha() != 1.0f || z2)) {
            i = paint.getAlpha();
            i2 = paint2.getAlpha();
            paint4 = paint;
            paint4.setAlpha((int) (pm1Var.getAlpha() * i * f5));
            paint3 = paint2;
            paint3.setAlpha((int) (pm1Var.getAlpha() * i2 * f5));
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
        pa7 pa7Var = pm1Var.P0;
        Paint paint8 = pm1Var.h2;
        if (pa7Var != null && pa7Var.j2) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawPath(pm1Var.Z0, paint4);
            if (pm1Var.Q() && paint3.getAlpha() > 0) {
                canvas2.drawPath(pm1Var.Z0, paint3);
            }
            if (pm1Var.g2 > 0.0f) {
                int alpha = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (pm1Var.getAlpha() * alpha));
                }
                canvas2.drawPath(pm1Var.Z0, paint8);
                paint8.setAlpha(alpha);
            }
        }
        if (pm1Var.S()) {
            int width = pm1Var.getWidth();
            pm1Var.I0.getClass();
            float M8 = (width - bm.M(206.0f)) / f4;
            float walletActionTop = pm1Var.getWalletActionTop();
            pm1Var.I0.getClass();
            float M9 = bm.M(206.0f) + M8;
            if (pm1Var.I0.q0 == null) {
                M2 = bm.M(140.0f);
                f6 = 140.0f;
                f7 = 20.0f;
            } else {
                f6 = 140.0f;
                f7 = 20.0f;
                M2 = bm.M(150.0f) + ((int) Math.ceil(txcVar.q0.h()));
            }
            RectF rectF3 = pm1Var.N0;
            rectF3.set(M8, walletActionTop, M9, M2 + walletActionTop);
            canvas2.save();
            pm1Var.I0.c(canvas2, M8, walletActionTop);
            canvas2.drawRoundRect(rectF3, bm.M(f7), bm.M(f7), paint4);
            if (pm1Var.Q() && paint3.getAlpha() > 0) {
                canvas2.drawRoundRect(rectF3, bm.M(f7), bm.M(f7), paint3);
            }
            f8 = 0.0f;
            if (pm1Var.g2 > 0.0f) {
                int alpha2 = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (pm1Var.getAlpha() * alpha2));
                }
                canvas2.drawRoundRect(rectF3, bm.M(f7), bm.M(f7), paint8);
                paint8.setAlpha(alpha2);
            }
            canvas2.restore();
        } else {
            f6 = 140.0f;
            f7 = 20.0f;
            f8 = 0.0f;
        }
        pa7 pa7Var2 = pm1Var.P0;
        if (pm1Var.R()) {
            float M10 = pm1Var.H0.T.f + bm.M(f3);
            float width2 = (pm1Var.getWidth() - M10) / f4;
            if (pm1Var.H0.p) {
                M = f8;
            } else {
                M = bm.M(12.0f) + pm1Var.S + pm1Var.O;
            }
            RectF rectF4 = bm.P;
            rectF4.set(width2, M, M10 + width2, pm1Var.H0.P + M + bm.M(f3));
            RectF rectF5 = pm1Var.M1;
            if (rectF5 == null) {
                rectF5 = new RectF();
                pm1Var.M1 = rectF5;
            }
            rectF5.set(rectF4);
            canvas2.drawRoundRect(pm1Var.M1, bm.M(16.0f), bm.M(16.0f), paint4);
            if (pm1Var.Q()) {
                canvas2.drawRoundRect(pm1Var.M1, bm.M(16.0f), bm.M(16.0f), paint3);
            }
        } else if (pm1Var.O0 != null) {
            float M11 = bm.M(174.0f);
            inb inbVar = pm1Var.O0;
            inbVar.getClass();
            int M12 = bm.M(f6) + ((int) inbVar.f.h());
            if (inbVar.i) {
                i4 = bm.M(40.0f);
            } else {
                i4 = 0;
            }
            float f18 = M12 + i4;
            float width3 = (pm1Var.getWidth() - M11) / f4;
            RectF rectF6 = pm1Var.M1;
            if (rectF6 == null) {
                rectF6 = new RectF();
                pm1Var.M1 = rectF6;
            }
            rectF6.set(width3, bm.M(f), M11 + width3, bm.M(f) + f18);
            canvas2.drawRoundRect(pm1Var.M1, bm.M(16.0f), bm.M(16.0f), paint4);
            if (pm1Var.Q()) {
                canvas2.drawRoundRect(pm1Var.M1, bm.M(16.0f), bm.M(16.0f), paint3);
            }
        } else if (pm1Var.U(pa7Var2)) {
            float width4 = (pm1Var.getWidth() - pm1Var.i1) / f4;
            float f19 = pm1Var.S + pm1Var.O;
            if (pm1Var.W()) {
                float M13 = f19 + bm.M(f);
                rectF = bm.P;
                rectF.set(width4, M13, pm1Var.i1 + width4, pm1Var.e + M13);
            } else {
                float M14 = f19 + bm.M(12.0f);
                rectF = bm.P;
                float f20 = pm1Var.i1;
                rectF.set(width4, M14, width4 + f20, f20 + M14 + pm1Var.K1);
            }
            if (pa7Var2 != null && pa7Var2.D == 18 && !pm1Var.o1 && (nm1Var = pm1Var.s1) != null && pm1Var.p1 > 0) {
                rectF.bottom = j07.B(1.0f, pm1Var.q1.c, nm1Var.d.getHeight() - pm1Var.p1, rectF.bottom);
            }
            RectF rectF7 = pm1Var.M1;
            if (rectF7 == null) {
                rectF7 = new RectF();
                pm1Var.M1 = rectF7;
            }
            rectF7.set(rectF);
            if (pa7Var2 != null && (((i3 = pa7Var2.D) == 33 || i3 == 35) && pm1Var.Y1 != null)) {
                float[] fArr = pm1Var.m2;
                Arrays.fill(fArr, bm.M(16.0f));
                float M15 = bm.M(f2);
                fArr[7] = M15;
                fArr[6] = M15;
                fArr[5] = M15;
                fArr[4] = M15;
                pm1Var.l2.rewind();
                pm1Var.l2.addRoundRect(pm1Var.M1, fArr, Path.Direction.CW);
                canvas2.drawPath(pm1Var.l2, paint4);
                if (pm1Var.Q()) {
                    canvas2.drawPath(pm1Var.l2, paint3);
                }
            } else {
                canvas2.drawRoundRect(pm1Var.M1, bm.M(f7), bm.M(f7), paint4);
                if (pm1Var.Q()) {
                    canvas2.drawRoundRect(pm1Var.M1, bm.M(f7), bm.M(f7), paint3);
                }
            }
        }
        if (i >= 0) {
            paint4.setAlpha(i);
            paint3.setAlpha(i2);
        }
    }

    public final void G(Canvas canvas) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.f2 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            ImageReceiver imageReceiver = this.I;
            float M = (imageReceiver.M0 - bm.M(10.0f)) - bm.M(1.7f);
            int M2 = (int) (((((imageReceiver.L0 + imageReceiver.N0) + bm.M(10.0f)) + bm.M(1.9805f)) + bm.M(48.0f)) - bm.M(40.800003f));
            int i = (int) M;
            this.f2.setBounds(M2 - bm.M(39.0f), i, M2, bm.M(42.6f) + i);
            this.f2.draw(canvas);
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
        canvas2.translate(this.j0 / 2.0f, getPaddingTop());
        canvas2.save();
        canvas2.translate(this.T, this.S);
        StaticLayout staticLayout = this.M;
        xm xmVar = this.r0;
        if (staticLayout != null) {
            colorFilter = L(staticLayout.getPaint().getColor());
        } else {
            colorFilter = null;
        }
        bn.drawAnimatedEmojis(canvas2, staticLayout, xmVar, 0.0f, this.p0, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
        canvas2.restore();
        float f5 = 4.0f;
        if (R()) {
            canvas2.save();
            j3b j3bVar = this.H0;
            float width = (getWidth() - j3bVar.T.f) / 2.0f;
            if (j3bVar.p) {
                M = bm.M(4.0f);
            } else {
                M = bm.M(16.0f) + this.S + this.O;
            }
            canvas2.translate(width, M);
            this.H0.c(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
        q6c q6cVar = this.n0;
        iwb iwbVar = this.g1;
        if (q6cVar != null) {
            float alpha = getAlpha();
            if (iwbVar != null) {
                iwbVar.c(this.u0, this.t0 + 0.0f, getMeasuredWidth(), this.v0);
            } else {
                nwb.q(this.u0, this.t0 + 0.0f, getMeasuredWidth(), this.v0);
            }
            this.n0.c(canvas, getWidth(), this.j0, 0.0f, 1.0f, alpha, this.m0);
            canvas2 = canvas;
        }
        ArrayList arrayList = this.X1;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (iwbVar != null) {
                iwbVar.c(this.u0, this.t0 + bm.M(4.0f), getMeasuredWidth(), this.v0);
            } else {
                nwb.q(this.u0, this.t0 + bm.M(4.0f), getMeasuredWidth(), this.v0);
            }
            float width2 = (getWidth() - this.i1) / 2.0f;
            float M2 = bm.M(4.0f) + bm.M(4.0f) + this.S + this.O + this.e;
            float M3 = (this.i1 - bm.M(4.0f)) / 2.0f;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                eq0 eq0Var = (eq0) arrayList.get(i4);
                float b = eq0Var.b();
                float M4 = ((bm.M(f5) + M3) * i4) + width2;
                float f6 = M4 + M3;
                RectF rectF = this.c1;
                rectF.set(M4, M2, f6, eq0Var.f + M2);
                canvas2.save();
                if (b != 1.0f) {
                    f = f5;
                    canvas2.scale(b, b, rectF.centerX(), rectF.centerY());
                } else {
                    f = f5;
                }
                float[] fArr = this.n2;
                Arrays.fill(fArr, bm.M(Math.min(6.75f, bna.T0)));
                if ((eq0Var.g & 9) == 9) {
                    float M5 = bm.M(bna.T0);
                    fArr[7] = M5;
                    fArr[6] = M5;
                }
                if ((eq0Var.g & 10) == 10) {
                    float M6 = bm.M(bna.T0);
                    fArr[5] = M6;
                    fArr[4] = M6;
                }
                this.o2.rewind();
                this.o2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas2.drawPath(this.o2, N("paintChatActionBackground"));
                if (Q()) {
                    canvas2.drawPath(this.o2, nwb.h2);
                }
                canvas2.save();
                canvas2.clipPath(this.o2);
                pg0 pg0Var = eq0Var.s;
                if (pg0Var != null) {
                    int i5 = (int) M2;
                    pg0Var.setBounds((int) M4, i5, (int) f6, eq0Var.f + i5);
                    eq0Var.s.setAlpha(255);
                    eq0Var.s.draw(canvas2);
                }
                canvas2.restore();
                canvas2.save();
                if (eq0Var.t != null) {
                    i = bm.M(26.0f);
                } else {
                    i = 0;
                }
                float j = eq0Var.h.j();
                if (eq0Var.t != null) {
                    i2 = bm.M(f);
                } else {
                    i2 = 0;
                }
                float f7 = i;
                float y = nq1.y(M3 - (j + i2), f7, f4, M4);
                Drawable drawable = eq0Var.t;
                if (drawable != null) {
                    int i6 = (int) y;
                    f2 = f4;
                    drawable.setBounds(i6, (int) (((eq0Var.f - bm.M(24.0f)) / f4) + M2), bm.M(24.0f) + i6, bm.M(24.0f) + ((int) (((eq0Var.f - bm.M(24.0f)) / f2) + M2)));
                    Drawable drawable2 = eq0Var.t;
                    if (eq0Var.m) {
                        i3 = 128;
                    } else {
                        i3 = 255;
                    }
                    drawable2.setAlpha(i3);
                    eq0Var.t.draw(canvas2);
                    y += f7;
                } else {
                    f2 = f4;
                }
                eq0Var.h.p = Math.max(1, (((int) M3) - bm.M(15.0f)) - i);
                dtb dtbVar = eq0Var.h;
                float M7 = (bm.M(40.0f) / f2) + M2;
                if (eq0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                dtbVar.f(canvas2, y, M7, f3);
                canvas2.restore();
                canvas2.restore();
                i4++;
                f5 = f;
                f4 = f2;
            }
        }
    }

    public final void I(Canvas canvas, boolean z) {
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
            iwb iwbVar = this.g1;
            if (iwbVar != null) {
                iwbVar.c(this.u0, this.t0 + bm.M(4.0f), getMeasuredWidth(), this.v0);
            } else {
                nwb.q(this.u0, this.t0 + bm.M(4.0f), getMeasuredWidth(), this.v0);
            }
            pa7 pa7Var = this.P0;
            if (pa7Var != null && pa7Var.P5()) {
                cd9 cd9Var = this.E0;
                cd9Var.getClass();
                cd9Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                om1 om1Var = this.w2;
                if (om1Var.b) {
                    f2 = om1Var.c;
                }
                cd9Var.d(canvas2, f2, num);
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

    public final int M(pa7 pa7Var) {
        int i;
        int i2 = this.h1;
        int i3 = pa7Var.D;
        if (i3 == 37) {
            i2 = bm.M(52.0f);
        } else if (i3 == 21 || W()) {
            i2 = bm.M(78.0f);
        }
        if (!V() && (i = pa7Var.D) != 34 && i != 35) {
            return i2;
        }
        return 0;
    }

    public Paint N(String str) {
        Paint paint;
        iwb iwbVar = this.g1;
        if (iwbVar != null) {
            paint = iwbVar.e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return nwb.U0(str);
    }

    @Override
    public final void O(String str) {
        TLRPC.PhotoSize photoSize;
        pa7 pa7Var = this.P0;
        if (pa7Var != null && pa7Var.D == 11) {
            int size = pa7Var.p0.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    photoSize = (TLRPC.PhotoSize) pa7Var.p0.get(i);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                    i++;
                } else {
                    photoSize = null;
                    break;
                }
            }
            this.I.Z(this.x0, "g", ws5.f(photoSize, pa7Var.n0), "50_50_b", this.L, 0L, null, pa7Var, 1);
            ws3.q(this.H).v(this);
        }
    }

    public final float P(pa7 pa7Var) {
        xi7 s1;
        String str;
        if (pa7Var != null) {
            try {
                if (pa7Var.D == 22 && (str = (s1 = xi7.s1(this.H)).L2) != null && TextUtils.equals(pa7Var.k.action.wallpaper.uploadingImage, str)) {
                    return s1.M2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                mf4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean Q() {
        if (this.V0 == null) {
            iwb iwbVar = this.g1;
            if (iwbVar != null) {
                if (iwbVar.h()) {
                    return true;
                }
                return false;
            } else if (nwb.d1()) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final boolean R() {
        j3b j3bVar = this.H0;
        if (j3bVar != null && j3bVar.Q != null) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        TLRPC.Message message;
        pa7 pa7Var = this.P0;
        if (pa7Var != null && (message = pa7Var.k) != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return true;
        }
        return false;
    }

    public final void T() {
        mm1 mm1Var = this.f1;
        if (mm1Var != null && mm1Var.f()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean U(pa7 pa7Var) {
        if (pa7Var != null) {
            int i = pa7Var.D;
            if (i == 30 || i == 18 || i == 25 || W()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean V() {
        TLRPC.Message message;
        pa7 pa7Var = this.P0;
        if (pa7Var != null && (message = pa7Var.k) != null && (message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) {
            return true;
        }
        return false;
    }

    public final boolean W() {
        pa7 pa7Var;
        int i;
        if (!R() && this.O0 == null && (i = (pa7Var = this.P0).D) != 31 && i != 37 && i != 33 && i != 35 && i != 34 && i != 21 && i != 22 && !pa7Var.z4()) {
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
        pa7 pa7Var = this.P0;
        if (pa7Var != null) {
            TLRPC.Message message = pa7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
                return bkc.D(xi7.s1(this.H).X1(Long.valueOf(this.P0.k.from_id.user_id)));
            }
            return false;
        }
        return false;
    }

    public final boolean Z() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        if (tL_messageActionStarGiftOnchainOffer != null && this.c2) {
            long j = tL_messageActionStarGiftOnchainOffer.offer_id;
            Long l = (Long) o08.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !o08.b.contains(Long.valueOf(j))) {
                int i = this.H;
                if (o08.k(i, j) || o08.m(i, j)) {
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
        HashMap hashMap = o08.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = kh6.M0(2131749504, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = kh6.M0(2131749503, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = kh6.M0(2131749508, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.H).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? kh6.M0(2131749506, null) : max == 0 ? kh6.M0(2131749505, null) : bm.V2(kh6.a0(null, null, 2131749542, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
        mm1 mm1Var = this.f1;
        if (mm1Var != null) {
            mm1Var.x(this, reactionCount, z, f, f2);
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
                if (uRLSpan instanceof wgc) {
                    TLObject tLObject = ((wgc) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        bs4.n(this.f1.v(), -this.f1.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.x;
                if (uRLSpan2 instanceof wgc) {
                    TLObject tLObject2 = ((wgc) uRLSpan2).c;
                    if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                        this.f1.w((TLRPC.TL_chatInviteExported) tLObject2);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("game")) {
                this.f1.B(this, this.P0.O1());
            } else if (url.startsWith("http")) {
                v11.u(getContext(), url);
            } else {
                this.f1.H(Long.parseLong(url));
            }
        }
    }

    public final void d0() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
        pa7 pa7Var = this.P0;
        TLRPC.MessageAction messageAction = pa7Var.k.action;
        tL_premiumGiftOption.amount = messageAction.amount;
        tL_premiumGiftOption.months = messageAction.months;
        tL_premiumGiftOption.currency = messageAction.currency;
        String str = null;
        if (pa7Var != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !X()) {
            str = ((TLRPC.TL_messageActionGiftCode) this.P0.k.action).slug;
        }
        if (this.f1 != null) {
            bm.f3(new cw0(this, tL_premiumGiftOption, str));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pa7 pa7Var;
        if (i == dv7.o1) {
            setSpoilersSuppressed(false);
        } else if (i != dv7.n4 && i != dv7.M3) {
            if (i == dv7.n1) {
                setSpoilersSuppressed(true);
            } else if (i != dv7.Z2 && i != dv7.I3 && i != dv7.a3) {
                if (i == dv7.A0) {
                    if (Objects.equals(objArr[0], njc.h(this.H).c0) && (pa7Var = this.P0) != null) {
                        h0(pa7Var, true);
                    }
                } else if (i == dv7.e4 && S()) {
                    this.r2 = null;
                    this.V = 0;
                    requestLayout();
                    invalidate();
                }
            } else {
                pa7 pa7Var2 = this.P0;
                if (pa7Var2 != null) {
                    h0(pa7Var2, true);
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
        pa7 pa7Var = this.P0;
        if (pa7Var != null && (message = pa7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            boolean z = messageAction instanceof TLRPC.TL_messageActionGiftStars;
            efb efbVar = this.d0;
            if (z) {
                Context context = getContext();
                TLRPC.Message message2 = this.P0.k;
                int i = message2.date;
                TLRPC.Peer peer = message2.from_id;
                TLRPC.Peer peer2 = message2.peer_id;
                TLRPC.TL_messageActionGiftStars tL_messageActionGiftStars = (TLRPC.TL_messageActionGiftStars) message2.action;
                iwb iwbVar = efbVar.J;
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
                y7b.l1(context, false, 0L, this.H, starsTransaction, iwbVar);
            } else if (messageAction instanceof TLRPC.TL_messageActionPrizeStars) {
                Context context2 = getContext();
                TLRPC.Message message3 = this.P0.k;
                int i2 = message3.date;
                TLRPC.Peer peer3 = message3.from_id;
                TLRPC.Peer peer4 = message3.peer_id;
                TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) message3.action;
                iwb iwbVar2 = efbVar.J;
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
                y7b.l1(context2, false, 0L, this.H, starsTransaction2, iwbVar2);
            } else if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
                Context context3 = getContext();
                TLRPC.Message message4 = this.P0.k;
                int i3 = message4.date;
                TLRPC.Peer peer5 = message4.from_id;
                TLRPC.Peer peer6 = message4.peer_id;
                TLRPC.TL_messageActionGiftTon tL_messageActionGiftTon = (TLRPC.TL_messageActionGiftTon) message4.action;
                iwb iwbVar3 = efbVar.J;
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
                y7b.l1(context3, false, 0L, this.H, starsTransaction3, iwbVar3);
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                if (!((TLRPC.TL_messageActionStarGift) messageAction).forceIn) {
                    h3b h3bVar = new h3b(getContext(), this.H, pa7.B0(this.P0.k), this.g1, null);
                    h3bVar.g2(this.P0, null);
                    h3bVar.show();
                }
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                if (((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift.burned) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        lu2.u(null, 2131743468, m41.b0(S), 2131624021, 36);
                        return;
                    }
                    return;
                }
                h3b h3bVar2 = new h3b(getContext(), this.H, pa7.B0(this.P0.k), this.g1, null);
                h3bVar2.g2(this.P0, null);
                h3bVar2.show();
            } else if (messageAction instanceof TLRPC.TL_messageActionSetChatTheme) {
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        h3b h3bVar3 = new h3b(getContext(), this.H, 0L, this.g1, null);
                        h3bVar3.h2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                        h3bVar3.show();
                    }
                }
            }
        }
    }

    public final boolean f0(float f, float f2, so1 so1Var) {
        if (S() && !this.P0.P3() && !this.P0.k.premiumEffectWasPlayed) {
            float y = getY() + getPaddingTop() + getWalletActionTop();
            if (y >= f && y + bm.M(140.0f) <= f2) {
                txc txcVar = this.I0;
                ia9 ia9Var = txcVar.l;
                if (txcVar.i0 && txcVar.j0 == null) {
                    txcVar.i0 = false;
                    txcVar.k0 = so1Var;
                    txcVar.K.e(true, 0.0f);
                    txcVar.M = false;
                    txcVar.N = 0L;
                    txcVar.b();
                    txcVar.g();
                    txcVar.t = 18.0f;
                    txcVar.u.f();
                    ia9Var.P(true, 0.0f);
                    ia9Var.start();
                    txcVar.H = true;
                    float f3 = txcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    txcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    txcVar.j0.setInterpolator(t63.h);
                    txcVar.j0.addUpdateListener(new co1(txcVar, f3, (byte) 8));
                    txcVar.j0.addListener(new mvc(txcVar, (byte) 2));
                    txcVar.j0.start();
                    txcVar.a.invalidate();
                    this.P0.k.premiumEffectWasPlayed = true;
                    ml7.a0(this.H).a2(pa7.B0(this.P0.k), this.P0.k);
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
                    u = kh6.M0(2131748227, "MessageScheduledUntilOnline");
                } else {
                    u = kh6.a0("MessageScheduledOn", null, 2131748263, kh6.u(i, false));
                }
            } else {
                u = kh6.u(i, false);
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
            int width = ((int) (getWidth() - (this.H0.T.f + bm.M(8.0f)))) / 2;
            if (this.H0.p) {
                return width;
            }
            return Math.min(this.a1, width);
        } else if (U(this.P0)) {
            return js8.g(getWidth(), this.i1, 2, this.j0 / 2);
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
            int M = ((int) ((this.H0.T.f + bm.M(8.0f)) + getWidth())) / 2;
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

    public ha7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.Q0;
    }

    public mm1 getDelegate() {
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
    public pa7 getMessageObject() {
        return this.P0;
    }

    @Override
    public int getObserverTag() {
        return this.w;
    }

    public ImageReceiver getPhotoImage() {
        return this.I;
    }

    public cd9 getReactionsLayout() {
        return this.E0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public om1 getTransitionParams() {
        return this.w2;
    }

    public float getWalletSlidingOffset() {
        return this.M0;
    }

    public final void h0(defpackage.pa7 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm1.h0(pa7, boolean):void");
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
                final pa7 pa7Var = this.P0;
                post(new Runnable(this) {
                    public final pm1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        pa7 pa7Var2 = pa7Var;
                        pm1 pm1Var = this.b;
                        switch (b) {
                            case 0:
                                if (pm1Var.P0 == pa7Var2) {
                                    pm1Var.h0(pa7Var2, true);
                                    pm1Var.requestLayout();
                                    return;
                                }
                                return;
                            default:
                                if (pm1Var.P0 == pa7Var2) {
                                    pm1Var.h0(pa7Var2, true);
                                    pm1Var.requestLayout();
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
            HashMap hashMap = o08.a;
            int i = tL_messageActionStarGiftOnchainOffer.expires_at;
            int i2 = this.H;
            int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
            int i3 = this.d2;
            if (max <= 0) {
                if (i3 != 0) {
                    this.d2 = 0;
                    this.c2 = o08.i(i2, this.b2);
                    final pa7 pa7Var2 = this.P0;
                    post(new Runnable(this) {
                        public final pm1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            pa7 pa7Var22 = pa7Var2;
                            pm1 pm1Var = this.b;
                            switch (b) {
                                case 0:
                                    if (pm1Var.P0 == pa7Var22) {
                                        pm1Var.h0(pa7Var22, true);
                                        pm1Var.requestLayout();
                                        return;
                                    }
                                    return;
                                default:
                                    if (pm1Var.P0 == pa7Var22) {
                                        pm1Var.h0(pa7Var22, true);
                                        pm1Var.requestLayout();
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
                this.s1.a(this.s1.c, this.F1, b0(o08.d(this.b2), this.b2));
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
                bm.f3(new im1(this, (byte) 5));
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
        mm1 mm1Var;
        super.onAttachedToWindow();
        this.i2 = true;
        this.I.I();
        setStarsPaused(false);
        if (this.r && (mm1Var = this.f1) != null && !mm1Var.f()) {
            z = true;
        } else {
            z = false;
        }
        this.r0 = bn.update(0, this, z, this.r0, this.M);
        nm1 nm1Var = this.s1;
        if (nm1Var != null) {
            nm1Var.h = bn.update(0, (View) nm1Var.i, false, nm1Var.h, nm1Var.d);
        }
        int i = this.H;
        dv7.f(i).b(this, dv7.Z2);
        dv7.f(i).b(this, dv7.a3);
        dv7.f(i).b(this, dv7.I3);
        dv7.f(i).b(this, dv7.A0);
        dv7.f(i).b(this, dv7.e4);
        dv7.e().b(this, dv7.n4);
        dv7.e().b(this, dv7.M3);
        pa7 pa7Var = this.P0;
        if (pa7Var != null && pa7Var.D == 21) {
            h0(pa7Var, true);
        }
        j3b j3bVar = this.H0;
        if (j3bVar != null) {
            j3bVar.a();
        }
        cd9 cd9Var = this.E0;
        ArrayList arrayList = cd9Var.s;
        cd9Var.D = true;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((zc9) arrayList.get(i2)).a();
        }
        q6c q6cVar = this.n0;
        if (q6cVar != null) {
            q6cVar.a();
        }
        inb inbVar = this.O0;
        if (inbVar != null) {
            inbVar.d.N(inbVar.b);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i2 = false;
        int i = this.H;
        ws3.q(i).v(this);
        this.I.K();
        setStarsPaused(true);
        this.C0 = false;
        bn.release(this, this.r0);
        nm1 nm1Var = this.s1;
        if (nm1Var != null) {
            bn.release(nm1Var.i, nm1Var.h);
        }
        dv7.f(i).n(this, dv7.Z2);
        dv7.f(i).n(this, dv7.a3);
        dv7.f(i).n(this, dv7.I3);
        dv7.f(i).n(this, dv7.A0);
        dv7.f(i).n(this, dv7.e4);
        dv7.e().n(this, dv7.n4);
        dv7.e().n(this, dv7.M3);
        this.d0.g();
        this.w2.a = false;
        j3b j3bVar = this.H0;
        if (j3bVar != null) {
            j3bVar.S = false;
            j3bVar.d.K();
            j3bVar.e.b();
            k15 k15Var = j3bVar.y;
            k15Var.d.K();
            bn.release((View) null, k15Var.q);
            k15Var.q = null;
        }
        this.E0.p();
        q6c q6cVar = this.n0;
        if (q6cVar != null) {
            q6cVar.b();
        }
        inb inbVar = this.O0;
        if (inbVar != null) {
            inbVar.d.N(null);
        }
    }

    @Override
    public void onDraw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        CharacterStyle[] characterStyleArr;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        pa7 pa7Var = this.P0;
        if (TextUtils.isEmpty(this.R0) && pa7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.r2;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.R0)) {
                charSequence = this.R0;
            } else {
                charSequence = pa7Var.v;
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
        sxc sxcVar;
        RectF rectF = this.o0;
        this.T1.layout((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        txc txcVar = this.I0;
        if (txcVar == null) {
            sxcVar = null;
        } else {
            sxcVar = txcVar.m;
        }
        if (sxcVar != null) {
            sxcVar.layout(0, 0, bm.M(42.0f), bm.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm1.onMeasure(int, int):void");
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean p() {
        mm1 mm1Var = this.f1;
        if (mm1Var != null) {
            return mm1Var.b0(this, this.y0, this.z0);
        }
        return false;
    }

    public void setCustomText(CharSequence charSequence) {
        this.R0 = charSequence;
        if (charSequence != null) {
            k0(false);
        }
    }

    public void setDelegate(mm1 mm1Var) {
        this.f1 = mm1Var;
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

    public void setMessageObject(pa7 pa7Var) {
        h0(pa7Var, false);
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
        txc txcVar = this.I0;
        if (txcVar != null) {
            txcVar.n(z);
        }
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wxa) obj).invalidateSelf();
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.M0) + f);
        this.M0 = f;
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm1.v():void");
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.J && drawable != this.n && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final boolean w(android.view.MotionEvent r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm1.w(android.view.MotionEvent):boolean");
    }

    public final void x() {
        RectF rectF = this.c1;
        this.a1 = (int) Math.min(this.a1, rectF.left);
        this.b1 = (int) Math.max(this.b1, rectF.right);
    }

    public final boolean y(float f, int i) {
        cd9 cd9Var = this.E0;
        if (!cd9Var.H) {
            return false;
        }
        float y = getY() + cd9Var.c;
        if (y <= f || (y + cd9Var.m) - bm.M(16.0f) >= i) {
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
        int M = this.i1 - bm.M(16.0f);
        TextPaint textPaint = this.E1;
        textPaint.setTextSize(bm.M(14.0f));
        TextPaint textPaint2 = this.F1;
        textPaint2.setTextSize(bm.M(13.0f));
        TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.P0.k.action;
        int i = tL_messageActionGiftCode.months;
        TLRPC.Chat M02 = xi7.s1(this.H).M0(Long.valueOf(-gi3.n(tL_messageActionGiftCode.boost_peer)));
        if (M02 == null) {
            str = null;
        } else {
            str = M02.title;
        }
        boolean z = tL_messageActionGiftCode.via_giveaway;
        if (tL_messageActionGiftCode.unclaimed) {
            M0 = kh6.M0(2131753162, "BoostingUnclaimedPrize");
        } else {
            M0 = kh6.M0(2131753528, "BoostingCongratulations");
        }
        if (i == 12) {
            G = kh6.G(1, "BoldYears", new Object[0]);
        } else {
            G = kh6.G(i, "BoldMonths", new Object[0]);
        }
        if (z) {
            if (tL_messageActionGiftCode.unclaimed) {
                spannableStringBuilder = new SpannableStringBuilder(bm.V2(kh6.a0(null, null, 2131753152, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                j07.s(null, null, 2131753161, new Object[]{G}, spannableStringBuilder);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(bm.V2(kh6.a0(null, null, 2131753293, str)));
                spannableStringBuilder.append((CharSequence) "\n\n");
                j07.s(null, null, 2131753294, new Object[]{G}, spannableStringBuilder);
            }
        } else {
            if (str == null) {
                a0 = kh6.M0(2131753296, null);
            } else {
                a0 = kh6.a0("BoostingReceivedGiftFrom", null, 2131753297, str);
            }
            spannableStringBuilder = new SpannableStringBuilder(bm.V2(a0));
            spannableStringBuilder.append((CharSequence) "\n\n");
            j07.s(null, null, 2131753298, new Object[]{G}, spannableStringBuilder);
        }
        String M03 = kh6.M0(2131753295, "BoostingReceivedGiftOpenBtn");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        valueOf.setSpan(new pgc(bm.o()), 0, valueOf.length(), 33);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        this.j1 = new StaticLayout(valueOf, textPaint, M, alignment, 1.1f, 0.0f, false);
        this.m1 = null;
        this.l1 = null;
        nm1 nm1Var = this.s1;
        if (nm1Var != null) {
            bn.release(nm1Var.i, nm1Var.h);
        }
        nm1 nm1Var2 = new nm1(this);
        this.s1 = nm1Var2;
        nm1Var2.a(M, textPaint2, spannableStringBuilder);
        SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
        valueOf2.setSpan(new pgc(bm.o()), 0, valueOf2.length(), 33);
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

    public pm1(Context context) {
        this(null, context, false);
    }
}
