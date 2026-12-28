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
public final class al4 extends j16 {
    public final byte e;
    public Object f;
    public final Object g;

    public al4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new zk4(this, (byte) 5);
    }

    public static dmc v(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof p45) {
            return ((p45) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, kg9 kg9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, kg9Var);
                View view = kg9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, kg9Var);
                View view2 = kg9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof zl4) {
                    ((zl4) view2).setDragging(false);
                    return;
                }
                return;
            case 2:
                super.a(recyclerView, kg9Var);
                kg9Var.a.setPressed(false);
                return;
            default:
                super.a(recyclerView, kg9Var);
                kg9Var.a.setPressed(false);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, kg9 kg9Var) {
        sqa sqaVar;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                bl4 bl4Var = (bl4) obj;
                if (gj7.w1(b6f.w0).T3() && (!bl4Var.n || (kg9Var.b() == 0 && ((wk4) bl4Var.h.get(0)).e && !b6f.h(b6f.w0).p()))) {
                    return j16.m(0, 0);
                }
                return j16.m(12, 0);
            case 1:
                if (kg9Var.f != 2) {
                    return j16.m(0, 0);
                }
                return j16.m(3, 0);
            case 2:
                if (u(v(kg9Var))) {
                    return j16.m(15, 0);
                }
                return j16.m(0, 0);
            default:
                of9 adapter = recyclerView.getAdapter();
                roa roaVar = null;
                if (adapter instanceof sqa) {
                    sqaVar = (sqa) adapter;
                } else {
                    sqaVar = null;
                }
                if (l() && sqaVar != null && sqaVar.M(kg9Var.b())) {
                    spa spaVar = ((uqa) obj).b0[0];
                    if (spaVar != null) {
                        roaVar = spaVar.h;
                    }
                    this.f = roaVar;
                    if (roaVar != null) {
                        roaVar.setItemAnimator(spaVar.d);
                    }
                    return j16.m(15, 0);
                }
                return j16.m(0, 0);
        }
    }

    @Override
    public final boolean k() {
        switch (this.e) {
            case 2:
                return ((q29) this.g).h;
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
                return ((bl4) obj).n;
            case 1:
                return true;
            case 2:
                return ((q29) obj).h;
            default:
                uqa uqaVar = (uqa) obj;
                if (uqaVar.r1) {
                    return true;
                }
                noa noaVar = uqaVar.P;
                if (noaVar != null && noaVar.f) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, kg9 kg9Var, kg9 kg9Var2) {
        ni7 ni7Var;
        ni7 ni7Var2;
        w29 w29Var;
        sqa sqaVar;
        wdb wdbVar;
        ArrayList arrayList;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (gj7.w1(b6f.w0).T3() && ((kg9Var.b() == 0 || kg9Var2.b() == 0) && !b6f.h(b6f.w0).p())) {
                    return false;
                }
                m82 m82Var = ((bl4) obj).M;
                int b2 = kg9Var.b();
                int b3 = kg9Var2.b();
                bl4 bl4Var = (bl4) m82Var.e;
                ArrayList arrayList2 = bl4Var.h;
                SparseIntArray sparseIntArray = bl4Var.p0;
                int size = arrayList2.size();
                if (b2 < 0 || b3 < 0 || b2 >= size || b3 >= size) {
                    return true;
                }
                ArrayList V0 = gj7.w1(b6f.w0).V0();
                ni7 ni7Var3 = (ni7) V0.get(b2);
                ni7 ni7Var4 = (ni7) V0.get(b3);
                int i = ni7Var3.f;
                ni7Var3.f = ni7Var4.f;
                ni7Var4.f = i;
                V0.set(b2, ni7Var4);
                V0.set(b3, ni7Var3);
                wk4 wk4Var = (wk4) arrayList2.get(b2);
                wk4 wk4Var2 = (wk4) arrayList2.get(b3);
                int i2 = wk4Var.a;
                wk4Var.a = wk4Var2.a;
                wk4Var2.a = i2;
                int i3 = sparseIntArray.get(b2);
                sparseIntArray.put(b2, sparseIntArray.get(b3));
                sparseIntArray.put(b3, i3);
                bl4Var.N.j(wk4Var2.a, wk4Var.a);
                int i4 = bl4Var.O;
                if (i4 == b2) {
                    bl4Var.O = b3;
                    bl4Var.P = wk4Var.a;
                } else if (i4 == b3) {
                    bl4Var.O = b2;
                    bl4Var.P = wk4Var2.a;
                }
                int i5 = bl4Var.v0;
                if (i5 == b2) {
                    bl4Var.v0 = b3;
                    bl4Var.w0 = wk4Var.a;
                } else if (i5 == b3) {
                    bl4Var.v0 = b2;
                    bl4Var.w0 = wk4Var2.a;
                }
                arrayList2.set(b2, wk4Var2);
                arrayList2.set(b3, wk4Var);
                bl4Var.o();
                bl4Var.H = true;
                bl4Var.J.setItemAnimator(bl4Var.x0);
                m82Var.j(b2, b3);
                return true;
            case 1:
                if (kg9Var.f != kg9Var2.f) {
                    return false;
                }
                dm4 dm4Var = ((FiltersSetupActivity) obj).b;
                int b4 = kg9Var.b();
                int b5 = kg9Var2.b();
                FiltersSetupActivity filtersSetupActivity = dm4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList3 = filtersSetupActivity.n;
                if (b4 < i6 || b5 < i6) {
                    return true;
                }
                bm4 bm4Var = (bm4) arrayList3.get(b4);
                bm4 bm4Var2 = (bm4) arrayList3.get(b5);
                if (bm4Var == null || bm4Var2 == null || (ni7Var = bm4Var.d) == null || (ni7Var2 = bm4Var2.d) == null) {
                    return true;
                }
                int i7 = ni7Var.f;
                ni7Var.f = ni7Var2.f;
                ni7Var2.f = i7;
                ArrayList arrayList4 = filtersSetupActivity.getMessagesController().L0;
                try {
                    arrayList4.set(b4 - filtersSetupActivity.r, bm4Var2.d);
                    arrayList4.set(b5 - filtersSetupActivity.r, bm4Var.d);
                } catch (Exception unused) {
                }
                filtersSetupActivity.e = true;
                filtersSetupActivity.o0(true);
                return true;
            case 2:
                loa loaVar = (loa) this.f;
                q29 q29Var = (q29) obj;
                xa xaVar = q29Var.f;
                if (q29Var.e != null && q29Var.h && u(v(kg9Var)) && u(v(kg9Var2))) {
                    int b6 = kg9Var.b();
                    int b7 = kg9Var2.b();
                    int indexOf = q29Var.e.l.indexOf(v(kg9Var));
                    int indexOf2 = q29Var.e.l.indexOf(v(kg9Var2));
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        boolean z = q29Var.d;
                        f5b f5bVar = q29Var.e;
                        if (z) {
                            f5bVar.o(indexOf, indexOf2);
                            loaVar.e.o(q29Var.e.d);
                        } else {
                            if (f5bVar.q == null) {
                                f5bVar.q = f5bVar.i();
                            }
                            f5bVar.o(indexOf, indexOf2);
                        }
                        xaVar.j3.j(b6, b7);
                        xaVar.j3.T();
                        if (q29Var.d) {
                            HashMap hashMap = t29.d0;
                            loaVar.f(true);
                        }
                        e eVar = loaVar.a;
                        if (!(eVar instanceof ProfileActivity) || (w29Var = ((ProfileActivity) eVar).z0) == null) {
                            return true;
                        }
                        w29Var.c();
                        return true;
                    }
                }
                return false;
            default:
                of9 adapter = recyclerView.getAdapter();
                if (adapter instanceof sqa) {
                    sqaVar = (sqa) adapter;
                } else {
                    sqaVar = null;
                }
                if (sqaVar == null || !sqaVar.M(kg9Var.b()) || !sqaVar.M(kg9Var2.b())) {
                    return false;
                }
                int b8 = kg9Var.b();
                int b9 = kg9Var2.b();
                ArrayList arrayList5 = sqaVar.H;
                if (sqaVar.h || (wdbVar = sqaVar.s) == null || b8 < 0 || b8 >= wdbVar.i.size() || b9 < 0 || b9 >= sqaVar.s.i.size()) {
                    return true;
                }
                if (!(sqaVar.s instanceof qdb) && sqaVar.n <= 0) {
                    arrayList = new ArrayList(sqaVar.s.g);
                } else {
                    arrayList = new ArrayList();
                    for (int i8 = 0; i8 < sqaVar.s.i.size(); i8++) {
                        arrayList.add(Integer.valueOf(((xa7) sqaVar.s.i.get(i8)).j1()));
                    }
                }
                if (!sqaVar.I) {
                    arrayList5.clear();
                    arrayList5.addAll(arrayList);
                    sqaVar.I = true;
                }
                xa7 xa7Var = (xa7) sqaVar.s.i.get(b8);
                xa7 xa7Var2 = (xa7) sqaVar.s.i.get(b9);
                arrayList.remove(Integer.valueOf(xa7Var.j1()));
                arrayList.add(Utilities.j(b9, arrayList.size(), 0), Integer.valueOf(xa7Var.j1()));
                sqaVar.s.C(arrayList, false);
                sqaVar.j(b8, b9);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, kg9 kg9Var, kg9 kg9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, kg9Var, kg9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(kg9 kg9Var, int i) {
        wdb wdbVar;
        ArrayList arrayList;
        boolean z;
        byte b = this.e;
        Object obj = this.g;
        Boolean bool = null;
        boolean z2 = false;
        switch (b) {
            case 0:
                zk4 zk4Var = (zk4) this.f;
                bl4 bl4Var = (bl4) obj;
                if (i != 0) {
                    bl4Var.J.P0(false);
                    kg9Var.a.setPressed(true);
                    cke.h(bl4Var.g0, bl4Var.a, kg9Var.a);
                } else {
                    nm.r(zk4Var);
                    nm.i3(zk4Var, 320L);
                }
                if (kg9Var != null) {
                    View view = kg9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            case 1:
                zk4 zk4Var2 = (zk4) this.f;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.P0(false);
                    kg9Var.a.setPressed(true);
                } else {
                    nm.r(zk4Var2);
                    nm.i3(zk4Var2, 320L);
                }
                if (kg9Var != null) {
                    View view2 = kg9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof zl4) {
                        zl4 zl4Var = (zl4) view2;
                        if (i == 2) {
                            z2 = true;
                        }
                        zl4Var.setDragging(z2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                if (i != 0) {
                    xa xaVar = ((q29) obj).f;
                    if (xaVar != null) {
                        xaVar.P0(false);
                    }
                    if (kg9Var != null) {
                        kg9Var.a.setPressed(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                roa roaVar = (roa) this.f;
                if (roaVar != null && kg9Var != null) {
                    roaVar.j1(false);
                }
                roa roaVar2 = (roa) this.f;
                if (i == 0) {
                    if (roaVar2 != null && (roaVar2.getAdapter() instanceof sqa)) {
                        sqa sqaVar = (sqa) ((roa) this.f).getAdapter();
                        ArrayList arrayList2 = sqaVar.H;
                        if (!sqaVar.h && (wdbVar = sqaVar.s) != null && sqaVar.I) {
                            if (sqaVar.y) {
                                sqaVar.I = false;
                            } else {
                                if (!(wdbVar instanceof qdb) && sqaVar.n <= 0) {
                                    arrayList = wdbVar.g;
                                } else {
                                    arrayList = new ArrayList();
                                    for (int i2 = 0; i2 < sqaVar.s.i.size(); i2++) {
                                        arrayList.add(Integer.valueOf(((xa7) sqaVar.s.i.get(i2)).j1()));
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
                                    sqaVar.s.C(arrayList, true);
                                }
                                sqaVar.I = false;
                            }
                        }
                    }
                    roa roaVar3 = (roa) this.f;
                    if (roaVar3 != null) {
                        roaVar3.setItemAnimator(null);
                        return;
                    }
                    return;
                }
                if (roaVar2 != null) {
                    roaVar2.P0(false);
                }
                if (kg9Var != null) {
                    kg9Var.a.setPressed(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(kg9 kg9Var) {
        byte b = this.e;
    }

    public final boolean u(dmc dmcVar) {
        q29 q29Var = (q29) this.g;
        if (q29Var.h) {
            if (q29Var.e == ((loa) this.f).d) {
                if (dmcVar == null || !dmcVar.pinned_to_top) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public al4(q29 q29Var, loa loaVar) {
        this.e = (byte) 2;
        this.g = q29Var;
        this.f = loaVar;
    }

    public al4(uqa uqaVar) {
        this.e = (byte) 3;
        this.g = uqaVar;
    }

    public al4(bl4 bl4Var) {
        this.e = (byte) 0;
        this.g = bl4Var;
        this.f = new zk4(this, (byte) 0);
    }

    private final void A(kg9 kg9Var) {
    }

    private final void x(kg9 kg9Var) {
    }

    private final void y(kg9 kg9Var) {
    }

    private final void z(kg9 kg9Var) {
    }

    private final void w(RecyclerView recyclerView, kg9 kg9Var, kg9 kg9Var2, int i, int i2, int i3) {
    }
}
