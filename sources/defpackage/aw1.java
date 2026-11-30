package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class aw1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final jh5 c;

    public aw1(ChatActivityEnterView chatActivityEnterView, jh5 jh5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = jh5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jh5 jh5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.X7;
                gl.C2(jh5Var);
                if (chatActivityEnterView.G6 == jh5Var) {
                    chatActivityEnterView.G6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.X7;
                chatActivityEnterView.removeView(jh5Var);
                return;
        }
    }
}
