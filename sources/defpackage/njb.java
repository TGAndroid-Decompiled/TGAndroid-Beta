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
public final class njb extends e implements r18 {
    public final ArrayList A0;
    public final ArrayList B0;
    public final ArrayList C0;
    public boolean D0;
    public boolean E0;
    public bjb F0;
    public onb G0;
    public ajb H;
    public int H0;
    public ajb I;
    public final x1b I0;
    public ajb J;
    public zpa J0;
    public kjb K;
    public PorterDuffColorFilter K0;
    public ajb L;
    public int L0;
    public ajb M;
    public ajb N;
    public ajb O;
    public ajb P;
    public ajb Q;
    public final ArrayList R;
    public final ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public db2 V;
    public oib W;
    public ug6 X;
    public final jr Y;
    public ei9 Z;
    public TLRPC.ChatFull a;
    public tib a0;
    public final long b;
    public pib b0;
    public boolean c;
    public ly c0;
    public ajb d;
    public hh0 d0;
    public ajb e;
    public LinearLayout e0;
    public jjb f;
    public final boolean f0;
    public final boolean g0;
    public ajb h;
    public final boolean h0;
    public long i0;
    public long j0;
    public final ee[] k0;
    public mib l0;
    public zi1 m0;
    public ajb n;
    public rl1 n0;
    public View o0;
    public FrameLayout p0;
    public fo0 q0;
    public ajb r;
    public final boolean r0;
    public ajb s;
    public kv6 s0;
    public FrameLayout t0;
    public fa5[] u0;
    public int v0;
    public ajb w;
    public final SparseIntArray w0;
    public ajb x;
    public final SparseIntArray x0;
    public ajb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public njb(Bundle bundle) {
        super(bundle);
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.Y = new jr(50);
        this.k0 = new ee[1];
        this.v0 = -1;
        this.w0 = new SparseIntArray();
        this.x0 = new SparseIntArray();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = new ArrayList();
        this.B0 = new ArrayList();
        this.C0 = new ArrayList();
        this.E0 = true;
        this.I0 = new x1b(this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.f0 = bundle.getBoolean("is_megagroup", false);
        this.g0 = bundle.getBoolean("start_from_boosts", false);
        this.h0 = bundle.getBoolean("start_from_monetization", false);
        this.r0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().N0(j);
    }

    public static e l0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull N0 = ep7.s1(ztc.w0).N0(chat.id);
        if (N0 != null && (N0.can_view_stats || N0.can_view_stars_revenue)) {
            return new njb(bundle);
        }
        return new kq0(-chat.id);
    }

    public static wm1 m0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new wm1(jSONObject);
        }
        if (i == 1) {
            return new wm1(jSONObject);
        }
        if (i == 2) {
            ?? wm1Var = new wm1(jSONObject);
            int length = ((vm1) wm1Var.d.get(0)).a.length;
            int size = wm1Var.d.size();
            wm1Var.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = wm1Var.l;
                if (i2 < length) {
                    jArr[i2] = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        long[] jArr2 = wm1Var.l;
                        jArr2[i2] = jArr2[i2] + ((vm1) wm1Var.d.get(i3)).a[i2];
                    }
                    i2++;
                } else {
                    wm1Var.m = new iga(jArr);
                    return wm1Var;
                }
            }
        } else if (i == 4) {
            ?? wm1Var2 = new wm1(jSONObject);
            if (z) {
                long[] jArr3 = new long[wm1Var2.d.size()];
                int[] iArr = new int[wm1Var2.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < wm1Var2.d.size(); i4++) {
                    int length2 = wm1Var2.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((vm1) wm1Var2.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < wm1Var2.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > wm1Var2.a.length / 2.0f) {
                        arrayList.add((vm1) wm1Var2.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    wm1Var2.d.remove((vm1) obj);
                }
            }
            int length3 = ((vm1) wm1Var2.d.get(0)).a.length;
            int size3 = wm1Var2.d.size();
            wm1Var2.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = wm1Var2.l;
                if (i8 < length3) {
                    jArr4[i8] = 0;
                    for (int i9 = 0; i9 < size3; i9++) {
                        long[] jArr5 = wm1Var2.l;
                        jArr5[i8] = jArr5[i8] + ((vm1) wm1Var2.d.get(i9)).a[i8];
                    }
                    i8++;
                } else {
                    new iga(jArr4);
                    return wm1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static ajb n0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        ajb ajbVar = new ajb(str, i);
        ajbVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                wm1 m0 = m0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                ajbVar.d = m0;
                if (m0 != null) {
                    m0.h = statsGraph.rate;
                }
                ajbVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (m0 == null || (jArr2 = m0.a) == null || jArr2.length < 2) {
                    ajbVar.l = true;
                }
                if (i == 4 && m0 != null && (jArr = m0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    ajbVar.e = new w7b(m0, j);
                    ajbVar.c = j;
                    return ajbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            ajbVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return ajbVar;
    }

    public static void u0(ajb ajbVar, ArrayList arrayList, n7c n7cVar) {
        wm1 wm1Var;
        int i;
        if (ajbVar != null && (wm1Var = ajbVar.d) != null) {
            ArrayList arrayList2 = wm1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                vm1 vm1Var = (vm1) obj;
                int i3 = vm1Var.g;
                if (i3 >= 0) {
                    if (!j6c.d1(i3)) {
                        int i4 = vm1Var.g;
                        if (j6c.I == j6c.J) {
                            i = vm1Var.i;
                        } else {
                            i = vm1Var.h;
                        }
                        j6c.y1(i4, i, false);
                        j6c.Zl[vm1Var.g] = vm1Var.h;
                    }
                    arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, vm1Var.g));
                }
            }
        }
    }

    public final void A0() {
        oib oibVar;
        oib oibVar2;
        oib oibVar3;
        oib oibVar4;
        oib oibVar5 = this.W;
        if (oibVar5 != null) {
            int childCount = oibVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                oibVar = this.W;
                if (i2 >= childCount) {
                    break;
                }
                v0(oibVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = oibVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                oibVar2 = this.W;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                v0(oibVar2.Z(i3));
                i3++;
            }
            int cachedChildCount = oibVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                oibVar3 = this.W;
                if (i4 >= cachedChildCount) {
                    break;
                }
                v0(oibVar3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = oibVar3.getAttachedScrapChildCount();
            while (true) {
                oibVar4 = this.W;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                v0(oibVar4.R(i));
                i++;
            }
            oibVar4.getRecycledViewPool().a();
        }
        hh0 hh0Var = this.d0;
        if (hh0Var != null) {
            hh0Var.b = true;
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.njb.B0():void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.j7));
        hashSet.add(Integer.valueOf(j6c.p6));
        hashSet.add(Integer.valueOf(j6c.o6));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.ak));
        hashSet.add(Integer.valueOf(j6c.r6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.b5));
        hashSet.add(Integer.valueOf(j6c.Mj));
        hashSet.add(Integer.valueOf(j6c.Lj));
        hashSet.add(Integer.valueOf(j6c.Kj));
        hashSet.add(Integer.valueOf(j6c.Jj));
        hashSet.add(Integer.valueOf(j6c.Ij));
        hashSet.add(Integer.valueOf(j6c.Hj));
        hashSet.add(Integer.valueOf(j6c.d5));
        hashSet.add(Integer.valueOf(j6c.u6));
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
        njb njbVar = this;
        njbVar.setHasOwnBackground(true);
        njbVar.d0 = new hh0((f6c) null);
        ep7 s1 = ep7.s1(njbVar.currentAccount);
        long j = njbVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = ep7.s1(njbVar.currentAccount).N0(j);
        if (N0 != null && N0.can_view_stats) {
            z = true;
        } else {
            z = false;
        }
        boolean R = dg2.R(M0);
        if (N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(fa5.c(context, njbVar.resourceProvider, ea5.N, 2131744416));
        }
        arrayList.add(fa5.c(context, njbVar.resourceProvider, ea5.T, 2131753150));
        if (z2) {
            arrayList.add(fa5.c(context, njbVar.resourceProvider, ea5.U, 2131748082));
        }
        njbVar.u0 = (fa5[]) arrayList.toArray(new fa5[0]);
        kv6 kv6Var = new kv6(context, njbVar.resourceProvider);
        njbVar.s0 = kv6Var;
        kv6Var.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(12.0f));
        njbVar.s0.setMaxWidth(cm.M(344.0f));
        njbVar.s0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        njbVar.t0 = frameLayout2;
        frameLayout2.setOnClickListener(new p20((byte) 1));
        njbVar.t0.addView(njbVar.s0, zdf.e(-1, 72, 81));
        njbVar.t0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            fa5[] fa5VarArr = njbVar.u0;
            if (i3 >= fa5VarArr.length) {
                break;
            }
            fa5 fa5Var = fa5VarArr[i3];
            fa5Var.setOnClickListener(new v0(njbVar, i3, (byte) 28));
            njbVar.s0.addView(njbVar.u0[i3]);
            njbVar.s0.j(fa5Var, true, false);
            i3++;
        }
        njbVar.l0 = new mib(njbVar, njbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            zi1 zi1Var = new zi1(njbVar, -j, njbVar.getResourceProvider());
            njbVar.m0 = zi1Var;
            zi1Var.J.setCaptureSectionsDecoratorAllowed(true);
            njbVar.glassEngine.b(njbVar.m0.J);
        }
        if (z2) {
            Activity parentActivity = njbVar.getParentActivity();
            int i4 = njbVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            f6c resourceProvider = njbVar.getResourceProvider();
            b95 b95Var = njbVar.glassEngine;
            if (dg2.V(M0) && N0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            rl1 rl1Var = new rl1(parentActivity, njbVar, i4, j2, resourceProvider, b95Var, z4, N0.can_view_stars_revenue);
            njbVar = njbVar;
            njbVar.n0 = rl1Var;
            rl1Var.a1.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        njbVar.l0.setAdapter(new nib(njbVar, z5, R, z2, frameLayout4));
        boolean z6 = njbVar.r0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        njbVar.c = z3;
        if (z3) {
            if (njbVar.g0) {
                njbVar.l0.setPosition(z5 ? 1 : 0);
            } else if (njbVar.h0) {
                mib mibVar = njbVar.l0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                mibVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        njbVar.w0(njbVar.l0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(njbVar.getParentActivity());
        frameLayout5.addView(njbVar.l0, zdf.g());
        View view = new View(context);
        njbVar.o0 = view;
        frameLayout5.addView(view, zdf.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        njbVar.p0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(njbVar.p0, zdf.g());
        frameLayout5.addView(njbVar.simpleActionBar);
        if (njbVar.c) {
            njbVar.setBulletinDelegate(new f00((byte) 13));
            njbVar.t0.setBackground(njbVar.getBaseSimpleGlass().d(njbVar.t0));
            frameLayout5.addView(njbVar.t0, zdf.e(i, -2, 80));
        }
        njbVar.fragmentView = frameLayout5;
        oib oibVar = new oib(njbVar, context);
        njbVar.W = oibVar;
        oibVar.setCaptureSectionsDecoratorAllowed(true);
        njbVar.W.setSections(true);
        njbVar.W.setClipToPadding(false);
        njbVar.glassEngine.b(njbVar.W);
        njbVar.W.y1();
        LinearLayout linearLayout = new LinearLayout(context);
        njbVar.e0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        njbVar.Z = imageView;
        imageView.setAutoRepeat(true);
        njbVar.Z.f(2131624239, 120, 120, null);
        njbVar.Z.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        int i5 = j6c.xj;
        m7c.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(on6.M0(2131748459, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = j6c.yj;
        m7c.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(on6.M0(2131748458, null));
        textView2.setGravity(1);
        njbVar.e0.addView(njbVar.Z, zdf.t(120, 120, 1, 0, 0, 0, 20));
        njbVar.e0.addView(textView, zdf.t(-2, -2, 1, 0, 0, 0, 10));
        njbVar.e0.addView(textView2, zdf.r(-2, -2, 1));
        frameLayout4.addView(njbVar.e0, zdf.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        tib tibVar = njbVar.a0;
        if (tibVar == null) {
            tibVar = new tib(njbVar);
            njbVar.a0 = tibVar;
        }
        njbVar.W.setAdapter(tibVar);
        ug6 ug6Var = new ug6();
        njbVar.X = ug6Var;
        njbVar.W.setLayoutManager(ug6Var);
        njbVar.b0 = new pg3();
        njbVar.W.setItemAnimator(null);
        njbVar.W.l(new kgb(njbVar, (byte) 2));
        njbVar.W.setOnItemClickListener(new fj9(njbVar, (byte) 16));
        njbVar.W.setOnItemLongClickListener(new lib(njbVar));
        frameLayout4.addView(njbVar.W);
        njbVar.V = new db2(context, null, false, null);
        TLRPC.Chat M02 = njbVar.getMessagesController().M0(Long.valueOf(j));
        njbVar.V.setChatAvatar(M02);
        njbVar.simpleActionBar.setBackButtonDrawable(new af0(false));
        z2b z2bVar = njbVar.simpleActionBar;
        if (M02 == null) {
            str = "";
        } else {
            str = M02.title;
        }
        z2bVar.setTitle(str);
        njbVar.simpleActionBar.setActionBarMenuOnItemClick(new h39(njbVar, (byte) 17));
        njbVar.V.i(j6c.v0(null, i5, false), j6c.v0(null, i6, false));
        boolean z7 = njbVar.E0;
        x1b x1bVar = njbVar.I0;
        if (z7) {
            njbVar.e0.setAlpha(0.0f);
            cm.g3(x1bVar, 500L);
            njbVar.e0.setVisibility(0);
            njbVar.W.setVisibility(8);
        } else {
            cm.r(x1bVar);
            njbVar.e0.setVisibility(8);
            njbVar.W.setVisibility(0);
        }
        hn0 c = njbVar.getBaseSimpleGlass().c.c(njbVar.s0, pfe.g(njbVar.resourceProvider), false);
        wz8.s(c, cm.M(28.0f), 7.666f);
        njbVar.s0.setBackground(c);
        njbVar.glassEngine.c(njbVar.l0);
        zh0 baseSimpleGlass = njbVar.getBaseSimpleGlass();
        mib mibVar2 = njbVar.l0;
        z2b z2bVar2 = njbVar.simpleActionBar;
        f6c f6cVar = njbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = mibVar2;
        baseSimpleGlass.a.c(mibVar2);
        baseSimpleGlass.l(frameLayout5, z2bVar2, f6cVar);
        njbVar.q0 = new fo0(0, new lib(njbVar), i83.h, 380L, false);
        rl1 rl1Var2 = njbVar.n0;
        if (rl1Var2 != null) {
            zh0 baseSimpleGlass2 = njbVar.getBaseSimpleGlass();
            View view2 = rl1Var2.d1.e;
            hn0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(pfe.l(rl1Var2.q0));
            c2.r(cm.M(9.66f));
            c2.s(cm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = njbVar.n0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            cm.E2(transactionTabs);
            njbVar.p0.addView(transactionTabs, layoutParams);
            njbVar.n0.setTabsPinnedChangedListener(new ibb(njbVar, (byte) 8));
            njbVar.q0.a(njbVar.n0.i0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new od(njbVar, (byte) 9));
        njbVar.getBaseSimpleGlass().p = new tm3(njbVar, frameLayout5, new ge(frameLayout5, (byte) 2), (byte) 1);
        njbVar.getBaseSimpleGlass().o = null;
        njbVar.simpleActionBar.setBackground(null);
        njbVar.o0.setBackground(njbVar.getBaseSimpleGlass().b(njbVar.o0));
        cm.E2(njbVar.V.e);
        frameLayout5.addView(njbVar.V.e, zdf.e(42, 42, 53));
        njbVar.k0();
        njbVar.fragmentView.setBackgroundColor(njbVar.getThemedColor(j6c.U6));
        njbVar.F0 = new bjb(njbVar.a0, njbVar.X);
        return njbVar.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        e eVar;
        e eVar2;
        e eVar3 = null;
        int i3 = 0;
        if (i == v18.C5) {
            if (((onb) objArr[0]) == this.G0) {
                t0();
                y0();
                if (this.a0 != null) {
                    this.W.setItemAnimator(null);
                    this.F0.e();
                }
            }
        } else if (i == v18.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) fr1.n(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof ic2) {
                    ((ActionBarLayout) getParentLayout()).b0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) fr1.n(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) fr1.n(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).b0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof zw1) {
                        xo0.f(eVar3, chat, true);
                        return;
                    }
                    return;
                }
                finishFragment();
                if (eVar2 instanceof ProfileActivity) {
                    xo0.f(eVar2, chat, false);
                }
            }
        } else if (i == v18.C) {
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
                    ug7 ug7Var = (ug7) arrayList2.get(i4);
                    int i5 = this.w0.get(ug7Var.f1(), -1);
                    if (i5 >= 0 && ((ljb) arrayList.get(i5)).b() == ug7Var.f1()) {
                        if (ug7Var.Z) {
                            arrayList3.add((ljb) arrayList.get(i5));
                        } else {
                            ((ljb) arrayList.get(i5)).b = ug7Var;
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
                    ljb ljbVar = (ljb) arrayList.get(i3);
                    if (ljbVar.b == null) {
                        this.v0 = ljbVar.b();
                        break;
                    } else {
                        arrayList4.add(ljbVar);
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
        } else if (i == v18.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.b && this.a == null) {
                this.a = chatFull;
                s0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ajb ajbVar;
        ajb ajbVar2;
        l20 l20Var = new l20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new o7c(this.W, 0, new Class[]{ym1.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.d5));
        if (this.f0) {
            while (i < 6) {
                if (i == 0) {
                    ajbVar2 = this.d;
                } else if (i == 1) {
                    ajbVar2 = this.L;
                } else if (i == 2) {
                    ajbVar2 = this.M;
                } else if (i == 3) {
                    ajbVar2 = this.N;
                } else if (i == 4) {
                    ajbVar2 = this.O;
                } else {
                    ajbVar2 = this.P;
                }
                u0(ajbVar2, arrayList, l20Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    ajbVar = this.d;
                } else if (i == 1) {
                    ajbVar = this.h;
                } else if (i == 2) {
                    ajbVar = this.n;
                } else if (i == 3) {
                    ajbVar = this.r;
                } else if (i == 4) {
                    ajbVar = this.s;
                } else if (i == 5) {
                    ajbVar = this.w;
                } else if (i == 6) {
                    ajbVar = this.y;
                } else if (i == 7) {
                    ajbVar = this.e;
                } else if (i == 8) {
                    ajbVar = this.x;
                } else if (i == 9) {
                    ajbVar = this.H;
                } else if (i == 10) {
                    ajbVar = this.I;
                } else {
                    ajbVar = this.J;
                }
                u0(ajbVar, arrayList, l20Var);
                i++;
            }
        }
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (lq2.h(j6c.v0(null, j6c.X5, false)) <= 0.699999988079071d) {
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
        mib mibVar;
        if (motionEvent != null && this.n0 != null && (mibVar = this.l0) != null) {
            View currentView = mibVar.getCurrentView();
            rl1 rl1Var = this.n0;
            if (currentView == rl1Var && rl1Var.H((motionEvent.getX() - this.l0.getX()) - this.n0.getX(), (motionEvent.getY() - this.l0.getY()) - this.n0.getY())) {
                return false;
            }
        }
        mib mibVar2 = this.l0;
        if (mibVar2 != null && (mibVar2.b != 0 || mibVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0() {
        ly lyVar = this.c0;
        if (lyVar != null) {
            lyVar.b = true;
        }
        int childCount = this.W.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.W.getChildAt(i);
            if (childAt instanceof zib) {
                ((zib) childAt).b.x0.d(false, true);
            }
        }
    }

    public final void k0() {
        int i;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.o0 != null) {
            int M = cm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.o0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.o0.setLayoutParams(layoutParams);
            }
            B0();
        }
        if (this.c) {
            i = cm.M(72.0f);
        } else {
            i = 0;
        }
        cm.y3(this.V.e, 0, ((a.getCurrentActionBarHeight() - cm.M(42.0f)) / 2) + this.mSystemInsets.b, cm.M(6.0f), 0);
        this.t0.setPadding(0, 0, 0, this.mSystemInsets.d);
        oib oibVar = this.W;
        if (oibVar != null) {
            u16 u16Var = this.mSystemInsets;
            zh0.i(oibVar, u16Var.b, u16Var.d, currentActionBarHeight, i);
        }
        zi1 zi1Var = this.m0;
        if (zi1Var != null) {
            bn9 bn9Var = zi1Var.J;
            u16 u16Var2 = this.mSystemInsets;
            zh0.i(bn9Var, u16Var2.b, u16Var2.d, currentActionBarHeight, i);
        }
        rl1 rl1Var = this.n0;
        if (rl1Var != null) {
            u16 u16Var3 = this.mSystemInsets;
            int i2 = u16Var3.b;
            int i3 = u16Var3.d;
            rl1Var.X0 = i2;
            rl1Var.Y0 = i3;
            rl1Var.Z0 = i;
            int z = y40.z(48.0f, i2, -cm.M(8.0f));
            int z2 = y40.z(48.0f, i3, -cm.M(8.0f));
            qsc qscVar = rl1Var.a1;
            cm.y3(qscVar, 0, z, 0, z2);
            qscVar.setPadding(qscVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - z, qscVar.getPaddingRight(), (i3 + i) - z2);
            rl1Var.A(-z, -z2);
            rl1Var.C();
            rl1Var.requestLayout();
            rl1Var.invalidate();
        }
    }

    public final void o0(ajb[] ajbVarArr) {
        tib tibVar = this.a0;
        if (tibVar != null) {
            tibVar.E();
            this.W.setItemAnimator(null);
            this.a0.f();
        }
        this.E0 = false;
        LinearLayout linearLayout = this.e0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            cm.r(this.I0);
            this.e0.animate().alpha(0.0f).setDuration(230L).setListener(new t79(this, (byte) 29));
            this.W.setVisibility(0);
            this.W.setAlpha(0.0f);
            this.W.animate().alpha(1.0f).setDuration(230L).start();
            for (ajb ajbVar : ajbVarArr) {
                if (ajbVar != null && ajbVar.d == null && ajbVar.f != null) {
                    ajbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new ar1(this, ajbVar, (byte) 1));
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        zpa zpaVar = this.J0;
        if (zpaVar != null) {
            zpaVar.a();
            this.J0 = null;
        }
        v18 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zpa zpaVar2 = new zpa(notificationCenter, this);
        zpaVar2.c(v18.C);
        zpaVar2.c(v18.V);
        zpaVar2.c(v18.Y2);
        zpaVar2.c(v18.C5);
        this.J0 = zpaVar2;
        vnb O1 = getMessagesController().O1();
        long j = this.b;
        onb z = O1.z(2, -1, -j, true);
        this.G0 = z;
        if (z != null) {
            this.H0 = z.o();
        }
        if (this.a != null) {
            s0();
        } else {
            ep7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        zpa zpaVar = this.J0;
        if (zpaVar != null) {
            zpaVar.a();
            this.J0 = null;
        }
        ee[] eeVarArr = this.k0;
        ee eeVar = eeVarArr[0];
        if (eeVar != null) {
            eeVar.dismiss();
            eeVarArr[0] = null;
        }
        onb onbVar = this.G0;
        if (onbVar != null) {
            onbVar.z(this.H0);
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
            db2 db2Var = this.V;
            if (db2Var != null) {
                db2Var.i(j6c.v0(null, j6c.xj, false), j6c.v0(null, j6c.yj, false));
            }
            A0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new ug7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().n1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        cm.f3(new iib(this, arrayList, (byte) 1));
    }

    public final void q0(TLObject tLObject) {
        final njb njbVar;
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
            final ajb[] ajbVarArr = {n0(tL_broadcastStats.iv_interactions_graph, on6.M0(2131748958, "IVInteractionsChartTitle"), 1, false), n0(tL_broadcastStats.followers_graph, on6.M0(2131750564, "FollowersChartTitle"), 0, false), n0(tL_broadcastStats.top_hours_graph, on6.M0(2131743554, "TopHoursChartTitle"), 0, false), n0(tL_broadcastStats.interactions_graph, on6.M0(2131743049, "ViewsAndSharesChartTitle"), 1, false), n0(tL_broadcastStats.growth_graph, on6.M0(2131749060, "GrowthChartTitle"), 0, false), n0(tL_broadcastStats.views_by_source_graph, on6.M0(2131743048, "ViewsBySourceChartTitle"), 2, false), n0(tL_broadcastStats.new_followers_by_source_graph, on6.M0(2131747949, "NewFollowersBySourceChartTitle"), 2, false), n0(tL_broadcastStats.languages_graph, on6.M0(2131748723, "LanguagesChartTitle"), 4, true), n0(tL_broadcastStats.mute_graph, on6.M0(2131747526, "NotificationsChartTitle"), 0, false), n0(tL_broadcastStats.reactions_by_emotion_graph, on6.M0(2131745991, "ReactionsByEmotionChartTitle"), 2, false), n0(tL_broadcastStats.story_interactions_graph, on6.M0(2131744180, "StoryInteractionsChartTitle"), 1, false), n0(tL_broadcastStats.story_reactions_by_emotion_graph, on6.M0(2131744025, "StoryReactionsByEmotionChartTitle"), 2, false)};
            ajb ajbVar = ajbVarArr[2];
            if (ajbVar != null) {
                ajbVar.n = true;
            }
            ?? obj = new Object();
            zjd a = jjb.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = on6.M0(2131745984, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.c;
            obj.r = ((Boolean) a.d).booleanValue();
            obj.s = ((Boolean) a.e).booleanValue();
            zjd a2 = jjb.a(tL_broadcastStats.reactions_per_story);
            obj.t = on6.M0(2131745983, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.c;
            obj.w = ((Boolean) a2.d).booleanValue();
            obj.x = ((Boolean) a2.e).booleanValue();
            zjd a3 = jjb.a(tL_broadcastStats.views_per_story);
            obj.y = on6.M0(2131743046, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.c;
            obj.B = ((Boolean) a3.d).booleanValue();
            obj.C = ((Boolean) a3.e).booleanValue();
            zjd a4 = jjb.a(tL_broadcastStats.shares_per_story);
            obj.D = on6.M0(2131744995, "SharesPerStory");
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
            obj.a = on6.M0(2131750564, "FollowersChartTitle");
            obj.b = cm.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 != 0 && abs5 != 0.0f) {
                int i3 = (int) abs5;
                if (abs5 == i3) {
                    Locale locale = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str14 = "";
                    } else {
                        str14 = str2;
                    }
                    obj.c = (str14 + cm.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str13 = "";
                    } else {
                        str13 = str2;
                    }
                    obj.c = String.format(locale2, "%s (%.1f%s)", str13 + cm.p0(i2, 0), Float.valueOf(abs5), "%");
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
            obj.i = on6.M0(2131744996, "SharesPerPost");
            obj.j = cm.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 != 0 && abs6 != 0.0f) {
                int i5 = (int) abs6;
                if (abs6 == i5) {
                    Locale locale3 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str12 = "";
                    } else {
                        str12 = str2;
                    }
                    obj.k = (str12 + cm.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    Locale locale4 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str11 = "";
                    } else {
                        str11 = str2;
                    }
                    obj.k = String.format(locale4, "%s (%.1f%s)", str11 + cm.p0(i4, 0), Float.valueOf(abs6), "%");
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
            obj.e = on6.M0(2131743047, "ViewsPerPost");
            obj.f = cm.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 != 0 && abs7 != 0.0f) {
                int i7 = (int) abs7;
                if (abs7 == i7) {
                    Locale locale5 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str10 = "";
                    } else {
                        str10 = str2;
                    }
                    obj.g = (str10 + cm.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    Locale locale6 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str9 = "";
                    } else {
                        str9 = str2;
                    }
                    obj.g = String.format(locale6, "%s (%.1f%s)", str9 + cm.p0(i6, 0), Float.valueOf(abs7), "%");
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
            obj.m = on6.M0(2131751102, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = fr1.o(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            njbVar = this;
            njbVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            njbVar.i0 = tL_statsDateRangeDays.max_date * 1000;
            njbVar.j0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = njbVar.y0;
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
                    njbVar.w0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    njbVar.A0.add(obj2);
                    njbVar.x0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            cm.f3(new iib(njbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((ljb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                sr7 messagesStorage = njbVar.getMessagesStorage();
                int i14 = njbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new fq7(messagesStorage, lbc.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -njbVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            cm.f3(new Runnable(njbVar) {
                public final njb b;

                {
                    this.b = njbVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    ajb[] ajbVarArr2 = ajbVarArr;
                    njb njbVar2 = this.b;
                    njbVar2.getClass();
                    switch (b2) {
                        case 0:
                            njbVar2.r = ajbVarArr2[0];
                            njbVar2.h = ajbVarArr2[1];
                            njbVar2.e = ajbVarArr2[2];
                            njbVar2.n = ajbVarArr2[3];
                            njbVar2.d = ajbVarArr2[4];
                            njbVar2.s = ajbVarArr2[5];
                            njbVar2.w = ajbVarArr2[6];
                            njbVar2.x = ajbVarArr2[7];
                            njbVar2.y = ajbVarArr2[8];
                            njbVar2.H = ajbVarArr2[9];
                            njbVar2.I = ajbVarArr2[10];
                            njbVar2.J = ajbVarArr2[11];
                            njbVar2.o0(ajbVarArr2);
                            return;
                        default:
                            njbVar2.d = ajbVarArr2[0];
                            njbVar2.L = ajbVarArr2[1];
                            njbVar2.M = ajbVarArr2[2];
                            njbVar2.N = ajbVarArr2[3];
                            njbVar2.O = ajbVarArr2[4];
                            njbVar2.P = ajbVarArr2[5];
                            njbVar2.e = ajbVarArr2[6];
                            njbVar2.Q = ajbVarArr2[7];
                            njbVar2.o0(ajbVarArr2);
                            return;
                    }
                }
            });
        } else {
            njbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            ajb n0 = n0(tL_megagroupStats.growth_graph, on6.M0(2131749060, "GrowthChartTitle"), r10, r10);
            ajb n02 = n0(tL_megagroupStats.members_graph, on6.M0(2131749112, "GroupMembersChartTitle"), r10, r10);
            ajb n03 = n0(tL_megagroupStats.new_members_by_source_graph, on6.M0(2131747946, "NewMembersBySourceChartTitle"), 2, r10);
            ajb n04 = n0(tL_megagroupStats.languages_graph, on6.M0(2131748300, "MembersLanguageChartTitle"), 4, true);
            ajb n05 = n0(tL_megagroupStats.messages_graph, on6.M0(2131748137, "MessagesChartTitle"), 2, r10);
            ajb n06 = n0(tL_megagroupStats.actions_graph, on6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            ajb n07 = n0(tL_megagroupStats.top_hours_graph, on6.M0(2131743554, str), r10, r10);
            ajb n08 = n0(tL_megagroupStats.weekdays_graph, on6.M0(2131743555, "TopDaysOfWeekChartTitle"), 4, r10);
            final ajb[] ajbVarArr2 = new ajb[8];
            ajbVarArr2[r10] = n0;
            ajbVarArr2[1] = n02;
            ajbVarArr2[2] = n03;
            ajbVarArr2[3] = n04;
            ajbVarArr2[4] = n05;
            ajbVarArr2[5] = n06;
            ajbVarArr2[6] = n07;
            ajbVarArr2[7] = n08;
            ajb ajbVar2 = ajbVarArr2[6];
            if (ajbVar2 != null) {
                ajbVar2.n = true;
            }
            ajb ajbVar3 = ajbVarArr2[7];
            if (ajbVar3 != null) {
                ajbVar3.o = true;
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
            obj3.a = on6.M0(2131748299, "MembersOverviewTitle");
            obj3.b = cm.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 != 0 && abs != 0.0f) {
                int i16 = (int) abs;
                if (abs == i16) {
                    Locale locale8 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str7 = "";
                    } else {
                        str7 = str2;
                    }
                    obj3.c = (str7 + cm.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    Locale locale9 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    obj3.c = String.format(locale9, "%s (%.1f%s)", str6 + cm.p0(i15, 0), Float.valueOf(abs), "%");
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
            obj3.i = on6.M0(2131743051, "ViewingMembers");
            obj3.j = cm.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 != 0 && abs2 != 0.0f) {
                Locale locale10 = Locale.ENGLISH;
                if (i17 <= 0) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                obj3.k = str5 + cm.p0(i17, 0);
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
            obj3.m = on6.M0(2131746675, "PostingMembers");
            obj3.n = cm.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 != 0 && abs3 != 0.0f) {
                Locale locale11 = Locale.ENGLISH;
                if (i18 <= 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                obj3.o = str4 + cm.p0(i18, 0);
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
            obj3.e = on6.M0(2131748128, "MessagesOverview");
            obj3.f = cm.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 != 0 && abs4 != 0.0f) {
                Locale locale12 = Locale.ENGLISH;
                if (i19 <= 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                obj3.g = str3 + cm.p0(i19, 0);
            } else {
                obj3.g = "";
            }
            if (i19 >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            obj3.h = z4;
            njbVar.K = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            njbVar.i0 = tL_statsDateRangeDays2.max_date * 1000;
            njbVar.j0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = njbVar.R;
                    arrayList2 = njbVar.S;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = hjb.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(on6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(on6.a0("CharactersPerMessage", null, 2131752213, on6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
                    obj5.a = hjb.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(on6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(on6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(on6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    njbVar.U.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = hjb.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = on6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    njbVar.T.add(obj6);
                }
            }
            cm.f3(new Runnable(njbVar) {
                public final njb b;

                {
                    this.b = njbVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    ajb[] ajbVarArr22 = ajbVarArr2;
                    njb njbVar2 = this.b;
                    njbVar2.getClass();
                    switch (b2) {
                        case 0:
                            njbVar2.r = ajbVarArr22[0];
                            njbVar2.h = ajbVarArr22[1];
                            njbVar2.e = ajbVarArr22[2];
                            njbVar2.n = ajbVarArr22[3];
                            njbVar2.d = ajbVarArr22[4];
                            njbVar2.s = ajbVarArr22[5];
                            njbVar2.w = ajbVarArr22[6];
                            njbVar2.x = ajbVarArr22[7];
                            njbVar2.y = ajbVarArr22[8];
                            njbVar2.H = ajbVarArr22[9];
                            njbVar2.I = ajbVarArr22[10];
                            njbVar2.J = ajbVarArr22[11];
                            njbVar2.o0(ajbVarArr22);
                            return;
                        default:
                            njbVar2.d = ajbVarArr22[0];
                            njbVar2.L = ajbVarArr22[1];
                            njbVar2.M = ajbVarArr22[2];
                            njbVar2.N = ajbVarArr22[3];
                            njbVar2.O = ajbVarArr22[4];
                            njbVar2.P = ajbVarArr22[5];
                            njbVar2.e = ajbVarArr22[6];
                            njbVar2.Q = ajbVarArr22[7];
                            njbVar2.o0(ajbVarArr22);
                            return;
                    }
                }
            });
        }
    }

    public final void r0() {
        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
        tL_channels_getMessages.id = new ArrayList<>();
        ArrayList arrayList = this.y0;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = this.w0.get(this.v0); i2 < size; i2++) {
            if (((ljb) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((ljb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = ep7.s1(this.currentAccount).h1(this.b);
        this.D0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new hib(this, (byte) 0));
    }

    public final void s0() {
        TL_stats.TL_getBroadcastStats tL_getBroadcastStats;
        if (this.r0) {
            return;
        }
        boolean z = this.f0;
        long j = this.b;
        if (z) {
            TL_stats.TL_getMegagroupStats tL_getMegagroupStats = new TL_stats.TL_getMegagroupStats();
            tL_getMegagroupStats.channel = ep7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = ep7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new hib(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            ljb ljbVar = (ljb) obj;
            ug7 f = this.G0.f(ljbVar.b());
            if (f != null) {
                ljbVar.b = f;
                arrayList.add(ljbVar);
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
        if (view instanceof zib) {
            return;
        }
        if ((view instanceof aua) && !this.W.g1()) {
            Drawable background = view.getBackground();
            if (background instanceof pq2) {
                pq2 pq2Var = (pq2) background;
                if ((pq2Var.a instanceof ColorDrawable) && pq2Var.b != null) {
                    int v0 = j6c.v0(null, j6c.V6, false);
                    if (this.K0 == null || this.L0 != v0) {
                        this.L0 = v0;
                        this.K0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) pq2Var.a).setColor(j6c.v0(null, j6c.U6, false));
                    pq2Var.b.setColorFilter(this.K0);
                    view.invalidate();
                    return;
                }
            }
            pq2 pq2Var2 = new pq2(new ColorDrawable(j6c.v0(null, j6c.U6, false)), j6c.W0(org.telegram.messenger.a.b, 2131231237, j6c.V6), 0, 0);
            pq2Var2.x = true;
            view.setBackground(pq2Var2);
        } else if (view instanceof ym1) {
            ((ym1) view).a();
        }
    }

    public final void w0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            fa5[] fa5VarArr = this.u0;
            if (i2 < fa5VarArr.length) {
                fa5 fa5Var = fa5VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fa5Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void x0(boolean z, float f) {
        for (int i = 0; i < this.u0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            fa5 fa5Var = this.u0[i];
            fa5Var.N = max;
            fa5Var.M = z;
            fa5Var.invalidate();
        }
        this.s0.invalidate();
    }

    public final void y0() {
        ArrayList arrayList = this.C0;
        arrayList.clear();
        arrayList.addAll(this.z0);
        arrayList.addAll(this.B0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$CC.comparingLong(new ai((byte) 4))));
    }
}
