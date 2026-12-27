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
import java.util.HashSet;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class uu9 extends e implements a38 {
    public static final ArrayList V = new ArrayList();
    public float H;
    public hs4 I;
    public int J;
    public int K;
    public final st9 L;
    public wg9 M;
    public int N;
    public TL_stars.StarGiftAttribute O;
    public long P;
    public sh8 Q;
    public Uri R;
    public boolean S;
    public boolean T;
    public pj6 U;
    public final long a;
    public final long b;
    public final String c;
    public final ju9 d;
    public boolean e;
    public qhe f;
    public za h;
    public View n;
    public FrameLayout r;
    public wk2 s;
    public au9 w;
    public boolean x;
    public n65 y;

    public uu9(int i, long j) {
        super(null);
        this.L = new st9(this);
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        ju9 ju9Var = new ju9(this.currentAccount, 0L, new nt9(this, (byte) 0));
        this.d = ju9Var;
        ju9Var.b.clear();
        ju9Var.p();
        ju9Var.q(false);
    }

    public static String s0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet t0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String s0 = s0(str2);
                if (!s0.isEmpty()) {
                    hashSet.add(s0);
                }
            }
        }
        return hashSet;
    }

    public static void v0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            boolean p = u98.p(tL_starGiftUnique);
            ArrayList arrayList = V;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                WeakReference weakReference = (WeakReference) obj;
                ju9 ju9Var = (ju9) weakReference.get();
                if (ju9Var == null) {
                    arrayList.remove(weakReference);
                } else {
                    ArrayList arrayList3 = ju9Var.e;
                    if (ju9Var.a == i && (ju9Var.b.isEmpty() || ju9Var.k(tL_starGiftUnique.gift_id))) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList3.size()) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                                if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                    i3++;
                                } else if (u98.p(tL_starGiftUnique2)) {
                                    if (!p) {
                                        ju9Var.s(tL_starGiftUnique2);
                                    } else {
                                        arrayList3.set(i3, tL_starGiftUnique);
                                        qhe qheVar = ju9Var.d;
                                        if (qheVar != null) {
                                            qheVar.a(Boolean.FALSE);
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

    public final HashSet A0() {
        HashSet hashSet = new HashSet();
        ju9 ju9Var = this.d;
        if (!ju9Var.m.isEmpty()) {
            ArrayList arrayList = ju9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                if (!ju9Var.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id))) {
                    hashSet.add(Long.valueOf(stargiftattributebackdrop.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet B0() {
        HashSet hashSet = new HashSet();
        ju9 ju9Var = this.d;
        if (!ju9Var.l.isEmpty()) {
            ArrayList arrayList = ju9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !ju9Var.l.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet C0() {
        HashSet hashSet = new HashSet();
        ju9 ju9Var = this.d;
        if (!ju9Var.n.isEmpty()) {
            ArrayList arrayList = ju9Var.j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !ju9Var.n.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void D0(d65 d65Var, Runnable runnable) {
        k65 k65Var;
        this.N = m0();
        wg9 wg9Var = new wg9(d65Var, runnable, (byte) 22);
        this.M = wg9Var;
        n65 n65Var = this.y;
        wg9 wg9Var2 = new wg9(this, wg9Var, (byte) 23);
        t5f t5fVar = n65Var.G;
        n65Var.G = null;
        final en4 en4Var = new en4(t5fVar, wg9Var2, (byte) 21);
        d65Var.T0 = true;
        d65Var.J0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                en4 en4Var2 = en4Var;
                switch (b) {
                    case 0:
                        en4Var2.run();
                        return;
                    default:
                        en4Var2.run();
                        return;
                }
            }
        };
        if (n65Var.b.showDialog(d65Var, new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                en4 en4Var2 = en4Var;
                switch (b) {
                    case 0:
                        en4Var2.run();
                        return;
                    default:
                        en4Var2.run();
                        return;
                }
            }
        }) == null) {
            if (this.M == wg9Var) {
                this.M = null;
            }
        } else if (t5fVar != null && (k65Var = (k65) t5fVar.e) != null) {
            k65Var.b(true);
        }
    }

    public final CharSequence E0(boolean z) {
        String str;
        int i = this.d.g;
        if (z) {
            str = "GiftUnlistedOnly";
        } else {
            str = "GiftUnlistedMore";
        }
        return TextUtils.concat(qo6.H(',', str, i), " ", an.I2(an.m2(qo6.M0(2131749252, null), new d99(this, (byte) 23)), true));
    }

    public final void F0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu9.F0():void");
    }

    public final void G0(boolean z) {
        float f;
        float f2;
        au9 au9Var = this.w;
        if (au9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        au9Var.setVisibility(0);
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
        scaleX.scaleY(f3).setInterpolator(d93.h).setDuration(320L).setListener(new e59(this, (byte) 10)).start();
    }

    public final void H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu9.H0():void");
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 9));
        this.simpleActionBar.setTitle(qo6.M0(2131742485, null));
        sgb.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        qsd.h(ord.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za(this, this, new hz8(this, (byte) 10), new qt9(this), new lf8(this, (byte) 28), (byte) 4);
        this.h = zaVar;
        zaVar.j3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new rm3((byte) 10));
        this.h.l(new bk7(this, (byte) 15));
        frameLayout.addView(this.h, tzg.e(-1, -1, 119));
        au9 au9Var = new au9(context, new View.OnClickListener(this) {
            public final uu9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uu9 uu9Var = this.b;
                switch (b) {
                    case 0:
                        ju9 ju9Var = uu9Var.d;
                        if (!uu9Var.o0() && TextUtils.isEmpty(ju9Var.c)) {
                            ju9Var.t = ju9Var.g();
                            ju9Var.u = ju9Var.h();
                            ju9Var.v = true;
                        } else {
                            ju9Var.j();
                        }
                        uu9Var.j0();
                        return;
                    default:
                        ju9 ju9Var2 = uu9Var.d;
                        if (ju9Var2.o()) {
                            ju9Var2.u(true, true, true);
                        } else {
                            ju9Var2.u(true, false, false);
                        }
                        uu9Var.H0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.w = au9Var;
        this.x = false;
        au9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, tzg.e(-1, -1, 119));
        ju9 ju9Var = this.d;
        if (ju9Var.e.isEmpty() && !ju9Var.z && ju9Var.A) {
            G0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, tzg.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        n65 n65Var = new n65(this, baseSimpleGlass, this.resourceProvider, this.L);
        this.y = n65Var;
        this.simpleActionBar.addView(n65Var.g, tzg.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(an.M(4.0f), 0, an.M(15.0f), 0);
        linearLayout.setOrientation(0);
        wk2 wk2Var = new wk2(24, this.resourceProvider, context);
        this.s = wk2Var;
        wk2Var.b(ord.b7, ord.d7, ord.e7);
        wk2Var.setDrawUnchecked(true);
        wk2Var.a(ju9Var.o(), false);
        wk2Var.setDrawBackgroundAsArc(10);
        wk2Var.setTranslationX(an.M(4.0f));
        wk2Var.setScaleX(0.8f);
        wk2Var.setScaleY(0.8f);
        linearLayout.addView(wk2Var, tzg.r(26, 26, 16));
        TextView textView = new TextView(context);
        qsd.X(textView, ord.A6, this.resourceProvider);
        sw2.q(14.0f, 1, 2131749299, textView, null);
        linearLayout.addView(textView, tzg.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        FrameLayout frameLayout3 = this.r;
        eo0 c = baseSimpleGlass.c.c(frameLayout3, null, false);
        c.q(r1g.m(this.resourceProvider));
        c.r(an.M(8.0f));
        c.s(an.M(20.0f));
        frameLayout3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final uu9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                uu9 uu9Var = this.b;
                switch (b) {
                    case 0:
                        ju9 ju9Var2 = uu9Var.d;
                        if (!uu9Var.o0() && TextUtils.isEmpty(ju9Var2.c)) {
                            ju9Var2.t = ju9Var2.g();
                            ju9Var2.u = ju9Var2.h();
                            ju9Var2.v = true;
                        } else {
                            ju9Var2.j();
                        }
                        uu9Var.j0();
                        return;
                    default:
                        ju9 ju9Var22 = uu9Var.d;
                        if (ju9Var22.o()) {
                            ju9Var22.u(true, true, true);
                        } else {
                            ju9Var22.u(true, false, false);
                        }
                        uu9Var.H0();
                        return;
                }
            }
        });
        this.r.addView(linearLayout, tzg.c(-1.0f, -2));
        m6h.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, tzg.e(-2, 56, 81));
        if (!ju9Var.g() || (!ju9Var.h() && !ju9Var.f())) {
            this.r.setVisibility(8);
        }
        int i = this.y.a;
        int M = an.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.y.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.y.i, layoutParams2);
        hs4 hs4Var = new hs4(getParentActivity());
        this.I = hs4Var;
        frameLayout.addView(hs4Var, tzg.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        H0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.L3;
        if (i == i3 && this.R != null && !sgb.v(this.currentAccount, false).H.isEmpty()) {
            Uri uri = this.R;
            this.R = null;
            h0(uri);
        }
        n65 n65Var = this.y;
        if (n65Var != null) {
            if (i == e38.E3) {
                n65Var.k();
            } else if (i == i3) {
                H0();
            }
        }
    }

    public final void h0(Uri uri) {
        HashSet t0 = t0(uri.getQueryParameter("collection"));
        if (!t0.isEmpty() && sgb.v(this.currentAccount, false).H.isEmpty()) {
            this.R = uri;
            return;
        }
        ju9 ju9Var = this.d;
        ju9Var.D = true;
        if (!t0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList n0 = n0();
            int size = n0.size();
            int i = 0;
            while (i < size) {
                Object obj = n0.get(i);
                i++;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                String str = starGift.title;
                if (str != null && t0.contains(s0(str))) {
                    arrayList.add(Long.valueOf(starGift.id));
                }
            }
            int f = kq7.w1(this.currentAccount).r4.x.f();
            while (arrayList.size() > f) {
                kl4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                ju9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            ju9Var.w(iu9.d);
        } else if ("price_asc".equals(queryParameter)) {
            ju9Var.w(iu9.b);
        } else if ("price_desc".equals(queryParameter)) {
            ju9Var.w(iu9.c);
        } else if ("number".equals(queryParameter)) {
            ju9Var.w(iu9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            ju9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            ju9Var.u(true, true, true);
        }
        HashSet t02 = t0(uri.getQueryParameter("model"));
        HashSet t03 = t0(uri.getQueryParameter("backdrop"));
        HashSet t04 = t0(uri.getQueryParameter("symbol"));
        sh8 sh8Var = new sh8(t02, t03, t04, false, (byte) 4);
        if (!t02.isEmpty() || !t03.isEmpty() || !t04.isEmpty()) {
            this.Q = sh8Var;
        }
        ju9Var.D = false;
        if (ju9Var.E) {
            ju9Var.r();
        }
    }

    public final boolean i0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        ju9 ju9Var = this.d;
        int i = 0;
        if (z6) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = ju9Var.h;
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
            ArrayList arrayList2 = ju9Var.h;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        ju9Var.l.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = ju9Var.i;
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
            ArrayList arrayList4 = ju9Var.i;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    ju9Var.m.add(Integer.valueOf(i5));
                }
            }
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
            return false;
        } else {
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = ju9Var.j;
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
            ArrayList arrayList6 = ju9Var.j;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        ju9Var.n.add(Long.valueOf(j2));
                    }
                }
            }
        }
        ju9Var.r();
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().K0) && gr2.h(getThemedColor(ord.U6)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.O = null;
        this.Q = null;
        n65 n65Var = this.y;
        if (n65Var != null) {
            n65Var.j();
        }
        ju9 ju9Var = this.d;
        ju9Var.l.clear();
        ju9Var.m.clear();
        ju9Var.n.clear();
        HashSet hashSet = new HashSet(ju9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(ju9Var.c);
        ju9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            ju9Var.t(arrayList2);
        } else if (isEmpty) {
            ju9Var.r();
        }
        H0();
    }

    public final ArrayList k0() {
        ArrayList arrayList = new ArrayList();
        ArrayList n0 = n0();
        int size = n0.size();
        int i = 0;
        while (i < size) {
            Object obj = n0.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            z55 z55Var = new z55();
            z55Var.a = starGift.id;
            z55Var.b = starGift.title;
            z55Var.d = starGift;
            z55Var.e = starGift.getDocument();
            z55Var.c = (int) starGift.availability_resale;
            long j = starGift.resell_min_stars;
            double d = -1.0d;
            if (j > 0) {
                double c = hl.h(j, il.a).e(il.b).c();
                if (c > 0.0d) {
                    d = c;
                }
            }
            z55Var.i = d;
            z55Var.k = starGift.is_new;
            arrayList.add(z55Var);
        }
        return arrayList;
    }

    public final void l0(ArrayList arrayList) {
        ju9 ju9Var = this.d;
        ArrayList arrayList2 = ju9Var.e;
        ArrayList arrayList3 = ju9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(q85.i(0, (TL_stars.TL_starGiftUnique) obj, false, false, false, true, false));
        }
        CharSequence charSequence = null;
        if (!ju9Var.z && ju9Var.A) {
            if (ju9Var.g > 0 && !arrayList3.isEmpty()) {
                if (this.U == null) {
                    pj6 pj6Var = new pj6(getParentActivity(), null);
                    this.U = pj6Var;
                    qsd.X(pj6Var, ord.u6, this.resourceProvider);
                    qsd.G(this.U, ord.Rc, this.resourceProvider);
                    this.U.setTextSize(1, 14.0f);
                    this.U.setGravity(17);
                    this.U.setPadding(an.M(48.0f), an.M(20.0f), an.M(48.0f), an.M(20.0f));
                }
                this.U.setText(E0(false));
                arrayList.add(lce.j(-16, this.U));
            }
        } else {
            lce q = lce.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            lce q2 = lce.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            lce q3 = lce.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                lce q4 = lce.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                lce q5 = lce.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                lce q6 = lce.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                lce q7 = lce.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                lce q8 = lce.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                lce q9 = lce.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                lce q10 = lce.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                lce q11 = lce.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                lce q12 = lce.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                lce q13 = lce.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                lce q14 = lce.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                lce q15 = lce.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        }
        au9 au9Var = this.w;
        if (au9Var != null) {
            if (ju9Var.g > 0) {
                charSequence = E0(true);
            }
            au9Var.setUnlisted(charSequence);
        }
        if (arrayList.isEmpty() && !ju9Var.z) {
            z = true;
        }
        G0(z);
    }

    public final int m0() {
        ju9 ju9Var = this.d;
        int size = ju9Var.i.size();
        int size2 = ju9Var.j.size();
        int hashCode = ju9Var.o.hashCode();
        int hashCode2 = ju9Var.p.hashCode();
        return ju9Var.q.hashCode() + ((hashCode2 + ((hashCode + ((size2 + ((size + (ju9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList n0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = sgb.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new sv7((byte) 21));
        return arrayList;
    }

    public final boolean o0() {
        ju9 ju9Var = this.d;
        HashSet hashSet = new HashSet(ju9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        if (hashSet.equals(new HashSet(arrayList)) && ju9Var.l.isEmpty() && ju9Var.m.isEmpty() && ju9Var.n.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        n65 n65Var = this.y;
        if (n65Var != null && n65Var.m.hasFocus()) {
            if (z) {
                n65 n65Var2 = this.y;
                if (n65Var2.m.hasFocus()) {
                    an.x1(n65Var2.m);
                    n65Var2.g();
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
        getNotificationCenter().a(this, e38.E3);
        getNotificationCenter().a(this, e38.L3);
        sgb.v(this.currentAccount, false).m();
        sgb.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.d.i();
        this.M = null;
        this.O = null;
        this.Q = null;
        this.S = true;
        getNotificationCenter().n(this, e38.E3);
        getNotificationCenter().n(this, e38.L3);
        n65 n65Var = this.y;
        if (n65Var != null) {
            an.r(n65Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null && n4bVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, an.m);
        }
        this.J = i2;
        this.K = Math.max(i4, an.n);
        if (this.h == null) {
            return;
        }
        int M = an.M(83.0f) + wi0.h(this.J);
        int i6 = -wi0.g(this.J);
        int i7 = -wi0.g(this.K);
        an.A3(this.h, an.M(8.67f), i6, an.M(8.67f), i7);
        this.h.setPadding(0, (an.M(10.0f) + M) - i6, 0, (an.M(56.0f) + this.K) - i7);
        FrameLayout frameLayout = this.r;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        au9 au9Var = this.w;
        int i8 = this.K;
        if (z) {
            i5 = an.M(48.0f);
        } else {
            i5 = 0;
        }
        an.A3(au9Var, 0, M, 0, i8 + i5);
        an.A3(this.r, 0, 0, 0, this.K);
        F0();
    }

    public final boolean p0() {
        int M0;
        ju9 ju9Var = this.d;
        if (!ju9Var.z && !ju9Var.A && (this.h.getLayoutManager() instanceof xh6) && (M0 = ((xh6) this.h.getLayoutManager()).M0()) != -1 && M0 >= ju9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void q0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == mfe.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            x51 b0 = x51.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = qo6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            q51 O = b0.O(document, M0, qo6.a0(null, null, 2131752831, qz6.l(tL_starGiftUnique.num, ',', sb)));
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
        tt9 tt9Var = new tt9(bundle, tL_starGiftUnique, j);
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof d01) && z) {
                ((d01) dialog).P0 = true;
            }
            finishFragment();
            e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(tt9Var, false, z);
            }
        } else {
            presentFragment(tt9Var, true, z);
        }
        qhe qheVar = this.f;
        if (qheVar != null) {
            qheVar.a(Boolean.valueOf(z));
        }
    }

    public final void r0(HashSet hashSet) {
        ju9 ju9Var = this.d;
        if (hashSet.equals(new HashSet(ju9Var.b))) {
            return;
        }
        this.O = null;
        this.Q = null;
        ArrayList n0 = n0();
        ArrayList arrayList = new ArrayList();
        int size = n0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = n0.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (hashSet.contains(Long.valueOf(starGift.id))) {
                arrayList.add(Long.valueOf(starGift.id));
            }
        }
        if (n0.size() > 1 && arrayList.size() == n0.size()) {
            arrayList.clear();
        }
        int f = kq7.w1(this.currentAccount).r4.x.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                kl4.v(1, arrayList);
            }
            x51.b0(this).Q(2131623982, 36, qo6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!ju9Var.b.contains(l)) {
                this.y.x.a(longValue);
            }
        }
        ju9Var.t(arrayList);
        H0();
    }

    public final void u0(lce lceVar) {
        Object obj = lceVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            geb gebVar = new geb(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            gebVar.q2();
            gebVar.g2 = this.e;
            gebVar.Q2 = new qt9(this);
            n65 n65Var = this.y;
            if (n65Var != null) {
                n65Var.i(n65Var.m.getText().toString().trim());
            }
            gebVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            gebVar.O2 = new qt9(this);
            showDialog(gebVar);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(int i) {
        boolean z;
        int i2;
        int i3;
        HashSet C0;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        Activity parentActivity = getParentActivity();
        if (z) {
            i2 = 2131749331;
        } else {
            i2 = 2131749312;
        }
        String M0 = qo6.M0(i2, null);
        if (z) {
            i3 = 2131749605;
        } else {
            i3 = 2131749602;
        }
        String M02 = qo6.M0(i3, null);
        if (z) {
            C0 = A0();
        } else {
            C0 = C0();
        }
        d65 d65Var = new d65(parentActivity, i, M0, M02, C0, new va((byte) 6, this, z), this.resourceProvider);
        y47 y47Var = new y47(this, z, d65Var, (byte) 18);
        y47Var.run();
        D0(d65Var, y47Var);
    }

    public final void x0() {
        d65 d65Var = new d65(getParentActivity(), 0, qo6.M0(2131749612, null), qo6.M0(2131745398, null), new HashSet(this.d.b), new nt9(this, (byte) 2), this.resourceProvider);
        int f = kq7.w1(this.currentAccount).r4.x.f();
        String H = qo6.H(',', "Gift2ResaleCollectionsLimit", f);
        d65Var.o1 = Math.max(1, f);
        d65Var.p1 = H;
        d65Var.D0(k0());
        D0(d65Var, new ot9(this, d65Var, (byte) 1));
    }

    public final void y0() {
        ju9 ju9Var = this.d;
        if (ju9Var.m()) {
            sw2.v(null, 2131749608, x51.b0(this), 2131624084, 36);
            return;
        }
        ((Long) ju9Var.b.get(0)).getClass();
        d65 d65Var = new d65(getParentActivity(), 1, qo6.M0(2131749314, null), qo6.M0(2131749603, null), B0(), new nt9(this, (byte) 1), this.resourceProvider);
        ot9 ot9Var = new ot9(this, d65Var, (byte) 0);
        ot9Var.run();
        D0(d65Var, ot9Var);
    }

    public final void z0() {
        if (getParentActivity() == null) {
            return;
        }
        n65 n65Var = this.y;
        if (n65Var != null) {
            n65Var.i(n65Var.m.getText().toString().trim());
        }
        new iee(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public uu9(long j, String str, long j2, krd krdVar) {
        super(null);
        this.L = new st9(this);
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = krdVar;
        ju9 ju9Var = new ju9(this.currentAccount, j2, new nt9(this, (byte) 0));
        this.d = ju9Var;
        ju9Var.q(false);
    }
}
