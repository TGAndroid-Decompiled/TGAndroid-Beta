package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class m71 implements te, x06, jna, gb9, ka4 {
    public final byte a;
    public final h81 b;

    public m71(h81 h81Var, byte b) {
        this.a = b;
        this.b = h81Var;
    }

    @Override
    public final void G0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        byte b = this.a;
        h81 h81Var = this.b;
        switch (b) {
            case 4:
                h81Var.z0(f);
                return;
            default:
                h81Var.H0();
                h81Var.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void a(int i) {
        pm.a4(this.b.b);
    }

    @Override
    public final int b() {
        return this.b.V;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        de0 de0Var;
        h81 h81Var = this.b;
        ArrayList arrayList = h81Var.j0;
        if (h81Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            c81 c81Var = (c81) arrayList.get(i);
            int i2 = 0;
            if (c81Var.a == 11 && (view instanceof bh2)) {
                int i3 = c81Var.f;
                if (i3 < 0) {
                    h81Var.P = !h81Var.P;
                    h81Var.I0(true);
                    h81Var.F0();
                    return;
                }
                boolean[] zArr = h81Var.d;
                if (i3 < 0) {
                    h81Var.D0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && h81Var.C0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        dy0.APP_ERROR.a();
                        pm.F3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = c81Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((bh2) view).c(z, true);
                if (c81Var.i) {
                    while (true) {
                        if (i2 >= h81Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = h81Var.b.getChildAt(i2);
                        if (childAt instanceof bh2) {
                            h81Var.b.getClass();
                            int U = RecyclerView.U(childAt);
                            if (U >= 0 && U < arrayList.size() && ((c81) arrayList.get(U)).f < 0) {
                                ((bh2) childAt).c(h81Var.v0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                h81Var.F0();
            } else if (c81Var.c >= 0) {
                a16 a16Var = new a16(h81Var, view.getContext());
                o8 N = sk.N(h81Var, a16Var, view, f, f2);
                int i7 = ((c81) arrayList.get(i)).c;
                a16Var.g0 = i7;
                FrameLayout frameLayout = a16Var.l0;
                c8 c8Var = a16Var.c0;
                aa6 aa6Var = a16Var.a0;
                z06 z06Var = a16Var.f0;
                c8 c8Var2 = a16Var.d0;
                if (i7 == 3) {
                    c8Var2.setVisibility(0);
                    c8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    z06Var.setVisibility(8);
                    aa6Var.setVisibility(8);
                } else {
                    c8Var2.setVisibility(8);
                    c8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    z06Var.setVisibility(0);
                    aa6Var.setVisibility(0);
                }
                ArrayList d = a16Var.h0.d(i7);
                a16Var.j0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = a16Var.k0;
                if (isEmpty) {
                    kpa kpaVar = z06Var.a;
                    de0 de0Var2 = z06Var.b;
                    kpaVar.l(rf6.M0(2131754468, null), false);
                    z06Var.a.setRightPadding(pm.M(8.0f));
                    de0Var2.b(0, eVar.getCurrentAccount(), null);
                    de0Var2.b(1, eVar.getCurrentAccount(), null);
                    de0Var2.b(2, eVar.getCurrentAccount(), null);
                    de0Var2.a(false);
                } else {
                    int min = Math.min(3, a16Var.j0.size());
                    z06Var.a.setRightPadding(pm.M((Math.max(0, min - 1) * 12) + 64));
                    z06Var.a.l(rf6.G(a16Var.j0.size(), "ExceptionShort", Integer.valueOf(a16Var.j0.size())), false);
                    int i8 = 0;
                    while (true) {
                        de0Var = z06Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        de0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().f2(((c71) a16Var.j0.get(i8)).a));
                        i8++;
                    }
                    de0Var.a(false);
                }
                a16Var.b0.setVisibility(8);
                aa6Var.setVisibility(8);
                a16Var.g();
                a16Var.setParentWindow(N);
                a16Var.setCallback(new m71(h81Var, (byte) 1));
            }
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        h81 h81Var = this.b;
        l81 l81Var = h81Var.h0;
        LongSparseArray longSparseArray = l81Var.c;
        a81 a81Var = new a81(0L);
        Iterator it = l81Var.j.iterator();
        while (it.hasNext()) {
            k81 k81Var = (k81) it.next();
            a81Var.a(k81Var, k81Var.d);
            a81 a81Var2 = (a81) longSparseArray.get(k81Var.b);
            if (a81Var2 != null) {
                a81Var2.b(k81Var);
                if (a81Var2.c <= 0) {
                    longSparseArray.remove(k81Var.b);
                    l81Var.b.remove(a81Var2);
                }
                ArrayList e = l81Var.e(k81Var.d);
                if (e != null) {
                    e.remove(k81Var);
                }
            }
        }
        if (a81Var.c > 0) {
            h81Var.m0(a81Var, null, null);
        }
        h81Var.h0.d();
        s71 s71Var = h81Var.Q;
        if (s71Var != null) {
            s71Var.d();
            h81Var.Q.f(false);
        }
        h81Var.I0(true);
        h81Var.F0();
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
