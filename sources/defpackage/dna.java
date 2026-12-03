package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class dna extends ey5 {
    public xla e;
    public final toa f;

    public dna(toa toaVar) {
        this.f = toaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, od9 od9Var) {
        super.a(recyclerView, od9Var);
        od9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, od9 od9Var) {
        qoa qoaVar;
        rc9 adapter = recyclerView.getAdapter();
        xla xlaVar = null;
        if (adapter instanceof qoa) {
            qoaVar = (qoa) adapter;
        } else {
            qoaVar = null;
        }
        if (l() && qoaVar != null && qoaVar.M(od9Var.b())) {
            nna nnaVar = this.f.n0[0];
            if (nnaVar != null) {
                xlaVar = nnaVar.h;
            }
            this.e = xlaVar;
            if (xlaVar != null) {
                xlaVar.setItemAnimator(nnaVar.d);
            }
            return ey5.m(15, 0);
        }
        return ey5.m(0, 0);
    }

    @Override
    public final boolean l() {
        toa toaVar = this.f;
        if (!toaVar.F1) {
            tla tlaVar = toaVar.c0;
            if (tlaVar == null || !tlaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, od9 od9Var, od9 od9Var2) {
        qoa qoaVar;
        pbb pbbVar;
        ArrayList arrayList;
        rc9 adapter = recyclerView.getAdapter();
        if (adapter instanceof qoa) {
            qoaVar = (qoa) adapter;
        } else {
            qoaVar = null;
        }
        if (qoaVar == null || !qoaVar.M(od9Var.b()) || !qoaVar.M(od9Var2.b())) {
            return false;
        }
        int b = od9Var.b();
        int b2 = od9Var2.b();
        ArrayList arrayList2 = qoaVar.E;
        if (!qoaVar.h && (pbbVar = qoaVar.s) != null && b >= 0 && b < pbbVar.i.size() && b2 >= 0 && b2 < qoaVar.s.i.size()) {
            if (!(qoaVar.s instanceof jbb) && qoaVar.n <= 0) {
                arrayList = new ArrayList(qoaVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < qoaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((s87) qoaVar.s.i.get(i)).e1()));
                }
            }
            if (!qoaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                qoaVar.F = true;
            }
            s87 s87Var = (s87) qoaVar.s.i.get(b);
            s87 s87Var2 = (s87) qoaVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(s87Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(s87Var.e1()));
            qoaVar.s.C(arrayList, false);
            qoaVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(od9 od9Var, int i) {
        pbb pbbVar;
        ArrayList arrayList;
        boolean z;
        xla xlaVar = this.e;
        if (xlaVar != null && od9Var != null) {
            xlaVar.i1(false);
        }
        xla xlaVar2 = this.e;
        if (i == 0) {
            if (xlaVar2 != null && (xlaVar2.getAdapter() instanceof qoa)) {
                qoa qoaVar = (qoa) this.e.getAdapter();
                ArrayList arrayList2 = qoaVar.E;
                if (!qoaVar.h && (pbbVar = qoaVar.s) != null && qoaVar.F) {
                    if (!(pbbVar instanceof jbb) && qoaVar.n <= 0) {
                        arrayList = pbbVar.g;
                    } else {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < qoaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((s87) qoaVar.s.i.get(i2)).e1()));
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
                        qoaVar.s.C(arrayList, true);
                    }
                    qoaVar.F = false;
                }
            }
            xla xlaVar3 = this.e;
            if (xlaVar3 != null) {
                xlaVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (xlaVar2 != null) {
            xlaVar2.M0(false);
        }
        if (od9Var != null) {
            od9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(od9 od9Var) {
    }
}
