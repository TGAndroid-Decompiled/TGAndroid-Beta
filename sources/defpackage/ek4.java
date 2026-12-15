package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class ek4 extends v06 {
    public final byte e;
    public final Runnable f;
    public final Object g;

    public ek4(fk4 fk4Var) {
        this.e = (byte) 0;
        this.g = fk4Var;
        this.f = new vy3(this, (byte) 25);
    }

    @Override
    public final void a(RecyclerView recyclerView, eh9 eh9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, eh9Var);
                View view = eh9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, eh9Var);
                View view2 = eh9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof dl4) {
                    ((dl4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, eh9 eh9Var) {
        switch (this.e) {
            case 0:
                fk4 fk4Var = (fk4) this.g;
                if (lj7.s1(dlc.t0).N3() && (!fk4Var.n || (eh9Var.b() == 0 && ((bk4) fk4Var.h.get(0)).e && !dlc.h(dlc.t0).p()))) {
                    return v06.m(0, 0);
                }
                return v06.m(12, 0);
            default:
                if (eh9Var.f != 2) {
                    return v06.m(0, 0);
                }
                return v06.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((fk4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2) {
        qi7 qi7Var;
        qi7 qi7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (lj7.s1(dlc.t0).N3() && ((eh9Var.b() == 0 || eh9Var2.b() == 0) && !dlc.h(dlc.t0).p())) {
                    return false;
                }
                t82 t82Var = ((fk4) obj).J;
                int b2 = eh9Var.b();
                int b3 = eh9Var2.b();
                fk4 fk4Var = (fk4) t82Var.e;
                ArrayList arrayList = fk4Var.h;
                SparseIntArray sparseIntArray = fk4Var.m0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList T0 = lj7.s1(dlc.t0).T0();
                    qi7 qi7Var3 = (qi7) T0.get(b2);
                    qi7 qi7Var4 = (qi7) T0.get(b3);
                    int i = qi7Var3.f;
                    qi7Var3.f = qi7Var4.f;
                    qi7Var4.f = i;
                    T0.set(b2, qi7Var4);
                    T0.set(b3, qi7Var3);
                    bk4 bk4Var = (bk4) arrayList.get(b2);
                    bk4 bk4Var2 = (bk4) arrayList.get(b3);
                    int i2 = bk4Var.a;
                    bk4Var.a = bk4Var2.a;
                    bk4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    fk4Var.K.M(bk4Var2.a, bk4Var.a);
                    int i4 = fk4Var.L;
                    if (i4 == b2) {
                        fk4Var.L = b3;
                        fk4Var.M = bk4Var.a;
                    } else if (i4 == b3) {
                        fk4Var.L = b2;
                        fk4Var.M = bk4Var2.a;
                    }
                    int i5 = fk4Var.s0;
                    if (i5 == b2) {
                        fk4Var.s0 = b3;
                        fk4Var.t0 = bk4Var.a;
                    } else if (i5 == b3) {
                        fk4Var.s0 = b2;
                        fk4Var.t0 = bk4Var2.a;
                    }
                    arrayList.set(b2, bk4Var2);
                    arrayList.set(b3, bk4Var);
                    fk4Var.o();
                    fk4Var.E = true;
                    fk4Var.G.setItemAnimator(fk4Var.u0);
                    t82Var.j(b2, b3);
                }
                return true;
            default:
                if (eh9Var.f != eh9Var2.f) {
                    return false;
                }
                hl4 hl4Var = ((FiltersSetupActivity) obj).b;
                int b4 = eh9Var.b();
                int b5 = eh9Var2.b();
                FiltersSetupActivity filtersSetupActivity = hl4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    fl4 fl4Var = (fl4) arrayList2.get(b4);
                    fl4 fl4Var2 = (fl4) arrayList2.get(b5);
                    if (fl4Var != null && fl4Var2 != null && (qi7Var = fl4Var.d) != null && (qi7Var2 = fl4Var2.d) != null) {
                        int i7 = qi7Var.f;
                        qi7Var.f = qi7Var2.f;
                        qi7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().I0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, fl4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, fl4Var.d);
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
    public final void p(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, eh9Var, eh9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(eh9 eh9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                vy3 vy3Var = (vy3) runnable;
                fk4 fk4Var = (fk4) obj;
                if (i != 0) {
                    fk4Var.G.O0(false);
                    eh9Var.a.setPressed(true);
                    ezb.h(fk4Var.d0, fk4Var.a, eh9Var.a);
                } else {
                    bm.r(vy3Var);
                    bm.g3(vy3Var, 320L);
                }
                if (eh9Var != null) {
                    View view = eh9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                kl4 kl4Var = (kl4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.O0(false);
                    eh9Var.a.setPressed(true);
                } else {
                    bm.r(kl4Var);
                    bm.g3(kl4Var, 320L);
                }
                if (eh9Var != null) {
                    View view2 = eh9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof dl4) {
                        dl4 dl4Var = (dl4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        dl4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(eh9 eh9Var) {
        byte b = this.e;
    }

    public ek4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new kl4(this, (byte) 0);
    }

    private final void v(eh9 eh9Var) {
    }

    private final void w(eh9 eh9Var) {
    }

    private final void u(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2, int i, int i2, int i3) {
    }
}
