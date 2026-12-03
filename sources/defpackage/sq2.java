package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class sq2 implements iic {
    public final byte a;
    public final vq2 b;

    public sq2(vq2 vq2Var, byte b) {
        this.a = b;
        this.b = vq2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        vq2 vq2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                vq2Var.q.dismiss();
                vq2Var.q = null;
                vq2Var.r = 0;
                if (tL_error != null) {
                    vq2Var.c.g0(tL_error, false);
                    return;
                }
                uq2 uq2Var = vq2Var.h;
                if (uq2Var != null) {
                    uq2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                vq2Var.m = false;
                if (peerLinkRequests != null) {
                    vq2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    vq2Var.k = str;
                    vq2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    vq2Var.n = z;
                    vq2Var.a();
                    uq2 uq2Var2 = vq2Var.h;
                    if (uq2Var2 != null) {
                        uq2Var2.U();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    vq2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
