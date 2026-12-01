package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class ao3 implements Runnable {
    public final byte a;
    public final ho3 b;

    public ao3(ho3 ho3Var, byte b) {
        this.a = b;
        this.b = ho3Var;
    }

    @Override
    public final void run() {
        ko3 ko3Var;
        ko3 ko3Var2;
        ko3 ko3Var3;
        byte b = this.a;
        ho3 ho3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = ho3Var.r;
                if ((b2 == 3 || b2 == 4) && !bh3.B(ho3Var.f.a.F3)) {
                    ho3Var.w.setIsland(true);
                    return;
                }
                return;
            case 1:
                iy1 iy1Var = ho3Var.f.a.F0;
                if (iy1Var != null) {
                    iy1Var.requestFocus();
                    return;
                }
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = ho3Var.f.a;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                return;
            case 3:
                d dVar = ho3Var.f;
                String B = ho3Var.B();
                dl3 dl3Var = new dl3(ho3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = dVar.a;
                int i = ChatActivityEnterView.X7;
                chatActivityEnterView2.n1(B, dl3Var);
                return;
            case 4:
                iy1 iy1Var2 = ho3Var.f.a.F0;
                if (iy1Var2 != null) {
                    iy1Var2.requestFocus();
                    return;
                }
                return;
            case 5:
                if (ho3Var.r == 3 && (ko3Var = ho3Var.s) != null) {
                    ko3Var.e();
                    return;
                }
                return;
            case 6:
                if (ho3Var.r == 1) {
                    ho3Var.Q(true);
                    return;
                }
                return;
            case 7:
                if (ho3Var.r == 1) {
                    ho3Var.Q(false);
                    return;
                }
                return;
            case 8:
                ho3Var.b(0.0f, 320L, q53.h);
                gl.e3(new ao3(ho3Var, (byte) 11), 360L);
                return;
            case 9:
                if (!ho3Var.s()) {
                    ho3Var.f.d(null);
                    ho3Var.b(0.0f, 240L, q53.g);
                    return;
                }
                return;
            case 10:
                if (!ho3Var.s() && (ko3Var2 = ho3Var.s) != null) {
                    ko3Var2.setShown(false);
                    return;
                }
                return;
            default:
                if (!ho3Var.s() && (ko3Var3 = ho3Var.s) != null) {
                    ko3Var3.e();
                    return;
                }
                return;
        }
    }
}
