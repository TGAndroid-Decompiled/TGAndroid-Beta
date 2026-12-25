package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class uy1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final boolean c;

    public uy1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = z;
    }

    @Override
    public final void run() {
        qj7 qj7Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.k2(z);
                return;
            case 1:
                float f2 = ChatActivityEnterView.s9;
                if (!z) {
                    chatActivityEnterView.l2.setVisibility(8);
                    return;
                }
                return;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                if (!z) {
                    chatActivityEnterView.m2.setVisibility(8);
                    return;
                }
                return;
            default:
                float f4 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                ky1 ky1Var = chatActivityEnterView2.r6;
                chatActivityEnterView2.Q0 = System.currentTimeMillis();
                boolean L1 = chatActivityEnterView2.L1(false, 0, 0, 0L, true);
                if (!z && (qj7Var = chatActivityEnterView2.P0) != null) {
                    qj7Var.f(!L1);
                    chatActivityEnterView2.P0 = null;
                    return;
                }
                chatActivityEnterView2.q6 = !L1;
                cn.r(ky1Var);
                cn.h3(ky1Var, 500L);
                return;
        }
    }
}
