package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class a1a extends hc9 {
    public final byte a;
    public final jl3 b;
    public final sk3 c;

    public a1a(sk3 sk3Var, jl3 jl3Var, byte b) {
        this.a = b;
        this.c = sk3Var;
        this.b = jl3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    pm.x1(jl3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    pm.x1(jl3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    pm.x1(jl3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    pm.x1(jl3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        nj3 nj3Var;
        int i3;
        rb9 rb9Var;
        byte b = this.a;
        sk3 sk3Var = this.c;
        switch (b) {
            case 0:
                sk3Var.u0.W();
                sk3Var.T();
                return;
            case 1:
                sk3Var.B0.X();
                sk3Var.T();
                return;
            case 2:
                e1a e1aVar = sk3Var.h0;
                l86 l86Var = sk3Var.i0;
                int K0 = l86Var.K0();
                int M0 = l86Var.M0();
                int abs = Math.abs(l86Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((e1aVar.Y.a() != 0 && !e1aVar.b0) || !e1aVar.a0) && (M0 == b2 - 1 || ((nj3Var = e1aVar.Y) != null && nj3Var.a() != 0 && (i3 = e1aVar.c0) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    e1aVar.P();
                }
                sk3Var.T();
                return;
            default:
                g1a g1aVar = sk3Var.p0;
                if (g1aVar.e0 && !g1aVar.c0 && !TextUtils.isEmpty(g1aVar.h0) && (rb9Var = g1aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < rb9Var.getChildCount()) {
                            if (rb9Var.getChildAt(i4) instanceof zm4) {
                                if (g1aVar.e0 && !g1aVar.c0 && !TextUtils.isEmpty(g1aVar.h0)) {
                                    g1aVar.W(true);
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                sk3Var.T();
                return;
        }
    }
}
