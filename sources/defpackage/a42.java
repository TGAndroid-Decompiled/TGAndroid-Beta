package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class a42 implements x52 {
    public final t42 a;

    public a42(t42 t42Var) {
        this.a = t42Var;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((rx1) this.a.n1).Mb(arrayList, str, z, i, j, z2);
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        rx1 rx1Var = (rx1) this.a.n1;
        if (rx1Var.y5()) {
            upa g = upa.g(tL_userContact_old2, rx1Var.q6, rx1Var.K5, rx1Var.q4, null, null, z, i, 0);
            g.K = rx1Var.h7();
            g.Q = 0L;
            g.L = false;
            g.S = j;
            g.T = rx1Var.t7();
            g.V = rx1Var.D5;
            rx1Var.getSendMessagesHelper().q0(g);
            rx1Var.K4();
        }
    }
}
