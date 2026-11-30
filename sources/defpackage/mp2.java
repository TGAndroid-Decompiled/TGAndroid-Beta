package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class mp2 implements ggc {
    public final byte a;
    public final pp2 b;

    public mp2(pp2 pp2Var, byte b) {
        this.a = b;
        this.b = pp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        pp2 pp2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                pp2Var.q.dismiss();
                pp2Var.q = null;
                pp2Var.r = 0;
                if (tL_error != null) {
                    pp2Var.c.g0(tL_error, false);
                    return;
                }
                op2 op2Var = pp2Var.h;
                if (op2Var != null) {
                    op2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                pp2Var.m = false;
                if (peerLinkRequests != null) {
                    pp2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    pp2Var.k = str;
                    pp2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    pp2Var.n = z;
                    pp2Var.a();
                    op2 op2Var2 = pp2Var.h;
                    if (op2Var2 != null) {
                        op2Var2.V();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    pp2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
