package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
public final class fcb implements yjf {
    public final byte a;
    public final ncb b;

    public fcb(ncb ncbVar, byte b) {
        this.a = b;
        this.b = ncbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ncb ncbVar = this.b;
        switch (b) {
            case 0:
                tcb tcbVar = ncbVar.d0;
                tcbVar.l1 = (h4c) obj;
                HashSet hashSet = tcbVar.t1;
                hashSet.clear();
                if (tcbVar.D1 && tcbVar.z1) {
                    tcbVar.z1 = false;
                }
                yjf yjfVar = tcbVar.P1;
                if (yjfVar != null) {
                    yjfVar.a(tcbVar.l1);
                }
                ycb ycbVar = tcbVar.Q1;
                if (ycbVar != null) {
                    ycbVar.a(new HashSet(hashSet));
                }
                ncbVar.h(true);
                return;
            case 1:
                tcb tcbVar2 = ncbVar.d0;
                int i = tcb.W1;
                tcbVar2.B0(new rcb(5, tcbVar2.a, (ArrayList) obj), new lb8(tcbVar2, (byte) 1), false);
                return;
            case 2:
                tcb tcbVar3 = ncbVar.d0;
                HashSet hashSet2 = tcbVar3.t1;
                hashSet2.add(Integer.valueOf(((m8b) obj).a));
                ncbVar.h(true);
                ycb ycbVar2 = tcbVar3.Q1;
                if (ycbVar2 != null) {
                    ycbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                ncbVar.M = str;
                ncbVar.h(false);
                return;
        }
    }
}
