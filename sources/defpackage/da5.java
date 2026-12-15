package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class da5 implements qmc {
    public final byte a = 0;
    public final eb5 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public da5(eb5 eb5Var, xg2 xg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = eb5Var;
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
        eb5 eb5Var = this.b;
        switch (b) {
            case 0:
                l85 l85Var = (l85) this.f;
                y85 y85Var = (y85) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                za5 za5Var = (za5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                eb5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new wo0(eb5Var, y85Var, tonconnectsession, str, bArr, za5Var, tonconnectchallenge, l85Var, (byte) 4));
                    return;
                } else {
                    l85Var.a(eb5.z(tL_error, "registerKey"));
                    return;
                }
            default:
                xg2 xg2Var = (xg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                y85 y85Var2 = (y85) obj;
                String str3 = (String) obj2;
                eb5Var.getClass();
                if (str3 == null && y85Var2 != null) {
                    y85 b2 = y85Var2.b();
                    Utilities.e.b(new wo0(eb5Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new xg2(b2, xg2Var, (byte) 22), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                xg2Var.a(null, str3);
                return;
        }
    }

    public da5(eb5 eb5Var, l85 l85Var, y85 y85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, za5 za5Var) {
        this.b = eb5Var;
        this.f = l85Var;
        this.g = y85Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = za5Var;
    }
}
