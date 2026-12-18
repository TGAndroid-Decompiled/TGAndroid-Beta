package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class ad5 implements rvc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ad5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
                pd5 pd5Var = (pd5) this.d;
                rvc rvcVar = (rvc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    pd5Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    rvcVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                xv2.w(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.S(sb.toString());
                Utilities.d.b(new dd5(cVar, z, pd5Var, proofchallenge, currentTime, rvcVar));
                return;
            default:
                wf5 wf5Var = (wf5) this.c;
                sd sdVar = (sd) this.d;
                sf5 sf5Var = (sf5) this.e;
                boolean z2 = this.b;
                pd5 pd5Var2 = (pd5) obj;
                String str2 = (String) obj2;
                if (pd5Var2 != null && str2 == null) {
                    pd5 b = pd5Var2.b();
                    cd5 cd5Var = new cd5(b, sdVar, (byte) 6);
                    String str3 = sf5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = sf5Var.a;
                    if ("sendTransaction".equals(str3) && ep7.s1(wf5Var.a).d4.contains(wf5.k(tonconnectsession.id, sf5Var.b).concat(".transfer"))) {
                        wf5Var.B(sf5Var, b, cd5Var);
                        return;
                    }
                    of5 of5Var = new of5(wf5Var, sf5Var, cd5Var, z2, b);
                    if (tonconnectsession.closed) {
                        of5Var.a(null);
                        return;
                    }
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = tonconnectsession.client_id;
                    wf5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new kw0(cd5Var, b, sf5Var, of5Var, (byte) 10));
                    return;
                }
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                sdVar.a(str2);
                return;
        }
    }
}
