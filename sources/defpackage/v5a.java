package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class v5a extends rg9 {
    public final byte a;
    public final nm3 b;
    public final ul3 c;

    public v5a(ul3 ul3Var, nm3 nm3Var, byte b) {
        this.a = b;
        this.c = ul3Var;
        this.b = nm3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(nm3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    bm.w1(nm3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    bm.w1(nm3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    bm.w1(nm3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wl3 wl3Var;
        int i3;
        ag9 ag9Var;
        byte b = this.a;
        ul3 ul3Var = this.c;
        switch (b) {
            case 0:
                ul3Var.r0.W();
                ul3Var.T();
                return;
            case 1:
                ul3Var.y0.X();
                ul3Var.T();
                return;
            case 2:
                z5a z5aVar = ul3Var.e0;
                lb6 lb6Var = ul3Var.f0;
                int K0 = lb6Var.K0();
                int M0 = lb6Var.M0();
                int abs = Math.abs(lb6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((z5aVar.V.a() != 0 && !z5aVar.Y) || !z5aVar.X) && (M0 == b2 - 1 || ((wl3Var = z5aVar.V) != null && wl3Var.a() != 0 && (i3 = z5aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    z5aVar.P();
                }
                ul3Var.T();
                return;
            default:
                b6a b6aVar = ul3Var.m0;
                if (b6aVar.b0 && !b6aVar.Z && !TextUtils.isEmpty(b6aVar.e0) && (ag9Var = b6aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < ag9Var.getChildCount()) {
                            if (ag9Var.getChildAt(i4) instanceof oo4) {
                                if (b6aVar.b0 && !b6aVar.Z && !TextUtils.isEmpty(b6aVar.e0)) {
                                    b6aVar.W(true);
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                ul3Var.T();
                return;
        }
    }
}
