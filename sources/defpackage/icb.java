package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class icb implements rfc {
    public final byte a;
    public final rcb b;

    public icb(rcb rcbVar, byte b) {
        this.a = b;
        this.b = rcbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rcb rcbVar = this.b;
        switch (b) {
            case 0:
                wcb wcbVar = rcbVar.a0;
                wcbVar.m1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = wcbVar.u1;
                hashSet.clear();
                if (wcbVar.E1 && wcbVar.A1) {
                    wcbVar.A1 = false;
                }
                rfc rfcVar = wcbVar.Q1;
                if (rfcVar != null) {
                    rfcVar.a(wcbVar.m1);
                }
                ddb ddbVar = wcbVar.R1;
                if (ddbVar != null) {
                    ddbVar.a(new HashSet(hashSet));
                }
                rcbVar.h(true);
                return;
            case 1:
                wcb wcbVar2 = rcbVar.a0;
                int i = wcb.X1;
                wcbVar2.H0(new ucb(5, wcbVar2.a, (ArrayList) obj), new k88(wcbVar2, (byte) 1), false);
                return;
            case 2:
                wcb wcbVar3 = rcbVar.a0;
                HashSet hashSet2 = wcbVar3.u1;
                hashSet2.add(Integer.valueOf(((t8b) obj).a));
                rcbVar.h(true);
                ddb ddbVar2 = wcbVar3.R1;
                if (ddbVar2 != null) {
                    ddbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                rcbVar.J = str;
                rcbVar.h(false);
                return;
        }
    }
}
