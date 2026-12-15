package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class r71 implements vd, a46, gua, vf9, qb4 {
    public final byte a;
    public final l81 b;

    public r71(l81 l81Var, byte b) {
        this.a = b;
        this.b = l81Var;
    }

    @Override
    public final void E(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void a(int i) {
        bm.Y3(this.b.b);
    }

    @Override
    public final int b() {
        return this.b.S;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        sd0 sd0Var;
        l81 l81Var = this.b;
        ArrayList arrayList = l81Var.g0;
        if (l81Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            h81 h81Var = (h81) arrayList.get(i);
            int i2 = 0;
            if (h81Var.a == 11 && (view instanceof dj2)) {
                int i3 = h81Var.f;
                if (i3 < 0) {
                    l81Var.M = !l81Var.M;
                    l81Var.B0(true);
                    l81Var.z0();
                    return;
                }
                boolean[] zArr = l81Var.d;
                if (i3 < 0) {
                    l81Var.x0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && l81Var.w0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        gy0.APP_ERROR.a();
                        bm.D3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = h81Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((dj2) view).c(z, true);
                if (h81Var.i) {
                    while (true) {
                        if (i2 >= l81Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = l81Var.b.getChildAt(i2);
                        if (childAt instanceof dj2) {
                            l81Var.b.getClass();
                            int T = RecyclerView.T(childAt);
                            if (T >= 0 && T < arrayList.size() && ((h81) arrayList.get(T)).f < 0) {
                                ((dj2) childAt).c(l81Var.p0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                l81Var.z0();
            } else if (h81Var.c >= 0) {
                d46 d46Var = new d46(l81Var, view.getContext());
                o8 N = dk.N(l81Var, d46Var, view, f, f2);
                int i7 = ((h81) arrayList.get(i)).c;
                d46Var.d0 = i7;
                FrameLayout frameLayout = d46Var.i0;
                c8 c8Var = d46Var.W;
                id6 id6Var = d46Var.U;
                c46 c46Var = d46Var.c0;
                c8 c8Var2 = d46Var.a0;
                if (i7 == 3) {
                    c8Var2.setVisibility(0);
                    c8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    c46Var.setVisibility(8);
                    id6Var.setVisibility(8);
                } else {
                    c8Var2.setVisibility(8);
                    c8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    c46Var.setVisibility(0);
                    id6Var.setVisibility(0);
                }
                ArrayList d = d46Var.e0.d(i7);
                d46Var.g0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = d46Var.h0;
                if (isEmpty) {
                    yva yvaVar = c46Var.a;
                    sd0 sd0Var2 = c46Var.b;
                    yvaVar.l(ki6.M0(2131754468, null), false);
                    c46Var.a.setRightPadding(bm.M(8.0f));
                    sd0Var2.b(0, eVar.getCurrentAccount(), null);
                    sd0Var2.b(1, eVar.getCurrentAccount(), null);
                    sd0Var2.b(2, eVar.getCurrentAccount(), null);
                    sd0Var2.a(false);
                } else {
                    int min = Math.min(3, d46Var.g0.size());
                    c46Var.a.setRightPadding(bm.M((Math.max(0, min - 1) * 12) + 64));
                    c46Var.a.l(ki6.G(d46Var.g0.size(), "ExceptionShort", Integer.valueOf(d46Var.g0.size())), false);
                    int i8 = 0;
                    while (true) {
                        sd0Var = c46Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        sd0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().b2(((g71) d46Var.g0.get(i8)).a));
                        i8++;
                    }
                    sd0Var.a(false);
                }
                d46Var.V.setVisibility(8);
                id6Var.setVisibility(8);
                d46Var.g();
                d46Var.setParentWindow(N);
                d46Var.setCallback(new r71(l81Var, (byte) 1));
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        l81 l81Var = this.b;
        p81 p81Var = l81Var.e0;
        LongSparseArray longSparseArray = p81Var.c;
        f81 f81Var = new f81(0L);
        Iterator it = p81Var.j.iterator();
        while (it.hasNext()) {
            o81 o81Var = (o81) it.next();
            f81Var.a(o81Var, o81Var.d);
            f81 f81Var2 = (f81) longSparseArray.get(o81Var.b);
            if (f81Var2 != null) {
                f81Var2.b(o81Var);
                if (f81Var2.c <= 0) {
                    longSparseArray.remove(o81Var.b);
                    p81Var.b.remove(f81Var2);
                }
                ArrayList e = p81Var.e(o81Var.d);
                if (e != null) {
                    e.remove(o81Var);
                }
            }
        }
        if (f81Var.c > 0) {
            l81Var.g0(f81Var, null, null);
        }
        l81Var.e0.d();
        x71 x71Var = l81Var.N;
        if (x71Var != null) {
            x71Var.d();
            l81Var.N.f(false);
        }
        l81Var.B0(true);
        l81Var.z0();
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        byte b = this.a;
        l81 l81Var = this.b;
        switch (b) {
            case 4:
                l81Var.t0(f);
                return;
            default:
                l81Var.A0();
                l81Var.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
