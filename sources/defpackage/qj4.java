package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class qj4 extends zz5 {
    public final byte e;
    public final Runnable f;
    public final Object g;

    public qj4(rj4 rj4Var) {
        this.e = (byte) 0;
        this.g = rj4Var;
        this.f = new ux3(this, (byte) 27);
    }

    @Override
    public final void a(RecyclerView recyclerView, ig9 ig9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, ig9Var);
                View view = ig9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, ig9Var);
                View view2 = ig9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof qk4) {
                    ((qk4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, ig9 ig9Var) {
        switch (this.e) {
            case 0:
                rj4 rj4Var = (rj4) this.g;
                if (xi7.s1(njc.t0).N3() && (!rj4Var.n || (ig9Var.b() == 0 && ((nj4) rj4Var.h.get(0)).e && !njc.h(njc.t0).p()))) {
                    return zz5.m(0, 0);
                }
                return zz5.m(12, 0);
            default:
                if (ig9Var.f != 2) {
                    return zz5.m(0, 0);
                }
                return zz5.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((rj4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2) {
        di7 di7Var;
        di7 di7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (xi7.s1(njc.t0).N3() && ((ig9Var.b() == 0 || ig9Var2.b() == 0) && !njc.h(njc.t0).p())) {
                    return false;
                }
                a40 a40Var = ((rj4) obj).J;
                int b2 = ig9Var.b();
                int b3 = ig9Var2.b();
                rj4 rj4Var = (rj4) a40Var.e;
                ArrayList arrayList = rj4Var.h;
                SparseIntArray sparseIntArray = rj4Var.m0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList T0 = xi7.s1(njc.t0).T0();
                    di7 di7Var3 = (di7) T0.get(b2);
                    di7 di7Var4 = (di7) T0.get(b3);
                    int i = di7Var3.f;
                    di7Var3.f = di7Var4.f;
                    di7Var4.f = i;
                    T0.set(b2, di7Var4);
                    T0.set(b3, di7Var3);
                    nj4 nj4Var = (nj4) arrayList.get(b2);
                    nj4 nj4Var2 = (nj4) arrayList.get(b3);
                    int i2 = nj4Var.a;
                    nj4Var.a = nj4Var2.a;
                    nj4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    rj4Var.K.z(nj4Var2.a, nj4Var.a);
                    int i4 = rj4Var.L;
                    if (i4 == b2) {
                        rj4Var.L = b3;
                        rj4Var.M = nj4Var.a;
                    } else if (i4 == b3) {
                        rj4Var.L = b2;
                        rj4Var.M = nj4Var2.a;
                    }
                    int i5 = rj4Var.s0;
                    if (i5 == b2) {
                        rj4Var.s0 = b3;
                        rj4Var.t0 = nj4Var.a;
                    } else if (i5 == b3) {
                        rj4Var.s0 = b2;
                        rj4Var.t0 = nj4Var2.a;
                    }
                    arrayList.set(b2, nj4Var2);
                    arrayList.set(b3, nj4Var);
                    rj4Var.o();
                    rj4Var.E = true;
                    rj4Var.G.setItemAnimator(rj4Var.u0);
                    a40Var.j(b2, b3);
                }
                return true;
            default:
                if (ig9Var.f != ig9Var2.f) {
                    return false;
                }
                uk4 uk4Var = ((FiltersSetupActivity) obj).b;
                int b4 = ig9Var.b();
                int b5 = ig9Var2.b();
                FiltersSetupActivity filtersSetupActivity = uk4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    sk4 sk4Var = (sk4) arrayList2.get(b4);
                    sk4 sk4Var2 = (sk4) arrayList2.get(b5);
                    if (sk4Var != null && sk4Var2 != null && (di7Var = sk4Var.d) != null && (di7Var2 = sk4Var2.d) != null) {
                        int i7 = di7Var.f;
                        di7Var.f = di7Var2.f;
                        di7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().I0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, sk4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, sk4Var.d);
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
    public final void p(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, ig9Var, ig9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(ig9 ig9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                ux3 ux3Var = (ux3) runnable;
                rj4 rj4Var = (rj4) obj;
                if (i != 0) {
                    rj4Var.G.N0(false);
                    ig9Var.a.setPressed(true);
                    lxb.h(rj4Var.d0, rj4Var.a, ig9Var.a);
                } else {
                    bm.r(ux3Var);
                    bm.g3(ux3Var, 320L);
                }
                if (ig9Var != null) {
                    View view = ig9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                ok4 ok4Var = (ok4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.N0(false);
                    ig9Var.a.setPressed(true);
                } else {
                    bm.r(ok4Var);
                    bm.g3(ok4Var, 320L);
                }
                if (ig9Var != null) {
                    View view2 = ig9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof qk4) {
                        qk4 qk4Var = (qk4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        qk4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(ig9 ig9Var) {
        byte b = this.e;
    }

    public qj4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new ok4(this, (byte) 2);
    }

    private final void v(ig9 ig9Var) {
    }

    private final void w(ig9 ig9Var) {
    }

    private final void u(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2, int i, int i2, int i3) {
    }
}
