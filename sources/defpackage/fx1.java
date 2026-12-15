package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class fx1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final sm5 c;

    public fx1(ChatActivityEnterView chatActivityEnterView, sm5 sm5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = sm5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sm5 sm5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.U7;
                bm.E2(sm5Var);
                if (chatActivityEnterView.F6 == sm5Var) {
                    chatActivityEnterView.F6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.U7;
                chatActivityEnterView.removeView(sm5Var);
                return;
        }
    }
}
