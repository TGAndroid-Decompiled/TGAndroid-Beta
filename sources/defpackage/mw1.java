package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class mw1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final kj5 c;

    public mw1(ChatActivityEnterView chatActivityEnterView, kj5 kj5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = kj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kj5 kj5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.X7;
                gl.C2(kj5Var);
                if (chatActivityEnterView.G6 == kj5Var) {
                    chatActivityEnterView.G6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.X7;
                chatActivityEnterView.removeView(kj5Var);
                return;
        }
    }
}
