package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class iy1 implements wf9, ok {
    public final ChatActivityEnterView a;

    public iy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.L1(z, i, i2, 0L, true);
        be7 be7Var = chatActivityEnterView.P0;
        if (be7Var != null) {
            be7Var.g();
            chatActivityEnterView.P0 = null;
        }
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        sd sdVar = chatActivityEnterView.Z1;
        l lVar = chatActivityEnterView.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (!z) {
            bpf bpfVar = chatActivityEnterView.V1;
            if (bpfVar != null) {
                xf9 xf9Var = chatActivityEnterView.l1;
                bpfVar.c(Math.round(Math.max(1.0f, (xf9Var.w - xf9Var.s) * xf9Var.r)));
            }
            nm.r(sdVar);
            nm.i3(sdVar, 300L);
        }
    }
}
