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
import android.widget.LinearLayout;
import android.widget.TextView;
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
public class hm9 extends e implements nv7 {
    public static final ArrayList Q = new ArrayList();
    public float E;
    public qn4 F;
    public int G;
    public int H;
    public final il9 I;
    public dk9 J;
    public int K;
    public final ArrayList L;
    public TL_stars.StarGiftAttribute M;
    public long N;
    public lp3 O;
    public boolean P;
    public final long a;
    public final long b;
    public final String c;
    public final xl9 d;
    public boolean e;
    public xmc f;
    public za h;
    public View n;
    public FrameLayout r;
    public yi2 s;
    public j09 w;
    public boolean x;
    public i15 y;

    public hm9(int i, long j, wl9 wl9Var) {
        super(null);
        this.I = new il9(this);
        this.L = new ArrayList();
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        xl9 xl9Var = new xl9(this.currentAccount, 0L, new el9(this, (byte) 2));
        this.d = xl9Var;
        xl9Var.b.clear();
        xl9Var.q = wl9Var;
        xl9Var.p();
        xl9Var.q(false);
    }

    public static hm9 f0(int i, boolean z) {
        wl9 wl9Var;
        int i2 = 0;
        d7b v = d7b.v(i, false);
        ArrayList arrayList = v.H;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && starGift.availability_resale > 0) {
                long e = dlc.h(i).e();
                if (z) {
                    wl9Var = wl9.d;
                } else {
                    wl9Var = wl9.b;
                }
                hm9 hm9Var = new hm9(i, e, wl9Var);
                hm9Var.e = true;
                return hm9Var;
            }
        }
        v.U();
        return null;
    }

    public static String m0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet n0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String m0 = m0(str2);
                if (!m0.isEmpty()) {
                    hashSet.add(m0);
                }
            }
        }
        return hashSet;
    }

    public static void p0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            boolean p = v18.p(tL_starGiftUnique);
            ArrayList arrayList = Q;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                WeakReference weakReference = (WeakReference) obj;
                xl9 xl9Var = (xl9) weakReference.get();
                if (xl9Var == null) {
                    arrayList.remove(weakReference);
                } else {
                    ArrayList arrayList3 = xl9Var.e;
                    if (xl9Var.a == i && (xl9Var.b.isEmpty() || xl9Var.k(tL_starGiftUnique.gift_id))) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList3.size()) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                                if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                    i3++;
                                } else if (v18.p(tL_starGiftUnique2)) {
                                    if (!p) {
                                        xl9Var.s(tL_starGiftUnique2);
                                    } else {
                                        arrayList3.set(i3, tL_starGiftUnique);
                                        xmc xmcVar = xl9Var.d;
                                        if (xmcVar != null) {
                                            xmcVar.a(Boolean.FALSE);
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

    public static Runnable s0(int i, boolean z, xmc xmcVar) {
        hm9 f0 = f0(i, z);
        if (f0 != null) {
            xmcVar.a(f0);
            return new vc((byte) 10);
        }
        rv7 f = rv7.f(i);
        hl9 hl9Var = new hl9(f, i, z, xmcVar);
        f.a(hl9Var, rv7.I3);
        return new dk9(f, hl9Var, (byte) 9);
    }

    public static double y0(long j) {
        if (j <= 0) {
            return -1.0d;
        }
        double c = ik.h(j, jk.a).e(jk.b).c();
        if (c <= 0.0d) {
            return -1.0d;
        }
        return c;
    }

    public final void A0(boolean z) {
        float f;
        float f2;
        j09 j09Var = this.w;
        if (j09Var == null || this.x == z) {
            return;
        }
        this.x = z;
        j09Var.setVisibility(0);
        ViewPropertyAnimator animate = this.w.animate();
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
        scaleX.scaleY(f3).setInterpolator(f73.h).setDuration(320L).setListener(new fj4((byte) 27, this, z)).start();
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm9.B0():void");
    }

    public final void a0(Uri uri) {
        xl9 xl9Var = this.d;
        xl9Var.C = true;
        HashSet n0 = n0(uri.getQueryParameter("collection"));
        if (!n0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList h0 = h0();
            int size = h0.size();
            int i = 0;
            while (i < size) {
                Object obj = h0.get(i);
                i++;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                String str = starGift.title;
                if (str != null && n0.contains(m0(str))) {
                    arrayList.add(Long.valueOf(starGift.id));
                }
            }
            int f = lj7.s1(this.currentAccount).n4.w.f();
            while (arrayList.size() > f) {
                io4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                xl9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            xl9Var.w(wl9.d);
        } else if ("price_asc".equals(queryParameter)) {
            xl9Var.w(wl9.b);
        } else if ("price_desc".equals(queryParameter)) {
            xl9Var.w(wl9.c);
        } else if ("number".equals(queryParameter)) {
            xl9Var.w(wl9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            xl9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            xl9Var.u(true, true, true);
        }
        HashSet n02 = n0(uri.getQueryParameter("model"));
        HashSet n03 = n0(uri.getQueryParameter("backdrop"));
        HashSet n04 = n0(uri.getQueryParameter("symbol"));
        lp3 lp3Var = new lp3(n02, n03, n04, (byte) 29);
        if (!n02.isEmpty() || !n03.isEmpty() || !n04.isEmpty()) {
            this.O = lp3Var;
        }
        xl9Var.C = false;
        if (xl9Var.D) {
            xl9Var.r();
        }
    }

    public final boolean b0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        xl9 xl9Var = this.d;
        int i = 0;
        if (z6) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = xl9Var.g;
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
            ArrayList arrayList2 = xl9Var.g;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        xl9Var.k.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = xl9Var.h;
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
            ArrayList arrayList4 = xl9Var.h;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    xl9Var.l.add(Integer.valueOf(i5));
                }
            }
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
            return false;
        } else {
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = xl9Var.i;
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
            ArrayList arrayList6 = xl9Var.i;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        xl9Var.m.add(Long.valueOf(j2));
                    }
                }
            }
        }
        xl9Var.r();
        return true;
    }

    public final void c0() {
        ArrayList arrayList = this.L;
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 8));
        this.simpleActionBar.setTitle(hi6.M0(2131742595, null));
        d7b.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        ezb.h(cyb.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za(this, this, new fr8(this, (byte) 10), new dl9(this), new id8(this, (byte) 23), (byte) 4);
        this.h = zaVar;
        zaVar.h3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new js1((byte) 11));
        this.h.k(new zo7(this, (byte) 14));
        frameLayout.addView(this.h, h3f.e(-1, -1, 119));
        j09 j09Var = new j09(context, new View.OnClickListener(this) {
            public final hm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hm9 hm9Var = this.b;
                switch (b) {
                    case 0:
                        xl9 xl9Var = hm9Var.d;
                        if (!hm9Var.i0() && TextUtils.isEmpty(xl9Var.c)) {
                            xl9Var.s = xl9Var.g();
                            xl9Var.t = xl9Var.h();
                            xl9Var.u = true;
                        } else {
                            xl9Var.j();
                        }
                        hm9Var.d0();
                        return;
                    default:
                        xl9 xl9Var2 = hm9Var.d;
                        if (xl9Var2.o()) {
                            xl9Var2.u(true, true, true);
                        } else {
                            xl9Var2.u(true, false, false);
                        }
                        hm9Var.B0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.w = j09Var;
        this.x = false;
        j09Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, h3f.e(-1, -1, 119));
        xl9 xl9Var = this.d;
        if (xl9Var.e.isEmpty() && !xl9Var.y && xl9Var.z) {
            A0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, h3f.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        i15 i15Var = new i15(this, baseSimpleGlass, this.resourceProvider, this.I);
        this.y = i15Var;
        this.simpleActionBar.addView(i15Var.g, h3f.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(bm.M(4.0f), 0, bm.M(15.0f), 0);
        linearLayout.setOrientation(0);
        yi2 yi2Var = new yi2(24, this.resourceProvider, context);
        this.s = yi2Var;
        yi2Var.b(cyb.b7, cyb.d7, cyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(xl9Var.o(), false);
        yi2Var.setDrawBackgroundAsArc(10);
        yi2Var.setTranslationX(bm.M(4.0f));
        yi2Var.setScaleX(0.8f);
        yi2Var.setScaleY(0.8f);
        linearLayout.addView(yi2Var, h3f.r(26, 26, 16));
        TextView textView = new TextView(context);
        ezb.X(textView, cyb.A6, this.resourceProvider);
        zu2.p(14.0f, 1, 2131749366, textView, null);
        linearLayout.addView(textView, h3f.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        FrameLayout frameLayout3 = this.r;
        rm0 c = baseSimpleGlass.c.c(frameLayout3, null, false);
        c.q(q4e.l(this.resourceProvider));
        c.r(bm.M(8.0f));
        c.s(bm.M(20.0f));
        frameLayout3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final hm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                hm9 hm9Var = this.b;
                switch (b) {
                    case 0:
                        xl9 xl9Var2 = hm9Var.d;
                        if (!hm9Var.i0() && TextUtils.isEmpty(xl9Var2.c)) {
                            xl9Var2.s = xl9Var2.g();
                            xl9Var2.t = xl9Var2.h();
                            xl9Var2.u = true;
                        } else {
                            xl9Var2.j();
                        }
                        hm9Var.d0();
                        return;
                    default:
                        xl9 xl9Var22 = hm9Var.d;
                        if (xl9Var22.o()) {
                            xl9Var22.u(true, true, true);
                        } else {
                            xl9Var22.u(true, false, false);
                        }
                        hm9Var.B0();
                        return;
                }
            }
        });
        this.r.addView(linearLayout, h3f.c(-1.0f, -2));
        r9f.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, h3f.e(-2, 56, 81));
        if (!xl9Var.g() || (!xl9Var.h() && !xl9Var.f())) {
            this.r.setVisibility(8);
        }
        int i = this.y.a;
        int M = bm.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.y.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.y.i, layoutParams2);
        qn4 qn4Var = new qn4(getParentActivity());
        this.F = qn4Var;
        frameLayout.addView(qn4Var, h3f.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        B0();
        return frameLayout;
    }

    public final void d0() {
        this.M = null;
        this.O = null;
        i15 i15Var = this.y;
        if (i15Var != null) {
            i15Var.j();
        }
        xl9 xl9Var = this.d;
        xl9Var.k.clear();
        xl9Var.l.clear();
        xl9Var.m.clear();
        HashSet hashSet = new HashSet(xl9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(xl9Var.c);
        xl9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            xl9Var.t(arrayList2);
        } else if (isEmpty) {
            xl9Var.r();
        }
        B0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        i15 i15Var = this.y;
        if (i15Var != null) {
            if (i == rv7.B3) {
                i15Var.k();
            } else if (i == rv7.I3) {
                B0();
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
            u05 u05Var = new u05();
            u05Var.a = starGift.id;
            u05Var.b = starGift.title;
            u05Var.d = starGift.getDocument();
            u05Var.c = (int) starGift.availability_resale;
            u05Var.h = y0(starGift.resell_min_stars);
            u05Var.j = starGift.is_new;
            arrayList.add(u05Var);
        }
        return arrayList;
    }

    public final int g0() {
        xl9 xl9Var = this.d;
        int size = xl9Var.h.size();
        int size2 = xl9Var.i.size();
        int hashCode = xl9Var.n.hashCode();
        int hashCode2 = xl9Var.o.hashCode();
        return xl9Var.p.hashCode() + ((hashCode2 + ((hashCode + ((size2 + ((size + (xl9Var.g.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList h0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = d7b.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new ns7((byte) 18));
        return arrayList;
    }

    public final boolean i0() {
        xl9 xl9Var = this.d;
        HashSet hashSet = new HashSet(xl9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        if (hashSet.equals(new HashSet(arrayList)) && xl9Var.k.isEmpty() && xl9Var.l.isEmpty() && xl9Var.m.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().H0) && hp2.h(getThemedColor(cyb.U6)) > 0.699999988079071d) {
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
        xl9 xl9Var = this.d;
        if (!xl9Var.y && !xl9Var.z && (this.h.getLayoutManager() instanceof nb6) && (M0 = ((nb6) this.h.getLayoutManager()).M0()) != -1 && M0 >= xl9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void k0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == dlc.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            m41 b0 = m41.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = hi6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            e41 O = b0.O(document, M0, hi6.a0(null, null, 2131752863, d37.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
            this.F.c(true);
            return;
        }
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        jl9 jl9Var = new jl9(bundle, tL_starGiftUnique, j);
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof vy0) && z) {
                ((vy0) dialog).M0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(jl9Var, false, z);
            }
        } else {
            presentFragment(jl9Var, true, z);
        }
        xmc xmcVar = this.f;
        if (xmcVar != null) {
            xmcVar.a(Boolean.valueOf(z));
        }
    }

    public final void l0(HashSet hashSet) {
        xl9 xl9Var = this.d;
        if (hashSet.equals(new HashSet(xl9Var.b))) {
            return;
        }
        this.M = null;
        this.O = null;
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
        int f = lj7.s1(this.currentAccount).n4.w.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                io4.v(1, arrayList);
            }
            m41.b0(this).Q(2131623982, 36, hi6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!xl9Var.b.contains(l)) {
                this.y.x.q(longValue);
            }
        }
        xl9Var.t(arrayList);
        B0();
    }

    public final void o0(gic gicVar) {
        Object obj = gicVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            s4b s4bVar = new s4b(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            s4bVar.m2();
            s4bVar.d2 = this.e;
            s4bVar.M2 = new dl9(this);
            i15 i15Var = this.y;
            if (i15Var != null) {
                i15Var.i(i15Var.m.getText().toString().trim());
            }
            s4bVar.i2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            s4bVar.L2 = new dl9(this);
            showDialog(s4bVar);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        i15 i15Var = this.y;
        if (i15Var != null && i15Var.m.hasFocus()) {
            if (z) {
                i15 i15Var2 = this.y;
                if (i15Var2.m.hasFocus()) {
                    bm.w1(i15Var2.m);
                    i15Var2.g();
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
        getNotificationCenter().a(this, rv7.B3);
        getNotificationCenter().a(this, rv7.I3);
        d7b.v(this.currentAccount, false).m();
        d7b.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.d.i();
        c0();
        this.J = null;
        this.M = null;
        this.O = null;
        this.P = true;
        getNotificationCenter().n(this, rv7.B3);
        getNotificationCenter().n(this, rv7.I3);
        i15 i15Var = this.y;
        if (i15Var != null) {
            bm.r(i15Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        bva bvaVar = this.simpleActionBar;
        if (bvaVar != null && bvaVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, bm.m);
        }
        this.G = i2;
        this.H = Math.max(i4, bm.n);
        if (this.h == null) {
            return;
        }
        int M = bm.M(83.0f) + oh0.h(this.G);
        int i5 = -oh0.g(this.G);
        int i6 = -oh0.g(this.H);
        bm.y3(this.h, bm.M(8.67f), i5, bm.M(8.67f), i6);
        this.h.setPadding(0, (bm.M(10.0f) + M) - i5, 0, (bm.M(56.0f) + this.H) - i6);
        bm.y3(this.w, 0, M, 0, 0);
        bm.y3(this.r, 0, 0, 0, this.H);
        z0();
    }

    public final void q0(int i) {
        boolean z;
        int i2;
        int i3;
        HashSet w0;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        Activity parentActivity = getParentActivity();
        if (z) {
            i2 = 2131749398;
        } else {
            i2 = 2131749379;
        }
        String M0 = hi6.M0(i2, null);
        if (z) {
            i3 = 2131749676;
        } else {
            i3 = 2131749673;
        }
        String M02 = hi6.M0(i3, null);
        if (z) {
            w0 = u0();
        } else {
            w0 = w0();
        }
        y05 y05Var = new y05(parentActivity, i, M0, M02, w0, new va((byte) 6, this, z), this.resourceProvider);
        hy6 hy6Var = new hy6(this, z, y05Var, (byte) 17);
        hy6Var.run();
        x0(y05Var, hy6Var);
    }

    public final void r0() {
        y05 y05Var = new y05(getParentActivity(), 0, hi6.M0(2131749683, null), hi6.M0(2131745476, null), new HashSet(this.d.b), new el9(this, (byte) 1), this.resourceProvider);
        int f = lj7.s1(this.currentAccount).n4.w.f();
        String H = hi6.H(',', "Gift2ResaleCollectionsLimit", f);
        y05Var.n1 = Math.max(1, f);
        y05Var.o1 = H;
        y05Var.D0(e0());
        x0(y05Var, new dk9(this, y05Var, (byte) 5));
    }

    public final void t0() {
        xl9 xl9Var = this.d;
        if (xl9Var.m()) {
            zu2.u(null, 2131749679, m41.b0(this), 2131624069, 36);
            return;
        }
        long longValue = ((Long) xl9Var.b.get(0)).longValue();
        y05 y05Var = new y05(getParentActivity(), 1, hi6.M0(2131749381, null), hi6.M0(2131749674, null), v0(), new el9(this, (byte) 0), this.resourceProvider);
        HashMap hashMap = new HashMap();
        boolean[] zArr = new boolean[1];
        ua8 ua8Var = new ua8(this, hashMap, y05Var, (byte) 27);
        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
        getresalestargifts.gift_id = longValue;
        getresalestargifts.offset = "";
        getresalestargifts.limit = 100;
        getresalestargifts.sort_by_price = true;
        xl9Var.x(getresalestargifts);
        this.L.add(Integer.valueOf(getConnectionsManager().sendRequest(getresalestargifts, new jv0(hashMap, zArr, y05Var, ua8Var, (byte) 18))));
        y05Var.l1 = new xp1(this, zArr, y05Var, longValue, hashMap, (byte) 1);
        ua8Var.run();
        x0(y05Var, ua8Var);
    }

    public final HashSet u0() {
        HashSet hashSet = new HashSet();
        xl9 xl9Var = this.d;
        if (!xl9Var.l.isEmpty()) {
            ArrayList arrayList = xl9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                if (!xl9Var.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id))) {
                    hashSet.add(Long.valueOf(stargiftattributebackdrop.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final HashSet v0() {
        HashSet hashSet = new HashSet();
        xl9 xl9Var = this.d;
        if (!xl9Var.k.isEmpty()) {
            ArrayList arrayList = xl9Var.g;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !xl9Var.k.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet w0() {
        HashSet hashSet = new HashSet();
        xl9 xl9Var = this.d;
        if (!xl9Var.m.isEmpty()) {
            ArrayList arrayList = xl9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !xl9Var.m.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void x0(y05 y05Var, Runnable runnable) {
        f15 f15Var;
        this.K = g0();
        dk9 dk9Var = new dk9(y05Var, runnable, (byte) 6);
        this.J = dk9Var;
        i15 i15Var = this.y;
        dk9 dk9Var2 = new dk9(this, dk9Var, (byte) 7);
        o9d o9dVar = i15Var.G;
        i15Var.G = null;
        final ri4 ri4Var = new ri4(o9dVar, dk9Var2, (byte) 12);
        y05Var.Q0 = true;
        y05Var.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                ri4 ri4Var2 = ri4Var;
                switch (b) {
                    case 0:
                        ri4Var2.run();
                        return;
                    default:
                        ri4Var2.run();
                        return;
                }
            }
        };
        if (i15Var.b.showDialog(y05Var, new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                ri4 ri4Var2 = ri4Var;
                switch (b) {
                    case 0:
                        ri4Var2.run();
                        return;
                    default:
                        ri4Var2.run();
                        return;
                }
            }
        }) == null) {
            if (this.J == dk9Var) {
                this.J = null;
            }
        } else if (o9dVar != null && (f15Var = (f15) o9dVar.d) != null) {
            f15Var.b(true);
        }
    }

    public final void z0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm9.z0():void");
    }

    public hm9(long j, String str, long j2, yxb yxbVar) {
        super(null);
        this.I = new il9(this);
        this.L = new ArrayList();
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = yxbVar;
        xl9 xl9Var = new xl9(this.currentAccount, j2, new el9(this, (byte) 2));
        this.d = xl9Var;
        xl9Var.q(false);
    }
}
