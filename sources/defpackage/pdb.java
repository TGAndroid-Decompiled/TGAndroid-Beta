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
import org.telegram.tlgen.TLMethod_channels_getMessages;
import org.telegram.tlgen.TLMethod_stats_getBroadcastStats;
import org.telegram.tlgen.TLMethod_stats_getMegagroupStats;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class pdb extends e implements tw7 {
    public boolean A0;
    public boolean B0;
    public cdb C0;
    public rhb D0;
    public bdb E;
    public int E0;
    public bdb F;
    public final uva F0;
    public bdb G;
    public xcd G0;
    public ldb H;
    public PorterDuffColorFilter H0;
    public bdb I;
    public int I0;
    public bdb J;
    public bdb K;
    public bdb L;
    public bdb M;
    public bdb N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public z92 S;
    public pcb T;
    public cc6 U;
    public final ir V;
    public fd9 W;
    public ucb X;
    public qcb Y;
    public odb Z;
    public TLRPC.ChatFull a;
    public wg0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public bdb d;
    public final boolean d0;
    public bdb e;
    public final boolean e0;
    public kdb f;
    public long f0;
    public long g0;
    public bdb h;
    public final de[] h0;
    public ncb i0;
    public ci1 j0;
    public sk1 k0;
    public View l0;
    public FrameLayout m0;
    public bdb n;
    public mn0 n0;
    public final boolean o0;
    public tq6 p0;
    public FrameLayout q0;
    public bdb r;
    public b65[] r0;
    public bdb s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public bdb w;
    public final ArrayList w0;
    public bdb x;
    public final ArrayList x0;
    public bdb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public pdb(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new ir(50);
        this.h0 = new de[1];
        this.s0 = -1;
        this.t0 = new SparseIntArray();
        this.u0 = new SparseIntArray();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.B0 = true;
        this.F0 = new uva(this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.c0 = bundle.getBoolean("is_megagroup", false);
        this.d0 = bundle.getBoolean("start_from_boosts", false);
        this.e0 = bundle.getBoolean("start_from_monetization", false);
        this.o0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().N0(j);
    }

    public static e e0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull N0 = pk7.u1(znc.t0).N0(chat.id);
        if (N0 != null && (N0.can_view_stats || N0.can_view_stars_revenue)) {
            return new pdb(bundle);
        }
        return new sp0(-chat.id);
    }

    public static xl1 f0(JSONObject jSONObject, int i, boolean z) {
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
                    xl1Var.m = new fn4(jArr);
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
                    new fn4(jArr4);
                    return xl1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static bdb g0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        bdb bdbVar = new bdb(str, i);
        bdbVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                xl1 f0 = f0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                bdbVar.d = f0;
                if (f0 != null) {
                    f0.h = statsGraph.rate;
                }
                bdbVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (f0 == null || (jArr2 = f0.a) == null || jArr2.length < 2) {
                    bdbVar.l = true;
                }
                if (i == 4 && f0 != null && (jArr = f0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    bdbVar.e = new y1b(f0, j);
                    bdbVar.c = j;
                    return bdbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            bdbVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return bdbVar;
    }

    public static void n0(bdb bdbVar, ArrayList arrayList, s1c s1cVar) {
        xl1 xl1Var;
        int i;
        if (bdbVar != null && (xl1Var = bdbVar.d) != null) {
            ArrayList arrayList2 = xl1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                wl1 wl1Var = (wl1) obj;
                int i3 = wl1Var.g;
                if (i3 >= 0) {
                    if (!p0c.d1(i3)) {
                        int i4 = wl1Var.g;
                        if (p0c.I == p0c.J) {
                            i = wl1Var.i;
                        } else {
                            i = wl1Var.h;
                        }
                        p0c.y1(i4, i, false);
                        p0c.Zl[wl1Var.g] = wl1Var.h;
                    }
                    arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, wl1Var.g));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.j7));
        hashSet.add(Integer.valueOf(p0c.p6));
        hashSet.add(Integer.valueOf(p0c.o6));
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.ak));
        hashSet.add(Integer.valueOf(p0c.r6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.b5));
        hashSet.add(Integer.valueOf(p0c.Mj));
        hashSet.add(Integer.valueOf(p0c.Lj));
        hashSet.add(Integer.valueOf(p0c.Kj));
        hashSet.add(Integer.valueOf(p0c.Jj));
        hashSet.add(Integer.valueOf(p0c.Ij));
        hashSet.add(Integer.valueOf(p0c.Hj));
        hashSet.add(Integer.valueOf(p0c.d5));
        hashSet.add(Integer.valueOf(p0c.u6));
    }

    public final void c0() {
        odb odbVar = this.Z;
        if (odbVar != null) {
            odbVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof adb) {
                ((adb) childAt).b.u0.d(false, true);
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
        pdb pdbVar = this;
        pdbVar.setHasOwnBackground(true);
        pdbVar.a0 = new wg0((k0c) null);
        pk7 u1 = pk7.u1(pdbVar.currentAccount);
        long j = pdbVar.b;
        TLRPC.Chat M0 = u1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = pk7.u1(pdbVar.currentAccount).N0(j);
        if (N0 != null && N0.can_view_stats) {
            z = true;
        } else {
            z = false;
        }
        boolean R = bf2.R(M0);
        if (N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(b65.c(context, pdbVar.resourceProvider, a65.K, 2131744373));
        }
        arrayList.add(b65.c(context, pdbVar.resourceProvider, a65.Q, 2131753150));
        if (z2) {
            arrayList.add(b65.c(context, pdbVar.resourceProvider, a65.R, 2131748069));
        }
        pdbVar.r0 = (b65[]) arrayList.toArray(new b65[0]);
        tq6 tq6Var = new tq6(context, pdbVar.resourceProvider);
        pdbVar.p0 = tq6Var;
        tq6Var.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        pdbVar.p0.setMaxWidth(bm.M(344.0f));
        pdbVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        pdbVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new f20((byte) 1));
        pdbVar.q0.addView(pdbVar.p0, n6f.e(-1, 72, 81));
        pdbVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            b65[] b65VarArr = pdbVar.r0;
            if (i3 >= b65VarArr.length) {
                break;
            }
            b65 b65Var = b65VarArr[i3];
            b65Var.setOnClickListener(new w0(pdbVar, i3, (byte) 28));
            pdbVar.p0.addView(pdbVar.r0[i3]);
            pdbVar.p0.j(b65Var, true, false);
            i3++;
        }
        pdbVar.i0 = new ncb(pdbVar, pdbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            ci1 ci1Var = new ci1(pdbVar, -j, pdbVar.getResourceProvider());
            pdbVar.j0 = ci1Var;
            ci1Var.G.setCaptureSectionsDecoratorAllowed(true);
            pdbVar.glassEngine.b(pdbVar.j0.G);
        }
        if (z2) {
            Activity parentActivity = pdbVar.getParentActivity();
            int i4 = pdbVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            k0c resourceProvider = pdbVar.getResourceProvider();
            x45 x45Var = pdbVar.glassEngine;
            if (bf2.V(M0) && N0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            sk1 sk1Var = new sk1(parentActivity, pdbVar, i4, j2, resourceProvider, x45Var, z4, N0.can_view_stars_revenue);
            pdbVar = pdbVar;
            pdbVar.k0 = sk1Var;
            sk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        pdbVar.i0.setAdapter(new ocb(pdbVar, z5, R, z2, frameLayout4));
        boolean z6 = pdbVar.o0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        pdbVar.c = z3;
        if (z3) {
            if (pdbVar.d0) {
                pdbVar.i0.setPosition(z5 ? 1 : 0);
            } else if (pdbVar.e0) {
                ncb ncbVar = pdbVar.i0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                ncbVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        pdbVar.q0(pdbVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(pdbVar.getParentActivity());
        frameLayout5.addView(pdbVar.i0, n6f.g());
        View view = new View(context);
        pdbVar.l0 = view;
        frameLayout5.addView(view, n6f.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        pdbVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(pdbVar.m0, n6f.g());
        frameLayout5.addView(pdbVar.simpleActionBar);
        if (pdbVar.c) {
            pdbVar.setBulletinDelegate(new a00((byte) 12));
            pdbVar.q0.setBackground(pdbVar.getBaseSimpleGlass().d(pdbVar.q0));
            frameLayout5.addView(pdbVar.q0, n6f.e(i, -2, 80));
        }
        pdbVar.fragmentView = frameLayout5;
        pcb pcbVar = new pcb(pdbVar, context);
        pdbVar.T = pcbVar;
        pcbVar.setCaptureSectionsDecoratorAllowed(true);
        pdbVar.T.setSections(true);
        pdbVar.T.setClipToPadding(false);
        pdbVar.glassEngine.b(pdbVar.T);
        pdbVar.T.z1();
        LinearLayout linearLayout = new LinearLayout(context);
        pdbVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        pdbVar.W = imageView;
        imageView.setAutoRepeat(true);
        pdbVar.W.f(2131624227, 120, 120, null);
        pdbVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i5 = p0c.xj;
        r1c.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(wi6.M0(2131748446, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = p0c.yj;
        r1c.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(wi6.M0(2131748445, null));
        textView2.setGravity(1);
        pdbVar.b0.addView(pdbVar.W, n6f.t(120, 120, 1, 0, 0, 0, 20));
        pdbVar.b0.addView(textView, n6f.t(-2, -2, 1, 0, 0, 0, 10));
        pdbVar.b0.addView(textView2, n6f.r(-2, -2, 1));
        frameLayout4.addView(pdbVar.b0, n6f.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        ucb ucbVar = pdbVar.X;
        if (ucbVar == null) {
            ucbVar = new ucb(pdbVar);
            pdbVar.X = ucbVar;
        }
        pdbVar.T.setAdapter(ucbVar);
        cc6 cc6Var = new cc6();
        pdbVar.U = cc6Var;
        pdbVar.T.setLayoutManager(cc6Var);
        pdbVar.Y = new qe3();
        pdbVar.T.setItemAnimator(null);
        pdbVar.T.l(new kab(pdbVar, (byte) 2));
        pdbVar.T.setOnItemClickListener(new fe9(pdbVar, (byte) 16));
        pdbVar.T.setOnItemLongClickListener(new lcb(pdbVar));
        frameLayout4.addView(pdbVar.T);
        pdbVar.S = new z92(context, null, false, null);
        TLRPC.Chat M02 = pdbVar.getMessagesController().M0(Long.valueOf(j));
        pdbVar.S.setChatAvatar(M02);
        pdbVar.simpleActionBar.setBackButtonDrawable(new pe0(false));
        dxa dxaVar = pdbVar.simpleActionBar;
        if (M02 == null) {
            str = "";
        } else {
            str = M02.title;
        }
        dxaVar.setTitle(str);
        pdbVar.simpleActionBar.setActionBarMenuOnItemClick(new ey8(pdbVar, (byte) 17));
        pdbVar.S.i(p0c.v0(null, i5, false), p0c.v0(null, i6, false));
        boolean z7 = pdbVar.B0;
        uva uvaVar = pdbVar.F0;
        if (z7) {
            pdbVar.b0.setAlpha(0.0f);
            bm.h3(uvaVar, 500L);
            pdbVar.b0.setVisibility(0);
            pdbVar.T.setVisibility(8);
        } else {
            bm.r(uvaVar);
            pdbVar.b0.setVisibility(8);
            pdbVar.T.setVisibility(0);
        }
        qm0 c = pdbVar.getBaseSimpleGlass().c.c(pdbVar.p0, v7e.g(pdbVar.resourceProvider), false);
        vu8.s(c, bm.M(28.0f), 7.666f);
        pdbVar.p0.setBackground(c);
        pdbVar.glassEngine.c(pdbVar.i0);
        oh0 baseSimpleGlass = pdbVar.getBaseSimpleGlass();
        ncb ncbVar2 = pdbVar.i0;
        dxa dxaVar2 = pdbVar.simpleActionBar;
        k0c k0cVar = pdbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = ncbVar2;
        baseSimpleGlass.a.c(ncbVar2);
        baseSimpleGlass.l(frameLayout5, dxaVar2, k0cVar);
        pdbVar.n0 = new mn0(0, new lcb(pdbVar), a73.h, 380L, false);
        sk1 sk1Var2 = pdbVar.k0;
        if (sk1Var2 != null) {
            oh0 baseSimpleGlass2 = pdbVar.getBaseSimpleGlass();
            View view2 = sk1Var2.a1.e;
            qm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(v7e.m(sk1Var2.n0));
            c2.r(bm.M(9.66f));
            c2.s(bm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = pdbVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            bm.F2(transactionTabs);
            pdbVar.m0.addView(transactionTabs, layoutParams);
            pdbVar.k0.setTabsPinnedChangedListener(new mcb(pdbVar, (byte) 0));
            pdbVar.n0.a(pdbVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new nd(pdbVar, (byte) 9));
        pdbVar.getBaseSimpleGlass().p = new fk3(pdbVar, frameLayout5, new fe(frameLayout5, (byte) 2), (byte) 1);
        pdbVar.getBaseSimpleGlass().o = null;
        pdbVar.simpleActionBar.setBackground(null);
        pdbVar.l0.setBackground(pdbVar.getBaseSimpleGlass().b(pdbVar.l0));
        bm.F2(pdbVar.S.e);
        frameLayout5.addView(pdbVar.S.e, n6f.e(42, 42, 53));
        pdbVar.d0();
        pdbVar.fragmentView.setBackgroundColor(pdbVar.getThemedColor(p0c.U6));
        pdbVar.C0 = new cdb(pdbVar.X, pdbVar.U);
        return pdbVar.fragmentView;
    }

    public final void d0() {
        int i;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.l0 != null) {
            int M = bm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.l0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.l0.setLayoutParams(layoutParams);
            }
            u0();
        }
        if (this.c) {
            i = bm.M(72.0f);
        } else {
            i = 0;
        }
        bm.z3(this.S.e, 0, ((a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        pcb pcbVar = this.T;
        if (pcbVar != null) {
            hx5 hx5Var = this.mSystemInsets;
            oh0.i(pcbVar, hx5Var.b, hx5Var.d, currentActionBarHeight, i);
        }
        ci1 ci1Var = this.j0;
        if (ci1Var != null) {
            bi9 bi9Var = ci1Var.G;
            hx5 hx5Var2 = this.mSystemInsets;
            oh0.i(bi9Var, hx5Var2.b, hx5Var2.d, currentActionBarHeight, i);
        }
        sk1 sk1Var = this.k0;
        if (sk1Var != null) {
            hx5 hx5Var3 = this.mSystemInsets;
            int i2 = hx5Var3.b;
            int i3 = hx5Var3.d;
            sk1Var.U0 = i2;
            sk1Var.V0 = i3;
            sk1Var.W0 = i;
            int z = o40.z(48.0f, i2, -bm.M(8.0f));
            int z2 = o40.z(48.0f, i3, -bm.M(8.0f));
            pmc pmcVar = sk1Var.X0;
            bm.z3(pmcVar, 0, z, 0, z2);
            pmcVar.setPadding(pmcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - z, pmcVar.getPaddingRight(), (i3 + i) - z2);
            sk1Var.A(-z, -z2);
            sk1Var.C();
            sk1Var.requestLayout();
            sk1Var.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        e eVar;
        e eVar2;
        e eVar3 = null;
        int i3 = 0;
        if (i == xw7.F5) {
            if (((rhb) objArr[0]) == this.D0) {
                m0();
                s0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == xw7.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) xr1.p(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof eb2) {
                    ((ActionBarLayout) getParentLayout()).b0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) xr1.p(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) xr1.p(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).b0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof zv1) {
                        fo0.f(eVar3, chat, true);
                        return;
                    }
                    return;
                }
                finishFragment();
                if (eVar2 instanceof ProfileActivity) {
                    fo0.f(eVar2, chat, false);
                }
            }
        } else if (i == xw7.C) {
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
                    fc7 fc7Var = (fc7) arrayList2.get(i4);
                    int i5 = this.t0.get(fc7Var.i1(), -1);
                    if (i5 >= 0 && ((mdb) arrayList.get(i5)).b() == fc7Var.i1()) {
                        if (fc7Var.Z) {
                            arrayList3.add((mdb) arrayList.get(i5));
                        } else {
                            ((mdb) arrayList.get(i5)).b = fc7Var;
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
                    mdb mdbVar = (mdb) arrayList.get(i3);
                    if (mdbVar.b == null) {
                        this.s0 = mdbVar.b();
                        break;
                    } else {
                        arrayList4.add(mdbVar);
                        i3++;
                    }
                }
                if (arrayList4.size() < 20) {
                    k0();
                }
                s0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == xw7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.b && this.a == null) {
                this.a = chatFull;
                l0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        bdb bdbVar;
        bdb bdbVar2;
        b20 b20Var = new b20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new t1c(this.T, 0, new Class[]{zl1.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.d5));
        if (this.c0) {
            while (i < 6) {
                if (i == 0) {
                    bdbVar2 = this.d;
                } else if (i == 1) {
                    bdbVar2 = this.I;
                } else if (i == 2) {
                    bdbVar2 = this.J;
                } else if (i == 3) {
                    bdbVar2 = this.K;
                } else if (i == 4) {
                    bdbVar2 = this.L;
                } else {
                    bdbVar2 = this.M;
                }
                n0(bdbVar2, arrayList, b20Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    bdbVar = this.d;
                } else if (i == 1) {
                    bdbVar = this.h;
                } else if (i == 2) {
                    bdbVar = this.n;
                } else if (i == 3) {
                    bdbVar = this.r;
                } else if (i == 4) {
                    bdbVar = this.s;
                } else if (i == 5) {
                    bdbVar = this.w;
                } else if (i == 6) {
                    bdbVar = this.y;
                } else if (i == 7) {
                    bdbVar = this.e;
                } else if (i == 8) {
                    bdbVar = this.x;
                } else if (i == 9) {
                    bdbVar = this.E;
                } else if (i == 10) {
                    bdbVar = this.F;
                } else {
                    bdbVar = this.G;
                }
                n0(bdbVar, arrayList, b20Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void h0(bdb[] bdbVarArr) {
        ucb ucbVar = this.X;
        if (ucbVar != null) {
            ucbVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            bm.r(this.F0);
            this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new o29(this, (byte) 29));
            this.T.setVisibility(0);
            this.T.setAlpha(0.0f);
            this.T.animate().alpha(1.0f).setDuration(230L).start();
            for (bdb bdbVar : bdbVarArr) {
                if (bdbVar != null && bdbVar.d == null && bdbVar.f != null) {
                    bdbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new bq1(this, bdbVar, (byte) 1));
                }
            }
        }
    }

    public final void i0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new fc7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().n1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        bm.g3(new icb(this, arrayList, (byte) 1));
    }

    @Override
    public final boolean isLightStatusBar() {
        if (fp2.h(p0c.v0(null, p0c.X5, false)) <= 0.699999988079071d) {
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
        ncb ncbVar;
        if (motionEvent != null && this.k0 != null && (ncbVar = this.i0) != null) {
            View currentView = ncbVar.getCurrentView();
            sk1 sk1Var = this.k0;
            if (currentView == sk1Var && sk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        ncb ncbVar2 = this.i0;
        if (ncbVar2 != null && (ncbVar2.b != 0 || ncbVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(TLObject tLObject) {
        final pdb pdbVar;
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
            final bdb[] bdbVarArr = {g0(tL_broadcastStats.iv_interactions_graph, wi6.M0(2131748945, "IVInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.followers_graph, wi6.M0(2131750561, "FollowersChartTitle"), 0, false), g0(tL_broadcastStats.top_hours_graph, wi6.M0(2131743509, "TopHoursChartTitle"), 0, false), g0(tL_broadcastStats.interactions_graph, wi6.M0(2131743004, "ViewsAndSharesChartTitle"), 1, false), g0(tL_broadcastStats.growth_graph, wi6.M0(2131749047, "GrowthChartTitle"), 0, false), g0(tL_broadcastStats.views_by_source_graph, wi6.M0(2131743003, "ViewsBySourceChartTitle"), 2, false), g0(tL_broadcastStats.new_followers_by_source_graph, wi6.M0(2131747936, "NewFollowersBySourceChartTitle"), 2, false), g0(tL_broadcastStats.languages_graph, wi6.M0(2131748710, "LanguagesChartTitle"), 4, true), g0(tL_broadcastStats.mute_graph, wi6.M0(2131747513, "NotificationsChartTitle"), 0, false), g0(tL_broadcastStats.reactions_by_emotion_graph, wi6.M0(2131745977, "ReactionsByEmotionChartTitle"), 2, false), g0(tL_broadcastStats.story_interactions_graph, wi6.M0(2131744137, "StoryInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.story_reactions_by_emotion_graph, wi6.M0(2131743982, "StoryReactionsByEmotionChartTitle"), 2, false)};
            bdb bdbVar = bdbVarArr[2];
            if (bdbVar != null) {
                bdbVar.n = true;
            }
            ?? obj = new Object();
            yja a = kdb.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = wi6.M0(2131745970, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.e;
            obj.r = ((Boolean) a.c).booleanValue();
            obj.s = ((Boolean) a.d).booleanValue();
            yja a2 = kdb.a(tL_broadcastStats.reactions_per_story);
            obj.t = wi6.M0(2131745969, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.e;
            obj.w = ((Boolean) a2.c).booleanValue();
            obj.x = ((Boolean) a2.d).booleanValue();
            yja a3 = kdb.a(tL_broadcastStats.views_per_story);
            obj.y = wi6.M0(2131743001, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.e;
            obj.B = ((Boolean) a3.c).booleanValue();
            obj.C = ((Boolean) a3.d).booleanValue();
            yja a4 = kdb.a(tL_broadcastStats.shares_per_story);
            obj.D = wi6.M0(2131744981, "SharesPerStory");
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
            obj.a = wi6.M0(2131750561, "FollowersChartTitle");
            obj.b = bm.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 != 0 && abs5 != 0.0f) {
                int i3 = (int) abs5;
                if (abs5 == i3) {
                    Locale locale = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str14 = "";
                    } else {
                        str14 = str2;
                    }
                    obj.c = (str14 + bm.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str13 = "";
                    } else {
                        str13 = str2;
                    }
                    obj.c = String.format(locale2, "%s (%.1f%s)", str13 + bm.p0(i2, 0), Float.valueOf(abs5), "%");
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
            obj.i = wi6.M0(2131744982, "SharesPerPost");
            obj.j = bm.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 != 0 && abs6 != 0.0f) {
                int i5 = (int) abs6;
                if (abs6 == i5) {
                    Locale locale3 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str12 = "";
                    } else {
                        str12 = str2;
                    }
                    obj.k = (str12 + bm.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    Locale locale4 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str11 = "";
                    } else {
                        str11 = str2;
                    }
                    obj.k = String.format(locale4, "%s (%.1f%s)", str11 + bm.p0(i4, 0), Float.valueOf(abs6), "%");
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
            obj.e = wi6.M0(2131743002, "ViewsPerPost");
            obj.f = bm.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 != 0 && abs7 != 0.0f) {
                int i7 = (int) abs7;
                if (abs7 == i7) {
                    Locale locale5 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str10 = "";
                    } else {
                        str10 = str2;
                    }
                    obj.g = (str10 + bm.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    Locale locale6 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str9 = "";
                    } else {
                        str9 = str2;
                    }
                    obj.g = String.format(locale6, "%s (%.1f%s)", str9 + bm.p0(i6, 0), Float.valueOf(abs7), "%");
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
            obj.m = wi6.M0(2131751099, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = xr1.q(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            pdbVar = this;
            pdbVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            pdbVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            pdbVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = pdbVar.v0;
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
                    pdbVar.t0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    pdbVar.x0.add(obj2);
                    pdbVar.u0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            bm.g3(new icb(pdbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((mdb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                en7 messagesStorage = pdbVar.getMessagesStorage();
                int i14 = pdbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new pl7(messagesStorage, s5c.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -pdbVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            bm.g3(new Runnable(pdbVar) {
                public final pdb b;

                {
                    this.b = pdbVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    bdb[] bdbVarArr2 = bdbVarArr;
                    pdb pdbVar2 = this.b;
                    pdbVar2.getClass();
                    switch (b2) {
                        case 0:
                            pdbVar2.r = bdbVarArr2[0];
                            pdbVar2.h = bdbVarArr2[1];
                            pdbVar2.e = bdbVarArr2[2];
                            pdbVar2.n = bdbVarArr2[3];
                            pdbVar2.d = bdbVarArr2[4];
                            pdbVar2.s = bdbVarArr2[5];
                            pdbVar2.w = bdbVarArr2[6];
                            pdbVar2.x = bdbVarArr2[7];
                            pdbVar2.y = bdbVarArr2[8];
                            pdbVar2.E = bdbVarArr2[9];
                            pdbVar2.F = bdbVarArr2[10];
                            pdbVar2.G = bdbVarArr2[11];
                            pdbVar2.h0(bdbVarArr2);
                            return;
                        default:
                            pdbVar2.d = bdbVarArr2[0];
                            pdbVar2.I = bdbVarArr2[1];
                            pdbVar2.J = bdbVarArr2[2];
                            pdbVar2.K = bdbVarArr2[3];
                            pdbVar2.L = bdbVarArr2[4];
                            pdbVar2.M = bdbVarArr2[5];
                            pdbVar2.e = bdbVarArr2[6];
                            pdbVar2.N = bdbVarArr2[7];
                            pdbVar2.h0(bdbVarArr2);
                            return;
                    }
                }
            });
        } else {
            pdbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            bdb g0 = g0(tL_megagroupStats.growth_graph, wi6.M0(2131749047, "GrowthChartTitle"), r10, r10);
            bdb g02 = g0(tL_megagroupStats.members_graph, wi6.M0(2131749099, "GroupMembersChartTitle"), r10, r10);
            bdb g03 = g0(tL_megagroupStats.new_members_by_source_graph, wi6.M0(2131747933, "NewMembersBySourceChartTitle"), 2, r10);
            bdb g04 = g0(tL_megagroupStats.languages_graph, wi6.M0(2131748287, "MembersLanguageChartTitle"), 4, true);
            bdb g05 = g0(tL_megagroupStats.messages_graph, wi6.M0(2131748124, "MessagesChartTitle"), 2, r10);
            bdb g06 = g0(tL_megagroupStats.actions_graph, wi6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            bdb g07 = g0(tL_megagroupStats.top_hours_graph, wi6.M0(2131743509, str), r10, r10);
            bdb g08 = g0(tL_megagroupStats.weekdays_graph, wi6.M0(2131743510, "TopDaysOfWeekChartTitle"), 4, r10);
            final bdb[] bdbVarArr2 = new bdb[8];
            bdbVarArr2[r10] = g0;
            bdbVarArr2[1] = g02;
            bdbVarArr2[2] = g03;
            bdbVarArr2[3] = g04;
            bdbVarArr2[4] = g05;
            bdbVarArr2[5] = g06;
            bdbVarArr2[6] = g07;
            bdbVarArr2[7] = g08;
            bdb bdbVar2 = bdbVarArr2[6];
            if (bdbVar2 != null) {
                bdbVar2.n = true;
            }
            bdb bdbVar3 = bdbVarArr2[7];
            if (bdbVar3 != null) {
                bdbVar3.o = true;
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
            obj3.a = wi6.M0(2131748286, "MembersOverviewTitle");
            obj3.b = bm.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 != 0 && abs != 0.0f) {
                int i16 = (int) abs;
                if (abs == i16) {
                    Locale locale8 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str7 = "";
                    } else {
                        str7 = str2;
                    }
                    obj3.c = (str7 + bm.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    Locale locale9 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    obj3.c = String.format(locale9, "%s (%.1f%s)", str6 + bm.p0(i15, 0), Float.valueOf(abs), "%");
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
            obj3.i = wi6.M0(2131743006, "ViewingMembers");
            obj3.j = bm.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 != 0 && abs2 != 0.0f) {
                Locale locale10 = Locale.ENGLISH;
                if (i17 <= 0) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                obj3.k = str5 + bm.p0(i17, 0);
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
            obj3.m = wi6.M0(2131746661, "PostingMembers");
            obj3.n = bm.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 != 0 && abs3 != 0.0f) {
                Locale locale11 = Locale.ENGLISH;
                if (i18 <= 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                obj3.o = str4 + bm.p0(i18, 0);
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
            obj3.e = wi6.M0(2131748115, "MessagesOverview");
            obj3.f = bm.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 != 0 && abs4 != 0.0f) {
                Locale locale12 = Locale.ENGLISH;
                if (i19 <= 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                obj3.g = str3 + bm.p0(i19, 0);
            } else {
                obj3.g = "";
            }
            if (i19 >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            obj3.h = z4;
            pdbVar.H = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            pdbVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            pdbVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = pdbVar.O;
                    arrayList2 = pdbVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = idb.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(wi6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(wi6.a0("CharactersPerMessage", null, 2131752210, wi6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
                    obj5.a = idb.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(wi6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(wi6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(wi6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    pdbVar.R.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = idb.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = wi6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    pdbVar.Q.add(obj6);
                }
            }
            bm.g3(new Runnable(pdbVar) {
                public final pdb b;

                {
                    this.b = pdbVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    bdb[] bdbVarArr22 = bdbVarArr2;
                    pdb pdbVar2 = this.b;
                    pdbVar2.getClass();
                    switch (b2) {
                        case 0:
                            pdbVar2.r = bdbVarArr22[0];
                            pdbVar2.h = bdbVarArr22[1];
                            pdbVar2.e = bdbVarArr22[2];
                            pdbVar2.n = bdbVarArr22[3];
                            pdbVar2.d = bdbVarArr22[4];
                            pdbVar2.s = bdbVarArr22[5];
                            pdbVar2.w = bdbVarArr22[6];
                            pdbVar2.x = bdbVarArr22[7];
                            pdbVar2.y = bdbVarArr22[8];
                            pdbVar2.E = bdbVarArr22[9];
                            pdbVar2.F = bdbVarArr22[10];
                            pdbVar2.G = bdbVarArr22[11];
                            pdbVar2.h0(bdbVarArr22);
                            return;
                        default:
                            pdbVar2.d = bdbVarArr22[0];
                            pdbVar2.I = bdbVarArr22[1];
                            pdbVar2.J = bdbVarArr22[2];
                            pdbVar2.K = bdbVarArr22[3];
                            pdbVar2.L = bdbVarArr22[4];
                            pdbVar2.M = bdbVarArr22[5];
                            pdbVar2.e = bdbVarArr22[6];
                            pdbVar2.N = bdbVarArr22[7];
                            pdbVar2.h0(bdbVarArr22);
                            return;
                    }
                }
            });
        }
    }

    public final void k0() {
        TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
        tLMethod_channels_getMessages.id = new ArrayList<>();
        ArrayList arrayList = this.v0;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = this.t0.get(this.s0); i2 < size; i2++) {
            if (((mdb) arrayList.get(i2)).b == null) {
                tLMethod_channels_getMessages.id.add(pk7.j1(((mdb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tLMethod_channels_getMessages.channel = pk7.u1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tLMethod_channels_getMessages, new hcb(this, (byte) 0));
    }

    public final void l0() {
        TLMethod_stats_getBroadcastStats tLMethod_stats_getBroadcastStats;
        if (this.o0) {
            return;
        }
        boolean z = this.c0;
        long j = this.b;
        if (z) {
            TLMethod_stats_getMegagroupStats tLMethod_stats_getMegagroupStats = new TLMethod_stats_getMegagroupStats();
            tLMethod_stats_getMegagroupStats.channel = pk7.u1(this.currentAccount).h1(j);
            tLMethod_stats_getBroadcastStats = tLMethod_stats_getMegagroupStats;
        } else {
            TLMethod_stats_getBroadcastStats tLMethod_stats_getBroadcastStats2 = new TLMethod_stats_getBroadcastStats();
            tLMethod_stats_getBroadcastStats2.channel = pk7.u1(this.currentAccount).h1(j);
            tLMethod_stats_getBroadcastStats = tLMethod_stats_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_stats_getBroadcastStats, new hcb(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            mdb mdbVar = (mdb) obj;
            fc7 f = this.D0.f(mdbVar.b());
            if (f != null) {
                mdbVar.b = f;
                arrayList.add(mdbVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    @Override
    public final boolean onFragmentCreate() {
        xcd xcdVar = this.G0;
        if (xcdVar != null) {
            xcdVar.a();
            this.G0 = null;
        }
        xw7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        xcd xcdVar2 = new xcd(notificationCenter, this);
        xcdVar2.b(xw7.C);
        xcdVar2.b(xw7.V);
        xcdVar2.b(xw7.Y2);
        xcdVar2.b(xw7.F5);
        this.G0 = xcdVar2;
        yhb Q1 = getMessagesController().Q1();
        long j = this.b;
        rhb z = Q1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            l0();
        } else {
            pk7.u1(this.currentAccount).g3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        xcd xcdVar = this.G0;
        if (xcdVar != null) {
            xcdVar.a();
            this.G0 = null;
        }
        de[] deVarArr = this.h0;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
            deVarArr[0] = null;
        }
        rhb rhbVar = this.D0;
        if (rhbVar != null) {
            rhbVar.z(this.E0);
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
            z92 z92Var = this.S;
            if (z92Var != null) {
                z92Var.i(p0c.v0(null, p0c.xj, false), p0c.v0(null, p0c.yj, false));
            }
            t0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0(View view) {
        if (view instanceof adb) {
            return;
        }
        if ((view instanceof aoa) && !this.T.h1()) {
            Drawable background = view.getBackground();
            if (background instanceof jp2) {
                jp2 jp2Var = (jp2) background;
                if ((jp2Var.a instanceof ColorDrawable) && jp2Var.b != null) {
                    int v0 = p0c.v0(null, p0c.V6, false);
                    if (this.H0 == null || this.I0 != v0) {
                        this.I0 = v0;
                        this.H0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) jp2Var.a).setColor(p0c.v0(null, p0c.U6, false));
                    jp2Var.b.setColorFilter(this.H0);
                    view.invalidate();
                    return;
                }
            }
            jp2 jp2Var2 = new jp2(new ColorDrawable(p0c.v0(null, p0c.U6, false)), p0c.X0(org.telegram.messenger.a.b, 2131231237, p0c.V6), 0, 0);
            jp2Var2.x = true;
            view.setBackground(jp2Var2);
        } else if (view instanceof zl1) {
            ((zl1) view).a();
        }
    }

    public final void q0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            b65[] b65VarArr = this.r0;
            if (i2 < b65VarArr.length) {
                b65 b65Var = b65VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                b65Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void r0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            b65 b65Var = this.r0[i];
            b65Var.K = max;
            b65Var.J = z;
            b65Var.invalidate();
        }
        this.p0.invalidate();
    }

    public final void s0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$CC.comparingLong(new zh((byte) 4))));
    }

    public final void t0() {
        pcb pcbVar;
        pcb pcbVar2;
        pcb pcbVar3;
        pcb pcbVar4;
        pcb pcbVar5 = this.T;
        if (pcbVar5 != null) {
            int childCount = pcbVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                pcbVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                p0(pcbVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = pcbVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                pcbVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                p0(pcbVar2.Z(i3));
                i3++;
            }
            int cachedChildCount = pcbVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                pcbVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                p0(pcbVar3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = pcbVar3.getAttachedScrapChildCount();
            while (true) {
                pcbVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                p0(pcbVar4.R(i));
                i++;
            }
            pcbVar4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.a0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pdb.u0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
