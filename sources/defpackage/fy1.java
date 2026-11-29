package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class fy1 implements rjc, hk {
    public final byte a;
    public final ChatActivityEnterView b;

    public fy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.H1(z, i, 0, 0L, true);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean H1 = chatActivityEnterView.H1(z, i, i2, 0L, true);
                r87 r87Var = chatActivityEnterView.M0;
                if (r87Var != null) {
                    r87Var.f(!H1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                return;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean H12 = chatActivityEnterView2.H1(z, i, i2, 0L, true);
                r87 r87Var2 = chatActivityEnterView2.M0;
                if (r87Var2 != null) {
                    r87Var2.f(!H12);
                    chatActivityEnterView2.M0 = null;
                    return;
                }
                return;
        }
    }
}
