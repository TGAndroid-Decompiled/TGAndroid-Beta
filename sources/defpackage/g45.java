package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class g45 implements kfc {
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
                v45 v45Var = (v45) this.d;
                kfc kfcVar = (kfc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    v45Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    kfcVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                ht2.w(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.P(sb.toString());
                Utilities.d.c(new j45(cVar, z, v45Var, proofchallenge, currentTime, kfcVar));
                return;
            default:
                s65 s65Var = (s65) this.c;
                gu guVar = (gu) this.d;
                o65 o65Var = (o65) this.e;
                boolean z2 = this.b;
                v45 v45Var2 = (v45) obj;
                String str2 = (String) obj2;
                if (v45Var2 != null && str2 == null) {
                    v45 b = v45Var2.b();
                    i45 i45Var = new i45(b, guVar, (byte) 5);
                    String str3 = o65Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = o65Var.a;
                    if ("sendTransaction".equals(str3) && ye7.t1(s65Var.a).Y3.contains(s65.k(tonconnectsession.id, o65Var.b).concat(".transfer"))) {
                        s65Var.B(o65Var, b, i45Var);
                        return;
                    }
                    k65 k65Var = new k65(s65Var, o65Var, i45Var, z2, b);
                    if (tonconnectsession.closed) {
                        k65Var.a(null);
                        return;
                    }
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = tonconnectsession.client_id;
                    s65Var.f.sendRequestTyped(tonconnectregisterkey, new lc((byte) 0), new nv0(i45Var, b, o65Var, k65Var, (byte) 10));
                    return;
                }
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                guVar.a(str2);
                return;
        }
    }
}
