package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class lg5 extends ecc {
    public boolean e;

    @Override
    public final void X(ArrayList arrayList, ccc cccVar) {
        boolean z;
        boolean z2;
        boolean z3;
        xna xnaVar = (xna) mkd.j.a();
        wna wnaVar = (wna) mkd.k.a();
        arrayList.add(tac.u(sc6.M0(2131749086, null)));
        tac x = tac.x(11, sc6.M0(2131749085, null));
        boolean z4 = false;
        if (xnaVar == xna.b) {
            z = true;
        } else {
            z = false;
        }
        x.L(z);
        arrayList.add(x);
        tac x2 = tac.x(10, sc6.M0(2131749084, null));
        if (xnaVar == xna.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        x2.L(z2);
        arrayList.add(x2);
        arrayList.add(tac.C(sc6.M0(2131749083, null)));
        arrayList.add(tac.u(sc6.M0(2131749079, null)));
        tac x3 = tac.x(20, sc6.M0(2131749078, null));
        if (wnaVar == wna.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        x3.L(z3);
        arrayList.add(x3);
        tac x4 = tac.x(21, sc6.M0(2131749077, null));
        if (wnaVar == wna.b) {
            z4 = true;
        }
        x4.L(z4);
        arrayList.add(x4);
        arrayList.add(tac.C(null));
        arrayList.add(tac.u(sc6.M0(2131749082, null)));
        tac i = tac.i(30, sc6.M0(2131749081, null));
        i.L(this.e);
        arrayList.add(i);
        arrayList.add(tac.C(sc6.M0(2131749080, null)));
    }

    @Override
    public final CharSequence Y() {
        return sc6.M0(2131749076, null);
    }

    @Override
    public final void Z(tac tacVar, View view) {
        xna xnaVar;
        wna wnaVar;
        int i = tacVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    wnaVar = wna.b;
                } else {
                    wnaVar = wna.a;
                }
                mkd.k.b(wnaVar);
                b0();
            }
        } else {
            if (i == 10) {
                xnaVar = xna.a;
            } else {
                xnaVar = xna.b;
            }
            mkd.j.b(xnaVar);
            b0();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean a0(tac tacVar, View view) {
        return false;
    }

    public final void b0() {
        vna vnaVar = this.simpleActionBar;
        yna ynaVar = vnaVar.n;
        if (ynaVar != null) {
            vnaVar.removeView(ynaVar);
            vnaVar.n = null;
            vnaVar.l();
            vnaVar.requestLayout();
        }
        this.simpleActionBar.u(sc6.M0(2131745666, null)).a(this.e, false);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        b0();
        return this.fragmentView;
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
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
