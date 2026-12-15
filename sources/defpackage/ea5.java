package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class ea5 implements smc {
    public final byte a = 0;
    public final fb5 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ea5(fb5 fb5Var, xg2 xg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = fb5Var;
        this.f = xg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fb5 fb5Var = this.b;
        switch (b) {
            case 0:
                m85 m85Var = (m85) this.f;
                z85 z85Var = (z85) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                ab5 ab5Var = (ab5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                fb5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new wo0(fb5Var, z85Var, tonconnectsession, str, bArr, ab5Var, tonconnectchallenge, m85Var, (byte) 4));
                    return;
                } else {
                    m85Var.a(fb5.z(tL_error, "registerKey"));
                    return;
                }
            default:
                xg2 xg2Var = (xg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                z85 z85Var2 = (z85) obj;
                String str3 = (String) obj2;
                fb5Var.getClass();
                if (str3 == null && z85Var2 != null) {
                    z85 b2 = z85Var2.b();
                    Utilities.e.b(new wo0(fb5Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new xg2(b2, xg2Var, (byte) 22), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                xg2Var.a(null, str3);
                return;
        }
    }

    public ea5(fb5 fb5Var, m85 m85Var, z85 z85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, ab5 ab5Var) {
        this.b = fb5Var;
        this.f = m85Var;
        this.g = z85Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = ab5Var;
    }
}
