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
public class ii9 extends e implements z94 {
    public static final ArrayList c0 = new ArrayList();
    public HorizontalScrollView E;
    public LinearLayout F;
    public rh9 G;
    public rh9 H;
    public rh9 I;
    public rqa J;
    public String K;
    public final wg9 L;
    public rh9 M;
    public rh9 N;
    public sl4 O;
    public int P;
    public int Q;
    public float R;
    public FrameLayout S;
    public ValueAnimator T;
    public float U;
    public zl0 V;
    public t15 W;
    public qh2 X;
    public boolean Y;
    public ValueAnimator Z;
    public final qm0 a;
    public int a0;
    public final long b;
    public LinearLayout b0;
    public final long c;
    public final String d;
    public final zh9 e;
    public shc f;
    public m44 h;
    public View n;
    public FrameLayout r;
    public FrameLayout s;
    public TextView w;
    public aw8 x;
    public boolean y;

    public ii9(long j, String str, long j2, ysb ysbVar) {
        super(null);
        this.a = new qm0(0, this, q53.h, 380L, false);
        this.L = new wg9(this, (byte) 0);
        this.U = 1.0f;
        boolean z = true;
        this.Y = true;
        this.b = j;
        this.d = str;
        this.c = j2;
        this.resourceProvider = ysbVar;
        zh9 zh9Var = new zh9(this.currentAccount, j2, new xg9(this, (byte) 1));
        z = (j == 0 || j == bgc.h(zh9Var.a).e()) ? false : z;
        zh9Var.w = z;
        if (z) {
            zh9Var.j();
        }
        this.e = zh9Var;
        zh9Var.o(false);
    }

    public static void n0(tec tecVar) {
        tecVar.setVerticalFadingEdgeEnabled(true);
        tecVar.setFadingEdgeLength(gl.M(24.0f));
    }

    public final void Y(rh9 rh9Var, boolean z) {
        int M = gl.M(6.0f);
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        frameLayout.setPadding(M, M, M, M);
        int i = 0;
        ul0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(this.V);
        c.s(gl.M(20.0f));
        c.r(M);
        frameLayout.setBackground(c);
        frameLayout.addView(rh9Var, uxe.c(40.0f, -2));
        frameLayout.setOnClickListener(new gs8(rh9Var, (byte) 8));
        f4f.a(frameLayout);
        LinearLayout linearLayout = this.F;
        if (!z) {
            i = -4;
        }
        linearLayout.addView(frameLayout, uxe.t(-2, -2, 16, 0, 0, i, 0));
    }

    public final ArrayList Z() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        ArrayList arrayList3 = i2b.v(this.currentAccount, false).H;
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
        zh9 zh9Var = this.e;
        if (!zh9Var.z && !zh9Var.A && (this.h.getLayoutManager() instanceof b86) && (M0 = ((b86) this.h.getLayoutManager()).M0()) != -1 && M0 >= zh9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void b0() {
        if (!this.Y) {
            return;
        }
        this.simpleActionBar.V(true, true);
    }

    public final void c0() {
        boolean z;
        zh9 zh9Var = this.e;
        HashSet hashSet = zh9Var.l;
        HashSet hashSet2 = zh9Var.m;
        HashSet hashSet3 = zh9Var.k;
        boolean z2 = false;
        if (hashSet.isEmpty() && hashSet3.isEmpty() && hashSet2.isEmpty()) {
            boolean z3 = zh9Var.s;
            boolean z4 = zh9Var.t;
            boolean z5 = zh9Var.u;
            zh9Var.j();
            if (z3 == zh9Var.s && z4 == zh9Var.t && z5 == zh9Var.u) {
                z = false;
            } else {
                z = true;
            }
            zh9Var.s = z3;
            zh9Var.t = z4;
            zh9Var.u = z5;
            if (!z && TextUtils.isEmpty(zh9Var.c)) {
                z2 = true;
            }
        }
        if (this.simpleActionBar.N) {
            gl.r(this.L);
            this.K = null;
            this.simpleActionBar.x(true);
        }
        zh9Var.s(null);
        zh9Var.l.clear();
        hashSet3.clear();
        hashSet2.clear();
        if (z2) {
            zh9Var.s = zh9Var.g();
            zh9Var.t = zh9Var.h();
            zh9Var.u = zh9Var.f();
        } else {
            zh9Var.j();
        }
        qh2 qh2Var = this.X;
        if (qh2Var != null) {
            qh2Var.a(zh9Var.m(), true);
        }
        zh9Var.p();
    }

    @Override
    public final View createView(final Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 8));
        v0();
        u0();
        i2b.v(this.currentAccount, false).U();
        rqa a = this.simpleActionBar.F().a(0, 2131232505);
        this.J = a;
        a.setVisibility(8);
        rqa rqaVar = this.J;
        rqaVar.N();
        rqaVar.E0 = new b20(this, (byte) 20);
        this.J.setSearchFieldHint(ve6.M0(2131749945, null));
        FrameLayout vraVar = new vra(context, null);
        aub.h(ctb.a7, getResourceProvider(), vraVar);
        this.fragmentView = vraVar;
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        m44 m44Var = new m44(this, new bn8(this, (byte) 9), new gh9(this), new ze8(this, (byte) 19), (byte) 2);
        this.h = m44Var;
        m44Var.g3.r = false;
        m44Var.setSpanCount(3);
        this.h.j(new vt7(this, (byte) 12));
        vraVar.addView(this.h, uxe.e(-1, -1, 119));
        aw8 aw8Var = new aw8(context, new View.OnClickListener(this) {
            public final ii9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ii9 ii9Var = this.b;
                switch (b) {
                    case 0:
                        zh9 zh9Var = ii9Var.e;
                        zh9Var.l.clear();
                        zh9Var.k.clear();
                        zh9Var.m.clear();
                        zh9Var.p();
                        return;
                    case 1:
                        ii9Var.i0();
                        return;
                    case 2:
                        ii9Var.b0();
                        return;
                    default:
                        ii9Var.c0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.x = aw8Var;
        this.y = false;
        aw8Var.setAlpha(0.0f);
        this.x.setScaleX(0.95f);
        this.x.setScaleY(0.95f);
        this.x.setVisibility(8);
        vraVar.addView(this.x, uxe.e(-1, -1, 119));
        zh9 zh9Var = this.e;
        if (zh9Var.e.isEmpty() && !zh9Var.z && zh9Var.A) {
            s0(true);
        }
        View view = new View(context);
        this.n = view;
        vraVar.addView(view, uxe.e(-1, 0, 48));
        baseSimpleGlass.j(vraVar, this.h, this.simpleActionBar, this.resourceProvider);
        wl0 wl0Var = baseSimpleGlass.c;
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        lh9 lh9Var = new lh9(this.currentAccount, this.resourceProvider, context);
        ul0 c = wl0Var.c(lh9Var, null, false);
        c.q(hzd.l(this.resourceProvider));
        c.s(gl.M(23.0f));
        c.r(gl.M(6.0f));
        lh9Var.setBackground(c);
        f4f.a(lh9Var);
        lh9Var.setOnClickListener(new e29(this, lh9Var, (byte) 4));
        lh9Var.setOnWidthChanged(new xg9(this, (byte) 0));
        this.simpleActionBar.addView(lh9Var, uxe.e(-2, 58, 5));
        this.simpleActionBar.setSearchCloseAnchor(lh9Var);
        this.V = hzd.l(this.resourceProvider);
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
        vraVar.addView(this.E, uxe.e(-1, 52, 55));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(gl.M(4.0f), 0, gl.M(15.0f), 0);
        linearLayout2.setOrientation(0);
        final qh2 qh2Var = new qh2(24, this.resourceProvider, context);
        this.X = qh2Var;
        qh2Var.b(ctb.h7, ctb.j7, ctb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(zh9Var.m(), false);
        qh2Var.setDrawBackgroundAsArc(10);
        qh2Var.setTranslationX(gl.M(4.0f));
        qh2Var.setScaleX(0.8f);
        qh2Var.setScaleY(0.8f);
        linearLayout2.addView(qh2Var, uxe.r(26, 26, 16));
        TextView textView = new TextView(context);
        int i = ctb.G6;
        aub.X(textView, i, this.resourceProvider);
        et2.q(14.0f, 1, 2131749391, textView, null);
        linearLayout2.addView(textView, uxe.t(-2, -2, 16, 9, 0, 0, 0));
        int M = gl.M(20.0f);
        int i2 = ctb.Fi;
        int p1 = ctb.p1(0.1f, getThemedColor(i2));
        linearLayout2.setBackground(ctb.i0(M, M, M, M, 0, p1, p1));
        this.b0 = linearLayout2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        View view3 = this.s;
        ul0 c2 = wl0Var.c(view3, null, false);
        c2.q(hzd.l(this.resourceProvider));
        c2.r(gl.M(8.0f));
        c2.s(gl.M(20.0f));
        view3.setBackground(c2);
        this.s.setOnClickListener(new View.OnClickListener(this) {
            public final ii9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                switch (r3) {
                    case 0:
                        zh9 zh9Var2 = this.b.e;
                        if (zh9Var2 != null) {
                            if (zh9Var2.m()) {
                                zh9Var2.r(true, true, true);
                            } else {
                                zh9Var2.r(true, false, false);
                            }
                            qh2Var.a(zh9Var2.m(), true);
                            return;
                        }
                        return;
                    default:
                        final ii9 ii9Var = this.b;
                        zh9 zh9Var3 = ii9Var.e;
                        if (ii9Var.Y) {
                            ix5 K = ix5.K(ii9Var, ii9Var.H);
                            K.b(2131231897, ve6.M0(2131745858, null), new wg9(ii9Var, (byte) 1), false);
                            K.b(2131231895, ve6.M0(2131745862, null), new wg9(ii9Var, (byte) 2), false);
                            K.b(2131231896, ve6.M0(2131745860, null), new wg9(ii9Var, (byte) 3), false);
                            boolean h = zh9Var3.h();
                            boolean g = zh9Var3.g();
                            int i3 = (zh9Var3.f() ? 1 : 0) + (g ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final du8 du8Var = new du8(ii9Var, K, qh2Var, a8VarArr, (byte) 11);
                            if (i3 > 1 && zh9Var3.h()) {
                                boolean z = zh9Var3.t;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        du8 du8Var2 = du8Var;
                                        ii9 ii9Var2 = ii9Var;
                                        switch (b) {
                                            case 0:
                                                zh9 zh9Var4 = ii9Var2.e;
                                                zh9Var4.r(zh9Var4.s, !zh9Var4.t, zh9Var4.u);
                                                du8Var2.run();
                                                return;
                                            case 1:
                                                zh9 zh9Var5 = ii9Var2.e;
                                                zh9Var5.r(!zh9Var5.s, zh9Var5.t, zh9Var5.u);
                                                du8Var2.run();
                                                return;
                                            default:
                                                zh9 zh9Var6 = ii9Var2.e;
                                                zh9Var6.r(zh9Var6.s, zh9Var6.t, !zh9Var6.u);
                                                du8Var2.run();
                                                return;
                                        }
                                    }
                                }, ve6.M0(2131749393, null), z);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && zh9Var3.g()) {
                                boolean z2 = zh9Var3.s;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        du8 du8Var2 = du8Var;
                                        ii9 ii9Var2 = ii9Var;
                                        switch (b) {
                                            case 0:
                                                zh9 zh9Var4 = ii9Var2.e;
                                                zh9Var4.r(zh9Var4.s, !zh9Var4.t, zh9Var4.u);
                                                du8Var2.run();
                                                return;
                                            case 1:
                                                zh9 zh9Var5 = ii9Var2.e;
                                                zh9Var5.r(!zh9Var5.s, zh9Var5.t, zh9Var5.u);
                                                du8Var2.run();
                                                return;
                                            default:
                                                zh9 zh9Var6 = ii9Var2.e;
                                                zh9Var6.r(zh9Var6.s, zh9Var6.t, !zh9Var6.u);
                                                du8Var2.run();
                                                return;
                                        }
                                    }
                                }, ve6.M0(2131749395, null), z2);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && zh9Var3.f()) {
                                boolean z3 = zh9Var3.u;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        du8 du8Var2 = du8Var;
                                        ii9 ii9Var2 = ii9Var;
                                        switch (b) {
                                            case 0:
                                                zh9 zh9Var4 = ii9Var2.e;
                                                zh9Var4.r(zh9Var4.s, !zh9Var4.t, zh9Var4.u);
                                                du8Var2.run();
                                                return;
                                            case 1:
                                                zh9 zh9Var5 = ii9Var2.e;
                                                zh9Var5.r(!zh9Var5.s, zh9Var5.t, zh9Var5.u);
                                                du8Var2.run();
                                                return;
                                            default:
                                                zh9 zh9Var6 = ii9Var2.e;
                                                zh9Var6.r(zh9Var6.s, zh9Var6.t, !zh9Var6.u);
                                                du8Var2.run();
                                                return;
                                        }
                                    }
                                }, ve6.M0(2131749392, null), z3);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, gl.M(-8.0f));
                            ii9Var.p0(ii9Var.H, K);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(linearLayout2, uxe.c(-1.0f, -2));
        f4f.b(this.s, 0.04f, 1.5f);
        vraVar.addView(this.s, uxe.e(-2, 56, 81));
        if (!zh9Var.g() || (!zh9Var.h() && !zh9Var.f())) {
            this.s.setVisibility(8);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        View view4 = this.r;
        ul0 c3 = wl0Var.c(view4, null, false);
        c3.q(hzd.l(this.resourceProvider));
        c3.r(gl.M(8.0f));
        c3.s(gl.M(22.0f));
        view4.setBackground(c3);
        vraVar.addView(this.r, uxe.e(-2, 60, 81));
        this.w = new TextView(context);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        spannableStringBuilder.setSpan(new zn2(2131232103, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ve6.M0(2131749954, null));
        this.w.setText(spannableStringBuilder);
        aub.X(this.w, i2, getResourceProvider());
        this.w.setTypeface(gl.o());
        this.w.setPadding(gl.M(20.0f), 0, gl.M(20.0f), 0);
        TextView textView2 = this.w;
        int M2 = gl.M(22.0f);
        int p12 = ctb.p1(0.1f, getThemedColor(i2));
        textView2.setBackground(ctb.i0(M2, M2, M2, M2, 0, p12, p12));
        this.w.setGravity(17);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final ii9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                ii9 ii9Var = this.b;
                switch (b) {
                    case 0:
                        zh9 zh9Var2 = ii9Var.e;
                        zh9Var2.l.clear();
                        zh9Var2.k.clear();
                        zh9Var2.m.clear();
                        zh9Var2.p();
                        return;
                    case 1:
                        ii9Var.i0();
                        return;
                    case 2:
                        ii9Var.b0();
                        return;
                    default:
                        ii9Var.c0();
                        return;
                }
            }
        });
        this.r.addView(this.w, uxe.c(-1.0f, -2));
        this.r.setVisibility(8);
        f4f.b(this.r, 0.05f, 1.5f);
        onInsets(0, 0, 0, 0);
        int M3 = gl.M(6.0f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setPadding(M3, M3, M3, M3);
        ul0 c4 = getBaseSimpleGlass().c.c(frameLayout3, null, false);
        c4.q(this.V);
        c4.s(gl.M(20.0f));
        c4.r(M3);
        frameLayout3.setBackground(c4);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232505);
        aub.s(imageView, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        frameLayout3.addView(imageView, uxe.c(40.0f, 40));
        frameLayout3.setContentDescription(ve6.M0(2131745556, null));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final ii9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                ii9 ii9Var = this.b;
                switch (b) {
                    case 0:
                        zh9 zh9Var2 = ii9Var.e;
                        zh9Var2.l.clear();
                        zh9Var2.k.clear();
                        zh9Var2.m.clear();
                        zh9Var2.p();
                        return;
                    case 1:
                        ii9Var.i0();
                        return;
                    case 2:
                        ii9Var.b0();
                        return;
                    default:
                        ii9Var.c0();
                        return;
                }
            }
        });
        f4f.a(frameLayout3);
        this.F.addView(frameLayout3, uxe.t(-2, -2, 16, 0, 0, -4, 0));
        this.S = frameLayout3;
        rh9 rh9Var = new rh9(this.resourceProvider, context, true);
        this.G = rh9Var;
        Y(rh9Var, false);
        this.G.setOnClickListener(new View.OnClickListener(this) {
            public final ii9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                ii9 ii9Var = this.b;
                switch (b) {
                    case 0:
                        zh9 zh9Var2 = ii9Var.e;
                        zh9Var2.l.clear();
                        zh9Var2.k.clear();
                        zh9Var2.m.clear();
                        zh9Var2.p();
                        return;
                    case 1:
                        ii9Var.i0();
                        return;
                    case 2:
                        ii9Var.b0();
                        return;
                    default:
                        ii9Var.c0();
                        return;
                }
            }
        });
        r0();
        rh9 rh9Var2 = new rh9(this.resourceProvider, context, true);
        this.H = rh9Var2;
        rh9Var2.setSorting(zh9Var.q);
        Y(this.H, false);
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final ii9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view42) {
                switch (r3) {
                    case 0:
                        zh9 zh9Var2 = this.b.e;
                        if (zh9Var2 != null) {
                            if (zh9Var2.m()) {
                                zh9Var2.r(true, true, true);
                            } else {
                                zh9Var2.r(true, false, false);
                            }
                            qh2Var.a(zh9Var2.m(), true);
                            return;
                        }
                        return;
                    default:
                        final ii9 ii9Var = this.b;
                        zh9 zh9Var3 = ii9Var.e;
                        if (ii9Var.Y) {
                            ix5 K = ix5.K(ii9Var, ii9Var.H);
                            K.b(2131231897, ve6.M0(2131745858, null), new wg9(ii9Var, (byte) 1), false);
                            K.b(2131231895, ve6.M0(2131745862, null), new wg9(ii9Var, (byte) 2), false);
                            K.b(2131231896, ve6.M0(2131745860, null), new wg9(ii9Var, (byte) 3), false);
                            boolean h = zh9Var3.h();
                            boolean g = zh9Var3.g();
                            int i3 = (zh9Var3.f() ? 1 : 0) + (g ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final du8 du8Var = new du8(ii9Var, K, qh2Var, a8VarArr, (byte) 11);
                            if (i3 > 1 && zh9Var3.h()) {
                                boolean z = zh9Var3.t;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        du8 du8Var2 = du8Var;
                                        ii9 ii9Var2 = ii9Var;
                                        switch (b) {
                                            case 0:
                                                zh9 zh9Var4 = ii9Var2.e;
                                                zh9Var4.r(zh9Var4.s, !zh9Var4.t, zh9Var4.u);
                                                du8Var2.run();
                                                return;
                                            case 1:
                                                zh9 zh9Var5 = ii9Var2.e;
                                                zh9Var5.r(!zh9Var5.s, zh9Var5.t, zh9Var5.u);
                                                du8Var2.run();
                                                return;
                                            default:
                                                zh9 zh9Var6 = ii9Var2.e;
                                                zh9Var6.r(zh9Var6.s, zh9Var6.t, !zh9Var6.u);
                                                du8Var2.run();
                                                return;
                                        }
                                    }
                                }, ve6.M0(2131749393, null), z);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && zh9Var3.g()) {
                                boolean z2 = zh9Var3.s;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        du8 du8Var2 = du8Var;
                                        ii9 ii9Var2 = ii9Var;
                                        switch (b) {
                                            case 0:
                                                zh9 zh9Var4 = ii9Var2.e;
                                                zh9Var4.r(zh9Var4.s, !zh9Var4.t, zh9Var4.u);
                                                du8Var2.run();
                                                return;
                                            case 1:
                                                zh9 zh9Var5 = ii9Var2.e;
                                                zh9Var5.r(!zh9Var5.s, zh9Var5.t, zh9Var5.u);
                                                du8Var2.run();
                                                return;
                                            default:
                                                zh9 zh9Var6 = ii9Var2.e;
                                                zh9Var6.r(zh9Var6.s, zh9Var6.t, !zh9Var6.u);
                                                du8Var2.run();
                                                return;
                                        }
                                    }
                                }, ve6.M0(2131749395, null), z2);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && zh9Var3.f()) {
                                boolean z3 = zh9Var3.u;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        du8 du8Var2 = du8Var;
                                        ii9 ii9Var2 = ii9Var;
                                        switch (b) {
                                            case 0:
                                                zh9 zh9Var4 = ii9Var2.e;
                                                zh9Var4.r(zh9Var4.s, !zh9Var4.t, zh9Var4.u);
                                                du8Var2.run();
                                                return;
                                            case 1:
                                                zh9 zh9Var5 = ii9Var2.e;
                                                zh9Var5.r(!zh9Var5.s, zh9Var5.t, zh9Var5.u);
                                                du8Var2.run();
                                                return;
                                            default:
                                                zh9 zh9Var6 = ii9Var2.e;
                                                zh9Var6.r(zh9Var6.s, zh9Var6.t, !zh9Var6.u);
                                                du8Var2.run();
                                                return;
                                        }
                                    }
                                }, ve6.M0(2131749392, null), z3);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, gl.M(-8.0f));
                            ii9Var.p0(ii9Var.H, K);
                            return;
                        }
                        return;
                }
            }
        });
        rh9 rh9Var3 = new rh9(this.resourceProvider, context, true);
        this.I = rh9Var3;
        rh9Var3.setValue(ve6.M0(2131750340, null));
        Y(this.I, false);
        this.I.setOnClickListener(new View.OnClickListener(this) {
            public final ii9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                ii9 ii9Var = this.b;
                switch (b) {
                    case 0:
                        ii9Var.d0(context2);
                        return;
                    case 1:
                        ii9Var.e0(context2);
                        return;
                    default:
                        ii9Var.g0(context2);
                        return;
                }
            }
        });
        rh9 rh9Var4 = new rh9(this.resourceProvider, context, true);
        this.M = rh9Var4;
        rh9Var4.setValue(ve6.M0(2131750341, null));
        Y(this.M, false);
        this.M.setOnClickListener(new View.OnClickListener(this) {
            public final ii9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                ii9 ii9Var = this.b;
                switch (b) {
                    case 0:
                        ii9Var.d0(context2);
                        return;
                    case 1:
                        ii9Var.e0(context2);
                        return;
                    default:
                        ii9Var.g0(context2);
                        return;
                }
            }
        });
        rh9 rh9Var5 = new rh9(this.resourceProvider, context, true);
        this.N = rh9Var5;
        rh9Var5.setValue(ve6.M0(2131750333, null));
        Y(this.N, true);
        this.N.setOnClickListener(new View.OnClickListener(this) {
            public final ii9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                ii9 ii9Var = this.b;
                switch (b) {
                    case 0:
                        ii9Var.d0(context2);
                        return;
                    case 1:
                        ii9Var.e0(context2);
                        return;
                    default:
                        ii9Var.g0(context2);
                        return;
                }
            }
        });
        sl4 sl4Var = new sl4(getParentActivity());
        this.O = sl4Var;
        vraVar.addView(sl4Var, uxe.c(-1.0f, -1));
        m0(false, false);
        return vraVar;
    }

    public final void d0(Context context) {
        if (this.Y) {
            zh9 zh9Var = this.e;
            if (zh9Var.g.isEmpty()) {
                return;
            }
            ix5 ix5Var = new ix5(this, this.I, false, false);
            ix5Var.t = false;
            ix5Var.j0 = true;
            ix5Var.d0(0.0f, gl.M(-8.0f));
            ix5Var.c0 = true;
            ix5Var.p = new jo1(ix5Var, (byte) 4);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(zh9Var.g);
            Collections.sort(arrayList, new ah9(this, (byte) 1));
            m44 m44Var = new m44(this, new bh9(this, strArr, arrayList, (byte) 1), new ch9(this, r13, (byte) 1), null, (byte) 3);
            m44Var.g3.r = false;
            tec[] tecVarArr = {m44Var};
            n0(m44Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232756);
            aub.s(imageView, ctb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, uxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            gv3 gv3Var = new gv3(context, this.resourceProvider);
            gv3Var.setTextSize(1, 16.0f);
            gv3Var.setInputType(573441);
            gv3Var.setRawInputType(573441);
            aub.D(gv3Var, ctb.A6, this.resourceProvider);
            aub.l(gv3Var, 30, ctb.G6, this.resourceProvider);
            gv3Var.setCursorSize(gl.M(19.0f));
            gv3Var.setCursorWidth(1.5f);
            gv3Var.setHint(ve6.M0(2131749948, null));
            aub.X(gv3Var, ctb.E8, this.resourceProvider);
            gv3Var.setBackground(null);
            frameLayout.addView(gv3Var, uxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            gv3Var.addTextChangedListener(new cz(strArr, m44Var, false, (byte) 13));
            if (arrayList.size() > 8) {
                ix5Var.r(frameLayout, uxe.o(-1, 44));
                ix5Var.k();
            }
            if (!zh9Var.k.isEmpty()) {
                ix5Var.b(2131232365, ve6.M0(2131745390, null), new dh9(this, tecVarArr, ix5Var, (byte) 1), false);
            }
            ix5Var.q(m44Var);
            p0(this.I, ix5Var);
        }
    }

    public final void e0(Context context) {
        if (this.Y) {
            zh9 zh9Var = this.e;
            if (zh9Var.h.isEmpty()) {
                return;
            }
            ix5 ix5Var = new ix5(this, this.M, false, false);
            ix5Var.t = false;
            ix5Var.j0 = true;
            ix5Var.d0(0.0f, gl.M(-8.0f));
            ix5Var.c0 = true;
            ix5Var.p = new jo1(ix5Var, (byte) 3);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(zh9Var.h);
            Collections.sort(arrayList, new ah9(this, (byte) 0));
            m44 m44Var = new m44(this, new bh9(this, strArr, arrayList, (byte) 0), new ch9(this, r13, (byte) 0), null, (byte) 4);
            m44Var.g3.r = false;
            tec[] tecVarArr = {m44Var};
            n0(m44Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232756);
            aub.s(imageView, ctb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, uxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            gv3 gv3Var = new gv3(context, this.resourceProvider);
            gv3Var.setTextSize(1, 16.0f);
            gv3Var.setInputType(573441);
            gv3Var.setRawInputType(573441);
            aub.D(gv3Var, ctb.A6, this.resourceProvider);
            aub.l(gv3Var, 30, ctb.G6, this.resourceProvider);
            gv3Var.setCursorSize(gl.M(19.0f));
            gv3Var.setCursorWidth(1.5f);
            gv3Var.setHint(ve6.M0(2131749948, null));
            aub.X(gv3Var, ctb.E8, this.resourceProvider);
            gv3Var.setBackground(null);
            frameLayout.addView(gv3Var, uxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            gv3Var.addTextChangedListener(new cz(strArr, m44Var, false, (byte) 14));
            if (arrayList.size() > 8) {
                ix5Var.r(frameLayout, uxe.o(-1, 44));
                ix5Var.k();
            }
            if (!zh9Var.l.isEmpty()) {
                ix5Var.b(2131232365, ve6.M0(2131745390, null), new dh9(this, tecVarArr, ix5Var, (byte) 0), false);
            }
            ix5Var.q(m44Var);
            p0(this.M, ix5Var);
        }
    }

    public final void f0(lh9 lh9Var) {
        if (this.simpleActionBar.N) {
            return;
        }
        ix5 K = ix5.K(this, lh9Var);
        lh9Var.b(K, new xg9(this, (byte) 2), new pa8(this, lh9Var, K, (byte) 22));
    }

    public final void g0(Context context) {
        if (this.Y) {
            zh9 zh9Var = this.e;
            if (zh9Var.i.isEmpty()) {
                return;
            }
            ix5 ix5Var = new ix5(this, this.N, false, false);
            ix5Var.t = false;
            ix5Var.j0 = true;
            ix5Var.d0(0.0f, gl.M(-8.0f));
            ix5Var.c0 = true;
            ix5Var.p = new jo1(ix5Var, (byte) 6);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(zh9Var.i);
            Collections.sort(arrayList, new ah9(this, (byte) 2));
            m44 m44Var = new m44(this, new bh9(this, strArr, arrayList, (byte) 3), new ch9(this, r14, (byte) 3), null, (byte) 5);
            m44Var.g3.r = false;
            tec[] tecVarArr = {m44Var};
            n0(m44Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232756);
            aub.s(imageView, ctb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, uxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            gv3 gv3Var = new gv3(context, this.resourceProvider);
            gv3Var.setTextSize(1, 16.0f);
            gv3Var.setInputType(573441);
            gv3Var.setRawInputType(573441);
            aub.D(gv3Var, ctb.A6, this.resourceProvider);
            aub.l(gv3Var, 30, ctb.G6, this.resourceProvider);
            gv3Var.setCursorSize(gl.M(19.0f));
            gv3Var.setCursorWidth(1.5f);
            gv3Var.setHint(ve6.M0(2131749948, null));
            aub.X(gv3Var, ctb.E8, this.resourceProvider);
            gv3Var.setBackground(null);
            frameLayout.addView(gv3Var, uxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            gv3Var.addTextChangedListener(new cz(strArr, m44Var, false, (byte) 11));
            if (arrayList.size() > 8) {
                ix5Var.r(frameLayout, uxe.o(-1, 44));
                ix5Var.k();
            }
            if (!zh9Var.m.isEmpty()) {
                ix5Var.b(2131232365, ve6.M0(2131745390, null), new dh9(this, tecVarArr, ix5Var, (byte) 2), false);
            }
            ix5Var.q(m44Var);
            p0(this.N, ix5Var);
        }
    }

    public final void h0(Integer num) {
        this.simpleActionBar.setTitleMinSideInset(gl.M(6.0f) + num.intValue());
    }

    public final void i0() {
        if (this.Y) {
            ArrayList Z = Z();
            if (Z.size() <= 1 && this.e.b.size() <= 1) {
                return;
            }
            Activity parentActivity = getParentActivity();
            ix5 ix5Var = new ix5(this, this.G, false, false);
            ix5Var.t = false;
            ix5Var.j0 = true;
            ix5Var.d0(0.0f, gl.M(-8.0f));
            ix5Var.c0 = true;
            ix5Var.p = new jo1(ix5Var, (byte) 5);
            String[] strArr = {""};
            m44 m44Var = new m44(this, new bh9(this, strArr, Z, (byte) 2), new ch9(this, r12, (byte) 2), null, (byte) 1);
            m44Var.g3.r = false;
            tec[] tecVarArr = {m44Var};
            n0(m44Var);
            if (Z.size() > 8) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(2131232756);
                aub.s(imageView, ctb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
                frameLayout.addView(imageView, uxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                gv3 gv3Var = new gv3(parentActivity, this.resourceProvider);
                gv3Var.setTextSize(1, 16.0f);
                gv3Var.setInputType(573441);
                gv3Var.setRawInputType(573441);
                aub.D(gv3Var, ctb.A6, this.resourceProvider);
                aub.l(gv3Var, 30, ctb.G6, this.resourceProvider);
                gv3Var.setCursorSize(gl.M(19.0f));
                gv3Var.setCursorWidth(1.5f);
                gv3Var.setHint(ve6.M0(2131749948, null));
                aub.X(gv3Var, ctb.E8, this.resourceProvider);
                gv3Var.setBackground(null);
                frameLayout.addView(gv3Var, uxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                gv3Var.addTextChangedListener(new cz(strArr, m44Var, false, (byte) 12));
                ix5Var.r(frameLayout, uxe.o(-1, 44));
                ix5Var.k();
            }
            ix5Var.q(m44Var);
            p0(this.G, ix5Var);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().H0) && yn2.h(getThemedColor(ctb.a7)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == bgc.h(this.currentAccount).e()) {
            this.e.q(tL_starGiftUnique);
            if (j == bgc.h(this.currentAccount).e()) {
                p31 b0 = p31.b0(this);
                TLRPC.Document document = tL_starGiftUnique.getDocument();
                String M0 = ve6.M0(2131752860, null);
                StringBuilder sb = new StringBuilder();
                sb.append(tL_starGiftUnique.title);
                sb.append(" #");
                h31 O = b0.O(document, M0, ve6.a0(null, null, 2131752861, sw6.m(tL_starGiftUnique.num, ',', sb)));
                O.s = false;
                O.j();
            } else {
                h31 O2 = p31.b0(this).O(tL_starGiftUnique.getDocument(), ve6.M0(2131752858, null), ve6.a0(null, null, 2131752859, bh3.r(this.currentAccount, j)));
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
        ih9 ih9Var = new ih9(bundle, tL_starGiftUnique, j);
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof yx0) && z) {
                ((yx0) dialog).M0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(ih9Var, false, z);
            }
        } else {
            presentFragment(ih9Var, true, z);
        }
        shc shcVar = this.f;
        if (shcVar != null) {
            shcVar.a(Boolean.valueOf(z));
        }
    }

    public final void k0(tec[] tecVarArr, fdc fdcVar, View view) {
        Object obj = fdcVar.H;
        if (obj instanceof TL_stars.StarGift) {
            long j = ((TL_stars.StarGift) obj).id;
            zh9 zh9Var = this.e;
            ArrayList arrayList = new ArrayList(zh9Var.b);
            if (arrayList.contains(Long.valueOf(j))) {
                if (arrayList.size() <= 1) {
                    gl.B3(-3.0f, view, null);
                    return;
                }
                arrayList.remove(Long.valueOf(j));
            } else {
                int f = fg7.s1(this.currentAccount).l4.w.f();
                if (arrayList.size() >= f) {
                    gl.B3(-3.0f, view, null);
                    p31.b0(this).Q(2131623982, 36, ve6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
                    return;
                }
                arrayList.add(Long.valueOf(j));
            }
            ArrayList arrayList2 = zh9Var.b;
            if (!arrayList.isEmpty() && !arrayList.equals(arrayList2)) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                zh9Var.g.clear();
                zh9Var.h.clear();
                zh9Var.i.clear();
                zh9Var.k.clear();
                zh9Var.l.clear();
                zh9Var.m.clear();
                zh9Var.j = 0L;
                zh9Var.n();
                zh9Var.p();
            }
            v0();
            r0();
            tec tecVar = tecVarArr[0];
            if (tecVar != null) {
                tecVar.g3.O(true);
            }
        }
    }

    public final void l0(fdc fdcVar) {
        Object obj = fdcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            wza wzaVar = new wza(getParentActivity(), this.currentAccount, this.b, this.resourceProvider, null);
            wzaVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.e);
            wzaVar.I2 = new gh9(this);
            showDialog(wzaVar);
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
            ofFloat.addUpdateListener(new eh9(this, (byte) 0));
            this.Z.setInterpolator(q53.h);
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
        ofFloat.addUpdateListener(new eh9(this, (byte) 1));
        this.T.setDuration(220L);
        this.T.setInterpolator(q53.f);
        this.T.start();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null && kqaVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, gl.m);
        }
        this.P = i2;
        this.Q = Math.max(i4, gl.n);
        if (this.h == null) {
            return;
        }
        int M = gl.M(40.0f) + pg0.h(this.P);
        int M2 = gl.M(47.0f);
        int i5 = -pg0.g(this.P);
        int i6 = (-pg0.g(this.Q)) - M2;
        gl.w3(this.h, gl.M(7.33f), i5, gl.M(7.33f), i6);
        this.h.setPadding(0, (gl.M(4.0f) + M) - i5, 0, (gl.M(56.0f) + this.Q) - i6);
        this.n.getLayoutParams().height = gl.M(6.0f) + M;
        this.n.requestLayout();
        gl.w3(this.x, 0, a.getCurrentActionBarHeight() + this.P, 0, 0);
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
            int p1 = ctb.p1(0.1f, getThemedColor(ctb.Fi));
            if (p1 != this.a0) {
                this.a0 = p1;
                TextView textView = this.w;
                if (textView != null) {
                    ctb.F1(textView.getBackground(), p1, true);
                }
                LinearLayout linearLayout = this.b0;
                if (linearLayout != null) {
                    ctb.F1(linearLayout.getBackground(), p1, true);
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void p0(rh9 rh9Var, ix5 ix5Var) {
        if (!(rh9Var.getParent() instanceof FrameLayout)) {
            ix5Var.c0();
        } else {
            q0((FrameLayout) rh9Var.getParent(), rh9Var, true, ix5Var);
        }
    }

    public final void q0(FrameLayout frameLayout, View view, boolean z, ix5 ix5Var) {
        tqa simpleMenuOverlay = getSimpleMenuOverlay();
        t15 t15Var = this.W;
        if (t15Var == null) {
            t15Var = new t15(getBaseSimpleGlass(), this.V, this.resourceProvider, gl.M(6.0f));
            this.W = t15Var;
        }
        if (!t15Var.f(frameLayout, view, z, simpleMenuOverlay, ix5Var)) {
            ix5Var.c0();
        } else {
            simpleMenuOverlay.setOnClosed(new uc(ix5Var.F, (byte) 5));
        }
    }

    public final void r0() {
        String H;
        if (this.G == null) {
            return;
        }
        int size = this.e.b.size();
        rh9 rh9Var = this.G;
        if (size <= 1) {
            H = ve6.M0(2131749967, null);
        } else {
            H = ve6.H(',', "Gift2ResaleFilterCollections", size);
        }
        rh9Var.setValue(H);
    }

    public final void s0(boolean z) {
        float f;
        float f2;
        aw8 aw8Var = this.x;
        if (aw8Var == null || this.y == z) {
            return;
        }
        this.y = z;
        aw8Var.setVisibility(0);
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
        scaleX.scaleY(f3).setInterpolator(q53.h).setDuration(320L).setListener(new fh4((byte) 27, this, z)).start();
    }

    public final void t0() {
        int i;
        if (this.E == null) {
            return;
        }
        float f = this.R;
        float M = gl.M(47.0f) * f;
        this.E.setTranslationY((pg0.h(this.P) - gl.M(6.0f)) - M);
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
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar == null) {
            return;
        }
        int i = this.e.f;
        if (i <= 0) {
            H = ve6.M0(2131749946, null);
        } else {
            H = ve6.H(',', "Gift2ListingsCount", i);
        }
        kqaVar.setSubtitle(H);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 0) {
            this.s.setTranslationY((-gl.M(52.0f)) * f);
            yr4.d(this.r, f);
        }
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
            ArrayList arrayList2 = i2b.v(this.currentAccount, false).H;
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
                str2 = ve6.H(',', "Gift2ResaleCollectionsTitle", arrayList.size());
            }
            str = str2;
        }
        this.simpleActionBar.setTitle(str);
    }

    @Override
    public final void D(float f, int i) {
    }
}
