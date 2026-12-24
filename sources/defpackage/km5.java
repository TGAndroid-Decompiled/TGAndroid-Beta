package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class km5 extends lmc {
    public boolean e;

    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        boolean z;
        boolean z2;
        boolean z3;
        fxa fxaVar = (fxa) ewd.h.a();
        exa exaVar = (exa) ewd.i.a();
        arrayList.add(ykc.v(wi6.M0(2131749012, null)));
        ykc y = ykc.y(11, wi6.M0(2131749011, null));
        boolean z4 = false;
        if (fxaVar == fxa.b) {
            z = true;
        } else {
            z = false;
        }
        y.N(z);
        arrayList.add(y);
        ykc y2 = ykc.y(10, wi6.M0(2131749010, null));
        if (fxaVar == fxa.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.N(z2);
        arrayList.add(y2);
        arrayList.add(ykc.E(wi6.M0(2131749009, null)));
        arrayList.add(ykc.v(wi6.M0(2131749005, null)));
        ykc y3 = ykc.y(20, wi6.M0(2131749004, null));
        if (exaVar == exa.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.N(z3);
        arrayList.add(y3);
        ykc y4 = ykc.y(21, wi6.M0(2131749003, null));
        if (exaVar == exa.b) {
            z4 = true;
        }
        y4.N(z4);
        arrayList.add(y4);
        arrayList.add(ykc.E(null));
        arrayList.add(ykc.v(wi6.M0(2131749008, null)));
        ykc i = ykc.i(30, wi6.M0(2131749007, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(ykc.E(wi6.M0(2131749006, null)));
    }

    @Override
    public final CharSequence a0() {
        return wi6.M0(2131749002, null);
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
        fxa fxaVar;
        exa exaVar;
        int i = ykcVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    exaVar = exa.b;
                } else {
                    exaVar = exa.a;
                }
                ewd.i.b(exaVar);
                d0();
            }
        } else {
            if (i == 10) {
                fxaVar = fxa.a;
            } else {
                fxaVar = fxa.b;
            }
            ewd.h.b(fxaVar);
            d0();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        dxa dxaVar = this.simpleActionBar;
        gxa gxaVar = dxaVar.n;
        if (gxaVar != null) {
            dxaVar.removeView(gxaVar);
            dxaVar.n = null;
            dxaVar.r();
            dxaVar.requestLayout();
        }
        this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null).a(this.e, false);
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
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
