package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class g45 implements ggc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public g45(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
                u45 u45Var = (u45) this.d;
                ggc ggcVar = (ggc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    u45Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    ggcVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                ls2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.S(sb.toString());
                Utilities.d.c(new i45(cVar, z, u45Var, proofchallenge, currentTime, ggcVar));
                return;
            default:
                a75 a75Var = (a75) this.c;
                ft ftVar = (ft) this.d;
                w65 w65Var = (w65) this.e;
                boolean z2 = this.b;
                u45 u45Var2 = (u45) obj;
                String str2 = (String) obj2;
                if (u45Var2 != null && str2 == null) {
                    u45 b = u45Var2.b();
                    c55 c55Var = new c55(b, ftVar, (byte) 5);
                    String str3 = w65Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = w65Var.a;
                    if ("sendTransaction".equals(str3) && ef7.s1(a75Var.a).Y3.contains(a75.k(tonconnectsession.id, w65Var.b).concat(".transfer"))) {
                        a75Var.B(w65Var, b, c55Var);
                        return;
                    }
                    s65 s65Var = new s65(a75Var, w65Var, c55Var, z2, b);
                    if (tonconnectsession.closed) {
                        s65Var.a(null);
                        return;
                    }
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = tonconnectsession.client_id;
                    a75Var.f.sendRequestTyped(tonconnectregisterkey, new ic((byte) 0), new nu0(c55Var, b, w65Var, s65Var, (byte) 10));
                    return;
                }
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                ftVar.a(str2);
                return;
        }
    }
}
