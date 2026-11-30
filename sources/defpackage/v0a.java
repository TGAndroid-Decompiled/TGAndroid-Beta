package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class v0a extends kb9 {
    public final byte a;
    public final gk3 b;
    public final mj3 c;

    public v0a(mj3 mj3Var, gk3 gk3Var, byte b) {
        this.a = b;
        this.c = mj3Var;
        this.b = gk3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    hl.u1(gk3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    hl.u1(gk3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    hl.u1(gk3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    hl.u1(gk3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        oj3 oj3Var;
        int i3;
        ra9 ra9Var;
        byte b = this.a;
        mj3 mj3Var = this.c;
        switch (b) {
            case 0:
                mj3Var.r0.W();
                mj3Var.U();
                return;
            case 1:
                mj3Var.y0.X();
                mj3Var.U();
                return;
            case 2:
                z0a z0aVar = mj3Var.e0;
                e76 e76Var = mj3Var.f0;
                int K0 = e76Var.K0();
                int M0 = e76Var.M0();
                int abs = Math.abs(e76Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((z0aVar.V.a() != 0 && !z0aVar.Y) || !z0aVar.X) && (M0 == b2 - 1 || ((oj3Var = z0aVar.V) != null && oj3Var.a() != 0 && (i3 = z0aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    z0aVar.P();
                }
                mj3Var.U();
                return;
            default:
                b1a b1aVar = mj3Var.m0;
                if (b1aVar.b0 && !b1aVar.Z && !TextUtils.isEmpty(b1aVar.e0) && (ra9Var = b1aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < ra9Var.getChildCount()) {
                            if (ra9Var.getChildAt(i4) instanceof ul4) {
                                if (b1aVar.b0 && !b1aVar.Z && !TextUtils.isEmpty(b1aVar.e0)) {
                                    b1aVar.W(true);
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                mj3Var.U();
                return;
        }
    }
}
