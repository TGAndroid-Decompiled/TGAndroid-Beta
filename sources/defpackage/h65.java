package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class h65 implements yjc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public h65(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
                v65 v65Var = (v65) this.d;
                yjc yjcVar = (yjc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    v65Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    yjcVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                zt2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.S(sb.toString());
                Utilities.d.b(new j65(cVar, z, v65Var, proofchallenge, currentTime, yjcVar));
                return;
            default:
                b95 b95Var = (b95) this.c;
                tt ttVar = (tt) this.d;
                x85 x85Var = (x85) this.e;
                boolean z2 = this.b;
                v65 v65Var2 = (v65) obj;
                String str2 = (String) obj2;
                if (v65Var2 != null && str2 == null) {
                    v65 b = v65Var2.b();
                    d75 d75Var = new d75(b, ttVar, (byte) 5);
                    String str3 = x85Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = x85Var.a;
                    if ("sendTransaction".equals(str3) && kh7.s1(b95Var.a).a4.contains(b95.k(tonconnectsession.id, x85Var.b).concat(".transfer"))) {
                        b95Var.B(x85Var, b, d75Var);
                        return;
                    }
                    t85 t85Var = new t85(b95Var, x85Var, d75Var, z2, b);
                    if (tonconnectsession.closed) {
                        t85Var.a(null);
                        return;
                    }
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = tonconnectsession.client_id;
                    b95Var.f.sendRequestTyped(tonconnectregisterkey, new qc((byte) 0), new mv0(d75Var, b, x85Var, t85Var, (byte) 10));
                    return;
                }
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                ttVar.a(str2);
                return;
        }
    }
}
