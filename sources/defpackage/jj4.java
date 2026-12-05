package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class jj4 extends qy5 {
    public final byte e;
    public final Runnable f;
    public final Object g;

    public jj4(kj4 kj4Var) {
        this.e = (byte) 0;
        this.g = kj4Var;
        this.f = new zx3(this, (byte) 25);
    }

    @Override
    public final void a(RecyclerView recyclerView, ue9 ue9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, ue9Var);
                View view = ue9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, ue9Var);
                View view2 = ue9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof jk4) {
                    ((jk4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, ue9 ue9Var) {
        switch (this.e) {
            case 0:
                kj4 kj4Var = (kj4) this.g;
                if (kh7.s1(nic.t0).N3() && (!kj4Var.n || (ue9Var.b() == 0 && ((gj4) kj4Var.h.get(0)).e && !nic.h(nic.t0).p()))) {
                    return qy5.m(0, 0);
                }
                return qy5.m(12, 0);
            default:
                if (ue9Var.f != 2) {
                    return qy5.m(0, 0);
                }
                return qy5.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((kj4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2) {
        qg7 qg7Var;
        qg7 qg7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (kh7.s1(nic.t0).N3() && ((ue9Var.b() == 0 || ue9Var2.b() == 0) && !nic.h(nic.t0).p())) {
                    return false;
                }
                q30 q30Var = ((kj4) obj).J;
                int b2 = ue9Var.b();
                int b3 = ue9Var2.b();
                kj4 kj4Var = (kj4) q30Var.e;
                ArrayList arrayList = kj4Var.h;
                SparseIntArray sparseIntArray = kj4Var.m0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList T0 = kh7.s1(nic.t0).T0();
                    qg7 qg7Var3 = (qg7) T0.get(b2);
                    qg7 qg7Var4 = (qg7) T0.get(b3);
                    int i = qg7Var3.f;
                    qg7Var3.f = qg7Var4.f;
                    qg7Var4.f = i;
                    T0.set(b2, qg7Var4);
                    T0.set(b3, qg7Var3);
                    gj4 gj4Var = (gj4) arrayList.get(b2);
                    gj4 gj4Var2 = (gj4) arrayList.get(b3);
                    int i2 = gj4Var.a;
                    gj4Var.a = gj4Var2.a;
                    gj4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    kj4Var.K.l(gj4Var2.a, gj4Var.a);
                    int i4 = kj4Var.L;
                    if (i4 == b2) {
                        kj4Var.L = b3;
                        kj4Var.M = gj4Var.a;
                    } else if (i4 == b3) {
                        kj4Var.L = b2;
                        kj4Var.M = gj4Var2.a;
                    }
                    int i5 = kj4Var.s0;
                    if (i5 == b2) {
                        kj4Var.s0 = b3;
                        kj4Var.t0 = gj4Var.a;
                    } else if (i5 == b3) {
                        kj4Var.s0 = b2;
                        kj4Var.t0 = gj4Var2.a;
                    }
                    arrayList.set(b2, gj4Var2);
                    arrayList.set(b3, gj4Var);
                    kj4Var.o();
                    kj4Var.E = true;
                    kj4Var.G.setItemAnimator(kj4Var.u0);
                    q30Var.j(b2, b3);
                }
                return true;
            default:
                if (ue9Var.f != ue9Var2.f) {
                    return false;
                }
                nk4 nk4Var = ((FiltersSetupActivity) obj).b;
                int b4 = ue9Var.b();
                int b5 = ue9Var2.b();
                FiltersSetupActivity filtersSetupActivity = nk4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    lk4 lk4Var = (lk4) arrayList2.get(b4);
                    lk4 lk4Var2 = (lk4) arrayList2.get(b5);
                    if (lk4Var != null && lk4Var2 != null && (qg7Var = lk4Var.d) != null && (qg7Var2 = lk4Var2.d) != null) {
                        int i7 = qg7Var.f;
                        qg7Var.f = qg7Var2.f;
                        qg7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().I0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, lk4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, lk4Var.d);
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
    public final void p(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, ue9Var, ue9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(ue9 ue9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                zx3 zx3Var = (zx3) runnable;
                kj4 kj4Var = (kj4) obj;
                if (i != 0) {
                    kj4Var.G.M0(false);
                    ue9Var.a.setPressed(true);
                    jwb.h(kj4Var.d0, kj4Var.a, ue9Var.a);
                } else {
                    pl.r(zx3Var);
                    pl.f3(zx3Var, 320L);
                }
                if (ue9Var != null) {
                    View view = ue9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                qk4 qk4Var = (qk4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.M0(false);
                    ue9Var.a.setPressed(true);
                } else {
                    pl.r(qk4Var);
                    pl.f3(qk4Var, 320L);
                }
                if (ue9Var != null) {
                    View view2 = ue9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof jk4) {
                        jk4 jk4Var = (jk4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        jk4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(ue9 ue9Var) {
        byte b = this.e;
    }

    public jj4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new qk4(this, (byte) 0);
    }

    private final void v(ue9 ue9Var) {
    }

    private final void w(ue9 ue9Var) {
    }

    private final void u(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2, int i, int i2, int i3) {
    }
}
