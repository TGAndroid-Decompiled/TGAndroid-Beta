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
public final class tbb extends e implements ov7 {
    public boolean A0;
    public boolean B0;
    public gbb C0;
    public vfb D0;
    public fbb E;
    public int E0;
    public fbb F;
    public final bua F0;
    public fbb G;
    public q9d G0;
    public pbb H;
    public PorterDuffColorFilter H0;
    public fbb I;
    public int I0;
    public fbb J;
    public fbb K;
    public fbb L;
    public fbb M;
    public fbb N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public aa2 S;
    public tab T;
    public ob6 U;
    public final ir V;
    public hb9 W;
    public yab X;
    public uab Y;
    public sbb Z;
    public TLRPC.ChatFull a;
    public wg0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public fbb d;
    public final boolean d0;
    public fbb e;
    public final boolean e0;
    public obb f;
    public long f0;
    public long g0;
    public fbb h;
    public final de[] h0;
    public rab i0;
    public fi1 j0;
    public vk1 k0;
    public View l0;
    public FrameLayout m0;
    public fbb n;
    public on0 n0;
    public final boolean o0;
    public bq6 p0;
    public FrameLayout q0;
    public fbb r;
    public q55[] r0;
    public fbb s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public fbb w;
    public final ArrayList w0;
    public fbb x;
    public final ArrayList x0;
    public fbb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public tbb(Bundle bundle) {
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
        this.F0 = new bua(this, (byte) 2);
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
        TLRPC.ChatFull N0 = mj7.s1(glc.t0).N0(chat.id);
        if (N0 != null && (N0.can_view_stats || N0.can_view_stars_revenue)) {
            return new tbb(bundle);
        }
        return new up0(-chat.id);
    }

    public static am1 g0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new am1(jSONObject);
        }
        if (i == 1) {
            return new am1(jSONObject);
        }
        if (i == 2) {
            ?? am1Var = new am1(jSONObject);
            int length = ((zl1) am1Var.d.get(0)).a.length;
            int size = am1Var.d.size();
            am1Var.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = am1Var.l;
                if (i2 < length) {
                    jArr[i2] = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        long[] jArr2 = am1Var.l;
                        jArr2[i2] = jArr2[i2] + ((zl1) am1Var.d.get(i3)).a[i2];
                    }
                    i2++;
                } else {
                    am1Var.m = new yt4(jArr);
                    return am1Var;
                }
            }
        } else if (i == 4) {
            ?? am1Var2 = new am1(jSONObject);
            if (z) {
                long[] jArr3 = new long[am1Var2.d.size()];
                int[] iArr = new int[am1Var2.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < am1Var2.d.size(); i4++) {
                    int length2 = am1Var2.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((zl1) am1Var2.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < am1Var2.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > am1Var2.a.length / 2.0f) {
                        arrayList.add((zl1) am1Var2.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    am1Var2.d.remove((zl1) obj);
                }
            }
            int length3 = ((zl1) am1Var2.d.get(0)).a.length;
            int size3 = am1Var2.d.size();
            am1Var2.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = am1Var2.l;
                if (i8 < length3) {
                    jArr4[i8] = 0;
                    for (int i9 = 0; i9 < size3; i9++) {
                        long[] jArr5 = am1Var2.l;
                        jArr5[i8] = jArr5[i8] + ((zl1) am1Var2.d.get(i9)).a[i8];
                    }
                    i8++;
                } else {
                    new yt4(jArr4);
                    return am1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static fbb h0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        fbb fbbVar = new fbb(str, i);
        fbbVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                am1 g0 = g0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                fbbVar.d = g0;
                if (g0 != null) {
                    g0.h = statsGraph.rate;
                }
                fbbVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (g0 == null || (jArr2 = g0.a) == null || jArr2.length < 2) {
                    fbbVar.l = true;
                }
                if (i == 4 && g0 != null && (jArr = g0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    fbbVar.e = new a0b(g0, j);
                    fbbVar.c = j;
                    return fbbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            fbbVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return fbbVar;
    }

    public static void o0(fbb fbbVar, ArrayList arrayList, hzb hzbVar) {
        am1 am1Var;
        int i;
        if (fbbVar != null && (am1Var = fbbVar.d) != null) {
            ArrayList arrayList2 = am1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                zl1 zl1Var = (zl1) obj;
                int i3 = zl1Var.g;
                if (i3 >= 0) {
                    if (!eyb.d1(i3)) {
                        int i4 = zl1Var.g;
                        if (eyb.I == eyb.J) {
                            i = zl1Var.i;
                        } else {
                            i = zl1Var.h;
                        }
                        eyb.y1(i4, i, false);
                        eyb.Zl[zl1Var.g] = zl1Var.h;
                    }
                    arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, zl1Var.g));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.j7));
        hashSet.add(Integer.valueOf(eyb.p6));
        hashSet.add(Integer.valueOf(eyb.o6));
        hashSet.add(Integer.valueOf(eyb.g6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.ak));
        hashSet.add(Integer.valueOf(eyb.r6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.b5));
        hashSet.add(Integer.valueOf(eyb.Mj));
        hashSet.add(Integer.valueOf(eyb.Lj));
        hashSet.add(Integer.valueOf(eyb.Kj));
        hashSet.add(Integer.valueOf(eyb.Jj));
        hashSet.add(Integer.valueOf(eyb.Ij));
        hashSet.add(Integer.valueOf(eyb.Hj));
        hashSet.add(Integer.valueOf(eyb.d5));
        hashSet.add(Integer.valueOf(eyb.u6));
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
        tbb tbbVar = this;
        tbbVar.setHasOwnBackground(true);
        tbbVar.a0 = new wg0((ayb) null);
        mj7 s1 = mj7.s1(tbbVar.currentAccount);
        long j = tbbVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = mj7.s1(tbbVar.currentAccount).N0(j);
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
            arrayList.add(q55.c(context, tbbVar.resourceProvider, p55.K, 2131744452));
        }
        arrayList.add(q55.c(context, tbbVar.resourceProvider, p55.Q, 2131753150));
        if (z2) {
            arrayList.add(q55.c(context, tbbVar.resourceProvider, p55.R, 2131748118));
        }
        tbbVar.r0 = (q55[]) arrayList.toArray(new q55[0]);
        bq6 bq6Var = new bq6(context, tbbVar.resourceProvider);
        tbbVar.p0 = bq6Var;
        bq6Var.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        tbbVar.p0.setMaxWidth(bm.M(344.0f));
        tbbVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        tbbVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new f20((byte) 1));
        tbbVar.q0.addView(tbbVar.p0, j3f.e(-1, 72, 81));
        tbbVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            q55[] q55VarArr = tbbVar.r0;
            if (i3 >= q55VarArr.length) {
                break;
            }
            q55 q55Var = q55VarArr[i3];
            q55Var.setOnClickListener(new w0(tbbVar, i3, (byte) 28));
            tbbVar.p0.addView(tbbVar.r0[i3]);
            tbbVar.p0.j(q55Var, true, false);
            i3++;
        }
        tbbVar.i0 = new rab(tbbVar, tbbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            fi1 fi1Var = new fi1(tbbVar, -j, tbbVar.getResourceProvider());
            tbbVar.j0 = fi1Var;
            fi1Var.G.setCaptureSectionsDecoratorAllowed(true);
            tbbVar.glassEngine.b(tbbVar.j0.G);
        }
        if (z2) {
            Activity parentActivity = tbbVar.getParentActivity();
            int i4 = tbbVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            ayb resourceProvider = tbbVar.getResourceProvider();
            m45 m45Var = tbbVar.glassEngine;
            if (bf2.V(M0) && N0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            vk1 vk1Var = new vk1(parentActivity, tbbVar, i4, j2, resourceProvider, m45Var, z4, N0.can_view_stars_revenue);
            tbbVar = tbbVar;
            tbbVar.k0 = vk1Var;
            vk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        tbbVar.i0.setAdapter(new sab(tbbVar, z5, R, z2, frameLayout4));
        boolean z6 = tbbVar.o0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        tbbVar.c = z3;
        if (z3) {
            if (tbbVar.d0) {
                tbbVar.i0.setPosition(z5 ? 1 : 0);
            } else if (tbbVar.e0) {
                rab rabVar = tbbVar.i0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                rabVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        tbbVar.q0(tbbVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(tbbVar.getParentActivity());
        frameLayout5.addView(tbbVar.i0, j3f.g());
        View view = new View(context);
        tbbVar.l0 = view;
        frameLayout5.addView(view, j3f.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        tbbVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(tbbVar.m0, j3f.g());
        frameLayout5.addView(tbbVar.simpleActionBar);
        if (tbbVar.c) {
            tbbVar.setBulletinDelegate(new zz((byte) 13));
            tbbVar.q0.setBackground(tbbVar.getBaseSimpleGlass().d(tbbVar.q0));
            frameLayout5.addView(tbbVar.q0, j3f.e(i, -2, 80));
        }
        tbbVar.fragmentView = frameLayout5;
        tab tabVar = new tab(tbbVar, context);
        tbbVar.T = tabVar;
        tabVar.setCaptureSectionsDecoratorAllowed(true);
        tbbVar.T.setSections(true);
        tbbVar.T.setClipToPadding(false);
        tbbVar.glassEngine.b(tbbVar.T);
        tbbVar.T.y1();
        LinearLayout linearLayout = new LinearLayout(context);
        tbbVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        tbbVar.W = imageView;
        imageView.setAutoRepeat(true);
        tbbVar.W.f(2131624226, 120, 120, null);
        tbbVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i5 = eyb.xj;
        gzb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(ii6.M0(2131748495, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = eyb.yj;
        gzb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(ii6.M0(2131748494, null));
        textView2.setGravity(1);
        tbbVar.b0.addView(tbbVar.W, j3f.t(120, 120, 1, 0, 0, 0, 20));
        tbbVar.b0.addView(textView, j3f.t(-2, -2, 1, 0, 0, 0, 10));
        tbbVar.b0.addView(textView2, j3f.r(-2, -2, 1));
        frameLayout4.addView(tbbVar.b0, j3f.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        yab yabVar = tbbVar.X;
        if (yabVar == null) {
            yabVar = new yab(tbbVar);
            tbbVar.X = yabVar;
        }
        tbbVar.T.setAdapter(yabVar);
        ob6 ob6Var = new ob6();
        tbbVar.U = ob6Var;
        tbbVar.T.setLayoutManager(ob6Var);
        tbbVar.Y = new ve3();
        tbbVar.T.setItemAnimator(null);
        tbbVar.T.k(new o8b(tbbVar, (byte) 2));
        tbbVar.T.setOnItemClickListener(new hc9(tbbVar, (byte) 16));
        tbbVar.T.setOnItemLongClickListener(new qab(tbbVar));
        frameLayout4.addView(tbbVar.T);
        tbbVar.S = new aa2(context, null, false, null);
        TLRPC.Chat M02 = tbbVar.getMessagesController().M0(Long.valueOf(j));
        tbbVar.S.setChatAvatar(M02);
        tbbVar.simpleActionBar.setBackButtonDrawable(new pe0(false));
        cva cvaVar = tbbVar.simpleActionBar;
        if (M02 == null) {
            str = "";
        } else {
            str = M02.title;
        }
        cvaVar.setTitle(str);
        tbbVar.simpleActionBar.setActionBarMenuOnItemClick(new pw8(tbbVar, (byte) 16));
        tbbVar.S.i(eyb.v0(null, i5, false), eyb.v0(null, i6, false));
        boolean z7 = tbbVar.B0;
        bua buaVar = tbbVar.F0;
        if (z7) {
            tbbVar.b0.setAlpha(0.0f);
            bm.g3(buaVar, 500L);
            tbbVar.b0.setVisibility(0);
            tbbVar.T.setVisibility(8);
        } else {
            bm.r(buaVar);
            tbbVar.b0.setVisibility(8);
            tbbVar.T.setVisibility(0);
        }
        rm0 c = tbbVar.getBaseSimpleGlass().c.c(tbbVar.p0, s4e.g(tbbVar.resourceProvider), false);
        dt8.s(c, bm.M(28.0f), 7.666f);
        tbbVar.p0.setBackground(c);
        tbbVar.glassEngine.c(tbbVar.i0);
        oh0 baseSimpleGlass = tbbVar.getBaseSimpleGlass();
        rab rabVar2 = tbbVar.i0;
        cva cvaVar2 = tbbVar.simpleActionBar;
        ayb aybVar = tbbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = rabVar2;
        baseSimpleGlass.a.c(rabVar2);
        baseSimpleGlass.l(frameLayout5, cvaVar2, aybVar);
        tbbVar.n0 = new on0(0, new qab(tbbVar), f73.h, 380L, false);
        vk1 vk1Var2 = tbbVar.k0;
        if (vk1Var2 != null) {
            oh0 baseSimpleGlass2 = tbbVar.getBaseSimpleGlass();
            View view2 = vk1Var2.a1.e;
            rm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(s4e.l(vk1Var2.n0));
            c2.r(bm.M(9.66f));
            c2.s(bm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = tbbVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            bm.E2(transactionTabs);
            tbbVar.m0.addView(transactionTabs, layoutParams);
            tbbVar.k0.setTabsPinnedChangedListener(new y8b(tbbVar, (byte) 2));
            tbbVar.n0.a(tbbVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new nd(tbbVar, (byte) 9));
        tbbVar.getBaseSimpleGlass().p = new gk3(tbbVar, frameLayout5, new fe(frameLayout5, (byte) 2), (byte) 1);
        tbbVar.getBaseSimpleGlass().o = null;
        tbbVar.simpleActionBar.setBackground(null);
        tbbVar.l0.setBackground(tbbVar.getBaseSimpleGlass().b(tbbVar.l0));
        bm.E2(tbbVar.S.e);
        frameLayout5.addView(tbbVar.S.e, j3f.e(42, 42, 53));
        tbbVar.e0();
        tbbVar.fragmentView.setBackgroundColor(tbbVar.getThemedColor(eyb.U6));
        tbbVar.C0 = new gbb(tbbVar.X, tbbVar.U);
        return tbbVar.fragmentView;
    }

    public final void d0() {
        sbb sbbVar = this.Z;
        if (sbbVar != null) {
            sbbVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof ebb) {
                ((ebb) childAt).b.u0.d(false, true);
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
        if (i == sv7.C5) {
            if (((vfb) objArr[0]) == this.D0) {
                n0();
                s0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == sv7.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) ds1.p(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof fb2) {
                    ((ActionBarLayout) getParentLayout()).b0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) ds1.p(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) ds1.p(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).b0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof gw1) {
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
        } else if (i == sv7.C) {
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
                    bb7 bb7Var = (bb7) arrayList2.get(i4);
                    int i5 = this.t0.get(bb7Var.f1(), -1);
                    if (i5 >= 0 && ((qbb) arrayList.get(i5)).b() == bb7Var.f1()) {
                        if (bb7Var.Z) {
                            arrayList3.add((qbb) arrayList.get(i5));
                        } else {
                            ((qbb) arrayList.get(i5)).b = bb7Var;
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
                    qbb qbbVar = (qbb) arrayList.get(i3);
                    if (qbbVar.b == null) {
                        this.s0 = qbbVar.b();
                        break;
                    } else {
                        arrayList4.add(qbbVar);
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
        } else if (i == sv7.V) {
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
        bm.y3(this.S.e, 0, ((a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        tab tabVar = this.T;
        if (tabVar != null) {
            vw5 vw5Var = this.mSystemInsets;
            oh0.i(tabVar, vw5Var.b, vw5Var.d, currentActionBarHeight, i);
        }
        fi1 fi1Var = this.j0;
        if (fi1Var != null) {
            eg9 eg9Var = fi1Var.G;
            vw5 vw5Var2 = this.mSystemInsets;
            oh0.i(eg9Var, vw5Var2.b, vw5Var2.d, currentActionBarHeight, i);
        }
        vk1 vk1Var = this.k0;
        if (vk1Var != null) {
            vw5 vw5Var3 = this.mSystemInsets;
            int i2 = vw5Var3.b;
            int i3 = vw5Var3.d;
            vk1Var.U0 = i2;
            vk1Var.V0 = i3;
            vk1Var.W0 = i;
            int z = o40.z(48.0f, i2, -bm.M(8.0f));
            int z2 = o40.z(48.0f, i3, -bm.M(8.0f));
            yjc yjcVar = vk1Var.X0;
            bm.y3(yjcVar, 0, z, 0, z2);
            yjcVar.setPadding(yjcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - z, yjcVar.getPaddingRight(), (i3 + i) - z2);
            vk1Var.A(-z, -z2);
            vk1Var.C();
            vk1Var.requestLayout();
            vk1Var.invalidate();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        fbb fbbVar;
        fbb fbbVar2;
        b20 b20Var = new b20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new izb(this.T, 0, new Class[]{cm1.class}, new String[]{"textView"}, (Drawable[]) null, (hzb) null, eyb.d5));
        if (this.c0) {
            while (i < 6) {
                if (i == 0) {
                    fbbVar2 = this.d;
                } else if (i == 1) {
                    fbbVar2 = this.I;
                } else if (i == 2) {
                    fbbVar2 = this.J;
                } else if (i == 3) {
                    fbbVar2 = this.K;
                } else if (i == 4) {
                    fbbVar2 = this.L;
                } else {
                    fbbVar2 = this.M;
                }
                o0(fbbVar2, arrayList, b20Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    fbbVar = this.d;
                } else if (i == 1) {
                    fbbVar = this.h;
                } else if (i == 2) {
                    fbbVar = this.n;
                } else if (i == 3) {
                    fbbVar = this.r;
                } else if (i == 4) {
                    fbbVar = this.s;
                } else if (i == 5) {
                    fbbVar = this.w;
                } else if (i == 6) {
                    fbbVar = this.y;
                } else if (i == 7) {
                    fbbVar = this.e;
                } else if (i == 8) {
                    fbbVar = this.x;
                } else if (i == 9) {
                    fbbVar = this.E;
                } else if (i == 10) {
                    fbbVar = this.F;
                } else {
                    fbbVar = this.G;
                }
                o0(fbbVar, arrayList, b20Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void i0(fbb[] fbbVarArr) {
        yab yabVar = this.X;
        if (yabVar != null) {
            yabVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            bm.r(this.F0);
            this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new a19(this, (byte) 29));
            this.T.setVisibility(0);
            this.T.setAlpha(0.0f);
            this.T.animate().alpha(1.0f).setDuration(230L).start();
            for (fbb fbbVar : fbbVarArr) {
                if (fbbVar != null && fbbVar.d == null && fbbVar.f != null) {
                    fbbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new eq1(this, fbbVar, (byte) 1));
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hp2.h(eyb.v0(null, eyb.X5, false)) <= 0.699999988079071d) {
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
        rab rabVar;
        if (motionEvent != null && this.k0 != null && (rabVar = this.i0) != null) {
            View currentView = rabVar.getCurrentView();
            vk1 vk1Var = this.k0;
            if (currentView == vk1Var && vk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        rab rabVar2 = this.i0;
        if (rabVar2 != null && (rabVar2.b != 0 || rabVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new bb7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().n1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        bm.f3(new nab(this, arrayList, (byte) 1));
    }

    public final void k0(TLObject tLObject) {
        final tbb tbbVar;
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
            final fbb[] fbbVarArr = {h0(tL_broadcastStats.iv_interactions_graph, ii6.M0(2131748994, "IVInteractionsChartTitle"), 1, false), h0(tL_broadcastStats.followers_graph, ii6.M0(2131750564, "FollowersChartTitle"), 0, false), h0(tL_broadcastStats.top_hours_graph, ii6.M0(2131743590, "TopHoursChartTitle"), 0, false), h0(tL_broadcastStats.interactions_graph, ii6.M0(2131743085, "ViewsAndSharesChartTitle"), 1, false), h0(tL_broadcastStats.growth_graph, ii6.M0(2131749096, "GrowthChartTitle"), 0, false), h0(tL_broadcastStats.views_by_source_graph, ii6.M0(2131743084, "ViewsBySourceChartTitle"), 2, false), h0(tL_broadcastStats.new_followers_by_source_graph, ii6.M0(2131747985, "NewFollowersBySourceChartTitle"), 2, false), h0(tL_broadcastStats.languages_graph, ii6.M0(2131748759, "LanguagesChartTitle"), 4, true), h0(tL_broadcastStats.mute_graph, ii6.M0(2131747562, "NotificationsChartTitle"), 0, false), h0(tL_broadcastStats.reactions_by_emotion_graph, ii6.M0(2131746027, "ReactionsByEmotionChartTitle"), 2, false), h0(tL_broadcastStats.story_interactions_graph, ii6.M0(2131744216, "StoryInteractionsChartTitle"), 1, false), h0(tL_broadcastStats.story_reactions_by_emotion_graph, ii6.M0(2131744061, "StoryReactionsByEmotionChartTitle"), 2, false)};
            fbb fbbVar = fbbVarArr[2];
            if (fbbVar != null) {
                fbbVar.n = true;
            }
            ?? obj = new Object();
            aia a = obb.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = ii6.M0(2131746020, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.e;
            obj.r = ((Boolean) a.c).booleanValue();
            obj.s = ((Boolean) a.d).booleanValue();
            aia a2 = obb.a(tL_broadcastStats.reactions_per_story);
            obj.t = ii6.M0(2131746019, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.e;
            obj.w = ((Boolean) a2.c).booleanValue();
            obj.x = ((Boolean) a2.d).booleanValue();
            aia a3 = obb.a(tL_broadcastStats.views_per_story);
            obj.y = ii6.M0(2131743082, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.e;
            obj.B = ((Boolean) a3.c).booleanValue();
            obj.C = ((Boolean) a3.d).booleanValue();
            aia a4 = obb.a(tL_broadcastStats.shares_per_story);
            obj.D = ii6.M0(2131745031, "SharesPerStory");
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
            obj.a = ii6.M0(2131750564, "FollowersChartTitle");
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
            obj.i = ii6.M0(2131745032, "SharesPerPost");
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
            obj.e = ii6.M0(2131743083, "ViewsPerPost");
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
            obj.m = ii6.M0(2131751102, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = ds1.q(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            tbbVar = this;
            tbbVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            tbbVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            tbbVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = tbbVar.v0;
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
                    tbbVar.t0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    tbbVar.x0.add(obj2);
                    tbbVar.u0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            bm.f3(new nab(tbbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((qbb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                am7 messagesStorage = tbbVar.getMessagesStorage();
                int i14 = tbbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new mk7(messagesStorage, a3c.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -tbbVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            bm.f3(new Runnable(tbbVar) {
                public final tbb b;

                {
                    this.b = tbbVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    fbb[] fbbVarArr2 = fbbVarArr;
                    tbb tbbVar2 = this.b;
                    tbbVar2.getClass();
                    switch (b2) {
                        case 0:
                            tbbVar2.r = fbbVarArr2[0];
                            tbbVar2.h = fbbVarArr2[1];
                            tbbVar2.e = fbbVarArr2[2];
                            tbbVar2.n = fbbVarArr2[3];
                            tbbVar2.d = fbbVarArr2[4];
                            tbbVar2.s = fbbVarArr2[5];
                            tbbVar2.w = fbbVarArr2[6];
                            tbbVar2.x = fbbVarArr2[7];
                            tbbVar2.y = fbbVarArr2[8];
                            tbbVar2.E = fbbVarArr2[9];
                            tbbVar2.F = fbbVarArr2[10];
                            tbbVar2.G = fbbVarArr2[11];
                            tbbVar2.i0(fbbVarArr2);
                            return;
                        default:
                            tbbVar2.d = fbbVarArr2[0];
                            tbbVar2.I = fbbVarArr2[1];
                            tbbVar2.J = fbbVarArr2[2];
                            tbbVar2.K = fbbVarArr2[3];
                            tbbVar2.L = fbbVarArr2[4];
                            tbbVar2.M = fbbVarArr2[5];
                            tbbVar2.e = fbbVarArr2[6];
                            tbbVar2.N = fbbVarArr2[7];
                            tbbVar2.i0(fbbVarArr2);
                            return;
                    }
                }
            });
        } else {
            tbbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            fbb h0 = h0(tL_megagroupStats.growth_graph, ii6.M0(2131749096, "GrowthChartTitle"), r10, r10);
            fbb h02 = h0(tL_megagroupStats.members_graph, ii6.M0(2131749148, "GroupMembersChartTitle"), r10, r10);
            fbb h03 = h0(tL_megagroupStats.new_members_by_source_graph, ii6.M0(2131747982, "NewMembersBySourceChartTitle"), 2, r10);
            fbb h04 = h0(tL_megagroupStats.languages_graph, ii6.M0(2131748336, "MembersLanguageChartTitle"), 4, true);
            fbb h05 = h0(tL_megagroupStats.messages_graph, ii6.M0(2131748173, "MessagesChartTitle"), 2, r10);
            fbb h06 = h0(tL_megagroupStats.actions_graph, ii6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            fbb h07 = h0(tL_megagroupStats.top_hours_graph, ii6.M0(2131743590, str), r10, r10);
            fbb h08 = h0(tL_megagroupStats.weekdays_graph, ii6.M0(2131743591, "TopDaysOfWeekChartTitle"), 4, r10);
            final fbb[] fbbVarArr2 = new fbb[8];
            fbbVarArr2[r10] = h0;
            fbbVarArr2[1] = h02;
            fbbVarArr2[2] = h03;
            fbbVarArr2[3] = h04;
            fbbVarArr2[4] = h05;
            fbbVarArr2[5] = h06;
            fbbVarArr2[6] = h07;
            fbbVarArr2[7] = h08;
            fbb fbbVar2 = fbbVarArr2[6];
            if (fbbVar2 != null) {
                fbbVar2.n = true;
            }
            fbb fbbVar3 = fbbVarArr2[7];
            if (fbbVar3 != null) {
                fbbVar3.o = true;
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
            obj3.a = ii6.M0(2131748335, "MembersOverviewTitle");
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
            obj3.i = ii6.M0(2131743087, "ViewingMembers");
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
            obj3.m = ii6.M0(2131746711, "PostingMembers");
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
            obj3.e = ii6.M0(2131748164, "MessagesOverview");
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
            tbbVar.H = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            tbbVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            tbbVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = tbbVar.O;
                    arrayList2 = tbbVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = mbb.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(ii6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(ii6.a0("CharactersPerMessage", null, 2131752213, ii6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
                    obj5.a = mbb.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(ii6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(ii6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(ii6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    tbbVar.R.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = mbb.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = ii6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    tbbVar.Q.add(obj6);
                }
            }
            bm.f3(new Runnable(tbbVar) {
                public final tbb b;

                {
                    this.b = tbbVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    fbb[] fbbVarArr22 = fbbVarArr2;
                    tbb tbbVar2 = this.b;
                    tbbVar2.getClass();
                    switch (b2) {
                        case 0:
                            tbbVar2.r = fbbVarArr22[0];
                            tbbVar2.h = fbbVarArr22[1];
                            tbbVar2.e = fbbVarArr22[2];
                            tbbVar2.n = fbbVarArr22[3];
                            tbbVar2.d = fbbVarArr22[4];
                            tbbVar2.s = fbbVarArr22[5];
                            tbbVar2.w = fbbVarArr22[6];
                            tbbVar2.x = fbbVarArr22[7];
                            tbbVar2.y = fbbVarArr22[8];
                            tbbVar2.E = fbbVarArr22[9];
                            tbbVar2.F = fbbVarArr22[10];
                            tbbVar2.G = fbbVarArr22[11];
                            tbbVar2.i0(fbbVarArr22);
                            return;
                        default:
                            tbbVar2.d = fbbVarArr22[0];
                            tbbVar2.I = fbbVarArr22[1];
                            tbbVar2.J = fbbVarArr22[2];
                            tbbVar2.K = fbbVarArr22[3];
                            tbbVar2.L = fbbVarArr22[4];
                            tbbVar2.M = fbbVarArr22[5];
                            tbbVar2.e = fbbVarArr22[6];
                            tbbVar2.N = fbbVarArr22[7];
                            tbbVar2.i0(fbbVarArr22);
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
            if (((qbb) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((qbb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = mj7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new mab(this, (byte) 0));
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
            tL_getMegagroupStats.channel = mj7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = mj7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new mab(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            qbb qbbVar = (qbb) obj;
            bb7 f = this.D0.f(qbbVar.b());
            if (f != null) {
                qbbVar.b = f;
                arrayList.add(qbbVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    @Override
    public final boolean onFragmentCreate() {
        q9d q9dVar = this.G0;
        if (q9dVar != null) {
            q9dVar.a();
            this.G0 = null;
        }
        sv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        q9d q9dVar2 = new q9d(notificationCenter, this);
        q9dVar2.b(sv7.C);
        q9dVar2.b(sv7.V);
        q9dVar2.b(sv7.Y2);
        q9dVar2.b(sv7.C5);
        this.G0 = q9dVar2;
        cgb O1 = getMessagesController().O1();
        long j = this.b;
        vfb z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            m0();
        } else {
            mj7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        q9d q9dVar = this.G0;
        if (q9dVar != null) {
            q9dVar.a();
            this.G0 = null;
        }
        de[] deVarArr = this.h0;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
            deVarArr[0] = null;
        }
        vfb vfbVar = this.D0;
        if (vfbVar != null) {
            vfbVar.z(this.E0);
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
                aa2Var.i(eyb.v0(null, eyb.xj, false), eyb.v0(null, eyb.yj, false));
            }
            t0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void p0(View view) {
        if (view instanceof ebb) {
            return;
        }
        if ((view instanceof ama) && !this.T.g1()) {
            Drawable background = view.getBackground();
            if (background instanceof lp2) {
                lp2 lp2Var = (lp2) background;
                if ((lp2Var.a instanceof ColorDrawable) && lp2Var.b != null) {
                    int v0 = eyb.v0(null, eyb.V6, false);
                    if (this.H0 == null || this.I0 != v0) {
                        this.I0 = v0;
                        this.H0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) lp2Var.a).setColor(eyb.v0(null, eyb.U6, false));
                    lp2Var.b.setColorFilter(this.H0);
                    view.invalidate();
                    return;
                }
            }
            lp2 lp2Var2 = new lp2(new ColorDrawable(eyb.v0(null, eyb.U6, false)), eyb.W0(org.telegram.messenger.a.b, 2131231235, eyb.V6), 0, 0);
            lp2Var2.x = true;
            view.setBackground(lp2Var2);
        } else if (view instanceof cm1) {
            ((cm1) view).a();
        }
    }

    public final void q0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            q55[] q55VarArr = this.r0;
            if (i2 < q55VarArr.length) {
                q55 q55Var = q55VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q55Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void r0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            q55 q55Var = this.r0[i];
            q55Var.K = max;
            q55Var.J = z;
            q55Var.invalidate();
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
        tab tabVar;
        tab tabVar2;
        tab tabVar3;
        tab tabVar4;
        tab tabVar5 = this.T;
        if (tabVar5 != null) {
            int childCount = tabVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                tabVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                p0(tabVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = tabVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                tabVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                p0(tabVar2.Y(i3));
                i3++;
            }
            int cachedChildCount = tabVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                tabVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                p0(tabVar3.R(i4));
                i4++;
            }
            int attachedScrapChildCount = tabVar3.getAttachedScrapChildCount();
            while (true) {
                tabVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                p0(tabVar4.Q(i));
                i++;
            }
            tabVar4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.a0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tbb.u0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
