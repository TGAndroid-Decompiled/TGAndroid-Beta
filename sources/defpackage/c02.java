package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class c02 implements in9, bl {
    public final ChatActivityEnterView a;

    public c02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.L1(z, i, i2, 0L, true);
        vj7 vj7Var = chatActivityEnterView.P0;
        if (vj7Var != null) {
            vj7Var.g();
            chatActivityEnterView.P0 = null;
        }
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        wd wdVar = chatActivityEnterView.Z1;
        l lVar = chatActivityEnterView.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (!z) {
            uue uueVar = chatActivityEnterView.V1;
            if (uueVar != null) {
                jn9 jn9Var = chatActivityEnterView.l1;
                uueVar.c(Math.round(Math.max(1.0f, (jn9Var.w - jn9Var.s) * jn9Var.r)));
            }
            an.r(wdVar);
            an.i3(wdVar, 300L);
        }
    }
}
