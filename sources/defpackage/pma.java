package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class pma extends lx5 {
    public jla e;
    public final eoa f;

    public pma(eoa eoaVar) {
        this.f = eoaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, yc9 yc9Var) {
        super.a(recyclerView, yc9Var);
        yc9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, yc9 yc9Var) {
        boa boaVar;
        bc9 adapter = recyclerView.getAdapter();
        jla jlaVar = null;
        if (adapter instanceof boa) {
            boaVar = (boa) adapter;
        } else {
            boaVar = null;
        }
        if (l() && boaVar != null && boaVar.M(yc9Var.b())) {
            zma zmaVar = this.f.n0[0];
            if (zmaVar != null) {
                jlaVar = zmaVar.h;
            }
            this.e = jlaVar;
            if (jlaVar != null) {
                jlaVar.setItemAnimator(zmaVar.d);
            }
            return lx5.m(15, 0);
        }
        return lx5.m(0, 0);
    }

    @Override
    public final boolean l() {
        eoa eoaVar = this.f;
        if (!eoaVar.F1) {
            fla flaVar = eoaVar.c0;
            if (flaVar == null || !flaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2) {
        boa boaVar;
        wab wabVar;
        ArrayList arrayList;
        bc9 adapter = recyclerView.getAdapter();
        if (adapter instanceof boa) {
            boaVar = (boa) adapter;
        } else {
            boaVar = null;
        }
        if (boaVar == null || !boaVar.M(yc9Var.b()) || !boaVar.M(yc9Var2.b())) {
            return false;
        }
        int b = yc9Var.b();
        int b2 = yc9Var2.b();
        ArrayList arrayList2 = boaVar.E;
        if (!boaVar.h && (wabVar = boaVar.s) != null && b >= 0 && b < wabVar.i.size() && b2 >= 0 && b2 < boaVar.s.i.size()) {
            if (!(boaVar.s instanceof qab) && boaVar.n <= 0) {
                arrayList = new ArrayList(boaVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < boaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((a87) boaVar.s.i.get(i)).e1()));
                }
            }
            if (!boaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                boaVar.F = true;
            }
            a87 a87Var = (a87) boaVar.s.i.get(b);
            a87 a87Var2 = (a87) boaVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(a87Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(a87Var.e1()));
            boaVar.s.C(arrayList, false);
            boaVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(yc9 yc9Var, int i) {
        wab wabVar;
        ArrayList arrayList;
        boolean z;
        jla jlaVar = this.e;
        if (jlaVar != null && yc9Var != null) {
            jlaVar.i1(false);
        }
        jla jlaVar2 = this.e;
        if (i == 0) {
            if (jlaVar2 != null && (jlaVar2.getAdapter() instanceof boa)) {
                boa boaVar = (boa) this.e.getAdapter();
                ArrayList arrayList2 = boaVar.E;
                if (!boaVar.h && (wabVar = boaVar.s) != null && boaVar.F) {
                    if (!(wabVar instanceof qab) && boaVar.n <= 0) {
                        arrayList = wabVar.g;
                    } else {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < boaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((a87) boaVar.s.i.get(i2)).e1()));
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
                        boaVar.s.C(arrayList, true);
                    }
                    boaVar.F = false;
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
        if (yc9Var != null) {
            yc9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(yc9 yc9Var) {
    }
}
