package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class kka extends ew5 {
    public eja e;
    public final zla f;

    public kka(zla zlaVar) {
        this.f = zlaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, xa9 xa9Var) {
        super.a(recyclerView, xa9Var);
        xa9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, xa9 xa9Var) {
        wla wlaVar;
        aa9 adapter = recyclerView.getAdapter();
        eja ejaVar = null;
        if (adapter instanceof wla) {
            wlaVar = (wla) adapter;
        } else {
            wlaVar = null;
        }
        if (l() && wlaVar != null && wlaVar.M(xa9Var.b())) {
            uka ukaVar = this.f.n0[0];
            if (ukaVar != null) {
                ejaVar = ukaVar.h;
            }
            this.e = ejaVar;
            if (ejaVar != null) {
                ejaVar.setItemAnimator(ukaVar.d);
            }
            return ew5.m(15, 0);
        }
        return ew5.m(0, 0);
    }

    @Override
    public final boolean l() {
        zla zlaVar = this.f;
        if (!zlaVar.F1) {
            aja ajaVar = zlaVar.c0;
            if (ajaVar == null || !ajaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2) {
        wla wlaVar;
        s8b s8bVar;
        ArrayList arrayList;
        aa9 adapter = recyclerView.getAdapter();
        if (adapter instanceof wla) {
            wlaVar = (wla) adapter;
        } else {
            wlaVar = null;
        }
        if (wlaVar == null || !wlaVar.M(xa9Var.b()) || !wlaVar.M(xa9Var2.b())) {
            return false;
        }
        int b = xa9Var.b();
        int b2 = xa9Var2.b();
        ArrayList arrayList2 = wlaVar.E;
        if (!wlaVar.h && (s8bVar = wlaVar.s) != null && b >= 0 && b < s8bVar.i.size() && b2 >= 0 && b2 < wlaVar.s.i.size()) {
            if (!(wlaVar.s instanceof m8b) && wlaVar.n <= 0) {
                arrayList = new ArrayList(wlaVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < wlaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((s67) wlaVar.s.i.get(i)).e1()));
                }
            }
            if (!wlaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                wlaVar.F = true;
            }
            s67 s67Var = (s67) wlaVar.s.i.get(b);
            s67 s67Var2 = (s67) wlaVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(s67Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(s67Var.e1()));
            wlaVar.s.C(arrayList, false);
            wlaVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(xa9 xa9Var, int i) {
        s8b s8bVar;
        ArrayList arrayList;
        boolean z;
        eja ejaVar = this.e;
        if (ejaVar != null && xa9Var != null) {
            ejaVar.g1(false);
        }
        eja ejaVar2 = this.e;
        if (i == 0) {
            if (ejaVar2 != null && (ejaVar2.getAdapter() instanceof wla)) {
                wla wlaVar = (wla) this.e.getAdapter();
                ArrayList arrayList2 = wlaVar.E;
                if (!wlaVar.h && (s8bVar = wlaVar.s) != null && wlaVar.F) {
                    if (!(s8bVar instanceof m8b) && wlaVar.n <= 0) {
                        arrayList = s8bVar.g;
                    } else {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < wlaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((s67) wlaVar.s.i.get(i2)).e1()));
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
                        wlaVar.s.C(arrayList, true);
                    }
                    wlaVar.F = false;
                }
            }
            eja ejaVar3 = this.e;
            if (ejaVar3 != null) {
                ejaVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (ejaVar2 != null) {
            ejaVar2.K0(false);
        }
        if (xa9Var != null) {
            xa9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(xa9 xa9Var) {
    }
}
