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
public class hg9 extends e implements v94 {
    public static final ArrayList c0 = new ArrayList();
    public HorizontalScrollView E;
    public LinearLayout F;
    public qf9 G;
    public qf9 H;
    public qf9 I;
    public moa J;
    public String K;
    public final ve9 L;
    public qf9 M;
    public qf9 N;
    public xk4 O;
    public int P;
    public int Q;
    public float R;
    public FrameLayout S;
    public ValueAnimator T;
    public float U;
    public om0 V;
    public x05 W;
    public vh2 X;
    public boolean Y;
    public ValueAnimator Z;
    public final fn0 a;
    public int a0;
    public final long b;
    public LinearLayout b0;
    public final long c;
    public final String d;
    public final yf9 e;
    public rfc f;
    public i44 h;
    public View n;
    public FrameLayout r;
    public FrameLayout s;
    public TextView w;
    public xt8 x;
    public boolean y;

    public hg9(long j, String str, long j2, wqb wqbVar) {
        super(null);
        this.a = new fn0(0, this, r53.h, 380L, false);
        this.L = new ve9(this, (byte) 0);
        this.U = 1.0f;
        boolean z = true;
        this.Y = true;
        this.b = j;
        this.d = str;
        this.c = j2;
        this.resourceProvider = wqbVar;
        yf9 yf9Var = new yf9(this.currentAccount, j2, new we9(this, (byte) 1));
        z = (j == 0 || j == aec.h(yf9Var.a).e()) ? false : z;
        yf9Var.w = z;
        if (z) {
            yf9Var.j();
        }
        this.e = yf9Var;
        yf9Var.o(false);
    }

    public static void o0(scc sccVar) {
        sccVar.setVerticalFadingEdgeEnabled(true);
        sccVar.setFadingEdgeLength(hm.L(24.0f));
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 0) {
            this.s.setTranslationY((-hm.L(52.0f)) * f);
            br4.d(this.r, f);
        }
    }

    public final void Z(qf9 qf9Var, boolean z) {
        int L = hm.L(6.0f);
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        frameLayout.setPadding(L, L, L, L);
        int i = 0;
        jm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(this.V);
        c.s(hm.L(20.0f));
        c.r(L);
        frameLayout.setBackground(c);
        frameLayout.addView(qf9Var, dve.c(40.0f, -2));
        frameLayout.setOnClickListener(new uo8(qf9Var, (byte) 10));
        s1f.a(frameLayout);
        LinearLayout linearLayout = this.F;
        if (!z) {
            i = -4;
        }
        linearLayout.addView(frameLayout, dve.t(-2, -2, 16, 0, 0, i, 0));
    }

    public final ArrayList a0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        ArrayList arrayList3 = e0b.v(this.currentAccount, false).H;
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
        yf9 yf9Var = this.e;
        if (!yf9Var.z && !yf9Var.A && (this.h.getLayoutManager() instanceof v66) && (M0 = ((v66) this.h.getLayoutManager()).M0()) != -1 && M0 >= yf9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void c0() {
        if (!this.Y) {
            return;
        }
        this.simpleActionBar.G(true, true);
    }

    @Override
    public final View createView(final Context context) {
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 9));
        w0();
        v0();
        e0b.v(this.currentAccount, false).U();
        moa a = this.simpleActionBar.v().a(0, 2131232503);
        this.J = a;
        a.setVisibility(8);
        moa moaVar = this.J;
        moaVar.N();
        moaVar.C0 = new q20(this, (byte) 20);
        this.J.setSearchFieldHint(nd6.M0(2131749921, null));
        FrameLayout rpaVar = new rpa(context, null);
        asb.h(brb.a7, getResourceProvider(), rpaVar);
        this.fragmentView = rpaVar;
        fh0 baseSimpleGlass = getBaseSimpleGlass();
        i44 i44Var = new i44(this, new tl8(this, (byte) 8), new ff9(this), new vr8(this, (byte) 14), (byte) 2);
        this.h = i44Var;
        i44Var.g3.r = false;
        i44Var.setSpanCount(3);
        this.h.j(new ur7(this, (byte) 12));
        rpaVar.addView(this.h, dve.e(-1, -1, 119));
        xt8 xt8Var = new xt8(context, new View.OnClickListener(this) {
            public final hg9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hg9 hg9Var = this.b;
                switch (b) {
                    case 0:
                        yf9 yf9Var = hg9Var.e;
                        yf9Var.l.clear();
                        yf9Var.k.clear();
                        yf9Var.m.clear();
                        yf9Var.p();
                        return;
                    case 1:
                        hg9Var.j0();
                        return;
                    case 2:
                        hg9Var.c0();
                        return;
                    default:
                        hg9Var.d0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.x = xt8Var;
        this.y = false;
        xt8Var.setAlpha(0.0f);
        this.x.setScaleX(0.95f);
        this.x.setScaleY(0.95f);
        this.x.setVisibility(8);
        rpaVar.addView(this.x, dve.e(-1, -1, 119));
        yf9 yf9Var = this.e;
        if (yf9Var.e.isEmpty() && !yf9Var.z && yf9Var.A) {
            t0(true);
        }
        View view = new View(context);
        this.n = view;
        rpaVar.addView(view, dve.e(-1, 0, 48));
        baseSimpleGlass.h(rpaVar, this.h, this.simpleActionBar, this.resourceProvider);
        lm0 lm0Var = baseSimpleGlass.c;
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.a(view2));
        this.simpleActionBar.setBackground(null);
        kf9 kf9Var = new kf9(this.currentAccount, this.resourceProvider, context);
        jm0 c = lm0Var.c(kf9Var, null, false);
        c.q(swd.l(this.resourceProvider));
        c.s(hm.L(23.0f));
        c.r(hm.L(6.0f));
        kf9Var.setBackground(c);
        s1f.a(kf9Var);
        kf9Var.setOnClickListener(new y09(this, kf9Var, (byte) 3));
        kf9Var.setOnWidthChanged(new we9(this, (byte) 0));
        this.simpleActionBar.addView(kf9Var, dve.e(-2, 58, 5));
        this.simpleActionBar.setSearchCloseAnchor(kf9Var);
        this.V = swd.l(this.resourceProvider);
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
        rpaVar.addView(this.E, dve.e(-1, 52, 55));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(hm.L(4.0f), 0, hm.L(15.0f), 0);
        linearLayout2.setOrientation(0);
        final vh2 vh2Var = new vh2(24, this.resourceProvider, context);
        this.X = vh2Var;
        vh2Var.b(brb.h7, brb.j7, brb.k7);
        vh2Var.setDrawUnchecked(true);
        vh2Var.a(yf9Var.m(), false);
        vh2Var.setDrawBackgroundAsArc(10);
        vh2Var.setTranslationX(hm.L(4.0f));
        vh2Var.setScaleX(0.8f);
        vh2Var.setScaleY(0.8f);
        linearLayout2.addView(vh2Var, dve.r(26, 26, 16));
        TextView textView = new TextView(context);
        int i = brb.G6;
        asb.X(textView, i, this.resourceProvider);
        ht2.r(14.0f, 1, 2131749367, textView, null);
        linearLayout2.addView(textView, dve.t(-2, -2, 16, 9, 0, 0, 0));
        int L = hm.L(20.0f);
        int i2 = brb.Fi;
        int p1 = brb.p1(0.1f, getThemedColor(i2));
        linearLayout2.setBackground(brb.i0(L, L, L, L, 0, p1, p1));
        this.b0 = linearLayout2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        View view3 = this.s;
        jm0 c2 = lm0Var.c(view3, null, false);
        c2.q(swd.l(this.resourceProvider));
        c2.r(hm.L(8.0f));
        c2.s(hm.L(20.0f));
        view3.setBackground(c2);
        this.s.setOnClickListener(new View.OnClickListener(this) {
            public final hg9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                switch (r3) {
                    case 0:
                        yf9 yf9Var2 = this.b.e;
                        if (yf9Var2 != null) {
                            if (yf9Var2.m()) {
                                yf9Var2.r(true, true, true);
                            } else {
                                yf9Var2.r(true, false, false);
                            }
                            vh2Var.a(yf9Var2.m(), true);
                            return;
                        }
                        return;
                    default:
                        final hg9 hg9Var = this.b;
                        yf9 yf9Var3 = hg9Var.e;
                        if (hg9Var.Y) {
                            bw5 I = bw5.I(hg9Var, hg9Var.H);
                            I.b(2131231895, nd6.M0(2131745834, null), new ve9(hg9Var, (byte) 1), false);
                            I.b(2131231893, nd6.M0(2131745838, null), new ve9(hg9Var, (byte) 2), false);
                            I.b(2131231894, nd6.M0(2131745836, null), new ve9(hg9Var, (byte) 3), false);
                            boolean h = yf9Var3.h();
                            boolean g = yf9Var3.g();
                            int i3 = (yf9Var3.f() ? 1 : 0) + (g ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                I.j();
                            }
                            a8[] a8VarArr = new a8[4];
                            final as8 as8Var = new as8(hg9Var, I, vh2Var, a8VarArr, (byte) 10);
                            if (i3 > 1 && yf9Var3.h()) {
                                boolean z = yf9Var3.t;
                                I.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        as8 as8Var2 = as8Var;
                                        hg9 hg9Var2 = hg9Var;
                                        switch (b) {
                                            case 0:
                                                yf9 yf9Var4 = hg9Var2.e;
                                                yf9Var4.r(yf9Var4.s, !yf9Var4.t, yf9Var4.u);
                                                as8Var2.run();
                                                return;
                                            case 1:
                                                yf9 yf9Var5 = hg9Var2.e;
                                                yf9Var5.r(!yf9Var5.s, yf9Var5.t, yf9Var5.u);
                                                as8Var2.run();
                                                return;
                                            default:
                                                yf9 yf9Var6 = hg9Var2.e;
                                                yf9Var6.r(yf9Var6.s, yf9Var6.t, !yf9Var6.u);
                                                as8Var2.run();
                                                return;
                                        }
                                    }
                                }, nd6.M0(2131749369, null), z);
                                a8VarArr[2] = I.z();
                            }
                            if (i3 > 1 && yf9Var3.g()) {
                                boolean z2 = yf9Var3.s;
                                I.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        as8 as8Var2 = as8Var;
                                        hg9 hg9Var2 = hg9Var;
                                        switch (b) {
                                            case 0:
                                                yf9 yf9Var4 = hg9Var2.e;
                                                yf9Var4.r(yf9Var4.s, !yf9Var4.t, yf9Var4.u);
                                                as8Var2.run();
                                                return;
                                            case 1:
                                                yf9 yf9Var5 = hg9Var2.e;
                                                yf9Var5.r(!yf9Var5.s, yf9Var5.t, yf9Var5.u);
                                                as8Var2.run();
                                                return;
                                            default:
                                                yf9 yf9Var6 = hg9Var2.e;
                                                yf9Var6.r(yf9Var6.s, yf9Var6.t, !yf9Var6.u);
                                                as8Var2.run();
                                                return;
                                        }
                                    }
                                }, nd6.M0(2131749371, null), z2);
                                a8VarArr[1] = I.z();
                            }
                            if (i3 > 1 && yf9Var3.f()) {
                                boolean z3 = yf9Var3.u;
                                I.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        as8 as8Var2 = as8Var;
                                        hg9 hg9Var2 = hg9Var;
                                        switch (b) {
                                            case 0:
                                                yf9 yf9Var4 = hg9Var2.e;
                                                yf9Var4.r(yf9Var4.s, !yf9Var4.t, yf9Var4.u);
                                                as8Var2.run();
                                                return;
                                            case 1:
                                                yf9 yf9Var5 = hg9Var2.e;
                                                yf9Var5.r(!yf9Var5.s, yf9Var5.t, yf9Var5.u);
                                                as8Var2.run();
                                                return;
                                            default:
                                                yf9 yf9Var6 = hg9Var2.e;
                                                yf9Var6.r(yf9Var6.s, yf9Var6.t, !yf9Var6.u);
                                                as8Var2.run();
                                                return;
                                        }
                                    }
                                }, nd6.M0(2131749368, null), z3);
                                a8VarArr[3] = I.z();
                            }
                            I.t = false;
                            I.e0 = true;
                            I.b0(0.0f, hm.L(-8.0f));
                            hg9Var.q0(hg9Var.H, I);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(linearLayout2, dve.c(-1.0f, -2));
        s1f.b(this.s, 0.04f, 1.5f);
        rpaVar.addView(this.s, dve.e(-2, 56, 81));
        if (!yf9Var.g() || (!yf9Var.h() && !yf9Var.f())) {
            this.s.setVisibility(8);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        View view4 = this.r;
        jm0 c3 = lm0Var.c(view4, null, false);
        c3.q(swd.l(this.resourceProvider));
        c3.r(hm.L(8.0f));
        c3.s(hm.L(22.0f));
        view4.setBackground(c3);
        rpaVar.addView(this.r, dve.e(-2, 60, 81));
        this.w = new TextView(context);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        spannableStringBuilder.setSpan(new do2(2131232101, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.M0(2131749930, null));
        this.w.setText(spannableStringBuilder);
        asb.X(this.w, i2, getResourceProvider());
        this.w.setTypeface(hm.o());
        this.w.setPadding(hm.L(20.0f), 0, hm.L(20.0f), 0);
        TextView textView2 = this.w;
        int L2 = hm.L(22.0f);
        int p12 = brb.p1(0.1f, getThemedColor(i2));
        textView2.setBackground(brb.i0(L2, L2, L2, L2, 0, p12, p12));
        this.w.setGravity(17);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final hg9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                hg9 hg9Var = this.b;
                switch (b) {
                    case 0:
                        yf9 yf9Var2 = hg9Var.e;
                        yf9Var2.l.clear();
                        yf9Var2.k.clear();
                        yf9Var2.m.clear();
                        yf9Var2.p();
                        return;
                    case 1:
                        hg9Var.j0();
                        return;
                    case 2:
                        hg9Var.c0();
                        return;
                    default:
                        hg9Var.d0();
                        return;
                }
            }
        });
        this.r.addView(this.w, dve.c(-1.0f, -2));
        this.r.setVisibility(8);
        s1f.b(this.r, 0.05f, 1.5f);
        onInsets(0, 0, 0, 0);
        int L3 = hm.L(6.0f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setPadding(L3, L3, L3, L3);
        jm0 c4 = getBaseSimpleGlass().c.c(frameLayout3, null, false);
        c4.q(this.V);
        c4.s(hm.L(20.0f));
        c4.r(L3);
        frameLayout3.setBackground(c4);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232503);
        asb.s(imageView, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        frameLayout3.addView(imageView, dve.c(40.0f, 40));
        frameLayout3.setContentDescription(nd6.M0(2131745532, null));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final hg9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                hg9 hg9Var = this.b;
                switch (b) {
                    case 0:
                        yf9 yf9Var2 = hg9Var.e;
                        yf9Var2.l.clear();
                        yf9Var2.k.clear();
                        yf9Var2.m.clear();
                        yf9Var2.p();
                        return;
                    case 1:
                        hg9Var.j0();
                        return;
                    case 2:
                        hg9Var.c0();
                        return;
                    default:
                        hg9Var.d0();
                        return;
                }
            }
        });
        s1f.a(frameLayout3);
        this.F.addView(frameLayout3, dve.t(-2, -2, 16, 0, 0, -4, 0));
        this.S = frameLayout3;
        qf9 qf9Var = new qf9(this.resourceProvider, context, true);
        this.G = qf9Var;
        Z(qf9Var, false);
        this.G.setOnClickListener(new View.OnClickListener(this) {
            public final hg9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                hg9 hg9Var = this.b;
                switch (b) {
                    case 0:
                        yf9 yf9Var2 = hg9Var.e;
                        yf9Var2.l.clear();
                        yf9Var2.k.clear();
                        yf9Var2.m.clear();
                        yf9Var2.p();
                        return;
                    case 1:
                        hg9Var.j0();
                        return;
                    case 2:
                        hg9Var.c0();
                        return;
                    default:
                        hg9Var.d0();
                        return;
                }
            }
        });
        s0();
        qf9 qf9Var2 = new qf9(this.resourceProvider, context, true);
        this.H = qf9Var2;
        qf9Var2.setSorting(yf9Var.q);
        Z(this.H, false);
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final hg9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view42) {
                switch (r3) {
                    case 0:
                        yf9 yf9Var2 = this.b.e;
                        if (yf9Var2 != null) {
                            if (yf9Var2.m()) {
                                yf9Var2.r(true, true, true);
                            } else {
                                yf9Var2.r(true, false, false);
                            }
                            vh2Var.a(yf9Var2.m(), true);
                            return;
                        }
                        return;
                    default:
                        final hg9 hg9Var = this.b;
                        yf9 yf9Var3 = hg9Var.e;
                        if (hg9Var.Y) {
                            bw5 I = bw5.I(hg9Var, hg9Var.H);
                            I.b(2131231895, nd6.M0(2131745834, null), new ve9(hg9Var, (byte) 1), false);
                            I.b(2131231893, nd6.M0(2131745838, null), new ve9(hg9Var, (byte) 2), false);
                            I.b(2131231894, nd6.M0(2131745836, null), new ve9(hg9Var, (byte) 3), false);
                            boolean h = yf9Var3.h();
                            boolean g = yf9Var3.g();
                            int i3 = (yf9Var3.f() ? 1 : 0) + (g ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                I.j();
                            }
                            a8[] a8VarArr = new a8[4];
                            final as8 as8Var = new as8(hg9Var, I, vh2Var, a8VarArr, (byte) 10);
                            if (i3 > 1 && yf9Var3.h()) {
                                boolean z = yf9Var3.t;
                                I.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        as8 as8Var2 = as8Var;
                                        hg9 hg9Var2 = hg9Var;
                                        switch (b) {
                                            case 0:
                                                yf9 yf9Var4 = hg9Var2.e;
                                                yf9Var4.r(yf9Var4.s, !yf9Var4.t, yf9Var4.u);
                                                as8Var2.run();
                                                return;
                                            case 1:
                                                yf9 yf9Var5 = hg9Var2.e;
                                                yf9Var5.r(!yf9Var5.s, yf9Var5.t, yf9Var5.u);
                                                as8Var2.run();
                                                return;
                                            default:
                                                yf9 yf9Var6 = hg9Var2.e;
                                                yf9Var6.r(yf9Var6.s, yf9Var6.t, !yf9Var6.u);
                                                as8Var2.run();
                                                return;
                                        }
                                    }
                                }, nd6.M0(2131749369, null), z);
                                a8VarArr[2] = I.z();
                            }
                            if (i3 > 1 && yf9Var3.g()) {
                                boolean z2 = yf9Var3.s;
                                I.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        as8 as8Var2 = as8Var;
                                        hg9 hg9Var2 = hg9Var;
                                        switch (b) {
                                            case 0:
                                                yf9 yf9Var4 = hg9Var2.e;
                                                yf9Var4.r(yf9Var4.s, !yf9Var4.t, yf9Var4.u);
                                                as8Var2.run();
                                                return;
                                            case 1:
                                                yf9 yf9Var5 = hg9Var2.e;
                                                yf9Var5.r(!yf9Var5.s, yf9Var5.t, yf9Var5.u);
                                                as8Var2.run();
                                                return;
                                            default:
                                                yf9 yf9Var6 = hg9Var2.e;
                                                yf9Var6.r(yf9Var6.s, yf9Var6.t, !yf9Var6.u);
                                                as8Var2.run();
                                                return;
                                        }
                                    }
                                }, nd6.M0(2131749371, null), z2);
                                a8VarArr[1] = I.z();
                            }
                            if (i3 > 1 && yf9Var3.f()) {
                                boolean z3 = yf9Var3.u;
                                I.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        as8 as8Var2 = as8Var;
                                        hg9 hg9Var2 = hg9Var;
                                        switch (b) {
                                            case 0:
                                                yf9 yf9Var4 = hg9Var2.e;
                                                yf9Var4.r(yf9Var4.s, !yf9Var4.t, yf9Var4.u);
                                                as8Var2.run();
                                                return;
                                            case 1:
                                                yf9 yf9Var5 = hg9Var2.e;
                                                yf9Var5.r(!yf9Var5.s, yf9Var5.t, yf9Var5.u);
                                                as8Var2.run();
                                                return;
                                            default:
                                                yf9 yf9Var6 = hg9Var2.e;
                                                yf9Var6.r(yf9Var6.s, yf9Var6.t, !yf9Var6.u);
                                                as8Var2.run();
                                                return;
                                        }
                                    }
                                }, nd6.M0(2131749368, null), z3);
                                a8VarArr[3] = I.z();
                            }
                            I.t = false;
                            I.e0 = true;
                            I.b0(0.0f, hm.L(-8.0f));
                            hg9Var.q0(hg9Var.H, I);
                            return;
                        }
                        return;
                }
            }
        });
        qf9 qf9Var3 = new qf9(this.resourceProvider, context, true);
        this.I = qf9Var3;
        qf9Var3.setValue(nd6.M0(2131750316, null));
        Z(this.I, false);
        this.I.setOnClickListener(new View.OnClickListener(this) {
            public final hg9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                hg9 hg9Var = this.b;
                switch (b) {
                    case 0:
                        hg9Var.e0(context2);
                        return;
                    case 1:
                        hg9Var.f0(context2);
                        return;
                    default:
                        hg9Var.h0(context2);
                        return;
                }
            }
        });
        qf9 qf9Var4 = new qf9(this.resourceProvider, context, true);
        this.M = qf9Var4;
        qf9Var4.setValue(nd6.M0(2131750317, null));
        Z(this.M, false);
        this.M.setOnClickListener(new View.OnClickListener(this) {
            public final hg9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                hg9 hg9Var = this.b;
                switch (b) {
                    case 0:
                        hg9Var.e0(context2);
                        return;
                    case 1:
                        hg9Var.f0(context2);
                        return;
                    default:
                        hg9Var.h0(context2);
                        return;
                }
            }
        });
        qf9 qf9Var5 = new qf9(this.resourceProvider, context, true);
        this.N = qf9Var5;
        qf9Var5.setValue(nd6.M0(2131750309, null));
        Z(this.N, true);
        this.N.setOnClickListener(new View.OnClickListener(this) {
            public final hg9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                hg9 hg9Var = this.b;
                switch (b) {
                    case 0:
                        hg9Var.e0(context2);
                        return;
                    case 1:
                        hg9Var.f0(context2);
                        return;
                    default:
                        hg9Var.h0(context2);
                        return;
                }
            }
        });
        xk4 xk4Var = new xk4(getParentActivity());
        this.O = xk4Var;
        rpaVar.addView(xk4Var, dve.c(-1.0f, -1));
        n0(false, false);
        return rpaVar;
    }

    public final void d0() {
        boolean z;
        yf9 yf9Var = this.e;
        HashSet hashSet = yf9Var.l;
        HashSet hashSet2 = yf9Var.m;
        HashSet hashSet3 = yf9Var.k;
        boolean z2 = false;
        if (hashSet.isEmpty() && hashSet3.isEmpty() && hashSet2.isEmpty()) {
            boolean z3 = yf9Var.s;
            boolean z4 = yf9Var.t;
            boolean z5 = yf9Var.u;
            yf9Var.j();
            if (z3 == yf9Var.s && z4 == yf9Var.t && z5 == yf9Var.u) {
                z = false;
            } else {
                z = true;
            }
            yf9Var.s = z3;
            yf9Var.t = z4;
            yf9Var.u = z5;
            if (!z && TextUtils.isEmpty(yf9Var.c)) {
                z2 = true;
            }
        }
        if (this.simpleActionBar.L) {
            hm.r(this.L);
            this.K = null;
            this.simpleActionBar.p(true);
        }
        yf9Var.s(null);
        yf9Var.l.clear();
        hashSet3.clear();
        hashSet2.clear();
        if (z2) {
            yf9Var.s = yf9Var.g();
            yf9Var.t = yf9Var.h();
            yf9Var.u = yf9Var.f();
        } else {
            yf9Var.j();
        }
        vh2 vh2Var = this.X;
        if (vh2Var != null) {
            vh2Var.a(yf9Var.m(), true);
        }
        yf9Var.p();
    }

    public final void e0(Context context) {
        if (this.Y) {
            yf9 yf9Var = this.e;
            if (yf9Var.g.isEmpty()) {
                return;
            }
            bw5 bw5Var = new bw5(this, this.I, false, false);
            bw5Var.t = false;
            bw5Var.e0 = true;
            bw5Var.b0(0.0f, hm.L(-8.0f));
            bw5Var.X = true;
            bw5Var.p = new vo1(bw5Var, (byte) 4);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(yf9Var.g);
            Collections.sort(arrayList, new ze9(this, (byte) 1));
            i44 i44Var = new i44(this, new af9(this, strArr, arrayList, (byte) 1), new bf9(this, r13, (byte) 1), null, (byte) 3);
            i44Var.g3.r = false;
            scc[] sccVarArr = {i44Var};
            o0(i44Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232754);
            asb.s(imageView, brb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, dve.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            gv3 gv3Var = new gv3(context, this.resourceProvider);
            gv3Var.setTextSize(1, 16.0f);
            gv3Var.setInputType(573441);
            gv3Var.setRawInputType(573441);
            asb.D(gv3Var, brb.A6, this.resourceProvider);
            asb.l(gv3Var, 30, brb.G6, this.resourceProvider);
            gv3Var.setCursorSize(hm.L(19.0f));
            gv3Var.setCursorWidth(1.5f);
            gv3Var.setHint(nd6.M0(2131749924, null));
            asb.X(gv3Var, brb.E8, this.resourceProvider);
            gv3Var.setBackground(null);
            frameLayout.addView(gv3Var, dve.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            gv3Var.addTextChangedListener(new qz(strArr, i44Var, false, (byte) 13));
            if (arrayList.size() > 8) {
                bw5Var.q(frameLayout, dve.o(-1, 44));
                bw5Var.j();
            }
            if (!yf9Var.k.isEmpty()) {
                bw5Var.b(2131232363, nd6.M0(2131745366, null), new cf9(this, sccVarArr, bw5Var, (byte) 1), false);
            }
            bw5Var.p(i44Var);
            q0(this.I, bw5Var);
        }
    }

    public final void f0(Context context) {
        if (this.Y) {
            yf9 yf9Var = this.e;
            if (yf9Var.h.isEmpty()) {
                return;
            }
            bw5 bw5Var = new bw5(this, this.M, false, false);
            bw5Var.t = false;
            bw5Var.e0 = true;
            bw5Var.b0(0.0f, hm.L(-8.0f));
            bw5Var.X = true;
            bw5Var.p = new vo1(bw5Var, (byte) 3);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(yf9Var.h);
            Collections.sort(arrayList, new ze9(this, (byte) 0));
            i44 i44Var = new i44(this, new af9(this, strArr, arrayList, (byte) 0), new bf9(this, r13, (byte) 0), null, (byte) 4);
            i44Var.g3.r = false;
            scc[] sccVarArr = {i44Var};
            o0(i44Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232754);
            asb.s(imageView, brb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, dve.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            gv3 gv3Var = new gv3(context, this.resourceProvider);
            gv3Var.setTextSize(1, 16.0f);
            gv3Var.setInputType(573441);
            gv3Var.setRawInputType(573441);
            asb.D(gv3Var, brb.A6, this.resourceProvider);
            asb.l(gv3Var, 30, brb.G6, this.resourceProvider);
            gv3Var.setCursorSize(hm.L(19.0f));
            gv3Var.setCursorWidth(1.5f);
            gv3Var.setHint(nd6.M0(2131749924, null));
            asb.X(gv3Var, brb.E8, this.resourceProvider);
            gv3Var.setBackground(null);
            frameLayout.addView(gv3Var, dve.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            gv3Var.addTextChangedListener(new qz(strArr, i44Var, false, (byte) 14));
            if (arrayList.size() > 8) {
                bw5Var.q(frameLayout, dve.o(-1, 44));
                bw5Var.j();
            }
            if (!yf9Var.l.isEmpty()) {
                bw5Var.b(2131232363, nd6.M0(2131745366, null), new cf9(this, sccVarArr, bw5Var, (byte) 0), false);
            }
            bw5Var.p(i44Var);
            q0(this.M, bw5Var);
        }
    }

    public final void g0(kf9 kf9Var) {
        if (this.simpleActionBar.L) {
            return;
        }
        bw5 I = bw5.I(this, kf9Var);
        kf9Var.b(I, new we9(this, (byte) 2), new bd8(this, kf9Var, I, (byte) 18));
    }

    public final void h0(Context context) {
        if (this.Y) {
            yf9 yf9Var = this.e;
            if (yf9Var.i.isEmpty()) {
                return;
            }
            bw5 bw5Var = new bw5(this, this.N, false, false);
            bw5Var.t = false;
            bw5Var.e0 = true;
            bw5Var.b0(0.0f, hm.L(-8.0f));
            bw5Var.X = true;
            bw5Var.p = new vo1(bw5Var, (byte) 6);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(yf9Var.i);
            Collections.sort(arrayList, new ze9(this, (byte) 2));
            i44 i44Var = new i44(this, new af9(this, strArr, arrayList, (byte) 3), new bf9(this, r14, (byte) 3), null, (byte) 5);
            i44Var.g3.r = false;
            scc[] sccVarArr = {i44Var};
            o0(i44Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232754);
            asb.s(imageView, brb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, dve.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            gv3 gv3Var = new gv3(context, this.resourceProvider);
            gv3Var.setTextSize(1, 16.0f);
            gv3Var.setInputType(573441);
            gv3Var.setRawInputType(573441);
            asb.D(gv3Var, brb.A6, this.resourceProvider);
            asb.l(gv3Var, 30, brb.G6, this.resourceProvider);
            gv3Var.setCursorSize(hm.L(19.0f));
            gv3Var.setCursorWidth(1.5f);
            gv3Var.setHint(nd6.M0(2131749924, null));
            asb.X(gv3Var, brb.E8, this.resourceProvider);
            gv3Var.setBackground(null);
            frameLayout.addView(gv3Var, dve.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            gv3Var.addTextChangedListener(new qz(strArr, i44Var, false, (byte) 11));
            if (arrayList.size() > 8) {
                bw5Var.q(frameLayout, dve.o(-1, 44));
                bw5Var.j();
            }
            if (!yf9Var.m.isEmpty()) {
                bw5Var.b(2131232363, nd6.M0(2131745366, null), new cf9(this, sccVarArr, bw5Var, (byte) 2), false);
            }
            bw5Var.p(i44Var);
            q0(this.N, bw5Var);
        }
    }

    public final void i0(Integer num) {
        this.simpleActionBar.setTitleMinSideInset(hm.L(6.0f) + num.intValue());
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().H0) && co2.h(getThemedColor(brb.a7)) > 0.699999988079071d) {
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
            bw5 bw5Var = new bw5(this, this.G, false, false);
            bw5Var.t = false;
            bw5Var.e0 = true;
            bw5Var.b0(0.0f, hm.L(-8.0f));
            bw5Var.X = true;
            bw5Var.p = new vo1(bw5Var, (byte) 5);
            String[] strArr = {""};
            i44 i44Var = new i44(this, new af9(this, strArr, a0, (byte) 2), new bf9(this, r12, (byte) 2), null, (byte) 1);
            i44Var.g3.r = false;
            scc[] sccVarArr = {i44Var};
            o0(i44Var);
            if (a0.size() > 8) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(2131232754);
                asb.s(imageView, brb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
                frameLayout.addView(imageView, dve.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                gv3 gv3Var = new gv3(parentActivity, this.resourceProvider);
                gv3Var.setTextSize(1, 16.0f);
                gv3Var.setInputType(573441);
                gv3Var.setRawInputType(573441);
                asb.D(gv3Var, brb.A6, this.resourceProvider);
                asb.l(gv3Var, 30, brb.G6, this.resourceProvider);
                gv3Var.setCursorSize(hm.L(19.0f));
                gv3Var.setCursorWidth(1.5f);
                gv3Var.setHint(nd6.M0(2131749924, null));
                asb.X(gv3Var, brb.E8, this.resourceProvider);
                gv3Var.setBackground(null);
                frameLayout.addView(gv3Var, dve.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                gv3Var.addTextChangedListener(new qz(strArr, i44Var, false, (byte) 12));
                bw5Var.q(frameLayout, dve.o(-1, 44));
                bw5Var.j();
            }
            bw5Var.p(i44Var);
            q0(this.G, bw5Var);
        }
    }

    public final void k0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == aec.h(this.currentAccount).e()) {
            this.e.q(tL_starGiftUnique);
            if (j == aec.h(this.currentAccount).e()) {
                d41 b0 = d41.b0(this);
                TLRPC.Document document = tL_starGiftUnique.getDocument();
                String M0 = nd6.M0(2131752836, null);
                StringBuilder sb = new StringBuilder();
                sb.append(tL_starGiftUnique.title);
                sb.append(" #");
                v31 O = b0.O(document, M0, nd6.a0(null, null, 2131752837, ow6.m(tL_starGiftUnique.num, ',', sb)));
                O.s = false;
                O.j();
            } else {
                v31 O2 = d41.b0(this).O(tL_starGiftUnique.getDocument(), nd6.M0(2131752834, null), nd6.a0(null, null, 2131752835, fh3.r(this.currentAccount, j)));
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
        hf9 hf9Var = new hf9(bundle, tL_starGiftUnique, j);
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof my0) && z) {
                ((my0) dialog).O0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(hf9Var, false, z);
            }
        } else {
            presentFragment(hf9Var, true, z);
        }
        rfc rfcVar = this.f;
        if (rfcVar != null) {
            rfcVar.a(Boolean.valueOf(z));
        }
    }

    public final void l0(scc[] sccVarArr, ebc ebcVar, View view) {
        Object obj = ebcVar.H;
        if (obj instanceof TL_stars.StarGift) {
            long j = ((TL_stars.StarGift) obj).id;
            yf9 yf9Var = this.e;
            ArrayList arrayList = new ArrayList(yf9Var.b);
            if (arrayList.contains(Long.valueOf(j))) {
                if (arrayList.size() <= 1) {
                    hm.A3(-3.0f, view, null);
                    return;
                }
                arrayList.remove(Long.valueOf(j));
            } else {
                int f = ye7.t1(this.currentAccount).m4.w.f();
                if (arrayList.size() >= f) {
                    hm.A3(-3.0f, view, null);
                    d41.b0(this).Q(2131623982, 36, nd6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
                    return;
                }
                arrayList.add(Long.valueOf(j));
            }
            ArrayList arrayList2 = yf9Var.b;
            if (!arrayList.isEmpty() && !arrayList.equals(arrayList2)) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                yf9Var.g.clear();
                yf9Var.h.clear();
                yf9Var.i.clear();
                yf9Var.k.clear();
                yf9Var.l.clear();
                yf9Var.m.clear();
                yf9Var.j = 0L;
                yf9Var.n();
                yf9Var.p();
            }
            w0();
            s0();
            scc sccVar = sccVarArr[0];
            if (sccVar != null) {
                sccVar.g3.O(true);
            }
        }
    }

    public final void m0(ebc ebcVar) {
        Object obj = ebcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            sxa sxaVar = new sxa(getParentActivity(), this.currentAccount, this.b, this.resourceProvider, null);
            sxaVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, this.e);
            sxaVar.M2 = new ff9(this);
            showDialog(sxaVar);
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
            ofFloat.addUpdateListener(new df9(this, (byte) 0));
            this.Z.setInterpolator(r53.h);
            this.Z.setDuration(420L);
            this.Z.start();
            return;
        }
        this.R = f;
        u0();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null && eoaVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, hm.m);
        }
        this.P = i2;
        this.Q = Math.max(i4, hm.n);
        if (this.h == null) {
            return;
        }
        int L = hm.L(40.0f) + fh0.f(this.P);
        int L2 = hm.L(47.0f);
        int i5 = -fh0.e(this.P);
        int i6 = (-fh0.e(this.Q)) - L2;
        hm.v3(this.h, hm.L(7.33f), i5, hm.L(7.33f), i6);
        this.h.setPadding(0, (hm.L(4.0f) + L) - i5, 0, (hm.L(56.0f) + this.Q) - i6);
        this.n.getLayoutParams().height = hm.L(6.0f) + L;
        this.n.requestLayout();
        hm.v3(this.x, 0, a.getCurrentActionBarHeight() + this.P, 0, 0);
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
            int p1 = brb.p1(0.1f, getThemedColor(brb.Fi));
            if (p1 != this.a0) {
                this.a0 = p1;
                TextView textView = this.w;
                if (textView != null) {
                    brb.F1(textView.getBackground(), p1, true);
                }
                LinearLayout linearLayout = this.b0;
                if (linearLayout != null) {
                    brb.F1(linearLayout.getBackground(), p1, true);
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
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
        ofFloat.addUpdateListener(new df9(this, (byte) 1));
        this.T.setDuration(220L);
        this.T.setInterpolator(r53.f);
        this.T.start();
    }

    public final void q0(qf9 qf9Var, bw5 bw5Var) {
        if (!(qf9Var.getParent() instanceof FrameLayout)) {
            bw5Var.a0();
        } else {
            r0((FrameLayout) qf9Var.getParent(), qf9Var, true, bw5Var);
        }
    }

    public final void r0(FrameLayout frameLayout, View view, boolean z, bw5 bw5Var) {
        ooa simpleMenuOverlay = getSimpleMenuOverlay();
        x05 x05Var = this.W;
        if (x05Var == null) {
            x05Var = new x05(getBaseSimpleGlass(), this.V, this.resourceProvider, hm.L(6.0f));
            this.W = x05Var;
        }
        if (!x05Var.f(frameLayout, view, z, simpleMenuOverlay, bw5Var)) {
            bw5Var.a0();
        } else {
            simpleMenuOverlay.setOnClosed(new vd(bw5Var.A, (byte) 5));
        }
    }

    public final void s0() {
        String H;
        if (this.G == null) {
            return;
        }
        int size = this.e.b.size();
        qf9 qf9Var = this.G;
        if (size <= 1) {
            H = nd6.M0(2131749943, null);
        } else {
            H = nd6.H(',', "Gift2ResaleFilterCollections", size);
        }
        qf9Var.setValue(H);
    }

    public final void t0(boolean z) {
        float f;
        float f2;
        xt8 xt8Var = this.x;
        if (xt8Var == null || this.y == z) {
            return;
        }
        this.y = z;
        xt8Var.setVisibility(0);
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
        scaleX.scaleY(f3).setInterpolator(r53.h).setDuration(320L).setListener(new kg4((byte) 27, this, z)).start();
    }

    public final void u0() {
        int i;
        if (this.E == null) {
            return;
        }
        float f = this.R;
        float L = hm.L(47.0f) * f;
        this.E.setTranslationY((fh0.f(this.P) - hm.L(6.0f)) - L);
        this.E.setAlpha(1.0f - f);
        HorizontalScrollView horizontalScrollView = this.E;
        if (f >= 1.0f) {
            i = 8;
        } else {
            i = 0;
        }
        horizontalScrollView.setVisibility(i);
        float f2 = -L;
        this.h.setTranslationY(f2);
        this.n.setTranslationY(f2);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        String H;
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar == null) {
            return;
        }
        int i = this.e.f;
        if (i <= 0) {
            H = nd6.M0(2131749922, null);
        } else {
            H = nd6.H(',', "Gift2ListingsCount", i);
        }
        eoaVar.setSubtitle(H);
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
            ArrayList arrayList2 = e0b.v(this.currentAccount, false).H;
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
                str2 = nd6.H(',', "Gift2ResaleCollectionsTitle", arrayList.size());
            }
            str = str2;
        }
        this.simpleActionBar.setTitle(str);
    }

    @Override
    public final void X(float f, int i) {
    }
}
