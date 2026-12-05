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
public final class c9b extends e implements nt7 {
    public boolean A0;
    public boolean B0;
    public p8b C0;
    public fdb D0;
    public o8b E;
    public int E0;
    public o8b F;
    public final wqa F0;
    public o8b G;
    public ofa G0;
    public y8b H;
    public PorterDuffColorFilter H0;
    public o8b I;
    public int I0;
    public o8b J;
    public o8b K;
    public o8b L;
    public o8b M;
    public o8b N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public t92 S;
    public c8b T;
    public g96 U;
    public final vq V;
    public x89 W;
    public h8b X;
    public d8b Y;
    public b9b Z;
    public TLRPC.ChatFull a;
    public mg0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public o8b d;
    public final boolean d0;
    public o8b e;
    public final boolean e0;
    public x8b f;
    public long f0;
    public long g0;
    public o8b h;
    public final qd[] h0;
    public a8b i0;
    public uh1 j0;
    public jk1 k0;
    public View l0;
    public FrameLayout m0;
    public o8b n;
    public dn0 n0;
    public final boolean o0;
    public sn6 p0;
    public FrameLayout q0;
    public o8b r;
    public n35[] r0;
    public o8b s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public o8b w;
    public final ArrayList w0;
    public o8b x;
    public final ArrayList x0;
    public o8b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public c9b(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new vq(50);
        this.h0 = new qd[1];
        this.s0 = -1;
        this.t0 = new SparseIntArray();
        this.u0 = new SparseIntArray();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.B0 = true;
        this.F0 = new wqa(this, (byte) 4);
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
        TLRPC.ChatFull N0 = kh7.s1(nic.t0).N0(chat.id);
        if (N0 != null && (N0.can_view_stats || N0.can_view_stars_revenue)) {
            return new c9b(bundle);
        }
        return new jp0(-chat.id);
    }

    public static pl1 f0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new pl1(jSONObject);
        }
        if (i == 1) {
            return new pl1(jSONObject);
        }
        if (i == 2) {
            ?? pl1Var = new pl1(jSONObject);
            int length = ((ol1) pl1Var.d.get(0)).a.length;
            int size = pl1Var.d.size();
            pl1Var.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = pl1Var.l;
                if (i2 < length) {
                    jArr[i2] = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        long[] jArr2 = pl1Var.l;
                        jArr2[i2] = jArr2[i2] + ((ol1) pl1Var.d.get(i3)).a[i2];
                    }
                    i2++;
                } else {
                    pl1Var.m = new nm4(jArr);
                    return pl1Var;
                }
            }
        } else if (i == 4) {
            ?? pl1Var2 = new pl1(jSONObject);
            if (z) {
                long[] jArr3 = new long[pl1Var2.d.size()];
                int[] iArr = new int[pl1Var2.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < pl1Var2.d.size(); i4++) {
                    int length2 = pl1Var2.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((ol1) pl1Var2.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < pl1Var2.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > pl1Var2.a.length / 2.0f) {
                        arrayList.add((ol1) pl1Var2.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    pl1Var2.d.remove((ol1) obj);
                }
            }
            int length3 = ((ol1) pl1Var2.d.get(0)).a.length;
            int size3 = pl1Var2.d.size();
            pl1Var2.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = pl1Var2.l;
                if (i8 < length3) {
                    jArr4[i8] = 0;
                    for (int i9 = 0; i9 < size3; i9++) {
                        long[] jArr5 = pl1Var2.l;
                        jArr5[i8] = jArr5[i8] + ((ol1) pl1Var2.d.get(i9)).a[i8];
                    }
                    i8++;
                } else {
                    new nm4(jArr4);
                    return pl1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static o8b g0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        o8b o8bVar = new o8b(str, i);
        o8bVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                pl1 f0 = f0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                o8bVar.d = f0;
                if (f0 != null) {
                    f0.h = statsGraph.rate;
                }
                o8bVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (f0 == null || (jArr2 = f0.a) == null || jArr2.length < 2) {
                    o8bVar.l = true;
                }
                if (i == 4 && f0 != null && (jArr = f0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    o8bVar.e = new nxa(f0, j);
                    o8bVar.c = j;
                    return o8bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            o8bVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return o8bVar;
    }

    public static void n0(o8b o8bVar, ArrayList arrayList, kwb kwbVar) {
        pl1 pl1Var;
        int i;
        if (o8bVar != null && (pl1Var = o8bVar.d) != null) {
            ArrayList arrayList2 = pl1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                ol1 ol1Var = (ol1) obj;
                int i3 = ol1Var.g;
                if (i3 >= 0) {
                    if (!lvb.d1(i3)) {
                        int i4 = ol1Var.g;
                        if (lvb.I == lvb.J) {
                            i = ol1Var.i;
                        } else {
                            i = ol1Var.h;
                        }
                        lvb.y1(i4, i, false);
                        lvb.hm[ol1Var.g] = ol1Var.h;
                    }
                    arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, ol1Var.g));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.p7));
        hashSet.add(Integer.valueOf(lvb.v6));
        hashSet.add(Integer.valueOf(lvb.u6));
        hashSet.add(Integer.valueOf(lvb.m6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.ik));
        hashSet.add(Integer.valueOf(lvb.x6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.h5));
        hashSet.add(Integer.valueOf(lvb.Uj));
        hashSet.add(Integer.valueOf(lvb.Tj));
        hashSet.add(Integer.valueOf(lvb.Sj));
        hashSet.add(Integer.valueOf(lvb.Rj));
        hashSet.add(Integer.valueOf(lvb.Qj));
        hashSet.add(Integer.valueOf(lvb.Pj));
        hashSet.add(Integer.valueOf(lvb.j5));
        hashSet.add(Integer.valueOf(lvb.A6));
    }

    public final void c0() {
        b9b b9bVar = this.Z;
        if (b9bVar != null) {
            b9bVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof n8b) {
                ((n8b) childAt).b.u0.d(false, true);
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
        c9b c9bVar = this;
        c9bVar.setHasOwnBackground(true);
        c9bVar.a0 = new mg0((hvb) null);
        kh7 s1 = kh7.s1(c9bVar.currentAccount);
        long j = c9bVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = kh7.s1(c9bVar.currentAccount).N0(j);
        if (N0 != null && N0.can_view_stats) {
            z = true;
        } else {
            z = false;
        }
        boolean R = ne2.R(M0);
        if (N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(n35.c(context, c9bVar.resourceProvider, m35.K, 2131744490));
        }
        arrayList.add(n35.c(context, c9bVar.resourceProvider, m35.Q, 2131753148));
        if (z2) {
            arrayList.add(n35.c(context, c9bVar.resourceProvider, m35.R, 2131748150));
        }
        c9bVar.r0 = (n35[]) arrayList.toArray(new n35[0]);
        sn6 sn6Var = new sn6(context, c9bVar.resourceProvider);
        c9bVar.p0 = sn6Var;
        sn6Var.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        c9bVar.p0.setMaxWidth(pl.M(344.0f));
        c9bVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        c9bVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new w10((byte) 1));
        c9bVar.q0.addView(c9bVar.p0, j0f.e(-1, 72, 81));
        c9bVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            n35[] n35VarArr = c9bVar.r0;
            if (i3 >= n35VarArr.length) {
                break;
            }
            n35 n35Var = n35VarArr[i3];
            n35Var.setOnClickListener(new w0(c9bVar, i3, (byte) 28));
            c9bVar.p0.addView(c9bVar.r0[i3]);
            c9bVar.p0.j(n35Var, true, false);
            i3++;
        }
        c9bVar.i0 = new a8b(c9bVar, c9bVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            uh1 uh1Var = new uh1(c9bVar, -j, c9bVar.getResourceProvider());
            c9bVar.j0 = uh1Var;
            uh1Var.G.setCaptureSectionsDecoratorAllowed(true);
            c9bVar.glassEngine.b(c9bVar.j0.G);
        }
        if (z2) {
            Activity parentActivity = c9bVar.getParentActivity();
            int i4 = c9bVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            hvb resourceProvider = c9bVar.getResourceProvider();
            n25 n25Var = c9bVar.glassEngine;
            if (ne2.V(M0) && N0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            jk1 jk1Var = new jk1(parentActivity, c9bVar, i4, j2, resourceProvider, n25Var, z4, N0.can_view_stars_revenue);
            c9bVar = c9bVar;
            c9bVar.k0 = jk1Var;
            jk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        c9bVar.i0.setAdapter(new b8b(c9bVar, z5, R, z2, frameLayout4));
        boolean z6 = c9bVar.o0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        c9bVar.c = z3;
        if (z3) {
            if (c9bVar.d0) {
                c9bVar.i0.setPosition(z5 ? 1 : 0);
            } else if (c9bVar.e0) {
                a8b a8bVar = c9bVar.i0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                a8bVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        c9bVar.p0(c9bVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(c9bVar.getParentActivity());
        frameLayout5.addView(c9bVar.i0, j0f.g());
        View view = new View(context);
        c9bVar.l0 = view;
        frameLayout5.addView(view, j0f.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        c9bVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(c9bVar.m0, j0f.g());
        frameLayout5.addView(c9bVar.simpleActionBar);
        if (c9bVar.c) {
            c9bVar.setBulletinDelegate(new oz((byte) 13));
            c9bVar.q0.setBackground(c9bVar.getBaseSimpleGlass().d(c9bVar.q0));
            frameLayout5.addView(c9bVar.q0, j0f.e(i, -2, 80));
        }
        c9bVar.fragmentView = frameLayout5;
        c8b c8bVar = new c8b(c9bVar, context);
        c9bVar.T = c8bVar;
        c8bVar.setCaptureSectionsDecoratorAllowed(true);
        c9bVar.T.setSections(true);
        c9bVar.T.setClipToPadding(false);
        c9bVar.glassEngine.b(c9bVar.T);
        c9bVar.T.x1();
        LinearLayout linearLayout = new LinearLayout(context);
        c9bVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        c9bVar.W = imageView;
        imageView.setAutoRepeat(true);
        c9bVar.W.f(2131624225, 120, 120, null);
        c9bVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        int i5 = lvb.Fj;
        jwb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(ag6.M0(2131748520, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = lvb.Gj;
        jwb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(ag6.M0(2131748519, null));
        textView2.setGravity(1);
        c9bVar.b0.addView(c9bVar.W, j0f.t(120, 120, 1, 0, 0, 0, 20));
        c9bVar.b0.addView(textView, j0f.t(-2, -2, 1, 0, 0, 0, 10));
        c9bVar.b0.addView(textView2, j0f.r(-2, -2, 1));
        frameLayout4.addView(c9bVar.b0, j0f.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        h8b h8bVar = c9bVar.X;
        if (h8bVar == null) {
            h8bVar = new h8b(c9bVar);
            c9bVar.X = h8bVar;
        }
        c9bVar.T.setAdapter(h8bVar);
        g96 g96Var = new g96();
        c9bVar.U = g96Var;
        c9bVar.T.setLayoutManager(g96Var);
        c9bVar.Y = new yd3();
        c9bVar.T.setItemAnimator(null);
        c9bVar.T.j(new p6b(c9bVar, (byte) 1));
        c9bVar.T.setOnItemClickListener(new la9(c9bVar, (byte) 15));
        c9bVar.T.setOnItemLongClickListener(new z7b(c9bVar));
        frameLayout4.addView(c9bVar.T);
        c9bVar.S = new t92(context, null, false, null);
        TLRPC.Chat M02 = c9bVar.getMessagesController().M0(Long.valueOf(j));
        c9bVar.S.setChatAvatar(M02);
        c9bVar.simpleActionBar.setBackButtonDrawable(new ee0(false));
        nsa nsaVar = c9bVar.simpleActionBar;
        if (M02 == null) {
            str = "";
        } else {
            str = M02.title;
        }
        nsaVar.setTitle(str);
        c9bVar.simpleActionBar.setActionBarMenuOnItemClick(new ku8(c9bVar, (byte) 16));
        c9bVar.S.i(lvb.w0(null, i5, false), lvb.w0(null, i6, false));
        boolean z7 = c9bVar.B0;
        wqa wqaVar = c9bVar.F0;
        if (z7) {
            c9bVar.b0.setAlpha(0.0f);
            pl.f3(wqaVar, 500L);
            c9bVar.b0.setVisibility(0);
            c9bVar.T.setVisibility(8);
        } else {
            pl.r(wqaVar);
            c9bVar.b0.setVisibility(8);
            c9bVar.T.setVisibility(0);
        }
        hm0 c = c9bVar.getBaseSimpleGlass().c.c(c9bVar.p0, x1e.g(c9bVar.resourceProvider), false);
        xq8.r(c, pl.M(28.0f), 7.666f);
        c9bVar.p0.setBackground(c);
        c9bVar.glassEngine.c(c9bVar.i0);
        dh0 baseSimpleGlass = c9bVar.getBaseSimpleGlass();
        a8b a8bVar2 = c9bVar.i0;
        nsa nsaVar2 = c9bVar.simpleActionBar;
        hvb hvbVar = c9bVar.resourceProvider;
        baseSimpleGlass.m = frameLayout5;
        baseSimpleGlass.n = a8bVar2;
        baseSimpleGlass.a.c(a8bVar2);
        baseSimpleGlass.l(frameLayout5, nsaVar2, hvbVar);
        c9bVar.n0 = new dn0(0, new z7b(c9bVar), j63.h, 380L, false);
        jk1 jk1Var2 = c9bVar.k0;
        if (jk1Var2 != null) {
            dh0 baseSimpleGlass2 = c9bVar.getBaseSimpleGlass();
            View view2 = jk1Var2.a1.d;
            hm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(x1e.l(jk1Var2.n0));
            c2.r(pl.M(9.66f));
            c2.s(pl.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = c9bVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            pl.D2(transactionTabs);
            c9bVar.m0.addView(transactionTabs, layoutParams);
            c9bVar.k0.setTabsPinnedChangedListener(new yma(c9bVar, (byte) 25));
            c9bVar.n0.a(c9bVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new et1(c9bVar, (byte) 7));
        c9bVar.getBaseSimpleGlass().o = new ij3(c9bVar, frameLayout5, new sd(frameLayout5, (byte) 2), (byte) 1);
        c9bVar.getBaseSimpleGlass().n = null;
        c9bVar.simpleActionBar.setBackground(null);
        c9bVar.l0.setBackground(c9bVar.getBaseSimpleGlass().b(c9bVar.l0));
        pl.D2(c9bVar.S.e);
        frameLayout5.addView(c9bVar.S.e, j0f.e(42, 42, 53));
        c9bVar.d0();
        c9bVar.fragmentView.setBackgroundColor(c9bVar.getThemedColor(lvb.a7));
        c9bVar.C0 = new p8b(c9bVar.X, c9bVar.U);
        return c9bVar.fragmentView;
    }

    public final void d0() {
        int i;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.l0 != null) {
            int M = pl.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.l0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.l0.setLayoutParams(layoutParams);
            }
            t0();
        }
        if (this.c) {
            i = pl.M(72.0f);
        } else {
            i = 0;
        }
        pl.x3(this.S.e, 0, ((a.getCurrentActionBarHeight() - pl.M(42.0f)) / 2) + this.mSystemInsets.b, pl.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        c8b c8bVar = this.T;
        if (c8bVar != null) {
            nu5 nu5Var = this.mSystemInsets;
            dh0.i(c8bVar, nu5Var.b, nu5Var.d, currentActionBarHeight, i);
        }
        uh1 uh1Var = this.j0;
        if (uh1Var != null) {
            td9 td9Var = uh1Var.G;
            nu5 nu5Var2 = this.mSystemInsets;
            dh0.i(td9Var, nu5Var2.b, nu5Var2.d, currentActionBarHeight, i);
        }
        jk1 jk1Var = this.k0;
        if (jk1Var != null) {
            nu5 nu5Var3 = this.mSystemInsets;
            int i2 = nu5Var3.b;
            int i3 = nu5Var3.d;
            jk1Var.U0 = i2;
            jk1Var.V0 = i3;
            jk1Var.W0 = i;
            int y = a10.y(48.0f, i2, -pl.M(8.0f));
            int y2 = a10.y(48.0f, i3, -pl.M(8.0f));
            fhc fhcVar = jk1Var.X0;
            pl.x3(fhcVar, 0, y, 0, y2);
            fhcVar.setPadding(fhcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - y, fhcVar.getPaddingRight(), (i3 + i) - y2);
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
        if (i == rt7.C5) {
            if (((fdb) objArr[0]) == this.D0) {
                m0();
                r0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == rt7.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) cq1.n(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof ua2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) cq1.n(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) cq1.n(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof bw1) {
                        wn0.f(eVar3, chat, true);
                        return;
                    }
                    return;
                }
                finishFragment();
                if (eVar2 instanceof ProfileActivity) {
                    wn0.f(eVar2, chat, false);
                }
            }
        } else if (i == rt7.C) {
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
                    e97 e97Var = (e97) arrayList2.get(i4);
                    int i5 = this.t0.get(e97Var.f1(), -1);
                    if (i5 >= 0 && ((z8b) arrayList.get(i5)).b() == e97Var.f1()) {
                        if (e97Var.Z) {
                            arrayList3.add((z8b) arrayList.get(i5));
                        } else {
                            ((z8b) arrayList.get(i5)).b = e97Var;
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
                    z8b z8bVar = (z8b) arrayList.get(i3);
                    if (z8bVar.b == null) {
                        this.s0 = z8bVar.b();
                        break;
                    } else {
                        arrayList4.add(z8bVar);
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
        } else if (i == rt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.b && this.a == null) {
                this.a = chatFull;
                l0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        o8b o8bVar;
        o8b o8bVar2;
        s10 s10Var = new s10(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new lwb(this.T, 0, new Class[]{rl1.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.j5));
        if (this.c0) {
            while (i < 6) {
                if (i == 0) {
                    o8bVar2 = this.d;
                } else if (i == 1) {
                    o8bVar2 = this.I;
                } else if (i == 2) {
                    o8bVar2 = this.J;
                } else if (i == 3) {
                    o8bVar2 = this.K;
                } else if (i == 4) {
                    o8bVar2 = this.L;
                } else {
                    o8bVar2 = this.M;
                }
                n0(o8bVar2, arrayList, s10Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    o8bVar = this.d;
                } else if (i == 1) {
                    o8bVar = this.h;
                } else if (i == 2) {
                    o8bVar = this.n;
                } else if (i == 3) {
                    o8bVar = this.r;
                } else if (i == 4) {
                    o8bVar = this.s;
                } else if (i == 5) {
                    o8bVar = this.w;
                } else if (i == 6) {
                    o8bVar = this.y;
                } else if (i == 7) {
                    o8bVar = this.e;
                } else if (i == 8) {
                    o8bVar = this.x;
                } else if (i == 9) {
                    o8bVar = this.E;
                } else if (i == 10) {
                    o8bVar = this.F;
                } else {
                    o8bVar = this.G;
                }
                n0(o8bVar, arrayList, s10Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void h0(o8b[] o8bVarArr) {
        h8b h8bVar = this.X;
        if (h8bVar != null) {
            h8bVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            pl.r(this.F0);
            this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new x49(this, (byte) 26));
            this.T.setVisibility(0);
            this.T.setAlpha(0.0f);
            this.T.animate().alpha(1.0f).setDuration(230L).start();
            for (o8b o8bVar : o8bVarArr) {
                if (o8bVar != null && o8bVar.d == null && o8bVar.f != null) {
                    o8bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new xp1(this, o8bVar, (byte) 1));
                }
            }
        }
    }

    public final void i0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new e97(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().l1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        pl.e3(new w7b(this, arrayList, (byte) 1));
    }

    @Override
    public final boolean isLightStatusBar() {
        if (mo2.h(lvb.w0(null, lvb.d6, false)) <= 0.699999988079071d) {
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
        a8b a8bVar;
        if (motionEvent != null && this.k0 != null && (a8bVar = this.i0) != null) {
            View currentView = a8bVar.getCurrentView();
            jk1 jk1Var = this.k0;
            if (currentView == jk1Var && jk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        a8b a8bVar2 = this.i0;
        if (a8bVar2 != null && (a8bVar2.b != 0 || a8bVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(TLObject tLObject) {
        final c9b c9bVar;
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
            final o8b[] o8bVarArr = {g0(tL_broadcastStats.iv_interactions_graph, ag6.M0(2131749019, "IVInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.followers_graph, ag6.M0(2131750562, "FollowersChartTitle"), 0, false), g0(tL_broadcastStats.top_hours_graph, ag6.M0(2131743628, "TopHoursChartTitle"), 0, false), g0(tL_broadcastStats.interactions_graph, ag6.M0(2131743123, "ViewsAndSharesChartTitle"), 1, false), g0(tL_broadcastStats.growth_graph, ag6.M0(2131749121, "GrowthChartTitle"), 0, false), g0(tL_broadcastStats.views_by_source_graph, ag6.M0(2131743122, "ViewsBySourceChartTitle"), 2, false), g0(tL_broadcastStats.new_followers_by_source_graph, ag6.M0(2131748017, "NewFollowersBySourceChartTitle"), 2, false), g0(tL_broadcastStats.languages_graph, ag6.M0(2131748784, "LanguagesChartTitle"), 4, true), g0(tL_broadcastStats.mute_graph, ag6.M0(2131747594, "NotificationsChartTitle"), 0, false), g0(tL_broadcastStats.reactions_by_emotion_graph, ag6.M0(2131746059, "ReactionsByEmotionChartTitle"), 2, false), g0(tL_broadcastStats.story_interactions_graph, ag6.M0(2131744254, "StoryInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.story_reactions_by_emotion_graph, ag6.M0(2131744099, "StoryReactionsByEmotionChartTitle"), 2, false)};
            o8b o8bVar = o8bVarArr[2];
            if (o8bVar != null) {
                o8bVar.n = true;
            }
            ?? obj = new Object();
            s6d a = x8b.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = ag6.M0(2131746052, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.c;
            obj.r = ((Boolean) a.d).booleanValue();
            obj.s = ((Boolean) a.e).booleanValue();
            s6d a2 = x8b.a(tL_broadcastStats.reactions_per_story);
            obj.t = ag6.M0(2131746051, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.c;
            obj.w = ((Boolean) a2.d).booleanValue();
            obj.x = ((Boolean) a2.e).booleanValue();
            s6d a3 = x8b.a(tL_broadcastStats.views_per_story);
            obj.y = ag6.M0(2131743120, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.c;
            obj.B = ((Boolean) a3.d).booleanValue();
            obj.C = ((Boolean) a3.e).booleanValue();
            s6d a4 = x8b.a(tL_broadcastStats.shares_per_story);
            obj.D = ag6.M0(2131745069, "SharesPerStory");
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
            obj.a = ag6.M0(2131750562, "FollowersChartTitle");
            obj.b = pl.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 != 0 && abs5 != 0.0f) {
                int i3 = (int) abs5;
                if (abs5 == i3) {
                    Locale locale = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str14 = "";
                    } else {
                        str14 = str2;
                    }
                    obj.c = (str14 + pl.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str13 = "";
                    } else {
                        str13 = str2;
                    }
                    obj.c = String.format(locale2, "%s (%.1f%s)", str13 + pl.p0(i2, 0), Float.valueOf(abs5), "%");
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
            obj.i = ag6.M0(2131745070, "SharesPerPost");
            obj.j = pl.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 != 0 && abs6 != 0.0f) {
                int i5 = (int) abs6;
                if (abs6 == i5) {
                    Locale locale3 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str12 = "";
                    } else {
                        str12 = str2;
                    }
                    obj.k = (str12 + pl.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    Locale locale4 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str11 = "";
                    } else {
                        str11 = str2;
                    }
                    obj.k = String.format(locale4, "%s (%.1f%s)", str11 + pl.p0(i4, 0), Float.valueOf(abs6), "%");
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
            obj.e = ag6.M0(2131743121, "ViewsPerPost");
            obj.f = pl.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 != 0 && abs7 != 0.0f) {
                int i7 = (int) abs7;
                if (abs7 == i7) {
                    Locale locale5 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str10 = "";
                    } else {
                        str10 = str2;
                    }
                    obj.g = (str10 + pl.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    Locale locale6 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str9 = "";
                    } else {
                        str9 = str2;
                    }
                    obj.g = String.format(locale6, "%s (%.1f%s)", str9 + pl.p0(i6, 0), Float.valueOf(abs7), "%");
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
            obj.m = ag6.M0(2131751100, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = cq1.o(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            c9bVar = this;
            c9bVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            c9bVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            c9bVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = c9bVar.v0;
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
                    c9bVar.t0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    c9bVar.x0.add(obj2);
                    c9bVar.u0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            pl.e3(new w7b(c9bVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((z8b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                ak7 messagesStorage = c9bVar.getMessagesStorage();
                int i14 = c9bVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new wi7(messagesStorage, d0c.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -c9bVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            pl.e3(new Runnable(c9bVar) {
                public final c9b b;

                {
                    this.b = c9bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    o8b[] o8bVarArr2 = o8bVarArr;
                    c9b c9bVar2 = this.b;
                    c9bVar2.getClass();
                    switch (b2) {
                        case 0:
                            c9bVar2.r = o8bVarArr2[0];
                            c9bVar2.h = o8bVarArr2[1];
                            c9bVar2.e = o8bVarArr2[2];
                            c9bVar2.n = o8bVarArr2[3];
                            c9bVar2.d = o8bVarArr2[4];
                            c9bVar2.s = o8bVarArr2[5];
                            c9bVar2.w = o8bVarArr2[6];
                            c9bVar2.x = o8bVarArr2[7];
                            c9bVar2.y = o8bVarArr2[8];
                            c9bVar2.E = o8bVarArr2[9];
                            c9bVar2.F = o8bVarArr2[10];
                            c9bVar2.G = o8bVarArr2[11];
                            c9bVar2.h0(o8bVarArr2);
                            return;
                        default:
                            c9bVar2.d = o8bVarArr2[0];
                            c9bVar2.I = o8bVarArr2[1];
                            c9bVar2.J = o8bVarArr2[2];
                            c9bVar2.K = o8bVarArr2[3];
                            c9bVar2.L = o8bVarArr2[4];
                            c9bVar2.M = o8bVarArr2[5];
                            c9bVar2.e = o8bVarArr2[6];
                            c9bVar2.N = o8bVarArr2[7];
                            c9bVar2.h0(o8bVarArr2);
                            return;
                    }
                }
            });
        } else {
            c9bVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            o8b g0 = g0(tL_megagroupStats.growth_graph, ag6.M0(2131749121, "GrowthChartTitle"), r10, r10);
            o8b g02 = g0(tL_megagroupStats.members_graph, ag6.M0(2131749173, "GroupMembersChartTitle"), r10, r10);
            o8b g03 = g0(tL_megagroupStats.new_members_by_source_graph, ag6.M0(2131748014, "NewMembersBySourceChartTitle"), 2, r10);
            o8b g04 = g0(tL_megagroupStats.languages_graph, ag6.M0(2131748361, "MembersLanguageChartTitle"), 4, true);
            o8b g05 = g0(tL_megagroupStats.messages_graph, ag6.M0(2131748205, "MessagesChartTitle"), 2, r10);
            o8b g06 = g0(tL_megagroupStats.actions_graph, ag6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            o8b g07 = g0(tL_megagroupStats.top_hours_graph, ag6.M0(2131743628, str), r10, r10);
            o8b g08 = g0(tL_megagroupStats.weekdays_graph, ag6.M0(2131743629, "TopDaysOfWeekChartTitle"), 4, r10);
            final o8b[] o8bVarArr2 = new o8b[8];
            o8bVarArr2[r10] = g0;
            o8bVarArr2[1] = g02;
            o8bVarArr2[2] = g03;
            o8bVarArr2[3] = g04;
            o8bVarArr2[4] = g05;
            o8bVarArr2[5] = g06;
            o8bVarArr2[6] = g07;
            o8bVarArr2[7] = g08;
            o8b o8bVar2 = o8bVarArr2[6];
            if (o8bVar2 != null) {
                o8bVar2.n = true;
            }
            o8b o8bVar3 = o8bVarArr2[7];
            if (o8bVar3 != null) {
                o8bVar3.o = true;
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
            obj3.a = ag6.M0(2131748360, "MembersOverviewTitle");
            obj3.b = pl.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 != 0 && abs != 0.0f) {
                int i16 = (int) abs;
                if (abs == i16) {
                    Locale locale8 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str7 = "";
                    } else {
                        str7 = str2;
                    }
                    obj3.c = (str7 + pl.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    Locale locale9 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    obj3.c = String.format(locale9, "%s (%.1f%s)", str6 + pl.p0(i15, 0), Float.valueOf(abs), "%");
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
            obj3.i = ag6.M0(2131743125, "ViewingMembers");
            obj3.j = pl.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 != 0 && abs2 != 0.0f) {
                Locale locale10 = Locale.ENGLISH;
                if (i17 <= 0) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                obj3.k = str5 + pl.p0(i17, 0);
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
            obj3.m = ag6.M0(2131746743, "PostingMembers");
            obj3.n = pl.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 != 0 && abs3 != 0.0f) {
                Locale locale11 = Locale.ENGLISH;
                if (i18 <= 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                obj3.o = str4 + pl.p0(i18, 0);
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
            obj3.e = ag6.M0(2131748196, "MessagesOverview");
            obj3.f = pl.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 != 0 && abs4 != 0.0f) {
                Locale locale12 = Locale.ENGLISH;
                if (i19 <= 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                obj3.g = str3 + pl.p0(i19, 0);
            } else {
                obj3.g = "";
            }
            if (i19 >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            obj3.h = z4;
            c9bVar.H = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            c9bVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            c9bVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = c9bVar.O;
                    arrayList2 = c9bVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = v8b.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(ag6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(ag6.a0("CharactersPerMessage", null, 2131752211, ag6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
                    obj5.a = v8b.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(ag6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(ag6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(ag6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    c9bVar.R.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = v8b.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = ag6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    c9bVar.Q.add(obj6);
                }
            }
            pl.e3(new Runnable(c9bVar) {
                public final c9b b;

                {
                    this.b = c9bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    o8b[] o8bVarArr22 = o8bVarArr2;
                    c9b c9bVar2 = this.b;
                    c9bVar2.getClass();
                    switch (b2) {
                        case 0:
                            c9bVar2.r = o8bVarArr22[0];
                            c9bVar2.h = o8bVarArr22[1];
                            c9bVar2.e = o8bVarArr22[2];
                            c9bVar2.n = o8bVarArr22[3];
                            c9bVar2.d = o8bVarArr22[4];
                            c9bVar2.s = o8bVarArr22[5];
                            c9bVar2.w = o8bVarArr22[6];
                            c9bVar2.x = o8bVarArr22[7];
                            c9bVar2.y = o8bVarArr22[8];
                            c9bVar2.E = o8bVarArr22[9];
                            c9bVar2.F = o8bVarArr22[10];
                            c9bVar2.G = o8bVarArr22[11];
                            c9bVar2.h0(o8bVarArr22);
                            return;
                        default:
                            c9bVar2.d = o8bVarArr22[0];
                            c9bVar2.I = o8bVarArr22[1];
                            c9bVar2.J = o8bVarArr22[2];
                            c9bVar2.K = o8bVarArr22[3];
                            c9bVar2.L = o8bVarArr22[4];
                            c9bVar2.M = o8bVarArr22[5];
                            c9bVar2.e = o8bVarArr22[6];
                            c9bVar2.N = o8bVarArr22[7];
                            c9bVar2.h0(o8bVarArr22);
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
            if (((z8b) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((z8b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = kh7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new v7b(this, (byte) 0));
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
            tL_getMegagroupStats.channel = kh7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = kh7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new v7b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            z8b z8bVar = (z8b) obj;
            e97 f = this.D0.f(z8bVar.b());
            if (f != null) {
                z8bVar.b = f;
                arrayList.add(z8bVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    public final void o0(View view) {
        if (view instanceof n8b) {
            return;
        }
        if ((view instanceof mja) && !this.T.f1()) {
            Drawable background = view.getBackground();
            if (background instanceof qo2) {
                qo2 qo2Var = (qo2) background;
                if ((qo2Var.a instanceof ColorDrawable) && qo2Var.b != null) {
                    int w0 = lvb.w0(null, lvb.b7, false);
                    if (this.H0 == null || this.I0 != w0) {
                        this.I0 = w0;
                        this.H0 = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) qo2Var.a).setColor(lvb.w0(null, lvb.a7, false));
                    qo2Var.b.setColorFilter(this.H0);
                    view.invalidate();
                    return;
                }
            }
            qo2 qo2Var2 = new qo2(new ColorDrawable(lvb.w0(null, lvb.a7, false)), lvb.W0(org.telegram.messenger.a.b, 2131231235, lvb.b7), 0, 0);
            qo2Var2.x = true;
            view.setBackground(qo2Var2);
        } else if (view instanceof rl1) {
            ((rl1) view).a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ofa ofaVar = this.G0;
        if (ofaVar != null) {
            ofaVar.a();
            this.G0 = null;
        }
        rt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        ofa ofaVar2 = new ofa(notificationCenter, this);
        ofaVar2.b(rt7.C);
        ofaVar2.b(rt7.V);
        ofaVar2.b(rt7.Y2);
        ofaVar2.b(rt7.C5);
        this.G0 = ofaVar2;
        mdb O1 = getMessagesController().O1();
        long j = this.b;
        fdb z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            l0();
        } else {
            kh7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ofa ofaVar = this.G0;
        if (ofaVar != null) {
            ofaVar.a();
            this.G0 = null;
        }
        qd[] qdVarArr = this.h0;
        qd qdVar = qdVarArr[0];
        if (qdVar != null) {
            qdVar.dismiss();
            qdVarArr[0] = null;
        }
        fdb fdbVar = this.D0;
        if (fdbVar != null) {
            fdbVar.z(this.E0);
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
            t92 t92Var = this.S;
            if (t92Var != null) {
                t92Var.i(lvb.w0(null, lvb.Fj, false), lvb.w0(null, lvb.Gj, false));
            }
            s0();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void p0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            n35[] n35VarArr = this.r0;
            if (i2 < n35VarArr.length) {
                n35 n35Var = n35VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                n35Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void q0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            n35 n35Var = this.r0[i];
            n35Var.K = max;
            n35Var.J = z;
            n35Var.invalidate();
        }
        this.p0.invalidate();
    }

    public final void r0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$CC.comparingLong(new nh((byte) 4))));
    }

    public final void s0() {
        c8b c8bVar;
        c8b c8bVar2;
        c8b c8bVar3;
        c8b c8bVar4;
        c8b c8bVar5 = this.T;
        if (c8bVar5 != null) {
            int childCount = c8bVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                c8bVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                o0(c8bVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = c8bVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                c8bVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                o0(c8bVar2.X(i3));
                i3++;
            }
            int cachedChildCount = c8bVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                c8bVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                o0(c8bVar3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = c8bVar3.getAttachedScrapChildCount();
            while (true) {
                c8bVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                o0(c8bVar4.P(i));
                i++;
            }
            c8bVar4.getRecycledViewPool().a();
        }
        mg0 mg0Var = this.a0;
        if (mg0Var != null) {
            mg0Var.b = true;
        }
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c9b.t0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
