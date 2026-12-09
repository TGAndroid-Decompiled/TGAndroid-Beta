package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class s75 implements zkc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public s75(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
                h85 h85Var = (h85) this.d;
                zkc zkcVar = (zkc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    h85Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    zkcVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                lu2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.S(sb.toString());
                Utilities.d.b(new v75(cVar, z, h85Var, proofchallenge, currentTime, zkcVar));
                return;
            default:
                ma5 ma5Var = (ma5) this.c;
                rd rdVar = (rd) this.d;
                ia5 ia5Var = (ia5) this.e;
                boolean z2 = this.b;
                h85 h85Var2 = (h85) obj;
                String str2 = (String) obj2;
                if (h85Var2 != null && str2 == null) {
                    h85 b = h85Var2.b();
                    u75 u75Var = new u75(b, rdVar, (byte) 6);
                    String str3 = ia5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = ia5Var.a;
                    if ("sendTransaction".equals(str3) && xi7.s1(ma5Var.a).a4.contains(ma5.k(tonconnectsession.id, ia5Var.b).concat(".transfer"))) {
                        ma5Var.B(ia5Var, b, u75Var);
                        return;
                    }
                    ea5 ea5Var = new ea5(ma5Var, ia5Var, u75Var, z2, b);
                    if (tonconnectsession.closed) {
                        ea5Var.a(null);
                        return;
                    }
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = tonconnectsession.client_id;
                    ma5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new wv0(u75Var, b, ia5Var, ea5Var, (byte) 10));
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
