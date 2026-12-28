package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class bx1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final ym5 c;

    public bx1(ChatActivityEnterView chatActivityEnterView, ym5 ym5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ym5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ym5 ym5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                nm.F2(ym5Var);
                if (chatActivityEnterView.I6 == ym5Var) {
                    chatActivityEnterView.I6 = null;
                    return;
                }
                return;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(ym5Var);
                return;
        }
    }
}
