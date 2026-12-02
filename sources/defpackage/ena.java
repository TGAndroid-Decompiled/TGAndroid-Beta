package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ena extends fy5 {
    public yla e;
    public final uoa f;

    public ena(uoa uoaVar) {
        this.f = uoaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, pd9 pd9Var) {
        super.a(recyclerView, pd9Var);
        pd9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, pd9 pd9Var) {
        roa roaVar;
        sc9 adapter = recyclerView.getAdapter();
        yla ylaVar = null;
        if (adapter instanceof roa) {
            roaVar = (roa) adapter;
        } else {
            roaVar = null;
        }
        if (l() && roaVar != null && roaVar.M(pd9Var.b())) {
            ona onaVar = this.f.n0[0];
            if (onaVar != null) {
                ylaVar = onaVar.h;
            }
            this.e = ylaVar;
            if (ylaVar != null) {
                ylaVar.setItemAnimator(onaVar.d);
            }
            return fy5.m(15, 0);
        }
        return fy5.m(0, 0);
    }

    @Override
    public final boolean l() {
        uoa uoaVar = this.f;
        if (!uoaVar.F1) {
            ula ulaVar = uoaVar.c0;
            if (ulaVar == null || !ulaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2) {
        roa roaVar;
        qbb qbbVar;
        ArrayList arrayList;
        sc9 adapter = recyclerView.getAdapter();
        if (adapter instanceof roa) {
            roaVar = (roa) adapter;
        } else {
            roaVar = null;
        }
        if (roaVar == null || !roaVar.M(pd9Var.b()) || !roaVar.M(pd9Var2.b())) {
            return false;
        }
        int b = pd9Var.b();
        int b2 = pd9Var2.b();
        ArrayList arrayList2 = roaVar.E;
        if (!roaVar.h && (qbbVar = roaVar.s) != null && b >= 0 && b < qbbVar.i.size() && b2 >= 0 && b2 < roaVar.s.i.size()) {
            if (!(roaVar.s instanceof kbb) && roaVar.n <= 0) {
                arrayList = new ArrayList(roaVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < roaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((t87) roaVar.s.i.get(i)).e1()));
                }
            }
            if (!roaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                roaVar.F = true;
            }
            t87 t87Var = (t87) roaVar.s.i.get(b);
            t87 t87Var2 = (t87) roaVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(t87Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(t87Var.e1()));
            roaVar.s.C(arrayList, false);
            roaVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(pd9 pd9Var, int i) {
        qbb qbbVar;
        ArrayList arrayList;
        boolean z;
        yla ylaVar = this.e;
        if (ylaVar != null && pd9Var != null) {
            ylaVar.i1(false);
        }
        yla ylaVar2 = this.e;
        if (i == 0) {
            if (ylaVar2 != null && (ylaVar2.getAdapter() instanceof roa)) {
                roa roaVar = (roa) this.e.getAdapter();
                ArrayList arrayList2 = roaVar.E;
                if (!roaVar.h && (qbbVar = roaVar.s) != null && roaVar.F) {
                    if (!(qbbVar instanceof kbb) && roaVar.n <= 0) {
                        arrayList = qbbVar.g;
                    } else {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < roaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((t87) roaVar.s.i.get(i2)).e1()));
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
                        roaVar.s.C(arrayList, true);
                    }
                    roaVar.F = false;
                }
            }
            yla ylaVar3 = this.e;
            if (ylaVar3 != null) {
                ylaVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (ylaVar2 != null) {
            ylaVar2.M0(false);
        }
        if (pd9Var != null) {
            pd9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(pd9 pd9Var) {
    }
}
