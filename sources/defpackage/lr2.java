package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class lr2 implements vpc {
    public final byte a;
    public final or2 b;

    public lr2(or2 or2Var, byte b) {
        this.a = b;
        this.b = or2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        or2 or2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                or2Var.q.dismiss();
                or2Var.q = null;
                or2Var.r = 0;
                if (tL_error != null) {
                    or2Var.c.g0(tL_error, false);
                    return;
                }
                nr2 nr2Var = or2Var.h;
                if (nr2Var != null) {
                    nr2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                or2Var.m = false;
                if (peerLinkRequests != null) {
                    or2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    or2Var.k = str;
                    or2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    or2Var.n = z;
                    or2Var.a();
                    nr2 nr2Var2 = or2Var.h;
                    if (nr2Var2 != null) {
                        nr2Var2.C();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    or2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
