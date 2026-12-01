package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class ei4 extends kx5 {
    public final byte e;
    public final Runnable f;
    public final Object g;

    public ei4(fi4 fi4Var) {
        this.e = (byte) 0;
        this.g = fi4Var;
        this.f = new zw3(this, (byte) 25);
    }

    @Override
    public final void a(RecyclerView recyclerView, vc9 vc9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, vc9Var);
                View view = vc9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, vc9Var);
                View view2 = vc9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof ej4) {
                    ((ej4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, vc9 vc9Var) {
        switch (this.e) {
            case 0:
                fi4 fi4Var = (fi4) this.g;
                if (fg7.s1(yfc.t0).M3() && (!fi4Var.n || (vc9Var.b() == 0 && ((bi4) fi4Var.h.get(0)).e && !yfc.h(yfc.t0).p()))) {
                    return kx5.m(0, 0);
                }
                return kx5.m(12, 0);
            default:
                if (vc9Var.f != 2) {
                    return kx5.m(0, 0);
                }
                return kx5.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((fi4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vc9 vc9Var, vc9 vc9Var2) {
        lf7 lf7Var;
        lf7 lf7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (fg7.s1(yfc.t0).M3() && ((vc9Var.b() == 0 || vc9Var2.b() == 0) && !yfc.h(yfc.t0).p())) {
                    return false;
                }
                c30 c30Var = ((fi4) obj).J;
                int b2 = vc9Var.b();
                int b3 = vc9Var2.b();
                fi4 fi4Var = (fi4) c30Var.e;
                ArrayList arrayList = fi4Var.h;
                SparseIntArray sparseIntArray = fi4Var.m0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList T0 = fg7.s1(yfc.t0).T0();
                    lf7 lf7Var3 = (lf7) T0.get(b2);
                    lf7 lf7Var4 = (lf7) T0.get(b3);
                    int i = lf7Var3.f;
                    lf7Var3.f = lf7Var4.f;
                    lf7Var4.f = i;
                    T0.set(b2, lf7Var4);
                    T0.set(b3, lf7Var3);
                    bi4 bi4Var = (bi4) arrayList.get(b2);
                    bi4 bi4Var2 = (bi4) arrayList.get(b3);
                    int i2 = bi4Var.a;
                    bi4Var.a = bi4Var2.a;
                    bi4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    fi4Var.K.s(bi4Var2.a, bi4Var.a);
                    int i4 = fi4Var.L;
                    if (i4 == b2) {
                        fi4Var.L = b3;
                        fi4Var.M = bi4Var.a;
                    } else if (i4 == b3) {
                        fi4Var.L = b2;
                        fi4Var.M = bi4Var2.a;
                    }
                    int i5 = fi4Var.s0;
                    if (i5 == b2) {
                        fi4Var.s0 = b3;
                        fi4Var.t0 = bi4Var.a;
                    } else if (i5 == b3) {
                        fi4Var.s0 = b2;
                        fi4Var.t0 = bi4Var2.a;
                    }
                    arrayList.set(b2, bi4Var2);
                    arrayList.set(b3, bi4Var);
                    fi4Var.o();
                    fi4Var.E = true;
                    fi4Var.G.setItemAnimator(fi4Var.u0);
                    c30Var.j(b2, b3);
                }
                return true;
            default:
                if (vc9Var.f != vc9Var2.f) {
                    return false;
                }
                ij4 ij4Var = ((FiltersSetupActivity) obj).b;
                int b4 = vc9Var.b();
                int b5 = vc9Var2.b();
                FiltersSetupActivity filtersSetupActivity = ij4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    gj4 gj4Var = (gj4) arrayList2.get(b4);
                    gj4 gj4Var2 = (gj4) arrayList2.get(b5);
                    if (gj4Var != null && gj4Var2 != null && (lf7Var = gj4Var.d) != null && (lf7Var2 = gj4Var2.d) != null) {
                        int i7 = lf7Var.f;
                        lf7Var.f = lf7Var2.f;
                        lf7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().G0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, gj4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, gj4Var.d);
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
    public final void p(RecyclerView recyclerView, vc9 vc9Var, vc9 vc9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, vc9Var, vc9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(vc9 vc9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                zw3 zw3Var = (zw3) runnable;
                fi4 fi4Var = (fi4) obj;
                if (i != 0) {
                    fi4Var.G.M0(false);
                    vc9Var.a.setPressed(true);
                    xtb.h(fi4Var.d0, fi4Var.a, vc9Var.a);
                } else {
                    gl.r(zw3Var);
                    gl.e3(zw3Var, 320L);
                }
                if (vc9Var != null) {
                    View view = vc9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                lj4 lj4Var = (lj4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.M0(false);
                    vc9Var.a.setPressed(true);
                } else {
                    gl.r(lj4Var);
                    gl.e3(lj4Var, 320L);
                }
                if (vc9Var != null) {
                    View view2 = vc9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof ej4) {
                        ej4 ej4Var = (ej4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        ej4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(vc9 vc9Var) {
        byte b = this.e;
    }

    public ei4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new lj4(this, (byte) 0);
    }

    private final void v(vc9 vc9Var) {
    }

    private final void w(vc9 vc9Var) {
    }

    private final void u(RecyclerView recyclerView, vc9 vc9Var, vc9 vc9Var2, int i, int i2, int i3) {
    }
}
