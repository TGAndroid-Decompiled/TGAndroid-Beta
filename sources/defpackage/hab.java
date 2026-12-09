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
public final class hab extends e implements zu7 {
    public boolean A0;
    public boolean B0;
    public u9b C0;
    public keb D0;
    public t9b E;
    public int E0;
    public t9b F;
    public final fsa F0;
    public t9b G;
    public t7d G0;
    public dab H;
    public PorterDuffColorFilter H0;
    public t9b I;
    public int I0;
    public t9b J;
    public t9b K;
    public t9b L;
    public t9b M;
    public t9b N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public ca2 S;
    public h9b T;
    public ra6 U;
    public final hr V;
    public la9 W;
    public m9b X;
    public i9b Y;
    public gab Z;
    public TLRPC.ChatFull a;
    public wg0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public t9b d;
    public final boolean d0;
    public t9b e;
    public final boolean e0;
    public cab f;
    public long f0;
    public long g0;
    public t9b h;
    public final de[] h0;
    public f9b i0;
    public ei1 j0;
    public vk1 k0;
    public View l0;
    public FrameLayout m0;
    public t9b n;
    public nn0 n0;
    public final boolean o0;
    public fp6 p0;
    public FrameLayout q0;
    public t9b r;
    public y45[] r0;
    public t9b s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public t9b w;
    public final ArrayList w0;
    public t9b x;
    public final ArrayList x0;
    public t9b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public hab(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new hr(50);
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
        this.F0 = new fsa(this, (byte) 3);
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
        TLRPC.ChatFull N0 = xi7.s1(njc.t0).N0(chat.id);
        if (N0 != null && (N0.can_view_stats || N0.can_view_stars_revenue)) {
            return new hab(bundle);
        }
        return new tp0(-chat.id);
    }

    public static am1 f0(JSONObject jSONObject, int i, boolean z) {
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
                    am1Var.m = new kt4(jArr);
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
                    new kt4(jArr4);
                    return am1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static t9b g0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        t9b t9bVar = new t9b(str, i);
        t9bVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                am1 f0 = f0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                t9bVar.d = f0;
                if (f0 != null) {
                    f0.h = statsGraph.rate;
                }
                t9bVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (f0 == null || (jArr2 = f0.a) == null || jArr2.length < 2) {
                    t9bVar.l = true;
                }
                if (i == 4 && f0 != null && (jArr = f0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    t9bVar.e = new sya(f0, j);
                    t9bVar.c = j;
                    return t9bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            t9bVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return t9bVar;
    }

    public static void n0(t9b t9bVar, ArrayList arrayList, mxb mxbVar) {
        am1 am1Var;
        int i;
        if (t9bVar != null && (am1Var = t9bVar.d) != null) {
            ArrayList arrayList2 = am1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                zl1 zl1Var = (zl1) obj;
                int i3 = zl1Var.g;
                if (i3 >= 0) {
                    if (!nwb.f1(i3)) {
                        int i4 = zl1Var.g;
                        if (nwb.I == nwb.J) {
                            i = zl1Var.i;
                        } else {
                            i = zl1Var.h;
                        }
                        nwb.A1(i4, i, false);
                        nwb.fm[zl1Var.g] = zl1Var.h;
                    }
                    arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, zl1Var.g));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.p7));
        hashSet.add(Integer.valueOf(nwb.v6));
        hashSet.add(Integer.valueOf(nwb.u6));
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.gk));
        hashSet.add(Integer.valueOf(nwb.x6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.h5));
        hashSet.add(Integer.valueOf(nwb.Sj));
        hashSet.add(Integer.valueOf(nwb.Rj));
        hashSet.add(Integer.valueOf(nwb.Qj));
        hashSet.add(Integer.valueOf(nwb.Pj));
        hashSet.add(Integer.valueOf(nwb.Oj));
        hashSet.add(Integer.valueOf(nwb.Nj));
        hashSet.add(Integer.valueOf(nwb.j5));
        hashSet.add(Integer.valueOf(nwb.A6));
    }

    public final void c0() {
        gab gabVar = this.Z;
        if (gabVar != null) {
            gabVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof s9b) {
                ((s9b) childAt).b.u0.d(false, true);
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
        hab habVar = this;
        habVar.setHasOwnBackground(true);
        habVar.a0 = new wg0((iwb) null);
        xi7 s1 = xi7.s1(habVar.currentAccount);
        long j = habVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = xi7.s1(habVar.currentAccount).N0(j);
        if (N0 != null && N0.can_view_stats) {
            z = true;
        } else {
            z = false;
        }
        boolean R = we2.R(M0);
        if (N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(y45.c(context, habVar.resourceProvider, x45.K, 2131744482));
        }
        arrayList.add(y45.c(context, habVar.resourceProvider, x45.Q, 2131753149));
        if (z2) {
            arrayList.add(y45.c(context, habVar.resourceProvider, x45.R, 2131748142));
        }
        habVar.r0 = (y45[]) arrayList.toArray(new y45[0]);
        fp6 fp6Var = new fp6(context, habVar.resourceProvider);
        habVar.p0 = fp6Var;
        fp6Var.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        habVar.p0.setMaxWidth(bm.M(344.0f));
        habVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        habVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new g20((byte) 1));
        habVar.q0.addView(habVar.p0, k1f.e(-1, 72, 81));
        habVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            y45[] y45VarArr = habVar.r0;
            if (i3 >= y45VarArr.length) {
                break;
            }
            y45 y45Var = y45VarArr[i3];
            y45Var.setOnClickListener(new w0(habVar, i3, (byte) 28));
            habVar.p0.addView(habVar.r0[i3]);
            habVar.p0.j(y45Var, true, false);
            i3++;
        }
        habVar.i0 = new f9b(habVar, habVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            ei1 ei1Var = new ei1(habVar, -j, habVar.getResourceProvider());
            habVar.j0 = ei1Var;
            ei1Var.G.setCaptureSectionsDecoratorAllowed(true);
            habVar.glassEngine.b(habVar.j0.G);
        }
        if (z2) {
            Activity parentActivity = habVar.getParentActivity();
            int i4 = habVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            iwb resourceProvider = habVar.getResourceProvider();
            y35 y35Var = habVar.glassEngine;
            if (we2.V(M0) && N0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            vk1 vk1Var = new vk1(parentActivity, habVar, i4, j2, resourceProvider, y35Var, z4, N0.can_view_stars_revenue);
            habVar = habVar;
            habVar.k0 = vk1Var;
            vk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        habVar.i0.setAdapter(new g9b(habVar, z5, R, z2, frameLayout4));
        boolean z6 = habVar.o0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        habVar.c = z3;
        if (z3) {
            if (habVar.d0) {
                habVar.i0.setPosition(z5 ? 1 : 0);
            } else if (habVar.e0) {
                f9b f9bVar = habVar.i0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                f9bVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        habVar.p0(habVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(habVar.getParentActivity());
        frameLayout5.addView(habVar.i0, k1f.g());
        View view = new View(context);
        habVar.l0 = view;
        frameLayout5.addView(view, k1f.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        habVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(habVar.m0, k1f.g());
        frameLayout5.addView(habVar.simpleActionBar);
        if (habVar.c) {
            habVar.setBulletinDelegate(new zz((byte) 13));
            habVar.q0.setBackground(habVar.getBaseSimpleGlass().d(habVar.q0));
            frameLayout5.addView(habVar.q0, k1f.e(i, -2, 80));
        }
        habVar.fragmentView = frameLayout5;
        h9b h9bVar = new h9b(habVar, context);
        habVar.T = h9bVar;
        h9bVar.setCaptureSectionsDecoratorAllowed(true);
        habVar.T.setSections(true);
        habVar.T.setClipToPadding(false);
        habVar.glassEngine.b(habVar.T);
        habVar.T.y1();
        LinearLayout linearLayout = new LinearLayout(context);
        habVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        habVar.W = imageView;
        imageView.setAutoRepeat(true);
        habVar.W.f(2131624226, 120, 120, null);
        habVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i5 = nwb.Dj;
        lxb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(kh6.M0(2131748512, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = nwb.Ej;
        lxb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(kh6.M0(2131748511, null));
        textView2.setGravity(1);
        habVar.b0.addView(habVar.W, k1f.t(120, 120, 1, 0, 0, 0, 20));
        habVar.b0.addView(textView, k1f.t(-2, -2, 1, 0, 0, 0, 10));
        habVar.b0.addView(textView2, k1f.r(-2, -2, 1));
        frameLayout4.addView(habVar.b0, k1f.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        m9b m9bVar = habVar.X;
        if (m9bVar == null) {
            m9bVar = new m9b(habVar);
            habVar.X = m9bVar;
        }
        habVar.T.setAdapter(m9bVar);
        ra6 ra6Var = new ra6();
        habVar.U = ra6Var;
        habVar.T.setLayoutManager(ra6Var);
        habVar.Y = new je3();
        habVar.T.setItemAnimator(null);
        habVar.T.j(new c7b(habVar, (byte) 2));
        habVar.T.setOnItemClickListener(new lb9(habVar, (byte) 16));
        habVar.T.setOnItemLongClickListener(new e9b(habVar));
        frameLayout4.addView(habVar.T);
        habVar.S = new ca2(context, null, false, null);
        TLRPC.Chat M02 = habVar.getMessagesController().M0(Long.valueOf(j));
        habVar.S.setChatAvatar(M02);
        habVar.simpleActionBar.setBackButtonDrawable(new oe0(false));
        xta xtaVar = habVar.simpleActionBar;
        if (M02 == null) {
            str = "";
        } else {
            str = M02.title;
        }
        xtaVar.setTitle(str);
        habVar.simpleActionBar.setActionBarMenuOnItemClick(new vv8(habVar, (byte) 16));
        habVar.S.i(nwb.x0(null, i5, false), nwb.x0(null, i6, false));
        boolean z7 = habVar.B0;
        fsa fsaVar = habVar.F0;
        if (z7) {
            habVar.b0.setAlpha(0.0f);
            bm.g3(fsaVar, 500L);
            habVar.b0.setVisibility(0);
            habVar.T.setVisibility(8);
        } else {
            bm.r(fsaVar);
            habVar.b0.setVisibility(8);
            habVar.T.setVisibility(0);
        }
        qm0 c = habVar.getBaseSimpleGlass().c.c(habVar.p0, v2e.g(habVar.resourceProvider), false);
        js8.r(c, bm.M(28.0f), 7.666f);
        habVar.p0.setBackground(c);
        habVar.glassEngine.c(habVar.i0);
        nh0 baseSimpleGlass = habVar.getBaseSimpleGlass();
        f9b f9bVar2 = habVar.i0;
        xta xtaVar2 = habVar.simpleActionBar;
        iwb iwbVar = habVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = f9bVar2;
        baseSimpleGlass.a.c(f9bVar2);
        baseSimpleGlass.l(frameLayout5, xtaVar2, iwbVar);
        habVar.n0 = new nn0(0, new e9b(habVar), t63.h, 380L, false);
        vk1 vk1Var2 = habVar.k0;
        if (vk1Var2 != null) {
            nh0 baseSimpleGlass2 = habVar.getBaseSimpleGlass();
            View view2 = vk1Var2.a1.d;
            qm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(v2e.l(vk1Var2.n0));
            c2.r(bm.M(9.66f));
            c2.s(bm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = habVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            bm.E2(transactionTabs);
            habVar.m0.addView(transactionTabs, layoutParams);
            habVar.k0.setTabsPinnedChangedListener(new n7b(habVar, (byte) 1));
            habVar.n0.a(habVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new nd(habVar, (byte) 9));
        habVar.getBaseSimpleGlass().p = new tj3(habVar, frameLayout5, new fe(frameLayout5, (byte) 2), (byte) 1);
        habVar.getBaseSimpleGlass().o = null;
        habVar.simpleActionBar.setBackground(null);
        habVar.l0.setBackground(habVar.getBaseSimpleGlass().b(habVar.l0));
        bm.E2(habVar.S.e);
        frameLayout5.addView(habVar.S.e, k1f.e(42, 42, 53));
        habVar.d0();
        habVar.fragmentView.setBackgroundColor(habVar.getThemedColor(nwb.a7));
        habVar.C0 = new u9b(habVar.X, habVar.U);
        return habVar.fragmentView;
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
            t0();
        }
        if (this.c) {
            i = bm.M(72.0f);
        } else {
            i = 0;
        }
        bm.y3(this.S.e, 0, ((a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        h9b h9bVar = this.T;
        if (h9bVar != null) {
            yv5 yv5Var = this.mSystemInsets;
            nh0.i(h9bVar, yv5Var.b, yv5Var.d, currentActionBarHeight, i);
        }
        ei1 ei1Var = this.j0;
        if (ei1Var != null) {
            hf9 hf9Var = ei1Var.G;
            yv5 yv5Var2 = this.mSystemInsets;
            nh0.i(hf9Var, yv5Var2.b, yv5Var2.d, currentActionBarHeight, i);
        }
        vk1 vk1Var = this.k0;
        if (vk1Var != null) {
            yv5 yv5Var3 = this.mSystemInsets;
            int i2 = yv5Var3.b;
            int i3 = yv5Var3.d;
            vk1Var.U0 = i2;
            vk1Var.V0 = i3;
            vk1Var.W0 = i;
            int y = k10.y(48.0f, i2, -bm.M(8.0f));
            int y2 = k10.y(48.0f, i3, -bm.M(8.0f));
            gic gicVar = vk1Var.X0;
            bm.y3(gicVar, 0, y, 0, y2);
            gicVar.setPadding(gicVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - y, gicVar.getPaddingRight(), (i3 + i) - y2);
            vk1Var.A(-y, -y2);
            vk1Var.C();
            vk1Var.requestLayout();
            vk1Var.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        e eVar;
        e eVar2;
        e eVar3 = null;
        int i3 = 0;
        if (i == dv7.C5) {
            if (((keb) objArr[0]) == this.D0) {
                m0();
                r0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == dv7.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) nq1.o(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof eb2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) nq1.o(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) nq1.o(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof kw1) {
                        go0.f(eVar3, chat, true);
                        return;
                    }
                    return;
                }
                finishFragment();
                if (eVar2 instanceof ProfileActivity) {
                    go0.f(eVar2, chat, false);
                }
            }
        } else if (i == dv7.C) {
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
                    pa7 pa7Var = (pa7) arrayList2.get(i4);
                    int i5 = this.t0.get(pa7Var.f1(), -1);
                    if (i5 >= 0 && ((eab) arrayList.get(i5)).b() == pa7Var.f1()) {
                        if (pa7Var.Z) {
                            arrayList3.add((eab) arrayList.get(i5));
                        } else {
                            ((eab) arrayList.get(i5)).b = pa7Var;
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
                    eab eabVar = (eab) arrayList.get(i3);
                    if (eabVar.b == null) {
                        this.s0 = eabVar.b();
                        break;
                    } else {
                        arrayList4.add(eabVar);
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
        } else if (i == dv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.b && this.a == null) {
                this.a = chatFull;
                l0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        t9b t9bVar;
        t9b t9bVar2;
        c20 c20Var = new c20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new nxb(this.T, 0, new Class[]{cm1.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.j5));
        if (this.c0) {
            while (i < 6) {
                if (i == 0) {
                    t9bVar2 = this.d;
                } else if (i == 1) {
                    t9bVar2 = this.I;
                } else if (i == 2) {
                    t9bVar2 = this.J;
                } else if (i == 3) {
                    t9bVar2 = this.K;
                } else if (i == 4) {
                    t9bVar2 = this.L;
                } else {
                    t9bVar2 = this.M;
                }
                n0(t9bVar2, arrayList, c20Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    t9bVar = this.d;
                } else if (i == 1) {
                    t9bVar = this.h;
                } else if (i == 2) {
                    t9bVar = this.n;
                } else if (i == 3) {
                    t9bVar = this.r;
                } else if (i == 4) {
                    t9bVar = this.s;
                } else if (i == 5) {
                    t9bVar = this.w;
                } else if (i == 6) {
                    t9bVar = this.y;
                } else if (i == 7) {
                    t9bVar = this.e;
                } else if (i == 8) {
                    t9bVar = this.x;
                } else if (i == 9) {
                    t9bVar = this.E;
                } else if (i == 10) {
                    t9bVar = this.F;
                } else {
                    t9bVar = this.G;
                }
                n0(t9bVar, arrayList, c20Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void h0(t9b[] t9bVarArr) {
        m9b m9bVar = this.X;
        if (m9bVar != null) {
            m9bVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            bm.r(this.F0);
            this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new h39(this, (byte) 28));
            this.T.setVisibility(0);
            this.T.setAlpha(0.0f);
            this.T.animate().alpha(1.0f).setDuration(230L).start();
            for (t9b t9bVar : t9bVarArr) {
                if (t9bVar != null && t9bVar.d == null && t9bVar.f != null) {
                    t9bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new iq1(this, t9bVar, (byte) 1));
                }
            }
        }
    }

    public final void i0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new pa7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().l1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        bm.f3(new b9b(this, arrayList, (byte) 1));
    }

    @Override
    public final boolean isLightStatusBar() {
        if (vo2.h(nwb.x0(null, nwb.d6, false)) <= 0.699999988079071d) {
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
        f9b f9bVar;
        if (motionEvent != null && this.k0 != null && (f9bVar = this.i0) != null) {
            View currentView = f9bVar.getCurrentView();
            vk1 vk1Var = this.k0;
            if (currentView == vk1Var && vk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        f9b f9bVar2 = this.i0;
        if (f9bVar2 != null && (f9bVar2.b != 0 || f9bVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(TLObject tLObject) {
        final hab habVar;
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
            final t9b[] t9bVarArr = {g0(tL_broadcastStats.iv_interactions_graph, kh6.M0(2131749011, "IVInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.followers_graph, kh6.M0(2131750563, "FollowersChartTitle"), 0, false), g0(tL_broadcastStats.top_hours_graph, kh6.M0(2131743620, "TopHoursChartTitle"), 0, false), g0(tL_broadcastStats.interactions_graph, kh6.M0(2131743115, "ViewsAndSharesChartTitle"), 1, false), g0(tL_broadcastStats.growth_graph, kh6.M0(2131749113, "GrowthChartTitle"), 0, false), g0(tL_broadcastStats.views_by_source_graph, kh6.M0(2131743114, "ViewsBySourceChartTitle"), 2, false), g0(tL_broadcastStats.new_followers_by_source_graph, kh6.M0(2131748009, "NewFollowersBySourceChartTitle"), 2, false), g0(tL_broadcastStats.languages_graph, kh6.M0(2131748776, "LanguagesChartTitle"), 4, true), g0(tL_broadcastStats.mute_graph, kh6.M0(2131747586, "NotificationsChartTitle"), 0, false), g0(tL_broadcastStats.reactions_by_emotion_graph, kh6.M0(2131746051, "ReactionsByEmotionChartTitle"), 2, false), g0(tL_broadcastStats.story_interactions_graph, kh6.M0(2131744246, "StoryInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.story_reactions_by_emotion_graph, kh6.M0(2131744091, "StoryReactionsByEmotionChartTitle"), 2, false)};
            t9b t9bVar = t9bVarArr[2];
            if (t9bVar != null) {
                t9bVar.n = true;
            }
            ?? obj = new Object();
            uga a = cab.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = kh6.M0(2131746044, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.e;
            obj.r = ((Boolean) a.c).booleanValue();
            obj.s = ((Boolean) a.d).booleanValue();
            uga a2 = cab.a(tL_broadcastStats.reactions_per_story);
            obj.t = kh6.M0(2131746043, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.e;
            obj.w = ((Boolean) a2.c).booleanValue();
            obj.x = ((Boolean) a2.d).booleanValue();
            uga a3 = cab.a(tL_broadcastStats.views_per_story);
            obj.y = kh6.M0(2131743112, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.e;
            obj.B = ((Boolean) a3.c).booleanValue();
            obj.C = ((Boolean) a3.d).booleanValue();
            uga a4 = cab.a(tL_broadcastStats.shares_per_story);
            obj.D = kh6.M0(2131745061, "SharesPerStory");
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
            obj.a = kh6.M0(2131750563, "FollowersChartTitle");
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
            obj.i = kh6.M0(2131745062, "SharesPerPost");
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
            obj.e = kh6.M0(2131743113, "ViewsPerPost");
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
            obj.m = kh6.M0(2131751101, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = nq1.p(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            habVar = this;
            habVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            habVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            habVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = habVar.v0;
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
                    habVar.t0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    habVar.x0.add(obj2);
                    habVar.u0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            bm.f3(new b9b(habVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((eab) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                ml7 messagesStorage = habVar.getMessagesStorage();
                int i14 = habVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new jk7(messagesStorage, e1c.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -habVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            bm.f3(new Runnable(habVar) {
                public final hab b;

                {
                    this.b = habVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    t9b[] t9bVarArr2 = t9bVarArr;
                    hab habVar2 = this.b;
                    habVar2.getClass();
                    switch (b2) {
                        case 0:
                            habVar2.r = t9bVarArr2[0];
                            habVar2.h = t9bVarArr2[1];
                            habVar2.e = t9bVarArr2[2];
                            habVar2.n = t9bVarArr2[3];
                            habVar2.d = t9bVarArr2[4];
                            habVar2.s = t9bVarArr2[5];
                            habVar2.w = t9bVarArr2[6];
                            habVar2.x = t9bVarArr2[7];
                            habVar2.y = t9bVarArr2[8];
                            habVar2.E = t9bVarArr2[9];
                            habVar2.F = t9bVarArr2[10];
                            habVar2.G = t9bVarArr2[11];
                            habVar2.h0(t9bVarArr2);
                            return;
                        default:
                            habVar2.d = t9bVarArr2[0];
                            habVar2.I = t9bVarArr2[1];
                            habVar2.J = t9bVarArr2[2];
                            habVar2.K = t9bVarArr2[3];
                            habVar2.L = t9bVarArr2[4];
                            habVar2.M = t9bVarArr2[5];
                            habVar2.e = t9bVarArr2[6];
                            habVar2.N = t9bVarArr2[7];
                            habVar2.h0(t9bVarArr2);
                            return;
                    }
                }
            });
        } else {
            habVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            t9b g0 = g0(tL_megagroupStats.growth_graph, kh6.M0(2131749113, "GrowthChartTitle"), r10, r10);
            t9b g02 = g0(tL_megagroupStats.members_graph, kh6.M0(2131749165, "GroupMembersChartTitle"), r10, r10);
            t9b g03 = g0(tL_megagroupStats.new_members_by_source_graph, kh6.M0(2131748006, "NewMembersBySourceChartTitle"), 2, r10);
            t9b g04 = g0(tL_megagroupStats.languages_graph, kh6.M0(2131748353, "MembersLanguageChartTitle"), 4, true);
            t9b g05 = g0(tL_megagroupStats.messages_graph, kh6.M0(2131748197, "MessagesChartTitle"), 2, r10);
            t9b g06 = g0(tL_megagroupStats.actions_graph, kh6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            t9b g07 = g0(tL_megagroupStats.top_hours_graph, kh6.M0(2131743620, str), r10, r10);
            t9b g08 = g0(tL_megagroupStats.weekdays_graph, kh6.M0(2131743621, "TopDaysOfWeekChartTitle"), 4, r10);
            final t9b[] t9bVarArr2 = new t9b[8];
            t9bVarArr2[r10] = g0;
            t9bVarArr2[1] = g02;
            t9bVarArr2[2] = g03;
            t9bVarArr2[3] = g04;
            t9bVarArr2[4] = g05;
            t9bVarArr2[5] = g06;
            t9bVarArr2[6] = g07;
            t9bVarArr2[7] = g08;
            t9b t9bVar2 = t9bVarArr2[6];
            if (t9bVar2 != null) {
                t9bVar2.n = true;
            }
            t9b t9bVar3 = t9bVarArr2[7];
            if (t9bVar3 != null) {
                t9bVar3.o = true;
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
            obj3.a = kh6.M0(2131748352, "MembersOverviewTitle");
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
            obj3.i = kh6.M0(2131743117, "ViewingMembers");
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
            obj3.m = kh6.M0(2131746735, "PostingMembers");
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
            obj3.e = kh6.M0(2131748188, "MessagesOverview");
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
            habVar.H = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            habVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            habVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = habVar.O;
                    arrayList2 = habVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = aab.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(kh6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(kh6.a0("CharactersPerMessage", null, 2131752212, kh6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
                    obj5.a = aab.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(kh6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(kh6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(kh6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    habVar.R.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = aab.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = kh6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    habVar.Q.add(obj6);
                }
            }
            bm.f3(new Runnable(habVar) {
                public final hab b;

                {
                    this.b = habVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    t9b[] t9bVarArr22 = t9bVarArr2;
                    hab habVar2 = this.b;
                    habVar2.getClass();
                    switch (b2) {
                        case 0:
                            habVar2.r = t9bVarArr22[0];
                            habVar2.h = t9bVarArr22[1];
                            habVar2.e = t9bVarArr22[2];
                            habVar2.n = t9bVarArr22[3];
                            habVar2.d = t9bVarArr22[4];
                            habVar2.s = t9bVarArr22[5];
                            habVar2.w = t9bVarArr22[6];
                            habVar2.x = t9bVarArr22[7];
                            habVar2.y = t9bVarArr22[8];
                            habVar2.E = t9bVarArr22[9];
                            habVar2.F = t9bVarArr22[10];
                            habVar2.G = t9bVarArr22[11];
                            habVar2.h0(t9bVarArr22);
                            return;
                        default:
                            habVar2.d = t9bVarArr22[0];
                            habVar2.I = t9bVarArr22[1];
                            habVar2.J = t9bVarArr22[2];
                            habVar2.K = t9bVarArr22[3];
                            habVar2.L = t9bVarArr22[4];
                            habVar2.M = t9bVarArr22[5];
                            habVar2.e = t9bVarArr22[6];
                            habVar2.N = t9bVarArr22[7];
                            habVar2.h0(t9bVarArr22);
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
            if (((eab) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((eab) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = xi7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new a9b(this, (byte) 0));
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
            tL_getMegagroupStats.channel = xi7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = xi7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new a9b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            eab eabVar = (eab) obj;
            pa7 f = this.D0.f(eabVar.b());
            if (f != null) {
                eabVar.b = f;
                arrayList.add(eabVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    public final void o0(View view) {
        if (view instanceof s9b) {
            return;
        }
        if ((view instanceof ska) && !this.T.g1()) {
            Drawable background = view.getBackground();
            if (background instanceof zo2) {
                zo2 zo2Var = (zo2) background;
                if ((zo2Var.a instanceof ColorDrawable) && zo2Var.b != null) {
                    int x0 = nwb.x0(null, nwb.b7, false);
                    if (this.H0 == null || this.I0 != x0) {
                        this.I0 = x0;
                        this.H0 = new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) zo2Var.a).setColor(nwb.x0(null, nwb.a7, false));
                    zo2Var.b.setColorFilter(this.H0);
                    view.invalidate();
                    return;
                }
            }
            zo2 zo2Var2 = new zo2(new ColorDrawable(nwb.x0(null, nwb.a7, false)), nwb.X0(org.telegram.messenger.a.b, 2131231235, nwb.b7), 0, 0);
            zo2Var2.x = true;
            view.setBackground(zo2Var2);
        } else if (view instanceof cm1) {
            ((cm1) view).a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        t7d t7dVar = this.G0;
        if (t7dVar != null) {
            t7dVar.a();
            this.G0 = null;
        }
        dv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        t7d t7dVar2 = new t7d(notificationCenter, this);
        t7dVar2.b(dv7.C);
        t7dVar2.b(dv7.V);
        t7dVar2.b(dv7.Y2);
        t7dVar2.b(dv7.C5);
        this.G0 = t7dVar2;
        reb O1 = getMessagesController().O1();
        long j = this.b;
        keb z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            l0();
        } else {
            xi7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        t7d t7dVar = this.G0;
        if (t7dVar != null) {
            t7dVar.a();
            this.G0 = null;
        }
        de[] deVarArr = this.h0;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
            deVarArr[0] = null;
        }
        keb kebVar = this.D0;
        if (kebVar != null) {
            kebVar.z(this.E0);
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
            ca2 ca2Var = this.S;
            if (ca2Var != null) {
                ca2Var.i(nwb.x0(null, nwb.Dj, false), nwb.x0(null, nwb.Ej, false));
            }
            s0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void p0(int i, boolean z) {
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

    public final void q0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            y45 y45Var = this.r0[i];
            y45Var.K = max;
            y45Var.J = z;
            y45Var.invalidate();
        }
        this.p0.invalidate();
    }

    public final void r0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$CC.comparingLong(new zh((byte) 4))));
    }

    public final void s0() {
        h9b h9bVar;
        h9b h9bVar2;
        h9b h9bVar3;
        h9b h9bVar4;
        h9b h9bVar5 = this.T;
        if (h9bVar5 != null) {
            int childCount = h9bVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                h9bVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                o0(h9bVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = h9bVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                h9bVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                o0(h9bVar2.X(i3));
                i3++;
            }
            int cachedChildCount = h9bVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                h9bVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                o0(h9bVar3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = h9bVar3.getAttachedScrapChildCount();
            while (true) {
                h9bVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                o0(h9bVar4.P(i));
                i++;
            }
            h9bVar4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.a0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hab.t0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
