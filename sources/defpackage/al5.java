package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class al5 extends dic {
    public boolean e;

    @Override
    public final void Z(ArrayList arrayList, bic bicVar) {
        boolean z;
        boolean z2;
        boolean z3;
        zta ztaVar = (zta) xqd.i.a();
        yta ytaVar = (yta) xqd.j.a();
        arrayList.add(sgc.v(kh6.M0(2131749078, null)));
        sgc y = sgc.y(11, kh6.M0(2131749077, null));
        boolean z4 = false;
        if (ztaVar == zta.b) {
            z = true;
        } else {
            z = false;
        }
        y.M(z);
        arrayList.add(y);
        sgc y2 = sgc.y(10, kh6.M0(2131749076, null));
        if (ztaVar == zta.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.M(z2);
        arrayList.add(y2);
        arrayList.add(sgc.D(kh6.M0(2131749075, null)));
        arrayList.add(sgc.v(kh6.M0(2131749071, null)));
        sgc y3 = sgc.y(20, kh6.M0(2131749070, null));
        if (ytaVar == yta.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.M(z3);
        arrayList.add(y3);
        sgc y4 = sgc.y(21, kh6.M0(2131749069, null));
        if (ytaVar == yta.b) {
            z4 = true;
        }
        y4.M(z4);
        arrayList.add(y4);
        arrayList.add(sgc.D(null));
        arrayList.add(sgc.v(kh6.M0(2131749074, null)));
        sgc i = sgc.i(30, kh6.M0(2131749073, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(sgc.D(kh6.M0(2131749072, null)));
    }

    @Override
    public final CharSequence a0() {
        return kh6.M0(2131749068, null);
    }

    @Override
    public final void b0(sgc sgcVar, View view) {
        zta ztaVar;
        yta ytaVar;
        int i = sgcVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    ytaVar = yta.b;
                } else {
                    ytaVar = yta.a;
                }
                xqd.j.b(ytaVar);
                d0();
            }
        } else {
            if (i == 10) {
                ztaVar = zta.a;
            } else {
                ztaVar = zta.b;
            }
            xqd.i.b(ztaVar);
            d0();
        }
        this.a.h3.O(true);
    }

    @Override
    public final boolean c0(sgc sgcVar, View view) {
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
        xta xtaVar = this.simpleActionBar;
        aua auaVar = xtaVar.n;
        if (auaVar != null) {
            xtaVar.removeView(auaVar);
            xtaVar.n = null;
            xtaVar.r();
            xtaVar.requestLayout();
        }
        this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null).a(this.e, false);
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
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
