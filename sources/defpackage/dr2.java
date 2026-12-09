package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class dr2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;

    public dr2(zu7 zu7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = zu7Var;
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
                fr2 fr2Var = (fr2) obj;
                fr2Var.i = null;
                fr2Var.g.l(j);
                for (int size = fr2Var.j.size() - 1; size >= 0; size--) {
                    if (gi3.n(((TL_communities.CommunityPeerRequest) fr2Var.j.get(size)).peer) == j) {
                        fr2Var.j.remove(size);
                    }
                }
                fr2Var.a();
                er2 er2Var = fr2Var.h;
                if (er2Var != null) {
                    er2Var.b0();
                }
                xi7 s1 = xi7.s1(fr2Var.d);
                long j2 = fr2Var.e;
                cr2 cr2Var = new cr2(fr2Var, (byte) 2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new tc((byte) 0), new kz4(s1, j2, cr2Var, (byte) 3));
                return;
            case 1:
                HashSet hashSet = ((cx7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 2:
                p8b p8bVar = (p8b) obj;
                p8bVar.v1 = j;
                p8bVar.u1 = j;
                if (z) {
                    if6 if6Var = p8bVar.w1;
                    if6Var.c = j;
                    p8bVar.x1.set(if6Var);
                }
                p8bVar.C0();
                p8bVar.z1.a(true, true);
                o8b o8bVar = p8bVar.t1;
                if (o8bVar != null) {
                    o8bVar.setMyPrivacy(p8bVar.u1);
                    return;
                }
                return;
            case 3:
                fib fibVar = (fib) obj;
                kib kibVar = fibVar.a0;
                if (z) {
                    int i = kib.T1;
                    xi7.s1(kibVar.a).c3(Long.valueOf(j), new p14(fibVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = kib.T1;
                xi7.s1(kibVar.a).e3(0, j, true);
                return;
            default:
                f7c f7cVar = (f7c) obj;
                f7cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                f7cVar.a.l(j);
                f7cVar.b.l(j);
                f7cVar.d.delete(j);
                f7cVar.s.l(j);
                TLRPC.Chat M0 = f7cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    f7cVar.n(0, j, z);
                }
                f7cVar.y(j, true);
                return;
        }
    }

    public dr2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = z;
    }
}
