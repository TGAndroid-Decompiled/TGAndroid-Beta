package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class ph5 extends ldc {
    public boolean e;

    @Override
    public final void Y(ArrayList arrayList, jdc jdcVar) {
        boolean z;
        boolean z2;
        boolean z3;
        epa epaVar = (epa) gmd.j.a();
        dpa dpaVar = (dpa) gmd.k.a();
        arrayList.add(acc.u(xd6.M0(2131749086, null)));
        acc x = acc.x(11, xd6.M0(2131749085, null));
        boolean z4 = false;
        if (epaVar == epa.b) {
            z = true;
        } else {
            z = false;
        }
        x.L(z);
        arrayList.add(x);
        acc x2 = acc.x(10, xd6.M0(2131749084, null));
        if (epaVar == epa.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        x2.L(z2);
        arrayList.add(x2);
        arrayList.add(acc.C(xd6.M0(2131749083, null)));
        arrayList.add(acc.u(xd6.M0(2131749079, null)));
        acc x3 = acc.x(20, xd6.M0(2131749078, null));
        if (dpaVar == dpa.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        x3.L(z3);
        arrayList.add(x3);
        acc x4 = acc.x(21, xd6.M0(2131749077, null));
        if (dpaVar == dpa.b) {
            z4 = true;
        }
        x4.L(z4);
        arrayList.add(x4);
        arrayList.add(acc.C(null));
        arrayList.add(acc.u(xd6.M0(2131749082, null)));
        acc i = acc.i(30, xd6.M0(2131749081, null));
        i.L(this.e);
        arrayList.add(i);
        arrayList.add(acc.C(xd6.M0(2131749080, null)));
    }

    @Override
    public final CharSequence Z() {
        return xd6.M0(2131749076, null);
    }

    @Override
    public final void a0(acc accVar, View view) {
        epa epaVar;
        dpa dpaVar;
        int i = accVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    dpaVar = dpa.b;
                } else {
                    dpaVar = dpa.a;
                }
                gmd.k.b(dpaVar);
                c0();
            }
        } else {
            if (i == 10) {
                epaVar = epa.a;
            } else {
                epaVar = epa.b;
            }
            gmd.j.b(epaVar);
            c0();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean b0(acc accVar, View view) {
        return false;
    }

    public final void c0() {
        cpa cpaVar = this.simpleActionBar;
        fpa fpaVar = cpaVar.n;
        if (fpaVar != null) {
            cpaVar.removeView(fpaVar);
            cpaVar.n = null;
            cpaVar.l();
            cpaVar.requestLayout();
        }
        this.simpleActionBar.t(xd6.M0(2131745666, null)).a(this.e, false);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        c0();
        return this.fragmentView;
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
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
