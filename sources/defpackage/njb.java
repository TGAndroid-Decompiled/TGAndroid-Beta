package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class njb implements zmc {
    public final byte a;
    public final vjb b;

    public njb(vjb vjbVar, byte b) {
        this.a = b;
        this.b = vjbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vjb vjbVar = this.b;
        switch (b) {
            case 0:
                bkb bkbVar = vjbVar.a0;
                bkbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = bkbVar.q1;
                hashSet.clear();
                if (bkbVar.A1 && bkbVar.w1) {
                    bkbVar.w1 = false;
                }
                zmc zmcVar = bkbVar.M1;
                if (zmcVar != null) {
                    zmcVar.a(bkbVar.i1);
                }
                hkb hkbVar = bkbVar.N1;
                if (hkbVar != null) {
                    hkbVar.a(new HashSet(hashSet));
                }
                vjbVar.h(true);
                return;
            case 1:
                bkb bkbVar2 = vjbVar.a0;
                int i = bkb.T1;
                bkbVar2.B0(new zjb(5, bkbVar2.a, (ArrayList) obj), new te8(bkbVar2, (byte) 1), false);
                return;
            case 2:
                bkb bkbVar3 = vjbVar.a0;
                HashSet hashSet2 = bkbVar3.q1;
                hashSet2.add(Integer.valueOf(((wfb) obj).a));
                vjbVar.h(true);
                hkb hkbVar2 = bkbVar3.N1;
                if (hkbVar2 != null) {
                    hkbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                vjbVar.J = str;
                vjbVar.h(false);
                return;
        }
    }
}
