package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tlgen.TLMethod_communities_togglePeerLinkRequestApproval;
public final class mr2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;

    public mr2(tw7 tw7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = tw7Var;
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
                or2 or2Var = (or2) obj;
                or2Var.i = null;
                or2Var.g.l(j);
                for (int size = or2Var.j.size() - 1; size >= 0; size--) {
                    if (qi3.n(((TL_communities.CommunityPeerRequest) or2Var.j.get(size)).peer) == j) {
                        or2Var.j.remove(size);
                    }
                }
                or2Var.a();
                nr2 nr2Var = or2Var.h;
                if (nr2Var != null) {
                    nr2Var.C();
                }
                pk7 u1 = pk7.u1(or2Var.d);
                long j2 = or2Var.e;
                lr2 lr2Var = new lr2(or2Var, (byte) 2);
                TLMethod_communities_togglePeerLinkRequestApproval tLMethod_communities_togglePeerLinkRequestApproval = new TLMethod_communities_togglePeerLinkRequestApproval();
                tLMethod_communities_togglePeerLinkRequestApproval.community = u1.h1(j2);
                tLMethod_communities_togglePeerLinkRequestApproval.peer = u1.l1(j);
                tLMethod_communities_togglePeerLinkRequestApproval.reject = !z;
                u1.getConnectionsManager().sendRequestTyped(tLMethod_communities_togglePeerLinkRequestApproval, new tc((byte) 0), new f05(u1, j2, lr2Var, (byte) 3));
                return;
            case 1:
                HashSet hashSet = ((vy7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 2:
                wbb wbbVar = (wbb) obj;
                wbbVar.v1 = j;
                wbbVar.u1 = j;
                if (z) {
                    ug6 ug6Var = wbbVar.w1;
                    ug6Var.c = j;
                    wbbVar.x1.set(ug6Var);
                }
                wbbVar.D0();
                wbbVar.z1.a(true, true);
                vbb vbbVar = wbbVar.t1;
                if (vbbVar != null) {
                    vbbVar.setMyPrivacy(wbbVar.u1);
                    return;
                }
                return;
            case 3:
                vlb vlbVar = (vlb) obj;
                bmb bmbVar = vlbVar.a0;
                if (z) {
                    int i = bmb.T1;
                    pk7.u1(bmbVar.a).d3(Long.valueOf(j), new c24(vlbVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = bmb.T1;
                pk7.u1(bmbVar.a).g3(0, j, true);
                return;
            default:
                sbc sbcVar = (sbc) obj;
                sbcVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                sbcVar.a.l(j);
                sbcVar.b.l(j);
                sbcVar.d.delete(j);
                sbcVar.b(j);
                TLRPC.Chat M0 = sbcVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    sbcVar.o(0, j, z);
                }
                sbcVar.z(j, true);
                return;
        }
    }

    public mr2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = z;
    }
}
