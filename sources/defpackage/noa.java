package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class noa extends qy5 {
    public hna e;
    public final bqa f;

    public noa(bqa bqaVar) {
        this.f = bqaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, ue9 ue9Var) {
        super.a(recyclerView, ue9Var);
        ue9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, ue9 ue9Var) {
        ypa ypaVar;
        yd9 adapter = recyclerView.getAdapter();
        hna hnaVar = null;
        if (adapter instanceof ypa) {
            ypaVar = (ypa) adapter;
        } else {
            ypaVar = null;
        }
        if (l() && ypaVar != null && ypaVar.M(ue9Var.b())) {
            xoa xoaVar = this.f.n0[0];
            if (xoaVar != null) {
                hnaVar = xoaVar.h;
            }
            this.e = hnaVar;
            if (hnaVar != null) {
                hnaVar.setItemAnimator(xoaVar.d);
            }
            return qy5.m(15, 0);
        }
        return qy5.m(0, 0);
    }

    @Override
    public final boolean l() {
        bqa bqaVar = this.f;
        if (!bqaVar.F1) {
            dna dnaVar = bqaVar.c0;
            if (dnaVar == null || !dnaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2) {
        ypa ypaVar;
        fdb fdbVar;
        ArrayList arrayList;
        yd9 adapter = recyclerView.getAdapter();
        if (adapter instanceof ypa) {
            ypaVar = (ypa) adapter;
        } else {
            ypaVar = null;
        }
        if (ypaVar == null || !ypaVar.M(ue9Var.b()) || !ypaVar.M(ue9Var2.b())) {
            return false;
        }
        int b = ue9Var.b();
        int b2 = ue9Var2.b();
        ArrayList arrayList2 = ypaVar.E;
        if (!ypaVar.h && (fdbVar = ypaVar.s) != null && b >= 0 && b < fdbVar.i.size() && b2 >= 0 && b2 < ypaVar.s.i.size()) {
            if (!(ypaVar.s instanceof zcb) && ypaVar.n <= 0) {
                arrayList = new ArrayList(ypaVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < ypaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((e97) ypaVar.s.i.get(i)).f1()));
                }
            }
            if (!ypaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                ypaVar.F = true;
            }
            e97 e97Var = (e97) ypaVar.s.i.get(b);
            e97 e97Var2 = (e97) ypaVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(e97Var.f1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(e97Var.f1()));
            ypaVar.s.C(arrayList, false);
            ypaVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(ue9 ue9Var, int i) {
        fdb fdbVar;
        ArrayList arrayList;
        boolean z;
        hna hnaVar = this.e;
        if (hnaVar != null && ue9Var != null) {
            hnaVar.h1(false);
        }
        hna hnaVar2 = this.e;
        if (i == 0) {
            if (hnaVar2 != null && (hnaVar2.getAdapter() instanceof ypa)) {
                ypa ypaVar = (ypa) this.e.getAdapter();
                ArrayList arrayList2 = ypaVar.E;
                if (!ypaVar.h && (fdbVar = ypaVar.s) != null && ypaVar.F) {
                    if (ypaVar.y) {
                        ypaVar.F = false;
                    } else {
                        if (!(fdbVar instanceof zcb) && ypaVar.n <= 0) {
                            arrayList = fdbVar.g;
                        } else {
                            arrayList = new ArrayList();
                            for (int i2 = 0; i2 < ypaVar.s.i.size(); i2++) {
                                arrayList.add(Integer.valueOf(((e97) ypaVar.s.i.get(i2)).f1()));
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
                            ypaVar.s.C(arrayList, true);
                        }
                        ypaVar.F = false;
                    }
                }
            }
            hna hnaVar3 = this.e;
            if (hnaVar3 != null) {
                hnaVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (hnaVar2 != null) {
            hnaVar2.M0(false);
        }
        if (ue9Var != null) {
            ue9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(ue9 ue9Var) {
    }
}
