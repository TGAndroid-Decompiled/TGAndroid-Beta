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
public final class p7b extends e implements as7 {
    public boolean A0;
    public boolean B0;
    public c7b C0;
    public qbb D0;
    public b7b E;
    public int E0;
    public b7b F;
    public final ppa F0;
    public b7b G;
    public hea G0;
    public l7b H;
    public PorterDuffColorFilter H0;
    public b7b I;
    public int I0;
    public b7b J;
    public b7b K;
    public b7b L;
    public b7b M;
    public b7b N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public u92 S;
    public o6b T;
    public w86 U;
    public final vq V;
    public o79 W;
    public u6b X;
    public p6b Y;
    public o7b Z;
    public TLRPC.ChatFull a;
    public mg0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public b7b d;
    public final boolean d0;
    public b7b e;
    public final boolean e0;
    public k7b f;
    public long f0;
    public long g0;
    public b7b h;
    public final qd[] h0;
    public m6b i0;
    public vh1 j0;
    public kk1 k0;
    public View l0;
    public FrameLayout m0;
    public b7b n;
    public dn0 n0;
    public final boolean o0;
    public in6 p0;
    public FrameLayout q0;
    public b7b r;
    public f35[] r0;
    public b7b s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public b7b w;
    public final ArrayList w0;
    public b7b x;
    public final ArrayList x0;
    public b7b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public p7b(Bundle bundle) {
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
        this.F0 = new ppa(this, (byte) 4);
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
        TLRPC.ChatFull N0 = ah7.s1(ygc.t0).N0(chat.id);
        if (N0 != null && (N0.can_view_stats || N0.can_view_stars_revenue)) {
            return new p7b(bundle);
        }
        return new jp0(-chat.id);
    }

    public static ql1 f0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new ql1(jSONObject);
        }
        if (i == 1) {
            return new ql1(jSONObject);
        }
        if (i == 2) {
            ?? ql1Var = new ql1(jSONObject);
            int length = ((pl1) ql1Var.d.get(0)).a.length;
            int size = ql1Var.d.size();
            ql1Var.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = ql1Var.l;
                if (i2 < length) {
                    jArr[i2] = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        long[] jArr2 = ql1Var.l;
                        jArr2[i2] = jArr2[i2] + ((pl1) ql1Var.d.get(i3)).a[i2];
                    }
                    i2++;
                } else {
                    ql1Var.m = new em4(jArr);
                    return ql1Var;
                }
            }
        } else if (i == 4) {
            ?? ql1Var2 = new ql1(jSONObject);
            if (z) {
                long[] jArr3 = new long[ql1Var2.d.size()];
                int[] iArr = new int[ql1Var2.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < ql1Var2.d.size(); i4++) {
                    int length2 = ql1Var2.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((pl1) ql1Var2.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < ql1Var2.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > ql1Var2.a.length / 2.0f) {
                        arrayList.add((pl1) ql1Var2.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    ql1Var2.d.remove((pl1) obj);
                }
            }
            int length3 = ((pl1) ql1Var2.d.get(0)).a.length;
            int size3 = ql1Var2.d.size();
            ql1Var2.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = ql1Var2.l;
                if (i8 < length3) {
                    jArr4[i8] = 0;
                    for (int i9 = 0; i9 < size3; i9++) {
                        long[] jArr5 = ql1Var2.l;
                        jArr5[i8] = jArr5[i8] + ((pl1) ql1Var2.d.get(i9)).a[i8];
                    }
                    i8++;
                } else {
                    new em4(jArr4);
                    return ql1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static b7b g0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        b7b b7bVar = new b7b(str, i);
        b7bVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                ql1 f0 = f0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                b7bVar.d = f0;
                if (f0 != null) {
                    f0.h = statsGraph.rate;
                }
                b7bVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (f0 == null || (jArr2 = f0.a) == null || jArr2.length < 2) {
                    b7bVar.l = true;
                }
                if (i == 4 && f0 != null && (jArr = f0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    b7bVar.e = new awa(f0, j);
                    b7bVar.c = j;
                    return b7bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            b7bVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return b7bVar;
    }

    public static void n0(b7b b7bVar, ArrayList arrayList, vub vubVar) {
        ql1 ql1Var;
        int i;
        if (b7bVar != null && (ql1Var = b7bVar.d) != null) {
            ArrayList arrayList2 = ql1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                pl1 pl1Var = (pl1) obj;
                int i3 = pl1Var.g;
                if (i3 >= 0) {
                    if (!wtb.d1(i3)) {
                        int i4 = pl1Var.g;
                        if (wtb.I == wtb.J) {
                            i = pl1Var.i;
                        } else {
                            i = pl1Var.h;
                        }
                        wtb.y1(i4, i, false);
                        wtb.hm[pl1Var.g] = pl1Var.h;
                    }
                    arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, pl1Var.g));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.p7));
        hashSet.add(Integer.valueOf(wtb.v6));
        hashSet.add(Integer.valueOf(wtb.u6));
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.ik));
        hashSet.add(Integer.valueOf(wtb.x6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.h5));
        hashSet.add(Integer.valueOf(wtb.Uj));
        hashSet.add(Integer.valueOf(wtb.Tj));
        hashSet.add(Integer.valueOf(wtb.Sj));
        hashSet.add(Integer.valueOf(wtb.Rj));
        hashSet.add(Integer.valueOf(wtb.Qj));
        hashSet.add(Integer.valueOf(wtb.Pj));
        hashSet.add(Integer.valueOf(wtb.j5));
        hashSet.add(Integer.valueOf(wtb.A6));
    }

    public final void c0() {
        o7b o7bVar = this.Z;
        if (o7bVar != null) {
            o7bVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof a7b) {
                ((a7b) childAt).b.u0.d(false, true);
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
        p7b p7bVar = this;
        p7bVar.setHasOwnBackground(true);
        p7bVar.a0 = new mg0((stb) null);
        ah7 s1 = ah7.s1(p7bVar.currentAccount);
        long j = p7bVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = ah7.s1(p7bVar.currentAccount).N0(j);
        if (N0 != null && N0.can_view_stats) {
            z = true;
        } else {
            z = false;
        }
        boolean R = oe2.R(M0);
        if (N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(f35.c(context, p7bVar.resourceProvider, e35.K, 2131744533));
        }
        arrayList.add(f35.c(context, p7bVar.resourceProvider, e35.Q, 2131753148));
        if (z2) {
            arrayList.add(f35.c(context, p7bVar.resourceProvider, e35.R, 2131748150));
        }
        p7bVar.r0 = (f35[]) arrayList.toArray(new f35[0]);
        in6 in6Var = new in6(context, p7bVar.resourceProvider);
        p7bVar.p0 = in6Var;
        in6Var.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        p7bVar.p0.setMaxWidth(pl.M(344.0f));
        p7bVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        p7bVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new w10((byte) 1));
        p7bVar.q0.addView(p7bVar.p0, sye.e(-1, 72, 81));
        p7bVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            f35[] f35VarArr = p7bVar.r0;
            if (i3 >= f35VarArr.length) {
                break;
            }
            f35 f35Var = f35VarArr[i3];
            f35Var.setOnClickListener(new w0(p7bVar, i3, (byte) 27));
            p7bVar.p0.addView(p7bVar.r0[i3]);
            p7bVar.p0.j(f35Var, true, false);
            i3++;
        }
        p7bVar.i0 = new m6b(p7bVar, p7bVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            vh1 vh1Var = new vh1(p7bVar, -j, p7bVar.getResourceProvider());
            p7bVar.j0 = vh1Var;
            vh1Var.G.setCaptureSectionsDecoratorAllowed(true);
            p7bVar.glassEngine.b(p7bVar.j0.G);
        }
        if (z2) {
            Activity parentActivity = p7bVar.getParentActivity();
            int i4 = p7bVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            stb resourceProvider = p7bVar.getResourceProvider();
            f25 f25Var = p7bVar.glassEngine;
            if (oe2.V(M0) && N0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            kk1 kk1Var = new kk1(parentActivity, p7bVar, i4, j2, resourceProvider, f25Var, z4, N0.can_view_stars_revenue);
            p7bVar = p7bVar;
            p7bVar.k0 = kk1Var;
            kk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        p7bVar.i0.setAdapter(new n6b(p7bVar, z5, R, z2, frameLayout4));
        boolean z6 = p7bVar.o0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        p7bVar.c = z3;
        if (z3) {
            if (p7bVar.d0) {
                p7bVar.i0.setPosition(z5 ? 1 : 0);
            } else if (p7bVar.e0) {
                m6b m6bVar = p7bVar.i0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                m6bVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        p7bVar.p0(p7bVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(p7bVar.getParentActivity());
        frameLayout5.addView(p7bVar.i0, sye.g());
        View view = new View(context);
        p7bVar.l0 = view;
        frameLayout5.addView(view, sye.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        p7bVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(p7bVar.m0, sye.g());
        frameLayout5.addView(p7bVar.simpleActionBar);
        if (p7bVar.c) {
            p7bVar.setBulletinDelegate(new oz((byte) 13));
            p7bVar.q0.setBackground(p7bVar.getBaseSimpleGlass().d(p7bVar.q0));
            frameLayout5.addView(p7bVar.q0, sye.e(i, -2, 80));
        }
        p7bVar.fragmentView = frameLayout5;
        o6b o6bVar = new o6b(p7bVar, context);
        p7bVar.T = o6bVar;
        o6bVar.setCaptureSectionsDecoratorAllowed(true);
        p7bVar.T.setSections(true);
        p7bVar.T.setClipToPadding(false);
        p7bVar.glassEngine.b(p7bVar.T);
        p7bVar.T.y1();
        LinearLayout linearLayout = new LinearLayout(context);
        p7bVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        p7bVar.W = imageView;
        imageView.setAutoRepeat(true);
        p7bVar.W.f(2131624225, 120, 120, null);
        p7bVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        int i5 = wtb.Fj;
        uub.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(qf6.M0(2131748520, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = wtb.Gj;
        uub.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(qf6.M0(2131748519, null));
        textView2.setGravity(1);
        p7bVar.b0.addView(p7bVar.W, sye.t(120, 120, 1, 0, 0, 0, 20));
        p7bVar.b0.addView(textView, sye.t(-2, -2, 1, 0, 0, 0, 10));
        p7bVar.b0.addView(textView2, sye.r(-2, -2, 1));
        frameLayout4.addView(p7bVar.b0, sye.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        u6b u6bVar = p7bVar.X;
        if (u6bVar == null) {
            u6bVar = new u6b(p7bVar);
            p7bVar.X = u6bVar;
        }
        p7bVar.T.setAdapter(u6bVar);
        w86 w86Var = new w86();
        p7bVar.U = w86Var;
        p7bVar.T.setLayoutManager(w86Var);
        p7bVar.Y = new zd3();
        p7bVar.T.setItemAnimator(null);
        p7bVar.T.j(new q6b(p7bVar, (byte) 0));
        p7bVar.T.setOnItemClickListener(new d99(p7bVar, (byte) 15));
        p7bVar.T.setOnItemLongClickListener(new l6b(p7bVar));
        frameLayout4.addView(p7bVar.T);
        p7bVar.S = new u92(context, null, false, null);
        TLRPC.Chat M02 = p7bVar.getMessagesController().M0(Long.valueOf(j));
        p7bVar.S.setChatAvatar(M02);
        p7bVar.simpleActionBar.setBackButtonDrawable(new ee0(false));
        bra braVar = p7bVar.simpleActionBar;
        if (M02 == null) {
            str = "";
        } else {
            str = M02.title;
        }
        braVar.setTitle(str);
        p7bVar.simpleActionBar.setActionBarMenuOnItemClick(new bt8(p7bVar, (byte) 16));
        p7bVar.S.i(wtb.w0(null, i5, false), wtb.w0(null, i6, false));
        boolean z7 = p7bVar.B0;
        ppa ppaVar = p7bVar.F0;
        if (z7) {
            p7bVar.b0.setAlpha(0.0f);
            pl.f3(ppaVar, 500L);
            p7bVar.b0.setVisibility(0);
            p7bVar.T.setVisibility(8);
        } else {
            pl.r(ppaVar);
            p7bVar.b0.setVisibility(8);
            p7bVar.T.setVisibility(0);
        }
        hm0 c = p7bVar.getBaseSimpleGlass().c.c(p7bVar.p0, h0e.g(p7bVar.resourceProvider), false);
        op8.r(c, pl.M(28.0f), 7.666f);
        p7bVar.p0.setBackground(c);
        p7bVar.glassEngine.c(p7bVar.i0);
        dh0 baseSimpleGlass = p7bVar.getBaseSimpleGlass();
        m6b m6bVar2 = p7bVar.i0;
        bra braVar2 = p7bVar.simpleActionBar;
        stb stbVar = p7bVar.resourceProvider;
        baseSimpleGlass.m = frameLayout5;
        baseSimpleGlass.n = m6bVar2;
        baseSimpleGlass.a.c(m6bVar2);
        baseSimpleGlass.l(frameLayout5, braVar2, stbVar);
        p7bVar.n0 = new dn0(0, new l6b(p7bVar), k63.h, 380L, false);
        kk1 kk1Var2 = p7bVar.k0;
        if (kk1Var2 != null) {
            dh0 baseSimpleGlass2 = p7bVar.getBaseSimpleGlass();
            View view2 = kk1Var2.a1.d;
            hm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(h0e.l(kk1Var2.n0));
            c2.r(pl.M(9.66f));
            c2.s(pl.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = p7bVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            pl.D2(transactionTabs);
            p7bVar.m0.addView(transactionTabs, layoutParams);
            p7bVar.k0.setTabsPinnedChangedListener(new doa(p7bVar, (byte) 20));
            p7bVar.n0.a(p7bVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new ft1(p7bVar, (byte) 7));
        p7bVar.getBaseSimpleGlass().o = new jj3(p7bVar, frameLayout5, new sd(frameLayout5, (byte) 2), (byte) 1);
        p7bVar.getBaseSimpleGlass().n = null;
        p7bVar.simpleActionBar.setBackground(null);
        p7bVar.l0.setBackground(p7bVar.getBaseSimpleGlass().b(p7bVar.l0));
        pl.D2(p7bVar.S.e);
        frameLayout5.addView(p7bVar.S.e, sye.e(42, 42, 53));
        p7bVar.d0();
        p7bVar.fragmentView.setBackgroundColor(p7bVar.getThemedColor(wtb.a7));
        p7bVar.C0 = new c7b(p7bVar.X, p7bVar.U);
        return p7bVar.fragmentView;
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
        o6b o6bVar = this.T;
        if (o6bVar != null) {
            gu5 gu5Var = this.mSystemInsets;
            dh0.i(o6bVar, gu5Var.b, gu5Var.d, currentActionBarHeight, i);
        }
        vh1 vh1Var = this.j0;
        if (vh1Var != null) {
            mc9 mc9Var = vh1Var.G;
            gu5 gu5Var2 = this.mSystemInsets;
            dh0.i(mc9Var, gu5Var2.b, gu5Var2.d, currentActionBarHeight, i);
        }
        kk1 kk1Var = this.k0;
        if (kk1Var != null) {
            gu5 gu5Var3 = this.mSystemInsets;
            int i2 = gu5Var3.b;
            int i3 = gu5Var3.d;
            kk1Var.U0 = i2;
            kk1Var.V0 = i3;
            kk1Var.W0 = i;
            int y = a10.y(48.0f, i2, -pl.M(8.0f));
            int y2 = a10.y(48.0f, i3, -pl.M(8.0f));
            qfc qfcVar = kk1Var.X0;
            pl.x3(qfcVar, 0, y, 0, y2);
            qfcVar.setPadding(qfcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - y, qfcVar.getPaddingRight(), (i3 + i) - y2);
            kk1Var.A(-y, -y2);
            kk1Var.C();
            kk1Var.requestLayout();
            kk1Var.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        e eVar;
        e eVar2;
        e eVar3 = null;
        int i3 = 0;
        if (i == es7.A5) {
            if (((qbb) objArr[0]) == this.D0) {
                m0();
                r0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == es7.W2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) dq1.n(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof va2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) dq1.n(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) dq1.n(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof cw1) {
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
        } else if (i == es7.C) {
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
                    u87 u87Var = (u87) arrayList2.get(i4);
                    int i5 = this.t0.get(u87Var.f1(), -1);
                    if (i5 >= 0 && ((m7b) arrayList.get(i5)).b() == u87Var.f1()) {
                        if (u87Var.Z) {
                            arrayList3.add((m7b) arrayList.get(i5));
                        } else {
                            ((m7b) arrayList.get(i5)).b = u87Var;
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
                    m7b m7bVar = (m7b) arrayList.get(i3);
                    if (m7bVar.b == null) {
                        this.s0 = m7bVar.b();
                        break;
                    } else {
                        arrayList4.add(m7bVar);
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
        } else if (i == es7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.b && this.a == null) {
                this.a = chatFull;
                l0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        b7b b7bVar;
        b7b b7bVar2;
        s10 s10Var = new s10(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new wub(this.T, 0, new Class[]{sl1.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.j5));
        if (this.c0) {
            while (i < 6) {
                if (i == 0) {
                    b7bVar2 = this.d;
                } else if (i == 1) {
                    b7bVar2 = this.I;
                } else if (i == 2) {
                    b7bVar2 = this.J;
                } else if (i == 3) {
                    b7bVar2 = this.K;
                } else if (i == 4) {
                    b7bVar2 = this.L;
                } else {
                    b7bVar2 = this.M;
                }
                n0(b7bVar2, arrayList, s10Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    b7bVar = this.d;
                } else if (i == 1) {
                    b7bVar = this.h;
                } else if (i == 2) {
                    b7bVar = this.n;
                } else if (i == 3) {
                    b7bVar = this.r;
                } else if (i == 4) {
                    b7bVar = this.s;
                } else if (i == 5) {
                    b7bVar = this.w;
                } else if (i == 6) {
                    b7bVar = this.y;
                } else if (i == 7) {
                    b7bVar = this.e;
                } else if (i == 8) {
                    b7bVar = this.x;
                } else if (i == 9) {
                    b7bVar = this.E;
                } else if (i == 10) {
                    b7bVar = this.F;
                } else {
                    b7bVar = this.G;
                }
                n0(b7bVar, arrayList, s10Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void h0(b7b[] b7bVarArr) {
        u6b u6bVar = this.X;
        if (u6bVar != null) {
            u6bVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            pl.r(this.F0);
            this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new rb9(this, (byte) 22));
            this.T.setVisibility(0);
            this.T.setAlpha(0.0f);
            this.T.animate().alpha(1.0f).setDuration(230L).start();
            for (b7b b7bVar : b7bVarArr) {
                if (b7bVar != null && b7bVar.d == null && b7bVar.f != null) {
                    b7bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new yp1(this, b7bVar, (byte) 1));
                }
            }
        }
    }

    public final void i0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new u87(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().l1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        pl.e3(new i6b(this, arrayList, (byte) 1));
    }

    @Override
    public final boolean isLightStatusBar() {
        if (mo2.h(wtb.w0(null, wtb.d6, false)) <= 0.699999988079071d) {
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
        m6b m6bVar;
        if (motionEvent != null && this.k0 != null && (m6bVar = this.i0) != null) {
            View currentView = m6bVar.getCurrentView();
            kk1 kk1Var = this.k0;
            if (currentView == kk1Var && kk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        m6b m6bVar2 = this.i0;
        if (m6bVar2 != null && (m6bVar2.b != 0 || m6bVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(TLObject tLObject) {
        final p7b p7bVar;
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
            final b7b[] b7bVarArr = {g0(tL_broadcastStats.iv_interactions_graph, qf6.M0(2131749019, "IVInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.followers_graph, qf6.M0(2131750562, "FollowersChartTitle"), 0, false), g0(tL_broadcastStats.top_hours_graph, qf6.M0(2131743671, "TopHoursChartTitle"), 0, false), g0(tL_broadcastStats.interactions_graph, qf6.M0(2131743166, "ViewsAndSharesChartTitle"), 1, false), g0(tL_broadcastStats.growth_graph, qf6.M0(2131749121, "GrowthChartTitle"), 0, false), g0(tL_broadcastStats.views_by_source_graph, qf6.M0(2131743165, "ViewsBySourceChartTitle"), 2, false), g0(tL_broadcastStats.new_followers_by_source_graph, qf6.M0(2131748017, "NewFollowersBySourceChartTitle"), 2, false), g0(tL_broadcastStats.languages_graph, qf6.M0(2131748784, "LanguagesChartTitle"), 4, true), g0(tL_broadcastStats.mute_graph, qf6.M0(2131747634, "NotificationsChartTitle"), 0, false), g0(tL_broadcastStats.reactions_by_emotion_graph, qf6.M0(2131746099, "ReactionsByEmotionChartTitle"), 2, false), g0(tL_broadcastStats.story_interactions_graph, qf6.M0(2131744297, "StoryInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.story_reactions_by_emotion_graph, qf6.M0(2131744142, "StoryReactionsByEmotionChartTitle"), 2, false)};
            b7b b7bVar = b7bVarArr[2];
            if (b7bVar != null) {
                b7bVar.n = true;
            }
            ?? obj = new Object();
            d5d a = k7b.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = qf6.M0(2131746092, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.c;
            obj.r = ((Boolean) a.d).booleanValue();
            obj.s = ((Boolean) a.e).booleanValue();
            d5d a2 = k7b.a(tL_broadcastStats.reactions_per_story);
            obj.t = qf6.M0(2131746091, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.c;
            obj.w = ((Boolean) a2.d).booleanValue();
            obj.x = ((Boolean) a2.e).booleanValue();
            d5d a3 = k7b.a(tL_broadcastStats.views_per_story);
            obj.y = qf6.M0(2131743163, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.c;
            obj.B = ((Boolean) a3.d).booleanValue();
            obj.C = ((Boolean) a3.e).booleanValue();
            d5d a4 = k7b.a(tL_broadcastStats.shares_per_story);
            obj.D = qf6.M0(2131745110, "SharesPerStory");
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
            obj.a = qf6.M0(2131750562, "FollowersChartTitle");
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
            obj.i = qf6.M0(2131745111, "SharesPerPost");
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
            obj.e = qf6.M0(2131743164, "ViewsPerPost");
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
            obj.m = qf6.M0(2131751100, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = dq1.o(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            p7bVar = this;
            p7bVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            p7bVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            p7bVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = p7bVar.v0;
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
                    p7bVar.t0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    p7bVar.x0.add(obj2);
                    p7bVar.u0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            pl.e3(new i6b(p7bVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((m7b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                pj7 messagesStorage = p7bVar.getMessagesStorage();
                int i14 = p7bVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new mi7(messagesStorage, nyb.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -p7bVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            pl.e3(new Runnable(p7bVar) {
                public final p7b b;

                {
                    this.b = p7bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    b7b[] b7bVarArr2 = b7bVarArr;
                    p7b p7bVar2 = this.b;
                    p7bVar2.getClass();
                    switch (b2) {
                        case 0:
                            p7bVar2.r = b7bVarArr2[0];
                            p7bVar2.h = b7bVarArr2[1];
                            p7bVar2.e = b7bVarArr2[2];
                            p7bVar2.n = b7bVarArr2[3];
                            p7bVar2.d = b7bVarArr2[4];
                            p7bVar2.s = b7bVarArr2[5];
                            p7bVar2.w = b7bVarArr2[6];
                            p7bVar2.x = b7bVarArr2[7];
                            p7bVar2.y = b7bVarArr2[8];
                            p7bVar2.E = b7bVarArr2[9];
                            p7bVar2.F = b7bVarArr2[10];
                            p7bVar2.G = b7bVarArr2[11];
                            p7bVar2.h0(b7bVarArr2);
                            return;
                        default:
                            p7bVar2.d = b7bVarArr2[0];
                            p7bVar2.I = b7bVarArr2[1];
                            p7bVar2.J = b7bVarArr2[2];
                            p7bVar2.K = b7bVarArr2[3];
                            p7bVar2.L = b7bVarArr2[4];
                            p7bVar2.M = b7bVarArr2[5];
                            p7bVar2.e = b7bVarArr2[6];
                            p7bVar2.N = b7bVarArr2[7];
                            p7bVar2.h0(b7bVarArr2);
                            return;
                    }
                }
            });
        } else {
            p7bVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            b7b g0 = g0(tL_megagroupStats.growth_graph, qf6.M0(2131749121, "GrowthChartTitle"), r10, r10);
            b7b g02 = g0(tL_megagroupStats.members_graph, qf6.M0(2131749173, "GroupMembersChartTitle"), r10, r10);
            b7b g03 = g0(tL_megagroupStats.new_members_by_source_graph, qf6.M0(2131748014, "NewMembersBySourceChartTitle"), 2, r10);
            b7b g04 = g0(tL_megagroupStats.languages_graph, qf6.M0(2131748361, "MembersLanguageChartTitle"), 4, true);
            b7b g05 = g0(tL_megagroupStats.messages_graph, qf6.M0(2131748205, "MessagesChartTitle"), 2, r10);
            b7b g06 = g0(tL_megagroupStats.actions_graph, qf6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            b7b g07 = g0(tL_megagroupStats.top_hours_graph, qf6.M0(2131743671, str), r10, r10);
            b7b g08 = g0(tL_megagroupStats.weekdays_graph, qf6.M0(2131743672, "TopDaysOfWeekChartTitle"), 4, r10);
            final b7b[] b7bVarArr2 = new b7b[8];
            b7bVarArr2[r10] = g0;
            b7bVarArr2[1] = g02;
            b7bVarArr2[2] = g03;
            b7bVarArr2[3] = g04;
            b7bVarArr2[4] = g05;
            b7bVarArr2[5] = g06;
            b7bVarArr2[6] = g07;
            b7bVarArr2[7] = g08;
            b7b b7bVar2 = b7bVarArr2[6];
            if (b7bVar2 != null) {
                b7bVar2.n = true;
            }
            b7b b7bVar3 = b7bVarArr2[7];
            if (b7bVar3 != null) {
                b7bVar3.o = true;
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
            obj3.a = qf6.M0(2131748360, "MembersOverviewTitle");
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
            obj3.i = qf6.M0(2131743168, "ViewingMembers");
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
            obj3.m = qf6.M0(2131746783, "PostingMembers");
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
            obj3.e = qf6.M0(2131748196, "MessagesOverview");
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
            p7bVar.H = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            p7bVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            p7bVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = p7bVar.O;
                    arrayList2 = p7bVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = i7b.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(qf6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(qf6.a0("CharactersPerMessage", null, 2131752211, qf6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
                    obj5.a = i7b.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(qf6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(qf6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(qf6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    p7bVar.R.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = i7b.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = qf6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    p7bVar.Q.add(obj6);
                }
            }
            pl.e3(new Runnable(p7bVar) {
                public final p7b b;

                {
                    this.b = p7bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    b7b[] b7bVarArr22 = b7bVarArr2;
                    p7b p7bVar2 = this.b;
                    p7bVar2.getClass();
                    switch (b2) {
                        case 0:
                            p7bVar2.r = b7bVarArr22[0];
                            p7bVar2.h = b7bVarArr22[1];
                            p7bVar2.e = b7bVarArr22[2];
                            p7bVar2.n = b7bVarArr22[3];
                            p7bVar2.d = b7bVarArr22[4];
                            p7bVar2.s = b7bVarArr22[5];
                            p7bVar2.w = b7bVarArr22[6];
                            p7bVar2.x = b7bVarArr22[7];
                            p7bVar2.y = b7bVarArr22[8];
                            p7bVar2.E = b7bVarArr22[9];
                            p7bVar2.F = b7bVarArr22[10];
                            p7bVar2.G = b7bVarArr22[11];
                            p7bVar2.h0(b7bVarArr22);
                            return;
                        default:
                            p7bVar2.d = b7bVarArr22[0];
                            p7bVar2.I = b7bVarArr22[1];
                            p7bVar2.J = b7bVarArr22[2];
                            p7bVar2.K = b7bVarArr22[3];
                            p7bVar2.L = b7bVarArr22[4];
                            p7bVar2.M = b7bVarArr22[5];
                            p7bVar2.e = b7bVarArr22[6];
                            p7bVar2.N = b7bVarArr22[7];
                            p7bVar2.h0(b7bVarArr22);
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
            if (((m7b) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((m7b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = ah7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new h6b(this, (byte) 0));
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
            tL_getMegagroupStats.channel = ah7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = ah7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new h6b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            m7b m7bVar = (m7b) obj;
            u87 f = this.D0.f(m7bVar.b());
            if (f != null) {
                m7bVar.b = f;
                arrayList.add(m7bVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    public final void o0(View view) {
        if (view instanceof a7b) {
            return;
        }
        if ((view instanceof fia) && !this.T.g1()) {
            Drawable background = view.getBackground();
            if (background instanceof qo2) {
                qo2 qo2Var = (qo2) background;
                if ((qo2Var.a instanceof ColorDrawable) && qo2Var.b != null) {
                    int w0 = wtb.w0(null, wtb.b7, false);
                    if (this.H0 == null || this.I0 != w0) {
                        this.I0 = w0;
                        this.H0 = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) qo2Var.a).setColor(wtb.w0(null, wtb.a7, false));
                    qo2Var.b.setColorFilter(this.H0);
                    view.invalidate();
                    return;
                }
            }
            qo2 qo2Var2 = new qo2(new ColorDrawable(wtb.w0(null, wtb.a7, false)), wtb.W0(org.telegram.messenger.a.b, 2131231235, wtb.b7), 0, 0);
            qo2Var2.x = true;
            view.setBackground(qo2Var2);
        } else if (view instanceof sl1) {
            ((sl1) view).a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        hea heaVar = this.G0;
        if (heaVar != null) {
            heaVar.a();
            this.G0 = null;
        }
        es7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        hea heaVar2 = new hea(notificationCenter, this);
        heaVar2.b(es7.C);
        heaVar2.b(es7.T);
        heaVar2.b(es7.W2);
        heaVar2.b(es7.A5);
        this.G0 = heaVar2;
        xbb O1 = getMessagesController().O1();
        long j = this.b;
        qbb z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            l0();
        } else {
            ah7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        hea heaVar = this.G0;
        if (heaVar != null) {
            heaVar.a();
            this.G0 = null;
        }
        qd[] qdVarArr = this.h0;
        qd qdVar = qdVarArr[0];
        if (qdVar != null) {
            qdVar.dismiss();
            qdVarArr[0] = null;
        }
        qbb qbbVar = this.D0;
        if (qbbVar != null) {
            qbbVar.z(this.E0);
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
            u92 u92Var = this.S;
            if (u92Var != null) {
                u92Var.i(wtb.w0(null, wtb.Fj, false), wtb.w0(null, wtb.Gj, false));
            }
            s0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void p0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            f35[] f35VarArr = this.r0;
            if (i2 < f35VarArr.length) {
                f35 f35Var = f35VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                f35Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void q0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            f35 f35Var = this.r0[i];
            f35Var.K = max;
            f35Var.J = z;
            f35Var.invalidate();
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
        o6b o6bVar;
        o6b o6bVar2;
        o6b o6bVar3;
        o6b o6bVar4;
        o6b o6bVar5 = this.T;
        if (o6bVar5 != null) {
            int childCount = o6bVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                o6bVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                o0(o6bVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = o6bVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                o6bVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                o0(o6bVar2.X(i3));
                i3++;
            }
            int cachedChildCount = o6bVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                o6bVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                o0(o6bVar3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = o6bVar3.getAttachedScrapChildCount();
            while (true) {
                o6bVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                o0(o6bVar4.P(i));
                i++;
            }
            o6bVar4.getRecycledViewPool().a();
        }
        mg0 mg0Var = this.a0;
        if (mg0Var != null) {
            mg0Var.b = true;
        }
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p7b.t0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
