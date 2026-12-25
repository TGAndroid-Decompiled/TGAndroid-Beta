package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class g91 implements we, ja6, o2b, jn9, fg4 {
    public final byte a;
    public final ba1 b;

    public g91(ba1 ba1Var, byte b) {
        this.a = b;
        this.b = ba1Var;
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
        ba1 ba1Var = this.b;
        ArrayList arrayList = ba1Var.j0;
        if (ba1Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            w91 w91Var = (w91) arrayList.get(i);
            int i2 = 0;
            if (w91Var.a == 11 && (view instanceof hl2)) {
                int i3 = w91Var.f;
                if (i3 < 0) {
                    ba1Var.P = !ba1Var.P;
                    ba1Var.I0(true);
                    ba1Var.G0();
                    return;
                }
                boolean[] zArr = ba1Var.d;
                if (i3 < 0) {
                    ba1Var.E0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && ba1Var.D0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        sz0.APP_ERROR.a();
                        cn.E3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = w91Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((hl2) view).c(z, true);
                if (w91Var.i) {
                    while (true) {
                        if (i2 >= ba1Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = ba1Var.b.getChildAt(i2);
                        if (childAt instanceof hl2) {
                            ba1Var.b.getClass();
                            int U = RecyclerView.U(childAt);
                            if (U >= 0 && U < arrayList.size() && ((w91) arrayList.get(U)).f < 0) {
                                ((hl2) childAt).c(ba1Var.w0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                ba1Var.G0();
            } else if (w91Var.c >= 0) {
                ma6 ma6Var = new ma6(ba1Var, view.getContext());
                o8 N = el.N(ba1Var, ma6Var, view, f, f2);
                int i7 = ((w91) arrayList.get(i)).c;
                ma6Var.g0 = i7;
                FrameLayout frameLayout = ma6Var.l0;
                c8 c8Var = ma6Var.c0;
                tj6 tj6Var = ma6Var.a0;
                la6 la6Var = ma6Var.f0;
                c8 c8Var2 = ma6Var.d0;
                if (i7 == 3) {
                    c8Var2.setVisibility(0);
                    c8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    la6Var.setVisibility(8);
                    tj6Var.setVisibility(8);
                } else {
                    c8Var2.setVisibility(8);
                    c8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    la6Var.setVisibility(0);
                    tj6Var.setVisibility(0);
                }
                ArrayList d = ma6Var.h0.d(i7);
                ma6Var.j0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = ma6Var.k0;
                if (isEmpty) {
                    q4b q4bVar = la6Var.a;
                    df0 df0Var2 = la6Var.b;
                    q4bVar.l(uo6.M0(2131754468, null), false);
                    la6Var.a.setRightPadding(cn.M(8.0f));
                    df0Var2.b(0, eVar.getCurrentAccount(), null);
                    df0Var2.b(1, eVar.getCurrentAccount(), null);
                    df0Var2.b(2, eVar.getCurrentAccount(), null);
                    df0Var2.a(false);
                } else {
                    int min = Math.min(3, ma6Var.j0.size());
                    la6Var.a.setRightPadding(cn.M((Math.max(0, min - 1) * 12) + 64));
                    la6Var.a.l(uo6.G(ma6Var.j0.size(), "ExceptionShort", Integer.valueOf(ma6Var.j0.size())), false);
                    int i8 = 0;
                    while (true) {
                        df0Var = la6Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        df0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().f2(((v81) ma6Var.j0.get(i8)).a));
                        i8++;
                    }
                    df0Var.a(false);
                }
                ma6Var.b0.setVisibility(8);
                tj6Var.setVisibility(8);
                ma6Var.g();
                ma6Var.setParentWindow(N);
                ma6Var.setCallback(new g91(ba1Var, (byte) 1));
            }
        }
    }

    @Override
    public final void u0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        byte b = this.a;
        ba1 ba1Var = this.b;
        switch (b) {
            case 4:
                ba1Var.A0(f);
                return;
            default:
                ba1Var.H0();
                ba1Var.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        ba1 ba1Var = this.b;
        fa1 fa1Var = ba1Var.h0;
        LongSparseArray longSparseArray = fa1Var.c;
        u91 u91Var = new u91(0L);
        Iterator it = fa1Var.j.iterator();
        while (it.hasNext()) {
            ea1 ea1Var = (ea1) it.next();
            u91Var.a(ea1Var, ea1Var.d);
            u91 u91Var2 = (u91) longSparseArray.get(ea1Var.b);
            if (u91Var2 != null) {
                u91Var2.b(ea1Var);
                if (u91Var2.c <= 0) {
                    longSparseArray.remove(ea1Var.b);
                    fa1Var.b.remove(u91Var2);
                }
                ArrayList e = fa1Var.e(ea1Var.d);
                if (e != null) {
                    e.remove(ea1Var);
                }
            }
        }
        if (u91Var.c > 0) {
            ba1Var.m0(u91Var, null, null);
        }
        ba1Var.h0.d();
        m91 m91Var = ba1Var.Q;
        if (m91Var != null) {
            m91Var.d();
            ba1Var.Q.f(false);
        }
        ba1Var.I0(true);
        ba1Var.G0();
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
