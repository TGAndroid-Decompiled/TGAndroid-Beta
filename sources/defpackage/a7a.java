package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class a7a extends sh9 {
    public final byte a;
    public final an3 b;
    public final im3 c;

    public a7a(im3 im3Var, an3 an3Var, byte b) {
        this.a = b;
        this.c = im3Var;
        this.b = an3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    nm.x1(an3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    nm.x1(an3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    nm.x1(an3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    nm.x1(an3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        el3 el3Var;
        int i3;
        ch9 ch9Var;
        byte b = this.a;
        im3 im3Var = this.c;
        switch (b) {
            case 0:
                im3Var.u0.W();
                im3Var.T();
                return;
            case 1:
                im3Var.B0.X();
                im3Var.T();
                return;
            case 2:
                e7a e7aVar = im3Var.h0;
                xb6 xb6Var = im3Var.i0;
                int K0 = xb6Var.K0();
                int M0 = xb6Var.M0();
                int abs = Math.abs(xb6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((e7aVar.Y.a() != 0 && !e7aVar.b0) || !e7aVar.a0) && (M0 == b2 - 1 || ((el3Var = e7aVar.Y) != null && el3Var.a() != 0 && (i3 = e7aVar.c0) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    e7aVar.P();
                }
                im3Var.T();
                return;
            default:
                g7a g7aVar = im3Var.p0;
                if (g7aVar.e0 && !g7aVar.c0 && !TextUtils.isEmpty(g7aVar.h0) && (ch9Var = g7aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < ch9Var.getChildCount()) {
                            if (ch9Var.getChildAt(i4) instanceof lp4) {
                                if (g7aVar.e0 && !g7aVar.c0 && !TextUtils.isEmpty(g7aVar.h0)) {
                                    g7aVar.W(true);
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                im3Var.T();
                return;
        }
    }
}
