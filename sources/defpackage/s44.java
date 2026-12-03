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
public class s44 extends FrameLayout implements ptb, ta4, as7, at5 {
    public static final int U2 = 0;
    public final n44 A0;
    public final LongSparseArray A1;
    public int A2;
    public final o14 B0;
    public int B1;
    public ArrayList B2;
    public final f24 C0;
    public final fz3 C1;
    public int C2;
    public final g24 D0;
    public final int D1;
    public long D2;
    public final ImageView E;
    public final a24 E0;
    public final int[] E1;
    public final dn0 E2;
    public final ImageView F;
    public final b24 F0;
    public int F1;
    public ArrayList F2;
    public AnimatorSet G;
    public q44 G0;
    public int G1;
    public Drawable G2;
    public AnimatorSet H;
    public final e24 H0;
    public int H1;
    public int H2;
    public float I;
    public final vr4 I0;
    public int I1;
    public int I2;
    public final x24 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final s24 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public int K2;
    public final fu L;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final tr4 M;
    public final m34 M0;
    public int M1;
    public hea M2;
    public final fu N;
    public AnimatorSet N0;
    public final ns9 N1;
    public hea N2;
    public final tr4 O;
    public final xb O0;
    public boolean O1;
    public boolean O2;
    public final View P;
    public z24 P0;
    public int P1;
    public AnimatorSet P2;
    public final f34 Q;
    public boolean Q0;
    public boolean Q1;
    public q14 Q2;
    public final t24 R;
    public final int[] R0;
    public boolean R1;
    public final k14 R2;
    public final c34 S;
    public final ObjectAnimator[] S0;
    public b44 S1;
    public boolean S2;
    public final s34 T;
    public boolean T0;
    public float T1;
    public boolean T2;
    public q44 U;
    public l24 U0;
    public float U1;
    public final vr4 V;
    public boolean V0;
    public float V1;
    public final s14 W;
    public boolean W0;
    public float W1;
    public String[] X0;
    public float X1;
    public final Drawable[] Y0;
    public boolean Y1;
    public final Drawable[] Z0;
    public final e Z1;
    public final dn0 a;
    public AnimatorSet a0;
    public final Drawable[] a1;
    public final stb a2;
    public final dn0 b;
    public final e07 b0;
    public final String[] b1;
    public final ltb b2;
    public int c;
    public final e07 c0;
    public final int c1;
    public final ltb c2;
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
    public final gw3 g2;
    public final h24 h;
    public final u14 h0;
    public boolean h1;
    public final o24 h2;
    public final v14 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public boolean i2;
    public final y34 j0;
    public ArrayList j1;
    public final boolean j2;
    public final x34 k0;
    public ArrayList k1;
    public final vs3 k2;
    public final a44 l0;
    public ArrayList l1;
    public final ks0 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final z25 m2;
    public final FrameLayout n;
    public final o14 n0;
    public final ArrayList n1;
    public final f25 n2;
    public final x34 o0;
    public final ArrayList o1;
    public boolean o2;
    public final x14 p0;
    public final ArrayList p1;
    public boolean p2;
    public final a34 q0;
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
    public t34 u1;
    public int u2;
    public boolean v0;
    public long v1;
    public long v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final wz7 x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public final i24 y;
    public final y14 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final Rect y2;
    public final k44 z0;
    public final LongSparseArray z1;
    public final GradientDrawable z2;

    public s44(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final stb stbVar, boolean z6, boolean z7) {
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
        k14 k14Var;
        boolean z8;
        int i;
        s24 s24Var;
        boolean z9;
        Context context2;
        final stb stbVar2;
        z25 z25Var;
        ArrayList arrayList;
        f25 f25Var;
        c34 c34Var;
        int i2;
        int i3;
        boolean z10;
        c34 c34Var2;
        boolean z11;
        boolean z12;
        jm0 jm0Var;
        k63 k63Var = k63.h;
        this.a = new dn0(0, this, k63Var, 320L, false);
        this.b = new dn0(1, this, k63Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.d0 = true;
        this.l0 = new a44(this);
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
        int i4 = ygc.t0;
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
        this.g2 = new gw3(this, (byte) 2);
        this.h2 = new o24(this);
        this.i2 = true;
        f25 f25Var2 = new f25();
        this.n2 = f25Var2;
        this.r2 = -1.0f;
        this.t2 = -1;
        this.u2 = -1;
        this.v2 = -1L;
        this.w2 = false;
        this.x2 = true;
        this.y2 = new Rect();
        this.z2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.E2 = new dn0(0, new l14(this, (byte) 3), k63Var, 380L, true);
        this.R2 = new k14(this, (byte) 1);
        this.S2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = stbVar;
        this.j2 = z7;
        z25 z25Var2 = new z25();
        this.m2 = z25Var2;
        z25Var2.a(x(wtb.d6));
        if (z6) {
            s(true);
        }
        mo2.o(x(wtb.Nl), 30);
        int M = pl.M(50.0f);
        this.c1 = M;
        this.e0 = z4;
        if (z7) {
            x = t(0.4f);
            x2 = t(0.8f);
        } else {
            x = x(wtb.Jf);
            x2 = x(wtb.Gf);
        }
        ltb V = wtb.V(context, 2131232763, x, x2);
        if (z7) {
            x3 = t(0.4f);
            x4 = t(0.8f);
        } else {
            x3 = x(wtb.Jf);
            x4 = x(wtb.Gf);
        }
        ltb V2 = wtb.V(context, 2131232760, x3, x4);
        if (z7) {
            x5 = t(0.4f);
            x6 = t(0.8f);
        } else {
            x5 = x(wtb.Jf);
            x6 = x(wtb.Gf);
        }
        this.Y0 = new Drawable[]{V, V2, wtb.V(context, 2131232764, x5, x6)};
        if (z7) {
            x7 = t(0.4f);
            x8 = t(0.8f);
        } else {
            x7 = x(wtb.Ef);
            x8 = x(wtb.Gf);
        }
        ltb V3 = wtb.V(context, 2131232133, x7, x8);
        if (z7) {
            x9 = t(0.4f);
            x10 = t(0.8f);
        } else {
            x9 = x(wtb.Ef);
            x10 = x(wtb.Gf);
        }
        ltb V4 = wtb.V(context, 2131231069, x9, x10);
        if (z7) {
            x11 = t(0.4f);
            x12 = t(0.8f);
        } else {
            x11 = x(wtb.Ef);
            x12 = x(wtb.Gf);
        }
        ltb V5 = wtb.V(context, 2131231072, x11, x12);
        if (z7) {
            x13 = t(0.4f);
            x14 = t(0.8f);
        } else {
            x13 = x(wtb.Ef);
            x14 = x(wtb.Gf);
        }
        ltb V6 = wtb.V(context, 2131231070, x13, x14);
        this.b2 = V6;
        int i5 = wtb.If;
        ltb V7 = wtb.V(context, 2131231071, x(i5), x(i5));
        this.c2 = V7;
        this.Z0 = new Drawable[]{V3, V4, V5, new LayerDrawable(new Drawable[]{V6, V7})};
        if (z7) {
            x15 = t(0.4f);
            x16 = t(0.8f);
        } else {
            x15 = x(wtb.Ef);
            x16 = x(wtb.Gf);
        }
        ltb V8 = wtb.V(context, 2131232133, x15, x16);
        if (z7) {
            x17 = t(0.4f);
            x18 = t(0.8f);
        } else {
            x17 = x(wtb.Ef);
            x18 = x(wtb.Gf);
        }
        this.a1 = new Drawable[]{V8, wtb.V(context, 2131232790, x17, x18)};
        this.b1 = new String[]{qf6.M0(2131751152, null), qf6.M0(2131751151, null), qf6.M0(2131751150, null), qf6.M0(2131751149, null), qf6.M0(2131751148, null), qf6.M0(2131751147, null), qf6.M0(2131751146, null), qf6.M0(2131751145, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(x(wtb.Sf));
        gj gjVar = aoc.a;
        this.N1 = new ns9(pl.M(6.0f));
        s24 s24Var2 = new s24(this, context);
        this.K = s24Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = s24Var2;
        arrayList2.add(obj);
        if (z) {
            iw6.d0(i4).D(5);
            iw6.d0(i4).y();
            this.f2 = new PorterDuffColorFilter(x(wtb.Fi), PorterDuff.Mode.SRC_IN);
        }
        f34 f34Var = new f34(this, context);
        this.Q = f34Var;
        f25Var2.b(f34Var);
        zd3 zd3Var = new zd3();
        zd3Var.c = (short) 220;
        zd3Var.e = (short) 220;
        zd3Var.f = (short) 160;
        zd3Var.g = (short) 160;
        zd3Var.i = k63.g;
        f34Var.setItemAnimator(zd3Var);
        f34Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final s44 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                s44 s44Var = this.b;
                switch (b) {
                    case 0:
                        py2 e = py2.e();
                        f34 f34Var2 = s44Var.Q;
                        s44Var.getMeasuredHeight();
                        return e.i(motionEvent, f34Var2, null, s44Var.h2, stbVar);
                    case 1:
                        return py2.e().i(motionEvent, s44Var.i0, s44Var.n0, s44Var.h2, stbVar);
                    default:
                        py2 e2 = py2.e();
                        a24 a24Var = s44Var.E0;
                        s44Var.getMeasuredHeight();
                        return e2.i(motionEvent, a24Var, s44Var.B0, s44Var.h2, stbVar);
                }
            }
        });
        f34Var.setOnItemLongClickListener(new l14(this, (byte) 1));
        f34Var.setInstantClick(true);
        t24 t24Var = new t24(this);
        this.R = t24Var;
        f34Var.setLayoutManager(t24Var);
        f34Var.setTopGlowOffset(pl.M(38.0f));
        f34Var.setBottomGlowOffset(pl.M(36.0f));
        f34Var.setPadding(pl.M(5.0f), pl.M(36.0f), pl.M(5.0f), pl.M(44.0f));
        int i6 = wtb.zf;
        uub.l(f34Var, 21, i6, stbVar);
        f34Var.setItemSelectorColorProvider(new yt3((byte) 8));
        f34Var.setClipToPadding(false);
        t24Var.O = new u24(this);
        c34 c34Var3 = new c34(this);
        this.S = c34Var3;
        f34Var.setAdapter(c34Var3);
        f34Var.i(new xr(this, (byte) 5));
        this.T = new s34(this, context);
        s24Var2.addView(f34Var, sye.c(-1.0f, -1));
        e07 e07Var = new e07(f34Var, t24Var);
        this.c0 = e07Var;
        e07Var.r = new v24(this);
        f34Var.setOnScrollListener(new w24(this));
        if (eVar != null) {
            k14Var = new k14(this, (byte) 2);
            i = -1;
            s24Var = s24Var2;
            z9 = z7;
            context2 = context;
            stbVar2 = stbVar;
            z25Var = z25Var2;
            arrayList = arrayList2;
            f25Var = f25Var2;
            c34Var = c34Var3;
            i2 = i5;
            i3 = 5;
            z8 = z;
        } else {
            k14Var = null;
            z8 = z;
            i = -1;
            s24Var = s24Var2;
            z9 = z7;
            context2 = context;
            stbVar2 = stbVar;
            z25Var = z25Var2;
            arrayList = arrayList2;
            f25Var = f25Var2;
            c34Var = c34Var3;
            i2 = i5;
            i3 = 5;
        }
        x24 x24Var = new x24(this, context2, stbVar2, z8, k14Var, z9);
        this.J = x24Var;
        if (z4) {
            s14 s14Var = new s14(this, context2);
            this.W = s14Var;
            s24Var.addView(s14Var, new FrameLayout.LayoutParams(i, pl.g1() + M));
            s14Var.d.setOnFocusChangeListener(new t14(this));
            vr4 vr4Var = new vr4(context2, stbVar2);
            this.V = vr4Var;
            vr4Var.setVisibility(8);
            vr4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final s44 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    g44 g44Var;
                    byte b = r2;
                    s44 s44Var = this.b;
                    switch (b) {
                        case 0:
                            s34 s34Var = s44Var.T;
                            n34 n34Var = s34Var.c;
                            int childCount = n34Var.getChildCount();
                            for (int i7 = 0; i7 < childCount; i7++) {
                                ((ur4) n34Var.getChildAt(i7)).a(false, true);
                            }
                            s34Var.d = 0L;
                            s34Var.G.b.a(false, true);
                            s34Var.f();
                            return;
                        case 1:
                            n44 n44Var = s44Var.A0;
                            n34 n34Var2 = n44Var.c;
                            int childCount2 = n34Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((ur4) n34Var2.getChildAt(i8)).a(false, true);
                            }
                            n44Var.d = 0L;
                            n44Var.R.a.a(false, true);
                            n44Var.f();
                            return;
                        case 2:
                            t34 t34Var = s44Var.u1;
                            if (t34Var != null) {
                                t34Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = s44Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                g44Var = s44Var.W;
                            } else if (currentItem == 1) {
                                g44Var = s44Var.p0;
                            } else {
                                g44Var = s44Var.H0;
                            }
                            if (g44Var != null) {
                                e44 e44Var = g44Var.d;
                                e44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                e44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                e44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            s24Var.addView(vr4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(x(i6)) >= 255) {
            uub.h(i6, stbVar2, x24Var);
        }
        c34Var.G(true);
        x24Var.p(getEmojipacks());
        s24Var.addView(x24Var, sye.c(36.0f, i));
        View view = new View(context2);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i7 = wtb.Cf;
        uub.h(i7, stbVar2, view);
        c34 c34Var4 = c34Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, pl.g1(), 51);
        layoutParams.topMargin = pl.M(36.0f);
        s24Var.addView(view, layoutParams);
        tr4 tr4Var = new tr4(context2, stbVar2);
        this.M = tr4Var;
        fu fuVar = new fu(context2, stbVar2, (byte) 15);
        this.L = fuVar;
        fuVar.setVisibility(8);
        fuVar.addView(tr4Var, sye.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        s24Var.addView(fuVar, sye.e(i, -2, 80));
        if (z2) {
            g0a g0aVar = g0a.b;
            if (z3) {
                u14 u14Var = new u14(this, context2);
                this.h0 = u14Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = u14Var;
                arrayList.add(obj2);
                v14 v14Var = new v14(this, context2);
                this.i0 = v14Var;
                f25Var.b(v14Var);
                v14Var.setClipToPadding(false);
                y34 y34Var = new y34(this);
                this.j0 = y34Var;
                v14Var.setLayoutManager(y34Var);
                v14Var.i(new w14(this));
                v14Var.setPadding(0, M, 0, pl.M(44.0f) + this.q2);
                ((sra) v14Var.getItemAnimator()).m = false;
                x34 x34Var = new x34(this, context2, true, Integer.MAX_VALUE);
                this.o0 = x34Var;
                v14Var.setAdapter(x34Var);
                this.k0 = new x34(this, context2, false, 0);
                v14Var.setOnScrollListener(new r44(this, 2));
                v14Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final s44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        s44 s44Var = this.b;
                        switch (b) {
                            case 0:
                                py2 e = py2.e();
                                f34 f34Var2 = s44Var.Q;
                                s44Var.getMeasuredHeight();
                                return e.i(motionEvent, f34Var2, null, s44Var.h2, stbVar2);
                            case 1:
                                return py2.e().i(motionEvent, s44Var.i0, s44Var.n0, s44Var.h2, stbVar2);
                            default:
                                py2 e2 = py2.e();
                                a24 a24Var = s44Var.E0;
                                s44Var.getMeasuredHeight();
                                return e2.i(motionEvent, a24Var, s44Var.B0, s44Var.h2, stbVar2);
                        }
                    }
                });
                ?? r6 = new ac9(this) {
                    public final s44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void c(int i8, View view2) {
                        int i9;
                        String str;
                        byte b = r2;
                        s44 s44Var = this.b;
                        switch (b) {
                            case 0:
                                v14 v14Var2 = s44Var.i0;
                                x34 x34Var2 = s44Var.k0;
                                x34 x34Var3 = s44Var.o0;
                                if (s44Var.u1 != null) {
                                    x34Var3.getClass();
                                    ArrayList arrayList3 = x34Var3.y;
                                    if (v14Var2.getAdapter() == x34Var3) {
                                        if (i8 >= 0) {
                                            int i10 = x34Var3.I;
                                            if (i8 < i10) {
                                                s44Var.u1.u(view2, s44Var.j1.get(i8), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i10 > 0) {
                                                i9 = (i8 - i10) - 1;
                                            } else {
                                                i9 = i8;
                                            }
                                            if (i9 >= 0 && i9 < arrayList3.size()) {
                                                s44Var.u1.u(view2, arrayList3.get(i9), null, x34Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (v14Var2.getAdapter() == x34Var2 && i8 >= 0 && i8 < x34Var2.y.size()) {
                                        s44Var.u1.u(view2, x34Var2.y.get(i8), x34Var2.x, x34Var2.n, true, 0, 0);
                                        s44Var.X();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                sc9 adapter = s44Var.E0.getAdapter();
                                n44 n44Var = s44Var.A0;
                                if (adapter == n44Var) {
                                    str = n44Var.O;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof r8b) {
                                    r8b r8bVar = (r8b) view2;
                                    if (r8bVar.getSticker() != null && u87.X3(r8bVar.getSticker()) && !ygc.h(k5.a(s44Var.d1).a).p()) {
                                        py2.e().n(r8bVar);
                                        return;
                                    }
                                    py2.e().k();
                                    if (!r8bVar.r) {
                                        r8bVar.r = true;
                                        r8bVar.n = 0.5f;
                                        r8bVar.y = 0L;
                                        q8b q8bVar = r8bVar.a;
                                        q8bVar.setAlpha(0.5f * r8bVar.I);
                                        q8bVar.invalidate();
                                        r8bVar.s = System.currentTimeMillis();
                                        r8bVar.invalidate();
                                        s44Var.u1.x(r8bVar, r8bVar.getSticker(), str2, r8bVar.getParentObject(), r8bVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.n0 = r6;
                v14Var.setOnItemClickListener((ac9) r6);
                u14Var.addView(v14Var, sye.c(-1.0f, -1));
                x14 x14Var = new x14(this, context2);
                this.p0 = x14Var;
                u14Var.addView(x14Var, new FrameLayout.LayoutParams(-1, pl.g1() + M));
                a34 a34Var = new a34(this, context2, stbVar2);
                this.q0 = a34Var;
                a34Var.setType(g0aVar);
                a34Var.setUnderlineHeight(pl.g1());
                a34Var.setIndicatorColor(x(i2));
                a34Var.setUnderlineColor(x(i7));
                uub.h(i6, stbVar2, a34Var);
                W();
                a34Var.setDelegate(new l14(this, (byte) 2));
                x34Var.F("", "", true, true, true);
            }
            y14 y14Var = new y14(this, context2, z5);
            this.y0 = y14Var;
            iw6.d0(i4).D(0);
            iw6.d0(i4).z();
            a24 a24Var = new a24(this, context2);
            this.E0 = a24Var;
            f25Var.b(a24Var);
            b24 b24Var = new b24(this);
            this.F0 = b24Var;
            a24Var.setLayoutManager(b24Var);
            b24Var.O = new c24(this);
            a24Var.setPadding(0, pl.M(36.0f), 0, pl.M(44.0f));
            a24Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = y14Var;
            arrayList.add(obj3);
            this.A0 = new n44(this, context2);
            k44 k44Var = new k44(this, context2);
            this.z0 = k44Var;
            a24Var.setAdapter(k44Var);
            a24Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final s44 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    s44 s44Var = this.b;
                    switch (b) {
                        case 0:
                            py2 e = py2.e();
                            f34 f34Var2 = s44Var.Q;
                            s44Var.getMeasuredHeight();
                            return e.i(motionEvent, f34Var2, null, s44Var.h2, stbVar2);
                        case 1:
                            return py2.e().i(motionEvent, s44Var.i0, s44Var.n0, s44Var.h2, stbVar2);
                        default:
                            py2 e2 = py2.e();
                            a24 a24Var2 = s44Var.E0;
                            s44Var.getMeasuredHeight();
                            return e2.i(motionEvent, a24Var2, s44Var.B0, s44Var.h2, stbVar2);
                    }
                }
            });
            ?? r4 = new ac9(this) {
                public final s44 b;

                {
                    this.b = this;
                }

                @Override
                public final void c(int i8, View view2) {
                    int i9;
                    String str;
                    byte b = r2;
                    s44 s44Var = this.b;
                    switch (b) {
                        case 0:
                            v14 v14Var2 = s44Var.i0;
                            x34 x34Var2 = s44Var.k0;
                            x34 x34Var3 = s44Var.o0;
                            if (s44Var.u1 != null) {
                                x34Var3.getClass();
                                ArrayList arrayList3 = x34Var3.y;
                                if (v14Var2.getAdapter() == x34Var3) {
                                    if (i8 >= 0) {
                                        int i10 = x34Var3.I;
                                        if (i8 < i10) {
                                            s44Var.u1.u(view2, s44Var.j1.get(i8), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i10 > 0) {
                                            i9 = (i8 - i10) - 1;
                                        } else {
                                            i9 = i8;
                                        }
                                        if (i9 >= 0 && i9 < arrayList3.size()) {
                                            s44Var.u1.u(view2, arrayList3.get(i9), null, x34Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (v14Var2.getAdapter() == x34Var2 && i8 >= 0 && i8 < x34Var2.y.size()) {
                                    s44Var.u1.u(view2, x34Var2.y.get(i8), x34Var2.x, x34Var2.n, true, 0, 0);
                                    s44Var.X();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            sc9 adapter = s44Var.E0.getAdapter();
                            n44 n44Var = s44Var.A0;
                            if (adapter == n44Var) {
                                str = n44Var.O;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof r8b) {
                                r8b r8bVar = (r8b) view2;
                                if (r8bVar.getSticker() != null && u87.X3(r8bVar.getSticker()) && !ygc.h(k5.a(s44Var.d1).a).p()) {
                                    py2.e().n(r8bVar);
                                    return;
                                }
                                py2.e().k();
                                if (!r8bVar.r) {
                                    r8bVar.r = true;
                                    r8bVar.n = 0.5f;
                                    r8bVar.y = 0L;
                                    q8b q8bVar = r8bVar.a;
                                    q8bVar.setAlpha(0.5f * r8bVar.I);
                                    q8bVar.invalidate();
                                    r8bVar.s = System.currentTimeMillis();
                                    r8bVar.invalidate();
                                    s44Var.u1.x(r8bVar, r8bVar.getSticker(), str2, r8bVar.getParentObject(), r8bVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.B0 = r4;
            a24Var.setOnItemClickListener((ac9) r4);
            uub.l(a24Var, 21, i6, stbVar2);
            y14Var.addView(a24Var);
            this.b0 = new e07(a24Var, b24Var);
            e24 e24Var = new e24(this, context2);
            this.H0 = e24Var;
            y14Var.addView(e24Var, new FrameLayout.LayoutParams(-1, pl.g1() + M));
            vr4 vr4Var2 = new vr4(context2, stbVar2);
            this.I0 = vr4Var2;
            vr4Var2.setVisibility(8);
            vr4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final s44 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    g44 g44Var;
                    byte b = r2;
                    s44 s44Var = this.b;
                    switch (b) {
                        case 0:
                            s34 s34Var = s44Var.T;
                            n34 n34Var = s34Var.c;
                            int childCount = n34Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((ur4) n34Var.getChildAt(i72)).a(false, true);
                            }
                            s34Var.d = 0L;
                            s34Var.G.b.a(false, true);
                            s34Var.f();
                            return;
                        case 1:
                            n44 n44Var = s44Var.A0;
                            n34 n34Var2 = n44Var.c;
                            int childCount2 = n34Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((ur4) n34Var2.getChildAt(i8)).a(false, true);
                            }
                            n44Var.d = 0L;
                            n44Var.R.a.a(false, true);
                            n44Var.f();
                            return;
                        case 2:
                            t34 t34Var = s44Var.u1;
                            if (t34Var != null) {
                                t34Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = s44Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                g44Var = s44Var.W;
                            } else if (currentItem == 1) {
                                g44Var = s44Var.p0;
                            } else {
                                g44Var = s44Var.H0;
                            }
                            if (g44Var != null) {
                                e44 e44Var = g44Var.d;
                                e44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                e44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                e44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            y14Var.addView(vr4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            f24 f24Var = new f24(this, context2, stbVar2, eVar, z10);
            this.C0 = f24Var;
            f24Var.setDragEnabled(true);
            f24Var.setWillNotDraw(false);
            f24Var.setType(g0aVar);
            f24Var.setUnderlineHeight(a24Var.canScrollVertically(-1) ? pl.g1() : 0);
            f24Var.setIndicatorColor(x(i2));
            f24Var.setUnderlineColor(x(i7));
            if (viewGroup != null && z10) {
                g24 g24Var = new g24(this, context2);
                this.D0 = g24Var;
                g24Var.addView(f24Var, sye.e(-1, 36, 51));
                viewGroup.addView(g24Var, sye.c(-2.0f, -1));
            } else {
                y14Var.addView(f24Var, sye.e(-1, 36, 51));
            }
            Y(true);
            f24Var.setDelegate(new l14(this, (byte) 4));
            a24Var.setOnScrollListener(new r44(this, 0));
            tr4 tr4Var2 = new tr4(context2, stbVar2);
            this.O = tr4Var2;
            fu fuVar2 = new fu(context2, stbVar2, (byte) 15);
            this.N = fuVar2;
            fuVar2.setVisibility(8);
            fuVar2.addView(tr4Var2, sye.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            y14Var.addView(fuVar2, sye.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        h24 h24Var = new h24(this, context2);
        this.h = h24Var;
        h24Var.b(new x15(f25Var, h24Var));
        h24Var.setOverScrollMode(2);
        m34 m34Var = new m34(this);
        this.M0 = m34Var;
        h24Var.setAdapter(m34Var);
        i24 i24Var = new i24(this, context2);
        this.y = i24Var;
        i24Var.setHapticFeedbackEnabled(true);
        i24Var.setImageResource(2131232759);
        int t = z7 ? t(0.6f) : x(wtb.Jf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        i24Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        i24Var.setScaleType(scaleType);
        i24Var.setContentDescription(qf6.M0(2131754916, null));
        i24Var.setFocusable(true);
        i24Var.setOnClickListener(new Object());
        d5f.a(i24Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (pl.g1() / pl.p) + 40.0f));
        } else {
            addView(frameLayout, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, pl.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, sye.e(-1, 48, 80));
            frameLayout3.addView(i24Var, sye.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.E = imageView;
                imageView.setImageResource(2131232762);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(wtb.Jf), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(qf6.M0(2131745207, null));
                d5f.a(imageView);
                frameLayout3.addView(imageView, sye.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final s44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        g44 g44Var;
                        byte b = r2;
                        s44 s44Var = this.b;
                        switch (b) {
                            case 0:
                                s34 s34Var = s44Var.T;
                                n34 n34Var = s34Var.c;
                                int childCount = n34Var.getChildCount();
                                for (int i72 = 0; i72 < childCount; i72++) {
                                    ((ur4) n34Var.getChildAt(i72)).a(false, true);
                                }
                                s34Var.d = 0L;
                                s34Var.G.b.a(false, true);
                                s34Var.f();
                                return;
                            case 1:
                                n44 n44Var = s44Var.A0;
                                n34 n34Var2 = n44Var.c;
                                int childCount2 = n34Var2.getChildCount();
                                for (int i8 = 0; i8 < childCount2; i8++) {
                                    ((ur4) n34Var2.getChildAt(i8)).a(false, true);
                                }
                                n44Var.d = 0L;
                                n44Var.R.a.a(false, true);
                                n44Var.f();
                                return;
                            case 2:
                                t34 t34Var = s44Var.u1;
                                if (t34Var != null) {
                                    t34Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = s44Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    g44Var = s44Var.W;
                                } else if (currentItem == 1) {
                                    g44Var = s44Var.p0;
                                } else {
                                    g44Var = s44Var.H0;
                                }
                                if (g44Var != null) {
                                    e44 e44Var = g44Var.d;
                                    e44Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    e44Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    e44Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            wz7 wz7Var = new wz7(context2, stbVar2);
            this.x = wz7Var;
            wz7Var.setViewPager(h24Var);
            wz7Var.setShouldExpand(false);
            wz7Var.setIndicatorHeight(pl.M(3.0f));
            wz7Var.setIndicatorColor(mo2.o(x(wtb.Gf), 20));
            wz7Var.setUnderlineHeight(0);
            wz7Var.setTabPaddingLeftRight(pl.M(11.0f));
            wz7Var.setPadding(pl.M(4.0f), pl.M(11.0f), pl.M(4.0f), pl.M(11.0f));
            frameLayout3.addView(wz7Var, sye.e(-2, 48, 81));
            wz7Var.setOnPageChangeListener(new k24(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.F = imageView2;
            imageView2.setImageResource(2131232761);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(wtb.Jf), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(qf6.M0(2131745548, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, sye.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final s44 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    g44 g44Var;
                    byte b = r2;
                    s44 s44Var = this.b;
                    switch (b) {
                        case 0:
                            s34 s34Var = s44Var.T;
                            n34 n34Var = s34Var.c;
                            int childCount = n34Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((ur4) n34Var.getChildAt(i72)).a(false, true);
                            }
                            s34Var.d = 0L;
                            s34Var.G.b.a(false, true);
                            s34Var.f();
                            return;
                        case 1:
                            n44 n44Var = s44Var.A0;
                            n34 n34Var2 = n44Var.c;
                            int childCount2 = n34Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((ur4) n34Var2.getChildAt(i8)).a(false, true);
                            }
                            n44Var.d = 0L;
                            n44Var.R.a.a(false, true);
                            n44Var.f();
                            return;
                        case 2:
                            t34 t34Var = s44Var.u1;
                            if (t34Var != null) {
                                t34Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = s44Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                g44Var = s44Var.W;
                            } else if (currentItem == 1) {
                                g44Var = s44Var.p0;
                            } else {
                                g44Var = s44Var.H0;
                            }
                            if (g44Var != null) {
                                e44 e44Var = g44Var.d;
                                e44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                e44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                e44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, sye.d(56, 48.0f, (qf6.a0 ? 3 : i3) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            fg0 h0 = wtb.h0(pl.M(56.0f), x(i6), x(i6));
            d5f.a(i24Var);
            i24Var.setPadding(0, 0, pl.M(2.0f), 0);
            i24Var.setBackground(h0);
            i24Var.setContentDescription(qf6.M0(2131754916, null));
            i24Var.setFocusable(true);
            frameLayout3.addView(i24Var, sye.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(h24Var, 0, sye.e(-1, -1, 51));
        xb xbVar = new xb(context2, (byte) 18);
        this.O0 = xbVar;
        int M2 = pl.M(6.0f);
        int i8 = wtb.hg;
        ShapeDrawable b0 = wtb.b0(M2, x(i8));
        qub M3 = uub.M(i8);
        xbVar.setBackground(b0);
        uub.j(xbVar, b0, M3, null, stbVar2);
        uub.X(xbVar, wtb.gg, stbVar2);
        xbVar.setPadding(pl.M(12.0f), pl.M(7.0f), pl.M(12.0f), pl.M(7.0f));
        char c = 16;
        xbVar.setGravity(16);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setVisibility(4);
        addView(xbVar, sye.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = pl.M(pl.Q1() ? 40.0f : 32.0f);
        Field field = fz3.f;
        fz3 fz3Var = new fz3(new ez3(context2, stbVar2));
        Field field2 = fz3.f;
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
            fz3.f = field2;
        }
        if (field2 != null) {
            try {
                fz3Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(fz3Var);
                fz3.f.set(fz3Var, fz3.g);
            } catch (Exception unused3) {
                fz3Var.a = null;
            }
        }
        this.C1 = fz3Var;
        fz3Var.c.setOnSelectionUpdateListener(new ca2(this, (byte) 24));
        this.B1 = ah7.d1().getInt("selected_page", 0);
        HashMap hashMap = tx3.h;
        if (!tx3.k) {
            tx3.k = true;
            SharedPreferences d1 = ah7.d1();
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
                    tx3.r();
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
                        String[] strArr2 = tx3.o;
                        if (i13 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i13], Integer.valueOf(strArr2.length - i13));
                        i13++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    tx3.r();
                }
                tx3.s();
            } catch (Exception e) {
                ve4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        tx3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z12 = true;
                ve4.g(e2, true);
                c34Var2 = c34Var4;
                z11 = false;
            }
        }
        c34Var2 = c34Var4;
        z11 = false;
        z12 = true;
        c34Var2.F(z11);
        I(z12, z2, z3, z11);
        if (Build.VERSION.SDK_INT >= 31) {
            vs3 vs3Var = new vs3(z11);
            this.k2 = vs3Var;
            f25Var.a(vs3Var);
            c35 c35Var = new c35(null);
            c35Var.f = z25Var;
            c35Var.d = vs3Var;
            c35Var.e = -2;
            jm0Var = new jm0(c35Var, c35Var, c35Var);
            jm0Var.k = true;
            int M4 = pl.M(hc6.e(262144) ? 8.0f : 48.0f);
            jm0Var.d = M4;
            jm0Var.e = M4;
            jm0Var.j = f25Var;
        } else {
            z25 z25Var3 = z25Var;
            jm0Var = new jm0(z25Var3, z25Var3, z25Var3);
            jm0Var.j = f25Var;
            this.k2 = null;
        }
        this.l2 = new ks0(this, (byte) 4);
        setBlurredBackgroundDrawableFactory(jm0Var);
        f25Var.i(this);
        f25Var.a = new l14(this, (byte) 0);
    }

    public static String c(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (ft2.c(str) != null) {
            if (ft2.c(str) == null) {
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
        if (tx3.b(str)) {
            str = zt2.m(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = zt2.m(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = zt2.m(3, 0, str);
        } else {
            str3 = null;
        }
        String i = a10.i(str, str2);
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
        f44 f44Var;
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
        h24 h24Var = this.h;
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
                if (h24Var.getCurrentItem() != 2) {
                    h24Var.x(2, false);
                }
                f24 f24Var = this.C0;
                if (f24Var != null) {
                    this.T0 = true;
                    int i3 = this.H1;
                    if (i3 >= 0) {
                        f24Var.m(i3);
                    } else {
                        int i4 = this.G1;
                        if (i4 >= 0) {
                            f24Var.m(i4);
                        } else {
                            f24Var.m(this.F1);
                        }
                    }
                    this.T0 = false;
                    this.F0.g1(0, 0);
                }
            } else if (i2 == 2) {
                L(false, false);
                Q(false, false);
                if (h24Var.getCurrentItem() != 1) {
                    h24Var.x(1, false);
                }
                a34 a34Var = this.q0;
                if (a34Var != null) {
                    a34Var.m(0);
                }
                x14 x14Var = this.p0;
                if (x14Var != null && (f44Var = x14Var.r) != null) {
                    f44Var.P1(null);
                }
            }
        } else {
            L(true, false);
            Q(false, false);
            if (h24Var.getCurrentItem() != 0) {
                h24Var.x(0, !z);
            }
            if (z2) {
                pl.f3(new k14(this, (byte) 3), 350L);
            }
        }
        M(true);
    }

    public final void B() {
        k44 k44Var = this.z0;
        if (k44Var != null) {
            k44Var.f();
        }
        n44 n44Var = this.A0;
        if (n44Var != null) {
            n44Var.f();
        }
        if (py2.e().E) {
            py2.e().b();
        }
        py2.e().k();
    }

    public final void C(int i) {
        t34 t34Var = this.u1;
        if ((t34Var != null && t34Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView w = w(i);
        this.R0[i] = 0;
        w.setTranslationY(0.0f);
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            e24 e24Var = this.H0;
            e24Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            e24Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            vr4 vr4Var = this.I0;
            vr4Var.setAlpha(f4);
            vr4Var.setTranslationY((-pl.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            vr4Var.setVisibility(i5);
            fu fuVar = this.N;
            fuVar.setAlpha(f4);
            fuVar.setTranslationY(pl.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            fuVar.setVisibility(i6);
            S();
            this.y0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            s14 s14Var = this.W;
            s14Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            s14Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            vr4 vr4Var2 = this.V;
            vr4Var2.setAlpha(f6);
            vr4Var2.setTranslationY((-pl.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            vr4Var2.setVisibility(i3);
            fu fuVar2 = this.L;
            fuVar2.setAlpha(f6);
            fuVar2.setTranslationY(pl.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            fuVar2.setVisibility(i6);
            S();
            this.K.invalidate();
        }
    }

    public final void E(int i, int i2) {
        t24 t24Var = this.R;
        View m = t24Var.m(i);
        int K0 = t24Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > t24Var.J * 9.0f) || !mka.c()) {
            if (t24Var.K0() < i) {
                i3 = 0;
            }
            e07 e07Var = this.c0;
            e07Var.b = i3;
            e07Var.n(i, i2, false, false);
            return;
        }
        this.K0 = true;
        fy3 fy3Var = new fy3((byte) 1, this.Q.getContext(), this);
        fy3Var.a = i;
        fy3Var.p = i2;
        t24Var.v0(fy3Var);
    }

    public final void F(int i, int i2) {
        b24 b24Var = this.F0;
        View m = b24Var.m(i);
        int K0 = b24Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (b24Var.K0() < i) {
                i3 = 0;
            }
            e07 e07Var = this.b0;
            e07Var.b = i3;
            e07Var.n(i, i2, false, false);
            return;
        }
        this.K0 = true;
        this.E0.C0(i);
    }

    public final void H(b44 b44Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        t34 t34Var;
        c41 c41Var;
        if (b44Var != null) {
            if (b44Var.getSpan() != null) {
                if (this.u1 != null) {
                    long j = b44Var.getSpan().documentId;
                    TLRPC.Document document = b44Var.getSpan().document;
                    g34 g34Var = b44Var.e;
                    if (g34Var != null && g34Var.i) {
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
                            g34 g34Var2 = (g34) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = g34Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) g34Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) g34Var2.c.get(i2);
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
                        document = em.e(i3, j);
                    }
                    if (document != null) {
                        str4 = u87.U(document);
                    } else {
                        str4 = null;
                    }
                    if (!u87.n3(document) && !ygc.h(i3).p() && (((t34Var = this.u1) == null || !t34Var.h()) && !this.V0 && !z)) {
                        M(false);
                        e eVar = this.Z1;
                        if (eVar != null) {
                            c41Var = c41.b0(eVar);
                        } else {
                            c41Var = new c41(this.r, this.a2);
                        }
                        if (!this.i2 && eVar != null) {
                            c41Var.K(2131624187, pl.U2(qf6.M0(2131743501, null)), qf6.M0(2131747531, null), new k14(this, (byte) 5)).j();
                        } else {
                            c41Var.r(document, pl.U2(qf6.M0(2131743502, null)), qf6.M0(2131746749, null), new k14(this, (byte) 4)).j();
                        }
                        this.i2 = !this.i2;
                        return;
                    }
                    this.D2 = SystemClock.elapsedRealtime();
                    M(true);
                    d("animated_" + j);
                    this.u1.w(j, document, str4, b44Var.c);
                    return;
                }
                return;
            }
            this.D2 = SystemClock.elapsedRealtime();
            M(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) b44Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!b44Var.c && (str3 = (String) tx3.j.get(str2)) != null) {
                    str2 = c(str2, str3);
                }
                d(str2);
                t34 t34Var2 = this.u1;
                if (t34Var2 != null) {
                    t34Var2.m(tx3.c(str2));
                    return;
                }
                return;
            }
            t34 t34Var3 = this.u1;
            if (t34Var3 != null) {
                t34Var3.m(tx3.c(str));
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
            if (((o44) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((o44) arrayList2.get(i));
            }
            if (((o44) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((o44) arrayList2.get(i));
            }
            if (((o44) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((o44) arrayList2.get(i));
            }
            i++;
        }
        wz7 wz7Var = this.x;
        if (wz7Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            pl.V3(wz7Var, z5, 1.0f, true, z4);
        }
        h24 h24Var = this.h;
        if (h24Var != null) {
            h24Var.setAdapter(null);
            h24Var.setAdapter(this.M0);
            if (wz7Var != null) {
                wz7Var.setViewPager(h24Var);
            }
        }
    }

    public final void J(final tr4 tr4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        n44 n44Var;
        s34 s34Var;
        if (stickerSet != null) {
            if (!z || (s34Var = this.T) == null || s34Var.d == stickerSet.id) {
                if (!z && (n44Var = this.A0) != null && n44Var.d != stickerSet.id) {
                    return;
                }
                final boolean D0 = iw6.d0(this.d1).D0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (D0) {
                    if (z3) {
                        G = qf6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = qf6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = qf6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = qf6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = qf6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = qf6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                tr4Var.i(G, z2, true);
                tr4Var.m0.a(!D0, z2);
                tr4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        s44 s44Var = s44.this;
                        iw6 d0 = iw6.d0(s44Var.d1);
                        Context context = s44Var.getContext();
                        if (D0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = s44Var.Z1;
                        FrameLayout frameLayout = s44Var.s;
                        tr4 tr4Var2 = tr4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        d0.j2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new jca(s44Var, tr4Var2, tLObject2, stickerSet2, document2, z6), false);
                        s44Var.J(tr4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void K(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        wz7 wz7Var = this.x;
        if (wz7Var != null) {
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
            LinearLayout linearLayout = wz7Var.d;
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
                h24 h24Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && h24Var.getCurrentItem() != 0) {
                        L(true, true);
                        Q(false, true);
                        h24Var.x(0, false);
                    }
                } else if (i2 != 0 && h24Var.getCurrentItem() != 1) {
                    L(false, true);
                    Q(false, true);
                    h24Var.x(1, false);
                }
            }
        }
    }

    public final void L(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        i24 i24Var = this.y;
        Object tag = i24Var.getTag();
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
            i24Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    i24Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.G = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i24Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(i24Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(i24Var, View.SCALE_Y, f5));
                this.G.setDuration(200L);
                this.G.setInterpolator(k63.g);
                this.G.addListener(new p24(this, z, (byte) 0));
                this.G.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            i24Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            i24Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            i24Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            i24Var.setVisibility(i);
        }
    }

    public final void M(boolean z) {
        Integer num;
        this.I = 0.0f;
        t34 t34Var = this.u1;
        if (t34Var != null && t34Var.z()) {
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
            this.a0.setInterpolator(k63.g);
            this.a0.addListener(new fi2(this, (byte) 19));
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
            n95 u = u(i);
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

    public final void P(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Chat M0 = ah7.s1(this.d1).M0(Long.valueOf(this.v1));
        if (M0 != null) {
            xb xbVar = this.O0;
            if (z) {
                if (!oe2.N(M0) && (tL_chatBannedRights = M0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.Z1;
                    if (!(eVar instanceof cw1) || !((cw1) eVar).V4()) {
                        if (z2) {
                            xbVar.setText(qf6.M0(2131749309, null));
                        } else if (z3) {
                            xbVar.setText(qf6.M0(2131749308, null));
                        } else {
                            xbVar.setText(qf6.M0(2131749302, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = M0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (pl.D1(tL_chatBannedRights2)) {
                        if (z2) {
                            xbVar.setText(qf6.M0(2131753928, null));
                        } else if (z3) {
                            xbVar.setText(qf6.M0(2131753954, null));
                        } else {
                            xbVar.setText(qf6.M0(2131753919, null));
                        }
                    } else {
                        if (z2) {
                            xbVar.setText(qf6.a0("AttachPlainRestricted", null, 2131753929, qf6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            xbVar.setText(qf6.a0("AttachGifRestricted", null, 2131753955, qf6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            xbVar.setText(qf6.a0("AttachStickersRestricted", null, 2131753920, qf6.v(tL_chatBannedRights3.until_date)));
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
                translationY = pl.M(12.0f);
            } else {
                translationY = xbVar.getTranslationY();
                f2 = pl.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(xbVar, View.TRANSLATION_Y, translationY, f2));
            q14 q14Var = this.Q2;
            if (q14Var != null) {
                pl.r(q14Var);
            }
            if (z) {
                q14 q14Var2 = new q14(this, z2, z3, (byte) 0);
                this.Q2 = q14Var2;
                pl.f3(q14Var2, 3500L);
            }
            this.P2.setDuration(320L);
            this.P2.setInterpolator(k63.h);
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
                this.H.setInterpolator(k63.g);
                this.H.addListener(new p24(this, z, (byte) 1));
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
        v14 v14Var = this.i0;
        if (v14Var != null) {
            int childCount = v14Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = v14Var.getChildAt(i);
                if (childAt instanceof ty2) {
                    ImageReceiver photoImage = ((ty2) childAt).getPhotoImage();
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
            if ((!pl.E && ((eVar = this.Z1) == null || !eVar.isInBubbleMode())) || this.W0) {
                M = view.getHeight();
            } else {
                M = pl.M(1.0f);
            }
            float f2 = f - M;
            int i = (this.r2 > 0.0f ? 1 : (this.r2 == 0.0f ? 0 : -1));
            FrameLayout frameLayout = this.n;
            if (i >= 0) {
                f2 += getMeasuredHeight() - this.r2;
            } else if (frameLayout.getTop() - f2 < 0.0f || !this.x2) {
                f2 = 0.0f;
            }
            float W1 = (-f2) + pl.W1(this.E2.e, pl.M(50.0f), -this.q2);
            frameLayout.setTranslationY(W1);
            if (this.e0) {
                this.r.setTranslationY(W1);
            }
        }
    }

    public final void T() {
        g44 g44Var;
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
        y04 y04Var;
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
        } else if (!pl.E && !this.O1) {
            int i = wtb.zf;
            setBackgroundColor(x(i));
            if (this.e0) {
                view.setBackgroundColor(x(i));
            }
        } else {
            Drawable background = getBackground();
            int x16 = x(wtb.zf);
            if (background != null && (background != this.G2 || x16 != this.H2)) {
                this.G2 = background;
                this.H2 = x16;
                background.setColorFilter(new PorterDuffColorFilter(x16, PorterDuff.Mode.MULTIPLY));
            }
        }
        x24 x24Var = this.J;
        if (x24Var != null) {
            if (this.v0) {
                x24Var.setBackgroundColor(x(wtb.zf));
                this.P.setBackgroundColor(x(wtb.Cf));
            } else {
                x24Var.setBackground(null);
            }
        }
        fz3 fz3Var = this.C1;
        if (fz3Var != null) {
            fz3Var.c.a();
        }
        int i2 = 0;
        while (true) {
            g44Var = this.W;
            z = this.j2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                g44Var = this.H0;
            } else if (i2 != 1) {
                g44Var = this.p0;
            }
            if (g44Var != null) {
                e44 e44Var = g44Var.d;
                FrameLayout frameLayout = g44Var.n;
                boolean z4 = this.v0;
                View view2 = g44Var.f;
                if (z4) {
                    view2.setBackgroundColor(x(wtb.zf));
                } else {
                    view2.setBackground(null);
                }
                g44Var.e.setBackgroundColor(x(wtb.Cf));
                o1a o1aVar = g44Var.c;
                if (z) {
                    x12 = t(0.4f);
                } else {
                    x12 = x(wtb.Bf);
                }
                o1aVar.a(x12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    x13 = t(0.06f);
                } else {
                    x13 = x(wtb.Af);
                }
                wtb.A1(x13, background2);
                frameLayout.invalidate();
                if (z) {
                    x14 = t(0.45f);
                } else {
                    x14 = x(wtb.Bf);
                }
                e44Var.setHintTextColor(x14);
                if (z) {
                    x15 = t(0.8f);
                } else {
                    x15 = x(wtb.G6);
                }
                e44Var.setTextColor(x15);
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(x(wtb.Sf));
        }
        f34 f34Var = this.Q;
        if (f34Var != null) {
            f34Var.setGlowColor(x(wtb.zf));
        }
        a24 a24Var = this.E0;
        if (a24Var != null) {
            a24Var.setGlowColor(x(wtb.zf));
        }
        f24 f24Var = this.C0;
        if (f24Var != null) {
            f24Var.setIndicatorColor(x(wtb.If));
            f24Var.setUnderlineColor(x(wtb.Cf));
            if (this.v0) {
                f24Var.setBackgroundColor(x(wtb.zf));
            } else {
                f24Var.setBackground(null);
            }
        }
        a34 a34Var = this.q0;
        if (a34Var != null) {
            a34Var.setIndicatorColor(x(wtb.If));
            a34Var.setUnderlineColor(x(wtb.Cf));
            if (this.v0) {
                a34Var.setBackgroundColor(x(wtb.zf));
            } else {
                a34Var.setBackground(null);
            }
        }
        if (z) {
            x = t(0.6f);
        } else {
            x = x(wtb.Jf);
        }
        if (x != this.I2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.I2 = x;
        i24 i24Var = this.y;
        if (i24Var != null) {
            if (z2) {
                i24Var.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
            }
            if (g44Var == null) {
                Drawable background3 = i24Var.getBackground();
                int i3 = wtb.zf;
                wtb.F1(background3, x(i3), false);
                wtb.F1(i24Var.getBackground(), x(i3), true);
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
                ((ShapeDrawable) xbVar.getBackground()).getPaint().setColor(x(wtb.hg));
                xbVar.invalidate();
            }
            xbVar.setTextColor(x(wtb.gg));
        }
        x34 x34Var = this.k0;
        if (x34Var != null) {
            z34 z34Var = x34Var.e;
            int i4 = wtb.Df;
            int x17 = x(i4);
            if (x17 != this.J2) {
                this.J2 = x17;
                z34Var.a.setColorFilter(new PorterDuffColorFilter(x17, PorterDuff.Mode.MULTIPLY));
            }
            z34Var.b.setTextColor(x(i4));
            z34Var.c.setProgressColor(x(wtb.h6));
        }
        int x18 = x(wtb.Fi);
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
                x10 = x(wtb.Ff);
            }
            wtb.C1(drawable, x10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                x11 = t(0.8f);
            } else {
                x11 = x(wtb.Gf);
            }
            wtb.C1(drawable2, x11, true);
            i5++;
        }
        if (x24Var != null && (y04Var = x24Var.y) != null) {
            y04Var.d();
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
                x8 = x(wtb.Ef);
            }
            wtb.C1(drawable3, x8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                x9 = t(0.8f);
            } else {
                x9 = x(wtb.Gf);
            }
            wtb.C1(drawable4, x9, true);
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
                x6 = x(wtb.Ef);
            }
            wtb.C1(drawable5, x6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                x7 = t(0.8f);
            } else {
                x7 = x(wtb.Gf);
            }
            wtb.C1(drawable6, x7, true);
            i7++;
        }
        ltb ltbVar = this.b2;
        if (ltbVar != null) {
            if (z) {
                x4 = t(0.4f);
            } else {
                x4 = x(wtb.Ff);
            }
            wtb.C1(ltbVar, x4, false);
            if (z) {
                x5 = t(0.8f);
            } else {
                x5 = x(wtb.Gf);
            }
            wtb.C1(ltbVar, x5, true);
        }
        ltb ltbVar2 = this.c2;
        if (ltbVar2 != null) {
            if (z) {
                x2 = t(0.4f);
            } else {
                x2 = x(wtb.If);
            }
            wtb.C1(ltbVar2, x2, false);
            if (z) {
                x3 = t(0.8f);
            } else {
                x3 = x(wtb.If);
            }
            wtb.C1(ltbVar2, x3, true);
        }
    }

    public final void U() {
        f34 f34Var = this.Q;
        if (f34Var != null) {
            for (int i = 0; i < f34Var.getChildCount(); i++) {
                View childAt = f34Var.getChildAt(i);
                if (childAt instanceof k34) {
                    ((k34) childAt).a(true);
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
                c34 c34Var = this.S;
                int i4 = c34Var.c;
                ArrayList arrayList = c34Var.y;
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
                        String[][] strArr = nz3.f;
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
                        ArrayList<g34> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                g34 g34Var = (g34) this.r1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = g34Var.b.id;
                                    if (j == j2 && (!g34Var.g || (!g34Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = nz3.a;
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
        f44 f44Var;
        int i2;
        boolean z3;
        boolean z4;
        a34 a34Var = this.q0;
        int currentPosition = a34Var.getCurrentPosition();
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
        a34Var.d(false);
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        Drawable[] drawableArr = this.a1;
        if (!isEmpty) {
            this.s0 = 0;
            a34Var.b(0, drawableArr[0]).setContentDescription(qf6.M0(2131746078, null));
            i = 1;
        } else {
            i = 0;
        }
        this.t0 = i;
        a34Var.b(1, drawableArr[1]).setContentDescription(qf6.M0(2131750791, null));
        this.u0 = i + 1;
        Typeface typeface = pl.a;
        int i4 = this.d1;
        ArrayList arrayList = ah7.s1(i4).A3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            px3 g = tx3.g(str);
            if (g != null) {
                TLRPC.Document V = iw6.d0(i4).V(str);
                String j = ep9.j(i5 + 3, "tab");
                int i6 = a34Var.y;
                a34Var.y = i6 + 1;
                p9b p9bVar = (p9b) a34Var.n.get(j);
                if (p9bVar != null) {
                    a34Var.g(j, p9bVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    p9bVar = new p9b(a34Var.getContext(), 2);
                    p9bVar.setFocusable(true);
                    p9bVar.setOnClickListener(new xs8(a34Var, (byte) 13));
                    p9bVar.setExpanded(a34Var.g0);
                    p9bVar.a(a34Var.j0);
                    a34Var.e.addView(p9bVar, i6);
                }
                p9bVar.d = false;
                p9bVar.setTag(2131296463, Integer.valueOf(i6));
                p9bVar.setTag(2131296593, g);
                p9bVar.setTag(2131296587, V);
                if (i6 == a34Var.E) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                p9bVar.setSelected(z4);
                a34Var.h.put(j, p9bVar);
                p9bVar.setContentDescription(str);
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
        a34Var.h();
        a34Var.q();
        if (z && isEmpty) {
            a34Var.m(this.t0);
            x14 x14Var = this.p0;
            if (x14Var != null && (f44Var = x14Var.r) != null) {
                f44Var.P1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = knc.a;
        if (a34Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    a34Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                a34Var.k(i7 - 1, 0);
            }
        }
    }

    public final void X() {
        x34 x34Var;
        int size = this.j1.size();
        long p = iw6.p(Integer.MAX_VALUE, this.j1);
        ArrayList arrayList = new ArrayList(iw6.d0(this.d1).j0);
        this.j1 = arrayList;
        long p2 = iw6.p(Integer.MAX_VALUE, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            W();
        }
        if ((size != this.j1.size() || p != p2) && (x34Var = this.o0) != null) {
            x34Var.f();
        }
    }

    public final void Y(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        stb stbVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final f24 f24Var = this.C0;
        if (f24Var != null) {
            kub kubVar = f24Var.e;
            if (f24Var.s != null) {
                return;
            }
            this.G1 = -2;
            this.H1 = -2;
            this.I1 = -2;
            this.J1 = -2;
            final byte b2 = 0;
            this.f0 = false;
            this.F1 = 0;
            int currentPosition = f24Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.z1.size() != 0 || this.A1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            f24Var.d(z2);
            int i2 = this.d1;
            iw6 d0 = iw6.d0(i2);
            SharedPreferences sharedPreferences = ah7.s1(i2).b4;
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
            q44 q44Var = this.G0;
            if (q44Var != null) {
                q44Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            stb stbVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (d0.v0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                p9b c = f24Var.c(i, drawableArr[i]);
                c.h.setText(qf6.M0(2131750788, null));
                c.setContentDescription(qf6.M0(2131750790, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                p9b c2 = f24Var.c(1, drawableArr[1]);
                c2.h.setText(qf6.M0(2131750795, null));
                c2.setContentDescription(qf6.M0(2131750798, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                p9b c3 = f24Var.c(0, drawableArr[0]);
                c3.h.setText(qf6.M0(2131746077, null));
                c3.setContentDescription(qf6.M0(2131746078, null));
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
            ArrayList w0 = ah7.s1(i2).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = ah7.s1(i2).b4.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(this.K1.id));
                if (M0 != null && this.K1.stickerset != null && oe2.N(M0)) {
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
                    TLRPC.Chat M02 = ah7.s1(i2).M0(Long.valueOf(this.K1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + M02.id;
                        int i10 = f24Var.y;
                        f24Var.y = i10 + 1;
                        p9b p9bVar = (p9b) f24Var.n.get(str);
                        if (p9bVar != null) {
                            f24Var.g(str, p9bVar, i10);
                        } else {
                            p9bVar = new p9b(f24Var.getContext(), b2);
                            p9bVar.setFocusable(true);
                            p9bVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    f24 f24Var2 = f24Var;
                                    switch (b3) {
                                        case 0:
                                            f24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            f24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            kubVar.addView(p9bVar, i10);
                            p9bVar.x = true;
                            pc0 pc0Var = new pc0(stbVar2);
                            pc0Var.s(pl.M(14.0f));
                            pc0Var.p(M02);
                            int i11 = f24Var.a;
                            bf0 bf0Var = p9bVar.e;
                            bf0Var.setLayerNum(i11);
                            bf0Var.g(M02, pc0Var);
                            bf0Var.setAspectFit(true);
                            p9bVar.setExpanded(f24Var.g0);
                            p9bVar.a(f24Var.j0);
                            p9bVar.h.setText(M02.title);
                        }
                        p9bVar.d = true;
                        p9bVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == f24Var.E) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        p9bVar.setSelected(z5);
                        f24Var.h.put(str, p9bVar);
                    }
                    b = 0;
                    stbVar = null;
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
                    Object x = qe4.x(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (x == null || tL_messages_stickerSet5.set.gifs) {
                        x = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = f24Var.y;
                    f24Var.y = i13 + 1;
                    p9b p9bVar2 = (p9b) f24Var.n.get(str2);
                    if (p9bVar2 != null) {
                        f24Var.g(str2, p9bVar2, i13);
                    } else {
                        p9bVar2 = new p9b(f24Var.getContext(), 0);
                        p9bVar2.setFocusable(true);
                        p9bVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                f24 f24Var2 = f24Var;
                                switch (b3) {
                                    case 0:
                                        f24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        f24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        p9bVar2.setExpanded(f24Var.g0);
                        p9bVar2.a(f24Var.j0);
                        kubVar.addView(p9bVar2, i13);
                    }
                    p9bVar2.e.setLayerNum(f24Var.a);
                    b = 0;
                    p9bVar2.d = false;
                    p9bVar2.setTag(x);
                    p9bVar2.setTag(2131296463, Integer.valueOf(i13));
                    p9bVar2.setTag(2131296593, tL_messages_stickerSet5);
                    p9bVar2.setTag(2131296587, document);
                    if (i13 == f24Var.E) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    p9bVar2.setSelected(z4);
                    f24Var.h.put(str2, p9bVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    stbVar = null;
                    sb.append(qf6.M0(2131754752, null));
                    p9bVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                stbVar2 = stbVar;
            }
            f24Var.h();
            f24Var.q();
            if (currentPosition != 0) {
                f24Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Z() {
        boolean z;
        int i;
        g24 g24Var = this.D0;
        f24 f24Var = this.C0;
        if (f24Var != null && g24Var == null && this.u1 != null) {
            f24Var.setTranslationY(this.u1.o() * (-pl.M(50.0f)));
        }
        if (g24Var == null) {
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
        g24Var.setVisibility(i);
        if (z) {
            Rect rect = this.y2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.y0, rect, null);
            float o = this.u1.o() * pl.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.Y1 = false;
            }
            g24Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - g24Var.getTop()) - f24Var.getExpandedOffset()) - o;
            if (g24Var.getTranslationY() != translationY) {
                g24Var.setTranslationY(translationY);
                g24Var.invalidate();
            }
        }
        if (this.Y1 && z && this.Q0) {
            f24Var.i(true, this.X1);
            return;
        }
        this.Y1 = false;
        f24Var.i(false, this.X1);
    }

    @Override
    public final void a(int i) {
        setBottomInset(i);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s44.a0():void");
    }

    @Override
    public final void b(float f) {
        this.r2 = f;
        S();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || tx3.h(str)) {
                tx3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    tx3.s();
                    this.S.F(false);
                }
                tx3.r();
                if (!this.d2) {
                    ArrayList arrayList = this.B2;
                    if (arrayList == null) {
                        this.B2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = tx3.i;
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
        qic qicVar;
        TLRPC.StickerSet stickerSet;
        int i3 = es7.x0;
        c34 c34Var = this.S;
        k14 k14Var = this.R2;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.z0 != null) {
                    Y(((Boolean) objArr[1]).booleanValue());
                    a0();
                    B();
                    l();
                }
            } else if (((Integer) objArr[0]).intValue() == 5) {
                if (((Boolean) objArr[1]).booleanValue()) {
                    pl.r(k14Var);
                    pl.f3(k14Var, 100L);
                    return;
                }
                c34Var.F(false);
            }
        } else if (i == es7.r3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                c34Var.F(true);
            }
        } else if (i == es7.X0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == es7.z0) {
            a0();
            wz7 wz7Var = this.x;
            if (wz7Var != null) {
                int childCount = wz7Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    wz7Var.getChildAt(i4).invalidate();
                }
            }
            Y(false);
        } else if (i == es7.A0) {
            if (c34Var != null) {
                c34Var.F(false);
            }
        } else {
            int i5 = es7.B0;
            s34 s34Var = this.T;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    n44 n44Var = this.A0;
                    if (n44Var != null && n44Var.d == longValue2 && n44Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        n44Var.f = tL_messages_stickerSet.documents;
                        n44Var.f();
                    }
                    if (s34Var != null && s34Var.d == longValue2 && s34Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        s34Var.f = tL_messages_stickerSet.documents;
                        s34Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.K1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    Y(false);
                }
                HashMap hashMap = this.s1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((qic) hashMap.get(l)) != null && tL_messages_stickerSet != null && (qicVar = (qic) hashMap.remove(l)) != null) {
                    qicVar.a(tL_messages_stickerSet);
                }
                pl.r(k14Var);
                pl.f3(k14Var, 100L);
                return;
            }
            int i6 = es7.l4;
            f34 f34Var = this.Q;
            if (i == i6) {
                a24 a24Var = this.E0;
                if (a24Var != null) {
                    int childCount2 = a24Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = a24Var.getChildAt(i7);
                        if ((childAt instanceof o9b) || (childAt instanceof r8b)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (f34Var != null) {
                    f34Var.invalidate();
                    int childCount3 = f34Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = f34Var.getChildAt(i8);
                        if (childAt2 instanceof b44) {
                            childAt2.invalidate();
                        }
                    }
                }
                fz3 fz3Var = this.C1;
                if (fz3Var != null) {
                    fz3Var.c.invalidate();
                }
                a34 a34Var = this.q0;
                if (a34Var != null) {
                    kub kubVar = a34Var.e;
                    int childCount4 = kubVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        kubVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == es7.K2) {
                if (f34Var != null && this.e0) {
                    if ((this.W.c.k == 2 || f34Var.getAdapter() == s34Var) && !TextUtils.isEmpty(s34Var.w)) {
                        s34Var.E(s34Var.w, true);
                    }
                }
            } else if (i == es7.i5) {
                if (c34Var != null) {
                    c34Var.F(false);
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
                canvas.drawColor(mo2.o(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float R0 = pl.R0(this.q2);
            if (R0 > 0.0f) {
                int p1 = wtb.p1(R0, x(wtb.zf));
                int i = this.A2;
                GradientDrawable gradientDrawable = this.z2;
                if (i != p1) {
                    gradientDrawable.setColors(new int[]{p1, wtb.p1(0.66f, p1), mo2.o(p1, 0)});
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
        q24 q24Var = new q24(getContext(), i2);
        q24Var.a = !z ? 1 : 0;
        u(i).v0(q24Var);
    }

    public final void g(boolean z) {
        if (z) {
            X();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = iw6.d0(i).j0(0, true);
        this.l1 = iw6.d0(i).j0(2, false);
        if (ygc.h(i).p()) {
            this.m1 = iw6.d0(i).j0(7, false);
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
        if (ah7.s1(i).N3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (u87.X3((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (u87.X3((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            Y(false);
        }
        k44 k44Var = this.z0;
        if (k44Var != null) {
            k44Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<g34> getEmojipacks() {
        ArrayList<g34> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i < arrayList2.size()) {
                g34 g34Var = (g34) arrayList2.get(i);
                boolean z = g34Var.g;
                ArrayList arrayList3 = this.q1;
                if ((!z && (g34Var.f || arrayList3.contains(Long.valueOf(g34Var.b.id)))) || (g34Var.g && !g34Var.f && !arrayList3.contains(Long.valueOf(g34Var.b.id)))) {
                    arrayList.add(g34Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return tx3.i;
        }
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        if (tx3.i.size() != this.C2) {
            this.B2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = tx3.i;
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
        f24 f24Var = this.C0;
        if (f24Var == null) {
            return 0.0f;
        }
        return f24Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        t34 t34Var = this.u1;
        dn0 dn0Var = this.b;
        f34 f34Var = this.Q;
        s14 s14Var = this.W;
        if (t34Var != null && t34Var.z()) {
            pd9 L = f34Var.L(0);
            if (L == null) {
                s14Var.e(true, !z);
            } else {
                if (L.a.getTop() < f34Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                s14Var.e(z2, !z);
            }
            N(false, !z);
            s14Var.setTranslationY(dn0Var.e * pl.M(15.0f));
        } else if (s14Var != null && f34Var != null) {
            pd9 L2 = f34Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            s14Var.setTranslationY((dn0Var.e * pl.M(15.0f)) + i);
            s14Var.e(false, !z);
            i(Math.round(this.J.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.S0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        pd9 L = this.Q.L(0);
        int M = pl.M(38.0f) + i;
        if (M > 0 && (L == null || L.a.getBottom() < M)) {
            z = true;
        }
        N(z, !this.L1);
    }

    public final void j(int i, View view) {
        f34 f34Var;
        pd9 L;
        int i2;
        x24 x24Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            x24Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.g0) {
            t34 t34Var = this.u1;
            if (t34Var == null || !t34Var.z()) {
                if (i > 0 && (f34Var = this.Q) != null && f34Var.getVisibility() == 0 && (L = f34Var.L(0)) != null) {
                    int top = L.a.getTop();
                    if (this.e0) {
                        i2 = this.c1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= f34Var.getPaddingTop()) {
                        return;
                    }
                }
                int i3 = iArr[1] - i;
                iArr[1] = i3;
                if (i3 > 0) {
                    iArr[1] = 0;
                } else if (i3 < (-pl.M(108.0f))) {
                    iArr[1] = -pl.M(108.0f);
                }
                x24Var.setTranslationY(Math.max(-pl.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        y34 y34Var;
        int M0;
        v14 v14Var = this.i0;
        if (v14Var != null && (v14Var.getAdapter() instanceof x34)) {
            x34 x34Var = (x34) v14Var.getAdapter();
            if (!x34Var.s && x34Var.h == 0 && !x34Var.y.isEmpty() && (M0 = (y34Var = this.j0).M0()) != -1 && M0 > y34Var.A() - 5) {
                String str = x34Var.x;
                String str2 = x34Var.r;
                boolean z2 = x34Var.w;
                x34Var.F(str, str2, true, z2, z2);
            }
        }
        t34 t34Var = this.u1;
        x14 x14Var = this.p0;
        if (t34Var != null && t34Var.z()) {
            boolean z3 = false;
            pd9 L = v14Var.L(0);
            if (L == null) {
                x14Var.e(true, !z);
                return;
            }
            if (L.a.getTop() < v14Var.getPaddingTop()) {
                z3 = true;
            }
            x14Var.e(z3, !z);
        } else if (x14Var != null && v14Var != null) {
            x14Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        f24 f24Var = this.C0;
        if (f24Var != null && (K0 = this.F0.K0()) != -1) {
            int i = this.H1;
            if (i <= 0 && (i = this.G1) <= 0) {
                i = this.F1;
            }
            f24Var.k(this.z0.F(K0), i);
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
            sc9 adapter = this.i0.getAdapter();
            x34 x34Var = this.o0;
            if (adapter == x34Var && x34Var.J >= 0 && this.t0 >= 0 && this.s0 >= 0 && (K0 = this.j0.K0()) != -1) {
                if (K0 >= x34Var.J) {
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
        t34 t34Var = this.u1;
        dn0 dn0Var = this.a;
        a24 a24Var = this.E0;
        boolean z2 = false;
        e24 e24Var = this.H0;
        if (t34Var != null && t34Var.z()) {
            pd9 L = a24Var.L(0);
            if (L == null) {
                e24Var.e(true, !z);
            } else {
                if (L.a.getTop() < a24Var.getPaddingTop()) {
                    z2 = true;
                }
                e24Var.e(z2, !z);
            }
            e24Var.setTranslationY(dn0Var.e * pl.M(15.0f));
        } else if (e24Var != null && a24Var != null) {
            pd9 L2 = a24Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            e24Var.setTranslationY((dn0Var.e * pl.M(15.0f)) + i);
            e24Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        pd9 L;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        t34 t34Var = this.u1;
        if ((t34Var == null || !t34Var.z()) && !this.K0) {
            mc9 v = v(i);
            if (i2 > 0 && v != null && v.getVisibility() == 0 && (L = v.L(0)) != null && L.a.getTop() + this.c1 >= v.getPaddingTop()) {
                return;
            }
            int[] iArr = this.R0;
            int i3 = iArr[i] - i2;
            iArr[i] = i3;
            if (i3 > 0) {
                iArr[i] = 0;
            } else if (i3 < (-pl.M(288.0f))) {
                iArr[i] = -pl.M(288.0f);
            }
            if (i == 0) {
                Z();
            } else {
                w(i).setTranslationY(Math.max(-pl.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hea heaVar = this.M2;
        if (heaVar != null) {
            heaVar.a();
            this.M2 = null;
        }
        hea heaVar2 = (hea) new nv0(es7.f(this.d1), this).b;
        heaVar2.d(es7.l4);
        heaVar2.b(es7.K2);
        heaVar2.b(es7.r3);
        this.M2 = heaVar2;
        if (this.z0 != null) {
            heaVar2.b(es7.x0);
            heaVar2.b(es7.X0);
            heaVar2.b(es7.z0);
            heaVar2.b(es7.B0);
            heaVar2.b(es7.i5);
            pl.e3(new k14(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fz3 fz3Var = this.C1;
        if (fz3Var != null && fz3Var.isShowing()) {
            fz3Var.dismiss();
        }
        py2 e = py2.e();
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
            B();
        }
        super.onLayout(z, i, i2, i3, i4);
        S();
        Z();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.L1 = true;
        boolean z = pl.E;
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
                    int i3 = wtb.zf;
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
                setElevation(pl.M(2.0f));
            }
            setBackgroundResource(2131232758);
            Drawable background = getBackground();
            int i4 = wtb.zf;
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
        HashMap hashMap = tx3.a;
        ah7.d1().edit().putBoolean("filled_default", true).commit();
        tx3.h.clear();
        tx3.i.clear();
        tx3.r();
        this.S.F(false);
    }

    public final void q(long j, boolean z) {
        g44 g44Var;
        w86 w86Var;
        View view;
        mc9 mc9Var;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        k44 k44Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = iw6.d0(this.d1).p0(j)) != null && (E = (k44Var = this.z0).E(p0)) >= 0 && E < k44Var.b()) {
            F(E, pl.M(48.0f));
        }
        int i4 = 0;
        x34 x34Var = this.k0;
        if (x34Var != null) {
            x34Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            mc9 mc9Var2 = this.E0;
            mc9 mc9Var3 = this.i0;
            x14 x14Var = this.p0;
            mc9 mc9Var4 = this.Q;
            if (i5 == 0) {
                g44Var = this.W;
                w86Var = this.R;
                view = this.J;
                mc9Var = mc9Var4;
            } else if (i5 == 1) {
                w86Var = this.j0;
                view = this.q0;
                mc9Var = mc9Var3;
                g44Var = x14Var;
            } else {
                g44Var = this.H0;
                w86Var = this.F0;
                view = this.C0;
                mc9Var = mc9Var2;
            }
            if (g44Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                f44 f44Var = g44Var.r;
                int i7 = i3;
                g44Var.d.setText("");
                if (f44Var != null) {
                    f44Var.P1(null);
                    f44Var.N1();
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
                        fArr2[i6] = pl.M(36.0f);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mc9Var, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = pl.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(g44Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = pl.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(mc9Var, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.N0.setDuration(200L);
                    this.N0.setInterpolator(k63.h);
                    this.N0.addListener(new i8(this, w86Var, mc9Var, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (g44Var != x14Var) {
                        g44Var.setTranslationY(pl.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (mc9Var == mc9Var2) {
                        i2 = i6;
                        mc9Var.setPadding(i2, pl.M(36.0f), i2, pl.M(44.0f) + this.q2);
                    } else {
                        i2 = i6;
                        if (mc9Var == mc9Var3) {
                            mc9Var.setPadding(i2, pl.M(40.0f), i2, pl.M(44.0f) + this.q2);
                        } else {
                            if (mc9Var == mc9Var4) {
                                mc9Var.setPadding(pl.M(5.0f), pl.M(36.0f), pl.M(5.0f), pl.M(44.0f) + this.q2);
                            }
                            i2 = 0;
                        }
                    }
                    w86Var.g1(i2, i2);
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
        k44 k44Var;
        boolean z2 = this.T2;
        this.T2 = z;
        if (z2 && !z) {
            int i = this.B1;
            if (i == 0) {
                c34 c34Var = this.S;
                if (c34Var != null) {
                    c34Var.F(false);
                }
            } else if (i == 1) {
                x34 x34Var = this.o0;
                if (x34Var != null) {
                    x34Var.f();
                }
            } else if (i == 2 && (k44Var = this.z0) != null) {
                k44Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(jm0 jm0Var) {
        stb stbVar = this.a2;
        View view = this.y;
        if (view != null) {
            hm0 c = jm0Var.c(view, null, false);
            c.q(h0e.e(stbVar));
            c.s(pl.M(18.0f));
            c.r(pl.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.F;
        if (view2 != null) {
            hm0 c2 = jm0Var.c(view2, null, false);
            c2.q(h0e.e(stbVar));
            c2.s(pl.M(18.0f));
            c2.r(pl.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            hm0 c3 = jm0Var.c(view3, null, false);
            c3.q(h0e.e(stbVar));
            c3.s(pl.M(18.0f));
            c3.r(pl.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.E;
        if (view4 != null) {
            hm0 c4 = jm0Var.c(view4, null, false);
            c4.q(h0e.e(stbVar));
            c4.s(pl.M(18.0f));
            c4.r(pl.M(6.0f));
            view4.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.q2 != i) {
            this.q2 = i;
            f(i, this.L);
            f(i, this.N);
            f(pl.M(44.0f) + i, this.Q);
            f(pl.M(44.0f) + i, this.E0);
            f(pl.M(44.0f) + i, this.i0);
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

    public void setDelegate(t34 t34Var) {
        this.u1 = t34Var;
    }

    public void setDragListener(z24 z24Var) {
        this.P0 = z24Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        e24 e24Var = this.H0;
        if (e24Var != null) {
            e24Var.d.setEnabled(z);
        }
        x14 x14Var = this.p0;
        if (x14Var != null) {
            x14Var.d.setEnabled(z);
        }
        s14 s14Var = this.W;
        if (s14Var != null) {
            s14Var.d.setEnabled(z);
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
                tx3.s();
                this.S.F(false);
                hea heaVar = this.N2;
                int i2 = this.d1;
                if (heaVar == null) {
                    heaVar = (hea) new nv0(es7.f(i2), this).b;
                    heaVar.b(es7.x0);
                    this.N2 = heaVar;
                }
                if (this.z0 != null) {
                    if (!this.O2) {
                        this.O2 = true;
                        heaVar.b(es7.X0);
                    }
                    Y(false);
                    B();
                }
                g(true);
                g(false);
                iw6.d0(i2).Y0(true, true, false, 0);
                iw6.d0(i2).Y0(false, true, false, 0);
                iw6.d0(i2).Y0(false, true, false, 2);
            }
            l24 l24Var = this.U0;
            if (l24Var != null) {
                l24Var.a();
            }
        }
    }

    public final int t(float f) {
        return mo2.o(wtb.v0(wtb.Nl, this.a2), (int) (f * 255.0f));
    }

    public final n95 u(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.j0;
                }
                pf6.i(ep9.j(i, "Unexpected argument: "));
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
            z25 z25Var = this.m2;
            if (z25Var != null) {
                z25Var.a(x(wtb.d6));
            }
            wz7 wz7Var = this.x;
            if (wz7Var != null) {
                wz7Var.setIndicatorColor(mo2.o(x(wtb.Gf), 20));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final mc9 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.i0;
                }
                pf6.i(ep9.j(i, "Unexpected argument: "));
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
                pf6.i(ep9.j(i, "Unexpected argument: "));
                return null;
            }
            return this.J;
        }
        return this.C0;
    }

    public final int x(int i) {
        stb stbVar = this.a2;
        if (stbVar != null) {
            return stbVar.i(i);
        }
        return wtb.w0(null, i, false);
    }

    public final void y() {
        e24 e24Var = this.H0;
        if (e24Var != null) {
            e24Var.a();
        }
        x14 x14Var = this.p0;
        if (x14Var != null) {
            x14Var.a();
        }
        s14 s14Var = this.W;
        if (s14Var != null) {
            s14Var.a();
        }
    }

    public final void z() {
        hea heaVar = this.M2;
        if (heaVar != null) {
            heaVar.a();
            this.M2 = null;
        }
        hea heaVar2 = this.N2;
        if (heaVar2 != null) {
            heaVar2.a();
            this.N2 = null;
            this.O2 = false;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void G(float f, int i) {
    }
}
