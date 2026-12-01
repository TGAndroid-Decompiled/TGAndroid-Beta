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
public final class om0 extends qec {
    public cb f;
    public final ws h;
    public final ts n;
    public r7 r;
    public r7 s;
    public String w;
    public NumberTextView x;
    public final cb e = new cb(null, this.currentAccount, new rz(this, (byte) 15));
    public final HashSet y = new HashSet();
    public final HashSet E = new HashSet();

    public om0(ws wsVar, ts tsVar) {
        this.h = wsVar;
        this.n = tsVar;
    }

    public static boolean j0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !mm9.s(" ", lowerCase2, lowerCase) && !mm9.s(".", lowerCase2, lowerCase)) {
            String J3 = gl.J3(lowerCase);
            String J32 = gl.J3(lowerCase2);
            if (!J3.startsWith(J32) && !J3.contains(" ".concat(J32)) && !J3.contains(".".concat(J32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void Y(ArrayList arrayList, oec oecVar) {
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
                a87 a87Var = (a87) obj;
                String a = eb.a(a87Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = ab.b;
                    fdc L = fdc.L(ab.class);
                    L.A = 3;
                    L.r = false;
                    L.I = a87Var;
                    L.M(h0(a87Var));
                    arrayList.add(L);
                }
            }
            charSequence = null;
            if (!cbVar.f) {
                arrayList.add(fdc.q(arrayList.size(), 32));
                arrayList.add(fdc.q(arrayList.size(), 32));
                arrayList.add(fdc.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = cbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                a87 a87Var2 = (a87) obj2;
                String a2 = eb.a(a87Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String K0 = gl.K0(a2, true);
                    o3d b = q94.c().b(K0);
                    TLRPC.Message message = a87Var2.k;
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
                        int i4 = ab.b;
                        fdc L2 = fdc.L(ab.class);
                        L2.A = 3;
                        L2.r = false;
                        L2.I = a87Var2;
                        L2.n = str3;
                        L2.M(h0(a87Var2));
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
                a87 a87Var3 = (a87) obj3;
                String a3 = eb.a(a87Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = ab.b;
                    fdc L3 = fdc.L(ab.class);
                    L3.A = 3;
                    L3.r = false;
                    L3.I = a87Var3;
                    L3.n = str4;
                    L3.M(h0(a87Var3));
                    arrayList.add(L3);
                }
            }
            if (!this.f.f) {
                arrayList.add(fdc.q(arrayList.size(), 32));
                arrayList.add(fdc.q(arrayList.size(), 32));
                arrayList.add(fdc.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(fdc.D(charSequence));
        }
    }

    @Override
    public final void a0(fdc fdcVar, View view) {
        if (fdcVar.I(ab.class)) {
            if (this.actionBar.C()) {
                f0(fdcVar, view);
                return;
            }
            finishFragment();
            this.n.a(eb.a((a87) fdcVar.I));
        }
    }

    @Override
    public final boolean b0(fdc fdcVar, View view) {
        if (fdcVar.I(ab.class)) {
            f0(fdcVar, view);
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i = ctb.d6;
        aub.h(i, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(ctb.w0(null, i, false));
        this.actionBar.setBackButtonImage(2131231246);
        a aVar2 = this.actionBar;
        int i2 = ctb.G6;
        aub.l(aVar2, 5, i2, getResourceProvider());
        aub.l(this.actionBar, 3, ctb.z8, getResourceProvider());
        aub.l(this.actionBar, 1, i2, getResourceProvider());
        aub.b(this.actionBar, i2, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 7));
        r6 t = this.actionBar.t(null);
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.x = numberTextView;
        numberTextView.setTextSize(18);
        this.x.setTypeface(gl.o());
        this.x.setTextColor(getThemedColor(ctb.y8));
        this.x.setOnTouchListener(new p8((byte) 16));
        t.addView(this.x, uxe.m(1.0f, 0, -1, 65, 0, 0));
        this.s = t.h(2131296500, 2131232232, gl.M(54.0f), ve6.M0(2131754873, null));
        t.h(2131296496, 2131232116, gl.M(54.0f), ve6.M0(2131751555, null));
        r7 b = this.actionBar.x().b(0, 2131232505, getResourceProvider());
        b.N();
        b.I = new nm0(this);
        this.r = b;
        b.setSearchFieldHint(ve6.M0(2131745556, null));
        this.r.setContentDescription(ve6.M0(2131745556, null));
        EditTextBoldCursor searchField = this.r.getSearchField();
        aub.X(searchField, i2, getResourceProvider());
        aub.D(searchField, ctb.Jj, getResourceProvider());
        aub.v(searchField, i2, getResourceProvider());
        this.a.j(new y(this, (byte) 6));
        z7b z7bVar = new z7b(context, null, 1, null);
        z7bVar.d.setText(ve6.M0(2131742469, null));
        z7bVar.e.setVisibility(8);
        z7bVar.e(false, false);
        z7bVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(z7bVar, uxe.c(-1.0f, -1));
        this.a.setEmptyView(z7bVar);
        return this.fragmentView;
    }

    public final void f0(fdc fdcVar, View view) {
        bb bbVar = (bb) view;
        a87 a87Var = (a87) fdcVar.I;
        boolean h0 = h0(a87Var);
        HashSet hashSet = this.y;
        boolean z = false;
        if (h0) {
            if (a87Var != null) {
                hashSet.remove(Integer.valueOf(a87Var.e1()));
            }
            bbVar.setChecked(false);
        } else {
            if (a87Var != null) {
                hashSet.add(Integer.valueOf(a87Var.e1()));
            }
            bbVar.setChecked(true);
        }
        this.x.a(hashSet.size(), true);
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.B();
        } else {
            aVar.V(null, null);
        }
        r7 r7Var = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        gl.Q3(r7Var, z, true);
    }

    public final void g0() {
        HashSet hashSet = this.y;
        if (hashSet.size() != 1) {
            return;
        }
        long e = bgc.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        ws wsVar = this.h;
        if (wsVar != null) {
            wsVar.run();
        }
        gl.e3(new lm0(e, intValue, (byte) 0), 80L);
    }

    public final boolean h0(a87 a87Var) {
        if (a87Var != null) {
            if (this.y.contains(Integer.valueOf(a87Var.e1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i0(HashSet hashSet) {
        fg7.s1(this.currentAccount).X(new ArrayList(hashSet), null, null, bgc.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        cb cbVar = this.f;
        if (cbVar != null) {
            cbVar.b(new ArrayList(hashSet));
        }
        this.y.clear();
        this.actionBar.B();
        this.a.g3.O(true);
    }

    @Override
    public final boolean isLightStatusBar() {
        if (gl.B(getThemedColor(ctb.d6)) > 0.721f) {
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
                aVar.setActionModeColor(ctb.w0(null, ctb.d6, false));
            }
            NumberTextView numberTextView = this.x;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(ctb.y8));
            }
            r7 r7Var = this.r;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(ctb.G6));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
