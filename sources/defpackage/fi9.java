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
public class fi9 extends e implements y94 {
    public static final ArrayList c0 = new ArrayList();
    public HorizontalScrollView E;
    public LinearLayout F;
    public oh9 G;
    public oh9 H;
    public oh9 I;
    public oqa J;
    public String K;
    public final tg9 L;
    public oh9 M;
    public oh9 N;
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
    public final wh9 e;
    public phc f;
    public l44 h;
    public View n;
    public FrameLayout r;
    public FrameLayout s;
    public TextView w;
    public xv8 x;
    public boolean y;

    public fi9(long j, String str, long j2, vsb vsbVar) {
        super(null);
        this.a = new qm0(0, this, q53.h, 380L, false);
        this.L = new tg9(this, (byte) 0);
        this.U = 1.0f;
        boolean z = true;
        this.Y = true;
        this.b = j;
        this.d = str;
        this.c = j2;
        this.resourceProvider = vsbVar;
        wh9 wh9Var = new wh9(this.currentAccount, j2, new ug9(this, (byte) 1));
        z = (j == 0 || j == yfc.h(wh9Var.a).e()) ? false : z;
        wh9Var.w = z;
        if (z) {
            wh9Var.j();
        }
        this.e = wh9Var;
        wh9Var.o(false);
    }

    public static void n0(qec qecVar) {
        qecVar.setVerticalFadingEdgeEnabled(true);
        qecVar.setFadingEdgeLength(gl.M(24.0f));
    }

    public final void Y(oh9 oh9Var, boolean z) {
        int M = gl.M(6.0f);
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        frameLayout.setPadding(M, M, M, M);
        int i = 0;
        ul0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(this.V);
        c.s(gl.M(20.0f));
        c.r(M);
        frameLayout.setBackground(c);
        frameLayout.addView(oh9Var, rxe.c(40.0f, -2));
        frameLayout.setOnClickListener(new ds8(oh9Var, (byte) 8));
        c4f.a(frameLayout);
        LinearLayout linearLayout = this.F;
        if (!z) {
            i = -4;
        }
        linearLayout.addView(frameLayout, rxe.t(-2, -2, 16, 0, 0, i, 0));
    }

    public final ArrayList Z() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        ArrayList arrayList3 = f2b.v(this.currentAccount, false).H;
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
        wh9 wh9Var = this.e;
        if (!wh9Var.z && !wh9Var.A && (this.h.getLayoutManager() instanceof a86) && (M0 = ((a86) this.h.getLayoutManager()).M0()) != -1 && M0 >= wh9Var.e.size() - 1) {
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
        wh9 wh9Var = this.e;
        HashSet hashSet = wh9Var.l;
        HashSet hashSet2 = wh9Var.m;
        HashSet hashSet3 = wh9Var.k;
        boolean z2 = false;
        if (hashSet.isEmpty() && hashSet3.isEmpty() && hashSet2.isEmpty()) {
            boolean z3 = wh9Var.s;
            boolean z4 = wh9Var.t;
            boolean z5 = wh9Var.u;
            wh9Var.j();
            if (z3 == wh9Var.s && z4 == wh9Var.t && z5 == wh9Var.u) {
                z = false;
            } else {
                z = true;
            }
            wh9Var.s = z3;
            wh9Var.t = z4;
            wh9Var.u = z5;
            if (!z && TextUtils.isEmpty(wh9Var.c)) {
                z2 = true;
            }
        }
        if (this.simpleActionBar.N) {
            gl.r(this.L);
            this.K = null;
            this.simpleActionBar.x(true);
        }
        wh9Var.s(null);
        wh9Var.l.clear();
        hashSet3.clear();
        hashSet2.clear();
        if (z2) {
            wh9Var.s = wh9Var.g();
            wh9Var.t = wh9Var.h();
            wh9Var.u = wh9Var.f();
        } else {
            wh9Var.j();
        }
        qh2 qh2Var = this.X;
        if (qh2Var != null) {
            qh2Var.a(wh9Var.m(), true);
        }
        wh9Var.p();
    }

    @Override
    public final View createView(final Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new is8(this, (byte) 8));
        v0();
        u0();
        f2b.v(this.currentAccount, false).U();
        oqa a = this.simpleActionBar.F().a(0, 2131232505);
        this.J = a;
        a.setVisibility(8);
        oqa oqaVar = this.J;
        oqaVar.N();
        oqaVar.E0 = new b20(this, (byte) 20);
        this.J.setSearchFieldHint(ue6.M0(2131749945, null));
        FrameLayout sraVar = new sra(context, null);
        xtb.h(zsb.a7, getResourceProvider(), sraVar);
        this.fragmentView = sraVar;
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        l44 l44Var = new l44(this, new ym8(this, (byte) 9), new dh9(this), new we8(this, (byte) 19), (byte) 2);
        this.h = l44Var;
        l44Var.g3.r = false;
        l44Var.setSpanCount(3);
        this.h.j(new st7(this, (byte) 12));
        sraVar.addView(this.h, rxe.e(-1, -1, 119));
        xv8 xv8Var = new xv8(context, new View.OnClickListener(this) {
            public final fi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                fi9 fi9Var = this.b;
                switch (b) {
                    case 0:
                        wh9 wh9Var = fi9Var.e;
                        wh9Var.l.clear();
                        wh9Var.k.clear();
                        wh9Var.m.clear();
                        wh9Var.p();
                        return;
                    case 1:
                        fi9Var.i0();
                        return;
                    case 2:
                        fi9Var.b0();
                        return;
                    default:
                        fi9Var.c0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.x = xv8Var;
        this.y = false;
        xv8Var.setAlpha(0.0f);
        this.x.setScaleX(0.95f);
        this.x.setScaleY(0.95f);
        this.x.setVisibility(8);
        sraVar.addView(this.x, rxe.e(-1, -1, 119));
        wh9 wh9Var = this.e;
        if (wh9Var.e.isEmpty() && !wh9Var.z && wh9Var.A) {
            s0(true);
        }
        View view = new View(context);
        this.n = view;
        sraVar.addView(view, rxe.e(-1, 0, 48));
        baseSimpleGlass.j(sraVar, this.h, this.simpleActionBar, this.resourceProvider);
        wl0 wl0Var = baseSimpleGlass.c;
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        ih9 ih9Var = new ih9(this.currentAccount, this.resourceProvider, context);
        ul0 c = wl0Var.c(ih9Var, null, false);
        c.q(ezd.l(this.resourceProvider));
        c.s(gl.M(23.0f));
        c.r(gl.M(6.0f));
        ih9Var.setBackground(c);
        c4f.a(ih9Var);
        ih9Var.setOnClickListener(new b29(this, ih9Var, (byte) 4));
        ih9Var.setOnWidthChanged(new ug9(this, (byte) 0));
        this.simpleActionBar.addView(ih9Var, rxe.e(-2, 58, 5));
        this.simpleActionBar.setSearchCloseAnchor(ih9Var);
        this.V = ezd.l(this.resourceProvider);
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
        sraVar.addView(this.E, rxe.e(-1, 52, 55));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(gl.M(4.0f), 0, gl.M(15.0f), 0);
        linearLayout2.setOrientation(0);
        final qh2 qh2Var = new qh2(24, this.resourceProvider, context);
        this.X = qh2Var;
        qh2Var.b(zsb.h7, zsb.j7, zsb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(wh9Var.m(), false);
        qh2Var.setDrawBackgroundAsArc(10);
        qh2Var.setTranslationX(gl.M(4.0f));
        qh2Var.setScaleX(0.8f);
        qh2Var.setScaleY(0.8f);
        linearLayout2.addView(qh2Var, rxe.r(26, 26, 16));
        TextView textView = new TextView(context);
        int i = zsb.G6;
        xtb.X(textView, i, this.resourceProvider);
        et2.q(14.0f, 1, 2131749391, textView, null);
        linearLayout2.addView(textView, rxe.t(-2, -2, 16, 9, 0, 0, 0));
        int M = gl.M(20.0f);
        int i2 = zsb.Fi;
        int p1 = zsb.p1(0.1f, getThemedColor(i2));
        linearLayout2.setBackground(zsb.i0(M, M, M, M, 0, p1, p1));
        this.b0 = linearLayout2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        View view3 = this.s;
        ul0 c2 = wl0Var.c(view3, null, false);
        c2.q(ezd.l(this.resourceProvider));
        c2.r(gl.M(8.0f));
        c2.s(gl.M(20.0f));
        view3.setBackground(c2);
        this.s.setOnClickListener(new View.OnClickListener(this) {
            public final fi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                switch (r3) {
                    case 0:
                        wh9 wh9Var2 = this.b.e;
                        if (wh9Var2 != null) {
                            if (wh9Var2.m()) {
                                wh9Var2.r(true, true, true);
                            } else {
                                wh9Var2.r(true, false, false);
                            }
                            qh2Var.a(wh9Var2.m(), true);
                            return;
                        }
                        return;
                    default:
                        final fi9 fi9Var = this.b;
                        wh9 wh9Var3 = fi9Var.e;
                        if (fi9Var.Y) {
                            hx5 K = hx5.K(fi9Var, fi9Var.H);
                            K.b(2131231897, ue6.M0(2131745858, null), new tg9(fi9Var, (byte) 1), false);
                            K.b(2131231895, ue6.M0(2131745862, null), new tg9(fi9Var, (byte) 2), false);
                            K.b(2131231896, ue6.M0(2131745860, null), new tg9(fi9Var, (byte) 3), false);
                            boolean h = wh9Var3.h();
                            boolean g = wh9Var3.g();
                            int i3 = (wh9Var3.f() ? 1 : 0) + (g ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final au8 au8Var = new au8(fi9Var, K, qh2Var, a8VarArr, (byte) 11);
                            if (i3 > 1 && wh9Var3.h()) {
                                boolean z = wh9Var3.t;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        au8 au8Var2 = au8Var;
                                        fi9 fi9Var2 = fi9Var;
                                        switch (b) {
                                            case 0:
                                                wh9 wh9Var4 = fi9Var2.e;
                                                wh9Var4.r(wh9Var4.s, !wh9Var4.t, wh9Var4.u);
                                                au8Var2.run();
                                                return;
                                            case 1:
                                                wh9 wh9Var5 = fi9Var2.e;
                                                wh9Var5.r(!wh9Var5.s, wh9Var5.t, wh9Var5.u);
                                                au8Var2.run();
                                                return;
                                            default:
                                                wh9 wh9Var6 = fi9Var2.e;
                                                wh9Var6.r(wh9Var6.s, wh9Var6.t, !wh9Var6.u);
                                                au8Var2.run();
                                                return;
                                        }
                                    }
                                }, ue6.M0(2131749393, null), z);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && wh9Var3.g()) {
                                boolean z2 = wh9Var3.s;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        au8 au8Var2 = au8Var;
                                        fi9 fi9Var2 = fi9Var;
                                        switch (b) {
                                            case 0:
                                                wh9 wh9Var4 = fi9Var2.e;
                                                wh9Var4.r(wh9Var4.s, !wh9Var4.t, wh9Var4.u);
                                                au8Var2.run();
                                                return;
                                            case 1:
                                                wh9 wh9Var5 = fi9Var2.e;
                                                wh9Var5.r(!wh9Var5.s, wh9Var5.t, wh9Var5.u);
                                                au8Var2.run();
                                                return;
                                            default:
                                                wh9 wh9Var6 = fi9Var2.e;
                                                wh9Var6.r(wh9Var6.s, wh9Var6.t, !wh9Var6.u);
                                                au8Var2.run();
                                                return;
                                        }
                                    }
                                }, ue6.M0(2131749395, null), z2);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && wh9Var3.f()) {
                                boolean z3 = wh9Var3.u;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        au8 au8Var2 = au8Var;
                                        fi9 fi9Var2 = fi9Var;
                                        switch (b) {
                                            case 0:
                                                wh9 wh9Var4 = fi9Var2.e;
                                                wh9Var4.r(wh9Var4.s, !wh9Var4.t, wh9Var4.u);
                                                au8Var2.run();
                                                return;
                                            case 1:
                                                wh9 wh9Var5 = fi9Var2.e;
                                                wh9Var5.r(!wh9Var5.s, wh9Var5.t, wh9Var5.u);
                                                au8Var2.run();
                                                return;
                                            default:
                                                wh9 wh9Var6 = fi9Var2.e;
                                                wh9Var6.r(wh9Var6.s, wh9Var6.t, !wh9Var6.u);
                                                au8Var2.run();
                                                return;
                                        }
                                    }
                                }, ue6.M0(2131749392, null), z3);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, gl.M(-8.0f));
                            fi9Var.p0(fi9Var.H, K);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(linearLayout2, rxe.c(-1.0f, -2));
        c4f.b(this.s, 0.04f, 1.5f);
        sraVar.addView(this.s, rxe.e(-2, 56, 81));
        if (!wh9Var.g() || (!wh9Var.h() && !wh9Var.f())) {
            this.s.setVisibility(8);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        View view4 = this.r;
        ul0 c3 = wl0Var.c(view4, null, false);
        c3.q(ezd.l(this.resourceProvider));
        c3.r(gl.M(8.0f));
        c3.s(gl.M(22.0f));
        view4.setBackground(c3);
        sraVar.addView(this.r, rxe.e(-2, 60, 81));
        this.w = new TextView(context);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        spannableStringBuilder.setSpan(new zn2(2131232103, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ue6.M0(2131749954, null));
        this.w.setText(spannableStringBuilder);
        xtb.X(this.w, i2, getResourceProvider());
        this.w.setTypeface(gl.o());
        this.w.setPadding(gl.M(20.0f), 0, gl.M(20.0f), 0);
        TextView textView2 = this.w;
        int M2 = gl.M(22.0f);
        int p12 = zsb.p1(0.1f, getThemedColor(i2));
        textView2.setBackground(zsb.i0(M2, M2, M2, M2, 0, p12, p12));
        this.w.setGravity(17);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final fi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                fi9 fi9Var = this.b;
                switch (b) {
                    case 0:
                        wh9 wh9Var2 = fi9Var.e;
                        wh9Var2.l.clear();
                        wh9Var2.k.clear();
                        wh9Var2.m.clear();
                        wh9Var2.p();
                        return;
                    case 1:
                        fi9Var.i0();
                        return;
                    case 2:
                        fi9Var.b0();
                        return;
                    default:
                        fi9Var.c0();
                        return;
                }
            }
        });
        this.r.addView(this.w, rxe.c(-1.0f, -2));
        this.r.setVisibility(8);
        c4f.b(this.r, 0.05f, 1.5f);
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
        xtb.s(imageView, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        frameLayout3.addView(imageView, rxe.c(40.0f, 40));
        frameLayout3.setContentDescription(ue6.M0(2131745556, null));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final fi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                fi9 fi9Var = this.b;
                switch (b) {
                    case 0:
                        wh9 wh9Var2 = fi9Var.e;
                        wh9Var2.l.clear();
                        wh9Var2.k.clear();
                        wh9Var2.m.clear();
                        wh9Var2.p();
                        return;
                    case 1:
                        fi9Var.i0();
                        return;
                    case 2:
                        fi9Var.b0();
                        return;
                    default:
                        fi9Var.c0();
                        return;
                }
            }
        });
        c4f.a(frameLayout3);
        this.F.addView(frameLayout3, rxe.t(-2, -2, 16, 0, 0, -4, 0));
        this.S = frameLayout3;
        oh9 oh9Var = new oh9(this.resourceProvider, context, true);
        this.G = oh9Var;
        Y(oh9Var, false);
        this.G.setOnClickListener(new View.OnClickListener(this) {
            public final fi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                fi9 fi9Var = this.b;
                switch (b) {
                    case 0:
                        wh9 wh9Var2 = fi9Var.e;
                        wh9Var2.l.clear();
                        wh9Var2.k.clear();
                        wh9Var2.m.clear();
                        wh9Var2.p();
                        return;
                    case 1:
                        fi9Var.i0();
                        return;
                    case 2:
                        fi9Var.b0();
                        return;
                    default:
                        fi9Var.c0();
                        return;
                }
            }
        });
        r0();
        oh9 oh9Var2 = new oh9(this.resourceProvider, context, true);
        this.H = oh9Var2;
        oh9Var2.setSorting(wh9Var.q);
        Y(this.H, false);
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final fi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view42) {
                switch (r3) {
                    case 0:
                        wh9 wh9Var2 = this.b.e;
                        if (wh9Var2 != null) {
                            if (wh9Var2.m()) {
                                wh9Var2.r(true, true, true);
                            } else {
                                wh9Var2.r(true, false, false);
                            }
                            qh2Var.a(wh9Var2.m(), true);
                            return;
                        }
                        return;
                    default:
                        final fi9 fi9Var = this.b;
                        wh9 wh9Var3 = fi9Var.e;
                        if (fi9Var.Y) {
                            hx5 K = hx5.K(fi9Var, fi9Var.H);
                            K.b(2131231897, ue6.M0(2131745858, null), new tg9(fi9Var, (byte) 1), false);
                            K.b(2131231895, ue6.M0(2131745862, null), new tg9(fi9Var, (byte) 2), false);
                            K.b(2131231896, ue6.M0(2131745860, null), new tg9(fi9Var, (byte) 3), false);
                            boolean h = wh9Var3.h();
                            boolean g = wh9Var3.g();
                            int i3 = (wh9Var3.f() ? 1 : 0) + (g ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final au8 au8Var = new au8(fi9Var, K, qh2Var, a8VarArr, (byte) 11);
                            if (i3 > 1 && wh9Var3.h()) {
                                boolean z = wh9Var3.t;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        au8 au8Var2 = au8Var;
                                        fi9 fi9Var2 = fi9Var;
                                        switch (b) {
                                            case 0:
                                                wh9 wh9Var4 = fi9Var2.e;
                                                wh9Var4.r(wh9Var4.s, !wh9Var4.t, wh9Var4.u);
                                                au8Var2.run();
                                                return;
                                            case 1:
                                                wh9 wh9Var5 = fi9Var2.e;
                                                wh9Var5.r(!wh9Var5.s, wh9Var5.t, wh9Var5.u);
                                                au8Var2.run();
                                                return;
                                            default:
                                                wh9 wh9Var6 = fi9Var2.e;
                                                wh9Var6.r(wh9Var6.s, wh9Var6.t, !wh9Var6.u);
                                                au8Var2.run();
                                                return;
                                        }
                                    }
                                }, ue6.M0(2131749393, null), z);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && wh9Var3.g()) {
                                boolean z2 = wh9Var3.s;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        au8 au8Var2 = au8Var;
                                        fi9 fi9Var2 = fi9Var;
                                        switch (b) {
                                            case 0:
                                                wh9 wh9Var4 = fi9Var2.e;
                                                wh9Var4.r(wh9Var4.s, !wh9Var4.t, wh9Var4.u);
                                                au8Var2.run();
                                                return;
                                            case 1:
                                                wh9 wh9Var5 = fi9Var2.e;
                                                wh9Var5.r(!wh9Var5.s, wh9Var5.t, wh9Var5.u);
                                                au8Var2.run();
                                                return;
                                            default:
                                                wh9 wh9Var6 = fi9Var2.e;
                                                wh9Var6.r(wh9Var6.s, wh9Var6.t, !wh9Var6.u);
                                                au8Var2.run();
                                                return;
                                        }
                                    }
                                }, ue6.M0(2131749395, null), z2);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && wh9Var3.f()) {
                                boolean z3 = wh9Var3.u;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        au8 au8Var2 = au8Var;
                                        fi9 fi9Var2 = fi9Var;
                                        switch (b) {
                                            case 0:
                                                wh9 wh9Var4 = fi9Var2.e;
                                                wh9Var4.r(wh9Var4.s, !wh9Var4.t, wh9Var4.u);
                                                au8Var2.run();
                                                return;
                                            case 1:
                                                wh9 wh9Var5 = fi9Var2.e;
                                                wh9Var5.r(!wh9Var5.s, wh9Var5.t, wh9Var5.u);
                                                au8Var2.run();
                                                return;
                                            default:
                                                wh9 wh9Var6 = fi9Var2.e;
                                                wh9Var6.r(wh9Var6.s, wh9Var6.t, !wh9Var6.u);
                                                au8Var2.run();
                                                return;
                                        }
                                    }
                                }, ue6.M0(2131749392, null), z3);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, gl.M(-8.0f));
                            fi9Var.p0(fi9Var.H, K);
                            return;
                        }
                        return;
                }
            }
        });
        oh9 oh9Var3 = new oh9(this.resourceProvider, context, true);
        this.I = oh9Var3;
        oh9Var3.setValue(ue6.M0(2131750340, null));
        Y(this.I, false);
        this.I.setOnClickListener(new View.OnClickListener(this) {
            public final fi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                fi9 fi9Var = this.b;
                switch (b) {
                    case 0:
                        fi9Var.d0(context2);
                        return;
                    case 1:
                        fi9Var.e0(context2);
                        return;
                    default:
                        fi9Var.g0(context2);
                        return;
                }
            }
        });
        oh9 oh9Var4 = new oh9(this.resourceProvider, context, true);
        this.M = oh9Var4;
        oh9Var4.setValue(ue6.M0(2131750341, null));
        Y(this.M, false);
        this.M.setOnClickListener(new View.OnClickListener(this) {
            public final fi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                fi9 fi9Var = this.b;
                switch (b) {
                    case 0:
                        fi9Var.d0(context2);
                        return;
                    case 1:
                        fi9Var.e0(context2);
                        return;
                    default:
                        fi9Var.g0(context2);
                        return;
                }
            }
        });
        oh9 oh9Var5 = new oh9(this.resourceProvider, context, true);
        this.N = oh9Var5;
        oh9Var5.setValue(ue6.M0(2131750333, null));
        Y(this.N, true);
        this.N.setOnClickListener(new View.OnClickListener(this) {
            public final fi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                fi9 fi9Var = this.b;
                switch (b) {
                    case 0:
                        fi9Var.d0(context2);
                        return;
                    case 1:
                        fi9Var.e0(context2);
                        return;
                    default:
                        fi9Var.g0(context2);
                        return;
                }
            }
        });
        rl4 rl4Var = new rl4(getParentActivity());
        this.O = rl4Var;
        sraVar.addView(rl4Var, rxe.c(-1.0f, -1));
        m0(false, false);
        return sraVar;
    }

    public final void d0(Context context) {
        if (this.Y) {
            wh9 wh9Var = this.e;
            if (wh9Var.g.isEmpty()) {
                return;
            }
            hx5 hx5Var = new hx5(this, this.I, false, false);
            hx5Var.t = false;
            hx5Var.j0 = true;
            hx5Var.d0(0.0f, gl.M(-8.0f));
            hx5Var.c0 = true;
            hx5Var.p = new jo1(hx5Var, (byte) 4);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(wh9Var.g);
            Collections.sort(arrayList, new xg9(this, (byte) 1));
            l44 l44Var = new l44(this, new yg9(this, strArr, arrayList, (byte) 1), new zg9(this, r13, (byte) 1), null, (byte) 3);
            l44Var.g3.r = false;
            qec[] qecVarArr = {l44Var};
            n0(l44Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232756);
            xtb.s(imageView, zsb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, rxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            fv3 fv3Var = new fv3(context, this.resourceProvider);
            fv3Var.setTextSize(1, 16.0f);
            fv3Var.setInputType(573441);
            fv3Var.setRawInputType(573441);
            xtb.D(fv3Var, zsb.A6, this.resourceProvider);
            xtb.l(fv3Var, 30, zsb.G6, this.resourceProvider);
            fv3Var.setCursorSize(gl.M(19.0f));
            fv3Var.setCursorWidth(1.5f);
            fv3Var.setHint(ue6.M0(2131749948, null));
            xtb.X(fv3Var, zsb.E8, this.resourceProvider);
            fv3Var.setBackground(null);
            frameLayout.addView(fv3Var, rxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 13));
            if (arrayList.size() > 8) {
                hx5Var.r(frameLayout, rxe.o(-1, 44));
                hx5Var.k();
            }
            if (!wh9Var.k.isEmpty()) {
                hx5Var.b(2131232365, ue6.M0(2131745390, null), new ah9(this, qecVarArr, hx5Var, (byte) 1), false);
            }
            hx5Var.q(l44Var);
            p0(this.I, hx5Var);
        }
    }

    public final void e0(Context context) {
        if (this.Y) {
            wh9 wh9Var = this.e;
            if (wh9Var.h.isEmpty()) {
                return;
            }
            hx5 hx5Var = new hx5(this, this.M, false, false);
            hx5Var.t = false;
            hx5Var.j0 = true;
            hx5Var.d0(0.0f, gl.M(-8.0f));
            hx5Var.c0 = true;
            hx5Var.p = new jo1(hx5Var, (byte) 3);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(wh9Var.h);
            Collections.sort(arrayList, new xg9(this, (byte) 0));
            l44 l44Var = new l44(this, new yg9(this, strArr, arrayList, (byte) 0), new zg9(this, r13, (byte) 0), null, (byte) 4);
            l44Var.g3.r = false;
            qec[] qecVarArr = {l44Var};
            n0(l44Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232756);
            xtb.s(imageView, zsb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, rxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            fv3 fv3Var = new fv3(context, this.resourceProvider);
            fv3Var.setTextSize(1, 16.0f);
            fv3Var.setInputType(573441);
            fv3Var.setRawInputType(573441);
            xtb.D(fv3Var, zsb.A6, this.resourceProvider);
            xtb.l(fv3Var, 30, zsb.G6, this.resourceProvider);
            fv3Var.setCursorSize(gl.M(19.0f));
            fv3Var.setCursorWidth(1.5f);
            fv3Var.setHint(ue6.M0(2131749948, null));
            xtb.X(fv3Var, zsb.E8, this.resourceProvider);
            fv3Var.setBackground(null);
            frameLayout.addView(fv3Var, rxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 14));
            if (arrayList.size() > 8) {
                hx5Var.r(frameLayout, rxe.o(-1, 44));
                hx5Var.k();
            }
            if (!wh9Var.l.isEmpty()) {
                hx5Var.b(2131232365, ue6.M0(2131745390, null), new ah9(this, qecVarArr, hx5Var, (byte) 0), false);
            }
            hx5Var.q(l44Var);
            p0(this.M, hx5Var);
        }
    }

    public final void f0(ih9 ih9Var) {
        if (this.simpleActionBar.N) {
            return;
        }
        hx5 K = hx5.K(this, ih9Var);
        ih9Var.b(K, new ug9(this, (byte) 2), new ma8(this, ih9Var, K, (byte) 22));
    }

    public final void g0(Context context) {
        if (this.Y) {
            wh9 wh9Var = this.e;
            if (wh9Var.i.isEmpty()) {
                return;
            }
            hx5 hx5Var = new hx5(this, this.N, false, false);
            hx5Var.t = false;
            hx5Var.j0 = true;
            hx5Var.d0(0.0f, gl.M(-8.0f));
            hx5Var.c0 = true;
            hx5Var.p = new jo1(hx5Var, (byte) 6);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(wh9Var.i);
            Collections.sort(arrayList, new xg9(this, (byte) 2));
            l44 l44Var = new l44(this, new yg9(this, strArr, arrayList, (byte) 3), new zg9(this, r14, (byte) 3), null, (byte) 5);
            l44Var.g3.r = false;
            qec[] qecVarArr = {l44Var};
            n0(l44Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232756);
            xtb.s(imageView, zsb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, rxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            fv3 fv3Var = new fv3(context, this.resourceProvider);
            fv3Var.setTextSize(1, 16.0f);
            fv3Var.setInputType(573441);
            fv3Var.setRawInputType(573441);
            xtb.D(fv3Var, zsb.A6, this.resourceProvider);
            xtb.l(fv3Var, 30, zsb.G6, this.resourceProvider);
            fv3Var.setCursorSize(gl.M(19.0f));
            fv3Var.setCursorWidth(1.5f);
            fv3Var.setHint(ue6.M0(2131749948, null));
            xtb.X(fv3Var, zsb.E8, this.resourceProvider);
            fv3Var.setBackground(null);
            frameLayout.addView(fv3Var, rxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 11));
            if (arrayList.size() > 8) {
                hx5Var.r(frameLayout, rxe.o(-1, 44));
                hx5Var.k();
            }
            if (!wh9Var.m.isEmpty()) {
                hx5Var.b(2131232365, ue6.M0(2131745390, null), new ah9(this, qecVarArr, hx5Var, (byte) 2), false);
            }
            hx5Var.q(l44Var);
            p0(this.N, hx5Var);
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
            hx5 hx5Var = new hx5(this, this.G, false, false);
            hx5Var.t = false;
            hx5Var.j0 = true;
            hx5Var.d0(0.0f, gl.M(-8.0f));
            hx5Var.c0 = true;
            hx5Var.p = new jo1(hx5Var, (byte) 5);
            String[] strArr = {""};
            l44 l44Var = new l44(this, new yg9(this, strArr, Z, (byte) 2), new zg9(this, r12, (byte) 2), null, (byte) 1);
            l44Var.g3.r = false;
            qec[] qecVarArr = {l44Var};
            n0(l44Var);
            if (Z.size() > 8) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(2131232756);
                xtb.s(imageView, zsb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
                frameLayout.addView(imageView, rxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                fv3 fv3Var = new fv3(parentActivity, this.resourceProvider);
                fv3Var.setTextSize(1, 16.0f);
                fv3Var.setInputType(573441);
                fv3Var.setRawInputType(573441);
                xtb.D(fv3Var, zsb.A6, this.resourceProvider);
                xtb.l(fv3Var, 30, zsb.G6, this.resourceProvider);
                fv3Var.setCursorSize(gl.M(19.0f));
                fv3Var.setCursorWidth(1.5f);
                fv3Var.setHint(ue6.M0(2131749948, null));
                xtb.X(fv3Var, zsb.E8, this.resourceProvider);
                fv3Var.setBackground(null);
                frameLayout.addView(fv3Var, rxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 12));
                hx5Var.r(frameLayout, rxe.o(-1, 44));
                hx5Var.k();
            }
            hx5Var.q(l44Var);
            p0(this.G, hx5Var);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().H0) && yn2.h(getThemedColor(zsb.a7)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == yfc.h(this.currentAccount).e()) {
            this.e.q(tL_starGiftUnique);
            if (j == yfc.h(this.currentAccount).e()) {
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
        fh9 fh9Var = new fh9(bundle, tL_starGiftUnique, j);
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof yx0) && z) {
                ((yx0) dialog).M0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(fh9Var, false, z);
            }
        } else {
            presentFragment(fh9Var, true, z);
        }
        phc phcVar = this.f;
        if (phcVar != null) {
            phcVar.a(Boolean.valueOf(z));
        }
    }

    public final void k0(qec[] qecVarArr, cdc cdcVar, View view) {
        Object obj = cdcVar.H;
        if (obj instanceof TL_stars.StarGift) {
            long j = ((TL_stars.StarGift) obj).id;
            wh9 wh9Var = this.e;
            ArrayList arrayList = new ArrayList(wh9Var.b);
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
            ArrayList arrayList2 = wh9Var.b;
            if (!arrayList.isEmpty() && !arrayList.equals(arrayList2)) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                wh9Var.g.clear();
                wh9Var.h.clear();
                wh9Var.i.clear();
                wh9Var.k.clear();
                wh9Var.l.clear();
                wh9Var.m.clear();
                wh9Var.j = 0L;
                wh9Var.n();
                wh9Var.p();
            }
            v0();
            r0();
            qec qecVar = qecVarArr[0];
            if (qecVar != null) {
                qecVar.g3.O(true);
            }
        }
    }

    public final void l0(cdc cdcVar) {
        Object obj = cdcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            tza tzaVar = new tza(getParentActivity(), this.currentAccount, this.b, this.resourceProvider, null);
            tzaVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.e);
            tzaVar.I2 = new dh9(this);
            showDialog(tzaVar);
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
            ofFloat.addUpdateListener(new bh9(this, (byte) 0));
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
        ofFloat.addUpdateListener(new bh9(this, (byte) 1));
        this.T.setDuration(220L);
        this.T.setInterpolator(q53.f);
        this.T.start();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        hqa hqaVar = this.simpleActionBar;
        if (hqaVar != null && hqaVar.getOccupyStatusBar()) {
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
            int p1 = zsb.p1(0.1f, getThemedColor(zsb.Fi));
            if (p1 != this.a0) {
                this.a0 = p1;
                TextView textView = this.w;
                if (textView != null) {
                    zsb.F1(textView.getBackground(), p1, true);
                }
                LinearLayout linearLayout = this.b0;
                if (linearLayout != null) {
                    zsb.F1(linearLayout.getBackground(), p1, true);
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void p0(oh9 oh9Var, hx5 hx5Var) {
        if (!(oh9Var.getParent() instanceof FrameLayout)) {
            hx5Var.c0();
        } else {
            q0((FrameLayout) oh9Var.getParent(), oh9Var, true, hx5Var);
        }
    }

    public final void q0(FrameLayout frameLayout, View view, boolean z, hx5 hx5Var) {
        qqa simpleMenuOverlay = getSimpleMenuOverlay();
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

    public final void r0() {
        String H;
        if (this.G == null) {
            return;
        }
        int size = this.e.b.size();
        oh9 oh9Var = this.G;
        if (size <= 1) {
            H = ue6.M0(2131749967, null);
        } else {
            H = ue6.H(',', "Gift2ResaleFilterCollections", size);
        }
        oh9Var.setValue(H);
    }

    public final void s0(boolean z) {
        float f;
        float f2;
        xv8 xv8Var = this.x;
        if (xv8Var == null || this.y == z) {
            return;
        }
        this.y = z;
        xv8Var.setVisibility(0);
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
        hqa hqaVar = this.simpleActionBar;
        if (hqaVar == null) {
            return;
        }
        int i = this.e.f;
        if (i <= 0) {
            H = ue6.M0(2131749946, null);
        } else {
            H = ue6.H(',', "Gift2ListingsCount", i);
        }
        hqaVar.setSubtitle(H);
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
            ArrayList arrayList2 = f2b.v(this.currentAccount, false).H;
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
