package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class npa extends xz5 {
    public hoa e;
    public final era f;

    public npa(era eraVar) {
        this.f = eraVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, zf9 zf9Var) {
        super.a(recyclerView, zf9Var);
        zf9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, zf9 zf9Var) {
        bra braVar;
        df9 adapter = recyclerView.getAdapter();
        hoa hoaVar = null;
        if (adapter instanceof bra) {
            braVar = (bra) adapter;
        } else {
            braVar = null;
        }
        if (l() && braVar != null && braVar.M(zf9Var.b())) {
            ypa ypaVar = this.f.n0[0];
            if (ypaVar != null) {
                hoaVar = ypaVar.h;
            }
            this.e = hoaVar;
            if (hoaVar != null) {
                hoaVar.setItemAnimator(ypaVar.d);
            }
            return xz5.m(15, 0);
        }
        return xz5.m(0, 0);
    }

    @Override
    public final boolean l() {
        era eraVar = this.f;
        if (!eraVar.F1) {
            doa doaVar = eraVar.c0;
            if (doaVar == null || !doaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2) {
        bra braVar;
        feb febVar;
        ArrayList arrayList;
        df9 adapter = recyclerView.getAdapter();
        if (adapter instanceof bra) {
            braVar = (bra) adapter;
        } else {
            braVar = null;
        }
        if (braVar == null || !braVar.M(zf9Var.b()) || !braVar.M(zf9Var2.b())) {
            return false;
        }
        int b = zf9Var.b();
        int b2 = zf9Var2.b();
        ArrayList arrayList2 = braVar.E;
        if (!braVar.h && (febVar = braVar.s) != null && b >= 0 && b < febVar.i.size() && b2 >= 0 && b2 < braVar.s.i.size()) {
            if (!(braVar.s instanceof zdb) && braVar.n <= 0) {
                arrayList = new ArrayList(braVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < braVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((ca7) braVar.s.i.get(i)).f1()));
                }
            }
            if (!braVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                braVar.F = true;
            }
            ca7 ca7Var = (ca7) braVar.s.i.get(b);
            ca7 ca7Var2 = (ca7) braVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(ca7Var.f1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(ca7Var.f1()));
            braVar.s.C(arrayList, false);
            braVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(zf9 zf9Var, int i) {
        feb febVar;
        ArrayList arrayList;
        boolean z;
        hoa hoaVar = this.e;
        if (hoaVar != null && zf9Var != null) {
            hoaVar.i1(false);
        }
        hoa hoaVar2 = this.e;
        if (i == 0) {
            if (hoaVar2 != null && (hoaVar2.getAdapter() instanceof bra)) {
                bra braVar = (bra) this.e.getAdapter();
                ArrayList arrayList2 = braVar.E;
                if (!braVar.h && (febVar = braVar.s) != null && braVar.F) {
                    if (braVar.y) {
                        braVar.F = false;
                    } else {
                        if (!(febVar instanceof zdb) && braVar.n <= 0) {
                            arrayList = febVar.g;
                        } else {
                            arrayList = new ArrayList();
                            for (int i2 = 0; i2 < braVar.s.i.size(); i2++) {
                                arrayList.add(Integer.valueOf(((ca7) braVar.s.i.get(i2)).f1()));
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
                            braVar.s.C(arrayList, true);
                        }
                        braVar.F = false;
                    }
                }
            }
            hoa hoaVar3 = this.e;
            if (hoaVar3 != null) {
                hoaVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (hoaVar2 != null) {
            hoaVar2.N0(false);
        }
        if (zf9Var != null) {
            zf9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(zf9 zf9Var) {
    }
}
