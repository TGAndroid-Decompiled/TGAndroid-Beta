package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class cr2 implements zkc {
    public final byte a;
    public final fr2 b;

    public cr2(fr2 fr2Var, byte b) {
        this.a = b;
        this.b = fr2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        fr2 fr2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                fr2Var.q.dismiss();
                fr2Var.q = null;
                fr2Var.r = 0;
                if (tL_error != null) {
                    fr2Var.c.g0(tL_error, false);
                    return;
                }
                er2 er2Var = fr2Var.h;
                if (er2Var != null) {
                    er2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                fr2Var.m = false;
                if (peerLinkRequests != null) {
                    fr2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    fr2Var.k = str;
                    fr2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    fr2Var.n = z;
                    fr2Var.a();
                    er2 er2Var2 = fr2Var.h;
                    if (er2Var2 != null) {
                        er2Var2.b0();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    fr2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
