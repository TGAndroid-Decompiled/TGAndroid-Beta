package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class gy1 implements hoc, pj {
    public final byte a;
    public final ChatActivityEnterView b;

    public gy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.E1(z, i, 0, 0L, true);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean E1 = chatActivityEnterView.E1(z, i, i2, 0L, true);
                eb7 eb7Var = chatActivityEnterView.M0;
                if (eb7Var != null) {
                    eb7Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                return;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean E12 = chatActivityEnterView2.E1(z, i, i2, 0L, true);
                eb7 eb7Var2 = chatActivityEnterView2.M0;
                if (eb7Var2 != null) {
                    eb7Var2.f(!E12);
                    chatActivityEnterView2.M0 = null;
                    return;
                }
                return;
        }
    }
}
