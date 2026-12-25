package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class ur5 extends ltc {
    public boolean e;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        k0();
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        boolean z;
        boolean z2;
        boolean z3;
        x3b x3bVar = (x3b) n4e.h.a();
        w3b w3bVar = (w3b) n4e.i.a();
        arrayList.add(yrc.v(uo6.M0(2131748982, null)));
        yrc y = yrc.y(11, uo6.M0(2131748981, null));
        boolean z4 = false;
        if (x3bVar == x3b.b) {
            z = true;
        } else {
            z = false;
        }
        y.N(z);
        arrayList.add(y);
        yrc y2 = yrc.y(10, uo6.M0(2131748980, null));
        if (x3bVar == x3b.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.N(z2);
        arrayList.add(y2);
        arrayList.add(yrc.E(uo6.M0(2131748979, null)));
        arrayList.add(yrc.v(uo6.M0(2131748975, null)));
        yrc y3 = yrc.y(20, uo6.M0(2131748974, null));
        if (w3bVar == w3b.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.N(z3);
        arrayList.add(y3);
        yrc y4 = yrc.y(21, uo6.M0(2131748973, null));
        if (w3bVar == w3b.b) {
            z4 = true;
        }
        y4.N(z4);
        arrayList.add(y4);
        arrayList.add(yrc.E(null));
        arrayList.add(yrc.v(uo6.M0(2131748978, null)));
        yrc i = yrc.i(30, uo6.M0(2131748977, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(yrc.E(uo6.M0(2131748976, null)));
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return uo6.M0(2131748972, null);
    }

    @Override
    public final void i0(yrc yrcVar, View view) {
        x3b x3bVar;
        w3b w3bVar;
        int i = yrcVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    w3bVar = w3b.b;
                } else {
                    w3bVar = w3b.a;
                }
                n4e.i.b(w3bVar);
                k0();
            }
        } else {
            if (i == 10) {
                x3bVar = x3b.a;
            } else {
                x3bVar = x3b.b;
            }
            n4e.h.b(x3bVar);
            k0();
        }
        this.a.j3.O(true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    public final void k0() {
        v3b v3bVar = this.simpleActionBar;
        y3b y3bVar = v3bVar.n;
        if (y3bVar != null) {
            v3bVar.removeView(y3bVar);
            v3bVar.n = null;
            v3bVar.t();
            v3bVar.requestLayout();
        }
        this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null).a(this.e, false);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
