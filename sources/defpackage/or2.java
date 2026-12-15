package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class or2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;

    public or2(kv7 kv7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = kv7Var;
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
                qr2 qr2Var = (qr2) obj;
                qr2Var.i = null;
                qr2Var.g.l(j);
                for (int size = qr2Var.j.size() - 1; size >= 0; size--) {
                    if (ri3.n(((TL_communities.CommunityPeerRequest) qr2Var.j.get(size)).peer) == j) {
                        qr2Var.j.remove(size);
                    }
                }
                qr2Var.a();
                pr2 pr2Var = qr2Var.h;
                if (pr2Var != null) {
                    pr2Var.Y0();
                }
                ij7 s1 = ij7.s1(qr2Var.d);
                long j2 = qr2Var.e;
                nr2 nr2Var = new nr2(qr2Var, (byte) 2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new tc((byte) 0), new wz4(s1, j2, nr2Var, (byte) 3));
                return;
            case 1:
                HashSet hashSet = ((mx7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 2:
                x9b x9bVar = (x9b) obj;
                x9bVar.v1 = j;
                x9bVar.u1 = j;
                if (z) {
                    dg6 dg6Var = x9bVar.w1;
                    dg6Var.c = j;
                    x9bVar.x1.set(dg6Var);
                }
                x9bVar.C0();
                x9bVar.z1.a(true, true);
                w9b w9bVar = x9bVar.t1;
                if (w9bVar != null) {
                    w9bVar.setMyPrivacy(x9bVar.u1);
                    return;
                }
                return;
            case 3:
                ljb ljbVar = (ljb) obj;
                rjb rjbVar = ljbVar.a0;
                if (z) {
                    int i = rjb.T1;
                    ij7.s1(rjbVar.a).c3(Long.valueOf(j), new a24(ljbVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = rjb.T1;
                ij7.s1(rjbVar.a).e3(0, j, true);
                return;
            default:
                s8c s8cVar = (s8c) obj;
                s8cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                s8cVar.a.l(j);
                s8cVar.b.l(j);
                s8cVar.d.delete(j);
                s8cVar.s.l(j);
                TLRPC.Chat M0 = s8cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    s8cVar.n(0, j, z);
                }
                s8cVar.y(j, true);
                return;
        }
    }

    public or2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = z;
    }
}
