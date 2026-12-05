package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class sgb implements fkc {
    public final byte a;
    public final ahb b;

    public sgb(ahb ahbVar, byte b) {
        this.a = b;
        this.b = ahbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ahb ahbVar = this.b;
        switch (b) {
            case 0:
                fhb fhbVar = ahbVar.a0;
                fhbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = fhbVar.q1;
                hashSet.clear();
                if (fhbVar.A1 && fhbVar.w1) {
                    fhbVar.w1 = false;
                }
                fkc fkcVar = fhbVar.M1;
                if (fkcVar != null) {
                    fkcVar.a(fhbVar.i1);
                }
                lhb lhbVar = fhbVar.N1;
                if (lhbVar != null) {
                    lhbVar.a(new HashSet(hashSet));
                }
                ahbVar.h(true);
                return;
            case 1:
                fhb fhbVar2 = ahbVar.a0;
                int i = fhb.T1;
                fhbVar2.B0(new dhb(5, fhbVar2.a, (ArrayList) obj), new kc8(fhbVar2, (byte) 1), false);
                return;
            case 2:
                fhb fhbVar3 = ahbVar.a0;
                HashSet hashSet2 = fhbVar3.q1;
                hashSet2.add(Integer.valueOf(((gdb) obj).a));
                ahbVar.h(true);
                lhb lhbVar2 = fhbVar3.N1;
                if (lhbVar2 != null) {
                    lhbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                ahbVar.J = str;
                ahbVar.h(false);
                return;
        }
    }
}
