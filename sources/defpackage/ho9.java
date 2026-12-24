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
import org.telegram.tlgen.TLMethod_payments_getResaleStarGifts;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class ho9 extends e implements tw7 {
    public static final ArrayList R = new ArrayList();
    public float E;
    public on4 F;
    public int G;
    public int H;
    public final fn9 I;
    public yc9 J;
    public int K;
    public final ArrayList L;
    public TL_stars.StarGiftAttribute M;
    public long N;
    public on9 O;
    public boolean P;
    public ud6 Q;
    public final long a;
    public final long b;
    public final String c;
    public final wn9 d;
    public boolean e;
    public cqc f;
    public za h;
    public View n;
    public FrameLayout r;
    public yi2 s;
    public nn9 w;
    public boolean x;
    public s15 y;

    public ho9(int i, long j, vn9 vn9Var) {
        super(null);
        this.I = new fn9(this);
        this.L = new ArrayList();
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        wn9 wn9Var = new wn9(this.currentAccount, 0L, new bn9(this, (byte) 2));
        this.d = wn9Var;
        wn9Var.b.clear();
        wn9Var.r = vn9Var;
        wn9Var.p();
        wn9Var.q(false);
    }

    public static double A0(long j) {
        if (j <= 0) {
            return -1.0d;
        }
        double c = ik.h(j, jk.a).e(jk.b).c();
        if (c <= 0.0d) {
            return -1.0d;
        }
        return c;
    }

    public static ho9 e0(int i, boolean z) {
        vn9 vn9Var;
        int i2 = 0;
        a9b v = a9b.v(i, false);
        ArrayList arrayList = v.H;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && starGift.availability_resale > 0) {
                long e = znc.h(i).e();
                if (z) {
                    vn9Var = vn9.d;
                } else {
                    vn9Var = vn9.b;
                }
                ho9 ho9Var = new ho9(i, e, vn9Var);
                ho9Var.e = true;
                return ho9Var;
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

    public static void q0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            boolean p = l38.p(tL_starGiftUnique);
            ArrayList arrayList = R;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                WeakReference weakReference = (WeakReference) obj;
                wn9 wn9Var = (wn9) weakReference.get();
                if (wn9Var == null) {
                    arrayList.remove(weakReference);
                } else {
                    ArrayList arrayList3 = wn9Var.e;
                    if (wn9Var.a == i && (wn9Var.b.isEmpty() || wn9Var.k(tL_starGiftUnique.gift_id))) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList3.size()) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                                if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                    i3++;
                                } else if (l38.p(tL_starGiftUnique2)) {
                                    if (!p) {
                                        wn9Var.s(tL_starGiftUnique2);
                                    } else {
                                        arrayList3.set(i3, tL_starGiftUnique);
                                        cqc cqcVar = wn9Var.d;
                                        if (cqcVar != null) {
                                            cqcVar.a(Boolean.FALSE);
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

    public static Runnable t0(int i, boolean z, cqc cqcVar) {
        ho9 e0 = e0(i, z);
        if (e0 != null) {
            cqcVar.a(e0);
            return new vc((byte) 10);
        }
        xw7 f = xw7.f(i);
        en9 en9Var = new en9(f, i, z, cqcVar);
        f.a(en9Var, xw7.L3);
        return new yc9(f, en9Var, (byte) 14);
    }

    public final CharSequence B0(boolean z) {
        String str;
        int i = this.d.g;
        if (z) {
            str = "GiftUnlistedOnly";
        } else {
            str = "GiftUnlistedMore";
        }
        return TextUtils.concat(wi6.H(',', str, i), " ", bm.H2(bm.m2(wi6.M0(2131749282, null), new j69(this, (byte) 16)), true));
    }

    public final void C0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho9.C0():void");
    }

    public final void D0(boolean z) {
        float f;
        float f2;
        nn9 nn9Var = this.w;
        if (nn9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        nn9Var.setVisibility(0);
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
        scaleX.scaleY(f3).setInterpolator(a73.h).setDuration(320L).setListener(new xk4((byte) 26, this, z)).start();
    }

    public final void E0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho9.E0():void");
    }

    public final void Z(Uri uri) {
        wn9 wn9Var = this.d;
        wn9Var.D = true;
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
            int f = pk7.u1(this.currentAccount).n4.w.f();
            while (arrayList.size() > f) {
                ho4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                wn9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            wn9Var.w(vn9.d);
        } else if ("price_asc".equals(queryParameter)) {
            wn9Var.w(vn9.b);
        } else if ("price_desc".equals(queryParameter)) {
            wn9Var.w(vn9.c);
        } else if ("number".equals(queryParameter)) {
            wn9Var.w(vn9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            wn9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            wn9Var.u(true, true, true);
        }
        HashSet n02 = n0(uri.getQueryParameter("model"));
        HashSet n03 = n0(uri.getQueryParameter("backdrop"));
        HashSet n04 = n0(uri.getQueryParameter("symbol"));
        on9 on9Var = new on9(n02, n03, n04, (byte) 0);
        if (!n02.isEmpty() || !n03.isEmpty() || !n04.isEmpty()) {
            this.O = on9Var;
        }
        wn9Var.D = false;
        if (wn9Var.E) {
            wn9Var.r();
        }
    }

    public final boolean a0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        wn9 wn9Var = this.d;
        int i = 0;
        if (z6) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = wn9Var.h;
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
            ArrayList arrayList2 = wn9Var.h;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        wn9Var.l.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = wn9Var.i;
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
            ArrayList arrayList4 = wn9Var.i;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    wn9Var.m.add(Integer.valueOf(i5));
                }
            }
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
            return false;
        } else {
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = wn9Var.j;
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
            ArrayList arrayList6 = wn9Var.j;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        wn9Var.n.add(Long.valueOf(j2));
                    }
                }
            }
        }
        wn9Var.r();
        return true;
    }

    public final void b0() {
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

    public final void c0() {
        this.M = null;
        this.O = null;
        s15 s15Var = this.y;
        if (s15Var != null) {
            s15Var.j();
        }
        wn9 wn9Var = this.d;
        wn9Var.l.clear();
        wn9Var.m.clear();
        wn9Var.n.clear();
        HashSet hashSet = new HashSet(wn9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(wn9Var.c);
        wn9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            wn9Var.t(arrayList2);
        } else if (isEmpty) {
            wn9Var.r();
        }
        E0();
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 9));
        this.simpleActionBar.setTitle(wi6.M0(2131742513, null));
        a9b.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        r1c.h(p0c.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za(this, this, new ys8(this, (byte) 10), new an9(this), new ze8(this, (byte) 23), (byte) 4);
        this.h = zaVar;
        zaVar.g3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new ej3((byte) 10));
        this.h.l(new eq7(this, (byte) 14));
        frameLayout.addView(this.h, n6f.e(-1, -1, 119));
        nn9 nn9Var = new nn9(context, new View.OnClickListener(this) {
            public final ho9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ho9 ho9Var = this.b;
                switch (b) {
                    case 0:
                        wn9 wn9Var = ho9Var.d;
                        if (!ho9Var.i0() && TextUtils.isEmpty(wn9Var.c)) {
                            wn9Var.t = wn9Var.g();
                            wn9Var.u = wn9Var.h();
                            wn9Var.v = true;
                        } else {
                            wn9Var.j();
                        }
                        ho9Var.c0();
                        return;
                    default:
                        wn9 wn9Var2 = ho9Var.d;
                        if (wn9Var2.o()) {
                            wn9Var2.u(true, true, true);
                        } else {
                            wn9Var2.u(true, false, false);
                        }
                        ho9Var.E0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.w = nn9Var;
        this.x = false;
        nn9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, n6f.e(-1, -1, 119));
        wn9 wn9Var = this.d;
        if (wn9Var.e.isEmpty() && !wn9Var.z && wn9Var.A) {
            D0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, n6f.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        s15 s15Var = new s15(this, baseSimpleGlass, this.resourceProvider, this.I);
        this.y = s15Var;
        this.simpleActionBar.addView(s15Var.g, n6f.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(bm.M(4.0f), 0, bm.M(15.0f), 0);
        linearLayout.setOrientation(0);
        yi2 yi2Var = new yi2(24, this.resourceProvider, context);
        this.s = yi2Var;
        yi2Var.b(p0c.b7, p0c.d7, p0c.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(wn9Var.o(), false);
        yi2Var.setDrawBackgroundAsArc(10);
        yi2Var.setTranslationX(bm.M(4.0f));
        yi2Var.setScaleX(0.8f);
        yi2Var.setScaleY(0.8f);
        linearLayout.addView(yi2Var, n6f.r(26, 26, 16));
        TextView textView = new TextView(context);
        r1c.X(textView, p0c.A6, this.resourceProvider);
        xu2.p(14.0f, 1, 2131749329, textView, null);
        linearLayout.addView(textView, n6f.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        FrameLayout frameLayout3 = this.r;
        qm0 c = baseSimpleGlass.c.c(frameLayout3, null, false);
        c.q(v7e.m(this.resourceProvider));
        c.r(bm.M(8.0f));
        c.s(bm.M(20.0f));
        frameLayout3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final ho9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                ho9 ho9Var = this.b;
                switch (b) {
                    case 0:
                        wn9 wn9Var2 = ho9Var.d;
                        if (!ho9Var.i0() && TextUtils.isEmpty(wn9Var2.c)) {
                            wn9Var2.t = wn9Var2.g();
                            wn9Var2.u = wn9Var2.h();
                            wn9Var2.v = true;
                        } else {
                            wn9Var2.j();
                        }
                        ho9Var.c0();
                        return;
                    default:
                        wn9 wn9Var22 = ho9Var.d;
                        if (wn9Var22.o()) {
                            wn9Var22.u(true, true, true);
                        } else {
                            wn9Var22.u(true, false, false);
                        }
                        ho9Var.E0();
                        return;
                }
            }
        });
        this.r.addView(linearLayout, n6f.c(-1.0f, -2));
        bdf.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, n6f.e(-2, 56, 81));
        if (!wn9Var.g() || (!wn9Var.h() && !wn9Var.f())) {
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
        on4 on4Var = new on4(getParentActivity());
        this.F = on4Var;
        frameLayout.addView(on4Var, n6f.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        E0();
        return frameLayout;
    }

    public final ArrayList d0() {
        ArrayList arrayList = new ArrayList();
        ArrayList h0 = h0();
        int size = h0.size();
        int i = 0;
        while (i < size) {
            Object obj = h0.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            e15 e15Var = new e15();
            e15Var.a = starGift.id;
            e15Var.b = starGift.title;
            e15Var.d = starGift.getDocument();
            e15Var.c = (int) starGift.availability_resale;
            e15Var.h = A0(starGift.resell_min_stars);
            e15Var.j = starGift.is_new;
            arrayList.add(e15Var);
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s15 s15Var = this.y;
        if (s15Var != null) {
            if (i == xw7.E3) {
                s15Var.k();
            } else if (i == xw7.L3) {
                E0();
            }
        }
    }

    public final void f0(ArrayList arrayList) {
        wn9 wn9Var = this.d;
        ArrayList arrayList2 = wn9Var.e;
        ArrayList arrayList3 = wn9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(t35.i(0, (TL_stars.TL_starGiftUnique) obj, false, false, false, true, false));
        }
        CharSequence charSequence = null;
        if (!wn9Var.z && wn9Var.A) {
            if (wn9Var.g > 0 && !arrayList3.isEmpty()) {
                if (this.Q == null) {
                    ud6 ud6Var = new ud6(getParentActivity(), null);
                    this.Q = ud6Var;
                    r1c.X(ud6Var, p0c.u6, this.resourceProvider);
                    r1c.G(this.Q, p0c.Rc, this.resourceProvider);
                    this.Q.setTextSize(1, 14.0f);
                    this.Q.setGravity(17);
                    this.Q.setPadding(bm.M(48.0f), bm.M(20.0f), bm.M(48.0f), bm.M(20.0f));
                }
                this.Q.setText(B0(false));
                arrayList.add(ykc.j(-16, this.Q));
            }
        } else {
            ykc q = ykc.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            ykc q2 = ykc.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            ykc q3 = ykc.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                ykc q4 = ykc.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                ykc q5 = ykc.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                ykc q6 = ykc.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                ykc q7 = ykc.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                ykc q8 = ykc.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                ykc q9 = ykc.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                ykc q10 = ykc.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                ykc q11 = ykc.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                ykc q12 = ykc.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                ykc q13 = ykc.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                ykc q14 = ykc.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                ykc q15 = ykc.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        }
        nn9 nn9Var = this.w;
        if (nn9Var != null) {
            if (wn9Var.g > 0) {
                charSequence = B0(true);
            }
            nn9Var.setUnlisted(charSequence);
        }
        if (arrayList.isEmpty() && !wn9Var.z) {
            z = true;
        }
        D0(z);
    }

    public final int g0() {
        wn9 wn9Var = this.d;
        int size = wn9Var.i.size();
        int size2 = wn9Var.j.size();
        int hashCode = wn9Var.o.hashCode();
        int hashCode2 = wn9Var.p.hashCode();
        return wn9Var.q.hashCode() + ((hashCode2 + ((hashCode + ((size2 + ((size + (wn9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList h0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = a9b.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new wt7((byte) 20));
        return arrayList;
    }

    public final boolean i0() {
        wn9 wn9Var = this.d;
        HashSet hashSet = new HashSet(wn9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        if (hashSet.equals(new HashSet(arrayList)) && wn9Var.l.isEmpty() && wn9Var.m.isEmpty() && wn9Var.n.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().H0) && fp2.h(getThemedColor(p0c.U6)) > 0.699999988079071d) {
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
        wn9 wn9Var = this.d;
        if (!wn9Var.z && !wn9Var.A && (this.h.getLayoutManager() instanceof cc6) && (M0 = ((cc6) this.h.getLayoutManager()).M0()) != -1 && M0 >= wn9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void k0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == znc.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            j41 b0 = j41.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = wi6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            b41 O = b0.O(document, M0, wi6.a0(null, null, 2131752863, j47.m(tL_starGiftUnique.num, ',', sb)));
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
        gn9 gn9Var = new gn9(bundle, tL_starGiftUnique, j);
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof ry0) && z) {
                ((ry0) dialog).M0 = true;
            }
            finishFragment();
            e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(gn9Var, false, z);
            }
        } else {
            presentFragment(gn9Var, true, z);
        }
        cqc cqcVar = this.f;
        if (cqcVar != null) {
            cqcVar.a(Boolean.valueOf(z));
        }
    }

    public final void l0(HashSet hashSet) {
        wn9 wn9Var = this.d;
        if (hashSet.equals(new HashSet(wn9Var.b))) {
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
        int f = pk7.u1(this.currentAccount).n4.w.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                ho4.v(1, arrayList);
            }
            j41.b0(this).Q(2131623982, 36, wi6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!wn9Var.b.contains(l)) {
                this.y.x.r(longValue);
            }
        }
        wn9Var.t(arrayList);
        E0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        s15 s15Var = this.y;
        if (s15Var != null && s15Var.m.hasFocus()) {
            if (z) {
                s15 s15Var2 = this.y;
                if (s15Var2.m.hasFocus()) {
                    bm.x1(s15Var2.m);
                    s15Var2.g();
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
        getNotificationCenter().a(this, xw7.E3);
        getNotificationCenter().a(this, xw7.L3);
        a9b.v(this.currentAccount, false).m();
        a9b.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.d.i();
        b0();
        this.J = null;
        this.M = null;
        this.O = null;
        this.P = true;
        getNotificationCenter().n(this, xw7.E3);
        getNotificationCenter().n(this, xw7.L3);
        s15 s15Var = this.y;
        if (s15Var != null) {
            bm.r(s15Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null && dxaVar.getOccupyStatusBar()) {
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
        bm.z3(this.h, bm.M(8.67f), i5, bm.M(8.67f), i6);
        this.h.setPadding(0, (bm.M(10.0f) + M) - i5, 0, (bm.M(56.0f) + this.H) - i6);
        bm.z3(this.w, 0, M, 0, 0);
        bm.z3(this.r, 0, 0, 0, this.H);
        C0();
    }

    public final void p0(ykc ykcVar) {
        Object obj = ykcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            o6b o6bVar = new o6b(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            o6bVar.q2();
            o6bVar.d2 = this.e;
            o6bVar.N2 = new an9(this);
            s15 s15Var = this.y;
            if (s15Var != null) {
                s15Var.i(s15Var.m.getText().toString().trim());
            }
            o6bVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            o6bVar.L2 = new an9(this);
            showDialog(o6bVar);
        }
    }

    public final void r0(int i) {
        boolean z;
        int i2;
        int i3;
        HashSet y0;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        Activity parentActivity = getParentActivity();
        if (z) {
            i2 = 2131749361;
        } else {
            i2 = 2131749342;
        }
        String M0 = wi6.M0(i2, null);
        if (z) {
            i3 = 2131749639;
        } else {
            i3 = 2131749636;
        }
        String M02 = wi6.M0(i3, null);
        if (z) {
            y0 = w0();
        } else {
            y0 = y0();
        }
        i15 i15Var = new i15(parentActivity, i, M0, M02, y0, new va((byte) 6, this, z), this.resourceProvider);
        kz6 kz6Var = new kz6(this, z, i15Var, (byte) 17);
        kz6Var.run();
        z0(i15Var, kz6Var);
    }

    public final void s0() {
        i15 i15Var = new i15(getParentActivity(), 0, wi6.M0(2131749646, null), wi6.M0(2131745426, null), new HashSet(this.d.b), new bn9(this, (byte) 1), this.resourceProvider);
        int f = pk7.u1(this.currentAccount).n4.w.f();
        String H = wi6.H(',', "Gift2ResaleCollectionsLimit", f);
        i15Var.n1 = Math.max(1, f);
        i15Var.o1 = H;
        i15Var.E0(d0());
        z0(i15Var, new yc9(this, i15Var, (byte) 10));
    }

    public final void u0() {
        wn9 wn9Var = this.d;
        if (wn9Var.m()) {
            xu2.u(null, 2131749642, j41.b0(this), 2131624070, 36);
            return;
        }
        long longValue = ((Long) wn9Var.b.get(0)).longValue();
        i15 i15Var = new i15(getParentActivity(), 1, wi6.M0(2131749344, null), wi6.M0(2131749637, null), x0(), new bn9(this, (byte) 0), this.resourceProvider);
        HashMap hashMap = new HashMap();
        boolean[] zArr = new boolean[1];
        za9 za9Var = new za9(this, hashMap, i15Var, (byte) 3);
        TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts = new TLMethod_payments_getResaleStarGifts();
        tLMethod_payments_getResaleStarGifts.gift_id = longValue;
        tLMethod_payments_getResaleStarGifts.offset = "";
        tLMethod_payments_getResaleStarGifts.limit = 100;
        tLMethod_payments_getResaleStarGifts.sort_by_price = true;
        wn9Var.x(tLMethod_payments_getResaleStarGifts);
        this.L.add(Integer.valueOf(getConnectionsManager().sendRequest(tLMethod_payments_getResaleStarGifts, new fv0(hashMap, zArr, i15Var, za9Var, (byte) 18))));
        i15Var.l1 = new up1(this, zArr, i15Var, longValue, hashMap, (byte) 1);
        za9Var.run();
        z0(i15Var, za9Var);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        if (getParentActivity() == null) {
            return;
        }
        s15 s15Var = this.y;
        if (s15Var != null) {
            s15Var.i(s15Var.m.getText().toString().trim());
        }
        new wmc(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public final HashSet w0() {
        HashSet hashSet = new HashSet();
        wn9 wn9Var = this.d;
        if (!wn9Var.m.isEmpty()) {
            ArrayList arrayList = wn9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                if (!wn9Var.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id))) {
                    hashSet.add(Long.valueOf(stargiftattributebackdrop.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet x0() {
        HashSet hashSet = new HashSet();
        wn9 wn9Var = this.d;
        if (!wn9Var.l.isEmpty()) {
            ArrayList arrayList = wn9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !wn9Var.l.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet y0() {
        HashSet hashSet = new HashSet();
        wn9 wn9Var = this.d;
        if (!wn9Var.n.isEmpty()) {
            ArrayList arrayList = wn9Var.j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !wn9Var.n.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void z0(i15 i15Var, Runnable runnable) {
        p15 p15Var;
        this.K = g0();
        yc9 yc9Var = new yc9(i15Var, runnable, (byte) 11);
        this.J = yc9Var;
        s15 s15Var = this.y;
        yc9 yc9Var2 = new yc9(this, yc9Var, (byte) 12);
        xcd xcdVar = s15Var.G;
        s15Var.G = null;
        final pi4 pi4Var = new pi4(xcdVar, yc9Var2, (byte) 13);
        i15Var.Q0 = true;
        i15Var.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                pi4 pi4Var2 = pi4Var;
                switch (b) {
                    case 0:
                        pi4Var2.run();
                        return;
                    default:
                        pi4Var2.run();
                        return;
                }
            }
        };
        if (s15Var.b.showDialog(i15Var, new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                pi4 pi4Var2 = pi4Var;
                switch (b) {
                    case 0:
                        pi4Var2.run();
                        return;
                    default:
                        pi4Var2.run();
                        return;
                }
            }
        }) == null) {
            if (this.J == yc9Var) {
                this.J = null;
            }
        } else if (xcdVar != null && (p15Var = (p15) xcdVar.d) != null) {
            p15Var.b(true);
        }
    }

    public ho9(long j, String str, long j2, k0c k0cVar) {
        super(null);
        this.I = new fn9(this);
        this.L = new ArrayList();
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = k0cVar;
        wn9 wn9Var = new wn9(this.currentAccount, j2, new bn9(this, (byte) 2));
        this.d = wn9Var;
        wn9Var.q(false);
    }
}
