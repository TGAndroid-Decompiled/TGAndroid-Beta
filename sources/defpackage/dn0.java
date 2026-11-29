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
public final class dn0 extends pcc {
    public db f;
    public final yt h;
    public final vt n;
    public r7 r;
    public r7 s;
    public String w;
    public NumberTextView x;
    public final db e = new db(null, this.currentAccount, new f00(this, (byte) 15));
    public final HashSet y = new HashSet();
    public final HashSet E = new HashSet();

    public dn0(yt ytVar, vt vtVar) {
        this.h = ytVar;
        this.n = vtVar;
    }

    public static boolean k0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !mk9.t(" ", lowerCase2, lowerCase) && !mk9.t(".", lowerCase2, lowerCase)) {
            String I3 = hm.I3(lowerCase);
            String I32 = hm.I3(lowerCase2);
            if (!I3.startsWith(I32) && !I3.contains(" ".concat(I32)) && !I3.contains(".".concat(I32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void Z(ArrayList arrayList, ncc nccVar) {
        CharSequence charSequence;
        TLRPC.WebPage webPage;
        String str;
        String str2;
        TLRPC.MessageMedia messageMedia;
        HashSet hashSet = this.E;
        hashSet.clear();
        boolean isEmpty = TextUtils.isEmpty(this.w);
        db dbVar = this.e;
        if (isEmpty) {
            ArrayList arrayList2 = dbVar.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                s67 s67Var = (s67) obj;
                String a = fb.a(s67Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = bb.b;
                    ebc K = ebc.K(bb.class);
                    K.A = 3;
                    K.r = false;
                    K.I = s67Var;
                    K.L(i0(s67Var));
                    arrayList.add(K);
                }
            }
            charSequence = null;
            if (!dbVar.f) {
                arrayList.add(ebc.q(arrayList.size(), 32));
                arrayList.add(ebc.q(arrayList.size(), 32));
                arrayList.add(ebc.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = dbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                s67 s67Var2 = (s67) obj2;
                String a2 = fb.a(s67Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String J0 = hm.J0(a2, true);
                    e1d b = m94.c().b(J0);
                    TLRPC.Message message = s67Var2.k;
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
                    if (k0(J0, this.w) || k0(str, this.w) || k0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = bb.b;
                        ebc K2 = ebc.K(bb.class);
                        K2.A = 3;
                        K2.r = false;
                        K2.I = s67Var2;
                        K2.n = str3;
                        K2.L(i0(s67Var2));
                        arrayList.add(K2);
                    }
                }
            }
            ArrayList arrayList4 = this.f.a;
            int size3 = arrayList4.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList4.get(i5);
                i5++;
                s67 s67Var3 = (s67) obj3;
                String a3 = fb.a(s67Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = bb.b;
                    ebc K3 = ebc.K(bb.class);
                    K3.A = 3;
                    K3.r = false;
                    K3.I = s67Var3;
                    K3.n = str4;
                    K3.L(i0(s67Var3));
                    arrayList.add(K3);
                }
            }
            if (!this.f.f) {
                arrayList.add(ebc.q(arrayList.size(), 32));
                arrayList.add(ebc.q(arrayList.size(), 32));
                arrayList.add(ebc.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(ebc.C(charSequence));
        }
    }

    @Override
    public final CharSequence a0() {
        return nd6.M0(2131742538, null);
    }

    @Override
    public final void b0(ebc ebcVar, View view) {
        if (ebcVar.H(bb.class)) {
            if (this.actionBar.z()) {
                g0(ebcVar, view);
                return;
            }
            finishFragment();
            this.n.a(fb.a((s67) ebcVar.I));
        }
    }

    @Override
    public final boolean c0(ebc ebcVar, View view) {
        if (ebcVar.H(bb.class)) {
            g0(ebcVar, view);
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i = brb.d6;
        asb.h(i, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(brb.w0(null, i, false));
        this.actionBar.setBackButtonImage(2131231244);
        a aVar2 = this.actionBar;
        int i2 = brb.G6;
        asb.l(aVar2, 5, i2, getResourceProvider());
        asb.l(this.actionBar, 3, brb.z8, getResourceProvider());
        asb.l(this.actionBar, 1, i2, getResourceProvider());
        asb.b(this.actionBar, i2, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 7));
        r6 r = this.actionBar.r(null);
        NumberTextView numberTextView = new NumberTextView(r.getContext());
        this.x = numberTextView;
        numberTextView.setTextSize(18);
        this.x.setTypeface(hm.o());
        this.x.setTextColor(getThemedColor(brb.y8));
        this.x.setOnTouchListener(new p8((byte) 16));
        r.addView(this.x, dve.m(1.0f, 0, -1, 65, 0, 0));
        this.s = r.h(2131296500, 2131232230, hm.L(54.0f), nd6.M0(2131754873, null));
        r.h(2131296496, 2131232114, hm.L(54.0f), nd6.M0(2131751531, null));
        r7 b = this.actionBar.u().b(0, 2131232503, getResourceProvider());
        b.N();
        b.I = new cn0(this);
        this.r = b;
        b.setSearchFieldHint(nd6.M0(2131745532, null));
        this.r.setContentDescription(nd6.M0(2131745532, null));
        EditTextBoldCursor searchField = this.r.getSearchField();
        asb.X(searchField, i2, getResourceProvider());
        asb.D(searchField, brb.Jj, getResourceProvider());
        asb.v(searchField, i2, getResourceProvider());
        this.a.j(new y(this, (byte) 7));
        v5b v5bVar = new v5b(context, null, 1, null);
        v5bVar.d.setText(nd6.M0(2131742518, null));
        v5bVar.e.setVisibility(8);
        v5bVar.e(false, false);
        v5bVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(v5bVar, dve.c(-1.0f, -1));
        this.a.setEmptyView(v5bVar);
        return this.fragmentView;
    }

    public final void g0(ebc ebcVar, View view) {
        cb cbVar = (cb) view;
        s67 s67Var = (s67) ebcVar.I;
        boolean i0 = i0(s67Var);
        HashSet hashSet = this.y;
        boolean z = false;
        if (i0) {
            if (s67Var != null) {
                hashSet.remove(Integer.valueOf(s67Var.e1()));
            }
            cbVar.setChecked(false);
        } else {
            if (s67Var != null) {
                hashSet.add(Integer.valueOf(s67Var.e1()));
            }
            cbVar.setChecked(true);
        }
        this.x.a(hashSet.size(), true);
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.y();
        } else {
            aVar.S(null, null);
        }
        r7 r7Var = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        hm.P3(r7Var, z, true);
    }

    public final void h0() {
        HashSet hashSet = this.y;
        if (hashSet.size() != 1) {
            return;
        }
        long e = aec.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        yt ytVar = this.h;
        if (ytVar != null) {
            ytVar.run();
        }
        hm.d3(new an0(e, intValue, (byte) 0), 80L);
    }

    public final boolean i0(s67 s67Var) {
        if (s67Var != null) {
            if (this.y.contains(Integer.valueOf(s67Var.e1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hm.B(getThemedColor(brb.d6)) > 0.721f) {
            return true;
        }
        return false;
    }

    public final void j0(HashSet hashSet) {
        ye7.t1(this.currentAccount).X(new ArrayList(hashSet), null, null, aec.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        db dbVar = this.f;
        if (dbVar != null) {
            dbVar.b(new ArrayList(hashSet));
        }
        this.y.clear();
        this.actionBar.y();
        this.a.g3.O(true);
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
                aVar.setActionModeColor(brb.w0(null, brb.d6, false));
            }
            NumberTextView numberTextView = this.x;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(brb.y8));
            }
            r7 r7Var = this.r;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(brb.G6));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
