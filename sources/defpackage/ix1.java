package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class ix1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final yl5 c;

    public ix1(ChatActivityEnterView chatActivityEnterView, yl5 yl5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = yl5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yl5 yl5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.W7;
                bm.E2(yl5Var);
                if (chatActivityEnterView.F6 == yl5Var) {
                    chatActivityEnterView.F6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.W7;
                chatActivityEnterView.removeView(yl5Var);
                return;
        }
    }
}
