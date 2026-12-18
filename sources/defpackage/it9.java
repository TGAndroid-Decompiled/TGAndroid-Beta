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
public class it9 extends e implements r18 {
    public static final ArrayList U = new ArrayList();
    public float H;
    public jr4 I;
    public int J;
    public int K;
    public final is9 L;
    public of9 M;
    public int N;
    public final ArrayList O;
    public TL_stars.StarGiftAttribute P;
    public long Q;
    public e29 R;
    public boolean S;
    public mi6 T;
    public final long a;
    public final long b;
    public final String c;
    public final ys9 d;
    public boolean e;
    public yvc f;
    public za h;
    public View n;
    public FrameLayout r;
    public ck2 s;
    public qs9 w;
    public boolean x;
    public m55 y;

    public it9(int i, long j, xs9 xs9Var) {
        super(null);
        this.L = new is9(this);
        this.O = new ArrayList();
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        ys9 ys9Var = new ys9(this.currentAccount, 0L, new ds9(this, (byte) 2));
        this.d = ys9Var;
        ys9Var.b.clear();
        ys9Var.r = xs9Var;
        ys9Var.p();
        ys9Var.q(false);
    }

    public static Runnable A0(int i, boolean z, yvc yvcVar) {
        it9 l0 = l0(i, z);
        if (l0 != null) {
            yvcVar.a(l0);
            return new vc((byte) 10);
        }
        v18 f = v18.f(i);
        hs9 hs9Var = new hs9(f, i, z, yvcVar);
        f.a(hs9Var, v18.I3);
        return new of9(f, hs9Var, (byte) 22);
    }

    public static double H0(long j) {
        if (j <= 0) {
            return -1.0d;
        }
        double c = jk.h(j, kk.a).e(kk.b).c();
        if (c <= 0.0d) {
            return -1.0d;
        }
        return c;
    }

    public static it9 l0(int i, boolean z) {
        xs9 xs9Var;
        int i2 = 0;
        afb v = afb.v(i, false);
        ArrayList arrayList = v.H;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && starGift.availability_resale > 0) {
                long e = ztc.h(i).e();
                if (z) {
                    xs9Var = xs9.d;
                } else {
                    xs9Var = xs9.b;
                }
                it9 it9Var = new it9(i, e, xs9Var);
                it9Var.e = true;
                return it9Var;
            }
        }
        v.U();
        return null;
    }

    public static String t0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet u0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String t0 = t0(str2);
                if (!t0.isEmpty()) {
                    hashSet.add(t0);
                }
            }
        }
        return hashSet;
    }

    public static void w0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            boolean p = j88.p(tL_starGiftUnique);
            ArrayList arrayList = U;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                WeakReference weakReference = (WeakReference) obj;
                ys9 ys9Var = (ys9) weakReference.get();
                if (ys9Var == null) {
                    arrayList.remove(weakReference);
                } else {
                    ArrayList arrayList3 = ys9Var.e;
                    if (ys9Var.a == i && (ys9Var.b.isEmpty() || ys9Var.k(tL_starGiftUnique.gift_id))) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList3.size()) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                                if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                    i3++;
                                } else if (j88.p(tL_starGiftUnique2)) {
                                    if (!p) {
                                        ys9Var.s(tL_starGiftUnique2);
                                    } else {
                                        arrayList3.set(i3, tL_starGiftUnique);
                                        yvc yvcVar = ys9Var.d;
                                        if (yvcVar != null) {
                                            yvcVar.a(Boolean.FALSE);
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

    public final void B0() {
        ys9 ys9Var = this.d;
        if (ys9Var.m()) {
            xv2.v(null, 2131749655, d51.b0(this), 2131624083, 36);
            return;
        }
        long longValue = ((Long) ys9Var.b.get(0)).longValue();
        c55 c55Var = new c55(getParentActivity(), 1, on6.M0(2131749357, null), on6.M0(2131749650, null), E0(), new ds9(this, (byte) 0), this.resourceProvider);
        HashMap hashMap = new HashMap();
        boolean[] zArr = new boolean[1];
        es9 es9Var = new es9(this, hashMap, c55Var, (byte) 0);
        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
        getresalestargifts.gift_id = longValue;
        getresalestargifts.offset = "";
        getresalestargifts.limit = 100;
        getresalestargifts.sort_by_price = true;
        ys9Var.x(getresalestargifts);
        this.O.add(Integer.valueOf(getConnectionsManager().sendRequest(getresalestargifts, new xv0(hashMap, zArr, c55Var, es9Var, (byte) 18))));
        c55Var.o1 = new tq1(this, zArr, c55Var, longValue, hashMap, (byte) 1);
        es9Var.run();
        G0(c55Var, es9Var);
    }

    public final void C0() {
        if (getParentActivity() == null) {
            return;
        }
        m55 m55Var = this.y;
        if (m55Var != null) {
            m55Var.i(m55Var.m.getText().toString().trim());
        }
        new wsc(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public final HashSet D0() {
        HashSet hashSet = new HashSet();
        ys9 ys9Var = this.d;
        if (!ys9Var.m.isEmpty()) {
            ArrayList arrayList = ys9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                if (!ys9Var.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id))) {
                    hashSet.add(Long.valueOf(stargiftattributebackdrop.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet E0() {
        HashSet hashSet = new HashSet();
        ys9 ys9Var = this.d;
        if (!ys9Var.l.isEmpty()) {
            ArrayList arrayList = ys9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !ys9Var.l.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet F0() {
        HashSet hashSet = new HashSet();
        ys9 ys9Var = this.d;
        if (!ys9Var.n.isEmpty()) {
            ArrayList arrayList = ys9Var.j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !ys9Var.n.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void G0(c55 c55Var, Runnable runnable) {
        j55 j55Var;
        this.N = n0();
        of9 of9Var = new of9(c55Var, runnable, (byte) 19);
        this.M = of9Var;
        m55 m55Var = this.y;
        of9 of9Var2 = new of9(this, of9Var, (byte) 20);
        zjd zjdVar = m55Var.G;
        m55Var.G = null;
        final hm4 hm4Var = new hm4(zjdVar, of9Var2, (byte) 19);
        c55Var.T0 = true;
        c55Var.J0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                hm4 hm4Var2 = hm4Var;
                switch (b) {
                    case 0:
                        hm4Var2.run();
                        return;
                    default:
                        hm4Var2.run();
                        return;
                }
            }
        };
        if (m55Var.b.showDialog(c55Var, new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                hm4 hm4Var2 = hm4Var;
                switch (b) {
                    case 0:
                        hm4Var2.run();
                        return;
                    default:
                        hm4Var2.run();
                        return;
                }
            }
        }) == null) {
            if (this.M == of9Var) {
                this.M = null;
            }
        } else if (zjdVar != null && (j55Var = (j55) zjdVar.e) != null) {
            j55Var.b(true);
        }
    }

    public final CharSequence I0(boolean z) {
        String str;
        int i = this.d.g;
        if (z) {
            str = "GiftUnlistedOnly";
        } else {
            str = "GiftUnlistedMore";
        }
        return TextUtils.concat(on6.H(',', str, i), " ", cm.G2(cm.l2(on6.M0(2131749295, null), new bb9(this, (byte) 18)), true));
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.it9.J0():void");
    }

    public final void K0(boolean z) {
        float f;
        float f2;
        qs9 qs9Var = this.w;
        if (qs9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        qs9Var.setVisibility(0);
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
        scaleX.scaleY(f3).setInterpolator(i83.h).setDuration(320L).setListener(new ro4((byte) 26, this, z)).start();
    }

    public final void L0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.it9.L0():void");
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 9));
        this.simpleActionBar.setTitle(on6.M0(2131742558, null));
        afb.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        m7c.h(j6c.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za(this, this, new zx8(this, (byte) 10), new cs9(this), new ce8(this, (byte) 28), (byte) 4);
        this.h = zaVar;
        zaVar.k3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new bt1((byte) 11));
        this.h.l(new xu7(this, (byte) 14));
        frameLayout.addView(this.h, zdf.e(-1, -1, 119));
        qs9 qs9Var = new qs9(context, new View.OnClickListener(this) {
            public final it9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                it9 it9Var = this.b;
                switch (b) {
                    case 0:
                        ys9 ys9Var = it9Var.d;
                        if (!it9Var.p0() && TextUtils.isEmpty(ys9Var.c)) {
                            ys9Var.t = ys9Var.g();
                            ys9Var.u = ys9Var.h();
                            ys9Var.v = true;
                        } else {
                            ys9Var.j();
                        }
                        it9Var.j0();
                        return;
                    default:
                        ys9 ys9Var2 = it9Var.d;
                        if (ys9Var2.o()) {
                            ys9Var2.u(true, true, true);
                        } else {
                            ys9Var2.u(true, false, false);
                        }
                        it9Var.L0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.w = qs9Var;
        this.x = false;
        qs9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, zdf.e(-1, -1, 119));
        ys9 ys9Var = this.d;
        if (ys9Var.e.isEmpty() && !ys9Var.z && ys9Var.A) {
            K0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, zdf.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        m55 m55Var = new m55(this, baseSimpleGlass, this.resourceProvider, this.L);
        this.y = m55Var;
        this.simpleActionBar.addView(m55Var.g, zdf.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(cm.M(4.0f), 0, cm.M(15.0f), 0);
        linearLayout.setOrientation(0);
        ck2 ck2Var = new ck2(24, this.resourceProvider, context);
        this.s = ck2Var;
        ck2Var.b(j6c.b7, j6c.d7, j6c.e7);
        ck2Var.setDrawUnchecked(true);
        ck2Var.a(ys9Var.o(), false);
        ck2Var.setDrawBackgroundAsArc(10);
        ck2Var.setTranslationX(cm.M(4.0f));
        ck2Var.setScaleX(0.8f);
        ck2Var.setScaleY(0.8f);
        linearLayout.addView(ck2Var, zdf.r(26, 26, 16));
        TextView textView = new TextView(context);
        m7c.X(textView, j6c.A6, this.resourceProvider);
        xv2.q(14.0f, 1, 2131749342, textView, null);
        linearLayout.addView(textView, zdf.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        FrameLayout frameLayout3 = this.r;
        hn0 c = baseSimpleGlass.c.c(frameLayout3, null, false);
        c.q(pfe.l(this.resourceProvider));
        c.r(cm.M(8.0f));
        c.s(cm.M(20.0f));
        frameLayout3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final it9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                it9 it9Var = this.b;
                switch (b) {
                    case 0:
                        ys9 ys9Var2 = it9Var.d;
                        if (!it9Var.p0() && TextUtils.isEmpty(ys9Var2.c)) {
                            ys9Var2.t = ys9Var2.g();
                            ys9Var2.u = ys9Var2.h();
                            ys9Var2.v = true;
                        } else {
                            ys9Var2.j();
                        }
                        it9Var.j0();
                        return;
                    default:
                        ys9 ys9Var22 = it9Var.d;
                        if (ys9Var22.o()) {
                            ys9Var22.u(true, true, true);
                        } else {
                            ys9Var22.u(true, false, false);
                        }
                        it9Var.L0();
                        return;
                }
            }
        });
        this.r.addView(linearLayout, zdf.c(-1.0f, -2));
        nkf.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, zdf.e(-2, 56, 81));
        if (!ys9Var.g() || (!ys9Var.h() && !ys9Var.f())) {
            this.r.setVisibility(8);
        }
        int i = this.y.a;
        int M = cm.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cm.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.y.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.y.i, layoutParams2);
        jr4 jr4Var = new jr4(getParentActivity());
        this.I = jr4Var;
        frameLayout.addView(jr4Var, zdf.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        L0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        m55 m55Var = this.y;
        if (m55Var != null) {
            if (i == v18.B3) {
                m55Var.k();
            } else if (i == v18.I3) {
                L0();
            }
        }
    }

    public final void g0(Uri uri) {
        ys9 ys9Var = this.d;
        ys9Var.D = true;
        HashSet u0 = u0(uri.getQueryParameter("collection"));
        if (!u0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList o0 = o0();
            int size = o0.size();
            int i = 0;
            while (i < size) {
                Object obj = o0.get(i);
                i++;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                String str = starGift.title;
                if (str != null && u0.contains(t0(str))) {
                    arrayList.add(Long.valueOf(starGift.id));
                }
            }
            int f = ep7.s1(this.currentAccount).q4.w.f();
            while (arrayList.size() > f) {
                nk4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                ys9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            ys9Var.w(xs9.d);
        } else if ("price_asc".equals(queryParameter)) {
            ys9Var.w(xs9.b);
        } else if ("price_desc".equals(queryParameter)) {
            ys9Var.w(xs9.c);
        } else if ("number".equals(queryParameter)) {
            ys9Var.w(xs9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            ys9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            ys9Var.u(true, true, true);
        }
        HashSet u02 = u0(uri.getQueryParameter("model"));
        HashSet u03 = u0(uri.getQueryParameter("backdrop"));
        HashSet u04 = u0(uri.getQueryParameter("symbol"));
        e29 e29Var = new e29(u02, u03, u04, false, (byte) 3);
        if (!u02.isEmpty() || !u03.isEmpty() || !u04.isEmpty()) {
            this.R = e29Var;
        }
        ys9Var.D = false;
        if (ys9Var.E) {
            ys9Var.r();
        }
    }

    public final boolean h0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        ys9 ys9Var = this.d;
        int i = 0;
        if (z6) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = ys9Var.h;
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
            ArrayList arrayList2 = ys9Var.h;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        ys9Var.l.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = ys9Var.i;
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
            ArrayList arrayList4 = ys9Var.i;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    ys9Var.m.add(Integer.valueOf(i5));
                }
            }
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
            return false;
        } else {
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = ys9Var.j;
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
            ArrayList arrayList6 = ys9Var.j;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        ys9Var.n.add(Long.valueOf(j2));
                    }
                }
            }
        }
        ys9Var.r();
        return true;
    }

    public final void i0() {
        ArrayList arrayList = this.O;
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
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().K0) && lq2.h(getThemedColor(j6c.U6)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.P = null;
        this.R = null;
        m55 m55Var = this.y;
        if (m55Var != null) {
            m55Var.j();
        }
        ys9 ys9Var = this.d;
        ys9Var.l.clear();
        ys9Var.m.clear();
        ys9Var.n.clear();
        HashSet hashSet = new HashSet(ys9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(ys9Var.c);
        ys9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            ys9Var.t(arrayList2);
        } else if (isEmpty) {
            ys9Var.r();
        }
        L0();
    }

    public final ArrayList k0() {
        ArrayList arrayList = new ArrayList();
        ArrayList o0 = o0();
        int size = o0.size();
        int i = 0;
        while (i < size) {
            Object obj = o0.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            y45 y45Var = new y45();
            y45Var.a = starGift.id;
            y45Var.b = starGift.title;
            y45Var.d = starGift.getDocument();
            y45Var.c = (int) starGift.availability_resale;
            y45Var.h = H0(starGift.resell_min_stars);
            y45Var.j = starGift.is_new;
            arrayList.add(y45Var);
        }
        return arrayList;
    }

    public final void m0(ArrayList arrayList) {
        ys9 ys9Var = this.d;
        ArrayList arrayList2 = ys9Var.e;
        ArrayList arrayList3 = ys9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(n75.i(0, (TL_stars.TL_starGiftUnique) obj, false, false, false, true, false));
        }
        CharSequence charSequence = null;
        if (!ys9Var.z && ys9Var.A) {
            if (ys9Var.g > 0 && !arrayList3.isEmpty()) {
                if (this.T == null) {
                    mi6 mi6Var = new mi6(getParentActivity(), null);
                    this.T = mi6Var;
                    m7c.X(mi6Var, j6c.u6, this.resourceProvider);
                    m7c.G(this.T, j6c.Rc, this.resourceProvider);
                    this.T.setTextSize(1, 14.0f);
                    this.T.setGravity(17);
                    this.T.setPadding(cm.M(48.0f), cm.M(20.0f), cm.M(48.0f), cm.M(20.0f));
                }
                this.T.setText(I0(false));
                arrayList.add(zqc.j(-16, this.T));
            }
        } else {
            zqc q = zqc.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            zqc q2 = zqc.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            zqc q3 = zqc.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                zqc q4 = zqc.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                zqc q5 = zqc.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                zqc q6 = zqc.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                zqc q7 = zqc.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                zqc q8 = zqc.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                zqc q9 = zqc.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                zqc q10 = zqc.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                zqc q11 = zqc.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                zqc q12 = zqc.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                zqc q13 = zqc.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                zqc q14 = zqc.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                zqc q15 = zqc.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        }
        qs9 qs9Var = this.w;
        if (qs9Var != null) {
            if (ys9Var.g > 0) {
                charSequence = I0(true);
            }
            qs9Var.setUnlisted(charSequence);
        }
        if (arrayList.isEmpty() && !ys9Var.z) {
            z = true;
        }
        K0(z);
    }

    public final int n0() {
        ys9 ys9Var = this.d;
        int size = ys9Var.i.size();
        int size2 = ys9Var.j.size();
        int hashCode = ys9Var.o.hashCode();
        int hashCode2 = ys9Var.p.hashCode();
        return ys9Var.q.hashCode() + ((hashCode2 + ((hashCode + ((size2 + ((size + (ys9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList o0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = afb.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new ku7((byte) 19));
        return arrayList;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        m55 m55Var = this.y;
        if (m55Var != null && m55Var.m.hasFocus()) {
            if (z) {
                m55 m55Var2 = this.y;
                if (m55Var2.m.hasFocus()) {
                    cm.w1(m55Var2.m);
                    m55Var2.g();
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
        getNotificationCenter().a(this, v18.B3);
        getNotificationCenter().a(this, v18.I3);
        afb.v(this.currentAccount, false).m();
        afb.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.d.i();
        i0();
        this.M = null;
        this.P = null;
        this.R = null;
        this.S = true;
        getNotificationCenter().n(this, v18.B3);
        getNotificationCenter().n(this, v18.I3);
        m55 m55Var = this.y;
        if (m55Var != null) {
            cm.r(m55Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null && z2bVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, cm.m);
        }
        this.J = i2;
        this.K = Math.max(i4, cm.n);
        if (this.h == null) {
            return;
        }
        int M = cm.M(83.0f) + zh0.h(this.J);
        int i5 = -zh0.g(this.J);
        int i6 = -zh0.g(this.K);
        cm.y3(this.h, cm.M(8.67f), i5, cm.M(8.67f), i6);
        this.h.setPadding(0, (cm.M(10.0f) + M) - i5, 0, (cm.M(56.0f) + this.K) - i6);
        cm.y3(this.w, 0, M, 0, 0);
        cm.y3(this.r, 0, 0, 0, this.K);
        J0();
    }

    public final boolean p0() {
        ys9 ys9Var = this.d;
        HashSet hashSet = new HashSet(ys9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        if (hashSet.equals(new HashSet(arrayList)) && ys9Var.l.isEmpty() && ys9Var.m.isEmpty() && ys9Var.n.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean q0() {
        int M0;
        ys9 ys9Var = this.d;
        if (!ys9Var.z && !ys9Var.A && (this.h.getLayoutManager() instanceof ug6) && (M0 = ((ug6) this.h.getLayoutManager()).M0()) != -1 && M0 >= ys9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void r0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == ztc.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            d51 b0 = d51.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = on6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            w41 O = b0.O(document, M0, on6.a0(null, null, 2131752863, ny6.k(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
            this.I.c(true);
            return;
        }
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        js9 js9Var = new js9(bundle, tL_starGiftUnique, j);
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof jz0) && z) {
                ((jz0) dialog).P0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(js9Var, false, z);
            }
        } else {
            presentFragment(js9Var, true, z);
        }
        yvc yvcVar = this.f;
        if (yvcVar != null) {
            yvcVar.a(Boolean.valueOf(z));
        }
    }

    public final void s0(HashSet hashSet) {
        ys9 ys9Var = this.d;
        if (hashSet.equals(new HashSet(ys9Var.b))) {
            return;
        }
        this.P = null;
        this.R = null;
        ArrayList o0 = o0();
        ArrayList arrayList = new ArrayList();
        int size = o0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = o0.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (hashSet.contains(Long.valueOf(starGift.id))) {
                arrayList.add(Long.valueOf(starGift.id));
            }
        }
        if (o0.size() > 1 && arrayList.size() == o0.size()) {
            arrayList.clear();
        }
        int f = ep7.s1(this.currentAccount).q4.w.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                nk4.v(1, arrayList);
            }
            d51.b0(this).Q(2131623982, 36, on6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!ys9Var.b.contains(l)) {
                this.y.x.H0(longValue);
            }
        }
        ys9Var.t(arrayList);
        L0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(zqc zqcVar) {
        Object obj = zqcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            pcb pcbVar = new pcb(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            pcbVar.n2();
            pcbVar.g2 = this.e;
            pcbVar.Q2 = new cs9(this);
            m55 m55Var = this.y;
            if (m55Var != null) {
                m55Var.i(m55Var.m.getText().toString().trim());
            }
            pcbVar.j2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            pcbVar.O2 = new cs9(this);
            showDialog(pcbVar);
        }
    }

    public final void x0(int i) {
        boolean z;
        int i2;
        int i3;
        HashSet F0;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        Activity parentActivity = getParentActivity();
        if (z) {
            i2 = 2131749374;
        } else {
            i2 = 2131749355;
        }
        String M0 = on6.M0(i2, null);
        if (z) {
            i3 = 2131749652;
        } else {
            i3 = 2131749649;
        }
        String M02 = on6.M0(i3, null);
        if (z) {
            F0 = D0();
        } else {
            F0 = F0();
        }
        c55 c55Var = new c55(parentActivity, i, M0, M02, F0, new va((byte) 6, this, z), this.resourceProvider);
        w37 w37Var = new w37(this, z, c55Var, (byte) 18);
        w37Var.run();
        G0(c55Var, w37Var);
    }

    public final void y0() {
        c55 c55Var = new c55(getParentActivity(), 0, on6.M0(2131749659, null), on6.M0(2131745440, null), new HashSet(this.d.b), new ds9(this, (byte) 1), this.resourceProvider);
        int f = ep7.s1(this.currentAccount).q4.w.f();
        String H = on6.H(',', "Gift2ResaleCollectionsLimit", f);
        c55Var.q1 = Math.max(1, f);
        c55Var.r1 = H;
        c55Var.D0(k0());
        G0(c55Var, new of9(this, c55Var, (byte) 18));
    }

    public it9(long j, String str, long j2, f6c f6cVar) {
        super(null);
        this.L = new is9(this);
        this.O = new ArrayList();
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = f6cVar;
        ys9 ys9Var = new ys9(this.currentAccount, j2, new ds9(this, (byte) 2));
        this.d = ys9Var;
        ys9Var.q(false);
    }
}
