package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class tq2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;

    public tq2(as7 as7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = as7Var;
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
                vq2 vq2Var = (vq2) obj;
                vq2Var.i = null;
                vq2Var.g.l(j);
                for (int size = vq2Var.j.size() - 1; size >= 0; size--) {
                    if (uh3.n(((TL_communities.CommunityPeerRequest) vq2Var.j.get(size)).peer) == j) {
                        vq2Var.j.remove(size);
                    }
                }
                vq2Var.a();
                uq2 uq2Var = vq2Var.h;
                if (uq2Var != null) {
                    uq2Var.U();
                }
                zg7 s1 = zg7.s1(vq2Var.d);
                long j2 = vq2Var.e;
                sq2 sq2Var = new sq2(vq2Var, (byte) 2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new pc((byte) 0), new ry4(s1, j2, sq2Var, (byte) 3));
                return;
            case 1:
                HashSet hashSet = ((fu7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 2:
                w5b w5bVar = (w5b) obj;
                w5bVar.v1 = j;
                w5bVar.u1 = j;
                if (z) {
                    nd6 nd6Var = w5bVar.w1;
                    nd6Var.c = j;
                    w5bVar.x1.set(nd6Var);
                }
                w5bVar.C0();
                w5bVar.z1.a(true, true);
                v5b v5bVar = w5bVar.t1;
                if (v5bVar != null) {
                    v5bVar.setMyPrivacy(w5bVar.u1);
                    return;
                }
                return;
            case 3:
                nfb nfbVar = (nfb) obj;
                sfb sfbVar = nfbVar.a0;
                if (z) {
                    int i = sfb.T1;
                    zg7.s1(sfbVar.a).b3(Long.valueOf(j), new f14(nfbVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = sfb.T1;
                zg7.s1(sfbVar.a).d3(0, j, true);
                return;
            default:
                q4c q4cVar = (q4c) obj;
                q4cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                q4cVar.a.l(j);
                q4cVar.b.l(j);
                q4cVar.d.delete(j);
                q4cVar.s.l(j);
                TLRPC.Chat M0 = q4cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    q4cVar.n(0, j, z);
                }
                q4cVar.y(j, true);
                return;
        }
    }

    public tq2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = z;
    }
}
