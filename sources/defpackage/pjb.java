package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class pjb implements cnc {
    public final byte a;
    public final xjb b;

    public pjb(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                dkb dkbVar = xjbVar.a0;
                dkbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = dkbVar.q1;
                hashSet.clear();
                if (dkbVar.A1 && dkbVar.w1) {
                    dkbVar.w1 = false;
                }
                cnc cncVar = dkbVar.M1;
                if (cncVar != null) {
                    cncVar.a(dkbVar.i1);
                }
                jkb jkbVar = dkbVar.N1;
                if (jkbVar != null) {
                    jkbVar.a(new HashSet(hashSet));
                }
                xjbVar.h(true);
                return;
            case 1:
                dkb dkbVar2 = xjbVar.a0;
                int i = dkb.T1;
                dkbVar2.B0(new bkb(5, dkbVar2.a, (ArrayList) obj), new ve8(dkbVar2, (byte) 1), false);
                return;
            case 2:
                dkb dkbVar3 = xjbVar.a0;
                HashSet hashSet2 = dkbVar3.q1;
                hashSet2.add(Integer.valueOf(((yfb) obj).a));
                xjbVar.h(true);
                jkb jkbVar2 = dkbVar3.N1;
                if (jkbVar2 != null) {
                    jkbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                xjbVar.J = str;
                xjbVar.h(false);
                return;
        }
    }
}
