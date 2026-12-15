package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class gx1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final um5 c;

    public gx1(ChatActivityEnterView chatActivityEnterView, um5 um5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = um5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        um5 um5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.U7;
                bm.E2(um5Var);
                if (chatActivityEnterView.F6 == um5Var) {
                    chatActivityEnterView.F6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.U7;
                chatActivityEnterView.removeView(um5Var);
                return;
        }
    }
}
