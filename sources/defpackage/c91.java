package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class c91 implements ve, ea6, g3b, do9, ag4 {
    public final byte a;
    public final x91 b;

    public c91(x91 x91Var, byte b) {
        this.a = b;
        this.b = x91Var;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        byte b = this.a;
        x91 x91Var = this.b;
        switch (b) {
            case 4:
                x91Var.A0(f);
                return;
            default:
                x91Var.H0();
                x91Var.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void a(int i) {
        an.a4(this.b.b);
    }

    @Override
    public final int b() {
        return this.b.V;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        bf0 bf0Var;
        x91 x91Var = this.b;
        ArrayList arrayList = x91Var.j0;
        if (x91Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            s91 s91Var = (s91) arrayList.get(i);
            int i2 = 0;
            if (s91Var.a == 11 && (view instanceof al2)) {
                int i3 = s91Var.f;
                if (i3 < 0) {
                    x91Var.P = !x91Var.P;
                    x91Var.I0(true);
                    x91Var.G0();
                    return;
                }
                boolean[] zArr = x91Var.d;
                if (i3 < 0) {
                    x91Var.E0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && x91Var.D0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        oz0.APP_ERROR.a();
                        an.F3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = s91Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((al2) view).c(z, true);
                if (s91Var.i) {
                    while (true) {
                        if (i2 >= x91Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = x91Var.b.getChildAt(i2);
                        if (childAt instanceof al2) {
                            x91Var.b.getClass();
                            int U = RecyclerView.U(childAt);
                            if (U >= 0 && U < arrayList.size() && ((s91) arrayList.get(U)).f < 0) {
                                ((al2) childAt).c(x91Var.w0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                x91Var.G0();
            } else if (s91Var.c >= 0) {
                ha6 ha6Var = new ha6(x91Var, view.getContext());
                o8 N = dl.N(x91Var, ha6Var, view, f, f2);
                int i7 = ((s91) arrayList.get(i)).c;
                ha6Var.g0 = i7;
                FrameLayout frameLayout = ha6Var.l0;
                c8 c8Var = ha6Var.c0;
                pj6 pj6Var = ha6Var.a0;
                ga6 ga6Var = ha6Var.f0;
                c8 c8Var2 = ha6Var.d0;
                if (i7 == 3) {
                    c8Var2.setVisibility(0);
                    c8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    ga6Var.setVisibility(8);
                    pj6Var.setVisibility(8);
                } else {
                    c8Var2.setVisibility(8);
                    c8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    ga6Var.setVisibility(0);
                    pj6Var.setVisibility(0);
                }
                ArrayList d = ha6Var.h0.d(i7);
                ha6Var.j0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = ha6Var.k0;
                if (isEmpty) {
                    i5b i5bVar = ga6Var.a;
                    bf0 bf0Var2 = ga6Var.b;
                    i5bVar.l(qo6.M0(2131754468, null), false);
                    ga6Var.a.setRightPadding(an.M(8.0f));
                    bf0Var2.b(0, eVar.getCurrentAccount(), null);
                    bf0Var2.b(1, eVar.getCurrentAccount(), null);
                    bf0Var2.b(2, eVar.getCurrentAccount(), null);
                    bf0Var2.a(false);
                } else {
                    int min = Math.min(3, ha6Var.j0.size());
                    ga6Var.a.setRightPadding(an.M((Math.max(0, min - 1) * 12) + 64));
                    ga6Var.a.l(qo6.G(ha6Var.j0.size(), "ExceptionShort", Integer.valueOf(ha6Var.j0.size())), false);
                    int i8 = 0;
                    while (true) {
                        bf0Var = ga6Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        bf0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().f2(((r81) ha6Var.j0.get(i8)).a));
                        i8++;
                    }
                    bf0Var.a(false);
                }
                ha6Var.b0.setVisibility(8);
                pj6Var.setVisibility(8);
                ha6Var.g();
                ha6Var.setParentWindow(N);
                ha6Var.setCallback(new c91(x91Var, (byte) 1));
            }
        }
    }

    @Override
    public final void e0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void o(df dfVar, int i) {
        x91 x91Var = this.b;
        ba1 ba1Var = x91Var.h0;
        LongSparseArray longSparseArray = ba1Var.c;
        q91 q91Var = new q91(0L);
        Iterator it = ba1Var.j.iterator();
        while (it.hasNext()) {
            aa1 aa1Var = (aa1) it.next();
            q91Var.a(aa1Var, aa1Var.d);
            q91 q91Var2 = (q91) longSparseArray.get(aa1Var.b);
            if (q91Var2 != null) {
                q91Var2.b(aa1Var);
                if (q91Var2.c <= 0) {
                    longSparseArray.remove(aa1Var.b);
                    ba1Var.b.remove(q91Var2);
                }
                ArrayList e = ba1Var.e(aa1Var.d);
                if (e != null) {
                    e.remove(aa1Var);
                }
            }
        }
        if (q91Var.c > 0) {
            x91Var.n0(q91Var, null, null);
        }
        x91Var.h0.d();
        i91 i91Var = x91Var.Q;
        if (i91Var != null) {
            i91Var.d();
            x91Var.Q.f(false);
        }
        x91Var.I0(true);
        x91Var.G0();
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    private final void c(float f, int i) {
    }

    private final void e(float f, int i) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
