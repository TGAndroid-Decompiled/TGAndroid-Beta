package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class br2 implements qkc {
    public final byte a;
    public final er2 b;

    public br2(er2 er2Var, byte b) {
        this.a = b;
        this.b = er2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        er2 er2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                er2Var.q.dismiss();
                er2Var.q = null;
                er2Var.r = 0;
                if (tL_error != null) {
                    er2Var.c.g0(tL_error, false);
                    return;
                }
                dr2 dr2Var = er2Var.h;
                if (dr2Var != null) {
                    dr2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                er2Var.m = false;
                if (peerLinkRequests != null) {
                    er2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    er2Var.k = str;
                    er2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    er2Var.n = z;
                    er2Var.a();
                    dr2 dr2Var2 = er2Var.h;
                    if (dr2Var2 != null) {
                        dr2Var2.Z();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    er2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
