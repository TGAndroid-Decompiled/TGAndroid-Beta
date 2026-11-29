package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class iq2 implements kfc {
    public final byte a;
    public final lq2 b;

    public iq2(lq2 lq2Var, byte b) {
        this.a = b;
        this.b = lq2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        lq2 lq2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                lq2Var.q.dismiss();
                lq2Var.q = null;
                lq2Var.r = 0;
                if (tL_error != null) {
                    lq2Var.c.g0(tL_error, false);
                    return;
                }
                kq2 kq2Var = lq2Var.h;
                if (kq2Var != null) {
                    kq2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                lq2Var.m = false;
                if (peerLinkRequests != null) {
                    lq2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    lq2Var.k = str;
                    lq2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    lq2Var.n = z;
                    lq2Var.a();
                    kq2 kq2Var2 = lq2Var.h;
                    if (kq2Var2 != null) {
                        kq2Var2.V();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    lq2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
