package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class cm5 extends i8f {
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
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        boolean z;
        boolean z2;
        boolean z3;
        iva ivaVar = (iva) djg.h.a();
        hva hvaVar = (hva) djg.i.a();
        arrayList.add(v6f.v(fj6.M0(2131748982, null)));
        v6f y = v6f.y(11, fj6.M0(2131748981, null));
        boolean z4 = false;
        if (ivaVar == iva.b) {
            z = true;
        } else {
            z = false;
        }
        y.N(z);
        arrayList.add(y);
        v6f y2 = v6f.y(10, fj6.M0(2131748980, null));
        if (ivaVar == iva.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.N(z2);
        arrayList.add(y2);
        arrayList.add(v6f.E(fj6.M0(2131748979, null)));
        arrayList.add(v6f.v(fj6.M0(2131748975, null)));
        v6f y3 = v6f.y(20, fj6.M0(2131748974, null));
        if (hvaVar == hva.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.N(z3);
        arrayList.add(y3);
        v6f y4 = v6f.y(21, fj6.M0(2131748973, null));
        if (hvaVar == hva.b) {
            z4 = true;
        }
        y4.N(z4);
        arrayList.add(y4);
        arrayList.add(v6f.E(null));
        arrayList.add(v6f.v(fj6.M0(2131748978, null)));
        v6f i = v6f.i(30, fj6.M0(2131748977, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(v6f.E(fj6.M0(2131748976, null)));
    }

    @Override
    public final CharSequence i0() {
        return fj6.M0(2131748972, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(v6f v6fVar, View view) {
        iva ivaVar;
        hva hvaVar;
        int i = v6fVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    hvaVar = hva.b;
                } else {
                    hvaVar = hva.a;
                }
                djg.i.b(hvaVar);
                l0();
            }
        } else {
            if (i == 10) {
                ivaVar = iva.a;
            } else {
                ivaVar = iva.b;
            }
            djg.h.b(ivaVar);
            l0();
        }
        this.a.j3.O(true);
    }

    @Override
    public final boolean k0(v6f v6fVar, View view) {
        return false;
    }

    public final void l0() {
        gva gvaVar = this.simpleActionBar;
        jva jvaVar = gvaVar.n;
        if (jvaVar != null) {
            gvaVar.removeView(jvaVar);
            gvaVar.n = null;
            gvaVar.t();
            gvaVar.requestLayout();
        }
        this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null).a(this.e, false);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
