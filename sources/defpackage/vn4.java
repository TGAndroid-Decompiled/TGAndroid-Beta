package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class vn4 extends b66 {
    public final byte e;
    public final Runnable f;
    public final Object g;

    public vn4(wn4 wn4Var) {
        this.e = (byte) 0;
        this.g = wn4Var;
        this.f = new b24(this, (byte) 25);
    }

    @Override
    public final void a(RecyclerView recyclerView, co9 co9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, co9Var);
                View view = co9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, co9Var);
                View view2 = co9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof vo4) {
                    ((vo4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, co9 co9Var) {
        switch (this.e) {
            case 0:
                wn4 wn4Var = (wn4) this.g;
                if (ep7.s1(ztc.w0).N3() && (!wn4Var.n || (co9Var.b() == 0 && ((sn4) wn4Var.h.get(0)).e && !ztc.h(ztc.w0).p()))) {
                    return b66.m(0, 0);
                }
                return b66.m(12, 0);
            default:
                if (co9Var.f != 2) {
                    return b66.m(0, 0);
                }
                return b66.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((wn4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, co9 co9Var, co9 co9Var2) {
        ko7 ko7Var;
        ko7 ko7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (ep7.s1(ztc.w0).N3() && ((co9Var.b() == 0 || co9Var2.b() == 0) && !ztc.h(ztc.w0).p())) {
                    return false;
                }
                w92 w92Var = ((wn4) obj).M;
                int b2 = co9Var.b();
                int b3 = co9Var2.b();
                wn4 wn4Var = (wn4) w92Var.e;
                ArrayList arrayList = wn4Var.h;
                SparseIntArray sparseIntArray = wn4Var.p0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList T0 = ep7.s1(ztc.w0).T0();
                    ko7 ko7Var3 = (ko7) T0.get(b2);
                    ko7 ko7Var4 = (ko7) T0.get(b3);
                    int i = ko7Var3.f;
                    ko7Var3.f = ko7Var4.f;
                    ko7Var4.f = i;
                    T0.set(b2, ko7Var4);
                    T0.set(b3, ko7Var3);
                    sn4 sn4Var = (sn4) arrayList.get(b2);
                    sn4 sn4Var2 = (sn4) arrayList.get(b3);
                    int i2 = sn4Var.a;
                    sn4Var.a = sn4Var2.a;
                    sn4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    wn4Var.N.l(sn4Var2.a, sn4Var.a);
                    int i4 = wn4Var.O;
                    if (i4 == b2) {
                        wn4Var.O = b3;
                        wn4Var.P = sn4Var.a;
                    } else if (i4 == b3) {
                        wn4Var.O = b2;
                        wn4Var.P = sn4Var2.a;
                    }
                    int i5 = wn4Var.v0;
                    if (i5 == b2) {
                        wn4Var.v0 = b3;
                        wn4Var.w0 = sn4Var.a;
                    } else if (i5 == b3) {
                        wn4Var.v0 = b2;
                        wn4Var.w0 = sn4Var2.a;
                    }
                    arrayList.set(b2, sn4Var2);
                    arrayList.set(b3, sn4Var);
                    wn4Var.o();
                    wn4Var.H = true;
                    wn4Var.J.setItemAnimator(wn4Var.x0);
                    w92Var.j(b2, b3);
                }
                return true;
            default:
                if (co9Var.f != co9Var2.f) {
                    return false;
                }
                zo4 zo4Var = ((FiltersSetupActivity) obj).b;
                int b4 = co9Var.b();
                int b5 = co9Var2.b();
                FiltersSetupActivity filtersSetupActivity = zo4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    xo4 xo4Var = (xo4) arrayList2.get(b4);
                    xo4 xo4Var2 = (xo4) arrayList2.get(b5);
                    if (xo4Var != null && xo4Var2 != null && (ko7Var = xo4Var.d) != null && (ko7Var2 = xo4Var2.d) != null) {
                        int i7 = ko7Var.f;
                        ko7Var.f = ko7Var2.f;
                        ko7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().L0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, xo4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, xo4Var.d);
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
    public final void p(RecyclerView recyclerView, co9 co9Var, co9 co9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, co9Var, co9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(co9 co9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                b24 b24Var = (b24) runnable;
                wn4 wn4Var = (wn4) obj;
                if (i != 0) {
                    wn4Var.J.O0(false);
                    co9Var.a.setPressed(true);
                    m7c.h(wn4Var.g0, wn4Var.a, co9Var.a);
                } else {
                    cm.r(b24Var);
                    cm.g3(b24Var, 320L);
                }
                if (co9Var != null) {
                    View view = co9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                cp4 cp4Var = (cp4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.O0(false);
                    co9Var.a.setPressed(true);
                } else {
                    cm.r(cp4Var);
                    cm.g3(cp4Var, 320L);
                }
                if (co9Var != null) {
                    View view2 = co9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof vo4) {
                        vo4 vo4Var = (vo4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        vo4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(co9 co9Var) {
        byte b = this.e;
    }

    public vn4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new cp4(this, (byte) 0);
    }

    private final void v(co9 co9Var) {
    }

    private final void w(co9 co9Var) {
    }

    private final void u(RecyclerView recyclerView, co9 co9Var, co9 co9Var2, int i, int i2, int i3) {
    }
}
