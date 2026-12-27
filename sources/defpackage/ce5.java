package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class ce5 implements jhe {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ce5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
                re5 re5Var = (re5) this.d;
                jhe jheVar = (jhe) this.e;
                boolean z = this.b;
                wqc wqcVar = (wqc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (wqcVar == null) {
                    re5Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    jheVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                sw2.w(sb, wqcVar.expires, ", now = ", currentTime, ", expires in ");
                sb.append(wqcVar.expires - currentTime);
                sb.append("s");
                c.V(sb.toString());
                Utilities.d.b(new fe5(cVar, z, re5Var, wqcVar, currentTime, jheVar));
                return;
            default:
                wg5 wg5Var = (wg5) this.c;
                vo7 vo7Var = (vo7) this.d;
                tg5 tg5Var = (tg5) this.e;
                boolean z2 = this.b;
                re5 re5Var2 = (re5) obj;
                String str2 = (String) obj2;
                if (re5Var2 != null && str2 == null) {
                    re5 b = re5Var2.b();
                    ee5 ee5Var = new ee5(b, vo7Var, (byte) 8);
                    String str3 = tg5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = tg5Var.a;
                    if ("sendTransaction".equals(str3) && kq7.w1(wg5Var.a).d4.contains(wg5.k(tonconnectsession.id, tg5Var.b).concat(".transfer"))) {
                        wg5Var.B(tg5Var, b, ee5Var);
                        return;
                    }
                    pg5 pg5Var = new pg5(wg5Var, tg5Var, ee5Var, z2, b);
                    if (tonconnectsession.closed) {
                        pg5Var.a(null);
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.session_id = tonconnectsession.id;
                    tLMethod.client_id = tonconnectsession.client_id;
                    wg5Var.f.sendRequestTyped(tLMethod, new oc((byte) 0), new ex0(ee5Var, b, tg5Var, pg5Var, (byte) 10));
                    return;
                }
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                vo7Var.a(str2);
                return;
        }
    }
}
