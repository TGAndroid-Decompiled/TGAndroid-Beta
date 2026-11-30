package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class g61 implements ed, my5, ena, a99, b94 {
    public final byte a;
    public final a71 b;

    public g61(a71 a71Var, byte b) {
        this.a = b;
        this.b = a71Var;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final void a(int i) {
        gl.W3(this.b.b);
    }

    @Override
    public final int b() {
        return this.b.S;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        jc0 jc0Var;
        a71 a71Var = this.b;
        ArrayList arrayList = a71Var.g0;
        if (a71Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            w61 w61Var = (w61) arrayList.get(i);
            int i2 = 0;
            if (w61Var.a == 11 && (view instanceof bh2)) {
                int i3 = w61Var.f;
                if (i3 < 0) {
                    a71Var.M = !a71Var.M;
                    a71Var.z0(true);
                    a71Var.x0();
                    return;
                }
                boolean[] zArr = a71Var.d;
                if (i3 < 0) {
                    a71Var.u0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && a71Var.t0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        yw0.APP_ERROR.a();
                        gl.B3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = w61Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((bh2) view).c(z, true);
                if (w61Var.i) {
                    while (true) {
                        if (i2 >= a71Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = a71Var.b.getChildAt(i2);
                        if (childAt instanceof bh2) {
                            a71Var.b.getClass();
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && S < arrayList.size() && ((w61) arrayList.get(S)).f < 0) {
                                ((bh2) childAt).c(a71Var.m0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                a71Var.x0();
            } else if (w61Var.c >= 0) {
                py5 py5Var = new py5(a71Var, view.getContext());
                m8 N = ij.N(a71Var, py5Var, view, f, f2);
                int i7 = ((w61) arrayList.get(i)).c;
                py5Var.d0 = i7;
                FrameLayout frameLayout = py5Var.i0;
                a8 a8Var = py5Var.W;
                s76 s76Var = py5Var.U;
                oy5 oy5Var = py5Var.c0;
                a8 a8Var2 = py5Var.a0;
                if (i7 == 3) {
                    a8Var2.setVisibility(0);
                    a8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    oy5Var.setVisibility(8);
                    s76Var.setVisibility(8);
                } else {
                    a8Var2.setVisibility(8);
                    a8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    oy5Var.setVisibility(0);
                    s76Var.setVisibility(0);
                }
                ArrayList d = py5Var.e0.d(i7);
                py5Var.g0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = py5Var.h0;
                if (isEmpty) {
                    qoa qoaVar = oy5Var.a;
                    jc0 jc0Var2 = oy5Var.b;
                    qoaVar.l(sc6.M0(2131754468, null), false);
                    oy5Var.a.setRightPadding(gl.M(8.0f));
                    jc0Var2.b(0, eVar.getCurrentAccount(), null);
                    jc0Var2.b(1, eVar.getCurrentAccount(), null);
                    jc0Var2.b(2, eVar.getCurrentAccount(), null);
                    jc0Var2.a(false);
                } else {
                    int min = Math.min(3, py5Var.g0.size());
                    oy5Var.a.setRightPadding(gl.M((Math.max(0, min - 1) * 12) + 64));
                    oy5Var.a.l(sc6.G(py5Var.g0.size(), "ExceptionShort", Integer.valueOf(py5Var.g0.size())), false);
                    int i8 = 0;
                    while (true) {
                        jc0Var = oy5Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        jc0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().b2(((v51) py5Var.g0.get(i8)).a));
                        i8++;
                    }
                    jc0Var.a(false);
                }
                py5Var.V.setVisibility(8);
                s76Var.setVisibility(8);
                py5Var.g();
                py5Var.setParentWindow(N);
                py5Var.setCallback(new g61(a71Var, (byte) 1));
            }
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        byte b = this.a;
        a71 a71Var = this.b;
        switch (b) {
            case 4:
                a71Var.q0(f);
                return;
            default:
                a71Var.y0();
                a71Var.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void v0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void w(hd hdVar, int i) {
        a71 a71Var = this.b;
        e71 e71Var = a71Var.e0;
        LongSparseArray longSparseArray = e71Var.c;
        u61 u61Var = new u61(0L);
        Iterator it = e71Var.j.iterator();
        while (it.hasNext()) {
            d71 d71Var = (d71) it.next();
            u61Var.a(d71Var, d71Var.d);
            u61 u61Var2 = (u61) longSparseArray.get(d71Var.b);
            if (u61Var2 != null) {
                u61Var2.b(d71Var);
                if (u61Var2.c <= 0) {
                    longSparseArray.remove(d71Var.b);
                    e71Var.b.remove(u61Var2);
                }
                ArrayList e = e71Var.e(d71Var.d);
                if (e != null) {
                    e.remove(d71Var);
                }
            }
        }
        if (u61Var.c > 0) {
            a71Var.d0(u61Var, null, null);
        }
        a71Var.e0.d();
        m61 m61Var = a71Var.N;
        if (m61Var != null) {
            m61Var.d();
            a71Var.N.f(false);
        }
        a71Var.z0(true);
        a71Var.x0();
    }

    private final void c(float f, int i) {
    }

    private final void e(float f, int i) {
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
