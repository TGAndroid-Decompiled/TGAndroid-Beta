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
public class ii9 extends e implements y94 {
    public static final ArrayList c0 = new ArrayList();
    public HorizontalScrollView E;
    public LinearLayout F;
    public rh9 G;
    public rh9 H;
    public rh9 I;
    public sqa J;
    public String K;
    public final wg9 L;
    public rh9 M;
    public rh9 N;
    public rl4 O;
    public int P;
    public int Q;
    public float R;
    public FrameLayout S;
    public ValueAnimator T;
    public float U;
    public zl0 V;
    public s15 W;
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
    public vhc f;
    public l44 h;
    public View n;
    public FrameLayout r;
    public FrameLayout s;
    public TextView w;
    public bw8 x;
    public boolean y;

    public ii9(long j, String str, long j2, atb atbVar) {
        super(null);
        this.a = new qm0(0, this, q53.h, 380L, false);
        this.L = new wg9(this, (byte) 0);
        this.U = 1.0f;
        boolean z = true;
        this.Y = true;
        this.b = j;
        this.d = str;
        this.c = j2;
        this.resourceProvider = atbVar;
        zh9 zh9Var = new zh9(this.currentAccount, j2, new xg9(this, (byte) 1));
        z = (j == 0 || j == dgc.h(zh9Var.a).e()) ? false : z;
        zh9Var.w = z;
        if (z) {
            zh9Var.j();
        }
        this.e = zh9Var;
        zh9Var.o(false);
    }

    public static void o0(vec vecVar) {
        vecVar.setVerticalFadingEdgeEnabled(true);
        vecVar.setFadingEdgeLength(gl.M(24.0f));
    }

    public final void Z(rh9 rh9Var, boolean z) {
        int M = gl.M(6.0f);
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        frameLayout.setPadding(M, M, M, M);
        int i = 0;
        ul0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(this.V);
        c.s(gl.M(20.0f));
        c.r(M);
        frameLayout.setBackground(c);
        frameLayout.addView(rh9Var, vxe.c(40.0f, -2));
        frameLayout.setOnClickListener(new is8(rh9Var, (byte) 8));
        g4f.a(frameLayout);
        LinearLayout linearLayout = this.F;
        if (!z) {
            i = -4;
        }
        linearLayout.addView(frameLayout, vxe.t(-2, -2, 16, 0, 0, i, 0));
    }

    public final ArrayList a0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        ArrayList arrayList3 = j2b.v(this.currentAccount, false).H;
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

    public final boolean b0() {
        int M0;
        zh9 zh9Var = this.e;
        if (!zh9Var.z && !zh9Var.A && (this.h.getLayoutManager() instanceof a86) && (M0 = ((a86) this.h.getLayoutManager()).M0()) != -1 && M0 >= zh9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void c0() {
        if (!this.Y) {
            return;
        }
        this.simpleActionBar.V(true, true);
    }

    @Override
    public final View createView(final Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 8));
        w0();
        v0();
        j2b.v(this.currentAccount, false).U();
        sqa a = this.simpleActionBar.F().a(0, 2131232506);
        this.J = a;
        a.setVisibility(8);
        sqa sqaVar = this.J;
        sqaVar.N();
        sqaVar.E0 = new b20(this, (byte) 20);
        this.J.setSearchFieldHint(ue6.M0(2131749945, null));
        FrameLayout wraVar = new wra(context, null);
        cub.h(etb.a7, getResourceProvider(), wraVar);
        this.fragmentView = wraVar;
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        l44 l44Var = new l44(this, new cn8(this, (byte) 9), new gh9(this), new af8(this, (byte) 19), (byte) 2);
        this.h = l44Var;
        l44Var.g3.r = false;
        l44Var.setSpanCount(3);
        this.h.j(new wt7(this, (byte) 12));
        wraVar.addView(this.h, vxe.e(-1, -1, 119));
        bw8 bw8Var = new bw8(context, new View.OnClickListener(this) {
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
                        ii9Var.j0();
                        return;
                    case 2:
                        ii9Var.c0();
                        return;
                    default:
                        ii9Var.d0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.x = bw8Var;
        this.y = false;
        bw8Var.setAlpha(0.0f);
        this.x.setScaleX(0.95f);
        this.x.setScaleY(0.95f);
        this.x.setVisibility(8);
        wraVar.addView(this.x, vxe.e(-1, -1, 119));
        zh9 zh9Var = this.e;
        if (zh9Var.e.isEmpty() && !zh9Var.z && zh9Var.A) {
            t0(true);
        }
        View view = new View(context);
        this.n = view;
        wraVar.addView(view, vxe.e(-1, 0, 48));
        baseSimpleGlass.j(wraVar, this.h, this.simpleActionBar, this.resourceProvider);
        wl0 wl0Var = baseSimpleGlass.c;
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        lh9 lh9Var = new lh9(this.currentAccount, this.resourceProvider, context);
        ul0 c = wl0Var.c(lh9Var, null, false);
        c.q(izd.l(this.resourceProvider));
        c.s(gl.M(23.0f));
        c.r(gl.M(6.0f));
        lh9Var.setBackground(c);
        g4f.a(lh9Var);
        lh9Var.setOnClickListener(new f29(this, lh9Var, (byte) 4));
        lh9Var.setOnWidthChanged(new xg9(this, (byte) 0));
        this.simpleActionBar.addView(lh9Var, vxe.e(-2, 58, 5));
        this.simpleActionBar.setSearchCloseAnchor(lh9Var);
        this.V = izd.l(this.resourceProvider);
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
        wraVar.addView(this.E, vxe.e(-1, 52, 55));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(gl.M(4.0f), 0, gl.M(15.0f), 0);
        linearLayout2.setOrientation(0);
        final qh2 qh2Var = new qh2(24, this.resourceProvider, context);
        this.X = qh2Var;
        qh2Var.b(etb.h7, etb.j7, etb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(zh9Var.m(), false);
        qh2Var.setDrawBackgroundAsArc(10);
        qh2Var.setTranslationX(gl.M(4.0f));
        qh2Var.setScaleX(0.8f);
        qh2Var.setScaleY(0.8f);
        linearLayout2.addView(qh2Var, vxe.r(26, 26, 16));
        TextView textView = new TextView(context);
        int i = etb.G6;
        cub.X(textView, i, this.resourceProvider);
        et2.q(14.0f, 1, 2131749391, textView, null);
        linearLayout2.addView(textView, vxe.t(-2, -2, 16, 9, 0, 0, 0));
        int M = gl.M(20.0f);
        int i2 = etb.Fi;
        int p1 = etb.p1(0.1f, getThemedColor(i2));
        linearLayout2.setBackground(etb.i0(M, M, M, M, 0, p1, p1));
        this.b0 = linearLayout2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        View view3 = this.s;
        ul0 c2 = wl0Var.c(view3, null, false);
        c2.q(izd.l(this.resourceProvider));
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
                            hx5 K = hx5.K(ii9Var, ii9Var.H);
                            K.b(2131231897, ue6.M0(2131745856, null), new wg9(ii9Var, (byte) 1), false);
                            K.b(2131231895, ue6.M0(2131745860, null), new wg9(ii9Var, (byte) 2), false);
                            K.b(2131231896, ue6.M0(2131745858, null), new wg9(ii9Var, (byte) 3), false);
                            boolean h = zh9Var3.h();
                            boolean g = zh9Var3.g();
                            int i3 = (zh9Var3.f() ? 1 : 0) + (g ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final eu8 eu8Var = new eu8(ii9Var, K, qh2Var, a8VarArr, (byte) 11);
                            if (i3 > 1 && zh9Var3.h()) {
                                boolean z = zh9Var3.t;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        eu8 eu8Var2 = eu8Var;
                                        ii9 ii9Var2 = ii9Var;
                                        switch (b) {
                                            case 0:
                                                zh9 zh9Var4 = ii9Var2.e;
                                                zh9Var4.r(zh9Var4.s, !zh9Var4.t, zh9Var4.u);
                                                eu8Var2.run();
                                                return;
                                            case 1:
                                                zh9 zh9Var5 = ii9Var2.e;
                                                zh9Var5.r(!zh9Var5.s, zh9Var5.t, zh9Var5.u);
                                                eu8Var2.run();
                                                return;
                                            default:
                                                zh9 zh9Var6 = ii9Var2.e;
                                                zh9Var6.r(zh9Var6.s, zh9Var6.t, !zh9Var6.u);
                                                eu8Var2.run();
                                                return;
                                        }
                                    }
                                }, ue6.M0(2131749393, null), z);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && zh9Var3.g()) {
                                boolean z2 = zh9Var3.s;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        eu8 eu8Var2 = eu8Var;
                                        ii9 ii9Var2 = ii9Var;
                                        switch (b) {
                                            case 0:
                                                zh9 zh9Var4 = ii9Var2.e;
                                                zh9Var4.r(zh9Var4.s, !zh9Var4.t, zh9Var4.u);
                                                eu8Var2.run();
                                                return;
                                            case 1:
                                                zh9 zh9Var5 = ii9Var2.e;
                                                zh9Var5.r(!zh9Var5.s, zh9Var5.t, zh9Var5.u);
                                                eu8Var2.run();
                                                return;
                                            default:
                                                zh9 zh9Var6 = ii9Var2.e;
                                                zh9Var6.r(zh9Var6.s, zh9Var6.t, !zh9Var6.u);
                                                eu8Var2.run();
                                                return;
                                        }
                                    }
                                }, ue6.M0(2131749395, null), z2);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && zh9Var3.f()) {
                                boolean z3 = zh9Var3.u;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        eu8 eu8Var2 = eu8Var;
                                        ii9 ii9Var2 = ii9Var;
                                        switch (b) {
                                            case 0:
                                                zh9 zh9Var4 = ii9Var2.e;
                                                zh9Var4.r(zh9Var4.s, !zh9Var4.t, zh9Var4.u);
                                                eu8Var2.run();
                                                return;
                                            case 1:
                                                zh9 zh9Var5 = ii9Var2.e;
                                                zh9Var5.r(!zh9Var5.s, zh9Var5.t, zh9Var5.u);
                                                eu8Var2.run();
                                                return;
                                            default:
                                                zh9 zh9Var6 = ii9Var2.e;
                                                zh9Var6.r(zh9Var6.s, zh9Var6.t, !zh9Var6.u);
                                                eu8Var2.run();
                                                return;
                                        }
                                    }
                                }, ue6.M0(2131749392, null), z3);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, gl.M(-8.0f));
                            ii9Var.q0(ii9Var.H, K);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(linearLayout2, vxe.c(-1.0f, -2));
        g4f.b(this.s, 0.04f, 1.5f);
        wraVar.addView(this.s, vxe.e(-2, 56, 81));
        if (!zh9Var.g() || (!zh9Var.h() && !zh9Var.f())) {
            this.s.setVisibility(8);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        View view4 = this.r;
        ul0 c3 = wl0Var.c(view4, null, false);
        c3.q(izd.l(this.resourceProvider));
        c3.r(gl.M(8.0f));
        c3.s(gl.M(22.0f));
        view4.setBackground(c3);
        wraVar.addView(this.r, vxe.e(-2, 60, 81));
        this.w = new TextView(context);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        spannableStringBuilder.setSpan(new zn2(2131232103, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ue6.M0(2131749954, null));
        this.w.setText(spannableStringBuilder);
        cub.X(this.w, i2, getResourceProvider());
        this.w.setTypeface(gl.o());
        this.w.setPadding(gl.M(20.0f), 0, gl.M(20.0f), 0);
        TextView textView2 = this.w;
        int M2 = gl.M(22.0f);
        int p12 = etb.p1(0.1f, getThemedColor(i2));
        textView2.setBackground(etb.i0(M2, M2, M2, M2, 0, p12, p12));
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
                        ii9Var.j0();
                        return;
                    case 2:
                        ii9Var.c0();
                        return;
                    default:
                        ii9Var.d0();
                        return;
                }
            }
        });
        this.r.addView(this.w, vxe.c(-1.0f, -2));
        this.r.setVisibility(8);
        g4f.b(this.r, 0.05f, 1.5f);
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
        imageView.setImageResource(2131232506);
        cub.s(imageView, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        frameLayout3.addView(imageView, vxe.c(40.0f, 40));
        frameLayout3.setContentDescription(ue6.M0(2131745554, null));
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
                        ii9Var.j0();
                        return;
                    case 2:
                        ii9Var.c0();
                        return;
                    default:
                        ii9Var.d0();
                        return;
                }
            }
        });
        g4f.a(frameLayout3);
        this.F.addView(frameLayout3, vxe.t(-2, -2, 16, 0, 0, -4, 0));
        this.S = frameLayout3;
        rh9 rh9Var = new rh9(this.resourceProvider, context, true);
        this.G = rh9Var;
        Z(rh9Var, false);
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
                        ii9Var.j0();
                        return;
                    case 2:
                        ii9Var.c0();
                        return;
                    default:
                        ii9Var.d0();
                        return;
                }
            }
        });
        s0();
        rh9 rh9Var2 = new rh9(this.resourceProvider, context, true);
        this.H = rh9Var2;
        rh9Var2.setSorting(zh9Var.q);
        Z(this.H, false);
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
                            hx5 K = hx5.K(ii9Var, ii9Var.H);
                            K.b(2131231897, ue6.M0(2131745856, null), new wg9(ii9Var, (byte) 1), false);
                            K.b(2131231895, ue6.M0(2131745860, null), new wg9(ii9Var, (byte) 2), false);
                            K.b(2131231896, ue6.M0(2131745858, null), new wg9(ii9Var, (byte) 3), false);
                            boolean h = zh9Var3.h();
                            boolean g = zh9Var3.g();
                            int i3 = (zh9Var3.f() ? 1 : 0) + (g ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final eu8 eu8Var = new eu8(ii9Var, K, qh2Var, a8VarArr, (byte) 11);
                            if (i3 > 1 && zh9Var3.h()) {
                                boolean z = zh9Var3.t;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        eu8 eu8Var2 = eu8Var;
                                        ii9 ii9Var2 = ii9Var;
                                        switch (b) {
                                            case 0:
                                                zh9 zh9Var4 = ii9Var2.e;
                                                zh9Var4.r(zh9Var4.s, !zh9Var4.t, zh9Var4.u);
                                                eu8Var2.run();
                                                return;
                                            case 1:
                                                zh9 zh9Var5 = ii9Var2.e;
                                                zh9Var5.r(!zh9Var5.s, zh9Var5.t, zh9Var5.u);
                                                eu8Var2.run();
                                                return;
                                            default:
                                                zh9 zh9Var6 = ii9Var2.e;
                                                zh9Var6.r(zh9Var6.s, zh9Var6.t, !zh9Var6.u);
                                                eu8Var2.run();
                                                return;
                                        }
                                    }
                                }, ue6.M0(2131749393, null), z);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && zh9Var3.g()) {
                                boolean z2 = zh9Var3.s;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        eu8 eu8Var2 = eu8Var;
                                        ii9 ii9Var2 = ii9Var;
                                        switch (b) {
                                            case 0:
                                                zh9 zh9Var4 = ii9Var2.e;
                                                zh9Var4.r(zh9Var4.s, !zh9Var4.t, zh9Var4.u);
                                                eu8Var2.run();
                                                return;
                                            case 1:
                                                zh9 zh9Var5 = ii9Var2.e;
                                                zh9Var5.r(!zh9Var5.s, zh9Var5.t, zh9Var5.u);
                                                eu8Var2.run();
                                                return;
                                            default:
                                                zh9 zh9Var6 = ii9Var2.e;
                                                zh9Var6.r(zh9Var6.s, zh9Var6.t, !zh9Var6.u);
                                                eu8Var2.run();
                                                return;
                                        }
                                    }
                                }, ue6.M0(2131749395, null), z2);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && zh9Var3.f()) {
                                boolean z3 = zh9Var3.u;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        eu8 eu8Var2 = eu8Var;
                                        ii9 ii9Var2 = ii9Var;
                                        switch (b) {
                                            case 0:
                                                zh9 zh9Var4 = ii9Var2.e;
                                                zh9Var4.r(zh9Var4.s, !zh9Var4.t, zh9Var4.u);
                                                eu8Var2.run();
                                                return;
                                            case 1:
                                                zh9 zh9Var5 = ii9Var2.e;
                                                zh9Var5.r(!zh9Var5.s, zh9Var5.t, zh9Var5.u);
                                                eu8Var2.run();
                                                return;
                                            default:
                                                zh9 zh9Var6 = ii9Var2.e;
                                                zh9Var6.r(zh9Var6.s, zh9Var6.t, !zh9Var6.u);
                                                eu8Var2.run();
                                                return;
                                        }
                                    }
                                }, ue6.M0(2131749392, null), z3);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, gl.M(-8.0f));
                            ii9Var.q0(ii9Var.H, K);
                            return;
                        }
                        return;
                }
            }
        });
        rh9 rh9Var3 = new rh9(this.resourceProvider, context, true);
        this.I = rh9Var3;
        rh9Var3.setValue(ue6.M0(2131750340, null));
        Z(this.I, false);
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
                        ii9Var.e0(context2);
                        return;
                    case 1:
                        ii9Var.f0(context2);
                        return;
                    default:
                        ii9Var.h0(context2);
                        return;
                }
            }
        });
        rh9 rh9Var4 = new rh9(this.resourceProvider, context, true);
        this.M = rh9Var4;
        rh9Var4.setValue(ue6.M0(2131750341, null));
        Z(this.M, false);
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
                        ii9Var.e0(context2);
                        return;
                    case 1:
                        ii9Var.f0(context2);
                        return;
                    default:
                        ii9Var.h0(context2);
                        return;
                }
            }
        });
        rh9 rh9Var5 = new rh9(this.resourceProvider, context, true);
        this.N = rh9Var5;
        rh9Var5.setValue(ue6.M0(2131750333, null));
        Z(this.N, true);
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
                        ii9Var.e0(context2);
                        return;
                    case 1:
                        ii9Var.f0(context2);
                        return;
                    default:
                        ii9Var.h0(context2);
                        return;
                }
            }
        });
        rl4 rl4Var = new rl4(getParentActivity());
        this.O = rl4Var;
        wraVar.addView(rl4Var, vxe.c(-1.0f, -1));
        n0(false, false);
        return wraVar;
    }

    public final void d0() {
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

    public final void e0(Context context) {
        if (this.Y) {
            zh9 zh9Var = this.e;
            if (zh9Var.g.isEmpty()) {
                return;
            }
            hx5 hx5Var = new hx5(this, this.I, false, false);
            hx5Var.t = false;
            hx5Var.j0 = true;
            hx5Var.d0(0.0f, gl.M(-8.0f));
            hx5Var.c0 = true;
            hx5Var.p = new jo1(hx5Var, (byte) 4);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(zh9Var.g);
            Collections.sort(arrayList, new ah9(this, (byte) 1));
            l44 l44Var = new l44(this, new bh9(this, strArr, arrayList, (byte) 1), new ch9(this, r13, (byte) 1), null, (byte) 3);
            l44Var.g3.r = false;
            vec[] vecVarArr = {l44Var};
            o0(l44Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232757);
            cub.s(imageView, etb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, vxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            fv3 fv3Var = new fv3(context, this.resourceProvider);
            fv3Var.setTextSize(1, 16.0f);
            fv3Var.setInputType(573441);
            fv3Var.setRawInputType(573441);
            cub.D(fv3Var, etb.A6, this.resourceProvider);
            cub.l(fv3Var, 30, etb.G6, this.resourceProvider);
            fv3Var.setCursorSize(gl.M(19.0f));
            fv3Var.setCursorWidth(1.5f);
            fv3Var.setHint(ue6.M0(2131749948, null));
            cub.X(fv3Var, etb.E8, this.resourceProvider);
            fv3Var.setBackground(null);
            frameLayout.addView(fv3Var, vxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 13));
            if (arrayList.size() > 8) {
                hx5Var.r(frameLayout, vxe.o(-1, 44));
                hx5Var.k();
            }
            if (!zh9Var.k.isEmpty()) {
                hx5Var.b(2131232365, ue6.M0(2131745388, null), new dh9(this, vecVarArr, hx5Var, (byte) 1), false);
            }
            hx5Var.q(l44Var);
            q0(this.I, hx5Var);
        }
    }

    public final void f0(Context context) {
        if (this.Y) {
            zh9 zh9Var = this.e;
            if (zh9Var.h.isEmpty()) {
                return;
            }
            hx5 hx5Var = new hx5(this, this.M, false, false);
            hx5Var.t = false;
            hx5Var.j0 = true;
            hx5Var.d0(0.0f, gl.M(-8.0f));
            hx5Var.c0 = true;
            hx5Var.p = new jo1(hx5Var, (byte) 3);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(zh9Var.h);
            Collections.sort(arrayList, new ah9(this, (byte) 0));
            l44 l44Var = new l44(this, new bh9(this, strArr, arrayList, (byte) 0), new ch9(this, r13, (byte) 0), null, (byte) 4);
            l44Var.g3.r = false;
            vec[] vecVarArr = {l44Var};
            o0(l44Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232757);
            cub.s(imageView, etb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, vxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            fv3 fv3Var = new fv3(context, this.resourceProvider);
            fv3Var.setTextSize(1, 16.0f);
            fv3Var.setInputType(573441);
            fv3Var.setRawInputType(573441);
            cub.D(fv3Var, etb.A6, this.resourceProvider);
            cub.l(fv3Var, 30, etb.G6, this.resourceProvider);
            fv3Var.setCursorSize(gl.M(19.0f));
            fv3Var.setCursorWidth(1.5f);
            fv3Var.setHint(ue6.M0(2131749948, null));
            cub.X(fv3Var, etb.E8, this.resourceProvider);
            fv3Var.setBackground(null);
            frameLayout.addView(fv3Var, vxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 14));
            if (arrayList.size() > 8) {
                hx5Var.r(frameLayout, vxe.o(-1, 44));
                hx5Var.k();
            }
            if (!zh9Var.l.isEmpty()) {
                hx5Var.b(2131232365, ue6.M0(2131745388, null), new dh9(this, vecVarArr, hx5Var, (byte) 0), false);
            }
            hx5Var.q(l44Var);
            q0(this.M, hx5Var);
        }
    }

    public final void g0(lh9 lh9Var) {
        if (this.simpleActionBar.N) {
            return;
        }
        hx5 K = hx5.K(this, lh9Var);
        lh9Var.b(K, new xg9(this, (byte) 2), new la8(this, lh9Var, K, (byte) 23));
    }

    public final void h0(Context context) {
        if (this.Y) {
            zh9 zh9Var = this.e;
            if (zh9Var.i.isEmpty()) {
                return;
            }
            hx5 hx5Var = new hx5(this, this.N, false, false);
            hx5Var.t = false;
            hx5Var.j0 = true;
            hx5Var.d0(0.0f, gl.M(-8.0f));
            hx5Var.c0 = true;
            hx5Var.p = new jo1(hx5Var, (byte) 6);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(zh9Var.i);
            Collections.sort(arrayList, new ah9(this, (byte) 2));
            l44 l44Var = new l44(this, new bh9(this, strArr, arrayList, (byte) 3), new ch9(this, r14, (byte) 3), null, (byte) 5);
            l44Var.g3.r = false;
            vec[] vecVarArr = {l44Var};
            o0(l44Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232757);
            cub.s(imageView, etb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, vxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            fv3 fv3Var = new fv3(context, this.resourceProvider);
            fv3Var.setTextSize(1, 16.0f);
            fv3Var.setInputType(573441);
            fv3Var.setRawInputType(573441);
            cub.D(fv3Var, etb.A6, this.resourceProvider);
            cub.l(fv3Var, 30, etb.G6, this.resourceProvider);
            fv3Var.setCursorSize(gl.M(19.0f));
            fv3Var.setCursorWidth(1.5f);
            fv3Var.setHint(ue6.M0(2131749948, null));
            cub.X(fv3Var, etb.E8, this.resourceProvider);
            fv3Var.setBackground(null);
            frameLayout.addView(fv3Var, vxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 11));
            if (arrayList.size() > 8) {
                hx5Var.r(frameLayout, vxe.o(-1, 44));
                hx5Var.k();
            }
            if (!zh9Var.m.isEmpty()) {
                hx5Var.b(2131232365, ue6.M0(2131745388, null), new dh9(this, vecVarArr, hx5Var, (byte) 2), false);
            }
            hx5Var.q(l44Var);
            q0(this.N, hx5Var);
        }
    }

    public final void i0(Integer num) {
        this.simpleActionBar.setTitleMinSideInset(gl.M(6.0f) + num.intValue());
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().H0) && yn2.h(getThemedColor(etb.a7)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.Y) {
            ArrayList a0 = a0();
            if (a0.size() <= 1 && this.e.b.size() <= 1) {
                return;
            }
            Activity parentActivity = getParentActivity();
            hx5 hx5Var = new hx5(this, this.G, false, false);
            hx5Var.t = false;
            hx5Var.j0 = true;
            hx5Var.d0(0.0f, gl.M(-8.0f));
            hx5Var.c0 = true;
            hx5Var.p = new jo1(hx5Var, (byte) 5);
            String[] strArr = {""};
            l44 l44Var = new l44(this, new bh9(this, strArr, a0, (byte) 2), new ch9(this, r12, (byte) 2), null, (byte) 1);
            l44Var.g3.r = false;
            vec[] vecVarArr = {l44Var};
            o0(l44Var);
            if (a0.size() > 8) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(2131232757);
                cub.s(imageView, etb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
                frameLayout.addView(imageView, vxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                fv3 fv3Var = new fv3(parentActivity, this.resourceProvider);
                fv3Var.setTextSize(1, 16.0f);
                fv3Var.setInputType(573441);
                fv3Var.setRawInputType(573441);
                cub.D(fv3Var, etb.A6, this.resourceProvider);
                cub.l(fv3Var, 30, etb.G6, this.resourceProvider);
                fv3Var.setCursorSize(gl.M(19.0f));
                fv3Var.setCursorWidth(1.5f);
                fv3Var.setHint(ue6.M0(2131749948, null));
                cub.X(fv3Var, etb.E8, this.resourceProvider);
                fv3Var.setBackground(null);
                frameLayout.addView(fv3Var, vxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 12));
                hx5Var.r(frameLayout, vxe.o(-1, 44));
                hx5Var.k();
            }
            hx5Var.q(l44Var);
            q0(this.G, hx5Var);
        }
    }

    public final void k0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == dgc.h(this.currentAccount).e()) {
            this.e.q(tL_starGiftUnique);
            if (j == dgc.h(this.currentAccount).e()) {
                p31 b0 = p31.b0(this);
                TLRPC.Document document = tL_starGiftUnique.getDocument();
                String M0 = ue6.M0(2131752860, null);
                StringBuilder sb = new StringBuilder();
                sb.append(tL_starGiftUnique.title);
                sb.append(" #");
                h31 O = b0.O(document, M0, ue6.a0(null, null, 2131752861, rw6.m(tL_starGiftUnique.num, ',', sb)));
                O.s = false;
                O.j();
            } else {
                h31 O2 = p31.b0(this).O(tL_starGiftUnique.getDocument(), ue6.M0(2131752858, null), ue6.a0(null, null, 2131752859, bh3.r(this.currentAccount, j)));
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
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).b) {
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
        vhc vhcVar = this.f;
        if (vhcVar != null) {
            vhcVar.a(Boolean.valueOf(z));
        }
    }

    public final void l0(vec[] vecVarArr, hdc hdcVar, View view) {
        Object obj = hdcVar.H;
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
                    p31.b0(this).Q(2131623982, 36, ue6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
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
            w0();
            s0();
            vec vecVar = vecVarArr[0];
            if (vecVar != null) {
                vecVar.g3.O(true);
            }
        }
    }

    public final void m0(hdc hdcVar) {
        Object obj = hdcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            xza xzaVar = new xza(getParentActivity(), this.currentAccount, this.b, this.resourceProvider, null);
            xzaVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.e);
            xzaVar.I2 = new gh9(this);
            showDialog(xzaVar);
        }
    }

    public final void n0(boolean z, boolean z2) {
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
        u0();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar != null && lqaVar.getOccupyStatusBar()) {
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
        u0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int p1 = etb.p1(0.1f, getThemedColor(etb.Fi));
            if (p1 != this.a0) {
                this.a0 = p1;
                TextView textView = this.w;
                if (textView != null) {
                    etb.F1(textView.getBackground(), p1, true);
                }
                LinearLayout linearLayout = this.b0;
                if (linearLayout != null) {
                    etb.F1(linearLayout.getBackground(), p1, true);
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void p0(boolean z) {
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

    public final void q0(rh9 rh9Var, hx5 hx5Var) {
        if (!(rh9Var.getParent() instanceof FrameLayout)) {
            hx5Var.c0();
        } else {
            r0((FrameLayout) rh9Var.getParent(), rh9Var, true, hx5Var);
        }
    }

    public final void r0(FrameLayout frameLayout, View view, boolean z, hx5 hx5Var) {
        uqa simpleMenuOverlay = getSimpleMenuOverlay();
        s15 s15Var = this.W;
        if (s15Var == null) {
            s15Var = new s15(getBaseSimpleGlass(), this.V, this.resourceProvider, gl.M(6.0f));
            this.W = s15Var;
        }
        if (!s15Var.f(frameLayout, view, z, simpleMenuOverlay, hx5Var)) {
            hx5Var.c0();
        } else {
            simpleMenuOverlay.setOnClosed(new uc(hx5Var.F, (byte) 5));
        }
    }

    public final void s0() {
        String H;
        if (this.G == null) {
            return;
        }
        int size = this.e.b.size();
        rh9 rh9Var = this.G;
        if (size <= 1) {
            H = ue6.M0(2131749967, null);
        } else {
            H = ue6.H(',', "Gift2ResaleFilterCollections", size);
        }
        rh9Var.setValue(H);
    }

    public final void t0(boolean z) {
        float f;
        float f2;
        bw8 bw8Var = this.x;
        if (bw8Var == null || this.y == z) {
            return;
        }
        this.y = z;
        bw8Var.setVisibility(0);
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
        scaleX.scaleY(f3).setInterpolator(q53.h).setDuration(320L).setListener(new eh4((byte) 27, this, z)).start();
    }

    public final void u0() {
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

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            this.s.setTranslationY((-gl.M(52.0f)) * f);
            xr4.d(this.r, f);
        }
    }

    public final void v0() {
        String H;
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar == null) {
            return;
        }
        int i = this.e.f;
        if (i <= 0) {
            H = ue6.M0(2131749946, null);
        } else {
            H = ue6.H(',', "Gift2ListingsCount", i);
        }
        lqaVar.setSubtitle(H);
    }

    public final void w0() {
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
            ArrayList arrayList2 = j2b.v(this.currentAccount, false).H;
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
                str2 = ue6.H(',', "Gift2ResaleCollectionsTitle", arrayList.size());
            }
            str = str2;
        }
        this.simpleActionBar.setTitle(str);
    }

    @Override
    public final void D(float f, int i) {
    }
}
