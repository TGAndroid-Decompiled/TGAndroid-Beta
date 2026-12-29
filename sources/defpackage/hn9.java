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
import java.util.Iterator;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class hn9 extends e implements ax7 {
    public static final ArrayList T = new ArrayList();
    public float H;
    public mo4 I;
    public int J;
    public int K;
    public final v87 L;
    public n99 M;
    public int N;
    public cc7 O;
    public Uri P;
    public boolean Q;
    public boolean R;
    public od6 S;
    public final long a;
    public final long b;
    public final String c;
    public final xm9 d;
    public boolean e;
    public ubf f;
    public xa h;
    public View n;
    public FrameLayout r;
    public ki2 s;
    public nm9 w;
    public boolean x;
    public n25 y;

    public hn9(int i, long j) {
        super(null);
        this.L = new v87(this, (byte) 17);
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        xm9 xm9Var = new xm9(this.currentAccount, 0L, new bm9(this, (byte) 0));
        this.d = xm9Var;
        xm9Var.b.clear();
        xm9Var.q();
        xm9Var.r(false);
    }

    public static String r0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet s0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String r0 = r0(str2);
                if (!r0.isEmpty()) {
                    hashSet.add(r0);
                }
            }
        }
        return hashSet;
    }

    public static void u0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            boolean p = v38.p(tL_starGiftUnique);
            ArrayList arrayList = T;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                WeakReference weakReference = (WeakReference) obj;
                xm9 xm9Var = (xm9) weakReference.get();
                if (xm9Var == null) {
                    arrayList.remove(weakReference);
                } else {
                    ArrayList arrayList3 = xm9Var.b;
                    ArrayList arrayList4 = xm9Var.e;
                    if (xm9Var.a == i && (arrayList3.isEmpty() || arrayList3.contains(Long.valueOf(tL_starGiftUnique.gift_id)))) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList4.size()) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList4.get(i3);
                                if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                    i3++;
                                } else if (v38.p(tL_starGiftUnique2)) {
                                    if (!p) {
                                        xm9Var.t(tL_starGiftUnique2);
                                    } else {
                                        arrayList4.set(i3, tL_starGiftUnique);
                                        ubf ubfVar = xm9Var.d;
                                        if (ubfVar != null) {
                                            ubfVar.a(Boolean.FALSE);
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

    public final void A0(c25 c25Var, Runnable runnable) {
        k25 k25Var;
        this.N = l0();
        n99 n99Var = new n99(c25Var, runnable, (byte) 24);
        this.M = n99Var;
        n25 n25Var = this.y;
        n99 n99Var2 = new n99(this, n99Var, (byte) 25);
        zia ziaVar = n25Var.G;
        n25Var.G = null;
        final nj4 nj4Var = new nj4(ziaVar, n99Var2, (byte) 21);
        c25Var.T0 = true;
        c25Var.J0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                nj4 nj4Var2 = nj4Var;
                switch (b) {
                    case 0:
                        nj4Var2.run();
                        return;
                    default:
                        nj4Var2.run();
                        return;
                }
            }
        };
        if (n25Var.b.showDialog(c25Var, new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                nj4 nj4Var2 = nj4Var;
                switch (b) {
                    case 0:
                        nj4Var2.run();
                        return;
                    default:
                        nj4Var2.run();
                        return;
                }
            }
        }) == null) {
            if (this.M == n99Var) {
                this.M = null;
            }
        } else if (ziaVar != null && (k25Var = (k25) ziaVar.e) != null) {
            k25Var.b(true);
        }
    }

    public final CharSequence B0(boolean z) {
        String str;
        int i = this.d.g;
        if (z) {
            str = "GiftUnlistedOnly";
        } else {
            str = "GiftUnlistedMore";
        }
        return TextUtils.concat(fj6.H(',', str, i), " ", nm.I2(nm.m2(fj6.M0(2131749252, null), new gz8(this, (byte) 28)), true));
    }

    public final void C0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn9.C0():void");
    }

    public final void D0(boolean z) {
        float f;
        float f2;
        nm9 nm9Var = this.w;
        if (nm9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        nm9Var.setVisibility(0);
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
        scaleX.scaleY(f3).setInterpolator(i63.h).setDuration(320L).setListener(new by8(this, (byte) 11)).start();
    }

    public final void E0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn9.E0():void");
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 11));
        this.simpleActionBar.setTitle(fj6.M0(2131742450, null));
        h7b.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        ane.h(yle.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        di0 baseSimpleGlass = getBaseSimpleGlass();
        xa xaVar = new xa(this, this, new ps8(this, (byte) 10), new em9(this), new s98(this, (byte) 27), (byte) 4);
        this.h = xaVar;
        xaVar.j3.r = false;
        xaVar.setSpanCount(3);
        this.h.i(new uj3((byte) 11));
        this.h.l(new xd7(this, (byte) 16));
        frameLayout.addView(this.h, euh.e(-1, -1, 119));
        nm9 nm9Var = new nm9(context, new View.OnClickListener(this) {
            public final hn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hn9 hn9Var = this.b;
                switch (b) {
                    case 0:
                        xm9 xm9Var = hn9Var.d;
                        if (!hn9Var.n0() && TextUtils.isEmpty(xm9Var.c)) {
                            xm9Var.u = xm9Var.g();
                            xm9Var.v = xm9Var.h();
                            xm9Var.w = true;
                        } else {
                            xm9Var.j();
                        }
                        hn9Var.i0();
                        return;
                    default:
                        xm9 xm9Var2 = hn9Var.d;
                        if (xm9Var2.p()) {
                            xm9Var2.v(true, true, true);
                        } else {
                            xm9Var2.v(true, false, false);
                        }
                        hn9Var.E0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.w = nm9Var;
        this.x = false;
        nm9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, euh.e(-1, -1, 119));
        xm9 xm9Var = this.d;
        if (xm9Var.e.isEmpty() && !xm9Var.A && xm9Var.B) {
            D0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, euh.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        n25 n25Var = new n25(this, baseSimpleGlass, this.resourceProvider, this.L);
        this.y = n25Var;
        this.simpleActionBar.addView(n25Var.g, euh.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(nm.M(4.0f), 0, nm.M(15.0f), 0);
        linearLayout.setOrientation(0);
        ki2 ki2Var = new ki2(24, this.resourceProvider, context);
        this.s = ki2Var;
        ki2Var.b(yle.b7, yle.d7, yle.e7);
        ki2Var.setDrawUnchecked(true);
        ki2Var.a(xm9Var.p(), false);
        ki2Var.setDrawBackgroundAsArc(10);
        ki2Var.setTranslationX(nm.M(4.0f));
        ki2Var.setScaleX(0.8f);
        ki2Var.setScaleY(0.8f);
        linearLayout.addView(ki2Var, euh.r(26, 26, 16));
        TextView textView = new TextView(context);
        ane.X(textView, yle.A6, this.resourceProvider);
        eu2.q(14.0f, 1, 2131749299, textView, null);
        linearLayout.addView(textView, euh.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        FrameLayout frameLayout3 = this.r;
        in0 c = baseSimpleGlass.c.c(frameLayout3, null, false);
        c.q(awg.m(this.resourceProvider));
        c.r(nm.M(8.0f));
        c.s(nm.M(20.0f));
        frameLayout3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final hn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                hn9 hn9Var = this.b;
                switch (b) {
                    case 0:
                        xm9 xm9Var2 = hn9Var.d;
                        if (!hn9Var.n0() && TextUtils.isEmpty(xm9Var2.c)) {
                            xm9Var2.u = xm9Var2.g();
                            xm9Var2.v = xm9Var2.h();
                            xm9Var2.w = true;
                        } else {
                            xm9Var2.j();
                        }
                        hn9Var.i0();
                        return;
                    default:
                        xm9 xm9Var22 = hn9Var.d;
                        if (xm9Var22.p()) {
                            xm9Var22.v(true, true, true);
                        } else {
                            xm9Var22.v(true, false, false);
                        }
                        hn9Var.E0();
                        return;
                }
            }
        });
        this.r.addView(linearLayout, euh.c(-1.0f, -2));
        u0i.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, euh.e(-2, 56, 81));
        if (!xm9Var.g() || (!xm9Var.h() && !xm9Var.f())) {
            this.r.setVisibility(8);
        }
        int i = this.y.a;
        int M = nm.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.y.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.y.i, layoutParams2);
        mo4 mo4Var = new mo4(getParentActivity());
        this.I = mo4Var;
        frameLayout.addView(mo4Var, euh.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        E0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.L3;
        if (i == i3 && this.P != null && !h7b.v(this.currentAccount, false).H.isEmpty()) {
            Uri uri = this.P;
            this.P = null;
            h0(uri);
        }
        n25 n25Var = this.y;
        if (n25Var != null) {
            if (i == ex7.E3) {
                n25Var.k();
            } else if (i == i3) {
                E0();
            }
        }
    }

    public final void h0(Uri uri) {
        HashSet s0 = s0(uri.getQueryParameter("collection"));
        if (!s0.isEmpty() && h7b.v(this.currentAccount, false).H.isEmpty()) {
            this.P = uri;
            return;
        }
        xm9 xm9Var = this.d;
        xm9Var.E = true;
        if (!s0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList m0 = m0();
            int size = m0.size();
            int i = 0;
            while (i < size) {
                Object obj = m0.get(i);
                i++;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                String str = starGift.title;
                if (str != null && s0.contains(r0(str))) {
                    arrayList.add(Long.valueOf(starGift.id));
                }
            }
            int f = mk7.w1(this.currentAccount).r4.x.f();
            while (arrayList.size() > f) {
                sh4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                xm9Var.u(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            xm9Var.x(wm9.d);
        } else if ("price_asc".equals(queryParameter)) {
            xm9Var.x(wm9.b);
        } else if ("price_desc".equals(queryParameter)) {
            xm9Var.x(wm9.c);
        } else if ("number".equals(queryParameter)) {
            xm9Var.x(wm9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            xm9Var.v(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            xm9Var.v(true, true, true);
        }
        HashSet s02 = s0(uri.getQueryParameter("model"));
        HashSet s03 = s0(uri.getQueryParameter("backdrop"));
        HashSet s04 = s0(uri.getQueryParameter("symbol"));
        cc7 cc7Var = new cc7(s02, s03, s04, (byte) 8);
        if (!s02.isEmpty() || !s03.isEmpty() || !s04.isEmpty()) {
            this.O = cc7Var;
        }
        xm9Var.E = false;
        if (xm9Var.F) {
            xm9Var.s();
        }
    }

    public final void i0() {
        this.O = null;
        n25 n25Var = this.y;
        if (n25Var != null) {
            n25Var.j();
        }
        xm9 xm9Var = this.d;
        xm9Var.m.clear();
        xm9Var.n.clear();
        xm9Var.o.clear();
        HashSet hashSet = new HashSet(xm9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(xm9Var.c);
        xm9Var.w(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            xm9Var.u(arrayList2);
        } else if (isEmpty) {
            xm9Var.s();
        }
        E0();
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().K0) && so2.h(getThemedColor(yle.U6)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final ArrayList j0() {
        ArrayList arrayList = new ArrayList();
        ArrayList m0 = m0();
        int size = m0.size();
        int i = 0;
        while (i < size) {
            Object obj = m0.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            z15 z15Var = new z15();
            z15Var.a = starGift.id;
            z15Var.b = starGift.title;
            z15Var.d = starGift;
            z15Var.e = starGift.getDocument();
            z15Var.c = (int) starGift.availability_resale;
            long j = starGift.resell_min_stars;
            double d = -1.0d;
            if (j > 0) {
                double c = uk.h(j, vk.a).e(vk.b).c();
                if (c > 0.0d) {
                    d = c;
                }
            }
            z15Var.i = d;
            z15Var.k = starGift.is_new;
            arrayList.add(z15Var);
        }
        return arrayList;
    }

    public final void k0(ArrayList arrayList) {
        xm9 xm9Var = this.d;
        ArrayList arrayList2 = xm9Var.e;
        ArrayList arrayList3 = xm9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(p45.i(0, (TL_stars.TL_starGiftUnique) obj, false, false, false, true, false));
        }
        CharSequence charSequence = null;
        if (!xm9Var.A && xm9Var.B) {
            if (xm9Var.g > 0 && !arrayList3.isEmpty()) {
                if (this.S == null) {
                    od6 od6Var = new od6(getParentActivity(), null);
                    this.S = od6Var;
                    ane.X(od6Var, yle.u6, this.resourceProvider);
                    ane.G(this.S, yle.Rc, this.resourceProvider);
                    this.S.setTextSize(1, 14.0f);
                    this.S.setGravity(17);
                    this.S.setPadding(nm.M(48.0f), nm.M(20.0f), nm.M(48.0f), nm.M(20.0f));
                }
                this.S.setText(B0(false));
                arrayList.add(v6f.j(-16, this.S));
            }
        } else {
            v6f q = v6f.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            v6f q2 = v6f.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            v6f q3 = v6f.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                v6f q4 = v6f.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                v6f q5 = v6f.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                v6f q6 = v6f.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                v6f q7 = v6f.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                v6f q8 = v6f.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                v6f q9 = v6f.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                v6f q10 = v6f.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                v6f q11 = v6f.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                v6f q12 = v6f.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                v6f q13 = v6f.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                v6f q14 = v6f.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                v6f q15 = v6f.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        }
        nm9 nm9Var = this.w;
        if (nm9Var != null) {
            if (xm9Var.g > 0) {
                charSequence = B0(true);
            }
            nm9Var.setUnlisted(charSequence);
        }
        if (arrayList.isEmpty() && !xm9Var.A) {
            z = true;
        }
        D0(z);
    }

    public final int l0() {
        xm9 xm9Var = this.d;
        int size = xm9Var.i.size();
        int size2 = xm9Var.j.size();
        int hashCode = xm9Var.p.hashCode();
        int hashCode2 = xm9Var.q.hashCode();
        return xm9Var.r.hashCode() + ((hashCode2 + ((hashCode + ((size2 + ((size + (xm9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList m0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = h7b.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (starGift instanceof TL_stars.TL_starGift) {
                if (starGift.availability_resale <= 0) {
                    if (this.d.b.contains(Long.valueOf(starGift.id))) {
                    }
                }
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new il7((byte) 25));
        return arrayList;
    }

    public final boolean n0() {
        xm9 xm9Var = this.d;
        HashSet hashSet = new HashSet(xm9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        if (hashSet.equals(new HashSet(arrayList)) && xm9Var.m.isEmpty() && xm9Var.n.isEmpty() && xm9Var.o.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean o0() {
        int M0;
        xm9 xm9Var = this.d;
        if (!xm9Var.A && !xm9Var.B && (this.h.getLayoutManager() instanceof xb6) && (M0 = ((xb6) this.h.getLayoutManager()).M0()) != -1 && M0 >= xm9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        n25 n25Var = this.y;
        if (n25Var != null && n25Var.m.hasFocus()) {
            if (z) {
                n25 n25Var2 = this.y;
                if (n25Var2.m.hasFocus()) {
                    nm.x1(n25Var2.m);
                    n25Var2.g();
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
        getNotificationCenter().a(this, ex7.E3);
        getNotificationCenter().a(this, ex7.L3);
        h7b.v(this.currentAccount, false).m();
        h7b.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.d.i();
        this.M = null;
        this.O = null;
        this.Q = true;
        getNotificationCenter().n(this, ex7.E3);
        getNotificationCenter().n(this, ex7.L3);
        n25 n25Var = this.y;
        if (n25Var != null) {
            nm.r(n25Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null && gvaVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, nm.m);
        }
        this.J = i2;
        this.K = Math.max(i4, nm.n);
        if (this.h == null) {
            return;
        }
        int M = nm.M(83.0f) + di0.h(this.J);
        int i6 = -di0.g(this.J);
        int i7 = -di0.g(this.K);
        nm.A3(this.h, nm.M(8.67f), i6, nm.M(8.67f), i7);
        this.h.setPadding(0, (nm.M(10.0f) + M) - i6, 0, (nm.M(56.0f) + this.K) - i7);
        FrameLayout frameLayout = this.r;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        nm9 nm9Var = this.w;
        int i8 = this.K;
        if (z) {
            i5 = nm.M(48.0f);
        } else {
            i5 = 0;
        }
        nm.A3(nm9Var, 0, M, 0, i8 + i5);
        nm.A3(this.r, 0, 0, 0, this.K);
        C0();
    }

    public final void p0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == t9f.h(this.currentAccount).e()) {
            this.d.t(tL_starGiftUnique);
            v41 b0 = v41.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = fj6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            o41 O = b0.O(document, M0, fj6.a0(null, null, 2131752831, zt6.m(tL_starGiftUnique.num, ',', sb)));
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
        gm9 gm9Var = new gm9(bundle, tL_starGiftUnique, j);
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof dz0) && z) {
                ((dz0) dialog).P0 = true;
            }
            finishFragment();
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                T2.presentFragment(gm9Var, false, z);
            }
        } else {
            presentFragment(gm9Var, true, z);
        }
        ubf ubfVar = this.f;
        if (ubfVar != null) {
            ubfVar.a(Boolean.valueOf(z));
        }
    }

    public final void q0(HashSet hashSet) {
        xm9 xm9Var = this.d;
        if (hashSet.equals(new HashSet(xm9Var.b))) {
            return;
        }
        this.O = null;
        ArrayList m0 = m0();
        ArrayList arrayList = new ArrayList();
        int size = m0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = m0.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (hashSet.contains(Long.valueOf(starGift.id))) {
                arrayList.add(Long.valueOf(starGift.id));
            }
        }
        if (m0.size() > 1 && arrayList.size() == m0.size()) {
            arrayList.clear();
        }
        int f = mk7.w1(this.currentAccount).r4.x.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                sh4.v(1, arrayList);
            }
            v41.b0(this).Q(2131623982, 36, fj6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!xm9Var.b.contains(l)) {
                this.y.x.a(longValue);
            }
        }
        xm9Var.u(arrayList);
        E0();
    }

    public final void t0(v6f v6fVar) {
        Object obj = v6fVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            v4b v4bVar = new v4b(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            v4bVar.q2();
            v4bVar.g2 = this.e;
            v4bVar.Q2 = new em9(this);
            n25 n25Var = this.y;
            if (n25Var != null) {
                n25Var.i(n25Var.m.getText().toString().trim());
            }
            v4bVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            v4bVar.O2 = new em9(this);
            showDialog(v4bVar);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i) {
        boolean z;
        int i2;
        int i3;
        HashSet hashSet;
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
        String M0 = fj6.M0(i2, null);
        if (z) {
            i3 = 2131749605;
        } else {
            i3 = 2131749602;
        }
        String M02 = fj6.M0(i3, null);
        if (z) {
            hashSet = z0();
        } else {
            hashSet = new HashSet(this.d.o);
        }
        c25 c25Var = new c25(parentActivity, i, M0, M02, hashSet, new ta(this, z, (byte) 6), this.resourceProvider);
        kz6 kz6Var = new kz6(this, z, c25Var, (byte) 18);
        kz6Var.run();
        A0(c25Var, kz6Var);
    }

    public final void w0() {
        c25 c25Var = new c25(getParentActivity(), 0, fj6.M0(2131749612, null), fj6.M0(2131745365, null), new HashSet(this.d.b), new bm9(this, (byte) 2), this.resourceProvider);
        int f = mk7.w1(this.currentAccount).r4.x.f();
        String H = fj6.H(',', "Gift2ResaleCollectionsLimit", f);
        c25Var.o1 = Math.max(1, f);
        c25Var.p1 = H;
        c25Var.D0(j0());
        A0(c25Var, new cm9(this, c25Var, (byte) 1));
    }

    public final void x0() {
        xm9 xm9Var = this.d;
        if (xm9Var.n()) {
            eu2.v(null, 2131749608, v41.b0(this), 2131624084, 36);
            return;
        }
        ((Long) xm9Var.b.get(0)).getClass();
        c25 c25Var = new c25(getParentActivity(), 1, fj6.M0(2131749314, null), fj6.M0(2131749603, null), new HashSet(xm9Var.m), new bm9(this, (byte) 1), this.resourceProvider);
        cm9 cm9Var = new cm9(this, c25Var, (byte) 0);
        cm9Var.run();
        A0(c25Var, cm9Var);
    }

    public final void y0() {
        if (getParentActivity() == null) {
            return;
        }
        n25 n25Var = this.y;
        if (n25Var != null) {
            n25Var.i(n25Var.m.getText().toString().trim());
        }
        new r8f(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public final HashSet z0() {
        HashSet hashSet = new HashSet();
        Iterator it = this.d.n.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((Integer) it.next()).intValue()));
        }
        return hashSet;
    }

    public hn9(long j, String str, long j2, ule uleVar) {
        super(null);
        this.L = new v87(this, (byte) 17);
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = uleVar;
        xm9 xm9Var = new xm9(this.currentAccount, j2, new bm9(this, (byte) 0));
        this.d = xm9Var;
        xm9Var.r(false);
    }
}
