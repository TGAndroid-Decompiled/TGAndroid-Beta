package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class b12 implements x22 {
    public final s12 a;

    public b12(s12 s12Var) {
        this.a = s12Var;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((cv1) this.a.Z1).Ab(arrayList, str, z, i, j, z2);
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        cv1 cv1Var = (cv1) this.a.Z1;
        if (cv1Var.q5()) {
            caa g = caa.g(tL_userContact_old2, cv1Var.l6, cv1Var.F5, cv1Var.m4, null, null, z, i, 0);
            g.K = cv1Var.W6();
            g.O = 0L;
            g.L = false;
            g.Q = j;
            g.R = cv1Var.j7();
            g.T = cv1Var.y5;
            cv1Var.getSendMessagesHelper().q0(g);
            cv1Var.D4();
        }
    }
}
