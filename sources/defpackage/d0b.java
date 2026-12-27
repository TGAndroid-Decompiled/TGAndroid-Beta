package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class d0b extends b76 {
    public bza e;
    public final s1b f;

    public d0b(s1b s1bVar) {
        this.f = s1bVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, pp9 pp9Var) {
        super.a(recyclerView, pp9Var);
        pp9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, pp9 pp9Var) {
        p1b p1bVar;
        to9 adapter = recyclerView.getAdapter();
        bza bzaVar = null;
        if (adapter instanceof p1b) {
            p1bVar = (p1b) adapter;
        } else {
            p1bVar = null;
        }
        if (l() && p1bVar != null && p1bVar.M(pp9Var.b())) {
            o0b o0bVar = this.f.b0[0];
            if (o0bVar != null) {
                bzaVar = o0bVar.h;
            }
            this.e = bzaVar;
            if (bzaVar != null) {
                bzaVar.setItemAnimator(o0bVar.d);
            }
            return b76.m(15, 0);
        }
        return b76.m(0, 0);
    }

    @Override
    public final boolean l() {
        s1b s1bVar = this.f;
        if (!s1bVar.r1) {
            xya xyaVar = s1bVar.P;
            if (xyaVar == null || !xyaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2) {
        p1b p1bVar;
        fpb fpbVar;
        ArrayList arrayList;
        to9 adapter = recyclerView.getAdapter();
        if (adapter instanceof p1b) {
            p1bVar = (p1b) adapter;
        } else {
            p1bVar = null;
        }
        if (p1bVar == null || !p1bVar.M(pp9Var.b()) || !p1bVar.M(pp9Var2.b())) {
            return false;
        }
        int b = pp9Var.b();
        int b2 = pp9Var2.b();
        ArrayList arrayList2 = p1bVar.H;
        if (!p1bVar.h && (fpbVar = p1bVar.s) != null && b >= 0 && b < fpbVar.i.size() && b2 >= 0 && b2 < p1bVar.s.i.size()) {
            if (!(p1bVar.s instanceof zob) && p1bVar.n <= 0) {
                arrayList = new ArrayList(p1bVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < p1bVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((vh7) p1bVar.s.i.get(i)).i1()));
                }
            }
            if (!p1bVar.I) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                p1bVar.I = true;
            }
            vh7 vh7Var = (vh7) p1bVar.s.i.get(b);
            vh7 vh7Var2 = (vh7) p1bVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(vh7Var.i1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(vh7Var.i1()));
            p1bVar.s.C(arrayList, false);
            p1bVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(pp9 pp9Var, int i) {
        fpb fpbVar;
        ArrayList arrayList;
        boolean z;
        bza bzaVar = this.e;
        if (bzaVar != null && pp9Var != null) {
            bzaVar.j1(false);
        }
        bza bzaVar2 = this.e;
        if (i == 0) {
            if (bzaVar2 != null && (bzaVar2.getAdapter() instanceof p1b)) {
                p1b p1bVar = (p1b) this.e.getAdapter();
                ArrayList arrayList2 = p1bVar.H;
                if (!p1bVar.h && (fpbVar = p1bVar.s) != null && p1bVar.I) {
                    if (p1bVar.y) {
                        p1bVar.I = false;
                    } else {
                        if (!(fpbVar instanceof zob) && p1bVar.n <= 0) {
                            arrayList = fpbVar.g;
                        } else {
                            arrayList = new ArrayList();
                            for (int i2 = 0; i2 < p1bVar.s.i.size(); i2++) {
                                arrayList.add(Integer.valueOf(((vh7) p1bVar.s.i.get(i2)).i1()));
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
                            p1bVar.s.C(arrayList, true);
                        }
                        p1bVar.I = false;
                    }
                }
            }
            bza bzaVar3 = this.e;
            if (bzaVar3 != null) {
                bzaVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (bzaVar2 != null) {
            bzaVar2.P0(false);
        }
        if (pp9Var != null) {
            pp9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(pp9 pp9Var) {
    }
}
