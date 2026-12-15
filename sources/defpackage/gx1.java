package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class gx1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final vm5 c;

    public gx1(ChatActivityEnterView chatActivityEnterView, vm5 vm5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = vm5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vm5 vm5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.U7;
                bm.E2(vm5Var);
                if (chatActivityEnterView.F6 == vm5Var) {
                    chatActivityEnterView.F6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.U7;
                chatActivityEnterView.removeView(vm5Var);
                return;
        }
    }
}
