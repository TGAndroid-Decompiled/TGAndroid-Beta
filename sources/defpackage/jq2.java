package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class jq2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;

    public jq2(kp7 kp7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = kp7Var;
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
                lq2 lq2Var = (lq2) obj;
                lq2Var.i = null;
                lq2Var.g.l(j);
                for (int size = lq2Var.j.size() - 1; size >= 0; size--) {
                    if (fh3.n(((TL_communities.CommunityPeerRequest) lq2Var.j.get(size)).peer) == j) {
                        lq2Var.j.remove(size);
                    }
                }
                lq2Var.a();
                kq2 kq2Var = lq2Var.h;
                if (kq2Var != null) {
                    kq2Var.V();
                }
                ye7 t1 = ye7.t1(lq2Var.d);
                long j2 = lq2Var.e;
                iq2 iq2Var = new iq2(lq2Var, (byte) 2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = t1.i1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = t1.k1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                t1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new lc((byte) 0), new ax4(t1, j2, iq2Var, (byte) 3));
                return;
            case 1:
                HashSet hashSet = ((nr7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 2:
                y2b y2bVar = (y2b) obj;
                y2bVar.z1 = j;
                y2bVar.y1 = j;
                if (z) {
                    mb6 mb6Var = y2bVar.A1;
                    mb6Var.c = j;
                    y2bVar.B1.set(mb6Var);
                }
                y2bVar.I0();
                y2bVar.D1.a(true, true);
                x2b x2bVar = y2bVar.x1;
                if (x2bVar != null) {
                    x2bVar.setMyPrivacy(y2bVar.y1);
                    return;
                }
                return;
            case 3:
                rcb rcbVar = (rcb) obj;
                wcb wcbVar = rcbVar.a0;
                if (z) {
                    int i = wcb.X1;
                    ye7.t1(wcbVar.a).d3(Long.valueOf(j), new h04(rcbVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = wcb.X1;
                ye7.t1(wcbVar.a).f3(0, j, true);
                return;
            default:
                s1c s1cVar = (s1c) obj;
                s1cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                s1cVar.a.l(j);
                s1cVar.b.l(j);
                s1cVar.d.delete(j);
                s1cVar.s.l(j);
                TLRPC.Chat N0 = s1cVar.getMessagesController().N0(Long.valueOf(j));
                if (N0 != null && (N0.forum || N0.monoforum)) {
                    s1cVar.n(0, j, z);
                }
                s1cVar.y(j, true);
                return;
        }
    }

    public jq2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = z;
    }
}
