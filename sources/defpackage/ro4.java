package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class ro4 extends b76 {
    public final byte e;
    public final Runnable f;
    public final Object g;

    public ro4(so4 so4Var) {
        this.e = (byte) 0;
        this.g = so4Var;
        this.f = new g24(this, (byte) 28);
    }

    @Override
    public final void a(RecyclerView recyclerView, pp9 pp9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, pp9Var);
                View view = pp9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, pp9Var);
                View view2 = pp9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof tp4) {
                    ((tp4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, pp9 pp9Var) {
        switch (this.e) {
            case 0:
                so4 so4Var = (so4) this.g;
                if (kq7.w1(mfe.w0).T3() && (!so4Var.n || (pp9Var.b() == 0 && ((oo4) so4Var.h.get(0)).e && !mfe.h(mfe.w0).p()))) {
                    return b76.m(0, 0);
                }
                return b76.m(12, 0);
            default:
                if (pp9Var.f != 2) {
                    return b76.m(0, 0);
                }
                return b76.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((so4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2) {
        qp7 qp7Var;
        qp7 qp7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (kq7.w1(mfe.w0).T3() && ((pp9Var.b() == 0 || pp9Var2.b() == 0) && !mfe.h(mfe.w0).p())) {
                    return false;
                }
                ma2 ma2Var = ((so4) obj).M;
                int b2 = pp9Var.b();
                int b3 = pp9Var2.b();
                so4 so4Var = (so4) ma2Var.e;
                ArrayList arrayList = so4Var.h;
                SparseIntArray sparseIntArray = so4Var.p0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList V0 = kq7.w1(mfe.w0).V0();
                    qp7 qp7Var3 = (qp7) V0.get(b2);
                    qp7 qp7Var4 = (qp7) V0.get(b3);
                    int i = qp7Var3.f;
                    qp7Var3.f = qp7Var4.f;
                    qp7Var4.f = i;
                    V0.set(b2, qp7Var4);
                    V0.set(b3, qp7Var3);
                    oo4 oo4Var = (oo4) arrayList.get(b2);
                    oo4 oo4Var2 = (oo4) arrayList.get(b3);
                    int i2 = oo4Var.a;
                    oo4Var.a = oo4Var2.a;
                    oo4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    so4Var.N.q(oo4Var2.a, oo4Var.a);
                    int i4 = so4Var.O;
                    if (i4 == b2) {
                        so4Var.O = b3;
                        so4Var.P = oo4Var.a;
                    } else if (i4 == b3) {
                        so4Var.O = b2;
                        so4Var.P = oo4Var2.a;
                    }
                    int i5 = so4Var.v0;
                    if (i5 == b2) {
                        so4Var.v0 = b3;
                        so4Var.w0 = oo4Var.a;
                    } else if (i5 == b3) {
                        so4Var.v0 = b2;
                        so4Var.w0 = oo4Var2.a;
                    }
                    arrayList.set(b2, oo4Var2);
                    arrayList.set(b3, oo4Var);
                    so4Var.o();
                    so4Var.H = true;
                    so4Var.J.setItemAnimator(so4Var.x0);
                    ma2Var.j(b2, b3);
                }
                return true;
            default:
                if (pp9Var.f != pp9Var2.f) {
                    return false;
                }
                xp4 xp4Var = ((FiltersSetupActivity) obj).b;
                int b4 = pp9Var.b();
                int b5 = pp9Var2.b();
                FiltersSetupActivity filtersSetupActivity = xp4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    vp4 vp4Var = (vp4) arrayList2.get(b4);
                    vp4 vp4Var2 = (vp4) arrayList2.get(b5);
                    if (vp4Var != null && vp4Var2 != null && (qp7Var = vp4Var.d) != null && (qp7Var2 = vp4Var2.d) != null) {
                        int i7 = qp7Var.f;
                        qp7Var.f = qp7Var2.f;
                        qp7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().L0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, vp4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, vp4Var.d);
                        } catch (Exception unused) {
                        }
                        filtersSetupActivity.e = true;
                        filtersSetupActivity.o0(true);
                    }
                }
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, pp9Var, pp9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(pp9 pp9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                g24 g24Var = (g24) runnable;
                so4 so4Var = (so4) obj;
                if (i != 0) {
                    so4Var.J.P0(false);
                    pp9Var.a.setPressed(true);
                    qsd.h(so4Var.g0, so4Var.a, pp9Var.a);
                } else {
                    an.r(g24Var);
                    an.i3(g24Var, 320L);
                }
                if (pp9Var != null) {
                    View view = pp9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                bp4 bp4Var = (bp4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.P0(false);
                    pp9Var.a.setPressed(true);
                } else {
                    an.r(bp4Var);
                    an.i3(bp4Var, 320L);
                }
                if (pp9Var != null) {
                    View view2 = pp9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof tp4) {
                        tp4 tp4Var = (tp4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        tp4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(pp9 pp9Var) {
        byte b = this.e;
    }

    public ro4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new bp4(this, (byte) 3);
    }

    private final void v(pp9 pp9Var) {
    }

    private final void w(pp9 pp9Var) {
    }

    private final void u(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2, int i, int i2, int i3) {
    }
}
