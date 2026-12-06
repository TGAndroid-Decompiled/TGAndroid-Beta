package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class n65 implements fkc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public n65(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
                b75 b75Var = (b75) this.d;
                fkc fkcVar = (fkc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    b75Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    fkcVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                gu2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.S(sb.toString());
                Utilities.d.b(new p65(cVar, z, b75Var, proofchallenge, currentTime, fkcVar));
                return;
            default:
                h95 h95Var = (h95) this.c;
                yt ytVar = (yt) this.d;
                d95 d95Var = (d95) this.e;
                boolean z2 = this.b;
                b75 b75Var2 = (b75) obj;
                String str2 = (String) obj2;
                if (b75Var2 != null && str2 == null) {
                    b75 b = b75Var2.b();
                    j75 j75Var = new j75(b, ytVar, (byte) 5);
                    String str3 = d95Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = d95Var.a;
                    if ("sendTransaction".equals(str3) && qh7.s1(h95Var.a).a4.contains(h95.k(tonconnectsession.id, d95Var.b).concat(".transfer"))) {
                        h95Var.B(d95Var, b, j75Var);
                        return;
                    }
                    z85 z85Var = new z85(h95Var, d95Var, j75Var, z2, b);
                    if (tonconnectsession.closed) {
                        z85Var.a(null);
                        return;
                    }
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = tonconnectsession.client_id;
                    h95Var.f.sendRequestTyped(tonconnectregisterkey, new sc((byte) 0), new rv0(j75Var, b, d95Var, z85Var, (byte) 10));
                    return;
                }
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                ytVar.a(str2);
                return;
        }
    }
}
