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
public class ol9 extends e implements uv7 {
    public static final ArrayList V = new ArrayList();
    public float H;
    public lo4 I;
    public int J;
    public int K;
    public final p77 L;
    public e89 M;
    public int N;
    public fpc O;
    public long P;
    public wa7 Q;
    public Uri R;
    public boolean S;
    public boolean T;
    public kd6 U;
    public final long a;
    public final long b;
    public final String c;
    public final dl9 d;
    public boolean e;
    public d8f f;
    public xa h;
    public View n;
    public FrameLayout r;
    public ji2 s;
    public vk9 w;
    public boolean x;
    public m25 y;

    public ol9(int i, long j) {
        super(null);
        this.L = new p77(this, (byte) 17);
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        dl9 dl9Var = new dl9(this.currentAccount, 0L, new jk9(this, (byte) 0));
        this.d = dl9Var;
        dl9Var.b.clear();
        dl9Var.p();
        dl9Var.q(false);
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
            boolean p = d28.p(tL_starGiftUnique);
            ArrayList arrayList = V;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                WeakReference weakReference = (WeakReference) obj;
                dl9 dl9Var = (dl9) weakReference.get();
                if (dl9Var == null) {
                    arrayList.remove(weakReference);
                } else {
                    ArrayList arrayList3 = dl9Var.e;
                    if (dl9Var.a == i && (dl9Var.b.isEmpty() || dl9Var.k(tL_starGiftUnique.gift_id))) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList3.size()) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                                if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                    i3++;
                                } else if (d28.p(tL_starGiftUnique2)) {
                                    if (!p) {
                                        dl9Var.s(tL_starGiftUnique2);
                                    } else {
                                        arrayList3.set(i3, tL_starGiftUnique);
                                        d8f d8fVar = dl9Var.d;
                                        if (d8fVar != null) {
                                            d8fVar.a(Boolean.FALSE);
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
        dl9 dl9Var = this.d;
        if (!dl9Var.m.isEmpty()) {
            ArrayList arrayList = dl9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                rpc rpcVar = (rpc) obj;
                if (!dl9Var.m.contains(Integer.valueOf(rpcVar.backdrop_id))) {
                    hashSet.add(Long.valueOf(rpcVar.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet B0() {
        HashSet hashSet = new HashSet();
        dl9 dl9Var = this.d;
        if (!dl9Var.l.isEmpty()) {
            ArrayList arrayList = dl9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tpc tpcVar = (tpc) obj;
                TLRPC.Document document = tpcVar.document;
                if (document != null && !dl9Var.l.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(tpcVar.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet C0() {
        HashSet hashSet = new HashSet();
        dl9 dl9Var = this.d;
        if (!dl9Var.n.isEmpty()) {
            ArrayList arrayList = dl9Var.j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xpc xpcVar = (xpc) obj;
                TLRPC.Document document = xpcVar.document;
                if (document != null && !dl9Var.n.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(xpcVar.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void D0(b25 b25Var, Runnable runnable) {
        j25 j25Var;
        this.N = m0();
        e89 e89Var = new e89(b25Var, runnable, (byte) 19);
        this.M = e89Var;
        m25 m25Var = this.y;
        e89 e89Var2 = new e89(this, e89Var, (byte) 20);
        fha fhaVar = m25Var.G;
        m25Var.G = null;
        final mj4 mj4Var = new mj4(fhaVar, e89Var2, (byte) 21);
        b25Var.T0 = true;
        b25Var.J0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                mj4 mj4Var2 = mj4Var;
                switch (b) {
                    case 0:
                        mj4Var2.run();
                        return;
                    default:
                        mj4Var2.run();
                        return;
                }
            }
        };
        if (m25Var.b.showDialog(b25Var, new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                mj4 mj4Var2 = mj4Var;
                switch (b) {
                    case 0:
                        mj4Var2.run();
                        return;
                    default:
                        mj4Var2.run();
                        return;
                }
            }
        }) == null) {
            if (this.M == e89Var) {
                this.M = null;
            }
        } else if (fhaVar != null && (j25Var = (j25) fhaVar.e) != null) {
            j25Var.b(true);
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
        return TextUtils.concat(ki6.H(',', str, i), " ", nm.I2(nm.m2(ki6.M0(2131749252, null), new qy8(this, (byte) 26)), true));
    }

    public final void F0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ol9.F0():void");
    }

    public final void G0(boolean z) {
        float f;
        float f2;
        vk9 vk9Var = this.w;
        if (vk9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        vk9Var.setVisibility(0);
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
        scaleX.scaleY(f3).setInterpolator(h63.h).setDuration(320L).setListener(new kw8(this, (byte) 11)).start();
    }

    public final void H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ol9.H0():void");
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 10));
        this.simpleActionBar.setTitle(ki6.M0(2131742485, null));
        o5b.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        cke.h(aje.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        di0 baseSimpleGlass = getBaseSimpleGlass();
        xa xaVar = new xa(this, this, new xq8(this, (byte) 10), new mk9(this), new q78(this, (byte) 28), (byte) 4);
        this.h = xaVar;
        xaVar.j3.r = false;
        xaVar.setSpanCount(3);
        this.h.i(new tj3((byte) 11));
        this.h.l(new rc7(this, (byte) 16));
        frameLayout.addView(this.h, nqh.e(-1, -1, 119));
        vk9 vk9Var = new vk9(context, new View.OnClickListener(this) {
            public final ol9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ol9 ol9Var = this.b;
                switch (b) {
                    case 0:
                        dl9 dl9Var = ol9Var.d;
                        if (!ol9Var.o0() && TextUtils.isEmpty(dl9Var.c)) {
                            dl9Var.t = dl9Var.g();
                            dl9Var.u = dl9Var.h();
                            dl9Var.v = true;
                        } else {
                            dl9Var.j();
                        }
                        ol9Var.j0();
                        return;
                    default:
                        dl9 dl9Var2 = ol9Var.d;
                        if (dl9Var2.o()) {
                            dl9Var2.u(true, true, true);
                        } else {
                            dl9Var2.u(true, false, false);
                        }
                        ol9Var.H0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.w = vk9Var;
        this.x = false;
        vk9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, nqh.e(-1, -1, 119));
        dl9 dl9Var = this.d;
        if (dl9Var.e.isEmpty() && !dl9Var.z && dl9Var.A) {
            G0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, nqh.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        m25 m25Var = new m25(this, baseSimpleGlass, this.resourceProvider, this.L);
        this.y = m25Var;
        this.simpleActionBar.addView(m25Var.g, nqh.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(nm.M(4.0f), 0, nm.M(15.0f), 0);
        linearLayout.setOrientation(0);
        ji2 ji2Var = new ji2(24, this.resourceProvider, context);
        this.s = ji2Var;
        ji2Var.b(aje.b7, aje.d7, aje.e7);
        ji2Var.setDrawUnchecked(true);
        ji2Var.a(dl9Var.o(), false);
        ji2Var.setDrawBackgroundAsArc(10);
        ji2Var.setTranslationX(nm.M(4.0f));
        ji2Var.setScaleX(0.8f);
        ji2Var.setScaleY(0.8f);
        linearLayout.addView(ji2Var, nqh.r(26, 26, 16));
        TextView textView = new TextView(context);
        cke.X(textView, aje.A6, this.resourceProvider);
        du2.q(14.0f, 1, 2131749299, textView, null);
        linearLayout.addView(textView, nqh.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        FrameLayout frameLayout3 = this.r;
        in0 c = baseSimpleGlass.c.c(frameLayout3, null, false);
        c.q(ksg.m(this.resourceProvider));
        c.r(nm.M(8.0f));
        c.s(nm.M(20.0f));
        frameLayout3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final ol9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                ol9 ol9Var = this.b;
                switch (b) {
                    case 0:
                        dl9 dl9Var2 = ol9Var.d;
                        if (!ol9Var.o0() && TextUtils.isEmpty(dl9Var2.c)) {
                            dl9Var2.t = dl9Var2.g();
                            dl9Var2.u = dl9Var2.h();
                            dl9Var2.v = true;
                        } else {
                            dl9Var2.j();
                        }
                        ol9Var.j0();
                        return;
                    default:
                        dl9 dl9Var22 = ol9Var.d;
                        if (dl9Var22.o()) {
                            dl9Var22.u(true, true, true);
                        } else {
                            dl9Var22.u(true, false, false);
                        }
                        ol9Var.H0();
                        return;
                }
            }
        });
        this.r.addView(linearLayout, nqh.c(-1.0f, -2));
        cxh.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, nqh.e(-2, 56, 81));
        if (!dl9Var.g() || (!dl9Var.h() && !dl9Var.f())) {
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
        lo4 lo4Var = new lo4(getParentActivity());
        this.I = lo4Var;
        frameLayout.addView(lo4Var, nqh.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        H0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.L3;
        if (i == i3 && this.R != null && !o5b.v(this.currentAccount, false).H.isEmpty()) {
            Uri uri = this.R;
            this.R = null;
            h0(uri);
        }
        m25 m25Var = this.y;
        if (m25Var != null) {
            if (i == yv7.E3) {
                m25Var.k();
            } else if (i == i3) {
                H0();
            }
        }
    }

    public final void h0(Uri uri) {
        HashSet t0 = t0(uri.getQueryParameter("collection"));
        if (!t0.isEmpty() && o5b.v(this.currentAccount, false).H.isEmpty()) {
            this.R = uri;
            return;
        }
        dl9 dl9Var = this.d;
        dl9Var.D = true;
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
            int f = gj7.w1(this.currentAccount).r4.x.f();
            while (arrayList.size() > f) {
                rh4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                dl9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            dl9Var.w(cl9.d);
        } else if ("price_asc".equals(queryParameter)) {
            dl9Var.w(cl9.b);
        } else if ("price_desc".equals(queryParameter)) {
            dl9Var.w(cl9.c);
        } else if ("number".equals(queryParameter)) {
            dl9Var.w(cl9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            dl9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            dl9Var.u(true, true, true);
        }
        HashSet t02 = t0(uri.getQueryParameter("model"));
        HashSet t03 = t0(uri.getQueryParameter("backdrop"));
        HashSet t04 = t0(uri.getQueryParameter("symbol"));
        wa7 wa7Var = new wa7(t02, t03, t04, (byte) 8);
        if (!t02.isEmpty() || !t03.isEmpty() || !t04.isEmpty()) {
            this.Q = wa7Var;
        }
        dl9Var.D = false;
        if (dl9Var.E) {
            dl9Var.r();
        }
    }

    public final boolean i0(fpc fpcVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = fpcVar instanceof tpc;
        dl9 dl9Var = this.d;
        int i = 0;
        if (z6) {
            TLRPC.Document document = ((tpc) fpcVar).document;
            if (document != null) {
                ArrayList arrayList = dl9Var.h;
                int size = arrayList.size();
                z4 = false;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    TLRPC.Document document2 = ((tpc) obj).document;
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
            ArrayList arrayList2 = dl9Var.h;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((tpc) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        dl9Var.l.add(Long.valueOf(j));
                    }
                }
            }
        } else if (fpcVar instanceof rpc) {
            int i3 = ((rpc) fpcVar).backdrop_id;
            ArrayList arrayList3 = dl9Var.i;
            int size3 = arrayList3.size();
            boolean z7 = false;
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                if (((rpc) obj3).backdrop_id == i3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z7 |= z3;
            }
            if (!z7) {
                return false;
            }
            ArrayList arrayList4 = dl9Var.i;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((rpc) obj4).backdrop_id;
                if (i5 != i3) {
                    dl9Var.m.add(Integer.valueOf(i5));
                }
            }
        } else if (!(fpcVar instanceof xpc)) {
            return false;
        } else {
            TLRPC.Document document4 = ((xpc) fpcVar).document;
            if (document4 != null) {
                ArrayList arrayList5 = dl9Var.j;
                int size5 = arrayList5.size();
                z = false;
                int i6 = 0;
                while (i6 < size5) {
                    Object obj5 = arrayList5.get(i6);
                    i6++;
                    TLRPC.Document document5 = ((xpc) obj5).document;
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
            ArrayList arrayList6 = dl9Var.j;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((xpc) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        dl9Var.n.add(Long.valueOf(j2));
                    }
                }
            }
        }
        dl9Var.r();
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().K0) && ro2.h(getThemedColor(aje.U6)) > 0.699999988079071d) {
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
        m25 m25Var = this.y;
        if (m25Var != null) {
            m25Var.j();
        }
        dl9 dl9Var = this.d;
        dl9Var.l.clear();
        dl9Var.m.clear();
        dl9Var.n.clear();
        HashSet hashSet = new HashSet(dl9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(dl9Var.c);
        dl9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            dl9Var.t(arrayList2);
        } else if (isEmpty) {
            dl9Var.r();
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
            y15 y15Var = new y15();
            y15Var.a = starGift.id;
            y15Var.b = starGift.title;
            y15Var.d = starGift;
            y15Var.e = starGift.getDocument();
            y15Var.c = (int) starGift.availability_resale;
            long j = starGift.resell_min_stars;
            double d = -1.0d;
            if (j > 0) {
                double c = uk.h(j, vk.a).e(vk.b).c();
                if (c > 0.0d) {
                    d = c;
                }
            }
            y15Var.i = d;
            y15Var.k = starGift.is_new;
            arrayList.add(y15Var);
        }
        return arrayList;
    }

    public final void l0(ArrayList arrayList) {
        dl9 dl9Var = this.d;
        ArrayList arrayList2 = dl9Var.e;
        ArrayList arrayList3 = dl9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(o45.i(0, (TL_stars.TL_starGiftUnique) obj, false, false, false, true, false));
        }
        CharSequence charSequence = null;
        if (!dl9Var.z && dl9Var.A) {
            if (dl9Var.g > 0 && !arrayList3.isEmpty()) {
                if (this.U == null) {
                    kd6 kd6Var = new kd6(getParentActivity(), null);
                    this.U = kd6Var;
                    cke.X(kd6Var, aje.u6, this.resourceProvider);
                    cke.G(this.U, aje.Rc, this.resourceProvider);
                    this.U.setTextSize(1, 14.0f);
                    this.U.setGravity(17);
                    this.U.setPadding(nm.M(48.0f), nm.M(20.0f), nm.M(48.0f), nm.M(20.0f));
                }
                this.U.setText(E0(false));
                arrayList.add(d3f.j(-16, this.U));
            }
        } else {
            d3f q = d3f.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            d3f q2 = d3f.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            d3f q3 = d3f.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                d3f q4 = d3f.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                d3f q5 = d3f.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                d3f q6 = d3f.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                d3f q7 = d3f.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                d3f q8 = d3f.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                d3f q9 = d3f.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                d3f q10 = d3f.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                d3f q11 = d3f.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                d3f q12 = d3f.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                d3f q13 = d3f.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                d3f q14 = d3f.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                d3f q15 = d3f.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        }
        vk9 vk9Var = this.w;
        if (vk9Var != null) {
            if (dl9Var.g > 0) {
                charSequence = E0(true);
            }
            vk9Var.setUnlisted(charSequence);
        }
        if (arrayList.isEmpty() && !dl9Var.z) {
            z = true;
        }
        G0(z);
    }

    public final int m0() {
        dl9 dl9Var = this.d;
        int size = dl9Var.i.size();
        int size2 = dl9Var.j.size();
        int hashCode = dl9Var.o.hashCode();
        int hashCode2 = dl9Var.p.hashCode();
        return dl9Var.q.hashCode() + ((hashCode2 + ((hashCode + ((size2 + ((size + (dl9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList n0() {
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
        Collections.sort(arrayList, new yk7((byte) 22));
        return arrayList;
    }

    public final boolean o0() {
        dl9 dl9Var = this.d;
        HashSet hashSet = new HashSet(dl9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        if (hashSet.equals(new HashSet(arrayList)) && dl9Var.l.isEmpty() && dl9Var.m.isEmpty() && dl9Var.n.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        m25 m25Var = this.y;
        if (m25Var != null && m25Var.m.hasFocus()) {
            if (z) {
                m25 m25Var2 = this.y;
                if (m25Var2.m.hasFocus()) {
                    nm.x1(m25Var2.m);
                    m25Var2.g();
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
        getNotificationCenter().a(this, yv7.E3);
        getNotificationCenter().a(this, yv7.L3);
        o5b.v(this.currentAccount, false).m();
        o5b.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.d.i();
        this.M = null;
        this.O = null;
        this.Q = null;
        this.S = true;
        getNotificationCenter().n(this, yv7.E3);
        getNotificationCenter().n(this, yv7.L3);
        m25 m25Var = this.y;
        if (m25Var != null) {
            nm.r(m25Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null && mtaVar.getOccupyStatusBar()) {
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
        vk9 vk9Var = this.w;
        int i8 = this.K;
        if (z) {
            i5 = nm.M(48.0f);
        } else {
            i5 = 0;
        }
        nm.A3(vk9Var, 0, M, 0, i8 + i5);
        nm.A3(this.r, 0, 0, 0, this.K);
        F0();
    }

    public final boolean p0() {
        int M0;
        dl9 dl9Var = this.d;
        if (!dl9Var.z && !dl9Var.A && (this.h.getLayoutManager() instanceof tb6) && (M0 = ((tb6) this.h.getLayoutManager()).M0()) != -1 && M0 >= dl9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void q0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == b6f.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            u41 b0 = u41.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = ki6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            n41 O = b0.O(document, M0, ki6.a0(null, null, 2131752831, ss6.m(tL_starGiftUnique.num, ',', sb)));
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
        ok9 ok9Var = new ok9(bundle, tL_starGiftUnique, j);
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof dz0) && z) {
                ((dz0) dialog).P0 = true;
            }
            finishFragment();
            e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(ok9Var, false, z);
            }
        } else {
            presentFragment(ok9Var, true, z);
        }
        d8f d8fVar = this.f;
        if (d8fVar != null) {
            d8fVar.a(Boolean.valueOf(z));
        }
    }

    public final void r0(HashSet hashSet) {
        dl9 dl9Var = this.d;
        if (hashSet.equals(new HashSet(dl9Var.b))) {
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
        int f = gj7.w1(this.currentAccount).r4.x.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                rh4.v(1, arrayList);
            }
            u41.b0(this).Q(2131623982, 36, ki6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!dl9Var.b.contains(l)) {
                this.y.x.a(longValue);
            }
        }
        dl9Var.t(arrayList);
        H0();
    }

    public final void u0(d3f d3fVar) {
        Object obj = d3fVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            c3b c3bVar = new c3b(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            c3bVar.q2();
            c3bVar.g2 = this.e;
            c3bVar.Q2 = new mk9(this);
            m25 m25Var = this.y;
            if (m25Var != null) {
                m25Var.i(m25Var.m.getText().toString().trim());
            }
            c3bVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            c3bVar.O2 = new mk9(this);
            showDialog(c3bVar);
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
        String M0 = ki6.M0(i2, null);
        if (z) {
            i3 = 2131749605;
        } else {
            i3 = 2131749602;
        }
        String M02 = ki6.M0(i3, null);
        if (z) {
            C0 = A0();
        } else {
            C0 = C0();
        }
        b25 b25Var = new b25(parentActivity, i, M0, M02, C0, new ta(this, z, (byte) 6), this.resourceProvider);
        dy6 dy6Var = new dy6(this, z, b25Var, (byte) 18);
        dy6Var.run();
        D0(b25Var, dy6Var);
    }

    public final void x0() {
        b25 b25Var = new b25(getParentActivity(), 0, ki6.M0(2131749612, null), ki6.M0(2131745398, null), new HashSet(this.d.b), new jk9(this, (byte) 2), this.resourceProvider);
        int f = gj7.w1(this.currentAccount).r4.x.f();
        String H = ki6.H(',', "Gift2ResaleCollectionsLimit", f);
        b25Var.o1 = Math.max(1, f);
        b25Var.p1 = H;
        b25Var.D0(k0());
        D0(b25Var, new kk9(this, b25Var, (byte) 1));
    }

    public final void y0() {
        dl9 dl9Var = this.d;
        if (dl9Var.m()) {
            du2.v(null, 2131749608, u41.b0(this), 2131624084, 36);
            return;
        }
        ((Long) dl9Var.b.get(0)).getClass();
        b25 b25Var = new b25(getParentActivity(), 1, ki6.M0(2131749314, null), ki6.M0(2131749603, null), B0(), new jk9(this, (byte) 1), this.resourceProvider);
        kk9 kk9Var = new kk9(this, b25Var, (byte) 0);
        kk9Var.run();
        D0(b25Var, kk9Var);
    }

    public final void z0() {
        if (getParentActivity() == null) {
            return;
        }
        m25 m25Var = this.y;
        if (m25Var != null) {
            m25Var.i(m25Var.m.getText().toString().trim());
        }
        new a5f(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public ol9(long j, String str, long j2, wie wieVar) {
        super(null);
        this.L = new p77(this, (byte) 17);
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = wieVar;
        dl9 dl9Var = new dl9(this.currentAccount, j2, new jk9(this, (byte) 0));
        this.d = dl9Var;
        dl9Var.q(false);
    }
}
