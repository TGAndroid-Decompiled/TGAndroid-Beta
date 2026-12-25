package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tlgen.TLMethod_communities_togglePeerLinkRequestApproval;
public final class ut2 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;

    public ut2(r28 r28Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = r28Var;
        this.c = z;
        this.b = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        long j = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                wt2 wt2Var = (wt2) obj;
                wt2Var.i = null;
                wt2Var.g.l(j);
                for (int size = wt2Var.j.size() - 1; size >= 0; size--) {
                    if (im3.n(((TL_communities.CommunityPeerRequest) wt2Var.j.get(size)).peer) == j) {
                        wt2Var.j.remove(size);
                    }
                }
                wt2Var.a();
                vt2 vt2Var = wt2Var.h;
                if (vt2Var != null) {
                    vt2Var.y();
                }
                cq7 w1 = cq7.w1(wt2Var.d);
                long j2 = wt2Var.e;
                tt2 tt2Var = new tt2(wt2Var, (byte) 2);
                TLMethod_communities_togglePeerLinkRequestApproval tLMethod_communities_togglePeerLinkRequestApproval = new TLMethod_communities_togglePeerLinkRequestApproval();
                tLMethod_communities_togglePeerLinkRequestApproval.community = w1.j1(j2);
                tLMethod_communities_togglePeerLinkRequestApproval.peer = w1.n1(j);
                tLMethod_communities_togglePeerLinkRequestApproval.reject = !z;
                w1.getConnectionsManager().sendRequestTyped(tLMethod_communities_togglePeerLinkRequestApproval, new oc((byte) 0), new e55(w1, j2, tt2Var, (byte) 3));
                return;
            case 1:
                ((rw7) ((jo4) obj).b).d.i(j, z);
                return;
            case 2:
                HashSet hashSet = ((t48) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 3:
                ((s4b) ((nl2) obj).c).d.i(j, z);
                return;
            case 4:
                vib vibVar = (vib) obj;
                vibVar.y1 = j;
                vibVar.x1 = j;
                if (z) {
                    sm6 sm6Var = vibVar.z1;
                    sm6Var.c = j;
                    vibVar.A1.set(sm6Var);
                }
                vibVar.D0();
                vibVar.C1.a(true, true);
                uib uibVar = vibVar.w1;
                if (uibVar != null) {
                    uibVar.setMyPrivacy(vibVar.x1);
                    return;
                }
                return;
            case 5:
                ssb ssbVar = (ssb) obj;
                ysb ysbVar = ssbVar.d0;
                if (z) {
                    int i = ysb.W1;
                    cq7.w1(ysbVar.a).g3(Long.valueOf(j), new d64(ssbVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = ysb.W1;
                cq7.w1(ysbVar.a).j3(0, j, true);
                return;
            default:
                gic gicVar = (gic) obj;
                gicVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                gicVar.a.l(j);
                gicVar.b.l(j);
                gicVar.d.delete(j);
                gicVar.b(j);
                TLRPC.Chat O0 = gicVar.getMessagesController().O0(Long.valueOf(j));
                if (O0 != null && (O0.forum || O0.monoforum)) {
                    gicVar.o(0, j, z);
                }
                gicVar.z(j, true);
                return;
        }
    }

    public ut2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
    }
}
