package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class ex1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final uk5 c;

    public ex1(ChatActivityEnterView chatActivityEnterView, uk5 uk5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = uk5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uk5 uk5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.W7;
                ul.D2(uk5Var);
                if (chatActivityEnterView.F6 == uk5Var) {
                    chatActivityEnterView.F6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.W7;
                chatActivityEnterView.removeView(uk5Var);
                return;
        }
    }
}
