package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class gy1 implements ndf, ok {
    public final byte a;
    public final ChatActivityEnterView b;

    public gy1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                vc7 vc7Var = chatActivityEnterView.P0;
                if (vc7Var != null) {
                    vc7Var.f(!L1);
                    chatActivityEnterView.P0 = null;
                    return;
                }
                return;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean L12 = chatActivityEnterView2.L1(z, i, i2, 0L, true);
                vc7 vc7Var2 = chatActivityEnterView2.P0;
                if (vc7Var2 != null) {
                    vc7Var2.f(!L12);
                    chatActivityEnterView2.P0 = null;
                    return;
                }
                return;
        }
    }
}
