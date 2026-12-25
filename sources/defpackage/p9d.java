package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class p9d implements cxc {
    public final byte a;
    public final Object b;

    public p9d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        CharSequence V;
        jtc jtcVar;
        byte b2;
        byte b3 = this.a;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                ((u9d) ((qqa) obj2).e).m(obj);
                return;
            case 1:
                cn.g3(new l9d((dfd) obj2, (TLRPC.UserFull) obj, (byte) 18));
                return;
            case 2:
                hfd hfdVar = (hfd) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (hfdVar.a != b) {
                    hfdVar.a = b;
                    hfdVar.g0(hfdVar.getParentActivity());
                    hfdVar.k0();
                    tj6 tj6Var = hfdVar.h;
                    if (hfdVar.s != null) {
                        V = uo6.V(null, null, 2131742535, Integer.valueOf(b));
                    } else {
                        V = uo6.V(null, null, 2131742533, Integer.valueOf(b));
                    }
                    tj6Var.setText(V);
                    return;
                }
                return;
            case 3:
                akd akdVar = (akd) obj2;
                akdVar.r = ((ArrayList) obj).size();
                za zaVar = akdVar.a;
                if (zaVar != null && (jtcVar = zaVar.j3) != null && zaVar.K) {
                    jtcVar.O(true);
                    return;
                }
                return;
            default:
                qpd qpdVar = (qpd) obj2;
                if (((qa6) obj) == qa6.d && ((b2 = qpdVar.s) == 2 || b2 == 3)) {
                    qpdVar.s = (byte) 1;
                }
                qpdVar.h.run();
                return;
        }
    }
}
