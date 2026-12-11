package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class bl9 extends e implements nu7 {
    public static final ArrayList O = new ArrayList();
    public int E;
    public int F;
    public final dk9 G;
    public yi9 H;
    public int I;
    public final ArrayList J;
    public TL_stars.StarGiftAttribute K;
    public long L;
    public wo3 M;
    public boolean N;
    public final long a;
    public final long b;
    public final String c;
    public final sk9 d;
    public boolean e;
    public xkc f;
    public ya h;
    public View n;
    public dz8 r;
    public boolean s;
    public q05 w;
    public float x;
    public an4 y;

    public bl9(int i, long j, rk9 rk9Var) {
        super(null);
        this.G = new dk9(this);
        this.J = new ArrayList();
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        sk9 sk9Var = new sk9(this.currentAccount, 0L, new ak9(this, (byte) 2));
        this.d = sk9Var;
        sk9Var.b.clear();
        sk9Var.q = rk9Var;
        sk9Var.o();
        sk9Var.p(false);
    }

    public static bl9 f0(int i, boolean z) {
        rk9 rk9Var;
        int i2 = 0;
        o5b v = o5b.v(i, false);
        ArrayList arrayList = v.H;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && starGift.availability_resale > 0) {
                long e = djc.h(i).e();
                if (z) {
                    rk9Var = rk9.d;
                } else {
                    rk9Var = rk9.b;
                }
                bl9 bl9Var = new bl9(i, e, rk9Var);
                bl9Var.e = true;
                return bl9Var;
            }
        }
        v.U();
        return null;
    }

    public static String n0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet o0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String n0 = n0(str2);
                if (!n0.isEmpty()) {
                    hashSet.add(n0);
                }
            }
        }
        return hashSet;
    }

    public static void q0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            boolean p = q08.p(tL_starGiftUnique);
            ArrayList arrayList = O;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                WeakReference weakReference = (WeakReference) obj;
                sk9 sk9Var = (sk9) weakReference.get();
                if (sk9Var == null) {
                    arrayList.remove(weakReference);
                } else {
                    ArrayList arrayList3 = sk9Var.e;
                    if (sk9Var.a == i && (sk9Var.b.isEmpty() || sk9Var.k(tL_starGiftUnique.gift_id))) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList3.size()) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                                if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                    i3++;
                                } else if (q08.p(tL_starGiftUnique2)) {
                                    if (!p) {
                                        sk9Var.r(tL_starGiftUnique2);
                                    } else {
                                        arrayList3.set(i3, tL_starGiftUnique);
                                        xkc xkcVar = sk9Var.d;
                                        if (xkcVar != null) {
                                            xkcVar.a(Boolean.FALSE);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static Runnable t0(int i, boolean z, xkc xkcVar) {
        bl9 f0 = f0(i, z);
        if (f0 != null) {
            xkcVar.a(f0);
            return new uc((byte) 10);
        }
        ru7 f = ru7.f(i);
        ck9 ck9Var = new ck9(f, i, z, xkcVar);
        f.a(ck9Var, ru7.I3);
        return new yi9(f, ck9Var, (byte) 8);
    }

    public static double z0(long j) {
        if (j <= 0) {
            return -1.0d;
        }
        double c = hk.h(j, ik.a).e(ik.b).c();
        if (c <= 0.0d) {
            return -1.0d;
        }
        return c;
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl9.A0():void");
    }

    public final void B0(boolean z) {
        float f;
        float f2;
        dz8 dz8Var = this.r;
        if (dz8Var == null || this.s == z) {
            return;
        }
        this.s = z;
        dz8Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.95f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.95f;
        }
        scaleX.scaleY(f3).setInterpolator(r63.h).setDuration(320L).setListener(new ri4((byte) 27, this, z)).start();
    }

    public final void C0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl9.C0():void");
    }

    public final void a0(Uri uri) {
        sk9 sk9Var = this.d;
        sk9Var.C = true;
        HashSet o0 = o0(uri.getQueryParameter("collection"));
        if (!o0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList h0 = h0();
            int size = h0.size();
            int i = 0;
            while (i < size) {
                Object obj = h0.get(i);
                i++;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                String str = starGift.title;
                if (str != null && o0.contains(n0(str))) {
                    arrayList.add(Long.valueOf(starGift.id));
                }
            }
            int f = li7.s1(this.currentAccount).n4.w.f();
            while (arrayList.size() > f) {
                ah4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                sk9Var.s(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            sk9Var.v(rk9.d);
        } else if ("price_asc".equals(queryParameter)) {
            sk9Var.v(rk9.b);
        } else if ("price_desc".equals(queryParameter)) {
            sk9Var.v(rk9.c);
        } else if ("number".equals(queryParameter)) {
            sk9Var.v(rk9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            sk9Var.t(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            sk9Var.t(true, true, true);
        }
        HashSet o02 = o0(uri.getQueryParameter("model"));
        HashSet o03 = o0(uri.getQueryParameter("backdrop"));
        HashSet o04 = o0(uri.getQueryParameter("symbol"));
        wo3 wo3Var = new wo3(o02, o03, o04, (byte) 28);
        if (!o02.isEmpty() || !o03.isEmpty() || !o04.isEmpty()) {
            this.M = wo3Var;
        }
        sk9Var.C = false;
        if (sk9Var.D) {
            sk9Var.q();
        }
    }

    public final boolean b0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        sk9 sk9Var = this.d;
        int i = 0;
        if (z6) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = sk9Var.g;
                int size = arrayList.size();
                z4 = false;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    TLRPC.Document document2 = ((TL_stars.starGiftAttributeModel) obj).document;
                    if (document2 != null && document2.id == document.id) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z4 |= z5;
                }
            } else {
                z4 = false;
            }
            if (!z4) {
                return false;
            }
            ArrayList arrayList2 = sk9Var.g;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        sk9Var.k.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = sk9Var.h;
            int size3 = arrayList3.size();
            boolean z7 = false;
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                if (((TL_stars.starGiftAttributeBackdrop) obj3).backdrop_id == i3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z7 |= z3;
            }
            if (!z7) {
                return false;
            }
            ArrayList arrayList4 = sk9Var.h;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    sk9Var.l.add(Integer.valueOf(i5));
                }
            }
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
            return false;
        } else {
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = sk9Var.i;
                int size5 = arrayList5.size();
                z = false;
                int i6 = 0;
                while (i6 < size5) {
                    Object obj5 = arrayList5.get(i6);
                    i6++;
                    TLRPC.Document document5 = ((TL_stars.starGiftAttributePattern) obj5).document;
                    if (document5 != null && document5.id == document4.id) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z |= z2;
                }
            } else {
                z = false;
            }
            if (!z) {
                return false;
            }
            ArrayList arrayList6 = sk9Var.i;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        sk9Var.m.add(Long.valueOf(j2));
                    }
                }
            }
        }
        sk9Var.q();
        return true;
    }

    public final void c0() {
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getConnectionsManager().cancelRequest(((Integer) obj).intValue(), true);
        }
        arrayList.clear();
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 8));
        this.simpleActionBar.setTitle(jh6.M0(2131742612, null));
        o5b.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        hxb.h(jwb.a7, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        ya yaVar = new ya(this, this, new cq8(this, (byte) 10), new zj9(this), new dc8(this, (byte) 22), (byte) 4);
        this.h = yaVar;
        yaVar.h3.r = false;
        yaVar.setSpanCount(3);
        this.h.i(new ks1((byte) 11));
        this.h.j(new ao7(this, (byte) 14));
        frameLayout.addView(this.h, b1f.e(-1, -1, 119));
        dz8 dz8Var = new dz8(context, new mt8(this, (byte) 12), this.resourceProvider);
        this.r = dz8Var;
        this.s = false;
        dz8Var.setAlpha(0.0f);
        this.r.setScaleX(0.95f);
        this.r.setScaleY(0.95f);
        this.r.setVisibility(8);
        frameLayout.addView(this.r, b1f.e(-1, -1, 119));
        sk9 sk9Var = this.d;
        if (sk9Var.e.isEmpty() && !sk9Var.y && sk9Var.z) {
            B0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, b1f.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        q05 q05Var = new q05(this, baseSimpleGlass, this.resourceProvider, this.G);
        this.w = q05Var;
        q05Var.g.addOnLayoutChangeListener(new yl1(this, (byte) 8));
        this.simpleActionBar.addView(this.w.g, b1f.e(-2, 58, 53));
        int i = this.w.a;
        int M = am.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, am.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.w.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.w.i, layoutParams2);
        an4 an4Var = new an4(getParentActivity());
        this.y = an4Var;
        frameLayout.addView(an4Var, b1f.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        C0();
        return frameLayout;
    }

    public final void d0() {
        this.K = null;
        this.M = null;
        q05 q05Var = this.w;
        if (q05Var != null) {
            q05Var.j();
        }
        sk9 sk9Var = this.d;
        sk9Var.k.clear();
        sk9Var.l.clear();
        sk9Var.m.clear();
        HashSet hashSet = new HashSet(sk9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(sk9Var.c);
        sk9Var.u(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            sk9Var.s(arrayList2);
        } else if (isEmpty) {
            sk9Var.q();
        }
        C0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        q05 q05Var = this.w;
        if (q05Var != null) {
            if (i == ru7.B3) {
                q05Var.k();
            } else if (i == ru7.I3) {
                C0();
            }
        }
    }

    public final ArrayList e0() {
        ArrayList arrayList = new ArrayList();
        ArrayList h0 = h0();
        int size = h0.size();
        int i = 0;
        while (i < size) {
            Object obj = h0.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            c05 c05Var = new c05();
            c05Var.a = starGift.id;
            c05Var.b = starGift.title;
            c05Var.d = starGift.getDocument();
            c05Var.c = (int) starGift.availability_resale;
            c05Var.h = z0(starGift.resell_min_stars);
            c05Var.j = starGift.is_new;
            arrayList.add(c05Var);
        }
        return arrayList;
    }

    public final int g0() {
        sk9 sk9Var = this.d;
        int size = sk9Var.h.size();
        int size2 = sk9Var.i.size();
        int hashCode = sk9Var.n.hashCode();
        int hashCode2 = sk9Var.o.hashCode();
        return sk9Var.p.hashCode() + ((hashCode2 + ((hashCode + ((size2 + ((size + (sk9Var.g.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList h0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = o5b.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new or7((byte) 18));
        return arrayList;
    }

    public final boolean i0() {
        sk9 sk9Var = this.d;
        HashSet hashSet = new HashSet(sk9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        if (hashSet.equals(new HashSet(arrayList)) && sk9Var.k.isEmpty() && sk9Var.l.isEmpty() && sk9Var.m.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().H0) && vo2.h(getThemedColor(jwb.a7)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        int M0;
        sk9 sk9Var = this.d;
        if (!sk9Var.y && !sk9Var.z && (this.h.getLayoutManager() instanceof pa6) && (M0 = ((pa6) this.h.getLayoutManager()).M0()) != -1 && M0 >= sk9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void k0(int i, int i2, int i3, int i4) {
        int i5 = i2 - i;
        if (i5 != i4 - i3) {
            this.simpleActionBar.setTitleMinSideInset(am.M(6.0f) + i5);
        }
    }

    public final void l0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == djc.h(this.currentAccount).e()) {
            this.d.r(tL_starGiftUnique);
            m41 b0 = m41.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = jh6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            e41 O2 = b0.O(document, M0, jh6.a0(null, null, 2131752863, xz6.m(tL_starGiftUnique.num, ',', sb)));
            O2.s = false;
            O2.j();
            this.y.c(true);
            return;
        }
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        ek9 ek9Var = new ek9(bundle, tL_starGiftUnique, j);
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof vy0) && z) {
                ((vy0) dialog).M0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(ek9Var, false, z);
            }
        } else {
            presentFragment(ek9Var, true, z);
        }
        xkc xkcVar = this.f;
        if (xkcVar != null) {
            xkcVar.a(Boolean.valueOf(z));
        }
    }

    public final void m0(HashSet hashSet) {
        sk9 sk9Var = this.d;
        if (hashSet.equals(new HashSet(sk9Var.b))) {
            return;
        }
        this.K = null;
        this.M = null;
        ArrayList h0 = h0();
        ArrayList arrayList = new ArrayList();
        int size = h0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = h0.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (hashSet.contains(Long.valueOf(starGift.id))) {
                arrayList.add(Long.valueOf(starGift.id));
            }
        }
        if (h0.size() > 1 && arrayList.size() == h0.size()) {
            arrayList.clear();
        }
        int f = li7.s1(this.currentAccount).n4.w.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                ah4.v(1, arrayList);
            }
            m41.b0(this).Q(2131623982, 36, jh6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!sk9Var.b.contains(l)) {
                this.w.x.a(longValue);
            }
        }
        sk9Var.s(arrayList);
        C0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        q05 q05Var = this.w;
        if (q05Var != null && q05Var.m.hasFocus()) {
            if (z) {
                q05 q05Var2 = this.w;
                if (q05Var2.m.hasFocus()) {
                    am.w1(q05Var2.m);
                    q05Var2.g();
                    return false;
                }
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, ru7.B3);
        getNotificationCenter().a(this, ru7.I3);
        o5b.v(this.currentAccount, false).m();
        o5b.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.d.i();
        c0();
        this.H = null;
        this.K = null;
        this.M = null;
        this.N = true;
        getNotificationCenter().n(this, ru7.B3);
        getNotificationCenter().n(this, ru7.I3);
        q05 q05Var = this.w;
        if (q05Var != null) {
            am.r(q05Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null && qtaVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, am.m);
        }
        this.E = i2;
        this.F = Math.max(i4, am.n);
        if (this.h == null) {
            return;
        }
        int M = am.M(83.0f) + oh0.h(this.E);
        int i5 = -oh0.g(this.E);
        int i6 = -oh0.g(this.F);
        am.y3(this.h, am.M(8.67f), i5, am.M(8.67f), i6);
        this.h.setPadding(0, (am.M(10.0f) + M) - i5, 0, (am.M(12.0f) + this.F) - i6);
        am.y3(this.r, 0, M, 0, 0);
        A0();
    }

    public final void p0(ggc ggcVar) {
        Object obj = ggcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            d3b d3bVar = new d3b(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            d3bVar.n2();
            d3bVar.d2 = this.e;
            d3bVar.M2 = new zj9(this);
            q05 q05Var = this.w;
            if (q05Var != null) {
                q05Var.i(q05Var.m.getText().toString().trim());
            }
            d3bVar.j2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            d3bVar.L2 = new zj9(this);
            showDialog(d3bVar);
        }
    }

    public final void r0(int i) {
        boolean z;
        int i2;
        int i3;
        HashSet x0;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        Activity parentActivity = getParentActivity();
        if (z) {
            i2 = 2131749407;
        } else {
            i2 = 2131749388;
        }
        String M0 = jh6.M0(i2, null);
        if (z) {
            i3 = 2131749685;
        } else {
            i3 = 2131749682;
        }
        String M02 = jh6.M0(i3, null);
        if (z) {
            x0 = v0();
        } else {
            x0 = x0();
        }
        g05 g05Var = new g05(parentActivity, i, M0, M02, x0, new ua((byte) 6, this, z), this.resourceProvider);
        jx6 jx6Var = new jx6(this, z, g05Var, (byte) 17);
        jx6Var.run();
        y0(g05Var, jx6Var);
    }

    public final void s0() {
        g05 g05Var = new g05(getParentActivity(), 0, jh6.M0(2131749690, null), jh6.M0(2131745492, null), new HashSet(this.d.b), new ak9(this, (byte) 1), this.resourceProvider);
        int f = li7.s1(this.currentAccount).n4.w.f();
        String H = jh6.H(',', "Gift2ResaleCollectionsLimit", f);
        g05Var.n1 = Math.max(1, f);
        g05Var.o1 = H;
        g05Var.D0(e0());
        y0(g05Var, new yi9(this, g05Var, (byte) 4));
    }

    public final void u0() {
        sk9 sk9Var = this.d;
        if (sk9Var.m()) {
            ku2.u(null, 2131749688, m41.b0(this), 2131624069, 36);
            return;
        }
        long longValue = ((Long) sk9Var.b.get(0)).longValue();
        g05 g05Var = new g05(getParentActivity(), 1, jh6.M0(2131749390, null), jh6.M0(2131749683, null), w0(), new ak9(this, (byte) 0), this.resourceProvider);
        HashMap hashMap = new HashMap();
        boolean[] zArr = new boolean[1];
        p98 p98Var = new p98(this, hashMap, g05Var, (byte) 25);
        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
        getresalestargifts.gift_id = longValue;
        getresalestargifts.offset = "";
        getresalestargifts.limit = 100;
        getresalestargifts.sort_by_price = true;
        sk9Var.w(getresalestargifts);
        this.J.add(Integer.valueOf(getConnectionsManager().sendRequest(getresalestargifts, new jv0(hashMap, zArr, g05Var, p98Var, (byte) 18))));
        g05Var.l1 = new yp1(this, zArr, g05Var, longValue, hashMap, (byte) 1);
        p98Var.run();
        y0(g05Var, p98Var);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final HashSet v0() {
        HashSet hashSet = new HashSet();
        sk9 sk9Var = this.d;
        if (!sk9Var.l.isEmpty()) {
            ArrayList arrayList = sk9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                if (!sk9Var.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id))) {
                    hashSet.add(Long.valueOf(stargiftattributebackdrop.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet w0() {
        HashSet hashSet = new HashSet();
        sk9 sk9Var = this.d;
        if (!sk9Var.k.isEmpty()) {
            ArrayList arrayList = sk9Var.g;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !sk9Var.k.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet x0() {
        HashSet hashSet = new HashSet();
        sk9 sk9Var = this.d;
        if (!sk9Var.m.isEmpty()) {
            ArrayList arrayList = sk9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !sk9Var.m.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void y0(g05 g05Var, Runnable runnable) {
        n05 n05Var;
        this.I = g0();
        yi9 yi9Var = new yi9(g05Var, runnable, (byte) 5);
        this.H = yi9Var;
        q05 q05Var = this.w;
        yi9 yi9Var2 = new yi9(this, yi9Var, (byte) 6);
        k7d k7dVar = q05Var.G;
        q05Var.G = null;
        final ci4 ci4Var = new ci4(k7dVar, yi9Var2, (byte) 13);
        g05Var.Q0 = true;
        g05Var.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                ci4 ci4Var2 = ci4Var;
                switch (b) {
                    case 0:
                        ci4Var2.run();
                        return;
                    default:
                        ci4Var2.run();
                        return;
                }
            }
        };
        if (q05Var.b.showDialog(g05Var, new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                ci4 ci4Var2 = ci4Var;
                switch (b) {
                    case 0:
                        ci4Var2.run();
                        return;
                    default:
                        ci4Var2.run();
                        return;
                }
            }
        }) == null) {
            if (this.H == yi9Var) {
                this.H = null;
            }
        } else if (k7dVar != null && (n05Var = (n05) k7dVar.d) != null) {
            n05Var.b(true);
        }
    }

    public bl9(long j, String str, long j2, ewb ewbVar) {
        super(null);
        this.G = new dk9(this);
        this.J = new ArrayList();
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = ewbVar;
        sk9 sk9Var = new sk9(this.currentAccount, j2, new ak9(this, (byte) 2));
        this.d = sk9Var;
        sk9Var.p(false);
    }
}
