package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class ij5 extends nfc {
    public boolean e;

    @Override
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        boolean z;
        boolean z2;
        boolean z3;
        dra draVar = (dra) kod.j.a();
        cra craVar = (cra) kod.k.a();
        arrayList.add(cec.v(qf6.M0(2131749086, null)));
        cec y = cec.y(11, qf6.M0(2131749085, null));
        boolean z4 = false;
        if (draVar == dra.b) {
            z = true;
        } else {
            z = false;
        }
        y.M(z);
        arrayList.add(y);
        cec y2 = cec.y(10, qf6.M0(2131749084, null));
        if (draVar == dra.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.M(z2);
        arrayList.add(y2);
        arrayList.add(cec.D(qf6.M0(2131749083, null)));
        arrayList.add(cec.v(qf6.M0(2131749079, null)));
        cec y3 = cec.y(20, qf6.M0(2131749078, null));
        if (craVar == cra.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.M(z3);
        arrayList.add(y3);
        cec y4 = cec.y(21, qf6.M0(2131749077, null));
        if (craVar == cra.b) {
            z4 = true;
        }
        y4.M(z4);
        arrayList.add(y4);
        arrayList.add(cec.D(null));
        arrayList.add(cec.v(qf6.M0(2131749082, null)));
        cec i = cec.i(30, qf6.M0(2131749081, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(cec.D(qf6.M0(2131749080, null)));
    }

    @Override
    public final CharSequence a0() {
        return qf6.M0(2131749076, null);
    }

    @Override
    public final void b0(cec cecVar, View view) {
        dra draVar;
        cra craVar;
        int i = cecVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    craVar = cra.b;
                } else {
                    craVar = cra.a;
                }
                kod.k.b(craVar);
                d0();
            }
        } else {
            if (i == 10) {
                draVar = dra.a;
            } else {
                draVar = dra.b;
            }
            kod.j.b(draVar);
            d0();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        bra braVar = this.simpleActionBar;
        era eraVar = braVar.n;
        if (eraVar != null) {
            braVar.removeView(eraVar);
            braVar.n = null;
            braVar.r();
            braVar.requestLayout();
        }
        this.simpleActionBar.B(1, qf6.M0(2131745659, null), null, null).a(this.e, false);
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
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
