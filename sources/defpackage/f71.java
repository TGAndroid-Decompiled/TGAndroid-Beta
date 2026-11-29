package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class f71 implements fe, hz5, nna, j99, v94 {
    public final byte a;
    public final z71 b;

    public f71(z71 z71Var, byte b) {
        this.a = b;
        this.b = z71Var;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        byte b = this.a;
        z71 z71Var = this.b;
        switch (b) {
            case 4:
                z71Var.s0(f);
                return;
            default:
                z71Var.z0();
                z71Var.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void X(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void a(int i) {
        hm.V3(this.b.b);
    }

    @Override
    public final int b() {
        return this.b.S;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        jd0 jd0Var;
        z71 z71Var = this.b;
        ArrayList arrayList = z71Var.g0;
        if (z71Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            v71 v71Var = (v71) arrayList.get(i);
            int i2 = 0;
            if (v71Var.a == 11 && (view instanceof ai2)) {
                int i3 = v71Var.f;
                if (i3 < 0) {
                    z71Var.M = !z71Var.M;
                    z71Var.A0(true);
                    z71Var.y0();
                    return;
                }
                boolean[] zArr = z71Var.d;
                if (i3 < 0) {
                    z71Var.w0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && z71Var.v0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        xx0.APP_ERROR.a();
                        hm.A3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = v71Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((ai2) view).c(z, true);
                if (v71Var.i) {
                    while (true) {
                        if (i2 >= z71Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = z71Var.b.getChildAt(i2);
                        if (childAt instanceof ai2) {
                            z71Var.b.getClass();
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && S < arrayList.size() && ((v71) arrayList.get(S)).f < 0) {
                                ((ai2) childAt).c(z71Var.o0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                z71Var.y0();
            } else if (v71Var.c >= 0) {
                kz5 kz5Var = new kz5(z71Var, view.getContext());
                m8 N = jk.N(z71Var, kz5Var, view, f, f2);
                int i7 = ((v71) arrayList.get(i)).c;
                kz5Var.d0 = i7;
                FrameLayout frameLayout = kz5Var.i0;
                a8 a8Var = kz5Var.W;
                n86 n86Var = kz5Var.U;
                jz5 jz5Var = kz5Var.c0;
                a8 a8Var2 = kz5Var.a0;
                if (i7 == 3) {
                    a8Var2.setVisibility(0);
                    a8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    jz5Var.setVisibility(8);
                    n86Var.setVisibility(8);
                } else {
                    a8Var2.setVisibility(8);
                    a8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    jz5Var.setVisibility(0);
                    n86Var.setVisibility(0);
                }
                ArrayList d = kz5Var.e0.d(i7);
                kz5Var.g0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = kz5Var.h0;
                if (isEmpty) {
                    yoa yoaVar = jz5Var.a;
                    jd0 jd0Var2 = jz5Var.b;
                    yoaVar.l(nd6.M0(2131754468, null), false);
                    jz5Var.a.setRightPadding(hm.L(8.0f));
                    jd0Var2.b(0, eVar.getCurrentAccount(), null);
                    jd0Var2.b(1, eVar.getCurrentAccount(), null);
                    jd0Var2.b(2, eVar.getCurrentAccount(), null);
                    jd0Var2.a(false);
                } else {
                    int min = Math.min(3, kz5Var.g0.size());
                    jz5Var.a.setRightPadding(hm.L((Math.max(0, min - 1) * 12) + 64));
                    jz5Var.a.l(nd6.G(kz5Var.g0.size(), "ExceptionShort", Integer.valueOf(kz5Var.g0.size())), false);
                    int i8 = 0;
                    while (true) {
                        jd0Var = jz5Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        jd0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().c2(((u61) kz5Var.g0.get(i8)).a));
                        i8++;
                    }
                    jd0Var.a(false);
                }
                kz5Var.V.setVisibility(8);
                n86Var.setVisibility(8);
                kz5Var.g();
                kz5Var.setParentWindow(N);
                kz5Var.setCallback(new f71(z71Var, (byte) 1));
            }
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        z71 z71Var = this.b;
        d81 d81Var = z71Var.e0;
        LongSparseArray longSparseArray = d81Var.c;
        t71 t71Var = new t71(0L);
        Iterator it = d81Var.j.iterator();
        while (it.hasNext()) {
            c81 c81Var = (c81) it.next();
            t71Var.a(c81Var, c81Var.d);
            t71 t71Var2 = (t71) longSparseArray.get(c81Var.b);
            if (t71Var2 != null) {
                t71Var2.b(c81Var);
                if (t71Var2.c <= 0) {
                    longSparseArray.remove(c81Var.b);
                    d81Var.b.remove(t71Var2);
                }
                ArrayList e = d81Var.e(c81Var.d);
                if (e != null) {
                    e.remove(c81Var);
                }
            }
        }
        if (t71Var.c > 0) {
            z71Var.f0(t71Var, null, null);
        }
        z71Var.e0.d();
        l71 l71Var = z71Var.N;
        if (l71Var != null) {
            l71Var.d();
            z71Var.N.f(false);
        }
        z71Var.A0(true);
        z71Var.y0();
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
