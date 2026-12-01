package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class mw1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final lj5 c;

    public mw1(ChatActivityEnterView chatActivityEnterView, lj5 lj5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = lj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lj5 lj5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.X7;
                gl.C2(lj5Var);
                if (chatActivityEnterView.G6 == lj5Var) {
                    chatActivityEnterView.G6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.X7;
                chatActivityEnterView.removeView(lj5Var);
                return;
        }
    }
}
