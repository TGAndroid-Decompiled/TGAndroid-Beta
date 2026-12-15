package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class k85 implements smc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public k85(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
                z85 z85Var = (z85) this.d;
                smc smcVar = (smc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    z85Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    smcVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                zu2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.S(sb.toString());
                Utilities.d.b(new n85(cVar, z, z85Var, proofchallenge, currentTime, smcVar));
                return;
            default:
                fb5 fb5Var = (fb5) this.c;
                rd rdVar = (rd) this.d;
                bb5 bb5Var = (bb5) this.e;
                boolean z2 = this.b;
                z85 z85Var2 = (z85) obj;
                String str2 = (String) obj2;
                if (z85Var2 != null && str2 == null) {
                    z85 b = z85Var2.b();
                    m85 m85Var = new m85(b, rdVar, (byte) 6);
                    String str3 = bb5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = bb5Var.a;
                    if ("sendTransaction".equals(str3) && mj7.s1(fb5Var.a).a4.contains(fb5.k(tonconnectsession.id, bb5Var.b).concat(".transfer"))) {
                        fb5Var.B(bb5Var, b, m85Var);
                        return;
                    }
                    xa5 xa5Var = new xa5(fb5Var, bb5Var, m85Var, z2, b);
                    if (tonconnectsession.closed) {
                        xa5Var.a(null);
                        return;
                    }
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = tonconnectsession.client_id;
                    fb5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new wv0(m85Var, b, bb5Var, xa5Var, (byte) 10));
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
