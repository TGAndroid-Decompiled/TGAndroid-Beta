package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class i81 implements wd, e96, a2b, qm9, df4 {
    public final byte a;
    public final c91 b;

    public i81(c91 c91Var, byte b) {
        this.a = b;
        this.b = c91Var;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        byte b = this.a;
        c91 c91Var = this.b;
        switch (b) {
            case 4:
                c91Var.A0(f);
                return;
            default:
                c91Var.H0();
                c91Var.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void a(int i) {
        cm.Y3(this.b.b);
    }

    @Override
    public final int b() {
        return this.b.V;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        de0 de0Var;
        c91 c91Var = this.b;
        ArrayList arrayList = c91Var.j0;
        if (c91Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            y81 y81Var = (y81) arrayList.get(i);
            int i2 = 0;
            if (y81Var.a == 11 && (view instanceof gk2)) {
                int i3 = y81Var.f;
                if (i3 < 0) {
                    c91Var.P = !c91Var.P;
                    c91Var.I0(true);
                    c91Var.G0();
                    return;
                }
                boolean[] zArr = c91Var.d;
                if (i3 < 0) {
                    c91Var.E0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && c91Var.D0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        uy0.APP_ERROR.a();
                        cm.D3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = y81Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((gk2) view).c(z, true);
                if (y81Var.i) {
                    while (true) {
                        if (i2 >= c91Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = c91Var.b.getChildAt(i2);
                        if (childAt instanceof gk2) {
                            c91Var.b.getClass();
                            int U = RecyclerView.U(childAt);
                            if (U >= 0 && U < arrayList.size() && ((y81) arrayList.get(U)).f < 0) {
                                ((gk2) childAt).c(c91Var.v0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                c91Var.G0();
            } else if (y81Var.c >= 0) {
                h96 h96Var = new h96(c91Var, view.getContext());
                o8 N = ek.N(c91Var, h96Var, view, f, f2);
                int i7 = ((y81) arrayList.get(i)).c;
                h96Var.g0 = i7;
                FrameLayout frameLayout = h96Var.l0;
                c8 c8Var = h96Var.c0;
                mi6 mi6Var = h96Var.a0;
                g96 g96Var = h96Var.f0;
                c8 c8Var2 = h96Var.d0;
                if (i7 == 3) {
                    c8Var2.setVisibility(0);
                    c8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    g96Var.setVisibility(8);
                    mi6Var.setVisibility(8);
                } else {
                    c8Var2.setVisibility(8);
                    c8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    g96Var.setVisibility(0);
                    mi6Var.setVisibility(0);
                }
                ArrayList d = h96Var.h0.d(i7);
                h96Var.j0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = h96Var.k0;
                if (isEmpty) {
                    t3b t3bVar = g96Var.a;
                    de0 de0Var2 = g96Var.b;
                    t3bVar.l(on6.M0(2131754468, null), false);
                    g96Var.a.setRightPadding(cm.M(8.0f));
                    de0Var2.b(0, eVar.getCurrentAccount(), null);
                    de0Var2.b(1, eVar.getCurrentAccount(), null);
                    de0Var2.b(2, eVar.getCurrentAccount(), null);
                    de0Var2.a(false);
                } else {
                    int min = Math.min(3, h96Var.j0.size());
                    g96Var.a.setRightPadding(cm.M((Math.max(0, min - 1) * 12) + 64));
                    g96Var.a.l(on6.G(h96Var.j0.size(), "ExceptionShort", Integer.valueOf(h96Var.j0.size())), false);
                    int i8 = 0;
                    while (true) {
                        de0Var = g96Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        de0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().b2(((x71) h96Var.j0.get(i8)).a));
                        i8++;
                    }
                    de0Var.a(false);
                }
                h96Var.b0.setVisibility(8);
                mi6Var.setVisibility(8);
                h96Var.g();
                h96Var.setParentWindow(N);
                h96Var.setCallback(new i81(c91Var, (byte) 1));
            }
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        c91 c91Var = this.b;
        g91 g91Var = c91Var.h0;
        LongSparseArray longSparseArray = g91Var.c;
        w81 w81Var = new w81(0L);
        Iterator it = g91Var.j.iterator();
        while (it.hasNext()) {
            f91 f91Var = (f91) it.next();
            w81Var.a(f91Var, f91Var.d);
            w81 w81Var2 = (w81) longSparseArray.get(f91Var.b);
            if (w81Var2 != null) {
                w81Var2.b(f91Var);
                if (w81Var2.c <= 0) {
                    longSparseArray.remove(f91Var.b);
                    g91Var.b.remove(w81Var2);
                }
                ArrayList e = g91Var.e(f91Var.d);
                if (e != null) {
                    e.remove(f91Var);
                }
            }
        }
        if (w81Var.c > 0) {
            c91Var.m0(w81Var, null, null);
        }
        c91Var.h0.d();
        o81 o81Var = c91Var.Q;
        if (o81Var != null) {
            o81Var.d();
            c91Var.Q.f(false);
        }
        c91Var.I0(true);
        c91Var.G0();
    }

    @Override
    public final void z0(float f, int i) {
        byte b = this.a;
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
