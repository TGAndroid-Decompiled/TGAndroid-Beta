package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class h85 implements jmc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public h85(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
                w85 w85Var = (w85) this.d;
                jmc jmcVar = (jmc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    w85Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    jmcVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                zu2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.S(sb.toString());
                Utilities.d.b(new k85(cVar, z, w85Var, proofchallenge, currentTime, jmcVar));
                return;
            default:
                cb5 cb5Var = (cb5) this.c;
                rd rdVar = (rd) this.d;
                ya5 ya5Var = (ya5) this.e;
                boolean z2 = this.b;
                w85 w85Var2 = (w85) obj;
                String str2 = (String) obj2;
                if (w85Var2 != null && str2 == null) {
                    w85 b = w85Var2.b();
                    j85 j85Var = new j85(b, rdVar, (byte) 6);
                    String str3 = ya5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = ya5Var.a;
                    if ("sendTransaction".equals(str3) && ij7.s1(cb5Var.a).a4.contains(cb5.k(tonconnectsession.id, ya5Var.b).concat(".transfer"))) {
                        cb5Var.B(ya5Var, b, j85Var);
                        return;
                    }
                    ua5 ua5Var = new ua5(cb5Var, ya5Var, j85Var, z2, b);
                    if (tonconnectsession.closed) {
                        ua5Var.a(null);
                        return;
                    }
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = tonconnectsession.client_id;
                    cb5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new wv0(j85Var, b, ya5Var, ua5Var, (byte) 10));
                    return;
                }
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                rdVar.a(str2);
                return;
        }
    }
}
