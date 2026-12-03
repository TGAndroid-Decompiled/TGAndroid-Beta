package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class o2a extends fd9 {
    public final byte a;
    public final sl3 b;
    public final zk3 c;

    public o2a(zk3 zk3Var, sl3 sl3Var, byte b) {
        this.a = b;
        this.c = zk3Var;
        this.b = sl3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    pl.v1(sl3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    pl.v1(sl3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    pl.v1(sl3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    pl.v1(sl3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bl3 bl3Var;
        int i3;
        mc9 mc9Var;
        byte b = this.a;
        zk3 zk3Var = this.c;
        switch (b) {
            case 0:
                zk3Var.r0.W();
                zk3Var.S();
                return;
            case 1:
                zk3Var.y0.X();
                zk3Var.S();
                return;
            case 2:
                s2a s2aVar = zk3Var.e0;
                w86 w86Var = zk3Var.f0;
                int K0 = w86Var.K0();
                int M0 = w86Var.M0();
                int abs = Math.abs(w86Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((s2aVar.V.a() != 0 && !s2aVar.Y) || !s2aVar.X) && (M0 == b2 - 1 || ((bl3Var = s2aVar.V) != null && bl3Var.a() != 0 && (i3 = s2aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    s2aVar.P();
                }
                zk3Var.S();
                return;
            default:
                u2a u2aVar = zk3Var.m0;
                if (u2aVar.b0 && !u2aVar.Z && !TextUtils.isEmpty(u2aVar.e0) && (mc9Var = u2aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < mc9Var.getChildCount()) {
                            if (mc9Var.getChildAt(i4) instanceof mn4) {
                                if (u2aVar.b0 && !u2aVar.Z && !TextUtils.isEmpty(u2aVar.e0)) {
                                    u2aVar.W(true);
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                zk3Var.S();
                return;
        }
    }
}
