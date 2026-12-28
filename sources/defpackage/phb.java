package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
public final class phb implements d8f {
    public final byte a;
    public final xhb b;

    public phb(xhb xhbVar, byte b) {
        this.a = b;
        this.b = xhbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xhb xhbVar = this.b;
        switch (b) {
            case 0:
                cib cibVar = xhbVar.d0;
                cibVar.l1 = (p5c) obj;
                HashSet hashSet = cibVar.t1;
                hashSet.clear();
                if (cibVar.D1 && cibVar.z1) {
                    cibVar.z1 = false;
                }
                d8f d8fVar = cibVar.P1;
                if (d8fVar != null) {
                    d8fVar.a(cibVar.l1);
                }
                iib iibVar = cibVar.Q1;
                if (iibVar != null) {
                    iibVar.a(new HashSet(hashSet));
                }
                xhbVar.h(true);
                return;
            case 1:
                cib cibVar2 = xhbVar.d0;
                int i = cib.W1;
                cibVar2.C0(new aib(5, cibVar2.a, (ArrayList) obj), new pe8(cibVar2, (byte) 1), false);
                return;
            case 2:
                cib cibVar3 = xhbVar.d0;
                HashSet hashSet2 = cibVar3.t1;
                hashSet2.add(Integer.valueOf(((xdb) obj).a));
                xhbVar.h(true);
                iib iibVar2 = cibVar3.Q1;
                if (iibVar2 != null) {
                    iibVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                xhbVar.M = str;
                xhbVar.h(false);
                return;
        }
    }
}
