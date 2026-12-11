package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class qj4 extends xz5 {
    public final byte e;
    public final Runnable f;
    public final Object g;

    public qj4(rj4 rj4Var) {
        this.e = (byte) 0;
        this.g = rj4Var;
        this.f = new fy3(this, (byte) 25);
    }

    @Override
    public final void a(RecyclerView recyclerView, zf9 zf9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, zf9Var);
                View view = zf9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, zf9Var);
                View view2 = zf9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof pk4) {
                    ((pk4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, zf9 zf9Var) {
        switch (this.e) {
            case 0:
                rj4 rj4Var = (rj4) this.g;
                if (li7.s1(djc.t0).N3() && (!rj4Var.n || (zf9Var.b() == 0 && ((nj4) rj4Var.h.get(0)).e && !djc.h(djc.t0).p()))) {
                    return xz5.m(0, 0);
                }
                return xz5.m(12, 0);
            default:
                if (zf9Var.f != 2) {
                    return xz5.m(0, 0);
                }
                return xz5.m(3, 0);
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
    public final boolean o(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2) {
        qh7 qh7Var;
        qh7 qh7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (li7.s1(djc.t0).N3() && ((zf9Var.b() == 0 || zf9Var2.b() == 0) && !djc.h(djc.t0).p())) {
                    return false;
                }
                t82 t82Var = ((rj4) obj).J;
                int b2 = zf9Var.b();
                int b3 = zf9Var2.b();
                rj4 rj4Var = (rj4) t82Var.e;
                ArrayList arrayList = rj4Var.h;
                SparseIntArray sparseIntArray = rj4Var.m0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList T0 = li7.s1(djc.t0).T0();
                    qh7 qh7Var3 = (qh7) T0.get(b2);
                    qh7 qh7Var4 = (qh7) T0.get(b3);
                    int i = qh7Var3.f;
                    qh7Var3.f = qh7Var4.f;
                    qh7Var4.f = i;
                    T0.set(b2, qh7Var4);
                    T0.set(b3, qh7Var3);
                    nj4 nj4Var = (nj4) arrayList.get(b2);
                    nj4 nj4Var2 = (nj4) arrayList.get(b3);
                    int i2 = nj4Var.a;
                    nj4Var.a = nj4Var2.a;
                    nj4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    rj4Var.K.j(nj4Var2.a, nj4Var.a);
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
                    t82Var.j(b2, b3);
                }
                return true;
            default:
                if (zf9Var.f != zf9Var2.f) {
                    return false;
                }
                tk4 tk4Var = ((FiltersSetupActivity) obj).b;
                int b4 = zf9Var.b();
                int b5 = zf9Var2.b();
                FiltersSetupActivity filtersSetupActivity = tk4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    rk4 rk4Var = (rk4) arrayList2.get(b4);
                    rk4 rk4Var2 = (rk4) arrayList2.get(b5);
                    if (rk4Var != null && rk4Var2 != null && (qh7Var = rk4Var.d) != null && (qh7Var2 = rk4Var2.d) != null) {
                        int i7 = qh7Var.f;
                        qh7Var.f = qh7Var2.f;
                        qh7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().I0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, rk4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, rk4Var.d);
                        } catch (Exception unused) {
                        }
                        filtersSetupActivity.e = true;
                        filtersSetupActivity.h0(true);
                    }
                }
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, zf9Var, zf9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(zf9 zf9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                fy3 fy3Var = (fy3) runnable;
                rj4 rj4Var = (rj4) obj;
                if (i != 0) {
                    rj4Var.G.N0(false);
                    zf9Var.a.setPressed(true);
                    hxb.h(rj4Var.d0, rj4Var.a, zf9Var.a);
                } else {
                    am.r(fy3Var);
                    am.g3(fy3Var, 320L);
                }
                if (zf9Var != null) {
                    View view = zf9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                wk4 wk4Var = (wk4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.N0(false);
                    zf9Var.a.setPressed(true);
                } else {
                    am.r(wk4Var);
                    am.g3(wk4Var, 320L);
                }
                if (zf9Var != null) {
                    View view2 = zf9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof pk4) {
                        pk4 pk4Var = (pk4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        pk4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(zf9 zf9Var) {
        byte b = this.e;
    }

    public qj4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new wk4(this, (byte) 0);
    }

    private final void v(zf9 zf9Var) {
    }

    private final void w(zf9 zf9Var) {
    }

    private final void u(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2, int i, int i2, int i3) {
    }
}
