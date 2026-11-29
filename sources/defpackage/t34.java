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
public class t34 extends FrameLayout implements tqb, v94, kp7, ar5 {
    public static final int U2 = 0;
    public final o34 A0;
    public final LongSparseArray A1;
    public int A2;
    public final p04 B0;
    public int B1;
    public ArrayList B2;
    public final g14 C0;
    public final hy3 C1;
    public int C2;
    public final h14 D0;
    public final int D1;
    public long D2;
    public final ImageView E;
    public final b14 E0;
    public final int[] E1;
    public final fn0 E2;
    public final ImageView F;
    public final c14 F0;
    public int F1;
    public ArrayList F2;
    public AnimatorSet G;
    public r34 G0;
    public int G1;
    public Drawable G2;
    public AnimatorSet H;
    public final f14 H0;
    public int H1;
    public int H2;
    public float I;
    public final eq4 I0;
    public int I1;
    public int I2;
    public final y14 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final t14 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public int K2;
    public final su L;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final cq4 M;
    public final n24 M0;
    public int M1;
    public nba M2;
    public final su N;
    public AnimatorSet N0;
    public final vp9 N1;
    public nba N2;
    public final cq4 O;
    public final xb O0;
    public boolean O1;
    public boolean O2;
    public final View P;
    public a24 P0;
    public int P1;
    public AnimatorSet P2;
    public final g24 Q;
    public boolean Q0;
    public boolean Q1;
    public r04 Q2;
    public final u14 R;
    public final int[] R0;
    public boolean R1;
    public final l04 R2;
    public final d24 S;
    public final ObjectAnimator[] S0;
    public c34 S1;
    public boolean S2;
    public final t24 T;
    public boolean T0;
    public float T1;
    public boolean T2;
    public r34 U;
    public m14 U0;
    public float U1;
    public final eq4 V;
    public boolean V0;
    public float V1;
    public final t04 W;
    public boolean W0;
    public float W1;
    public String[] X0;
    public float X1;
    public final Drawable[] Y0;
    public boolean Y1;
    public final Drawable[] Z0;
    public final e Z1;
    public final fn0 a;
    public AnimatorSet a0;
    public final Drawable[] a1;
    public final wqb a2;
    public final fn0 b;
    public final ey6 b0;
    public final String[] b1;
    public final oqb b2;
    public int c;
    public final ey6 c0;
    public final int c1;
    public final oqb c2;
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
    public final e14 g2;
    public final i14 h;
    public final v04 h0;
    public boolean h1;
    public final p14 h2;
    public final w04 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public boolean i2;
    public final z24 j0;
    public ArrayList j1;
    public final boolean j2;
    public final y24 k0;
    public ArrayList k1;
    public final as3 k2;
    public final b34 l0;
    public ArrayList l1;
    public final ms0 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final h15 m2;
    public final FrameLayout n;
    public final p04 n0;
    public final ArrayList n1;
    public final o05 n2;
    public final y24 o0;
    public final ArrayList o1;
    public boolean o2;
    public final y04 p0;
    public final ArrayList p1;
    public boolean p2;
    public final b24 q0;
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
    public u24 u1;
    public int u2;
    public boolean v0;
    public long v1;
    public long v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final ex7 x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public final j14 y;
    public final z04 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final Rect y2;
    public final l34 z0;
    public final LongSparseArray z1;
    public final GradientDrawable z2;

    public t34(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final wqb wqbVar, boolean z6, boolean z7) {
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
        l04 l04Var;
        boolean z8;
        boolean z9;
        final wqb wqbVar2;
        h15 h15Var;
        ArrayList arrayList;
        d24 d24Var;
        o05 o05Var;
        int i2;
        int i3;
        t14 t14Var;
        Context context2;
        boolean z10;
        Field field;
        d24 d24Var2;
        boolean z11;
        boolean z12;
        lm0 lm0Var;
        int i4;
        r53 r53Var = r53.h;
        this.a = new fn0(0, this, r53Var, 320L, false);
        this.b = new fn0(1, this, r53Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.d0 = true;
        this.l0 = new b34(this);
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
        int i5 = aec.t0;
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
        this.g2 = new e14(this, (byte) 0);
        this.h2 = new p14(this);
        this.i2 = true;
        o05 o05Var2 = new o05();
        this.n2 = o05Var2;
        this.r2 = -1.0f;
        this.t2 = -1;
        this.u2 = -1;
        this.v2 = -1L;
        this.w2 = false;
        this.x2 = true;
        this.y2 = new Rect();
        this.z2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.E2 = new fn0(0, new m04(this, (byte) 3), r53Var, 380L, true);
        this.R2 = new l04(this, (byte) 1);
        this.S2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = wqbVar;
        this.j2 = z7;
        h15 h15Var2 = new h15();
        this.m2 = h15Var2;
        h15Var2.a(x(brb.d6));
        if (z6) {
            s(true);
        }
        co2.p(x(brb.Nl), 30);
        int L = hm.L(50.0f);
        this.c1 = L;
        this.e0 = z4;
        if (z7) {
            x = t(0.4f);
            x2 = t(0.8f);
        } else {
            x = x(brb.Jf);
            x2 = x(brb.Gf);
        }
        oqb V = brb.V(context, 2131232760, x, x2);
        if (z7) {
            x3 = t(0.4f);
            x4 = t(0.8f);
        } else {
            x3 = x(brb.Jf);
            x4 = x(brb.Gf);
        }
        oqb V2 = brb.V(context, 2131232757, x3, x4);
        if (z7) {
            x5 = t(0.4f);
            x6 = t(0.8f);
        } else {
            x5 = x(brb.Jf);
            x6 = x(brb.Gf);
        }
        this.Y0 = new Drawable[]{V, V2, brb.V(context, 2131232761, x5, x6)};
        if (z7) {
            x7 = t(0.4f);
            x8 = t(0.8f);
        } else {
            x7 = x(brb.Ef);
            x8 = x(brb.Gf);
        }
        oqb V3 = brb.V(context, 2131232131, x7, x8);
        if (z7) {
            x9 = t(0.4f);
            x10 = t(0.8f);
        } else {
            x9 = x(brb.Ef);
            x10 = x(brb.Gf);
        }
        oqb V4 = brb.V(context, 2131231067, x9, x10);
        if (z7) {
            x11 = t(0.4f);
            x12 = t(0.8f);
        } else {
            x11 = x(brb.Ef);
            x12 = x(brb.Gf);
        }
        oqb V5 = brb.V(context, 2131231070, x11, x12);
        if (z7) {
            x13 = t(0.4f);
            x14 = t(0.8f);
        } else {
            x13 = x(brb.Ef);
            x14 = x(brb.Gf);
        }
        oqb V6 = brb.V(context, 2131231068, x13, x14);
        this.b2 = V6;
        int i6 = brb.If;
        oqb V7 = brb.V(context, 2131231069, x(i6), x(i6));
        this.c2 = V7;
        this.Z0 = new Drawable[]{V3, V4, V5, new LayerDrawable(new Drawable[]{V6, V7})};
        if (z7) {
            x15 = t(0.4f);
            x16 = t(0.8f);
        } else {
            x15 = x(brb.Ef);
            x16 = x(brb.Gf);
        }
        oqb V8 = brb.V(context, 2131232131, x15, x16);
        if (z7) {
            x17 = t(0.4f);
            x18 = t(0.8f);
        } else {
            x17 = x(brb.Ef);
            x18 = x(brb.Gf);
        }
        this.a1 = new Drawable[]{V8, brb.V(context, 2131232787, x17, x18)};
        this.b1 = new String[]{nd6.M0(2131751128, null), nd6.M0(2131751127, null), nd6.M0(2131751126, null), nd6.M0(2131751125, null), nd6.M0(2131751124, null), nd6.M0(2131751123, null), nd6.M0(2131751122, null), nd6.M0(2131751121, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(x(brb.Sf));
        yj yjVar = blc.a;
        this.N1 = new vp9(hm.L(6.0f));
        t14 t14Var2 = new t14(this, context);
        this.K = t14Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = t14Var2;
        arrayList2.add(obj);
        if (z) {
            iu6.d0(i5).D(5);
            iu6.d0(i5).y();
            this.f2 = new PorterDuffColorFilter(x(brb.Fi), PorterDuff.Mode.SRC_IN);
        }
        g24 g24Var = new g24(this, context);
        this.Q = g24Var;
        o05Var2.b(g24Var);
        hd3 hd3Var = new hd3();
        hd3Var.c = (short) 220;
        hd3Var.e = (short) 220;
        hd3Var.f = (short) 160;
        hd3Var.g = (short) 160;
        hd3Var.i = r53.g;
        g24Var.setItemAnimator(hd3Var);
        g24Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final t34 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                t34 t34Var = this.b;
                switch (b) {
                    case 0:
                        xx2 e = xx2.e();
                        g24 g24Var2 = t34Var.Q;
                        t34Var.getMeasuredHeight();
                        return e.i(motionEvent, g24Var2, null, t34Var.h2, wqbVar);
                    case 1:
                        return xx2.e().i(motionEvent, t34Var.i0, t34Var.n0, t34Var.h2, wqbVar);
                    default:
                        xx2 e2 = xx2.e();
                        b14 b14Var = t34Var.E0;
                        t34Var.getMeasuredHeight();
                        return e2.i(motionEvent, b14Var, t34Var.B0, t34Var.h2, wqbVar);
                }
            }
        });
        g24Var.setOnItemLongClickListener(new m04(this, (byte) 1));
        g24Var.setInstantClick(true);
        u14 u14Var = new u14(this);
        this.R = u14Var;
        g24Var.setLayoutManager(u14Var);
        g24Var.setTopGlowOffset(hm.L(38.0f));
        g24Var.setBottomGlowOffset(hm.L(36.0f));
        g24Var.setPadding(hm.L(5.0f), hm.L(36.0f), hm.L(5.0f), hm.L(44.0f));
        int i7 = brb.zf;
        asb.l(g24Var, 21, i7, wqbVar);
        g24Var.setItemSelectorColorProvider(new et3((byte) 8));
        g24Var.setClipToPadding(false);
        u14Var.O = new v14(this);
        d24 d24Var3 = new d24(this);
        this.S = d24Var3;
        g24Var.setAdapter(d24Var3);
        g24Var.i(new ks(this, (byte) 5));
        this.T = new t24(this, context);
        t14Var2.addView(g24Var, dve.c(-1.0f, -1));
        ey6 ey6Var = new ey6(g24Var, u14Var);
        this.c0 = ey6Var;
        ey6Var.r = new w14(this);
        g24Var.setOnScrollListener(new x14(this));
        if (eVar != null) {
            i = -1;
            l04Var = new l04(this, (byte) 2);
            z8 = z;
            z9 = z7;
            h15Var = h15Var2;
            d24Var = d24Var3;
            o05Var = o05Var2;
            i2 = i6;
            i3 = 5;
            t14Var = t14Var2;
            context2 = context;
            wqbVar2 = wqbVar;
            arrayList = arrayList2;
        } else {
            i = -1;
            l04Var = null;
            z8 = z;
            z9 = z7;
            wqbVar2 = wqbVar;
            h15Var = h15Var2;
            arrayList = arrayList2;
            d24Var = d24Var3;
            o05Var = o05Var2;
            i2 = i6;
            i3 = 5;
            t14Var = t14Var2;
            context2 = context;
        }
        y14 y14Var = new y14(this, context2, wqbVar2, z8, l04Var, z9);
        this.J = y14Var;
        if (z4) {
            t04 t04Var = new t04(this, context2);
            this.W = t04Var;
            t14Var.addView(t04Var, new FrameLayout.LayoutParams(i, hm.e1() + L));
            t04Var.d.setOnFocusChangeListener(new u04(this));
            eq4 eq4Var = new eq4(context2, wqbVar2);
            this.V = eq4Var;
            eq4Var.setVisibility(8);
            eq4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final t34 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    h34 h34Var;
                    byte b = r2;
                    t34 t34Var = this.b;
                    switch (b) {
                        case 0:
                            t24 t24Var = t34Var.T;
                            o24 o24Var = t24Var.c;
                            int childCount = o24Var.getChildCount();
                            for (int i8 = 0; i8 < childCount; i8++) {
                                ((dq4) o24Var.getChildAt(i8)).a(false, true);
                            }
                            t24Var.d = 0L;
                            t24Var.G.b.a(false, true);
                            t24Var.f();
                            return;
                        case 1:
                            o34 o34Var = t34Var.A0;
                            o24 o24Var2 = o34Var.c;
                            int childCount2 = o24Var2.getChildCount();
                            for (int i9 = 0; i9 < childCount2; i9++) {
                                ((dq4) o24Var2.getChildAt(i9)).a(false, true);
                            }
                            o34Var.d = 0L;
                            o34Var.R.a.a(false, true);
                            o34Var.f();
                            return;
                        case 2:
                            u24 u24Var = t34Var.u1;
                            if (u24Var != null) {
                                u24Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = t34Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                h34Var = t34Var.W;
                            } else if (currentItem == 1) {
                                h34Var = t34Var.p0;
                            } else {
                                h34Var = t34Var.H0;
                            }
                            if (h34Var != null) {
                                f34 f34Var = h34Var.d;
                                f34Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                f34Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                f34Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            t14Var.addView(eq4Var, new FrameLayout.LayoutParams(i, L));
        }
        if (Color.alpha(x(i7)) >= 255) {
            asb.h(i7, wqbVar2, y14Var);
        }
        d24Var.G(true);
        y14Var.p(getEmojipacks());
        t14Var.addView(y14Var, dve.c(36.0f, i));
        View view = new View(context2);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i8 = brb.Cf;
        asb.h(i8, wqbVar2, view);
        d24 d24Var4 = d24Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, hm.e1(), 51);
        layoutParams.topMargin = hm.L(36.0f);
        t14Var.addView(view, layoutParams);
        cq4 cq4Var = new cq4(context2, wqbVar2);
        this.M = cq4Var;
        su suVar = new su(context2, wqbVar2, (byte) 15);
        this.L = suVar;
        suVar.setVisibility(8);
        suVar.addView(cq4Var, dve.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        t14Var.addView(suVar, dve.e(i, -2, 80));
        if (z2) {
            ox9 ox9Var = ox9.b;
            if (z3) {
                v04 v04Var = new v04(this, context2);
                this.h0 = v04Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = v04Var;
                arrayList.add(obj2);
                w04 w04Var = new w04(this, context2);
                this.i0 = w04Var;
                o05Var.b(w04Var);
                w04Var.setClipToPadding(false);
                z24 z24Var = new z24(this);
                this.j0 = z24Var;
                w04Var.setLayoutManager(z24Var);
                w04Var.i(new x04(this));
                w04Var.setPadding(0, L, 0, hm.L(44.0f) + this.q2);
                ((woa) w04Var.getItemAnimator()).m = false;
                y24 y24Var = new y24(this, context2, true, Integer.MAX_VALUE);
                this.o0 = y24Var;
                w04Var.setAdapter(y24Var);
                this.k0 = new y24(this, context2, false, 0);
                w04Var.setOnScrollListener(new s34(this, 2));
                w04Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final t34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        t34 t34Var = this.b;
                        switch (b) {
                            case 0:
                                xx2 e = xx2.e();
                                g24 g24Var2 = t34Var.Q;
                                t34Var.getMeasuredHeight();
                                return e.i(motionEvent, g24Var2, null, t34Var.h2, wqbVar2);
                            case 1:
                                return xx2.e().i(motionEvent, t34Var.i0, t34Var.n0, t34Var.h2, wqbVar2);
                            default:
                                xx2 e2 = xx2.e();
                                b14 b14Var = t34Var.E0;
                                t34Var.getMeasuredHeight();
                                return e2.i(motionEvent, b14Var, t34Var.B0, t34Var.h2, wqbVar2);
                        }
                    }
                });
                ?? r6 = new i99(this) {
                    public final t34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void d(int i9, View view2) {
                        int i10;
                        String str;
                        byte b = r2;
                        t34 t34Var = this.b;
                        switch (b) {
                            case 0:
                                w04 w04Var2 = t34Var.i0;
                                y24 y24Var2 = t34Var.k0;
                                y24 y24Var3 = t34Var.o0;
                                if (t34Var.u1 != null) {
                                    y24Var3.getClass();
                                    ArrayList arrayList3 = y24Var3.y;
                                    if (w04Var2.getAdapter() == y24Var3) {
                                        if (i9 >= 0) {
                                            int i11 = y24Var3.I;
                                            if (i9 < i11) {
                                                t34Var.u1.u(view2, t34Var.j1.get(i9), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i11 > 0) {
                                                i10 = (i9 - i11) - 1;
                                            } else {
                                                i10 = i9;
                                            }
                                            if (i10 >= 0 && i10 < arrayList3.size()) {
                                                t34Var.u1.u(view2, arrayList3.get(i10), null, y24Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (w04Var2.getAdapter() == y24Var2 && i9 >= 0 && i9 < y24Var2.y.size()) {
                                        t34Var.u1.u(view2, y24Var2.y.get(i9), y24Var2.x, y24Var2.n, true, 0, 0);
                                        t34Var.W();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                aa9 adapter = t34Var.E0.getAdapter();
                                o34 o34Var = t34Var.A0;
                                if (adapter == o34Var) {
                                    str = o34Var.O;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof t5b) {
                                    t5b t5bVar = (t5b) view2;
                                    if (t5bVar.getSticker() != null && s67.W3(t5bVar.getSticker()) && !aec.h(k5.a(t34Var.d1).a).p()) {
                                        xx2.e().n(t5bVar);
                                        return;
                                    }
                                    xx2.e().k();
                                    if (!t5bVar.r) {
                                        t5bVar.r = true;
                                        t5bVar.n = 0.5f;
                                        t5bVar.y = 0L;
                                        s5b s5bVar = t5bVar.a;
                                        s5bVar.setAlpha(0.5f * t5bVar.I);
                                        s5bVar.invalidate();
                                        t5bVar.s = System.currentTimeMillis();
                                        t5bVar.invalidate();
                                        t34Var.u1.x(t5bVar, t5bVar.getSticker(), str2, t5bVar.getParentObject(), t5bVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.n0 = r6;
                w04Var.setOnItemClickListener((i99) r6);
                v04Var.addView(w04Var, dve.c(-1.0f, -1));
                y04 y04Var = new y04(this, context2);
                this.p0 = y04Var;
                v04Var.addView(y04Var, new FrameLayout.LayoutParams(-1, hm.e1() + L));
                b24 b24Var = new b24(this, context2, wqbVar2);
                this.q0 = b24Var;
                b24Var.setType(ox9Var);
                b24Var.setUnderlineHeight(hm.e1());
                i4 = i2;
                b24Var.setIndicatorColor(x(i4));
                b24Var.setUnderlineColor(x(i8));
                asb.h(i7, wqbVar2, b24Var);
                V();
                b24Var.setDelegate(new m04(this, (byte) 2));
                y24Var.F("", "", true, true, true);
            } else {
                i4 = i2;
            }
            z04 z04Var = new z04(this, context2, z5);
            this.y0 = z04Var;
            iu6.d0(i5).D(0);
            iu6.d0(i5).z();
            b14 b14Var = new b14(this, context2);
            this.E0 = b14Var;
            o05Var.b(b14Var);
            c14 c14Var = new c14(this);
            this.F0 = c14Var;
            b14Var.setLayoutManager(c14Var);
            c14Var.O = new d14(this);
            b14Var.setPadding(0, hm.L(36.0f), 0, hm.L(44.0f));
            b14Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = z04Var;
            arrayList.add(obj3);
            this.A0 = new o34(this, context2);
            l34 l34Var = new l34(this, context2);
            this.z0 = l34Var;
            b14Var.setAdapter(l34Var);
            b14Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final t34 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    t34 t34Var = this.b;
                    switch (b) {
                        case 0:
                            xx2 e = xx2.e();
                            g24 g24Var2 = t34Var.Q;
                            t34Var.getMeasuredHeight();
                            return e.i(motionEvent, g24Var2, null, t34Var.h2, wqbVar2);
                        case 1:
                            return xx2.e().i(motionEvent, t34Var.i0, t34Var.n0, t34Var.h2, wqbVar2);
                        default:
                            xx2 e2 = xx2.e();
                            b14 b14Var2 = t34Var.E0;
                            t34Var.getMeasuredHeight();
                            return e2.i(motionEvent, b14Var2, t34Var.B0, t34Var.h2, wqbVar2);
                    }
                }
            });
            ?? r4 = new i99(this) {
                public final t34 b;

                {
                    this.b = this;
                }

                @Override
                public final void d(int i9, View view2) {
                    int i10;
                    String str;
                    byte b = r2;
                    t34 t34Var = this.b;
                    switch (b) {
                        case 0:
                            w04 w04Var2 = t34Var.i0;
                            y24 y24Var2 = t34Var.k0;
                            y24 y24Var3 = t34Var.o0;
                            if (t34Var.u1 != null) {
                                y24Var3.getClass();
                                ArrayList arrayList3 = y24Var3.y;
                                if (w04Var2.getAdapter() == y24Var3) {
                                    if (i9 >= 0) {
                                        int i11 = y24Var3.I;
                                        if (i9 < i11) {
                                            t34Var.u1.u(view2, t34Var.j1.get(i9), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i11 > 0) {
                                            i10 = (i9 - i11) - 1;
                                        } else {
                                            i10 = i9;
                                        }
                                        if (i10 >= 0 && i10 < arrayList3.size()) {
                                            t34Var.u1.u(view2, arrayList3.get(i10), null, y24Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (w04Var2.getAdapter() == y24Var2 && i9 >= 0 && i9 < y24Var2.y.size()) {
                                    t34Var.u1.u(view2, y24Var2.y.get(i9), y24Var2.x, y24Var2.n, true, 0, 0);
                                    t34Var.W();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            aa9 adapter = t34Var.E0.getAdapter();
                            o34 o34Var = t34Var.A0;
                            if (adapter == o34Var) {
                                str = o34Var.O;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof t5b) {
                                t5b t5bVar = (t5b) view2;
                                if (t5bVar.getSticker() != null && s67.W3(t5bVar.getSticker()) && !aec.h(k5.a(t34Var.d1).a).p()) {
                                    xx2.e().n(t5bVar);
                                    return;
                                }
                                xx2.e().k();
                                if (!t5bVar.r) {
                                    t5bVar.r = true;
                                    t5bVar.n = 0.5f;
                                    t5bVar.y = 0L;
                                    s5b s5bVar = t5bVar.a;
                                    s5bVar.setAlpha(0.5f * t5bVar.I);
                                    s5bVar.invalidate();
                                    t5bVar.s = System.currentTimeMillis();
                                    t5bVar.invalidate();
                                    t34Var.u1.x(t5bVar, t5bVar.getSticker(), str2, t5bVar.getParentObject(), t5bVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.B0 = r4;
            b14Var.setOnItemClickListener((i99) r4);
            asb.l(b14Var, 21, i7, wqbVar2);
            z04Var.addView(b14Var);
            this.b0 = new ey6(b14Var, c14Var);
            f14 f14Var = new f14(this, context2);
            this.H0 = f14Var;
            z04Var.addView(f14Var, new FrameLayout.LayoutParams(-1, hm.e1() + L));
            eq4 eq4Var2 = new eq4(context2, wqbVar2);
            this.I0 = eq4Var2;
            eq4Var2.setVisibility(8);
            eq4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final t34 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    h34 h34Var;
                    byte b = r2;
                    t34 t34Var = this.b;
                    switch (b) {
                        case 0:
                            t24 t24Var = t34Var.T;
                            o24 o24Var = t24Var.c;
                            int childCount = o24Var.getChildCount();
                            for (int i82 = 0; i82 < childCount; i82++) {
                                ((dq4) o24Var.getChildAt(i82)).a(false, true);
                            }
                            t24Var.d = 0L;
                            t24Var.G.b.a(false, true);
                            t24Var.f();
                            return;
                        case 1:
                            o34 o34Var = t34Var.A0;
                            o24 o24Var2 = o34Var.c;
                            int childCount2 = o24Var2.getChildCount();
                            for (int i9 = 0; i9 < childCount2; i9++) {
                                ((dq4) o24Var2.getChildAt(i9)).a(false, true);
                            }
                            o34Var.d = 0L;
                            o34Var.R.a.a(false, true);
                            o34Var.f();
                            return;
                        case 2:
                            u24 u24Var = t34Var.u1;
                            if (u24Var != null) {
                                u24Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = t34Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                h34Var = t34Var.W;
                            } else if (currentItem == 1) {
                                h34Var = t34Var.p0;
                            } else {
                                h34Var = t34Var.H0;
                            }
                            if (h34Var != null) {
                                f34 f34Var = h34Var.d;
                                f34Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                f34Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                f34Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            z04Var.addView(eq4Var2, new FrameLayout.LayoutParams(-1, L));
            z10 = z5;
            g14 g14Var = new g14(this, context2, wqbVar2, eVar, z10);
            this.C0 = g14Var;
            g14Var.setDragEnabled(true);
            g14Var.setWillNotDraw(false);
            g14Var.setType(ox9Var);
            g14Var.setUnderlineHeight(b14Var.canScrollVertically(-1) ? hm.e1() : 0);
            g14Var.setIndicatorColor(x(i4));
            g14Var.setUnderlineColor(x(i8));
            if (viewGroup != null && z10) {
                h14 h14Var = new h14(this, context2);
                this.D0 = h14Var;
                h14Var.addView(g14Var, dve.e(-1, 36, 51));
                viewGroup.addView(h14Var, dve.c(-2.0f, -1));
            } else {
                z04Var.addView(g14Var, dve.e(-1, 36, 51));
            }
            Y(true);
            g14Var.setDelegate(new m04(this, (byte) 4));
            b14Var.setOnScrollListener(new s34(this, 0));
            cq4 cq4Var2 = new cq4(context2, wqbVar2);
            this.O = cq4Var2;
            su suVar2 = new su(context2, wqbVar2, (byte) 15);
            this.N = suVar2;
            suVar2.setVisibility(8);
            suVar2.addView(cq4Var2, dve.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            z04Var.addView(suVar2, dve.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        i14 i14Var = new i14(this, context2);
        this.h = i14Var;
        i14Var.b(new g05(o05Var, i14Var));
        i14Var.setOverScrollMode(2);
        n24 n24Var = new n24(this);
        this.M0 = n24Var;
        i14Var.setAdapter(n24Var);
        j14 j14Var = new j14(this, context2);
        this.y = j14Var;
        j14Var.setHapticFeedbackEnabled(true);
        j14Var.setImageResource(2131232756);
        int t = z7 ? t(0.6f) : x(brb.Jf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        j14Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        j14Var.setScaleType(scaleType);
        j14Var.setContentDescription(nd6.M0(2131754916, null));
        j14Var.setFocusable(true);
        j14Var.setOnClickListener(new Object());
        s1f.a(j14Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (hm.e1() / hm.p) + 40.0f));
        } else {
            addView(frameLayout, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, hm.L(40.0f), 83));
        if (z4) {
            addView(frameLayout3, dve.e(-1, 48, 80));
            frameLayout3.addView(j14Var, dve.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.E = imageView;
                imageView.setImageResource(2131232759);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(brb.Jf), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(nd6.M0(2131745191, null));
                s1f.a(imageView);
                frameLayout3.addView(imageView, dve.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final t34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        h34 h34Var;
                        byte b = r2;
                        t34 t34Var = this.b;
                        switch (b) {
                            case 0:
                                t24 t24Var = t34Var.T;
                                o24 o24Var = t24Var.c;
                                int childCount = o24Var.getChildCount();
                                for (int i82 = 0; i82 < childCount; i82++) {
                                    ((dq4) o24Var.getChildAt(i82)).a(false, true);
                                }
                                t24Var.d = 0L;
                                t24Var.G.b.a(false, true);
                                t24Var.f();
                                return;
                            case 1:
                                o34 o34Var = t34Var.A0;
                                o24 o24Var2 = o34Var.c;
                                int childCount2 = o24Var2.getChildCount();
                                for (int i9 = 0; i9 < childCount2; i9++) {
                                    ((dq4) o24Var2.getChildAt(i9)).a(false, true);
                                }
                                o34Var.d = 0L;
                                o34Var.R.a.a(false, true);
                                o34Var.f();
                                return;
                            case 2:
                                u24 u24Var = t34Var.u1;
                                if (u24Var != null) {
                                    u24Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = t34Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    h34Var = t34Var.W;
                                } else if (currentItem == 1) {
                                    h34Var = t34Var.p0;
                                } else {
                                    h34Var = t34Var.H0;
                                }
                                if (h34Var != null) {
                                    f34 f34Var = h34Var.d;
                                    f34Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    f34Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    f34Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            ex7 ex7Var = new ex7(context2, wqbVar2);
            this.x = ex7Var;
            ex7Var.setViewPager(i14Var);
            ex7Var.setShouldExpand(false);
            ex7Var.setIndicatorHeight(hm.L(3.0f));
            ex7Var.setIndicatorColor(co2.p(x(brb.Gf), 20));
            ex7Var.setUnderlineHeight(0);
            ex7Var.setTabPaddingLeftRight(hm.L(11.0f));
            ex7Var.setPadding(hm.L(4.0f), hm.L(11.0f), hm.L(4.0f), hm.L(11.0f));
            frameLayout3.addView(ex7Var, dve.e(-2, 48, 81));
            ex7Var.setOnPageChangeListener(new l14(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.F = imageView2;
            imageView2.setImageResource(2131232758);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(brb.Jf), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(nd6.M0(2131745532, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, dve.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final t34 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    h34 h34Var;
                    byte b = r2;
                    t34 t34Var = this.b;
                    switch (b) {
                        case 0:
                            t24 t24Var = t34Var.T;
                            o24 o24Var = t24Var.c;
                            int childCount = o24Var.getChildCount();
                            for (int i82 = 0; i82 < childCount; i82++) {
                                ((dq4) o24Var.getChildAt(i82)).a(false, true);
                            }
                            t24Var.d = 0L;
                            t24Var.G.b.a(false, true);
                            t24Var.f();
                            return;
                        case 1:
                            o34 o34Var = t34Var.A0;
                            o24 o24Var2 = o34Var.c;
                            int childCount2 = o24Var2.getChildCount();
                            for (int i9 = 0; i9 < childCount2; i9++) {
                                ((dq4) o24Var2.getChildAt(i9)).a(false, true);
                            }
                            o34Var.d = 0L;
                            o34Var.R.a.a(false, true);
                            o34Var.f();
                            return;
                        case 2:
                            u24 u24Var = t34Var.u1;
                            if (u24Var != null) {
                                u24Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = t34Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                h34Var = t34Var.W;
                            } else if (currentItem == 1) {
                                h34Var = t34Var.p0;
                            } else {
                                h34Var = t34Var.H0;
                            }
                            if (h34Var != null) {
                                f34 f34Var = h34Var.d;
                                f34Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                f34Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                f34Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, dve.d(56, 48.0f, (nd6.a0 ? 3 : i3) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            hg0 h0 = brb.h0(hm.L(56.0f), x(i7), x(i7));
            s1f.a(j14Var);
            j14Var.setPadding(0, 0, hm.L(2.0f), 0);
            j14Var.setBackground(h0);
            j14Var.setContentDescription(nd6.M0(2131754916, null));
            j14Var.setFocusable(true);
            frameLayout3.addView(j14Var, dve.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(i14Var, 0, dve.e(-1, -1, 51));
        xb xbVar = new xb(context2, (byte) 18);
        this.O0 = xbVar;
        int L2 = hm.L(6.0f);
        int i9 = brb.hg;
        ShapeDrawable b0 = brb.b0(L2, x(i9));
        wrb M = asb.M(i9);
        xbVar.setBackground(b0);
        asb.j(xbVar, b0, M, null, wqbVar2);
        asb.X(xbVar, brb.gg, wqbVar2);
        xbVar.setPadding(hm.L(12.0f), hm.L(7.0f), hm.L(12.0f), hm.L(7.0f));
        char c = 16;
        xbVar.setGravity(16);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setVisibility(4);
        addView(xbVar, dve.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = hm.L(hm.O1() ? 40.0f : 32.0f);
        Field field2 = hy3.f;
        hy3 hy3Var = new hy3(new gy3(context2, wqbVar2));
        Field field3 = hy3.f;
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
            hy3.f = field3;
        }
        if (field3 != null) {
            try {
                hy3Var.a = (ViewTreeObserver.OnScrollChangedListener) field3.get(hy3Var);
                hy3.f.set(hy3Var, hy3.g);
            } catch (Exception unused3) {
                hy3Var.a = null;
            }
        }
        this.C1 = hy3Var;
        hy3Var.c.setOnSelectionUpdateListener(new q92(this, (byte) 24));
        this.B1 = ye7.e1().getInt("selected_page", 0);
        HashMap hashMap = uw3.h;
        if (!uw3.k) {
            uw3.k = true;
            SharedPreferences e1 = ye7.e1();
            try {
                hashMap.clear();
                if (e1.contains("emojis")) {
                    String string = e1.getString("emojis", "");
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
                    e1.edit().remove("emojis").commit();
                    uw3.r();
                } else {
                    String string2 = e1.getString("emojis2", "");
                    if (string2 != null && string2.length() > 0) {
                        for (String str : string2.split(",")) {
                            String[] split3 = str.split("=");
                            hashMap.put(split3[0], Utilities.z(split3[1]));
                        }
                    }
                }
                if (hashMap.isEmpty() && !e1.getBoolean("filled_default", false)) {
                    int i14 = 0;
                    while (true) {
                        String[] strArr2 = uw3.o;
                        if (i14 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i14], Integer.valueOf(strArr2.length - i14));
                        i14++;
                    }
                    e1.edit().putBoolean("filled_default", true).commit();
                    uw3.r();
                }
                uw3.s();
            } catch (Exception e) {
                fd4.g(e, true);
            }
            try {
                String string3 = e1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        uw3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z12 = true;
                fd4.g(e2, true);
                d24Var2 = d24Var4;
                z11 = false;
            }
        }
        d24Var2 = d24Var4;
        z11 = false;
        z12 = true;
        d24Var2.F(z11);
        H(z12, z2, z3, z11);
        if (Build.VERSION.SDK_INT >= 31) {
            as3 as3Var = new as3(z11);
            this.k2 = as3Var;
            o05Var.a(as3Var);
            k15 k15Var = new k15(null);
            k15Var.f = h15Var;
            k15Var.d = as3Var;
            k15Var.e = -2;
            lm0Var = new lm0(k15Var, k15Var, k15Var);
            lm0Var.k = true;
            int L3 = hm.L(ga6.e(262144) ? 8.0f : 48.0f);
            lm0Var.d = L3;
            lm0Var.e = L3;
            lm0Var.j = o05Var;
        } else {
            h15 h15Var3 = h15Var;
            lm0Var = new lm0(h15Var3, h15Var3, h15Var3);
            lm0Var.j = o05Var;
            this.k2 = null;
        }
        this.l2 = new ms0(this, (byte) 4);
        setBlurredBackgroundDrawableFactory(lm0Var);
        o05Var.i(this);
        o05Var.a = new m04(this, (byte) 0);
    }

    public static String c(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (ps2.c(str) != null) {
            if (ps2.c(str) == null) {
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
        if (uw3.b(str)) {
            str = ht2.n(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = ht2.n(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = ht2.n(3, 0, str);
        } else {
            str3 = null;
        }
        String i = b10.i(str, str2);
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
        g34 g34Var;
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
        i14 i14Var = this.h;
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
                if (i14Var.getCurrentItem() != 2) {
                    i14Var.x(2, false);
                }
                g14 g14Var = this.C0;
                if (g14Var != null) {
                    this.T0 = true;
                    int i3 = this.H1;
                    if (i3 >= 0) {
                        g14Var.m(i3);
                    } else {
                        int i4 = this.G1;
                        if (i4 >= 0) {
                            g14Var.m(i4);
                        } else {
                            g14Var.m(this.F1);
                        }
                    }
                    this.T0 = false;
                    this.F0.g1(0, 0);
                }
            } else if (i2 == 2) {
                K(false, false);
                P(false, false);
                if (i14Var.getCurrentItem() != 1) {
                    i14Var.x(1, false);
                }
                b24 b24Var = this.q0;
                if (b24Var != null) {
                    b24Var.m(0);
                }
                y04 y04Var = this.p0;
                if (y04Var != null && (g34Var = y04Var.r) != null) {
                    g34Var.K1(null);
                }
            }
        } else {
            K(true, false);
            P(false, false);
            if (i14Var.getCurrentItem() != 0) {
                i14Var.x(0, !z);
            }
            if (z2) {
                hm.d3(new l04(this, (byte) 3), 350L);
            }
        }
        L(true);
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            f14 f14Var = this.H0;
            f14Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            f14Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            eq4 eq4Var = this.I0;
            eq4Var.setAlpha(f4);
            eq4Var.setTranslationY((-hm.L(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            eq4Var.setVisibility(i5);
            su suVar = this.N;
            suVar.setAlpha(f4);
            suVar.setTranslationY(hm.L(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            suVar.setVisibility(i6);
            R();
            this.y0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            t04 t04Var = this.W;
            t04Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            t04Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            eq4 eq4Var2 = this.V;
            eq4Var2.setAlpha(f6);
            eq4Var2.setTranslationY((-hm.L(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            eq4Var2.setVisibility(i3);
            su suVar2 = this.L;
            suVar2.setAlpha(f6);
            suVar2.setTranslationY(hm.L(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            suVar2.setVisibility(i6);
            R();
            this.K.invalidate();
        }
    }

    public final void C() {
        l34 l34Var = this.z0;
        if (l34Var != null) {
            l34Var.f();
        }
        o34 o34Var = this.A0;
        if (o34Var != null) {
            o34Var.f();
        }
        if (xx2.e().E) {
            xx2.e().b();
        }
        xx2.e().k();
    }

    public final void D(int i) {
        u24 u24Var = this.u1;
        if ((u24Var != null && u24Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView w = w(i);
        this.R0[i] = 0;
        w.setTranslationY(0.0f);
    }

    public final void E(int i, int i2) {
        u14 u14Var = this.R;
        View m = u14Var.m(i);
        int K0 = u14Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > u14Var.J * 9.0f) || !rha.c()) {
            if (u14Var.K0() < i) {
                i3 = 0;
            }
            ey6 ey6Var = this.c0;
            ey6Var.b = i3;
            ey6Var.m(i, i2, false, false);
            return;
        }
        this.K0 = true;
        gx3 gx3Var = new gx3((byte) 1, this.Q.getContext(), this);
        gx3Var.a = i;
        gx3Var.p = i2;
        u14Var.v0(gx3Var);
    }

    public final void F(int i, int i2) {
        c14 c14Var = this.F0;
        View m = c14Var.m(i);
        int K0 = c14Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (c14Var.K0() < i) {
                i3 = 0;
            }
            ey6 ey6Var = this.b0;
            ey6Var.b = i3;
            ey6Var.m(i, i2, false, false);
            return;
        }
        this.K0 = true;
        this.E0.A0(i);
    }

    public final void G(c34 c34Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        u24 u24Var;
        d41 d41Var;
        if (c34Var != null) {
            if (c34Var.getSpan() != null) {
                if (this.u1 != null) {
                    long j = c34Var.getSpan().documentId;
                    TLRPC.Document document = c34Var.getSpan().document;
                    h24 h24Var = c34Var.e;
                    if (h24Var != null && h24Var.i) {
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
                            h24 h24Var2 = (h24) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = h24Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) h24Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) h24Var2.c.get(i2);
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
                        document = wm.e(i3, j);
                    }
                    if (document != null) {
                        str4 = s67.U(document);
                    } else {
                        str4 = null;
                    }
                    if (!s67.m3(document) && !aec.h(i3).p() && (((u24Var = this.u1) == null || !u24Var.h()) && !this.V0 && !z)) {
                        L(false);
                        e eVar = this.Z1;
                        if (eVar != null) {
                            d41Var = d41.b0(eVar);
                        } else {
                            d41Var = new d41(this.r, this.a2);
                        }
                        if (!this.i2 && eVar != null) {
                            d41Var.K(2131624185, hm.S2(nd6.M0(2131743486, null)), nd6.M0(2131747512, null), new l04(this, (byte) 5)).j();
                        } else {
                            d41Var.r(document, hm.S2(nd6.M0(2131743487, null)), nd6.M0(2131746730, null), new l04(this, (byte) 4)).j();
                        }
                        this.i2 = !this.i2;
                        return;
                    }
                    this.D2 = SystemClock.elapsedRealtime();
                    L(true);
                    d("animated_" + j);
                    this.u1.w(j, document, str4, c34Var.c);
                    return;
                }
                return;
            }
            this.D2 = SystemClock.elapsedRealtime();
            L(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) c34Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!c34Var.c && (str3 = (String) uw3.j.get(str2)) != null) {
                    str2 = c(str2, str3);
                }
                d(str2);
                u24 u24Var2 = this.u1;
                if (u24Var2 != null) {
                    u24Var2.m(uw3.c(str2));
                    return;
                }
                return;
            }
            u24 u24Var3 = this.u1;
            if (u24Var3 != null) {
                u24Var3.m(uw3.c(str));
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
            if (((p34) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((p34) arrayList2.get(i));
            }
            if (((p34) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((p34) arrayList2.get(i));
            }
            if (((p34) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((p34) arrayList2.get(i));
            }
            i++;
        }
        ex7 ex7Var = this.x;
        if (ex7Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            hm.T3(ex7Var, z5, 1.0f, true, z4);
        }
        i14 i14Var = this.h;
        if (i14Var != null) {
            i14Var.setAdapter(null);
            i14Var.setAdapter(this.M0);
            if (ex7Var != null) {
                ex7Var.setViewPager(i14Var);
            }
        }
    }

    public final void I(final cq4 cq4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        o34 o34Var;
        t24 t24Var;
        if (stickerSet != null) {
            if (!z || (t24Var = this.T) == null || t24Var.d == stickerSet.id) {
                if (!z && (o34Var = this.A0) != null && o34Var.d != stickerSet.id) {
                    return;
                }
                final boolean D0 = iu6.d0(this.d1).D0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (D0) {
                    if (z3) {
                        G = nd6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = nd6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = nd6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = nd6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = nd6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = nd6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                cq4Var.i(G, z2, true);
                cq4Var.m0.a(!D0, z2);
                cq4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        t34 t34Var = t34.this;
                        iu6 d0 = iu6.d0(t34Var.d1);
                        Context context = t34Var.getContext();
                        if (D0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = t34Var.Z1;
                        FrameLayout frameLayout = t34Var.s;
                        cq4 cq4Var2 = cq4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        d0.j2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new q9a(t34Var, cq4Var2, tLObject2, stickerSet2, document2, z6), false);
                        t34Var.I(cq4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void J(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        ex7 ex7Var = this.x;
        if (ex7Var != null) {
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
            LinearLayout linearLayout = ex7Var.d;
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
                i14 i14Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && i14Var.getCurrentItem() != 0) {
                        K(true, true);
                        P(false, true);
                        i14Var.x(0, false);
                    }
                } else if (i2 != 0 && i14Var.getCurrentItem() != 1) {
                    K(false, true);
                    P(false, true);
                    i14Var.x(1, false);
                }
            }
        }
    }

    public final void K(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        j14 j14Var = this.y;
        Object tag = j14Var.getTag();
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
            j14Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    j14Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.G = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(j14Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(j14Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(j14Var, View.SCALE_Y, f5));
                this.G.setDuration(200L);
                this.G.setInterpolator(r53.g);
                this.G.addListener(new q14(this, z, (byte) 0));
                this.G.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            j14Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            j14Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            j14Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            j14Var.setVisibility(i);
        }
    }

    public final void L(boolean z) {
        Integer num;
        this.I = 0.0f;
        u24 u24Var = this.u1;
        if (u24Var != null && u24Var.z()) {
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
            this.a0.setInterpolator(r53.g);
            this.a0.addListener(new wh2(this, (byte) 19));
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
            m75 u = u(i);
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
        TLRPC.Chat N0 = ye7.t1(this.d1).N0(Long.valueOf(this.v1));
        if (N0 != null) {
            xb xbVar = this.O0;
            if (z) {
                if (!de2.N(N0) && (tL_chatBannedRights = N0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.Z1;
                    if (!(eVar instanceof zv1) || !((zv1) eVar).V4()) {
                        if (z2) {
                            xbVar.setText(nd6.M0(2131749285, null));
                        } else if (z3) {
                            xbVar.setText(nd6.M0(2131749284, null));
                        } else {
                            xbVar.setText(nd6.M0(2131749278, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = N0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (hm.B1(tL_chatBannedRights2)) {
                        if (z2) {
                            xbVar.setText(nd6.M0(2131753904, null));
                        } else if (z3) {
                            xbVar.setText(nd6.M0(2131753930, null));
                        } else {
                            xbVar.setText(nd6.M0(2131753895, null));
                        }
                    } else {
                        if (z2) {
                            xbVar.setText(nd6.a0("AttachPlainRestricted", null, 2131753905, nd6.v(N0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = N0.banned_rights;
                        if (z3) {
                            xbVar.setText(nd6.a0("AttachGifRestricted", null, 2131753931, nd6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            xbVar.setText(nd6.a0("AttachStickersRestricted", null, 2131753896, nd6.v(tL_chatBannedRights3.until_date)));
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
                translationY = hm.L(12.0f);
            } else {
                translationY = xbVar.getTranslationY();
                f2 = hm.L(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(xbVar, View.TRANSLATION_Y, translationY, f2));
            r04 r04Var = this.Q2;
            if (r04Var != null) {
                hm.r(r04Var);
            }
            if (z) {
                r04 r04Var2 = new r04(this, z2, z3, (byte) 0);
                this.Q2 = r04Var2;
                hm.d3(r04Var2, 3500L);
            }
            this.P2.setDuration(320L);
            this.P2.setInterpolator(r53.h);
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
                this.H.setInterpolator(r53.g);
                this.H.addListener(new q14(this, z, (byte) 1));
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
        w04 w04Var = this.i0;
        if (w04Var != null) {
            int childCount = w04Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = w04Var.getChildAt(i);
                if (childAt instanceof by2) {
                    ImageReceiver photoImage = ((by2) childAt).getPhotoImage();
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
        int L;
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
            if ((!hm.E && ((eVar = this.Z1) == null || !eVar.isInBubbleMode())) || this.W0) {
                L = view.getHeight();
            } else {
                L = hm.L(1.0f);
            }
            float f2 = f - L;
            int i = (this.r2 > 0.0f ? 1 : (this.r2 == 0.0f ? 0 : -1));
            FrameLayout frameLayout = this.n;
            if (i >= 0) {
                f2 += getMeasuredHeight() - this.r2;
            } else if (frameLayout.getTop() - f2 < 0.0f || !this.x2) {
                f2 = 0.0f;
            }
            float U1 = (-f2) + hm.U1(this.E2.e, hm.L(50.0f), -this.q2);
            frameLayout.setTranslationY(U1);
            if (this.e0) {
                this.r.setTranslationY(U1);
            }
        }
    }

    public final void S() {
        h34 h34Var;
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
        zz3 zz3Var;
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
        } else if (!hm.E && !this.O1) {
            int i = brb.zf;
            setBackgroundColor(x(i));
            if (this.e0) {
                view.setBackgroundColor(x(i));
            }
        } else {
            Drawable background = getBackground();
            int x16 = x(brb.zf);
            if (background != null && (background != this.G2 || x16 != this.H2)) {
                this.G2 = background;
                this.H2 = x16;
                background.setColorFilter(new PorterDuffColorFilter(x16, PorterDuff.Mode.MULTIPLY));
            }
        }
        y14 y14Var = this.J;
        if (y14Var != null) {
            if (this.v0) {
                y14Var.setBackgroundColor(x(brb.zf));
                this.P.setBackgroundColor(x(brb.Cf));
            } else {
                y14Var.setBackground(null);
            }
        }
        hy3 hy3Var = this.C1;
        if (hy3Var != null) {
            hy3Var.c.a();
        }
        int i2 = 0;
        while (true) {
            h34Var = this.W;
            z = this.j2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                h34Var = this.H0;
            } else if (i2 != 1) {
                h34Var = this.p0;
            }
            if (h34Var != null) {
                f34 f34Var = h34Var.d;
                FrameLayout frameLayout = h34Var.n;
                boolean z4 = this.v0;
                View view2 = h34Var.f;
                if (z4) {
                    view2.setBackgroundColor(x(brb.zf));
                } else {
                    view2.setBackground(null);
                }
                h34Var.e.setBackgroundColor(x(brb.Cf));
                vy9 vy9Var = h34Var.c;
                if (z) {
                    x12 = t(0.4f);
                } else {
                    x12 = x(brb.Bf);
                }
                vy9Var.a(x12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    x13 = t(0.06f);
                } else {
                    x13 = x(brb.Af);
                }
                brb.A1(x13, background2);
                frameLayout.invalidate();
                if (z) {
                    x14 = t(0.45f);
                } else {
                    x14 = x(brb.Bf);
                }
                f34Var.setHintTextColor(x14);
                if (z) {
                    x15 = t(0.8f);
                } else {
                    x15 = x(brb.G6);
                }
                f34Var.setTextColor(x15);
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(x(brb.Sf));
        }
        g24 g24Var = this.Q;
        if (g24Var != null) {
            g24Var.setGlowColor(x(brb.zf));
        }
        b14 b14Var = this.E0;
        if (b14Var != null) {
            b14Var.setGlowColor(x(brb.zf));
        }
        g14 g14Var = this.C0;
        if (g14Var != null) {
            g14Var.setIndicatorColor(x(brb.If));
            g14Var.setUnderlineColor(x(brb.Cf));
            if (this.v0) {
                g14Var.setBackgroundColor(x(brb.zf));
            } else {
                g14Var.setBackground(null);
            }
        }
        b24 b24Var = this.q0;
        if (b24Var != null) {
            b24Var.setIndicatorColor(x(brb.If));
            b24Var.setUnderlineColor(x(brb.Cf));
            if (this.v0) {
                b24Var.setBackgroundColor(x(brb.zf));
            } else {
                b24Var.setBackground(null);
            }
        }
        if (z) {
            x = t(0.6f);
        } else {
            x = x(brb.Jf);
        }
        if (x != this.I2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.I2 = x;
        j14 j14Var = this.y;
        if (j14Var != null) {
            if (z2) {
                j14Var.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
            }
            if (h34Var == null) {
                Drawable background3 = j14Var.getBackground();
                int i3 = brb.zf;
                brb.F1(background3, x(i3), false);
                brb.F1(j14Var.getBackground(), x(i3), true);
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
                ((ShapeDrawable) xbVar.getBackground()).getPaint().setColor(x(brb.hg));
                xbVar.invalidate();
            }
            xbVar.setTextColor(x(brb.gg));
        }
        y24 y24Var = this.k0;
        if (y24Var != null) {
            a34 a34Var = y24Var.e;
            int i4 = brb.Df;
            int x17 = x(i4);
            if (x17 != this.J2) {
                this.J2 = x17;
                a34Var.a.setColorFilter(new PorterDuffColorFilter(x17, PorterDuff.Mode.MULTIPLY));
            }
            a34Var.b.setTextColor(x(i4));
            a34Var.c.setProgressColor(x(brb.h6));
        }
        int x18 = x(brb.Fi);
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
                x10 = x(brb.Ff);
            }
            brb.C1(drawable, x10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                x11 = t(0.8f);
            } else {
                x11 = x(brb.Gf);
            }
            brb.C1(drawable2, x11, true);
            i5++;
        }
        if (y14Var != null && (zz3Var = y14Var.y) != null) {
            zz3Var.d();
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
                x8 = x(brb.Ef);
            }
            brb.C1(drawable3, x8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                x9 = t(0.8f);
            } else {
                x9 = x(brb.Gf);
            }
            brb.C1(drawable4, x9, true);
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
                x6 = x(brb.Ef);
            }
            brb.C1(drawable5, x6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                x7 = t(0.8f);
            } else {
                x7 = x(brb.Gf);
            }
            brb.C1(drawable6, x7, true);
            i7++;
        }
        oqb oqbVar = this.b2;
        if (oqbVar != null) {
            if (z) {
                x4 = t(0.4f);
            } else {
                x4 = x(brb.Ff);
            }
            brb.C1(oqbVar, x4, false);
            if (z) {
                x5 = t(0.8f);
            } else {
                x5 = x(brb.Gf);
            }
            brb.C1(oqbVar, x5, true);
        }
        oqb oqbVar2 = this.c2;
        if (oqbVar2 != null) {
            if (z) {
                x2 = t(0.4f);
            } else {
                x2 = x(brb.If);
            }
            brb.C1(oqbVar2, x2, false);
            if (z) {
                x3 = t(0.8f);
            } else {
                x3 = x(brb.If);
            }
            brb.C1(oqbVar2, x3, true);
        }
    }

    public final void T() {
        g24 g24Var = this.Q;
        if (g24Var != null) {
            for (int i = 0; i < g24Var.getChildCount(); i++) {
                View childAt = g24Var.getChildAt(i);
                if (childAt instanceof l24) {
                    ((l24) childAt).a(true);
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
                d24 d24Var = this.S;
                int i4 = d24Var.c;
                ArrayList arrayList = d24Var.y;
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
                        String[][] strArr = py3.f;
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
                        ArrayList<h24> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                h24 h24Var = (h24) this.r1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = h24Var.b.id;
                                    if (j == j2 && (!h24Var.g || (!h24Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = py3.a;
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
        g34 g34Var;
        int i2;
        boolean z3;
        boolean z4;
        b24 b24Var = this.q0;
        int currentPosition = b24Var.getCurrentPosition();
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
        b24Var.d(false);
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        Drawable[] drawableArr = this.a1;
        if (!isEmpty) {
            this.s0 = 0;
            b24Var.b(0, drawableArr[0]).setContentDescription(nd6.M0(2131746059, null));
            i = 1;
        } else {
            i = 0;
        }
        this.t0 = i;
        b24Var.b(1, drawableArr[1]).setContentDescription(nd6.M0(2131750767, null));
        this.u0 = i + 1;
        Typeface typeface = hm.a;
        int i4 = this.d1;
        ArrayList arrayList = ye7.t1(i4).y3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            qw3 g = uw3.g(str);
            if (g != null) {
                TLRPC.Document V = iu6.d0(i4).V(str);
                String k = mk9.k(i5 + 3, "tab");
                int i6 = b24Var.y;
                b24Var.y = i6 + 1;
                r6b r6bVar = (r6b) b24Var.n.get(k);
                if (r6bVar != null) {
                    b24Var.g(k, r6bVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    r6bVar = new r6b(b24Var.getContext(), 2);
                    r6bVar.setFocusable(true);
                    r6bVar.setOnClickListener(new uo8(b24Var, (byte) 16));
                    r6bVar.setExpanded(b24Var.g0);
                    r6bVar.a(b24Var.j0);
                    b24Var.e.addView(r6bVar, i6);
                }
                r6bVar.d = false;
                r6bVar.setTag(2131296463, Integer.valueOf(i6));
                r6bVar.setTag(2131296593, g);
                r6bVar.setTag(2131296587, V);
                if (i6 == b24Var.E) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                r6bVar.setSelected(z4);
                b24Var.h.put(k, r6bVar);
                r6bVar.setContentDescription(str);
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
        b24Var.h();
        b24Var.q();
        if (z && isEmpty) {
            b24Var.m(this.t0);
            y04 y04Var = this.p0;
            if (y04Var != null && (g34Var = y04Var.r) != null) {
                g34Var.K1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = lkc.a;
        if (b24Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    b24Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                b24Var.k(i7 - 1, 0);
            }
        }
    }

    public final void W() {
        y24 y24Var;
        int size = this.j1.size();
        long p = iu6.p(Integer.MAX_VALUE, this.j1);
        ArrayList arrayList = new ArrayList(iu6.d0(this.d1).j0);
        this.j1 = arrayList;
        long p2 = iu6.p(Integer.MAX_VALUE, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            V();
        }
        if ((size != this.j1.size() || p != p2) && (y24Var = this.o0) != null) {
            y24Var.f();
        }
    }

    public final void Y(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        wqb wqbVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final g14 g14Var = this.C0;
        if (g14Var != null) {
            qrb qrbVar = g14Var.e;
            if (g14Var.s != null) {
                return;
            }
            this.G1 = -2;
            this.H1 = -2;
            this.I1 = -2;
            this.J1 = -2;
            final byte b2 = 0;
            this.f0 = false;
            this.F1 = 0;
            int currentPosition = g14Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.z1.size() != 0 || this.A1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            g14Var.d(z2);
            int i2 = this.d1;
            iu6 d0 = iu6.d0(i2);
            SharedPreferences sharedPreferences = ye7.t1(i2).Z3;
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
            r34 r34Var = this.G0;
            if (r34Var != null) {
                r34Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            wqb wqbVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (d0.v0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                r6b c = g14Var.c(i, drawableArr[i]);
                c.h.setText(nd6.M0(2131750764, null));
                c.setContentDescription(nd6.M0(2131750766, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                r6b c2 = g14Var.c(1, drawableArr[1]);
                c2.h.setText(nd6.M0(2131750771, null));
                c2.setContentDescription(nd6.M0(2131750774, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                r6b c3 = g14Var.c(0, drawableArr[0]);
                c3.h.setText(nd6.M0(2131746058, null));
                c3.setContentDescription(nd6.M0(2131746059, null));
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
            ArrayList w0 = ye7.t1(i2).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = ye7.t1(i2).Z3.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(this.K1.id));
                if (N0 != null && this.K1.stickerset != null && de2.N(N0)) {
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
                    TLRPC.Chat N02 = ye7.t1(i2).N0(Long.valueOf(this.K1.id));
                    if (N02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + N02.id;
                        int i10 = g14Var.y;
                        g14Var.y = i10 + 1;
                        r6b r6bVar = (r6b) g14Var.n.get(str);
                        if (r6bVar != null) {
                            g14Var.g(str, r6bVar, i10);
                        } else {
                            r6bVar = new r6b(g14Var.getContext(), b2);
                            r6bVar.setFocusable(true);
                            r6bVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    g14 g14Var2 = g14Var;
                                    switch (b3) {
                                        case 0:
                                            g14Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            g14Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            qrbVar.addView(r6bVar, i10);
                            r6bVar.x = true;
                            rc0 rc0Var = new rc0(wqbVar2);
                            rc0Var.s(hm.L(14.0f));
                            rc0Var.p(N02);
                            int i11 = g14Var.a;
                            df0 df0Var = r6bVar.e;
                            df0Var.setLayerNum(i11);
                            df0Var.g(N02, rc0Var);
                            df0Var.setAspectFit(true);
                            r6bVar.setExpanded(g14Var.g0);
                            r6bVar.a(g14Var.j0);
                            r6bVar.h.setText(N02.title);
                        }
                        r6bVar.d = true;
                        r6bVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == g14Var.E) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        r6bVar.setSelected(z5);
                        g14Var.h.put(str, r6bVar);
                    }
                    b = 0;
                    wqbVar = null;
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
                    Object w = ad4.w(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (w == null || tL_messages_stickerSet5.set.gifs) {
                        w = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = g14Var.y;
                    g14Var.y = i13 + 1;
                    r6b r6bVar2 = (r6b) g14Var.n.get(str2);
                    if (r6bVar2 != null) {
                        g14Var.g(str2, r6bVar2, i13);
                    } else {
                        r6bVar2 = new r6b(g14Var.getContext(), 0);
                        r6bVar2.setFocusable(true);
                        r6bVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                g14 g14Var2 = g14Var;
                                switch (b3) {
                                    case 0:
                                        g14Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        g14Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        r6bVar2.setExpanded(g14Var.g0);
                        r6bVar2.a(g14Var.j0);
                        qrbVar.addView(r6bVar2, i13);
                    }
                    r6bVar2.e.setLayerNum(g14Var.a);
                    b = 0;
                    r6bVar2.d = false;
                    r6bVar2.setTag(w);
                    r6bVar2.setTag(2131296463, Integer.valueOf(i13));
                    r6bVar2.setTag(2131296593, tL_messages_stickerSet5);
                    r6bVar2.setTag(2131296587, document);
                    if (i13 == g14Var.E) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    r6bVar2.setSelected(z4);
                    g14Var.h.put(str2, r6bVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    wqbVar = null;
                    sb.append(nd6.M0(2131754752, null));
                    r6bVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                wqbVar2 = wqbVar;
            }
            g14Var.h();
            g14Var.q();
            if (currentPosition != 0) {
                g14Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Z() {
        boolean z;
        int i;
        h14 h14Var = this.D0;
        g14 g14Var = this.C0;
        if (g14Var != null && h14Var == null && this.u1 != null) {
            g14Var.setTranslationY(this.u1.o() * (-hm.L(50.0f)));
        }
        if (h14Var == null) {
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
        h14Var.setVisibility(i);
        if (z) {
            Rect rect = this.y2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.y0, rect, null);
            float o = this.u1.o() * hm.L(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.Y1 = false;
            }
            h14Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - h14Var.getTop()) - g14Var.getExpandedOffset()) - o;
            if (h14Var.getTranslationY() != translationY) {
                h14Var.setTranslationY(translationY);
                h14Var.invalidate();
            }
        }
        if (this.Y1 && z && this.Q0) {
            g14Var.i(true, this.X1);
            return;
        }
        this.Y1 = false;
        g14Var.i(false, this.X1);
    }

    @Override
    public final void a(int i) {
        setBottomInset(i);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t34.a0():void");
    }

    @Override
    public final void b(float f) {
        this.r2 = f;
        R();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || uw3.h(str)) {
                uw3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    uw3.s();
                    this.S.F(false);
                }
                uw3.r();
                if (!this.d2) {
                    ArrayList arrayList = this.B2;
                    if (arrayList == null) {
                        this.B2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = uw3.i;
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
        rfc rfcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = op7.x0;
        d24 d24Var = this.S;
        l04 l04Var = this.R2;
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
                    hm.r(l04Var);
                    hm.d3(l04Var, 100L);
                    return;
                }
                d24Var.F(false);
            }
        } else if (i == op7.r3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                d24Var.F(true);
            }
        } else if (i == op7.X0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == op7.z0) {
            a0();
            ex7 ex7Var = this.x;
            if (ex7Var != null) {
                int childCount = ex7Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    ex7Var.getChildAt(i4).invalidate();
                }
            }
            Y(false);
        } else if (i == op7.A0) {
            if (d24Var != null) {
                d24Var.F(false);
            }
        } else {
            int i5 = op7.B0;
            t24 t24Var = this.T;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    o34 o34Var = this.A0;
                    if (o34Var != null && o34Var.d == longValue2 && o34Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        o34Var.f = tL_messages_stickerSet.documents;
                        o34Var.f();
                    }
                    if (t24Var != null && t24Var.d == longValue2 && t24Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        t24Var.f = tL_messages_stickerSet.documents;
                        t24Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.K1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    Y(false);
                }
                HashMap hashMap = this.s1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((rfc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (rfcVar = (rfc) hashMap.remove(l)) != null) {
                    rfcVar.a(tL_messages_stickerSet);
                }
                hm.r(l04Var);
                hm.d3(l04Var, 100L);
                return;
            }
            int i6 = op7.l4;
            g24 g24Var = this.Q;
            if (i == i6) {
                b14 b14Var = this.E0;
                if (b14Var != null) {
                    int childCount2 = b14Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = b14Var.getChildAt(i7);
                        if ((childAt instanceof q6b) || (childAt instanceof t5b)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (g24Var != null) {
                    g24Var.invalidate();
                    int childCount3 = g24Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = g24Var.getChildAt(i8);
                        if (childAt2 instanceof c34) {
                            childAt2.invalidate();
                        }
                    }
                }
                hy3 hy3Var = this.C1;
                if (hy3Var != null) {
                    hy3Var.c.invalidate();
                }
                b24 b24Var = this.q0;
                if (b24Var != null) {
                    qrb qrbVar = b24Var.e;
                    int childCount4 = qrbVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        qrbVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == op7.K2) {
                if (g24Var != null && this.e0) {
                    if ((this.W.c.k == 2 || g24Var.getAdapter() == t24Var) && !TextUtils.isEmpty(t24Var.w)) {
                        t24Var.E(t24Var.w, true);
                    }
                }
            } else if (i == op7.i5) {
                if (d24Var != null) {
                    d24Var.F(false);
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
                canvas.drawColor(co2.p(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float Q0 = hm.Q0(this.q2);
            if (Q0 > 0.0f) {
                int p1 = brb.p1(Q0, x(brb.zf));
                int i = this.A2;
                GradientDrawable gradientDrawable = this.z2;
                if (i != p1) {
                    gradientDrawable.setColors(new int[]{p1, brb.p1(0.66f, p1), co2.p(p1, 0)});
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
        r14 r14Var = new r14(getContext(), i2);
        r14Var.a = !z ? 1 : 0;
        u(i).v0(r14Var);
    }

    public final void g(boolean z) {
        if (z) {
            W();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = iu6.d0(i).j0(0, true);
        this.l1 = iu6.d0(i).j0(2, false);
        if (aec.h(i).p()) {
            this.m1 = iu6.d0(i).j0(7, false);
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
        if (ye7.t1(i).N3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (s67.W3((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (s67.W3((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            Y(false);
        }
        l34 l34Var = this.z0;
        if (l34Var != null) {
            l34Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<h24> getEmojipacks() {
        ArrayList<h24> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i < arrayList2.size()) {
                h24 h24Var = (h24) arrayList2.get(i);
                boolean z = h24Var.g;
                ArrayList arrayList3 = this.q1;
                if ((!z && (h24Var.f || arrayList3.contains(Long.valueOf(h24Var.b.id)))) || (h24Var.g && !h24Var.f && !arrayList3.contains(Long.valueOf(h24Var.b.id)))) {
                    arrayList.add(h24Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return uw3.i;
        }
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        if (uw3.i.size() != this.C2) {
            this.B2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = uw3.i;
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
        g14 g14Var = this.C0;
        if (g14Var == null) {
            return 0.0f;
        }
        return g14Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        u24 u24Var = this.u1;
        fn0 fn0Var = this.b;
        g24 g24Var = this.Q;
        t04 t04Var = this.W;
        if (u24Var != null && u24Var.z()) {
            xa9 L = g24Var.L(0);
            if (L == null) {
                t04Var.e(true, !z);
            } else {
                if (L.a.getTop() < g24Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                t04Var.e(z2, !z);
            }
            M(false, !z);
            t04Var.setTranslationY(fn0Var.e * hm.L(15.0f));
        } else if (t04Var != null && g24Var != null) {
            xa9 L2 = g24Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            t04Var.setTranslationY((fn0Var.e * hm.L(15.0f)) + i);
            t04Var.e(false, !z);
            i(Math.round(this.J.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.S0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        xa9 L = this.Q.L(0);
        int L2 = hm.L(38.0f) + i;
        if (L2 > 0 && (L == null || L.a.getBottom() < L2)) {
            z = true;
        }
        M(z, !this.L1);
    }

    public final void j(int i, View view) {
        g24 g24Var;
        xa9 L;
        int i2;
        y14 y14Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            y14Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.g0) {
            u24 u24Var = this.u1;
            if (u24Var == null || !u24Var.z()) {
                if (i > 0 && (g24Var = this.Q) != null && g24Var.getVisibility() == 0 && (L = g24Var.L(0)) != null) {
                    int top = L.a.getTop();
                    if (this.e0) {
                        i2 = this.c1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= g24Var.getPaddingTop()) {
                        return;
                    }
                }
                int i3 = iArr[1] - i;
                iArr[1] = i3;
                if (i3 > 0) {
                    iArr[1] = 0;
                } else if (i3 < (-hm.L(108.0f))) {
                    iArr[1] = -hm.L(108.0f);
                }
                y14Var.setTranslationY(Math.max(-hm.L(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        z24 z24Var;
        int M0;
        w04 w04Var = this.i0;
        if (w04Var != null && (w04Var.getAdapter() instanceof y24)) {
            y24 y24Var = (y24) w04Var.getAdapter();
            if (!y24Var.s && y24Var.h == 0 && !y24Var.y.isEmpty() && (M0 = (z24Var = this.j0).M0()) != -1 && M0 > z24Var.A() - 5) {
                String str = y24Var.x;
                String str2 = y24Var.r;
                boolean z2 = y24Var.w;
                y24Var.F(str, str2, true, z2, z2);
            }
        }
        u24 u24Var = this.u1;
        y04 y04Var = this.p0;
        if (u24Var != null && u24Var.z()) {
            boolean z3 = false;
            xa9 L = w04Var.L(0);
            if (L == null) {
                y04Var.e(true, !z);
                return;
            }
            if (L.a.getTop() < w04Var.getPaddingTop()) {
                z3 = true;
            }
            y04Var.e(z3, !z);
        } else if (y04Var != null && w04Var != null) {
            y04Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        g14 g14Var = this.C0;
        if (g14Var != null && (K0 = this.F0.K0()) != -1) {
            int i = this.H1;
            if (i <= 0 && (i = this.G1) <= 0) {
                i = this.F1;
            }
            g14Var.k(this.z0.F(K0), i);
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
            aa9 adapter = this.i0.getAdapter();
            y24 y24Var = this.o0;
            if (adapter == y24Var && y24Var.J >= 0 && this.t0 >= 0 && this.s0 >= 0 && (K0 = this.j0.K0()) != -1) {
                if (K0 >= y24Var.J) {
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
        u24 u24Var = this.u1;
        fn0 fn0Var = this.a;
        b14 b14Var = this.E0;
        boolean z2 = false;
        f14 f14Var = this.H0;
        if (u24Var != null && u24Var.z()) {
            xa9 L = b14Var.L(0);
            if (L == null) {
                f14Var.e(true, !z);
            } else {
                if (L.a.getTop() < b14Var.getPaddingTop()) {
                    z2 = true;
                }
                f14Var.e(z2, !z);
            }
            f14Var.setTranslationY(fn0Var.e * hm.L(15.0f));
        } else if (f14Var != null && b14Var != null) {
            xa9 L2 = b14Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            f14Var.setTranslationY((fn0Var.e * hm.L(15.0f)) + i);
            f14Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        xa9 L;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        u24 u24Var = this.u1;
        if ((u24Var == null || !u24Var.z()) && !this.K0) {
            u99 v = v(i);
            if (i2 > 0 && v != null && v.getVisibility() == 0 && (L = v.L(0)) != null && L.a.getTop() + this.c1 >= v.getPaddingTop()) {
                return;
            }
            int[] iArr = this.R0;
            int i3 = iArr[i] - i2;
            iArr[i] = i3;
            if (i3 > 0) {
                iArr[i] = 0;
            } else if (i3 < (-hm.L(288.0f))) {
                iArr[i] = -hm.L(288.0f);
            }
            if (i == 0) {
                Z();
            } else {
                w(i).setTranslationY(Math.max(-hm.L(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nba nbaVar = this.M2;
        if (nbaVar != null) {
            nbaVar.a();
            this.M2 = null;
        }
        nba nbaVar2 = (nba) new ov0(op7.f(this.d1), this).b;
        nbaVar2.e(op7.l4);
        nbaVar2.b(op7.K2);
        nbaVar2.b(op7.r3);
        this.M2 = nbaVar2;
        if (this.z0 != null) {
            nbaVar2.b(op7.x0);
            nbaVar2.b(op7.X0);
            nbaVar2.b(op7.z0);
            nbaVar2.b(op7.B0);
            nbaVar2.b(op7.i5);
            hm.c3(new l04(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hy3 hy3Var = this.C1;
        if (hy3Var != null && hy3Var.isShowing()) {
            hy3Var.dismiss();
        }
        xx2 e = xx2.e();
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
        boolean z = hm.E;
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
                    int i3 = brb.zf;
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
                setElevation(hm.L(2.0f));
            }
            setBackgroundResource(2131232755);
            Drawable background = getBackground();
            int i4 = brb.zf;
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
        HashMap hashMap = uw3.a;
        ye7.e1().edit().putBoolean("filled_default", true).commit();
        uw3.h.clear();
        uw3.i.clear();
        uw3.r();
        this.S.F(false);
    }

    public final void q(long j, boolean z) {
        h34 h34Var;
        v66 v66Var;
        View view;
        u99 u99Var;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        l34 l34Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = iu6.d0(this.d1).p0(j)) != null && (E = (l34Var = this.z0).E(p0)) >= 0 && E < l34Var.b()) {
            F(E, hm.L(48.0f));
        }
        int i4 = 0;
        y24 y24Var = this.k0;
        if (y24Var != null) {
            y24Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            u99 u99Var2 = this.E0;
            u99 u99Var3 = this.i0;
            y04 y04Var = this.p0;
            u99 u99Var4 = this.Q;
            if (i5 == 0) {
                h34Var = this.W;
                v66Var = this.R;
                view = this.J;
                u99Var = u99Var4;
            } else if (i5 == 1) {
                v66Var = this.j0;
                view = this.q0;
                u99Var = u99Var3;
                h34Var = y04Var;
            } else {
                h34Var = this.H0;
                v66Var = this.F0;
                view = this.C0;
                u99Var = u99Var2;
            }
            if (h34Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                g34 g34Var = h34Var.r;
                int i7 = i3;
                h34Var.d.setText("");
                if (g34Var != null) {
                    g34Var.K1(null);
                    g34Var.I1();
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
                        fArr2[i6] = hm.L(36.0f);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(u99Var, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = hm.L(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(h34Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = hm.L(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(u99Var, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.N0.setDuration(200L);
                    this.N0.setInterpolator(r53.h);
                    this.N0.addListener(new i8(this, v66Var, u99Var, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (h34Var != y04Var) {
                        h34Var.setTranslationY(hm.L(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (u99Var == u99Var2) {
                        i2 = i6;
                        u99Var.setPadding(i2, hm.L(36.0f), i2, hm.L(44.0f) + this.q2);
                    } else {
                        i2 = i6;
                        if (u99Var == u99Var3) {
                            u99Var.setPadding(i2, hm.L(40.0f), i2, hm.L(44.0f) + this.q2);
                        } else {
                            if (u99Var == u99Var4) {
                                u99Var.setPadding(hm.L(5.0f), hm.L(36.0f), hm.L(5.0f), hm.L(44.0f) + this.q2);
                            }
                            i2 = 0;
                        }
                    }
                    v66Var.g1(i2, i2);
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
        l34 l34Var;
        boolean z2 = this.T2;
        this.T2 = z;
        if (z2 && !z) {
            int i = this.B1;
            if (i == 0) {
                d24 d24Var = this.S;
                if (d24Var != null) {
                    d24Var.F(false);
                }
            } else if (i == 1) {
                y24 y24Var = this.o0;
                if (y24Var != null) {
                    y24Var.f();
                }
            } else if (i == 2 && (l34Var = this.z0) != null) {
                l34Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(lm0 lm0Var) {
        wqb wqbVar = this.a2;
        View view = this.y;
        if (view != null) {
            jm0 c = lm0Var.c(view, null, false);
            c.q(swd.e(wqbVar));
            c.s(hm.L(18.0f));
            c.r(hm.L(6.0f));
            view.setBackground(c);
        }
        View view2 = this.F;
        if (view2 != null) {
            jm0 c2 = lm0Var.c(view2, null, false);
            c2.q(swd.e(wqbVar));
            c2.s(hm.L(18.0f));
            c2.r(hm.L(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            jm0 c3 = lm0Var.c(view3, null, false);
            c3.q(swd.e(wqbVar));
            c3.s(hm.L(18.0f));
            c3.r(hm.L(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.E;
        if (view4 != null) {
            jm0 c4 = lm0Var.c(view4, null, false);
            c4.q(swd.e(wqbVar));
            c4.s(hm.L(18.0f));
            c4.r(hm.L(6.0f));
            view4.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.q2 != i) {
            this.q2 = i;
            f(i, this.L);
            f(i, this.N);
            f(hm.L(44.0f) + i, this.Q);
            f(hm.L(44.0f) + i, this.E0);
            f(hm.L(44.0f) + i, this.i0);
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

    public void setDelegate(u24 u24Var) {
        this.u1 = u24Var;
    }

    public void setDragListener(a24 a24Var) {
        this.P0 = a24Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        f14 f14Var = this.H0;
        if (f14Var != null) {
            f14Var.d.setEnabled(z);
        }
        y04 y04Var = this.p0;
        if (y04Var != null) {
            y04Var.d.setEnabled(z);
        }
        t04 t04Var = this.W;
        if (t04Var != null) {
            t04Var.d.setEnabled(z);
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
                uw3.s();
                this.S.F(false);
                nba nbaVar = this.N2;
                int i2 = this.d1;
                if (nbaVar == null) {
                    nbaVar = (nba) new ov0(op7.f(i2), this).b;
                    nbaVar.b(op7.x0);
                    this.N2 = nbaVar;
                }
                if (this.z0 != null) {
                    if (!this.O2) {
                        this.O2 = true;
                        nbaVar.b(op7.X0);
                    }
                    Y(false);
                    C();
                }
                g(true);
                g(false);
                iu6.d0(i2).Y0(true, true, false, 0);
                iu6.d0(i2).Y0(false, true, false, 0);
                iu6.d0(i2).Y0(false, true, false, 2);
            }
            m14 m14Var = this.U0;
            if (m14Var != null) {
                m14Var.a();
            }
        }
    }

    public final int t(float f) {
        return co2.p(brb.v0(brb.Nl, this.a2), (int) (f * 255.0f));
    }

    public final m75 u(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.j0;
                }
                no5.i(mk9.k(i, "Unexpected argument: "));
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
            h15 h15Var = this.m2;
            if (h15Var != null) {
                h15Var.a(x(brb.d6));
            }
            ex7 ex7Var = this.x;
            if (ex7Var != null) {
                ex7Var.setIndicatorColor(co2.p(x(brb.Gf), 20));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final u99 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.i0;
                }
                no5.i(mk9.k(i, "Unexpected argument: "));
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
                no5.i(mk9.k(i, "Unexpected argument: "));
                return null;
            }
            return this.J;
        }
        return this.C0;
    }

    public final int x(int i) {
        wqb wqbVar = this.a2;
        if (wqbVar != null) {
            return wqbVar.h(i);
        }
        return brb.w0(null, i, false);
    }

    public final void y() {
        f14 f14Var = this.H0;
        if (f14Var != null) {
            f14Var.a();
        }
        y04 y04Var = this.p0;
        if (y04Var != null) {
            y04Var.a();
        }
        t04 t04Var = this.W;
        if (t04Var != null) {
            t04Var.a();
        }
    }

    public final void z() {
        nba nbaVar = this.M2;
        if (nbaVar != null) {
            nbaVar.a();
            this.M2 = null;
        }
        nba nbaVar2 = this.N2;
        if (nbaVar2 != null) {
            nbaVar2.a();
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
