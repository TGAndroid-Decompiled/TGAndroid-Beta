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
public final class pbb extends e implements kv7 {
    public boolean A0;
    public boolean B0;
    public cbb C0;
    public rfb D0;
    public bbb E;
    public int E0;
    public bbb F;
    public final xta F0;
    public bbb G;
    public f9d G0;
    public lbb H;
    public PorterDuffColorFilter H0;
    public bbb I;
    public int I0;
    public bbb J;
    public bbb K;
    public bbb L;
    public bbb M;
    public bbb N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public aa2 S;
    public pab T;
    public lb6 U;
    public final ir V;
    public db9 W;
    public uab X;
    public qab Y;
    public obb Z;
    public TLRPC.ChatFull a;
    public wg0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public bbb d;
    public final boolean d0;
    public bbb e;
    public final boolean e0;
    public kbb f;
    public long f0;
    public long g0;
    public bbb h;
    public final de[] h0;
    public nab i0;
    public fi1 j0;
    public vk1 k0;
    public View l0;
    public FrameLayout m0;
    public bbb n;
    public on0 n0;
    public final boolean o0;
    public yp6 p0;
    public FrameLayout q0;
    public bbb r;
    public n55[] r0;
    public bbb s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public bbb w;
    public final ArrayList w0;
    public bbb x;
    public final ArrayList x0;
    public bbb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public pbb(Bundle bundle) {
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
        this.F0 = new xta(this, (byte) 2);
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
        TLRPC.ChatFull N0 = ij7.s1(wkc.t0).N0(chat.id);
        if (N0 != null && (N0.can_view_stats || N0.can_view_stars_revenue)) {
            return new pbb(bundle);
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
                    am1Var.m = new vt4(jArr);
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
                    new vt4(jArr4);
                    return am1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static bbb h0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        bbb bbbVar = new bbb(str, i);
        bbbVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                am1 g0 = g0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                bbbVar.d = g0;
                if (g0 != null) {
                    g0.h = statsGraph.rate;
                }
                bbbVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (g0 == null || (jArr2 = g0.a) == null || jArr2.length < 2) {
                    bbbVar.l = true;
                }
                if (i == 4 && g0 != null && (jArr = g0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    bbbVar.e = new wza(g0, j);
                    bbbVar.c = j;
                    return bbbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            bbbVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return bbbVar;
    }

    public static void o0(bbb bbbVar, ArrayList arrayList, yyb yybVar) {
        am1 am1Var;
        int i;
        if (bbbVar != null && (am1Var = bbbVar.d) != null) {
            ArrayList arrayList2 = am1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                zl1 zl1Var = (zl1) obj;
                int i3 = zl1Var.g;
                if (i3 >= 0) {
                    if (!vxb.d1(i3)) {
                        int i4 = zl1Var.g;
                        if (vxb.I == vxb.J) {
                            i = zl1Var.i;
                        } else {
                            i = zl1Var.h;
                        }
                        vxb.y1(i4, i, false);
                        vxb.Zl[zl1Var.g] = zl1Var.h;
                    }
                    arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, zl1Var.g));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.j7));
        hashSet.add(Integer.valueOf(vxb.p6));
        hashSet.add(Integer.valueOf(vxb.o6));
        hashSet.add(Integer.valueOf(vxb.g6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.ak));
        hashSet.add(Integer.valueOf(vxb.r6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.b5));
        hashSet.add(Integer.valueOf(vxb.Mj));
        hashSet.add(Integer.valueOf(vxb.Lj));
        hashSet.add(Integer.valueOf(vxb.Kj));
        hashSet.add(Integer.valueOf(vxb.Jj));
        hashSet.add(Integer.valueOf(vxb.Ij));
        hashSet.add(Integer.valueOf(vxb.Hj));
        hashSet.add(Integer.valueOf(vxb.d5));
        hashSet.add(Integer.valueOf(vxb.u6));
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
        pbb pbbVar = this;
        pbbVar.setHasOwnBackground(true);
        pbbVar.a0 = new wg0((rxb) null);
        ij7 s1 = ij7.s1(pbbVar.currentAccount);
        long j = pbbVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = ij7.s1(pbbVar.currentAccount).N0(j);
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
            arrayList.add(n55.c(context, pbbVar.resourceProvider, m55.K, 2131744452));
        }
        arrayList.add(n55.c(context, pbbVar.resourceProvider, m55.Q, 2131753150));
        if (z2) {
            arrayList.add(n55.c(context, pbbVar.resourceProvider, m55.R, 2131748118));
        }
        pbbVar.r0 = (n55[]) arrayList.toArray(new n55[0]);
        yp6 yp6Var = new yp6(context, pbbVar.resourceProvider);
        pbbVar.p0 = yp6Var;
        yp6Var.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        pbbVar.p0.setMaxWidth(bm.M(344.0f));
        pbbVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        pbbVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new f20((byte) 1));
        pbbVar.q0.addView(pbbVar.p0, x2f.e(-1, 72, 81));
        pbbVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            n55[] n55VarArr = pbbVar.r0;
            if (i3 >= n55VarArr.length) {
                break;
            }
            n55 n55Var = n55VarArr[i3];
            n55Var.setOnClickListener(new w0(pbbVar, i3, (byte) 28));
            pbbVar.p0.addView(pbbVar.r0[i3]);
            pbbVar.p0.j(n55Var, true, false);
            i3++;
        }
        pbbVar.i0 = new nab(pbbVar, pbbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            fi1 fi1Var = new fi1(pbbVar, -j, pbbVar.getResourceProvider());
            pbbVar.j0 = fi1Var;
            fi1Var.G.setCaptureSectionsDecoratorAllowed(true);
            pbbVar.glassEngine.b(pbbVar.j0.G);
        }
        if (z2) {
            Activity parentActivity = pbbVar.getParentActivity();
            int i4 = pbbVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            rxb resourceProvider = pbbVar.getResourceProvider();
            j45 j45Var = pbbVar.glassEngine;
            if (bf2.V(M0) && N0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            vk1 vk1Var = new vk1(parentActivity, pbbVar, i4, j2, resourceProvider, j45Var, z4, N0.can_view_stars_revenue);
            pbbVar = pbbVar;
            pbbVar.k0 = vk1Var;
            vk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        pbbVar.i0.setAdapter(new oab(pbbVar, z5, R, z2, frameLayout4));
        boolean z6 = pbbVar.o0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        pbbVar.c = z3;
        if (z3) {
            if (pbbVar.d0) {
                pbbVar.i0.setPosition(z5 ? 1 : 0);
            } else if (pbbVar.e0) {
                nab nabVar = pbbVar.i0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                nabVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        pbbVar.q0(pbbVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(pbbVar.getParentActivity());
        frameLayout5.addView(pbbVar.i0, x2f.g());
        View view = new View(context);
        pbbVar.l0 = view;
        frameLayout5.addView(view, x2f.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        pbbVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(pbbVar.m0, x2f.g());
        frameLayout5.addView(pbbVar.simpleActionBar);
        if (pbbVar.c) {
            pbbVar.setBulletinDelegate(new zz((byte) 13));
            pbbVar.q0.setBackground(pbbVar.getBaseSimpleGlass().d(pbbVar.q0));
            frameLayout5.addView(pbbVar.q0, x2f.e(i, -2, 80));
        }
        pbbVar.fragmentView = frameLayout5;
        pab pabVar = new pab(pbbVar, context);
        pbbVar.T = pabVar;
        pabVar.setCaptureSectionsDecoratorAllowed(true);
        pbbVar.T.setSections(true);
        pbbVar.T.setClipToPadding(false);
        pbbVar.glassEngine.b(pbbVar.T);
        pbbVar.T.y1();
        LinearLayout linearLayout = new LinearLayout(context);
        pbbVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        pbbVar.W = imageView;
        imageView.setAutoRepeat(true);
        pbbVar.W.f(2131624226, 120, 120, null);
        pbbVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i5 = vxb.xj;
        xyb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(fi6.M0(2131748495, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = vxb.yj;
        xyb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(fi6.M0(2131748494, null));
        textView2.setGravity(1);
        pbbVar.b0.addView(pbbVar.W, x2f.t(120, 120, 1, 0, 0, 0, 20));
        pbbVar.b0.addView(textView, x2f.t(-2, -2, 1, 0, 0, 0, 10));
        pbbVar.b0.addView(textView2, x2f.r(-2, -2, 1));
        frameLayout4.addView(pbbVar.b0, x2f.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        uab uabVar = pbbVar.X;
        if (uabVar == null) {
            uabVar = new uab(pbbVar);
            pbbVar.X = uabVar;
        }
        pbbVar.T.setAdapter(uabVar);
        lb6 lb6Var = new lb6();
        pbbVar.U = lb6Var;
        pbbVar.T.setLayoutManager(lb6Var);
        pbbVar.Y = new ve3();
        pbbVar.T.setItemAnimator(null);
        pbbVar.T.k(new k8b(pbbVar, (byte) 2));
        pbbVar.T.setOnItemClickListener(new dc9(pbbVar, (byte) 16));
        pbbVar.T.setOnItemLongClickListener(new mab(pbbVar));
        frameLayout4.addView(pbbVar.T);
        pbbVar.S = new aa2(context, null, false, null);
        TLRPC.Chat M02 = pbbVar.getMessagesController().M0(Long.valueOf(j));
        pbbVar.S.setChatAvatar(M02);
        pbbVar.simpleActionBar.setBackButtonDrawable(new pe0(false));
        yua yuaVar = pbbVar.simpleActionBar;
        if (M02 == null) {
            str = "";
        } else {
            str = M02.title;
        }
        yuaVar.setTitle(str);
        pbbVar.simpleActionBar.setActionBarMenuOnItemClick(new lw8(pbbVar, (byte) 16));
        pbbVar.S.i(vxb.v0(null, i5, false), vxb.v0(null, i6, false));
        boolean z7 = pbbVar.B0;
        xta xtaVar = pbbVar.F0;
        if (z7) {
            pbbVar.b0.setAlpha(0.0f);
            bm.g3(xtaVar, 500L);
            pbbVar.b0.setVisibility(0);
            pbbVar.T.setVisibility(8);
        } else {
            bm.r(xtaVar);
            pbbVar.b0.setVisibility(8);
            pbbVar.T.setVisibility(0);
        }
        rm0 c = pbbVar.getBaseSimpleGlass().c.c(pbbVar.p0, g4e.g(pbbVar.resourceProvider), false);
        zs8.s(c, bm.M(28.0f), 7.666f);
        pbbVar.p0.setBackground(c);
        pbbVar.glassEngine.c(pbbVar.i0);
        oh0 baseSimpleGlass = pbbVar.getBaseSimpleGlass();
        nab nabVar2 = pbbVar.i0;
        yua yuaVar2 = pbbVar.simpleActionBar;
        rxb rxbVar = pbbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = nabVar2;
        baseSimpleGlass.a.c(nabVar2);
        baseSimpleGlass.l(frameLayout5, yuaVar2, rxbVar);
        pbbVar.n0 = new on0(0, new mab(pbbVar), f73.h, 380L, false);
        vk1 vk1Var2 = pbbVar.k0;
        if (vk1Var2 != null) {
            oh0 baseSimpleGlass2 = pbbVar.getBaseSimpleGlass();
            View view2 = vk1Var2.a1.e;
            rm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(g4e.l(vk1Var2.n0));
            c2.r(bm.M(9.66f));
            c2.s(bm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = pbbVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            bm.E2(transactionTabs);
            pbbVar.m0.addView(transactionTabs, layoutParams);
            pbbVar.k0.setTabsPinnedChangedListener(new u8b(pbbVar, (byte) 2));
            pbbVar.n0.a(pbbVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new nd(pbbVar, (byte) 9));
        pbbVar.getBaseSimpleGlass().p = new fk3(pbbVar, frameLayout5, new fe(frameLayout5, (byte) 2), (byte) 1);
        pbbVar.getBaseSimpleGlass().o = null;
        pbbVar.simpleActionBar.setBackground(null);
        pbbVar.l0.setBackground(pbbVar.getBaseSimpleGlass().b(pbbVar.l0));
        bm.E2(pbbVar.S.e);
        frameLayout5.addView(pbbVar.S.e, x2f.e(42, 42, 53));
        pbbVar.e0();
        pbbVar.fragmentView.setBackgroundColor(pbbVar.getThemedColor(vxb.U6));
        pbbVar.C0 = new cbb(pbbVar.X, pbbVar.U);
        return pbbVar.fragmentView;
    }

    public final void d0() {
        obb obbVar = this.Z;
        if (obbVar != null) {
            obbVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof abb) {
                ((abb) childAt).b.u0.d(false, true);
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
        if (i == ov7.C5) {
            if (((rfb) objArr[0]) == this.D0) {
                n0();
                s0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == ov7.Y2) {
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
        } else if (i == ov7.C) {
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
                    xa7 xa7Var = (xa7) arrayList2.get(i4);
                    int i5 = this.t0.get(xa7Var.f1(), -1);
                    if (i5 >= 0 && ((mbb) arrayList.get(i5)).b() == xa7Var.f1()) {
                        if (xa7Var.Z) {
                            arrayList3.add((mbb) arrayList.get(i5));
                        } else {
                            ((mbb) arrayList.get(i5)).b = xa7Var;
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
                    mbb mbbVar = (mbb) arrayList.get(i3);
                    if (mbbVar.b == null) {
                        this.s0 = mbbVar.b();
                        break;
                    } else {
                        arrayList4.add(mbbVar);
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
        } else if (i == ov7.V) {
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
        pab pabVar = this.T;
        if (pabVar != null) {
            sw5 sw5Var = this.mSystemInsets;
            oh0.i(pabVar, sw5Var.b, sw5Var.d, currentActionBarHeight, i);
        }
        fi1 fi1Var = this.j0;
        if (fi1Var != null) {
            ag9 ag9Var = fi1Var.G;
            sw5 sw5Var2 = this.mSystemInsets;
            oh0.i(ag9Var, sw5Var2.b, sw5Var2.d, currentActionBarHeight, i);
        }
        vk1 vk1Var = this.k0;
        if (vk1Var != null) {
            sw5 sw5Var3 = this.mSystemInsets;
            int i2 = sw5Var3.b;
            int i3 = sw5Var3.d;
            vk1Var.U0 = i2;
            vk1Var.V0 = i3;
            vk1Var.W0 = i;
            int z = o40.z(48.0f, i2, -bm.M(8.0f));
            int z2 = o40.z(48.0f, i3, -bm.M(8.0f));
            pjc pjcVar = vk1Var.X0;
            bm.y3(pjcVar, 0, z, 0, z2);
            pjcVar.setPadding(pjcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - z, pjcVar.getPaddingRight(), (i3 + i) - z2);
            vk1Var.A(-z, -z2);
            vk1Var.C();
            vk1Var.requestLayout();
            vk1Var.invalidate();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        bbb bbbVar;
        bbb bbbVar2;
        b20 b20Var = new b20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new zyb(this.T, 0, new Class[]{cm1.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.d5));
        if (this.c0) {
            while (i < 6) {
                if (i == 0) {
                    bbbVar2 = this.d;
                } else if (i == 1) {
                    bbbVar2 = this.I;
                } else if (i == 2) {
                    bbbVar2 = this.J;
                } else if (i == 3) {
                    bbbVar2 = this.K;
                } else if (i == 4) {
                    bbbVar2 = this.L;
                } else {
                    bbbVar2 = this.M;
                }
                o0(bbbVar2, arrayList, b20Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    bbbVar = this.d;
                } else if (i == 1) {
                    bbbVar = this.h;
                } else if (i == 2) {
                    bbbVar = this.n;
                } else if (i == 3) {
                    bbbVar = this.r;
                } else if (i == 4) {
                    bbbVar = this.s;
                } else if (i == 5) {
                    bbbVar = this.w;
                } else if (i == 6) {
                    bbbVar = this.y;
                } else if (i == 7) {
                    bbbVar = this.e;
                } else if (i == 8) {
                    bbbVar = this.x;
                } else if (i == 9) {
                    bbbVar = this.E;
                } else if (i == 10) {
                    bbbVar = this.F;
                } else {
                    bbbVar = this.G;
                }
                o0(bbbVar, arrayList, b20Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void i0(bbb[] bbbVarArr) {
        uab uabVar = this.X;
        if (uabVar != null) {
            uabVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            bm.r(this.F0);
            this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new w09(this, (byte) 29));
            this.T.setVisibility(0);
            this.T.setAlpha(0.0f);
            this.T.animate().alpha(1.0f).setDuration(230L).start();
            for (bbb bbbVar : bbbVarArr) {
                if (bbbVar != null && bbbVar.d == null && bbbVar.f != null) {
                    bbbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new eq1(this, bbbVar, (byte) 1));
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hp2.h(vxb.v0(null, vxb.X5, false)) <= 0.699999988079071d) {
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
        nab nabVar;
        if (motionEvent != null && this.k0 != null && (nabVar = this.i0) != null) {
            View currentView = nabVar.getCurrentView();
            vk1 vk1Var = this.k0;
            if (currentView == vk1Var && vk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        nab nabVar2 = this.i0;
        if (nabVar2 != null && (nabVar2.b != 0 || nabVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new xa7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().m1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        bm.f3(new jab(this, arrayList, (byte) 1));
    }

    public final void k0(TLObject tLObject) {
        final pbb pbbVar;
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
            final bbb[] bbbVarArr = {h0(tL_broadcastStats.iv_interactions_graph, fi6.M0(2131748994, "IVInteractionsChartTitle"), 1, false), h0(tL_broadcastStats.followers_graph, fi6.M0(2131750564, "FollowersChartTitle"), 0, false), h0(tL_broadcastStats.top_hours_graph, fi6.M0(2131743590, "TopHoursChartTitle"), 0, false), h0(tL_broadcastStats.interactions_graph, fi6.M0(2131743085, "ViewsAndSharesChartTitle"), 1, false), h0(tL_broadcastStats.growth_graph, fi6.M0(2131749096, "GrowthChartTitle"), 0, false), h0(tL_broadcastStats.views_by_source_graph, fi6.M0(2131743084, "ViewsBySourceChartTitle"), 2, false), h0(tL_broadcastStats.new_followers_by_source_graph, fi6.M0(2131747985, "NewFollowersBySourceChartTitle"), 2, false), h0(tL_broadcastStats.languages_graph, fi6.M0(2131748759, "LanguagesChartTitle"), 4, true), h0(tL_broadcastStats.mute_graph, fi6.M0(2131747562, "NotificationsChartTitle"), 0, false), h0(tL_broadcastStats.reactions_by_emotion_graph, fi6.M0(2131746027, "ReactionsByEmotionChartTitle"), 2, false), h0(tL_broadcastStats.story_interactions_graph, fi6.M0(2131744216, "StoryInteractionsChartTitle"), 1, false), h0(tL_broadcastStats.story_reactions_by_emotion_graph, fi6.M0(2131744061, "StoryReactionsByEmotionChartTitle"), 2, false)};
            bbb bbbVar = bbbVarArr[2];
            if (bbbVar != null) {
                bbbVar.n = true;
            }
            ?? obj = new Object();
            wha a = kbb.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = fi6.M0(2131746020, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.e;
            obj.r = ((Boolean) a.c).booleanValue();
            obj.s = ((Boolean) a.d).booleanValue();
            wha a2 = kbb.a(tL_broadcastStats.reactions_per_story);
            obj.t = fi6.M0(2131746019, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.e;
            obj.w = ((Boolean) a2.c).booleanValue();
            obj.x = ((Boolean) a2.d).booleanValue();
            wha a3 = kbb.a(tL_broadcastStats.views_per_story);
            obj.y = fi6.M0(2131743082, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.e;
            obj.B = ((Boolean) a3.c).booleanValue();
            obj.C = ((Boolean) a3.d).booleanValue();
            wha a4 = kbb.a(tL_broadcastStats.shares_per_story);
            obj.D = fi6.M0(2131745031, "SharesPerStory");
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
            obj.a = fi6.M0(2131750564, "FollowersChartTitle");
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
            obj.i = fi6.M0(2131745032, "SharesPerPost");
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
            obj.e = fi6.M0(2131743083, "ViewsPerPost");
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
            obj.m = fi6.M0(2131751102, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = ds1.q(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            pbbVar = this;
            pbbVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            pbbVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            pbbVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = pbbVar.v0;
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
                    pbbVar.t0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    pbbVar.x0.add(obj2);
                    pbbVar.u0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            bm.f3(new jab(pbbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((mbb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                wl7 messagesStorage = pbbVar.getMessagesStorage();
                int i14 = pbbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new tk7(messagesStorage, q2c.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -pbbVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            bm.f3(new Runnable(pbbVar) {
                public final pbb b;

                {
                    this.b = pbbVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    bbb[] bbbVarArr2 = bbbVarArr;
                    pbb pbbVar2 = this.b;
                    pbbVar2.getClass();
                    switch (b2) {
                        case 0:
                            pbbVar2.r = bbbVarArr2[0];
                            pbbVar2.h = bbbVarArr2[1];
                            pbbVar2.e = bbbVarArr2[2];
                            pbbVar2.n = bbbVarArr2[3];
                            pbbVar2.d = bbbVarArr2[4];
                            pbbVar2.s = bbbVarArr2[5];
                            pbbVar2.w = bbbVarArr2[6];
                            pbbVar2.x = bbbVarArr2[7];
                            pbbVar2.y = bbbVarArr2[8];
                            pbbVar2.E = bbbVarArr2[9];
                            pbbVar2.F = bbbVarArr2[10];
                            pbbVar2.G = bbbVarArr2[11];
                            pbbVar2.i0(bbbVarArr2);
                            return;
                        default:
                            pbbVar2.d = bbbVarArr2[0];
                            pbbVar2.I = bbbVarArr2[1];
                            pbbVar2.J = bbbVarArr2[2];
                            pbbVar2.K = bbbVarArr2[3];
                            pbbVar2.L = bbbVarArr2[4];
                            pbbVar2.M = bbbVarArr2[5];
                            pbbVar2.e = bbbVarArr2[6];
                            pbbVar2.N = bbbVarArr2[7];
                            pbbVar2.i0(bbbVarArr2);
                            return;
                    }
                }
            });
        } else {
            pbbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            bbb h0 = h0(tL_megagroupStats.growth_graph, fi6.M0(2131749096, "GrowthChartTitle"), r10, r10);
            bbb h02 = h0(tL_megagroupStats.members_graph, fi6.M0(2131749148, "GroupMembersChartTitle"), r10, r10);
            bbb h03 = h0(tL_megagroupStats.new_members_by_source_graph, fi6.M0(2131747982, "NewMembersBySourceChartTitle"), 2, r10);
            bbb h04 = h0(tL_megagroupStats.languages_graph, fi6.M0(2131748336, "MembersLanguageChartTitle"), 4, true);
            bbb h05 = h0(tL_megagroupStats.messages_graph, fi6.M0(2131748173, "MessagesChartTitle"), 2, r10);
            bbb h06 = h0(tL_megagroupStats.actions_graph, fi6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            bbb h07 = h0(tL_megagroupStats.top_hours_graph, fi6.M0(2131743590, str), r10, r10);
            bbb h08 = h0(tL_megagroupStats.weekdays_graph, fi6.M0(2131743591, "TopDaysOfWeekChartTitle"), 4, r10);
            final bbb[] bbbVarArr2 = new bbb[8];
            bbbVarArr2[r10] = h0;
            bbbVarArr2[1] = h02;
            bbbVarArr2[2] = h03;
            bbbVarArr2[3] = h04;
            bbbVarArr2[4] = h05;
            bbbVarArr2[5] = h06;
            bbbVarArr2[6] = h07;
            bbbVarArr2[7] = h08;
            bbb bbbVar2 = bbbVarArr2[6];
            if (bbbVar2 != null) {
                bbbVar2.n = true;
            }
            bbb bbbVar3 = bbbVarArr2[7];
            if (bbbVar3 != null) {
                bbbVar3.o = true;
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
            obj3.a = fi6.M0(2131748335, "MembersOverviewTitle");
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
            obj3.i = fi6.M0(2131743087, "ViewingMembers");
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
            obj3.m = fi6.M0(2131746711, "PostingMembers");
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
            obj3.e = fi6.M0(2131748164, "MessagesOverview");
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
            pbbVar.H = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            pbbVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            pbbVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = pbbVar.O;
                    arrayList2 = pbbVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = ibb.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(fi6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(fi6.a0("CharactersPerMessage", null, 2131752213, fi6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
                    obj5.a = ibb.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(fi6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(fi6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(fi6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    pbbVar.R.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = ibb.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = fi6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    pbbVar.Q.add(obj6);
                }
            }
            bm.f3(new Runnable(pbbVar) {
                public final pbb b;

                {
                    this.b = pbbVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    bbb[] bbbVarArr22 = bbbVarArr2;
                    pbb pbbVar2 = this.b;
                    pbbVar2.getClass();
                    switch (b2) {
                        case 0:
                            pbbVar2.r = bbbVarArr22[0];
                            pbbVar2.h = bbbVarArr22[1];
                            pbbVar2.e = bbbVarArr22[2];
                            pbbVar2.n = bbbVarArr22[3];
                            pbbVar2.d = bbbVarArr22[4];
                            pbbVar2.s = bbbVarArr22[5];
                            pbbVar2.w = bbbVarArr22[6];
                            pbbVar2.x = bbbVarArr22[7];
                            pbbVar2.y = bbbVarArr22[8];
                            pbbVar2.E = bbbVarArr22[9];
                            pbbVar2.F = bbbVarArr22[10];
                            pbbVar2.G = bbbVarArr22[11];
                            pbbVar2.i0(bbbVarArr22);
                            return;
                        default:
                            pbbVar2.d = bbbVarArr22[0];
                            pbbVar2.I = bbbVarArr22[1];
                            pbbVar2.J = bbbVarArr22[2];
                            pbbVar2.K = bbbVarArr22[3];
                            pbbVar2.L = bbbVarArr22[4];
                            pbbVar2.M = bbbVarArr22[5];
                            pbbVar2.e = bbbVarArr22[6];
                            pbbVar2.N = bbbVarArr22[7];
                            pbbVar2.i0(bbbVarArr22);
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
            if (((mbb) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((mbb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = ij7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new iab(this, (byte) 0));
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
            tL_getMegagroupStats.channel = ij7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = ij7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new iab(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            mbb mbbVar = (mbb) obj;
            xa7 f = this.D0.f(mbbVar.b());
            if (f != null) {
                mbbVar.b = f;
                arrayList.add(mbbVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    @Override
    public final boolean onFragmentCreate() {
        f9d f9dVar = this.G0;
        if (f9dVar != null) {
            f9dVar.a();
            this.G0 = null;
        }
        ov7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        f9d f9dVar2 = new f9d(notificationCenter, this);
        f9dVar2.b(ov7.C);
        f9dVar2.b(ov7.V);
        f9dVar2.b(ov7.Y2);
        f9dVar2.b(ov7.C5);
        this.G0 = f9dVar2;
        yfb O1 = getMessagesController().O1();
        long j = this.b;
        rfb z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            m0();
        } else {
            ij7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        f9d f9dVar = this.G0;
        if (f9dVar != null) {
            f9dVar.a();
            this.G0 = null;
        }
        de[] deVarArr = this.h0;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
            deVarArr[0] = null;
        }
        rfb rfbVar = this.D0;
        if (rfbVar != null) {
            rfbVar.z(this.E0);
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
                aa2Var.i(vxb.v0(null, vxb.xj, false), vxb.v0(null, vxb.yj, false));
            }
            t0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0(View view) {
        if (view instanceof abb) {
            return;
        }
        if ((view instanceof wla) && !this.T.g1()) {
            Drawable background = view.getBackground();
            if (background instanceof lp2) {
                lp2 lp2Var = (lp2) background;
                if ((lp2Var.a instanceof ColorDrawable) && lp2Var.b != null) {
                    int v0 = vxb.v0(null, vxb.V6, false);
                    if (this.H0 == null || this.I0 != v0) {
                        this.I0 = v0;
                        this.H0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) lp2Var.a).setColor(vxb.v0(null, vxb.U6, false));
                    lp2Var.b.setColorFilter(this.H0);
                    view.invalidate();
                    return;
                }
            }
            lp2 lp2Var2 = new lp2(new ColorDrawable(vxb.v0(null, vxb.U6, false)), vxb.W0(org.telegram.messenger.a.b, 2131231235, vxb.V6), 0, 0);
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
            n55[] n55VarArr = this.r0;
            if (i2 < n55VarArr.length) {
                n55 n55Var = n55VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                n55Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void r0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            n55 n55Var = this.r0[i];
            n55Var.K = max;
            n55Var.J = z;
            n55Var.invalidate();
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
        pab pabVar;
        pab pabVar2;
        pab pabVar3;
        pab pabVar4;
        pab pabVar5 = this.T;
        if (pabVar5 != null) {
            int childCount = pabVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                pabVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                p0(pabVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = pabVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                pabVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                p0(pabVar2.Y(i3));
                i3++;
            }
            int cachedChildCount = pabVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                pabVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                p0(pabVar3.R(i4));
                i4++;
            }
            int attachedScrapChildCount = pabVar3.getAttachedScrapChildCount();
            while (true) {
                pabVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                p0(pabVar4.Q(i));
                i++;
            }
            pabVar4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.a0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pbb.u0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
