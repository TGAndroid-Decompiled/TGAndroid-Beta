package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class gx1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final boolean c;

    public gx1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = z;
    }

    @Override
    public final void run() {
        pc7 pc7Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.W7;
                chatActivityEnterView.d2(z);
                return;
            case 1:
                int i2 = ChatActivityEnterView.W7;
                if (!z) {
                    chatActivityEnterView.i2.setVisibility(8);
                    return;
                }
                return;
            case 2:
                int i3 = ChatActivityEnterView.W7;
                if (!z) {
                    chatActivityEnterView.j2.setVisibility(8);
                    return;
                }
                return;
            default:
                int i4 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                xw1 xw1Var = chatActivityEnterView2.o6;
                chatActivityEnterView2.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView2.E1(false, 0, 0, 0L, true);
                if (!z && (pc7Var = chatActivityEnterView2.M0) != null) {
                    pc7Var.f(!E1);
                    chatActivityEnterView2.M0 = null;
                    return;
                }
                chatActivityEnterView2.n6 = !E1;
                bm.r(xw1Var);
                bm.g3(xw1Var, 500L);
                return;
        }
    }
}
