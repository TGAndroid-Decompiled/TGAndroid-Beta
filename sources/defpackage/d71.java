package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class d71 implements md, g16, iqa, ac9, sa4 {
    public final byte a;
    public final x71 b;

    public d71(x71 x71Var, byte b) {
        this.a = b;
        this.b = x71Var;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        byte b = this.a;
        x71 x71Var = this.b;
        switch (b) {
            case 4:
                x71Var.s0(f);
                return;
            default:
                x71Var.z0();
                x71Var.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void G(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void a(int i) {
        ol.W3(this.b.b);
    }

    @Override
    public final int c() {
        return this.b.S;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        gd0 gd0Var;
        x71 x71Var = this.b;
        ArrayList arrayList = x71Var.g0;
        if (x71Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            t71 t71Var = (t71) arrayList.get(i);
            int i2 = 0;
            if (t71Var.a == 11 && (view instanceof ii2)) {
                int i3 = t71Var.f;
                if (i3 < 0) {
                    x71Var.M = !x71Var.M;
                    x71Var.A0(true);
                    x71Var.y0();
                    return;
                }
                boolean[] zArr = x71Var.d;
                if (i3 < 0) {
                    x71Var.w0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && x71Var.v0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        vx0.APP_ERROR.a();
                        ol.B3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = t71Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((ii2) view).c(z, true);
                if (t71Var.i) {
                    while (true) {
                        if (i2 >= x71Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = x71Var.b.getChildAt(i2);
                        if (childAt instanceof ii2) {
                            x71Var.b.getClass();
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && S < arrayList.size() && ((t71) arrayList.get(S)).f < 0) {
                                ((ii2) childAt).c(x71Var.o0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                x71Var.y0();
            } else if (t71Var.c >= 0) {
                j16 j16Var = new j16(x71Var, view.getContext());
                m8 N = qj.N(x71Var, j16Var, view, f, f2);
                int i7 = ((t71) arrayList.get(i)).c;
                j16Var.d0 = i7;
                FrameLayout frameLayout = j16Var.i0;
                a8 a8Var = j16Var.W;
                ma6 ma6Var = j16Var.U;
                i16 i16Var = j16Var.c0;
                a8 a8Var2 = j16Var.a0;
                if (i7 == 3) {
                    a8Var2.setVisibility(0);
                    a8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    i16Var.setVisibility(8);
                    ma6Var.setVisibility(8);
                } else {
                    a8Var2.setVisibility(8);
                    a8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    i16Var.setVisibility(0);
                    ma6Var.setVisibility(0);
                }
                ArrayList d = j16Var.e0.d(i7);
                j16Var.g0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = j16Var.h0;
                if (isEmpty) {
                    tra traVar = i16Var.a;
                    gd0 gd0Var2 = i16Var.b;
                    traVar.l(of6.M0(2131754468, null), false);
                    i16Var.a.setRightPadding(ol.M(8.0f));
                    gd0Var2.b(0, eVar.getCurrentAccount(), null);
                    gd0Var2.b(1, eVar.getCurrentAccount(), null);
                    gd0Var2.b(2, eVar.getCurrentAccount(), null);
                    gd0Var2.a(false);
                } else {
                    int min = Math.min(3, j16Var.g0.size());
                    i16Var.a.setRightPadding(ol.M((Math.max(0, min - 1) * 12) + 64));
                    i16Var.a.l(of6.G(j16Var.g0.size(), "ExceptionShort", Integer.valueOf(j16Var.g0.size())), false);
                    int i8 = 0;
                    while (true) {
                        gd0Var = i16Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        gd0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().b2(((s61) j16Var.g0.get(i8)).a));
                        i8++;
                    }
                    gd0Var.a(false);
                }
                j16Var.V.setVisibility(8);
                ma6Var.setVisibility(8);
                j16Var.g();
                j16Var.setParentWindow(N);
                j16Var.setCallback(new d71(x71Var, (byte) 1));
            }
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        x71 x71Var = this.b;
        b81 b81Var = x71Var.e0;
        LongSparseArray longSparseArray = b81Var.c;
        r71 r71Var = new r71(0L);
        Iterator it = b81Var.j.iterator();
        while (it.hasNext()) {
            a81 a81Var = (a81) it.next();
            r71Var.a(a81Var, a81Var.d);
            r71 r71Var2 = (r71) longSparseArray.get(a81Var.b);
            if (r71Var2 != null) {
                r71Var2.b(a81Var);
                if (r71Var2.c <= 0) {
                    longSparseArray.remove(a81Var.b);
                    b81Var.b.remove(r71Var2);
                }
                ArrayList e = b81Var.e(a81Var.d);
                if (e != null) {
                    e.remove(a81Var);
                }
            }
        }
        if (r71Var.c > 0) {
            x71Var.f0(r71Var, null, null);
        }
        x71Var.e0.d();
        j71 j71Var = x71Var.N;
        if (j71Var != null) {
            j71Var.d();
            x71Var.N.f(false);
        }
        x71Var.A0(true);
        x71Var.y0();
    }

    private final void b(float f, int i) {
    }

    private final void d(float f, int i) {
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
