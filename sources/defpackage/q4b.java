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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class q4b extends e implements kp7 {
    public boolean A0;
    public boolean B0;
    public d4b C0;
    public s8b D0;
    public c4b E;
    public int E0;
    public c4b F;
    public final mpa F0;
    public c4b G;
    public nba G0;
    public m4b H;
    public PorterDuffColorFilter H0;
    public c4b I;
    public int I0;
    public c4b J;
    public c4b K;
    public c4b L;
    public c4b M;
    public c4b N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public i92 S;
    public q3b T;
    public v66 U;
    public final ir V;
    public t49 W;
    public v3b X;
    public r3b Y;
    public p4b Z;
    public TLRPC.ChatFull a;
    public og0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public c4b d;
    public final boolean d0;
    public c4b e;
    public final boolean e0;
    public l4b f;
    public long f0;
    public long g0;
    public c4b h;
    public final ie[] h0;
    public o3b i0;
    public th1 j0;
    public jk1 k0;
    public View l0;
    public FrameLayout m0;
    public c4b n;
    public fn0 n0;
    public final boolean o0;
    public hl6 p0;
    public FrameLayout q0;
    public c4b r;
    public n15[] r0;
    public c4b s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public c4b w;
    public final ArrayList w0;
    public c4b x;
    public final ArrayList x0;
    public c4b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public q4b(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new ir(50);
        this.h0 = new ie[1];
        this.s0 = -1;
        this.t0 = new SparseIntArray();
        this.u0 = new SparseIntArray();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.B0 = true;
        this.F0 = new mpa(this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.c0 = bundle.getBoolean("is_megagroup", false);
        this.d0 = bundle.getBoolean("start_from_boosts", false);
        this.e0 = bundle.getBoolean("start_from_monetization", false);
        this.o0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().O0(j);
    }

    public static e e0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull O0 = ye7.t1(aec.t0).O0(chat.id);
        if (O0 != null && (O0.can_view_stats || O0.can_view_stars_revenue)) {
            return new q4b(bundle);
        }
        return new lp0(-chat.id);
    }

    public static ol1 f0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new ol1(jSONObject);
        }
        if (i == 1) {
            return new ol1(jSONObject);
        }
        if (i == 2) {
            ?? ol1Var = new ol1(jSONObject);
            int length = ((nl1) ol1Var.d.get(0)).a.length;
            int size = ol1Var.d.size();
            ol1Var.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = ol1Var.l;
                if (i2 < length) {
                    jArr[i2] = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        long[] jArr2 = ol1Var.l;
                        jArr2[i2] = jArr2[i2] + ((nl1) ol1Var.d.get(i3)).a[i2];
                    }
                    i2++;
                } else {
                    ol1Var.m = new pk4(jArr);
                    return ol1Var;
                }
            }
        } else if (i == 4) {
            ?? ol1Var2 = new ol1(jSONObject);
            if (z) {
                long[] jArr3 = new long[ol1Var2.d.size()];
                int[] iArr = new int[ol1Var2.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < ol1Var2.d.size(); i4++) {
                    int length2 = ol1Var2.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((nl1) ol1Var2.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < ol1Var2.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > ol1Var2.a.length / 2.0f) {
                        arrayList.add((nl1) ol1Var2.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    ol1Var2.d.remove((nl1) obj);
                }
            }
            int length3 = ((nl1) ol1Var2.d.get(0)).a.length;
            int size3 = ol1Var2.d.size();
            ol1Var2.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = ol1Var2.l;
                if (i8 < length3) {
                    jArr4[i8] = 0;
                    for (int i9 = 0; i9 < size3; i9++) {
                        long[] jArr5 = ol1Var2.l;
                        jArr5[i8] = jArr5[i8] + ((nl1) ol1Var2.d.get(i9)).a[i8];
                    }
                    i8++;
                } else {
                    new pk4(jArr4);
                    return ol1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static c4b g0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        c4b c4bVar = new c4b(str, i);
        c4bVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                ol1 f0 = f0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                c4bVar.d = f0;
                if (f0 != null) {
                    f0.h = statsGraph.rate;
                }
                c4bVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (f0 == null || (jArr2 = f0.a) == null || jArr2.length < 2) {
                    c4bVar.l = true;
                }
                if (i == 4 && f0 != null && (jArr = f0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    c4bVar.e = new dta(f0, j);
                    c4bVar.c = j;
                    return c4bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            c4bVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return c4bVar;
    }

    public static void n0(c4b c4bVar, ArrayList arrayList, bsb bsbVar) {
        ol1 ol1Var;
        int i;
        if (c4bVar != null && (ol1Var = c4bVar.d) != null) {
            ArrayList arrayList2 = ol1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                nl1 nl1Var = (nl1) obj;
                int i3 = nl1Var.g;
                if (i3 >= 0) {
                    if (!brb.d1(i3)) {
                        int i4 = nl1Var.g;
                        if (brb.I == brb.J) {
                            i = nl1Var.i;
                        } else {
                            i = nl1Var.h;
                        }
                        brb.y1(i4, i, false);
                        brb.hm[nl1Var.g] = nl1Var.h;
                    }
                    arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, nl1Var.g));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.p7));
        hashSet.add(Integer.valueOf(brb.v6));
        hashSet.add(Integer.valueOf(brb.u6));
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.ik));
        hashSet.add(Integer.valueOf(brb.x6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.h5));
        hashSet.add(Integer.valueOf(brb.Uj));
        hashSet.add(Integer.valueOf(brb.Tj));
        hashSet.add(Integer.valueOf(brb.Sj));
        hashSet.add(Integer.valueOf(brb.Rj));
        hashSet.add(Integer.valueOf(brb.Qj));
        hashSet.add(Integer.valueOf(brb.Pj));
        hashSet.add(Integer.valueOf(brb.j5));
        hashSet.add(Integer.valueOf(brb.A6));
    }

    public final void c0() {
        p4b p4bVar = this.Z;
        if (p4bVar != null) {
            p4bVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof b4b) {
                ((b4b) childAt).b.u0.d(false, true);
            }
        }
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
        q4b q4bVar = this;
        q4bVar.setHasOwnBackground(true);
        q4bVar.a0 = new og0((wqb) null);
        ye7 t1 = ye7.t1(q4bVar.currentAccount);
        long j = q4bVar.b;
        TLRPC.Chat N0 = t1.N0(Long.valueOf(j));
        TLRPC.ChatFull O0 = ye7.t1(q4bVar.currentAccount).O0(j);
        if (O0 != null && O0.can_view_stats) {
            z = true;
        } else {
            z = false;
        }
        boolean R = de2.R(N0);
        if (O0 != null && (O0.can_view_revenue || O0.can_view_stars_revenue)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(n15.c(context, q4bVar.resourceProvider, m15.K, 2131744517));
        }
        arrayList.add(n15.c(context, q4bVar.resourceProvider, m15.Q, 2131753124));
        if (z2) {
            arrayList.add(n15.c(context, q4bVar.resourceProvider, m15.R, 2131748129));
        }
        q4bVar.r0 = (n15[]) arrayList.toArray(new n15[0]);
        hl6 hl6Var = new hl6(context, q4bVar.resourceProvider);
        q4bVar.p0 = hl6Var;
        hl6Var.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(12.0f));
        q4bVar.p0.setMaxWidth(hm.L(344.0f));
        q4bVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        q4bVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new x10((byte) 1));
        q4bVar.q0.addView(q4bVar.p0, dve.e(-1, 72, 81));
        q4bVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            n15[] n15VarArr = q4bVar.r0;
            if (i3 >= n15VarArr.length) {
                break;
            }
            n15 n15Var = n15VarArr[i3];
            n15Var.setOnClickListener(new w0(q4bVar, i3, (byte) 26));
            q4bVar.p0.addView(q4bVar.r0[i3]);
            q4bVar.p0.j(n15Var, true, false);
            i3++;
        }
        q4bVar.i0 = new o3b(q4bVar, q4bVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            th1 th1Var = new th1(q4bVar, -j, q4bVar.getResourceProvider());
            q4bVar.j0 = th1Var;
            th1Var.G.setCaptureSectionsDecoratorAllowed(true);
            q4bVar.glassEngine.b(q4bVar.j0.G);
        }
        if (z2) {
            Activity parentActivity = q4bVar.getParentActivity();
            int i4 = q4bVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            wqb resourceProvider = q4bVar.getResourceProvider();
            o05 o05Var = q4bVar.glassEngine;
            if (de2.V(N0) && O0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            jk1 jk1Var = new jk1(parentActivity, q4bVar, i4, j2, resourceProvider, o05Var, z4, O0.can_view_stars_revenue);
            q4bVar = q4bVar;
            q4bVar.k0 = jk1Var;
            jk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        q4bVar.i0.setAdapter(new p3b(q4bVar, z5, R, z2, frameLayout4));
        boolean z6 = q4bVar.o0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        q4bVar.c = z3;
        if (z3) {
            if (q4bVar.d0) {
                q4bVar.i0.setPosition(z5 ? 1 : 0);
            } else if (q4bVar.e0) {
                o3b o3bVar = q4bVar.i0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                o3bVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        q4bVar.p0(q4bVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(q4bVar.getParentActivity());
        frameLayout5.addView(q4bVar.i0, dve.g());
        View view = new View(context);
        q4bVar.l0 = view;
        frameLayout5.addView(view, dve.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        q4bVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(q4bVar.m0, dve.g());
        frameLayout5.addView(q4bVar.simpleActionBar);
        if (q4bVar.c) {
            q4bVar.setBulletinDelegate(new oz((byte) 12));
            q4bVar.q0.setBackground(q4bVar.getBaseSimpleGlass().b(q4bVar.q0));
            frameLayout5.addView(q4bVar.q0, dve.e(i, -2, 80));
        }
        q4bVar.fragmentView = frameLayout5;
        q3b q3bVar = new q3b(q4bVar, context);
        q4bVar.T = q3bVar;
        q3bVar.setCaptureSectionsDecoratorAllowed(true);
        q4bVar.T.setSections(true);
        q4bVar.T.setClipToPadding(false);
        q4bVar.glassEngine.b(q4bVar.T);
        q4bVar.T.t1();
        LinearLayout linearLayout = new LinearLayout(context);
        q4bVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        q4bVar.W = imageView;
        imageView.setAutoRepeat(true);
        q4bVar.W.f(2131624223, 120, 120, null);
        q4bVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        int i5 = brb.Fj;
        asb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(nd6.M0(2131748499, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = brb.Gj;
        asb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(nd6.M0(2131748498, null));
        textView2.setGravity(1);
        q4bVar.b0.addView(q4bVar.W, dve.t(120, 120, 1, 0, 0, 0, 20));
        q4bVar.b0.addView(textView, dve.t(-2, -2, 1, 0, 0, 0, 10));
        q4bVar.b0.addView(textView2, dve.r(-2, -2, 1));
        frameLayout4.addView(q4bVar.b0, dve.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        v3b v3bVar = q4bVar.X;
        if (v3bVar == null) {
            v3bVar = new v3b(q4bVar);
            q4bVar.X = v3bVar;
        }
        q4bVar.T.setAdapter(v3bVar);
        v66 v66Var = new v66();
        q4bVar.U = v66Var;
        q4bVar.T.setLayoutManager(v66Var);
        q4bVar.Y = new hd3();
        q4bVar.T.setItemAnimator(null);
        q4bVar.T.j(new ur7(q4bVar, (byte) 29));
        q4bVar.T.setOnItemClickListener(new u59(q4bVar, (byte) 16));
        q4bVar.T.setOnItemLongClickListener(new n3b(q4bVar));
        frameLayout4.addView(q4bVar.T);
        q4bVar.S = new i92(context, null, false, null);
        TLRPC.Chat N02 = q4bVar.getMessagesController().N0(Long.valueOf(j));
        q4bVar.S.setChatAvatar(N02);
        q4bVar.simpleActionBar.setBackButtonDrawable(new ge0(false));
        eoa eoaVar = q4bVar.simpleActionBar;
        if (N02 == null) {
            str = "";
        } else {
            str = N02.title;
        }
        eoaVar.setTitle(str);
        q4bVar.simpleActionBar.setActionBarMenuOnItemClick(new eq8(q4bVar, (byte) 17));
        q4bVar.S.i(brb.w0(null, i5, false), brb.w0(null, i6, false));
        boolean z7 = q4bVar.B0;
        mpa mpaVar = q4bVar.F0;
        if (z7) {
            q4bVar.b0.setAlpha(0.0f);
            hm.d3(mpaVar, 500L);
            q4bVar.b0.setVisibility(0);
            q4bVar.T.setVisibility(8);
        } else {
            hm.r(mpaVar);
            q4bVar.b0.setVisibility(8);
            q4bVar.T.setVisibility(0);
        }
        jm0 c = q4bVar.getBaseSimpleGlass().c.c(q4bVar.p0, swd.g(q4bVar.resourceProvider), false);
        um8.r(c, hm.L(28.0f), 7.666f);
        q4bVar.p0.setBackground(c);
        q4bVar.glassEngine.c(q4bVar.i0);
        fh0 baseSimpleGlass = q4bVar.getBaseSimpleGlass();
        o3b o3bVar2 = q4bVar.i0;
        eoa eoaVar2 = q4bVar.simpleActionBar;
        wqb wqbVar = q4bVar.resourceProvider;
        baseSimpleGlass.m = frameLayout5;
        baseSimpleGlass.n = o3bVar2;
        baseSimpleGlass.a.c(o3bVar2);
        baseSimpleGlass.j(frameLayout5, eoaVar2, wqbVar);
        q4bVar.n0 = new fn0(0, new n3b(q4bVar), r53.h, 380L, false);
        jk1 jk1Var2 = q4bVar.k0;
        if (jk1Var2 != null) {
            fh0 baseSimpleGlass2 = q4bVar.getBaseSimpleGlass();
            View view2 = jk1Var2.a1.d;
            jm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(swd.l(jk1Var2.n0));
            c2.r(hm.L(9.66f));
            c2.s(hm.L(18.0f));
            view2.setBackground(c2);
            View transactionTabs = q4bVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            hm.B2(transactionTabs);
            q4bVar.m0.addView(transactionTabs, layoutParams);
            q4bVar.k0.setTabsPinnedChangedListener(new mma(q4bVar, (byte) 18));
            q4bVar.n0.a(q4bVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new dc(q4bVar, (byte) 8));
        q4bVar.getBaseSimpleGlass().o = new si3(q4bVar, frameLayout5, new ke(frameLayout5, (byte) 2), (byte) 1);
        q4bVar.getBaseSimpleGlass().n = null;
        q4bVar.simpleActionBar.setBackground(null);
        q4bVar.l0.setBackground(q4bVar.getBaseSimpleGlass().a(q4bVar.l0));
        hm.B2(q4bVar.S.e);
        frameLayout5.addView(q4bVar.S.e, dve.e(42, 42, 53));
        q4bVar.d0();
        q4bVar.fragmentView.setBackgroundColor(q4bVar.getThemedColor(brb.a7));
        q4bVar.C0 = new d4b(q4bVar.X, q4bVar.U);
        return q4bVar.fragmentView;
    }

    public final void d0() {
        int i;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.l0 != null) {
            int L = hm.L(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.l0.getLayoutParams();
            if (layoutParams.height != L) {
                layoutParams.height = L;
                this.l0.setLayoutParams(layoutParams);
            }
            t0();
        }
        if (this.c) {
            i = hm.L(72.0f);
        } else {
            i = 0;
        }
        hm.v3(this.S.e, 0, ((a.getCurrentActionBarHeight() - hm.L(42.0f)) / 2) + this.mSystemInsets.b, hm.L(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        q3b q3bVar = this.T;
        if (q3bVar != null) {
            gs5 gs5Var = this.mSystemInsets;
            fh0.g(q3bVar, gs5Var.b, gs5Var.d, currentActionBarHeight, i);
        }
        th1 th1Var = this.j0;
        if (th1Var != null) {
            u99 u99Var = th1Var.G;
            gs5 gs5Var2 = this.mSystemInsets;
            fh0.g(u99Var, gs5Var2.b, gs5Var2.d, currentActionBarHeight, i);
        }
        jk1 jk1Var = this.k0;
        if (jk1Var != null) {
            gs5 gs5Var3 = this.mSystemInsets;
            int i2 = gs5Var3.b;
            int i3 = gs5Var3.d;
            jk1Var.U0 = i2;
            jk1Var.V0 = i3;
            jk1Var.W0 = i;
            int y = b10.y(48.0f, i2, -hm.L(8.0f));
            int y2 = b10.y(48.0f, i3, -hm.L(8.0f));
            scc sccVar = jk1Var.X0;
            hm.v3(sccVar, 0, y, 0, y2);
            sccVar.setPadding(sccVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - y, sccVar.getPaddingRight(), (i3 + i) - y2);
            jk1Var.A(-y, -y2);
            jk1Var.C();
            jk1Var.requestLayout();
            jk1Var.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        e eVar;
        e eVar2;
        e eVar3 = null;
        int i3 = 0;
        if (i == op7.A5) {
            if (((s8b) objArr[0]) == this.D0) {
                m0();
                r0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == op7.W2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) bq1.m(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof ja2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) bq1.m(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) bq1.m(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof zv1) {
                        yn0.f(eVar3, chat, true);
                        return;
                    }
                    return;
                }
                finishFragment();
                if (eVar2 instanceof ProfileActivity) {
                    yn0.f(eVar2, chat, false);
                }
            }
        } else if (i == op7.C) {
            if (((Integer) objArr[10]).intValue() == this.classGuid) {
                ArrayList arrayList2 = (ArrayList) objArr[2];
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i4 = 0;
                while (true) {
                    arrayList = this.v0;
                    if (i4 >= size) {
                        break;
                    }
                    s67 s67Var = (s67) arrayList2.get(i4);
                    int i5 = this.t0.get(s67Var.e1(), -1);
                    if (i5 >= 0 && ((n4b) arrayList.get(i5)).b() == s67Var.e1()) {
                        if (s67Var.Z) {
                            arrayList3.add((n4b) arrayList.get(i5));
                        } else {
                            ((n4b) arrayList.get(i5)).b = s67Var;
                        }
                    }
                    i4++;
                }
                arrayList.removeAll(arrayList3);
                ArrayList arrayList4 = this.w0;
                arrayList4.clear();
                int size2 = arrayList.size();
                while (true) {
                    if (i3 >= size2) {
                        break;
                    }
                    n4b n4bVar = (n4b) arrayList.get(i3);
                    if (n4bVar.b == null) {
                        this.s0 = n4bVar.b();
                        break;
                    } else {
                        arrayList4.add(n4bVar);
                        i3++;
                    }
                }
                if (arrayList4.size() < 20) {
                    k0();
                }
                r0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == op7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.b && this.a == null) {
                this.a = chatFull;
                l0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        c4b c4bVar;
        c4b c4bVar2;
        t10 t10Var = new t10(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new csb(this.T, 0, new Class[]{ql1.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.j5));
        if (this.c0) {
            while (i < 6) {
                if (i == 0) {
                    c4bVar2 = this.d;
                } else if (i == 1) {
                    c4bVar2 = this.I;
                } else if (i == 2) {
                    c4bVar2 = this.J;
                } else if (i == 3) {
                    c4bVar2 = this.K;
                } else if (i == 4) {
                    c4bVar2 = this.L;
                } else {
                    c4bVar2 = this.M;
                }
                n0(c4bVar2, arrayList, t10Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    c4bVar = this.d;
                } else if (i == 1) {
                    c4bVar = this.h;
                } else if (i == 2) {
                    c4bVar = this.n;
                } else if (i == 3) {
                    c4bVar = this.r;
                } else if (i == 4) {
                    c4bVar = this.s;
                } else if (i == 5) {
                    c4bVar = this.w;
                } else if (i == 6) {
                    c4bVar = this.y;
                } else if (i == 7) {
                    c4bVar = this.e;
                } else if (i == 8) {
                    c4bVar = this.x;
                } else if (i == 9) {
                    c4bVar = this.E;
                } else if (i == 10) {
                    c4bVar = this.F;
                } else {
                    c4bVar = this.G;
                }
                n0(c4bVar, arrayList, t10Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void h0(c4b[] c4bVarArr) {
        v3b v3bVar = this.X;
        if (v3bVar != null) {
            v3bVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            hm.r(this.F0);
            this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new z89(this, (byte) 22));
            this.T.setVisibility(0);
            this.T.setAlpha(0.0f);
            this.T.animate().alpha(1.0f).setDuration(230L).start();
            for (c4b c4bVar : c4bVarArr) {
                if (c4bVar != null && c4bVar.d == null && c4bVar.f != null) {
                    c4bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new vp1(this, c4bVar, (byte) 1));
                }
            }
        }
    }

    public final void i0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new s67(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().k1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        hm.c3(new k3b(this, arrayList, (byte) 1));
    }

    @Override
    public final boolean isLightStatusBar() {
        if (co2.h(brb.w0(null, brb.d6, false)) <= 0.699999988079071d) {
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
        o3b o3bVar;
        if (motionEvent != null && this.k0 != null && (o3bVar = this.i0) != null) {
            View currentView = o3bVar.getCurrentView();
            jk1 jk1Var = this.k0;
            if (currentView == jk1Var && jk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        o3b o3bVar2 = this.i0;
        if (o3bVar2 != null && (o3bVar2.b != 0 || o3bVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(TLObject tLObject) {
        final q4b q4bVar;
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
        if (tLObject instanceof TL_stats.TL_broadcastStats) {
            TL_stats.TL_broadcastStats tL_broadcastStats = (TL_stats.TL_broadcastStats) tLObject;
            final c4b[] c4bVarArr = {g0(tL_broadcastStats.iv_interactions_graph, nd6.M0(2131748995, "IVInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.followers_graph, nd6.M0(2131750538, "FollowersChartTitle"), 0, false), g0(tL_broadcastStats.top_hours_graph, nd6.M0(2131743655, "TopHoursChartTitle"), 0, false), g0(tL_broadcastStats.interactions_graph, nd6.M0(2131743150, "ViewsAndSharesChartTitle"), 1, false), g0(tL_broadcastStats.growth_graph, nd6.M0(2131749097, "GrowthChartTitle"), 0, false), g0(tL_broadcastStats.views_by_source_graph, nd6.M0(2131743149, "ViewsBySourceChartTitle"), 2, false), g0(tL_broadcastStats.new_followers_by_source_graph, nd6.M0(2131747996, "NewFollowersBySourceChartTitle"), 2, false), g0(tL_broadcastStats.languages_graph, nd6.M0(2131748763, "LanguagesChartTitle"), 4, true), g0(tL_broadcastStats.mute_graph, nd6.M0(2131747615, "NotificationsChartTitle"), 0, false), g0(tL_broadcastStats.reactions_by_emotion_graph, nd6.M0(2131746080, "ReactionsByEmotionChartTitle"), 2, false), g0(tL_broadcastStats.story_interactions_graph, nd6.M0(2131744281, "StoryInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.story_reactions_by_emotion_graph, nd6.M0(2131744126, "StoryReactionsByEmotionChartTitle"), 2, false)};
            c4b c4bVar = c4bVarArr[2];
            if (c4bVar != null) {
                c4bVar.n = true;
            }
            ?? obj = new Object();
            t1d a = l4b.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = nd6.M0(2131746073, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.c;
            obj.r = ((Boolean) a.d).booleanValue();
            obj.s = ((Boolean) a.e).booleanValue();
            t1d a2 = l4b.a(tL_broadcastStats.reactions_per_story);
            obj.t = nd6.M0(2131746072, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.c;
            obj.w = ((Boolean) a2.d).booleanValue();
            obj.x = ((Boolean) a2.e).booleanValue();
            t1d a3 = l4b.a(tL_broadcastStats.views_per_story);
            obj.y = nd6.M0(2131743147, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.c;
            obj.B = ((Boolean) a3.d).booleanValue();
            obj.C = ((Boolean) a3.e).booleanValue();
            t1d a4 = l4b.a(tL_broadcastStats.shares_per_story);
            obj.D = nd6.M0(2131745093, "SharesPerStory");
            obj.E = (String) a4.b;
            obj.F = (String) a4.c;
            obj.G = ((Boolean) a4.d).booleanValue();
            obj.H = ((Boolean) a4.e).booleanValue();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev = tL_broadcastStats.followers;
            String str15 = "TopHoursChartTitle";
            double d = tL_statsAbsValueAndPrev.current;
            double d2 = tL_statsAbsValueAndPrev.previous;
            int i2 = (int) (d - d2);
            if (d2 == 0.0d) {
                abs5 = 0.0f;
            } else {
                abs5 = Math.abs((i2 / ((float) d2)) * 100.0f);
            }
            obj.a = nd6.M0(2131750538, "FollowersChartTitle");
            obj.b = hm.o0((int) tL_broadcastStats.followers.current, 0);
            if (i2 != 0 && abs5 != 0.0f) {
                int i3 = (int) abs5;
                if (abs5 == i3) {
                    Locale locale = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str14 = "";
                    } else {
                        str14 = str2;
                    }
                    obj.c = (str14 + hm.o0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str13 = "";
                    } else {
                        str13 = str2;
                    }
                    obj.c = String.format(locale2, "%s (%.1f%s)", str13 + hm.o0(i2, 0), Float.valueOf(abs5), "%");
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
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev2 = tL_broadcastStats.shares_per_post;
            double d3 = tL_statsAbsValueAndPrev2.current;
            double d4 = tL_statsAbsValueAndPrev2.previous;
            int i4 = (int) (d3 - d4);
            if (d4 == 0.0d) {
                abs6 = 0.0f;
            } else {
                abs6 = Math.abs((i4 / ((float) d4)) * 100.0f);
            }
            obj.i = nd6.M0(2131745094, "SharesPerPost");
            obj.j = hm.o0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 != 0 && abs6 != 0.0f) {
                int i5 = (int) abs6;
                if (abs6 == i5) {
                    Locale locale3 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str12 = "";
                    } else {
                        str12 = str2;
                    }
                    obj.k = (str12 + hm.o0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    Locale locale4 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str11 = "";
                    } else {
                        str11 = str2;
                    }
                    obj.k = String.format(locale4, "%s (%.1f%s)", str11 + hm.o0(i4, 0), Float.valueOf(abs6), "%");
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
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev3 = tL_broadcastStats.views_per_post;
            double d5 = tL_statsAbsValueAndPrev3.current;
            double d6 = tL_statsAbsValueAndPrev3.previous;
            int i6 = (int) (d5 - d6);
            if (d6 == 0.0d) {
                abs7 = 0.0f;
            } else {
                abs7 = Math.abs((i6 / ((float) d6)) * 100.0f);
            }
            obj.e = nd6.M0(2131743148, "ViewsPerPost");
            obj.f = hm.o0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 != 0 && abs7 != 0.0f) {
                int i7 = (int) abs7;
                if (abs7 == i7) {
                    Locale locale5 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str10 = "";
                    } else {
                        str10 = str2;
                    }
                    obj.g = (str10 + hm.o0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    Locale locale6 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str9 = "";
                    } else {
                        str9 = str2;
                    }
                    obj.g = String.format(locale6, "%s (%.1f%s)", str9 + hm.o0(i6, 0), Float.valueOf(abs7), "%");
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
            TL_stats.TL_statsPercentValue tL_statsPercentValue = tL_broadcastStats.enabled_notifications;
            float f = (float) ((tL_statsPercentValue.part / tL_statsPercentValue.total) * 100.0d);
            obj.m = nd6.M0(2131751076, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = bq1.n(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            q4bVar = this;
            q4bVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            q4bVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            q4bVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = q4bVar.v0;
            arrayList3.clear();
            ArrayList arrayList4 = new ArrayList();
            ArrayList<TL_stats.PostInteractionCounters> arrayList5 = tL_broadcastStats.recent_posts_interactions;
            int size = arrayList5.size();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                TL_stats.PostInteractionCounters postInteractionCounters = arrayList5.get(i11);
                int i12 = i11 + 1;
                ArrayList<TL_stats.PostInteractionCounters> arrayList6 = arrayList5;
                TL_stats.PostInteractionCounters postInteractionCounters2 = postInteractionCounters;
                int i13 = size;
                ?? obj2 = new Object();
                obj2.a = postInteractionCounters2;
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersMessage) {
                    arrayList3.add(obj2);
                    str8 = str15;
                    q4bVar.t0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    q4bVar.x0.add(obj2);
                    q4bVar.u0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            hm.c3(new k3b(q4bVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((n4b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                nh7 messagesStorage = q4bVar.getMessagesStorage();
                int i14 = q4bVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.c(new hg7(messagesStorage, svb.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -q4bVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            hm.c3(new Runnable(q4bVar) {
                public final q4b b;

                {
                    this.b = q4bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    c4b[] c4bVarArr2 = c4bVarArr;
                    q4b q4bVar2 = this.b;
                    q4bVar2.getClass();
                    switch (b2) {
                        case 0:
                            q4bVar2.r = c4bVarArr2[0];
                            q4bVar2.h = c4bVarArr2[1];
                            q4bVar2.e = c4bVarArr2[2];
                            q4bVar2.n = c4bVarArr2[3];
                            q4bVar2.d = c4bVarArr2[4];
                            q4bVar2.s = c4bVarArr2[5];
                            q4bVar2.w = c4bVarArr2[6];
                            q4bVar2.x = c4bVarArr2[7];
                            q4bVar2.y = c4bVarArr2[8];
                            q4bVar2.E = c4bVarArr2[9];
                            q4bVar2.F = c4bVarArr2[10];
                            q4bVar2.G = c4bVarArr2[11];
                            q4bVar2.h0(c4bVarArr2);
                            return;
                        default:
                            q4bVar2.d = c4bVarArr2[0];
                            q4bVar2.I = c4bVarArr2[1];
                            q4bVar2.J = c4bVarArr2[2];
                            q4bVar2.K = c4bVarArr2[3];
                            q4bVar2.L = c4bVarArr2[4];
                            q4bVar2.M = c4bVarArr2[5];
                            q4bVar2.e = c4bVarArr2[6];
                            q4bVar2.N = c4bVarArr2[7];
                            q4bVar2.h0(c4bVarArr2);
                            return;
                    }
                }
            });
        } else {
            q4bVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            c4b g0 = g0(tL_megagroupStats.growth_graph, nd6.M0(2131749097, "GrowthChartTitle"), r10, r10);
            c4b g02 = g0(tL_megagroupStats.members_graph, nd6.M0(2131749149, "GroupMembersChartTitle"), r10, r10);
            c4b g03 = g0(tL_megagroupStats.new_members_by_source_graph, nd6.M0(2131747993, "NewMembersBySourceChartTitle"), 2, r10);
            c4b g04 = g0(tL_megagroupStats.languages_graph, nd6.M0(2131748340, "MembersLanguageChartTitle"), 4, true);
            c4b g05 = g0(tL_megagroupStats.messages_graph, nd6.M0(2131748184, "MessagesChartTitle"), 2, r10);
            c4b g06 = g0(tL_megagroupStats.actions_graph, nd6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            c4b g07 = g0(tL_megagroupStats.top_hours_graph, nd6.M0(2131743655, str), r10, r10);
            c4b g08 = g0(tL_megagroupStats.weekdays_graph, nd6.M0(2131743656, "TopDaysOfWeekChartTitle"), 4, r10);
            final c4b[] c4bVarArr2 = new c4b[8];
            c4bVarArr2[r10] = g0;
            c4bVarArr2[1] = g02;
            c4bVarArr2[2] = g03;
            c4bVarArr2[3] = g04;
            c4bVarArr2[4] = g05;
            c4bVarArr2[5] = g06;
            c4bVarArr2[6] = g07;
            c4bVarArr2[7] = g08;
            c4b c4bVar2 = c4bVarArr2[6];
            if (c4bVar2 != null) {
                c4bVar2.n = true;
            }
            c4b c4bVar3 = c4bVarArr2[7];
            if (c4bVar3 != null) {
                c4bVar3.o = true;
            }
            ?? obj3 = new Object();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev4 = tL_megagroupStats.members;
            double d7 = tL_statsAbsValueAndPrev4.current;
            double d8 = tL_statsAbsValueAndPrev4.previous;
            int i15 = (int) (d7 - d8);
            if (d8 == 0.0d) {
                abs = 0.0f;
            } else {
                abs = Math.abs((i15 / ((float) d8)) * 100.0f);
            }
            obj3.a = nd6.M0(2131748339, "MembersOverviewTitle");
            obj3.b = hm.o0((int) tL_megagroupStats.members.current, 0);
            if (i15 != 0 && abs != 0.0f) {
                int i16 = (int) abs;
                if (abs == i16) {
                    Locale locale8 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str7 = "";
                    } else {
                        str7 = str2;
                    }
                    obj3.c = (str7 + hm.o0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    Locale locale9 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    obj3.c = String.format(locale9, "%s (%.1f%s)", str6 + hm.o0(i15, 0), Float.valueOf(abs), "%");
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
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev5 = tL_megagroupStats.viewers;
            double d9 = tL_statsAbsValueAndPrev5.current;
            double d10 = tL_statsAbsValueAndPrev5.previous;
            int i17 = (int) (d9 - d10);
            if (d10 == 0.0d) {
                abs2 = 0.0f;
            } else {
                abs2 = Math.abs((i17 / ((float) d10)) * 100.0f);
            }
            obj3.i = nd6.M0(2131743152, "ViewingMembers");
            obj3.j = hm.o0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 != 0 && abs2 != 0.0f) {
                Locale locale10 = Locale.ENGLISH;
                if (i17 <= 0) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                obj3.k = str5 + hm.o0(i17, 0);
            } else {
                obj3.k = "";
            }
            if (i17 >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            obj3.l = z2;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev6 = tL_megagroupStats.posters;
            double d11 = tL_statsAbsValueAndPrev6.current;
            double d12 = tL_statsAbsValueAndPrev6.previous;
            int i18 = (int) (d11 - d12);
            if (d12 == 0.0d) {
                abs3 = 0.0f;
            } else {
                abs3 = Math.abs((i18 / ((float) d12)) * 100.0f);
            }
            obj3.m = nd6.M0(2131746764, "PostingMembers");
            obj3.n = hm.o0((int) tL_megagroupStats.posters.current, 0);
            if (i18 != 0 && abs3 != 0.0f) {
                Locale locale11 = Locale.ENGLISH;
                if (i18 <= 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                obj3.o = str4 + hm.o0(i18, 0);
            } else {
                obj3.o = "";
            }
            if (i18 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            obj3.p = z3;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev7 = tL_megagroupStats.messages;
            double d13 = tL_statsAbsValueAndPrev7.current;
            double d14 = tL_statsAbsValueAndPrev7.previous;
            int i19 = (int) (d13 - d14);
            if (d14 == 0.0d) {
                abs4 = 0.0f;
            } else {
                abs4 = Math.abs((i19 / ((float) d14)) * 100.0f);
            }
            obj3.e = nd6.M0(2131748175, "MessagesOverview");
            obj3.f = hm.o0((int) tL_megagroupStats.messages.current, 0);
            if (i19 != 0 && abs4 != 0.0f) {
                Locale locale12 = Locale.ENGLISH;
                if (i19 <= 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                obj3.g = str3 + hm.o0(i19, 0);
            } else {
                obj3.g = "";
            }
            if (i19 >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            obj3.h = z4;
            q4bVar.H = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            q4bVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            q4bVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = q4bVar.O;
                    arrayList2 = q4bVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = j4b.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(nd6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(nd6.a0("CharactersPerMessage", null, 2131752187, nd6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
            ArrayList<TL_stats.TL_statsGroupTopAdmin> arrayList9 = tL_megagroupStats.top_admins;
            if (arrayList9 != null && !arrayList9.isEmpty()) {
                for (int i23 = 0; i23 < tL_megagroupStats.top_admins.size(); i23++) {
                    TL_stats.TL_statsGroupTopAdmin tL_statsGroupTopAdmin = tL_megagroupStats.top_admins.get(i23);
                    ArrayList<TLRPC.User> arrayList10 = tL_megagroupStats.users;
                    ?? obj5 = new Object();
                    obj5.a = j4b.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(nd6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(nd6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(nd6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    q4bVar.R.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = j4b.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = nd6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    q4bVar.Q.add(obj6);
                }
            }
            hm.c3(new Runnable(q4bVar) {
                public final q4b b;

                {
                    this.b = q4bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    c4b[] c4bVarArr22 = c4bVarArr2;
                    q4b q4bVar2 = this.b;
                    q4bVar2.getClass();
                    switch (b2) {
                        case 0:
                            q4bVar2.r = c4bVarArr22[0];
                            q4bVar2.h = c4bVarArr22[1];
                            q4bVar2.e = c4bVarArr22[2];
                            q4bVar2.n = c4bVarArr22[3];
                            q4bVar2.d = c4bVarArr22[4];
                            q4bVar2.s = c4bVarArr22[5];
                            q4bVar2.w = c4bVarArr22[6];
                            q4bVar2.x = c4bVarArr22[7];
                            q4bVar2.y = c4bVarArr22[8];
                            q4bVar2.E = c4bVarArr22[9];
                            q4bVar2.F = c4bVarArr22[10];
                            q4bVar2.G = c4bVarArr22[11];
                            q4bVar2.h0(c4bVarArr22);
                            return;
                        default:
                            q4bVar2.d = c4bVarArr22[0];
                            q4bVar2.I = c4bVarArr22[1];
                            q4bVar2.J = c4bVarArr22[2];
                            q4bVar2.K = c4bVarArr22[3];
                            q4bVar2.L = c4bVarArr22[4];
                            q4bVar2.M = c4bVarArr22[5];
                            q4bVar2.e = c4bVarArr22[6];
                            q4bVar2.N = c4bVarArr22[7];
                            q4bVar2.h0(c4bVarArr22);
                            return;
                    }
                }
            });
        }
    }

    public final void k0() {
        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
        tL_channels_getMessages.id = new ArrayList<>();
        ArrayList arrayList = this.v0;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = this.t0.get(this.s0); i2 < size; i2++) {
            if (((n4b) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((n4b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = ye7.t1(this.currentAccount).i1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new j3b(this, (byte) 0));
    }

    public final void l0() {
        TL_stats.TL_getBroadcastStats tL_getBroadcastStats;
        if (this.o0) {
            return;
        }
        boolean z = this.c0;
        long j = this.b;
        if (z) {
            TL_stats.TL_getMegagroupStats tL_getMegagroupStats = new TL_stats.TL_getMegagroupStats();
            tL_getMegagroupStats.channel = ye7.t1(this.currentAccount).i1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = ye7.t1(this.currentAccount).i1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new j3b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void m0() {
        ArrayList arrayList = this.y0;
        arrayList.clear();
        ArrayList arrayList2 = this.x0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            n4b n4bVar = (n4b) obj;
            s67 f = this.D0.f(n4bVar.b());
            if (f != null) {
                n4bVar.b = f;
                arrayList.add(n4bVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    public final void o0(View view) {
        if (view instanceof b4b) {
            return;
        }
        if ((view instanceof kfa) && !this.T.e1()) {
            Drawable background = view.getBackground();
            if (background instanceof go2) {
                go2 go2Var = (go2) background;
                if ((go2Var.a instanceof ColorDrawable) && go2Var.b != null) {
                    int w0 = brb.w0(null, brb.b7, false);
                    if (this.H0 == null || this.I0 != w0) {
                        this.I0 = w0;
                        this.H0 = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) go2Var.a).setColor(brb.w0(null, brb.a7, false));
                    go2Var.b.setColorFilter(this.H0);
                    view.invalidate();
                    return;
                }
            }
            go2 go2Var2 = new go2(new ColorDrawable(brb.w0(null, brb.a7, false)), brb.W0(org.telegram.messenger.a.b, 2131231233, brb.b7), 0, 0);
            go2Var2.x = true;
            view.setBackground(go2Var2);
        } else if (view instanceof ql1) {
            ((ql1) view).a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        nba nbaVar = this.G0;
        if (nbaVar != null) {
            nbaVar.a();
            this.G0 = null;
        }
        op7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        nba nbaVar2 = new nba(notificationCenter, this);
        nbaVar2.b(op7.C);
        nbaVar2.b(op7.T);
        nbaVar2.b(op7.W2);
        nbaVar2.b(op7.A5);
        this.G0 = nbaVar2;
        z8b P1 = getMessagesController().P1();
        long j = this.b;
        s8b z = P1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            l0();
        } else {
            ye7.t1(this.currentAccount).f3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        nba nbaVar = this.G0;
        if (nbaVar != null) {
            nbaVar.a();
            this.G0 = null;
        }
        ie[] ieVarArr = this.h0;
        ie ieVar = ieVarArr[0];
        if (ieVar != null) {
            ieVar.dismiss();
            ieVarArr[0] = null;
        }
        s8b s8bVar = this.D0;
        if (s8bVar != null) {
            s8bVar.z(this.E0);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            i92 i92Var = this.S;
            if (i92Var != null) {
                i92Var.i(brb.w0(null, brb.Fj, false), brb.w0(null, brb.Gj, false));
            }
            s0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void p0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            n15[] n15VarArr = this.r0;
            if (i2 < n15VarArr.length) {
                n15 n15Var = n15VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                n15Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void q0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            n15 n15Var = this.r0[i];
            n15Var.K = max;
            n15Var.J = z;
            n15Var.invalidate();
        }
        this.p0.invalidate();
    }

    public final void r0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$CC.comparingLong(new fi((byte) 4))));
    }

    public final void s0() {
        q3b q3bVar;
        q3b q3bVar2;
        q3b q3bVar3;
        q3b q3bVar4;
        q3b q3bVar5 = this.T;
        if (q3bVar5 != null) {
            int childCount = q3bVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                q3bVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                o0(q3bVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = q3bVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                q3bVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                o0(q3bVar2.X(i3));
                i3++;
            }
            int cachedChildCount = q3bVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                q3bVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                o0(q3bVar3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = q3bVar3.getAttachedScrapChildCount();
            while (true) {
                q3bVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                o0(q3bVar4.P(i));
                i++;
            }
            q3bVar4.getRecycledViewPool().a();
        }
        og0 og0Var = this.a0;
        if (og0Var != null) {
            og0Var.b = true;
        }
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q4b.t0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
