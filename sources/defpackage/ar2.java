package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
public final class ar2 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;

    public ar2(ax7 ax7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = ax7Var;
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
                cr2 cr2Var = (cr2) obj;
                cr2Var.i = null;
                cr2Var.g.l(j);
                for (int size = cr2Var.j.size() - 1; size >= 0; size--) {
                    if (gj3.n(((vzb) cr2Var.j.get(size)).peer) == j) {
                        cr2Var.j.remove(size);
                    }
                }
                cr2Var.a();
                br2 br2Var = cr2Var.h;
                if (br2Var != null) {
                    br2Var.O();
                }
                mk7 w1 = mk7.w1(cr2Var.d);
                long j2 = cr2Var.e;
                zq2 zq2Var = new zq2(cr2Var, (byte) 2);
                ?? tLMethod = new TLMethod();
                tLMethod.community = w1.j1(j2);
                tLMethod.peer = w1.n1(j);
                tLMethod.reject = !z;
                w1.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new b15(w1, j2, zq2Var, (byte) 3));
                return;
            case 1:
                ((cr7) ((nk4) obj).a).d.h(j, z);
                return;
            case 2:
                HashSet hashSet = ((dz7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 3:
                ((dwa) ((ui2) obj).c).d.h(j, z);
                return;
            case 4:
                cab cabVar = (cab) obj;
                cabVar.y1 = j;
                cabVar.x1 = j;
                if (z) {
                    mg6 mg6Var = cabVar.z1;
                    mg6Var.c = j;
                    cabVar.A1.set(mg6Var);
                }
                cabVar.D0();
                cabVar.C1.a(true, true);
                bab babVar = cabVar.w1;
                if (babVar != null) {
                    babVar.setMyPrivacy(cabVar.x1);
                    return;
                }
                return;
            case 5:
                sjb sjbVar = (sjb) obj;
                xjb xjbVar = sjbVar.d0;
                if (z) {
                    int i = xjb.W1;
                    mk7.w1(xjbVar.a).e3(Long.valueOf(j), new w24(sjbVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = xjb.W1;
                mk7.w1(xjbVar.a).h3(0, j, true);
                return;
            default:
                wwe wweVar = (wwe) obj;
                wweVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                wweVar.a.l(j);
                wweVar.b.l(j);
                wweVar.d.delete(j);
                wweVar.b(j);
                bxb O0 = wweVar.getMessagesController().O0(Long.valueOf(j));
                if (O0 != null && (O0.forum || O0.monoforum)) {
                    wweVar.o(0, j, z);
                }
                wweVar.z(j, true);
                return;
        }
    }

    public ar2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
    }
}
