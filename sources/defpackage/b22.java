package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class b22 implements z32 {
    public final u22 a;

    public b22(u22 u22Var) {
        this.a = u22Var;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((zv1) this.a.k1).Ab(arrayList, str, z, i, j, z2);
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        zv1 zv1Var = (zv1) this.a.k1;
        if (zv1Var.q5()) {
            nia g = nia.g(tL_userContact_old2, zv1Var.m6, zv1Var.G5, zv1Var.n4, null, null, z, i, 0);
            g.K = zv1Var.W6();
            g.Q = 0L;
            g.L = false;
            g.S = j;
            g.T = zv1Var.i7();
            g.V = zv1Var.z5;
            zv1Var.getSendMessagesHelper().q0(g);
            zv1Var.D4();
        }
    }
}
