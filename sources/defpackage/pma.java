package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class pma extends kx5 {
    public jla e;
    public final foa f;

    public pma(foa foaVar) {
        this.f = foaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, zc9 zc9Var) {
        super.a(recyclerView, zc9Var);
        zc9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, zc9 zc9Var) {
        coa coaVar;
        cc9 adapter = recyclerView.getAdapter();
        jla jlaVar = null;
        if (adapter instanceof coa) {
            coaVar = (coa) adapter;
        } else {
            coaVar = null;
        }
        if (l() && coaVar != null && coaVar.M(zc9Var.b())) {
            zma zmaVar = this.f.n0[0];
            if (zmaVar != null) {
                jlaVar = zmaVar.h;
            }
            this.e = jlaVar;
            if (jlaVar != null) {
                jlaVar.setItemAnimator(zmaVar.d);
            }
            return kx5.m(15, 0);
        }
        return kx5.m(0, 0);
    }

    @Override
    public final boolean l() {
        foa foaVar = this.f;
        if (!foaVar.F1) {
            fla flaVar = foaVar.c0;
            if (flaVar == null || !flaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, zc9 zc9Var, zc9 zc9Var2) {
        coa coaVar;
        xab xabVar;
        ArrayList arrayList;
        cc9 adapter = recyclerView.getAdapter();
        if (adapter instanceof coa) {
            coaVar = (coa) adapter;
        } else {
            coaVar = null;
        }
        if (coaVar == null || !coaVar.M(zc9Var.b()) || !coaVar.M(zc9Var2.b())) {
            return false;
        }
        int b = zc9Var.b();
        int b2 = zc9Var2.b();
        ArrayList arrayList2 = coaVar.E;
        if (!coaVar.h && (xabVar = coaVar.s) != null && b >= 0 && b < xabVar.i.size() && b2 >= 0 && b2 < coaVar.s.i.size()) {
            if (!(coaVar.s instanceof rab) && coaVar.n <= 0) {
                arrayList = new ArrayList(coaVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < coaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((z77) coaVar.s.i.get(i)).e1()));
                }
            }
            if (!coaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                coaVar.F = true;
            }
            z77 z77Var = (z77) coaVar.s.i.get(b);
            z77 z77Var2 = (z77) coaVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(z77Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(z77Var.e1()));
            coaVar.s.C(arrayList, false);
            coaVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(zc9 zc9Var, int i) {
        xab xabVar;
        ArrayList arrayList;
        boolean z;
        jla jlaVar = this.e;
        if (jlaVar != null && zc9Var != null) {
            jlaVar.i1(false);
        }
        jla jlaVar2 = this.e;
        if (i == 0) {
            if (jlaVar2 != null && (jlaVar2.getAdapter() instanceof coa)) {
                coa coaVar = (coa) this.e.getAdapter();
                ArrayList arrayList2 = coaVar.E;
                if (!coaVar.h && (xabVar = coaVar.s) != null && coaVar.F) {
                    if (!(xabVar instanceof rab) && coaVar.n <= 0) {
                        arrayList = xabVar.g;
                    } else {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < coaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((z77) coaVar.s.i.get(i2)).e1()));
                        }
                    }
                    if (arrayList2.size() != arrayList.size()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            } else if (arrayList2.get(i3) != arrayList.get(i3)) {
                                z = true;
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (z) {
                        coaVar.s.C(arrayList, true);
                    }
                    coaVar.F = false;
                }
            }
            jla jlaVar3 = this.e;
            if (jlaVar3 != null) {
                jlaVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (jlaVar2 != null) {
            jlaVar2.M0(false);
        }
        if (zc9Var != null) {
            zc9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(zc9 zc9Var) {
    }
}
