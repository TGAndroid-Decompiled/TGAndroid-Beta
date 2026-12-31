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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class uh9 extends e implements ss7 {
    public static final ArrayList T = new ArrayList();
    public float H;
    public zl4 I;
    public int J;
    public int K;
    public final g88 L;
    public e49 M;
    public int N;
    public c27 O;
    public Uri P;
    public boolean Q;
    public boolean R;
    public aa6 S;
    public final long a;
    public final long b;
    public final String c;
    public final kh9 d;
    public boolean e;
    public yjf f;
    public za h;
    public View n;
    public FrameLayout r;
    public xg2 s;
    public bh9 w;
    public boolean x;
    public xz4 y;

    public uh9(int i, long j) {
        super(null);
        this.L = new g88(this, (byte) 14);
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        kh9 kh9Var = new kh9(this.currentAccount, 0L, new pg9(this, (byte) 0));
        this.d = kh9Var;
        kh9Var.b.clear();
        kh9Var.q();
        kh9Var.r(false);
    }

    public static String q0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet r0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String q0 = q0(str2);
                if (!q0.isEmpty()) {
                    hashSet.add(q0);
                }
            }
        }
        return hashSet;
    }

    public static void t0(int i, nxc nxcVar) {
        if (!TextUtils.isEmpty(nxcVar.slug)) {
            boolean p = mz7.p(nxcVar);
            ArrayList arrayList = T;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                WeakReference weakReference = (WeakReference) obj;
                kh9 kh9Var = (kh9) weakReference.get();
                if (kh9Var == null) {
                    arrayList.remove(weakReference);
                } else {
                    ArrayList arrayList3 = kh9Var.b;
                    ArrayList arrayList4 = kh9Var.e;
                    if (kh9Var.a == i && (arrayList3.isEmpty() || arrayList3.contains(Long.valueOf(nxcVar.gift_id)))) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList4.size()) {
                                nxc nxcVar2 = (nxc) arrayList4.get(i3);
                                if (!nxcVar.slug.equals(nxcVar2.slug)) {
                                    i3++;
                                } else if (mz7.p(nxcVar2)) {
                                    if (!p) {
                                        kh9Var.t(nxcVar2);
                                    } else {
                                        arrayList4.set(i3, nxcVar);
                                        yjf yjfVar = kh9Var.d;
                                        if (yjfVar != null) {
                                            yjfVar.a(Boolean.FALSE);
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

    public final CharSequence A0(boolean z) {
        String str;
        int i = this.d.g;
        if (z) {
            str = "GiftUnlistedOnly";
        } else {
            str = "GiftUnlistedMore";
        }
        return TextUtils.concat(rf6.H(',', str, i), " ", pm.I2(pm.m2(rf6.M0(2131749252, null), new nv8(this, (byte) 25)), true));
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh9.B0():void");
    }

    public final void C0(boolean z) {
        float f;
        float f2;
        bh9 bh9Var = this.w;
        if (bh9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        bh9Var.setVisibility(0);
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
        scaleX.scaleY(f3).setInterpolator(t43.h).setDuration(320L).setListener(new bt8(this, (byte) 11)).start();
    }

    public final void D0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh9.D0():void");
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 13));
        this.simpleActionBar.setTitle(rf6.M0(2131742448, null));
        l0b.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        bwe.h(ave.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za(this, this, new un8(this, (byte) 10), new sg9(this), new h58(this, (byte) 27), (byte) 4);
        this.h = zaVar;
        zaVar.j3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new di3((byte) 11));
        this.h.l(new q87(this, (byte) 17));
        frameLayout.addView(this.h, g2i.e(-1, -1, 119));
        bh9 bh9Var = new bh9(context, new View.OnClickListener(this) {
            public final uh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uh9 uh9Var = this.b;
                switch (b) {
                    case 0:
                        kh9 kh9Var = uh9Var.d;
                        if (!uh9Var.m0() && TextUtils.isEmpty(kh9Var.c)) {
                            kh9Var.u = kh9Var.g();
                            kh9Var.v = kh9Var.h();
                            kh9Var.w = true;
                        } else {
                            kh9Var.j();
                        }
                        uh9Var.f0();
                        return;
                    default:
                        kh9 kh9Var2 = uh9Var.d;
                        if (kh9Var2.p()) {
                            kh9Var2.v(true, true, true);
                        } else {
                            kh9Var2.v(true, false, false);
                        }
                        uh9Var.D0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.w = bh9Var;
        this.x = false;
        bh9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, g2i.e(-1, -1, 119));
        kh9 kh9Var = this.d;
        if (kh9Var.e.isEmpty() && !kh9Var.A && kh9Var.B) {
            C0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, g2i.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        xz4 xz4Var = new xz4(this, baseSimpleGlass, this.resourceProvider, this.L);
        this.y = xz4Var;
        this.simpleActionBar.addView(xz4Var.g, g2i.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(pm.M(4.0f), 0, pm.M(15.0f), 0);
        linearLayout.setOrientation(0);
        xg2 xg2Var = new xg2(24, this.resourceProvider, context);
        this.s = xg2Var;
        xg2Var.b(ave.b7, ave.d7, ave.e7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(kh9Var.p(), false);
        xg2Var.setDrawBackgroundAsArc(10);
        xg2Var.setTranslationX(pm.M(4.0f));
        xg2Var.setScaleX(0.8f);
        xg2Var.setScaleY(0.8f);
        linearLayout.addView(xg2Var, g2i.r(26, 26, 16));
        TextView textView = new TextView(context);
        bwe.X(textView, ave.A6, this.resourceProvider);
        os2.q(14.0f, 1, 2131749299, textView, null);
        linearLayout.addView(textView, g2i.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        FrameLayout frameLayout3 = this.r;
        cn0 c = baseSimpleGlass.c.c(frameLayout3, null, false);
        c.q(u3h.m(this.resourceProvider));
        c.r(pm.M(8.0f));
        c.s(pm.M(20.0f));
        frameLayout3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final uh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                uh9 uh9Var = this.b;
                switch (b) {
                    case 0:
                        kh9 kh9Var2 = uh9Var.d;
                        if (!uh9Var.m0() && TextUtils.isEmpty(kh9Var2.c)) {
                            kh9Var2.u = kh9Var2.g();
                            kh9Var2.v = kh9Var2.h();
                            kh9Var2.w = true;
                        } else {
                            kh9Var2.j();
                        }
                        uh9Var.f0();
                        return;
                    default:
                        kh9 kh9Var22 = uh9Var.d;
                        if (kh9Var22.p()) {
                            kh9Var22.v(true, true, true);
                        } else {
                            kh9Var22.v(true, false, false);
                        }
                        uh9Var.D0();
                        return;
                }
            }
        });
        this.r.addView(linearLayout, g2i.c(-1.0f, -2));
        u8i.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, g2i.e(-2, 56, 81));
        if (!kh9Var.g() || (!kh9Var.h() && !kh9Var.f())) {
            this.r.setVisibility(8);
        }
        int i = this.y.a;
        int M = pm.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.y.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.y.i, layoutParams2);
        zl4 zl4Var = new zl4(getParentActivity());
        this.I = zl4Var;
        frameLayout.addView(zl4Var, g2i.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        D0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.L3;
        if (i == i3 && this.P != null && !l0b.v(this.currentAccount, false).H.isEmpty()) {
            Uri uri = this.P;
            this.P = null;
            e0(uri);
        }
        xz4 xz4Var = this.y;
        if (xz4Var != null) {
            if (i == ws7.E3) {
                xz4Var.k();
            } else if (i == i3) {
                D0();
            }
        }
    }

    public final void e0(Uri uri) {
        HashSet r0 = r0(uri.getQueryParameter("collection"));
        if (!r0.isEmpty() && l0b.v(this.currentAccount, false).H.isEmpty()) {
            this.P = uri;
            return;
        }
        kh9 kh9Var = this.d;
        kh9Var.E = true;
        if (!r0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList l0 = l0();
            int size = l0.size();
            int i = 0;
            while (i < size) {
                Object obj = l0.get(i);
                i++;
                fwc fwcVar = (fwc) obj;
                String str = fwcVar.title;
                if (str != null && r0.contains(q0(str))) {
                    arrayList.add(Long.valueOf(fwcVar.id));
                }
            }
            int f = gg7.w1(this.currentAccount).r4.x.f();
            while (arrayList.size() > f) {
                of4.w(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                kh9Var.u(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            kh9Var.x(jh9.d);
        } else if ("price_asc".equals(queryParameter)) {
            kh9Var.x(jh9.b);
        } else if ("price_desc".equals(queryParameter)) {
            kh9Var.x(jh9.c);
        } else if ("number".equals(queryParameter)) {
            kh9Var.x(jh9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            kh9Var.v(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            kh9Var.v(true, true, true);
        }
        HashSet r02 = r0(uri.getQueryParameter("model"));
        HashSet r03 = r0(uri.getQueryParameter("backdrop"));
        HashSet r04 = r0(uri.getQueryParameter("symbol"));
        c27 c27Var = new c27(r02, r03, r04, false, (byte) 11);
        if (!r02.isEmpty() || !r03.isEmpty() || !r04.isEmpty()) {
            this.O = c27Var;
        }
        kh9Var.E = false;
        if (kh9Var.F) {
            kh9Var.s();
        }
    }

    public final void f0() {
        this.O = null;
        xz4 xz4Var = this.y;
        if (xz4Var != null) {
            xz4Var.j();
        }
        kh9 kh9Var = this.d;
        kh9Var.m.clear();
        kh9Var.n.clear();
        kh9Var.o.clear();
        HashSet hashSet = new HashSet(kh9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(kh9Var.c);
        kh9Var.w(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            kh9Var.u(arrayList2);
        } else if (isEmpty) {
            kh9Var.s();
        }
        D0();
    }

    public final ArrayList i0() {
        ArrayList arrayList = new ArrayList();
        ArrayList l0 = l0();
        int size = l0.size();
        int i = 0;
        while (i < size) {
            Object obj = l0.get(i);
            i++;
            fwc fwcVar = (fwc) obj;
            kz4 kz4Var = new kz4();
            kz4Var.a = fwcVar.id;
            kz4Var.b = fwcVar.title;
            kz4Var.d = fwcVar;
            kz4Var.e = roe.b(fwcVar);
            kz4Var.c = (int) fwcVar.availability_resale;
            long j = fwcVar.resell_min_stars;
            double d = -1.0d;
            if (j > 0) {
                double c = wk.h(j, xk.a).e(xk.b).c();
                if (c > 0.0d) {
                    d = c;
                }
            }
            kz4Var.i = d;
            kz4Var.k = fwcVar.is_new;
            arrayList.add(kz4Var);
        }
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().K0) && en2.h(getThemedColor(ave.U6)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(ArrayList arrayList) {
        kh9 kh9Var = this.d;
        ArrayList arrayList2 = kh9Var.e;
        ArrayList arrayList3 = kh9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(w15.i(0, (nxc) obj, false, false, false, true, false));
        }
        CharSequence charSequence = null;
        if (!kh9Var.A && kh9Var.B) {
            if (kh9Var.g > 0 && !arrayList3.isEmpty()) {
                if (this.S == null) {
                    aa6 aa6Var = new aa6(getParentActivity(), null);
                    this.S = aa6Var;
                    bwe.X(aa6Var, ave.u6, this.resourceProvider);
                    bwe.G(this.S, ave.Rc, this.resourceProvider);
                    this.S.setTextSize(1, 14.0f);
                    this.S.setGravity(17);
                    this.S.setPadding(pm.M(48.0f), pm.M(20.0f), pm.M(48.0f), pm.M(20.0f));
                }
                this.S.setText(A0(false));
                arrayList.add(aff.j(-16, this.S));
            }
        } else {
            aff q = aff.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            aff q2 = aff.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            aff q3 = aff.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                aff q4 = aff.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                aff q5 = aff.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                aff q6 = aff.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                aff q7 = aff.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                aff q8 = aff.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                aff q9 = aff.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                aff q10 = aff.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                aff q11 = aff.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                aff q12 = aff.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                aff q13 = aff.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                aff q14 = aff.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                aff q15 = aff.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        }
        bh9 bh9Var = this.w;
        if (bh9Var != null) {
            if (kh9Var.g > 0) {
                charSequence = A0(true);
            }
            bh9Var.setUnlisted(charSequence);
        }
        if (arrayList.isEmpty() && !kh9Var.A) {
            z = true;
        }
        C0(z);
    }

    public final int k0() {
        kh9 kh9Var = this.d;
        int size = kh9Var.i.size();
        int size2 = kh9Var.j.size();
        int hashCode = kh9Var.p.hashCode();
        int hashCode2 = kh9Var.q.hashCode();
        return kh9Var.r.hashCode() + ((hashCode2 + ((hashCode + ((size2 + ((size + (kh9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList l0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = l0b.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            fwc fwcVar = (fwc) obj;
            if (fwcVar instanceof mxc) {
                if (fwcVar.availability_resale <= 0) {
                    if (this.d.b.contains(Long.valueOf(fwcVar.id))) {
                    }
                }
                arrayList.add(fwcVar);
            }
        }
        Collections.sort(arrayList, new eh7((byte) 25));
        return arrayList;
    }

    public final boolean m0() {
        kh9 kh9Var = this.d;
        HashSet hashSet = new HashSet(kh9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        if (hashSet.equals(new HashSet(arrayList)) && kh9Var.m.isEmpty() && kh9Var.n.isEmpty() && kh9Var.o.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean n0() {
        int M0;
        kh9 kh9Var = this.d;
        if (!kh9Var.A && !kh9Var.B && (this.h.getLayoutManager() instanceof l86) && (M0 = ((l86) this.h.getLayoutManager()).M0()) != -1 && M0 >= kh9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void o0(nxc nxcVar, long j, boolean z) {
        if (j == zhf.h(this.currentAccount).e()) {
            this.d.t(nxcVar);
            j41 b0 = j41.b0(this);
            TLRPC.Document b = roe.b(nxcVar);
            String M0 = rf6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(nxcVar.title);
            sb.append(" #");
            c41 O = b0.O(b, M0, rf6.a0(null, null, 2131752831, zo6.m(nxcVar.num, ',', sb)));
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
        ug9 ug9Var = new ug9(bundle, nxcVar, j);
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof sy0) && z) {
                ((sy0) dialog).P0 = true;
            }
            finishFragment();
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                T2.presentFragment(ug9Var, false, z);
            }
        } else {
            presentFragment(ug9Var, true, z);
        }
        yjf yjfVar = this.f;
        if (yjfVar != null) {
            yjfVar.a(Boolean.valueOf(z));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        xz4 xz4Var = this.y;
        if (xz4Var != null && xz4Var.m.hasFocus()) {
            if (z) {
                xz4 xz4Var2 = this.y;
                if (xz4Var2.m.hasFocus()) {
                    pm.x1(xz4Var2.m);
                    xz4Var2.g();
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
        getNotificationCenter().a(this, ws7.E3);
        getNotificationCenter().a(this, ws7.L3);
        l0b.v(this.currentAccount, false).m();
        l0b.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.d.i();
        this.M = null;
        this.O = null;
        this.Q = true;
        getNotificationCenter().n(this, ws7.E3);
        getNotificationCenter().n(this, ws7.L3);
        xz4 xz4Var = this.y;
        if (xz4Var != null) {
            pm.r(xz4Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        poa poaVar = this.simpleActionBar;
        if (poaVar != null && poaVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, pm.m);
        }
        this.J = i2;
        this.K = Math.max(i4, pm.n);
        if (this.h == null) {
            return;
        }
        int M = pm.M(83.0f) + xh0.h(this.J);
        int i6 = -xh0.g(this.J);
        int i7 = -xh0.g(this.K);
        pm.A3(this.h, pm.M(8.67f), i6, pm.M(8.67f), i7);
        this.h.setPadding(0, (pm.M(10.0f) + M) - i6, 0, (pm.M(56.0f) + this.K) - i7);
        FrameLayout frameLayout = this.r;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        bh9 bh9Var = this.w;
        int i8 = this.K;
        if (z) {
            i5 = pm.M(48.0f);
        } else {
            i5 = 0;
        }
        pm.A3(bh9Var, 0, M, 0, i8 + i5);
        pm.A3(this.r, 0, 0, 0, this.K);
        B0();
    }

    public final void p0(HashSet hashSet) {
        kh9 kh9Var = this.d;
        if (hashSet.equals(new HashSet(kh9Var.b))) {
            return;
        }
        this.O = null;
        ArrayList l0 = l0();
        ArrayList arrayList = new ArrayList();
        int size = l0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = l0.get(i2);
            i2++;
            fwc fwcVar = (fwc) obj;
            if (hashSet.contains(Long.valueOf(fwcVar.id))) {
                arrayList.add(Long.valueOf(fwcVar.id));
            }
        }
        if (l0.size() > 1 && arrayList.size() == l0.size()) {
            arrayList.clear();
        }
        int f = gg7.w1(this.currentAccount).r4.x.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                of4.w(1, arrayList);
            }
            j41.b0(this).Q(2131623982, 36, rf6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!kh9Var.b.contains(l)) {
                this.y.x.a(longValue);
            }
        }
        kh9Var.u(arrayList);
        D0();
    }

    public final void s0(aff affVar) {
        Object obj = affVar.H;
        if (obj instanceof nxc) {
            nxc nxcVar = (nxc) obj;
            zxa zxaVar = new zxa(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            zxaVar.r2();
            zxaVar.g2 = this.e;
            zxaVar.Q2 = new sg9(this);
            xz4 xz4Var = this.y;
            if (xz4Var != null) {
                xz4Var.i(xz4Var.m.getText().toString().trim());
            }
            zxaVar.p2(nxcVar.slug, nxcVar, this.d);
            zxaVar.O2 = new sg9(this);
            showDialog(zxaVar);
        }
    }

    public final void u0(int i) {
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
        String M0 = rf6.M0(i2, null);
        if (z) {
            i3 = 2131749605;
        } else {
            i3 = 2131749602;
        }
        String M02 = rf6.M0(i3, null);
        if (z) {
            hashSet = y0();
        } else {
            hashSet = new HashSet(this.d.o);
        }
        nz4 nz4Var = new nz4(parentActivity, i, M0, M02, hashSet, new va(this, z, (byte) 6), this.resourceProvider);
        pv6 pv6Var = new pv6(this, z, nz4Var, (byte) 18);
        pv6Var.run();
        z0(nz4Var, pv6Var);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        nz4 nz4Var = new nz4(getParentActivity(), 0, rf6.M0(2131749612, null), rf6.M0(2131745365, null), new HashSet(this.d.b), new pg9(this, (byte) 2), this.resourceProvider);
        int f = gg7.w1(this.currentAccount).r4.x.f();
        String H = rf6.H(',', "Gift2ResaleCollectionsLimit", f);
        nz4Var.o1 = Math.max(1, f);
        nz4Var.p1 = H;
        nz4Var.C0(i0());
        z0(nz4Var, new qg9(this, nz4Var, (byte) 1));
    }

    public final void w0() {
        kh9 kh9Var = this.d;
        if (kh9Var.n()) {
            os2.v(null, 2131749608, j41.b0(this), 2131624084, 36);
            return;
        }
        ((Long) kh9Var.b.get(0)).getClass();
        nz4 nz4Var = new nz4(getParentActivity(), 1, rf6.M0(2131749314, null), rf6.M0(2131749603, null), new HashSet(kh9Var.m), new pg9(this, (byte) 1), this.resourceProvider);
        qg9 qg9Var = new qg9(this, nz4Var, (byte) 0);
        qg9Var.run();
        z0(nz4Var, qg9Var);
    }

    public final void x0() {
        if (getParentActivity() == null) {
            return;
        }
        xz4 xz4Var = this.y;
        if (xz4Var != null) {
            xz4Var.i(xz4Var.m.getText().toString().trim());
        }
        new ugf(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public final HashSet y0() {
        HashSet hashSet = new HashSet();
        Iterator it = this.d.n.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((Integer) it.next()).intValue()));
        }
        return hashSet;
    }

    public final void z0(nz4 nz4Var, Runnable runnable) {
        uz4 uz4Var;
        this.N = k0();
        e49 e49Var = new e49(nz4Var, runnable, (byte) 24);
        this.M = e49Var;
        xz4 xz4Var = this.y;
        e49 e49Var2 = new e49(this, e49Var, (byte) 25);
        sca scaVar = xz4Var.G;
        xz4Var.G = null;
        final hh4 hh4Var = new hh4(scaVar, e49Var2, (byte) 21);
        nz4Var.T0 = true;
        nz4Var.J0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                hh4 hh4Var2 = hh4Var;
                switch (b) {
                    case 0:
                        hh4Var2.run();
                        return;
                    default:
                        hh4Var2.run();
                        return;
                }
            }
        };
        if (xz4Var.b.showDialog(nz4Var, new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                hh4 hh4Var2 = hh4Var;
                switch (b) {
                    case 0:
                        hh4Var2.run();
                        return;
                    default:
                        hh4Var2.run();
                        return;
                }
            }
        }) == null) {
            if (this.M == e49Var) {
                this.M = null;
            }
        } else if (scaVar != null && (uz4Var = (uz4) scaVar.e) != null) {
            uz4Var.b(true);
        }
    }

    public uh9(long j, String str, long j2, wue wueVar) {
        super(null);
        this.L = new g88(this, (byte) 14);
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = wueVar;
        kh9 kh9Var = new kh9(this.currentAccount, j2, new pg9(this, (byte) 0));
        this.d = kh9Var;
        kh9Var.r(false);
    }
}
