package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class vo3 implements Runnable {
    public final byte a;
    public final cp3 b;

    public vo3(cp3 cp3Var, byte b) {
        this.a = b;
        this.b = cp3Var;
    }

    @Override
    public final void run() {
        fp3 fp3Var;
        fp3 fp3Var2;
        fp3 fp3Var3;
        byte b = this.a;
        cp3 cp3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = cp3Var.r;
                if ((b2 == 3 || b2 == 4) && !uh3.B(cp3Var.f.a.F3)) {
                    cp3Var.w.setIsland(true);
                    return;
                }
                return;
            case 1:
                vy1 vy1Var = cp3Var.f.a.F0;
                if (vy1Var != null) {
                    vy1Var.requestFocus();
                    return;
                }
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = cp3Var.f.a;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                return;
            case 3:
                d dVar = cp3Var.f;
                String B = cp3Var.B();
                wl3 wl3Var = new wl3(cp3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = dVar.a;
                int i = ChatActivityEnterView.Y7;
                chatActivityEnterView2.n1(B, wl3Var);
                return;
            case 4:
                vy1 vy1Var2 = cp3Var.f.a.F0;
                if (vy1Var2 != null) {
                    vy1Var2.requestFocus();
                    return;
                }
                return;
            case 5:
                if (cp3Var.r == 3 && (fp3Var = cp3Var.s) != null) {
                    fp3Var.e();
                    return;
                }
                return;
            case 6:
                if (cp3Var.r == 1) {
                    cp3Var.Q(true);
                    return;
                }
                return;
            case 7:
                if (cp3Var.r == 1) {
                    cp3Var.Q(false);
                    return;
                }
                return;
            case 8:
                cp3Var.b(0.0f, 320L, j63.h);
                ol.e3(new vo3(cp3Var, (byte) 11), 360L);
                return;
            case 9:
                if (!cp3Var.s()) {
                    cp3Var.f.d(null);
                    cp3Var.b(0.0f, 240L, j63.g);
                    return;
                }
                return;
            case 10:
                if (!cp3Var.s() && (fp3Var2 = cp3Var.s) != null) {
                    fp3Var2.setShown(false);
                    return;
                }
                return;
            default:
                if (!cp3Var.s() && (fp3Var3 = cp3Var.s) != null) {
                    fp3Var3.e();
                    return;
                }
                return;
        }
    }
}
