package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class tx1 implements tlc, gj {
    public final byte a;
    public final ChatActivityEnterView b;

    public tx1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.F1(z, i, 0, 0L, true);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean F1 = chatActivityEnterView.F1(z, i, i2, 0L, true);
                aa7 aa7Var = chatActivityEnterView.M0;
                if (aa7Var != null) {
                    aa7Var.f(!F1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                return;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean F12 = chatActivityEnterView2.F1(z, i, i2, 0L, true);
                aa7 aa7Var2 = chatActivityEnterView2.M0;
                if (aa7Var2 != null) {
                    aa7Var2.f(!F12);
                    chatActivityEnterView2.M0 = null;
                    return;
                }
                return;
        }
    }
}
