package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class aw1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final ni5 c;

    public aw1(ChatActivityEnterView chatActivityEnterView, ni5 ni5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ni5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ni5 ni5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.X7;
                hl.C2(ni5Var);
                if (chatActivityEnterView.G6 == ni5Var) {
                    chatActivityEnterView.G6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.X7;
                chatActivityEnterView.removeView(ni5Var);
                return;
        }
    }
}
