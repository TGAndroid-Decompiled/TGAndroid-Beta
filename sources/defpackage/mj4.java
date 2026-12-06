package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class mj4 extends vy5 {
    public final byte e;
    public final Runnable f;
    public final Object g;

    public mj4(nj4 nj4Var) {
        this.e = (byte) 0;
        this.g = nj4Var;
        this.f = new dy3(this, (byte) 25);
    }

    @Override
    public final void a(RecyclerView recyclerView, ef9 ef9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, ef9Var);
                View view = ef9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, ef9Var);
                View view2 = ef9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof lk4) {
                    ((lk4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, ef9 ef9Var) {
        switch (this.e) {
            case 0:
                nj4 nj4Var = (nj4) this.g;
                if (qh7.s1(uic.t0).N3() && (!nj4Var.n || (ef9Var.b() == 0 && ((jj4) nj4Var.h.get(0)).e && !uic.h(uic.t0).p()))) {
                    return vy5.m(0, 0);
                }
                return vy5.m(12, 0);
            default:
                if (ef9Var.f != 2) {
                    return vy5.m(0, 0);
                }
                return vy5.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((nj4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2) {
        wg7 wg7Var;
        wg7 wg7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (qh7.s1(uic.t0).N3() && ((ef9Var.b() == 0 || ef9Var2.b() == 0) && !uic.h(uic.t0).p())) {
                    return false;
                }
                v30 v30Var = ((nj4) obj).J;
                int b2 = ef9Var.b();
                int b3 = ef9Var2.b();
                nj4 nj4Var = (nj4) v30Var.e;
                ArrayList arrayList = nj4Var.h;
                SparseIntArray sparseIntArray = nj4Var.m0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList T0 = qh7.s1(uic.t0).T0();
                    wg7 wg7Var3 = (wg7) T0.get(b2);
                    wg7 wg7Var4 = (wg7) T0.get(b3);
                    int i = wg7Var3.f;
                    wg7Var3.f = wg7Var4.f;
                    wg7Var4.f = i;
                    T0.set(b2, wg7Var4);
                    T0.set(b3, wg7Var3);
                    jj4 jj4Var = (jj4) arrayList.get(b2);
                    jj4 jj4Var2 = (jj4) arrayList.get(b3);
                    int i2 = jj4Var.a;
                    jj4Var.a = jj4Var2.a;
                    jj4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    nj4Var.K.w(jj4Var2.a, jj4Var.a);
                    int i4 = nj4Var.L;
                    if (i4 == b2) {
                        nj4Var.L = b3;
                        nj4Var.M = jj4Var.a;
                    } else if (i4 == b3) {
                        nj4Var.L = b2;
                        nj4Var.M = jj4Var2.a;
                    }
                    int i5 = nj4Var.s0;
                    if (i5 == b2) {
                        nj4Var.s0 = b3;
                        nj4Var.t0 = jj4Var.a;
                    } else if (i5 == b3) {
                        nj4Var.s0 = b2;
                        nj4Var.t0 = jj4Var2.a;
                    }
                    arrayList.set(b2, jj4Var2);
                    arrayList.set(b3, jj4Var);
                    nj4Var.o();
                    nj4Var.E = true;
                    nj4Var.G.setItemAnimator(nj4Var.u0);
                    v30Var.j(b2, b3);
                }
                return true;
            default:
                if (ef9Var.f != ef9Var2.f) {
                    return false;
                }
                pk4 pk4Var = ((FiltersSetupActivity) obj).b;
                int b4 = ef9Var.b();
                int b5 = ef9Var2.b();
                FiltersSetupActivity filtersSetupActivity = pk4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    nk4 nk4Var = (nk4) arrayList2.get(b4);
                    nk4 nk4Var2 = (nk4) arrayList2.get(b5);
                    if (nk4Var != null && nk4Var2 != null && (wg7Var = nk4Var.d) != null && (wg7Var2 = nk4Var2.d) != null) {
                        int i7 = wg7Var.f;
                        wg7Var.f = wg7Var2.f;
                        wg7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().I0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, nk4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, nk4Var.d);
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
    public final void p(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, ef9Var, ef9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(ef9 ef9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                dy3 dy3Var = (dy3) runnable;
                nj4 nj4Var = (nj4) obj;
                if (i != 0) {
                    nj4Var.G.N0(false);
                    ef9Var.a.setPressed(true);
                    qwb.h(nj4Var.d0, nj4Var.a, ef9Var.a);
                } else {
                    ul.r(dy3Var);
                    ul.f3(dy3Var, 320L);
                }
                if (ef9Var != null) {
                    View view = ef9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                sk4 sk4Var = (sk4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.N0(false);
                    ef9Var.a.setPressed(true);
                } else {
                    ul.r(sk4Var);
                    ul.f3(sk4Var, 320L);
                }
                if (ef9Var != null) {
                    View view2 = ef9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof lk4) {
                        lk4 lk4Var = (lk4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        lk4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(ef9 ef9Var) {
        byte b = this.e;
    }

    public mj4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new sk4(this, (byte) 0);
    }

    private final void v(ef9 ef9Var) {
    }

    private final void w(ef9 ef9Var) {
    }

    private final void u(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2, int i, int i2, int i3) {
    }
}
