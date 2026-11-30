package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class bh4 extends jv5 {
    public final byte e = 0;
    public final Runnable f = new uw3(this, (byte) 22);
    public final Object g;

    public bh4(FiltersSetupActivity filtersSetupActivity) {
        this.g = filtersSetupActivity;
    }

    @Override
    public final void a(RecyclerView recyclerView, na9 na9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, na9Var);
                View view = na9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, na9Var);
                View view2 = na9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof bi4) {
                    ((bi4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, na9 na9Var) {
        switch (this.e) {
            case 0:
                ch4 ch4Var = (ch4) this.g;
                if (ce7.s1(pdc.t0).M3() && (!ch4Var.n || (na9Var.b() == 0 && ((yg4) ch4Var.h.get(0)).e && !pdc.h(pdc.t0).p()))) {
                    return jv5.m(0, 0);
                }
                return jv5.m(12, 0);
            default:
                if (na9Var.f != 2) {
                    return jv5.m(0, 0);
                }
                return jv5.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((ch4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, na9 na9Var, na9 na9Var2) {
        id7 id7Var;
        id7 id7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (ce7.s1(pdc.t0).M3() && ((na9Var.b() == 0 || na9Var2.b() == 0) && !pdc.h(pdc.t0).p())) {
                    return false;
                }
                s20 s20Var = ((ch4) obj).J;
                int b2 = na9Var.b();
                int b3 = na9Var2.b();
                ch4 ch4Var = (ch4) s20Var.e;
                ArrayList arrayList = ch4Var.h;
                SparseIntArray sparseIntArray = ch4Var.m0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList T0 = ce7.s1(pdc.t0).T0();
                    id7 id7Var3 = (id7) T0.get(b2);
                    id7 id7Var4 = (id7) T0.get(b3);
                    int i = id7Var3.f;
                    id7Var3.f = id7Var4.f;
                    id7Var4.f = i;
                    T0.set(b2, id7Var4);
                    T0.set(b3, id7Var3);
                    yg4 yg4Var = (yg4) arrayList.get(b2);
                    yg4 yg4Var2 = (yg4) arrayList.get(b3);
                    int i2 = yg4Var.a;
                    yg4Var.a = yg4Var2.a;
                    yg4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    ch4Var.K.p(yg4Var2.a, yg4Var.a);
                    int i4 = ch4Var.L;
                    if (i4 == b2) {
                        ch4Var.L = b3;
                        ch4Var.M = yg4Var.a;
                    } else if (i4 == b3) {
                        ch4Var.L = b2;
                        ch4Var.M = yg4Var2.a;
                    }
                    int i5 = ch4Var.s0;
                    if (i5 == b2) {
                        ch4Var.s0 = b3;
                        ch4Var.t0 = yg4Var.a;
                    } else if (i5 == b3) {
                        ch4Var.s0 = b2;
                        ch4Var.t0 = yg4Var2.a;
                    }
                    arrayList.set(b2, yg4Var2);
                    arrayList.set(b3, yg4Var);
                    ch4Var.o();
                    ch4Var.E = true;
                    ch4Var.G.setItemAnimator(ch4Var.u0);
                    s20Var.j(b2, b3);
                }
                return true;
            default:
                if (na9Var.f != na9Var2.f) {
                    return false;
                }
                fi4 fi4Var = ((FiltersSetupActivity) obj).b;
                int b4 = na9Var.b();
                int b5 = na9Var2.b();
                FiltersSetupActivity filtersSetupActivity = fi4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    di4 di4Var = (di4) arrayList2.get(b4);
                    di4 di4Var2 = (di4) arrayList2.get(b5);
                    if (di4Var != null && di4Var2 != null && (id7Var = di4Var.d) != null && (id7Var2 = di4Var2.d) != null) {
                        int i7 = id7Var.f;
                        id7Var.f = id7Var2.f;
                        id7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().G0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, di4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, di4Var.d);
                        } catch (Exception unused) {
                        }
                        filtersSetupActivity.e = true;
                        filtersSetupActivity.e0(true);
                    }
                }
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, na9 na9Var, na9 na9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, na9Var, na9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(na9 na9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                uw3 uw3Var = (uw3) runnable;
                ch4 ch4Var = (ch4) obj;
                if (i != 0) {
                    ch4Var.G.L0(false);
                    na9Var.a.setPressed(true);
                    nrb.h(ch4Var.d0, ch4Var.a, na9Var.a);
                } else {
                    gl.r(uw3Var);
                    gl.e3(uw3Var, 320L);
                }
                if (na9Var != null) {
                    View view = na9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                uw3 uw3Var2 = (uw3) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.L0(false);
                    na9Var.a.setPressed(true);
                } else {
                    gl.r(uw3Var2);
                    gl.e3(uw3Var2, 320L);
                }
                if (na9Var != null) {
                    View view2 = na9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof bi4) {
                        bi4 bi4Var = (bi4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        bi4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(na9 na9Var) {
        byte b = this.e;
    }

    public bh4(ch4 ch4Var) {
        this.g = ch4Var;
    }

    private final void v(na9 na9Var) {
    }

    private final void w(na9 na9Var) {
    }

    private final void u(RecyclerView recyclerView, na9 na9Var, na9 na9Var2, int i, int i2, int i3) {
    }
}
