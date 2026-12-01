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
public final class om0 extends nec {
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
        if (!lowerCase.startsWith(lowerCase2) && !jm9.s(" ", lowerCase2, lowerCase) && !jm9.s(".", lowerCase2, lowerCase)) {
            String J3 = gl.J3(lowerCase);
            String J32 = gl.J3(lowerCase2);
            if (!J3.startsWith(J32) && !J3.contains(" ".concat(J32)) && !J3.contains(".".concat(J32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void Y(ArrayList arrayList, lec lecVar) {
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
                z77 z77Var = (z77) obj;
                String a = eb.a(z77Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = ab.b;
                    cdc K = cdc.K(ab.class);
                    K.A = 3;
                    K.r = false;
                    K.I = z77Var;
                    K.L(h0(z77Var));
                    arrayList.add(K);
                }
            }
            charSequence = null;
            if (!cbVar.f) {
                arrayList.add(cdc.q(arrayList.size(), 32));
                arrayList.add(cdc.q(arrayList.size(), 32));
                arrayList.add(cdc.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = cbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                z77 z77Var2 = (z77) obj2;
                String a2 = eb.a(z77Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String K0 = gl.K0(a2, true);
                    l3d b = p94.c().b(K0);
                    TLRPC.Message message = z77Var2.k;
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
                        cdc K2 = cdc.K(ab.class);
                        K2.A = 3;
                        K2.r = false;
                        K2.I = z77Var2;
                        K2.n = str3;
                        K2.L(h0(z77Var2));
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
                z77 z77Var3 = (z77) obj3;
                String a3 = eb.a(z77Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = ab.b;
                    cdc K3 = cdc.K(ab.class);
                    K3.A = 3;
                    K3.r = false;
                    K3.I = z77Var3;
                    K3.n = str4;
                    K3.L(h0(z77Var3));
                    arrayList.add(K3);
                }
            }
            if (!this.f.f) {
                arrayList.add(cdc.q(arrayList.size(), 32));
                arrayList.add(cdc.q(arrayList.size(), 32));
                arrayList.add(cdc.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(cdc.C(charSequence));
        }
    }

    @Override
    public final void a0(cdc cdcVar, View view) {
        if (cdcVar.H(ab.class)) {
            if (this.actionBar.C()) {
                f0(cdcVar, view);
                return;
            }
            finishFragment();
            this.n.a(eb.a((z77) cdcVar.I));
        }
    }

    @Override
    public final boolean b0(cdc cdcVar, View view) {
        if (cdcVar.H(ab.class)) {
            f0(cdcVar, view);
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i = zsb.d6;
        xtb.h(i, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(zsb.w0(null, i, false));
        this.actionBar.setBackButtonImage(2131231246);
        a aVar2 = this.actionBar;
        int i2 = zsb.G6;
        xtb.l(aVar2, 5, i2, getResourceProvider());
        xtb.l(this.actionBar, 3, zsb.z8, getResourceProvider());
        xtb.l(this.actionBar, 1, i2, getResourceProvider());
        xtb.b(this.actionBar, i2, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 7));
        r6 t = this.actionBar.t(null);
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.x = numberTextView;
        numberTextView.setTextSize(18);
        this.x.setTypeface(gl.o());
        this.x.setTextColor(getThemedColor(zsb.y8));
        this.x.setOnTouchListener(new p8((byte) 16));
        t.addView(this.x, rxe.m(1.0f, 0, -1, 65, 0, 0));
        this.s = t.h(2131296500, 2131232232, gl.M(54.0f), ue6.M0(2131754873, null));
        t.h(2131296496, 2131232116, gl.M(54.0f), ue6.M0(2131751555, null));
        r7 b = this.actionBar.x().b(0, 2131232505, getResourceProvider());
        b.N();
        b.I = new nm0(this);
        this.r = b;
        b.setSearchFieldHint(ue6.M0(2131745556, null));
        this.r.setContentDescription(ue6.M0(2131745556, null));
        EditTextBoldCursor searchField = this.r.getSearchField();
        xtb.X(searchField, i2, getResourceProvider());
        xtb.D(searchField, zsb.Jj, getResourceProvider());
        xtb.v(searchField, i2, getResourceProvider());
        this.a.j(new y(this, (byte) 6));
        w7b w7bVar = new w7b(context, null, 1, null);
        w7bVar.d.setText(ue6.M0(2131742469, null));
        w7bVar.e.setVisibility(8);
        w7bVar.e(false, false);
        w7bVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(w7bVar, rxe.c(-1.0f, -1));
        this.a.setEmptyView(w7bVar);
        return this.fragmentView;
    }

    public final void f0(cdc cdcVar, View view) {
        bb bbVar = (bb) view;
        z77 z77Var = (z77) cdcVar.I;
        boolean h0 = h0(z77Var);
        HashSet hashSet = this.y;
        boolean z = false;
        if (h0) {
            if (z77Var != null) {
                hashSet.remove(Integer.valueOf(z77Var.e1()));
            }
            bbVar.setChecked(false);
        } else {
            if (z77Var != null) {
                hashSet.add(Integer.valueOf(z77Var.e1()));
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
        long e = yfc.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        ws wsVar = this.h;
        if (wsVar != null) {
            wsVar.run();
        }
        gl.e3(new lm0(e, intValue, (byte) 0), 80L);
    }

    public final boolean h0(z77 z77Var) {
        if (z77Var != null) {
            if (this.y.contains(Integer.valueOf(z77Var.e1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i0(HashSet hashSet) {
        fg7.s1(this.currentAccount).X(new ArrayList(hashSet), null, null, yfc.h(this.currentAccount).e(), 0, true, 0);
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
        if (gl.B(getThemedColor(zsb.d6)) > 0.721f) {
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
                aVar.setActionModeColor(zsb.w0(null, zsb.d6, false));
            }
            NumberTextView numberTextView = this.x;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(zsb.y8));
            }
            r7 r7Var = this.r;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(zsb.G6));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
