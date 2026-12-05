package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class qj5 extends chc {
    public boolean e;

    @Override
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        boolean z;
        boolean z2;
        boolean z3;
        psa psaVar = (psa) aqd.j.a();
        osa osaVar = (osa) aqd.k.a();
        arrayList.add(rfc.v(ag6.M0(2131749086, null)));
        rfc y = rfc.y(11, ag6.M0(2131749085, null));
        boolean z4 = false;
        if (psaVar == psa.b) {
            z = true;
        } else {
            z = false;
        }
        y.M(z);
        arrayList.add(y);
        rfc y2 = rfc.y(10, ag6.M0(2131749084, null));
        if (psaVar == psa.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.M(z2);
        arrayList.add(y2);
        arrayList.add(rfc.D(ag6.M0(2131749083, null)));
        arrayList.add(rfc.v(ag6.M0(2131749079, null)));
        rfc y3 = rfc.y(20, ag6.M0(2131749078, null));
        if (osaVar == osa.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.M(z3);
        arrayList.add(y3);
        rfc y4 = rfc.y(21, ag6.M0(2131749077, null));
        if (osaVar == osa.b) {
            z4 = true;
        }
        y4.M(z4);
        arrayList.add(y4);
        arrayList.add(rfc.D(null));
        arrayList.add(rfc.v(ag6.M0(2131749082, null)));
        rfc i = rfc.i(30, ag6.M0(2131749081, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(rfc.D(ag6.M0(2131749080, null)));
    }

    @Override
    public final CharSequence a0() {
        return ag6.M0(2131749076, null);
    }

    @Override
    public final void b0(rfc rfcVar, View view) {
        psa psaVar;
        osa osaVar;
        int i = rfcVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    osaVar = osa.b;
                } else {
                    osaVar = osa.a;
                }
                aqd.k.b(osaVar);
                d0();
            }
        } else {
            if (i == 10) {
                psaVar = psa.a;
            } else {
                psaVar = psa.b;
            }
            aqd.j.b(psaVar);
            d0();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        nsa nsaVar = this.simpleActionBar;
        qsa qsaVar = nsaVar.n;
        if (qsaVar != null) {
            nsaVar.removeView(qsaVar);
            nsaVar.n = null;
            nsaVar.r();
            nsaVar.requestLayout();
        }
        this.simpleActionBar.C(1, ag6.M0(2131745618, null), null, null).a(this.e, false);
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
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
