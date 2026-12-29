package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class aa5 implements nbf {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public aa5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                pa5 pa5Var = (pa5) this.d;
                nbf nbfVar = (nbf) this.e;
                boolean z = this.b;
                zld zldVar = (zld) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (zldVar == null) {
                    pa5Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    nbfVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                eu2.w(sb, zldVar.expires, ", now = ", currentTime, ", expires in ");
                sb.append(zldVar.expires - currentTime);
                sb.append("s");
                c.V(sb.toString());
                Utilities.d.b(new da5(cVar, z, pa5Var, zldVar, currentTime, nbfVar));
                return;
            default:
                uc5 uc5Var = (uc5) this.c;
                xi7 xi7Var = (xi7) this.d;
                rc5 rc5Var = (rc5) this.e;
                boolean z2 = this.b;
                pa5 pa5Var2 = (pa5) obj;
                String str2 = (String) obj2;
                if (pa5Var2 != null && str2 == null) {
                    pa5 b = pa5Var2.b();
                    ca5 ca5Var = new ca5(b, xi7Var, (byte) 7);
                    String str3 = rc5Var.e;
                    lvc lvcVar = rc5Var.a;
                    if ("sendTransaction".equals(str3) && mk7.w1(uc5Var.a).d4.contains(uc5.k(lvcVar.id, rc5Var.b).concat(".transfer"))) {
                        uc5Var.B(rc5Var, b, ca5Var);
                        return;
                    }
                    mc5 mc5Var = new mc5(uc5Var, rc5Var, ca5Var, z2, b);
                    if (lvcVar.closed) {
                        mc5Var.a(null);
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.session_id = lvcVar.id;
                    tLMethod.client_id = lvcVar.client_id;
                    uc5Var.f.sendRequestTyped(tLMethod, new lc((byte) 0), new ew0(ca5Var, b, rc5Var, mc5Var, (byte) 10));
                    return;
                }
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                xi7Var.a(str2);
                return;
        }
    }
}
