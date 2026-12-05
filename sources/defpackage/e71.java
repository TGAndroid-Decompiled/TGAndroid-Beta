package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class e71 implements nd, r16, pra, id9, sa4 {
    public final byte a;
    public final y71 b;

    public e71(y71 y71Var, byte b) {
        this.a = b;
        this.b = y71Var;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        byte b = this.a;
        y71 y71Var = this.b;
        switch (b) {
            case 4:
                y71Var.s0(f);
                return;
            default:
                y71Var.z0();
                y71Var.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void J(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void a(int i) {
        pl.X3(this.b.b);
    }

    @Override
    public final int c() {
        return this.b.S;
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        hd0 hd0Var;
        y71 y71Var = this.b;
        ArrayList arrayList = y71Var.g0;
        if (y71Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            u71 u71Var = (u71) arrayList.get(i);
            int i2 = 0;
            if (u71Var.a == 11 && (view instanceof ii2)) {
                int i3 = u71Var.f;
                if (i3 < 0) {
                    y71Var.M = !y71Var.M;
                    y71Var.A0(true);
                    y71Var.y0();
                    return;
                }
                boolean[] zArr = y71Var.d;
                if (i3 < 0) {
                    y71Var.w0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && y71Var.v0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        wx0.APP_ERROR.a();
                        pl.C3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = u71Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((ii2) view).c(z, true);
                if (u71Var.i) {
                    while (true) {
                        if (i2 >= y71Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = y71Var.b.getChildAt(i2);
                        if (childAt instanceof ii2) {
                            y71Var.b.getClass();
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && S < arrayList.size() && ((u71) arrayList.get(S)).f < 0) {
                                ((ii2) childAt).c(y71Var.o0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                y71Var.y0();
            } else if (u71Var.c >= 0) {
                u16 u16Var = new u16(y71Var, view.getContext());
                n8 N = rj.N(y71Var, u16Var, view, f, f2);
                int i7 = ((u71) arrayList.get(i)).c;
                u16Var.d0 = i7;
                FrameLayout frameLayout = u16Var.i0;
                b8 b8Var = u16Var.W;
                ya6 ya6Var = u16Var.U;
                t16 t16Var = u16Var.c0;
                b8 b8Var2 = u16Var.a0;
                if (i7 == 3) {
                    b8Var2.setVisibility(0);
                    b8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    t16Var.setVisibility(8);
                    ya6Var.setVisibility(8);
                } else {
                    b8Var2.setVisibility(8);
                    b8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    t16Var.setVisibility(0);
                    ya6Var.setVisibility(0);
                }
                ArrayList d = u16Var.e0.d(i7);
                u16Var.g0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = u16Var.h0;
                if (isEmpty) {
                    gta gtaVar = t16Var.a;
                    hd0 hd0Var2 = t16Var.b;
                    gtaVar.l(ag6.M0(2131754468, null), false);
                    t16Var.a.setRightPadding(pl.M(8.0f));
                    hd0Var2.b(0, eVar.getCurrentAccount(), null);
                    hd0Var2.b(1, eVar.getCurrentAccount(), null);
                    hd0Var2.b(2, eVar.getCurrentAccount(), null);
                    hd0Var2.a(false);
                } else {
                    int min = Math.min(3, u16Var.g0.size());
                    t16Var.a.setRightPadding(pl.M((Math.max(0, min - 1) * 12) + 64));
                    t16Var.a.l(ag6.G(u16Var.g0.size(), "ExceptionShort", Integer.valueOf(u16Var.g0.size())), false);
                    int i8 = 0;
                    while (true) {
                        hd0Var = t16Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        hd0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().b2(((t61) u16Var.g0.get(i8)).a));
                        i8++;
                    }
                    hd0Var.a(false);
                }
                u16Var.V.setVisibility(8);
                ya6Var.setVisibility(8);
                u16Var.g();
                u16Var.setParentWindow(N);
                u16Var.setCallback(new e71(y71Var, (byte) 1));
            }
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        y71 y71Var = this.b;
        c81 c81Var = y71Var.e0;
        LongSparseArray longSparseArray = c81Var.c;
        s71 s71Var = new s71(0L);
        Iterator it = c81Var.j.iterator();
        while (it.hasNext()) {
            b81 b81Var = (b81) it.next();
            s71Var.a(b81Var, b81Var.d);
            s71 s71Var2 = (s71) longSparseArray.get(b81Var.b);
            if (s71Var2 != null) {
                s71Var2.b(b81Var);
                if (s71Var2.c <= 0) {
                    longSparseArray.remove(b81Var.b);
                    c81Var.b.remove(s71Var2);
                }
                ArrayList e = c81Var.e(b81Var.d);
                if (e != null) {
                    e.remove(b81Var);
                }
            }
        }
        if (s71Var.c > 0) {
            y71Var.f0(s71Var, null, null);
        }
        y71Var.e0.d();
        k71 k71Var = y71Var.N;
        if (k71Var != null) {
            k71Var.d();
            y71Var.N.f(false);
        }
        y71Var.A0(true);
        y71Var.y0();
    }

    private final void b(float f, int i) {
    }

    private final void d(float f, int i) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
