package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class ap4 extends j76 {
    public final byte e;
    public final Runnable f;
    public final Object g;

    public ap4(bp4 bp4Var) {
        this.e = (byte) 0;
        this.g = bp4Var;
        this.f = new j24(this, (byte) 29);
    }

    @Override
    public final void a(RecyclerView recyclerView, vp9 vp9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, vp9Var);
                View view = vp9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, vp9Var);
                View view2 = vp9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof cq4) {
                    ((cq4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, vp9 vp9Var) {
        switch (this.e) {
            case 0:
                bp4 bp4Var = (bp4) this.g;
                if (pq7.v1(hwc.w0).R3() && (!bp4Var.n || (vp9Var.b() == 0 && ((xo4) bp4Var.h.get(0)).e && !hwc.h(hwc.w0).p()))) {
                    return j76.m(0, 0);
                }
                return j76.m(12, 0);
            default:
                if (vp9Var.f != 2) {
                    return j76.m(0, 0);
                }
                return j76.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((bp4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2) {
        vp7 vp7Var;
        vp7 vp7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (pq7.v1(hwc.w0).R3() && ((vp9Var.b() == 0 || vp9Var2.b() == 0) && !hwc.h(hwc.w0).p())) {
                    return false;
                }
                ta2 ta2Var = ((bp4) obj).M;
                int b2 = vp9Var.b();
                int b3 = vp9Var2.b();
                bp4 bp4Var = (bp4) ta2Var.e;
                ArrayList arrayList = bp4Var.h;
                SparseIntArray sparseIntArray = bp4Var.p0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList U0 = pq7.v1(hwc.w0).U0();
                    vp7 vp7Var3 = (vp7) U0.get(b2);
                    vp7 vp7Var4 = (vp7) U0.get(b3);
                    int i = vp7Var3.f;
                    vp7Var3.f = vp7Var4.f;
                    vp7Var4.f = i;
                    U0.set(b2, vp7Var4);
                    U0.set(b3, vp7Var3);
                    xo4 xo4Var = (xo4) arrayList.get(b2);
                    xo4 xo4Var2 = (xo4) arrayList.get(b3);
                    int i2 = xo4Var.a;
                    xo4Var.a = xo4Var2.a;
                    xo4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    bp4Var.N.m(xo4Var2.a, xo4Var.a);
                    int i4 = bp4Var.O;
                    if (i4 == b2) {
                        bp4Var.O = b3;
                        bp4Var.P = xo4Var.a;
                    } else if (i4 == b3) {
                        bp4Var.O = b2;
                        bp4Var.P = xo4Var2.a;
                    }
                    int i5 = bp4Var.v0;
                    if (i5 == b2) {
                        bp4Var.v0 = b3;
                        bp4Var.w0 = xo4Var.a;
                    } else if (i5 == b3) {
                        bp4Var.v0 = b2;
                        bp4Var.w0 = xo4Var2.a;
                    }
                    arrayList.set(b2, xo4Var2);
                    arrayList.set(b3, xo4Var);
                    bp4Var.o();
                    bp4Var.H = true;
                    bp4Var.J.setItemAnimator(bp4Var.x0);
                    ta2Var.j(b2, b3);
                }
                return true;
            default:
                if (vp9Var.f != vp9Var2.f) {
                    return false;
                }
                gq4 gq4Var = ((FiltersSetupActivity) obj).b;
                int b4 = vp9Var.b();
                int b5 = vp9Var2.b();
                FiltersSetupActivity filtersSetupActivity = gq4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    eq4 eq4Var = (eq4) arrayList2.get(b4);
                    eq4 eq4Var2 = (eq4) arrayList2.get(b5);
                    if (eq4Var != null && eq4Var2 != null && (vp7Var = eq4Var.d) != null && (vp7Var2 = eq4Var2.d) != null) {
                        int i7 = vp7Var.f;
                        vp7Var.f = vp7Var2.f;
                        vp7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().L0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, eq4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, eq4Var.d);
                        } catch (Exception unused) {
                        }
                        filtersSetupActivity.e = true;
                        filtersSetupActivity.n0(true);
                    }
                }
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, vp9Var, vp9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(vp9 vp9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                j24 j24Var = (j24) runnable;
                bp4 bp4Var = (bp4) obj;
                if (i != 0) {
                    bp4Var.J.P0(false);
                    vp9Var.a.setPressed(true);
                    n9c.h(bp4Var.g0, bp4Var.a, vp9Var.a);
                } else {
                    cn.r(j24Var);
                    cn.h3(j24Var, 320L);
                }
                if (vp9Var != null) {
                    View view = vp9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                dp4 dp4Var = (dp4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.P0(false);
                    vp9Var.a.setPressed(true);
                } else {
                    cn.r(dp4Var);
                    cn.h3(dp4Var, 320L);
                }
                if (vp9Var != null) {
                    View view2 = vp9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof cq4) {
                        cq4 cq4Var = (cq4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        cq4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(vp9 vp9Var) {
        byte b = this.e;
    }

    public ap4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new dp4(this, (byte) 4);
    }

    private final void v(vp9 vp9Var) {
    }

    private final void w(vp9 vp9Var) {
    }

    private final void u(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2, int i, int i2, int i3) {
    }
}
