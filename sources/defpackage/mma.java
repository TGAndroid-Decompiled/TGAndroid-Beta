package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class mma extends kx5 {
    public gla e;
    public final coa f;

    public mma(coa coaVar) {
        this.f = coaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, vc9 vc9Var) {
        super.a(recyclerView, vc9Var);
        vc9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, vc9 vc9Var) {
        zna znaVar;
        yb9 adapter = recyclerView.getAdapter();
        gla glaVar = null;
        if (adapter instanceof zna) {
            znaVar = (zna) adapter;
        } else {
            znaVar = null;
        }
        if (l() && znaVar != null && znaVar.L(vc9Var.b())) {
            wma wmaVar = this.f.n0[0];
            if (wmaVar != null) {
                glaVar = wmaVar.h;
            }
            this.e = glaVar;
            if (glaVar != null) {
                glaVar.setItemAnimator(wmaVar.d);
            }
            return kx5.m(15, 0);
        }
        return kx5.m(0, 0);
    }

    @Override
    public final boolean l() {
        coa coaVar = this.f;
        if (!coaVar.F1) {
            cla claVar = coaVar.c0;
            if (claVar == null || !claVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vc9 vc9Var, vc9 vc9Var2) {
        zna znaVar;
        tab tabVar;
        ArrayList arrayList;
        yb9 adapter = recyclerView.getAdapter();
        if (adapter instanceof zna) {
            znaVar = (zna) adapter;
        } else {
            znaVar = null;
        }
        if (znaVar == null || !znaVar.L(vc9Var.b()) || !znaVar.L(vc9Var2.b())) {
            return false;
        }
        int b = vc9Var.b();
        int b2 = vc9Var2.b();
        ArrayList arrayList2 = znaVar.E;
        if (!znaVar.h && (tabVar = znaVar.s) != null && b >= 0 && b < tabVar.i.size() && b2 >= 0 && b2 < znaVar.s.i.size()) {
            if (!(znaVar.s instanceof nab) && znaVar.n <= 0) {
                arrayList = new ArrayList(znaVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < znaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((z77) znaVar.s.i.get(i)).e1()));
                }
            }
            if (!znaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                znaVar.F = true;
            }
            z77 z77Var = (z77) znaVar.s.i.get(b);
            z77 z77Var2 = (z77) znaVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(z77Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(z77Var.e1()));
            znaVar.s.C(arrayList, false);
            znaVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(vc9 vc9Var, int i) {
        tab tabVar;
        ArrayList arrayList;
        boolean z;
        gla glaVar = this.e;
        if (glaVar != null && vc9Var != null) {
            glaVar.i1(false);
        }
        gla glaVar2 = this.e;
        if (i == 0) {
            if (glaVar2 != null && (glaVar2.getAdapter() instanceof zna)) {
                zna znaVar = (zna) this.e.getAdapter();
                ArrayList arrayList2 = znaVar.E;
                if (!znaVar.h && (tabVar = znaVar.s) != null && znaVar.F) {
                    if (!(tabVar instanceof nab) && znaVar.n <= 0) {
                        arrayList = tabVar.g;
                    } else {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < znaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((z77) znaVar.s.i.get(i2)).e1()));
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
                        znaVar.s.C(arrayList, true);
                    }
                    znaVar.F = false;
                }
            }
            gla glaVar3 = this.e;
            if (glaVar3 != null) {
                glaVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (glaVar2 != null) {
            glaVar2.M0(false);
        }
        if (vc9Var != null) {
            vc9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(vc9 vc9Var) {
    }
}
