package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class ax1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final gk5 c;

    public ax1(ChatActivityEnterView chatActivityEnterView, gk5 gk5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = gk5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gk5 gk5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                pl.D2(gk5Var);
                if (chatActivityEnterView.H6 == gk5Var) {
                    chatActivityEnterView.H6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.Y7;
                chatActivityEnterView.removeView(gk5Var);
                return;
        }
    }
}
