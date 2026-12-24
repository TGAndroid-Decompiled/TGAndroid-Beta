package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class vt2 implements dyc {
    public final byte a;
    public final yt2 b;

    public vt2(yt2 yt2Var, byte b) {
        this.a = b;
        this.b = yt2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        yt2 yt2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                yt2Var.q.dismiss();
                yt2Var.q = null;
                yt2Var.r = 0;
                if (tL_error != null) {
                    yt2Var.c.g0(tL_error, false);
                    return;
                }
                xt2 xt2Var = yt2Var.h;
                if (xt2Var != null) {
                    xt2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                yt2Var.m = false;
                if (peerLinkRequests != null) {
                    yt2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    yt2Var.k = str;
                    yt2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    yt2Var.n = z;
                    yt2Var.a();
                    xt2 xt2Var2 = yt2Var.h;
                    if (xt2Var2 != null) {
                        xt2Var2.y();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    yt2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
