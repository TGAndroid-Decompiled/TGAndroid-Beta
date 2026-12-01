package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class fi4 extends lx5 {
    public final byte e = 0;
    public final Runnable f = new px3(this, (byte) 23);
    public final Object g;

    public fi4(FiltersSetupActivity filtersSetupActivity) {
        this.g = filtersSetupActivity;
    }

    @Override
    public final void a(RecyclerView recyclerView, yc9 yc9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, yc9Var);
                View view = yc9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, yc9Var);
                View view2 = yc9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof fj4) {
                    ((fj4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, yc9 yc9Var) {
        switch (this.e) {
            case 0:
                gi4 gi4Var = (gi4) this.g;
                if (fg7.s1(bgc.t0).M3() && (!gi4Var.n || (yc9Var.b() == 0 && ((ci4) gi4Var.h.get(0)).e && !bgc.h(bgc.t0).p()))) {
                    return lx5.m(0, 0);
                }
                return lx5.m(12, 0);
            default:
                if (yc9Var.f != 2) {
                    return lx5.m(0, 0);
                }
                return lx5.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((gi4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2) {
        lf7 lf7Var;
        lf7 lf7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (fg7.s1(bgc.t0).M3() && ((yc9Var.b() == 0 || yc9Var2.b() == 0) && !bgc.h(bgc.t0).p())) {
                    return false;
                }
                c30 c30Var = ((gi4) obj).J;
                int b2 = yc9Var.b();
                int b3 = yc9Var2.b();
                gi4 gi4Var = (gi4) c30Var.e;
                ArrayList arrayList = gi4Var.h;
                SparseIntArray sparseIntArray = gi4Var.m0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList T0 = fg7.s1(bgc.t0).T0();
                    lf7 lf7Var3 = (lf7) T0.get(b2);
                    lf7 lf7Var4 = (lf7) T0.get(b3);
                    int i = lf7Var3.f;
                    lf7Var3.f = lf7Var4.f;
                    lf7Var4.f = i;
                    T0.set(b2, lf7Var4);
                    T0.set(b3, lf7Var3);
                    ci4 ci4Var = (ci4) arrayList.get(b2);
                    ci4 ci4Var2 = (ci4) arrayList.get(b3);
                    int i2 = ci4Var.a;
                    ci4Var.a = ci4Var2.a;
                    ci4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    gi4Var.K.s(ci4Var2.a, ci4Var.a);
                    int i4 = gi4Var.L;
                    if (i4 == b2) {
                        gi4Var.L = b3;
                        gi4Var.M = ci4Var.a;
                    } else if (i4 == b3) {
                        gi4Var.L = b2;
                        gi4Var.M = ci4Var2.a;
                    }
                    int i5 = gi4Var.s0;
                    if (i5 == b2) {
                        gi4Var.s0 = b3;
                        gi4Var.t0 = ci4Var.a;
                    } else if (i5 == b3) {
                        gi4Var.s0 = b2;
                        gi4Var.t0 = ci4Var2.a;
                    }
                    arrayList.set(b2, ci4Var2);
                    arrayList.set(b3, ci4Var);
                    gi4Var.o();
                    gi4Var.E = true;
                    gi4Var.G.setItemAnimator(gi4Var.u0);
                    c30Var.j(b2, b3);
                }
                return true;
            default:
                if (yc9Var.f != yc9Var2.f) {
                    return false;
                }
                jj4 jj4Var = ((FiltersSetupActivity) obj).b;
                int b4 = yc9Var.b();
                int b5 = yc9Var2.b();
                FiltersSetupActivity filtersSetupActivity = jj4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    hj4 hj4Var = (hj4) arrayList2.get(b4);
                    hj4 hj4Var2 = (hj4) arrayList2.get(b5);
                    if (hj4Var != null && hj4Var2 != null && (lf7Var = hj4Var.d) != null && (lf7Var2 = hj4Var2.d) != null) {
                        int i7 = lf7Var.f;
                        lf7Var.f = lf7Var2.f;
                        lf7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().G0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, hj4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, hj4Var.d);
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
    public final void p(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, yc9Var, yc9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(yc9 yc9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                px3 px3Var = (px3) runnable;
                gi4 gi4Var = (gi4) obj;
                if (i != 0) {
                    gi4Var.G.M0(false);
                    yc9Var.a.setPressed(true);
                    aub.h(gi4Var.d0, gi4Var.a, yc9Var.a);
                } else {
                    gl.r(px3Var);
                    gl.e3(px3Var, 320L);
                }
                if (yc9Var != null) {
                    View view = yc9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                px3 px3Var2 = (px3) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.M0(false);
                    yc9Var.a.setPressed(true);
                } else {
                    gl.r(px3Var2);
                    gl.e3(px3Var2, 320L);
                }
                if (yc9Var != null) {
                    View view2 = yc9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof fj4) {
                        fj4 fj4Var = (fj4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        fj4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(yc9 yc9Var) {
        byte b = this.e;
    }

    public fi4(gi4 gi4Var) {
        this.g = gi4Var;
    }

    private final void v(yc9 yc9Var) {
    }

    private final void w(yc9 yc9Var) {
    }

    private final void u(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2, int i, int i2, int i3) {
    }
}
