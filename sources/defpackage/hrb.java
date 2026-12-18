package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class hrb implements yvc {
    public final byte a;
    public final prb b;

    public hrb(prb prbVar, byte b) {
        this.a = b;
        this.b = prbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        prb prbVar = this.b;
        switch (b) {
            case 0:
                urb urbVar = prbVar.d0;
                urbVar.l1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = urbVar.t1;
                hashSet.clear();
                if (urbVar.D1 && urbVar.z1) {
                    urbVar.z1 = false;
                }
                yvc yvcVar = urbVar.P1;
                if (yvcVar != null) {
                    yvcVar.a(urbVar.l1);
                }
                asb asbVar = urbVar.Q1;
                if (asbVar != null) {
                    asbVar.a(new HashSet(hashSet));
                }
                prbVar.h(true);
                return;
            case 1:
                urb urbVar2 = prbVar.d0;
                int i = urb.W1;
                urbVar2.B0(new srb(5, urbVar2.a, (ArrayList) obj), new ll8(urbVar2, (byte) 1), false);
                return;
            case 2:
                urb urbVar3 = prbVar.d0;
                HashSet hashSet2 = urbVar3.t1;
                hashSet2.add(Integer.valueOf(((pnb) obj).a));
                prbVar.h(true);
                asb asbVar2 = urbVar3.Q1;
                if (asbVar2 != null) {
                    asbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                prbVar.M = str;
                prbVar.h(false);
                return;
        }
    }
}
