package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class gj5 extends mfc {
    public boolean e;

    @Override
    public final void Z(ArrayList arrayList, kfc kfcVar) {
        boolean z;
        boolean z2;
        boolean z3;
        cra craVar = (cra) kod.j.a();
        bra braVar = (bra) kod.k.a();
        arrayList.add(bec.v(of6.M0(2131749086, null)));
        bec y = bec.y(11, of6.M0(2131749085, null));
        boolean z4 = false;
        if (craVar == cra.b) {
            z = true;
        } else {
            z = false;
        }
        y.M(z);
        arrayList.add(y);
        bec y2 = bec.y(10, of6.M0(2131749084, null));
        if (craVar == cra.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.M(z2);
        arrayList.add(y2);
        arrayList.add(bec.D(of6.M0(2131749083, null)));
        arrayList.add(bec.v(of6.M0(2131749079, null)));
        bec y3 = bec.y(20, of6.M0(2131749078, null));
        if (braVar == bra.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.M(z3);
        arrayList.add(y3);
        bec y4 = bec.y(21, of6.M0(2131749077, null));
        if (braVar == bra.b) {
            z4 = true;
        }
        y4.M(z4);
        arrayList.add(y4);
        arrayList.add(bec.D(null));
        arrayList.add(bec.v(of6.M0(2131749082, null)));
        bec i = bec.i(30, of6.M0(2131749081, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(bec.D(of6.M0(2131749080, null)));
    }

    @Override
    public final CharSequence a0() {
        return of6.M0(2131749076, null);
    }

    @Override
    public final void b0(bec becVar, View view) {
        cra craVar;
        bra braVar;
        int i = becVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    braVar = bra.b;
                } else {
                    braVar = bra.a;
                }
                kod.k.b(braVar);
                d0();
            }
        } else {
            if (i == 10) {
                craVar = cra.a;
            } else {
                craVar = cra.b;
            }
            kod.j.b(craVar);
            d0();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean c0(bec becVar, View view) {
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
        ara araVar = this.simpleActionBar;
        dra draVar = araVar.n;
        if (draVar != null) {
            araVar.removeView(draVar);
            araVar.n = null;
            araVar.r();
            araVar.requestLayout();
        }
        this.simpleActionBar.B(1, of6.M0(2131745661, null), null, null).a(this.e, false);
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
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
