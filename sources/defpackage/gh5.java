package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class gh5 extends pcc {
    public boolean e;

    @Override
    public final void Z(ArrayList arrayList, ncc nccVar) {
        boolean z;
        boolean z2;
        boolean z3;
        goa goaVar = (goa) zkd.j.a();
        foa foaVar = (foa) zkd.k.a();
        arrayList.add(ebc.u(nd6.M0(2131749062, null)));
        ebc x = ebc.x(11, nd6.M0(2131749061, null));
        boolean z4 = false;
        if (goaVar == goa.b) {
            z = true;
        } else {
            z = false;
        }
        x.L(z);
        arrayList.add(x);
        ebc x2 = ebc.x(10, nd6.M0(2131749060, null));
        if (goaVar == goa.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        x2.L(z2);
        arrayList.add(x2);
        arrayList.add(ebc.C(nd6.M0(2131749059, null)));
        arrayList.add(ebc.u(nd6.M0(2131749055, null)));
        ebc x3 = ebc.x(20, nd6.M0(2131749054, null));
        if (foaVar == foa.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        x3.L(z3);
        arrayList.add(x3);
        ebc x4 = ebc.x(21, nd6.M0(2131749053, null));
        if (foaVar == foa.b) {
            z4 = true;
        }
        x4.L(z4);
        arrayList.add(x4);
        arrayList.add(ebc.C(null));
        arrayList.add(ebc.u(nd6.M0(2131749058, null)));
        ebc i = ebc.i(30, nd6.M0(2131749057, null));
        i.L(this.e);
        arrayList.add(i);
        arrayList.add(ebc.C(nd6.M0(2131749056, null)));
    }

    @Override
    public final CharSequence a0() {
        return nd6.M0(2131749052, null);
    }

    @Override
    public final void b0(ebc ebcVar, View view) {
        goa goaVar;
        foa foaVar;
        int i = ebcVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    foaVar = foa.b;
                } else {
                    foaVar = foa.a;
                }
                zkd.k.b(foaVar);
                d0();
            }
        } else {
            if (i == 10) {
                goaVar = goa.a;
            } else {
                goaVar = goa.b;
            }
            zkd.j.b(goaVar);
            d0();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.t1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        eoa eoaVar = this.simpleActionBar;
        hoa hoaVar = eoaVar.n;
        if (hoaVar != null) {
            eoaVar.removeView(hoaVar);
            eoaVar.n = null;
            eoaVar.m();
            eoaVar.requestLayout();
        }
        this.simpleActionBar.u(nd6.M0(2131745642, null)).a(this.e, false);
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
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
