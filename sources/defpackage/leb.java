package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class leb implements vhc {
    public final byte a;
    public final ueb b;

    public leb(ueb uebVar, byte b) {
        this.a = b;
        this.b = uebVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ueb uebVar = this.b;
        switch (b) {
            case 0:
                zeb zebVar = uebVar.a0;
                zebVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = zebVar.q1;
                hashSet.clear();
                if (zebVar.A1 && zebVar.w1) {
                    zebVar.w1 = false;
                }
                vhc vhcVar = zebVar.M1;
                if (vhcVar != null) {
                    vhcVar.a(zebVar.i1);
                }
                gfb gfbVar = zebVar.N1;
                if (gfbVar != null) {
                    gfbVar.a(new HashSet(hashSet));
                }
                uebVar.h(true);
                return;
            case 1:
                zeb zebVar2 = uebVar.a0;
                int i = zeb.T1;
                zebVar2.B0(new xeb(5, zebVar2.a, (ArrayList) obj), new ka8(zebVar2, (byte) 1), false);
                return;
            case 2:
                zeb zebVar3 = uebVar.a0;
                HashSet hashSet2 = zebVar3.q1;
                hashSet2.add(Integer.valueOf(((yab) obj).a));
                uebVar.h(true);
                gfb gfbVar2 = zebVar3.N1;
                if (gfbVar2 != null) {
                    gfbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                uebVar.J = str;
                uebVar.h(false);
                return;
        }
    }
}
