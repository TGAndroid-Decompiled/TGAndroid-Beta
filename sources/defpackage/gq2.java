package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class gq2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;

    public gq2(gr7 gr7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = gr7Var;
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
                HashSet hashSet = ((lt7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 2:
                z4b z4bVar = (z4b) obj;
                z4bVar.v1 = j;
                z4bVar.u1 = j;
                if (z) {
                    sc6 sc6Var = z4bVar.w1;
                    sc6Var.c = j;
                    z4bVar.x1.set(sc6Var);
                }
                z4bVar.C0();
                z4bVar.z1.a(true, true);
                y4b y4bVar = z4bVar.t1;
                if (y4bVar != null) {
                    y4bVar.setMyPrivacy(z4bVar.u1);
                    return;
                }
                return;
            case 3:
                qeb qebVar = (qeb) obj;
                veb vebVar = qebVar.a0;
                if (z) {
                    int i = veb.T1;
                    fg7.s1(vebVar.a).c3(Long.valueOf(j), new k04(qebVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = veb.T1;
                fg7.s1(vebVar.a).e3(0, j, true);
                return;
            default:
                s3c s3cVar = (s3c) obj;
                s3cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                s3cVar.a.l(j);
                s3cVar.b.l(j);
                s3cVar.d.delete(j);
                s3cVar.s.l(j);
                TLRPC.Chat M0 = s3cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    s3cVar.n(0, j, z);
                }
                s3cVar.y(j, true);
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
