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
public final class l9b extends e implements ut7 {
    public boolean A0;
    public boolean B0;
    public y8b C0;
    public odb D0;
    public x8b E;
    public int E0;
    public x8b F;
    public final jra F0;
    public x8b G;
    public zfa G0;
    public h9b H;
    public PorterDuffColorFilter H0;
    public x8b I;
    public int I0;
    public x8b J;
    public x8b K;
    public x8b L;
    public x8b M;
    public x8b N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public y92 S;
    public l8b T;
    public l96 U;
    public final ar V;
    public g99 W;
    public q8b X;
    public m8b Y;
    public k9b Z;
    public TLRPC.ChatFull a;
    public rg0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public x8b d;
    public final boolean d0;
    public x8b e;
    public final boolean e0;
    public g9b f;
    public long f0;
    public long g0;
    public x8b h;
    public final wd[] h0;
    public j8b i0;
    public ai1 j0;
    public pk1 k0;
    public View l0;
    public FrameLayout m0;
    public x8b n;
    public in0 n0;
    public final boolean o0;
    public yn6 p0;
    public FrameLayout q0;
    public x8b r;
    public t35[] r0;
    public x8b s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public x8b w;
    public final ArrayList w0;
    public x8b x;
    public final ArrayList x0;
    public x8b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public l9b(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new ar(50);
        this.h0 = new wd[1];
        this.s0 = -1;
        this.t0 = new SparseIntArray();
        this.u0 = new SparseIntArray();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.B0 = true;
        this.F0 = new jra(this, (byte) 3);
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
        TLRPC.ChatFull N0 = qh7.s1(uic.t0).N0(chat.id);
        if (N0 != null && (N0.can_view_stats || N0.can_view_stars_revenue)) {
            return new l9b(bundle);
        }
        return new op0(-chat.id);
    }

    public static vl1 f0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new vl1(jSONObject);
        }
        if (i == 1) {
            return new vl1(jSONObject);
        }
        if (i == 2) {
            ?? vl1Var = new vl1(jSONObject);
            int length = ((ul1) vl1Var.d.get(0)).a.length;
            int size = vl1Var.d.size();
            vl1Var.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = vl1Var.l;
                if (i2 < length) {
                    jArr[i2] = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        long[] jArr2 = vl1Var.l;
                        jArr2[i2] = jArr2[i2] + ((ul1) vl1Var.d.get(i3)).a[i2];
                    }
                    i2++;
                } else {
                    vl1Var.m = new et4(jArr);
                    return vl1Var;
                }
            }
        } else if (i == 4) {
            ?? vl1Var2 = new vl1(jSONObject);
            if (z) {
                long[] jArr3 = new long[vl1Var2.d.size()];
                int[] iArr = new int[vl1Var2.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < vl1Var2.d.size(); i4++) {
                    int length2 = vl1Var2.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((ul1) vl1Var2.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < vl1Var2.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > vl1Var2.a.length / 2.0f) {
                        arrayList.add((ul1) vl1Var2.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    vl1Var2.d.remove((ul1) obj);
                }
            }
            int length3 = ((ul1) vl1Var2.d.get(0)).a.length;
            int size3 = vl1Var2.d.size();
            vl1Var2.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = vl1Var2.l;
                if (i8 < length3) {
                    jArr4[i8] = 0;
                    for (int i9 = 0; i9 < size3; i9++) {
                        long[] jArr5 = vl1Var2.l;
                        jArr5[i8] = jArr5[i8] + ((ul1) vl1Var2.d.get(i9)).a[i8];
                    }
                    i8++;
                } else {
                    new et4(jArr4);
                    return vl1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static x8b g0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        x8b x8bVar = new x8b(str, i);
        x8bVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                vl1 f0 = f0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                x8bVar.d = f0;
                if (f0 != null) {
                    f0.h = statsGraph.rate;
                }
                x8bVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (f0 == null || (jArr2 = f0.a) == null || jArr2.length < 2) {
                    x8bVar.l = true;
                }
                if (i == 4 && f0 != null && (jArr = f0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    x8bVar.e = new wxa(f0, j);
                    x8bVar.c = j;
                    return x8bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            x8bVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return x8bVar;
    }

    public static void n0(x8b x8bVar, ArrayList arrayList, rwb rwbVar) {
        vl1 vl1Var;
        int i;
        if (x8bVar != null && (vl1Var = x8bVar.d) != null) {
            ArrayList arrayList2 = vl1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                ul1 ul1Var = (ul1) obj;
                int i3 = ul1Var.g;
                if (i3 >= 0) {
                    if (!svb.f1(i3)) {
                        int i4 = ul1Var.g;
                        if (svb.I == svb.J) {
                            i = ul1Var.i;
                        } else {
                            i = ul1Var.h;
                        }
                        svb.A1(i4, i, false);
                        svb.fm[ul1Var.g] = ul1Var.h;
                    }
                    arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, ul1Var.g));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.p7));
        hashSet.add(Integer.valueOf(svb.v6));
        hashSet.add(Integer.valueOf(svb.u6));
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.gk));
        hashSet.add(Integer.valueOf(svb.x6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.h5));
        hashSet.add(Integer.valueOf(svb.Sj));
        hashSet.add(Integer.valueOf(svb.Rj));
        hashSet.add(Integer.valueOf(svb.Qj));
        hashSet.add(Integer.valueOf(svb.Pj));
        hashSet.add(Integer.valueOf(svb.Oj));
        hashSet.add(Integer.valueOf(svb.Nj));
        hashSet.add(Integer.valueOf(svb.j5));
        hashSet.add(Integer.valueOf(svb.A6));
    }

    public final void c0() {
        k9b k9bVar = this.Z;
        if (k9bVar != null) {
            k9bVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof w8b) {
                ((w8b) childAt).b.u0.d(false, true);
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
        l9b l9bVar = this;
        l9bVar.setHasOwnBackground(true);
        l9bVar.a0 = new rg0((nvb) null);
        qh7 s1 = qh7.s1(l9bVar.currentAccount);
        long j = l9bVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = qh7.s1(l9bVar.currentAccount).N0(j);
        if (N0 != null && N0.can_view_stats) {
            z = true;
        } else {
            z = false;
        }
        boolean R = se2.R(M0);
        if (N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(t35.c(context, l9bVar.resourceProvider, s35.K, 2131744491));
        }
        arrayList.add(t35.c(context, l9bVar.resourceProvider, s35.Q, 2131753149));
        if (z2) {
            arrayList.add(t35.c(context, l9bVar.resourceProvider, s35.R, 2131748151));
        }
        l9bVar.r0 = (t35[]) arrayList.toArray(new t35[0]);
        yn6 yn6Var = new yn6(context, l9bVar.resourceProvider);
        l9bVar.p0 = yn6Var;
        yn6Var.setPadding(ul.M(12.0f), ul.M(12.0f), ul.M(12.0f), ul.M(12.0f));
        l9bVar.p0.setMaxWidth(ul.M(344.0f));
        l9bVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        l9bVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new b20((byte) 1));
        l9bVar.q0.addView(l9bVar.p0, n0f.e(-1, 72, 81));
        l9bVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            t35[] t35VarArr = l9bVar.r0;
            if (i3 >= t35VarArr.length) {
                break;
            }
            t35 t35Var = t35VarArr[i3];
            t35Var.setOnClickListener(new w0(l9bVar, i3, (byte) 28));
            l9bVar.p0.addView(l9bVar.r0[i3]);
            l9bVar.p0.j(t35Var, true, false);
            i3++;
        }
        l9bVar.i0 = new j8b(l9bVar, l9bVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            ai1 ai1Var = new ai1(l9bVar, -j, l9bVar.getResourceProvider());
            l9bVar.j0 = ai1Var;
            ai1Var.G.setCaptureSectionsDecoratorAllowed(true);
            l9bVar.glassEngine.b(l9bVar.j0.G);
        }
        if (z2) {
            Activity parentActivity = l9bVar.getParentActivity();
            int i4 = l9bVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            nvb resourceProvider = l9bVar.getResourceProvider();
            t25 t25Var = l9bVar.glassEngine;
            if (se2.V(M0) && N0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            pk1 pk1Var = new pk1(parentActivity, l9bVar, i4, j2, resourceProvider, t25Var, z4, N0.can_view_stars_revenue);
            l9bVar = l9bVar;
            l9bVar.k0 = pk1Var;
            pk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        l9bVar.i0.setAdapter(new k8b(l9bVar, z5, R, z2, frameLayout4));
        boolean z6 = l9bVar.o0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        l9bVar.c = z3;
        if (z3) {
            if (l9bVar.d0) {
                l9bVar.i0.setPosition(z5 ? 1 : 0);
            } else if (l9bVar.e0) {
                j8b j8bVar = l9bVar.i0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                j8bVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        l9bVar.p0(l9bVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(l9bVar.getParentActivity());
        frameLayout5.addView(l9bVar.i0, n0f.g());
        View view = new View(context);
        l9bVar.l0 = view;
        frameLayout5.addView(view, n0f.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        l9bVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(l9bVar.m0, n0f.g());
        frameLayout5.addView(l9bVar.simpleActionBar);
        if (l9bVar.c) {
            l9bVar.setBulletinDelegate(new tz((byte) 13));
            l9bVar.q0.setBackground(l9bVar.getBaseSimpleGlass().d(l9bVar.q0));
            frameLayout5.addView(l9bVar.q0, n0f.e(i, -2, 80));
        }
        l9bVar.fragmentView = frameLayout5;
        l8b l8bVar = new l8b(l9bVar, context);
        l9bVar.T = l8bVar;
        l8bVar.setCaptureSectionsDecoratorAllowed(true);
        l9bVar.T.setSections(true);
        l9bVar.T.setClipToPadding(false);
        l9bVar.glassEngine.b(l9bVar.T);
        l9bVar.T.y1();
        LinearLayout linearLayout = new LinearLayout(context);
        l9bVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        l9bVar.W = imageView;
        imageView.setAutoRepeat(true);
        l9bVar.W.f(2131624226, 120, 120, null);
        l9bVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        int i5 = svb.Dj;
        qwb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(fg6.M0(2131748521, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = svb.Ej;
        qwb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(fg6.M0(2131748520, null));
        textView2.setGravity(1);
        l9bVar.b0.addView(l9bVar.W, n0f.t(120, 120, 1, 0, 0, 0, 20));
        l9bVar.b0.addView(textView, n0f.t(-2, -2, 1, 0, 0, 0, 10));
        l9bVar.b0.addView(textView2, n0f.r(-2, -2, 1));
        frameLayout4.addView(l9bVar.b0, n0f.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        q8b q8bVar = l9bVar.X;
        if (q8bVar == null) {
            q8bVar = new q8b(l9bVar);
            l9bVar.X = q8bVar;
        }
        l9bVar.T.setAdapter(q8bVar);
        l96 l96Var = new l96();
        l9bVar.U = l96Var;
        l9bVar.T.setLayoutManager(l96Var);
        l9bVar.Y = new ee3();
        l9bVar.T.setItemAnimator(null);
        l9bVar.T.j(new y6b(l9bVar, (byte) 1));
        l9bVar.T.setOnItemClickListener(new ua9(l9bVar, (byte) 15));
        l9bVar.T.setOnItemLongClickListener(new i8b(l9bVar));
        frameLayout4.addView(l9bVar.T);
        l9bVar.S = new y92(context, null, false, null);
        TLRPC.Chat M02 = l9bVar.getMessagesController().M0(Long.valueOf(j));
        l9bVar.S.setChatAvatar(M02);
        l9bVar.simpleActionBar.setBackButtonDrawable(new je0(false));
        ata ataVar = l9bVar.simpleActionBar;
        if (M02 == null) {
            str = "";
        } else {
            str = M02.title;
        }
        ataVar.setTitle(str);
        l9bVar.simpleActionBar.setActionBarMenuOnItemClick(new qu8(l9bVar, (byte) 16));
        l9bVar.S.i(svb.x0(null, i5, false), svb.x0(null, i6, false));
        boolean z7 = l9bVar.B0;
        jra jraVar = l9bVar.F0;
        if (z7) {
            l9bVar.b0.setAlpha(0.0f);
            ul.f3(jraVar, 500L);
            l9bVar.b0.setVisibility(0);
            l9bVar.T.setVisibility(8);
        } else {
            ul.r(jraVar);
            l9bVar.b0.setVisibility(8);
            l9bVar.T.setVisibility(0);
        }
        lm0 c = l9bVar.getBaseSimpleGlass().c.c(l9bVar.p0, c2e.g(l9bVar.resourceProvider), false);
        er8.r(c, ul.M(28.0f), 7.666f);
        l9bVar.p0.setBackground(c);
        l9bVar.glassEngine.c(l9bVar.i0);
        hh0 baseSimpleGlass = l9bVar.getBaseSimpleGlass();
        j8b j8bVar2 = l9bVar.i0;
        ata ataVar2 = l9bVar.simpleActionBar;
        nvb nvbVar = l9bVar.resourceProvider;
        baseSimpleGlass.m = frameLayout5;
        baseSimpleGlass.n = j8bVar2;
        baseSimpleGlass.a.c(j8bVar2);
        baseSimpleGlass.l(frameLayout5, ataVar2, nvbVar);
        l9bVar.n0 = new in0(0, new i8b(l9bVar), n63.h, 380L, false);
        pk1 pk1Var2 = l9bVar.k0;
        if (pk1Var2 != null) {
            hh0 baseSimpleGlass2 = l9bVar.getBaseSimpleGlass();
            View view2 = pk1Var2.a1.d;
            lm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(c2e.l(pk1Var2.n0));
            c2.r(ul.M(9.66f));
            c2.s(ul.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = l9bVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            ul.D2(transactionTabs);
            l9bVar.m0.addView(transactionTabs, layoutParams);
            l9bVar.k0.setTabsPinnedChangedListener(new kna(l9bVar, (byte) 25));
            l9bVar.n0.a(l9bVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new od(l9bVar, (byte) 8));
        l9bVar.getBaseSimpleGlass().o = new oj3(l9bVar, frameLayout5, new yd(frameLayout5, (byte) 2), (byte) 1);
        l9bVar.getBaseSimpleGlass().n = null;
        l9bVar.simpleActionBar.setBackground(null);
        l9bVar.l0.setBackground(l9bVar.getBaseSimpleGlass().b(l9bVar.l0));
        ul.D2(l9bVar.S.e);
        frameLayout5.addView(l9bVar.S.e, n0f.e(42, 42, 53));
        l9bVar.d0();
        l9bVar.fragmentView.setBackgroundColor(l9bVar.getThemedColor(svb.a7));
        l9bVar.C0 = new y8b(l9bVar.X, l9bVar.U);
        return l9bVar.fragmentView;
    }

    public final void d0() {
        int i;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.l0 != null) {
            int M = ul.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.l0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.l0.setLayoutParams(layoutParams);
            }
            t0();
        }
        if (this.c) {
            i = ul.M(72.0f);
        } else {
            i = 0;
        }
        ul.x3(this.S.e, 0, ((a.getCurrentActionBarHeight() - ul.M(42.0f)) / 2) + this.mSystemInsets.b, ul.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        l8b l8bVar = this.T;
        if (l8bVar != null) {
            uu5 uu5Var = this.mSystemInsets;
            hh0.i(l8bVar, uu5Var.b, uu5Var.d, currentActionBarHeight, i);
        }
        ai1 ai1Var = this.j0;
        if (ai1Var != null) {
            ce9 ce9Var = ai1Var.G;
            uu5 uu5Var2 = this.mSystemInsets;
            hh0.i(ce9Var, uu5Var2.b, uu5Var2.d, currentActionBarHeight, i);
        }
        pk1 pk1Var = this.k0;
        if (pk1Var != null) {
            uu5 uu5Var3 = this.mSystemInsets;
            int i2 = uu5Var3.b;
            int i3 = uu5Var3.d;
            pk1Var.U0 = i2;
            pk1Var.V0 = i3;
            pk1Var.W0 = i;
            int y = f10.y(48.0f, i2, -ul.M(8.0f));
            int y2 = f10.y(48.0f, i3, -ul.M(8.0f));
            mhc mhcVar = pk1Var.X0;
            ul.x3(mhcVar, 0, y, 0, y2);
            mhcVar.setPadding(mhcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - y, mhcVar.getPaddingRight(), (i3 + i) - y2);
            pk1Var.A(-y, -y2);
            pk1Var.C();
            pk1Var.requestLayout();
            pk1Var.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        e eVar;
        e eVar2;
        e eVar3 = null;
        int i3 = 0;
        if (i == yt7.C5) {
            if (((odb) objArr[0]) == this.D0) {
                m0();
                r0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == yt7.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) iq1.o(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof za2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) iq1.o(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) iq1.o(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof gw1) {
                        bo0.f(eVar3, chat, true);
                        return;
                    }
                    return;
                }
                finishFragment();
                if (eVar2 instanceof ProfileActivity) {
                    bo0.f(eVar2, chat, false);
                }
            }
        } else if (i == yt7.C) {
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
                    k97 k97Var = (k97) arrayList2.get(i4);
                    int i5 = this.t0.get(k97Var.f1(), -1);
                    if (i5 >= 0 && ((i9b) arrayList.get(i5)).b() == k97Var.f1()) {
                        if (k97Var.Z) {
                            arrayList3.add((i9b) arrayList.get(i5));
                        } else {
                            ((i9b) arrayList.get(i5)).b = k97Var;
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
                    i9b i9bVar = (i9b) arrayList.get(i3);
                    if (i9bVar.b == null) {
                        this.s0 = i9bVar.b();
                        break;
                    } else {
                        arrayList4.add(i9bVar);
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
        } else if (i == yt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.b && this.a == null) {
                this.a = chatFull;
                l0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        x8b x8bVar;
        x8b x8bVar2;
        x10 x10Var = new x10(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new swb(this.T, 0, new Class[]{xl1.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.j5));
        if (this.c0) {
            while (i < 6) {
                if (i == 0) {
                    x8bVar2 = this.d;
                } else if (i == 1) {
                    x8bVar2 = this.I;
                } else if (i == 2) {
                    x8bVar2 = this.J;
                } else if (i == 3) {
                    x8bVar2 = this.K;
                } else if (i == 4) {
                    x8bVar2 = this.L;
                } else {
                    x8bVar2 = this.M;
                }
                n0(x8bVar2, arrayList, x10Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    x8bVar = this.d;
                } else if (i == 1) {
                    x8bVar = this.h;
                } else if (i == 2) {
                    x8bVar = this.n;
                } else if (i == 3) {
                    x8bVar = this.r;
                } else if (i == 4) {
                    x8bVar = this.s;
                } else if (i == 5) {
                    x8bVar = this.w;
                } else if (i == 6) {
                    x8bVar = this.y;
                } else if (i == 7) {
                    x8bVar = this.e;
                } else if (i == 8) {
                    x8bVar = this.x;
                } else if (i == 9) {
                    x8bVar = this.E;
                } else if (i == 10) {
                    x8bVar = this.F;
                } else {
                    x8bVar = this.G;
                }
                n0(x8bVar, arrayList, x10Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void h0(x8b[] x8bVarArr) {
        q8b q8bVar = this.X;
        if (q8bVar != null) {
            q8bVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            ul.r(this.F0);
            this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new g59(this, (byte) 26));
            this.T.setVisibility(0);
            this.T.setAlpha(0.0f);
            this.T.animate().alpha(1.0f).setDuration(230L).start();
            for (x8b x8bVar : x8bVarArr) {
                if (x8bVar != null && x8bVar.d == null && x8bVar.f != null) {
                    x8bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new dq1(this, x8bVar, (byte) 1));
                }
            }
        }
    }

    public final void i0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new k97(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().l1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        ul.e3(new f8b(this, arrayList, (byte) 1));
    }

    @Override
    public final boolean isLightStatusBar() {
        if (qo2.h(svb.x0(null, svb.d6, false)) <= 0.699999988079071d) {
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
        j8b j8bVar;
        if (motionEvent != null && this.k0 != null && (j8bVar = this.i0) != null) {
            View currentView = j8bVar.getCurrentView();
            pk1 pk1Var = this.k0;
            if (currentView == pk1Var && pk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        j8b j8bVar2 = this.i0;
        if (j8bVar2 != null && (j8bVar2.b != 0 || j8bVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(TLObject tLObject) {
        final l9b l9bVar;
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
            final x8b[] x8bVarArr = {g0(tL_broadcastStats.iv_interactions_graph, fg6.M0(2131749020, "IVInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.followers_graph, fg6.M0(2131750563, "FollowersChartTitle"), 0, false), g0(tL_broadcastStats.top_hours_graph, fg6.M0(2131743629, "TopHoursChartTitle"), 0, false), g0(tL_broadcastStats.interactions_graph, fg6.M0(2131743124, "ViewsAndSharesChartTitle"), 1, false), g0(tL_broadcastStats.growth_graph, fg6.M0(2131749122, "GrowthChartTitle"), 0, false), g0(tL_broadcastStats.views_by_source_graph, fg6.M0(2131743123, "ViewsBySourceChartTitle"), 2, false), g0(tL_broadcastStats.new_followers_by_source_graph, fg6.M0(2131748018, "NewFollowersBySourceChartTitle"), 2, false), g0(tL_broadcastStats.languages_graph, fg6.M0(2131748785, "LanguagesChartTitle"), 4, true), g0(tL_broadcastStats.mute_graph, fg6.M0(2131747595, "NotificationsChartTitle"), 0, false), g0(tL_broadcastStats.reactions_by_emotion_graph, fg6.M0(2131746060, "ReactionsByEmotionChartTitle"), 2, false), g0(tL_broadcastStats.story_interactions_graph, fg6.M0(2131744255, "StoryInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.story_reactions_by_emotion_graph, fg6.M0(2131744100, "StoryReactionsByEmotionChartTitle"), 2, false)};
            x8b x8bVar = x8bVarArr[2];
            if (x8bVar != null) {
                x8bVar.n = true;
            }
            ?? obj = new Object();
            z6d a = g9b.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = fg6.M0(2131746053, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.c;
            obj.r = ((Boolean) a.d).booleanValue();
            obj.s = ((Boolean) a.e).booleanValue();
            z6d a2 = g9b.a(tL_broadcastStats.reactions_per_story);
            obj.t = fg6.M0(2131746052, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.c;
            obj.w = ((Boolean) a2.d).booleanValue();
            obj.x = ((Boolean) a2.e).booleanValue();
            z6d a3 = g9b.a(tL_broadcastStats.views_per_story);
            obj.y = fg6.M0(2131743121, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.c;
            obj.B = ((Boolean) a3.d).booleanValue();
            obj.C = ((Boolean) a3.e).booleanValue();
            z6d a4 = g9b.a(tL_broadcastStats.shares_per_story);
            obj.D = fg6.M0(2131745070, "SharesPerStory");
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
            obj.a = fg6.M0(2131750563, "FollowersChartTitle");
            obj.b = ul.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 != 0 && abs5 != 0.0f) {
                int i3 = (int) abs5;
                if (abs5 == i3) {
                    Locale locale = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str14 = "";
                    } else {
                        str14 = str2;
                    }
                    obj.c = (str14 + ul.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str13 = "";
                    } else {
                        str13 = str2;
                    }
                    obj.c = String.format(locale2, "%s (%.1f%s)", str13 + ul.p0(i2, 0), Float.valueOf(abs5), "%");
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
            obj.i = fg6.M0(2131745071, "SharesPerPost");
            obj.j = ul.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 != 0 && abs6 != 0.0f) {
                int i5 = (int) abs6;
                if (abs6 == i5) {
                    Locale locale3 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str12 = "";
                    } else {
                        str12 = str2;
                    }
                    obj.k = (str12 + ul.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    Locale locale4 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str11 = "";
                    } else {
                        str11 = str2;
                    }
                    obj.k = String.format(locale4, "%s (%.1f%s)", str11 + ul.p0(i4, 0), Float.valueOf(abs6), "%");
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
            obj.e = fg6.M0(2131743122, "ViewsPerPost");
            obj.f = ul.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 != 0 && abs7 != 0.0f) {
                int i7 = (int) abs7;
                if (abs7 == i7) {
                    Locale locale5 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str10 = "";
                    } else {
                        str10 = str2;
                    }
                    obj.g = (str10 + ul.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    Locale locale6 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str9 = "";
                    } else {
                        str9 = str2;
                    }
                    obj.g = String.format(locale6, "%s (%.1f%s)", str9 + ul.p0(i6, 0), Float.valueOf(abs7), "%");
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
            obj.m = fg6.M0(2131751101, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = iq1.p(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            l9bVar = this;
            l9bVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            l9bVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            l9bVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = l9bVar.v0;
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
                    l9bVar.t0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    l9bVar.x0.add(obj2);
                    l9bVar.u0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            ul.e3(new f8b(l9bVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((i9b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                gk7 messagesStorage = l9bVar.getMessagesStorage();
                int i14 = l9bVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new cj7(messagesStorage, k0c.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -l9bVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            ul.e3(new Runnable(l9bVar) {
                public final l9b b;

                {
                    this.b = l9bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    x8b[] x8bVarArr2 = x8bVarArr;
                    l9b l9bVar2 = this.b;
                    l9bVar2.getClass();
                    switch (b2) {
                        case 0:
                            l9bVar2.r = x8bVarArr2[0];
                            l9bVar2.h = x8bVarArr2[1];
                            l9bVar2.e = x8bVarArr2[2];
                            l9bVar2.n = x8bVarArr2[3];
                            l9bVar2.d = x8bVarArr2[4];
                            l9bVar2.s = x8bVarArr2[5];
                            l9bVar2.w = x8bVarArr2[6];
                            l9bVar2.x = x8bVarArr2[7];
                            l9bVar2.y = x8bVarArr2[8];
                            l9bVar2.E = x8bVarArr2[9];
                            l9bVar2.F = x8bVarArr2[10];
                            l9bVar2.G = x8bVarArr2[11];
                            l9bVar2.h0(x8bVarArr2);
                            return;
                        default:
                            l9bVar2.d = x8bVarArr2[0];
                            l9bVar2.I = x8bVarArr2[1];
                            l9bVar2.J = x8bVarArr2[2];
                            l9bVar2.K = x8bVarArr2[3];
                            l9bVar2.L = x8bVarArr2[4];
                            l9bVar2.M = x8bVarArr2[5];
                            l9bVar2.e = x8bVarArr2[6];
                            l9bVar2.N = x8bVarArr2[7];
                            l9bVar2.h0(x8bVarArr2);
                            return;
                    }
                }
            });
        } else {
            l9bVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            x8b g0 = g0(tL_megagroupStats.growth_graph, fg6.M0(2131749122, "GrowthChartTitle"), r10, r10);
            x8b g02 = g0(tL_megagroupStats.members_graph, fg6.M0(2131749174, "GroupMembersChartTitle"), r10, r10);
            x8b g03 = g0(tL_megagroupStats.new_members_by_source_graph, fg6.M0(2131748015, "NewMembersBySourceChartTitle"), 2, r10);
            x8b g04 = g0(tL_megagroupStats.languages_graph, fg6.M0(2131748362, "MembersLanguageChartTitle"), 4, true);
            x8b g05 = g0(tL_megagroupStats.messages_graph, fg6.M0(2131748206, "MessagesChartTitle"), 2, r10);
            x8b g06 = g0(tL_megagroupStats.actions_graph, fg6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            x8b g07 = g0(tL_megagroupStats.top_hours_graph, fg6.M0(2131743629, str), r10, r10);
            x8b g08 = g0(tL_megagroupStats.weekdays_graph, fg6.M0(2131743630, "TopDaysOfWeekChartTitle"), 4, r10);
            final x8b[] x8bVarArr2 = new x8b[8];
            x8bVarArr2[r10] = g0;
            x8bVarArr2[1] = g02;
            x8bVarArr2[2] = g03;
            x8bVarArr2[3] = g04;
            x8bVarArr2[4] = g05;
            x8bVarArr2[5] = g06;
            x8bVarArr2[6] = g07;
            x8bVarArr2[7] = g08;
            x8b x8bVar2 = x8bVarArr2[6];
            if (x8bVar2 != null) {
                x8bVar2.n = true;
            }
            x8b x8bVar3 = x8bVarArr2[7];
            if (x8bVar3 != null) {
                x8bVar3.o = true;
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
            obj3.a = fg6.M0(2131748361, "MembersOverviewTitle");
            obj3.b = ul.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 != 0 && abs != 0.0f) {
                int i16 = (int) abs;
                if (abs == i16) {
                    Locale locale8 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str7 = "";
                    } else {
                        str7 = str2;
                    }
                    obj3.c = (str7 + ul.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    Locale locale9 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    obj3.c = String.format(locale9, "%s (%.1f%s)", str6 + ul.p0(i15, 0), Float.valueOf(abs), "%");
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
            obj3.i = fg6.M0(2131743126, "ViewingMembers");
            obj3.j = ul.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 != 0 && abs2 != 0.0f) {
                Locale locale10 = Locale.ENGLISH;
                if (i17 <= 0) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                obj3.k = str5 + ul.p0(i17, 0);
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
            obj3.m = fg6.M0(2131746744, "PostingMembers");
            obj3.n = ul.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 != 0 && abs3 != 0.0f) {
                Locale locale11 = Locale.ENGLISH;
                if (i18 <= 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                obj3.o = str4 + ul.p0(i18, 0);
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
            obj3.e = fg6.M0(2131748197, "MessagesOverview");
            obj3.f = ul.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 != 0 && abs4 != 0.0f) {
                Locale locale12 = Locale.ENGLISH;
                if (i19 <= 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                obj3.g = str3 + ul.p0(i19, 0);
            } else {
                obj3.g = "";
            }
            if (i19 >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            obj3.h = z4;
            l9bVar.H = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            l9bVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            l9bVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = l9bVar.O;
                    arrayList2 = l9bVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = e9b.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(fg6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(fg6.a0("CharactersPerMessage", null, 2131752212, fg6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
                    obj5.a = e9b.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(fg6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(fg6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(fg6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    l9bVar.R.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = e9b.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = fg6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    l9bVar.Q.add(obj6);
                }
            }
            ul.e3(new Runnable(l9bVar) {
                public final l9b b;

                {
                    this.b = l9bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    x8b[] x8bVarArr22 = x8bVarArr2;
                    l9b l9bVar2 = this.b;
                    l9bVar2.getClass();
                    switch (b2) {
                        case 0:
                            l9bVar2.r = x8bVarArr22[0];
                            l9bVar2.h = x8bVarArr22[1];
                            l9bVar2.e = x8bVarArr22[2];
                            l9bVar2.n = x8bVarArr22[3];
                            l9bVar2.d = x8bVarArr22[4];
                            l9bVar2.s = x8bVarArr22[5];
                            l9bVar2.w = x8bVarArr22[6];
                            l9bVar2.x = x8bVarArr22[7];
                            l9bVar2.y = x8bVarArr22[8];
                            l9bVar2.E = x8bVarArr22[9];
                            l9bVar2.F = x8bVarArr22[10];
                            l9bVar2.G = x8bVarArr22[11];
                            l9bVar2.h0(x8bVarArr22);
                            return;
                        default:
                            l9bVar2.d = x8bVarArr22[0];
                            l9bVar2.I = x8bVarArr22[1];
                            l9bVar2.J = x8bVarArr22[2];
                            l9bVar2.K = x8bVarArr22[3];
                            l9bVar2.L = x8bVarArr22[4];
                            l9bVar2.M = x8bVarArr22[5];
                            l9bVar2.e = x8bVarArr22[6];
                            l9bVar2.N = x8bVarArr22[7];
                            l9bVar2.h0(x8bVarArr22);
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
            if (((i9b) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((i9b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = qh7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new e8b(this, (byte) 0));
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
            tL_getMegagroupStats.channel = qh7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = qh7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new e8b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            i9b i9bVar = (i9b) obj;
            k97 f = this.D0.f(i9bVar.b());
            if (f != null) {
                i9bVar.b = f;
                arrayList.add(i9bVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    public final void o0(View view) {
        if (view instanceof w8b) {
            return;
        }
        if ((view instanceof xja) && !this.T.g1()) {
            Drawable background = view.getBackground();
            if (background instanceof uo2) {
                uo2 uo2Var = (uo2) background;
                if ((uo2Var.a instanceof ColorDrawable) && uo2Var.b != null) {
                    int x0 = svb.x0(null, svb.b7, false);
                    if (this.H0 == null || this.I0 != x0) {
                        this.I0 = x0;
                        this.H0 = new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) uo2Var.a).setColor(svb.x0(null, svb.a7, false));
                    uo2Var.b.setColorFilter(this.H0);
                    view.invalidate();
                    return;
                }
            }
            uo2 uo2Var2 = new uo2(new ColorDrawable(svb.x0(null, svb.a7, false)), svb.X0(org.telegram.messenger.a.b, 2131231235, svb.b7), 0, 0);
            uo2Var2.x = true;
            view.setBackground(uo2Var2);
        } else if (view instanceof xl1) {
            ((xl1) view).a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        zfa zfaVar = this.G0;
        if (zfaVar != null) {
            zfaVar.a();
            this.G0 = null;
        }
        yt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zfa zfaVar2 = new zfa(notificationCenter, this);
        zfaVar2.b(yt7.C);
        zfaVar2.b(yt7.V);
        zfaVar2.b(yt7.Y2);
        zfaVar2.b(yt7.C5);
        this.G0 = zfaVar2;
        vdb O1 = getMessagesController().O1();
        long j = this.b;
        odb z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            l0();
        } else {
            qh7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        zfa zfaVar = this.G0;
        if (zfaVar != null) {
            zfaVar.a();
            this.G0 = null;
        }
        wd[] wdVarArr = this.h0;
        wd wdVar = wdVarArr[0];
        if (wdVar != null) {
            wdVar.dismiss();
            wdVarArr[0] = null;
        }
        odb odbVar = this.D0;
        if (odbVar != null) {
            odbVar.z(this.E0);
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
            y92 y92Var = this.S;
            if (y92Var != null) {
                y92Var.i(svb.x0(null, svb.Dj, false), svb.x0(null, svb.Ej, false));
            }
            s0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void p0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            t35[] t35VarArr = this.r0;
            if (i2 < t35VarArr.length) {
                t35 t35Var = t35VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                t35Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void q0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            t35 t35Var = this.r0[i];
            t35Var.K = max;
            t35Var.J = z;
            t35Var.invalidate();
        }
        this.p0.invalidate();
    }

    public final void r0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$CC.comparingLong(new th((byte) 4))));
    }

    public final void s0() {
        l8b l8bVar;
        l8b l8bVar2;
        l8b l8bVar3;
        l8b l8bVar4;
        l8b l8bVar5 = this.T;
        if (l8bVar5 != null) {
            int childCount = l8bVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                l8bVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                o0(l8bVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = l8bVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                l8bVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                o0(l8bVar2.X(i3));
                i3++;
            }
            int cachedChildCount = l8bVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                l8bVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                o0(l8bVar3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = l8bVar3.getAttachedScrapChildCount();
            while (true) {
                l8bVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                o0(l8bVar4.P(i));
                i++;
            }
            l8bVar4.getRecycledViewPool().a();
        }
        rg0 rg0Var = this.a0;
        if (rg0Var != null) {
            rg0Var.b = true;
        }
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l9b.t0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
