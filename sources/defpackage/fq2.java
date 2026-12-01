package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class fq2 implements ohc {
    public final byte a;
    public final iq2 b;

    public fq2(iq2 iq2Var, byte b) {
        this.a = b;
        this.b = iq2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        iq2 iq2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                iq2Var.q.dismiss();
                iq2Var.q = null;
                iq2Var.r = 0;
                if (tL_error != null) {
                    iq2Var.c.g0(tL_error, false);
                    return;
                }
                hq2 hq2Var = iq2Var.h;
                if (hq2Var != null) {
                    hq2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                iq2Var.m = false;
                if (peerLinkRequests != null) {
                    iq2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    iq2Var.k = str;
                    iq2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    iq2Var.n = z;
                    iq2Var.a();
                    hq2 hq2Var2 = iq2Var.h;
                    if (hq2Var2 != null) {
                        hq2Var2.e();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    iq2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
