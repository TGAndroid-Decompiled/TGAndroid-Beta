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
public class m54 extends FrameLayout implements oxb, nb4, kv7, mv5 {
    public static final int U2 = 0;
    public final h54 A0;
    public final LongSparseArray A1;
    public int A2;
    public final i24 B0;
    public int B1;
    public ArrayList B2;
    public final z24 C0;
    public final a04 C1;
    public int C2;
    public final a34 D0;
    public final int D1;
    public long D2;
    public final ImageView E;
    public final u24 E0;
    public final int[] E1;
    public final on0 E2;
    public final ImageView F;
    public final v24 F0;
    public int F1;
    public ArrayList F2;
    public AnimatorSet G;
    public k54 G0;
    public int G1;
    public Drawable G2;
    public AnimatorSet H;
    public final y24 H0;
    public int H1;
    public int H2;
    public float I;
    public final ws4 I0;
    public int I1;
    public int I2;
    public final r34 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final m34 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public int K2;
    public final j7a L;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final us4 M;
    public final g44 M0;
    public int M1;
    public f9d M2;
    public final j7a N;
    public AnimatorSet N0;
    public final xv9 N1;
    public f9d N2;
    public final us4 O;
    public final ac O0;
    public boolean O1;
    public boolean O2;
    public final View P;
    public t34 P0;
    public int P1;
    public AnimatorSet P2;
    public final z34 Q;
    public boolean Q0;
    public boolean Q1;
    public k24 Q2;
    public final n34 R;
    public final int[] R0;
    public boolean R1;
    public final e24 R2;
    public final w34 S;
    public final ObjectAnimator[] S0;
    public v44 S1;
    public boolean S2;
    public final m44 T;
    public boolean T0;
    public float T1;
    public boolean T2;
    public k54 U;
    public f34 U0;
    public float U1;
    public final ws4 V;
    public boolean V0;
    public float V1;
    public final m24 W;
    public boolean W0;
    public float W1;
    public String[] X0;
    public float X1;
    public final Drawable[] Y0;
    public boolean Y1;
    public final Drawable[] Z0;
    public final e Z1;
    public final on0 a;
    public AnimatorSet a0;
    public final Drawable[] a1;
    public final rxb a2;
    public final on0 b;
    public final h27 b0;
    public final String[] b1;
    public final kxb b2;
    public int c;
    public final h27 c0;
    public final int c1;
    public final kxb c2;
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
    public final bx3 g2;
    public final b34 h;
    public final o24 h0;
    public boolean h1;
    public final i34 h2;
    public final p24 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public boolean i2;
    public final s44 j0;
    public ArrayList j1;
    public final boolean j2;
    public final r44 k0;
    public ArrayList k1;
    public final qt3 k2;
    public final u44 l0;
    public ArrayList l1;
    public final jc0 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final g55 m2;
    public final FrameLayout n;
    public final i24 n0;
    public final ArrayList n1;
    public final j45 n2;
    public final r44 o0;
    public final ArrayList o1;
    public boolean o2;
    public final r24 p0;
    public final ArrayList p1;
    public boolean p2;
    public final u34 q0;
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
    public n44 u1;
    public int u2;
    public boolean v0;
    public long v1;
    public long v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final g38 x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public final c34 y;
    public final s24 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final Rect y2;
    public final e54 z0;
    public final LongSparseArray z1;
    public final GradientDrawable z2;

    public m54(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final rxb rxbVar, boolean z6, boolean z7) {
        super(context);
        int y;
        int y2;
        int y3;
        int y4;
        int y5;
        int y6;
        int y7;
        int y8;
        int y9;
        int y10;
        int y11;
        int y12;
        int y13;
        int y14;
        int y15;
        int y16;
        int y17;
        int y18;
        e24 e24Var;
        boolean z8;
        int i;
        m34 m34Var;
        boolean z9;
        Context context2;
        final rxb rxbVar2;
        g55 g55Var;
        ArrayList arrayList;
        j45 j45Var;
        w34 w34Var;
        int i2;
        boolean z10;
        w34 w34Var2;
        boolean z11;
        boolean z12;
        tm0 tm0Var;
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 320L, false);
        this.b = new on0(1, this, f73Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.d0 = true;
        this.l0 = new u44(this);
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
        int i3 = wkc.t0;
        this.d1 = i3;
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
        this.g2 = new bx3(this, (byte) 2);
        this.h2 = new i34(this);
        this.i2 = true;
        j45 j45Var2 = new j45();
        this.n2 = j45Var2;
        this.r2 = -1.0f;
        this.t2 = -1;
        this.u2 = -1;
        this.v2 = -1L;
        this.w2 = false;
        this.x2 = true;
        this.y2 = new Rect();
        this.z2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.E2 = new on0(0, new f24(this, (byte) 3), f73Var, 380L, true);
        this.R2 = new e24(this, (byte) 1);
        this.S2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = rxbVar;
        this.j2 = z7;
        g55 g55Var2 = new g55();
        this.m2 = g55Var2;
        g55Var2.a(y(vxb.X5));
        if (z6) {
            s(true);
        }
        hp2.o(y(vxb.Fl), 30);
        int M = bm.M(50.0f);
        this.c1 = M;
        this.e0 = z4;
        if (z7) {
            y = t(0.4f);
            y2 = t(0.8f);
        } else {
            y = y(vxb.Df);
            y2 = y(vxb.Af);
        }
        kxb S = vxb.S(context, 2131232770, y, y2);
        if (z7) {
            y3 = t(0.4f);
            y4 = t(0.8f);
        } else {
            y3 = y(vxb.Df);
            y4 = y(vxb.Af);
        }
        kxb S2 = vxb.S(context, 2131232767, y3, y4);
        if (z7) {
            y5 = t(0.4f);
            y6 = t(0.8f);
        } else {
            y5 = y(vxb.Df);
            y6 = y(vxb.Af);
        }
        this.Y0 = new Drawable[]{S, S2, vxb.S(context, 2131232771, y5, y6)};
        if (z7) {
            y7 = t(0.4f);
            y8 = t(0.8f);
        } else {
            y7 = y(vxb.yf);
            y8 = y(vxb.Af);
        }
        kxb S3 = vxb.S(context, 2131232135, y7, y8);
        if (z7) {
            y9 = t(0.4f);
            y10 = t(0.8f);
        } else {
            y9 = y(vxb.yf);
            y10 = y(vxb.Af);
        }
        kxb S4 = vxb.S(context, 2131231069, y9, y10);
        if (z7) {
            y11 = t(0.4f);
            y12 = t(0.8f);
        } else {
            y11 = y(vxb.yf);
            y12 = y(vxb.Af);
        }
        kxb S5 = vxb.S(context, 2131231072, y11, y12);
        if (z7) {
            y13 = t(0.4f);
            y14 = t(0.8f);
        } else {
            y13 = y(vxb.yf);
            y14 = y(vxb.Af);
        }
        kxb S6 = vxb.S(context, 2131231070, y13, y14);
        this.b2 = S6;
        int i4 = vxb.Cf;
        kxb S7 = vxb.S(context, 2131231071, y(i4), y(i4));
        this.c2 = S7;
        this.Z0 = new Drawable[]{S3, S4, S5, new LayerDrawable(new Drawable[]{S6, S7})};
        if (z7) {
            y15 = t(0.4f);
            y16 = t(0.8f);
        } else {
            y15 = y(vxb.yf);
            y16 = y(vxb.Af);
        }
        kxb S8 = vxb.S(context, 2131232135, y15, y16);
        if (z7) {
            y17 = t(0.4f);
            y18 = t(0.8f);
        } else {
            y17 = y(vxb.yf);
            y18 = y(vxb.Af);
        }
        this.a1 = new Drawable[]{S8, vxb.S(context, 2131232797, y17, y18)};
        this.b1 = new String[]{fi6.M0(2131751154, null), fi6.M0(2131751153, null), fi6.M0(2131751152, null), fi6.M0(2131751151, null), fi6.M0(2131751150, null), fi6.M0(2131751149, null), fi6.M0(2131751148, null), fi6.M0(2131751147, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(y(vxb.Mf));
        sj sjVar = zrc.a;
        this.N1 = new xv9(bm.M(6.0f));
        m34 m34Var2 = new m34(this, context);
        this.K = m34Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = m34Var2;
        arrayList2.add(obj);
        if (z) {
            my6.d0(i3).D(5);
            my6.d0(i3).y();
            this.f2 = new PorterDuffColorFilter(y(vxb.xi), PorterDuff.Mode.SRC_IN);
        }
        z34 z34Var = new z34(this, context);
        this.Q = z34Var;
        j45Var2.b(z34Var);
        ve3 ve3Var = new ve3();
        ve3Var.c = (short) 220;
        ve3Var.e = (short) 220;
        ve3Var.f = (short) 160;
        ve3Var.g = (short) 160;
        ve3Var.i = f73.g;
        z34Var.setItemAnimator(ve3Var);
        z34Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final m54 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                m54 m54Var = this.b;
                switch (b) {
                    case 0:
                        iz2 e = iz2.e();
                        z34 z34Var2 = m54Var.Q;
                        m54Var.getMeasuredHeight();
                        return e.i(motionEvent, z34Var2, null, m54Var.h2, rxbVar);
                    case 1:
                        return iz2.e().i(motionEvent, m54Var.i0, m54Var.n0, m54Var.h2, rxbVar);
                    default:
                        iz2 e2 = iz2.e();
                        u24 u24Var = m54Var.E0;
                        m54Var.getMeasuredHeight();
                        return e2.i(motionEvent, u24Var, m54Var.B0, m54Var.h2, rxbVar);
                }
            }
        });
        z34Var.setOnItemLongClickListener(new f24(this, (byte) 1));
        z34Var.setInstantClick(true);
        n34 n34Var = new n34(this);
        this.R = n34Var;
        z34Var.setLayoutManager(n34Var);
        z34Var.setTopGlowOffset(bm.M(38.0f));
        z34Var.setBottomGlowOffset(bm.M(36.0f));
        z34Var.setPadding(bm.M(5.0f), bm.M(36.0f), bm.M(5.0f), bm.M(44.0f));
        int i5 = vxb.tf;
        xyb.l(z34Var, 21, i5, rxbVar);
        z34Var.setItemSelectorColorProvider(new tu3((byte) 8));
        z34Var.setClipToPadding(false);
        n34Var.O = new o34(this);
        w34 w34Var3 = new w34(this);
        this.S = w34Var3;
        z34Var.setAdapter(w34Var3);
        z34Var.i(new ks(this, (byte) 5));
        this.T = new m44(this, context);
        m34Var2.addView(z34Var, x2f.c(-1.0f, -1));
        h27 h27Var = new h27(z34Var, n34Var);
        this.c0 = h27Var;
        h27Var.i = new p34(this);
        z34Var.setOnScrollListener(new q34(this));
        if (eVar != null) {
            e24Var = new e24(this, (byte) 2);
            i = -1;
            m34Var = m34Var2;
            z9 = z7;
            context2 = context;
            rxbVar2 = rxbVar;
            g55Var = g55Var2;
            arrayList = arrayList2;
            j45Var = j45Var2;
            w34Var = w34Var3;
            i2 = i4;
            z8 = z;
        } else {
            e24Var = null;
            z8 = z;
            i = -1;
            m34Var = m34Var2;
            z9 = z7;
            context2 = context;
            rxbVar2 = rxbVar;
            g55Var = g55Var2;
            arrayList = arrayList2;
            j45Var = j45Var2;
            w34Var = w34Var3;
            i2 = i4;
        }
        r34 r34Var = new r34(this, context2, rxbVar2, z8, e24Var, z9);
        this.J = r34Var;
        if (z4) {
            m24 m24Var = new m24(this, context2);
            this.W = m24Var;
            m34Var.addView(m24Var, new FrameLayout.LayoutParams(i, bm.h1() + M));
            m24Var.d.setOnFocusChangeListener(new n24(this));
            ws4 ws4Var = new ws4(context2, rxbVar2);
            this.V = ws4Var;
            ws4Var.setVisibility(8);
            ws4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final m54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    a54 a54Var;
                    byte b = r2;
                    m54 m54Var = this.b;
                    switch (b) {
                        case 0:
                            m44 m44Var = m54Var.T;
                            h44 h44Var = m44Var.c;
                            int childCount = h44Var.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                ((vs4) h44Var.getChildAt(i6)).a(false, true);
                            }
                            m44Var.d = 0L;
                            m44Var.G.b.a(false, true);
                            m44Var.f();
                            return;
                        case 1:
                            h54 h54Var = m54Var.A0;
                            h44 h44Var2 = h54Var.c;
                            int childCount2 = h44Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((vs4) h44Var2.getChildAt(i7)).a(false, true);
                            }
                            h54Var.d = 0L;
                            h54Var.R.a.a(false, true);
                            h54Var.f();
                            return;
                        case 2:
                            n44 n44Var = m54Var.u1;
                            if (n44Var != null) {
                                n44Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = m54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                a54Var = m54Var.W;
                            } else if (currentItem == 1) {
                                a54Var = m54Var.p0;
                            } else {
                                a54Var = m54Var.H0;
                            }
                            if (a54Var != null) {
                                y44 y44Var = a54Var.d;
                                y44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                y44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                y44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            m34Var.addView(ws4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(y(i5)) >= 255) {
            xyb.h(i5, rxbVar2, r34Var);
        }
        w34Var.G(true);
        r34Var.p(getEmojipacks());
        m34Var.addView(r34Var, x2f.c(36.0f, i));
        View view = new View(context2);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i6 = vxb.wf;
        xyb.h(i6, rxbVar2, view);
        w34 w34Var4 = w34Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, bm.h1(), 51);
        layoutParams.topMargin = bm.M(36.0f);
        m34Var.addView(view, layoutParams);
        us4 us4Var = new us4(context2, rxbVar2);
        this.M = us4Var;
        j7a j7aVar = new j7a(context2, rxbVar2, (byte) 16);
        this.L = j7aVar;
        j7aVar.setVisibility(8);
        j7aVar.addView(us4Var, x2f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        m34Var.addView(j7aVar, x2f.e(i, -2, 80));
        if (z2) {
            q3a q3aVar = q3a.b;
            if (z3) {
                o24 o24Var = new o24(this, context2);
                this.h0 = o24Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = o24Var;
                arrayList.add(obj2);
                p24 p24Var = new p24(this, context2);
                this.i0 = p24Var;
                j45Var.b(p24Var);
                p24Var.setClipToPadding(false);
                s44 s44Var = new s44(this);
                this.j0 = s44Var;
                p24Var.setLayoutManager(s44Var);
                p24Var.i(new q24(this));
                p24Var.setPadding(0, M, 0, bm.M(44.0f) + this.q2);
                ((qva) p24Var.getItemAnimator()).m = false;
                r44 r44Var = new r44(this, context2, true, Integer.MAX_VALUE);
                this.o0 = r44Var;
                p24Var.setAdapter(r44Var);
                this.k0 = new r44(this, context2, false, 0);
                p24Var.setOnScrollListener(new l54(this, 2));
                p24Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final m54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        m54 m54Var = this.b;
                        switch (b) {
                            case 0:
                                iz2 e = iz2.e();
                                z34 z34Var2 = m54Var.Q;
                                m54Var.getMeasuredHeight();
                                return e.i(motionEvent, z34Var2, null, m54Var.h2, rxbVar2);
                            case 1:
                                return iz2.e().i(motionEvent, m54Var.i0, m54Var.n0, m54Var.h2, rxbVar2);
                            default:
                                iz2 e2 = iz2.e();
                                u24 u24Var = m54Var.E0;
                                m54Var.getMeasuredHeight();
                                return e2.i(motionEvent, u24Var, m54Var.B0, m54Var.h2, rxbVar2);
                        }
                    }
                });
                ?? r6 = new of9(this) {
                    public final m54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void c(int i7, View view2) {
                        int i8;
                        String str;
                        byte b = r2;
                        m54 m54Var = this.b;
                        switch (b) {
                            case 0:
                                p24 p24Var2 = m54Var.i0;
                                r44 r44Var2 = m54Var.k0;
                                r44 r44Var3 = m54Var.o0;
                                if (m54Var.u1 != null) {
                                    r44Var3.getClass();
                                    ArrayList arrayList3 = r44Var3.y;
                                    if (p24Var2.getAdapter() == r44Var3) {
                                        if (i7 >= 0) {
                                            int i9 = r44Var3.I;
                                            if (i7 < i9) {
                                                m54Var.u1.u(view2, m54Var.j1.get(i7), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i9 > 0) {
                                                i8 = (i7 - i9) - 1;
                                            } else {
                                                i8 = i7;
                                            }
                                            if (i8 >= 0 && i8 < arrayList3.size()) {
                                                m54Var.u1.u(view2, arrayList3.get(i8), null, r44Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (p24Var2.getAdapter() == r44Var2 && i7 >= 0 && i7 < r44Var2.y.size()) {
                                        m54Var.u1.u(view2, r44Var2.y.get(i7), r44Var2.x, r44Var2.n, true, 0, 0);
                                        m54Var.X();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                fg9 adapter = m54Var.E0.getAdapter();
                                h54 h54Var = m54Var.A0;
                                if (adapter == h54Var) {
                                    str = h54Var.O;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof rcb) {
                                    rcb rcbVar = (rcb) view2;
                                    if (rcbVar.getSticker() != null && xa7.Y3(rcbVar.getSticker()) && !wkc.h(k5.a(m54Var.d1).a).p()) {
                                        iz2.e().n(rcbVar);
                                        return;
                                    }
                                    iz2.e().k();
                                    if (!rcbVar.r) {
                                        rcbVar.r = true;
                                        rcbVar.n = 0.5f;
                                        rcbVar.y = 0L;
                                        qcb qcbVar = rcbVar.a;
                                        qcbVar.setAlpha(0.5f * rcbVar.I);
                                        qcbVar.invalidate();
                                        rcbVar.s = System.currentTimeMillis();
                                        rcbVar.invalidate();
                                        m54Var.u1.x(rcbVar, rcbVar.getSticker(), str2, rcbVar.getParentObject(), rcbVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.n0 = r6;
                p24Var.setOnItemClickListener((of9) r6);
                o24Var.addView(p24Var, x2f.c(-1.0f, -1));
                r24 r24Var = new r24(this, context2);
                this.p0 = r24Var;
                o24Var.addView(r24Var, new FrameLayout.LayoutParams(-1, bm.h1() + M));
                u34 u34Var = new u34(this, context2, rxbVar2);
                this.q0 = u34Var;
                u34Var.setType(q3aVar);
                u34Var.setUnderlineHeight(bm.h1());
                u34Var.setIndicatorColor(y(i2));
                u34Var.setUnderlineColor(y(i6));
                xyb.h(i5, rxbVar2, u34Var);
                W();
                u34Var.setDelegate(new f24(this, (byte) 2));
                r44Var.F("", "", true, true, true);
            }
            s24 s24Var = new s24(this, context2, z5);
            this.y0 = s24Var;
            my6.d0(i3).D(0);
            my6.d0(i3).z();
            u24 u24Var = new u24(this, context2);
            this.E0 = u24Var;
            j45Var.b(u24Var);
            v24 v24Var = new v24(this);
            this.F0 = v24Var;
            u24Var.setLayoutManager(v24Var);
            v24Var.O = new w24(this);
            u24Var.setPadding(0, bm.M(36.0f), 0, bm.M(44.0f));
            u24Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = s24Var;
            arrayList.add(obj3);
            this.A0 = new h54(this, context2);
            e54 e54Var = new e54(this, context2);
            this.z0 = e54Var;
            u24Var.setAdapter(e54Var);
            u24Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final m54 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    m54 m54Var = this.b;
                    switch (b) {
                        case 0:
                            iz2 e = iz2.e();
                            z34 z34Var2 = m54Var.Q;
                            m54Var.getMeasuredHeight();
                            return e.i(motionEvent, z34Var2, null, m54Var.h2, rxbVar2);
                        case 1:
                            return iz2.e().i(motionEvent, m54Var.i0, m54Var.n0, m54Var.h2, rxbVar2);
                        default:
                            iz2 e2 = iz2.e();
                            u24 u24Var2 = m54Var.E0;
                            m54Var.getMeasuredHeight();
                            return e2.i(motionEvent, u24Var2, m54Var.B0, m54Var.h2, rxbVar2);
                    }
                }
            });
            ?? r4 = new of9(this) {
                public final m54 b;

                {
                    this.b = this;
                }

                @Override
                public final void c(int i7, View view2) {
                    int i8;
                    String str;
                    byte b = r2;
                    m54 m54Var = this.b;
                    switch (b) {
                        case 0:
                            p24 p24Var2 = m54Var.i0;
                            r44 r44Var2 = m54Var.k0;
                            r44 r44Var3 = m54Var.o0;
                            if (m54Var.u1 != null) {
                                r44Var3.getClass();
                                ArrayList arrayList3 = r44Var3.y;
                                if (p24Var2.getAdapter() == r44Var3) {
                                    if (i7 >= 0) {
                                        int i9 = r44Var3.I;
                                        if (i7 < i9) {
                                            m54Var.u1.u(view2, m54Var.j1.get(i7), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i9 > 0) {
                                            i8 = (i7 - i9) - 1;
                                        } else {
                                            i8 = i7;
                                        }
                                        if (i8 >= 0 && i8 < arrayList3.size()) {
                                            m54Var.u1.u(view2, arrayList3.get(i8), null, r44Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (p24Var2.getAdapter() == r44Var2 && i7 >= 0 && i7 < r44Var2.y.size()) {
                                    m54Var.u1.u(view2, r44Var2.y.get(i7), r44Var2.x, r44Var2.n, true, 0, 0);
                                    m54Var.X();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            fg9 adapter = m54Var.E0.getAdapter();
                            h54 h54Var = m54Var.A0;
                            if (adapter == h54Var) {
                                str = h54Var.O;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof rcb) {
                                rcb rcbVar = (rcb) view2;
                                if (rcbVar.getSticker() != null && xa7.Y3(rcbVar.getSticker()) && !wkc.h(k5.a(m54Var.d1).a).p()) {
                                    iz2.e().n(rcbVar);
                                    return;
                                }
                                iz2.e().k();
                                if (!rcbVar.r) {
                                    rcbVar.r = true;
                                    rcbVar.n = 0.5f;
                                    rcbVar.y = 0L;
                                    qcb qcbVar = rcbVar.a;
                                    qcbVar.setAlpha(0.5f * rcbVar.I);
                                    qcbVar.invalidate();
                                    rcbVar.s = System.currentTimeMillis();
                                    rcbVar.invalidate();
                                    m54Var.u1.x(rcbVar, rcbVar.getSticker(), str2, rcbVar.getParentObject(), rcbVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.B0 = r4;
            u24Var.setOnItemClickListener((of9) r4);
            xyb.l(u24Var, 21, i5, rxbVar2);
            s24Var.addView(u24Var);
            this.b0 = new h27(u24Var, v24Var);
            y24 y24Var = new y24(this, context2);
            this.H0 = y24Var;
            s24Var.addView(y24Var, new FrameLayout.LayoutParams(-1, bm.h1() + M));
            ws4 ws4Var2 = new ws4(context2, rxbVar2);
            this.I0 = ws4Var2;
            ws4Var2.setVisibility(8);
            ws4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final m54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    a54 a54Var;
                    byte b = r2;
                    m54 m54Var = this.b;
                    switch (b) {
                        case 0:
                            m44 m44Var = m54Var.T;
                            h44 h44Var = m44Var.c;
                            int childCount = h44Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((vs4) h44Var.getChildAt(i62)).a(false, true);
                            }
                            m44Var.d = 0L;
                            m44Var.G.b.a(false, true);
                            m44Var.f();
                            return;
                        case 1:
                            h54 h54Var = m54Var.A0;
                            h44 h44Var2 = h54Var.c;
                            int childCount2 = h44Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((vs4) h44Var2.getChildAt(i7)).a(false, true);
                            }
                            h54Var.d = 0L;
                            h54Var.R.a.a(false, true);
                            h54Var.f();
                            return;
                        case 2:
                            n44 n44Var = m54Var.u1;
                            if (n44Var != null) {
                                n44Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = m54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                a54Var = m54Var.W;
                            } else if (currentItem == 1) {
                                a54Var = m54Var.p0;
                            } else {
                                a54Var = m54Var.H0;
                            }
                            if (a54Var != null) {
                                y44 y44Var = a54Var.d;
                                y44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                y44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                y44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            s24Var.addView(ws4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            z24 z24Var = new z24(this, context2, rxbVar2, eVar, z10);
            this.C0 = z24Var;
            z24Var.setDragEnabled(true);
            z24Var.setWillNotDraw(false);
            z24Var.setType(q3aVar);
            z24Var.setUnderlineHeight(u24Var.canScrollVertically(-1) ? bm.h1() : 0);
            z24Var.setIndicatorColor(y(i2));
            z24Var.setUnderlineColor(y(i6));
            if (viewGroup != null && z10) {
                a34 a34Var = new a34(this, context2);
                this.D0 = a34Var;
                a34Var.addView(z24Var, x2f.e(-1, 36, 51));
                viewGroup.addView(a34Var, x2f.c(-2.0f, -1));
            } else {
                s24Var.addView(z24Var, x2f.e(-1, 36, 51));
            }
            Y(true);
            z24Var.setDelegate(new f24(this, (byte) 4));
            u24Var.setOnScrollListener(new l54(this, 0));
            us4 us4Var2 = new us4(context2, rxbVar2);
            this.O = us4Var2;
            j7a j7aVar2 = new j7a(context2, rxbVar2, (byte) 16);
            this.N = j7aVar2;
            j7aVar2.setVisibility(8);
            j7aVar2.addView(us4Var2, x2f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            s24Var.addView(j7aVar2, x2f.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        b34 b34Var = new b34(this, context2);
        this.h = b34Var;
        b34Var.b(new c45(j45Var, b34Var));
        b34Var.setOverScrollMode(2);
        g44 g44Var = new g44(this);
        this.M0 = g44Var;
        b34Var.setAdapter(g44Var);
        c34 c34Var = new c34(this, context2);
        this.y = c34Var;
        c34Var.setHapticFeedbackEnabled(true);
        c34Var.setImageResource(2131232766);
        int t = z7 ? t(0.6f) : y(vxb.Df);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        c34Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        c34Var.setScaleType(scaleType);
        c34Var.setContentDescription(fi6.M0(2131754916, null));
        c34Var.setFocusable(true);
        c34Var.setOnClickListener(new Object());
        h9f.a(c34Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, x2f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (bm.h1() / bm.p) + 40.0f));
        } else {
            addView(frameLayout, x2f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, x2f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, bm.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, x2f.e(-1, 48, 80));
            frameLayout3.addView(c34Var, x2f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.E = imageView;
                imageView.setImageResource(2131232769);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(vxb.Df), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(fi6.M0(2131745129, null));
                h9f.a(imageView);
                frameLayout3.addView(imageView, x2f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final m54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        a54 a54Var;
                        byte b = r2;
                        m54 m54Var = this.b;
                        switch (b) {
                            case 0:
                                m44 m44Var = m54Var.T;
                                h44 h44Var = m44Var.c;
                                int childCount = h44Var.getChildCount();
                                for (int i62 = 0; i62 < childCount; i62++) {
                                    ((vs4) h44Var.getChildAt(i62)).a(false, true);
                                }
                                m44Var.d = 0L;
                                m44Var.G.b.a(false, true);
                                m44Var.f();
                                return;
                            case 1:
                                h54 h54Var = m54Var.A0;
                                h44 h44Var2 = h54Var.c;
                                int childCount2 = h44Var2.getChildCount();
                                for (int i7 = 0; i7 < childCount2; i7++) {
                                    ((vs4) h44Var2.getChildAt(i7)).a(false, true);
                                }
                                h54Var.d = 0L;
                                h54Var.R.a.a(false, true);
                                h54Var.f();
                                return;
                            case 2:
                                n44 n44Var = m54Var.u1;
                                if (n44Var != null) {
                                    n44Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = m54Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    a54Var = m54Var.W;
                                } else if (currentItem == 1) {
                                    a54Var = m54Var.p0;
                                } else {
                                    a54Var = m54Var.H0;
                                }
                                if (a54Var != null) {
                                    y44 y44Var = a54Var.d;
                                    y44Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    y44Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    y44Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            g38 g38Var = new g38(context2, rxbVar2);
            this.x = g38Var;
            g38Var.setViewPager(b34Var);
            g38Var.setShouldExpand(false);
            g38Var.setIndicatorHeight(bm.M(3.0f));
            g38Var.setIndicatorColor(hp2.o(y(vxb.Af), 20));
            g38Var.setUnderlineHeight(0);
            g38Var.setTabPaddingLeftRight(bm.M(11.0f));
            g38Var.setPadding(bm.M(4.0f), bm.M(11.0f), bm.M(4.0f), bm.M(11.0f));
            frameLayout3.addView(g38Var, x2f.e(-2, 48, 81));
            g38Var.setOnPageChangeListener(new e34(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.F = imageView2;
            imageView2.setImageResource(2131232768);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(vxb.Df), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(fi6.M0(2131745476, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, x2f.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final m54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    a54 a54Var;
                    byte b = r2;
                    m54 m54Var = this.b;
                    switch (b) {
                        case 0:
                            m44 m44Var = m54Var.T;
                            h44 h44Var = m44Var.c;
                            int childCount = h44Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((vs4) h44Var.getChildAt(i62)).a(false, true);
                            }
                            m44Var.d = 0L;
                            m44Var.G.b.a(false, true);
                            m44Var.f();
                            return;
                        case 1:
                            h54 h54Var = m54Var.A0;
                            h44 h44Var2 = h54Var.c;
                            int childCount2 = h44Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((vs4) h44Var2.getChildAt(i7)).a(false, true);
                            }
                            h54Var.d = 0L;
                            h54Var.R.a.a(false, true);
                            h54Var.f();
                            return;
                        case 2:
                            n44 n44Var = m54Var.u1;
                            if (n44Var != null) {
                                n44Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = m54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                a54Var = m54Var.W;
                            } else if (currentItem == 1) {
                                a54Var = m54Var.p0;
                            } else {
                                a54Var = m54Var.H0;
                            }
                            if (a54Var != null) {
                                y44 y44Var = a54Var.d;
                                y44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                y44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                y44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, x2f.d(56, 48.0f, (fi6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            tv9 f0 = vxb.f0(bm.M(56.0f), y(i5), y(i5));
            h9f.a(c34Var);
            c34Var.setPadding(0, 0, bm.M(2.0f), 0);
            c34Var.setBackground(f0);
            c34Var.setContentDescription(fi6.M0(2131754916, null));
            c34Var.setFocusable(true);
            frameLayout3.addView(c34Var, x2f.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(b34Var, 0, x2f.e(-1, -1, 51));
        ac acVar = new ac(context2, (byte) 18);
        this.O0 = acVar;
        int M2 = bm.M(6.0f);
        int i7 = vxb.bg;
        ShapeDrawable Y = vxb.Y(M2, y(i7));
        tyb M3 = xyb.M(i7);
        acVar.setBackground(Y);
        xyb.j(acVar, Y, M3, null, rxbVar2);
        xyb.X(acVar, vxb.ag, rxbVar2);
        acVar.setPadding(bm.M(12.0f), bm.M(7.0f), bm.M(12.0f), bm.M(7.0f));
        acVar.setGravity(16);
        acVar.setTextSize(1, 14.0f);
        acVar.setVisibility(4);
        addView(acVar, x2f.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = bm.M(bm.R1() ? 40.0f : 32.0f);
        Field field = a04.f;
        a04 a04Var = new a04(new zz3(context2, rxbVar2));
        Field field2 = a04.f;
        if (field2 == null) {
            try {
                field2 = PopupWindow.class.getDeclaredField("mOnScrollChangedListener");
                try {
                    field2.setAccessible(true);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                field2 = null;
            }
            a04.f = field2;
        }
        if (field2 != null) {
            try {
                a04Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(a04Var);
                a04.f.set(a04Var, a04.g);
            } catch (Exception unused3) {
                a04Var.a = null;
            }
        }
        this.C1 = a04Var;
        a04Var.c.setOnSelectionUpdateListener(new la2(this, (byte) 24));
        this.B1 = ij7.d1().getInt("selected_page", 0);
        HashMap hashMap = oy3.h;
        if (!oy3.k) {
            oy3.k = true;
            SharedPreferences d1 = ij7.d1();
            try {
                hashMap.clear();
                if (d1.contains("emojis")) {
                    String string = d1.getString("emojis", "");
                    if (string != null && string.length() > 0) {
                        String[] split = string.split(",");
                        int length = split.length;
                        int i8 = 0;
                        while (i8 < length) {
                            String[] split2 = split[i8].split("=");
                            long longValue = Utilities.A(split2[0]).longValue();
                            StringBuilder sb = new StringBuilder();
                            String[] strArr = split;
                            int i9 = length;
                            int i10 = 0;
                            while (i10 < 4) {
                                int i11 = i10;
                                sb.insert(0, (char) longValue);
                                longValue >>= 16;
                                if (longValue == 0) {
                                    break;
                                }
                                i10 = i11 + 1;
                            }
                            if (sb.length() > 0) {
                                hashMap.put(sb.toString(), Utilities.z(split2[1]));
                            }
                            i8++;
                            split = strArr;
                            length = i9;
                        }
                    }
                    d1.edit().remove("emojis").commit();
                    oy3.s();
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
                    int i12 = 0;
                    while (true) {
                        String[] strArr2 = oy3.o;
                        if (i12 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i12], Integer.valueOf(strArr2.length - i12));
                        i12++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    oy3.s();
                }
                oy3.t();
            } catch (Exception e) {
                zf4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        oy3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z12 = true;
                zf4.g(e2, true);
                w34Var2 = w34Var4;
                z11 = false;
            }
        }
        w34Var2 = w34Var4;
        z11 = false;
        z12 = true;
        w34Var2.F(z11);
        I(z12, z2, z3, z11);
        if (Build.VERSION.SDK_INT >= 31) {
            qt3 qt3Var = new qt3(z11);
            this.k2 = qt3Var;
            j45Var.a(qt3Var);
            k55 k55Var = new k55(null);
            k55Var.f = g55Var;
            k55Var.d = qt3Var;
            k55Var.e = -2;
            tm0Var = new tm0(k55Var, k55Var, k55Var);
            tm0Var.k = true;
            int M4 = bm.M(we6.e(262144) ? 8.0f : 48.0f);
            tm0Var.d = M4;
            tm0Var.e = M4;
            tm0Var.j = j45Var;
        } else {
            g55 g55Var3 = g55Var;
            tm0Var = new tm0(g55Var3, g55Var3, g55Var3);
            tm0Var.j = j45Var;
            this.k2 = null;
        }
        this.l2 = new jc0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(tm0Var);
        j45Var.i(this);
        j45Var.a = new f24(this, (byte) 0);
    }

    public static String c(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (zt2.c(str) != null) {
            if (zt2.c(str) == null) {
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
        if (oy3.b(str)) {
            str = zu2.l(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = zu2.l(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = zu2.l(3, 0, str);
        } else {
            str3 = null;
        }
        String j = o40.j(str, str2);
        if (str3 != null) {
            j = j.concat(str3);
        }
        if (z) {
            return j.concat("\u200d➡");
        }
        return j;
    }

    public static void f(int i, View view) {
        if (view == null) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    public final void A() {
        f9d f9dVar = this.M2;
        if (f9dVar != null) {
            f9dVar.a();
            this.M2 = null;
        }
        f9d f9dVar2 = this.N2;
        if (f9dVar2 != null) {
            f9dVar2.a();
            this.N2 = null;
            this.O2 = false;
        }
    }

    public final void B(boolean z, boolean z2) {
        z44 z44Var;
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
        b34 b34Var = this.h;
        if (i != 0 && !z && this.e.size() != 1) {
            int i2 = this.B1;
            if (i2 == 1) {
                L(false, false);
                if (!this.v0 && !this.w0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                Q(z3, false);
                if (b34Var.getCurrentItem() != 2) {
                    b34Var.x(2, false);
                }
                z24 z24Var = this.C0;
                if (z24Var != null) {
                    this.T0 = true;
                    int i3 = this.H1;
                    if (i3 >= 0) {
                        z24Var.m(i3);
                    } else {
                        int i4 = this.G1;
                        if (i4 >= 0) {
                            z24Var.m(i4);
                        } else {
                            z24Var.m(this.F1);
                        }
                    }
                    this.T0 = false;
                    this.F0.g1(0, 0);
                }
            } else if (i2 == 2) {
                L(false, false);
                Q(false, false);
                if (b34Var.getCurrentItem() != 1) {
                    b34Var.x(1, false);
                }
                u34 u34Var = this.q0;
                if (u34Var != null) {
                    u34Var.m(0);
                }
                r24 r24Var = this.p0;
                if (r24Var != null && (z44Var = r24Var.r) != null) {
                    z44Var.P1(null);
                }
            }
        } else {
            L(true, false);
            Q(false, false);
            if (b34Var.getCurrentItem() != 0) {
                b34Var.x(0, !z);
            }
            if (z2) {
                bm.g3(new e24(this, (byte) 3), 350L);
            }
        }
        M(true);
    }

    public final void C() {
        e54 e54Var = this.z0;
        if (e54Var != null) {
            e54Var.f();
        }
        h54 h54Var = this.A0;
        if (h54Var != null) {
            h54Var.f();
        }
        if (iz2.e().E) {
            iz2.e().b();
        }
        iz2.e().k();
    }

    public final void D(int i) {
        n44 n44Var = this.u1;
        if ((n44Var != null && n44Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView x = x(i);
        this.R0[i] = 0;
        x.setTranslationY(0.0f);
    }

    public final void E(int i, int i2) {
        n34 n34Var = this.R;
        View m = n34Var.m(i);
        int K0 = n34Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > n34Var.J * 9.0f) || !doa.c()) {
            if (n34Var.K0() < i) {
                i3 = 0;
            }
            h27 h27Var = this.c0;
            h27Var.b = i3;
            h27Var.d(i, i2, false, false);
            return;
        }
        this.K0 = true;
        az3 az3Var = new az3((byte) 1, this.Q.getContext(), this);
        az3Var.a = i;
        az3Var.p = i2;
        n34Var.v0(az3Var);
    }

    public final void G(int i, int i2) {
        v24 v24Var = this.F0;
        View m = v24Var.m(i);
        int K0 = v24Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (v24Var.K0() < i) {
                i3 = 0;
            }
            h27 h27Var = this.b0;
            h27Var.b = i3;
            h27Var.d(i, i2, false, false);
            return;
        }
        this.K0 = true;
        this.E0.D0(i);
    }

    public final void H(v44 v44Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        n44 n44Var;
        m41 m41Var;
        if (v44Var != null) {
            if (v44Var.getSpan() != null) {
                if (this.u1 != null) {
                    long j = v44Var.getSpan().documentId;
                    TLRPC.Document document = v44Var.getSpan().document;
                    a44 a44Var = v44Var.e;
                    if (a44Var != null && a44Var.i) {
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
                            a44 a44Var2 = (a44) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = a44Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) a44Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) a44Var2.c.get(i2);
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
                        document = qm.e(i3, j);
                    }
                    if (document != null) {
                        str4 = xa7.U(document);
                    } else {
                        str4 = null;
                    }
                    if (!xa7.o3(document) && !wkc.h(i3).p() && (((n44Var = this.u1) == null || !n44Var.h()) && !this.V0 && !z)) {
                        M(false);
                        e eVar = this.Z1;
                        if (eVar != null) {
                            m41Var = m41.b0(eVar);
                        } else {
                            m41Var = new m41(this.r, this.a2);
                        }
                        if (!this.i2 && eVar != null) {
                            m41Var.K(2131624188, bm.V2(fi6.M0(2131743421, null)), fi6.M0(2131747459, null), new e24(this, (byte) 5)).j();
                        } else {
                            m41Var.r(document, bm.V2(fi6.M0(2131743422, null)), fi6.M0(2131746677, null), new e24(this, (byte) 4)).j();
                        }
                        this.i2 = !this.i2;
                        return;
                    }
                    this.D2 = SystemClock.elapsedRealtime();
                    M(true);
                    d("animated_" + j);
                    this.u1.w(j, document, str4, v44Var.c);
                    return;
                }
                return;
            }
            this.D2 = SystemClock.elapsedRealtime();
            M(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) v44Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!v44Var.c && (str3 = (String) oy3.j.get(str2)) != null) {
                    str2 = c(str2, str3);
                }
                d(str2);
                n44 n44Var2 = this.u1;
                if (n44Var2 != null) {
                    n44Var2.m(oy3.c(str2));
                    return;
                }
                return;
            }
            n44 n44Var3 = this.u1;
            if (n44Var3 != null) {
                n44Var3.m(oy3.c(str));
            }
        }
    }

    public final void I(boolean z, boolean z2, boolean z3, boolean z4) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        boolean z5 = false;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.d;
            if (i >= arrayList2.size()) {
                break;
            }
            if (((i54) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((i54) arrayList2.get(i));
            }
            if (((i54) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((i54) arrayList2.get(i));
            }
            if (((i54) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((i54) arrayList2.get(i));
            }
            i++;
        }
        g38 g38Var = this.x;
        if (g38Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            bm.W3(g38Var, z5, 1.0f, true, z4);
        }
        b34 b34Var = this.h;
        if (b34Var != null) {
            b34Var.setAdapter(null);
            b34Var.setAdapter(this.M0);
            if (g38Var != null) {
                g38Var.setViewPager(b34Var);
            }
        }
    }

    public final void J(final us4 us4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        h54 h54Var;
        m44 m44Var;
        if (stickerSet != null) {
            if (!z || (m44Var = this.T) == null || m44Var.d == stickerSet.id) {
                if (!z && (h54Var = this.A0) != null && h54Var.d != stickerSet.id) {
                    return;
                }
                final boolean D0 = my6.d0(this.d1).D0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (D0) {
                    if (z3) {
                        G = fi6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = fi6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = fi6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = fi6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = fi6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = fi6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                us4Var.i(G, z2, true);
                us4Var.m0.a(!D0, z2);
                us4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        m54 m54Var = m54.this;
                        my6 d0 = my6.d0(m54Var.d1);
                        Context context = m54Var.getContext();
                        if (D0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = m54Var.Z1;
                        FrameLayout frameLayout = m54Var.s;
                        us4 us4Var2 = us4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        d0.j2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new ufa(m54Var, us4Var2, tLObject2, stickerSet2, document2, z6), false);
                        m54Var.J(us4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void K(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        g38 g38Var = this.x;
        if (g38Var != null) {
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
            LinearLayout linearLayout = g38Var.d;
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
                b34 b34Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && b34Var.getCurrentItem() != 0) {
                        L(true, true);
                        Q(false, true);
                        b34Var.x(0, false);
                    }
                } else if (i2 != 0 && b34Var.getCurrentItem() != 1) {
                    L(false, true);
                    Q(false, true);
                    b34Var.x(1, false);
                }
            }
        }
    }

    public final void L(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        c34 c34Var = this.y;
        Object tag = c34Var.getTag();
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
            c34Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    c34Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.G = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c34Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(c34Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(c34Var, View.SCALE_Y, f5));
                this.G.setDuration(200L);
                this.G.setInterpolator(f73.g);
                this.G.addListener(new j34(this, z, (byte) 0));
                this.G.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            c34Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            c34Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            c34Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            c34Var.setVisibility(i);
        }
    }

    public final void M(boolean z) {
        Integer num;
        this.I = 0.0f;
        n44 n44Var = this.u1;
        if (n44Var != null && n44Var.z()) {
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

    public final void N(boolean z, boolean z2) {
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
            this.a0.setInterpolator(f73.g);
            this.a0.addListener(new zi2(this, (byte) 19));
            this.a0.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        view.setAlpha(f);
    }

    public final void O(boolean z) {
        for (int i = 0; i < 3; i++) {
            yb5 u = u(i);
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

    public final void P(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Chat M0 = ij7.s1(this.d1).M0(Long.valueOf(this.v1));
        if (M0 != null) {
            ac acVar = this.O0;
            if (z) {
                if (!bf2.N(M0) && (tL_chatBannedRights = M0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.Z1;
                    if (!(eVar instanceof gw1) || !((gw1) eVar).U4()) {
                        if (z2) {
                            acVar.setText(fi6.M0(2131749284, null));
                        } else if (z3) {
                            acVar.setText(fi6.M0(2131749283, null));
                        } else {
                            acVar.setText(fi6.M0(2131749277, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = M0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (bm.E1(tL_chatBannedRights2)) {
                        if (z2) {
                            acVar.setText(fi6.M0(2131753928, null));
                        } else if (z3) {
                            acVar.setText(fi6.M0(2131753954, null));
                        } else {
                            acVar.setText(fi6.M0(2131753919, null));
                        }
                    } else {
                        if (z2) {
                            acVar.setText(fi6.a0("AttachPlainRestricted", null, 2131753929, fi6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            acVar.setText(fi6.a0("AttachGifRestricted", null, 2131753955, fi6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            acVar.setText(fi6.a0("AttachStickersRestricted", null, 2131753920, fi6.v(tL_chatBannedRights3.until_date)));
                        }
                    }
                }
                acVar.setVisibility(0);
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
                f = acVar.getAlpha();
            } else {
                f = 1.0f;
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(acVar, View.ALPHA, f, f3);
            if (z) {
                translationY = bm.M(12.0f);
            } else {
                translationY = acVar.getTranslationY();
                f2 = bm.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(acVar, View.TRANSLATION_Y, translationY, f2));
            k24 k24Var = this.Q2;
            if (k24Var != null) {
                bm.r(k24Var);
            }
            if (z) {
                k24 k24Var2 = new k24(this, z2, z3, (byte) 0);
                this.Q2 = k24Var2;
                bm.g3(k24Var2, 3500L);
            }
            this.P2.setDuration(320L);
            this.P2.setInterpolator(f73.h);
            this.P2.start();
        }
    }

    public final void Q(boolean z, boolean z2) {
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
                this.H.setInterpolator(f73.g);
                this.H.addListener(new j34(this, z, (byte) 1));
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

    public final void R(boolean z) {
        p24 p24Var = this.i0;
        if (p24Var != null) {
            int childCount = p24Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = p24Var.getChildAt(i);
                if (childAt instanceof mz2) {
                    ImageReceiver photoImage = ((mz2) childAt).getPhotoImage();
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

    public final void S() {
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
            if ((!bm.E && ((eVar = this.Z1) == null || !eVar.isInBubbleMode())) || this.W0) {
                M = view.getHeight();
            } else {
                M = bm.M(1.0f);
            }
            float f2 = f - M;
            int i = (this.r2 > 0.0f ? 1 : (this.r2 == 0.0f ? 0 : -1));
            FrameLayout frameLayout = this.n;
            if (i >= 0) {
                f2 += getMeasuredHeight() - this.r2;
            } else if (frameLayout.getTop() - f2 < 0.0f || !this.x2) {
                f2 = 0.0f;
            }
            float X1 = (-f2) + bm.X1(this.E2.e, bm.M(50.0f), -this.q2);
            frameLayout.setTranslationY(X1);
            if (this.e0) {
                this.r.setTranslationY(X1);
            }
        }
    }

    public final void T() {
        a54 a54Var;
        boolean z;
        int y;
        boolean z2;
        int y2;
        int y3;
        int y4;
        int y5;
        int y6;
        int y7;
        int y8;
        int y9;
        s14 s14Var;
        int y10;
        int y11;
        int y12;
        int y13;
        int y14;
        int y15;
        boolean z3 = this.v0;
        View view = this.w;
        if (!z3) {
            setBackground(null);
            view.setBackground(null);
        } else if (!bm.E && !this.O1) {
            int i = vxb.tf;
            setBackgroundColor(y(i));
            if (this.e0) {
                view.setBackgroundColor(y(i));
            }
        } else {
            Drawable background = getBackground();
            int y16 = y(vxb.tf);
            if (background != null && (background != this.G2 || y16 != this.H2)) {
                this.G2 = background;
                this.H2 = y16;
                background.setColorFilter(new PorterDuffColorFilter(y16, PorterDuff.Mode.MULTIPLY));
            }
        }
        r34 r34Var = this.J;
        if (r34Var != null) {
            if (this.v0) {
                r34Var.setBackgroundColor(y(vxb.tf));
                this.P.setBackgroundColor(y(vxb.wf));
            } else {
                r34Var.setBackground(null);
            }
        }
        a04 a04Var = this.C1;
        if (a04Var != null) {
            a04Var.c.a();
        }
        int i2 = 0;
        while (true) {
            a54Var = this.W;
            z = this.j2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                a54Var = this.H0;
            } else if (i2 != 1) {
                a54Var = this.p0;
            }
            if (a54Var != null) {
                y44 y44Var = a54Var.d;
                FrameLayout frameLayout = a54Var.n;
                boolean z4 = this.v0;
                View view2 = a54Var.f;
                if (z4) {
                    view2.setBackgroundColor(y(vxb.tf));
                } else {
                    view2.setBackground(null);
                }
                a54Var.e.setBackgroundColor(y(vxb.wf));
                x4a x4aVar = a54Var.c;
                if (z) {
                    y12 = t(0.4f);
                } else {
                    y12 = y(vxb.vf);
                }
                x4aVar.a(y12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    y13 = t(0.06f);
                } else {
                    y13 = y(vxb.uf);
                }
                vxb.A1(y13, background2);
                frameLayout.invalidate();
                if (z) {
                    y14 = t(0.45f);
                } else {
                    y14 = y(vxb.vf);
                }
                y44Var.setHintTextColor(y14);
                if (z) {
                    y15 = t(0.8f);
                } else {
                    y15 = y(vxb.A6);
                }
                y44Var.setTextColor(y15);
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(y(vxb.Mf));
        }
        z34 z34Var = this.Q;
        if (z34Var != null) {
            z34Var.setGlowColor(y(vxb.tf));
        }
        u24 u24Var = this.E0;
        if (u24Var != null) {
            u24Var.setGlowColor(y(vxb.tf));
        }
        z24 z24Var = this.C0;
        if (z24Var != null) {
            z24Var.setIndicatorColor(y(vxb.Cf));
            z24Var.setUnderlineColor(y(vxb.wf));
            if (this.v0) {
                z24Var.setBackgroundColor(y(vxb.tf));
            } else {
                z24Var.setBackground(null);
            }
        }
        u34 u34Var = this.q0;
        if (u34Var != null) {
            u34Var.setIndicatorColor(y(vxb.Cf));
            u34Var.setUnderlineColor(y(vxb.wf));
            if (this.v0) {
                u34Var.setBackgroundColor(y(vxb.tf));
            } else {
                u34Var.setBackground(null);
            }
        }
        if (z) {
            y = t(0.6f);
        } else {
            y = y(vxb.Df);
        }
        if (y != this.I2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.I2 = y;
        c34 c34Var = this.y;
        if (c34Var != null) {
            if (z2) {
                c34Var.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
            }
            if (a54Var == null) {
                Drawable background3 = c34Var.getBackground();
                int i3 = vxb.tf;
                vxb.F1(background3, y(i3), false);
                vxb.F1(c34Var.getBackground(), y(i3), true);
            }
        }
        ImageView imageView = this.E;
        if (imageView != null && z2) {
            imageView.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
        }
        ImageView imageView2 = this.F;
        if (imageView2 != null && z2) {
            imageView2.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
        }
        ac acVar = this.O0;
        if (acVar != null) {
            if (acVar.getBackground() instanceof ShapeDrawable) {
                ((ShapeDrawable) acVar.getBackground()).getPaint().setColor(y(vxb.bg));
                acVar.invalidate();
            }
            acVar.setTextColor(y(vxb.ag));
        }
        r44 r44Var = this.k0;
        if (r44Var != null) {
            t44 t44Var = r44Var.e;
            int i4 = vxb.xf;
            int y17 = y(i4);
            if (y17 != this.J2) {
                this.J2 = y17;
                t44Var.a.setColorFilter(new PorterDuffColorFilter(y17, PorterDuff.Mode.MULTIPLY));
            }
            t44Var.b.setTextColor(y(i4));
            t44Var.c.setProgressColor(y(vxb.b6));
        }
        int y18 = y(vxb.xi);
        if (this.f2 == null || y18 != this.K2) {
            this.K2 = y18;
            this.f2 = new PorterDuffColorFilter(y18, PorterDuff.Mode.SRC_IN);
        }
        int i5 = 0;
        while (true) {
            Drawable[] drawableArr = this.Y0;
            if (i5 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i5];
            if (z) {
                y10 = t(0.4f);
            } else {
                y10 = y(vxb.zf);
            }
            vxb.C1(drawable, y10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                y11 = t(0.8f);
            } else {
                y11 = y(vxb.Af);
            }
            vxb.C1(drawable2, y11, true);
            i5++;
        }
        if (r34Var != null && (s14Var = r34Var.y) != null) {
            s14Var.d();
        }
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr2 = this.Z0;
            if (i6 >= drawableArr2.length) {
                break;
            }
            Drawable drawable3 = drawableArr2[i6];
            if (z) {
                y8 = t(0.4f);
            } else {
                y8 = y(vxb.yf);
            }
            vxb.C1(drawable3, y8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                y9 = t(0.8f);
            } else {
                y9 = y(vxb.Af);
            }
            vxb.C1(drawable4, y9, true);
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
                y6 = t(0.4f);
            } else {
                y6 = y(vxb.yf);
            }
            vxb.C1(drawable5, y6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                y7 = t(0.8f);
            } else {
                y7 = y(vxb.Af);
            }
            vxb.C1(drawable6, y7, true);
            i7++;
        }
        kxb kxbVar = this.b2;
        if (kxbVar != null) {
            if (z) {
                y4 = t(0.4f);
            } else {
                y4 = y(vxb.zf);
            }
            vxb.C1(kxbVar, y4, false);
            if (z) {
                y5 = t(0.8f);
            } else {
                y5 = y(vxb.Af);
            }
            vxb.C1(kxbVar, y5, true);
        }
        kxb kxbVar2 = this.c2;
        if (kxbVar2 != null) {
            if (z) {
                y2 = t(0.4f);
            } else {
                y2 = y(vxb.Cf);
            }
            vxb.C1(kxbVar2, y2, false);
            if (z) {
                y3 = t(0.8f);
            } else {
                y3 = y(vxb.Cf);
            }
            vxb.C1(kxbVar2, y3, true);
        }
    }

    public final void U() {
        z34 z34Var = this.Q;
        if (z34Var != null) {
            for (int i = 0; i < z34Var.getChildCount(); i++) {
                View childAt = z34Var.getChildAt(i);
                if (childAt instanceof e44) {
                    ((e44) childAt).a(true);
                }
            }
        }
    }

    public final void V(int i) {
        int i2;
        if (!this.g0) {
            int i3 = -1;
            if (i != -1) {
                int size = getRecentEmoji().size() + (this.e0 ? 1 : 0);
                w34 w34Var = this.S;
                int i4 = w34Var.c;
                ArrayList arrayList = w34Var.y;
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
                        String[][] strArr = i04.e;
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
                        ArrayList<a44> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                a44 a44Var = (a44) this.r1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = a44Var.b.id;
                                    if (j == j2 && (!a44Var.g || (!a44Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = i04.a;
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

    public final void W() {
        boolean z;
        boolean z2;
        int i;
        z44 z44Var;
        int i2;
        boolean z3;
        boolean z4;
        u34 u34Var = this.q0;
        int currentPosition = u34Var.getCurrentPosition();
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
        u34Var.d(false);
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        Drawable[] drawableArr = this.a1;
        if (!isEmpty) {
            this.s0 = 0;
            u34Var.b(0, drawableArr[0]).setContentDescription(fi6.M0(2131746006, null));
            i = 1;
        } else {
            i = 0;
        }
        this.t0 = i;
        u34Var.b(1, drawableArr[1]).setContentDescription(fi6.M0(2131750793, null));
        this.u0 = i + 1;
        Typeface typeface = bm.a;
        int i4 = this.d1;
        ArrayList arrayList = ij7.s1(i4).A3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            ky3 g = oy3.g(str);
            if (g != null) {
                TLRPC.Document V = my6.d0(i4).V(str);
                String j = ms9.j(i5 + 3, "tab");
                int i6 = u34Var.y;
                u34Var.y = i6 + 1;
                pdb pdbVar = (pdb) u34Var.n.get(j);
                if (pdbVar != null) {
                    u34Var.g(j, pdbVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    pdbVar = new pdb(u34Var.getContext(), 2);
                    pdbVar.setFocusable(true);
                    pdbVar.setOnClickListener(new mu8(u34Var, (byte) 16));
                    pdbVar.setExpanded(u34Var.g0);
                    pdbVar.a(u34Var.j0);
                    u34Var.e.addView(pdbVar, i6);
                }
                pdbVar.d = false;
                pdbVar.setTag(2131296463, Integer.valueOf(i6));
                pdbVar.setTag(2131296593, g);
                pdbVar.setTag(2131296587, V);
                if (i6 == u34Var.E) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                pdbVar.setSelected(z4);
                u34Var.h.put(j, pdbVar);
                pdbVar.setContentDescription(str);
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
        u34Var.h();
        u34Var.q();
        if (z && isEmpty) {
            u34Var.m(this.t0);
            r24 r24Var = this.p0;
            if (r24Var != null && (z44Var = r24Var.r) != null) {
                z44Var.P1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = jrc.a;
        if (u34Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    u34Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                u34Var.k(i7 - 1, 0);
            }
        }
    }

    public final void X() {
        r44 r44Var;
        int size = this.j1.size();
        long p = my6.p(Integer.MAX_VALUE, this.j1);
        ArrayList arrayList = new ArrayList(my6.d0(this.d1).j0);
        this.j1 = arrayList;
        long p2 = my6.p(Integer.MAX_VALUE, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            W();
        }
        if ((size != this.j1.size() || p != p2) && (r44Var = this.o0) != null) {
            r44Var.f();
        }
    }

    public final void Y(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        rxb rxbVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final z24 z24Var = this.C0;
        if (z24Var != null) {
            jyb jybVar = z24Var.e;
            if (z24Var.s != null) {
                return;
            }
            this.G1 = -2;
            this.H1 = -2;
            this.I1 = -2;
            this.J1 = -2;
            final byte b2 = 0;
            this.f0 = false;
            this.F1 = 0;
            int currentPosition = z24Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.z1.size() != 0 || this.A1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            z24Var.d(z2);
            int i2 = this.d1;
            my6 d0 = my6.d0(i2);
            SharedPreferences sharedPreferences = ij7.s1(i2).b4;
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
            k54 k54Var = this.G0;
            if (k54Var != null) {
                k54Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            rxb rxbVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (d0.v0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                pdb c = z24Var.c(i, drawableArr[i]);
                c.h.setText(fi6.M0(2131750790, null));
                c.setContentDescription(fi6.M0(2131750792, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                pdb c2 = z24Var.c(1, drawableArr[1]);
                c2.h.setText(fi6.M0(2131750797, null));
                c2.setContentDescription(fi6.M0(2131750800, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                pdb c3 = z24Var.c(0, drawableArr[0]);
                c3.h.setText(fi6.M0(2131746005, null));
                c3.setContentDescription(fi6.M0(2131746006, null));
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
            ArrayList w0 = ij7.s1(i2).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = ij7.s1(i2).b4.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(this.K1.id));
                if (M0 != null && this.K1.stickerset != null && bf2.N(M0)) {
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
                    TLRPC.Chat M02 = ij7.s1(i2).M0(Long.valueOf(this.K1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + M02.id;
                        int i10 = z24Var.y;
                        z24Var.y = i10 + 1;
                        pdb pdbVar = (pdb) z24Var.n.get(str);
                        if (pdbVar != null) {
                            z24Var.g(str, pdbVar, i10);
                        } else {
                            pdbVar = new pdb(z24Var.getContext(), b2);
                            pdbVar.setFocusable(true);
                            pdbVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    z24 z24Var2 = z24Var;
                                    switch (b3) {
                                        case 0:
                                            z24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            z24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            jybVar.addView(pdbVar, i10);
                            pdbVar.x = true;
                            ad0 ad0Var = new ad0(rxbVar2);
                            ad0Var.s(bm.M(14.0f));
                            ad0Var.p(M02);
                            int i11 = z24Var.a;
                            mf0 mf0Var = pdbVar.e;
                            mf0Var.setLayerNum(i11);
                            mf0Var.g(M02, ad0Var);
                            mf0Var.setAspectFit(true);
                            pdbVar.setExpanded(z24Var.g0);
                            pdbVar.a(z24Var.j0);
                            pdbVar.h.setText(M02.title);
                        }
                        pdbVar.d = true;
                        pdbVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == z24Var.E) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        pdbVar.setSelected(z5);
                        z24Var.h.put(str, pdbVar);
                    }
                    b = 0;
                    rxbVar = null;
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
                    Object x = uf4.x(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (x == null || tL_messages_stickerSet5.set.gifs) {
                        x = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = z24Var.y;
                    z24Var.y = i13 + 1;
                    pdb pdbVar2 = (pdb) z24Var.n.get(str2);
                    if (pdbVar2 != null) {
                        z24Var.g(str2, pdbVar2, i13);
                    } else {
                        pdbVar2 = new pdb(z24Var.getContext(), 0);
                        pdbVar2.setFocusable(true);
                        pdbVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                z24 z24Var2 = z24Var;
                                switch (b3) {
                                    case 0:
                                        z24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        z24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        pdbVar2.setExpanded(z24Var.g0);
                        pdbVar2.a(z24Var.j0);
                        jybVar.addView(pdbVar2, i13);
                    }
                    pdbVar2.e.setLayerNum(z24Var.a);
                    b = 0;
                    pdbVar2.d = false;
                    pdbVar2.setTag(x);
                    pdbVar2.setTag(2131296463, Integer.valueOf(i13));
                    pdbVar2.setTag(2131296593, tL_messages_stickerSet5);
                    pdbVar2.setTag(2131296587, document);
                    if (i13 == z24Var.E) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    pdbVar2.setSelected(z4);
                    z24Var.h.put(str2, pdbVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    rxbVar = null;
                    sb.append(fi6.M0(2131754752, null));
                    pdbVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                rxbVar2 = rxbVar;
            }
            z24Var.h();
            z24Var.q();
            if (currentPosition != 0) {
                z24Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Z() {
        boolean z;
        int i;
        a34 a34Var = this.D0;
        z24 z24Var = this.C0;
        if (z24Var != null && a34Var == null && this.u1 != null) {
            z24Var.setTranslationY(this.u1.o() * (-bm.M(50.0f)));
        }
        if (a34Var == null) {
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
        a34Var.setVisibility(i);
        if (z) {
            Rect rect = this.y2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.y0, rect, null);
            float o = this.u1.o() * bm.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.Y1 = false;
            }
            a34Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - a34Var.getTop()) - z24Var.getExpandedOffset()) - o;
            if (a34Var.getTranslationY() != translationY) {
                a34Var.setTranslationY(translationY);
                a34Var.invalidate();
            }
        }
        if (this.Y1 && z && this.Q0) {
            z24Var.i(true, this.X1);
            return;
        }
        this.Y1 = false;
        z24Var.i(false, this.X1);
    }

    @Override
    public final void a(int i) {
        setBottomInset(i);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m54.a0():void");
    }

    @Override
    public final void b(float f) {
        this.r2 = f;
        S();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || oy3.h(str)) {
                oy3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    oy3.t();
                    this.S.F(false);
                }
                oy3.s();
                if (!this.d2) {
                    ArrayList arrayList = this.B2;
                    if (arrayList == null) {
                        this.B2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = oy3.i;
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
        qmc qmcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = ov7.z0;
        w34 w34Var = this.S;
        e24 e24Var = this.R2;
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
                    bm.r(e24Var);
                    bm.g3(e24Var, 100L);
                    return;
                }
                w34Var.F(false);
            }
        } else if (i == ov7.t3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                w34Var.F(true);
            }
        } else if (i == ov7.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == ov7.B0) {
            a0();
            g38 g38Var = this.x;
            if (g38Var != null) {
                int childCount = g38Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    g38Var.getChildAt(i4).invalidate();
                }
            }
            Y(false);
        } else if (i == ov7.C0) {
            if (w34Var != null) {
                w34Var.F(false);
            }
        } else {
            int i5 = ov7.D0;
            m44 m44Var = this.T;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    h54 h54Var = this.A0;
                    if (h54Var != null && h54Var.d == longValue2 && h54Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        h54Var.f = tL_messages_stickerSet.documents;
                        h54Var.f();
                    }
                    if (m44Var != null && m44Var.d == longValue2 && m44Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        m44Var.f = tL_messages_stickerSet.documents;
                        m44Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.K1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    Y(false);
                }
                HashMap hashMap = this.s1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((qmc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (qmcVar = (qmc) hashMap.remove(l)) != null) {
                    qmcVar.a(tL_messages_stickerSet);
                }
                bm.r(e24Var);
                bm.g3(e24Var, 100L);
                return;
            }
            int i6 = ov7.n4;
            z34 z34Var = this.Q;
            if (i == i6) {
                u24 u24Var = this.E0;
                if (u24Var != null) {
                    int childCount2 = u24Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = u24Var.getChildAt(i7);
                        if ((childAt instanceof odb) || (childAt instanceof rcb)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (z34Var != null) {
                    z34Var.invalidate();
                    int childCount3 = z34Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = z34Var.getChildAt(i8);
                        if (childAt2 instanceof v44) {
                            childAt2.invalidate();
                        }
                    }
                }
                a04 a04Var = this.C1;
                if (a04Var != null) {
                    a04Var.c.invalidate();
                }
                u34 u34Var = this.q0;
                if (u34Var != null) {
                    jyb jybVar = u34Var.e;
                    int childCount4 = jybVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        jybVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == ov7.M2) {
                if (z34Var != null && this.e0) {
                    if ((this.W.c.k == 2 || z34Var.getAdapter() == m44Var) && !TextUtils.isEmpty(m44Var.w)) {
                        m44Var.E(m44Var.w, true);
                    }
                }
            } else if (i == ov7.k5) {
                if (w34Var != null) {
                    w34Var.F(false);
                }
                U();
                Y(false);
            }
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        S();
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.h) {
            canvas.save();
            if (this.n.getVisibility() != 8 && !this.v0 && this.x0) {
                canvas.drawColor(hp2.o(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float S0 = bm.S0(this.q2);
            if (S0 > 0.0f) {
                int p1 = vxb.p1(S0, y(vxb.tf));
                int i = this.A2;
                GradientDrawable gradientDrawable = this.z2;
                if (i != p1) {
                    gradientDrawable.setColors(new int[]{p1, vxb.p1(0.66f, p1), hp2.o(p1, 0)});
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
        if (i == 2 || v(i).M(0) == null) {
            return;
        }
        k34 k34Var = new k34(getContext(), i2);
        k34Var.a = !z ? 1 : 0;
        u(i).v0(k34Var);
    }

    public final void g(boolean z) {
        if (z) {
            X();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = my6.d0(i).j0(0, true);
        this.l1 = my6.d0(i).j0(2, false);
        if (wkc.h(i).p()) {
            this.m1 = my6.d0(i).j0(7, false);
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
        if (ij7.s1(i).N3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (xa7.Y3((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (xa7.Y3((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            Y(false);
        }
        e54 e54Var = this.z0;
        if (e54Var != null) {
            e54Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<a44> getEmojipacks() {
        ArrayList<a44> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i < arrayList2.size()) {
                a44 a44Var = (a44) arrayList2.get(i);
                boolean z = a44Var.g;
                ArrayList arrayList3 = this.q1;
                if ((!z && (a44Var.f || arrayList3.contains(Long.valueOf(a44Var.b.id)))) || (a44Var.g && !a44Var.f && !arrayList3.contains(Long.valueOf(a44Var.b.id)))) {
                    arrayList.add(a44Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return oy3.i;
        }
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        if (oy3.i.size() != this.C2) {
            this.B2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = oy3.i;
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
        z24 z24Var = this.C0;
        if (z24Var == null) {
            return 0.0f;
        }
        return z24Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        n44 n44Var = this.u1;
        on0 on0Var = this.b;
        z34 z34Var = this.Q;
        m24 m24Var = this.W;
        if (n44Var != null && n44Var.z()) {
            bh9 M = z34Var.M(0);
            if (M == null) {
                m24Var.e(true, !z);
            } else {
                if (M.a.getTop() < z34Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                m24Var.e(z2, !z);
            }
            N(false, !z);
            m24Var.setTranslationY(on0Var.e * bm.M(15.0f));
        } else if (m24Var != null && z34Var != null) {
            bh9 M2 = z34Var.M(0);
            if (M2 != null) {
                i = M2.a.getTop();
            } else {
                i = -this.c1;
            }
            m24Var.setTranslationY((on0Var.e * bm.M(15.0f)) + i);
            m24Var.e(false, !z);
            i(Math.round(this.J.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.S0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        bh9 M = this.Q.M(0);
        int M2 = bm.M(38.0f) + i;
        if (M2 > 0 && (M == null || M.a.getBottom() < M2)) {
            z = true;
        }
        N(z, !this.L1);
    }

    public final void j(int i, View view) {
        z34 z34Var;
        bh9 M;
        int i2;
        r34 r34Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            r34Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.g0) {
            n44 n44Var = this.u1;
            if (n44Var == null || !n44Var.z()) {
                if (i > 0 && (z34Var = this.Q) != null && z34Var.getVisibility() == 0 && (M = z34Var.M(0)) != null) {
                    int top = M.a.getTop();
                    if (this.e0) {
                        i2 = this.c1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= z34Var.getPaddingTop()) {
                        return;
                    }
                }
                int i3 = iArr[1] - i;
                iArr[1] = i3;
                if (i3 > 0) {
                    iArr[1] = 0;
                } else if (i3 < (-bm.M(108.0f))) {
                    iArr[1] = -bm.M(108.0f);
                }
                r34Var.setTranslationY(Math.max(-bm.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        s44 s44Var;
        int M0;
        p24 p24Var = this.i0;
        if (p24Var != null && (p24Var.getAdapter() instanceof r44)) {
            r44 r44Var = (r44) p24Var.getAdapter();
            if (!r44Var.s && r44Var.h == 0 && !r44Var.y.isEmpty() && (M0 = (s44Var = this.j0).M0()) != -1 && M0 > s44Var.A() - 5) {
                String str = r44Var.x;
                String str2 = r44Var.r;
                boolean z2 = r44Var.w;
                r44Var.F(str, str2, true, z2, z2);
            }
        }
        n44 n44Var = this.u1;
        r24 r24Var = this.p0;
        if (n44Var != null && n44Var.z()) {
            boolean z3 = false;
            bh9 M = p24Var.M(0);
            if (M == null) {
                r24Var.e(true, !z);
                return;
            }
            if (M.a.getTop() < p24Var.getPaddingTop()) {
                z3 = true;
            }
            r24Var.e(z3, !z);
        } else if (r24Var != null && p24Var != null) {
            r24Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        z24 z24Var = this.C0;
        if (z24Var != null && (K0 = this.F0.K0()) != -1) {
            int i = this.H1;
            if (i <= 0 && (i = this.G1) <= 0) {
                i = this.F1;
            }
            z24Var.k(this.z0.F(K0), i);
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
            fg9 adapter = this.i0.getAdapter();
            r44 r44Var = this.o0;
            if (adapter == r44Var && r44Var.J >= 0 && this.t0 >= 0 && this.s0 >= 0 && (K0 = this.j0.K0()) != -1) {
                if (K0 >= r44Var.J) {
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
        n44 n44Var = this.u1;
        on0 on0Var = this.a;
        u24 u24Var = this.E0;
        boolean z2 = false;
        y24 y24Var = this.H0;
        if (n44Var != null && n44Var.z()) {
            bh9 M = u24Var.M(0);
            if (M == null) {
                y24Var.e(true, !z);
            } else {
                if (M.a.getTop() < u24Var.getPaddingTop()) {
                    z2 = true;
                }
                y24Var.e(z2, !z);
            }
            y24Var.setTranslationY(on0Var.e * bm.M(15.0f));
        } else if (y24Var != null && u24Var != null) {
            bh9 M2 = u24Var.M(0);
            if (M2 != null) {
                i = M2.a.getTop();
            } else {
                i = -this.c1;
            }
            y24Var.setTranslationY((on0Var.e * bm.M(15.0f)) + i);
            y24Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        bh9 M;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        n44 n44Var = this.u1;
        if ((n44Var == null || !n44Var.z()) && !this.K0) {
            ag9 v = v(i);
            if (i2 > 0 && v != null && v.getVisibility() == 0 && (M = v.M(0)) != null && M.a.getTop() + this.c1 >= v.getPaddingTop()) {
                return;
            }
            int[] iArr = this.R0;
            int i3 = iArr[i] - i2;
            iArr[i] = i3;
            if (i3 > 0) {
                iArr[i] = 0;
            } else if (i3 < (-bm.M(288.0f))) {
                iArr[i] = -bm.M(288.0f);
            }
            if (i == 0) {
                Z();
            } else {
                x(i).setTranslationY(Math.max(-bm.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        f9d f9dVar = this.M2;
        if (f9dVar != null) {
            f9dVar.a();
            this.M2 = null;
        }
        f9d f9dVar2 = (f9d) new xv0(ov7.f(this.d1), this).b;
        f9dVar2.c(ov7.n4);
        f9dVar2.b(ov7.M2);
        f9dVar2.b(ov7.t3);
        this.M2 = f9dVar2;
        if (this.z0 != null) {
            f9dVar2.b(ov7.z0);
            f9dVar2.b(ov7.Z0);
            f9dVar2.b(ov7.B0);
            f9dVar2.b(ov7.D0);
            f9dVar2.b(ov7.k5);
            bm.f3(new e24(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a04 a04Var = this.C1;
        if (a04Var != null && a04Var.isShowing()) {
            a04Var.dismiss();
        }
        iz2 e = iz2.e();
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
        S();
        Z();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.L1 = true;
        boolean z = bm.E;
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
                    int i3 = vxb.tf;
                    setBackgroundColor(y(i3));
                    if (z2) {
                        view.setBackgroundColor(y(i3));
                    }
                }
                this.M1 = 0;
            }
        } else if (this.M1 != 1) {
            if (!this.L2) {
                setOutlineProvider(this.N1);
                setClipToOutline(true);
                setElevation(bm.M(2.0f));
            }
            setBackgroundResource(2131232765);
            Drawable background = getBackground();
            int i4 = vxb.tf;
            background.setColorFilter(new PorterDuffColorFilter(y(i4), PorterDuff.Mode.MULTIPLY));
            if (z2 && this.v0) {
                view.setBackgroundColor(y(i4));
            }
            this.M1 = 1;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
        this.L1 = false;
        setTranslationY(getTranslationY());
    }

    public final void p() {
        HashMap hashMap = oy3.a;
        ij7.d1().edit().putBoolean("filled_default", true).commit();
        oy3.h.clear();
        oy3.i.clear();
        oy3.s();
        this.S.F(false);
    }

    public final void q(long j, boolean z) {
        a54 a54Var;
        lb6 lb6Var;
        View view;
        ag9 ag9Var;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        e54 e54Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = my6.d0(this.d1).p0(j)) != null && (E = (e54Var = this.z0).E(p0)) >= 0 && E < e54Var.b()) {
            G(E, bm.M(48.0f));
        }
        int i4 = 0;
        r44 r44Var = this.k0;
        if (r44Var != null) {
            r44Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            ag9 ag9Var2 = this.E0;
            ag9 ag9Var3 = this.i0;
            r24 r24Var = this.p0;
            ag9 ag9Var4 = this.Q;
            if (i5 == 0) {
                a54Var = this.W;
                lb6Var = this.R;
                view = this.J;
                ag9Var = ag9Var4;
            } else if (i5 == 1) {
                lb6Var = this.j0;
                view = this.q0;
                ag9Var = ag9Var3;
                a54Var = r24Var;
            } else {
                a54Var = this.H0;
                lb6Var = this.F0;
                view = this.C0;
                ag9Var = ag9Var2;
            }
            if (a54Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                z44 z44Var = a54Var.r;
                int i7 = i3;
                a54Var.d.setText("");
                if (z44Var != null) {
                    z44Var.P1(null);
                    z44Var.N1();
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
                        fArr2[i6] = bm.M(36.0f);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ag9Var, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = bm.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(a54Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = bm.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ag9Var, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.N0.setDuration(200L);
                    this.N0.setInterpolator(f73.h);
                    this.N0.addListener(new k8(this, lb6Var, ag9Var, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (a54Var != r24Var) {
                        a54Var.setTranslationY(bm.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (ag9Var == ag9Var2) {
                        i2 = i6;
                        ag9Var.setPadding(i2, bm.M(36.0f), i2, bm.M(44.0f) + this.q2);
                    } else {
                        i2 = i6;
                        if (ag9Var == ag9Var3) {
                            ag9Var.setPadding(i2, bm.M(40.0f), i2, bm.M(44.0f) + this.q2);
                        } else {
                            if (ag9Var == ag9Var4) {
                                ag9Var.setPadding(bm.M(5.0f), bm.M(36.0f), bm.M(5.0f), bm.M(44.0f) + this.q2);
                            }
                            i2 = 0;
                        }
                    }
                    lb6Var.g1(i2, i2);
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
        e54 e54Var;
        boolean z2 = this.T2;
        this.T2 = z;
        if (z2 && !z) {
            int i = this.B1;
            if (i == 0) {
                w34 w34Var = this.S;
                if (w34Var != null) {
                    w34Var.F(false);
                }
            } else if (i == 1) {
                r44 r44Var = this.o0;
                if (r44Var != null) {
                    r44Var.f();
                }
            } else if (i == 2 && (e54Var = this.z0) != null) {
                e54Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(tm0 tm0Var) {
        rxb rxbVar = this.a2;
        View view = this.y;
        if (view != null) {
            rm0 c = tm0Var.c(view, null, false);
            c.q(g4e.e(rxbVar));
            c.s(bm.M(18.0f));
            c.r(bm.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.F;
        if (view2 != null) {
            rm0 c2 = tm0Var.c(view2, null, false);
            c2.q(g4e.e(rxbVar));
            c2.s(bm.M(18.0f));
            c2.r(bm.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            rm0 c3 = tm0Var.c(view3, null, false);
            c3.q(g4e.e(rxbVar));
            c3.s(bm.M(18.0f));
            c3.r(bm.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.E;
        if (view4 != null) {
            rm0 c4 = tm0Var.c(view4, null, false);
            c4.q(g4e.e(rxbVar));
            c4.s(bm.M(18.0f));
            c4.r(bm.M(6.0f));
            view4.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.q2 != i) {
            this.q2 = i;
            f(i, this.L);
            f(i, this.N);
            f(bm.M(44.0f) + i, this.Q);
            f(bm.M(44.0f) + i, this.E0);
            f(bm.M(44.0f) + i, this.i0);
            FrameLayout frameLayout = this.s;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-i);
            }
            S();
            invalidate();
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.K1 = chatFull;
        Y(false);
    }

    public void setDelegate(n44 n44Var) {
        this.u1 = n44Var;
    }

    public void setDragListener(t34 t34Var) {
        this.P0 = t34Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        y24 y24Var = this.H0;
        if (y24Var != null) {
            y24Var.d.setEnabled(z);
        }
        r24 r24Var = this.p0;
        if (r24Var != null) {
            r24Var.d.setEnabled(z);
        }
        m24 m24Var = this.W;
        if (m24Var != null) {
            m24Var.d.setEnabled(z);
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
        S();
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
                oy3.t();
                this.S.F(false);
                f9d f9dVar = this.N2;
                int i2 = this.d1;
                if (f9dVar == null) {
                    f9dVar = (f9d) new xv0(ov7.f(i2), this).b;
                    f9dVar.b(ov7.z0);
                    this.N2 = f9dVar;
                }
                if (this.z0 != null) {
                    if (!this.O2) {
                        this.O2 = true;
                        f9dVar.b(ov7.Z0);
                    }
                    Y(false);
                    C();
                }
                g(true);
                g(false);
                my6.d0(i2).Y0(true, true, false, 0);
                my6.d0(i2).Y0(false, true, false, 0);
                my6.d0(i2).Y0(false, true, false, 2);
            }
            f34 f34Var = this.U0;
            if (f34Var != null) {
                f34Var.a();
            }
        }
    }

    public final int t(float f) {
        return hp2.o(vxb.u0(vxb.Fl, this.a2), (int) (f * 255.0f));
    }

    public final yb5 u(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.j0;
                }
                ei6.j(ms9.j(i, "Unexpected argument: "));
                return null;
            }
            return this.R;
        }
        return this.F0;
    }

    @Override
    public final void updateColors() {
        try {
            T();
            g55 g55Var = this.m2;
            if (g55Var != null) {
                g55Var.a(y(vxb.X5));
            }
            g38 g38Var = this.x;
            if (g38Var != null) {
                g38Var.setIndicatorColor(hp2.o(y(vxb.Af), 20));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final ag9 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.i0;
                }
                ei6.j(ms9.j(i, "Unexpected argument: "));
                return null;
            }
            return this.Q;
        }
        return this.E0;
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            y24 y24Var = this.H0;
            y24Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            y24Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            ws4 ws4Var = this.I0;
            ws4Var.setAlpha(f4);
            ws4Var.setTranslationY((-bm.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            ws4Var.setVisibility(i5);
            j7a j7aVar = this.N;
            j7aVar.setAlpha(f4);
            j7aVar.setTranslationY(bm.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            j7aVar.setVisibility(i6);
            S();
            this.y0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            m24 m24Var = this.W;
            m24Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            m24Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            ws4 ws4Var2 = this.V;
            ws4Var2.setAlpha(f6);
            ws4Var2.setTranslationY((-bm.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            ws4Var2.setVisibility(i3);
            j7a j7aVar2 = this.L;
            j7aVar2.setAlpha(f6);
            j7aVar2.setTranslationY(bm.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            j7aVar2.setVisibility(i6);
            S();
            this.K.invalidate();
        }
    }

    public final HorizontalScrollView x(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.q0;
                }
                ei6.j(ms9.j(i, "Unexpected argument: "));
                return null;
            }
            return this.J;
        }
        return this.C0;
    }

    public final int y(int i) {
        rxb rxbVar = this.a2;
        if (rxbVar != null) {
            return rxbVar.i(i);
        }
        return vxb.v0(null, i, false);
    }

    public final void z() {
        y24 y24Var = this.H0;
        if (y24Var != null) {
            y24Var.a();
        }
        r24 r24Var = this.p0;
        if (r24Var != null) {
            r24Var.a();
        }
        m24 m24Var = this.W;
        if (m24Var != null) {
            m24Var.a();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void F(float f, int i) {
    }
}
