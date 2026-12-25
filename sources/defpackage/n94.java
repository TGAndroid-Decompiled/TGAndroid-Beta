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
public class n94 extends FrameLayout implements w6c, fg4, r28, n16 {
    public static final int W2 = 0;
    public boolean A0;
    public boolean A1;
    public final Rect A2;
    public final v64 B0;
    public final TLRPC.StickerSetCovered[] B1;
    public final GradientDrawable B2;
    public final f94 C0;
    public final LongSparseArray C1;
    public int C2;
    public final i94 D0;
    public final LongSparseArray D1;
    public ArrayList D2;
    public final l64 E0;
    public int E1;
    public int E2;
    public final b74 F0;
    public final d44 F1;
    public long F2;
    public final c74 G0;
    public final int G1;
    public final ep0 G2;
    public final ImageView H;
    public final x64 H0;
    public final int[] H1;
    public ArrayList H2;
    public final ImageView I;
    public final y64 I0;
    public int I1;
    public Drawable I2;
    public AnimatorSet J;
    public l94 J0;
    public int J1;
    public int J2;
    public AnimatorSet K;
    public final a74 K0;
    public int K1;
    public int K2;
    public float L;
    public final xx4 L0;
    public int L1;
    public int L2;
    public final t74 M;
    public boolean M0;
    public int M1;
    public int M2;
    public final o74 N;
    public boolean N0;
    public TLRPC.ChatFull N1;
    public boolean N2;
    public final xfa O;
    public boolean O0;
    public boolean O1;
    public qqa O2;
    public final vx4 P;
    public final h84 P0;
    public int P1;
    public qqa P2;
    public final xfa Q;
    public AnimatorSet Q0;
    public final o3a Q1;
    public boolean Q2;
    public final vx4 R;
    public final ac R0;
    public boolean R1;
    public AnimatorSet R2;
    public final View S;
    public v74 S0;
    public int S1;
    public n64 S2;
    public final a84 T;
    public boolean T0;
    public boolean T1;
    public final h64 T2;
    public final p74 U;
    public final int[] U0;
    public boolean U1;
    public boolean U2;
    public final y74 V;
    public final ObjectAnimator[] V0;
    public w84 V1;
    public boolean V2;
    public final n84 W;
    public boolean W0;
    public float W1;
    public h74 X0;
    public float X1;
    public boolean Y0;
    public float Y1;
    public boolean Z0;
    public float Z1;
    public final ep0 a;
    public l94 a0;
    public String[] a1;
    public float a2;
    public final ep0 b;
    public final xx4 b0;
    public final Drawable[] b1;
    public boolean b2;
    public int c;
    public final p64 c0;
    public final Drawable[] c1;
    public final e c2;
    public final ArrayList d;
    public AnimatorSet d0;
    public final Drawable[] d1;
    public final z6c d2;
    public final ArrayList e;
    public final c97 e0;
    public final String[] e1;
    public final s6c e2;
    public boolean f;
    public final c97 f0;
    public final int f1;
    public final s6c f2;
    public boolean g0;
    public final int g1;
    public final boolean g2;
    public final d74 h;
    public final boolean h0;
    public final ArrayList h1;
    public PorterDuffColorFilter h2;
    public boolean i0;
    public int i1;
    public final x04 i2;
    public boolean j0;
    public int j1;
    public final k74 j2;
    public final r64 k0;
    public boolean k1;
    public boolean k2;
    public final s64 l0;
    public TLRPC.TL_messages_stickerSet l1;
    public final boolean l2;
    public final t84 m0;
    public ArrayList m1;
    public final ox3 m2;
    public final FrameLayout n;
    public final s84 n0;
    public ArrayList n1;
    public final ud0 n2;
    public final v84 o0;
    public ArrayList o1;
    public final fb5 o2;
    public final HashMap p0;
    public ArrayList p1;
    public final ia5 p2;
    public final l64 q0;
    public final ArrayList q1;
    public boolean q2;
    public final FrameLayout r;
    public final s84 r0;
    public final ArrayList r1;
    public boolean r2;
    public final FrameLayout s;
    public final u64 s0;
    public final ArrayList s1;
    public int s2;
    public final w74 t0;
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
    public final qa8 x;
    public int x0;
    public o84 x1;
    public long x2;
    public final e74 y;
    public boolean y0;
    public long y1;
    public boolean y2;
    public boolean z0;
    public boolean z1;
    public boolean z2;

    public n94(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final z6c z6cVar, boolean z6, boolean z7) {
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
        h64 h64Var;
        boolean z8;
        int i;
        o74 o74Var;
        boolean z9;
        Context context2;
        final z6c z6cVar2;
        fb5 fb5Var;
        ArrayList arrayList;
        ia5 ia5Var;
        y74 y74Var;
        int i2;
        boolean z10;
        y74 y74Var2;
        boolean z11;
        jo0 jo0Var;
        k93 k93Var = k93.h;
        this.a = new ep0(0, this, k93Var, 320L, false);
        this.b = new ep0(1, this, k93Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.g0 = true;
        this.o0 = new v84(this);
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
        int i3 = yuc.w0;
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
        this.i2 = new x04(this, (byte) 2);
        this.j2 = new k74(this);
        this.k2 = true;
        ia5 ia5Var2 = new ia5();
        this.p2 = ia5Var2;
        this.t2 = -1.0f;
        this.v2 = -1;
        this.w2 = -1;
        this.x2 = -1L;
        this.y2 = false;
        this.z2 = true;
        this.A2 = new Rect();
        this.B2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.G2 = new ep0(0, new i64(this, (byte) 3), k93Var, 380L, true);
        this.T2 = new h64(this, (byte) 1);
        this.U2 = false;
        this.y0 = z5;
        this.c2 = eVar;
        this.g2 = z;
        this.d2 = z6cVar;
        this.l2 = z7;
        fb5 fb5Var2 = new fb5();
        this.o2 = fb5Var2;
        fb5Var2.a(y(d7c.X5));
        if (z6) {
            s(true);
        }
        mr2.p(y(d7c.Fl), 30);
        int M = cn.M(50.0f);
        this.f1 = M;
        this.h0 = z4;
        if (z7) {
            y = t(0.4f);
            y2 = t(0.8f);
        } else {
            y = y(d7c.Df);
            y2 = y(d7c.Af);
        }
        s6c T = d7c.T(context, 2131232775, y, y2);
        if (z7) {
            y3 = t(0.4f);
            y4 = t(0.8f);
        } else {
            y3 = y(d7c.Df);
            y4 = y(d7c.Af);
        }
        s6c T2 = d7c.T(context, 2131232772, y3, y4);
        if (z7) {
            y5 = t(0.4f);
            y6 = t(0.8f);
        } else {
            y5 = y(d7c.Df);
            y6 = y(d7c.Af);
        }
        this.b1 = new Drawable[]{T, T2, d7c.T(context, 2131232776, y5, y6)};
        if (z7) {
            y7 = t(0.4f);
            y8 = t(0.8f);
        } else {
            y7 = y(d7c.yf);
            y8 = y(d7c.Af);
        }
        s6c T3 = d7c.T(context, 2131232140, y7, y8);
        if (z7) {
            y9 = t(0.4f);
            y10 = t(0.8f);
        } else {
            y9 = y(d7c.yf);
            y10 = y(d7c.Af);
        }
        s6c T4 = d7c.T(context, 2131231070, y9, y10);
        if (z7) {
            y11 = t(0.4f);
            y12 = t(0.8f);
        } else {
            y11 = y(d7c.yf);
            y12 = y(d7c.Af);
        }
        s6c T5 = d7c.T(context, 2131231073, y11, y12);
        if (z7) {
            y13 = t(0.4f);
            y14 = t(0.8f);
        } else {
            y13 = y(d7c.yf);
            y14 = y(d7c.Af);
        }
        s6c T6 = d7c.T(context, 2131231071, y13, y14);
        this.e2 = T6;
        int i4 = d7c.Cf;
        s6c T7 = d7c.T(context, 2131231072, y(i4), y(i4));
        this.f2 = T7;
        this.c1 = new Drawable[]{T3, T4, T5, new LayerDrawable(new Drawable[]{T6, T7})};
        if (z7) {
            y15 = t(0.4f);
            y16 = t(0.8f);
        } else {
            y15 = y(d7c.yf);
            y16 = y(d7c.Af);
        }
        s6c T8 = d7c.T(context, 2131232140, y15, y16);
        if (z7) {
            y17 = t(0.4f);
            y18 = t(0.8f);
        } else {
            y17 = y(d7c.yf);
            y18 = y(d7c.Af);
        }
        this.d1 = new Drawable[]{T8, d7c.T(context, 2131232802, y17, y18)};
        this.e1 = new String[]{uo6.M0(2131751118, null), uo6.M0(2131751117, null), uo6.M0(2131751116, null), uo6.M0(2131751115, null), uo6.M0(2131751114, null), uo6.M0(2131751113, null), uo6.M0(2131751112, null), uo6.M0(2131751111, null)};
        this.N1 = chatFull;
        Paint paint = new Paint(1);
        this.w1 = paint;
        paint.setColor(y(d7c.Mf));
        tk tkVar = s3d.a;
        this.Q1 = new o3a(cn.M(6.0f));
        o74 o74Var2 = new o74(this, context);
        this.N = o74Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = o74Var2;
        arrayList2.add(obj);
        if (z) {
            i57.e0(i3).E(5);
            i57.e0(i3).z();
            this.h2 = new PorterDuffColorFilter(y(d7c.xi), PorterDuff.Mode.SRC_IN);
        }
        a84 a84Var = new a84(this, context);
        this.T = a84Var;
        ia5Var2.b(a84Var);
        rh3 rh3Var = new rh3();
        rh3Var.c = (short) 220;
        rh3Var.e = (short) 220;
        rh3Var.f = (short) 160;
        rh3Var.g = (short) 160;
        rh3Var.i = k93.g;
        a84Var.setItemAnimator(rh3Var);
        a84Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final n94 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                n94 n94Var = this.b;
                switch (b) {
                    case 0:
                        n13 e = n13.e();
                        a84 a84Var2 = n94Var.T;
                        n94Var.getMeasuredHeight();
                        return e.i(motionEvent, a84Var2, null, n94Var.j2, z6cVar);
                    case 1:
                        return n13.e().i(motionEvent, n94Var.l0, n94Var.q0, n94Var.j2, z6cVar);
                    default:
                        n13 e2 = n13.e();
                        x64 x64Var = n94Var.H0;
                        n94Var.getMeasuredHeight();
                        return e2.i(motionEvent, x64Var, n94Var.E0, n94Var.j2, z6cVar);
                }
            }
        });
        a84Var.setOnItemLongClickListener(new i64(this, (byte) 1));
        a84Var.setInstantClick(true);
        p74 p74Var = new p74(this);
        this.U = p74Var;
        a84Var.setLayoutManager(p74Var);
        a84Var.setTopGlowOffset(cn.M(38.0f));
        a84Var.setBottomGlowOffset(cn.M(36.0f));
        a84Var.setPadding(cn.M(5.0f), cn.M(36.0f), cn.M(5.0f), cn.M(44.0f));
        int i5 = d7c.tf;
        f8c.l(a84Var, 21, i5, z6cVar);
        a84Var.setItemSelectorColorProvider(new fv3((byte) 13));
        a84Var.setClipToPadding(false);
        p74Var.O = new q74(this);
        y74 y74Var3 = new y74(this);
        this.V = y74Var3;
        a84Var.setAdapter(y74Var3);
        a84Var.i(new mt(this, (byte) 6));
        this.W = new n84(this, context);
        o74Var2.addView(a84Var, eff.c(-1.0f, -1));
        c97 c97Var = new c97(a84Var, p74Var);
        this.f0 = c97Var;
        c97Var.i = new r74(this);
        a84Var.setOnScrollListener(new s74(this));
        if (eVar != null) {
            h64Var = new h64(this, (byte) 2);
            i = -1;
            o74Var = o74Var2;
            z9 = z7;
            context2 = context;
            z6cVar2 = z6cVar;
            fb5Var = fb5Var2;
            arrayList = arrayList2;
            ia5Var = ia5Var2;
            y74Var = y74Var3;
            i2 = i4;
            z8 = z;
        } else {
            h64Var = null;
            z8 = z;
            i = -1;
            o74Var = o74Var2;
            z9 = z7;
            context2 = context;
            z6cVar2 = z6cVar;
            fb5Var = fb5Var2;
            arrayList = arrayList2;
            ia5Var = ia5Var2;
            y74Var = y74Var3;
            i2 = i4;
        }
        t74 t74Var = new t74(this, context2, z6cVar2, z8, h64Var, z9);
        this.M = t74Var;
        if (z4) {
            p64 p64Var = new p64(this, context2);
            this.c0 = p64Var;
            o74Var.addView(p64Var, new FrameLayout.LayoutParams(i, cn.i1() + M));
            p64Var.d.setOnFocusChangeListener(new q64(this));
            xx4 xx4Var = new xx4(context2, z6cVar2);
            this.b0 = xx4Var;
            xx4Var.setVisibility(8);
            xx4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final n94 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    b94 b94Var;
                    byte b = r2;
                    n94 n94Var = this.b;
                    switch (b) {
                        case 0:
                            n84 n84Var = n94Var.W;
                            i84 i84Var = n84Var.c;
                            int childCount = i84Var.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                ((wx4) i84Var.getChildAt(i6)).a(false, true);
                            }
                            n84Var.d = 0L;
                            n84Var.J.b.a(false, true);
                            n84Var.f();
                            return;
                        case 1:
                            i94 i94Var = n94Var.D0;
                            i84 i84Var2 = i94Var.c;
                            int childCount2 = i84Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((wx4) i84Var2.getChildAt(i7)).a(false, true);
                            }
                            i94Var.d = 0L;
                            i94Var.U.a.a(false, true);
                            i94Var.f();
                            return;
                        case 2:
                            o84 o84Var = n94Var.x1;
                            if (o84Var != null) {
                                o84Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = n94Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                b94Var = n94Var.c0;
                            } else if (currentItem == 1) {
                                b94Var = n94Var.s0;
                            } else {
                                b94Var = n94Var.K0;
                            }
                            if (b94Var != null) {
                                z84 z84Var = b94Var.d;
                                z84Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                z84Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                z84Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            o74Var.addView(xx4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(y(i5)) >= 255) {
            f8c.h(i5, z6cVar2, t74Var);
        }
        y74Var.G(true);
        t74Var.p(getEmojipacks());
        o74Var.addView(t74Var, eff.c(36.0f, i));
        View view = new View(context2);
        this.S = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i6 = d7c.wf;
        f8c.h(i6, z6cVar2, view);
        y74 y74Var4 = y74Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, cn.i1(), 51);
        layoutParams.topMargin = cn.M(36.0f);
        o74Var.addView(view, layoutParams);
        vx4 vx4Var = new vx4(context2, z6cVar2);
        this.P = vx4Var;
        xfa xfaVar = new xfa(context2, z6cVar2, (byte) 16);
        this.O = xfaVar;
        xfaVar.setVisibility(8);
        xfaVar.addView(vx4Var, eff.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        o74Var.addView(xfaVar, eff.e(i, -2, 80));
        if (z2) {
            aca acaVar = aca.b;
            if (z3) {
                r64 r64Var = new r64(this, context2);
                this.k0 = r64Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = r64Var;
                arrayList.add(obj2);
                s64 s64Var = new s64(this, context2);
                this.l0 = s64Var;
                ia5Var.b(s64Var);
                s64Var.setClipToPadding(false);
                t84 t84Var = new t84(this);
                this.m0 = t84Var;
                s64Var.setLayoutManager(t84Var);
                s64Var.i(new t64(this));
                s64Var.setPadding(0, M, 0, cn.M(44.0f) + this.s2);
                ((o4b) s64Var.getItemAnimator()).m = false;
                s84 s84Var = new s84(this, context2, true, Integer.MAX_VALUE);
                this.r0 = s84Var;
                s64Var.setAdapter(s84Var);
                this.n0 = new s84(this, context2, false, 0);
                s64Var.setOnScrollListener(new m94(this, 2));
                s64Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final n94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        n94 n94Var = this.b;
                        switch (b) {
                            case 0:
                                n13 e = n13.e();
                                a84 a84Var2 = n94Var.T;
                                n94Var.getMeasuredHeight();
                                return e.i(motionEvent, a84Var2, null, n94Var.j2, z6cVar2);
                            case 1:
                                return n13.e().i(motionEvent, n94Var.l0, n94Var.q0, n94Var.j2, z6cVar2);
                            default:
                                n13 e2 = n13.e();
                                x64 x64Var = n94Var.H0;
                                n94Var.getMeasuredHeight();
                                return e2.i(motionEvent, x64Var, n94Var.E0, n94Var.j2, z6cVar2);
                        }
                    }
                });
                ?? r12 = new in9(this) {
                    public final n94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void d(int i7, View view2) {
                        int i8;
                        String str;
                        byte b = r2;
                        n94 n94Var = this.b;
                        switch (b) {
                            case 0:
                                s64 s64Var2 = n94Var.l0;
                                s84 s84Var2 = n94Var.n0;
                                s84 s84Var3 = n94Var.r0;
                                if (n94Var.x1 != null) {
                                    s84Var3.getClass();
                                    ArrayList arrayList3 = s84Var3.y;
                                    if (s64Var2.getAdapter() == s84Var3) {
                                        if (i7 >= 0) {
                                            int i9 = s84Var3.L;
                                            if (i7 < i9) {
                                                n94Var.x1.u(view2, n94Var.m1.get(i7), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i9 > 0) {
                                                i8 = (i7 - i9) - 1;
                                            } else {
                                                i8 = i7;
                                            }
                                            if (i8 >= 0 && i8 < arrayList3.size()) {
                                                n94Var.x1.u(view2, arrayList3.get(i8), null, s84Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (s64Var2.getAdapter() == s84Var2 && i7 >= 0 && i7 < s84Var2.y.size()) {
                                        n94Var.x1.u(view2, s84Var2.y.get(i7), s84Var2.x, s84Var2.n, true, 0, 0);
                                        n94Var.W();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                zn9 adapter = n94Var.H0.getAdapter();
                                i94 i94Var = n94Var.D0;
                                if (adapter == i94Var) {
                                    str = i94Var.R;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof nlb) {
                                    nlb nlbVar = (nlb) view2;
                                    if (nlbVar.getSticker() != null && qh7.i4(nlbVar.getSticker()) && !yuc.h(k5.a(n94Var.g1).a).p()) {
                                        n13.e().n(nlbVar);
                                        return;
                                    }
                                    n13.e().k();
                                    if (!nlbVar.r) {
                                        nlbVar.r = true;
                                        nlbVar.n = 0.5f;
                                        nlbVar.y = 0L;
                                        mlb mlbVar = nlbVar.a;
                                        mlbVar.setAlpha(0.5f * nlbVar.L);
                                        mlbVar.invalidate();
                                        nlbVar.s = System.currentTimeMillis();
                                        nlbVar.invalidate();
                                        n94Var.x1.x(nlbVar, nlbVar.getSticker(), str2, nlbVar.getParentObject(), nlbVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.q0 = r12;
                s64Var.setOnItemClickListener((in9) r12);
                r64Var.addView(s64Var, eff.c(-1.0f, -1));
                u64 u64Var = new u64(this, context2);
                this.s0 = u64Var;
                r64Var.addView(u64Var, new FrameLayout.LayoutParams(-1, cn.i1() + M));
                w74 w74Var = new w74(this, context2, z6cVar2);
                this.t0 = w74Var;
                w74Var.setType(acaVar);
                w74Var.setUnderlineHeight(cn.i1());
                w74Var.setIndicatorColor(y(i2));
                w74Var.setUnderlineColor(y(i6));
                f8c.h(i5, z6cVar2, w74Var);
                V();
                w74Var.setDelegate(new i64(this, (byte) 2));
                s84Var.F("", "", true, true, true);
            }
            v64 v64Var = new v64(this, context2, z5);
            this.B0 = v64Var;
            i57.e0(i3).E(0);
            i57.e0(i3).A();
            x64 x64Var = new x64(this, context2);
            this.H0 = x64Var;
            ia5Var.b(x64Var);
            y64 y64Var = new y64(this);
            this.I0 = y64Var;
            x64Var.setLayoutManager(y64Var);
            y64Var.O = new z64(this);
            x64Var.setPadding(0, cn.M(36.0f), 0, cn.M(44.0f));
            x64Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = v64Var;
            arrayList.add(obj3);
            this.D0 = new i94(this, context2);
            f94 f94Var = new f94(this, context2);
            this.C0 = f94Var;
            x64Var.setAdapter(f94Var);
            x64Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final n94 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    n94 n94Var = this.b;
                    switch (b) {
                        case 0:
                            n13 e = n13.e();
                            a84 a84Var2 = n94Var.T;
                            n94Var.getMeasuredHeight();
                            return e.i(motionEvent, a84Var2, null, n94Var.j2, z6cVar2);
                        case 1:
                            return n13.e().i(motionEvent, n94Var.l0, n94Var.q0, n94Var.j2, z6cVar2);
                        default:
                            n13 e2 = n13.e();
                            x64 x64Var2 = n94Var.H0;
                            n94Var.getMeasuredHeight();
                            return e2.i(motionEvent, x64Var2, n94Var.E0, n94Var.j2, z6cVar2);
                    }
                }
            });
            ?? r4 = new in9(this) {
                public final n94 b;

                {
                    this.b = this;
                }

                @Override
                public final void d(int i7, View view2) {
                    int i8;
                    String str;
                    byte b = r2;
                    n94 n94Var = this.b;
                    switch (b) {
                        case 0:
                            s64 s64Var2 = n94Var.l0;
                            s84 s84Var2 = n94Var.n0;
                            s84 s84Var3 = n94Var.r0;
                            if (n94Var.x1 != null) {
                                s84Var3.getClass();
                                ArrayList arrayList3 = s84Var3.y;
                                if (s64Var2.getAdapter() == s84Var3) {
                                    if (i7 >= 0) {
                                        int i9 = s84Var3.L;
                                        if (i7 < i9) {
                                            n94Var.x1.u(view2, n94Var.m1.get(i7), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i9 > 0) {
                                            i8 = (i7 - i9) - 1;
                                        } else {
                                            i8 = i7;
                                        }
                                        if (i8 >= 0 && i8 < arrayList3.size()) {
                                            n94Var.x1.u(view2, arrayList3.get(i8), null, s84Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (s64Var2.getAdapter() == s84Var2 && i7 >= 0 && i7 < s84Var2.y.size()) {
                                    n94Var.x1.u(view2, s84Var2.y.get(i7), s84Var2.x, s84Var2.n, true, 0, 0);
                                    n94Var.W();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            zn9 adapter = n94Var.H0.getAdapter();
                            i94 i94Var = n94Var.D0;
                            if (adapter == i94Var) {
                                str = i94Var.R;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof nlb) {
                                nlb nlbVar = (nlb) view2;
                                if (nlbVar.getSticker() != null && qh7.i4(nlbVar.getSticker()) && !yuc.h(k5.a(n94Var.g1).a).p()) {
                                    n13.e().n(nlbVar);
                                    return;
                                }
                                n13.e().k();
                                if (!nlbVar.r) {
                                    nlbVar.r = true;
                                    nlbVar.n = 0.5f;
                                    nlbVar.y = 0L;
                                    mlb mlbVar = nlbVar.a;
                                    mlbVar.setAlpha(0.5f * nlbVar.L);
                                    mlbVar.invalidate();
                                    nlbVar.s = System.currentTimeMillis();
                                    nlbVar.invalidate();
                                    n94Var.x1.x(nlbVar, nlbVar.getSticker(), str2, nlbVar.getParentObject(), nlbVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.E0 = r4;
            x64Var.setOnItemClickListener((in9) r4);
            f8c.l(x64Var, 21, i5, z6cVar2);
            v64Var.addView(x64Var);
            this.e0 = new c97(x64Var, y64Var);
            a74 a74Var = new a74(this, context2);
            this.K0 = a74Var;
            v64Var.addView(a74Var, new FrameLayout.LayoutParams(-1, cn.i1() + M));
            xx4 xx4Var2 = new xx4(context2, z6cVar2);
            this.L0 = xx4Var2;
            xx4Var2.setVisibility(8);
            xx4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final n94 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    b94 b94Var;
                    byte b = r2;
                    n94 n94Var = this.b;
                    switch (b) {
                        case 0:
                            n84 n84Var = n94Var.W;
                            i84 i84Var = n84Var.c;
                            int childCount = i84Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((wx4) i84Var.getChildAt(i62)).a(false, true);
                            }
                            n84Var.d = 0L;
                            n84Var.J.b.a(false, true);
                            n84Var.f();
                            return;
                        case 1:
                            i94 i94Var = n94Var.D0;
                            i84 i84Var2 = i94Var.c;
                            int childCount2 = i84Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((wx4) i84Var2.getChildAt(i7)).a(false, true);
                            }
                            i94Var.d = 0L;
                            i94Var.U.a.a(false, true);
                            i94Var.f();
                            return;
                        case 2:
                            o84 o84Var = n94Var.x1;
                            if (o84Var != null) {
                                o84Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = n94Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                b94Var = n94Var.c0;
                            } else if (currentItem == 1) {
                                b94Var = n94Var.s0;
                            } else {
                                b94Var = n94Var.K0;
                            }
                            if (b94Var != null) {
                                z84 z84Var = b94Var.d;
                                z84Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                z84Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                z84Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            v64Var.addView(xx4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            b74 b74Var = new b74(this, context2, z6cVar2, eVar, z10);
            this.F0 = b74Var;
            b74Var.setDragEnabled(true);
            b74Var.setWillNotDraw(false);
            b74Var.setType(acaVar);
            b74Var.setUnderlineHeight(x64Var.canScrollVertically(-1) ? cn.i1() : 0);
            b74Var.setIndicatorColor(y(i2));
            b74Var.setUnderlineColor(y(i6));
            if (viewGroup != null && z10) {
                c74 c74Var = new c74(this, context2);
                this.G0 = c74Var;
                c74Var.addView(b74Var, eff.e(-1, 36, 51));
                viewGroup.addView(c74Var, eff.c(-2.0f, -1));
            } else {
                v64Var.addView(b74Var, eff.e(-1, 36, 51));
            }
            X(true);
            b74Var.setDelegate(new i64(this, (byte) 4));
            x64Var.setOnScrollListener(new m94(this, 0));
            vx4 vx4Var2 = new vx4(context2, z6cVar2);
            this.R = vx4Var2;
            xfa xfaVar2 = new xfa(context2, z6cVar2, (byte) 16);
            this.Q = xfaVar2;
            xfaVar2.setVisibility(8);
            xfaVar2.addView(vx4Var2, eff.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            v64Var.addView(xfaVar2, eff.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        d74 d74Var = new d74(this, context2);
        this.h = d74Var;
        d74Var.b(new ba5(ia5Var, d74Var));
        d74Var.setOverScrollMode(2);
        h84 h84Var = new h84(this);
        this.P0 = h84Var;
        d74Var.setAdapter(h84Var);
        e74 e74Var = new e74(this, context2);
        this.y = e74Var;
        e74Var.setHapticFeedbackEnabled(true);
        e74Var.setImageResource(2131232771);
        int t = z7 ? t(0.6f) : y(d7c.Df);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e74Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        e74Var.setScaleType(scaleType);
        e74Var.setContentDescription(uo6.M0(2131754916, null));
        e74Var.setFocusable(true);
        e74Var.setOnClickListener(new Object());
        slf.a(e74Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, eff.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (cn.i1() / cn.p) + 40.0f));
        } else {
            addView(frameLayout, eff.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, eff.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, cn.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, eff.e(-1, 48, 80));
            frameLayout3.addView(e74Var, eff.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.H = imageView;
                imageView.setImageResource(2131232774);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(d7c.Df), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(uo6.M0(2131745051, null));
                slf.a(imageView);
                frameLayout3.addView(imageView, eff.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final n94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        b94 b94Var;
                        byte b = r2;
                        n94 n94Var = this.b;
                        switch (b) {
                            case 0:
                                n84 n84Var = n94Var.W;
                                i84 i84Var = n84Var.c;
                                int childCount = i84Var.getChildCount();
                                for (int i62 = 0; i62 < childCount; i62++) {
                                    ((wx4) i84Var.getChildAt(i62)).a(false, true);
                                }
                                n84Var.d = 0L;
                                n84Var.J.b.a(false, true);
                                n84Var.f();
                                return;
                            case 1:
                                i94 i94Var = n94Var.D0;
                                i84 i84Var2 = i94Var.c;
                                int childCount2 = i84Var2.getChildCount();
                                for (int i7 = 0; i7 < childCount2; i7++) {
                                    ((wx4) i84Var2.getChildAt(i7)).a(false, true);
                                }
                                i94Var.d = 0L;
                                i94Var.U.a.a(false, true);
                                i94Var.f();
                                return;
                            case 2:
                                o84 o84Var = n94Var.x1;
                                if (o84Var != null) {
                                    o84Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = n94Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    b94Var = n94Var.c0;
                                } else if (currentItem == 1) {
                                    b94Var = n94Var.s0;
                                } else {
                                    b94Var = n94Var.K0;
                                }
                                if (b94Var != null) {
                                    z84 z84Var = b94Var.d;
                                    z84Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    z84Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    z84Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            qa8 qa8Var = new qa8(context2, z6cVar2);
            this.x = qa8Var;
            qa8Var.setViewPager(d74Var);
            qa8Var.setShouldExpand(false);
            qa8Var.setIndicatorHeight(cn.M(3.0f));
            qa8Var.setIndicatorColor(mr2.p(y(d7c.Af), 20));
            qa8Var.setUnderlineHeight(0);
            qa8Var.setTabPaddingLeftRight(cn.M(11.0f));
            qa8Var.setPadding(cn.M(4.0f), cn.M(11.0f), cn.M(4.0f), cn.M(11.0f));
            frameLayout3.addView(qa8Var, eff.e(-2, 48, 81));
            qa8Var.setOnPageChangeListener(new g74(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.I = imageView2;
            imageView2.setImageResource(2131232773);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(d7c.Df), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(uo6.M0(2131745398, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, eff.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final n94 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    b94 b94Var;
                    byte b = r2;
                    n94 n94Var = this.b;
                    switch (b) {
                        case 0:
                            n84 n84Var = n94Var.W;
                            i84 i84Var = n84Var.c;
                            int childCount = i84Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((wx4) i84Var.getChildAt(i62)).a(false, true);
                            }
                            n84Var.d = 0L;
                            n84Var.J.b.a(false, true);
                            n84Var.f();
                            return;
                        case 1:
                            i94 i94Var = n94Var.D0;
                            i84 i84Var2 = i94Var.c;
                            int childCount2 = i84Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((wx4) i84Var2.getChildAt(i7)).a(false, true);
                            }
                            i94Var.d = 0L;
                            i94Var.U.a.a(false, true);
                            i94Var.f();
                            return;
                        case 2:
                            o84 o84Var = n94Var.x1;
                            if (o84Var != null) {
                                o84Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = n94Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                b94Var = n94Var.c0;
                            } else if (currentItem == 1) {
                                b94Var = n94Var.s0;
                            } else {
                                b94Var = n94Var.K0;
                            }
                            if (b94Var != null) {
                                z84 z84Var = b94Var.d;
                                z84Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                z84Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                z84Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, eff.d(56, 48.0f, (uo6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            k3a g0 = d7c.g0(cn.M(56.0f), y(i5), y(i5));
            slf.a(e74Var);
            e74Var.setPadding(0, 0, cn.M(2.0f), 0);
            e74Var.setBackground(g0);
            e74Var.setContentDescription(uo6.M0(2131754916, null));
            e74Var.setFocusable(true);
            frameLayout3.addView(e74Var, eff.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(d74Var, 0, eff.e(-1, -1, 51));
        ac acVar = new ac(context2, (byte) 18);
        this.R0 = acVar;
        int M2 = cn.M(6.0f);
        int i7 = d7c.bg;
        ShapeDrawable Z = d7c.Z(M2, y(i7));
        b8c M3 = f8c.M(i7);
        acVar.setBackground(Z);
        f8c.j(acVar, Z, M3, null, z6cVar2);
        f8c.X(acVar, d7c.ag, z6cVar2);
        acVar.setPadding(cn.M(12.0f), cn.M(7.0f), cn.M(12.0f), cn.M(7.0f));
        acVar.setGravity(16);
        acVar.setTextSize(1, 14.0f);
        acVar.setVisibility(4);
        addView(acVar, eff.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.G1 = cn.M(cn.S1() ? 40.0f : 32.0f);
        Field field = d44.f;
        d44 d44Var = new d44(new c44(context2, z6cVar2));
        Field field2 = d44.f;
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
            d44.f = field2;
        }
        if (field2 != null) {
            try {
                d44Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(d44Var);
                d44.f.set(d44Var, d44.g);
            } catch (Exception unused3) {
                d44Var.a = null;
            }
        }
        this.F1 = d44Var;
        d44Var.c.setOnSelectionUpdateListener(new nc2(this, (byte) 24));
        this.E1 = cq7.f1().getInt("selected_page", 0);
        HashMap hashMap = s24.h;
        if (!s24.k) {
            s24.k = true;
            SharedPreferences f1 = cq7.f1();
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
                    s24.s();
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
                        String[] strArr2 = s24.o;
                        if (i12 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i12], Integer.valueOf(strArr2.length - i12));
                        i12++;
                    }
                    f1.edit().putBoolean("filled_default", true).commit();
                    s24.s();
                }
                s24.t();
            } catch (Exception e) {
                rk4.g(e, true);
            }
            try {
                String string3 = f1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        s24.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z11 = true;
                rk4.g(e2, true);
                y74Var2 = y74Var4;
            }
        }
        y74Var2 = y74Var4;
        z11 = true;
        y74Var2.F(false);
        H(z11, z2, z3, false);
        if (Build.VERSION.SDK_INT >= 31) {
            ox3 ox3Var = new ox3(false);
            this.m2 = ox3Var;
            ia5Var.a(ox3Var);
            jb5 jb5Var = new jb5(null);
            jb5Var.f = fb5Var;
            jb5Var.d = ox3Var;
            jb5Var.e = -2;
            jo0Var = new jo0(jb5Var, jb5Var, jb5Var);
            jo0Var.k = true;
            int M4 = cn.M(ml6.e(262144) ? 8.0f : 48.0f);
            jo0Var.d = M4;
            jo0Var.e = M4;
            jo0Var.j = ia5Var;
        } else {
            fb5 fb5Var3 = fb5Var;
            jo0Var = new jo0(fb5Var3, fb5Var3, fb5Var3);
            jo0Var.j = ia5Var;
            this.m2 = null;
        }
        this.n2 = new ud0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(jo0Var);
        ia5Var.i(this);
        ia5Var.a = new i64(this, (byte) 0);
    }

    public static String c(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (gw2.c(str) != null) {
            if (gw2.c(str) == null) {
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
        if (s24.b(str)) {
            str = yw2.n(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = yw2.n(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = yw2.n(3, 0, str);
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
        qqa qqaVar = this.O2;
        if (qqaVar != null) {
            qqaVar.a();
            this.O2 = null;
        }
        qqa qqaVar2 = this.P2;
        if (qqaVar2 != null) {
            qqaVar2.a();
            this.P2 = null;
            this.Q2 = false;
        }
    }

    public final void B(boolean z, boolean z2) {
        a94 a94Var;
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
        d74 d74Var = this.h;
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
                if (d74Var.getCurrentItem() != 2) {
                    d74Var.x(2, false);
                }
                b74 b74Var = this.F0;
                if (b74Var != null) {
                    this.W0 = true;
                    int i3 = this.K1;
                    if (i3 >= 0) {
                        b74Var.m(i3);
                    } else {
                        int i4 = this.J1;
                        if (i4 >= 0) {
                            b74Var.m(i4);
                        } else {
                            b74Var.m(this.I1);
                        }
                    }
                    this.W0 = false;
                    this.I0.g1(0, 0);
                }
            } else if (i2 == 2) {
                K(false, false);
                P(false, false);
                if (d74Var.getCurrentItem() != 1) {
                    d74Var.x(1, false);
                }
                w74 w74Var = this.t0;
                if (w74Var != null) {
                    w74Var.m(0);
                }
                u64 u64Var = this.s0;
                if (u64Var != null && (a94Var = u64Var.r) != null) {
                    a94Var.R1(null);
                }
            }
        } else {
            K(true, false);
            P(false, false);
            if (d74Var.getCurrentItem() != 0) {
                d74Var.x(0, !z);
            }
            if (z2) {
                cn.h3(new h64(this, (byte) 3), 350L);
            }
        }
        L(true);
    }

    public final void C() {
        f94 f94Var = this.C0;
        if (f94Var != null) {
            f94Var.f();
        }
        i94 i94Var = this.D0;
        if (i94Var != null) {
            i94Var.f();
        }
        if (n13.e().E) {
            n13.e().b();
        }
        n13.e().k();
    }

    public final void D(int i) {
        o84 o84Var = this.x1;
        if ((o84Var != null && o84Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView x = x(i);
        this.U0[i] = 0;
        x.setTranslationY(0.0f);
    }

    public final void E(int i, int i2) {
        p74 p74Var = this.U;
        View m = p74Var.m(i);
        int K0 = p74Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > p74Var.J * 9.0f) || !xwa.c()) {
            if (p74Var.K0() < i) {
                i3 = 0;
            }
            c97 c97Var = this.f0;
            c97Var.b = i3;
            c97Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        d34 d34Var = new d34((byte) 1, this.T.getContext(), this);
        d34Var.a = i;
        d34Var.p = i2;
        p74Var.v0(d34Var);
    }

    public final void F(int i, int i2) {
        y64 y64Var = this.I0;
        View m = y64Var.m(i);
        int K0 = y64Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (y64Var.K0() < i) {
                i3 = 0;
            }
            c97 c97Var = this.e0;
            c97Var.b = i3;
            c97Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        this.H0.E0(i);
    }

    public final void G(w84 w84Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        o84 o84Var;
        b61 b61Var;
        if (w84Var != null) {
            if (w84Var.getSpan() != null) {
                if (this.x1 != null) {
                    long j = w84Var.getSpan().documentId;
                    TLRPC.Document document = w84Var.getSpan().document;
                    b84 b84Var = w84Var.e;
                    if (b84Var != null && b84Var.i) {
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
                            b84 b84Var2 = (b84) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = b84Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) b84Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) b84Var2.c.get(i2);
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
                        str4 = qh7.V(document);
                    } else {
                        str4 = null;
                    }
                    if (!qh7.y3(document) && !yuc.h(i3).p() && (((o84Var = this.x1) == null || !o84Var.h()) && !this.Y0 && !z)) {
                        L(false);
                        e eVar = this.c2;
                        if (eVar != null) {
                            b61Var = b61.b0(eVar);
                        } else {
                            b61Var = new b61(this.r, this.d2);
                        }
                        if (!this.k2 && eVar != null) {
                            b61Var.K(2131624202, cn.W2(uo6.M0(2131743312, null)), uo6.M0(2131747382, null), new h64(this, (byte) 5)).j();
                        } else {
                            b61Var.r(document, cn.W2(uo6.M0(2131743313, null)), uo6.M0(2131746599, null), new h64(this, (byte) 4)).j();
                        }
                        this.k2 = !this.k2;
                        return;
                    }
                    this.F2 = SystemClock.elapsedRealtime();
                    L(true);
                    d("animated_" + j);
                    this.x1.w(j, document, str4, w84Var.b);
                    return;
                }
                return;
            }
            this.F2 = SystemClock.elapsedRealtime();
            L(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) w84Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!w84Var.b && (str3 = (String) s24.j.get(str2)) != null) {
                    str2 = c(str2, str3);
                }
                d(str2);
                o84 o84Var2 = this.x1;
                if (o84Var2 != null) {
                    o84Var2.m(s24.c(str2));
                    return;
                }
                return;
            }
            o84 o84Var3 = this.x1;
            if (o84Var3 != null) {
                o84Var3.m(s24.c(str));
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
            if (((j94) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((j94) arrayList2.get(i));
            }
            if (((j94) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((j94) arrayList2.get(i));
            }
            if (((j94) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((j94) arrayList2.get(i));
            }
            i++;
        }
        qa8 qa8Var = this.x;
        if (qa8Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            cn.X3(qa8Var, z5, 1.0f, true, z4);
        }
        d74 d74Var = this.h;
        if (d74Var != null) {
            d74Var.setAdapter(null);
            d74Var.setAdapter(this.P0);
            if (qa8Var != null) {
                qa8Var.setViewPager(d74Var);
            }
        }
    }

    public final void I(final vx4 vx4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        i94 i94Var;
        n84 n84Var;
        if (stickerSet != null) {
            if (!z || (n84Var = this.W) == null || n84Var.d == stickerSet.id) {
                if (!z && (i94Var = this.D0) != null && i94Var.d != stickerSet.id) {
                    return;
                }
                final boolean E0 = i57.e0(this.g1).E0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (E0) {
                    if (z3) {
                        G = uo6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = uo6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = uo6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = uo6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = uo6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = uo6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                vx4Var.i(G, z2, true);
                vx4Var.p0.a(!E0, z2);
                vx4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        n94 n94Var = n94.this;
                        i57 e0 = i57.e0(n94Var.g1);
                        Context context = n94Var.getContext();
                        if (E0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = n94Var.c2;
                        FrameLayout frameLayout = n94Var.s;
                        vx4 vx4Var2 = vx4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        e0.k2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new zna(n94Var, vx4Var2, tLObject2, stickerSet2, document2, z6), false);
                        n94Var.I(vx4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void J(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        qa8 qa8Var = this.x;
        if (qa8Var != null) {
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
            LinearLayout linearLayout = qa8Var.d;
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
                d74 d74Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && d74Var.getCurrentItem() != 0) {
                        K(true, true);
                        P(false, true);
                        d74Var.x(0, false);
                    }
                } else if (i2 != 0 && d74Var.getCurrentItem() != 1) {
                    K(false, true);
                    P(false, true);
                    d74Var.x(1, false);
                }
            }
        }
    }

    public final void K(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        e74 e74Var = this.y;
        Object tag = e74Var.getTag();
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
            e74Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    e74Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.J = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(e74Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(e74Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(e74Var, View.SCALE_Y, f5));
                this.J.setDuration(200L);
                this.J.setInterpolator(k93.g);
                this.J.addListener(new l74(this, z, (byte) 0));
                this.J.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            e74Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            e74Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            e74Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            e74Var.setVisibility(i);
        }
    }

    public final void L(boolean z) {
        Integer num;
        this.L = 0.0f;
        o84 o84Var = this.x1;
        if (o84Var != null && o84Var.z()) {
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
            this.d0.setInterpolator(k93.g);
            this.d0.addListener(new xi2(this, (byte) 22));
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
            wh5 u = u(i);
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
        TLRPC.Chat O0 = cq7.w1(this.g1).O0(Long.valueOf(this.y1));
        if (O0 != null) {
            ac acVar = this.R0;
            if (z) {
                if (!fh2.N(O0) && (tL_chatBannedRights = O0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.c2;
                    if (!(eVar instanceof wx1) || !((wx1) eVar).b5()) {
                        if (z2) {
                            acVar.setText(uo6.M0(2131749205, null));
                        } else if (z3) {
                            acVar.setText(uo6.M0(2131749204, null));
                        } else {
                            acVar.setText(uo6.M0(2131749198, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = O0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (cn.F1(tL_chatBannedRights2)) {
                        if (z2) {
                            acVar.setText(uo6.M0(2131753896, null));
                        } else if (z3) {
                            acVar.setText(uo6.M0(2131753922, null));
                        } else {
                            acVar.setText(uo6.M0(2131753887, null));
                        }
                    } else {
                        if (z2) {
                            acVar.setText(uo6.a0("AttachPlainRestricted", null, 2131753897, uo6.v(O0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = O0.banned_rights;
                        if (z3) {
                            acVar.setText(uo6.a0("AttachGifRestricted", null, 2131753923, uo6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            acVar.setText(uo6.a0("AttachStickersRestricted", null, 2131753888, uo6.v(tL_chatBannedRights3.until_date)));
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
            n64 n64Var = this.S2;
            if (n64Var != null) {
                cn.r(n64Var);
            }
            if (z) {
                n64 n64Var2 = new n64(this, z2, z3, (byte) 0);
                this.S2 = n64Var2;
                cn.h3(n64Var2, 3500L);
            }
            this.R2.setDuration(320L);
            this.R2.setInterpolator(k93.h);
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
                this.K.setInterpolator(k93.g);
                this.K.addListener(new l74(this, z, (byte) 1));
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
        s64 s64Var = this.l0;
        if (s64Var != null) {
            int childCount = s64Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = s64Var.getChildAt(i);
                if (childAt instanceof r13) {
                    ImageReceiver photoImage = ((r13) childAt).getPhotoImage();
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
        b94 b94Var;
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
        v54 v54Var;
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
            int i = d7c.tf;
            setBackgroundColor(y(i));
            if (this.h0) {
                view.setBackgroundColor(y(i));
            }
        } else {
            Drawable background = getBackground();
            int y16 = y(d7c.tf);
            if (background != null && (background != this.I2 || y16 != this.J2)) {
                this.I2 = background;
                this.J2 = y16;
                background.setColorFilter(new PorterDuffColorFilter(y16, PorterDuff.Mode.MULTIPLY));
            }
        }
        t74 t74Var = this.M;
        if (t74Var != null) {
            if (this.y0) {
                t74Var.setBackgroundColor(y(d7c.tf));
                this.S.setBackgroundColor(y(d7c.wf));
            } else {
                t74Var.setBackground(null);
            }
        }
        d44 d44Var = this.F1;
        if (d44Var != null) {
            d44Var.c.a();
        }
        int i2 = 0;
        while (true) {
            b94Var = this.c0;
            z = this.l2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                b94Var = this.K0;
            } else if (i2 != 1) {
                b94Var = this.s0;
            }
            if (b94Var != null) {
                z84 z84Var = b94Var.d;
                FrameLayout frameLayout = b94Var.n;
                boolean z4 = this.y0;
                View view2 = b94Var.f;
                if (z4) {
                    view2.setBackgroundColor(y(d7c.tf));
                } else {
                    view2.setBackground(null);
                }
                b94Var.e.setBackgroundColor(y(d7c.wf));
                jda jdaVar = b94Var.c;
                if (z) {
                    y12 = t(0.4f);
                } else {
                    y12 = y(d7c.vf);
                }
                jdaVar.a(y12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    y13 = t(0.06f);
                } else {
                    y13 = y(d7c.uf);
                }
                d7c.B1(y13, background2);
                frameLayout.invalidate();
                if (z) {
                    y14 = t(0.45f);
                } else {
                    y14 = y(d7c.vf);
                }
                z84Var.setHintTextColor(y14);
                if (z) {
                    y15 = t(0.8f);
                } else {
                    y15 = y(d7c.A6);
                }
                z84Var.setTextColor(y15);
            }
            i2++;
        }
        Paint paint = this.w1;
        if (paint != null) {
            paint.setColor(y(d7c.Mf));
        }
        a84 a84Var = this.T;
        if (a84Var != null) {
            a84Var.setGlowColor(y(d7c.tf));
        }
        x64 x64Var = this.H0;
        if (x64Var != null) {
            x64Var.setGlowColor(y(d7c.tf));
        }
        b74 b74Var = this.F0;
        if (b74Var != null) {
            b74Var.setIndicatorColor(y(d7c.Cf));
            b74Var.setUnderlineColor(y(d7c.wf));
            if (this.y0) {
                b74Var.setBackgroundColor(y(d7c.tf));
            } else {
                b74Var.setBackground(null);
            }
        }
        w74 w74Var = this.t0;
        if (w74Var != null) {
            w74Var.setIndicatorColor(y(d7c.Cf));
            w74Var.setUnderlineColor(y(d7c.wf));
            if (this.y0) {
                w74Var.setBackgroundColor(y(d7c.tf));
            } else {
                w74Var.setBackground(null);
            }
        }
        if (z) {
            y = t(0.6f);
        } else {
            y = y(d7c.Df);
        }
        if (y != this.K2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.K2 = y;
        e74 e74Var = this.y;
        if (e74Var != null) {
            if (z2) {
                e74Var.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
            }
            if (b94Var == null) {
                Drawable background3 = e74Var.getBackground();
                int i3 = d7c.tf;
                d7c.G1(background3, y(i3), false);
                d7c.G1(e74Var.getBackground(), y(i3), true);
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
                ((ShapeDrawable) acVar.getBackground()).getPaint().setColor(y(d7c.bg));
                acVar.invalidate();
            }
            acVar.setTextColor(y(d7c.ag));
        }
        s84 s84Var = this.n0;
        if (s84Var != null) {
            u84 u84Var = s84Var.e;
            int i4 = d7c.xf;
            int y17 = y(i4);
            if (y17 != this.L2) {
                this.L2 = y17;
                u84Var.a.setColorFilter(new PorterDuffColorFilter(y17, PorterDuff.Mode.MULTIPLY));
            }
            u84Var.b.setTextColor(y(i4));
            u84Var.c.setProgressColor(y(d7c.b6));
        }
        int y18 = y(d7c.xi);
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
                y10 = y(d7c.zf);
            }
            d7c.D1(drawable, y10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                y11 = t(0.8f);
            } else {
                y11 = y(d7c.Af);
            }
            d7c.D1(drawable2, y11, true);
            i5++;
        }
        if (t74Var != null && (v54Var = t74Var.y) != null) {
            v54Var.d();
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
                y8 = y(d7c.yf);
            }
            d7c.D1(drawable3, y8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                y9 = t(0.8f);
            } else {
                y9 = y(d7c.Af);
            }
            d7c.D1(drawable4, y9, true);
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
                y6 = y(d7c.yf);
            }
            d7c.D1(drawable5, y6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                y7 = t(0.8f);
            } else {
                y7 = y(d7c.Af);
            }
            d7c.D1(drawable6, y7, true);
            i7++;
        }
        s6c s6cVar = this.e2;
        if (s6cVar != null) {
            if (z) {
                y4 = t(0.4f);
            } else {
                y4 = y(d7c.zf);
            }
            d7c.D1(s6cVar, y4, false);
            if (z) {
                y5 = t(0.8f);
            } else {
                y5 = y(d7c.Af);
            }
            d7c.D1(s6cVar, y5, true);
        }
        s6c s6cVar2 = this.f2;
        if (s6cVar2 != null) {
            if (z) {
                y2 = t(0.4f);
            } else {
                y2 = y(d7c.Cf);
            }
            d7c.D1(s6cVar2, y2, false);
            if (z) {
                y3 = t(0.8f);
            } else {
                y3 = y(d7c.Cf);
            }
            d7c.D1(s6cVar2, y3, true);
        }
    }

    public final void T() {
        a84 a84Var = this.T;
        if (a84Var != null) {
            for (int i = 0; i < a84Var.getChildCount(); i++) {
                View childAt = a84Var.getChildAt(i);
                if (childAt instanceof f84) {
                    ((f84) childAt).a(true);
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
                y74 y74Var = this.V;
                int i4 = y74Var.c;
                ArrayList arrayList = y74Var.y;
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
                        String[][] strArr = l44.e;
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
                        ArrayList<b84> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                b84 b84Var = (b84) this.u1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = b84Var.b.id;
                                    if (j == j2 && (!b84Var.g || (!b84Var.f && !this.t1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = l44.a;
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
        a94 a94Var;
        int i2;
        boolean z3;
        boolean z4;
        w74 w74Var = this.t0;
        int currentPosition = w74Var.getCurrentPosition();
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
        w74Var.d(false);
        this.v0 = -2;
        this.w0 = -2;
        this.x0 = -2;
        Drawable[] drawableArr = this.d1;
        if (!isEmpty) {
            this.v0 = 0;
            w74Var.b(0, drawableArr[0]).setContentDescription(uo6.M0(2131745928, null));
            i = 1;
        } else {
            i = 0;
        }
        this.w0 = i;
        w74Var.b(1, drawableArr[1]).setContentDescription(uo6.M0(2131750757, null));
        this.x0 = i + 1;
        Typeface typeface = cn.a;
        int i4 = this.g1;
        ArrayList arrayList = cq7.w1(i4).D3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            o24 g = s24.g(str);
            if (g != null) {
                TLRPC.Document W = i57.e0(i4).W(str);
                String i6 = bxb.i(i5 + 3, "tab");
                int i7 = w74Var.y;
                w74Var.y = i7 + 1;
                mmb mmbVar = (mmb) w74Var.n.get(i6);
                if (mmbVar != null) {
                    w74Var.g(i6, mmbVar, i7);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    mmbVar = new mmb(w74Var.getContext(), 2);
                    mmbVar.setFocusable(true);
                    mmbVar.setOnClickListener(new uy8(w74Var, (byte) 19));
                    mmbVar.setExpanded(w74Var.j0);
                    mmbVar.a(w74Var.m0);
                    w74Var.e.addView(mmbVar, i7);
                }
                mmbVar.d = false;
                mmbVar.setTag(2131296463, Integer.valueOf(i7));
                mmbVar.setTag(2131296593, g);
                mmbVar.setTag(2131296587, W);
                if (i7 == w74Var.H) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                mmbVar.setSelected(z4);
                w74Var.h.put(i6, mmbVar);
                mmbVar.setContentDescription(str);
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
        w74Var.h();
        w74Var.q();
        if (z && isEmpty) {
            w74Var.m(this.w0);
            u64 u64Var = this.s0;
            if (u64Var != null && (a94Var = u64Var.r) != null) {
                a94Var.R1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = b3d.a;
        if (w74Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    w74Var.k(i8 + 1, 0);
                }
            } else if (z5) {
                w74Var.k(i8 - 1, 0);
            }
        }
    }

    public final void W() {
        s84 s84Var;
        int size = this.m1.size();
        long q = i57.q(Integer.MAX_VALUE, this.m1);
        ArrayList arrayList = new ArrayList(i57.e0(this.g1).m0);
        this.m1 = arrayList;
        long q2 = i57.q(Integer.MAX_VALUE, arrayList);
        if ((this.t0 != null && size == 0 && !this.m1.isEmpty()) || (size != 0 && this.m1.isEmpty())) {
            V();
        }
        if ((size != this.m1.size() || q != q2) && (s84Var = this.r0) != null) {
            s84Var.f();
        }
    }

    public final void X(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        z6c z6cVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final b74 b74Var = this.F0;
        if (b74Var != null) {
            r7c r7cVar = b74Var.e;
            if (b74Var.s != null) {
                return;
            }
            this.J1 = -2;
            this.K1 = -2;
            this.L1 = -2;
            this.M1 = -2;
            final byte b2 = 0;
            this.i0 = false;
            this.I1 = 0;
            int currentPosition = b74Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.C1.size() != 0 || this.D1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            b74Var.d(z2);
            int i2 = this.g1;
            i57 e0 = i57.e0(i2);
            SharedPreferences sharedPreferences = cq7.w1(i2).e4;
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
            l94 l94Var = this.J0;
            if (l94Var != null) {
                l94Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.c1;
            z6c z6cVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (e0.y0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                mmb c = b74Var.c(i, drawableArr[i]);
                c.h.setText(uo6.M0(2131750754, null));
                c.setContentDescription(uo6.M0(2131750756, null));
                int i4 = this.I1;
                this.L1 = i4;
                this.I1 = i4 + 1;
            }
            if (!this.o1.isEmpty()) {
                int i5 = this.I1;
                this.K1 = i5;
                this.I1 = i5 + 1;
                mmb c2 = b74Var.c(1, drawableArr[1]);
                c2.h.setText(uo6.M0(2131750761, null));
                c2.setContentDescription(uo6.M0(2131750764, null));
            }
            if (!this.n1.isEmpty()) {
                int i6 = this.I1;
                this.J1 = i6;
                this.I1 = i6 + 1;
                mmb c3 = b74Var.c(0, drawableArr[0]);
                c3.h.setText(uo6.M0(2131745927, null));
                c3.setContentDescription(uo6.M0(2131745928, null));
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
            ArrayList x0 = cq7.w1(i2).x0(arrayList6);
            for (int i8 = 0; i8 < x0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) x0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.N1 != null) {
                long j4 = cq7.w1(i2).e4.getLong("group_hide_stickers_" + this.N1.id, -1L);
                TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(this.N1.id));
                if (O0 != null && this.N1.stickerset != null && fh2.N(O0)) {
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
                    TLRPC.Chat O02 = cq7.w1(i2).O0(Long.valueOf(this.N1.id));
                    if (O02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.i0 = true;
                        String str = "chat" + O02.id;
                        int i10 = b74Var.y;
                        b74Var.y = i10 + 1;
                        mmb mmbVar = (mmb) b74Var.n.get(str);
                        if (mmbVar != null) {
                            b74Var.g(str, mmbVar, i10);
                        } else {
                            mmbVar = new mmb(b74Var.getContext(), b2);
                            mmbVar.setFocusable(true);
                            mmbVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    b74 b74Var2 = b74Var;
                                    switch (b3) {
                                        case 0:
                                            b74Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            b74Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            r7cVar.addView(mmbVar, i10);
                            mmbVar.x = true;
                            le0 le0Var = new le0(z6cVar2);
                            le0Var.s(cn.M(14.0f));
                            le0Var.p(O02);
                            int i11 = b74Var.a;
                            yg0 yg0Var = mmbVar.e;
                            yg0Var.setLayerNum(i11);
                            yg0Var.g(O02, le0Var);
                            yg0Var.setAspectFit(true);
                            mmbVar.setExpanded(b74Var.j0);
                            mmbVar.a(b74Var.m0);
                            mmbVar.h.setText(O02.title);
                        }
                        mmbVar.d = true;
                        mmbVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == b74Var.H) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        mmbVar.setSelected(z5);
                        b74Var.h.put(str, mmbVar);
                    }
                    b = 0;
                    z6cVar = null;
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
                    Object y = mk4.y(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (y == null || tL_messages_stickerSet5.set.gifs) {
                        y = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = b74Var.y;
                    b74Var.y = i13 + 1;
                    mmb mmbVar2 = (mmb) b74Var.n.get(str2);
                    if (mmbVar2 != null) {
                        b74Var.g(str2, mmbVar2, i13);
                    } else {
                        mmbVar2 = new mmb(b74Var.getContext(), 0);
                        mmbVar2.setFocusable(true);
                        mmbVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                b74 b74Var2 = b74Var;
                                switch (b3) {
                                    case 0:
                                        b74Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        b74Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        mmbVar2.setExpanded(b74Var.j0);
                        mmbVar2.a(b74Var.m0);
                        r7cVar.addView(mmbVar2, i13);
                    }
                    mmbVar2.e.setLayerNum(b74Var.a);
                    b = 0;
                    mmbVar2.d = false;
                    mmbVar2.setTag(y);
                    mmbVar2.setTag(2131296463, Integer.valueOf(i13));
                    mmbVar2.setTag(2131296593, tL_messages_stickerSet5);
                    mmbVar2.setTag(2131296587, document);
                    if (i13 == b74Var.H) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    mmbVar2.setSelected(z4);
                    b74Var.h.put(str2, mmbVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    z6cVar = null;
                    sb.append(uo6.M0(2131754752, null));
                    mmbVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                z6cVar2 = z6cVar;
            }
            b74Var.h();
            b74Var.q();
            if (currentPosition != 0) {
                b74Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Y() {
        boolean z;
        int i;
        c74 c74Var = this.G0;
        b74 b74Var = this.F0;
        if (b74Var != null && c74Var == null && this.x1 != null) {
            b74Var.setTranslationY(this.x1.o() * (-cn.M(50.0f)));
        }
        if (c74Var == null) {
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
        c74Var.setVisibility(i);
        if (z) {
            Rect rect = this.A2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.B0, rect, null);
            float o = this.x1.o() * cn.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.b2 = false;
            }
            c74Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - c74Var.getTop()) - b74Var.getExpandedOffset()) - o;
            if (c74Var.getTranslationY() != translationY) {
                c74Var.setTranslationY(translationY);
                c74Var.invalidate();
            }
        }
        if (this.b2 && z && this.T0) {
            b74Var.i(true, this.a2);
            return;
        }
        this.b2 = false;
        b74Var.i(false, this.a2);
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n94.Z():void");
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
            if (str.startsWith("animated_") || s24.h(str)) {
                s24.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    s24.t();
                    this.V.F(false);
                }
                s24.s();
                if (!this.g2) {
                    ArrayList arrayList = this.D2;
                    if (arrayList == null) {
                        this.D2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = s24.i;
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
        cxc cxcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = v28.z0;
        y74 y74Var = this.V;
        h64 h64Var = this.T2;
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
                    cn.r(h64Var);
                    cn.h3(h64Var, 100L);
                    return;
                }
                y74Var.F(false);
            }
        } else if (i == v28.w3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.N1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                y74Var.F(true);
            }
        } else if (i == v28.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == v28.B0) {
            Z();
            qa8 qa8Var = this.x;
            if (qa8Var != null) {
                int childCount = qa8Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    qa8Var.getChildAt(i4).invalidate();
                }
            }
            X(false);
        } else if (i == v28.C0) {
            if (y74Var != null) {
                y74Var.F(false);
            }
        } else {
            int i5 = v28.D0;
            n84 n84Var = this.W;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    i94 i94Var = this.D0;
                    if (i94Var != null && i94Var.d == longValue2 && i94Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        i94Var.f = tL_messages_stickerSet.documents;
                        i94Var.f();
                    }
                    if (n84Var != null && n84Var.d == longValue2 && n84Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        n84Var.f = tL_messages_stickerSet.documents;
                        n84Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.N1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    X(false);
                }
                HashMap hashMap = this.v1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((cxc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (cxcVar = (cxc) hashMap.remove(l)) != null) {
                    cxcVar.a(tL_messages_stickerSet);
                }
                cn.r(h64Var);
                cn.h3(h64Var, 100L);
                return;
            }
            int i6 = v28.r4;
            a84 a84Var = this.T;
            if (i == i6) {
                x64 x64Var = this.H0;
                if (x64Var != null) {
                    int childCount2 = x64Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = x64Var.getChildAt(i7);
                        if ((childAt instanceof lmb) || (childAt instanceof nlb)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (a84Var != null) {
                    a84Var.invalidate();
                    int childCount3 = a84Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = a84Var.getChildAt(i8);
                        if (childAt2 instanceof w84) {
                            childAt2.invalidate();
                        }
                    }
                }
                d44 d44Var = this.F1;
                if (d44Var != null) {
                    d44Var.c.invalidate();
                }
                w74 w74Var = this.t0;
                if (w74Var != null) {
                    r7c r7cVar = w74Var.e;
                    int childCount4 = r7cVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        r7cVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == v28.M2) {
                if (a84Var != null && this.h0) {
                    if ((this.c0.c.k == 2 || a84Var.getAdapter() == n84Var) && !TextUtils.isEmpty(n84Var.w)) {
                        n84Var.E(n84Var.w, true);
                    }
                }
            } else if (i == v28.o5) {
                if (y74Var != null) {
                    y74Var.F(false);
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
                canvas.drawColor(mr2.p(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float T0 = cn.T0(this.s2);
            if (T0 > 0.0f) {
                int q1 = d7c.q1(T0, y(d7c.tf));
                int i = this.C2;
                GradientDrawable gradientDrawable = this.B2;
                if (i != q1) {
                    gradientDrawable.setColors(new int[]{q1, d7c.q1(0.66f, q1), mr2.p(q1, 0)});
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
        m74 m74Var = new m74(getContext(), i2);
        m74Var.a = !z ? 1 : 0;
        u(i).v0(m74Var);
    }

    public final void g(boolean z) {
        if (z) {
            W();
            return;
        }
        int size = this.n1.size();
        int size2 = this.o1.size();
        int i = this.g1;
        this.n1 = i57.e0(i).k0(0, true);
        this.o1 = i57.e0(i).k0(2, false);
        if (yuc.h(i).p()) {
            this.p1 = i57.e0(i).k0(7, false);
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
        if (cq7.w1(i).S3()) {
            int i4 = 0;
            while (i4 < this.o1.size()) {
                if (qh7.i4((TLRPC.Document) this.o1.get(i4))) {
                    this.o1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.n1.size()) {
                if (qh7.i4((TLRPC.Document) this.n1.get(i5))) {
                    this.n1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.n1.size() || size2 != this.o1.size()) {
            X(false);
        }
        f94 f94Var = this.C0;
        if (f94Var != null) {
            f94Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.E1;
    }

    public ArrayList<b84> getEmojipacks() {
        ArrayList<b84> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u1;
            if (i < arrayList2.size()) {
                b84 b84Var = (b84) arrayList2.get(i);
                boolean z = b84Var.g;
                ArrayList arrayList3 = this.t1;
                if ((!z && (b84Var.f || arrayList3.contains(Long.valueOf(b84Var.b.id)))) || (b84Var.g && !b84Var.f && !arrayList3.contains(Long.valueOf(b84Var.b.id)))) {
                    arrayList.add(b84Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.g2) {
            return s24.i;
        }
        if (this.D2 == null) {
            this.D2 = new ArrayList();
        }
        if (s24.i.size() != this.E2) {
            this.D2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = s24.i;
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
        b74 b74Var = this.F0;
        if (b74Var == null) {
            return 0.0f;
        }
        return b74Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        o84 o84Var = this.x1;
        ep0 ep0Var = this.b;
        a84 a84Var = this.T;
        p64 p64Var = this.c0;
        if (o84Var != null && o84Var.z()) {
            vo9 N = a84Var.N(0);
            if (N == null) {
                p64Var.e(true, !z);
            } else {
                if (N.a.getTop() < a84Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p64Var.e(z2, !z);
            }
            M(false, !z);
            p64Var.setTranslationY(ep0Var.e * cn.M(15.0f));
        } else if (p64Var != null && a84Var != null) {
            vo9 N2 = a84Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            p64Var.setTranslationY((ep0Var.e * cn.M(15.0f)) + i);
            p64Var.e(false, !z);
            i(Math.round(this.M.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.V0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        vo9 N = this.T.N(0);
        int M = cn.M(38.0f) + i;
        if (M > 0 && (N == null || N.a.getBottom() < M)) {
            z = true;
        }
        M(z, !this.O1);
    }

    public final void j(int i, View view) {
        a84 a84Var;
        vo9 N;
        int i2;
        t74 t74Var = this.M;
        int[] iArr = this.U0;
        if (view == null) {
            iArr[1] = 0;
            t74Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.j0) {
            o84 o84Var = this.x1;
            if (o84Var == null || !o84Var.z()) {
                if (i > 0 && (a84Var = this.T) != null && a84Var.getVisibility() == 0 && (N = a84Var.N(0)) != null) {
                    int top = N.a.getTop();
                    if (this.h0) {
                        i2 = this.f1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= a84Var.getPaddingTop()) {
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
                t74Var.setTranslationY(Math.max(-cn.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        t84 t84Var;
        int M0;
        s64 s64Var = this.l0;
        if (s64Var != null && (s64Var.getAdapter() instanceof s84)) {
            s84 s84Var = (s84) s64Var.getAdapter();
            if (!s84Var.s && s84Var.h == 0 && !s84Var.y.isEmpty() && (M0 = (t84Var = this.m0).M0()) != -1 && M0 > t84Var.A() - 5) {
                String str = s84Var.x;
                String str2 = s84Var.r;
                boolean z2 = s84Var.w;
                s84Var.F(str, str2, true, z2, z2);
            }
        }
        o84 o84Var = this.x1;
        u64 u64Var = this.s0;
        if (o84Var != null && o84Var.z()) {
            boolean z3 = false;
            vo9 N = s64Var.N(0);
            if (N == null) {
                u64Var.e(true, !z);
                return;
            }
            if (N.a.getTop() < s64Var.getPaddingTop()) {
                z3 = true;
            }
            u64Var.e(z3, !z);
        } else if (u64Var != null && s64Var != null) {
            u64Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        b74 b74Var = this.F0;
        if (b74Var != null && (K0 = this.I0.K0()) != -1) {
            int i = this.K1;
            if (i <= 0 && (i = this.J1) <= 0) {
                i = this.I1;
            }
            b74Var.k(this.C0.F(K0), i);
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
            zn9 adapter = this.l0.getAdapter();
            s84 s84Var = this.r0;
            if (adapter == s84Var && s84Var.M >= 0 && this.w0 >= 0 && this.v0 >= 0 && (K0 = this.m0.K0()) != -1) {
                if (K0 >= s84Var.M) {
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
        o84 o84Var = this.x1;
        ep0 ep0Var = this.a;
        x64 x64Var = this.H0;
        boolean z2 = false;
        a74 a74Var = this.K0;
        if (o84Var != null && o84Var.z()) {
            vo9 N = x64Var.N(0);
            if (N == null) {
                a74Var.e(true, !z);
            } else {
                if (N.a.getTop() < x64Var.getPaddingTop()) {
                    z2 = true;
                }
                a74Var.e(z2, !z);
            }
            a74Var.setTranslationY(ep0Var.e * cn.M(15.0f));
        } else if (a74Var != null && x64Var != null) {
            vo9 N2 = x64Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            a74Var.setTranslationY((ep0Var.e * cn.M(15.0f)) + i);
            a74Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        vo9 N;
        if (i == 1) {
            j(i2, this.T);
            return;
        }
        o84 o84Var = this.x1;
        if ((o84Var == null || !o84Var.z()) && !this.N0) {
            un9 v = v(i);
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
        qqa qqaVar = this.O2;
        if (qqaVar != null) {
            qqaVar.a();
            this.O2 = null;
        }
        qqa qqaVar2 = (qqa) new jx0(v28.f(this.g1), this).b;
        qqaVar2.d(v28.r4);
        qqaVar2.b(v28.M2);
        qqaVar2.b(v28.w3);
        this.O2 = qqaVar2;
        if (this.C0 != null) {
            qqaVar2.b(v28.z0);
            qqaVar2.b(v28.Z0);
            qqaVar2.b(v28.B0);
            qqaVar2.b(v28.D0);
            qqaVar2.b(v28.o5);
            cn.g3(new h64(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d44 d44Var = this.F1;
        if (d44Var != null && d44Var.isShowing()) {
            d44Var.dismiss();
        }
        n13 e = n13.e();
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
                    int i3 = d7c.tf;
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
            int i4 = d7c.tf;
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
        HashMap hashMap = s24.a;
        cq7.f1().edit().putBoolean("filled_default", true).commit();
        s24.h.clear();
        s24.i.clear();
        s24.s();
        this.V.F(false);
    }

    public final void q(long j, boolean z) {
        b94 b94Var;
        bi6 bi6Var;
        View view;
        un9 un9Var;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet q0;
        f94 f94Var;
        int E;
        AnimatorSet animatorSet = this.Q0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (q0 = i57.e0(this.g1).q0(j)) != null && (E = (f94Var = this.C0).E(q0)) >= 0 && E < f94Var.b()) {
            F(E, cn.M(48.0f));
        }
        int i4 = 0;
        s84 s84Var = this.n0;
        if (s84Var != null) {
            s84Var.O = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            un9 un9Var2 = this.H0;
            un9 un9Var3 = this.l0;
            u64 u64Var = this.s0;
            un9 un9Var4 = this.T;
            if (i5 == 0) {
                b94Var = this.c0;
                bi6Var = this.U;
                view = this.M;
                un9Var = un9Var4;
            } else if (i5 == 1) {
                bi6Var = this.m0;
                view = this.t0;
                un9Var = un9Var3;
                b94Var = u64Var;
            } else {
                b94Var = this.K0;
                bi6Var = this.I0;
                view = this.F0;
                un9Var = un9Var2;
            }
            if (b94Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                a94 a94Var = b94Var.r;
                int i7 = i3;
                b94Var.d.setText("");
                if (a94Var != null) {
                    a94Var.R1(null);
                    a94Var.P1();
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
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(un9Var, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = cn.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(b94Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = cn.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(un9Var, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.Q0.setDuration(200L);
                    this.Q0.setInterpolator(k93.h);
                    this.Q0.addListener(new k8(this, bi6Var, un9Var, (byte) 6));
                    this.Q0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (b94Var != u64Var) {
                        b94Var.setTranslationY(cn.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (un9Var == un9Var2) {
                        i2 = i6;
                        un9Var.setPadding(i2, cn.M(36.0f), i2, cn.M(44.0f) + this.s2);
                    } else {
                        i2 = i6;
                        if (un9Var == un9Var3) {
                            un9Var.setPadding(i2, cn.M(40.0f), i2, cn.M(44.0f) + this.s2);
                        } else {
                            if (un9Var == un9Var4) {
                                un9Var.setPadding(cn.M(5.0f), cn.M(36.0f), cn.M(5.0f), cn.M(44.0f) + this.s2);
                            }
                            i2 = 0;
                        }
                    }
                    bi6Var.g1(i2, i2);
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
        f94 f94Var;
        boolean z2 = this.V2;
        this.V2 = z;
        if (z2 && !z) {
            int i = this.E1;
            if (i == 0) {
                y74 y74Var = this.V;
                if (y74Var != null) {
                    y74Var.F(false);
                }
            } else if (i == 1) {
                s84 s84Var = this.r0;
                if (s84Var != null) {
                    s84Var.f();
                }
            } else if (i == 2 && (f94Var = this.C0) != null) {
                f94Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(jo0 jo0Var) {
        z6c z6cVar = this.d2;
        View view = this.y;
        if (view != null) {
            ho0 c = jo0Var.c(view, null, false);
            c.q(che.e(z6cVar));
            c.s(cn.M(18.0f));
            c.r(cn.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.I;
        if (view2 != null) {
            ho0 c2 = jo0Var.c(view2, null, false);
            c2.q(che.e(z6cVar));
            c2.s(cn.M(18.0f));
            c2.r(cn.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            ho0 c3 = jo0Var.c(view3, null, false);
            c3.q(che.e(z6cVar));
            c3.s(cn.M(18.0f));
            c3.r(cn.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.H;
        if (view4 != null) {
            ho0 c4 = jo0Var.c(view4, null, false);
            c4.q(che.e(z6cVar));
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

    public void setDelegate(o84 o84Var) {
        this.x1 = o84Var;
    }

    public void setDragListener(v74 v74Var) {
        this.S0 = v74Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        a74 a74Var = this.K0;
        if (a74Var != null) {
            a74Var.d.setEnabled(z);
        }
        u64 u64Var = this.s0;
        if (u64Var != null) {
            u64Var.d.setEnabled(z);
        }
        p64 p64Var = this.c0;
        if (p64Var != null) {
            p64Var.d.setEnabled(z);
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
                s24.t();
                this.V.F(false);
                qqa qqaVar = this.P2;
                int i2 = this.g1;
                if (qqaVar == null) {
                    qqaVar = (qqa) new jx0(v28.f(i2), this).b;
                    qqaVar.b(v28.z0);
                    this.P2 = qqaVar;
                }
                if (this.C0 != null) {
                    if (!this.Q2) {
                        this.Q2 = true;
                        qqaVar.b(v28.Z0);
                    }
                    X(false);
                    C();
                }
                g(true);
                g(false);
                i57.e0(i2).Z0(true, true, false, 0);
                i57.e0(i2).Z0(false, true, false, 0);
                i57.e0(i2).Z0(false, true, false, 2);
            }
            h74 h74Var = this.X0;
            if (h74Var != null) {
                h74Var.a();
            }
        }
    }

    public final int t(float f) {
        return mr2.p(d7c.u0(d7c.Fl, this.d2), (int) (f * 255.0f));
    }

    public final wh5 u(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.m0;
                }
                to6.k(bxb.i(i, "Unexpected argument: "));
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
            fb5 fb5Var = this.o2;
            if (fb5Var != null) {
                fb5Var.a(y(d7c.X5));
            }
            qa8 qa8Var = this.x;
            if (qa8Var != null) {
                qa8Var.setIndicatorColor(mr2.p(y(d7c.Af), 20));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final un9 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.l0;
                }
                to6.k(bxb.i(i, "Unexpected argument: "));
                return null;
            }
            return this.T;
        }
        return this.H0;
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            a74 a74Var = this.K0;
            a74Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            a74Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            xx4 xx4Var = this.L0;
            xx4Var.setAlpha(f4);
            xx4Var.setTranslationY((-cn.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            xx4Var.setVisibility(i5);
            xfa xfaVar = this.Q;
            xfaVar.setAlpha(f4);
            xfaVar.setTranslationY(cn.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            xfaVar.setVisibility(i6);
            R();
            this.B0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            p64 p64Var = this.c0;
            p64Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            p64Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            xx4 xx4Var2 = this.b0;
            xx4Var2.setAlpha(f6);
            xx4Var2.setTranslationY((-cn.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            xx4Var2.setVisibility(i3);
            xfa xfaVar2 = this.O;
            xfaVar2.setAlpha(f6);
            xfaVar2.setTranslationY(cn.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            xfaVar2.setVisibility(i6);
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
                to6.k(bxb.i(i, "Unexpected argument: "));
                return null;
            }
            return this.M;
        }
        return this.F0;
    }

    public final int y(int i) {
        z6c z6cVar = this.d2;
        if (z6cVar != null) {
            return z6cVar.h(i);
        }
        return d7c.v0(null, i, false);
    }

    public final void z() {
        a74 a74Var = this.K0;
        if (a74Var != null) {
            a74Var.a();
        }
        u64 u64Var = this.s0;
        if (u64Var != null) {
            u64Var.a();
        }
        p64 p64Var = this.c0;
        if (p64Var != null) {
            p64Var.a();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void u0(float f, int i) {
    }
}
