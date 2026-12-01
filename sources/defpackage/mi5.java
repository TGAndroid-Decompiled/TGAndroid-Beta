package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class mi5 extends nec {
    public boolean e;

    @Override
    public final void Y(ArrayList arrayList, lec lecVar) {
        boolean z;
        boolean z2;
        boolean z3;
        jqa jqaVar = (jqa) hnd.j.a();
        iqa iqaVar = (iqa) hnd.k.a();
        arrayList.add(cdc.u(ue6.M0(2131749086, null)));
        cdc x = cdc.x(11, ue6.M0(2131749085, null));
        boolean z4 = false;
        if (jqaVar == jqa.b) {
            z = true;
        } else {
            z = false;
        }
        x.L(z);
        arrayList.add(x);
        cdc x2 = cdc.x(10, ue6.M0(2131749084, null));
        if (jqaVar == jqa.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        x2.L(z2);
        arrayList.add(x2);
        arrayList.add(cdc.C(ue6.M0(2131749083, null)));
        arrayList.add(cdc.u(ue6.M0(2131749079, null)));
        cdc x3 = cdc.x(20, ue6.M0(2131749078, null));
        if (iqaVar == iqa.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        x3.L(z3);
        arrayList.add(x3);
        cdc x4 = cdc.x(21, ue6.M0(2131749077, null));
        if (iqaVar == iqa.b) {
            z4 = true;
        }
        x4.L(z4);
        arrayList.add(x4);
        arrayList.add(cdc.C(null));
        arrayList.add(cdc.u(ue6.M0(2131749082, null)));
        cdc i = cdc.i(30, ue6.M0(2131749081, null));
        i.L(this.e);
        arrayList.add(i);
        arrayList.add(cdc.C(ue6.M0(2131749080, null)));
    }

    @Override
    public final CharSequence Z() {
        return ue6.M0(2131749076, null);
    }

    @Override
    public final void a0(cdc cdcVar, View view) {
        jqa jqaVar;
        iqa iqaVar;
        int i = cdcVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    iqaVar = iqa.b;
                } else {
                    iqaVar = iqa.a;
                }
                hnd.k.b(iqaVar);
                c0();
            }
        } else {
            if (i == 10) {
                jqaVar = jqa.a;
            } else {
                jqaVar = jqa.b;
            }
            hnd.j.b(jqaVar);
            c0();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean b0(cdc cdcVar, View view) {
        return false;
    }

    public final void c0() {
        hqa hqaVar = this.simpleActionBar;
        kqa kqaVar = hqaVar.n;
        if (kqaVar != null) {
            hqaVar.removeView(kqaVar);
            hqaVar.n = null;
            hqaVar.r();
            hqaVar.requestLayout();
        }
        this.simpleActionBar.C(1, ue6.M0(2131745666, null), null, null).a(this.e, false);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        c0();
        return this.fragmentView;
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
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
