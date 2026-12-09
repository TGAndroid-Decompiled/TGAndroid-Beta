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
public class a54 extends FrameLayout implements fwb, ab4, zu7, su5 {
    public static final int U2 = 0;
    public final v44 A0;
    public final LongSparseArray A1;
    public int A2;
    public final x14 B0;
    public int B1;
    public ArrayList B2;
    public final n24 C0;
    public final oz3 C1;
    public int C2;
    public final o24 D0;
    public final int D1;
    public long D2;
    public final ImageView E;
    public final j24 E0;
    public final int[] E1;
    public final nn0 E2;
    public final ImageView F;
    public final k24 F0;
    public int F1;
    public ArrayList F2;
    public AnimatorSet G;
    public y44 G0;
    public int G1;
    public Drawable G2;
    public AnimatorSet H;
    public final m24 H0;
    public int H1;
    public int H2;
    public float I;
    public final ls4 I0;
    public int I1;
    public int I2;
    public final f34 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final a34 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public int K2;
    public final pu L;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final js4 M;
    public final u34 M0;
    public int M1;
    public t7d M2;
    public final pu N;
    public AnimatorSet N0;
    public final zu9 N1;
    public t7d N2;
    public final js4 O;
    public final ac O0;
    public boolean O1;
    public boolean O2;
    public final View P;
    public h34 P0;
    public int P1;
    public AnimatorSet P2;
    public final n34 Q;
    public boolean Q0;
    public boolean Q1;
    public z14 Q2;
    public final b34 R;
    public final int[] R0;
    public boolean R1;
    public final t14 R2;
    public final k34 S;
    public final ObjectAnimator[] S0;
    public j44 S1;
    public boolean S2;
    public final a44 T;
    public boolean T0;
    public float T1;
    public boolean T2;
    public y44 U;
    public t24 U0;
    public float U1;
    public final ls4 V;
    public boolean V0;
    public float V1;
    public final b24 W;
    public boolean W0;
    public float W1;
    public String[] X0;
    public float X1;
    public final Drawable[] Y0;
    public boolean Y1;
    public final Drawable[] Z0;
    public final e Z1;
    public final nn0 a;
    public AnimatorSet a0;
    public final Drawable[] a1;
    public final iwb a2;
    public final nn0 b;
    public final z17 b0;
    public final String[] b1;
    public final bwb b2;
    public int c;
    public final z17 c0;
    public final int c1;
    public final bwb c2;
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
    public final qw3 g2;
    public final p24 h;
    public final d24 h0;
    public boolean h1;
    public final w24 h2;
    public final e24 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public boolean i2;
    public final g44 j0;
    public ArrayList j1;
    public final boolean j2;
    public final f44 k0;
    public ArrayList k1;
    public final et3 k2;
    public final i44 l0;
    public ArrayList l1;
    public final us0 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final s45 m2;
    public final FrameLayout n;
    public final x14 n0;
    public final ArrayList n1;
    public final y35 n2;
    public final f44 o0;
    public final ArrayList o1;
    public boolean o2;
    public final g24 p0;
    public final ArrayList p1;
    public boolean p2;
    public final i34 q0;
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
    public b44 u1;
    public int u2;
    public boolean v0;
    public long v1;
    public long v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final q28 x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public final q24 y;
    public final h24 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final Rect y2;
    public final s44 z0;
    public final LongSparseArray z1;
    public final GradientDrawable z2;

    public a54(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final iwb iwbVar, boolean z6, boolean z7) {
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
        t14 t14Var;
        boolean z8;
        int i;
        a34 a34Var;
        boolean z9;
        Context context2;
        final iwb iwbVar2;
        s45 s45Var;
        ArrayList arrayList;
        y35 y35Var;
        k34 k34Var;
        int i2;
        int i3;
        boolean z10;
        k34 k34Var2;
        boolean z11;
        boolean z12;
        sm0 sm0Var;
        t63 t63Var = t63.h;
        this.a = new nn0(0, this, t63Var, 320L, false);
        this.b = new nn0(1, this, t63Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.d0 = true;
        this.l0 = new i44(this);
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
        int i4 = njc.t0;
        this.d1 = i4;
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
        this.g2 = new qw3(this, (byte) 2);
        this.h2 = new w24(this);
        this.i2 = true;
        y35 y35Var2 = new y35();
        this.n2 = y35Var2;
        this.r2 = -1.0f;
        this.t2 = -1;
        this.u2 = -1;
        this.v2 = -1L;
        this.w2 = false;
        this.x2 = true;
        this.y2 = new Rect();
        this.z2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.E2 = new nn0(0, new u14(this, (byte) 3), t63Var, 380L, true);
        this.R2 = new t14(this, (byte) 1);
        this.S2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = iwbVar;
        this.j2 = z7;
        s45 s45Var2 = new s45();
        this.m2 = s45Var2;
        s45Var2.a(y(nwb.d6));
        if (z6) {
            s(true);
        }
        vo2.o(y(nwb.Ll), 30);
        int M = bm.M(50.0f);
        this.c1 = M;
        this.e0 = z4;
        if (z7) {
            y = u(0.4f);
            y2 = u(0.8f);
        } else {
            y = y(nwb.Jf);
            y2 = y(nwb.Gf);
        }
        bwb V = nwb.V(context, 2131232770, y, y2);
        if (z7) {
            y3 = u(0.4f);
            y4 = u(0.8f);
        } else {
            y3 = y(nwb.Jf);
            y4 = y(nwb.Gf);
        }
        bwb V2 = nwb.V(context, 2131232767, y3, y4);
        if (z7) {
            y5 = u(0.4f);
            y6 = u(0.8f);
        } else {
            y5 = y(nwb.Jf);
            y6 = y(nwb.Gf);
        }
        this.Y0 = new Drawable[]{V, V2, nwb.V(context, 2131232771, y5, y6)};
        if (z7) {
            y7 = u(0.4f);
            y8 = u(0.8f);
        } else {
            y7 = y(nwb.Ef);
            y8 = y(nwb.Gf);
        }
        bwb V3 = nwb.V(context, 2131232135, y7, y8);
        if (z7) {
            y9 = u(0.4f);
            y10 = u(0.8f);
        } else {
            y9 = y(nwb.Ef);
            y10 = y(nwb.Gf);
        }
        bwb V4 = nwb.V(context, 2131231069, y9, y10);
        if (z7) {
            y11 = u(0.4f);
            y12 = u(0.8f);
        } else {
            y11 = y(nwb.Ef);
            y12 = y(nwb.Gf);
        }
        bwb V5 = nwb.V(context, 2131231072, y11, y12);
        if (z7) {
            y13 = u(0.4f);
            y14 = u(0.8f);
        } else {
            y13 = y(nwb.Ef);
            y14 = y(nwb.Gf);
        }
        bwb V6 = nwb.V(context, 2131231070, y13, y14);
        this.b2 = V6;
        int i5 = nwb.If;
        bwb V7 = nwb.V(context, 2131231071, y(i5), y(i5));
        this.c2 = V7;
        this.Z0 = new Drawable[]{V3, V4, V5, new LayerDrawable(new Drawable[]{V6, V7})};
        if (z7) {
            y15 = u(0.4f);
            y16 = u(0.8f);
        } else {
            y15 = y(nwb.Ef);
            y16 = y(nwb.Gf);
        }
        bwb V8 = nwb.V(context, 2131232135, y15, y16);
        if (z7) {
            y17 = u(0.4f);
            y18 = u(0.8f);
        } else {
            y17 = y(nwb.Ef);
            y18 = y(nwb.Gf);
        }
        this.a1 = new Drawable[]{V8, nwb.V(context, 2131232797, y17, y18)};
        this.b1 = new String[]{kh6.M0(2131751153, null), kh6.M0(2131751152, null), kh6.M0(2131751151, null), kh6.M0(2131751150, null), kh6.M0(2131751149, null), kh6.M0(2131751148, null), kh6.M0(2131751147, null), kh6.M0(2131751146, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(y(nwb.Sf));
        sj sjVar = qqc.a;
        this.N1 = new zu9(bm.M(6.0f));
        a34 a34Var2 = new a34(this, context);
        this.K = a34Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = a34Var2;
        arrayList2.add(obj);
        if (z) {
            dy6.d0(i4).D(5);
            dy6.d0(i4).y();
            this.f2 = new PorterDuffColorFilter(y(nwb.Di), PorterDuff.Mode.SRC_IN);
        }
        n34 n34Var = new n34(this, context);
        this.Q = n34Var;
        y35Var2.b(n34Var);
        je3 je3Var = new je3();
        je3Var.c = (short) 220;
        je3Var.e = (short) 220;
        je3Var.f = (short) 160;
        je3Var.g = (short) 160;
        je3Var.i = t63.g;
        n34Var.setItemAnimator(je3Var);
        n34Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final a54 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                a54 a54Var = this.b;
                switch (b) {
                    case 0:
                        yy2 e = yy2.e();
                        n34 n34Var2 = a54Var.Q;
                        a54Var.getMeasuredHeight();
                        return e.i(motionEvent, n34Var2, null, a54Var.h2, iwbVar);
                    case 1:
                        return yy2.e().i(motionEvent, a54Var.i0, a54Var.n0, a54Var.h2, iwbVar);
                    default:
                        yy2 e2 = yy2.e();
                        j24 j24Var = a54Var.E0;
                        a54Var.getMeasuredHeight();
                        return e2.i(motionEvent, j24Var, a54Var.B0, a54Var.h2, iwbVar);
                }
            }
        });
        n34Var.setOnItemLongClickListener(new u14(this, (byte) 1));
        n34Var.setInstantClick(true);
        b34 b34Var = new b34(this);
        this.R = b34Var;
        n34Var.setLayoutManager(b34Var);
        n34Var.setTopGlowOffset(bm.M(38.0f));
        n34Var.setBottomGlowOffset(bm.M(36.0f));
        n34Var.setPadding(bm.M(5.0f), bm.M(36.0f), bm.M(5.0f), bm.M(44.0f));
        int i6 = nwb.zf;
        lxb.l(n34Var, 21, i6, iwbVar);
        n34Var.setItemSelectorColorProvider(new hu3((byte) 8));
        n34Var.setClipToPadding(false);
        b34Var.O = new c34(this);
        k34 k34Var3 = new k34(this);
        this.S = k34Var3;
        n34Var.setAdapter(k34Var3);
        n34Var.i(new js(this, (byte) 5));
        this.T = new a44(this, context);
        a34Var2.addView(n34Var, k1f.c(-1.0f, -1));
        z17 z17Var = new z17(n34Var, b34Var);
        this.c0 = z17Var;
        z17Var.r = new d34(this);
        n34Var.setOnScrollListener(new e34(this));
        if (eVar != null) {
            t14Var = new t14(this, (byte) 2);
            i = -1;
            a34Var = a34Var2;
            z9 = z7;
            context2 = context;
            iwbVar2 = iwbVar;
            s45Var = s45Var2;
            arrayList = arrayList2;
            y35Var = y35Var2;
            k34Var = k34Var3;
            i2 = i5;
            i3 = 5;
            z8 = z;
        } else {
            t14Var = null;
            z8 = z;
            i = -1;
            a34Var = a34Var2;
            z9 = z7;
            context2 = context;
            iwbVar2 = iwbVar;
            s45Var = s45Var2;
            arrayList = arrayList2;
            y35Var = y35Var2;
            k34Var = k34Var3;
            i2 = i5;
            i3 = 5;
        }
        f34 f34Var = new f34(this, context2, iwbVar2, z8, t14Var, z9);
        this.J = f34Var;
        if (z4) {
            b24 b24Var = new b24(this, context2);
            this.W = b24Var;
            a34Var.addView(b24Var, new FrameLayout.LayoutParams(i, bm.h1() + M));
            b24Var.d.setOnFocusChangeListener(new c24(this));
            ls4 ls4Var = new ls4(context2, iwbVar2);
            this.V = ls4Var;
            ls4Var.setVisibility(8);
            ls4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final a54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    o44 o44Var;
                    byte b = r2;
                    a54 a54Var = this.b;
                    switch (b) {
                        case 0:
                            a44 a44Var = a54Var.T;
                            v34 v34Var = a44Var.c;
                            int childCount = v34Var.getChildCount();
                            for (int i7 = 0; i7 < childCount; i7++) {
                                ((ks4) v34Var.getChildAt(i7)).a(false, true);
                            }
                            a44Var.d = 0L;
                            a44Var.G.b.a(false, true);
                            a44Var.f();
                            return;
                        case 1:
                            v44 v44Var = a54Var.A0;
                            v34 v34Var2 = v44Var.c;
                            int childCount2 = v34Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((ks4) v34Var2.getChildAt(i8)).a(false, true);
                            }
                            v44Var.d = 0L;
                            v44Var.R.a.a(false, true);
                            v44Var.f();
                            return;
                        case 2:
                            b44 b44Var = a54Var.u1;
                            if (b44Var != null) {
                                b44Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = a54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                o44Var = a54Var.W;
                            } else if (currentItem == 1) {
                                o44Var = a54Var.p0;
                            } else {
                                o44Var = a54Var.H0;
                            }
                            if (o44Var != null) {
                                m44 m44Var = o44Var.d;
                                m44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                m44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                m44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            a34Var.addView(ls4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(y(i6)) >= 255) {
            lxb.h(i6, iwbVar2, f34Var);
        }
        k34Var.G(true);
        f34Var.p(getEmojipacks());
        a34Var.addView(f34Var, k1f.c(36.0f, i));
        View view = new View(context2);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i7 = nwb.Cf;
        lxb.h(i7, iwbVar2, view);
        k34 k34Var4 = k34Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, bm.h1(), 51);
        layoutParams.topMargin = bm.M(36.0f);
        a34Var.addView(view, layoutParams);
        js4 js4Var = new js4(context2, iwbVar2);
        this.M = js4Var;
        pu puVar = new pu(context2, iwbVar2, (byte) 15);
        this.L = puVar;
        puVar.setVisibility(8);
        puVar.addView(js4Var, k1f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        a34Var.addView(puVar, k1f.e(i, -2, 80));
        if (z2) {
            t2a t2aVar = t2a.b;
            if (z3) {
                d24 d24Var = new d24(this, context2);
                this.h0 = d24Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = d24Var;
                arrayList.add(obj2);
                e24 e24Var = new e24(this, context2);
                this.i0 = e24Var;
                y35Var.b(e24Var);
                e24Var.setClipToPadding(false);
                g44 g44Var = new g44(this);
                this.j0 = g44Var;
                e24Var.setLayoutManager(g44Var);
                e24Var.i(new f24(this));
                e24Var.setPadding(0, M, 0, bm.M(44.0f) + this.q2);
                ((oua) e24Var.getItemAnimator()).m = false;
                f44 f44Var = new f44(this, context2, true, Integer.MAX_VALUE);
                this.o0 = f44Var;
                e24Var.setAdapter(f44Var);
                this.k0 = new f44(this, context2, false, 0);
                e24Var.setOnScrollListener(new z44(this, 2));
                e24Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final a54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        a54 a54Var = this.b;
                        switch (b) {
                            case 0:
                                yy2 e = yy2.e();
                                n34 n34Var2 = a54Var.Q;
                                a54Var.getMeasuredHeight();
                                return e.i(motionEvent, n34Var2, null, a54Var.h2, iwbVar2);
                            case 1:
                                return yy2.e().i(motionEvent, a54Var.i0, a54Var.n0, a54Var.h2, iwbVar2);
                            default:
                                yy2 e2 = yy2.e();
                                j24 j24Var = a54Var.E0;
                                a54Var.getMeasuredHeight();
                                return e2.i(motionEvent, j24Var, a54Var.B0, a54Var.h2, iwbVar2);
                        }
                    }
                });
                ?? r6 = new ve9(this) {
                    public final a54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void d(int i8, View view2) {
                        int i9;
                        String str;
                        byte b = r2;
                        a54 a54Var = this.b;
                        switch (b) {
                            case 0:
                                e24 e24Var2 = a54Var.i0;
                                f44 f44Var2 = a54Var.k0;
                                f44 f44Var3 = a54Var.o0;
                                if (a54Var.u1 != null) {
                                    f44Var3.getClass();
                                    ArrayList arrayList3 = f44Var3.y;
                                    if (e24Var2.getAdapter() == f44Var3) {
                                        if (i8 >= 0) {
                                            int i10 = f44Var3.I;
                                            if (i8 < i10) {
                                                a54Var.u1.u(view2, a54Var.j1.get(i8), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i10 > 0) {
                                                i9 = (i8 - i10) - 1;
                                            } else {
                                                i9 = i8;
                                            }
                                            if (i9 >= 0 && i9 < arrayList3.size()) {
                                                a54Var.u1.u(view2, arrayList3.get(i9), null, f44Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (e24Var2.getAdapter() == f44Var2 && i8 >= 0 && i8 < f44Var2.y.size()) {
                                        a54Var.u1.u(view2, f44Var2.y.get(i8), f44Var2.x, f44Var2.n, true, 0, 0);
                                        a54Var.X();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                mf9 adapter = a54Var.E0.getAdapter();
                                v44 v44Var = a54Var.A0;
                                if (adapter == v44Var) {
                                    str = v44Var.O;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof ibb) {
                                    ibb ibbVar = (ibb) view2;
                                    if (ibbVar.getSticker() != null && pa7.X3(ibbVar.getSticker()) && !njc.h(k5.a(a54Var.d1).a).p()) {
                                        yy2.e().n(ibbVar);
                                        return;
                                    }
                                    yy2.e().k();
                                    if (!ibbVar.r) {
                                        ibbVar.r = true;
                                        ibbVar.n = 0.5f;
                                        ibbVar.y = 0L;
                                        hbb hbbVar = ibbVar.a;
                                        hbbVar.setAlpha(0.5f * ibbVar.I);
                                        hbbVar.invalidate();
                                        ibbVar.s = System.currentTimeMillis();
                                        ibbVar.invalidate();
                                        a54Var.u1.x(ibbVar, ibbVar.getSticker(), str2, ibbVar.getParentObject(), ibbVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.n0 = r6;
                e24Var.setOnItemClickListener((ve9) r6);
                d24Var.addView(e24Var, k1f.c(-1.0f, -1));
                g24 g24Var = new g24(this, context2);
                this.p0 = g24Var;
                d24Var.addView(g24Var, new FrameLayout.LayoutParams(-1, bm.h1() + M));
                i34 i34Var = new i34(this, context2, iwbVar2);
                this.q0 = i34Var;
                i34Var.setType(t2aVar);
                i34Var.setUnderlineHeight(bm.h1());
                i34Var.setIndicatorColor(y(i2));
                i34Var.setUnderlineColor(y(i7));
                lxb.h(i6, iwbVar2, i34Var);
                W();
                i34Var.setDelegate(new u14(this, (byte) 2));
                f44Var.F("", "", true, true, true);
            }
            h24 h24Var = new h24(this, context2, z5);
            this.y0 = h24Var;
            dy6.d0(i4).D(0);
            dy6.d0(i4).z();
            j24 j24Var = new j24(this, context2);
            this.E0 = j24Var;
            y35Var.b(j24Var);
            k24 k24Var = new k24(this);
            this.F0 = k24Var;
            j24Var.setLayoutManager(k24Var);
            k24Var.O = new l24(this);
            j24Var.setPadding(0, bm.M(36.0f), 0, bm.M(44.0f));
            j24Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = h24Var;
            arrayList.add(obj3);
            this.A0 = new v44(this, context2);
            s44 s44Var = new s44(this, context2);
            this.z0 = s44Var;
            j24Var.setAdapter(s44Var);
            j24Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final a54 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    a54 a54Var = this.b;
                    switch (b) {
                        case 0:
                            yy2 e = yy2.e();
                            n34 n34Var2 = a54Var.Q;
                            a54Var.getMeasuredHeight();
                            return e.i(motionEvent, n34Var2, null, a54Var.h2, iwbVar2);
                        case 1:
                            return yy2.e().i(motionEvent, a54Var.i0, a54Var.n0, a54Var.h2, iwbVar2);
                        default:
                            yy2 e2 = yy2.e();
                            j24 j24Var2 = a54Var.E0;
                            a54Var.getMeasuredHeight();
                            return e2.i(motionEvent, j24Var2, a54Var.B0, a54Var.h2, iwbVar2);
                    }
                }
            });
            ?? r4 = new ve9(this) {
                public final a54 b;

                {
                    this.b = this;
                }

                @Override
                public final void d(int i8, View view2) {
                    int i9;
                    String str;
                    byte b = r2;
                    a54 a54Var = this.b;
                    switch (b) {
                        case 0:
                            e24 e24Var2 = a54Var.i0;
                            f44 f44Var2 = a54Var.k0;
                            f44 f44Var3 = a54Var.o0;
                            if (a54Var.u1 != null) {
                                f44Var3.getClass();
                                ArrayList arrayList3 = f44Var3.y;
                                if (e24Var2.getAdapter() == f44Var3) {
                                    if (i8 >= 0) {
                                        int i10 = f44Var3.I;
                                        if (i8 < i10) {
                                            a54Var.u1.u(view2, a54Var.j1.get(i8), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i10 > 0) {
                                            i9 = (i8 - i10) - 1;
                                        } else {
                                            i9 = i8;
                                        }
                                        if (i9 >= 0 && i9 < arrayList3.size()) {
                                            a54Var.u1.u(view2, arrayList3.get(i9), null, f44Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (e24Var2.getAdapter() == f44Var2 && i8 >= 0 && i8 < f44Var2.y.size()) {
                                    a54Var.u1.u(view2, f44Var2.y.get(i8), f44Var2.x, f44Var2.n, true, 0, 0);
                                    a54Var.X();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            mf9 adapter = a54Var.E0.getAdapter();
                            v44 v44Var = a54Var.A0;
                            if (adapter == v44Var) {
                                str = v44Var.O;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof ibb) {
                                ibb ibbVar = (ibb) view2;
                                if (ibbVar.getSticker() != null && pa7.X3(ibbVar.getSticker()) && !njc.h(k5.a(a54Var.d1).a).p()) {
                                    yy2.e().n(ibbVar);
                                    return;
                                }
                                yy2.e().k();
                                if (!ibbVar.r) {
                                    ibbVar.r = true;
                                    ibbVar.n = 0.5f;
                                    ibbVar.y = 0L;
                                    hbb hbbVar = ibbVar.a;
                                    hbbVar.setAlpha(0.5f * ibbVar.I);
                                    hbbVar.invalidate();
                                    ibbVar.s = System.currentTimeMillis();
                                    ibbVar.invalidate();
                                    a54Var.u1.x(ibbVar, ibbVar.getSticker(), str2, ibbVar.getParentObject(), ibbVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.B0 = r4;
            j24Var.setOnItemClickListener((ve9) r4);
            lxb.l(j24Var, 21, i6, iwbVar2);
            h24Var.addView(j24Var);
            this.b0 = new z17(j24Var, k24Var);
            m24 m24Var = new m24(this, context2);
            this.H0 = m24Var;
            h24Var.addView(m24Var, new FrameLayout.LayoutParams(-1, bm.h1() + M));
            ls4 ls4Var2 = new ls4(context2, iwbVar2);
            this.I0 = ls4Var2;
            ls4Var2.setVisibility(8);
            ls4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final a54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    o44 o44Var;
                    byte b = r2;
                    a54 a54Var = this.b;
                    switch (b) {
                        case 0:
                            a44 a44Var = a54Var.T;
                            v34 v34Var = a44Var.c;
                            int childCount = v34Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((ks4) v34Var.getChildAt(i72)).a(false, true);
                            }
                            a44Var.d = 0L;
                            a44Var.G.b.a(false, true);
                            a44Var.f();
                            return;
                        case 1:
                            v44 v44Var = a54Var.A0;
                            v34 v34Var2 = v44Var.c;
                            int childCount2 = v34Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((ks4) v34Var2.getChildAt(i8)).a(false, true);
                            }
                            v44Var.d = 0L;
                            v44Var.R.a.a(false, true);
                            v44Var.f();
                            return;
                        case 2:
                            b44 b44Var = a54Var.u1;
                            if (b44Var != null) {
                                b44Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = a54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                o44Var = a54Var.W;
                            } else if (currentItem == 1) {
                                o44Var = a54Var.p0;
                            } else {
                                o44Var = a54Var.H0;
                            }
                            if (o44Var != null) {
                                m44 m44Var = o44Var.d;
                                m44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                m44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                m44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            h24Var.addView(ls4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            n24 n24Var = new n24(this, context2, iwbVar2, eVar, z10);
            this.C0 = n24Var;
            n24Var.setDragEnabled(true);
            n24Var.setWillNotDraw(false);
            n24Var.setType(t2aVar);
            n24Var.setUnderlineHeight(j24Var.canScrollVertically(-1) ? bm.h1() : 0);
            n24Var.setIndicatorColor(y(i2));
            n24Var.setUnderlineColor(y(i7));
            if (viewGroup != null && z10) {
                o24 o24Var = new o24(this, context2);
                this.D0 = o24Var;
                o24Var.addView(n24Var, k1f.e(-1, 36, 51));
                viewGroup.addView(o24Var, k1f.c(-2.0f, -1));
            } else {
                h24Var.addView(n24Var, k1f.e(-1, 36, 51));
            }
            Y(true);
            n24Var.setDelegate(new u14(this, (byte) 4));
            j24Var.setOnScrollListener(new z44(this, 0));
            js4 js4Var2 = new js4(context2, iwbVar2);
            this.O = js4Var2;
            pu puVar2 = new pu(context2, iwbVar2, (byte) 15);
            this.N = puVar2;
            puVar2.setVisibility(8);
            puVar2.addView(js4Var2, k1f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            h24Var.addView(puVar2, k1f.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        p24 p24Var = new p24(this, context2);
        this.h = p24Var;
        p24Var.b(new q35(y35Var, p24Var));
        p24Var.setOverScrollMode(2);
        u34 u34Var = new u34(this);
        this.M0 = u34Var;
        p24Var.setAdapter(u34Var);
        q24 q24Var = new q24(this, context2);
        this.y = q24Var;
        q24Var.setHapticFeedbackEnabled(true);
        q24Var.setImageResource(2131232766);
        int u = z7 ? u(0.6f) : y(nwb.Jf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        q24Var.setColorFilter(new PorterDuffColorFilter(u, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        q24Var.setScaleType(scaleType);
        q24Var.setContentDescription(kh6.M0(2131754916, null));
        q24Var.setFocusable(true);
        q24Var.setOnClickListener(new Object());
        w7f.a(q24Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (bm.h1() / bm.p) + 40.0f));
        } else {
            addView(frameLayout, k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, bm.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, k1f.e(-1, 48, 80));
            frameLayout3.addView(q24Var, k1f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.E = imageView;
                imageView.setImageResource(2131232769);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? u(0.6f) : y(nwb.Jf), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(kh6.M0(2131745159, null));
                w7f.a(imageView);
                frameLayout3.addView(imageView, k1f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final a54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        o44 o44Var;
                        byte b = r2;
                        a54 a54Var = this.b;
                        switch (b) {
                            case 0:
                                a44 a44Var = a54Var.T;
                                v34 v34Var = a44Var.c;
                                int childCount = v34Var.getChildCount();
                                for (int i72 = 0; i72 < childCount; i72++) {
                                    ((ks4) v34Var.getChildAt(i72)).a(false, true);
                                }
                                a44Var.d = 0L;
                                a44Var.G.b.a(false, true);
                                a44Var.f();
                                return;
                            case 1:
                                v44 v44Var = a54Var.A0;
                                v34 v34Var2 = v44Var.c;
                                int childCount2 = v34Var2.getChildCount();
                                for (int i8 = 0; i8 < childCount2; i8++) {
                                    ((ks4) v34Var2.getChildAt(i8)).a(false, true);
                                }
                                v44Var.d = 0L;
                                v44Var.R.a.a(false, true);
                                v44Var.f();
                                return;
                            case 2:
                                b44 b44Var = a54Var.u1;
                                if (b44Var != null) {
                                    b44Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = a54Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    o44Var = a54Var.W;
                                } else if (currentItem == 1) {
                                    o44Var = a54Var.p0;
                                } else {
                                    o44Var = a54Var.H0;
                                }
                                if (o44Var != null) {
                                    m44 m44Var = o44Var.d;
                                    m44Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    m44Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    m44Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            q28 q28Var = new q28(context2, iwbVar2);
            this.x = q28Var;
            q28Var.setViewPager(p24Var);
            q28Var.setShouldExpand(false);
            q28Var.setIndicatorHeight(bm.M(3.0f));
            q28Var.setIndicatorColor(vo2.o(y(nwb.Gf), 20));
            q28Var.setUnderlineHeight(0);
            q28Var.setTabPaddingLeftRight(bm.M(11.0f));
            q28Var.setPadding(bm.M(4.0f), bm.M(11.0f), bm.M(4.0f), bm.M(11.0f));
            frameLayout3.addView(q28Var, k1f.e(-2, 48, 81));
            q28Var.setOnPageChangeListener(new s24(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.F = imageView2;
            imageView2.setImageResource(2131232768);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? u(0.6f) : y(nwb.Jf), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(kh6.M0(2131745500, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, k1f.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final a54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    o44 o44Var;
                    byte b = r2;
                    a54 a54Var = this.b;
                    switch (b) {
                        case 0:
                            a44 a44Var = a54Var.T;
                            v34 v34Var = a44Var.c;
                            int childCount = v34Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((ks4) v34Var.getChildAt(i72)).a(false, true);
                            }
                            a44Var.d = 0L;
                            a44Var.G.b.a(false, true);
                            a44Var.f();
                            return;
                        case 1:
                            v44 v44Var = a54Var.A0;
                            v34 v34Var2 = v44Var.c;
                            int childCount2 = v34Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((ks4) v34Var2.getChildAt(i8)).a(false, true);
                            }
                            v44Var.d = 0L;
                            v44Var.R.a.a(false, true);
                            v44Var.f();
                            return;
                        case 2:
                            b44 b44Var = a54Var.u1;
                            if (b44Var != null) {
                                b44Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = a54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                o44Var = a54Var.W;
                            } else if (currentItem == 1) {
                                o44Var = a54Var.p0;
                            } else {
                                o44Var = a54Var.H0;
                            }
                            if (o44Var != null) {
                                m44 m44Var = o44Var.d;
                                m44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                m44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                m44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, k1f.d(56, 48.0f, (kh6.a0 ? 3 : i3) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            pg0 h0 = nwb.h0(bm.M(56.0f), y(i6), y(i6));
            w7f.a(q24Var);
            q24Var.setPadding(0, 0, bm.M(2.0f), 0);
            q24Var.setBackground(h0);
            q24Var.setContentDescription(kh6.M0(2131754916, null));
            q24Var.setFocusable(true);
            frameLayout3.addView(q24Var, k1f.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(p24Var, 0, k1f.e(-1, -1, 51));
        ac acVar = new ac(context2, (byte) 18);
        this.O0 = acVar;
        int M2 = bm.M(6.0f);
        int i8 = nwb.hg;
        ShapeDrawable b0 = nwb.b0(M2, y(i8));
        hxb M3 = lxb.M(i8);
        acVar.setBackground(b0);
        lxb.j(acVar, b0, M3, null, iwbVar2);
        lxb.X(acVar, nwb.gg, iwbVar2);
        acVar.setPadding(bm.M(12.0f), bm.M(7.0f), bm.M(12.0f), bm.M(7.0f));
        char c = 16;
        acVar.setGravity(16);
        acVar.setTextSize(1, 14.0f);
        acVar.setVisibility(4);
        addView(acVar, k1f.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = bm.M(bm.R1() ? 40.0f : 32.0f);
        Field field = oz3.f;
        oz3 oz3Var = new oz3(new nz3(context2, iwbVar2));
        Field field2 = oz3.f;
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
            oz3.f = field2;
        }
        if (field2 != null) {
            try {
                oz3Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(oz3Var);
                oz3.f.set(oz3Var, oz3.g);
            } catch (Exception unused3) {
                oz3Var.a = null;
            }
        }
        this.C1 = oz3Var;
        oz3Var.c.setOnSelectionUpdateListener(new ka2(this, (byte) 24));
        this.B1 = xi7.d1().getInt("selected_page", 0);
        HashMap hashMap = dy3.h;
        if (!dy3.k) {
            dy3.k = true;
            SharedPreferences d1 = xi7.d1();
            try {
                hashMap.clear();
                if (d1.contains("emojis")) {
                    String string = d1.getString("emojis", "");
                    if (string != null && string.length() > 0) {
                        String[] split = string.split(",");
                        int length = split.length;
                        int i9 = 0;
                        while (i9 < length) {
                            String[] split2 = split[i9].split("=");
                            long longValue = Utilities.A(split2[0]).longValue();
                            char c2 = c;
                            StringBuilder sb = new StringBuilder();
                            String[] strArr = split;
                            int i10 = length;
                            int i11 = 0;
                            while (i11 < 4) {
                                int i12 = i11;
                                sb.insert(0, (char) longValue);
                                longValue >>= c2;
                                if (longValue == 0) {
                                    break;
                                }
                                i11 = i12 + 1;
                            }
                            if (sb.length() > 0) {
                                hashMap.put(sb.toString(), Utilities.z(split2[1]));
                            }
                            i9++;
                            c = c2;
                            split = strArr;
                            length = i10;
                        }
                    }
                    d1.edit().remove("emojis").commit();
                    dy3.r();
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
                    int i13 = 0;
                    while (true) {
                        String[] strArr2 = dy3.o;
                        if (i13 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i13], Integer.valueOf(strArr2.length - i13));
                        i13++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    dy3.r();
                }
                dy3.s();
            } catch (Exception e) {
                mf4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        dy3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z12 = true;
                mf4.g(e2, true);
                k34Var2 = k34Var4;
                z11 = false;
            }
        }
        k34Var2 = k34Var4;
        z11 = false;
        z12 = true;
        k34Var2.F(z11);
        I(z12, z2, z3, z11);
        if (Build.VERSION.SDK_INT >= 31) {
            et3 et3Var = new et3(z11);
            this.k2 = et3Var;
            y35Var.a(et3Var);
            v45 v45Var = new v45(null);
            v45Var.f = s45Var;
            v45Var.d = et3Var;
            v45Var.e = -2;
            sm0Var = new sm0(v45Var, v45Var, v45Var);
            sm0Var.k = true;
            int M4 = bm.M(be6.e(262144) ? 8.0f : 48.0f);
            sm0Var.d = M4;
            sm0Var.e = M4;
            sm0Var.j = y35Var;
        } else {
            s45 s45Var3 = s45Var;
            sm0Var = new sm0(s45Var3, s45Var3, s45Var3);
            sm0Var.j = y35Var;
            this.k2 = null;
        }
        this.l2 = new us0(this, (byte) 4);
        setBlurredBackgroundDrawableFactory(sm0Var);
        y35Var.i(this);
        y35Var.a = new u14(this, (byte) 0);
    }

    public static String a(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (ot2.c(str) != null) {
            if (ot2.c(str) == null) {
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
        if (dy3.b(str)) {
            str = lu2.m(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = lu2.m(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = lu2.m(3, 0, str);
        } else {
            str3 = null;
        }
        String i = k10.i(str, str2);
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

    public final void A() {
        t7d t7dVar = this.M2;
        if (t7dVar != null) {
            t7dVar.a();
            this.M2 = null;
        }
        t7d t7dVar2 = this.N2;
        if (t7dVar2 != null) {
            t7dVar2.a();
            this.N2 = null;
            this.O2 = false;
        }
    }

    public final void B(boolean z, boolean z2) {
        n44 n44Var;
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
        p24 p24Var = this.h;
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
                if (p24Var.getCurrentItem() != 2) {
                    p24Var.x(2, false);
                }
                n24 n24Var = this.C0;
                if (n24Var != null) {
                    this.T0 = true;
                    int i3 = this.H1;
                    if (i3 >= 0) {
                        n24Var.m(i3);
                    } else {
                        int i4 = this.G1;
                        if (i4 >= 0) {
                            n24Var.m(i4);
                        } else {
                            n24Var.m(this.F1);
                        }
                    }
                    this.T0 = false;
                    this.F0.g1(0, 0);
                }
            } else if (i2 == 2) {
                L(false, false);
                Q(false, false);
                if (p24Var.getCurrentItem() != 1) {
                    p24Var.x(1, false);
                }
                i34 i34Var = this.q0;
                if (i34Var != null) {
                    i34Var.m(0);
                }
                g24 g24Var = this.p0;
                if (g24Var != null && (n44Var = g24Var.r) != null) {
                    n44Var.P1(null);
                }
            }
        } else {
            L(true, false);
            Q(false, false);
            if (p24Var.getCurrentItem() != 0) {
                p24Var.x(0, !z);
            }
            if (z2) {
                bm.g3(new t14(this, (byte) 3), 350L);
            }
        }
        M(true);
    }

    public final void C() {
        s44 s44Var = this.z0;
        if (s44Var != null) {
            s44Var.f();
        }
        v44 v44Var = this.A0;
        if (v44Var != null) {
            v44Var.f();
        }
        if (yy2.e().E) {
            yy2.e().b();
        }
        yy2.e().k();
    }

    public final void E(int i) {
        b44 b44Var = this.u1;
        if ((b44Var != null && b44Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView x = x(i);
        this.R0[i] = 0;
        x.setTranslationY(0.0f);
    }

    public final void F(int i, int i2) {
        b34 b34Var = this.R;
        View m = b34Var.m(i);
        int K0 = b34Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > b34Var.J * 9.0f) || !bna.c()) {
            if (b34Var.K0() < i) {
                i3 = 0;
            }
            z17 z17Var = this.c0;
            z17Var.b = i3;
            z17Var.n(i, i2, false, false);
            return;
        }
        this.K0 = true;
        oy3 oy3Var = new oy3((byte) 1, this.Q.getContext(), this);
        oy3Var.a = i;
        oy3Var.p = i2;
        b34Var.v0(oy3Var);
    }

    public final void G(int i, int i2) {
        k24 k24Var = this.F0;
        View m = k24Var.m(i);
        int K0 = k24Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (k24Var.K0() < i) {
                i3 = 0;
            }
            z17 z17Var = this.b0;
            z17Var.b = i3;
            z17Var.n(i, i2, false, false);
            return;
        }
        this.K0 = true;
        this.E0.C0(i);
    }

    public final void H(j44 j44Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        b44 b44Var;
        m41 m41Var;
        if (j44Var != null) {
            if (j44Var.getSpan() != null) {
                if (this.u1 != null) {
                    long j = j44Var.getSpan().documentId;
                    TLRPC.Document document = j44Var.getSpan().document;
                    o34 o34Var = j44Var.e;
                    if (o34Var != null && o34Var.i) {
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
                            o34 o34Var2 = (o34) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = o34Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) o34Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) o34Var2.c.get(i2);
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
                        str4 = pa7.U(document);
                    } else {
                        str4 = null;
                    }
                    if (!pa7.n3(document) && !njc.h(i3).p() && (((b44Var = this.u1) == null || !b44Var.h()) && !this.V0 && !z)) {
                        M(false);
                        e eVar = this.Z1;
                        if (eVar != null) {
                            m41Var = m41.b0(eVar);
                        } else {
                            m41Var = new m41(this.r, this.a2);
                        }
                        if (!this.i2 && eVar != null) {
                            m41Var.K(2131624188, bm.V2(kh6.M0(2131743451, null)), kh6.M0(2131747483, null), new t14(this, (byte) 5)).j();
                        } else {
                            m41Var.r(document, bm.V2(kh6.M0(2131743452, null)), kh6.M0(2131746701, null), new t14(this, (byte) 4)).j();
                        }
                        this.i2 = !this.i2;
                        return;
                    }
                    this.D2 = SystemClock.elapsedRealtime();
                    M(true);
                    d("animated_" + j);
                    this.u1.w(j, document, str4, j44Var.c);
                    return;
                }
                return;
            }
            this.D2 = SystemClock.elapsedRealtime();
            M(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) j44Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!j44Var.c && (str3 = (String) dy3.j.get(str2)) != null) {
                    str2 = a(str2, str3);
                }
                d(str2);
                b44 b44Var2 = this.u1;
                if (b44Var2 != null) {
                    b44Var2.m(dy3.c(str2));
                    return;
                }
                return;
            }
            b44 b44Var3 = this.u1;
            if (b44Var3 != null) {
                b44Var3.m(dy3.c(str));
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
            if (((w44) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((w44) arrayList2.get(i));
            }
            if (((w44) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((w44) arrayList2.get(i));
            }
            if (((w44) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((w44) arrayList2.get(i));
            }
            i++;
        }
        q28 q28Var = this.x;
        if (q28Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            bm.W3(q28Var, z5, 1.0f, true, z4);
        }
        p24 p24Var = this.h;
        if (p24Var != null) {
            p24Var.setAdapter(null);
            p24Var.setAdapter(this.M0);
            if (q28Var != null) {
                q28Var.setViewPager(p24Var);
            }
        }
    }

    public final void J(final js4 js4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        v44 v44Var;
        a44 a44Var;
        if (stickerSet != null) {
            if (!z || (a44Var = this.T) == null || a44Var.d == stickerSet.id) {
                if (!z && (v44Var = this.A0) != null && v44Var.d != stickerSet.id) {
                    return;
                }
                final boolean D0 = dy6.d0(this.d1).D0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (D0) {
                    if (z3) {
                        G = kh6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = kh6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = kh6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = kh6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = kh6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = kh6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                js4Var.i(G, z2, true);
                js4Var.m0.a(!D0, z2);
                js4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        a54 a54Var = a54.this;
                        dy6 d0 = dy6.d0(a54Var.d1);
                        Context context = a54Var.getContext();
                        if (D0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = a54Var.Z1;
                        FrameLayout frameLayout = a54Var.s;
                        js4 js4Var2 = js4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        d0.j2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new xea(a54Var, js4Var2, tLObject2, stickerSet2, document2, z6), false);
                        a54Var.J(js4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void K(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        q28 q28Var = this.x;
        if (q28Var != null) {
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
            LinearLayout linearLayout = q28Var.d;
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
                p24 p24Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && p24Var.getCurrentItem() != 0) {
                        L(true, true);
                        Q(false, true);
                        p24Var.x(0, false);
                    }
                } else if (i2 != 0 && p24Var.getCurrentItem() != 1) {
                    L(false, true);
                    Q(false, true);
                    p24Var.x(1, false);
                }
            }
        }
    }

    public final void L(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        q24 q24Var = this.y;
        Object tag = q24Var.getTag();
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
            q24Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    q24Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.G = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(q24Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(q24Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(q24Var, View.SCALE_Y, f5));
                this.G.setDuration(200L);
                this.G.setInterpolator(t63.g);
                this.G.addListener(new x24(this, z, (byte) 0));
                this.G.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            q24Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            q24Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            q24Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            q24Var.setVisibility(i);
        }
    }

    public final void M(boolean z) {
        Integer num;
        this.I = 0.0f;
        b44 b44Var = this.u1;
        if (b44Var != null && b44Var.z()) {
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
            this.a0.setInterpolator(t63.g);
            this.a0.addListener(new ni2(this, (byte) 19));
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
            gb5 v = v(i);
            int K0 = v.K0();
            if (z) {
                if (K0 == 1 || K0 == 2) {
                    v.m0(0);
                    E(i);
                }
            } else if (K0 == 0) {
                v.g1(0, 0);
            }
        }
    }

    public final void P(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Chat M0 = xi7.s1(this.d1).M0(Long.valueOf(this.v1));
        if (M0 != null) {
            ac acVar = this.O0;
            if (z) {
                if (!we2.N(M0) && (tL_chatBannedRights = M0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.Z1;
                    if (!(eVar instanceof kw1) || !((kw1) eVar).V4()) {
                        if (z2) {
                            acVar.setText(kh6.M0(2131749301, null));
                        } else if (z3) {
                            acVar.setText(kh6.M0(2131749300, null));
                        } else {
                            acVar.setText(kh6.M0(2131749294, null));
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
                            acVar.setText(kh6.M0(2131753928, null));
                        } else if (z3) {
                            acVar.setText(kh6.M0(2131753954, null));
                        } else {
                            acVar.setText(kh6.M0(2131753919, null));
                        }
                    } else {
                        if (z2) {
                            acVar.setText(kh6.a0("AttachPlainRestricted", null, 2131753929, kh6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            acVar.setText(kh6.a0("AttachGifRestricted", null, 2131753955, kh6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            acVar.setText(kh6.a0("AttachStickersRestricted", null, 2131753920, kh6.v(tL_chatBannedRights3.until_date)));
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
            z14 z14Var = this.Q2;
            if (z14Var != null) {
                bm.r(z14Var);
            }
            if (z) {
                z14 z14Var2 = new z14(this, z2, z3, (byte) 0);
                this.Q2 = z14Var2;
                bm.g3(z14Var2, 3500L);
            }
            this.P2.setDuration(320L);
            this.P2.setInterpolator(t63.h);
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
                this.H.setInterpolator(t63.g);
                this.H.addListener(new x24(this, z, (byte) 1));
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
        e24 e24Var = this.i0;
        if (e24Var != null) {
            int childCount = e24Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = e24Var.getChildAt(i);
                if (childAt instanceof cz2) {
                    ImageReceiver photoImage = ((cz2) childAt).getPhotoImage();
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
        o44 o44Var;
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
        h14 h14Var;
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
            int i = nwb.zf;
            setBackgroundColor(y(i));
            if (this.e0) {
                view.setBackgroundColor(y(i));
            }
        } else {
            Drawable background = getBackground();
            int y16 = y(nwb.zf);
            if (background != null && (background != this.G2 || y16 != this.H2)) {
                this.G2 = background;
                this.H2 = y16;
                background.setColorFilter(new PorterDuffColorFilter(y16, PorterDuff.Mode.MULTIPLY));
            }
        }
        f34 f34Var = this.J;
        if (f34Var != null) {
            if (this.v0) {
                f34Var.setBackgroundColor(y(nwb.zf));
                this.P.setBackgroundColor(y(nwb.Cf));
            } else {
                f34Var.setBackground(null);
            }
        }
        oz3 oz3Var = this.C1;
        if (oz3Var != null) {
            oz3Var.c.a();
        }
        int i2 = 0;
        while (true) {
            o44Var = this.W;
            z = this.j2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                o44Var = this.H0;
            } else if (i2 != 1) {
                o44Var = this.p0;
            }
            if (o44Var != null) {
                m44 m44Var = o44Var.d;
                FrameLayout frameLayout = o44Var.n;
                boolean z4 = this.v0;
                View view2 = o44Var.f;
                if (z4) {
                    view2.setBackgroundColor(y(nwb.zf));
                } else {
                    view2.setBackground(null);
                }
                o44Var.e.setBackgroundColor(y(nwb.Cf));
                b4a b4aVar = o44Var.c;
                if (z) {
                    y12 = u(0.4f);
                } else {
                    y12 = y(nwb.Bf);
                }
                b4aVar.a(y12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    y13 = u(0.06f);
                } else {
                    y13 = y(nwb.Af);
                }
                nwb.C1(y13, background2);
                frameLayout.invalidate();
                if (z) {
                    y14 = u(0.45f);
                } else {
                    y14 = y(nwb.Bf);
                }
                m44Var.setHintTextColor(y14);
                if (z) {
                    y15 = u(0.8f);
                } else {
                    y15 = y(nwb.G6);
                }
                m44Var.setTextColor(y15);
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(y(nwb.Sf));
        }
        n34 n34Var = this.Q;
        if (n34Var != null) {
            n34Var.setGlowColor(y(nwb.zf));
        }
        j24 j24Var = this.E0;
        if (j24Var != null) {
            j24Var.setGlowColor(y(nwb.zf));
        }
        n24 n24Var = this.C0;
        if (n24Var != null) {
            n24Var.setIndicatorColor(y(nwb.If));
            n24Var.setUnderlineColor(y(nwb.Cf));
            if (this.v0) {
                n24Var.setBackgroundColor(y(nwb.zf));
            } else {
                n24Var.setBackground(null);
            }
        }
        i34 i34Var = this.q0;
        if (i34Var != null) {
            i34Var.setIndicatorColor(y(nwb.If));
            i34Var.setUnderlineColor(y(nwb.Cf));
            if (this.v0) {
                i34Var.setBackgroundColor(y(nwb.zf));
            } else {
                i34Var.setBackground(null);
            }
        }
        if (z) {
            y = u(0.6f);
        } else {
            y = y(nwb.Jf);
        }
        if (y != this.I2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.I2 = y;
        q24 q24Var = this.y;
        if (q24Var != null) {
            if (z2) {
                q24Var.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
            }
            if (o44Var == null) {
                Drawable background3 = q24Var.getBackground();
                int i3 = nwb.zf;
                nwb.H1(background3, y(i3), false);
                nwb.H1(q24Var.getBackground(), y(i3), true);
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
                ((ShapeDrawable) acVar.getBackground()).getPaint().setColor(y(nwb.hg));
                acVar.invalidate();
            }
            acVar.setTextColor(y(nwb.gg));
        }
        f44 f44Var = this.k0;
        if (f44Var != null) {
            h44 h44Var = f44Var.e;
            int i4 = nwb.Df;
            int y17 = y(i4);
            if (y17 != this.J2) {
                this.J2 = y17;
                h44Var.a.setColorFilter(new PorterDuffColorFilter(y17, PorterDuff.Mode.MULTIPLY));
            }
            h44Var.b.setTextColor(y(i4));
            h44Var.c.setProgressColor(y(nwb.h6));
        }
        int y18 = y(nwb.Di);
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
                y10 = u(0.4f);
            } else {
                y10 = y(nwb.Ff);
            }
            nwb.E1(drawable, y10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                y11 = u(0.8f);
            } else {
                y11 = y(nwb.Gf);
            }
            nwb.E1(drawable2, y11, true);
            i5++;
        }
        if (f34Var != null && (h14Var = f34Var.y) != null) {
            h14Var.d();
        }
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr2 = this.Z0;
            if (i6 >= drawableArr2.length) {
                break;
            }
            Drawable drawable3 = drawableArr2[i6];
            if (z) {
                y8 = u(0.4f);
            } else {
                y8 = y(nwb.Ef);
            }
            nwb.E1(drawable3, y8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                y9 = u(0.8f);
            } else {
                y9 = y(nwb.Gf);
            }
            nwb.E1(drawable4, y9, true);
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
                y6 = u(0.4f);
            } else {
                y6 = y(nwb.Ef);
            }
            nwb.E1(drawable5, y6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                y7 = u(0.8f);
            } else {
                y7 = y(nwb.Gf);
            }
            nwb.E1(drawable6, y7, true);
            i7++;
        }
        bwb bwbVar = this.b2;
        if (bwbVar != null) {
            if (z) {
                y4 = u(0.4f);
            } else {
                y4 = y(nwb.Ff);
            }
            nwb.E1(bwbVar, y4, false);
            if (z) {
                y5 = u(0.8f);
            } else {
                y5 = y(nwb.Gf);
            }
            nwb.E1(bwbVar, y5, true);
        }
        bwb bwbVar2 = this.c2;
        if (bwbVar2 != null) {
            if (z) {
                y2 = u(0.4f);
            } else {
                y2 = y(nwb.If);
            }
            nwb.E1(bwbVar2, y2, false);
            if (z) {
                y3 = u(0.8f);
            } else {
                y3 = y(nwb.If);
            }
            nwb.E1(bwbVar2, y3, true);
        }
    }

    public final void U() {
        n34 n34Var = this.Q;
        if (n34Var != null) {
            for (int i = 0; i < n34Var.getChildCount(); i++) {
                View childAt = n34Var.getChildAt(i);
                if (childAt instanceof s34) {
                    ((s34) childAt).a(true);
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
                k34 k34Var = this.S;
                int i4 = k34Var.c;
                ArrayList arrayList = k34Var.y;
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
                        String[][] strArr = wz3.f;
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
                        ArrayList<o34> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                o34 o34Var = (o34) this.r1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = o34Var.b.id;
                                    if (j == j2 && (!o34Var.g || (!o34Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = wz3.a;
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
        n44 n44Var;
        int i2;
        boolean z3;
        boolean z4;
        i34 i34Var = this.q0;
        int currentPosition = i34Var.getCurrentPosition();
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
        i34Var.d(false);
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        Drawable[] drawableArr = this.a1;
        if (!isEmpty) {
            this.s0 = 0;
            i34Var.b(0, drawableArr[0]).setContentDescription(kh6.M0(2131746030, null));
            i = 1;
        } else {
            i = 0;
        }
        this.t0 = i;
        i34Var.b(1, drawableArr[1]).setContentDescription(kh6.M0(2131750792, null));
        this.u0 = i + 1;
        Typeface typeface = bm.a;
        int i4 = this.d1;
        ArrayList arrayList = xi7.s1(i4).A3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            zx3 g = dy3.g(str);
            if (g != null) {
                TLRPC.Document V = dy6.d0(i4).V(str);
                String k = op9.k(i5 + 3, "tab");
                int i6 = i34Var.y;
                i34Var.y = i6 + 1;
                gcb gcbVar = (gcb) i34Var.n.get(k);
                if (gcbVar != null) {
                    i34Var.g(k, gcbVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    gcbVar = new gcb(i34Var.getContext(), 2);
                    gcbVar.setFocusable(true);
                    gcbVar.setOnClickListener(new zt8(i34Var, (byte) 16));
                    gcbVar.setExpanded(i34Var.g0);
                    gcbVar.a(i34Var.j0);
                    i34Var.e.addView(gcbVar, i6);
                }
                gcbVar.d = false;
                gcbVar.setTag(2131296463, Integer.valueOf(i6));
                gcbVar.setTag(2131296593, g);
                gcbVar.setTag(2131296587, V);
                if (i6 == i34Var.E) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                gcbVar.setSelected(z4);
                i34Var.h.put(k, gcbVar);
                gcbVar.setContentDescription(str);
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
        i34Var.h();
        i34Var.q();
        if (z && isEmpty) {
            i34Var.m(this.t0);
            g24 g24Var = this.p0;
            if (g24Var != null && (n44Var = g24Var.r) != null) {
                n44Var.P1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = aqc.a;
        if (i34Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    i34Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                i34Var.k(i7 - 1, 0);
            }
        }
    }

    public final void X() {
        f44 f44Var;
        int size = this.j1.size();
        long p = dy6.p(Integer.MAX_VALUE, this.j1);
        ArrayList arrayList = new ArrayList(dy6.d0(this.d1).j0);
        this.j1 = arrayList;
        long p2 = dy6.p(Integer.MAX_VALUE, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            W();
        }
        if ((size != this.j1.size() || p != p2) && (f44Var = this.o0) != null) {
            f44Var.f();
        }
    }

    public final void Y(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        iwb iwbVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final n24 n24Var = this.C0;
        if (n24Var != null) {
            bxb bxbVar = n24Var.e;
            if (n24Var.s != null) {
                return;
            }
            this.G1 = -2;
            this.H1 = -2;
            this.I1 = -2;
            this.J1 = -2;
            final byte b2 = 0;
            this.f0 = false;
            this.F1 = 0;
            int currentPosition = n24Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.z1.size() != 0 || this.A1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            n24Var.d(z2);
            int i2 = this.d1;
            dy6 d0 = dy6.d0(i2);
            SharedPreferences sharedPreferences = xi7.s1(i2).b4;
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
            y44 y44Var = this.G0;
            if (y44Var != null) {
                y44Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            iwb iwbVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (d0.v0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                gcb c = n24Var.c(i, drawableArr[i]);
                c.h.setText(kh6.M0(2131750789, null));
                c.setContentDescription(kh6.M0(2131750791, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                gcb c2 = n24Var.c(1, drawableArr[1]);
                c2.h.setText(kh6.M0(2131750796, null));
                c2.setContentDescription(kh6.M0(2131750799, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                gcb c3 = n24Var.c(0, drawableArr[0]);
                c3.h.setText(kh6.M0(2131746029, null));
                c3.setContentDescription(kh6.M0(2131746030, null));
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
            ArrayList w0 = xi7.s1(i2).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = xi7.s1(i2).b4.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(this.K1.id));
                if (M0 != null && this.K1.stickerset != null && we2.N(M0)) {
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
                    TLRPC.Chat M02 = xi7.s1(i2).M0(Long.valueOf(this.K1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + M02.id;
                        int i10 = n24Var.y;
                        n24Var.y = i10 + 1;
                        gcb gcbVar = (gcb) n24Var.n.get(str);
                        if (gcbVar != null) {
                            n24Var.g(str, gcbVar, i10);
                        } else {
                            gcbVar = new gcb(n24Var.getContext(), b2);
                            gcbVar.setFocusable(true);
                            gcbVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    n24 n24Var2 = n24Var;
                                    switch (b3) {
                                        case 0:
                                            n24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            n24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            bxbVar.addView(gcbVar, i10);
                            gcbVar.x = true;
                            zc0 zc0Var = new zc0(iwbVar2);
                            zc0Var.s(bm.M(14.0f));
                            zc0Var.p(M02);
                            int i11 = n24Var.a;
                            lf0 lf0Var = gcbVar.e;
                            lf0Var.setLayerNum(i11);
                            lf0Var.g(M02, zc0Var);
                            lf0Var.setAspectFit(true);
                            gcbVar.setExpanded(n24Var.g0);
                            gcbVar.a(n24Var.j0);
                            gcbVar.h.setText(M02.title);
                        }
                        gcbVar.d = true;
                        gcbVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == n24Var.E) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        gcbVar.setSelected(z5);
                        n24Var.h.put(str, gcbVar);
                    }
                    b = 0;
                    iwbVar = null;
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
                    Object x = hf4.x(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (x == null || tL_messages_stickerSet5.set.gifs) {
                        x = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = n24Var.y;
                    n24Var.y = i13 + 1;
                    gcb gcbVar2 = (gcb) n24Var.n.get(str2);
                    if (gcbVar2 != null) {
                        n24Var.g(str2, gcbVar2, i13);
                    } else {
                        gcbVar2 = new gcb(n24Var.getContext(), 0);
                        gcbVar2.setFocusable(true);
                        gcbVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                n24 n24Var2 = n24Var;
                                switch (b3) {
                                    case 0:
                                        n24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        n24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        gcbVar2.setExpanded(n24Var.g0);
                        gcbVar2.a(n24Var.j0);
                        bxbVar.addView(gcbVar2, i13);
                    }
                    gcbVar2.e.setLayerNum(n24Var.a);
                    b = 0;
                    gcbVar2.d = false;
                    gcbVar2.setTag(x);
                    gcbVar2.setTag(2131296463, Integer.valueOf(i13));
                    gcbVar2.setTag(2131296593, tL_messages_stickerSet5);
                    gcbVar2.setTag(2131296587, document);
                    if (i13 == n24Var.E) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    gcbVar2.setSelected(z4);
                    n24Var.h.put(str2, gcbVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    iwbVar = null;
                    sb.append(kh6.M0(2131754752, null));
                    gcbVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                iwbVar2 = iwbVar;
            }
            n24Var.h();
            n24Var.q();
            if (currentPosition != 0) {
                n24Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Z() {
        boolean z;
        int i;
        o24 o24Var = this.D0;
        n24 n24Var = this.C0;
        if (n24Var != null && o24Var == null && this.u1 != null) {
            n24Var.setTranslationY(this.u1.o() * (-bm.M(50.0f)));
        }
        if (o24Var == null) {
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
        o24Var.setVisibility(i);
        if (z) {
            Rect rect = this.y2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.y0, rect, null);
            float o = this.u1.o() * bm.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.Y1 = false;
            }
            o24Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - o24Var.getTop()) - n24Var.getExpandedOffset()) - o;
            if (o24Var.getTranslationY() != translationY) {
                o24Var.setTranslationY(translationY);
                o24Var.invalidate();
            }
        }
        if (this.Y1 && z && this.Q0) {
            n24Var.i(true, this.X1);
            return;
        }
        this.Y1 = false;
        n24Var.i(false, this.X1);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a54.a0():void");
    }

    @Override
    public final void b(int i) {
        setBottomInset(i);
    }

    @Override
    public final void c(float f) {
        this.r2 = f;
        S();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || dy3.h(str)) {
                dy3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    dy3.s();
                    this.S.F(false);
                }
                dy3.r();
                if (!this.d2) {
                    ArrayList arrayList = this.B2;
                    if (arrayList == null) {
                        this.B2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = dy3.i;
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
        glc glcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = dv7.z0;
        k34 k34Var = this.S;
        t14 t14Var = this.R2;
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
                    bm.r(t14Var);
                    bm.g3(t14Var, 100L);
                    return;
                }
                k34Var.F(false);
            }
        } else if (i == dv7.t3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                k34Var.F(true);
            }
        } else if (i == dv7.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == dv7.B0) {
            a0();
            q28 q28Var = this.x;
            if (q28Var != null) {
                int childCount = q28Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    q28Var.getChildAt(i4).invalidate();
                }
            }
            Y(false);
        } else if (i == dv7.C0) {
            if (k34Var != null) {
                k34Var.F(false);
            }
        } else {
            int i5 = dv7.D0;
            a44 a44Var = this.T;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    v44 v44Var = this.A0;
                    if (v44Var != null && v44Var.d == longValue2 && v44Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        v44Var.f = tL_messages_stickerSet.documents;
                        v44Var.f();
                    }
                    if (a44Var != null && a44Var.d == longValue2 && a44Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        a44Var.f = tL_messages_stickerSet.documents;
                        a44Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.K1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    Y(false);
                }
                HashMap hashMap = this.s1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((glc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (glcVar = (glc) hashMap.remove(l)) != null) {
                    glcVar.a(tL_messages_stickerSet);
                }
                bm.r(t14Var);
                bm.g3(t14Var, 100L);
                return;
            }
            int i6 = dv7.n4;
            n34 n34Var = this.Q;
            if (i == i6) {
                j24 j24Var = this.E0;
                if (j24Var != null) {
                    int childCount2 = j24Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = j24Var.getChildAt(i7);
                        if ((childAt instanceof fcb) || (childAt instanceof ibb)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (n34Var != null) {
                    n34Var.invalidate();
                    int childCount3 = n34Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = n34Var.getChildAt(i8);
                        if (childAt2 instanceof j44) {
                            childAt2.invalidate();
                        }
                    }
                }
                oz3 oz3Var = this.C1;
                if (oz3Var != null) {
                    oz3Var.c.invalidate();
                }
                i34 i34Var = this.q0;
                if (i34Var != null) {
                    bxb bxbVar = i34Var.e;
                    int childCount4 = bxbVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        bxbVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == dv7.M2) {
                if (n34Var != null && this.e0) {
                    if ((this.W.c.k == 2 || n34Var.getAdapter() == a44Var) && !TextUtils.isEmpty(a44Var.w)) {
                        a44Var.E(a44Var.w, true);
                    }
                }
            } else if (i == dv7.k5) {
                if (k34Var != null) {
                    k34Var.F(false);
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
                canvas.drawColor(vo2.o(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float S0 = bm.S0(this.q2);
            if (S0 > 0.0f) {
                int r1 = nwb.r1(S0, y(nwb.zf));
                int i = this.A2;
                GradientDrawable gradientDrawable = this.z2;
                if (i != r1) {
                    gradientDrawable.setColors(new int[]{r1, nwb.r1(0.66f, r1), vo2.o(r1, 0)});
                    this.A2 = r1;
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
        if (i == 2 || w(i).L(0) == null) {
            return;
        }
        y24 y24Var = new y24(getContext(), i2);
        y24Var.a = !z ? 1 : 0;
        v(i).v0(y24Var);
    }

    public final void g(boolean z) {
        if (z) {
            X();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = dy6.d0(i).j0(0, true);
        this.l1 = dy6.d0(i).j0(2, false);
        if (njc.h(i).p()) {
            this.m1 = dy6.d0(i).j0(7, false);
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
        if (xi7.s1(i).N3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (pa7.X3((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (pa7.X3((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            Y(false);
        }
        s44 s44Var = this.z0;
        if (s44Var != null) {
            s44Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<o34> getEmojipacks() {
        ArrayList<o34> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i < arrayList2.size()) {
                o34 o34Var = (o34) arrayList2.get(i);
                boolean z = o34Var.g;
                ArrayList arrayList3 = this.q1;
                if ((!z && (o34Var.f || arrayList3.contains(Long.valueOf(o34Var.b.id)))) || (o34Var.g && !o34Var.f && !arrayList3.contains(Long.valueOf(o34Var.b.id)))) {
                    arrayList.add(o34Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return dy3.i;
        }
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        if (dy3.i.size() != this.C2) {
            this.B2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = dy3.i;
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
        n24 n24Var = this.C0;
        if (n24Var == null) {
            return 0.0f;
        }
        return n24Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        b44 b44Var = this.u1;
        nn0 nn0Var = this.b;
        n34 n34Var = this.Q;
        b24 b24Var = this.W;
        if (b44Var != null && b44Var.z()) {
            ig9 L = n34Var.L(0);
            if (L == null) {
                b24Var.e(true, !z);
            } else {
                if (L.a.getTop() < n34Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                b24Var.e(z2, !z);
            }
            N(false, !z);
            b24Var.setTranslationY(nn0Var.e * bm.M(15.0f));
        } else if (b24Var != null && n34Var != null) {
            ig9 L2 = n34Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            b24Var.setTranslationY((nn0Var.e * bm.M(15.0f)) + i);
            b24Var.e(false, !z);
            i(Math.round(this.J.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.S0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        ig9 L = this.Q.L(0);
        int M = bm.M(38.0f) + i;
        if (M > 0 && (L == null || L.a.getBottom() < M)) {
            z = true;
        }
        N(z, !this.L1);
    }

    public final void j(int i, View view) {
        n34 n34Var;
        ig9 L;
        int i2;
        f34 f34Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            f34Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.g0) {
            b44 b44Var = this.u1;
            if (b44Var == null || !b44Var.z()) {
                if (i > 0 && (n34Var = this.Q) != null && n34Var.getVisibility() == 0 && (L = n34Var.L(0)) != null) {
                    int top = L.a.getTop();
                    if (this.e0) {
                        i2 = this.c1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= n34Var.getPaddingTop()) {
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
                f34Var.setTranslationY(Math.max(-bm.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        g44 g44Var;
        int M0;
        e24 e24Var = this.i0;
        if (e24Var != null && (e24Var.getAdapter() instanceof f44)) {
            f44 f44Var = (f44) e24Var.getAdapter();
            if (!f44Var.s && f44Var.h == 0 && !f44Var.y.isEmpty() && (M0 = (g44Var = this.j0).M0()) != -1 && M0 > g44Var.A() - 5) {
                String str = f44Var.x;
                String str2 = f44Var.r;
                boolean z2 = f44Var.w;
                f44Var.F(str, str2, true, z2, z2);
            }
        }
        b44 b44Var = this.u1;
        g24 g24Var = this.p0;
        if (b44Var != null && b44Var.z()) {
            boolean z3 = false;
            ig9 L = e24Var.L(0);
            if (L == null) {
                g24Var.e(true, !z);
                return;
            }
            if (L.a.getTop() < e24Var.getPaddingTop()) {
                z3 = true;
            }
            g24Var.e(z3, !z);
        } else if (g24Var != null && e24Var != null) {
            g24Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        n24 n24Var = this.C0;
        if (n24Var != null && (K0 = this.F0.K0()) != -1) {
            int i = this.H1;
            if (i <= 0 && (i = this.G1) <= 0) {
                i = this.F1;
            }
            n24Var.k(this.z0.F(K0), i);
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
            mf9 adapter = this.i0.getAdapter();
            f44 f44Var = this.o0;
            if (adapter == f44Var && f44Var.J >= 0 && this.t0 >= 0 && this.s0 >= 0 && (K0 = this.j0.K0()) != -1) {
                if (K0 >= f44Var.J) {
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
        b44 b44Var = this.u1;
        nn0 nn0Var = this.a;
        j24 j24Var = this.E0;
        boolean z2 = false;
        m24 m24Var = this.H0;
        if (b44Var != null && b44Var.z()) {
            ig9 L = j24Var.L(0);
            if (L == null) {
                m24Var.e(true, !z);
            } else {
                if (L.a.getTop() < j24Var.getPaddingTop()) {
                    z2 = true;
                }
                m24Var.e(z2, !z);
            }
            m24Var.setTranslationY(nn0Var.e * bm.M(15.0f));
        } else if (m24Var != null && j24Var != null) {
            ig9 L2 = j24Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            m24Var.setTranslationY((nn0Var.e * bm.M(15.0f)) + i);
            m24Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        ig9 L;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        b44 b44Var = this.u1;
        if ((b44Var == null || !b44Var.z()) && !this.K0) {
            hf9 w = w(i);
            if (i2 > 0 && w != null && w.getVisibility() == 0 && (L = w.L(0)) != null && L.a.getTop() + this.c1 >= w.getPaddingTop()) {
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
        t7d t7dVar = this.M2;
        if (t7dVar != null) {
            t7dVar.a();
            this.M2 = null;
        }
        t7d t7dVar2 = (t7d) new xv0(dv7.f(this.d1), this).b;
        t7dVar2.c(dv7.n4);
        t7dVar2.b(dv7.M2);
        t7dVar2.b(dv7.t3);
        this.M2 = t7dVar2;
        if (this.z0 != null) {
            t7dVar2.b(dv7.z0);
            t7dVar2.b(dv7.Z0);
            t7dVar2.b(dv7.B0);
            t7dVar2.b(dv7.D0);
            t7dVar2.b(dv7.k5);
            bm.f3(new t14(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        oz3 oz3Var = this.C1;
        if (oz3Var != null && oz3Var.isShowing()) {
            oz3Var.dismiss();
        }
        yy2 e = yy2.e();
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
                    int i3 = nwb.zf;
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
            int i4 = nwb.zf;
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
        HashMap hashMap = dy3.a;
        xi7.d1().edit().putBoolean("filled_default", true).commit();
        dy3.h.clear();
        dy3.i.clear();
        dy3.r();
        this.S.F(false);
    }

    public final void q(long j, boolean z) {
        o44 o44Var;
        ra6 ra6Var;
        View view;
        View view2;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        s44 s44Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = dy6.d0(this.d1).p0(j)) != null && (E = (s44Var = this.z0).E(p0)) >= 0 && E < s44Var.b()) {
            G(E, bm.M(48.0f));
        }
        int i4 = 0;
        f44 f44Var = this.k0;
        if (f44Var != null) {
            f44Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            View view3 = this.E0;
            View view4 = this.i0;
            g24 g24Var = this.p0;
            View view5 = this.Q;
            if (i5 == 0) {
                o44Var = this.W;
                ra6Var = this.R;
                view = this.J;
                view2 = view5;
            } else if (i5 == 1) {
                ra6Var = this.j0;
                view = this.q0;
                view2 = view4;
                o44Var = g24Var;
            } else {
                o44Var = this.H0;
                ra6Var = this.F0;
                view = this.C0;
                view2 = view3;
            }
            if (o44Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                n44 n44Var = o44Var.r;
                int i7 = i3;
                o44Var.d.setText("");
                if (n44Var != null) {
                    n44Var.P1(null);
                    n44Var.N1();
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
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view2, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = bm.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o44Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = bm.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.N0.setDuration(200L);
                    this.N0.setInterpolator(t63.h);
                    this.N0.addListener(new k8(this, ra6Var, view2, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (o44Var != g24Var) {
                        o44Var.setTranslationY(bm.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (view2 == view3) {
                        i2 = i6;
                        view2.setPadding(i2, bm.M(36.0f), i2, bm.M(44.0f) + this.q2);
                    } else {
                        i2 = i6;
                        if (view2 == view4) {
                            view2.setPadding(i2, bm.M(40.0f), i2, bm.M(44.0f) + this.q2);
                        } else {
                            if (view2 == view5) {
                                view2.setPadding(bm.M(5.0f), bm.M(36.0f), bm.M(5.0f), bm.M(44.0f) + this.q2);
                            }
                            i2 = 0;
                        }
                    }
                    ra6Var.g1(i2, i2);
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
        s44 s44Var;
        boolean z2 = this.T2;
        this.T2 = z;
        if (z2 && !z) {
            int i = this.B1;
            if (i == 0) {
                k34 k34Var = this.S;
                if (k34Var != null) {
                    k34Var.F(false);
                }
            } else if (i == 1) {
                f44 f44Var = this.o0;
                if (f44Var != null) {
                    f44Var.f();
                }
            } else if (i == 2 && (s44Var = this.z0) != null) {
                s44Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(sm0 sm0Var) {
        iwb iwbVar = this.a2;
        View view = this.y;
        if (view != null) {
            qm0 c = sm0Var.c(view, null, false);
            c.q(v2e.e(iwbVar));
            c.s(bm.M(18.0f));
            c.r(bm.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.F;
        if (view2 != null) {
            qm0 c2 = sm0Var.c(view2, null, false);
            c2.q(v2e.e(iwbVar));
            c2.s(bm.M(18.0f));
            c2.r(bm.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            qm0 c3 = sm0Var.c(view3, null, false);
            c3.q(v2e.e(iwbVar));
            c3.s(bm.M(18.0f));
            c3.r(bm.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.E;
        if (view4 != null) {
            qm0 c4 = sm0Var.c(view4, null, false);
            c4.q(v2e.e(iwbVar));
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

    public void setDelegate(b44 b44Var) {
        this.u1 = b44Var;
    }

    public void setDragListener(h34 h34Var) {
        this.P0 = h34Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        m24 m24Var = this.H0;
        if (m24Var != null) {
            m24Var.d.setEnabled(z);
        }
        g24 g24Var = this.p0;
        if (g24Var != null) {
            g24Var.d.setEnabled(z);
        }
        b24 b24Var = this.W;
        if (b24Var != null) {
            b24Var.d.setEnabled(z);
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
                dy3.s();
                this.S.F(false);
                t7d t7dVar = this.N2;
                int i2 = this.d1;
                if (t7dVar == null) {
                    t7dVar = (t7d) new xv0(dv7.f(i2), this).b;
                    t7dVar.b(dv7.z0);
                    this.N2 = t7dVar;
                }
                if (this.z0 != null) {
                    if (!this.O2) {
                        this.O2 = true;
                        t7dVar.b(dv7.Z0);
                    }
                    Y(false);
                    C();
                }
                g(true);
                g(false);
                dy6.d0(i2).Y0(true, true, false, 0);
                dy6.d0(i2).Y0(false, true, false, 0);
                dy6.d0(i2).Y0(false, true, false, 2);
            }
            t24 t24Var = this.U0;
            if (t24Var != null) {
                t24Var.a();
            }
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            m24 m24Var = this.H0;
            m24Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            m24Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            ls4 ls4Var = this.I0;
            ls4Var.setAlpha(f4);
            ls4Var.setTranslationY((-bm.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            ls4Var.setVisibility(i5);
            pu puVar = this.N;
            puVar.setAlpha(f4);
            puVar.setTranslationY(bm.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            puVar.setVisibility(i6);
            S();
            this.y0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            b24 b24Var = this.W;
            b24Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            b24Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            ls4 ls4Var2 = this.V;
            ls4Var2.setAlpha(f6);
            ls4Var2.setTranslationY((-bm.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            ls4Var2.setVisibility(i3);
            pu puVar2 = this.L;
            puVar2.setAlpha(f6);
            puVar2.setTranslationY(bm.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            puVar2.setVisibility(i6);
            S();
            this.K.invalidate();
        }
    }

    public final int u(float f) {
        return vo2.o(nwb.w0(nwb.Ll, this.a2), (int) (f * 255.0f));
    }

    @Override
    public final void updateColors() {
        try {
            T();
            s45 s45Var = this.m2;
            if (s45Var != null) {
                s45Var.a(y(nwb.d6));
            }
            q28 q28Var = this.x;
            if (q28Var != null) {
                q28Var.setIndicatorColor(vo2.o(y(nwb.Gf), 20));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final gb5 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.j0;
                }
                jh6.j(op9.k(i, "Unexpected argument: "));
                return null;
            }
            return this.R;
        }
        return this.F0;
    }

    public final hf9 w(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.i0;
                }
                jh6.j(op9.k(i, "Unexpected argument: "));
                return null;
            }
            return this.Q;
        }
        return this.E0;
    }

    public final HorizontalScrollView x(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.q0;
                }
                jh6.j(op9.k(i, "Unexpected argument: "));
                return null;
            }
            return this.J;
        }
        return this.C0;
    }

    public final int y(int i) {
        iwb iwbVar = this.a2;
        if (iwbVar != null) {
            return iwbVar.j(i);
        }
        return nwb.x0(null, i, false);
    }

    public final void z() {
        m24 m24Var = this.H0;
        if (m24Var != null) {
            m24Var.a();
        }
        g24 g24Var = this.p0;
        if (g24Var != null) {
            g24Var.a();
        }
        b24 b24Var = this.W;
        if (b24Var != null) {
            b24Var.a();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void D(float f, int i) {
    }
}
