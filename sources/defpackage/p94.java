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
public class p94 extends FrameLayout implements e8c, hg4, f38, r16 {
    public static final int W2 = 0;
    public boolean A0;
    public boolean A1;
    public final Rect A2;
    public final x64 B0;
    public final TLRPC.StickerSetCovered[] B1;
    public final GradientDrawable B2;
    public final h94 C0;
    public final LongSparseArray C1;
    public int C2;
    public final k94 D0;
    public final LongSparseArray D1;
    public ArrayList D2;
    public final n64 E0;
    public int E1;
    public int E2;
    public final d74 F0;
    public final f44 F1;
    public long F2;
    public final e74 G0;
    public final int G1;
    public final fp0 G2;
    public final ImageView H;
    public final z64 H0;
    public final int[] H1;
    public ArrayList H2;
    public final ImageView I;
    public final a74 I0;
    public int I1;
    public Drawable I2;
    public AnimatorSet J;
    public n94 J0;
    public int J1;
    public int J2;
    public AnimatorSet K;
    public final c74 K0;
    public int K1;
    public int K2;
    public float L;
    public final zx4 L0;
    public int L1;
    public int L2;
    public final v74 M;
    public boolean M0;
    public int M1;
    public int M2;
    public final q74 N;
    public boolean N0;
    public TLRPC.ChatFull N1;
    public boolean N2;
    public final wga O;
    public boolean O0;
    public boolean O1;
    public qra O2;
    public final xx4 P;
    public final j84 P0;
    public int P1;
    public qra P2;
    public final wga Q;
    public AnimatorSet Q0;
    public final p4a Q1;
    public boolean Q2;
    public final xx4 R;
    public final ac R0;
    public boolean R1;
    public AnimatorSet R2;
    public final View S;
    public x74 S0;
    public int S1;
    public p64 S2;
    public final c84 T;
    public boolean T0;
    public boolean T1;
    public final j64 T2;
    public final r74 U;
    public final int[] U0;
    public boolean U1;
    public boolean U2;
    public final a84 V;
    public final ObjectAnimator[] V0;
    public y84 V1;
    public boolean V2;
    public final p84 W;
    public boolean W0;
    public float W1;
    public j74 X0;
    public float X1;
    public boolean Y0;
    public float Y1;
    public boolean Z0;
    public float Z1;
    public final fp0 a;
    public n94 a0;
    public String[] a1;
    public float a2;
    public final fp0 b;
    public final zx4 b0;
    public final Drawable[] b1;
    public boolean b2;
    public int c;
    public final r64 c0;
    public final Drawable[] c1;
    public final e c2;
    public final ArrayList d;
    public AnimatorSet d0;
    public final Drawable[] d1;
    public final h8c d2;
    public final ArrayList e;
    public final r97 e0;
    public final String[] e1;
    public final a8c e2;
    public boolean f;
    public final r97 f0;
    public final int f1;
    public final a8c f2;
    public boolean g0;
    public final int g1;
    public final boolean g2;
    public final f74 h;
    public final boolean h0;
    public final ArrayList h1;
    public PorterDuffColorFilter h2;
    public boolean i0;
    public int i1;
    public final z04 i2;
    public boolean j0;
    public int j1;
    public final m74 j2;
    public final t64 k0;
    public boolean k1;
    public boolean k2;
    public final u64 l0;
    public TLRPC.TL_messages_stickerSet l1;
    public final boolean l2;
    public final v84 m0;
    public ArrayList m1;
    public final qx3 m2;
    public final FrameLayout n;
    public final u84 n0;
    public ArrayList n1;
    public final ud0 n2;
    public final x84 o0;
    public ArrayList o1;
    public final hb5 o2;
    public final HashMap p0;
    public ArrayList p1;
    public final ka5 p2;
    public final n64 q0;
    public final ArrayList q1;
    public boolean q2;
    public final FrameLayout r;
    public final u84 r0;
    public final ArrayList r1;
    public boolean r2;
    public final FrameLayout s;
    public final w64 s0;
    public final ArrayList s1;
    public int s2;
    public final y74 t0;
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
    public final pb8 x;
    public int x0;
    public q84 x1;
    public long x2;
    public final g74 y;
    public boolean y0;
    public long y1;
    public boolean y2;
    public boolean z0;
    public boolean z1;
    public boolean z2;

    public p94(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final h8c h8cVar, boolean z6, boolean z7) {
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
        j64 j64Var;
        boolean z8;
        int i;
        q74 q74Var;
        boolean z9;
        Context context2;
        final h8c h8cVar2;
        hb5 hb5Var;
        ArrayList arrayList;
        ka5 ka5Var;
        a84 a84Var;
        int i2;
        boolean z10;
        a84 a84Var2;
        boolean z11;
        ko0 ko0Var;
        m93 m93Var = m93.h;
        this.a = new fp0(0, this, m93Var, 320L, false);
        this.b = new fp0(1, this, m93Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.g0 = true;
        this.o0 = new x84(this);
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
        int i3 = hwc.w0;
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
        this.i2 = new z04(this, (byte) 2);
        this.j2 = new m74(this);
        this.k2 = true;
        ka5 ka5Var2 = new ka5();
        this.p2 = ka5Var2;
        this.t2 = -1.0f;
        this.v2 = -1;
        this.w2 = -1;
        this.x2 = -1L;
        this.y2 = false;
        this.z2 = true;
        this.A2 = new Rect();
        this.B2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.G2 = new fp0(0, new k64(this, (byte) 3), m93Var, 380L, true);
        this.T2 = new j64(this, (byte) 1);
        this.U2 = false;
        this.y0 = z5;
        this.c2 = eVar;
        this.g2 = z;
        this.d2 = h8cVar;
        this.l2 = z7;
        hb5 hb5Var2 = new hb5();
        this.o2 = hb5Var2;
        hb5Var2.a(y(l8c.X5));
        if (z6) {
            s(true);
        }
        or2.p(y(l8c.Fl), 30);
        int M = cn.M(50.0f);
        this.f1 = M;
        this.h0 = z4;
        if (z7) {
            y = t(0.4f);
            y2 = t(0.8f);
        } else {
            y = y(l8c.Df);
            y2 = y(l8c.Af);
        }
        a8c T = l8c.T(context, 2131232775, y, y2);
        if (z7) {
            y3 = t(0.4f);
            y4 = t(0.8f);
        } else {
            y3 = y(l8c.Df);
            y4 = y(l8c.Af);
        }
        a8c T2 = l8c.T(context, 2131232772, y3, y4);
        if (z7) {
            y5 = t(0.4f);
            y6 = t(0.8f);
        } else {
            y5 = y(l8c.Df);
            y6 = y(l8c.Af);
        }
        this.b1 = new Drawable[]{T, T2, l8c.T(context, 2131232776, y5, y6)};
        if (z7) {
            y7 = t(0.4f);
            y8 = t(0.8f);
        } else {
            y7 = y(l8c.yf);
            y8 = y(l8c.Af);
        }
        a8c T3 = l8c.T(context, 2131232140, y7, y8);
        if (z7) {
            y9 = t(0.4f);
            y10 = t(0.8f);
        } else {
            y9 = y(l8c.yf);
            y10 = y(l8c.Af);
        }
        a8c T4 = l8c.T(context, 2131231070, y9, y10);
        if (z7) {
            y11 = t(0.4f);
            y12 = t(0.8f);
        } else {
            y11 = y(l8c.yf);
            y12 = y(l8c.Af);
        }
        a8c T5 = l8c.T(context, 2131231073, y11, y12);
        if (z7) {
            y13 = t(0.4f);
            y14 = t(0.8f);
        } else {
            y13 = y(l8c.yf);
            y14 = y(l8c.Af);
        }
        a8c T6 = l8c.T(context, 2131231071, y13, y14);
        this.e2 = T6;
        int i4 = l8c.Cf;
        a8c T7 = l8c.T(context, 2131231072, y(i4), y(i4));
        this.f2 = T7;
        this.c1 = new Drawable[]{T3, T4, T5, new LayerDrawable(new Drawable[]{T6, T7})};
        if (z7) {
            y15 = t(0.4f);
            y16 = t(0.8f);
        } else {
            y15 = y(l8c.yf);
            y16 = y(l8c.Af);
        }
        a8c T8 = l8c.T(context, 2131232140, y15, y16);
        if (z7) {
            y17 = t(0.4f);
            y18 = t(0.8f);
        } else {
            y17 = y(l8c.yf);
            y18 = y(l8c.Af);
        }
        this.d1 = new Drawable[]{T8, l8c.T(context, 2131232802, y17, y18)};
        this.e1 = new String[]{xo6.M0(2131751118, null), xo6.M0(2131751117, null), xo6.M0(2131751116, null), xo6.M0(2131751115, null), xo6.M0(2131751114, null), xo6.M0(2131751113, null), xo6.M0(2131751112, null), xo6.M0(2131751111, null)};
        this.N1 = chatFull;
        Paint paint = new Paint(1);
        this.w1 = paint;
        paint.setColor(y(l8c.Mf));
        tk tkVar = d5d.a;
        this.Q1 = new p4a(cn.M(6.0f));
        q74 q74Var2 = new q74(this, context);
        this.N = q74Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = q74Var2;
        arrayList2.add(obj);
        if (z) {
            x57.e0(i3).E(5);
            x57.e0(i3).z();
            this.h2 = new PorterDuffColorFilter(y(l8c.xi), PorterDuff.Mode.SRC_IN);
        }
        c84 c84Var = new c84(this, context);
        this.T = c84Var;
        ka5Var2.b(c84Var);
        th3 th3Var = new th3();
        th3Var.c = (short) 220;
        th3Var.e = (short) 220;
        th3Var.f = (short) 160;
        th3Var.g = (short) 160;
        th3Var.i = m93.g;
        c84Var.setItemAnimator(th3Var);
        c84Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final p94 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                p94 p94Var = this.b;
                switch (b) {
                    case 0:
                        p13 e = p13.e();
                        c84 c84Var2 = p94Var.T;
                        p94Var.getMeasuredHeight();
                        return e.i(motionEvent, c84Var2, null, p94Var.j2, h8cVar);
                    case 1:
                        return p13.e().i(motionEvent, p94Var.l0, p94Var.q0, p94Var.j2, h8cVar);
                    default:
                        p13 e2 = p13.e();
                        z64 z64Var = p94Var.H0;
                        p94Var.getMeasuredHeight();
                        return e2.i(motionEvent, z64Var, p94Var.E0, p94Var.j2, h8cVar);
                }
            }
        });
        c84Var.setOnItemLongClickListener(new k64(this, (byte) 1));
        c84Var.setInstantClick(true);
        r74 r74Var = new r74(this);
        this.U = r74Var;
        c84Var.setLayoutManager(r74Var);
        c84Var.setTopGlowOffset(cn.M(38.0f));
        c84Var.setBottomGlowOffset(cn.M(36.0f));
        c84Var.setPadding(cn.M(5.0f), cn.M(36.0f), cn.M(5.0f), cn.M(44.0f));
        int i5 = l8c.tf;
        n9c.l(c84Var, 21, i5, h8cVar);
        c84Var.setItemSelectorColorProvider(new hv3((byte) 12));
        c84Var.setClipToPadding(false);
        r74Var.O = new s74(this);
        a84 a84Var3 = new a84(this);
        this.V = a84Var3;
        c84Var.setAdapter(a84Var3);
        c84Var.i(new mt(this, (byte) 6));
        this.W = new p84(this, context);
        q74Var2.addView(c84Var, mgf.c(-1.0f, -1));
        r97 r97Var = new r97(c84Var, r74Var);
        this.f0 = r97Var;
        r97Var.i = new t74(this);
        c84Var.setOnScrollListener(new u74(this));
        if (eVar != null) {
            j64Var = new j64(this, (byte) 2);
            i = -1;
            q74Var = q74Var2;
            z9 = z7;
            context2 = context;
            h8cVar2 = h8cVar;
            hb5Var = hb5Var2;
            arrayList = arrayList2;
            ka5Var = ka5Var2;
            a84Var = a84Var3;
            i2 = i4;
            z8 = z;
        } else {
            j64Var = null;
            z8 = z;
            i = -1;
            q74Var = q74Var2;
            z9 = z7;
            context2 = context;
            h8cVar2 = h8cVar;
            hb5Var = hb5Var2;
            arrayList = arrayList2;
            ka5Var = ka5Var2;
            a84Var = a84Var3;
            i2 = i4;
        }
        v74 v74Var = new v74(this, context2, h8cVar2, z8, j64Var, z9);
        this.M = v74Var;
        if (z4) {
            r64 r64Var = new r64(this, context2);
            this.c0 = r64Var;
            q74Var.addView(r64Var, new FrameLayout.LayoutParams(i, cn.i1() + M));
            r64Var.d.setOnFocusChangeListener(new s64(this));
            zx4 zx4Var = new zx4(context2, h8cVar2);
            this.b0 = zx4Var;
            zx4Var.setVisibility(8);
            zx4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final p94 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    d94 d94Var;
                    byte b = r2;
                    p94 p94Var = this.b;
                    switch (b) {
                        case 0:
                            p84 p84Var = p94Var.W;
                            k84 k84Var = p84Var.c;
                            int childCount = k84Var.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                ((yx4) k84Var.getChildAt(i6)).a(false, true);
                            }
                            p84Var.d = 0L;
                            p84Var.J.b.a(false, true);
                            p84Var.f();
                            return;
                        case 1:
                            k94 k94Var = p94Var.D0;
                            k84 k84Var2 = k94Var.c;
                            int childCount2 = k84Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((yx4) k84Var2.getChildAt(i7)).a(false, true);
                            }
                            k94Var.d = 0L;
                            k94Var.U.a.a(false, true);
                            k94Var.f();
                            return;
                        case 2:
                            q84 q84Var = p94Var.x1;
                            if (q84Var != null) {
                                q84Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = p94Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                d94Var = p94Var.c0;
                            } else if (currentItem == 1) {
                                d94Var = p94Var.s0;
                            } else {
                                d94Var = p94Var.K0;
                            }
                            if (d94Var != null) {
                                b94 b94Var = d94Var.d;
                                b94Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                b94Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                b94Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            q74Var.addView(zx4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(y(i5)) >= 255) {
            n9c.h(i5, h8cVar2, v74Var);
        }
        a84Var.G(true);
        v74Var.p(getEmojipacks());
        q74Var.addView(v74Var, mgf.c(36.0f, i));
        View view = new View(context2);
        this.S = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i6 = l8c.wf;
        n9c.h(i6, h8cVar2, view);
        a84 a84Var4 = a84Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, cn.i1(), 51);
        layoutParams.topMargin = cn.M(36.0f);
        q74Var.addView(view, layoutParams);
        xx4 xx4Var = new xx4(context2, h8cVar2);
        this.P = xx4Var;
        wga wgaVar = new wga(context2, h8cVar2, (byte) 16);
        this.O = wgaVar;
        wgaVar.setVisibility(8);
        wgaVar.addView(xx4Var, mgf.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        q74Var.addView(wgaVar, mgf.e(i, -2, 80));
        if (z2) {
            ada adaVar = ada.b;
            if (z3) {
                t64 t64Var = new t64(this, context2);
                this.k0 = t64Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = t64Var;
                arrayList.add(obj2);
                u64 u64Var = new u64(this, context2);
                this.l0 = u64Var;
                ka5Var.b(u64Var);
                u64Var.setClipToPadding(false);
                v84 v84Var = new v84(this);
                this.m0 = v84Var;
                u64Var.setLayoutManager(v84Var);
                u64Var.i(new v64(this));
                u64Var.setPadding(0, M, 0, cn.M(44.0f) + this.s2);
                ((n5b) u64Var.getItemAnimator()).m = false;
                u84 u84Var = new u84(this, context2, true, Integer.MAX_VALUE);
                this.r0 = u84Var;
                u64Var.setAdapter(u84Var);
                this.n0 = new u84(this, context2, false, 0);
                u64Var.setOnScrollListener(new o94(this, 2));
                u64Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final p94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        p94 p94Var = this.b;
                        switch (b) {
                            case 0:
                                p13 e = p13.e();
                                c84 c84Var2 = p94Var.T;
                                p94Var.getMeasuredHeight();
                                return e.i(motionEvent, c84Var2, null, p94Var.j2, h8cVar2);
                            case 1:
                                return p13.e().i(motionEvent, p94Var.l0, p94Var.q0, p94Var.j2, h8cVar2);
                            default:
                                p13 e2 = p13.e();
                                z64 z64Var = p94Var.H0;
                                p94Var.getMeasuredHeight();
                                return e2.i(motionEvent, z64Var, p94Var.E0, p94Var.j2, h8cVar2);
                        }
                    }
                });
                ?? r12 = new io9(this) {
                    public final p94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void d(int i7, View view2) {
                        int i8;
                        String str;
                        byte b = r2;
                        p94 p94Var = this.b;
                        switch (b) {
                            case 0:
                                u64 u64Var2 = p94Var.l0;
                                u84 u84Var2 = p94Var.n0;
                                u84 u84Var3 = p94Var.r0;
                                if (p94Var.x1 != null) {
                                    u84Var3.getClass();
                                    ArrayList arrayList3 = u84Var3.y;
                                    if (u64Var2.getAdapter() == u84Var3) {
                                        if (i7 >= 0) {
                                            int i9 = u84Var3.L;
                                            if (i7 < i9) {
                                                p94Var.x1.u(view2, p94Var.m1.get(i7), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i9 > 0) {
                                                i8 = (i7 - i9) - 1;
                                            } else {
                                                i8 = i7;
                                            }
                                            if (i8 >= 0 && i8 < arrayList3.size()) {
                                                p94Var.x1.u(view2, arrayList3.get(i8), null, u84Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (u64Var2.getAdapter() == u84Var2 && i7 >= 0 && i7 < u84Var2.y.size()) {
                                        p94Var.x1.u(view2, u84Var2.y.get(i7), u84Var2.x, u84Var2.n, true, 0, 0);
                                        p94Var.W();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                zo9 adapter = p94Var.H0.getAdapter();
                                k94 k94Var = p94Var.D0;
                                if (adapter == k94Var) {
                                    str = k94Var.R;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof mmb) {
                                    mmb mmbVar = (mmb) view2;
                                    if (mmbVar.getSticker() != null && fi7.i4(mmbVar.getSticker()) && !hwc.h(k5.a(p94Var.g1).a).p()) {
                                        p13.e().n(mmbVar);
                                        return;
                                    }
                                    p13.e().k();
                                    if (!mmbVar.r) {
                                        mmbVar.r = true;
                                        mmbVar.n = 0.5f;
                                        mmbVar.y = 0L;
                                        lmb lmbVar = mmbVar.a;
                                        lmbVar.setAlpha(0.5f * mmbVar.L);
                                        lmbVar.invalidate();
                                        mmbVar.s = System.currentTimeMillis();
                                        mmbVar.invalidate();
                                        p94Var.x1.x(mmbVar, mmbVar.getSticker(), str2, mmbVar.getParentObject(), mmbVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.q0 = r12;
                u64Var.setOnItemClickListener((io9) r12);
                t64Var.addView(u64Var, mgf.c(-1.0f, -1));
                w64 w64Var = new w64(this, context2);
                this.s0 = w64Var;
                t64Var.addView(w64Var, new FrameLayout.LayoutParams(-1, cn.i1() + M));
                y74 y74Var = new y74(this, context2, h8cVar2);
                this.t0 = y74Var;
                y74Var.setType(adaVar);
                y74Var.setUnderlineHeight(cn.i1());
                y74Var.setIndicatorColor(y(i2));
                y74Var.setUnderlineColor(y(i6));
                n9c.h(i5, h8cVar2, y74Var);
                V();
                y74Var.setDelegate(new k64(this, (byte) 2));
                u84Var.F("", "", true, true, true);
            }
            x64 x64Var = new x64(this, context2, z5);
            this.B0 = x64Var;
            x57.e0(i3).E(0);
            x57.e0(i3).A();
            z64 z64Var = new z64(this, context2);
            this.H0 = z64Var;
            ka5Var.b(z64Var);
            a74 a74Var = new a74(this);
            this.I0 = a74Var;
            z64Var.setLayoutManager(a74Var);
            a74Var.O = new b74(this);
            z64Var.setPadding(0, cn.M(36.0f), 0, cn.M(44.0f));
            z64Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = x64Var;
            arrayList.add(obj3);
            this.D0 = new k94(this, context2);
            h94 h94Var = new h94(this, context2);
            this.C0 = h94Var;
            z64Var.setAdapter(h94Var);
            z64Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final p94 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    p94 p94Var = this.b;
                    switch (b) {
                        case 0:
                            p13 e = p13.e();
                            c84 c84Var2 = p94Var.T;
                            p94Var.getMeasuredHeight();
                            return e.i(motionEvent, c84Var2, null, p94Var.j2, h8cVar2);
                        case 1:
                            return p13.e().i(motionEvent, p94Var.l0, p94Var.q0, p94Var.j2, h8cVar2);
                        default:
                            p13 e2 = p13.e();
                            z64 z64Var2 = p94Var.H0;
                            p94Var.getMeasuredHeight();
                            return e2.i(motionEvent, z64Var2, p94Var.E0, p94Var.j2, h8cVar2);
                    }
                }
            });
            ?? r4 = new io9(this) {
                public final p94 b;

                {
                    this.b = this;
                }

                @Override
                public final void d(int i7, View view2) {
                    int i8;
                    String str;
                    byte b = r2;
                    p94 p94Var = this.b;
                    switch (b) {
                        case 0:
                            u64 u64Var2 = p94Var.l0;
                            u84 u84Var2 = p94Var.n0;
                            u84 u84Var3 = p94Var.r0;
                            if (p94Var.x1 != null) {
                                u84Var3.getClass();
                                ArrayList arrayList3 = u84Var3.y;
                                if (u64Var2.getAdapter() == u84Var3) {
                                    if (i7 >= 0) {
                                        int i9 = u84Var3.L;
                                        if (i7 < i9) {
                                            p94Var.x1.u(view2, p94Var.m1.get(i7), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i9 > 0) {
                                            i8 = (i7 - i9) - 1;
                                        } else {
                                            i8 = i7;
                                        }
                                        if (i8 >= 0 && i8 < arrayList3.size()) {
                                            p94Var.x1.u(view2, arrayList3.get(i8), null, u84Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (u64Var2.getAdapter() == u84Var2 && i7 >= 0 && i7 < u84Var2.y.size()) {
                                    p94Var.x1.u(view2, u84Var2.y.get(i7), u84Var2.x, u84Var2.n, true, 0, 0);
                                    p94Var.W();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            zo9 adapter = p94Var.H0.getAdapter();
                            k94 k94Var = p94Var.D0;
                            if (adapter == k94Var) {
                                str = k94Var.R;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof mmb) {
                                mmb mmbVar = (mmb) view2;
                                if (mmbVar.getSticker() != null && fi7.i4(mmbVar.getSticker()) && !hwc.h(k5.a(p94Var.g1).a).p()) {
                                    p13.e().n(mmbVar);
                                    return;
                                }
                                p13.e().k();
                                if (!mmbVar.r) {
                                    mmbVar.r = true;
                                    mmbVar.n = 0.5f;
                                    mmbVar.y = 0L;
                                    lmb lmbVar = mmbVar.a;
                                    lmbVar.setAlpha(0.5f * mmbVar.L);
                                    lmbVar.invalidate();
                                    mmbVar.s = System.currentTimeMillis();
                                    mmbVar.invalidate();
                                    p94Var.x1.x(mmbVar, mmbVar.getSticker(), str2, mmbVar.getParentObject(), mmbVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.E0 = r4;
            z64Var.setOnItemClickListener((io9) r4);
            n9c.l(z64Var, 21, i5, h8cVar2);
            x64Var.addView(z64Var);
            this.e0 = new r97(z64Var, a74Var);
            c74 c74Var = new c74(this, context2);
            this.K0 = c74Var;
            x64Var.addView(c74Var, new FrameLayout.LayoutParams(-1, cn.i1() + M));
            zx4 zx4Var2 = new zx4(context2, h8cVar2);
            this.L0 = zx4Var2;
            zx4Var2.setVisibility(8);
            zx4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final p94 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    d94 d94Var;
                    byte b = r2;
                    p94 p94Var = this.b;
                    switch (b) {
                        case 0:
                            p84 p84Var = p94Var.W;
                            k84 k84Var = p84Var.c;
                            int childCount = k84Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((yx4) k84Var.getChildAt(i62)).a(false, true);
                            }
                            p84Var.d = 0L;
                            p84Var.J.b.a(false, true);
                            p84Var.f();
                            return;
                        case 1:
                            k94 k94Var = p94Var.D0;
                            k84 k84Var2 = k94Var.c;
                            int childCount2 = k84Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((yx4) k84Var2.getChildAt(i7)).a(false, true);
                            }
                            k94Var.d = 0L;
                            k94Var.U.a.a(false, true);
                            k94Var.f();
                            return;
                        case 2:
                            q84 q84Var = p94Var.x1;
                            if (q84Var != null) {
                                q84Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = p94Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                d94Var = p94Var.c0;
                            } else if (currentItem == 1) {
                                d94Var = p94Var.s0;
                            } else {
                                d94Var = p94Var.K0;
                            }
                            if (d94Var != null) {
                                b94 b94Var = d94Var.d;
                                b94Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                b94Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                b94Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            x64Var.addView(zx4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            d74 d74Var = new d74(this, context2, h8cVar2, eVar, z10);
            this.F0 = d74Var;
            d74Var.setDragEnabled(true);
            d74Var.setWillNotDraw(false);
            d74Var.setType(adaVar);
            d74Var.setUnderlineHeight(z64Var.canScrollVertically(-1) ? cn.i1() : 0);
            d74Var.setIndicatorColor(y(i2));
            d74Var.setUnderlineColor(y(i6));
            if (viewGroup != null && z10) {
                e74 e74Var = new e74(this, context2);
                this.G0 = e74Var;
                e74Var.addView(d74Var, mgf.e(-1, 36, 51));
                viewGroup.addView(e74Var, mgf.c(-2.0f, -1));
            } else {
                x64Var.addView(d74Var, mgf.e(-1, 36, 51));
            }
            X(true);
            d74Var.setDelegate(new k64(this, (byte) 4));
            z64Var.setOnScrollListener(new o94(this, 0));
            xx4 xx4Var2 = new xx4(context2, h8cVar2);
            this.R = xx4Var2;
            wga wgaVar2 = new wga(context2, h8cVar2, (byte) 16);
            this.Q = wgaVar2;
            wgaVar2.setVisibility(8);
            wgaVar2.addView(xx4Var2, mgf.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            x64Var.addView(wgaVar2, mgf.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        f74 f74Var = new f74(this, context2);
        this.h = f74Var;
        f74Var.b(new da5(ka5Var, f74Var));
        f74Var.setOverScrollMode(2);
        j84 j84Var = new j84(this);
        this.P0 = j84Var;
        f74Var.setAdapter(j84Var);
        g74 g74Var = new g74(this, context2);
        this.y = g74Var;
        g74Var.setHapticFeedbackEnabled(true);
        g74Var.setImageResource(2131232771);
        int t = z7 ? t(0.6f) : y(l8c.Df);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        g74Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        g74Var.setScaleType(scaleType);
        g74Var.setContentDescription(xo6.M0(2131754916, null));
        g74Var.setFocusable(true);
        g74Var.setOnClickListener(new Object());
        anf.a(g74Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (cn.i1() / cn.p) + 40.0f));
        } else {
            addView(frameLayout, mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, cn.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, mgf.e(-1, 48, 80));
            frameLayout3.addView(g74Var, mgf.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.H = imageView;
                imageView.setImageResource(2131232774);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(l8c.Df), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(xo6.M0(2131745048, null));
                anf.a(imageView);
                frameLayout3.addView(imageView, mgf.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final p94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        d94 d94Var;
                        byte b = r2;
                        p94 p94Var = this.b;
                        switch (b) {
                            case 0:
                                p84 p84Var = p94Var.W;
                                k84 k84Var = p84Var.c;
                                int childCount = k84Var.getChildCount();
                                for (int i62 = 0; i62 < childCount; i62++) {
                                    ((yx4) k84Var.getChildAt(i62)).a(false, true);
                                }
                                p84Var.d = 0L;
                                p84Var.J.b.a(false, true);
                                p84Var.f();
                                return;
                            case 1:
                                k94 k94Var = p94Var.D0;
                                k84 k84Var2 = k94Var.c;
                                int childCount2 = k84Var2.getChildCount();
                                for (int i7 = 0; i7 < childCount2; i7++) {
                                    ((yx4) k84Var2.getChildAt(i7)).a(false, true);
                                }
                                k94Var.d = 0L;
                                k94Var.U.a.a(false, true);
                                k94Var.f();
                                return;
                            case 2:
                                q84 q84Var = p94Var.x1;
                                if (q84Var != null) {
                                    q84Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = p94Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    d94Var = p94Var.c0;
                                } else if (currentItem == 1) {
                                    d94Var = p94Var.s0;
                                } else {
                                    d94Var = p94Var.K0;
                                }
                                if (d94Var != null) {
                                    b94 b94Var = d94Var.d;
                                    b94Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    b94Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    b94Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            pb8 pb8Var = new pb8(context2, h8cVar2);
            this.x = pb8Var;
            pb8Var.setViewPager(f74Var);
            pb8Var.setShouldExpand(false);
            pb8Var.setIndicatorHeight(cn.M(3.0f));
            pb8Var.setIndicatorColor(or2.p(y(l8c.Af), 20));
            pb8Var.setUnderlineHeight(0);
            pb8Var.setTabPaddingLeftRight(cn.M(11.0f));
            pb8Var.setPadding(cn.M(4.0f), cn.M(11.0f), cn.M(4.0f), cn.M(11.0f));
            frameLayout3.addView(pb8Var, mgf.e(-2, 48, 81));
            pb8Var.setOnPageChangeListener(new i74(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.I = imageView2;
            imageView2.setImageResource(2131232773);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(l8c.Df), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(xo6.M0(2131745395, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, mgf.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final p94 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    d94 d94Var;
                    byte b = r2;
                    p94 p94Var = this.b;
                    switch (b) {
                        case 0:
                            p84 p84Var = p94Var.W;
                            k84 k84Var = p84Var.c;
                            int childCount = k84Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((yx4) k84Var.getChildAt(i62)).a(false, true);
                            }
                            p84Var.d = 0L;
                            p84Var.J.b.a(false, true);
                            p84Var.f();
                            return;
                        case 1:
                            k94 k94Var = p94Var.D0;
                            k84 k84Var2 = k94Var.c;
                            int childCount2 = k84Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((yx4) k84Var2.getChildAt(i7)).a(false, true);
                            }
                            k94Var.d = 0L;
                            k94Var.U.a.a(false, true);
                            k94Var.f();
                            return;
                        case 2:
                            q84 q84Var = p94Var.x1;
                            if (q84Var != null) {
                                q84Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = p94Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                d94Var = p94Var.c0;
                            } else if (currentItem == 1) {
                                d94Var = p94Var.s0;
                            } else {
                                d94Var = p94Var.K0;
                            }
                            if (d94Var != null) {
                                b94 b94Var = d94Var.d;
                                b94Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                b94Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                b94Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, mgf.d(56, 48.0f, (xo6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            l4a g0 = l8c.g0(cn.M(56.0f), y(i5), y(i5));
            anf.a(g74Var);
            g74Var.setPadding(0, 0, cn.M(2.0f), 0);
            g74Var.setBackground(g0);
            g74Var.setContentDescription(xo6.M0(2131754916, null));
            g74Var.setFocusable(true);
            frameLayout3.addView(g74Var, mgf.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(f74Var, 0, mgf.e(-1, -1, 51));
        ac acVar = new ac(context2, (byte) 18);
        this.R0 = acVar;
        int M2 = cn.M(6.0f);
        int i7 = l8c.bg;
        ShapeDrawable Z = l8c.Z(M2, y(i7));
        j9c M3 = n9c.M(i7);
        acVar.setBackground(Z);
        n9c.j(acVar, Z, M3, null, h8cVar2);
        n9c.X(acVar, l8c.ag, h8cVar2);
        acVar.setPadding(cn.M(12.0f), cn.M(7.0f), cn.M(12.0f), cn.M(7.0f));
        acVar.setGravity(16);
        acVar.setTextSize(1, 14.0f);
        acVar.setVisibility(4);
        addView(acVar, mgf.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.G1 = cn.M(cn.S1() ? 40.0f : 32.0f);
        Field field = f44.f;
        f44 f44Var = new f44(new e44(context2, h8cVar2));
        Field field2 = f44.f;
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
            f44.f = field2;
        }
        if (field2 != null) {
            try {
                f44Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(f44Var);
                f44.f.set(f44Var, f44.g);
            } catch (Exception unused3) {
                f44Var.a = null;
            }
        }
        this.F1 = f44Var;
        f44Var.c.setOnSelectionUpdateListener(new pc2(this, (byte) 24));
        this.E1 = pq7.e1().getInt("selected_page", 0);
        HashMap hashMap = u24.h;
        if (!u24.k) {
            u24.k = true;
            SharedPreferences e1 = pq7.e1();
            try {
                hashMap.clear();
                if (e1.contains("emojis")) {
                    String string = e1.getString("emojis", "");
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
                    e1.edit().remove("emojis").commit();
                    u24.s();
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
                    int i12 = 0;
                    while (true) {
                        String[] strArr2 = u24.o;
                        if (i12 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i12], Integer.valueOf(strArr2.length - i12));
                        i12++;
                    }
                    e1.edit().putBoolean("filled_default", true).commit();
                    u24.s();
                }
                u24.t();
            } catch (Exception e) {
                tk4.g(e, true);
            }
            try {
                String string3 = e1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        u24.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z11 = true;
                tk4.g(e2, true);
                a84Var2 = a84Var4;
            }
        }
        a84Var2 = a84Var4;
        z11 = true;
        a84Var2.F(false);
        H(z11, z2, z3, false);
        if (Build.VERSION.SDK_INT >= 31) {
            qx3 qx3Var = new qx3(false);
            this.m2 = qx3Var;
            ka5Var.a(qx3Var);
            lb5 lb5Var = new lb5(null);
            lb5Var.f = hb5Var;
            lb5Var.d = qx3Var;
            lb5Var.e = -2;
            ko0Var = new ko0(lb5Var, lb5Var, lb5Var);
            ko0Var.k = true;
            int M4 = cn.M(ol6.e(262144) ? 8.0f : 48.0f);
            ko0Var.d = M4;
            ko0Var.e = M4;
            ko0Var.j = ka5Var;
        } else {
            hb5 hb5Var3 = hb5Var;
            ko0Var = new ko0(hb5Var3, hb5Var3, hb5Var3);
            ko0Var.j = ka5Var;
            this.m2 = null;
        }
        this.n2 = new ud0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(ko0Var);
        ka5Var.i(this);
        ka5Var.a = new k64(this, (byte) 0);
    }

    public static String c(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (iw2.c(str) != null) {
            if (iw2.c(str) == null) {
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
        if (u24.b(str)) {
            str = ax2.n(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = ax2.n(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = ax2.n(3, 0, str);
        } else {
            str3 = null;
        }
        String i = y50.i(str, str2);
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
        qra qraVar = this.O2;
        if (qraVar != null) {
            qraVar.a();
            this.O2 = null;
        }
        qra qraVar2 = this.P2;
        if (qraVar2 != null) {
            qraVar2.a();
            this.P2 = null;
            this.Q2 = false;
        }
    }

    public final void B(boolean z, boolean z2) {
        c94 c94Var;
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
        f74 f74Var = this.h;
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
                if (f74Var.getCurrentItem() != 2) {
                    f74Var.x(2, false);
                }
                d74 d74Var = this.F0;
                if (d74Var != null) {
                    this.W0 = true;
                    int i3 = this.K1;
                    if (i3 >= 0) {
                        d74Var.m(i3);
                    } else {
                        int i4 = this.J1;
                        if (i4 >= 0) {
                            d74Var.m(i4);
                        } else {
                            d74Var.m(this.I1);
                        }
                    }
                    this.W0 = false;
                    this.I0.g1(0, 0);
                }
            } else if (i2 == 2) {
                K(false, false);
                P(false, false);
                if (f74Var.getCurrentItem() != 1) {
                    f74Var.x(1, false);
                }
                y74 y74Var = this.t0;
                if (y74Var != null) {
                    y74Var.m(0);
                }
                w64 w64Var = this.s0;
                if (w64Var != null && (c94Var = w64Var.r) != null) {
                    c94Var.Q1(null);
                }
            }
        } else {
            K(true, false);
            P(false, false);
            if (f74Var.getCurrentItem() != 0) {
                f74Var.x(0, !z);
            }
            if (z2) {
                cn.h3(new j64(this, (byte) 3), 350L);
            }
        }
        L(true);
    }

    public final void C() {
        h94 h94Var = this.C0;
        if (h94Var != null) {
            h94Var.f();
        }
        k94 k94Var = this.D0;
        if (k94Var != null) {
            k94Var.f();
        }
        if (p13.e().E) {
            p13.e().b();
        }
        p13.e().k();
    }

    public final void D(int i) {
        q84 q84Var = this.x1;
        if ((q84Var != null && q84Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView x = x(i);
        this.U0[i] = 0;
        x.setTranslationY(0.0f);
    }

    public final void E(int i, int i2) {
        r74 r74Var = this.U;
        View m = r74Var.m(i);
        int K0 = r74Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > r74Var.J * 9.0f) || !yxa.c()) {
            if (r74Var.K0() < i) {
                i3 = 0;
            }
            r97 r97Var = this.f0;
            r97Var.b = i3;
            r97Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        f34 f34Var = new f34((byte) 1, this.T.getContext(), this);
        f34Var.a = i;
        f34Var.p = i2;
        r74Var.v0(f34Var);
    }

    public final void F(int i, int i2) {
        a74 a74Var = this.I0;
        View m = a74Var.m(i);
        int K0 = a74Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (a74Var.K0() < i) {
                i3 = 0;
            }
            r97 r97Var = this.e0;
            r97Var.b = i3;
            r97Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        this.H0.E0(i);
    }

    public final void G(y84 y84Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        q84 q84Var;
        d61 d61Var;
        if (y84Var != null) {
            if (y84Var.getSpan() != null) {
                if (this.x1 != null) {
                    long j = y84Var.getSpan().documentId;
                    TLRPC.Document document = y84Var.getSpan().document;
                    d84 d84Var = y84Var.e;
                    if (d84Var != null && d84Var.i) {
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
                            d84 d84Var2 = (d84) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = d84Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) d84Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) d84Var2.c.get(i2);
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
                        document = rn.e(i3, j);
                    }
                    if (document != null) {
                        str4 = fi7.V(document);
                    } else {
                        str4 = null;
                    }
                    if (!fi7.y3(document) && !hwc.h(i3).p() && (((q84Var = this.x1) == null || !q84Var.h()) && !this.Y0 && !z)) {
                        L(false);
                        e eVar = this.c2;
                        if (eVar != null) {
                            d61Var = d61.b0(eVar);
                        } else {
                            d61Var = new d61(this.r, this.d2);
                        }
                        if (!this.k2 && eVar != null) {
                            d61Var.K(2131624202, cn.W2(xo6.M0(2131743309, null)), xo6.M0(2131747379, null), new j64(this, (byte) 5)).j();
                        } else {
                            d61Var.r(document, cn.W2(xo6.M0(2131743310, null)), xo6.M0(2131746596, null), new j64(this, (byte) 4)).j();
                        }
                        this.k2 = !this.k2;
                        return;
                    }
                    this.F2 = SystemClock.elapsedRealtime();
                    L(true);
                    d("animated_" + j);
                    this.x1.w(j, document, str4, y84Var.b);
                    return;
                }
                return;
            }
            this.F2 = SystemClock.elapsedRealtime();
            L(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) y84Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!y84Var.b && (str3 = (String) u24.j.get(str2)) != null) {
                    str2 = c(str2, str3);
                }
                d(str2);
                q84 q84Var2 = this.x1;
                if (q84Var2 != null) {
                    q84Var2.m(u24.c(str2));
                    return;
                }
                return;
            }
            q84 q84Var3 = this.x1;
            if (q84Var3 != null) {
                q84Var3.m(u24.c(str));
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
            if (((l94) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((l94) arrayList2.get(i));
            }
            if (((l94) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((l94) arrayList2.get(i));
            }
            if (((l94) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((l94) arrayList2.get(i));
            }
            i++;
        }
        pb8 pb8Var = this.x;
        if (pb8Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            cn.X3(pb8Var, z5, 1.0f, true, z4);
        }
        f74 f74Var = this.h;
        if (f74Var != null) {
            f74Var.setAdapter(null);
            f74Var.setAdapter(this.P0);
            if (pb8Var != null) {
                pb8Var.setViewPager(f74Var);
            }
        }
    }

    public final void I(final xx4 xx4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        k94 k94Var;
        p84 p84Var;
        if (stickerSet != null) {
            if (!z || (p84Var = this.W) == null || p84Var.d == stickerSet.id) {
                if (!z && (k94Var = this.D0) != null && k94Var.d != stickerSet.id) {
                    return;
                }
                final boolean E0 = x57.e0(this.g1).E0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (E0) {
                    if (z3) {
                        G = xo6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = xo6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = xo6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = xo6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = xo6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = xo6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                xx4Var.i(G, z2, true);
                xx4Var.p0.a(!E0, z2);
                xx4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        p94 p94Var = p94.this;
                        x57 e0 = x57.e0(p94Var.g1);
                        Context context = p94Var.getContext();
                        if (E0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = p94Var.c2;
                        FrameLayout frameLayout = p94Var.s;
                        xx4 xx4Var2 = xx4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        e0.k2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new zoa(p94Var, xx4Var2, tLObject2, stickerSet2, document2, z6), false);
                        p94Var.I(xx4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void J(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        pb8 pb8Var = this.x;
        if (pb8Var != null) {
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
            LinearLayout linearLayout = pb8Var.d;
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
                f74 f74Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && f74Var.getCurrentItem() != 0) {
                        K(true, true);
                        P(false, true);
                        f74Var.x(0, false);
                    }
                } else if (i2 != 0 && f74Var.getCurrentItem() != 1) {
                    K(false, true);
                    P(false, true);
                    f74Var.x(1, false);
                }
            }
        }
    }

    public final void K(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        g74 g74Var = this.y;
        Object tag = g74Var.getTag();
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
            g74Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    g74Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.J = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(g74Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(g74Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(g74Var, View.SCALE_Y, f5));
                this.J.setDuration(200L);
                this.J.setInterpolator(m93.g);
                this.J.addListener(new n74(this, z, (byte) 0));
                this.J.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            g74Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            g74Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            g74Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            g74Var.setVisibility(i);
        }
    }

    public final void L(boolean z) {
        Integer num;
        this.L = 0.0f;
        q84 q84Var = this.x1;
        if (q84Var != null && q84Var.z()) {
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
            this.d0.setInterpolator(m93.g);
            this.d0.addListener(new zi2(this, (byte) 22));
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
            ai5 u = u(i);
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
        TLRPC.Chat N0 = pq7.v1(this.g1).N0(Long.valueOf(this.y1));
        if (N0 != null) {
            ac acVar = this.R0;
            if (z) {
                if (!hh2.N(N0) && (tL_chatBannedRights = N0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.c2;
                    if (!(eVar instanceof yx1) || !((yx1) eVar).b5()) {
                        if (z2) {
                            acVar.setText(xo6.M0(2131749202, null));
                        } else if (z3) {
                            acVar.setText(xo6.M0(2131749201, null));
                        } else {
                            acVar.setText(xo6.M0(2131749195, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = N0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (cn.F1(tL_chatBannedRights2)) {
                        if (z2) {
                            acVar.setText(xo6.M0(2131753896, null));
                        } else if (z3) {
                            acVar.setText(xo6.M0(2131753922, null));
                        } else {
                            acVar.setText(xo6.M0(2131753887, null));
                        }
                    } else {
                        if (z2) {
                            acVar.setText(xo6.a0("AttachPlainRestricted", null, 2131753897, xo6.v(N0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = N0.banned_rights;
                        if (z3) {
                            acVar.setText(xo6.a0("AttachGifRestricted", null, 2131753923, xo6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            acVar.setText(xo6.a0("AttachStickersRestricted", null, 2131753888, xo6.v(tL_chatBannedRights3.until_date)));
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
                translationY = cn.M(12.0f);
            } else {
                translationY = acVar.getTranslationY();
                f2 = cn.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(acVar, View.TRANSLATION_Y, translationY, f2));
            p64 p64Var = this.S2;
            if (p64Var != null) {
                cn.r(p64Var);
            }
            if (z) {
                p64 p64Var2 = new p64(this, z2, z3, (byte) 0);
                this.S2 = p64Var2;
                cn.h3(p64Var2, 3500L);
            }
            this.R2.setDuration(320L);
            this.R2.setInterpolator(m93.h);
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
                this.K.setInterpolator(m93.g);
                this.K.addListener(new n74(this, z, (byte) 1));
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
        u64 u64Var = this.l0;
        if (u64Var != null) {
            int childCount = u64Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = u64Var.getChildAt(i);
                if (childAt instanceof t13) {
                    ImageReceiver photoImage = ((t13) childAt).getPhotoImage();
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
            if ((!cn.E && ((eVar = this.c2) == null || !eVar.isInBubbleMode())) || this.Z0) {
                M = view.getHeight();
            } else {
                M = cn.M(1.0f);
            }
            float f2 = f - M;
            int i = (this.t2 > 0.0f ? 1 : (this.t2 == 0.0f ? 0 : -1));
            FrameLayout frameLayout = this.n;
            if (i >= 0) {
                f2 += getMeasuredHeight() - this.t2;
            } else if (frameLayout.getTop() - f2 < 0.0f || !this.z2) {
                f2 = 0.0f;
            }
            float Y1 = (-f2) + cn.Y1(this.G2.e, cn.M(50.0f), -this.s2);
            frameLayout.setTranslationY(Y1);
            if (this.h0) {
                this.r.setTranslationY(Y1);
            }
        }
    }

    public final void S() {
        d94 d94Var;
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
        x54 x54Var;
        int y10;
        int y11;
        int y12;
        int y13;
        int y14;
        int y15;
        boolean z3 = this.y0;
        View view = this.w;
        if (!z3) {
            setBackground(null);
            view.setBackground(null);
        } else if (!cn.E && !this.R1) {
            int i = l8c.tf;
            setBackgroundColor(y(i));
            if (this.h0) {
                view.setBackgroundColor(y(i));
            }
        } else {
            Drawable background = getBackground();
            int y16 = y(l8c.tf);
            if (background != null && (background != this.I2 || y16 != this.J2)) {
                this.I2 = background;
                this.J2 = y16;
                background.setColorFilter(new PorterDuffColorFilter(y16, PorterDuff.Mode.MULTIPLY));
            }
        }
        v74 v74Var = this.M;
        if (v74Var != null) {
            if (this.y0) {
                v74Var.setBackgroundColor(y(l8c.tf));
                this.S.setBackgroundColor(y(l8c.wf));
            } else {
                v74Var.setBackground(null);
            }
        }
        f44 f44Var = this.F1;
        if (f44Var != null) {
            f44Var.c.a();
        }
        int i2 = 0;
        while (true) {
            d94Var = this.c0;
            z = this.l2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                d94Var = this.K0;
            } else if (i2 != 1) {
                d94Var = this.s0;
            }
            if (d94Var != null) {
                b94 b94Var = d94Var.d;
                FrameLayout frameLayout = d94Var.n;
                boolean z4 = this.y0;
                View view2 = d94Var.f;
                if (z4) {
                    view2.setBackgroundColor(y(l8c.tf));
                } else {
                    view2.setBackground(null);
                }
                d94Var.e.setBackgroundColor(y(l8c.wf));
                jea jeaVar = d94Var.c;
                if (z) {
                    y12 = t(0.4f);
                } else {
                    y12 = y(l8c.vf);
                }
                jeaVar.a(y12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    y13 = t(0.06f);
                } else {
                    y13 = y(l8c.uf);
                }
                l8c.B1(y13, background2);
                frameLayout.invalidate();
                if (z) {
                    y14 = t(0.45f);
                } else {
                    y14 = y(l8c.vf);
                }
                b94Var.setHintTextColor(y14);
                if (z) {
                    y15 = t(0.8f);
                } else {
                    y15 = y(l8c.A6);
                }
                b94Var.setTextColor(y15);
            }
            i2++;
        }
        Paint paint = this.w1;
        if (paint != null) {
            paint.setColor(y(l8c.Mf));
        }
        c84 c84Var = this.T;
        if (c84Var != null) {
            c84Var.setGlowColor(y(l8c.tf));
        }
        z64 z64Var = this.H0;
        if (z64Var != null) {
            z64Var.setGlowColor(y(l8c.tf));
        }
        d74 d74Var = this.F0;
        if (d74Var != null) {
            d74Var.setIndicatorColor(y(l8c.Cf));
            d74Var.setUnderlineColor(y(l8c.wf));
            if (this.y0) {
                d74Var.setBackgroundColor(y(l8c.tf));
            } else {
                d74Var.setBackground(null);
            }
        }
        y74 y74Var = this.t0;
        if (y74Var != null) {
            y74Var.setIndicatorColor(y(l8c.Cf));
            y74Var.setUnderlineColor(y(l8c.wf));
            if (this.y0) {
                y74Var.setBackgroundColor(y(l8c.tf));
            } else {
                y74Var.setBackground(null);
            }
        }
        if (z) {
            y = t(0.6f);
        } else {
            y = y(l8c.Df);
        }
        if (y != this.K2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.K2 = y;
        g74 g74Var = this.y;
        if (g74Var != null) {
            if (z2) {
                g74Var.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
            }
            if (d94Var == null) {
                Drawable background3 = g74Var.getBackground();
                int i3 = l8c.tf;
                l8c.G1(background3, y(i3), false);
                l8c.G1(g74Var.getBackground(), y(i3), true);
            }
        }
        ImageView imageView = this.H;
        if (imageView != null && z2) {
            imageView.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
        }
        ImageView imageView2 = this.I;
        if (imageView2 != null && z2) {
            imageView2.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
        }
        ac acVar = this.R0;
        if (acVar != null) {
            if (acVar.getBackground() instanceof ShapeDrawable) {
                ((ShapeDrawable) acVar.getBackground()).getPaint().setColor(y(l8c.bg));
                acVar.invalidate();
            }
            acVar.setTextColor(y(l8c.ag));
        }
        u84 u84Var = this.n0;
        if (u84Var != null) {
            w84 w84Var = u84Var.e;
            int i4 = l8c.xf;
            int y17 = y(i4);
            if (y17 != this.L2) {
                this.L2 = y17;
                w84Var.a.setColorFilter(new PorterDuffColorFilter(y17, PorterDuff.Mode.MULTIPLY));
            }
            w84Var.b.setTextColor(y(i4));
            w84Var.c.setProgressColor(y(l8c.b6));
        }
        int y18 = y(l8c.xi);
        if (this.h2 == null || y18 != this.M2) {
            this.M2 = y18;
            this.h2 = new PorterDuffColorFilter(y18, PorterDuff.Mode.SRC_IN);
        }
        int i5 = 0;
        while (true) {
            Drawable[] drawableArr = this.b1;
            if (i5 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i5];
            if (z) {
                y10 = t(0.4f);
            } else {
                y10 = y(l8c.zf);
            }
            l8c.D1(drawable, y10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                y11 = t(0.8f);
            } else {
                y11 = y(l8c.Af);
            }
            l8c.D1(drawable2, y11, true);
            i5++;
        }
        if (v74Var != null && (x54Var = v74Var.y) != null) {
            x54Var.d();
        }
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr2 = this.c1;
            if (i6 >= drawableArr2.length) {
                break;
            }
            Drawable drawable3 = drawableArr2[i6];
            if (z) {
                y8 = t(0.4f);
            } else {
                y8 = y(l8c.yf);
            }
            l8c.D1(drawable3, y8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                y9 = t(0.8f);
            } else {
                y9 = y(l8c.Af);
            }
            l8c.D1(drawable4, y9, true);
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
                y6 = t(0.4f);
            } else {
                y6 = y(l8c.yf);
            }
            l8c.D1(drawable5, y6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                y7 = t(0.8f);
            } else {
                y7 = y(l8c.Af);
            }
            l8c.D1(drawable6, y7, true);
            i7++;
        }
        a8c a8cVar = this.e2;
        if (a8cVar != null) {
            if (z) {
                y4 = t(0.4f);
            } else {
                y4 = y(l8c.zf);
            }
            l8c.D1(a8cVar, y4, false);
            if (z) {
                y5 = t(0.8f);
            } else {
                y5 = y(l8c.Af);
            }
            l8c.D1(a8cVar, y5, true);
        }
        a8c a8cVar2 = this.f2;
        if (a8cVar2 != null) {
            if (z) {
                y2 = t(0.4f);
            } else {
                y2 = y(l8c.Cf);
            }
            l8c.D1(a8cVar2, y2, false);
            if (z) {
                y3 = t(0.8f);
            } else {
                y3 = y(l8c.Cf);
            }
            l8c.D1(a8cVar2, y3, true);
        }
    }

    public final void T() {
        c84 c84Var = this.T;
        if (c84Var != null) {
            for (int i = 0; i < c84Var.getChildCount(); i++) {
                View childAt = c84Var.getChildAt(i);
                if (childAt instanceof h84) {
                    ((h84) childAt).a(true);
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
                a84 a84Var = this.V;
                int i4 = a84Var.c;
                ArrayList arrayList = a84Var.y;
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
                        String[][] strArr = n44.e;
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
                        ArrayList<d84> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                d84 d84Var = (d84) this.u1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = d84Var.b.id;
                                    if (j == j2 && (!d84Var.g || (!d84Var.f && !this.t1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = n44.a;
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
        c94 c94Var;
        int i2;
        boolean z3;
        boolean z4;
        y74 y74Var = this.t0;
        int currentPosition = y74Var.getCurrentPosition();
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
        y74Var.d(false);
        this.v0 = -2;
        this.w0 = -2;
        this.x0 = -2;
        Drawable[] drawableArr = this.d1;
        if (!isEmpty) {
            this.v0 = 0;
            y74Var.b(0, drawableArr[0]).setContentDescription(xo6.M0(2131745925, null));
            i = 1;
        } else {
            i = 0;
        }
        this.w0 = i;
        y74Var.b(1, drawableArr[1]).setContentDescription(xo6.M0(2131750757, null));
        this.x0 = i + 1;
        Typeface typeface = cn.a;
        int i4 = this.g1;
        ArrayList arrayList = pq7.v1(i4).D3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            q24 g = u24.g(str);
            if (g != null) {
                TLRPC.Document W = x57.e0(i4).W(str);
                String m = dg9.m(i5 + 3, "tab");
                int i6 = y74Var.y;
                y74Var.y = i6 + 1;
                lnb lnbVar = (lnb) y74Var.n.get(m);
                if (lnbVar != null) {
                    y74Var.g(m, lnbVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    lnbVar = new lnb(y74Var.getContext(), 2);
                    lnbVar.setFocusable(true);
                    lnbVar.setOnClickListener(new h29(y74Var, (byte) 18));
                    lnbVar.setExpanded(y74Var.j0);
                    lnbVar.a(y74Var.m0);
                    y74Var.e.addView(lnbVar, i6);
                }
                lnbVar.d = false;
                lnbVar.setTag(2131296463, Integer.valueOf(i6));
                lnbVar.setTag(2131296593, g);
                lnbVar.setTag(2131296587, W);
                if (i6 == y74Var.H) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                lnbVar.setSelected(z4);
                y74Var.h.put(m, lnbVar);
                lnbVar.setContentDescription(str);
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
        y74Var.h();
        y74Var.q();
        if (z && isEmpty) {
            y74Var.m(this.w0);
            w64 w64Var = this.s0;
            if (w64Var != null && (c94Var = w64Var.r) != null) {
                c94Var.Q1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = m4d.a;
        if (y74Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    y74Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                y74Var.k(i7 - 1, 0);
            }
        }
    }

    public final void W() {
        u84 u84Var;
        int size = this.m1.size();
        long q = x57.q(Integer.MAX_VALUE, this.m1);
        ArrayList arrayList = new ArrayList(x57.e0(this.g1).m0);
        this.m1 = arrayList;
        long q2 = x57.q(Integer.MAX_VALUE, arrayList);
        if ((this.t0 != null && size == 0 && !this.m1.isEmpty()) || (size != 0 && this.m1.isEmpty())) {
            V();
        }
        if ((size != this.m1.size() || q != q2) && (u84Var = this.r0) != null) {
            u84Var.f();
        }
    }

    public final void X(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        h8c h8cVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final d74 d74Var = this.F0;
        if (d74Var != null) {
            z8c z8cVar = d74Var.e;
            if (d74Var.s != null) {
                return;
            }
            this.J1 = -2;
            this.K1 = -2;
            this.L1 = -2;
            this.M1 = -2;
            final byte b2 = 0;
            this.i0 = false;
            this.I1 = 0;
            int currentPosition = d74Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.C1.size() != 0 || this.D1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            d74Var.d(z2);
            int i2 = this.g1;
            x57 e0 = x57.e0(i2);
            SharedPreferences sharedPreferences = pq7.v1(i2).e4;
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
            n94 n94Var = this.J0;
            if (n94Var != null) {
                n94Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.c1;
            h8c h8cVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (e0.y0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                lnb c = d74Var.c(i, drawableArr[i]);
                c.h.setText(xo6.M0(2131750754, null));
                c.setContentDescription(xo6.M0(2131750756, null));
                int i4 = this.I1;
                this.L1 = i4;
                this.I1 = i4 + 1;
            }
            if (!this.o1.isEmpty()) {
                int i5 = this.I1;
                this.K1 = i5;
                this.I1 = i5 + 1;
                lnb c2 = d74Var.c(1, drawableArr[1]);
                c2.h.setText(xo6.M0(2131750761, null));
                c2.setContentDescription(xo6.M0(2131750764, null));
            }
            if (!this.n1.isEmpty()) {
                int i6 = this.I1;
                this.J1 = i6;
                this.I1 = i6 + 1;
                lnb c3 = d74Var.c(0, drawableArr[0]);
                c3.h.setText(xo6.M0(2131745924, null));
                c3.setContentDescription(xo6.M0(2131745925, null));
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
            ArrayList w0 = pq7.v1(i2).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.N1 != null) {
                long j4 = pq7.v1(i2).e4.getLong("group_hide_stickers_" + this.N1.id, -1L);
                TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(this.N1.id));
                if (N0 != null && this.N1.stickerset != null && hh2.N(N0)) {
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
                    TLRPC.Chat N02 = pq7.v1(i2).N0(Long.valueOf(this.N1.id));
                    if (N02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.i0 = true;
                        String str = "chat" + N02.id;
                        int i10 = d74Var.y;
                        d74Var.y = i10 + 1;
                        lnb lnbVar = (lnb) d74Var.n.get(str);
                        if (lnbVar != null) {
                            d74Var.g(str, lnbVar, i10);
                        } else {
                            lnbVar = new lnb(d74Var.getContext(), b2);
                            lnbVar.setFocusable(true);
                            lnbVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    d74 d74Var2 = d74Var;
                                    switch (b3) {
                                        case 0:
                                            d74Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            d74Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            z8cVar.addView(lnbVar, i10);
                            lnbVar.x = true;
                            le0 le0Var = new le0(h8cVar2);
                            le0Var.s(cn.M(14.0f));
                            le0Var.p(N02);
                            int i11 = d74Var.a;
                            yg0 yg0Var = lnbVar.e;
                            yg0Var.setLayerNum(i11);
                            yg0Var.g(N02, le0Var);
                            yg0Var.setAspectFit(true);
                            lnbVar.setExpanded(d74Var.j0);
                            lnbVar.a(d74Var.m0);
                            lnbVar.h.setText(N02.title);
                        }
                        lnbVar.d = true;
                        lnbVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == d74Var.H) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        lnbVar.setSelected(z5);
                        d74Var.h.put(str, lnbVar);
                    }
                    b = 0;
                    h8cVar = null;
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
                    Object y = ok4.y(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (y == null || tL_messages_stickerSet5.set.gifs) {
                        y = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = d74Var.y;
                    d74Var.y = i13 + 1;
                    lnb lnbVar2 = (lnb) d74Var.n.get(str2);
                    if (lnbVar2 != null) {
                        d74Var.g(str2, lnbVar2, i13);
                    } else {
                        lnbVar2 = new lnb(d74Var.getContext(), 0);
                        lnbVar2.setFocusable(true);
                        lnbVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                d74 d74Var2 = d74Var;
                                switch (b3) {
                                    case 0:
                                        d74Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        d74Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        lnbVar2.setExpanded(d74Var.j0);
                        lnbVar2.a(d74Var.m0);
                        z8cVar.addView(lnbVar2, i13);
                    }
                    lnbVar2.e.setLayerNum(d74Var.a);
                    b = 0;
                    lnbVar2.d = false;
                    lnbVar2.setTag(y);
                    lnbVar2.setTag(2131296463, Integer.valueOf(i13));
                    lnbVar2.setTag(2131296593, tL_messages_stickerSet5);
                    lnbVar2.setTag(2131296587, document);
                    if (i13 == d74Var.H) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    lnbVar2.setSelected(z4);
                    d74Var.h.put(str2, lnbVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    h8cVar = null;
                    sb.append(xo6.M0(2131754752, null));
                    lnbVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                h8cVar2 = h8cVar;
            }
            d74Var.h();
            d74Var.q();
            if (currentPosition != 0) {
                d74Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Y() {
        boolean z;
        int i;
        e74 e74Var = this.G0;
        d74 d74Var = this.F0;
        if (d74Var != null && e74Var == null && this.x1 != null) {
            d74Var.setTranslationY(this.x1.o() * (-cn.M(50.0f)));
        }
        if (e74Var == null) {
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
        e74Var.setVisibility(i);
        if (z) {
            Rect rect = this.A2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.B0, rect, null);
            float o = this.x1.o() * cn.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.b2 = false;
            }
            e74Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - e74Var.getTop()) - d74Var.getExpandedOffset()) - o;
            if (e74Var.getTranslationY() != translationY) {
                e74Var.setTranslationY(translationY);
                e74Var.invalidate();
            }
        }
        if (this.b2 && z && this.T0) {
            d74Var.i(true, this.a2);
            return;
        }
        this.b2 = false;
        d74Var.i(false, this.a2);
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p94.Z():void");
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
            if (str.startsWith("animated_") || u24.h(str)) {
                u24.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    u24.t();
                    this.V.F(false);
                }
                u24.s();
                if (!this.g2) {
                    ArrayList arrayList = this.D2;
                    if (arrayList == null) {
                        this.D2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = u24.i;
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
        kyc kycVar;
        TLRPC.StickerSet stickerSet;
        int i3 = j38.z0;
        a84 a84Var = this.V;
        j64 j64Var = this.T2;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.C0 != null) {
                    X(((Boolean) objArr[1]).booleanValue());
                    Z();
                    C();
                    l();
                }
            } else if (((Integer) objArr[0]).intValue() == 5) {
                if (((Boolean) objArr[1]).booleanValue()) {
                    cn.r(j64Var);
                    cn.h3(j64Var, 100L);
                    return;
                }
                a84Var.F(false);
            }
        } else if (i == j38.w3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.N1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                a84Var.F(true);
            }
        } else if (i == j38.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == j38.B0) {
            Z();
            pb8 pb8Var = this.x;
            if (pb8Var != null) {
                int childCount = pb8Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    pb8Var.getChildAt(i4).invalidate();
                }
            }
            X(false);
        } else if (i == j38.C0) {
            if (a84Var != null) {
                a84Var.F(false);
            }
        } else {
            int i5 = j38.D0;
            p84 p84Var = this.W;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    k94 k94Var = this.D0;
                    if (k94Var != null && k94Var.d == longValue2 && k94Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        k94Var.f = tL_messages_stickerSet.documents;
                        k94Var.f();
                    }
                    if (p84Var != null && p84Var.d == longValue2 && p84Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        p84Var.f = tL_messages_stickerSet.documents;
                        p84Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.N1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    X(false);
                }
                HashMap hashMap = this.v1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((kyc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (kycVar = (kyc) hashMap.remove(l)) != null) {
                    kycVar.a(tL_messages_stickerSet);
                }
                cn.r(j64Var);
                cn.h3(j64Var, 100L);
                return;
            }
            int i6 = j38.r4;
            c84 c84Var = this.T;
            if (i == i6) {
                z64 z64Var = this.H0;
                if (z64Var != null) {
                    int childCount2 = z64Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = z64Var.getChildAt(i7);
                        if ((childAt instanceof knb) || (childAt instanceof mmb)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (c84Var != null) {
                    c84Var.invalidate();
                    int childCount3 = c84Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = c84Var.getChildAt(i8);
                        if (childAt2 instanceof y84) {
                            childAt2.invalidate();
                        }
                    }
                }
                f44 f44Var = this.F1;
                if (f44Var != null) {
                    f44Var.c.invalidate();
                }
                y74 y74Var = this.t0;
                if (y74Var != null) {
                    z8c z8cVar = y74Var.e;
                    int childCount4 = z8cVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        z8cVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == j38.M2) {
                if (c84Var != null && this.h0) {
                    if ((this.c0.c.k == 2 || c84Var.getAdapter() == p84Var) && !TextUtils.isEmpty(p84Var.w)) {
                        p84Var.E(p84Var.w, true);
                    }
                }
            } else if (i == j38.o5) {
                if (a84Var != null) {
                    a84Var.F(false);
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
                canvas.drawColor(or2.p(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float T0 = cn.T0(this.s2);
            if (T0 > 0.0f) {
                int q1 = l8c.q1(T0, y(l8c.tf));
                int i = this.C2;
                GradientDrawable gradientDrawable = this.B2;
                if (i != q1) {
                    gradientDrawable.setColors(new int[]{q1, l8c.q1(0.66f, q1), or2.p(q1, 0)});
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
        o74 o74Var = new o74(getContext(), i2);
        o74Var.a = !z ? 1 : 0;
        u(i).v0(o74Var);
    }

    public final void g(boolean z) {
        if (z) {
            W();
            return;
        }
        int size = this.n1.size();
        int size2 = this.o1.size();
        int i = this.g1;
        this.n1 = x57.e0(i).k0(0, true);
        this.o1 = x57.e0(i).k0(2, false);
        if (hwc.h(i).p()) {
            this.p1 = x57.e0(i).k0(7, false);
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
        if (pq7.v1(i).R3()) {
            int i4 = 0;
            while (i4 < this.o1.size()) {
                if (fi7.i4((TLRPC.Document) this.o1.get(i4))) {
                    this.o1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.n1.size()) {
                if (fi7.i4((TLRPC.Document) this.n1.get(i5))) {
                    this.n1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.n1.size() || size2 != this.o1.size()) {
            X(false);
        }
        h94 h94Var = this.C0;
        if (h94Var != null) {
            h94Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.E1;
    }

    public ArrayList<d84> getEmojipacks() {
        ArrayList<d84> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u1;
            if (i < arrayList2.size()) {
                d84 d84Var = (d84) arrayList2.get(i);
                boolean z = d84Var.g;
                ArrayList arrayList3 = this.t1;
                if ((!z && (d84Var.f || arrayList3.contains(Long.valueOf(d84Var.b.id)))) || (d84Var.g && !d84Var.f && !arrayList3.contains(Long.valueOf(d84Var.b.id)))) {
                    arrayList.add(d84Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.g2) {
            return u24.i;
        }
        if (this.D2 == null) {
            this.D2 = new ArrayList();
        }
        if (u24.i.size() != this.E2) {
            this.D2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = u24.i;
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
        d74 d74Var = this.F0;
        if (d74Var == null) {
            return 0.0f;
        }
        return d74Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        q84 q84Var = this.x1;
        fp0 fp0Var = this.b;
        c84 c84Var = this.T;
        r64 r64Var = this.c0;
        if (q84Var != null && q84Var.z()) {
            vp9 N = c84Var.N(0);
            if (N == null) {
                r64Var.e(true, !z);
            } else {
                if (N.a.getTop() < c84Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r64Var.e(z2, !z);
            }
            M(false, !z);
            r64Var.setTranslationY(fp0Var.e * cn.M(15.0f));
        } else if (r64Var != null && c84Var != null) {
            vp9 N2 = c84Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            r64Var.setTranslationY((fp0Var.e * cn.M(15.0f)) + i);
            r64Var.e(false, !z);
            i(Math.round(this.M.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.V0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        vp9 N = this.T.N(0);
        int M = cn.M(38.0f) + i;
        if (M > 0 && (N == null || N.a.getBottom() < M)) {
            z = true;
        }
        M(z, !this.O1);
    }

    public final void j(int i, View view) {
        c84 c84Var;
        vp9 N;
        int i2;
        v74 v74Var = this.M;
        int[] iArr = this.U0;
        if (view == null) {
            iArr[1] = 0;
            v74Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.j0) {
            q84 q84Var = this.x1;
            if (q84Var == null || !q84Var.z()) {
                if (i > 0 && (c84Var = this.T) != null && c84Var.getVisibility() == 0 && (N = c84Var.N(0)) != null) {
                    int top = N.a.getTop();
                    if (this.h0) {
                        i2 = this.f1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= c84Var.getPaddingTop()) {
                        return;
                    }
                }
                int i3 = iArr[1] - i;
                iArr[1] = i3;
                if (i3 > 0) {
                    iArr[1] = 0;
                } else if (i3 < (-cn.M(108.0f))) {
                    iArr[1] = -cn.M(108.0f);
                }
                v74Var.setTranslationY(Math.max(-cn.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        v84 v84Var;
        int M0;
        u64 u64Var = this.l0;
        if (u64Var != null && (u64Var.getAdapter() instanceof u84)) {
            u84 u84Var = (u84) u64Var.getAdapter();
            if (!u84Var.s && u84Var.h == 0 && !u84Var.y.isEmpty() && (M0 = (v84Var = this.m0).M0()) != -1 && M0 > v84Var.A() - 5) {
                String str = u84Var.x;
                String str2 = u84Var.r;
                boolean z2 = u84Var.w;
                u84Var.F(str, str2, true, z2, z2);
            }
        }
        q84 q84Var = this.x1;
        w64 w64Var = this.s0;
        if (q84Var != null && q84Var.z()) {
            boolean z3 = false;
            vp9 N = u64Var.N(0);
            if (N == null) {
                w64Var.e(true, !z);
                return;
            }
            if (N.a.getTop() < u64Var.getPaddingTop()) {
                z3 = true;
            }
            w64Var.e(z3, !z);
        } else if (w64Var != null && u64Var != null) {
            w64Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        d74 d74Var = this.F0;
        if (d74Var != null && (K0 = this.I0.K0()) != -1) {
            int i = this.K1;
            if (i <= 0 && (i = this.J1) <= 0) {
                i = this.I1;
            }
            d74Var.k(this.C0.F(K0), i);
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
            zo9 adapter = this.l0.getAdapter();
            u84 u84Var = this.r0;
            if (adapter == u84Var && u84Var.M >= 0 && this.w0 >= 0 && this.v0 >= 0 && (K0 = this.m0.K0()) != -1) {
                if (K0 >= u84Var.M) {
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
        q84 q84Var = this.x1;
        fp0 fp0Var = this.a;
        z64 z64Var = this.H0;
        boolean z2 = false;
        c74 c74Var = this.K0;
        if (q84Var != null && q84Var.z()) {
            vp9 N = z64Var.N(0);
            if (N == null) {
                c74Var.e(true, !z);
            } else {
                if (N.a.getTop() < z64Var.getPaddingTop()) {
                    z2 = true;
                }
                c74Var.e(z2, !z);
            }
            c74Var.setTranslationY(fp0Var.e * cn.M(15.0f));
        } else if (c74Var != null && z64Var != null) {
            vp9 N2 = z64Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            c74Var.setTranslationY((fp0Var.e * cn.M(15.0f)) + i);
            c74Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        vp9 N;
        if (i == 1) {
            j(i2, this.T);
            return;
        }
        q84 q84Var = this.x1;
        if ((q84Var == null || !q84Var.z()) && !this.N0) {
            uo9 v = v(i);
            if (i2 > 0 && v != null && v.getVisibility() == 0 && (N = v.N(0)) != null && N.a.getTop() + this.f1 >= v.getPaddingTop()) {
                return;
            }
            int[] iArr = this.U0;
            int i3 = iArr[i] - i2;
            iArr[i] = i3;
            if (i3 > 0) {
                iArr[i] = 0;
            } else if (i3 < (-cn.M(288.0f))) {
                iArr[i] = -cn.M(288.0f);
            }
            if (i == 0) {
                Y();
            } else {
                x(i).setTranslationY(Math.max(-cn.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qra qraVar = this.O2;
        if (qraVar != null) {
            qraVar.a();
            this.O2 = null;
        }
        qra qraVar2 = (qra) new kx0(j38.f(this.g1), this).b;
        qraVar2.d(j38.r4);
        qraVar2.b(j38.M2);
        qraVar2.b(j38.w3);
        this.O2 = qraVar2;
        if (this.C0 != null) {
            qraVar2.b(j38.z0);
            qraVar2.b(j38.Z0);
            qraVar2.b(j38.B0);
            qraVar2.b(j38.D0);
            qraVar2.b(j38.o5);
            cn.g3(new j64(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f44 f44Var = this.F1;
        if (f44Var != null && f44Var.isShowing()) {
            f44Var.dismiss();
        }
        p13 e = p13.e();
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
            C();
        }
        super.onLayout(z, i, i2, i3, i4);
        R();
        Y();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.O1 = true;
        boolean z = cn.E;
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
                    int i3 = l8c.tf;
                    setBackgroundColor(y(i3));
                    if (z2) {
                        view.setBackgroundColor(y(i3));
                    }
                }
                this.P1 = 0;
            }
        } else if (this.P1 != 1) {
            if (!this.N2) {
                setOutlineProvider(this.Q1);
                setClipToOutline(true);
                setElevation(cn.M(2.0f));
            }
            setBackgroundResource(2131232770);
            Drawable background = getBackground();
            int i4 = l8c.tf;
            background.setColorFilter(new PorterDuffColorFilter(y(i4), PorterDuff.Mode.MULTIPLY));
            if (z2 && this.y0) {
                view.setBackgroundColor(y(i4));
            }
            this.P1 = 1;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
        this.O1 = false;
        setTranslationY(getTranslationY());
    }

    public final void p() {
        HashMap hashMap = u24.a;
        pq7.e1().edit().putBoolean("filled_default", true).commit();
        u24.h.clear();
        u24.i.clear();
        u24.s();
        this.V.F(false);
    }

    public final void q(long j, boolean z) {
        d94 d94Var;
        di6 di6Var;
        View view;
        View view2;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet q0;
        h94 h94Var;
        int E;
        AnimatorSet animatorSet = this.Q0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (q0 = x57.e0(this.g1).q0(j)) != null && (E = (h94Var = this.C0).E(q0)) >= 0 && E < h94Var.b()) {
            F(E, cn.M(48.0f));
        }
        int i4 = 0;
        u84 u84Var = this.n0;
        if (u84Var != null) {
            u84Var.O = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            View view3 = this.H0;
            View view4 = this.l0;
            w64 w64Var = this.s0;
            View view5 = this.T;
            if (i5 == 0) {
                d94Var = this.c0;
                di6Var = this.U;
                view = this.M;
                view2 = view5;
            } else if (i5 == 1) {
                di6Var = this.m0;
                view = this.t0;
                view2 = view4;
                d94Var = w64Var;
            } else {
                d94Var = this.K0;
                di6Var = this.I0;
                view = this.F0;
                view2 = view3;
            }
            if (d94Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                c94 c94Var = d94Var.r;
                int i7 = i3;
                d94Var.d.setText("");
                if (c94Var != null) {
                    c94Var.Q1(null);
                    c94Var.O1();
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
                        fArr2[i6] = cn.M(36.0f);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view2, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = cn.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(d94Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = cn.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.Q0.setDuration(200L);
                    this.Q0.setInterpolator(m93.h);
                    this.Q0.addListener(new k8(this, di6Var, view2, (byte) 6));
                    this.Q0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (d94Var != w64Var) {
                        d94Var.setTranslationY(cn.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (view2 == view3) {
                        i2 = i6;
                        view2.setPadding(i2, cn.M(36.0f), i2, cn.M(44.0f) + this.s2);
                    } else {
                        i2 = i6;
                        if (view2 == view4) {
                            view2.setPadding(i2, cn.M(40.0f), i2, cn.M(44.0f) + this.s2);
                        } else {
                            if (view2 == view5) {
                                view2.setPadding(cn.M(5.0f), cn.M(36.0f), cn.M(5.0f), cn.M(44.0f) + this.s2);
                            }
                            i2 = 0;
                        }
                    }
                    di6Var.g1(i2, i2);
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
        h94 h94Var;
        boolean z2 = this.V2;
        this.V2 = z;
        if (z2 && !z) {
            int i = this.E1;
            if (i == 0) {
                a84 a84Var = this.V;
                if (a84Var != null) {
                    a84Var.F(false);
                }
            } else if (i == 1) {
                u84 u84Var = this.r0;
                if (u84Var != null) {
                    u84Var.f();
                }
            } else if (i == 2 && (h94Var = this.C0) != null) {
                h94Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(ko0 ko0Var) {
        h8c h8cVar = this.d2;
        View view = this.y;
        if (view != null) {
            io0 c = ko0Var.c(view, null, false);
            c.q(fie.e(h8cVar));
            c.s(cn.M(18.0f));
            c.r(cn.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.I;
        if (view2 != null) {
            io0 c2 = ko0Var.c(view2, null, false);
            c2.q(fie.e(h8cVar));
            c2.s(cn.M(18.0f));
            c2.r(cn.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            io0 c3 = ko0Var.c(view3, null, false);
            c3.q(fie.e(h8cVar));
            c3.s(cn.M(18.0f));
            c3.r(cn.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.H;
        if (view4 != null) {
            io0 c4 = ko0Var.c(view4, null, false);
            c4.q(fie.e(h8cVar));
            c4.s(cn.M(18.0f));
            c4.r(cn.M(6.0f));
            view4.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.s2 != i) {
            this.s2 = i;
            f(i, this.O);
            f(i, this.Q);
            f(cn.M(44.0f) + i, this.T);
            f(cn.M(44.0f) + i, this.H0);
            f(cn.M(44.0f) + i, this.l0);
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

    public void setDelegate(q84 q84Var) {
        this.x1 = q84Var;
    }

    public void setDragListener(x74 x74Var) {
        this.S0 = x74Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        c74 c74Var = this.K0;
        if (c74Var != null) {
            c74Var.d.setEnabled(z);
        }
        w64 w64Var = this.s0;
        if (w64Var != null) {
            w64Var.d.setEnabled(z);
        }
        r64 r64Var = this.c0;
        if (r64Var != null) {
            r64Var.d.setEnabled(z);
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
                u24.t();
                this.V.F(false);
                qra qraVar = this.P2;
                int i2 = this.g1;
                if (qraVar == null) {
                    qraVar = (qra) new kx0(j38.f(i2), this).b;
                    qraVar.b(j38.z0);
                    this.P2 = qraVar;
                }
                if (this.C0 != null) {
                    if (!this.Q2) {
                        this.Q2 = true;
                        qraVar.b(j38.Z0);
                    }
                    X(false);
                    C();
                }
                g(true);
                g(false);
                x57.e0(i2).Z0(true, true, false, 0);
                x57.e0(i2).Z0(false, true, false, 0);
                x57.e0(i2).Z0(false, true, false, 2);
            }
            j74 j74Var = this.X0;
            if (j74Var != null) {
                j74Var.a();
            }
        }
    }

    public final int t(float f) {
        return or2.p(l8c.u0(l8c.Fl, this.d2), (int) (f * 255.0f));
    }

    public final ai5 u(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.m0;
                }
                wo6.j(dg9.m(i, "Unexpected argument: "));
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
            hb5 hb5Var = this.o2;
            if (hb5Var != null) {
                hb5Var.a(y(l8c.X5));
            }
            pb8 pb8Var = this.x;
            if (pb8Var != null) {
                pb8Var.setIndicatorColor(or2.p(y(l8c.Af), 20));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final uo9 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.l0;
                }
                wo6.j(dg9.m(i, "Unexpected argument: "));
                return null;
            }
            return this.T;
        }
        return this.H0;
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            c74 c74Var = this.K0;
            c74Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            c74Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            zx4 zx4Var = this.L0;
            zx4Var.setAlpha(f4);
            zx4Var.setTranslationY((-cn.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            zx4Var.setVisibility(i5);
            wga wgaVar = this.Q;
            wgaVar.setAlpha(f4);
            wgaVar.setTranslationY(cn.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            wgaVar.setVisibility(i6);
            R();
            this.B0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            r64 r64Var = this.c0;
            r64Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            r64Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            zx4 zx4Var2 = this.b0;
            zx4Var2.setAlpha(f6);
            zx4Var2.setTranslationY((-cn.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            zx4Var2.setVisibility(i3);
            wga wgaVar2 = this.O;
            wgaVar2.setAlpha(f6);
            wgaVar2.setTranslationY(cn.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            wgaVar2.setVisibility(i6);
            R();
            this.N.invalidate();
        }
    }

    public final HorizontalScrollView x(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.t0;
                }
                wo6.j(dg9.m(i, "Unexpected argument: "));
                return null;
            }
            return this.M;
        }
        return this.F0;
    }

    public final int y(int i) {
        h8c h8cVar = this.d2;
        if (h8cVar != null) {
            return h8cVar.h(i);
        }
        return l8c.v0(null, i, false);
    }

    public final void z() {
        c74 c74Var = this.K0;
        if (c74Var != null) {
            c74Var.a();
        }
        w64 w64Var = this.s0;
        if (w64Var != null) {
            w64Var.a();
        }
        r64 r64Var = this.c0;
        if (r64Var != null) {
            r64Var.a();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
