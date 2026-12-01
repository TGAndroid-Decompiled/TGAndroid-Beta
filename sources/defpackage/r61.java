package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class r61 implements ed, m06, ppa, fb9, y94 {
    public final byte a;
    public final l71 b;

    public r61(l71 l71Var, byte b) {
        this.a = b;
        this.b = l71Var;
    }

    @Override
    public final void D(float f, int i) {
        byte b = this.a;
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
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        tc0 tc0Var;
        l71 l71Var = this.b;
        ArrayList arrayList = l71Var.g0;
        if (l71Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            h71 h71Var = (h71) arrayList.get(i);
            int i2 = 0;
            if (h71Var.a == 11 && (view instanceof vh2)) {
                int i3 = h71Var.f;
                if (i3 < 0) {
                    l71Var.M = !l71Var.M;
                    l71Var.z0(true);
                    l71Var.x0();
                    return;
                }
                boolean[] zArr = l71Var.d;
                if (i3 < 0) {
                    l71Var.v0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && l71Var.u0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        jx0.APP_ERROR.a();
                        gl.B3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = h71Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((vh2) view).c(z, true);
                if (h71Var.i) {
                    while (true) {
                        if (i2 >= l71Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = l71Var.b.getChildAt(i2);
                        if (childAt instanceof vh2) {
                            l71Var.b.getClass();
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && S < arrayList.size() && ((h71) arrayList.get(S)).f < 0) {
                                ((vh2) childAt).c(l71Var.n0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                l71Var.x0();
            } else if (h71Var.c >= 0) {
                p06 p06Var = new p06(l71Var, view.getContext());
                m8 N = ij.N(l71Var, p06Var, view, f, f2);
                int i7 = ((h71) arrayList.get(i)).c;
                p06Var.d0 = i7;
                FrameLayout frameLayout = p06Var.i0;
                a8 a8Var = p06Var.W;
                t96 t96Var = p06Var.U;
                o06 o06Var = p06Var.c0;
                a8 a8Var2 = p06Var.a0;
                if (i7 == 3) {
                    a8Var2.setVisibility(0);
                    a8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    o06Var.setVisibility(8);
                    t96Var.setVisibility(8);
                } else {
                    a8Var2.setVisibility(8);
                    a8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    o06Var.setVisibility(0);
                    t96Var.setVisibility(0);
                }
                ArrayList d = p06Var.e0.d(i7);
                p06Var.g0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = p06Var.h0;
                if (isEmpty) {
                    ara araVar = o06Var.a;
                    tc0 tc0Var2 = o06Var.b;
                    araVar.l(ue6.M0(2131754468, null), false);
                    o06Var.a.setRightPadding(gl.M(8.0f));
                    tc0Var2.b(0, eVar.getCurrentAccount(), null);
                    tc0Var2.b(1, eVar.getCurrentAccount(), null);
                    tc0Var2.b(2, eVar.getCurrentAccount(), null);
                    tc0Var2.a(false);
                } else {
                    int min = Math.min(3, p06Var.g0.size());
                    o06Var.a.setRightPadding(gl.M((Math.max(0, min - 1) * 12) + 64));
                    o06Var.a.l(ue6.G(p06Var.g0.size(), "ExceptionShort", Integer.valueOf(p06Var.g0.size())), false);
                    int i8 = 0;
                    while (true) {
                        tc0Var = o06Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        tc0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().b2(((g61) p06Var.g0.get(i8)).a));
                        i8++;
                    }
                    tc0Var.a(false);
                }
                p06Var.V.setVisibility(8);
                t96Var.setVisibility(8);
                p06Var.g();
                p06Var.setParentWindow(N);
                p06Var.setCallback(new r61(l71Var, (byte) 1));
            }
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        l71 l71Var = this.b;
        p71 p71Var = l71Var.e0;
        LongSparseArray longSparseArray = p71Var.c;
        f71 f71Var = new f71(0L);
        Iterator it = p71Var.j.iterator();
        while (it.hasNext()) {
            o71 o71Var = (o71) it.next();
            f71Var.a(o71Var, o71Var.d);
            f71 f71Var2 = (f71) longSparseArray.get(o71Var.b);
            if (f71Var2 != null) {
                f71Var2.b(o71Var);
                if (f71Var2.c <= 0) {
                    longSparseArray.remove(o71Var.b);
                    p71Var.b.remove(f71Var2);
                }
                ArrayList e = p71Var.e(o71Var.d);
                if (e != null) {
                    e.remove(o71Var);
                }
            }
        }
        if (f71Var.c > 0) {
            l71Var.e0(f71Var, null, null);
        }
        l71Var.e0.d();
        x61 x61Var = l71Var.N;
        if (x61Var != null) {
            x61Var.d();
            l71Var.N.f(false);
        }
        l71Var.z0(true);
        l71Var.x0();
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        byte b = this.a;
        l71 l71Var = this.b;
        switch (b) {
            case 4:
                l71Var.r0(f);
                return;
            default:
                l71Var.y0();
                l71Var.fragmentView.invalidate();
                return;
        }
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
