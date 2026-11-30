package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class eh9 extends e implements d94 {
    public static final ArrayList c0 = new ArrayList();
    public HorizontalScrollView E;
    public LinearLayout F;
    public ng9 G;
    public ng9 H;
    public ng9 I;
    public kpa J;
    public String K;
    public final sf9 L;
    public ng9 M;
    public ng9 N;
    public uk4 O;
    public int P;
    public int Q;
    public float R;
    public FrameLayout S;
    public ValueAnimator T;
    public float U;
    public ol0 V;
    public w05 W;
    public yg2 X;
    public boolean Y;
    public ValueAnimator Z;
    public final fm0 a;
    public int a0;
    public final long b;
    public LinearLayout b0;
    public final long c;
    public final String d;
    public final vg9 e;
    public ngc f;
    public p34 h;
    public View n;
    public FrameLayout r;
    public FrameLayout s;
    public TextView w;
    public xu8 x;
    public boolean y;

    public eh9(long j, String str, long j2, trb trbVar) {
        super(null);
        this.a = new fm0(0, this, v43.h, 380L, false);
        this.L = new sf9(this, (byte) 0);
        this.U = 1.0f;
        boolean z = true;
        this.Y = true;
        this.b = j;
        this.d = str;
        this.c = j2;
        this.resourceProvider = trbVar;
        vg9 vg9Var = new vg9(this.currentAccount, j2, new tf9(this, (byte) 1));
        z = (j == 0 || j == wec.h(vg9Var.a).e()) ? false : z;
        vg9Var.w = z;
        if (z) {
            vg9Var.j();
        }
        this.e = vg9Var;
        vg9Var.o(false);
    }

    public static void n0(odc odcVar) {
        odcVar.setVerticalFadingEdgeEnabled(true);
        odcVar.setFadingEdgeLength(hl.M(24.0f));
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 0) {
            this.s.setTranslationY((-hl.M(52.0f)) * f);
            br4.d(this.r, f);
        }
    }

    public final void Y(ng9 ng9Var, boolean z) {
        int M = hl.M(6.0f);
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        frameLayout.setPadding(M, M, M, M);
        int i = 0;
        jl0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(this.V);
        c.s(hl.M(20.0f));
        c.r(M);
        frameLayout.setBackground(c);
        frameLayout.addView(ng9Var, rwe.c(40.0f, -2));
        frameLayout.setOnClickListener(new cr8(ng9Var, (byte) 8));
        c3f.a(frameLayout);
        LinearLayout linearLayout = this.F;
        if (!z) {
            i = -4;
        }
        linearLayout.addView(frameLayout, rwe.t(-2, -2, 16, 0, 0, i, 0));
    }

    public final ArrayList Z() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        ArrayList arrayList3 = e1b.v(this.currentAccount, false).H;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (starGift instanceof TL_stars.TL_starGift) {
                if (this.e.b.contains(Long.valueOf(starGift.id))) {
                    arrayList.add(starGift);
                } else if (starGift.availability_resale > 0) {
                    arrayList2.add(starGift);
                }
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public final boolean a0() {
        int M0;
        vg9 vg9Var = this.e;
        if (!vg9Var.z && !vg9Var.A && (this.h.getLayoutManager() instanceof e76) && (M0 = ((e76) this.h.getLayoutManager()).M0()) != -1 && M0 >= vg9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void b0() {
        if (!this.Y) {
            return;
        }
        this.simpleActionBar.F(true, true);
    }

    public final void c0() {
        boolean z;
        vg9 vg9Var = this.e;
        HashSet hashSet = vg9Var.l;
        HashSet hashSet2 = vg9Var.m;
        HashSet hashSet3 = vg9Var.k;
        boolean z2 = false;
        if (hashSet.isEmpty() && hashSet3.isEmpty() && hashSet2.isEmpty()) {
            boolean z3 = vg9Var.s;
            boolean z4 = vg9Var.t;
            boolean z5 = vg9Var.u;
            vg9Var.j();
            if (z3 == vg9Var.s && z4 == vg9Var.t && z5 == vg9Var.u) {
                z = false;
            } else {
                z = true;
            }
            vg9Var.s = z3;
            vg9Var.t = z4;
            vg9Var.u = z5;
            if (!z && TextUtils.isEmpty(vg9Var.c)) {
                z2 = true;
            }
        }
        if (this.simpleActionBar.L) {
            hl.r(this.L);
            this.K = null;
            this.simpleActionBar.o(true);
        }
        vg9Var.s(null);
        vg9Var.l.clear();
        hashSet3.clear();
        hashSet2.clear();
        if (z2) {
            vg9Var.s = vg9Var.g();
            vg9Var.t = vg9Var.h();
            vg9Var.u = vg9Var.f();
        } else {
            vg9Var.j();
        }
        yg2 yg2Var = this.X;
        if (yg2Var != null) {
            yg2Var.a(vg9Var.m(), true);
        }
        vg9Var.p();
    }

    @Override
    public final View createView(final Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 9));
        v0();
        u0();
        e1b.v(this.currentAccount, false).U();
        kpa a = this.simpleActionBar.u().a(0, 2131232505);
        this.J = a;
        a.setVisibility(8);
        kpa kpaVar = this.J;
        kpaVar.N();
        kpaVar.C0 = new q10(this, (byte) 20);
        this.J.setSearchFieldHint(xd6.M0(2131749945, null));
        FrameLayout rqaVar = new rqa(context, null);
        vsb.h(xrb.a7, getResourceProvider(), rqaVar);
        this.fragmentView = rqaVar;
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        p34 p34Var = new p34(this, new wl8(this, (byte) 9), new cg9(this), new vd8(this, (byte) 19), (byte) 2);
        this.h = p34Var;
        p34Var.g3.r = false;
        p34Var.setSpanCount(3);
        this.h.j(new jc8(this, (byte) 11));
        rqaVar.addView(this.h, rwe.e(-1, -1, 119));
        xu8 xu8Var = new xu8(context, new View.OnClickListener(this) {
            public final eh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                eh9 eh9Var = this.b;
                switch (b) {
                    case 0:
                        vg9 vg9Var = eh9Var.e;
                        vg9Var.l.clear();
                        vg9Var.k.clear();
                        vg9Var.m.clear();
                        vg9Var.p();
                        return;
                    case 1:
                        eh9Var.i0();
                        return;
                    case 2:
                        eh9Var.b0();
                        return;
                    default:
                        eh9Var.c0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.x = xu8Var;
        this.y = false;
        xu8Var.setAlpha(0.0f);
        this.x.setScaleX(0.95f);
        this.x.setScaleY(0.95f);
        this.x.setVisibility(8);
        rqaVar.addView(this.x, rwe.e(-1, -1, 119));
        vg9 vg9Var = this.e;
        if (vg9Var.e.isEmpty() && !vg9Var.z && vg9Var.A) {
            s0(true);
        }
        View view = new View(context);
        this.n = view;
        rqaVar.addView(view, rwe.e(-1, 0, 48));
        baseSimpleGlass.h(rqaVar, this.h, this.simpleActionBar, this.resourceProvider);
        ll0 ll0Var = baseSimpleGlass.c;
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.a(view2));
        this.simpleActionBar.setBackground(null);
        hg9 hg9Var = new hg9(this.currentAccount, this.resourceProvider, context);
        jl0 c = ll0Var.c(hg9Var, null, false);
        c.q(cyd.l(this.resourceProvider));
        c.s(hl.M(23.0f));
        c.r(hl.M(6.0f));
        hg9Var.setBackground(c);
        c3f.a(hg9Var);
        hg9Var.setOnClickListener(new b19(this, hg9Var, (byte) 4));
        hg9Var.setOnWidthChanged(new tf9(this, (byte) 0));
        this.simpleActionBar.addView(hg9Var, rwe.e(-2, 58, 5));
        this.simpleActionBar.setSearchCloseAnchor(hg9Var);
        this.V = cyd.l(this.resourceProvider);
        LinearLayout linearLayout = new LinearLayout(context);
        this.F = linearLayout;
        linearLayout.setOrientation(0);
        this.F.setClipChildren(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.E = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        this.E.setOverScrollMode(2);
        this.E.addView(this.F);
        this.E.setClipChildren(false);
        rqaVar.addView(this.E, rwe.e(-1, 52, 55));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(hl.M(4.0f), 0, hl.M(15.0f), 0);
        linearLayout2.setOrientation(0);
        final yg2 yg2Var = new yg2(24, this.resourceProvider, context);
        this.X = yg2Var;
        yg2Var.b(xrb.h7, xrb.j7, xrb.k7);
        yg2Var.setDrawUnchecked(true);
        yg2Var.a(vg9Var.m(), false);
        yg2Var.setDrawBackgroundAsArc(10);
        yg2Var.setTranslationX(hl.M(4.0f));
        yg2Var.setScaleX(0.8f);
        yg2Var.setScaleY(0.8f);
        linearLayout2.addView(yg2Var, rwe.r(26, 26, 16));
        TextView textView = new TextView(context);
        int i = xrb.G6;
        vsb.X(textView, i, this.resourceProvider);
        ls2.q(14.0f, 1, 2131749391, textView, null);
        linearLayout2.addView(textView, rwe.t(-2, -2, 16, 9, 0, 0, 0));
        int M = hl.M(20.0f);
        int i2 = xrb.Fi;
        int p1 = xrb.p1(0.1f, getThemedColor(i2));
        linearLayout2.setBackground(xrb.i0(M, M, M, M, 0, p1, p1));
        this.b0 = linearLayout2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        View view3 = this.s;
        jl0 c2 = ll0Var.c(view3, null, false);
        c2.q(cyd.l(this.resourceProvider));
        c2.r(hl.M(8.0f));
        c2.s(hl.M(20.0f));
        view3.setBackground(c2);
        this.s.setOnClickListener(new View.OnClickListener(this) {
            public final eh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                switch (r3) {
                    case 0:
                        vg9 vg9Var2 = this.b.e;
                        if (vg9Var2 != null) {
                            if (vg9Var2.m()) {
                                vg9Var2.r(true, true, true);
                            } else {
                                vg9Var2.r(true, false, false);
                            }
                            yg2Var.a(vg9Var2.m(), true);
                            return;
                        }
                        return;
                    default:
                        final eh9 eh9Var = this.b;
                        vg9 vg9Var3 = eh9Var.e;
                        if (eh9Var.Y) {
                            jw5 K = jw5.K(eh9Var, eh9Var.H);
                            K.b(2131231897, xd6.M0(2131745858, null), new sf9(eh9Var, (byte) 1), false);
                            K.b(2131231895, xd6.M0(2131745862, null), new sf9(eh9Var, (byte) 2), false);
                            K.b(2131231896, xd6.M0(2131745860, null), new sf9(eh9Var, (byte) 3), false);
                            boolean h = vg9Var3.h();
                            boolean g = vg9Var3.g();
                            int i3 = (vg9Var3.f() ? 1 : 0) + (g ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final at8 at8Var = new at8(eh9Var, K, yg2Var, a8VarArr, (byte) 11);
                            if (i3 > 1 && vg9Var3.h()) {
                                boolean z = vg9Var3.t;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        at8 at8Var2 = at8Var;
                                        eh9 eh9Var2 = eh9Var;
                                        switch (b) {
                                            case 0:
                                                vg9 vg9Var4 = eh9Var2.e;
                                                vg9Var4.r(vg9Var4.s, !vg9Var4.t, vg9Var4.u);
                                                at8Var2.run();
                                                return;
                                            case 1:
                                                vg9 vg9Var5 = eh9Var2.e;
                                                vg9Var5.r(!vg9Var5.s, vg9Var5.t, vg9Var5.u);
                                                at8Var2.run();
                                                return;
                                            default:
                                                vg9 vg9Var6 = eh9Var2.e;
                                                vg9Var6.r(vg9Var6.s, vg9Var6.t, !vg9Var6.u);
                                                at8Var2.run();
                                                return;
                                        }
                                    }
                                }, xd6.M0(2131749393, null), z);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && vg9Var3.g()) {
                                boolean z2 = vg9Var3.s;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        at8 at8Var2 = at8Var;
                                        eh9 eh9Var2 = eh9Var;
                                        switch (b) {
                                            case 0:
                                                vg9 vg9Var4 = eh9Var2.e;
                                                vg9Var4.r(vg9Var4.s, !vg9Var4.t, vg9Var4.u);
                                                at8Var2.run();
                                                return;
                                            case 1:
                                                vg9 vg9Var5 = eh9Var2.e;
                                                vg9Var5.r(!vg9Var5.s, vg9Var5.t, vg9Var5.u);
                                                at8Var2.run();
                                                return;
                                            default:
                                                vg9 vg9Var6 = eh9Var2.e;
                                                vg9Var6.r(vg9Var6.s, vg9Var6.t, !vg9Var6.u);
                                                at8Var2.run();
                                                return;
                                        }
                                    }
                                }, xd6.M0(2131749395, null), z2);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && vg9Var3.f()) {
                                boolean z3 = vg9Var3.u;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        at8 at8Var2 = at8Var;
                                        eh9 eh9Var2 = eh9Var;
                                        switch (b) {
                                            case 0:
                                                vg9 vg9Var4 = eh9Var2.e;
                                                vg9Var4.r(vg9Var4.s, !vg9Var4.t, vg9Var4.u);
                                                at8Var2.run();
                                                return;
                                            case 1:
                                                vg9 vg9Var5 = eh9Var2.e;
                                                vg9Var5.r(!vg9Var5.s, vg9Var5.t, vg9Var5.u);
                                                at8Var2.run();
                                                return;
                                            default:
                                                vg9 vg9Var6 = eh9Var2.e;
                                                vg9Var6.r(vg9Var6.s, vg9Var6.t, !vg9Var6.u);
                                                at8Var2.run();
                                                return;
                                        }
                                    }
                                }, xd6.M0(2131749392, null), z3);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, hl.M(-8.0f));
                            eh9Var.p0(eh9Var.H, K);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(linearLayout2, rwe.c(-1.0f, -2));
        c3f.b(this.s, 0.04f, 1.5f);
        rqaVar.addView(this.s, rwe.e(-2, 56, 81));
        if (!vg9Var.g() || (!vg9Var.h() && !vg9Var.f())) {
            this.s.setVisibility(8);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        View view4 = this.r;
        jl0 c3 = ll0Var.c(view4, null, false);
        c3.q(cyd.l(this.resourceProvider));
        c3.r(hl.M(8.0f));
        c3.s(hl.M(22.0f));
        view4.setBackground(c3);
        rqaVar.addView(this.r, rwe.e(-2, 60, 81));
        this.w = new TextView(context);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        spannableStringBuilder.setSpan(new gn2(2131232103, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.M0(2131749954, null));
        this.w.setText(spannableStringBuilder);
        vsb.X(this.w, i2, getResourceProvider());
        this.w.setTypeface(hl.o());
        this.w.setPadding(hl.M(20.0f), 0, hl.M(20.0f), 0);
        TextView textView2 = this.w;
        int M2 = hl.M(22.0f);
        int p12 = xrb.p1(0.1f, getThemedColor(i2));
        textView2.setBackground(xrb.i0(M2, M2, M2, M2, 0, p12, p12));
        this.w.setGravity(17);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final eh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                eh9 eh9Var = this.b;
                switch (b) {
                    case 0:
                        vg9 vg9Var2 = eh9Var.e;
                        vg9Var2.l.clear();
                        vg9Var2.k.clear();
                        vg9Var2.m.clear();
                        vg9Var2.p();
                        return;
                    case 1:
                        eh9Var.i0();
                        return;
                    case 2:
                        eh9Var.b0();
                        return;
                    default:
                        eh9Var.c0();
                        return;
                }
            }
        });
        this.r.addView(this.w, rwe.c(-1.0f, -2));
        this.r.setVisibility(8);
        c3f.b(this.r, 0.05f, 1.5f);
        onInsets(0, 0, 0, 0);
        int M3 = hl.M(6.0f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setPadding(M3, M3, M3, M3);
        jl0 c4 = getBaseSimpleGlass().c.c(frameLayout3, null, false);
        c4.q(this.V);
        c4.s(hl.M(20.0f));
        c4.r(M3);
        frameLayout3.setBackground(c4);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232505);
        vsb.s(imageView, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        frameLayout3.addView(imageView, rwe.c(40.0f, 40));
        frameLayout3.setContentDescription(xd6.M0(2131745556, null));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final eh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                eh9 eh9Var = this.b;
                switch (b) {
                    case 0:
                        vg9 vg9Var2 = eh9Var.e;
                        vg9Var2.l.clear();
                        vg9Var2.k.clear();
                        vg9Var2.m.clear();
                        vg9Var2.p();
                        return;
                    case 1:
                        eh9Var.i0();
                        return;
                    case 2:
                        eh9Var.b0();
                        return;
                    default:
                        eh9Var.c0();
                        return;
                }
            }
        });
        c3f.a(frameLayout3);
        this.F.addView(frameLayout3, rwe.t(-2, -2, 16, 0, 0, -4, 0));
        this.S = frameLayout3;
        ng9 ng9Var = new ng9(this.resourceProvider, context, true);
        this.G = ng9Var;
        Y(ng9Var, false);
        this.G.setOnClickListener(new View.OnClickListener(this) {
            public final eh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                eh9 eh9Var = this.b;
                switch (b) {
                    case 0:
                        vg9 vg9Var2 = eh9Var.e;
                        vg9Var2.l.clear();
                        vg9Var2.k.clear();
                        vg9Var2.m.clear();
                        vg9Var2.p();
                        return;
                    case 1:
                        eh9Var.i0();
                        return;
                    case 2:
                        eh9Var.b0();
                        return;
                    default:
                        eh9Var.c0();
                        return;
                }
            }
        });
        r0();
        ng9 ng9Var2 = new ng9(this.resourceProvider, context, true);
        this.H = ng9Var2;
        ng9Var2.setSorting(vg9Var.q);
        Y(this.H, false);
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final eh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view42) {
                switch (r3) {
                    case 0:
                        vg9 vg9Var2 = this.b.e;
                        if (vg9Var2 != null) {
                            if (vg9Var2.m()) {
                                vg9Var2.r(true, true, true);
                            } else {
                                vg9Var2.r(true, false, false);
                            }
                            yg2Var.a(vg9Var2.m(), true);
                            return;
                        }
                        return;
                    default:
                        final eh9 eh9Var = this.b;
                        vg9 vg9Var3 = eh9Var.e;
                        if (eh9Var.Y) {
                            jw5 K = jw5.K(eh9Var, eh9Var.H);
                            K.b(2131231897, xd6.M0(2131745858, null), new sf9(eh9Var, (byte) 1), false);
                            K.b(2131231895, xd6.M0(2131745862, null), new sf9(eh9Var, (byte) 2), false);
                            K.b(2131231896, xd6.M0(2131745860, null), new sf9(eh9Var, (byte) 3), false);
                            boolean h = vg9Var3.h();
                            boolean g = vg9Var3.g();
                            int i3 = (vg9Var3.f() ? 1 : 0) + (g ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final at8 at8Var = new at8(eh9Var, K, yg2Var, a8VarArr, (byte) 11);
                            if (i3 > 1 && vg9Var3.h()) {
                                boolean z = vg9Var3.t;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        at8 at8Var2 = at8Var;
                                        eh9 eh9Var2 = eh9Var;
                                        switch (b) {
                                            case 0:
                                                vg9 vg9Var4 = eh9Var2.e;
                                                vg9Var4.r(vg9Var4.s, !vg9Var4.t, vg9Var4.u);
                                                at8Var2.run();
                                                return;
                                            case 1:
                                                vg9 vg9Var5 = eh9Var2.e;
                                                vg9Var5.r(!vg9Var5.s, vg9Var5.t, vg9Var5.u);
                                                at8Var2.run();
                                                return;
                                            default:
                                                vg9 vg9Var6 = eh9Var2.e;
                                                vg9Var6.r(vg9Var6.s, vg9Var6.t, !vg9Var6.u);
                                                at8Var2.run();
                                                return;
                                        }
                                    }
                                }, xd6.M0(2131749393, null), z);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && vg9Var3.g()) {
                                boolean z2 = vg9Var3.s;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        at8 at8Var2 = at8Var;
                                        eh9 eh9Var2 = eh9Var;
                                        switch (b) {
                                            case 0:
                                                vg9 vg9Var4 = eh9Var2.e;
                                                vg9Var4.r(vg9Var4.s, !vg9Var4.t, vg9Var4.u);
                                                at8Var2.run();
                                                return;
                                            case 1:
                                                vg9 vg9Var5 = eh9Var2.e;
                                                vg9Var5.r(!vg9Var5.s, vg9Var5.t, vg9Var5.u);
                                                at8Var2.run();
                                                return;
                                            default:
                                                vg9 vg9Var6 = eh9Var2.e;
                                                vg9Var6.r(vg9Var6.s, vg9Var6.t, !vg9Var6.u);
                                                at8Var2.run();
                                                return;
                                        }
                                    }
                                }, xd6.M0(2131749395, null), z2);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && vg9Var3.f()) {
                                boolean z3 = vg9Var3.u;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        at8 at8Var2 = at8Var;
                                        eh9 eh9Var2 = eh9Var;
                                        switch (b) {
                                            case 0:
                                                vg9 vg9Var4 = eh9Var2.e;
                                                vg9Var4.r(vg9Var4.s, !vg9Var4.t, vg9Var4.u);
                                                at8Var2.run();
                                                return;
                                            case 1:
                                                vg9 vg9Var5 = eh9Var2.e;
                                                vg9Var5.r(!vg9Var5.s, vg9Var5.t, vg9Var5.u);
                                                at8Var2.run();
                                                return;
                                            default:
                                                vg9 vg9Var6 = eh9Var2.e;
                                                vg9Var6.r(vg9Var6.s, vg9Var6.t, !vg9Var6.u);
                                                at8Var2.run();
                                                return;
                                        }
                                    }
                                }, xd6.M0(2131749392, null), z3);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, hl.M(-8.0f));
                            eh9Var.p0(eh9Var.H, K);
                            return;
                        }
                        return;
                }
            }
        });
        ng9 ng9Var3 = new ng9(this.resourceProvider, context, true);
        this.I = ng9Var3;
        ng9Var3.setValue(xd6.M0(2131750340, null));
        Y(this.I, false);
        this.I.setOnClickListener(new View.OnClickListener(this) {
            public final eh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                eh9 eh9Var = this.b;
                switch (b) {
                    case 0:
                        eh9Var.d0(context2);
                        return;
                    case 1:
                        eh9Var.e0(context2);
                        return;
                    default:
                        eh9Var.g0(context2);
                        return;
                }
            }
        });
        ng9 ng9Var4 = new ng9(this.resourceProvider, context, true);
        this.M = ng9Var4;
        ng9Var4.setValue(xd6.M0(2131750341, null));
        Y(this.M, false);
        this.M.setOnClickListener(new View.OnClickListener(this) {
            public final eh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                eh9 eh9Var = this.b;
                switch (b) {
                    case 0:
                        eh9Var.d0(context2);
                        return;
                    case 1:
                        eh9Var.e0(context2);
                        return;
                    default:
                        eh9Var.g0(context2);
                        return;
                }
            }
        });
        ng9 ng9Var5 = new ng9(this.resourceProvider, context, true);
        this.N = ng9Var5;
        ng9Var5.setValue(xd6.M0(2131750333, null));
        Y(this.N, true);
        this.N.setOnClickListener(new View.OnClickListener(this) {
            public final eh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                eh9 eh9Var = this.b;
                switch (b) {
                    case 0:
                        eh9Var.d0(context2);
                        return;
                    case 1:
                        eh9Var.e0(context2);
                        return;
                    default:
                        eh9Var.g0(context2);
                        return;
                }
            }
        });
        uk4 uk4Var = new uk4(getParentActivity());
        this.O = uk4Var;
        rqaVar.addView(uk4Var, rwe.c(-1.0f, -1));
        m0(false, false);
        return rqaVar;
    }

    public final void d0(Context context) {
        if (this.Y) {
            vg9 vg9Var = this.e;
            if (vg9Var.g.isEmpty()) {
                return;
            }
            jw5 jw5Var = new jw5(this, this.I, false, false);
            jw5Var.t = false;
            jw5Var.j0 = true;
            jw5Var.d0(0.0f, hl.M(-8.0f));
            jw5Var.c0 = true;
            jw5Var.p = new xn1(jw5Var, (byte) 4);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(vg9Var.g);
            Collections.sort(arrayList, new wf9(this, (byte) 1));
            p34 p34Var = new p34(this, new xf9(this, strArr, arrayList, (byte) 1), new yf9(this, r13, (byte) 1), null, (byte) 3);
            p34Var.g3.r = false;
            odc[] odcVarArr = {p34Var};
            n0(p34Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232756);
            vsb.s(imageView, xrb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, rwe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            lu3 lu3Var = new lu3(context, this.resourceProvider);
            lu3Var.setTextSize(1, 16.0f);
            lu3Var.setInputType(573441);
            lu3Var.setRawInputType(573441);
            vsb.D(lu3Var, xrb.A6, this.resourceProvider);
            vsb.l(lu3Var, 30, xrb.G6, this.resourceProvider);
            lu3Var.setCursorSize(hl.M(19.0f));
            lu3Var.setCursorWidth(1.5f);
            lu3Var.setHint(xd6.M0(2131749948, null));
            vsb.X(lu3Var, xrb.E8, this.resourceProvider);
            lu3Var.setBackground(null);
            frameLayout.addView(lu3Var, rwe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            lu3Var.addTextChangedListener(new qy(strArr, p34Var, false, (byte) 13));
            if (arrayList.size() > 8) {
                jw5Var.r(frameLayout, rwe.o(-1, 44));
                jw5Var.k();
            }
            if (!vg9Var.k.isEmpty()) {
                jw5Var.b(2131232365, xd6.M0(2131745390, null), new zf9(this, odcVarArr, jw5Var, (byte) 1), false);
            }
            jw5Var.q(p34Var);
            p0(this.I, jw5Var);
        }
    }

    public final void e0(Context context) {
        if (this.Y) {
            vg9 vg9Var = this.e;
            if (vg9Var.h.isEmpty()) {
                return;
            }
            jw5 jw5Var = new jw5(this, this.M, false, false);
            jw5Var.t = false;
            jw5Var.j0 = true;
            jw5Var.d0(0.0f, hl.M(-8.0f));
            jw5Var.c0 = true;
            jw5Var.p = new xn1(jw5Var, (byte) 3);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(vg9Var.h);
            Collections.sort(arrayList, new wf9(this, (byte) 0));
            p34 p34Var = new p34(this, new xf9(this, strArr, arrayList, (byte) 0), new yf9(this, r13, (byte) 0), null, (byte) 4);
            p34Var.g3.r = false;
            odc[] odcVarArr = {p34Var};
            n0(p34Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232756);
            vsb.s(imageView, xrb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, rwe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            lu3 lu3Var = new lu3(context, this.resourceProvider);
            lu3Var.setTextSize(1, 16.0f);
            lu3Var.setInputType(573441);
            lu3Var.setRawInputType(573441);
            vsb.D(lu3Var, xrb.A6, this.resourceProvider);
            vsb.l(lu3Var, 30, xrb.G6, this.resourceProvider);
            lu3Var.setCursorSize(hl.M(19.0f));
            lu3Var.setCursorWidth(1.5f);
            lu3Var.setHint(xd6.M0(2131749948, null));
            vsb.X(lu3Var, xrb.E8, this.resourceProvider);
            lu3Var.setBackground(null);
            frameLayout.addView(lu3Var, rwe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            lu3Var.addTextChangedListener(new qy(strArr, p34Var, false, (byte) 14));
            if (arrayList.size() > 8) {
                jw5Var.r(frameLayout, rwe.o(-1, 44));
                jw5Var.k();
            }
            if (!vg9Var.l.isEmpty()) {
                jw5Var.b(2131232365, xd6.M0(2131745390, null), new zf9(this, odcVarArr, jw5Var, (byte) 0), false);
            }
            jw5Var.q(p34Var);
            p0(this.M, jw5Var);
        }
    }

    public final void f0(hg9 hg9Var) {
        if (this.simpleActionBar.L) {
            return;
        }
        jw5 K = jw5.K(this, hg9Var);
        hg9Var.b(K, new tf9(this, (byte) 2), new h98(this, hg9Var, K, (byte) 23));
    }

    public final void g0(Context context) {
        if (this.Y) {
            vg9 vg9Var = this.e;
            if (vg9Var.i.isEmpty()) {
                return;
            }
            jw5 jw5Var = new jw5(this, this.N, false, false);
            jw5Var.t = false;
            jw5Var.j0 = true;
            jw5Var.d0(0.0f, hl.M(-8.0f));
            jw5Var.c0 = true;
            jw5Var.p = new xn1(jw5Var, (byte) 6);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(vg9Var.i);
            Collections.sort(arrayList, new wf9(this, (byte) 2));
            p34 p34Var = new p34(this, new xf9(this, strArr, arrayList, (byte) 3), new yf9(this, r14, (byte) 3), null, (byte) 5);
            p34Var.g3.r = false;
            odc[] odcVarArr = {p34Var};
            n0(p34Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232756);
            vsb.s(imageView, xrb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, rwe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            lu3 lu3Var = new lu3(context, this.resourceProvider);
            lu3Var.setTextSize(1, 16.0f);
            lu3Var.setInputType(573441);
            lu3Var.setRawInputType(573441);
            vsb.D(lu3Var, xrb.A6, this.resourceProvider);
            vsb.l(lu3Var, 30, xrb.G6, this.resourceProvider);
            lu3Var.setCursorSize(hl.M(19.0f));
            lu3Var.setCursorWidth(1.5f);
            lu3Var.setHint(xd6.M0(2131749948, null));
            vsb.X(lu3Var, xrb.E8, this.resourceProvider);
            lu3Var.setBackground(null);
            frameLayout.addView(lu3Var, rwe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            lu3Var.addTextChangedListener(new qy(strArr, p34Var, false, (byte) 11));
            if (arrayList.size() > 8) {
                jw5Var.r(frameLayout, rwe.o(-1, 44));
                jw5Var.k();
            }
            if (!vg9Var.m.isEmpty()) {
                jw5Var.b(2131232365, xd6.M0(2131745390, null), new zf9(this, odcVarArr, jw5Var, (byte) 2), false);
            }
            jw5Var.q(p34Var);
            p0(this.N, jw5Var);
        }
    }

    public final void h0(Integer num) {
        this.simpleActionBar.setTitleMinSideInset(hl.M(6.0f) + num.intValue());
    }

    public final void i0() {
        if (this.Y) {
            ArrayList Z = Z();
            if (Z.size() <= 1 && this.e.b.size() <= 1) {
                return;
            }
            Activity parentActivity = getParentActivity();
            jw5 jw5Var = new jw5(this, this.G, false, false);
            jw5Var.t = false;
            jw5Var.j0 = true;
            jw5Var.d0(0.0f, hl.M(-8.0f));
            jw5Var.c0 = true;
            jw5Var.p = new xn1(jw5Var, (byte) 5);
            String[] strArr = {""};
            p34 p34Var = new p34(this, new xf9(this, strArr, Z, (byte) 2), new yf9(this, r12, (byte) 2), null, (byte) 1);
            p34Var.g3.r = false;
            odc[] odcVarArr = {p34Var};
            n0(p34Var);
            if (Z.size() > 8) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(2131232756);
                vsb.s(imageView, xrb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
                frameLayout.addView(imageView, rwe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                lu3 lu3Var = new lu3(parentActivity, this.resourceProvider);
                lu3Var.setTextSize(1, 16.0f);
                lu3Var.setInputType(573441);
                lu3Var.setRawInputType(573441);
                vsb.D(lu3Var, xrb.A6, this.resourceProvider);
                vsb.l(lu3Var, 30, xrb.G6, this.resourceProvider);
                lu3Var.setCursorSize(hl.M(19.0f));
                lu3Var.setCursorWidth(1.5f);
                lu3Var.setHint(xd6.M0(2131749948, null));
                vsb.X(lu3Var, xrb.E8, this.resourceProvider);
                lu3Var.setBackground(null);
                frameLayout.addView(lu3Var, rwe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                lu3Var.addTextChangedListener(new qy(strArr, p34Var, false, (byte) 12));
                jw5Var.r(frameLayout, rwe.o(-1, 44));
                jw5Var.k();
            }
            jw5Var.q(p34Var);
            p0(this.G, jw5Var);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().H0) && fn2.h(getThemedColor(xrb.a7)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == wec.h(this.currentAccount).e()) {
            this.e.q(tL_starGiftUnique);
            if (j == wec.h(this.currentAccount).e()) {
                e31 b0 = e31.b0(this);
                TLRPC.Document document = tL_starGiftUnique.getDocument();
                String M0 = xd6.M0(2131752860, null);
                StringBuilder sb = new StringBuilder();
                sb.append(tL_starGiftUnique.title);
                sb.append(" #");
                w21 O = b0.O(document, M0, xd6.a0(null, null, 2131752861, uv6.m(tL_starGiftUnique.num, ',', sb)));
                O.s = false;
                O.j();
            } else {
                w21 O2 = e31.b0(this).O(tL_starGiftUnique.getDocument(), xd6.M0(2131752858, null), xd6.a0(null, null, 2131752859, ig3.r(this.currentAccount, j)));
                O2.s = false;
                O2.j();
            }
            this.O.c(true);
            return;
        }
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eg9 eg9Var = new eg9(bundle, tL_starGiftUnique, j);
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof nx0) && z) {
                ((nx0) dialog).O0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(eg9Var, false, z);
            }
        } else {
            presentFragment(eg9Var, true, z);
        }
        ngc ngcVar = this.f;
        if (ngcVar != null) {
            ngcVar.a(Boolean.valueOf(z));
        }
    }

    public final void k0(odc[] odcVarArr, acc accVar, View view) {
        Object obj = accVar.H;
        if (obj instanceof TL_stars.StarGift) {
            long j = ((TL_stars.StarGift) obj).id;
            vg9 vg9Var = this.e;
            ArrayList arrayList = new ArrayList(vg9Var.b);
            if (arrayList.contains(Long.valueOf(j))) {
                if (arrayList.size() <= 1) {
                    hl.B3(-3.0f, view, null);
                    return;
                }
                arrayList.remove(Long.valueOf(j));
            } else {
                int f = ef7.s1(this.currentAccount).l4.w.f();
                if (arrayList.size() >= f) {
                    hl.B3(-3.0f, view, null);
                    e31.b0(this).Q(2131623982, 36, xd6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
                    return;
                }
                arrayList.add(Long.valueOf(j));
            }
            ArrayList arrayList2 = vg9Var.b;
            if (!arrayList.isEmpty() && !arrayList.equals(arrayList2)) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                vg9Var.g.clear();
                vg9Var.h.clear();
                vg9Var.i.clear();
                vg9Var.k.clear();
                vg9Var.l.clear();
                vg9Var.m.clear();
                vg9Var.j = 0L;
                vg9Var.n();
                vg9Var.p();
            }
            v0();
            r0();
            odc odcVar = odcVarArr[0];
            if (odcVar != null) {
                odcVar.g3.O(true);
            }
        }
    }

    public final void l0(acc accVar) {
        Object obj = accVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            sya syaVar = new sya(getParentActivity(), this.currentAccount, this.b, this.resourceProvider, null);
            syaVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, this.e);
            syaVar.M2 = new cg9(this);
            showDialog(syaVar);
        }
    }

    public final void m0(boolean z, boolean z2) {
        float f;
        if (this.Y == z) {
            return;
        }
        this.Y = z;
        ValueAnimator valueAnimator = this.Z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Z = null;
        }
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R, f);
            this.Z = ofFloat;
            ofFloat.addUpdateListener(new ag9(this, (byte) 0));
            this.Z.setInterpolator(v43.h);
            this.Z.setDuration(420L);
            this.Z.start();
            return;
        }
        this.R = f;
        t0();
    }

    public final void o0(boolean z) {
        float f;
        if (this.S == null) {
            return;
        }
        ValueAnimator valueAnimator = this.T;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.U;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.T = ofFloat;
        ofFloat.addUpdateListener(new ag9(this, (byte) 1));
        this.T.setDuration(220L);
        this.T.setInterpolator(v43.f);
        this.T.start();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null && cpaVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, hl.m);
        }
        this.P = i2;
        this.Q = Math.max(i4, hl.n);
        if (this.h == null) {
            return;
        }
        int M = hl.M(40.0f) + eg0.f(this.P);
        int M2 = hl.M(47.0f);
        int i5 = -eg0.e(this.P);
        int i6 = (-eg0.e(this.Q)) - M2;
        hl.w3(this.h, hl.M(7.33f), i5, hl.M(7.33f), i6);
        this.h.setPadding(0, (hl.M(4.0f) + M) - i5, 0, (hl.M(56.0f) + this.Q) - i6);
        this.n.getLayoutParams().height = hl.M(6.0f) + M;
        this.n.requestLayout();
        hl.w3(this.x, 0, a.getCurrentActionBarHeight() + this.P, 0, 0);
        ((FrameLayout.LayoutParams) this.s.getLayoutParams()).bottomMargin = this.Q;
        ((FrameLayout.LayoutParams) this.r.getLayoutParams()).bottomMargin = this.Q;
        this.s.requestLayout();
        this.r.requestLayout();
        t0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int p1 = xrb.p1(0.1f, getThemedColor(xrb.Fi));
            if (p1 != this.a0) {
                this.a0 = p1;
                TextView textView = this.w;
                if (textView != null) {
                    xrb.F1(textView.getBackground(), p1, true);
                }
                LinearLayout linearLayout = this.b0;
                if (linearLayout != null) {
                    xrb.F1(linearLayout.getBackground(), p1, true);
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void p0(ng9 ng9Var, jw5 jw5Var) {
        if (!(ng9Var.getParent() instanceof FrameLayout)) {
            jw5Var.c0();
        } else {
            q0((FrameLayout) ng9Var.getParent(), ng9Var, true, jw5Var);
        }
    }

    public final void q0(FrameLayout frameLayout, View view, boolean z, jw5 jw5Var) {
        mpa simpleMenuOverlay = getSimpleMenuOverlay();
        w05 w05Var = this.W;
        if (w05Var == null) {
            w05Var = new w05(getBaseSimpleGlass(), this.V, this.resourceProvider, hl.M(6.0f));
            this.W = w05Var;
        }
        if (!w05Var.e(frameLayout, view, z, simpleMenuOverlay, jw5Var)) {
            jw5Var.c0();
        } else {
            simpleMenuOverlay.setOnClosed(new vc(jw5Var.F, (byte) 5));
        }
    }

    public final void r0() {
        String H;
        if (this.G == null) {
            return;
        }
        int size = this.e.b.size();
        ng9 ng9Var = this.G;
        if (size <= 1) {
            H = xd6.M0(2131749967, null);
        } else {
            H = xd6.H(',', "Gift2ResaleFilterCollections", size);
        }
        ng9Var.setValue(H);
    }

    public final void s0(boolean z) {
        float f;
        float f2;
        xu8 xu8Var = this.x;
        if (xu8Var == null || this.y == z) {
            return;
        }
        this.y = z;
        xu8Var.setVisibility(0);
        ViewPropertyAnimator animate = this.x.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.95f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.95f;
        }
        scaleX.scaleY(f3).setInterpolator(v43.h).setDuration(320L).setListener(new jg4((byte) 27, this, z)).start();
    }

    public final void t0() {
        int i;
        if (this.E == null) {
            return;
        }
        float f = this.R;
        float M = hl.M(47.0f) * f;
        this.E.setTranslationY((eg0.f(this.P) - hl.M(6.0f)) - M);
        this.E.setAlpha(1.0f - f);
        HorizontalScrollView horizontalScrollView = this.E;
        if (f >= 1.0f) {
            i = 8;
        } else {
            i = 0;
        }
        horizontalScrollView.setVisibility(i);
        float f2 = -M;
        this.h.setTranslationY(f2);
        this.n.setTranslationY(f2);
    }

    public final void u0() {
        String H;
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar == null) {
            return;
        }
        int i = this.e.f;
        if (i <= 0) {
            H = xd6.M0(2131749946, null);
        } else {
            H = xd6.H(',', "Gift2ListingsCount", i);
        }
        cpaVar.setSubtitle(H);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        if (this.simpleActionBar == null) {
            return;
        }
        ArrayList arrayList = this.e.b;
        int size = arrayList.size();
        String str = null;
        String str2 = this.d;
        if (size == 1) {
            int i = 0;
            long longValue = ((Long) arrayList.get(0)).longValue();
            ArrayList arrayList2 = e1b.v(this.currentAccount, false).H;
            int size2 = arrayList2.size();
            while (true) {
                if (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    if (starGift.id == longValue && !TextUtils.isEmpty(starGift.title)) {
                        str = starGift.title;
                        break;
                    }
                } else if (longValue == this.c) {
                    str = str2;
                }
            }
        }
        if (str == null) {
            if (arrayList.size() != 1) {
                str2 = xd6.H(',', "Gift2ResaleCollectionsTitle", arrayList.size());
            }
            str = str2;
        }
        this.simpleActionBar.setTitle(str);
    }

    @Override
    public final void X(float f, int i) {
    }
}
