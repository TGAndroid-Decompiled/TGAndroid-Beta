package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class pdd implements yvc {
    public final byte a;
    public final Object b;

    public pdd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        CharSequence V;
        ksc kscVar;
        byte b2;
        byte b3 = this.a;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                cm.f3(new mad((zdd) obj2, (TLRPC.UserFull) obj, (byte) 9));
                return;
            case 1:
                ced cedVar = (ced) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (cedVar.a != b) {
                    cedVar.a = b;
                    cedVar.g0(cedVar.getParentActivity());
                    cedVar.k0();
                    mi6 mi6Var = cedVar.h;
                    if (cedVar.s != null) {
                        V = on6.V(null, null, 2131742608, Integer.valueOf(b));
                    } else {
                        V = on6.V(null, null, 2131742606, Integer.valueOf(b));
                    }
                    mi6Var.setText(V);
                    return;
                }
                return;
            case 2:
                uid uidVar = (uid) obj2;
                uidVar.r = ((ArrayList) obj).size();
                za zaVar = uidVar.a;
                if (zaVar != null && (kscVar = zaVar.k3) != null && zaVar.K) {
                    kscVar.O(true);
                    return;
                }
                return;
            default:
                kod kodVar = (kod) obj2;
                if (((l96) obj) == l96.d && ((b2 = kodVar.s) == 2 || b2 == 3)) {
                    kodVar.s = (byte) 1;
                }
                kodVar.h.run();
                return;
        }
    }
}
