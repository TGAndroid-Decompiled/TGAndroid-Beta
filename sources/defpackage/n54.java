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
public class n54 extends FrameLayout implements h0c, nb4, tw7, bw5 {
    public static final int T2 = 0;
    public final i54 A0;
    public final LongSparseArray A1;
    public ArrayList A2;
    public final k24 B0;
    public int B1;
    public int B2;
    public final b34 C0;
    public final d04 C1;
    public long C2;
    public final c34 D0;
    public final int D1;
    public final mn0 D2;
    public final ImageView E;
    public final w24 E0;
    public final int[] E1;
    public ArrayList E2;
    public final ImageView F;
    public final x24 F0;
    public int F1;
    public Drawable F2;
    public AnimatorSet G;
    public l54 G0;
    public int G1;
    public int G2;
    public AnimatorSet H;
    public final a34 H0;
    public int H1;
    public int H2;
    public float I;
    public final zs4 I0;
    public int I1;
    public int I2;
    public final t34 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final o34 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public boolean K2;
    public final k9a L;
    public boolean L0;
    public boolean L1;
    public xcd L2;
    public final xs4 M;
    public final h44 M0;
    public int M1;
    public xcd M2;
    public final k9a N;
    public AnimatorSet N0;
    public final xx9 N1;
    public boolean N2;
    public final xs4 O;
    public final ac O0;
    public boolean O1;
    public AnimatorSet O2;
    public final View P;
    public v34 P0;
    public int P1;
    public m24 P2;
    public final a44 Q;
    public boolean Q0;
    public boolean Q1;
    public final g24 Q2;
    public final p34 R;
    public final int[] R0;
    public boolean R1;
    public boolean R2;
    public final y34 S;
    public final ObjectAnimator[] S0;
    public w44 S1;
    public boolean S2;
    public final n44 T;
    public boolean T0;
    public float T1;
    public l54 U;
    public h34 U0;
    public float U1;
    public final zs4 V;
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
    public final mn0 a;
    public AnimatorSet a0;
    public final Drawable[] a1;
    public final k0c a2;
    public final mn0 b;
    public final q37 b0;
    public final String[] b1;
    public final d0c b2;
    public int c;
    public final q37 c0;
    public final int c1;
    public final d0c c2;
    public final ArrayList d;
    public boolean d0;
    public final int d1;
    public final boolean d2;
    public final ArrayList e;
    public final boolean e0;
    public final ArrayList e1;
    public PorterDuffColorFilter e2;
    public boolean f;
    public boolean f0;
    public int f1;
    public final gx3 f2;
    public boolean g0;
    public int g1;
    public final k34 g2;
    public final d34 h;
    public final q24 h0;
    public boolean h1;
    public boolean h2;
    public final r24 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public final boolean i2;
    public final t44 j0;
    public ArrayList j1;
    public final wt3 j2;
    public final s44 k0;
    public ArrayList k1;
    public final jc0 k2;
    public final v44 l0;
    public ArrayList l1;
    public final u55 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final x45 m2;
    public final FrameLayout n;
    public final k24 n0;
    public final ArrayList n1;
    public boolean n2;
    public final s44 o0;
    public final ArrayList o1;
    public boolean o2;
    public final t24 p0;
    public final ArrayList p1;
    public int p2;
    public final w34 q0;
    public final ArrayList q1;
    public float q2;
    public final FrameLayout r;
    public boolean r0;
    public final ArrayList r1;
    public View r2;
    public final FrameLayout s;
    public int s0;
    public final HashMap s1;
    public int s2;
    public int t0;
    public final Paint t1;
    public int t2;
    public int u0;
    public o44 u1;
    public long u2;
    public boolean v0;
    public long v1;
    public boolean v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final c58 x;
    public boolean x0;
    public boolean x1;
    public final Rect x2;
    public final e34 y;
    public final u24 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final GradientDrawable y2;
    public final f54 z0;
    public final LongSparseArray z1;
    public int z2;

    public n54(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final k0c k0cVar, boolean z6, boolean z7) {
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
        g24 g24Var;
        boolean z8;
        int i;
        o34 o34Var;
        boolean z9;
        Context context2;
        final k0c k0cVar2;
        u55 u55Var;
        ArrayList arrayList;
        x45 x45Var;
        y34 y34Var;
        int i2;
        boolean z10;
        y34 y34Var2;
        boolean z11;
        sm0 sm0Var;
        a73 a73Var = a73.h;
        this.a = new mn0(0, this, a73Var, 320L, false);
        this.b = new mn0(1, this, a73Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.d0 = true;
        this.l0 = new v44(this);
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
        int i3 = znc.t0;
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
        this.f2 = new gx3(this, (byte) 2);
        this.g2 = new k34(this);
        this.h2 = true;
        x45 x45Var2 = new x45();
        this.m2 = x45Var2;
        this.q2 = -1.0f;
        this.s2 = -1;
        this.t2 = -1;
        this.u2 = -1L;
        this.v2 = false;
        this.w2 = true;
        this.x2 = new Rect();
        this.y2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.D2 = new mn0(0, new h24(this, (byte) 3), a73Var, 380L, true);
        this.Q2 = new g24(this, (byte) 1);
        this.R2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = k0cVar;
        this.i2 = z7;
        u55 u55Var2 = new u55();
        this.l2 = u55Var2;
        u55Var2.a(x(p0c.X5));
        if (z6) {
            s(true);
        }
        fp2.p(x(p0c.Fl), 30);
        int M = bm.M(50.0f);
        this.c1 = M;
        this.e0 = z4;
        if (z7) {
            x = t(0.4f);
            x2 = t(0.8f);
        } else {
            x = x(p0c.Df);
            x2 = x(p0c.Af);
        }
        d0c T = p0c.T(context, 2131232774, x, x2);
        if (z7) {
            x3 = t(0.4f);
            x4 = t(0.8f);
        } else {
            x3 = x(p0c.Df);
            x4 = x(p0c.Af);
        }
        d0c T3 = p0c.T(context, 2131232771, x3, x4);
        if (z7) {
            x5 = t(0.4f);
            x6 = t(0.8f);
        } else {
            x5 = x(p0c.Df);
            x6 = x(p0c.Af);
        }
        this.Y0 = new Drawable[]{T, T3, p0c.T(context, 2131232775, x5, x6)};
        if (z7) {
            x7 = t(0.4f);
            x8 = t(0.8f);
        } else {
            x7 = x(p0c.yf);
            x8 = x(p0c.Af);
        }
        d0c T4 = p0c.T(context, 2131232139, x7, x8);
        if (z7) {
            x9 = t(0.4f);
            x10 = t(0.8f);
        } else {
            x9 = x(p0c.yf);
            x10 = x(p0c.Af);
        }
        d0c T5 = p0c.T(context, 2131231069, x9, x10);
        if (z7) {
            x11 = t(0.4f);
            x12 = t(0.8f);
        } else {
            x11 = x(p0c.yf);
            x12 = x(p0c.Af);
        }
        d0c T6 = p0c.T(context, 2131231072, x11, x12);
        if (z7) {
            x13 = t(0.4f);
            x14 = t(0.8f);
        } else {
            x13 = x(p0c.yf);
            x14 = x(p0c.Af);
        }
        d0c T7 = p0c.T(context, 2131231070, x13, x14);
        this.b2 = T7;
        int i4 = p0c.Cf;
        d0c T8 = p0c.T(context, 2131231071, x(i4), x(i4));
        this.c2 = T8;
        this.Z0 = new Drawable[]{T4, T5, T6, new LayerDrawable(new Drawable[]{T7, T8})};
        if (z7) {
            x15 = t(0.4f);
            x16 = t(0.8f);
        } else {
            x15 = x(p0c.yf);
            x16 = x(p0c.Af);
        }
        d0c T9 = p0c.T(context, 2131232139, x15, x16);
        if (z7) {
            x17 = t(0.4f);
            x18 = t(0.8f);
        } else {
            x17 = x(p0c.yf);
            x18 = x(p0c.Af);
        }
        this.a1 = new Drawable[]{T9, p0c.T(context, 2131232801, x17, x18)};
        this.b1 = new String[]{wi6.M0(2131751151, null), wi6.M0(2131751150, null), wi6.M0(2131751149, null), wi6.M0(2131751148, null), wi6.M0(2131751147, null), wi6.M0(2131751146, null), wi6.M0(2131751145, null), wi6.M0(2131751144, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(x(p0c.Mf));
        sj sjVar = svc.a;
        this.N1 = new xx9(bm.M(6.0f));
        o34 o34Var2 = new o34(this, context);
        this.K = o34Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = o34Var2;
        arrayList2.add(obj);
        if (z) {
            uz6.e0(i3).E(5);
            uz6.e0(i3).z();
            this.e2 = new PorterDuffColorFilter(x(p0c.xi), PorterDuff.Mode.SRC_IN);
        }
        a44 a44Var = new a44(this, context);
        this.Q = a44Var;
        x45Var2.b(a44Var);
        qe3 qe3Var = new qe3();
        qe3Var.c = (short) 220;
        qe3Var.e = (short) 220;
        qe3Var.f = (short) 160;
        qe3Var.g = (short) 160;
        qe3Var.i = a73.g;
        a44Var.setItemAnimator(qe3Var);
        a44Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final n54 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                n54 n54Var = this.b;
                switch (b) {
                    case 0:
                        fz2 e = fz2.e();
                        a44 a44Var2 = n54Var.Q;
                        n54Var.getMeasuredHeight();
                        return e.i(motionEvent, a44Var2, null, n54Var.g2, k0cVar);
                    case 1:
                        return fz2.e().i(motionEvent, n54Var.i0, n54Var.n0, n54Var.g2, k0cVar);
                    default:
                        fz2 e2 = fz2.e();
                        w24 w24Var = n54Var.E0;
                        n54Var.getMeasuredHeight();
                        return e2.i(motionEvent, w24Var, n54Var.B0, n54Var.g2, k0cVar);
                }
            }
        });
        a44Var.setOnItemLongClickListener(new h24(this, (byte) 1));
        a44Var.setInstantClick(true);
        p34 p34Var = new p34(this);
        this.R = p34Var;
        a44Var.setLayoutManager(p34Var);
        a44Var.setTopGlowOffset(bm.M(38.0f));
        a44Var.setBottomGlowOffset(bm.M(36.0f));
        a44Var.setPadding(bm.M(5.0f), bm.M(36.0f), bm.M(5.0f), bm.M(44.0f));
        int i5 = p0c.tf;
        r1c.l(a44Var, 21, i5, k0cVar);
        a44Var.setItemSelectorColorProvider(new xu3((byte) 7));
        a44Var.setClipToPadding(false);
        p34Var.O = new q34(this);
        y34 y34Var3 = new y34(this);
        this.S = y34Var3;
        a44Var.setAdapter(y34Var3);
        a44Var.i(new ks(this, (byte) 6));
        this.T = new n44(this, context);
        o34Var2.addView(a44Var, n6f.c(-1.0f, -1));
        q37 q37Var = new q37(a44Var, p34Var);
        this.c0 = q37Var;
        q37Var.i = new r34(this);
        a44Var.setOnScrollListener(new s34(this));
        if (eVar != null) {
            g24Var = new g24(this, (byte) 2);
            i = -1;
            o34Var = o34Var2;
            z9 = z7;
            context2 = context;
            k0cVar2 = k0cVar;
            u55Var = u55Var2;
            arrayList = arrayList2;
            x45Var = x45Var2;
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
            k0cVar2 = k0cVar;
            u55Var = u55Var2;
            arrayList = arrayList2;
            x45Var = x45Var2;
            y34Var = y34Var3;
            i2 = i4;
        }
        t34 t34Var = new t34(this, context2, k0cVar2, z8, g24Var, z9);
        this.J = t34Var;
        if (z4) {
            o24 o24Var = new o24(this, context2);
            this.W = o24Var;
            o34Var.addView(o24Var, new FrameLayout.LayoutParams(i, bm.i1() + M));
            o24Var.d.setOnFocusChangeListener(new p24(this));
            zs4 zs4Var = new zs4(context2, k0cVar2);
            this.V = zs4Var;
            zs4Var.setVisibility(8);
            zs4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final n54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    b54 b54Var;
                    byte b = r2;
                    n54 n54Var = this.b;
                    switch (b) {
                        case 0:
                            n44 n44Var = n54Var.T;
                            i44 i44Var = n44Var.c;
                            int childCount = i44Var.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                ((ys4) i44Var.getChildAt(i6)).a(false, true);
                            }
                            n44Var.d = 0L;
                            n44Var.G.b.a(false, true);
                            n44Var.f();
                            return;
                        case 1:
                            i54 i54Var = n54Var.A0;
                            i44 i44Var2 = i54Var.c;
                            int childCount2 = i44Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((ys4) i44Var2.getChildAt(i7)).a(false, true);
                            }
                            i54Var.d = 0L;
                            i54Var.R.a.a(false, true);
                            i54Var.f();
                            return;
                        case 2:
                            o44 o44Var = n54Var.u1;
                            if (o44Var != null) {
                                o44Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = n54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                b54Var = n54Var.W;
                            } else if (currentItem == 1) {
                                b54Var = n54Var.p0;
                            } else {
                                b54Var = n54Var.H0;
                            }
                            if (b54Var != null) {
                                z44 z44Var = b54Var.d;
                                z44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                z44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                z44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            o34Var.addView(zs4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(x(i5)) >= 255) {
            r1c.h(i5, k0cVar2, t34Var);
        }
        y34Var.G(true);
        t34Var.p(getEmojipacks());
        o34Var.addView(t34Var, n6f.c(36.0f, i));
        View view = new View(context2);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i6 = p0c.wf;
        r1c.h(i6, k0cVar2, view);
        y34 y34Var4 = y34Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, bm.i1(), 51);
        layoutParams.topMargin = bm.M(36.0f);
        o34Var.addView(view, layoutParams);
        xs4 xs4Var = new xs4(context2, k0cVar2);
        this.M = xs4Var;
        k9a k9aVar = new k9a(context2, k0cVar2, (byte) 16);
        this.L = k9aVar;
        k9aVar.setVisibility(8);
        k9aVar.addView(xs4Var, n6f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        o34Var.addView(k9aVar, n6f.e(i, -2, 80));
        if (z2) {
            q5a q5aVar = q5a.b;
            if (z3) {
                q24 q24Var = new q24(this, context2);
                this.h0 = q24Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = q24Var;
                arrayList.add(obj2);
                r24 r24Var = new r24(this, context2);
                this.i0 = r24Var;
                x45Var.b(r24Var);
                r24Var.setClipToPadding(false);
                t44 t44Var = new t44(this);
                this.j0 = t44Var;
                r24Var.setLayoutManager(t44Var);
                r24Var.i(new s24(this));
                r24Var.setPadding(0, M, 0, bm.M(44.0f) + this.p2);
                ((vxa) r24Var.getItemAnimator()).m = false;
                s44 s44Var = new s44(this, context2, true, Integer.MAX_VALUE);
                this.o0 = s44Var;
                r24Var.setAdapter(s44Var);
                this.k0 = new s44(this, context2, false, 0);
                r24Var.setOnScrollListener(new m54(this, 2));
                r24Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final n54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        n54 n54Var = this.b;
                        switch (b) {
                            case 0:
                                fz2 e = fz2.e();
                                a44 a44Var2 = n54Var.Q;
                                n54Var.getMeasuredHeight();
                                return e.i(motionEvent, a44Var2, null, n54Var.g2, k0cVar2);
                            case 1:
                                return fz2.e().i(motionEvent, n54Var.i0, n54Var.n0, n54Var.g2, k0cVar2);
                            default:
                                fz2 e2 = fz2.e();
                                w24 w24Var = n54Var.E0;
                                n54Var.getMeasuredHeight();
                                return e2.i(motionEvent, w24Var, n54Var.B0, n54Var.g2, k0cVar2);
                        }
                    }
                });
                ?? r12 = new ph9(this) {
                    public final n54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void e(int i7, View view2) {
                        int i8;
                        String str;
                        byte b = r2;
                        n54 n54Var = this.b;
                        switch (b) {
                            case 0:
                                r24 r24Var2 = n54Var.i0;
                                s44 s44Var2 = n54Var.k0;
                                s44 s44Var3 = n54Var.o0;
                                if (n54Var.u1 != null) {
                                    s44Var3.getClass();
                                    ArrayList arrayList3 = s44Var3.y;
                                    if (r24Var2.getAdapter() == s44Var3) {
                                        if (i7 >= 0) {
                                            int i9 = s44Var3.I;
                                            if (i7 < i9) {
                                                n54Var.u1.u(view2, n54Var.j1.get(i7), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i9 > 0) {
                                                i8 = (i7 - i9) - 1;
                                            } else {
                                                i8 = i7;
                                            }
                                            if (i8 >= 0 && i8 < arrayList3.size()) {
                                                n54Var.u1.u(view2, arrayList3.get(i8), null, s44Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (r24Var2.getAdapter() == s44Var2 && i7 >= 0 && i7 < s44Var2.y.size()) {
                                        n54Var.u1.u(view2, s44Var2.y.get(i7), s44Var2.x, s44Var2.n, true, 0, 0);
                                        n54Var.W();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                gi9 adapter = n54Var.E0.getAdapter();
                                i54 i54Var = n54Var.A0;
                                if (adapter == i54Var) {
                                    str = i54Var.O;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof reb) {
                                    reb rebVar = (reb) view2;
                                    if (rebVar.getSticker() != null && fc7.g4(rebVar.getSticker()) && !znc.h(k5.a(n54Var.d1).a).p()) {
                                        fz2.e().n(rebVar);
                                        return;
                                    }
                                    fz2.e().k();
                                    if (!rebVar.r) {
                                        rebVar.r = true;
                                        rebVar.n = 0.5f;
                                        rebVar.y = 0L;
                                        qeb qebVar = rebVar.a;
                                        qebVar.setAlpha(0.5f * rebVar.I);
                                        qebVar.invalidate();
                                        rebVar.s = System.currentTimeMillis();
                                        rebVar.invalidate();
                                        n54Var.u1.x(rebVar, rebVar.getSticker(), str2, rebVar.getParentObject(), rebVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.n0 = r12;
                r24Var.setOnItemClickListener((ph9) r12);
                q24Var.addView(r24Var, n6f.c(-1.0f, -1));
                t24 t24Var = new t24(this, context2);
                this.p0 = t24Var;
                q24Var.addView(t24Var, new FrameLayout.LayoutParams(-1, bm.i1() + M));
                w34 w34Var = new w34(this, context2, k0cVar2);
                this.q0 = w34Var;
                w34Var.setType(q5aVar);
                w34Var.setUnderlineHeight(bm.i1());
                w34Var.setIndicatorColor(x(i2));
                w34Var.setUnderlineColor(x(i6));
                r1c.h(i5, k0cVar2, w34Var);
                V();
                w34Var.setDelegate(new h24(this, (byte) 2));
                s44Var.F("", "", true, true, true);
            }
            u24 u24Var = new u24(this, context2, z5);
            this.y0 = u24Var;
            uz6.e0(i3).E(0);
            uz6.e0(i3).A();
            w24 w24Var = new w24(this, context2);
            this.E0 = w24Var;
            x45Var.b(w24Var);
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
            this.A0 = new i54(this, context2);
            f54 f54Var = new f54(this, context2);
            this.z0 = f54Var;
            w24Var.setAdapter(f54Var);
            w24Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final n54 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    n54 n54Var = this.b;
                    switch (b) {
                        case 0:
                            fz2 e = fz2.e();
                            a44 a44Var2 = n54Var.Q;
                            n54Var.getMeasuredHeight();
                            return e.i(motionEvent, a44Var2, null, n54Var.g2, k0cVar2);
                        case 1:
                            return fz2.e().i(motionEvent, n54Var.i0, n54Var.n0, n54Var.g2, k0cVar2);
                        default:
                            fz2 e2 = fz2.e();
                            w24 w24Var2 = n54Var.E0;
                            n54Var.getMeasuredHeight();
                            return e2.i(motionEvent, w24Var2, n54Var.B0, n54Var.g2, k0cVar2);
                    }
                }
            });
            ?? r4 = new ph9(this) {
                public final n54 b;

                {
                    this.b = this;
                }

                @Override
                public final void e(int i7, View view2) {
                    int i8;
                    String str;
                    byte b = r2;
                    n54 n54Var = this.b;
                    switch (b) {
                        case 0:
                            r24 r24Var2 = n54Var.i0;
                            s44 s44Var2 = n54Var.k0;
                            s44 s44Var3 = n54Var.o0;
                            if (n54Var.u1 != null) {
                                s44Var3.getClass();
                                ArrayList arrayList3 = s44Var3.y;
                                if (r24Var2.getAdapter() == s44Var3) {
                                    if (i7 >= 0) {
                                        int i9 = s44Var3.I;
                                        if (i7 < i9) {
                                            n54Var.u1.u(view2, n54Var.j1.get(i7), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i9 > 0) {
                                            i8 = (i7 - i9) - 1;
                                        } else {
                                            i8 = i7;
                                        }
                                        if (i8 >= 0 && i8 < arrayList3.size()) {
                                            n54Var.u1.u(view2, arrayList3.get(i8), null, s44Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (r24Var2.getAdapter() == s44Var2 && i7 >= 0 && i7 < s44Var2.y.size()) {
                                    n54Var.u1.u(view2, s44Var2.y.get(i7), s44Var2.x, s44Var2.n, true, 0, 0);
                                    n54Var.W();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            gi9 adapter = n54Var.E0.getAdapter();
                            i54 i54Var = n54Var.A0;
                            if (adapter == i54Var) {
                                str = i54Var.O;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof reb) {
                                reb rebVar = (reb) view2;
                                if (rebVar.getSticker() != null && fc7.g4(rebVar.getSticker()) && !znc.h(k5.a(n54Var.d1).a).p()) {
                                    fz2.e().n(rebVar);
                                    return;
                                }
                                fz2.e().k();
                                if (!rebVar.r) {
                                    rebVar.r = true;
                                    rebVar.n = 0.5f;
                                    rebVar.y = 0L;
                                    qeb qebVar = rebVar.a;
                                    qebVar.setAlpha(0.5f * rebVar.I);
                                    qebVar.invalidate();
                                    rebVar.s = System.currentTimeMillis();
                                    rebVar.invalidate();
                                    n54Var.u1.x(rebVar, rebVar.getSticker(), str2, rebVar.getParentObject(), rebVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.B0 = r4;
            w24Var.setOnItemClickListener((ph9) r4);
            r1c.l(w24Var, 21, i5, k0cVar2);
            u24Var.addView(w24Var);
            this.b0 = new q37(w24Var, x24Var);
            a34 a34Var = new a34(this, context2);
            this.H0 = a34Var;
            u24Var.addView(a34Var, new FrameLayout.LayoutParams(-1, bm.i1() + M));
            zs4 zs4Var2 = new zs4(context2, k0cVar2);
            this.I0 = zs4Var2;
            zs4Var2.setVisibility(8);
            zs4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final n54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    b54 b54Var;
                    byte b = r2;
                    n54 n54Var = this.b;
                    switch (b) {
                        case 0:
                            n44 n44Var = n54Var.T;
                            i44 i44Var = n44Var.c;
                            int childCount = i44Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((ys4) i44Var.getChildAt(i62)).a(false, true);
                            }
                            n44Var.d = 0L;
                            n44Var.G.b.a(false, true);
                            n44Var.f();
                            return;
                        case 1:
                            i54 i54Var = n54Var.A0;
                            i44 i44Var2 = i54Var.c;
                            int childCount2 = i44Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((ys4) i44Var2.getChildAt(i7)).a(false, true);
                            }
                            i54Var.d = 0L;
                            i54Var.R.a.a(false, true);
                            i54Var.f();
                            return;
                        case 2:
                            o44 o44Var = n54Var.u1;
                            if (o44Var != null) {
                                o44Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = n54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                b54Var = n54Var.W;
                            } else if (currentItem == 1) {
                                b54Var = n54Var.p0;
                            } else {
                                b54Var = n54Var.H0;
                            }
                            if (b54Var != null) {
                                z44 z44Var = b54Var.d;
                                z44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                z44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                z44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            u24Var.addView(zs4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            b34 b34Var = new b34(this, context2, k0cVar2, eVar, z10);
            this.C0 = b34Var;
            b34Var.setDragEnabled(true);
            b34Var.setWillNotDraw(false);
            b34Var.setType(q5aVar);
            b34Var.setUnderlineHeight(w24Var.canScrollVertically(-1) ? bm.i1() : 0);
            b34Var.setIndicatorColor(x(i2));
            b34Var.setUnderlineColor(x(i6));
            if (viewGroup != null && z10) {
                c34 c34Var = new c34(this, context2);
                this.D0 = c34Var;
                c34Var.addView(b34Var, n6f.e(-1, 36, 51));
                viewGroup.addView(c34Var, n6f.c(-2.0f, -1));
            } else {
                u24Var.addView(b34Var, n6f.e(-1, 36, 51));
            }
            X(true);
            b34Var.setDelegate(new h24(this, (byte) 4));
            w24Var.setOnScrollListener(new m54(this, 0));
            xs4 xs4Var2 = new xs4(context2, k0cVar2);
            this.O = xs4Var2;
            k9a k9aVar2 = new k9a(context2, k0cVar2, (byte) 16);
            this.N = k9aVar2;
            k9aVar2.setVisibility(8);
            k9aVar2.addView(xs4Var2, n6f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            u24Var.addView(k9aVar2, n6f.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        d34 d34Var = new d34(this, context2);
        this.h = d34Var;
        d34Var.b(new q45(x45Var, d34Var));
        d34Var.setOverScrollMode(2);
        h44 h44Var = new h44(this);
        this.M0 = h44Var;
        d34Var.setAdapter(h44Var);
        e34 e34Var = new e34(this, context2);
        this.y = e34Var;
        e34Var.setHapticFeedbackEnabled(true);
        e34Var.setImageResource(2131232770);
        int t = z7 ? t(0.6f) : x(p0c.Df);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e34Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        e34Var.setScaleType(scaleType);
        e34Var.setContentDescription(wi6.M0(2131754916, null));
        e34Var.setFocusable(true);
        e34Var.setOnClickListener(new Object());
        bdf.a(e34Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, n6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (bm.i1() / bm.p) + 40.0f));
        } else {
            addView(frameLayout, n6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, n6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, bm.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, n6f.e(-1, 48, 80));
            frameLayout3.addView(e34Var, n6f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.E = imageView;
                imageView.setImageResource(2131232773);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(p0c.Df), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(wi6.M0(2131745079, null));
                bdf.a(imageView);
                frameLayout3.addView(imageView, n6f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final n54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        b54 b54Var;
                        byte b = r2;
                        n54 n54Var = this.b;
                        switch (b) {
                            case 0:
                                n44 n44Var = n54Var.T;
                                i44 i44Var = n44Var.c;
                                int childCount = i44Var.getChildCount();
                                for (int i62 = 0; i62 < childCount; i62++) {
                                    ((ys4) i44Var.getChildAt(i62)).a(false, true);
                                }
                                n44Var.d = 0L;
                                n44Var.G.b.a(false, true);
                                n44Var.f();
                                return;
                            case 1:
                                i54 i54Var = n54Var.A0;
                                i44 i44Var2 = i54Var.c;
                                int childCount2 = i44Var2.getChildCount();
                                for (int i7 = 0; i7 < childCount2; i7++) {
                                    ((ys4) i44Var2.getChildAt(i7)).a(false, true);
                                }
                                i54Var.d = 0L;
                                i54Var.R.a.a(false, true);
                                i54Var.f();
                                return;
                            case 2:
                                o44 o44Var = n54Var.u1;
                                if (o44Var != null) {
                                    o44Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = n54Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    b54Var = n54Var.W;
                                } else if (currentItem == 1) {
                                    b54Var = n54Var.p0;
                                } else {
                                    b54Var = n54Var.H0;
                                }
                                if (b54Var != null) {
                                    z44 z44Var = b54Var.d;
                                    z44Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    z44Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    z44Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            c58 c58Var = new c58(context2, k0cVar2);
            this.x = c58Var;
            c58Var.setViewPager(d34Var);
            c58Var.setShouldExpand(false);
            c58Var.setIndicatorHeight(bm.M(3.0f));
            c58Var.setIndicatorColor(fp2.p(x(p0c.Af), 20));
            c58Var.setUnderlineHeight(0);
            c58Var.setTabPaddingLeftRight(bm.M(11.0f));
            c58Var.setPadding(bm.M(4.0f), bm.M(11.0f), bm.M(4.0f), bm.M(11.0f));
            frameLayout3.addView(c58Var, n6f.e(-2, 48, 81));
            c58Var.setOnPageChangeListener(new g34(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.F = imageView2;
            imageView2.setImageResource(2131232772);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(p0c.Df), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(wi6.M0(2131745426, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, n6f.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final n54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    b54 b54Var;
                    byte b = r2;
                    n54 n54Var = this.b;
                    switch (b) {
                        case 0:
                            n44 n44Var = n54Var.T;
                            i44 i44Var = n44Var.c;
                            int childCount = i44Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((ys4) i44Var.getChildAt(i62)).a(false, true);
                            }
                            n44Var.d = 0L;
                            n44Var.G.b.a(false, true);
                            n44Var.f();
                            return;
                        case 1:
                            i54 i54Var = n54Var.A0;
                            i44 i44Var2 = i54Var.c;
                            int childCount2 = i44Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((ys4) i44Var2.getChildAt(i7)).a(false, true);
                            }
                            i54Var.d = 0L;
                            i54Var.R.a.a(false, true);
                            i54Var.f();
                            return;
                        case 2:
                            o44 o44Var = n54Var.u1;
                            if (o44Var != null) {
                                o44Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = n54Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                b54Var = n54Var.W;
                            } else if (currentItem == 1) {
                                b54Var = n54Var.p0;
                            } else {
                                b54Var = n54Var.H0;
                            }
                            if (b54Var != null) {
                                z44 z44Var = b54Var.d;
                                z44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                z44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                z44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, n6f.d(56, 48.0f, (wi6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            tx9 g0 = p0c.g0(bm.M(56.0f), x(i5), x(i5));
            bdf.a(e34Var);
            e34Var.setPadding(0, 0, bm.M(2.0f), 0);
            e34Var.setBackground(g0);
            e34Var.setContentDescription(wi6.M0(2131754916, null));
            e34Var.setFocusable(true);
            frameLayout3.addView(e34Var, n6f.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(d34Var, 0, n6f.e(-1, -1, 51));
        ac acVar = new ac(context2, (byte) 18);
        this.O0 = acVar;
        int M2 = bm.M(6.0f);
        int i7 = p0c.bg;
        ShapeDrawable Z = p0c.Z(M2, x(i7));
        n1c M3 = r1c.M(i7);
        acVar.setBackground(Z);
        r1c.j(acVar, Z, M3, null, k0cVar2);
        r1c.X(acVar, p0c.ag, k0cVar2);
        acVar.setPadding(bm.M(12.0f), bm.M(7.0f), bm.M(12.0f), bm.M(7.0f));
        acVar.setGravity(16);
        acVar.setTextSize(1, 14.0f);
        acVar.setVisibility(4);
        addView(acVar, n6f.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = bm.M(bm.S1() ? 40.0f : 32.0f);
        Field field = d04.f;
        d04 d04Var = new d04(new c04(context2, k0cVar2));
        Field field2 = d04.f;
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
            d04.f = field2;
        }
        if (field2 != null) {
            try {
                d04Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(d04Var);
                d04.f.set(d04Var, d04.g);
            } catch (Exception unused3) {
                d04Var.a = null;
            }
        }
        this.C1 = d04Var;
        d04Var.c.setOnSelectionUpdateListener(new ka2(this, (byte) 24));
        this.B1 = pk7.d1().getInt("selected_page", 0);
        HashMap hashMap = sy3.h;
        if (!sy3.k) {
            sy3.k = true;
            SharedPreferences d1 = pk7.d1();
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
                    sy3.s();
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
                        String[] strArr2 = sy3.o;
                        if (i12 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i12], Integer.valueOf(strArr2.length - i12));
                        i12++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    sy3.s();
                }
                sy3.t();
            } catch (Exception e) {
                zf4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        sy3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z11 = true;
                zf4.g(e2, true);
                y34Var2 = y34Var4;
            }
        }
        y34Var2 = y34Var4;
        z11 = true;
        y34Var2.F(false);
        H(z11, z2, z3, false);
        if (Build.VERSION.SDK_INT >= 31) {
            wt3 wt3Var = new wt3(false);
            this.j2 = wt3Var;
            x45Var.a(wt3Var);
            y55 y55Var = new y55(null);
            y55Var.f = u55Var;
            y55Var.d = wt3Var;
            y55Var.e = -2;
            sm0Var = new sm0(y55Var, y55Var, y55Var);
            sm0Var.k = true;
            int M4 = bm.M(nf6.e(262144) ? 8.0f : 48.0f);
            sm0Var.d = M4;
            sm0Var.e = M4;
            sm0Var.j = x45Var;
        } else {
            u55 u55Var3 = u55Var;
            sm0Var = new sm0(u55Var3, u55Var3, u55Var3);
            sm0Var.j = x45Var;
            this.j2 = null;
        }
        this.k2 = new jc0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(sm0Var);
        x45Var.i(this);
        x45Var.a = new h24(this, (byte) 0);
    }

    public static String a(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (xt2.c(str) != null) {
            if (xt2.c(str) == null) {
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
        if (sy3.b(str)) {
            str = xu2.l(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = xu2.l(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = xu2.l(3, 0, str);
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
        xcd xcdVar = this.L2;
        if (xcdVar != null) {
            xcdVar.a();
            this.L2 = null;
        }
        xcd xcdVar2 = this.M2;
        if (xcdVar2 != null) {
            xcdVar2.a();
            this.M2 = null;
            this.N2 = false;
        }
    }

    public final void B(boolean z, boolean z2) {
        a54 a54Var;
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
                K(false, false);
                if (!this.v0 && !this.w0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                P(z3, false);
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
                K(false, false);
                P(false, false);
                if (d34Var.getCurrentItem() != 1) {
                    d34Var.x(1, false);
                }
                w34 w34Var = this.q0;
                if (w34Var != null) {
                    w34Var.m(0);
                }
                t24 t24Var = this.p0;
                if (t24Var != null && (a54Var = t24Var.r) != null) {
                    a54Var.Q1(null);
                }
            }
        } else {
            K(true, false);
            P(false, false);
            if (d34Var.getCurrentItem() != 0) {
                d34Var.x(0, !z);
            }
            if (z2) {
                bm.h3(new g24(this, (byte) 3), 350L);
            }
        }
        L(true);
    }

    public final void C() {
        f54 f54Var = this.z0;
        if (f54Var != null) {
            f54Var.f();
        }
        i54 i54Var = this.A0;
        if (i54Var != null) {
            i54Var.f();
        }
        if (fz2.e().E) {
            fz2.e().b();
        }
        fz2.e().k();
    }

    public final void D(int i) {
        o44 o44Var = this.u1;
        if ((o44Var != null && o44Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView w = w(i);
        this.R0[i] = 0;
        w.setTranslationY(0.0f);
    }

    public final void E(int i, int i2) {
        p34 p34Var = this.R;
        View m = p34Var.m(i);
        int K0 = p34Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > p34Var.J * 9.0f) || !hqa.c()) {
            if (p34Var.K0() < i) {
                i3 = 0;
            }
            q37 q37Var = this.c0;
            q37Var.b = i3;
            q37Var.d(i, i2, false, false);
            return;
        }
        this.K0 = true;
        dz3 dz3Var = new dz3((byte) 1, this.Q.getContext(), this);
        dz3Var.a = i;
        dz3Var.p = i2;
        p34Var.v0(dz3Var);
    }

    public final void F(int i, int i2) {
        x24 x24Var = this.F0;
        View m = x24Var.m(i);
        int K0 = x24Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (x24Var.K0() < i) {
                i3 = 0;
            }
            q37 q37Var = this.b0;
            q37Var.b = i3;
            q37Var.d(i, i2, false, false);
            return;
        }
        this.K0 = true;
        this.E0.E0(i);
    }

    public final void G(w44 w44Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        o44 o44Var;
        j41 j41Var;
        if (w44Var != null) {
            if (w44Var.getSpan() != null) {
                if (this.u1 != null) {
                    long j = w44Var.getSpan().documentId;
                    TLRPC.Document document = w44Var.getSpan().document;
                    b44 b44Var = w44Var.e;
                    if (b44Var != null && b44Var.i) {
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
                            b44 b44Var2 = (b44) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = b44Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) b44Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) b44Var2.c.get(i2);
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
                        str4 = fc7.V(document);
                    } else {
                        str4 = null;
                    }
                    if (!fc7.w3(document) && !znc.h(i3).p() && (((o44Var = this.u1) == null || !o44Var.h()) && !this.V0 && !z)) {
                        L(false);
                        e eVar = this.Z1;
                        if (eVar != null) {
                            j41Var = j41.b0(eVar);
                        } else {
                            j41Var = new j41(this.r, this.a2);
                        }
                        if (!this.h2 && eVar != null) {
                            j41Var.K(2131624189, bm.W2(wi6.M0(2131743340, null)), wi6.M0(2131747410, null), new g24(this, (byte) 5)).j();
                        } else {
                            j41Var.r(document, bm.W2(wi6.M0(2131743341, null)), wi6.M0(2131746627, null), new g24(this, (byte) 4)).j();
                        }
                        this.h2 = !this.h2;
                        return;
                    }
                    this.C2 = SystemClock.elapsedRealtime();
                    L(true);
                    d("animated_" + j);
                    this.u1.w(j, document, str4, w44Var.b);
                    return;
                }
                return;
            }
            this.C2 = SystemClock.elapsedRealtime();
            L(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) w44Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!w44Var.b && (str3 = (String) sy3.j.get(str2)) != null) {
                    str2 = a(str2, str3);
                }
                d(str2);
                o44 o44Var2 = this.u1;
                if (o44Var2 != null) {
                    o44Var2.m(sy3.c(str2));
                    return;
                }
                return;
            }
            o44 o44Var3 = this.u1;
            if (o44Var3 != null) {
                o44Var3.m(sy3.c(str));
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
            if (((j54) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((j54) arrayList2.get(i));
            }
            if (((j54) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((j54) arrayList2.get(i));
            }
            if (((j54) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((j54) arrayList2.get(i));
            }
            i++;
        }
        c58 c58Var = this.x;
        if (c58Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            bm.X3(c58Var, z5, 1.0f, true, z4);
        }
        d34 d34Var = this.h;
        if (d34Var != null) {
            d34Var.setAdapter(null);
            d34Var.setAdapter(this.M0);
            if (c58Var != null) {
                c58Var.setViewPager(d34Var);
            }
        }
    }

    public final void I(final xs4 xs4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        i54 i54Var;
        n44 n44Var;
        if (stickerSet != null) {
            if (!z || (n44Var = this.T) == null || n44Var.d == stickerSet.id) {
                if (!z && (i54Var = this.A0) != null && i54Var.d != stickerSet.id) {
                    return;
                }
                final boolean E0 = uz6.e0(this.d1).E0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (E0) {
                    if (z3) {
                        G = wi6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = wi6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = wi6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = wi6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = wi6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = wi6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                xs4Var.i(G, z2, true);
                xs4Var.m0.a(!E0, z2);
                xs4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        n54 n54Var = n54.this;
                        uz6 e0 = uz6.e0(n54Var.d1);
                        Context context = n54Var.getContext();
                        if (E0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = n54Var.Z1;
                        FrameLayout frameLayout = n54Var.s;
                        xs4 xs4Var2 = xs4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        e0.k2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new kha(n54Var, xs4Var2, tLObject2, stickerSet2, document2, z6), false);
                        n54Var.I(xs4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void J(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        c58 c58Var = this.x;
        if (c58Var != null) {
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
            LinearLayout linearLayout = c58Var.d;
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
                        K(true, true);
                        P(false, true);
                        d34Var.x(0, false);
                    }
                } else if (i2 != 0 && d34Var.getCurrentItem() != 1) {
                    K(false, true);
                    P(false, true);
                    d34Var.x(1, false);
                }
            }
        }
    }

    public final void K(boolean z, boolean z2) {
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
        if (!this.n2) {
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
                this.G.setInterpolator(a73.g);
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

    public final void L(boolean z) {
        Integer num;
        this.I = 0.0f;
        o44 o44Var = this.u1;
        if (o44Var != null && o44Var.z()) {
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
        this.D2.a(z, true);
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
            this.a0.setInterpolator(a73.g);
            this.a0.addListener(new zi2(this, (byte) 19));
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
            jc5 u = u(i);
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
        TLRPC.Chat M0 = pk7.u1(this.d1).M0(Long.valueOf(this.v1));
        if (M0 != null) {
            ac acVar = this.O0;
            if (z) {
                if (!bf2.N(M0) && (tL_chatBannedRights = M0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.Z1;
                    if (!(eVar instanceof zv1) || !((zv1) eVar).U4()) {
                        if (z2) {
                            acVar.setText(wi6.M0(2131749235, null));
                        } else if (z3) {
                            acVar.setText(wi6.M0(2131749234, null));
                        } else {
                            acVar.setText(wi6.M0(2131749228, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = M0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (bm.F1(tL_chatBannedRights2)) {
                        if (z2) {
                            acVar.setText(wi6.M0(2131753928, null));
                        } else if (z3) {
                            acVar.setText(wi6.M0(2131753954, null));
                        } else {
                            acVar.setText(wi6.M0(2131753919, null));
                        }
                    } else {
                        if (z2) {
                            acVar.setText(wi6.a0("AttachPlainRestricted", null, 2131753929, wi6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            acVar.setText(wi6.a0("AttachGifRestricted", null, 2131753955, wi6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            acVar.setText(wi6.a0("AttachStickersRestricted", null, 2131753920, wi6.v(tL_chatBannedRights3.until_date)));
                        }
                    }
                }
                acVar.setVisibility(0);
            }
            AnimatorSet animatorSet = this.O2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.O2 = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.O2 = animatorSet2;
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
            m24 m24Var = this.P2;
            if (m24Var != null) {
                bm.r(m24Var);
            }
            if (z) {
                m24 m24Var2 = new m24(this, z2, z3, (byte) 0);
                this.P2 = m24Var2;
                bm.h3(m24Var2, 3500L);
            }
            this.O2.setDuration(320L);
            this.O2.setInterpolator(a73.h);
            this.O2.start();
        }
    }

    public final void P(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        ImageView imageView = this.E;
        if (imageView != null && !this.o2) {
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
                this.H.setInterpolator(a73.g);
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

    public final void Q(boolean z) {
        r24 r24Var = this.i0;
        if (r24Var != null) {
            int childCount = r24Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = r24Var.getChildAt(i);
                if (childAt instanceof jz2) {
                    ImageReceiver photoImage = ((jz2) childAt).getPhotoImage();
                    if (z) {
                        photoImage.u0 = true;
                        photoImage.u0(false);
                    } else {
                        photoImage.u0 = false;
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
            if ((!bm.E && ((eVar = this.Z1) == null || !eVar.isInBubbleMode())) || this.W0) {
                M = view.getHeight();
            } else {
                M = bm.M(1.0f);
            }
            float f2 = f - M;
            int i = (this.q2 > 0.0f ? 1 : (this.q2 == 0.0f ? 0 : -1));
            FrameLayout frameLayout = this.n;
            if (i >= 0) {
                f2 += getMeasuredHeight() - this.q2;
            } else if (frameLayout.getTop() - f2 < 0.0f || !this.w2) {
                f2 = 0.0f;
            }
            float Y1 = (-f2) + bm.Y1(this.D2.e, bm.M(50.0f), -this.p2);
            frameLayout.setTranslationY(Y1);
            if (this.e0) {
                this.r.setTranslationY(Y1);
            }
        }
    }

    public final void S() {
        b54 b54Var;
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
        u14 u14Var;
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
        } else if (!bm.E && !this.O1) {
            int i = p0c.tf;
            setBackgroundColor(x(i));
            if (this.e0) {
                view.setBackgroundColor(x(i));
            }
        } else {
            Drawable background = getBackground();
            int x16 = x(p0c.tf);
            if (background != null && (background != this.F2 || x16 != this.G2)) {
                this.F2 = background;
                this.G2 = x16;
                background.setColorFilter(new PorterDuffColorFilter(x16, PorterDuff.Mode.MULTIPLY));
            }
        }
        t34 t34Var = this.J;
        if (t34Var != null) {
            if (this.v0) {
                t34Var.setBackgroundColor(x(p0c.tf));
                this.P.setBackgroundColor(x(p0c.wf));
            } else {
                t34Var.setBackground(null);
            }
        }
        d04 d04Var = this.C1;
        if (d04Var != null) {
            d04Var.c.a();
        }
        int i2 = 0;
        while (true) {
            b54Var = this.W;
            z = this.i2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                b54Var = this.H0;
            } else if (i2 != 1) {
                b54Var = this.p0;
            }
            if (b54Var != null) {
                z44 z44Var = b54Var.d;
                FrameLayout frameLayout = b54Var.n;
                boolean z4 = this.v0;
                View view2 = b54Var.f;
                if (z4) {
                    view2.setBackgroundColor(x(p0c.tf));
                } else {
                    view2.setBackground(null);
                }
                b54Var.e.setBackgroundColor(x(p0c.wf));
                z6a z6aVar = b54Var.c;
                if (z) {
                    x12 = t(0.4f);
                } else {
                    x12 = x(p0c.vf);
                }
                z6aVar.a(x12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    x13 = t(0.06f);
                } else {
                    x13 = x(p0c.uf);
                }
                p0c.A1(x13, background2);
                frameLayout.invalidate();
                if (z) {
                    x14 = t(0.45f);
                } else {
                    x14 = x(p0c.vf);
                }
                z44Var.setHintTextColor(x14);
                if (z) {
                    x15 = t(0.8f);
                } else {
                    x15 = x(p0c.A6);
                }
                z44Var.setTextColor(x15);
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(x(p0c.Mf));
        }
        a44 a44Var = this.Q;
        if (a44Var != null) {
            a44Var.setGlowColor(x(p0c.tf));
        }
        w24 w24Var = this.E0;
        if (w24Var != null) {
            w24Var.setGlowColor(x(p0c.tf));
        }
        b34 b34Var = this.C0;
        if (b34Var != null) {
            b34Var.setIndicatorColor(x(p0c.Cf));
            b34Var.setUnderlineColor(x(p0c.wf));
            if (this.v0) {
                b34Var.setBackgroundColor(x(p0c.tf));
            } else {
                b34Var.setBackground(null);
            }
        }
        w34 w34Var = this.q0;
        if (w34Var != null) {
            w34Var.setIndicatorColor(x(p0c.Cf));
            w34Var.setUnderlineColor(x(p0c.wf));
            if (this.v0) {
                w34Var.setBackgroundColor(x(p0c.tf));
            } else {
                w34Var.setBackground(null);
            }
        }
        if (z) {
            x = t(0.6f);
        } else {
            x = x(p0c.Df);
        }
        if (x != this.H2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.H2 = x;
        e34 e34Var = this.y;
        if (e34Var != null) {
            if (z2) {
                e34Var.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
            }
            if (b54Var == null) {
                Drawable background3 = e34Var.getBackground();
                int i3 = p0c.tf;
                p0c.F1(background3, x(i3), false);
                p0c.F1(e34Var.getBackground(), x(i3), true);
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
        ac acVar = this.O0;
        if (acVar != null) {
            if (acVar.getBackground() instanceof ShapeDrawable) {
                ((ShapeDrawable) acVar.getBackground()).getPaint().setColor(x(p0c.bg));
                acVar.invalidate();
            }
            acVar.setTextColor(x(p0c.ag));
        }
        s44 s44Var = this.k0;
        if (s44Var != null) {
            u44 u44Var = s44Var.e;
            int i4 = p0c.xf;
            int x17 = x(i4);
            if (x17 != this.I2) {
                this.I2 = x17;
                u44Var.a.setColorFilter(new PorterDuffColorFilter(x17, PorterDuff.Mode.MULTIPLY));
            }
            u44Var.b.setTextColor(x(i4));
            u44Var.c.setProgressColor(x(p0c.b6));
        }
        int x18 = x(p0c.xi);
        if (this.e2 == null || x18 != this.J2) {
            this.J2 = x18;
            this.e2 = new PorterDuffColorFilter(x18, PorterDuff.Mode.SRC_IN);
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
                x10 = x(p0c.zf);
            }
            p0c.C1(drawable, x10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                x11 = t(0.8f);
            } else {
                x11 = x(p0c.Af);
            }
            p0c.C1(drawable2, x11, true);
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
                x8 = t(0.4f);
            } else {
                x8 = x(p0c.yf);
            }
            p0c.C1(drawable3, x8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                x9 = t(0.8f);
            } else {
                x9 = x(p0c.Af);
            }
            p0c.C1(drawable4, x9, true);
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
                x6 = x(p0c.yf);
            }
            p0c.C1(drawable5, x6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                x7 = t(0.8f);
            } else {
                x7 = x(p0c.Af);
            }
            p0c.C1(drawable6, x7, true);
            i7++;
        }
        d0c d0cVar = this.b2;
        if (d0cVar != null) {
            if (z) {
                x4 = t(0.4f);
            } else {
                x4 = x(p0c.zf);
            }
            p0c.C1(d0cVar, x4, false);
            if (z) {
                x5 = t(0.8f);
            } else {
                x5 = x(p0c.Af);
            }
            p0c.C1(d0cVar, x5, true);
        }
        d0c d0cVar2 = this.c2;
        if (d0cVar2 != null) {
            if (z) {
                x2 = t(0.4f);
            } else {
                x2 = x(p0c.Cf);
            }
            p0c.C1(d0cVar2, x2, false);
            if (z) {
                x3 = t(0.8f);
            } else {
                x3 = x(p0c.Cf);
            }
            p0c.C1(d0cVar2, x3, true);
        }
    }

    public final void T() {
        a44 a44Var = this.Q;
        if (a44Var != null) {
            for (int i = 0; i < a44Var.getChildCount(); i++) {
                View childAt = a44Var.getChildAt(i);
                if (childAt instanceof f44) {
                    ((f44) childAt).a(true);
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
                        String[][] strArr = l04.e;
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
                        ArrayList<b44> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                b44 b44Var = (b44) this.r1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = b44Var.b.id;
                                    if (j == j2 && (!b44Var.g || (!b44Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = l04.a;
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
        a54 a54Var;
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
            w34Var.b(0, drawableArr[0]).setContentDescription(wi6.M0(2131745956, null));
            i = 1;
        } else {
            i = 0;
        }
        this.t0 = i;
        w34Var.b(1, drawableArr[1]).setContentDescription(wi6.M0(2131750790, null));
        this.u0 = i + 1;
        Typeface typeface = bm.a;
        int i4 = this.d1;
        ArrayList arrayList = pk7.u1(i4).A3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            oy3 g = sy3.g(str);
            if (g != null) {
                TLRPC.Document W = uz6.e0(i4).W(str);
                String k = nu9.k(i5 + 3, "tab");
                int i6 = w34Var.y;
                w34Var.y = i6 + 1;
                qfb qfbVar = (qfb) w34Var.n.get(k);
                if (qfbVar != null) {
                    w34Var.g(k, qfbVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    qfbVar = new qfb(w34Var.getContext(), 2);
                    qfbVar.setFocusable(true);
                    qfbVar.setOnClickListener(new aw8(w34Var, (byte) 17));
                    qfbVar.setExpanded(w34Var.g0);
                    qfbVar.a(w34Var.j0);
                    w34Var.e.addView(qfbVar, i6);
                }
                qfbVar.d = false;
                qfbVar.setTag(2131296463, Integer.valueOf(i6));
                qfbVar.setTag(2131296593, g);
                qfbVar.setTag(2131296587, W);
                if (i6 == w34Var.E) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                qfbVar.setSelected(z4);
                w34Var.h.put(k, qfbVar);
                qfbVar.setContentDescription(str);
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
            if (t24Var != null && (a54Var = t24Var.r) != null) {
                a54Var.Q1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = cvc.a;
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

    public final void W() {
        s44 s44Var;
        int size = this.j1.size();
        long q = uz6.q(Integer.MAX_VALUE, this.j1);
        ArrayList arrayList = new ArrayList(uz6.e0(this.d1).j0);
        this.j1 = arrayList;
        long q2 = uz6.q(Integer.MAX_VALUE, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            V();
        }
        if ((size != this.j1.size() || q != q2) && (s44Var = this.o0) != null) {
            s44Var.f();
        }
    }

    public final void X(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        k0c k0cVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final b34 b34Var = this.C0;
        if (b34Var != null) {
            d1c d1cVar = b34Var.e;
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
            uz6 e0 = uz6.e0(i2);
            SharedPreferences sharedPreferences = pk7.u1(i2).b4;
            ArrayList arrayList3 = this.n1;
            arrayList3.clear();
            ArrayList arrayList4 = e0.t0[0];
            int size = arrayList4.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList4.get(i3);
                if (!e0.E0(stickerSetCovered.set.id, true)) {
                    arrayList3.add(stickerSetCovered);
                }
            }
            l54 l54Var = this.G0;
            if (l54Var != null) {
                l54Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            k0c k0cVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (e0.v0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                qfb c = b34Var.c(i, drawableArr[i]);
                c.h.setText(wi6.M0(2131750787, null));
                c.setContentDescription(wi6.M0(2131750789, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                qfb c2 = b34Var.c(1, drawableArr[1]);
                c2.h.setText(wi6.M0(2131750794, null));
                c2.setContentDescription(wi6.M0(2131750797, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                qfb c3 = b34Var.c(0, drawableArr[0]);
                c3.h.setText(wi6.M0(2131745955, null));
                c3.setContentDescription(wi6.M0(2131745956, null));
            }
            ArrayList arrayList5 = this.e1;
            arrayList5.clear();
            this.i1 = null;
            this.g1 = -1;
            this.f1 = -10;
            ArrayList arrayList6 = this.E2;
            if (arrayList6 == null || z) {
                arrayList6 = new ArrayList(e0.u0(0));
                this.E2 = arrayList6;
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
                    TLRPC.TL_messages_stickerSet q0 = e0.q0(stickerSetCovered2.set.id);
                    if (q0 != null && (stickerSet = q0.set) != null && !stickerSet.archived) {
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
            ArrayList w0 = pk7.u1(i2).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = pk7.u1(i2).b4.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(this.K1.id));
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
                    TLRPC.TL_messages_stickerSet b0 = e0.b0(stickerSet4);
                    if (b0 != null && (arrayList = b0.documents) != null && !arrayList.isEmpty() && b0.set != null) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet3.documents = b0.documents;
                        tL_messages_stickerSet3.packs = b0.packs;
                        tL_messages_stickerSet3.set = b0.set;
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
                    TLRPC.Chat M02 = pk7.u1(i2).M0(Long.valueOf(this.K1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + M02.id;
                        int i10 = b34Var.y;
                        b34Var.y = i10 + 1;
                        qfb qfbVar = (qfb) b34Var.n.get(str);
                        if (qfbVar != null) {
                            b34Var.g(str, qfbVar, i10);
                        } else {
                            qfbVar = new qfb(b34Var.getContext(), b2);
                            qfbVar.setFocusable(true);
                            qfbVar.setOnClickListener(new View.OnClickListener() {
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
                            d1cVar.addView(qfbVar, i10);
                            qfbVar.x = true;
                            ad0 ad0Var = new ad0(k0cVar2);
                            ad0Var.s(bm.M(14.0f));
                            ad0Var.p(M02);
                            int i11 = b34Var.a;
                            mf0 mf0Var = qfbVar.e;
                            mf0Var.setLayerNum(i11);
                            mf0Var.g(M02, ad0Var);
                            mf0Var.setAspectFit(true);
                            qfbVar.setExpanded(b34Var.g0);
                            qfbVar.a(b34Var.j0);
                            qfbVar.h.setText(M02.title);
                        }
                        qfbVar.d = true;
                        qfbVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == b34Var.E) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        qfbVar.setSelected(z5);
                        b34Var.h.put(str, qfbVar);
                    }
                    b = 0;
                    k0cVar = null;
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
                    Object y = uf4.y(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (y == null || tL_messages_stickerSet5.set.gifs) {
                        y = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = b34Var.y;
                    b34Var.y = i13 + 1;
                    qfb qfbVar2 = (qfb) b34Var.n.get(str2);
                    if (qfbVar2 != null) {
                        b34Var.g(str2, qfbVar2, i13);
                    } else {
                        qfbVar2 = new qfb(b34Var.getContext(), 0);
                        qfbVar2.setFocusable(true);
                        qfbVar2.setOnClickListener(new View.OnClickListener() {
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
                        qfbVar2.setExpanded(b34Var.g0);
                        qfbVar2.a(b34Var.j0);
                        d1cVar.addView(qfbVar2, i13);
                    }
                    qfbVar2.e.setLayerNum(b34Var.a);
                    b = 0;
                    qfbVar2.d = false;
                    qfbVar2.setTag(y);
                    qfbVar2.setTag(2131296463, Integer.valueOf(i13));
                    qfbVar2.setTag(2131296593, tL_messages_stickerSet5);
                    qfbVar2.setTag(2131296587, document);
                    if (i13 == b34Var.E) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    qfbVar2.setSelected(z4);
                    b34Var.h.put(str2, qfbVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    k0cVar = null;
                    sb.append(wi6.M0(2131754752, null));
                    qfbVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                k0cVar2 = k0cVar;
            }
            b34Var.h();
            b34Var.q();
            if (currentPosition != 0) {
                b34Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Y() {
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
            Rect rect = this.x2;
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

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n54.Z():void");
    }

    @Override
    public final void b(int i) {
        setBottomInset(i);
    }

    @Override
    public final void c(float f) {
        this.q2 = f;
        R();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || sy3.h(str)) {
                sy3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    sy3.t();
                    this.S.F(false);
                }
                sy3.s();
                if (!this.d2) {
                    ArrayList arrayList = this.A2;
                    if (arrayList == null) {
                        this.A2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = sy3.i;
                        if (i < arrayList2.size()) {
                            if (!((String) arrayList2.get(i)).startsWith("animated_")) {
                                this.A2.add((String) arrayList2.get(i));
                            }
                            i++;
                        } else {
                            this.B2 = this.A2.size();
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
        cqc cqcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = xw7.z0;
        y34 y34Var = this.S;
        g24 g24Var = this.Q2;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.z0 != null) {
                    X(((Boolean) objArr[1]).booleanValue());
                    Z();
                    C();
                    l();
                }
            } else if (((Integer) objArr[0]).intValue() == 5) {
                if (((Boolean) objArr[1]).booleanValue()) {
                    bm.r(g24Var);
                    bm.h3(g24Var, 100L);
                    return;
                }
                y34Var.F(false);
            }
        } else if (i == xw7.w3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                y34Var.F(true);
            }
        } else if (i == xw7.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == xw7.B0) {
            Z();
            c58 c58Var = this.x;
            if (c58Var != null) {
                int childCount = c58Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    c58Var.getChildAt(i4).invalidate();
                }
            }
            X(false);
        } else if (i == xw7.C0) {
            if (y34Var != null) {
                y34Var.F(false);
            }
        } else {
            int i5 = xw7.D0;
            n44 n44Var = this.T;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    i54 i54Var = this.A0;
                    if (i54Var != null && i54Var.d == longValue2 && i54Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        i54Var.f = tL_messages_stickerSet.documents;
                        i54Var.f();
                    }
                    if (n44Var != null && n44Var.d == longValue2 && n44Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        n44Var.f = tL_messages_stickerSet.documents;
                        n44Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.K1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    X(false);
                }
                HashMap hashMap = this.s1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((cqc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (cqcVar = (cqc) hashMap.remove(l)) != null) {
                    cqcVar.a(tL_messages_stickerSet);
                }
                bm.r(g24Var);
                bm.h3(g24Var, 100L);
                return;
            }
            int i6 = xw7.q4;
            a44 a44Var = this.Q;
            if (i == i6) {
                w24 w24Var = this.E0;
                if (w24Var != null) {
                    int childCount2 = w24Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = w24Var.getChildAt(i7);
                        if ((childAt instanceof pfb) || (childAt instanceof reb)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (a44Var != null) {
                    a44Var.invalidate();
                    int childCount3 = a44Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = a44Var.getChildAt(i8);
                        if (childAt2 instanceof w44) {
                            childAt2.invalidate();
                        }
                    }
                }
                d04 d04Var = this.C1;
                if (d04Var != null) {
                    d04Var.c.invalidate();
                }
                w34 w34Var = this.q0;
                if (w34Var != null) {
                    d1c d1cVar = w34Var.e;
                    int childCount4 = d1cVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        d1cVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == xw7.M2) {
                if (a44Var != null && this.e0) {
                    if ((this.W.c.k == 2 || a44Var.getAdapter() == n44Var) && !TextUtils.isEmpty(n44Var.w)) {
                        n44Var.E(n44Var.w, true);
                    }
                }
            } else if (i == xw7.n5) {
                if (y34Var != null) {
                    y34Var.F(false);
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
            if (this.n.getVisibility() != 8 && !this.v0 && this.x0) {
                canvas.drawColor(fp2.p(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float T0 = bm.T0(this.p2);
            if (T0 > 0.0f) {
                int p1 = p0c.p1(T0, x(p0c.tf));
                int i = this.z2;
                GradientDrawable gradientDrawable = this.y2;
                if (i != p1) {
                    gradientDrawable.setColors(new int[]{p1, p0c.p1(0.66f, p1), fp2.p(p1, 0)});
                    this.z2 = p1;
                }
                gradientDrawable.setBounds(0, getMeasuredHeight() - this.p2, getMeasuredWidth(), getMeasuredHeight());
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
        m34 m34Var = new m34(getContext(), i2);
        m34Var.a = !z ? 1 : 0;
        u(i).v0(m34Var);
    }

    public final void g(boolean z) {
        if (z) {
            W();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = uz6.e0(i).k0(0, true);
        this.l1 = uz6.e0(i).k0(2, false);
        if (znc.h(i).p()) {
            this.m1 = uz6.e0(i).k0(7, false);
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
        if (pk7.u1(i).P3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (fc7.g4((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (fc7.g4((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            X(false);
        }
        f54 f54Var = this.z0;
        if (f54Var != null) {
            f54Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<b44> getEmojipacks() {
        ArrayList<b44> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i < arrayList2.size()) {
                b44 b44Var = (b44) arrayList2.get(i);
                boolean z = b44Var.g;
                ArrayList arrayList3 = this.q1;
                if ((!z && (b44Var.f || arrayList3.contains(Long.valueOf(b44Var.b.id)))) || (b44Var.g && !b44Var.f && !arrayList3.contains(Long.valueOf(b44Var.b.id)))) {
                    arrayList.add(b44Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return sy3.i;
        }
        if (this.A2 == null) {
            this.A2 = new ArrayList();
        }
        if (sy3.i.size() != this.B2) {
            this.A2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = sy3.i;
                if (i >= arrayList.size()) {
                    break;
                }
                if (!((String) arrayList.get(i)).startsWith("animated_")) {
                    this.A2.add((String) arrayList.get(i));
                }
                i++;
            }
            this.B2 = this.A2.size();
        }
        return this.A2;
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
        o44 o44Var = this.u1;
        mn0 mn0Var = this.b;
        a44 a44Var = this.Q;
        o24 o24Var = this.W;
        if (o44Var != null && o44Var.z()) {
            cj9 N = a44Var.N(0);
            if (N == null) {
                o24Var.e(true, !z);
            } else {
                if (N.a.getTop() < a44Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                o24Var.e(z2, !z);
            }
            M(false, !z);
            o24Var.setTranslationY(mn0Var.e * bm.M(15.0f));
        } else if (o24Var != null && a44Var != null) {
            cj9 N2 = a44Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.c1;
            }
            o24Var.setTranslationY((mn0Var.e * bm.M(15.0f)) + i);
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
        cj9 N = this.Q.N(0);
        int M = bm.M(38.0f) + i;
        if (M > 0 && (N == null || N.a.getBottom() < M)) {
            z = true;
        }
        M(z, !this.L1);
    }

    public final void j(int i, View view) {
        a44 a44Var;
        cj9 N;
        int i2;
        t34 t34Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            t34Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.g0) {
            o44 o44Var = this.u1;
            if (o44Var == null || !o44Var.z()) {
                if (i > 0 && (a44Var = this.Q) != null && a44Var.getVisibility() == 0 && (N = a44Var.N(0)) != null) {
                    int top = N.a.getTop();
                    if (this.e0) {
                        i2 = this.c1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= a44Var.getPaddingTop()) {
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
        t44 t44Var;
        int M0;
        r24 r24Var = this.i0;
        if (r24Var != null && (r24Var.getAdapter() instanceof s44)) {
            s44 s44Var = (s44) r24Var.getAdapter();
            if (!s44Var.s && s44Var.h == 0 && !s44Var.y.isEmpty() && (M0 = (t44Var = this.j0).M0()) != -1 && M0 > t44Var.A() - 5) {
                String str = s44Var.x;
                String str2 = s44Var.r;
                boolean z2 = s44Var.w;
                s44Var.F(str, str2, true, z2, z2);
            }
        }
        o44 o44Var = this.u1;
        t24 t24Var = this.p0;
        if (o44Var != null && o44Var.z()) {
            boolean z3 = false;
            cj9 N = r24Var.N(0);
            if (N == null) {
                t24Var.e(true, !z);
                return;
            }
            if (N.a.getTop() < r24Var.getPaddingTop()) {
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
            gi9 adapter = this.i0.getAdapter();
            s44 s44Var = this.o0;
            if (adapter == s44Var && s44Var.J >= 0 && this.t0 >= 0 && this.s0 >= 0 && (K0 = this.j0.K0()) != -1) {
                if (K0 >= s44Var.J) {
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
        o44 o44Var = this.u1;
        mn0 mn0Var = this.a;
        w24 w24Var = this.E0;
        boolean z2 = false;
        a34 a34Var = this.H0;
        if (o44Var != null && o44Var.z()) {
            cj9 N = w24Var.N(0);
            if (N == null) {
                a34Var.e(true, !z);
            } else {
                if (N.a.getTop() < w24Var.getPaddingTop()) {
                    z2 = true;
                }
                a34Var.e(z2, !z);
            }
            a34Var.setTranslationY(mn0Var.e * bm.M(15.0f));
        } else if (a34Var != null && w24Var != null) {
            cj9 N2 = w24Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.c1;
            }
            a34Var.setTranslationY((mn0Var.e * bm.M(15.0f)) + i);
            a34Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        cj9 N;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        o44 o44Var = this.u1;
        if ((o44Var == null || !o44Var.z()) && !this.K0) {
            bi9 v = v(i);
            if (i2 > 0 && v != null && v.getVisibility() == 0 && (N = v.N(0)) != null && N.a.getTop() + this.c1 >= v.getPaddingTop()) {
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
                Y();
            } else {
                w(i).setTranslationY(Math.max(-bm.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xcd xcdVar = this.L2;
        if (xcdVar != null) {
            xcdVar.a();
            this.L2 = null;
        }
        xcd xcdVar2 = (xcd) new tv0(xw7.f(this.d1), this).b;
        xcdVar2.c(xw7.q4);
        xcdVar2.b(xw7.M2);
        xcdVar2.b(xw7.w3);
        this.L2 = xcdVar2;
        if (this.z0 != null) {
            xcdVar2.b(xw7.z0);
            xcdVar2.b(xw7.Z0);
            xcdVar2.b(xw7.B0);
            xcdVar2.b(xw7.D0);
            xcdVar2.b(xw7.n5);
            bm.g3(new g24(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d04 d04Var = this.C1;
        if (d04Var != null && d04Var.isShowing()) {
            d04Var.dismiss();
        }
        fz2 e = fz2.e();
        if (e.l == this.g2) {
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
        Y();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.L1 = true;
        boolean z = bm.E;
        View view = this.w;
        boolean z2 = this.e0;
        if (!z && !this.O1) {
            if (this.M1 != 0) {
                if (!this.K2) {
                    setOutlineProvider(null);
                    setClipToOutline(false);
                    setElevation(0.0f);
                }
                if (this.v0) {
                    int i3 = p0c.tf;
                    setBackgroundColor(x(i3));
                    if (z2) {
                        view.setBackgroundColor(x(i3));
                    }
                }
                this.M1 = 0;
            }
        } else if (this.M1 != 1) {
            if (!this.K2) {
                setOutlineProvider(this.N1);
                setClipToOutline(true);
                setElevation(bm.M(2.0f));
            }
            setBackgroundResource(2131232769);
            Drawable background = getBackground();
            int i4 = p0c.tf;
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
        HashMap hashMap = sy3.a;
        pk7.d1().edit().putBoolean("filled_default", true).commit();
        sy3.h.clear();
        sy3.i.clear();
        sy3.s();
        this.S.F(false);
    }

    public final void q(long j, boolean z) {
        b54 b54Var;
        cc6 cc6Var;
        View view;
        bi9 bi9Var;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet q0;
        f54 f54Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (q0 = uz6.e0(this.d1).q0(j)) != null && (E = (f54Var = this.z0).E(q0)) >= 0 && E < f54Var.b()) {
            F(E, bm.M(48.0f));
        }
        int i4 = 0;
        s44 s44Var = this.k0;
        if (s44Var != null) {
            s44Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            bi9 bi9Var2 = this.E0;
            bi9 bi9Var3 = this.i0;
            t24 t24Var = this.p0;
            bi9 bi9Var4 = this.Q;
            if (i5 == 0) {
                b54Var = this.W;
                cc6Var = this.R;
                view = this.J;
                bi9Var = bi9Var4;
            } else if (i5 == 1) {
                cc6Var = this.j0;
                view = this.q0;
                bi9Var = bi9Var3;
                b54Var = t24Var;
            } else {
                b54Var = this.H0;
                cc6Var = this.F0;
                view = this.C0;
                bi9Var = bi9Var2;
            }
            if (b54Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                a54 a54Var = b54Var.r;
                int i7 = i3;
                b54Var.d.setText("");
                if (a54Var != null) {
                    a54Var.Q1(null);
                    a54Var.O1();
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
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(bi9Var, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = bm.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(b54Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = bm.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(bi9Var, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.N0.setDuration(200L);
                    this.N0.setInterpolator(a73.h);
                    this.N0.addListener(new k8(this, cc6Var, bi9Var, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (b54Var != t24Var) {
                        b54Var.setTranslationY(bm.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (bi9Var == bi9Var2) {
                        i2 = i6;
                        bi9Var.setPadding(i2, bm.M(36.0f), i2, bm.M(44.0f) + this.p2);
                    } else {
                        i2 = i6;
                        if (bi9Var == bi9Var3) {
                            bi9Var.setPadding(i2, bm.M(40.0f), i2, bm.M(44.0f) + this.p2);
                        } else {
                            if (bi9Var == bi9Var4) {
                                bi9Var.setPadding(bm.M(5.0f), bm.M(36.0f), bm.M(5.0f), bm.M(44.0f) + this.p2);
                            }
                            i2 = 0;
                        }
                    }
                    cc6Var.g1(i2, i2);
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
        f54 f54Var;
        boolean z2 = this.S2;
        this.S2 = z;
        if (z2 && !z) {
            int i = this.B1;
            if (i == 0) {
                y34 y34Var = this.S;
                if (y34Var != null) {
                    y34Var.F(false);
                }
            } else if (i == 1) {
                s44 s44Var = this.o0;
                if (s44Var != null) {
                    s44Var.f();
                }
            } else if (i == 2 && (f54Var = this.z0) != null) {
                f54Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(sm0 sm0Var) {
        k0c k0cVar = this.a2;
        View view = this.y;
        if (view != null) {
            qm0 c = sm0Var.c(view, null, false);
            c.q(v7e.e(k0cVar));
            c.s(bm.M(18.0f));
            c.r(bm.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.F;
        if (view2 != null) {
            qm0 c2 = sm0Var.c(view2, null, false);
            c2.q(v7e.e(k0cVar));
            c2.s(bm.M(18.0f));
            c2.r(bm.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            qm0 c3 = sm0Var.c(view3, null, false);
            c3.q(v7e.e(k0cVar));
            c3.s(bm.M(18.0f));
            c3.r(bm.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.E;
        if (view4 != null) {
            qm0 c4 = sm0Var.c(view4, null, false);
            c4.q(v7e.e(k0cVar));
            c4.s(bm.M(18.0f));
            c4.r(bm.M(6.0f));
            view4.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.p2 != i) {
            this.p2 = i;
            f(i, this.L);
            f(i, this.N);
            f(bm.M(44.0f) + i, this.Q);
            f(bm.M(44.0f) + i, this.E0);
            f(bm.M(44.0f) + i, this.i0);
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
        X(false);
    }

    public void setDelegate(o44 o44Var) {
        this.u1 = o44Var;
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
                sy3.t();
                this.S.F(false);
                xcd xcdVar = this.M2;
                int i2 = this.d1;
                if (xcdVar == null) {
                    xcdVar = (xcd) new tv0(xw7.f(i2), this).b;
                    xcdVar.b(xw7.z0);
                    this.M2 = xcdVar;
                }
                if (this.z0 != null) {
                    if (!this.N2) {
                        this.N2 = true;
                        xcdVar.b(xw7.Z0);
                    }
                    X(false);
                    C();
                }
                g(true);
                g(false);
                uz6.e0(i2).Z0(true, true, false, 0);
                uz6.e0(i2).Z0(false, true, false, 0);
                uz6.e0(i2).Z0(false, true, false, 2);
            }
            h34 h34Var = this.U0;
            if (h34Var != null) {
                h34Var.a();
            }
        }
    }

    public final int t(float f) {
        return fp2.p(p0c.u0(p0c.Fl, this.a2), (int) (f * 255.0f));
    }

    public final jc5 u(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.j0;
                }
                vi6.i(nu9.k(i, "Unexpected argument: "));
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
            u55 u55Var = this.l2;
            if (u55Var != null) {
                u55Var.a(x(p0c.X5));
            }
            c58 c58Var = this.x;
            if (c58Var != null) {
                c58Var.setIndicatorColor(fp2.p(x(p0c.Af), 20));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final bi9 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.i0;
                }
                vi6.i(nu9.k(i, "Unexpected argument: "));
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
                vi6.i(nu9.k(i, "Unexpected argument: "));
                return null;
            }
            return this.J;
        }
        return this.C0;
    }

    public final int x(int i) {
        k0c k0cVar = this.a2;
        if (k0cVar != null) {
            return k0cVar.h(i);
        }
        return p0c.v0(null, i, false);
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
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
            zs4 zs4Var = this.I0;
            zs4Var.setAlpha(f4);
            zs4Var.setTranslationY((-bm.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            zs4Var.setVisibility(i5);
            k9a k9aVar = this.N;
            k9aVar.setAlpha(f4);
            k9aVar.setTranslationY(bm.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            k9aVar.setVisibility(i6);
            R();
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
            zs4 zs4Var2 = this.V;
            zs4Var2.setAlpha(f6);
            zs4Var2.setTranslationY((-bm.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            zs4Var2.setVisibility(i3);
            k9a k9aVar2 = this.L;
            k9aVar2.setAlpha(f6);
            k9aVar2.setTranslationY(bm.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            k9aVar2.setVisibility(i6);
            R();
            this.K.invalidate();
        }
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
    public final void o0(float f, int i) {
    }
}
