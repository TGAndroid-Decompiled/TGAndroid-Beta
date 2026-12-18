package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class kz1 implements k1d, ck {
    public final byte a;
    public final ChatActivityEnterView b;

    public kz1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.H1(z, i, 0, 0L, true);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean H1 = chatActivityEnterView.H1(z, i, i2, 0L, true);
                ui7 ui7Var = chatActivityEnterView.P0;
                if (ui7Var != null) {
                    ui7Var.f(!H1);
                    chatActivityEnterView.P0 = null;
                    return;
                }
                return;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean H12 = chatActivityEnterView2.H1(z, i, i2, 0L, true);
                ui7 ui7Var2 = chatActivityEnterView2.P0;
                if (ui7Var2 != null) {
                    ui7Var2.f(!H12);
                    chatActivityEnterView2.P0 = null;
                    return;
                }
                return;
        }
    }
}
