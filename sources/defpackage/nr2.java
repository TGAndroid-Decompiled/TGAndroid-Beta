package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class nr2 implements jmc {
    public final byte a;
    public final qr2 b;

    public nr2(qr2 qr2Var, byte b) {
        this.a = b;
        this.b = qr2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        qr2 qr2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                qr2Var.q.dismiss();
                qr2Var.q = null;
                qr2Var.r = 0;
                if (tL_error != null) {
                    qr2Var.c.g0(tL_error, false);
                    return;
                }
                pr2 pr2Var = qr2Var.h;
                if (pr2Var != null) {
                    pr2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                qr2Var.m = false;
                if (peerLinkRequests != null) {
                    qr2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    qr2Var.k = str;
                    qr2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    qr2Var.n = z;
                    qr2Var.a();
                    pr2 pr2Var2 = qr2Var.h;
                    if (pr2Var2 != null) {
                        pr2Var2.Y0();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    qr2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
