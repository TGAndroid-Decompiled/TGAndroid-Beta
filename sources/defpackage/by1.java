package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class by1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final pr5 c;

    public by1(ChatActivityEnterView chatActivityEnterView, pr5 pr5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = pr5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pr5 pr5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.j9;
                cm.E2(pr5Var);
                if (chatActivityEnterView.I6 == pr5Var) {
                    chatActivityEnterView.I6 = null;
                    return;
                }
                return;
            default:
                float f2 = ChatActivityEnterView.j9;
                chatActivityEnterView.removeView(pr5Var);
                return;
        }
    }
}
