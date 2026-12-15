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
public class im9 extends e implements ov7 {
    public static final ArrayList Q = new ArrayList();
    public float E;
    public rn4 F;
    public int G;
    public int H;
    public final jl9 I;
    public ek9 J;
    public int K;
    public final ArrayList L;
    public TL_stars.StarGiftAttribute M;
    public long N;
    public lp3 O;
    public boolean P;
    public final long a;
    public final long b;
    public final String c;
    public final yl9 d;
    public boolean e;
    public zmc f;
    public za h;
    public View n;
    public FrameLayout r;
    public yi2 s;
    public k09 w;
    public boolean x;
    public j15 y;

    public im9(int i, long j, xl9 xl9Var) {
        super(null);
        this.I = new jl9(this);
        this.L = new ArrayList();
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        yl9 yl9Var = new yl9(this.currentAccount, 0L, new fl9(this, (byte) 2));
        this.d = yl9Var;
        yl9Var.b.clear();
        yl9Var.q = xl9Var;
        yl9Var.p();
        yl9Var.q(false);
    }

    public static im9 f0(int i, boolean z) {
        xl9 xl9Var;
        int i2 = 0;
        e7b v = e7b.v(i, false);
        ArrayList arrayList = v.H;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && starGift.availability_resale > 0) {
                long e = glc.h(i).e();
                if (z) {
                    xl9Var = xl9.d;
                } else {
                    xl9Var = xl9.b;
                }
                im9 im9Var = new im9(i, e, xl9Var);
                im9Var.e = true;
                return im9Var;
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
            boolean p = w18.p(tL_starGiftUnique);
            ArrayList arrayList = Q;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                WeakReference weakReference = (WeakReference) obj;
                yl9 yl9Var = (yl9) weakReference.get();
                if (yl9Var == null) {
                    arrayList.remove(weakReference);
                } else {
                    ArrayList arrayList3 = yl9Var.e;
                    if (yl9Var.a == i && (yl9Var.b.isEmpty() || yl9Var.k(tL_starGiftUnique.gift_id))) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList3.size()) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                                if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                    i3++;
                                } else if (w18.p(tL_starGiftUnique2)) {
                                    if (!p) {
                                        yl9Var.s(tL_starGiftUnique2);
                                    } else {
                                        arrayList3.set(i3, tL_starGiftUnique);
                                        zmc zmcVar = yl9Var.d;
                                        if (zmcVar != null) {
                                            zmcVar.a(Boolean.FALSE);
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

    public static Runnable s0(int i, boolean z, zmc zmcVar) {
        im9 f0 = f0(i, z);
        if (f0 != null) {
            zmcVar.a(f0);
            return new vc((byte) 10);
        }
        sv7 f = sv7.f(i);
        il9 il9Var = new il9(f, i, z, zmcVar);
        f.a(il9Var, sv7.I3);
        return new ek9(f, il9Var, (byte) 9);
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
        k09 k09Var = this.w;
        if (k09Var == null || this.x == z) {
            return;
        }
        this.x = z;
        k09Var.setVisibility(0);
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
        scaleX.scaleY(f3).setInterpolator(f73.h).setDuration(320L).setListener(new gj4((byte) 27, this, z)).start();
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im9.B0():void");
    }

    public final void a0(Uri uri) {
        yl9 yl9Var = this.d;
        yl9Var.C = true;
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
            int f = mj7.s1(this.currentAccount).n4.w.f();
            while (arrayList.size() > f) {
                jo4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                yl9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            yl9Var.w(xl9.d);
        } else if ("price_asc".equals(queryParameter)) {
            yl9Var.w(xl9.b);
        } else if ("price_desc".equals(queryParameter)) {
            yl9Var.w(xl9.c);
        } else if ("number".equals(queryParameter)) {
            yl9Var.w(xl9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            yl9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            yl9Var.u(true, true, true);
        }
        HashSet n02 = n0(uri.getQueryParameter("model"));
        HashSet n03 = n0(uri.getQueryParameter("backdrop"));
        HashSet n04 = n0(uri.getQueryParameter("symbol"));
        lp3 lp3Var = new lp3(n02, n03, n04, (byte) 29);
        if (!n02.isEmpty() || !n03.isEmpty() || !n04.isEmpty()) {
            this.O = lp3Var;
        }
        yl9Var.C = false;
        if (yl9Var.D) {
            yl9Var.r();
        }
    }

    public final boolean b0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        yl9 yl9Var = this.d;
        int i = 0;
        if (z6) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = yl9Var.g;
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
            ArrayList arrayList2 = yl9Var.g;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        yl9Var.k.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = yl9Var.h;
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
            ArrayList arrayList4 = yl9Var.h;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    yl9Var.l.add(Integer.valueOf(i5));
                }
            }
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
            return false;
        } else {
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = yl9Var.i;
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
            ArrayList arrayList6 = yl9Var.i;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        yl9Var.m.add(Long.valueOf(j2));
                    }
                }
            }
        }
        yl9Var.r();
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 8));
        this.simpleActionBar.setTitle(ii6.M0(2131742595, null));
        e7b.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        gzb.h(eyb.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za(this, this, new gr8(this, (byte) 10), new el9(this), new jd8(this, (byte) 23), (byte) 4);
        this.h = zaVar;
        zaVar.h3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new js1((byte) 11));
        this.h.k(new ap7(this, (byte) 14));
        frameLayout.addView(this.h, j3f.e(-1, -1, 119));
        k09 k09Var = new k09(context, new View.OnClickListener(this) {
            public final im9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                im9 im9Var = this.b;
                switch (b) {
                    case 0:
                        yl9 yl9Var = im9Var.d;
                        if (!im9Var.i0() && TextUtils.isEmpty(yl9Var.c)) {
                            yl9Var.s = yl9Var.g();
                            yl9Var.t = yl9Var.h();
                            yl9Var.u = true;
                        } else {
                            yl9Var.j();
                        }
                        im9Var.d0();
                        return;
                    default:
                        yl9 yl9Var2 = im9Var.d;
                        if (yl9Var2.o()) {
                            yl9Var2.u(true, true, true);
                        } else {
                            yl9Var2.u(true, false, false);
                        }
                        im9Var.B0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.w = k09Var;
        this.x = false;
        k09Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, j3f.e(-1, -1, 119));
        yl9 yl9Var = this.d;
        if (yl9Var.e.isEmpty() && !yl9Var.y && yl9Var.z) {
            A0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, j3f.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        j15 j15Var = new j15(this, baseSimpleGlass, this.resourceProvider, this.I);
        this.y = j15Var;
        this.simpleActionBar.addView(j15Var.g, j3f.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(bm.M(4.0f), 0, bm.M(15.0f), 0);
        linearLayout.setOrientation(0);
        yi2 yi2Var = new yi2(24, this.resourceProvider, context);
        this.s = yi2Var;
        yi2Var.b(eyb.b7, eyb.d7, eyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(yl9Var.o(), false);
        yi2Var.setDrawBackgroundAsArc(10);
        yi2Var.setTranslationX(bm.M(4.0f));
        yi2Var.setScaleX(0.8f);
        yi2Var.setScaleY(0.8f);
        linearLayout.addView(yi2Var, j3f.r(26, 26, 16));
        TextView textView = new TextView(context);
        gzb.X(textView, eyb.A6, this.resourceProvider);
        zu2.p(14.0f, 1, 2131749366, textView, null);
        linearLayout.addView(textView, j3f.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        FrameLayout frameLayout3 = this.r;
        rm0 c = baseSimpleGlass.c.c(frameLayout3, null, false);
        c.q(s4e.l(this.resourceProvider));
        c.r(bm.M(8.0f));
        c.s(bm.M(20.0f));
        frameLayout3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final im9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                im9 im9Var = this.b;
                switch (b) {
                    case 0:
                        yl9 yl9Var2 = im9Var.d;
                        if (!im9Var.i0() && TextUtils.isEmpty(yl9Var2.c)) {
                            yl9Var2.s = yl9Var2.g();
                            yl9Var2.t = yl9Var2.h();
                            yl9Var2.u = true;
                        } else {
                            yl9Var2.j();
                        }
                        im9Var.d0();
                        return;
                    default:
                        yl9 yl9Var22 = im9Var.d;
                        if (yl9Var22.o()) {
                            yl9Var22.u(true, true, true);
                        } else {
                            yl9Var22.u(true, false, false);
                        }
                        im9Var.B0();
                        return;
                }
            }
        });
        this.r.addView(linearLayout, j3f.c(-1.0f, -2));
        t9f.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, j3f.e(-2, 56, 81));
        if (!yl9Var.g() || (!yl9Var.h() && !yl9Var.f())) {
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
        rn4 rn4Var = new rn4(getParentActivity());
        this.F = rn4Var;
        frameLayout.addView(rn4Var, j3f.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        B0();
        return frameLayout;
    }

    public final void d0() {
        this.M = null;
        this.O = null;
        j15 j15Var = this.y;
        if (j15Var != null) {
            j15Var.j();
        }
        yl9 yl9Var = this.d;
        yl9Var.k.clear();
        yl9Var.l.clear();
        yl9Var.m.clear();
        HashSet hashSet = new HashSet(yl9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(yl9Var.c);
        yl9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            yl9Var.t(arrayList2);
        } else if (isEmpty) {
            yl9Var.r();
        }
        B0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        j15 j15Var = this.y;
        if (j15Var != null) {
            if (i == sv7.B3) {
                j15Var.k();
            } else if (i == sv7.I3) {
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
            v05 v05Var = new v05();
            v05Var.a = starGift.id;
            v05Var.b = starGift.title;
            v05Var.d = starGift.getDocument();
            v05Var.c = (int) starGift.availability_resale;
            v05Var.h = y0(starGift.resell_min_stars);
            v05Var.j = starGift.is_new;
            arrayList.add(v05Var);
        }
        return arrayList;
    }

    public final int g0() {
        yl9 yl9Var = this.d;
        int size = yl9Var.h.size();
        int size2 = yl9Var.i.size();
        int hashCode = yl9Var.n.hashCode();
        int hashCode2 = yl9Var.o.hashCode();
        return yl9Var.p.hashCode() + ((hashCode2 + ((hashCode + ((size2 + ((size + (yl9Var.g.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList h0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = e7b.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new os7((byte) 18));
        return arrayList;
    }

    public final boolean i0() {
        yl9 yl9Var = this.d;
        HashSet hashSet = new HashSet(yl9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        if (hashSet.equals(new HashSet(arrayList)) && yl9Var.k.isEmpty() && yl9Var.l.isEmpty() && yl9Var.m.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().H0) && hp2.h(getThemedColor(eyb.U6)) > 0.699999988079071d) {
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
        yl9 yl9Var = this.d;
        if (!yl9Var.y && !yl9Var.z && (this.h.getLayoutManager() instanceof ob6) && (M0 = ((ob6) this.h.getLayoutManager()).M0()) != -1 && M0 >= yl9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void k0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == glc.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            m41 b0 = m41.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = ii6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            e41 O = b0.O(document, M0, ii6.a0(null, null, 2131752863, e37.m(tL_starGiftUnique.num, ',', sb)));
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
        kl9 kl9Var = new kl9(bundle, tL_starGiftUnique, j);
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof vy0) && z) {
                ((vy0) dialog).M0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(kl9Var, false, z);
            }
        } else {
            presentFragment(kl9Var, true, z);
        }
        zmc zmcVar = this.f;
        if (zmcVar != null) {
            zmcVar.a(Boolean.valueOf(z));
        }
    }

    public final void l0(HashSet hashSet) {
        yl9 yl9Var = this.d;
        if (hashSet.equals(new HashSet(yl9Var.b))) {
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
        int f = mj7.s1(this.currentAccount).n4.w.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                jo4.v(1, arrayList);
            }
            m41.b0(this).Q(2131623982, 36, ii6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!yl9Var.b.contains(l)) {
                this.y.x.q(longValue);
            }
        }
        yl9Var.t(arrayList);
        B0();
    }

    public final void o0(iic iicVar) {
        Object obj = iicVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            t4b t4bVar = new t4b(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            t4bVar.m2();
            t4bVar.d2 = this.e;
            t4bVar.M2 = new el9(this);
            j15 j15Var = this.y;
            if (j15Var != null) {
                j15Var.i(j15Var.m.getText().toString().trim());
            }
            t4bVar.i2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            t4bVar.L2 = new el9(this);
            showDialog(t4bVar);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        j15 j15Var = this.y;
        if (j15Var != null && j15Var.m.hasFocus()) {
            if (z) {
                j15 j15Var2 = this.y;
                if (j15Var2.m.hasFocus()) {
                    bm.w1(j15Var2.m);
                    j15Var2.g();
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
        getNotificationCenter().a(this, sv7.B3);
        getNotificationCenter().a(this, sv7.I3);
        e7b.v(this.currentAccount, false).m();
        e7b.v(this.currentAccount, true).m();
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
        getNotificationCenter().n(this, sv7.B3);
        getNotificationCenter().n(this, sv7.I3);
        j15 j15Var = this.y;
        if (j15Var != null) {
            bm.r(j15Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        cva cvaVar = this.simpleActionBar;
        if (cvaVar != null && cvaVar.getOccupyStatusBar()) {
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
        String M0 = ii6.M0(i2, null);
        if (z) {
            i3 = 2131749676;
        } else {
            i3 = 2131749673;
        }
        String M02 = ii6.M0(i3, null);
        if (z) {
            w0 = u0();
        } else {
            w0 = w0();
        }
        z05 z05Var = new z05(parentActivity, i, M0, M02, w0, new va((byte) 6, this, z), this.resourceProvider);
        iy6 iy6Var = new iy6(this, z, z05Var, (byte) 17);
        iy6Var.run();
        x0(z05Var, iy6Var);
    }

    public final void r0() {
        z05 z05Var = new z05(getParentActivity(), 0, ii6.M0(2131749683, null), ii6.M0(2131745476, null), new HashSet(this.d.b), new fl9(this, (byte) 1), this.resourceProvider);
        int f = mj7.s1(this.currentAccount).n4.w.f();
        String H = ii6.H(',', "Gift2ResaleCollectionsLimit", f);
        z05Var.n1 = Math.max(1, f);
        z05Var.o1 = H;
        z05Var.D0(e0());
        x0(z05Var, new ek9(this, z05Var, (byte) 5));
    }

    public final void t0() {
        yl9 yl9Var = this.d;
        if (yl9Var.m()) {
            zu2.u(null, 2131749679, m41.b0(this), 2131624069, 36);
            return;
        }
        long longValue = ((Long) yl9Var.b.get(0)).longValue();
        z05 z05Var = new z05(getParentActivity(), 1, ii6.M0(2131749381, null), ii6.M0(2131749674, null), v0(), new fl9(this, (byte) 0), this.resourceProvider);
        HashMap hashMap = new HashMap();
        boolean[] zArr = new boolean[1];
        va8 va8Var = new va8(this, hashMap, z05Var, (byte) 27);
        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
        getresalestargifts.gift_id = longValue;
        getresalestargifts.offset = "";
        getresalestargifts.limit = 100;
        getresalestargifts.sort_by_price = true;
        yl9Var.x(getresalestargifts);
        this.L.add(Integer.valueOf(getConnectionsManager().sendRequest(getresalestargifts, new jv0(hashMap, zArr, z05Var, va8Var, (byte) 18))));
        z05Var.l1 = new xp1(this, zArr, z05Var, longValue, hashMap, (byte) 1);
        va8Var.run();
        x0(z05Var, va8Var);
    }

    public final HashSet u0() {
        HashSet hashSet = new HashSet();
        yl9 yl9Var = this.d;
        if (!yl9Var.l.isEmpty()) {
            ArrayList arrayList = yl9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                if (!yl9Var.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id))) {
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
        yl9 yl9Var = this.d;
        if (!yl9Var.k.isEmpty()) {
            ArrayList arrayList = yl9Var.g;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !yl9Var.k.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet w0() {
        HashSet hashSet = new HashSet();
        yl9 yl9Var = this.d;
        if (!yl9Var.m.isEmpty()) {
            ArrayList arrayList = yl9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !yl9Var.m.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void x0(z05 z05Var, Runnable runnable) {
        g15 g15Var;
        this.K = g0();
        ek9 ek9Var = new ek9(z05Var, runnable, (byte) 6);
        this.J = ek9Var;
        j15 j15Var = this.y;
        ek9 ek9Var2 = new ek9(this, ek9Var, (byte) 7);
        q9d q9dVar = j15Var.G;
        j15Var.G = null;
        final si4 si4Var = new si4(q9dVar, ek9Var2, (byte) 12);
        z05Var.Q0 = true;
        z05Var.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                si4 si4Var2 = si4Var;
                switch (b) {
                    case 0:
                        si4Var2.run();
                        return;
                    default:
                        si4Var2.run();
                        return;
                }
            }
        };
        if (j15Var.b.showDialog(z05Var, new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                si4 si4Var2 = si4Var;
                switch (b) {
                    case 0:
                        si4Var2.run();
                        return;
                    default:
                        si4Var2.run();
                        return;
                }
            }
        }) == null) {
            if (this.J == ek9Var) {
                this.J = null;
            }
        } else if (q9dVar != null && (g15Var = (g15) q9dVar.d) != null) {
            g15Var.b(true);
        }
    }

    public final void z0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im9.z0():void");
    }

    public im9(long j, String str, long j2, ayb aybVar) {
        super(null);
        this.I = new jl9(this);
        this.L = new ArrayList();
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = aybVar;
        yl9 yl9Var = new yl9(this.currentAccount, j2, new fl9(this, (byte) 2));
        this.d = yl9Var;
        yl9Var.q(false);
    }
}
