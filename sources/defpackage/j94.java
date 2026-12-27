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
public class j94 extends FrameLayout implements hrd, ag4, a38, j16 {
    public static final int W2 = 0;
    public boolean A0;
    public boolean A1;
    public final Rect A2;
    public final r64 B0;
    public final TLRPC.StickerSetCovered[] B1;
    public final GradientDrawable B2;
    public final b94 C0;
    public final LongSparseArray C1;
    public int C2;
    public final e94 D0;
    public final LongSparseArray D1;
    public ArrayList D2;
    public final h64 E0;
    public int E1;
    public int E2;
    public final x64 F0;
    public final a44 F1;
    public long F2;
    public final y64 G0;
    public final int G1;
    public final bp0 G2;
    public final ImageView H;
    public final t64 H0;
    public final int[] H1;
    public ArrayList H2;
    public final ImageView I;
    public final u64 I0;
    public int I1;
    public Drawable I2;
    public AnimatorSet J;
    public h94 J0;
    public int J1;
    public int J2;
    public AnimatorSet K;
    public final w64 K0;
    public int K1;
    public int K2;
    public float L;
    public final tx4 L0;
    public int L1;
    public int L2;
    public final p74 M;
    public boolean M0;
    public int M1;
    public int M2;
    public final k74 N;
    public boolean N0;
    public TLRPC.ChatFull N1;
    public boolean N2;
    public final pga O;
    public boolean O0;
    public boolean O1;
    public t5f O2;
    public final rx4 P;
    public final d84 P0;
    public int P1;
    public t5f P2;
    public final pga Q;
    public AnimatorSet Q0;
    public final i4a Q1;
    public boolean Q2;
    public final rx4 R;
    public final ac R0;
    public boolean R1;
    public AnimatorSet R2;
    public final View S;
    public r74 S0;
    public int S1;
    public j64 S2;
    public final w74 T;
    public boolean T0;
    public boolean T1;
    public final d64 T2;
    public final l74 U;
    public final int[] U0;
    public boolean U1;
    public boolean U2;
    public final u74 V;
    public final ObjectAnimator[] V0;
    public s84 V1;
    public boolean V2;
    public final j84 W;
    public boolean W0;
    public float W1;
    public d74 X0;
    public float X1;
    public boolean Y0;
    public float Y1;
    public boolean Z0;
    public float Z1;
    public final bp0 a;
    public h94 a0;
    public String[] a1;
    public float a2;
    public final bp0 b;
    public final tx4 b0;
    public final Drawable[] b1;
    public boolean b2;
    public int c;
    public final l64 c0;
    public final Drawable[] c1;
    public final e c2;
    public final ArrayList d;
    public AnimatorSet d0;
    public final Drawable[] d1;
    public final krd d2;
    public final ArrayList e;
    public final j97 e0;
    public final String[] e1;
    public final drd e2;
    public boolean f;
    public final j97 f0;
    public final int f1;
    public final drd f2;
    public boolean g0;
    public final int g1;
    public final boolean g2;
    public final z64 h;
    public final boolean h0;
    public final ArrayList h1;
    public PorterDuffColorFilter h2;
    public boolean i0;
    public int i1;
    public final u04 i2;
    public boolean j0;
    public int j1;
    public final g74 j2;
    public final n64 k0;
    public boolean k1;
    public boolean k2;
    public final o64 l0;
    public TLRPC.TL_messages_stickerSet l1;
    public final boolean l2;
    public final p84 m0;
    public ArrayList m1;
    public final kx3 m2;
    public final FrameLayout n;
    public final o84 n0;
    public ArrayList n1;
    public final sd0 n2;
    public final r84 o0;
    public ArrayList o1;
    public final bb5 o2;
    public final HashMap p0;
    public ArrayList p1;
    public final ea5 p2;
    public final h64 q0;
    public final ArrayList q1;
    public boolean q2;
    public final FrameLayout r;
    public final o84 r0;
    public final ArrayList r1;
    public boolean r2;
    public final FrameLayout s;
    public final q64 s0;
    public final ArrayList s1;
    public int s2;
    public final s74 t0;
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
    public final lb8 x;
    public int x0;
    public k84 x1;
    public long x2;
    public final a74 y;
    public boolean y0;
    public long y1;
    public boolean y2;
    public boolean z0;
    public boolean z1;
    public boolean z2;

    public j94(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final krd krdVar, boolean z6, boolean z7) {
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
        d64 d64Var;
        boolean z8;
        int i;
        k74 k74Var;
        boolean z9;
        Context context2;
        final krd krdVar2;
        bb5 bb5Var;
        ArrayList arrayList;
        ea5 ea5Var;
        u74 u74Var;
        int i2;
        boolean z10;
        u74 u74Var2;
        boolean z11;
        go0 go0Var;
        d93 d93Var = d93.h;
        this.a = new bp0(0, this, d93Var, 320L, false);
        this.b = new bp0(1, this, d93Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.g0 = true;
        this.o0 = new r84(this);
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
        int i3 = mfe.w0;
        this.g1 = i3;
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
        this.B1 = new TLRPC.StickerSetCovered[10];
        this.C1 = new LongSparseArray();
        this.D1 = new LongSparseArray();
        this.H1 = new int[2];
        this.J1 = -2;
        this.K1 = -2;
        this.L1 = -2;
        this.M1 = -2;
        this.P1 = -1;
        this.i2 = new u04(this, (byte) 2);
        this.j2 = new g74(this);
        this.k2 = true;
        ea5 ea5Var2 = new ea5();
        this.p2 = ea5Var2;
        this.t2 = -1.0f;
        this.v2 = -1;
        this.w2 = -1;
        this.x2 = -1L;
        this.y2 = false;
        this.z2 = true;
        this.A2 = new Rect();
        this.B2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.G2 = new bp0(0, new e64(this, (byte) 3), d93Var, 380L, true);
        this.T2 = new d64(this, (byte) 1);
        this.U2 = false;
        this.y0 = z5;
        this.c2 = eVar;
        this.g2 = z;
        this.d2 = krdVar;
        this.l2 = z7;
        bb5 bb5Var2 = new bb5();
        this.o2 = bb5Var2;
        bb5Var2.a(x(ord.X5));
        if (z6) {
            s(true);
        }
        gr2.p(x(ord.Fl), 30);
        int M = an.M(50.0f);
        this.f1 = M;
        this.h0 = z4;
        if (z7) {
            x = t(0.4f);
            x2 = t(0.8f);
        } else {
            x = x(ord.Df);
            x2 = x(ord.Af);
        }
        drd T = ord.T(context, 2131232775, x, x2);
        if (z7) {
            x3 = t(0.4f);
            x4 = t(0.8f);
        } else {
            x3 = x(ord.Df);
            x4 = x(ord.Af);
        }
        drd T2 = ord.T(context, 2131232772, x3, x4);
        if (z7) {
            x5 = t(0.4f);
            x6 = t(0.8f);
        } else {
            x5 = x(ord.Df);
            x6 = x(ord.Af);
        }
        this.b1 = new Drawable[]{T, T2, ord.T(context, 2131232776, x5, x6)};
        if (z7) {
            x7 = t(0.4f);
            x8 = t(0.8f);
        } else {
            x7 = x(ord.yf);
            x8 = x(ord.Af);
        }
        drd T3 = ord.T(context, 2131232140, x7, x8);
        if (z7) {
            x9 = t(0.4f);
            x10 = t(0.8f);
        } else {
            x9 = x(ord.yf);
            x10 = x(ord.Af);
        }
        drd T4 = ord.T(context, 2131231070, x9, x10);
        if (z7) {
            x11 = t(0.4f);
            x12 = t(0.8f);
        } else {
            x11 = x(ord.yf);
            x12 = x(ord.Af);
        }
        drd T5 = ord.T(context, 2131231073, x11, x12);
        if (z7) {
            x13 = t(0.4f);
            x14 = t(0.8f);
        } else {
            x13 = x(ord.yf);
            x14 = x(ord.Af);
        }
        drd T6 = ord.T(context, 2131231071, x13, x14);
        this.e2 = T6;
        int i4 = ord.Cf;
        drd T7 = ord.T(context, 2131231072, x(i4), x(i4));
        this.f2 = T7;
        this.c1 = new Drawable[]{T3, T4, T5, new LayerDrawable(new Drawable[]{T6, T7})};
        if (z7) {
            x15 = t(0.4f);
            x16 = t(0.8f);
        } else {
            x15 = x(ord.yf);
            x16 = x(ord.Af);
        }
        drd T8 = ord.T(context, 2131232140, x15, x16);
        if (z7) {
            x17 = t(0.4f);
            x18 = t(0.8f);
        } else {
            x17 = x(ord.yf);
            x18 = x(ord.Af);
        }
        this.d1 = new Drawable[]{T8, ord.T(context, 2131232802, x17, x18)};
        this.e1 = new String[]{qo6.M0(2131751118, null), qo6.M0(2131751117, null), qo6.M0(2131751116, null), qo6.M0(2131751115, null), qo6.M0(2131751114, null), qo6.M0(2131751113, null), qo6.M0(2131751112, null), qo6.M0(2131751111, null)};
        this.N1 = chatFull;
        Paint paint = new Paint(1);
        this.w1 = paint;
        paint.setColor(x(ord.Mf));
        sk skVar = joe.a;
        this.Q1 = new i4a(an.M(6.0f));
        k74 k74Var2 = new k74(this, context);
        this.N = k74Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = k74Var2;
        arrayList2.add(obj);
        if (z) {
            q57.e0(i3).E(5);
            q57.e0(i3).z();
            this.h2 = new PorterDuffColorFilter(x(ord.xi), PorterDuff.Mode.SRC_IN);
        }
        w74 w74Var = new w74(this, context);
        this.T = w74Var;
        ea5Var2.b(w74Var);
        lh3 lh3Var = new lh3();
        lh3Var.c = (short) 220;
        lh3Var.e = (short) 220;
        lh3Var.f = (short) 160;
        lh3Var.g = (short) 160;
        lh3Var.i = d93.g;
        w74Var.setItemAnimator(lh3Var);
        w74Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final j94 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                j94 j94Var = this.b;
                switch (b) {
                    case 0:
                        h13 e = h13.e();
                        w74 w74Var2 = j94Var.T;
                        j94Var.getMeasuredHeight();
                        return e.i(motionEvent, w74Var2, null, j94Var.j2, krdVar);
                    case 1:
                        return h13.e().i(motionEvent, j94Var.l0, j94Var.q0, j94Var.j2, krdVar);
                    default:
                        h13 e2 = h13.e();
                        t64 t64Var = j94Var.H0;
                        j94Var.getMeasuredHeight();
                        return e2.i(motionEvent, t64Var, j94Var.E0, j94Var.j2, krdVar);
                }
            }
        });
        w74Var.setOnItemLongClickListener(new e64(this, (byte) 1));
        w74Var.setInstantClick(true);
        l74 l74Var = new l74(this);
        this.U = l74Var;
        w74Var.setLayoutManager(l74Var);
        w74Var.setTopGlowOffset(an.M(38.0f));
        w74Var.setBottomGlowOffset(an.M(36.0f));
        w74Var.setPadding(an.M(5.0f), an.M(36.0f), an.M(5.0f), an.M(44.0f));
        int i5 = ord.tf;
        qsd.l(w74Var, 21, i5, krdVar);
        w74Var.setItemSelectorColorProvider(new bv3((byte) 12));
        w74Var.setClipToPadding(false);
        l74Var.O = new m74(this);
        u74 u74Var3 = new u74(this);
        this.V = u74Var3;
        w74Var.setAdapter(u74Var3);
        w74Var.i(new kt(this, (byte) 7));
        this.W = new j84(this, context);
        k74Var2.addView(w74Var, tzg.c(-1.0f, -1));
        j97 j97Var = new j97(w74Var, l74Var);
        this.f0 = j97Var;
        j97Var.i = new n74(this);
        w74Var.setOnScrollListener(new o74(this));
        if (eVar != null) {
            d64Var = new d64(this, (byte) 2);
            i = -1;
            k74Var = k74Var2;
            z9 = z7;
            context2 = context;
            krdVar2 = krdVar;
            bb5Var = bb5Var2;
            arrayList = arrayList2;
            ea5Var = ea5Var2;
            u74Var = u74Var3;
            i2 = i4;
            z8 = z;
        } else {
            d64Var = null;
            z8 = z;
            i = -1;
            k74Var = k74Var2;
            z9 = z7;
            context2 = context;
            krdVar2 = krdVar;
            bb5Var = bb5Var2;
            arrayList = arrayList2;
            ea5Var = ea5Var2;
            u74Var = u74Var3;
            i2 = i4;
        }
        p74 p74Var = new p74(this, context2, krdVar2, z8, d64Var, z9);
        this.M = p74Var;
        if (z4) {
            l64 l64Var = new l64(this, context2);
            this.c0 = l64Var;
            k74Var.addView(l64Var, new FrameLayout.LayoutParams(i, an.i1() + M));
            l64Var.d.setOnFocusChangeListener(new m64(this));
            tx4 tx4Var = new tx4(context2, krdVar2);
            this.b0 = tx4Var;
            tx4Var.setVisibility(8);
            tx4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final j94 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    x84 x84Var;
                    byte b = r2;
                    j94 j94Var = this.b;
                    switch (b) {
                        case 0:
                            j84 j84Var = j94Var.W;
                            e84 e84Var = j84Var.c;
                            int childCount = e84Var.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                ((sx4) e84Var.getChildAt(i6)).a(false, true);
                            }
                            j84Var.d = 0L;
                            j84Var.J.b.a(false, true);
                            j84Var.f();
                            return;
                        case 1:
                            e94 e94Var = j94Var.D0;
                            e84 e84Var2 = e94Var.c;
                            int childCount2 = e84Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((sx4) e84Var2.getChildAt(i7)).a(false, true);
                            }
                            e94Var.d = 0L;
                            e94Var.U.a.a(false, true);
                            e94Var.f();
                            return;
                        case 2:
                            k84 k84Var = j94Var.x1;
                            if (k84Var != null) {
                                k84Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = j94Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                x84Var = j94Var.c0;
                            } else if (currentItem == 1) {
                                x84Var = j94Var.s0;
                            } else {
                                x84Var = j94Var.K0;
                            }
                            if (x84Var != null) {
                                v84 v84Var = x84Var.d;
                                v84Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                v84Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                v84Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            k74Var.addView(tx4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(x(i5)) >= 255) {
            qsd.h(i5, krdVar2, p74Var);
        }
        u74Var.G(true);
        p74Var.p(getEmojipacks());
        k74Var.addView(p74Var, tzg.c(36.0f, i));
        View view = new View(context2);
        this.S = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i6 = ord.wf;
        qsd.h(i6, krdVar2, view);
        u74 u74Var4 = u74Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, an.i1(), 51);
        layoutParams.topMargin = an.M(36.0f);
        k74Var.addView(view, layoutParams);
        rx4 rx4Var = new rx4(context2, krdVar2);
        this.P = rx4Var;
        pga pgaVar = new pga(context2, krdVar2, (byte) 16);
        this.O = pgaVar;
        pgaVar.setVisibility(8);
        pgaVar.addView(rx4Var, tzg.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        k74Var.addView(pgaVar, tzg.e(i, -2, 80));
        if (z2) {
            sca scaVar = sca.b;
            if (z3) {
                n64 n64Var = new n64(this, context2);
                this.k0 = n64Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = n64Var;
                arrayList.add(obj2);
                o64 o64Var = new o64(this, context2);
                this.l0 = o64Var;
                ea5Var.b(o64Var);
                o64Var.setClipToPadding(false);
                p84 p84Var = new p84(this);
                this.m0 = p84Var;
                o64Var.setLayoutManager(p84Var);
                o64Var.i(new p64(this));
                o64Var.setPadding(0, M, 0, an.M(44.0f) + this.s2);
                ((g5b) o64Var.getItemAnimator()).m = false;
                o84 o84Var = new o84(this, context2, true, Integer.MAX_VALUE);
                this.r0 = o84Var;
                o64Var.setAdapter(o84Var);
                this.n0 = new o84(this, context2, false, 0);
                o64Var.setOnScrollListener(new i94(this, 2));
                o64Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final j94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        j94 j94Var = this.b;
                        switch (b) {
                            case 0:
                                h13 e = h13.e();
                                w74 w74Var2 = j94Var.T;
                                j94Var.getMeasuredHeight();
                                return e.i(motionEvent, w74Var2, null, j94Var.j2, krdVar2);
                            case 1:
                                return h13.e().i(motionEvent, j94Var.l0, j94Var.q0, j94Var.j2, krdVar2);
                            default:
                                h13 e2 = h13.e();
                                t64 t64Var = j94Var.H0;
                                j94Var.getMeasuredHeight();
                                return e2.i(motionEvent, t64Var, j94Var.E0, j94Var.j2, krdVar2);
                        }
                    }
                });
                ?? r12 = new co9(this) {
                    public final j94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void e(int i7, View view2) {
                        int i8;
                        String str;
                        byte b = r2;
                        j94 j94Var = this.b;
                        switch (b) {
                            case 0:
                                o64 o64Var2 = j94Var.l0;
                                o84 o84Var2 = j94Var.n0;
                                o84 o84Var3 = j94Var.r0;
                                if (j94Var.x1 != null) {
                                    o84Var3.getClass();
                                    ArrayList arrayList3 = o84Var3.y;
                                    if (o64Var2.getAdapter() == o84Var3) {
                                        if (i7 >= 0) {
                                            int i9 = o84Var3.L;
                                            if (i7 < i9) {
                                                j94Var.x1.u(view2, j94Var.m1.get(i7), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i9 > 0) {
                                                i8 = (i7 - i9) - 1;
                                            } else {
                                                i8 = i7;
                                            }
                                            if (i8 >= 0 && i8 < arrayList3.size()) {
                                                j94Var.x1.u(view2, arrayList3.get(i8), null, o84Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (o64Var2.getAdapter() == o84Var2 && i7 >= 0 && i7 < o84Var2.y.size()) {
                                        j94Var.x1.u(view2, o84Var2.y.get(i7), o84Var2.x, o84Var2.n, true, 0, 0);
                                        j94Var.W();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                to9 adapter = j94Var.H0.getAdapter();
                                e94 e94Var = j94Var.D0;
                                if (adapter == e94Var) {
                                    str = e94Var.R;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof fmb) {
                                    fmb fmbVar = (fmb) view2;
                                    if (fmbVar.getSticker() != null && vh7.i4(fmbVar.getSticker()) && !mfe.h(k5.a(j94Var.g1).a).p()) {
                                        h13.e().n(fmbVar);
                                        return;
                                    }
                                    h13.e().k();
                                    if (!fmbVar.r) {
                                        fmbVar.r = true;
                                        fmbVar.n = 0.5f;
                                        fmbVar.y = 0L;
                                        emb embVar = fmbVar.a;
                                        embVar.setAlpha(0.5f * fmbVar.L);
                                        embVar.invalidate();
                                        fmbVar.s = System.currentTimeMillis();
                                        fmbVar.invalidate();
                                        j94Var.x1.x(fmbVar, fmbVar.getSticker(), str2, fmbVar.getParentObject(), fmbVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.q0 = r12;
                o64Var.setOnItemClickListener((co9) r12);
                n64Var.addView(o64Var, tzg.c(-1.0f, -1));
                q64 q64Var = new q64(this, context2);
                this.s0 = q64Var;
                n64Var.addView(q64Var, new FrameLayout.LayoutParams(-1, an.i1() + M));
                s74 s74Var = new s74(this, context2, krdVar2);
                this.t0 = s74Var;
                s74Var.setType(scaVar);
                s74Var.setUnderlineHeight(an.i1());
                s74Var.setIndicatorColor(x(i2));
                s74Var.setUnderlineColor(x(i6));
                qsd.h(i5, krdVar2, s74Var);
                V();
                s74Var.setDelegate(new e64(this, (byte) 2));
                o84Var.F("", "", true, true, true);
            }
            r64 r64Var = new r64(this, context2, z5);
            this.B0 = r64Var;
            q57.e0(i3).E(0);
            q57.e0(i3).A();
            t64 t64Var = new t64(this, context2);
            this.H0 = t64Var;
            ea5Var.b(t64Var);
            u64 u64Var = new u64(this);
            this.I0 = u64Var;
            t64Var.setLayoutManager(u64Var);
            u64Var.O = new v64(this);
            t64Var.setPadding(0, an.M(36.0f), 0, an.M(44.0f));
            t64Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = r64Var;
            arrayList.add(obj3);
            this.D0 = new e94(this, context2);
            b94 b94Var = new b94(this, context2);
            this.C0 = b94Var;
            t64Var.setAdapter(b94Var);
            t64Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final j94 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    j94 j94Var = this.b;
                    switch (b) {
                        case 0:
                            h13 e = h13.e();
                            w74 w74Var2 = j94Var.T;
                            j94Var.getMeasuredHeight();
                            return e.i(motionEvent, w74Var2, null, j94Var.j2, krdVar2);
                        case 1:
                            return h13.e().i(motionEvent, j94Var.l0, j94Var.q0, j94Var.j2, krdVar2);
                        default:
                            h13 e2 = h13.e();
                            t64 t64Var2 = j94Var.H0;
                            j94Var.getMeasuredHeight();
                            return e2.i(motionEvent, t64Var2, j94Var.E0, j94Var.j2, krdVar2);
                    }
                }
            });
            ?? r4 = new co9(this) {
                public final j94 b;

                {
                    this.b = this;
                }

                @Override
                public final void e(int i7, View view2) {
                    int i8;
                    String str;
                    byte b = r2;
                    j94 j94Var = this.b;
                    switch (b) {
                        case 0:
                            o64 o64Var2 = j94Var.l0;
                            o84 o84Var2 = j94Var.n0;
                            o84 o84Var3 = j94Var.r0;
                            if (j94Var.x1 != null) {
                                o84Var3.getClass();
                                ArrayList arrayList3 = o84Var3.y;
                                if (o64Var2.getAdapter() == o84Var3) {
                                    if (i7 >= 0) {
                                        int i9 = o84Var3.L;
                                        if (i7 < i9) {
                                            j94Var.x1.u(view2, j94Var.m1.get(i7), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i9 > 0) {
                                            i8 = (i7 - i9) - 1;
                                        } else {
                                            i8 = i7;
                                        }
                                        if (i8 >= 0 && i8 < arrayList3.size()) {
                                            j94Var.x1.u(view2, arrayList3.get(i8), null, o84Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (o64Var2.getAdapter() == o84Var2 && i7 >= 0 && i7 < o84Var2.y.size()) {
                                    j94Var.x1.u(view2, o84Var2.y.get(i7), o84Var2.x, o84Var2.n, true, 0, 0);
                                    j94Var.W();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            to9 adapter = j94Var.H0.getAdapter();
                            e94 e94Var = j94Var.D0;
                            if (adapter == e94Var) {
                                str = e94Var.R;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof fmb) {
                                fmb fmbVar = (fmb) view2;
                                if (fmbVar.getSticker() != null && vh7.i4(fmbVar.getSticker()) && !mfe.h(k5.a(j94Var.g1).a).p()) {
                                    h13.e().n(fmbVar);
                                    return;
                                }
                                h13.e().k();
                                if (!fmbVar.r) {
                                    fmbVar.r = true;
                                    fmbVar.n = 0.5f;
                                    fmbVar.y = 0L;
                                    emb embVar = fmbVar.a;
                                    embVar.setAlpha(0.5f * fmbVar.L);
                                    embVar.invalidate();
                                    fmbVar.s = System.currentTimeMillis();
                                    fmbVar.invalidate();
                                    j94Var.x1.x(fmbVar, fmbVar.getSticker(), str2, fmbVar.getParentObject(), fmbVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.E0 = r4;
            t64Var.setOnItemClickListener((co9) r4);
            qsd.l(t64Var, 21, i5, krdVar2);
            r64Var.addView(t64Var);
            this.e0 = new j97(t64Var, u64Var);
            w64 w64Var = new w64(this, context2);
            this.K0 = w64Var;
            r64Var.addView(w64Var, new FrameLayout.LayoutParams(-1, an.i1() + M));
            tx4 tx4Var2 = new tx4(context2, krdVar2);
            this.L0 = tx4Var2;
            tx4Var2.setVisibility(8);
            tx4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final j94 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    x84 x84Var;
                    byte b = r2;
                    j94 j94Var = this.b;
                    switch (b) {
                        case 0:
                            j84 j84Var = j94Var.W;
                            e84 e84Var = j84Var.c;
                            int childCount = e84Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((sx4) e84Var.getChildAt(i62)).a(false, true);
                            }
                            j84Var.d = 0L;
                            j84Var.J.b.a(false, true);
                            j84Var.f();
                            return;
                        case 1:
                            e94 e94Var = j94Var.D0;
                            e84 e84Var2 = e94Var.c;
                            int childCount2 = e84Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((sx4) e84Var2.getChildAt(i7)).a(false, true);
                            }
                            e94Var.d = 0L;
                            e94Var.U.a.a(false, true);
                            e94Var.f();
                            return;
                        case 2:
                            k84 k84Var = j94Var.x1;
                            if (k84Var != null) {
                                k84Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = j94Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                x84Var = j94Var.c0;
                            } else if (currentItem == 1) {
                                x84Var = j94Var.s0;
                            } else {
                                x84Var = j94Var.K0;
                            }
                            if (x84Var != null) {
                                v84 v84Var = x84Var.d;
                                v84Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                v84Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                v84Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            r64Var.addView(tx4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            x64 x64Var = new x64(this, context2, krdVar2, eVar, z10);
            this.F0 = x64Var;
            x64Var.setDragEnabled(true);
            x64Var.setWillNotDraw(false);
            x64Var.setType(scaVar);
            x64Var.setUnderlineHeight(t64Var.canScrollVertically(-1) ? an.i1() : 0);
            x64Var.setIndicatorColor(x(i2));
            x64Var.setUnderlineColor(x(i6));
            if (viewGroup != null && z10) {
                y64 y64Var = new y64(this, context2);
                this.G0 = y64Var;
                y64Var.addView(x64Var, tzg.e(-1, 36, 51));
                viewGroup.addView(y64Var, tzg.c(-2.0f, -1));
            } else {
                r64Var.addView(x64Var, tzg.e(-1, 36, 51));
            }
            X(true);
            x64Var.setDelegate(new e64(this, (byte) 4));
            t64Var.setOnScrollListener(new i94(this, 0));
            rx4 rx4Var2 = new rx4(context2, krdVar2);
            this.R = rx4Var2;
            pga pgaVar2 = new pga(context2, krdVar2, (byte) 16);
            this.Q = pgaVar2;
            pgaVar2.setVisibility(8);
            pgaVar2.addView(rx4Var2, tzg.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            r64Var.addView(pgaVar2, tzg.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        z64 z64Var = new z64(this, context2);
        this.h = z64Var;
        z64Var.b(new x95(ea5Var, z64Var));
        z64Var.setOverScrollMode(2);
        d84 d84Var = new d84(this);
        this.P0 = d84Var;
        z64Var.setAdapter(d84Var);
        a74 a74Var = new a74(this, context2);
        this.y = a74Var;
        a74Var.setHapticFeedbackEnabled(true);
        a74Var.setImageResource(2131232771);
        int t = z7 ? t(0.6f) : x(ord.Df);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        a74Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        a74Var.setScaleType(scaleType);
        a74Var.setContentDescription(qo6.M0(2131754916, null));
        a74Var.setFocusable(true);
        a74Var.setOnClickListener(new Object());
        m6h.a(a74Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (an.i1() / an.p) + 40.0f));
        } else {
            addView(frameLayout, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, an.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, tzg.e(-1, 48, 80));
            frameLayout3.addView(a74Var, tzg.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.H = imageView;
                imageView.setImageResource(2131232774);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(ord.Df), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(qo6.M0(2131745051, null));
                m6h.a(imageView);
                frameLayout3.addView(imageView, tzg.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final j94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        x84 x84Var;
                        byte b = r2;
                        j94 j94Var = this.b;
                        switch (b) {
                            case 0:
                                j84 j84Var = j94Var.W;
                                e84 e84Var = j84Var.c;
                                int childCount = e84Var.getChildCount();
                                for (int i62 = 0; i62 < childCount; i62++) {
                                    ((sx4) e84Var.getChildAt(i62)).a(false, true);
                                }
                                j84Var.d = 0L;
                                j84Var.J.b.a(false, true);
                                j84Var.f();
                                return;
                            case 1:
                                e94 e94Var = j94Var.D0;
                                e84 e84Var2 = e94Var.c;
                                int childCount2 = e84Var2.getChildCount();
                                for (int i7 = 0; i7 < childCount2; i7++) {
                                    ((sx4) e84Var2.getChildAt(i7)).a(false, true);
                                }
                                e94Var.d = 0L;
                                e94Var.U.a.a(false, true);
                                e94Var.f();
                                return;
                            case 2:
                                k84 k84Var = j94Var.x1;
                                if (k84Var != null) {
                                    k84Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = j94Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    x84Var = j94Var.c0;
                                } else if (currentItem == 1) {
                                    x84Var = j94Var.s0;
                                } else {
                                    x84Var = j94Var.K0;
                                }
                                if (x84Var != null) {
                                    v84 v84Var = x84Var.d;
                                    v84Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    v84Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    v84Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            lb8 lb8Var = new lb8(context2, krdVar2);
            this.x = lb8Var;
            lb8Var.setViewPager(z64Var);
            lb8Var.setShouldExpand(false);
            lb8Var.setIndicatorHeight(an.M(3.0f));
            lb8Var.setIndicatorColor(gr2.p(x(ord.Af), 20));
            lb8Var.setUnderlineHeight(0);
            lb8Var.setTabPaddingLeftRight(an.M(11.0f));
            lb8Var.setPadding(an.M(4.0f), an.M(11.0f), an.M(4.0f), an.M(11.0f));
            frameLayout3.addView(lb8Var, tzg.e(-2, 48, 81));
            lb8Var.setOnPageChangeListener(new c74(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.I = imageView2;
            imageView2.setImageResource(2131232773);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(ord.Df), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(qo6.M0(2131745398, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, tzg.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final j94 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    x84 x84Var;
                    byte b = r2;
                    j94 j94Var = this.b;
                    switch (b) {
                        case 0:
                            j84 j84Var = j94Var.W;
                            e84 e84Var = j84Var.c;
                            int childCount = e84Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((sx4) e84Var.getChildAt(i62)).a(false, true);
                            }
                            j84Var.d = 0L;
                            j84Var.J.b.a(false, true);
                            j84Var.f();
                            return;
                        case 1:
                            e94 e94Var = j94Var.D0;
                            e84 e84Var2 = e94Var.c;
                            int childCount2 = e84Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((sx4) e84Var2.getChildAt(i7)).a(false, true);
                            }
                            e94Var.d = 0L;
                            e94Var.U.a.a(false, true);
                            e94Var.f();
                            return;
                        case 2:
                            k84 k84Var = j94Var.x1;
                            if (k84Var != null) {
                                k84Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = j94Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                x84Var = j94Var.c0;
                            } else if (currentItem == 1) {
                                x84Var = j94Var.s0;
                            } else {
                                x84Var = j94Var.K0;
                            }
                            if (x84Var != null) {
                                v84 v84Var = x84Var.d;
                                v84Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                v84Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                v84Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, tzg.d(56, 48.0f, (qo6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            e4a g0 = ord.g0(an.M(56.0f), x(i5), x(i5));
            m6h.a(a74Var);
            a74Var.setPadding(0, 0, an.M(2.0f), 0);
            a74Var.setBackground(g0);
            a74Var.setContentDescription(qo6.M0(2131754916, null));
            a74Var.setFocusable(true);
            frameLayout3.addView(a74Var, tzg.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(z64Var, 0, tzg.e(-1, -1, 51));
        ac acVar = new ac(context2, (byte) 18);
        this.R0 = acVar;
        int M2 = an.M(6.0f);
        int i7 = ord.bg;
        ShapeDrawable Z = ord.Z(M2, x(i7));
        msd M3 = qsd.M(i7);
        acVar.setBackground(Z);
        qsd.j(acVar, Z, M3, null, krdVar2);
        qsd.X(acVar, ord.ag, krdVar2);
        acVar.setPadding(an.M(12.0f), an.M(7.0f), an.M(12.0f), an.M(7.0f));
        acVar.setGravity(16);
        acVar.setTextSize(1, 14.0f);
        acVar.setVisibility(4);
        addView(acVar, tzg.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.G1 = an.M(an.S1() ? 40.0f : 32.0f);
        Field field = a44.f;
        a44 a44Var = new a44(new z34(context2, krdVar2));
        Field field2 = a44.f;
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
            a44.f = field2;
        }
        if (field2 != null) {
            try {
                a44Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(a44Var);
                a44.f.set(a44Var, a44.g);
            } catch (Exception unused3) {
                a44Var.a = null;
            }
        }
        this.F1 = a44Var;
        a44Var.c.setOnSelectionUpdateListener(new hc2(this, (byte) 24));
        this.E1 = kq7.f1().getInt("selected_page", 0);
        HashMap hashMap = p24.h;
        if (!p24.k) {
            p24.k = true;
            SharedPreferences f1 = kq7.f1();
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
                    f1.edit().remove("emojis").commit();
                    p24.s();
                } else {
                    String string2 = f1.getString("emojis2", "");
                    if (string2 != null && string2.length() > 0) {
                        for (String str : string2.split(",")) {
                            String[] split3 = str.split("=");
                            hashMap.put(split3[0], Utilities.z(split3[1]));
                        }
                    }
                }
                if (hashMap.isEmpty() && !f1.getBoolean("filled_default", false)) {
                    int i12 = 0;
                    while (true) {
                        String[] strArr2 = p24.o;
                        if (i12 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i12], Integer.valueOf(strArr2.length - i12));
                        i12++;
                    }
                    f1.edit().putBoolean("filled_default", true).commit();
                    p24.s();
                }
                p24.t();
            } catch (Exception e) {
                mk4.g(e, true);
            }
            try {
                String string3 = f1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        p24.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z11 = true;
                mk4.g(e2, true);
                u74Var2 = u74Var4;
            }
        }
        u74Var2 = u74Var4;
        z11 = true;
        u74Var2.F(false);
        G(z11, z2, z3, false);
        if (Build.VERSION.SDK_INT >= 31) {
            kx3 kx3Var = new kx3(false);
            this.m2 = kx3Var;
            ea5Var.a(kx3Var);
            fb5 fb5Var = new fb5(null);
            fb5Var.f = bb5Var;
            fb5Var.d = kx3Var;
            fb5Var.e = -2;
            go0Var = new go0(fb5Var, fb5Var, fb5Var);
            go0Var.k = true;
            int M4 = an.M(il6.e(262144) ? 8.0f : 48.0f);
            go0Var.d = M4;
            go0Var.e = M4;
            go0Var.j = ea5Var;
        } else {
            bb5 bb5Var3 = bb5Var;
            go0Var = new go0(bb5Var3, bb5Var3, bb5Var3);
            go0Var.j = ea5Var;
            this.m2 = null;
        }
        this.n2 = new sd0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(go0Var);
        ea5Var.i(this);
        ea5Var.a = new e64(this, (byte) 0);
    }

    public static String a(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (aw2.c(str) != null) {
            if (aw2.c(str) == null) {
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
        if (p24.b(str)) {
            str = sw2.n(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = sw2.n(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = sw2.n(3, 0, str);
        } else {
            str3 = null;
        }
        String i = w50.i(str, str2);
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
        w84 w84Var;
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
        z64 z64Var = this.h;
        if (i != 0 && !z && this.e.size() != 1) {
            int i2 = this.E1;
            if (i2 == 1) {
                J(false, false);
                if (!this.y0 && !this.z0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                O(z3, false);
                if (z64Var.getCurrentItem() != 2) {
                    z64Var.x(2, false);
                }
                x64 x64Var = this.F0;
                if (x64Var != null) {
                    this.W0 = true;
                    int i3 = this.K1;
                    if (i3 >= 0) {
                        x64Var.m(i3);
                    } else {
                        int i4 = this.J1;
                        if (i4 >= 0) {
                            x64Var.m(i4);
                        } else {
                            x64Var.m(this.I1);
                        }
                    }
                    this.W0 = false;
                    this.I0.g1(0, 0);
                }
            } else if (i2 == 2) {
                J(false, false);
                O(false, false);
                if (z64Var.getCurrentItem() != 1) {
                    z64Var.x(1, false);
                }
                s74 s74Var = this.t0;
                if (s74Var != null) {
                    s74Var.m(0);
                }
                q64 q64Var = this.s0;
                if (q64Var != null && (w84Var = q64Var.r) != null) {
                    w84Var.R1(null);
                }
            }
        } else {
            J(true, false);
            O(false, false);
            if (z64Var.getCurrentItem() != 0) {
                z64Var.x(0, !z);
            }
            if (z2) {
                an.i3(new d64(this, (byte) 3), 350L);
            }
        }
        K(true);
    }

    public final void B() {
        b94 b94Var = this.C0;
        if (b94Var != null) {
            b94Var.f();
        }
        e94 e94Var = this.D0;
        if (e94Var != null) {
            e94Var.f();
        }
        if (h13.e().E) {
            h13.e().b();
        }
        h13.e().k();
    }

    public final void C(int i) {
        k84 k84Var = this.x1;
        if ((k84Var != null && k84Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView w = w(i);
        this.U0[i] = 0;
        w.setTranslationY(0.0f);
    }

    public final void D(int i, int i2) {
        l74 l74Var = this.U;
        View m = l74Var.m(i);
        int K0 = l74Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > l74Var.J * 9.0f) || !pxa.c()) {
            if (l74Var.K0() < i) {
                i3 = 0;
            }
            j97 j97Var = this.f0;
            j97Var.b = i3;
            j97Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        a34 a34Var = new a34((byte) 1, this.T.getContext(), this);
        a34Var.a = i;
        a34Var.p = i2;
        l74Var.v0(a34Var);
    }

    public final void E(int i, int i2) {
        u64 u64Var = this.I0;
        View m = u64Var.m(i);
        int K0 = u64Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (u64Var.K0() < i) {
                i3 = 0;
            }
            j97 j97Var = this.e0;
            j97Var.b = i3;
            j97Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        this.H0.E0(i);
    }

    public final void F(s84 s84Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        k84 k84Var;
        x51 x51Var;
        if (s84Var != null) {
            if (s84Var.getSpan() != null) {
                if (this.x1 != null) {
                    long j = s84Var.getSpan().documentId;
                    TLRPC.Document document = s84Var.getSpan().document;
                    x74 x74Var = s84Var.e;
                    if (x74Var != null && x74Var.i) {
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
                            x74 x74Var2 = (x74) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = x74Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) x74Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) x74Var2.c.get(i2);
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
                        document = pn.e(i3, j);
                    }
                    if (document != null) {
                        str4 = vh7.V(document);
                    } else {
                        str4 = null;
                    }
                    if (!vh7.y3(document) && !mfe.h(i3).p() && (((k84Var = this.x1) == null || !k84Var.h()) && !this.Y0 && !z)) {
                        K(false);
                        e eVar = this.c2;
                        if (eVar != null) {
                            x51Var = x51.b0(eVar);
                        } else {
                            x51Var = new x51(this.r, this.d2);
                        }
                        if (!this.k2 && eVar != null) {
                            x51Var.K(2131624202, an.X2(qo6.M0(2131743312, null)), qo6.M0(2131747382, null), new d64(this, (byte) 5)).j();
                        } else {
                            x51Var.r(document, an.X2(qo6.M0(2131743313, null)), qo6.M0(2131746599, null), new d64(this, (byte) 4)).j();
                        }
                        this.k2 = !this.k2;
                        return;
                    }
                    this.F2 = SystemClock.elapsedRealtime();
                    K(true);
                    d("animated_" + j);
                    this.x1.w(j, document, str4, s84Var.b);
                    return;
                }
                return;
            }
            this.F2 = SystemClock.elapsedRealtime();
            K(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) s84Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!s84Var.b && (str3 = (String) p24.j.get(str2)) != null) {
                    str2 = a(str2, str3);
                }
                d(str2);
                k84 k84Var2 = this.x1;
                if (k84Var2 != null) {
                    k84Var2.m(p24.c(str2));
                    return;
                }
                return;
            }
            k84 k84Var3 = this.x1;
            if (k84Var3 != null) {
                k84Var3.m(p24.c(str));
            }
        }
    }

    public final void G(boolean z, boolean z2, boolean z3, boolean z4) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        boolean z5 = false;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.d;
            if (i >= arrayList2.size()) {
                break;
            }
            if (((f94) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((f94) arrayList2.get(i));
            }
            if (((f94) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((f94) arrayList2.get(i));
            }
            if (((f94) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((f94) arrayList2.get(i));
            }
            i++;
        }
        lb8 lb8Var = this.x;
        if (lb8Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            an.Y3(lb8Var, z5, 1.0f, true, z4);
        }
        z64 z64Var = this.h;
        if (z64Var != null) {
            z64Var.setAdapter(null);
            z64Var.setAdapter(this.P0);
            if (lb8Var != null) {
                lb8Var.setViewPager(z64Var);
            }
        }
    }

    public final void H(final rx4 rx4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        e94 e94Var;
        j84 j84Var;
        if (stickerSet != null) {
            if (!z || (j84Var = this.W) == null || j84Var.d == stickerSet.id) {
                if (!z && (e94Var = this.D0) != null && e94Var.d != stickerSet.id) {
                    return;
                }
                final boolean E0 = q57.e0(this.g1).E0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (E0) {
                    if (z3) {
                        G = qo6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = qo6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = qo6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = qo6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = qo6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = qo6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                rx4Var.i(G, z2, true);
                rx4Var.p0.a(!E0, z2);
                rx4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        j94 j94Var = j94.this;
                        q57 e0 = q57.e0(j94Var.g1);
                        Context context = j94Var.getContext();
                        if (E0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = j94Var.c2;
                        FrameLayout frameLayout = j94Var.s;
                        rx4 rx4Var2 = rx4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        e0.k2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new roa(j94Var, rx4Var2, tLObject2, stickerSet2, document2, z6), false);
                        j94Var.H(rx4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void I(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        lb8 lb8Var = this.x;
        if (lb8Var != null) {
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
            LinearLayout linearLayout = lb8Var.d;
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
                z64 z64Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && z64Var.getCurrentItem() != 0) {
                        J(true, true);
                        O(false, true);
                        z64Var.x(0, false);
                    }
                } else if (i2 != 0 && z64Var.getCurrentItem() != 1) {
                    J(false, true);
                    O(false, true);
                    z64Var.x(1, false);
                }
            }
        }
    }

    public final void J(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        a74 a74Var = this.y;
        Object tag = a74Var.getTag();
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
            a74Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    a74Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.J = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a74Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(a74Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(a74Var, View.SCALE_Y, f5));
                this.J.setDuration(200L);
                this.J.setInterpolator(d93.g);
                this.J.addListener(new h74(this, z, (byte) 0));
                this.J.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            a74Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            a74Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            a74Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            a74Var.setVisibility(i);
        }
    }

    public final void K(boolean z) {
        Integer num;
        this.L = 0.0f;
        k84 k84Var = this.x1;
        if (k84Var != null && k84Var.z()) {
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

    public final void L(boolean z, boolean z2) {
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
            this.d0.setInterpolator(d93.g);
            this.d0.addListener(new qi2(this, (byte) 22));
            this.d0.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        view.setAlpha(f);
    }

    public final void M(boolean z) {
        for (int i = 0; i < 3; i++) {
            rh5 u = u(i);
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

    public final void N(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Chat O0 = kq7.w1(this.g1).O0(Long.valueOf(this.y1));
        if (O0 != null) {
            ac acVar = this.R0;
            if (z) {
                if (!yg2.N(O0) && (tL_chatBannedRights = O0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.c2;
                    if (!(eVar instanceof rx1) || !((rx1) eVar).c5()) {
                        if (z2) {
                            acVar.setText(qo6.M0(2131749205, null));
                        } else if (z3) {
                            acVar.setText(qo6.M0(2131749204, null));
                        } else {
                            acVar.setText(qo6.M0(2131749198, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = O0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (an.F1(tL_chatBannedRights2)) {
                        if (z2) {
                            acVar.setText(qo6.M0(2131753896, null));
                        } else if (z3) {
                            acVar.setText(qo6.M0(2131753922, null));
                        } else {
                            acVar.setText(qo6.M0(2131753887, null));
                        }
                    } else {
                        if (z2) {
                            acVar.setText(qo6.a0("AttachPlainRestricted", null, 2131753897, qo6.v(O0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = O0.banned_rights;
                        if (z3) {
                            acVar.setText(qo6.a0("AttachGifRestricted", null, 2131753923, qo6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            acVar.setText(qo6.a0("AttachStickersRestricted", null, 2131753888, qo6.v(tL_chatBannedRights3.until_date)));
                        }
                    }
                }
                acVar.setVisibility(0);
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
                f = acVar.getAlpha();
            } else {
                f = 1.0f;
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(acVar, View.ALPHA, f, f3);
            if (z) {
                translationY = an.M(12.0f);
            } else {
                translationY = acVar.getTranslationY();
                f2 = an.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(acVar, View.TRANSLATION_Y, translationY, f2));
            j64 j64Var = this.S2;
            if (j64Var != null) {
                an.r(j64Var);
            }
            if (z) {
                j64 j64Var2 = new j64(this, z2, z3, (byte) 0);
                this.S2 = j64Var2;
                an.i3(j64Var2, 3500L);
            }
            this.R2.setDuration(320L);
            this.R2.setInterpolator(d93.h);
            this.R2.start();
        }
    }

    public final void O(boolean z, boolean z2) {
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
                this.K.setInterpolator(d93.g);
                this.K.addListener(new h74(this, z, (byte) 1));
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

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            w64 w64Var = this.K0;
            w64Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            w64Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            tx4 tx4Var = this.L0;
            tx4Var.setAlpha(f4);
            tx4Var.setTranslationY((-an.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            tx4Var.setVisibility(i5);
            pga pgaVar = this.Q;
            pgaVar.setAlpha(f4);
            pgaVar.setTranslationY(an.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            pgaVar.setVisibility(i6);
            R();
            this.B0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            l64 l64Var = this.c0;
            l64Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            l64Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            tx4 tx4Var2 = this.b0;
            tx4Var2.setAlpha(f6);
            tx4Var2.setTranslationY((-an.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            tx4Var2.setVisibility(i3);
            pga pgaVar2 = this.O;
            pgaVar2.setAlpha(f6);
            pgaVar2.setTranslationY(an.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            pgaVar2.setVisibility(i6);
            R();
            this.N.invalidate();
        }
    }

    public final void Q(boolean z) {
        o64 o64Var = this.l0;
        if (o64Var != null) {
            int childCount = o64Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = o64Var.getChildAt(i);
                if (childAt instanceof l13) {
                    ImageReceiver photoImage = ((l13) childAt).getPhotoImage();
                    if (z) {
                        photoImage.x0 = true;
                        photoImage.v0(false);
                    } else {
                        photoImage.x0 = false;
                        photoImage.w0();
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
            if ((!an.E && ((eVar = this.c2) == null || !eVar.isInBubbleMode())) || this.Z0) {
                M = view.getHeight();
            } else {
                M = an.M(1.0f);
            }
            float f2 = f - M;
            int i = (this.t2 > 0.0f ? 1 : (this.t2 == 0.0f ? 0 : -1));
            FrameLayout frameLayout = this.n;
            if (i >= 0) {
                f2 += getMeasuredHeight() - this.t2;
            } else if (frameLayout.getTop() - f2 < 0.0f || !this.z2) {
                f2 = 0.0f;
            }
            float Y1 = (-f2) + an.Y1(this.G2.e, an.M(50.0f), -this.s2);
            frameLayout.setTranslationY(Y1);
            if (this.h0) {
                this.r.setTranslationY(Y1);
            }
        }
    }

    public final void S() {
        x84 x84Var;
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
        r54 r54Var;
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
        } else if (!an.E && !this.R1) {
            int i = ord.tf;
            setBackgroundColor(x(i));
            if (this.h0) {
                view.setBackgroundColor(x(i));
            }
        } else {
            Drawable background = getBackground();
            int x16 = x(ord.tf);
            if (background != null && (background != this.I2 || x16 != this.J2)) {
                this.I2 = background;
                this.J2 = x16;
                background.setColorFilter(new PorterDuffColorFilter(x16, PorterDuff.Mode.MULTIPLY));
            }
        }
        p74 p74Var = this.M;
        if (p74Var != null) {
            if (this.y0) {
                p74Var.setBackgroundColor(x(ord.tf));
                this.S.setBackgroundColor(x(ord.wf));
            } else {
                p74Var.setBackground(null);
            }
        }
        a44 a44Var = this.F1;
        if (a44Var != null) {
            a44Var.c.a();
        }
        int i2 = 0;
        while (true) {
            x84Var = this.c0;
            z = this.l2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                x84Var = this.K0;
            } else if (i2 != 1) {
                x84Var = this.s0;
            }
            if (x84Var != null) {
                v84 v84Var = x84Var.d;
                FrameLayout frameLayout = x84Var.n;
                boolean z4 = this.y0;
                View view2 = x84Var.f;
                if (z4) {
                    view2.setBackgroundColor(x(ord.tf));
                } else {
                    view2.setBackground(null);
                }
                x84Var.e.setBackgroundColor(x(ord.wf));
                bea beaVar = x84Var.c;
                if (z) {
                    x12 = t(0.4f);
                } else {
                    x12 = x(ord.vf);
                }
                beaVar.a(x12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    x13 = t(0.06f);
                } else {
                    x13 = x(ord.uf);
                }
                ord.B1(x13, background2);
                frameLayout.invalidate();
                if (z) {
                    x14 = t(0.45f);
                } else {
                    x14 = x(ord.vf);
                }
                v84Var.setHintTextColor(x14);
                if (z) {
                    x15 = t(0.8f);
                } else {
                    x15 = x(ord.A6);
                }
                v84Var.setTextColor(x15);
            }
            i2++;
        }
        Paint paint = this.w1;
        if (paint != null) {
            paint.setColor(x(ord.Mf));
        }
        w74 w74Var = this.T;
        if (w74Var != null) {
            w74Var.setGlowColor(x(ord.tf));
        }
        t64 t64Var = this.H0;
        if (t64Var != null) {
            t64Var.setGlowColor(x(ord.tf));
        }
        x64 x64Var = this.F0;
        if (x64Var != null) {
            x64Var.setIndicatorColor(x(ord.Cf));
            x64Var.setUnderlineColor(x(ord.wf));
            if (this.y0) {
                x64Var.setBackgroundColor(x(ord.tf));
            } else {
                x64Var.setBackground(null);
            }
        }
        s74 s74Var = this.t0;
        if (s74Var != null) {
            s74Var.setIndicatorColor(x(ord.Cf));
            s74Var.setUnderlineColor(x(ord.wf));
            if (this.y0) {
                s74Var.setBackgroundColor(x(ord.tf));
            } else {
                s74Var.setBackground(null);
            }
        }
        if (z) {
            x = t(0.6f);
        } else {
            x = x(ord.Df);
        }
        if (x != this.K2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.K2 = x;
        a74 a74Var = this.y;
        if (a74Var != null) {
            if (z2) {
                a74Var.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
            }
            if (x84Var == null) {
                Drawable background3 = a74Var.getBackground();
                int i3 = ord.tf;
                ord.G1(background3, x(i3), false);
                ord.G1(a74Var.getBackground(), x(i3), true);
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
        ac acVar = this.R0;
        if (acVar != null) {
            if (acVar.getBackground() instanceof ShapeDrawable) {
                ((ShapeDrawable) acVar.getBackground()).getPaint().setColor(x(ord.bg));
                acVar.invalidate();
            }
            acVar.setTextColor(x(ord.ag));
        }
        o84 o84Var = this.n0;
        if (o84Var != null) {
            q84 q84Var = o84Var.e;
            int i4 = ord.xf;
            int x17 = x(i4);
            if (x17 != this.L2) {
                this.L2 = x17;
                q84Var.a.setColorFilter(new PorterDuffColorFilter(x17, PorterDuff.Mode.MULTIPLY));
            }
            q84Var.b.setTextColor(x(i4));
            q84Var.c.setProgressColor(x(ord.b6));
        }
        int x18 = x(ord.xi);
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
                x10 = x(ord.zf);
            }
            ord.D1(drawable, x10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                x11 = t(0.8f);
            } else {
                x11 = x(ord.Af);
            }
            ord.D1(drawable2, x11, true);
            i5++;
        }
        if (p74Var != null && (r54Var = p74Var.y) != null) {
            r54Var.d();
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
                x8 = x(ord.yf);
            }
            ord.D1(drawable3, x8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                x9 = t(0.8f);
            } else {
                x9 = x(ord.Af);
            }
            ord.D1(drawable4, x9, true);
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
                x6 = x(ord.yf);
            }
            ord.D1(drawable5, x6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                x7 = t(0.8f);
            } else {
                x7 = x(ord.Af);
            }
            ord.D1(drawable6, x7, true);
            i7++;
        }
        drd drdVar = this.e2;
        if (drdVar != null) {
            if (z) {
                x4 = t(0.4f);
            } else {
                x4 = x(ord.zf);
            }
            ord.D1(drdVar, x4, false);
            if (z) {
                x5 = t(0.8f);
            } else {
                x5 = x(ord.Af);
            }
            ord.D1(drdVar, x5, true);
        }
        drd drdVar2 = this.f2;
        if (drdVar2 != null) {
            if (z) {
                x2 = t(0.4f);
            } else {
                x2 = x(ord.Cf);
            }
            ord.D1(drdVar2, x2, false);
            if (z) {
                x3 = t(0.8f);
            } else {
                x3 = x(ord.Cf);
            }
            ord.D1(drdVar2, x3, true);
        }
    }

    public final void T() {
        w74 w74Var = this.T;
        if (w74Var != null) {
            for (int i = 0; i < w74Var.getChildCount(); i++) {
                View childAt = w74Var.getChildAt(i);
                if (childAt instanceof b84) {
                    ((b84) childAt).a(true);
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
                u74 u74Var = this.V;
                int i4 = u74Var.c;
                ArrayList arrayList = u74Var.y;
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
                        String[][] strArr = i44.e;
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
                        ArrayList<x74> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                x74 x74Var = (x74) this.u1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = x74Var.b.id;
                                    if (j == j2 && (!x74Var.g || (!x74Var.f && !this.t1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = i44.a;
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
        w84 w84Var;
        int i2;
        boolean z3;
        boolean z4;
        s74 s74Var = this.t0;
        int currentPosition = s74Var.getCurrentPosition();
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
        s74Var.d(false);
        this.v0 = -2;
        this.w0 = -2;
        this.x0 = -2;
        Drawable[] drawableArr = this.d1;
        if (!isEmpty) {
            this.v0 = 0;
            s74Var.b(0, drawableArr[0]).setContentDescription(qo6.M0(2131745928, null));
            i = 1;
        } else {
            i = 0;
        }
        this.w0 = i;
        s74Var.b(1, drawableArr[1]).setContentDescription(qo6.M0(2131750757, null));
        this.x0 = i + 1;
        Typeface typeface = an.a;
        int i4 = this.g1;
        ArrayList arrayList = kq7.w1(i4).D3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            l24 g = p24.g(str);
            if (g != null) {
                TLRPC.Document W = q57.e0(i4).W(str);
                String i6 = ayb.i(i5 + 3, "tab");
                int i7 = s74Var.y;
                s74Var.y = i7 + 1;
                enb enbVar = (enb) s74Var.n.get(i6);
                if (enbVar != null) {
                    s74Var.g(i6, enbVar, i7);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    enbVar = new enb(s74Var.getContext(), 2);
                    enbVar.setFocusable(true);
                    enbVar.setOnClickListener(new pz8(s74Var, (byte) 19));
                    enbVar.setExpanded(s74Var.j0);
                    enbVar.a(s74Var.m0);
                    s74Var.e.addView(enbVar, i7);
                }
                enbVar.d = false;
                enbVar.setTag(2131296463, Integer.valueOf(i7));
                enbVar.setTag(2131296593, g);
                enbVar.setTag(2131296587, W);
                if (i7 == s74Var.H) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                enbVar.setSelected(z4);
                s74Var.h.put(i6, enbVar);
                enbVar.setContentDescription(str);
            } else {
                i2 = currentPosition;
                z3 = z2;
            }
            i5++;
            currentPosition = i2;
            z2 = z3;
        }
        int i8 = currentPosition;
        boolean z5 = z2;
        s74Var.h();
        s74Var.q();
        if (z && isEmpty) {
            s74Var.m(this.w0);
            q64 q64Var = this.s0;
            if (q64Var != null && (w84Var = q64Var.r) != null) {
                w84Var.R1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = sne.a;
        if (s74Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    s74Var.k(i8 + 1, 0);
                }
            } else if (z5) {
                s74Var.k(i8 - 1, 0);
            }
        }
    }

    public final void W() {
        o84 o84Var;
        int size = this.m1.size();
        long q = q57.q(Integer.MAX_VALUE, this.m1);
        ArrayList arrayList = new ArrayList(q57.e0(this.g1).m0);
        this.m1 = arrayList;
        long q2 = q57.q(Integer.MAX_VALUE, arrayList);
        if ((this.t0 != null && size == 0 && !this.m1.isEmpty()) || (size != 0 && this.m1.isEmpty())) {
            V();
        }
        if ((size != this.m1.size() || q != q2) && (o84Var = this.r0) != null) {
            o84Var.f();
        }
    }

    public final void X(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        krd krdVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final x64 x64Var = this.F0;
        if (x64Var != null) {
            csd csdVar = x64Var.e;
            if (x64Var.s != null) {
                return;
            }
            this.J1 = -2;
            this.K1 = -2;
            this.L1 = -2;
            this.M1 = -2;
            final byte b2 = 0;
            this.i0 = false;
            this.I1 = 0;
            int currentPosition = x64Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.C1.size() != 0 || this.D1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            x64Var.d(z2);
            int i2 = this.g1;
            q57 e0 = q57.e0(i2);
            SharedPreferences sharedPreferences = kq7.w1(i2).e4;
            ArrayList arrayList3 = this.q1;
            arrayList3.clear();
            ArrayList arrayList4 = e0.w0[0];
            int size = arrayList4.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList4.get(i3);
                if (!e0.E0(stickerSetCovered.set.id, true)) {
                    arrayList3.add(stickerSetCovered);
                }
            }
            h94 h94Var = this.J0;
            if (h94Var != null) {
                h94Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.c1;
            krd krdVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (e0.y0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                enb c = x64Var.c(i, drawableArr[i]);
                c.h.setText(qo6.M0(2131750754, null));
                c.setContentDescription(qo6.M0(2131750756, null));
                int i4 = this.I1;
                this.L1 = i4;
                this.I1 = i4 + 1;
            }
            if (!this.o1.isEmpty()) {
                int i5 = this.I1;
                this.K1 = i5;
                this.I1 = i5 + 1;
                enb c2 = x64Var.c(1, drawableArr[1]);
                c2.h.setText(qo6.M0(2131750761, null));
                c2.setContentDescription(qo6.M0(2131750764, null));
            }
            if (!this.n1.isEmpty()) {
                int i6 = this.I1;
                this.J1 = i6;
                this.I1 = i6 + 1;
                enb c3 = x64Var.c(0, drawableArr[0]);
                c3.h.setText(qo6.M0(2131745927, null));
                c3.setContentDescription(qo6.M0(2131745928, null));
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
            int i7 = 0;
            while (true) {
                TLRPC.StickerSetCovered[] stickerSetCoveredArr = this.B1;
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
            ArrayList x0 = kq7.w1(i2).x0(arrayList6);
            for (int i8 = 0; i8 < x0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) x0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.N1 != null) {
                long j4 = kq7.w1(i2).e4.getLong("group_hide_stickers_" + this.N1.id, -1L);
                TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(this.N1.id));
                if (O0 != null && this.N1.stickerset != null && yg2.N(O0)) {
                    TLRPC.StickerSet stickerSet3 = this.N1.stickerset;
                    if (stickerSet3 != null) {
                        if (j4 == stickerSet3.id) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        this.k1 = z7;
                    }
                } else {
                    if (j4 != -1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    this.k1 = z6;
                }
                TLRPC.ChatFull chatFull = this.N1;
                TLRPC.StickerSet stickerSet4 = chatFull.stickerset;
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
                } else if (chatFull.can_set_stickers) {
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
            int i9 = 0;
            while (i9 < arrayList5.size()) {
                if (i9 == this.i1) {
                    TLRPC.Chat O02 = kq7.w1(i2).O0(Long.valueOf(this.N1.id));
                    if (O02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.i0 = true;
                        String str = "chat" + O02.id;
                        int i10 = x64Var.y;
                        x64Var.y = i10 + 1;
                        enb enbVar = (enb) x64Var.n.get(str);
                        if (enbVar != null) {
                            x64Var.g(str, enbVar, i10);
                        } else {
                            enbVar = new enb(x64Var.getContext(), b2);
                            enbVar.setFocusable(true);
                            enbVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    x64 x64Var2 = x64Var;
                                    switch (b3) {
                                        case 0:
                                            x64Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            x64Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            csdVar.addView(enbVar, i10);
                            enbVar.x = true;
                            je0 je0Var = new je0(krdVar2);
                            je0Var.s(an.M(14.0f));
                            je0Var.p(O02);
                            int i11 = x64Var.a;
                            vg0 vg0Var = enbVar.e;
                            vg0Var.setLayerNum(i11);
                            vg0Var.g(O02, je0Var);
                            vg0Var.setAspectFit(true);
                            enbVar.setExpanded(x64Var.j0);
                            enbVar.a(x64Var.m0);
                            enbVar.h.setText(O02.title);
                        }
                        enbVar.d = true;
                        enbVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == x64Var.H) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        enbVar.setSelected(z5);
                        x64Var.h.put(str, enbVar);
                    }
                    b = 0;
                    krdVar = null;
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
                    Object y = hk4.y(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (y == null || tL_messages_stickerSet5.set.gifs) {
                        y = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = x64Var.y;
                    x64Var.y = i13 + 1;
                    enb enbVar2 = (enb) x64Var.n.get(str2);
                    if (enbVar2 != null) {
                        x64Var.g(str2, enbVar2, i13);
                    } else {
                        enbVar2 = new enb(x64Var.getContext(), 0);
                        enbVar2.setFocusable(true);
                        enbVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                x64 x64Var2 = x64Var;
                                switch (b3) {
                                    case 0:
                                        x64Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        x64Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        enbVar2.setExpanded(x64Var.j0);
                        enbVar2.a(x64Var.m0);
                        csdVar.addView(enbVar2, i13);
                    }
                    enbVar2.e.setLayerNum(x64Var.a);
                    b = 0;
                    enbVar2.d = false;
                    enbVar2.setTag(y);
                    enbVar2.setTag(2131296463, Integer.valueOf(i13));
                    enbVar2.setTag(2131296593, tL_messages_stickerSet5);
                    enbVar2.setTag(2131296587, document);
                    if (i13 == x64Var.H) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    enbVar2.setSelected(z4);
                    x64Var.h.put(str2, enbVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    krdVar = null;
                    sb.append(qo6.M0(2131754752, null));
                    enbVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                krdVar2 = krdVar;
            }
            x64Var.h();
            x64Var.q();
            if (currentPosition != 0) {
                x64Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Y() {
        boolean z;
        int i;
        y64 y64Var = this.G0;
        x64 x64Var = this.F0;
        if (x64Var != null && y64Var == null && this.x1 != null) {
            x64Var.setTranslationY(this.x1.o() * (-an.M(50.0f)));
        }
        if (y64Var == null) {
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
        y64Var.setVisibility(i);
        if (z) {
            Rect rect = this.A2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.B0, rect, null);
            float o = this.x1.o() * an.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.b2 = false;
            }
            y64Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - y64Var.getTop()) - x64Var.getExpandedOffset()) - o;
            if (y64Var.getTranslationY() != translationY) {
                y64Var.setTranslationY(translationY);
                y64Var.invalidate();
            }
        }
        if (this.b2 && z && this.T0) {
            x64Var.i(true, this.a2);
            return;
        }
        this.b2 = false;
        x64Var.i(false, this.a2);
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j94.Z():void");
    }

    @Override
    public final void b(int i) {
        setBottomInset(i);
    }

    @Override
    public final void c(float f) {
        this.t2 = f;
        R();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || p24.h(str)) {
                p24.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    p24.t();
                    this.V.F(false);
                }
                p24.s();
                if (!this.g2) {
                    ArrayList arrayList = this.D2;
                    if (arrayList == null) {
                        this.D2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = p24.i;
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
        qhe qheVar;
        TLRPC.StickerSet stickerSet;
        int i3 = e38.z0;
        u74 u74Var = this.V;
        d64 d64Var = this.T2;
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
                    an.r(d64Var);
                    an.i3(d64Var, 100L);
                    return;
                }
                u74Var.F(false);
            }
        } else if (i == e38.w3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.N1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                u74Var.F(true);
            }
        } else if (i == e38.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == e38.B0) {
            Z();
            lb8 lb8Var = this.x;
            if (lb8Var != null) {
                int childCount = lb8Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    lb8Var.getChildAt(i4).invalidate();
                }
            }
            X(false);
        } else if (i == e38.C0) {
            if (u74Var != null) {
                u74Var.F(false);
            }
        } else {
            int i5 = e38.D0;
            j84 j84Var = this.W;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    e94 e94Var = this.D0;
                    if (e94Var != null && e94Var.d == longValue2 && e94Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        e94Var.f = tL_messages_stickerSet.documents;
                        e94Var.f();
                    }
                    if (j84Var != null && j84Var.d == longValue2 && j84Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        j84Var.f = tL_messages_stickerSet.documents;
                        j84Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.N1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    X(false);
                }
                HashMap hashMap = this.v1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((qhe) hashMap.get(l)) != null && tL_messages_stickerSet != null && (qheVar = (qhe) hashMap.remove(l)) != null) {
                    qheVar.a(tL_messages_stickerSet);
                }
                an.r(d64Var);
                an.i3(d64Var, 100L);
                return;
            }
            int i6 = e38.r4;
            w74 w74Var = this.T;
            if (i == i6) {
                t64 t64Var = this.H0;
                if (t64Var != null) {
                    int childCount2 = t64Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = t64Var.getChildAt(i7);
                        if ((childAt instanceof dnb) || (childAt instanceof fmb)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (w74Var != null) {
                    w74Var.invalidate();
                    int childCount3 = w74Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = w74Var.getChildAt(i8);
                        if (childAt2 instanceof s84) {
                            childAt2.invalidate();
                        }
                    }
                }
                a44 a44Var = this.F1;
                if (a44Var != null) {
                    a44Var.c.invalidate();
                }
                s74 s74Var = this.t0;
                if (s74Var != null) {
                    csd csdVar = s74Var.e;
                    int childCount4 = csdVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        csdVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == e38.M2) {
                if (w74Var != null && this.h0) {
                    if ((this.c0.c.k == 2 || w74Var.getAdapter() == j84Var) && !TextUtils.isEmpty(j84Var.w)) {
                        j84Var.E(j84Var.w, true);
                    }
                }
            } else if (i == e38.o5) {
                if (u74Var != null) {
                    u74Var.F(false);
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
                canvas.drawColor(gr2.p(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float T0 = an.T0(this.s2);
            if (T0 > 0.0f) {
                int q1 = ord.q1(T0, x(ord.tf));
                int i = this.C2;
                GradientDrawable gradientDrawable = this.B2;
                if (i != q1) {
                    gradientDrawable.setColors(new int[]{q1, ord.q1(0.66f, q1), gr2.p(q1, 0)});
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
        i74 i74Var = new i74(getContext(), i2);
        i74Var.a = !z ? 1 : 0;
        u(i).v0(i74Var);
    }

    public final void g(boolean z) {
        if (z) {
            W();
            return;
        }
        int size = this.n1.size();
        int size2 = this.o1.size();
        int i = this.g1;
        this.n1 = q57.e0(i).k0(0, true);
        this.o1 = q57.e0(i).k0(2, false);
        if (mfe.h(i).p()) {
            this.p1 = q57.e0(i).k0(7, false);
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
        if (kq7.w1(i).T3()) {
            int i4 = 0;
            while (i4 < this.o1.size()) {
                if (vh7.i4((TLRPC.Document) this.o1.get(i4))) {
                    this.o1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.n1.size()) {
                if (vh7.i4((TLRPC.Document) this.n1.get(i5))) {
                    this.n1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.n1.size() || size2 != this.o1.size()) {
            X(false);
        }
        b94 b94Var = this.C0;
        if (b94Var != null) {
            b94Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.E1;
    }

    public ArrayList<x74> getEmojipacks() {
        ArrayList<x74> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u1;
            if (i < arrayList2.size()) {
                x74 x74Var = (x74) arrayList2.get(i);
                boolean z = x74Var.g;
                ArrayList arrayList3 = this.t1;
                if ((!z && (x74Var.f || arrayList3.contains(Long.valueOf(x74Var.b.id)))) || (x74Var.g && !x74Var.f && !arrayList3.contains(Long.valueOf(x74Var.b.id)))) {
                    arrayList.add(x74Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.g2) {
            return p24.i;
        }
        if (this.D2 == null) {
            this.D2 = new ArrayList();
        }
        if (p24.i.size() != this.E2) {
            this.D2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = p24.i;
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
        x64 x64Var = this.F0;
        if (x64Var == null) {
            return 0.0f;
        }
        return x64Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        k84 k84Var = this.x1;
        bp0 bp0Var = this.b;
        w74 w74Var = this.T;
        l64 l64Var = this.c0;
        if (k84Var != null && k84Var.z()) {
            pp9 N = w74Var.N(0);
            if (N == null) {
                l64Var.e(true, !z);
            } else {
                if (N.a.getTop() < w74Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                l64Var.e(z2, !z);
            }
            L(false, !z);
            l64Var.setTranslationY(bp0Var.e * an.M(15.0f));
        } else if (l64Var != null && w74Var != null) {
            pp9 N2 = w74Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            l64Var.setTranslationY((bp0Var.e * an.M(15.0f)) + i);
            l64Var.e(false, !z);
            i(Math.round(this.M.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.V0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        pp9 N = this.T.N(0);
        int M = an.M(38.0f) + i;
        if (M > 0 && (N == null || N.a.getBottom() < M)) {
            z = true;
        }
        L(z, !this.O1);
    }

    public final void j(int i, View view) {
        w74 w74Var;
        pp9 N;
        int i2;
        p74 p74Var = this.M;
        int[] iArr = this.U0;
        if (view == null) {
            iArr[1] = 0;
            p74Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.j0) {
            k84 k84Var = this.x1;
            if (k84Var == null || !k84Var.z()) {
                if (i > 0 && (w74Var = this.T) != null && w74Var.getVisibility() == 0 && (N = w74Var.N(0)) != null) {
                    int top = N.a.getTop();
                    if (this.h0) {
                        i2 = this.f1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= w74Var.getPaddingTop()) {
                        return;
                    }
                }
                int i3 = iArr[1] - i;
                iArr[1] = i3;
                if (i3 > 0) {
                    iArr[1] = 0;
                } else if (i3 < (-an.M(108.0f))) {
                    iArr[1] = -an.M(108.0f);
                }
                p74Var.setTranslationY(Math.max(-an.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        p84 p84Var;
        int M0;
        o64 o64Var = this.l0;
        if (o64Var != null && (o64Var.getAdapter() instanceof o84)) {
            o84 o84Var = (o84) o64Var.getAdapter();
            if (!o84Var.s && o84Var.h == 0 && !o84Var.y.isEmpty() && (M0 = (p84Var = this.m0).M0()) != -1 && M0 > p84Var.A() - 5) {
                String str = o84Var.x;
                String str2 = o84Var.r;
                boolean z2 = o84Var.w;
                o84Var.F(str, str2, true, z2, z2);
            }
        }
        k84 k84Var = this.x1;
        q64 q64Var = this.s0;
        if (k84Var != null && k84Var.z()) {
            boolean z3 = false;
            pp9 N = o64Var.N(0);
            if (N == null) {
                q64Var.e(true, !z);
                return;
            }
            if (N.a.getTop() < o64Var.getPaddingTop()) {
                z3 = true;
            }
            q64Var.e(z3, !z);
        } else if (q64Var != null && o64Var != null) {
            q64Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        x64 x64Var = this.F0;
        if (x64Var != null && (K0 = this.I0.K0()) != -1) {
            int i = this.K1;
            if (i <= 0 && (i = this.J1) <= 0) {
                i = this.I1;
            }
            x64Var.k(this.C0.F(K0), i);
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
            to9 adapter = this.l0.getAdapter();
            o84 o84Var = this.r0;
            if (adapter == o84Var && o84Var.M >= 0 && this.w0 >= 0 && this.v0 >= 0 && (K0 = this.m0.K0()) != -1) {
                if (K0 >= o84Var.M) {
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
        k84 k84Var = this.x1;
        bp0 bp0Var = this.a;
        t64 t64Var = this.H0;
        boolean z2 = false;
        w64 w64Var = this.K0;
        if (k84Var != null && k84Var.z()) {
            pp9 N = t64Var.N(0);
            if (N == null) {
                w64Var.e(true, !z);
            } else {
                if (N.a.getTop() < t64Var.getPaddingTop()) {
                    z2 = true;
                }
                w64Var.e(z2, !z);
            }
            w64Var.setTranslationY(bp0Var.e * an.M(15.0f));
        } else if (w64Var != null && t64Var != null) {
            pp9 N2 = t64Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            w64Var.setTranslationY((bp0Var.e * an.M(15.0f)) + i);
            w64Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        pp9 N;
        if (i == 1) {
            j(i2, this.T);
            return;
        }
        k84 k84Var = this.x1;
        if ((k84Var == null || !k84Var.z()) && !this.N0) {
            oo9 v = v(i);
            if (i2 > 0 && v != null && v.getVisibility() == 0 && (N = v.N(0)) != null && N.a.getTop() + this.f1 >= v.getPaddingTop()) {
                return;
            }
            int[] iArr = this.U0;
            int i3 = iArr[i] - i2;
            iArr[i] = i3;
            if (i3 > 0) {
                iArr[i] = 0;
            } else if (i3 < (-an.M(288.0f))) {
                iArr[i] = -an.M(288.0f);
            }
            if (i == 0) {
                Y();
            } else {
                w(i).setTranslationY(Math.max(-an.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t5f t5fVar = this.O2;
        if (t5fVar != null) {
            t5fVar.a();
            this.O2 = null;
        }
        t5f t5fVar2 = (t5f) new fx0(e38.f(this.g1), this).b;
        t5fVar2.c(e38.r4);
        t5fVar2.b(e38.M2);
        t5fVar2.b(e38.w3);
        this.O2 = t5fVar2;
        if (this.C0 != null) {
            t5fVar2.b(e38.z0);
            t5fVar2.b(e38.Z0);
            t5fVar2.b(e38.B0);
            t5fVar2.b(e38.D0);
            t5fVar2.b(e38.o5);
            an.h3(new d64(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a44 a44Var = this.F1;
        if (a44Var != null && a44Var.isShowing()) {
            a44Var.dismiss();
        }
        h13 e = h13.e();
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
        boolean z = an.E;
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
                    int i3 = ord.tf;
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
                setElevation(an.M(2.0f));
            }
            setBackgroundResource(2131232770);
            Drawable background = getBackground();
            int i4 = ord.tf;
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
        HashMap hashMap = p24.a;
        kq7.f1().edit().putBoolean("filled_default", true).commit();
        p24.h.clear();
        p24.i.clear();
        p24.s();
        this.V.F(false);
    }

    public final void q(long j, boolean z) {
        x84 x84Var;
        xh6 xh6Var;
        View view;
        oo9 oo9Var;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet q0;
        b94 b94Var;
        int E;
        AnimatorSet animatorSet = this.Q0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (q0 = q57.e0(this.g1).q0(j)) != null && (E = (b94Var = this.C0).E(q0)) >= 0 && E < b94Var.b()) {
            E(E, an.M(48.0f));
        }
        int i4 = 0;
        o84 o84Var = this.n0;
        if (o84Var != null) {
            o84Var.O = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            oo9 oo9Var2 = this.H0;
            oo9 oo9Var3 = this.l0;
            q64 q64Var = this.s0;
            oo9 oo9Var4 = this.T;
            if (i5 == 0) {
                x84Var = this.c0;
                xh6Var = this.U;
                view = this.M;
                oo9Var = oo9Var4;
            } else if (i5 == 1) {
                xh6Var = this.m0;
                view = this.t0;
                oo9Var = oo9Var3;
                x84Var = q64Var;
            } else {
                x84Var = this.K0;
                xh6Var = this.I0;
                view = this.F0;
                oo9Var = oo9Var2;
            }
            if (x84Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                w84 w84Var = x84Var.r;
                int i7 = i3;
                x84Var.d.setText("");
                if (w84Var != null) {
                    w84Var.R1(null);
                    w84Var.P1();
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
                        fArr2[i6] = an.M(36.0f);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(oo9Var, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = an.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(x84Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = an.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(oo9Var, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.Q0.setDuration(200L);
                    this.Q0.setInterpolator(d93.h);
                    this.Q0.addListener(new k8(this, xh6Var, oo9Var, (byte) 6));
                    this.Q0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (x84Var != q64Var) {
                        x84Var.setTranslationY(an.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (oo9Var == oo9Var2) {
                        i2 = i6;
                        oo9Var.setPadding(i2, an.M(36.0f), i2, an.M(44.0f) + this.s2);
                    } else {
                        i2 = i6;
                        if (oo9Var == oo9Var3) {
                            oo9Var.setPadding(i2, an.M(40.0f), i2, an.M(44.0f) + this.s2);
                        } else {
                            if (oo9Var == oo9Var4) {
                                oo9Var.setPadding(an.M(5.0f), an.M(36.0f), an.M(5.0f), an.M(44.0f) + this.s2);
                            }
                            i2 = 0;
                        }
                    }
                    xh6Var.g1(i2, i2);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        int i9 = i4;
        if (!z) {
            this.x1.j(i9);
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
        b94 b94Var;
        boolean z2 = this.V2;
        this.V2 = z;
        if (z2 && !z) {
            int i = this.E1;
            if (i == 0) {
                u74 u74Var = this.V;
                if (u74Var != null) {
                    u74Var.F(false);
                }
            } else if (i == 1) {
                o84 o84Var = this.r0;
                if (o84Var != null) {
                    o84Var.f();
                }
            } else if (i == 2 && (b94Var = this.C0) != null) {
                b94Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(go0 go0Var) {
        krd krdVar = this.d2;
        View view = this.y;
        if (view != null) {
            eo0 c = go0Var.c(view, null, false);
            c.q(r1g.e(krdVar));
            c.s(an.M(18.0f));
            c.r(an.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.I;
        if (view2 != null) {
            eo0 c2 = go0Var.c(view2, null, false);
            c2.q(r1g.e(krdVar));
            c2.s(an.M(18.0f));
            c2.r(an.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            eo0 c3 = go0Var.c(view3, null, false);
            c3.q(r1g.e(krdVar));
            c3.s(an.M(18.0f));
            c3.r(an.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.H;
        if (view4 != null) {
            eo0 c4 = go0Var.c(view4, null, false);
            c4.q(r1g.e(krdVar));
            c4.s(an.M(18.0f));
            c4.r(an.M(6.0f));
            view4.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.s2 != i) {
            this.s2 = i;
            f(i, this.O);
            f(i, this.Q);
            f(an.M(44.0f) + i, this.T);
            f(an.M(44.0f) + i, this.H0);
            f(an.M(44.0f) + i, this.l0);
            FrameLayout frameLayout = this.s;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-i);
            }
            R();
            invalidate();
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.N1 = chatFull;
        X(false);
    }

    public void setDelegate(k84 k84Var) {
        this.x1 = k84Var;
    }

    public void setDragListener(r74 r74Var) {
        this.S0 = r74Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        w64 w64Var = this.K0;
        if (w64Var != null) {
            w64Var.d.setEnabled(z);
        }
        q64 q64Var = this.s0;
        if (q64Var != null) {
            q64Var.d.setEnabled(z);
        }
        l64 l64Var = this.c0;
        if (l64Var != null) {
            l64Var.d.setEnabled(z);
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
                p24.t();
                this.V.F(false);
                t5f t5fVar = this.P2;
                int i2 = this.g1;
                if (t5fVar == null) {
                    t5fVar = (t5f) new fx0(e38.f(i2), this).b;
                    t5fVar.b(e38.z0);
                    this.P2 = t5fVar;
                }
                if (this.C0 != null) {
                    if (!this.Q2) {
                        this.Q2 = true;
                        t5fVar.b(e38.Z0);
                    }
                    X(false);
                    B();
                }
                g(true);
                g(false);
                q57.e0(i2).Z0(true, true, false, 0);
                q57.e0(i2).Z0(false, true, false, 0);
                q57.e0(i2).Z0(false, true, false, 2);
            }
            d74 d74Var = this.X0;
            if (d74Var != null) {
                d74Var.a();
            }
        }
    }

    public final int t(float f) {
        return gr2.p(ord.u0(ord.Fl, this.d2), (int) (f * 255.0f));
    }

    public final rh5 u(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.m0;
                }
                po6.j(ayb.i(i, "Unexpected argument: "));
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
            bb5 bb5Var = this.o2;
            if (bb5Var != null) {
                bb5Var.a(x(ord.X5));
            }
            lb8 lb8Var = this.x;
            if (lb8Var != null) {
                lb8Var.setIndicatorColor(gr2.p(x(ord.Af), 20));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final oo9 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.l0;
                }
                po6.j(ayb.i(i, "Unexpected argument: "));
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
                po6.j(ayb.i(i, "Unexpected argument: "));
                return null;
            }
            return this.M;
        }
        return this.F0;
    }

    public final int x(int i) {
        krd krdVar = this.d2;
        if (krdVar != null) {
            return krdVar.h(i);
        }
        return ord.v0(null, i, false);
    }

    public final void y() {
        w64 w64Var = this.K0;
        if (w64Var != null) {
            w64Var.a();
        }
        q64 q64Var = this.s0;
        if (q64Var != null) {
            q64Var.a();
        }
        l64 l64Var = this.c0;
        if (l64Var != null) {
            l64Var.a();
        }
    }

    public final void z() {
        t5f t5fVar = this.O2;
        if (t5fVar != null) {
            t5fVar.a();
            this.O2 = null;
        }
        t5f t5fVar2 = this.P2;
        if (t5fVar2 != null) {
            t5fVar2.a();
            this.P2 = null;
            this.Q2 = false;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void e0(float f, int i) {
    }
}
