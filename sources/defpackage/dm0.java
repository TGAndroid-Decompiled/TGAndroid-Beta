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
public final class dm0 extends ldc {
    public db f;
    public final xs h;
    public final us n;
    public r7 r;
    public r7 s;
    public String w;
    public NumberTextView x;
    public final db e = new db(null, this.currentAccount, new oz(this, (byte) 13));
    public final HashSet y = new HashSet();
    public final HashSet E = new HashSet();

    public dm0(xs xsVar, us usVar) {
        this.h = xsVar;
        this.n = usVar;
    }

    public static boolean j0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !jl9.s(" ", lowerCase2, lowerCase) && !jl9.s(".", lowerCase2, lowerCase)) {
            String J3 = hl.J3(lowerCase);
            String J32 = hl.J3(lowerCase2);
            if (!J3.startsWith(J32) && !J3.contains(" ".concat(J32)) && !J3.contains(".".concat(J32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void Y(ArrayList arrayList, jdc jdcVar) {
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
                a77 a77Var = (a77) obj;
                String a = fb.a(a77Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = bb.b;
                    acc K = acc.K(bb.class);
                    K.A = 3;
                    K.r = false;
                    K.I = a77Var;
                    K.L(h0(a77Var));
                    arrayList.add(K);
                }
            }
            charSequence = null;
            if (!dbVar.f) {
                arrayList.add(acc.q(arrayList.size(), 32));
                arrayList.add(acc.q(arrayList.size(), 32));
                arrayList.add(acc.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = dbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                a77 a77Var2 = (a77) obj2;
                String a2 = fb.a(a77Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String K0 = hl.K0(a2, true);
                    l2d b = u84.c().b(K0);
                    TLRPC.Message message = a77Var2.k;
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
                    if (j0(K0, this.w) || j0(str, this.w) || j0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = bb.b;
                        acc K2 = acc.K(bb.class);
                        K2.A = 3;
                        K2.r = false;
                        K2.I = a77Var2;
                        K2.n = str3;
                        K2.L(h0(a77Var2));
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
                a77 a77Var3 = (a77) obj3;
                String a3 = fb.a(a77Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = bb.b;
                    acc K3 = acc.K(bb.class);
                    K3.A = 3;
                    K3.r = false;
                    K3.I = a77Var3;
                    K3.n = str4;
                    K3.L(h0(a77Var3));
                    arrayList.add(K3);
                }
            }
            if (!this.f.f) {
                arrayList.add(acc.q(arrayList.size(), 32));
                arrayList.add(acc.q(arrayList.size(), 32));
                arrayList.add(acc.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(acc.C(charSequence));
        }
    }

    @Override
    public final CharSequence Z() {
        return xd6.M0(2131742489, null);
    }

    @Override
    public final void a0(acc accVar, View view) {
        if (accVar.H(bb.class)) {
            if (this.actionBar.y()) {
                f0(accVar, view);
                return;
            }
            finishFragment();
            this.n.a(fb.a((a77) accVar.I));
        }
    }

    @Override
    public final boolean b0(acc accVar, View view) {
        if (accVar.H(bb.class)) {
            f0(accVar, view);
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i = xrb.d6;
        vsb.h(i, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(xrb.w0(null, i, false));
        this.actionBar.setBackButtonImage(2131231246);
        a aVar2 = this.actionBar;
        int i2 = xrb.G6;
        vsb.l(aVar2, 5, i2, getResourceProvider());
        vsb.l(this.actionBar, 3, xrb.z8, getResourceProvider());
        vsb.l(this.actionBar, 1, i2, getResourceProvider());
        vsb.b(this.actionBar, i2, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 7));
        r6 q = this.actionBar.q(null);
        NumberTextView numberTextView = new NumberTextView(q.getContext());
        this.x = numberTextView;
        numberTextView.setTextSize(18);
        this.x.setTypeface(hl.o());
        this.x.setTextColor(getThemedColor(xrb.y8));
        this.x.setOnTouchListener(new p8((byte) 16));
        q.addView(this.x, rwe.m(1.0f, 0, -1, 65, 0, 0));
        this.s = q.h(2131296500, 2131232232, hl.M(54.0f), xd6.M0(2131754873, null));
        q.h(2131296496, 2131232116, hl.M(54.0f), xd6.M0(2131751555, null));
        r7 b = this.actionBar.t().b(0, 2131232505, getResourceProvider());
        b.N();
        b.I = new cm0(this);
        this.r = b;
        b.setSearchFieldHint(xd6.M0(2131745556, null));
        this.r.setContentDescription(xd6.M0(2131745556, null));
        EditTextBoldCursor searchField = this.r.getSearchField();
        vsb.X(searchField, i2, getResourceProvider());
        vsb.D(searchField, xrb.Jj, getResourceProvider());
        vsb.v(searchField, i2, getResourceProvider());
        this.a.j(new y(this, (byte) 6));
        u6b u6bVar = new u6b(context, null, 1, null);
        u6bVar.d.setText(xd6.M0(2131742469, null));
        u6bVar.e.setVisibility(8);
        u6bVar.e(false, false);
        u6bVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(u6bVar, rwe.c(-1.0f, -1));
        this.a.setEmptyView(u6bVar);
        return this.fragmentView;
    }

    public final void f0(acc accVar, View view) {
        cb cbVar = (cb) view;
        a77 a77Var = (a77) accVar.I;
        boolean h0 = h0(a77Var);
        HashSet hashSet = this.y;
        boolean z = false;
        if (h0) {
            if (a77Var != null) {
                hashSet.remove(Integer.valueOf(a77Var.e1()));
            }
            cbVar.setChecked(false);
        } else {
            if (a77Var != null) {
                hashSet.add(Integer.valueOf(a77Var.e1()));
            }
            cbVar.setChecked(true);
        }
        this.x.a(hashSet.size(), true);
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.x();
        } else {
            aVar.R(null, null);
        }
        r7 r7Var = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        hl.Q3(r7Var, z, true);
    }

    public final void g0() {
        HashSet hashSet = this.y;
        if (hashSet.size() != 1) {
            return;
        }
        long e = wec.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        xs xsVar = this.h;
        if (xsVar != null) {
            xsVar.run();
        }
        hl.e3(new am0(e, intValue, (byte) 0), 80L);
    }

    public final boolean h0(a77 a77Var) {
        if (a77Var != null) {
            if (this.y.contains(Integer.valueOf(a77Var.e1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i0(HashSet hashSet) {
        ef7.s1(this.currentAccount).X(new ArrayList(hashSet), null, null, wec.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        db dbVar = this.f;
        if (dbVar != null) {
            dbVar.b(new ArrayList(hashSet));
        }
        this.y.clear();
        this.actionBar.x();
        this.a.g3.O(true);
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hl.B(getThemedColor(xrb.d6)) > 0.721f) {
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
                aVar.setActionModeColor(xrb.w0(null, xrb.d6, false));
            }
            NumberTextView numberTextView = this.x;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(xrb.y8));
            }
            r7 r7Var = this.r;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(xrb.G6));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
