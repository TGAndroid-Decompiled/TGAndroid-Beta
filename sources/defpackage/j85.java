package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class j85 implements qmc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public j85(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
                y85 y85Var = (y85) this.d;
                qmc qmcVar = (qmc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    y85Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    qmcVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                zu2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.S(sb.toString());
                Utilities.d.b(new m85(cVar, z, y85Var, proofchallenge, currentTime, qmcVar));
                return;
            default:
                eb5 eb5Var = (eb5) this.c;
                rd rdVar = (rd) this.d;
                ab5 ab5Var = (ab5) this.e;
                boolean z2 = this.b;
                y85 y85Var2 = (y85) obj;
                String str2 = (String) obj2;
                if (y85Var2 != null && str2 == null) {
                    y85 b = y85Var2.b();
                    l85 l85Var = new l85(b, rdVar, (byte) 6);
                    String str3 = ab5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = ab5Var.a;
                    if ("sendTransaction".equals(str3) && lj7.s1(eb5Var.a).a4.contains(eb5.k(tonconnectsession.id, ab5Var.b).concat(".transfer"))) {
                        eb5Var.B(ab5Var, b, l85Var);
                        return;
                    }
                    wa5 wa5Var = new wa5(eb5Var, ab5Var, l85Var, z2, b);
                    if (tonconnectsession.closed) {
                        wa5Var.a(null);
                        return;
                    }
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = tonconnectsession.client_id;
                    eb5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new wv0(l85Var, b, ab5Var, wa5Var, (byte) 10));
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
