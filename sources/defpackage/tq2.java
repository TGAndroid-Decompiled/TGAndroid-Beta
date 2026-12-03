package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class tq2 implements jic {
    public final byte a;
    public final wq2 b;

    public tq2(wq2 wq2Var, byte b) {
        this.a = b;
        this.b = wq2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        wq2 wq2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                wq2Var.q.dismiss();
                wq2Var.q = null;
                wq2Var.r = 0;
                if (tL_error != null) {
                    wq2Var.c.g0(tL_error, false);
                    return;
                }
                vq2 vq2Var = wq2Var.h;
                if (vq2Var != null) {
                    vq2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                wq2Var.m = false;
                if (peerLinkRequests != null) {
                    wq2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    wq2Var.k = str;
                    wq2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    wq2Var.n = z;
                    wq2Var.a();
                    vq2 vq2Var2 = wq2Var.h;
                    if (vq2Var2 != null) {
                        vq2Var2.U();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    wq2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
