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
public final class o7b extends e implements zr7 {
    public boolean A0;
    public boolean B0;
    public b7b C0;
    public pbb D0;
    public a7b E;
    public int E0;
    public a7b F;
    public final opa F0;
    public a7b G;
    public gea G0;
    public k7b H;
    public PorterDuffColorFilter H0;
    public a7b I;
    public int I0;
    public a7b J;
    public a7b K;
    public a7b L;
    public a7b M;
    public a7b N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public t92 S;
    public n6b T;
    public u86 U;
    public final uq V;
    public n79 W;
    public t6b X;
    public o6b Y;
    public n7b Z;
    public TLRPC.ChatFull a;
    public lg0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public a7b d;
    public final boolean d0;
    public a7b e;
    public final boolean e0;
    public j7b f;
    public long f0;
    public long g0;
    public a7b h;
    public final pd[] h0;
    public l6b i0;
    public uh1 j0;
    public jk1 k0;
    public View l0;
    public FrameLayout m0;
    public a7b n;
    public cn0 n0;
    public final boolean o0;
    public gn6 p0;
    public FrameLayout q0;
    public a7b r;
    public d35[] r0;
    public a7b s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public a7b w;
    public final ArrayList w0;
    public a7b x;
    public final ArrayList x0;
    public a7b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public o7b(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new uq(50);
        this.h0 = new pd[1];
        this.s0 = -1;
        this.t0 = new SparseIntArray();
        this.u0 = new SparseIntArray();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.B0 = true;
        this.F0 = new opa(this, (byte) 4);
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
        TLRPC.ChatFull N0 = yg7.s1(xgc.t0).N0(chat.id);
        if (N0 != null && (N0.can_view_stats || N0.can_view_stars_revenue)) {
            return new o7b(bundle);
        }
        return new ip0(-chat.id);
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
                    pl1Var.m = new dm4(jArr);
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
                    new dm4(jArr4);
                    return pl1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static a7b g0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        a7b a7bVar = new a7b(str, i);
        a7bVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                pl1 f0 = f0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                a7bVar.d = f0;
                if (f0 != null) {
                    f0.h = statsGraph.rate;
                }
                a7bVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (f0 == null || (jArr2 = f0.a) == null || jArr2.length < 2) {
                    a7bVar.l = true;
                }
                if (i == 4 && f0 != null && (jArr = f0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    a7bVar.e = new zva(f0, j);
                    a7bVar.c = j;
                    return a7bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            a7bVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return a7bVar;
    }

    public static void n0(a7b a7bVar, ArrayList arrayList, vub vubVar) {
        pl1 pl1Var;
        int i;
        if (a7bVar != null && (pl1Var = a7bVar.d) != null) {
            ArrayList arrayList2 = pl1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                ol1 ol1Var = (ol1) obj;
                int i3 = ol1Var.g;
                if (i3 >= 0) {
                    if (!wtb.d1(i3)) {
                        int i4 = ol1Var.g;
                        if (wtb.I == wtb.J) {
                            i = ol1Var.i;
                        } else {
                            i = ol1Var.h;
                        }
                        wtb.y1(i4, i, false);
                        wtb.hm[ol1Var.g] = ol1Var.h;
                    }
                    arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, ol1Var.g));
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
        n7b n7bVar = this.Z;
        if (n7bVar != null) {
            n7bVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof z6b) {
                ((z6b) childAt).b.u0.d(false, true);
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
        o7b o7bVar = this;
        o7bVar.setHasOwnBackground(true);
        o7bVar.a0 = new lg0((rtb) null);
        yg7 s1 = yg7.s1(o7bVar.currentAccount);
        long j = o7bVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = yg7.s1(o7bVar.currentAccount).N0(j);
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
            arrayList.add(d35.c(context, o7bVar.resourceProvider, c35.K, 2131744535));
        }
        arrayList.add(d35.c(context, o7bVar.resourceProvider, c35.Q, 2131753148));
        if (z2) {
            arrayList.add(d35.c(context, o7bVar.resourceProvider, c35.R, 2131748150));
        }
        o7bVar.r0 = (d35[]) arrayList.toArray(new d35[0]);
        gn6 gn6Var = new gn6(context, o7bVar.resourceProvider);
        o7bVar.p0 = gn6Var;
        gn6Var.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
        o7bVar.p0.setMaxWidth(ol.M(344.0f));
        o7bVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        o7bVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new v10((byte) 1));
        o7bVar.q0.addView(o7bVar.p0, sye.e(-1, 72, 81));
        o7bVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            d35[] d35VarArr = o7bVar.r0;
            if (i3 >= d35VarArr.length) {
                break;
            }
            d35 d35Var = d35VarArr[i3];
            d35Var.setOnClickListener(new w0(o7bVar, i3, (byte) 27));
            o7bVar.p0.addView(o7bVar.r0[i3]);
            o7bVar.p0.j(d35Var, true, false);
            i3++;
        }
        o7bVar.i0 = new l6b(o7bVar, o7bVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            uh1 uh1Var = new uh1(o7bVar, -j, o7bVar.getResourceProvider());
            o7bVar.j0 = uh1Var;
            uh1Var.G.setCaptureSectionsDecoratorAllowed(true);
            o7bVar.glassEngine.b(o7bVar.j0.G);
        }
        if (z2) {
            Activity parentActivity = o7bVar.getParentActivity();
            int i4 = o7bVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            rtb resourceProvider = o7bVar.getResourceProvider();
            d25 d25Var = o7bVar.glassEngine;
            if (ne2.V(M0) && N0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            jk1 jk1Var = new jk1(parentActivity, o7bVar, i4, j2, resourceProvider, d25Var, z4, N0.can_view_stars_revenue);
            o7bVar = o7bVar;
            o7bVar.k0 = jk1Var;
            jk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        o7bVar.i0.setAdapter(new m6b(o7bVar, z5, R, z2, frameLayout4));
        boolean z6 = o7bVar.o0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        o7bVar.c = z3;
        if (z3) {
            if (o7bVar.d0) {
                o7bVar.i0.setPosition(z5 ? 1 : 0);
            } else if (o7bVar.e0) {
                l6b l6bVar = o7bVar.i0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                l6bVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        o7bVar.p0(o7bVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(o7bVar.getParentActivity());
        frameLayout5.addView(o7bVar.i0, sye.g());
        View view = new View(context);
        o7bVar.l0 = view;
        frameLayout5.addView(view, sye.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        o7bVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(o7bVar.m0, sye.g());
        frameLayout5.addView(o7bVar.simpleActionBar);
        if (o7bVar.c) {
            o7bVar.setBulletinDelegate(new nz((byte) 13));
            o7bVar.q0.setBackground(o7bVar.getBaseSimpleGlass().d(o7bVar.q0));
            frameLayout5.addView(o7bVar.q0, sye.e(i, -2, 80));
        }
        o7bVar.fragmentView = frameLayout5;
        n6b n6bVar = new n6b(o7bVar, context);
        o7bVar.T = n6bVar;
        n6bVar.setCaptureSectionsDecoratorAllowed(true);
        o7bVar.T.setSections(true);
        o7bVar.T.setClipToPadding(false);
        o7bVar.glassEngine.b(o7bVar.T);
        o7bVar.T.y1();
        LinearLayout linearLayout = new LinearLayout(context);
        o7bVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        o7bVar.W = imageView;
        imageView.setAutoRepeat(true);
        o7bVar.W.f(2131624225, 120, 120, null);
        o7bVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        int i5 = wtb.Fj;
        uub.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(of6.M0(2131748520, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = wtb.Gj;
        uub.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(of6.M0(2131748519, null));
        textView2.setGravity(1);
        o7bVar.b0.addView(o7bVar.W, sye.t(120, 120, 1, 0, 0, 0, 20));
        o7bVar.b0.addView(textView, sye.t(-2, -2, 1, 0, 0, 0, 10));
        o7bVar.b0.addView(textView2, sye.r(-2, -2, 1));
        frameLayout4.addView(o7bVar.b0, sye.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        t6b t6bVar = o7bVar.X;
        if (t6bVar == null) {
            t6bVar = new t6b(o7bVar);
            o7bVar.X = t6bVar;
        }
        o7bVar.T.setAdapter(t6bVar);
        u86 u86Var = new u86();
        o7bVar.U = u86Var;
        o7bVar.T.setLayoutManager(u86Var);
        o7bVar.Y = new yd3();
        o7bVar.T.setItemAnimator(null);
        o7bVar.T.j(new p6b(o7bVar, (byte) 0));
        o7bVar.T.setOnItemClickListener(new c99(o7bVar, (byte) 15));
        o7bVar.T.setOnItemLongClickListener(new k6b(o7bVar));
        frameLayout4.addView(o7bVar.T);
        o7bVar.S = new t92(context, null, false, null);
        TLRPC.Chat M02 = o7bVar.getMessagesController().M0(Long.valueOf(j));
        o7bVar.S.setChatAvatar(M02);
        o7bVar.simpleActionBar.setBackButtonDrawable(new de0(false));
        ara araVar = o7bVar.simpleActionBar;
        if (M02 == null) {
            str = "";
        } else {
            str = M02.title;
        }
        araVar.setTitle(str);
        o7bVar.simpleActionBar.setActionBarMenuOnItemClick(new at8(o7bVar, (byte) 16));
        o7bVar.S.i(wtb.w0(null, i5, false), wtb.w0(null, i6, false));
        boolean z7 = o7bVar.B0;
        opa opaVar = o7bVar.F0;
        if (z7) {
            o7bVar.b0.setAlpha(0.0f);
            ol.e3(opaVar, 500L);
            o7bVar.b0.setVisibility(0);
            o7bVar.T.setVisibility(8);
        } else {
            ol.r(opaVar);
            o7bVar.b0.setVisibility(8);
            o7bVar.T.setVisibility(0);
        }
        gm0 c = o7bVar.getBaseSimpleGlass().c.c(o7bVar.p0, h0e.g(o7bVar.resourceProvider), false);
        np8.r(c, ol.M(28.0f), 7.666f);
        o7bVar.p0.setBackground(c);
        o7bVar.glassEngine.c(o7bVar.i0);
        ch0 baseSimpleGlass = o7bVar.getBaseSimpleGlass();
        l6b l6bVar2 = o7bVar.i0;
        ara araVar2 = o7bVar.simpleActionBar;
        rtb rtbVar = o7bVar.resourceProvider;
        baseSimpleGlass.m = frameLayout5;
        baseSimpleGlass.n = l6bVar2;
        baseSimpleGlass.a.c(l6bVar2);
        baseSimpleGlass.l(frameLayout5, araVar2, rtbVar);
        o7bVar.n0 = new cn0(0, new k6b(o7bVar), j63.h, 380L, false);
        jk1 jk1Var2 = o7bVar.k0;
        if (jk1Var2 != null) {
            ch0 baseSimpleGlass2 = o7bVar.getBaseSimpleGlass();
            View view2 = jk1Var2.a1.d;
            gm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(h0e.l(jk1Var2.n0));
            c2.r(ol.M(9.66f));
            c2.s(ol.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = o7bVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            ol.C2(transactionTabs);
            o7bVar.m0.addView(transactionTabs, layoutParams);
            o7bVar.k0.setTabsPinnedChangedListener(new eoa(o7bVar, (byte) 19));
            o7bVar.n0.a(o7bVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new et1(o7bVar, (byte) 7));
        o7bVar.getBaseSimpleGlass().o = new ij3(o7bVar, frameLayout5, new rd(frameLayout5, (byte) 2), (byte) 1);
        o7bVar.getBaseSimpleGlass().n = null;
        o7bVar.simpleActionBar.setBackground(null);
        o7bVar.l0.setBackground(o7bVar.getBaseSimpleGlass().b(o7bVar.l0));
        ol.C2(o7bVar.S.e);
        frameLayout5.addView(o7bVar.S.e, sye.e(42, 42, 53));
        o7bVar.d0();
        o7bVar.fragmentView.setBackgroundColor(o7bVar.getThemedColor(wtb.a7));
        o7bVar.C0 = new b7b(o7bVar.X, o7bVar.U);
        return o7bVar.fragmentView;
    }

    public final void d0() {
        int i;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.l0 != null) {
            int M = ol.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.l0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.l0.setLayoutParams(layoutParams);
            }
            t0();
        }
        if (this.c) {
            i = ol.M(72.0f);
        } else {
            i = 0;
        }
        ol.w3(this.S.e, 0, ((a.getCurrentActionBarHeight() - ol.M(42.0f)) / 2) + this.mSystemInsets.b, ol.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        n6b n6bVar = this.T;
        if (n6bVar != null) {
            eu5 eu5Var = this.mSystemInsets;
            ch0.i(n6bVar, eu5Var.b, eu5Var.d, currentActionBarHeight, i);
        }
        uh1 uh1Var = this.j0;
        if (uh1Var != null) {
            lc9 lc9Var = uh1Var.G;
            eu5 eu5Var2 = this.mSystemInsets;
            ch0.i(lc9Var, eu5Var2.b, eu5Var2.d, currentActionBarHeight, i);
        }
        jk1 jk1Var = this.k0;
        if (jk1Var != null) {
            eu5 eu5Var3 = this.mSystemInsets;
            int i2 = eu5Var3.b;
            int i3 = eu5Var3.d;
            jk1Var.U0 = i2;
            jk1Var.V0 = i3;
            jk1Var.W0 = i;
            int y = z00.y(48.0f, i2, -ol.M(8.0f));
            int y2 = z00.y(48.0f, i3, -ol.M(8.0f));
            pfc pfcVar = jk1Var.X0;
            ol.w3(pfcVar, 0, y, 0, y2);
            pfcVar.setPadding(pfcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - y, pfcVar.getPaddingRight(), (i3 + i) - y2);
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
        if (i == ds7.A5) {
            if (((pbb) objArr[0]) == this.D0) {
                m0();
                r0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == ds7.W2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) cq1.m(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof ua2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) cq1.m(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) cq1.m(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof bw1) {
                        vn0.f(eVar3, chat, true);
                        return;
                    }
                    return;
                }
                finishFragment();
                if (eVar2 instanceof ProfileActivity) {
                    vn0.f(eVar2, chat, false);
                }
            }
        } else if (i == ds7.C) {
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
                    s87 s87Var = (s87) arrayList2.get(i4);
                    int i5 = this.t0.get(s87Var.e1(), -1);
                    if (i5 >= 0 && ((l7b) arrayList.get(i5)).b() == s87Var.e1()) {
                        if (s87Var.Z) {
                            arrayList3.add((l7b) arrayList.get(i5));
                        } else {
                            ((l7b) arrayList.get(i5)).b = s87Var;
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
                    l7b l7bVar = (l7b) arrayList.get(i3);
                    if (l7bVar.b == null) {
                        this.s0 = l7bVar.b();
                        break;
                    } else {
                        arrayList4.add(l7bVar);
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
        } else if (i == ds7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.b && this.a == null) {
                this.a = chatFull;
                l0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        a7b a7bVar;
        a7b a7bVar2;
        r10 r10Var = new r10(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new wub(this.T, 0, new Class[]{rl1.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.j5));
        if (this.c0) {
            while (i < 6) {
                if (i == 0) {
                    a7bVar2 = this.d;
                } else if (i == 1) {
                    a7bVar2 = this.I;
                } else if (i == 2) {
                    a7bVar2 = this.J;
                } else if (i == 3) {
                    a7bVar2 = this.K;
                } else if (i == 4) {
                    a7bVar2 = this.L;
                } else {
                    a7bVar2 = this.M;
                }
                n0(a7bVar2, arrayList, r10Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    a7bVar = this.d;
                } else if (i == 1) {
                    a7bVar = this.h;
                } else if (i == 2) {
                    a7bVar = this.n;
                } else if (i == 3) {
                    a7bVar = this.r;
                } else if (i == 4) {
                    a7bVar = this.s;
                } else if (i == 5) {
                    a7bVar = this.w;
                } else if (i == 6) {
                    a7bVar = this.y;
                } else if (i == 7) {
                    a7bVar = this.e;
                } else if (i == 8) {
                    a7bVar = this.x;
                } else if (i == 9) {
                    a7bVar = this.E;
                } else if (i == 10) {
                    a7bVar = this.F;
                } else {
                    a7bVar = this.G;
                }
                n0(a7bVar, arrayList, r10Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void h0(a7b[] a7bVarArr) {
        t6b t6bVar = this.X;
        if (t6bVar != null) {
            t6bVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            ol.r(this.F0);
            this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new qb9(this, (byte) 22));
            this.T.setVisibility(0);
            this.T.setAlpha(0.0f);
            this.T.animate().alpha(1.0f).setDuration(230L).start();
            for (a7b a7bVar : a7bVarArr) {
                if (a7bVar != null && a7bVar.d == null && a7bVar.f != null) {
                    a7bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new wp1(this, a7bVar, (byte) 1));
                }
            }
        }
    }

    public final void i0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new s87(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().k1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        ol.d3(new h6b(this, arrayList, (byte) 1));
    }

    @Override
    public final boolean isLightStatusBar() {
        if (lo2.h(wtb.w0(null, wtb.d6, false)) <= 0.699999988079071d) {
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
        l6b l6bVar;
        if (motionEvent != null && this.k0 != null && (l6bVar = this.i0) != null) {
            View currentView = l6bVar.getCurrentView();
            jk1 jk1Var = this.k0;
            if (currentView == jk1Var && jk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        l6b l6bVar2 = this.i0;
        if (l6bVar2 != null && (l6bVar2.b != 0 || l6bVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(TLObject tLObject) {
        final o7b o7bVar;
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
            final a7b[] a7bVarArr = {g0(tL_broadcastStats.iv_interactions_graph, of6.M0(2131749019, "IVInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.followers_graph, of6.M0(2131750562, "FollowersChartTitle"), 0, false), g0(tL_broadcastStats.top_hours_graph, of6.M0(2131743673, "TopHoursChartTitle"), 0, false), g0(tL_broadcastStats.interactions_graph, of6.M0(2131743168, "ViewsAndSharesChartTitle"), 1, false), g0(tL_broadcastStats.growth_graph, of6.M0(2131749121, "GrowthChartTitle"), 0, false), g0(tL_broadcastStats.views_by_source_graph, of6.M0(2131743167, "ViewsBySourceChartTitle"), 2, false), g0(tL_broadcastStats.new_followers_by_source_graph, of6.M0(2131748017, "NewFollowersBySourceChartTitle"), 2, false), g0(tL_broadcastStats.languages_graph, of6.M0(2131748784, "LanguagesChartTitle"), 4, true), g0(tL_broadcastStats.mute_graph, of6.M0(2131747634, "NotificationsChartTitle"), 0, false), g0(tL_broadcastStats.reactions_by_emotion_graph, of6.M0(2131746099, "ReactionsByEmotionChartTitle"), 2, false), g0(tL_broadcastStats.story_interactions_graph, of6.M0(2131744299, "StoryInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.story_reactions_by_emotion_graph, of6.M0(2131744144, "StoryReactionsByEmotionChartTitle"), 2, false)};
            a7b a7bVar = a7bVarArr[2];
            if (a7bVar != null) {
                a7bVar.n = true;
            }
            ?? obj = new Object();
            c5d a = j7b.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = of6.M0(2131746092, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.c;
            obj.r = ((Boolean) a.d).booleanValue();
            obj.s = ((Boolean) a.e).booleanValue();
            c5d a2 = j7b.a(tL_broadcastStats.reactions_per_story);
            obj.t = of6.M0(2131746091, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.c;
            obj.w = ((Boolean) a2.d).booleanValue();
            obj.x = ((Boolean) a2.e).booleanValue();
            c5d a3 = j7b.a(tL_broadcastStats.views_per_story);
            obj.y = of6.M0(2131743165, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.c;
            obj.B = ((Boolean) a3.d).booleanValue();
            obj.C = ((Boolean) a3.e).booleanValue();
            c5d a4 = j7b.a(tL_broadcastStats.shares_per_story);
            obj.D = of6.M0(2131745112, "SharesPerStory");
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
            obj.a = of6.M0(2131750562, "FollowersChartTitle");
            obj.b = ol.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 != 0 && abs5 != 0.0f) {
                int i3 = (int) abs5;
                if (abs5 == i3) {
                    Locale locale = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str14 = "";
                    } else {
                        str14 = str2;
                    }
                    obj.c = (str14 + ol.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str13 = "";
                    } else {
                        str13 = str2;
                    }
                    obj.c = String.format(locale2, "%s (%.1f%s)", str13 + ol.p0(i2, 0), Float.valueOf(abs5), "%");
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
            obj.i = of6.M0(2131745113, "SharesPerPost");
            obj.j = ol.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 != 0 && abs6 != 0.0f) {
                int i5 = (int) abs6;
                if (abs6 == i5) {
                    Locale locale3 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str12 = "";
                    } else {
                        str12 = str2;
                    }
                    obj.k = (str12 + ol.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    Locale locale4 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str11 = "";
                    } else {
                        str11 = str2;
                    }
                    obj.k = String.format(locale4, "%s (%.1f%s)", str11 + ol.p0(i4, 0), Float.valueOf(abs6), "%");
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
            obj.e = of6.M0(2131743166, "ViewsPerPost");
            obj.f = ol.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 != 0 && abs7 != 0.0f) {
                int i7 = (int) abs7;
                if (abs7 == i7) {
                    Locale locale5 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str10 = "";
                    } else {
                        str10 = str2;
                    }
                    obj.g = (str10 + ol.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    Locale locale6 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str9 = "";
                    } else {
                        str9 = str2;
                    }
                    obj.g = String.format(locale6, "%s (%.1f%s)", str9 + ol.p0(i6, 0), Float.valueOf(abs7), "%");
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
            obj.m = of6.M0(2131751100, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = cq1.n(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            o7bVar = this;
            o7bVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            o7bVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            o7bVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = o7bVar.v0;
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
                    o7bVar.t0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    o7bVar.x0.add(obj2);
                    o7bVar.u0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            ol.d3(new h6b(o7bVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((l7b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                oj7 messagesStorage = o7bVar.getMessagesStorage();
                int i14 = o7bVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.c(new ji7(messagesStorage, nyb.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -o7bVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            ol.d3(new Runnable(o7bVar) {
                public final o7b b;

                {
                    this.b = o7bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    a7b[] a7bVarArr2 = a7bVarArr;
                    o7b o7bVar2 = this.b;
                    o7bVar2.getClass();
                    switch (b2) {
                        case 0:
                            o7bVar2.r = a7bVarArr2[0];
                            o7bVar2.h = a7bVarArr2[1];
                            o7bVar2.e = a7bVarArr2[2];
                            o7bVar2.n = a7bVarArr2[3];
                            o7bVar2.d = a7bVarArr2[4];
                            o7bVar2.s = a7bVarArr2[5];
                            o7bVar2.w = a7bVarArr2[6];
                            o7bVar2.x = a7bVarArr2[7];
                            o7bVar2.y = a7bVarArr2[8];
                            o7bVar2.E = a7bVarArr2[9];
                            o7bVar2.F = a7bVarArr2[10];
                            o7bVar2.G = a7bVarArr2[11];
                            o7bVar2.h0(a7bVarArr2);
                            return;
                        default:
                            o7bVar2.d = a7bVarArr2[0];
                            o7bVar2.I = a7bVarArr2[1];
                            o7bVar2.J = a7bVarArr2[2];
                            o7bVar2.K = a7bVarArr2[3];
                            o7bVar2.L = a7bVarArr2[4];
                            o7bVar2.M = a7bVarArr2[5];
                            o7bVar2.e = a7bVarArr2[6];
                            o7bVar2.N = a7bVarArr2[7];
                            o7bVar2.h0(a7bVarArr2);
                            return;
                    }
                }
            });
        } else {
            o7bVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            a7b g0 = g0(tL_megagroupStats.growth_graph, of6.M0(2131749121, "GrowthChartTitle"), r10, r10);
            a7b g02 = g0(tL_megagroupStats.members_graph, of6.M0(2131749173, "GroupMembersChartTitle"), r10, r10);
            a7b g03 = g0(tL_megagroupStats.new_members_by_source_graph, of6.M0(2131748014, "NewMembersBySourceChartTitle"), 2, r10);
            a7b g04 = g0(tL_megagroupStats.languages_graph, of6.M0(2131748361, "MembersLanguageChartTitle"), 4, true);
            a7b g05 = g0(tL_megagroupStats.messages_graph, of6.M0(2131748205, "MessagesChartTitle"), 2, r10);
            a7b g06 = g0(tL_megagroupStats.actions_graph, of6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            a7b g07 = g0(tL_megagroupStats.top_hours_graph, of6.M0(2131743673, str), r10, r10);
            a7b g08 = g0(tL_megagroupStats.weekdays_graph, of6.M0(2131743674, "TopDaysOfWeekChartTitle"), 4, r10);
            final a7b[] a7bVarArr2 = new a7b[8];
            a7bVarArr2[r10] = g0;
            a7bVarArr2[1] = g02;
            a7bVarArr2[2] = g03;
            a7bVarArr2[3] = g04;
            a7bVarArr2[4] = g05;
            a7bVarArr2[5] = g06;
            a7bVarArr2[6] = g07;
            a7bVarArr2[7] = g08;
            a7b a7bVar2 = a7bVarArr2[6];
            if (a7bVar2 != null) {
                a7bVar2.n = true;
            }
            a7b a7bVar3 = a7bVarArr2[7];
            if (a7bVar3 != null) {
                a7bVar3.o = true;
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
            obj3.a = of6.M0(2131748360, "MembersOverviewTitle");
            obj3.b = ol.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 != 0 && abs != 0.0f) {
                int i16 = (int) abs;
                if (abs == i16) {
                    Locale locale8 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str7 = "";
                    } else {
                        str7 = str2;
                    }
                    obj3.c = (str7 + ol.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    Locale locale9 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    obj3.c = String.format(locale9, "%s (%.1f%s)", str6 + ol.p0(i15, 0), Float.valueOf(abs), "%");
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
            obj3.i = of6.M0(2131743170, "ViewingMembers");
            obj3.j = ol.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 != 0 && abs2 != 0.0f) {
                Locale locale10 = Locale.ENGLISH;
                if (i17 <= 0) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                obj3.k = str5 + ol.p0(i17, 0);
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
            obj3.m = of6.M0(2131746783, "PostingMembers");
            obj3.n = ol.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 != 0 && abs3 != 0.0f) {
                Locale locale11 = Locale.ENGLISH;
                if (i18 <= 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                obj3.o = str4 + ol.p0(i18, 0);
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
            obj3.e = of6.M0(2131748196, "MessagesOverview");
            obj3.f = ol.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 != 0 && abs4 != 0.0f) {
                Locale locale12 = Locale.ENGLISH;
                if (i19 <= 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                obj3.g = str3 + ol.p0(i19, 0);
            } else {
                obj3.g = "";
            }
            if (i19 >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            obj3.h = z4;
            o7bVar.H = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            o7bVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            o7bVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = o7bVar.O;
                    arrayList2 = o7bVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = h7b.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(of6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(of6.a0("CharactersPerMessage", null, 2131752211, of6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
                    obj5.a = h7b.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(of6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(of6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(of6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    o7bVar.R.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = h7b.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = of6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    o7bVar.Q.add(obj6);
                }
            }
            ol.d3(new Runnable(o7bVar) {
                public final o7b b;

                {
                    this.b = o7bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    a7b[] a7bVarArr22 = a7bVarArr2;
                    o7b o7bVar2 = this.b;
                    o7bVar2.getClass();
                    switch (b2) {
                        case 0:
                            o7bVar2.r = a7bVarArr22[0];
                            o7bVar2.h = a7bVarArr22[1];
                            o7bVar2.e = a7bVarArr22[2];
                            o7bVar2.n = a7bVarArr22[3];
                            o7bVar2.d = a7bVarArr22[4];
                            o7bVar2.s = a7bVarArr22[5];
                            o7bVar2.w = a7bVarArr22[6];
                            o7bVar2.x = a7bVarArr22[7];
                            o7bVar2.y = a7bVarArr22[8];
                            o7bVar2.E = a7bVarArr22[9];
                            o7bVar2.F = a7bVarArr22[10];
                            o7bVar2.G = a7bVarArr22[11];
                            o7bVar2.h0(a7bVarArr22);
                            return;
                        default:
                            o7bVar2.d = a7bVarArr22[0];
                            o7bVar2.I = a7bVarArr22[1];
                            o7bVar2.J = a7bVarArr22[2];
                            o7bVar2.K = a7bVarArr22[3];
                            o7bVar2.L = a7bVarArr22[4];
                            o7bVar2.M = a7bVarArr22[5];
                            o7bVar2.e = a7bVarArr22[6];
                            o7bVar2.N = a7bVarArr22[7];
                            o7bVar2.h0(a7bVarArr22);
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
            if (((l7b) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((l7b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = yg7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new g6b(this, (byte) 0));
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
            tL_getMegagroupStats.channel = yg7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = yg7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new g6b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            l7b l7bVar = (l7b) obj;
            s87 f = this.D0.f(l7bVar.b());
            if (f != null) {
                l7bVar.b = f;
                arrayList.add(l7bVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    public final void o0(View view) {
        if (view instanceof z6b) {
            return;
        }
        if ((view instanceof eia) && !this.T.g1()) {
            Drawable background = view.getBackground();
            if (background instanceof po2) {
                po2 po2Var = (po2) background;
                if ((po2Var.a instanceof ColorDrawable) && po2Var.b != null) {
                    int w0 = wtb.w0(null, wtb.b7, false);
                    if (this.H0 == null || this.I0 != w0) {
                        this.I0 = w0;
                        this.H0 = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) po2Var.a).setColor(wtb.w0(null, wtb.a7, false));
                    po2Var.b.setColorFilter(this.H0);
                    view.invalidate();
                    return;
                }
            }
            po2 po2Var2 = new po2(new ColorDrawable(wtb.w0(null, wtb.a7, false)), wtb.W0(org.telegram.messenger.a.b, 2131231235, wtb.b7), 0, 0);
            po2Var2.x = true;
            view.setBackground(po2Var2);
        } else if (view instanceof rl1) {
            ((rl1) view).a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        gea geaVar = this.G0;
        if (geaVar != null) {
            geaVar.a();
            this.G0 = null;
        }
        ds7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        gea geaVar2 = new gea(notificationCenter, this);
        geaVar2.b(ds7.C);
        geaVar2.b(ds7.T);
        geaVar2.b(ds7.W2);
        geaVar2.b(ds7.A5);
        this.G0 = geaVar2;
        wbb O1 = getMessagesController().O1();
        long j = this.b;
        pbb z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            l0();
        } else {
            yg7.s1(this.currentAccount).d3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        gea geaVar = this.G0;
        if (geaVar != null) {
            geaVar.a();
            this.G0 = null;
        }
        pd[] pdVarArr = this.h0;
        pd pdVar = pdVarArr[0];
        if (pdVar != null) {
            pdVar.dismiss();
            pdVarArr[0] = null;
        }
        pbb pbbVar = this.D0;
        if (pbbVar != null) {
            pbbVar.z(this.E0);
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
                t92Var.i(wtb.w0(null, wtb.Fj, false), wtb.w0(null, wtb.Gj, false));
            }
            s0();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void p0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            d35[] d35VarArr = this.r0;
            if (i2 < d35VarArr.length) {
                d35 d35Var = d35VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d35Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void q0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            d35 d35Var = this.r0[i];
            d35Var.K = max;
            d35Var.J = z;
            d35Var.invalidate();
        }
        this.p0.invalidate();
    }

    public final void r0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$CC.comparingLong(new mh((byte) 4))));
    }

    public final void s0() {
        n6b n6bVar;
        n6b n6bVar2;
        n6b n6bVar3;
        n6b n6bVar4;
        n6b n6bVar5 = this.T;
        if (n6bVar5 != null) {
            int childCount = n6bVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                n6bVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                o0(n6bVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = n6bVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                n6bVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                o0(n6bVar2.X(i3));
                i3++;
            }
            int cachedChildCount = n6bVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                n6bVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                o0(n6bVar3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = n6bVar3.getAttachedScrapChildCount();
            while (true) {
                n6bVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                o0(n6bVar4.P(i));
                i++;
            }
            n6bVar4.getRecycledViewPool().a();
        }
        lg0 lg0Var = this.a0;
        if (lg0Var != null) {
            lg0Var.b = true;
        }
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7b.t0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
