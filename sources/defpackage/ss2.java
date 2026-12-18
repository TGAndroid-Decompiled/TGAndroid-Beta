package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class ss2 implements rvc {
    public final byte a;
    public final vs2 b;

    public ss2(vs2 vs2Var, byte b) {
        this.a = b;
        this.b = vs2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        vs2 vs2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                vs2Var.q.dismiss();
                vs2Var.q = null;
                vs2Var.r = 0;
                if (tL_error != null) {
                    vs2Var.c.g0(tL_error, false);
                    return;
                }
                us2 us2Var = vs2Var.h;
                if (us2Var != null) {
                    us2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                vs2Var.m = false;
                if (peerLinkRequests != null) {
                    vs2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    vs2Var.k = str;
                    vs2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    vs2Var.n = z;
                    vs2Var.a();
                    us2 us2Var2 = vs2Var.h;
                    if (us2Var2 != null) {
                        us2Var2.y();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    vs2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
