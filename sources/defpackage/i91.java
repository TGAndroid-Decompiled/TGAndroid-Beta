package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class i91 implements we, ma6, o3b, jo9, hg4 {
    public final byte a;
    public final da1 b;

    public i91(da1 da1Var, byte b) {
        this.a = b;
        this.b = da1Var;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void a(int i) {
        cn.Z3(this.b.b);
    }

    @Override
    public final int b() {
        return this.b.V;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        df0 df0Var;
        da1 da1Var = this.b;
        ArrayList arrayList = da1Var.j0;
        if (da1Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            y91 y91Var = (y91) arrayList.get(i);
            int i2 = 0;
            if (y91Var.a == 11 && (view instanceof jl2)) {
                int i3 = y91Var.f;
                if (i3 < 0) {
                    da1Var.P = !da1Var.P;
                    da1Var.I0(true);
                    da1Var.G0();
                    return;
                }
                boolean[] zArr = da1Var.d;
                if (i3 < 0) {
                    da1Var.E0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && da1Var.D0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        tz0.APP_ERROR.a();
                        cn.E3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = y91Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((jl2) view).c(z, true);
                if (y91Var.i) {
                    while (true) {
                        if (i2 >= da1Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = da1Var.b.getChildAt(i2);
                        if (childAt instanceof jl2) {
                            da1Var.b.getClass();
                            int U = RecyclerView.U(childAt);
                            if (U >= 0 && U < arrayList.size() && ((y91) arrayList.get(U)).f < 0) {
                                ((jl2) childAt).c(da1Var.w0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                da1Var.G0();
            } else if (y91Var.c >= 0) {
                pa6 pa6Var = new pa6(da1Var, view.getContext());
                o8 N = el.N(da1Var, pa6Var, view, f, f2);
                int i7 = ((y91) arrayList.get(i)).c;
                pa6Var.g0 = i7;
                FrameLayout frameLayout = pa6Var.l0;
                c8 c8Var = pa6Var.c0;
                vj6 vj6Var = pa6Var.a0;
                oa6 oa6Var = pa6Var.f0;
                c8 c8Var2 = pa6Var.d0;
                if (i7 == 3) {
                    c8Var2.setVisibility(0);
                    c8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    oa6Var.setVisibility(8);
                    vj6Var.setVisibility(8);
                } else {
                    c8Var2.setVisibility(8);
                    c8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    oa6Var.setVisibility(0);
                    vj6Var.setVisibility(0);
                }
                ArrayList d = pa6Var.h0.d(i7);
                pa6Var.j0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = pa6Var.k0;
                if (isEmpty) {
                    p5b p5bVar = oa6Var.a;
                    df0 df0Var2 = oa6Var.b;
                    p5bVar.l(xo6.M0(2131754468, null), false);
                    oa6Var.a.setRightPadding(cn.M(8.0f));
                    df0Var2.b(0, eVar.getCurrentAccount(), null);
                    df0Var2.b(1, eVar.getCurrentAccount(), null);
                    df0Var2.b(2, eVar.getCurrentAccount(), null);
                    df0Var2.a(false);
                } else {
                    int min = Math.min(3, pa6Var.j0.size());
                    oa6Var.a.setRightPadding(cn.M((Math.max(0, min - 1) * 12) + 64));
                    oa6Var.a.l(xo6.G(pa6Var.j0.size(), "ExceptionShort", Integer.valueOf(pa6Var.j0.size())), false);
                    int i8 = 0;
                    while (true) {
                        df0Var = oa6Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        df0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().e2(((x81) pa6Var.j0.get(i8)).a));
                        i8++;
                    }
                    df0Var.a(false);
                }
                pa6Var.b0.setVisibility(8);
                vj6Var.setVisibility(8);
                pa6Var.g();
                pa6Var.setParentWindow(N);
                pa6Var.setCallback(new i91(da1Var, (byte) 1));
            }
        }
    }

    @Override
    public final void v0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        byte b = this.a;
        da1 da1Var = this.b;
        switch (b) {
            case 4:
                da1Var.A0(f);
                return;
            default:
                da1Var.H0();
                da1Var.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        da1 da1Var = this.b;
        ha1 ha1Var = da1Var.h0;
        LongSparseArray longSparseArray = ha1Var.c;
        w91 w91Var = new w91(0L);
        Iterator it = ha1Var.j.iterator();
        while (it.hasNext()) {
            ga1 ga1Var = (ga1) it.next();
            w91Var.a(ga1Var, ga1Var.d);
            w91 w91Var2 = (w91) longSparseArray.get(ga1Var.b);
            if (w91Var2 != null) {
                w91Var2.b(ga1Var);
                if (w91Var2.c <= 0) {
                    longSparseArray.remove(ga1Var.b);
                    ha1Var.b.remove(w91Var2);
                }
                ArrayList e = ha1Var.e(ga1Var.d);
                if (e != null) {
                    e.remove(ga1Var);
                }
            }
        }
        if (w91Var.c > 0) {
            da1Var.m0(w91Var, null, null);
        }
        da1Var.h0.d();
        o91 o91Var = da1Var.Q;
        if (o91Var != null) {
            o91Var.d();
            da1Var.Q.f(false);
        }
        da1Var.I0(true);
        da1Var.G0();
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
