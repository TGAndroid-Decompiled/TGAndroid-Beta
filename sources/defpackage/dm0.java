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
public final class dm0 extends ecc {
    public cb f;
    public final xs h;
    public final us n;
    public r7 r;
    public r7 s;
    public String w;
    public NumberTextView x;
    public final cb e = new cb(null, this.currentAccount, new oz(this, (byte) 13));
    public final HashSet y = new HashSet();
    public final HashSet E = new HashSet();

    public dm0(xs xsVar, us usVar) {
        this.h = xsVar;
        this.n = usVar;
    }

    public static boolean i0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !ck9.t(" ", lowerCase2, lowerCase) && !ck9.t(".", lowerCase2, lowerCase)) {
            String J3 = gl.J3(lowerCase);
            String J32 = gl.J3(lowerCase2);
            if (!J3.startsWith(J32) && !J3.contains(" ".concat(J32)) && !J3.contains(".".concat(J32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void X(ArrayList arrayList, ccc cccVar) {
        CharSequence charSequence;
        TLRPC.WebPage webPage;
        String str;
        String str2;
        TLRPC.MessageMedia messageMedia;
        HashSet hashSet = this.E;
        hashSet.clear();
        boolean isEmpty = TextUtils.isEmpty(this.w);
        cb cbVar = this.e;
        if (isEmpty) {
            ArrayList arrayList2 = cbVar.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                y57 y57Var = (y57) obj;
                String a = eb.a(y57Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = ab.b;
                    tac K = tac.K(ab.class);
                    K.A = 3;
                    K.r = false;
                    K.I = y57Var;
                    K.L(g0(y57Var));
                    arrayList.add(K);
                }
            }
            charSequence = null;
            if (!cbVar.f) {
                arrayList.add(tac.q(arrayList.size(), 32));
                arrayList.add(tac.q(arrayList.size(), 32));
                arrayList.add(tac.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = cbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                y57 y57Var2 = (y57) obj2;
                String a2 = eb.a(y57Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String K0 = gl.K0(a2, true);
                    t0d b = s84.c().b(K0);
                    TLRPC.Message message = y57Var2.k;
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
                    if (i0(K0, this.w) || i0(str, this.w) || i0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = ab.b;
                        tac K2 = tac.K(ab.class);
                        K2.A = 3;
                        K2.r = false;
                        K2.I = y57Var2;
                        K2.n = str3;
                        K2.L(g0(y57Var2));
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
                y57 y57Var3 = (y57) obj3;
                String a3 = eb.a(y57Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = ab.b;
                    tac K3 = tac.K(ab.class);
                    K3.A = 3;
                    K3.r = false;
                    K3.I = y57Var3;
                    K3.n = str4;
                    K3.L(g0(y57Var3));
                    arrayList.add(K3);
                }
            }
            if (!this.f.f) {
                arrayList.add(tac.q(arrayList.size(), 32));
                arrayList.add(tac.q(arrayList.size(), 32));
                arrayList.add(tac.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(tac.C(charSequence));
        }
    }

    @Override
    public final CharSequence Y() {
        return sc6.M0(2131742562, null);
    }

    @Override
    public final void Z(tac tacVar, View view) {
        if (tacVar.H(ab.class)) {
            if (this.actionBar.z()) {
                e0(tacVar, view);
                return;
            }
            finishFragment();
            this.n.a(eb.a((y57) tacVar.I));
        }
    }

    @Override
    public final boolean a0(tac tacVar, View view) {
        if (tacVar.H(ab.class)) {
            e0(tacVar, view);
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i = pqb.d6;
        nrb.h(i, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(pqb.w0(null, i, false));
        this.actionBar.setBackButtonImage(2131231246);
        a aVar2 = this.actionBar;
        int i2 = pqb.G6;
        nrb.l(aVar2, 5, i2, getResourceProvider());
        nrb.l(this.actionBar, 3, pqb.z8, getResourceProvider());
        nrb.l(this.actionBar, 1, i2, getResourceProvider());
        nrb.b(this.actionBar, i2, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 7));
        r6 q = this.actionBar.q(null);
        NumberTextView numberTextView = new NumberTextView(q.getContext());
        this.x = numberTextView;
        numberTextView.setTextSize(18);
        this.x.setTypeface(gl.o());
        this.x.setTextColor(getThemedColor(pqb.y8));
        this.x.setOnTouchListener(new p8((byte) 16));
        q.addView(this.x, que.m(1.0f, 0, -1, 65, 0, 0));
        this.s = q.h(2131296500, 2131232232, gl.M(54.0f), sc6.M0(2131754873, null));
        q.h(2131296496, 2131232116, gl.M(54.0f), sc6.M0(2131751555, null));
        r7 b = this.actionBar.u().b(0, 2131232505, getResourceProvider());
        b.N();
        b.I = new cm0(this);
        this.r = b;
        b.setSearchFieldHint(sc6.M0(2131745556, null));
        this.r.setContentDescription(sc6.M0(2131745556, null));
        EditTextBoldCursor searchField = this.r.getSearchField();
        nrb.X(searchField, i2, getResourceProvider());
        nrb.D(searchField, pqb.Jj, getResourceProvider());
        nrb.v(searchField, i2, getResourceProvider());
        this.a.j(new y(this, (byte) 6));
        o5b o5bVar = new o5b(context, null, 1, null);
        o5bVar.d.setText(sc6.M0(2131742542, null));
        o5bVar.e.setVisibility(8);
        o5bVar.e(false, false);
        o5bVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(o5bVar, que.c(-1.0f, -1));
        this.a.setEmptyView(o5bVar);
        return this.fragmentView;
    }

    public final void e0(tac tacVar, View view) {
        bb bbVar = (bb) view;
        y57 y57Var = (y57) tacVar.I;
        boolean g0 = g0(y57Var);
        HashSet hashSet = this.y;
        boolean z = false;
        if (g0) {
            if (y57Var != null) {
                hashSet.remove(Integer.valueOf(y57Var.e1()));
            }
            bbVar.setChecked(false);
        } else {
            if (y57Var != null) {
                hashSet.add(Integer.valueOf(y57Var.e1()));
            }
            bbVar.setChecked(true);
        }
        this.x.a(hashSet.size(), true);
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.y();
        } else {
            aVar.R(null, null);
        }
        r7 r7Var = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        gl.Q3(r7Var, z, true);
    }

    public final void f0() {
        HashSet hashSet = this.y;
        if (hashSet.size() != 1) {
            return;
        }
        long e = pdc.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        xs xsVar = this.h;
        if (xsVar != null) {
            xsVar.run();
        }
        gl.e3(new am0(e, intValue, (byte) 0), 80L);
    }

    public final boolean g0(y57 y57Var) {
        if (y57Var != null) {
            if (this.y.contains(Integer.valueOf(y57Var.e1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void h0(HashSet hashSet) {
        ce7.s1(this.currentAccount).X(new ArrayList(hashSet), null, null, pdc.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        cb cbVar = this.f;
        if (cbVar != null) {
            cbVar.b(new ArrayList(hashSet));
        }
        this.y.clear();
        this.actionBar.y();
        this.a.g3.O(true);
    }

    @Override
    public final boolean isLightStatusBar() {
        if (gl.B(getThemedColor(pqb.d6)) > 0.721f) {
            return true;
        }
        return false;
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
                aVar.setActionModeColor(pqb.w0(null, pqb.d6, false));
            }
            NumberTextView numberTextView = this.x;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(pqb.y8));
            }
            r7 r7Var = this.r;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(pqb.G6));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
