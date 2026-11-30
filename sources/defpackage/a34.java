package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public class a34 extends FrameLayout implements qrb, d94, hq7, ir5 {
    public static final int U2 = 0;
    public final v24 A0;
    public final LongSparseArray A1;
    public int A2;
    public final wz3 B0;
    public int B1;
    public ArrayList B2;
    public final n04 C0;
    public final nx3 C1;
    public int C2;
    public final o04 D0;
    public final int D1;
    public long D2;
    public final ImageView E;
    public final i04 E0;
    public final int[] E1;
    public final fm0 E2;
    public final ImageView F;
    public final j04 F0;
    public int F1;
    public ArrayList F2;
    public AnimatorSet G;
    public y24 G0;
    public int G1;
    public Drawable G2;
    public AnimatorSet H;
    public final m04 H0;
    public int H1;
    public int H2;
    public float I;
    public final eq4 I0;
    public int I1;
    public int I2;
    public final f14 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final a14 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public int K2;
    public final st L;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final cq4 M;
    public final u14 M0;
    public int M1;
    public nca M2;
    public final st N;
    public AnimatorSet N0;
    public final tq9 N1;
    public nca N2;
    public final cq4 O;
    public final xb O0;
    public boolean O1;
    public boolean O2;
    public final View P;
    public h14 P0;
    public int P1;
    public AnimatorSet P2;
    public final n14 Q;
    public boolean Q0;
    public boolean Q1;
    public yz3 Q2;
    public final b14 R;
    public final int[] R0;
    public boolean R1;
    public final sz3 R2;
    public final k14 S;
    public final ObjectAnimator[] S0;
    public j24 S1;
    public boolean S2;
    public final a24 T;
    public boolean T0;
    public float T1;
    public boolean T2;
    public y24 U;
    public t04 U0;
    public float U1;
    public final eq4 V;
    public boolean V0;
    public float V1;
    public final a04 W;
    public boolean W0;
    public float W1;
    public String[] X0;
    public float X1;
    public final Drawable[] Y0;
    public boolean Y1;
    public final Drawable[] Z0;
    public final e Z1;
    public final fm0 a;
    public AnimatorSet a0;
    public final Drawable[] a1;
    public final trb a2;
    public final fm0 b;
    public final my6 b0;
    public final String[] b1;
    public final mrb b2;
    public int c;
    public final my6 c0;
    public final int c1;
    public final mrb c2;
    public final ArrayList d;
    public boolean d0;
    public final int d1;
    public final boolean d2;
    public final ArrayList e;
    public final boolean e0;
    public final ArrayList e1;
    public LongSparseArray e2;
    public boolean f;
    public boolean f0;
    public int f1;
    public PorterDuffColorFilter f2;
    public boolean g0;
    public int g1;
    public final l04 g2;
    public final p04 h;
    public final c04 h0;
    public boolean h1;
    public final w04 h2;
    public final d04 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public boolean i2;
    public final g24 j0;
    public ArrayList j1;
    public final boolean j2;
    public final f24 k0;
    public ArrayList k1;
    public final gr3 k2;
    public final i24 l0;
    public ArrayList l1;
    public final mr0 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final g15 m2;
    public final FrameLayout n;
    public final wz3 n0;
    public final ArrayList n1;
    public final n05 n2;
    public final f24 o0;
    public final ArrayList o1;
    public boolean o2;
    public final f04 p0;
    public final ArrayList p1;
    public boolean p2;
    public final i14 q0;
    public final ArrayList q1;
    public int q2;
    public final FrameLayout r;
    public boolean r0;
    public final ArrayList r1;
    public float r2;
    public final FrameLayout s;
    public int s0;
    public final HashMap s1;
    public View s2;
    public int t0;
    public final Paint t1;
    public int t2;
    public int u0;
    public b24 u1;
    public int u2;
    public boolean v0;
    public long v1;
    public long v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final by7 x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public final q04 y;
    public final g04 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final Rect y2;
    public final s24 z0;
    public final LongSparseArray z1;
    public final GradientDrawable z2;

    public a34(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final trb trbVar, boolean z6, boolean z7) {
        super(context);
        int x;
        int x2;
        int x3;
        int x4;
        int x5;
        int x6;
        int x7;
        int x8;
        int x9;
        int x10;
        int x11;
        int x12;
        int x13;
        int x14;
        int x15;
        int x16;
        int x17;
        int x18;
        int i;
        sz3 sz3Var;
        boolean z8;
        boolean z9;
        final trb trbVar2;
        g15 g15Var;
        ArrayList arrayList;
        k14 k14Var;
        n05 n05Var;
        int i2;
        int i3;
        a14 a14Var;
        Context context2;
        boolean z10;
        Field field;
        k14 k14Var2;
        boolean z11;
        boolean z12;
        ll0 ll0Var;
        int i4;
        v43 v43Var = v43.h;
        this.a = new fm0(0, this, v43Var, 320L, false);
        this.b = new fm0(1, this, v43Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.d0 = true;
        this.l0 = new i24(this);
        this.m0 = new HashMap();
        this.r0 = true;
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        this.v0 = true;
        this.x0 = true;
        this.J0 = true;
        this.R0 = new int[3];
        this.S0 = new ObjectAnimator[3];
        int i5 = wec.t0;
        this.d1 = i5;
        this.e1 = new ArrayList();
        this.j1 = new ArrayList();
        this.k1 = new ArrayList();
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = new ArrayList();
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
        this.q1 = new ArrayList();
        this.r1 = new ArrayList();
        this.s1 = new HashMap();
        this.y1 = new TLRPC.StickerSetCovered[10];
        this.z1 = new LongSparseArray();
        this.A1 = new LongSparseArray();
        this.E1 = new int[2];
        this.G1 = -2;
        this.H1 = -2;
        this.I1 = -2;
        this.J1 = -2;
        this.M1 = -1;
        this.g2 = new l04(this, (byte) 0);
        this.h2 = new w04(this);
        this.i2 = true;
        n05 n05Var2 = new n05();
        this.n2 = n05Var2;
        this.r2 = -1.0f;
        this.t2 = -1;
        this.u2 = -1;
        this.v2 = -1L;
        this.w2 = false;
        this.x2 = true;
        this.y2 = new Rect();
        this.z2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.E2 = new fm0(0, new tz3(this, (byte) 3), v43Var, 380L, true);
        this.R2 = new sz3(this, (byte) 1);
        this.S2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = trbVar;
        this.j2 = z7;
        g15 g15Var2 = new g15();
        this.m2 = g15Var2;
        g15Var2.a(x(xrb.d6));
        if (z6) {
            s(true);
        }
        fn2.o(x(xrb.Nl), 30);
        int M = hl.M(50.0f);
        this.c1 = M;
        this.e0 = z4;
        if (z7) {
            x = t(0.4f);
            x2 = t(0.8f);
        } else {
            x = x(xrb.Jf);
            x2 = x(xrb.Gf);
        }
        mrb V = xrb.V(context, 2131232762, x, x2);
        if (z7) {
            x3 = t(0.4f);
            x4 = t(0.8f);
        } else {
            x3 = x(xrb.Jf);
            x4 = x(xrb.Gf);
        }
        mrb V2 = xrb.V(context, 2131232759, x3, x4);
        if (z7) {
            x5 = t(0.4f);
            x6 = t(0.8f);
        } else {
            x5 = x(xrb.Jf);
            x6 = x(xrb.Gf);
        }
        this.Y0 = new Drawable[]{V, V2, xrb.V(context, 2131232763, x5, x6)};
        if (z7) {
            x7 = t(0.4f);
            x8 = t(0.8f);
        } else {
            x7 = x(xrb.Ef);
            x8 = x(xrb.Gf);
        }
        mrb V3 = xrb.V(context, 2131232133, x7, x8);
        if (z7) {
            x9 = t(0.4f);
            x10 = t(0.8f);
        } else {
            x9 = x(xrb.Ef);
            x10 = x(xrb.Gf);
        }
        mrb V4 = xrb.V(context, 2131231069, x9, x10);
        if (z7) {
            x11 = t(0.4f);
            x12 = t(0.8f);
        } else {
            x11 = x(xrb.Ef);
            x12 = x(xrb.Gf);
        }
        mrb V5 = xrb.V(context, 2131231072, x11, x12);
        if (z7) {
            x13 = t(0.4f);
            x14 = t(0.8f);
        } else {
            x13 = x(xrb.Ef);
            x14 = x(xrb.Gf);
        }
        mrb V6 = xrb.V(context, 2131231070, x13, x14);
        this.b2 = V6;
        int i6 = xrb.If;
        mrb V7 = xrb.V(context, 2131231071, x(i6), x(i6));
        this.c2 = V7;
        this.Z0 = new Drawable[]{V3, V4, V5, new LayerDrawable(new Drawable[]{V6, V7})};
        if (z7) {
            x15 = t(0.4f);
            x16 = t(0.8f);
        } else {
            x15 = x(xrb.Ef);
            x16 = x(xrb.Gf);
        }
        mrb V8 = xrb.V(context, 2131232133, x15, x16);
        if (z7) {
            x17 = t(0.4f);
            x18 = t(0.8f);
        } else {
            x17 = x(xrb.Ef);
            x18 = x(xrb.Gf);
        }
        this.a1 = new Drawable[]{V8, xrb.V(context, 2131232789, x17, x18)};
        this.b1 = new String[]{xd6.M0(2131751152, null), xd6.M0(2131751151, null), xd6.M0(2131751150, null), xd6.M0(2131751149, null), xd6.M0(2131751148, null), xd6.M0(2131751147, null), xd6.M0(2131751146, null), xd6.M0(2131751145, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(x(xrb.Sf));
        yi yiVar = xlc.a;
        this.N1 = new tq9(hl.M(6.0f));
        a14 a14Var2 = new a14(this, context);
        this.K = a14Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = a14Var2;
        arrayList2.add(obj);
        if (z) {
            qu6.d0(i5).D(5);
            qu6.d0(i5).y();
            this.f2 = new PorterDuffColorFilter(x(xrb.Fi), PorterDuff.Mode.SRC_IN);
        }
        n14 n14Var = new n14(this, context);
        this.Q = n14Var;
        n05Var2.b(n14Var);
        lc3 lc3Var = new lc3();
        lc3Var.c = (short) 220;
        lc3Var.e = (short) 220;
        lc3Var.f = (short) 160;
        lc3Var.g = (short) 160;
        lc3Var.i = v43.g;
        n14Var.setItemAnimator(lc3Var);
        n14Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final a34 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                a34 a34Var = this.b;
                switch (b) {
                    case 0:
                        cx2 e = cx2.e();
                        n14 n14Var2 = a34Var.Q;
                        a34Var.getMeasuredHeight();
                        return e.i(motionEvent, n14Var2, null, a34Var.h2, trbVar);
                    case 1:
                        return cx2.e().i(motionEvent, a34Var.i0, a34Var.n0, a34Var.h2, trbVar);
                    default:
                        cx2 e2 = cx2.e();
                        i04 i04Var = a34Var.E0;
                        a34Var.getMeasuredHeight();
                        return e2.i(motionEvent, i04Var, a34Var.B0, a34Var.h2, trbVar);
                }
            }
        });
        n14Var.setOnItemLongClickListener(new tz3(this, (byte) 1));
        n14Var.setInstantClick(true);
        b14 b14Var = new b14(this);
        this.R = b14Var;
        n14Var.setLayoutManager(b14Var);
        n14Var.setTopGlowOffset(hl.M(38.0f));
        n14Var.setBottomGlowOffset(hl.M(36.0f));
        n14Var.setPadding(hl.M(5.0f), hl.M(36.0f), hl.M(5.0f), hl.M(44.0f));
        int i7 = xrb.zf;
        vsb.l(n14Var, 21, i7, trbVar);
        n14Var.setItemSelectorColorProvider(new js3((byte) 8));
        n14Var.setClipToPadding(false);
        b14Var.O = new c14(this);
        k14 k14Var3 = new k14(this);
        this.S = k14Var3;
        n14Var.setAdapter(k14Var3);
        n14Var.i(new kr(this, (byte) 5));
        this.T = new a24(this, context);
        a14Var2.addView(n14Var, rwe.c(-1.0f, -1));
        my6 my6Var = new my6(n14Var, b14Var);
        this.c0 = my6Var;
        my6Var.r = new d14(this);
        n14Var.setOnScrollListener(new e14(this));
        if (eVar != null) {
            i = -1;
            sz3Var = new sz3(this, (byte) 2);
            z8 = z;
            z9 = z7;
            g15Var = g15Var2;
            k14Var = k14Var3;
            n05Var = n05Var2;
            i2 = i6;
            i3 = 5;
            a14Var = a14Var2;
            context2 = context;
            trbVar2 = trbVar;
            arrayList = arrayList2;
        } else {
            i = -1;
            sz3Var = null;
            z8 = z;
            z9 = z7;
            trbVar2 = trbVar;
            g15Var = g15Var2;
            arrayList = arrayList2;
            k14Var = k14Var3;
            n05Var = n05Var2;
            i2 = i6;
            i3 = 5;
            a14Var = a14Var2;
            context2 = context;
        }
        f14 f14Var = new f14(this, context2, trbVar2, z8, sz3Var, z9);
        this.J = f14Var;
        if (z4) {
            a04 a04Var = new a04(this, context2);
            this.W = a04Var;
            a14Var.addView(a04Var, new FrameLayout.LayoutParams(i, hl.f1() + M));
            a04Var.d.setOnFocusChangeListener(new b04(this));
            eq4 eq4Var = new eq4(context2, trbVar2);
            this.V = eq4Var;
            eq4Var.setVisibility(8);
            eq4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final a34 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    o24 o24Var;
                    byte b = r2;
                    a34 a34Var = this.b;
                    switch (b) {
                        case 0:
                            a24 a24Var = a34Var.T;
                            v14 v14Var = a24Var.c;
                            int childCount = v14Var.getChildCount();
                            for (int i8 = 0; i8 < childCount; i8++) {
                                ((dq4) v14Var.getChildAt(i8)).a(false, true);
                            }
                            a24Var.d = 0L;
                            a24Var.G.b.a(false, true);
                            a24Var.f();
                            return;
                        case 1:
                            v24 v24Var = a34Var.A0;
                            v14 v14Var2 = v24Var.c;
                            int childCount2 = v14Var2.getChildCount();
                            for (int i9 = 0; i9 < childCount2; i9++) {
                                ((dq4) v14Var2.getChildAt(i9)).a(false, true);
                            }
                            v24Var.d = 0L;
                            v24Var.R.a.a(false, true);
                            v24Var.f();
                            return;
                        case 2:
                            b24 b24Var = a34Var.u1;
                            if (b24Var != null) {
                                b24Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = a34Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                o24Var = a34Var.W;
                            } else if (currentItem == 1) {
                                o24Var = a34Var.p0;
                            } else {
                                o24Var = a34Var.H0;
                            }
                            if (o24Var != null) {
                                m24 m24Var = o24Var.d;
                                m24Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                m24Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                m24Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            a14Var.addView(eq4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(x(i7)) >= 255) {
            vsb.h(i7, trbVar2, f14Var);
        }
        k14Var.G(true);
        f14Var.p(getEmojipacks());
        a14Var.addView(f14Var, rwe.c(36.0f, i));
        View view = new View(context2);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i8 = xrb.Cf;
        vsb.h(i8, trbVar2, view);
        k14 k14Var4 = k14Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, hl.f1(), 51);
        layoutParams.topMargin = hl.M(36.0f);
        a14Var.addView(view, layoutParams);
        cq4 cq4Var = new cq4(context2, trbVar2);
        this.M = cq4Var;
        st stVar = new st(context2, trbVar2, (byte) 15);
        this.L = stVar;
        stVar.setVisibility(8);
        stVar.addView(cq4Var, rwe.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        a14Var.addView(stVar, rwe.e(i, -2, 80));
        if (z2) {
            ny9 ny9Var = ny9.b;
            if (z3) {
                c04 c04Var = new c04(this, context2);
                this.h0 = c04Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = c04Var;
                arrayList.add(obj2);
                d04 d04Var = new d04(this, context2);
                this.i0 = d04Var;
                n05Var.b(d04Var);
                d04Var.setClipToPadding(false);
                g24 g24Var = new g24(this);
                this.j0 = g24Var;
                d04Var.setLayoutManager(g24Var);
                d04Var.i(new e04(this));
                d04Var.setPadding(0, M, 0, hl.M(44.0f) + this.q2);
                ((vpa) d04Var.getItemAnimator()).m = false;
                f24 f24Var = new f24(this, context2, true, Integer.MAX_VALUE);
                this.o0 = f24Var;
                d04Var.setAdapter(f24Var);
                this.k0 = new f24(this, context2, false, 0);
                d04Var.setOnScrollListener(new z24(this, 2));
                d04Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final a34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        a34 a34Var = this.b;
                        switch (b) {
                            case 0:
                                cx2 e = cx2.e();
                                n14 n14Var2 = a34Var.Q;
                                a34Var.getMeasuredHeight();
                                return e.i(motionEvent, n14Var2, null, a34Var.h2, trbVar2);
                            case 1:
                                return cx2.e().i(motionEvent, a34Var.i0, a34Var.n0, a34Var.h2, trbVar2);
                            default:
                                cx2 e2 = cx2.e();
                                i04 i04Var = a34Var.E0;
                                a34Var.getMeasuredHeight();
                                return e2.i(motionEvent, i04Var, a34Var.B0, a34Var.h2, trbVar2);
                        }
                    }
                });
                ?? r6 = new fa9(this) {
                    public final a34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void d(int i9, View view2) {
                        int i10;
                        String str;
                        byte b = r2;
                        a34 a34Var = this.b;
                        switch (b) {
                            case 0:
                                d04 d04Var2 = a34Var.i0;
                                f24 f24Var2 = a34Var.k0;
                                f24 f24Var3 = a34Var.o0;
                                if (a34Var.u1 != null) {
                                    f24Var3.getClass();
                                    ArrayList arrayList3 = f24Var3.y;
                                    if (d04Var2.getAdapter() == f24Var3) {
                                        if (i9 >= 0) {
                                            int i11 = f24Var3.I;
                                            if (i9 < i11) {
                                                a34Var.u1.u(view2, a34Var.j1.get(i9), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i11 > 0) {
                                                i10 = (i9 - i11) - 1;
                                            } else {
                                                i10 = i9;
                                            }
                                            if (i10 >= 0 && i10 < arrayList3.size()) {
                                                a34Var.u1.u(view2, arrayList3.get(i10), null, f24Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (d04Var2.getAdapter() == f24Var2 && i9 >= 0 && i9 < f24Var2.y.size()) {
                                        a34Var.u1.u(view2, f24Var2.y.get(i9), f24Var2.x, f24Var2.n, true, 0, 0);
                                        a34Var.W();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                xa9 adapter = a34Var.E0.getAdapter();
                                v24 v24Var = a34Var.A0;
                                if (adapter == v24Var) {
                                    str = v24Var.O;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof s6b) {
                                    s6b s6bVar = (s6b) view2;
                                    if (s6bVar.getSticker() != null && a77.W3(s6bVar.getSticker()) && !wec.h(k5.a(a34Var.d1).a).p()) {
                                        cx2.e().n(s6bVar);
                                        return;
                                    }
                                    cx2.e().k();
                                    if (!s6bVar.r) {
                                        s6bVar.r = true;
                                        s6bVar.n = 0.5f;
                                        s6bVar.y = 0L;
                                        r6b r6bVar = s6bVar.a;
                                        r6bVar.setAlpha(0.5f * s6bVar.I);
                                        r6bVar.invalidate();
                                        s6bVar.s = System.currentTimeMillis();
                                        s6bVar.invalidate();
                                        a34Var.u1.x(s6bVar, s6bVar.getSticker(), str2, s6bVar.getParentObject(), s6bVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.n0 = r6;
                d04Var.setOnItemClickListener((fa9) r6);
                c04Var.addView(d04Var, rwe.c(-1.0f, -1));
                f04 f04Var = new f04(this, context2);
                this.p0 = f04Var;
                c04Var.addView(f04Var, new FrameLayout.LayoutParams(-1, hl.f1() + M));
                i14 i14Var = new i14(this, context2, trbVar2);
                this.q0 = i14Var;
                i14Var.setType(ny9Var);
                i14Var.setUnderlineHeight(hl.f1());
                i4 = i2;
                i14Var.setIndicatorColor(x(i4));
                i14Var.setUnderlineColor(x(i8));
                vsb.h(i7, trbVar2, i14Var);
                V();
                i14Var.setDelegate(new tz3(this, (byte) 2));
                f24Var.F("", "", true, true, true);
            } else {
                i4 = i2;
            }
            g04 g04Var = new g04(this, context2, z5);
            this.y0 = g04Var;
            qu6.d0(i5).D(0);
            qu6.d0(i5).z();
            i04 i04Var = new i04(this, context2);
            this.E0 = i04Var;
            n05Var.b(i04Var);
            j04 j04Var = new j04(this);
            this.F0 = j04Var;
            i04Var.setLayoutManager(j04Var);
            j04Var.O = new k04(this);
            i04Var.setPadding(0, hl.M(36.0f), 0, hl.M(44.0f));
            i04Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = g04Var;
            arrayList.add(obj3);
            this.A0 = new v24(this, context2);
            s24 s24Var = new s24(this, context2);
            this.z0 = s24Var;
            i04Var.setAdapter(s24Var);
            i04Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final a34 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    a34 a34Var = this.b;
                    switch (b) {
                        case 0:
                            cx2 e = cx2.e();
                            n14 n14Var2 = a34Var.Q;
                            a34Var.getMeasuredHeight();
                            return e.i(motionEvent, n14Var2, null, a34Var.h2, trbVar2);
                        case 1:
                            return cx2.e().i(motionEvent, a34Var.i0, a34Var.n0, a34Var.h2, trbVar2);
                        default:
                            cx2 e2 = cx2.e();
                            i04 i04Var2 = a34Var.E0;
                            a34Var.getMeasuredHeight();
                            return e2.i(motionEvent, i04Var2, a34Var.B0, a34Var.h2, trbVar2);
                    }
                }
            });
            ?? r4 = new fa9(this) {
                public final a34 b;

                {
                    this.b = this;
                }

                @Override
                public final void d(int i9, View view2) {
                    int i10;
                    String str;
                    byte b = r2;
                    a34 a34Var = this.b;
                    switch (b) {
                        case 0:
                            d04 d04Var2 = a34Var.i0;
                            f24 f24Var2 = a34Var.k0;
                            f24 f24Var3 = a34Var.o0;
                            if (a34Var.u1 != null) {
                                f24Var3.getClass();
                                ArrayList arrayList3 = f24Var3.y;
                                if (d04Var2.getAdapter() == f24Var3) {
                                    if (i9 >= 0) {
                                        int i11 = f24Var3.I;
                                        if (i9 < i11) {
                                            a34Var.u1.u(view2, a34Var.j1.get(i9), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i11 > 0) {
                                            i10 = (i9 - i11) - 1;
                                        } else {
                                            i10 = i9;
                                        }
                                        if (i10 >= 0 && i10 < arrayList3.size()) {
                                            a34Var.u1.u(view2, arrayList3.get(i10), null, f24Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (d04Var2.getAdapter() == f24Var2 && i9 >= 0 && i9 < f24Var2.y.size()) {
                                    a34Var.u1.u(view2, f24Var2.y.get(i9), f24Var2.x, f24Var2.n, true, 0, 0);
                                    a34Var.W();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            xa9 adapter = a34Var.E0.getAdapter();
                            v24 v24Var = a34Var.A0;
                            if (adapter == v24Var) {
                                str = v24Var.O;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof s6b) {
                                s6b s6bVar = (s6b) view2;
                                if (s6bVar.getSticker() != null && a77.W3(s6bVar.getSticker()) && !wec.h(k5.a(a34Var.d1).a).p()) {
                                    cx2.e().n(s6bVar);
                                    return;
                                }
                                cx2.e().k();
                                if (!s6bVar.r) {
                                    s6bVar.r = true;
                                    s6bVar.n = 0.5f;
                                    s6bVar.y = 0L;
                                    r6b r6bVar = s6bVar.a;
                                    r6bVar.setAlpha(0.5f * s6bVar.I);
                                    r6bVar.invalidate();
                                    s6bVar.s = System.currentTimeMillis();
                                    s6bVar.invalidate();
                                    a34Var.u1.x(s6bVar, s6bVar.getSticker(), str2, s6bVar.getParentObject(), s6bVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.B0 = r4;
            i04Var.setOnItemClickListener((fa9) r4);
            vsb.l(i04Var, 21, i7, trbVar2);
            g04Var.addView(i04Var);
            this.b0 = new my6(i04Var, j04Var);
            m04 m04Var = new m04(this, context2);
            this.H0 = m04Var;
            g04Var.addView(m04Var, new FrameLayout.LayoutParams(-1, hl.f1() + M));
            eq4 eq4Var2 = new eq4(context2, trbVar2);
            this.I0 = eq4Var2;
            eq4Var2.setVisibility(8);
            eq4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final a34 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    o24 o24Var;
                    byte b = r2;
                    a34 a34Var = this.b;
                    switch (b) {
                        case 0:
                            a24 a24Var = a34Var.T;
                            v14 v14Var = a24Var.c;
                            int childCount = v14Var.getChildCount();
                            for (int i82 = 0; i82 < childCount; i82++) {
                                ((dq4) v14Var.getChildAt(i82)).a(false, true);
                            }
                            a24Var.d = 0L;
                            a24Var.G.b.a(false, true);
                            a24Var.f();
                            return;
                        case 1:
                            v24 v24Var = a34Var.A0;
                            v14 v14Var2 = v24Var.c;
                            int childCount2 = v14Var2.getChildCount();
                            for (int i9 = 0; i9 < childCount2; i9++) {
                                ((dq4) v14Var2.getChildAt(i9)).a(false, true);
                            }
                            v24Var.d = 0L;
                            v24Var.R.a.a(false, true);
                            v24Var.f();
                            return;
                        case 2:
                            b24 b24Var = a34Var.u1;
                            if (b24Var != null) {
                                b24Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = a34Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                o24Var = a34Var.W;
                            } else if (currentItem == 1) {
                                o24Var = a34Var.p0;
                            } else {
                                o24Var = a34Var.H0;
                            }
                            if (o24Var != null) {
                                m24 m24Var = o24Var.d;
                                m24Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                m24Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                m24Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            g04Var.addView(eq4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            n04 n04Var = new n04(this, context2, trbVar2, eVar, z10);
            this.C0 = n04Var;
            n04Var.setDragEnabled(true);
            n04Var.setWillNotDraw(false);
            n04Var.setType(ny9Var);
            n04Var.setUnderlineHeight(i04Var.canScrollVertically(-1) ? hl.f1() : 0);
            n04Var.setIndicatorColor(x(i4));
            n04Var.setUnderlineColor(x(i8));
            if (viewGroup != null && z10) {
                o04 o04Var = new o04(this, context2);
                this.D0 = o04Var;
                o04Var.addView(n04Var, rwe.e(-1, 36, 51));
                viewGroup.addView(o04Var, rwe.c(-2.0f, -1));
            } else {
                g04Var.addView(n04Var, rwe.e(-1, 36, 51));
            }
            Y(true);
            n04Var.setDelegate(new tz3(this, (byte) 4));
            i04Var.setOnScrollListener(new z24(this, 0));
            cq4 cq4Var2 = new cq4(context2, trbVar2);
            this.O = cq4Var2;
            st stVar2 = new st(context2, trbVar2, (byte) 15);
            this.N = stVar2;
            stVar2.setVisibility(8);
            stVar2.addView(cq4Var2, rwe.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            g04Var.addView(stVar2, rwe.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        p04 p04Var = new p04(this, context2);
        this.h = p04Var;
        p04Var.b(new f05(n05Var, p04Var));
        p04Var.setOverScrollMode(2);
        u14 u14Var = new u14(this);
        this.M0 = u14Var;
        p04Var.setAdapter(u14Var);
        q04 q04Var = new q04(this, context2);
        this.y = q04Var;
        q04Var.setHapticFeedbackEnabled(true);
        q04Var.setImageResource(2131232758);
        int t = z7 ? t(0.6f) : x(xrb.Jf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        q04Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        q04Var.setScaleType(scaleType);
        q04Var.setContentDescription(xd6.M0(2131754916, null));
        q04Var.setFocusable(true);
        q04Var.setOnClickListener(new Object());
        c3f.a(q04Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, rwe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (hl.f1() / hl.p) + 40.0f));
        } else {
            addView(frameLayout, rwe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, rwe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, hl.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, rwe.e(-1, 48, 80));
            frameLayout3.addView(q04Var, rwe.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.E = imageView;
                imageView.setImageResource(2131232761);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(xrb.Jf), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(xd6.M0(2131745215, null));
                c3f.a(imageView);
                frameLayout3.addView(imageView, rwe.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final a34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        o24 o24Var;
                        byte b = r2;
                        a34 a34Var = this.b;
                        switch (b) {
                            case 0:
                                a24 a24Var = a34Var.T;
                                v14 v14Var = a24Var.c;
                                int childCount = v14Var.getChildCount();
                                for (int i82 = 0; i82 < childCount; i82++) {
                                    ((dq4) v14Var.getChildAt(i82)).a(false, true);
                                }
                                a24Var.d = 0L;
                                a24Var.G.b.a(false, true);
                                a24Var.f();
                                return;
                            case 1:
                                v24 v24Var = a34Var.A0;
                                v14 v14Var2 = v24Var.c;
                                int childCount2 = v14Var2.getChildCount();
                                for (int i9 = 0; i9 < childCount2; i9++) {
                                    ((dq4) v14Var2.getChildAt(i9)).a(false, true);
                                }
                                v24Var.d = 0L;
                                v24Var.R.a.a(false, true);
                                v24Var.f();
                                return;
                            case 2:
                                b24 b24Var = a34Var.u1;
                                if (b24Var != null) {
                                    b24Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = a34Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    o24Var = a34Var.W;
                                } else if (currentItem == 1) {
                                    o24Var = a34Var.p0;
                                } else {
                                    o24Var = a34Var.H0;
                                }
                                if (o24Var != null) {
                                    m24 m24Var = o24Var.d;
                                    m24Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    m24Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    m24Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            by7 by7Var = new by7(context2, trbVar2);
            this.x = by7Var;
            by7Var.setViewPager(p04Var);
            by7Var.setShouldExpand(false);
            by7Var.setIndicatorHeight(hl.M(3.0f));
            by7Var.setIndicatorColor(fn2.o(x(xrb.Gf), 20));
            by7Var.setUnderlineHeight(0);
            by7Var.setTabPaddingLeftRight(hl.M(11.0f));
            by7Var.setPadding(hl.M(4.0f), hl.M(11.0f), hl.M(4.0f), hl.M(11.0f));
            frameLayout3.addView(by7Var, rwe.e(-2, 48, 81));
            by7Var.setOnPageChangeListener(new s04(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.F = imageView2;
            imageView2.setImageResource(2131232760);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(xrb.Jf), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(xd6.M0(2131745556, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, rwe.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final a34 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    o24 o24Var;
                    byte b = r2;
                    a34 a34Var = this.b;
                    switch (b) {
                        case 0:
                            a24 a24Var = a34Var.T;
                            v14 v14Var = a24Var.c;
                            int childCount = v14Var.getChildCount();
                            for (int i82 = 0; i82 < childCount; i82++) {
                                ((dq4) v14Var.getChildAt(i82)).a(false, true);
                            }
                            a24Var.d = 0L;
                            a24Var.G.b.a(false, true);
                            a24Var.f();
                            return;
                        case 1:
                            v24 v24Var = a34Var.A0;
                            v14 v14Var2 = v24Var.c;
                            int childCount2 = v14Var2.getChildCount();
                            for (int i9 = 0; i9 < childCount2; i9++) {
                                ((dq4) v14Var2.getChildAt(i9)).a(false, true);
                            }
                            v24Var.d = 0L;
                            v24Var.R.a.a(false, true);
                            v24Var.f();
                            return;
                        case 2:
                            b24 b24Var = a34Var.u1;
                            if (b24Var != null) {
                                b24Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = a34Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                o24Var = a34Var.W;
                            } else if (currentItem == 1) {
                                o24Var = a34Var.p0;
                            } else {
                                o24Var = a34Var.H0;
                            }
                            if (o24Var != null) {
                                m24 m24Var = o24Var.d;
                                m24Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                m24Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                m24Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, rwe.d(56, 48.0f, (xd6.a0 ? 3 : i3) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            hf0 h0 = xrb.h0(hl.M(56.0f), x(i7), x(i7));
            c3f.a(q04Var);
            q04Var.setPadding(0, 0, hl.M(2.0f), 0);
            q04Var.setBackground(h0);
            q04Var.setContentDescription(xd6.M0(2131754916, null));
            q04Var.setFocusable(true);
            frameLayout3.addView(q04Var, rwe.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(p04Var, 0, rwe.e(-1, -1, 51));
        xb xbVar = new xb(context2, (byte) 18);
        this.O0 = xbVar;
        int M2 = hl.M(6.0f);
        int i9 = xrb.hg;
        ShapeDrawable b0 = xrb.b0(M2, x(i9));
        rsb M3 = vsb.M(i9);
        xbVar.setBackground(b0);
        vsb.j(xbVar, b0, M3, null, trbVar2);
        vsb.X(xbVar, xrb.gg, trbVar2);
        xbVar.setPadding(hl.M(12.0f), hl.M(7.0f), hl.M(12.0f), hl.M(7.0f));
        char c = 16;
        xbVar.setGravity(16);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setVisibility(4);
        addView(xbVar, rwe.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = hl.M(hl.P1() ? 40.0f : 32.0f);
        Field field2 = nx3.f;
        nx3 nx3Var = new nx3(new mx3(context2, trbVar2));
        Field field3 = nx3.f;
        if (field3 == null) {
            try {
                field = PopupWindow.class.getDeclaredField("mOnScrollChangedListener");
                try {
                    field.setAccessible(true);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                field = null;
            }
            field3 = field;
            nx3.f = field3;
        }
        if (field3 != null) {
            try {
                nx3Var.a = (ViewTreeObserver.OnScrollChangedListener) field3.get(nx3Var);
                nx3.f.set(nx3Var, nx3.g);
            } catch (Exception unused3) {
                nx3Var.a = null;
            }
        }
        this.C1 = nx3Var;
        nx3Var.c.setOnSelectionUpdateListener(new u82(this, (byte) 24));
        this.B1 = ef7.d1().getInt("selected_page", 0);
        HashMap hashMap = bw3.h;
        if (!bw3.k) {
            bw3.k = true;
            SharedPreferences d1 = ef7.d1();
            try {
                hashMap.clear();
                if (d1.contains("emojis")) {
                    String string = d1.getString("emojis", "");
                    if (string != null && string.length() > 0) {
                        String[] split = string.split(",");
                        int length = split.length;
                        int i10 = 0;
                        while (i10 < length) {
                            String[] split2 = split[i10].split("=");
                            long longValue = Utilities.A(split2[0]).longValue();
                            char c2 = c;
                            StringBuilder sb = new StringBuilder();
                            String[] strArr = split;
                            int i11 = i10;
                            int i12 = length;
                            long j = longValue;
                            for (int i13 = 0; i13 < 4; i13++) {
                                sb.insert(0, (char) j);
                                j >>= c2;
                                if (j == 0) {
                                    break;
                                }
                            }
                            if (sb.length() > 0) {
                                hashMap.put(sb.toString(), Utilities.z(split2[1]));
                            }
                            i10 = i11 + 1;
                            c = c2;
                            split = strArr;
                            length = i12;
                        }
                    }
                    d1.edit().remove("emojis").commit();
                    bw3.r();
                } else {
                    String string2 = d1.getString("emojis2", "");
                    if (string2 != null && string2.length() > 0) {
                        for (String str : string2.split(",")) {
                            String[] split3 = str.split("=");
                            hashMap.put(split3[0], Utilities.z(split3[1]));
                        }
                    }
                }
                if (hashMap.isEmpty() && !d1.getBoolean("filled_default", false)) {
                    int i14 = 0;
                    while (true) {
                        String[] strArr2 = bw3.o;
                        if (i14 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i14], Integer.valueOf(strArr2.length - i14));
                        i14++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    bw3.r();
                }
                bw3.s();
            } catch (Exception e) {
                ed4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        bw3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z12 = true;
                ed4.g(e2, true);
                k14Var2 = k14Var4;
                z11 = false;
            }
        }
        k14Var2 = k14Var4;
        z11 = false;
        z12 = true;
        k14Var2.F(z11);
        H(z12, z2, z3, z11);
        if (Build.VERSION.SDK_INT >= 31) {
            gr3 gr3Var = new gr3(z11);
            this.k2 = gr3Var;
            n05Var.a(gr3Var);
            j15 j15Var = new j15(null);
            j15Var.f = g15Var;
            j15Var.d = gr3Var;
            j15Var.e = -2;
            ll0Var = new ll0(j15Var, j15Var, j15Var);
            ll0Var.k = true;
            int M4 = hl.M(oa6.e(262144) ? 8.0f : 48.0f);
            ll0Var.d = M4;
            ll0Var.e = M4;
            ll0Var.j = n05Var;
        } else {
            g15 g15Var3 = g15Var;
            ll0Var = new ll0(g15Var3, g15Var3, g15Var3);
            ll0Var.j = n05Var;
            this.k2 = null;
        }
        this.l2 = new mr0(this, (byte) 4);
        setBlurredBackgroundDrawableFactory(ll0Var);
        n05Var.i(this);
        n05Var.a = new tz3(this, (byte) 0);
    }

    public static String c(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (tr2.c(str) != null) {
            if (tr2.c(str) == null) {
                return str;
            }
            if (str2 == null) {
                return "🤝";
            }
            if (str2.contains("\u200d")) {
                String[] split = str2.split("\u200d");
                StringBuilder sb = new StringBuilder("🫱");
                String str5 = "";
                if (split.length < 1) {
                    str4 = "";
                } else {
                    str4 = split[0];
                }
                sb.append(str4);
                sb.append("\u200d🫲");
                if (split.length >= 2) {
                    str5 = split[1];
                }
                sb.append(str5);
                return sb.toString();
            }
            return "🤝".concat(str2);
        }
        if (bw3.b(str)) {
            str = ls2.m(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = ls2.m(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = ls2.m(3, 0, str);
        } else {
            str3 = null;
        }
        String i = b00.i(str, str2);
        if (str3 != null) {
            i = i.concat(str3);
        }
        if (z) {
            return i.concat("\u200d➡");
        }
        return i;
    }

    public static void f(int i, View view) {
        if (view == null) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    public final void A(boolean z, boolean z2) {
        n24 n24Var;
        boolean z3;
        int i = this.B1;
        if (i != 0 && this.x1) {
            this.B1 = 0;
            i = 0;
        }
        if (i == 0 && this.w1) {
            this.B1 = 1;
            i = 1;
        }
        p04 p04Var = this.h;
        if (i != 0 && !z && this.e.size() != 1) {
            int i2 = this.B1;
            if (i2 == 1) {
                K(false, false);
                if (!this.v0 && !this.w0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                P(z3, false);
                if (p04Var.getCurrentItem() != 2) {
                    p04Var.x(2, false);
                }
                n04 n04Var = this.C0;
                if (n04Var != null) {
                    this.T0 = true;
                    int i3 = this.H1;
                    if (i3 >= 0) {
                        n04Var.m(i3);
                    } else {
                        int i4 = this.G1;
                        if (i4 >= 0) {
                            n04Var.m(i4);
                        } else {
                            n04Var.m(this.F1);
                        }
                    }
                    this.T0 = false;
                    this.F0.g1(0, 0);
                }
            } else if (i2 == 2) {
                K(false, false);
                P(false, false);
                if (p04Var.getCurrentItem() != 1) {
                    p04Var.x(1, false);
                }
                i14 i14Var = this.q0;
                if (i14Var != null) {
                    i14Var.m(0);
                }
                f04 f04Var = this.p0;
                if (f04Var != null && (n24Var = f04Var.r) != null) {
                    n24Var.L1(null);
                }
            }
        } else {
            K(true, false);
            P(false, false);
            if (p04Var.getCurrentItem() != 0) {
                p04Var.x(0, !z);
            }
            if (z2) {
                hl.e3(new sz3(this, (byte) 3), 350L);
            }
        }
        L(true);
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            m04 m04Var = this.H0;
            m04Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            m04Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            eq4 eq4Var = this.I0;
            eq4Var.setAlpha(f4);
            eq4Var.setTranslationY((-hl.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            eq4Var.setVisibility(i5);
            st stVar = this.N;
            stVar.setAlpha(f4);
            stVar.setTranslationY(hl.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            stVar.setVisibility(i6);
            R();
            this.y0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            a04 a04Var = this.W;
            a04Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            a04Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            eq4 eq4Var2 = this.V;
            eq4Var2.setAlpha(f6);
            eq4Var2.setTranslationY((-hl.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            eq4Var2.setVisibility(i3);
            st stVar2 = this.L;
            stVar2.setAlpha(f6);
            stVar2.setTranslationY(hl.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            stVar2.setVisibility(i6);
            R();
            this.K.invalidate();
        }
    }

    public final void C() {
        s24 s24Var = this.z0;
        if (s24Var != null) {
            s24Var.f();
        }
        v24 v24Var = this.A0;
        if (v24Var != null) {
            v24Var.f();
        }
        if (cx2.e().E) {
            cx2.e().b();
        }
        cx2.e().k();
    }

    public final void D(int i) {
        b24 b24Var = this.u1;
        if ((b24Var != null && b24Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView w = w(i);
        this.R0[i] = 0;
        w.setTranslationY(0.0f);
    }

    public final void E(int i, int i2) {
        b14 b14Var = this.R;
        View m = b14Var.m(i);
        int K0 = b14Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > b14Var.J * 9.0f) || !qia.c()) {
            if (b14Var.K0() < i) {
                i3 = 0;
            }
            my6 my6Var = this.c0;
            my6Var.b = i3;
            my6Var.k(i, i2, false, false);
            return;
        }
        this.K0 = true;
        mw3 mw3Var = new mw3((byte) 1, this.Q.getContext(), this);
        mw3Var.a = i;
        mw3Var.p = i2;
        b14Var.v0(mw3Var);
    }

    public final void F(int i, int i2) {
        j04 j04Var = this.F0;
        View m = j04Var.m(i);
        int K0 = j04Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (j04Var.K0() < i) {
                i3 = 0;
            }
            my6 my6Var = this.b0;
            my6Var.b = i3;
            my6Var.k(i, i2, false, false);
            return;
        }
        this.K0 = true;
        this.E0.B0(i);
    }

    public final void G(j24 j24Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        b24 b24Var;
        e31 e31Var;
        if (j24Var != null) {
            if (j24Var.getSpan() != null) {
                if (this.u1 != null) {
                    long j = j24Var.getSpan().documentId;
                    TLRPC.Document document = j24Var.getSpan().document;
                    o14 o14Var = j24Var.e;
                    if (o14Var != null && o14Var.i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (document == null) {
                        int i = 0;
                        while (true) {
                            ArrayList arrayList = this.r1;
                            if (i >= arrayList.size()) {
                                break;
                            }
                            o14 o14Var2 = (o14) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = o14Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) o14Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) o14Var2.c.get(i2);
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            i++;
                        }
                    }
                    int i3 = this.d1;
                    if (document == null) {
                        document = wl.e(i3, j);
                    }
                    if (document != null) {
                        str4 = a77.U(document);
                    } else {
                        str4 = null;
                    }
                    if (!a77.m3(document) && !wec.h(i3).p() && (((b24Var = this.u1) == null || !b24Var.h()) && !this.V0 && !z)) {
                        L(false);
                        e eVar = this.Z1;
                        if (eVar != null) {
                            e31Var = e31.b0(eVar);
                        } else {
                            e31Var = new e31(this.r, this.a2);
                        }
                        if (!this.i2 && eVar != null) {
                            e31Var.K(2131624187, hl.T2(xd6.M0(2131743510, null)), xd6.M0(2131747536, null), new sz3(this, (byte) 5)).j();
                        } else {
                            e31Var.r(document, hl.T2(xd6.M0(2131743511, null)), xd6.M0(2131746754, null), new sz3(this, (byte) 4)).j();
                        }
                        this.i2 = !this.i2;
                        return;
                    }
                    this.D2 = SystemClock.elapsedRealtime();
                    L(true);
                    d("animated_" + j);
                    this.u1.w(j, document, str4, j24Var.c);
                    return;
                }
                return;
            }
            this.D2 = SystemClock.elapsedRealtime();
            L(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) j24Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!j24Var.c && (str3 = (String) bw3.j.get(str2)) != null) {
                    str2 = c(str2, str3);
                }
                d(str2);
                b24 b24Var2 = this.u1;
                if (b24Var2 != null) {
                    b24Var2.m(bw3.c(str2));
                    return;
                }
                return;
            }
            b24 b24Var3 = this.u1;
            if (b24Var3 != null) {
                b24Var3.m(bw3.c(str));
            }
        }
    }

    public final void H(boolean z, boolean z2, boolean z3, boolean z4) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        boolean z5 = false;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.d;
            if (i >= arrayList2.size()) {
                break;
            }
            if (((w24) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((w24) arrayList2.get(i));
            }
            if (((w24) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((w24) arrayList2.get(i));
            }
            if (((w24) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((w24) arrayList2.get(i));
            }
            i++;
        }
        by7 by7Var = this.x;
        if (by7Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            hl.U3(by7Var, z5, 1.0f, true, z4);
        }
        p04 p04Var = this.h;
        if (p04Var != null) {
            p04Var.setAdapter(null);
            p04Var.setAdapter(this.M0);
            if (by7Var != null) {
                by7Var.setViewPager(p04Var);
            }
        }
    }

    public final void I(final cq4 cq4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        v24 v24Var;
        a24 a24Var;
        if (stickerSet != null) {
            if (!z || (a24Var = this.T) == null || a24Var.d == stickerSet.id) {
                if (!z && (v24Var = this.A0) != null && v24Var.d != stickerSet.id) {
                    return;
                }
                final boolean D0 = qu6.d0(this.d1).D0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (D0) {
                    if (z3) {
                        G = xd6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = xd6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = xd6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = xd6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = xd6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = xd6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                cq4Var.i(G, z2, true);
                cq4Var.m0.a(!D0, z2);
                cq4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        a34 a34Var = a34.this;
                        qu6 d0 = qu6.d0(a34Var.d1);
                        Context context = a34Var.getContext();
                        if (D0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = a34Var.Z1;
                        FrameLayout frameLayout = a34Var.s;
                        cq4 cq4Var2 = cq4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        d0.j2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new qaa(a34Var, cq4Var2, tLObject2, stickerSet2, document2, z6), false);
                        a34Var.I(cq4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void J(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        by7 by7Var = this.x;
        if (by7Var != null) {
            this.w1 = z;
            this.x1 = z2;
            if (!z2 && !z) {
                this.v1 = 0L;
            } else {
                this.v1 = j;
            }
            if (z2) {
                i = 2;
            } else {
                i = 0;
            }
            LinearLayout linearLayout = by7Var.d;
            if (i >= linearLayout.getChildCount()) {
                childAt = null;
            } else {
                childAt = linearLayout.getChildAt(i);
            }
            if (childAt != null) {
                if (this.v1 != 0) {
                    f = 0.15f;
                } else {
                    f = 1.0f;
                }
                childAt.setAlpha(f);
                long j2 = this.v1;
                p04 p04Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && p04Var.getCurrentItem() != 0) {
                        K(true, true);
                        P(false, true);
                        p04Var.x(0, false);
                    }
                } else if (i2 != 0 && p04Var.getCurrentItem() != 1) {
                    K(false, true);
                    P(false, true);
                    p04Var.x(1, false);
                }
            }
        }
    }

    public final void K(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        q04 q04Var = this.y;
        Object tag = q04Var.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        if (!this.o2) {
            AnimatorSet animatorSet = this.G;
            Integer num = null;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.G = null;
            }
            if (!z) {
                num = 1;
            }
            q04Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    q04Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.G = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(q04Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(q04Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(q04Var, View.SCALE_Y, f5));
                this.G.setDuration(200L);
                this.G.setInterpolator(v43.g);
                this.G.addListener(new x04(this, z, (byte) 0));
                this.G.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            q04Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            q04Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            q04Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            q04Var.setVisibility(i);
        }
    }

    public final void L(boolean z) {
        Integer num;
        this.I = 0.0f;
        b24 b24Var = this.u1;
        if (b24Var != null && b24Var.z()) {
            z = false;
        }
        FrameLayout frameLayout = this.n;
        Object tag = frameLayout.getTag();
        if (z) {
            if (tag != null) {
                num = null;
            } else {
                return;
            }
        } else if (tag != null) {
            return;
        } else {
            num = 1;
        }
        frameLayout.setTag(num);
        this.E2.a(z, true);
    }

    public final void M(boolean z, boolean z2) {
        View view = this.P;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        AnimatorSet animatorSet = this.a0;
        Integer num = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.a0 = null;
        }
        if (!z) {
            num = 1;
        }
        view.setTag(num);
        float f = 0.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.a0 = animatorSet2;
            if (z) {
                f = 1.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(view, View.ALPHA, f));
            this.a0.setDuration(200L);
            this.a0.setInterpolator(v43.g);
            this.a0.addListener(new mn2(this, (byte) 17));
            this.a0.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        view.setAlpha(f);
    }

    public final void N(boolean z) {
        for (int i = 0; i < 3; i++) {
            u75 u = u(i);
            int K0 = u.K0();
            if (z) {
                if (K0 == 1 || K0 == 2) {
                    u.m0(0);
                    D(i);
                }
            } else if (K0 == 0) {
                u.g1(0, 0);
            }
        }
    }

    public final void O(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Chat M0 = ef7.s1(this.d1).M0(Long.valueOf(this.v1));
        if (M0 != null) {
            xb xbVar = this.O0;
            if (z) {
                if (!gd2.N(M0) && (tL_chatBannedRights = M0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.Z1;
                    if (!(eVar instanceof cv1) || !((cv1) eVar).U4()) {
                        if (z2) {
                            xbVar.setText(xd6.M0(2131749309, null));
                        } else if (z3) {
                            xbVar.setText(xd6.M0(2131749308, null));
                        } else {
                            xbVar.setText(xd6.M0(2131749302, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = M0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (hl.C1(tL_chatBannedRights2)) {
                        if (z2) {
                            xbVar.setText(xd6.M0(2131753928, null));
                        } else if (z3) {
                            xbVar.setText(xd6.M0(2131753954, null));
                        } else {
                            xbVar.setText(xd6.M0(2131753919, null));
                        }
                    } else {
                        if (z2) {
                            xbVar.setText(xd6.a0("AttachPlainRestricted", null, 2131753929, xd6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            xbVar.setText(xd6.a0("AttachGifRestricted", null, 2131753955, xd6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            xbVar.setText(xd6.a0("AttachStickersRestricted", null, 2131753920, xd6.v(tL_chatBannedRights3.until_date)));
                        }
                    }
                }
                xbVar.setVisibility(0);
            }
            AnimatorSet animatorSet = this.P2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.P2 = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.P2 = animatorSet2;
            float f2 = 0.0f;
            float f3 = 1.0f;
            if (z) {
                f = xbVar.getAlpha();
            } else {
                f = 1.0f;
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xbVar, View.ALPHA, f, f3);
            if (z) {
                translationY = hl.M(12.0f);
            } else {
                translationY = xbVar.getTranslationY();
                f2 = hl.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(xbVar, View.TRANSLATION_Y, translationY, f2));
            yz3 yz3Var = this.Q2;
            if (yz3Var != null) {
                hl.r(yz3Var);
            }
            if (z) {
                yz3 yz3Var2 = new yz3(this, z2, z3, (byte) 0);
                this.Q2 = yz3Var2;
                hl.e3(yz3Var2, 3500L);
            }
            this.P2.setDuration(320L);
            this.P2.setInterpolator(v43.h);
            this.P2.start();
        }
    }

    public final void P(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        ImageView imageView = this.E;
        if (imageView != null && !this.p2) {
            Object tag = imageView.getTag();
            if (z) {
                if (tag == null) {
                    return;
                }
            } else if (tag != null) {
                return;
            }
            AnimatorSet animatorSet = this.H;
            Integer num = null;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.H = null;
            }
            if (!z) {
                num = 1;
            }
            imageView.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    imageView.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.H = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(imageView, View.SCALE_Y, f5));
                this.H.setDuration(200L);
                this.H.setInterpolator(v43.g);
                this.H.addListener(new x04(this, z, (byte) 1));
                this.H.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            imageView.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            imageView.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            imageView.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            imageView.setVisibility(i);
        }
    }

    public final void Q(boolean z) {
        d04 d04Var = this.i0;
        if (d04Var != null) {
            int childCount = d04Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = d04Var.getChildAt(i);
                if (childAt instanceof gx2) {
                    ImageReceiver photoImage = ((gx2) childAt).getPhotoImage();
                    if (z) {
                        photoImage.u0 = true;
                        photoImage.w0(false);
                    } else {
                        photoImage.u0 = false;
                        photoImage.x0();
                    }
                }
            }
        }
    }

    public final void R() {
        int measuredHeight;
        int M;
        e eVar;
        View view = (View) getParent();
        if (view != null) {
            float y = getY();
            if (getLayoutParams().height > 0) {
                measuredHeight = getLayoutParams().height;
            } else {
                measuredHeight = getMeasuredHeight();
            }
            float f = y + measuredHeight;
            if ((!hl.E && ((eVar = this.Z1) == null || !eVar.isInBubbleMode())) || this.W0) {
                M = view.getHeight();
            } else {
                M = hl.M(1.0f);
            }
            float f2 = f - M;
            int i = (this.r2 > 0.0f ? 1 : (this.r2 == 0.0f ? 0 : -1));
            FrameLayout frameLayout = this.n;
            if (i >= 0) {
                f2 += getMeasuredHeight() - this.r2;
            } else if (frameLayout.getTop() - f2 < 0.0f || !this.x2) {
                f2 = 0.0f;
            }
            float V1 = (-f2) + hl.V1(this.E2.e, hl.M(50.0f), -this.q2);
            frameLayout.setTranslationY(V1);
            if (this.e0) {
                this.r.setTranslationY(V1);
            }
        }
    }

    public final void S() {
        o24 o24Var;
        boolean z;
        int x;
        boolean z2;
        int x2;
        int x3;
        int x4;
        int x5;
        int x6;
        int x7;
        int x8;
        int x9;
        gz3 gz3Var;
        int x10;
        int x11;
        int x12;
        int x13;
        int x14;
        int x15;
        boolean z3 = this.v0;
        View view = this.w;
        if (!z3) {
            setBackground(null);
            view.setBackground(null);
        } else if (!hl.E && !this.O1) {
            int i = xrb.zf;
            setBackgroundColor(x(i));
            if (this.e0) {
                view.setBackgroundColor(x(i));
            }
        } else {
            Drawable background = getBackground();
            int x16 = x(xrb.zf);
            if (background != null && (background != this.G2 || x16 != this.H2)) {
                this.G2 = background;
                this.H2 = x16;
                background.setColorFilter(new PorterDuffColorFilter(x16, PorterDuff.Mode.MULTIPLY));
            }
        }
        f14 f14Var = this.J;
        if (f14Var != null) {
            if (this.v0) {
                f14Var.setBackgroundColor(x(xrb.zf));
                this.P.setBackgroundColor(x(xrb.Cf));
            } else {
                f14Var.setBackground(null);
            }
        }
        nx3 nx3Var = this.C1;
        if (nx3Var != null) {
            nx3Var.c.a();
        }
        int i2 = 0;
        while (true) {
            o24Var = this.W;
            z = this.j2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                o24Var = this.H0;
            } else if (i2 != 1) {
                o24Var = this.p0;
            }
            if (o24Var != null) {
                m24 m24Var = o24Var.d;
                FrameLayout frameLayout = o24Var.n;
                boolean z4 = this.v0;
                View view2 = o24Var.f;
                if (z4) {
                    view2.setBackgroundColor(x(xrb.zf));
                } else {
                    view2.setBackground(null);
                }
                o24Var.e.setBackgroundColor(x(xrb.Cf));
                uz9 uz9Var = o24Var.c;
                if (z) {
                    x12 = t(0.4f);
                } else {
                    x12 = x(xrb.Bf);
                }
                uz9Var.a(x12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    x13 = t(0.06f);
                } else {
                    x13 = x(xrb.Af);
                }
                xrb.A1(x13, background2);
                frameLayout.invalidate();
                if (z) {
                    x14 = t(0.45f);
                } else {
                    x14 = x(xrb.Bf);
                }
                m24Var.setHintTextColor(x14);
                if (z) {
                    x15 = t(0.8f);
                } else {
                    x15 = x(xrb.G6);
                }
                m24Var.setTextColor(x15);
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(x(xrb.Sf));
        }
        n14 n14Var = this.Q;
        if (n14Var != null) {
            n14Var.setGlowColor(x(xrb.zf));
        }
        i04 i04Var = this.E0;
        if (i04Var != null) {
            i04Var.setGlowColor(x(xrb.zf));
        }
        n04 n04Var = this.C0;
        if (n04Var != null) {
            n04Var.setIndicatorColor(x(xrb.If));
            n04Var.setUnderlineColor(x(xrb.Cf));
            if (this.v0) {
                n04Var.setBackgroundColor(x(xrb.zf));
            } else {
                n04Var.setBackground(null);
            }
        }
        i14 i14Var = this.q0;
        if (i14Var != null) {
            i14Var.setIndicatorColor(x(xrb.If));
            i14Var.setUnderlineColor(x(xrb.Cf));
            if (this.v0) {
                i14Var.setBackgroundColor(x(xrb.zf));
            } else {
                i14Var.setBackground(null);
            }
        }
        if (z) {
            x = t(0.6f);
        } else {
            x = x(xrb.Jf);
        }
        if (x != this.I2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.I2 = x;
        q04 q04Var = this.y;
        if (q04Var != null) {
            if (z2) {
                q04Var.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
            }
            if (o24Var == null) {
                Drawable background3 = q04Var.getBackground();
                int i3 = xrb.zf;
                xrb.F1(background3, x(i3), false);
                xrb.F1(q04Var.getBackground(), x(i3), true);
            }
        }
        ImageView imageView = this.E;
        if (imageView != null && z2) {
            imageView.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
        }
        ImageView imageView2 = this.F;
        if (imageView2 != null && z2) {
            imageView2.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
        }
        xb xbVar = this.O0;
        if (xbVar != null) {
            if (xbVar.getBackground() instanceof ShapeDrawable) {
                ((ShapeDrawable) xbVar.getBackground()).getPaint().setColor(x(xrb.hg));
                xbVar.invalidate();
            }
            xbVar.setTextColor(x(xrb.gg));
        }
        f24 f24Var = this.k0;
        if (f24Var != null) {
            h24 h24Var = f24Var.e;
            int i4 = xrb.Df;
            int x17 = x(i4);
            if (x17 != this.J2) {
                this.J2 = x17;
                h24Var.a.setColorFilter(new PorterDuffColorFilter(x17, PorterDuff.Mode.MULTIPLY));
            }
            h24Var.b.setTextColor(x(i4));
            h24Var.c.setProgressColor(x(xrb.h6));
        }
        int x18 = x(xrb.Fi);
        if (this.f2 == null || x18 != this.K2) {
            this.K2 = x18;
            this.f2 = new PorterDuffColorFilter(x18, PorterDuff.Mode.SRC_IN);
        }
        int i5 = 0;
        while (true) {
            Drawable[] drawableArr = this.Y0;
            if (i5 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i5];
            if (z) {
                x10 = t(0.4f);
            } else {
                x10 = x(xrb.Ff);
            }
            xrb.C1(drawable, x10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                x11 = t(0.8f);
            } else {
                x11 = x(xrb.Gf);
            }
            xrb.C1(drawable2, x11, true);
            i5++;
        }
        if (f14Var != null && (gz3Var = f14Var.y) != null) {
            gz3Var.d();
        }
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr2 = this.Z0;
            if (i6 >= drawableArr2.length) {
                break;
            }
            Drawable drawable3 = drawableArr2[i6];
            if (z) {
                x8 = t(0.4f);
            } else {
                x8 = x(xrb.Ef);
            }
            xrb.C1(drawable3, x8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                x9 = t(0.8f);
            } else {
                x9 = x(xrb.Gf);
            }
            xrb.C1(drawable4, x9, true);
            i6++;
        }
        int i7 = 0;
        while (true) {
            Drawable[] drawableArr3 = this.a1;
            if (i7 >= drawableArr3.length) {
                break;
            }
            Drawable drawable5 = drawableArr3[i7];
            if (z) {
                x6 = t(0.4f);
            } else {
                x6 = x(xrb.Ef);
            }
            xrb.C1(drawable5, x6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                x7 = t(0.8f);
            } else {
                x7 = x(xrb.Gf);
            }
            xrb.C1(drawable6, x7, true);
            i7++;
        }
        mrb mrbVar = this.b2;
        if (mrbVar != null) {
            if (z) {
                x4 = t(0.4f);
            } else {
                x4 = x(xrb.Ff);
            }
            xrb.C1(mrbVar, x4, false);
            if (z) {
                x5 = t(0.8f);
            } else {
                x5 = x(xrb.Gf);
            }
            xrb.C1(mrbVar, x5, true);
        }
        mrb mrbVar2 = this.c2;
        if (mrbVar2 != null) {
            if (z) {
                x2 = t(0.4f);
            } else {
                x2 = x(xrb.If);
            }
            xrb.C1(mrbVar2, x2, false);
            if (z) {
                x3 = t(0.8f);
            } else {
                x3 = x(xrb.If);
            }
            xrb.C1(mrbVar2, x3, true);
        }
    }

    public final void T() {
        n14 n14Var = this.Q;
        if (n14Var != null) {
            for (int i = 0; i < n14Var.getChildCount(); i++) {
                View childAt = n14Var.getChildAt(i);
                if (childAt instanceof s14) {
                    ((s14) childAt).a(true);
                }
            }
        }
    }

    public final void U(int i) {
        int i2;
        if (!this.g0) {
            int i3 = -1;
            if (i != -1) {
                int size = getRecentEmoji().size() + (this.e0 ? 1 : 0);
                k14 k14Var = this.S;
                int i4 = k14Var.c;
                ArrayList arrayList = k14Var.y;
                int i5 = 0;
                if (i4 >= 0) {
                    i2 = 3;
                } else {
                    i2 = 0;
                }
                int i6 = size + i2;
                if (i >= i6) {
                    int i7 = 0;
                    while (true) {
                        String[][] strArr = vx3.f;
                        if (i7 >= 8) {
                            break;
                        }
                        i6 += strArr[i7].length + 1;
                        if (i < i6) {
                            i3 = i7 + 1;
                            break;
                        }
                        i7++;
                    }
                    if (i3 < 0) {
                        ArrayList<o14> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                o14 o14Var = (o14) this.r1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = o14Var.b.id;
                                    if (j == j2 && (!o14Var.g || (!o14Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = vx3.a;
                                        i5 = 9 + i5;
                                        break;
                                    }
                                    i5++;
                                }
                            } else {
                                size2--;
                            }
                        }
                    }
                    i5 = i3;
                }
                if (i5 >= 0) {
                    this.J.j(i5, true);
                }
            }
        }
    }

    public final void V() {
        boolean z;
        boolean z2;
        int i;
        n24 n24Var;
        int i2;
        boolean z3;
        boolean z4;
        i14 i14Var = this.q0;
        int currentPosition = i14Var.getCurrentPosition();
        int i3 = this.s0;
        if (currentPosition == i3) {
            z = true;
        } else {
            z = false;
        }
        if (i3 >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean isEmpty = this.j1.isEmpty();
        i14Var.d(false);
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        Drawable[] drawableArr = this.a1;
        if (!isEmpty) {
            this.s0 = 0;
            i14Var.b(0, drawableArr[0]).setContentDescription(xd6.M0(2131746083, null));
            i = 1;
        } else {
            i = 0;
        }
        this.t0 = i;
        i14Var.b(1, drawableArr[1]).setContentDescription(xd6.M0(2131750791, null));
        this.u0 = i + 1;
        Typeface typeface = hl.a;
        int i4 = this.d1;
        ArrayList arrayList = ef7.s1(i4).y3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            xv3 g = bw3.g(str);
            if (g != null) {
                TLRPC.Document V = qu6.d0(i4).V(str);
                String j = jl9.j(i5 + 3, "tab");
                int i6 = i14Var.y;
                i14Var.y = i6 + 1;
                q7b q7bVar = (q7b) i14Var.n.get(j);
                if (q7bVar != null) {
                    i14Var.g(j, q7bVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    q7bVar = new q7b(i14Var.getContext(), 2);
                    q7bVar.setFocusable(true);
                    q7bVar.setOnClickListener(new cr8(i14Var, (byte) 13));
                    q7bVar.setExpanded(i14Var.g0);
                    q7bVar.a(i14Var.j0);
                    i14Var.e.addView(q7bVar, i6);
                }
                q7bVar.d = false;
                q7bVar.setTag(2131296463, Integer.valueOf(i6));
                q7bVar.setTag(2131296593, g);
                q7bVar.setTag(2131296587, V);
                if (i6 == i14Var.E) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                q7bVar.setSelected(z4);
                i14Var.h.put(j, q7bVar);
                q7bVar.setContentDescription(str);
            } else {
                i2 = currentPosition;
                z3 = z2;
            }
            i5++;
            currentPosition = i2;
            z2 = z3;
        }
        int i7 = currentPosition;
        boolean z5 = z2;
        i14Var.h();
        i14Var.q();
        if (z && isEmpty) {
            i14Var.m(this.t0);
            f04 f04Var = this.p0;
            if (f04Var != null && (n24Var = f04Var.r) != null) {
                n24Var.L1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = hlc.a;
        if (i14Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    i14Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                i14Var.k(i7 - 1, 0);
            }
        }
    }

    public final void W() {
        f24 f24Var;
        int size = this.j1.size();
        long p = qu6.p(Integer.MAX_VALUE, this.j1);
        ArrayList arrayList = new ArrayList(qu6.d0(this.d1).j0);
        this.j1 = arrayList;
        long p2 = qu6.p(Integer.MAX_VALUE, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            V();
        }
        if ((size != this.j1.size() || p != p2) && (f24Var = this.o0) != null) {
            f24Var.f();
        }
    }

    public final void Y(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        trb trbVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final n04 n04Var = this.C0;
        if (n04Var != null) {
            lsb lsbVar = n04Var.e;
            if (n04Var.s != null) {
                return;
            }
            this.G1 = -2;
            this.H1 = -2;
            this.I1 = -2;
            this.J1 = -2;
            final byte b2 = 0;
            this.f0 = false;
            this.F1 = 0;
            int currentPosition = n04Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.z1.size() != 0 || this.A1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            n04Var.d(z2);
            int i2 = this.d1;
            qu6 d0 = qu6.d0(i2);
            SharedPreferences sharedPreferences = ef7.s1(i2).Z3;
            ArrayList arrayList3 = this.n1;
            arrayList3.clear();
            ArrayList arrayList4 = d0.t0[0];
            int size = arrayList4.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList4.get(i3);
                if (!d0.D0(stickerSetCovered.set.id, true)) {
                    arrayList3.add(stickerSetCovered);
                }
            }
            y24 y24Var = this.G0;
            if (y24Var != null) {
                y24Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            trb trbVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (d0.v0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                q7b c = n04Var.c(i, drawableArr[i]);
                c.h.setText(xd6.M0(2131750788, null));
                c.setContentDescription(xd6.M0(2131750790, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                q7b c2 = n04Var.c(1, drawableArr[1]);
                c2.h.setText(xd6.M0(2131750795, null));
                c2.setContentDescription(xd6.M0(2131750798, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                q7b c3 = n04Var.c(0, drawableArr[0]);
                c3.h.setText(xd6.M0(2131746082, null));
                c3.setContentDescription(xd6.M0(2131746083, null));
            }
            ArrayList arrayList5 = this.e1;
            arrayList5.clear();
            this.i1 = null;
            this.g1 = -1;
            this.f1 = -10;
            ArrayList arrayList6 = this.F2;
            if (arrayList6 == null || z) {
                arrayList6 = new ArrayList(d0.t0(0));
                this.F2 = arrayList6;
            }
            int i7 = 0;
            while (true) {
                TLRPC.StickerSetCovered[] stickerSetCoveredArr = this.y1;
                if (i7 >= stickerSetCoveredArr.length) {
                    break;
                }
                TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCoveredArr[i7];
                long j2 = j;
                if (stickerSetCovered2 != null) {
                    TLRPC.TL_messages_stickerSet p0 = d0.p0(stickerSetCovered2.set.id);
                    if (p0 != null && (stickerSet = p0.set) != null && !stickerSet.archived) {
                        stickerSetCoveredArr[i7] = null;
                    } else {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet.set = stickerSetCovered2.set;
                        TLRPC.Document document2 = stickerSetCovered2.cover;
                        if (document2 != null) {
                            tL_messages_stickerSet.documents.add(document2);
                        } else if (!stickerSetCovered2.covers.isEmpty()) {
                            tL_messages_stickerSet.documents.addAll(stickerSetCovered2.covers);
                        }
                        if (!tL_messages_stickerSet.documents.isEmpty()) {
                            arrayList5.add(tL_messages_stickerSet);
                        }
                    }
                }
                i7++;
                j = j2;
            }
            long j3 = j;
            ArrayList w0 = ef7.s1(i2).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = ef7.s1(i2).Z3.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(this.K1.id));
                if (M0 != null && this.K1.stickerset != null && gd2.N(M0)) {
                    TLRPC.StickerSet stickerSet3 = this.K1.stickerset;
                    if (stickerSet3 != null) {
                        if (j4 == stickerSet3.id) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        this.h1 = z7;
                    }
                } else {
                    if (j4 != -1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    this.h1 = z6;
                }
                TLRPC.ChatFull chatFull = this.K1;
                TLRPC.StickerSet stickerSet4 = chatFull.stickerset;
                if (stickerSet4 != null) {
                    TLRPC.TL_messages_stickerSet a0 = d0.a0(stickerSet4);
                    if (a0 != null && (arrayList = a0.documents) != null && !arrayList.isEmpty() && a0.set != null) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet3.documents = a0.documents;
                        tL_messages_stickerSet3.packs = a0.packs;
                        tL_messages_stickerSet3.set = a0.set;
                        if (this.h1) {
                            this.f1 = arrayList5.size();
                            arrayList5.add(tL_messages_stickerSet3);
                        } else {
                            this.f1 = 0;
                            arrayList5.add(0, tL_messages_stickerSet3);
                        }
                        if (!this.K1.can_set_stickers) {
                            tL_messages_stickerSet3 = null;
                        }
                        this.i1 = tL_messages_stickerSet3;
                    }
                } else if (chatFull.can_set_stickers) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = new TLRPC.TL_messages_stickerSet();
                    if (this.h1) {
                        this.f1 = arrayList5.size();
                        arrayList5.add(tL_messages_stickerSet4);
                    } else {
                        this.f1 = 0;
                        arrayList5.add(0, tL_messages_stickerSet4);
                    }
                }
            }
            int i9 = 0;
            while (i9 < arrayList5.size()) {
                if (i9 == this.f1) {
                    TLRPC.Chat M02 = ef7.s1(i2).M0(Long.valueOf(this.K1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + M02.id;
                        int i10 = n04Var.y;
                        n04Var.y = i10 + 1;
                        q7b q7bVar = (q7b) n04Var.n.get(str);
                        if (q7bVar != null) {
                            n04Var.g(str, q7bVar, i10);
                        } else {
                            q7bVar = new q7b(n04Var.getContext(), b2);
                            q7bVar.setFocusable(true);
                            q7bVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    n04 n04Var2 = n04Var;
                                    switch (b3) {
                                        case 0:
                                            n04Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            n04Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            lsbVar.addView(q7bVar, i10);
                            q7bVar.x = true;
                            rb0 rb0Var = new rb0(trbVar2);
                            rb0Var.s(hl.M(14.0f));
                            rb0Var.p(M02);
                            int i11 = n04Var.a;
                            de0 de0Var = q7bVar.e;
                            de0Var.setLayerNum(i11);
                            de0Var.g(M02, rb0Var);
                            de0Var.setAspectFit(true);
                            q7bVar.setExpanded(n04Var.g0);
                            q7bVar.a(n04Var.j0);
                            q7bVar.h.setText(M02.title);
                        }
                        q7bVar.d = true;
                        q7bVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == n04Var.E) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        q7bVar.setSelected(z5);
                        n04Var.h.put(str, q7bVar);
                    }
                    b = 0;
                    trbVar = null;
                } else {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = (TLRPC.TL_messages_stickerSet) arrayList5.get(i9);
                    TLRPC.StickerSet stickerSet5 = tL_messages_stickerSet5.set;
                    if (stickerSet5 != null && stickerSet5.thumb_document_id != j3) {
                        for (int i12 = 0; i12 < tL_messages_stickerSet5.documents.size(); i12++) {
                            document = tL_messages_stickerSet5.documents.get(i12);
                            if (document != null && tL_messages_stickerSet5.set.thumb_document_id == document.id) {
                                break;
                            }
                        }
                    }
                    document = null;
                    if (document == null) {
                        z3 = false;
                        document = tL_messages_stickerSet5.documents.get(0);
                    } else {
                        z3 = false;
                    }
                    Object x = zc4.x(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (x == null || tL_messages_stickerSet5.set.gifs) {
                        x = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = n04Var.y;
                    n04Var.y = i13 + 1;
                    q7b q7bVar2 = (q7b) n04Var.n.get(str2);
                    if (q7bVar2 != null) {
                        n04Var.g(str2, q7bVar2, i13);
                    } else {
                        q7bVar2 = new q7b(n04Var.getContext(), 0);
                        q7bVar2.setFocusable(true);
                        q7bVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                n04 n04Var2 = n04Var;
                                switch (b3) {
                                    case 0:
                                        n04Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        n04Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        q7bVar2.setExpanded(n04Var.g0);
                        q7bVar2.a(n04Var.j0);
                        lsbVar.addView(q7bVar2, i13);
                    }
                    q7bVar2.e.setLayerNum(n04Var.a);
                    b = 0;
                    q7bVar2.d = false;
                    q7bVar2.setTag(x);
                    q7bVar2.setTag(2131296463, Integer.valueOf(i13));
                    q7bVar2.setTag(2131296593, tL_messages_stickerSet5);
                    q7bVar2.setTag(2131296587, document);
                    if (i13 == n04Var.E) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    q7bVar2.setSelected(z4);
                    n04Var.h.put(str2, q7bVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    trbVar = null;
                    sb.append(xd6.M0(2131754752, null));
                    q7bVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                trbVar2 = trbVar;
            }
            n04Var.h();
            n04Var.q();
            if (currentPosition != 0) {
                n04Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Z() {
        boolean z;
        int i;
        o04 o04Var = this.D0;
        n04 n04Var = this.C0;
        if (n04Var != null && o04Var == null && this.u1 != null) {
            n04Var.setTranslationY(this.u1.o() * (-hl.M(50.0f)));
        }
        if (o04Var == null) {
            return;
        }
        if (getVisibility() == 0 && this.L0 && this.u1.o() != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        o04Var.setVisibility(i);
        if (z) {
            Rect rect = this.y2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.y0, rect, null);
            float o = this.u1.o() * hl.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.Y1 = false;
            }
            o04Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - o04Var.getTop()) - n04Var.getExpandedOffset()) - o;
            if (o04Var.getTranslationY() != translationY) {
                o04Var.setTranslationY(translationY);
                o04Var.invalidate();
            }
        }
        if (this.Y1 && z && this.Q0) {
            n04Var.i(true, this.X1);
            return;
        }
        this.Y1 = false;
        n04Var.i(false, this.X1);
    }

    @Override
    public final void a(int i) {
        setBottomInset(i);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a34.a0():void");
    }

    @Override
    public final void b(float f) {
        this.r2 = f;
        R();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || bw3.h(str)) {
                bw3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    bw3.s();
                    this.S.F(false);
                }
                bw3.r();
                if (!this.d2) {
                    ArrayList arrayList = this.B2;
                    if (arrayList == null) {
                        this.B2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = bw3.i;
                        if (i < arrayList2.size()) {
                            if (!((String) arrayList2.get(i)).startsWith("animated_")) {
                                this.B2.add((String) arrayList2.get(i));
                            }
                            i++;
                        } else {
                            this.C2 = this.B2.size();
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ngc ngcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = lq7.x0;
        k14 k14Var = this.S;
        sz3 sz3Var = this.R2;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.z0 != null) {
                    Y(((Boolean) objArr[1]).booleanValue());
                    a0();
                    C();
                    l();
                }
            } else if (((Integer) objArr[0]).intValue() == 5) {
                if (((Boolean) objArr[1]).booleanValue()) {
                    hl.r(sz3Var);
                    hl.e3(sz3Var, 100L);
                    return;
                }
                k14Var.F(false);
            }
        } else if (i == lq7.r3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                k14Var.F(true);
            }
        } else if (i == lq7.X0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == lq7.z0) {
            a0();
            by7 by7Var = this.x;
            if (by7Var != null) {
                int childCount = by7Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    by7Var.getChildAt(i4).invalidate();
                }
            }
            Y(false);
        } else if (i == lq7.A0) {
            if (k14Var != null) {
                k14Var.F(false);
            }
        } else {
            int i5 = lq7.B0;
            a24 a24Var = this.T;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    v24 v24Var = this.A0;
                    if (v24Var != null && v24Var.d == longValue2 && v24Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        v24Var.f = tL_messages_stickerSet.documents;
                        v24Var.f();
                    }
                    if (a24Var != null && a24Var.d == longValue2 && a24Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        a24Var.f = tL_messages_stickerSet.documents;
                        a24Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.K1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    Y(false);
                }
                HashMap hashMap = this.s1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((ngc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (ngcVar = (ngc) hashMap.remove(l)) != null) {
                    ngcVar.a(tL_messages_stickerSet);
                }
                hl.r(sz3Var);
                hl.e3(sz3Var, 100L);
                return;
            }
            int i6 = lq7.l4;
            n14 n14Var = this.Q;
            if (i == i6) {
                i04 i04Var = this.E0;
                if (i04Var != null) {
                    int childCount2 = i04Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = i04Var.getChildAt(i7);
                        if ((childAt instanceof p7b) || (childAt instanceof s6b)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (n14Var != null) {
                    n14Var.invalidate();
                    int childCount3 = n14Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = n14Var.getChildAt(i8);
                        if (childAt2 instanceof j24) {
                            childAt2.invalidate();
                        }
                    }
                }
                nx3 nx3Var = this.C1;
                if (nx3Var != null) {
                    nx3Var.c.invalidate();
                }
                i14 i14Var = this.q0;
                if (i14Var != null) {
                    lsb lsbVar = i14Var.e;
                    int childCount4 = lsbVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        lsbVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == lq7.K2) {
                if (n14Var != null && this.e0) {
                    if ((this.W.c.k == 2 || n14Var.getAdapter() == a24Var) && !TextUtils.isEmpty(a24Var.w)) {
                        a24Var.E(a24Var.w, true);
                    }
                }
            } else if (i == lq7.i5) {
                if (k14Var != null) {
                    k14Var.F(false);
                }
                T();
                Y(false);
            }
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        R();
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.h) {
            canvas.save();
            if (this.n.getVisibility() != 8 && !this.v0 && this.x0) {
                canvas.drawColor(fn2.o(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float R0 = hl.R0(this.q2);
            if (R0 > 0.0f) {
                int p1 = xrb.p1(R0, x(xrb.zf));
                int i = this.A2;
                GradientDrawable gradientDrawable = this.z2;
                if (i != p1) {
                    gradientDrawable.setColors(new int[]{p1, xrb.p1(0.66f, p1), fn2.o(p1, 0)});
                    this.A2 = p1;
                }
                gradientDrawable.setBounds(0, getMeasuredHeight() - this.q2, getMeasuredWidth(), getMeasuredHeight());
                gradientDrawable.draw(canvas);
            }
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(int i, int i2, boolean z) {
        if (i == 2 || v(i).L(0) == null) {
            return;
        }
        y04 y04Var = new y04(getContext(), i2);
        y04Var.a = !z ? 1 : 0;
        u(i).v0(y04Var);
    }

    public final void g(boolean z) {
        if (z) {
            W();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = qu6.d0(i).j0(0, true);
        this.l1 = qu6.d0(i).j0(2, false);
        if (wec.h(i).p()) {
            this.m1 = qu6.d0(i).j0(7, false);
        } else {
            this.m1 = new ArrayList();
        }
        for (int i2 = 0; i2 < this.l1.size(); i2++) {
            TLRPC.Document document = (TLRPC.Document) this.l1.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < this.k1.size()) {
                    TLRPC.Document document2 = (TLRPC.Document) this.k1.get(i3);
                    if (document2.dc_id == document.dc_id && document2.id == document.id) {
                        this.k1.remove(i3);
                        break;
                    }
                    i3++;
                }
            }
        }
        if (ef7.s1(i).M3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (a77.W3((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (a77.W3((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            Y(false);
        }
        s24 s24Var = this.z0;
        if (s24Var != null) {
            s24Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<o14> getEmojipacks() {
        ArrayList<o14> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i < arrayList2.size()) {
                o14 o14Var = (o14) arrayList2.get(i);
                boolean z = o14Var.g;
                ArrayList arrayList3 = this.q1;
                if ((!z && (o14Var.f || arrayList3.contains(Long.valueOf(o14Var.b.id)))) || (o14Var.g && !o14Var.f && !arrayList3.contains(Long.valueOf(o14Var.b.id)))) {
                    arrayList.add(o14Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return bw3.i;
        }
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        if (bw3.i.size() != this.C2) {
            this.B2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = bw3.i;
                if (i >= arrayList.size()) {
                    break;
                }
                if (!((String) arrayList.get(i)).startsWith("animated_")) {
                    this.B2.add((String) arrayList.get(i));
                }
                i++;
            }
            this.C2 = this.B2.size();
        }
        return this.B2;
    }

    public float getStickersExpandOffset() {
        n04 n04Var = this.C0;
        if (n04Var == null) {
            return 0.0f;
        }
        return n04Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        b24 b24Var = this.u1;
        fm0 fm0Var = this.b;
        n14 n14Var = this.Q;
        a04 a04Var = this.W;
        if (b24Var != null && b24Var.z()) {
            ub9 L = n14Var.L(0);
            if (L == null) {
                a04Var.e(true, !z);
            } else {
                if (L.a.getTop() < n14Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a04Var.e(z2, !z);
            }
            M(false, !z);
            a04Var.setTranslationY(fm0Var.e * hl.M(15.0f));
        } else if (a04Var != null && n14Var != null) {
            ub9 L2 = n14Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            a04Var.setTranslationY((fm0Var.e * hl.M(15.0f)) + i);
            a04Var.e(false, !z);
            i(Math.round(this.J.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.S0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        ub9 L = this.Q.L(0);
        int M = hl.M(38.0f) + i;
        if (M > 0 && (L == null || L.a.getBottom() < M)) {
            z = true;
        }
        M(z, !this.L1);
    }

    public final void j(int i, View view) {
        n14 n14Var;
        ub9 L;
        int i2;
        f14 f14Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            f14Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.g0) {
            b24 b24Var = this.u1;
            if (b24Var == null || !b24Var.z()) {
                if (i > 0 && (n14Var = this.Q) != null && n14Var.getVisibility() == 0 && (L = n14Var.L(0)) != null) {
                    int top = L.a.getTop();
                    if (this.e0) {
                        i2 = this.c1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= n14Var.getPaddingTop()) {
                        return;
                    }
                }
                int i3 = iArr[1] - i;
                iArr[1] = i3;
                if (i3 > 0) {
                    iArr[1] = 0;
                } else if (i3 < (-hl.M(108.0f))) {
                    iArr[1] = -hl.M(108.0f);
                }
                f14Var.setTranslationY(Math.max(-hl.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        g24 g24Var;
        int M0;
        d04 d04Var = this.i0;
        if (d04Var != null && (d04Var.getAdapter() instanceof f24)) {
            f24 f24Var = (f24) d04Var.getAdapter();
            if (!f24Var.s && f24Var.h == 0 && !f24Var.y.isEmpty() && (M0 = (g24Var = this.j0).M0()) != -1 && M0 > g24Var.A() - 5) {
                String str = f24Var.x;
                String str2 = f24Var.r;
                boolean z2 = f24Var.w;
                f24Var.F(str, str2, true, z2, z2);
            }
        }
        b24 b24Var = this.u1;
        f04 f04Var = this.p0;
        if (b24Var != null && b24Var.z()) {
            boolean z3 = false;
            ub9 L = d04Var.L(0);
            if (L == null) {
                f04Var.e(true, !z);
                return;
            }
            if (L.a.getTop() < d04Var.getPaddingTop()) {
                z3 = true;
            }
            f04Var.e(z3, !z);
        } else if (f04Var != null && d04Var != null) {
            f04Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        n04 n04Var = this.C0;
        if (n04Var != null && (K0 = this.F0.K0()) != -1) {
            int i = this.H1;
            if (i <= 0 && (i = this.G1) <= 0) {
                i = this.F1;
            }
            n04Var.k(this.z0.F(K0), i);
        }
    }

    public final void m(int i) {
        int K0;
        int i2;
        int K02;
        if (i == 0) {
            if (!this.K0 && (K02 = this.F0.K0()) != -1 && this.E0 != null) {
                int i3 = this.H1;
                if (i3 <= 0 && (i3 = this.G1) <= 0) {
                    i3 = this.F1;
                }
                this.C0.k(this.z0.F(K02), i3);
            }
        } else if (i == 2) {
            xa9 adapter = this.i0.getAdapter();
            f24 f24Var = this.o0;
            if (adapter == f24Var && f24Var.J >= 0 && this.t0 >= 0 && this.s0 >= 0 && (K0 = this.j0.K0()) != -1) {
                if (K0 >= f24Var.J) {
                    i2 = this.t0;
                } else {
                    i2 = this.s0;
                }
                this.q0.k(i2, 0);
            }
        }
    }

    public final void n(boolean z) {
        int i;
        b24 b24Var = this.u1;
        fm0 fm0Var = this.a;
        i04 i04Var = this.E0;
        boolean z2 = false;
        m04 m04Var = this.H0;
        if (b24Var != null && b24Var.z()) {
            ub9 L = i04Var.L(0);
            if (L == null) {
                m04Var.e(true, !z);
            } else {
                if (L.a.getTop() < i04Var.getPaddingTop()) {
                    z2 = true;
                }
                m04Var.e(z2, !z);
            }
            m04Var.setTranslationY(fm0Var.e * hl.M(15.0f));
        } else if (m04Var != null && i04Var != null) {
            ub9 L2 = i04Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            m04Var.setTranslationY((fm0Var.e * hl.M(15.0f)) + i);
            m04Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        ub9 L;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        b24 b24Var = this.u1;
        if ((b24Var == null || !b24Var.z()) && !this.K0) {
            ra9 v = v(i);
            if (i2 > 0 && v != null && v.getVisibility() == 0 && (L = v.L(0)) != null && L.a.getTop() + this.c1 >= v.getPaddingTop()) {
                return;
            }
            int[] iArr = this.R0;
            int i3 = iArr[i] - i2;
            iArr[i] = i3;
            if (i3 > 0) {
                iArr[i] = 0;
            } else if (i3 < (-hl.M(288.0f))) {
                iArr[i] = -hl.M(288.0f);
            }
            if (i == 0) {
                Z();
            } else {
                w(i).setTranslationY(Math.max(-hl.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nca ncaVar = this.M2;
        if (ncaVar != null) {
            ncaVar.a();
            this.M2 = null;
        }
        nca ncaVar2 = (nca) new ou0(lq7.f(this.d1), this).b;
        ncaVar2.g(lq7.l4);
        ncaVar2.b(lq7.K2);
        ncaVar2.b(lq7.r3);
        this.M2 = ncaVar2;
        if (this.z0 != null) {
            ncaVar2.b(lq7.x0);
            ncaVar2.b(lq7.X0);
            ncaVar2.b(lq7.z0);
            ncaVar2.b(lq7.B0);
            ncaVar2.b(lq7.i5);
            hl.d3(new sz3(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nx3 nx3Var = this.C1;
        if (nx3Var != null && nx3Var.isShowing()) {
            nx3Var.dismiss();
        }
        cx2 e = cx2.e();
        if (e.l == this.h2) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.P1 != i5) {
            this.P1 = i5;
            C();
        }
        super.onLayout(z, i, i2, i3, i4);
        R();
        Z();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.L1 = true;
        boolean z = hl.E;
        View view = this.w;
        boolean z2 = this.e0;
        if (!z && !this.O1) {
            if (this.M1 != 0) {
                if (!this.L2) {
                    setOutlineProvider(null);
                    setClipToOutline(false);
                    setElevation(0.0f);
                }
                if (this.v0) {
                    int i3 = xrb.zf;
                    setBackgroundColor(x(i3));
                    if (z2) {
                        view.setBackgroundColor(x(i3));
                    }
                }
                this.M1 = 0;
            }
        } else if (this.M1 != 1) {
            if (!this.L2) {
                setOutlineProvider(this.N1);
                setClipToOutline(true);
                setElevation(hl.M(2.0f));
            }
            setBackgroundResource(2131232757);
            Drawable background = getBackground();
            int i4 = xrb.zf;
            background.setColorFilter(new PorterDuffColorFilter(x(i4), PorterDuff.Mode.MULTIPLY));
            if (z2 && this.v0) {
                view.setBackgroundColor(x(i4));
            }
            this.M1 = 1;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
        this.L1 = false;
        setTranslationY(getTranslationY());
    }

    public final void p() {
        HashMap hashMap = bw3.a;
        ef7.d1().edit().putBoolean("filled_default", true).commit();
        bw3.h.clear();
        bw3.i.clear();
        bw3.r();
        this.S.F(false);
    }

    public final void q(long j, boolean z) {
        o24 o24Var;
        e76 e76Var;
        View view;
        View view2;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        s24 s24Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = qu6.d0(this.d1).p0(j)) != null && (E = (s24Var = this.z0).E(p0)) >= 0 && E < s24Var.b()) {
            F(E, hl.M(48.0f));
        }
        int i4 = 0;
        f24 f24Var = this.k0;
        if (f24Var != null) {
            f24Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            View view3 = this.E0;
            View view4 = this.i0;
            f04 f04Var = this.p0;
            View view5 = this.Q;
            if (i5 == 0) {
                o24Var = this.W;
                e76Var = this.R;
                view = this.J;
                view2 = view5;
            } else if (i5 == 1) {
                e76Var = this.j0;
                view = this.q0;
                view2 = view4;
                o24Var = f04Var;
            } else {
                o24Var = this.H0;
                e76Var = this.F0;
                view = this.C0;
                view2 = view3;
            }
            if (o24Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                n24 n24Var = o24Var.r;
                int i7 = i3;
                o24Var.d.setText("");
                if (n24Var != null) {
                    n24Var.L1(null);
                    n24Var.J1();
                }
                int i8 = this.c1;
                if (i5 == currentItem && z) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.N0 = animatorSet2;
                    Property property = View.TRANSLATION_Y;
                    if (view != null && i5 != 1) {
                        float[] fArr = new float[1];
                        fArr[i6] = 0.0f;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                        float[] fArr2 = new float[1];
                        fArr2[i6] = hl.M(36.0f);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view2, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = hl.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o24Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = hl.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.N0.setDuration(200L);
                    this.N0.setInterpolator(v43.h);
                    this.N0.addListener(new i8(this, e76Var, view2, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (o24Var != f04Var) {
                        o24Var.setTranslationY(hl.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (view2 == view3) {
                        i2 = i6;
                        view2.setPadding(i2, hl.M(36.0f), i2, hl.M(44.0f) + this.q2);
                    } else {
                        i2 = i6;
                        if (view2 == view4) {
                            view2.setPadding(i2, hl.M(40.0f), i2, hl.M(44.0f) + this.q2);
                        } else {
                            if (view2 == view5) {
                                view2.setPadding(hl.M(5.0f), hl.M(36.0f), hl.M(5.0f), hl.M(44.0f) + this.q2);
                            }
                            i2 = 0;
                        }
                    }
                    e76Var.g1(i2, i2);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        int i9 = i4;
        if (!z) {
            this.u1.j(i9);
        }
    }

    public final void r(boolean z) {
        q(-1L, z);
    }

    @Override
    public final void requestLayout() {
        if (this.L1) {
            return;
        }
        super.requestLayout();
    }

    public final void s(boolean z) {
        s24 s24Var;
        boolean z2 = this.T2;
        this.T2 = z;
        if (z2 && !z) {
            int i = this.B1;
            if (i == 0) {
                k14 k14Var = this.S;
                if (k14Var != null) {
                    k14Var.F(false);
                }
            } else if (i == 1) {
                f24 f24Var = this.o0;
                if (f24Var != null) {
                    f24Var.f();
                }
            } else if (i == 2 && (s24Var = this.z0) != null) {
                s24Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(ll0 ll0Var) {
        trb trbVar = this.a2;
        View view = this.y;
        if (view != null) {
            jl0 c = ll0Var.c(view, null, false);
            c.q(cyd.e(trbVar));
            c.s(hl.M(18.0f));
            c.r(hl.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.F;
        if (view2 != null) {
            jl0 c2 = ll0Var.c(view2, null, false);
            c2.q(cyd.e(trbVar));
            c2.s(hl.M(18.0f));
            c2.r(hl.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            jl0 c3 = ll0Var.c(view3, null, false);
            c3.q(cyd.e(trbVar));
            c3.s(hl.M(18.0f));
            c3.r(hl.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.E;
        if (view4 != null) {
            jl0 c4 = ll0Var.c(view4, null, false);
            c4.q(cyd.e(trbVar));
            c4.s(hl.M(18.0f));
            c4.r(hl.M(6.0f));
            view4.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.q2 != i) {
            this.q2 = i;
            f(i, this.L);
            f(i, this.N);
            f(hl.M(44.0f) + i, this.Q);
            f(hl.M(44.0f) + i, this.E0);
            f(hl.M(44.0f) + i, this.i0);
            FrameLayout frameLayout = this.s;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-i);
            }
            R();
            invalidate();
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.K1 = chatFull;
        Y(false);
    }

    public void setDelegate(b24 b24Var) {
        this.u1 = b24Var;
    }

    public void setDragListener(h14 h14Var) {
        this.P0 = h14Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        m04 m04Var = this.H0;
        if (m04Var != null) {
            m04Var.d.setEnabled(z);
        }
        f04 f04Var = this.p0;
        if (f04Var != null) {
            f04Var.d.setEnabled(z);
        }
        a04 a04Var = this.W;
        if (a04Var != null) {
            a04Var.d.setEnabled(z);
        }
    }

    public void setForseMultiwindowLayout(boolean z) {
        this.O1 = z;
    }

    public void setShouldDrawBackground(boolean z) {
        if (this.v0 != z) {
            this.v0 = z;
            updateColors();
        }
    }

    public void setShowing(boolean z) {
        this.Q0 = z;
        Z();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        Z();
        R();
    }

    @Override
    public void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            z = true;
        } else {
            z = false;
        }
        super.setVisibility(i);
        if (z) {
            if (i != 8) {
                bw3.s();
                this.S.F(false);
                nca ncaVar = this.N2;
                int i2 = this.d1;
                if (ncaVar == null) {
                    ncaVar = (nca) new ou0(lq7.f(i2), this).b;
                    ncaVar.b(lq7.x0);
                    this.N2 = ncaVar;
                }
                if (this.z0 != null) {
                    if (!this.O2) {
                        this.O2 = true;
                        ncaVar.b(lq7.X0);
                    }
                    Y(false);
                    C();
                }
                g(true);
                g(false);
                qu6.d0(i2).Y0(true, true, false, 0);
                qu6.d0(i2).Y0(false, true, false, 0);
                qu6.d0(i2).Y0(false, true, false, 2);
            }
            t04 t04Var = this.U0;
            if (t04Var != null) {
                t04Var.a();
            }
        }
    }

    public final int t(float f) {
        return fn2.o(xrb.v0(xrb.Nl, this.a2), (int) (f * 255.0f));
    }

    public final u75 u(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.j0;
                }
                wd6.i(jl9.j(i, "Unexpected argument: "));
                return null;
            }
            return this.R;
        }
        return this.F0;
    }

    @Override
    public final void updateColors() {
        try {
            S();
            g15 g15Var = this.m2;
            if (g15Var != null) {
                g15Var.a(x(xrb.d6));
            }
            by7 by7Var = this.x;
            if (by7Var != null) {
                by7Var.setIndicatorColor(fn2.o(x(xrb.Gf), 20));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final ra9 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.i0;
                }
                wd6.i(jl9.j(i, "Unexpected argument: "));
                return null;
            }
            return this.Q;
        }
        return this.E0;
    }

    public final HorizontalScrollView w(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.q0;
                }
                wd6.i(jl9.j(i, "Unexpected argument: "));
                return null;
            }
            return this.J;
        }
        return this.C0;
    }

    public final int x(int i) {
        trb trbVar = this.a2;
        if (trbVar != null) {
            return trbVar.h(i);
        }
        return xrb.w0(null, i, false);
    }

    public final void y() {
        m04 m04Var = this.H0;
        if (m04Var != null) {
            m04Var.a();
        }
        f04 f04Var = this.p0;
        if (f04Var != null) {
            f04Var.a();
        }
        a04 a04Var = this.W;
        if (a04Var != null) {
            a04Var.a();
        }
    }

    public final void z() {
        nca ncaVar = this.M2;
        if (ncaVar != null) {
            ncaVar.a();
            this.M2 = null;
        }
        nca ncaVar2 = this.N2;
        if (ncaVar2 != null) {
            ncaVar2.a();
            this.N2 = null;
            this.O2 = false;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void X(float f, int i) {
    }
}
