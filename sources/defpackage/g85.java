package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class g85 implements fkc {
    public final byte a = 0;
    public final h95 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public g85(h95 h95Var, lg2 lg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = h95Var;
        this.f = lg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        h95 h95Var = this.b;
        switch (b) {
            case 0:
                j75 j75Var = (j75) this.f;
                b75 b75Var = (b75) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                c95 c95Var = (c95) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                h95Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new qo0(h95Var, b75Var, tonconnectsession, str, bArr, c95Var, tonconnectchallenge, j75Var, (byte) 4));
                    return;
                } else {
                    j75Var.a(h95.z(tL_error, "registerKey"));
                    return;
                }
            default:
                lg2 lg2Var = (lg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                b75 b75Var2 = (b75) obj;
                String str3 = (String) obj2;
                h95Var.getClass();
                if (str3 == null && b75Var2 != null) {
                    b75 b2 = b75Var2.b();
                    Utilities.e.b(new qo0(h95Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new lg2(b2, lg2Var, (byte) 23), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                lg2Var.a(null, str3);
                return;
        }
    }

    public g85(h95 h95Var, j75 j75Var, b75 b75Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, c95 c95Var) {
        this.b = h95Var;
        this.f = j75Var;
        this.g = b75Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = c95Var;
    }
}
