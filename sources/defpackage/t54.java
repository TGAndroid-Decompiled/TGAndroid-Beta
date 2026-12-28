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
public class t54 extends FrameLayout implements tie, kc4, uv7, tv5 {
    public static final int W2 = 0;
    public boolean A0;
    public boolean A1;
    public final Rect A2;
    public final k7 B0;
    public final rrc[] B1;
    public final GradientDrawable B2;
    public final l54 C0;
    public final LongSparseArray C1;
    public int C2;
    public final o54 D0;
    public final LongSparseArray D1;
    public ArrayList D2;
    public final d34 E0;
    public int E1;
    public int E2;
    public final o34 F0;
    public final x04 F1;
    public long F2;
    public final u6a G0;
    public final int G1;
    public final fo0 G2;
    public final ImageView H;
    public final j34 H0;
    public final int[] H1;
    public ArrayList H2;
    public final ImageView I;
    public final m34 I0;
    public int I1;
    public Drawable I2;
    public AnimatorSet J;
    public r54 J0;
    public int J1;
    public int J2;
    public AnimatorSet K;
    public final h34 K0;
    public int K1;
    public int K2;
    public float L;
    public final ut4 L0;
    public int L1;
    public int L2;
    public final a44 M;
    public boolean M0;
    public int M1;
    public int M2;
    public final i34 N;
    public boolean N0;
    public vub N1;
    public boolean N2;
    public final u6a O;
    public boolean O0;
    public boolean O1;
    public fha O2;
    public final st4 P;
    public final o44 P0;
    public int P1;
    public fha P2;
    public final u6a Q;
    public AnimatorSet Q0;
    public final av9 Q1;
    public boolean Q2;
    public final st4 R;
    public final yb R0;
    public boolean R1;
    public AnimatorSet R2;
    public final View S;
    public c44 S0;
    public int S1;
    public f34 S2;
    public final h44 T;
    public boolean T0;
    public boolean T1;
    public final a34 T2;
    public final m34 U;
    public final int[] U0;
    public boolean U1;
    public boolean U2;
    public final f44 V;
    public final ObjectAnimator[] V0;
    public d54 V1;
    public boolean V2;
    public final u44 W;
    public boolean W0;
    public float W1;
    public s34 X0;
    public float X1;
    public boolean Y0;
    public float Y1;
    public boolean Z0;
    public float Z1;
    public final fo0 a;
    public r54 a0;
    public String[] a1;
    public float a2;
    public final fo0 b;
    public final ut4 b0;
    public final Drawable[] b1;
    public boolean b2;
    public int c;
    public final h34 c0;
    public final Drawable[] c1;
    public final e c2;
    public final ArrayList d;
    public AnimatorSet d0;
    public final Drawable[] d1;
    public final wie d2;
    public final ArrayList e;
    public final m27 e0;
    public final String[] e1;
    public final pie e2;
    public boolean f;
    public final m27 f0;
    public final int f1;
    public final pie f2;
    public boolean g0;
    public final int g1;
    public final boolean g2;
    public final p34 h;
    public final boolean h0;
    public final ArrayList h1;
    public PorterDuffColorFilter h2;
    public boolean i0;
    public int i1;
    public final qu3 i2;
    public boolean j0;
    public int j1;
    public final v34 j2;
    public final i34 k0;
    public boolean k1;
    public boolean k2;
    public final j34 l0;
    public TLRPC.TL_messages_stickerSet l1;
    public final boolean l2;
    public final a54 m0;
    public ArrayList m1;
    public final iu3 m2;
    public final FrameLayout n;
    public final z44 n0;
    public ArrayList n1;
    public final cd0 n2;
    public final c54 o0;
    public ArrayList o1;
    public final z65 o2;
    public final HashMap p0;
    public ArrayList p1;
    public final c65 p2;
    public final d34 q0;
    public final ArrayList q1;
    public boolean q2;
    public final FrameLayout r;
    public final z44 r0;
    public final ArrayList r1;
    public boolean r2;
    public final FrameLayout s;
    public final h34 s0;
    public final ArrayList s1;
    public int s2;
    public final d44 t0;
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
    public final s38 x;
    public int x0;
    public v44 x1;
    public long x2;
    public final c7 y;
    public boolean y0;
    public long y1;
    public boolean y2;
    public boolean z0;
    public boolean z1;
    public boolean z2;

    public t54(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, vub vubVar, ViewGroup viewGroup, boolean z5, final wie wieVar, boolean z6, boolean z7) {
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
        i34 i34Var;
        c65 c65Var;
        boolean z8;
        boolean z9;
        Field field;
        f44 f44Var;
        boolean z10;
        boolean z11;
        kn0 kn0Var;
        int i;
        h63 h63Var = h63.h;
        this.a = new fo0(0, this, h63Var, 320L, false);
        this.b = new fo0(1, this, h63Var, 320L, false);
        this.c = 2;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = new ArrayList();
        this.g0 = true;
        this.o0 = new c54(this);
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
        int i2 = b6f.w0;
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
        this.B1 = new rrc[10];
        this.C1 = new LongSparseArray();
        this.D1 = new LongSparseArray();
        this.H1 = new int[2];
        this.J1 = -2;
        this.K1 = -2;
        this.L1 = -2;
        this.M1 = -2;
        this.P1 = -1;
        this.i2 = new qu3(this, (byte) 4);
        this.j2 = new v34(this);
        this.k2 = true;
        c65 c65Var2 = new c65();
        this.p2 = c65Var2;
        this.t2 = -1.0f;
        this.v2 = -1;
        this.w2 = -1;
        this.x2 = -1L;
        this.y2 = false;
        this.z2 = true;
        this.A2 = new Rect();
        this.B2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.G2 = new fo0(0, new z24(this, (byte) 0), h63Var, 380L, true);
        this.T2 = new a34(this, (byte) 0);
        this.U2 = false;
        this.y0 = z5;
        this.c2 = eVar;
        this.g2 = z;
        this.d2 = wieVar;
        this.l2 = z7;
        z65 z65Var = new z65();
        this.o2 = z65Var;
        z65Var.a(x(aje.X5));
        if (z6) {
            s(true);
        }
        ro2.p(x(aje.Fl), 30);
        int M = nm.M(50.0f);
        this.f1 = M;
        this.h0 = z4;
        if (z7) {
            x = t(0.4f);
            x2 = t(0.8f);
        } else {
            x = x(aje.Df);
            x2 = x(aje.Af);
        }
        pie T = aje.T(context, 2131232775, x, x2);
        if (z7) {
            x3 = t(0.4f);
            x4 = t(0.8f);
        } else {
            x3 = x(aje.Df);
            x4 = x(aje.Af);
        }
        pie T2 = aje.T(context, 2131232772, x3, x4);
        if (z7) {
            x5 = t(0.4f);
            x6 = t(0.8f);
        } else {
            x5 = x(aje.Df);
            x6 = x(aje.Af);
        }
        this.b1 = new Drawable[]{T, T2, aje.T(context, 2131232776, x5, x6)};
        if (z7) {
            x7 = t(0.4f);
            x8 = t(0.8f);
        } else {
            x7 = x(aje.yf);
            x8 = x(aje.Af);
        }
        pie T3 = aje.T(context, 2131232140, x7, x8);
        if (z7) {
            x9 = t(0.4f);
            x10 = t(0.8f);
        } else {
            x9 = x(aje.yf);
            x10 = x(aje.Af);
        }
        pie T4 = aje.T(context, 2131231070, x9, x10);
        if (z7) {
            x11 = t(0.4f);
            x12 = t(0.8f);
        } else {
            x11 = x(aje.yf);
            x12 = x(aje.Af);
        }
        pie T5 = aje.T(context, 2131231073, x11, x12);
        if (z7) {
            x13 = t(0.4f);
            x14 = t(0.8f);
        } else {
            x13 = x(aje.yf);
            x14 = x(aje.Af);
        }
        pie T6 = aje.T(context, 2131231071, x13, x14);
        this.e2 = T6;
        int i3 = aje.Cf;
        pie T7 = aje.T(context, 2131231072, x(i3), x(i3));
        this.f2 = T7;
        this.c1 = new Drawable[]{T3, T4, T5, new LayerDrawable(new Drawable[]{T6, T7})};
        if (z7) {
            x15 = t(0.4f);
            x16 = t(0.8f);
        } else {
            x15 = x(aje.yf);
            x16 = x(aje.Af);
        }
        pie T8 = aje.T(context, 2131232140, x15, x16);
        if (z7) {
            x17 = t(0.4f);
            x18 = t(0.8f);
        } else {
            x17 = x(aje.yf);
            x18 = x(aje.Af);
        }
        this.d1 = new Drawable[]{T8, aje.T(context, 2131232802, x17, x18)};
        this.e1 = new String[]{ki6.M0(2131751118, null), ki6.M0(2131751117, null), ki6.M0(2131751116, null), ki6.M0(2131751115, null), ki6.M0(2131751114, null), ki6.M0(2131751113, null), ki6.M0(2131751112, null), ki6.M0(2131751111, null)};
        this.N1 = vubVar;
        Paint paint = new Paint(1);
        this.w1 = paint;
        paint.setColor(x(aje.Mf));
        hk hkVar = xef.a;
        this.Q1 = new av9(nm.M(6.0f));
        i34 i34Var2 = new i34(this, context, (byte) 1);
        this.N = i34Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = i34Var2;
        arrayList.add(obj);
        if (z) {
            sy6.e0(i2).E(5);
            sy6.e0(i2).z();
            this.h2 = new PorterDuffColorFilter(x(aje.xi), PorterDuff.Mode.SRC_IN);
        }
        h44 h44Var = new h44(this, context);
        this.T = h44Var;
        c65Var2.b(h44Var);
        qe3 qe3Var = new qe3();
        qe3Var.c = (short) 220;
        qe3Var.e = (short) 220;
        qe3Var.f = (short) 160;
        qe3Var.g = (short) 160;
        qe3Var.i = h63.g;
        h44Var.setItemAnimator(qe3Var);
        h44Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final t54 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                t54 t54Var = this.b;
                switch (b) {
                    case 0:
                        my2 e = my2.e();
                        h44 h44Var2 = t54Var.T;
                        t54Var.getMeasuredHeight();
                        return e.i(motionEvent, h44Var2, null, t54Var.j2, wieVar);
                    case 1:
                        return my2.e().i(motionEvent, t54Var.l0, t54Var.q0, t54Var.j2, wieVar);
                    default:
                        my2 e2 = my2.e();
                        j34 j34Var = t54Var.H0;
                        t54Var.getMeasuredHeight();
                        return e2.i(motionEvent, j34Var, t54Var.E0, t54Var.j2, wieVar);
                }
            }
        });
        h44Var.setOnItemLongClickListener(new z24(this, (byte) 1));
        h44Var.setInstantClick(true);
        m34 m34Var = new m34(this, (byte) 1);
        this.U = m34Var;
        h44Var.setLayoutManager(m34Var);
        h44Var.setTopGlowOffset(nm.M(38.0f));
        h44Var.setBottomGlowOffset(nm.M(36.0f));
        h44Var.setPadding(nm.M(5.0f), nm.M(36.0f), nm.M(5.0f), nm.M(44.0f));
        int i4 = aje.tf;
        cke.l(h44Var, 21, i4, wieVar);
        h44Var.setItemSelectorColorProvider(new as3((byte) 13));
        h44Var.setClipToPadding(false);
        m34Var.O = new ts0(this, (byte) 6);
        f44 f44Var2 = new f44(this);
        this.V = f44Var2;
        h44Var.setAdapter(f44Var2);
        h44Var.i(new k34(this, (byte) 1));
        this.W = new u44(this, context);
        i34Var2.addView(h44Var, nqh.c(-1.0f, -1));
        m27 m27Var = new m27(h44Var, m34Var);
        this.f0 = m27Var;
        m27Var.i = new xz3(this, (byte) 1);
        h44Var.setOnScrollListener(new z34(this));
        a44 a44Var = new a44(this, context, wieVar, z, eVar != null ? new a34(this, (byte) 1) : null, z7);
        this.M = a44Var;
        if (z4) {
            h34 h34Var = new h34(this, context, (byte) 0);
            this.c0 = h34Var;
            i34Var = i34Var2;
            i34Var.addView(h34Var, new FrameLayout.LayoutParams(-1, nm.i1() + M));
            h34Var.d.setOnFocusChangeListener(new cx3(this, (byte) 2));
            ut4 ut4Var = new ut4(context, wieVar);
            this.b0 = ut4Var;
            ut4Var.setVisibility(8);
            ut4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final t54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    h34 h34Var2;
                    byte b = r2;
                    t54 t54Var = this.b;
                    switch (b) {
                        case 0:
                            u44 u44Var = t54Var.W;
                            p44 p44Var = u44Var.c;
                            int childCount = p44Var.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                ((tt4) p44Var.getChildAt(i5)).a(false, true);
                            }
                            u44Var.d = 0L;
                            u44Var.J.b.a(false, true);
                            u44Var.f();
                            return;
                        case 1:
                            o54 o54Var = t54Var.D0;
                            p44 p44Var2 = o54Var.c;
                            int childCount2 = p44Var2.getChildCount();
                            for (int i6 = 0; i6 < childCount2; i6++) {
                                ((tt4) p44Var2.getChildAt(i6)).a(false, true);
                            }
                            o54Var.d = 0L;
                            o54Var.U.a.a(false, true);
                            o54Var.f();
                            return;
                        case 2:
                            v44 v44Var = t54Var.x1;
                            if (v44Var != null) {
                                v44Var.u();
                                return;
                            }
                            return;
                        default:
                            int currentItem = t54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                h34Var2 = t54Var.c0;
                            } else if (currentItem == 1) {
                                h34Var2 = t54Var.s0;
                            } else {
                                h34Var2 = t54Var.K0;
                            }
                            if (h34Var2 != null) {
                                g54 g54Var = h34Var2.d;
                                g54Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                g54Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                g54Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            i34Var.addView(ut4Var, new FrameLayout.LayoutParams(-1, M));
        } else {
            i34Var = i34Var2;
        }
        if (Color.alpha(x(i4)) >= 255) {
            cke.h(i4, wieVar, a44Var);
        }
        f44Var2.G(true);
        a44Var.p(getEmojipacks());
        i34Var.addView(a44Var, nqh.c(36.0f, -1));
        View view = new View(context);
        this.S = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i5 = aje.wf;
        cke.h(i5, wieVar, view);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.i1(), 51);
        layoutParams.topMargin = nm.M(36.0f);
        i34Var.addView(view, layoutParams);
        st4 st4Var = new st4(context, wieVar);
        this.P = st4Var;
        u6a u6aVar = new u6a(context, wieVar, (byte) 17);
        this.O = u6aVar;
        u6aVar.setVisibility(8);
        u6aVar.addView(st4Var, nqh.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        i34Var.addView(u6aVar, nqh.e(-1, -2, 80));
        if (z2) {
            a3a a3aVar = a3a.b;
            if (z3) {
                i34 i34Var3 = new i34(this, context, (byte) 0);
                this.k0 = i34Var3;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = i34Var3;
                arrayList.add(obj2);
                j34 j34Var = new j34(this, context, (byte) 0);
                this.l0 = j34Var;
                c65Var2.b(j34Var);
                j34Var.setClipToPadding(false);
                a54 a54Var = new a54(this);
                this.m0 = a54Var;
                j34Var.setLayoutManager(a54Var);
                j34Var.i(new k34(this, (byte) 0));
                j34Var.setPadding(0, M, 0, nm.M(44.0f) + this.s2);
                ((fua) j34Var.getItemAnimator()).m = false;
                z44 z44Var = new z44(this, context, true, Integer.MAX_VALUE);
                this.r0 = z44Var;
                j34Var.setAdapter(z44Var);
                this.n0 = new z44(this, context, false, 0);
                j34Var.setOnScrollListener(new s54(this, 2));
                j34Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final t54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        t54 t54Var = this.b;
                        switch (b) {
                            case 0:
                                my2 e = my2.e();
                                h44 h44Var2 = t54Var.T;
                                t54Var.getMeasuredHeight();
                                return e.i(motionEvent, h44Var2, null, t54Var.j2, wieVar);
                            case 1:
                                return my2.e().i(motionEvent, t54Var.l0, t54Var.q0, t54Var.j2, wieVar);
                            default:
                                my2 e2 = my2.e();
                                j34 j34Var2 = t54Var.H0;
                                t54Var.getMeasuredHeight();
                                return e2.i(motionEvent, j34Var2, t54Var.E0, t54Var.j2, wieVar);
                        }
                    }
                });
                ?? r8 = new ye9(this) {
                    public final t54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void f(int i6, View view2) {
                        int i7;
                        String str;
                        byte b = r2;
                        t54 t54Var = this.b;
                        switch (b) {
                            case 0:
                                j34 j34Var2 = t54Var.l0;
                                z44 z44Var2 = t54Var.n0;
                                z44 z44Var3 = t54Var.r0;
                                if (t54Var.x1 != null) {
                                    z44Var3.getClass();
                                    ArrayList arrayList2 = z44Var3.y;
                                    if (j34Var2.getAdapter() == z44Var3) {
                                        if (i6 >= 0) {
                                            int i8 = z44Var3.L;
                                            if (i6 < i8) {
                                                t54Var.x1.t(view2, t54Var.m1.get(i6), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i8 > 0) {
                                                i7 = (i6 - i8) - 1;
                                            } else {
                                                i7 = i6;
                                            }
                                            if (i7 >= 0 && i7 < arrayList2.size()) {
                                                t54Var.x1.t(view2, arrayList2.get(i7), null, z44Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (j34Var2.getAdapter() == z44Var2 && i6 >= 0 && i6 < z44Var2.y.size()) {
                                        t54Var.x1.t(view2, z44Var2.y.get(i6), z44Var2.x, z44Var2.n, true, 0, 0);
                                        t54Var.W();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                of9 adapter = t54Var.H0.getAdapter();
                                o54 o54Var = t54Var.D0;
                                if (adapter == o54Var) {
                                    str = o54Var.R;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof xab) {
                                    xab xabVar = (xab) view2;
                                    if (xabVar.getSticker() != null && xa7.j4(xabVar.getSticker()) && !b6f.h(j5.a(t54Var.g1).a).p()) {
                                        my2.e().n(xabVar);
                                        return;
                                    }
                                    my2.e().k();
                                    if (!xabVar.r) {
                                        xabVar.r = true;
                                        xabVar.n = 0.5f;
                                        xabVar.y = 0L;
                                        wab wabVar = xabVar.a;
                                        wabVar.setAlpha(0.5f * xabVar.L);
                                        wabVar.invalidate();
                                        xabVar.s = System.currentTimeMillis();
                                        xabVar.invalidate();
                                        t54Var.x1.w(xabVar, xabVar.getSticker(), str2, xabVar.getParentObject(), xabVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.q0 = r8;
                j34Var.setOnItemClickListener((ye9) r8);
                i34Var3.addView(j34Var, nqh.c(-1.0f, -1));
                h34 h34Var2 = new h34(this, context, (byte) 1);
                this.s0 = h34Var2;
                i34Var3.addView(h34Var2, new FrameLayout.LayoutParams(-1, nm.i1() + M));
                d44 d44Var = new d44(this, context, wieVar);
                this.t0 = d44Var;
                d44Var.setType(a3aVar);
                d44Var.setUnderlineHeight(nm.i1());
                i = i3;
                d44Var.setIndicatorColor(x(i));
                d44Var.setUnderlineColor(x(i5));
                cke.h(i4, wieVar, d44Var);
                V();
                d44Var.setDelegate(new z24(this, (byte) 2));
                z44Var.F("", "", true, true, true);
            } else {
                i = i3;
            }
            k7 k7Var = new k7(this, context, z5);
            this.B0 = k7Var;
            sy6.e0(i2).E(0);
            sy6.e0(i2).A();
            j34 j34Var2 = new j34(this, context, (byte) 1);
            this.H0 = j34Var2;
            c65Var2.b(j34Var2);
            m34 m34Var2 = new m34(this, (byte) 0);
            this.I0 = m34Var2;
            j34Var2.setLayoutManager(m34Var2);
            m34Var2.O = new n34(this);
            c65Var = c65Var2;
            j34Var2.setPadding(0, nm.M(36.0f), 0, nm.M(44.0f));
            j34Var2.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = k7Var;
            arrayList.add(obj3);
            this.D0 = new o54(this, context);
            l54 l54Var = new l54(this, context);
            this.C0 = l54Var;
            j34Var2.setAdapter(l54Var);
            j34Var2.setOnTouchListener(new View.OnTouchListener(this) {
                public final t54 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    t54 t54Var = this.b;
                    switch (b) {
                        case 0:
                            my2 e = my2.e();
                            h44 h44Var2 = t54Var.T;
                            t54Var.getMeasuredHeight();
                            return e.i(motionEvent, h44Var2, null, t54Var.j2, wieVar);
                        case 1:
                            return my2.e().i(motionEvent, t54Var.l0, t54Var.q0, t54Var.j2, wieVar);
                        default:
                            my2 e2 = my2.e();
                            j34 j34Var22 = t54Var.H0;
                            t54Var.getMeasuredHeight();
                            return e2.i(motionEvent, j34Var22, t54Var.E0, t54Var.j2, wieVar);
                    }
                }
            });
            ?? r4 = new ye9(this) {
                public final t54 b;

                {
                    this.b = this;
                }

                @Override
                public final void f(int i6, View view2) {
                    int i7;
                    String str;
                    byte b = r2;
                    t54 t54Var = this.b;
                    switch (b) {
                        case 0:
                            j34 j34Var22 = t54Var.l0;
                            z44 z44Var2 = t54Var.n0;
                            z44 z44Var3 = t54Var.r0;
                            if (t54Var.x1 != null) {
                                z44Var3.getClass();
                                ArrayList arrayList2 = z44Var3.y;
                                if (j34Var22.getAdapter() == z44Var3) {
                                    if (i6 >= 0) {
                                        int i8 = z44Var3.L;
                                        if (i6 < i8) {
                                            t54Var.x1.t(view2, t54Var.m1.get(i6), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i8 > 0) {
                                            i7 = (i6 - i8) - 1;
                                        } else {
                                            i7 = i6;
                                        }
                                        if (i7 >= 0 && i7 < arrayList2.size()) {
                                            t54Var.x1.t(view2, arrayList2.get(i7), null, z44Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (j34Var22.getAdapter() == z44Var2 && i6 >= 0 && i6 < z44Var2.y.size()) {
                                    t54Var.x1.t(view2, z44Var2.y.get(i6), z44Var2.x, z44Var2.n, true, 0, 0);
                                    t54Var.W();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            of9 adapter = t54Var.H0.getAdapter();
                            o54 o54Var = t54Var.D0;
                            if (adapter == o54Var) {
                                str = o54Var.R;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof xab) {
                                xab xabVar = (xab) view2;
                                if (xabVar.getSticker() != null && xa7.j4(xabVar.getSticker()) && !b6f.h(j5.a(t54Var.g1).a).p()) {
                                    my2.e().n(xabVar);
                                    return;
                                }
                                my2.e().k();
                                if (!xabVar.r) {
                                    xabVar.r = true;
                                    xabVar.n = 0.5f;
                                    xabVar.y = 0L;
                                    wab wabVar = xabVar.a;
                                    wabVar.setAlpha(0.5f * xabVar.L);
                                    wabVar.invalidate();
                                    xabVar.s = System.currentTimeMillis();
                                    xabVar.invalidate();
                                    t54Var.x1.w(xabVar, xabVar.getSticker(), str2, xabVar.getParentObject(), xabVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.E0 = r4;
            j34Var2.setOnItemClickListener((ye9) r4);
            cke.l(j34Var2, 21, i4, wieVar);
            k7Var.addView(j34Var2);
            this.e0 = new m27(j34Var2, m34Var2);
            h34 h34Var3 = new h34(this, context, (byte) 2);
            this.K0 = h34Var3;
            k7Var.addView(h34Var3, new FrameLayout.LayoutParams(-1, nm.i1() + M));
            ut4 ut4Var2 = new ut4(context, wieVar);
            this.L0 = ut4Var2;
            ut4Var2.setVisibility(8);
            ut4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final t54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    h34 h34Var22;
                    byte b = r2;
                    t54 t54Var = this.b;
                    switch (b) {
                        case 0:
                            u44 u44Var = t54Var.W;
                            p44 p44Var = u44Var.c;
                            int childCount = p44Var.getChildCount();
                            for (int i52 = 0; i52 < childCount; i52++) {
                                ((tt4) p44Var.getChildAt(i52)).a(false, true);
                            }
                            u44Var.d = 0L;
                            u44Var.J.b.a(false, true);
                            u44Var.f();
                            return;
                        case 1:
                            o54 o54Var = t54Var.D0;
                            p44 p44Var2 = o54Var.c;
                            int childCount2 = p44Var2.getChildCount();
                            for (int i6 = 0; i6 < childCount2; i6++) {
                                ((tt4) p44Var2.getChildAt(i6)).a(false, true);
                            }
                            o54Var.d = 0L;
                            o54Var.U.a.a(false, true);
                            o54Var.f();
                            return;
                        case 2:
                            v44 v44Var = t54Var.x1;
                            if (v44Var != null) {
                                v44Var.u();
                                return;
                            }
                            return;
                        default:
                            int currentItem = t54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                h34Var22 = t54Var.c0;
                            } else if (currentItem == 1) {
                                h34Var22 = t54Var.s0;
                            } else {
                                h34Var22 = t54Var.K0;
                            }
                            if (h34Var22 != null) {
                                g54 g54Var = h34Var22.d;
                                g54Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                g54Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                g54Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            k7Var.addView(ut4Var2, new FrameLayout.LayoutParams(-1, M));
            z8 = z5;
            z9 = true;
            o34 o34Var = new o34(this, context, wieVar, eVar, z8);
            this.F0 = o34Var;
            o34Var.setDragEnabled(true);
            o34Var.setWillNotDraw(false);
            o34Var.setType(a3aVar);
            o34Var.setUnderlineHeight(j34Var2.canScrollVertically(-1) ? nm.i1() : 0);
            o34Var.setIndicatorColor(x(i));
            o34Var.setUnderlineColor(x(i5));
            if (viewGroup != null && z8) {
                u6a u6aVar2 = new u6a(this, context);
                this.G0 = u6aVar2;
                u6aVar2.addView(o34Var, nqh.e(-1, 36, 51));
                viewGroup.addView(u6aVar2, nqh.c(-2.0f, -1));
            } else {
                k7Var.addView(o34Var, nqh.e(-1, 36, 51));
            }
            X(true);
            o34Var.setDelegate(new z24(this, (byte) 3));
            j34Var2.setOnScrollListener(new s54(this, 0));
            st4 st4Var2 = new st4(context, wieVar);
            this.R = st4Var2;
            u6a u6aVar3 = new u6a(context, wieVar, (byte) 17);
            this.Q = u6aVar3;
            u6aVar3.setVisibility(8);
            u6aVar3.addView(st4Var2, nqh.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            k7Var.addView(u6aVar3, nqh.e(-1, -2, 80));
        } else {
            c65Var = c65Var2;
            z8 = z5;
            z9 = true;
        }
        this.e.clear();
        this.e.addAll(this.d);
        p34 p34Var = new p34(this, context);
        this.h = p34Var;
        c65 c65Var3 = c65Var;
        p34Var.b(new v55(c65Var3, p34Var));
        p34Var.setOverScrollMode(2);
        o44 o44Var = new o44(this);
        this.P0 = o44Var;
        p34Var.setAdapter(o44Var);
        c7 c7Var = new c7((byte) 2, context, this);
        this.y = c7Var;
        c7Var.setHapticFeedbackEnabled(z9);
        c7Var.setImageResource(2131232771);
        int t = z7 ? t(0.6f) : x(aje.Df);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        c7Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        c7Var.setScaleType(scaleType);
        c7Var.setContentDescription(ki6.M0(2131754916, null));
        c7Var.setFocusable(z9);
        c7Var.setOnClickListener(new q34((byte) 0));
        cxh.a(c7Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, nqh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (nm.i1() / nm.p) + 40.0f));
        } else {
            addView(frameLayout, nqh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        addView(frameLayout2, nqh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n = frameLayout3;
        View view2 = new View(context);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, nm.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, nqh.e(-1, 48, 80));
            frameLayout3.addView(c7Var, nqh.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context);
                this.H = imageView;
                imageView.setImageResource(2131232774);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(aje.Df), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(ki6.M0(2131745051, null));
                cxh.a(imageView);
                frameLayout3.addView(imageView, nqh.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final t54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        h34 h34Var22;
                        byte b = r2;
                        t54 t54Var = this.b;
                        switch (b) {
                            case 0:
                                u44 u44Var = t54Var.W;
                                p44 p44Var = u44Var.c;
                                int childCount = p44Var.getChildCount();
                                for (int i52 = 0; i52 < childCount; i52++) {
                                    ((tt4) p44Var.getChildAt(i52)).a(false, true);
                                }
                                u44Var.d = 0L;
                                u44Var.J.b.a(false, true);
                                u44Var.f();
                                return;
                            case 1:
                                o54 o54Var = t54Var.D0;
                                p44 p44Var2 = o54Var.c;
                                int childCount2 = p44Var2.getChildCount();
                                for (int i6 = 0; i6 < childCount2; i6++) {
                                    ((tt4) p44Var2.getChildAt(i6)).a(false, true);
                                }
                                o54Var.d = 0L;
                                o54Var.U.a.a(false, true);
                                o54Var.f();
                                return;
                            case 2:
                                v44 v44Var = t54Var.x1;
                                if (v44Var != null) {
                                    v44Var.u();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = t54Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    h34Var22 = t54Var.c0;
                                } else if (currentItem == 1) {
                                    h34Var22 = t54Var.s0;
                                } else {
                                    h34Var22 = t54Var.K0;
                                }
                                if (h34Var22 != null) {
                                    g54 g54Var = h34Var22.d;
                                    g54Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    g54Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    g54Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            s38 s38Var = new s38(context, wieVar);
            this.x = s38Var;
            s38Var.setViewPager(p34Var);
            s38Var.setShouldExpand(false);
            s38Var.setIndicatorHeight(nm.M(3.0f));
            s38Var.setIndicatorColor(ro2.p(x(aje.Af), 20));
            s38Var.setUnderlineHeight(0);
            s38Var.setTabPaddingLeftRight(nm.M(11.0f));
            s38Var.setPadding(nm.M(4.0f), nm.M(11.0f), nm.M(4.0f), nm.M(11.0f));
            frameLayout3.addView(s38Var, nqh.e(-2, 48, 81));
            s38Var.setOnPageChangeListener(new r34(this, z8));
            ImageView imageView2 = new ImageView(context);
            this.I = imageView2;
            imageView2.setImageResource(2131232773);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(aje.Df), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(ki6.M0(2131745398, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, nqh.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final t54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    h34 h34Var22;
                    byte b = r2;
                    t54 t54Var = this.b;
                    switch (b) {
                        case 0:
                            u44 u44Var = t54Var.W;
                            p44 p44Var = u44Var.c;
                            int childCount = p44Var.getChildCount();
                            for (int i52 = 0; i52 < childCount; i52++) {
                                ((tt4) p44Var.getChildAt(i52)).a(false, true);
                            }
                            u44Var.d = 0L;
                            u44Var.J.b.a(false, true);
                            u44Var.f();
                            return;
                        case 1:
                            o54 o54Var = t54Var.D0;
                            p44 p44Var2 = o54Var.c;
                            int childCount2 = p44Var2.getChildCount();
                            for (int i6 = 0; i6 < childCount2; i6++) {
                                ((tt4) p44Var2.getChildAt(i6)).a(false, true);
                            }
                            o54Var.d = 0L;
                            o54Var.U.a.a(false, true);
                            o54Var.f();
                            return;
                        case 2:
                            v44 v44Var = t54Var.x1;
                            if (v44Var != null) {
                                v44Var.u();
                                return;
                            }
                            return;
                        default:
                            int currentItem = t54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                h34Var22 = t54Var.c0;
                            } else if (currentItem == 1) {
                                h34Var22 = t54Var.s0;
                            } else {
                                h34Var22 = t54Var.K0;
                            }
                            if (h34Var22 != null) {
                                g54 g54Var = h34Var22.d;
                                g54Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                g54Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                g54Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, nqh.d(56, 48.0f, (ki6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            wu9 g0 = aje.g0(nm.M(56.0f), x(i4), x(i4));
            cxh.a(c7Var);
            c7Var.setPadding(0, 0, nm.M(2.0f), 0);
            c7Var.setBackground(g0);
            c7Var.setContentDescription(ki6.M0(2131754916, null));
            c7Var.setFocusable(true);
            frameLayout3.addView(c7Var, nqh.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(p34Var, 0, nqh.e(-1, -1, 51));
        yb ybVar = new yb(context, (byte) 22);
        this.R0 = ybVar;
        int M2 = nm.M(6.0f);
        int i6 = aje.bg;
        ShapeDrawable Z = aje.Z(M2, x(i6));
        yje M3 = cke.M(i6);
        ybVar.setBackground(Z);
        cke.j(ybVar, Z, M3, null, wieVar);
        cke.X(ybVar, aje.ag, wieVar);
        ybVar.setPadding(nm.M(12.0f), nm.M(7.0f), nm.M(12.0f), nm.M(7.0f));
        char c = 16;
        ybVar.setGravity(16);
        ybVar.setTextSize(1, 14.0f);
        int i7 = 4;
        ybVar.setVisibility(4);
        addView(ybVar, nqh.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.G1 = nm.M(nm.S1() ? 40.0f : 32.0f);
        Field field2 = x04.f;
        x04 x04Var = new x04(new w04(context, wieVar));
        Field field3 = x04.f;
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
            x04.f = field3;
        }
        if (field3 != null) {
            try {
                x04Var.a = (ViewTreeObserver.OnScrollChangedListener) field3.get(x04Var);
                x04.f.set(x04Var, x04.g);
            } catch (Exception unused3) {
                x04Var.a = null;
            }
        }
        this.F1 = x04Var;
        x04Var.c.setOnSelectionUpdateListener(new fa2(this, (byte) 24));
        this.E1 = gj7.f1().getInt("selected_page", 0);
        HashMap hashMap = nz3.h;
        if (!nz3.k) {
            nz3.k = true;
            SharedPreferences f1 = gj7.f1();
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
                    nz3.s();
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
                        String[] strArr2 = nz3.o;
                        if (i11 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i11], Integer.valueOf(strArr2.length - i11));
                        i11++;
                    }
                    f1.edit().putBoolean("filled_default", true).commit();
                    nz3.s();
                }
                nz3.t();
            } catch (Exception e) {
                tg4.g(e, true);
            }
            try {
                String string3 = f1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        nz3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z11 = true;
                tg4.g(e2, true);
                f44Var = f44Var2;
                z10 = false;
            }
        }
        f44Var = f44Var2;
        z10 = false;
        z11 = true;
        f44Var.F(z10);
        H(z11, z2, z3, z10);
        if (Build.VERSION.SDK_INT >= 31) {
            iu3 iu3Var = new iu3(z10);
            this.m2 = iu3Var;
            c65Var3.a(iu3Var);
            d75 d75Var = new d75(null);
            d75Var.f = z65Var;
            d75Var.d = iu3Var;
            d75Var.e = -2;
            kn0Var = new kn0(d75Var, d75Var, d75Var);
            kn0Var.k = true;
            int M4 = nm.M(crh.e(262144) ? 8.0f : 48.0f);
            kn0Var.d = M4;
            kn0Var.e = M4;
            kn0Var.j = c65Var3;
        } else {
            kn0Var = new kn0(z65Var, z65Var, z65Var);
            kn0Var.j = c65Var3;
            this.m2 = null;
        }
        this.n2 = new cd0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(kn0Var);
        c65Var3.i(this);
        c65Var3.a = new z24(this, (byte) 4);
    }

    public static String b(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (lt2.c(str) != null) {
            if (lt2.c(str) == null) {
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
        if (nz3.b(str)) {
            str = du2.n(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = du2.n(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = du2.n(3, 0, str);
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
        h54 h54Var;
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
        p34 p34Var = this.h;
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
                if (p34Var.getCurrentItem() != 2) {
                    p34Var.x(2, false);
                }
                o34 o34Var = this.F0;
                if (o34Var != null) {
                    this.W0 = true;
                    int i3 = this.K1;
                    if (i3 >= 0) {
                        o34Var.m(i3);
                    } else {
                        int i4 = this.J1;
                        if (i4 >= 0) {
                            o34Var.m(i4);
                        } else {
                            o34Var.m(this.I1);
                        }
                    }
                    this.W0 = false;
                    this.I0.g1(0, 0);
                }
            } else if (i2 == 2) {
                K(false, false);
                P(false, false);
                if (p34Var.getCurrentItem() != 1) {
                    p34Var.x(1, false);
                }
                d44 d44Var = this.t0;
                if (d44Var != null) {
                    d44Var.m(0);
                }
                h34 h34Var = this.s0;
                if (h34Var != null && (h54Var = h34Var.r) != null) {
                    h54Var.R1(null);
                }
            }
        } else {
            K(true, false);
            P(false, false);
            if (p34Var.getCurrentItem() != 0) {
                p34Var.x(0, !z);
            }
            if (z2) {
                nm.i3(new a34(this, (byte) 3), 350L);
            }
        }
        L(true);
    }

    public final void B() {
        l54 l54Var = this.C0;
        if (l54Var != null) {
            l54Var.f();
        }
        o54 o54Var = this.D0;
        if (o54Var != null) {
            o54Var.f();
        }
        if (my2.e().E) {
            my2.e().b();
        }
        my2.e().k();
    }

    public final void C(int i) {
        v44 v44Var = this.x1;
        if ((v44Var != null && v44Var.y()) || i == 0) {
            return;
        }
        HorizontalScrollView w = w(i);
        this.U0[i] = 0;
        w.setTranslationY(0.0f);
    }

    public final void D(int i, int i2) {
        m34 m34Var = this.U;
        View m = m34Var.m(i);
        int K0 = m34Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > m34Var.J * 9.0f) || !fna.c()) {
            if (m34Var.K0() < i) {
                i3 = 0;
            }
            m27 m27Var = this.f0;
            m27Var.b = i3;
            m27Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        yz3 yz3Var = new yz3((byte) 1, this.T.getContext(), this);
        yz3Var.a = i;
        yz3Var.p = i2;
        m34Var.v0(yz3Var);
    }

    public final void E(int i, int i2) {
        m34 m34Var = this.I0;
        View m = m34Var.m(i);
        int K0 = m34Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (m34Var.K0() < i) {
                i3 = 0;
            }
            m27 m27Var = this.e0;
            m27Var.b = i3;
            m27Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        this.H0.E0(i);
    }

    public final void F(d54 d54Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        v44 v44Var;
        u41 u41Var;
        if (d54Var != null) {
            if (d54Var.getSpan() != null) {
                if (this.x1 != null) {
                    long j = d54Var.getSpan().documentId;
                    TLRPC.Document document = d54Var.getSpan().document;
                    i44 i44Var = d54Var.e;
                    if (i44Var != null && i44Var.i) {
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
                            i44 i44Var2 = (i44) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = i44Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) i44Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) i44Var2.c.get(i2);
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
                        str4 = xa7.V(document);
                    } else {
                        str4 = null;
                    }
                    if (!xa7.z3(document) && !b6f.h(i3).p() && (((v44Var = this.x1) == null || !v44Var.g()) && !this.Y0 && !z)) {
                        L(false);
                        e eVar = this.c2;
                        if (eVar != null) {
                            u41Var = u41.b0(eVar);
                        } else {
                            u41Var = new u41(this.r, this.d2);
                        }
                        if (!this.k2 && eVar != null) {
                            u41Var.K(2131624202, nm.X2(ki6.M0(2131743312, null)), ki6.M0(2131747382, null), new a34(this, (byte) 5)).j();
                        } else {
                            u41Var.r(document, nm.X2(ki6.M0(2131743313, null)), ki6.M0(2131746599, null), new a34(this, (byte) 4)).j();
                        }
                        this.k2 = !this.k2;
                        return;
                    }
                    this.F2 = SystemClock.elapsedRealtime();
                    L(true);
                    d("animated_" + j);
                    this.x1.v(j, document, str4, d54Var.b);
                    return;
                }
                return;
            }
            this.F2 = SystemClock.elapsedRealtime();
            L(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) d54Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!d54Var.b && (str3 = (String) nz3.j.get(str2)) != null) {
                    str2 = b(str2, str3);
                }
                d(str2);
                v44 v44Var2 = this.x1;
                if (v44Var2 != null) {
                    v44Var2.k(nz3.c(str2));
                    return;
                }
                return;
            }
            v44 v44Var3 = this.x1;
            if (v44Var3 != null) {
                v44Var3.k(nz3.c(str));
            }
        }
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            h34 h34Var = this.K0;
            h34Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            h34Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            ut4 ut4Var = this.L0;
            ut4Var.setAlpha(f4);
            ut4Var.setTranslationY((-nm.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            ut4Var.setVisibility(i5);
            u6a u6aVar = this.Q;
            u6aVar.setAlpha(f4);
            u6aVar.setTranslationY(nm.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            u6aVar.setVisibility(i6);
            R();
            this.B0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            h34 h34Var2 = this.c0;
            h34Var2.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            h34Var2.setVisibility(i2);
            float f6 = 1.0f - f5;
            ut4 ut4Var2 = this.b0;
            ut4Var2.setAlpha(f6);
            ut4Var2.setTranslationY((-nm.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            ut4Var2.setVisibility(i3);
            u6a u6aVar2 = this.O;
            u6aVar2.setAlpha(f6);
            u6aVar2.setTranslationY(nm.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            u6aVar2.setVisibility(i6);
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
            if (((p54) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((p54) arrayList2.get(i));
            }
            if (((p54) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((p54) arrayList2.get(i));
            }
            if (((p54) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((p54) arrayList2.get(i));
            }
            i++;
        }
        s38 s38Var = this.x;
        if (s38Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            nm.Y3(s38Var, z5, 1.0f, true, z4);
        }
        p34 p34Var = this.h;
        if (p34Var != null) {
            p34Var.setAdapter(null);
            p34Var.setAdapter(this.P0);
            if (s38Var != null) {
                s38Var.setViewPager(p34Var);
            }
        }
    }

    public final void I(final st4 st4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        o54 o54Var;
        u44 u44Var;
        if (stickerSet != null) {
            if (!z || (u44Var = this.W) == null || u44Var.d == stickerSet.id) {
                if (!z && (o54Var = this.D0) != null && o54Var.d != stickerSet.id) {
                    return;
                }
                final boolean E0 = sy6.e0(this.g1).E0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (E0) {
                    if (z3) {
                        G = ki6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = ki6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = ki6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = ki6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = ki6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = ki6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                st4Var.i(G, z2, true);
                st4Var.p0.a(!E0, z2);
                st4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        t54 t54Var = t54.this;
                        sy6 e0 = sy6.e0(t54Var.g1);
                        Context context = t54Var.getContext();
                        if (E0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = t54Var.c2;
                        FrameLayout frameLayout = t54Var.s;
                        st4 st4Var2 = st4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        e0.k2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new qea(t54Var, st4Var2, tLObject2, stickerSet2, document2, z6), false);
                        t54Var.I(st4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void J(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        s38 s38Var = this.x;
        if (s38Var != null) {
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
            LinearLayout linearLayout = s38Var.d;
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
                p34 p34Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && p34Var.getCurrentItem() != 0) {
                        K(true, true);
                        P(false, true);
                        p34Var.x(0, false);
                    }
                } else if (i2 != 0 && p34Var.getCurrentItem() != 1) {
                    K(false, true);
                    P(false, true);
                    p34Var.x(1, false);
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
                this.J.setInterpolator(h63.g);
                this.J.addListener(new w34(this, z, (byte) 0));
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
        v44 v44Var = this.x1;
        if (v44Var != null && v44Var.y()) {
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
            this.d0.setInterpolator(h63.g);
            this.d0.addListener(new ch2(this, (byte) 21));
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
            nd5 u = u(i);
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
        tub O0 = gj7.w1(this.g1).O0(Long.valueOf(this.y1));
        if (O0 != null) {
            yb ybVar = this.R0;
            if (z) {
                if (!pe2.N(O0) && (tL_chatBannedRights = O0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.c2;
                    if (!(eVar instanceof yv1) || !((yv1) eVar).c5()) {
                        if (z2) {
                            ybVar.setText(ki6.M0(2131749205, null));
                        } else if (z3) {
                            ybVar.setText(ki6.M0(2131749204, null));
                        } else {
                            ybVar.setText(ki6.M0(2131749198, null));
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
                            ybVar.setText(ki6.M0(2131753896, null));
                        } else if (z3) {
                            ybVar.setText(ki6.M0(2131753922, null));
                        } else {
                            ybVar.setText(ki6.M0(2131753887, null));
                        }
                    } else {
                        if (z2) {
                            ybVar.setText(ki6.a0("AttachPlainRestricted", null, 2131753897, ki6.v(O0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = O0.banned_rights;
                        if (z3) {
                            ybVar.setText(ki6.a0("AttachGifRestricted", null, 2131753923, ki6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            ybVar.setText(ki6.a0("AttachStickersRestricted", null, 2131753888, ki6.v(tL_chatBannedRights3.until_date)));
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
            f34 f34Var = this.S2;
            if (f34Var != null) {
                nm.r(f34Var);
            }
            if (z) {
                f34 f34Var2 = new f34(this, z2, z3, (byte) 0);
                this.S2 = f34Var2;
                nm.i3(f34Var2, 3500L);
            }
            this.R2.setDuration(320L);
            this.R2.setInterpolator(h63.h);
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
                this.K.setInterpolator(h63.g);
                this.K.addListener(new w34(this, z, (byte) 1));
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
        j34 j34Var = this.l0;
        if (j34Var != null) {
            int childCount = j34Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = j34Var.getChildAt(i);
                if (childAt instanceof qy2) {
                    ImageReceiver photoImage = ((qy2) childAt).getPhotoImage();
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
        n24 n24Var;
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
            int i = aje.tf;
            setBackgroundColor(x(i));
            if (this.h0) {
                view.setBackgroundColor(x(i));
            }
        } else {
            Drawable background = getBackground();
            int x16 = x(aje.tf);
            if (background != null && (background != this.I2 || x16 != this.J2)) {
                this.I2 = background;
                this.J2 = x16;
                background.setColorFilter(new PorterDuffColorFilter(x16, PorterDuff.Mode.MULTIPLY));
            }
        }
        a44 a44Var = this.M;
        if (a44Var != null) {
            if (this.y0) {
                a44Var.setBackgroundColor(x(aje.tf));
                this.S.setBackgroundColor(x(aje.wf));
            } else {
                a44Var.setBackground(null);
            }
        }
        x04 x04Var = this.F1;
        if (x04Var != null) {
            x04Var.c.a();
        }
        int i2 = 0;
        while (true) {
            h34Var = this.c0;
            z = this.l2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                h34Var = this.K0;
            } else if (i2 != 1) {
                h34Var = this.s0;
            }
            if (h34Var != null) {
                g54 g54Var = h34Var.d;
                FrameLayout frameLayout = h34Var.n;
                boolean z4 = this.y0;
                View view2 = h34Var.f;
                if (z4) {
                    view2.setBackgroundColor(x(aje.tf));
                } else {
                    view2.setBackground(null);
                }
                h34Var.e.setBackgroundColor(x(aje.wf));
                h4a h4aVar = h34Var.c;
                if (z) {
                    x12 = t(0.4f);
                } else {
                    x12 = x(aje.vf);
                }
                h4aVar.a(x12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    x13 = t(0.06f);
                } else {
                    x13 = x(aje.uf);
                }
                aje.B1(x13, background2);
                frameLayout.invalidate();
                if (z) {
                    x14 = t(0.45f);
                } else {
                    x14 = x(aje.vf);
                }
                g54Var.setHintTextColor(x14);
                if (z) {
                    x15 = t(0.8f);
                } else {
                    x15 = x(aje.A6);
                }
                g54Var.setTextColor(x15);
            }
            i2++;
        }
        Paint paint = this.w1;
        if (paint != null) {
            paint.setColor(x(aje.Mf));
        }
        h44 h44Var = this.T;
        if (h44Var != null) {
            h44Var.setGlowColor(x(aje.tf));
        }
        j34 j34Var = this.H0;
        if (j34Var != null) {
            j34Var.setGlowColor(x(aje.tf));
        }
        o34 o34Var = this.F0;
        if (o34Var != null) {
            o34Var.setIndicatorColor(x(aje.Cf));
            o34Var.setUnderlineColor(x(aje.wf));
            if (this.y0) {
                o34Var.setBackgroundColor(x(aje.tf));
            } else {
                o34Var.setBackground(null);
            }
        }
        d44 d44Var = this.t0;
        if (d44Var != null) {
            d44Var.setIndicatorColor(x(aje.Cf));
            d44Var.setUnderlineColor(x(aje.wf));
            if (this.y0) {
                d44Var.setBackgroundColor(x(aje.tf));
            } else {
                d44Var.setBackground(null);
            }
        }
        if (z) {
            x = t(0.6f);
        } else {
            x = x(aje.Df);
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
            if (h34Var == null) {
                Drawable background3 = c7Var.getBackground();
                int i3 = aje.tf;
                aje.G1(background3, x(i3), false);
                aje.G1(c7Var.getBackground(), x(i3), true);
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
                ((ShapeDrawable) ybVar.getBackground()).getPaint().setColor(x(aje.bg));
                ybVar.invalidate();
            }
            ybVar.setTextColor(x(aje.ag));
        }
        z44 z44Var = this.n0;
        if (z44Var != null) {
            b54 b54Var = z44Var.e;
            int i4 = aje.xf;
            int x17 = x(i4);
            if (x17 != this.L2) {
                this.L2 = x17;
                ((ImageView) b54Var.c).setColorFilter(new PorterDuffColorFilter(x17, PorterDuff.Mode.MULTIPLY));
            }
            ((TextView) b54Var.d).setTextColor(x(i4));
            ((RadialProgressView) b54Var.e).setProgressColor(x(aje.b6));
        }
        int x18 = x(aje.xi);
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
                x10 = x(aje.zf);
            }
            aje.D1(drawable, x10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                x11 = t(0.8f);
            } else {
                x11 = x(aje.Af);
            }
            aje.D1(drawable2, x11, true);
            i5++;
        }
        if (a44Var != null && (n24Var = a44Var.y) != null) {
            n24Var.d();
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
                x8 = x(aje.yf);
            }
            aje.D1(drawable3, x8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                x9 = t(0.8f);
            } else {
                x9 = x(aje.Af);
            }
            aje.D1(drawable4, x9, true);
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
                x6 = x(aje.yf);
            }
            aje.D1(drawable5, x6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                x7 = t(0.8f);
            } else {
                x7 = x(aje.Af);
            }
            aje.D1(drawable6, x7, true);
            i7++;
        }
        pie pieVar = this.e2;
        if (pieVar != null) {
            if (z) {
                x4 = t(0.4f);
            } else {
                x4 = x(aje.zf);
            }
            aje.D1(pieVar, x4, false);
            if (z) {
                x5 = t(0.8f);
            } else {
                x5 = x(aje.Af);
            }
            aje.D1(pieVar, x5, true);
        }
        pie pieVar2 = this.f2;
        if (pieVar2 != null) {
            if (z) {
                x2 = t(0.4f);
            } else {
                x2 = x(aje.Cf);
            }
            aje.D1(pieVar2, x2, false);
            if (z) {
                x3 = t(0.8f);
            } else {
                x3 = x(aje.Cf);
            }
            aje.D1(pieVar2, x3, true);
        }
    }

    public final void T() {
        h44 h44Var = this.T;
        if (h44Var != null) {
            for (int i = 0; i < h44Var.getChildCount(); i++) {
                View childAt = h44Var.getChildAt(i);
                if (childAt instanceof m44) {
                    ((m44) childAt).a(true);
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
                f44 f44Var = this.V;
                int i4 = f44Var.c;
                ArrayList arrayList = f44Var.y;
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
                        String[][] strArr = f14.e;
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
                        ArrayList<i44> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                i44 i44Var = (i44) this.u1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = i44Var.b.id;
                                    if (j == j2 && (!i44Var.g || (!i44Var.f && !this.t1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = f14.a;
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

    public final void V() {
        boolean z;
        boolean z2;
        int i;
        h54 h54Var;
        int i2;
        boolean z3;
        boolean z4;
        d44 d44Var = this.t0;
        int currentPosition = d44Var.getCurrentPosition();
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
        d44Var.d(false);
        this.v0 = -2;
        this.w0 = -2;
        this.x0 = -2;
        Drawable[] drawableArr = this.d1;
        if (!isEmpty) {
            this.v0 = 0;
            d44Var.b(0, drawableArr[0]).setContentDescription(ki6.M0(2131745928, null));
            i = 1;
        } else {
            i = 0;
        }
        this.w0 = i;
        d44Var.b(1, drawableArr[1]).setContentDescription(ki6.M0(2131750757, null));
        this.x0 = i + 1;
        Typeface typeface = nm.a;
        int i4 = this.g1;
        ArrayList arrayList = gj7.w1(i4).D3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            jz3 g = nz3.g(str);
            if (g != null) {
                TLRPC.Document W = sy6.e0(i4).W(str);
                String j = emb.j(i5 + 3, "tab");
                int i6 = d44Var.y;
                d44Var.y = i6 + 1;
                wbb wbbVar = (wbb) d44Var.n.get(j);
                if (wbbVar != null) {
                    d44Var.g(j, wbbVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    wbbVar = new wbb(d44Var.getContext(), 2);
                    wbbVar.setFocusable(true);
                    wbbVar.setOnClickListener(new fr8(d44Var, (byte) 19));
                    wbbVar.setExpanded(d44Var.j0);
                    wbbVar.a(d44Var.m0);
                    d44Var.e.addView(wbbVar, i6);
                }
                wbbVar.d = false;
                wbbVar.setTag(2131296463, Integer.valueOf(i6));
                wbbVar.setTag(2131296593, g);
                wbbVar.setTag(2131296587, W);
                if (i6 == d44Var.H) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                wbbVar.setSelected(z4);
                d44Var.h.put(j, wbbVar);
                wbbVar.setContentDescription(str);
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
        d44Var.h();
        d44Var.q();
        if (z && isEmpty) {
            d44Var.m(this.w0);
            h34 h34Var = this.s0;
            if (h34Var != null && (h54Var = h34Var.r) != null) {
                h54Var.R1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = fef.a;
        if (d44Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    d44Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                d44Var.k(i7 - 1, 0);
            }
        }
    }

    public final void W() {
        z44 z44Var;
        int size = this.m1.size();
        long q = sy6.q(Integer.MAX_VALUE, this.m1);
        ArrayList arrayList = new ArrayList(sy6.e0(this.g1).m0);
        this.m1 = arrayList;
        long q2 = sy6.q(Integer.MAX_VALUE, arrayList);
        if ((this.t0 != null && size == 0 && !this.m1.isEmpty()) || (size != 0 && this.m1.isEmpty())) {
            V();
        }
        if ((size != this.m1.size() || q != q2) && (z44Var = this.r0) != null) {
            z44Var.f();
        }
    }

    public final void X(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        boolean z4;
        wbb wbbVar;
        boolean z5;
        boolean z6;
        wie wieVar;
        wbb wbbVar2;
        boolean z7;
        boolean z8;
        ArrayList<TLRPC.Document> arrayList;
        boolean z9;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final o34 o34Var = this.F0;
        if (o34Var != null) {
            oje ojeVar = o34Var.e;
            if (o34Var.s != null) {
                return;
            }
            this.J1 = -2;
            this.K1 = -2;
            this.L1 = -2;
            this.M1 = -2;
            int i2 = 0;
            this.i0 = false;
            this.I1 = 0;
            int currentPosition = o34Var.getCurrentPosition();
            final ?? r6 = 1;
            if (getParent() != null && getVisibility() == 0 && (this.C1.size() != 0 || this.D1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            o34Var.d(z2);
            int i3 = this.g1;
            sy6 e0 = sy6.e0(i3);
            SharedPreferences sharedPreferences = gj7.w1(i3).e4;
            ArrayList arrayList3 = this.q1;
            arrayList3.clear();
            ArrayList arrayList4 = e0.w0[0];
            int size = arrayList4.size();
            for (int i4 = 0; i4 < size; i4++) {
                rrc rrcVar = (rrc) arrayList4.get(i4);
                if (!e0.E0(rrcVar.set.id, true)) {
                    arrayList3.add(rrcVar);
                }
            }
            r54 r54Var = this.J0;
            if (r54Var != null) {
                r54Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.c1;
            wie wieVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((rrc) arrayList4.get(0)).set.id)) {
                if (e0.y0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                wbb c = o34Var.c(i, drawableArr[i]);
                c.h.setText(ki6.M0(2131750754, null));
                c.setContentDescription(ki6.M0(2131750756, null));
                int i5 = this.I1;
                this.L1 = i5;
                this.I1 = i5 + 1;
            }
            if (!this.o1.isEmpty()) {
                int i6 = this.I1;
                this.K1 = i6;
                this.I1 = i6 + 1;
                wbb c2 = o34Var.c(1, drawableArr[1]);
                c2.h.setText(ki6.M0(2131750761, null));
                c2.setContentDescription(ki6.M0(2131750764, null));
            }
            if (!this.n1.isEmpty()) {
                int i7 = this.I1;
                this.J1 = i7;
                this.I1 = i7 + 1;
                wbb c3 = o34Var.c(0, drawableArr[0]);
                c3.h.setText(ki6.M0(2131745927, null));
                c3.setContentDescription(ki6.M0(2131745928, null));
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
                rrc[] rrcVarArr = this.B1;
                if (i8 >= rrcVarArr.length) {
                    break;
                }
                rrc rrcVar2 = rrcVarArr[i8];
                long j2 = j;
                if (rrcVar2 != null) {
                    TLRPC.TL_messages_stickerSet q0 = e0.q0(rrcVar2.set.id);
                    if (q0 != null && (stickerSet = q0.set) != null && !stickerSet.archived) {
                        rrcVarArr[i8] = null;
                    } else {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet.set = rrcVar2.set;
                        TLRPC.Document document2 = rrcVar2.cover;
                        if (document2 != null) {
                            tL_messages_stickerSet.documents.add(document2);
                        } else if (!rrcVar2.covers.isEmpty()) {
                            tL_messages_stickerSet.documents.addAll(rrcVar2.covers);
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
            ArrayList x0 = gj7.w1(i3).x0(arrayList6);
            for (int i9 = 0; i9 < x0.size(); i9++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) x0.get(i9);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.N1 != null) {
                long j4 = gj7.w1(i3).e4.getLong("group_hide_stickers_" + this.N1.id, -1L);
                tub O0 = gj7.w1(i3).O0(Long.valueOf(this.N1.id));
                if (O0 != null && this.N1.stickerset != null && pe2.N(O0)) {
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
                vub vubVar = this.N1;
                TLRPC.StickerSet stickerSet4 = vubVar.stickerset;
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
                } else if (vubVar.can_set_stickers) {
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
                    tub O02 = gj7.w1(i3).O0(Long.valueOf(this.N1.id));
                    if (O02 == null) {
                        arrayList5.remove(i2);
                        i10--;
                    } else {
                        this.i0 = r6;
                        String str = "chat" + O02.id;
                        int i11 = o34Var.y;
                        o34Var.y = i11 + 1;
                        wbb wbbVar3 = (wbb) o34Var.n.get(str);
                        if (wbbVar3 != null) {
                            o34Var.g(str, wbbVar3, i11);
                            wbbVar2 = wbbVar3;
                        } else {
                            wbb wbbVar4 = new wbb(o34Var.getContext(), i2);
                            wbbVar4.setFocusable((boolean) r6);
                            wbbVar4.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b = r6;
                                    o34 o34Var2 = o34Var;
                                    switch (b) {
                                        case 0:
                                            o34Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            o34Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            ojeVar.addView(wbbVar4, i11);
                            wbbVar4.x = r6;
                            sd0 sd0Var = new sd0(wieVar2);
                            sd0Var.s(nm.M(14.0f));
                            sd0Var.o(O02);
                            int i12 = o34Var.a;
                            ?? r3 = wbbVar4.e;
                            r3.setLayerNum(i12);
                            r3.g(O02, sd0Var);
                            r3.setAspectFit(r6);
                            wbbVar4.setExpanded(o34Var.j0);
                            wbbVar4.a(o34Var.m0);
                            wbbVar4.h.setText(O02.title);
                            wbbVar2 = wbbVar4;
                        }
                        wbbVar2.d = r6;
                        wbbVar2.setTag(2131296463, Integer.valueOf(i11));
                        if (i11 == o34Var.H) {
                            z7 = r6;
                        } else {
                            z7 = false;
                        }
                        wbbVar2.setSelected(z7);
                        o34Var.h.put(str, wbbVar2);
                    }
                    z5 = r6;
                    wieVar = null;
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
                    Object y = og4.y(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (y == null || tL_messages_stickerSet5.set.gifs) {
                        y = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i14 = o34Var.y;
                    o34Var.y = i14 + 1;
                    wbb wbbVar5 = (wbb) o34Var.n.get(str2);
                    if (wbbVar5 != null) {
                        o34Var.g(str2, wbbVar5, i14);
                        z4 = false;
                        wbbVar = wbbVar5;
                    } else {
                        z4 = false;
                        wbb wbbVar6 = new wbb(o34Var.getContext(), 0);
                        wbbVar6.setFocusable((boolean) r6);
                        wbbVar6.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b = r6;
                                o34 o34Var2 = o34Var;
                                switch (b) {
                                    case 0:
                                        o34Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        o34Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        wbbVar6.setExpanded(o34Var.j0);
                        wbbVar6.a(o34Var.m0);
                        ojeVar.addView(wbbVar6, i14);
                        wbbVar = wbbVar6;
                    }
                    z5 = r6;
                    wbbVar.e.setLayerNum(o34Var.a);
                    wbbVar.d = z4;
                    wbbVar.setTag(y);
                    wbbVar.setTag(2131296463, Integer.valueOf(i14));
                    wbbVar.setTag(2131296593, tL_messages_stickerSet5);
                    wbbVar.setTag(2131296587, document);
                    if (i14 == o34Var.H) {
                        z6 = z5;
                    } else {
                        z6 = z4;
                    }
                    wbbVar.setSelected(z6);
                    o34Var.h.put(str2, wbbVar);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    wieVar = null;
                    sb.append(ki6.M0(2131754752, null));
                    wbbVar.setContentDescription(sb.toString());
                }
                i10++;
                wieVar2 = wieVar;
                i2 = z4;
                r6 = z5;
            }
            o34Var.h();
            o34Var.q();
            if (currentPosition != 0) {
                o34Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Y() {
        boolean z;
        int i;
        u6a u6aVar = this.G0;
        o34 o34Var = this.F0;
        if (o34Var != null && u6aVar == null && this.x1 != null) {
            o34Var.setTranslationY(this.x1.o() * (-nm.M(50.0f)));
        }
        if (u6aVar == null) {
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
        u6aVar.setVisibility(i);
        if (z) {
            Rect rect = this.A2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.B0, rect, null);
            float o = this.x1.o() * nm.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.b2 = false;
            }
            u6aVar.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - u6aVar.getTop()) - o34Var.getExpandedOffset()) - o;
            if (u6aVar.getTranslationY() != translationY) {
                u6aVar.setTranslationY(translationY);
                u6aVar.invalidate();
            }
        }
        if (this.b2 && z && this.T0) {
            o34Var.i(true, this.a2);
            return;
        }
        this.b2 = false;
        o34Var.i(false, this.a2);
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t54.Z():void");
    }

    @Override
    public final void a(int i) {
        setBottomInset(i);
    }

    @Override
    public final void c(float f) {
        this.t2 = f;
        R();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || nz3.h(str)) {
                nz3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    nz3.t();
                    this.V.F(false);
                }
                nz3.s();
                if (!this.g2) {
                    ArrayList arrayList = this.D2;
                    if (arrayList == null) {
                        this.D2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = nz3.i;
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
        d8f d8fVar;
        TLRPC.StickerSet stickerSet;
        int i3 = yv7.z0;
        f44 f44Var = this.V;
        a34 a34Var = this.T2;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.C0 != null) {
                    X(((Boolean) objArr[1]).booleanValue());
                    Z();
                    B();
                    l();
                }
            } else if (((Integer) objArr[0]).intValue() == 5) {
                if (((Boolean) objArr[1]).booleanValue()) {
                    nm.r(a34Var);
                    nm.i3(a34Var, 100L);
                    return;
                }
                f44Var.F(false);
            }
        } else if (i == yv7.w3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            vub vubVar = this.N1;
            if (vubVar != null && vubVar.id == longValue && booleanValue) {
                f44Var.F(true);
            }
        } else if (i == yv7.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == yv7.B0) {
            Z();
            s38 s38Var = this.x;
            if (s38Var != null) {
                int childCount = s38Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    s38Var.getChildAt(i4).invalidate();
                }
            }
            X(false);
        } else if (i == yv7.C0) {
            if (f44Var != null) {
                f44Var.F(false);
            }
        } else {
            int i5 = yv7.D0;
            u44 u44Var = this.W;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    o54 o54Var = this.D0;
                    if (o54Var != null && o54Var.d == longValue2 && o54Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        o54Var.f = tL_messages_stickerSet.documents;
                        o54Var.f();
                    }
                    if (u44Var != null && u44Var.d == longValue2 && u44Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        u44Var.f = tL_messages_stickerSet.documents;
                        u44Var.f();
                    }
                }
                vub vubVar2 = this.N1;
                if (vubVar2 != null && (stickerSet = vubVar2.stickerset) != null && stickerSet.id == longValue2) {
                    X(false);
                }
                HashMap hashMap = this.v1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((d8f) hashMap.get(l)) != null && tL_messages_stickerSet != null && (d8fVar = (d8f) hashMap.remove(l)) != null) {
                    d8fVar.a(tL_messages_stickerSet);
                }
                nm.r(a34Var);
                nm.i3(a34Var, 100L);
                return;
            }
            int i6 = yv7.r4;
            h44 h44Var = this.T;
            if (i == i6) {
                j34 j34Var = this.H0;
                if (j34Var != null) {
                    int childCount2 = j34Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = j34Var.getChildAt(i7);
                        if ((childAt instanceof vbb) || (childAt instanceof xab)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (h44Var != null) {
                    h44Var.invalidate();
                    int childCount3 = h44Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = h44Var.getChildAt(i8);
                        if (childAt2 instanceof d54) {
                            childAt2.invalidate();
                        }
                    }
                }
                x04 x04Var = this.F1;
                if (x04Var != null) {
                    x04Var.c.invalidate();
                }
                d44 d44Var = this.t0;
                if (d44Var != null) {
                    oje ojeVar = d44Var.e;
                    int childCount4 = ojeVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        ojeVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == yv7.M2) {
                if (h44Var != null && this.h0) {
                    if ((this.c0.c.k == 2 || h44Var.getAdapter() == u44Var) && !TextUtils.isEmpty(u44Var.w)) {
                        u44Var.E(u44Var.w, true);
                    }
                }
            } else if (i == yv7.o5) {
                if (f44Var != null) {
                    f44Var.F(false);
                }
                T();
                X(false);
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
                canvas.drawColor(ro2.p(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float T0 = nm.T0(this.s2);
            if (T0 > 0.0f) {
                int q1 = aje.q1(T0, x(aje.tf));
                int i = this.C2;
                GradientDrawable gradientDrawable = this.B2;
                if (i != q1) {
                    gradientDrawable.setColors(new int[]{q1, aje.q1(0.66f, q1), ro2.p(q1, 0)});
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
        x34 x34Var = new x34(getContext(), i2);
        x34Var.a = !z ? 1 : 0;
        u(i).v0(x34Var);
    }

    public final void g(boolean z) {
        if (z) {
            W();
            return;
        }
        int size = this.n1.size();
        int size2 = this.o1.size();
        int i = this.g1;
        this.n1 = sy6.e0(i).k0(0, true);
        this.o1 = sy6.e0(i).k0(2, false);
        if (b6f.h(i).p()) {
            this.p1 = sy6.e0(i).k0(7, false);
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
        if (gj7.w1(i).T3()) {
            int i4 = 0;
            while (i4 < this.o1.size()) {
                if (xa7.j4((TLRPC.Document) this.o1.get(i4))) {
                    this.o1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.n1.size()) {
                if (xa7.j4((TLRPC.Document) this.n1.get(i5))) {
                    this.n1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.n1.size() || size2 != this.o1.size()) {
            X(false);
        }
        l54 l54Var = this.C0;
        if (l54Var != null) {
            l54Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.E1;
    }

    public ArrayList<i44> getEmojipacks() {
        ArrayList<i44> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u1;
            if (i < arrayList2.size()) {
                i44 i44Var = (i44) arrayList2.get(i);
                boolean z = i44Var.g;
                ArrayList arrayList3 = this.t1;
                if ((!z && (i44Var.f || arrayList3.contains(Long.valueOf(i44Var.b.id)))) || (i44Var.g && !i44Var.f && !arrayList3.contains(Long.valueOf(i44Var.b.id)))) {
                    arrayList.add(i44Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.g2) {
            return nz3.i;
        }
        if (this.D2 == null) {
            this.D2 = new ArrayList();
        }
        if (nz3.i.size() != this.E2) {
            this.D2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = nz3.i;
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
        o34 o34Var = this.F0;
        if (o34Var == null) {
            return 0.0f;
        }
        return o34Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        v44 v44Var = this.x1;
        fo0 fo0Var = this.b;
        h44 h44Var = this.T;
        h34 h34Var = this.c0;
        if (v44Var != null && v44Var.y()) {
            kg9 N = h44Var.N(0);
            if (N == null) {
                h34Var.e(true, !z);
            } else {
                if (N.a.getTop() < h44Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                h34Var.e(z2, !z);
            }
            M(false, !z);
            h34Var.setTranslationY(fo0Var.e * nm.M(15.0f));
        } else if (h34Var != null && h44Var != null) {
            kg9 N2 = h44Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            h34Var.setTranslationY((fo0Var.e * nm.M(15.0f)) + i);
            h34Var.e(false, !z);
            i(Math.round(this.M.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.V0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        kg9 N = this.T.N(0);
        int M = nm.M(38.0f) + i;
        if (M > 0 && (N == null || N.a.getBottom() < M)) {
            z = true;
        }
        M(z, !this.O1);
    }

    public final void j(int i, View view) {
        h44 h44Var;
        kg9 N;
        int i2;
        a44 a44Var = this.M;
        int[] iArr = this.U0;
        if (view == null) {
            iArr[1] = 0;
            a44Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.j0) {
            v44 v44Var = this.x1;
            if (v44Var == null || !v44Var.y()) {
                if (i > 0 && (h44Var = this.T) != null && h44Var.getVisibility() == 0 && (N = h44Var.N(0)) != null) {
                    int top = N.a.getTop();
                    if (this.h0) {
                        i2 = this.f1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= h44Var.getPaddingTop()) {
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
                a44Var.setTranslationY(Math.max(-nm.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        a54 a54Var;
        int M0;
        j34 j34Var = this.l0;
        if (j34Var != null && (j34Var.getAdapter() instanceof z44)) {
            z44 z44Var = (z44) j34Var.getAdapter();
            if (!z44Var.s && z44Var.h == 0 && !z44Var.y.isEmpty() && (M0 = (a54Var = this.m0).M0()) != -1 && M0 > a54Var.A() - 5) {
                String str = z44Var.x;
                String str2 = z44Var.r;
                boolean z2 = z44Var.w;
                z44Var.F(str, str2, true, z2, z2);
            }
        }
        v44 v44Var = this.x1;
        h34 h34Var = this.s0;
        if (v44Var != null && v44Var.y()) {
            boolean z3 = false;
            kg9 N = j34Var.N(0);
            if (N == null) {
                h34Var.e(true, !z);
                return;
            }
            if (N.a.getTop() < j34Var.getPaddingTop()) {
                z3 = true;
            }
            h34Var.e(z3, !z);
        } else if (h34Var != null && j34Var != null) {
            h34Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        o34 o34Var = this.F0;
        if (o34Var != null && (K0 = this.I0.K0()) != -1) {
            int i = this.K1;
            if (i <= 0 && (i = this.J1) <= 0) {
                i = this.I1;
            }
            o34Var.k(this.C0.F(K0), i);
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
            of9 adapter = this.l0.getAdapter();
            z44 z44Var = this.r0;
            if (adapter == z44Var && z44Var.M >= 0 && this.w0 >= 0 && this.v0 >= 0 && (K0 = this.m0.K0()) != -1) {
                if (K0 >= z44Var.M) {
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
        v44 v44Var = this.x1;
        fo0 fo0Var = this.a;
        j34 j34Var = this.H0;
        boolean z2 = false;
        h34 h34Var = this.K0;
        if (v44Var != null && v44Var.y()) {
            kg9 N = j34Var.N(0);
            if (N == null) {
                h34Var.e(true, !z);
            } else {
                if (N.a.getTop() < j34Var.getPaddingTop()) {
                    z2 = true;
                }
                h34Var.e(z2, !z);
            }
            h34Var.setTranslationY(fo0Var.e * nm.M(15.0f));
        } else if (h34Var != null && j34Var != null) {
            kg9 N2 = j34Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            h34Var.setTranslationY((fo0Var.e * nm.M(15.0f)) + i);
            h34Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        kg9 N;
        if (i == 1) {
            j(i2, this.T);
            return;
        }
        v44 v44Var = this.x1;
        if ((v44Var == null || !v44Var.y()) && !this.N0) {
            kf9 v = v(i);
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
                Y();
            } else {
                w(i).setTranslationY(Math.max(-nm.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fha fhaVar = this.O2;
        if (fhaVar != null) {
            fhaVar.a();
            this.O2 = null;
        }
        fha fhaVar2 = (fha) new fw0(yv7.f(this.g1), this).b;
        fhaVar2.d(yv7.r4);
        fhaVar2.b(yv7.M2);
        fhaVar2.b(yv7.w3);
        this.O2 = fhaVar2;
        if (this.C0 != null) {
            fhaVar2.b(yv7.z0);
            fhaVar2.b(yv7.Z0);
            fhaVar2.b(yv7.B0);
            fhaVar2.b(yv7.D0);
            fhaVar2.b(yv7.o5);
            nm.h3(new a34(this, (byte) 2));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x04 x04Var = this.F1;
        if (x04Var != null && x04Var.isShowing()) {
            x04Var.dismiss();
        }
        my2 e = my2.e();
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
        Y();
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
                    int i3 = aje.tf;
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
            int i4 = aje.tf;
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
        HashMap hashMap = nz3.a;
        gj7.f1().edit().putBoolean("filled_default", true).commit();
        nz3.h.clear();
        nz3.i.clear();
        nz3.s();
        this.V.F(false);
    }

    public final void q(long j, boolean z) {
        h34 h34Var;
        tb6 tb6Var;
        View view;
        View view2;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet q0;
        l54 l54Var;
        int E;
        AnimatorSet animatorSet = this.Q0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (q0 = sy6.e0(this.g1).q0(j)) != null && (E = (l54Var = this.C0).E(q0)) >= 0 && E < l54Var.b()) {
            E(E, nm.M(48.0f));
        }
        int i4 = 0;
        z44 z44Var = this.n0;
        if (z44Var != null) {
            z44Var.O = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            View view3 = this.H0;
            View view4 = this.l0;
            h34 h34Var2 = this.s0;
            View view5 = this.T;
            if (i5 == 0) {
                h34Var = this.c0;
                tb6Var = this.U;
                view = this.M;
                view2 = view5;
            } else if (i5 == 1) {
                tb6Var = this.m0;
                view = this.t0;
                view2 = view4;
                h34Var = h34Var2;
            } else {
                h34Var = this.K0;
                tb6Var = this.I0;
                view = this.F0;
                view2 = view3;
            }
            if (h34Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                h54 h54Var = h34Var.r;
                int i7 = i3;
                h34Var.d.setText("");
                if (h54Var != null) {
                    h54Var.R1(null);
                    h54Var.P1();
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
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view2, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = nm.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(h34Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = nm.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.Q0.setDuration(200L);
                    this.Q0.setInterpolator(h63.h);
                    this.Q0.addListener(new i8(this, tb6Var, view2, (byte) 7));
                    this.Q0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (h34Var != h34Var2) {
                        h34Var.setTranslationY(nm.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (view2 == view3) {
                        i2 = i6;
                        view2.setPadding(i2, nm.M(36.0f), i2, nm.M(44.0f) + this.s2);
                    } else {
                        i2 = i6;
                        if (view2 == view4) {
                            view2.setPadding(i2, nm.M(40.0f), i2, nm.M(44.0f) + this.s2);
                        } else {
                            if (view2 == view5) {
                                view2.setPadding(nm.M(5.0f), nm.M(36.0f), nm.M(5.0f), nm.M(44.0f) + this.s2);
                            }
                            i2 = 0;
                        }
                    }
                    tb6Var.g1(i2, i2);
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
        l54 l54Var;
        boolean z2 = this.V2;
        this.V2 = z;
        if (z2 && !z) {
            int i = this.E1;
            if (i == 0) {
                f44 f44Var = this.V;
                if (f44Var != null) {
                    f44Var.F(false);
                }
            } else if (i == 1) {
                z44 z44Var = this.r0;
                if (z44Var != null) {
                    z44Var.f();
                }
            } else if (i == 2 && (l54Var = this.C0) != null) {
                l54Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(kn0 kn0Var) {
        wie wieVar = this.d2;
        View view = this.y;
        if (view != null) {
            in0 c = kn0Var.c(view, null, false);
            c.q(ksg.e(wieVar));
            c.s(nm.M(18.0f));
            c.r(nm.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.I;
        if (view2 != null) {
            in0 c2 = kn0Var.c(view2, null, false);
            c2.q(ksg.e(wieVar));
            c2.s(nm.M(18.0f));
            c2.r(nm.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            in0 c3 = kn0Var.c(view3, null, false);
            c3.q(ksg.e(wieVar));
            c3.s(nm.M(18.0f));
            c3.r(nm.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.H;
        if (view4 != null) {
            in0 c4 = kn0Var.c(view4, null, false);
            c4.q(ksg.e(wieVar));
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

    public void setChatInfo(vub vubVar) {
        this.N1 = vubVar;
        X(false);
    }

    public void setDelegate(v44 v44Var) {
        this.x1 = v44Var;
    }

    public void setDragListener(c44 c44Var) {
        this.S0 = c44Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        h34 h34Var = this.K0;
        if (h34Var != null) {
            h34Var.d.setEnabled(z);
        }
        h34 h34Var2 = this.s0;
        if (h34Var2 != null) {
            h34Var2.d.setEnabled(z);
        }
        h34 h34Var3 = this.c0;
        if (h34Var3 != null) {
            h34Var3.d.setEnabled(z);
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
        Y();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        Y();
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
                nz3.t();
                this.V.F(false);
                fha fhaVar = this.P2;
                int i2 = this.g1;
                if (fhaVar == null) {
                    fhaVar = (fha) new fw0(yv7.f(i2), this).b;
                    fhaVar.b(yv7.z0);
                    this.P2 = fhaVar;
                }
                if (this.C0 != null) {
                    if (!this.Q2) {
                        this.Q2 = true;
                        fhaVar.b(yv7.Z0);
                    }
                    X(false);
                    B();
                }
                g(true);
                g(false);
                sy6.e0(i2).Z0(true, true, false, 0);
                sy6.e0(i2).Z0(false, true, false, 0);
                sy6.e0(i2).Z0(false, true, false, 2);
            }
            s34 s34Var = this.X0;
            if (s34Var != null) {
                s34Var.a();
            }
        }
    }

    public final int t(float f) {
        return ro2.p(aje.u0(aje.Fl, this.d2), (int) (f * 255.0f));
    }

    public final nd5 u(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.m0;
                }
                ji6.l(emb.j(i, "Unexpected argument: "));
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
            z65 z65Var = this.o2;
            if (z65Var != null) {
                z65Var.a(x(aje.X5));
            }
            s38 s38Var = this.x;
            if (s38Var != null) {
                s38Var.setIndicatorColor(ro2.p(x(aje.Af), 20));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final kf9 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.l0;
                }
                ji6.l(emb.j(i, "Unexpected argument: "));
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
                ji6.l(emb.j(i, "Unexpected argument: "));
                return null;
            }
            return this.M;
        }
        return this.F0;
    }

    public final int x(int i) {
        wie wieVar = this.d2;
        if (wieVar != null) {
            return wieVar.h(i);
        }
        return aje.v0(null, i, false);
    }

    public final void y() {
        h34 h34Var = this.K0;
        if (h34Var != null) {
            h34Var.a();
        }
        h34 h34Var2 = this.s0;
        if (h34Var2 != null) {
            h34Var2.a();
        }
        h34 h34Var3 = this.c0;
        if (h34Var3 != null) {
            h34Var3.a();
        }
    }

    public final void z() {
        fha fhaVar = this.O2;
        if (fhaVar != null) {
            fhaVar.a();
            this.O2 = null;
        }
        fha fhaVar2 = this.P2;
        if (fhaVar2 != null) {
            fhaVar2.a();
            this.P2 = null;
            this.Q2 = false;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void a0(float f, int i) {
    }
}
