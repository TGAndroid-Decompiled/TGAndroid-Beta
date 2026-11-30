package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class hh4 extends mw5 {
    public final byte e = 0;
    public final Runnable f = new xw3(this, (byte) 22);
    public final Object g;

    public hh4(FiltersSetupActivity filtersSetupActivity) {
        this.g = filtersSetupActivity;
    }

    @Override
    public final void a(RecyclerView recyclerView, ub9 ub9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, ub9Var);
                View view = ub9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, ub9Var);
                View view2 = ub9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof ii4) {
                    ((ii4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, ub9 ub9Var) {
        switch (this.e) {
            case 0:
                ih4 ih4Var = (ih4) this.g;
                if (ef7.s1(wec.t0).M3() && (!ih4Var.n || (ub9Var.b() == 0 && ((eh4) ih4Var.h.get(0)).e && !wec.h(wec.t0).p()))) {
                    return mw5.m(0, 0);
                }
                return mw5.m(12, 0);
            default:
                if (ub9Var.f != 2) {
                    return mw5.m(0, 0);
                }
                return mw5.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((ih4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2) {
        ke7 ke7Var;
        ke7 ke7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (ef7.s1(wec.t0).M3() && ((ub9Var.b() == 0 || ub9Var2.b() == 0) && !wec.h(wec.t0).p())) {
                    return false;
                }
                s20 s20Var = ((ih4) obj).J;
                int b2 = ub9Var.b();
                int b3 = ub9Var2.b();
                ih4 ih4Var = (ih4) s20Var.e;
                ArrayList arrayList = ih4Var.h;
                SparseIntArray sparseIntArray = ih4Var.m0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList T0 = ef7.s1(wec.t0).T0();
                    ke7 ke7Var3 = (ke7) T0.get(b2);
                    ke7 ke7Var4 = (ke7) T0.get(b3);
                    int i = ke7Var3.f;
                    ke7Var3.f = ke7Var4.f;
                    ke7Var4.f = i;
                    T0.set(b2, ke7Var4);
                    T0.set(b3, ke7Var3);
                    eh4 eh4Var = (eh4) arrayList.get(b2);
                    eh4 eh4Var2 = (eh4) arrayList.get(b3);
                    int i2 = eh4Var.a;
                    eh4Var.a = eh4Var2.a;
                    eh4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    ih4Var.K.m(eh4Var2.a, eh4Var.a);
                    int i4 = ih4Var.L;
                    if (i4 == b2) {
                        ih4Var.L = b3;
                        ih4Var.M = eh4Var.a;
                    } else if (i4 == b3) {
                        ih4Var.L = b2;
                        ih4Var.M = eh4Var2.a;
                    }
                    int i5 = ih4Var.s0;
                    if (i5 == b2) {
                        ih4Var.s0 = b3;
                        ih4Var.t0 = eh4Var.a;
                    } else if (i5 == b3) {
                        ih4Var.s0 = b2;
                        ih4Var.t0 = eh4Var2.a;
                    }
                    arrayList.set(b2, eh4Var2);
                    arrayList.set(b3, eh4Var);
                    ih4Var.o();
                    ih4Var.E = true;
                    ih4Var.G.setItemAnimator(ih4Var.u0);
                    s20Var.j(b2, b3);
                }
                return true;
            default:
                if (ub9Var.f != ub9Var2.f) {
                    return false;
                }
                mi4 mi4Var = ((FiltersSetupActivity) obj).b;
                int b4 = ub9Var.b();
                int b5 = ub9Var2.b();
                FiltersSetupActivity filtersSetupActivity = mi4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    ki4 ki4Var = (ki4) arrayList2.get(b4);
                    ki4 ki4Var2 = (ki4) arrayList2.get(b5);
                    if (ki4Var != null && ki4Var2 != null && (ke7Var = ki4Var.d) != null && (ke7Var2 = ki4Var2.d) != null) {
                        int i7 = ke7Var.f;
                        ke7Var.f = ke7Var2.f;
                        ke7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().G0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, ki4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, ki4Var.d);
                        } catch (Exception unused) {
                        }
                        filtersSetupActivity.e = true;
                        filtersSetupActivity.f0(true);
                    }
                }
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, ub9Var, ub9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(ub9 ub9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                xw3 xw3Var = (xw3) runnable;
                ih4 ih4Var = (ih4) obj;
                if (i != 0) {
                    ih4Var.G.L0(false);
                    ub9Var.a.setPressed(true);
                    vsb.h(ih4Var.d0, ih4Var.a, ub9Var.a);
                } else {
                    hl.r(xw3Var);
                    hl.e3(xw3Var, 320L);
                }
                if (ub9Var != null) {
                    View view = ub9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                xw3 xw3Var2 = (xw3) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.L0(false);
                    ub9Var.a.setPressed(true);
                } else {
                    hl.r(xw3Var2);
                    hl.e3(xw3Var2, 320L);
                }
                if (ub9Var != null) {
                    View view2 = ub9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof ii4) {
                        ii4 ii4Var = (ii4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        ii4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(ub9 ub9Var) {
        byte b = this.e;
    }

    public hh4(ih4 ih4Var) {
        this.g = ih4Var;
    }

    private final void v(ub9 ub9Var) {
    }

    private final void w(ub9 ub9Var) {
    }

    private final void u(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2, int i, int i2, int i3) {
    }
}
