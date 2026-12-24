package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class l0b extends j76 {
    public kza e;
    public final a2b f;

    public l0b(a2b a2bVar) {
        this.f = a2bVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, vp9 vp9Var) {
        super.a(recyclerView, vp9Var);
        vp9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, vp9 vp9Var) {
        x1b x1bVar;
        zo9 adapter = recyclerView.getAdapter();
        kza kzaVar = null;
        if (adapter instanceof x1b) {
            x1bVar = (x1b) adapter;
        } else {
            x1bVar = null;
        }
        if (l() && x1bVar != null && x1bVar.M(vp9Var.b())) {
            w0b w0bVar = this.f.b0[0];
            if (w0bVar != null) {
                kzaVar = w0bVar.h;
            }
            this.e = kzaVar;
            if (kzaVar != null) {
                kzaVar.setItemAnimator(w0bVar.d);
            }
            return j76.m(15, 0);
        }
        return j76.m(0, 0);
    }

    @Override
    public final boolean l() {
        a2b a2bVar = this.f;
        if (!a2bVar.r1) {
            gza gzaVar = a2bVar.P;
            if (gzaVar == null || !gzaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2) {
        x1b x1bVar;
        mpb mpbVar;
        ArrayList arrayList;
        zo9 adapter = recyclerView.getAdapter();
        if (adapter instanceof x1b) {
            x1bVar = (x1b) adapter;
        } else {
            x1bVar = null;
        }
        if (x1bVar == null || !x1bVar.M(vp9Var.b()) || !x1bVar.M(vp9Var2.b())) {
            return false;
        }
        int b = vp9Var.b();
        int b2 = vp9Var2.b();
        ArrayList arrayList2 = x1bVar.H;
        if (!x1bVar.h && (mpbVar = x1bVar.s) != null && b >= 0 && b < mpbVar.i.size() && b2 >= 0 && b2 < x1bVar.s.i.size()) {
            if (!(x1bVar.s instanceof gpb) && x1bVar.n <= 0) {
                arrayList = new ArrayList(x1bVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < x1bVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((fi7) x1bVar.s.i.get(i)).i1()));
                }
            }
            if (!x1bVar.I) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                x1bVar.I = true;
            }
            fi7 fi7Var = (fi7) x1bVar.s.i.get(b);
            fi7 fi7Var2 = (fi7) x1bVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(fi7Var.i1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(fi7Var.i1()));
            x1bVar.s.C(arrayList, false);
            x1bVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(vp9 vp9Var, int i) {
        mpb mpbVar;
        ArrayList arrayList;
        boolean z;
        kza kzaVar = this.e;
        if (kzaVar != null && vp9Var != null) {
            kzaVar.j1(false);
        }
        kza kzaVar2 = this.e;
        if (i == 0) {
            if (kzaVar2 != null && (kzaVar2.getAdapter() instanceof x1b)) {
                x1b x1bVar = (x1b) this.e.getAdapter();
                ArrayList arrayList2 = x1bVar.H;
                if (!x1bVar.h && (mpbVar = x1bVar.s) != null && x1bVar.I) {
                    if (x1bVar.y) {
                        x1bVar.I = false;
                    } else {
                        if (!(mpbVar instanceof gpb) && x1bVar.n <= 0) {
                            arrayList = mpbVar.g;
                        } else {
                            arrayList = new ArrayList();
                            for (int i2 = 0; i2 < x1bVar.s.i.size(); i2++) {
                                arrayList.add(Integer.valueOf(((fi7) x1bVar.s.i.get(i2)).i1()));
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
                            x1bVar.s.C(arrayList, true);
                        }
                        x1bVar.I = false;
                    }
                }
            }
            kza kzaVar3 = this.e;
            if (kzaVar3 != null) {
                kzaVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (kzaVar2 != null) {
            kzaVar2.P0(false);
        }
        if (vp9Var != null) {
            vp9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(vp9 vp9Var) {
    }
}
