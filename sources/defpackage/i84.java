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
public class i84 extends FrameLayout implements c6c, df4, r18, k06 {
    public static final int W2 = 0;
    public boolean A0;
    public boolean A1;
    public final Rect A2;
    public final q54 B0;
    public final TLRPC.StickerSetCovered[] B1;
    public final GradientDrawable B2;
    public final a84 C0;
    public final LongSparseArray C1;
    public int C2;
    public final d84 D0;
    public final LongSparseArray D1;
    public ArrayList D2;
    public final g54 E0;
    public int E1;
    public int E2;
    public final w54 F0;
    public final x24 F1;
    public long F2;
    public final x54 G0;
    public final int G1;
    public final fo0 G2;
    public final ImageView H;
    public final s54 H0;
    public final int[] H1;
    public ArrayList H2;
    public final ImageView I;
    public final t54 I0;
    public int I1;
    public Drawable I2;
    public AnimatorSet J;
    public g84 J0;
    public int J1;
    public int J2;
    public AnimatorSet K;
    public final v54 K0;
    public int K1;
    public int K2;
    public float L;
    public final vw4 L0;
    public int L1;
    public int L2;
    public final o64 M;
    public boolean M0;
    public int M1;
    public int M2;
    public final j64 N;
    public boolean N0;
    public TLRPC.ChatFull N1;
    public boolean N2;
    public final gfa O;
    public boolean O0;
    public boolean O1;
    public zpa O2;
    public final tw4 P;
    public final c74 P0;
    public int P1;
    public zpa P2;
    public final gfa Q;
    public AnimatorSet Q0;
    public final a3a Q1;
    public boolean Q2;
    public final tw4 R;
    public final ac R0;
    public boolean R1;
    public AnimatorSet R2;
    public final View S;
    public q64 S0;
    public int S1;
    public i54 S2;
    public final v64 T;
    public boolean T0;
    public boolean T1;
    public final c54 T2;
    public final k64 U;
    public final int[] U0;
    public boolean U1;
    public boolean U2;
    public final t64 V;
    public final ObjectAnimator[] V0;
    public r74 V1;
    public boolean V2;
    public final i74 W;
    public boolean W0;
    public float W1;
    public c64 X0;
    public float X1;
    public boolean Y0;
    public float Y1;
    public boolean Z0;
    public float Z1;
    public final fo0 a;
    public g84 a0;
    public String[] a1;
    public float a2;
    public final fo0 b;
    public final vw4 b0;
    public final Drawable[] b1;
    public boolean b2;
    public int c;
    public final k54 c0;
    public final Drawable[] c1;
    public final e c2;
    public final ArrayList d;
    public AnimatorSet d0;
    public final Drawable[] d1;
    public final f6c d2;
    public final ArrayList e;
    public final f87 e0;
    public final String[] e1;
    public final y5c e2;
    public boolean f;
    public final f87 f0;
    public final int f1;
    public final y5c f2;
    public boolean g0;
    public final int g1;
    public final boolean g2;
    public final y54 h;
    public final boolean h0;
    public final ArrayList h1;
    public PorterDuffColorFilter h2;
    public boolean i0;
    public int i1;
    public final rz3 i2;
    public boolean j0;
    public int j1;
    public final f64 j2;
    public final m54 k0;
    public boolean k1;
    public boolean k2;
    public final n54 l0;
    public TLRPC.TL_messages_stickerSet l1;
    public final boolean l2;
    public final o74 m0;
    public ArrayList m1;
    public final jw3 m2;
    public final FrameLayout n;
    public final n74 n0;
    public ArrayList n1;
    public final uc0 n2;
    public final q74 o0;
    public ArrayList o1;
    public final y95 o2;
    public final HashMap p0;
    public ArrayList p1;
    public final b95 p2;
    public final g54 q0;
    public final ArrayList q1;
    public boolean q2;
    public final FrameLayout r;
    public final n74 r0;
    public final ArrayList r1;
    public boolean r2;
    public final FrameLayout s;
    public final p54 s0;
    public final ArrayList s1;
    public int s2;
    public final r64 t0;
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
    public final aa8 x;
    public int x0;
    public j74 x1;
    public long x2;
    public final z54 y;
    public boolean y0;
    public long y1;
    public boolean y2;
    public boolean z0;
    public boolean z1;
    public boolean z2;

    public i84(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final f6c f6cVar, boolean z6, boolean z7) {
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
        c54 c54Var;
        boolean z8;
        int i;
        j64 j64Var;
        boolean z9;
        Context context2;
        final f6c f6cVar2;
        y95 y95Var;
        ArrayList arrayList;
        b95 b95Var;
        t64 t64Var;
        int i2;
        boolean z10;
        t64 t64Var2;
        boolean z11;
        jn0 jn0Var;
        i83 i83Var = i83.h;
        this.a = new fo0(0, this, i83Var, 320L, false);
        this.b = new fo0(1, this, i83Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.g0 = true;
        this.o0 = new q74(this);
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
        int i3 = ztc.w0;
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
        this.i2 = new rz3(this, (byte) 2);
        this.j2 = new f64(this);
        this.k2 = true;
        b95 b95Var2 = new b95();
        this.p2 = b95Var2;
        this.t2 = -1.0f;
        this.v2 = -1;
        this.w2 = -1;
        this.x2 = -1L;
        this.y2 = false;
        this.z2 = true;
        this.A2 = new Rect();
        this.B2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.G2 = new fo0(0, new d54(this, (byte) 3), i83Var, 380L, true);
        this.T2 = new c54(this, (byte) 1);
        this.U2 = false;
        this.y0 = z5;
        this.c2 = eVar;
        this.g2 = z;
        this.d2 = f6cVar;
        this.l2 = z7;
        y95 y95Var2 = new y95();
        this.o2 = y95Var2;
        y95Var2.a(x(j6c.X5));
        if (z6) {
            s(true);
        }
        lq2.o(x(j6c.Fl), 30);
        int M = cm.M(50.0f);
        this.f1 = M;
        this.h0 = z4;
        if (z7) {
            x = t(0.4f);
            x2 = t(0.8f);
        } else {
            x = x(j6c.Df);
            x2 = x(j6c.Af);
        }
        y5c S = j6c.S(context, 2131232774, x, x2);
        if (z7) {
            x3 = t(0.4f);
            x4 = t(0.8f);
        } else {
            x3 = x(j6c.Df);
            x4 = x(j6c.Af);
        }
        y5c S2 = j6c.S(context, 2131232771, x3, x4);
        if (z7) {
            x5 = t(0.4f);
            x6 = t(0.8f);
        } else {
            x5 = x(j6c.Df);
            x6 = x(j6c.Af);
        }
        this.b1 = new Drawable[]{S, S2, j6c.S(context, 2131232775, x5, x6)};
        if (z7) {
            x7 = t(0.4f);
            x8 = t(0.8f);
        } else {
            x7 = x(j6c.yf);
            x8 = x(j6c.Af);
        }
        y5c S3 = j6c.S(context, 2131232139, x7, x8);
        if (z7) {
            x9 = t(0.4f);
            x10 = t(0.8f);
        } else {
            x9 = x(j6c.yf);
            x10 = x(j6c.Af);
        }
        y5c S4 = j6c.S(context, 2131231069, x9, x10);
        if (z7) {
            x11 = t(0.4f);
            x12 = t(0.8f);
        } else {
            x11 = x(j6c.yf);
            x12 = x(j6c.Af);
        }
        y5c S5 = j6c.S(context, 2131231072, x11, x12);
        if (z7) {
            x13 = t(0.4f);
            x14 = t(0.8f);
        } else {
            x13 = x(j6c.yf);
            x14 = x(j6c.Af);
        }
        y5c S6 = j6c.S(context, 2131231070, x13, x14);
        this.e2 = S6;
        int i4 = j6c.Cf;
        y5c S7 = j6c.S(context, 2131231071, x(i4), x(i4));
        this.f2 = S7;
        this.c1 = new Drawable[]{S3, S4, S5, new LayerDrawable(new Drawable[]{S6, S7})};
        if (z7) {
            x15 = t(0.4f);
            x16 = t(0.8f);
        } else {
            x15 = x(j6c.yf);
            x16 = x(j6c.Af);
        }
        y5c S8 = j6c.S(context, 2131232139, x15, x16);
        if (z7) {
            x17 = t(0.4f);
            x18 = t(0.8f);
        } else {
            x17 = x(j6c.yf);
            x18 = x(j6c.Af);
        }
        this.d1 = new Drawable[]{S8, j6c.S(context, 2131232801, x17, x18)};
        this.e1 = new String[]{on6.M0(2131751154, null), on6.M0(2131751153, null), on6.M0(2131751152, null), on6.M0(2131751151, null), on6.M0(2131751150, null), on6.M0(2131751149, null), on6.M0(2131751148, null), on6.M0(2131751147, null)};
        this.N1 = chatFull;
        Paint paint = new Paint(1);
        this.w1 = paint;
        paint.setColor(x(j6c.Mf));
        tj tjVar = t2d.a;
        this.Q1 = new a3a(cm.M(6.0f));
        j64 j64Var2 = new j64(this, context);
        this.N = j64Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = j64Var2;
        arrayList2.add(obj);
        if (z) {
            l47.d0(i3).D(5);
            l47.d0(i3).y();
            this.h2 = new PorterDuffColorFilter(x(j6c.xi), PorterDuff.Mode.SRC_IN);
        }
        v64 v64Var = new v64(this, context);
        this.T = v64Var;
        b95Var2.b(v64Var);
        pg3 pg3Var = new pg3();
        pg3Var.c = (short) 220;
        pg3Var.e = (short) 220;
        pg3Var.f = (short) 160;
        pg3Var.g = (short) 160;
        pg3Var.i = i83.g;
        v64Var.setItemAnimator(pg3Var);
        v64Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final i84 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                i84 i84Var = this.b;
                switch (b) {
                    case 0:
                        n03 e = n03.e();
                        v64 v64Var2 = i84Var.T;
                        i84Var.getMeasuredHeight();
                        return e.i(motionEvent, v64Var2, null, i84Var.j2, f6cVar);
                    case 1:
                        return n03.e().i(motionEvent, i84Var.l0, i84Var.q0, i84Var.j2, f6cVar);
                    default:
                        n03 e2 = n03.e();
                        s54 s54Var = i84Var.H0;
                        i84Var.getMeasuredHeight();
                        return e2.i(motionEvent, s54Var, i84Var.E0, i84Var.j2, f6cVar);
                }
            }
        });
        v64Var.setOnItemLongClickListener(new d54(this, (byte) 1));
        v64Var.setInstantClick(true);
        k64 k64Var = new k64(this);
        this.U = k64Var;
        v64Var.setLayoutManager(k64Var);
        v64Var.setTopGlowOffset(cm.M(38.0f));
        v64Var.setBottomGlowOffset(cm.M(36.0f));
        v64Var.setPadding(cm.M(5.0f), cm.M(36.0f), cm.M(5.0f), cm.M(44.0f));
        int i5 = j6c.tf;
        m7c.l(v64Var, 21, i5, f6cVar);
        v64Var.setItemSelectorColorProvider(new au3((byte) 12));
        v64Var.setClipToPadding(false);
        k64Var.O = new l64(this);
        t64 t64Var3 = new t64(this);
        this.V = t64Var3;
        v64Var.setAdapter(t64Var3);
        v64Var.i(new ls(this, (byte) 6));
        this.W = new i74(this, context);
        j64Var2.addView(v64Var, zdf.c(-1.0f, -1));
        f87 f87Var = new f87(v64Var, k64Var);
        this.f0 = f87Var;
        f87Var.i = new m64(this);
        v64Var.setOnScrollListener(new n64(this));
        if (eVar != null) {
            c54Var = new c54(this, (byte) 2);
            i = -1;
            j64Var = j64Var2;
            z9 = z7;
            context2 = context;
            f6cVar2 = f6cVar;
            y95Var = y95Var2;
            arrayList = arrayList2;
            b95Var = b95Var2;
            t64Var = t64Var3;
            i2 = i4;
            z8 = z;
        } else {
            c54Var = null;
            z8 = z;
            i = -1;
            j64Var = j64Var2;
            z9 = z7;
            context2 = context;
            f6cVar2 = f6cVar;
            y95Var = y95Var2;
            arrayList = arrayList2;
            b95Var = b95Var2;
            t64Var = t64Var3;
            i2 = i4;
        }
        o64 o64Var = new o64(this, context2, f6cVar2, z8, c54Var, z9);
        this.M = o64Var;
        if (z4) {
            k54 k54Var = new k54(this, context2);
            this.c0 = k54Var;
            j64Var.addView(k54Var, new FrameLayout.LayoutParams(i, cm.h1() + M));
            k54Var.d.setOnFocusChangeListener(new l54(this));
            vw4 vw4Var = new vw4(context2, f6cVar2);
            this.b0 = vw4Var;
            vw4Var.setVisibility(8);
            vw4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final i84 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    w74 w74Var;
                    byte b = r2;
                    i84 i84Var = this.b;
                    switch (b) {
                        case 0:
                            i74 i74Var = i84Var.W;
                            d74 d74Var = i74Var.c;
                            int childCount = d74Var.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                ((uw4) d74Var.getChildAt(i6)).a(false, true);
                            }
                            i74Var.d = 0L;
                            i74Var.J.b.a(false, true);
                            i74Var.f();
                            return;
                        case 1:
                            d84 d84Var = i84Var.D0;
                            d74 d74Var2 = d84Var.c;
                            int childCount2 = d74Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((uw4) d74Var2.getChildAt(i7)).a(false, true);
                            }
                            d84Var.d = 0L;
                            d84Var.U.a.a(false, true);
                            d84Var.f();
                            return;
                        case 2:
                            j74 j74Var = i84Var.x1;
                            if (j74Var != null) {
                                j74Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = i84Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                w74Var = i84Var.c0;
                            } else if (currentItem == 1) {
                                w74Var = i84Var.s0;
                            } else {
                                w74Var = i84Var.K0;
                            }
                            if (w74Var != null) {
                                u74 u74Var = w74Var.d;
                                u74Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                u74Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                u74Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            j64Var.addView(vw4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(x(i5)) >= 255) {
            m7c.h(i5, f6cVar2, o64Var);
        }
        t64Var.G(true);
        o64Var.p(getEmojipacks());
        j64Var.addView(o64Var, zdf.c(36.0f, i));
        View view = new View(context2);
        this.S = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i6 = j6c.wf;
        m7c.h(i6, f6cVar2, view);
        t64 t64Var4 = t64Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, cm.h1(), 51);
        layoutParams.topMargin = cm.M(36.0f);
        j64Var.addView(view, layoutParams);
        tw4 tw4Var = new tw4(context2, f6cVar2);
        this.P = tw4Var;
        gfa gfaVar = new gfa(context2, f6cVar2, (byte) 16);
        this.O = gfaVar;
        gfaVar.setVisibility(8);
        gfaVar.addView(tw4Var, zdf.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        j64Var.addView(gfaVar, zdf.e(i, -2, 80));
        if (z2) {
            mba mbaVar = mba.b;
            if (z3) {
                m54 m54Var = new m54(this, context2);
                this.k0 = m54Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = m54Var;
                arrayList.add(obj2);
                n54 n54Var = new n54(this, context2);
                this.l0 = n54Var;
                b95Var.b(n54Var);
                n54Var.setClipToPadding(false);
                o74 o74Var = new o74(this);
                this.m0 = o74Var;
                n54Var.setLayoutManager(o74Var);
                n54Var.i(new o54(this));
                n54Var.setPadding(0, M, 0, cm.M(44.0f) + this.s2);
                ((r3b) n54Var.getItemAnimator()).m = false;
                n74 n74Var = new n74(this, context2, true, Integer.MAX_VALUE);
                this.r0 = n74Var;
                n54Var.setAdapter(n74Var);
                this.n0 = new n74(this, context2, false, 0);
                n54Var.setOnScrollListener(new h84(this, 2));
                n54Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final i84 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        i84 i84Var = this.b;
                        switch (b) {
                            case 0:
                                n03 e = n03.e();
                                v64 v64Var2 = i84Var.T;
                                i84Var.getMeasuredHeight();
                                return e.i(motionEvent, v64Var2, null, i84Var.j2, f6cVar2);
                            case 1:
                                return n03.e().i(motionEvent, i84Var.l0, i84Var.q0, i84Var.j2, f6cVar2);
                            default:
                                n03 e2 = n03.e();
                                s54 s54Var = i84Var.H0;
                                i84Var.getMeasuredHeight();
                                return e2.i(motionEvent, s54Var, i84Var.E0, i84Var.j2, f6cVar2);
                        }
                    }
                });
                ?? r12 = new pm9(this) {
                    public final i84 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void d(int i7, View view2) {
                        int i8;
                        String str;
                        byte b = r2;
                        i84 i84Var = this.b;
                        switch (b) {
                            case 0:
                                n54 n54Var2 = i84Var.l0;
                                n74 n74Var2 = i84Var.n0;
                                n74 n74Var3 = i84Var.r0;
                                if (i84Var.x1 != null) {
                                    n74Var3.getClass();
                                    ArrayList arrayList3 = n74Var3.y;
                                    if (n54Var2.getAdapter() == n74Var3) {
                                        if (i7 >= 0) {
                                            int i9 = n74Var3.L;
                                            if (i7 < i9) {
                                                i84Var.x1.u(view2, i84Var.m1.get(i7), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i9 > 0) {
                                                i8 = (i7 - i9) - 1;
                                            } else {
                                                i8 = i7;
                                            }
                                            if (i8 >= 0 && i8 < arrayList3.size()) {
                                                i84Var.x1.u(view2, arrayList3.get(i8), null, n74Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (n54Var2.getAdapter() == n74Var2 && i7 >= 0 && i7 < n74Var2.y.size()) {
                                        i84Var.x1.u(view2, n74Var2.y.get(i7), n74Var2.x, n74Var2.n, true, 0, 0);
                                        i84Var.W();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                gn9 adapter = i84Var.H0.getAdapter();
                                d84 d84Var = i84Var.D0;
                                if (adapter == d84Var) {
                                    str = d84Var.R;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof pkb) {
                                    pkb pkbVar = (pkb) view2;
                                    if (pkbVar.getSticker() != null && ug7.b4(pkbVar.getSticker()) && !ztc.h(k5.a(i84Var.g1).a).p()) {
                                        n03.e().n(pkbVar);
                                        return;
                                    }
                                    n03.e().k();
                                    if (!pkbVar.r) {
                                        pkbVar.r = true;
                                        pkbVar.n = 0.5f;
                                        pkbVar.y = 0L;
                                        okb okbVar = pkbVar.a;
                                        okbVar.setAlpha(0.5f * pkbVar.L);
                                        okbVar.invalidate();
                                        pkbVar.s = System.currentTimeMillis();
                                        pkbVar.invalidate();
                                        i84Var.x1.x(pkbVar, pkbVar.getSticker(), str2, pkbVar.getParentObject(), pkbVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.q0 = r12;
                n54Var.setOnItemClickListener((pm9) r12);
                m54Var.addView(n54Var, zdf.c(-1.0f, -1));
                p54 p54Var = new p54(this, context2);
                this.s0 = p54Var;
                m54Var.addView(p54Var, new FrameLayout.LayoutParams(-1, cm.h1() + M));
                r64 r64Var = new r64(this, context2, f6cVar2);
                this.t0 = r64Var;
                r64Var.setType(mbaVar);
                r64Var.setUnderlineHeight(cm.h1());
                r64Var.setIndicatorColor(x(i2));
                r64Var.setUnderlineColor(x(i6));
                m7c.h(i5, f6cVar2, r64Var);
                V();
                r64Var.setDelegate(new d54(this, (byte) 2));
                n74Var.F("", "", true, true, true);
            }
            q54 q54Var = new q54(this, context2, z5);
            this.B0 = q54Var;
            l47.d0(i3).D(0);
            l47.d0(i3).z();
            s54 s54Var = new s54(this, context2);
            this.H0 = s54Var;
            b95Var.b(s54Var);
            t54 t54Var = new t54(this);
            this.I0 = t54Var;
            s54Var.setLayoutManager(t54Var);
            t54Var.O = new u54(this);
            s54Var.setPadding(0, cm.M(36.0f), 0, cm.M(44.0f));
            s54Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = q54Var;
            arrayList.add(obj3);
            this.D0 = new d84(this, context2);
            a84 a84Var = new a84(this, context2);
            this.C0 = a84Var;
            s54Var.setAdapter(a84Var);
            s54Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final i84 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    i84 i84Var = this.b;
                    switch (b) {
                        case 0:
                            n03 e = n03.e();
                            v64 v64Var2 = i84Var.T;
                            i84Var.getMeasuredHeight();
                            return e.i(motionEvent, v64Var2, null, i84Var.j2, f6cVar2);
                        case 1:
                            return n03.e().i(motionEvent, i84Var.l0, i84Var.q0, i84Var.j2, f6cVar2);
                        default:
                            n03 e2 = n03.e();
                            s54 s54Var2 = i84Var.H0;
                            i84Var.getMeasuredHeight();
                            return e2.i(motionEvent, s54Var2, i84Var.E0, i84Var.j2, f6cVar2);
                    }
                }
            });
            ?? r4 = new pm9(this) {
                public final i84 b;

                {
                    this.b = this;
                }

                @Override
                public final void d(int i7, View view2) {
                    int i8;
                    String str;
                    byte b = r2;
                    i84 i84Var = this.b;
                    switch (b) {
                        case 0:
                            n54 n54Var2 = i84Var.l0;
                            n74 n74Var2 = i84Var.n0;
                            n74 n74Var3 = i84Var.r0;
                            if (i84Var.x1 != null) {
                                n74Var3.getClass();
                                ArrayList arrayList3 = n74Var3.y;
                                if (n54Var2.getAdapter() == n74Var3) {
                                    if (i7 >= 0) {
                                        int i9 = n74Var3.L;
                                        if (i7 < i9) {
                                            i84Var.x1.u(view2, i84Var.m1.get(i7), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i9 > 0) {
                                            i8 = (i7 - i9) - 1;
                                        } else {
                                            i8 = i7;
                                        }
                                        if (i8 >= 0 && i8 < arrayList3.size()) {
                                            i84Var.x1.u(view2, arrayList3.get(i8), null, n74Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (n54Var2.getAdapter() == n74Var2 && i7 >= 0 && i7 < n74Var2.y.size()) {
                                    i84Var.x1.u(view2, n74Var2.y.get(i7), n74Var2.x, n74Var2.n, true, 0, 0);
                                    i84Var.W();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            gn9 adapter = i84Var.H0.getAdapter();
                            d84 d84Var = i84Var.D0;
                            if (adapter == d84Var) {
                                str = d84Var.R;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof pkb) {
                                pkb pkbVar = (pkb) view2;
                                if (pkbVar.getSticker() != null && ug7.b4(pkbVar.getSticker()) && !ztc.h(k5.a(i84Var.g1).a).p()) {
                                    n03.e().n(pkbVar);
                                    return;
                                }
                                n03.e().k();
                                if (!pkbVar.r) {
                                    pkbVar.r = true;
                                    pkbVar.n = 0.5f;
                                    pkbVar.y = 0L;
                                    okb okbVar = pkbVar.a;
                                    okbVar.setAlpha(0.5f * pkbVar.L);
                                    okbVar.invalidate();
                                    pkbVar.s = System.currentTimeMillis();
                                    pkbVar.invalidate();
                                    i84Var.x1.x(pkbVar, pkbVar.getSticker(), str2, pkbVar.getParentObject(), pkbVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.E0 = r4;
            s54Var.setOnItemClickListener((pm9) r4);
            m7c.l(s54Var, 21, i5, f6cVar2);
            q54Var.addView(s54Var);
            this.e0 = new f87(s54Var, t54Var);
            v54 v54Var = new v54(this, context2);
            this.K0 = v54Var;
            q54Var.addView(v54Var, new FrameLayout.LayoutParams(-1, cm.h1() + M));
            vw4 vw4Var2 = new vw4(context2, f6cVar2);
            this.L0 = vw4Var2;
            vw4Var2.setVisibility(8);
            vw4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final i84 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    w74 w74Var;
                    byte b = r2;
                    i84 i84Var = this.b;
                    switch (b) {
                        case 0:
                            i74 i74Var = i84Var.W;
                            d74 d74Var = i74Var.c;
                            int childCount = d74Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((uw4) d74Var.getChildAt(i62)).a(false, true);
                            }
                            i74Var.d = 0L;
                            i74Var.J.b.a(false, true);
                            i74Var.f();
                            return;
                        case 1:
                            d84 d84Var = i84Var.D0;
                            d74 d74Var2 = d84Var.c;
                            int childCount2 = d74Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((uw4) d74Var2.getChildAt(i7)).a(false, true);
                            }
                            d84Var.d = 0L;
                            d84Var.U.a.a(false, true);
                            d84Var.f();
                            return;
                        case 2:
                            j74 j74Var = i84Var.x1;
                            if (j74Var != null) {
                                j74Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = i84Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                w74Var = i84Var.c0;
                            } else if (currentItem == 1) {
                                w74Var = i84Var.s0;
                            } else {
                                w74Var = i84Var.K0;
                            }
                            if (w74Var != null) {
                                u74 u74Var = w74Var.d;
                                u74Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                u74Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                u74Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            q54Var.addView(vw4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            w54 w54Var = new w54(this, context2, f6cVar2, eVar, z10);
            this.F0 = w54Var;
            w54Var.setDragEnabled(true);
            w54Var.setWillNotDraw(false);
            w54Var.setType(mbaVar);
            w54Var.setUnderlineHeight(s54Var.canScrollVertically(-1) ? cm.h1() : 0);
            w54Var.setIndicatorColor(x(i2));
            w54Var.setUnderlineColor(x(i6));
            if (viewGroup != null && z10) {
                x54 x54Var = new x54(this, context2);
                this.G0 = x54Var;
                x54Var.addView(w54Var, zdf.e(-1, 36, 51));
                viewGroup.addView(x54Var, zdf.c(-2.0f, -1));
            } else {
                q54Var.addView(w54Var, zdf.e(-1, 36, 51));
            }
            X(true);
            w54Var.setDelegate(new d54(this, (byte) 4));
            s54Var.setOnScrollListener(new h84(this, 0));
            tw4 tw4Var2 = new tw4(context2, f6cVar2);
            this.R = tw4Var2;
            gfa gfaVar2 = new gfa(context2, f6cVar2, (byte) 16);
            this.Q = gfaVar2;
            gfaVar2.setVisibility(8);
            gfaVar2.addView(tw4Var2, zdf.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            q54Var.addView(gfaVar2, zdf.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        y54 y54Var = new y54(this, context2);
        this.h = y54Var;
        y54Var.b(new u85(b95Var, y54Var));
        y54Var.setOverScrollMode(2);
        c74 c74Var = new c74(this);
        this.P0 = c74Var;
        y54Var.setAdapter(c74Var);
        z54 z54Var = new z54(this, context2);
        this.y = z54Var;
        z54Var.setHapticFeedbackEnabled(true);
        z54Var.setImageResource(2131232770);
        int t = z7 ? t(0.6f) : x(j6c.Df);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        z54Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        z54Var.setScaleType(scaleType);
        z54Var.setContentDescription(on6.M0(2131754916, null));
        z54Var.setFocusable(true);
        z54Var.setOnClickListener(new Object());
        nkf.a(z54Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (cm.h1() / cm.p) + 40.0f));
        } else {
            addView(frameLayout, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, cm.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, zdf.e(-1, 48, 80));
            frameLayout3.addView(z54Var, zdf.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.H = imageView;
                imageView.setImageResource(2131232773);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(j6c.Df), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(on6.M0(2131745093, null));
                nkf.a(imageView);
                frameLayout3.addView(imageView, zdf.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final i84 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        w74 w74Var;
                        byte b = r2;
                        i84 i84Var = this.b;
                        switch (b) {
                            case 0:
                                i74 i74Var = i84Var.W;
                                d74 d74Var = i74Var.c;
                                int childCount = d74Var.getChildCount();
                                for (int i62 = 0; i62 < childCount; i62++) {
                                    ((uw4) d74Var.getChildAt(i62)).a(false, true);
                                }
                                i74Var.d = 0L;
                                i74Var.J.b.a(false, true);
                                i74Var.f();
                                return;
                            case 1:
                                d84 d84Var = i84Var.D0;
                                d74 d74Var2 = d84Var.c;
                                int childCount2 = d74Var2.getChildCount();
                                for (int i7 = 0; i7 < childCount2; i7++) {
                                    ((uw4) d74Var2.getChildAt(i7)).a(false, true);
                                }
                                d84Var.d = 0L;
                                d84Var.U.a.a(false, true);
                                d84Var.f();
                                return;
                            case 2:
                                j74 j74Var = i84Var.x1;
                                if (j74Var != null) {
                                    j74Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = i84Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    w74Var = i84Var.c0;
                                } else if (currentItem == 1) {
                                    w74Var = i84Var.s0;
                                } else {
                                    w74Var = i84Var.K0;
                                }
                                if (w74Var != null) {
                                    u74 u74Var = w74Var.d;
                                    u74Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    u74Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    u74Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            aa8 aa8Var = new aa8(context2, f6cVar2);
            this.x = aa8Var;
            aa8Var.setViewPager(y54Var);
            aa8Var.setShouldExpand(false);
            aa8Var.setIndicatorHeight(cm.M(3.0f));
            aa8Var.setIndicatorColor(lq2.o(x(j6c.Af), 20));
            aa8Var.setUnderlineHeight(0);
            aa8Var.setTabPaddingLeftRight(cm.M(11.0f));
            aa8Var.setPadding(cm.M(4.0f), cm.M(11.0f), cm.M(4.0f), cm.M(11.0f));
            frameLayout3.addView(aa8Var, zdf.e(-2, 48, 81));
            aa8Var.setOnPageChangeListener(new b64(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.I = imageView2;
            imageView2.setImageResource(2131232772);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(j6c.Df), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(on6.M0(2131745440, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, zdf.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final i84 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    w74 w74Var;
                    byte b = r2;
                    i84 i84Var = this.b;
                    switch (b) {
                        case 0:
                            i74 i74Var = i84Var.W;
                            d74 d74Var = i74Var.c;
                            int childCount = d74Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((uw4) d74Var.getChildAt(i62)).a(false, true);
                            }
                            i74Var.d = 0L;
                            i74Var.J.b.a(false, true);
                            i74Var.f();
                            return;
                        case 1:
                            d84 d84Var = i84Var.D0;
                            d74 d74Var2 = d84Var.c;
                            int childCount2 = d74Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((uw4) d74Var2.getChildAt(i7)).a(false, true);
                            }
                            d84Var.d = 0L;
                            d84Var.U.a.a(false, true);
                            d84Var.f();
                            return;
                        case 2:
                            j74 j74Var = i84Var.x1;
                            if (j74Var != null) {
                                j74Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = i84Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                w74Var = i84Var.c0;
                            } else if (currentItem == 1) {
                                w74Var = i84Var.s0;
                            } else {
                                w74Var = i84Var.K0;
                            }
                            if (w74Var != null) {
                                u74 u74Var = w74Var.d;
                                u74Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                u74Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                u74Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, zdf.d(56, 48.0f, (on6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            w2a f0 = j6c.f0(cm.M(56.0f), x(i5), x(i5));
            nkf.a(z54Var);
            z54Var.setPadding(0, 0, cm.M(2.0f), 0);
            z54Var.setBackground(f0);
            z54Var.setContentDescription(on6.M0(2131754916, null));
            z54Var.setFocusable(true);
            frameLayout3.addView(z54Var, zdf.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(y54Var, 0, zdf.e(-1, -1, 51));
        ac acVar = new ac(context2, (byte) 18);
        this.R0 = acVar;
        int M2 = cm.M(6.0f);
        int i7 = j6c.bg;
        ShapeDrawable Y = j6c.Y(M2, x(i7));
        i7c M3 = m7c.M(i7);
        acVar.setBackground(Y);
        m7c.j(acVar, Y, M3, null, f6cVar2);
        m7c.X(acVar, j6c.ag, f6cVar2);
        acVar.setPadding(cm.M(12.0f), cm.M(7.0f), cm.M(12.0f), cm.M(7.0f));
        acVar.setGravity(16);
        acVar.setTextSize(1, 14.0f);
        acVar.setVisibility(4);
        addView(acVar, zdf.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.G1 = cm.M(cm.R1() ? 40.0f : 32.0f);
        Field field = x24.f;
        x24 x24Var = new x24(new w24(context2, f6cVar2));
        Field field2 = x24.f;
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
            x24.f = field2;
        }
        if (field2 != null) {
            try {
                x24Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(x24Var);
                x24.f.set(x24Var, x24.g);
            } catch (Exception unused3) {
                x24Var.a = null;
            }
        }
        this.F1 = x24Var;
        x24Var.c.setOnSelectionUpdateListener(new ob2(this, (byte) 24));
        this.E1 = ep7.d1().getInt("selected_page", 0);
        HashMap hashMap = m14.h;
        if (!m14.k) {
            m14.k = true;
            SharedPreferences d1 = ep7.d1();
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
                    m14.s();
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
                        String[] strArr2 = m14.o;
                        if (i12 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i12], Integer.valueOf(strArr2.length - i12));
                        i12++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    m14.s();
                }
                m14.t();
            } catch (Exception e) {
                pj4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        m14.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z11 = true;
                pj4.g(e2, true);
                t64Var2 = t64Var4;
            }
        }
        t64Var2 = t64Var4;
        z11 = true;
        t64Var2.F(false);
        G(z11, z2, z3, false);
        if (Build.VERSION.SDK_INT >= 31) {
            jw3 jw3Var = new jw3(false);
            this.m2 = jw3Var;
            b95Var.a(jw3Var);
            ca5 ca5Var = new ca5(null);
            ca5Var.f = y95Var;
            ca5Var.d = jw3Var;
            ca5Var.e = -2;
            jn0Var = new jn0(ca5Var, ca5Var, ca5Var);
            jn0Var.k = true;
            int M4 = cm.M(fk6.e(262144) ? 8.0f : 48.0f);
            jn0Var.d = M4;
            jn0Var.e = M4;
            jn0Var.j = b95Var;
        } else {
            y95 y95Var3 = y95Var;
            jn0Var = new jn0(y95Var3, y95Var3, y95Var3);
            jn0Var.j = b95Var;
            this.m2 = null;
        }
        this.n2 = new uc0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(jn0Var);
        b95Var.i(this);
        b95Var.a = new d54(this, (byte) 0);
    }

    public static String c(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (fv2.c(str) != null) {
            if (fv2.c(str) == null) {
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
        if (m14.b(str)) {
            str = xv2.n(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = xv2.n(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = xv2.n(3, 0, str);
        } else {
            str3 = null;
        }
        String i = y40.i(str, str2);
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
        v74 v74Var;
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
        y54 y54Var = this.h;
        if (i != 0 && !z && this.e.size() != 1) {
            int i2 = this.E1;
            if (i2 == 1) {
                J(false, false);
                if (!this.y0 && !this.z0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                P(z3, false);
                if (y54Var.getCurrentItem() != 2) {
                    y54Var.x(2, false);
                }
                w54 w54Var = this.F0;
                if (w54Var != null) {
                    this.W0 = true;
                    int i3 = this.K1;
                    if (i3 >= 0) {
                        w54Var.m(i3);
                    } else {
                        int i4 = this.J1;
                        if (i4 >= 0) {
                            w54Var.m(i4);
                        } else {
                            w54Var.m(this.I1);
                        }
                    }
                    this.W0 = false;
                    this.I0.g1(0, 0);
                }
            } else if (i2 == 2) {
                J(false, false);
                P(false, false);
                if (y54Var.getCurrentItem() != 1) {
                    y54Var.x(1, false);
                }
                r64 r64Var = this.t0;
                if (r64Var != null) {
                    r64Var.m(0);
                }
                p54 p54Var = this.s0;
                if (p54Var != null && (v74Var = p54Var.r) != null) {
                    v74Var.P1(null);
                }
            }
        } else {
            J(true, false);
            P(false, false);
            if (y54Var.getCurrentItem() != 0) {
                y54Var.x(0, !z);
            }
            if (z2) {
                cm.g3(new c54(this, (byte) 3), 350L);
            }
        }
        K(true);
    }

    public final void B() {
        a84 a84Var = this.C0;
        if (a84Var != null) {
            a84Var.f();
        }
        d84 d84Var = this.D0;
        if (d84Var != null) {
            d84Var.f();
        }
        if (n03.e().E) {
            n03.e().b();
        }
        n03.e().k();
    }

    public final void C(int i) {
        j74 j74Var = this.x1;
        if ((j74Var != null && j74Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView w = w(i);
        this.U0[i] = 0;
        w.setTranslationY(0.0f);
    }

    public final void D(int i, int i2) {
        k64 k64Var = this.U;
        View m = k64Var.m(i);
        int K0 = k64Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > k64Var.J * 9.0f) || !hwa.c()) {
            if (k64Var.K0() < i) {
                i3 = 0;
            }
            f87 f87Var = this.f0;
            f87Var.b = i3;
            f87Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        x14 x14Var = new x14((byte) 1, this.T.getContext(), this);
        x14Var.a = i;
        x14Var.p = i2;
        k64Var.v0(x14Var);
    }

    public final void E(int i, int i2) {
        t54 t54Var = this.I0;
        View m = t54Var.m(i);
        int K0 = t54Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (t54Var.K0() < i) {
                i3 = 0;
            }
            f87 f87Var = this.e0;
            f87Var.b = i3;
            f87Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        this.H0.E0(i);
    }

    public final void F(r74 r74Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        j74 j74Var;
        d51 d51Var;
        if (r74Var != null) {
            if (r74Var.getSpan() != null) {
                if (this.x1 != null) {
                    long j = r74Var.getSpan().documentId;
                    TLRPC.Document document = r74Var.getSpan().document;
                    w64 w64Var = r74Var.e;
                    if (w64Var != null && w64Var.i) {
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
                            w64 w64Var2 = (w64) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = w64Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) w64Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) w64Var2.c.get(i2);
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
                        document = rm.e(i3, j);
                    }
                    if (document != null) {
                        str4 = ug7.U(document);
                    } else {
                        str4 = null;
                    }
                    if (!ug7.r3(document) && !ztc.h(i3).p() && (((j74Var = this.x1) == null || !j74Var.h()) && !this.Y0 && !z)) {
                        K(false);
                        e eVar = this.c2;
                        if (eVar != null) {
                            d51Var = d51.b0(eVar);
                        } else {
                            d51Var = new d51(this.r, this.d2);
                        }
                        if (!this.k2 && eVar != null) {
                            d51Var.K(2131624201, cm.V2(on6.M0(2131743385, null)), on6.M0(2131747423, null), new c54(this, (byte) 5)).j();
                        } else {
                            d51Var.r(document, cm.V2(on6.M0(2131743386, null)), on6.M0(2131746641, null), new c54(this, (byte) 4)).j();
                        }
                        this.k2 = !this.k2;
                        return;
                    }
                    this.F2 = SystemClock.elapsedRealtime();
                    K(true);
                    d("animated_" + j);
                    this.x1.w(j, document, str4, r74Var.b);
                    return;
                }
                return;
            }
            this.F2 = SystemClock.elapsedRealtime();
            K(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) r74Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!r74Var.b && (str3 = (String) m14.j.get(str2)) != null) {
                    str2 = c(str2, str3);
                }
                d(str2);
                j74 j74Var2 = this.x1;
                if (j74Var2 != null) {
                    j74Var2.m(m14.c(str2));
                    return;
                }
                return;
            }
            j74 j74Var3 = this.x1;
            if (j74Var3 != null) {
                j74Var3.m(m14.c(str));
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
            if (((e84) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((e84) arrayList2.get(i));
            }
            if (((e84) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((e84) arrayList2.get(i));
            }
            if (((e84) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((e84) arrayList2.get(i));
            }
            i++;
        }
        aa8 aa8Var = this.x;
        if (aa8Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            cm.W3(aa8Var, z5, 1.0f, true, z4);
        }
        y54 y54Var = this.h;
        if (y54Var != null) {
            y54Var.setAdapter(null);
            y54Var.setAdapter(this.P0);
            if (aa8Var != null) {
                aa8Var.setViewPager(y54Var);
            }
        }
    }

    public final void H(final tw4 tw4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        d84 d84Var;
        i74 i74Var;
        if (stickerSet != null) {
            if (!z || (i74Var = this.W) == null || i74Var.d == stickerSet.id) {
                if (!z && (d84Var = this.D0) != null && d84Var.d != stickerSet.id) {
                    return;
                }
                final boolean D0 = l47.d0(this.g1).D0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (D0) {
                    if (z3) {
                        G = on6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = on6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = on6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = on6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = on6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = on6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                tw4Var.i(G, z2, true);
                tw4Var.p0.a(!D0, z2);
                tw4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        i84 i84Var = i84.this;
                        l47 d0 = l47.d0(i84Var.g1);
                        Context context = i84Var.getContext();
                        if (D0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = i84Var.c2;
                        FrameLayout frameLayout = i84Var.s;
                        tw4 tw4Var2 = tw4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        d0.j2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new una(i84Var, tw4Var2, tLObject2, stickerSet2, document2, z6), false);
                        i84Var.H(tw4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void I(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        aa8 aa8Var = this.x;
        if (aa8Var != null) {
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
            LinearLayout linearLayout = aa8Var.d;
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
                y54 y54Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && y54Var.getCurrentItem() != 0) {
                        J(true, true);
                        P(false, true);
                        y54Var.x(0, false);
                    }
                } else if (i2 != 0 && y54Var.getCurrentItem() != 1) {
                    J(false, true);
                    P(false, true);
                    y54Var.x(1, false);
                }
            }
        }
    }

    public final void J(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        z54 z54Var = this.y;
        Object tag = z54Var.getTag();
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
            z54Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    z54Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.J = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(z54Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(z54Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(z54Var, View.SCALE_Y, f5));
                this.J.setDuration(200L);
                this.J.setInterpolator(i83.g);
                this.J.addListener(new g64(this, z, (byte) 0));
                this.J.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            z54Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            z54Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            z54Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            z54Var.setVisibility(i);
        }
    }

    public final void K(boolean z) {
        Integer num;
        this.L = 0.0f;
        j74 j74Var = this.x1;
        if (j74Var != null && j74Var.z()) {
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

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            v54 v54Var = this.K0;
            v54Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            v54Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            vw4 vw4Var = this.L0;
            vw4Var.setAlpha(f4);
            vw4Var.setTranslationY((-cm.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            vw4Var.setVisibility(i5);
            gfa gfaVar = this.Q;
            gfaVar.setAlpha(f4);
            gfaVar.setTranslationY(cm.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            gfaVar.setVisibility(i6);
            R();
            this.B0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            k54 k54Var = this.c0;
            k54Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            k54Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            vw4 vw4Var2 = this.b0;
            vw4Var2.setAlpha(f6);
            vw4Var2.setTranslationY((-cm.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            vw4Var2.setVisibility(i3);
            gfa gfaVar2 = this.O;
            gfaVar2.setAlpha(f6);
            gfaVar2.setTranslationY(cm.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            gfaVar2.setVisibility(i6);
            R();
            this.N.invalidate();
        }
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
            this.d0.setInterpolator(i83.g);
            this.d0.addListener(new bk2(this, (byte) 20));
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
            tg5 u = u(i);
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
        TLRPC.Chat M0 = ep7.s1(this.g1).M0(Long.valueOf(this.y1));
        if (M0 != null) {
            ac acVar = this.R0;
            if (z) {
                if (!dg2.N(M0) && (tL_chatBannedRights = M0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.c2;
                    if (!(eVar instanceof zw1) || !((zw1) eVar).b5()) {
                        if (z2) {
                            acVar.setText(on6.M0(2131749248, null));
                        } else if (z3) {
                            acVar.setText(on6.M0(2131749247, null));
                        } else {
                            acVar.setText(on6.M0(2131749241, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = M0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (cm.E1(tL_chatBannedRights2)) {
                        if (z2) {
                            acVar.setText(on6.M0(2131753928, null));
                        } else if (z3) {
                            acVar.setText(on6.M0(2131753954, null));
                        } else {
                            acVar.setText(on6.M0(2131753919, null));
                        }
                    } else {
                        if (z2) {
                            acVar.setText(on6.a0("AttachPlainRestricted", null, 2131753929, on6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            acVar.setText(on6.a0("AttachGifRestricted", null, 2131753955, on6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            acVar.setText(on6.a0("AttachStickersRestricted", null, 2131753920, on6.v(tL_chatBannedRights3.until_date)));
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
                translationY = cm.M(12.0f);
            } else {
                translationY = acVar.getTranslationY();
                f2 = cm.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(acVar, View.TRANSLATION_Y, translationY, f2));
            i54 i54Var = this.S2;
            if (i54Var != null) {
                cm.r(i54Var);
            }
            if (z) {
                i54 i54Var2 = new i54(this, z2, z3, (byte) 0);
                this.S2 = i54Var2;
                cm.g3(i54Var2, 3500L);
            }
            this.R2.setDuration(320L);
            this.R2.setInterpolator(i83.h);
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
                this.K.setInterpolator(i83.g);
                this.K.addListener(new g64(this, z, (byte) 1));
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
        n54 n54Var = this.l0;
        if (n54Var != null) {
            int childCount = n54Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = n54Var.getChildAt(i);
                if (childAt instanceof r03) {
                    ImageReceiver photoImage = ((r03) childAt).getPhotoImage();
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
            if ((!cm.E && ((eVar = this.c2) == null || !eVar.isInBubbleMode())) || this.Z0) {
                M = view.getHeight();
            } else {
                M = cm.M(1.0f);
            }
            float f2 = f - M;
            int i = (this.t2 > 0.0f ? 1 : (this.t2 == 0.0f ? 0 : -1));
            FrameLayout frameLayout = this.n;
            if (i >= 0) {
                f2 += getMeasuredHeight() - this.t2;
            } else if (frameLayout.getTop() - f2 < 0.0f || !this.z2) {
                f2 = 0.0f;
            }
            float X1 = (-f2) + cm.X1(this.G2.e, cm.M(50.0f), -this.s2);
            frameLayout.setTranslationY(X1);
            if (this.h0) {
                this.r.setTranslationY(X1);
            }
        }
    }

    public final void S() {
        w74 w74Var;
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
        q44 q44Var;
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
        } else if (!cm.E && !this.R1) {
            int i = j6c.tf;
            setBackgroundColor(x(i));
            if (this.h0) {
                view.setBackgroundColor(x(i));
            }
        } else {
            Drawable background = getBackground();
            int x16 = x(j6c.tf);
            if (background != null && (background != this.I2 || x16 != this.J2)) {
                this.I2 = background;
                this.J2 = x16;
                background.setColorFilter(new PorterDuffColorFilter(x16, PorterDuff.Mode.MULTIPLY));
            }
        }
        o64 o64Var = this.M;
        if (o64Var != null) {
            if (this.y0) {
                o64Var.setBackgroundColor(x(j6c.tf));
                this.S.setBackgroundColor(x(j6c.wf));
            } else {
                o64Var.setBackground(null);
            }
        }
        x24 x24Var = this.F1;
        if (x24Var != null) {
            x24Var.c.a();
        }
        int i2 = 0;
        while (true) {
            w74Var = this.c0;
            z = this.l2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                w74Var = this.K0;
            } else if (i2 != 1) {
                w74Var = this.s0;
            }
            if (w74Var != null) {
                u74 u74Var = w74Var.d;
                FrameLayout frameLayout = w74Var.n;
                boolean z4 = this.y0;
                View view2 = w74Var.f;
                if (z4) {
                    view2.setBackgroundColor(x(j6c.tf));
                } else {
                    view2.setBackground(null);
                }
                w74Var.e.setBackgroundColor(x(j6c.wf));
                uca ucaVar = w74Var.c;
                if (z) {
                    x12 = t(0.4f);
                } else {
                    x12 = x(j6c.vf);
                }
                ucaVar.a(x12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    x13 = t(0.06f);
                } else {
                    x13 = x(j6c.uf);
                }
                j6c.A1(x13, background2);
                frameLayout.invalidate();
                if (z) {
                    x14 = t(0.45f);
                } else {
                    x14 = x(j6c.vf);
                }
                u74Var.setHintTextColor(x14);
                if (z) {
                    x15 = t(0.8f);
                } else {
                    x15 = x(j6c.A6);
                }
                u74Var.setTextColor(x15);
            }
            i2++;
        }
        Paint paint = this.w1;
        if (paint != null) {
            paint.setColor(x(j6c.Mf));
        }
        v64 v64Var = this.T;
        if (v64Var != null) {
            v64Var.setGlowColor(x(j6c.tf));
        }
        s54 s54Var = this.H0;
        if (s54Var != null) {
            s54Var.setGlowColor(x(j6c.tf));
        }
        w54 w54Var = this.F0;
        if (w54Var != null) {
            w54Var.setIndicatorColor(x(j6c.Cf));
            w54Var.setUnderlineColor(x(j6c.wf));
            if (this.y0) {
                w54Var.setBackgroundColor(x(j6c.tf));
            } else {
                w54Var.setBackground(null);
            }
        }
        r64 r64Var = this.t0;
        if (r64Var != null) {
            r64Var.setIndicatorColor(x(j6c.Cf));
            r64Var.setUnderlineColor(x(j6c.wf));
            if (this.y0) {
                r64Var.setBackgroundColor(x(j6c.tf));
            } else {
                r64Var.setBackground(null);
            }
        }
        if (z) {
            x = t(0.6f);
        } else {
            x = x(j6c.Df);
        }
        if (x != this.K2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.K2 = x;
        z54 z54Var = this.y;
        if (z54Var != null) {
            if (z2) {
                z54Var.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
            }
            if (w74Var == null) {
                Drawable background3 = z54Var.getBackground();
                int i3 = j6c.tf;
                j6c.F1(background3, x(i3), false);
                j6c.F1(z54Var.getBackground(), x(i3), true);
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
                ((ShapeDrawable) acVar.getBackground()).getPaint().setColor(x(j6c.bg));
                acVar.invalidate();
            }
            acVar.setTextColor(x(j6c.ag));
        }
        n74 n74Var = this.n0;
        if (n74Var != null) {
            p74 p74Var = n74Var.e;
            int i4 = j6c.xf;
            int x17 = x(i4);
            if (x17 != this.L2) {
                this.L2 = x17;
                p74Var.a.setColorFilter(new PorterDuffColorFilter(x17, PorterDuff.Mode.MULTIPLY));
            }
            p74Var.b.setTextColor(x(i4));
            p74Var.c.setProgressColor(x(j6c.b6));
        }
        int x18 = x(j6c.xi);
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
                x10 = x(j6c.zf);
            }
            j6c.C1(drawable, x10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                x11 = t(0.8f);
            } else {
                x11 = x(j6c.Af);
            }
            j6c.C1(drawable2, x11, true);
            i5++;
        }
        if (o64Var != null && (q44Var = o64Var.y) != null) {
            q44Var.d();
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
                x8 = x(j6c.yf);
            }
            j6c.C1(drawable3, x8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                x9 = t(0.8f);
            } else {
                x9 = x(j6c.Af);
            }
            j6c.C1(drawable4, x9, true);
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
                x6 = x(j6c.yf);
            }
            j6c.C1(drawable5, x6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                x7 = t(0.8f);
            } else {
                x7 = x(j6c.Af);
            }
            j6c.C1(drawable6, x7, true);
            i7++;
        }
        y5c y5cVar = this.e2;
        if (y5cVar != null) {
            if (z) {
                x4 = t(0.4f);
            } else {
                x4 = x(j6c.zf);
            }
            j6c.C1(y5cVar, x4, false);
            if (z) {
                x5 = t(0.8f);
            } else {
                x5 = x(j6c.Af);
            }
            j6c.C1(y5cVar, x5, true);
        }
        y5c y5cVar2 = this.f2;
        if (y5cVar2 != null) {
            if (z) {
                x2 = t(0.4f);
            } else {
                x2 = x(j6c.Cf);
            }
            j6c.C1(y5cVar2, x2, false);
            if (z) {
                x3 = t(0.8f);
            } else {
                x3 = x(j6c.Cf);
            }
            j6c.C1(y5cVar2, x3, true);
        }
    }

    public final void T() {
        v64 v64Var = this.T;
        if (v64Var != null) {
            for (int i = 0; i < v64Var.getChildCount(); i++) {
                View childAt = v64Var.getChildAt(i);
                if (childAt instanceof a74) {
                    ((a74) childAt).a(true);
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
                t64 t64Var = this.V;
                int i4 = t64Var.c;
                ArrayList arrayList = t64Var.y;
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
                        String[][] strArr = f34.e;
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
                        ArrayList<w64> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                w64 w64Var = (w64) this.u1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = w64Var.b.id;
                                    if (j == j2 && (!w64Var.g || (!w64Var.f && !this.t1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = f34.a;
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
        v74 v74Var;
        int i2;
        boolean z3;
        boolean z4;
        r64 r64Var = this.t0;
        int currentPosition = r64Var.getCurrentPosition();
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
        r64Var.d(false);
        this.v0 = -2;
        this.w0 = -2;
        this.x0 = -2;
        Drawable[] drawableArr = this.d1;
        if (!isEmpty) {
            this.v0 = 0;
            r64Var.b(0, drawableArr[0]).setContentDescription(on6.M0(2131745970, null));
            i = 1;
        } else {
            i = 0;
        }
        this.w0 = i;
        r64Var.b(1, drawableArr[1]).setContentDescription(on6.M0(2131750793, null));
        this.x0 = i + 1;
        Typeface typeface = cm.a;
        int i4 = this.g1;
        ArrayList arrayList = ep7.s1(i4).D3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            i14 g = m14.g(str);
            if (g != null) {
                TLRPC.Document V = l47.d0(i4).V(str);
                String l = le9.l(i5 + 3, "tab");
                int i6 = r64Var.y;
                r64Var.y = i6 + 1;
                nlb nlbVar = (nlb) r64Var.n.get(l);
                if (nlbVar != null) {
                    r64Var.g(l, nlbVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    nlbVar = new nlb(r64Var.getContext(), 2);
                    nlbVar.setFocusable(true);
                    nlbVar.setOnClickListener(new b19(r64Var, (byte) 17));
                    nlbVar.setExpanded(r64Var.j0);
                    nlbVar.a(r64Var.m0);
                    r64Var.e.addView(nlbVar, i6);
                }
                nlbVar.d = false;
                nlbVar.setTag(2131296463, Integer.valueOf(i6));
                nlbVar.setTag(2131296593, g);
                nlbVar.setTag(2131296587, V);
                if (i6 == r64Var.H) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                nlbVar.setSelected(z4);
                r64Var.h.put(l, nlbVar);
                nlbVar.setContentDescription(str);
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
        r64Var.h();
        r64Var.q();
        if (z && isEmpty) {
            r64Var.m(this.w0);
            p54 p54Var = this.s0;
            if (p54Var != null && (v74Var = p54Var.r) != null) {
                v74Var.P1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = c2d.a;
        if (r64Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    r64Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                r64Var.k(i7 - 1, 0);
            }
        }
    }

    public final void W() {
        n74 n74Var;
        int size = this.m1.size();
        long p = l47.p(Integer.MAX_VALUE, this.m1);
        ArrayList arrayList = new ArrayList(l47.d0(this.g1).m0);
        this.m1 = arrayList;
        long p2 = l47.p(Integer.MAX_VALUE, arrayList);
        if ((this.t0 != null && size == 0 && !this.m1.isEmpty()) || (size != 0 && this.m1.isEmpty())) {
            V();
        }
        if ((size != this.m1.size() || p != p2) && (n74Var = this.r0) != null) {
            n74Var.f();
        }
    }

    public final void X(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        f6c f6cVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final w54 w54Var = this.F0;
        if (w54Var != null) {
            y6c y6cVar = w54Var.e;
            if (w54Var.s != null) {
                return;
            }
            this.J1 = -2;
            this.K1 = -2;
            this.L1 = -2;
            this.M1 = -2;
            final byte b2 = 0;
            this.i0 = false;
            this.I1 = 0;
            int currentPosition = w54Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.C1.size() != 0 || this.D1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            w54Var.d(z2);
            int i2 = this.g1;
            l47 d0 = l47.d0(i2);
            SharedPreferences sharedPreferences = ep7.s1(i2).e4;
            ArrayList arrayList3 = this.q1;
            arrayList3.clear();
            ArrayList arrayList4 = d0.w0[0];
            int size = arrayList4.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList4.get(i3);
                if (!d0.D0(stickerSetCovered.set.id, true)) {
                    arrayList3.add(stickerSetCovered);
                }
            }
            g84 g84Var = this.J0;
            if (g84Var != null) {
                g84Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.c1;
            f6c f6cVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (d0.y0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                nlb c = w54Var.c(i, drawableArr[i]);
                c.h.setText(on6.M0(2131750790, null));
                c.setContentDescription(on6.M0(2131750792, null));
                int i4 = this.I1;
                this.L1 = i4;
                this.I1 = i4 + 1;
            }
            if (!this.o1.isEmpty()) {
                int i5 = this.I1;
                this.K1 = i5;
                this.I1 = i5 + 1;
                nlb c2 = w54Var.c(1, drawableArr[1]);
                c2.h.setText(on6.M0(2131750797, null));
                c2.setContentDescription(on6.M0(2131750800, null));
            }
            if (!this.n1.isEmpty()) {
                int i6 = this.I1;
                this.J1 = i6;
                this.I1 = i6 + 1;
                nlb c3 = w54Var.c(0, drawableArr[0]);
                c3.h.setText(on6.M0(2131745969, null));
                c3.setContentDescription(on6.M0(2131745970, null));
            }
            ArrayList arrayList5 = this.h1;
            arrayList5.clear();
            this.l1 = null;
            this.j1 = -1;
            this.i1 = -10;
            ArrayList arrayList6 = this.H2;
            if (arrayList6 == null || z) {
                arrayList6 = new ArrayList(d0.t0(0));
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
            ArrayList w0 = ep7.s1(i2).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.N1 != null) {
                long j4 = ep7.s1(i2).e4.getLong("group_hide_stickers_" + this.N1.id, -1L);
                TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(this.N1.id));
                if (M0 != null && this.N1.stickerset != null && dg2.N(M0)) {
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
                    TLRPC.TL_messages_stickerSet a0 = d0.a0(stickerSet4);
                    if (a0 != null && (arrayList = a0.documents) != null && !arrayList.isEmpty() && a0.set != null) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet3.documents = a0.documents;
                        tL_messages_stickerSet3.packs = a0.packs;
                        tL_messages_stickerSet3.set = a0.set;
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
                    TLRPC.Chat M02 = ep7.s1(i2).M0(Long.valueOf(this.N1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.i0 = true;
                        String str = "chat" + M02.id;
                        int i10 = w54Var.y;
                        w54Var.y = i10 + 1;
                        nlb nlbVar = (nlb) w54Var.n.get(str);
                        if (nlbVar != null) {
                            w54Var.g(str, nlbVar, i10);
                        } else {
                            nlbVar = new nlb(w54Var.getContext(), b2);
                            nlbVar.setFocusable(true);
                            nlbVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    w54 w54Var2 = w54Var;
                                    switch (b3) {
                                        case 0:
                                            w54Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            w54Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            y6cVar.addView(nlbVar, i10);
                            nlbVar.x = true;
                            ld0 ld0Var = new ld0(f6cVar2);
                            ld0Var.s(cm.M(14.0f));
                            ld0Var.p(M02);
                            int i11 = w54Var.a;
                            xf0 xf0Var = nlbVar.e;
                            xf0Var.setLayerNum(i11);
                            xf0Var.g(M02, ld0Var);
                            xf0Var.setAspectFit(true);
                            nlbVar.setExpanded(w54Var.j0);
                            nlbVar.a(w54Var.m0);
                            nlbVar.h.setText(M02.title);
                        }
                        nlbVar.d = true;
                        nlbVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == w54Var.H) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        nlbVar.setSelected(z5);
                        w54Var.h.put(str, nlbVar);
                    }
                    b = 0;
                    f6cVar = null;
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
                    Object x = kj4.x(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (x == null || tL_messages_stickerSet5.set.gifs) {
                        x = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = w54Var.y;
                    w54Var.y = i13 + 1;
                    nlb nlbVar2 = (nlb) w54Var.n.get(str2);
                    if (nlbVar2 != null) {
                        w54Var.g(str2, nlbVar2, i13);
                    } else {
                        nlbVar2 = new nlb(w54Var.getContext(), 0);
                        nlbVar2.setFocusable(true);
                        nlbVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                w54 w54Var2 = w54Var;
                                switch (b3) {
                                    case 0:
                                        w54Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        w54Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        nlbVar2.setExpanded(w54Var.j0);
                        nlbVar2.a(w54Var.m0);
                        y6cVar.addView(nlbVar2, i13);
                    }
                    nlbVar2.e.setLayerNum(w54Var.a);
                    b = 0;
                    nlbVar2.d = false;
                    nlbVar2.setTag(x);
                    nlbVar2.setTag(2131296463, Integer.valueOf(i13));
                    nlbVar2.setTag(2131296593, tL_messages_stickerSet5);
                    nlbVar2.setTag(2131296587, document);
                    if (i13 == w54Var.H) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    nlbVar2.setSelected(z4);
                    w54Var.h.put(str2, nlbVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    f6cVar = null;
                    sb.append(on6.M0(2131754752, null));
                    nlbVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                f6cVar2 = f6cVar;
            }
            w54Var.h();
            w54Var.q();
            if (currentPosition != 0) {
                w54Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Y() {
        boolean z;
        int i;
        x54 x54Var = this.G0;
        w54 w54Var = this.F0;
        if (w54Var != null && x54Var == null && this.x1 != null) {
            w54Var.setTranslationY(this.x1.o() * (-cm.M(50.0f)));
        }
        if (x54Var == null) {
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
        x54Var.setVisibility(i);
        if (z) {
            Rect rect = this.A2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.B0, rect, null);
            float o = this.x1.o() * cm.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.b2 = false;
            }
            x54Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - x54Var.getTop()) - w54Var.getExpandedOffset()) - o;
            if (x54Var.getTranslationY() != translationY) {
                x54Var.setTranslationY(translationY);
                x54Var.invalidate();
            }
        }
        if (this.b2 && z && this.T0) {
            w54Var.i(true, this.a2);
            return;
        }
        this.b2 = false;
        w54Var.i(false, this.a2);
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i84.Z():void");
    }

    @Override
    public final void a(int i) {
        setBottomInset(i);
    }

    @Override
    public final void b(float f) {
        this.t2 = f;
        R();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || m14.h(str)) {
                m14.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    m14.t();
                    this.V.F(false);
                }
                m14.s();
                if (!this.g2) {
                    ArrayList arrayList = this.D2;
                    if (arrayList == null) {
                        this.D2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = m14.i;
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
        yvc yvcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = v18.z0;
        t64 t64Var = this.V;
        c54 c54Var = this.T2;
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
                    cm.r(c54Var);
                    cm.g3(c54Var, 100L);
                    return;
                }
                t64Var.F(false);
            }
        } else if (i == v18.t3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.N1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                t64Var.F(true);
            }
        } else if (i == v18.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == v18.B0) {
            Z();
            aa8 aa8Var = this.x;
            if (aa8Var != null) {
                int childCount = aa8Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    aa8Var.getChildAt(i4).invalidate();
                }
            }
            X(false);
        } else if (i == v18.C0) {
            if (t64Var != null) {
                t64Var.F(false);
            }
        } else {
            int i5 = v18.D0;
            i74 i74Var = this.W;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    d84 d84Var = this.D0;
                    if (d84Var != null && d84Var.d == longValue2 && d84Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        d84Var.f = tL_messages_stickerSet.documents;
                        d84Var.f();
                    }
                    if (i74Var != null && i74Var.d == longValue2 && i74Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        i74Var.f = tL_messages_stickerSet.documents;
                        i74Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.N1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    X(false);
                }
                HashMap hashMap = this.v1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((yvc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (yvcVar = (yvc) hashMap.remove(l)) != null) {
                    yvcVar.a(tL_messages_stickerSet);
                }
                cm.r(c54Var);
                cm.g3(c54Var, 100L);
                return;
            }
            int i6 = v18.n4;
            v64 v64Var = this.T;
            if (i == i6) {
                s54 s54Var = this.H0;
                if (s54Var != null) {
                    int childCount2 = s54Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = s54Var.getChildAt(i7);
                        if ((childAt instanceof mlb) || (childAt instanceof pkb)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (v64Var != null) {
                    v64Var.invalidate();
                    int childCount3 = v64Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = v64Var.getChildAt(i8);
                        if (childAt2 instanceof r74) {
                            childAt2.invalidate();
                        }
                    }
                }
                x24 x24Var = this.F1;
                if (x24Var != null) {
                    x24Var.c.invalidate();
                }
                r64 r64Var = this.t0;
                if (r64Var != null) {
                    y6c y6cVar = r64Var.e;
                    int childCount4 = y6cVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        y6cVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == v18.M2) {
                if (v64Var != null && this.h0) {
                    if ((this.c0.c.k == 2 || v64Var.getAdapter() == i74Var) && !TextUtils.isEmpty(i74Var.w)) {
                        i74Var.E(i74Var.w, true);
                    }
                }
            } else if (i == v18.k5) {
                if (t64Var != null) {
                    t64Var.F(false);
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
                canvas.drawColor(lq2.o(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float S0 = cm.S0(this.s2);
            if (S0 > 0.0f) {
                int p1 = j6c.p1(S0, x(j6c.tf));
                int i = this.C2;
                GradientDrawable gradientDrawable = this.B2;
                if (i != p1) {
                    gradientDrawable.setColors(new int[]{p1, j6c.p1(0.66f, p1), lq2.o(p1, 0)});
                    this.C2 = p1;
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
        h64 h64Var = new h64(getContext(), i2);
        h64Var.a = !z ? 1 : 0;
        u(i).v0(h64Var);
    }

    public final void g(boolean z) {
        if (z) {
            W();
            return;
        }
        int size = this.n1.size();
        int size2 = this.o1.size();
        int i = this.g1;
        this.n1 = l47.d0(i).j0(0, true);
        this.o1 = l47.d0(i).j0(2, false);
        if (ztc.h(i).p()) {
            this.p1 = l47.d0(i).j0(7, false);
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
        if (ep7.s1(i).N3()) {
            int i4 = 0;
            while (i4 < this.o1.size()) {
                if (ug7.b4((TLRPC.Document) this.o1.get(i4))) {
                    this.o1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.n1.size()) {
                if (ug7.b4((TLRPC.Document) this.n1.get(i5))) {
                    this.n1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.n1.size() || size2 != this.o1.size()) {
            X(false);
        }
        a84 a84Var = this.C0;
        if (a84Var != null) {
            a84Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.E1;
    }

    public ArrayList<w64> getEmojipacks() {
        ArrayList<w64> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u1;
            if (i < arrayList2.size()) {
                w64 w64Var = (w64) arrayList2.get(i);
                boolean z = w64Var.g;
                ArrayList arrayList3 = this.t1;
                if ((!z && (w64Var.f || arrayList3.contains(Long.valueOf(w64Var.b.id)))) || (w64Var.g && !w64Var.f && !arrayList3.contains(Long.valueOf(w64Var.b.id)))) {
                    arrayList.add(w64Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.g2) {
            return m14.i;
        }
        if (this.D2 == null) {
            this.D2 = new ArrayList();
        }
        if (m14.i.size() != this.E2) {
            this.D2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = m14.i;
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
        w54 w54Var = this.F0;
        if (w54Var == null) {
            return 0.0f;
        }
        return w54Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        j74 j74Var = this.x1;
        fo0 fo0Var = this.b;
        v64 v64Var = this.T;
        k54 k54Var = this.c0;
        if (j74Var != null && j74Var.z()) {
            co9 N = v64Var.N(0);
            if (N == null) {
                k54Var.e(true, !z);
            } else {
                if (N.a.getTop() < v64Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                k54Var.e(z2, !z);
            }
            M(false, !z);
            k54Var.setTranslationY(fo0Var.e * cm.M(15.0f));
        } else if (k54Var != null && v64Var != null) {
            co9 N2 = v64Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            k54Var.setTranslationY((fo0Var.e * cm.M(15.0f)) + i);
            k54Var.e(false, !z);
            i(Math.round(this.M.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.V0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        co9 N = this.T.N(0);
        int M = cm.M(38.0f) + i;
        if (M > 0 && (N == null || N.a.getBottom() < M)) {
            z = true;
        }
        M(z, !this.O1);
    }

    public final void j(int i, View view) {
        v64 v64Var;
        co9 N;
        int i2;
        o64 o64Var = this.M;
        int[] iArr = this.U0;
        if (view == null) {
            iArr[1] = 0;
            o64Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.j0) {
            j74 j74Var = this.x1;
            if (j74Var == null || !j74Var.z()) {
                if (i > 0 && (v64Var = this.T) != null && v64Var.getVisibility() == 0 && (N = v64Var.N(0)) != null) {
                    int top = N.a.getTop();
                    if (this.h0) {
                        i2 = this.f1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= v64Var.getPaddingTop()) {
                        return;
                    }
                }
                int i3 = iArr[1] - i;
                iArr[1] = i3;
                if (i3 > 0) {
                    iArr[1] = 0;
                } else if (i3 < (-cm.M(108.0f))) {
                    iArr[1] = -cm.M(108.0f);
                }
                o64Var.setTranslationY(Math.max(-cm.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        o74 o74Var;
        int M0;
        n54 n54Var = this.l0;
        if (n54Var != null && (n54Var.getAdapter() instanceof n74)) {
            n74 n74Var = (n74) n54Var.getAdapter();
            if (!n74Var.s && n74Var.h == 0 && !n74Var.y.isEmpty() && (M0 = (o74Var = this.m0).M0()) != -1 && M0 > o74Var.A() - 5) {
                String str = n74Var.x;
                String str2 = n74Var.r;
                boolean z2 = n74Var.w;
                n74Var.F(str, str2, true, z2, z2);
            }
        }
        j74 j74Var = this.x1;
        p54 p54Var = this.s0;
        if (j74Var != null && j74Var.z()) {
            boolean z3 = false;
            co9 N = n54Var.N(0);
            if (N == null) {
                p54Var.e(true, !z);
                return;
            }
            if (N.a.getTop() < n54Var.getPaddingTop()) {
                z3 = true;
            }
            p54Var.e(z3, !z);
        } else if (p54Var != null && n54Var != null) {
            p54Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        w54 w54Var = this.F0;
        if (w54Var != null && (K0 = this.I0.K0()) != -1) {
            int i = this.K1;
            if (i <= 0 && (i = this.J1) <= 0) {
                i = this.I1;
            }
            w54Var.k(this.C0.F(K0), i);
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
            gn9 adapter = this.l0.getAdapter();
            n74 n74Var = this.r0;
            if (adapter == n74Var && n74Var.M >= 0 && this.w0 >= 0 && this.v0 >= 0 && (K0 = this.m0.K0()) != -1) {
                if (K0 >= n74Var.M) {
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
        j74 j74Var = this.x1;
        fo0 fo0Var = this.a;
        s54 s54Var = this.H0;
        boolean z2 = false;
        v54 v54Var = this.K0;
        if (j74Var != null && j74Var.z()) {
            co9 N = s54Var.N(0);
            if (N == null) {
                v54Var.e(true, !z);
            } else {
                if (N.a.getTop() < s54Var.getPaddingTop()) {
                    z2 = true;
                }
                v54Var.e(z2, !z);
            }
            v54Var.setTranslationY(fo0Var.e * cm.M(15.0f));
        } else if (v54Var != null && s54Var != null) {
            co9 N2 = s54Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            v54Var.setTranslationY((fo0Var.e * cm.M(15.0f)) + i);
            v54Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        co9 N;
        if (i == 1) {
            j(i2, this.T);
            return;
        }
        j74 j74Var = this.x1;
        if ((j74Var == null || !j74Var.z()) && !this.N0) {
            bn9 v = v(i);
            if (i2 > 0 && v != null && v.getVisibility() == 0 && (N = v.N(0)) != null && N.a.getTop() + this.f1 >= v.getPaddingTop()) {
                return;
            }
            int[] iArr = this.U0;
            int i3 = iArr[i] - i2;
            iArr[i] = i3;
            if (i3 > 0) {
                iArr[i] = 0;
            } else if (i3 < (-cm.M(288.0f))) {
                iArr[i] = -cm.M(288.0f);
            }
            if (i == 0) {
                Y();
            } else {
                w(i).setTranslationY(Math.max(-cm.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zpa zpaVar = this.O2;
        if (zpaVar != null) {
            zpaVar.a();
            this.O2 = null;
        }
        zpa zpaVar2 = (zpa) new lw0(v18.f(this.g1), this).b;
        zpaVar2.f(v18.n4);
        zpaVar2.c(v18.M2);
        zpaVar2.c(v18.t3);
        this.O2 = zpaVar2;
        if (this.C0 != null) {
            zpaVar2.c(v18.z0);
            zpaVar2.c(v18.Z0);
            zpaVar2.c(v18.B0);
            zpaVar2.c(v18.D0);
            zpaVar2.c(v18.k5);
            cm.f3(new c54(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x24 x24Var = this.F1;
        if (x24Var != null && x24Var.isShowing()) {
            x24Var.dismiss();
        }
        n03 e = n03.e();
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
        boolean z = cm.E;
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
                    int i3 = j6c.tf;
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
                setElevation(cm.M(2.0f));
            }
            setBackgroundResource(2131232769);
            Drawable background = getBackground();
            int i4 = j6c.tf;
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
        HashMap hashMap = m14.a;
        ep7.d1().edit().putBoolean("filled_default", true).commit();
        m14.h.clear();
        m14.i.clear();
        m14.s();
        this.V.F(false);
    }

    public final void q(long j, boolean z) {
        w74 w74Var;
        ug6 ug6Var;
        View view;
        View view2;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        a84 a84Var;
        int E;
        AnimatorSet animatorSet = this.Q0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = l47.d0(this.g1).p0(j)) != null && (E = (a84Var = this.C0).E(p0)) >= 0 && E < a84Var.b()) {
            E(E, cm.M(48.0f));
        }
        int i4 = 0;
        n74 n74Var = this.n0;
        if (n74Var != null) {
            n74Var.O = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            View view3 = this.H0;
            View view4 = this.l0;
            p54 p54Var = this.s0;
            View view5 = this.T;
            if (i5 == 0) {
                w74Var = this.c0;
                ug6Var = this.U;
                view = this.M;
                view2 = view5;
            } else if (i5 == 1) {
                ug6Var = this.m0;
                view = this.t0;
                view2 = view4;
                w74Var = p54Var;
            } else {
                w74Var = this.K0;
                ug6Var = this.I0;
                view = this.F0;
                view2 = view3;
            }
            if (w74Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                v74 v74Var = w74Var.r;
                int i7 = i3;
                w74Var.d.setText("");
                if (v74Var != null) {
                    v74Var.P1(null);
                    v74Var.N1();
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
                        fArr2[i6] = cm.M(36.0f);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view2, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = cm.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(w74Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = cm.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.Q0.setDuration(200L);
                    this.Q0.setInterpolator(i83.h);
                    this.Q0.addListener(new k8(this, ug6Var, view2, (byte) 6));
                    this.Q0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (w74Var != p54Var) {
                        w74Var.setTranslationY(cm.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (view2 == view3) {
                        i2 = i6;
                        view2.setPadding(i2, cm.M(36.0f), i2, cm.M(44.0f) + this.s2);
                    } else {
                        i2 = i6;
                        if (view2 == view4) {
                            view2.setPadding(i2, cm.M(40.0f), i2, cm.M(44.0f) + this.s2);
                        } else {
                            if (view2 == view5) {
                                view2.setPadding(cm.M(5.0f), cm.M(36.0f), cm.M(5.0f), cm.M(44.0f) + this.s2);
                            }
                            i2 = 0;
                        }
                    }
                    ug6Var.g1(i2, i2);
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
        a84 a84Var;
        boolean z2 = this.V2;
        this.V2 = z;
        if (z2 && !z) {
            int i = this.E1;
            if (i == 0) {
                t64 t64Var = this.V;
                if (t64Var != null) {
                    t64Var.F(false);
                }
            } else if (i == 1) {
                n74 n74Var = this.r0;
                if (n74Var != null) {
                    n74Var.f();
                }
            } else if (i == 2 && (a84Var = this.C0) != null) {
                a84Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(jn0 jn0Var) {
        f6c f6cVar = this.d2;
        View view = this.y;
        if (view != null) {
            hn0 c = jn0Var.c(view, null, false);
            c.q(pfe.e(f6cVar));
            c.s(cm.M(18.0f));
            c.r(cm.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.I;
        if (view2 != null) {
            hn0 c2 = jn0Var.c(view2, null, false);
            c2.q(pfe.e(f6cVar));
            c2.s(cm.M(18.0f));
            c2.r(cm.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            hn0 c3 = jn0Var.c(view3, null, false);
            c3.q(pfe.e(f6cVar));
            c3.s(cm.M(18.0f));
            c3.r(cm.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.H;
        if (view4 != null) {
            hn0 c4 = jn0Var.c(view4, null, false);
            c4.q(pfe.e(f6cVar));
            c4.s(cm.M(18.0f));
            c4.r(cm.M(6.0f));
            view4.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.s2 != i) {
            this.s2 = i;
            f(i, this.O);
            f(i, this.Q);
            f(cm.M(44.0f) + i, this.T);
            f(cm.M(44.0f) + i, this.H0);
            f(cm.M(44.0f) + i, this.l0);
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

    public void setDelegate(j74 j74Var) {
        this.x1 = j74Var;
    }

    public void setDragListener(q64 q64Var) {
        this.S0 = q64Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        v54 v54Var = this.K0;
        if (v54Var != null) {
            v54Var.d.setEnabled(z);
        }
        p54 p54Var = this.s0;
        if (p54Var != null) {
            p54Var.d.setEnabled(z);
        }
        k54 k54Var = this.c0;
        if (k54Var != null) {
            k54Var.d.setEnabled(z);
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
                m14.t();
                this.V.F(false);
                zpa zpaVar = this.P2;
                int i2 = this.g1;
                if (zpaVar == null) {
                    zpaVar = (zpa) new lw0(v18.f(i2), this).b;
                    zpaVar.c(v18.z0);
                    this.P2 = zpaVar;
                }
                if (this.C0 != null) {
                    if (!this.Q2) {
                        this.Q2 = true;
                        zpaVar.c(v18.Z0);
                    }
                    X(false);
                    B();
                }
                g(true);
                g(false);
                l47.d0(i2).Y0(true, true, false, 0);
                l47.d0(i2).Y0(false, true, false, 0);
                l47.d0(i2).Y0(false, true, false, 2);
            }
            c64 c64Var = this.X0;
            if (c64Var != null) {
                c64Var.a();
            }
        }
    }

    public final int t(float f) {
        return lq2.o(j6c.u0(j6c.Fl, this.d2), (int) (f * 255.0f));
    }

    public final tg5 u(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.m0;
                }
                nn6.k(le9.l(i, "Unexpected argument: "));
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
            y95 y95Var = this.o2;
            if (y95Var != null) {
                y95Var.a(x(j6c.X5));
            }
            aa8 aa8Var = this.x;
            if (aa8Var != null) {
                aa8Var.setIndicatorColor(lq2.o(x(j6c.Af), 20));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final bn9 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.l0;
                }
                nn6.k(le9.l(i, "Unexpected argument: "));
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
                nn6.k(le9.l(i, "Unexpected argument: "));
                return null;
            }
            return this.M;
        }
        return this.F0;
    }

    public final int x(int i) {
        f6c f6cVar = this.d2;
        if (f6cVar != null) {
            return f6cVar.i(i);
        }
        return j6c.v0(null, i, false);
    }

    public final void y() {
        v54 v54Var = this.K0;
        if (v54Var != null) {
            v54Var.a();
        }
        p54 p54Var = this.s0;
        if (p54Var != null) {
            p54Var.a();
        }
        k54 k54Var = this.c0;
        if (k54Var != null) {
            k54Var.a();
        }
    }

    public final void z() {
        zpa zpaVar = this.O2;
        if (zpaVar != null) {
            zpaVar.a();
            this.O2 = null;
        }
        zpa zpaVar2 = this.P2;
        if (zpaVar2 != null) {
            zpaVar2.a();
            this.P2 = null;
            this.Q2 = false;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
