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
public final class cab extends e implements nu7 {
    public boolean A0;
    public boolean B0;
    public p9b C0;
    public feb D0;
    public o9b E;
    public int E0;
    public o9b F;
    public final osa F0;
    public o9b G;
    public k7d G0;
    public y9b H;
    public PorterDuffColorFilter H0;
    public o9b I;
    public int I0;
    public o9b J;
    public o9b K;
    public o9b L;
    public o9b M;
    public o9b N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public aa2 S;
    public c9b T;
    public pa6 U;
    public final hr V;
    public ca9 W;
    public h9b X;
    public d9b Y;
    public bab Z;
    public TLRPC.ChatFull a;
    public wg0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public o9b d;
    public final boolean d0;
    public o9b e;
    public final boolean e0;
    public x9b f;
    public long f0;
    public long g0;
    public o9b h;
    public final ce[] h0;
    public a9b i0;
    public ci1 j0;
    public sk1 k0;
    public View l0;
    public FrameLayout m0;
    public o9b n;
    public on0 n0;
    public final boolean o0;
    public ep6 p0;
    public FrameLayout q0;
    public o9b r;
    public y45[] r0;
    public o9b s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public o9b w;
    public final ArrayList w0;
    public o9b x;
    public final ArrayList x0;
    public o9b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public cab(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new hr(50);
        this.h0 = new ce[1];
        this.s0 = -1;
        this.t0 = new SparseIntArray();
        this.u0 = new SparseIntArray();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.B0 = true;
        this.F0 = new osa(this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.c0 = bundle.getBoolean("is_megagroup", false);
        this.d0 = bundle.getBoolean("start_from_boosts", false);
        this.e0 = bundle.getBoolean("start_from_monetization", false);
        this.o0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().N0(j);
    }

    public static e f0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull N0 = li7.s1(djc.t0).N0(chat.id);
        if (N0 != null && (N0.can_view_stats || N0.can_view_stars_revenue)) {
            return new cab(bundle);
        }
        return new up0(-chat.id);
    }

    public static xl1 g0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new xl1(jSONObject);
        }
        if (i == 1) {
            return new xl1(jSONObject);
        }
        if (i == 2) {
            ?? xl1Var = new xl1(jSONObject);
            int length = ((wl1) xl1Var.d.get(0)).a.length;
            int size = xl1Var.d.size();
            xl1Var.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = xl1Var.l;
                if (i2 < length) {
                    jArr[i2] = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        long[] jArr2 = xl1Var.l;
                        jArr2[i2] = jArr2[i2] + ((wl1) xl1Var.d.get(i3)).a[i2];
                    }
                    i2++;
                } else {
                    xl1Var.m = new it4(jArr);
                    return xl1Var;
                }
            }
        } else if (i == 4) {
            ?? xl1Var2 = new xl1(jSONObject);
            if (z) {
                long[] jArr3 = new long[xl1Var2.d.size()];
                int[] iArr = new int[xl1Var2.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < xl1Var2.d.size(); i4++) {
                    int length2 = xl1Var2.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((wl1) xl1Var2.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < xl1Var2.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > xl1Var2.a.length / 2.0f) {
                        arrayList.add((wl1) xl1Var2.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    xl1Var2.d.remove((wl1) obj);
                }
            }
            int length3 = ((wl1) xl1Var2.d.get(0)).a.length;
            int size3 = xl1Var2.d.size();
            xl1Var2.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = xl1Var2.l;
                if (i8 < length3) {
                    jArr4[i8] = 0;
                    for (int i9 = 0; i9 < size3; i9++) {
                        long[] jArr5 = xl1Var2.l;
                        jArr5[i8] = jArr5[i8] + ((wl1) xl1Var2.d.get(i9)).a[i8];
                    }
                    i8++;
                } else {
                    new it4(jArr4);
                    return xl1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static o9b h0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        o9b o9bVar = new o9b(str, i);
        o9bVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                xl1 g0 = g0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                o9bVar.d = g0;
                if (g0 != null) {
                    g0.h = statsGraph.rate;
                }
                o9bVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (g0 == null || (jArr2 = g0.a) == null || jArr2.length < 2) {
                    o9bVar.l = true;
                }
                if (i == 4 && g0 != null && (jArr = g0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    o9bVar.e = new mya(g0, j);
                    o9bVar.c = j;
                    return o9bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            o9bVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return o9bVar;
    }

    public static void o0(o9b o9bVar, ArrayList arrayList, ixb ixbVar) {
        xl1 xl1Var;
        int i;
        if (o9bVar != null && (xl1Var = o9bVar.d) != null) {
            ArrayList arrayList2 = xl1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                wl1 wl1Var = (wl1) obj;
                int i3 = wl1Var.g;
                if (i3 >= 0) {
                    if (!jwb.f1(i3)) {
                        int i4 = wl1Var.g;
                        if (jwb.I == jwb.J) {
                            i = wl1Var.i;
                        } else {
                            i = wl1Var.h;
                        }
                        jwb.A1(i4, i, false);
                        jwb.fm[wl1Var.g] = wl1Var.h;
                    }
                    arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, wl1Var.g));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.p7));
        hashSet.add(Integer.valueOf(jwb.v6));
        hashSet.add(Integer.valueOf(jwb.u6));
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.gk));
        hashSet.add(Integer.valueOf(jwb.x6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.h5));
        hashSet.add(Integer.valueOf(jwb.Sj));
        hashSet.add(Integer.valueOf(jwb.Rj));
        hashSet.add(Integer.valueOf(jwb.Qj));
        hashSet.add(Integer.valueOf(jwb.Pj));
        hashSet.add(Integer.valueOf(jwb.Oj));
        hashSet.add(Integer.valueOf(jwb.Nj));
        hashSet.add(Integer.valueOf(jwb.j5));
        hashSet.add(Integer.valueOf(jwb.A6));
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
        cab cabVar = this;
        cabVar.setHasOwnBackground(true);
        cabVar.a0 = new wg0((ewb) null);
        li7 s1 = li7.s1(cabVar.currentAccount);
        long j = cabVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = li7.s1(cabVar.currentAccount).N0(j);
        if (N0 != null && N0.can_view_stats) {
            z = true;
        } else {
            z = false;
        }
        boolean R = ve2.R(M0);
        if (N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(y45.c(context, cabVar.resourceProvider, x45.K, 2131744468));
        }
        arrayList.add(y45.c(context, cabVar.resourceProvider, x45.Q, 2131753150));
        if (z2) {
            arrayList.add(y45.c(context, cabVar.resourceProvider, x45.R, 2131748134));
        }
        cabVar.r0 = (y45[]) arrayList.toArray(new y45[0]);
        ep6 ep6Var = new ep6(context, cabVar.resourceProvider);
        cabVar.p0 = ep6Var;
        ep6Var.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f));
        cabVar.p0.setMaxWidth(am.M(344.0f));
        cabVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        cabVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new f20((byte) 1));
        cabVar.q0.addView(cabVar.p0, b1f.e(-1, 72, 81));
        cabVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            y45[] y45VarArr = cabVar.r0;
            if (i3 >= y45VarArr.length) {
                break;
            }
            y45 y45Var = y45VarArr[i3];
            y45Var.setOnClickListener(new w0(cabVar, i3, (byte) 28));
            cabVar.p0.addView(cabVar.r0[i3]);
            cabVar.p0.j(y45Var, true, false);
            i3++;
        }
        cabVar.i0 = new a9b(cabVar, cabVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            ci1 ci1Var = new ci1(cabVar, -j, cabVar.getResourceProvider());
            cabVar.j0 = ci1Var;
            ci1Var.G.setCaptureSectionsDecoratorAllowed(true);
            cabVar.glassEngine.b(cabVar.j0.G);
        }
        if (z2) {
            Activity parentActivity = cabVar.getParentActivity();
            int i4 = cabVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            ewb resourceProvider = cabVar.getResourceProvider();
            y35 y35Var = cabVar.glassEngine;
            if (ve2.V(M0) && N0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            sk1 sk1Var = new sk1(parentActivity, cabVar, i4, j2, resourceProvider, y35Var, z4, N0.can_view_stars_revenue);
            cabVar = cabVar;
            cabVar.k0 = sk1Var;
            sk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        cabVar.i0.setAdapter(new b9b(cabVar, z5, R, z2, frameLayout4));
        boolean z6 = cabVar.o0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        cabVar.c = z3;
        if (z3) {
            if (cabVar.d0) {
                cabVar.i0.setPosition(z5 ? 1 : 0);
            } else if (cabVar.e0) {
                a9b a9bVar = cabVar.i0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                a9bVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        cabVar.q0(cabVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(cabVar.getParentActivity());
        frameLayout5.addView(cabVar.i0, b1f.g());
        View view = new View(context);
        cabVar.l0 = view;
        frameLayout5.addView(view, b1f.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        cabVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(cabVar.m0, b1f.g());
        frameLayout5.addView(cabVar.simpleActionBar);
        if (cabVar.c) {
            cabVar.setBulletinDelegate(new yz((byte) 13));
            cabVar.q0.setBackground(cabVar.getBaseSimpleGlass().d(cabVar.q0));
            frameLayout5.addView(cabVar.q0, b1f.e(i, -2, 80));
        }
        cabVar.fragmentView = frameLayout5;
        c9b c9bVar = new c9b(cabVar, context);
        cabVar.T = c9bVar;
        c9bVar.setCaptureSectionsDecoratorAllowed(true);
        cabVar.T.setSections(true);
        cabVar.T.setClipToPadding(false);
        cabVar.glassEngine.b(cabVar.T);
        cabVar.T.y1();
        LinearLayout linearLayout = new LinearLayout(context);
        cabVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        cabVar.W = imageView;
        imageView.setAutoRepeat(true);
        cabVar.W.f(2131624226, 120, 120, null);
        cabVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        int i5 = jwb.Dj;
        hxb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(jh6.M0(2131748504, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = jwb.Ej;
        hxb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(jh6.M0(2131748503, null));
        textView2.setGravity(1);
        cabVar.b0.addView(cabVar.W, b1f.t(120, 120, 1, 0, 0, 0, 20));
        cabVar.b0.addView(textView, b1f.t(-2, -2, 1, 0, 0, 0, 10));
        cabVar.b0.addView(textView2, b1f.r(-2, -2, 1));
        frameLayout4.addView(cabVar.b0, b1f.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        h9b h9bVar = cabVar.X;
        if (h9bVar == null) {
            h9bVar = new h9b(cabVar);
            cabVar.X = h9bVar;
        }
        cabVar.T.setAdapter(h9bVar);
        pa6 pa6Var = new pa6();
        cabVar.U = pa6Var;
        cabVar.T.setLayoutManager(pa6Var);
        cabVar.Y = new he3();
        cabVar.T.setItemAnimator(null);
        cabVar.T.j(new y6b(cabVar, (byte) 2));
        cabVar.T.setOnItemClickListener(new cb9(cabVar, (byte) 16));
        cabVar.T.setOnItemLongClickListener(new z8b(cabVar));
        frameLayout4.addView(cabVar.T);
        cabVar.S = new aa2(context, null, false, null);
        TLRPC.Chat M02 = cabVar.getMessagesController().M0(Long.valueOf(j));
        cabVar.S.setChatAvatar(M02);
        cabVar.simpleActionBar.setBackButtonDrawable(new oe0(false));
        qta qtaVar = cabVar.simpleActionBar;
        if (M02 == null) {
            str = "";
        } else {
            str = M02.title;
        }
        qtaVar.setTitle(str);
        cabVar.simpleActionBar.setActionBarMenuOnItemClick(new mv8(cabVar, (byte) 16));
        cabVar.S.i(jwb.x0(null, i5, false), jwb.x0(null, i6, false));
        boolean z7 = cabVar.B0;
        osa osaVar = cabVar.F0;
        if (z7) {
            cabVar.b0.setAlpha(0.0f);
            am.g3(osaVar, 500L);
            cabVar.b0.setVisibility(0);
            cabVar.T.setVisibility(8);
        } else {
            am.r(osaVar);
            cabVar.b0.setVisibility(8);
            cabVar.T.setVisibility(0);
        }
        rm0 c = cabVar.getBaseSimpleGlass().c.c(cabVar.p0, o2e.g(cabVar.resourceProvider), false);
        zr8.r(c, am.M(28.0f), 7.666f);
        cabVar.p0.setBackground(c);
        cabVar.glassEngine.c(cabVar.i0);
        oh0 baseSimpleGlass = cabVar.getBaseSimpleGlass();
        a9b a9bVar2 = cabVar.i0;
        qta qtaVar2 = cabVar.simpleActionBar;
        ewb ewbVar = cabVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = a9bVar2;
        baseSimpleGlass.a.c(a9bVar2);
        baseSimpleGlass.l(frameLayout5, qtaVar2, ewbVar);
        cabVar.n0 = new on0(0, new z8b(cabVar), r63.h, 380L, false);
        sk1 sk1Var2 = cabVar.k0;
        if (sk1Var2 != null) {
            oh0 baseSimpleGlass2 = cabVar.getBaseSimpleGlass();
            View view2 = sk1Var2.a1.e;
            rm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(o2e.l(sk1Var2.n0));
            c2.r(am.M(9.66f));
            c2.s(am.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = cabVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            am.E2(transactionTabs);
            cabVar.m0.addView(transactionTabs, layoutParams);
            cabVar.k0.setTabsPinnedChangedListener(new jia(cabVar, (byte) 29));
            cabVar.n0.a(cabVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new md(cabVar, (byte) 9));
        cabVar.getBaseSimpleGlass().p = new sj3(cabVar, frameLayout5, new ee(frameLayout5, (byte) 2), (byte) 1);
        cabVar.getBaseSimpleGlass().o = null;
        cabVar.simpleActionBar.setBackground(null);
        cabVar.l0.setBackground(cabVar.getBaseSimpleGlass().b(cabVar.l0));
        am.E2(cabVar.S.e);
        frameLayout5.addView(cabVar.S.e, b1f.e(42, 42, 53));
        cabVar.e0();
        cabVar.fragmentView.setBackgroundColor(cabVar.getThemedColor(jwb.a7));
        cabVar.C0 = new p9b(cabVar.X, cabVar.U);
        return cabVar.fragmentView;
    }

    public final void d0() {
        bab babVar = this.Z;
        if (babVar != null) {
            babVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof n9b) {
                ((n9b) childAt).b.u0.d(false, true);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        e eVar;
        e eVar2;
        e eVar3 = null;
        int i3 = 0;
        if (i == ru7.C5) {
            if (((feb) objArr[0]) == this.D0) {
                n0();
                s0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == ru7.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) kq1.o(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof cb2) {
                    ((ActionBarLayout) getParentLayout()).b0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) kq1.o(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) kq1.o(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).b0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof hw1) {
                        ho0.f(eVar3, chat, true);
                        return;
                    }
                    return;
                }
                finishFragment();
                if (eVar2 instanceof ProfileActivity) {
                    ho0.f(eVar2, chat, false);
                }
            }
        } else if (i == ru7.C) {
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
                    ca7 ca7Var = (ca7) arrayList2.get(i4);
                    int i5 = this.t0.get(ca7Var.f1(), -1);
                    if (i5 >= 0 && ((z9b) arrayList.get(i5)).b() == ca7Var.f1()) {
                        if (ca7Var.Z) {
                            arrayList3.add((z9b) arrayList.get(i5));
                        } else {
                            ((z9b) arrayList.get(i5)).b = ca7Var;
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
                    z9b z9bVar = (z9b) arrayList.get(i3);
                    if (z9bVar.b == null) {
                        this.s0 = z9bVar.b();
                        break;
                    } else {
                        arrayList4.add(z9bVar);
                        i3++;
                    }
                }
                if (arrayList4.size() < 20) {
                    l0();
                }
                s0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == ru7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.b && this.a == null) {
                this.a = chatFull;
                m0();
            }
        }
    }

    public final void e0() {
        int i;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.l0 != null) {
            int M = am.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.l0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.l0.setLayoutParams(layoutParams);
            }
            u0();
        }
        if (this.c) {
            i = am.M(72.0f);
        } else {
            i = 0;
        }
        am.y3(this.S.e, 0, ((a.getCurrentActionBarHeight() - am.M(42.0f)) / 2) + this.mSystemInsets.b, am.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        c9b c9bVar = this.T;
        if (c9bVar != null) {
            xv5 xv5Var = this.mSystemInsets;
            oh0.i(c9bVar, xv5Var.b, xv5Var.d, currentActionBarHeight, i);
        }
        ci1 ci1Var = this.j0;
        if (ci1Var != null) {
            ye9 ye9Var = ci1Var.G;
            xv5 xv5Var2 = this.mSystemInsets;
            oh0.i(ye9Var, xv5Var2.b, xv5Var2.d, currentActionBarHeight, i);
        }
        sk1 sk1Var = this.k0;
        if (sk1Var != null) {
            xv5 xv5Var3 = this.mSystemInsets;
            int i2 = xv5Var3.b;
            int i3 = xv5Var3.d;
            sk1Var.U0 = i2;
            sk1Var.V0 = i3;
            sk1Var.W0 = i;
            int y = j10.y(48.0f, i2, -am.M(8.0f));
            int y2 = j10.y(48.0f, i3, -am.M(8.0f));
            whc whcVar = sk1Var.X0;
            am.y3(whcVar, 0, y, 0, y2);
            whcVar.setPadding(whcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - y, whcVar.getPaddingRight(), (i3 + i) - y2);
            sk1Var.A(-y, -y2);
            sk1Var.C();
            sk1Var.requestLayout();
            sk1Var.invalidate();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        o9b o9bVar;
        o9b o9bVar2;
        b20 b20Var = new b20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new jxb(this.T, 0, new Class[]{zl1.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.j5));
        if (this.c0) {
            while (i < 6) {
                if (i == 0) {
                    o9bVar2 = this.d;
                } else if (i == 1) {
                    o9bVar2 = this.I;
                } else if (i == 2) {
                    o9bVar2 = this.J;
                } else if (i == 3) {
                    o9bVar2 = this.K;
                } else if (i == 4) {
                    o9bVar2 = this.L;
                } else {
                    o9bVar2 = this.M;
                }
                o0(o9bVar2, arrayList, b20Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    o9bVar = this.d;
                } else if (i == 1) {
                    o9bVar = this.h;
                } else if (i == 2) {
                    o9bVar = this.n;
                } else if (i == 3) {
                    o9bVar = this.r;
                } else if (i == 4) {
                    o9bVar = this.s;
                } else if (i == 5) {
                    o9bVar = this.w;
                } else if (i == 6) {
                    o9bVar = this.y;
                } else if (i == 7) {
                    o9bVar = this.e;
                } else if (i == 8) {
                    o9bVar = this.x;
                } else if (i == 9) {
                    o9bVar = this.E;
                } else if (i == 10) {
                    o9bVar = this.F;
                } else {
                    o9bVar = this.G;
                }
                o0(o9bVar, arrayList, b20Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void i0(o9b[] o9bVarArr) {
        h9b h9bVar = this.X;
        if (h9bVar != null) {
            h9bVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            am.r(this.F0);
            this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new w29(this, (byte) 28));
            this.T.setVisibility(0);
            this.T.setAlpha(0.0f);
            this.T.animate().alpha(1.0f).setDuration(230L).start();
            for (o9b o9bVar : o9bVarArr) {
                if (o9bVar != null && o9bVar.d == null && o9bVar.f != null) {
                    o9bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new fq1(this, o9bVar, (byte) 1));
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (vo2.h(jwb.x0(null, jwb.d6, false)) <= 0.699999988079071d) {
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
        a9b a9bVar;
        if (motionEvent != null && this.k0 != null && (a9bVar = this.i0) != null) {
            View currentView = a9bVar.getCurrentView();
            sk1 sk1Var = this.k0;
            if (currentView == sk1Var && sk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        a9b a9bVar2 = this.i0;
        if (a9bVar2 != null && (a9bVar2.b != 0 || a9bVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new ca7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().l1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        am.f3(new w8b(this, arrayList, (byte) 1));
    }

    public final void k0(TLObject tLObject) {
        final cab cabVar;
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
            final o9b[] o9bVarArr = {h0(tL_broadcastStats.iv_interactions_graph, jh6.M0(2131749003, "IVInteractionsChartTitle"), 1, false), h0(tL_broadcastStats.followers_graph, jh6.M0(2131750564, "FollowersChartTitle"), 0, false), h0(tL_broadcastStats.top_hours_graph, jh6.M0(2131743606, "TopHoursChartTitle"), 0, false), h0(tL_broadcastStats.interactions_graph, jh6.M0(2131743101, "ViewsAndSharesChartTitle"), 1, false), h0(tL_broadcastStats.growth_graph, jh6.M0(2131749105, "GrowthChartTitle"), 0, false), h0(tL_broadcastStats.views_by_source_graph, jh6.M0(2131743100, "ViewsBySourceChartTitle"), 2, false), h0(tL_broadcastStats.new_followers_by_source_graph, jh6.M0(2131748001, "NewFollowersBySourceChartTitle"), 2, false), h0(tL_broadcastStats.languages_graph, jh6.M0(2131748768, "LanguagesChartTitle"), 4, true), h0(tL_broadcastStats.mute_graph, jh6.M0(2131747578, "NotificationsChartTitle"), 0, false), h0(tL_broadcastStats.reactions_by_emotion_graph, jh6.M0(2131746043, "ReactionsByEmotionChartTitle"), 2, false), h0(tL_broadcastStats.story_interactions_graph, jh6.M0(2131744232, "StoryInteractionsChartTitle"), 1, false), h0(tL_broadcastStats.story_reactions_by_emotion_graph, jh6.M0(2131744077, "StoryReactionsByEmotionChartTitle"), 2, false)};
            o9b o9bVar = o9bVarArr[2];
            if (o9bVar != null) {
                o9bVar.n = true;
            }
            ?? obj = new Object();
            mga a = x9b.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = jh6.M0(2131746036, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.e;
            obj.r = ((Boolean) a.c).booleanValue();
            obj.s = ((Boolean) a.d).booleanValue();
            mga a2 = x9b.a(tL_broadcastStats.reactions_per_story);
            obj.t = jh6.M0(2131746035, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.e;
            obj.w = ((Boolean) a2.c).booleanValue();
            obj.x = ((Boolean) a2.d).booleanValue();
            mga a3 = x9b.a(tL_broadcastStats.views_per_story);
            obj.y = jh6.M0(2131743098, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.e;
            obj.B = ((Boolean) a3.c).booleanValue();
            obj.C = ((Boolean) a3.d).booleanValue();
            mga a4 = x9b.a(tL_broadcastStats.shares_per_story);
            obj.D = jh6.M0(2131745047, "SharesPerStory");
            obj.E = (String) a4.b;
            obj.F = (String) a4.e;
            obj.G = ((Boolean) a4.c).booleanValue();
            obj.H = ((Boolean) a4.d).booleanValue();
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
            obj.a = jh6.M0(2131750564, "FollowersChartTitle");
            obj.b = am.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 != 0 && abs5 != 0.0f) {
                int i3 = (int) abs5;
                if (abs5 == i3) {
                    Locale locale = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str14 = "";
                    } else {
                        str14 = str2;
                    }
                    obj.c = (str14 + am.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str13 = "";
                    } else {
                        str13 = str2;
                    }
                    obj.c = String.format(locale2, "%s (%.1f%s)", str13 + am.p0(i2, 0), Float.valueOf(abs5), "%");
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
            obj.i = jh6.M0(2131745048, "SharesPerPost");
            obj.j = am.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 != 0 && abs6 != 0.0f) {
                int i5 = (int) abs6;
                if (abs6 == i5) {
                    Locale locale3 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str12 = "";
                    } else {
                        str12 = str2;
                    }
                    obj.k = (str12 + am.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    Locale locale4 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str11 = "";
                    } else {
                        str11 = str2;
                    }
                    obj.k = String.format(locale4, "%s (%.1f%s)", str11 + am.p0(i4, 0), Float.valueOf(abs6), "%");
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
            obj.e = jh6.M0(2131743099, "ViewsPerPost");
            obj.f = am.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 != 0 && abs7 != 0.0f) {
                int i7 = (int) abs7;
                if (abs7 == i7) {
                    Locale locale5 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str10 = "";
                    } else {
                        str10 = str2;
                    }
                    obj.g = (str10 + am.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    Locale locale6 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str9 = "";
                    } else {
                        str9 = str2;
                    }
                    obj.g = String.format(locale6, "%s (%.1f%s)", str9 + am.p0(i6, 0), Float.valueOf(abs7), "%");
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
            obj.m = jh6.M0(2131751102, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = kq1.p(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            cabVar = this;
            cabVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            cabVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            cabVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = cabVar.v0;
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
                    cabVar.t0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    cabVar.x0.add(obj2);
                    cabVar.u0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            am.f3(new w8b(cabVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((z9b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                zk7 messagesStorage = cabVar.getMessagesStorage();
                int i14 = cabVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new wj7(messagesStorage, z0c.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -cabVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            am.f3(new Runnable(cabVar) {
                public final cab b;

                {
                    this.b = cabVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    o9b[] o9bVarArr2 = o9bVarArr;
                    cab cabVar2 = this.b;
                    cabVar2.getClass();
                    switch (b2) {
                        case 0:
                            cabVar2.r = o9bVarArr2[0];
                            cabVar2.h = o9bVarArr2[1];
                            cabVar2.e = o9bVarArr2[2];
                            cabVar2.n = o9bVarArr2[3];
                            cabVar2.d = o9bVarArr2[4];
                            cabVar2.s = o9bVarArr2[5];
                            cabVar2.w = o9bVarArr2[6];
                            cabVar2.x = o9bVarArr2[7];
                            cabVar2.y = o9bVarArr2[8];
                            cabVar2.E = o9bVarArr2[9];
                            cabVar2.F = o9bVarArr2[10];
                            cabVar2.G = o9bVarArr2[11];
                            cabVar2.i0(o9bVarArr2);
                            return;
                        default:
                            cabVar2.d = o9bVarArr2[0];
                            cabVar2.I = o9bVarArr2[1];
                            cabVar2.J = o9bVarArr2[2];
                            cabVar2.K = o9bVarArr2[3];
                            cabVar2.L = o9bVarArr2[4];
                            cabVar2.M = o9bVarArr2[5];
                            cabVar2.e = o9bVarArr2[6];
                            cabVar2.N = o9bVarArr2[7];
                            cabVar2.i0(o9bVarArr2);
                            return;
                    }
                }
            });
        } else {
            cabVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            o9b h0 = h0(tL_megagroupStats.growth_graph, jh6.M0(2131749105, "GrowthChartTitle"), r10, r10);
            o9b h02 = h0(tL_megagroupStats.members_graph, jh6.M0(2131749157, "GroupMembersChartTitle"), r10, r10);
            o9b h03 = h0(tL_megagroupStats.new_members_by_source_graph, jh6.M0(2131747998, "NewMembersBySourceChartTitle"), 2, r10);
            o9b h04 = h0(tL_megagroupStats.languages_graph, jh6.M0(2131748345, "MembersLanguageChartTitle"), 4, true);
            o9b h05 = h0(tL_megagroupStats.messages_graph, jh6.M0(2131748189, "MessagesChartTitle"), 2, r10);
            o9b h06 = h0(tL_megagroupStats.actions_graph, jh6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            o9b h07 = h0(tL_megagroupStats.top_hours_graph, jh6.M0(2131743606, str), r10, r10);
            o9b h08 = h0(tL_megagroupStats.weekdays_graph, jh6.M0(2131743607, "TopDaysOfWeekChartTitle"), 4, r10);
            final o9b[] o9bVarArr2 = new o9b[8];
            o9bVarArr2[r10] = h0;
            o9bVarArr2[1] = h02;
            o9bVarArr2[2] = h03;
            o9bVarArr2[3] = h04;
            o9bVarArr2[4] = h05;
            o9bVarArr2[5] = h06;
            o9bVarArr2[6] = h07;
            o9bVarArr2[7] = h08;
            o9b o9bVar2 = o9bVarArr2[6];
            if (o9bVar2 != null) {
                o9bVar2.n = true;
            }
            o9b o9bVar3 = o9bVarArr2[7];
            if (o9bVar3 != null) {
                o9bVar3.o = true;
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
            obj3.a = jh6.M0(2131748344, "MembersOverviewTitle");
            obj3.b = am.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 != 0 && abs != 0.0f) {
                int i16 = (int) abs;
                if (abs == i16) {
                    Locale locale8 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str7 = "";
                    } else {
                        str7 = str2;
                    }
                    obj3.c = (str7 + am.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    Locale locale9 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    obj3.c = String.format(locale9, "%s (%.1f%s)", str6 + am.p0(i15, 0), Float.valueOf(abs), "%");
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
            obj3.i = jh6.M0(2131743103, "ViewingMembers");
            obj3.j = am.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 != 0 && abs2 != 0.0f) {
                Locale locale10 = Locale.ENGLISH;
                if (i17 <= 0) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                obj3.k = str5 + am.p0(i17, 0);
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
            obj3.m = jh6.M0(2131746727, "PostingMembers");
            obj3.n = am.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 != 0 && abs3 != 0.0f) {
                Locale locale11 = Locale.ENGLISH;
                if (i18 <= 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                obj3.o = str4 + am.p0(i18, 0);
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
            obj3.e = jh6.M0(2131748180, "MessagesOverview");
            obj3.f = am.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 != 0 && abs4 != 0.0f) {
                Locale locale12 = Locale.ENGLISH;
                if (i19 <= 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                obj3.g = str3 + am.p0(i19, 0);
            } else {
                obj3.g = "";
            }
            if (i19 >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            obj3.h = z4;
            cabVar.H = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            cabVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            cabVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = cabVar.O;
                    arrayList2 = cabVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = v9b.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(jh6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(jh6.a0("CharactersPerMessage", null, 2131752213, jh6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
                    obj5.a = v9b.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(jh6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(jh6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(jh6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    cabVar.R.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = v9b.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = jh6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    cabVar.Q.add(obj6);
                }
            }
            am.f3(new Runnable(cabVar) {
                public final cab b;

                {
                    this.b = cabVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    o9b[] o9bVarArr22 = o9bVarArr2;
                    cab cabVar2 = this.b;
                    cabVar2.getClass();
                    switch (b2) {
                        case 0:
                            cabVar2.r = o9bVarArr22[0];
                            cabVar2.h = o9bVarArr22[1];
                            cabVar2.e = o9bVarArr22[2];
                            cabVar2.n = o9bVarArr22[3];
                            cabVar2.d = o9bVarArr22[4];
                            cabVar2.s = o9bVarArr22[5];
                            cabVar2.w = o9bVarArr22[6];
                            cabVar2.x = o9bVarArr22[7];
                            cabVar2.y = o9bVarArr22[8];
                            cabVar2.E = o9bVarArr22[9];
                            cabVar2.F = o9bVarArr22[10];
                            cabVar2.G = o9bVarArr22[11];
                            cabVar2.i0(o9bVarArr22);
                            return;
                        default:
                            cabVar2.d = o9bVarArr22[0];
                            cabVar2.I = o9bVarArr22[1];
                            cabVar2.J = o9bVarArr22[2];
                            cabVar2.K = o9bVarArr22[3];
                            cabVar2.L = o9bVarArr22[4];
                            cabVar2.M = o9bVarArr22[5];
                            cabVar2.e = o9bVarArr22[6];
                            cabVar2.N = o9bVarArr22[7];
                            cabVar2.i0(o9bVarArr22);
                            return;
                    }
                }
            });
        }
    }

    public final void l0() {
        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
        tL_channels_getMessages.id = new ArrayList<>();
        ArrayList arrayList = this.v0;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = this.t0.get(this.s0); i2 < size; i2++) {
            if (((z9b) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((z9b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = li7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new v8b(this, (byte) 0));
    }

    public final void m0() {
        TL_stats.TL_getBroadcastStats tL_getBroadcastStats;
        if (this.o0) {
            return;
        }
        boolean z = this.c0;
        long j = this.b;
        if (z) {
            TL_stats.TL_getMegagroupStats tL_getMegagroupStats = new TL_stats.TL_getMegagroupStats();
            tL_getMegagroupStats.channel = li7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = li7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new v8b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void n0() {
        ArrayList arrayList = this.y0;
        arrayList.clear();
        ArrayList arrayList2 = this.x0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            z9b z9bVar = (z9b) obj;
            ca7 f = this.D0.f(z9bVar.b());
            if (f != null) {
                z9bVar.b = f;
                arrayList.add(z9bVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    @Override
    public final boolean onFragmentCreate() {
        k7d k7dVar = this.G0;
        if (k7dVar != null) {
            k7dVar.a();
            this.G0 = null;
        }
        ru7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        k7d k7dVar2 = new k7d(notificationCenter, this);
        k7dVar2.b(ru7.C);
        k7dVar2.b(ru7.V);
        k7dVar2.b(ru7.Y2);
        k7dVar2.b(ru7.C5);
        this.G0 = k7dVar2;
        meb O1 = getMessagesController().O1();
        long j = this.b;
        feb z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            m0();
        } else {
            li7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        k7d k7dVar = this.G0;
        if (k7dVar != null) {
            k7dVar.a();
            this.G0 = null;
        }
        ce[] ceVarArr = this.h0;
        ce ceVar = ceVarArr[0];
        if (ceVar != null) {
            ceVar.dismiss();
            ceVarArr[0] = null;
        }
        feb febVar = this.D0;
        if (febVar != null) {
            febVar.z(this.E0);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        e0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            aa2 aa2Var = this.S;
            if (aa2Var != null) {
                aa2Var.i(jwb.x0(null, jwb.Dj, false), jwb.x0(null, jwb.Ej, false));
            }
            t0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void p0(View view) {
        if (view instanceof n9b) {
            return;
        }
        if ((view instanceof mka) && !this.T.g1()) {
            Drawable background = view.getBackground();
            if (background instanceof zo2) {
                zo2 zo2Var = (zo2) background;
                if ((zo2Var.a instanceof ColorDrawable) && zo2Var.b != null) {
                    int x0 = jwb.x0(null, jwb.b7, false);
                    if (this.H0 == null || this.I0 != x0) {
                        this.I0 = x0;
                        this.H0 = new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) zo2Var.a).setColor(jwb.x0(null, jwb.a7, false));
                    zo2Var.b.setColorFilter(this.H0);
                    view.invalidate();
                    return;
                }
            }
            zo2 zo2Var2 = new zo2(new ColorDrawable(jwb.x0(null, jwb.a7, false)), jwb.X0(org.telegram.messenger.a.b, 2131231235, jwb.b7), 0, 0);
            zo2Var2.x = true;
            view.setBackground(zo2Var2);
        } else if (view instanceof zl1) {
            ((zl1) view).a();
        }
    }

    public final void q0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            y45[] y45VarArr = this.r0;
            if (i2 < y45VarArr.length) {
                y45 y45Var = y45VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y45Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void r0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            y45 y45Var = this.r0[i];
            y45Var.K = max;
            y45Var.J = z;
            y45Var.invalidate();
        }
        this.p0.invalidate();
    }

    public final void s0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$CC.comparingLong(new yh((byte) 4))));
    }

    public final void t0() {
        c9b c9bVar;
        c9b c9bVar2;
        c9b c9bVar3;
        c9b c9bVar4;
        c9b c9bVar5 = this.T;
        if (c9bVar5 != null) {
            int childCount = c9bVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                c9bVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                p0(c9bVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = c9bVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                c9bVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                p0(c9bVar2.X(i3));
                i3++;
            }
            int cachedChildCount = c9bVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                c9bVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                p0(c9bVar3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = c9bVar3.getAttachedScrapChildCount();
            while (true) {
                c9bVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                p0(c9bVar4.P(i));
                i++;
            }
            c9bVar4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.a0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cab.u0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
