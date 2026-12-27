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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class elb extends e implements a38 {
    public final ArrayList A0;
    public final ArrayList B0;
    public final ArrayList C0;
    public boolean D0;
    public boolean E0;
    public skb F0;
    public fpb G0;
    public rkb H;
    public int H0;
    public rkb I;
    public final d3b I0;
    public rkb J;
    public t5f J0;
    public blb K;
    public PorterDuffColorFilter K0;
    public rkb L;
    public int L0;
    public rkb M;
    public rkb N;
    public rkb O;
    public rkb P;
    public rkb Q;
    public final ArrayList R;
    public final ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public wb2 V;
    public fkb W;
    public xh6 X;
    public final hs Y;
    public tj9 Z;
    public TLRPC.ChatFull a;
    public kkb a0;
    public final long b;
    public gkb b0;
    public boolean c;
    public jz c0;
    public rkb d;
    public fi0 d0;
    public rkb e;
    public LinearLayout e0;
    public alb f;
    public final boolean f0;
    public final boolean g0;
    public rkb h;
    public final boolean h0;
    public long i0;
    public long j0;
    public final df[] k0;
    public dkb l0;
    public rj1 m0;
    public rkb n;
    public jm1 n0;
    public View o0;
    public FrameLayout p0;
    public bp0 q0;
    public rkb r;
    public final boolean r0;
    public rkb s;
    public nw6 s0;
    public FrameLayout t0;
    public ib5[] u0;
    public int v0;
    public rkb w;
    public final SparseIntArray w0;
    public rkb x;
    public final SparseIntArray x0;
    public rkb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public elb(Bundle bundle) {
        super(bundle);
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.Y = new hs(50);
        this.k0 = new df[1];
        this.v0 = -1;
        this.w0 = new SparseIntArray();
        this.x0 = new SparseIntArray();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = new ArrayList();
        this.B0 = new ArrayList();
        this.C0 = new ArrayList();
        this.E0 = true;
        this.I0 = new d3b(this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.f0 = bundle.getBoolean("is_megagroup", false);
        this.g0 = bundle.getBoolean("start_from_boosts", false);
        this.h0 = bundle.getBoolean("start_from_monetization", false);
        this.r0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().P0(j);
    }

    public static e m0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull P0 = kq7.w1(mfe.w0).P0(chat.id);
        if (P0 != null && (P0.can_view_stats || P0.can_view_stars_revenue)) {
            return new elb(bundle);
        }
        return new fr0(-chat.id);
    }

    public static on1 n0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new on1(jSONObject);
        }
        if (i == 1) {
            return new on1(jSONObject);
        }
        if (i == 2) {
            ?? on1Var = new on1(jSONObject);
            int length = ((nn1) on1Var.d.get(0)).a.length;
            int size = on1Var.d.size();
            on1Var.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = on1Var.l;
                if (i2 < length) {
                    jArr[i2] = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        long[] jArr2 = on1Var.l;
                        jArr2[i2] = jArr2[i2] + ((nn1) on1Var.d.get(i3)).a[i2];
                    }
                    i2++;
                } else {
                    on1Var.m = new ti4(jArr);
                    return on1Var;
                }
            }
        } else if (i == 4) {
            ?? on1Var2 = new on1(jSONObject);
            if (z) {
                long[] jArr3 = new long[on1Var2.d.size()];
                int[] iArr = new int[on1Var2.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < on1Var2.d.size(); i4++) {
                    int length2 = on1Var2.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((nn1) on1Var2.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < on1Var2.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > on1Var2.a.length / 2.0f) {
                        arrayList.add((nn1) on1Var2.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    on1Var2.d.remove((nn1) obj);
                }
            }
            int length3 = ((nn1) on1Var2.d.get(0)).a.length;
            int size3 = on1Var2.d.size();
            on1Var2.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = on1Var2.l;
                if (i8 < length3) {
                    jArr4[i8] = 0;
                    for (int i9 = 0; i9 < size3; i9++) {
                        long[] jArr5 = on1Var2.l;
                        jArr5[i8] = jArr5[i8] + ((nn1) on1Var2.d.get(i9)).a[i8];
                    }
                    i8++;
                } else {
                    new ti4(jArr4);
                    return on1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static rkb o0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        rkb rkbVar = new rkb(str, i);
        rkbVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                on1 n0 = n0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                rkbVar.d = n0;
                if (n0 != null) {
                    n0.h = statsGraph.rate;
                }
                rkbVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (n0 == null || (jArr2 = n0.a) == null || jArr2.length < 2) {
                    rkbVar.l = true;
                }
                if (i == 4 && n0 != null && (jArr = n0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    rkbVar.e = new m9b(n0, j);
                    rkbVar.c = j;
                    return rkbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            rkbVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return rkbVar;
    }

    public static void v0(rkb rkbVar, ArrayList arrayList, rsd rsdVar) {
        on1 on1Var;
        int i;
        if (rkbVar != null && (on1Var = rkbVar.d) != null) {
            ArrayList arrayList2 = on1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                nn1 nn1Var = (nn1) obj;
                int i3 = nn1Var.g;
                if (i3 >= 0) {
                    if (!ord.e1(i3)) {
                        int i4 = nn1Var.g;
                        if (ord.I == ord.J) {
                            i = nn1Var.i;
                        } else {
                            i = nn1Var.h;
                        }
                        ord.z1(i4, i, false);
                        ord.Zl[nn1Var.g] = nn1Var.h;
                    }
                    arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, nn1Var.g));
                }
            }
        }
    }

    public final void A0() {
        fkb fkbVar;
        fkb fkbVar2;
        fkb fkbVar3;
        fkb fkbVar4;
        fkb fkbVar5 = this.W;
        if (fkbVar5 != null) {
            int childCount = fkbVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                fkbVar = this.W;
                if (i2 >= childCount) {
                    break;
                }
                w0(fkbVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = fkbVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                fkbVar2 = this.W;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                w0(fkbVar2.Z(i3));
                i3++;
            }
            int cachedChildCount = fkbVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                fkbVar3 = this.W;
                if (i4 >= cachedChildCount) {
                    break;
                }
                w0(fkbVar3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = fkbVar3.getAttachedScrapChildCount();
            while (true) {
                fkbVar4 = this.W;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                w0(fkbVar4.R(i));
                i++;
            }
            fkbVar4.getRecycledViewPool().a();
        }
        fi0 fi0Var = this.d0;
        if (fi0Var != null) {
            fi0Var.b = true;
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.elb.B0():void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.j7));
        hashSet.add(Integer.valueOf(ord.p6));
        hashSet.add(Integer.valueOf(ord.o6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.ak));
        hashSet.add(Integer.valueOf(ord.r6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.b5));
        hashSet.add(Integer.valueOf(ord.Mj));
        hashSet.add(Integer.valueOf(ord.Lj));
        hashSet.add(Integer.valueOf(ord.Kj));
        hashSet.add(Integer.valueOf(ord.Jj));
        hashSet.add(Integer.valueOf(ord.Ij));
        hashSet.add(Integer.valueOf(ord.Hj));
        hashSet.add(Integer.valueOf(ord.d5));
        hashSet.add(Integer.valueOf(ord.u6));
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
        int i3;
        boolean z4;
        elb elbVar = this;
        elbVar.setHasOwnBackground(true);
        elbVar.d0 = new fi0((krd) null);
        kq7 w1 = kq7.w1(elbVar.currentAccount);
        long j = elbVar.b;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(j));
        TLRPC.ChatFull P0 = kq7.w1(elbVar.currentAccount).P0(j);
        if (P0 != null && P0.can_view_stats) {
            z = true;
        } else {
            z = false;
        }
        boolean R = yg2.R(O0);
        if (P0 != null && (P0.can_view_revenue || P0.can_view_stars_revenue)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(ib5.c(context, elbVar.resourceProvider, hb5.N, 2131744345));
        }
        arrayList.add(ib5.c(context, elbVar.resourceProvider, hb5.T, 2131753118));
        if (z2) {
            arrayList.add(ib5.c(context, elbVar.resourceProvider, hb5.U, 2131748041));
        }
        elbVar.u0 = (ib5[]) arrayList.toArray(new ib5[0]);
        nw6 nw6Var = new nw6(context, elbVar.resourceProvider);
        elbVar.s0 = nw6Var;
        nw6Var.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        elbVar.s0.setMaxWidth(an.M(344.0f));
        elbVar.s0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        elbVar.t0 = frameLayout2;
        frameLayout2.setOnClickListener(new o30((byte) 1));
        elbVar.t0.addView(elbVar.s0, tzg.e(-1, 72, 81));
        elbVar.t0.setClipToPadding(false);
        int i4 = 0;
        while (true) {
            ib5[] ib5VarArr = elbVar.u0;
            if (i4 >= ib5VarArr.length) {
                break;
            }
            ib5 ib5Var = ib5VarArr[i4];
            ib5Var.setOnClickListener(new v0(elbVar, i4, (byte) 28));
            elbVar.s0.addView(elbVar.u0[i4]);
            elbVar.s0.j(ib5Var, true, false);
            i4++;
        }
        elbVar.l0 = new dkb(elbVar, elbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            rj1 rj1Var = new rj1(elbVar, -j, elbVar.getResourceProvider());
            elbVar.m0 = rj1Var;
            rj1Var.J.setCaptureSectionsDecoratorAllowed(true);
            elbVar.glassEngine.b(elbVar.m0.J);
        }
        if (z2) {
            Activity parentActivity = elbVar.getParentActivity();
            int i5 = elbVar.currentAccount;
            long j2 = -j;
            krd resourceProvider = elbVar.getResourceProvider();
            frameLayout = frameLayout3;
            ea5 ea5Var = elbVar.glassEngine;
            if (yg2.V(O0) && P0.can_view_revenue) {
                i3 = -1;
                z4 = true;
            } else {
                i3 = -1;
                z4 = false;
            }
            i = i3;
            jm1 jm1Var = new jm1(parentActivity, elbVar, i5, j2, resourceProvider, ea5Var, z4, P0.can_view_stars_revenue);
            elbVar = elbVar;
            elbVar.n0 = jm1Var;
            jm1Var.a1.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        elbVar.l0.setAdapter(new ekb(elbVar, z5, R, z2, frameLayout4));
        boolean z6 = elbVar.r0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        elbVar.c = z3;
        if (z3) {
            if (elbVar.g0) {
                elbVar.l0.setPosition(z5 ? 1 : 0);
            } else if (elbVar.h0) {
                dkb dkbVar = elbVar.l0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                dkbVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        elbVar.x0(elbVar.l0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(elbVar.getParentActivity());
        frameLayout5.addView(elbVar.l0, tzg.g());
        View view = new View(context);
        elbVar.o0 = view;
        frameLayout5.addView(view, tzg.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        elbVar.p0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(elbVar.p0, tzg.g());
        frameLayout5.addView(elbVar.simpleActionBar);
        if (elbVar.c) {
            elbVar.setBulletinDelegate(new d10((byte) 12));
            elbVar.t0.setBackground(elbVar.getBaseSimpleGlass().d(elbVar.t0));
            frameLayout5.addView(elbVar.t0, tzg.e(i, -2, 80));
        }
        elbVar.fragmentView = frameLayout5;
        fkb fkbVar = new fkb(elbVar, context);
        elbVar.W = fkbVar;
        fkbVar.setCaptureSectionsDecoratorAllowed(true);
        elbVar.W.setSections(true);
        elbVar.W.setClipToPadding(false);
        elbVar.glassEngine.b(elbVar.W);
        elbVar.W.z1();
        LinearLayout linearLayout = new LinearLayout(context);
        elbVar.e0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        elbVar.Z = imageView;
        imageView.setAutoRepeat(true);
        elbVar.Z.f(2131624240, 120, 120, null);
        elbVar.Z.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        int i6 = ord.xj;
        qsd.X(textView, i6, null);
        textView.setTag(Integer.valueOf(i6));
        textView.setText(qo6.M0(2131748416, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i7 = ord.yj;
        qsd.X(textView2, i7, null);
        textView2.setTag(Integer.valueOf(i7));
        textView2.setText(qo6.M0(2131748415, null));
        textView2.setGravity(1);
        elbVar.e0.addView(elbVar.Z, tzg.t(120, 120, 1, 0, 0, 0, 20));
        elbVar.e0.addView(textView, tzg.t(-2, -2, 1, 0, 0, 0, 10));
        elbVar.e0.addView(textView2, tzg.r(-2, -2, 1));
        frameLayout4.addView(elbVar.e0, tzg.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        kkb kkbVar = elbVar.a0;
        if (kkbVar == null) {
            kkbVar = new kkb(elbVar);
            elbVar.a0 = kkbVar;
        }
        elbVar.W.setAdapter(kkbVar);
        xh6 xh6Var = new xh6();
        elbVar.X = xh6Var;
        elbVar.W.setLayoutManager(xh6Var);
        elbVar.b0 = new lh3();
        elbVar.W.setItemAnimator(null);
        elbVar.W.l(new ncb(elbVar, (byte) 3));
        elbVar.W.setOnItemClickListener(new ig9(elbVar, (byte) 17));
        elbVar.W.setOnItemLongClickListener(new ckb(elbVar));
        frameLayout4.addView(elbVar.W);
        elbVar.V = new wb2(context, null, false, null);
        TLRPC.Chat O02 = elbVar.getMessagesController().O0(Long.valueOf(j));
        elbVar.V.setChatAvatar(O02);
        elbVar.simpleActionBar.setBackButtonDrawable(new yf0(false));
        n4b n4bVar = elbVar.simpleActionBar;
        if (O02 == null) {
            str = "";
        } else {
            str = O02.title;
        }
        n4bVar.setTitle(str);
        elbVar.simpleActionBar.setActionBarMenuOnItemClick(new q49(elbVar, (byte) 17));
        elbVar.V.i(ord.v0(null, i6, false), ord.v0(null, i7, false));
        boolean z7 = elbVar.E0;
        d3b d3bVar = elbVar.I0;
        if (z7) {
            elbVar.e0.setAlpha(0.0f);
            an.i3(d3bVar, 500L);
            elbVar.e0.setVisibility(0);
            elbVar.W.setVisibility(8);
        } else {
            an.r(d3bVar);
            elbVar.e0.setVisibility(8);
            elbVar.W.setVisibility(0);
        }
        eo0 c = elbVar.getBaseSimpleGlass().c.c(elbVar.s0, r1g.g(elbVar.resourceProvider), false);
        g19.s(c, an.M(28.0f), 7.666f);
        elbVar.s0.setBackground(c);
        elbVar.glassEngine.c(elbVar.l0);
        wi0 baseSimpleGlass = elbVar.getBaseSimpleGlass();
        dkb dkbVar2 = elbVar.l0;
        n4b n4bVar2 = elbVar.simpleActionBar;
        krd krdVar = elbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = dkbVar2;
        baseSimpleGlass.a.c(dkbVar2);
        baseSimpleGlass.l(frameLayout5, n4bVar2, krdVar);
        elbVar.q0 = new bp0(0, new ckb(elbVar), d93.h, 380L, false);
        jm1 jm1Var2 = elbVar.n0;
        if (jm1Var2 != null) {
            wi0 baseSimpleGlass2 = elbVar.getBaseSimpleGlass();
            View view2 = jm1Var2.d1.e;
            eo0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(r1g.m(jm1Var2.q0));
            c2.r(an.M(9.66f));
            c2.s(an.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = elbVar.n0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            an.F2(transactionTabs);
            elbVar.p0.addView(transactionTabs, layoutParams);
            elbVar.n0.setTabsPinnedChangedListener(new tcb(elbVar, (byte) 11));
            elbVar.q0.a(elbVar.n0.i0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new gc(elbVar, (byte) 11));
        elbVar.getBaseSimpleGlass().p = new rn3(elbVar, frameLayout5, new ff(frameLayout5, (byte) 2), (byte) 1);
        elbVar.getBaseSimpleGlass().o = null;
        elbVar.simpleActionBar.setBackground(null);
        elbVar.o0.setBackground(elbVar.getBaseSimpleGlass().b(elbVar.o0));
        an.F2(elbVar.V.e);
        frameLayout5.addView(elbVar.V.e, tzg.e(42, 42, 53));
        elbVar.l0();
        elbVar.fragmentView.setBackgroundColor(elbVar.getThemedColor(ord.U6));
        elbVar.F0 = new skb(elbVar.a0, elbVar.X);
        return elbVar.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        e eVar;
        e eVar2;
        e eVar3 = null;
        int i3 = 0;
        if (i == e38.G5) {
            if (((fpb) objArr[0]) == this.G0) {
                u0();
                z0();
                if (this.a0 != null) {
                    this.W.setItemAnimator(null);
                    this.F0.e();
                }
            }
        } else if (i == e38.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) xr1.n(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof cd2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) xr1.n(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) xr1.n(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof rx1) {
                        tp0.f(eVar3, chat, true);
                        return;
                    }
                    return;
                }
                finishFragment();
                if (eVar2 instanceof ProfileActivity) {
                    tp0.f(eVar2, chat, false);
                }
            }
        } else if (i == e38.C) {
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
                    vh7 vh7Var = (vh7) arrayList2.get(i4);
                    int i5 = this.w0.get(vh7Var.i1(), -1);
                    if (i5 >= 0 && ((clb) arrayList.get(i5)).b() == vh7Var.i1()) {
                        if (vh7Var.Z) {
                            arrayList3.add((clb) arrayList.get(i5));
                        } else {
                            ((clb) arrayList.get(i5)).b = vh7Var;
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
                    clb clbVar = (clb) arrayList.get(i3);
                    if (clbVar.b == null) {
                        this.v0 = clbVar.b();
                        break;
                    } else {
                        arrayList4.add(clbVar);
                        i3++;
                    }
                }
                if (arrayList4.size() < 20) {
                    s0();
                }
                z0();
                if (this.a0 != null) {
                    this.W.setItemAnimator(null);
                    this.F0.e();
                }
            }
        } else if (i == e38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.b && this.a == null) {
                this.a = chatFull;
                t0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        rkb rkbVar;
        rkb rkbVar2;
        k30 k30Var = new k30(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new ssd(this.W, 0, new Class[]{qn1.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.d5));
        if (this.f0) {
            while (i < 6) {
                if (i == 0) {
                    rkbVar2 = this.d;
                } else if (i == 1) {
                    rkbVar2 = this.L;
                } else if (i == 2) {
                    rkbVar2 = this.M;
                } else if (i == 3) {
                    rkbVar2 = this.N;
                } else if (i == 4) {
                    rkbVar2 = this.O;
                } else {
                    rkbVar2 = this.P;
                }
                v0(rkbVar2, arrayList, k30Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    rkbVar = this.d;
                } else if (i == 1) {
                    rkbVar = this.h;
                } else if (i == 2) {
                    rkbVar = this.n;
                } else if (i == 3) {
                    rkbVar = this.r;
                } else if (i == 4) {
                    rkbVar = this.s;
                } else if (i == 5) {
                    rkbVar = this.w;
                } else if (i == 6) {
                    rkbVar = this.y;
                } else if (i == 7) {
                    rkbVar = this.e;
                } else if (i == 8) {
                    rkbVar = this.x;
                } else if (i == 9) {
                    rkbVar = this.H;
                } else if (i == 10) {
                    rkbVar = this.I;
                } else {
                    rkbVar = this.J;
                }
                v0(rkbVar, arrayList, k30Var);
                i++;
            }
        }
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (gr2.h(ord.v0(null, ord.X5, false)) <= 0.699999988079071d) {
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
        dkb dkbVar;
        if (motionEvent != null && this.n0 != null && (dkbVar = this.l0) != null) {
            View currentView = dkbVar.getCurrentView();
            jm1 jm1Var = this.n0;
            if (currentView == jm1Var && jm1Var.H((motionEvent.getX() - this.l0.getX()) - this.n0.getX(), (motionEvent.getY() - this.l0.getY()) - this.n0.getY())) {
                return false;
            }
        }
        dkb dkbVar2 = this.l0;
        if (dkbVar2 != null && (dkbVar2.b != 0 || dkbVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void k0() {
        jz jzVar = this.c0;
        if (jzVar != null) {
            jzVar.b = true;
        }
        int childCount = this.W.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.W.getChildAt(i);
            if (childAt instanceof qkb) {
                ((qkb) childAt).b.x0.d(false, true);
            }
        }
    }

    public final void l0() {
        int i;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.o0 != null) {
            int M = an.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.o0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.o0.setLayoutParams(layoutParams);
            }
            B0();
        }
        if (this.c) {
            i = an.M(72.0f);
        } else {
            i = 0;
        }
        an.A3(this.V.e, 0, ((a.getCurrentActionBarHeight() - an.M(42.0f)) / 2) + this.mSystemInsets.b, an.M(6.0f), 0);
        this.t0.setPadding(0, 0, 0, this.mSystemInsets.d);
        fkb fkbVar = this.W;
        if (fkbVar != null) {
            t26 t26Var = this.mSystemInsets;
            wi0.i(fkbVar, t26Var.b, t26Var.d, currentActionBarHeight, i);
        }
        rj1 rj1Var = this.m0;
        if (rj1Var != null) {
            oo9 oo9Var = rj1Var.J;
            t26 t26Var2 = this.mSystemInsets;
            wi0.i(oo9Var, t26Var2.b, t26Var2.d, currentActionBarHeight, i);
        }
        jm1 jm1Var = this.n0;
        if (jm1Var != null) {
            t26 t26Var3 = this.mSystemInsets;
            int i2 = t26Var3.b;
            int i3 = t26Var3.d;
            jm1Var.X0 = i2;
            jm1Var.Y0 = i3;
            jm1Var.Z0 = i;
            int z = w50.z(48.0f, i2, -an.M(8.0f));
            int z2 = w50.z(48.0f, i3, -an.M(8.0f));
            cee ceeVar = jm1Var.a1;
            an.A3(ceeVar, 0, z, 0, z2);
            ceeVar.setPadding(ceeVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - z, ceeVar.getPaddingRight(), (i3 + i) - z2);
            jm1Var.A(-z, -z2);
            jm1Var.C();
            jm1Var.requestLayout();
            jm1Var.invalidate();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        t5f t5fVar = this.J0;
        if (t5fVar != null) {
            t5fVar.a();
            this.J0 = null;
        }
        e38 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        t5f t5fVar2 = new t5f(notificationCenter, this);
        t5fVar2.b(e38.C);
        t5fVar2.b(e38.V);
        t5fVar2.b(e38.Y2);
        t5fVar2.b(e38.G5);
        this.J0 = t5fVar2;
        npb S1 = getMessagesController().S1();
        long j = this.b;
        fpb z = S1.z(2, -1, -j, true);
        this.G0 = z;
        if (z != null) {
            this.H0 = z.o();
        }
        if (this.a != null) {
            t0();
        } else {
            kq7.w1(this.currentAccount).j3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        t5f t5fVar = this.J0;
        if (t5fVar != null) {
            t5fVar.a();
            this.J0 = null;
        }
        df[] dfVarArr = this.k0;
        df dfVar = dfVarArr[0];
        if (dfVar != null) {
            dfVar.dismiss();
            dfVarArr[0] = null;
        }
        fpb fpbVar = this.G0;
        if (fpbVar != null) {
            fpbVar.z(this.H0);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        l0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            wb2 wb2Var = this.V;
            if (wb2Var != null) {
                wb2Var.i(ord.v0(null, ord.xj, false), ord.v0(null, ord.yj, false));
            }
            A0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void p0(rkb[] rkbVarArr) {
        kkb kkbVar = this.a0;
        if (kkbVar != null) {
            kkbVar.E();
            this.W.setItemAnimator(null);
            this.a0.f();
        }
        this.E0 = false;
        LinearLayout linearLayout = this.e0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            an.r(this.I0);
            this.e0.animate().alpha(0.0f).setDuration(230L).setListener(new wcb(this, (byte) 2));
            this.W.setVisibility(0);
            this.W.setAlpha(0.0f);
            this.W.animate().alpha(1.0f).setDuration(230L).start();
            for (rkb rkbVar : rkbVarArr) {
                if (rkbVar != null && rkbVar.d == null && rkbVar.f != null) {
                    rkbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new sr1(this, rkbVar, (byte) 1));
                }
            }
        }
    }

    public final void q0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new vh7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().o1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        an.h3(new zjb(this, arrayList, (byte) 1));
    }

    public final void r0(TLObject tLObject) {
        final elb elbVar;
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
            final rkb[] rkbVarArr = {o0(tL_broadcastStats.iv_interactions_graph, qo6.M0(2131748915, "IVInteractionsChartTitle"), 1, false), o0(tL_broadcastStats.followers_graph, qo6.M0(2131750528, "FollowersChartTitle"), 0, false), o0(tL_broadcastStats.top_hours_graph, qo6.M0(2131743481, "TopHoursChartTitle"), 0, false), o0(tL_broadcastStats.interactions_graph, qo6.M0(2131742976, "ViewsAndSharesChartTitle"), 1, false), o0(tL_broadcastStats.growth_graph, qo6.M0(2131749017, "GrowthChartTitle"), 0, false), o0(tL_broadcastStats.views_by_source_graph, qo6.M0(2131742975, "ViewsBySourceChartTitle"), 2, false), o0(tL_broadcastStats.new_followers_by_source_graph, qo6.M0(2131747908, "NewFollowersBySourceChartTitle"), 2, false), o0(tL_broadcastStats.languages_graph, qo6.M0(2131748680, "LanguagesChartTitle"), 4, true), o0(tL_broadcastStats.mute_graph, qo6.M0(2131747485, "NotificationsChartTitle"), 0, false), o0(tL_broadcastStats.reactions_by_emotion_graph, qo6.M0(2131745949, "ReactionsByEmotionChartTitle"), 2, false), o0(tL_broadcastStats.story_interactions_graph, qo6.M0(2131744109, "StoryInteractionsChartTitle"), 1, false), o0(tL_broadcastStats.story_reactions_by_emotion_graph, qo6.M0(2131743954, "StoryReactionsByEmotionChartTitle"), 2, false)};
            rkb rkbVar = rkbVarArr[2];
            if (rkbVar != null) {
                rkbVar.n = true;
            }
            ?? obj = new Object();
            ira a = alb.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = qo6.M0(2131745942, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.e;
            obj.r = ((Boolean) a.c).booleanValue();
            obj.s = ((Boolean) a.d).booleanValue();
            ira a2 = alb.a(tL_broadcastStats.reactions_per_story);
            obj.t = qo6.M0(2131745941, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.e;
            obj.w = ((Boolean) a2.c).booleanValue();
            obj.x = ((Boolean) a2.d).booleanValue();
            ira a3 = alb.a(tL_broadcastStats.views_per_story);
            obj.y = qo6.M0(2131742973, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.e;
            obj.B = ((Boolean) a3.c).booleanValue();
            obj.C = ((Boolean) a3.d).booleanValue();
            ira a4 = alb.a(tL_broadcastStats.shares_per_story);
            obj.D = qo6.M0(2131744953, "SharesPerStory");
            obj.E = (String) a4.b;
            obj.F = (String) a4.e;
            obj.G = ((Boolean) a4.c).booleanValue();
            obj.H = ((Boolean) a4.d).booleanValue();
            j9c j9cVar = tL_broadcastStats.followers;
            String str15 = "TopHoursChartTitle";
            double d = j9cVar.current;
            double d2 = j9cVar.previous;
            int i2 = (int) (d - d2);
            if (d2 == 0.0d) {
                abs5 = 0.0f;
            } else {
                abs5 = Math.abs((i2 / ((float) d2)) * 100.0f);
            }
            obj.a = qo6.M0(2131750528, "FollowersChartTitle");
            obj.b = an.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 != 0 && abs5 != 0.0f) {
                int i3 = (int) abs5;
                if (abs5 == i3) {
                    Locale locale = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str14 = "";
                    } else {
                        str14 = str2;
                    }
                    obj.c = (str14 + an.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str13 = "";
                    } else {
                        str13 = str2;
                    }
                    obj.c = String.format(locale2, "%s (%.1f%s)", str13 + an.p0(i2, 0), Float.valueOf(abs5), "%");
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
            j9c j9cVar2 = tL_broadcastStats.shares_per_post;
            double d3 = j9cVar2.current;
            double d4 = j9cVar2.previous;
            int i4 = (int) (d3 - d4);
            if (d4 == 0.0d) {
                abs6 = 0.0f;
            } else {
                abs6 = Math.abs((i4 / ((float) d4)) * 100.0f);
            }
            obj.i = qo6.M0(2131744954, "SharesPerPost");
            obj.j = an.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 != 0 && abs6 != 0.0f) {
                int i5 = (int) abs6;
                if (abs6 == i5) {
                    Locale locale3 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str12 = "";
                    } else {
                        str12 = str2;
                    }
                    obj.k = (str12 + an.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    Locale locale4 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str11 = "";
                    } else {
                        str11 = str2;
                    }
                    obj.k = String.format(locale4, "%s (%.1f%s)", str11 + an.p0(i4, 0), Float.valueOf(abs6), "%");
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
            j9c j9cVar3 = tL_broadcastStats.views_per_post;
            double d5 = j9cVar3.current;
            double d6 = j9cVar3.previous;
            int i6 = (int) (d5 - d6);
            if (d6 == 0.0d) {
                abs7 = 0.0f;
            } else {
                abs7 = Math.abs((i6 / ((float) d6)) * 100.0f);
            }
            obj.e = qo6.M0(2131742974, "ViewsPerPost");
            obj.f = an.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 != 0 && abs7 != 0.0f) {
                int i7 = (int) abs7;
                if (abs7 == i7) {
                    Locale locale5 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str10 = "";
                    } else {
                        str10 = str2;
                    }
                    obj.g = (str10 + an.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    Locale locale6 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str9 = "";
                    } else {
                        str9 = str2;
                    }
                    obj.g = String.format(locale6, "%s (%.1f%s)", str9 + an.p0(i6, 0), Float.valueOf(abs7), "%");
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
            l9c l9cVar = tL_broadcastStats.enabled_notifications;
            float f = (float) ((l9cVar.part / l9cVar.total) * 100.0d);
            obj.m = qo6.M0(2131751066, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = xr1.o(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            elbVar = this;
            elbVar.f = obj;
            k9c k9cVar = tL_broadcastStats.period;
            elbVar.i0 = k9cVar.max_date * 1000;
            elbVar.j0 = k9cVar.min_date * 1000;
            ArrayList arrayList3 = elbVar.y0;
            arrayList3.clear();
            ArrayList arrayList4 = new ArrayList();
            ArrayList<a7c> arrayList5 = tL_broadcastStats.recent_posts_interactions;
            int size = arrayList5.size();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                a7c a7cVar = arrayList5.get(i11);
                int i12 = i11 + 1;
                ArrayList<a7c> arrayList6 = arrayList5;
                a7c a7cVar2 = a7cVar;
                int i13 = size;
                ?? obj2 = new Object();
                obj2.a = a7cVar2;
                if (a7cVar2 instanceof b7c) {
                    arrayList3.add(obj2);
                    str8 = str15;
                    elbVar.w0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (a7cVar2 instanceof c7c) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    elbVar.A0.add(obj2);
                    elbVar.x0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            an.h3(new zjb(elbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((clb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                at7 messagesStorage = elbVar.getMessagesStorage();
                int i14 = elbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new kr7(messagesStorage, uwd.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -elbVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            an.h3(new Runnable(elbVar) {
                public final elb b;

                {
                    this.b = elbVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    rkb[] rkbVarArr2 = rkbVarArr;
                    elb elbVar2 = this.b;
                    elbVar2.getClass();
                    switch (b2) {
                        case 0:
                            elbVar2.r = rkbVarArr2[0];
                            elbVar2.h = rkbVarArr2[1];
                            elbVar2.e = rkbVarArr2[2];
                            elbVar2.n = rkbVarArr2[3];
                            elbVar2.d = rkbVarArr2[4];
                            elbVar2.s = rkbVarArr2[5];
                            elbVar2.w = rkbVarArr2[6];
                            elbVar2.x = rkbVarArr2[7];
                            elbVar2.y = rkbVarArr2[8];
                            elbVar2.H = rkbVarArr2[9];
                            elbVar2.I = rkbVarArr2[10];
                            elbVar2.J = rkbVarArr2[11];
                            elbVar2.p0(rkbVarArr2);
                            return;
                        default:
                            elbVar2.d = rkbVarArr2[0];
                            elbVar2.L = rkbVarArr2[1];
                            elbVar2.M = rkbVarArr2[2];
                            elbVar2.N = rkbVarArr2[3];
                            elbVar2.O = rkbVarArr2[4];
                            elbVar2.P = rkbVarArr2[5];
                            elbVar2.e = rkbVarArr2[6];
                            elbVar2.Q = rkbVarArr2[7];
                            elbVar2.p0(rkbVarArr2);
                            return;
                    }
                }
            });
        } else {
            elbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof qpc) {
            qpc qpcVar = (qpc) tLObject;
            rkb o0 = o0(qpcVar.growth_graph, qo6.M0(2131749017, "GrowthChartTitle"), r10, r10);
            rkb o02 = o0(qpcVar.members_graph, qo6.M0(2131749069, "GroupMembersChartTitle"), r10, r10);
            rkb o03 = o0(qpcVar.new_members_by_source_graph, qo6.M0(2131747905, "NewMembersBySourceChartTitle"), 2, r10);
            rkb o04 = o0(qpcVar.languages_graph, qo6.M0(2131748257, "MembersLanguageChartTitle"), 4, true);
            rkb o05 = o0(qpcVar.messages_graph, qo6.M0(2131748096, "MessagesChartTitle"), 2, r10);
            rkb o06 = o0(qpcVar.actions_graph, qo6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            rkb o07 = o0(qpcVar.top_hours_graph, qo6.M0(2131743481, str), r10, r10);
            rkb o08 = o0(qpcVar.weekdays_graph, qo6.M0(2131743482, "TopDaysOfWeekChartTitle"), 4, r10);
            final rkb[] rkbVarArr2 = new rkb[8];
            rkbVarArr2[r10] = o0;
            rkbVarArr2[1] = o02;
            rkbVarArr2[2] = o03;
            rkbVarArr2[3] = o04;
            rkbVarArr2[4] = o05;
            rkbVarArr2[5] = o06;
            rkbVarArr2[6] = o07;
            rkbVarArr2[7] = o08;
            rkb rkbVar2 = rkbVarArr2[6];
            if (rkbVar2 != null) {
                rkbVar2.n = true;
            }
            rkb rkbVar3 = rkbVarArr2[7];
            if (rkbVar3 != null) {
                rkbVar3.o = true;
            }
            ?? obj3 = new Object();
            j9c j9cVar4 = qpcVar.members;
            double d7 = j9cVar4.current;
            double d8 = j9cVar4.previous;
            int i15 = (int) (d7 - d8);
            if (d8 == 0.0d) {
                abs = 0.0f;
            } else {
                abs = Math.abs((i15 / ((float) d8)) * 100.0f);
            }
            obj3.a = qo6.M0(2131748256, "MembersOverviewTitle");
            obj3.b = an.p0((int) qpcVar.members.current, 0);
            if (i15 != 0 && abs != 0.0f) {
                int i16 = (int) abs;
                if (abs == i16) {
                    Locale locale8 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str7 = "";
                    } else {
                        str7 = str2;
                    }
                    obj3.c = (str7 + an.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    Locale locale9 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    obj3.c = String.format(locale9, "%s (%.1f%s)", str6 + an.p0(i15, 0), Float.valueOf(abs), "%");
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
            j9c j9cVar5 = qpcVar.viewers;
            double d9 = j9cVar5.current;
            double d10 = j9cVar5.previous;
            int i17 = (int) (d9 - d10);
            if (d10 == 0.0d) {
                abs2 = 0.0f;
            } else {
                abs2 = Math.abs((i17 / ((float) d10)) * 100.0f);
            }
            obj3.i = qo6.M0(2131742978, "ViewingMembers");
            obj3.j = an.p0((int) qpcVar.viewers.current, 0);
            if (i17 != 0 && abs2 != 0.0f) {
                Locale locale10 = Locale.ENGLISH;
                if (i17 <= 0) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                obj3.k = str5 + an.p0(i17, 0);
            } else {
                obj3.k = "";
            }
            if (i17 >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            obj3.l = z2;
            j9c j9cVar6 = qpcVar.posters;
            double d11 = j9cVar6.current;
            double d12 = j9cVar6.previous;
            int i18 = (int) (d11 - d12);
            if (d12 == 0.0d) {
                abs3 = 0.0f;
            } else {
                abs3 = Math.abs((i18 / ((float) d12)) * 100.0f);
            }
            obj3.m = qo6.M0(2131746633, "PostingMembers");
            obj3.n = an.p0((int) qpcVar.posters.current, 0);
            if (i18 != 0 && abs3 != 0.0f) {
                Locale locale11 = Locale.ENGLISH;
                if (i18 <= 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                obj3.o = str4 + an.p0(i18, 0);
            } else {
                obj3.o = "";
            }
            if (i18 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            obj3.p = z3;
            j9c j9cVar7 = qpcVar.messages;
            double d13 = j9cVar7.current;
            double d14 = j9cVar7.previous;
            int i19 = (int) (d13 - d14);
            if (d14 == 0.0d) {
                abs4 = 0.0f;
            } else {
                abs4 = Math.abs((i19 / ((float) d14)) * 100.0f);
            }
            obj3.e = qo6.M0(2131748087, "MessagesOverview");
            obj3.f = an.p0((int) qpcVar.messages.current, 0);
            if (i19 != 0 && abs4 != 0.0f) {
                Locale locale12 = Locale.ENGLISH;
                if (i19 <= 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                obj3.g = str3 + an.p0(i19, 0);
            } else {
                obj3.g = "";
            }
            if (i19 >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            obj3.h = z4;
            elbVar.K = obj3;
            k9c k9cVar2 = qpcVar.period;
            elbVar.i0 = k9cVar2.max_date * 1000;
            elbVar.j0 = k9cVar2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = qpcVar.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = qpcVar.top_posters.size();
                    arrayList = elbVar.R;
                    arrayList2 = elbVar.S;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = qpcVar.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = qpcVar.users;
                    ?? obj4 = new Object();
                    obj4.a = ykb.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(qo6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(qo6.a0("CharactersPerMessage", null, 2131752178, qo6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
            ArrayList<TL_stats.TL_statsGroupTopAdmin> arrayList9 = qpcVar.top_admins;
            if (arrayList9 != null && !arrayList9.isEmpty()) {
                for (int i23 = 0; i23 < qpcVar.top_admins.size(); i23++) {
                    TL_stats.TL_statsGroupTopAdmin tL_statsGroupTopAdmin = qpcVar.top_admins.get(i23);
                    ArrayList<TLRPC.User> arrayList10 = qpcVar.users;
                    ?? obj5 = new Object();
                    obj5.a = ykb.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(qo6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(qo6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(qo6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    elbVar.U.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = qpcVar.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < qpcVar.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = qpcVar.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = qpcVar.users;
                    ?? obj6 = new Object();
                    obj6.a = ykb.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = qo6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    elbVar.T.add(obj6);
                }
            }
            an.h3(new Runnable(elbVar) {
                public final elb b;

                {
                    this.b = elbVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    rkb[] rkbVarArr22 = rkbVarArr2;
                    elb elbVar2 = this.b;
                    elbVar2.getClass();
                    switch (b2) {
                        case 0:
                            elbVar2.r = rkbVarArr22[0];
                            elbVar2.h = rkbVarArr22[1];
                            elbVar2.e = rkbVarArr22[2];
                            elbVar2.n = rkbVarArr22[3];
                            elbVar2.d = rkbVarArr22[4];
                            elbVar2.s = rkbVarArr22[5];
                            elbVar2.w = rkbVarArr22[6];
                            elbVar2.x = rkbVarArr22[7];
                            elbVar2.y = rkbVarArr22[8];
                            elbVar2.H = rkbVarArr22[9];
                            elbVar2.I = rkbVarArr22[10];
                            elbVar2.J = rkbVarArr22[11];
                            elbVar2.p0(rkbVarArr22);
                            return;
                        default:
                            elbVar2.d = rkbVarArr22[0];
                            elbVar2.L = rkbVarArr22[1];
                            elbVar2.M = rkbVarArr22[2];
                            elbVar2.N = rkbVarArr22[3];
                            elbVar2.O = rkbVarArr22[4];
                            elbVar2.P = rkbVarArr22[5];
                            elbVar2.e = rkbVarArr22[6];
                            elbVar2.Q = rkbVarArr22[7];
                            elbVar2.p0(rkbVarArr22);
                            return;
                    }
                }
            });
        }
    }

    public final void s0() {
        uyc uycVar = new uyc();
        uycVar.id = new ArrayList<>();
        ArrayList arrayList = this.y0;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = this.w0.get(this.v0); i2 < size; i2++) {
            if (((clb) arrayList.get(i2)).b == null) {
                uycVar.id.add(kq7.l1(((clb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        uycVar.channel = kq7.w1(this.currentAccount).j1(this.b);
        this.D0 = true;
        getConnectionsManager().sendRequest(uycVar, new yjb(this, (byte) 0));
    }

    public final void t0() {
        TLMethod<?> tLMethod;
        if (this.r0) {
            return;
        }
        boolean z = this.f0;
        long j = this.b;
        if (z) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.channel = kq7.w1(this.currentAccount).j1(j);
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.channel = kq7.w1(this.currentAccount).j1(j);
            tLMethod = tLMethod3;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new yjb(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void u0() {
        ArrayList arrayList = this.B0;
        arrayList.clear();
        ArrayList arrayList2 = this.A0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            clb clbVar = (clb) obj;
            vh7 f = this.G0.f(clbVar.b());
            if (f != null) {
                clbVar.b = f;
                arrayList.add(clbVar);
            }
        }
        this.x0.clear();
        arrayList2.clear();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(View view) {
        if (view instanceof qkb) {
            return;
        }
        if ((view instanceof iva) && !this.W.h1()) {
            Drawable background = view.getBackground();
            if (background instanceof kr2) {
                kr2 kr2Var = (kr2) background;
                if ((kr2Var.a instanceof ColorDrawable) && kr2Var.b != null) {
                    int v0 = ord.v0(null, ord.V6, false);
                    if (this.K0 == null || this.L0 != v0) {
                        this.L0 = v0;
                        this.K0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) kr2Var.a).setColor(ord.v0(null, ord.U6, false));
                    kr2Var.b.setColorFilter(this.K0);
                    view.invalidate();
                    return;
                }
            }
            kr2 kr2Var2 = new kr2(new ColorDrawable(ord.v0(null, ord.U6, false)), ord.Y0(org.telegram.messenger.a.b, 2131231238, ord.V6), 0, 0);
            kr2Var2.x = true;
            view.setBackground(kr2Var2);
        } else if (view instanceof qn1) {
            ((qn1) view).a();
        }
    }

    public final void x0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            ib5[] ib5VarArr = this.u0;
            if (i2 < ib5VarArr.length) {
                ib5 ib5Var = ib5VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ib5Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void y0(boolean z, float f) {
        for (int i = 0; i < this.u0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            ib5 ib5Var = this.u0[i];
            ib5Var.N = max;
            ib5Var.M = z;
            ib5Var.invalidate();
        }
        this.s0.invalidate();
    }

    public final void z0() {
        ArrayList arrayList = this.C0;
        arrayList.clear();
        arrayList.addAll(this.z0);
        arrayList.addAll(this.B0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$CC.comparingLong(new zi((byte) 4))));
    }
}
