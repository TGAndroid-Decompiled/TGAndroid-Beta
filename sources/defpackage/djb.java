package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class djb implements qmc {
    public final byte a;
    public final ljb b;

    public djb(ljb ljbVar, byte b) {
        this.a = b;
        this.b = ljbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ljb ljbVar = this.b;
        switch (b) {
            case 0:
                rjb rjbVar = ljbVar.a0;
                rjbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = rjbVar.q1;
                hashSet.clear();
                if (rjbVar.A1 && rjbVar.w1) {
                    rjbVar.w1 = false;
                }
                qmc qmcVar = rjbVar.M1;
                if (qmcVar != null) {
                    qmcVar.a(rjbVar.i1);
                }
                xjb xjbVar = rjbVar.N1;
                if (xjbVar != null) {
                    xjbVar.a(new HashSet(hashSet));
                }
                ljbVar.h(true);
                return;
            case 1:
                rjb rjbVar2 = ljbVar.a0;
                int i = rjb.T1;
                rjbVar2.B0(new pjb(5, rjbVar2.a, (ArrayList) obj), new pe8(rjbVar2, (byte) 1), false);
                return;
            case 2:
                rjb rjbVar3 = ljbVar.a0;
                HashSet hashSet2 = rjbVar3.q1;
                hashSet2.add(Integer.valueOf(((sfb) obj).a));
                ljbVar.h(true);
                xjb xjbVar2 = rjbVar3.N1;
                if (xjbVar2 != null) {
                    xjbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                ljbVar.J = str;
                ljbVar.h(false);
                return;
        }
    }
}
