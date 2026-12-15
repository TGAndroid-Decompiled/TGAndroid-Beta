package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class fk4 extends w06 {
    public final byte e;
    public final Runnable f;
    public final Object g;

    public fk4(gk4 gk4Var) {
        this.e = (byte) 0;
        this.g = gk4Var;
        this.f = new wy3(this, (byte) 25);
    }

    @Override
    public final void a(RecyclerView recyclerView, fh9 fh9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, fh9Var);
                View view = fh9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, fh9Var);
                View view2 = fh9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof el4) {
                    ((el4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, fh9 fh9Var) {
        switch (this.e) {
            case 0:
                gk4 gk4Var = (gk4) this.g;
                if (mj7.s1(glc.t0).N3() && (!gk4Var.n || (fh9Var.b() == 0 && ((ck4) gk4Var.h.get(0)).e && !glc.h(glc.t0).p()))) {
                    return w06.m(0, 0);
                }
                return w06.m(12, 0);
            default:
                if (fh9Var.f != 2) {
                    return w06.m(0, 0);
                }
                return w06.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((gk4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2) {
        ri7 ri7Var;
        ri7 ri7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (mj7.s1(glc.t0).N3() && ((fh9Var.b() == 0 || fh9Var2.b() == 0) && !glc.h(glc.t0).p())) {
                    return false;
                }
                t82 t82Var = ((gk4) obj).J;
                int b2 = fh9Var.b();
                int b3 = fh9Var2.b();
                gk4 gk4Var = (gk4) t82Var.e;
                ArrayList arrayList = gk4Var.h;
                SparseIntArray sparseIntArray = gk4Var.m0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList T0 = mj7.s1(glc.t0).T0();
                    ri7 ri7Var3 = (ri7) T0.get(b2);
                    ri7 ri7Var4 = (ri7) T0.get(b3);
                    int i = ri7Var3.f;
                    ri7Var3.f = ri7Var4.f;
                    ri7Var4.f = i;
                    T0.set(b2, ri7Var4);
                    T0.set(b3, ri7Var3);
                    ck4 ck4Var = (ck4) arrayList.get(b2);
                    ck4 ck4Var2 = (ck4) arrayList.get(b3);
                    int i2 = ck4Var.a;
                    ck4Var.a = ck4Var2.a;
                    ck4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    gk4Var.K.M(ck4Var2.a, ck4Var.a);
                    int i4 = gk4Var.L;
                    if (i4 == b2) {
                        gk4Var.L = b3;
                        gk4Var.M = ck4Var.a;
                    } else if (i4 == b3) {
                        gk4Var.L = b2;
                        gk4Var.M = ck4Var2.a;
                    }
                    int i5 = gk4Var.s0;
                    if (i5 == b2) {
                        gk4Var.s0 = b3;
                        gk4Var.t0 = ck4Var.a;
                    } else if (i5 == b3) {
                        gk4Var.s0 = b2;
                        gk4Var.t0 = ck4Var2.a;
                    }
                    arrayList.set(b2, ck4Var2);
                    arrayList.set(b3, ck4Var);
                    gk4Var.o();
                    gk4Var.E = true;
                    gk4Var.G.setItemAnimator(gk4Var.u0);
                    t82Var.j(b2, b3);
                }
                return true;
            default:
                if (fh9Var.f != fh9Var2.f) {
                    return false;
                }
                il4 il4Var = ((FiltersSetupActivity) obj).b;
                int b4 = fh9Var.b();
                int b5 = fh9Var2.b();
                FiltersSetupActivity filtersSetupActivity = il4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    gl4 gl4Var = (gl4) arrayList2.get(b4);
                    gl4 gl4Var2 = (gl4) arrayList2.get(b5);
                    if (gl4Var != null && gl4Var2 != null && (ri7Var = gl4Var.d) != null && (ri7Var2 = gl4Var2.d) != null) {
                        int i7 = ri7Var.f;
                        ri7Var.f = ri7Var2.f;
                        ri7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().I0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, gl4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, gl4Var.d);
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
    public final void p(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, fh9Var, fh9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(fh9 fh9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                wy3 wy3Var = (wy3) runnable;
                gk4 gk4Var = (gk4) obj;
                if (i != 0) {
                    gk4Var.G.O0(false);
                    fh9Var.a.setPressed(true);
                    gzb.h(gk4Var.d0, gk4Var.a, fh9Var.a);
                } else {
                    bm.r(wy3Var);
                    bm.g3(wy3Var, 320L);
                }
                if (fh9Var != null) {
                    View view = fh9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                ll4 ll4Var = (ll4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.O0(false);
                    fh9Var.a.setPressed(true);
                } else {
                    bm.r(ll4Var);
                    bm.g3(ll4Var, 320L);
                }
                if (fh9Var != null) {
                    View view2 = fh9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof el4) {
                        el4 el4Var = (el4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        el4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(fh9 fh9Var) {
        byte b = this.e;
    }

    public fk4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new ll4(this, (byte) 0);
    }

    private final void v(fh9 fh9Var) {
    }

    private final void w(fh9 fh9Var) {
    }

    private final void u(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2, int i, int i2, int i3) {
    }
}
