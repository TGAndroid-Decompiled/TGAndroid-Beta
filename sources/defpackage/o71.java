package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class o71 implements vd, b36, ysa, we9, ab4 {
    public final byte a;
    public final i81 b;

    public o71(i81 i81Var, byte b) {
        this.a = b;
        this.b = i81Var;
    }

    @Override
    public final void D(float f, int i) {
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
    public final void c(float f, float f2, int i, View view) {
        rd0 rd0Var;
        i81 i81Var = this.b;
        ArrayList arrayList = i81Var.g0;
        if (i81Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            e81 e81Var = (e81) arrayList.get(i);
            int i2 = 0;
            if (e81Var.a == 11 && (view instanceof ri2)) {
                int i3 = e81Var.f;
                if (i3 < 0) {
                    i81Var.M = !i81Var.M;
                    i81Var.A0(true);
                    i81Var.y0();
                    return;
                }
                boolean[] zArr = i81Var.d;
                if (i3 < 0) {
                    i81Var.w0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && i81Var.v0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        gy0.APP_ERROR.a();
                        bm.D3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = e81Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((ri2) view).c(z, true);
                if (e81Var.i) {
                    while (true) {
                        if (i2 >= i81Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = i81Var.b.getChildAt(i2);
                        if (childAt instanceof ri2) {
                            i81Var.b.getClass();
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && S < arrayList.size() && ((e81) arrayList.get(S)).f < 0) {
                                ((ri2) childAt).c(i81Var.o0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                i81Var.y0();
            } else if (e81Var.c >= 0) {
                e36 e36Var = new e36(i81Var, view.getContext());
                o8 N = dk.N(i81Var, e36Var, view, f, f2);
                int i7 = ((e81) arrayList.get(i)).c;
                e36Var.d0 = i7;
                FrameLayout frameLayout = e36Var.i0;
                c8 c8Var = e36Var.W;
                ic6 ic6Var = e36Var.U;
                d36 d36Var = e36Var.c0;
                c8 c8Var2 = e36Var.a0;
                if (i7 == 3) {
                    c8Var2.setVisibility(0);
                    c8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    d36Var.setVisibility(8);
                    ic6Var.setVisibility(8);
                } else {
                    c8Var2.setVisibility(8);
                    c8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    d36Var.setVisibility(0);
                    ic6Var.setVisibility(0);
                }
                ArrayList d = e36Var.e0.d(i7);
                e36Var.g0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = e36Var.h0;
                if (isEmpty) {
                    qua quaVar = d36Var.a;
                    rd0 rd0Var2 = d36Var.b;
                    quaVar.l(kh6.M0(2131754468, null), false);
                    d36Var.a.setRightPadding(bm.M(8.0f));
                    rd0Var2.b(0, eVar.getCurrentAccount(), null);
                    rd0Var2.b(1, eVar.getCurrentAccount(), null);
                    rd0Var2.b(2, eVar.getCurrentAccount(), null);
                    rd0Var2.a(false);
                } else {
                    int min = Math.min(3, e36Var.g0.size());
                    d36Var.a.setRightPadding(bm.M((Math.max(0, min - 1) * 12) + 64));
                    d36Var.a.l(kh6.G(e36Var.g0.size(), "ExceptionShort", Integer.valueOf(e36Var.g0.size())), false);
                    int i8 = 0;
                    while (true) {
                        rd0Var = d36Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        rd0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().b2(((d71) e36Var.g0.get(i8)).a));
                        i8++;
                    }
                    rd0Var.a(false);
                }
                e36Var.V.setVisibility(8);
                ic6Var.setVisibility(8);
                e36Var.g();
                e36Var.setParentWindow(N);
                e36Var.setCallback(new o71(i81Var, (byte) 1));
            }
        }
    }

    @Override
    public final void m(de deVar, int i) {
        i81 i81Var = this.b;
        m81 m81Var = i81Var.e0;
        LongSparseArray longSparseArray = m81Var.c;
        c81 c81Var = new c81(0L);
        Iterator it = m81Var.j.iterator();
        while (it.hasNext()) {
            l81 l81Var = (l81) it.next();
            c81Var.a(l81Var, l81Var.d);
            c81 c81Var2 = (c81) longSparseArray.get(l81Var.b);
            if (c81Var2 != null) {
                c81Var2.b(l81Var);
                if (c81Var2.c <= 0) {
                    longSparseArray.remove(l81Var.b);
                    m81Var.b.remove(c81Var2);
                }
                ArrayList e = m81Var.e(l81Var.d);
                if (e != null) {
                    e.remove(l81Var);
                }
            }
        }
        if (c81Var.c > 0) {
            i81Var.f0(c81Var, null, null);
        }
        i81Var.e0.d();
        u71 u71Var = i81Var.N;
        if (u71Var != null) {
            u71Var.d();
            i81Var.N.f(false);
        }
        i81Var.A0(true);
        i81Var.y0();
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        byte b = this.a;
        i81 i81Var = this.b;
        switch (b) {
            case 4:
                i81Var.s0(f);
                return;
            default:
                i81Var.z0();
                i81Var.fragmentView.invalidate();
                return;
        }
    }

    private final void d(float f, int i) {
    }

    private final void e(float f, int i) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
