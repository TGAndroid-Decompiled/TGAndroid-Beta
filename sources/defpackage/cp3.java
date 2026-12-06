package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class cp3 implements Runnable {
    public final byte a;
    public final ip3 b;

    public cp3(ip3 ip3Var, byte b) {
        this.a = b;
        this.b = ip3Var;
    }

    @Override
    public final void run() {
        lp3 lp3Var;
        lp3 lp3Var2;
        lp3 lp3Var3;
        byte b = this.a;
        ip3 ip3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = ip3Var.r;
                if ((b2 == 3 || b2 == 4) && !ai3.B(ip3Var.f.a.F3)) {
                    ip3Var.w.setIsland(true);
                    return;
                }
                return;
            case 1:
                az1 az1Var = ip3Var.f.a.F0;
                if (az1Var != null) {
                    az1Var.requestFocus();
                    return;
                }
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = ip3Var.f.a;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                return;
            case 3:
                d dVar = ip3Var.f;
                String B = ip3Var.B();
                cm3 cm3Var = new cm3(ip3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = dVar.a;
                int i = ChatActivityEnterView.W7;
                chatActivityEnterView2.m1(B, cm3Var);
                return;
            case 4:
                az1 az1Var2 = ip3Var.f.a.F0;
                if (az1Var2 != null) {
                    az1Var2.requestFocus();
                    return;
                }
                return;
            case 5:
                if (ip3Var.r == 3 && (lp3Var = ip3Var.s) != null) {
                    lp3Var.e();
                    return;
                }
                return;
            case 6:
                if (ip3Var.r == 1) {
                    ip3Var.Q(true);
                    return;
                }
                return;
            case 7:
                if (ip3Var.r == 1) {
                    ip3Var.Q(false);
                    return;
                }
                return;
            case 8:
                ip3Var.b(0.0f, 320L, n63.h);
                ul.f3(new cp3(ip3Var, (byte) 11), 360L);
                return;
            case 9:
                if (!ip3Var.s()) {
                    ip3Var.f.d(null);
                    ip3Var.b(0.0f, 240L, n63.g);
                    return;
                }
                return;
            case 10:
                if (!ip3Var.s() && (lp3Var2 = ip3Var.s) != null) {
                    lp3Var2.setShown(false);
                    return;
                }
                return;
            default:
                if (!ip3Var.s() && (lp3Var3 = ip3Var.s) != null) {
                    lp3Var3.e();
                    return;
                }
                return;
        }
    }
}
