package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.ProfileActivity;
public final class bl4 extends k16 {
    public final byte e;
    public Object f;
    public final Object g;

    public bl4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new al4(this, (byte) 5);
    }

    public static voc v(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof q45) {
            return ((q45) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, ci9 ci9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, ci9Var);
                View view = ci9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, ci9Var);
                View view2 = ci9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof am4) {
                    ((am4) view2).setDragging(false);
                    return;
                }
                return;
            case 2:
                super.a(recyclerView, ci9Var);
                ci9Var.a.setPressed(false);
                return;
            default:
                super.a(recyclerView, ci9Var);
                ci9Var.a.setPressed(false);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, ci9 ci9Var) {
        lsa lsaVar;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                cl4 cl4Var = (cl4) obj;
                if (mk7.w1(t9f.w0).R3() && (!cl4Var.n || (ci9Var.b() == 0 && ((xk4) cl4Var.h.get(0)).e && !t9f.h(t9f.w0).p()))) {
                    return k16.m(0, 0);
                }
                return k16.m(12, 0);
            case 1:
                if (ci9Var.f != 2) {
                    return k16.m(0, 0);
                }
                return k16.m(3, 0);
            case 2:
                if (u(v(ci9Var))) {
                    return k16.m(15, 0);
                }
                return k16.m(0, 0);
            default:
                gh9 adapter = recyclerView.getAdapter();
                kqa kqaVar = null;
                if (adapter instanceof lsa) {
                    lsaVar = (lsa) adapter;
                } else {
                    lsaVar = null;
                }
                if (l() && lsaVar != null && lsaVar.M(ci9Var.b())) {
                    lra lraVar = ((nsa) obj).b0[0];
                    if (lraVar != null) {
                        kqaVar = lraVar.h;
                    }
                    this.f = kqaVar;
                    if (kqaVar != null) {
                        kqaVar.setItemAnimator(lraVar.d);
                    }
                    return k16.m(15, 0);
                }
                return k16.m(0, 0);
        }
    }

    @Override
    public final boolean k() {
        switch (this.e) {
            case 2:
                return ((i49) this.g).h;
            default:
                return super.k();
        }
    }

    @Override
    public final boolean l() {
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                return ((cl4) obj).n;
            case 1:
                return true;
            case 2:
                return ((i49) obj).h;
            default:
                nsa nsaVar = (nsa) obj;
                if (nsaVar.r1) {
                    return true;
                }
                gqa gqaVar = nsaVar.P;
                if (gqaVar != null && gqaVar.f) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ci9 ci9Var, ci9 ci9Var2) {
        sj7 sj7Var;
        sj7 sj7Var2;
        o49 o49Var;
        lsa lsaVar;
        pfb pfbVar;
        ArrayList arrayList;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (mk7.w1(t9f.w0).R3() && ((ci9Var.b() == 0 || ci9Var2.b() == 0) && !t9f.h(t9f.w0).p())) {
                    return false;
                }
                n82 n82Var = ((cl4) obj).M;
                int b2 = ci9Var.b();
                int b3 = ci9Var2.b();
                cl4 cl4Var = (cl4) n82Var.e;
                ArrayList arrayList2 = cl4Var.h;
                SparseIntArray sparseIntArray = cl4Var.p0;
                int size = arrayList2.size();
                if (b2 < 0 || b3 < 0 || b2 >= size || b3 >= size) {
                    return true;
                }
                ArrayList V0 = mk7.w1(t9f.w0).V0();
                sj7 sj7Var3 = (sj7) V0.get(b2);
                sj7 sj7Var4 = (sj7) V0.get(b3);
                int i = sj7Var3.f;
                sj7Var3.f = sj7Var4.f;
                sj7Var4.f = i;
                V0.set(b2, sj7Var4);
                V0.set(b3, sj7Var3);
                xk4 xk4Var = (xk4) arrayList2.get(b2);
                xk4 xk4Var2 = (xk4) arrayList2.get(b3);
                int i2 = xk4Var.a;
                xk4Var.a = xk4Var2.a;
                xk4Var2.a = i2;
                int i3 = sparseIntArray.get(b2);
                sparseIntArray.put(b2, sparseIntArray.get(b3));
                sparseIntArray.put(b3, i3);
                cl4Var.N.j(xk4Var2.a, xk4Var.a);
                int i4 = cl4Var.O;
                if (i4 == b2) {
                    cl4Var.O = b3;
                    cl4Var.P = xk4Var.a;
                } else if (i4 == b3) {
                    cl4Var.O = b2;
                    cl4Var.P = xk4Var2.a;
                }
                int i5 = cl4Var.v0;
                if (i5 == b2) {
                    cl4Var.v0 = b3;
                    cl4Var.w0 = xk4Var.a;
                } else if (i5 == b3) {
                    cl4Var.v0 = b2;
                    cl4Var.w0 = xk4Var2.a;
                }
                arrayList2.set(b2, xk4Var2);
                arrayList2.set(b3, xk4Var);
                cl4Var.o();
                cl4Var.H = true;
                cl4Var.J.setItemAnimator(cl4Var.x0);
                n82Var.j(b2, b3);
                return true;
            case 1:
                if (ci9Var.f != ci9Var2.f) {
                    return false;
                }
                em4 em4Var = ((FiltersSetupActivity) obj).b;
                int b4 = ci9Var.b();
                int b5 = ci9Var2.b();
                FiltersSetupActivity filtersSetupActivity = em4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList3 = filtersSetupActivity.n;
                if (b4 < i6 || b5 < i6) {
                    return true;
                }
                cm4 cm4Var = (cm4) arrayList3.get(b4);
                cm4 cm4Var2 = (cm4) arrayList3.get(b5);
                if (cm4Var == null || cm4Var2 == null || (sj7Var = cm4Var.d) == null || (sj7Var2 = cm4Var2.d) == null) {
                    return true;
                }
                int i7 = sj7Var.f;
                sj7Var.f = sj7Var2.f;
                sj7Var2.f = i7;
                ArrayList arrayList4 = filtersSetupActivity.getMessagesController().L0;
                try {
                    arrayList4.set(b4 - filtersSetupActivity.r, cm4Var2.d);
                    arrayList4.set(b5 - filtersSetupActivity.r, cm4Var.d);
                } catch (Exception unused) {
                }
                filtersSetupActivity.e = true;
                filtersSetupActivity.o0(true);
                return true;
            case 2:
                eqa eqaVar = (eqa) this.f;
                i49 i49Var = (i49) obj;
                xa xaVar = i49Var.f;
                if (i49Var.e != null && i49Var.h && u(v(ci9Var)) && u(v(ci9Var2))) {
                    int b6 = ci9Var.b();
                    int b7 = ci9Var2.b();
                    int indexOf = i49Var.e.l.indexOf(v(ci9Var));
                    int indexOf2 = i49Var.e.l.indexOf(v(ci9Var2));
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        boolean z = i49Var.d;
                        y6b y6bVar = i49Var.e;
                        if (z) {
                            y6bVar.o(indexOf, indexOf2);
                            eqaVar.e.o(i49Var.e.d);
                        } else {
                            if (y6bVar.q == null) {
                                y6bVar.q = y6bVar.i();
                            }
                            y6bVar.o(indexOf, indexOf2);
                        }
                        xaVar.j3.j(b6, b7);
                        xaVar.j3.T();
                        if (i49Var.d) {
                            HashMap hashMap = l49.d0;
                            eqaVar.f(true);
                        }
                        e eVar = eqaVar.a;
                        if (!(eVar instanceof ProfileActivity) || (o49Var = ((ProfileActivity) eVar).z0) == null) {
                            return true;
                        }
                        o49Var.c();
                        return true;
                    }
                }
                return false;
            default:
                gh9 adapter = recyclerView.getAdapter();
                if (adapter instanceof lsa) {
                    lsaVar = (lsa) adapter;
                } else {
                    lsaVar = null;
                }
                if (lsaVar == null || !lsaVar.M(ci9Var.b()) || !lsaVar.M(ci9Var2.b())) {
                    return false;
                }
                int b8 = ci9Var.b();
                int b9 = ci9Var2.b();
                ArrayList arrayList5 = lsaVar.H;
                if (lsaVar.h || (pfbVar = lsaVar.s) == null || b8 < 0 || b8 >= pfbVar.i.size() || b9 < 0 || b9 >= lsaVar.s.i.size()) {
                    return true;
                }
                if (!(lsaVar.s instanceof jfb) && lsaVar.n <= 0) {
                    arrayList = new ArrayList(lsaVar.s.g);
                } else {
                    arrayList = new ArrayList();
                    for (int i8 = 0; i8 < lsaVar.s.i.size(); i8++) {
                        arrayList.add(Integer.valueOf(((dc7) lsaVar.s.i.get(i8)).j1()));
                    }
                }
                if (!lsaVar.I) {
                    arrayList5.clear();
                    arrayList5.addAll(arrayList);
                    lsaVar.I = true;
                }
                dc7 dc7Var = (dc7) lsaVar.s.i.get(b8);
                dc7 dc7Var2 = (dc7) lsaVar.s.i.get(b9);
                arrayList.remove(Integer.valueOf(dc7Var.j1()));
                arrayList.add(Utilities.j(b9, arrayList.size(), 0), Integer.valueOf(dc7Var.j1()));
                lsaVar.s.C(arrayList, false);
                lsaVar.j(b8, b9);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, ci9 ci9Var, ci9 ci9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, ci9Var, ci9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(ci9 ci9Var, int i) {
        pfb pfbVar;
        ArrayList arrayList;
        boolean z;
        byte b = this.e;
        Object obj = this.g;
        Boolean bool = null;
        boolean z2 = false;
        switch (b) {
            case 0:
                al4 al4Var = (al4) this.f;
                cl4 cl4Var = (cl4) obj;
                if (i != 0) {
                    cl4Var.J.P0(false);
                    ci9Var.a.setPressed(true);
                    ane.h(cl4Var.g0, cl4Var.a, ci9Var.a);
                } else {
                    nm.r(al4Var);
                    nm.i3(al4Var, 320L);
                }
                if (ci9Var != null) {
                    View view = ci9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            case 1:
                al4 al4Var2 = (al4) this.f;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.P0(false);
                    ci9Var.a.setPressed(true);
                } else {
                    nm.r(al4Var2);
                    nm.i3(al4Var2, 320L);
                }
                if (ci9Var != null) {
                    View view2 = ci9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof am4) {
                        am4 am4Var = (am4) view2;
                        if (i == 2) {
                            z2 = true;
                        }
                        am4Var.setDragging(z2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                if (i != 0) {
                    xa xaVar = ((i49) obj).f;
                    if (xaVar != null) {
                        xaVar.P0(false);
                    }
                    if (ci9Var != null) {
                        ci9Var.a.setPressed(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                kqa kqaVar = (kqa) this.f;
                if (kqaVar != null && ci9Var != null) {
                    kqaVar.j1(false);
                }
                kqa kqaVar2 = (kqa) this.f;
                if (i == 0) {
                    if (kqaVar2 != null && (kqaVar2.getAdapter() instanceof lsa)) {
                        lsa lsaVar = (lsa) ((kqa) this.f).getAdapter();
                        ArrayList arrayList2 = lsaVar.H;
                        if (!lsaVar.h && (pfbVar = lsaVar.s) != null && lsaVar.I) {
                            if (lsaVar.y) {
                                lsaVar.I = false;
                            } else {
                                if (!(pfbVar instanceof jfb) && lsaVar.n <= 0) {
                                    arrayList = pfbVar.g;
                                } else {
                                    arrayList = new ArrayList();
                                    for (int i2 = 0; i2 < lsaVar.s.i.size(); i2++) {
                                        arrayList.add(Integer.valueOf(((dc7) lsaVar.s.i.get(i2)).j1()));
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
                                        if (i3 < arrayList2.size()) {
                                            if (arrayList2.get(i3) != arrayList.get(i3)) {
                                                z = true;
                                            } else {
                                                i3++;
                                            }
                                        }
                                    }
                                }
                                if (z) {
                                    lsaVar.s.C(arrayList, true);
                                }
                                lsaVar.I = false;
                            }
                        }
                    }
                    kqa kqaVar3 = (kqa) this.f;
                    if (kqaVar3 != null) {
                        kqaVar3.setItemAnimator(null);
                        return;
                    }
                    return;
                }
                if (kqaVar2 != null) {
                    kqaVar2.P0(false);
                }
                if (ci9Var != null) {
                    ci9Var.a.setPressed(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(ci9 ci9Var) {
        byte b = this.e;
    }

    public final boolean u(voc vocVar) {
        i49 i49Var = (i49) this.g;
        if (i49Var.h) {
            if (i49Var.e == ((eqa) this.f).d) {
                if (vocVar == null || !vocVar.pinned_to_top) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public bl4(i49 i49Var, eqa eqaVar) {
        this.e = (byte) 2;
        this.g = i49Var;
        this.f = eqaVar;
    }

    public bl4(nsa nsaVar) {
        this.e = (byte) 3;
        this.g = nsaVar;
    }

    public bl4(cl4 cl4Var) {
        this.e = (byte) 0;
        this.g = cl4Var;
        this.f = new al4(this, (byte) 0);
    }

    private final void A(ci9 ci9Var) {
    }

    private final void x(ci9 ci9Var) {
    }

    private final void y(ci9 ci9Var) {
    }

    private final void z(ci9 ci9Var) {
    }

    private final void w(RecyclerView recyclerView, ci9 ci9Var, ci9 ci9Var2, int i, int i2, int i3) {
    }
}
