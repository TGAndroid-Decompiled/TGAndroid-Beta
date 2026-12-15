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
public final class sbb extends e implements nv7 {
    public boolean A0;
    public boolean B0;
    public fbb C0;
    public ufb D0;
    public ebb E;
    public int E0;
    public ebb F;
    public final aua F0;
    public ebb G;
    public o9d G0;
    public obb H;
    public PorterDuffColorFilter H0;
    public ebb I;
    public int I0;
    public ebb J;
    public ebb K;
    public ebb L;
    public ebb M;
    public ebb N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public aa2 S;
    public sab T;
    public nb6 U;
    public final ir V;
    public gb9 W;
    public xab X;
    public tab Y;
    public rbb Z;
    public TLRPC.ChatFull a;
    public wg0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public ebb d;
    public final boolean d0;
    public ebb e;
    public final boolean e0;
    public nbb f;
    public long f0;
    public long g0;
    public ebb h;
    public final de[] h0;
    public qab i0;
    public fi1 j0;
    public vk1 k0;
    public View l0;
    public FrameLayout m0;
    public ebb n;
    public on0 n0;
    public final boolean o0;
    public aq6 p0;
    public FrameLayout q0;
    public ebb r;
    public p55[] r0;
    public ebb s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public ebb w;
    public final ArrayList w0;
    public ebb x;
    public final ArrayList x0;
    public ebb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public sbb(Bundle bundle) {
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
        this.F0 = new aua(this, (byte) 2);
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
        TLRPC.ChatFull N0 = lj7.s1(dlc.t0).N0(chat.id);
        if (N0 != null && (N0.can_view_stats || N0.can_view_stars_revenue)) {
            return new sbb(bundle);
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
                    am1Var.m = new xt4(jArr);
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
                    new xt4(jArr4);
                    return am1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static ebb h0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        ebb ebbVar = new ebb(str, i);
        ebbVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                am1 g0 = g0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                ebbVar.d = g0;
                if (g0 != null) {
                    g0.h = statsGraph.rate;
                }
                ebbVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (g0 == null || (jArr2 = g0.a) == null || jArr2.length < 2) {
                    ebbVar.l = true;
                }
                if (i == 4 && g0 != null && (jArr = g0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    ebbVar.e = new zza(g0, j);
                    ebbVar.c = j;
                    return ebbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            ebbVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return ebbVar;
    }

    public static void o0(ebb ebbVar, ArrayList arrayList, fzb fzbVar) {
        am1 am1Var;
        int i;
        if (ebbVar != null && (am1Var = ebbVar.d) != null) {
            ArrayList arrayList2 = am1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                zl1 zl1Var = (zl1) obj;
                int i3 = zl1Var.g;
                if (i3 >= 0) {
                    if (!cyb.d1(i3)) {
                        int i4 = zl1Var.g;
                        if (cyb.I == cyb.J) {
                            i = zl1Var.i;
                        } else {
                            i = zl1Var.h;
                        }
                        cyb.y1(i4, i, false);
                        cyb.Zl[zl1Var.g] = zl1Var.h;
                    }
                    arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, zl1Var.g));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.j7));
        hashSet.add(Integer.valueOf(cyb.p6));
        hashSet.add(Integer.valueOf(cyb.o6));
        hashSet.add(Integer.valueOf(cyb.g6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.ak));
        hashSet.add(Integer.valueOf(cyb.r6));
        hashSet.add(Integer.valueOf(cyb.V6));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.b5));
        hashSet.add(Integer.valueOf(cyb.Mj));
        hashSet.add(Integer.valueOf(cyb.Lj));
        hashSet.add(Integer.valueOf(cyb.Kj));
        hashSet.add(Integer.valueOf(cyb.Jj));
        hashSet.add(Integer.valueOf(cyb.Ij));
        hashSet.add(Integer.valueOf(cyb.Hj));
        hashSet.add(Integer.valueOf(cyb.d5));
        hashSet.add(Integer.valueOf(cyb.u6));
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
        sbb sbbVar = this;
        sbbVar.setHasOwnBackground(true);
        sbbVar.a0 = new wg0((yxb) null);
        lj7 s1 = lj7.s1(sbbVar.currentAccount);
        long j = sbbVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = lj7.s1(sbbVar.currentAccount).N0(j);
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
            arrayList.add(p55.c(context, sbbVar.resourceProvider, o55.K, 2131744452));
        }
        arrayList.add(p55.c(context, sbbVar.resourceProvider, o55.Q, 2131753150));
        if (z2) {
            arrayList.add(p55.c(context, sbbVar.resourceProvider, o55.R, 2131748118));
        }
        sbbVar.r0 = (p55[]) arrayList.toArray(new p55[0]);
        aq6 aq6Var = new aq6(context, sbbVar.resourceProvider);
        sbbVar.p0 = aq6Var;
        aq6Var.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        sbbVar.p0.setMaxWidth(bm.M(344.0f));
        sbbVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        sbbVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new f20((byte) 1));
        sbbVar.q0.addView(sbbVar.p0, h3f.e(-1, 72, 81));
        sbbVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            p55[] p55VarArr = sbbVar.r0;
            if (i3 >= p55VarArr.length) {
                break;
            }
            p55 p55Var = p55VarArr[i3];
            p55Var.setOnClickListener(new w0(sbbVar, i3, (byte) 28));
            sbbVar.p0.addView(sbbVar.r0[i3]);
            sbbVar.p0.j(p55Var, true, false);
            i3++;
        }
        sbbVar.i0 = new qab(sbbVar, sbbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            fi1 fi1Var = new fi1(sbbVar, -j, sbbVar.getResourceProvider());
            sbbVar.j0 = fi1Var;
            fi1Var.G.setCaptureSectionsDecoratorAllowed(true);
            sbbVar.glassEngine.b(sbbVar.j0.G);
        }
        if (z2) {
            Activity parentActivity = sbbVar.getParentActivity();
            int i4 = sbbVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            yxb resourceProvider = sbbVar.getResourceProvider();
            l45 l45Var = sbbVar.glassEngine;
            if (bf2.V(M0) && N0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            vk1 vk1Var = new vk1(parentActivity, sbbVar, i4, j2, resourceProvider, l45Var, z4, N0.can_view_stars_revenue);
            sbbVar = sbbVar;
            sbbVar.k0 = vk1Var;
            vk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        sbbVar.i0.setAdapter(new rab(sbbVar, z5, R, z2, frameLayout4));
        boolean z6 = sbbVar.o0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        sbbVar.c = z3;
        if (z3) {
            if (sbbVar.d0) {
                sbbVar.i0.setPosition(z5 ? 1 : 0);
            } else if (sbbVar.e0) {
                qab qabVar = sbbVar.i0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                qabVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        sbbVar.q0(sbbVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(sbbVar.getParentActivity());
        frameLayout5.addView(sbbVar.i0, h3f.g());
        View view = new View(context);
        sbbVar.l0 = view;
        frameLayout5.addView(view, h3f.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        sbbVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(sbbVar.m0, h3f.g());
        frameLayout5.addView(sbbVar.simpleActionBar);
        if (sbbVar.c) {
            sbbVar.setBulletinDelegate(new zz((byte) 13));
            sbbVar.q0.setBackground(sbbVar.getBaseSimpleGlass().d(sbbVar.q0));
            frameLayout5.addView(sbbVar.q0, h3f.e(i, -2, 80));
        }
        sbbVar.fragmentView = frameLayout5;
        sab sabVar = new sab(sbbVar, context);
        sbbVar.T = sabVar;
        sabVar.setCaptureSectionsDecoratorAllowed(true);
        sbbVar.T.setSections(true);
        sbbVar.T.setClipToPadding(false);
        sbbVar.glassEngine.b(sbbVar.T);
        sbbVar.T.y1();
        LinearLayout linearLayout = new LinearLayout(context);
        sbbVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        sbbVar.W = imageView;
        imageView.setAutoRepeat(true);
        sbbVar.W.f(2131624226, 120, 120, null);
        sbbVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i5 = cyb.xj;
        ezb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(hi6.M0(2131748495, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = cyb.yj;
        ezb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(hi6.M0(2131748494, null));
        textView2.setGravity(1);
        sbbVar.b0.addView(sbbVar.W, h3f.t(120, 120, 1, 0, 0, 0, 20));
        sbbVar.b0.addView(textView, h3f.t(-2, -2, 1, 0, 0, 0, 10));
        sbbVar.b0.addView(textView2, h3f.r(-2, -2, 1));
        frameLayout4.addView(sbbVar.b0, h3f.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        xab xabVar = sbbVar.X;
        if (xabVar == null) {
            xabVar = new xab(sbbVar);
            sbbVar.X = xabVar;
        }
        sbbVar.T.setAdapter(xabVar);
        nb6 nb6Var = new nb6();
        sbbVar.U = nb6Var;
        sbbVar.T.setLayoutManager(nb6Var);
        sbbVar.Y = new ve3();
        sbbVar.T.setItemAnimator(null);
        sbbVar.T.k(new n8b(sbbVar, (byte) 2));
        sbbVar.T.setOnItemClickListener(new gc9(sbbVar, (byte) 16));
        sbbVar.T.setOnItemLongClickListener(new pab(sbbVar));
        frameLayout4.addView(sbbVar.T);
        sbbVar.S = new aa2(context, null, false, null);
        TLRPC.Chat M02 = sbbVar.getMessagesController().M0(Long.valueOf(j));
        sbbVar.S.setChatAvatar(M02);
        sbbVar.simpleActionBar.setBackButtonDrawable(new pe0(false));
        bva bvaVar = sbbVar.simpleActionBar;
        if (M02 == null) {
            str = "";
        } else {
            str = M02.title;
        }
        bvaVar.setTitle(str);
        sbbVar.simpleActionBar.setActionBarMenuOnItemClick(new ow8(sbbVar, (byte) 16));
        sbbVar.S.i(cyb.v0(null, i5, false), cyb.v0(null, i6, false));
        boolean z7 = sbbVar.B0;
        aua auaVar = sbbVar.F0;
        if (z7) {
            sbbVar.b0.setAlpha(0.0f);
            bm.g3(auaVar, 500L);
            sbbVar.b0.setVisibility(0);
            sbbVar.T.setVisibility(8);
        } else {
            bm.r(auaVar);
            sbbVar.b0.setVisibility(8);
            sbbVar.T.setVisibility(0);
        }
        rm0 c = sbbVar.getBaseSimpleGlass().c.c(sbbVar.p0, q4e.g(sbbVar.resourceProvider), false);
        ct8.s(c, bm.M(28.0f), 7.666f);
        sbbVar.p0.setBackground(c);
        sbbVar.glassEngine.c(sbbVar.i0);
        oh0 baseSimpleGlass = sbbVar.getBaseSimpleGlass();
        qab qabVar2 = sbbVar.i0;
        bva bvaVar2 = sbbVar.simpleActionBar;
        yxb yxbVar = sbbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = qabVar2;
        baseSimpleGlass.a.c(qabVar2);
        baseSimpleGlass.l(frameLayout5, bvaVar2, yxbVar);
        sbbVar.n0 = new on0(0, new pab(sbbVar), f73.h, 380L, false);
        vk1 vk1Var2 = sbbVar.k0;
        if (vk1Var2 != null) {
            oh0 baseSimpleGlass2 = sbbVar.getBaseSimpleGlass();
            View view2 = vk1Var2.a1.e;
            rm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(q4e.l(vk1Var2.n0));
            c2.r(bm.M(9.66f));
            c2.s(bm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = sbbVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            bm.E2(transactionTabs);
            sbbVar.m0.addView(transactionTabs, layoutParams);
            sbbVar.k0.setTabsPinnedChangedListener(new x8b(sbbVar, (byte) 2));
            sbbVar.n0.a(sbbVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new nd(sbbVar, (byte) 9));
        sbbVar.getBaseSimpleGlass().p = new gk3(sbbVar, frameLayout5, new fe(frameLayout5, (byte) 2), (byte) 1);
        sbbVar.getBaseSimpleGlass().o = null;
        sbbVar.simpleActionBar.setBackground(null);
        sbbVar.l0.setBackground(sbbVar.getBaseSimpleGlass().b(sbbVar.l0));
        bm.E2(sbbVar.S.e);
        frameLayout5.addView(sbbVar.S.e, h3f.e(42, 42, 53));
        sbbVar.e0();
        sbbVar.fragmentView.setBackgroundColor(sbbVar.getThemedColor(cyb.U6));
        sbbVar.C0 = new fbb(sbbVar.X, sbbVar.U);
        return sbbVar.fragmentView;
    }

    public final void d0() {
        rbb rbbVar = this.Z;
        if (rbbVar != null) {
            rbbVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof dbb) {
                ((dbb) childAt).b.u0.d(false, true);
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
        if (i == rv7.C5) {
            if (((ufb) objArr[0]) == this.D0) {
                n0();
                s0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == rv7.Y2) {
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
        } else if (i == rv7.C) {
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
                    ab7 ab7Var = (ab7) arrayList2.get(i4);
                    int i5 = this.t0.get(ab7Var.f1(), -1);
                    if (i5 >= 0 && ((pbb) arrayList.get(i5)).b() == ab7Var.f1()) {
                        if (ab7Var.Z) {
                            arrayList3.add((pbb) arrayList.get(i5));
                        } else {
                            ((pbb) arrayList.get(i5)).b = ab7Var;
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
                    pbb pbbVar = (pbb) arrayList.get(i3);
                    if (pbbVar.b == null) {
                        this.s0 = pbbVar.b();
                        break;
                    } else {
                        arrayList4.add(pbbVar);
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
        } else if (i == rv7.V) {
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
        sab sabVar = this.T;
        if (sabVar != null) {
            uw5 uw5Var = this.mSystemInsets;
            oh0.i(sabVar, uw5Var.b, uw5Var.d, currentActionBarHeight, i);
        }
        fi1 fi1Var = this.j0;
        if (fi1Var != null) {
            dg9 dg9Var = fi1Var.G;
            uw5 uw5Var2 = this.mSystemInsets;
            oh0.i(dg9Var, uw5Var2.b, uw5Var2.d, currentActionBarHeight, i);
        }
        vk1 vk1Var = this.k0;
        if (vk1Var != null) {
            uw5 uw5Var3 = this.mSystemInsets;
            int i2 = uw5Var3.b;
            int i3 = uw5Var3.d;
            vk1Var.U0 = i2;
            vk1Var.V0 = i3;
            vk1Var.W0 = i;
            int z = o40.z(48.0f, i2, -bm.M(8.0f));
            int z2 = o40.z(48.0f, i3, -bm.M(8.0f));
            wjc wjcVar = vk1Var.X0;
            bm.y3(wjcVar, 0, z, 0, z2);
            wjcVar.setPadding(wjcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - z, wjcVar.getPaddingRight(), (i3 + i) - z2);
            vk1Var.A(-z, -z2);
            vk1Var.C();
            vk1Var.requestLayout();
            vk1Var.invalidate();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ebb ebbVar;
        ebb ebbVar2;
        b20 b20Var = new b20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new gzb(this.T, 0, new Class[]{cm1.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, cyb.d5));
        if (this.c0) {
            while (i < 6) {
                if (i == 0) {
                    ebbVar2 = this.d;
                } else if (i == 1) {
                    ebbVar2 = this.I;
                } else if (i == 2) {
                    ebbVar2 = this.J;
                } else if (i == 3) {
                    ebbVar2 = this.K;
                } else if (i == 4) {
                    ebbVar2 = this.L;
                } else {
                    ebbVar2 = this.M;
                }
                o0(ebbVar2, arrayList, b20Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    ebbVar = this.d;
                } else if (i == 1) {
                    ebbVar = this.h;
                } else if (i == 2) {
                    ebbVar = this.n;
                } else if (i == 3) {
                    ebbVar = this.r;
                } else if (i == 4) {
                    ebbVar = this.s;
                } else if (i == 5) {
                    ebbVar = this.w;
                } else if (i == 6) {
                    ebbVar = this.y;
                } else if (i == 7) {
                    ebbVar = this.e;
                } else if (i == 8) {
                    ebbVar = this.x;
                } else if (i == 9) {
                    ebbVar = this.E;
                } else if (i == 10) {
                    ebbVar = this.F;
                } else {
                    ebbVar = this.G;
                }
                o0(ebbVar, arrayList, b20Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void i0(ebb[] ebbVarArr) {
        xab xabVar = this.X;
        if (xabVar != null) {
            xabVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            bm.r(this.F0);
            this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new z09(this, (byte) 29));
            this.T.setVisibility(0);
            this.T.setAlpha(0.0f);
            this.T.animate().alpha(1.0f).setDuration(230L).start();
            for (ebb ebbVar : ebbVarArr) {
                if (ebbVar != null && ebbVar.d == null && ebbVar.f != null) {
                    ebbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new eq1(this, ebbVar, (byte) 1));
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hp2.h(cyb.v0(null, cyb.X5, false)) <= 0.699999988079071d) {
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
        qab qabVar;
        if (motionEvent != null && this.k0 != null && (qabVar = this.i0) != null) {
            View currentView = qabVar.getCurrentView();
            vk1 vk1Var = this.k0;
            if (currentView == vk1Var && vk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        qab qabVar2 = this.i0;
        if (qabVar2 != null && (qabVar2.b != 0 || qabVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new ab7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().n1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        bm.f3(new mab(this, arrayList, (byte) 1));
    }

    public final void k0(TLObject tLObject) {
        final sbb sbbVar;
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
            final ebb[] ebbVarArr = {h0(tL_broadcastStats.iv_interactions_graph, hi6.M0(2131748994, "IVInteractionsChartTitle"), 1, false), h0(tL_broadcastStats.followers_graph, hi6.M0(2131750564, "FollowersChartTitle"), 0, false), h0(tL_broadcastStats.top_hours_graph, hi6.M0(2131743590, "TopHoursChartTitle"), 0, false), h0(tL_broadcastStats.interactions_graph, hi6.M0(2131743085, "ViewsAndSharesChartTitle"), 1, false), h0(tL_broadcastStats.growth_graph, hi6.M0(2131749096, "GrowthChartTitle"), 0, false), h0(tL_broadcastStats.views_by_source_graph, hi6.M0(2131743084, "ViewsBySourceChartTitle"), 2, false), h0(tL_broadcastStats.new_followers_by_source_graph, hi6.M0(2131747985, "NewFollowersBySourceChartTitle"), 2, false), h0(tL_broadcastStats.languages_graph, hi6.M0(2131748759, "LanguagesChartTitle"), 4, true), h0(tL_broadcastStats.mute_graph, hi6.M0(2131747562, "NotificationsChartTitle"), 0, false), h0(tL_broadcastStats.reactions_by_emotion_graph, hi6.M0(2131746027, "ReactionsByEmotionChartTitle"), 2, false), h0(tL_broadcastStats.story_interactions_graph, hi6.M0(2131744216, "StoryInteractionsChartTitle"), 1, false), h0(tL_broadcastStats.story_reactions_by_emotion_graph, hi6.M0(2131744061, "StoryReactionsByEmotionChartTitle"), 2, false)};
            ebb ebbVar = ebbVarArr[2];
            if (ebbVar != null) {
                ebbVar.n = true;
            }
            ?? obj = new Object();
            zha a = nbb.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = hi6.M0(2131746020, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.e;
            obj.r = ((Boolean) a.c).booleanValue();
            obj.s = ((Boolean) a.d).booleanValue();
            zha a2 = nbb.a(tL_broadcastStats.reactions_per_story);
            obj.t = hi6.M0(2131746019, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.e;
            obj.w = ((Boolean) a2.c).booleanValue();
            obj.x = ((Boolean) a2.d).booleanValue();
            zha a3 = nbb.a(tL_broadcastStats.views_per_story);
            obj.y = hi6.M0(2131743082, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.e;
            obj.B = ((Boolean) a3.c).booleanValue();
            obj.C = ((Boolean) a3.d).booleanValue();
            zha a4 = nbb.a(tL_broadcastStats.shares_per_story);
            obj.D = hi6.M0(2131745031, "SharesPerStory");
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
            obj.a = hi6.M0(2131750564, "FollowersChartTitle");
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
            obj.i = hi6.M0(2131745032, "SharesPerPost");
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
            obj.e = hi6.M0(2131743083, "ViewsPerPost");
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
            obj.m = hi6.M0(2131751102, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = ds1.q(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            sbbVar = this;
            sbbVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            sbbVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            sbbVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = sbbVar.v0;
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
                    sbbVar.t0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    sbbVar.x0.add(obj2);
                    sbbVar.u0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            bm.f3(new mab(sbbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((pbb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                zl7 messagesStorage = sbbVar.getMessagesStorage();
                int i14 = sbbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new lk7(messagesStorage, y2c.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -sbbVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            bm.f3(new Runnable(sbbVar) {
                public final sbb b;

                {
                    this.b = sbbVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    ebb[] ebbVarArr2 = ebbVarArr;
                    sbb sbbVar2 = this.b;
                    sbbVar2.getClass();
                    switch (b2) {
                        case 0:
                            sbbVar2.r = ebbVarArr2[0];
                            sbbVar2.h = ebbVarArr2[1];
                            sbbVar2.e = ebbVarArr2[2];
                            sbbVar2.n = ebbVarArr2[3];
                            sbbVar2.d = ebbVarArr2[4];
                            sbbVar2.s = ebbVarArr2[5];
                            sbbVar2.w = ebbVarArr2[6];
                            sbbVar2.x = ebbVarArr2[7];
                            sbbVar2.y = ebbVarArr2[8];
                            sbbVar2.E = ebbVarArr2[9];
                            sbbVar2.F = ebbVarArr2[10];
                            sbbVar2.G = ebbVarArr2[11];
                            sbbVar2.i0(ebbVarArr2);
                            return;
                        default:
                            sbbVar2.d = ebbVarArr2[0];
                            sbbVar2.I = ebbVarArr2[1];
                            sbbVar2.J = ebbVarArr2[2];
                            sbbVar2.K = ebbVarArr2[3];
                            sbbVar2.L = ebbVarArr2[4];
                            sbbVar2.M = ebbVarArr2[5];
                            sbbVar2.e = ebbVarArr2[6];
                            sbbVar2.N = ebbVarArr2[7];
                            sbbVar2.i0(ebbVarArr2);
                            return;
                    }
                }
            });
        } else {
            sbbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            ebb h0 = h0(tL_megagroupStats.growth_graph, hi6.M0(2131749096, "GrowthChartTitle"), r10, r10);
            ebb h02 = h0(tL_megagroupStats.members_graph, hi6.M0(2131749148, "GroupMembersChartTitle"), r10, r10);
            ebb h03 = h0(tL_megagroupStats.new_members_by_source_graph, hi6.M0(2131747982, "NewMembersBySourceChartTitle"), 2, r10);
            ebb h04 = h0(tL_megagroupStats.languages_graph, hi6.M0(2131748336, "MembersLanguageChartTitle"), 4, true);
            ebb h05 = h0(tL_megagroupStats.messages_graph, hi6.M0(2131748173, "MessagesChartTitle"), 2, r10);
            ebb h06 = h0(tL_megagroupStats.actions_graph, hi6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            ebb h07 = h0(tL_megagroupStats.top_hours_graph, hi6.M0(2131743590, str), r10, r10);
            ebb h08 = h0(tL_megagroupStats.weekdays_graph, hi6.M0(2131743591, "TopDaysOfWeekChartTitle"), 4, r10);
            final ebb[] ebbVarArr2 = new ebb[8];
            ebbVarArr2[r10] = h0;
            ebbVarArr2[1] = h02;
            ebbVarArr2[2] = h03;
            ebbVarArr2[3] = h04;
            ebbVarArr2[4] = h05;
            ebbVarArr2[5] = h06;
            ebbVarArr2[6] = h07;
            ebbVarArr2[7] = h08;
            ebb ebbVar2 = ebbVarArr2[6];
            if (ebbVar2 != null) {
                ebbVar2.n = true;
            }
            ebb ebbVar3 = ebbVarArr2[7];
            if (ebbVar3 != null) {
                ebbVar3.o = true;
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
            obj3.a = hi6.M0(2131748335, "MembersOverviewTitle");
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
            obj3.i = hi6.M0(2131743087, "ViewingMembers");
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
            obj3.m = hi6.M0(2131746711, "PostingMembers");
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
            obj3.e = hi6.M0(2131748164, "MessagesOverview");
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
            sbbVar.H = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            sbbVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            sbbVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = sbbVar.O;
                    arrayList2 = sbbVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = lbb.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(hi6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(hi6.a0("CharactersPerMessage", null, 2131752213, hi6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
                    obj5.a = lbb.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(hi6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(hi6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(hi6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    sbbVar.R.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = lbb.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = hi6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    sbbVar.Q.add(obj6);
                }
            }
            bm.f3(new Runnable(sbbVar) {
                public final sbb b;

                {
                    this.b = sbbVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    ebb[] ebbVarArr22 = ebbVarArr2;
                    sbb sbbVar2 = this.b;
                    sbbVar2.getClass();
                    switch (b2) {
                        case 0:
                            sbbVar2.r = ebbVarArr22[0];
                            sbbVar2.h = ebbVarArr22[1];
                            sbbVar2.e = ebbVarArr22[2];
                            sbbVar2.n = ebbVarArr22[3];
                            sbbVar2.d = ebbVarArr22[4];
                            sbbVar2.s = ebbVarArr22[5];
                            sbbVar2.w = ebbVarArr22[6];
                            sbbVar2.x = ebbVarArr22[7];
                            sbbVar2.y = ebbVarArr22[8];
                            sbbVar2.E = ebbVarArr22[9];
                            sbbVar2.F = ebbVarArr22[10];
                            sbbVar2.G = ebbVarArr22[11];
                            sbbVar2.i0(ebbVarArr22);
                            return;
                        default:
                            sbbVar2.d = ebbVarArr22[0];
                            sbbVar2.I = ebbVarArr22[1];
                            sbbVar2.J = ebbVarArr22[2];
                            sbbVar2.K = ebbVarArr22[3];
                            sbbVar2.L = ebbVarArr22[4];
                            sbbVar2.M = ebbVarArr22[5];
                            sbbVar2.e = ebbVarArr22[6];
                            sbbVar2.N = ebbVarArr22[7];
                            sbbVar2.i0(ebbVarArr22);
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
            if (((pbb) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((pbb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = lj7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new lab(this, (byte) 0));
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
            tL_getMegagroupStats.channel = lj7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = lj7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new lab(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            pbb pbbVar = (pbb) obj;
            ab7 f = this.D0.f(pbbVar.b());
            if (f != null) {
                pbbVar.b = f;
                arrayList.add(pbbVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    @Override
    public final boolean onFragmentCreate() {
        o9d o9dVar = this.G0;
        if (o9dVar != null) {
            o9dVar.a();
            this.G0 = null;
        }
        rv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        o9d o9dVar2 = new o9d(notificationCenter, this);
        o9dVar2.b(rv7.C);
        o9dVar2.b(rv7.V);
        o9dVar2.b(rv7.Y2);
        o9dVar2.b(rv7.C5);
        this.G0 = o9dVar2;
        bgb O1 = getMessagesController().O1();
        long j = this.b;
        ufb z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            m0();
        } else {
            lj7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        o9d o9dVar = this.G0;
        if (o9dVar != null) {
            o9dVar.a();
            this.G0 = null;
        }
        de[] deVarArr = this.h0;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
            deVarArr[0] = null;
        }
        ufb ufbVar = this.D0;
        if (ufbVar != null) {
            ufbVar.z(this.E0);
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
                aa2Var.i(cyb.v0(null, cyb.xj, false), cyb.v0(null, cyb.yj, false));
            }
            t0();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void p0(View view) {
        if (view instanceof dbb) {
            return;
        }
        if ((view instanceof zla) && !this.T.g1()) {
            Drawable background = view.getBackground();
            if (background instanceof lp2) {
                lp2 lp2Var = (lp2) background;
                if ((lp2Var.a instanceof ColorDrawable) && lp2Var.b != null) {
                    int v0 = cyb.v0(null, cyb.V6, false);
                    if (this.H0 == null || this.I0 != v0) {
                        this.I0 = v0;
                        this.H0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) lp2Var.a).setColor(cyb.v0(null, cyb.U6, false));
                    lp2Var.b.setColorFilter(this.H0);
                    view.invalidate();
                    return;
                }
            }
            lp2 lp2Var2 = new lp2(new ColorDrawable(cyb.v0(null, cyb.U6, false)), cyb.W0(org.telegram.messenger.a.b, 2131231235, cyb.V6), 0, 0);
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
            p55[] p55VarArr = this.r0;
            if (i2 < p55VarArr.length) {
                p55 p55Var = p55VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p55Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void r0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            p55 p55Var = this.r0[i];
            p55Var.K = max;
            p55Var.J = z;
            p55Var.invalidate();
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
        sab sabVar;
        sab sabVar2;
        sab sabVar3;
        sab sabVar4;
        sab sabVar5 = this.T;
        if (sabVar5 != null) {
            int childCount = sabVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                sabVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                p0(sabVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = sabVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                sabVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                p0(sabVar2.Y(i3));
                i3++;
            }
            int cachedChildCount = sabVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                sabVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                p0(sabVar3.R(i4));
                i4++;
            }
            int attachedScrapChildCount = sabVar3.getAttachedScrapChildCount();
            while (true) {
                sabVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                p0(sabVar4.Q(i));
                i++;
            }
            sabVar4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.a0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sbb.u0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
