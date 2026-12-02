package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class efb implements qic {
    public final byte a;
    public final nfb b;

    public efb(nfb nfbVar, byte b) {
        this.a = b;
        this.b = nfbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nfb nfbVar = this.b;
        switch (b) {
            case 0:
                sfb sfbVar = nfbVar.a0;
                sfbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = sfbVar.q1;
                hashSet.clear();
                if (sfbVar.A1 && sfbVar.w1) {
                    sfbVar.w1 = false;
                }
                qic qicVar = sfbVar.M1;
                if (qicVar != null) {
                    qicVar.a(sfbVar.i1);
                }
                zfb zfbVar = sfbVar.N1;
                if (zfbVar != null) {
                    zfbVar.a(new HashSet(hashSet));
                }
                nfbVar.h(true);
                return;
            case 1:
                sfb sfbVar2 = nfbVar.a0;
                int i = sfb.T1;
                sfbVar2.B0(new qfb(5, sfbVar2.a, (ArrayList) obj), new ab8(sfbVar2, (byte) 1), false);
                return;
            case 2:
                sfb sfbVar3 = nfbVar.a0;
                HashSet hashSet2 = sfbVar3.q1;
                hashSet2.add(Integer.valueOf(((rbb) obj).a));
                nfbVar.h(true);
                zfb zfbVar2 = sfbVar3.N1;
                if (zfbVar2 != null) {
                    zfbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                nfbVar.J = str;
                nfbVar.h(false);
                return;
        }
    }
}
