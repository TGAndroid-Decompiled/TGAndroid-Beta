package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class am5 extends q4f {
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
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        boolean z;
        boolean z2;
        boolean z3;
        ota otaVar = (ota) kfg.h.a();
        nta ntaVar = (nta) kfg.i.a();
        arrayList.add(d3f.v(ki6.M0(2131748982, null)));
        d3f y = d3f.y(11, ki6.M0(2131748981, null));
        boolean z4 = false;
        if (otaVar == ota.b) {
            z = true;
        } else {
            z = false;
        }
        y.N(z);
        arrayList.add(y);
        d3f y2 = d3f.y(10, ki6.M0(2131748980, null));
        if (otaVar == ota.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.N(z2);
        arrayList.add(y2);
        arrayList.add(d3f.E(ki6.M0(2131748979, null)));
        arrayList.add(d3f.v(ki6.M0(2131748975, null)));
        d3f y3 = d3f.y(20, ki6.M0(2131748974, null));
        if (ntaVar == nta.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.N(z3);
        arrayList.add(y3);
        d3f y4 = d3f.y(21, ki6.M0(2131748973, null));
        if (ntaVar == nta.b) {
            z4 = true;
        }
        y4.N(z4);
        arrayList.add(y4);
        arrayList.add(d3f.E(null));
        arrayList.add(d3f.v(ki6.M0(2131748978, null)));
        d3f i = d3f.i(30, ki6.M0(2131748977, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(d3f.E(ki6.M0(2131748976, null)));
    }

    @Override
    public final CharSequence i0() {
        return ki6.M0(2131748972, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
        ota otaVar;
        nta ntaVar;
        int i = d3fVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    ntaVar = nta.b;
                } else {
                    ntaVar = nta.a;
                }
                kfg.i.b(ntaVar);
                l0();
            }
        } else {
            if (i == 10) {
                otaVar = ota.a;
            } else {
                otaVar = ota.b;
            }
            kfg.h.b(otaVar);
            l0();
        }
        this.a.j3.O(true);
    }

    @Override
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public final void l0() {
        mta mtaVar = this.simpleActionBar;
        pta ptaVar = mtaVar.n;
        if (ptaVar != null) {
            mtaVar.removeView(ptaVar);
            mtaVar.n = null;
            mtaVar.t();
            mtaVar.requestLayout();
        }
        this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null).a(this.e, false);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
