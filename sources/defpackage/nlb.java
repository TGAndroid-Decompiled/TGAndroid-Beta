package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class nlb implements cqc {
    public final byte a;
    public final vlb b;

    public nlb(vlb vlbVar, byte b) {
        this.a = b;
        this.b = vlbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vlb vlbVar = this.b;
        switch (b) {
            case 0:
                bmb bmbVar = vlbVar.a0;
                bmbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = bmbVar.q1;
                hashSet.clear();
                if (bmbVar.A1 && bmbVar.w1) {
                    bmbVar.w1 = false;
                }
                cqc cqcVar = bmbVar.M1;
                if (cqcVar != null) {
                    cqcVar.a(bmbVar.i1);
                }
                hmb hmbVar = bmbVar.N1;
                if (hmbVar != null) {
                    hmbVar.a(new HashSet(hashSet));
                }
                vlbVar.h(true);
                return;
            case 1:
                bmb bmbVar2 = vlbVar.a0;
                int i = bmb.T1;
                bmbVar2.C0(new zlb(5, bmbVar2.a, (ArrayList) obj), new jg8(bmbVar2, (byte) 1), false);
                return;
            case 2:
                bmb bmbVar3 = vlbVar.a0;
                HashSet hashSet2 = bmbVar3.q1;
                hashSet2.add(Integer.valueOf(((shb) obj).a));
                vlbVar.h(true);
                hmb hmbVar2 = bmbVar3.N1;
                if (hmbVar2 != null) {
                    hmbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                vlbVar.J = str;
                vlbVar.h(false);
                return;
        }
    }
}
