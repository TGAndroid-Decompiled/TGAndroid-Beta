package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class tt2 implements vwc {
    public final byte a;
    public final wt2 b;

    public tt2(wt2 wt2Var, byte b) {
        this.a = b;
        this.b = wt2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                wt2Var.q.dismiss();
                wt2Var.q = null;
                wt2Var.r = 0;
                if (tL_error != null) {
                    wt2Var.c.g0(tL_error, false);
                    return;
                }
                vt2 vt2Var = wt2Var.h;
                if (vt2Var != null) {
                    vt2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                wt2Var.m = false;
                if (peerLinkRequests != null) {
                    wt2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    wt2Var.k = str;
                    wt2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    wt2Var.n = z;
                    wt2Var.a();
                    vt2 vt2Var2 = wt2Var.h;
                    if (vt2Var2 != null) {
                        vt2Var2.y();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    wt2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
