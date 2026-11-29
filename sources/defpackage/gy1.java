package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class gy1 implements l89, hk {
    public final ChatActivityEnterView a;

    public gy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        kd kdVar = chatActivityEnterView.W1;
        l lVar = chatActivityEnterView.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (!z) {
            frc frcVar = chatActivityEnterView.S1;
            if (frcVar != null) {
                m89 m89Var = chatActivityEnterView.i1;
                frcVar.c(Math.round(Math.max(1.0f, (m89Var.w - m89Var.s) * m89Var.r)));
            }
            hm.r(kdVar);
            hm.d3(kdVar, 300L);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.H1(z, i, i2, 0L, true);
        r87 r87Var = chatActivityEnterView.M0;
        if (r87Var != null) {
            r87Var.g();
            chatActivityEnterView.M0 = null;
        }
    }
}
