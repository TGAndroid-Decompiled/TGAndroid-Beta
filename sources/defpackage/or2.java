package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class or2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;

    public or2(nv7 nv7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = nv7Var;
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
                    if (si3.n(((TL_communities.CommunityPeerRequest) qr2Var.j.get(size)).peer) == j) {
                        qr2Var.j.remove(size);
                    }
                }
                qr2Var.a();
                pr2 pr2Var = qr2Var.h;
                if (pr2Var != null) {
                    pr2Var.Y0();
                }
                lj7 s1 = lj7.s1(qr2Var.d);
                long j2 = qr2Var.e;
                nr2 nr2Var = new nr2(qr2Var, (byte) 2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new tc((byte) 0), new yz4(s1, j2, nr2Var, (byte) 3));
                return;
            case 1:
                HashSet hashSet = ((px7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 2:
                aab aabVar = (aab) obj;
                aabVar.v1 = j;
                aabVar.u1 = j;
                if (z) {
                    fg6 fg6Var = aabVar.w1;
                    fg6Var.c = j;
                    aabVar.x1.set(fg6Var);
                }
                aabVar.C0();
                aabVar.z1.a(true, true);
                z9b z9bVar = aabVar.t1;
                if (z9bVar != null) {
                    z9bVar.setMyPrivacy(aabVar.u1);
                    return;
                }
                return;
            case 3:
                sjb sjbVar = (sjb) obj;
                yjb yjbVar = sjbVar.a0;
                if (z) {
                    int i = yjb.T1;
                    lj7.s1(yjbVar.a).c3(Long.valueOf(j), new c24(sjbVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = yjb.T1;
                lj7.s1(yjbVar.a).e3(0, j, true);
                return;
            default:
                z8c z8cVar = (z8c) obj;
                z8cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                z8cVar.a.l(j);
                z8cVar.b.l(j);
                z8cVar.d.delete(j);
                z8cVar.s.l(j);
                TLRPC.Chat M0 = z8cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    z8cVar.n(0, j, z);
                }
                z8cVar.y(j, true);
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
