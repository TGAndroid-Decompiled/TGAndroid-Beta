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
public final class an0 extends nfc {
    public db f;
    public final kt h;
    public final gt n;
    public r7 r;
    public r7 s;
    public String w;
    public NumberTextView x;
    public final db e = new db(null, this.currentAccount, new e00(this, (byte) 15));
    public final HashSet y = new HashSet();
    public final HashSet E = new HashSet();

    public an0(kt ktVar, gt gtVar) {
        this.h = ktVar;
        this.n = gtVar;
    }

    public static boolean k0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !dn9.t(" ", lowerCase2, lowerCase) && !dn9.t(".", lowerCase2, lowerCase)) {
            String J3 = ol.J3(lowerCase);
            String J32 = ol.J3(lowerCase2);
            if (!J3.startsWith(J32) && !J3.contains(" ".concat(J32)) && !J3.contains(".".concat(J32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void Z(ArrayList arrayList, lfc lfcVar) {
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
                t87 t87Var = (t87) obj;
                String a = fb.a(t87Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = bb.b;
                    cec L = cec.L(bb.class);
                    L.A = 3;
                    L.r = false;
                    L.I = t87Var;
                    L.M(i0(t87Var));
                    arrayList.add(L);
                }
            }
            charSequence = null;
            if (!dbVar.f) {
                arrayList.add(cec.q(arrayList.size(), 32));
                arrayList.add(cec.q(arrayList.size(), 32));
                arrayList.add(cec.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = dbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                t87 t87Var2 = (t87) obj2;
                String a2 = fb.a(t87Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String K0 = ol.K0(a2, true);
                    o4d b = ka4.c().b(K0);
                    TLRPC.Message message = t87Var2.k;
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
                        int i4 = bb.b;
                        cec L2 = cec.L(bb.class);
                        L2.A = 3;
                        L2.r = false;
                        L2.I = t87Var2;
                        L2.n = str3;
                        L2.M(i0(t87Var2));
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
                t87 t87Var3 = (t87) obj3;
                String a3 = fb.a(t87Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = bb.b;
                    cec L3 = cec.L(bb.class);
                    L3.A = 3;
                    L3.r = false;
                    L3.I = t87Var3;
                    L3.n = str4;
                    L3.M(i0(t87Var3));
                    arrayList.add(L3);
                }
            }
            if (!this.f.f) {
                arrayList.add(cec.q(arrayList.size(), 32));
                arrayList.add(cec.q(arrayList.size(), 32));
                arrayList.add(cec.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(cec.D(charSequence));
        }
    }

    @Override
    public final void b0(cec cecVar, View view) {
        if (cecVar.I(bb.class)) {
            if (this.actionBar.B()) {
                g0(cecVar, view);
                return;
            }
            finishFragment();
            this.n.a(fb.a((t87) cecVar.I));
        }
    }

    @Override
    public final boolean c0(cec cecVar, View view) {
        if (cecVar.I(bb.class)) {
            g0(cecVar, view);
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i = xtb.d6;
        vub.h(i, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(xtb.w0(null, i, false));
        this.actionBar.setBackButtonImage(2131231246);
        a aVar2 = this.actionBar;
        int i2 = xtb.G6;
        vub.l(aVar2, 5, i2, getResourceProvider());
        vub.l(this.actionBar, 3, xtb.z8, getResourceProvider());
        vub.l(this.actionBar, 1, i2, getResourceProvider());
        vub.b(this.actionBar, i2, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 7));
        r6 t = this.actionBar.t(null);
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.x = numberTextView;
        numberTextView.setTextSize(18);
        this.x.setTypeface(ol.o());
        this.x.setTextColor(getThemedColor(xtb.y8));
        this.x.setOnTouchListener(new p8((byte) 16));
        t.addView(this.x, tye.m(1.0f, 0, -1, 65, 0, 0));
        this.s = t.h(2131296500, 2131232232, ol.M(54.0f), pf6.M0(2131754873, null));
        t.h(2131296496, 2131232116, ol.M(54.0f), pf6.M0(2131751555, null));
        r7 b = this.actionBar.w().b(0, 2131232506, getResourceProvider());
        b.N();
        b.I = new zm0(this);
        this.r = b;
        b.setSearchFieldHint(pf6.M0(2131745551, null));
        this.r.setContentDescription(pf6.M0(2131745551, null));
        EditTextBoldCursor searchField = this.r.getSearchField();
        vub.X(searchField, i2, getResourceProvider());
        vub.D(searchField, xtb.Jj, getResourceProvider());
        vub.v(searchField, i2, getResourceProvider());
        this.a.j(new y(this, (byte) 6));
        t8b t8bVar = new t8b(context, null, 1, null);
        t8bVar.d.setText(pf6.M0(2131742463, null));
        t8bVar.e.setVisibility(8);
        t8bVar.e(false, false);
        t8bVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(t8bVar, tye.c(-1.0f, -1));
        this.a.setEmptyView(t8bVar);
        return this.fragmentView;
    }

    public final void g0(cec cecVar, View view) {
        cb cbVar = (cb) view;
        t87 t87Var = (t87) cecVar.I;
        boolean i0 = i0(t87Var);
        HashSet hashSet = this.y;
        boolean z = false;
        if (i0) {
            if (t87Var != null) {
                hashSet.remove(Integer.valueOf(t87Var.e1()));
            }
            cbVar.setChecked(false);
        } else {
            if (t87Var != null) {
                hashSet.add(Integer.valueOf(t87Var.e1()));
            }
            cbVar.setChecked(true);
        }
        this.x.a(hashSet.size(), true);
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.A();
        } else {
            aVar.V(null, null);
        }
        r7 r7Var = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        ol.Q3(r7Var, z, true);
    }

    public final void h0() {
        HashSet hashSet = this.y;
        if (hashSet.size() != 1) {
            return;
        }
        long e = ygc.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        kt ktVar = this.h;
        if (ktVar != null) {
            ktVar.run();
        }
        ol.e3(new xm0(e, intValue, (byte) 0), 80L);
    }

    public final boolean i0(t87 t87Var) {
        if (t87Var != null) {
            if (this.y.contains(Integer.valueOf(t87Var.e1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (ol.B(getThemedColor(xtb.d6)) > 0.721f) {
            return true;
        }
        return false;
    }

    public final void j0(HashSet hashSet) {
        zg7.s1(this.currentAccount).X(new ArrayList(hashSet), null, null, ygc.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        db dbVar = this.f;
        if (dbVar != null) {
            dbVar.b(new ArrayList(hashSet));
        }
        this.y.clear();
        this.actionBar.A();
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
                aVar.setActionModeColor(xtb.w0(null, xtb.d6, false));
            }
            NumberTextView numberTextView = this.x;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(xtb.y8));
            }
            r7 r7Var = this.r;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(xtb.G6));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
