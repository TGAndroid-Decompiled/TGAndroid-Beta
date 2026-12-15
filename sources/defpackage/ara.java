package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ara extends w06 {
    public upa e;
    public final rsa f;

    public ara(rsa rsaVar) {
        this.f = rsaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, fh9 fh9Var) {
        super.a(recyclerView, fh9Var);
        fh9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, fh9 fh9Var) {
        osa osaVar;
        jg9 adapter = recyclerView.getAdapter();
        upa upaVar = null;
        if (adapter instanceof osa) {
            osaVar = (osa) adapter;
        } else {
            osaVar = null;
        }
        if (l() && osaVar != null && osaVar.M(fh9Var.b())) {
            lra lraVar = this.f.n0[0];
            if (lraVar != null) {
                upaVar = lraVar.h;
            }
            this.e = upaVar;
            if (upaVar != null) {
                upaVar.setItemAnimator(lraVar.d);
            }
            return w06.m(15, 0);
        }
        return w06.m(0, 0);
    }

    @Override
    public final boolean l() {
        rsa rsaVar = this.f;
        if (!rsaVar.F1) {
            qpa qpaVar = rsaVar.c0;
            if (qpaVar == null || !qpaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2) {
        osa osaVar;
        vfb vfbVar;
        ArrayList arrayList;
        jg9 adapter = recyclerView.getAdapter();
        if (adapter instanceof osa) {
            osaVar = (osa) adapter;
        } else {
            osaVar = null;
        }
        if (osaVar == null || !osaVar.M(fh9Var.b()) || !osaVar.M(fh9Var2.b())) {
            return false;
        }
        int b = fh9Var.b();
        int b2 = fh9Var2.b();
        ArrayList arrayList2 = osaVar.E;
        if (!osaVar.h && (vfbVar = osaVar.s) != null && b >= 0 && b < vfbVar.i.size() && b2 >= 0 && b2 < osaVar.s.i.size()) {
            if (!(osaVar.s instanceof pfb) && osaVar.n <= 0) {
                arrayList = new ArrayList(osaVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < osaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((bb7) osaVar.s.i.get(i)).f1()));
                }
            }
            if (!osaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                osaVar.F = true;
            }
            bb7 bb7Var = (bb7) osaVar.s.i.get(b);
            bb7 bb7Var2 = (bb7) osaVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(bb7Var.f1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(bb7Var.f1()));
            osaVar.s.C(arrayList, false);
            osaVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(fh9 fh9Var, int i) {
        vfb vfbVar;
        ArrayList arrayList;
        boolean z;
        upa upaVar = this.e;
        if (upaVar != null && fh9Var != null) {
            upaVar.i1(false);
        }
        upa upaVar2 = this.e;
        if (i == 0) {
            if (upaVar2 != null && (upaVar2.getAdapter() instanceof osa)) {
                osa osaVar = (osa) this.e.getAdapter();
                ArrayList arrayList2 = osaVar.E;
                if (!osaVar.h && (vfbVar = osaVar.s) != null && osaVar.F) {
                    if (osaVar.y) {
                        osaVar.F = false;
                    } else {
                        if (!(vfbVar instanceof pfb) && osaVar.n <= 0) {
                            arrayList = vfbVar.g;
                        } else {
                            arrayList = new ArrayList();
                            for (int i2 = 0; i2 < osaVar.s.i.size(); i2++) {
                                arrayList.add(Integer.valueOf(((bb7) osaVar.s.i.get(i2)).f1()));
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
                            osaVar.s.C(arrayList, true);
                        }
                        osaVar.F = false;
                    }
                }
            }
            upa upaVar3 = this.e;
            if (upaVar3 != null) {
                upaVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (upaVar2 != null) {
            upaVar2.O0(false);
        }
        if (fh9Var != null) {
            fh9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(fh9 fh9Var) {
    }
}
