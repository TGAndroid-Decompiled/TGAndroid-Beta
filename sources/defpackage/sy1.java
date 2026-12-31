package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class sy1 implements Runnable {
    public final byte a;
    public final ux1 b;

    public sy1(ux1 ux1Var, byte b) {
        this.a = b;
        this.b = ux1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ux1 ux1Var = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = ux1Var.j2;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.q2();
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView2 = ux1Var.j2;
                chatActivityEnterView2.d4 = false;
                chatActivityEnterView2.w1();
                return;
            default:
                pm.J3(ux1Var);
                return;
        }
    }
}
