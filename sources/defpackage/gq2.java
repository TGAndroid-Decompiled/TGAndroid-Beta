package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class gq2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;

    public gq2(kr7 kr7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = kr7Var;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.b;
        long j = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                iq2 iq2Var = (iq2) obj;
                iq2Var.i = null;
                iq2Var.g.l(j);
                for (int size = iq2Var.j.size() - 1; size >= 0; size--) {
                    if (bh3.n(((TL_communities.CommunityPeerRequest) iq2Var.j.get(size)).peer) == j) {
                        iq2Var.j.remove(size);
                    }
                }
                iq2Var.a();
                hq2 hq2Var = iq2Var.h;
                if (hq2Var != null) {
                    hq2Var.e();
                }
                fg7 s1 = fg7.s1(iq2Var.d);
                long j2 = iq2Var.e;
                fq2 fq2Var = new fq2(iq2Var, (byte) 2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new hc((byte) 0), new wx4(s1, j2, fq2Var, (byte) 3));
                return;
            case 1:
                HashSet hashSet = ((pt7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 2:
                d5b d5bVar = (d5b) obj;
                d5bVar.v1 = j;
                d5bVar.u1 = j;
                if (z) {
                    sc6 sc6Var = d5bVar.w1;
                    sc6Var.c = j;
                    d5bVar.x1.set(sc6Var);
                }
                d5bVar.C0();
                d5bVar.z1.a(true, true);
                c5b c5bVar = d5bVar.t1;
                if (c5bVar != null) {
                    c5bVar.setMyPrivacy(d5bVar.u1);
                    return;
                }
                return;
            case 3:
                ueb uebVar = (ueb) obj;
                zeb zebVar = uebVar.a0;
                if (z) {
                    int i = zeb.T1;
                    fg7.s1(zebVar.a).c3(Long.valueOf(j), new k04(uebVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = zeb.T1;
                fg7.s1(zebVar.a).e3(0, j, true);
                return;
            default:
                x3c x3cVar = (x3c) obj;
                x3cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                x3cVar.a.l(j);
                x3cVar.b.l(j);
                x3cVar.d.delete(j);
                x3cVar.s.l(j);
                TLRPC.Chat M0 = x3cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    x3cVar.n(0, j, z);
                }
                x3cVar.y(j, true);
                return;
        }
    }

    public gq2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = z;
    }
}
