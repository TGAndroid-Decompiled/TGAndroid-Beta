package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class ot2 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;

    public ot2(a38 a38Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = a38Var;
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
                qt2 qt2Var = (qt2) obj;
                qt2Var.i = null;
                qt2Var.g.l(j);
                for (int size = qt2Var.j.size() - 1; size >= 0; size--) {
                    if (dm3.n(((i2c) qt2Var.j.get(size)).peer) == j) {
                        qt2Var.j.remove(size);
                    }
                }
                qt2Var.a();
                pt2 pt2Var = qt2Var.h;
                if (pt2Var != null) {
                    pt2Var.T();
                }
                kq7 w1 = kq7.w1(qt2Var.d);
                long j2 = qt2Var.e;
                nt2 nt2Var = new nt2(qt2Var, (byte) 2);
                ?? tLMethod = new TLMethod();
                tLMethod.community = w1.j1(j2);
                tLMethod.peer = w1.n1(j);
                tLMethod.reject = !z;
                w1.getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new b55(w1, j2, nt2Var, (byte) 3));
                return;
            case 1:
                ((bx7) ((kc5) obj).b).d.j(j, z);
                return;
            case 2:
                HashSet hashSet = ((c58) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 3:
                ((k5b) ((gl2) obj).c).d.j(j, z);
                return;
            case 4:
                njb njbVar = (njb) obj;
                njbVar.y1 = j;
                njbVar.x1 = j;
                if (z) {
                    om6 om6Var = njbVar.z1;
                    om6Var.c = j;
                    njbVar.A1.set(om6Var);
                }
                njbVar.D0();
                njbVar.C1.a(true, true);
                mjb mjbVar = njbVar.w1;
                if (mjbVar != null) {
                    mjbVar.setMyPrivacy(njbVar.x1);
                    return;
                }
                return;
            case 5:
                ktb ktbVar = (ktb) obj;
                ptb ptbVar = ktbVar.d0;
                if (z) {
                    int i = ptb.W1;
                    kq7.w1(ptbVar.a).g3(Long.valueOf(j), new z54(ktbVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = ptb.W1;
                kq7.w1(ptbVar.a).j3(0, j, true);
                return;
            default:
                u2e u2eVar = (u2e) obj;
                u2eVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                u2eVar.a.l(j);
                u2eVar.b.l(j);
                u2eVar.d.delete(j);
                u2eVar.b(j);
                TLRPC.Chat O0 = u2eVar.getMessagesController().O0(Long.valueOf(j));
                if (O0 != null && (O0.forum || O0.monoforum)) {
                    u2eVar.o(0, j, z);
                }
                u2eVar.z(j, true);
                return;
        }
    }

    public ot2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
    }
}
