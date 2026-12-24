package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class bk4 extends j16 {
    public final byte e = 0;
    public final Runnable f = new nz3(this, (byte) 23);
    public final Object g;

    public bk4(FiltersSetupActivity filtersSetupActivity) {
        this.g = filtersSetupActivity;
    }

    @Override
    public final void a(RecyclerView recyclerView, cj9 cj9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, cj9Var);
                View view = cj9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, cj9Var);
                View view2 = cj9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof bl4) {
                    ((bl4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, cj9 cj9Var) {
        switch (this.e) {
            case 0:
                ck4 ck4Var = (ck4) this.g;
                if (pk7.u1(znc.t0).P3() && (!ck4Var.n || (cj9Var.b() == 0 && ((yj4) ck4Var.h.get(0)).e && !znc.h(znc.t0).p()))) {
                    return j16.m(0, 0);
                }
                return j16.m(12, 0);
            default:
                if (cj9Var.f != 2) {
                    return j16.m(0, 0);
                }
                return j16.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((ck4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2) {
        vj7 vj7Var;
        vj7 vj7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (pk7.u1(znc.t0).P3() && ((cj9Var.b() == 0 || cj9Var2.b() == 0) && !znc.h(znc.t0).p())) {
                    return false;
                }
                o82 o82Var = ((ck4) obj).J;
                int b2 = cj9Var.b();
                int b3 = cj9Var2.b();
                ck4 ck4Var = (ck4) o82Var.e;
                ArrayList arrayList = ck4Var.h;
                SparseIntArray sparseIntArray = ck4Var.m0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList T0 = pk7.u1(znc.t0).T0();
                    vj7 vj7Var3 = (vj7) T0.get(b2);
                    vj7 vj7Var4 = (vj7) T0.get(b3);
                    int i = vj7Var3.f;
                    vj7Var3.f = vj7Var4.f;
                    vj7Var4.f = i;
                    T0.set(b2, vj7Var4);
                    T0.set(b3, vj7Var3);
                    yj4 yj4Var = (yj4) arrayList.get(b2);
                    yj4 yj4Var2 = (yj4) arrayList.get(b3);
                    int i2 = yj4Var.a;
                    yj4Var.a = yj4Var2.a;
                    yj4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    ck4Var.K.Z(yj4Var2.a, yj4Var.a);
                    int i4 = ck4Var.L;
                    if (i4 == b2) {
                        ck4Var.L = b3;
                        ck4Var.M = yj4Var.a;
                    } else if (i4 == b3) {
                        ck4Var.L = b2;
                        ck4Var.M = yj4Var2.a;
                    }
                    int i5 = ck4Var.s0;
                    if (i5 == b2) {
                        ck4Var.s0 = b3;
                        ck4Var.t0 = yj4Var.a;
                    } else if (i5 == b3) {
                        ck4Var.s0 = b2;
                        ck4Var.t0 = yj4Var2.a;
                    }
                    arrayList.set(b2, yj4Var2);
                    arrayList.set(b3, yj4Var);
                    ck4Var.o();
                    ck4Var.E = true;
                    ck4Var.G.setItemAnimator(ck4Var.u0);
                    o82Var.j(b2, b3);
                }
                return true;
            default:
                if (cj9Var.f != cj9Var2.f) {
                    return false;
                }
                fl4 fl4Var = ((FiltersSetupActivity) obj).b;
                int b4 = cj9Var.b();
                int b5 = cj9Var2.b();
                FiltersSetupActivity filtersSetupActivity = fl4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    dl4 dl4Var = (dl4) arrayList2.get(b4);
                    dl4 dl4Var2 = (dl4) arrayList2.get(b5);
                    if (dl4Var != null && dl4Var2 != null && (vj7Var = dl4Var.d) != null && (vj7Var2 = dl4Var2.d) != null) {
                        int i7 = vj7Var.f;
                        vj7Var.f = vj7Var2.f;
                        vj7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().I0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, dl4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, dl4Var.d);
                        } catch (Exception unused) {
                        }
                        filtersSetupActivity.e = true;
                        filtersSetupActivity.g0(true);
                    }
                }
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, cj9Var, cj9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(cj9 cj9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                nz3 nz3Var = (nz3) runnable;
                ck4 ck4Var = (ck4) obj;
                if (i != 0) {
                    ck4Var.G.P0(false);
                    cj9Var.a.setPressed(true);
                    r1c.h(ck4Var.d0, ck4Var.a, cj9Var.a);
                } else {
                    bm.r(nz3Var);
                    bm.h3(nz3Var, 320L);
                }
                if (cj9Var != null) {
                    View view = cj9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                nz3 nz3Var2 = (nz3) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.P0(false);
                    cj9Var.a.setPressed(true);
                } else {
                    bm.r(nz3Var2);
                    bm.h3(nz3Var2, 320L);
                }
                if (cj9Var != null) {
                    View view2 = cj9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof bl4) {
                        bl4 bl4Var = (bl4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        bl4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(cj9 cj9Var) {
        byte b = this.e;
    }

    public bk4(ck4 ck4Var) {
        this.g = ck4Var;
    }

    private final void v(cj9 cj9Var) {
    }

    private final void w(cj9 cj9Var) {
    }

    private final void u(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2, int i, int i2, int i3) {
    }
}
