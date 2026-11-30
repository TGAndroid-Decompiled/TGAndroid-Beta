package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class fn3 implements Runnable {
    public final byte a;
    public final ln3 b;

    public fn3(ln3 ln3Var, byte b) {
        this.a = b;
        this.b = ln3Var;
    }

    @Override
    public final void run() {
        on3 on3Var;
        on3 on3Var2;
        on3 on3Var3;
        byte b = this.a;
        ln3 ln3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = ln3Var.r;
                if ((b2 == 3 || b2 == 4) && !fg3.B(ln3Var.f.a.F3)) {
                    ln3Var.w.setIsland(true);
                    return;
                }
                return;
            case 1:
                wx1 wx1Var = ln3Var.f.a.F0;
                if (wx1Var != null) {
                    wx1Var.requestFocus();
                    return;
                }
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = ln3Var.f.a;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                return;
            case 3:
                d dVar = ln3Var.f;
                String B = ln3Var.B();
                ik3 ik3Var = new ik3(ln3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = dVar.a;
                int i = ChatActivityEnterView.X7;
                chatActivityEnterView2.n1(B, ik3Var);
                return;
            case 4:
                wx1 wx1Var2 = ln3Var.f.a.F0;
                if (wx1Var2 != null) {
                    wx1Var2.requestFocus();
                    return;
                }
                return;
            case 5:
                if (ln3Var.r == 3 && (on3Var = ln3Var.s) != null) {
                    on3Var.e();
                    return;
                }
                return;
            case 6:
                if (ln3Var.r == 1) {
                    ln3Var.Q(true);
                    return;
                }
                return;
            case 7:
                if (ln3Var.r == 1) {
                    ln3Var.Q(false);
                    return;
                }
                return;
            case 8:
                ln3Var.b(0.0f, 320L, t43.h);
                gl.e3(new fn3(ln3Var, (byte) 11), 360L);
                return;
            case 9:
                if (!ln3Var.s()) {
                    ln3Var.f.d(null);
                    ln3Var.b(0.0f, 240L, t43.g);
                    return;
                }
                return;
            case 10:
                if (!ln3Var.s() && (on3Var2 = ln3Var.s) != null) {
                    on3Var2.setShown(false);
                    return;
                }
                return;
            default:
                if (!ln3Var.s() && (on3Var3 = ln3Var.s) != null) {
                    on3Var3.e();
                    return;
                }
                return;
        }
    }
}
