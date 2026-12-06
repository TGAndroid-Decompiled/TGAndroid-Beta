package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class i22 implements f42 {
    public final b32 a;

    public i22(b32 b32Var) {
        this.a = b32Var;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((gw1) this.a.k1).Bb(arrayList, str, z, i, j, z2);
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        gw1 gw1Var = (gw1) this.a.k1;
        if (gw1Var.r5()) {
            tea g = tea.g(tL_userContact_old2, gw1Var.l6, gw1Var.F5, gw1Var.m4, null, null, z, i, 0);
            g.K = gw1Var.X6();
            g.O = 0L;
            g.L = false;
            g.Q = j;
            g.R = gw1Var.j7();
            g.T = gw1Var.y5;
            gw1Var.getSendMessagesHelper().q0(g);
            gw1Var.E4();
        }
    }
}
