package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;
public final class ln0 extends dic {
    public gb f;
    public final wt h;
    public final tt n;
    public t7 r;
    public t7 s;
    public String w;
    public NumberTextView x;
    public final gb e = new gb(null, this.currentAccount, new bz(this, (byte) 17));
    public final HashSet y = new HashSet();
    public final HashSet E = new HashSet();

    public ln0(wt wtVar, tt ttVar) {
        this.h = wtVar;
        this.n = ttVar;
    }

    public static boolean k0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !op9.t(" ", lowerCase2, lowerCase) && !op9.t(".", lowerCase2, lowerCase)) {
            String L3 = bm.L3(lowerCase);
            String L32 = bm.L3(lowerCase2);
            if (!L3.startsWith(L32) && !L3.contains(" ".concat(L32)) && !L3.contains(".".concat(L32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void Z(ArrayList arrayList, bic bicVar) {
        CharSequence charSequence;
        TLRPC.WebPage webPage;
        String str;
        String str2;
        TLRPC.MessageMedia messageMedia;
        HashSet hashSet = this.E;
        hashSet.clear();
        boolean isEmpty = TextUtils.isEmpty(this.w);
        gb gbVar = this.e;
        if (isEmpty) {
            ArrayList arrayList2 = gbVar.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                pa7 pa7Var = (pa7) obj;
                String a = ib.a(pa7Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = eb.b;
                    sgc L = sgc.L(eb.class);
                    L.A = 3;
                    L.r = false;
                    L.I = pa7Var;
                    L.M(i0(pa7Var));
                    arrayList.add(L);
                }
            }
            charSequence = null;
            if (!gbVar.f) {
                arrayList.add(sgc.q(arrayList.size(), 32));
                arrayList.add(sgc.q(arrayList.size(), 32));
                arrayList.add(sgc.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = gbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                pa7 pa7Var2 = (pa7) obj2;
                String a2 = ib.a(pa7Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String K0 = bm.K0(a2, true);
                    e7d b = ra4.c().b(K0);
                    TLRPC.Message message = pa7Var2.k;
                    if (message != null && (messageMedia = message.media) != null) {
                        webPage = messageMedia.webpage;
                    } else {
                        webPage = null;
                    }
                    if (webPage != null && !TextUtils.isEmpty(webPage.site_name)) {
                        str = webPage.site_name;
                    } else if (b != null && !TextUtils.isEmpty(b.d)) {
                        str = b.d;
                    } else {
                        str = null;
                    }
                    if (webPage != null && !TextUtils.isEmpty(webPage.title)) {
                        str2 = webPage.title;
                    } else {
                        str2 = null;
                    }
                    if (k0(K0, this.w) || k0(str, this.w) || k0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = eb.b;
                        sgc L2 = sgc.L(eb.class);
                        L2.A = 3;
                        L2.r = false;
                        L2.I = pa7Var2;
                        L2.n = str3;
                        L2.M(i0(pa7Var2));
                        arrayList.add(L2);
                    }
                }
            }
            ArrayList arrayList4 = this.f.a;
            int size3 = arrayList4.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList4.get(i5);
                i5++;
                pa7 pa7Var3 = (pa7) obj3;
                String a3 = ib.a(pa7Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = eb.b;
                    sgc L3 = sgc.L(eb.class);
                    L3.A = 3;
                    L3.r = false;
                    L3.I = pa7Var3;
                    L3.n = str4;
                    L3.M(i0(pa7Var3));
                    arrayList.add(L3);
                }
            }
            if (!this.f.f) {
                arrayList.add(sgc.q(arrayList.size(), 32));
                arrayList.add(sgc.q(arrayList.size(), 32));
                arrayList.add(sgc.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(sgc.D(charSequence));
        }
    }

    @Override
    public final CharSequence a0() {
        return kh6.M0(2131742430, null);
    }

    @Override
    public final void b0(sgc sgcVar, View view) {
        if (sgcVar.I(eb.class)) {
            if (this.actionBar.C()) {
                g0(sgcVar, view);
                return;
            }
            finishFragment();
            this.n.a(ib.a((pa7) sgcVar.I));
        }
    }

    @Override
    public final boolean c0(sgc sgcVar, View view) {
        if (sgcVar.I(eb.class)) {
            g0(sgcVar, view);
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i = nwb.d6;
        lxb.h(i, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(nwb.x0(null, i, false));
        this.actionBar.setBackButtonImage(2131231246);
        a aVar2 = this.actionBar;
        int i2 = nwb.G6;
        lxb.l(aVar2, 5, i2, getResourceProvider());
        lxb.l(this.actionBar, 3, nwb.z8, getResourceProvider());
        lxb.l(this.actionBar, 1, i2, getResourceProvider());
        lxb.b(this.actionBar, i2, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 7));
        s6 u = this.actionBar.u(null);
        NumberTextView numberTextView = new NumberTextView(u.getContext());
        this.x = numberTextView;
        numberTextView.setTextSize(18);
        this.x.setTypeface(bm.o());
        this.x.setTextColor(getThemedColor(nwb.y8));
        this.x.setOnTouchListener(new r8((byte) 16));
        u.addView(this.x, k1f.m(1.0f, 0, -1, 65, 0, 0));
        this.s = u.h(2131296500, 2131232234, bm.M(54.0f), kh6.M0(2131754873, null));
        u.h(2131296496, 2131232118, bm.M(54.0f), kh6.M0(2131751556, null));
        t7 b = this.actionBar.x().b(0, 2131232512, getResourceProvider());
        b.N();
        b.I = new kn0(this);
        this.r = b;
        b.setSearchFieldHint(kh6.M0(2131745500, null));
        this.r.setContentDescription(kh6.M0(2131745500, null));
        EditTextBoldCursor searchField = this.r.getSearchField();
        lxb.X(searchField, i2, getResourceProvider());
        lxb.D(searchField, nwb.Hj, getResourceProvider());
        lxb.v(searchField, i2, getResourceProvider());
        this.a.j(new y(this, (byte) 6));
        kbb kbbVar = new kbb(context, null, 1, null);
        kbbVar.d.setText(kh6.M0(2131742410, null));
        kbbVar.e.setVisibility(8);
        kbbVar.e(false, false);
        kbbVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(kbbVar, k1f.c(-1.0f, -1));
        this.a.setEmptyView(kbbVar);
        return this.fragmentView;
    }

    public final void g0(sgc sgcVar, View view) {
        fb fbVar = (fb) view;
        pa7 pa7Var = (pa7) sgcVar.I;
        boolean i0 = i0(pa7Var);
        HashSet hashSet = this.y;
        boolean z = false;
        if (i0) {
            if (pa7Var != null) {
                hashSet.remove(Integer.valueOf(pa7Var.f1()));
            }
            fbVar.setChecked(false);
        } else {
            if (pa7Var != null) {
                hashSet.add(Integer.valueOf(pa7Var.f1()));
            }
            fbVar.setChecked(true);
        }
        this.x.a(hashSet.size(), true);
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.B();
        } else {
            aVar.V(null, null);
        }
        t7 t7Var = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        bm.S3(t7Var, z, true);
    }

    public final void h0() {
        HashSet hashSet = this.y;
        if (hashSet.size() != 1) {
            return;
        }
        long e = njc.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        wt wtVar = this.h;
        if (wtVar != null) {
            wtVar.run();
        }
        bm.g3(new in0(e, intValue, (byte) 0), 80L);
    }

    public final boolean i0(pa7 pa7Var) {
        if (pa7Var != null) {
            if (this.y.contains(Integer.valueOf(pa7Var.f1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (bm.B(getThemedColor(nwb.d6)) > 0.721f) {
            return true;
        }
        return false;
    }

    public final void j0(HashSet hashSet) {
        xi7.s1(this.currentAccount).X(new ArrayList(hashSet), null, null, njc.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        gb gbVar = this.f;
        if (gbVar != null) {
            gbVar.b(new ArrayList(hashSet));
        }
        this.y.clear();
        this.actionBar.B();
        this.a.h3.O(true);
    }

    @Override
    public final boolean onFragmentCreate() {
        this.e.a();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.e.c();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.setActionModeColor(nwb.x0(null, nwb.d6, false));
            }
            NumberTextView numberTextView = this.x;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(nwb.y8));
            }
            t7 t7Var = this.r;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(nwb.G6));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
