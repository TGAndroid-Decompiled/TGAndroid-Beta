package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class pr5 extends yde {
    public boolean e;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        l0();
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, wde wdeVar) {
        boolean z;
        boolean z2;
        boolean z3;
        p4b p4bVar = (p4b) dpf.h.a();
        o4b o4bVar = (o4b) dpf.i.a();
        arrayList.add(lce.v(qo6.M0(2131748982, null)));
        lce y = lce.y(11, qo6.M0(2131748981, null));
        boolean z4 = false;
        if (p4bVar == p4b.b) {
            z = true;
        } else {
            z = false;
        }
        y.N(z);
        arrayList.add(y);
        lce y2 = lce.y(10, qo6.M0(2131748980, null));
        if (p4bVar == p4b.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.N(z2);
        arrayList.add(y2);
        arrayList.add(lce.E(qo6.M0(2131748979, null)));
        arrayList.add(lce.v(qo6.M0(2131748975, null)));
        lce y3 = lce.y(20, qo6.M0(2131748974, null));
        if (o4bVar == o4b.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.N(z3);
        arrayList.add(y3);
        lce y4 = lce.y(21, qo6.M0(2131748973, null));
        if (o4bVar == o4b.b) {
            z4 = true;
        }
        y4.N(z4);
        arrayList.add(y4);
        arrayList.add(lce.E(null));
        arrayList.add(lce.v(qo6.M0(2131748978, null)));
        lce i = lce.i(30, qo6.M0(2131748977, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(lce.E(qo6.M0(2131748976, null)));
    }

    @Override
    public final CharSequence i0() {
        return qo6.M0(2131748972, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(lce lceVar, View view) {
        p4b p4bVar;
        o4b o4bVar;
        int i = lceVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    o4bVar = o4b.b;
                } else {
                    o4bVar = o4b.a;
                }
                dpf.i.b(o4bVar);
                l0();
            }
        } else {
            if (i == 10) {
                p4bVar = p4b.a;
            } else {
                p4bVar = p4b.b;
            }
            dpf.h.b(p4bVar);
            l0();
        }
        this.a.j3.O(true);
    }

    @Override
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    public final void l0() {
        n4b n4bVar = this.simpleActionBar;
        q4b q4bVar = n4bVar.n;
        if (q4bVar != null) {
            n4bVar.removeView(q4bVar);
            n4bVar.n = null;
            n4bVar.t();
            n4bVar.requestLayout();
        }
        this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null).a(this.e, false);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
