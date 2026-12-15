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
public class o54 extends FrameLayout implements vxb, pb4, nv7, ov5 {
    public static final int U2 = 0;
    public final j54 A0;
    public final LongSparseArray A1;
    public int A2;
    public final k24 B0;
    public int B1;
    public ArrayList B2;
    public final b34 C0;
    public final c04 C1;
    public int C2;
    public final c34 D0;
    public final int D1;
    public long D2;
    public final ImageView E;
    public final w24 E0;
    public final int[] E1;
    public final on0 E2;
    public final ImageView F;
    public final x24 F0;
    public int F1;
    public ArrayList F2;
    public AnimatorSet G;
    public m54 G0;
    public int G1;
    public Drawable G2;
    public AnimatorSet H;
    public final a34 H0;
    public int H1;
    public int H2;
    public float I;
    public final ys4 I0;
    public int I1;
    public int I2;
    public final t34 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final o34 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public int K2;
    public final m7a L;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final ws4 M;
    public final i44 M0;
    public int M1;
    public o9d M2;
    public final m7a N;
    public AnimatorSet N0;
    public final aw9 N1;
    public o9d N2;
    public final ws4 O;
    public final ac O0;
    public boolean O1;
    public boolean O2;
    public final View P;
    public v34 P0;
    public int P1;
    public AnimatorSet P2;
    public final b44 Q;
    public boolean Q0;
    public boolean Q1;
    public m24 Q2;
    public final p34 R;
    public final int[] R0;
    public boolean R1;
    public final g24 R2;
    public final y34 S;
    public final ObjectAnimator[] S0;
    public x44 S1;
    public boolean S2;
    public final o44 T;
    public boolean T0;
    public float T1;
    public boolean T2;
    public m54 U;
    public h34 U0;
    public float U1;
    public final ys4 V;
    public boolean V0;
    public float V1;
    public final o24 W;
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
    public final yxb a2;
    public final on0 b;
    public final k27 b0;
    public final String[] b1;
    public final rxb b2;
    public int c;
    public final k27 c0;
    public final int c1;
    public final rxb c2;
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
    public final dx3 g2;
    public final d34 h;
    public final q24 h0;
    public boolean h1;
    public final k34 h2;
    public final r24 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public boolean i2;
    public final u44 j0;
    public ArrayList j1;
    public final boolean j2;
    public final t44 k0;
    public ArrayList k1;
    public final st3 k2;
    public final w44 l0;
    public ArrayList l1;
    public final jc0 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final i55 m2;
    public final FrameLayout n;
    public final k24 n0;
    public final ArrayList n1;
    public final l45 n2;
    public final t44 o0;
    public final ArrayList o1;
    public boolean o2;
    public final t24 p0;
    public final ArrayList p1;
    public boolean p2;
    public final w34 q0;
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
    public p44 u1;
    public int u2;
    public boolean v0;
    public long v1;
    public long v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final k38 x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public final e34 y;
    public final u24 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final Rect y2;
    public final g54 z0;
    public final LongSparseArray z1;
    public final GradientDrawable z2;

    public o54(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final yxb yxbVar, boolean z6, boolean z7) {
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
        g24 g24Var;
        boolean z8;
        int i;
        o34 o34Var;
        boolean z9;
        Context context2;
        final yxb yxbVar2;
        i55 i55Var;
        ArrayList arrayList;
        l45 l45Var;
        y34 y34Var;
        int i2;
        boolean z10;
        y34 y34Var2;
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
        this.l0 = new w44(this);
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
        int i3 = dlc.t0;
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
        this.g2 = new dx3(this, (byte) 2);
        this.h2 = new k34(this);
        this.i2 = true;
        l45 l45Var2 = new l45();
        this.n2 = l45Var2;
        this.r2 = -1.0f;
        this.t2 = -1;
        this.u2 = -1;
        this.v2 = -1L;
        this.w2 = false;
        this.x2 = true;
        this.y2 = new Rect();
        this.z2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.E2 = new on0(0, new h24(this, (byte) 3), f73Var, 380L, true);
        this.R2 = new g24(this, (byte) 1);
        this.S2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = yxbVar;
        this.j2 = z7;
        i55 i55Var2 = new i55();
        this.m2 = i55Var2;
        i55Var2.a(y(cyb.X5));
        if (z6) {
            s(true);
        }
        hp2.o(y(cyb.Fl), 30);
        int M = bm.M(50.0f);
        this.c1 = M;
        this.e0 = z4;
        if (z7) {
            y = t(0.4f);
            y2 = t(0.8f);
        } else {
            y = y(cyb.Df);
            y2 = y(cyb.Af);
        }
        rxb S = cyb.S(context, 2131232770, y, y2);
        if (z7) {
            y3 = t(0.4f);
            y4 = t(0.8f);
        } else {
            y3 = y(cyb.Df);
            y4 = y(cyb.Af);
        }
        rxb S2 = cyb.S(context, 2131232767, y3, y4);
        if (z7) {
            y5 = t(0.4f);
            y6 = t(0.8f);
        } else {
            y5 = y(cyb.Df);
            y6 = y(cyb.Af);
        }
        this.Y0 = new Drawable[]{S, S2, cyb.S(context, 2131232771, y5, y6)};
        if (z7) {
            y7 = t(0.4f);
            y8 = t(0.8f);
        } else {
            y7 = y(cyb.yf);
            y8 = y(cyb.Af);
        }
        rxb S3 = cyb.S(context, 2131232135, y7, y8);
        if (z7) {
            y9 = t(0.4f);
            y10 = t(0.8f);
        } else {
            y9 = y(cyb.yf);
            y10 = y(cyb.Af);
        }
        rxb S4 = cyb.S(context, 2131231069, y9, y10);
        if (z7) {
            y11 = t(0.4f);
            y12 = t(0.8f);
        } else {
            y11 = y(cyb.yf);
            y12 = y(cyb.Af);
        }
        rxb S5 = cyb.S(context, 2131231072, y11, y12);
        if (z7) {
            y13 = t(0.4f);
            y14 = t(0.8f);
        } else {
            y13 = y(cyb.yf);
            y14 = y(cyb.Af);
        }
        rxb S6 = cyb.S(context, 2131231070, y13, y14);
        this.b2 = S6;
        int i4 = cyb.Cf;
        rxb S7 = cyb.S(context, 2131231071, y(i4), y(i4));
        this.c2 = S7;
        this.Z0 = new Drawable[]{S3, S4, S5, new LayerDrawable(new Drawable[]{S6, S7})};
        if (z7) {
            y15 = t(0.4f);
            y16 = t(0.8f);
        } else {
            y15 = y(cyb.yf);
            y16 = y(cyb.Af);
        }
        rxb S8 = cyb.S(context, 2131232135, y15, y16);
        if (z7) {
            y17 = t(0.4f);
            y18 = t(0.8f);
        } else {
            y17 = y(cyb.yf);
            y18 = y(cyb.Af);
        }
        this.a1 = new Drawable[]{S8, cyb.S(context, 2131232797, y17, y18)};
        this.b1 = new String[]{hi6.M0(2131751154, null), hi6.M0(2131751153, null), hi6.M0(2131751152, null), hi6.M0(2131751151, null), hi6.M0(2131751150, null), hi6.M0(2131751149, null), hi6.M0(2131751148, null), hi6.M0(2131751147, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(y(cyb.Mf));
        sj sjVar = hsc.a;
        this.N1 = new aw9(bm.M(6.0f));
        o34 o34Var2 = new o34(this, context);
        this.K = o34Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = o34Var2;
        arrayList2.add(obj);
        if (z) {
            py6.d0(i3).D(5);
            py6.d0(i3).y();
            this.f2 = new PorterDuffColorFilter(y(cyb.xi), PorterDuff.Mode.SRC_IN);
        }
        b44 b44Var = new b44(this, context);
        this.Q = b44Var;
        l45Var2.b(b44Var);
        ve3 ve3Var = new ve3();
        ve3Var.c = (short) 220;
        ve3Var.e = (short) 220;
        ve3Var.f = (short) 160;
        ve3Var.g = (short) 160;
        ve3Var.i = f73.g;
        b44Var.setItemAnimator(ve3Var);
        b44Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final o54 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                o54 o54Var = this.b;
                switch (b) {
                    case 0:
                        iz2 e = iz2.e();
                        b44 b44Var2 = o54Var.Q;
                        o54Var.getMeasuredHeight();
                        return e.i(motionEvent, b44Var2, null, o54Var.h2, yxbVar);
                    case 1:
                        return iz2.e().i(motionEvent, o54Var.i0, o54Var.n0, o54Var.h2, yxbVar);
                    default:
                        iz2 e2 = iz2.e();
                        w24 w24Var = o54Var.E0;
                        o54Var.getMeasuredHeight();
                        return e2.i(motionEvent, w24Var, o54Var.B0, o54Var.h2, yxbVar);
                }
            }
        });
        b44Var.setOnItemLongClickListener(new h24(this, (byte) 1));
        b44Var.setInstantClick(true);
        p34 p34Var = new p34(this);
        this.R = p34Var;
        b44Var.setLayoutManager(p34Var);
        b44Var.setTopGlowOffset(bm.M(38.0f));
        b44Var.setBottomGlowOffset(bm.M(36.0f));
        b44Var.setPadding(bm.M(5.0f), bm.M(36.0f), bm.M(5.0f), bm.M(44.0f));
        int i5 = cyb.tf;
        ezb.l(b44Var, 21, i5, yxbVar);
        b44Var.setItemSelectorColorProvider(new vu3((byte) 8));
        b44Var.setClipToPadding(false);
        p34Var.O = new q34(this);
        y34 y34Var3 = new y34(this);
        this.S = y34Var3;
        b44Var.setAdapter(y34Var3);
        b44Var.i(new ks(this, (byte) 5));
        this.T = new o44(this, context);
        o34Var2.addView(b44Var, h3f.c(-1.0f, -1));
        k27 k27Var = new k27(b44Var, p34Var);
        this.c0 = k27Var;
        k27Var.i = new r34(this);
        b44Var.setOnScrollListener(new s34(this));
        if (eVar != null) {
            g24Var = new g24(this, (byte) 2);
            i = -1;
            o34Var = o34Var2;
            z9 = z7;
            context2 = context;
            yxbVar2 = yxbVar;
            i55Var = i55Var2;
            arrayList = arrayList2;
            l45Var = l45Var2;
            y34Var = y34Var3;
            i2 = i4;
            z8 = z;
        } else {
            g24Var = null;
            z8 = z;
            i = -1;
            o34Var = o34Var2;
            z9 = z7;
            context2 = context;
            yxbVar2 = yxbVar;
            i55Var = i55Var2;
            arrayList = arrayList2;
            l45Var = l45Var2;
            y34Var = y34Var3;
            i2 = i4;
        }
        t34 t34Var = new t34(this, context2, yxbVar2, z8, g24Var, z9);
        this.J = t34Var;
        if (z4) {
            o24 o24Var = new o24(this, context2);
            this.W = o24Var;
            o34Var.addView(o24Var, new FrameLayout.LayoutParams(i, bm.h1() + M));
            o24Var.d.setOnFocusChangeListener(new p24(this));
            ys4 ys4Var = new ys4(context2, yxbVar2);
            this.V = ys4Var;
            ys4Var.setVisibility(8);
            ys4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final o54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    c54 c54Var;
                    byte b = r2;
                    o54 o54Var = this.b;
                    switch (b) {
                        case 0:
                            o44 o44Var = o54Var.T;
                            j44 j44Var = o44Var.c;
                            int childCount = j44Var.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                ((xs4) j44Var.getChildAt(i6)).a(false, true);
                            }
                            o44Var.d = 0L;
                            o44Var.G.b.a(false, true);
                            o44Var.f();
                            return;
                        case 1:
                            j54 j54Var = o54Var.A0;
                            j44 j44Var2 = j54Var.c;
                            int childCount2 = j44Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((xs4) j44Var2.getChildAt(i7)).a(false, true);
                            }
                            j54Var.d = 0L;
                            j54Var.R.a.a(false, true);
                            j54Var.f();
                            return;
                        case 2:
                            p44 p44Var = o54Var.u1;
                            if (p44Var != null) {
                                p44Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = o54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                c54Var = o54Var.W;
                            } else if (currentItem == 1) {
                                c54Var = o54Var.p0;
                            } else {
                                c54Var = o54Var.H0;
                            }
                            if (c54Var != null) {
                                a54 a54Var = c54Var.d;
                                a54Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                a54Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                a54Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            o34Var.addView(ys4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(y(i5)) >= 255) {
            ezb.h(i5, yxbVar2, t34Var);
        }
        y34Var.G(true);
        t34Var.p(getEmojipacks());
        o34Var.addView(t34Var, h3f.c(36.0f, i));
        View view = new View(context2);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i6 = cyb.wf;
        ezb.h(i6, yxbVar2, view);
        y34 y34Var4 = y34Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, bm.h1(), 51);
        layoutParams.topMargin = bm.M(36.0f);
        o34Var.addView(view, layoutParams);
        ws4 ws4Var = new ws4(context2, yxbVar2);
        this.M = ws4Var;
        m7a m7aVar = new m7a(context2, yxbVar2, (byte) 16);
        this.L = m7aVar;
        m7aVar.setVisibility(8);
        m7aVar.addView(ws4Var, h3f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        o34Var.addView(m7aVar, h3f.e(i, -2, 80));
        if (z2) {
            t3a t3aVar = t3a.b;
            if (z3) {
                q24 q24Var = new q24(this, context2);
                this.h0 = q24Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = q24Var;
                arrayList.add(obj2);
                r24 r24Var = new r24(this, context2);
                this.i0 = r24Var;
                l45Var.b(r24Var);
                r24Var.setClipToPadding(false);
                u44 u44Var = new u44(this);
                this.j0 = u44Var;
                r24Var.setLayoutManager(u44Var);
                r24Var.i(new s24(this));
                r24Var.setPadding(0, M, 0, bm.M(44.0f) + this.q2);
                ((tva) r24Var.getItemAnimator()).m = false;
                t44 t44Var = new t44(this, context2, true, Integer.MAX_VALUE);
                this.o0 = t44Var;
                r24Var.setAdapter(t44Var);
                this.k0 = new t44(this, context2, false, 0);
                r24Var.setOnScrollListener(new n54(this, 2));
                r24Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final o54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        o54 o54Var = this.b;
                        switch (b) {
                            case 0:
                                iz2 e = iz2.e();
                                b44 b44Var2 = o54Var.Q;
                                o54Var.getMeasuredHeight();
                                return e.i(motionEvent, b44Var2, null, o54Var.h2, yxbVar2);
                            case 1:
                                return iz2.e().i(motionEvent, o54Var.i0, o54Var.n0, o54Var.h2, yxbVar2);
                            default:
                                iz2 e2 = iz2.e();
                                w24 w24Var = o54Var.E0;
                                o54Var.getMeasuredHeight();
                                return e2.i(motionEvent, w24Var, o54Var.B0, o54Var.h2, yxbVar2);
                        }
                    }
                });
                ?? r6 = new rf9(this) {
                    public final o54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void c(int i7, View view2) {
                        int i8;
                        String str;
                        byte b = r2;
                        o54 o54Var = this.b;
                        switch (b) {
                            case 0:
                                r24 r24Var2 = o54Var.i0;
                                t44 t44Var2 = o54Var.k0;
                                t44 t44Var3 = o54Var.o0;
                                if (o54Var.u1 != null) {
                                    t44Var3.getClass();
                                    ArrayList arrayList3 = t44Var3.y;
                                    if (r24Var2.getAdapter() == t44Var3) {
                                        if (i7 >= 0) {
                                            int i9 = t44Var3.I;
                                            if (i7 < i9) {
                                                o54Var.u1.u(view2, o54Var.j1.get(i7), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i9 > 0) {
                                                i8 = (i7 - i9) - 1;
                                            } else {
                                                i8 = i7;
                                            }
                                            if (i8 >= 0 && i8 < arrayList3.size()) {
                                                o54Var.u1.u(view2, arrayList3.get(i8), null, t44Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (r24Var2.getAdapter() == t44Var2 && i7 >= 0 && i7 < t44Var2.y.size()) {
                                        o54Var.u1.u(view2, t44Var2.y.get(i7), t44Var2.x, t44Var2.n, true, 0, 0);
                                        o54Var.X();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                ig9 adapter = o54Var.E0.getAdapter();
                                j54 j54Var = o54Var.A0;
                                if (adapter == j54Var) {
                                    str = j54Var.O;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof ucb) {
                                    ucb ucbVar = (ucb) view2;
                                    if (ucbVar.getSticker() != null && ab7.Y3(ucbVar.getSticker()) && !dlc.h(k5.a(o54Var.d1).a).p()) {
                                        iz2.e().n(ucbVar);
                                        return;
                                    }
                                    iz2.e().k();
                                    if (!ucbVar.r) {
                                        ucbVar.r = true;
                                        ucbVar.n = 0.5f;
                                        ucbVar.y = 0L;
                                        tcb tcbVar = ucbVar.a;
                                        tcbVar.setAlpha(0.5f * ucbVar.I);
                                        tcbVar.invalidate();
                                        ucbVar.s = System.currentTimeMillis();
                                        ucbVar.invalidate();
                                        o54Var.u1.x(ucbVar, ucbVar.getSticker(), str2, ucbVar.getParentObject(), ucbVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.n0 = r6;
                r24Var.setOnItemClickListener((rf9) r6);
                q24Var.addView(r24Var, h3f.c(-1.0f, -1));
                t24 t24Var = new t24(this, context2);
                this.p0 = t24Var;
                q24Var.addView(t24Var, new FrameLayout.LayoutParams(-1, bm.h1() + M));
                w34 w34Var = new w34(this, context2, yxbVar2);
                this.q0 = w34Var;
                w34Var.setType(t3aVar);
                w34Var.setUnderlineHeight(bm.h1());
                w34Var.setIndicatorColor(y(i2));
                w34Var.setUnderlineColor(y(i6));
                ezb.h(i5, yxbVar2, w34Var);
                W();
                w34Var.setDelegate(new h24(this, (byte) 2));
                t44Var.F("", "", true, true, true);
            }
            u24 u24Var = new u24(this, context2, z5);
            this.y0 = u24Var;
            py6.d0(i3).D(0);
            py6.d0(i3).z();
            w24 w24Var = new w24(this, context2);
            this.E0 = w24Var;
            l45Var.b(w24Var);
            x24 x24Var = new x24(this);
            this.F0 = x24Var;
            w24Var.setLayoutManager(x24Var);
            x24Var.O = new y24(this);
            w24Var.setPadding(0, bm.M(36.0f), 0, bm.M(44.0f));
            w24Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = u24Var;
            arrayList.add(obj3);
            this.A0 = new j54(this, context2);
            g54 g54Var = new g54(this, context2);
            this.z0 = g54Var;
            w24Var.setAdapter(g54Var);
            w24Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final o54 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    o54 o54Var = this.b;
                    switch (b) {
                        case 0:
                            iz2 e = iz2.e();
                            b44 b44Var2 = o54Var.Q;
                            o54Var.getMeasuredHeight();
                            return e.i(motionEvent, b44Var2, null, o54Var.h2, yxbVar2);
                        case 1:
                            return iz2.e().i(motionEvent, o54Var.i0, o54Var.n0, o54Var.h2, yxbVar2);
                        default:
                            iz2 e2 = iz2.e();
                            w24 w24Var2 = o54Var.E0;
                            o54Var.getMeasuredHeight();
                            return e2.i(motionEvent, w24Var2, o54Var.B0, o54Var.h2, yxbVar2);
                    }
                }
            });
            ?? r4 = new rf9(this) {
                public final o54 b;

                {
                    this.b = this;
                }

                @Override
                public final void c(int i7, View view2) {
                    int i8;
                    String str;
                    byte b = r2;
                    o54 o54Var = this.b;
                    switch (b) {
                        case 0:
                            r24 r24Var2 = o54Var.i0;
                            t44 t44Var2 = o54Var.k0;
                            t44 t44Var3 = o54Var.o0;
                            if (o54Var.u1 != null) {
                                t44Var3.getClass();
                                ArrayList arrayList3 = t44Var3.y;
                                if (r24Var2.getAdapter() == t44Var3) {
                                    if (i7 >= 0) {
                                        int i9 = t44Var3.I;
                                        if (i7 < i9) {
                                            o54Var.u1.u(view2, o54Var.j1.get(i7), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i9 > 0) {
                                            i8 = (i7 - i9) - 1;
                                        } else {
                                            i8 = i7;
                                        }
                                        if (i8 >= 0 && i8 < arrayList3.size()) {
                                            o54Var.u1.u(view2, arrayList3.get(i8), null, t44Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (r24Var2.getAdapter() == t44Var2 && i7 >= 0 && i7 < t44Var2.y.size()) {
                                    o54Var.u1.u(view2, t44Var2.y.get(i7), t44Var2.x, t44Var2.n, true, 0, 0);
                                    o54Var.X();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            ig9 adapter = o54Var.E0.getAdapter();
                            j54 j54Var = o54Var.A0;
                            if (adapter == j54Var) {
                                str = j54Var.O;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof ucb) {
                                ucb ucbVar = (ucb) view2;
                                if (ucbVar.getSticker() != null && ab7.Y3(ucbVar.getSticker()) && !dlc.h(k5.a(o54Var.d1).a).p()) {
                                    iz2.e().n(ucbVar);
                                    return;
                                }
                                iz2.e().k();
                                if (!ucbVar.r) {
                                    ucbVar.r = true;
                                    ucbVar.n = 0.5f;
                                    ucbVar.y = 0L;
                                    tcb tcbVar = ucbVar.a;
                                    tcbVar.setAlpha(0.5f * ucbVar.I);
                                    tcbVar.invalidate();
                                    ucbVar.s = System.currentTimeMillis();
                                    ucbVar.invalidate();
                                    o54Var.u1.x(ucbVar, ucbVar.getSticker(), str2, ucbVar.getParentObject(), ucbVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.B0 = r4;
            w24Var.setOnItemClickListener((rf9) r4);
            ezb.l(w24Var, 21, i5, yxbVar2);
            u24Var.addView(w24Var);
            this.b0 = new k27(w24Var, x24Var);
            a34 a34Var = new a34(this, context2);
            this.H0 = a34Var;
            u24Var.addView(a34Var, new FrameLayout.LayoutParams(-1, bm.h1() + M));
            ys4 ys4Var2 = new ys4(context2, yxbVar2);
            this.I0 = ys4Var2;
            ys4Var2.setVisibility(8);
            ys4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final o54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    c54 c54Var;
                    byte b = r2;
                    o54 o54Var = this.b;
                    switch (b) {
                        case 0:
                            o44 o44Var = o54Var.T;
                            j44 j44Var = o44Var.c;
                            int childCount = j44Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((xs4) j44Var.getChildAt(i62)).a(false, true);
                            }
                            o44Var.d = 0L;
                            o44Var.G.b.a(false, true);
                            o44Var.f();
                            return;
                        case 1:
                            j54 j54Var = o54Var.A0;
                            j44 j44Var2 = j54Var.c;
                            int childCount2 = j44Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((xs4) j44Var2.getChildAt(i7)).a(false, true);
                            }
                            j54Var.d = 0L;
                            j54Var.R.a.a(false, true);
                            j54Var.f();
                            return;
                        case 2:
                            p44 p44Var = o54Var.u1;
                            if (p44Var != null) {
                                p44Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = o54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                c54Var = o54Var.W;
                            } else if (currentItem == 1) {
                                c54Var = o54Var.p0;
                            } else {
                                c54Var = o54Var.H0;
                            }
                            if (c54Var != null) {
                                a54 a54Var = c54Var.d;
                                a54Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                a54Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                a54Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            u24Var.addView(ys4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            b34 b34Var = new b34(this, context2, yxbVar2, eVar, z10);
            this.C0 = b34Var;
            b34Var.setDragEnabled(true);
            b34Var.setWillNotDraw(false);
            b34Var.setType(t3aVar);
            b34Var.setUnderlineHeight(w24Var.canScrollVertically(-1) ? bm.h1() : 0);
            b34Var.setIndicatorColor(y(i2));
            b34Var.setUnderlineColor(y(i6));
            if (viewGroup != null && z10) {
                c34 c34Var = new c34(this, context2);
                this.D0 = c34Var;
                c34Var.addView(b34Var, h3f.e(-1, 36, 51));
                viewGroup.addView(c34Var, h3f.c(-2.0f, -1));
            } else {
                u24Var.addView(b34Var, h3f.e(-1, 36, 51));
            }
            Y(true);
            b34Var.setDelegate(new h24(this, (byte) 4));
            w24Var.setOnScrollListener(new n54(this, 0));
            ws4 ws4Var2 = new ws4(context2, yxbVar2);
            this.O = ws4Var2;
            m7a m7aVar2 = new m7a(context2, yxbVar2, (byte) 16);
            this.N = m7aVar2;
            m7aVar2.setVisibility(8);
            m7aVar2.addView(ws4Var2, h3f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            u24Var.addView(m7aVar2, h3f.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        d34 d34Var = new d34(this, context2);
        this.h = d34Var;
        d34Var.b(new e45(l45Var, d34Var));
        d34Var.setOverScrollMode(2);
        i44 i44Var = new i44(this);
        this.M0 = i44Var;
        d34Var.setAdapter(i44Var);
        e34 e34Var = new e34(this, context2);
        this.y = e34Var;
        e34Var.setHapticFeedbackEnabled(true);
        e34Var.setImageResource(2131232766);
        int t = z7 ? t(0.6f) : y(cyb.Df);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e34Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        e34Var.setScaleType(scaleType);
        e34Var.setContentDescription(hi6.M0(2131754916, null));
        e34Var.setFocusable(true);
        e34Var.setOnClickListener(new Object());
        r9f.a(e34Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, h3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (bm.h1() / bm.p) + 40.0f));
        } else {
            addView(frameLayout, h3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, h3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, bm.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, h3f.e(-1, 48, 80));
            frameLayout3.addView(e34Var, h3f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.E = imageView;
                imageView.setImageResource(2131232769);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(cyb.Df), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(hi6.M0(2131745129, null));
                r9f.a(imageView);
                frameLayout3.addView(imageView, h3f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final o54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        c54 c54Var;
                        byte b = r2;
                        o54 o54Var = this.b;
                        switch (b) {
                            case 0:
                                o44 o44Var = o54Var.T;
                                j44 j44Var = o44Var.c;
                                int childCount = j44Var.getChildCount();
                                for (int i62 = 0; i62 < childCount; i62++) {
                                    ((xs4) j44Var.getChildAt(i62)).a(false, true);
                                }
                                o44Var.d = 0L;
                                o44Var.G.b.a(false, true);
                                o44Var.f();
                                return;
                            case 1:
                                j54 j54Var = o54Var.A0;
                                j44 j44Var2 = j54Var.c;
                                int childCount2 = j44Var2.getChildCount();
                                for (int i7 = 0; i7 < childCount2; i7++) {
                                    ((xs4) j44Var2.getChildAt(i7)).a(false, true);
                                }
                                j54Var.d = 0L;
                                j54Var.R.a.a(false, true);
                                j54Var.f();
                                return;
                            case 2:
                                p44 p44Var = o54Var.u1;
                                if (p44Var != null) {
                                    p44Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = o54Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    c54Var = o54Var.W;
                                } else if (currentItem == 1) {
                                    c54Var = o54Var.p0;
                                } else {
                                    c54Var = o54Var.H0;
                                }
                                if (c54Var != null) {
                                    a54 a54Var = c54Var.d;
                                    a54Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    a54Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    a54Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            k38 k38Var = new k38(context2, yxbVar2);
            this.x = k38Var;
            k38Var.setViewPager(d34Var);
            k38Var.setShouldExpand(false);
            k38Var.setIndicatorHeight(bm.M(3.0f));
            k38Var.setIndicatorColor(hp2.o(y(cyb.Af), 20));
            k38Var.setUnderlineHeight(0);
            k38Var.setTabPaddingLeftRight(bm.M(11.0f));
            k38Var.setPadding(bm.M(4.0f), bm.M(11.0f), bm.M(4.0f), bm.M(11.0f));
            frameLayout3.addView(k38Var, h3f.e(-2, 48, 81));
            k38Var.setOnPageChangeListener(new g34(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.F = imageView2;
            imageView2.setImageResource(2131232768);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(cyb.Df), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(hi6.M0(2131745476, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, h3f.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final o54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    c54 c54Var;
                    byte b = r2;
                    o54 o54Var = this.b;
                    switch (b) {
                        case 0:
                            o44 o44Var = o54Var.T;
                            j44 j44Var = o44Var.c;
                            int childCount = j44Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((xs4) j44Var.getChildAt(i62)).a(false, true);
                            }
                            o44Var.d = 0L;
                            o44Var.G.b.a(false, true);
                            o44Var.f();
                            return;
                        case 1:
                            j54 j54Var = o54Var.A0;
                            j44 j44Var2 = j54Var.c;
                            int childCount2 = j44Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((xs4) j44Var2.getChildAt(i7)).a(false, true);
                            }
                            j54Var.d = 0L;
                            j54Var.R.a.a(false, true);
                            j54Var.f();
                            return;
                        case 2:
                            p44 p44Var = o54Var.u1;
                            if (p44Var != null) {
                                p44Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = o54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                c54Var = o54Var.W;
                            } else if (currentItem == 1) {
                                c54Var = o54Var.p0;
                            } else {
                                c54Var = o54Var.H0;
                            }
                            if (c54Var != null) {
                                a54 a54Var = c54Var.d;
                                a54Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                a54Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                a54Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, h3f.d(56, 48.0f, (hi6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            wv9 f0 = cyb.f0(bm.M(56.0f), y(i5), y(i5));
            r9f.a(e34Var);
            e34Var.setPadding(0, 0, bm.M(2.0f), 0);
            e34Var.setBackground(f0);
            e34Var.setContentDescription(hi6.M0(2131754916, null));
            e34Var.setFocusable(true);
            frameLayout3.addView(e34Var, h3f.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(d34Var, 0, h3f.e(-1, -1, 51));
        ac acVar = new ac(context2, (byte) 18);
        this.O0 = acVar;
        int M2 = bm.M(6.0f);
        int i7 = cyb.bg;
        ShapeDrawable Y = cyb.Y(M2, y(i7));
        azb M3 = ezb.M(i7);
        acVar.setBackground(Y);
        ezb.j(acVar, Y, M3, null, yxbVar2);
        ezb.X(acVar, cyb.ag, yxbVar2);
        acVar.setPadding(bm.M(12.0f), bm.M(7.0f), bm.M(12.0f), bm.M(7.0f));
        acVar.setGravity(16);
        acVar.setTextSize(1, 14.0f);
        acVar.setVisibility(4);
        addView(acVar, h3f.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = bm.M(bm.R1() ? 40.0f : 32.0f);
        Field field = c04.f;
        c04 c04Var = new c04(new b04(context2, yxbVar2));
        Field field2 = c04.f;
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
            c04.f = field2;
        }
        if (field2 != null) {
            try {
                c04Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(c04Var);
                c04.f.set(c04Var, c04.g);
            } catch (Exception unused3) {
                c04Var.a = null;
            }
        }
        this.C1 = c04Var;
        c04Var.c.setOnSelectionUpdateListener(new la2(this, (byte) 24));
        this.B1 = lj7.d1().getInt("selected_page", 0);
        HashMap hashMap = qy3.h;
        if (!qy3.k) {
            qy3.k = true;
            SharedPreferences d1 = lj7.d1();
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
                    qy3.s();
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
                        String[] strArr2 = qy3.o;
                        if (i12 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i12], Integer.valueOf(strArr2.length - i12));
                        i12++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    qy3.s();
                }
                qy3.t();
            } catch (Exception e) {
                bg4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        qy3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z12 = true;
                bg4.g(e2, true);
                y34Var2 = y34Var4;
                z11 = false;
            }
        }
        y34Var2 = y34Var4;
        z11 = false;
        z12 = true;
        y34Var2.F(z11);
        I(z12, z2, z3, z11);
        if (Build.VERSION.SDK_INT >= 31) {
            st3 st3Var = new st3(z11);
            this.k2 = st3Var;
            l45Var.a(st3Var);
            m55 m55Var = new m55(null);
            m55Var.f = i55Var;
            m55Var.d = st3Var;
            m55Var.e = -2;
            tm0Var = new tm0(m55Var, m55Var, m55Var);
            tm0Var.k = true;
            int M4 = bm.M(ye6.e(262144) ? 8.0f : 48.0f);
            tm0Var.d = M4;
            tm0Var.e = M4;
            tm0Var.j = l45Var;
        } else {
            i55 i55Var3 = i55Var;
            tm0Var = new tm0(i55Var3, i55Var3, i55Var3);
            tm0Var.j = l45Var;
            this.k2 = null;
        }
        this.l2 = new jc0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(tm0Var);
        l45Var.i(this);
        l45Var.a = new h24(this, (byte) 0);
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
        if (qy3.b(str)) {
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
        o9d o9dVar = this.M2;
        if (o9dVar != null) {
            o9dVar.a();
            this.M2 = null;
        }
        o9d o9dVar2 = this.N2;
        if (o9dVar2 != null) {
            o9dVar2.a();
            this.N2 = null;
            this.O2 = false;
        }
    }

    public final void B(boolean z, boolean z2) {
        b54 b54Var;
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
        d34 d34Var = this.h;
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
                if (d34Var.getCurrentItem() != 2) {
                    d34Var.x(2, false);
                }
                b34 b34Var = this.C0;
                if (b34Var != null) {
                    this.T0 = true;
                    int i3 = this.H1;
                    if (i3 >= 0) {
                        b34Var.m(i3);
                    } else {
                        int i4 = this.G1;
                        if (i4 >= 0) {
                            b34Var.m(i4);
                        } else {
                            b34Var.m(this.F1);
                        }
                    }
                    this.T0 = false;
                    this.F0.g1(0, 0);
                }
            } else if (i2 == 2) {
                L(false, false);
                Q(false, false);
                if (d34Var.getCurrentItem() != 1) {
                    d34Var.x(1, false);
                }
                w34 w34Var = this.q0;
                if (w34Var != null) {
                    w34Var.m(0);
                }
                t24 t24Var = this.p0;
                if (t24Var != null && (b54Var = t24Var.r) != null) {
                    b54Var.P1(null);
                }
            }
        } else {
            L(true, false);
            Q(false, false);
            if (d34Var.getCurrentItem() != 0) {
                d34Var.x(0, !z);
            }
            if (z2) {
                bm.g3(new g24(this, (byte) 3), 350L);
            }
        }
        M(true);
    }

    public final void C() {
        g54 g54Var = this.z0;
        if (g54Var != null) {
            g54Var.f();
        }
        j54 j54Var = this.A0;
        if (j54Var != null) {
            j54Var.f();
        }
        if (iz2.e().E) {
            iz2.e().b();
        }
        iz2.e().k();
    }

    public final void D(int i) {
        p44 p44Var = this.u1;
        if ((p44Var != null && p44Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView x = x(i);
        this.R0[i] = 0;
        x.setTranslationY(0.0f);
    }

    public final void F(int i, int i2) {
        p34 p34Var = this.R;
        View m = p34Var.m(i);
        int K0 = p34Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > p34Var.J * 9.0f) || !goa.c()) {
            if (p34Var.K0() < i) {
                i3 = 0;
            }
            k27 k27Var = this.c0;
            k27Var.b = i3;
            k27Var.d(i, i2, false, false);
            return;
        }
        this.K0 = true;
        cz3 cz3Var = new cz3((byte) 1, this.Q.getContext(), this);
        cz3Var.a = i;
        cz3Var.p = i2;
        p34Var.v0(cz3Var);
    }

    public final void G(int i, int i2) {
        x24 x24Var = this.F0;
        View m = x24Var.m(i);
        int K0 = x24Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (x24Var.K0() < i) {
                i3 = 0;
            }
            k27 k27Var = this.b0;
            k27Var.b = i3;
            k27Var.d(i, i2, false, false);
            return;
        }
        this.K0 = true;
        this.E0.D0(i);
    }

    public final void H(x44 x44Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        p44 p44Var;
        m41 m41Var;
        if (x44Var != null) {
            if (x44Var.getSpan() != null) {
                if (this.u1 != null) {
                    long j = x44Var.getSpan().documentId;
                    TLRPC.Document document = x44Var.getSpan().document;
                    c44 c44Var = x44Var.e;
                    if (c44Var != null && c44Var.i) {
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
                            c44 c44Var2 = (c44) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = c44Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) c44Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) c44Var2.c.get(i2);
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
                        str4 = ab7.U(document);
                    } else {
                        str4 = null;
                    }
                    if (!ab7.o3(document) && !dlc.h(i3).p() && (((p44Var = this.u1) == null || !p44Var.h()) && !this.V0 && !z)) {
                        M(false);
                        e eVar = this.Z1;
                        if (eVar != null) {
                            m41Var = m41.b0(eVar);
                        } else {
                            m41Var = new m41(this.r, this.a2);
                        }
                        if (!this.i2 && eVar != null) {
                            m41Var.K(2131624188, bm.V2(hi6.M0(2131743421, null)), hi6.M0(2131747459, null), new g24(this, (byte) 5)).j();
                        } else {
                            m41Var.r(document, bm.V2(hi6.M0(2131743422, null)), hi6.M0(2131746677, null), new g24(this, (byte) 4)).j();
                        }
                        this.i2 = !this.i2;
                        return;
                    }
                    this.D2 = SystemClock.elapsedRealtime();
                    M(true);
                    d("animated_" + j);
                    this.u1.w(j, document, str4, x44Var.c);
                    return;
                }
                return;
            }
            this.D2 = SystemClock.elapsedRealtime();
            M(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) x44Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!x44Var.c && (str3 = (String) qy3.j.get(str2)) != null) {
                    str2 = c(str2, str3);
                }
                d(str2);
                p44 p44Var2 = this.u1;
                if (p44Var2 != null) {
                    p44Var2.m(qy3.c(str2));
                    return;
                }
                return;
            }
            p44 p44Var3 = this.u1;
            if (p44Var3 != null) {
                p44Var3.m(qy3.c(str));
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
            if (((k54) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((k54) arrayList2.get(i));
            }
            if (((k54) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((k54) arrayList2.get(i));
            }
            if (((k54) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((k54) arrayList2.get(i));
            }
            i++;
        }
        k38 k38Var = this.x;
        if (k38Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            bm.W3(k38Var, z5, 1.0f, true, z4);
        }
        d34 d34Var = this.h;
        if (d34Var != null) {
            d34Var.setAdapter(null);
            d34Var.setAdapter(this.M0);
            if (k38Var != null) {
                k38Var.setViewPager(d34Var);
            }
        }
    }

    public final void J(final ws4 ws4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        j54 j54Var;
        o44 o44Var;
        if (stickerSet != null) {
            if (!z || (o44Var = this.T) == null || o44Var.d == stickerSet.id) {
                if (!z && (j54Var = this.A0) != null && j54Var.d != stickerSet.id) {
                    return;
                }
                final boolean D0 = py6.d0(this.d1).D0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (D0) {
                    if (z3) {
                        G = hi6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = hi6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = hi6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = hi6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = hi6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = hi6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                ws4Var.i(G, z2, true);
                ws4Var.m0.a(!D0, z2);
                ws4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        o54 o54Var = o54.this;
                        py6 d0 = py6.d0(o54Var.d1);
                        Context context = o54Var.getContext();
                        if (D0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = o54Var.Z1;
                        FrameLayout frameLayout = o54Var.s;
                        ws4 ws4Var2 = ws4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        d0.j2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new xfa(o54Var, ws4Var2, tLObject2, stickerSet2, document2, z6), false);
                        o54Var.J(ws4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void K(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        k38 k38Var = this.x;
        if (k38Var != null) {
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
            LinearLayout linearLayout = k38Var.d;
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
                d34 d34Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && d34Var.getCurrentItem() != 0) {
                        L(true, true);
                        Q(false, true);
                        d34Var.x(0, false);
                    }
                } else if (i2 != 0 && d34Var.getCurrentItem() != 1) {
                    L(false, true);
                    Q(false, true);
                    d34Var.x(1, false);
                }
            }
        }
    }

    public final void L(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        e34 e34Var = this.y;
        Object tag = e34Var.getTag();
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
            e34Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    e34Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.G = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(e34Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(e34Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(e34Var, View.SCALE_Y, f5));
                this.G.setDuration(200L);
                this.G.setInterpolator(f73.g);
                this.G.addListener(new l34(this, z, (byte) 0));
                this.G.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            e34Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            e34Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            e34Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            e34Var.setVisibility(i);
        }
    }

    public final void M(boolean z) {
        Integer num;
        this.I = 0.0f;
        p44 p44Var = this.u1;
        if (p44Var != null && p44Var.z()) {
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
            ac5 v = v(i);
            int K0 = v.K0();
            if (z) {
                if (K0 == 1 || K0 == 2) {
                    v.m0(0);
                    D(i);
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
        TLRPC.Chat M0 = lj7.s1(this.d1).M0(Long.valueOf(this.v1));
        if (M0 != null) {
            ac acVar = this.O0;
            if (z) {
                if (!bf2.N(M0) && (tL_chatBannedRights = M0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.Z1;
                    if (!(eVar instanceof gw1) || !((gw1) eVar).U4()) {
                        if (z2) {
                            acVar.setText(hi6.M0(2131749284, null));
                        } else if (z3) {
                            acVar.setText(hi6.M0(2131749283, null));
                        } else {
                            acVar.setText(hi6.M0(2131749277, null));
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
                            acVar.setText(hi6.M0(2131753928, null));
                        } else if (z3) {
                            acVar.setText(hi6.M0(2131753954, null));
                        } else {
                            acVar.setText(hi6.M0(2131753919, null));
                        }
                    } else {
                        if (z2) {
                            acVar.setText(hi6.a0("AttachPlainRestricted", null, 2131753929, hi6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            acVar.setText(hi6.a0("AttachGifRestricted", null, 2131753955, hi6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            acVar.setText(hi6.a0("AttachStickersRestricted", null, 2131753920, hi6.v(tL_chatBannedRights3.until_date)));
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
            m24 m24Var = this.Q2;
            if (m24Var != null) {
                bm.r(m24Var);
            }
            if (z) {
                m24 m24Var2 = new m24(this, z2, z3, (byte) 0);
                this.Q2 = m24Var2;
                bm.g3(m24Var2, 3500L);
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
                this.H.addListener(new l34(this, z, (byte) 1));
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
        r24 r24Var = this.i0;
        if (r24Var != null) {
            int childCount = r24Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = r24Var.getChildAt(i);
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
        c54 c54Var;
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
        u14 u14Var;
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
            int i = cyb.tf;
            setBackgroundColor(y(i));
            if (this.e0) {
                view.setBackgroundColor(y(i));
            }
        } else {
            Drawable background = getBackground();
            int y16 = y(cyb.tf);
            if (background != null && (background != this.G2 || y16 != this.H2)) {
                this.G2 = background;
                this.H2 = y16;
                background.setColorFilter(new PorterDuffColorFilter(y16, PorterDuff.Mode.MULTIPLY));
            }
        }
        t34 t34Var = this.J;
        if (t34Var != null) {
            if (this.v0) {
                t34Var.setBackgroundColor(y(cyb.tf));
                this.P.setBackgroundColor(y(cyb.wf));
            } else {
                t34Var.setBackground(null);
            }
        }
        c04 c04Var = this.C1;
        if (c04Var != null) {
            c04Var.c.a();
        }
        int i2 = 0;
        while (true) {
            c54Var = this.W;
            z = this.j2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                c54Var = this.H0;
            } else if (i2 != 1) {
                c54Var = this.p0;
            }
            if (c54Var != null) {
                a54 a54Var = c54Var.d;
                FrameLayout frameLayout = c54Var.n;
                boolean z4 = this.v0;
                View view2 = c54Var.f;
                if (z4) {
                    view2.setBackgroundColor(y(cyb.tf));
                } else {
                    view2.setBackground(null);
                }
                c54Var.e.setBackgroundColor(y(cyb.wf));
                a5a a5aVar = c54Var.c;
                if (z) {
                    y12 = t(0.4f);
                } else {
                    y12 = y(cyb.vf);
                }
                a5aVar.a(y12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    y13 = t(0.06f);
                } else {
                    y13 = y(cyb.uf);
                }
                cyb.A1(y13, background2);
                frameLayout.invalidate();
                if (z) {
                    y14 = t(0.45f);
                } else {
                    y14 = y(cyb.vf);
                }
                a54Var.setHintTextColor(y14);
                if (z) {
                    y15 = t(0.8f);
                } else {
                    y15 = y(cyb.A6);
                }
                a54Var.setTextColor(y15);
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(y(cyb.Mf));
        }
        b44 b44Var = this.Q;
        if (b44Var != null) {
            b44Var.setGlowColor(y(cyb.tf));
        }
        w24 w24Var = this.E0;
        if (w24Var != null) {
            w24Var.setGlowColor(y(cyb.tf));
        }
        b34 b34Var = this.C0;
        if (b34Var != null) {
            b34Var.setIndicatorColor(y(cyb.Cf));
            b34Var.setUnderlineColor(y(cyb.wf));
            if (this.v0) {
                b34Var.setBackgroundColor(y(cyb.tf));
            } else {
                b34Var.setBackground(null);
            }
        }
        w34 w34Var = this.q0;
        if (w34Var != null) {
            w34Var.setIndicatorColor(y(cyb.Cf));
            w34Var.setUnderlineColor(y(cyb.wf));
            if (this.v0) {
                w34Var.setBackgroundColor(y(cyb.tf));
            } else {
                w34Var.setBackground(null);
            }
        }
        if (z) {
            y = t(0.6f);
        } else {
            y = y(cyb.Df);
        }
        if (y != this.I2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.I2 = y;
        e34 e34Var = this.y;
        if (e34Var != null) {
            if (z2) {
                e34Var.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
            }
            if (c54Var == null) {
                Drawable background3 = e34Var.getBackground();
                int i3 = cyb.tf;
                cyb.F1(background3, y(i3), false);
                cyb.F1(e34Var.getBackground(), y(i3), true);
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
                ((ShapeDrawable) acVar.getBackground()).getPaint().setColor(y(cyb.bg));
                acVar.invalidate();
            }
            acVar.setTextColor(y(cyb.ag));
        }
        t44 t44Var = this.k0;
        if (t44Var != null) {
            v44 v44Var = t44Var.e;
            int i4 = cyb.xf;
            int y17 = y(i4);
            if (y17 != this.J2) {
                this.J2 = y17;
                v44Var.a.setColorFilter(new PorterDuffColorFilter(y17, PorterDuff.Mode.MULTIPLY));
            }
            v44Var.b.setTextColor(y(i4));
            v44Var.c.setProgressColor(y(cyb.b6));
        }
        int y18 = y(cyb.xi);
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
                y10 = y(cyb.zf);
            }
            cyb.C1(drawable, y10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                y11 = t(0.8f);
            } else {
                y11 = y(cyb.Af);
            }
            cyb.C1(drawable2, y11, true);
            i5++;
        }
        if (t34Var != null && (u14Var = t34Var.y) != null) {
            u14Var.d();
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
                y8 = y(cyb.yf);
            }
            cyb.C1(drawable3, y8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                y9 = t(0.8f);
            } else {
                y9 = y(cyb.Af);
            }
            cyb.C1(drawable4, y9, true);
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
                y6 = y(cyb.yf);
            }
            cyb.C1(drawable5, y6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                y7 = t(0.8f);
            } else {
                y7 = y(cyb.Af);
            }
            cyb.C1(drawable6, y7, true);
            i7++;
        }
        rxb rxbVar = this.b2;
        if (rxbVar != null) {
            if (z) {
                y4 = t(0.4f);
            } else {
                y4 = y(cyb.zf);
            }
            cyb.C1(rxbVar, y4, false);
            if (z) {
                y5 = t(0.8f);
            } else {
                y5 = y(cyb.Af);
            }
            cyb.C1(rxbVar, y5, true);
        }
        rxb rxbVar2 = this.c2;
        if (rxbVar2 != null) {
            if (z) {
                y2 = t(0.4f);
            } else {
                y2 = y(cyb.Cf);
            }
            cyb.C1(rxbVar2, y2, false);
            if (z) {
                y3 = t(0.8f);
            } else {
                y3 = y(cyb.Cf);
            }
            cyb.C1(rxbVar2, y3, true);
        }
    }

    public final void U() {
        b44 b44Var = this.Q;
        if (b44Var != null) {
            for (int i = 0; i < b44Var.getChildCount(); i++) {
                View childAt = b44Var.getChildAt(i);
                if (childAt instanceof g44) {
                    ((g44) childAt).a(true);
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
                y34 y34Var = this.S;
                int i4 = y34Var.c;
                ArrayList arrayList = y34Var.y;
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
                        String[][] strArr = k04.e;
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
                        ArrayList<c44> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                c44 c44Var = (c44) this.r1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = c44Var.b.id;
                                    if (j == j2 && (!c44Var.g || (!c44Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = k04.a;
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
        b54 b54Var;
        int i2;
        boolean z3;
        boolean z4;
        w34 w34Var = this.q0;
        int currentPosition = w34Var.getCurrentPosition();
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
        w34Var.d(false);
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        Drawable[] drawableArr = this.a1;
        if (!isEmpty) {
            this.s0 = 0;
            w34Var.b(0, drawableArr[0]).setContentDescription(hi6.M0(2131746006, null));
            i = 1;
        } else {
            i = 0;
        }
        this.t0 = i;
        w34Var.b(1, drawableArr[1]).setContentDescription(hi6.M0(2131750793, null));
        this.u0 = i + 1;
        Typeface typeface = bm.a;
        int i4 = this.d1;
        ArrayList arrayList = lj7.s1(i4).A3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            my3 g = qy3.g(str);
            if (g != null) {
                TLRPC.Document V = py6.d0(i4).V(str);
                String j = ps9.j(i5 + 3, "tab");
                int i6 = w34Var.y;
                w34Var.y = i6 + 1;
                sdb sdbVar = (sdb) w34Var.n.get(j);
                if (sdbVar != null) {
                    w34Var.g(j, sdbVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    sdbVar = new sdb(w34Var.getContext(), 2);
                    sdbVar.setFocusable(true);
                    sdbVar.setOnClickListener(new pu8(w34Var, (byte) 16));
                    sdbVar.setExpanded(w34Var.g0);
                    sdbVar.a(w34Var.j0);
                    w34Var.e.addView(sdbVar, i6);
                }
                sdbVar.d = false;
                sdbVar.setTag(2131296463, Integer.valueOf(i6));
                sdbVar.setTag(2131296593, g);
                sdbVar.setTag(2131296587, V);
                if (i6 == w34Var.E) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                sdbVar.setSelected(z4);
                w34Var.h.put(j, sdbVar);
                sdbVar.setContentDescription(str);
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
        w34Var.h();
        w34Var.q();
        if (z && isEmpty) {
            w34Var.m(this.t0);
            t24 t24Var = this.p0;
            if (t24Var != null && (b54Var = t24Var.r) != null) {
                b54Var.P1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = rrc.a;
        if (w34Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    w34Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                w34Var.k(i7 - 1, 0);
            }
        }
    }

    public final void X() {
        t44 t44Var;
        int size = this.j1.size();
        long p = py6.p(Integer.MAX_VALUE, this.j1);
        ArrayList arrayList = new ArrayList(py6.d0(this.d1).j0);
        this.j1 = arrayList;
        long p2 = py6.p(Integer.MAX_VALUE, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            W();
        }
        if ((size != this.j1.size() || p != p2) && (t44Var = this.o0) != null) {
            t44Var.f();
        }
    }

    public final void Y(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        yxb yxbVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final b34 b34Var = this.C0;
        if (b34Var != null) {
            qyb qybVar = b34Var.e;
            if (b34Var.s != null) {
                return;
            }
            this.G1 = -2;
            this.H1 = -2;
            this.I1 = -2;
            this.J1 = -2;
            final byte b2 = 0;
            this.f0 = false;
            this.F1 = 0;
            int currentPosition = b34Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.z1.size() != 0 || this.A1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            b34Var.d(z2);
            int i2 = this.d1;
            py6 d0 = py6.d0(i2);
            SharedPreferences sharedPreferences = lj7.s1(i2).b4;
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
            m54 m54Var = this.G0;
            if (m54Var != null) {
                m54Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            yxb yxbVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (d0.v0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                sdb c = b34Var.c(i, drawableArr[i]);
                c.h.setText(hi6.M0(2131750790, null));
                c.setContentDescription(hi6.M0(2131750792, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                sdb c2 = b34Var.c(1, drawableArr[1]);
                c2.h.setText(hi6.M0(2131750797, null));
                c2.setContentDescription(hi6.M0(2131750800, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                sdb c3 = b34Var.c(0, drawableArr[0]);
                c3.h.setText(hi6.M0(2131746005, null));
                c3.setContentDescription(hi6.M0(2131746006, null));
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
            ArrayList w0 = lj7.s1(i2).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = lj7.s1(i2).b4.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat M0 = lj7.s1(i2).M0(Long.valueOf(this.K1.id));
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
                    TLRPC.Chat M02 = lj7.s1(i2).M0(Long.valueOf(this.K1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + M02.id;
                        int i10 = b34Var.y;
                        b34Var.y = i10 + 1;
                        sdb sdbVar = (sdb) b34Var.n.get(str);
                        if (sdbVar != null) {
                            b34Var.g(str, sdbVar, i10);
                        } else {
                            sdbVar = new sdb(b34Var.getContext(), b2);
                            sdbVar.setFocusable(true);
                            sdbVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    b34 b34Var2 = b34Var;
                                    switch (b3) {
                                        case 0:
                                            b34Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            b34Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            qybVar.addView(sdbVar, i10);
                            sdbVar.x = true;
                            ad0 ad0Var = new ad0(yxbVar2);
                            ad0Var.s(bm.M(14.0f));
                            ad0Var.p(M02);
                            int i11 = b34Var.a;
                            mf0 mf0Var = sdbVar.e;
                            mf0Var.setLayerNum(i11);
                            mf0Var.g(M02, ad0Var);
                            mf0Var.setAspectFit(true);
                            sdbVar.setExpanded(b34Var.g0);
                            sdbVar.a(b34Var.j0);
                            sdbVar.h.setText(M02.title);
                        }
                        sdbVar.d = true;
                        sdbVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == b34Var.E) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        sdbVar.setSelected(z5);
                        b34Var.h.put(str, sdbVar);
                    }
                    b = 0;
                    yxbVar = null;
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
                    Object x = wf4.x(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (x == null || tL_messages_stickerSet5.set.gifs) {
                        x = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = b34Var.y;
                    b34Var.y = i13 + 1;
                    sdb sdbVar2 = (sdb) b34Var.n.get(str2);
                    if (sdbVar2 != null) {
                        b34Var.g(str2, sdbVar2, i13);
                    } else {
                        sdbVar2 = new sdb(b34Var.getContext(), 0);
                        sdbVar2.setFocusable(true);
                        sdbVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                b34 b34Var2 = b34Var;
                                switch (b3) {
                                    case 0:
                                        b34Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        b34Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        sdbVar2.setExpanded(b34Var.g0);
                        sdbVar2.a(b34Var.j0);
                        qybVar.addView(sdbVar2, i13);
                    }
                    sdbVar2.e.setLayerNum(b34Var.a);
                    b = 0;
                    sdbVar2.d = false;
                    sdbVar2.setTag(x);
                    sdbVar2.setTag(2131296463, Integer.valueOf(i13));
                    sdbVar2.setTag(2131296593, tL_messages_stickerSet5);
                    sdbVar2.setTag(2131296587, document);
                    if (i13 == b34Var.E) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    sdbVar2.setSelected(z4);
                    b34Var.h.put(str2, sdbVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    yxbVar = null;
                    sb.append(hi6.M0(2131754752, null));
                    sdbVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                yxbVar2 = yxbVar;
            }
            b34Var.h();
            b34Var.q();
            if (currentPosition != 0) {
                b34Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Z() {
        boolean z;
        int i;
        c34 c34Var = this.D0;
        b34 b34Var = this.C0;
        if (b34Var != null && c34Var == null && this.u1 != null) {
            b34Var.setTranslationY(this.u1.o() * (-bm.M(50.0f)));
        }
        if (c34Var == null) {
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
        c34Var.setVisibility(i);
        if (z) {
            Rect rect = this.y2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.y0, rect, null);
            float o = this.u1.o() * bm.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.Y1 = false;
            }
            c34Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - c34Var.getTop()) - b34Var.getExpandedOffset()) - o;
            if (c34Var.getTranslationY() != translationY) {
                c34Var.setTranslationY(translationY);
                c34Var.invalidate();
            }
        }
        if (this.Y1 && z && this.Q0) {
            b34Var.i(true, this.X1);
            return;
        }
        this.Y1 = false;
        b34Var.i(false, this.X1);
    }

    @Override
    public final void a(int i) {
        setBottomInset(i);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o54.a0():void");
    }

    @Override
    public final void b(float f) {
        this.r2 = f;
        S();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || qy3.h(str)) {
                qy3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    qy3.t();
                    this.S.F(false);
                }
                qy3.s();
                if (!this.d2) {
                    ArrayList arrayList = this.B2;
                    if (arrayList == null) {
                        this.B2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = qy3.i;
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
        xmc xmcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = rv7.z0;
        y34 y34Var = this.S;
        g24 g24Var = this.R2;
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
                    bm.r(g24Var);
                    bm.g3(g24Var, 100L);
                    return;
                }
                y34Var.F(false);
            }
        } else if (i == rv7.t3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                y34Var.F(true);
            }
        } else if (i == rv7.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == rv7.B0) {
            a0();
            k38 k38Var = this.x;
            if (k38Var != null) {
                int childCount = k38Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    k38Var.getChildAt(i4).invalidate();
                }
            }
            Y(false);
        } else if (i == rv7.C0) {
            if (y34Var != null) {
                y34Var.F(false);
            }
        } else {
            int i5 = rv7.D0;
            o44 o44Var = this.T;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    j54 j54Var = this.A0;
                    if (j54Var != null && j54Var.d == longValue2 && j54Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        j54Var.f = tL_messages_stickerSet.documents;
                        j54Var.f();
                    }
                    if (o44Var != null && o44Var.d == longValue2 && o44Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        o44Var.f = tL_messages_stickerSet.documents;
                        o44Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.K1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    Y(false);
                }
                HashMap hashMap = this.s1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((xmc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (xmcVar = (xmc) hashMap.remove(l)) != null) {
                    xmcVar.a(tL_messages_stickerSet);
                }
                bm.r(g24Var);
                bm.g3(g24Var, 100L);
                return;
            }
            int i6 = rv7.n4;
            b44 b44Var = this.Q;
            if (i == i6) {
                w24 w24Var = this.E0;
                if (w24Var != null) {
                    int childCount2 = w24Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = w24Var.getChildAt(i7);
                        if ((childAt instanceof rdb) || (childAt instanceof ucb)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (b44Var != null) {
                    b44Var.invalidate();
                    int childCount3 = b44Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = b44Var.getChildAt(i8);
                        if (childAt2 instanceof x44) {
                            childAt2.invalidate();
                        }
                    }
                }
                c04 c04Var = this.C1;
                if (c04Var != null) {
                    c04Var.c.invalidate();
                }
                w34 w34Var = this.q0;
                if (w34Var != null) {
                    qyb qybVar = w34Var.e;
                    int childCount4 = qybVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        qybVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == rv7.M2) {
                if (b44Var != null && this.e0) {
                    if ((this.W.c.k == 2 || b44Var.getAdapter() == o44Var) && !TextUtils.isEmpty(o44Var.w)) {
                        o44Var.E(o44Var.w, true);
                    }
                }
            } else if (i == rv7.k5) {
                if (y34Var != null) {
                    y34Var.F(false);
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
                int p1 = cyb.p1(S0, y(cyb.tf));
                int i = this.A2;
                GradientDrawable gradientDrawable = this.z2;
                if (i != p1) {
                    gradientDrawable.setColors(new int[]{p1, cyb.p1(0.66f, p1), hp2.o(p1, 0)});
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
        if (i == 2 || w(i).M(0) == null) {
            return;
        }
        m34 m34Var = new m34(getContext(), i2);
        m34Var.a = !z ? 1 : 0;
        v(i).v0(m34Var);
    }

    public final void g(boolean z) {
        if (z) {
            X();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = py6.d0(i).j0(0, true);
        this.l1 = py6.d0(i).j0(2, false);
        if (dlc.h(i).p()) {
            this.m1 = py6.d0(i).j0(7, false);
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
        if (lj7.s1(i).N3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (ab7.Y3((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (ab7.Y3((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            Y(false);
        }
        g54 g54Var = this.z0;
        if (g54Var != null) {
            g54Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<c44> getEmojipacks() {
        ArrayList<c44> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i < arrayList2.size()) {
                c44 c44Var = (c44) arrayList2.get(i);
                boolean z = c44Var.g;
                ArrayList arrayList3 = this.q1;
                if ((!z && (c44Var.f || arrayList3.contains(Long.valueOf(c44Var.b.id)))) || (c44Var.g && !c44Var.f && !arrayList3.contains(Long.valueOf(c44Var.b.id)))) {
                    arrayList.add(c44Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return qy3.i;
        }
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        if (qy3.i.size() != this.C2) {
            this.B2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = qy3.i;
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
        b34 b34Var = this.C0;
        if (b34Var == null) {
            return 0.0f;
        }
        return b34Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        p44 p44Var = this.u1;
        on0 on0Var = this.b;
        b44 b44Var = this.Q;
        o24 o24Var = this.W;
        if (p44Var != null && p44Var.z()) {
            eh9 M = b44Var.M(0);
            if (M == null) {
                o24Var.e(true, !z);
            } else {
                if (M.a.getTop() < b44Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                o24Var.e(z2, !z);
            }
            N(false, !z);
            o24Var.setTranslationY(on0Var.e * bm.M(15.0f));
        } else if (o24Var != null && b44Var != null) {
            eh9 M2 = b44Var.M(0);
            if (M2 != null) {
                i = M2.a.getTop();
            } else {
                i = -this.c1;
            }
            o24Var.setTranslationY((on0Var.e * bm.M(15.0f)) + i);
            o24Var.e(false, !z);
            i(Math.round(this.J.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.S0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        eh9 M = this.Q.M(0);
        int M2 = bm.M(38.0f) + i;
        if (M2 > 0 && (M == null || M.a.getBottom() < M2)) {
            z = true;
        }
        N(z, !this.L1);
    }

    public final void j(int i, View view) {
        b44 b44Var;
        eh9 M;
        int i2;
        t34 t34Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            t34Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.g0) {
            p44 p44Var = this.u1;
            if (p44Var == null || !p44Var.z()) {
                if (i > 0 && (b44Var = this.Q) != null && b44Var.getVisibility() == 0 && (M = b44Var.M(0)) != null) {
                    int top = M.a.getTop();
                    if (this.e0) {
                        i2 = this.c1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= b44Var.getPaddingTop()) {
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
                t34Var.setTranslationY(Math.max(-bm.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        u44 u44Var;
        int M0;
        r24 r24Var = this.i0;
        if (r24Var != null && (r24Var.getAdapter() instanceof t44)) {
            t44 t44Var = (t44) r24Var.getAdapter();
            if (!t44Var.s && t44Var.h == 0 && !t44Var.y.isEmpty() && (M0 = (u44Var = this.j0).M0()) != -1 && M0 > u44Var.A() - 5) {
                String str = t44Var.x;
                String str2 = t44Var.r;
                boolean z2 = t44Var.w;
                t44Var.F(str, str2, true, z2, z2);
            }
        }
        p44 p44Var = this.u1;
        t24 t24Var = this.p0;
        if (p44Var != null && p44Var.z()) {
            boolean z3 = false;
            eh9 M = r24Var.M(0);
            if (M == null) {
                t24Var.e(true, !z);
                return;
            }
            if (M.a.getTop() < r24Var.getPaddingTop()) {
                z3 = true;
            }
            t24Var.e(z3, !z);
        } else if (t24Var != null && r24Var != null) {
            t24Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        b34 b34Var = this.C0;
        if (b34Var != null && (K0 = this.F0.K0()) != -1) {
            int i = this.H1;
            if (i <= 0 && (i = this.G1) <= 0) {
                i = this.F1;
            }
            b34Var.k(this.z0.F(K0), i);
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
            ig9 adapter = this.i0.getAdapter();
            t44 t44Var = this.o0;
            if (adapter == t44Var && t44Var.J >= 0 && this.t0 >= 0 && this.s0 >= 0 && (K0 = this.j0.K0()) != -1) {
                if (K0 >= t44Var.J) {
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
        p44 p44Var = this.u1;
        on0 on0Var = this.a;
        w24 w24Var = this.E0;
        boolean z2 = false;
        a34 a34Var = this.H0;
        if (p44Var != null && p44Var.z()) {
            eh9 M = w24Var.M(0);
            if (M == null) {
                a34Var.e(true, !z);
            } else {
                if (M.a.getTop() < w24Var.getPaddingTop()) {
                    z2 = true;
                }
                a34Var.e(z2, !z);
            }
            a34Var.setTranslationY(on0Var.e * bm.M(15.0f));
        } else if (a34Var != null && w24Var != null) {
            eh9 M2 = w24Var.M(0);
            if (M2 != null) {
                i = M2.a.getTop();
            } else {
                i = -this.c1;
            }
            a34Var.setTranslationY((on0Var.e * bm.M(15.0f)) + i);
            a34Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        eh9 M;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        p44 p44Var = this.u1;
        if ((p44Var == null || !p44Var.z()) && !this.K0) {
            dg9 w = w(i);
            if (i2 > 0 && w != null && w.getVisibility() == 0 && (M = w.M(0)) != null && M.a.getTop() + this.c1 >= w.getPaddingTop()) {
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
        o9d o9dVar = this.M2;
        if (o9dVar != null) {
            o9dVar.a();
            this.M2 = null;
        }
        o9d o9dVar2 = (o9d) new xv0(rv7.f(this.d1), this).b;
        o9dVar2.c(rv7.n4);
        o9dVar2.b(rv7.M2);
        o9dVar2.b(rv7.t3);
        this.M2 = o9dVar2;
        if (this.z0 != null) {
            o9dVar2.b(rv7.z0);
            o9dVar2.b(rv7.Z0);
            o9dVar2.b(rv7.B0);
            o9dVar2.b(rv7.D0);
            o9dVar2.b(rv7.k5);
            bm.f3(new g24(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c04 c04Var = this.C1;
        if (c04Var != null && c04Var.isShowing()) {
            c04Var.dismiss();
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
                    int i3 = cyb.tf;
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
            int i4 = cyb.tf;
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
        HashMap hashMap = qy3.a;
        lj7.d1().edit().putBoolean("filled_default", true).commit();
        qy3.h.clear();
        qy3.i.clear();
        qy3.s();
        this.S.F(false);
    }

    public final void q(long j, boolean z) {
        c54 c54Var;
        nb6 nb6Var;
        View view;
        dg9 dg9Var;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        g54 g54Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = py6.d0(this.d1).p0(j)) != null && (E = (g54Var = this.z0).E(p0)) >= 0 && E < g54Var.b()) {
            G(E, bm.M(48.0f));
        }
        int i4 = 0;
        t44 t44Var = this.k0;
        if (t44Var != null) {
            t44Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            dg9 dg9Var2 = this.E0;
            dg9 dg9Var3 = this.i0;
            t24 t24Var = this.p0;
            dg9 dg9Var4 = this.Q;
            if (i5 == 0) {
                c54Var = this.W;
                nb6Var = this.R;
                view = this.J;
                dg9Var = dg9Var4;
            } else if (i5 == 1) {
                nb6Var = this.j0;
                view = this.q0;
                dg9Var = dg9Var3;
                c54Var = t24Var;
            } else {
                c54Var = this.H0;
                nb6Var = this.F0;
                view = this.C0;
                dg9Var = dg9Var2;
            }
            if (c54Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                b54 b54Var = c54Var.r;
                int i7 = i3;
                c54Var.d.setText("");
                if (b54Var != null) {
                    b54Var.P1(null);
                    b54Var.N1();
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
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(dg9Var, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = bm.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(c54Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = bm.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(dg9Var, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.N0.setDuration(200L);
                    this.N0.setInterpolator(f73.h);
                    this.N0.addListener(new k8(this, nb6Var, dg9Var, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (c54Var != t24Var) {
                        c54Var.setTranslationY(bm.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (dg9Var == dg9Var2) {
                        i2 = i6;
                        dg9Var.setPadding(i2, bm.M(36.0f), i2, bm.M(44.0f) + this.q2);
                    } else {
                        i2 = i6;
                        if (dg9Var == dg9Var3) {
                            dg9Var.setPadding(i2, bm.M(40.0f), i2, bm.M(44.0f) + this.q2);
                        } else {
                            if (dg9Var == dg9Var4) {
                                dg9Var.setPadding(bm.M(5.0f), bm.M(36.0f), bm.M(5.0f), bm.M(44.0f) + this.q2);
                            }
                            i2 = 0;
                        }
                    }
                    nb6Var.g1(i2, i2);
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
        g54 g54Var;
        boolean z2 = this.T2;
        this.T2 = z;
        if (z2 && !z) {
            int i = this.B1;
            if (i == 0) {
                y34 y34Var = this.S;
                if (y34Var != null) {
                    y34Var.F(false);
                }
            } else if (i == 1) {
                t44 t44Var = this.o0;
                if (t44Var != null) {
                    t44Var.f();
                }
            } else if (i == 2 && (g54Var = this.z0) != null) {
                g54Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(tm0 tm0Var) {
        yxb yxbVar = this.a2;
        View view = this.y;
        if (view != null) {
            rm0 c = tm0Var.c(view, null, false);
            c.q(q4e.e(yxbVar));
            c.s(bm.M(18.0f));
            c.r(bm.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.F;
        if (view2 != null) {
            rm0 c2 = tm0Var.c(view2, null, false);
            c2.q(q4e.e(yxbVar));
            c2.s(bm.M(18.0f));
            c2.r(bm.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            rm0 c3 = tm0Var.c(view3, null, false);
            c3.q(q4e.e(yxbVar));
            c3.s(bm.M(18.0f));
            c3.r(bm.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.E;
        if (view4 != null) {
            rm0 c4 = tm0Var.c(view4, null, false);
            c4.q(q4e.e(yxbVar));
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

    public void setDelegate(p44 p44Var) {
        this.u1 = p44Var;
    }

    public void setDragListener(v34 v34Var) {
        this.P0 = v34Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        a34 a34Var = this.H0;
        if (a34Var != null) {
            a34Var.d.setEnabled(z);
        }
        t24 t24Var = this.p0;
        if (t24Var != null) {
            t24Var.d.setEnabled(z);
        }
        o24 o24Var = this.W;
        if (o24Var != null) {
            o24Var.d.setEnabled(z);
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
                qy3.t();
                this.S.F(false);
                o9d o9dVar = this.N2;
                int i2 = this.d1;
                if (o9dVar == null) {
                    o9dVar = (o9d) new xv0(rv7.f(i2), this).b;
                    o9dVar.b(rv7.z0);
                    this.N2 = o9dVar;
                }
                if (this.z0 != null) {
                    if (!this.O2) {
                        this.O2 = true;
                        o9dVar.b(rv7.Z0);
                    }
                    Y(false);
                    C();
                }
                g(true);
                g(false);
                py6.d0(i2).Y0(true, true, false, 0);
                py6.d0(i2).Y0(false, true, false, 0);
                py6.d0(i2).Y0(false, true, false, 2);
            }
            h34 h34Var = this.U0;
            if (h34Var != null) {
                h34Var.a();
            }
        }
    }

    public final int t(float f) {
        return hp2.o(cyb.u0(cyb.Fl, this.a2), (int) (f * 255.0f));
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            a34 a34Var = this.H0;
            a34Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            a34Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            ys4 ys4Var = this.I0;
            ys4Var.setAlpha(f4);
            ys4Var.setTranslationY((-bm.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            ys4Var.setVisibility(i5);
            m7a m7aVar = this.N;
            m7aVar.setAlpha(f4);
            m7aVar.setTranslationY(bm.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            m7aVar.setVisibility(i6);
            S();
            this.y0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            o24 o24Var = this.W;
            o24Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            o24Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            ys4 ys4Var2 = this.V;
            ys4Var2.setAlpha(f6);
            ys4Var2.setTranslationY((-bm.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            ys4Var2.setVisibility(i3);
            m7a m7aVar2 = this.L;
            m7aVar2.setAlpha(f6);
            m7aVar2.setTranslationY(bm.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            m7aVar2.setVisibility(i6);
            S();
            this.K.invalidate();
        }
    }

    @Override
    public final void updateColors() {
        try {
            T();
            i55 i55Var = this.m2;
            if (i55Var != null) {
                i55Var.a(y(cyb.X5));
            }
            k38 k38Var = this.x;
            if (k38Var != null) {
                k38Var.setIndicatorColor(hp2.o(y(cyb.Af), 20));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final ac5 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.j0;
                }
                gi6.j(ps9.j(i, "Unexpected argument: "));
                return null;
            }
            return this.R;
        }
        return this.F0;
    }

    public final dg9 w(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.i0;
                }
                gi6.j(ps9.j(i, "Unexpected argument: "));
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
                gi6.j(ps9.j(i, "Unexpected argument: "));
                return null;
            }
            return this.J;
        }
        return this.C0;
    }

    public final int y(int i) {
        yxb yxbVar = this.a2;
        if (yxbVar != null) {
            return yxbVar.i(i);
        }
        return cyb.v0(null, i, false);
    }

    public final void z() {
        a34 a34Var = this.H0;
        if (a34Var != null) {
            a34Var.a();
        }
        t24 t24Var = this.p0;
        if (t24Var != null) {
            t24Var.a();
        }
        o24 o24Var = this.W;
        if (o24Var != null) {
            o24Var.a();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void E(float f, int i) {
    }
}
