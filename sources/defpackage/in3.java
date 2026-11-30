package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class in3 implements Runnable {
    public final byte a;
    public final on3 b;

    public in3(on3 on3Var, byte b) {
        this.a = b;
        this.b = on3Var;
    }

    @Override
    public final void run() {
        rn3 rn3Var;
        rn3 rn3Var2;
        rn3 rn3Var3;
        byte b = this.a;
        on3 on3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = on3Var.r;
                if ((b2 == 3 || b2 == 4) && !ig3.B(on3Var.f.a.F3)) {
                    on3Var.w.setIsland(true);
                    return;
                }
                return;
            case 1:
                wx1 wx1Var = on3Var.f.a.F0;
                if (wx1Var != null) {
                    wx1Var.requestFocus();
                    return;
                }
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = on3Var.f.a;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                return;
            case 3:
                d dVar = on3Var.f;
                String B = on3Var.B();
                lk3 lk3Var = new lk3(on3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = dVar.a;
                int i = ChatActivityEnterView.X7;
                chatActivityEnterView2.n1(B, lk3Var);
                return;
            case 4:
                wx1 wx1Var2 = on3Var.f.a.F0;
                if (wx1Var2 != null) {
                    wx1Var2.requestFocus();
                    return;
                }
                return;
            case 5:
                if (on3Var.r == 3 && (rn3Var = on3Var.s) != null) {
                    rn3Var.e();
                    return;
                }
                return;
            case 6:
                if (on3Var.r == 1) {
                    on3Var.Q(true);
                    return;
                }
                return;
            case 7:
                if (on3Var.r == 1) {
                    on3Var.Q(false);
                    return;
                }
                return;
            case 8:
                on3Var.b(0.0f, 320L, v43.h);
                hl.e3(new in3(on3Var, (byte) 11), 360L);
                return;
            case 9:
                if (!on3Var.s()) {
                    on3Var.f.d(null);
                    on3Var.b(0.0f, 240L, v43.g);
                    return;
                }
                return;
            case 10:
                if (!on3Var.s() && (rn3Var2 = on3Var.s) != null) {
                    rn3Var2.setShown(false);
                    return;
                }
                return;
            default:
                if (!on3Var.s() && (rn3Var3 = on3Var.s) != null) {
                    rn3Var3.e();
                    return;
                }
                return;
        }
    }
}
