package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class rq5 extends msc {
    public boolean e;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        k0();
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
        boolean z;
        boolean z2;
        boolean z3;
        b3b b3bVar = (b3b) d3e.h.a();
        a3b a3bVar = (a3b) d3e.i.a();
        arrayList.add(zqc.v(on6.M0(2131749025, null)));
        zqc y = zqc.y(11, on6.M0(2131749024, null));
        boolean z4 = false;
        if (b3bVar == b3b.b) {
            z = true;
        } else {
            z = false;
        }
        y.N(z);
        arrayList.add(y);
        zqc y2 = zqc.y(10, on6.M0(2131749023, null));
        if (b3bVar == b3b.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.N(z2);
        arrayList.add(y2);
        arrayList.add(zqc.E(on6.M0(2131749022, null)));
        arrayList.add(zqc.v(on6.M0(2131749018, null)));
        zqc y3 = zqc.y(20, on6.M0(2131749017, null));
        if (a3bVar == a3b.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.N(z3);
        arrayList.add(y3);
        zqc y4 = zqc.y(21, on6.M0(2131749016, null));
        if (a3bVar == a3b.b) {
            z4 = true;
        }
        y4.N(z4);
        arrayList.add(y4);
        arrayList.add(zqc.E(null));
        arrayList.add(zqc.v(on6.M0(2131749021, null)));
        zqc i = zqc.i(30, on6.M0(2131749020, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(zqc.E(on6.M0(2131749019, null)));
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return on6.M0(2131749015, null);
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
        b3b b3bVar;
        a3b a3bVar;
        int i = zqcVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    a3bVar = a3b.b;
                } else {
                    a3bVar = a3b.a;
                }
                d3e.i.b(a3bVar);
                k0();
            }
        } else {
            if (i == 10) {
                b3bVar = b3b.a;
            } else {
                b3bVar = b3b.b;
            }
            d3e.h.b(b3bVar);
            k0();
        }
        this.a.k3.O(true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    public final void k0() {
        z2b z2bVar = this.simpleActionBar;
        c3b c3bVar = z2bVar.n;
        if (c3bVar != null) {
            z2bVar.removeView(c3bVar);
            z2bVar.n = null;
            z2bVar.r();
            z2bVar.requestLayout();
        }
        this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null).a(this.e, false);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
