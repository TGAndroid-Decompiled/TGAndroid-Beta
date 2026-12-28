package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class do0 extends q4f {
    public eb f;
    public final ju h;
    public final gu n;
    public tta r;
    public tta s;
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
        if (!lowerCase.startsWith(lowerCase2) && !g59.s(" ", lowerCase2, lowerCase) && !g59.s(".", lowerCase2, lowerCase)) {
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
        cke.h(aje.U6, getResourceProvider(), createView);
        this.a.z1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 8));
        sta B = this.simpleActionBar.B();
        this.s = B.b(2131296500, 2131232239, null, null, nm.M(54.0f), ki6.M0(2131754873, null));
        B.c(2131296496, 2131232123, nm.M(54.0f), ki6.M0(2131751521, null));
        sta E = this.simpleActionBar.E();
        getResourceProvider();
        tta a = E.a(0, 2131232517);
        a.N();
        a.H0 = new co0(this);
        this.r = a;
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        this.r.setContentDescription(ki6.M0(2131745398, null));
        this.a.l(new x(this, (byte) 7));
        zab zabVar = new zab(context, null, 1, null);
        zabVar.d.setText(ki6.M0(2131742265, null));
        zabVar.e.setVisibility(8);
        zabVar.e(false, false);
        zabVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(zabVar, nqh.c(-1.0f, -1));
        this.a.setEmptyView(zabVar);
        return this.fragmentView;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        CharSequence charSequence;
        j2d j2dVar;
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
                xa7 xa7Var = (xa7) obj;
                String a = gb.a(xa7Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = cb.b;
                    d3f M = d3f.M(cb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = xa7Var;
                    M.N(q0(xa7Var));
                    arrayList.add(M);
                }
            }
            charSequence = null;
            if (!ebVar.f) {
                arrayList.add(d3f.q(arrayList.size(), 32));
                arrayList.add(d3f.q(arrayList.size(), 32));
                arrayList.add(d3f.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = ebVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                xa7 xa7Var2 = (xa7) obj2;
                String a2 = gb.a(xa7Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String L0 = nm.L0(a2, true);
                    ovf b = bc4.c().b(L0);
                    TLRPC.Message message = xa7Var2.k;
                    if (message != null && (messageMedia = message.media) != null) {
                        j2dVar = messageMedia.webpage;
                    } else {
                        j2dVar = null;
                    }
                    if (j2dVar != null && !TextUtils.isEmpty(j2dVar.site_name)) {
                        str = j2dVar.site_name;
                    } else if (b != null && !TextUtils.isEmpty(b.d)) {
                        str = b.d;
                    } else {
                        str = null;
                    }
                    if (j2dVar != null && !TextUtils.isEmpty(j2dVar.title)) {
                        str2 = j2dVar.title;
                    } else {
                        str2 = null;
                    }
                    if (s0(L0, this.w) || s0(str, this.w) || s0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = cb.b;
                        d3f M2 = d3f.M(cb.class);
                        M2.A = 3;
                        M2.r = false;
                        M2.I = xa7Var2;
                        M2.n = str3;
                        M2.N(q0(xa7Var2));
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
                xa7 xa7Var3 = (xa7) obj3;
                String a3 = gb.a(xa7Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = cb.b;
                    d3f M3 = d3f.M(cb.class);
                    M3.A = 3;
                    M3.r = false;
                    M3.I = xa7Var3;
                    M3.n = str4;
                    M3.N(q0(xa7Var3));
                    arrayList.add(M3);
                }
            }
            if (!this.f.f) {
                arrayList.add(d3f.q(arrayList.size(), 32));
                arrayList.add(d3f.q(arrayList.size(), 32));
                arrayList.add(d3f.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(d3f.E(charSequence));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
        if (d3fVar.J(cb.class)) {
            if (this.simpleActionBar.N()) {
                o0(d3fVar, view);
                return;
            }
            finishFragment();
            this.n.a(gb.a((xa7) d3fVar.I));
        }
    }

    @Override
    public final boolean k0(d3f d3fVar, View view) {
        if (d3fVar.J(cb.class)) {
            o0(d3fVar, view);
            return true;
        }
        return false;
    }

    public final void n0() {
        this.simpleActionBar.M();
        this.x.clear();
        nm.e0(this.a, new ao0((byte) 0));
    }

    public final void o0(d3f d3fVar, View view) {
        db dbVar = (db) view;
        xa7 xa7Var = (xa7) d3fVar.I;
        boolean q0 = q0(xa7Var);
        HashSet hashSet = this.x;
        boolean z = false;
        if (q0) {
            if (xa7Var != null) {
                hashSet.remove(Integer.valueOf(xa7Var.j1()));
            }
            dbVar.setChecked(false);
        } else {
            if (xa7Var != null) {
                hashSet.add(Integer.valueOf(xa7Var.j1()));
            }
            dbVar.setChecked(true);
        }
        this.simpleActionBar.Z(hashSet.size(), this.simpleActionBar.N());
        boolean isEmpty = hashSet.isEmpty();
        mta mtaVar = this.simpleActionBar;
        if (isEmpty) {
            mtaVar.M();
        } else {
            mtaVar.h0();
        }
        tta ttaVar = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        nm.U3(ttaVar, z, true);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null && mtaVar.N()) {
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
        long e = b6f.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        ju juVar = this.h;
        if (juVar != null) {
            juVar.run();
        }
        nm.i3(new bo0(e, intValue, (byte) 0), 80L);
    }

    public final boolean q0(xa7 xa7Var) {
        if (xa7Var != null) {
            if (this.x.contains(Integer.valueOf(xa7Var.j1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r0(HashSet hashSet) {
        gj7.w1(this.currentAccount).X(new ArrayList(hashSet), null, null, b6f.h(this.currentAccount).e(), 0, true, 0);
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
