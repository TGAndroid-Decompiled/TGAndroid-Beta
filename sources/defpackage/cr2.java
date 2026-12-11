package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class cr2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;

    public cr2(nu7 nu7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = nu7Var;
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
                er2 er2Var = (er2) obj;
                er2Var.i = null;
                er2Var.g.l(j);
                for (int size = er2Var.j.size() - 1; size >= 0; size--) {
                    if (fi3.n(((TL_communities.CommunityPeerRequest) er2Var.j.get(size)).peer) == j) {
                        er2Var.j.remove(size);
                    }
                }
                er2Var.a();
                dr2 dr2Var = er2Var.h;
                if (dr2Var != null) {
                    dr2Var.Z();
                }
                li7 s1 = li7.s1(er2Var.d);
                long j2 = er2Var.e;
                br2 br2Var = new br2(er2Var, (byte) 2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new sc((byte) 0), new iz4(s1, j2, br2Var, (byte) 3));
                return;
            case 1:
                HashSet hashSet = ((pw7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 2:
                k8b k8bVar = (k8b) obj;
                k8bVar.v1 = j;
                k8bVar.u1 = j;
                if (z) {
                    hf6 hf6Var = k8bVar.w1;
                    hf6Var.c = j;
                    k8bVar.x1.set(hf6Var);
                }
                k8bVar.C0();
                k8bVar.z1.a(true, true);
                j8b j8bVar = k8bVar.t1;
                if (j8bVar != null) {
                    j8bVar.setMyPrivacy(k8bVar.u1);
                    return;
                }
                return;
            case 3:
                zhb zhbVar = (zhb) obj;
                eib eibVar = zhbVar.a0;
                if (z) {
                    int i = eib.T1;
                    li7.s1(eibVar.a).c3(Long.valueOf(j), new n14(zhbVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = eib.T1;
                li7.s1(eibVar.a).e3(0, j, true);
                return;
            default:
                z6c z6cVar = (z6c) obj;
                z6cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                z6cVar.a.l(j);
                z6cVar.b.l(j);
                z6cVar.d.delete(j);
                z6cVar.s.l(j);
                TLRPC.Chat M0 = z6cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    z6cVar.n(0, j, z);
                }
                z6cVar.y(j, true);
                return;
        }
    }

    public cr2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = z;
    }
}
