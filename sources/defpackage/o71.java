package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class o71 implements ud, z26, rsa, ne9, za4 {
    public final byte a;
    public final i81 b;

    public o71(i81 i81Var, byte b) {
        this.a = b;
        this.b = i81Var;
    }

    @Override
    public final void I(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void a(int i) {
        am.Y3(this.b.b);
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
                    i81Var.B0(true);
                    i81Var.z0();
                    return;
                }
                boolean[] zArr = i81Var.d;
                if (i3 < 0) {
                    i81Var.x0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && i81Var.w0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        gy0.APP_ERROR.a();
                        am.D3(-3.0f, view, null);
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
                                ((ri2) childAt).c(i81Var.p0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                i81Var.z0();
            } else if (e81Var.c >= 0) {
                c36 c36Var = new c36(i81Var, view.getContext());
                o8 N = ck.N(i81Var, c36Var, view, f, f2);
                int i7 = ((e81) arrayList.get(i)).c;
                c36Var.d0 = i7;
                FrameLayout frameLayout = c36Var.i0;
                c8 c8Var = c36Var.W;
                hc6 hc6Var = c36Var.U;
                b36 b36Var = c36Var.c0;
                c8 c8Var2 = c36Var.a0;
                if (i7 == 3) {
                    c8Var2.setVisibility(0);
                    c8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    b36Var.setVisibility(8);
                    hc6Var.setVisibility(8);
                } else {
                    c8Var2.setVisibility(8);
                    c8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    b36Var.setVisibility(0);
                    hc6Var.setVisibility(0);
                }
                ArrayList d = c36Var.e0.d(i7);
                c36Var.g0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = c36Var.h0;
                if (isEmpty) {
                    kua kuaVar = b36Var.a;
                    rd0 rd0Var2 = b36Var.b;
                    kuaVar.l(jh6.M0(2131754468, null), false);
                    b36Var.a.setRightPadding(am.M(8.0f));
                    rd0Var2.b(0, eVar.getCurrentAccount(), null);
                    rd0Var2.b(1, eVar.getCurrentAccount(), null);
                    rd0Var2.b(2, eVar.getCurrentAccount(), null);
                    rd0Var2.a(false);
                } else {
                    int min = Math.min(3, c36Var.g0.size());
                    b36Var.a.setRightPadding(am.M((Math.max(0, min - 1) * 12) + 64));
                    b36Var.a.l(jh6.G(c36Var.g0.size(), "ExceptionShort", Integer.valueOf(c36Var.g0.size())), false);
                    int i8 = 0;
                    while (true) {
                        rd0Var = b36Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        rd0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().b2(((d71) c36Var.g0.get(i8)).a));
                        i8++;
                    }
                    rd0Var.a(false);
                }
                c36Var.V.setVisibility(8);
                hc6Var.setVisibility(8);
                c36Var.g();
                c36Var.setParentWindow(N);
                c36Var.setCallback(new o71(i81Var, (byte) 1));
            }
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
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
            i81Var.g0(c81Var, null, null);
        }
        i81Var.e0.d();
        u71 u71Var = i81Var.N;
        if (u71Var != null) {
            u71Var.d();
            i81Var.N.f(false);
        }
        i81Var.B0(true);
        i81Var.z0();
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        byte b = this.a;
        i81 i81Var = this.b;
        switch (b) {
            case 4:
                i81Var.t0(f);
                return;
            default:
                i81Var.A0();
                i81Var.fragmentView.invalidate();
                return;
        }
    }

    private final void d(float f, int i) {
    }

    private final void e(float f, int i) {
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
