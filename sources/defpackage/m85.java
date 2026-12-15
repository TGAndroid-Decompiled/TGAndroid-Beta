package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class m85 implements vmc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public m85(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
                b95 b95Var = (b95) this.d;
                vmc vmcVar = (vmc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    b95Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    vmcVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                zu2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.S(sb.toString());
                Utilities.d.b(new p85(cVar, z, b95Var, proofchallenge, currentTime, vmcVar));
                return;
            default:
                ib5 ib5Var = (ib5) this.c;
                rd rdVar = (rd) this.d;
                eb5 eb5Var = (eb5) this.e;
                boolean z2 = this.b;
                b95 b95Var2 = (b95) obj;
                String str2 = (String) obj2;
                if (b95Var2 != null && str2 == null) {
                    b95 b = b95Var2.b();
                    o85 o85Var = new o85(b, rdVar, (byte) 6);
                    String str3 = eb5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = eb5Var.a;
                    if ("sendTransaction".equals(str3) && oj7.s1(ib5Var.a).a4.contains(ib5.k(tonconnectsession.id, eb5Var.b).concat(".transfer"))) {
                        ib5Var.B(eb5Var, b, o85Var);
                        return;
                    }
                    ab5 ab5Var = new ab5(ib5Var, eb5Var, o85Var, z2, b);
                    if (tonconnectsession.closed) {
                        ab5Var.a(null);
                        return;
                    }
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = tonconnectsession.client_id;
                    ib5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new wv0(o85Var, b, eb5Var, ab5Var, (byte) 10));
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
