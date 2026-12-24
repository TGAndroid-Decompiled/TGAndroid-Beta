package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class fy1 implements kuc, bk {
    public final byte a;
    public final ChatActivityEnterView b;

    public fy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.F1(z, i, 0, 0L, true);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean F1 = chatActivityEnterView.F1(z, i, i2, 0L, true);
                fe7 fe7Var = chatActivityEnterView.M0;
                if (fe7Var != null) {
                    fe7Var.f(!F1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                return;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean F12 = chatActivityEnterView2.F1(z, i, i2, 0L, true);
                fe7 fe7Var2 = chatActivityEnterView2.M0;
                if (fe7Var2 != null) {
                    fe7Var2.f(!F12);
                    chatActivityEnterView2.M0 = null;
                    return;
                }
                return;
        }
    }
}
