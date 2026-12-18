package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k32 implements h52 {
    public final d42 a;

    public k32(d42 d42Var) {
        this.a = d42Var;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((zw1) this.a.n1).Fb(arrayList, str, z, i, j, z2);
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        zw1 zw1Var = (zw1) this.a.n1;
        if (zw1Var.x5()) {
            loa g = loa.g(tL_userContact_old2, zw1Var.o6, zw1Var.I5, zw1Var.p4, null, null, z, i, 0);
            g.K = zw1Var.d7();
            g.Q = 0L;
            g.L = false;
            g.S = j;
            g.T = zw1Var.p7();
            g.V = zw1Var.B5;
            zw1Var.getSendMessagesHelper().q0(g);
            zw1Var.K4();
        }
    }
}
