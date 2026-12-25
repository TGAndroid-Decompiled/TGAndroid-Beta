package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class az1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final ss5 c;

    public az1(ChatActivityEnterView chatActivityEnterView, ss5 ss5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ss5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ss5 ss5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                cn.F2(ss5Var);
                if (chatActivityEnterView.I6 == ss5Var) {
                    chatActivityEnterView.I6 = null;
                    return;
                }
                return;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(ss5Var);
                return;
        }
    }
}
