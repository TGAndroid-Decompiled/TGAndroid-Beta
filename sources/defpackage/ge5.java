package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_tonConnectRegisterKey;
import org.telegram.ui.Wallet.c;
public final class ge5 implements vwc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ge5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
                ue5 ue5Var = (ue5) this.d;
                vwc vwcVar = (vwc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    ue5Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    vwcVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                yw2.w(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.V(sb.toString());
                Utilities.d.b(new ie5(cVar, z, ue5Var, proofchallenge, currentTime, vwcVar));
                return;
            default:
                bh5 bh5Var = (bh5) this.c;
                se seVar = (se) this.d;
                xg5 xg5Var = (xg5) this.e;
                boolean z2 = this.b;
                ue5 ue5Var2 = (ue5) obj;
                String str2 = (String) obj2;
                if (ue5Var2 != null && str2 == null) {
                    ue5 b = ue5Var2.b();
                    fe5 fe5Var = new fe5(b, seVar, (byte) 8);
                    String str3 = xg5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = xg5Var.a;
                    if ("sendTransaction".equals(str3) && cq7.w1(bh5Var.a).d4.contains(bh5.k(tonconnectsession.id, xg5Var.b).concat(".transfer"))) {
                        bh5Var.B(xg5Var, b, fe5Var);
                        return;
                    }
                    tg5 tg5Var = new tg5(bh5Var, xg5Var, fe5Var, z2, b);
                    if (tonconnectsession.closed) {
                        tg5Var.a(null);
                        return;
                    }
                    TLMethod_wallet_tonConnectRegisterKey tLMethod_wallet_tonConnectRegisterKey = new TLMethod_wallet_tonConnectRegisterKey();
                    tLMethod_wallet_tonConnectRegisterKey.session_id = tonconnectsession.id;
                    tLMethod_wallet_tonConnectRegisterKey.client_id = tonconnectsession.client_id;
                    bh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectRegisterKey, new oc((byte) 0), new ix0(fe5Var, b, xg5Var, tg5Var, (byte) 10));
                    return;
                }
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                seVar.a(str2);
                return;
        }
    }
}
