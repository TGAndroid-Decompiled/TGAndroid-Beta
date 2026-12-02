package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class mi5 extends sec {
    public boolean e;

    @Override
    public final void Z(ArrayList arrayList, qec qecVar) {
        boolean z;
        boolean z2;
        boolean z3;
        nqa nqaVar = (nqa) lnd.j.a();
        mqa mqaVar = (mqa) lnd.k.a();
        arrayList.add(hdc.v(ue6.M0(2131749086, null)));
        hdc y = hdc.y(11, ue6.M0(2131749085, null));
        boolean z4 = false;
        if (nqaVar == nqa.b) {
            z = true;
        } else {
            z = false;
        }
        y.M(z);
        arrayList.add(y);
        hdc y2 = hdc.y(10, ue6.M0(2131749084, null));
        if (nqaVar == nqa.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.M(z2);
        arrayList.add(y2);
        arrayList.add(hdc.D(ue6.M0(2131749083, null)));
        arrayList.add(hdc.v(ue6.M0(2131749079, null)));
        hdc y3 = hdc.y(20, ue6.M0(2131749078, null));
        if (mqaVar == mqa.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.M(z3);
        arrayList.add(y3);
        hdc y4 = hdc.y(21, ue6.M0(2131749077, null));
        if (mqaVar == mqa.b) {
            z4 = true;
        }
        y4.M(z4);
        arrayList.add(y4);
        arrayList.add(hdc.D(null));
        arrayList.add(hdc.v(ue6.M0(2131749082, null)));
        hdc i = hdc.i(30, ue6.M0(2131749081, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(hdc.D(ue6.M0(2131749080, null)));
    }

    @Override
    public final CharSequence a0() {
        return ue6.M0(2131749076, null);
    }

    @Override
    public final void b0(hdc hdcVar, View view) {
        nqa nqaVar;
        mqa mqaVar;
        int i = hdcVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    mqaVar = mqa.b;
                } else {
                    mqaVar = mqa.a;
                }
                lnd.k.b(mqaVar);
                d0();
            }
        } else {
            if (i == 10) {
                nqaVar = nqa.a;
            } else {
                nqaVar = nqa.b;
            }
            lnd.j.b(nqaVar);
            d0();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        lqa lqaVar = this.simpleActionBar;
        oqa oqaVar = lqaVar.n;
        if (oqaVar != null) {
            lqaVar.removeView(oqaVar);
            lqaVar.n = null;
            lqaVar.r();
            lqaVar.requestLayout();
        }
        this.simpleActionBar.C(1, ue6.M0(2131745661, null), null, null).a(this.e, false);
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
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
