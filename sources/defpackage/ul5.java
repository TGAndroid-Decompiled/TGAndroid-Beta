package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class ul5 extends mjc {
    public boolean e;

    @Override
    public final void a0(ArrayList arrayList, kjc kjcVar) {
        boolean z;
        boolean z2;
        boolean z3;
        ava avaVar = (ava) isd.h.a();
        zua zuaVar = (zua) isd.i.a();
        arrayList.add(zhc.v(fi6.M0(2131749061, null)));
        zhc y = zhc.y(11, fi6.M0(2131749060, null));
        boolean z4 = false;
        if (avaVar == ava.b) {
            z = true;
        } else {
            z = false;
        }
        y.N(z);
        arrayList.add(y);
        zhc y2 = zhc.y(10, fi6.M0(2131749059, null));
        if (avaVar == ava.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.N(z2);
        arrayList.add(y2);
        arrayList.add(zhc.E(fi6.M0(2131749058, null)));
        arrayList.add(zhc.v(fi6.M0(2131749054, null)));
        zhc y3 = zhc.y(20, fi6.M0(2131749053, null));
        if (zuaVar == zua.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.N(z3);
        arrayList.add(y3);
        zhc y4 = zhc.y(21, fi6.M0(2131749052, null));
        if (zuaVar == zua.b) {
            z4 = true;
        }
        y4.N(z4);
        arrayList.add(y4);
        arrayList.add(zhc.E(null));
        arrayList.add(zhc.v(fi6.M0(2131749057, null)));
        zhc i = zhc.i(30, fi6.M0(2131749056, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(zhc.E(fi6.M0(2131749055, null)));
    }

    @Override
    public final CharSequence b0() {
        return fi6.M0(2131749051, null);
    }

    @Override
    public final void c0(zhc zhcVar, View view) {
        ava avaVar;
        zua zuaVar;
        int i = zhcVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    zuaVar = zua.b;
                } else {
                    zuaVar = zua.a;
                }
                isd.i.b(zuaVar);
                e0();
            }
        } else {
            if (i == 10) {
                avaVar = ava.a;
            } else {
                avaVar = ava.b;
            }
            isd.h.b(avaVar);
            e0();
        }
        this.a.h3.O(true);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        e0();
        return this.fragmentView;
    }

    @Override
    public final boolean d0(zhc zhcVar, View view) {
        return false;
    }

    public final void e0() {
        yua yuaVar = this.simpleActionBar;
        bva bvaVar = yuaVar.n;
        if (bvaVar != null) {
            yuaVar.removeView(bvaVar);
            yuaVar.n = null;
            yuaVar.r();
            yuaVar.requestLayout();
        }
        this.simpleActionBar.C(1, fi6.M0(2131745586, null), null, null).a(this.e, false);
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
