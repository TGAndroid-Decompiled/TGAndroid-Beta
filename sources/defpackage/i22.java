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
        ((hw1) this.a.k1).Cb(arrayList, str, z, i, j, z2);
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        hw1 hw1Var = (hw1) this.a.k1;
        if (hw1Var.s5()) {
            gfa g = gfa.g(tL_userContact_old2, hw1Var.l6, hw1Var.F5, hw1Var.m4, null, null, z, i, 0);
            g.K = hw1Var.Y6();
            g.O = 0L;
            g.L = false;
            g.Q = j;
            g.R = hw1Var.k7();
            g.T = hw1Var.y5;
            hw1Var.getSendMessagesHelper().q0(g);
            hw1Var.F4();
        }
    }
}
