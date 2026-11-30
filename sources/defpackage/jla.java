package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class jla extends mw5 {
    public dka e;
    public final yma f;

    public jla(yma ymaVar) {
        this.f = ymaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, ub9 ub9Var) {
        super.a(recyclerView, ub9Var);
        ub9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, ub9 ub9Var) {
        vma vmaVar;
        xa9 adapter = recyclerView.getAdapter();
        dka dkaVar = null;
        if (adapter instanceof vma) {
            vmaVar = (vma) adapter;
        } else {
            vmaVar = null;
        }
        if (l() && vmaVar != null && vmaVar.M(ub9Var.b())) {
            tla tlaVar = this.f.n0[0];
            if (tlaVar != null) {
                dkaVar = tlaVar.h;
            }
            this.e = dkaVar;
            if (dkaVar != null) {
                dkaVar.setItemAnimator(tlaVar.d);
            }
            return mw5.m(15, 0);
        }
        return mw5.m(0, 0);
    }

    @Override
    public final boolean l() {
        yma ymaVar = this.f;
        if (!ymaVar.F1) {
            zja zjaVar = ymaVar.c0;
            if (zjaVar == null || !zjaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2) {
        vma vmaVar;
        s9b s9bVar;
        ArrayList arrayList;
        xa9 adapter = recyclerView.getAdapter();
        if (adapter instanceof vma) {
            vmaVar = (vma) adapter;
        } else {
            vmaVar = null;
        }
        if (vmaVar == null || !vmaVar.M(ub9Var.b()) || !vmaVar.M(ub9Var2.b())) {
            return false;
        }
        int b = ub9Var.b();
        int b2 = ub9Var2.b();
        ArrayList arrayList2 = vmaVar.E;
        if (!vmaVar.h && (s9bVar = vmaVar.s) != null && b >= 0 && b < s9bVar.i.size() && b2 >= 0 && b2 < vmaVar.s.i.size()) {
            if (!(vmaVar.s instanceof m9b) && vmaVar.n <= 0) {
                arrayList = new ArrayList(vmaVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < vmaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((a77) vmaVar.s.i.get(i)).e1()));
                }
            }
            if (!vmaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                vmaVar.F = true;
            }
            a77 a77Var = (a77) vmaVar.s.i.get(b);
            a77 a77Var2 = (a77) vmaVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(a77Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(a77Var.e1()));
            vmaVar.s.C(arrayList, false);
            vmaVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(ub9 ub9Var, int i) {
        s9b s9bVar;
        ArrayList arrayList;
        boolean z;
        dka dkaVar = this.e;
        if (dkaVar != null && ub9Var != null) {
            dkaVar.h1(false);
        }
        dka dkaVar2 = this.e;
        if (i == 0) {
            if (dkaVar2 != null && (dkaVar2.getAdapter() instanceof vma)) {
                vma vmaVar = (vma) this.e.getAdapter();
                ArrayList arrayList2 = vmaVar.E;
                if (!vmaVar.h && (s9bVar = vmaVar.s) != null && vmaVar.F) {
                    if (!(s9bVar instanceof m9b) && vmaVar.n <= 0) {
                        arrayList = s9bVar.g;
                    } else {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < vmaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((a77) vmaVar.s.i.get(i2)).e1()));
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
                        vmaVar.s.C(arrayList, true);
                    }
                    vmaVar.F = false;
                }
            }
            dka dkaVar3 = this.e;
            if (dkaVar3 != null) {
                dkaVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (dkaVar2 != null) {
            dkaVar2.L0(false);
        }
        if (ub9Var != null) {
            ub9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(ub9 ub9Var) {
    }
}
