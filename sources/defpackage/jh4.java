package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class jh4 extends ew5 {
    public final byte e;
    public final Runnable f;
    public final Object g;

    public jh4(kh4 kh4Var) {
        this.e = (byte) 0;
        this.g = kh4Var;
        this.f = new zw3(this, (byte) 25);
    }

    @Override
    public final void a(RecyclerView recyclerView, xa9 xa9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, xa9Var);
                View view = xa9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, xa9Var);
                View view2 = xa9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof ji4) {
                    ((ji4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, xa9 xa9Var) {
        switch (this.e) {
            case 0:
                kh4 kh4Var = (kh4) this.g;
                if (ye7.t1(aec.t0).N3() && (!kh4Var.n || (xa9Var.b() == 0 && ((gh4) kh4Var.h.get(0)).e && !aec.h(aec.t0).p()))) {
                    return ew5.m(0, 0);
                }
                return ew5.m(12, 0);
            default:
                if (xa9Var.f != 2) {
                    return ew5.m(0, 0);
                }
                return ew5.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((kh4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2) {
        ee7 ee7Var;
        ee7 ee7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (ye7.t1(aec.t0).N3() && ((xa9Var.b() == 0 || xa9Var2.b() == 0) && !aec.h(aec.t0).p())) {
                    return false;
                }
                s30 s30Var = ((kh4) obj).J;
                int b2 = xa9Var.b();
                int b3 = xa9Var2.b();
                kh4 kh4Var = (kh4) s30Var.e;
                ArrayList arrayList = kh4Var.h;
                SparseIntArray sparseIntArray = kh4Var.m0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList U0 = ye7.t1(aec.t0).U0();
                    ee7 ee7Var3 = (ee7) U0.get(b2);
                    ee7 ee7Var4 = (ee7) U0.get(b3);
                    int i = ee7Var3.f;
                    ee7Var3.f = ee7Var4.f;
                    ee7Var4.f = i;
                    U0.set(b2, ee7Var4);
                    U0.set(b3, ee7Var3);
                    gh4 gh4Var = (gh4) arrayList.get(b2);
                    gh4 gh4Var2 = (gh4) arrayList.get(b3);
                    int i2 = gh4Var.a;
                    gh4Var.a = gh4Var2.a;
                    gh4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    kh4Var.K.k(gh4Var2.a, gh4Var.a);
                    int i4 = kh4Var.L;
                    if (i4 == b2) {
                        kh4Var.L = b3;
                        kh4Var.M = gh4Var.a;
                    } else if (i4 == b3) {
                        kh4Var.L = b2;
                        kh4Var.M = gh4Var2.a;
                    }
                    int i5 = kh4Var.s0;
                    if (i5 == b2) {
                        kh4Var.s0 = b3;
                        kh4Var.t0 = gh4Var.a;
                    } else if (i5 == b3) {
                        kh4Var.s0 = b2;
                        kh4Var.t0 = gh4Var2.a;
                    }
                    arrayList.set(b2, gh4Var2);
                    arrayList.set(b3, gh4Var);
                    kh4Var.o();
                    kh4Var.E = true;
                    kh4Var.G.setItemAnimator(kh4Var.u0);
                    s30Var.j(b2, b3);
                }
                return true;
            default:
                if (xa9Var.f != xa9Var2.f) {
                    return false;
                }
                ni4 ni4Var = ((FiltersSetupActivity) obj).b;
                int b4 = xa9Var.b();
                int b5 = xa9Var2.b();
                FiltersSetupActivity filtersSetupActivity = ni4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    li4 li4Var = (li4) arrayList2.get(b4);
                    li4 li4Var2 = (li4) arrayList2.get(b5);
                    if (li4Var != null && li4Var2 != null && (ee7Var = li4Var.d) != null && (ee7Var2 = li4Var2.d) != null) {
                        int i7 = ee7Var.f;
                        ee7Var.f = ee7Var2.f;
                        ee7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().G0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, li4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, li4Var.d);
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
    public final void q(xa9 xa9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                zw3 zw3Var = (zw3) runnable;
                kh4 kh4Var = (kh4) obj;
                if (i != 0) {
                    kh4Var.G.K0(false);
                    xa9Var.a.setPressed(true);
                    asb.h(kh4Var.d0, kh4Var.a, xa9Var.a);
                } else {
                    hm.r(zw3Var);
                    hm.d3(zw3Var, 320L);
                }
                if (xa9Var != null) {
                    View view = xa9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                qi4 qi4Var = (qi4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.K0(false);
                    xa9Var.a.setPressed(true);
                } else {
                    hm.r(qi4Var);
                    hm.d3(qi4Var, 320L);
                }
                if (xa9Var != null) {
                    View view2 = xa9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof ji4) {
                        ji4 ji4Var = (ji4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        ji4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(xa9 xa9Var) {
        byte b = this.e;
    }

    public jh4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new qi4(this, (byte) 0);
    }

    private final void u(xa9 xa9Var) {
    }

    private final void v(xa9 xa9Var) {
    }
}
