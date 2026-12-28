package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class e5a extends ag9 {
    public final byte a;
    public final zm3 b;
    public final hm3 c;

    public e5a(hm3 hm3Var, zm3 zm3Var, byte b) {
        this.a = b;
        this.c = hm3Var;
        this.b = zm3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    nm.x1(zm3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    nm.x1(zm3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    nm.x1(zm3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    nm.x1(zm3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dl3 dl3Var;
        int i3;
        kf9 kf9Var;
        byte b = this.a;
        hm3 hm3Var = this.c;
        switch (b) {
            case 0:
                hm3Var.u0.W();
                hm3Var.T();
                return;
            case 1:
                hm3Var.B0.X();
                hm3Var.T();
                return;
            case 2:
                i5a i5aVar = hm3Var.h0;
                tb6 tb6Var = hm3Var.i0;
                int K0 = tb6Var.K0();
                int M0 = tb6Var.M0();
                int abs = Math.abs(tb6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((i5aVar.Y.a() != 0 && !i5aVar.b0) || !i5aVar.a0) && (M0 == b2 - 1 || ((dl3Var = i5aVar.Y) != null && dl3Var.a() != 0 && (i3 = i5aVar.c0) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    i5aVar.P();
                }
                hm3Var.T();
                return;
            default:
                k5a k5aVar = hm3Var.p0;
                if (k5aVar.e0 && !k5aVar.c0 && !TextUtils.isEmpty(k5aVar.h0) && (kf9Var = k5aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < kf9Var.getChildCount()) {
                            if (kf9Var.getChildAt(i4) instanceof kp4) {
                                if (k5aVar.e0 && !k5aVar.c0 && !TextUtils.isEmpty(k5aVar.h0)) {
                                    k5aVar.W(true);
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                hm3Var.T();
                return;
        }
    }
}
