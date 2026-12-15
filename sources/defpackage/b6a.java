package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class b6a extends xg9 {
    public final byte a;
    public final om3 b;
    public final vl3 c;

    public b6a(vl3 vl3Var, om3 om3Var, byte b) {
        this.a = b;
        this.c = vl3Var;
        this.b = om3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(om3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    bm.w1(om3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    bm.w1(om3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    bm.w1(om3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xl3 xl3Var;
        int i3;
        gg9 gg9Var;
        byte b = this.a;
        vl3 vl3Var = this.c;
        switch (b) {
            case 0:
                vl3Var.r0.W();
                vl3Var.T();
                return;
            case 1:
                vl3Var.y0.X();
                vl3Var.T();
                return;
            case 2:
                f6a f6aVar = vl3Var.e0;
                qb6 qb6Var = vl3Var.f0;
                int K0 = qb6Var.K0();
                int M0 = qb6Var.M0();
                int abs = Math.abs(qb6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((f6aVar.V.a() != 0 && !f6aVar.Y) || !f6aVar.X) && (M0 == b2 - 1 || ((xl3Var = f6aVar.V) != null && xl3Var.a() != 0 && (i3 = f6aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    f6aVar.P();
                }
                vl3Var.T();
                return;
            default:
                h6a h6aVar = vl3Var.m0;
                if (h6aVar.b0 && !h6aVar.Z && !TextUtils.isEmpty(h6aVar.e0) && (gg9Var = h6aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < gg9Var.getChildCount()) {
                            if (gg9Var.getChildAt(i4) instanceof ro4) {
                                if (h6aVar.b0 && !h6aVar.Z && !TextUtils.isEmpty(h6aVar.e0)) {
                                    h6aVar.W(true);
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                vl3Var.T();
                return;
        }
    }
}
