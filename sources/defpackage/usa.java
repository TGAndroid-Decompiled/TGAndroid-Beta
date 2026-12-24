package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class usa extends j16 {
    public tra e;
    public final kua f;

    public usa(kua kuaVar) {
        this.f = kuaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, cj9 cj9Var) {
        super.a(recyclerView, cj9Var);
        cj9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, cj9 cj9Var) {
        hua huaVar;
        gi9 adapter = recyclerView.getAdapter();
        tra traVar = null;
        if (adapter instanceof hua) {
            huaVar = (hua) adapter;
        } else {
            huaVar = null;
        }
        if (l() && huaVar != null && huaVar.M(cj9Var.b())) {
            gta gtaVar = this.f.V[0];
            if (gtaVar != null) {
                traVar = gtaVar.h;
            }
            this.e = traVar;
            if (traVar != null) {
                traVar.setItemAnimator(gtaVar.d);
            }
            return j16.m(15, 0);
        }
        return j16.m(0, 0);
    }

    @Override
    public final boolean l() {
        kua kuaVar = this.f;
        if (!kuaVar.o1) {
            pra praVar = kuaVar.M;
            if (praVar == null || !praVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2) {
        hua huaVar;
        rhb rhbVar;
        ArrayList arrayList;
        gi9 adapter = recyclerView.getAdapter();
        if (adapter instanceof hua) {
            huaVar = (hua) adapter;
        } else {
            huaVar = null;
        }
        if (huaVar == null || !huaVar.M(cj9Var.b()) || !huaVar.M(cj9Var2.b())) {
            return false;
        }
        int b = cj9Var.b();
        int b2 = cj9Var2.b();
        ArrayList arrayList2 = huaVar.E;
        if (!huaVar.h && (rhbVar = huaVar.s) != null && b >= 0 && b < rhbVar.i.size() && b2 >= 0 && b2 < huaVar.s.i.size()) {
            if (!(huaVar.s instanceof lhb) && huaVar.n <= 0) {
                arrayList = new ArrayList(huaVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < huaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((fc7) huaVar.s.i.get(i)).i1()));
                }
            }
            if (!huaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                huaVar.F = true;
            }
            fc7 fc7Var = (fc7) huaVar.s.i.get(b);
            fc7 fc7Var2 = (fc7) huaVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(fc7Var.i1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(fc7Var.i1()));
            huaVar.s.C(arrayList, false);
            huaVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(cj9 cj9Var, int i) {
        rhb rhbVar;
        ArrayList arrayList;
        boolean z;
        tra traVar = this.e;
        if (traVar != null && cj9Var != null) {
            traVar.j1(false);
        }
        tra traVar2 = this.e;
        if (i == 0) {
            if (traVar2 != null && (traVar2.getAdapter() instanceof hua)) {
                hua huaVar = (hua) this.e.getAdapter();
                ArrayList arrayList2 = huaVar.E;
                if (!huaVar.h && (rhbVar = huaVar.s) != null && huaVar.F) {
                    if (huaVar.y) {
                        huaVar.F = false;
                    } else {
                        if (!(rhbVar instanceof lhb) && huaVar.n <= 0) {
                            arrayList = rhbVar.g;
                        } else {
                            arrayList = new ArrayList();
                            for (int i2 = 0; i2 < huaVar.s.i.size(); i2++) {
                                arrayList.add(Integer.valueOf(((fc7) huaVar.s.i.get(i2)).i1()));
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
                            huaVar.s.C(arrayList, true);
                        }
                        huaVar.F = false;
                    }
                }
            }
            tra traVar3 = this.e;
            if (traVar3 != null) {
                traVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (traVar2 != null) {
            traVar2.P0(false);
        }
        if (cj9Var != null) {
            cj9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(cj9 cj9Var) {
    }
}
