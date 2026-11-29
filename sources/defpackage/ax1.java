package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class ax1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final ei5 c;

    public ax1(ChatActivityEnterView chatActivityEnterView, ei5 ei5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ei5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ei5 ei5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.f8;
                hm.B2(ei5Var);
                if (chatActivityEnterView.G6 == ei5Var) {
                    chatActivityEnterView.G6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.f8;
                chatActivityEnterView.removeView(ei5Var);
                return;
        }
    }
}
