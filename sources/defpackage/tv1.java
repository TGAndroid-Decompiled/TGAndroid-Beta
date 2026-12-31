package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class tv1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final boolean c;

    public tv1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = z;
    }

    @Override
    public final void run() {
        w97 w97Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.l2(z);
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
                jv1 jv1Var = chatActivityEnterView2.r6;
                chatActivityEnterView2.Q0 = System.currentTimeMillis();
                boolean M1 = chatActivityEnterView2.M1(false, 0, 0, 0L, true);
                if (!z && (w97Var = chatActivityEnterView2.P0) != null) {
                    w97Var.f(!M1);
                    chatActivityEnterView2.P0 = null;
                    return;
                }
                chatActivityEnterView2.q6 = !M1;
                pm.r(jv1Var);
                pm.i3(jv1Var, 500L);
                return;
        }
    }
}
