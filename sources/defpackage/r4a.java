package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class r4a extends pf9 {
    public final byte a;
    public final am3 b;
    public final hl3 c;

    public r4a(hl3 hl3Var, am3 am3Var, byte b) {
        this.a = b;
        this.c = hl3Var;
        this.b = am3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    am.w1(am3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    am.w1(am3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    am.w1(am3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    am.w1(am3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jl3 jl3Var;
        int i3;
        ye9 ye9Var;
        byte b = this.a;
        hl3 hl3Var = this.c;
        switch (b) {
            case 0:
                hl3Var.r0.W();
                hl3Var.S();
                return;
            case 1:
                hl3Var.y0.X();
                hl3Var.S();
                return;
            case 2:
                v4a v4aVar = hl3Var.e0;
                pa6 pa6Var = hl3Var.f0;
                int K0 = pa6Var.K0();
                int M0 = pa6Var.M0();
                int abs = Math.abs(pa6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((v4aVar.V.a() != 0 && !v4aVar.Y) || !v4aVar.X) && (M0 == b2 - 1 || ((jl3Var = v4aVar.V) != null && jl3Var.a() != 0 && (i3 = v4aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    v4aVar.P();
                }
                hl3Var.S();
                return;
            default:
                x4a x4aVar = hl3Var.m0;
                if (x4aVar.b0 && !x4aVar.Z && !TextUtils.isEmpty(x4aVar.e0) && (ye9Var = x4aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < ye9Var.getChildCount()) {
                            if (ye9Var.getChildAt(i4) instanceof ao4) {
                                if (x4aVar.b0 && !x4aVar.Z && !TextUtils.isEmpty(x4aVar.e0)) {
                                    x4aVar.W(true);
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                hl3Var.S();
                return;
        }
    }
}
