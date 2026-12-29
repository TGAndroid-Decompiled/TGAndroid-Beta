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
import android.widget.TextView;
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
import org.telegram.ui.Components.RadialProgressView;
public class u54 extends FrameLayout implements rle, lc4, ax7, vv5 {
    public static final int W2 = 0;
    public boolean A0;
    public boolean A1;
    public final Rect A2;
    public final k7 B0;
    public final juc[] B1;
    public final GradientDrawable B2;
    public final m54 C0;
    public final LongSparseArray C1;
    public int C2;
    public final p54 D0;
    public final LongSparseArray D1;
    public ArrayList D2;
    public final e34 E0;
    public int E1;
    public int E2;
    public final p34 F0;
    public final y04 F1;
    public long F2;
    public final p8a G0;
    public final int G1;
    public final fo0 G2;
    public final ImageView H;
    public final k34 H0;
    public final int[] H1;
    public ArrayList H2;
    public final ImageView I;
    public final n34 I0;
    public int I1;
    public Drawable I2;
    public AnimatorSet J;
    public s54 J0;
    public int J1;
    public int J2;
    public AnimatorSet K;
    public final i34 K0;
    public int K1;
    public int K2;
    public float L;
    public final vt4 L0;
    public int L1;
    public int L2;
    public final b44 M;
    public boolean M0;
    public int M1;
    public int M2;
    public final j34 N;
    public boolean N0;
    public dxb N1;
    public boolean N2;
    public final p8a O;
    public boolean O0;
    public boolean O1;
    public zia O2;
    public final tt4 P;
    public final p44 P0;
    public int P1;
    public zia P2;
    public final p8a Q;
    public AnimatorSet Q0;
    public final uw9 Q1;
    public boolean Q2;
    public final tt4 R;
    public final yb R0;
    public boolean R1;
    public AnimatorSet R2;
    public final View S;
    public d44 S0;
    public int S1;
    public g34 S2;
    public final i44 T;
    public boolean T0;
    public boolean T1;
    public final b34 T2;
    public final n34 U;
    public final int[] U0;
    public boolean U1;
    public boolean U2;
    public final g44 V;
    public final ObjectAnimator[] V0;
    public e54 V1;
    public boolean V2;
    public final v44 W;
    public boolean W0;
    public float W1;
    public t34 X0;
    public float X1;
    public boolean Y0;
    public float Y1;
    public boolean Z0;
    public float Z1;
    public final fo0 a;
    public s54 a0;
    public String[] a1;
    public float a2;
    public final fo0 b;
    public final vt4 b0;
    public final Drawable[] b1;
    public boolean b2;
    public int c;
    public final i34 c0;
    public final Drawable[] c1;
    public final e c2;
    public final ArrayList d;
    public AnimatorSet d0;
    public final Drawable[] d1;
    public final ule d2;
    public final ArrayList e;
    public final t37 e0;
    public final String[] e1;
    public final nle e2;
    public boolean f;
    public final t37 f0;
    public final int f1;
    public final nle f2;
    public boolean g0;
    public final int g1;
    public final boolean g2;
    public final q34 h;
    public final boolean h0;
    public final ArrayList h1;
    public PorterDuffColorFilter h2;
    public boolean i0;
    public int i1;
    public final ru3 i2;
    public boolean j0;
    public int j1;
    public final w34 j2;
    public final j34 k0;
    public boolean k1;
    public boolean k2;
    public final k34 l0;
    public TLRPC.TL_messages_stickerSet l1;
    public final boolean l2;
    public final b54 m0;
    public ArrayList m1;
    public final ju3 m2;
    public final FrameLayout n;
    public final a54 n0;
    public ArrayList n1;
    public final cd0 n2;
    public final d54 o0;
    public ArrayList o1;
    public final a75 o2;
    public final HashMap p0;
    public ArrayList p1;
    public final d65 p2;
    public final e34 q0;
    public final ArrayList q1;
    public boolean q2;
    public final FrameLayout r;
    public final a54 r0;
    public final ArrayList r1;
    public boolean r2;
    public final FrameLayout s;
    public final i34 s0;
    public final ArrayList s1;
    public int s2;
    public final e44 t0;
    public final ArrayList t1;
    public float t2;
    public boolean u0;
    public final ArrayList u1;
    public View u2;
    public int v0;
    public final HashMap v1;
    public int v2;
    public final View w;
    public int w0;
    public final Paint w1;
    public int w2;
    public final l58 x;
    public int x0;
    public w44 x1;
    public long x2;
    public final c7 y;
    public boolean y0;
    public long y1;
    public boolean y2;
    public boolean z0;
    public boolean z1;
    public boolean z2;

    public u54(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, dxb dxbVar, ViewGroup viewGroup, boolean z5, final ule uleVar, boolean z6, boolean z7) {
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
        j34 j34Var;
        d65 d65Var;
        boolean z8;
        boolean z9;
        Field field;
        g44 g44Var;
        boolean z10;
        boolean z11;
        kn0 kn0Var;
        int i;
        i63 i63Var = i63.h;
        this.a = new fo0(0, this, i63Var, 320L, false);
        this.b = new fo0(1, this, i63Var, 320L, false);
        this.c = 2;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = new ArrayList();
        this.g0 = true;
        this.o0 = new d54(this);
        this.p0 = new HashMap();
        this.u0 = true;
        this.v0 = -2;
        this.w0 = -2;
        this.x0 = -2;
        this.y0 = true;
        this.A0 = true;
        this.M0 = true;
        this.U0 = new int[3];
        this.V0 = new ObjectAnimator[3];
        int i2 = t9f.w0;
        this.g1 = i2;
        this.h1 = new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = new ArrayList();
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
        this.q1 = new ArrayList();
        this.r1 = new ArrayList();
        this.s1 = new ArrayList();
        this.t1 = new ArrayList();
        this.u1 = new ArrayList();
        this.v1 = new HashMap();
        this.B1 = new juc[10];
        this.C1 = new LongSparseArray();
        this.D1 = new LongSparseArray();
        this.H1 = new int[2];
        this.J1 = -2;
        this.K1 = -2;
        this.L1 = -2;
        this.M1 = -2;
        this.P1 = -1;
        this.i2 = new ru3(this, (byte) 4);
        this.j2 = new w34(this);
        this.k2 = true;
        d65 d65Var2 = new d65();
        this.p2 = d65Var2;
        this.t2 = -1.0f;
        this.v2 = -1;
        this.w2 = -1;
        this.x2 = -1L;
        this.y2 = false;
        this.z2 = true;
        this.A2 = new Rect();
        this.B2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.G2 = new fo0(0, new a34(this, (byte) 0), i63Var, 380L, true);
        this.T2 = new b34(this, (byte) 0);
        this.U2 = false;
        this.y0 = z5;
        this.c2 = eVar;
        this.g2 = z;
        this.d2 = uleVar;
        this.l2 = z7;
        a75 a75Var = new a75();
        this.o2 = a75Var;
        a75Var.a(x(yle.X5));
        if (z6) {
            s(true);
        }
        so2.p(x(yle.Fl), 30);
        int M = nm.M(50.0f);
        this.f1 = M;
        this.h0 = z4;
        if (z7) {
            x = t(0.4f);
            x2 = t(0.8f);
        } else {
            x = x(yle.Df);
            x2 = x(yle.Af);
        }
        nle T = yle.T(context, 2131232775, x, x2);
        if (z7) {
            x3 = t(0.4f);
            x4 = t(0.8f);
        } else {
            x3 = x(yle.Df);
            x4 = x(yle.Af);
        }
        nle T2 = yle.T(context, 2131232772, x3, x4);
        if (z7) {
            x5 = t(0.4f);
            x6 = t(0.8f);
        } else {
            x5 = x(yle.Df);
            x6 = x(yle.Af);
        }
        this.b1 = new Drawable[]{T, T2, yle.T(context, 2131232776, x5, x6)};
        if (z7) {
            x7 = t(0.4f);
            x8 = t(0.8f);
        } else {
            x7 = x(yle.yf);
            x8 = x(yle.Af);
        }
        nle T3 = yle.T(context, 2131232140, x7, x8);
        if (z7) {
            x9 = t(0.4f);
            x10 = t(0.8f);
        } else {
            x9 = x(yle.yf);
            x10 = x(yle.Af);
        }
        nle T4 = yle.T(context, 2131231070, x9, x10);
        if (z7) {
            x11 = t(0.4f);
            x12 = t(0.8f);
        } else {
            x11 = x(yle.yf);
            x12 = x(yle.Af);
        }
        nle T5 = yle.T(context, 2131231073, x11, x12);
        if (z7) {
            x13 = t(0.4f);
            x14 = t(0.8f);
        } else {
            x13 = x(yle.yf);
            x14 = x(yle.Af);
        }
        nle T6 = yle.T(context, 2131231071, x13, x14);
        this.e2 = T6;
        int i3 = yle.Cf;
        nle T7 = yle.T(context, 2131231072, x(i3), x(i3));
        this.f2 = T7;
        this.c1 = new Drawable[]{T3, T4, T5, new LayerDrawable(new Drawable[]{T6, T7})};
        if (z7) {
            x15 = t(0.4f);
            x16 = t(0.8f);
        } else {
            x15 = x(yle.yf);
            x16 = x(yle.Af);
        }
        nle T8 = yle.T(context, 2131232140, x15, x16);
        if (z7) {
            x17 = t(0.4f);
            x18 = t(0.8f);
        } else {
            x17 = x(yle.yf);
            x18 = x(yle.Af);
        }
        this.d1 = new Drawable[]{T8, yle.T(context, 2131232802, x17, x18)};
        this.e1 = new String[]{fj6.M0(2131751118, null), fj6.M0(2131751117, null), fj6.M0(2131751116, null), fj6.M0(2131751115, null), fj6.M0(2131751114, null), fj6.M0(2131751113, null), fj6.M0(2131751112, null), fj6.M0(2131751111, null)};
        this.N1 = dxbVar;
        Paint paint = new Paint(1);
        this.w1 = paint;
        paint.setColor(x(yle.Mf));
        hk hkVar = uif.a;
        this.Q1 = new uw9(nm.M(6.0f));
        j34 j34Var2 = new j34(this, context, (byte) 1);
        this.N = j34Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = j34Var2;
        arrayList.add(obj);
        if (z) {
            zz6.e0(i2).E(5);
            zz6.e0(i2).z();
            this.h2 = new PorterDuffColorFilter(x(yle.xi), PorterDuff.Mode.SRC_IN);
        }
        i44 i44Var = new i44(this, context);
        this.T = i44Var;
        d65Var2.b(i44Var);
        re3 re3Var = new re3();
        re3Var.c = (short) 220;
        re3Var.e = (short) 220;
        re3Var.f = (short) 160;
        re3Var.g = (short) 160;
        re3Var.i = i63.g;
        i44Var.setItemAnimator(re3Var);
        i44Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final u54 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                u54 u54Var = this.b;
                switch (b) {
                    case 0:
                        oy2 e = oy2.e();
                        i44 i44Var2 = u54Var.T;
                        u54Var.getMeasuredHeight();
                        return e.i(motionEvent, i44Var2, null, u54Var.j2, uleVar);
                    case 1:
                        return oy2.e().i(motionEvent, u54Var.l0, u54Var.q0, u54Var.j2, uleVar);
                    default:
                        oy2 e2 = oy2.e();
                        k34 k34Var = u54Var.H0;
                        u54Var.getMeasuredHeight();
                        return e2.i(motionEvent, k34Var, u54Var.E0, u54Var.j2, uleVar);
                }
            }
        });
        i44Var.setOnItemLongClickListener(new a34(this, (byte) 1));
        i44Var.setInstantClick(true);
        n34 n34Var = new n34(this, (byte) 1);
        this.U = n34Var;
        i44Var.setLayoutManager(n34Var);
        i44Var.setTopGlowOffset(nm.M(38.0f));
        i44Var.setBottomGlowOffset(nm.M(36.0f));
        i44Var.setPadding(nm.M(5.0f), nm.M(36.0f), nm.M(5.0f), nm.M(44.0f));
        int i4 = yle.tf;
        ane.l(i44Var, 21, i4, uleVar);
        i44Var.setItemSelectorColorProvider(new bs3((byte) 12));
        i44Var.setClipToPadding(false);
        n34Var.O = new ts0(this, (byte) 6);
        g44 g44Var2 = new g44(this);
        this.V = g44Var2;
        i44Var.setAdapter(g44Var2);
        i44Var.i(new l34(this, (byte) 1));
        this.W = new v44(this, context);
        j34Var2.addView(i44Var, euh.c(-1.0f, -1));
        t37 t37Var = new t37(i44Var, n34Var);
        this.f0 = t37Var;
        t37Var.i = new yz3(this, (byte) 1);
        i44Var.setOnScrollListener(new a44(this));
        b44 b44Var = new b44(this, context, uleVar, z, eVar != null ? new b34(this, (byte) 1) : null, z7);
        this.M = b44Var;
        if (z4) {
            i34 i34Var = new i34(this, context, (byte) 0);
            this.c0 = i34Var;
            j34Var = j34Var2;
            j34Var.addView(i34Var, new FrameLayout.LayoutParams(-1, nm.i1() + M));
            i34Var.d.setOnFocusChangeListener(new dx3(this, (byte) 2));
            vt4 vt4Var = new vt4(context, uleVar);
            this.b0 = vt4Var;
            vt4Var.setVisibility(8);
            vt4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final u54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    i34 i34Var2;
                    byte b = r2;
                    u54 u54Var = this.b;
                    switch (b) {
                        case 0:
                            v44 v44Var = u54Var.W;
                            q44 q44Var = v44Var.c;
                            int childCount = q44Var.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                ((ut4) q44Var.getChildAt(i5)).a(false, true);
                            }
                            v44Var.d = 0L;
                            v44Var.J.b.a(false, true);
                            v44Var.f();
                            return;
                        case 1:
                            p54 p54Var = u54Var.D0;
                            q44 q44Var2 = p54Var.c;
                            int childCount2 = q44Var2.getChildCount();
                            for (int i6 = 0; i6 < childCount2; i6++) {
                                ((ut4) q44Var2.getChildAt(i6)).a(false, true);
                            }
                            p54Var.d = 0L;
                            p54Var.U.a.a(false, true);
                            p54Var.f();
                            return;
                        case 2:
                            w44 w44Var = u54Var.x1;
                            if (w44Var != null) {
                                w44Var.u();
                                return;
                            }
                            return;
                        default:
                            int currentItem = u54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                i34Var2 = u54Var.c0;
                            } else if (currentItem == 1) {
                                i34Var2 = u54Var.s0;
                            } else {
                                i34Var2 = u54Var.K0;
                            }
                            if (i34Var2 != null) {
                                h54 h54Var = i34Var2.d;
                                h54Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                h54Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                h54Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            j34Var.addView(vt4Var, new FrameLayout.LayoutParams(-1, M));
        } else {
            j34Var = j34Var2;
        }
        if (Color.alpha(x(i4)) >= 255) {
            ane.h(i4, uleVar, b44Var);
        }
        g44Var2.G(true);
        b44Var.p(getEmojipacks());
        j34Var.addView(b44Var, euh.c(36.0f, -1));
        View view = new View(context);
        this.S = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i5 = yle.wf;
        ane.h(i5, uleVar, view);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.i1(), 51);
        layoutParams.topMargin = nm.M(36.0f);
        j34Var.addView(view, layoutParams);
        tt4 tt4Var = new tt4(context, uleVar);
        this.P = tt4Var;
        p8a p8aVar = new p8a(context, uleVar, (byte) 17);
        this.O = p8aVar;
        p8aVar.setVisibility(8);
        p8aVar.addView(tt4Var, euh.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        j34Var.addView(p8aVar, euh.e(-1, -2, 80));
        if (z2) {
            v4a v4aVar = v4a.b;
            if (z3) {
                j34 j34Var3 = new j34(this, context, (byte) 0);
                this.k0 = j34Var3;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = j34Var3;
                arrayList.add(obj2);
                k34 k34Var = new k34(this, context, (byte) 0);
                this.l0 = k34Var;
                d65Var2.b(k34Var);
                k34Var.setClipToPadding(false);
                b54 b54Var = new b54(this);
                this.m0 = b54Var;
                k34Var.setLayoutManager(b54Var);
                k34Var.i(new l34(this, (byte) 0));
                k34Var.setPadding(0, M, 0, nm.M(44.0f) + this.s2);
                ((zva) k34Var.getItemAnimator()).m = false;
                a54 a54Var = new a54(this, context, true, Integer.MAX_VALUE);
                this.r0 = a54Var;
                k34Var.setAdapter(a54Var);
                this.n0 = new a54(this, context, false, 0);
                k34Var.setOnScrollListener(new t54(this, 2));
                k34Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final u54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        u54 u54Var = this.b;
                        switch (b) {
                            case 0:
                                oy2 e = oy2.e();
                                i44 i44Var2 = u54Var.T;
                                u54Var.getMeasuredHeight();
                                return e.i(motionEvent, i44Var2, null, u54Var.j2, uleVar);
                            case 1:
                                return oy2.e().i(motionEvent, u54Var.l0, u54Var.q0, u54Var.j2, uleVar);
                            default:
                                oy2 e2 = oy2.e();
                                k34 k34Var2 = u54Var.H0;
                                u54Var.getMeasuredHeight();
                                return e2.i(motionEvent, k34Var2, u54Var.E0, u54Var.j2, uleVar);
                        }
                    }
                });
                ?? r8 = new qg9(this) {
                    public final u54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void f(int i6, View view2) {
                        int i7;
                        String str;
                        byte b = r2;
                        u54 u54Var = this.b;
                        switch (b) {
                            case 0:
                                k34 k34Var2 = u54Var.l0;
                                a54 a54Var2 = u54Var.n0;
                                a54 a54Var3 = u54Var.r0;
                                if (u54Var.x1 != null) {
                                    a54Var3.getClass();
                                    ArrayList arrayList2 = a54Var3.y;
                                    if (k34Var2.getAdapter() == a54Var3) {
                                        if (i6 >= 0) {
                                            int i8 = a54Var3.L;
                                            if (i6 < i8) {
                                                u54Var.x1.t(view2, u54Var.m1.get(i6), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i8 > 0) {
                                                i7 = (i6 - i8) - 1;
                                            } else {
                                                i7 = i6;
                                            }
                                            if (i7 >= 0 && i7 < arrayList2.size()) {
                                                u54Var.x1.t(view2, arrayList2.get(i7), null, a54Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (k34Var2.getAdapter() == a54Var2 && i6 >= 0 && i6 < a54Var2.y.size()) {
                                        u54Var.x1.t(view2, a54Var2.y.get(i6), a54Var2.x, a54Var2.n, true, 0, 0);
                                        u54Var.X();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                gh9 adapter = u54Var.H0.getAdapter();
                                p54 p54Var = u54Var.D0;
                                if (adapter == p54Var) {
                                    str = p54Var.R;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof qcb) {
                                    qcb qcbVar = (qcb) view2;
                                    if (qcbVar.getSticker() != null && dc7.k4(qcbVar.getSticker()) && !t9f.h(j5.a(u54Var.g1).a).p()) {
                                        oy2.e().n(qcbVar);
                                        return;
                                    }
                                    oy2.e().k();
                                    if (!qcbVar.r) {
                                        qcbVar.r = true;
                                        qcbVar.n = 0.5f;
                                        qcbVar.y = 0L;
                                        pcb pcbVar = qcbVar.a;
                                        pcbVar.setAlpha(0.5f * qcbVar.L);
                                        pcbVar.invalidate();
                                        qcbVar.s = System.currentTimeMillis();
                                        qcbVar.invalidate();
                                        u54Var.x1.w(qcbVar, qcbVar.getSticker(), str2, qcbVar.getParentObject(), qcbVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.q0 = r8;
                k34Var.setOnItemClickListener((qg9) r8);
                j34Var3.addView(k34Var, euh.c(-1.0f, -1));
                i34 i34Var2 = new i34(this, context, (byte) 1);
                this.s0 = i34Var2;
                j34Var3.addView(i34Var2, new FrameLayout.LayoutParams(-1, nm.i1() + M));
                e44 e44Var = new e44(this, context, uleVar);
                this.t0 = e44Var;
                e44Var.setType(v4aVar);
                e44Var.setUnderlineHeight(nm.i1());
                i = i3;
                e44Var.setIndicatorColor(x(i));
                e44Var.setUnderlineColor(x(i5));
                ane.h(i4, uleVar, e44Var);
                W();
                e44Var.setDelegate(new a34(this, (byte) 2));
                a54Var.F("", "", true, true, true);
            } else {
                i = i3;
            }
            k7 k7Var = new k7(this, context, z5);
            this.B0 = k7Var;
            zz6.e0(i2).E(0);
            zz6.e0(i2).A();
            k34 k34Var2 = new k34(this, context, (byte) 1);
            this.H0 = k34Var2;
            d65Var2.b(k34Var2);
            n34 n34Var2 = new n34(this, (byte) 0);
            this.I0 = n34Var2;
            k34Var2.setLayoutManager(n34Var2);
            n34Var2.O = new o34(this);
            d65Var = d65Var2;
            k34Var2.setPadding(0, nm.M(36.0f), 0, nm.M(44.0f));
            k34Var2.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = k7Var;
            arrayList.add(obj3);
            this.D0 = new p54(this, context);
            m54 m54Var = new m54(this, context);
            this.C0 = m54Var;
            k34Var2.setAdapter(m54Var);
            k34Var2.setOnTouchListener(new View.OnTouchListener(this) {
                public final u54 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    u54 u54Var = this.b;
                    switch (b) {
                        case 0:
                            oy2 e = oy2.e();
                            i44 i44Var2 = u54Var.T;
                            u54Var.getMeasuredHeight();
                            return e.i(motionEvent, i44Var2, null, u54Var.j2, uleVar);
                        case 1:
                            return oy2.e().i(motionEvent, u54Var.l0, u54Var.q0, u54Var.j2, uleVar);
                        default:
                            oy2 e2 = oy2.e();
                            k34 k34Var22 = u54Var.H0;
                            u54Var.getMeasuredHeight();
                            return e2.i(motionEvent, k34Var22, u54Var.E0, u54Var.j2, uleVar);
                    }
                }
            });
            ?? r4 = new qg9(this) {
                public final u54 b;

                {
                    this.b = this;
                }

                @Override
                public final void f(int i6, View view2) {
                    int i7;
                    String str;
                    byte b = r2;
                    u54 u54Var = this.b;
                    switch (b) {
                        case 0:
                            k34 k34Var22 = u54Var.l0;
                            a54 a54Var2 = u54Var.n0;
                            a54 a54Var3 = u54Var.r0;
                            if (u54Var.x1 != null) {
                                a54Var3.getClass();
                                ArrayList arrayList2 = a54Var3.y;
                                if (k34Var22.getAdapter() == a54Var3) {
                                    if (i6 >= 0) {
                                        int i8 = a54Var3.L;
                                        if (i6 < i8) {
                                            u54Var.x1.t(view2, u54Var.m1.get(i6), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i8 > 0) {
                                            i7 = (i6 - i8) - 1;
                                        } else {
                                            i7 = i6;
                                        }
                                        if (i7 >= 0 && i7 < arrayList2.size()) {
                                            u54Var.x1.t(view2, arrayList2.get(i7), null, a54Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (k34Var22.getAdapter() == a54Var2 && i6 >= 0 && i6 < a54Var2.y.size()) {
                                    u54Var.x1.t(view2, a54Var2.y.get(i6), a54Var2.x, a54Var2.n, true, 0, 0);
                                    u54Var.X();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            gh9 adapter = u54Var.H0.getAdapter();
                            p54 p54Var = u54Var.D0;
                            if (adapter == p54Var) {
                                str = p54Var.R;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof qcb) {
                                qcb qcbVar = (qcb) view2;
                                if (qcbVar.getSticker() != null && dc7.k4(qcbVar.getSticker()) && !t9f.h(j5.a(u54Var.g1).a).p()) {
                                    oy2.e().n(qcbVar);
                                    return;
                                }
                                oy2.e().k();
                                if (!qcbVar.r) {
                                    qcbVar.r = true;
                                    qcbVar.n = 0.5f;
                                    qcbVar.y = 0L;
                                    pcb pcbVar = qcbVar.a;
                                    pcbVar.setAlpha(0.5f * qcbVar.L);
                                    pcbVar.invalidate();
                                    qcbVar.s = System.currentTimeMillis();
                                    qcbVar.invalidate();
                                    u54Var.x1.w(qcbVar, qcbVar.getSticker(), str2, qcbVar.getParentObject(), qcbVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.E0 = r4;
            k34Var2.setOnItemClickListener((qg9) r4);
            ane.l(k34Var2, 21, i4, uleVar);
            k7Var.addView(k34Var2);
            this.e0 = new t37(k34Var2, n34Var2);
            i34 i34Var3 = new i34(this, context, (byte) 2);
            this.K0 = i34Var3;
            k7Var.addView(i34Var3, new FrameLayout.LayoutParams(-1, nm.i1() + M));
            vt4 vt4Var2 = new vt4(context, uleVar);
            this.L0 = vt4Var2;
            vt4Var2.setVisibility(8);
            vt4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final u54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    i34 i34Var22;
                    byte b = r2;
                    u54 u54Var = this.b;
                    switch (b) {
                        case 0:
                            v44 v44Var = u54Var.W;
                            q44 q44Var = v44Var.c;
                            int childCount = q44Var.getChildCount();
                            for (int i52 = 0; i52 < childCount; i52++) {
                                ((ut4) q44Var.getChildAt(i52)).a(false, true);
                            }
                            v44Var.d = 0L;
                            v44Var.J.b.a(false, true);
                            v44Var.f();
                            return;
                        case 1:
                            p54 p54Var = u54Var.D0;
                            q44 q44Var2 = p54Var.c;
                            int childCount2 = q44Var2.getChildCount();
                            for (int i6 = 0; i6 < childCount2; i6++) {
                                ((ut4) q44Var2.getChildAt(i6)).a(false, true);
                            }
                            p54Var.d = 0L;
                            p54Var.U.a.a(false, true);
                            p54Var.f();
                            return;
                        case 2:
                            w44 w44Var = u54Var.x1;
                            if (w44Var != null) {
                                w44Var.u();
                                return;
                            }
                            return;
                        default:
                            int currentItem = u54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                i34Var22 = u54Var.c0;
                            } else if (currentItem == 1) {
                                i34Var22 = u54Var.s0;
                            } else {
                                i34Var22 = u54Var.K0;
                            }
                            if (i34Var22 != null) {
                                h54 h54Var = i34Var22.d;
                                h54Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                h54Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                h54Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            k7Var.addView(vt4Var2, new FrameLayout.LayoutParams(-1, M));
            z8 = z5;
            z9 = true;
            p34 p34Var = new p34(this, context, uleVar, eVar, z8);
            this.F0 = p34Var;
            p34Var.setDragEnabled(true);
            p34Var.setWillNotDraw(false);
            p34Var.setType(v4aVar);
            p34Var.setUnderlineHeight(k34Var2.canScrollVertically(-1) ? nm.i1() : 0);
            p34Var.setIndicatorColor(x(i));
            p34Var.setUnderlineColor(x(i5));
            if (viewGroup != null && z8) {
                p8a p8aVar2 = new p8a(this, context);
                this.G0 = p8aVar2;
                p8aVar2.addView(p34Var, euh.e(-1, 36, 51));
                viewGroup.addView(p8aVar2, euh.c(-2.0f, -1));
            } else {
                k7Var.addView(p34Var, euh.e(-1, 36, 51));
            }
            Y(true);
            p34Var.setDelegate(new a34(this, (byte) 3));
            k34Var2.setOnScrollListener(new t54(this, 0));
            tt4 tt4Var2 = new tt4(context, uleVar);
            this.R = tt4Var2;
            p8a p8aVar3 = new p8a(context, uleVar, (byte) 17);
            this.Q = p8aVar3;
            p8aVar3.setVisibility(8);
            p8aVar3.addView(tt4Var2, euh.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            k7Var.addView(p8aVar3, euh.e(-1, -2, 80));
        } else {
            d65Var = d65Var2;
            z8 = z5;
            z9 = true;
        }
        this.e.clear();
        this.e.addAll(this.d);
        q34 q34Var = new q34(this, context);
        this.h = q34Var;
        d65 d65Var3 = d65Var;
        q34Var.b(new w55(d65Var3, q34Var));
        q34Var.setOverScrollMode(2);
        p44 p44Var = new p44(this);
        this.P0 = p44Var;
        q34Var.setAdapter(p44Var);
        c7 c7Var = new c7((byte) 2, context, this);
        this.y = c7Var;
        c7Var.setHapticFeedbackEnabled(z9);
        c7Var.setImageResource(2131232771);
        int t = z7 ? t(0.6f) : x(yle.Df);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        c7Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        c7Var.setScaleType(scaleType);
        c7Var.setContentDescription(fj6.M0(2131754916, null));
        c7Var.setFocusable(z9);
        c7Var.setOnClickListener(new r34((byte) 0));
        u0i.a(c7Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, euh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (nm.i1() / nm.p) + 40.0f));
        } else {
            addView(frameLayout, euh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        addView(frameLayout2, euh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n = frameLayout3;
        View view2 = new View(context);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, nm.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, euh.e(-1, 48, 80));
            frameLayout3.addView(c7Var, euh.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context);
                this.H = imageView;
                imageView.setImageResource(2131232774);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(yle.Df), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(fj6.M0(2131745018, null));
                u0i.a(imageView);
                frameLayout3.addView(imageView, euh.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final u54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        i34 i34Var22;
                        byte b = r2;
                        u54 u54Var = this.b;
                        switch (b) {
                            case 0:
                                v44 v44Var = u54Var.W;
                                q44 q44Var = v44Var.c;
                                int childCount = q44Var.getChildCount();
                                for (int i52 = 0; i52 < childCount; i52++) {
                                    ((ut4) q44Var.getChildAt(i52)).a(false, true);
                                }
                                v44Var.d = 0L;
                                v44Var.J.b.a(false, true);
                                v44Var.f();
                                return;
                            case 1:
                                p54 p54Var = u54Var.D0;
                                q44 q44Var2 = p54Var.c;
                                int childCount2 = q44Var2.getChildCount();
                                for (int i6 = 0; i6 < childCount2; i6++) {
                                    ((ut4) q44Var2.getChildAt(i6)).a(false, true);
                                }
                                p54Var.d = 0L;
                                p54Var.U.a.a(false, true);
                                p54Var.f();
                                return;
                            case 2:
                                w44 w44Var = u54Var.x1;
                                if (w44Var != null) {
                                    w44Var.u();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = u54Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    i34Var22 = u54Var.c0;
                                } else if (currentItem == 1) {
                                    i34Var22 = u54Var.s0;
                                } else {
                                    i34Var22 = u54Var.K0;
                                }
                                if (i34Var22 != null) {
                                    h54 h54Var = i34Var22.d;
                                    h54Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    h54Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    h54Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            l58 l58Var = new l58(context, uleVar);
            this.x = l58Var;
            l58Var.setViewPager(q34Var);
            l58Var.setShouldExpand(false);
            l58Var.setIndicatorHeight(nm.M(3.0f));
            l58Var.setIndicatorColor(so2.p(x(yle.Af), 20));
            l58Var.setUnderlineHeight(0);
            l58Var.setTabPaddingLeftRight(nm.M(11.0f));
            l58Var.setPadding(nm.M(4.0f), nm.M(11.0f), nm.M(4.0f), nm.M(11.0f));
            frameLayout3.addView(l58Var, euh.e(-2, 48, 81));
            l58Var.setOnPageChangeListener(new s34(this, z8));
            ImageView imageView2 = new ImageView(context);
            this.I = imageView2;
            imageView2.setImageResource(2131232773);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(yle.Df), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(fj6.M0(2131745365, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, euh.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final u54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    i34 i34Var22;
                    byte b = r2;
                    u54 u54Var = this.b;
                    switch (b) {
                        case 0:
                            v44 v44Var = u54Var.W;
                            q44 q44Var = v44Var.c;
                            int childCount = q44Var.getChildCount();
                            for (int i52 = 0; i52 < childCount; i52++) {
                                ((ut4) q44Var.getChildAt(i52)).a(false, true);
                            }
                            v44Var.d = 0L;
                            v44Var.J.b.a(false, true);
                            v44Var.f();
                            return;
                        case 1:
                            p54 p54Var = u54Var.D0;
                            q44 q44Var2 = p54Var.c;
                            int childCount2 = q44Var2.getChildCount();
                            for (int i6 = 0; i6 < childCount2; i6++) {
                                ((ut4) q44Var2.getChildAt(i6)).a(false, true);
                            }
                            p54Var.d = 0L;
                            p54Var.U.a.a(false, true);
                            p54Var.f();
                            return;
                        case 2:
                            w44 w44Var = u54Var.x1;
                            if (w44Var != null) {
                                w44Var.u();
                                return;
                            }
                            return;
                        default:
                            int currentItem = u54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                i34Var22 = u54Var.c0;
                            } else if (currentItem == 1) {
                                i34Var22 = u54Var.s0;
                            } else {
                                i34Var22 = u54Var.K0;
                            }
                            if (i34Var22 != null) {
                                h54 h54Var = i34Var22.d;
                                h54Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                h54Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                h54Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, euh.d(56, 48.0f, (fj6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            qw9 g0 = yle.g0(nm.M(56.0f), x(i4), x(i4));
            u0i.a(c7Var);
            c7Var.setPadding(0, 0, nm.M(2.0f), 0);
            c7Var.setBackground(g0);
            c7Var.setContentDescription(fj6.M0(2131754916, null));
            c7Var.setFocusable(true);
            frameLayout3.addView(c7Var, euh.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(q34Var, 0, euh.e(-1, -1, 51));
        yb ybVar = new yb(context, (byte) 22);
        this.R0 = ybVar;
        int M2 = nm.M(6.0f);
        int i6 = yle.bg;
        ShapeDrawable Z = yle.Z(M2, x(i6));
        wme M3 = ane.M(i6);
        ybVar.setBackground(Z);
        ane.j(ybVar, Z, M3, null, uleVar);
        ane.X(ybVar, yle.ag, uleVar);
        ybVar.setPadding(nm.M(12.0f), nm.M(7.0f), nm.M(12.0f), nm.M(7.0f));
        char c = 16;
        ybVar.setGravity(16);
        ybVar.setTextSize(1, 14.0f);
        int i7 = 4;
        ybVar.setVisibility(4);
        addView(ybVar, euh.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.G1 = nm.M(nm.S1() ? 40.0f : 32.0f);
        Field field2 = y04.f;
        y04 y04Var = new y04(new x04(context, uleVar));
        Field field3 = y04.f;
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
            y04.f = field3;
        }
        if (field3 != null) {
            try {
                y04Var.a = (ViewTreeObserver.OnScrollChangedListener) field3.get(y04Var);
                y04.f.set(y04Var, y04.g);
            } catch (Exception unused3) {
                y04Var.a = null;
            }
        }
        this.F1 = y04Var;
        y04Var.c.setOnSelectionUpdateListener(new ga2(this, (byte) 24));
        this.E1 = mk7.f1().getInt("selected_page", 0);
        HashMap hashMap = oz3.h;
        if (!oz3.k) {
            oz3.k = true;
            SharedPreferences f1 = mk7.f1();
            try {
                hashMap.clear();
                if (f1.contains("emojis")) {
                    String string = f1.getString("emojis", "");
                    if (string != null && string.length() > 0) {
                        String[] split = string.split(",");
                        int length = split.length;
                        int i8 = 0;
                        while (i8 < length) {
                            String[] split2 = split[i8].split("=");
                            long longValue = Utilities.B(split2[0]).longValue();
                            char c2 = c;
                            StringBuilder sb = new StringBuilder();
                            String[] strArr = split;
                            int i9 = length;
                            long j = longValue;
                            int i10 = 0;
                            while (i10 < i7) {
                                sb.insert(0, (char) j);
                                j >>= c2;
                                if (j == 0) {
                                    break;
                                }
                                i10++;
                                i7 = 4;
                            }
                            if (sb.length() > 0) {
                                hashMap.put(sb.toString(), Utilities.A(split2[1]));
                            }
                            i8++;
                            c = c2;
                            split = strArr;
                            length = i9;
                            i7 = 4;
                        }
                    }
                    f1.edit().remove("emojis").commit();
                    oz3.s();
                } else {
                    String string2 = f1.getString("emojis2", "");
                    if (string2 != null && string2.length() > 0) {
                        for (String str : string2.split(",")) {
                            String[] split3 = str.split("=");
                            hashMap.put(split3[0], Utilities.A(split3[1]));
                        }
                    }
                }
                if (hashMap.isEmpty() && !f1.getBoolean("filled_default", false)) {
                    int i11 = 0;
                    while (true) {
                        String[] strArr2 = oz3.o;
                        if (i11 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i11], Integer.valueOf(strArr2.length - i11));
                        i11++;
                    }
                    f1.edit().putBoolean("filled_default", true).commit();
                    oz3.s();
                }
                oz3.t();
            } catch (Exception e) {
                ug4.g(e, true);
            }
            try {
                String string3 = f1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        oz3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z11 = true;
                ug4.g(e2, true);
                g44Var = g44Var2;
                z10 = false;
            }
        }
        g44Var = g44Var2;
        z10 = false;
        z11 = true;
        g44Var.F(z10);
        H(z11, z2, z3, z10);
        if (Build.VERSION.SDK_INT >= 31) {
            ju3 ju3Var = new ju3(z10);
            this.m2 = ju3Var;
            d65Var3.a(ju3Var);
            e75 e75Var = new e75(null);
            e75Var.f = a75Var;
            e75Var.d = ju3Var;
            e75Var.e = -2;
            kn0Var = new kn0(e75Var, e75Var, e75Var);
            kn0Var.k = true;
            int M4 = nm.M(tuh.e(262144) ? 8.0f : 48.0f);
            kn0Var.d = M4;
            kn0Var.e = M4;
            kn0Var.j = d65Var3;
        } else {
            kn0Var = new kn0(a75Var, a75Var, a75Var);
            kn0Var.j = d65Var3;
            this.m2 = null;
        }
        this.n2 = new cd0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(kn0Var);
        d65Var3.i(this);
        d65Var3.a = new a34(this, (byte) 4);
    }

    public static String b(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (mt2.c(str) != null) {
            if (mt2.c(str) == null) {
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
        if (oz3.b(str)) {
            str = eu2.n(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = eu2.n(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = eu2.n(3, 0, str);
        } else {
            str3 = null;
        }
        String i = h50.i(str, str2);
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
        i54 i54Var;
        boolean z3;
        int i = this.E1;
        if (i != 0 && this.A1) {
            this.E1 = 0;
            i = 0;
        }
        if (i == 0 && this.z1) {
            this.E1 = 1;
            i = 1;
        }
        q34 q34Var = this.h;
        if (i != 0 && !z && this.e.size() != 1) {
            int i2 = this.E1;
            if (i2 == 1) {
                K(false, false);
                if (!this.y0 && !this.z0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                P(z3, false);
                if (q34Var.getCurrentItem() != 2) {
                    q34Var.x(2, false);
                }
                p34 p34Var = this.F0;
                if (p34Var != null) {
                    this.W0 = true;
                    int i3 = this.K1;
                    if (i3 >= 0) {
                        p34Var.m(i3);
                    } else {
                        int i4 = this.J1;
                        if (i4 >= 0) {
                            p34Var.m(i4);
                        } else {
                            p34Var.m(this.I1);
                        }
                    }
                    this.W0 = false;
                    this.I0.g1(0, 0);
                }
            } else if (i2 == 2) {
                K(false, false);
                P(false, false);
                if (q34Var.getCurrentItem() != 1) {
                    q34Var.x(1, false);
                }
                e44 e44Var = this.t0;
                if (e44Var != null) {
                    e44Var.m(0);
                }
                i34 i34Var = this.s0;
                if (i34Var != null && (i54Var = i34Var.r) != null) {
                    i54Var.R1(null);
                }
            }
        } else {
            K(true, false);
            P(false, false);
            if (q34Var.getCurrentItem() != 0) {
                q34Var.x(0, !z);
            }
            if (z2) {
                nm.i3(new b34(this, (byte) 3), 350L);
            }
        }
        L(true);
    }

    public final void B() {
        m54 m54Var = this.C0;
        if (m54Var != null) {
            m54Var.f();
        }
        p54 p54Var = this.D0;
        if (p54Var != null) {
            p54Var.f();
        }
        if (oy2.e().E) {
            oy2.e().b();
        }
        oy2.e().k();
    }

    public final void C(int i) {
        w44 w44Var = this.x1;
        if ((w44Var != null && w44Var.y()) || i == 0) {
            return;
        }
        HorizontalScrollView w = w(i);
        this.U0[i] = 0;
        w.setTranslationY(0.0f);
    }

    public final void D(int i, int i2) {
        n34 n34Var = this.U;
        View m = n34Var.m(i);
        int K0 = n34Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > n34Var.J * 9.0f) || !apa.c()) {
            if (n34Var.K0() < i) {
                i3 = 0;
            }
            t37 t37Var = this.f0;
            t37Var.b = i3;
            t37Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        zz3 zz3Var = new zz3((byte) 1, this.T.getContext(), this);
        zz3Var.a = i;
        zz3Var.p = i2;
        n34Var.v0(zz3Var);
    }

    public final void E(int i, int i2) {
        n34 n34Var = this.I0;
        View m = n34Var.m(i);
        int K0 = n34Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (n34Var.K0() < i) {
                i3 = 0;
            }
            t37 t37Var = this.e0;
            t37Var.b = i3;
            t37Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        this.H0.E0(i);
    }

    public final void F(e54 e54Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        w44 w44Var;
        v41 v41Var;
        if (e54Var != null) {
            if (e54Var.getSpan() != null) {
                if (this.x1 != null) {
                    long j = e54Var.getSpan().documentId;
                    TLRPC.Document document = e54Var.getSpan().document;
                    j44 j44Var = e54Var.e;
                    if (j44Var != null && j44Var.i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (document == null) {
                        int i = 0;
                        while (true) {
                            ArrayList arrayList = this.u1;
                            if (i >= arrayList.size()) {
                                break;
                            }
                            j44 j44Var2 = (j44) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = j44Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) j44Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) j44Var2.c.get(i2);
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            i++;
                        }
                    }
                    int i3 = this.g1;
                    if (document == null) {
                        document = cn.e(i3, j);
                    }
                    if (document != null) {
                        str4 = dc7.V(document);
                    } else {
                        str4 = null;
                    }
                    if (!dc7.A3(document) && !t9f.h(i3).p() && (((w44Var = this.x1) == null || !w44Var.g()) && !this.Y0 && !z)) {
                        L(false);
                        e eVar = this.c2;
                        if (eVar != null) {
                            v41Var = v41.b0(eVar);
                        } else {
                            v41Var = new v41(this.r, this.d2);
                        }
                        if (!this.k2 && eVar != null) {
                            v41Var.K(2131624202, nm.X2(fj6.M0(2131743278, null)), fj6.M0(2131747349, null), new b34(this, (byte) 5)).j();
                        } else {
                            v41Var.r(document, nm.X2(fj6.M0(2131743279, null)), fj6.M0(2131746566, null), new b34(this, (byte) 4)).j();
                        }
                        this.k2 = !this.k2;
                        return;
                    }
                    this.F2 = SystemClock.elapsedRealtime();
                    L(true);
                    d("animated_" + j);
                    this.x1.v(j, document, str4, e54Var.b);
                    return;
                }
                return;
            }
            this.F2 = SystemClock.elapsedRealtime();
            L(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) e54Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!e54Var.b && (str3 = (String) oz3.j.get(str2)) != null) {
                    str2 = b(str2, str3);
                }
                d(str2);
                w44 w44Var2 = this.x1;
                if (w44Var2 != null) {
                    w44Var2.k(oz3.c(str2));
                    return;
                }
                return;
            }
            w44 w44Var3 = this.x1;
            if (w44Var3 != null) {
                w44Var3.k(oz3.c(str));
            }
        }
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            i34 i34Var = this.K0;
            i34Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            i34Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            vt4 vt4Var = this.L0;
            vt4Var.setAlpha(f4);
            vt4Var.setTranslationY((-nm.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            vt4Var.setVisibility(i5);
            p8a p8aVar = this.Q;
            p8aVar.setAlpha(f4);
            p8aVar.setTranslationY(nm.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            p8aVar.setVisibility(i6);
            R();
            this.B0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            i34 i34Var2 = this.c0;
            i34Var2.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            i34Var2.setVisibility(i2);
            float f6 = 1.0f - f5;
            vt4 vt4Var2 = this.b0;
            vt4Var2.setAlpha(f6);
            vt4Var2.setTranslationY((-nm.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            vt4Var2.setVisibility(i3);
            p8a p8aVar2 = this.O;
            p8aVar2.setAlpha(f6);
            p8aVar2.setTranslationY(nm.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            p8aVar2.setVisibility(i6);
            R();
            this.N.invalidate();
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
            if (((q54) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((q54) arrayList2.get(i));
            }
            if (((q54) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((q54) arrayList2.get(i));
            }
            if (((q54) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((q54) arrayList2.get(i));
            }
            i++;
        }
        l58 l58Var = this.x;
        if (l58Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            nm.Y3(l58Var, z5, 1.0f, true, z4);
        }
        q34 q34Var = this.h;
        if (q34Var != null) {
            q34Var.setAdapter(null);
            q34Var.setAdapter(this.P0);
            if (l58Var != null) {
                l58Var.setViewPager(q34Var);
            }
        }
    }

    public final void I(final tt4 tt4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        p54 p54Var;
        v44 v44Var;
        if (stickerSet != null) {
            if (!z || (v44Var = this.W) == null || v44Var.d == stickerSet.id) {
                if (!z && (p54Var = this.D0) != null && p54Var.d != stickerSet.id) {
                    return;
                }
                final boolean E0 = zz6.e0(this.g1).E0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (E0) {
                    if (z3) {
                        G = fj6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = fj6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = fj6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = fj6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = fj6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = fj6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                tt4Var.i(G, z2, true);
                tt4Var.p0.a(!E0, z2);
                tt4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        u54 u54Var = u54.this;
                        zz6 e0 = zz6.e0(u54Var.g1);
                        Context context = u54Var.getContext();
                        if (E0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = u54Var.c2;
                        FrameLayout frameLayout = u54Var.s;
                        tt4 tt4Var2 = tt4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        e0.k2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new jga(u54Var, tt4Var2, tLObject2, stickerSet2, document2, z6), false);
                        u54Var.I(tt4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void J(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        l58 l58Var = this.x;
        if (l58Var != null) {
            this.z1 = z;
            this.A1 = z2;
            if (!z2 && !z) {
                this.y1 = 0L;
            } else {
                this.y1 = j;
            }
            if (z2) {
                i = 2;
            } else {
                i = 0;
            }
            LinearLayout linearLayout = l58Var.d;
            if (i >= linearLayout.getChildCount()) {
                childAt = null;
            } else {
                childAt = linearLayout.getChildAt(i);
            }
            if (childAt != null) {
                if (this.y1 != 0) {
                    f = 0.15f;
                } else {
                    f = 1.0f;
                }
                childAt.setAlpha(f);
                long j2 = this.y1;
                q34 q34Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && q34Var.getCurrentItem() != 0) {
                        K(true, true);
                        P(false, true);
                        q34Var.x(0, false);
                    }
                } else if (i2 != 0 && q34Var.getCurrentItem() != 1) {
                    K(false, true);
                    P(false, true);
                    q34Var.x(1, false);
                }
            }
        }
    }

    public final void K(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        c7 c7Var = this.y;
        Object tag = c7Var.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        if (!this.q2) {
            AnimatorSet animatorSet = this.J;
            Integer num = null;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.J = null;
            }
            if (!z) {
                num = 1;
            }
            c7Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    c7Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.J = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c7Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(c7Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(c7Var, View.SCALE_Y, f5));
                this.J.setDuration(200L);
                this.J.setInterpolator(i63.g);
                this.J.addListener(new x34(this, z, (byte) 0));
                this.J.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            c7Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            c7Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            c7Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            c7Var.setVisibility(i);
        }
    }

    public final void L(boolean z) {
        Integer num;
        this.L = 0.0f;
        w44 w44Var = this.x1;
        if (w44Var != null && w44Var.y()) {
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
        this.G2.a(z, true);
    }

    public final void M(boolean z, boolean z2) {
        View view = this.S;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        AnimatorSet animatorSet = this.d0;
        Integer num = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d0 = null;
        }
        if (!z) {
            num = 1;
        }
        view.setTag(num);
        float f = 0.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.d0 = animatorSet2;
            if (z) {
                f = 1.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(view, View.ALPHA, f));
            this.d0.setDuration(200L);
            this.d0.setInterpolator(i63.g);
            this.d0.addListener(new dh2(this, (byte) 21));
            this.d0.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        view.setAlpha(f);
    }

    public final void N(boolean z) {
        for (int i = 0; i < 3; i++) {
            pd5 u = u(i);
            int K0 = u.K0();
            if (z) {
                if (K0 == 1 || K0 == 2) {
                    u.m0(0);
                    C(i);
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
        bxb O0 = mk7.w1(this.g1).O0(Long.valueOf(this.y1));
        if (O0 != null) {
            yb ybVar = this.R0;
            if (z) {
                if (!qe2.N(O0) && (tL_chatBannedRights = O0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.c2;
                    if (!(eVar instanceof yv1) || !((yv1) eVar).c5()) {
                        if (z2) {
                            ybVar.setText(fj6.M0(2131749205, null));
                        } else if (z3) {
                            ybVar.setText(fj6.M0(2131749204, null));
                        } else {
                            ybVar.setText(fj6.M0(2131749198, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = O0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (nm.F1(tL_chatBannedRights2)) {
                        if (z2) {
                            ybVar.setText(fj6.M0(2131753896, null));
                        } else if (z3) {
                            ybVar.setText(fj6.M0(2131753922, null));
                        } else {
                            ybVar.setText(fj6.M0(2131753887, null));
                        }
                    } else {
                        if (z2) {
                            ybVar.setText(fj6.a0("AttachPlainRestricted", null, 2131753897, fj6.v(O0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = O0.banned_rights;
                        if (z3) {
                            ybVar.setText(fj6.a0("AttachGifRestricted", null, 2131753923, fj6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            ybVar.setText(fj6.a0("AttachStickersRestricted", null, 2131753888, fj6.v(tL_chatBannedRights3.until_date)));
                        }
                    }
                }
                ybVar.setVisibility(0);
            }
            AnimatorSet animatorSet = this.R2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.R2 = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.R2 = animatorSet2;
            float f2 = 0.0f;
            float f3 = 1.0f;
            if (z) {
                f = ybVar.getAlpha();
            } else {
                f = 1.0f;
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ybVar, View.ALPHA, f, f3);
            if (z) {
                translationY = nm.M(12.0f);
            } else {
                translationY = ybVar.getTranslationY();
                f2 = nm.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(ybVar, View.TRANSLATION_Y, translationY, f2));
            g34 g34Var = this.S2;
            if (g34Var != null) {
                nm.r(g34Var);
            }
            if (z) {
                g34 g34Var2 = new g34(this, z2, z3, (byte) 0);
                this.S2 = g34Var2;
                nm.i3(g34Var2, 3500L);
            }
            this.R2.setDuration(320L);
            this.R2.setInterpolator(i63.h);
            this.R2.start();
        }
    }

    public final void P(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        ImageView imageView = this.H;
        if (imageView != null && !this.r2) {
            Object tag = imageView.getTag();
            if (z) {
                if (tag == null) {
                    return;
                }
            } else if (tag != null) {
                return;
            }
            AnimatorSet animatorSet = this.K;
            Integer num = null;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.K = null;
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
                this.K = animatorSet2;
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
                this.K.setDuration(200L);
                this.K.setInterpolator(i63.g);
                this.K.addListener(new x34(this, z, (byte) 1));
                this.K.start();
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
        k34 k34Var = this.l0;
        if (k34Var != null) {
            int childCount = k34Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = k34Var.getChildAt(i);
                if (childAt instanceof sy2) {
                    ImageReceiver photoImage = ((sy2) childAt).getPhotoImage();
                    if (z) {
                        photoImage.x0 = true;
                        photoImage.u0(false);
                    } else {
                        photoImage.x0 = false;
                        photoImage.v0();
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
            if ((!nm.E && ((eVar = this.c2) == null || !eVar.isInBubbleMode())) || this.Z0) {
                M = view.getHeight();
            } else {
                M = nm.M(1.0f);
            }
            float f2 = f - M;
            int i = (this.t2 > 0.0f ? 1 : (this.t2 == 0.0f ? 0 : -1));
            FrameLayout frameLayout = this.n;
            if (i >= 0) {
                f2 += getMeasuredHeight() - this.t2;
            } else if (frameLayout.getTop() - f2 < 0.0f || !this.z2) {
                f2 = 0.0f;
            }
            float Y1 = (-f2) + nm.Y1(this.G2.e, nm.M(50.0f), -this.s2);
            frameLayout.setTranslationY(Y1);
            if (this.h0) {
                this.r.setTranslationY(Y1);
            }
        }
    }

    public final void S() {
        i34 i34Var;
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
        o24 o24Var;
        int x10;
        int x11;
        int x12;
        int x13;
        int x14;
        int x15;
        boolean z3 = this.y0;
        View view = this.w;
        if (!z3) {
            setBackground(null);
            view.setBackground(null);
        } else if (!nm.E && !this.R1) {
            int i = yle.tf;
            setBackgroundColor(x(i));
            if (this.h0) {
                view.setBackgroundColor(x(i));
            }
        } else {
            Drawable background = getBackground();
            int x16 = x(yle.tf);
            if (background != null && (background != this.I2 || x16 != this.J2)) {
                this.I2 = background;
                this.J2 = x16;
                background.setColorFilter(new PorterDuffColorFilter(x16, PorterDuff.Mode.MULTIPLY));
            }
        }
        b44 b44Var = this.M;
        if (b44Var != null) {
            if (this.y0) {
                b44Var.setBackgroundColor(x(yle.tf));
                this.S.setBackgroundColor(x(yle.wf));
            } else {
                b44Var.setBackground(null);
            }
        }
        y04 y04Var = this.F1;
        if (y04Var != null) {
            y04Var.c.a();
        }
        int i2 = 0;
        while (true) {
            i34Var = this.c0;
            z = this.l2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                i34Var = this.K0;
            } else if (i2 != 1) {
                i34Var = this.s0;
            }
            if (i34Var != null) {
                h54 h54Var = i34Var.d;
                FrameLayout frameLayout = i34Var.n;
                boolean z4 = this.y0;
                View view2 = i34Var.f;
                if (z4) {
                    view2.setBackgroundColor(x(yle.tf));
                } else {
                    view2.setBackground(null);
                }
                i34Var.e.setBackgroundColor(x(yle.wf));
                c6a c6aVar = i34Var.c;
                if (z) {
                    x12 = t(0.4f);
                } else {
                    x12 = x(yle.vf);
                }
                c6aVar.a(x12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    x13 = t(0.06f);
                } else {
                    x13 = x(yle.uf);
                }
                yle.B1(x13, background2);
                frameLayout.invalidate();
                if (z) {
                    x14 = t(0.45f);
                } else {
                    x14 = x(yle.vf);
                }
                h54Var.setHintTextColor(x14);
                if (z) {
                    x15 = t(0.8f);
                } else {
                    x15 = x(yle.A6);
                }
                h54Var.setTextColor(x15);
            }
            i2++;
        }
        Paint paint = this.w1;
        if (paint != null) {
            paint.setColor(x(yle.Mf));
        }
        i44 i44Var = this.T;
        if (i44Var != null) {
            i44Var.setGlowColor(x(yle.tf));
        }
        k34 k34Var = this.H0;
        if (k34Var != null) {
            k34Var.setGlowColor(x(yle.tf));
        }
        p34 p34Var = this.F0;
        if (p34Var != null) {
            p34Var.setIndicatorColor(x(yle.Cf));
            p34Var.setUnderlineColor(x(yle.wf));
            if (this.y0) {
                p34Var.setBackgroundColor(x(yle.tf));
            } else {
                p34Var.setBackground(null);
            }
        }
        e44 e44Var = this.t0;
        if (e44Var != null) {
            e44Var.setIndicatorColor(x(yle.Cf));
            e44Var.setUnderlineColor(x(yle.wf));
            if (this.y0) {
                e44Var.setBackgroundColor(x(yle.tf));
            } else {
                e44Var.setBackground(null);
            }
        }
        if (z) {
            x = t(0.6f);
        } else {
            x = x(yle.Df);
        }
        if (x != this.K2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.K2 = x;
        c7 c7Var = this.y;
        if (c7Var != null) {
            if (z2) {
                c7Var.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
            }
            if (i34Var == null) {
                Drawable background3 = c7Var.getBackground();
                int i3 = yle.tf;
                yle.G1(background3, x(i3), false);
                yle.G1(c7Var.getBackground(), x(i3), true);
            }
        }
        ImageView imageView = this.H;
        if (imageView != null && z2) {
            imageView.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
        }
        ImageView imageView2 = this.I;
        if (imageView2 != null && z2) {
            imageView2.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
        }
        yb ybVar = this.R0;
        if (ybVar != null) {
            if (ybVar.getBackground() instanceof ShapeDrawable) {
                ((ShapeDrawable) ybVar.getBackground()).getPaint().setColor(x(yle.bg));
                ybVar.invalidate();
            }
            ybVar.setTextColor(x(yle.ag));
        }
        a54 a54Var = this.n0;
        if (a54Var != null) {
            c54 c54Var = a54Var.e;
            int i4 = yle.xf;
            int x17 = x(i4);
            if (x17 != this.L2) {
                this.L2 = x17;
                ((ImageView) c54Var.c).setColorFilter(new PorterDuffColorFilter(x17, PorterDuff.Mode.MULTIPLY));
            }
            ((TextView) c54Var.d).setTextColor(x(i4));
            ((RadialProgressView) c54Var.e).setProgressColor(x(yle.b6));
        }
        int x18 = x(yle.xi);
        if (this.h2 == null || x18 != this.M2) {
            this.M2 = x18;
            this.h2 = new PorterDuffColorFilter(x18, PorterDuff.Mode.SRC_IN);
        }
        int i5 = 0;
        while (true) {
            Drawable[] drawableArr = this.b1;
            if (i5 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i5];
            if (z) {
                x10 = t(0.4f);
            } else {
                x10 = x(yle.zf);
            }
            yle.D1(drawable, x10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                x11 = t(0.8f);
            } else {
                x11 = x(yle.Af);
            }
            yle.D1(drawable2, x11, true);
            i5++;
        }
        if (b44Var != null && (o24Var = b44Var.y) != null) {
            o24Var.d();
        }
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr2 = this.c1;
            if (i6 >= drawableArr2.length) {
                break;
            }
            Drawable drawable3 = drawableArr2[i6];
            if (z) {
                x8 = t(0.4f);
            } else {
                x8 = x(yle.yf);
            }
            yle.D1(drawable3, x8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                x9 = t(0.8f);
            } else {
                x9 = x(yle.Af);
            }
            yle.D1(drawable4, x9, true);
            i6++;
        }
        int i7 = 0;
        while (true) {
            Drawable[] drawableArr3 = this.d1;
            if (i7 >= drawableArr3.length) {
                break;
            }
            Drawable drawable5 = drawableArr3[i7];
            if (z) {
                x6 = t(0.4f);
            } else {
                x6 = x(yle.yf);
            }
            yle.D1(drawable5, x6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                x7 = t(0.8f);
            } else {
                x7 = x(yle.Af);
            }
            yle.D1(drawable6, x7, true);
            i7++;
        }
        nle nleVar = this.e2;
        if (nleVar != null) {
            if (z) {
                x4 = t(0.4f);
            } else {
                x4 = x(yle.zf);
            }
            yle.D1(nleVar, x4, false);
            if (z) {
                x5 = t(0.8f);
            } else {
                x5 = x(yle.Af);
            }
            yle.D1(nleVar, x5, true);
        }
        nle nleVar2 = this.f2;
        if (nleVar2 != null) {
            if (z) {
                x2 = t(0.4f);
            } else {
                x2 = x(yle.Cf);
            }
            yle.D1(nleVar2, x2, false);
            if (z) {
                x3 = t(0.8f);
            } else {
                x3 = x(yle.Cf);
            }
            yle.D1(nleVar2, x3, true);
        }
    }

    public final void T() {
        i44 i44Var = this.T;
        if (i44Var != null) {
            for (int i = 0; i < i44Var.getChildCount(); i++) {
                View childAt = i44Var.getChildAt(i);
                if (childAt instanceof n44) {
                    ((n44) childAt).a(true);
                }
            }
        }
    }

    public final void U(int i) {
        int i2;
        if (!this.j0) {
            int i3 = -1;
            if (i != -1) {
                int size = getRecentEmoji().size() + (this.h0 ? 1 : 0);
                g44 g44Var = this.V;
                int i4 = g44Var.c;
                ArrayList arrayList = g44Var.y;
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
                        String[][] strArr = g14.e;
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
                        ArrayList<j44> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                j44 j44Var = (j44) this.u1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = j44Var.b.id;
                                    if (j == j2 && (!j44Var.g || (!j44Var.f && !this.t1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = g14.a;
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
                    this.M.j(i5, true);
                }
            }
        }
    }

    public final void W() {
        boolean z;
        boolean z2;
        int i;
        i54 i54Var;
        int i2;
        boolean z3;
        boolean z4;
        e44 e44Var = this.t0;
        int currentPosition = e44Var.getCurrentPosition();
        int i3 = this.v0;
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
        boolean isEmpty = this.m1.isEmpty();
        e44Var.d(false);
        this.v0 = -2;
        this.w0 = -2;
        this.x0 = -2;
        Drawable[] drawableArr = this.d1;
        if (!isEmpty) {
            this.v0 = 0;
            e44Var.b(0, drawableArr[0]).setContentDescription(fj6.M0(2131745895, null));
            i = 1;
        } else {
            i = 0;
        }
        this.w0 = i;
        e44Var.b(1, drawableArr[1]).setContentDescription(fj6.M0(2131750757, null));
        this.x0 = i + 1;
        Typeface typeface = nm.a;
        int i4 = this.g1;
        ArrayList arrayList = mk7.w1(i4).D3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            kz3 g = oz3.g(str);
            if (g != null) {
                TLRPC.Document W = zz6.e0(i4).W(str);
                String j = mob.j(i5 + 3, "tab");
                int i6 = e44Var.y;
                e44Var.y = i6 + 1;
                pdb pdbVar = (pdb) e44Var.n.get(j);
                if (pdbVar != null) {
                    e44Var.g(j, pdbVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    pdbVar = new pdb(e44Var.getContext(), 2);
                    pdbVar.setFocusable(true);
                    pdbVar.setOnClickListener(new xs8(e44Var, (byte) 19));
                    pdbVar.setExpanded(e44Var.j0);
                    pdbVar.a(e44Var.m0);
                    e44Var.e.addView(pdbVar, i6);
                }
                pdbVar.d = false;
                pdbVar.setTag(2131296463, Integer.valueOf(i6));
                pdbVar.setTag(2131296593, g);
                pdbVar.setTag(2131296587, W);
                if (i6 == e44Var.H) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                pdbVar.setSelected(z4);
                e44Var.h.put(j, pdbVar);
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
        e44Var.h();
        e44Var.q();
        if (z && isEmpty) {
            e44Var.m(this.w0);
            i34 i34Var = this.s0;
            if (i34Var != null && (i54Var = i34Var.r) != null) {
                i54Var.R1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = cif.a;
        if (e44Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    e44Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                e44Var.k(i7 - 1, 0);
            }
        }
    }

    public final void X() {
        a54 a54Var;
        int size = this.m1.size();
        long q = zz6.q(Integer.MAX_VALUE, this.m1);
        ArrayList arrayList = new ArrayList(zz6.e0(this.g1).m0);
        this.m1 = arrayList;
        long q2 = zz6.q(Integer.MAX_VALUE, arrayList);
        if ((this.t0 != null && size == 0 && !this.m1.isEmpty()) || (size != 0 && this.m1.isEmpty())) {
            W();
        }
        if ((size != this.m1.size() || q != q2) && (a54Var = this.r0) != null) {
            a54Var.f();
        }
    }

    public final void Y(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        boolean z4;
        pdb pdbVar;
        boolean z5;
        boolean z6;
        ule uleVar;
        pdb pdbVar2;
        boolean z7;
        boolean z8;
        ArrayList<TLRPC.Document> arrayList;
        boolean z9;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final p34 p34Var = this.F0;
        if (p34Var != null) {
            mme mmeVar = p34Var.e;
            if (p34Var.s != null) {
                return;
            }
            this.J1 = -2;
            this.K1 = -2;
            this.L1 = -2;
            this.M1 = -2;
            int i2 = 0;
            this.i0 = false;
            this.I1 = 0;
            int currentPosition = p34Var.getCurrentPosition();
            final ?? r6 = 1;
            if (getParent() != null && getVisibility() == 0 && (this.C1.size() != 0 || this.D1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            p34Var.d(z2);
            int i3 = this.g1;
            zz6 e0 = zz6.e0(i3);
            SharedPreferences sharedPreferences = mk7.w1(i3).e4;
            ArrayList arrayList3 = this.q1;
            arrayList3.clear();
            ArrayList arrayList4 = e0.w0[0];
            int size = arrayList4.size();
            for (int i4 = 0; i4 < size; i4++) {
                juc jucVar = (juc) arrayList4.get(i4);
                if (!e0.E0(jucVar.set.id, true)) {
                    arrayList3.add(jucVar);
                }
            }
            s54 s54Var = this.J0;
            if (s54Var != null) {
                s54Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.c1;
            ule uleVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((juc) arrayList4.get(0)).set.id)) {
                if (e0.y0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                pdb c = p34Var.c(i, drawableArr[i]);
                c.h.setText(fj6.M0(2131750754, null));
                c.setContentDescription(fj6.M0(2131750756, null));
                int i5 = this.I1;
                this.L1 = i5;
                this.I1 = i5 + 1;
            }
            if (!this.o1.isEmpty()) {
                int i6 = this.I1;
                this.K1 = i6;
                this.I1 = i6 + 1;
                pdb c2 = p34Var.c(1, drawableArr[1]);
                c2.h.setText(fj6.M0(2131750761, null));
                c2.setContentDescription(fj6.M0(2131750764, null));
            }
            if (!this.n1.isEmpty()) {
                int i7 = this.I1;
                this.J1 = i7;
                this.I1 = i7 + 1;
                pdb c3 = p34Var.c(0, drawableArr[0]);
                c3.h.setText(fj6.M0(2131745894, null));
                c3.setContentDescription(fj6.M0(2131745895, null));
            }
            ArrayList arrayList5 = this.h1;
            arrayList5.clear();
            this.l1 = null;
            this.j1 = -1;
            this.i1 = -10;
            ArrayList arrayList6 = this.H2;
            if (arrayList6 == null || z) {
                arrayList6 = new ArrayList(e0.u0(0));
                this.H2 = arrayList6;
            }
            int i8 = 0;
            while (true) {
                juc[] jucVarArr = this.B1;
                if (i8 >= jucVarArr.length) {
                    break;
                }
                juc jucVar2 = jucVarArr[i8];
                long j2 = j;
                if (jucVar2 != null) {
                    TLRPC.TL_messages_stickerSet q0 = e0.q0(jucVar2.set.id);
                    if (q0 != null && (stickerSet = q0.set) != null && !stickerSet.archived) {
                        jucVarArr[i8] = null;
                    } else {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet.set = jucVar2.set;
                        TLRPC.Document document2 = jucVar2.cover;
                        if (document2 != null) {
                            tL_messages_stickerSet.documents.add(document2);
                        } else if (!jucVar2.covers.isEmpty()) {
                            tL_messages_stickerSet.documents.addAll(jucVar2.covers);
                        }
                        if (!tL_messages_stickerSet.documents.isEmpty()) {
                            arrayList5.add(tL_messages_stickerSet);
                        }
                    }
                }
                i8++;
                j = j2;
            }
            long j3 = j;
            ArrayList x0 = mk7.w1(i3).x0(arrayList6);
            for (int i9 = 0; i9 < x0.size(); i9++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) x0.get(i9);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.N1 != null) {
                long j4 = mk7.w1(i3).e4.getLong("group_hide_stickers_" + this.N1.id, -1L);
                bxb O0 = mk7.w1(i3).O0(Long.valueOf(this.N1.id));
                if (O0 != null && this.N1.stickerset != null && qe2.N(O0)) {
                    TLRPC.StickerSet stickerSet3 = this.N1.stickerset;
                    if (stickerSet3 != null) {
                        if (j4 == stickerSet3.id) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        this.k1 = z9;
                    }
                } else {
                    if (j4 != -1) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    this.k1 = z8;
                }
                dxb dxbVar = this.N1;
                TLRPC.StickerSet stickerSet4 = dxbVar.stickerset;
                if (stickerSet4 != null) {
                    TLRPC.TL_messages_stickerSet b0 = e0.b0(stickerSet4);
                    if (b0 != null && (arrayList = b0.documents) != null && !arrayList.isEmpty() && b0.set != null) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet3.documents = b0.documents;
                        tL_messages_stickerSet3.packs = b0.packs;
                        tL_messages_stickerSet3.set = b0.set;
                        if (this.k1) {
                            this.i1 = arrayList5.size();
                            arrayList5.add(tL_messages_stickerSet3);
                        } else {
                            this.i1 = 0;
                            arrayList5.add(0, tL_messages_stickerSet3);
                        }
                        if (!this.N1.can_set_stickers) {
                            tL_messages_stickerSet3 = null;
                        }
                        this.l1 = tL_messages_stickerSet3;
                    }
                } else if (dxbVar.can_set_stickers) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = new TLRPC.TL_messages_stickerSet();
                    if (this.k1) {
                        this.i1 = arrayList5.size();
                        arrayList5.add(tL_messages_stickerSet4);
                    } else {
                        this.i1 = 0;
                        arrayList5.add(0, tL_messages_stickerSet4);
                    }
                }
            }
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                if (i10 == this.i1) {
                    bxb O02 = mk7.w1(i3).O0(Long.valueOf(this.N1.id));
                    if (O02 == null) {
                        arrayList5.remove(i2);
                        i10--;
                    } else {
                        this.i0 = r6;
                        String str = "chat" + O02.id;
                        int i11 = p34Var.y;
                        p34Var.y = i11 + 1;
                        pdb pdbVar3 = (pdb) p34Var.n.get(str);
                        if (pdbVar3 != null) {
                            p34Var.g(str, pdbVar3, i11);
                            pdbVar2 = pdbVar3;
                        } else {
                            pdb pdbVar4 = new pdb(p34Var.getContext(), i2);
                            pdbVar4.setFocusable((boolean) r6);
                            pdbVar4.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b = r6;
                                    p34 p34Var2 = p34Var;
                                    switch (b) {
                                        case 0:
                                            p34Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            p34Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            mmeVar.addView(pdbVar4, i11);
                            pdbVar4.x = r6;
                            sd0 sd0Var = new sd0(uleVar2);
                            sd0Var.s(nm.M(14.0f));
                            sd0Var.o(O02);
                            int i12 = p34Var.a;
                            ?? r3 = pdbVar4.e;
                            r3.setLayerNum(i12);
                            r3.g(O02, sd0Var);
                            r3.setAspectFit(r6);
                            pdbVar4.setExpanded(p34Var.j0);
                            pdbVar4.a(p34Var.m0);
                            pdbVar4.h.setText(O02.title);
                            pdbVar2 = pdbVar4;
                        }
                        pdbVar2.d = r6;
                        pdbVar2.setTag(2131296463, Integer.valueOf(i11));
                        if (i11 == p34Var.H) {
                            z7 = r6;
                        } else {
                            z7 = false;
                        }
                        pdbVar2.setSelected(z7);
                        p34Var.h.put(str, pdbVar2);
                    }
                    z5 = r6;
                    uleVar = null;
                    z4 = 0;
                } else {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = (TLRPC.TL_messages_stickerSet) arrayList5.get(i10);
                    TLRPC.StickerSet stickerSet5 = tL_messages_stickerSet5.set;
                    if (stickerSet5 != null && stickerSet5.thumb_document_id != j3) {
                        for (int i13 = 0; i13 < tL_messages_stickerSet5.documents.size(); i13++) {
                            document = tL_messages_stickerSet5.documents.get(i13);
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
                    Object y = pg4.y(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (y == null || tL_messages_stickerSet5.set.gifs) {
                        y = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i14 = p34Var.y;
                    p34Var.y = i14 + 1;
                    pdb pdbVar5 = (pdb) p34Var.n.get(str2);
                    if (pdbVar5 != null) {
                        p34Var.g(str2, pdbVar5, i14);
                        z4 = false;
                        pdbVar = pdbVar5;
                    } else {
                        z4 = false;
                        pdb pdbVar6 = new pdb(p34Var.getContext(), 0);
                        pdbVar6.setFocusable((boolean) r6);
                        pdbVar6.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b = r6;
                                p34 p34Var2 = p34Var;
                                switch (b) {
                                    case 0:
                                        p34Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        p34Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        pdbVar6.setExpanded(p34Var.j0);
                        pdbVar6.a(p34Var.m0);
                        mmeVar.addView(pdbVar6, i14);
                        pdbVar = pdbVar6;
                    }
                    z5 = r6;
                    pdbVar.e.setLayerNum(p34Var.a);
                    pdbVar.d = z4;
                    pdbVar.setTag(y);
                    pdbVar.setTag(2131296463, Integer.valueOf(i14));
                    pdbVar.setTag(2131296593, tL_messages_stickerSet5);
                    pdbVar.setTag(2131296587, document);
                    if (i14 == p34Var.H) {
                        z6 = z5;
                    } else {
                        z6 = z4;
                    }
                    pdbVar.setSelected(z6);
                    p34Var.h.put(str2, pdbVar);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    uleVar = null;
                    sb.append(fj6.M0(2131754752, null));
                    pdbVar.setContentDescription(sb.toString());
                }
                i10++;
                uleVar2 = uleVar;
                i2 = z4;
                r6 = z5;
            }
            p34Var.h();
            p34Var.q();
            if (currentPosition != 0) {
                p34Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Z() {
        boolean z;
        int i;
        p8a p8aVar = this.G0;
        p34 p34Var = this.F0;
        if (p34Var != null && p8aVar == null && this.x1 != null) {
            p34Var.setTranslationY(this.x1.o() * (-nm.M(50.0f)));
        }
        if (p8aVar == null) {
            return;
        }
        if (getVisibility() == 0 && this.O0 && this.x1.o() != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        p8aVar.setVisibility(i);
        if (z) {
            Rect rect = this.A2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.B0, rect, null);
            float o = this.x1.o() * nm.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.b2 = false;
            }
            p8aVar.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - p8aVar.getTop()) - p34Var.getExpandedOffset()) - o;
            if (p8aVar.getTranslationY() != translationY) {
                p8aVar.setTranslationY(translationY);
                p8aVar.invalidate();
            }
        }
        if (this.b2 && z && this.T0) {
            p34Var.i(true, this.a2);
            return;
        }
        this.b2 = false;
        p34Var.i(false, this.a2);
    }

    @Override
    public final void a(int i) {
        setBottomInset(i);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u54.a0():void");
    }

    @Override
    public final void c(float f) {
        this.t2 = f;
        R();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || oz3.h(str)) {
                oz3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    oz3.t();
                    this.V.F(false);
                }
                oz3.s();
                if (!this.g2) {
                    ArrayList arrayList = this.D2;
                    if (arrayList == null) {
                        this.D2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = oz3.i;
                        if (i < arrayList2.size()) {
                            if (!((String) arrayList2.get(i)).startsWith("animated_")) {
                                this.D2.add((String) arrayList2.get(i));
                            }
                            i++;
                        } else {
                            this.E2 = this.D2.size();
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
        ubf ubfVar;
        TLRPC.StickerSet stickerSet;
        int i3 = ex7.z0;
        g44 g44Var = this.V;
        b34 b34Var = this.T2;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.C0 != null) {
                    Y(((Boolean) objArr[1]).booleanValue());
                    a0();
                    B();
                    l();
                }
            } else if (((Integer) objArr[0]).intValue() == 5) {
                if (((Boolean) objArr[1]).booleanValue()) {
                    nm.r(b34Var);
                    nm.i3(b34Var, 100L);
                    return;
                }
                g44Var.F(false);
            }
        } else if (i == ex7.w3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            dxb dxbVar = this.N1;
            if (dxbVar != null && dxbVar.id == longValue && booleanValue) {
                g44Var.F(true);
            }
        } else if (i == ex7.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == ex7.B0) {
            a0();
            l58 l58Var = this.x;
            if (l58Var != null) {
                int childCount = l58Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    l58Var.getChildAt(i4).invalidate();
                }
            }
            Y(false);
        } else if (i == ex7.C0) {
            if (g44Var != null) {
                g44Var.F(false);
            }
        } else {
            int i5 = ex7.D0;
            v44 v44Var = this.W;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    p54 p54Var = this.D0;
                    if (p54Var != null && p54Var.d == longValue2 && p54Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        p54Var.f = tL_messages_stickerSet.documents;
                        p54Var.f();
                    }
                    if (v44Var != null && v44Var.d == longValue2 && v44Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        v44Var.f = tL_messages_stickerSet.documents;
                        v44Var.f();
                    }
                }
                dxb dxbVar2 = this.N1;
                if (dxbVar2 != null && (stickerSet = dxbVar2.stickerset) != null && stickerSet.id == longValue2) {
                    Y(false);
                }
                HashMap hashMap = this.v1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((ubf) hashMap.get(l)) != null && tL_messages_stickerSet != null && (ubfVar = (ubf) hashMap.remove(l)) != null) {
                    ubfVar.a(tL_messages_stickerSet);
                }
                nm.r(b34Var);
                nm.i3(b34Var, 100L);
                return;
            }
            int i6 = ex7.r4;
            i44 i44Var = this.T;
            if (i == i6) {
                k34 k34Var = this.H0;
                if (k34Var != null) {
                    int childCount2 = k34Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = k34Var.getChildAt(i7);
                        if ((childAt instanceof odb) || (childAt instanceof qcb)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (i44Var != null) {
                    i44Var.invalidate();
                    int childCount3 = i44Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = i44Var.getChildAt(i8);
                        if (childAt2 instanceof e54) {
                            childAt2.invalidate();
                        }
                    }
                }
                y04 y04Var = this.F1;
                if (y04Var != null) {
                    y04Var.c.invalidate();
                }
                e44 e44Var = this.t0;
                if (e44Var != null) {
                    mme mmeVar = e44Var.e;
                    int childCount4 = mmeVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        mmeVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == ex7.M2) {
                if (i44Var != null && this.h0) {
                    if ((this.c0.c.k == 2 || i44Var.getAdapter() == v44Var) && !TextUtils.isEmpty(v44Var.w)) {
                        v44Var.E(v44Var.w, true);
                    }
                }
            } else if (i == ex7.o5) {
                if (g44Var != null) {
                    g44Var.F(false);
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
            if (this.n.getVisibility() != 8 && !this.y0 && this.A0) {
                canvas.drawColor(so2.p(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float T0 = nm.T0(this.s2);
            if (T0 > 0.0f) {
                int q1 = yle.q1(T0, x(yle.tf));
                int i = this.C2;
                GradientDrawable gradientDrawable = this.B2;
                if (i != q1) {
                    gradientDrawable.setColors(new int[]{q1, yle.q1(0.66f, q1), so2.p(q1, 0)});
                    this.C2 = q1;
                }
                gradientDrawable.setBounds(0, getMeasuredHeight() - this.s2, getMeasuredWidth(), getMeasuredHeight());
                gradientDrawable.draw(canvas);
            }
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(int i, int i2, boolean z) {
        if (i == 2 || v(i).N(0) == null) {
            return;
        }
        y34 y34Var = new y34(getContext(), i2);
        y34Var.a = !z ? 1 : 0;
        u(i).v0(y34Var);
    }

    public final void g(boolean z) {
        if (z) {
            X();
            return;
        }
        int size = this.n1.size();
        int size2 = this.o1.size();
        int i = this.g1;
        this.n1 = zz6.e0(i).k0(0, true);
        this.o1 = zz6.e0(i).k0(2, false);
        if (t9f.h(i).p()) {
            this.p1 = zz6.e0(i).k0(7, false);
        } else {
            this.p1 = new ArrayList();
        }
        for (int i2 = 0; i2 < this.o1.size(); i2++) {
            TLRPC.Document document = (TLRPC.Document) this.o1.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < this.n1.size()) {
                    TLRPC.Document document2 = (TLRPC.Document) this.n1.get(i3);
                    if (document2.dc_id == document.dc_id && document2.id == document.id) {
                        this.n1.remove(i3);
                        break;
                    }
                    i3++;
                }
            }
        }
        if (mk7.w1(i).R3()) {
            int i4 = 0;
            while (i4 < this.o1.size()) {
                if (dc7.k4((TLRPC.Document) this.o1.get(i4))) {
                    this.o1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.n1.size()) {
                if (dc7.k4((TLRPC.Document) this.n1.get(i5))) {
                    this.n1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.n1.size() || size2 != this.o1.size()) {
            Y(false);
        }
        m54 m54Var = this.C0;
        if (m54Var != null) {
            m54Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.E1;
    }

    public ArrayList<j44> getEmojipacks() {
        ArrayList<j44> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u1;
            if (i < arrayList2.size()) {
                j44 j44Var = (j44) arrayList2.get(i);
                boolean z = j44Var.g;
                ArrayList arrayList3 = this.t1;
                if ((!z && (j44Var.f || arrayList3.contains(Long.valueOf(j44Var.b.id)))) || (j44Var.g && !j44Var.f && !arrayList3.contains(Long.valueOf(j44Var.b.id)))) {
                    arrayList.add(j44Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.g2) {
            return oz3.i;
        }
        if (this.D2 == null) {
            this.D2 = new ArrayList();
        }
        if (oz3.i.size() != this.E2) {
            this.D2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = oz3.i;
                if (i >= arrayList.size()) {
                    break;
                }
                if (!((String) arrayList.get(i)).startsWith("animated_")) {
                    this.D2.add((String) arrayList.get(i));
                }
                i++;
            }
            this.E2 = this.D2.size();
        }
        return this.D2;
    }

    public float getStickersExpandOffset() {
        p34 p34Var = this.F0;
        if (p34Var == null) {
            return 0.0f;
        }
        return p34Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        w44 w44Var = this.x1;
        fo0 fo0Var = this.b;
        i44 i44Var = this.T;
        i34 i34Var = this.c0;
        if (w44Var != null && w44Var.y()) {
            ci9 N = i44Var.N(0);
            if (N == null) {
                i34Var.e(true, !z);
            } else {
                if (N.a.getTop() < i44Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i34Var.e(z2, !z);
            }
            M(false, !z);
            i34Var.setTranslationY(fo0Var.e * nm.M(15.0f));
        } else if (i34Var != null && i44Var != null) {
            ci9 N2 = i44Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            i34Var.setTranslationY((fo0Var.e * nm.M(15.0f)) + i);
            i34Var.e(false, !z);
            i(Math.round(this.M.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.V0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        ci9 N = this.T.N(0);
        int M = nm.M(38.0f) + i;
        if (M > 0 && (N == null || N.a.getBottom() < M)) {
            z = true;
        }
        M(z, !this.O1);
    }

    public final void j(int i, View view) {
        i44 i44Var;
        ci9 N;
        int i2;
        b44 b44Var = this.M;
        int[] iArr = this.U0;
        if (view == null) {
            iArr[1] = 0;
            b44Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.j0) {
            w44 w44Var = this.x1;
            if (w44Var == null || !w44Var.y()) {
                if (i > 0 && (i44Var = this.T) != null && i44Var.getVisibility() == 0 && (N = i44Var.N(0)) != null) {
                    int top = N.a.getTop();
                    if (this.h0) {
                        i2 = this.f1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= i44Var.getPaddingTop()) {
                        return;
                    }
                }
                int i3 = iArr[1] - i;
                iArr[1] = i3;
                if (i3 > 0) {
                    iArr[1] = 0;
                } else if (i3 < (-nm.M(108.0f))) {
                    iArr[1] = -nm.M(108.0f);
                }
                b44Var.setTranslationY(Math.max(-nm.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        b54 b54Var;
        int M0;
        k34 k34Var = this.l0;
        if (k34Var != null && (k34Var.getAdapter() instanceof a54)) {
            a54 a54Var = (a54) k34Var.getAdapter();
            if (!a54Var.s && a54Var.h == 0 && !a54Var.y.isEmpty() && (M0 = (b54Var = this.m0).M0()) != -1 && M0 > b54Var.A() - 5) {
                String str = a54Var.x;
                String str2 = a54Var.r;
                boolean z2 = a54Var.w;
                a54Var.F(str, str2, true, z2, z2);
            }
        }
        w44 w44Var = this.x1;
        i34 i34Var = this.s0;
        if (w44Var != null && w44Var.y()) {
            boolean z3 = false;
            ci9 N = k34Var.N(0);
            if (N == null) {
                i34Var.e(true, !z);
                return;
            }
            if (N.a.getTop() < k34Var.getPaddingTop()) {
                z3 = true;
            }
            i34Var.e(z3, !z);
        } else if (i34Var != null && k34Var != null) {
            i34Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        p34 p34Var = this.F0;
        if (p34Var != null && (K0 = this.I0.K0()) != -1) {
            int i = this.K1;
            if (i <= 0 && (i = this.J1) <= 0) {
                i = this.I1;
            }
            p34Var.k(this.C0.F(K0), i);
        }
    }

    public final void m(int i) {
        int K0;
        int i2;
        int K02;
        if (i == 0) {
            if (!this.N0 && (K02 = this.I0.K0()) != -1 && this.H0 != null) {
                int i3 = this.K1;
                if (i3 <= 0 && (i3 = this.J1) <= 0) {
                    i3 = this.I1;
                }
                this.F0.k(this.C0.F(K02), i3);
            }
        } else if (i == 2) {
            gh9 adapter = this.l0.getAdapter();
            a54 a54Var = this.r0;
            if (adapter == a54Var && a54Var.M >= 0 && this.w0 >= 0 && this.v0 >= 0 && (K0 = this.m0.K0()) != -1) {
                if (K0 >= a54Var.M) {
                    i2 = this.w0;
                } else {
                    i2 = this.v0;
                }
                this.t0.k(i2, 0);
            }
        }
    }

    public final void n(boolean z) {
        int i;
        w44 w44Var = this.x1;
        fo0 fo0Var = this.a;
        k34 k34Var = this.H0;
        boolean z2 = false;
        i34 i34Var = this.K0;
        if (w44Var != null && w44Var.y()) {
            ci9 N = k34Var.N(0);
            if (N == null) {
                i34Var.e(true, !z);
            } else {
                if (N.a.getTop() < k34Var.getPaddingTop()) {
                    z2 = true;
                }
                i34Var.e(z2, !z);
            }
            i34Var.setTranslationY(fo0Var.e * nm.M(15.0f));
        } else if (i34Var != null && k34Var != null) {
            ci9 N2 = k34Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            i34Var.setTranslationY((fo0Var.e * nm.M(15.0f)) + i);
            i34Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        ci9 N;
        if (i == 1) {
            j(i2, this.T);
            return;
        }
        w44 w44Var = this.x1;
        if ((w44Var == null || !w44Var.y()) && !this.N0) {
            ch9 v = v(i);
            if (i2 > 0 && v != null && v.getVisibility() == 0 && (N = v.N(0)) != null && N.a.getTop() + this.f1 >= v.getPaddingTop()) {
                return;
            }
            int[] iArr = this.U0;
            int i3 = iArr[i] - i2;
            iArr[i] = i3;
            if (i3 > 0) {
                iArr[i] = 0;
            } else if (i3 < (-nm.M(288.0f))) {
                iArr[i] = -nm.M(288.0f);
            }
            if (i == 0) {
                Z();
            } else {
                w(i).setTranslationY(Math.max(-nm.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zia ziaVar = this.O2;
        if (ziaVar != null) {
            ziaVar.a();
            this.O2 = null;
        }
        zia ziaVar2 = (zia) new fw0(ex7.f(this.g1), this).b;
        ziaVar2.d(ex7.r4);
        ziaVar2.b(ex7.M2);
        ziaVar2.b(ex7.w3);
        this.O2 = ziaVar2;
        if (this.C0 != null) {
            ziaVar2.b(ex7.z0);
            ziaVar2.b(ex7.Z0);
            ziaVar2.b(ex7.B0);
            ziaVar2.b(ex7.D0);
            ziaVar2.b(ex7.o5);
            nm.h3(new b34(this, (byte) 2));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        y04 y04Var = this.F1;
        if (y04Var != null && y04Var.isShowing()) {
            y04Var.dismiss();
        }
        oy2 e = oy2.e();
        if (e.l == this.j2) {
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
        if (this.S1 != i5) {
            this.S1 = i5;
            B();
        }
        super.onLayout(z, i, i2, i3, i4);
        R();
        Z();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.O1 = true;
        boolean z = nm.E;
        View view = this.w;
        boolean z2 = this.h0;
        if (!z && !this.R1) {
            if (this.P1 != 0) {
                if (!this.N2) {
                    setOutlineProvider(null);
                    setClipToOutline(false);
                    setElevation(0.0f);
                }
                if (this.y0) {
                    int i3 = yle.tf;
                    setBackgroundColor(x(i3));
                    if (z2) {
                        view.setBackgroundColor(x(i3));
                    }
                }
                this.P1 = 0;
            }
        } else if (this.P1 != 1) {
            if (!this.N2) {
                setOutlineProvider(this.Q1);
                setClipToOutline(true);
                setElevation(nm.M(2.0f));
            }
            setBackgroundResource(2131232770);
            Drawable background = getBackground();
            int i4 = yle.tf;
            background.setColorFilter(new PorterDuffColorFilter(x(i4), PorterDuff.Mode.MULTIPLY));
            if (z2 && this.y0) {
                view.setBackgroundColor(x(i4));
            }
            this.P1 = 1;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
        this.O1 = false;
        setTranslationY(getTranslationY());
    }

    public final void p() {
        HashMap hashMap = oz3.a;
        mk7.f1().edit().putBoolean("filled_default", true).commit();
        oz3.h.clear();
        oz3.i.clear();
        oz3.s();
        this.V.F(false);
    }

    public final void q(long j, boolean z) {
        i34 i34Var;
        xb6 xb6Var;
        View view;
        ch9 ch9Var;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet q0;
        m54 m54Var;
        int E;
        AnimatorSet animatorSet = this.Q0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (q0 = zz6.e0(this.g1).q0(j)) != null && (E = (m54Var = this.C0).E(q0)) >= 0 && E < m54Var.b()) {
            E(E, nm.M(48.0f));
        }
        int i4 = 0;
        a54 a54Var = this.n0;
        if (a54Var != null) {
            a54Var.O = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            ch9 ch9Var2 = this.H0;
            ch9 ch9Var3 = this.l0;
            i34 i34Var2 = this.s0;
            ch9 ch9Var4 = this.T;
            if (i5 == 0) {
                i34Var = this.c0;
                xb6Var = this.U;
                view = this.M;
                ch9Var = ch9Var4;
            } else if (i5 == 1) {
                xb6Var = this.m0;
                view = this.t0;
                ch9Var = ch9Var3;
                i34Var = i34Var2;
            } else {
                i34Var = this.K0;
                xb6Var = this.I0;
                view = this.F0;
                ch9Var = ch9Var2;
            }
            if (i34Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                i54 i54Var = i34Var.r;
                int i7 = i3;
                i34Var.d.setText("");
                if (i54Var != null) {
                    i54Var.R1(null);
                    i54Var.P1();
                }
                int i8 = this.f1;
                if (i5 == currentItem && z) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.Q0 = animatorSet2;
                    Property property = View.TRANSLATION_Y;
                    if (view != null && i5 != 1) {
                        float[] fArr = new float[1];
                        fArr[i6] = 0.0f;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                        float[] fArr2 = new float[1];
                        fArr2[i6] = nm.M(36.0f);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ch9Var, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = nm.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(i34Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = nm.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ch9Var, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.Q0.setDuration(200L);
                    this.Q0.setInterpolator(i63.h);
                    this.Q0.addListener(new i8(this, xb6Var, ch9Var, (byte) 7));
                    this.Q0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (i34Var != i34Var2) {
                        i34Var.setTranslationY(nm.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (ch9Var == ch9Var2) {
                        i2 = i6;
                        ch9Var.setPadding(i2, nm.M(36.0f), i2, nm.M(44.0f) + this.s2);
                    } else {
                        i2 = i6;
                        if (ch9Var == ch9Var3) {
                            ch9Var.setPadding(i2, nm.M(40.0f), i2, nm.M(44.0f) + this.s2);
                        } else {
                            if (ch9Var == ch9Var4) {
                                ch9Var.setPadding(nm.M(5.0f), nm.M(36.0f), nm.M(5.0f), nm.M(44.0f) + this.s2);
                            }
                            i2 = 0;
                        }
                    }
                    xb6Var.g1(i2, i2);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        int i9 = i4;
        if (!z) {
            this.x1.h(i9);
        }
    }

    public final void r(boolean z) {
        q(-1L, z);
    }

    @Override
    public final void requestLayout() {
        if (this.O1) {
            return;
        }
        super.requestLayout();
    }

    public final void s(boolean z) {
        m54 m54Var;
        boolean z2 = this.V2;
        this.V2 = z;
        if (z2 && !z) {
            int i = this.E1;
            if (i == 0) {
                g44 g44Var = this.V;
                if (g44Var != null) {
                    g44Var.F(false);
                }
            } else if (i == 1) {
                a54 a54Var = this.r0;
                if (a54Var != null) {
                    a54Var.f();
                }
            } else if (i == 2 && (m54Var = this.C0) != null) {
                m54Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(kn0 kn0Var) {
        ule uleVar = this.d2;
        View view = this.y;
        if (view != null) {
            in0 c = kn0Var.c(view, null, false);
            c.q(awg.e(uleVar));
            c.s(nm.M(18.0f));
            c.r(nm.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.I;
        if (view2 != null) {
            in0 c2 = kn0Var.c(view2, null, false);
            c2.q(awg.e(uleVar));
            c2.s(nm.M(18.0f));
            c2.r(nm.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            in0 c3 = kn0Var.c(view3, null, false);
            c3.q(awg.e(uleVar));
            c3.s(nm.M(18.0f));
            c3.r(nm.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.H;
        if (view4 != null) {
            in0 c4 = kn0Var.c(view4, null, false);
            c4.q(awg.e(uleVar));
            c4.s(nm.M(18.0f));
            c4.r(nm.M(6.0f));
            view4.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.s2 != i) {
            this.s2 = i;
            f(i, this.O);
            f(i, this.Q);
            f(nm.M(44.0f) + i, this.T);
            f(nm.M(44.0f) + i, this.H0);
            f(nm.M(44.0f) + i, this.l0);
            FrameLayout frameLayout = this.s;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-i);
            }
            R();
            invalidate();
        }
    }

    public void setChatInfo(dxb dxbVar) {
        this.N1 = dxbVar;
        Y(false);
    }

    public void setDelegate(w44 w44Var) {
        this.x1 = w44Var;
    }

    public void setDragListener(d44 d44Var) {
        this.S0 = d44Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        i34 i34Var = this.K0;
        if (i34Var != null) {
            i34Var.d.setEnabled(z);
        }
        i34 i34Var2 = this.s0;
        if (i34Var2 != null) {
            i34Var2.d.setEnabled(z);
        }
        i34 i34Var3 = this.c0;
        if (i34Var3 != null) {
            i34Var3.d.setEnabled(z);
        }
    }

    public void setForseMultiwindowLayout(boolean z) {
        this.R1 = z;
    }

    public void setShouldDrawBackground(boolean z) {
        if (this.y0 != z) {
            this.y0 = z;
            updateColors();
        }
    }

    public void setShowing(boolean z) {
        this.T0 = z;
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
                oz3.t();
                this.V.F(false);
                zia ziaVar = this.P2;
                int i2 = this.g1;
                if (ziaVar == null) {
                    ziaVar = (zia) new fw0(ex7.f(i2), this).b;
                    ziaVar.b(ex7.z0);
                    this.P2 = ziaVar;
                }
                if (this.C0 != null) {
                    if (!this.Q2) {
                        this.Q2 = true;
                        ziaVar.b(ex7.Z0);
                    }
                    Y(false);
                    B();
                }
                g(true);
                g(false);
                zz6.e0(i2).Z0(true, true, false, 0);
                zz6.e0(i2).Z0(false, true, false, 0);
                zz6.e0(i2).Z0(false, true, false, 2);
            }
            t34 t34Var = this.X0;
            if (t34Var != null) {
                t34Var.a();
            }
        }
    }

    public final int t(float f) {
        return so2.p(yle.u0(yle.Fl, this.d2), (int) (f * 255.0f));
    }

    public final pd5 u(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.m0;
                }
                ej6.j(mob.j(i, "Unexpected argument: "));
                return null;
            }
            return this.U;
        }
        return this.I0;
    }

    @Override
    public final void updateColors() {
        try {
            S();
            a75 a75Var = this.o2;
            if (a75Var != null) {
                a75Var.a(x(yle.X5));
            }
            l58 l58Var = this.x;
            if (l58Var != null) {
                l58Var.setIndicatorColor(so2.p(x(yle.Af), 20));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final ch9 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.l0;
                }
                ej6.j(mob.j(i, "Unexpected argument: "));
                return null;
            }
            return this.T;
        }
        return this.H0;
    }

    public final HorizontalScrollView w(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.t0;
                }
                ej6.j(mob.j(i, "Unexpected argument: "));
                return null;
            }
            return this.M;
        }
        return this.F0;
    }

    public final int x(int i) {
        ule uleVar = this.d2;
        if (uleVar != null) {
            return uleVar.h(i);
        }
        return yle.v0(null, i, false);
    }

    public final void y() {
        i34 i34Var = this.K0;
        if (i34Var != null) {
            i34Var.a();
        }
        i34 i34Var2 = this.s0;
        if (i34Var2 != null) {
            i34Var2.a();
        }
        i34 i34Var3 = this.c0;
        if (i34Var3 != null) {
            i34Var3.a();
        }
    }

    public final void z() {
        zia ziaVar = this.O2;
        if (ziaVar != null) {
            ziaVar.a();
            this.O2 = null;
        }
        zia ziaVar2 = this.P2;
        if (ziaVar2 != null) {
            ziaVar2.a();
            this.P2 = null;
            this.Q2 = false;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void V(float f, int i) {
    }
}
