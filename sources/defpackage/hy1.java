package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class hy1 implements jhf, ok {
    public final byte a;
    public final ChatActivityEnterView b;

    public hy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.L1(z, i, 0, 0L, true);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean L1 = chatActivityEnterView.L1(z, i, i2, 0L, true);
                be7 be7Var = chatActivityEnterView.P0;
                if (be7Var != null) {
                    be7Var.f(!L1);
                    chatActivityEnterView.P0 = null;
                    return;
                }
                return;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean L12 = chatActivityEnterView2.L1(z, i, i2, 0L, true);
                be7 be7Var2 = chatActivityEnterView2.P0;
                if (be7Var2 != null) {
                    be7Var2.f(!L12);
                    chatActivityEnterView2.P0 = null;
                    return;
                }
                return;
        }
    }
}
