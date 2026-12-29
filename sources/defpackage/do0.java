package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class do0 extends i8f {
    public eb f;
    public final ju h;
    public final gu n;
    public nva r;
    public nva s;
    public String w;
    public final eb e = new eb(null, this.currentAccount, new qz(this, (byte) 17));
    public final HashSet x = new HashSet();
    public final HashSet y = new HashSet();

    public do0(ju juVar, gu guVar) {
        this.h = juVar;
        this.n = guVar;
    }

    public static boolean s0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !y69.s(" ", lowerCase2, lowerCase) && !y69.s(".", lowerCase2, lowerCase)) {
            String N3 = nm.N3(lowerCase);
            String N32 = nm.N3(lowerCase2);
            if (!N3.startsWith(N32) && !N3.contains(" ".concat(N32)) && !N3.contains(".".concat(N32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        ane.h(yle.U6, getResourceProvider(), createView);
        this.a.z1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 8));
        mva B = this.simpleActionBar.B();
        this.s = B.b(2131296500, 2131232239, null, null, nm.M(54.0f), fj6.M0(2131754873, null));
        B.c(2131296496, 2131232123, nm.M(54.0f), fj6.M0(2131751521, null));
        mva E = this.simpleActionBar.E();
        getResourceProvider();
        nva a = E.a(0, 2131232517);
        a.O();
        a.H0 = new co0(this);
        this.r = a;
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        this.r.setContentDescription(fj6.M0(2131745365, null));
        this.a.l(new x(this, (byte) 7));
        scb scbVar = new scb(context, null, 1, null);
        scbVar.d.setText(fj6.M0(2131742230, null));
        scbVar.e.setVisibility(8);
        scbVar.e(false, false);
        scbVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(scbVar, euh.c(-1.0f, -1));
        this.a.setEmptyView(scbVar);
        return this.fragmentView;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        CharSequence charSequence;
        d5d d5dVar;
        String str;
        String str2;
        TLRPC.MessageMedia messageMedia;
        HashSet hashSet = this.y;
        hashSet.clear();
        boolean isEmpty = TextUtils.isEmpty(this.w);
        eb ebVar = this.e;
        if (isEmpty) {
            ArrayList arrayList2 = ebVar.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                dc7 dc7Var = (dc7) obj;
                String a = gb.a(dc7Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = cb.b;
                    v6f M = v6f.M(cb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = dc7Var;
                    M.N(q0(dc7Var));
                    arrayList.add(M);
                }
            }
            charSequence = null;
            if (!ebVar.f) {
                arrayList.add(v6f.q(arrayList.size(), 32));
                arrayList.add(v6f.q(arrayList.size(), 32));
                arrayList.add(v6f.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = ebVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                dc7 dc7Var2 = (dc7) obj2;
                String a2 = gb.a(dc7Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String L0 = nm.L0(a2, true);
                    kzf b = cc4.c().b(L0);
                    TLRPC.Message message = dc7Var2.k;
                    if (message != null && (messageMedia = message.media) != null) {
                        d5dVar = messageMedia.webpage;
                    } else {
                        d5dVar = null;
                    }
                    if (d5dVar != null && !TextUtils.isEmpty(d5dVar.site_name)) {
                        str = d5dVar.site_name;
                    } else if (b != null && !TextUtils.isEmpty(b.d)) {
                        str = b.d;
                    } else {
                        str = null;
                    }
                    if (d5dVar != null && !TextUtils.isEmpty(d5dVar.title)) {
                        str2 = d5dVar.title;
                    } else {
                        str2 = null;
                    }
                    if (s0(L0, this.w) || s0(str, this.w) || s0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = cb.b;
                        v6f M2 = v6f.M(cb.class);
                        M2.A = 3;
                        M2.r = false;
                        M2.I = dc7Var2;
                        M2.n = str3;
                        M2.N(q0(dc7Var2));
                        arrayList.add(M2);
                    }
                }
            }
            ArrayList arrayList4 = this.f.a;
            int size3 = arrayList4.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList4.get(i5);
                i5++;
                dc7 dc7Var3 = (dc7) obj3;
                String a3 = gb.a(dc7Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = cb.b;
                    v6f M3 = v6f.M(cb.class);
                    M3.A = 3;
                    M3.r = false;
                    M3.I = dc7Var3;
                    M3.n = str4;
                    M3.N(q0(dc7Var3));
                    arrayList.add(M3);
                }
            }
            if (!this.f.f) {
                arrayList.add(v6f.q(arrayList.size(), 32));
                arrayList.add(v6f.q(arrayList.size(), 32));
                arrayList.add(v6f.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(v6f.E(charSequence));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(v6f v6fVar, View view) {
        if (v6fVar.J(cb.class)) {
            if (this.simpleActionBar.N()) {
                o0(v6fVar, view);
                return;
            }
            finishFragment();
            this.n.a(gb.a((dc7) v6fVar.I));
        }
    }

    @Override
    public final boolean k0(v6f v6fVar, View view) {
        if (v6fVar.J(cb.class)) {
            o0(v6fVar, view);
            return true;
        }
        return false;
    }

    public final void n0() {
        this.simpleActionBar.M();
        this.x.clear();
        nm.e0(this.a, new ao0((byte) 0));
    }

    public final void o0(v6f v6fVar, View view) {
        db dbVar = (db) view;
        dc7 dc7Var = (dc7) v6fVar.I;
        boolean q0 = q0(dc7Var);
        HashSet hashSet = this.x;
        boolean z = false;
        if (q0) {
            if (dc7Var != null) {
                hashSet.remove(Integer.valueOf(dc7Var.j1()));
            }
            dbVar.setChecked(false);
        } else {
            if (dc7Var != null) {
                hashSet.add(Integer.valueOf(dc7Var.j1()));
            }
            dbVar.setChecked(true);
        }
        this.simpleActionBar.a0(hashSet.size(), this.simpleActionBar.N());
        boolean isEmpty = hashSet.isEmpty();
        gva gvaVar = this.simpleActionBar;
        if (isEmpty) {
            gvaVar.M();
        } else {
            gvaVar.h0();
        }
        nva nvaVar = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        nm.U3(nvaVar, z, true);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null && gvaVar.N()) {
            if (z) {
                n0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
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

    public final void p0() {
        HashSet hashSet = this.x;
        if (hashSet.size() != 1) {
            return;
        }
        long e = t9f.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        ju juVar = this.h;
        if (juVar != null) {
            juVar.run();
        }
        nm.i3(new bo0(e, intValue, (byte) 0), 80L);
    }

    public final boolean q0(dc7 dc7Var) {
        if (dc7Var != null) {
            if (this.x.contains(Integer.valueOf(dc7Var.j1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r0(HashSet hashSet) {
        mk7.w1(this.currentAccount).X(new ArrayList(hashSet), null, null, t9f.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        eb ebVar = this.f;
        if (ebVar != null) {
            ebVar.b(new ArrayList(hashSet));
        }
        this.x.clear();
        this.simpleActionBar.M();
        this.a.j3.O(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
