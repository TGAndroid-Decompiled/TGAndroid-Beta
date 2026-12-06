package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class j71 implements td, w16, csa, rd9, wa4 {
    public final byte a;
    public final d81 b;

    public j71(d81 d81Var, byte b) {
        this.a = b;
        this.b = d81Var;
    }

    @Override
    public final void J(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void a(int i) {
        ul.X3(this.b.b);
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        md0 md0Var;
        d81 d81Var = this.b;
        ArrayList arrayList = d81Var.g0;
        if (d81Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            z71 z71Var = (z71) arrayList.get(i);
            int i2 = 0;
            if (z71Var.a == 11 && (view instanceof ni2)) {
                int i3 = z71Var.f;
                if (i3 < 0) {
                    d81Var.M = !d81Var.M;
                    d81Var.A0(true);
                    d81Var.y0();
                    return;
                }
                boolean[] zArr = d81Var.d;
                if (i3 < 0) {
                    d81Var.w0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && d81Var.v0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        by0.APP_ERROR.a();
                        ul.C3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = z71Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((ni2) view).c(z, true);
                if (z71Var.i) {
                    while (true) {
                        if (i2 >= d81Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = d81Var.b.getChildAt(i2);
                        if (childAt instanceof ni2) {
                            d81Var.b.getClass();
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && S < arrayList.size() && ((z71) arrayList.get(S)).f < 0) {
                                ((ni2) childAt).c(d81Var.o0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                d81Var.y0();
            } else if (z71Var.c >= 0) {
                z16 z16Var = new z16(d81Var, view.getContext());
                o8 N = xj.N(d81Var, z16Var, view, f, f2);
                int i7 = ((z71) arrayList.get(i)).c;
                z16Var.d0 = i7;
                FrameLayout frameLayout = z16Var.i0;
                c8 c8Var = z16Var.W;
                db6 db6Var = z16Var.U;
                y16 y16Var = z16Var.c0;
                c8 c8Var2 = z16Var.a0;
                if (i7 == 3) {
                    c8Var2.setVisibility(0);
                    c8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    y16Var.setVisibility(8);
                    db6Var.setVisibility(8);
                } else {
                    c8Var2.setVisibility(8);
                    c8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    y16Var.setVisibility(0);
                    db6Var.setVisibility(0);
                }
                ArrayList d = z16Var.e0.d(i7);
                z16Var.g0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = z16Var.h0;
                if (isEmpty) {
                    tta ttaVar = y16Var.a;
                    md0 md0Var2 = y16Var.b;
                    ttaVar.l(fg6.M0(2131754468, null), false);
                    y16Var.a.setRightPadding(ul.M(8.0f));
                    md0Var2.b(0, eVar.getCurrentAccount(), null);
                    md0Var2.b(1, eVar.getCurrentAccount(), null);
                    md0Var2.b(2, eVar.getCurrentAccount(), null);
                    md0Var2.a(false);
                } else {
                    int min = Math.min(3, z16Var.g0.size());
                    y16Var.a.setRightPadding(ul.M((Math.max(0, min - 1) * 12) + 64));
                    y16Var.a.l(fg6.G(z16Var.g0.size(), "ExceptionShort", Integer.valueOf(z16Var.g0.size())), false);
                    int i8 = 0;
                    while (true) {
                        md0Var = y16Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        md0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().b2(((y61) z16Var.g0.get(i8)).a));
                        i8++;
                    }
                    md0Var.a(false);
                }
                z16Var.V.setVisibility(8);
                db6Var.setVisibility(8);
                z16Var.g();
                z16Var.setParentWindow(N);
                z16Var.setCallback(new j71(d81Var, (byte) 1));
            }
        }
    }

    @Override
    public final int d() {
        return this.b.S;
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        byte b = this.a;
        d81 d81Var = this.b;
        switch (b) {
            case 4:
                d81Var.s0(f);
                return;
            default:
                d81Var.z0();
                d81Var.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        d81 d81Var = this.b;
        h81 h81Var = d81Var.e0;
        LongSparseArray longSparseArray = h81Var.c;
        x71 x71Var = new x71(0L);
        Iterator it = h81Var.j.iterator();
        while (it.hasNext()) {
            g81 g81Var = (g81) it.next();
            x71Var.a(g81Var, g81Var.d);
            x71 x71Var2 = (x71) longSparseArray.get(g81Var.b);
            if (x71Var2 != null) {
                x71Var2.b(g81Var);
                if (x71Var2.c <= 0) {
                    longSparseArray.remove(g81Var.b);
                    h81Var.b.remove(x71Var2);
                }
                ArrayList e = h81Var.e(g81Var.d);
                if (e != null) {
                    e.remove(g81Var);
                }
            }
        }
        if (x71Var.c > 0) {
            d81Var.f0(x71Var, null, null);
        }
        d81Var.e0.d();
        p71 p71Var = d81Var.N;
        if (p71Var != null) {
            p71Var.d();
            d81Var.N.f(false);
        }
        d81Var.A0(true);
        d81Var.y0();
    }

    private final void b(float f, int i) {
    }

    private final void e(float f, int i) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
