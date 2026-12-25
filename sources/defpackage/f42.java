package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class f42 implements c62 {
    public final y42 a;

    public f42(y42 y42Var) {
        this.a = y42Var;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((wx1) this.a.n1).Jb(arrayList, str, z, i, j, z2);
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        wx1 wx1Var = (wx1) this.a.n1;
        if (wx1Var.x5()) {
            cpa g = cpa.g(tL_userContact_old2, wx1Var.p6, wx1Var.J5, wx1Var.q4, null, null, z, i, 0);
            g.K = wx1Var.e7();
            g.Q = 0L;
            g.L = false;
            g.S = j;
            g.T = wx1Var.q7();
            g.V = wx1Var.C5;
            wx1Var.getSendMessagesHelper().q0(g);
            wx1Var.K4();
        }
    }
}
