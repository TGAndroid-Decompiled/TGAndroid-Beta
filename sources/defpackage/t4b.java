package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class t4b extends e implements ss7 {
    public final ArrayList A0;
    public final ArrayList B0;
    public final ArrayList C0;
    public boolean D0;
    public boolean E0;
    public h4b F0;
    public l8b G0;
    public g4b H;
    public int H0;
    public g4b I;
    public final o6a I0;
    public g4b J;
    public r7g J0;
    public q4b K;
    public PorterDuffColorFilter K0;
    public g4b L;
    public int L0;
    public g4b M;
    public g4b N;
    public g4b O;
    public g4b P;
    public g4b Q;
    public final ArrayList R;
    public final ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public o82 V;
    public gw5 W;
    public l86 X;
    public final wr Y;
    public d79 Z;
    public lqb a;
    public a4b a0;
    public final long b;
    public w3b b0;
    public boolean c;
    public qy c0;
    public g4b d;
    public gh0 d0;
    public g4b e;
    public LinearLayout e0;
    public p4b f;
    public final boolean f0;
    public final boolean g0;
    public g4b h;
    public final boolean h0;
    public long i0;
    public long j0;
    public final bf[] k0;
    public u3b l0;
    public sh1 m0;
    public g4b n;
    public gk1 n0;
    public View o0;
    public FrameLayout p0;
    public zn0 q0;
    public g4b r;
    public final boolean r0;
    public g4b s;
    public jn6 s0;
    public FrameLayout t0;
    public n45[] u0;
    public int v0;
    public g4b w;
    public final SparseIntArray w0;
    public g4b x;
    public final SparseIntArray x0;
    public g4b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public t4b(Bundle bundle) {
        super(bundle);
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.Y = new wr(50);
        this.k0 = new bf[1];
        this.v0 = -1;
        this.w0 = new SparseIntArray();
        this.x0 = new SparseIntArray();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = new ArrayList();
        this.B0 = new ArrayList();
        this.C0 = new ArrayList();
        this.E0 = true;
        this.I0 = new o6a(this, (byte) 6);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.f0 = bundle.getBoolean("is_megagroup", false);
        this.g0 = bundle.getBoolean("start_from_boosts", false);
        this.h0 = bundle.getBoolean("start_from_monetization", false);
        this.r0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().P0(j);
    }

    public static e l0(boolean z, iqb iqbVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", iqbVar.id);
        bundle.putBoolean("is_megagroup", iqbVar.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        lqb P0 = gg7.w1(zhf.w0).P0(iqbVar.id);
        if (P0 != null && (P0.can_view_stats || P0.can_view_stars_revenue)) {
            return new t4b(bundle);
        }
        return new zp0(-iqbVar.id);
    }

    public static ll1 m0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new ll1(jSONObject);
        }
        if (i == 1) {
            return new ll1(jSONObject);
        }
        if (i == 2) {
            ?? ll1Var = new ll1(jSONObject);
            int length = ((kl1) ll1Var.d.get(0)).a.length;
            int size = ll1Var.d.size();
            ll1Var.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = ll1Var.l;
                if (i2 < length) {
                    jArr[i2] = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        long[] jArr2 = ll1Var.l;
                        jArr2[i2] = jArr2[i2] + ((kl1) ll1Var.d.get(i3)).a[i2];
                    }
                    i2++;
                } else {
                    ll1Var.m = new k49(jArr);
                    return ll1Var;
                }
            }
        } else if (i == 4) {
            ?? ll1Var2 = new ll1(jSONObject);
            if (z) {
                long[] jArr3 = new long[ll1Var2.d.size()];
                int[] iArr = new int[ll1Var2.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < ll1Var2.d.size(); i4++) {
                    int length2 = ll1Var2.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((kl1) ll1Var2.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < ll1Var2.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > ll1Var2.a.length / 2.0f) {
                        arrayList.add((kl1) ll1Var2.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    ll1Var2.d.remove((kl1) obj);
                }
            }
            int length3 = ((kl1) ll1Var2.d.get(0)).a.length;
            int size3 = ll1Var2.d.size();
            ll1Var2.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = ll1Var2.l;
                if (i8 < length3) {
                    jArr4[i8] = 0;
                    for (int i9 = 0; i9 < size3; i9++) {
                        long[] jArr5 = ll1Var2.l;
                        jArr5[i8] = jArr5[i8] + ((kl1) ll1Var2.d.get(i9)).a[i8];
                    }
                    i8++;
                } else {
                    new k49(jArr4);
                    return ll1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static g4b n0(gzc gzcVar, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (gzcVar == null || (gzcVar instanceof jzc)) {
            return null;
        }
        g4b g4bVar = new g4b(str, i);
        g4bVar.m = z;
        if (gzcVar instanceof hzc) {
            try {
                ll1 m0 = m0(new JSONObject(((hzc) gzcVar).json.data), i, z);
                g4bVar.d = m0;
                if (m0 != null) {
                    m0.h = gzcVar.rate;
                }
                g4bVar.g = ((hzc) gzcVar).zoom_token;
                if (m0 == null || (jArr2 = m0.a) == null || jArr2.length < 2) {
                    g4bVar.l = true;
                }
                if (i == 4 && m0 != null && (jArr = m0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    g4bVar.e = new nta(m0, j);
                    g4bVar.c = j;
                    return g4bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (gzcVar instanceof izc) {
            g4bVar.f = ((izc) gzcVar).token;
        }
        return g4bVar;
    }

    public static void u0(g4b g4bVar, ArrayList arrayList, cwe cweVar) {
        ll1 ll1Var;
        int i;
        if (g4bVar != null && (ll1Var = g4bVar.d) != null) {
            ArrayList arrayList2 = ll1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                kl1 kl1Var = (kl1) obj;
                int i3 = kl1Var.g;
                if (i3 >= 0) {
                    if (!ave.e1(i3)) {
                        int i4 = kl1Var.g;
                        if (ave.I == ave.J) {
                            i = kl1Var.i;
                        } else {
                            i = kl1Var.h;
                        }
                        ave.z1(i4, i, false);
                        ave.Zl[kl1Var.g] = kl1Var.h;
                    }
                    arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, kl1Var.g));
                }
            }
        }
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t4b.A0():void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.j7));
        hashSet.add(Integer.valueOf(ave.p6));
        hashSet.add(Integer.valueOf(ave.o6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.ak));
        hashSet.add(Integer.valueOf(ave.r6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.b5));
        hashSet.add(Integer.valueOf(ave.Mj));
        hashSet.add(Integer.valueOf(ave.Lj));
        hashSet.add(Integer.valueOf(ave.Kj));
        hashSet.add(Integer.valueOf(ave.Jj));
        hashSet.add(Integer.valueOf(ave.Ij));
        hashSet.add(Integer.valueOf(ave.Hj));
        hashSet.add(Integer.valueOf(ave.d5));
        hashSet.add(Integer.valueOf(ave.u6));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        boolean z2;
        FrameLayout frameLayout;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        t4b t4bVar = this;
        t4bVar.setHasOwnBackground(true);
        t4bVar.d0 = new gh0((wue) null);
        gg7 w1 = gg7.w1(t4bVar.currentAccount);
        long j = t4bVar.b;
        iqb O0 = w1.O0(Long.valueOf(j));
        lqb P0 = gg7.w1(t4bVar.currentAccount).P0(j);
        if (P0 != null && P0.can_view_stats) {
            z = true;
        } else {
            z = false;
        }
        boolean R = gd2.R(O0);
        if (P0 != null && (P0.can_view_revenue || P0.can_view_stars_revenue)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(n45.c(context, t4bVar.resourceProvider, m45.N, 2131744310));
        }
        arrayList.add(n45.c(context, t4bVar.resourceProvider, m45.T, 2131753118));
        if (z2) {
            arrayList.add(n45.c(context, t4bVar.resourceProvider, m45.U, 2131748008));
        }
        t4bVar.u0 = (n45[]) arrayList.toArray(new n45[0]);
        jn6 jn6Var = new jn6(context, t4bVar.resourceProvider);
        t4bVar.s0 = jn6Var;
        jn6Var.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        t4bVar.s0.setMaxWidth(pm.M(344.0f));
        t4bVar.s0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        t4bVar.t0 = frameLayout2;
        frameLayout2.setOnClickListener(new u20((byte) 1));
        t4bVar.t0.addView(t4bVar.s0, g2i.e(-1, 72, 81));
        t4bVar.t0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            n45[] n45VarArr = t4bVar.u0;
            if (i3 >= n45VarArr.length) {
                break;
            }
            n45 n45Var = n45VarArr[i3];
            n45Var.setOnClickListener(new v0(t4bVar, i3, (byte) 28));
            t4bVar.s0.addView(t4bVar.u0[i3]);
            t4bVar.s0.j(n45Var, true, false);
            i3++;
        }
        t4bVar.l0 = new u3b(t4bVar, t4bVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            sh1 sh1Var = new sh1(t4bVar, -j, t4bVar.getResourceProvider());
            t4bVar.m0 = sh1Var;
            sh1Var.J.setCaptureSectionsDecoratorAllowed(true);
            t4bVar.glassEngine.b(t4bVar.m0.J);
        }
        if (z2) {
            Activity parentActivity = t4bVar.getParentActivity();
            int i4 = t4bVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            wue resourceProvider = t4bVar.getResourceProvider();
            j35 j35Var = t4bVar.glassEngine;
            if (gd2.V(O0) && P0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            gk1 gk1Var = new gk1(parentActivity, t4bVar, i4, j2, resourceProvider, j35Var, z4, P0.can_view_stars_revenue);
            t4bVar = t4bVar;
            t4bVar.n0 = gk1Var;
            gk1Var.a1.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        t4bVar.l0.setAdapter(new v3b(t4bVar, z5, R, z2, frameLayout4));
        boolean z6 = t4bVar.r0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        t4bVar.c = z3;
        if (z3) {
            if (t4bVar.g0) {
                t4bVar.l0.setPosition(z5 ? 1 : 0);
            } else if (t4bVar.h0) {
                u3b u3bVar = t4bVar.l0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                u3bVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        t4bVar.w0(t4bVar.l0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(t4bVar.getParentActivity());
        frameLayout5.addView(t4bVar.l0, g2i.g());
        View view = new View(context);
        t4bVar.o0 = view;
        frameLayout5.addView(view, g2i.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        t4bVar.p0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(t4bVar.p0, g2i.g());
        frameLayout5.addView(t4bVar.simpleActionBar);
        if (t4bVar.c) {
            t4bVar.setBulletinDelegate(new k00((byte) 13));
            t4bVar.t0.setBackground(t4bVar.getBaseSimpleGlass().d(t4bVar.t0));
            frameLayout5.addView(t4bVar.t0, g2i.e(i, -2, 80));
        }
        t4bVar.fragmentView = frameLayout5;
        gw5 gw5Var = new gw5((byte) 1, context, t4bVar);
        t4bVar.W = gw5Var;
        gw5Var.setCaptureSectionsDecoratorAllowed(true);
        t4bVar.W.setSections(true);
        t4bVar.W.setClipToPadding(false);
        t4bVar.glassEngine.b(t4bVar.W);
        t4bVar.W.z1();
        LinearLayout linearLayout = new LinearLayout(context);
        t4bVar.e0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        t4bVar.Z = imageView;
        imageView.setAutoRepeat(true);
        t4bVar.Z.f(2131624240, 120, 120, null);
        t4bVar.Z.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        int i5 = ave.xj;
        bwe.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(rf6.M0(2131748413, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = ave.yj;
        bwe.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(rf6.M0(2131748412, null));
        textView2.setGravity(1);
        t4bVar.e0.addView(t4bVar.Z, g2i.t(120, 120, 1, 0, 0, 0, 20));
        t4bVar.e0.addView(textView, g2i.t(-2, -2, 1, 0, 0, 0, 10));
        t4bVar.e0.addView(textView2, g2i.r(-2, -2, 1));
        frameLayout4.addView(t4bVar.e0, g2i.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        a4b a4bVar = t4bVar.a0;
        if (a4bVar == null) {
            a4bVar = new a4b(t4bVar);
            t4bVar.a0 = a4bVar;
        }
        t4bVar.W.setAdapter(a4bVar);
        l86 l86Var = new l86();
        t4bVar.X = l86Var;
        t4bVar.W.setLayoutManager(l86Var);
        t4bVar.b0 = new ad3();
        t4bVar.W.setItemAnimator(null);
        t4bVar.W.l(new pma(t4bVar, (byte) 7));
        t4bVar.W.setOnItemClickListener(new t39(t4bVar, (byte) 17));
        t4bVar.W.setOnItemLongClickListener(new t3b(t4bVar));
        frameLayout4.addView(t4bVar.W);
        t4bVar.V = new o82(context, null, false, null);
        iqb O02 = t4bVar.getMessagesController().O0(Long.valueOf(j));
        t4bVar.V.setChatAvatar(O02);
        t4bVar.simpleActionBar.setBackButtonDrawable(new ze0(false));
        poa poaVar = t4bVar.simpleActionBar;
        if (O02 == null) {
            str = "";
        } else {
            str = O02.title;
        }
        poaVar.setTitle(str);
        t4bVar.simpleActionBar.setActionBarMenuOnItemClick(new po8(t4bVar, (byte) 22));
        t4bVar.V.i(ave.v0(null, i5, false), ave.v0(null, i6, false));
        boolean z7 = t4bVar.E0;
        o6a o6aVar = t4bVar.I0;
        if (z7) {
            t4bVar.e0.setAlpha(0.0f);
            pm.i3(o6aVar, 500L);
            t4bVar.e0.setVisibility(0);
            t4bVar.W.setVisibility(8);
        } else {
            pm.r(o6aVar);
            t4bVar.e0.setVisibility(8);
            t4bVar.W.setVisibility(0);
        }
        cn0 c = t4bVar.getBaseSimpleGlass().c.c(t4bVar.s0, u3h.g(t4bVar.resourceProvider), false);
        qp8.s(c, pm.M(28.0f), 7.666f);
        t4bVar.s0.setBackground(c);
        t4bVar.glassEngine.c(t4bVar.l0);
        xh0 baseSimpleGlass = t4bVar.getBaseSimpleGlass();
        u3b u3bVar2 = t4bVar.l0;
        poa poaVar2 = t4bVar.simpleActionBar;
        wue wueVar = t4bVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = u3bVar2;
        baseSimpleGlass.a.c(u3bVar2);
        baseSimpleGlass.l(frameLayout5, poaVar2, wueVar);
        t4bVar.q0 = new zn0(0, new t3b(t4bVar), t43.h, 380L, false);
        gk1 gk1Var2 = t4bVar.n0;
        if (gk1Var2 != null) {
            xh0 baseSimpleGlass2 = t4bVar.getBaseSimpleGlass();
            View view2 = gk1Var2.d1.e;
            cn0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(u3h.m(gk1Var2.q0));
            c2.r(pm.M(9.66f));
            c2.s(pm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = t4bVar.n0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            pm.F2(transactionTabs);
            t4bVar.p0.addView(transactionTabs, layoutParams);
            t4bVar.n0.setTabsPinnedChangedListener(new jva(t4bVar, (byte) 13));
            t4bVar.q0.a(t4bVar.n0.i0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new gc(t4bVar, (byte) 11));
        t4bVar.getBaseSimpleGlass().p = new dj3(t4bVar, frameLayout5, new df(frameLayout5, (byte) 2), (byte) 1);
        t4bVar.getBaseSimpleGlass().o = null;
        t4bVar.simpleActionBar.setBackground(null);
        t4bVar.o0.setBackground(t4bVar.getBaseSimpleGlass().b(t4bVar.o0));
        pm.F2(t4bVar.V.e);
        frameLayout5.addView(t4bVar.V.e, g2i.e(42, 42, 53));
        t4bVar.k0();
        t4bVar.fragmentView.setBackgroundColor(t4bVar.getThemedColor(ave.U6));
        t4bVar.F0 = new h4b(t4bVar.a0, t4bVar.X);
        return t4bVar.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        e eVar;
        e eVar2;
        e eVar3 = null;
        int i3 = 0;
        if (i == ws7.G5) {
            if (((l8b) objArr[0]) == this.G0) {
                t0();
                y0();
                if (this.a0 != null) {
                    this.W.setItemAnimator(null);
                    this.F0.e();
                }
            }
        } else if (i == ws7.Y2) {
            if (getParentLayout() != null) {
                iqb iqbVar = (iqb) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) vp1.n(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof u92) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) vp1.n(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) vp1.n(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof wu1) {
                        x3h.f(eVar3, iqbVar, true);
                        return;
                    }
                    return;
                }
                finishFragment();
                if (eVar2 instanceof ProfileActivity) {
                    x3h.f(eVar2, iqbVar, false);
                }
            }
        } else if (i == ws7.C) {
            if (((Integer) objArr[10]).intValue() == this.classGuid) {
                ArrayList arrayList2 = (ArrayList) objArr[2];
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i4 = 0;
                while (true) {
                    arrayList = this.y0;
                    if (i4 >= size) {
                        break;
                    }
                    z77 z77Var = (z77) arrayList2.get(i4);
                    int i5 = this.w0.get(z77Var.j1(), -1);
                    if (i5 >= 0 && ((r4b) arrayList.get(i5)).b() == z77Var.j1()) {
                        if (z77Var.Z) {
                            arrayList3.add((r4b) arrayList.get(i5));
                        } else {
                            ((r4b) arrayList.get(i5)).b = z77Var;
                        }
                    }
                    i4++;
                }
                arrayList.removeAll(arrayList3);
                ArrayList arrayList4 = this.z0;
                arrayList4.clear();
                int size2 = arrayList.size();
                while (true) {
                    if (i3 >= size2) {
                        break;
                    }
                    r4b r4bVar = (r4b) arrayList.get(i3);
                    if (r4bVar.b == null) {
                        this.v0 = r4bVar.b();
                        break;
                    } else {
                        arrayList4.add(r4bVar);
                        i3++;
                    }
                }
                if (arrayList4.size() < 20) {
                    r0();
                }
                y0();
                if (this.a0 != null) {
                    this.W.setItemAnimator(null);
                    this.F0.e();
                }
            }
        } else if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            if (lqbVar.id == this.b && this.a == null) {
                this.a = lqbVar;
                s0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        g4b g4bVar;
        g4b g4bVar2;
        q20 q20Var = new q20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new dwe(this.W, 0, new Class[]{nl1.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.d5));
        if (this.f0) {
            while (i < 6) {
                if (i == 0) {
                    g4bVar2 = this.d;
                } else if (i == 1) {
                    g4bVar2 = this.L;
                } else if (i == 2) {
                    g4bVar2 = this.M;
                } else if (i == 3) {
                    g4bVar2 = this.N;
                } else if (i == 4) {
                    g4bVar2 = this.O;
                } else {
                    g4bVar2 = this.P;
                }
                u0(g4bVar2, arrayList, q20Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    g4bVar = this.d;
                } else if (i == 1) {
                    g4bVar = this.h;
                } else if (i == 2) {
                    g4bVar = this.n;
                } else if (i == 3) {
                    g4bVar = this.r;
                } else if (i == 4) {
                    g4bVar = this.s;
                } else if (i == 5) {
                    g4bVar = this.w;
                } else if (i == 6) {
                    g4bVar = this.y;
                } else if (i == 7) {
                    g4bVar = this.e;
                } else if (i == 8) {
                    g4bVar = this.x;
                } else if (i == 9) {
                    g4bVar = this.H;
                } else if (i == 10) {
                    g4bVar = this.I;
                } else {
                    g4bVar = this.J;
                }
                u0(g4bVar, arrayList, q20Var);
                i++;
            }
        }
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (en2.h(ave.v0(null, ave.X5, false)) <= 0.699999988079071d) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        u3b u3bVar;
        if (motionEvent != null && this.n0 != null && (u3bVar = this.l0) != null) {
            View currentView = u3bVar.getCurrentView();
            gk1 gk1Var = this.n0;
            if (currentView == gk1Var && gk1Var.H((motionEvent.getX() - this.l0.getX()) - this.n0.getX(), (motionEvent.getY() - this.l0.getY()) - this.n0.getY())) {
                return false;
            }
        }
        u3b u3bVar2 = this.l0;
        if (u3bVar2 != null && (u3bVar2.b != 0 || u3bVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0() {
        qy qyVar = this.c0;
        if (qyVar != null) {
            qyVar.b = true;
        }
        int childCount = this.W.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.W.getChildAt(i);
            if (childAt instanceof x3b) {
                ((x3b) childAt).b.x0.d(false, true);
            }
        }
    }

    public final void k0() {
        int i;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.o0 != null) {
            int M = pm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.o0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.o0.setLayoutParams(layoutParams);
            }
            A0();
        }
        if (this.c) {
            i = pm.M(72.0f);
        } else {
            i = 0;
        }
        pm.A3(this.V.e, 0, ((a.getCurrentActionBarHeight() - pm.M(42.0f)) / 2) + this.mSystemInsets.b, pm.M(6.0f), 0);
        this.t0.setPadding(0, 0, 0, this.mSystemInsets.d);
        gw5 gw5Var = this.W;
        if (gw5Var != null) {
            ut5 ut5Var = this.mSystemInsets;
            xh0.i(gw5Var, ut5Var.b, ut5Var.d, currentActionBarHeight, i);
        }
        sh1 sh1Var = this.m0;
        if (sh1Var != null) {
            rb9 rb9Var = sh1Var.J;
            ut5 ut5Var2 = this.mSystemInsets;
            xh0.i(rb9Var, ut5Var2.b, ut5Var2.d, currentActionBarHeight, i);
        }
        gk1 gk1Var = this.n0;
        if (gk1Var != null) {
            ut5 ut5Var3 = this.mSystemInsets;
            int i2 = ut5Var3.b;
            int i3 = ut5Var3.d;
            gk1Var.X0 = i2;
            gk1Var.Y0 = i3;
            gk1Var.Z0 = i;
            int z = c50.z(48.0f, i2, -pm.M(8.0f));
            int z2 = c50.z(48.0f, i3, -pm.M(8.0f));
            pgf pgfVar = gk1Var.a1;
            pm.A3(pgfVar, 0, z, 0, z2);
            pgfVar.setPadding(pgfVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - z, pgfVar.getPaddingRight(), (i3 + i) - z2);
            gk1Var.A(-z, -z2);
            gk1Var.C();
            gk1Var.requestLayout();
            gk1Var.invalidate();
        }
    }

    public final void o0(g4b[] g4bVarArr) {
        a4b a4bVar = this.a0;
        if (a4bVar != null) {
            a4bVar.E();
            this.W.setItemAnimator(null);
            this.a0.f();
        }
        this.E0 = false;
        LinearLayout linearLayout = this.e0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            pm.r(this.I0);
            this.e0.animate().alpha(0.0f).setDuration(230L).setListener(new msa(this, (byte) 3));
            this.W.setVisibility(0);
            this.W.setAlpha(0.0f);
            this.W.animate().alpha(1.0f).setDuration(230L).start();
            for (g4b g4bVar : g4bVarArr) {
                if (g4bVar != null && g4bVar.d == null && g4bVar.f != null) {
                    g4bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new qp1(this, g4bVar, (byte) 1));
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        r7g r7gVar = this.J0;
        if (r7gVar != null) {
            r7gVar.a();
            this.J0 = null;
        }
        ws7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        r7g r7gVar2 = new r7g(notificationCenter, this);
        r7gVar2.b(ws7.C);
        r7gVar2.b(ws7.V);
        r7gVar2.b(ws7.Y2);
        r7gVar2.b(ws7.G5);
        this.J0 = r7gVar2;
        t8b S1 = getMessagesController().S1();
        long j = this.b;
        l8b z = S1.z(2, -1, -j, true);
        this.G0 = z;
        if (z != null) {
            this.H0 = z.o();
        }
        if (this.a != null) {
            s0();
        } else {
            gg7.w1(this.currentAccount).h3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        r7g r7gVar = this.J0;
        if (r7gVar != null) {
            r7gVar.a();
            this.J0 = null;
        }
        bf[] bfVarArr = this.k0;
        bf bfVar = bfVarArr[0];
        if (bfVar != null) {
            bfVar.dismiss();
            bfVarArr[0] = null;
        }
        l8b l8bVar = this.G0;
        if (l8bVar != null) {
            l8bVar.z(this.H0);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        k0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            o82 o82Var = this.V;
            if (o82Var != null) {
                o82Var.i(ave.v0(null, ave.xj, false), ave.v0(null, ave.yj, false));
            }
            z0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof pnd) {
            ArrayList<fac> arrayList2 = ((pnd) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new z77(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().p1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        pm.h3(new r3b(this, arrayList, (byte) 1));
    }

    public final void q0(TLObject tLObject) {
        final t4b t4bVar;
        ?? r10;
        String str;
        String str2;
        float abs;
        boolean z;
        float abs2;
        boolean z2;
        float abs3;
        boolean z3;
        float abs4;
        boolean z4;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        float abs5;
        boolean z5;
        float abs6;
        boolean z6;
        float abs7;
        boolean z7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        int i = 10;
        if (tLObject instanceof qsd) {
            qsd qsdVar = (qsd) tLObject;
            final g4b[] g4bVarArr = {n0(qsdVar.iv_interactions_graph, rf6.M0(2131748915, "IVInteractionsChartTitle"), 1, false), n0(qsdVar.followers_graph, rf6.M0(2131750528, "FollowersChartTitle"), 0, false), n0(qsdVar.top_hours_graph, rf6.M0(2131743445, "TopHoursChartTitle"), 0, false), n0(qsdVar.interactions_graph, rf6.M0(2131742939, "ViewsAndSharesChartTitle"), 1, false), n0(qsdVar.growth_graph, rf6.M0(2131749017, "GrowthChartTitle"), 0, false), n0(qsdVar.views_by_source_graph, rf6.M0(2131742938, "ViewsBySourceChartTitle"), 2, false), n0(qsdVar.new_followers_by_source_graph, rf6.M0(2131747875, "NewFollowersBySourceChartTitle"), 2, false), n0(qsdVar.languages_graph, rf6.M0(2131748677, "LanguagesChartTitle"), 4, true), n0(qsdVar.mute_graph, rf6.M0(2131747452, "NotificationsChartTitle"), 0, false), n0(qsdVar.reactions_by_emotion_graph, rf6.M0(2131745916, "ReactionsByEmotionChartTitle"), 2, false), n0(qsdVar.story_interactions_graph, rf6.M0(2131744073, "StoryInteractionsChartTitle"), 1, false), n0(qsdVar.story_reactions_by_emotion_graph, rf6.M0(2131743918, "StoryReactionsByEmotionChartTitle"), 2, false)};
            g4b g4bVar = g4bVarArr[2];
            if (g4bVar != null) {
                g4bVar.n = true;
            }
            ?? obj = new Object();
            r7g a = p4b.a(qsdVar.reactions_per_post);
            str2 = "+";
            obj.o = rf6.M0(2131745909, "ReactionsPerPost");
            obj.p = (String) a.a;
            obj.q = (String) a.b;
            obj.r = ((Boolean) a.c).booleanValue();
            obj.s = ((Boolean) a.d).booleanValue();
            r7g a2 = p4b.a(qsdVar.reactions_per_story);
            obj.t = rf6.M0(2131745908, "ReactionsPerStory");
            obj.u = (String) a2.a;
            obj.v = (String) a2.b;
            obj.w = ((Boolean) a2.c).booleanValue();
            obj.x = ((Boolean) a2.d).booleanValue();
            r7g a3 = p4b.a(qsdVar.views_per_story);
            obj.y = rf6.M0(2131742936, "ViewsPerStory");
            obj.z = (String) a3.a;
            obj.A = (String) a3.b;
            obj.B = ((Boolean) a3.c).booleanValue();
            obj.C = ((Boolean) a3.d).booleanValue();
            r7g a4 = p4b.a(qsdVar.shares_per_story);
            obj.D = rf6.M0(2131744920, "SharesPerStory");
            obj.E = (String) a4.a;
            obj.F = (String) a4.b;
            obj.G = ((Boolean) a4.c).booleanValue();
            obj.H = ((Boolean) a4.d).booleanValue();
            ezc ezcVar = qsdVar.followers;
            String str15 = "TopHoursChartTitle";
            double d = ezcVar.current;
            double d2 = ezcVar.previous;
            int i2 = (int) (d - d2);
            if (d2 == 0.0d) {
                abs5 = 0.0f;
            } else {
                abs5 = Math.abs((i2 / ((float) d2)) * 100.0f);
            }
            obj.a = rf6.M0(2131750528, "FollowersChartTitle");
            obj.b = pm.p0((int) qsdVar.followers.current, 0);
            if (i2 != 0 && abs5 != 0.0f) {
                int i3 = (int) abs5;
                if (abs5 == i3) {
                    Locale locale = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str14 = "";
                    } else {
                        str14 = str2;
                    }
                    obj.c = (str14 + pm.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str13 = "";
                    } else {
                        str13 = str2;
                    }
                    obj.c = String.format(locale2, "%s (%.1f%s)", str13 + pm.p0(i2, 0), Float.valueOf(abs5), "%");
                }
            } else {
                obj.c = "";
            }
            if (i2 >= 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            obj.d = z5;
            ezc ezcVar2 = qsdVar.shares_per_post;
            double d3 = ezcVar2.current;
            double d4 = ezcVar2.previous;
            int i4 = (int) (d3 - d4);
            if (d4 == 0.0d) {
                abs6 = 0.0f;
            } else {
                abs6 = Math.abs((i4 / ((float) d4)) * 100.0f);
            }
            obj.i = rf6.M0(2131744921, "SharesPerPost");
            obj.j = pm.p0((int) qsdVar.shares_per_post.current, 0);
            if (i4 != 0 && abs6 != 0.0f) {
                int i5 = (int) abs6;
                if (abs6 == i5) {
                    Locale locale3 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str12 = "";
                    } else {
                        str12 = str2;
                    }
                    obj.k = (str12 + pm.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    Locale locale4 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str11 = "";
                    } else {
                        str11 = str2;
                    }
                    obj.k = String.format(locale4, "%s (%.1f%s)", str11 + pm.p0(i4, 0), Float.valueOf(abs6), "%");
                }
            } else {
                obj.k = "";
            }
            if (i4 >= 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            obj.l = z6;
            ezc ezcVar3 = qsdVar.views_per_post;
            double d5 = ezcVar3.current;
            double d6 = ezcVar3.previous;
            int i6 = (int) (d5 - d6);
            if (d6 == 0.0d) {
                abs7 = 0.0f;
            } else {
                abs7 = Math.abs((i6 / ((float) d6)) * 100.0f);
            }
            obj.e = rf6.M0(2131742937, "ViewsPerPost");
            obj.f = pm.p0((int) qsdVar.views_per_post.current, 0);
            if (i6 != 0 && abs7 != 0.0f) {
                int i7 = (int) abs7;
                if (abs7 == i7) {
                    Locale locale5 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str10 = "";
                    } else {
                        str10 = str2;
                    }
                    obj.g = (str10 + pm.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    Locale locale6 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str9 = "";
                    } else {
                        str9 = str2;
                    }
                    obj.g = String.format(locale6, "%s (%.1f%s)", str9 + pm.p0(i6, 0), Float.valueOf(abs7), "%");
                }
            } else {
                obj.g = "";
            }
            if (i6 >= 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            obj.h = z7;
            nzc nzcVar = qsdVar.enabled_notifications;
            float f = (float) ((nzcVar.part / nzcVar.total) * 100.0d);
            obj.m = rf6.M0(2131751066, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = vp1.o(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            t4bVar = this;
            t4bVar.f = obj;
            fzc fzcVar = qsdVar.period;
            t4bVar.i0 = fzcVar.max_date * 1000;
            t4bVar.j0 = fzcVar.min_date * 1000;
            ArrayList arrayList3 = t4bVar.y0;
            arrayList3.clear();
            ArrayList arrayList4 = new ArrayList();
            ArrayList<npc> arrayList5 = qsdVar.recent_posts_interactions;
            int size = arrayList5.size();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                npc npcVar = arrayList5.get(i11);
                int i12 = i11 + 1;
                ArrayList<npc> arrayList6 = arrayList5;
                npc npcVar2 = npcVar;
                int i13 = size;
                ?? obj2 = new Object();
                obj2.a = npcVar2;
                if (npcVar2 instanceof opc) {
                    arrayList3.add(obj2);
                    str8 = str15;
                    t4bVar.w0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (npcVar2 instanceof ppc) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    t4bVar.A0.add(obj2);
                    t4bVar.x0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            pm.h3(new r3b(t4bVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((r4b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                wi7 messagesStorage = t4bVar.getMessagesStorage();
                int i14 = t4bVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new gh7(messagesStorage, uze.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -t4bVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            pm.h3(new Runnable(t4bVar) {
                public final t4b b;

                {
                    this.b = t4bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    g4b[] g4bVarArr2 = g4bVarArr;
                    t4b t4bVar2 = this.b;
                    t4bVar2.getClass();
                    switch (b2) {
                        case 0:
                            t4bVar2.r = g4bVarArr2[0];
                            t4bVar2.h = g4bVarArr2[1];
                            t4bVar2.e = g4bVarArr2[2];
                            t4bVar2.n = g4bVarArr2[3];
                            t4bVar2.d = g4bVarArr2[4];
                            t4bVar2.s = g4bVarArr2[5];
                            t4bVar2.w = g4bVarArr2[6];
                            t4bVar2.x = g4bVarArr2[7];
                            t4bVar2.y = g4bVarArr2[8];
                            t4bVar2.H = g4bVarArr2[9];
                            t4bVar2.I = g4bVarArr2[10];
                            t4bVar2.J = g4bVarArr2[11];
                            t4bVar2.o0(g4bVarArr2);
                            return;
                        default:
                            t4bVar2.d = g4bVarArr2[0];
                            t4bVar2.L = g4bVarArr2[1];
                            t4bVar2.M = g4bVarArr2[2];
                            t4bVar2.N = g4bVarArr2[3];
                            t4bVar2.O = g4bVarArr2[4];
                            t4bVar2.P = g4bVarArr2[5];
                            t4bVar2.e = g4bVarArr2[6];
                            t4bVar2.Q = g4bVarArr2[7];
                            t4bVar2.o0(g4bVarArr2);
                            return;
                    }
                }
            });
        } else {
            t4bVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof rsd) {
            rsd rsdVar = (rsd) tLObject;
            g4b n0 = n0(rsdVar.growth_graph, rf6.M0(2131749017, "GrowthChartTitle"), r10, r10);
            g4b n02 = n0(rsdVar.members_graph, rf6.M0(2131749069, "GroupMembersChartTitle"), r10, r10);
            g4b n03 = n0(rsdVar.new_members_by_source_graph, rf6.M0(2131747872, "NewMembersBySourceChartTitle"), 2, r10);
            g4b n04 = n0(rsdVar.languages_graph, rf6.M0(2131748224, "MembersLanguageChartTitle"), 4, true);
            g4b n05 = n0(rsdVar.messages_graph, rf6.M0(2131748063, "MessagesChartTitle"), 2, r10);
            g4b n06 = n0(rsdVar.actions_graph, rf6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            g4b n07 = n0(rsdVar.top_hours_graph, rf6.M0(2131743445, str), r10, r10);
            g4b n08 = n0(rsdVar.weekdays_graph, rf6.M0(2131743446, "TopDaysOfWeekChartTitle"), 4, r10);
            final g4b[] g4bVarArr2 = new g4b[8];
            g4bVarArr2[r10] = n0;
            g4bVarArr2[1] = n02;
            g4bVarArr2[2] = n03;
            g4bVarArr2[3] = n04;
            g4bVarArr2[4] = n05;
            g4bVarArr2[5] = n06;
            g4bVarArr2[6] = n07;
            g4bVarArr2[7] = n08;
            g4b g4bVar2 = g4bVarArr2[6];
            if (g4bVar2 != null) {
                g4bVar2.n = true;
            }
            g4b g4bVar3 = g4bVarArr2[7];
            if (g4bVar3 != null) {
                g4bVar3.o = true;
            }
            ?? obj3 = new Object();
            ezc ezcVar4 = rsdVar.members;
            double d7 = ezcVar4.current;
            double d8 = ezcVar4.previous;
            int i15 = (int) (d7 - d8);
            if (d8 == 0.0d) {
                abs = 0.0f;
            } else {
                abs = Math.abs((i15 / ((float) d8)) * 100.0f);
            }
            obj3.a = rf6.M0(2131748223, "MembersOverviewTitle");
            obj3.b = pm.p0((int) rsdVar.members.current, 0);
            if (i15 != 0 && abs != 0.0f) {
                int i16 = (int) abs;
                if (abs == i16) {
                    Locale locale8 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str7 = "";
                    } else {
                        str7 = str2;
                    }
                    obj3.c = (str7 + pm.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    Locale locale9 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    obj3.c = String.format(locale9, "%s (%.1f%s)", str6 + pm.p0(i15, 0), Float.valueOf(abs), "%");
                }
            } else {
                obj3.c = "";
            }
            if (i15 >= 0) {
                z = true;
            } else {
                z = false;
            }
            obj3.d = z;
            ezc ezcVar5 = rsdVar.viewers;
            double d9 = ezcVar5.current;
            double d10 = ezcVar5.previous;
            int i17 = (int) (d9 - d10);
            if (d10 == 0.0d) {
                abs2 = 0.0f;
            } else {
                abs2 = Math.abs((i17 / ((float) d10)) * 100.0f);
            }
            obj3.i = rf6.M0(2131742941, "ViewingMembers");
            obj3.j = pm.p0((int) rsdVar.viewers.current, 0);
            if (i17 != 0 && abs2 != 0.0f) {
                Locale locale10 = Locale.ENGLISH;
                if (i17 <= 0) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                obj3.k = str5 + pm.p0(i17, 0);
            } else {
                obj3.k = "";
            }
            if (i17 >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            obj3.l = z2;
            ezc ezcVar6 = rsdVar.posters;
            double d11 = ezcVar6.current;
            double d12 = ezcVar6.previous;
            int i18 = (int) (d11 - d12);
            if (d12 == 0.0d) {
                abs3 = 0.0f;
            } else {
                abs3 = Math.abs((i18 / ((float) d12)) * 100.0f);
            }
            obj3.m = rf6.M0(2131746600, "PostingMembers");
            obj3.n = pm.p0((int) rsdVar.posters.current, 0);
            if (i18 != 0 && abs3 != 0.0f) {
                Locale locale11 = Locale.ENGLISH;
                if (i18 <= 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                obj3.o = str4 + pm.p0(i18, 0);
            } else {
                obj3.o = "";
            }
            if (i18 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            obj3.p = z3;
            ezc ezcVar7 = rsdVar.messages;
            double d13 = ezcVar7.current;
            double d14 = ezcVar7.previous;
            int i19 = (int) (d13 - d14);
            if (d14 == 0.0d) {
                abs4 = 0.0f;
            } else {
                abs4 = Math.abs((i19 / ((float) d14)) * 100.0f);
            }
            obj3.e = rf6.M0(2131748054, "MessagesOverview");
            obj3.f = pm.p0((int) rsdVar.messages.current, 0);
            if (i19 != 0 && abs4 != 0.0f) {
                Locale locale12 = Locale.ENGLISH;
                if (i19 <= 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                obj3.g = str3 + pm.p0(i19, 0);
            } else {
                obj3.g = "";
            }
            if (i19 >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            obj3.h = z4;
            t4bVar.K = obj3;
            fzc fzcVar2 = rsdVar.period;
            t4bVar.i0 = fzcVar2.max_date * 1000;
            t4bVar.j0 = fzcVar2.min_date * 1000;
            ArrayList<mzc> arrayList7 = rsdVar.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = rsdVar.top_posters.size();
                    arrayList = t4bVar.R;
                    arrayList2 = t4bVar.S;
                    if (i20 >= size3) {
                        break;
                    }
                    mzc mzcVar = rsdVar.top_posters.get(i20);
                    ArrayList<s8d> arrayList8 = rsdVar.users;
                    ?? obj4 = new Object();
                    obj4.a = n4b.a(arrayList8, mzcVar.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = mzcVar.messages;
                    if (i21 > 0) {
                        sb.append(rf6.G(i21, "messages", new Object[0]));
                    }
                    if (mzcVar.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(rf6.a0("CharactersPerMessage", null, 2131752178, rf6.G(mzcVar.avg_chars, "Characters", new Object[0])));
                    }
                    obj4.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(obj4);
                    }
                    arrayList.add(obj4);
                    i20++;
                    i = i22;
                }
                if (arrayList.size() - arrayList2.size() < 2) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
            }
            ArrayList<kzc> arrayList9 = rsdVar.top_admins;
            if (arrayList9 != null && !arrayList9.isEmpty()) {
                for (int i23 = 0; i23 < rsdVar.top_admins.size(); i23++) {
                    kzc kzcVar = rsdVar.top_admins.get(i23);
                    ArrayList<s8d> arrayList10 = rsdVar.users;
                    ?? obj5 = new Object();
                    obj5.a = n4b.a(arrayList10, kzcVar.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = kzcVar.deleted;
                    if (i24 > 0) {
                        sb2.append(rf6.G(i24, "Deletions", new Object[0]));
                    }
                    if (kzcVar.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(rf6.G(kzcVar.banned, "Bans", new Object[0]));
                    }
                    if (kzcVar.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(rf6.G(kzcVar.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    t4bVar.U.add(obj5);
                }
            }
            ArrayList<lzc> arrayList11 = rsdVar.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < rsdVar.top_inviters.size(); i25++) {
                    lzc lzcVar = rsdVar.top_inviters.get(i25);
                    ArrayList<s8d> arrayList12 = rsdVar.users;
                    ?? obj6 = new Object();
                    obj6.a = n4b.a(arrayList12, lzcVar.user_id);
                    int i26 = lzcVar.invitations;
                    if (i26 > 0) {
                        obj6.b = rf6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    t4bVar.T.add(obj6);
                }
            }
            pm.h3(new Runnable(t4bVar) {
                public final t4b b;

                {
                    this.b = t4bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    g4b[] g4bVarArr22 = g4bVarArr2;
                    t4b t4bVar2 = this.b;
                    t4bVar2.getClass();
                    switch (b2) {
                        case 0:
                            t4bVar2.r = g4bVarArr22[0];
                            t4bVar2.h = g4bVarArr22[1];
                            t4bVar2.e = g4bVarArr22[2];
                            t4bVar2.n = g4bVarArr22[3];
                            t4bVar2.d = g4bVarArr22[4];
                            t4bVar2.s = g4bVarArr22[5];
                            t4bVar2.w = g4bVarArr22[6];
                            t4bVar2.x = g4bVarArr22[7];
                            t4bVar2.y = g4bVarArr22[8];
                            t4bVar2.H = g4bVarArr22[9];
                            t4bVar2.I = g4bVarArr22[10];
                            t4bVar2.J = g4bVarArr22[11];
                            t4bVar2.o0(g4bVarArr22);
                            return;
                        default:
                            t4bVar2.d = g4bVarArr22[0];
                            t4bVar2.L = g4bVarArr22[1];
                            t4bVar2.M = g4bVarArr22[2];
                            t4bVar2.N = g4bVarArr22[3];
                            t4bVar2.O = g4bVarArr22[4];
                            t4bVar2.P = g4bVarArr22[5];
                            t4bVar2.e = g4bVarArr22[6];
                            t4bVar2.Q = g4bVarArr22[7];
                            t4bVar2.o0(g4bVarArr22);
                            return;
                    }
                }
            });
        }
    }

    public final void r0() {
        u2e u2eVar = new u2e();
        u2eVar.id = new ArrayList<>();
        ArrayList arrayList = this.y0;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = this.w0.get(this.v0); i2 < size; i2++) {
            if (((r4b) arrayList.get(i2)).b == null) {
                u2eVar.id.add(gg7.l1(((r4b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        u2eVar.channel = gg7.w1(this.currentAccount).j1(this.b);
        this.D0 = true;
        getConnectionsManager().sendRequest(u2eVar, new p3b(this, (byte) 0));
    }

    public final void s0() {
        TLMethod<?> tLMethod;
        if (this.r0) {
            return;
        }
        boolean z = this.f0;
        long j = this.b;
        if (z) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.channel = gg7.w1(this.currentAccount).j1(j);
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.channel = gg7.w1(this.currentAccount).j1(j);
            tLMethod = tLMethod3;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new p3b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void t0() {
        ArrayList arrayList = this.B0;
        arrayList.clear();
        ArrayList arrayList2 = this.A0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            r4b r4bVar = (r4b) obj;
            z77 f = this.G0.f(r4bVar.b());
            if (f != null) {
                r4bVar.b = f;
                arrayList.add(r4bVar);
            }
        }
        this.x0.clear();
        arrayList2.clear();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(View view) {
        if (view instanceof x3b) {
            return;
        }
        if ((view instanceof iga) && !this.W.h1()) {
            Drawable background = view.getBackground();
            if (background instanceof in2) {
                in2 in2Var = (in2) background;
                if ((in2Var.a instanceof ColorDrawable) && in2Var.b != null) {
                    int v0 = ave.v0(null, ave.V6, false);
                    if (this.K0 == null || this.L0 != v0) {
                        this.L0 = v0;
                        this.K0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) in2Var.a).setColor(ave.v0(null, ave.U6, false));
                    in2Var.b.setColorFilter(this.K0);
                    view.invalidate();
                    return;
                }
            }
            in2 in2Var2 = new in2(new ColorDrawable(ave.v0(null, ave.U6, false)), ave.Y0(org.telegram.messenger.a.b, 2131231238, ave.V6), 0, 0);
            in2Var2.x = true;
            view.setBackground(in2Var2);
        } else if (view instanceof nl1) {
            ((nl1) view).a();
        }
    }

    public final void w0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            n45[] n45VarArr = this.u0;
            if (i2 < n45VarArr.length) {
                n45 n45Var = n45VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                n45Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void x0(boolean z, float f) {
        for (int i = 0; i < this.u0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            n45 n45Var = this.u0[i];
            n45Var.N = max;
            n45Var.M = z;
            n45Var.invalidate();
        }
        this.s0.invalidate();
    }

    public final void y0() {
        ArrayList arrayList = this.C0;
        arrayList.clear();
        arrayList.addAll(this.z0);
        arrayList.addAll(this.B0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$CC.comparingLong(new sf((byte) 4))));
    }

    public final void z0() {
        gw5 gw5Var;
        gw5 gw5Var2;
        gw5 gw5Var3;
        gw5 gw5Var4;
        gw5 gw5Var5 = this.W;
        if (gw5Var5 != null) {
            int childCount = gw5Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                gw5Var = this.W;
                if (i2 >= childCount) {
                    break;
                }
                v0(gw5Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = gw5Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                gw5Var2 = this.W;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                v0(gw5Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = gw5Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                gw5Var3 = this.W;
                if (i4 >= cachedChildCount) {
                    break;
                }
                v0(gw5Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = gw5Var3.getAttachedScrapChildCount();
            while (true) {
                gw5Var4 = this.W;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                v0(gw5Var4.R(i));
                i++;
            }
            gw5Var4.getRecycledViewPool().a();
        }
        gh0 gh0Var = this.d0;
        if (gh0Var != null) {
            gh0Var.b = true;
        }
    }
}
