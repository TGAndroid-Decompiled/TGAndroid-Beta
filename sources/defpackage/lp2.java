package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class lp2 implements zec {
    public final byte a;
    public final op2 b;

    public lp2(op2 op2Var, byte b) {
        this.a = b;
        this.b = op2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        op2 op2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                op2Var.q.dismiss();
                op2Var.q = null;
                op2Var.r = 0;
                if (tL_error != null) {
                    op2Var.c.g0(tL_error, false);
                    return;
                }
                np2 np2Var = op2Var.h;
                if (np2Var != null) {
                    np2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                op2Var.m = false;
                if (peerLinkRequests != null) {
                    op2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    op2Var.k = str;
                    op2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    op2Var.n = z;
                    op2Var.a();
                    np2 np2Var2 = op2Var.h;
                    if (np2Var2 != null) {
                        np2Var2.W();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    op2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
