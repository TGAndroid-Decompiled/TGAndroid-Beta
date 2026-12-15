package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class gx1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final xm5 c;

    public gx1(ChatActivityEnterView chatActivityEnterView, xm5 xm5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = xm5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xm5 xm5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.U7;
                bm.E2(xm5Var);
                if (chatActivityEnterView.F6 == xm5Var) {
                    chatActivityEnterView.F6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.U7;
                chatActivityEnterView.removeView(xm5Var);
                return;
        }
    }
}
