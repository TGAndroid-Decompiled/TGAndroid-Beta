package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class bx1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final an5 c;

    public bx1(ChatActivityEnterView chatActivityEnterView, an5 an5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = an5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        an5 an5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                nm.F2(an5Var);
                if (chatActivityEnterView.I6 == an5Var) {
                    chatActivityEnterView.I6 = null;
                    return;
                }
                return;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(an5Var);
                return;
        }
    }
}
