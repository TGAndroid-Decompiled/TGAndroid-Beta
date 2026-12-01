package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class gq2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;

    public gq2(jr7 jr7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = jr7Var;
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
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new hc((byte) 0), new xx4(s1, j2, fq2Var, (byte) 3));
                return;
            case 1:
                HashSet hashSet = ((ot7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 2:
                c5b c5bVar = (c5b) obj;
                c5bVar.v1 = j;
                c5bVar.u1 = j;
                if (z) {
                    tc6 tc6Var = c5bVar.w1;
                    tc6Var.c = j;
                    c5bVar.x1.set(tc6Var);
                }
                c5bVar.C0();
                c5bVar.z1.a(true, true);
                b5b b5bVar = c5bVar.t1;
                if (b5bVar != null) {
                    b5bVar.setMyPrivacy(c5bVar.u1);
                    return;
                }
                return;
            case 3:
                teb tebVar = (teb) obj;
                yeb yebVar = tebVar.a0;
                if (z) {
                    int i = yeb.T1;
                    fg7.s1(yebVar.a).c3(Long.valueOf(j), new l04(tebVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = yeb.T1;
                fg7.s1(yebVar.a).e3(0, j, true);
                return;
            default:
                v3c v3cVar = (v3c) obj;
                v3cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                v3cVar.a.l(j);
                v3cVar.b.l(j);
                v3cVar.d.delete(j);
                v3cVar.s.l(j);
                TLRPC.Chat M0 = v3cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    v3cVar.n(0, j, z);
                }
                v3cVar.y(j, true);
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
