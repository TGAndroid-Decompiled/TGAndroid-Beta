package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class cz1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final ws5 c;

    public cz1(ChatActivityEnterView chatActivityEnterView, ws5 ws5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ws5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ws5 ws5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                cn.F2(ws5Var);
                if (chatActivityEnterView.I6 == ws5Var) {
                    chatActivityEnterView.I6 = null;
                    return;
                }
                return;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(ws5Var);
                return;
        }
    }
}
