package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class bcb implements gfc {
    public final byte a;
    public final jcb b;

    public bcb(jcb jcbVar, byte b) {
        this.a = b;
        this.b = jcbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jcb jcbVar = this.b;
        switch (b) {
            case 0:
                ocb ocbVar = jcbVar.a0;
                ocbVar.m1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = ocbVar.u1;
                hashSet.clear();
                if (ocbVar.E1 && ocbVar.A1) {
                    ocbVar.A1 = false;
                }
                gfc gfcVar = ocbVar.Q1;
                if (gfcVar != null) {
                    gfcVar.a(ocbVar.m1);
                }
                vcb vcbVar = ocbVar.R1;
                if (vcbVar != null) {
                    vcbVar.a(new HashSet(hashSet));
                }
                jcbVar.h(true);
                return;
            case 1:
                ocb ocbVar2 = jcbVar.a0;
                int i = ocb.X1;
                ocbVar2.H0(new mcb(5, ocbVar2.a, (ArrayList) obj), new z78(ocbVar2, (byte) 1), false);
                return;
            case 2:
                ocb ocbVar3 = jcbVar.a0;
                HashSet hashSet2 = ocbVar3.u1;
                hashSet2.add(Integer.valueOf(((m8b) obj).a));
                jcbVar.h(true);
                vcb vcbVar2 = ocbVar3.R1;
                if (vcbVar2 != null) {
                    vcbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                jcbVar.J = str;
                jcbVar.h(false);
                return;
        }
    }
}
