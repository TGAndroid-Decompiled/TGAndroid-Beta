package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class fx1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final xl5 c;

    public fx1(ChatActivityEnterView chatActivityEnterView, xl5 xl5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = xl5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xl5 xl5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.W7;
                am.E2(xl5Var);
                if (chatActivityEnterView.F6 == xl5Var) {
                    chatActivityEnterView.F6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.W7;
                chatActivityEnterView.removeView(xl5Var);
                return;
        }
    }
}
